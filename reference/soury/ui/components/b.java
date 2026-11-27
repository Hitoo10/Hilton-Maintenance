package com.example.ui.components;

import defpackage.ma1;
import defpackage.po2;
import defpackage.pu2;
import defpackage.tp2;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ma1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ tp2 c;
    public final /* synthetic */ po2 d;

    public /* synthetic */ b(boolean z, float f, tp2 tp2Var, po2 po2Var) {
        this.a = z;
        this.b = f;
        this.c = tp2Var;
        this.d = po2Var;
    }

    @Override // defpackage.ma1
    public final Object invoke(Object obj) {
        return DayNightSwitchKt$DayNightSwitch$2$1.invokeSuspend$lambda$0(this.a, this.b, this.c, this.d, (pu2) obj);
    }
}
