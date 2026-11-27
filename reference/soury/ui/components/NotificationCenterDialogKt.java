package com.example.ui.components;

import androidx.compose.foundation.layout.LayoutWeightElement;
import com.example.data.InAppNotification;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import defpackage.a72;
import defpackage.a9;
import defpackage.a92;
import defpackage.ah;
import defpackage.ao3;
import defpackage.b31;
import defpackage.b94;
import defpackage.be;
import defpackage.c30;
import defpackage.ch;
import defpackage.cq;
import defpackage.d02;
import defpackage.dk2;
import defpackage.e13;
import defpackage.e70;
import defpackage.fg4;
import defpackage.fs0;
import defpackage.g0;
import defpackage.gd3;
import defpackage.h43;
import defpackage.ha2;
import defpackage.hb4;
import defpackage.hg;
import defpackage.hk1;
import defpackage.hk2;
import defpackage.hl2;
import defpackage.hn0;
import defpackage.ik1;
import defpackage.iy;
import defpackage.j71;
import defpackage.jg3;
import defpackage.k42;
import defpackage.ka1;
import defpackage.ka2;
import defpackage.kg;
import defpackage.lm4;
import defpackage.ma1;
import defpackage.nj1;
import defpackage.o90;
import defpackage.q92;
import defpackage.qh4;
import defpackage.qp1;
import defpackage.r60;
import defpackage.rd2;
import defpackage.rp1;
import defpackage.s00;
import defpackage.s60;
import defpackage.s70;
import defpackage.sf2;
import defpackage.sg;
import defpackage.t62;
import defpackage.tb2;
import defpackage.td2;
import defpackage.ti4;
import defpackage.tp2;
import defpackage.u30;
import defpackage.um2;
import defpackage.uo;
import defpackage.us0;
import defpackage.v50;
import defpackage.v60;
import defpackage.vc;
import defpackage.vk4;
import defpackage.vo;
import defpackage.w20;
import defpackage.w30;
import defpackage.wn3;
import defpackage.x04;
import defpackage.x20;
import defpackage.x60;
import defpackage.x74;
import defpackage.xm2;
import defpackage.xr;
import defpackage.yg;
import defpackage.z34;
import defpackage.zg;
import defpackage.zn3;
import io.ktor.sse.ServerSentEventKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/soury-analysis/extracted/classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\u0010\u001a\u00020\r2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013²\u0006\u000e\u0010\u0012\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/example/data/InAppNotification;", "n", "", "notificationTileRes", "(Lcom/example/data/InAppNotification;)Ljava/lang/Integer;", "", "timestamp", "", "getGroupHeaderTitle", "(J)Ljava/lang/String;", "", "notifications", "Lkotlin/Function0;", "Lti4;", "onClearAll", "onClose", "NotificationCenterDialog", "(Ljava/util/List;Lka1;Lka1;Lx60;I)V", "filterType", "app"}, k = 2, mv = {2, 2, 0}, xi = ha2.i)
public final class NotificationCenterDialogKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v5 */
    public static final void NotificationCenterDialog(List<InAppNotification> list, ka1 ka1Var, ka1 ka1Var2, x60 x60Var, int i) {
        ?? arrayList;
        e70 e70Var;
        list.getClass();
        ka1Var.getClass();
        ka1Var2.getClass();
        e70 e70Var2 = (e70) x60Var;
        e70Var2.a0(162956377);
        int i2 = (i & 6) == 0 ? (e70Var2.i(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= e70Var2.i(ka1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= e70Var2.i(ka1Var2) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && e70Var2.E()) {
            e70Var2.S();
            e70Var = e70Var2;
        } else {
            Object objN = e70Var2.N();
            ah ahVar = v60.a;
            if (objN == ahVar) {
                objN = q92.u("all", gd3.x);
                e70Var2.i0(objN);
            }
            tp2 tp2Var = (tp2) objN;
            boolean zG = e70Var2.g(NotificationCenterDialog$lambda$2(tp2Var)) | e70Var2.g(list);
            Object objN2 = e70Var2.N();
            if (zG || objN2 == ahVar) {
                if (rp1.l(NotificationCenterDialog$lambda$2(tp2Var), "all")) {
                    arrayList = list;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (rp1.l(((InAppNotification) obj).getType(), NotificationCenterDialog$lambda$2(tp2Var))) {
                            arrayList.add(obj);
                        }
                    }
                }
                objN2 = w20.s1(new Comparator() { // from class: com.example.ui.components.NotificationCenterDialogKt$NotificationCenterDialog$lambda$6$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return b31.V(Long.valueOf(((InAppNotification) t2).getTimestamp()), Long.valueOf(((InAppNotification) t).getTimestamp()));
                    }
                }, arrayList);
                e70Var2.i0(objN2);
            }
            List list2 = (List) objN2;
            boolean zG2 = e70Var2.g(list2);
            Object objN3 = e70Var2.N();
            Object obj2 = objN3;
            if (zG2 || objN3 == ahVar) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : list2) {
                    String groupHeaderTitle = getGroupHeaderTitle(((InAppNotification) obj3).getTimestamp());
                    Object arrayList2 = linkedHashMap.get(groupHeaderTitle);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(groupHeaderTitle, arrayList2);
                    }
                    ((List) arrayList2).add(obj3);
                }
                e70Var2.i0(linkedHashMap);
                obj2 = linkedHashMap;
            }
            e70 e70Var3 = e70Var2;
            qh4.b(ka1Var2, new hn0(3), rp1.P(1085472368, new sf2(ka1Var2, list, ka1Var, tp2Var, list2, (Map) obj2), e70Var2), e70Var3, ((i3 >> 6) & 14) | 432, 0);
            e70Var = e70Var3;
        }
        jg3 jg3VarV = e70Var.v();
        if (jg3VarV != null) {
            jg3VarV.d = new kg(list, ka1Var, ka1Var2, i, 5);
        }
    }

    private static final String NotificationCenterDialog$lambda$2(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 NotificationCenterDialog$lambda$37(ka1 ka1Var, List list, ka1 ka1Var2, tp2 tp2Var, List list2, Map map, x60 x60Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        a92 a92Var;
        int i2;
        vc vcVar = vc.r;
        zg zgVar = d02.c;
        vo voVar = x74.o;
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarI = iy.i(androidx.compose.foundation.a.a(qp1.w(androidx.compose.foundation.layout.d.h(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 16.0f, 0.0f, 2), 0.0f, 1), wn3.b(36.0f)), ah.v(x20.c0(new c30(a9.c(4280949581L)), new c30(a9.c(4279569963L))), 0.0f, 0.0f, 14), wn3.b(36.0f), 4), 1.5f, ah.v(x20.c0(new c30(a9.c(4288379880L)), new c30(a9.c(4283117194L))), 0.0f, 0.0f, 14), wn3.b(36.0f));
                hk2 hk2VarD = cq.d(voVar, false);
                e70 e70Var2 = (e70) x60Var;
                int i3 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(e70Var2, xm2VarI);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                vc vcVar2 = r60.e;
                rd2.L(e70Var2, vcVar2, hk2VarD);
                vc vcVar3 = r60.d;
                rd2.L(e70Var2, vcVar3, h43VarN);
                vc vcVar4 = r60.f;
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var2, i3, vcVar4);
                }
                vc vcVar5 = r60.c;
                rd2.L(e70Var2, vcVar5, xm2VarA);
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(um2Var, 20.0f);
                w30 w30VarA = u30.a(zgVar, x74.w, e70Var2, 0);
                int i4 = e70Var2.P;
                h43 h43VarN2 = e70Var2.n();
                xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarJ);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar2, w30VarA);
                rd2.L(e70Var2, vcVar3, h43VarN2);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var2, i4, vcVar4);
                }
                rd2.L(e70Var2, vcVar5, xm2VarA2);
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ah ahVar = d02.f;
                uo uoVar = x74.u;
                ao3 ao3VarA = zn3.a(ahVar, uoVar, e70Var2, 54);
                int i5 = e70Var2.P;
                h43 h43VarN3 = e70Var2.n();
                xm2 xm2VarA3 = dk2.A(e70Var2, xm2VarD);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar2, ao3VarA);
                rd2.L(e70Var2, vcVar3, h43VarN3);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var2, i5, vcVar4);
                }
                rd2.L(e70Var2, vcVar5, xm2VarA3);
                yg ygVar = d02.a;
                ao3 ao3VarA2 = zn3.a(ygVar, uoVar, e70Var2, 48);
                int i6 = e70Var2.P;
                h43 h43VarN4 = e70Var2.n();
                xm2 xm2VarA4 = dk2.A(e70Var2, um2Var);
                e70Var2.c0();
                vo voVar2 = voVar;
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar2, ao3VarA2);
                rd2.L(e70Var2, vcVar3, h43VarN4);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i6))) {
                    be.p(i6, e70Var2, i6, vcVar4);
                }
                rd2.L(e70Var2, vcVar5, xm2VarA4);
                rp1.h(tb2.s(2131099753, e70Var2, 0), null, androidx.compose.foundation.layout.d.k(um2Var, 52.0f), null, o90.b, 0.0f, null, e70Var2, 25008, 104);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var, 12.0f));
                long j = c30.d;
                long jR = vk4.r(28);
                j71 j71Var = j71.f;
                hb4.b("مركز الإشعارات", null, j, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                e70Var2.r(true);
                boolean zIsEmpty = list.isEmpty();
                ah ahVar2 = v60.a;
                if (zIsEmpty) {
                    z = true;
                    z2 = false;
                    e70Var2.Y(512567538);
                } else {
                    e70Var2.Y(517775104);
                    boolean zG = e70Var2.g(ka1Var2);
                    Object objN = e70Var2.N();
                    if (zG || objN == ahVar2) {
                        objN = new hg(8, ka1Var2);
                        e70Var2.i0(objN);
                    }
                    xm2 xm2VarJ2 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.f(um2Var, false, null, (ka1) objN, 7), 4.0f);
                    ao3 ao3VarA3 = zn3.a(ygVar, uoVar, e70Var2, 48);
                    int i7 = e70Var2.P;
                    h43 h43VarN5 = e70Var2.n();
                    xm2 xm2VarA5 = dk2.A(e70Var2, xm2VarJ2);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.m(s70Var);
                    } else {
                        e70Var2.l0();
                    }
                    rd2.L(e70Var2, vcVar2, ao3VarA3);
                    rd2.L(e70Var2, vcVar3, h43VarN5);
                    if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i7))) {
                        be.p(i7, e70Var2, i7, vcVar4);
                    }
                    rd2.L(e70Var2, vcVar5, xm2VarA5);
                    ik1 ik1VarB = xr.w;
                    if (ik1VarB == null) {
                        hk1 hk1Var = new hk1("Outlined.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i8 = lm4.a;
                        x04 x04Var = new x04(c30.b);
                        sg sgVar = new sg((byte) 0, 3);
                        sgVar.m(16.0f, 9.0f);
                        sgVar.s(10.0f);
                        sgVar.i(8.0f);
                        sgVar.r(9.0f);
                        sgVar.j(8.0f);
                        sgVar.n(-1.5f, -6.0f);
                        sgVar.j(-5.0f);
                        sgVar.l(-1.0f, 1.0f);
                        sgVar.i(5.0f);
                        sgVar.s(2.0f);
                        sgVar.j(14.0f);
                        sgVar.r(4.0f);
                        sgVar.j(-3.5f);
                        sgVar.l(-1.0f, -1.0f);
                        sgVar.f();
                        sgVar.m(18.0f, 7.0f);
                        sgVar.i(6.0f);
                        sgVar.s(12.0f);
                        sgVar.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        sgVar.j(8.0f);
                        sgVar.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        sgVar.r(7.0f);
                        sgVar.f();
                        hk1.a(hk1Var, sgVar.b, x04Var);
                        ik1VarB = hk1Var.b();
                        xr.w = ik1VarB;
                    }
                    nj1.a(ik1VarB, "مسح الكل", androidx.compose.foundation.layout.d.k(um2Var, 22.0f), a9.c(4294929259L), e70Var2, 3504, 0);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var, 4.0f));
                    hb4.b("مسح الكل", null, a9.c(4294929259L), vk4.r(16), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    z = true;
                    e70Var2.r(true);
                    z2 = false;
                }
                e70Var2.r(z2);
                s00.t(e70Var2, z, um2Var, 16.0f, e70Var2);
                xm2 xm2VarJ3 = androidx.compose.foundation.layout.a.j(iy.h(androidx.compose.foundation.a.b(qp1.w(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 52.0f), wn3.b(26.0f)), a9.b(452984831), fg4.g), 1.0f, a9.b(788529151), wn3.b(26.0f)), 4.0f);
                ao3 ao3VarA4 = zn3.a(new ch(4.0f, true, vcVar), x74.t, e70Var2, 6);
                int i9 = e70Var2.P;
                h43 h43VarN6 = e70Var2.n();
                xm2 xm2VarA6 = dk2.A(e70Var2, xm2VarJ3);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar2, ao3VarA4);
                rd2.L(e70Var2, vcVar3, h43VarN6);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i9))) {
                    be.p(i9, e70Var2, i9, vcVar4);
                }
                rd2.L(e70Var2, vcVar5, xm2VarA6);
                List<e13> listC0 = x20.c0(new e13("all", "الكل"), new e13("service", "الخدمات"), new e13("info", "معلومات"));
                e70Var2.Y(-1349884776);
                for (e13 e13Var : listC0) {
                    String str = (String) e13Var.a;
                    String str2 = (String) e13Var.b;
                    boolean zL = rp1.l(NotificationCenterDialog$lambda$2(tp2Var), str);
                    if (1.0f <= 0.0d) {
                        defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                        return null;
                    }
                    xm2 xm2VarW = qp1.w(androidx.compose.foundation.layout.d.b(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), wn3.b(24.0f));
                    if (zL) {
                        a92Var = new a92(x20.c0(new c30(a9.c(4288375786L)), new c30(a9.c(4285284293L))), null, ka2.a(0.0f, 0.0f), ka2.a(Float.POSITIVE_INFINITY, 0.0f));
                    } else {
                        long j2 = c30.i;
                        a92Var = new a92(x20.c0(new c30(j2), new c30(j2)), null, ka2.a(0.0f, 0.0f), ka2.a(Float.POSITIVE_INFINITY, 0.0f));
                    }
                    xm2 xm2VarA7 = androidx.compose.foundation.a.a(xm2VarW, a92Var, null, 6);
                    boolean zG2 = e70Var2.g(str);
                    Object objN2 = e70Var2.N();
                    if (zG2 || objN2 == ahVar2) {
                        i2 = 7;
                        objN2 = new fs0(str, tp2Var, i2);
                        e70Var2.i0(objN2);
                    } else {
                        i2 = 7;
                    }
                    xm2 xm2VarF = androidx.compose.foundation.a.f(xm2VarA7, false, null, (ka1) objN2, i2);
                    vo voVar3 = voVar2;
                    hk2 hk2VarD2 = cq.d(voVar3, false);
                    int i10 = e70Var2.P;
                    h43 h43VarN7 = e70Var2.n();
                    xm2 xm2VarA8 = dk2.A(e70Var2, xm2VarF);
                    s60.h.getClass();
                    s70 s70Var2 = r60.b;
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.m(s70Var2);
                    } else {
                        e70Var2.l0();
                    }
                    rd2.L(e70Var2, r60.e, hk2VarD2);
                    rd2.L(e70Var2, r60.d, h43VarN7);
                    vc vcVar6 = r60.f;
                    if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i10))) {
                        be.p(i10, e70Var2, i10, vcVar6);
                    }
                    rd2.L(e70Var2, r60.c, xm2VarA8);
                    hb4.b(str2, null, zL ? c30.d : a9.c(4292271342L), vk4.r(17), zL ? j71.f : j71.c, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3072, 0, 131026);
                    e70Var2.r(true);
                    voVar2 = voVar3;
                }
                vo voVar4 = voVar2;
                e70Var2.r(false);
                e70Var2.r(true);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                xm2 xm2VarJ4 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f).j(new LayoutWeightElement(1.0f, false));
                hk2 hk2VarD3 = cq.d(x74.d, false);
                int i11 = e70Var2.P;
                h43 h43VarN8 = e70Var2.n();
                xm2 xm2VarA9 = dk2.A(e70Var2, xm2VarJ4);
                s60.h.getClass();
                s70 s70Var3 = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var3);
                } else {
                    e70Var2.l0();
                }
                vc vcVar7 = r60.e;
                rd2.L(e70Var2, vcVar7, hk2VarD3);
                vc vcVar8 = r60.d;
                rd2.L(e70Var2, vcVar8, h43VarN8);
                vc vcVar9 = r60.f;
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i11))) {
                    be.p(i11, e70Var2, i11, vcVar9);
                }
                vc vcVar10 = r60.c;
                rd2.L(e70Var2, vcVar10, xm2VarA9);
                if (list2.isEmpty()) {
                    e70Var2.Y(-682024351);
                    xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 40.0f, 1);
                    w30 w30VarA2 = u30.a(zgVar, x74.x, e70Var2, 48);
                    int i12 = e70Var2.P;
                    h43 h43VarN9 = e70Var2.n();
                    xm2 xm2VarA10 = dk2.A(e70Var2, xm2VarL);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.m(s70Var3);
                    } else {
                        e70Var2.l0();
                    }
                    rd2.L(e70Var2, vcVar7, w30VarA2);
                    rd2.L(e70Var2, vcVar8, h43VarN9);
                    if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i12))) {
                        be.p(i12, e70Var2, i12, vcVar9);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA10);
                    nj1.a(vk4.l(), null, androidx.compose.foundation.layout.d.k(um2Var, 56.0f), a9.c(2161564910L), e70Var2, 3504, 0);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                    hb4.b("لا توجد إشعارات في هذا القسم", null, a9.c(4292271342L), vk4.r(14), null, null, 0L, null, new b94(3), 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 130546);
                    z3 = true;
                    e70Var2.r(true);
                    e70Var2.r(false);
                } else {
                    e70Var2.Y(-680796286);
                    ch chVar = new ch(12.0f, true, vcVar);
                    xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                    boolean zI = e70Var2.i(map);
                    Object objN3 = e70Var2.N();
                    if (zI || objN3 == ahVar2) {
                        objN3 = new g0(map, 23);
                        e70Var2.i0(objN3);
                    }
                    d02.e(xm2VarD2, null, null, chVar, null, null, false, (ma1) objN3, e70Var2, 24582, 238);
                    e70Var2.r(false);
                    z3 = true;
                }
                s00.t(e70Var2, z3, um2Var, 16.0f, e70Var2);
                xm2 xm2VarH = iy.h(androidx.compose.foundation.a.a(qp1.w(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 56.0f), wn3.b(28.0f)), new a92(x20.c0(new c30(a9.c(4280244830L)), new c30(a9.c(4279517258L))), null, ka2.a(0.0f, 0.0f), ka2.a(Float.POSITIVE_INFINITY, 0.0f)), null, 6), 1.0f, a9.b(1715060656), wn3.b(28.0f));
                boolean zG3 = e70Var2.g(ka1Var);
                Object objN4 = e70Var2.N();
                if (zG3 || objN4 == ahVar2) {
                    objN4 = new hg(9, ka1Var);
                    e70Var2.i0(objN4);
                }
                xm2 xm2VarF2 = androidx.compose.foundation.a.f(xm2VarH, false, null, (ka1) objN4, 7);
                hk2 hk2VarD4 = cq.d(voVar4, false);
                int i13 = e70Var2.P;
                h43 h43VarN10 = e70Var2.n();
                xm2 xm2VarA11 = dk2.A(e70Var2, xm2VarF2);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var3);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar7, hk2VarD4);
                rd2.L(e70Var2, vcVar8, h43VarN10);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i13))) {
                    be.p(i13, e70Var2, i13, vcVar9);
                }
                rd2.L(e70Var2, vcVar10, xm2VarA11);
                hb4.b("إغلاق", null, c30.d, vk4.r(20), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                be.r(e70Var2, true, true, true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$13$lambda$11$lambda$10(ka1 ka1Var) {
        ka1Var.invoke();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$18$lambda$17$lambda$15$lambda$14(String str, tp2 tp2Var) {
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29(Map map, a72 a72Var) {
        a72Var.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            a72.a(a72Var, hl2.m("header_", str), new v50(true, -20777659, new us0(str, 3)), 2);
            td2 td2Var = new td2(14);
            NotificationCenterDialogKt$NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29$lambda$28$$inlined$items$default$1 notificationCenterDialogKt$NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29$lambda$28$$inlined$items$default$1 = NotificationCenterDialogKt$NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29$lambda$28$$inlined$items$default$1.INSTANCE;
            ((t62) a72Var).R(list.size(), new NotificationCenterDialogKt$NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29$lambda$28$$inlined$items$default$2(td2Var, list), new NotificationCenterDialogKt$NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29$lambda$28$$inlined$items$default$3(notificationCenterDialogKt$NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29$lambda$28$$inlined$items$default$1, list), new v50(true, -632812321, new NotificationCenterDialogKt$NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29$lambda$28$$inlined$items$default$4(list)));
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29$lambda$28$lambda$21(String str, k42 k42Var, x60 x60Var, int i) {
        k42Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                uo uoVar = x74.u;
                um2 um2Var = um2.a;
                xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 4.0f, 1);
                ao3 ao3VarA = zn3.a(d02.a, uoVar, x60Var, 48);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarL);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, r60.e, ao3VarA);
                rd2.L(x60Var, r60.d, h43VarN);
                vc vcVar = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar);
                }
                rd2.L(x60Var, r60.c, xm2VarA);
                hb4.b(str, null, c30.d, vk4.r(22), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var, 12.0f));
                if (1.0f <= 0.0d) {
                    defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                    return null;
                }
                cq.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.f(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f), a9.b(654311423), fg4.g), x60Var, 0);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29$lambda$28$lambda$22(InAppNotification inAppNotification) {
        inAppNotification.getClass();
        return inAppNotification.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 NotificationCenterDialog$lambda$37$lambda$36$lambda$35$lambda$33$lambda$32(ka1 ka1Var) {
        ka1Var.invoke();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 NotificationCenterDialog$lambda$38(List list, ka1 ka1Var, ka1 ka1Var2, int i, x60 x60Var, int i2) {
        NotificationCenterDialog(list, ka1Var, ka1Var2, x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    private static final String getGroupHeaderTitle(long j) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        boolean z = calendar.get(1) == calendar2.get(1);
        int i = calendar.get(6);
        int i2 = calendar2.get(6);
        if (z && i == i2) {
            return "اليوم";
        }
        if (z && i - i2 == 1) {
            return "أمس";
        }
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(j));
        str.getClass();
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer notificationTileRes(InAppNotification inAppNotification) {
        if (z34.S(inAppNotification.getTitle() + ServerSentEventKt.SPACE + inAppNotification.getMessage(), "رصيد", false)) {
            return 2131099755;
        }
        String type = inAppNotification.getType();
        int iHashCode = type.hashCode();
        if (iHashCode != -1095396929) {
            if (iHashCode == 3237038) {
                type.equals("info");
                return 2131099754;
            }
            if (iHashCode == 1984153269 && type.equals("service")) {
                return 2131099752;
            }
        } else if (type.equals("competition")) {
            return null;
        }
        return 2131099754;
    }
}
