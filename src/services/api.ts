import { supabase } from '@/lib/supabase';
import type { Message, NotificationItem, Priority, Profile, Task, TaskStatus } from '@/lib/types';
import { colors } from '@/lib/theme';

export async function getDashboard() {
  const [tasksResult, profilesResult] = await Promise.all([
    supabase.from('tasks').select('id,status,priority,created_at,title,location,room_number').order('created_at', { ascending: false }),
    supabase.from('profiles').select('id,status,role').eq('status', 'active'),
  ]);
  if (tasksResult.error) throw tasksResult.error;
  if (profilesResult.error) throw profilesResult.error;
  const tasks = tasksResult.data;
  const profiles = profilesResult.data;
  const list = (tasks ?? []) as Pick<Task, 'id'|'status'|'priority'|'created_at'|'title'|'location'|'room_number'>[];
  const count = (s: TaskStatus) => list.filter((t) => t.status === s).length;
  return {
    total: list.length,
    newCount: count('New'),
    inProgress: count('In Progress'),
    pending: count('Pending'),
    completed: count('Completed'),
    critical: list.filter((t) => t.priority === 'Critical' && t.status !== 'Completed').length,
    activeTechnicians: (profiles ?? []).filter((p: any) => p.role === 'technician').length,
    latestTasks: list.slice(0, 8),
  };
}

export async function listTasks(search = '', status: TaskStatus | 'All' = 'All') {
  let q = supabase.from('tasks').select('*, assignee:profiles!tasks_assigned_to_fkey(username), creator:profiles!tasks_created_by_fkey(username)').order('created_at', { ascending: false });
  if (status !== 'All') q = q.eq('status', status);
  const { data, error } = await q;
  if (error) throw error;
  const s = search.trim().toLowerCase();
  return ((data ?? []) as Task[]).filter((t) => !s || `${t.title} ${t.description} ${t.location} ${t.room_number ?? ''}`.toLowerCase().includes(s));
}

export async function createTask(input: Partial<Task>) {
  const { data: user } = await supabase.auth.getUser();
  const { data, error } = await supabase.from('tasks').insert({ ...input, created_by: user.user!.id } as any).select().single();
  if (error) throw error;
  return data as Task;
}

export async function updateTask(id: string, patch: Partial<Task>) {
  const next = { ...patch, updated_at: new Date().toISOString() };
  if (patch.status === 'Completed' && !patch.completed_at) next.completed_at = new Date().toISOString();
  const { data, error } = await supabase.from('tasks').update(next).eq('id', id).select().single();
  if (error) throw error;
  return data as Task;
}

export async function listMessages(conversationId: string) {
  const { data, error } = await supabase.from('messages').select('*, sender:profiles!messages_sender_id_fkey(username)').eq('conversation_id', conversationId).is('deleted_at', null).order('created_at', { ascending: true }).limit(200);
  if (error) throw error;
  return (data ?? []) as Message[];
}
export async function sendMessage(conversationId: string, body: string, image_url?: string | null, task_id?: string | null) {
  const { data: user } = await supabase.auth.getUser();
  const { error } = await supabase.from('messages').insert({ conversation_id: conversationId, sender_id: user.user!.id, body, image_url, task_id } as any);
  if (error) throw error;
}
export async function listNotifications() {
  const { data, error } = await supabase.from('notifications').select('*').order('created_at', { ascending: false }).limit(100);
  if (error) throw error;
  return (data ?? []) as NotificationItem[];
}
export async function markAllNotificationsRead() {
  const { error } = await supabase.from('notifications').update({ read_at: new Date().toISOString() }).is('read_at', null);
  if (error) throw error;
}
export async function listProfiles() {
  const { data, error } = await supabase.from('profiles').select('*').eq('status', 'active').order('username');
  if (error) throw error;
  return (data ?? []) as Profile[];
}
export function priorityColor(p?: Priority) { return p === 'Critical' ? colors.red : p === 'High' ? colors.orange : p === 'Medium' ? colors.blue : colors.green; }
export function statusColor(s?: TaskStatus) { return s === 'Completed' ? colors.green : s === 'Pending' ? colors.orange : s === 'In Progress' ? colors.mint : colors.muted; }
