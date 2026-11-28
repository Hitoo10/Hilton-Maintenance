import React from 'react';
import { ActivityIndicator, Pressable, StyleSheet, Text, TextInput, View, ViewStyle } from 'react-native';
import { LinearGradient } from 'expo-linear-gradient';
import { colors, radius, spacing } from '@/lib/theme';

export function Screen({ children, style }: { children: React.ReactNode; style?: ViewStyle }) {
  return (
    <LinearGradient colors={[colors.bgDeep, colors.bg, '#071D43']} style={styles.screen}>
      <View style={[styles.screenContent, style]}>{children}</View>
    </LinearGradient>
  );
}

export function Card({ children, style }: { children: React.ReactNode; style?: ViewStyle }) {
  return (
    <LinearGradient colors={['rgba(1, 42, 78, 0.94)', 'rgba(8, 25, 62, 0.96)']} style={[styles.card, style]}>
      {children}
    </LinearGradient>
  );
}

export function Title({ children }: { children: React.ReactNode }) {
  return <Text style={styles.title}>{children}</Text>;
}
export function Subtitle({ children }: { children: React.ReactNode }) {
  return <Text style={styles.subtitle}>{children}</Text>;
}

export function Button({ title, onPress, variant = 'primary', loading, disabled }: {
  title: string; onPress?: () => void; variant?: 'primary'|'ghost'|'danger'; loading?: boolean; disabled?: boolean;
}) {
  const gradient: [string, string] = variant === 'danger'
    ? ['#A92F55', '#70264D']
    : ['#0197AF', '#4B227A'];
  return (
    <Pressable disabled={disabled || loading} onPress={onPress} style={({ pressed }) => [
      styles.button,
      variant === 'ghost' && styles.ghostButton,
      variant === 'danger' && styles.dangerButton,
      (disabled || loading) && styles.disabled,
      pressed && !disabled && !loading && styles.pressed,
    ]}>
      {variant === 'ghost' ? (
        loading ? <ActivityIndicator color={colors.mint} /> : <Text style={styles.ghostButtonText}>{title}</Text>
      ) : (
        <LinearGradient colors={gradient} start={{ x: 0, y: 0 }} end={{ x: 1, y: 1 }} style={styles.buttonGradient}>
          {loading ? <ActivityIndicator color={colors.white} /> : <Text style={styles.buttonText}>{title}</Text>}
        </LinearGradient>
      )}
    </Pressable>
  );
}

export function Input(props: React.ComponentProps<typeof TextInput>) {
  return <TextInput placeholderTextColor={colors.muted} selectionColor={colors.mint} {...props} style={[styles.input, props.style]} />;
}

export function Badge({ label, color }: { label: string; color: string }) {
  return (
    <View style={[styles.badge, { borderColor: color + '88', backgroundColor: color + '18' }]}>
      <Text style={[styles.badgeText, { color }]}>{label}</Text>
    </View>
  );
}

export function EmptyState({ title }: { title: string }) {
  return <Card><Text style={styles.emptyText}>{title}</Text></Card>;
}

const styles = StyleSheet.create({
  screen: { flex: 1 },
  screenContent: { flex: 1, paddingHorizontal: spacing(5), paddingTop: spacing(12), paddingBottom: spacing(3) },
  card: {
    borderRadius: radius.lg, borderWidth: 1, borderColor: colors.border,
    padding: spacing(4), marginBottom: spacing(3), overflow: 'hidden',
  },
  title: { color: colors.text, fontSize: 25, fontWeight: '900', textAlign: 'right', marginBottom: spacing(2) },
  subtitle: { color: colors.muted, fontSize: 13, textAlign: 'right', marginBottom: spacing(3) },
  button: { minHeight: 46, minWidth: 48, borderRadius: radius.md, overflow: 'hidden', justifyContent: 'center', alignItems: 'center', marginTop: spacing(2) },
  buttonGradient: { minHeight: 46, width: '100%', paddingHorizontal: spacing(4), alignItems: 'center', justifyContent: 'center' },
  buttonText: { color: colors.white, fontWeight: '900', fontSize: 14 },
  ghostButton: { borderWidth: 1, borderColor: colors.borderAccent, paddingHorizontal: spacing(3), backgroundColor: 'rgba(1, 151, 175, 0.08)' },
  ghostButtonText: { color: colors.mint, fontWeight: '800', fontSize: 14 },
  dangerButton: { borderWidth: 1, borderColor: '#FF5D7380' },
  disabled: { opacity: 0.55 },
  pressed: { opacity: 0.82, transform: [{ scale: 0.985 }] },
  input: {
    backgroundColor: 'rgba(8, 25, 62, 0.88)', color: colors.text, borderWidth: 1,
    borderColor: colors.border, borderRadius: radius.md, paddingHorizontal: spacing(4),
    minHeight: 52, textAlign: 'right', marginBottom: spacing(3),
  },
  badge: { borderWidth: 1, borderRadius: radius.full, paddingHorizontal: spacing(3), paddingVertical: spacing(1), alignSelf: 'flex-start' },
  badgeText: { fontWeight: '800', fontSize: 11 },
  emptyText: { color: colors.muted, textAlign: 'center', paddingVertical: spacing(2) },
});
