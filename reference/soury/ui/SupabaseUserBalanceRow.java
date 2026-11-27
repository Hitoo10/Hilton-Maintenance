package com.example.ui;

import defpackage.dv3;
import defpackage.ev3;
import defpackage.fv3;
import defpackage.h70;
import defpackage.ha2;
import defpackage.mz1;
import defpackage.qh0;
import defpackage.s00;
import defpackage.wu3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0083\b\u0018\u0000 -2\u00020\u0001:\u0002.-B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J.\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u0019R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010%\u0012\u0004\b,\u0010*\u001a\u0004\b+\u0010\u0017¨\u0006/"}, d2 = {"Lcom/example/ui/SupabaseUserBalanceRow;", "", "", "balance", "", "vipLevel", "totalRecharged", "<init>", "(DID)V", "seen0", "Lfv3;", "serializationConstructorMarker", "(IDIDLfv3;)V", "self", "Lh70;", "output", "Lwu3;", "serialDesc", "Lti4;", "write$Self$app", "(Lcom/example/ui/SupabaseUserBalanceRow;Lh70;Lwu3;)V", "write$Self", "component1", "()D", "component2", "()I", "component3", "copy", "(DID)Lcom/example/ui/SupabaseUserBalanceRow;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getBalance", "I", "getVipLevel", "getVipLevel$annotations", "()V", "getTotalRecharged", "getTotalRecharged$annotations", "Companion", "$serializer", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
@ev3
final /* data */ class SupabaseUserBalanceRow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double balance;
    private final double totalRecharged;
    private final int vipLevel;

    public /* synthetic */ SupabaseUserBalanceRow(int i, double d, int i2, double d2, fv3 fv3Var) {
        if ((i & 1) == 0) {
            this.balance = 0.0d;
        } else {
            this.balance = d;
        }
        if ((i & 2) == 0) {
            this.vipLevel = 0;
        } else {
            this.vipLevel = i2;
        }
        if ((i & 4) == 0) {
            this.totalRecharged = 0.0d;
        } else {
            this.totalRecharged = d2;
        }
    }

    public static /* synthetic */ SupabaseUserBalanceRow copy$default(SupabaseUserBalanceRow supabaseUserBalanceRow, double d, int i, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = supabaseUserBalanceRow.balance;
        }
        double d3 = d;
        if ((i2 & 2) != 0) {
            i = supabaseUserBalanceRow.vipLevel;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            d2 = supabaseUserBalanceRow.totalRecharged;
        }
        return supabaseUserBalanceRow.copy(d3, i3, d2);
    }

    public static final /* synthetic */ void write$Self$app(SupabaseUserBalanceRow self, h70 output, wu3 serialDesc) {
        if (output.f(serialDesc) || Double.compare(self.balance, 0.0d) != 0) {
            output.p(serialDesc, 0, self.balance);
        }
        if (output.f(serialDesc) || self.vipLevel != 0) {
            output.s(1, self.vipLevel, serialDesc);
        }
        if (!output.f(serialDesc) && Double.compare(self.totalRecharged, 0.0d) == 0) {
            return;
        }
        output.p(serialDesc, 2, self.totalRecharged);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVipLevel() {
        return this.vipLevel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTotalRecharged() {
        return this.totalRecharged;
    }

    public final SupabaseUserBalanceRow copy(double balance, int vipLevel, double totalRecharged) {
        return new SupabaseUserBalanceRow(balance, vipLevel, totalRecharged);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupabaseUserBalanceRow)) {
            return false;
        }
        SupabaseUserBalanceRow supabaseUserBalanceRow = (SupabaseUserBalanceRow) other;
        return Double.compare(this.balance, supabaseUserBalanceRow.balance) == 0 && this.vipLevel == supabaseUserBalanceRow.vipLevel && Double.compare(this.totalRecharged, supabaseUserBalanceRow.totalRecharged) == 0;
    }

    public final double getBalance() {
        return this.balance;
    }

    public final double getTotalRecharged() {
        return this.totalRecharged;
    }

    public final int getVipLevel() {
        return this.vipLevel;
    }

    public int hashCode() {
        return Double.hashCode(this.totalRecharged) + s00.c(this.vipLevel, Double.hashCode(this.balance) * 31, 31);
    }

    public String toString() {
        return "SupabaseUserBalanceRow(balance=" + this.balance + ", vipLevel=" + this.vipLevel + ", totalRecharged=" + this.totalRecharged + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/example/ui/SupabaseUserBalanceRow$Companion;", "", "<init>", "()V", "Lmz1;", "Lcom/example/ui/SupabaseUserBalanceRow;", "serializer", "()Lmz1;", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
    public static final class Companion {
        private Companion() {
        }

        public final mz1 serializer() {
            return SupabaseUserBalanceRow$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(qh0 qh0Var) {
            this();
        }
    }

    @dv3("total_recharged")
    public static /* synthetic */ void getTotalRecharged$annotations() {
    }

    @dv3("vip_level")
    public static /* synthetic */ void getVipLevel$annotations() {
    }

    public SupabaseUserBalanceRow() {
        this(0.0d, 0, 0.0d, 7, (qh0) null);
    }

    public SupabaseUserBalanceRow(double d, int i, double d2) {
        this.balance = d;
        this.vipLevel = i;
        this.totalRecharged = d2;
    }

    public /* synthetic */ SupabaseUserBalanceRow(double d, int i, double d2, int i2, qh0 qh0Var) {
        this((i2 & 1) != 0 ? 0.0d : d, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? 0.0d : d2);
    }
}
