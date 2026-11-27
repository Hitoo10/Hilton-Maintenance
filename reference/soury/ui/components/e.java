package com.example.ui.components;

import defpackage.ab1;
import defpackage.i73;
import defpackage.lg1;
import defpackage.ma1;
import defpackage.po2;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements ab1 {
    public final /* synthetic */ float a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ lg1 c;
    public final /* synthetic */ ma1 d;
    public final /* synthetic */ po2 e;

    public /* synthetic */ e(float f, boolean z, lg1 lg1Var, ma1 ma1Var, po2 po2Var) {
        this.a = f;
        this.b = z;
        this.c = lg1Var;
        this.d = ma1Var;
        this.e = po2Var;
    }

    @Override // defpackage.ab1
    public final Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Float) obj2).floatValue();
        return DayNightSwitchKt$DayNightSwitch$2$1.invokeSuspend$lambda$3(this.a, this.b, this.c, this.d, this.e, (i73) obj, fFloatValue);
    }
}
