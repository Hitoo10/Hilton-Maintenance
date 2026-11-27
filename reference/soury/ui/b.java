package com.example.ui;

import defpackage.ka1;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ka1 {
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i) {
        this.a = i;
    }

    @Override // defpackage.ka1
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return SupabaseCourseRow._childSerializers$_anonymous_();
            default:
                return SupabaseUserRow._childSerializers$_anonymous_();
        }
    }
}
