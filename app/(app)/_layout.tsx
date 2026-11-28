import React from 'react';
import { Tabs } from 'expo-router';
import { colors } from '@/lib/theme';

export default function AppLayout() {
  return (
    <Tabs screenOptions={{
      headerShown: false,
      tabBarActiveTintColor: colors.mint,
      tabBarInactiveTintColor: colors.muted,
      tabBarStyle: {
        backgroundColor: '#060C24',
        borderTopColor: 'rgba(1, 151, 175, 0.35)',
        borderTopWidth: 1,
        height: 66,
        paddingTop: 8,
        paddingBottom: 8,
        elevation: 0,
      },
      tabBarLabelStyle: { fontSize: 10, fontWeight: '800' },
    }}>
      <Tabs.Screen name="index" options={{ title: 'الرئيسية' }} />
      <Tabs.Screen name="tasks" options={{ title: 'البلاغات' }} />
      <Tabs.Screen name="handover" options={{ title: 'الشيفت' }} />
      <Tabs.Screen name="chat" options={{ title: 'الفريق' }} />
      <Tabs.Screen name="notifications" options={{ title: 'التنبيهات' }} />
      <Tabs.Screen name="profile" options={{ title: 'حسابي' }} />
    </Tabs>
  );
}
