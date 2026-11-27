package com.example.ui;

import com.example.ui.AppViewModel;
import defpackage.ma1;
import io.github.jan.supabase.auth.providers.builtin.Email;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ma1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.ma1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                return AppViewModel.C01361.invokeSuspend$lambda$0(this.b, this.c, (Email.Config) obj);
            default:
                return AppViewModel.C01551.invokeSuspend$lambda$0(this.b, this.c, (Email.Config) obj);
        }
    }
}
