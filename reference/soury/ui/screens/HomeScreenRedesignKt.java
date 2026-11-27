package com.example.ui.screens;

import android.graphics.Path;
import android.graphics.RectF;
import com.example.ui.components.AppChromeKt;
import com.example.ui.screens.HomeScreenRedesignKt;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import defpackage.a9;
import defpackage.a92;
import defpackage.ab1;
import defpackage.ah;
import defpackage.ao3;
import defpackage.b33;
import defpackage.be;
import defpackage.c13;
import defpackage.c30;
import defpackage.cd2;
import defpackage.ch;
import defpackage.co3;
import defpackage.cq;
import defpackage.d02;
import defpackage.d22;
import defpackage.dk2;
import defpackage.e70;
import defpackage.fg4;
import defpackage.fy3;
import defpackage.gd;
import defpackage.gg;
import defpackage.gs0;
import defpackage.h43;
import defpackage.h44;
import defpackage.ha2;
import defpackage.hb4;
import defpackage.hg;
import defpackage.hk2;
import defpackage.iu0;
import defpackage.iy;
import defpackage.j71;
import defpackage.je1;
import defpackage.jg3;
import defpackage.jh1;
import defpackage.ka1;
import defpackage.ka2;
import defpackage.kc2;
import defpackage.kg;
import defpackage.lh1;
import defpackage.ma1;
import defpackage.o90;
import defpackage.pu2;
import defpackage.qp1;
import defpackage.qr0;
import defpackage.r60;
import defpackage.rb0;
import defpackage.rd2;
import defpackage.rd3;
import defpackage.rp1;
import defpackage.s60;
import defpackage.s70;
import defpackage.s92;
import defpackage.si4;
import defpackage.sk;
import defpackage.t70;
import defpackage.tb2;
import defpackage.te3;
import defpackage.tg0;
import defpackage.ti4;
import defpackage.to;
import defpackage.u30;
import defpackage.ua0;
import defpackage.um2;
import defpackage.uo;
import defpackage.v60;
import defpackage.vc;
import defpackage.vk4;
import defpackage.vn3;
import defpackage.vo;
import defpackage.w30;
import defpackage.wn3;
import defpackage.wq4;
import defpackage.x20;
import defpackage.x60;
import defpackage.x74;
import defpackage.xm2;
import defpackage.y23;
import defpackage.ya;
import defpackage.yq4;
import defpackage.zg;
import defpackage.zn3;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/soury-analysis/extracted/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\u001a%\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aI\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u0011H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010\u001e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010 \u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001f\"\u0014\u0010!\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001f\"\u0014\u0010#\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001f\"\u0014\u0010$\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001f\"\u0014\u0010%\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001f\"\u0014\u0010&\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001f\"\u0014\u0010'\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001f\"\u0014\u0010(\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001f\"\u0014\u0010)\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001f¨\u0006*"}, d2 = {"Lxm2;", "Lyp0;", "radius", "Lc30;", "glow", "redesignGlass-H2RKhps", "(Lxm2;FJ)Lxm2;", "redesignGlass", "color", "redesignGlowBehind-Hht5A8o", "(Lxm2;JF)Lxm2;", "redesignGlowBehind", "", "balanceText", "Lkotlin/Function0;", "Lti4;", "onOpenWallet", "Lkotlin/Function1;", "onChannelClick", "HomeRedesignContent", "(Ljava/lang/String;Lka1;Lma1;Lx60;I)V", "", "balanceUsd", "", "unreadCount", "onNavigate", "HomeScreenRedesign", "(DILma1;Lma1;Lx60;II)V", "HomeScreenRedesignPreview", "(Lx60;I)V", "RedesignBgTop", "J", "RedesignBgMid", "RedesignBgBottom", "RedesignGlassTop", "RedesignGlassBottom", "RedesignViolet", "RedesignLilac", "RedesignIce", "RedesignCyan", "RedesignTextWhite", "RedesignMuted", "app"}, k = 2, mv = {2, 2, 0}, xi = ha2.i)
public final class HomeScreenRedesignKt {
    private static final long RedesignBgTop = a9.c(4278520610L);
    private static final long RedesignBgMid = a9.c(4278850870L);
    private static final long RedesignBgBottom = a9.c(4278454814L);
    private static final long RedesignGlassTop = a9.c(4279970389L);
    private static final long RedesignGlassBottom = a9.c(4278850609L);
    private static final long RedesignViolet = a9.c(4287323382L);
    private static final long RedesignLilac = a9.c(4290221311L);
    private static final long RedesignIce = a9.c(4286558975L);
    private static final long RedesignCyan = a9.c(4280472558L);
    private static final long RedesignTextWhite = a9.c(4294309631L);
    private static final long RedesignMuted = a9.c(4290299104L);

