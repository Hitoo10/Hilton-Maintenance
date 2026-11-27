package com.example.ui;

import defpackage.dv3;
import defpackage.ev3;
import defpackage.fv3;
import defpackage.h70;
import defpackage.ha2;
import defpackage.mz1;
import defpackage.qh0;
import defpackage.wu3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\b\u0083\b\u0018\u0000 #2\u00020\u0001:\u0002$#B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010 \u0012\u0004\b!\u0010\"\u001a\u0004\b\u0003\u0010\u0015¨\u0006%"}, d2 = {"Lcom/example/ui/SupabaseUserBanRow;", "", "", "isBanned", "<init>", "(Z)V", "", "seen0", "Lfv3;", "serializationConstructorMarker", "(IZLfv3;)V", "self", "Lh70;", "output", "Lwu3;", "serialDesc", "Lti4;", "write$Self$app", "(Lcom/example/ui/SupabaseUserBanRow;Lh70;Lwu3;)V", "write$Self", "component1", "()Z", "copy", "(Z)Lcom/example/ui/SupabaseUserBanRow;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "isBanned$annotations", "()V", "Companion", "$serializer", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
@ev3
final /* data */ class SupabaseUserBanRow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isBanned;

    public /* synthetic */ SupabaseUserBanRow(int i, boolean z, fv3 fv3Var) {
        if ((i & 1) == 0) {
            this.isBanned = false;
        } else {
            this.isBanned = z;
        }
    }

    public static /* synthetic */ SupabaseUserBanRow copy$default(SupabaseUserBanRow supabaseUserBanRow, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = supabaseUserBanRow.isBanned;
        }
        return supabaseUserBanRow.copy(z);
    }

    public static final /* synthetic */ void write$Self$app(SupabaseUserBanRow self, h70 output, wu3 serialDesc) {
        if (output.f(serialDesc) || self.isBanned) {
            output.m(serialDesc, 0, self.isBanned);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsBanned() {
        return this.isBanned;
    }

    public final SupabaseUserBanRow copy(boolean isBanned) {
        return new SupabaseUserBanRow(isBanned);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SupabaseUserBanRow) && this.isBanned == ((SupabaseUserBanRow) other).isBanned;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isBanned);
    }

    public final boolean isBanned() {
        return this.isBanned;
    }

    public String toString() {
        return "SupabaseUserBanRow(isBanned=" + this.isBanned + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/example/ui/SupabaseUserBanRow$Companion;", "", "<init>", "()V", "Lmz1;", "Lcom/example/ui/SupabaseUserBanRow;", "serializer", "()Lmz1;", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
    public static final class Companion {
        private Companion() {
        }

        public final mz1 serializer() {
            return SupabaseUserBanRow$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(qh0 qh0Var) {
            this();
        }
    }

    public SupabaseUserBanRow() {
        this(false, 1, (qh0) null);
    }

    public SupabaseUserBanRow(boolean z) {
        this.isBanned = z;
    }

    @dv3("is_banned")
    public static /* synthetic */ void isBanned$annotations() {
    }

    public /* synthetic */ SupabaseUserBanRow(boolean z, int i, qh0 qh0Var) {
        this((i & 1) != 0 ? false : z);
    }
}
