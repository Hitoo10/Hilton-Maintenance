package com.example.ui;

import com.google.firebase.firestore.model.Values;
import defpackage.c;
import defpackage.fw0;
import defpackage.g70;
import defpackage.h70;
import defpackage.ha2;
import defpackage.hh0;
import defpackage.mz1;
import defpackage.uk0;
import defpackage.wu3;
import defpackage.z63;
import kotlin.Metadata;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@uk0
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/example/ui/SupabaseServiceCoverRow.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/example/ui/SupabaseServiceCoverRow;", "<init>", "()V", "Lfw0;", "encoder", Values.VECTOR_MAP_VECTORS_KEY, "Lti4;", "serialize", "(Lfw0;Lcom/example/ui/SupabaseServiceCoverRow;)V", "Lhh0;", "decoder", "deserialize", "(Lhh0;)Lcom/example/ui/SupabaseServiceCoverRow;", "", "Lmz1;", "childSerializers", "()[Lmz1;", "Lwu3;", "descriptor", "Lwu3;", "getDescriptor", "()Lwu3;", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
public final /* synthetic */ class SupabaseServiceCoverRow$$serializer implements GeneratedSerializer<SupabaseServiceCoverRow> {
    public static final int $stable;
    public static final SupabaseServiceCoverRow$$serializer INSTANCE;
    private static final wu3 descriptor;

    static {
        SupabaseServiceCoverRow$$serializer supabaseServiceCoverRow$$serializer = new SupabaseServiceCoverRow$$serializer();
        INSTANCE = supabaseServiceCoverRow$$serializer;
        $stable = 8;
        z63 z63Var = new z63("com.example.ui.SupabaseServiceCoverRow", supabaseServiceCoverRow$$serializer, 2);
        z63Var.k("category_id", false);
        z63Var.k("image_url", false);
        descriptor = z63Var;
    }

    private SupabaseServiceCoverRow$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final mz1[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new mz1[]{stringSerializer, stringSerializer};
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer, defpackage.wl0
    public final SupabaseServiceCoverRow deserialize(hh0 decoder) {
        decoder.getClass();
        wu3 wu3Var = descriptor;
        g70 g70VarC = decoder.c(wu3Var);
        boolean z = true;
        int i = 0;
        String strK = null;
        String strK2 = null;
        while (z) {
            int i2 = g70VarC.i(wu3Var);
            if (i2 == -1) {
                z = false;
            } else if (i2 == 0) {
                strK = g70VarC.k(wu3Var, 0);
                i |= 1;
            } else {
                if (i2 != 1) {
                    c.c(i2);
                    return null;
                }
                strK2 = g70VarC.k(wu3Var, 1);
                i |= 2;
            }
        }
        g70VarC.b(wu3Var);
        return new SupabaseServiceCoverRow(i, strK, strK2, null);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer, defpackage.hv3, defpackage.wl0
    public final wu3 getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer, defpackage.hv3
    public final void serialize(fw0 encoder, SupabaseServiceCoverRow value) {
        encoder.getClass();
        value.getClass();
        wu3 wu3Var = descriptor;
        h70 h70VarC = encoder.c(wu3Var);
        SupabaseServiceCoverRow.write$Self$app(value, h70VarC, wu3Var);
        h70VarC.b(wu3Var);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public mz1[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