    /* JADX WARN: Removed duplicated region for block: B:206:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0957  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0996  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x09b5  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x09d7  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x09f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HomeRedesignContent(String str, ka1 ka1Var, ma1 ma1Var, x60 x60Var, int i) {
        int i2;
        vc vcVar;
        vc vcVar2;
        vc vcVar3;
        ah ahVar;
        vc vcVar4;
        ah ahVar2;
        long j;
        int i3;
        int i4;
        boolean z;
        Object objN;
        int i5;
        int i6;
        vc vcVar5 = vc.r;
        str.getClass();
        ka1Var.getClass();
        ma1Var.getClass();
        e70 e70Var = (e70) x60Var;
        e70Var.a0(491554465);
        if ((i & 6) == 0) {
            i2 = (e70Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= e70Var.i(ka1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= e70Var.i(ma1Var) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
        }
        if ((i2 & 147) == 146 && e70Var.E()) {
            e70Var.S();
        } else {
            um2 um2Var = um2.a;
            xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
            zg zgVar = d02.c;
            to toVar = x74.w;
            w30 w30VarA = u30.a(zgVar, toVar, e70Var, 0);
            int i7 = e70Var.P;
            h43 h43VarN = e70Var.n();
            xm2 xm2VarA = dk2.A(e70Var, xm2VarD);
            s60.h.getClass();
            s70 s70Var = r60.b;
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            vc vcVar6 = r60.e;
            rd2.L(e70Var, vcVar6, w30VarA);
            vc vcVar7 = r60.d;
            rd2.L(e70Var, vcVar7, h43VarN);
            vc vcVar8 = r60.f;
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i7))) {
                be.p(i7, e70Var, i7, vcVar8);
            }
            vc vcVar9 = r60.c;
            rd2.L(e70Var, vcVar9, xm2VarA);
            xm2 xm2VarL = androidx.compose.foundation.layout.a.l(m183redesignGlassH2RKhps$default(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 72.0f), 22.0f, 0L, 2, null), 16.0f, 0.0f, 2);
            uo uoVar = x74.u;
            ao3 ao3VarA = zn3.a(d02.f, uoVar, e70Var, 54);
            int i8 = e70Var.P;
            int i9 = i2;
            h43 h43VarN2 = e70Var.n();
            xm2 xm2VarA2 = dk2.A(e70Var, xm2VarL);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, ao3VarA);
            rd2.L(e70Var, vcVar7, h43VarN2);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i8))) {
                be.p(i8, e70Var, i8, vcVar8);
            }
            rd2.L(e70Var, vcVar9, xm2VarA2);
            ao3 ao3VarA2 = zn3.a(new ch(12.0f, true, vcVar5), uoVar, e70Var, 54);
            int i10 = e70Var.P;
            h43 h43VarN3 = e70Var.n();
            xm2 xm2VarA3 = dk2.A(e70Var, um2Var);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, ao3VarA2);
            rd2.L(e70Var, vcVar7, h43VarN3);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i10))) {
                be.p(i10, e70Var, i10, vcVar8);
            }
            rd2.L(e70Var, vcVar9, xm2VarA3);
            c13 c13VarS = tb2.s(2131099763, e70Var, 0);
            xm2 xm2VarM184redesignGlowBehindHht5A8o = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 48.0f), RedesignViolet, 30.0f);
            ah ahVar3 = o90.b;
            int i11 = 2;
            rp1.h(c13VarS, "المحفظة", xm2VarM184redesignGlowBehindHht5A8o, null, ahVar3, 0.0f, null, e70Var, 24624, 104);
            ah ahVar4 = d02.d;
            w30 w30VarA2 = u30.a(ahVar4, toVar, e70Var, 6);
            int i12 = e70Var.P;
            h43 h43VarN4 = e70Var.n();
            xm2 xm2VarA4 = dk2.A(e70Var, um2Var);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, w30VarA2);
            rd2.L(e70Var, vcVar7, h43VarN4);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i12))) {
                be.p(i12, e70Var, i12, vcVar8);
            }
            rd2.L(e70Var, vcVar9, xm2VarA4);
            int i13 = 13;
            hb4.b("رصيدي", null, RedesignMuted, vk4.r(13), j71.d, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200070, 0, 131026);
            fg4.c(t70.l.a(d22.a), rp1.P(-934801899, new sk(str, i11), e70Var), e70Var, 56);
            e70Var.r(true);
            e70Var.r(true);
            xm2 xm2VarF = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(um2Var, 1.0f), 40.0f);
            long j2 = c30.d;
            long jC = c30.c(0.12f, j2);
            y23 y23Var = fg4.g;
            cq.a(androidx.compose.foundation.a.b(xm2VarF, jC, y23Var), e70Var, 6);
            long j3 = RedesignIce;
            xm2 xm2VarB = androidx.compose.foundation.a.b(m182redesignGlassH2RKhps(um2Var, 20.0f, j3), c30.c(0.15f, j3), y23Var);
            boolean z2 = (i9 & 112) == 32;
            Object objN2 = e70Var.N();
            int i14 = 7;
            ah ahVar5 = v60.a;
            if (z2 || objN2 == ahVar5) {
                objN2 = new hg(i14, ka1Var);
                e70Var.i0(objN2);
            }
            xm2 xm2VarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarB, false, null, (ka1) objN2, 7), 14.0f, 8.0f);
            vo voVar = x74.o;
            hk2 hk2VarD = cq.d(voVar, false);
            int i15 = e70Var.P;
            h43 h43VarN5 = e70Var.n();
            xm2 xm2VarA5 = dk2.A(e70Var, xm2VarK);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, hk2VarD);
            rd2.L(e70Var, vcVar7, h43VarN5);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i15))) {
                vcVar = vcVar8;
                be.p(i15, e70Var, i15, vcVar);
            } else {
                vcVar = vcVar8;
            }
            rd2.L(e70Var, vcVar9, xm2VarA5);
            ao3 ao3VarA3 = zn3.a(new ch(4.0f, true, vcVar5), uoVar, e70Var, 54);
            int i16 = e70Var.P;
            h43 h43VarN6 = e70Var.n();
            xm2 xm2VarA6 = dk2.A(e70Var, um2Var);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, ao3VarA3);
            rd2.L(e70Var, vcVar7, h43VarN6);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i16))) {
                be.p(i16, e70Var, i16, vcVar);
            }
            rd2.L(e70Var, vcVar9, xm2VarA6);
            vc vcVar10 = vcVar;
            long jR = vk4.r(13);
            j71 j71Var = j71.f;
            hb4.b("عرض المحفظة", null, j2, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200070, 0, 131026);
            hb4.b("‹", null, j2, vk4.r(15), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200070, 0, 131026);
            be.r(e70Var, true, true, true);
            tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
            xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
            w30 w30VarA3 = u30.a(zgVar, toVar, e70Var, 0);
            int i17 = e70Var.P;
            h43 h43VarN7 = e70Var.n();
            xm2 xm2VarA7 = dk2.A(e70Var, xm2VarD2);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, w30VarA3);
            rd2.L(e70Var, vcVar7, h43VarN7);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i17))) {
                vcVar2 = vcVar10;
                be.p(i17, e70Var, i17, vcVar2);
            } else {
                vcVar2 = vcVar10;
            }
            rd2.L(e70Var, vcVar9, xm2VarA7);
            vc vcVar11 = vcVar2;
            hb4.b("قنواتي", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 4.0f, 0.0f, 10.0f, 5), RedesignTextWhite, vk4.r(24), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200118, 0, 131024);
            xm2 xm2VarD3 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
            ch chVar = new ch(10.0f, true, vcVar5);
            uo uoVar2 = x74.t;
            ao3 ao3VarA4 = zn3.a(chVar, uoVar2, e70Var, 6);
            int i18 = e70Var.P;
            h43 h43VarN8 = e70Var.n();
            xm2 xm2VarA8 = dk2.A(e70Var, xm2VarD3);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, ao3VarA4);
            rd2.L(e70Var, vcVar7, h43VarN8);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i18))) {
                vcVar3 = vcVar11;
                be.p(i18, e70Var, i18, vcVar3);
            } else {
                vcVar3 = vcVar11;
            }
            rd2.L(e70Var, vcVar9, xm2VarA8);
            co3 co3Var = co3.a;
            xm2 xm2VarM182redesignGlassH2RKhps = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 100.0f), 24.0f, a9.c(4294921566L));
            int i19 = i9 & 896;
            boolean z3 = i19 == 256;
            Object objN3 = e70Var.N();
            if (z3 || objN3 == ahVar5) {
                ahVar = ahVar5;
                objN3 = new jh1(10, ma1Var);
                e70Var.i0(objN3);
            } else {
                ahVar = ahVar5;
            }
            xm2 xm2VarF2 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps, false, null, (ka1) objN3, 7);
            hk2 hk2VarD2 = cq.d(voVar, false);
            int i20 = e70Var.P;
            h43 h43VarN9 = e70Var.n();
            xm2 xm2VarA9 = dk2.A(e70Var, xm2VarF2);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, hk2VarD2);
            rd2.L(e70Var, vcVar7, h43VarN9);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i20))) {
                be.p(i20, e70Var, i20, vcVar3);
            }
            rd2.L(e70Var, vcVar9, xm2VarA9);
            to toVar2 = x74.x;
            w30 w30VarA4 = u30.a(ahVar4, toVar2, e70Var, 54);
            int i21 = e70Var.P;
            h43 h43VarN10 = e70Var.n();
            xm2 xm2VarA10 = dk2.A(e70Var, um2Var);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, w30VarA4);
            rd2.L(e70Var, vcVar7, h43VarN10);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i21))) {
                be.p(i21, e70Var, i21, vcVar3);
            }
            rd2.L(e70Var, vcVar9, xm2VarA10);
            vc vcVar12 = vcVar3;
            rp1.h(tb2.s(2131099765, e70Var, 0), "يوتيوب", m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.l(um2Var, 56.0f, 48.0f), a9.c(4294921566L), 40.0f), null, ahVar3, 0.0f, null, e70Var, 24624, 104);
            tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
            ah ahVar6 = ahVar;
            hb4.b("يوتيوب", null, j2, vk4.r(18), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200070, 0, 131026);
            e70Var.r(true);
            e70Var.r(true);
            xm2 xm2VarM182redesignGlassH2RKhps2 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 100.0f), 24.0f, a9.c(4283417599L));
            boolean z4 = i19 == 256;
            Object objN4 = e70Var.N();
            if (z4 || objN4 == ahVar6) {
                objN4 = new jh1(11, ma1Var);
                e70Var.i0(objN4);
            }
            xm2 xm2VarF3 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps2, false, null, (ka1) objN4, 7);
            hk2 hk2VarD3 = cq.d(voVar, false);
            int i22 = e70Var.P;
            h43 h43VarN11 = e70Var.n();
            xm2 xm2VarA11 = dk2.A(e70Var, xm2VarF3);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, hk2VarD3);
            rd2.L(e70Var, vcVar7, h43VarN11);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i22))) {
                vcVar4 = vcVar12;
                be.p(i22, e70Var, i22, vcVar4);
            } else {
                vcVar4 = vcVar12;
            }
            rd2.L(e70Var, vcVar9, xm2VarA11);
            w30 w30VarA5 = u30.a(ahVar4, toVar2, e70Var, 54);
            int i23 = e70Var.P;
            h43 h43VarN12 = e70Var.n();
            xm2 xm2VarA12 = dk2.A(e70Var, um2Var);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, w30VarA5);
            rd2.L(e70Var, vcVar7, h43VarN12);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i23))) {
                be.p(i23, e70Var, i23, vcVar4);
            }
            rd2.L(e70Var, vcVar9, xm2VarA12);
            vc vcVar13 = vcVar4;
            rp1.h(tb2.s(2131099761, e70Var, 0), "تيليجرام", m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 48.0f), a9.c(4283417599L), 40.0f), null, ahVar3, 0.0f, null, e70Var, 24624, 104);
            tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
            hb4.b("تيليجرام", null, j2, vk4.r(18), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200070, 0, 131026);
            be.r(e70Var, true, true, true);
            tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 10.0f));
            xm2 xm2VarD4 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
            ao3 ao3VarA5 = zn3.a(new ch(10.0f, true, vcVar5), uoVar2, e70Var, 6);
            int i24 = e70Var.P;
            h43 h43VarN13 = e70Var.n();
            xm2 xm2VarA13 = dk2.A(e70Var, xm2VarD4);
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, vcVar6, ao3VarA5);
            rd2.L(e70Var, vcVar7, h43VarN13);
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i24))) {
                be.p(i24, e70Var, i24, vcVar13);
            }
            rd2.L(e70Var, vcVar9, xm2VarA13);
            xm2 xm2VarM182redesignGlassH2RKhps3 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 100.0f), 24.0f, a9.c(4285198474L));
            boolean z5 = i19 == 256;
            Object objN5 = e70Var.N();
            if (z5) {
                ahVar2 = ahVar6;
            } else {
                ahVar2 = ahVar6;
                if (objN5 != ahVar2) {
                    j = 4285198474L;
                }
                xm2 xm2VarF4 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps3, false, null, (ka1) objN5, 7);
                hk2 hk2VarD4 = cq.d(voVar, false);
                i3 = e70Var.P;
                h43 h43VarN14 = e70Var.n();
                xm2 xm2VarA14 = dk2.A(e70Var, xm2VarF4);
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                rd2.L(e70Var, vcVar6, hk2VarD4);
                rd2.L(e70Var, vcVar7, h43VarN14);
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var, i3, vcVar13);
                }
                rd2.L(e70Var, vcVar9, xm2VarA14);
                w30 w30VarA6 = u30.a(ahVar4, toVar2, e70Var, 54);
                i4 = e70Var.P;
                h43 h43VarN15 = e70Var.n();
                xm2 xm2VarA15 = dk2.A(e70Var, um2Var);
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                rd2.L(e70Var, vcVar6, w30VarA6);
                rd2.L(e70Var, vcVar7, h43VarN15);
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var, i4, vcVar13);
                }
                rd2.L(e70Var, vcVar9, xm2VarA15);
                ah ahVar7 = ahVar2;
                rp1.h(tb2.s(2131099764, e70Var, 0), "واتساب", m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 48.0f), a9.c(j), 40.0f), null, ahVar3, 0.0f, null, e70Var, 24624, 104);
                tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                hb4.b("واتساب", null, j2, vk4.r(18), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200070, 0, 131026);
                e70Var.r(true);
                e70Var.r(true);
                xm2 xm2VarM182redesignGlassH2RKhps4 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 100.0f), 24.0f, a9.c(4292948076L));
                z = i19 != 256;
                objN = e70Var.N();
                if (!z || objN == ahVar7) {
                    objN = new jh1(i13, ma1Var);
                    e70Var.i0(objN);
                }
                xm2 xm2VarF5 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps4, false, null, (ka1) objN, 7);
                hk2 hk2VarD5 = cq.d(voVar, false);
                i5 = e70Var.P;
                h43 h43VarN16 = e70Var.n();
                xm2 xm2VarA16 = dk2.A(e70Var, xm2VarF5);
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                rd2.L(e70Var, vcVar6, hk2VarD5);
                rd2.L(e70Var, vcVar7, h43VarN16);
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var, i5, vcVar13);
                }
                rd2.L(e70Var, vcVar9, xm2VarA16);
                w30 w30VarA7 = u30.a(ahVar4, toVar2, e70Var, 54);
                i6 = e70Var.P;
                h43 h43VarN17 = e70Var.n();
                xm2 xm2VarA17 = dk2.A(e70Var, um2Var);
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                rd2.L(e70Var, vcVar6, w30VarA7);
                rd2.L(e70Var, vcVar7, h43VarN17);
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i6))) {
                    be.p(i6, e70Var, i6, vcVar13);
                }
                rd2.L(e70Var, vcVar9, xm2VarA17);
                rp1.h(tb2.s(2131099745, e70Var, 0), "إنستغرام", m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 48.0f), a9.c(4292948076L), 40.0f), null, ahVar3, 0.0f, null, e70Var, 24624, 104);
                tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                hb4.b("إنستغرام", null, j2, vk4.r(18), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200070, 0, 131026);
                e70Var = e70Var;
                e70Var.r(true);
                e70Var.r(true);
                e70Var.r(true);
                e70Var.r(true);
                e70Var.r(true);
            }
            j = 4285198474L;
            objN5 = new jh1(12, ma1Var);
            e70Var.i0(objN5);
            xm2 xm2VarF42 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps3, false, null, (ka1) objN5, 7);
            hk2 hk2VarD42 = cq.d(voVar, false);
            i3 = e70Var.P;
            h43 h43VarN142 = e70Var.n();
            xm2 xm2VarA142 = dk2.A(e70Var, xm2VarF42);
            e70Var.c0();
            if (e70Var.O) {
            }
            rd2.L(e70Var, vcVar6, hk2VarD42);
            rd2.L(e70Var, vcVar7, h43VarN142);
            if (!e70Var.O) {
                be.p(i3, e70Var, i3, vcVar13);
                rd2.L(e70Var, vcVar9, xm2VarA142);
                w30 w30VarA62 = u30.a(ahVar4, toVar2, e70Var, 54);
                i4 = e70Var.P;
                h43 h43VarN152 = e70Var.n();
                xm2 xm2VarA152 = dk2.A(e70Var, um2Var);
                e70Var.c0();
                if (e70Var.O) {
                }
                rd2.L(e70Var, vcVar6, w30VarA62);
                rd2.L(e70Var, vcVar7, h43VarN152);
                if (!e70Var.O) {
                    be.p(i4, e70Var, i4, vcVar13);
                    rd2.L(e70Var, vcVar9, xm2VarA152);
                    ah ahVar72 = ahVar2;
                    rp1.h(tb2.s(2131099764, e70Var, 0), "واتساب", m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 48.0f), a9.c(j), 40.0f), null, ahVar3, 0.0f, null, e70Var, 24624, 104);
                    tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                    hb4.b("واتساب", null, j2, vk4.r(18), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200070, 0, 131026);
                    e70Var.r(true);
                    e70Var.r(true);
                    xm2 xm2VarM182redesignGlassH2RKhps42 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 100.0f), 24.0f, a9.c(4292948076L));
                    if (i19 != 256) {
                    }
                    objN = e70Var.N();
                    if (!z) {
                        objN = new jh1(i13, ma1Var);
                        e70Var.i0(objN);
                        xm2 xm2VarF52 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps42, false, null, (ka1) objN, 7);
                        hk2 hk2VarD52 = cq.d(voVar, false);
                        i5 = e70Var.P;
                        h43 h43VarN162 = e70Var.n();
                        xm2 xm2VarA162 = dk2.A(e70Var, xm2VarF52);
                        e70Var.c0();
                        if (e70Var.O) {
                        }
                        rd2.L(e70Var, vcVar6, hk2VarD52);
                        rd2.L(e70Var, vcVar7, h43VarN162);
                        if (!e70Var.O) {
                            be.p(i5, e70Var, i5, vcVar13);
                            rd2.L(e70Var, vcVar9, xm2VarA162);
                            w30 w30VarA72 = u30.a(ahVar4, toVar2, e70Var, 54);
                            i6 = e70Var.P;
                            h43 h43VarN172 = e70Var.n();
                            xm2 xm2VarA172 = dk2.A(e70Var, um2Var);
                            e70Var.c0();
                            if (e70Var.O) {
                            }
                            rd2.L(e70Var, vcVar6, w30VarA72);
                            rd2.L(e70Var, vcVar7, h43VarN172);
                            if (!e70Var.O) {
                                be.p(i6, e70Var, i6, vcVar13);
                                rd2.L(e70Var, vcVar9, xm2VarA172);
                                rp1.h(tb2.s(2131099745, e70Var, 0), "إنستغرام", m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 48.0f), a9.c(4292948076L), 40.0f), null, ahVar3, 0.0f, null, e70Var, 24624, 104);
                                tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                                hb4.b("إنستغرام", null, j2, vk4.r(18), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var, 200070, 0, 131026);
                                e70Var = e70Var;
                                e70Var.r(true);
                                e70Var.r(true);
                                e70Var.r(true);
                                e70Var.r(true);
                                e70Var.r(true);
                            }
                        }
                    }
                }
            }
        }
        jg3 jg3VarV = e70Var.v();
        if (jg3VarV != null) {
            jg3VarV.d = new kg(str, ka1Var, ma1Var, i, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeRedesignContent$lambda$28$lambda$27$lambda$17$lambda$10$lambda$9(ma1 ma1Var) {
        ma1Var.invoke("youtube");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeRedesignContent$lambda$28$lambda$27$lambda$17$lambda$14$lambda$13(ma1 ma1Var) {
        ma1Var.invoke("telegram");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeRedesignContent$lambda$28$lambda$27$lambda$26$lambda$19$lambda$18(ma1 ma1Var) {
        ma1Var.invoke("whatsapp");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeRedesignContent$lambda$28$lambda$27$lambda$26$lambda$23$lambda$22(ma1 ma1Var) {
        ma1Var.invoke("instagram");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 HomeRedesignContent$lambda$28$lambda$8$lambda$3$lambda$2$lambda$1(String str, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                hb4.b(str, null, RedesignCyan, vk4.r(30), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeRedesignContent$lambda$28$lambda$8$lambda$5$lambda$4(ka1 ka1Var) {
        ka1Var.invoke();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeRedesignContent$lambda$29(String str, ka1 ka1Var, ma1 ma1Var, int i, x60 x60Var, int i2) {
        HomeRedesignContent(str, ka1Var, ma1Var, x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    public static final void HomeScreenRedesign(final double d, int i, final ma1 ma1Var, final ma1 ma1Var2, x60 x60Var, final int i2, final int i3) {
        int i4;
        final int i5;
        ma1Var.getClass();
        ma1Var2.getClass();
        e70 e70Var = (e70) x60Var;
        e70Var.a0(-1421268436);
        if ((i2 & 6) == 0) {
            i4 = (e70Var.c(d) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= e70Var.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= e70Var.i(ma1Var) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= e70Var.i(ma1Var2) ? 2048 : UserVerificationMethods.USER_VERIFY_ALL;
        }
        if ((i4 & 1171) == 1170 && e70Var.E()) {
            e70Var.S();
            i5 = i;
        } else {
            if (i6 != 0) {
                i = 0;
            }
            final int i7 = i;
            fg4.c(t70.l.a(d22.b), rp1.P(-150086292, new ab1() { // from class: ih1
                @Override // defpackage.ab1
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return HomeScreenRedesignKt.HomeScreenRedesign$lambda$147(ma1Var, i7, d, ma1Var2, (x60) obj, iIntValue);
                }
            }, e70Var), e70Var, 56);
            i5 = i7;
        }
        jg3 jg3VarV = e70Var.v();
        if (jg3VarV != null) {
            jg3VarV.d = new ab1() { // from class: kh1
                @Override // defpackage.ab1
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return HomeScreenRedesignKt.HomeScreenRedesign$lambda$148(d, i5, ma1Var, ma1Var2, i2, i3, (x60) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0947  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0964  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x09fa  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0a5b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0a5f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0a9f  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0aa3  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0ac0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0adc  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0b4f  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0b7b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0b7f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0b9c  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0bbd  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0bc1  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0bde  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0bfb  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0c76  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0c7a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0c97  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0cc8  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0cf6  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0cfa  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0d17  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0d38  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0d3c  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0d59  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0d75  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0de8  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0e16  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0e1a  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0e37  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0e58  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0e5c  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0e79  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0e95  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0f21  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0f25  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0f42  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0f85  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0f89  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0fa6  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0fe5  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0fe9  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x1006  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x1027  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x102b  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x1048  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x105a  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x10c1  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x10ed  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x10f1  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x110e  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x112f  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x1133  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x1150  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x1162  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x11c9  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x11f6  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x11fa  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x1217  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x1238  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x123c  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x1259  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x126b  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x12ce  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x12fb  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x12ff  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x131c  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x133d  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x1341  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x135e  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x1370  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x13d3  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x1400  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x1404  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x1421  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x1442  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x1446  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x1463  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x1475  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x14d8  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x1503  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x1507  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x1524  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x1545  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x1549  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x1566  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x1578  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 HomeScreenRedesign$lambda$147(ma1 ma1Var, int i, final double d, ma1 ma1Var2, x60 x60Var, int i2) {
        vc vcVar;
        vc vcVar2;
        s70 s70Var;
        ah ahVar;
        int iT;
        int iT2;
        int iT3;
        int iT4;
        Object objN;
        ah ahVar2;
        int iT5;
        vc vcVar3;
        boolean zG;
        Object objN2;
        int i3;
        ah ahVar3;
        int iT6;
        vc vcVar4;
        int iT7;
        int iT8;
        vc vcVar5;
        int iT9;
        boolean zG2;
        Object objN3;
        int iT10;
        int iT11;
        Object objN4;
        boolean zG3;
        Object objN5;
        int iT12;
        int iT13;
        Object objN6;
        int iT14;
        boolean zG4;
        Object objN7;
        int iT15;
        int iT16;
        Object objN8;
        boolean zG5;
        Object objN9;
        int iT17;
        int iT18;
        Object objN10;
        int iT19;
        int iT20;
        int iT21;
        int iT22;
        Object objN11;
        boolean zG6;
        Object objN12;
        boolean z;
        int iT23;
        int iT24;
        Object objN13;
        boolean zG7;
        Object objN14;
        int iT25;
        int iT26;
        Object objN15;
        boolean zG8;
        Object objN16;
        int iT27;
        int iT28;
        Object objN17;
        boolean zG9;
        Object objN18;
        int iT29;
        int iT30;
        Object objN19;
        boolean zG10;
        Object objN20;
        int iT31;
        int iT32;
        Object objN21;
        vc vcVar6 = vc.r;
        if ((i2 & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                int i4 = 14;
                xm2 xm2VarA = androidx.compose.foundation.a.a(androidx.compose.foundation.layout.d.c(um2Var), ah.v(x20.c0(c30.a(RedesignBgTop), c30.a(RedesignBgMid), c30.a(RedesignBgBottom)), 0.0f, 0.0f, 14), null, 6);
                WeakHashMap weakHashMap = wq4.v;
                si4 si4Var = s92.g(x60Var).k;
                rd3 rd3Var = yq4.a;
                xm2 xm2VarJ = dk2.j(xm2VarA, new gd(si4Var, 8));
                hk2 hk2VarD = cq.d(x74.d, false);
                int iT33 = d02.t(x60Var);
                e70 e70Var2 = (e70) x60Var;
                h43 h43VarA = e70Var2.A();
                xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarJ);
                s60.h.getClass();
                s70 s70Var2 = r60.b;
                e70Var2.c0();
                if (e70Var2.D()) {
                    e70Var2.m(s70Var2);
                } else {
                    e70Var2.l0();
                }
                vc vcVar7 = r60.e;
                rd2.L(e70Var2, vcVar7, hk2VarD);
                vc vcVar8 = r60.d;
                rd2.L(e70Var2, vcVar8, h43VarA);
                vc vcVar9 = r60.f;
                if (e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT33))) {
                    be.p(iT33, e70Var2, iT33, vcVar9);
                }
                vc vcVar10 = r60.c;
                rd2.L(e70Var2, vcVar10, xm2VarA2);
                xm2 xm2VarV = ka2.V(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.c(um2Var), 12.0f, 0.0f, 2), ka2.G(e70Var2));
                zg zgVar = d02.c;
                to toVar = x74.w;
                w30 w30VarA = u30.a(zgVar, toVar, e70Var2, 0);
                int iT34 = d02.t(e70Var2);
                h43 h43VarA2 = e70Var2.A();
                xm2 xm2VarA3 = dk2.A(e70Var2, xm2VarV);
                e70Var2.c0();
                if (e70Var2.D()) {
                    e70Var2.m(s70Var2);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar7, w30VarA);
                rd2.L(e70Var2, vcVar8, h43VarA2);
                if (e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT34))) {
                    be.p(iT34, e70Var2, iT34, vcVar9);
                }
                rd2.L(e70Var2, vcVar10, xm2VarA3);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 8.0f));
                xm2 xm2VarL = androidx.compose.foundation.layout.a.l(m183redesignGlassH2RKhps$default(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 56.0f), 22.0f, 0L, 2, null), 8.0f, 0.0f, 2);
                uo uoVar = x74.u;
                ah ahVar4 = d02.f;
                ao3 ao3VarA = zn3.a(ahVar4, uoVar, e70Var2, 54);
                int iT35 = d02.t(e70Var2);
                h43 h43VarA3 = e70Var2.A();
                xm2 xm2VarA4 = dk2.A(e70Var2, xm2VarL);
                e70Var2.c0();
                if (e70Var2.D()) {
                    e70Var2.m(s70Var2);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar7, ao3VarA);
                rd2.L(e70Var2, vcVar8, h43VarA3);
                if (e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT35))) {
                    be.p(iT35, e70Var2, iT35, vcVar9);
                }
                rd2.L(e70Var2, vcVar10, xm2VarA4);
                xm2 xm2VarM183redesignGlassH2RKhps$default = m183redesignGlassH2RKhps$default(androidx.compose.foundation.layout.d.k(um2Var, 40.0f), 14.0f, 0L, 2, null);
                boolean zG11 = e70Var2.g(ma1Var);
                Object objN22 = e70Var2.N();
                ah ahVar5 = v60.a;
                if (zG11 || objN22 == ahVar5) {
                    objN22 = new jh1(9, ma1Var);
                    e70Var2.i0(objN22);
                }
                xm2 xm2VarF = androidx.compose.foundation.a.f(xm2VarM183redesignGlassH2RKhps$default, false, null, (ka1) objN22, 7);
                vo voVar = x74.o;
                hk2 hk2VarD2 = cq.d(voVar, false);
                int iT36 = d02.t(e70Var2);
                h43 h43VarA4 = e70Var2.A();
                xm2 xm2VarA5 = dk2.A(e70Var2, xm2VarF);
                e70Var2.c0();
                if (e70Var2.D()) {
                    e70Var2.m(s70Var2);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar7, hk2VarD2);
                rd2.L(e70Var2, vcVar8, h43VarA4);
                if (e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT36))) {
                    be.p(iT36, e70Var2, iT36, vcVar9);
                }
                rd2.L(e70Var2, vcVar10, xm2VarA5);
                xm2 xm2VarK = androidx.compose.foundation.layout.d.k(um2Var, 18.0f);
                Object objN23 = e70Var2.N();
                int i5 = 24;
                if (objN23 == ahVar5) {
                    objN23 = new ua0(i5);
                    e70Var2.i0(objN23);
                }
                je1.c(xm2VarK, (ma1) objN23, e70Var2, 54);
                e70Var2.t();
                ao3 ao3VarA2 = zn3.a(new ch(8.0f, true, vcVar6), uoVar, e70Var2, 54);
                int iT37 = d02.t(e70Var2);
                h43 h43VarA5 = e70Var2.A();
                xm2 xm2VarA6 = dk2.A(e70Var2, um2Var);
                e70Var2.c0();
                if (e70Var2.D()) {
                    e70Var2.m(s70Var2);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar7, ao3VarA2);
                rd2.L(e70Var2, vcVar8, h43VarA5);
                if (e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT37))) {
                    be.p(iT37, e70Var2, iT37, vcVar9);
                }
                rd2.L(e70Var2, vcVar10, xm2VarA6);
                long j = RedesignTextWhite;
                long jR = vk4.r(24);
                j71 j71Var = j71.f;
                hb4.b("السوري معك", null, j, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                xm2 xm2VarK2 = androidx.compose.foundation.layout.d.k(um2Var, 34.0f);
                long j2 = RedesignIce;
                xm2 xm2VarM184redesignGlowBehindHht5A8o = m184redesignGlowBehindHht5A8o(xm2VarK2, j2, 28.0f);
                Object objN24 = e70Var2.N();
                if (objN24 == ahVar5) {
                    vcVar = vcVar9;
                    objN24 = new ua0(29);
                    e70Var2.i0(objN24);
                } else {
                    vcVar = vcVar9;
                }
                je1.c(xm2VarM184redesignGlowBehindHht5A8o, (ma1) objN24, e70Var2, 48);
                e70Var2.t();
                hk2 hk2VarD3 = cq.d(x74.f, false);
                int iT38 = d02.t(e70Var2);
                h43 h43VarA6 = e70Var2.A();
                xm2 xm2VarA7 = dk2.A(e70Var2, um2Var);
                e70Var2.c0();
                if (e70Var2.D()) {
                    e70Var2.m(s70Var2);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar7, hk2VarD3);
                rd2.L(e70Var2, vcVar8, h43VarA6);
                if (e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT38))) {
                    vcVar2 = vcVar;
                    be.p(iT38, e70Var2, iT38, vcVar2);
                } else {
                    vcVar2 = vcVar;
                }
                rd2.L(e70Var2, vcVar10, xm2VarA7);
                xm2 xm2VarM183redesignGlassH2RKhps$default2 = m183redesignGlassH2RKhps$default(androidx.compose.foundation.layout.d.k(um2Var, 40.0f), 14.0f, 0L, 2, null);
                boolean zG12 = e70Var2.g(ma1Var);
                Object objN25 = e70Var2.N();
                int i6 = 5;
                if (zG12 || objN25 == ahVar5) {
                    objN25 = new jh1(i6, ma1Var);
                    e70Var2.i0(objN25);
                }
                xm2 xm2VarF2 = androidx.compose.foundation.a.f(xm2VarM183redesignGlassH2RKhps$default2, false, null, (ka1) objN25, 7);
                hk2 hk2VarD4 = cq.d(voVar, false);
                int iT39 = d02.t(e70Var2);
                h43 h43VarA7 = e70Var2.A();
                xm2 xm2VarA8 = dk2.A(e70Var2, xm2VarF2);
                e70Var2.c0();
                if (e70Var2.D()) {
                    e70Var2.m(s70Var2);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar7, hk2VarD4);
                rd2.L(e70Var2, vcVar8, h43VarA7);
                if (e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT39))) {
                    be.p(iT39, e70Var2, iT39, vcVar2);
                }
                rd2.L(e70Var2, vcVar10, xm2VarA8);
                rp1.h(tb2.s(2131099726, e70Var2, 0), "الإشعارات", androidx.compose.foundation.layout.d.k(um2Var, 28.0f), null, o90.b, 0.0f, null, e70Var2, 25008, 104);
                e70Var2.t();
                AppChromeKt.NotificationBadge(i, androidx.compose.foundation.layout.a.g(um2Var, 6.0f, -6.0f), e70Var2, 48, 0);
                e70Var2.t();
                e70Var2.t();
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                xm2 xm2VarF3 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 190.0f);
                long j3 = RedesignViolet;
                xm2 xm2VarA9 = androidx.compose.foundation.a.a(m182redesignGlassH2RKhps(xm2VarF3, 28.0f, j3), ah.r(x20.c0(c30.a(c30.c(0.9f, a9.c(4282067596L))), c30.a(c30.c(0.9f, a9.c(4279902029L)))), 0L, 0L, 14), null, 6);
                long j4 = RedesignLilac;
                c30 c30VarA = c30.a(c30.c(0.8f, j4));
                c30 c30VarA2 = c30.a(c30.c(0.9f, j3));
                long j5 = c30.d;
                xm2 xm2VarK3 = androidx.compose.foundation.layout.a.k(iy.i(xm2VarA9, 1.5f, ah.r(x20.c0(c30VarA, c30VarA2, c30.a(c30.c(0.3f, j5)), c30.a(c30.c(0.8f, j3))), 0L, 0L, 14), wn3.b(28.0f)), 16.0f, 14.0f);
                ao3 ao3VarA3 = zn3.a(ahVar4, uoVar, e70Var2, 54);
                int iT40 = d02.t(e70Var2);
                h43 h43VarA8 = e70Var2.A();
                xm2 xm2VarA10 = dk2.A(e70Var2, xm2VarK3);
                e70Var2.c0();
                if (e70Var2.D()) {
                    s70Var = s70Var2;
                    e70Var2.m(s70Var);
                } else {
                    s70Var = s70Var2;
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar7, ao3VarA3);
                rd2.L(e70Var2, vcVar8, h43VarA8);
                if (e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT40))) {
                    be.p(iT40, e70Var2, iT40, vcVar2);
                }
                rd2.L(e70Var2, vcVar10, xm2VarA10);
                co3 co3Var = co3.a;
                xm2 xm2VarB = co3Var.b(1.0f, true);
                ah ahVar6 = d02.d;
                w30 w30VarA2 = u30.a(ahVar6, toVar, e70Var2, 54);
                int iT41 = d02.t(e70Var2);
                h43 h43VarA9 = e70Var2.A();
                xm2 xm2VarA11 = dk2.A(e70Var2, xm2VarB);
                e70Var2.c0();
                if (e70Var2.D()) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar7, w30VarA2);
                rd2.L(e70Var2, vcVar8, h43VarA9);
                if (e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT41))) {
                    be.p(iT41, e70Var2, iT41, vcVar2);
                }
                rd2.L(e70Var2, vcVar10, xm2VarA11);
                hb4.b("خدمات التواصل\nالاجتماعي", null, j5, vk4.r(32), j71Var, null, 0L, null, null, vk4.r(40), 0, false, 0, 0, null, e70Var2, 200070, 6, 130002);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 14.0f));
                xm2 xm2VarC = androidx.compose.foundation.a.c(m182redesignGlassH2RKhps(um2Var, 24.0f, j4), c30.c(0.25f, j4));
                boolean zG13 = e70Var2.g(ma1Var);
                Object objN26 = e70Var2.N();
                if (zG13) {
                    ahVar = ahVar5;
                } else {
                    ahVar = ahVar5;
                    if (objN26 == ahVar) {
                    }
                    xm2 xm2VarK4 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarC, false, null, (ka1) objN26, 7), 18.0f, 9.0f);
                    hk2 hk2VarD5 = cq.d(voVar, false);
                    iT = d02.t(e70Var2);
                    h43 h43VarA10 = e70Var2.A();
                    xm2 xm2VarA12 = dk2.A(e70Var2, xm2VarK4);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD5);
                    rd2.L(e70Var2, vcVar8, h43VarA10);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT))) {
                        be.p(iT, e70Var2, iT, vcVar2);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA12);
                    ao3 ao3VarA4 = zn3.a(new ch(6.0f, true, vcVar6), uoVar, e70Var2, 54);
                    iT2 = d02.t(e70Var2);
                    h43 h43VarA11 = e70Var2.A();
                    xm2 xm2VarA13 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar7, ao3VarA4);
                    rd2.L(e70Var2, vcVar8, h43VarA11);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT2))) {
                        be.p(iT2, e70Var2, iT2, vcVar2);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA13);
                    hb4.b("استكشف الخدمات", null, j5, vk4.r(15), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    hb4.b("‹", null, j5, vk4.r(18), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    e70Var2.t();
                    iu0 iu0Var = t70.l;
                    d22 d22Var = d22.a;
                    fg4.c(iu0Var.a(d22Var), ComposableSingletons$HomeScreenRedesignKt.INSTANCE.getLambda$1403127861$app(), e70Var2, 56);
                    e70Var2.t();
                    xm2 xm2VarL2 = androidx.compose.foundation.layout.a.l(m183redesignGlassH2RKhps$default(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 80.0f), 22.0f, 0L, 2, null), 16.0f, 0.0f, 2);
                    ao3 ao3VarA5 = zn3.a(ahVar4, uoVar, e70Var2, 54);
                    iT3 = d02.t(e70Var2);
                    h43 h43VarA12 = e70Var2.A();
                    xm2 xm2VarA14 = dk2.A(e70Var2, xm2VarL2);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar7, ao3VarA5);
                    rd2.L(e70Var2, vcVar8, h43VarA12);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT3))) {
                        be.p(iT3, e70Var2, iT3, vcVar2);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA14);
                    ao3 ao3VarA6 = zn3.a(new ch(12.0f, true, vcVar6), uoVar, e70Var2, 54);
                    iT4 = d02.t(e70Var2);
                    h43 h43VarA13 = e70Var2.A();
                    xm2 xm2VarA15 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar7, ao3VarA6);
                    rd2.L(e70Var2, vcVar8, h43VarA13);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT4))) {
                        be.p(iT4, e70Var2, iT4, vcVar2);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA15);
                    xm2 xm2VarM184redesignGlowBehindHht5A8o2 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 52.0f), j3, 34.0f);
                    objN = e70Var2.N();
                    if (objN != ahVar) {
                        ahVar2 = ahVar4;
                        objN = new lh1(0);
                        e70Var2.i0(objN);
                    } else {
                        ahVar2 = ahVar4;
                    }
                    je1.c(xm2VarM184redesignGlowBehindHht5A8o2, (ma1) objN, e70Var2, 48);
                    w30 w30VarA3 = u30.a(ahVar6, toVar, e70Var2, 6);
                    iT5 = d02.t(e70Var2);
                    h43 h43VarA14 = e70Var2.A();
                    xm2 xm2VarA16 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA3);
                    rd2.L(e70Var2, vcVar8, h43VarA14);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT5))) {
                        be.p(iT5, e70Var2, iT5, vcVar2);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA16);
                    long j6 = RedesignMuted;
                    long jR2 = vk4.r(14);
                    j71 j71Var2 = j71.d;
                    hb4.b("رصيدي", null, j6, jR2, j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    fg4.c(iu0Var.a(d22Var), rp1.P(1778126906, new ab1() { // from class: mh1
                        @Override // defpackage.ab1
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return HomeScreenRedesignKt.HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$63$lambda$58$lambda$57$lambda$56(d, (x60) obj, iIntValue);
                        }
                    }, e70Var2), e70Var2, 56);
                    e70Var2.t();
                    e70Var2.t();
                    vcVar3 = vcVar2;
                    cq.a(androidx.compose.foundation.a.c(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(um2Var, 1.0f), 44.0f), c30.c(0.12f, j5)), e70Var2, 6);
                    xm2 xm2VarC2 = androidx.compose.foundation.a.c(m182redesignGlassH2RKhps(um2Var, 20.0f, j2), c30.c(0.15f, j2));
                    zG = e70Var2.g(ma1Var);
                    objN2 = e70Var2.N();
                    if (!zG || objN2 == ahVar) {
                        i3 = 7;
                        objN2 = new jh1(i3, ma1Var);
                        e70Var2.i0(objN2);
                    } else {
                        i3 = 7;
                    }
                    ahVar3 = ahVar;
                    xm2 xm2VarK5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarC2, false, null, (ka1) objN2, i3), 14.0f, 8.0f);
                    hk2 hk2VarD6 = cq.d(voVar, false);
                    iT6 = d02.t(e70Var2);
                    h43 h43VarA15 = e70Var2.A();
                    xm2 xm2VarA17 = dk2.A(e70Var2, xm2VarK5);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD6);
                    rd2.L(e70Var2, vcVar8, h43VarA15);
                    if (e70Var2.D() && rp1.l(e70Var2.N(), Integer.valueOf(iT6))) {
                        vcVar4 = vcVar3;
                    } else {
                        vcVar4 = vcVar3;
                        be.p(iT6, e70Var2, iT6, vcVar4);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA17);
                    ao3 ao3VarA7 = zn3.a(new ch(4.0f, true, vcVar6), uoVar, e70Var2, 54);
                    iT7 = d02.t(e70Var2);
                    h43 h43VarA16 = e70Var2.A();
                    xm2 xm2VarA18 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar7, ao3VarA7);
                    rd2.L(e70Var2, vcVar8, h43VarA16);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT7))) {
                        be.p(iT7, e70Var2, iT7, vcVar4);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA18);
                    hb4.b("عرض المحفظة", null, j5, vk4.r(14), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    hb4.b("‹", null, j5, vk4.r(16), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    e70Var2.t();
                    xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                    w30 w30VarA4 = u30.a(zgVar, toVar, e70Var2, 0);
                    iT8 = d02.t(e70Var2);
                    h43 h43VarA17 = e70Var2.A();
                    xm2 xm2VarA19 = dk2.A(e70Var2, xm2VarD);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA4);
                    rd2.L(e70Var2, vcVar8, h43VarA17);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT8))) {
                        be.p(iT8, e70Var2, iT8, vcVar4);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA19);
                    vcVar5 = vcVar4;
                    s70 s70Var3 = s70Var;
                    ah ahVar7 = ahVar2;
                    hb4.b("قنواتي", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 4.0f, 0.0f, 12.0f, 5), j, vk4.r(26), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200118, 0, 131024);
                    xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                    ch chVar = new ch(12.0f, true, vcVar6);
                    uo uoVar2 = x74.t;
                    ao3 ao3VarA8 = zn3.a(chVar, uoVar2, e70Var2, 6);
                    iT9 = d02.t(e70Var2);
                    h43 h43VarA18 = e70Var2.A();
                    xm2 xm2VarA20 = dk2.A(e70Var2, xm2VarD2);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, ao3VarA8);
                    rd2.L(e70Var2, vcVar8, h43VarA18);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT9))) {
                        be.p(iT9, e70Var2, iT9, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA20);
                    xm2 xm2VarM182redesignGlassH2RKhps = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 128.0f), 26.0f, a9.c(4294921566L));
                    zG2 = e70Var2.g(ma1Var2);
                    objN3 = e70Var2.N();
                    if (!zG2 || objN3 == ahVar3) {
                        objN3 = new jh1(8, ma1Var2);
                        e70Var2.i0(objN3);
                    }
                    xm2 xm2VarF4 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps, false, null, (ka1) objN3, 7);
                    hk2 hk2VarD7 = cq.d(voVar, false);
                    iT10 = d02.t(e70Var2);
                    h43 h43VarA19 = e70Var2.A();
                    xm2 xm2VarA21 = dk2.A(e70Var2, xm2VarF4);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD7);
                    rd2.L(e70Var2, vcVar8, h43VarA19);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT10))) {
                        be.p(iT10, e70Var2, iT10, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA21);
                    to toVar2 = x74.x;
                    w30 w30VarA5 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT11 = d02.t(e70Var2);
                    h43 h43VarA20 = e70Var2.A();
                    xm2 xm2VarA22 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA5);
                    rd2.L(e70Var2, vcVar8, h43VarA20);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT11))) {
                        be.p(iT11, e70Var2, iT11, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA22);
                    xm2 xm2VarM184redesignGlowBehindHht5A8o3 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 72.0f), a9.c(4294921566L), 64.0f);
                    objN4 = e70Var2.N();
                    if (objN4 == ahVar3) {
                        objN4 = new lh1(1);
                        e70Var2.i0(objN4);
                    }
                    je1.c(xm2VarM184redesignGlowBehindHht5A8o3, (ma1) objN4, e70Var2, 48);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                    hb4.b("يوتيوب", null, j5, vk4.r(24), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    xm2 xm2VarM182redesignGlassH2RKhps2 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 128.0f), 26.0f, a9.c(4283417599L));
                    zG3 = e70Var2.g(ma1Var2);
                    objN5 = e70Var2.N();
                    if (!zG3 || objN5 == ahVar3) {
                        objN5 = new jh1(i4, ma1Var2);
                        e70Var2.i0(objN5);
                    }
                    xm2 xm2VarF5 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps2, false, null, (ka1) objN5, 7);
                    hk2 hk2VarD8 = cq.d(voVar, false);
                    iT12 = d02.t(e70Var2);
                    h43 h43VarA21 = e70Var2.A();
                    xm2 xm2VarA23 = dk2.A(e70Var2, xm2VarF5);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD8);
                    rd2.L(e70Var2, vcVar8, h43VarA21);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT12))) {
                        be.p(iT12, e70Var2, iT12, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA23);
                    w30 w30VarA6 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT13 = d02.t(e70Var2);
                    h43 h43VarA22 = e70Var2.A();
                    xm2 xm2VarA24 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA6);
                    rd2.L(e70Var2, vcVar8, h43VarA22);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT13))) {
                        be.p(iT13, e70Var2, iT13, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA24);
                    xm2 xm2VarM184redesignGlowBehindHht5A8o4 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 72.0f), a9.c(4283417599L), 64.0f);
                    objN6 = e70Var2.N();
                    int i7 = 4;
                    if (objN6 == ahVar3) {
                        objN6 = new lh1(i7);
                        e70Var2.i0(objN6);
                    }
                    je1.c(xm2VarM184redesignGlowBehindHht5A8o4, (ma1) objN6, e70Var2, 48);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                    hb4.b("تيليجرام", null, j5, vk4.r(24), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    e70Var2.t();
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                    xm2 xm2VarD3 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                    ao3 ao3VarA9 = zn3.a(new ch(12.0f, true, vcVar6), uoVar2, e70Var2, 6);
                    iT14 = d02.t(e70Var2);
                    h43 h43VarA23 = e70Var2.A();
                    xm2 xm2VarA25 = dk2.A(e70Var2, xm2VarD3);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, ao3VarA9);
                    rd2.L(e70Var2, vcVar8, h43VarA23);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT14))) {
                        be.p(iT14, e70Var2, iT14, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA25);
                    xm2 xm2VarM182redesignGlassH2RKhps3 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 128.0f), 26.0f, a9.c(4285198474L));
                    zG4 = e70Var2.g(ma1Var2);
                    objN7 = e70Var2.N();
                    if (!zG4 || objN7 == ahVar3) {
                        objN7 = new jh1(15, ma1Var2);
                        e70Var2.i0(objN7);
                    }
                    xm2 xm2VarF6 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps3, false, null, (ka1) objN7, 7);
                    hk2 hk2VarD9 = cq.d(voVar, false);
                    iT15 = d02.t(e70Var2);
                    h43 h43VarA24 = e70Var2.A();
                    xm2 xm2VarA26 = dk2.A(e70Var2, xm2VarF6);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD9);
                    rd2.L(e70Var2, vcVar8, h43VarA24);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT15))) {
                        be.p(iT15, e70Var2, iT15, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA26);
                    w30 w30VarA7 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT16 = d02.t(e70Var2);
                    h43 h43VarA25 = e70Var2.A();
                    xm2 xm2VarA27 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA7);
                    rd2.L(e70Var2, vcVar8, h43VarA25);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT16))) {
                        be.p(iT16, e70Var2, iT16, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA27);
                    xm2 xm2VarM184redesignGlowBehindHht5A8o5 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 72.0f), a9.c(4285198474L), 64.0f);
                    objN8 = e70Var2.N();
                    if (objN8 == ahVar3) {
                        objN8 = new lh1(5);
                        e70Var2.i0(objN8);
                    }
                    je1.c(xm2VarM184redesignGlowBehindHht5A8o5, (ma1) objN8, e70Var2, 48);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                    hb4.b("واتساب", null, j5, vk4.r(24), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    xm2 xm2VarM182redesignGlassH2RKhps4 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 128.0f), 26.0f, a9.c(4292948076L));
                    zG5 = e70Var2.g(ma1Var2);
                    objN9 = e70Var2.N();
                    if (!zG5 || objN9 == ahVar3) {
                        objN9 = new jh1(16, ma1Var2);
                        e70Var2.i0(objN9);
                    }
                    xm2 xm2VarF7 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps4, false, null, (ka1) objN9, 7);
                    hk2 hk2VarD10 = cq.d(voVar, false);
                    iT17 = d02.t(e70Var2);
                    h43 h43VarA26 = e70Var2.A();
                    xm2 xm2VarA28 = dk2.A(e70Var2, xm2VarF7);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD10);
                    rd2.L(e70Var2, vcVar8, h43VarA26);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT17))) {
                        be.p(iT17, e70Var2, iT17, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA28);
                    w30 w30VarA8 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT18 = d02.t(e70Var2);
                    h43 h43VarA27 = e70Var2.A();
                    xm2 xm2VarA29 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA8);
                    rd2.L(e70Var2, vcVar8, h43VarA27);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT18))) {
                        be.p(iT18, e70Var2, iT18, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA29);
                    xm2 xm2VarM184redesignGlowBehindHht5A8o6 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 72.0f), a9.c(4292948076L), 64.0f);
                    objN10 = e70Var2.N();
                    if (objN10 == ahVar3) {
                        objN10 = new lh1(6);
                        e70Var2.i0(objN10);
                    }
                    je1.c(xm2VarM184redesignGlowBehindHht5A8o6, (ma1) objN10, e70Var2, 48);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                    hb4.b("إنستغرام", null, j5, vk4.r(24), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    e70Var2.t();
                    e70Var2.t();
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                    e70Var2.t();
                    xm2 xm2VarL3 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.b.a.a(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), x74.r), 12.0f, 0.0f, 2);
                    w30 w30VarA9 = u30.a(zgVar, toVar, e70Var2, 0);
                    iT19 = d02.t(e70Var2);
                    h43 h43VarA28 = e70Var2.A();
                    xm2 xm2VarA30 = dk2.A(e70Var2, xm2VarL3);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA9);
                    rd2.L(e70Var2, vcVar8, h43VarA28);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT19))) {
                        be.p(iT19, e70Var2, iT19, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA30);
                    xm2 xm2VarJ2 = androidx.compose.foundation.layout.a.j(m183redesignGlassH2RKhps$default(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 76.0f), 24.0f, 0L, 2, null), 6.0f);
                    ao3 ao3VarA10 = zn3.a(ahVar7, uoVar, e70Var2, 54);
                    iT20 = d02.t(e70Var2);
                    h43 h43VarA29 = e70Var2.A();
                    xm2 xm2VarA31 = dk2.A(e70Var2, xm2VarJ2);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, ao3VarA10);
                    rd2.L(e70Var2, vcVar8, h43VarA29);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT20))) {
                        be.p(iT20, e70Var2, iT20, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA31);
                    xm2 xm2VarC3 = androidx.compose.foundation.a.c(m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true)), 18.0f, j3), c30.c(0.3f, j3));
                    hk2 hk2VarD11 = cq.d(voVar, false);
                    iT21 = d02.t(e70Var2);
                    h43 h43VarA30 = e70Var2.A();
                    xm2 xm2VarA32 = dk2.A(e70Var2, xm2VarC3);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD11);
                    rd2.L(e70Var2, vcVar8, h43VarA30);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT21))) {
                        be.p(iT21, e70Var2, iT21, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA32);
                    w30 w30VarA10 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT22 = d02.t(e70Var2);
                    h43 h43VarA31 = e70Var2.A();
                    xm2 xm2VarA33 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA10);
                    rd2.L(e70Var2, vcVar8, h43VarA31);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT22))) {
                        be.p(iT22, e70Var2, iT22, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA33);
                    xm2 xm2VarK6 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                    objN11 = e70Var2.N();
                    if (objN11 == ahVar3) {
                        objN11 = new lh1(7);
                        e70Var2.i0(objN11);
                    }
                    je1.c(xm2VarK6, (ma1) objN11, e70Var2, 54);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                    hb4.b("الرئيسية", null, j5, vk4.r(11), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    xm2 xm2VarC4 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                    zG6 = e70Var2.g(ma1Var);
                    objN12 = e70Var2.N();
                    if (!zG6 || objN12 == ahVar3) {
                        z = false;
                        objN12 = new jh1(0 == true ? 1 : 0, ma1Var);
                        e70Var2.i0(objN12);
                    } else {
                        z = false;
                    }
                    xm2 xm2VarF8 = androidx.compose.foundation.a.f(xm2VarC4, z, null, (ka1) objN12, 7);
                    hk2 hk2VarD12 = cq.d(voVar, z);
                    iT23 = d02.t(e70Var2);
                    h43 h43VarA32 = e70Var2.A();
                    xm2 xm2VarA34 = dk2.A(e70Var2, xm2VarF8);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD12);
                    rd2.L(e70Var2, vcVar8, h43VarA32);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT23))) {
                        be.p(iT23, e70Var2, iT23, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA34);
                    w30 w30VarA11 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT24 = d02.t(e70Var2);
                    h43 h43VarA33 = e70Var2.A();
                    xm2 xm2VarA35 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA11);
                    rd2.L(e70Var2, vcVar8, h43VarA33);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT24))) {
                        be.p(iT24, e70Var2, iT24, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA35);
                    xm2 xm2VarK7 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                    objN13 = e70Var2.N();
                    if (objN13 == ahVar3) {
                        objN13 = new ua0(23);
                        e70Var2.i0(objN13);
                    }
                    je1.c(xm2VarK7, (ma1) objN13, e70Var2, 54);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                    hb4.b("المتجر", null, j6, vk4.r(11), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    xm2 xm2VarC5 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                    zG7 = e70Var2.g(ma1Var);
                    objN14 = e70Var2.N();
                    if (!zG7 || objN14 == ahVar3) {
                        objN14 = new jh1(1, ma1Var);
                        e70Var2.i0(objN14);
                    }
                    xm2 xm2VarF9 = androidx.compose.foundation.a.f(xm2VarC5, false, null, (ka1) objN14, 7);
                    hk2 hk2VarD13 = cq.d(voVar, false);
                    iT25 = d02.t(e70Var2);
                    h43 h43VarA34 = e70Var2.A();
                    xm2 xm2VarA36 = dk2.A(e70Var2, xm2VarF9);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD13);
                    rd2.L(e70Var2, vcVar8, h43VarA34);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT25))) {
                        be.p(iT25, e70Var2, iT25, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA36);
                    w30 w30VarA12 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT26 = d02.t(e70Var2);
                    h43 h43VarA35 = e70Var2.A();
                    xm2 xm2VarA37 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA12);
                    rd2.L(e70Var2, vcVar8, h43VarA35);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT26))) {
                        be.p(iT26, e70Var2, iT26, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA37);
                    xm2 xm2VarK8 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                    objN15 = e70Var2.N();
                    if (objN15 == ahVar3) {
                        objN15 = new ua0(25);
                        e70Var2.i0(objN15);
                    }
                    je1.c(xm2VarK8, (ma1) objN15, e70Var2, 54);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                    hb4.b("الخدمات", null, j6, vk4.r(11), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    xm2 xm2VarC6 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                    zG8 = e70Var2.g(ma1Var);
                    objN16 = e70Var2.N();
                    if (!zG8 || objN16 == ahVar3) {
                        objN16 = new jh1(2, ma1Var);
                        e70Var2.i0(objN16);
                    }
                    xm2 xm2VarF10 = androidx.compose.foundation.a.f(xm2VarC6, false, null, (ka1) objN16, 7);
                    hk2 hk2VarD14 = cq.d(voVar, false);
                    iT27 = d02.t(e70Var2);
                    h43 h43VarA36 = e70Var2.A();
                    xm2 xm2VarA38 = dk2.A(e70Var2, xm2VarF10);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD14);
                    rd2.L(e70Var2, vcVar8, h43VarA36);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT27))) {
                        be.p(iT27, e70Var2, iT27, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA38);
                    w30 w30VarA13 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT28 = d02.t(e70Var2);
                    h43 h43VarA37 = e70Var2.A();
                    xm2 xm2VarA39 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA13);
                    rd2.L(e70Var2, vcVar8, h43VarA37);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT28))) {
                        be.p(iT28, e70Var2, iT28, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA39);
                    xm2 xm2VarK9 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                    objN17 = e70Var2.N();
                    if (objN17 == ahVar3) {
                        objN17 = new ua0(26);
                        e70Var2.i0(objN17);
                    }
                    je1.c(xm2VarK9, (ma1) objN17, e70Var2, 54);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                    hb4.b("الأدوات", null, j6, vk4.r(11), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    xm2 xm2VarC7 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                    zG9 = e70Var2.g(ma1Var);
                    objN18 = e70Var2.N();
                    if (!zG9 || objN18 == ahVar3) {
                        objN18 = new jh1(3, ma1Var);
                        e70Var2.i0(objN18);
                    }
                    xm2 xm2VarF11 = androidx.compose.foundation.a.f(xm2VarC7, false, null, (ka1) objN18, 7);
                    hk2 hk2VarD15 = cq.d(voVar, false);
                    iT29 = d02.t(e70Var2);
                    h43 h43VarA38 = e70Var2.A();
                    xm2 xm2VarA40 = dk2.A(e70Var2, xm2VarF11);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD15);
                    rd2.L(e70Var2, vcVar8, h43VarA38);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT29))) {
                        be.p(iT29, e70Var2, iT29, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA40);
                    w30 w30VarA14 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT30 = d02.t(e70Var2);
                    h43 h43VarA39 = e70Var2.A();
                    xm2 xm2VarA41 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA14);
                    rd2.L(e70Var2, vcVar8, h43VarA39);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT30))) {
                        be.p(iT30, e70Var2, iT30, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA41);
                    xm2 xm2VarK10 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                    objN19 = e70Var2.N();
                    if (objN19 == ahVar3) {
                        objN19 = new ua0(27);
                        e70Var2.i0(objN19);
                    }
                    je1.c(xm2VarK10, (ma1) objN19, e70Var2, 54);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                    hb4.b("الكورسات", null, j6, vk4.r(11), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    xm2 xm2VarC8 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                    zG10 = e70Var2.g(ma1Var);
                    objN20 = e70Var2.N();
                    if (!zG10 || objN20 == ahVar3) {
                        objN20 = new jh1(4, ma1Var);
                        e70Var2.i0(objN20);
                    }
                    xm2 xm2VarF12 = androidx.compose.foundation.a.f(xm2VarC8, false, null, (ka1) objN20, 7);
                    hk2 hk2VarD16 = cq.d(voVar, false);
                    iT31 = d02.t(e70Var2);
                    h43 h43VarA40 = e70Var2.A();
                    xm2 xm2VarA42 = dk2.A(e70Var2, xm2VarF12);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, hk2VarD16);
                    rd2.L(e70Var2, vcVar8, h43VarA40);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT31))) {
                        be.p(iT31, e70Var2, iT31, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA42);
                    w30 w30VarA15 = u30.a(ahVar6, toVar2, e70Var2, 54);
                    iT32 = d02.t(e70Var2);
                    h43 h43VarA41 = e70Var2.A();
                    xm2 xm2VarA43 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var3);
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA15);
                    rd2.L(e70Var2, vcVar8, h43VarA41);
                    if (!e70Var2.D() || !rp1.l(e70Var2.N(), Integer.valueOf(iT32))) {
                        be.p(iT32, e70Var2, iT32, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA43);
                    xm2 xm2VarK11 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                    objN21 = e70Var2.N();
                    if (objN21 == ahVar3) {
                        objN21 = new ua0(28);
                        e70Var2.i0(objN21);
                    }
                    je1.c(xm2VarK11, (ma1) objN21, e70Var2, 54);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                    hb4.b("تحديات", null, j6, vk4.r(11), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.t();
                    e70Var2.t();
                    e70Var2.t();
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 6.0f));
                    e70Var2.t();
                    e70Var2.t();
                }
                objN26 = new jh1(6, ma1Var);
                e70Var2.i0(objN26);
                xm2 xm2VarK42 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarC, false, null, (ka1) objN26, 7), 18.0f, 9.0f);
                hk2 hk2VarD52 = cq.d(voVar, false);
                iT = d02.t(e70Var2);
                h43 h43VarA102 = e70Var2.A();
                xm2 xm2VarA122 = dk2.A(e70Var2, xm2VarK42);
                e70Var2.c0();
                if (e70Var2.D()) {
                }
                rd2.L(e70Var2, vcVar7, hk2VarD52);
                rd2.L(e70Var2, vcVar8, h43VarA102);
                if (!e70Var2.D()) {
                    be.p(iT, e70Var2, iT, vcVar2);
                    rd2.L(e70Var2, vcVar10, xm2VarA122);
                    ao3 ao3VarA42 = zn3.a(new ch(6.0f, true, vcVar6), uoVar, e70Var2, 54);
                    iT2 = d02.t(e70Var2);
                    h43 h43VarA112 = e70Var2.A();
                    xm2 xm2VarA132 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.D()) {
                    }
                    rd2.L(e70Var2, vcVar7, ao3VarA42);
                    rd2.L(e70Var2, vcVar8, h43VarA112);
                    if (!e70Var2.D()) {
                        be.p(iT2, e70Var2, iT2, vcVar2);
                        rd2.L(e70Var2, vcVar10, xm2VarA132);
                        hb4.b("استكشف الخدمات", null, j5, vk4.r(15), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                        hb4.b("‹", null, j5, vk4.r(18), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                        e70Var2.t();
                        e70Var2.t();
                        e70Var2.t();
                        iu0 iu0Var2 = t70.l;
                        d22 d22Var2 = d22.a;
                        fg4.c(iu0Var2.a(d22Var2), ComposableSingletons$HomeScreenRedesignKt.INSTANCE.getLambda$1403127861$app(), e70Var2, 56);
                        e70Var2.t();
                        xm2 xm2VarL22 = androidx.compose.foundation.layout.a.l(m183redesignGlassH2RKhps$default(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 80.0f), 22.0f, 0L, 2, null), 16.0f, 0.0f, 2);
                        ao3 ao3VarA52 = zn3.a(ahVar4, uoVar, e70Var2, 54);
                        iT3 = d02.t(e70Var2);
                        h43 h43VarA122 = e70Var2.A();
                        xm2 xm2VarA142 = dk2.A(e70Var2, xm2VarL22);
                        e70Var2.c0();
                        if (e70Var2.D()) {
                        }
                        rd2.L(e70Var2, vcVar7, ao3VarA52);
                        rd2.L(e70Var2, vcVar8, h43VarA122);
                        if (!e70Var2.D()) {
                            be.p(iT3, e70Var2, iT3, vcVar2);
                            rd2.L(e70Var2, vcVar10, xm2VarA142);
                            ao3 ao3VarA62 = zn3.a(new ch(12.0f, true, vcVar6), uoVar, e70Var2, 54);
                            iT4 = d02.t(e70Var2);
                            h43 h43VarA132 = e70Var2.A();
                            xm2 xm2VarA152 = dk2.A(e70Var2, um2Var);
                            e70Var2.c0();
                            if (e70Var2.D()) {
                            }
                            rd2.L(e70Var2, vcVar7, ao3VarA62);
                            rd2.L(e70Var2, vcVar8, h43VarA132);
                            if (!e70Var2.D()) {
                                be.p(iT4, e70Var2, iT4, vcVar2);
                                rd2.L(e70Var2, vcVar10, xm2VarA152);
                                xm2 xm2VarM184redesignGlowBehindHht5A8o22 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 52.0f), j3, 34.0f);
                                objN = e70Var2.N();
                                if (objN != ahVar) {
                                }
                                je1.c(xm2VarM184redesignGlowBehindHht5A8o22, (ma1) objN, e70Var2, 48);
                                w30 w30VarA32 = u30.a(ahVar6, toVar, e70Var2, 6);
                                iT5 = d02.t(e70Var2);
                                h43 h43VarA142 = e70Var2.A();
                                xm2 xm2VarA162 = dk2.A(e70Var2, um2Var);
                                e70Var2.c0();
                                if (e70Var2.D()) {
                                }
                                rd2.L(e70Var2, vcVar7, w30VarA32);
                                rd2.L(e70Var2, vcVar8, h43VarA142);
                                if (!e70Var2.D()) {
                                    be.p(iT5, e70Var2, iT5, vcVar2);
                                    rd2.L(e70Var2, vcVar10, xm2VarA162);
                                    long j62 = RedesignMuted;
                                    long jR22 = vk4.r(14);
                                    j71 j71Var22 = j71.d;
                                    hb4.b("رصيدي", null, j62, jR22, j71Var22, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                    fg4.c(iu0Var2.a(d22Var2), rp1.P(1778126906, new ab1() { // from class: mh1
                                        @Override // defpackage.ab1
                                        public final Object invoke(Object obj, Object obj2) {
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return HomeScreenRedesignKt.HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$63$lambda$58$lambda$57$lambda$56(d, (x60) obj, iIntValue);
                                        }
                                    }, e70Var2), e70Var2, 56);
                                    e70Var2.t();
                                    e70Var2.t();
                                    vcVar3 = vcVar2;
                                    cq.a(androidx.compose.foundation.a.c(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(um2Var, 1.0f), 44.0f), c30.c(0.12f, j5)), e70Var2, 6);
                                    xm2 xm2VarC22 = androidx.compose.foundation.a.c(m182redesignGlassH2RKhps(um2Var, 20.0f, j2), c30.c(0.15f, j2));
                                    zG = e70Var2.g(ma1Var);
                                    objN2 = e70Var2.N();
                                    if (zG) {
                                        i3 = 7;
                                        objN2 = new jh1(i3, ma1Var);
                                        e70Var2.i0(objN2);
                                        ahVar3 = ahVar;
                                        xm2 xm2VarK52 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarC22, false, null, (ka1) objN2, i3), 14.0f, 8.0f);
                                        hk2 hk2VarD62 = cq.d(voVar, false);
                                        iT6 = d02.t(e70Var2);
                                        h43 h43VarA152 = e70Var2.A();
                                        xm2 xm2VarA172 = dk2.A(e70Var2, xm2VarK52);
                                        e70Var2.c0();
                                        if (e70Var2.D()) {
                                        }
                                        rd2.L(e70Var2, vcVar7, hk2VarD62);
                                        rd2.L(e70Var2, vcVar8, h43VarA152);
                                        if (e70Var2.D()) {
                                            vcVar4 = vcVar3;
                                            be.p(iT6, e70Var2, iT6, vcVar4);
                                            rd2.L(e70Var2, vcVar10, xm2VarA172);
                                            ao3 ao3VarA72 = zn3.a(new ch(4.0f, true, vcVar6), uoVar, e70Var2, 54);
                                            iT7 = d02.t(e70Var2);
                                            h43 h43VarA162 = e70Var2.A();
                                            xm2 xm2VarA182 = dk2.A(e70Var2, um2Var);
                                            e70Var2.c0();
                                            if (e70Var2.D()) {
                                            }
                                            rd2.L(e70Var2, vcVar7, ao3VarA72);
                                            rd2.L(e70Var2, vcVar8, h43VarA162);
                                            if (!e70Var2.D()) {
                                                be.p(iT7, e70Var2, iT7, vcVar4);
                                                rd2.L(e70Var2, vcVar10, xm2VarA182);
                                                hb4.b("عرض المحفظة", null, j5, vk4.r(14), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                hb4.b("‹", null, j5, vk4.r(16), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                e70Var2.t();
                                                e70Var2.t();
                                                e70Var2.t();
                                                xm2 xm2VarD4 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                                                w30 w30VarA42 = u30.a(zgVar, toVar, e70Var2, 0);
                                                iT8 = d02.t(e70Var2);
                                                h43 h43VarA172 = e70Var2.A();
                                                xm2 xm2VarA192 = dk2.A(e70Var2, xm2VarD4);
                                                e70Var2.c0();
                                                if (e70Var2.D()) {
                                                }
                                                rd2.L(e70Var2, vcVar7, w30VarA42);
                                                rd2.L(e70Var2, vcVar8, h43VarA172);
                                                if (!e70Var2.D()) {
                                                    be.p(iT8, e70Var2, iT8, vcVar4);
                                                    rd2.L(e70Var2, vcVar10, xm2VarA192);
                                                    vcVar5 = vcVar4;
                                                    s70 s70Var32 = s70Var;
                                                    ah ahVar72 = ahVar2;
                                                    hb4.b("قنواتي", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 4.0f, 0.0f, 12.0f, 5), j, vk4.r(26), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200118, 0, 131024);
                                                    xm2 xm2VarD22 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                                                    ch chVar2 = new ch(12.0f, true, vcVar6);
                                                    uo uoVar22 = x74.t;
                                                    ao3 ao3VarA82 = zn3.a(chVar2, uoVar22, e70Var2, 6);
                                                    iT9 = d02.t(e70Var2);
                                                    h43 h43VarA182 = e70Var2.A();
                                                    xm2 xm2VarA202 = dk2.A(e70Var2, xm2VarD22);
                                                    e70Var2.c0();
                                                    if (e70Var2.D()) {
                                                    }
                                                    rd2.L(e70Var2, vcVar7, ao3VarA82);
                                                    rd2.L(e70Var2, vcVar8, h43VarA182);
                                                    if (!e70Var2.D()) {
                                                        be.p(iT9, e70Var2, iT9, vcVar5);
                                                        rd2.L(e70Var2, vcVar10, xm2VarA202);
                                                        xm2 xm2VarM182redesignGlassH2RKhps5 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 128.0f), 26.0f, a9.c(4294921566L));
                                                        zG2 = e70Var2.g(ma1Var2);
                                                        objN3 = e70Var2.N();
                                                        if (!zG2) {
                                                            objN3 = new jh1(8, ma1Var2);
                                                            e70Var2.i0(objN3);
                                                            xm2 xm2VarF42 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps5, false, null, (ka1) objN3, 7);
                                                            hk2 hk2VarD72 = cq.d(voVar, false);
                                                            iT10 = d02.t(e70Var2);
                                                            h43 h43VarA192 = e70Var2.A();
                                                            xm2 xm2VarA212 = dk2.A(e70Var2, xm2VarF42);
                                                            e70Var2.c0();
                                                            if (e70Var2.D()) {
                                                            }
                                                            rd2.L(e70Var2, vcVar7, hk2VarD72);
                                                            rd2.L(e70Var2, vcVar8, h43VarA192);
                                                            if (!e70Var2.D()) {
                                                                be.p(iT10, e70Var2, iT10, vcVar5);
                                                                rd2.L(e70Var2, vcVar10, xm2VarA212);
                                                                to toVar22 = x74.x;
                                                                w30 w30VarA52 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                iT11 = d02.t(e70Var2);
                                                                h43 h43VarA202 = e70Var2.A();
                                                                xm2 xm2VarA222 = dk2.A(e70Var2, um2Var);
                                                                e70Var2.c0();
                                                                if (e70Var2.D()) {
                                                                }
                                                                rd2.L(e70Var2, vcVar7, w30VarA52);
                                                                rd2.L(e70Var2, vcVar8, h43VarA202);
                                                                if (!e70Var2.D()) {
                                                                    be.p(iT11, e70Var2, iT11, vcVar5);
                                                                    rd2.L(e70Var2, vcVar10, xm2VarA222);
                                                                    xm2 xm2VarM184redesignGlowBehindHht5A8o32 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 72.0f), a9.c(4294921566L), 64.0f);
                                                                    objN4 = e70Var2.N();
                                                                    if (objN4 == ahVar3) {
                                                                    }
                                                                    je1.c(xm2VarM184redesignGlowBehindHht5A8o32, (ma1) objN4, e70Var2, 48);
                                                                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                                                                    hb4.b("يوتيوب", null, j5, vk4.r(24), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                    e70Var2.t();
                                                                    e70Var2.t();
                                                                    xm2 xm2VarM182redesignGlassH2RKhps22 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 128.0f), 26.0f, a9.c(4283417599L));
                                                                    zG3 = e70Var2.g(ma1Var2);
                                                                    objN5 = e70Var2.N();
                                                                    if (!zG3) {
                                                                        objN5 = new jh1(i4, ma1Var2);
                                                                        e70Var2.i0(objN5);
                                                                        xm2 xm2VarF52 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps22, false, null, (ka1) objN5, 7);
                                                                        hk2 hk2VarD82 = cq.d(voVar, false);
                                                                        iT12 = d02.t(e70Var2);
                                                                        h43 h43VarA212 = e70Var2.A();
                                                                        xm2 xm2VarA232 = dk2.A(e70Var2, xm2VarF52);
                                                                        e70Var2.c0();
                                                                        if (e70Var2.D()) {
                                                                        }
                                                                        rd2.L(e70Var2, vcVar7, hk2VarD82);
                                                                        rd2.L(e70Var2, vcVar8, h43VarA212);
                                                                        if (!e70Var2.D()) {
                                                                            be.p(iT12, e70Var2, iT12, vcVar5);
                                                                            rd2.L(e70Var2, vcVar10, xm2VarA232);
                                                                            w30 w30VarA62 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                            iT13 = d02.t(e70Var2);
                                                                            h43 h43VarA222 = e70Var2.A();
                                                                            xm2 xm2VarA242 = dk2.A(e70Var2, um2Var);
                                                                            e70Var2.c0();
                                                                            if (e70Var2.D()) {
                                                                            }
                                                                            rd2.L(e70Var2, vcVar7, w30VarA62);
                                                                            rd2.L(e70Var2, vcVar8, h43VarA222);
                                                                            if (!e70Var2.D()) {
                                                                                be.p(iT13, e70Var2, iT13, vcVar5);
                                                                                rd2.L(e70Var2, vcVar10, xm2VarA242);
                                                                                xm2 xm2VarM184redesignGlowBehindHht5A8o42 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 72.0f), a9.c(4283417599L), 64.0f);
                                                                                objN6 = e70Var2.N();
                                                                                int i72 = 4;
                                                                                if (objN6 == ahVar3) {
                                                                                }
                                                                                je1.c(xm2VarM184redesignGlowBehindHht5A8o42, (ma1) objN6, e70Var2, 48);
                                                                                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                                                                                hb4.b("تيليجرام", null, j5, vk4.r(24), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                                e70Var2.t();
                                                                                e70Var2.t();
                                                                                e70Var2.t();
                                                                                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                                                                                xm2 xm2VarD32 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                                                                                ao3 ao3VarA92 = zn3.a(new ch(12.0f, true, vcVar6), uoVar22, e70Var2, 6);
                                                                                iT14 = d02.t(e70Var2);
                                                                                h43 h43VarA232 = e70Var2.A();
                                                                                xm2 xm2VarA252 = dk2.A(e70Var2, xm2VarD32);
                                                                                e70Var2.c0();
                                                                                if (e70Var2.D()) {
                                                                                }
                                                                                rd2.L(e70Var2, vcVar7, ao3VarA92);
                                                                                rd2.L(e70Var2, vcVar8, h43VarA232);
                                                                                if (!e70Var2.D()) {
                                                                                    be.p(iT14, e70Var2, iT14, vcVar5);
                                                                                    rd2.L(e70Var2, vcVar10, xm2VarA252);
                                                                                    xm2 xm2VarM182redesignGlassH2RKhps32 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 128.0f), 26.0f, a9.c(4285198474L));
                                                                                    zG4 = e70Var2.g(ma1Var2);
                                                                                    objN7 = e70Var2.N();
                                                                                    if (!zG4) {
                                                                                        objN7 = new jh1(15, ma1Var2);
                                                                                        e70Var2.i0(objN7);
                                                                                        xm2 xm2VarF62 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps32, false, null, (ka1) objN7, 7);
                                                                                        hk2 hk2VarD92 = cq.d(voVar, false);
                                                                                        iT15 = d02.t(e70Var2);
                                                                                        h43 h43VarA242 = e70Var2.A();
                                                                                        xm2 xm2VarA262 = dk2.A(e70Var2, xm2VarF62);
                                                                                        e70Var2.c0();
                                                                                        if (e70Var2.D()) {
                                                                                        }
                                                                                        rd2.L(e70Var2, vcVar7, hk2VarD92);
                                                                                        rd2.L(e70Var2, vcVar8, h43VarA242);
                                                                                        if (!e70Var2.D()) {
                                                                                            be.p(iT15, e70Var2, iT15, vcVar5);
                                                                                            rd2.L(e70Var2, vcVar10, xm2VarA262);
                                                                                            w30 w30VarA72 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                                            iT16 = d02.t(e70Var2);
                                                                                            h43 h43VarA252 = e70Var2.A();
                                                                                            xm2 xm2VarA272 = dk2.A(e70Var2, um2Var);
                                                                                            e70Var2.c0();
                                                                                            if (e70Var2.D()) {
                                                                                            }
                                                                                            rd2.L(e70Var2, vcVar7, w30VarA72);
                                                                                            rd2.L(e70Var2, vcVar8, h43VarA252);
                                                                                            if (!e70Var2.D()) {
                                                                                                be.p(iT16, e70Var2, iT16, vcVar5);
                                                                                                rd2.L(e70Var2, vcVar10, xm2VarA272);
                                                                                                xm2 xm2VarM184redesignGlowBehindHht5A8o52 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 72.0f), a9.c(4285198474L), 64.0f);
                                                                                                objN8 = e70Var2.N();
                                                                                                if (objN8 == ahVar3) {
                                                                                                }
                                                                                                je1.c(xm2VarM184redesignGlowBehindHht5A8o52, (ma1) objN8, e70Var2, 48);
                                                                                                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                                                                                                hb4.b("واتساب", null, j5, vk4.r(24), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                                                e70Var2.t();
                                                                                                e70Var2.t();
                                                                                                xm2 xm2VarM182redesignGlassH2RKhps42 = m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 128.0f), 26.0f, a9.c(4292948076L));
                                                                                                zG5 = e70Var2.g(ma1Var2);
                                                                                                objN9 = e70Var2.N();
                                                                                                if (!zG5) {
                                                                                                    objN9 = new jh1(16, ma1Var2);
                                                                                                    e70Var2.i0(objN9);
                                                                                                    xm2 xm2VarF72 = androidx.compose.foundation.a.f(xm2VarM182redesignGlassH2RKhps42, false, null, (ka1) objN9, 7);
                                                                                                    hk2 hk2VarD102 = cq.d(voVar, false);
                                                                                                    iT17 = d02.t(e70Var2);
                                                                                                    h43 h43VarA262 = e70Var2.A();
                                                                                                    xm2 xm2VarA282 = dk2.A(e70Var2, xm2VarF72);
                                                                                                    e70Var2.c0();
                                                                                                    if (e70Var2.D()) {
                                                                                                    }
                                                                                                    rd2.L(e70Var2, vcVar7, hk2VarD102);
                                                                                                    rd2.L(e70Var2, vcVar8, h43VarA262);
                                                                                                    if (!e70Var2.D()) {
                                                                                                        be.p(iT17, e70Var2, iT17, vcVar5);
                                                                                                        rd2.L(e70Var2, vcVar10, xm2VarA282);
                                                                                                        w30 w30VarA82 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                                                        iT18 = d02.t(e70Var2);
                                                                                                        h43 h43VarA272 = e70Var2.A();
                                                                                                        xm2 xm2VarA292 = dk2.A(e70Var2, um2Var);
                                                                                                        e70Var2.c0();
                                                                                                        if (e70Var2.D()) {
                                                                                                        }
                                                                                                        rd2.L(e70Var2, vcVar7, w30VarA82);
                                                                                                        rd2.L(e70Var2, vcVar8, h43VarA272);
                                                                                                        if (!e70Var2.D()) {
                                                                                                            be.p(iT18, e70Var2, iT18, vcVar5);
                                                                                                            rd2.L(e70Var2, vcVar10, xm2VarA292);
                                                                                                            xm2 xm2VarM184redesignGlowBehindHht5A8o62 = m184redesignGlowBehindHht5A8o(androidx.compose.foundation.layout.d.k(um2Var, 72.0f), a9.c(4292948076L), 64.0f);
                                                                                                            objN10 = e70Var2.N();
                                                                                                            if (objN10 == ahVar3) {
                                                                                                            }
                                                                                                            je1.c(xm2VarM184redesignGlowBehindHht5A8o62, (ma1) objN10, e70Var2, 48);
                                                                                                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                                                                                                            hb4.b("إنستغرام", null, j5, vk4.r(24), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                                                            e70Var2.t();
                                                                                                            e70Var2.t();
                                                                                                            e70Var2.t();
                                                                                                            e70Var2.t();
                                                                                                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                                                                                                            e70Var2.t();
                                                                                                            xm2 xm2VarL32 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.b.a.a(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), x74.r), 12.0f, 0.0f, 2);
                                                                                                            w30 w30VarA92 = u30.a(zgVar, toVar, e70Var2, 0);
                                                                                                            iT19 = d02.t(e70Var2);
                                                                                                            h43 h43VarA282 = e70Var2.A();
                                                                                                            xm2 xm2VarA302 = dk2.A(e70Var2, xm2VarL32);
                                                                                                            e70Var2.c0();
                                                                                                            if (e70Var2.D()) {
                                                                                                            }
                                                                                                            rd2.L(e70Var2, vcVar7, w30VarA92);
                                                                                                            rd2.L(e70Var2, vcVar8, h43VarA282);
                                                                                                            if (!e70Var2.D()) {
                                                                                                                be.p(iT19, e70Var2, iT19, vcVar5);
                                                                                                                rd2.L(e70Var2, vcVar10, xm2VarA302);
                                                                                                                xm2 xm2VarJ22 = androidx.compose.foundation.layout.a.j(m183redesignGlassH2RKhps$default(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 76.0f), 24.0f, 0L, 2, null), 6.0f);
                                                                                                                ao3 ao3VarA102 = zn3.a(ahVar72, uoVar, e70Var2, 54);
                                                                                                                iT20 = d02.t(e70Var2);
                                                                                                                h43 h43VarA292 = e70Var2.A();
                                                                                                                xm2 xm2VarA312 = dk2.A(e70Var2, xm2VarJ22);
                                                                                                                e70Var2.c0();
                                                                                                                if (e70Var2.D()) {
                                                                                                                }
                                                                                                                rd2.L(e70Var2, vcVar7, ao3VarA102);
                                                                                                                rd2.L(e70Var2, vcVar8, h43VarA292);
                                                                                                                if (!e70Var2.D()) {
                                                                                                                    be.p(iT20, e70Var2, iT20, vcVar5);
                                                                                                                    rd2.L(e70Var2, vcVar10, xm2VarA312);
                                                                                                                    xm2 xm2VarC32 = androidx.compose.foundation.a.c(m182redesignGlassH2RKhps(androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true)), 18.0f, j3), c30.c(0.3f, j3));
                                                                                                                    hk2 hk2VarD112 = cq.d(voVar, false);
                                                                                                                    iT21 = d02.t(e70Var2);
                                                                                                                    h43 h43VarA302 = e70Var2.A();
                                                                                                                    xm2 xm2VarA322 = dk2.A(e70Var2, xm2VarC32);
                                                                                                                    e70Var2.c0();
                                                                                                                    if (e70Var2.D()) {
                                                                                                                    }
                                                                                                                    rd2.L(e70Var2, vcVar7, hk2VarD112);
                                                                                                                    rd2.L(e70Var2, vcVar8, h43VarA302);
                                                                                                                    if (!e70Var2.D()) {
                                                                                                                        be.p(iT21, e70Var2, iT21, vcVar5);
                                                                                                                        rd2.L(e70Var2, vcVar10, xm2VarA322);
                                                                                                                        w30 w30VarA102 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                                                                        iT22 = d02.t(e70Var2);
                                                                                                                        h43 h43VarA312 = e70Var2.A();
                                                                                                                        xm2 xm2VarA332 = dk2.A(e70Var2, um2Var);
                                                                                                                        e70Var2.c0();
                                                                                                                        if (e70Var2.D()) {
                                                                                                                        }
                                                                                                                        rd2.L(e70Var2, vcVar7, w30VarA102);
                                                                                                                        rd2.L(e70Var2, vcVar8, h43VarA312);
                                                                                                                        if (!e70Var2.D()) {
                                                                                                                            be.p(iT22, e70Var2, iT22, vcVar5);
                                                                                                                            rd2.L(e70Var2, vcVar10, xm2VarA332);
                                                                                                                            xm2 xm2VarK62 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                                                                                                                            objN11 = e70Var2.N();
                                                                                                                            if (objN11 == ahVar3) {
                                                                                                                            }
                                                                                                                            je1.c(xm2VarK62, (ma1) objN11, e70Var2, 54);
                                                                                                                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                                                                                                                            hb4.b("الرئيسية", null, j5, vk4.r(11), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                                                                            e70Var2.t();
                                                                                                                            e70Var2.t();
                                                                                                                            xm2 xm2VarC42 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                                                                                                                            zG6 = e70Var2.g(ma1Var);
                                                                                                                            objN12 = e70Var2.N();
                                                                                                                            if (zG6) {
                                                                                                                                z = false;
                                                                                                                                objN12 = new jh1(0 == true ? 1 : 0, ma1Var);
                                                                                                                                e70Var2.i0(objN12);
                                                                                                                                xm2 xm2VarF82 = androidx.compose.foundation.a.f(xm2VarC42, z, null, (ka1) objN12, 7);
                                                                                                                                hk2 hk2VarD122 = cq.d(voVar, z);
                                                                                                                                iT23 = d02.t(e70Var2);
                                                                                                                                h43 h43VarA322 = e70Var2.A();
                                                                                                                                xm2 xm2VarA342 = dk2.A(e70Var2, xm2VarF82);
                                                                                                                                e70Var2.c0();
                                                                                                                                if (e70Var2.D()) {
                                                                                                                                }
                                                                                                                                rd2.L(e70Var2, vcVar7, hk2VarD122);
                                                                                                                                rd2.L(e70Var2, vcVar8, h43VarA322);
                                                                                                                                if (!e70Var2.D()) {
                                                                                                                                    be.p(iT23, e70Var2, iT23, vcVar5);
                                                                                                                                    rd2.L(e70Var2, vcVar10, xm2VarA342);
                                                                                                                                    w30 w30VarA112 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                                                                                    iT24 = d02.t(e70Var2);
                                                                                                                                    h43 h43VarA332 = e70Var2.A();
                                                                                                                                    xm2 xm2VarA352 = dk2.A(e70Var2, um2Var);
                                                                                                                                    e70Var2.c0();
                                                                                                                                    if (e70Var2.D()) {
                                                                                                                                    }
                                                                                                                                    rd2.L(e70Var2, vcVar7, w30VarA112);
                                                                                                                                    rd2.L(e70Var2, vcVar8, h43VarA332);
                                                                                                                                    if (!e70Var2.D()) {
                                                                                                                                        be.p(iT24, e70Var2, iT24, vcVar5);
                                                                                                                                        rd2.L(e70Var2, vcVar10, xm2VarA352);
                                                                                                                                        xm2 xm2VarK72 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                                                                                                                                        objN13 = e70Var2.N();
                                                                                                                                        if (objN13 == ahVar3) {
                                                                                                                                        }
                                                                                                                                        je1.c(xm2VarK72, (ma1) objN13, e70Var2, 54);
                                                                                                                                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                                                                                                                                        hb4.b("المتجر", null, j62, vk4.r(11), j71Var22, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                                                                                        e70Var2.t();
                                                                                                                                        e70Var2.t();
                                                                                                                                        xm2 xm2VarC52 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                                                                                                                                        zG7 = e70Var2.g(ma1Var);
                                                                                                                                        objN14 = e70Var2.N();
                                                                                                                                        if (!zG7) {
                                                                                                                                            objN14 = new jh1(1, ma1Var);
                                                                                                                                            e70Var2.i0(objN14);
                                                                                                                                            xm2 xm2VarF92 = androidx.compose.foundation.a.f(xm2VarC52, false, null, (ka1) objN14, 7);
                                                                                                                                            hk2 hk2VarD132 = cq.d(voVar, false);
                                                                                                                                            iT25 = d02.t(e70Var2);
                                                                                                                                            h43 h43VarA342 = e70Var2.A();
                                                                                                                                            xm2 xm2VarA362 = dk2.A(e70Var2, xm2VarF92);
                                                                                                                                            e70Var2.c0();
                                                                                                                                            if (e70Var2.D()) {
                                                                                                                                            }
                                                                                                                                            rd2.L(e70Var2, vcVar7, hk2VarD132);
                                                                                                                                            rd2.L(e70Var2, vcVar8, h43VarA342);
                                                                                                                                            if (!e70Var2.D()) {
                                                                                                                                                be.p(iT25, e70Var2, iT25, vcVar5);
                                                                                                                                                rd2.L(e70Var2, vcVar10, xm2VarA362);
                                                                                                                                                w30 w30VarA122 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                                                                                                iT26 = d02.t(e70Var2);
                                                                                                                                                h43 h43VarA352 = e70Var2.A();
                                                                                                                                                xm2 xm2VarA372 = dk2.A(e70Var2, um2Var);
                                                                                                                                                e70Var2.c0();
                                                                                                                                                if (e70Var2.D()) {
                                                                                                                                                }
                                                                                                                                                rd2.L(e70Var2, vcVar7, w30VarA122);
                                                                                                                                                rd2.L(e70Var2, vcVar8, h43VarA352);
                                                                                                                                                if (!e70Var2.D()) {
                                                                                                                                                    be.p(iT26, e70Var2, iT26, vcVar5);
                                                                                                                                                    rd2.L(e70Var2, vcVar10, xm2VarA372);
                                                                                                                                                    xm2 xm2VarK82 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                                                                                                                                                    objN15 = e70Var2.N();
                                                                                                                                                    if (objN15 == ahVar3) {
                                                                                                                                                    }
                                                                                                                                                    je1.c(xm2VarK82, (ma1) objN15, e70Var2, 54);
                                                                                                                                                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                                                                                                                                                    hb4.b("الخدمات", null, j62, vk4.r(11), j71Var22, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                                                                                                    e70Var2.t();
                                                                                                                                                    e70Var2.t();
                                                                                                                                                    xm2 xm2VarC62 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                                                                                                                                                    zG8 = e70Var2.g(ma1Var);
                                                                                                                                                    objN16 = e70Var2.N();
                                                                                                                                                    if (!zG8) {
                                                                                                                                                        objN16 = new jh1(2, ma1Var);
                                                                                                                                                        e70Var2.i0(objN16);
                                                                                                                                                        xm2 xm2VarF102 = androidx.compose.foundation.a.f(xm2VarC62, false, null, (ka1) objN16, 7);
                                                                                                                                                        hk2 hk2VarD142 = cq.d(voVar, false);
                                                                                                                                                        iT27 = d02.t(e70Var2);
                                                                                                                                                        h43 h43VarA362 = e70Var2.A();
                                                                                                                                                        xm2 xm2VarA382 = dk2.A(e70Var2, xm2VarF102);
                                                                                                                                                        e70Var2.c0();
                                                                                                                                                        if (e70Var2.D()) {
                                                                                                                                                        }
                                                                                                                                                        rd2.L(e70Var2, vcVar7, hk2VarD142);
                                                                                                                                                        rd2.L(e70Var2, vcVar8, h43VarA362);
                                                                                                                                                        if (!e70Var2.D()) {
                                                                                                                                                            be.p(iT27, e70Var2, iT27, vcVar5);
                                                                                                                                                            rd2.L(e70Var2, vcVar10, xm2VarA382);
                                                                                                                                                            w30 w30VarA132 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                                                                                                            iT28 = d02.t(e70Var2);
                                                                                                                                                            h43 h43VarA372 = e70Var2.A();
                                                                                                                                                            xm2 xm2VarA392 = dk2.A(e70Var2, um2Var);
                                                                                                                                                            e70Var2.c0();
                                                                                                                                                            if (e70Var2.D()) {
                                                                                                                                                            }
                                                                                                                                                            rd2.L(e70Var2, vcVar7, w30VarA132);
                                                                                                                                                            rd2.L(e70Var2, vcVar8, h43VarA372);
                                                                                                                                                            if (!e70Var2.D()) {
                                                                                                                                                                be.p(iT28, e70Var2, iT28, vcVar5);
                                                                                                                                                                rd2.L(e70Var2, vcVar10, xm2VarA392);
                                                                                                                                                                xm2 xm2VarK92 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                                                                                                                                                                objN17 = e70Var2.N();
                                                                                                                                                                if (objN17 == ahVar3) {
                                                                                                                                                                }
                                                                                                                                                                je1.c(xm2VarK92, (ma1) objN17, e70Var2, 54);
                                                                                                                                                                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                                                                                                                                                                hb4.b("الأدوات", null, j62, vk4.r(11), j71Var22, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                                                                                                                e70Var2.t();
                                                                                                                                                                e70Var2.t();
                                                                                                                                                                xm2 xm2VarC72 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                                                                                                                                                                zG9 = e70Var2.g(ma1Var);
                                                                                                                                                                objN18 = e70Var2.N();
                                                                                                                                                                if (!zG9) {
                                                                                                                                                                    objN18 = new jh1(3, ma1Var);
                                                                                                                                                                    e70Var2.i0(objN18);
                                                                                                                                                                    xm2 xm2VarF112 = androidx.compose.foundation.a.f(xm2VarC72, false, null, (ka1) objN18, 7);
                                                                                                                                                                    hk2 hk2VarD152 = cq.d(voVar, false);
                                                                                                                                                                    iT29 = d02.t(e70Var2);
                                                                                                                                                                    h43 h43VarA382 = e70Var2.A();
                                                                                                                                                                    xm2 xm2VarA402 = dk2.A(e70Var2, xm2VarF112);
                                                                                                                                                                    e70Var2.c0();
                                                                                                                                                                    if (e70Var2.D()) {
                                                                                                                                                                    }
                                                                                                                                                                    rd2.L(e70Var2, vcVar7, hk2VarD152);
                                                                                                                                                                    rd2.L(e70Var2, vcVar8, h43VarA382);
                                                                                                                                                                    if (!e70Var2.D()) {
                                                                                                                                                                        be.p(iT29, e70Var2, iT29, vcVar5);
                                                                                                                                                                        rd2.L(e70Var2, vcVar10, xm2VarA402);
                                                                                                                                                                        w30 w30VarA142 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                                                                                                                        iT30 = d02.t(e70Var2);
                                                                                                                                                                        h43 h43VarA392 = e70Var2.A();
                                                                                                                                                                        xm2 xm2VarA412 = dk2.A(e70Var2, um2Var);
                                                                                                                                                                        e70Var2.c0();
                                                                                                                                                                        if (e70Var2.D()) {
                                                                                                                                                                        }
                                                                                                                                                                        rd2.L(e70Var2, vcVar7, w30VarA142);
                                                                                                                                                                        rd2.L(e70Var2, vcVar8, h43VarA392);
                                                                                                                                                                        if (!e70Var2.D()) {
                                                                                                                                                                            be.p(iT30, e70Var2, iT30, vcVar5);
                                                                                                                                                                            rd2.L(e70Var2, vcVar10, xm2VarA412);
                                                                                                                                                                            xm2 xm2VarK102 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                                                                                                                                                                            objN19 = e70Var2.N();
                                                                                                                                                                            if (objN19 == ahVar3) {
                                                                                                                                                                            }
                                                                                                                                                                            je1.c(xm2VarK102, (ma1) objN19, e70Var2, 54);
                                                                                                                                                                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                                                                                                                                                                            hb4.b("الكورسات", null, j62, vk4.r(11), j71Var22, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                                                                                                                            e70Var2.t();
                                                                                                                                                                            e70Var2.t();
                                                                                                                                                                            xm2 xm2VarC82 = androidx.compose.foundation.layout.d.c(co3Var.b(1.0f, true));
                                                                                                                                                                            zG10 = e70Var2.g(ma1Var);
                                                                                                                                                                            objN20 = e70Var2.N();
                                                                                                                                                                            if (!zG10) {
                                                                                                                                                                                objN20 = new jh1(4, ma1Var);
                                                                                                                                                                                e70Var2.i0(objN20);
                                                                                                                                                                                xm2 xm2VarF122 = androidx.compose.foundation.a.f(xm2VarC82, false, null, (ka1) objN20, 7);
                                                                                                                                                                                hk2 hk2VarD162 = cq.d(voVar, false);
                                                                                                                                                                                iT31 = d02.t(e70Var2);
                                                                                                                                                                                h43 h43VarA402 = e70Var2.A();
                                                                                                                                                                                xm2 xm2VarA422 = dk2.A(e70Var2, xm2VarF122);
                                                                                                                                                                                e70Var2.c0();
                                                                                                                                                                                if (e70Var2.D()) {
                                                                                                                                                                                }
                                                                                                                                                                                rd2.L(e70Var2, vcVar7, hk2VarD162);
                                                                                                                                                                                rd2.L(e70Var2, vcVar8, h43VarA402);
                                                                                                                                                                                if (!e70Var2.D()) {
                                                                                                                                                                                    be.p(iT31, e70Var2, iT31, vcVar5);
                                                                                                                                                                                    rd2.L(e70Var2, vcVar10, xm2VarA422);
                                                                                                                                                                                    w30 w30VarA152 = u30.a(ahVar6, toVar22, e70Var2, 54);
                                                                                                                                                                                    iT32 = d02.t(e70Var2);
                                                                                                                                                                                    h43 h43VarA412 = e70Var2.A();
                                                                                                                                                                                    xm2 xm2VarA432 = dk2.A(e70Var2, um2Var);
                                                                                                                                                                                    e70Var2.c0();
                                                                                                                                                                                    if (e70Var2.D()) {
                                                                                                                                                                                    }
                                                                                                                                                                                    rd2.L(e70Var2, vcVar7, w30VarA152);
                                                                                                                                                                                    rd2.L(e70Var2, vcVar8, h43VarA412);
                                                                                                                                                                                    if (!e70Var2.D()) {
                                                                                                                                                                                        be.p(iT32, e70Var2, iT32, vcVar5);
                                                                                                                                                                                        rd2.L(e70Var2, vcVar10, xm2VarA432);
                                                                                                                                                                                        xm2 xm2VarK112 = androidx.compose.foundation.layout.d.k(um2Var, 24.0f);
                                                                                                                                                                                        objN21 = e70Var2.N();
                                                                                                                                                                                        if (objN21 == ahVar3) {
                                                                                                                                                                                        }
                                                                                                                                                                                        je1.c(xm2VarK112, (ma1) objN21, e70Var2, 54);
                                                                                                                                                                                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                                                                                                                                                                                        hb4.b("تحديات", null, j62, vk4.r(11), j71Var22, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                                                                                                                                                                        e70Var2.t();
                                                                                                                                                                                        e70Var2.t();
                                                                                                                                                                                        e70Var2.t();
                                                                                                                                                                                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 6.0f));
                                                                                                                                                                                        e70Var2.t();
                                                                                                                                                                                        e70Var2.t();
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$104$lambda$103$lambda$102$lambda$101(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        ya yaVarQ = tg0.Q();
        yaVarQ.i(0.5f * fC, fB * 0.15f);
        float f = fC * 0.85f;
        float f2 = 0.42f * fB;
        yaVarQ.h(f, f2);
        float f3 = fB * 0.85f;
        yaVarQ.h(f, f3);
        float f4 = fC * 0.15f;
        yaVarQ.h(f4, f3);
        yaVarQ.h(f4, f2);
        yaVarQ.e();
        qr0.A0(qr0Var, yaVarQ, c30.d, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 1, 1, null, 18), 52);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$106$lambda$105(ma1 ma1Var) {
        ma1Var.invoke("المتجر");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$112$lambda$111$lambda$110$lambda$109(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        ya yaVarQ = tg0.Q();
        float f = fB * 0.35f;
        float f2 = 0.08f * fC;
        long jC = dk2.c(f2, f2);
        b33.c(yaVarQ, kc2.a(fC * 0.18f, f, fC * 0.82f, fB * 0.85f, rb0.b(jC), rb0.c(jC)));
        long j = RedesignMuted;
        qr0.A0(qr0Var, yaVarQ, j, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 1, 0, null, 26), 52);
        ya yaVarQ2 = tg0.Q();
        float f3 = fC * 0.36f;
        yaVarQ2.i(f3, f);
        float f4 = fB * 0.18f;
        float f5 = fC * 0.64f;
        yaVarQ2.f(f3, f4, f5, f4, f5, f);
        qr0.A0(qr0Var, yaVarQ2, j, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 1, 0, null, 26), 52);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$114$lambda$113(ma1 ma1Var) {
        ma1Var.invoke("الخدمات");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$120$lambda$119$lambda$118$lambda$117(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        ya yaVarQ = tg0.Q();
        float f = fB * 0.32f;
        float f2 = 0.08f * fC;
        long jC = dk2.c(f2, f2);
        b33.c(yaVarQ, kc2.a(fC * 0.15f, f, fC * 0.85f, fB * 0.82f, rb0.b(jC), rb0.c(jC)));
        long j = RedesignMuted;
        qr0.A0(qr0Var, yaVarQ, j, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 0, 0, null, 30), 52);
        ya yaVarQ2 = tg0.Q();
        float f3 = 0.38f * fC;
        yaVarQ2.i(f3, f);
        float f4 = fB * 0.2f;
        yaVarQ2.h(f3, f4);
        float f5 = fC * 0.62f;
        yaVarQ2.h(f5, f4);
        yaVarQ2.h(f5, f);
        qr0.A0(qr0Var, yaVarQ2, j, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 1, 1, null, 18), 52);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$122$lambda$121(ma1 ma1Var) {
        ma1Var.invoke("الأدوات");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$127$lambda$126$lambda$125$lambda$124(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        ya yaVarQ = tg0.Q();
        yaVarQ.i(0.2f * fC, 0.8f * fB);
        float f = fB * 0.35f;
        yaVarQ.i(be.b(fB, 0.45f, yaVarQ, fC * 0.55f, fC, 0.45f), f);
        float f2 = fC * 0.65f;
        yaVarQ.h(be.b(fB, 0.15f, yaVarQ, f2, fC, 0.85f), f);
        yaVarQ.h(f2, fB * 0.55f);
        qr0.A0(qr0Var, yaVarQ, RedesignMuted, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 1, 1, null, 18), 52);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$129$lambda$128(ma1 ma1Var) {
        ma1Var.invoke("الكورسات");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$135$lambda$134$lambda$133$lambda$132(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        ya yaVarQ = tg0.Q();
        float f = fC * 0.5f;
        yaVarQ.i(f, 0.2f * fB);
        float f2 = fB * 0.38f;
        yaVarQ.h(0.88f * fC, f2);
        yaVarQ.h(be.b(fB, 0.56f, yaVarQ, f, fC, 0.12f), f2);
        yaVarQ.e();
        long j = RedesignMuted;
        qr0.A0(qr0Var, yaVarQ, j, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 1, 1, null, 18), 52);
        ya yaVarQ2 = tg0.Q();
        float f3 = fC * 0.28f;
        float f4 = 0.46f * fB;
        yaVarQ2.i(f3, f4);
        float fB2 = be.b(fB, 0.72f, yaVarQ2, f3, fB, 0.82f);
        float f5 = fC * 0.72f;
        yaVarQ2.f(f3, fB2, f5, fB2, f5, f4);
        qr0.A0(qr0Var, yaVarQ2, j, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 1, 0, null, 26), 52);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$137$lambda$136(ma1 ma1Var) {
        ma1Var.invoke("تحديات");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$145$lambda$144$lambda$143$lambda$142$lambda$141$lambda$140(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        ya yaVarQ = tg0.Q();
        float f = 0.2f * fB;
        yaVarQ.i(0.25f * fC, f);
        yaVarQ.h(0.75f * fC, f);
        float f2 = fC * 0.7f;
        float f3 = fB * 0.55f;
        yaVarQ.h(f2, f3);
        float f4 = fB * 0.7f;
        float f5 = fC * 0.3f;
        yaVarQ.f(fC * 0.65f, f4, fC * 0.35f, f4, f5, f3);
        yaVarQ.e();
        long j = RedesignMuted;
        qr0.A0(qr0Var, yaVarQ, j, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 1, 1, null, 18), 52);
        ya yaVarQ2 = tg0.Q();
        float f6 = fC * 0.5f;
        yaVarQ2.i(f6, fB * 0.65f);
        float f7 = fB * 0.8f;
        yaVarQ2.h(f6, f7);
        yaVarQ2.i(f5, f7);
        yaVarQ2.h(f2, f7);
        qr0.A0(qr0Var, yaVarQ2, j, 0.0f, new h44(qr0Var.i0(1.8f), 0.0f, 1, 0, null, 26), 52);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$45$lambda$31$lambda$30(ma1 ma1Var) {
        ma1Var.invoke("القائمة");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$45$lambda$34$lambda$33$lambda$32(qr0 qr0Var) {
        qr0Var.getClass();
        float fI0 = qr0Var.i0(2.0f);
        float fD = fy3.d(qr0Var.g());
        long j = c30.d;
        qr0.p0(qr0Var, j, ka2.a(0.0f, fy3.b(qr0Var.g()) * 0.22f), ka2.a(fD, fy3.b(qr0Var.g()) * 0.22f), fI0, 1, 480);
        qr0.p0(qr0Var, j, ka2.a(0.0f, fy3.b(qr0Var.g()) * 0.5f), ka2.a(fD, fy3.b(qr0Var.g()) * 0.5f), fI0, 1, 480);
        qr0.p0(qr0Var, j, ka2.a(0.0f, fy3.b(qr0Var.g()) * 0.78f), ka2.a(fD, fy3.b(qr0Var.g()) * 0.78f), fI0, 1, 480);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$45$lambda$40$lambda$39$lambda$38(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        ya yaVarQ = tg0.Q();
        RectF rectF = yaVarQ.b;
        if (rectF == null) {
            rectF = new RectF();
            yaVarQ.b = rectF;
        }
        rectF.set(0.0f, 0.0f, fC, fB);
        Path path = yaVarQ.a;
        RectF rectF2 = yaVarQ.b;
        rectF2.getClass();
        path.addOval(rectF2, tg0.E0(1));
        ya yaVarQ2 = tg0.Q();
        float f = 0.25f * fC;
        float f2 = (-fB) * 0.05f;
        float f3 = fC * 1.05f;
        float f4 = fB * 0.88f;
        RectF rectF3 = yaVarQ2.b;
        if (rectF3 == null) {
            rectF3 = new RectF();
            yaVarQ2.b = rectF3;
        }
        rectF3.set(f, f2, f3, f4);
        Path path2 = yaVarQ2.a;
        RectF rectF4 = yaVarQ2.b;
        rectF4.getClass();
        path2.addOval(rectF4, tg0.E0(1));
        ya yaVarQ3 = tg0.Q();
        yaVarQ3.j(yaVarQ, yaVarQ2, 0);
        qr0.X(qr0Var, yaVarQ3, new a92(x20.c0(new c30(c30.d), new c30(a9.c(4290299104L)), new c30(a9.c(4285233832L))), null, 0L, 9187343241974906880L), 0.0f, null, 60);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$45$lambda$44$lambda$42$lambda$41(ma1 ma1Var) {
        ma1Var.invoke("الإشعارات");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$51$lambda$50$lambda$47$lambda$46(ma1 ma1Var) {
        ma1Var.invoke("الخدمات");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$63$lambda$58$lambda$55$lambda$54(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        ya yaVarQ = tg0.Q();
        float f = 0.18f * fC;
        long jC = dk2.c(f, f);
        b33.c(yaVarQ, kc2.a(fC * 0.1f, fB * 0.2f, fC * 0.9f, fB * 0.82f, rb0.b(jC), rb0.c(jC)));
        qr0.X(qr0Var, yaVarQ, new a92(x20.c0(new c30(a9.c(4288375807L)), new c30(a9.c(4283181726L))), null, 0L, 9187343241974906880L), 0.0f, null, 60);
        ya yaVarQ2 = tg0.Q();
        float f2 = 0.12f * fC;
        float f3 = 0.22f * fB;
        float f4 = 0.75f * fC;
        float f5 = 0.45f * fB;
        RectF rectF = yaVarQ2.b;
        if (rectF == null) {
            rectF = new RectF();
            yaVarQ2.b = rectF;
        }
        rectF.set(f2, f3, f4, f5);
        Path path = yaVarQ2.a;
        RectF rectF2 = yaVarQ2.b;
        rectF2.getClass();
        path.addOval(rectF2, tg0.E0(1));
        qr0.A0(qr0Var, yaVarQ2, c30.c(0.25f, c30.d), 0.0f, null, 60);
        float f6 = 0.65f * fC;
        float f7 = 0.4f * fB;
        long jC2 = a9.c(4281866624L);
        long jA = ka2.a(f6, f7);
        long jA2 = tb2.a((0.92f * fC) - f6, (0.62f * fB) - f7);
        float f8 = 0.08f * fC;
        qr0.B0(qr0Var, jC2, jA, jA2, dk2.c(f8, f8), null, 240);
        qr0.o0(qr0Var, a9.c(4294309631L), fC * 0.045f, ka2.a(fC * 0.78f, fB * 0.51f), null, 120);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$63$lambda$58$lambda$57$lambda$56(double d, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                hb4.b(String.format(Locale.US, "$%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)), null, RedesignCyan, vk4.r(34), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$63$lambda$60$lambda$59(ma1 ma1Var) {
        ma1Var.invoke("المحفظة");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$98$lambda$81$lambda$65$lambda$64(ma1 ma1Var) {
        ma1Var.invoke("youtube");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$98$lambda$81$lambda$72$lambda$71$lambda$70$lambda$69(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        float f = 0.88f * fC;
        float f2 = 0.62f * fB;
        float f3 = (fC - f) / 2.0f;
        float f4 = (fB - f2) / 2.0f;
        ya yaVarQ = tg0.Q();
        float f5 = 0.35f * f2;
        long jC = dk2.c(f5, f5);
        b33.c(yaVarQ, kc2.a(f3, f4, f3 + f, f4 + f2, rb0.b(jC), rb0.c(jC)));
        qr0.X(qr0Var, yaVarQ, new a92(x20.c0(new c30(a9.c(4294921566L)), new c30(a9.c(4290052127L))), null, 0L, 9187343241974906880L), 0.0f, null, 60);
        ya yaVarQ2 = tg0.Q();
        float f6 = f3 - (0.1f * f);
        float f7 = f4 - (0.2f * f2);
        float f8 = (f * 0.9f) + f3;
        float f9 = (f2 * 0.55f) + f4;
        RectF rectF = yaVarQ2.b;
        if (rectF == null) {
            rectF = new RectF();
            yaVarQ2.b = rectF;
        }
        rectF.set(f6, f7, f8, f9);
        Path path = yaVarQ2.a;
        RectF rectF2 = yaVarQ2.b;
        rectF2.getClass();
        path.addOval(rectF2, tg0.E0(1));
        long j = c30.d;
        qr0.A0(qr0Var, yaVarQ2, c30.c(0.22f, j), 0.0f, null, 60);
        ya yaVarQ3 = tg0.Q();
        float f10 = fC * 0.42f;
        yaVarQ3.i(f10, 0.36f * fB);
        yaVarQ3.h(f10, be.b(fB, 0.5f, yaVarQ3, fC * 0.65f, fB, 0.64f));
        yaVarQ3.e();
        qr0.A0(qr0Var, yaVarQ3, j, 0.0f, null, 60);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$98$lambda$81$lambda$74$lambda$73(ma1 ma1Var) {
        ma1Var.invoke("telegram");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$98$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        float f = fC * 0.45f;
        long jA = ka2.a(fC / 2.0f, fB / 2.0f);
        qr0.A(qr0Var, new a92(x20.c0(new c30(a9.c(4284271615L)), new c30(a9.c(4278875352L))), null, 0L, 9187343241974906880L), f, jA, 0.0f, null, 120);
        ya yaVarQ = tg0.Q();
        float fD = pu2.d(jA) - f;
        float fE = pu2.e(jA) - f;
        float fD2 = (f * 0.7f) + pu2.d(jA);
        float fE2 = (f * 0.1f) + pu2.e(jA);
        RectF rectF = yaVarQ.b;
        if (rectF == null) {
            rectF = new RectF();
            yaVarQ.b = rectF;
        }
        rectF.set(fD, fE, fD2, fE2);
        Path path = yaVarQ.a;
        RectF rectF2 = yaVarQ.b;
        rectF2.getClass();
        path.addOval(rectF2, tg0.E0(1));
        long j = c30.d;
        qr0.A0(qr0Var, yaVarQ, c30.c(0.22f, j), 0.0f, null, 60);
        ya yaVarQ2 = tg0.Q();
        yaVarQ2.i(0.26f * fC, 0.48f * fB);
        float fB2 = be.b(fB, 0.56f, yaVarQ2, be.b(fB, 0.7f, yaVarQ2, be.b(fB, 0.28f, yaVarQ2, fC * 0.74f, fC, 0.58f), fC, 0.44f), fC, 0.36f);
        yaVarQ2.h(fB2, be.b(fB, 0.62f, yaVarQ2, fB2, fB, 0.51f));
        yaVarQ2.e();
        qr0.A0(qr0Var, yaVarQ2, j, 0.0f, null, 60);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$98$lambda$97$lambda$83$lambda$82(ma1 ma1Var) {
        ma1Var.invoke("whatsapp");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$98$lambda$97$lambda$89$lambda$88$lambda$87$lambda$86(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        float f = 0.42f * fC;
        long jA = ka2.a(0.5f * fC, 0.46f * fB);
        ya yaVarQ = tg0.Q();
        float fD = pu2.d(jA) - f;
        float fE = pu2.e(jA) - f;
        float fD2 = pu2.d(jA) + f;
        float fE2 = pu2.e(jA) + f;
        RectF rectF = yaVarQ.b;
        if (rectF == null) {
            rectF = new RectF();
            yaVarQ.b = rectF;
        }
        rectF.set(fD, fE, fD2, fE2);
        Path path = yaVarQ.a;
        RectF rectF2 = yaVarQ.b;
        rectF2.getClass();
        path.addOval(rectF2, tg0.E0(1));
        float f2 = 0.6f * f;
        yaVarQ.i(pu2.d(jA) - f2, pu2.e(jA) + f2);
        float f3 = 0.95f * f;
        yaVarQ.h(pu2.d(jA) - f3, pu2.e(jA) + f3);
        yaVarQ.h(pu2.d(jA) - (0.2f * f), (f * 0.85f) + pu2.e(jA));
        yaVarQ.e();
        qr0.X(qr0Var, yaVarQ, new a92(x20.c0(new c30(a9.c(4285198474L)), new c30(a9.c(4278749247L))), null, 0L, 9187343241974906880L), 0.0f, null, 60);
        long j = c30.d;
        qr0.o0(qr0Var, c30.c(0.85f, j), f * 0.75f, jA, new h44(qr0Var.i0(1.6f), 0.0f, 0, 0, null, 30), 104);
        ya yaVarQ2 = tg0.Q();
        float f4 = fC * 0.12f;
        float f5 = 0.12f * fB;
        yaVarQ2.i(pu2.d(jA) - f4, pu2.e(jA) - f5);
        yaVarQ2.f(pu2.d(jA) - (fC * 0.15f), pu2.e(jA), pu2.d(jA) - (fC * 0.03f), (0.15f * fB) + pu2.e(jA), pu2.d(jA) + f4, pu2.e(jA) + f5);
        float f6 = 0.03f * fB;
        yaVarQ2.h((0.06f * fC) + pu2.d(jA), pu2.e(jA) + f6);
        yaVarQ2.h(pu2.d(jA), pu2.e(jA) + f6);
        yaVarQ2.h(pu2.d(jA) - (fC * 0.04f), pu2.e(jA) - (fB * 0.02f));
        yaVarQ2.e();
        qr0.A0(qr0Var, yaVarQ2, j, 0.0f, null, 60);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$98$lambda$97$lambda$91$lambda$90(ma1 ma1Var) {
        ma1Var.invoke("instagram");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$147$lambda$146$lambda$99$lambda$98$lambda$97$lambda$96$lambda$95$lambda$94$lambda$93(qr0 qr0Var) {
        float fC = be.c(qr0Var);
        float fB = fy3.b(qr0Var.g());
        float f = fC * 0.86f;
        float f2 = (fC - f) / 2.0f;
        float f3 = (fB - f) / 2.0f;
        ya yaVarQ = tg0.Q();
        float f4 = f2 + f;
        float f5 = f3 + f;
        float f6 = 0.3f * f;
        long jC = dk2.c(f6, f6);
        b33.c(yaVarQ, kc2.a(f2, f3, f4, f5, rb0.b(jC), rb0.c(jC)));
        qr0.X(qr0Var, yaVarQ, new a92(x20.c0(new c30(a9.c(4286267364L)), new c30(a9.c(4292948076L)), new c30(a9.c(4294937149L)), new c30(a9.c(4294955882L))), null, ka2.a(f2, f3), ka2.a(f4, f5)), 0.0f, null, 60);
        float f7 = f * 0.56f;
        float f8 = (fC - f7) / 2.0f;
        float f9 = (fB - f7) / 2.0f;
        long j = c30.d;
        float f10 = 0.28f * f7;
        qr0.B0(qr0Var, j, ka2.a(f8, f9), tb2.a(f7, f7), dk2.c(f10, f10), new h44(qr0Var.i0(2.2f), 0.0f, 0, 0, null, 30), 224);
        qr0.o0(qr0Var, j, 0.22f * f7, ka2.a(fC / 2.0f, fB / 2.0f), new h44(qr0Var.i0(2.0f), 0.0f, 0, 0, null, 30), 104);
        qr0.o0(qr0Var, j, f7 * 0.06f, ka2.a((0.74f * f7) + f8, (f7 * 0.26f) + f9), null, 120);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesign$lambda$148(double d, int i, ma1 ma1Var, ma1 ma1Var2, int i2, int i3, x60 x60Var, int i4) {
        HomeScreenRedesign(d, i, ma1Var, ma1Var2, x60Var, ka2.T(i2 | 1), i3);
        return ti4.a;
    }

    private static final void HomeScreenRedesignPreview(x60 x60Var, int i) {
        e70 e70Var = (e70) x60Var;
        e70Var.a0(-982738194);
        if (i == 0 && e70Var.E()) {
            e70Var.S();
        } else {
            Object objN = e70Var.N();
            ah ahVar = v60.a;
            if (objN == ahVar) {
                objN = new lh1(2);
                e70Var.i0(objN);
            }
            ma1 ma1Var = (ma1) objN;
            Object objN2 = e70Var.N();
            if (objN2 == ahVar) {
                objN2 = new lh1(3);
                e70Var.i0(objN2);
            }
            HomeScreenRedesign(5.1d, 0, ma1Var, (ma1) objN2, e70Var, 3462, 2);
        }
        jg3 jg3VarV = e70Var.v();
        if (jg3VarV != null) {
            jg3VarV.d = new gs0(i, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesignPreview$lambda$150$lambda$149(String str) {
        str.getClass();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesignPreview$lambda$152$lambda$151(String str) {
        str.getClass();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 HomeScreenRedesignPreview$lambda$153(int i, x60 x60Var, int i2) {
        HomeScreenRedesignPreview(x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    /* JADX INFO: renamed from: redesignGlass-H2RKhps, reason: not valid java name */
    private static final xm2 m182redesignGlassH2RKhps(xm2 xm2Var, float f, long j) {
        vn3 vn3VarB = wn3.b(f);
        xm2 xm2VarA = androidx.compose.foundation.a.a(qp1.w(cd2.K(xm2Var, 14.0f, vn3VarB, c30.c(0.35f, j), c30.c(0.45f, j), 4), vn3VarB), ah.v(x20.c0(new c30(RedesignGlassTop), new c30(RedesignGlassBottom)), 0.0f, 0.0f, 14), null, 6);
        long j2 = c30.d;
        return iy.i(androidx.compose.foundation.a.a(xm2VarA, ah.r(x20.c0(new c30(c30.c(0.08f, j2)), new c30(c30.i), new c30(c30.c(0.1f, j))), 0L, 0L, 14), null, 6), 1.0f, ah.r(x20.c0(new c30(c30.c(0.85f, RedesignIce)), new c30(c30.c(0.3f, j)), new c30(c30.c(0.15f, j2)), new c30(c30.c(0.85f, j))), 0L, 0L, 14), vn3VarB);
    }

    /* JADX INFO: renamed from: redesignGlass-H2RKhps$default, reason: not valid java name */
    public static /* synthetic */ xm2 m183redesignGlassH2RKhps$default(xm2 xm2Var, float f, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = RedesignViolet;
        }
        return m182redesignGlassH2RKhps(xm2Var, f, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: redesignGlowBehind-Hht5A8o, reason: not valid java name */
    public static final xm2 m184redesignGlowBehindHht5A8o(xm2 xm2Var, long j, float f) {
        return androidx.compose.ui.draw.a.a(xm2Var, new gg(f, 1, j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 redesignGlowBehind_Hht5A8o$lambda$0(float f, long j, qr0 qr0Var) {
        qr0Var.getClass();
        float fC = (fy3.c(qr0Var.g()) / 2.0f) + qr0Var.i0(f);
        qr0.A(qr0Var, new te3(x20.c0(new c30(c30.c(0.45f, j)), new c30(c30.i)), qr0Var.s0(), fC), fC, qr0Var.s0(), 0.0f, null, 120);
        return ti4.a;
    }
}
