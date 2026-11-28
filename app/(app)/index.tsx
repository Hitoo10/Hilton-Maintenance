import React, { useCallback, useState } from 'react';
import { Pressable, RefreshControl, ScrollView, Text, View } from 'react-native';
import { useRouter } from 'expo-router';
import { useFocusEffect, Link } from 'expo-router';
import { LinearGradient } from 'expo-linear-gradient';
import { Screen, Card, Title, Subtitle, Badge, Button } from '@/components/ui';
import { getDashboard, priorityColor, statusColor } from '@/services/api';
import { useAuth } from '@/state/AuthContext';
import { colors, radius, spacing } from '@/lib/theme';
import type { Task } from '@/lib/types';

function Stat({ label, value, accent }: { label: string; value: number; accent: string }) {
  return (
    <Card style={{ width: '48%', minHeight: 94, justifyContent: 'space-between' }}>
      <Text style={{ color: colors.muted, textAlign: 'right', fontSize: 12, fontWeight: '700' }}>{label}</Text>
      <Text style={{ color: accent, fontSize: 29, fontWeight: '900', textAlign: 'right' }}>{value}</Text>
    </Card>
  );
}

function SectionTitle({ children }: { children: string }) {
  return <Text style={{ color: colors.text, fontSize: 17, fontWeight: '900', textAlign: 'right', marginTop: spacing(2), marginBottom: spacing(3) }}>{children}</Text>;
}

export default function Dashboard() {
  const { profile, signOut } = useAuth();
  const router = useRouter();
  const [data, setData] = useState<any>(null);
  const [refreshing, setRefreshing] = useState(false);
  const load = async () => {
    setRefreshing(true);
    try { setData(await getDashboard()); }
    finally { setRefreshing(false); }
  };
  useFocusEffect(useCallback(() => { load(); }, []));

  return (
    <Screen>
      <ScrollView showsVerticalScrollIndicator={false} contentContainerStyle={{ paddingBottom: 28 }}
        refreshControl={<RefreshControl refreshing={refreshing} onRefresh={load} tintColor={colors.mint} />}>
        <View style={{ flexDirection: 'row-reverse', alignItems: 'center', justifyContent: 'space-between', marginBottom: spacing(4) }}>
          <View style={{ flex: 1 }}>
            <Text style={{ color: colors.muted, textAlign: 'right', fontSize: 12 }}>HILTON • ENGINEERING</Text>
            <Title>لوحة الصيانة</Title>
            <Subtitle>مرحباً، {profile?.username ?? 'فني الصيانة'}</Subtitle>
          </View>
          <Button title="خروج" variant="ghost" onPress={signOut} />
        </View>

        <LinearGradient colors={['#4B227A', '#075B83', '#02153D']} start={{ x: 0, y: 0 }} end={{ x: 1, y: 1 }}
          style={{ borderRadius: radius.lg, padding: spacing(5), marginBottom: spacing(4), borderWidth: 1, borderColor: colors.borderAccent }}>
          <Text style={{ color: '#C7FFF7', textAlign: 'right', fontSize: 12, fontWeight: '800' }}>مركز متابعة التشغيل</Text>
          <Text style={{ color: colors.white, textAlign: 'right', fontSize: 23, fontWeight: '900', marginTop: 8 }}>جاهزية مرافق الفندق</Text>
          <Text style={{ color: '#D6E5FF', textAlign: 'right', marginTop: 6, lineHeight: 22 }}>تابع البلاغات، أولويات الأعطال، وحالة فريق الصيانة من مكان واحد.</Text>
          <View style={{ flexDirection: 'row-reverse', marginTop: 14 }}>
            <Link href="/tasks" asChild><Button title="عرض المهام" /></Link>
            <View style={{ width: 8 }} />
            <Link href="/tasks/new" asChild><Button title="بلاغ جديد" variant="ghost" /></Link>
          </View>
        </LinearGradient>

        <SectionTitle>مؤشرات الصيانة</SectionTitle>
        <View style={{ flexDirection: 'row-reverse', flexWrap: 'wrap', justifyContent: 'space-between' }}>
          <Stat label="إجمالي البلاغات" value={data?.total ?? 0} accent={colors.text} />
          <Stat label="بلاغات جديدة" value={data?.newCount ?? 0} accent={colors.blue} />
          <Stat label="قيد التنفيذ" value={data?.inProgress ?? 0} accent={colors.mint} />
          <Stat label="معلقة" value={data?.pending ?? 0} accent={colors.orange} />
          <Stat label="مكتملة" value={data?.completed ?? 0} accent={colors.green} />
          <Stat label="أولوية حرجة" value={data?.critical ?? 0} accent={colors.red} />
          <Stat label="فنيون نشطون" value={data?.activeTechnicians ?? 0} accent={colors.text} />
        </View>

        <SectionTitle>الشيفت الحالي</SectionTitle>
        <Card>
          {(data?.shifts ?? []).length ? (data.shifts.map((shift: any) => (
            <View key={shift.id} style={{ flexDirection: 'row-reverse', justifyContent: 'space-between', paddingVertical: 5 }}>
              <Text style={{ color: colors.text, fontWeight: '800' }}>{shift.name}</Text>
              <Text style={{ color: colors.muted }}>{shift.start_time} — {shift.end_time}</Text>
            </View>
          ))) : <Text style={{ color: colors.muted, textAlign: 'right' }}>لا توجد بيانات شيفت متاحة حالياً</Text>}
        </Card>

        <SectionTitle>آخر تسليم شيفت</SectionTitle>
        <Card>
          {data?.latestHandover
            ? <><Text style={{ color: colors.text, textAlign: 'right', fontWeight: '800' }}>{data.latestHandover.status}</Text><Text style={{ color: colors.muted, textAlign: 'right', marginTop: 5 }}>تسليم من: {data.latestHandover.outgoing?.username ?? 'غير محدد'}</Text></>
            : <Text style={{ color: colors.muted, textAlign: 'right' }}>لا يوجد تسليم شيفت مسجل</Text>}
        </Card>

        <SectionTitle>أحدث بلاغات الصيانة</SectionTitle>
        {(data?.latestTasks ?? []).length ? (data.latestTasks.map((task: Task) => (
          <Pressable key={task.id} onPress={() => router.push(`/tasks/${task.id}`)}>
            <Card>
              <View style={{ flexDirection: 'row-reverse', justifyContent: 'space-between', alignItems: 'center' }}>
                <Badge label={task.priority} color={priorityColor(task.priority)} />
                <Badge label={task.status} color={statusColor(task.status)} />
              </View>
              <Text style={{ color: colors.text, textAlign: 'right', marginTop: 10, fontWeight: '900', fontSize: 15 }}>{task.title}</Text>
              <Text style={{ color: colors.muted, textAlign: 'right', marginTop: 4 }}>{task.location}{task.room_number ? ` • غرفة ${task.room_number}` : ''}</Text>
            </Card>
          </Pressable>
        ))) : <Card><Text style={{ color: colors.muted, textAlign: 'center' }}>لا توجد بلاغات حديثة</Text></Card>}
        <Text style={{ color: colors.muted, textAlign: 'center', fontSize: 10, marginTop: 8 }}>HILTON MAINTENANCE • OPERATIONS</Text>
      </ScrollView>
    </Screen>
  );
}
