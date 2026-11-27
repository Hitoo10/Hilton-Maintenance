package com.example;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.example.data.FirebaseManager;
import com.example.ui.AppViewModel;
import defpackage.aq3;
import defpackage.cb2;
import defpackage.d02;
import defpackage.fc2;
import defpackage.ff2;
import defpackage.gd3;
import defpackage.i23;
import defpackage.kc2;
import defpackage.m50;
import defpackage.mt2;
import defpackage.n50;
import defpackage.of2;
import defpackage.oi3;
import defpackage.ou0;
import defpackage.pu0;
import defpackage.q92;
import defpackage.qu0;
import defpackage.ru0;
import defpackage.s74;
import defpackage.su0;
import defpackage.t60;
import defpackage.tb2;
import defpackage.tu0;
import defpackage.v50;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends m50 {
    public static final /* synthetic */ int c = 0;
    public final cb2 a = new cb2(oi3.a.b(AppViewModel.class), new of2(this, 1), new of2(this, 0), new of2(this, 2));
    public final i23 b = q92.u(null, gd3.x);

    public final AppViewModel d() {
        return (AppViewModel) this.a.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(android.content.Intent r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L58
            java.lang.String r0 = "target_screen"
            java.lang.String r2 = r2.getStringExtra(r0)
            if (r2 != 0) goto Lb
            goto L58
        Lb:
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r0)
            r2.getClass()
            int r0 = r2.hashCode()
            switch(r0) {
                case -2133131170: goto L46;
                case 79233217: goto L3a;
                case 81443346: goto L2e;
                case 408556937: goto L25;
                case 1997560442: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L4e
        L1c:
            java.lang.String r0 = "MY_ACCOUNT"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L37
            goto L4e
        L25:
            java.lang.String r0 = "PROFILE"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L37
            goto L4e
        L2e:
            java.lang.String r0 = "VAULT"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L37
            goto L4e
        L37:
            og r2 = defpackage.og.p
            goto L53
        L3a:
            java.lang.String r0 = "STORE"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L43
            goto L4e
        L43:
            og r2 = defpackage.og.e
            goto L53
        L46:
            java.lang.String r0 = "SERVICES"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L51
        L4e:
            og r2 = defpackage.og.d
            goto L53
        L51:
            og r2 = defpackage.og.f
        L53:
            i23 r1 = r1.b
            r1.setValue(r2)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.MainActivity.e(android.content.Intent):void");
    }

    @Override // defpackage.m50, defpackage.l50, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = ou0.a;
        aq3 aq3Var = aq3.H;
        int i2 = 0;
        s74 s74Var = new s74(0, 0, aq3Var);
        s74 s74Var2 = new s74(ou0.a, ou0.b, aq3Var);
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        Resources resources = decorView.getResources();
        resources.getClass();
        boolean zBooleanValue = ((Boolean) aq3Var.invoke(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        resources2.getClass();
        boolean zBooleanValue2 = ((Boolean) aq3Var.invoke(resources2)).booleanValue();
        int i3 = Build.VERSION.SDK_INT;
        d02 tu0Var = i3 >= 30 ? new tu0() : i3 >= 29 ? new su0() : i3 >= 28 ? new ru0() : i3 >= 26 ? new qu0() : new pu0();
        Window window = getWindow();
        window.getClass();
        tu0Var.O(s74Var, s74Var2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = getWindow();
        window2.getClass();
        tu0Var.k(window2);
        FirebaseManager firebaseManager = FirebaseManager.INSTANCE;
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        firebaseManager.checkAndInitFirebase(applicationContext);
        mt2.a(this);
        e(getIntent());
        v50 v50Var = new v50(true, -601144069, new ff2(this, i2));
        ViewGroup.LayoutParams layoutParams = n50.a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        t60 t60Var = childAt instanceof t60 ? (t60) childAt : null;
        if (t60Var != null) {
            t60Var.setParentCompositionContext(null);
            t60Var.setContent(v50Var);
            return;
        }
        t60 t60Var2 = new t60(this);
        t60Var2.setParentCompositionContext(null);
        t60Var2.setContent(v50Var);
        View decorView2 = getWindow().getDecorView();
        if (tb2.l(decorView2) == null) {
            decorView2.setTag(com.aistudio.alsourimaak.blak.R.id.view_tree_lifecycle_owner, this);
        }
        if (kc2.q(decorView2) == null) {
            decorView2.setTag(com.aistudio.alsourimaak.blak.R.id.view_tree_view_model_store_owner, this);
        }
        if (fc2.i(decorView2) == null) {
            decorView2.setTag(com.aistudio.alsourimaak.blak.R.id.view_tree_saved_state_registry_owner, this);
        }
        setContentView(t60Var2, n50.a);
    }

    @Override // defpackage.m50, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        e(intent);
    }
}
