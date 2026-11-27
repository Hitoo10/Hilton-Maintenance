package com.example.ui.screens;

import defpackage.ma1;
import io.github.jan.supabase.auth.providers.builtin.IDToken;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ma1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ a(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.ma1
    public final Object invoke(Object obj) {
        int i = this.a;
        String str = this.b;
        IDToken.Config config = (IDToken.Config) obj;
        switch (i) {
            case 0:
                return AuthScreensKt$LoginScreen$1$2$7$1$1.invokeSuspend$lambda$0(str, config);
            default:
                return AuthScreensKt$SignUpScreen$1$2$9$1$1.invokeSuspend$lambda$0(str, config);
        }
    }
}
