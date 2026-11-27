package com.example.ui.screens;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.credentials.CredentialOption;
import com.example.data.AiRouterManager;
import com.example.data.AppStateKt;
import com.example.data.ChatMessage;
import com.example.data.LeaderboardUser;
import com.example.data.PurchaseRecord;
import com.example.data.UserProfile;
import com.example.data.UserRequest;
import com.example.data.VaultItem;
import com.example.ui.AppViewModel;
import com.example.ui.ShamCashInvoice;
import com.example.ui.components.AestheticAvatarKt;
import com.example.ui.components.GlassmorphismKt;
import com.example.ui.components.SettingsPartsKt;
import com.example.ui.screens.DrawerScreensKt;
import com.example.ui.theme.ColorKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.messaging.Constants;
import defpackage.a72;
import defpackage.a9;
import defpackage.a92;
import defpackage.ab1;
import defpackage.ac4;
import defpackage.ad2;
import defpackage.ah;
import defpackage.ak;
import defpackage.am1;
import defpackage.ao3;
import defpackage.ap2;
import defpackage.ap4;
import defpackage.at0;
import defpackage.az2;
import defpackage.b03;
import defpackage.b31;
import defpackage.b4;
import defpackage.b94;
import defpackage.bd2;
import defpackage.be;
import defpackage.bk;
import defpackage.bk1;
import defpackage.bo3;
import defpackage.bp;
import defpackage.bs0;
import defpackage.c03;
import defpackage.c13;
import defpackage.c30;
import defpackage.cb1;
import defpackage.cd0;
import defpackage.cd2;
import defpackage.ch;
import defpackage.cm1;
import defpackage.co3;
import defpackage.cq;
import defpackage.ct0;
import defpackage.d02;
import defpackage.d20;
import defpackage.dc4;
import defpackage.dd0;
import defpackage.df1;
import defpackage.df4;
import defpackage.dk2;
import defpackage.dk4;
import defpackage.ds0;
import defpackage.e13;
import defpackage.e70;
import defpackage.ed;
import defpackage.ek;
import defpackage.es0;
import defpackage.ex;
import defpackage.ez0;
import defpackage.f44;
import defpackage.fc0;
import defpackage.fc2;
import defpackage.fg4;
import defpackage.fm3;
import defpackage.fs0;
import defpackage.fy3;
import defpackage.g23;
import defpackage.g44;
import defpackage.gd3;
import defpackage.gk;
import defpackage.gs0;
import defpackage.gt0;
import defpackage.gw;
import defpackage.gw3;
import defpackage.h43;
import defpackage.h44;
import defpackage.ha2;
import defpackage.hb4;
import defpackage.hg;
import defpackage.hk1;
import defpackage.hk2;
import defpackage.hl2;
import defpackage.ht0;
import defpackage.i23;
import defpackage.i33;
import defpackage.i7;
import defpackage.ik1;
import defpackage.is0;
import defpackage.it0;
import defpackage.iu0;
import defpackage.iy;
import defpackage.j30;
import defpackage.j71;
import defpackage.j74;
import defpackage.ja3;
import defpackage.jg0;
import defpackage.jg3;
import defpackage.js0;
import defpackage.k24;
import defpackage.k30;
import defpackage.k42;
import defpackage.ka1;
import defpackage.ka2;
import defpackage.ks0;
import defpackage.l7;
import defpackage.lm4;
import defpackage.lx;
import defpackage.m33;
import defpackage.m40;
import defpackage.m94;
import defpackage.ma1;
import defpackage.mg;
import defpackage.ms0;
import defpackage.mu0;
import defpackage.n02;
import defpackage.n2;
import defpackage.na0;
import defpackage.nj1;
import defpackage.ns0;
import defpackage.o90;
import defpackage.ok;
import defpackage.os0;
import defpackage.ps0;
import defpackage.pt0;
import defpackage.q33;
import defpackage.q92;
import defpackage.qh0;
import defpackage.qh4;
import defpackage.qp1;
import defpackage.qq1;
import defpackage.qr0;
import defpackage.qs;
import defpackage.qs0;
import defpackage.qt0;
import defpackage.qx;
import defpackage.r60;
import defpackage.rd2;
import defpackage.rp1;
import defpackage.rs;
import defpackage.rs0;
import defpackage.s00;
import defpackage.s4;
import defpackage.s60;
import defpackage.s64;
import defpackage.s70;
import defpackage.s92;
import defpackage.se;
import defpackage.sg;
import defpackage.ss0;
import defpackage.st0;
import defpackage.sv3;
import defpackage.t62;
import defpackage.t70;
import defpackage.tb2;
import defpackage.te3;
import defpackage.tg0;
import defpackage.th2;
import defpackage.ti4;
import defpackage.to;
import defpackage.tp2;
import defpackage.u30;
import defpackage.u6;
import defpackage.u70;
import defpackage.u74;
import defpackage.ua0;
import defpackage.um2;
import defpackage.uo;
import defpackage.us0;
import defpackage.v10;
import defpackage.v50;
import defpackage.v60;
import defpackage.vb4;
import defpackage.vc;
import defpackage.vk4;
import defpackage.vn3;
import defpackage.vo;
import defpackage.vo2;
import defpackage.w20;
import defpackage.w30;
import defpackage.wb4;
import defpackage.wn3;
import defpackage.x04;
import defpackage.x20;
import defpackage.x23;
import defpackage.x30;
import defpackage.x60;
import defpackage.x74;
import defpackage.xd2;
import defpackage.xk;
import defpackage.xm2;
import defpackage.xp;
import defpackage.xs0;
import defpackage.xv0;
import defpackage.y23;
import defpackage.y30;
import defpackage.yg;
import defpackage.yk;
import defpackage.yk2;
import defpackage.yq;
import defpackage.ys0;
import defpackage.z34;
import defpackage.za;
import defpackage.zg;
import defpackage.zm3;
import defpackage.zn3;
import defpackage.zs0;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/soury-analysis/extracted/classes.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001ac\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010 \u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\fH\u0007¢\u0006\u0004\b \u0010!\u001a;\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\fH\u0007¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)\u001a'\u0010,\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060*H\u0007¢\u0006\u0004\b,\u0010-\u001a5\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b0\u00101\u001a\u001b\u00106\u001a\u00020\u0002*\u00020\u00022\u0006\u00103\u001a\u00020.H\u0002¢\u0006\u0004\b4\u00105\u001a%\u00108\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060*H\u0007¢\u0006\u0004\b8\u00109\u001a\u0017\u0010:\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b:\u0010)\u001a3\u0010A\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u00112\b\b\u0002\u0010=\u001a\u00020.2\b\b\u0002\u0010>\u001a\u00020\fH\u0003¢\u0006\u0004\b?\u0010@\u001a%\u0010E\u001a\u00020\u00062\u0006\u0010C\u001a\u00020B2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060*H\u0007¢\u0006\u0004\bE\u0010F\u001a\u0015\u0010I\u001a\u00020H2\u0006\u0010G\u001a\u00020\u0011¢\u0006\u0004\bI\u0010J\u001a\u0015\u0010K\u001a\u00020.2\u0006\u0010G\u001a\u00020\u0011¢\u0006\u0004\bK\u0010L\u001a\u0017\u0010M\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\bM\u0010)\u001a\u0017\u0010N\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\bN\u0010)\u001a\u0017\u0010O\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\bO\u0010)\u001a'\u0010Q\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u000e\b\u0002\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00060*H\u0007¢\u0006\u0004\bQ\u0010-\u001a'\u0010R\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u000e\b\u0002\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00060*H\u0007¢\u0006\u0004\bR\u0010-\"\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020T0S8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X¨\u0006\u009e\u0001²\u0006\f\u0010Z\u001a\u00020Y8\nX\u008a\u0084\u0002²\u0006\f\u0010[\u001a\u00020Y8\nX\u008a\u0084\u0002²\u0006\f\u0010\\\u001a\u00020Y8\nX\u008a\u0084\u0002²\u0006\f\u0010]\u001a\u00020Y8\nX\u008a\u0084\u0002²\u0006\f\u0010_\u001a\u00020^8\nX\u008a\u0084\u0002²\u0006\u000e\u0010`\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010b\u001a\b\u0012\u0004\u0012\u00020a0S8\nX\u008a\u0084\u0002²\u0006\f\u0010c\u001a\u00020Y8\nX\u008a\u0084\u0002²\u0006\u0012\u0010e\u001a\b\u0012\u0004\u0012\u00020d0S8\nX\u008a\u0084\u0002²\u0006\f\u0010f\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010g\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010h\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010i\u001a\u0004\u0018\u00010\u00118\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010j\u001a\u0004\u0018\u00010d8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010_\u001a\u00020^8\nX\u008a\u0084\u0002²\u0006\u0018\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110k8\nX\u008a\u0084\u0002²\u0006\u000e\u0010m\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010n\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010p\u001a\u0004\u0018\u00010o8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010q\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010t\u001a\u00020s8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010u\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010w\u001a\u0004\u0018\u00010v8\nX\u008a\u0084\u0002²\u0006\f\u0010x\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010y\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010z\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010{\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010|\u001a\u00020s8\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010}\u001a\b\u0012\u0004\u0012\u00020B0S8\nX\u008a\u0084\u0002²\u0006\f\u0010_\u001a\u00020^8\nX\u008a\u0084\u0002²\u0006\u000e\u0010h\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010~\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u007f\u001a\u0004\u0018\u00010B8\n@\nX\u008a\u008e\u0002²\u0006\r\u0010\u0080\u0001\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\r\u0010\u0081\u0001\u001a\u00020Y8\nX\u008a\u0084\u0002²\u0006\f\u0010_\u001a\u00020^8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u0082\u00018\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u0082\u00018\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010S8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00018\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010S8\nX\u008a\u0084\u0002²\u0006\r\u0010\u008a\u0001\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u000f\u0010\u008b\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00118\n@\nX\u008a\u008e\u0002²\u0006\f\u0010_\u001a\u00020^8\nX\u008a\u0084\u0002²\u0006\u000f\u0010\u008d\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u008e\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u008f\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0090\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0091\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0092\u0001\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0093\u0001\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0094\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0095\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0096\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0097\u0001\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010_\u001a\u00020^8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010S8\nX\u008a\u0084\u0002²\u0006\r\u0010\u0098\u0001\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u000f\u0010\u008b\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0099\u0001\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u009a\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u009b\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u009c\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u009d\u0001\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "vipLevel", "Lxm2;", "modifier", "Lkotlin/Function1;", "Lx30;", "Lti4;", "content", "VipGlassPanel", "(ILxm2;Lcb1;Lx60;II)V", "Lyp0;", ContentDisposition.Parameters.Size, "", "showGlow", "BlueVerificationBadge-uFdPcIQ", "(Lxm2;FZLx60;II)V", "BlueVerificationBadge", "", ContentDisposition.Parameters.Name, "Ldc4;", "fontSize", "Lj71;", "fontWeight", "maxLines", "", "overflow", "isAnimationEnabled", "showVerificationBadge", "VipNameText-ciMquBY", "(Ljava/lang/String;IJLxm2;Lj71;IIZZLx60;II)V", "VipNameText", "compact", "VipLevelBadge", "(ILxm2;ZLx60;II)V", "avatar", "VipAvatar-TN_CM5M", "(Ljava/lang/String;IFLxm2;ZLx60;II)V", "VipAvatar", "Lcom/example/ui/AppViewModel;", "viewModel", "ProfileScreen", "(Lcom/example/ui/AppViewModel;Lx60;I)V", "Lkotlin/Function0;", "onNavigateToShamCash", "RechargeScreen", "(Lcom/example/ui/AppViewModel;Lka1;Lx60;II)V", "Lc30;", "accent", "PayPanel-KTwxG1Y", "(JLxm2;Lcb1;Lx60;II)V", "PayPanel", "color", "payDashedBorder-4WTKRHQ", "(Lxm2;J)Lxm2;", "payDashedBorder", "onBackClick", "ShamCashPaymentScreen", "(Lcom/example/ui/AppViewModel;Lka1;Lx60;I)V", "PurchaseHistoryScreen", Constants.ScionAnalytics.PARAM_LABEL, Values.VECTOR_MAP_VECTORS_KEY, "valueColor", "isBold", "DetailRow-cf5BqRc", "(Ljava/lang/String;Ljava/lang/String;JZLx60;II)V", "DetailRow", "Lcom/example/data/PurchaseRecord;", "record", "onClickDetails", "PurchaseHistoryItemCard", "(Lcom/example/data/PurchaseRecord;Lka1;Lx60;I)V", "iconType", "Lik1;", "getPurchaseCategoryIcon", "(Ljava/lang/String;)Lik1;", "getPurchaseCategoryTint", "(Ljava/lang/String;)J", "CartScreen", "LeaderboardScreen", "LiveSupportScreen", "onBack", "SettingsScreen", "AiChatScreen", "", "Lcom/example/ui/screens/VipLevelBenefit;", "VIP_BENEFITS_GUIDE", "Ljava/util/List;", "getVIP_BENEFITS_GUIDE", "()Ljava/util/List;", "", "shimmerOffset", "rotationAngle", "pulsingScale", "glowAlpha", "Lcom/example/data/UserProfile;", "userProfile", "isVaultOpen", "Lcom/example/data/UserRequest;", "allRequests", "animatedVipProgress", "Lcom/example/data/VaultItem;", "vaultItems", "isVaultLoading", "vaultError", "selectedFilter", "fullScreenImageUri", "itemToDelete", "", "paymentCredentials", "rechargeAmountText", "selectedMethod", "Landroid/net/Uri;", "selectedImageUri", "proofImageBase64", "isProcessingProof", "", "lastSubmitAt", "methodChosen", "Lcom/example/ui/ShamCashInvoice;", "shamCashInvoice", "shamCashBusy", "selectedCurrency", "topUpAmountText", "transactionId", "remainingMillis", "purchaseHistory", "searchQuery", "selectedRecordForDialog", "isPressed", "cardScale", "", "likedList", "followedList", "Lcom/example/data/LeaderboardUser;", "leaderboard", "selectedUser", "Lcom/example/data/ChatMessage;", "messages", "isAiThinking", "inputText", "expandedThoughtsId", "nameInput", "phoneInput", "emailInput", "passwordInput", "selectedAvatar", "receiveNotifications", "receiveNewProducts", "appLanguage", "displayCurrency", "geminiKeyInput", "isPasswordVisible", "isThinking", "showConfig", "tempKey", "tempBaseUrl", "tempModelId", "isKeyVisible", "app"}, k = 2, mv = {2, 2, 0}, xi = ha2.i)
public final class DrawerScreensKt {
    private static final List<VipLevelBenefit> VIP_BENEFITS_GUIDE = x20.c0(new VipLevelBenefit(0, "العضوية القياسية (Standard)", a9.c(4287323382L), "👤", "أسعار عادية بدون خصم", "دعم فني عبر نظام تذاكر الدعم القياسي فقط", "العضوية الافتراضية لجميع المستخدمين المسجلين الجدد.", null), new VipLevelBenefit(1, "العضوية البرونزية (Bronze)", a9.c(4291657522L), "🥉", "خصم مباشر 5% على جميع الطلبات", "شارة برونزية فريدة للاسم في لوحة الشرف", "تُمنح تلقائياً عند شحن رصيد تراكمي بقيمة $50 أو أكثر.", null), new VipLevelBenefit(2, "العضوية الفضية (Silver)", a9.c(4290822336L), "🥈", "خصم مباشر 10% على جميع الطلبات", "ميزة تسجيل الدخول السريع التلقائي الذكي الآمن", "تُمنح تلقائياً عند شحن رصيد تراكمي بقيمة $100 أو أكثر.", null), new VipLevelBenefit(3, "العضوية الذهبية الملكية (Royal Gold)", a9.c(4294956800L), "⭐", "خصم مباشر 15% على جميع الطلبات", "خط تواصل فوري وسريع على الواتساب مع مستشار مالي مخصص لجميع الاستشارات", "تُمنح تلقائياً عند شحن رصيد تراكمي بقيمة $150 أو أكثر.", null), new VipLevelBenefit(4, "العضوية الياقوتية الفاخرة (Premium Sapphire)", a9.c(4278241023L), "💎", "خصم مباشر 20% على جميع الطلبات", "أولوية قصوى لتنفيذ كافة الطلبات والخدمات السريعة تلقائياً خلال 60 ثانية", "تُمنح تلقائياً عند شحن رصيد تراكمي بقيمة $200 أو أكثر.", null), new VipLevelBenefit(5, "الرتبة الإمبراطورية الماسية (Imperial Diamond)", a9.c(4294901887L), "👑", "خصم مباشر 25% على جميع الطلبات", "كاش باك فوري 2% من الرصيد مع كل عملية شحن جديدة كلياً", "تُمنح تلقائياً لكبار الداعمين الذين يتجاوز شحنهم التراكمي $250.", null), new VipLevelBenefit(6, "السيادة الزمردية الكبرى (Grand Emerald Lord)", a9.c(4278255462L), "🛡️", "خصم مباشر 30% على جميع الطلبات", "إمكانية إرسال إشعارات جماعية لكافة مستخدمي المنصة مرة واحدة أسبوعياً", "رتبة استثنائية لكبار الشخصيات والشخصيات القيادية بالمنصة بشحن تراكمي يتجاوز $300.", null), new VipLevelBenefit(7, "العرش الإمبراطوري المقدس (Divine Emperor)", a9.c(4294914867L), "⚡", "خصم مباشر 35% على جميع الطلبات", "تحكم وإدارة كاملة لطلباتك الخاصة مع لوحة تحكم فورية ذكية وخاصة بالاتصال بالدعم الفني الأعلى على مدار الساعة", "الرتبة الأعلى والنهائية على مستوى التطبيق مخصصة لمؤسسي مجتمعاتنا الكبرى بشحن تراكمي يتجاوز $350.", null));

    /* JADX WARN: Removed duplicated region for block: B:100:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x034c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AiChatScreen(AppViewModel appViewModel, ka1 ka1Var, x60 x60Var, int i, int i2) {
        int i3;
        ka1 ka1Var2;
        ah ahVar;
        ka1 ka1Var3;
        tp2 tp2VarF;
        Object objN;
        Object objN2;
        Object objN3;
        boolean zG;
        Object objN4;
        boolean zG2;
        Object objN5;
        boolean zG3;
        Object objN6;
        Object objN7;
        int i4;
        ka1 ka1Var4;
        int i5;
        boolean z;
        Object objN8;
        ka1 ka1Var5;
        Object objN9;
        int i6;
        boolean zI;
        Object objN10;
        AppViewModel appViewModel2;
        ah ahVar2;
        int i7;
        e70 e70Var;
        vn3 vn3Var;
        tp2 tp2Var;
        String str;
        vc vcVar;
        boolean z2;
        int i8;
        boolean z3;
        tp2 tp2Var2;
        ka1 ka1Var6;
        jg3 jg3VarV;
        gd3 gd3Var = gd3.x;
        appViewModel.getClass();
        e70 e70Var2 = (e70) x60Var;
        e70Var2.a0(-2127839679);
        if ((i & 6) == 0) {
            i3 = i | (e70Var2.i(appViewModel) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                ka1Var2 = ka1Var;
                i3 |= e70Var2.i(ka1Var2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !e70Var2.E()) {
                int i10 = 26;
                ahVar = v60.a;
                if (i9 == 0) {
                    Object objN11 = e70Var2.N();
                    if (objN11 == ahVar) {
                        objN11 = new n2(i10);
                        e70Var2.i0(objN11);
                    }
                    ka1Var3 = (ka1) objN11;
                } else {
                    ka1Var3 = ka1Var2;
                }
                tp2VarF = vk4.f(appViewModel.getUserProfile(), e70Var2);
                tp2 tp2VarF2 = vk4.f(appViewModel.getRouterChatMessages(), e70Var2);
                tp2 tp2VarF3 = vk4.f(appViewModel.getIsRouterAiThinking(), e70Var2);
                objN = e70Var2.N();
                if (objN == ahVar) {
                    objN = q92.u("", gd3Var);
                    e70Var2.i0(objN);
                }
                tp2 tp2Var3 = (tp2) objN;
                objN2 = e70Var2.N();
                if (objN2 == ahVar) {
                    objN2 = q92.u(Boolean.FALSE, gd3Var);
                    e70Var2.i0(objN2);
                }
                tp2 tp2Var4 = (tp2) objN2;
                objN3 = e70Var2.N();
                if (objN3 == ahVar) {
                    objN3 = q92.u(null, gd3Var);
                    e70Var2.i0(objN3);
                }
                tp2 tp2Var5 = (tp2) objN3;
                zG = e70Var2.g(AiChatScreen$lambda$501(tp2VarF).getGeminiApiKey());
                objN4 = e70Var2.N();
                if (!zG || objN4 == ahVar) {
                    objN4 = q92.u(AiChatScreen$lambda$501(tp2VarF).getGeminiApiKey(), gd3Var);
                    e70Var2.i0(objN4);
                }
                tp2 tp2Var6 = (tp2) objN4;
                zG2 = e70Var2.g(AiChatScreen$lambda$501(tp2VarF).getAiBaseUrl());
                objN5 = e70Var2.N();
                if (!zG2 || objN5 == ahVar) {
                    objN5 = q92.u(AiChatScreen$lambda$501(tp2VarF).getAiBaseUrl(), gd3Var);
                    e70Var2.i0(objN5);
                }
                tp2 tp2Var7 = (tp2) objN5;
                zG3 = e70Var2.g(AiChatScreen$lambda$501(tp2VarF).getAiModelId());
                objN6 = e70Var2.N();
                if (!zG3 || objN6 == ahVar) {
                    objN6 = q92.u(AiChatScreen$lambda$501(tp2VarF).getAiModelId(), gd3Var);
                    e70Var2.i0(objN6);
                }
                tp2 tp2Var8 = (tp2) objN6;
                objN7 = e70Var2.N();
                if (objN7 == ahVar) {
                    objN7 = q92.u(Boolean.FALSE, gd3Var);
                    e70Var2.i0(objN7);
                }
                tp2 tp2Var9 = (tp2) objN7;
                String aiProvider = AiChatScreen$lambda$501(tp2VarF).getAiProvider();
                xm2 xm2VarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.c, ColorKt.getDeepNavyPurple(), fg4.g), 16.0f, 16.0f, 16.0f, 16.0f);
                w30 w30VarA = u30.a(d02.c, x74.w, e70Var2, 0);
                int i11 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(e70Var2, xm2VarM);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.l0();
                } else {
                    e70Var2.m(s70Var);
                }
                vc vcVar2 = r60.e;
                rd2.L(e70Var2, vcVar2, w30VarA);
                vc vcVar3 = r60.d;
                rd2.L(e70Var2, vcVar3, h43VarN);
                vc vcVar4 = r60.f;
                if (e70Var2.O) {
                    i4 = i3;
                    if (!rp1.l(e70Var2.N(), Integer.valueOf(i11))) {
                    }
                    vc vcVar5 = r60.c;
                    rd2.L(e70Var2, vcVar5, xm2VarA);
                    uo uoVar = x74.u;
                    um2 um2Var = um2.a;
                    ka1Var4 = ka1Var3;
                    xm2 xm2VarK = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), a9.b(452984831), wn3.b(12.0f)), 1.0f, ColorKt.getGlassBorder(), wn3.b(12.0f)), 12.0f, 8.0f);
                    yg ygVar = d02.a;
                    ao3 ao3VarA = zn3.a(ygVar, uoVar, e70Var2, 48);
                    i5 = e70Var2.P;
                    h43 h43VarN2 = e70Var2.n();
                    xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarK);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.m(s70Var);
                    } else {
                        e70Var2.l0();
                    }
                    rd2.L(e70Var2, vcVar2, ao3VarA);
                    rd2.L(e70Var2, vcVar3, h43VarN2);
                    if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i5))) {
                        be.p(i5, e70Var2, i5, vcVar4);
                    }
                    rd2.L(e70Var2, vcVar5, xm2VarA2);
                    z = (i4 & 112) != 32;
                    objN8 = e70Var2.N();
                    if (!z || objN8 == ahVar) {
                        ka1Var5 = ka1Var4;
                        objN8 = new hg(5, ka1Var5);
                        e70Var2.i0(objN8);
                    } else {
                        ka1Var5 = ka1Var4;
                    }
                    xm2 xm2VarK2 = androidx.compose.foundation.layout.d.k(um2Var, 36.0f);
                    long jB = a9.b(452984831);
                    vn3 vn3Var2 = wn3.a;
                    xm2 xm2VarB = androidx.compose.foundation.a.b(xm2VarK2, jB, vn3Var2);
                    ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt = ComposableSingletons$DrawerScreensKt.INSTANCE;
                    ka1 ka1Var7 = ka1Var5;
                    tg0.O((ka1) objN8, xm2VarB, false, null, composableSingletons$DrawerScreensKt.getLambda$1611046072$app(), e70Var2, 196608, 28);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var, 12.0f));
                    long jC = a9.c(4294956800L);
                    j71 j71Var = j71.f;
                    long jR = vk4.r(16);
                    co3 co3Var = co3.a;
                    hb4.b("شروحات السوري", co3Var.b(1.0f, true), jC, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131024);
                    objN9 = e70Var2.N();
                    if (objN9 == ahVar) {
                        objN9 = new ak(24, tp2Var4);
                        e70Var2.i0(objN9);
                    }
                    i6 = 4;
                    tg0.O((ka1) objN9, iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, 36.0f), !z34.d0(AiChatScreen$lambda$501(tp2VarF).getGeminiApiKey()) ? a9.b(872396547) : a9.b(446516957), vn3Var2), 1.0f, !z34.d0(AiChatScreen$lambda$501(tp2VarF).getGeminiApiKey()) ? a9.c(4294948611L) : c30.i, vn3Var2), false, null, rp1.P(-1337310993, new lx(tp2VarF, i6), e70Var2), e70Var2, 196614, 28);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var, 8.0f));
                    zI = e70Var2.i(appViewModel);
                    objN10 = e70Var2.N();
                    if (!zI || objN10 == ahVar) {
                        objN10 = new yk(appViewModel, i6);
                        e70Var2.i0(objN10);
                    }
                    tg0.O((ka1) objN10, androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, 36.0f), a9.b(451814436), vn3Var2), false, null, composableSingletons$DrawerScreensKt.getLambda$1917364464$app(), e70Var2, 196608, 28);
                    e70Var2.r(true);
                    if (AiChatScreen$lambda$508(tp2Var4)) {
                        appViewModel2 = appViewModel;
                        ahVar2 = ahVar;
                        i7 = 6;
                        e70Var = e70Var2;
                        vn3Var = vn3Var2;
                        tp2Var = tp2VarF;
                        str = aiProvider;
                        vcVar = vcVar5;
                        z2 = false;
                        i8 = -1674559285;
                        e70Var.Y(-1674559285);
                    } else {
                        e70Var2.Y(-1461283036);
                        ex exVarI = sv3.i(a9.b(857610812), e70Var2, 6);
                        vn3 vn3VarB = wn3.b(16.0f);
                        xp xpVarJ = tg0.J(1.0f, ColorKt.getGlassBorder());
                        xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 8.0f, 1);
                        ahVar2 = ahVar;
                        i7 = 6;
                        vn3Var = vn3Var2;
                        vcVar = vcVar5;
                        i8 = -1674559285;
                        ht0 ht0Var = new ht0(tp2Var6, tp2Var7, tp2Var8, appViewModel, tp2VarF, aiProvider, tp2Var9, tp2Var4);
                        appViewModel2 = appViewModel;
                        tp2Var = tp2VarF;
                        v50 v50VarP = rp1.P(958080388, ht0Var, e70Var2);
                        e70Var = e70Var2;
                        str = aiProvider;
                        qh4.a(xm2VarL, vn3VarB, exVarI, null, xpVarJ, v50VarP, e70Var, 221190, 8);
                        z2 = false;
                    }
                    e70Var.r(z2);
                    tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 8.0f));
                    if (z34.d0(AiChatScreen$lambda$501(tp2Var).getGeminiApiKey())) {
                        z3 = true;
                        e70Var.Y(i8);
                        e70Var.r(z2);
                    } else {
                        e70Var.Y(-1450824101);
                        qh4.a(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 4.0f, 1), wn3.b(12.0f), sv3.i(a9.b(654286620), e70Var, i7), null, tg0.J(1.0f, a9.b(1728028444)), composableSingletons$DrawerScreensKt.m89getLambda$884791813$app(), e70Var, 221190, 8);
                        e70Var.r(z2);
                        z3 = true;
                    }
                    if (1.0f > 0.0d) {
                        defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                        return;
                    }
                    xm2 xm2VarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, z3), 1.0f), 0.0f, 8.0f, 0.0f, 12.0f, 5);
                    ch chVar = new ch(12.0f, z3, vc.r);
                    String str2 = str;
                    boolean zG4 = e70Var.g(tp2VarF2) | e70Var.i(appViewModel2) | e70Var.g(str2) | e70Var.g(tp2VarF3);
                    Object objN12 = e70Var.N();
                    if (zG4 || objN12 == ahVar2) {
                        bs0 bs0Var = new bs0(tp2VarF2, appViewModel, str2, tp2Var5, tp2VarF3);
                        e70Var.i0(bs0Var);
                        objN12 = bs0Var;
                    }
                    boolean z4 = z3;
                    e70 e70Var3 = e70Var;
                    d02.e(xm2VarN, null, null, chVar, null, null, false, (ma1) objN12, e70Var3, 24576, 238);
                    xm2 xm2VarK3 = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), a9.b(521802546), wn3.b(24.0f)), 1.0f, ColorKt.getGlassBorder(), wn3.b(24.0f)), 6.0f, 4.0f);
                    ao3 ao3VarA2 = zn3.a(ygVar, uoVar, e70Var3, 48);
                    int i12 = e70Var3.P;
                    h43 h43VarN3 = e70Var3.n();
                    xm2 xm2VarA3 = dk2.A(e70Var3, xm2VarK3);
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(e70Var3, vcVar2, ao3VarA2);
                    rd2.L(e70Var3, vcVar3, h43VarN3);
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i12))) {
                        be.p(i12, e70Var3, i12, vcVar4);
                    }
                    rd2.L(e70Var3, vcVar, xm2VarA3);
                    boolean zI2 = e70Var3.i(appViewModel);
                    Object objN13 = e70Var3.N();
                    if (zI2 || objN13 == ahVar2) {
                        tp2Var2 = tp2Var3;
                        objN13 = new ss0(z4 ? 1 : 0, tp2Var2, appViewModel);
                        e70Var3.i0(objN13);
                    } else {
                        tp2Var2 = tp2Var3;
                    }
                    tg0.O((ka1) objN13, androidx.compose.foundation.a.a(androidx.compose.foundation.layout.d.k(um2Var, 40.0f), new a92(x20.c0(new c30(ColorKt.getBrightViolet()), new c30(ColorKt.getRoyalPurple())), null, ka2.a(0.0f, 0.0f), ka2.a(Float.POSITIVE_INFINITY, 0.0f)), vn3Var, 4), false, null, composableSingletons$DrawerScreensKt.m86getLambda$449994705$app(), e70Var3, 196608, 28);
                    tb2.b(e70Var3, androidx.compose.foundation.layout.d.n(um2Var, 8.0f));
                    String strAiChatScreen$lambda$505 = AiChatScreen$lambda$505(tp2Var2);
                    ac4 ac4Var = new ac4(c30.d, vk4.r(13), null, 0L, null, 0, 0L, null, 16777212);
                    long j = c30.i;
                    long j2 = c30.j;
                    j30 j30Var = (j30) e70Var3.l(k30.a);
                    m94 m94Var = j30Var.R;
                    e70Var3.Y(27085453);
                    if (m94Var == null) {
                        m94Var = new m94(k30.c(j30Var, 18), k30.c(j30Var, 18), c30.c(0.38f, k30.c(j30Var, 18)), k30.c(j30Var, 18), k30.c(j30Var, 39), k30.c(j30Var, 39), k30.c(j30Var, 39), k30.c(j30Var, 39), k30.c(j30Var, 26), k30.c(j30Var, 2), (vb4) e70Var3.l(wb4.a), k30.c(j30Var, 26), k30.c(j30Var, 19), c30.c(0.38f, k30.c(j30Var, 18)), k30.c(j30Var, 2), k30.c(j30Var, 19), k30.c(j30Var, 19), c30.c(0.38f, k30.c(j30Var, 18)), k30.c(j30Var, 19), k30.c(j30Var, 19), k30.c(j30Var, 19), c30.c(0.38f, k30.c(j30Var, 18)), k30.c(j30Var, 2), k30.c(j30Var, 26), k30.c(j30Var, 19), c30.c(0.38f, k30.c(j30Var, 18)), k30.c(j30Var, 2), k30.c(j30Var, 19), k30.c(j30Var, 19), c30.c(0.38f, k30.c(j30Var, 18)), k30.c(j30Var, 19), k30.c(j30Var, 19), k30.c(j30Var, 19), c30.c(0.38f, k30.c(j30Var, 18)), k30.c(j30Var, 2), k30.c(j30Var, 19), k30.c(j30Var, 19), c30.c(0.38f, k30.c(j30Var, 19)), k30.c(j30Var, 19), k30.c(j30Var, 19), k30.c(j30Var, 19), c30.c(0.38f, k30.c(j30Var, 19)), k30.c(j30Var, 19));
                        j30Var.R = m94Var;
                    }
                    e70Var3.r(false);
                    m94 m94VarA = m94Var.a(j2, j2, j2, j2, j, j, j, j2, j2, j2, j, j, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2, j2);
                    xm2 xm2VarB2 = co3Var.b(1.0f, z4);
                    Object objN14 = e70Var3.N();
                    if (objN14 == ahVar2) {
                        objN14 = new ek(17, tp2Var2);
                        e70Var3.i0(objN14);
                    }
                    ka2.b(strAiChatScreen$lambda$505, (ma1) objN14, xm2VarB2, false, ac4Var, composableSingletons$DrawerScreensKt.m74getLambda$1178781235$app(), null, null, null, 3, 0, null, m94VarA, e70Var3, 12779568);
                    e70Var2 = e70Var3;
                    e70Var2.r(z4);
                    e70Var2.r(z4);
                    ka1Var6 = ka1Var7;
                } else {
                    i4 = i3;
                }
                be.p(i11, e70Var2, i11, vcVar4);
                vc vcVar52 = r60.c;
                rd2.L(e70Var2, vcVar52, xm2VarA);
                uo uoVar2 = x74.u;
                um2 um2Var2 = um2.a;
                ka1Var4 = ka1Var3;
                xm2 xm2VarK4 = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), a9.b(452984831), wn3.b(12.0f)), 1.0f, ColorKt.getGlassBorder(), wn3.b(12.0f)), 12.0f, 8.0f);
                yg ygVar2 = d02.a;
                ao3 ao3VarA3 = zn3.a(ygVar2, uoVar2, e70Var2, 48);
                i5 = e70Var2.P;
                h43 h43VarN22 = e70Var2.n();
                xm2 xm2VarA22 = dk2.A(e70Var2, xm2VarK4);
                e70Var2.c0();
                if (e70Var2.O) {
                }
                rd2.L(e70Var2, vcVar2, ao3VarA3);
                rd2.L(e70Var2, vcVar3, h43VarN22);
                if (e70Var2.O) {
                    be.p(i5, e70Var2, i5, vcVar4);
                    rd2.L(e70Var2, vcVar52, xm2VarA22);
                    if ((i4 & 112) != 32) {
                    }
                    objN8 = e70Var2.N();
                    if (z) {
                        ka1Var5 = ka1Var4;
                        objN8 = new hg(5, ka1Var5);
                        e70Var2.i0(objN8);
                        xm2 xm2VarK22 = androidx.compose.foundation.layout.d.k(um2Var2, 36.0f);
                        long jB2 = a9.b(452984831);
                        vn3 vn3Var22 = wn3.a;
                        xm2 xm2VarB3 = androidx.compose.foundation.a.b(xm2VarK22, jB2, vn3Var22);
                        ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt2 = ComposableSingletons$DrawerScreensKt.INSTANCE;
                        ka1 ka1Var72 = ka1Var5;
                        tg0.O((ka1) objN8, xm2VarB3, false, null, composableSingletons$DrawerScreensKt2.getLambda$1611046072$app(), e70Var2, 196608, 28);
                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var2, 12.0f));
                        long jC2 = a9.c(4294956800L);
                        j71 j71Var2 = j71.f;
                        long jR2 = vk4.r(16);
                        co3 co3Var2 = co3.a;
                        hb4.b("شروحات السوري", co3Var2.b(1.0f, true), jC2, jR2, j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131024);
                        objN9 = e70Var2.N();
                        if (objN9 == ahVar) {
                        }
                        i6 = 4;
                        tg0.O((ka1) objN9, iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var2, 36.0f), !z34.d0(AiChatScreen$lambda$501(tp2VarF).getGeminiApiKey()) ? a9.b(872396547) : a9.b(446516957), vn3Var22), 1.0f, !z34.d0(AiChatScreen$lambda$501(tp2VarF).getGeminiApiKey()) ? a9.c(4294948611L) : c30.i, vn3Var22), false, null, rp1.P(-1337310993, new lx(tp2VarF, i6), e70Var2), e70Var2, 196614, 28);
                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var2, 8.0f));
                        zI = e70Var2.i(appViewModel);
                        objN10 = e70Var2.N();
                        if (!zI) {
                            objN10 = new yk(appViewModel, i6);
                            e70Var2.i0(objN10);
                            tg0.O((ka1) objN10, androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var2, 36.0f), a9.b(451814436), vn3Var22), false, null, composableSingletons$DrawerScreensKt2.getLambda$1917364464$app(), e70Var2, 196608, 28);
                            e70Var2.r(true);
                            if (AiChatScreen$lambda$508(tp2Var4)) {
                            }
                            e70Var.r(z2);
                            tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var2, 8.0f));
                            if (z34.d0(AiChatScreen$lambda$501(tp2Var).getGeminiApiKey())) {
                            }
                            if (1.0f > 0.0d) {
                            }
                        }
                    }
                }
            } else {
                e70Var2.S();
                ka1Var6 = ka1Var2;
            }
            jg3VarV = e70Var2.v();
            if (jg3VarV == null) {
                jg3VarV.d = new it0(appViewModel, ka1Var6, i, i2, 0);
                return;
            }
            return;
        }
        i3 |= 48;
        ka1Var2 = ka1Var;
        if ((i3 & 19) == 18) {
            int i102 = 26;
            ahVar = v60.a;
            if (i9 == 0) {
            }
            tp2VarF = vk4.f(appViewModel.getUserProfile(), e70Var2);
            tp2 tp2VarF22 = vk4.f(appViewModel.getRouterChatMessages(), e70Var2);
            tp2 tp2VarF32 = vk4.f(appViewModel.getIsRouterAiThinking(), e70Var2);
            objN = e70Var2.N();
            if (objN == ahVar) {
            }
            tp2 tp2Var32 = (tp2) objN;
            objN2 = e70Var2.N();
            if (objN2 == ahVar) {
            }
            tp2 tp2Var42 = (tp2) objN2;
            objN3 = e70Var2.N();
            if (objN3 == ahVar) {
            }
            tp2 tp2Var52 = (tp2) objN3;
            zG = e70Var2.g(AiChatScreen$lambda$501(tp2VarF).getGeminiApiKey());
            objN4 = e70Var2.N();
            if (!zG) {
                objN4 = q92.u(AiChatScreen$lambda$501(tp2VarF).getGeminiApiKey(), gd3Var);
                e70Var2.i0(objN4);
                tp2 tp2Var62 = (tp2) objN4;
                zG2 = e70Var2.g(AiChatScreen$lambda$501(tp2VarF).getAiBaseUrl());
                objN5 = e70Var2.N();
                if (!zG2) {
                    objN5 = q92.u(AiChatScreen$lambda$501(tp2VarF).getAiBaseUrl(), gd3Var);
                    e70Var2.i0(objN5);
                    tp2 tp2Var72 = (tp2) objN5;
                    zG3 = e70Var2.g(AiChatScreen$lambda$501(tp2VarF).getAiModelId());
                    objN6 = e70Var2.N();
                    if (!zG3) {
                        objN6 = q92.u(AiChatScreen$lambda$501(tp2VarF).getAiModelId(), gd3Var);
                        e70Var2.i0(objN6);
                        tp2 tp2Var82 = (tp2) objN6;
                        objN7 = e70Var2.N();
                        if (objN7 == ahVar) {
                        }
                        tp2 tp2Var92 = (tp2) objN7;
                        String aiProvider2 = AiChatScreen$lambda$501(tp2VarF).getAiProvider();
                        xm2 xm2VarM2 = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.c, ColorKt.getDeepNavyPurple(), fg4.g), 16.0f, 16.0f, 16.0f, 16.0f);
                        w30 w30VarA2 = u30.a(d02.c, x74.w, e70Var2, 0);
                        int i112 = e70Var2.P;
                        h43 h43VarN4 = e70Var2.n();
                        xm2 xm2VarA4 = dk2.A(e70Var2, xm2VarM2);
                        s60.h.getClass();
                        s70 s70Var2 = r60.b;
                        e70Var2.c0();
                        if (e70Var2.O) {
                        }
                        vc vcVar22 = r60.e;
                        rd2.L(e70Var2, vcVar22, w30VarA2);
                        vc vcVar32 = r60.d;
                        rd2.L(e70Var2, vcVar32, h43VarN4);
                        vc vcVar42 = r60.f;
                        if (e70Var2.O) {
                        }
                        be.p(i112, e70Var2, i112, vcVar42);
                        vc vcVar522 = r60.c;
                        rd2.L(e70Var2, vcVar522, xm2VarA4);
                        uo uoVar22 = x74.u;
                        um2 um2Var22 = um2.a;
                        ka1Var4 = ka1Var3;
                        xm2 xm2VarK42 = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.d(um2Var22, 1.0f), a9.b(452984831), wn3.b(12.0f)), 1.0f, ColorKt.getGlassBorder(), wn3.b(12.0f)), 12.0f, 8.0f);
                        yg ygVar22 = d02.a;
                        ao3 ao3VarA32 = zn3.a(ygVar22, uoVar22, e70Var2, 48);
                        i5 = e70Var2.P;
                        h43 h43VarN222 = e70Var2.n();
                        xm2 xm2VarA222 = dk2.A(e70Var2, xm2VarK42);
                        e70Var2.c0();
                        if (e70Var2.O) {
                        }
                        rd2.L(e70Var2, vcVar22, ao3VarA32);
                        rd2.L(e70Var2, vcVar32, h43VarN222);
                        if (e70Var2.O) {
                        }
                    }
                }
            }
        }
        jg3VarV = e70Var2.v();
        if (jg3VarV == null) {
        }
    }

    private static final UserProfile AiChatScreen$lambda$501(k24 k24Var) {
        return (UserProfile) k24Var.getValue();
    }

    private static final List<ChatMessage> AiChatScreen$lambda$502(k24 k24Var) {
        return (List) k24Var.getValue();
    }

    private static final boolean AiChatScreen$lambda$503(k24 k24Var) {
        return ((Boolean) k24Var.getValue()).booleanValue();
    }

    private static final String AiChatScreen$lambda$505(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final boolean AiChatScreen$lambda$508(tp2 tp2Var) {
        return ((Boolean) tp2Var.getValue()).booleanValue();
    }

    private static final void AiChatScreen$lambda$509(tp2 tp2Var, boolean z) {
        tp2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AiChatScreen$lambda$511(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String AiChatScreen$lambda$514(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String AiChatScreen$lambda$517(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String AiChatScreen$lambda$520(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final boolean AiChatScreen$lambda$523(tp2 tp2Var) {
        return ((Boolean) tp2Var.getValue()).booleanValue();
    }

    private static final void AiChatScreen$lambda$524(tp2 tp2Var, boolean z) {
        tp2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$532$lambda$526$lambda$525(ka1 ka1Var) {
        ka1Var.invoke();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$532$lambda$528$lambda$527(tp2 tp2Var) {
        AiChatScreen$lambda$509(tp2Var, !AiChatScreen$lambda$508(tp2Var));
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 AiChatScreen$lambda$583$lambda$532$lambda$529(k24 k24Var, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                nj1.a(ad2.k(), "إعدادات الربط", androidx.compose.foundation.layout.d.k(um2.a, 18.0f), z34.d0(AiChatScreen$lambda$501(k24Var).getGeminiApiKey()) ? a9.c(4294948611L) : ColorKt.getElectricBlue(), x60Var, 432, 0);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$532$lambda$531$lambda$530(AppViewModel appViewModel) {
        appViewModel.clearRouterAiChat();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:117:0x034c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 AiChatScreen$lambda$583$lambda$556(tp2 tp2Var, tp2 tp2Var2, tp2 tp2Var3, AppViewModel appViewModel, k24 k24Var, String str, tp2 tp2Var4, tp2 tp2Var5, x30 x30Var, x60 x60Var, int i) {
        vc vcVar;
        int i2;
        Iterator it;
        boolean zHasNext;
        String str2;
        boolean zL;
        uo uoVar = x74.t;
        vc vcVar2 = vc.r;
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(um2Var, 14.0f);
                w30 w30VarA = u30.a(d02.c, x74.w, x60Var, 0);
                e70 e70Var2 = (e70) x60Var;
                int i3 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(e70Var2, xm2VarJ);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                vc vcVar3 = r60.e;
                rd2.L(e70Var2, vcVar3, w30VarA);
                vc vcVar4 = r60.d;
                rd2.L(e70Var2, vcVar4, h43VarN);
                vc vcVar5 = r60.f;
                if (e70Var2.O) {
                    vcVar = vcVar4;
                } else {
                    vcVar = vcVar4;
                    if (!rp1.l(e70Var2.N(), Integer.valueOf(i3))) {
                    }
                    vc vcVar6 = r60.c;
                    rd2.L(e70Var2, vcVar6, xm2VarA);
                    long j = c30.d;
                    j71 j71Var = j71.f;
                    hb4.b("⚙️ إعدادات الربط الخارجي للـ API", null, j, vk4.r(13), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    vc vcVar7 = vcVar;
                    hb4.b("يمكنك الحصول على مفاتيح API من https://agentrouter.org أو OpenRouter وتعبئتها هنا لتفعيل الاتصال الحي.", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 2.0f, 0.0f, 12.0f, 5), ColorKt.getTextGray(), vk4.r(10), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3510, 0, 131056);
                    hb4.b("اختر نموذج الذكاء الاصطناعي النشط:", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 4.0f, 0.0f, 6.0f, 5), j, vk4.r(12), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200118, 0, 131024);
                    xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 4.0f, 1);
                    ao3 ao3VarA = zn3.a(new ch(6.0f, true, vcVar2), uoVar, e70Var2, 6);
                    i2 = e70Var2.P;
                    h43 h43VarN2 = e70Var2.n();
                    xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarL);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar3, ao3VarA);
                    rd2.L(e70Var2, vcVar7, h43VarN2);
                    if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i2))) {
                        be.p(i2, e70Var2, i2, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar6, xm2VarA2);
                    List listC0 = x20.c0(new e13("claude", new e13("كلاود 🟠", new c30(a9.c(4294942492L)))), new e13("chatgpt", new e13("ChatGPT 🟢", new c30(a9.c(4281255094L)))), new e13("deepseek", new e13("ديب سيك 🔵", new c30(a9.c(4278236376L)))), new e13("gemini", new e13("جيميني 🟣", new c30(a9.c(4288499421L)))), new e13("timi", new e13("تيمي 🟡", new c30(a9.c(4294955366L)))));
                    e70Var2.Y(-894006213);
                    it = listC0.iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        ah ahVar = v60.a;
                        if (zHasNext) {
                            e70Var2.r(false);
                            e70Var2.r(true);
                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 10.0f));
                            String strAiChatScreen$lambda$514 = AiChatScreen$lambda$514(tp2Var);
                            long j2 = c30.d;
                            ac4 ac4Var = new ac4(j2, vk4.r(12), null, 0L, null, 0, 0L, null, 16777212);
                            xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                            m94 m94VarP = qq1.p(j2, 0L, 0L, 0L, 0L, ColorKt.getElectricBlue(), ColorKt.getGlassBorder(), e70Var2, 2147477502);
                            boolean zG = e70Var2.g(tp2Var);
                            Object objN = e70Var2.N();
                            if (zG || objN == ahVar) {
                                objN = new ek(19, tp2Var);
                                e70Var2.i0(objN);
                            }
                            ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt = ComposableSingletons$DrawerScreensKt.INSTANCE;
                            az2.a(strAiChatScreen$lambda$514, (ma1) objN, xm2VarD, false, ac4Var, composableSingletons$DrawerScreensKt.m81getLambda$1753724908$app(), null, null, rp1.P(564044145, new gk(10, tp2Var4), e70Var2), null, null, null, null, true, 0, 0, null, m94VarP, e70Var2, 807076224, 12582912, 4062616);
                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 10.0f));
                            String strAiChatScreen$lambda$517 = AiChatScreen$lambda$517(tp2Var2);
                            ac4 ac4Var2 = new ac4(j2, vk4.r(12), null, 0L, null, 0, 0L, null, 16777212);
                            xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                            m94 m94VarP2 = qq1.p(j2, 0L, 0L, 0L, 0L, ColorKt.getElectricBlue(), ColorKt.getGlassBorder(), e70Var2, 2147477502);
                            boolean zG2 = e70Var2.g(tp2Var2);
                            Object objN2 = e70Var2.N();
                            if (zG2 || objN2 == ahVar) {
                                objN2 = new ek(20, tp2Var2);
                                e70Var2.i0(objN2);
                            }
                            az2.a(strAiChatScreen$lambda$517, (ma1) objN2, xm2VarD2, false, ac4Var2, composableSingletons$DrawerScreensKt.getLambda$117147467$app(), null, null, null, null, null, null, null, true, 0, 0, null, m94VarP2, e70Var2, 1769856, 12582912, 4063128);
                            xm2 xm2VarL2 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 6.0f, 1);
                            ao3 ao3VarA2 = zn3.a(new ch(6.0f, true, vcVar2), uoVar, e70Var2, 6);
                            int i4 = e70Var2.P;
                            h43 h43VarN3 = e70Var2.n();
                            xm2 xm2VarA3 = dk2.A(e70Var2, xm2VarL2);
                            s60.h.getClass();
                            s70 s70Var2 = r60.b;
                            e70Var2.c0();
                            if (e70Var2.O) {
                                e70Var2.m(s70Var2);
                            } else {
                                e70Var2.l0();
                            }
                            rd2.L(e70Var2, r60.e, ao3VarA2);
                            rd2.L(e70Var2, r60.d, h43VarN3);
                            vc vcVar8 = r60.f;
                            if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i4))) {
                                be.p(i4, e70Var2, i4, vcVar8);
                            }
                            rd2.L(e70Var2, r60.c, xm2VarA3);
                            e70Var2.Y(423716186);
                            for (e13 e13Var : x20.c0(new e13("AgentRouter", "https://api.agentrouter.org/v1/"), new e13("OpenRouter", "https://openrouter.ai/api/v1/"))) {
                                String str3 = (String) e13Var.a;
                                String str4 = (String) e13Var.b;
                                xm2 xm2VarH = iy.h(androidx.compose.foundation.a.b(um2Var, a9.b(530403037), wn3.b(6.0f)), 0.5f, ColorKt.getGlassBorder(), wn3.b(6.0f));
                                boolean zG3 = e70Var2.g(tp2Var2) | e70Var2.g(str4);
                                Object objN3 = e70Var2.N();
                                if (zG3 || objN3 == ahVar) {
                                    objN3 = new fs0(str4, tp2Var2, 5);
                                    e70Var2.i0(objN3);
                                }
                                xm2 xm2VarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarH, false, null, (ka1) objN3, 7), 8.0f, 4.0f);
                                hk2 hk2VarD = cq.d(x74.d, false);
                                int i5 = e70Var2.P;
                                h43 h43VarN4 = e70Var2.n();
                                xm2 xm2VarA4 = dk2.A(e70Var2, xm2VarK);
                                s60.h.getClass();
                                s70 s70Var3 = r60.b;
                                e70Var2.c0();
                                if (e70Var2.O) {
                                    e70Var2.m(s70Var3);
                                } else {
                                    e70Var2.l0();
                                }
                                rd2.L(e70Var2, r60.e, hk2VarD);
                                rd2.L(e70Var2, r60.d, h43VarN4);
                                vc vcVar9 = r60.f;
                                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i5))) {
                                    be.p(i5, e70Var2, i5, vcVar9);
                                }
                                rd2.L(e70Var2, r60.c, xm2VarA4);
                                hb4.b(str3, null, ColorKt.getElectricBlue(), vk4.r(9), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200064, 0, 131026);
                                e70Var2.r(true);
                            }
                            e70Var2.r(false);
                            e70Var2.r(true);
                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 8.0f));
                            String strAiChatScreen$lambda$520 = AiChatScreen$lambda$520(tp2Var3);
                            long j3 = c30.d;
                            ac4 ac4Var3 = new ac4(j3, vk4.r(12), null, 0L, null, 0, 0L, null, 16777212);
                            xm2 xm2VarD3 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                            m94 m94VarP3 = qq1.p(j3, 0L, 0L, 0L, 0L, ColorKt.getElectricBlue(), ColorKt.getGlassBorder(), e70Var2, 2147477502);
                            boolean zG4 = e70Var2.g(tp2Var3);
                            Object objN4 = e70Var2.N();
                            if (zG4 || objN4 == ahVar) {
                                objN4 = new ek(10, tp2Var3);
                                e70Var2.i0(objN4);
                            }
                            ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt2 = ComposableSingletons$DrawerScreensKt.INSTANCE;
                            az2.a(strAiChatScreen$lambda$520, (ma1) objN4, xm2VarD3, false, ac4Var3, composableSingletons$DrawerScreensKt2.m90getLambda$947819764$app(), composableSingletons$DrawerScreensKt2.getLambda$1344836203$app(), null, null, null, null, null, null, true, 0, 0, null, m94VarP3, e70Var2, 14352768, 12582912, 4063000);
                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                            c03 c03Var = rs.a;
                            qs qsVarA = rs.a(ColorKt.getBrightViolet(), 0L, 0L, e70Var2, 14);
                            vn3 vn3VarB = wn3.b(10.0f);
                            HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(x74.y);
                            boolean zI = e70Var2.i(appViewModel) | e70Var2.g(k24Var) | e70Var2.g(tp2Var) | e70Var2.g(str) | e70Var2.g(tp2Var2) | e70Var2.g(tp2Var3);
                            Object objN5 = e70Var2.N();
                            if (zI || objN5 == ahVar) {
                                js0 js0Var = new js0(appViewModel, str, k24Var, tp2Var, tp2Var2, tp2Var3, tp2Var5);
                                e70Var2.i0(js0Var);
                                objN5 = js0Var;
                            }
                            x20.a((ka1) objN5, horizontalAlignElement, false, vn3VarB, qsVarA, null, null, null, composableSingletons$DrawerScreensKt2.getLambda$1756899306$app(), e70Var2, 805306368, 484);
                            e70Var2.r(true);
                        } else {
                            e13 e13Var2 = (e13) it.next();
                            String str5 = (String) e13Var2.a;
                            e13 e13Var3 = (e13) e13Var2.b;
                            str2 = (String) e13Var3.a;
                            long glassBorder = ((c30) e13Var3.b).a;
                            zL = rp1.l(str, str5);
                            vo voVar = x74.o;
                            if (1.0f <= 0.0d) {
                                defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                                return null;
                            }
                            Iterator it2 = it;
                            xm2 xm2VarB = androidx.compose.foundation.a.b(qp1.w(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), wn3.b(8.0f)), zL ? c30.c(0.25f, glassBorder) : a9.b(521802546), fg4.g);
                            if (!zL) {
                                glassBorder = ColorKt.getGlassBorder();
                            }
                            xm2 xm2VarH2 = iy.h(xm2VarB, 1.0f, glassBorder, wn3.b(8.0f));
                            boolean zI2 = e70Var2.i(appViewModel) | e70Var2.g(k24Var) | e70Var2.g(str5);
                            Object objN6 = e70Var2.N();
                            if (zI2 || objN6 == ahVar) {
                                objN6 = new ok(appViewModel, str5, k24Var, 4);
                                e70Var2.i0(objN6);
                            }
                            xm2 xm2VarL3 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.a.f(xm2VarH2, false, null, (ka1) objN6, 7), 0.0f, 8.0f, 1);
                            hk2 hk2VarD2 = cq.d(voVar, false);
                            int i6 = e70Var2.P;
                            h43 h43VarN5 = e70Var2.n();
                            xm2 xm2VarA5 = dk2.A(e70Var2, xm2VarL3);
                            s60.h.getClass();
                            s70 s70Var4 = r60.b;
                            e70Var2.c0();
                            if (e70Var2.O) {
                                e70Var2.m(s70Var4);
                            } else {
                                e70Var2.l0();
                            }
                            rd2.L(e70Var2, r60.e, hk2VarD2);
                            rd2.L(e70Var2, r60.d, h43VarN5);
                            vc vcVar10 = r60.f;
                            if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i6))) {
                                be.p(i6, e70Var2, i6, vcVar10);
                            }
                            rd2.L(e70Var2, r60.c, xm2VarA5);
                            hb4.b((String) z34.u0(str2, new String[]{ServerSentEventKt.SPACE}, 0, 6).get(0), null, zL ? c30.d : ColorKt.getTextGray(), vk4.r(11), zL ? j71.f : j71.d, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3072, 0, 131026);
                            e70Var2.r(true);
                            it = it2;
                        }
                    }
                }
                be.p(i3, e70Var2, i3, vcVar5);
                vc vcVar62 = r60.c;
                rd2.L(e70Var2, vcVar62, xm2VarA);
                long j4 = c30.d;
                j71 j71Var2 = j71.f;
                hb4.b("⚙️ إعدادات الربط الخارجي للـ API", null, j4, vk4.r(13), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                vc vcVar72 = vcVar;
                hb4.b("يمكنك الحصول على مفاتيح API من https://agentrouter.org أو OpenRouter وتعبئتها هنا لتفعيل الاتصال الحي.", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 2.0f, 0.0f, 12.0f, 5), ColorKt.getTextGray(), vk4.r(10), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3510, 0, 131056);
                hb4.b("اختر نموذج الذكاء الاصطناعي النشط:", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 4.0f, 0.0f, 6.0f, 5), j4, vk4.r(12), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200118, 0, 131024);
                xm2 xm2VarL4 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 4.0f, 1);
                ao3 ao3VarA3 = zn3.a(new ch(6.0f, true, vcVar2), uoVar, e70Var2, 6);
                i2 = e70Var2.P;
                h43 h43VarN22 = e70Var2.n();
                xm2 xm2VarA22 = dk2.A(e70Var2, xm2VarL4);
                e70Var2.c0();
                if (e70Var2.O) {
                }
                rd2.L(e70Var2, vcVar3, ao3VarA3);
                rd2.L(e70Var2, vcVar72, h43VarN22);
                if (!e70Var2.O) {
                    be.p(i2, e70Var2, i2, vcVar5);
                    rd2.L(e70Var2, vcVar62, xm2VarA22);
                    List listC02 = x20.c0(new e13("claude", new e13("كلاود 🟠", new c30(a9.c(4294942492L)))), new e13("chatgpt", new e13("ChatGPT 🟢", new c30(a9.c(4281255094L)))), new e13("deepseek", new e13("ديب سيك 🔵", new c30(a9.c(4278236376L)))), new e13("gemini", new e13("جيميني 🟣", new c30(a9.c(4288499421L)))), new e13("timi", new e13("تيمي 🟡", new c30(a9.c(4294955366L)))));
                    e70Var2.Y(-894006213);
                    it = listC02.iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        ah ahVar2 = v60.a;
                        if (zHasNext) {
                        }
                        hb4.b((String) z34.u0(str2, new String[]{ServerSentEventKt.SPACE}, 0, 6).get(0), null, zL ? c30.d : ColorKt.getTextGray(), vk4.r(11), zL ? j71.f : j71.d, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3072, 0, 131026);
                        e70Var2.r(true);
                        it = it2;
                    }
                }
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$556$lambda$555$lambda$537$lambda$536$lambda$534$lambda$533(AppViewModel appViewModel, String str, k24 k24Var) {
        appViewModel.updateProfile(AiChatScreen$lambda$501(k24Var).getName(), AiChatScreen$lambda$501(k24Var).getPhone(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 4) != 0 ? "" : AiChatScreen$lambda$501(k24Var).getEmail(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 8) != 0 ? "" : "", (UserVerificationMethods.USER_VERIFY_HANDPRINT & 16) != 0 ? "" : AiChatScreen$lambda$501(k24Var).getAvatar(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 32) != 0 ? true : AiChatScreen$lambda$501(k24Var).getReceiveNotifications(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 64) != 0 ? true : AiChatScreen$lambda$501(k24Var).getReceiveNewProducts(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 128) != 0 ? "العربية" : AiChatScreen$lambda$501(k24Var).getAppLanguage(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? "USD" : null, (UserVerificationMethods.USER_VERIFY_HANDPRINT & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? "" : AiChatScreen$lambda$501(k24Var).getGeminiApiKey(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? "gemini" : str, (UserVerificationMethods.USER_VERIFY_HANDPRINT & 2048) != 0 ? "https://api.agentrouter.org/v1/" : AiChatScreen$lambda$501(k24Var).getAiBaseUrl(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 4096) != 0 ? "" : AiChatScreen$lambda$501(k24Var).getAiModelId());
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$556$lambda$555$lambda$539$lambda$538(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 AiChatScreen$lambda$583$lambda$556$lambda$555$lambda$543(tp2 tp2Var, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                e70 e70Var2 = (e70) x60Var;
                Object objN = e70Var2.N();
                if (objN == v60.a) {
                    objN = new ak(25, tp2Var);
                    e70Var2.i0(objN);
                }
                tg0.O((ka1) objN, null, false, null, rp1.P(200416756, new gk(9, tp2Var), e70Var2), e70Var2, 196614, 30);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$556$lambda$555$lambda$543$lambda$541$lambda$540(tp2 tp2Var) {
        AiChatScreen$lambda$524(tp2Var, !AiChatScreen$lambda$523(tp2Var));
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 AiChatScreen$lambda$583$lambda$556$lambda$555$lambda$543$lambda$542(tp2 tp2Var, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                nj1.a(AiChatScreen$lambda$523(tp2Var) ? bd2.r() : rd2.v(), null, androidx.compose.foundation.layout.d.k(um2.a, 16.0f), ColorKt.getTextGray(), x60Var, 3504, 0);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$556$lambda$555$lambda$545$lambda$544(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$556$lambda$555$lambda$550$lambda$549$lambda$547$lambda$546(String str, tp2 tp2Var) {
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$556$lambda$555$lambda$552$lambda$551(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$556$lambda$555$lambda$554$lambda$553(AppViewModel appViewModel, String str, k24 k24Var, tp2 tp2Var, tp2 tp2Var2, tp2 tp2Var3, tp2 tp2Var4) {
        appViewModel.updateProfile(AiChatScreen$lambda$501(k24Var).getName(), AiChatScreen$lambda$501(k24Var).getPhone(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 4) != 0 ? "" : AiChatScreen$lambda$501(k24Var).getEmail(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 8) != 0 ? "" : "", (UserVerificationMethods.USER_VERIFY_HANDPRINT & 16) != 0 ? "" : AiChatScreen$lambda$501(k24Var).getAvatar(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 32) != 0 ? true : AiChatScreen$lambda$501(k24Var).getReceiveNotifications(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 64) != 0 ? true : AiChatScreen$lambda$501(k24Var).getReceiveNewProducts(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 128) != 0 ? "العربية" : AiChatScreen$lambda$501(k24Var).getAppLanguage(), (UserVerificationMethods.USER_VERIFY_HANDPRINT & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? "USD" : null, (UserVerificationMethods.USER_VERIFY_HANDPRINT & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? "" : AiChatScreen$lambda$514(tp2Var), (UserVerificationMethods.USER_VERIFY_HANDPRINT & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? "gemini" : str, (UserVerificationMethods.USER_VERIFY_HANDPRINT & 2048) != 0 ? "https://api.agentrouter.org/v1/" : AiChatScreen$lambda$517(tp2Var2), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 4096) != 0 ? "" : AiChatScreen$lambda$520(tp2Var3));
        AiChatScreen$lambda$509(tp2Var4, false);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$577$lambda$576(k24 k24Var, AppViewModel appViewModel, String str, tp2 tp2Var, k24 k24Var2, a72 a72Var) {
        a72Var.getClass();
        int i = 3;
        int i2 = 1;
        if (AiChatScreen$lambda$502(k24Var).size() <= 1) {
            a72.a(a72Var, null, new v50(true, -2087000538, new gw(appViewModel, i)), 3);
        }
        List<ChatMessage> listAiChatScreen$lambda$502 = AiChatScreen$lambda$502(k24Var);
        DrawerScreensKt$AiChatScreen$lambda$583$lambda$577$lambda$576$$inlined$items$default$1 drawerScreensKt$AiChatScreen$lambda$583$lambda$577$lambda$576$$inlined$items$default$1 = DrawerScreensKt$AiChatScreen$lambda$583$lambda$577$lambda$576$$inlined$items$default$1.INSTANCE;
        ((t62) a72Var).R(listAiChatScreen$lambda$502.size(), null, new DrawerScreensKt$AiChatScreen$lambda$583$lambda$577$lambda$576$$inlined$items$default$3(drawerScreensKt$AiChatScreen$lambda$583$lambda$577$lambda$576$$inlined$items$default$1, listAiChatScreen$lambda$502), new v50(true, -632812321, new DrawerScreensKt$AiChatScreen$lambda$583$lambda$577$lambda$576$$inlined$items$default$4(listAiChatScreen$lambda$502, str, tp2Var)));
        if (AiChatScreen$lambda$503(k24Var2)) {
            a72.a(a72Var, null, new v50(true, 171832349, new us0(str, i2)), 3);
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 AiChatScreen$lambda$583$lambda$577$lambda$576$lambda$562(AppViewModel appViewModel, k42 k42Var, x60 x60Var, int i) {
        k42Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 12.0f, 1);
                w30 w30VarA = u30.a(d02.c, x74.x, x60Var, 48);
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
                rd2.L(x60Var, r60.e, w30VarA);
                rd2.L(x60Var, r60.d, h43VarN);
                vc vcVar = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar);
                }
                rd2.L(x60Var, r60.c, xm2VarA);
                um2 um2Var2 = um2Var;
                hb4.b("💡 مقترحات سريعة لبدء المحادثة:", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), ColorKt.getTextGray(), vk4.r(11), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200118, 0, 131024);
                x60 x60Var2 = x60Var;
                List listC0 = x20.c0("كيف يمكنني الحصول على مفتاح API مجاني؟", "ما هو نظام الترقيات والخصومات للـ VIP؟", "شرح مميزات الموديل المختار حالياً");
                e70Var3.Y(2042491188);
                Iterator it = listC0.iterator();
                while (true) {
                    int i3 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    um2 um2Var3 = um2Var2;
                    xm2 xm2VarH = iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var3, 1.0f), 0.0f, 4.0f, 1), a9.b(251658239), wn3.b(10.0f)), 1.0f, ColorKt.getGlassBorder(), wn3.b(10.0f));
                    boolean zI = e70Var3.i(appViewModel) | e70Var3.g(str);
                    Object objN = e70Var3.N();
                    if (zI || objN == v60.a) {
                        objN = new ct0(appViewModel, str, i3);
                        e70Var3.i0(objN);
                    }
                    xm2 xm2VarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarH, false, null, (ka1) objN, 7), 14.0f, 10.0f);
                    hk2 hk2VarD = cq.d(x74.d, false);
                    int i4 = e70Var3.P;
                    h43 h43VarN2 = e70Var3.n();
                    xm2 xm2VarA2 = dk2.A(x60Var2, xm2VarK);
                    s60.h.getClass();
                    s70 s70Var2 = r60.b;
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var2);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(x60Var2, r60.e, hk2VarD);
                    rd2.L(x60Var2, r60.d, h43VarN2);
                    vc vcVar2 = r60.f;
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                        be.p(i4, e70Var3, i4, vcVar2);
                    }
                    rd2.L(x60Var2, r60.c, xm2VarA2);
                    um2Var2 = um2Var3;
                    hb4.b(str, null, c30.d, vk4.r(12), null, null, 0L, null, new b94(2), 0L, 0, false, 0, 0, null, x60Var, 3456, 0, 130546);
                    e70Var3.r(true);
                    x60Var2 = x60Var;
                }
                e70Var3.r(false);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$577$lambda$576$lambda$562$lambda$561$lambda$560$lambda$558$lambda$557(AppViewModel appViewModel, String str) {
        appViewModel.sendRouterAiMessage(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 AiChatScreen$lambda$583$lambda$577$lambda$576$lambda$575(String str, k42 k42Var, x60 x60Var, int i) {
        k42Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 4.0f, 1);
                ao3 ao3VarA = zn3.a(d02.a, x74.u, x60Var, 48);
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
                cq.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, 8.0f), ColorKt.getBrightViolet(), wn3.a), x60Var, 0);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var, 6.0f));
                hb4.b(s00.l("جاري تواصل الموجه مع نموذج ", AiRouterManager.INSTANCE.getArabicTitleForProvider(str), " المعين..."), null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3456, 0, 131058);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$582$lambda$579$lambda$578(AppViewModel appViewModel, tp2 tp2Var) {
        if (!z34.d0(AiChatScreen$lambda$505(tp2Var))) {
            appViewModel.sendRouterAiMessage(AiChatScreen$lambda$505(tp2Var));
            tp2Var.setValue("");
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$583$lambda$582$lambda$581$lambda$580(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 AiChatScreen$lambda$584(AppViewModel appViewModel, ka1 ka1Var, int i, int i2, x60 x60Var, int i3) {
        AiChatScreen(appViewModel, ka1Var, x60Var, ka2.T(i | 1), i2);
        return ti4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: BlueVerificationBadge-uFdPcIQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m165BlueVerificationBadgeuFdPcIQ(xm2 xm2Var, float f, boolean z, x60 x60Var, final int i, final int i2) {
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        vc vcVar;
        final float f2;
        final boolean z4;
        jg3 jg3VarV;
        e70 e70Var = (e70) x60Var;
        e70Var.a0(1378944185);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (e70Var.g(xm2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= e70Var.d(f) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= e70Var.h(z2) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
            }
            if ((i3 & 147) == 146 || !e70Var.E()) {
                um2 um2Var = um2.a;
                if (i5 != 0) {
                    xm2Var = um2Var;
                }
                float f3 = i6 == 0 ? 18.0f : f;
                z3 = i7 == 0 ? true : z2;
                xm2 xm2VarK = androidx.compose.foundation.layout.d.k(xm2Var, f3);
                hk2 hk2VarD = cq.d(x74.o, false);
                i4 = e70Var.P;
                h43 h43VarN = e70Var.n();
                xm2 xm2VarA = dk2.A(e70Var, xm2VarK);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                rd2.L(e70Var, r60.e, hk2VarD);
                rd2.L(e70Var, r60.d, h43VarN);
                vcVar = r60.f;
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var, i4, vcVar);
                }
                rd2.L(e70Var, r60.c, xm2VarA);
                if (z3) {
                    e70Var.Y(-1025905885);
                } else {
                    e70Var.Y(-1017349296);
                    cq.a(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.d.k(um2Var, 0.95f * f3), new te3(x20.c0(new c30(a9.c(2283641840L)), new c30(c30.i)), 9205357640488583168L, Float.POSITIVE_INFINITY), wn3.a, 4), e70Var, 0);
                }
                e70Var.r(false);
                cq.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, 0.52f * f3), c30.d, wn3.a), e70Var, 0);
                nj1.a(vk4.t(), "حساب موثق بالعلامة الزرقاء", androidx.compose.foundation.layout.d.k(um2Var, f3), a9.c(4280130544L), e70Var, 3120, 0);
                e70Var.r(true);
                f2 = f3;
                z4 = z3;
            } else {
                e70Var.S();
                f2 = f;
                z4 = z2;
            }
            final xm2 xm2Var2 = xm2Var;
            jg3VarV = e70Var.v();
            if (jg3VarV == null) {
                jg3VarV.d = new ab1() { // from class: tt0
                    @Override // defpackage.ab1
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return DrawerScreensKt.BlueVerificationBadge_uFdPcIQ$lambda$4(xm2Var2, f2, z4, i, i2, (x60) obj, iIntValue);
                    }
                };
                return;
            }
            return;
        }
        i3 |= 384;
        z2 = z;
        if ((i3 & 147) == 146) {
            um2 um2Var2 = um2.a;
            if (i5 != 0) {
            }
            if (i6 == 0) {
            }
            if (i7 == 0) {
            }
            xm2 xm2VarK2 = androidx.compose.foundation.layout.d.k(xm2Var, f3);
            hk2 hk2VarD2 = cq.d(x74.o, false);
            i4 = e70Var.P;
            h43 h43VarN2 = e70Var.n();
            xm2 xm2VarA2 = dk2.A(e70Var, xm2VarK2);
            s60.h.getClass();
            s70 s70Var2 = r60.b;
            e70Var.c0();
            if (e70Var.O) {
            }
            rd2.L(e70Var, r60.e, hk2VarD2);
            rd2.L(e70Var, r60.d, h43VarN2);
            vcVar = r60.f;
            if (!e70Var.O) {
                be.p(i4, e70Var, i4, vcVar);
                rd2.L(e70Var, r60.c, xm2VarA2);
                if (z3) {
                }
                e70Var.r(false);
                cq.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var2, 0.52f * f3), c30.d, wn3.a), e70Var, 0);
                nj1.a(vk4.t(), "حساب موثق بالعلامة الزرقاء", androidx.compose.foundation.layout.d.k(um2Var2, f3), a9.c(4280130544L), e70Var, 3120, 0);
                e70Var.r(true);
                f2 = f3;
                z4 = z3;
            }
        }
        final xm2 xm2Var22 = xm2Var;
        jg3VarV = e70Var.v();
        if (jg3VarV == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 BlueVerificationBadge_uFdPcIQ$lambda$4(xm2 xm2Var, float f, boolean z, int i, int i2, x60 x60Var, int i3) {
        m165BlueVerificationBadgeuFdPcIQ(xm2Var, f, z, x60Var, ka2.T(i | 1), i2);
        return ti4.a;
    }

    public static final void CartScreen(AppViewModel appViewModel, x60 x60Var, int i) {
        int i2;
        appViewModel.getClass();
        e70 e70Var = (e70) x60Var;
        e70Var.a0(-404559627);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (e70Var.i(appViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && e70Var.E()) {
            e70Var.S();
        } else {
            PurchaseHistoryScreen(appViewModel, e70Var, i2 & 14);
        }
        jg3 jg3VarV = e70Var.v();
        if (jg3VarV != null) {
            jg3VarV.d = new ds0(i, i3, appViewModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 CartScreen$lambda$359(AppViewModel appViewModel, int i, x60 x60Var, int i2) {
        CartScreen(appViewModel, x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: DetailRow-cf5BqRc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m166DetailRowcf5BqRc(final String str, final String str2, long j, boolean z, x60 x60Var, final int i, final int i2) {
        String str3;
        int i3;
        String str4;
        long j2;
        boolean z2;
        int i4;
        vc vcVar;
        e70 e70Var;
        final boolean z3;
        final long j3;
        jg3 jg3VarV;
        e70 e70Var2 = (e70) x60Var;
        e70Var2.a0(-1506660778);
        if ((i & 6) == 0) {
            str3 = str;
            i3 = (e70Var2.g(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            str4 = str2;
            i3 |= e70Var2.g(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
            j2 = j;
        } else {
            j2 = j;
            if ((i & 384) == 0) {
                i3 |= e70Var2.f(j2) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
            }
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= e70Var2.h(z2) ? 2048 : UserVerificationMethods.USER_VERIFY_ALL;
            }
            if ((i3 & 1171) == 1170 || !e70Var2.E()) {
                if (i5 != 0) {
                    j2 = c30.d;
                }
                long j4 = j2;
                boolean z4 = i6 == 0 ? false : z2;
                xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2.a, 1.0f), 0.0f, 4.0f, 1);
                ao3 ao3VarA = zn3.a(d02.f, x74.u, e70Var2, 54);
                i4 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(e70Var2, xm2VarL);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.l0();
                } else {
                    e70Var2.m(s70Var);
                }
                rd2.L(e70Var2, r60.e, ao3VarA);
                rd2.L(e70Var2, r60.d, h43VarN);
                vcVar = r60.f;
                if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var2, i4, vcVar);
                }
                rd2.L(e70Var2, r60.c, xm2VarA);
                hb4.b(str3, null, a9.c(4287603647L), vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, (i3 & 14) | 3456, 0, 131058);
                hb4.b(str4, null, j4, vk4.r(13), !z4 ? j71.f : j71.c, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, ((i3 >> 3) & 14) | 3072 | (i3 & 896), 0, 131026);
                e70Var = e70Var2;
                e70Var.r(true);
                z3 = z4;
                j3 = j4;
            } else {
                e70Var2.S();
                e70Var = e70Var2;
                j3 = j2;
                z3 = z2;
            }
            jg3VarV = e70Var.v();
            if (jg3VarV == null) {
                jg3VarV.d = new ab1() { // from class: ut0
                    @Override // defpackage.ab1
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return DrawerScreensKt.DetailRow_cf5BqRc$lambda$343(str, str2, j3, z3, i, i2, (x60) obj, iIntValue);
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        z2 = z;
        if ((i3 & 1171) == 1170) {
            if (i5 != 0) {
            }
            long j42 = j2;
            if (i6 == 0) {
            }
            xm2 xm2VarL2 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2.a, 1.0f), 0.0f, 4.0f, 1);
            ao3 ao3VarA2 = zn3.a(d02.f, x74.u, e70Var2, 54);
            i4 = e70Var2.P;
            h43 h43VarN2 = e70Var2.n();
            xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarL2);
            s60.h.getClass();
            s70 s70Var2 = r60.b;
            e70Var2.c0();
            if (e70Var2.O) {
            }
            rd2.L(e70Var2, r60.e, ao3VarA2);
            rd2.L(e70Var2, r60.d, h43VarN2);
            vcVar = r60.f;
            if (!e70Var2.O) {
                be.p(i4, e70Var2, i4, vcVar);
                rd2.L(e70Var2, r60.c, xm2VarA2);
                hb4.b(str3, null, a9.c(4287603647L), vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, (i3 & 14) | 3456, 0, 131058);
                hb4.b(str4, null, j42, vk4.r(13), !z4 ? j71.f : j71.c, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, ((i3 >> 3) & 14) | 3072 | (i3 & 896), 0, 131026);
                e70Var = e70Var2;
                e70Var.r(true);
                z3 = z4;
                j3 = j42;
            }
        }
        jg3VarV = e70Var.v();
        if (jg3VarV == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 DetailRow_cf5BqRc$lambda$343(String str, String str2, long j, boolean z, int i, int i2, x60 x60Var, int i3) {
        m166DetailRowcf5BqRc(str, str2, j, z, x60Var, ka2.T(i | 1), i2);
        return ti4.a;
    }

    public static final void LeaderboardScreen(final AppViewModel appViewModel, x60 x60Var, int i) {
        int i2;
        boolean z;
        Object bs0Var;
        tp2 tp2Var;
        tp2 tp2Var2;
        tp2 tp2Var3;
        long jC;
        int i3;
        appViewModel.getClass();
        e70 e70Var = (e70) x60Var;
        e70Var.a0(651656404);
        if ((i & 6) == 0) {
            i2 = (e70Var.i(appViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && e70Var.E()) {
            e70Var.S();
            i3 = 0;
        } else {
            tp2 tp2VarF = vk4.f(appViewModel.getUserProfile(), e70Var);
            tp2 tp2VarF2 = vk4.f(appViewModel.getLikedUsers(), e70Var);
            tp2 tp2VarF3 = vk4.f(appViewModel.getFollowedUsers(), e70Var);
            tp2 tp2VarF4 = vk4.f(appViewModel.getLeaderboardList(), e70Var);
            boolean zI = e70Var.i(appViewModel);
            Object objN = e70Var.N();
            ah ahVar = v60.a;
            if (zI || objN == ahVar) {
                objN = new DrawerScreensKt$LeaderboardScreen$1$1(appViewModel, null);
                e70Var.i0(objN);
            }
            qh4.g(e70Var, (ab1) objN, ti4.a);
            Object objN2 = e70Var.N();
            if (objN2 == ahVar) {
                objN2 = q92.u(null, gd3.x);
                e70Var.i0(objN2);
            }
            tp2 tp2Var4 = (tp2) objN2;
            FillElement fillElement = androidx.compose.foundation.layout.d.c;
            xm2 xm2VarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.a.b(fillElement, ColorKt.getDeepNavyPurple(), fg4.g), 16.0f, 16.0f, 16.0f, 16.0f);
            w30 w30VarA = u30.a(d02.c, x74.w, e70Var, 0);
            int i4 = e70Var.P;
            h43 h43VarN = e70Var.n();
            xm2 xm2VarA = dk2.A(e70Var, xm2VarM);
            s60.h.getClass();
            s70 s70Var = r60.b;
            e70Var.c0();
            if (e70Var.O) {
                e70Var.m(s70Var);
            } else {
                e70Var.l0();
            }
            rd2.L(e70Var, r60.e, w30VarA);
            rd2.L(e70Var, r60.d, h43VarN);
            vc vcVar = r60.f;
            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i4))) {
                be.p(i4, e70Var, i4, vcVar);
            }
            rd2.L(e70Var, r60.c, xm2VarA);
            ch chVar = new ch(10.0f, true, vc.r);
            boolean zG = e70Var.g(tp2VarF4) | e70Var.g(tp2VarF) | e70Var.g(tp2VarF2) | e70Var.g(tp2VarF3);
            Object objN3 = e70Var.N();
            if (zG || objN3 == ahVar) {
                z = true;
                tp2Var = tp2Var4;
                bs0Var = new bs0(tp2VarF4, tp2VarF, tp2Var, tp2VarF2, tp2VarF3, 0);
                tp2Var2 = tp2VarF2;
                tp2Var3 = tp2VarF3;
                e70Var.i0(bs0Var);
            } else {
                tp2Var = tp2Var4;
                z = true;
                tp2Var3 = tp2VarF3;
                bs0Var = objN3;
                tp2Var2 = tp2VarF2;
            }
            final tp2 tp2Var5 = tp2Var;
            d02.e(fillElement, null, null, chVar, null, null, false, (ma1) bs0Var, e70Var, 24582, 238);
            e70Var.r(z);
            final tp2 tp2Var6 = tp2Var2;
            final LeaderboardUser leaderboardUserLeaderboardScreen$lambda$366 = LeaderboardScreen$lambda$366(tp2Var5);
            if (leaderboardUserLeaderboardScreen$lambda$366 == null) {
                e70Var.Y(249327414);
                e70Var.r(false);
                i3 = 0;
                e70Var = e70Var;
            } else {
                e70Var.Y(249327415);
                switch (leaderboardUserLeaderboardScreen$lambda$366.getVipLevel()) {
                    case 0:
                        jC = a9.c(4287323382L);
                        break;
                    case 1:
                        jC = a9.c(4291657522L);
                        break;
                    case 2:
                        jC = a9.c(4290822336L);
                        break;
                    case 3:
                        jC = a9.c(4294956800L);
                        break;
                    case 4:
                        jC = a9.c(4278241023L);
                        break;
                    case 5:
                        jC = a9.c(4294901887L);
                        break;
                    case 6:
                        jC = a9.c(4278255462L);
                        break;
                    default:
                        jC = a9.c(4294914867L);
                        break;
                }
                Object objN4 = e70Var.N();
                if (objN4 == ahVar) {
                    objN4 = new ak(8, tp2Var5);
                    e70Var.i0(objN4);
                }
                ka1 ka1Var = (ka1) objN4;
                final tp2 tp2Var7 = tp2Var3;
                final long j = jC;
                i3 = 0;
                v50 v50VarP = rp1.P(-1391790214, new ab1() { // from class: cs0
                    @Override // defpackage.ab1
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return DrawerScreensKt.LeaderboardScreen$lambda$399$lambda$398(j, leaderboardUserLeaderboardScreen$lambda$366, tp2Var6, tp2Var7, appViewModel, tp2Var5, (x60) obj, iIntValue);
                    }
                }, e70Var);
                e70Var = e70Var;
                qh4.b(ka1Var, null, v50VarP, e70Var, 390, 2);
                e70Var.r(false);
            }
        }
        jg3 jg3VarV = e70Var.v();
        if (jg3VarV != null) {
            jg3VarV.d = new ds0(i, i3, appViewModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserProfile LeaderboardScreen$lambda$360(k24 k24Var) {
        return (UserProfile) k24Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> LeaderboardScreen$lambda$361(k24 k24Var) {
        return (Set) k24Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> LeaderboardScreen$lambda$362(k24 k24Var) {
        return (Set) k24Var.getValue();
    }

    private static final List<LeaderboardUser> LeaderboardScreen$lambda$363(k24 k24Var) {
        return (List) k24Var.getValue();
    }

    private static final LeaderboardUser LeaderboardScreen$lambda$366(tp2 tp2Var) {
        return (LeaderboardUser) tp2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LeaderboardScreen$lambda$376$lambda$375$lambda$374(k24 k24Var, k24 k24Var2, tp2 tp2Var, k24 k24Var3, k24 k24Var4, a72 a72Var) {
        a72Var.getClass();
        List<LeaderboardUser> listLeaderboardScreen$lambda$363 = LeaderboardScreen$lambda$363(k24Var);
        t62 t62Var = (t62) a72Var;
        t62Var.R(listLeaderboardScreen$lambda$363.size(), null, new DrawerScreensKt$LeaderboardScreen$lambda$376$lambda$375$lambda$374$$inlined$items$default$3(DrawerScreensKt$LeaderboardScreen$lambda$376$lambda$375$lambda$374$$inlined$items$default$1.INSTANCE, listLeaderboardScreen$lambda$363), new v50(true, -632812321, new DrawerScreensKt$LeaderboardScreen$lambda$376$lambda$375$lambda$374$$inlined$items$default$4(listLeaderboardScreen$lambda$363, k24Var2, tp2Var, k24Var3, k24Var4)));
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LeaderboardScreen$lambda$399$lambda$378$lambda$377(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x08bb  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0a46  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 LeaderboardScreen$lambda$399$lambda$398(long j, final LeaderboardUser leaderboardUser, k24 k24Var, k24 k24Var2, final AppViewModel appViewModel, tp2 tp2Var, x60 x60Var, int i) {
        boolean z;
        ik1 ik1VarV;
        vc vcVar;
        boolean zI;
        Object objN;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        String str2;
        int i7;
        String str3;
        int i8;
        tp2 tp2Var2;
        vc vcVar2 = vc.r;
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.p(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), false), a9.c(3859614241L), wn3.b(24.0f)), 1.5f, j, wn3.b(24.0f)), 24.0f);
                hk2 hk2VarD = cq.d(x74.o, false);
                e70 e70Var2 = (e70) x60Var;
                int i9 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(e70Var2, xm2VarJ);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                vc vcVar3 = r60.e;
                rd2.L(e70Var2, vcVar3, hk2VarD);
                vc vcVar4 = r60.d;
                rd2.L(e70Var2, vcVar4, h43VarN);
                vc vcVar5 = r60.f;
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i9))) {
                    be.p(i9, e70Var2, i9, vcVar5);
                }
                vc vcVar6 = r60.c;
                rd2.L(e70Var2, vcVar6, xm2VarA);
                to toVar = x74.x;
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                zg zgVar = d02.c;
                w30 w30VarA = u30.a(zgVar, toVar, e70Var2, 48);
                int i10 = e70Var2.P;
                h43 h43VarN2 = e70Var2.n();
                xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarD);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar3, w30VarA);
                rd2.L(e70Var2, vcVar4, h43VarN2);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i10))) {
                    be.p(i10, e70Var2, i10, vcVar5);
                }
                rd2.L(e70Var2, vcVar6, xm2VarA2);
                int rank = leaderboardUser.getRank();
                String strH = rank != 1 ? rank != 2 ? rank != 3 ? s00.h(leaderboardUser.getRank(), "🏅 رتبة المتصدرين الشرفية #") : "🥉 صاحب المركز الثالث" : "🥈 وصيف لوحة الشرف" : "🏆 المتصدر الأول للمنصة";
                int rank2 = leaderboardUser.getRank();
                hb4.b(strH, null, rank2 != 1 ? rank2 != 2 ? rank2 != 3 ? ColorKt.getTextGray() : ColorKt.getBrightViolet() : a9.c(4290822336L) : a9.c(4294956800L), vk4.r(14), j71.n, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 199680, 0, 131026);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                m168VipAvatarTN_CM5M(leaderboardUser.getAvatar(), leaderboardUser.getVipLevel(), 110.0f, null, true, e70Var2, 24960, 8);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 14.0f));
                String name = leaderboardUser.getName();
                int vipLevel = leaderboardUser.getVipLevel();
                long jR = vk4.r(20);
                j71 j71Var = j71.f;
                m169VipNameTextciMquBY(name, vipLevel, jR, null, j71Var, 0, 0, false, false, e70Var2, 24960, 488);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 6.0f));
                VipLevelBadge(leaderboardUser.getVipLevel(), null, false, e70Var2, 0, 6);
                String strN = g44.N(leaderboardUser.getName(), " (أنت)", "");
                boolean zContains = LeaderboardScreen$lambda$361(k24Var).contains(strN);
                boolean zContains2 = LeaderboardScreen$lambda$362(k24Var2).contains(strN);
                int vipLevel2 = (leaderboardUser.getVipLevel() * 10) + ((100 - leaderboardUser.getRank()) * 3) + (zContains ? 1 : 0);
                int vipLevel3 = (leaderboardUser.getVipLevel() * 15) + ((100 - leaderboardUser.getRank()) * 2) + (zContains2 ? 1 : 0);
                xm2 xm2VarN = androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 16.0f, 0.0f, 0.0f, 13);
                ch chVar = new ch(16.0f, true, vcVar2);
                uo uoVar = x74.u;
                ao3 ao3VarA = zn3.a(chVar, uoVar, e70Var2, 54);
                int i11 = e70Var2.P;
                h43 h43VarN3 = e70Var2.n();
                xm2 xm2VarA3 = dk2.A(e70Var2, xm2VarN);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar3, ao3VarA);
                rd2.L(e70Var2, vcVar4, h43VarN3);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i11))) {
                    be.p(i11, e70Var2, i11, vcVar5);
                }
                rd2.L(e70Var2, vcVar6, xm2VarA3);
                xm2 xm2VarH = iy.h(androidx.compose.foundation.a.b(um2Var, zContains ? a9.b(872362854) : a9.b(301989887), wn3.a()), 1.0f, zContains ? a9.c(4294914918L) : a9.b(872415231), wn3.a());
                boolean zI2 = e70Var2.i(appViewModel) | e70Var2.g(leaderboardUser);
                Object objN2 = e70Var2.N();
                ah ahVar = v60.a;
                if (zI2 || objN2 == ahVar) {
                    z = false;
                    final Object[] objArr = 0 == true ? 1 : 0;
                    objN2 = new ka1() { // from class: vt0
                        @Override // defpackage.ka1
                        public final Object invoke() {
                            int i12 = objArr;
                            LeaderboardUser leaderboardUser2 = leaderboardUser;
                            AppViewModel appViewModel2 = appViewModel;
                            switch (i12) {
                                case 0:
                                    return DrawerScreensKt.LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$385$lambda$380$lambda$379(appViewModel2, leaderboardUser2);
                                default:
                                    return DrawerScreensKt.LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$385$lambda$383$lambda$382(appViewModel2, leaderboardUser2);
                            }
                        }
                    };
                    e70Var2.i0(objN2);
                } else {
                    z = false;
                }
                xm2 xm2VarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarH, z, null, (ka1) objN2, 7), 16.0f, 8.0f);
                yg ygVar = d02.a;
                ao3 ao3VarA2 = zn3.a(ygVar, uoVar, e70Var2, 48);
                int i12 = e70Var2.P;
                h43 h43VarN4 = e70Var2.n();
                xm2 xm2VarA4 = dk2.A(e70Var2, xm2VarK);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar3, ao3VarA2);
                rd2.L(e70Var2, vcVar4, h43VarN4);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i12))) {
                    be.p(i12, e70Var2, i12, vcVar5);
                }
                rd2.L(e70Var2, vcVar6, xm2VarA4);
                if (zContains) {
                    ik1VarV = a9.v();
                } else {
                    ik1VarV = x20.o;
                    if (ik1VarV == null) {
                        hk1 hk1Var = new hk1("Outlined.FavoriteBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i13 = lm4.a;
                        vcVar = vcVar3;
                        x04 x04Var = new x04(c30.b);
                        sg sgVarD = be.d(16.5f, 3.0f);
                        sgVarD.h(-1.74f, 0.0f, -3.41f, 0.81f, -4.5f, 2.09f);
                        sgVarD.g(10.91f, 3.81f, 9.24f, 3.0f, 7.5f, 3.0f);
                        sgVarD.g(4.42f, 3.0f, 2.0f, 5.42f, 2.0f, 8.5f);
                        sgVarD.h(0.0f, 3.78f, 3.4f, 6.86f, 8.55f, 11.54f);
                        sgVarD.k(12.0f, 21.35f);
                        sgVarD.l(1.45f, -1.32f);
                        sgVarD.g(18.6f, 15.36f, 22.0f, 12.28f, 22.0f, 8.5f);
                        sgVarD.g(22.0f, 5.42f, 19.58f, 3.0f, 16.5f, 3.0f);
                        sgVarD.f();
                        sgVarD.m(12.1f, 18.55f);
                        sgVarD.l(-0.1f, 0.1f);
                        sgVarD.l(-0.1f, -0.1f);
                        sgVarD.g(7.14f, 14.24f, 4.0f, 11.39f, 4.0f, 8.5f);
                        sgVarD.g(4.0f, 6.5f, 5.5f, 5.0f, 7.5f, 5.0f);
                        sgVarD.h(1.54f, 0.0f, 3.04f, 0.99f, 3.57f, 2.36f);
                        sgVarD.j(1.87f);
                        sgVarD.g(13.46f, 5.99f, 14.96f, 5.0f, 16.5f, 5.0f);
                        sgVarD.h(2.0f, 0.0f, 3.5f, 1.5f, 3.5f, 3.5f);
                        sgVarD.h(0.0f, 2.89f, -3.14f, 5.74f, -7.9f, 10.05f);
                        sgVarD.f();
                        hk1.a(hk1Var, sgVarD.b, x04Var);
                        ik1 ik1VarB = hk1Var.b();
                        x20.o = ik1VarB;
                        ik1VarV = ik1VarB;
                    }
                    nj1.a(ik1VarV, "Like", androidx.compose.foundation.layout.d.k(um2Var, 16.0f), !zContains ? a9.c(4294914918L) : c30.d, e70Var2, 432, 0);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var, 6.0f));
                    long j2 = c30.d;
                    hb4.b(vipLevel2 + " إعجاب", null, j2, vk4.r(12), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200064, 0, 131026);
                    e70Var2.r(true);
                    xm2 xm2VarH2 = iy.h(androidx.compose.foundation.a.b(um2Var, !zContains2 ? a9.b(855688959) : a9.b(301989887), wn3.a()), 1.0f, !zContains2 ? a9.c(4278241023L) : a9.b(872415231), wn3.a());
                    zI = e70Var2.i(appViewModel) | e70Var2.g(leaderboardUser);
                    objN = e70Var2.N();
                    if (!zI || objN == ahVar) {
                        final int i14 = 1;
                        objN = new ka1() { // from class: vt0
                            @Override // defpackage.ka1
                            public final Object invoke() {
                                int i122 = i14;
                                LeaderboardUser leaderboardUser2 = leaderboardUser;
                                AppViewModel appViewModel2 = appViewModel;
                                switch (i122) {
                                    case 0:
                                        return DrawerScreensKt.LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$385$lambda$380$lambda$379(appViewModel2, leaderboardUser2);
                                    default:
                                        return DrawerScreensKt.LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$385$lambda$383$lambda$382(appViewModel2, leaderboardUser2);
                                }
                            }
                        };
                        e70Var2.i0(objN);
                    }
                    xm2 xm2VarK2 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarH2, false, null, (ka1) objN, 7), 16.0f, 8.0f);
                    ao3 ao3VarA3 = zn3.a(ygVar, uoVar, e70Var2, 48);
                    i2 = e70Var2.P;
                    h43 h43VarN5 = e70Var2.n();
                    xm2 xm2VarA5 = dk2.A(e70Var2, xm2VarK2);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar, ao3VarA3);
                    rd2.L(e70Var2, vcVar4, h43VarN5);
                    if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i2))) {
                        be.p(i2, e70Var2, i2, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar6, xm2VarA5);
                    nj1.a(!zContains2 ? s92.m() : q92.o(), "Follow", androidx.compose.foundation.layout.d.k(um2Var, 16.0f), !zContains2 ? a9.c(4278241023L) : j2, e70Var2, 432, 0);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var, 6.0f));
                    if (zContains2) {
                        i3 = vipLevel3;
                        str = "متابعة (";
                    } else {
                        str = "مُتابع (";
                        i3 = vipLevel3;
                    }
                    hb4.b(hl2.i(i3, str, ")"), null, j2, vk4.r(12), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200064, 0, 131026);
                    e70Var2.r(true);
                    e70Var2.r(true);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 20.0f));
                    xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                    ah ahVar2 = d02.e;
                    uo uoVar2 = x74.t;
                    ao3 ao3VarA4 = zn3.a(ahVar2, uoVar2, e70Var2, 6);
                    i4 = e70Var2.P;
                    h43 h43VarN6 = e70Var2.n();
                    xm2 xm2VarA6 = dk2.A(e70Var2, xm2VarD2);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar, ao3VarA4);
                    rd2.L(e70Var2, vcVar4, h43VarN6);
                    if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i4))) {
                        be.p(i4, e70Var2, i4, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar6, xm2VarA6);
                    w30 w30VarA2 = u30.a(zgVar, toVar, e70Var2, 48);
                    i5 = e70Var2.P;
                    h43 h43VarN7 = e70Var2.n();
                    xm2 xm2VarA7 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar, w30VarA2);
                    rd2.L(e70Var2, vcVar4, h43VarN7);
                    if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i5))) {
                        be.p(i5, e70Var2, i5, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar6, xm2VarA7);
                    hb4.b("إجمالي المشتريات", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                    i23 i23Var = dd0.a;
                    hb4.b(dd0.a(leaderboardUser.getTotalSpent(), false), null, ColorKt.getElectricBlue(), vk4.r(16), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200064, 0, 131026);
                    e70Var2.r(true);
                    xm2 xm2VarF = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(um2Var, 1.0f), 32.0f);
                    long jB = a9.b(520093695);
                    y23 y23Var = fg4.g;
                    cq.a(androidx.compose.foundation.a.b(xm2VarF, jB, y23Var), e70Var2, 6);
                    w30 w30VarA3 = u30.a(zgVar, toVar, e70Var2, 48);
                    i6 = e70Var2.P;
                    h43 h43VarN8 = e70Var2.n();
                    xm2 xm2VarA8 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar, w30VarA3);
                    rd2.L(e70Var2, vcVar4, h43VarN8);
                    if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i6))) {
                        be.p(i6, e70Var2, i6, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar6, xm2VarA8);
                    hb4.b("نسبة الخصم تلقائي", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                    switch (leaderboardUser.getVipLevel()) {
                        case 0:
                            str2 = "0%";
                            break;
                        case 1:
                            str2 = "5%";
                            break;
                        case 2:
                            str2 = "10%";
                            break;
                        case 3:
                            str2 = "15%";
                            break;
                        case 4:
                            str2 = "20%";
                            break;
                        case 5:
                            str2 = "25%";
                            break;
                        case 6:
                            str2 = "30%";
                            break;
                        default:
                            str2 = "35%";
                            break;
                    }
                    hb4.b(str2, null, c30.f, vk4.r(16), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200064, 0, 131026);
                    e70Var2.r(true);
                    cq.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(um2Var, 1.0f), 32.0f), a9.b(520093695), y23Var), e70Var2, 6);
                    w30 w30VarA4 = u30.a(zgVar, toVar, e70Var2, 48);
                    i7 = e70Var2.P;
                    h43 h43VarN9 = e70Var2.n();
                    xm2 xm2VarA9 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar, w30VarA4);
                    rd2.L(e70Var2, vcVar4, h43VarN9);
                    if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i7))) {
                        be.p(i7, e70Var2, i7, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar6, xm2VarA9);
                    hb4.b("حالة النشاط", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                    hb4.b("نشط الآن 🟢", null, a9.c(4278255462L), vk4.r(13), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                    e70Var2.r(true);
                    e70Var2.r(true);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 20.0f));
                    a9.g(0.0f, a9.b(520093695), null, e70Var2, 384, 3);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 14.0f));
                    switch (leaderboardUser.getVipLevel()) {
                        case 0:
                            str3 = "مستخدم قياسي مسجل يتمتع بالخدمات والمميزات الأساسية ونظام تذاكر الدعم العادي.";
                            break;
                        case 1:
                            str3 = "عضو برونزي يتميز بشارة برونزية فريدة وخصم مباشر بنسبة 5% على كافة الخدمات.";
                            break;
                        case 2:
                            str3 = "عضو فضي يتميز بميزة الدخول السريع التلقائي الذكي والأمن وخصم مباشر بنسبة 10%.";
                            break;
                        case 3:
                            str3 = "عضو ذهبي ملكي يتميز بخط تواصل فوري وسريع على الواتساب مع مستشار مالي مخصص وخصم مباشر بنسبة 15%.";
                            break;
                        case 4:
                            str3 = "عضو ياقوتي فاخر يتميز بأولوية قصوى لمعالجة الطلبات تلقائياً خلال 60 ثانية وخصم مباشر بنسبة 20%.";
                            break;
                        case 5:
                            str3 = "عضو ماسي إمبراطوري يتميز بكاش باك فوري 2% من الرصيد مع كل شحن جديد، بالإضافة لخصم 25% ولقب الإمبراطور.";
                            break;
                        case 6:
                            str3 = "صاحب السيادة الزمردية الكبرى يتمتع بخصم 30% وإمكانية إرسال إشعارات جماعية لكافة أعضاء المنصة مرة أسبوعياً.";
                            break;
                        default:
                            str3 = "عضو العرش الإمبراطوري المقدس ويتمتع بالخصم النهائي الكامل 35% وإدارة كاملة وحصرية فورية لطلباته مع الدعم الفني الأعلى.";
                            break;
                    }
                    long jR2 = vk4.r(12);
                    to toVar2 = x74.w;
                    hb4.b("نبذة ومميزات المستوى:", new HorizontalAlignElement(toVar2), j2, jR2, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131024);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                    hb4.b(str3, new HorizontalAlignElement(toVar2), ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, vk4.r(16), 0, false, 0, 0, null, e70Var2, 3456, 6, 130032);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 24.0f));
                    xm2 xm2VarD3 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                    ao3 ao3VarA5 = zn3.a(new ch(10.0f, true, vcVar2), uoVar2, e70Var2, 6);
                    i8 = e70Var2.P;
                    h43 h43VarN10 = e70Var2.n();
                    xm2 xm2VarA10 = dk2.A(e70Var2, xm2VarD3);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar, ao3VarA5);
                    rd2.L(e70Var2, vcVar4, h43VarN10);
                    if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i8))) {
                        be.p(i8, e70Var2, i8, vcVar5);
                    }
                    rd2.L(e70Var2, vcVar6, xm2VarA10);
                    qs qsVarA = rs.a(j, 0L, 0L, e70Var2, 14);
                    vn3 vn3VarB = wn3.b(12.0f);
                    if (1.0f > 0.0d) {
                        defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                        return null;
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                    Object objN3 = e70Var2.N();
                    if (objN3 == ahVar) {
                        tp2Var2 = tp2Var;
                        objN3 = new ak(27, tp2Var2);
                        e70Var2.i0(objN3);
                    } else {
                        tp2Var2 = tp2Var;
                    }
                    x20.a((ka1) objN3, layoutWeightElement, false, vn3VarB, qsVarA, null, null, null, rp1.P(1999560370, new gw(leaderboardUser, 4), e70Var2), e70Var2, 805306374, 484);
                    xp xpVarJ = tg0.J(1.0f, a9.b(1308622847));
                    vn3 vn3VarB2 = wn3.b(12.0f);
                    long j3 = c30.j;
                    qs qsVarA2 = rs.b((j30) e70Var2.l(k30.a)).a(j3, j2, j3, j3);
                    Object objN4 = e70Var2.N();
                    if (objN4 == ahVar) {
                        objN4 = new ak(28, tp2Var2);
                        e70Var2.i0(objN4);
                    }
                    x20.f((ka1) objN4, null, false, vn3VarB2, qsVarA2, xpVarJ, null, ComposableSingletons$DrawerScreensKt.INSTANCE.m77getLambda$1410190096$app(), e70Var2, 806879238, 422);
                    be.r(e70Var2, true, true, true);
                }
                vcVar = vcVar3;
                nj1.a(ik1VarV, "Like", androidx.compose.foundation.layout.d.k(um2Var, 16.0f), !zContains ? a9.c(4294914918L) : c30.d, e70Var2, 432, 0);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var, 6.0f));
                long j22 = c30.d;
                hb4.b(vipLevel2 + " إعجاب", null, j22, vk4.r(12), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200064, 0, 131026);
                e70Var2.r(true);
                xm2 xm2VarH22 = iy.h(androidx.compose.foundation.a.b(um2Var, !zContains2 ? a9.b(855688959) : a9.b(301989887), wn3.a()), 1.0f, !zContains2 ? a9.c(4278241023L) : a9.b(872415231), wn3.a());
                zI = e70Var2.i(appViewModel) | e70Var2.g(leaderboardUser);
                objN = e70Var2.N();
                if (!zI) {
                    final int i142 = 1;
                    objN = new ka1() { // from class: vt0
                        @Override // defpackage.ka1
                        public final Object invoke() {
                            int i122 = i142;
                            LeaderboardUser leaderboardUser2 = leaderboardUser;
                            AppViewModel appViewModel2 = appViewModel;
                            switch (i122) {
                                case 0:
                                    return DrawerScreensKt.LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$385$lambda$380$lambda$379(appViewModel2, leaderboardUser2);
                                default:
                                    return DrawerScreensKt.LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$385$lambda$383$lambda$382(appViewModel2, leaderboardUser2);
                            }
                        }
                    };
                    e70Var2.i0(objN);
                    xm2 xm2VarK22 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarH22, false, null, (ka1) objN, 7), 16.0f, 8.0f);
                    ao3 ao3VarA32 = zn3.a(ygVar, uoVar, e70Var2, 48);
                    i2 = e70Var2.P;
                    h43 h43VarN52 = e70Var2.n();
                    xm2 xm2VarA52 = dk2.A(e70Var2, xm2VarK22);
                    e70Var2.c0();
                    if (e70Var2.O) {
                    }
                    rd2.L(e70Var2, vcVar, ao3VarA32);
                    rd2.L(e70Var2, vcVar4, h43VarN52);
                    if (!e70Var2.O) {
                        be.p(i2, e70Var2, i2, vcVar5);
                        rd2.L(e70Var2, vcVar6, xm2VarA52);
                        nj1.a(!zContains2 ? s92.m() : q92.o(), "Follow", androidx.compose.foundation.layout.d.k(um2Var, 16.0f), !zContains2 ? a9.c(4278241023L) : j22, e70Var2, 432, 0);
                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var, 6.0f));
                        if (zContains2) {
                        }
                        hb4.b(hl2.i(i3, str, ")"), null, j22, vk4.r(12), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200064, 0, 131026);
                        e70Var2.r(true);
                        e70Var2.r(true);
                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 20.0f));
                        xm2 xm2VarD22 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                        ah ahVar22 = d02.e;
                        uo uoVar22 = x74.t;
                        ao3 ao3VarA42 = zn3.a(ahVar22, uoVar22, e70Var2, 6);
                        i4 = e70Var2.P;
                        h43 h43VarN62 = e70Var2.n();
                        xm2 xm2VarA62 = dk2.A(e70Var2, xm2VarD22);
                        e70Var2.c0();
                        if (e70Var2.O) {
                        }
                        rd2.L(e70Var2, vcVar, ao3VarA42);
                        rd2.L(e70Var2, vcVar4, h43VarN62);
                        if (!e70Var2.O) {
                            be.p(i4, e70Var2, i4, vcVar5);
                            rd2.L(e70Var2, vcVar6, xm2VarA62);
                            w30 w30VarA22 = u30.a(zgVar, toVar, e70Var2, 48);
                            i5 = e70Var2.P;
                            h43 h43VarN72 = e70Var2.n();
                            xm2 xm2VarA72 = dk2.A(e70Var2, um2Var);
                            e70Var2.c0();
                            if (e70Var2.O) {
                            }
                            rd2.L(e70Var2, vcVar, w30VarA22);
                            rd2.L(e70Var2, vcVar4, h43VarN72);
                            if (!e70Var2.O) {
                                be.p(i5, e70Var2, i5, vcVar5);
                                rd2.L(e70Var2, vcVar6, xm2VarA72);
                                hb4.b("إجمالي المشتريات", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
                                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                                i23 i23Var2 = dd0.a;
                                hb4.b(dd0.a(leaderboardUser.getTotalSpent(), false), null, ColorKt.getElectricBlue(), vk4.r(16), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200064, 0, 131026);
                                e70Var2.r(true);
                                xm2 xm2VarF2 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(um2Var, 1.0f), 32.0f);
                                long jB2 = a9.b(520093695);
                                y23 y23Var2 = fg4.g;
                                cq.a(androidx.compose.foundation.a.b(xm2VarF2, jB2, y23Var2), e70Var2, 6);
                                w30 w30VarA32 = u30.a(zgVar, toVar, e70Var2, 48);
                                i6 = e70Var2.P;
                                h43 h43VarN82 = e70Var2.n();
                                xm2 xm2VarA82 = dk2.A(e70Var2, um2Var);
                                e70Var2.c0();
                                if (e70Var2.O) {
                                }
                                rd2.L(e70Var2, vcVar, w30VarA32);
                                rd2.L(e70Var2, vcVar4, h43VarN82);
                                if (!e70Var2.O) {
                                    be.p(i6, e70Var2, i6, vcVar5);
                                    rd2.L(e70Var2, vcVar6, xm2VarA82);
                                    hb4.b("نسبة الخصم تلقائي", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
                                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                                    switch (leaderboardUser.getVipLevel()) {
                                    }
                                    hb4.b(str2, null, c30.f, vk4.r(16), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200064, 0, 131026);
                                    e70Var2.r(true);
                                    cq.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(um2Var, 1.0f), 32.0f), a9.b(520093695), y23Var2), e70Var2, 6);
                                    w30 w30VarA42 = u30.a(zgVar, toVar, e70Var2, 48);
                                    i7 = e70Var2.P;
                                    h43 h43VarN92 = e70Var2.n();
                                    xm2 xm2VarA92 = dk2.A(e70Var2, um2Var);
                                    e70Var2.c0();
                                    if (e70Var2.O) {
                                    }
                                    rd2.L(e70Var2, vcVar, w30VarA42);
                                    rd2.L(e70Var2, vcVar4, h43VarN92);
                                    if (!e70Var2.O) {
                                        be.p(i7, e70Var2, i7, vcVar5);
                                        rd2.L(e70Var2, vcVar6, xm2VarA92);
                                        hb4.b("حالة النشاط", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
                                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                                        hb4.b("نشط الآن 🟢", null, a9.c(4278255462L), vk4.r(13), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                                        e70Var2.r(true);
                                        e70Var2.r(true);
                                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 20.0f));
                                        a9.g(0.0f, a9.b(520093695), null, e70Var2, 384, 3);
                                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 14.0f));
                                        switch (leaderboardUser.getVipLevel()) {
                                        }
                                        long jR22 = vk4.r(12);
                                        to toVar22 = x74.w;
                                        hb4.b("نبذة ومميزات المستوى:", new HorizontalAlignElement(toVar22), j22, jR22, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131024);
                                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                                        hb4.b(str3, new HorizontalAlignElement(toVar22), ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, vk4.r(16), 0, false, 0, 0, null, e70Var2, 3456, 6, 130032);
                                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 24.0f));
                                        xm2 xm2VarD32 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                                        ao3 ao3VarA52 = zn3.a(new ch(10.0f, true, vcVar2), uoVar22, e70Var2, 6);
                                        i8 = e70Var2.P;
                                        h43 h43VarN102 = e70Var2.n();
                                        xm2 xm2VarA102 = dk2.A(e70Var2, xm2VarD32);
                                        e70Var2.c0();
                                        if (e70Var2.O) {
                                        }
                                        rd2.L(e70Var2, vcVar, ao3VarA52);
                                        rd2.L(e70Var2, vcVar4, h43VarN102);
                                        if (!e70Var2.O) {
                                            be.p(i8, e70Var2, i8, vcVar5);
                                            rd2.L(e70Var2, vcVar6, xm2VarA102);
                                            qs qsVarA3 = rs.a(j, 0L, 0L, e70Var2, 14);
                                            vn3 vn3VarB3 = wn3.b(12.0f);
                                            if (1.0f > 0.0d) {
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
    public static final ti4 LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$385$lambda$380$lambda$379(AppViewModel appViewModel, LeaderboardUser leaderboardUser) {
        appViewModel.toggleLikeUser(leaderboardUser.getName());
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$385$lambda$383$lambda$382(AppViewModel appViewModel, LeaderboardUser leaderboardUser) {
        appViewModel.toggleFollowUser(leaderboardUser.getName());
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$395$lambda$391$lambda$390(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$395$lambda$392(LeaderboardUser leaderboardUser, bo3 bo3Var, x60 x60Var, int i) {
        bo3Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                hb4.b("مراسلة العضو 💬", null, (leaderboardUser.getVipLevel() == 2 || leaderboardUser.getVipLevel() == 6) ? c30.b : c30.d, vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3078, 0, 131058);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LeaderboardScreen$lambda$399$lambda$398$lambda$397$lambda$396$lambda$395$lambda$394$lambda$393(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LeaderboardScreen$lambda$400(AppViewModel appViewModel, int i, x60 x60Var, int i2) {
        LeaderboardScreen(appViewModel, x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x046c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LiveSupportScreen(AppViewModel appViewModel, x60 x60Var, int i) {
        int i2;
        tp2 tp2Var;
        int i3;
        int i4;
        Object obj;
        int i5;
        Object obj2;
        boolean z;
        String str;
        yg ygVar;
        ka1 ka1Var;
        vc vcVar;
        vc vcVar2;
        vc vcVar3;
        vc vcVar4;
        uo uoVar;
        um2 um2Var;
        e70 e70Var;
        int i6;
        ka1 ka1Var2;
        vc vcVar5;
        tp2 tp2Var2;
        Object obj3;
        AppViewModel appViewModel2;
        boolean z2;
        Object obj4;
        ka1 ka1Var3;
        vc vcVar6;
        e70 e70Var2;
        gd3 gd3Var = gd3.x;
        appViewModel.getClass();
        e70 e70Var3 = (e70) x60Var;
        e70Var3.a0(-1755288114);
        if ((i & 6) == 0) {
            i2 = i | (e70Var3.i(appViewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && e70Var3.E()) {
            e70Var3.S();
            appViewModel2 = appViewModel;
            e70Var2 = e70Var3;
        } else {
            tp2 tp2VarF = vk4.f(appViewModel.getChatMessages(), e70Var3);
            tp2 tp2VarF2 = vk4.f(appViewModel.getIsAiThinking(), e70Var3);
            Object objN = e70Var3.N();
            Object obj5 = v60.a;
            Object obj6 = objN;
            if (objN == obj5) {
                Object objU = q92.u("", gd3Var);
                e70Var3.i0(objU);
                obj6 = objU;
            }
            tp2 tp2Var3 = (tp2) obj6;
            Object objN2 = e70Var3.N();
            Object obj7 = objN2;
            if (objN2 == obj5) {
                Object objU2 = q92.u(null, gd3Var);
                e70Var3.i0(objU2);
                obj7 = objU2;
            }
            tp2 tp2Var4 = (tp2) obj7;
            xm2 xm2VarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.c, ColorKt.getDeepNavyPurple(), fg4.g), 16.0f, 16.0f, 16.0f, 100.0f);
            zg zgVar = d02.c;
            to toVar = x74.w;
            w30 w30VarA = u30.a(zgVar, toVar, e70Var3, 0);
            int i7 = e70Var3.P;
            h43 h43VarN = e70Var3.n();
            xm2 xm2VarA = dk2.A(e70Var3, xm2VarM);
            s60.h.getClass();
            ka1 ka1Var4 = r60.b;
            e70Var3.c0();
            if (e70Var3.O) {
                e70Var3.m(ka1Var4);
            } else {
                e70Var3.l0();
            }
            vc vcVar7 = r60.e;
            rd2.L(e70Var3, vcVar7, w30VarA);
            vc vcVar8 = r60.d;
            rd2.L(e70Var3, vcVar8, h43VarN);
            vc vcVar9 = r60.f;
            if (e70Var3.O) {
                tp2Var = tp2VarF;
            } else {
                tp2Var = tp2VarF;
                if (!rp1.l(e70Var3.N(), Integer.valueOf(i7))) {
                }
                vc vcVar10 = r60.c;
                rd2.L(e70Var3, vcVar10, xm2VarA);
                uo uoVar2 = x74.u;
                um2 um2Var2 = um2.a;
                xm2 xm2VarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7);
                yg ygVar2 = d02.a;
                ao3 ao3VarA = zn3.a(ygVar2, uoVar2, e70Var3, 48);
                i3 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(e70Var3, xm2VarN);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.l0();
                } else {
                    e70Var3.m(ka1Var4);
                }
                rd2.L(e70Var3, vcVar7, ao3VarA);
                rd2.L(e70Var3, vcVar8, h43VarN2);
                if (!e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var3, i3, vcVar9);
                }
                rd2.L(e70Var3, vcVar10, xm2VarA2);
                xm2 xm2VarK = androidx.compose.foundation.layout.d.k(um2Var2, 10.0f);
                long j = c30.f;
                vn3 vn3Var = wn3.a;
                cq.a(androidx.compose.foundation.a.b(xm2VarK, j, vn3Var), e70Var3, 0);
                tb2.b(e70Var3, androidx.compose.foundation.layout.d.n(um2Var2, 8.0f));
                w30 w30VarA2 = u30.a(zgVar, toVar, e70Var3, 0);
                i4 = e70Var3.P;
                h43 h43VarN3 = e70Var3.n();
                xm2 xm2VarA3 = dk2.A(e70Var3, um2Var2);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.l0();
                } else {
                    e70Var3.m(ka1Var4);
                }
                rd2.L(e70Var3, vcVar7, w30VarA2);
                rd2.L(e70Var3, vcVar8, h43VarN3);
                if (!e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var3, i4, vcVar9);
                }
                rd2.L(e70Var3, vcVar10, xm2VarA3);
                long j2 = c30.d;
                tp2 tp2Var5 = tp2Var;
                hb4.b("الدعم المباشر ومساعد الذكاء الاصطناعي", null, j2, vk4.r(16), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var3, 200070, 0, 131026);
                int i8 = 11;
                hb4.b("المساعد الذكي 'أبو نجيب' جاهز لحل استفساراتك بالتفكير العميق", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var3, 3462, 0, 131058);
                e70Var3.r(true);
                e70Var3.r(true);
                if (1.0f > 0.0d) {
                    defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                    return;
                }
                xm2 xm2VarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7);
                ch chVar = new ch(12.0f, true, vc.r);
                boolean zG = e70Var3.g(tp2Var5);
                Object objN3 = e70Var3.N();
                if (zG) {
                    obj = obj5;
                } else {
                    obj = obj5;
                    if (objN3 != obj) {
                        i5 = 0;
                        obj2 = objN3;
                    }
                    Object obj8 = obj;
                    boolean z3 = i5;
                    d02.e(xm2VarN2, null, null, chVar, null, null, false, (ma1) obj2, e70Var3, 24576, 238);
                    e70 e70Var4 = e70Var3;
                    if (LiveSupportScreen$lambda$402(tp2VarF2)) {
                        z = true;
                        str = "; must be greater than zero";
                        ygVar = ygVar2;
                        ka1Var = ka1Var4;
                        vcVar = vcVar7;
                        vcVar2 = vcVar8;
                        vcVar3 = vcVar9;
                        vcVar4 = vcVar10;
                        uoVar = uoVar2;
                        um2Var = um2Var2;
                        e70Var4.Y(357248362);
                        e70Var = e70Var4;
                    } else {
                        e70Var4.Y(547636722);
                        xm2 xm2VarN3 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 10.0f, 7);
                        ao3 ao3VarA2 = zn3.a(ygVar2, uoVar2, e70Var4, 48);
                        int i9 = e70Var4.P;
                        h43 h43VarN4 = e70Var4.n();
                        xm2 xm2VarA4 = dk2.A(e70Var4, xm2VarN3);
                        e70Var4.c0();
                        if (e70Var4.O) {
                            ka1Var3 = ka1Var4;
                            e70Var4.m(ka1Var3);
                        } else {
                            ka1Var3 = ka1Var4;
                            e70Var4.l0();
                        }
                        rd2.L(e70Var4, vcVar7, ao3VarA2);
                        rd2.L(e70Var4, vcVar8, h43VarN4);
                        if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i9))) {
                            vcVar6 = vcVar9;
                            be.p(i9, e70Var4, i9, vcVar6);
                        } else {
                            vcVar6 = vcVar9;
                        }
                        rd2.L(e70Var4, vcVar10, xm2VarA4);
                        ka1Var = ka1Var3;
                        ygVar = ygVar2;
                        vcVar = vcVar7;
                        vcVar2 = vcVar8;
                        vcVar3 = vcVar6;
                        vcVar4 = vcVar10;
                        uoVar = uoVar2;
                        ja3.a(androidx.compose.foundation.layout.d.k(um2Var2, 16.0f), ColorKt.getElectricBlue(), 0.0f, 0L, 0, e70Var4, 54, 28);
                        tb2.b(e70Var4, androidx.compose.foundation.layout.d.n(um2Var2, 10.0f));
                        str = "; must be greater than zero";
                        z = true;
                        um2Var = um2Var2;
                        hb4.b("المساعد الذكي أبو نجيب يحلل ويفكر بعمق الآن...", null, ColorKt.getElectricBlue(), vk4.r(11), j71.d, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 200070, 0, 131026);
                        e70 e70Var5 = e70Var4;
                        e70Var5.r(true);
                        e70Var = e70Var5;
                    }
                    e70Var.r(z3);
                    um2 um2Var3 = um2Var;
                    xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var3, 1.0f);
                    ao3 ao3VarA3 = zn3.a(ygVar, uoVar, e70Var, 48);
                    i6 = e70Var.P;
                    h43 h43VarN5 = e70Var.n();
                    xm2 xm2VarA5 = dk2.A(e70Var, xm2VarD);
                    e70Var.c0();
                    if (e70Var.O) {
                        ka1Var2 = ka1Var;
                        e70Var.l0();
                    } else {
                        ka1Var2 = ka1Var;
                        e70Var.m(ka1Var2);
                    }
                    vc vcVar11 = vcVar;
                    rd2.L(e70Var, vcVar11, ao3VarA3);
                    vc vcVar12 = vcVar2;
                    rd2.L(e70Var, vcVar12, h43VarN5);
                    if (e70Var.O && rp1.l(e70Var.N(), Integer.valueOf(i6))) {
                        vcVar5 = vcVar3;
                    } else {
                        vcVar5 = vcVar3;
                        be.p(i6, e70Var, i6, vcVar5);
                    }
                    vc vcVar13 = vcVar4;
                    rd2.L(e70Var, vcVar13, xm2VarA5);
                    String strLiveSupportScreen$lambda$404 = LiveSupportScreen$lambda$404(tp2Var3);
                    vc vcVar14 = vcVar5;
                    e70 e70Var6 = e70Var;
                    ka1 ka1Var5 = ka1Var2;
                    m94 m94VarP = qq1.p(j2, j2, a9.b(522066492), a9.b(236853820), 0L, ColorKt.getElectricBlue(), ColorKt.getGlassBorder(), e70Var6, 2147477452);
                    vn3 vn3VarB = wn3.b(18.0f);
                    if (1.0f > 0.0d) {
                        defpackage.c.w(be.j("invalid weight ", 1.0f, str));
                        return;
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z);
                    Object objN4 = e70Var6.N();
                    if (objN4 == obj8) {
                        tp2Var2 = tp2Var3;
                        Object ekVar = new ek(i8, tp2Var2);
                        e70Var6.i0(ekVar);
                        obj3 = ekVar;
                    } else {
                        tp2Var2 = tp2Var3;
                        obj3 = objN4;
                    }
                    tp2 tp2Var6 = tp2Var2;
                    az2.a(strLiveSupportScreen$lambda$404, (ma1) obj3, layoutWeightElement, false, null, null, ComposableSingletons$DrawerScreensKt.INSTANCE.m88getLambda$664173884$app(), null, null, null, null, null, null, false, 0, 0, vn3VarB, m94VarP, e70Var6, 12582960, 0, 2097016);
                    e70 e70Var7 = e70Var6;
                    tb2.b(e70Var7, androidx.compose.foundation.layout.d.n(um2Var3, 10.0f));
                    xm2 xm2VarA6 = androidx.compose.foundation.a.a(androidx.compose.foundation.layout.d.k(um2Var3, 44.0f), new a92(x20.c0(new c30(ColorKt.getBrightViolet()), new c30(ColorKt.getVibrantMagenta())), null, ka2.a(0.0f, 0.0f), ka2.a(Float.POSITIVE_INFINITY, 0.0f)), vn3Var, 4);
                    appViewModel2 = appViewModel;
                    boolean zI = e70Var7.i(appViewModel2);
                    Object objN5 = e70Var7.N();
                    if (zI || objN5 == obj8) {
                        z2 = false;
                        Object ss0Var = new ss0(false ? 1 : 0, tp2Var6, appViewModel2);
                        e70Var7.i0(ss0Var);
                        obj4 = ss0Var;
                    } else {
                        z2 = false;
                        obj4 = objN5;
                    }
                    xm2 xm2VarA7 = androidx.compose.ui.platform.a.a(androidx.compose.foundation.a.f(xm2VarA6, z2, null, (ka1) obj4, 7), "send_chat_button");
                    hk2 hk2VarD = cq.d(x74.o, z2);
                    int i10 = e70Var7.P;
                    h43 h43VarN6 = e70Var7.n();
                    xm2 xm2VarA8 = dk2.A(e70Var7, xm2VarA7);
                    e70Var7.c0();
                    if (e70Var7.O) {
                        e70Var7.m(ka1Var5);
                    } else {
                        e70Var7.l0();
                    }
                    rd2.L(e70Var7, vcVar11, hk2VarD);
                    rd2.L(e70Var7, vcVar12, h43VarN6);
                    if (e70Var7.O || !rp1.l(e70Var7.N(), Integer.valueOf(i10))) {
                        be.p(i10, e70Var7, i10, vcVar14);
                    }
                    rd2.L(e70Var7, vcVar13, xm2VarA8);
                    nj1.a(q92.s(), null, androidx.compose.foundation.layout.d.k(um2Var3, 18.0f), j2, e70Var7, 3504, 0);
                    be.r(e70Var7, true, true, true);
                    e70Var2 = e70Var7;
                }
                i5 = 0;
                Object rs0Var = new rs0(tp2Var5, tp2Var4, i5);
                e70Var3.i0(rs0Var);
                obj2 = rs0Var;
                Object obj82 = obj;
                boolean z32 = i5;
                d02.e(xm2VarN2, null, null, chVar, null, null, false, (ma1) obj2, e70Var3, 24576, 238);
                e70 e70Var42 = e70Var3;
                if (LiveSupportScreen$lambda$402(tp2VarF2)) {
                }
                e70Var.r(z32);
                um2 um2Var32 = um2Var;
                xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var32, 1.0f);
                ao3 ao3VarA32 = zn3.a(ygVar, uoVar, e70Var, 48);
                i6 = e70Var.P;
                h43 h43VarN52 = e70Var.n();
                xm2 xm2VarA52 = dk2.A(e70Var, xm2VarD2);
                e70Var.c0();
                if (e70Var.O) {
                }
                vc vcVar112 = vcVar;
                rd2.L(e70Var, vcVar112, ao3VarA32);
                vc vcVar122 = vcVar2;
                rd2.L(e70Var, vcVar122, h43VarN52);
                if (e70Var.O) {
                    vcVar5 = vcVar3;
                    be.p(i6, e70Var, i6, vcVar5);
                    vc vcVar132 = vcVar4;
                    rd2.L(e70Var, vcVar132, xm2VarA52);
                    String strLiveSupportScreen$lambda$4042 = LiveSupportScreen$lambda$404(tp2Var3);
                    vc vcVar142 = vcVar5;
                    e70 e70Var62 = e70Var;
                    ka1 ka1Var52 = ka1Var2;
                    m94 m94VarP2 = qq1.p(j2, j2, a9.b(522066492), a9.b(236853820), 0L, ColorKt.getElectricBlue(), ColorKt.getGlassBorder(), e70Var62, 2147477452);
                    vn3 vn3VarB2 = wn3.b(18.0f);
                    if (1.0f > 0.0d) {
                    }
                }
            }
            be.p(i7, e70Var3, i7, vcVar9);
            vc vcVar102 = r60.c;
            rd2.L(e70Var3, vcVar102, xm2VarA);
            uo uoVar22 = x74.u;
            um2 um2Var22 = um2.a;
            xm2 xm2VarN4 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var22, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7);
            yg ygVar22 = d02.a;
            ao3 ao3VarA4 = zn3.a(ygVar22, uoVar22, e70Var3, 48);
            i3 = e70Var3.P;
            h43 h43VarN22 = e70Var3.n();
            xm2 xm2VarA22 = dk2.A(e70Var3, xm2VarN4);
            e70Var3.c0();
            if (e70Var3.O) {
            }
            rd2.L(e70Var3, vcVar7, ao3VarA4);
            rd2.L(e70Var3, vcVar8, h43VarN22);
            if (!e70Var3.O) {
                be.p(i3, e70Var3, i3, vcVar9);
                rd2.L(e70Var3, vcVar102, xm2VarA22);
                xm2 xm2VarK2 = androidx.compose.foundation.layout.d.k(um2Var22, 10.0f);
                long j3 = c30.f;
                vn3 vn3Var2 = wn3.a;
                cq.a(androidx.compose.foundation.a.b(xm2VarK2, j3, vn3Var2), e70Var3, 0);
                tb2.b(e70Var3, androidx.compose.foundation.layout.d.n(um2Var22, 8.0f));
                w30 w30VarA22 = u30.a(zgVar, toVar, e70Var3, 0);
                i4 = e70Var3.P;
                h43 h43VarN32 = e70Var3.n();
                xm2 xm2VarA32 = dk2.A(e70Var3, um2Var22);
                e70Var3.c0();
                if (e70Var3.O) {
                }
                rd2.L(e70Var3, vcVar7, w30VarA22);
                rd2.L(e70Var3, vcVar8, h43VarN32);
                if (!e70Var3.O) {
                    be.p(i4, e70Var3, i4, vcVar9);
                    rd2.L(e70Var3, vcVar102, xm2VarA32);
                    long j22 = c30.d;
                    tp2 tp2Var52 = tp2Var;
                    hb4.b("الدعم المباشر ومساعد الذكاء الاصطناعي", null, j22, vk4.r(16), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var3, 200070, 0, 131026);
                    int i82 = 11;
                    hb4.b("المساعد الذكي 'أبو نجيب' جاهز لحل استفساراتك بالتفكير العميق", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var3, 3462, 0, 131058);
                    e70Var3.r(true);
                    e70Var3.r(true);
                    if (1.0f > 0.0d) {
                    }
                }
            }
        }
        jg3 jg3VarV = e70Var2.v();
        if (jg3VarV != null) {
            jg3VarV.d = new ds0(i, 3, appViewModel2);
        }
    }

    private static final List<ChatMessage> LiveSupportScreen$lambda$401(k24 k24Var) {
        return (List) k24Var.getValue();
    }

    private static final boolean LiveSupportScreen$lambda$402(k24 k24Var) {
        return ((Boolean) k24Var.getValue()).booleanValue();
    }

    private static final String LiveSupportScreen$lambda$404(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LiveSupportScreen$lambda$407(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LiveSupportScreen$lambda$429$lambda$421$lambda$420(k24 k24Var, tp2 tp2Var, a72 a72Var) {
        a72Var.getClass();
        List<ChatMessage> listLiveSupportScreen$lambda$401 = LiveSupportScreen$lambda$401(k24Var);
        t62 t62Var = (t62) a72Var;
        t62Var.R(listLiveSupportScreen$lambda$401.size(), null, new DrawerScreensKt$LiveSupportScreen$lambda$429$lambda$421$lambda$420$$inlined$items$default$3(DrawerScreensKt$LiveSupportScreen$lambda$429$lambda$421$lambda$420$$inlined$items$default$1.INSTANCE, listLiveSupportScreen$lambda$401), new v50(true, -632812321, new DrawerScreensKt$LiveSupportScreen$lambda$429$lambda$421$lambda$420$$inlined$items$default$4(listLiveSupportScreen$lambda$401, tp2Var)));
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LiveSupportScreen$lambda$429$lambda$428$lambda$424$lambda$423(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LiveSupportScreen$lambda$429$lambda$428$lambda$426$lambda$425(AppViewModel appViewModel, tp2 tp2Var) {
        boolean zD0 = z34.d0(LiveSupportScreen$lambda$404(tp2Var));
        ti4 ti4Var = ti4.a;
        if (zD0) {
            return ti4Var;
        }
        appViewModel.sendChatMessage(LiveSupportScreen$lambda$404(tp2Var));
        tp2Var.setValue("");
        return ti4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 LiveSupportScreen$lambda$430(AppViewModel appViewModel, int i, x60 x60Var, int i2) {
        LiveSupportScreen(appViewModel, x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: PayPanel-KTwxG1Y, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m167PayPanelKTwxG1Y(final long j, xm2 xm2Var, final cb1 cb1Var, x60 x60Var, final int i, final int i2) {
        int i3;
        xm2 xm2Var2;
        int i4;
        vc vcVar;
        int i5;
        jg3 jg3VarV;
        e70 e70Var = (e70) x60Var;
        e70Var.a0(112311394);
        if ((i & 6) == 0) {
            i3 = (e70Var.f(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                xm2Var2 = xm2Var;
                i3 |= e70Var.g(xm2Var2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i3 |= e70Var.i(cb1Var) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
            }
            if ((i3 & 147) == 146 || !e70Var.E()) {
                um2 um2Var = um2.a;
                if (i6 != 0) {
                    xm2Var2 = um2Var;
                }
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(iy.i(androidx.compose.foundation.a.a(xm2Var2, ah.v(x20.c0(new c30(a9.c(3425377126L)), new c30(a9.c(3423997758L))), 0.0f, 0.0f, 14), wn3.b(26.0f), 4), 1.2f, ah.r(x20.c0(new c30(c30.c(0.65f, j)), new c30(a9.b(1723309311)), new c30(c30.c(0.35f, j))), 0L, 0L, 14), wn3.b(26.0f)), 16.0f);
                hk2 hk2VarD = cq.d(x74.d, false);
                i4 = e70Var.P;
                h43 h43VarN = e70Var.n();
                xm2 xm2VarA = dk2.A(e70Var, xm2VarJ);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                vc vcVar2 = r60.e;
                rd2.L(e70Var, vcVar2, hk2VarD);
                vc vcVar3 = r60.d;
                rd2.L(e70Var, vcVar3, h43VarN);
                vcVar = r60.f;
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var, i4, vcVar);
                }
                vc vcVar4 = r60.c;
                rd2.L(e70Var, vcVar4, xm2VarA);
                w30 w30VarA = u30.a(d02.c, x74.w, e70Var, 0);
                i5 = e70Var.P;
                h43 h43VarN2 = e70Var.n();
                xm2 xm2VarA2 = dk2.A(e70Var, um2Var);
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                rd2.L(e70Var, vcVar2, w30VarA);
                rd2.L(e70Var, vcVar3, h43VarN2);
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var, i5, vcVar);
                }
                rd2.L(e70Var, vcVar4, xm2VarA2);
                cb1Var.invoke(y30.a, e70Var, Integer.valueOf(((i3 >> 3) & 112) | 6));
                e70Var.r(true);
                e70Var.r(true);
            } else {
                e70Var.S();
            }
            final xm2 xm2Var3 = xm2Var2;
            jg3VarV = e70Var.v();
            if (jg3VarV == null) {
                jg3VarV.d = new ab1() { // from class: bt0
                    @Override // defpackage.ab1
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return DrawerScreensKt.PayPanel_KTwxG1Y$lambda$232(j, xm2Var3, cb1Var, i, i2, (x60) obj, iIntValue);
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        xm2Var2 = xm2Var;
        if ((i & 384) == 0) {
        }
        if ((i3 & 147) == 146) {
            um2 um2Var2 = um2.a;
            if (i6 != 0) {
            }
            xm2 xm2VarJ2 = androidx.compose.foundation.layout.a.j(iy.i(androidx.compose.foundation.a.a(xm2Var2, ah.v(x20.c0(new c30(a9.c(3425377126L)), new c30(a9.c(3423997758L))), 0.0f, 0.0f, 14), wn3.b(26.0f), 4), 1.2f, ah.r(x20.c0(new c30(c30.c(0.65f, j)), new c30(a9.b(1723309311)), new c30(c30.c(0.35f, j))), 0L, 0L, 14), wn3.b(26.0f)), 16.0f);
            hk2 hk2VarD2 = cq.d(x74.d, false);
            i4 = e70Var.P;
            h43 h43VarN3 = e70Var.n();
            xm2 xm2VarA3 = dk2.A(e70Var, xm2VarJ2);
            s60.h.getClass();
            s70 s70Var2 = r60.b;
            e70Var.c0();
            if (e70Var.O) {
            }
            vc vcVar22 = r60.e;
            rd2.L(e70Var, vcVar22, hk2VarD2);
            vc vcVar32 = r60.d;
            rd2.L(e70Var, vcVar32, h43VarN3);
            vcVar = r60.f;
            if (!e70Var.O) {
                be.p(i4, e70Var, i4, vcVar);
                vc vcVar42 = r60.c;
                rd2.L(e70Var, vcVar42, xm2VarA3);
                w30 w30VarA2 = u30.a(d02.c, x74.w, e70Var, 0);
                i5 = e70Var.P;
                h43 h43VarN22 = e70Var.n();
                xm2 xm2VarA22 = dk2.A(e70Var, um2Var2);
                e70Var.c0();
                if (e70Var.O) {
                }
                rd2.L(e70Var, vcVar22, w30VarA2);
                rd2.L(e70Var, vcVar32, h43VarN22);
                if (!e70Var.O) {
                    be.p(i5, e70Var, i5, vcVar);
                    rd2.L(e70Var, vcVar42, xm2VarA22);
                    cb1Var.invoke(y30.a, e70Var, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    e70Var.r(true);
                    e70Var.r(true);
                }
            }
        }
        final xm2 xm2Var32 = xm2Var2;
        jg3VarV = e70Var.v();
        if (jg3VarV == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PayPanel_KTwxG1Y$lambda$232(long j, xm2 xm2Var, cb1 cb1Var, int i, int i2, x60 x60Var, int i3) {
        m167PayPanelKTwxG1Y(j, xm2Var, cb1Var, x60Var, ka2.T(i | 1), i2);
        return ti4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x09e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x07ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProfileScreen(AppViewModel appViewModel, x60 x60Var, int i) {
        a92 a92Var;
        int i2;
        df4 df4Var;
        tp2 tp2Var;
        ti4 ti4Var;
        float f;
        int i3;
        e70 e70Var;
        int i4;
        tp2 tp2Var2;
        Object objN;
        AppViewModel appViewModel2;
        e70 e70Var2;
        List list;
        int i5;
        Object obj;
        gd3 gd3Var;
        ah ahVar;
        int i6;
        gd3 gd3Var2 = gd3.x;
        appViewModel.getClass();
        e70 e70Var3 = (e70) x60Var;
        e70Var3.a0(495088424);
        if ((((i & 6) == 0 ? i | (e70Var3.i(appViewModel) ? 4 : 2) : i) & 3) == 2 && e70Var3.E()) {
            e70Var3.S();
            e70Var2 = e70Var3;
            appViewModel2 = appViewModel;
            i5 = 1;
        } else {
            final tp2 tp2VarF = vk4.f(appViewModel.getUserProfile(), e70Var3);
            int vipLevel = ProfileScreen$lambda$34(tp2VarF).getVipLevel();
            Object objN2 = e70Var3.N();
            ah ahVar2 = v60.a;
            if (objN2 == ahVar2) {
                objN2 = q92.u(Boolean.FALSE, gd3Var2);
                e70Var3.i0(objN2);
            }
            tp2 tp2Var3 = (tp2) objN2;
            boolean zI = e70Var3.i(appViewModel);
            Object objN3 = e70Var3.N();
            if (zI || objN3 == ahVar2) {
                objN3 = new DrawerScreensKt$ProfileScreen$1$1(appViewModel, null);
                e70Var3.i0(objN3);
            }
            ti4 ti4Var2 = ti4.a;
            qh4.g(e70Var3, (ab1) objN3, ti4Var2);
            switch (vipLevel) {
                case 0:
                    a92Var = new a92(x20.c0(new c30(ColorKt.getDeepNavyPurple()), new c30(ColorKt.getDeepNavyPurple())), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                    break;
                case 1:
                    a92Var = new a92(x20.c0(new c30(ColorKt.getDeepNavyPurple()), new c30(a9.c(4281081365L)), new c30(ColorKt.getDeepNavyPurple())), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                    break;
                case 2:
                    a92Var = new a92(x20.c0(new c30(ColorKt.getDeepNavyPurple()), new c30(a9.c(4280230958L)), new c30(ColorKt.getDeepNavyPurple())), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                    break;
                case 3:
                    a92Var = new a92(x20.c0(new c30(ColorKt.getDeepNavyPurple()), new c30(a9.c(4281213970L)), new c30(ColorKt.getDeepNavyPurple())), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                    break;
                case 4:
                    a92Var = new a92(x20.c0(new c30(ColorKt.getDeepNavyPurple()), new c30(a9.c(4279245614L)), new c30(ColorKt.getDeepNavyPurple())), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                    break;
                case 5:
                    a92Var = new a92(x20.c0(new c30(ColorKt.getDeepNavyPurple()), new c30(a9.c(4281208866L)), new c30(ColorKt.getDeepNavyPurple())), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                    break;
                case 6:
                    a92Var = new a92(x20.c0(new c30(ColorKt.getDeepNavyPurple()), new c30(a9.c(4279250462L)), new c30(ColorKt.getDeepNavyPurple())), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                    break;
                default:
                    a92Var = new a92(x20.c0(new c30(ColorKt.getDeepNavyPurple()), new c30(a9.c(4281208848L)), new c30(ColorKt.getDeepNavyPurple())), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                    break;
            }
            a92 a92Var2 = a92Var;
            switch (vipLevel) {
                case 0:
                    i2 = 579558646;
                    df4Var = new df4(new c30(a9.b(579558646)), new c30(a9.c(4287323382L)), new c30(a9.c(4290807036L)));
                    break;
                case 1:
                    i2 = 579558646;
                    df4Var = new df4(new c30(a9.b(583892786)), new c30(a9.c(4291657522L)), new c30(a9.c(4293306485L)));
                    break;
                case 2:
                    i2 = 579558646;
                    df4Var = new df4(new c30(a9.b(583057600)), new c30(a9.c(4290822336L)), new c30(a9.c(4294967295L)));
                    break;
                case 3:
                    i2 = 579558646;
                    df4Var = new df4(new c30(a9.b(1040176896)), new c30(a9.c(4294956800L)), new c30(a9.c(4294959206L)));
                    break;
                case 4:
                    i2 = 579558646;
                    df4Var = new df4(new c30(a9.b(1023439615)), new c30(a9.c(4278241023L)), new c30(a9.c(4288275967L)));
                    break;
                case 5:
                    i2 = 579558646;
                    df4Var = new df4(new c30(a9.b(1040121983)), new c30(a9.c(4294901887L)), new c30(a9.c(4294934719L)));
                    break;
                case 6:
                    i2 = 579558646;
                    df4Var = new df4(new c30(a9.b(1023475558)), new c30(a9.c(4278255462L)), new c30(a9.c(4286644147L)));
                    break;
                default:
                    i2 = 579558646;
                    df4Var = new df4(new c30(a9.b(1040134963)), new c30(a9.c(4294914867L)), new c30(a9.c(4294941081L)));
                    break;
            }
            final df4 df4Var2 = df4Var;
            tp2 tp2VarF2 = vk4.f(appViewModel.getUserRequests(), e70Var3);
            boolean zG = e70Var3.g(ProfileScreen$lambda$39(tp2VarF2)) | e70Var3.g(ProfileScreen$lambda$34(tp2VarF).getEmail());
            Object objN4 = e70Var3.N();
            if (zG || objN4 == ahVar2) {
                List<UserRequest> listProfileScreen$lambda$39 = ProfileScreen$lambda$39(tp2VarF2);
                ArrayList arrayList = new ArrayList();
                Iterator it = listProfileScreen$lambda$39.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    UserRequest userRequest = (UserRequest) next;
                    Iterator it2 = it;
                    if (g44.I(userRequest.getUserEmail(), ProfileScreen$lambda$34(tp2VarF).getEmail(), true) && !g44.I(userRequest.getRequestType(), "RECHARGE", true) && !z34.S(userRequest.getRequestType(), "شحن", true)) {
                        arrayList.add(next);
                    }
                    it = it2;
                }
                ArrayList arrayList2 = new ArrayList(w20.t1(5, w20.s1(new Comparator() { // from class: com.example.ui.screens.DrawerScreensKt$ProfileScreen$lambda$42$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return b31.V(((UserRequest) t2).getTimestamp(), ((UserRequest) t).getTimestamp());
                    }
                }, arrayList)));
                int i7 = 1574;
                qh0 qh0Var = null;
                String str = null;
                String str2 = null;
                boolean z = false;
                String str3 = null;
                String str4 = null;
                tp2Var = tp2Var3;
                List listC0 = x20.c0(new UserRequest("sim-1", str, str2, "SMM_ORDER", 3.0d, z, "COMPLETED", "2026-07-09 18:30:12", "متابعين انستغرام حقيقي - 1000 متابع", str3, str4, i7, qh0Var), new UserRequest("sim-2", str, str2, "ACTIVATION", 1.2d, z, "COMPLETED", "2026-07-08 14:15:22", "تفعيل رقم تليجرام وهمي بولندي", str3, str4, i7, qh0Var), new UserRequest("sim-3", str, str2, "SMM_ORDER", 2.5d, z, "COMPLETED", "2026-07-06 20:45:10", "زيادة تفاعل تيك توك - 5000 لايك", str3, str4, i7, qh0Var), new UserRequest("sim-4", str, str2, "COMPETITION", 1.0d, z, "COMPLETED", "2026-07-05 11:00:00", "بطاقة اشتراك صندوق الحظ الذهبي", str3, str4, i7, qh0Var), new UserRequest("sim-5", str, str2, "BANNING", 15.0d, z, "COMPLETED", "2026-07-03 09:12:05", "طلب باند حساب تيك توك مخالف للسياسة", str3, str4, i7, qh0Var));
                for (int i8 = 0; arrayList2.size() < 5 && i8 < listC0.size(); i8++) {
                    arrayList2.add(listC0.get(i8));
                }
                objN4 = w20.t1(5, arrayList2);
                e70Var3.i0(objN4);
            } else {
                tp2Var = tp2Var3;
            }
            List list2 = (List) objN4;
            xm2 xm2VarM = androidx.compose.foundation.layout.a.m(ka2.V(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.d.c, a92Var2, null, 6), ka2.G(e70Var3)), 16.0f, 24.0f, 16.0f, 100.0f);
            w30 w30VarA = u30.a(d02.c, x74.x, e70Var3, 48);
            int i9 = e70Var3.P;
            h43 h43VarN = e70Var3.n();
            xm2 xm2VarA = dk2.A(e70Var3, xm2VarM);
            s60.h.getClass();
            s70 s70Var = r60.b;
            e70Var3.c0();
            if (e70Var3.O) {
                e70Var3.m(s70Var);
            } else {
                e70Var3.l0();
            }
            vc vcVar = r60.e;
            rd2.L(e70Var3, vcVar, w30VarA);
            vc vcVar2 = r60.d;
            rd2.L(e70Var3, vcVar2, h43VarN);
            vc vcVar3 = r60.f;
            if (e70Var3.O) {
                ti4Var = ti4Var2;
            } else {
                ti4Var = ti4Var2;
                if (!rp1.l(e70Var3.N(), Integer.valueOf(i9))) {
                }
                vc vcVar4 = r60.c;
                rd2.L(e70Var3, vcVar4, xm2VarA);
                m168VipAvatarTN_CM5M(ProfileScreen$lambda$34(tp2VarF).getAvatar(), vipLevel, 140.0f, null, true, e70Var3, 24960, 8);
                um2 um2Var = um2.a;
                tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                um2 um2Var2 = um2Var;
                m169VipNameTextciMquBY(ProfileScreen$lambda$34(tp2VarF).getName(), vipLevel, vk4.r(24), null, j71.n, 0, 0, true, false, e70Var3, 12607872, 360);
                tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var2, 6.0f));
                if (vipLevel < 1) {
                    e70Var3.Y(1143888754);
                    f = 12.0f;
                    s64.a(null, wn3.b(12.0f), a9.b(522034160), 0L, 0.0f, tg0.J(1.0f, a9.b(1713216496)), rp1.P(-921783556, new gs0(vipLevel, 0), e70Var3), e70Var3, 14156160, 57);
                    e70Var3.r(false);
                    i3 = vipLevel;
                    e70Var = e70Var3;
                } else {
                    f = 12.0f;
                    e70Var3.Y(1144724731);
                    i3 = vipLevel;
                    s64.a(null, wn3.b(12.0f), a9.b(445340918), 0L, 0.0f, tg0.J(1.0f, a9.b(1149983990)), ComposableSingletons$DrawerScreensKt.INSTANCE.getLambda$833621331$app(), e70Var3, 14156160, 57);
                    e70Var = e70Var3;
                    e70Var.r(false);
                }
                tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var2, f));
                xm2 xm2VarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 2.0f, 6.0f);
                ao3 ao3VarA = zn3.a(new ch(f, true, vc.r), x74.t, e70Var, 6);
                i4 = e70Var.P;
                h43 h43VarN2 = e70Var.n();
                xm2 xm2VarA2 = dk2.A(e70Var, xm2VarK);
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                rd2.L(e70Var, vcVar, ao3VarA);
                rd2.L(e70Var, vcVar2, h43VarN2);
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var, i4, vcVar3);
                }
                rd2.L(e70Var, vcVar4, xm2VarA2);
                co3 co3Var = co3.a;
                e70 e70Var4 = e70Var;
                s64.a(co3Var.b(1.0f, true), wn3.b(16.0f), a9.b(452984831), 0L, 0.0f, tg0.J(1.0f, ColorKt.getGlassBorder()), rp1.P(1875432403, new i7(df4Var2, 3), e70Var), e70Var4, 14156160, 56);
                xm2 xm2VarB = co3Var.b(1.0f, true);
                vn3 vn3VarB = wn3.b(16.0f);
                long jB = a9.b(452984831);
                xp xpVarJ = tg0.J(1.0f, ColorKt.getGlassBorder());
                ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt = ComposableSingletons$DrawerScreensKt.INSTANCE;
                s64.a(xm2VarB, vn3VarB, jB, 0L, 0.0f, xpVarJ, composableSingletons$DrawerScreensKt.m91getLambda$951841476$app(), e70Var4, 14156160, 56);
                s00.t(e70Var, true, um2Var2, 14.0f, e70Var);
                tp2Var2 = tp2Var;
                ti4 ti4Var3 = ti4Var;
                final int i10 = i3;
                final k24 k24VarB = ed.b(ProfileScreen$lambda$34(tp2VarF).getProgressToNextVip(), d02.X(800, 2, mu0.a), "profile_vip_progress", e70Var, 3072, 20);
                VipGlassPanel(i10, androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), rp1.P(416085002, new cb1() { // from class: hs0
                    @Override // defpackage.cb1
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        int iIntValue = ((Integer) obj4).intValue();
                        return DrawerScreensKt.ProfileScreen$lambda$134$lambda$65(df4Var2, tp2VarF, i10, k24VarB, (x30) obj2, (x60) obj3, iIntValue);
                    }
                }, e70Var), e70Var, 432, 0);
                tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var2, 16.0f));
                ex exVarI = sv3.i(a9.b(i2), e70Var, 6);
                xm2 xm2VarJ = cd2.J(iy.i(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 1.0f, new a92(x20.c0(new c30(ColorKt.getBrightViolet()), new c30(ColorKt.getElectricBlue())), null, ka2.a(0.0f, 0.0f), ka2.a(Float.POSITIVE_INFINITY, 0.0f)), wn3.b(16.0f)), 8.0f, wn3.b(16.0f), false, ColorKt.getBrightViolet(), ColorKt.getElectricBlue());
                objN = e70Var.N();
                if (objN == ahVar2) {
                    objN = new ak(9, tp2Var2);
                    e70Var.i0(objN);
                }
                e70 e70Var5 = e70Var;
                qh4.a(GlassmorphismKt.m60bounceClickableT042LqI(xm2VarJ, 0.96f, 0L, false, (ka1) objN, e70Var5, 24624, 6), wn3.b(16.0f), exVarI, null, null, composableSingletons$DrawerScreensKt.getLambda$794409536$app(), e70Var5, 196608, 24);
                if (ProfileScreen$lambda$36(tp2Var2)) {
                    appViewModel2 = appViewModel;
                    e70Var2 = e70Var5;
                    list = list2;
                    e70Var2.Y(1103859632);
                    e70Var2.r(false);
                } else {
                    e70Var5.Y(1162219023);
                    boolean zI2 = e70Var5.i(appViewModel);
                    Object objN5 = e70Var5.N();
                    if (zI2 || objN5 == ahVar2) {
                        obj = null;
                        objN5 = new DrawerScreensKt$ProfileScreen$2$5$1(appViewModel, null);
                        e70Var5.i0(objN5);
                    } else {
                        obj = null;
                    }
                    qh4.g(e70Var5, (ab1) objN5, ti4Var3);
                    tp2 tp2VarF3 = vk4.f(appViewModel.getVaultItems(), e70Var5);
                    tp2 tp2VarF4 = vk4.f(appViewModel.getIsVaultLoading(), e70Var5);
                    tp2 tp2VarF5 = vk4.f(appViewModel.getVaultError(), e70Var5);
                    Object objN6 = e70Var5.N();
                    if (objN6 == ahVar2) {
                        gd3Var = gd3Var2;
                        objN6 = q92.u("all", gd3Var);
                        e70Var5.i0(objN6);
                    } else {
                        gd3Var = gd3Var2;
                    }
                    tp2 tp2Var4 = (tp2) objN6;
                    boolean zG2 = e70Var5.g(ProfileScreen$lambda$134$lambda$69(tp2VarF3)) | e70Var5.g(ProfileScreen$lambda$134$lambda$73(tp2Var4));
                    Object objN7 = e70Var5.N();
                    if (zG2 || objN7 == ahVar2) {
                        if (rp1.l(ProfileScreen$lambda$134$lambda$73(tp2Var4), "all")) {
                            objN7 = ProfileScreen$lambda$134$lambda$69(tp2VarF3);
                        } else {
                            List<VaultItem> listProfileScreen$lambda$134$lambda$69 = ProfileScreen$lambda$134$lambda$69(tp2VarF3);
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : listProfileScreen$lambda$134$lambda$69) {
                                if (rp1.l(((VaultItem) obj2).getType(), ProfileScreen$lambda$134$lambda$73(tp2Var4))) {
                                    arrayList3.add(obj2);
                                }
                            }
                            objN7 = arrayList3;
                        }
                        e70Var5.i0(objN7);
                    }
                    List list3 = (List) objN7;
                    Object objN8 = e70Var5.N();
                    if (objN8 == ahVar2) {
                        objN8 = q92.u(obj, gd3Var);
                        e70Var5.i0(objN8);
                    }
                    tp2 tp2Var5 = (tp2) objN8;
                    Object objN9 = e70Var5.N();
                    if (objN9 == ahVar2) {
                        objN9 = q92.u(obj, gd3Var);
                        e70Var5.i0(objN9);
                    }
                    tp2 tp2Var6 = (tp2) objN9;
                    Context context = (Context) e70Var5.l(AndroidCompositionLocals_androidKt.b);
                    v10 v10Var = (v10) e70Var5.l(t70.d);
                    dk4 dk4Var = (dk4) e70Var5.l(t70.p);
                    Object objN10 = e70Var5.N();
                    if (objN10 == ahVar2) {
                        objN10 = new ak(10, tp2Var2);
                        e70Var5.i0(objN10);
                    }
                    list = list2;
                    is0 is0Var = new is0(list3, v10Var, context, dk4Var, appViewModel, tp2VarF4, tp2Var2, tp2Var4, tp2VarF5, tp2Var6, tp2Var5, 0);
                    appViewModel2 = appViewModel;
                    qh4.b((ka1) objN10, null, rp1.P(418980969, is0Var, e70Var5), e70Var5, 390, 2);
                    e70Var2 = e70Var5;
                    if (ProfileScreen$lambda$134$lambda$81(tp2Var6) != null) {
                        e70Var2.Y(1185633726);
                        VaultItem vaultItemProfileScreen$lambda$134$lambda$81 = ProfileScreen$lambda$134$lambda$81(tp2Var6);
                        vaultItemProfileScreen$lambda$134$lambda$81.getClass();
                        long jC = a9.c(4279637278L);
                        vn3 vn3VarB2 = wn3.b(20.0f);
                        Object objN11 = e70Var2.N();
                        if (objN11 == ahVar2) {
                            objN11 = new ak(11, tp2Var6);
                            e70Var2.i0(objN11);
                        }
                        ka1 ka1Var = (ka1) objN11;
                        v50 v50VarP = rp1.P(1610631021, new bk((Object) appViewModel2, (Object) vaultItemProfileScreen$lambda$134$lambda$81, (Object) tp2Var6, 3), e70Var2);
                        v50 v50VarP2 = rp1.P(-1085187217, new gk(5, tp2Var6), e70Var2);
                        ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt2 = ComposableSingletons$DrawerScreensKt.INSTANCE;
                        ab1 lambda$513961841$app = composableSingletons$DrawerScreensKt2.getLambda$513961841$app();
                        ab1 lambda$1313536370$app = composableSingletons$DrawerScreensKt2.getLambda$1313536370$app();
                        i6 = 1103859632;
                        ahVar = ahVar2;
                        rp1.b(ka1Var, v50VarP, null, v50VarP2, lambda$513961841$app, lambda$1313536370$app, vn3VarB2, jC, 0L, 0L, 0L, null, e70Var2, 102435894, 15892);
                    } else {
                        ahVar = ahVar2;
                        i6 = 1103859632;
                        e70Var2.Y(1103859632);
                    }
                    e70Var2.r(false);
                    if (ProfileScreen$lambda$134$lambda$78(tp2Var5) != null) {
                        e70Var2.Y(1186995215);
                        Object objN12 = e70Var2.N();
                        if (objN12 == ahVar) {
                            objN12 = new ak(12, tp2Var5);
                            e70Var2.i0(objN12);
                        }
                        qh4.b((ka1) objN12, null, rp1.P(1193477847, new gk(4, tp2Var5), e70Var2), e70Var2, 390, 2);
                    } else {
                        e70Var2.Y(i6);
                    }
                    e70Var2.r(false);
                    e70Var2.r(false);
                    um2Var2 = um2Var2;
                }
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var2, 16.0f));
                i5 = 1;
                VipGlassPanel(i10, androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), rp1.P(771322995, new gw(list, i5), e70Var2), e70Var2, 432, 0);
                e70Var2.r(true);
            }
            be.p(i9, e70Var3, i9, vcVar3);
            vc vcVar42 = r60.c;
            rd2.L(e70Var3, vcVar42, xm2VarA);
            m168VipAvatarTN_CM5M(ProfileScreen$lambda$34(tp2VarF).getAvatar(), vipLevel, 140.0f, null, true, e70Var3, 24960, 8);
            um2 um2Var3 = um2.a;
            tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var3, 16.0f));
            um2 um2Var22 = um2Var3;
            m169VipNameTextciMquBY(ProfileScreen$lambda$34(tp2VarF).getName(), vipLevel, vk4.r(24), null, j71.n, 0, 0, true, false, e70Var3, 12607872, 360);
            tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var22, 6.0f));
            if (vipLevel < 1) {
            }
            tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var22, f));
            xm2 xm2VarK2 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(um2Var22, 1.0f), 2.0f, 6.0f);
            ao3 ao3VarA2 = zn3.a(new ch(f, true, vc.r), x74.t, e70Var, 6);
            i4 = e70Var.P;
            h43 h43VarN22 = e70Var.n();
            xm2 xm2VarA22 = dk2.A(e70Var, xm2VarK2);
            e70Var.c0();
            if (e70Var.O) {
            }
            rd2.L(e70Var, vcVar, ao3VarA2);
            rd2.L(e70Var, vcVar2, h43VarN22);
            if (!e70Var.O) {
                be.p(i4, e70Var, i4, vcVar3);
                rd2.L(e70Var, vcVar42, xm2VarA22);
                co3 co3Var2 = co3.a;
                e70 e70Var42 = e70Var;
                s64.a(co3Var2.b(1.0f, true), wn3.b(16.0f), a9.b(452984831), 0L, 0.0f, tg0.J(1.0f, ColorKt.getGlassBorder()), rp1.P(1875432403, new i7(df4Var2, 3), e70Var), e70Var42, 14156160, 56);
                xm2 xm2VarB2 = co3Var2.b(1.0f, true);
                vn3 vn3VarB3 = wn3.b(16.0f);
                long jB2 = a9.b(452984831);
                xp xpVarJ2 = tg0.J(1.0f, ColorKt.getGlassBorder());
                ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt3 = ComposableSingletons$DrawerScreensKt.INSTANCE;
                s64.a(xm2VarB2, vn3VarB3, jB2, 0L, 0.0f, xpVarJ2, composableSingletons$DrawerScreensKt3.m91getLambda$951841476$app(), e70Var42, 14156160, 56);
                s00.t(e70Var, true, um2Var22, 14.0f, e70Var);
                tp2Var2 = tp2Var;
                ti4 ti4Var32 = ti4Var;
                final int i102 = i3;
                final k24 k24VarB2 = ed.b(ProfileScreen$lambda$34(tp2VarF).getProgressToNextVip(), d02.X(800, 2, mu0.a), "profile_vip_progress", e70Var, 3072, 20);
                VipGlassPanel(i102, androidx.compose.foundation.layout.d.d(um2Var22, 1.0f), rp1.P(416085002, new cb1() { // from class: hs0
                    @Override // defpackage.cb1
                    public final Object invoke(Object obj22, Object obj3, Object obj4) {
                        int iIntValue = ((Integer) obj4).intValue();
                        return DrawerScreensKt.ProfileScreen$lambda$134$lambda$65(df4Var2, tp2VarF, i102, k24VarB2, (x30) obj22, (x60) obj3, iIntValue);
                    }
                }, e70Var), e70Var, 432, 0);
                tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var22, 16.0f));
                ex exVarI2 = sv3.i(a9.b(i2), e70Var, 6);
                xm2 xm2VarJ2 = cd2.J(iy.i(androidx.compose.foundation.layout.d.d(um2Var22, 1.0f), 1.0f, new a92(x20.c0(new c30(ColorKt.getBrightViolet()), new c30(ColorKt.getElectricBlue())), null, ka2.a(0.0f, 0.0f), ka2.a(Float.POSITIVE_INFINITY, 0.0f)), wn3.b(16.0f)), 8.0f, wn3.b(16.0f), false, ColorKt.getBrightViolet(), ColorKt.getElectricBlue());
                objN = e70Var.N();
                if (objN == ahVar2) {
                }
                e70 e70Var52 = e70Var;
                qh4.a(GlassmorphismKt.m60bounceClickableT042LqI(xm2VarJ2, 0.96f, 0L, false, (ka1) objN, e70Var52, 24624, 6), wn3.b(16.0f), exVarI2, null, null, composableSingletons$DrawerScreensKt3.getLambda$794409536$app(), e70Var52, 196608, 24);
                if (ProfileScreen$lambda$36(tp2Var2)) {
                }
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var22, 16.0f));
                i5 = 1;
                VipGlassPanel(i102, androidx.compose.foundation.layout.d.d(um2Var22, 1.0f), rp1.P(771322995, new gw(list, i5), e70Var2), e70Var2, 432, 0);
                e70Var2.r(true);
            }
        }
        jg3 jg3VarV = e70Var2.v();
        if (jg3VarV != null) {
            jg3VarV.d = new ds0(i, i5, appViewModel2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$108(List list, v10 v10Var, Context context, dk4 dk4Var, AppViewModel appViewModel, k24 k24Var, tp2 tp2Var, tp2 tp2Var2, k24 k24Var2, tp2 tp2Var3, tp2 tp2Var4, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                s64.a(iy.h(qp1.w(androidx.compose.foundation.layout.d.b(androidx.compose.foundation.layout.d.d(um2.a, 1.0f), 0.85f), wn3.b(24.0f)), 1.0f, ColorKt.getGlassBorderAccent(), wn3.b(24.0f)), null, a9.c(4279045653L), 0L, 0.0f, null, rp1.P(-1067121298, new is0(list, v10Var, context, dk4Var, appViewModel, k24Var, tp2Var, tp2Var2, k24Var2, tp2Var3, tp2Var4, 1), x60Var), x60Var, 12583296, 122);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$108$lambda$107(final List list, final v10 v10Var, final Context context, final dk4 dk4Var, final AppViewModel appViewModel, k24 k24Var, tp2 tp2Var, tp2 tp2Var2, k24 k24Var2, final tp2 tp2Var3, final tp2 tp2Var4, x60 x60Var, int i) {
        boolean z;
        boolean z2;
        to toVar = x74.x;
        vc vcVar = vc.r;
        vo voVar = x74.o;
        zg zgVar = d02.c;
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.c, 16.0f);
                w30 w30VarA = u30.a(zgVar, x74.w, x60Var, 0);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(e70Var2, xm2VarJ);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                vc vcVar2 = r60.e;
                rd2.L(e70Var2, vcVar2, w30VarA);
                vc vcVar3 = r60.d;
                rd2.L(e70Var2, vcVar3, h43VarN);
                vc vcVar4 = r60.f;
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var2, i2, vcVar4);
                }
                vc vcVar5 = r60.c;
                rd2.L(e70Var2, vcVar5, xm2VarA);
                um2 um2Var = um2.a;
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ah ahVar = d02.f;
                uo uoVar = x74.u;
                ao3 ao3VarA = zn3.a(ahVar, uoVar, e70Var2, 54);
                int i3 = e70Var2.P;
                h43 h43VarN2 = e70Var2.n();
                xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarD);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar2, ao3VarA);
                rd2.L(e70Var2, vcVar3, h43VarN2);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var2, i3, vcVar4);
                }
                rd2.L(e70Var2, vcVar5, xm2VarA2);
                int i4 = 18;
                hb4.b("خزنتك السرية 🔐", null, c30.d, vk4.r(18), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                ao3 ao3VarA2 = zn3.a(d02.a, uoVar, e70Var2, 48);
                int i5 = e70Var2.P;
                h43 h43VarN3 = e70Var2.n();
                xm2 xm2VarA3 = dk2.A(e70Var2, um2Var);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, vcVar2, ao3VarA2);
                rd2.L(e70Var2, vcVar3, h43VarN3);
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var2, i5, vcVar4);
                }
                rd2.L(e70Var2, vcVar5, xm2VarA3);
                boolean zI = e70Var2.i(appViewModel);
                Object objN = e70Var2.N();
                ah ahVar2 = v60.a;
                int i6 = 1;
                if (zI || objN == ahVar2) {
                    objN = new yk(appViewModel, i6);
                    e70Var2.i0(objN);
                }
                boolean z3 = !ProfileScreen$lambda$134$lambda$70(k24Var);
                ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt = ComposableSingletons$DrawerScreensKt.INSTANCE;
                tg0.O((ka1) objN, null, z3, null, composableSingletons$DrawerScreensKt.getLambda$1271503753$app(), e70Var2, 196608, 26);
                Object objN2 = e70Var2.N();
                if (objN2 == ahVar2) {
                    objN2 = new ak(i4, tp2Var);
                    e70Var2.i0(objN2);
                }
                tg0.O((ka1) objN2, null, false, null, composableSingletons$DrawerScreensKt.m76getLambda$1383980928$app(), e70Var2, 196614, 30);
                e70 e70Var3 = e70Var2;
                e70Var3.r(true);
                e70Var3.r(true);
                xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 12.0f, 1);
                ao3 ao3VarA3 = zn3.a(new ch(6.0f, true, vcVar), x74.t, e70Var3, 6);
                int i7 = e70Var3.P;
                h43 h43VarN4 = e70Var3.n();
                xm2 xm2VarA4 = dk2.A(e70Var3, xm2VarL);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(e70Var3, vcVar2, ao3VarA3);
                rd2.L(e70Var3, vcVar3, h43VarN4);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i7))) {
                    be.p(i7, e70Var3, i7, vcVar4);
                }
                rd2.L(e70Var3, vcVar5, xm2VarA4);
                e70Var3.Y(1081230984);
                for (e13 e13Var : x20.c0(new e13("all", "الكل 📁"), new e13(ContentType.Text.TYPE, "النصوص 📝"), new e13(ContentType.Image.TYPE, "الصور 🖼️"), new e13("link", "الروابط 🔗"))) {
                    String str = (String) e13Var.a;
                    String str2 = (String) e13Var.b;
                    c03 c03Var = rs.a;
                    e70 e70Var4 = e70Var3;
                    qs qsVarA = rs.a(rp1.l(ProfileScreen$lambda$134$lambda$73(tp2Var2), str) ? ColorKt.getBrightViolet() : a9.b(352321535), 0L, 0L, e70Var4, 14);
                    vn3 vn3VarB = wn3.b(12.0f);
                    c03 c03Var2 = new c03(8.0f, 6.0f, 8.0f, 6.0f);
                    if (1.0f <= 0.0d) {
                        defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                        return null;
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                    boolean zG = e70Var4.g(str);
                    Object objN3 = e70Var4.N();
                    if (zG || objN3 == ahVar2) {
                        objN3 = new fs0(str, tp2Var2, 2);
                        e70Var4.i0(objN3);
                    }
                    x20.a((ka1) objN3, layoutWeightElement, false, vn3VarB, qsVarA, null, null, c03Var2, rp1.P(203976616, new us0(str2, 0), e70Var4), e70Var4, 817889280, 356);
                    e70Var3 = e70Var4;
                }
                e70Var3.r(false);
                e70Var3.r(true);
                boolean zProfileScreen$lambda$134$lambda$70 = ProfileScreen$lambda$134$lambda$70(k24Var);
                y30 y30Var = y30.a;
                if (zProfileScreen$lambda$134$lambda$70) {
                    e70Var3.Y(915057847);
                    xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(y30Var.b(um2Var, 1.0f, true), 1.0f);
                    hk2 hk2VarD = cq.d(voVar, false);
                    int i8 = e70Var3.P;
                    h43 h43VarN5 = e70Var3.n();
                    xm2 xm2VarA5 = dk2.A(e70Var3, xm2VarD2);
                    s60.h.getClass();
                    s70 s70Var2 = r60.b;
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var2);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(e70Var3, r60.e, hk2VarD);
                    rd2.L(e70Var3, r60.d, h43VarN5);
                    vc vcVar6 = r60.f;
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i8))) {
                        be.p(i8, e70Var3, i8, vcVar6);
                    }
                    rd2.L(e70Var3, r60.c, xm2VarA5);
                    ja3.a(null, ColorKt.getBrightViolet(), 0.0f, 0L, 0, e70Var3, 48, 29);
                    z2 = true;
                    e70Var3.r(true);
                    e70Var3.r(false);
                } else {
                    if (ProfileScreen$lambda$134$lambda$71(k24Var2) != null) {
                        e70Var3.Y(915544826);
                        xm2 xm2VarD3 = androidx.compose.foundation.layout.d.d(y30Var.b(um2Var, 1.0f, true), 1.0f);
                        hk2 hk2VarD2 = cq.d(voVar, false);
                        int i9 = e70Var3.P;
                        h43 h43VarN6 = e70Var3.n();
                        xm2 xm2VarA6 = dk2.A(e70Var3, xm2VarD3);
                        s60.h.getClass();
                        s70 s70Var3 = r60.b;
                        e70Var3.c0();
                        if (e70Var3.O) {
                            e70Var3.m(s70Var3);
                        } else {
                            e70Var3.l0();
                        }
                        vc vcVar7 = r60.e;
                        rd2.L(e70Var3, vcVar7, hk2VarD2);
                        vc vcVar8 = r60.d;
                        rd2.L(e70Var3, vcVar8, h43VarN6);
                        vc vcVar9 = r60.f;
                        if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i9))) {
                            be.p(i9, e70Var3, i9, vcVar9);
                        }
                        vc vcVar10 = r60.c;
                        rd2.L(e70Var3, vcVar10, xm2VarA6);
                        w30 w30VarA2 = u30.a(zgVar, toVar, e70Var3, 48);
                        int i10 = e70Var3.P;
                        h43 h43VarN7 = e70Var3.n();
                        xm2 xm2VarA7 = dk2.A(e70Var3, um2Var);
                        e70Var3.c0();
                        if (e70Var3.O) {
                            e70Var3.m(s70Var3);
                        } else {
                            e70Var3.l0();
                        }
                        rd2.L(e70Var3, vcVar7, w30VarA2);
                        rd2.L(e70Var3, vcVar8, h43VarN7);
                        if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i10))) {
                            be.p(i10, e70Var3, i10, vcVar9);
                        }
                        rd2.L(e70Var3, vcVar10, xm2VarA7);
                        e70 e70Var5 = e70Var3;
                        nj1.a(b31.n0(), null, androidx.compose.foundation.layout.d.k(um2Var, 48.0f), a9.c(4294922834L), e70Var5, 3504, 0);
                        tb2.b(e70Var5, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                        String strProfileScreen$lambda$134$lambda$71 = ProfileScreen$lambda$134$lambda$71(k24Var2);
                        if (strProfileScreen$lambda$134$lambda$71 == null) {
                            strProfileScreen$lambda$134$lambda$71 = "تعذّر تحميل الخزنة";
                        }
                        hb4.b(strProfileScreen$lambda$134$lambda$71, null, c30.d, vk4.r(15), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var5, 200064, 0, 131026);
                        e70Var3 = e70Var5;
                        tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                        c03 c03Var3 = rs.a;
                        qs qsVarA2 = rs.a(ColorKt.getBrightViolet(), 0L, 0L, e70Var3, 14);
                        vn3 vn3VarB2 = wn3.b(12.0f);
                        boolean zI2 = e70Var3.i(appViewModel);
                        Object objN4 = e70Var3.N();
                        if (zI2 || objN4 == ahVar2) {
                            objN4 = new yk(appViewModel, 2);
                            e70Var3.i0(objN4);
                        }
                        x20.a((ka1) objN4, null, false, vn3VarB2, qsVarA2, null, null, null, ComposableSingletons$DrawerScreensKt.INSTANCE.getLambda$919816020$app(), e70Var3, 805306368, 486);
                        be.r(e70Var3, true, true, false);
                        z = true;
                    } else if (list.isEmpty()) {
                        e70Var3.Y(917198180);
                        xm2 xm2VarD4 = androidx.compose.foundation.layout.d.d(y30Var.b(um2Var, 1.0f, true), 1.0f);
                        hk2 hk2VarD3 = cq.d(voVar, false);
                        int i11 = e70Var3.P;
                        h43 h43VarN8 = e70Var3.n();
                        xm2 xm2VarA8 = dk2.A(e70Var3, xm2VarD4);
                        s60.h.getClass();
                        s70 s70Var4 = r60.b;
                        e70Var3.c0();
                        if (e70Var3.O) {
                            e70Var3.m(s70Var4);
                        } else {
                            e70Var3.l0();
                        }
                        vc vcVar11 = r60.e;
                        rd2.L(e70Var3, vcVar11, hk2VarD3);
                        vc vcVar12 = r60.d;
                        rd2.L(e70Var3, vcVar12, h43VarN8);
                        vc vcVar13 = r60.f;
                        if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i11))) {
                            be.p(i11, e70Var3, i11, vcVar13);
                        }
                        vc vcVar14 = r60.c;
                        rd2.L(e70Var3, vcVar14, xm2VarA8);
                        w30 w30VarA3 = u30.a(zgVar, toVar, e70Var3, 48);
                        int i12 = e70Var3.P;
                        h43 h43VarN9 = e70Var3.n();
                        xm2 xm2VarA9 = dk2.A(e70Var3, um2Var);
                        e70Var3.c0();
                        if (e70Var3.O) {
                            e70Var3.m(s70Var4);
                        } else {
                            e70Var3.l0();
                        }
                        rd2.L(e70Var3, vcVar11, w30VarA3);
                        rd2.L(e70Var3, vcVar12, h43VarN9);
                        if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i12))) {
                            be.p(i12, e70Var3, i12, vcVar13);
                        }
                        rd2.L(e70Var3, vcVar14, xm2VarA9);
                        e70 e70Var6 = e70Var3;
                        hb4.b("🔒", null, 0L, vk4.r(48), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var6, 3078, 0, 131062);
                        tb2.b(e70Var6, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                        hb4.b("الخزنة فارغة حالياً", null, c30.d, vk4.r(15), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var6, 200070, 0, 131026);
                        tb2.b(e70Var6, androidx.compose.foundation.layout.d.f(um2Var, 8.0f));
                        hb4.b("عندما يرسل لك الأدمن أي صور أو روابط أو نصوص، ستظهر هنا تلقائياً!", androidx.compose.foundation.layout.a.l(um2Var, 24.0f, 0.0f, 2), ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, new b94(3), 0L, 0, false, 0, 0, null, e70Var6, 3510, 0, 130544);
                        e70Var3 = e70Var6;
                        z2 = true;
                        be.r(e70Var3, true, true, false);
                    } else {
                        e70Var3.Y(919128426);
                        ch chVar = new ch(12.0f, true, vcVar);
                        xm2 xm2VarB = y30Var.b(um2Var, 1.0f, true);
                        boolean zI3 = e70Var3.i(list) | e70Var3.i(v10Var) | e70Var3.i(context) | e70Var3.i(dk4Var) | e70Var3.i(appViewModel);
                        Object objN5 = e70Var3.N();
                        if (zI3 || objN5 == ahVar2) {
                            z = true;
                            ma1 ma1Var = new ma1() { // from class: ws0
                                @Override // defpackage.ma1
                                public final Object invoke(Object obj) {
                                    return DrawerScreensKt.ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104(list, v10Var, context, tp2Var3, tp2Var4, dk4Var, appViewModel, (a72) obj);
                                }
                            };
                            e70Var3.i0(ma1Var);
                            objN5 = ma1Var;
                        } else {
                            z = true;
                        }
                        d02.e(xm2VarB, null, null, chVar, null, null, false, (ma1) objN5, e70Var3, 24576, 238);
                        e70Var3.r(false);
                    }
                    e70Var3.r(z);
                }
                z = z2;
                e70Var3.r(z);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$100$lambda$99$lambda$98$lambda$97(AppViewModel appViewModel) {
        appViewModel.loadVaultItems();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104(List list, v10 v10Var, Context context, tp2 tp2Var, tp2 tp2Var2, dk4 dk4Var, AppViewModel appViewModel, a72 a72Var) {
        a72Var.getClass();
        DrawerScreensKt$ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104$$inlined$items$default$1 drawerScreensKt$ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104$$inlined$items$default$1 = DrawerScreensKt$ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104$$inlined$items$default$1.INSTANCE;
        ((t62) a72Var).R(list.size(), null, new DrawerScreensKt$ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104$$inlined$items$default$3(drawerScreensKt$ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104$$inlined$items$default$1, list), new v50(true, -632812321, new DrawerScreensKt$ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104$$inlined$items$default$4(list, v10Var, context, tp2Var, tp2Var2, dk4Var, appViewModel)));
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$90$lambda$89$lambda$86$lambda$85(AppViewModel appViewModel) {
        appViewModel.loadVaultItems();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$90$lambda$89$lambda$88$lambda$87(tp2 tp2Var) {
        ProfileScreen$lambda$37(tp2Var, false);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$95$lambda$94$lambda$92$lambda$91(String str, tp2 tp2Var) {
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$95$lambda$94$lambda$93(String str, bo3 bo3Var, x60 x60Var, int i) {
        bo3Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                hb4.b(str, null, c30.d, vk4.r(10), j71.f, null, 0L, null, null, 0L, 0, false, 1, 0, null, x60Var, 200064, 3072, 122834);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$110$lambda$109(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$113(AppViewModel appViewModel, VaultItem vaultItem, tp2 tp2Var, x60 x60Var, int i) {
        int i2 = 2;
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                e70 e70Var2 = (e70) x60Var;
                boolean zI = e70Var2.i(appViewModel) | e70Var2.g(vaultItem);
                Object objN = e70Var2.N();
                if (zI || objN == v60.a) {
                    objN = new ok((Object) appViewModel, (Object) vaultItem, tp2Var, i2);
                    e70Var2.i0(objN);
                }
                c03 c03Var = rs.a;
                x20.a((ka1) objN, null, false, null, rs.a(a9.c(4294922834L), 0L, 0L, e70Var2, 14), null, null, null, ComposableSingletons$DrawerScreensKt.INSTANCE.getLambda$1041331037$app(), e70Var2, 805306368, 494);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$113$lambda$112$lambda$111(AppViewModel appViewModel, VaultItem vaultItem, tp2 tp2Var) {
        AppViewModel.deleteVaultItem$default(appViewModel, vaultItem.getId(), null, null, 6, null);
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$116(tp2 tp2Var, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                e70 e70Var2 = (e70) x60Var;
                Object objN = e70Var2.N();
                if (objN == v60.a) {
                    objN = new ak(20, tp2Var);
                    e70Var2.i0(objN);
                }
                x20.g((ka1) objN, null, false, null, null, null, ComposableSingletons$DrawerScreensKt.INSTANCE.m75getLambda$1367125780$app(), e70Var2, 805306374, 510);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$116$lambda$115$lambda$114(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$118$lambda$117(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$126(tp2 tp2Var, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                FillElement fillElement = androidx.compose.foundation.layout.d.c;
                e70 e70Var2 = (e70) x60Var;
                Object objN = e70Var2.N();
                if (objN == v60.a) {
                    objN = new ak(14, tp2Var);
                    e70Var2.i0(objN);
                }
                int i2 = 0;
                xm2 xm2VarF = androidx.compose.foundation.a.f(fillElement, false, null, (ka1) objN, 7);
                hk2 hk2VarD = cq.d(x74.o, false);
                int i3 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(e70Var2, xm2VarF);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.m(s70Var);
                } else {
                    e70Var2.l0();
                }
                rd2.L(e70Var2, r60.e, hk2VarD);
                rd2.L(e70Var2, r60.d, h43VarN);
                vc vcVar = r60.f;
                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var2, i3, vcVar);
                }
                rd2.L(e70Var2, r60.c, xm2VarA);
                qh4.a(qp1.w(androidx.compose.foundation.layout.d.b(androidx.compose.foundation.layout.d.d(um2.a, 0.95f), 0.7f), wn3.b(16.0f)), null, sv3.i(c30.b, e70Var2, 6), null, null, rp1.P(-2065039649, new ps0(i2, tp2Var), e70Var2), e70Var2, 196608, 26);
                e70Var2.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$126$lambda$120$lambda$119(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$126$lambda$125$lambda$124(tp2 tp2Var, x30 x30Var, x60 x60Var, int i) {
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                FillElement fillElement = androidx.compose.foundation.layout.d.c;
                hk2 hk2VarD = cq.d(x74.d, false);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, fillElement);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, r60.e, hk2VarD);
                rd2.L(x60Var, r60.d, h43VarN);
                vc vcVar = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar);
                }
                rd2.L(x60Var, r60.c, xm2VarA);
                ha2.b(ProfileScreen$lambda$134$lambda$78(tp2Var), null, fillElement, o90.b, x60Var, 1573296);
                Object objN = e70Var3.N();
                if (objN == v60.a) {
                    objN = new ak(21, tp2Var);
                    e70Var3.i0(objN);
                }
                tg0.O((ka1) objN, androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.b.a.a(um2.a, x74.f), 12.0f), c30.c(0.5f, c30.b), wn3.a), false, null, ComposableSingletons$DrawerScreensKt.INSTANCE.m78getLambda$1451278116$app(), x60Var, 196614, 28);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$121(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$133(List list, x30 x30Var, x60 x60Var, int i) {
        String str;
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                long j = c30.d;
                j71 j71Var = j71.f;
                long jR = vk4.r(15);
                um2 um2Var = um2.a;
                hb4.b("سجل آخر 5 عمليات شراء 🧾", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 0.0f, 0.0f, 12.0f, 7), j, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200118, 0, 131024);
                float f = 1.0f;
                int i2 = 12;
                float f2 = 0.0f;
                int i3 = 0;
                ?? r6 = 1;
                if (list.isEmpty()) {
                    e70 e70Var2 = (e70) x60Var;
                    e70Var2.Y(408639295);
                    xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 16.0f, 1);
                    hk2 hk2VarD = cq.d(x74.o, false);
                    int i4 = e70Var2.P;
                    h43 h43VarN = e70Var2.n();
                    xm2 xm2VarA = dk2.A(e70Var2, xm2VarL);
                    s60.h.getClass();
                    s70 s70Var = r60.b;
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.m(s70Var);
                    } else {
                        e70Var2.l0();
                    }
                    rd2.L(e70Var2, r60.e, hk2VarD);
                    rd2.L(e70Var2, r60.d, h43VarN);
                    vc vcVar = r60.f;
                    if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i4))) {
                        be.p(i4, e70Var2, i4, vcVar);
                    }
                    rd2.L(e70Var2, r60.c, xm2VarA);
                    hb4.b("لا توجد عمليات شراء مسجلة حتى الآن ✨", null, ColorKt.getTextGray(), vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
                    e70Var2.r(true);
                    e70Var2.r(false);
                } else {
                    e70 e70Var3 = (e70) x60Var;
                    e70Var3.Y(409190537);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        UserRequest userRequest = (UserRequest) it.next();
                        String status = userRequest.getStatus();
                        Locale locale = Locale.ROOT;
                        String upperCase = status.toUpperCase(locale);
                        upperCase.getClass();
                        int iHashCode = upperCase.hashCode();
                        long jC = iHashCode != 35394935 ? iHashCode != 1383663147 ? c30.f : c30.f : !upperCase.equals("PENDING") ? a9.c(4294925918L) : a9.c(4294948611L);
                        long j2 = jC;
                        String upperCase2 = userRequest.getStatus().toUpperCase(locale);
                        upperCase2.getClass();
                        int iHashCode2 = upperCase2.hashCode();
                        if (iHashCode2 != 35394935) {
                            if (iHashCode2 != 1383663147) {
                                str = (iHashCode2 == 1967871671 && upperCase2.equals("APPROVED")) ? "مقبول" : "ملغي/مرفوض";
                            } else if (upperCase2.equals("COMPLETED")) {
                                str = "مكتمل";
                            }
                        } else if (upperCase2.equals("PENDING")) {
                            str = "قيد المعالجة";
                        }
                        String str2 = str;
                        xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, f), f2, 5.0f, r6), a9.b(218103807), wn3.b(10.0f)), 0.5f, ColorKt.getGlassBorder(), wn3.b(10.0f)), 10.0f);
                        ah ahVar = d02.f;
                        uo uoVar = x74.u;
                        ao3 ao3VarA = zn3.a(ahVar, uoVar, e70Var3, 54);
                        int i5 = e70Var3.P;
                        h43 h43VarN2 = e70Var3.n();
                        xm2 xm2VarA2 = dk2.A(e70Var3, xm2VarJ);
                        s60.h.getClass();
                        ka1 ka1Var = r60.b;
                        e70Var3.c0();
                        if (e70Var3.O) {
                            e70Var3.m(ka1Var);
                        } else {
                            e70Var3.l0();
                        }
                        vc vcVar2 = r60.e;
                        rd2.L(e70Var3, vcVar2, ao3VarA);
                        vc vcVar3 = r60.d;
                        rd2.L(e70Var3, vcVar3, h43VarN2);
                        vc vcVar4 = r60.f;
                        int i6 = i2;
                        if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i5))) {
                            be.p(i5, e70Var3, i5, vcVar4);
                        }
                        vc vcVar5 = r60.c;
                        rd2.L(e70Var3, vcVar5, xm2VarA2);
                        if (f <= 0.0d) {
                            defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                            return null;
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(f <= Float.MAX_VALUE ? f : Float.MAX_VALUE, r6);
                        w30 w30VarA = u30.a(d02.c, x74.w, e70Var3, i3);
                        int i7 = e70Var3.P;
                        h43 h43VarN3 = e70Var3.n();
                        xm2 xm2VarA3 = dk2.A(e70Var3, layoutWeightElement);
                        e70Var3.c0();
                        if (e70Var3.O) {
                            e70Var3.m(ka1Var);
                        } else {
                            e70Var3.l0();
                        }
                        rd2.L(e70Var3, vcVar2, w30VarA);
                        rd2.L(e70Var3, vcVar3, h43VarN3);
                        if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i7))) {
                            be.p(i7, e70Var3, i7, vcVar4);
                        }
                        rd2.L(e70Var3, vcVar5, xm2VarA3);
                        String details = userRequest.getDetails();
                        long j3 = c30.d;
                        long jR2 = vk4.r(i6);
                        j71 j71Var2 = j71.f;
                        e70 e70Var4 = e70Var3;
                        hb4.b(details, null, j3, jR2, j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 200064, 0, 131026);
                        tb2.b(e70Var4, androidx.compose.foundation.layout.d.f(um2Var, 3.0f));
                        ao3 ao3VarA2 = zn3.a(d02.a, uoVar, e70Var4, 48);
                        int i8 = e70Var4.P;
                        h43 h43VarN4 = e70Var4.n();
                        xm2 xm2VarA4 = dk2.A(e70Var4, um2Var);
                        e70Var4.c0();
                        if (e70Var4.O) {
                            e70Var4.m(ka1Var);
                        } else {
                            e70Var4.l0();
                        }
                        rd2.L(e70Var4, vcVar2, ao3VarA2);
                        rd2.L(e70Var4, vcVar3, h43VarN4);
                        if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i8))) {
                            be.p(i8, e70Var4, i8, vcVar4);
                        }
                        rd2.L(e70Var4, vcVar5, xm2VarA4);
                        hb4.b(hl2.m("التاريخ: ", userRequest.getTimestamp()), null, ColorKt.getTextGray(), vk4.r(10), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 3456, 0, 131058);
                        tb2.b(e70Var4, androidx.compose.foundation.layout.d.n(um2Var, 10.0f));
                        i23 i23Var = dd0.a;
                        hb4.b("السعر: ".concat(dd0.a(userRequest.getAmount(), true)), null, ColorKt.getElectricBlue(), vk4.r(10), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 200064, 0, 131026);
                        e70Var4.r(true);
                        e70Var4.r(true);
                        tb2.b(e70Var4, androidx.compose.foundation.layout.d.n(um2Var, 8.0f));
                        xm2 xm2VarK = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(um2Var, c30.c(0.15f, j2), wn3.b(6.0f)), 0.5f, j2, wn3.b(6.0f)), 8.0f, 4.0f);
                        hk2 hk2VarD2 = cq.d(x74.d, false);
                        int i9 = e70Var4.P;
                        h43 h43VarN5 = e70Var4.n();
                        xm2 xm2VarA5 = dk2.A(e70Var4, xm2VarK);
                        e70Var4.c0();
                        if (e70Var4.O) {
                            e70Var4.m(ka1Var);
                        } else {
                            e70Var4.l0();
                        }
                        rd2.L(e70Var4, vcVar2, hk2VarD2);
                        rd2.L(e70Var4, vcVar3, h43VarN5);
                        if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i9))) {
                            be.p(i9, e70Var4, i9, vcVar4);
                        }
                        rd2.L(e70Var4, vcVar5, xm2VarA5);
                        hb4.b(str2, null, j2, vk4.r(10), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 199680, 0, 131026);
                        e70Var4.r(true);
                        e70Var4.r(true);
                        i2 = i6;
                        r6 = 1;
                        e70Var3 = e70Var4;
                        f = 1.0f;
                        f2 = 0.0f;
                        i3 = 0;
                    }
                    e70Var3.r(i3);
                }
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$44(int i, x60 x60Var, int i2) {
        if ((i2 & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                xm2 xm2VarK = androidx.compose.foundation.layout.a.k(um2.a, 12.0f, 4.0f);
                ao3 ao3VarA = zn3.a(new ch(6.0f, true, vc.r), x74.u, x60Var, 54);
                e70 e70Var2 = (e70) x60Var;
                int i3 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarK);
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
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var3, i3, vcVar);
                }
                rd2.L(x60Var, r60.c, xm2VarA);
                m165BlueVerificationBadgeuFdPcIQ(null, 15.0f, false, x60Var, 48, 5);
                hb4.b(hl2.i(i, "حساب موثق بالعلامة الزرقاء (VIP ", ")"), null, a9.c(4280130544L), vk4.r(11), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$49$lambda$48(df4 df4Var, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarK = androidx.compose.foundation.layout.a.k(um2Var, 12.0f, 12.0f);
                ao3 ao3VarA = zn3.a(new ch(10.0f, true, vc.r), x74.u, x60Var, 54);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarK);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                vc vcVar = r60.e;
                rd2.L(x60Var, vcVar, ao3VarA);
                vc vcVar2 = r60.d;
                rd2.L(x60Var, vcVar2, h43VarN);
                vc vcVar3 = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar3);
                }
                vc vcVar4 = r60.c;
                rd2.L(x60Var, vcVar4, xm2VarA);
                xm2 xm2VarK2 = androidx.compose.foundation.layout.d.k(um2Var, 38.0f);
                Object obj = df4Var.b;
                xm2 xm2VarB = androidx.compose.foundation.a.b(xm2VarK2, c30.c(0.18f, ((c30) obj).a), wn3.b(10.0f));
                c30 c30Var = (c30) obj;
                xm2 xm2VarH = iy.h(xm2VarB, 0.8f, c30.c(0.45f, c30Var.a), wn3.b(10.0f));
                hk2 hk2VarD = cq.d(x74.o, false);
                int i3 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(x60Var, xm2VarH);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar, hk2VarD);
                rd2.L(x60Var, vcVar2, h43VarN2);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var3, i3, vcVar3);
                }
                rd2.L(x60Var, vcVar4, xm2VarA2);
                nj1.a(rp1.E(), null, androidx.compose.foundation.layout.d.k(um2Var, 20.0f), c30Var.a, x60Var, 432, 0);
                e70Var3.r(true);
                w30 w30VarA = u30.a(d02.c, x74.w, x60Var, 0);
                int i4 = e70Var3.P;
                h43 h43VarN3 = e70Var3.n();
                xm2 xm2VarA3 = dk2.A(x60Var, um2Var);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar, w30VarA);
                rd2.L(x60Var, vcVar2, h43VarN3);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var3, i4, vcVar3);
                }
                rd2.L(x60Var, vcVar4, xm2VarA3);
                hb4.b("المتابعون", null, ColorKt.getTextGray(), vk4.r(11), j71.d, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200070, 0, 131026);
                hb4.b("1,450", null, c30.d, vk4.r(17), j71.n, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200070, 0, 131026);
                e70Var3.r(true);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    private static final float ProfileScreen$lambda$134$lambda$50(k24 k24Var) {
        return ((Number) k24Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ProfileScreen$lambda$134$lambda$65(df4 df4Var, k24 k24Var, int i, k24 k24Var2, x30 x30Var, x60 x60Var, int i2) {
        vc vcVar;
        j71 j71Var;
        float f;
        e70 e70Var;
        boolean z;
        e70 e70Var2;
        vc vcVar2 = vc.r;
        x30Var.getClass();
        if ((i2 & 17) == 16) {
            e70 e70Var3 = (e70) x60Var;
            if (e70Var3.E()) {
                e70Var3.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ah ahVar = d02.f;
                uo uoVar = x74.u;
                ao3 ao3VarA = zn3.a(ahVar, uoVar, x60Var, 54);
                e70 e70Var4 = (e70) x60Var;
                int i3 = e70Var4.P;
                h43 h43VarN = e70Var4.n();
                xm2 xm2VarA = dk2.A(e70Var4, xm2VarD);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                vc vcVar3 = r60.e;
                rd2.L(e70Var4, vcVar3, ao3VarA);
                vc vcVar4 = r60.d;
                rd2.L(e70Var4, vcVar4, h43VarN);
                vc vcVar5 = r60.f;
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var4, i3, vcVar5);
                }
                vc vcVar6 = r60.c;
                rd2.L(e70Var4, vcVar6, xm2VarA);
                ao3 ao3VarA2 = zn3.a(new ch(10.0f, true, vcVar2), uoVar, e70Var4, 54);
                int i4 = e70Var4.P;
                h43 h43VarN2 = e70Var4.n();
                xm2 xm2VarA2 = dk2.A(e70Var4, um2Var);
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                rd2.L(e70Var4, vcVar3, ao3VarA2);
                rd2.L(e70Var4, vcVar4, h43VarN2);
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var4, i4, vcVar5);
                }
                rd2.L(e70Var4, vcVar6, xm2VarA2);
                xm2 xm2VarK = androidx.compose.foundation.layout.d.k(um2Var, 42.0f);
                Object obj = df4Var.b;
                Object obj2 = df4Var.c;
                long jC = c30.c(0.2f, ((c30) obj).a);
                vn3 vn3Var = wn3.a;
                xm2 xm2VarB = androidx.compose.foundation.a.b(xm2VarK, jC, vn3Var);
                c30 c30Var = (c30) obj;
                xm2 xm2VarH = iy.h(xm2VarB, 1.0f, c30.c(0.5f, c30Var.a), vn3Var);
                hk2 hk2VarD = cq.d(x74.o, false);
                int i5 = e70Var4.P;
                h43 h43VarN3 = e70Var4.n();
                xm2 xm2VarA3 = dk2.A(e70Var4, xm2VarH);
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                rd2.L(e70Var4, vcVar3, hk2VarD);
                rd2.L(e70Var4, vcVar4, h43VarN3);
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var4, i5, vcVar5);
                }
                rd2.L(e70Var4, vcVar6, xm2VarA3);
                nj1.a(a9.q(), null, androidx.compose.foundation.layout.d.k(um2Var, 22.0f), c30Var.a, e70Var4, 432, 0);
                e70Var4.r(true);
                w30 w30VarA = u30.a(d02.c, x74.w, e70Var4, 0);
                int i6 = e70Var4.P;
                h43 h43VarN4 = e70Var4.n();
                xm2 xm2VarA4 = dk2.A(e70Var4, um2Var);
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                rd2.L(e70Var4, vcVar3, w30VarA);
                rd2.L(e70Var4, vcVar4, h43VarN4);
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i6))) {
                    be.p(i6, e70Var4, i6, vcVar5);
                }
                rd2.L(e70Var4, vcVar6, xm2VarA4);
                long textGray = ColorKt.getTextGray();
                long jR = vk4.r(11);
                j71 j71Var2 = j71.f;
                hb4.b("رصيدك الحالي المعتمد 💰", null, textGray, jR, j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 200070, 0, 131026);
                tb2.b(e70Var4, androidx.compose.foundation.layout.d.f(um2Var, 2.0f));
                i23 i23Var = dd0.a;
                String strA = dd0.a(ProfileScreen$lambda$34(k24Var).getBalance(), false);
                long j = c30.d;
                long jR2 = vk4.r(22);
                j71 j71Var3 = j71.n;
                hb4.b(strA, null, j, jR2, j71Var3, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 200064, 0, 131026);
                e70Var4.r(true);
                e70Var4.r(true);
                w30 w30VarA2 = u30.a(new ch(4.0f, true, vcVar2), x74.y, e70Var4, 54);
                int i7 = e70Var4.P;
                h43 h43VarN5 = e70Var4.n();
                xm2 xm2VarA5 = dk2.A(e70Var4, um2Var);
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                rd2.L(e70Var4, vcVar3, w30VarA2);
                rd2.L(e70Var4, vcVar4, h43VarN5);
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i7))) {
                    be.p(i7, e70Var4, i7, vcVar5);
                }
                rd2.L(e70Var4, vcVar6, xm2VarA5);
                xm2 xm2VarK2 = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(um2Var, ((c30) df4Var.a).a, wn3.b(8.0f)), 1.0f, c30Var.a, wn3.b(8.0f)), 8.0f, 4.0f);
                vo voVar = x74.d;
                hk2 hk2VarD2 = cq.d(voVar, false);
                int i8 = e70Var4.P;
                h43 h43VarN6 = e70Var4.n();
                xm2 xm2VarA6 = dk2.A(e70Var4, xm2VarK2);
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                rd2.L(e70Var4, vcVar3, hk2VarD2);
                rd2.L(e70Var4, vcVar4, h43VarN6);
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i8))) {
                    be.p(i8, e70Var4, i8, vcVar5);
                }
                rd2.L(e70Var4, vcVar6, xm2VarA6);
                ao3 ao3VarA3 = zn3.a(new ch(4.0f, true, vcVar2), uoVar, e70Var4, 54);
                int i9 = e70Var4.P;
                h43 h43VarN7 = e70Var4.n();
                xm2 xm2VarA7 = dk2.A(e70Var4, um2Var);
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                rd2.L(e70Var4, vcVar3, ao3VarA3);
                rd2.L(e70Var4, vcVar4, h43VarN7);
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i9))) {
                    be.p(i9, e70Var4, i9, vcVar5);
                }
                rd2.L(e70Var4, vcVar6, xm2VarA7);
                nj1.a(fc2.o(), null, androidx.compose.foundation.layout.d.k(um2Var, 14.0f), c30Var.a, e70Var4, 432, 0);
                hb4.b(s00.h(i, "VIP "), null, j, vk4.r(12), j71Var3, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 200064, 0, 131026);
                e70Var4.r(true);
                e70Var4.r(true);
                xm2 xm2VarK3 = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(um2Var, a9.b(637593206), wn3.b(6.0f)), 0.8f, a9.b(1711335030), wn3.b(6.0f)), 7.0f, 2.0f);
                hk2 hk2VarD3 = cq.d(voVar, false);
                int i10 = e70Var4.P;
                h43 h43VarN8 = e70Var4.n();
                xm2 xm2VarA8 = dk2.A(e70Var4, xm2VarK3);
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                rd2.L(e70Var4, vcVar3, hk2VarD3);
                rd2.L(e70Var4, vcVar4, h43VarN8);
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i10))) {
                    vcVar = vcVar5;
                    be.p(i10, e70Var4, i10, vcVar);
                } else {
                    vcVar = vcVar5;
                }
                rd2.L(e70Var4, vcVar6, xm2VarA8);
                vc vcVar7 = vcVar;
                hb4.b((i * 5) + "% خصم مشتريات", null, a9.c(4278249078L), vk4.r(10), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 200064, 0, 131026);
                e70Var4.r(true);
                if (i >= 1) {
                    e70Var4.Y(-711930841);
                    xm2 xm2VarK4 = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(um2Var, a9.b(639474672), wn3.b(6.0f)), 0.8f, a9.b(1713216496), wn3.b(6.0f)), 7.0f, 2.0f);
                    hk2 hk2VarD4 = cq.d(voVar, false);
                    int i11 = e70Var4.P;
                    h43 h43VarN9 = e70Var4.n();
                    xm2 xm2VarA9 = dk2.A(e70Var4, xm2VarK4);
                    e70Var4.c0();
                    if (e70Var4.O) {
                        e70Var4.m(s70Var);
                    } else {
                        e70Var4.l0();
                    }
                    rd2.L(e70Var4, vcVar3, hk2VarD4);
                    rd2.L(e70Var4, vcVar4, h43VarN9);
                    if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i11))) {
                        be.p(i11, e70Var4, i11, vcVar7);
                    }
                    rd2.L(e70Var4, vcVar6, xm2VarA9);
                    ao3 ao3VarA4 = zn3.a(new ch(4.0f, true, vcVar2), uoVar, e70Var4, 54);
                    int i12 = e70Var4.P;
                    h43 h43VarN10 = e70Var4.n();
                    xm2 xm2VarA10 = dk2.A(e70Var4, um2Var);
                    e70Var4.c0();
                    if (e70Var4.O) {
                        e70Var4.m(s70Var);
                    } else {
                        e70Var4.l0();
                    }
                    rd2.L(e70Var4, vcVar3, ao3VarA4);
                    rd2.L(e70Var4, vcVar4, h43VarN10);
                    if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i12))) {
                        be.p(i12, e70Var4, i12, vcVar7);
                    }
                    rd2.L(e70Var4, vcVar6, xm2VarA10);
                    m165BlueVerificationBadgeuFdPcIQ(null, 11.0f, false, e70Var4, 432, 1);
                    hb4.b("موثق بالعلامة الزرقاء", null, a9.c(4280130544L), vk4.r(10), j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 200070, 0, 131026);
                    j71Var = j71Var2;
                    e70Var = e70Var4;
                    z = true;
                    be.r(e70Var, true, true, false);
                    f = 0.8f;
                } else {
                    j71Var = j71Var2;
                    e70Var4.Y(-710865898);
                    xm2 xm2VarK5 = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(um2Var, a9.b(529226998), wn3.b(6.0f)), 0.8f, a9.b(1149983990), wn3.b(6.0f)), 7.0f, 2.0f);
                    hk2 hk2VarD5 = cq.d(voVar, false);
                    int i13 = e70Var4.P;
                    h43 h43VarN11 = e70Var4.n();
                    xm2 xm2VarA11 = dk2.A(e70Var4, xm2VarK5);
                    e70Var4.c0();
                    if (e70Var4.O) {
                        e70Var4.m(s70Var);
                    } else {
                        e70Var4.l0();
                    }
                    rd2.L(e70Var4, vcVar3, hk2VarD5);
                    rd2.L(e70Var4, vcVar4, h43VarN11);
                    if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i13))) {
                        be.p(i13, e70Var4, i13, vcVar7);
                    }
                    rd2.L(e70Var4, vcVar6, xm2VarA11);
                    f = 0.8f;
                    hb4.b("توثيق أزرق عند VIP 1", null, a9.c(4290807036L), vk4.r(10), j71.d, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 200070, 0, 131026);
                    e70Var = e70Var4;
                    z = true;
                    e70Var.r(true);
                    e70Var.r(false);
                }
                e70Var.r(z);
                e70Var.r(z);
                tb2.b(e70Var, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                e70 e70Var5 = e70Var;
                a9.g(f, a9.b(520093695), null, e70Var5, 432, 1);
                tb2.b(e70Var5, androidx.compose.foundation.layout.d.f(um2Var, 10.0f));
                xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ao3 ao3VarA5 = zn3.a(ahVar, uoVar, e70Var5, 54);
                int i14 = e70Var5.P;
                h43 h43VarN12 = e70Var5.n();
                xm2 xm2VarA12 = dk2.A(e70Var5, xm2VarD2);
                e70Var5.c0();
                j71 j71Var4 = j71Var;
                if (e70Var5.O) {
                    e70Var5.m(s70Var);
                } else {
                    e70Var5.l0();
                }
                rd2.L(e70Var5, vcVar3, ao3VarA5);
                rd2.L(e70Var5, vcVar4, h43VarN12);
                if (e70Var5.O || !rp1.l(e70Var5.N(), Integer.valueOf(i14))) {
                    be.p(i14, e70Var5, i14, vcVar7);
                }
                rd2.L(e70Var5, vcVar6, xm2VarA12);
                long jC2 = a9.c(4289774814L);
                long jR3 = vk4.r(11);
                j71 j71Var5 = j71.e;
                hb4.b("شريط مستوى الـ VIP والترقية 🌟", null, jC2, jR3, j71Var5, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var5, 200070, 0, 131026);
                hb4.b(((int) (ProfileScreen$lambda$34(k24Var).getProgressToNextVip() * 100.0f)) + "%", null, c30Var.a, vk4.r(11), j71Var4, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var5, 199680, 0, 131026);
                s00.t(e70Var5, true, um2Var, 6.0f, e70Var5);
                xm2 xm2VarB2 = androidx.compose.foundation.a.b(qp1.w(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 8.0f), wn3.b(4.0f)), a9.b(587202559), fg4.g);
                hk2 hk2VarD6 = cq.d(voVar, false);
                int i15 = e70Var5.P;
                h43 h43VarN13 = e70Var5.n();
                xm2 xm2VarA13 = dk2.A(e70Var5, xm2VarB2);
                e70Var5.c0();
                if (e70Var5.O) {
                    e70Var5.m(s70Var);
                } else {
                    e70Var5.l0();
                }
                rd2.L(e70Var5, vcVar3, hk2VarD6);
                rd2.L(e70Var5, vcVar4, h43VarN13);
                if (e70Var5.O || !rp1.l(e70Var5.N(), Integer.valueOf(i15))) {
                    be.p(i15, e70Var5, i15, vcVar7);
                }
                rd2.L(e70Var5, vcVar6, xm2VarA13);
                cq.a(androidx.compose.foundation.a.a(qp1.w(androidx.compose.foundation.layout.d.d(androidx.compose.foundation.layout.d.b(um2Var, 1.0f), u6.u(ProfileScreen$lambda$134$lambda$50(k24Var2), 0.02f, 1.0f)), wn3.b(4.0f)), new a92(x20.c0(obj, obj2), null, ka2.a(0.0f, 0.0f), ka2.a(Float.POSITIVE_INFINITY, 0.0f)), null, 6), e70Var5, 0);
                s00.t(e70Var5, true, um2Var, 6.0f, e70Var5);
                xm2 xm2VarD3 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ao3 ao3VarA6 = zn3.a(ahVar, uoVar, e70Var5, 54);
                int i16 = e70Var5.P;
                h43 h43VarN14 = e70Var5.n();
                xm2 xm2VarA14 = dk2.A(e70Var5, xm2VarD3);
                e70Var5.c0();
                if (e70Var5.O) {
                    e70Var5.m(s70Var);
                } else {
                    e70Var5.l0();
                }
                rd2.L(e70Var5, vcVar3, ao3VarA6);
                rd2.L(e70Var5, vcVar4, h43VarN14);
                if (e70Var5.O || !rp1.l(e70Var5.N(), Integer.valueOf(i16))) {
                    be.p(i16, e70Var5, i16, vcVar7);
                }
                rd2.L(e70Var5, vcVar6, xm2VarA14);
                if (i >= 7) {
                    e70Var5.Y(-1860647578);
                    hb4.b("وصلت للحد الأقصى من رتب VIP 👑", null, ((c30) obj2).a, vk4.r(11), j71Var4, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var5, 199686, 0, 131026);
                    e70Var2 = e70Var5;
                    e70Var2.r(false);
                } else {
                    e70Var5.Y(-1860357015);
                    int i17 = i + 1;
                    hb4.b("متبقي " + dd0.a(ProfileScreen$lambda$34(k24Var).getDollarsNeededForNextLevel(), false) + " للـ VIP " + i17, null, ColorKt.getTextGray(), vk4.r(10), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var5, 3456, 0, 131058);
                    hb4.b(s00.h(i17, "الهدف: VIP "), null, c30.c(0.9f, c30Var.a), vk4.r(10), j71Var5, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var5, 199680, 0, 131026);
                    e70Var2 = e70Var5;
                    e70Var2.r(false);
                }
                e70Var2.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$67$lambda$66(tp2 tp2Var) {
        ProfileScreen$lambda$37(tp2Var, true);
        return ti4.a;
    }

    private static final List<VaultItem> ProfileScreen$lambda$134$lambda$69(k24 k24Var) {
        return (List) k24Var.getValue();
    }

    private static final boolean ProfileScreen$lambda$134$lambda$70(k24 k24Var) {
        return ((Boolean) k24Var.getValue()).booleanValue();
    }

    private static final String ProfileScreen$lambda$134$lambda$71(k24 k24Var) {
        return (String) k24Var.getValue();
    }

    private static final String ProfileScreen$lambda$134$lambda$73(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String ProfileScreen$lambda$134$lambda$78(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final VaultItem ProfileScreen$lambda$134$lambda$81(tp2 tp2Var) {
        return (VaultItem) tp2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$134$lambda$84$lambda$83(tp2 tp2Var) {
        ProfileScreen$lambda$37(tp2Var, false);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ProfileScreen$lambda$135(AppViewModel appViewModel, int i, x60 x60Var, int i2) {
        ProfileScreen(appViewModel, x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    private static final UserProfile ProfileScreen$lambda$34(k24 k24Var) {
        return (UserProfile) k24Var.getValue();
    }

    private static final boolean ProfileScreen$lambda$36(tp2 tp2Var) {
        return ((Boolean) tp2Var.getValue()).booleanValue();
    }

    private static final void ProfileScreen$lambda$37(tp2 tp2Var, boolean z) {
        tp2Var.setValue(Boolean.valueOf(z));
    }

    private static final List<UserRequest> ProfileScreen$lambda$39(k24 k24Var) {
        return (List) k24Var.getValue();
    }

    public static final void PurchaseHistoryItemCard(PurchaseRecord purchaseRecord, ka1 ka1Var, x60 x60Var, int i) {
        int i2;
        int i3;
        purchaseRecord.getClass();
        ka1Var.getClass();
        e70 e70Var = (e70) x60Var;
        e70Var.a0(1724356962);
        if ((i & 6) == 0) {
            i2 = (e70Var.g(purchaseRecord) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= e70Var.i(ka1Var) ? 32 : 16;
        }
        int i4 = 1;
        if ((i2 & 19) == 18 && e70Var.E()) {
            e70Var.S();
            i3 = 1;
        } else {
            Object objN = e70Var.N();
            ah ahVar = v60.a;
            if (objN == ahVar) {
                objN = s00.f(e70Var);
            }
            vo2 vo2Var = (vo2) objN;
            k24 k24VarB = ed.b(PurchaseHistoryItemCard$lambda$345(fc2.f(vo2Var, e70Var)) ? 0.96f : 1.0f, d02.P(0.5f, 200.0f, null, 4), "purchase_item_scale", e70Var, 3120, 20);
            xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2.a, 1.0f);
            boolean zG = e70Var.g(k24VarB);
            Object objN2 = e70Var.N();
            if (zG || objN2 == ahVar) {
                objN2 = new jg0(k24VarB, i4);
                e70Var.i0(objN2);
            }
            i3 = 1;
            s64.a(androidx.compose.foundation.a.e(androidx.compose.ui.graphics.a.a(xm2VarD, (ma1) objN2), vo2Var, zm3.b(ColorKt.getElectricBlue()), false, null, ka1Var, 28), wn3.b(16.0f), a9.c(4279246134L), 0L, 0.0f, tg0.J(1.0f, a9.c(4280168274L)), rp1.P(-1568814681, new es0(purchaseRecord, 0), e70Var), e70Var, 14156160, 56);
            e70Var = e70Var;
        }
        jg3 jg3VarV = e70Var.v();
        if (jg3VarV != null) {
            jg3VarV.d = new xk((Object) purchaseRecord, ka1Var, i, i3);
        }
    }

    private static final boolean PurchaseHistoryItemCard$lambda$345(k24 k24Var) {
        return ((Boolean) k24Var.getValue()).booleanValue();
    }

    private static final float PurchaseHistoryItemCard$lambda$346(k24 k24Var) {
        return ((Number) k24Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PurchaseHistoryItemCard$lambda$348$lambda$347(k24 k24Var, df1 df1Var) {
        df1Var.getClass();
        fm3 fm3Var = (fm3) df1Var;
        fm3Var.j(PurchaseHistoryItemCard$lambda$346(k24Var));
        fm3Var.m(PurchaseHistoryItemCard$lambda$346(k24Var));
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:102:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 PurchaseHistoryItemCard$lambda$357(PurchaseRecord purchaseRecord, x60 x60Var, int i) {
        vc vcVar;
        s70 s70Var;
        vc vcVar2;
        um2 um2Var;
        boolean z;
        s70 s70Var2;
        vc vcVar3;
        e13 e13Var;
        vc vcVar4 = vc.r;
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var2 = um2.a;
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 12.0f);
                uo uoVar = x74.u;
                ao3 ao3VarA = zn3.a(d02.a, uoVar, x60Var, 48);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarJ);
                s60.h.getClass();
                s70 s70Var3 = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var3);
                } else {
                    e70Var3.l0();
                }
                vc vcVar5 = r60.e;
                rd2.L(x60Var, vcVar5, ao3VarA);
                vc vcVar6 = r60.d;
                rd2.L(x60Var, vcVar6, h43VarN);
                vc vcVar7 = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar7);
                }
                vc vcVar8 = r60.c;
                rd2.L(x60Var, vcVar8, xm2VarA);
                xm2 xm2VarH = iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var2, 44.0f), a9.c(4279510082L), wn3.b(12.0f)), 1.0f, a9.c(4280762478L), wn3.b(12.0f));
                hk2 hk2VarD = cq.d(x74.o, false);
                int i3 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(x60Var, xm2VarH);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var3);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar5, hk2VarD);
                rd2.L(x60Var, vcVar6, h43VarN2);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var3, i3, vcVar7);
                }
                rd2.L(x60Var, vcVar8, xm2VarA2);
                nj1.a(getPurchaseCategoryIcon(purchaseRecord.getIconType()), null, androidx.compose.foundation.layout.d.k(um2Var2, 22.0f), getPurchaseCategoryTint(purchaseRecord.getIconType()), x60Var, 432, 0);
                e70Var3.r(true);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var2, 12.0f));
                co3 co3Var = co3.a;
                xm2 xm2VarB = co3Var.b(1.0f, true);
                zg zgVar = d02.c;
                w30 w30VarA = u30.a(zgVar, x74.w, x60Var, 0);
                int i4 = e70Var3.P;
                h43 h43VarN3 = e70Var3.n();
                xm2 xm2VarA3 = dk2.A(x60Var, xm2VarB);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var3);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar5, w30VarA);
                rd2.L(x60Var, vcVar6, h43VarN3);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                    vcVar = vcVar7;
                    be.p(i4, e70Var3, i4, vcVar);
                } else {
                    vcVar = vcVar7;
                }
                rd2.L(x60Var, vcVar8, xm2VarA3);
                ao3 ao3VarA2 = zn3.a(new ch(6.0f, true, vcVar4), uoVar, x60Var, 54);
                int i5 = e70Var3.P;
                h43 h43VarN4 = e70Var3.n();
                xm2 xm2VarA4 = dk2.A(x60Var, um2Var2);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var3);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar5, ao3VarA2);
                rd2.L(x60Var, vcVar6, h43VarN4);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var3, i5, vcVar);
                }
                rd2.L(x60Var, vcVar8, xm2VarA4);
                String title = purchaseRecord.getTitle();
                long j = c30.d;
                vc vcVar9 = vcVar;
                long jR = vk4.r(14);
                j71 j71Var = j71.f;
                hb4.b(title, co3Var.b(1.0f, false), j, jR, j71Var, null, 0L, null, null, 0L, 2, false, 1, 0, null, x60Var, 200064, 3120, 120784);
                e70Var3.r(true);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var2, 4.0f));
                ao3 ao3VarA3 = zn3.a(new ch(8.0f, true, vcVar4), uoVar, x60Var, 54);
                int i6 = e70Var3.P;
                h43 h43VarN5 = e70Var3.n();
                xm2 xm2VarA5 = dk2.A(x60Var, um2Var2);
                e70Var3.c0();
                if (e70Var3.O) {
                    s70Var = s70Var3;
                    e70Var3.m(s70Var);
                } else {
                    s70Var = s70Var3;
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar5, ao3VarA3);
                rd2.L(x60Var, vcVar6, h43VarN5);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i6))) {
                    vcVar2 = vcVar9;
                    be.p(i6, e70Var3, i6, vcVar2);
                } else {
                    vcVar2 = vcVar9;
                }
                rd2.L(x60Var, vcVar8, xm2VarA5);
                xm2 xm2VarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(um2Var2, a9.c(4280168274L), wn3.b(6.0f)), 6.0f, 2.0f);
                vo voVar = x74.d;
                hk2 hk2VarD2 = cq.d(voVar, false);
                int i7 = e70Var3.P;
                h43 h43VarN6 = e70Var3.n();
                xm2 xm2VarA6 = dk2.A(x60Var, xm2VarK);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar5, hk2VarD2);
                rd2.L(x60Var, vcVar6, h43VarN6);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i7))) {
                    be.p(i7, e70Var3, i7, vcVar2);
                }
                rd2.L(x60Var, vcVar8, xm2VarA6);
                vc vcVar10 = vcVar2;
                s70 s70Var4 = s70Var;
                hb4.b(purchaseRecord.getCategory(), null, a9.c(4288588985L), vk4.r(10), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3456, 0, 131058);
                e70Var3.r(true);
                hb4.b(z34.G0(16, purchaseRecord.getDate()), null, a9.c(4284970888L), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3456, 0, 131058);
                x60 x60Var2 = x60Var;
                e70 e70Var4 = e70Var3;
                e70Var4.r(true);
                if (z34.d0(purchaseRecord.getDetails())) {
                    um2Var = um2Var2;
                    z = false;
                    e70Var4.Y(1265020897);
                } else {
                    e70Var4.Y(1427129910);
                    tb2.b(x60Var2, androidx.compose.foundation.layout.d.f(um2Var2, 4.0f));
                    um2Var = um2Var2;
                    hb4.b(purchaseRecord.getDetails(), null, a9.c(4287603647L), vk4.r(11), null, null, 0L, null, null, 0L, 2, false, 1, 0, null, x60Var, 3456, 3120, 120818);
                    x60Var2 = x60Var;
                    e70Var4 = e70Var4;
                    z = false;
                }
                e70Var4.r(z);
                e70Var4.r(true);
                um2 um2Var3 = um2Var;
                tb2.b(x60Var2, androidx.compose.foundation.layout.d.n(um2Var3, 10.0f));
                w30 w30VarA2 = u30.a(zgVar, x74.y, x60Var2, 48);
                int i8 = e70Var4.P;
                h43 h43VarN7 = e70Var4.n();
                xm2 xm2VarA7 = dk2.A(x60Var2, um2Var3);
                e70Var4.c0();
                if (e70Var4.O) {
                    s70Var2 = s70Var4;
                    e70Var4.m(s70Var2);
                } else {
                    s70Var2 = s70Var4;
                    e70Var4.l0();
                }
                rd2.L(x60Var2, vcVar5, w30VarA2);
                rd2.L(x60Var2, vcVar6, h43VarN7);
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i8))) {
                    vcVar3 = vcVar10;
                    be.p(i8, e70Var4, i8, vcVar3);
                } else {
                    vcVar3 = vcVar10;
                }
                rd2.L(x60Var2, vcVar8, xm2VarA7);
                i23 i23Var = dd0.a;
                vc vcVar11 = vcVar3;
                e70 e70Var5 = e70Var4;
                s70 s70Var5 = s70Var2;
                hb4.b(dd0.a(purchaseRecord.getPrice(), true), null, a9.c(4294956800L), vk4.r(14), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var3, 4.0f));
                String status = purchaseRecord.getStatus();
                switch (status.hashCode()) {
                    case -649603159:
                        e13Var = !status.equals("تم التنفيذ") ? new e13(new c30(a9.b(536851200)), new c30(a9.c(4294947584L))) : new e13(new c30(a9.b(520152694)), new c30(a9.c(4278249078L)));
                        break;
                    case 1594185:
                        if (!status.equals("نشط")) {
                        }
                        break;
                    case 49407022:
                        if (status.equals("ملغى")) {
                            e13Var = new e13(new c30(a9.b(536820528)), new c30(a9.c(4294916912L)));
                            break;
                        }
                        break;
                    case 819513679:
                        if (!status.equals("مرفوض وأُعيد المبلغ")) {
                        }
                        break;
                    case 1531059939:
                        if (!status.equals("مرفوض")) {
                        }
                        break;
                    case 1531573995:
                        if (!status.equals("مكتمل")) {
                        }
                        break;
                }
                long j2 = ((c30) e13Var.a).a;
                long j3 = ((c30) e13Var.b).a;
                xm2 xm2VarK2 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(um2Var3, j2, wn3.b(6.0f)), 6.0f, 2.0f);
                hk2 hk2VarD3 = cq.d(voVar, false);
                int i9 = e70Var5.P;
                h43 h43VarN8 = e70Var5.n();
                xm2 xm2VarA8 = dk2.A(x60Var, xm2VarK2);
                e70Var5.c0();
                if (e70Var5.O) {
                    e70Var5.m(s70Var5);
                } else {
                    e70Var5.l0();
                }
                rd2.L(x60Var, vcVar5, hk2VarD3);
                rd2.L(x60Var, vcVar6, h43VarN8);
                if (e70Var5.O || !rp1.l(e70Var5.N(), Integer.valueOf(i9))) {
                    be.p(i9, e70Var5, i9, vcVar11);
                }
                rd2.L(x60Var, vcVar8, xm2VarA8);
                hb4.b(purchaseRecord.getStatus(), null, j3, vk4.r(10), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 199680, 0, 131026);
                be.r(e70Var5, true, true, true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PurchaseHistoryItemCard$lambda$358(PurchaseRecord purchaseRecord, ka1 ka1Var, int i, x60 x60Var, int i2) {
        PurchaseHistoryItemCard(purchaseRecord, ka1Var, x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:38:0x0110. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0144 A[PHI: r21
      0x0144: PHI (r21v6 tp2) = (r21v2 tp2), (r21v3 tp2), (r21v4 tp2), (r21v5 tp2), (r21v7 tp2) binds: [B:83:0x01ea, B:71:0x01af, B:64:0x018d, B:56:0x016a, B:46:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0147 A[PHI: r21
      0x0147: PHI (r21v9 tp2) = 
      (r21v2 tp2)
      (r21v2 tp2)
      (r21v2 tp2)
      (r21v2 tp2)
      (r21v2 tp2)
      (r21v3 tp2)
      (r21v3 tp2)
      (r21v3 tp2)
      (r21v4 tp2)
      (r21v4 tp2)
      (r21v4 tp2)
      (r21v5 tp2)
      (r21v5 tp2)
      (r21v5 tp2)
      (r21v7 tp2)
      (r21v7 tp2)
      (r21v10 tp2)
     binds: [B:74:0x01b8, B:77:0x01c6, B:79:0x01d2, B:81:0x01de, B:83:0x01ea, B:67:0x0196, B:69:0x01a3, B:71:0x01af, B:59:0x0173, B:62:0x0181, B:64:0x018d, B:51:0x0150, B:54:0x015e, B:56:0x016a, B:44:0x012b, B:46:0x0141, B:39:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PurchaseHistoryScreen(AppViewModel appViewModel, x60 x60Var, int i) {
        tp2 tp2Var;
        tp2 tp2Var2;
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        vc vcVar;
        int i2;
        Iterator it;
        boolean zIsEmpty;
        int i3;
        tp2 tp2Var3;
        boolean z4;
        boolean z5;
        e70 e70Var;
        PurchaseRecord purchaseRecordPurchaseHistoryScreen$lambda$297;
        ah ahVar;
        tp2 tp2Var4;
        e70 e70Var2;
        gd3 gd3Var = gd3.x;
        vc vcVar2 = vc.r;
        zg zgVar = d02.c;
        appViewModel.getClass();
        e70 e70Var3 = (e70) x60Var;
        e70Var3.a0(1269307838);
        if ((((i & 6) == 0 ? i | (e70Var3.i(appViewModel) ? 4 : 2) : i) & 3) == 2 && e70Var3.E()) {
            e70Var3.S();
            i3 = 2;
            e70Var2 = e70Var3;
        } else {
            tp2 tp2VarF = vk4.f(appViewModel.getPurchaseHistory(), e70Var3);
            tp2 tp2VarF2 = vk4.f(appViewModel.getUserProfile(), e70Var3);
            Context context = (Context) e70Var3.l(AndroidCompositionLocals_androidKt.b);
            v10 v10Var = (v10) e70Var3.l(t70.d);
            List<PurchaseRecord> listPurchaseHistoryScreen$lambda$287 = PurchaseHistoryScreen$lambda$287(tp2VarF);
            boolean zI = e70Var3.i(appViewModel) | e70Var3.g(tp2VarF);
            Object objN = e70Var3.N();
            ah ahVar2 = v60.a;
            if (zI || objN == ahVar2) {
                objN = new DrawerScreensKt$PurchaseHistoryScreen$1$1(appViewModel, tp2VarF, null);
                e70Var3.i0(objN);
            }
            qh4.g(e70Var3, (ab1) objN, listPurchaseHistoryScreen$lambda$287);
            Object objN2 = e70Var3.N();
            if (objN2 == ahVar2) {
                objN2 = q92.u("all", gd3Var);
                e70Var3.i0(objN2);
            }
            tp2 tp2Var5 = (tp2) objN2;
            Object objN3 = e70Var3.N();
            if (objN3 == ahVar2) {
                objN3 = q92.u("", gd3Var);
                e70Var3.i0(objN3);
            }
            tp2 tp2Var6 = (tp2) objN3;
            Object objN4 = e70Var3.N();
            if (objN4 == ahVar2) {
                objN4 = q92.u(null, gd3Var);
                e70Var3.i0(objN4);
            }
            tp2 tp2Var7 = (tp2) objN4;
            boolean zG = e70Var3.g(PurchaseHistoryScreen$lambda$294(tp2Var6)) | e70Var3.g(PurchaseHistoryScreen$lambda$287(tp2VarF)) | e70Var3.g(PurchaseHistoryScreen$lambda$291(tp2Var5));
            Object objN5 = e70Var3.N();
            if (zG || objN5 == ahVar2) {
                List<PurchaseRecord> listPurchaseHistoryScreen$lambda$2872 = PurchaseHistoryScreen$lambda$287(tp2VarF);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listPurchaseHistoryScreen$lambda$2872) {
                    PurchaseRecord purchaseRecord = (PurchaseRecord) obj2;
                    String strPurchaseHistoryScreen$lambda$291 = PurchaseHistoryScreen$lambda$291(tp2Var5);
                    switch (strPurchaseHistoryScreen$lambda$291.hashCode()) {
                        case -2000515510:
                            tp2Var2 = tp2VarF;
                            z = !strPurchaseHistoryScreen$lambda$291.equals("numbers") || z34.S(purchaseRecord.getCategory(), "رقم", false) || rp1.l(purchaseRecord.getIconType(), "phone") || z34.S(purchaseRecord.getCategory(), "أداة", false) || rp1.l(purchaseRecord.getIconType(), "tool");
                            break;
                        case -1003761308:
                            tp2Var2 = tp2VarF;
                            if (!strPurchaseHistoryScreen$lambda$291.equals("products") || z34.S(purchaseRecord.getCategory(), "منتج", false) || rp1.l(purchaseRecord.getIconType(), "store")) {
                            }
                            break;
                        case 573750323:
                            tp2Var2 = tp2VarF;
                            if (strPurchaseHistoryScreen$lambda$291.equals("giftcards") && !z34.S(purchaseRecord.getCategory(), "بطاقة", false) && !rp1.l(purchaseRecord.getIconType(), "giftcard")) {
                            }
                            break;
                        case 957948856:
                            tp2Var2 = tp2VarF;
                            if (strPurchaseHistoryScreen$lambda$291.equals("courses") && !z34.S(purchaseRecord.getCategory(), "كورس", false) && !rp1.l(purchaseRecord.getIconType(), "course")) {
                            }
                            break;
                        case 1379209310:
                            if (strPurchaseHistoryScreen$lambda$291.equals("services")) {
                                tp2Var2 = tp2VarF;
                                if (z34.S(purchaseRecord.getCategory(), "خدمة", false) || x20.c0("service", "smm").contains(purchaseRecord.getIconType())) {
                                }
                            }
                        default:
                            tp2Var2 = tp2VarF;
                            break;
                    }
                    if (z34.d0(PurchaseHistoryScreen$lambda$294(tp2Var6))) {
                        z2 = z;
                    } else {
                        z2 = z;
                        if (!z34.S(purchaseRecord.getTitle(), PurchaseHistoryScreen$lambda$294(tp2Var6), true) && !z34.S(purchaseRecord.getCategory(), PurchaseHistoryScreen$lambda$294(tp2Var6), true) && !z34.S(purchaseRecord.getDetails(), PurchaseHistoryScreen$lambda$294(tp2Var6), true)) {
                            z3 = false;
                        }
                        if (!z2 && z3) {
                            arrayList.add(obj2);
                        }
                        tp2VarF = tp2Var2;
                    }
                    z3 = true;
                    if (!z2) {
                    }
                    tp2VarF = tp2Var2;
                }
                tp2Var = tp2VarF;
                e70Var3.i0(arrayList);
                obj = arrayList;
            } else {
                tp2Var = tp2VarF;
                obj = objN5;
            }
            List list = (List) obj;
            boolean zG2 = e70Var3.g(PurchaseHistoryScreen$lambda$287(tp2Var));
            Object objN6 = e70Var3.N();
            if (zG2 || objN6 == ahVar2) {
                Iterator<T> it2 = PurchaseHistoryScreen$lambda$287(tp2Var).iterator();
                double price = 0.0d;
                while (it2.hasNext()) {
                    price = ((PurchaseRecord) it2.next()).getPrice() + price;
                }
                objN6 = Double.valueOf(price);
                e70Var3.i0(objN6);
            }
            double dDoubleValue = ((Number) objN6).doubleValue();
            xm2 xm2VarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.c, a9.c(4278849309L), fg4.g), 16.0f, 16.0f, 16.0f, 16.0f);
            w30 w30VarA = u30.a(zgVar, x74.w, e70Var3, 0);
            int i4 = e70Var3.P;
            h43 h43VarN = e70Var3.n();
            xm2 xm2VarA = dk2.A(e70Var3, xm2VarM);
            s60.h.getClass();
            s70 s70Var = r60.b;
            e70Var3.c0();
            if (e70Var3.O) {
                e70Var3.m(s70Var);
            } else {
                e70Var3.l0();
            }
            vc vcVar3 = r60.e;
            rd2.L(e70Var3, vcVar3, w30VarA);
            vc vcVar4 = r60.d;
            rd2.L(e70Var3, vcVar4, h43VarN);
            vc vcVar5 = r60.f;
            if (e70Var3.O) {
                vcVar = vcVar3;
            } else {
                vcVar = vcVar3;
                if (!rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                }
                vc vcVar6 = r60.c;
                rd2.L(e70Var3, vcVar6, xm2VarA);
                um2 um2Var = um2.a;
                tp2 tp2Var8 = tp2Var5;
                ah ahVar3 = ahVar2;
                vc vcVar7 = vcVar;
                float f = 1.0f;
                s64.a(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), wn3.b(16.0f), a9.c(4279246134L), 0L, 0.0f, tg0.J(1.0f, a9.c(4280168274L)), rp1.P(1592551693, new ms0(dDoubleValue, tp2VarF2), e70Var3), e70Var3, 14156166, 56);
                tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                xm2 xm2VarJ = dk2.j(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), new androidx.compose.foundation.d(ka2.G(e70Var3), false));
                ao3 ao3VarA = zn3.a(new ch(8.0f, true, vcVar2), x74.t, e70Var3, 6);
                i2 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(e70Var3, xm2VarJ);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.l0();
                } else {
                    e70Var3.m(s70Var);
                }
                rd2.L(e70Var3, vcVar7, ao3VarA);
                rd2.L(e70Var3, vcVar4, h43VarN2);
                if (!e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar5);
                }
                rd2.L(e70Var3, vcVar6, xm2VarA2);
                List listC0 = x20.c0(new e13("all", hl2.i(PurchaseHistoryScreen$lambda$287(tp2Var).size(), "الكل (", ")")), new e13("services", "الخدمات وSMM"), new e13("products", "المنتجات"), new e13("courses", "الكورسات"), new e13("numbers", "الأرقام والأدوات"), new e13("giftcards", "البطاقات"));
                e70Var3.Y(-1883192512);
                it = listC0.iterator();
                while (it.hasNext()) {
                    e13 e13Var = (e13) it.next();
                    String str = (String) e13Var.a;
                    String str2 = (String) e13Var.b;
                    boolean zL = rp1.l(PurchaseHistoryScreen$lambda$291(tp2Var8), str);
                    vn3 vn3VarB = wn3.b(10.0f);
                    long jC = zL ? a9.c(4280171146L) : a9.c(4279246134L);
                    xp xpVarJ = tg0.J(f, zL ? a9.c(4282090230L) : a9.c(4280168274L));
                    boolean zG3 = e70Var3.g(str);
                    Object objN7 = e70Var3.N();
                    if (zG3) {
                        ahVar = ahVar3;
                    } else {
                        ahVar = ahVar3;
                        if (objN7 != ahVar) {
                            tp2Var4 = tp2Var8;
                        }
                        ahVar3 = ahVar;
                        s64.a(androidx.compose.foundation.a.f(um2Var, false, null, (ka1) objN7, 7), vn3VarB, jC, 0L, 0.0f, xpVarJ, rp1.P(-1788883450, new ns0(zL, 0, str2), e70Var3), e70Var3, 12582912, 56);
                        it = it;
                        tp2Var8 = tp2Var4;
                        f = 1.0f;
                    }
                    tp2Var4 = tp2Var8;
                    objN7 = new fs0(str, tp2Var4, 1);
                    e70Var3.i0(objN7);
                    ahVar3 = ahVar;
                    s64.a(androidx.compose.foundation.a.f(um2Var, false, null, (ka1) objN7, 7), vn3VarB, jC, 0L, 0.0f, xpVarJ, rp1.P(-1788883450, new ns0(zL, 0, str2), e70Var3), e70Var3, 12582912, 56);
                    it = it;
                    tp2Var8 = tp2Var4;
                    f = 1.0f;
                }
                ah ahVar4 = ahVar3;
                e70Var3.r(false);
                e70Var3.r(true);
                tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                zIsEmpty = list.isEmpty();
                y30 y30Var = y30.a;
                if (zIsEmpty) {
                    i3 = 2;
                    e70Var3.Y(2020183130);
                    xm2 xm2VarB = y30Var.b(um2Var, 1.0f, true);
                    ch chVar = new ch(10.0f, true, vcVar2);
                    boolean zI2 = e70Var3.i(list);
                    Object objN8 = e70Var3.N();
                    if (zI2 || objN8 == ahVar4) {
                        tp2Var3 = tp2Var7;
                        objN8 = new os0(list, tp2Var3, 0);
                        e70Var3.i0(objN8);
                    } else {
                        tp2Var3 = tp2Var7;
                    }
                    d02.e(xm2VarB, null, null, chVar, null, null, false, (ma1) objN8, e70Var3, 24576, 238);
                    e70 e70Var4 = e70Var3;
                    z4 = false;
                    e70Var4.r(false);
                    z5 = true;
                    e70Var = e70Var4;
                } else {
                    e70Var3.Y(2018420997);
                    xm2 xm2VarD = androidx.compose.foundation.layout.d.d(y30Var.b(um2Var, 1.0f, true), 1.0f);
                    vo voVar = x74.o;
                    hk2 hk2VarD = cq.d(voVar, false);
                    int i5 = e70Var3.P;
                    h43 h43VarN3 = e70Var3.n();
                    xm2 xm2VarA3 = dk2.A(e70Var3, xm2VarD);
                    s60.h.getClass();
                    s70 s70Var2 = r60.b;
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var2);
                    } else {
                        e70Var3.l0();
                    }
                    vc vcVar8 = r60.e;
                    rd2.L(e70Var3, vcVar8, hk2VarD);
                    vc vcVar9 = r60.d;
                    rd2.L(e70Var3, vcVar9, h43VarN3);
                    vc vcVar10 = r60.f;
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i5))) {
                        be.p(i5, e70Var3, i5, vcVar10);
                    }
                    vc vcVar11 = r60.c;
                    rd2.L(e70Var3, vcVar11, xm2VarA3);
                    w30 w30VarA2 = u30.a(zgVar, x74.x, e70Var3, 48);
                    int i6 = e70Var3.P;
                    h43 h43VarN4 = e70Var3.n();
                    xm2 xm2VarA4 = dk2.A(e70Var3, um2Var);
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var2);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(e70Var3, vcVar8, w30VarA2);
                    rd2.L(e70Var3, vcVar9, h43VarN4);
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i6))) {
                        be.p(i6, e70Var3, i6, vcVar10);
                    }
                    rd2.L(e70Var3, vcVar11, xm2VarA4);
                    xm2 xm2VarK = androidx.compose.foundation.layout.d.k(um2Var, 76.0f);
                    long jC2 = a9.c(4279246134L);
                    vn3 vn3Var = wn3.a;
                    xm2 xm2VarH = iy.h(androidx.compose.foundation.a.b(xm2VarK, jC2, vn3Var), 1.0f, a9.c(4280168274L), vn3Var);
                    hk2 hk2VarD2 = cq.d(voVar, false);
                    int i7 = e70Var3.P;
                    h43 h43VarN5 = e70Var3.n();
                    xm2 xm2VarA5 = dk2.A(e70Var3, xm2VarH);
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var2);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(e70Var3, vcVar8, hk2VarD2);
                    rd2.L(e70Var3, vcVar9, h43VarN5);
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i7))) {
                        be.p(i7, e70Var3, i7, vcVar10);
                    }
                    rd2.L(e70Var3, vcVar11, xm2VarA5);
                    nj1.a(ha2.k(), null, androidx.compose.foundation.layout.d.k(um2Var, 38.0f), a9.c(4284970888L), e70Var3, 3504, 0);
                    s00.t(e70Var3, true, um2Var, 14.0f, e70Var3);
                    hb4.b(PurchaseHistoryScreen$lambda$294(tp2Var6).length() > 0 ? "لا توجد نتائج تطابق بحثك" : "سجل مشترياتك فارغ حالياً", null, c30.d, vk4.r(16), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var3, 200064, 0, 131026);
                    tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var, 6.0f));
                    i3 = 2;
                    hb4.b(PurchaseHistoryScreen$lambda$294(tp2Var6).length() > 0 ? "جرب البحث بكلمات أخرى" : "أي منتج أو كورس أو خدمة تشتريها ستظهر هنا تلقائياً مع كافة تفاصيلها", androidx.compose.foundation.layout.a.l(um2Var, 24.0f, 0.0f, 2), a9.c(4287603647L), vk4.r(12), null, null, 0L, null, new b94(3), 0L, 0, false, 0, 0, null, e70Var3, 3504, 0, 130544);
                    e70 e70Var5 = e70Var3;
                    z5 = true;
                    z4 = false;
                    be.r(e70Var5, true, true, false);
                    tp2Var3 = tp2Var7;
                    e70Var = e70Var5;
                }
                e70Var.r(z5);
                purchaseRecordPurchaseHistoryScreen$lambda$297 = PurchaseHistoryScreen$lambda$297(tp2Var3);
                if (purchaseRecordPurchaseHistoryScreen$lambda$297 != null) {
                    e70Var.Y(1066759632);
                } else {
                    e70Var.Y(1066759633);
                    Object objN9 = e70Var.N();
                    if (objN9 == ahVar4) {
                        objN9 = new ak(17, tp2Var3);
                        e70Var.i0(objN9);
                    }
                    qh4.b((ka1) objN9, null, rp1.P(-1335237806, new qs0(purchaseRecordPurchaseHistoryScreen$lambda$297, tp2Var3, v10Var, context, 0), e70Var), e70Var, 390, 2);
                    z4 = false;
                }
                e70Var.r(z4);
                e70Var2 = e70Var;
            }
            be.p(i4, e70Var3, i4, vcVar5);
            vc vcVar62 = r60.c;
            rd2.L(e70Var3, vcVar62, xm2VarA);
            um2 um2Var2 = um2.a;
            tp2 tp2Var82 = tp2Var5;
            ah ahVar32 = ahVar2;
            vc vcVar72 = vcVar;
            float f2 = 1.0f;
            s64.a(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), wn3.b(16.0f), a9.c(4279246134L), 0L, 0.0f, tg0.J(1.0f, a9.c(4280168274L)), rp1.P(1592551693, new ms0(dDoubleValue, tp2VarF2), e70Var3), e70Var3, 14156166, 56);
            tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var2, 12.0f));
            xm2 xm2VarJ2 = dk2.j(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), new androidx.compose.foundation.d(ka2.G(e70Var3), false));
            ao3 ao3VarA2 = zn3.a(new ch(8.0f, true, vcVar2), x74.t, e70Var3, 6);
            i2 = e70Var3.P;
            h43 h43VarN22 = e70Var3.n();
            xm2 xm2VarA22 = dk2.A(e70Var3, xm2VarJ2);
            e70Var3.c0();
            if (e70Var3.O) {
            }
            rd2.L(e70Var3, vcVar72, ao3VarA2);
            rd2.L(e70Var3, vcVar4, h43VarN22);
            if (!e70Var3.O) {
                be.p(i2, e70Var3, i2, vcVar5);
                rd2.L(e70Var3, vcVar62, xm2VarA22);
                List listC02 = x20.c0(new e13("all", hl2.i(PurchaseHistoryScreen$lambda$287(tp2Var).size(), "الكل (", ")")), new e13("services", "الخدمات وSMM"), new e13("products", "المنتجات"), new e13("courses", "الكورسات"), new e13("numbers", "الأرقام والأدوات"), new e13("giftcards", "البطاقات"));
                e70Var3.Y(-1883192512);
                it = listC02.iterator();
                while (it.hasNext()) {
                }
                ah ahVar42 = ahVar32;
                e70Var3.r(false);
                e70Var3.r(true);
                tb2.b(e70Var3, androidx.compose.foundation.layout.d.f(um2Var2, 12.0f));
                zIsEmpty = list.isEmpty();
                y30 y30Var2 = y30.a;
                if (zIsEmpty) {
                }
                e70Var.r(z5);
                purchaseRecordPurchaseHistoryScreen$lambda$297 = PurchaseHistoryScreen$lambda$297(tp2Var3);
                if (purchaseRecordPurchaseHistoryScreen$lambda$297 != null) {
                }
                e70Var.r(z4);
                e70Var2 = e70Var;
            }
        }
        jg3 jg3VarV = e70Var2.v();
        if (jg3VarV != null) {
            jg3VarV.d = new ds0(i, i3, appViewModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<PurchaseRecord> PurchaseHistoryScreen$lambda$287(k24 k24Var) {
        return (List) k24Var.getValue();
    }

    private static final UserProfile PurchaseHistoryScreen$lambda$288(k24 k24Var) {
        return (UserProfile) k24Var.getValue();
    }

    private static final String PurchaseHistoryScreen$lambda$291(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String PurchaseHistoryScreen$lambda$294(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final PurchaseRecord PurchaseHistoryScreen$lambda$297(tp2 tp2Var) {
        return (PurchaseRecord) tp2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 PurchaseHistoryScreen$lambda$321$lambda$307(double d, k24 k24Var, x60 x60Var, int i) {
        s70 s70Var;
        vc vcVar;
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 14.0f);
                ao3 ao3VarA = zn3.a(d02.f, x74.u, x60Var, 54);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarJ);
                s60.h.getClass();
                s70 s70Var2 = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var2);
                } else {
                    e70Var3.l0();
                }
                vc vcVar2 = r60.e;
                rd2.L(x60Var, vcVar2, ao3VarA);
                vc vcVar3 = r60.d;
                rd2.L(x60Var, vcVar3, h43VarN);
                vc vcVar4 = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar4);
                }
                vc vcVar5 = r60.c;
                rd2.L(x60Var, vcVar5, xm2VarA);
                zg zgVar = d02.c;
                w30 w30VarA = u30.a(zgVar, x74.w, x60Var, 0);
                int i3 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(x60Var, um2Var);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var2);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar2, w30VarA);
                rd2.L(x60Var, vcVar3, h43VarN2);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var3, i3, vcVar4);
                }
                rd2.L(x60Var, vcVar5, xm2VarA2);
                hb4.b("إجمالي المشتريات", null, a9.c(4287603647L), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131058);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                hb4.b(dd0.a(d, false), null, a9.c(4294956800L), vk4.r(18), j71.n, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                e70Var3.r(true);
                xm2 xm2VarN = androidx.compose.foundation.layout.d.n(androidx.compose.foundation.layout.d.f(um2Var, 36.0f), 1.0f);
                long jC = a9.c(4280168274L);
                y23 y23Var = fg4.g;
                cq.a(androidx.compose.foundation.a.b(xm2VarN, jC, y23Var), x60Var, 6);
                w30 w30VarA2 = u30.a(zgVar, x74.x, x60Var, 48);
                int i4 = e70Var3.P;
                h43 h43VarN3 = e70Var3.n();
                xm2 xm2VarA3 = dk2.A(x60Var, um2Var);
                e70Var3.c0();
                if (e70Var3.O) {
                    s70Var = s70Var2;
                    e70Var3.m(s70Var);
                } else {
                    s70Var = s70Var2;
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar2, w30VarA2);
                rd2.L(x60Var, vcVar3, h43VarN3);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                    vcVar = vcVar4;
                    be.p(i4, e70Var3, i4, vcVar);
                } else {
                    vcVar = vcVar4;
                }
                rd2.L(x60Var, vcVar5, xm2VarA3);
                vc vcVar6 = vcVar;
                s70 s70Var3 = s70Var;
                hb4.b("مستوى الحساب", null, a9.c(4287603647L), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131058);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                String strH = PurchaseHistoryScreen$lambda$288(k24Var).getVipLevel() > 0 ? s00.h(PurchaseHistoryScreen$lambda$288(k24Var).getVipLevel(), "VIP ") : "عضو عادي";
                long jC2 = PurchaseHistoryScreen$lambda$288(k24Var).getVipLevel() > 0 ? a9.c(4294918273L) : c30.d;
                j71 j71Var = j71.f;
                hb4.b(strH, null, jC2, vk4.r(14), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 199680, 0, 131026);
                e70Var3.r(true);
                cq.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.n(androidx.compose.foundation.layout.d.f(um2Var, 36.0f), 1.0f), a9.c(4280168274L), y23Var), x60Var, 6);
                w30 w30VarA3 = u30.a(zgVar, x74.y, x60Var, 48);
                int i5 = e70Var3.P;
                h43 h43VarN4 = e70Var3.n();
                xm2 xm2VarA4 = dk2.A(x60Var, um2Var);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var3);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar2, w30VarA3);
                rd2.L(x60Var, vcVar3, h43VarN4);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var3, i5, vcVar6);
                }
                rd2.L(x60Var, vcVar5, xm2VarA4);
                hb4.b("رصيدك الحالي", null, a9.c(4287603647L), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131058);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                hb4.b(dd0.a(PurchaseHistoryScreen$lambda$288(k24Var).getBalance(), false), null, a9.c(4278249078L), vk4.r(15), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                e70Var3.r(true);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PurchaseHistoryScreen$lambda$321$lambda$312$lambda$311$lambda$309$lambda$308(String str, tp2 tp2Var) {
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 PurchaseHistoryScreen$lambda$321$lambda$312$lambda$311$lambda$310(boolean z, String str, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                hb4.b(str, androidx.compose.foundation.layout.a.k(um2.a, 12.0f, 6.0f), z ? c30.d : a9.c(4288588985L), vk4.r(12), z ? j71.f : j71.c, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3120, 0, 131024);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PurchaseHistoryScreen$lambda$321$lambda$320$lambda$319(List list, tp2 tp2Var, a72 a72Var) {
        a72Var.getClass();
        t62 t62Var = (t62) a72Var;
        t62Var.R(list.size(), new DrawerScreensKt$PurchaseHistoryScreen$lambda$321$lambda$320$lambda$319$$inlined$items$default$2(new ua0(10), list), new DrawerScreensKt$PurchaseHistoryScreen$lambda$321$lambda$320$lambda$319$$inlined$items$default$3(DrawerScreensKt$PurchaseHistoryScreen$lambda$321$lambda$320$lambda$319$$inlined$items$default$1.INSTANCE, list), new v50(true, -632812321, new DrawerScreensKt$PurchaseHistoryScreen$lambda$321$lambda$320$lambda$319$$inlined$items$default$4(list, tp2Var)));
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object PurchaseHistoryScreen$lambda$321$lambda$320$lambda$319$lambda$316(PurchaseRecord purchaseRecord) {
        purchaseRecord.getClass();
        return purchaseRecord.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PurchaseHistoryScreen$lambda$340$lambda$323$lambda$322(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 PurchaseHistoryScreen$lambda$340$lambda$339(PurchaseRecord purchaseRecord, tp2 tp2Var, v10 v10Var, Context context, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                s64.a(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(um2.a, 1.0f), 8.0f), wn3.b(20.0f), a9.c(4279179823L), 0L, 0.0f, tg0.J(1.2f, a9.c(4280762478L)), rp1.P(-288694931, new qs0(purchaseRecord, tp2Var, v10Var, context, 1), x60Var), x60Var, 14156166, 56);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 PurchaseHistoryScreen$lambda$340$lambda$339$lambda$338(PurchaseRecord purchaseRecord, tp2 tp2Var, v10 v10Var, Context context, x60 x60Var, int i) {
        e70 e70Var;
        vc vcVar;
        long jC;
        float f;
        boolean z;
        e70 e70Var2;
        if ((i & 3) == 2) {
            e70 e70Var3 = (e70) x60Var;
            if (e70Var3.E()) {
                e70Var3.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 20.0f);
                zg zgVar = d02.c;
                to toVar = x74.w;
                w30 w30VarA = u30.a(zgVar, toVar, x60Var, 0);
                e70 e70Var4 = (e70) x60Var;
                int i2 = e70Var4.P;
                h43 h43VarN = e70Var4.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarJ);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var5 = (e70) x60Var;
                e70Var5.c0();
                if (e70Var5.O) {
                    e70Var5.m(s70Var);
                } else {
                    e70Var5.l0();
                }
                vc vcVar2 = r60.e;
                rd2.L(x60Var, vcVar2, w30VarA);
                vc vcVar3 = r60.d;
                rd2.L(x60Var, vcVar3, h43VarN);
                vc vcVar4 = r60.f;
                if (e70Var5.O || !rp1.l(e70Var5.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var5, i2, vcVar4);
                }
                vc vcVar5 = r60.c;
                rd2.L(x60Var, vcVar5, xm2VarA);
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ah ahVar = d02.f;
                uo uoVar = x74.u;
                ao3 ao3VarA = zn3.a(ahVar, uoVar, x60Var, 54);
                int i3 = e70Var5.P;
                h43 h43VarN2 = e70Var5.n();
                xm2 xm2VarA2 = dk2.A(x60Var, xm2VarD);
                e70Var5.c0();
                if (e70Var5.O) {
                    e70Var5.m(s70Var);
                } else {
                    e70Var5.l0();
                }
                rd2.L(x60Var, vcVar2, ao3VarA);
                rd2.L(x60Var, vcVar3, h43VarN2);
                if (e70Var5.O || !rp1.l(e70Var5.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var5, i3, vcVar4);
                }
                rd2.L(x60Var, vcVar5, xm2VarA2);
                long j = c30.d;
                j71 j71Var = j71.f;
                hb4.b("تفاصيل الطلب / الشراء", null, j, vk4.r(17), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200070, 0, 131026);
                Object objN = e70Var5.N();
                ah ahVar2 = v60.a;
                if (objN == ahVar2) {
                    objN = new ak(13, tp2Var);
                    e70Var = e70Var5;
                    e70Var.i0(objN);
                } else {
                    e70Var = e70Var5;
                }
                xm2 xm2VarK = androidx.compose.foundation.layout.d.k(um2Var, 28.0f);
                ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt = ComposableSingletons$DrawerScreensKt.INSTANCE;
                e70 e70Var6 = e70Var;
                tg0.O((ka1) objN, xm2VarK, false, null, composableSingletons$DrawerScreensKt.m79getLambda$1706432426$app(), x60Var, 196662, 28);
                s00.s(e70Var6, true, um2Var, 14.0f, x60Var);
                xm2 xm2VarJ2 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), a9.c(4279510082L), wn3.b(14.0f)), 12.0f);
                ao3 ao3VarA2 = zn3.a(d02.a, uoVar, x60Var, 48);
                int i4 = e70Var6.P;
                h43 h43VarN3 = e70Var6.n();
                xm2 xm2VarA3 = dk2.A(x60Var, xm2VarJ2);
                e70Var6.c0();
                if (e70Var6.O) {
                    e70Var6.m(s70Var);
                } else {
                    e70Var6.l0();
                }
                rd2.L(x60Var, vcVar2, ao3VarA2);
                rd2.L(x60Var, vcVar3, h43VarN3);
                if (e70Var6.O || !rp1.l(e70Var6.N(), Integer.valueOf(i4))) {
                    vcVar = vcVar4;
                    be.p(i4, e70Var6, i4, vcVar);
                } else {
                    vcVar = vcVar4;
                }
                rd2.L(x60Var, vcVar5, xm2VarA3);
                xm2 xm2VarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, 44.0f), a9.c(4280171146L), wn3.b(12.0f));
                hk2 hk2VarD = cq.d(x74.o, false);
                int i5 = e70Var6.P;
                h43 h43VarN4 = e70Var6.n();
                xm2 xm2VarA4 = dk2.A(x60Var, xm2VarB);
                e70Var6.c0();
                if (e70Var6.O) {
                    e70Var6.m(s70Var);
                } else {
                    e70Var6.l0();
                }
                rd2.L(x60Var, vcVar2, hk2VarD);
                rd2.L(x60Var, vcVar3, h43VarN4);
                if (e70Var6.O || !rp1.l(e70Var6.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var6, i5, vcVar);
                }
                rd2.L(x60Var, vcVar5, xm2VarA4);
                vc vcVar6 = vcVar;
                nj1.a(getPurchaseCategoryIcon(purchaseRecord.getIconType()), null, androidx.compose.foundation.layout.d.k(um2Var, 24.0f), a9.c(4278248959L), x60Var, 3504, 0);
                e70Var6.r(true);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var, 12.0f));
                co3 co3Var = co3.a;
                xm2 xm2VarB2 = co3Var.b(1.0f, true);
                w30 w30VarA2 = u30.a(zgVar, toVar, x60Var, 0);
                int i6 = e70Var6.P;
                h43 h43VarN5 = e70Var6.n();
                xm2 xm2VarA5 = dk2.A(x60Var, xm2VarB2);
                e70Var6.c0();
                if (e70Var6.O) {
                    e70Var6.m(s70Var);
                } else {
                    e70Var6.l0();
                }
                rd2.L(x60Var, vcVar2, w30VarA2);
                rd2.L(x60Var, vcVar3, h43VarN5);
                if (e70Var6.O || !rp1.l(e70Var6.N(), Integer.valueOf(i6))) {
                    be.p(i6, e70Var6, i6, vcVar6);
                }
                rd2.L(x60Var, vcVar5, xm2VarA5);
                int i7 = 1;
                hb4.b(purchaseRecord.getTitle(), null, j, vk4.r(14), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                hb4.b(purchaseRecord.getCategory(), null, a9.c(4278248959L), vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3456, 0, 131058);
                e70Var6.r(true);
                e70Var6.r(true);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 14.0f));
                String upperCase = z34.G0(8, purchaseRecord.getId()).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                m166DetailRowcf5BqRc("رقم المعاملة:", "#".concat(upperCase), 0L, false, x60Var, 6, 12);
                m166DetailRowcf5BqRc("تاريخ وتوقيت الشراء:", purchaseRecord.getDate(), 0L, false, x60Var, 6, 12);
                i23 i23Var = dd0.a;
                m166DetailRowcf5BqRc("السعر المدفوع:", dd0.a(purchaseRecord.getPrice(), true), a9.c(4294956800L), true, x60Var, 3462, 0);
                String status = purchaseRecord.getStatus();
                switch (status.hashCode()) {
                    case -649603159:
                        jC = !status.equals("تم التنفيذ") ? a9.c(4294947584L) : a9.c(4278249078L);
                        break;
                    case 1594185:
                        if (!status.equals("نشط")) {
                        }
                        break;
                    case 49407022:
                        if (status.equals("ملغى")) {
                            jC = a9.c(4294916912L);
                            break;
                        }
                        break;
                    case 819513679:
                        if (!status.equals("مرفوض وأُعيد المبلغ")) {
                        }
                        break;
                    case 1531059939:
                        if (!status.equals("مرفوض")) {
                        }
                        break;
                    case 1531573995:
                        if (!status.equals("مكتمل")) {
                        }
                        break;
                }
                x60 x60Var2 = x60Var;
                m166DetailRowcf5BqRc("حالة الطلب:", purchaseRecord.getStatus(), jC, true, x60Var2, 3078, 0);
                if (z34.d0(purchaseRecord.getDetails())) {
                    f = 10.0f;
                    z = false;
                    e70Var6.Y(-36828213);
                } else {
                    e70Var6.Y(118186295);
                    tb2.b(x60Var2, androidx.compose.foundation.layout.d.f(um2Var, 8.0f));
                    f = 10.0f;
                    hb4.b("بيانات ومعلومات الطلب:", null, a9.c(4287603647L), vk4.r(12), j71.d, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200070, 0, 131026);
                    tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 6.0f));
                    s64.a(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), wn3.b(10.0f), a9.c(4278651668L), 0L, 0.0f, tg0.J(1.0f, a9.c(4280168274L)), rp1.P(582977089, new es0(purchaseRecord, i7), x60Var), x60Var, 14156166, 56);
                    x60Var2 = x60Var;
                    z = false;
                }
                e70Var6.r(z);
                tb2.b(x60Var2, androidx.compose.foundation.layout.d.f(um2Var, 20.0f));
                xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ao3 ao3VarA3 = zn3.a(new ch(f, true, vc.r), x74.t, x60Var2, 6);
                int i8 = e70Var6.P;
                h43 h43VarN6 = e70Var6.n();
                xm2 xm2VarA6 = dk2.A(x60Var2, xm2VarD2);
                e70Var6.c0();
                if (e70Var6.O) {
                    e70Var6.m(s70Var);
                } else {
                    e70Var6.l0();
                }
                rd2.L(x60Var2, vcVar2, ao3VarA3);
                rd2.L(x60Var2, vcVar3, h43VarN6);
                if (e70Var6.O || !rp1.l(e70Var6.N(), Integer.valueOf(i8))) {
                    be.p(i8, e70Var6, i8, vcVar6);
                }
                rd2.L(x60Var2, vcVar5, xm2VarA6);
                c03 c03Var = rs.a;
                qs qsVarA = rs.a(a9.c(4280171146L), 0L, 0L, x60Var, 14);
                vn3 vn3VarB = wn3.b(12.0f);
                xm2 xm2VarB3 = co3Var.b(1.0f, true);
                boolean zG = e70Var6.g(purchaseRecord) | e70Var6.i(v10Var) | e70Var6.i(context);
                Object objN2 = e70Var6.N();
                if (zG || objN2 == ahVar2) {
                    objN2 = new ok(purchaseRecord, v10Var, context, 3);
                    e70Var6.i0(objN2);
                }
                x20.a((ka1) objN2, xm2VarB3, false, vn3VarB, qsVarA, null, null, null, composableSingletons$DrawerScreensKt.getLambda$43142507$app(), x60Var, 805306368, 484);
                qs qsVarA2 = rs.a(a9.c(4280762478L), 0L, 0L, x60Var, 14);
                vn3 vn3VarB2 = wn3.b(12.0f);
                xm2 xm2VarB4 = co3Var.b(1.0f, true);
                Object objN3 = e70Var6.N();
                if (objN3 == ahVar2) {
                    objN3 = new ak(15, tp2Var);
                    e70Var2 = e70Var6;
                    e70Var2.i0(objN3);
                } else {
                    e70Var2 = e70Var6;
                }
                x20.a((ka1) objN3, xm2VarB4, false, vn3VarB2, qsVarA2, null, null, null, composableSingletons$DrawerScreensKt.getLambda$672048404$app(), x60Var, 805306374, 484);
                e70Var2.r(true);
                e70Var2.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PurchaseHistoryScreen$lambda$340$lambda$339$lambda$338$lambda$337$lambda$326$lambda$325$lambda$324(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 PurchaseHistoryScreen$lambda$340$lambda$339$lambda$338$lambda$337$lambda$331(PurchaseRecord purchaseRecord, x60 x60Var, int i) {
        int i2 = 2;
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                bd2.b(null, rp1.P(-306648732, new es0(purchaseRecord, i2), x60Var), x60Var, 48);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 PurchaseHistoryScreen$lambda$340$lambda$339$lambda$338$lambda$337$lambda$331$lambda$330(PurchaseRecord purchaseRecord, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                hb4.b(purchaseRecord.getDetails(), androidx.compose.foundation.layout.a.j(um2.a, 12.0f), a9.c(4293060848L), vk4.r(13), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3504, 0, 131056);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PurchaseHistoryScreen$lambda$340$lambda$339$lambda$338$lambda$337$lambda$336$lambda$333$lambda$332(PurchaseRecord purchaseRecord, v10 v10Var, Context context) {
        String title = purchaseRecord.getTitle();
        String category = purchaseRecord.getCategory();
        i23 i23Var = dd0.a;
        String strA = dd0.a(purchaseRecord.getPrice(), true);
        String date = purchaseRecord.getDate();
        String status = purchaseRecord.getStatus();
        String details = purchaseRecord.getDetails();
        StringBuilder sbQ = s00.q("المنتج: ", title, "\nالقسم: ", category, "\nالسعر: ");
        be.w(sbQ, strA, "\nالتاريخ: ", date, "\nالحالة: ");
        ((l7) v10Var).a(new se(6, hl2.p(sbQ, status, "\nالتفاصيل: ", details), null));
        Toast.makeText(context, "تم نسخ تفاصيل الشراء بنجاح 📋", 0).show();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PurchaseHistoryScreen$lambda$340$lambda$339$lambda$338$lambda$337$lambda$336$lambda$335$lambda$334(tp2 tp2Var) {
        tp2Var.setValue(null);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 PurchaseHistoryScreen$lambda$341(AppViewModel appViewModel, int i, x60 x60Var, int i2) {
        PurchaseHistoryScreen(appViewModel, x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x09c9  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0a76  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0b1b  */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RechargeScreen(final AppViewModel appViewModel, ka1 ka1Var, x60 x60Var, int i, int i2) {
        ka1 ka1Var2;
        int i3;
        ah ahVar;
        ka1 ka1Var3;
        Object objN;
        Object objN2;
        Object objN3;
        final tp2 tp2Var;
        Object objN4;
        final tp2 tp2Var2;
        Object objN5;
        final tp2 tp2Var3;
        Object objN6;
        Object objN7;
        tp2 tp2Var4;
        Object objN8;
        final na0 na0Var;
        Object objN9;
        String strRechargeScreen$lambda$144;
        List listB0;
        final Context context;
        boolean zI;
        tp2 tp2Var5;
        Object obj;
        tp2 tp2Var6;
        tp2 tp2Var7;
        tp2 tp2Var8;
        int i4;
        vc vcVar;
        final tp2 tp2Var9;
        String str;
        long jC;
        float f;
        final int i5;
        boolean z;
        um2 um2Var;
        e70 e70Var;
        float f2;
        boolean z2;
        AppViewModel appViewModel2;
        boolean zI2;
        Object objN10;
        boolean z3;
        ka1 ka1Var4;
        vc vcVar2;
        ah ahVar2;
        vc vcVar3;
        tp2 tp2Var10;
        boolean z4;
        ah ahVar3;
        vc vcVar4;
        Object objN11;
        tp2 tp2Var11;
        int i6;
        vc vcVar5;
        Object objN12;
        vc vcVar6;
        Object objN13;
        int i7;
        Object objN14;
        Object objN15;
        jg3 jg3VarV;
        gd3 gd3Var = gd3.x;
        vc vcVar7 = vc.r;
        appViewModel.getClass();
        e70 e70Var2 = (e70) x60Var;
        e70Var2.a0(-823249062);
        int i8 = (i & 6) == 0 ? i | (e70Var2.i(appViewModel) ? 4 : 2) : i;
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                ka1Var2 = ka1Var;
                i8 |= e70Var2.i(ka1Var2) ? 32 : 16;
            }
            i3 = i8;
            if ((i3 & 19) == 18 || !e70Var2.E()) {
                ahVar = v60.a;
                if (i9 == 0) {
                    Object objN16 = e70Var2.N();
                    if (objN16 == ahVar) {
                        objN16 = new n2(28);
                        e70Var2.i0(objN16);
                    }
                    ka1Var3 = (ka1) objN16;
                } else {
                    ka1Var3 = ka1Var2;
                }
                tp2 tp2VarF = vk4.f(appViewModel.getUserProfile(), e70Var2);
                tp2 tp2VarF2 = vk4.f(appViewModel.getPaymentCredentials(), e70Var2);
                objN = e70Var2.N();
                if (objN == ahVar) {
                    objN = q92.u("5", gd3Var);
                    e70Var2.i0(objN);
                }
                final tp2 tp2Var12 = (tp2) objN;
                objN2 = e70Var2.N();
                if (objN2 == ahVar) {
                    objN2 = q92.u("بينانس Pay 🪙", gd3Var);
                    e70Var2.i0(objN2);
                }
                final tp2 tp2Var13 = (tp2) objN2;
                objN3 = e70Var2.N();
                if (objN3 == ahVar) {
                    objN3 = q92.u(null, gd3Var);
                    e70Var2.i0(objN3);
                }
                tp2Var = (tp2) objN3;
                objN4 = e70Var2.N();
                if (objN4 == ahVar) {
                    objN4 = q92.u("", gd3Var);
                    e70Var2.i0(objN4);
                }
                tp2Var2 = (tp2) objN4;
                objN5 = e70Var2.N();
                if (objN5 == ahVar) {
                    objN5 = q92.u(Boolean.FALSE, gd3Var);
                    e70Var2.i0(objN5);
                }
                tp2Var3 = (tp2) objN5;
                objN6 = e70Var2.N();
                if (objN6 == ahVar) {
                    objN6 = q92.u(0L, gd3Var);
                    e70Var2.i0(objN6);
                }
                tp2 tp2Var14 = (tp2) objN6;
                objN7 = e70Var2.N();
                if (objN7 == ahVar) {
                    objN7 = q92.u(Boolean.FALSE, gd3Var);
                    e70Var2.i0(objN7);
                }
                tp2Var4 = (tp2) objN7;
                objN8 = e70Var2.N();
                if (objN8 == ahVar) {
                    u70 u70Var = new u70(qh4.q(e70Var2));
                    e70Var2.i0(u70Var);
                    objN8 = u70Var;
                }
                na0Var = ((u70) objN8).a;
                boolean zRechargeScreen$lambda$159 = RechargeScreen$lambda$159(tp2Var4);
                objN9 = e70Var2.N();
                if (objN9 == ahVar) {
                    objN9 = new ak(26, tp2Var4);
                    e70Var2.i0(objN9);
                }
                dk2.b(zRechargeScreen$lambda$159, (ka1) objN9, e70Var2, 48, 0);
                strRechargeScreen$lambda$144 = RechargeScreen$lambda$144(tp2Var13);
                switch (strRechargeScreen$lambda$144.hashCode()) {
                    case -2102425771:
                        if (!strRechargeScreen$lambda$144.equals("USDT (BEP20) ⚡")) {
                            String str2 = RechargeScreen$lambda$139(tp2VarF2).get(RechargeScreen$lambda$144(tp2Var13));
                            listB0 = (str2 != null && !z34.d0(str2)) ? x20.b0(new PaymentField("معلومات التحويل", str2)) : xv0.a;
                        } else {
                            String str3 = RechargeScreen$lambda$139(tp2VarF2).get(RechargeScreen$lambda$144(tp2Var13));
                            if (str3 == null) {
                                str3 = RechargeScreen$lambda$139(tp2VarF2).get("USDT BEP20");
                            }
                            if (str3 == null || z34.d0(str3)) {
                                str3 = "0xECa8A34b2CF75835E747E3913f002E7579aeFFcB";
                            }
                            listB0 = x20.b0(new PaymentField("عنوان محفظة USDT (BEP20) ⚡", str3));
                        }
                        break;
                    case -1289413179:
                        if (strRechargeScreen$lambda$144.equals("فودافون كاش 📲")) {
                            String str4 = RechargeScreen$lambda$139(tp2VarF2).get(RechargeScreen$lambda$144(tp2Var13));
                            if (str4 == null || z34.d0(str4)) {
                                str4 = "01029025600";
                            }
                            listB0 = x20.b0(new PaymentField("رقم فودافون كاش 📲", str4));
                            break;
                        }
                        break;
                    case -689580232:
                        if (strRechargeScreen$lambda$144.equals("USDT (TRC20) 🌐")) {
                            String str5 = RechargeScreen$lambda$139(tp2VarF2).get(RechargeScreen$lambda$144(tp2Var13));
                            if (str5 == null) {
                                str5 = RechargeScreen$lambda$139(tp2VarF2).get("USDT TRC20");
                            }
                            if (str5 == null || z34.d0(str5)) {
                                str5 = "TXYYVVgV6oA3PKCH9SrHGJktbL6zoujV1B";
                            }
                            listB0 = x20.b0(new PaymentField("عنوان محفظة USDT (TRC20) 🌐", str5));
                            break;
                        }
                        break;
                    case 93880739:
                        if (strRechargeScreen$lambda$144.equals("بينانس Pay 🪙")) {
                            String str6 = RechargeScreen$lambda$139(tp2VarF2).get(RechargeScreen$lambda$144(tp2Var13));
                            if (str6 == null) {
                                str6 = RechargeScreen$lambda$139(tp2VarF2).get("بينانس");
                            }
                            if (str6 == null || z34.d0(str6)) {
                                str6 = "1276023228";
                            }
                            listB0 = x20.b0(new PaymentField("معرف بينانس Pay (ID) 🪙", str6));
                            break;
                        }
                        break;
                    case 908036171:
                        if (strRechargeScreen$lambda$144.equals("بنك الراجحي السعودي 🇸🇦")) {
                            String str7 = RechargeScreen$lambda$139(tp2VarF2).get(RechargeScreen$lambda$144(tp2Var13));
                            if (str7 == null || z34.d0(str7)) {
                                str7 = "SA9705000068206558775000";
                            }
                            listB0 = x20.b0(new PaymentField("حساب بنك الراجحي (IBAN) 🇸🇦", str7));
                            break;
                        }
                        break;
                    case 1374230298:
                        if (strRechargeScreen$lambda$144.equals("بنك كريمي اليمني 🇾🇪")) {
                            String str8 = RechargeScreen$lambda$139(tp2VarF2).get(RechargeScreen$lambda$144(tp2Var13));
                            listB0 = (str8 != null && !z34.d0(str8) && (z34.S(str8, "779084130", false) || str8.length() > 20)) ? x20.b0(new PaymentField("بيانات بنك كريمي 🇾🇪", str8)) : x20.c0(new PaymentField("رقم الحساب الكريمي 🇾🇪", "779084130"), new PaymentField("كريمي دولار 💵", "3183481567"), new PaymentField("كريمي يمني ﷼", "3183545239"));
                            break;
                        }
                        break;
                    case 1965475250:
                        if (strRechargeScreen$lambda$144.equals("شام كاش 📱")) {
                            String str9 = RechargeScreen$lambda$139(tp2VarF2).get(RechargeScreen$lambda$144(tp2Var13));
                            if (str9 == null || z34.d0(str9)) {
                                str9 = "9685a0de3bba93e04c63396255d86de0";
                            }
                            listB0 = x20.b0(new PaymentField("معرف محفظتي شام كاش (safi khaleed) 📱", str9));
                            break;
                        }
                        break;
                }
                List list = listB0;
                x20.c0("شام كاش 📱", "بينانس Pay 🪙", "USDT (TRC20) 🌐", "USDT (BEP20) ⚡", "بنك الراجحي السعودي 🇸🇦", "بنك كريمي اليمني 🇾🇪", "فودافون كاش 📲");
                final List listC0 = x20.c0(Double.valueOf(1.0d), Double.valueOf(5.0d), Double.valueOf(10.0d), Double.valueOf(20.0d), Double.valueOf(50.0d));
                context = (Context) e70Var2.l(AndroidCompositionLocals_androidKt.b);
                v10 v10Var = (v10) e70Var2.l(t70.d);
                b4 b4Var = new b4(0);
                zI = e70Var2.i(na0Var) | e70Var2.i(context) | e70Var2.i(appViewModel);
                Object objN17 = e70Var2.N();
                if (!zI || objN17 == ahVar) {
                    tp2Var5 = tp2Var4;
                    obj = new ma1() { // from class: rt0
                        @Override // defpackage.ma1
                        public final Object invoke(Object obj2) {
                            return DrawerScreensKt.RechargeScreen$lambda$164$lambda$163(na0Var, tp2Var, context, appViewModel, tp2Var3, tp2Var2, (Uri) obj2);
                        }
                    };
                    tp2Var6 = tp2Var;
                    tp2Var7 = tp2Var3;
                    tp2Var8 = tp2Var2;
                    e70Var2.i0(obj);
                } else {
                    tp2Var5 = tp2Var4;
                    tp2Var7 = tp2Var3;
                    tp2Var8 = tp2Var2;
                    obj = objN17;
                    tp2Var6 = tp2Var;
                }
                th2 th2VarY0 = tg0.y0(b4Var, (ma1) obj, e70Var2, 0);
                xm2 xm2VarM = androidx.compose.foundation.layout.a.m(ka2.V(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.c, ColorKt.getDeepNavyPurple(), fg4.g), ka2.G(e70Var2)), 16.0f, 16.0f, 16.0f, 100.0f);
                zg zgVar = d02.c;
                to toVar = x74.w;
                w30 w30VarA = u30.a(zgVar, toVar, e70Var2, 0);
                i4 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(e70Var2, xm2VarM);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.l0();
                } else {
                    e70Var2.m(s70Var);
                }
                vc vcVar8 = r60.e;
                rd2.L(e70Var2, vcVar8, w30VarA);
                vc vcVar9 = r60.d;
                rd2.L(e70Var2, vcVar9, h43VarN);
                vcVar = r60.f;
                if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var2, i4, vcVar);
                }
                vc vcVar10 = r60.c;
                rd2.L(e70Var2, vcVar10, xm2VarA);
                long textGray = ColorKt.getTextGray();
                long jR = vk4.r(12);
                um2 um2Var2 = um2.a;
                tp2Var9 = tp2Var5;
                ka1 ka1Var5 = ka1Var3;
                hb4.b("لأمان حسابك، يتم تقديم طلب شحن بالرصيد المالي وإثبات التحويل، ليقوم الأدمن بمراجعته وإضافته لحسابك فوراً لمنع أي تلاعب.", androidx.compose.foundation.layout.a.n(um2Var2, 0.0f, 0.0f, 0.0f, 16.0f, 7), textGray, jR, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3510, 0, 131056);
                GlassmorphismKt.GlassPanel(androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 20.0f, 7), null, rp1.P(558626519, new xs0(tp2VarF, 2), e70Var2), e70Var2, 390, 2);
                if (RechargeScreen$lambda$159(tp2Var9)) {
                    e70Var2.Y(-693370557);
                    hb4.b("اختر وسيلة الدفع المناسبة لك", androidx.compose.foundation.layout.a.n(um2Var2, 0.0f, 0.0f, 0.0f, 14.0f, 7), c30.d, vk4.r(14), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200118, 0, 131024);
                    e70Var2 = e70Var2;
                    ch chVar = new ch(14.0f, true, vcVar7);
                    xm2 xm2VarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                    w30 w30VarA2 = u30.a(chVar, toVar, e70Var2, 6);
                    int i10 = e70Var2.P;
                    h43 h43VarN2 = e70Var2.n();
                    xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarN);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.m(s70Var);
                    } else {
                        e70Var2.l0();
                    }
                    rd2.L(e70Var2, vcVar8, w30VarA2);
                    rd2.L(e70Var2, vcVar9, h43VarN2);
                    if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i10))) {
                        vcVar2 = vcVar;
                        be.p(i10, e70Var2, i10, vcVar2);
                    } else {
                        vcVar2 = vcVar;
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA2);
                    ch chVar2 = new ch(14.0f, true, vcVar7);
                    xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var2, 1.0f);
                    uo uoVar = x74.t;
                    ao3 ao3VarA = zn3.a(chVar2, uoVar, e70Var2, 6);
                    int i11 = e70Var2.P;
                    h43 h43VarN3 = e70Var2.n();
                    xm2 xm2VarA3 = dk2.A(e70Var2, xm2VarD);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.m(s70Var);
                    } else {
                        e70Var2.l0();
                    }
                    rd2.L(e70Var2, vcVar8, ao3VarA);
                    rd2.L(e70Var2, vcVar9, h43VarN3);
                    if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i11))) {
                        be.p(i11, e70Var2, i11, vcVar2);
                    }
                    rd2.L(e70Var2, vcVar10, xm2VarA3);
                    c13 c13VarS = tb2.s(2131099786, e70Var2, 0);
                    co3 co3Var = co3.a;
                    xm2 xm2VarW = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                    boolean z5 = (i3 & 112) == 32;
                    Object objN18 = e70Var2.N();
                    if (z5) {
                        ahVar2 = ahVar;
                    } else {
                        ahVar2 = ahVar;
                        if (objN18 != ahVar2) {
                            vcVar3 = vcVar10;
                            tp2Var10 = tp2Var13;
                            z4 = false;
                        }
                        ka1Var5 = ka1Var5;
                        xm2 xm2VarF = androidx.compose.foundation.a.f(xm2VarW, z4, null, (ka1) objN18, 7);
                        ahVar3 = ahVar2;
                        vcVar4 = vcVar2;
                        ah ahVar4 = o90.f;
                        vc vcVar11 = vcVar3;
                        rp1.h(c13VarS, "شام كاش 📱", xm2VarF, null, ahVar4, 0.0f, null, e70Var2, 24624, 104);
                        c13 c13VarS2 = tb2.s(2131099781, e70Var2, z4 ? 1 : 0);
                        int i12 = 1;
                        xm2 xm2VarW2 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                        objN11 = e70Var2.N();
                        if (objN11 != ahVar3) {
                            tp2Var11 = tp2Var9;
                            objN11 = new gt0(tp2Var10, tp2Var11, i12);
                            e70Var2.i0(objN11);
                        } else {
                            tp2Var11 = tp2Var9;
                        }
                        tp2 tp2Var15 = tp2Var11;
                        rp1.h(c13VarS2, "بينانس Pay 🪙", androidx.compose.foundation.a.f(xm2VarW2, false, null, (ka1) objN11, 7), null, ahVar4, 0.0f, null, e70Var2, 24624, 104);
                        e70Var2.r(true);
                        ch chVar3 = new ch(14.0f, true, vcVar7);
                        xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var2, 1.0f);
                        ao3 ao3VarA2 = zn3.a(chVar3, uoVar, e70Var2, 6);
                        i6 = e70Var2.P;
                        h43 h43VarN4 = e70Var2.n();
                        xm2 xm2VarA4 = dk2.A(e70Var2, xm2VarD2);
                        e70Var2.c0();
                        if (e70Var2.O) {
                            e70Var2.l0();
                        } else {
                            e70Var2.m(s70Var);
                        }
                        rd2.L(e70Var2, vcVar8, ao3VarA2);
                        rd2.L(e70Var2, vcVar9, h43VarN4);
                        if (e70Var2.O && rp1.l(e70Var2.N(), Integer.valueOf(i6))) {
                            vcVar5 = vcVar4;
                        } else {
                            vcVar5 = vcVar4;
                            be.p(i6, e70Var2, i6, vcVar5);
                        }
                        rd2.L(e70Var2, vcVar11, xm2VarA4);
                        c13 c13VarS3 = tb2.s(2131099783, e70Var2, 0);
                        xm2 xm2VarW3 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                        objN12 = e70Var2.N();
                        if (objN12 == ahVar3) {
                            objN12 = new gt0(tp2Var10, tp2Var15, 2);
                            e70Var2.i0(objN12);
                        }
                        vcVar6 = vcVar5;
                        rp1.h(c13VarS3, "بنك كريمي اليمني 🇾🇪", androidx.compose.foundation.a.f(xm2VarW3, false, null, (ka1) objN12, 7), null, ahVar4, 0.0f, null, e70Var2, 24624, 104);
                        c13 c13VarS4 = tb2.s(2131099784, e70Var2, 0);
                        xm2 xm2VarW4 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                        objN13 = e70Var2.N();
                        if (objN13 == ahVar3) {
                            objN13 = new gt0(tp2Var10, tp2Var15, 3);
                            e70Var2.i0(objN13);
                        }
                        rp1.h(c13VarS4, "بنك الراجحي السعودي 🇸🇦", androidx.compose.foundation.a.f(xm2VarW4, false, null, (ka1) objN13, 7), null, ahVar4, 0.0f, null, e70Var2, 24624, 104);
                        e70Var2.r(true);
                        ch chVar4 = new ch(14.0f, true, vcVar7);
                        xm2 xm2VarD3 = androidx.compose.foundation.layout.d.d(um2Var2, 1.0f);
                        ao3 ao3VarA3 = zn3.a(chVar4, uoVar, e70Var2, 6);
                        i7 = e70Var2.P;
                        h43 h43VarN5 = e70Var2.n();
                        xm2 xm2VarA5 = dk2.A(e70Var2, xm2VarD3);
                        e70Var2.c0();
                        if (e70Var2.O) {
                            e70Var2.l0();
                        } else {
                            e70Var2.m(s70Var);
                        }
                        rd2.L(e70Var2, vcVar8, ao3VarA3);
                        rd2.L(e70Var2, vcVar9, h43VarN5);
                        if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i7))) {
                            be.p(i7, e70Var2, i7, vcVar6);
                        }
                        rd2.L(e70Var2, vcVar11, xm2VarA5);
                        c13 c13VarS5 = tb2.s(2131099787, e70Var2, 0);
                        xm2 xm2VarW5 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                        objN14 = e70Var2.N();
                        if (objN14 == ahVar3) {
                            objN14 = new gt0(tp2Var10, tp2Var15, 4);
                            e70Var2.i0(objN14);
                        }
                        rp1.h(c13VarS5, "فودافون كاش 📲", androidx.compose.foundation.a.f(xm2VarW5, false, null, (ka1) objN14, 7), null, ahVar4, 0.0f, null, e70Var2, 24624, 104);
                        c13 c13VarS6 = tb2.s(2131099782, e70Var2, 0);
                        xm2 xm2VarW6 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                        objN15 = e70Var2.N();
                        if (objN15 == ahVar3) {
                            objN15 = new gt0(tp2Var10, tp2Var15, 5);
                            e70Var2.i0(objN15);
                        }
                        rp1.h(c13VarS6, "USDT (TRC20) 🌐", androidx.compose.foundation.a.f(xm2VarW6, false, null, (ka1) objN15, 7), null, ahVar4, 0.0f, null, e70Var2, 24624, 104);
                        be.r(e70Var2, true, true, false);
                        z3 = true;
                    }
                    vcVar3 = vcVar10;
                    tp2Var10 = tp2Var13;
                    z4 = false;
                    objN18 = new st0(ka1Var5, tp2Var10, null == true ? 1 : 0);
                    e70Var2.i0(objN18);
                    ka1Var5 = ka1Var5;
                    xm2 xm2VarF2 = androidx.compose.foundation.a.f(xm2VarW, z4, null, (ka1) objN18, 7);
                    ahVar3 = ahVar2;
                    vcVar4 = vcVar2;
                    ah ahVar42 = o90.f;
                    vc vcVar112 = vcVar3;
                    rp1.h(c13VarS, "شام كاش 📱", xm2VarF2, null, ahVar42, 0.0f, null, e70Var2, 24624, 104);
                    c13 c13VarS22 = tb2.s(2131099781, e70Var2, z4 ? 1 : 0);
                    int i122 = 1;
                    xm2 xm2VarW22 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                    objN11 = e70Var2.N();
                    if (objN11 != ahVar3) {
                    }
                    tp2 tp2Var152 = tp2Var11;
                    rp1.h(c13VarS22, "بينانس Pay 🪙", androidx.compose.foundation.a.f(xm2VarW22, false, null, (ka1) objN11, 7), null, ahVar42, 0.0f, null, e70Var2, 24624, 104);
                    e70Var2.r(true);
                    ch chVar32 = new ch(14.0f, true, vcVar7);
                    xm2 xm2VarD22 = androidx.compose.foundation.layout.d.d(um2Var2, 1.0f);
                    ao3 ao3VarA22 = zn3.a(chVar32, uoVar, e70Var2, 6);
                    i6 = e70Var2.P;
                    h43 h43VarN42 = e70Var2.n();
                    xm2 xm2VarA42 = dk2.A(e70Var2, xm2VarD22);
                    e70Var2.c0();
                    if (e70Var2.O) {
                    }
                    rd2.L(e70Var2, vcVar8, ao3VarA22);
                    rd2.L(e70Var2, vcVar9, h43VarN42);
                    if (e70Var2.O) {
                        vcVar5 = vcVar4;
                        be.p(i6, e70Var2, i6, vcVar5);
                        rd2.L(e70Var2, vcVar112, xm2VarA42);
                        c13 c13VarS32 = tb2.s(2131099783, e70Var2, 0);
                        xm2 xm2VarW32 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                        objN12 = e70Var2.N();
                        if (objN12 == ahVar3) {
                        }
                        vcVar6 = vcVar5;
                        rp1.h(c13VarS32, "بنك كريمي اليمني 🇾🇪", androidx.compose.foundation.a.f(xm2VarW32, false, null, (ka1) objN12, 7), null, ahVar42, 0.0f, null, e70Var2, 24624, 104);
                        c13 c13VarS42 = tb2.s(2131099784, e70Var2, 0);
                        xm2 xm2VarW42 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                        objN13 = e70Var2.N();
                        if (objN13 == ahVar3) {
                        }
                        rp1.h(c13VarS42, "بنك الراجحي السعودي 🇸🇦", androidx.compose.foundation.a.f(xm2VarW42, false, null, (ka1) objN13, 7), null, ahVar42, 0.0f, null, e70Var2, 24624, 104);
                        e70Var2.r(true);
                        ch chVar42 = new ch(14.0f, true, vcVar7);
                        xm2 xm2VarD32 = androidx.compose.foundation.layout.d.d(um2Var2, 1.0f);
                        ao3 ao3VarA32 = zn3.a(chVar42, uoVar, e70Var2, 6);
                        i7 = e70Var2.P;
                        h43 h43VarN52 = e70Var2.n();
                        xm2 xm2VarA52 = dk2.A(e70Var2, xm2VarD32);
                        e70Var2.c0();
                        if (e70Var2.O) {
                        }
                        rd2.L(e70Var2, vcVar8, ao3VarA32);
                        rd2.L(e70Var2, vcVar9, h43VarN52);
                        if (!e70Var2.O) {
                            be.p(i7, e70Var2, i7, vcVar6);
                            rd2.L(e70Var2, vcVar112, xm2VarA52);
                            c13 c13VarS52 = tb2.s(2131099787, e70Var2, 0);
                            xm2 xm2VarW52 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                            objN14 = e70Var2.N();
                            if (objN14 == ahVar3) {
                            }
                            rp1.h(c13VarS52, "فودافون كاش 📲", androidx.compose.foundation.a.f(xm2VarW52, false, null, (ka1) objN14, 7), null, ahVar42, 0.0f, null, e70Var2, 24624, 104);
                            c13 c13VarS62 = tb2.s(2131099782, e70Var2, 0);
                            xm2 xm2VarW62 = qp1.w(androidx.compose.foundation.layout.a.c(co3Var.b(1.0f, true), 1.3392857f), wn3.b(22.0f));
                            objN15 = e70Var2.N();
                            if (objN15 == ahVar3) {
                            }
                            rp1.h(c13VarS62, "USDT (TRC20) 🌐", androidx.compose.foundation.a.f(xm2VarW62, false, null, (ka1) objN15, 7), null, ahVar42, 0.0f, null, e70Var2, 24624, 104);
                            be.r(e70Var2, true, true, false);
                            z3 = true;
                        }
                    }
                } else {
                    ah ahVar5 = ahVar;
                    e70Var2.Y(-687629140);
                    if (g44.P(RechargeScreen$lambda$144(tp2Var13), "شام كاش", false)) {
                        jC = a9.c(4279286145L);
                        str = "بينانس";
                    } else {
                        str = "بينانس";
                        jC = g44.P(RechargeScreen$lambda$144(tp2Var13), str, false) ? a9.c(4294951175L) : g44.P(RechargeScreen$lambda$144(tp2Var13), "بنك كريمي", false) ? a9.c(4279548070L) : g44.P(RechargeScreen$lambda$144(tp2Var13), "بنك الراجحي", false) ? a9.c(4282090230L) : g44.P(RechargeScreen$lambda$144(tp2Var13), "فودافون", false) ? a9.c(4293870660L) : g44.P(RechargeScreen$lambda$144(tp2Var13), "USDT", false) ? a9.c(4289222135L) : a9.c(4279286145L);
                    }
                    if (g44.P(RechargeScreen$lambda$144(tp2Var13), str, false)) {
                        i5 = 2131099781;
                    } else if (g44.P(RechargeScreen$lambda$144(tp2Var13), "بنك كريمي", false)) {
                        i5 = 2131099783;
                    } else if (g44.P(RechargeScreen$lambda$144(tp2Var13), "بنك الراجحي", false)) {
                        i5 = 2131099784;
                    } else {
                        if (g44.P(RechargeScreen$lambda$144(tp2Var13), "فودافون", false)) {
                            f = 1.0f;
                            i5 = 2131099787;
                        } else if (g44.P(RechargeScreen$lambda$144(tp2Var13), "USDT", false)) {
                            f = 1.0f;
                            i5 = 2131099782;
                        } else {
                            f = 1.0f;
                            i5 = 2131099786;
                        }
                        final long j = jC;
                        m167PayPanelKTwxG1Y(j, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, f), 0.0f, 0.0f, 0.0f, 16.0f, 7), rp1.P(-1754391217, new cb1() { // from class: mt0
                            @Override // defpackage.cb1
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                int iIntValue = ((Integer) obj4).intValue();
                                return DrawerScreensKt.RechargeScreen$lambda$228$lambda$190(i5, tp2Var13, j, tp2Var9, (x30) obj2, (x60) obj3, iIntValue);
                            }
                        }, e70Var2), e70Var2, 432, 0);
                        if (g44.P(RechargeScreen$lambda$144(tp2Var13), "USDT", false)) {
                            z = false;
                            e70Var2.Y(-789012718);
                        } else {
                            e70Var2.Y(-684873519);
                            m167PayPanelKTwxG1Y(j, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7), rp1.P(-479237206, new cb1() { // from class: nt0
                                @Override // defpackage.cb1
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    int iIntValue = ((Integer) obj4).intValue();
                                    return DrawerScreensKt.RechargeScreen$lambda$228$lambda$198(j, tp2Var13, (x30) obj2, (x60) obj3, iIntValue);
                                }
                            }, e70Var2), e70Var2, 432, 0);
                            z = false;
                        }
                        e70Var2.r(z);
                        m167PayPanelKTwxG1Y(j, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7), rp1.P(-696796794, new cb1() { // from class: ot0
                            @Override // defpackage.cb1
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                int iIntValue = ((Integer) obj4).intValue();
                                return DrawerScreensKt.RechargeScreen$lambda$228$lambda$206(j, listC0, tp2Var12, (x30) obj2, (x60) obj3, iIntValue);
                            }
                        }, e70Var2), e70Var2, 432, 0);
                        if (list.isEmpty()) {
                            e70Var2.Y(-677366900);
                            xm2 xm2VarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                            boolean z6 = z;
                            appViewModel2 = appViewModel;
                            v50 v50VarP = rp1.P(660528417, new pt0(list, j, v10Var, appViewModel), e70Var2);
                            e70Var = e70Var2;
                            um2Var = um2Var2;
                            z2 = z6;
                            ahVar5 = ahVar5;
                            f2 = 1.0f;
                            m167PayPanelKTwxG1Y(j, xm2VarN2, v50VarP, e70Var, 432, 0);
                        } else {
                            um2Var = um2Var2;
                            e70Var = e70Var2;
                            f2 = 1.0f;
                            z2 = z;
                            appViewModel2 = appViewModel;
                            e70Var.Y(-789012718);
                        }
                        e70Var.r(z2);
                        m167PayPanelKTwxG1Y(j, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, f2), 0.0f, 0.0f, 0.0f, 16.0f, 7), rp1.P(-524382713, new pt0(j, th2VarY0, tp2Var6, tp2Var8), e70Var), e70Var, 432, 0);
                        List listC02 = x20.c0(new c30(a9.c(4286340351L)), new c30(a9.c(4283381193L)));
                        xm2 xm2VarD4 = androidx.compose.foundation.layout.d.d(um2Var, f2);
                        zI2 = e70Var.i(appViewModel2);
                        objN10 = e70Var.N();
                        if (!zI2 || objN10 == ahVar5) {
                            qt0 qt0Var = new qt0(appViewModel2, tp2Var7, tp2Var12, tp2Var14, tp2Var13, tp2Var8);
                            e70Var.i0(qt0Var);
                            objN10 = qt0Var;
                        }
                        ka1 ka1Var6 = (ka1) objN10;
                        boolean z7 = z2;
                        e70 e70Var3 = e70Var;
                        z3 = true;
                        GlassmorphismKt.NeonGradientButton("إرسال طلب الشحن للمراجعة", ka1Var6, xm2VarD4, null, null, listC02, e70Var3, 196998, 24);
                        e70Var2 = e70Var3;
                        e70Var2.r(z7);
                    }
                    f = 1.0f;
                    final long j2 = jC;
                    m167PayPanelKTwxG1Y(j2, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, f), 0.0f, 0.0f, 0.0f, 16.0f, 7), rp1.P(-1754391217, new cb1() { // from class: mt0
                        @Override // defpackage.cb1
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            int iIntValue = ((Integer) obj4).intValue();
                            return DrawerScreensKt.RechargeScreen$lambda$228$lambda$190(i5, tp2Var13, j2, tp2Var9, (x30) obj2, (x60) obj3, iIntValue);
                        }
                    }, e70Var2), e70Var2, 432, 0);
                    if (g44.P(RechargeScreen$lambda$144(tp2Var13), "USDT", false)) {
                    }
                    e70Var2.r(z);
                    m167PayPanelKTwxG1Y(j2, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7), rp1.P(-696796794, new cb1() { // from class: ot0
                        @Override // defpackage.cb1
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            int iIntValue = ((Integer) obj4).intValue();
                            return DrawerScreensKt.RechargeScreen$lambda$228$lambda$206(j2, listC0, tp2Var12, (x30) obj2, (x60) obj3, iIntValue);
                        }
                    }, e70Var2), e70Var2, 432, 0);
                    if (list.isEmpty()) {
                    }
                    e70Var.r(z2);
                    m167PayPanelKTwxG1Y(j2, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, f2), 0.0f, 0.0f, 0.0f, 16.0f, 7), rp1.P(-524382713, new pt0(j2, th2VarY0, tp2Var6, tp2Var8), e70Var), e70Var, 432, 0);
                    List listC022 = x20.c0(new c30(a9.c(4286340351L)), new c30(a9.c(4283381193L)));
                    xm2 xm2VarD42 = androidx.compose.foundation.layout.d.d(um2Var, f2);
                    zI2 = e70Var.i(appViewModel2);
                    objN10 = e70Var.N();
                    if (!zI2) {
                        qt0 qt0Var2 = new qt0(appViewModel2, tp2Var7, tp2Var12, tp2Var14, tp2Var13, tp2Var8);
                        e70Var.i0(qt0Var2);
                        objN10 = qt0Var2;
                        ka1 ka1Var62 = (ka1) objN10;
                        boolean z72 = z2;
                        e70 e70Var32 = e70Var;
                        z3 = true;
                        GlassmorphismKt.NeonGradientButton("إرسال طلب الشحن للمراجعة", ka1Var62, xm2VarD42, null, null, listC022, e70Var32, 196998, 24);
                        e70Var2 = e70Var32;
                        e70Var2.r(z72);
                    }
                }
                e70Var2.r(z3);
                ka1Var4 = ka1Var5;
            } else {
                e70Var2.S();
                ka1Var4 = ka1Var2;
            }
            jg3VarV = e70Var2.v();
            if (jg3VarV == null) {
                jg3VarV.d = new it0(appViewModel, ka1Var4, i, i2, 2);
                return;
            }
            return;
        }
        i8 |= 48;
        ka1Var2 = ka1Var;
        i3 = i8;
        if ((i3 & 19) == 18) {
            ahVar = v60.a;
            if (i9 == 0) {
            }
            tp2 tp2VarF3 = vk4.f(appViewModel.getUserProfile(), e70Var2);
            tp2 tp2VarF22 = vk4.f(appViewModel.getPaymentCredentials(), e70Var2);
            objN = e70Var2.N();
            if (objN == ahVar) {
            }
            final tp2 tp2Var122 = (tp2) objN;
            objN2 = e70Var2.N();
            if (objN2 == ahVar) {
            }
            final tp2 tp2Var132 = (tp2) objN2;
            objN3 = e70Var2.N();
            if (objN3 == ahVar) {
            }
            tp2Var = (tp2) objN3;
            objN4 = e70Var2.N();
            if (objN4 == ahVar) {
            }
            tp2Var2 = (tp2) objN4;
            objN5 = e70Var2.N();
            if (objN5 == ahVar) {
            }
            tp2Var3 = (tp2) objN5;
            objN6 = e70Var2.N();
            if (objN6 == ahVar) {
            }
            tp2 tp2Var142 = (tp2) objN6;
            objN7 = e70Var2.N();
            if (objN7 == ahVar) {
            }
            tp2Var4 = (tp2) objN7;
            objN8 = e70Var2.N();
            if (objN8 == ahVar) {
            }
            na0Var = ((u70) objN8).a;
            boolean zRechargeScreen$lambda$1592 = RechargeScreen$lambda$159(tp2Var4);
            objN9 = e70Var2.N();
            if (objN9 == ahVar) {
            }
            dk2.b(zRechargeScreen$lambda$1592, (ka1) objN9, e70Var2, 48, 0);
            strRechargeScreen$lambda$144 = RechargeScreen$lambda$144(tp2Var132);
            switch (strRechargeScreen$lambda$144.hashCode()) {
                case -2102425771:
                    break;
                case -1289413179:
                    break;
                case -689580232:
                    break;
                case 93880739:
                    break;
                case 908036171:
                    break;
                case 1374230298:
                    break;
                case 1965475250:
                    break;
            }
            List list2 = listB0;
            x20.c0("شام كاش 📱", "بينانس Pay 🪙", "USDT (TRC20) 🌐", "USDT (BEP20) ⚡", "بنك الراجحي السعودي 🇸🇦", "بنك كريمي اليمني 🇾🇪", "فودافون كاش 📲");
            final List listC03 = x20.c0(Double.valueOf(1.0d), Double.valueOf(5.0d), Double.valueOf(10.0d), Double.valueOf(20.0d), Double.valueOf(50.0d));
            context = (Context) e70Var2.l(AndroidCompositionLocals_androidKt.b);
            v10 v10Var2 = (v10) e70Var2.l(t70.d);
            b4 b4Var2 = new b4(0);
            zI = e70Var2.i(na0Var) | e70Var2.i(context) | e70Var2.i(appViewModel);
            Object objN172 = e70Var2.N();
            if (zI) {
                tp2Var5 = tp2Var4;
                obj = new ma1() { // from class: rt0
                    @Override // defpackage.ma1
                    public final Object invoke(Object obj2) {
                        return DrawerScreensKt.RechargeScreen$lambda$164$lambda$163(na0Var, tp2Var, context, appViewModel, tp2Var3, tp2Var2, (Uri) obj2);
                    }
                };
                tp2Var6 = tp2Var;
                tp2Var7 = tp2Var3;
                tp2Var8 = tp2Var2;
                e70Var2.i0(obj);
                th2 th2VarY02 = tg0.y0(b4Var2, (ma1) obj, e70Var2, 0);
                xm2 xm2VarM2 = androidx.compose.foundation.layout.a.m(ka2.V(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.c, ColorKt.getDeepNavyPurple(), fg4.g), ka2.G(e70Var2)), 16.0f, 16.0f, 16.0f, 100.0f);
                zg zgVar2 = d02.c;
                to toVar2 = x74.w;
                w30 w30VarA3 = u30.a(zgVar2, toVar2, e70Var2, 0);
                i4 = e70Var2.P;
                h43 h43VarN6 = e70Var2.n();
                xm2 xm2VarA6 = dk2.A(e70Var2, xm2VarM2);
                s60.h.getClass();
                s70 s70Var2 = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                }
                vc vcVar82 = r60.e;
                rd2.L(e70Var2, vcVar82, w30VarA3);
                vc vcVar92 = r60.d;
                rd2.L(e70Var2, vcVar92, h43VarN6);
                vcVar = r60.f;
                if (!e70Var2.O) {
                    be.p(i4, e70Var2, i4, vcVar);
                    vc vcVar102 = r60.c;
                    rd2.L(e70Var2, vcVar102, xm2VarA6);
                    long textGray2 = ColorKt.getTextGray();
                    long jR2 = vk4.r(12);
                    um2 um2Var22 = um2.a;
                    tp2Var9 = tp2Var5;
                    ka1 ka1Var52 = ka1Var3;
                    hb4.b("لأمان حسابك، يتم تقديم طلب شحن بالرصيد المالي وإثبات التحويل، ليقوم الأدمن بمراجعته وإضافته لحسابك فوراً لمنع أي تلاعب.", androidx.compose.foundation.layout.a.n(um2Var22, 0.0f, 0.0f, 0.0f, 16.0f, 7), textGray2, jR2, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3510, 0, 131056);
                    GlassmorphismKt.GlassPanel(androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var22, 1.0f), 0.0f, 0.0f, 0.0f, 20.0f, 7), null, rp1.P(558626519, new xs0(tp2VarF3, 2), e70Var2), e70Var2, 390, 2);
                    if (RechargeScreen$lambda$159(tp2Var9)) {
                    }
                    e70Var2.r(z3);
                    ka1Var4 = ka1Var52;
                }
            }
        }
        jg3VarV = e70Var2.v();
        if (jg3VarV == null) {
        }
    }

    private static final UserProfile RechargeScreen$lambda$138(k24 k24Var) {
        return (UserProfile) k24Var.getValue();
    }

    private static final Map<String, String> RechargeScreen$lambda$139(k24 k24Var) {
        return (Map) k24Var.getValue();
    }

    private static final String RechargeScreen$lambda$141(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String RechargeScreen$lambda$144(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final Uri RechargeScreen$lambda$147(tp2 tp2Var) {
        return (Uri) tp2Var.getValue();
    }

    private static final String RechargeScreen$lambda$150(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final boolean RechargeScreen$lambda$153(tp2 tp2Var) {
        return ((Boolean) tp2Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RechargeScreen$lambda$154(tp2 tp2Var, boolean z) {
        tp2Var.setValue(Boolean.valueOf(z));
    }

    private static final long RechargeScreen$lambda$156(tp2 tp2Var) {
        return ((Number) tp2Var.getValue()).longValue();
    }

    private static final void RechargeScreen$lambda$157(tp2 tp2Var, long j) {
        tp2Var.setValue(Long.valueOf(j));
    }

    private static final boolean RechargeScreen$lambda$159(tp2 tp2Var) {
        return ((Boolean) tp2Var.getValue()).booleanValue();
    }

    private static final void RechargeScreen$lambda$160(tp2 tp2Var, boolean z) {
        tp2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$162$lambda$161(tp2 tp2Var) {
        RechargeScreen$lambda$160(tp2Var, false);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$164$lambda$163(fc0 fc0Var, tp2 tp2Var, Context context, AppViewModel appViewModel, tp2 tp2Var2, tp2 tp2Var3, Uri uri) {
        tp2Var.setValue(uri);
        if (uri != null) {
            dk2.x(fc0Var, null, new DrawerScreensKt$RechargeScreen$imagePickerLauncher$1$1$1(context, uri, appViewModel, tp2Var2, tp2Var3, tp2Var, null), 3);
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 RechargeScreen$lambda$228$lambda$168(k24 k24Var, x30 x30Var, x60 x60Var, int i) {
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                ah ahVar = d02.f;
                uo uoVar = x74.u;
                um2 um2Var = um2.a;
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ao3 ao3VarA = zn3.a(ahVar, uoVar, x60Var, 54);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarD);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                vc vcVar = r60.e;
                rd2.L(x60Var, vcVar, ao3VarA);
                vc vcVar2 = r60.d;
                rd2.L(x60Var, vcVar2, h43VarN);
                vc vcVar3 = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar3);
                }
                vc vcVar4 = r60.c;
                rd2.L(x60Var, vcVar4, xm2VarA);
                w30 w30VarA = u30.a(d02.c, x74.w, x60Var, 0);
                int i3 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(x60Var, um2Var);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar, w30VarA);
                rd2.L(x60Var, vcVar2, h43VarN2);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var3, i3, vcVar3);
                }
                rd2.L(x60Var, vcVar4, xm2VarA2);
                hb4.b("رصيدك الحالي المباشر", null, ColorKt.getTextGray(), vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131058);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                i23 i23Var = dd0.a;
                hb4.b(dd0.a(RechargeScreen$lambda$138(k24Var).getBalance(), false), null, c30.d, vk4.r(24), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                e70Var3.r(true);
                xm2 xm2VarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, 44.0f), a9.b(369152767), wn3.a);
                hk2 hk2VarD = cq.d(x74.o, false);
                int i4 = e70Var3.P;
                h43 h43VarN3 = e70Var3.n();
                xm2 xm2VarA3 = dk2.A(x60Var, xm2VarB);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar, hk2VarD);
                rd2.L(x60Var, vcVar2, h43VarN3);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var3, i4, vcVar3);
                }
                rd2.L(x60Var, vcVar4, xm2VarA3);
                nj1.a(a9.q(), null, null, ColorKt.getElectricBlue(), x60Var, 3120, 4);
                e70Var3.r(true);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$184$lambda$173$lambda$170$lambda$169(ka1 ka1Var, tp2 tp2Var) {
        tp2Var.setValue("شام كاش 📱");
        ka1Var.invoke();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$184$lambda$173$lambda$172$lambda$171(tp2 tp2Var, tp2 tp2Var2) {
        tp2Var.setValue("بينانس Pay 🪙");
        RechargeScreen$lambda$160(tp2Var2, true);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$184$lambda$178$lambda$175$lambda$174(tp2 tp2Var, tp2 tp2Var2) {
        tp2Var.setValue("بنك كريمي اليمني 🇾🇪");
        RechargeScreen$lambda$160(tp2Var2, true);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$184$lambda$178$lambda$177$lambda$176(tp2 tp2Var, tp2 tp2Var2) {
        tp2Var.setValue("بنك الراجحي السعودي 🇸🇦");
        RechargeScreen$lambda$160(tp2Var2, true);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$184$lambda$183$lambda$180$lambda$179(tp2 tp2Var, tp2 tp2Var2) {
        tp2Var.setValue("فودافون كاش 📲");
        RechargeScreen$lambda$160(tp2Var2, true);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$184$lambda$183$lambda$182$lambda$181(tp2 tp2Var, tp2 tp2Var2) {
        tp2Var.setValue("USDT (TRC20) 🌐");
        RechargeScreen$lambda$160(tp2Var2, true);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 RechargeScreen$lambda$228$lambda$190(int i, tp2 tp2Var, long j, tp2 tp2Var2, x30 x30Var, x60 x60Var, int i2) {
        vc vcVar;
        e70 e70Var;
        vc vcVar2 = vc.r;
        x30Var.getClass();
        if ((i2 & 17) == 16) {
            e70 e70Var2 = (e70) x60Var;
            if (e70Var2.E()) {
                e70Var2.S();
            } else {
                uo uoVar = x74.u;
                ch chVar = new ch(14.0f, true, vcVar2);
                um2 um2Var = um2.a;
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ao3 ao3VarA = zn3.a(chVar, uoVar, x60Var, 54);
                e70 e70Var3 = (e70) x60Var;
                int i3 = e70Var3.P;
                h43 h43VarN = e70Var3.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarD);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var4 = (e70) x60Var;
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                vc vcVar3 = r60.e;
                rd2.L(x60Var, vcVar3, ao3VarA);
                vc vcVar4 = r60.d;
                rd2.L(x60Var, vcVar4, h43VarN);
                vc vcVar5 = r60.f;
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var4, i3, vcVar5);
                }
                vc vcVar6 = r60.c;
                rd2.L(x60Var, vcVar6, xm2VarA);
                rp1.h(tb2.s(i, x60Var, 0), RechargeScreen$lambda$144(tp2Var), qp1.w(androidx.compose.foundation.layout.a.c(androidx.compose.foundation.layout.d.n(um2Var, 130.0f), 1.3392857f), wn3.b(14.0f)), null, o90.f, 0.0f, null, x60Var, 24576, 104);
                if (1.0f <= 0.0d) {
                    defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                    return null;
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                w30 w30VarA = u30.a(new ch(4.0f, true, vcVar2), x74.w, x60Var, 6);
                int i4 = e70Var4.P;
                h43 h43VarN2 = e70Var4.n();
                xm2 xm2VarA2 = dk2.A(x60Var, layoutWeightElement);
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                rd2.L(x60Var, vcVar3, w30VarA);
                rd2.L(x60Var, vcVar4, h43VarN2);
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i4))) {
                    vcVar = vcVar5;
                    be.p(i4, e70Var4, i4, vcVar);
                } else {
                    vcVar = vcVar5;
                }
                rd2.L(x60Var, vcVar6, xm2VarA2);
                vc vcVar7 = vcVar;
                hb4.b("طريقة الدفع المختارة", null, a9.c(4289240022L), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131058);
                String strRechargeScreen$lambda$144 = RechargeScreen$lambda$144(tp2Var);
                long j2 = c30.d;
                long jR = vk4.r(14);
                j71 j71Var = j71.f;
                hb4.b(strRechargeScreen$lambda$144, null, j2, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                xm2 xm2VarH = iy.h(androidx.compose.foundation.a.b(um2Var, a9.b(587202559), wn3.a()), 1.0f, c30.c(0.6f, j), wn3.a());
                Object objN = e70Var4.N();
                if (objN == v60.a) {
                    objN = new ak(19, tp2Var2);
                    e70Var = e70Var4;
                    e70Var.i0(objN);
                } else {
                    e70Var = e70Var4;
                }
                xm2 xm2VarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(xm2VarH, false, null, (ka1) objN, 7), 12.0f, 4.0f);
                hk2 hk2VarD = cq.d(x74.d, false);
                int i5 = e70Var.P;
                h43 h43VarN3 = e70Var.n();
                xm2 xm2VarA3 = dk2.A(x60Var, xm2VarK);
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.m(s70Var);
                } else {
                    e70Var.l0();
                }
                rd2.L(x60Var, vcVar3, hk2VarD);
                rd2.L(x60Var, vcVar4, h43VarN3);
                if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var, i5, vcVar7);
                }
                rd2.L(x60Var, vcVar6, xm2VarA3);
                hb4.b("تغيير", null, j, vk4.r(12), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 199686, 0, 131026);
                be.r(e70Var, true, true, true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$190$lambda$189$lambda$188$lambda$186$lambda$185(tp2 tp2Var) {
        RechargeScreen$lambda$160(tp2Var, false);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 RechargeScreen$lambda$228$lambda$198(long j, tp2 tp2Var, x30 x30Var, x60 x60Var, int i) {
        vc vcVar;
        yq x04Var;
        long jB;
        yq x04Var2;
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                long j2 = c30.d;
                long jR = vk4.r(16);
                j71 j71Var = j71.f;
                um2 um2Var = um2.a;
                hb4.b("اختر شبكة التحويل (USDT)", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 0.0f, 0.0f, 12.0f, 7), j2, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200118, 0, 131024);
                ch chVar = new ch(10.0f, true, vc.r);
                xm2 xm2VarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 8.0f, 7);
                ao3 ao3VarA = zn3.a(chVar, x74.t, x60Var, 6);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarN);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                vc vcVar2 = r60.e;
                rd2.L(x60Var, vcVar2, ao3VarA);
                vc vcVar3 = r60.d;
                rd2.L(x60Var, vcVar3, h43VarN);
                vc vcVar4 = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar4);
                }
                vc vcVar5 = r60.c;
                rd2.L(x60Var, vcVar5, xm2VarA);
                boolean zS = z34.S(RechargeScreen$lambda$144(tp2Var), "TRC20", false);
                boolean zS2 = z34.S(RechargeScreen$lambda$144(tp2Var), "BEP20", false);
                co3 co3Var = co3.a;
                xm2 xm2VarF = androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 44.0f);
                if (zS) {
                    vcVar = vcVar5;
                    x04Var = new a92(x20.c0(new c30(c30.c(0.4f, j)), new c30(c30.c(0.15f, j))), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                } else {
                    vcVar = vcVar5;
                    x04Var = new x04(a9.b(352321535));
                }
                xm2 xm2VarH = iy.h(androidx.compose.foundation.a.a(xm2VarF, x04Var, wn3.b(14.0f), 4), zS ? 1.5f : 1.0f, zS ? j : a9.b(872415231), wn3.b(14.0f));
                Object objN = e70Var3.N();
                ah ahVar = v60.a;
                if (objN == ahVar) {
                    objN = new ak(22, tp2Var);
                    e70Var3.i0(objN);
                }
                xm2 xm2VarF2 = androidx.compose.foundation.a.f(xm2VarH, false, null, (ka1) objN, 7);
                vo voVar = x74.o;
                hk2 hk2VarD = cq.d(voVar, false);
                int i3 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(x60Var, xm2VarF2);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar2, hk2VarD);
                rd2.L(x60Var, vcVar3, h43VarN2);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var3, i3, vcVar4);
                }
                vc vcVar6 = vcVar;
                rd2.L(x60Var, vcVar6, xm2VarA2);
                hb4.b("TRC20 🌐", null, j2, vk4.r(14), zS ? j71Var : j71.c, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131026);
                e70Var3.r(true);
                xm2 xm2VarF3 = androidx.compose.foundation.layout.d.f(co3Var.b(1.0f, true), 44.0f);
                if (zS2) {
                    jB = j;
                    x04Var2 = new a92(x20.c0(new c30(c30.c(0.4f, jB)), new c30(c30.c(0.15f, jB))), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                } else {
                    jB = j;
                    x04Var2 = new x04(a9.b(352321535));
                }
                xm2 xm2VarA3 = androidx.compose.foundation.a.a(xm2VarF3, x04Var2, wn3.b(14.0f), 4);
                float f = zS2 ? 1.5f : 1.0f;
                if (!zS2) {
                    jB = a9.b(872415231);
                }
                xm2 xm2VarH2 = iy.h(xm2VarA3, f, jB, wn3.b(14.0f));
                Object objN2 = e70Var3.N();
                if (objN2 == ahVar) {
                    objN2 = new ak(23, tp2Var);
                    e70Var3.i0(objN2);
                }
                xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.a.f(xm2VarH2, false, null, (ka1) objN2, 7), 0.0f, 12.0f, 1);
                hk2 hk2VarD2 = cq.d(voVar, false);
                int i4 = e70Var3.P;
                h43 h43VarN3 = e70Var3.n();
                xm2 xm2VarA4 = dk2.A(x60Var, xm2VarL);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar2, hk2VarD2);
                rd2.L(x60Var, vcVar3, h43VarN3);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var3, i4, vcVar4);
                }
                rd2.L(x60Var, vcVar6, xm2VarA4);
                hb4.b("BEP20 ⚡", null, j2, vk4.r(14), zS2 ? j71Var : j71.c, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131026);
                e70Var3.r(true);
                e70Var3.r(true);
                hb4.b("⚠️ تأكد من اختيار الشبكة الصحيحة قبل التحويل، فالتحويل على شبكة خاطئة قد يضيع المبلغ.", null, a9.c(4294947584L), vk4.r(11), j71.d, null, 0L, null, null, vk4.r(16), 0, false, 0, 0, null, x60Var, 200070, 6, 130002);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$198$lambda$197$lambda$192$lambda$191(tp2 tp2Var) {
        tp2Var.setValue("USDT (TRC20) 🌐");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$198$lambda$197$lambda$195$lambda$194(tp2 tp2Var) {
        tp2Var.setValue("USDT (BEP20) ⚡");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 RechargeScreen$lambda$228$lambda$206(long j, List list, final tp2 tp2Var, x30 x30Var, x60 x60Var, int i) {
        boolean z;
        yq x04Var;
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                long j2 = c30.d;
                long jR = vk4.r(16);
                j71 j71Var = j71.f;
                um2 um2Var = um2.a;
                hb4.b("اختر قيمة الشحن ($)", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 0.0f, 0.0f, 12.0f, 7), j2, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200118, 0, 131024);
                x60 x60Var2 = x60Var;
                boolean z2 = true;
                ch chVar = new ch(8.0f, true, vc.r);
                float f = 1.0f;
                xm2 xm2VarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 14.0f, 7);
                float f2 = 14.0f;
                ao3 ao3VarA = zn3.a(chVar, x74.t, x60Var2, 6);
                e70 e70Var2 = (e70) x60Var2;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var2, xm2VarN);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var2;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var2, r60.e, ao3VarA);
                rd2.L(x60Var2, r60.d, h43VarN);
                vc vcVar = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar);
                }
                rd2.L(x60Var2, r60.c, xm2VarA);
                e70Var3.Y(45815142);
                Iterator it = list.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    ah ahVar = v60.a;
                    if (zHasNext) {
                        final double dDoubleValue = ((Number) it.next()).doubleValue();
                        float f3 = f2;
                        int i3 = (int) dDoubleValue;
                        boolean zL = rp1.l(RechargeScreen$lambda$141(tp2Var), String.valueOf(i3));
                        e70 e70Var4 = e70Var3;
                        if (f <= 0.0d) {
                            defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                            return null;
                        }
                        xm2 xm2VarF = androidx.compose.foundation.layout.d.f(new LayoutWeightElement(f > Float.MAX_VALUE ? Float.MAX_VALUE : f, z2), 44.0f);
                        if (zL) {
                            z = zL;
                            x04Var = new a92(x20.c0(new c30(c30.c(0.4f, j)), new c30(c30.c(0.15f, j))), null, ka2.a(0.0f, 0.0f), ka2.a(0.0f, Float.POSITIVE_INFINITY));
                        } else {
                            z = zL;
                            x04Var = new x04(a9.b(352321535));
                        }
                        xm2 xm2VarH = iy.h(androidx.compose.foundation.a.a(xm2VarF, x04Var, wn3.b(f3), 4), z ? 1.5f : 1.0f, z ? j : a9.b(872415231), wn3.b(f3));
                        boolean zC = e70Var4.c(dDoubleValue);
                        Object objN = e70Var4.N();
                        if (zC || objN == ahVar) {
                            objN = new ka1() { // from class: jt0
                                @Override // defpackage.ka1
                                public final Object invoke() {
                                    return DrawerScreensKt.RechargeScreen$lambda$228$lambda$206$lambda$203$lambda$202$lambda$200$lambda$199(dDoubleValue, tp2Var);
                                }
                            };
                            e70Var4.i0(objN);
                        }
                        xm2 xm2VarF2 = androidx.compose.foundation.a.f(xm2VarH, false, null, (ka1) objN, 7);
                        hk2 hk2VarD = cq.d(x74.o, false);
                        int i4 = e70Var4.P;
                        h43 h43VarN2 = e70Var4.n();
                        xm2 xm2VarA2 = dk2.A(x60Var2, xm2VarF2);
                        s60.h.getClass();
                        s70 s70Var2 = r60.b;
                        e70Var4.c0();
                        if (e70Var4.O) {
                            e70Var4.m(s70Var2);
                        } else {
                            e70Var4.l0();
                        }
                        rd2.L(x60Var2, r60.e, hk2VarD);
                        rd2.L(x60Var2, r60.d, h43VarN2);
                        vc vcVar2 = r60.f;
                        if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i4))) {
                            be.p(i4, e70Var4, i4, vcVar2);
                        }
                        rd2.L(x60Var2, r60.c, xm2VarA2);
                        hb4.b("$" + i3, null, c30.d, vk4.r(14), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                        e70Var4.r(true);
                        f2 = f3;
                        x60Var2 = x60Var;
                        z2 = true;
                        e70Var3 = e70Var4;
                        f = 1.0f;
                    } else {
                        e70 e70Var5 = e70Var3;
                        e70Var5.r(false);
                        e70Var5.r(z2);
                        String strRechargeScreen$lambda$141 = RechargeScreen$lambda$141(tp2Var);
                        long j3 = c30.d;
                        m94 m94VarP = qq1.p(j3, j3, a9.b(452984831), a9.b(352321535), 0L, j, a9.b(1152883967), x60Var, 2147477452);
                        vn3 vn3VarB = wn3.b(16.0f);
                        xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                        Object objN2 = e70Var5.N();
                        if (objN2 == ahVar) {
                            objN2 = new ek(18, tp2Var);
                            e70Var5.i0(objN2);
                        }
                        az2.a(strRechargeScreen$lambda$141, (ma1) objN2, xm2VarD, false, null, ComposableSingletons$DrawerScreensKt.INSTANCE.m84getLambda$362516704$app(), null, null, null, null, null, null, null, true, 0, 0, vn3VarB, m94VarP, x60Var, 1573296, 12582912, 1966008);
                    }
                }
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$206$lambda$203$lambda$202$lambda$200$lambda$199(double d, tp2 tp2Var) {
        tp2Var.setValue(String.valueOf((int) d));
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$206$lambda$205$lambda$204(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 RechargeScreen$lambda$228$lambda$213(List list, long j, v10 v10Var, AppViewModel appViewModel, x30 x30Var, x60 x60Var, int i) {
        uo uoVar = x74.u;
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                ah ahVar = d02.d;
                um2 um2Var = um2.a;
                xm2 xm2VarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 10.0f, 7);
                ao3 ao3VarA = zn3.a(ahVar, uoVar, x60Var, 54);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarN);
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
                xm2 xm2VarF = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(um2Var, 40.0f), 1.5f);
                y23 y23Var = fg4.g;
                cq.a(androidx.compose.foundation.a.b(xm2VarF, j, y23Var), x60Var, 0);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var, 10.0f));
                um2 um2Var2 = um2Var;
                uo uoVar2 = uoVar;
                hb4.b("بيانات التحويل", null, c30.d, vk4.r(20), j71.f, null, 0L, null, new b94(3), 0L, 0, false, 0, 0, null, x60Var, 200070, 0, 130514);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var2, 10.0f));
                long j2 = j;
                cq.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(um2Var2, 40.0f), 1.5f), j2, y23Var), x60Var, 0);
                int i3 = 1;
                e70Var3.r(true);
                e70 e70Var4 = e70Var3;
                hb4.b("الرجاء تحويل المبلغ المطلوب ونسخ المعرّف أدناه لتسهيل التحويل المالي سريعاً:", androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), a9.c(4289240022L), vk4.r(11), null, null, 0L, null, new b94(3), 0L, 0, false, 0, 0, null, x60Var, 3510, 0, 130544);
                x60 x60Var2 = x60Var;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    PaymentField paymentField = (PaymentField) it.next();
                    xm2 xm2VarK = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 4.0f, i3), a9.b(452984831), wn3.b(18.0f)), 1.0f, c30.c(0.55f, j2), wn3.b(18.0f)), 14.0f, 12.0f);
                    uo uoVar3 = uoVar2;
                    ao3 ao3VarA2 = zn3.a(d02.f, uoVar3, x60Var2, 54);
                    e70 e70Var5 = e70Var4;
                    int i4 = e70Var5.P;
                    h43 h43VarN2 = e70Var5.n();
                    xm2 xm2VarA2 = dk2.A(x60Var2, xm2VarK);
                    s60.h.getClass();
                    s70 s70Var2 = r60.b;
                    e70Var5.c0();
                    if (e70Var5.O) {
                        e70Var5.m(s70Var2);
                    } else {
                        e70Var5.l0();
                    }
                    vc vcVar2 = r60.e;
                    rd2.L(x60Var2, vcVar2, ao3VarA2);
                    vc vcVar3 = r60.d;
                    rd2.L(x60Var2, vcVar3, h43VarN2);
                    vc vcVar4 = r60.f;
                    if (e70Var5.O || !rp1.l(e70Var5.N(), Integer.valueOf(i4))) {
                        be.p(i4, e70Var5, i4, vcVar4);
                    }
                    vc vcVar5 = r60.c;
                    rd2.L(x60Var2, vcVar5, xm2VarA2);
                    um2 um2Var3 = um2Var2;
                    if (1.0f <= 0.0d) {
                        defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                        return null;
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                    uoVar2 = uoVar3;
                    w30 w30VarA = u30.a(d02.c, x74.w, x60Var2, 0);
                    int i5 = e70Var5.P;
                    h43 h43VarN3 = e70Var5.n();
                    xm2 xm2VarA3 = dk2.A(x60Var2, layoutWeightElement);
                    e70Var5.c0();
                    if (e70Var5.O) {
                        e70Var5.m(s70Var2);
                    } else {
                        e70Var5.l0();
                    }
                    rd2.L(x60Var2, vcVar2, w30VarA);
                    rd2.L(x60Var2, vcVar3, h43VarN3);
                    if (e70Var5.O || !rp1.l(e70Var5.N(), Integer.valueOf(i5))) {
                        be.p(i5, e70Var5, i5, vcVar4);
                    }
                    rd2.L(x60Var2, vcVar5, xm2VarA3);
                    String label = paymentField.getLabel();
                    long jR = vk4.r(11);
                    j71 j71Var = j71.f;
                    hb4.b(label, null, j2, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 199680, 0, 131026);
                    tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var3, 2.0f));
                    hb4.b(paymentField.getValue(), null, c30.d, vk4.r(18), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                    e70Var5.r(true);
                    tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var3, 8.0f));
                    c03 c03Var = rs.a;
                    qs qsVarA = rs.a(a9.c(4285352703L), 0L, 0L, x60Var, 14);
                    vn3 vn3VarB = wn3.b(14.0f);
                    c03 c03Var2 = new c03(12.0f, 6.0f, 12.0f, 6.0f);
                    xm2 xm2VarF2 = androidx.compose.foundation.layout.d.f(um2Var3, 38.0f);
                    boolean zI = e70Var5.i(v10Var) | e70Var5.g(paymentField) | e70Var5.i(appViewModel);
                    Object objN = e70Var5.N();
                    if (zI || objN == v60.a) {
                        objN = new ok(v10Var, paymentField, appViewModel, 5);
                        e70Var5.i0(objN);
                    }
                    x60Var2 = x60Var;
                    x20.a((ka1) objN, xm2VarF2, false, vn3VarB, qsVarA, null, null, c03Var2, ComposableSingletons$DrawerScreensKt.INSTANCE.m70getLambda$1004908128$app(), x60Var2, 817889328, 356);
                    e70Var5.r(true);
                    j2 = j;
                    e70Var4 = e70Var5;
                    um2Var2 = um2Var3;
                    i3 = 1;
                }
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$213$lambda$212$lambda$211$lambda$210$lambda$209(v10 v10Var, PaymentField paymentField, AppViewModel appViewModel) {
        ((l7) v10Var).a(new se(6, paymentField.getValue(), null));
        appViewModel.showNotification("تم نسخ " + paymentField.getLabel() + " بنجاح! 📋");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 RechargeScreen$lambda$228$lambda$225(long j, final th2 th2Var, tp2 tp2Var, tp2 tp2Var2, x30 x30Var, x60 x60Var, int i) {
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                uo uoVar = x74.u;
                um2 um2Var = um2.a;
                xm2 xm2VarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7);
                ao3 ao3VarA = zn3.a(d02.a, uoVar, x60Var, 48);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarN);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                vc vcVar = r60.e;
                rd2.L(x60Var, vcVar, ao3VarA);
                vc vcVar2 = r60.d;
                rd2.L(x60Var, vcVar2, h43VarN);
                vc vcVar3 = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar3);
                }
                vc vcVar4 = r60.c;
                rd2.L(x60Var, vcVar4, xm2VarA);
                nj1.a(qp1.R(), null, androidx.compose.foundation.layout.d.k(um2Var, 26.0f), a9.c(4294951175L), x60Var, 3504, 0);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var, 8.0f));
                long j2 = c30.d;
                long jR = vk4.r(18);
                j71 j71Var = j71.f;
                hb4.b("إثبات التحويل", null, j2, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200070, 0, 131026);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var, 8.0f));
                vn3 vn3VarA = wn3.a();
                long jB = a9.b(872415231);
                ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt = ComposableSingletons$DrawerScreensKt.INSTANCE;
                s64.a(null, vn3VarA, jB, 0L, 0.0f, null, composableSingletons$DrawerScreensKt.m73getLambda$1158147194$app(), x60Var, 12583296, 121);
                e70Var3.r(true);
                Uri uriRechargeScreen$lambda$147 = RechargeScreen$lambda$147(tp2Var);
                ah ahVar = v60.a;
                final int i3 = 0;
                if (uriRechargeScreen$lambda$147 != null) {
                    e70Var3.Y(-1087903697);
                    ha2.b(RechargeScreen$lambda$147(tp2Var), "إثبات الدفع", iy.h(qp1.w(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 180.0f), wn3.b(12.0f)), 1.0f, j, wn3.b(12.0f)), o90.a, x60Var, 1572912);
                    tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                    ao3 ao3VarA2 = zn3.a(new ch(8.0f, true, vc.r), uoVar, x60Var, 54);
                    int i4 = e70Var3.P;
                    h43 h43VarN2 = e70Var3.n();
                    xm2 xm2VarA2 = dk2.A(x60Var, um2Var);
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(x60Var, vcVar, ao3VarA2);
                    rd2.L(x60Var, vcVar2, h43VarN2);
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                        be.p(i4, e70Var3, i4, vcVar3);
                    }
                    rd2.L(x60Var, vcVar4, xm2VarA2);
                    c03 c03Var = rs.a;
                    qs qsVarA = rs.a(a9.c(4285352703L), 0L, 0L, x60Var, 14);
                    vn3 vn3VarB = wn3.b(12.0f);
                    boolean zI = e70Var3.i(th2Var);
                    Object objN = e70Var3.N();
                    if (zI || objN == ahVar) {
                        objN = new ka1() { // from class: et0
                            @Override // defpackage.ka1
                            public final Object invoke() {
                                int i5 = i3;
                                th2 th2Var2 = th2Var;
                                switch (i5) {
                                    case 0:
                                        return DrawerScreensKt.RechargeScreen$lambda$228$lambda$225$lambda$219$lambda$216$lambda$215(th2Var2);
                                    default:
                                        return DrawerScreensKt.RechargeScreen$lambda$228$lambda$225$lambda$221$lambda$220(th2Var2);
                                }
                            }
                        };
                        e70Var3.i0(objN);
                    }
                    x20.a((ka1) objN, null, false, vn3VarB, qsVarA, null, null, null, composableSingletons$DrawerScreensKt.m87getLambda$597514378$app(), x60Var, 805306368, 486);
                    qs qsVarA2 = rs.a(a9.c(4292617766L), 0L, 0L, x60Var, 14);
                    vn3 vn3VarB2 = wn3.b(12.0f);
                    Object objN2 = e70Var3.N();
                    if (objN2 == ahVar) {
                        objN2 = new gt0(tp2Var, tp2Var2, i3);
                        e70Var3.i0(objN2);
                    }
                    x20.a((ka1) objN2, null, false, vn3VarB2, qsVarA2, null, null, null, composableSingletons$DrawerScreensKt.getLambda$2060701805$app(), x60Var, 805306374, 486);
                    e70Var3.r(true);
                    e70Var3.r(false);
                } else {
                    e70Var3.Y(-1086156878);
                    xm2 xm2VarM170payDashedBorder4WTKRHQ = m170payDashedBorder4WTKRHQ(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 150.0f), ah.v(x20.c0(new c30(a9.b(587202559)), new c30(a9.b(234881023))), 0.0f, 0.0f, 14), wn3.b(20.0f), 4), a9.c(2293734655L));
                    boolean zI2 = e70Var3.i(th2Var);
                    Object objN3 = e70Var3.N();
                    if (zI2 || objN3 == ahVar) {
                        final int i5 = 1;
                        objN3 = new ka1() { // from class: et0
                            @Override // defpackage.ka1
                            public final Object invoke() {
                                int i52 = i5;
                                th2 th2Var2 = th2Var;
                                switch (i52) {
                                    case 0:
                                        return DrawerScreensKt.RechargeScreen$lambda$228$lambda$225$lambda$219$lambda$216$lambda$215(th2Var2);
                                    default:
                                        return DrawerScreensKt.RechargeScreen$lambda$228$lambda$225$lambda$221$lambda$220(th2Var2);
                                }
                            }
                        };
                        e70Var3.i0(objN3);
                    }
                    xm2 xm2VarF = androidx.compose.foundation.a.f(xm2VarM170payDashedBorder4WTKRHQ, false, null, (ka1) objN3, 7);
                    vo voVar = x74.o;
                    hk2 hk2VarD = cq.d(voVar, false);
                    int i6 = e70Var3.P;
                    h43 h43VarN3 = e70Var3.n();
                    xm2 xm2VarA3 = dk2.A(x60Var, xm2VarF);
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(x60Var, vcVar, hk2VarD);
                    rd2.L(x60Var, vcVar2, h43VarN3);
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i6))) {
                        be.p(i6, e70Var3, i6, vcVar3);
                    }
                    rd2.L(x60Var, vcVar4, xm2VarA3);
                    w30 w30VarA = u30.a(d02.c, x74.x, x60Var, 48);
                    int i7 = e70Var3.P;
                    h43 h43VarN4 = e70Var3.n();
                    xm2 xm2VarA4 = dk2.A(x60Var, um2Var);
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(x60Var, vcVar, w30VarA);
                    rd2.L(x60Var, vcVar2, h43VarN4);
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i7))) {
                        be.p(i7, e70Var3, i7, vcVar3);
                    }
                    rd2.L(x60Var, vcVar4, xm2VarA4);
                    xm2 xm2VarA5 = androidx.compose.foundation.a.a(androidx.compose.foundation.layout.d.k(um2Var, 76.0f), ah.t(x20.c0(new c30(a9.b(1437043706)), new c30(c30.i)), 0L, 0.0f, 14), wn3.a, 4);
                    hk2 hk2VarD2 = cq.d(voVar, false);
                    int i8 = e70Var3.P;
                    h43 h43VarN5 = e70Var3.n();
                    xm2 xm2VarA6 = dk2.A(x60Var, xm2VarA5);
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(x60Var, vcVar, hk2VarD2);
                    rd2.L(x60Var, vcVar2, h43VarN5);
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i8))) {
                        be.p(i8, e70Var3, i8, vcVar3);
                    }
                    rd2.L(x60Var, vcVar4, xm2VarA6);
                    ik1 ik1VarB = dk2.o;
                    if (ik1VarB == null) {
                        hk1 hk1Var = new hk1("Filled.CloudUpload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i9 = lm4.a;
                        x04 x04Var = new x04(c30.b);
                        sg sgVarD = be.d(19.35f, 10.04f);
                        sgVarD.g(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
                        sgVarD.g(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
                        sgVarD.g(2.34f, 8.36f, 0.0f, 10.91f, 0.0f, 14.0f);
                        sgVarD.h(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
                        sgVarD.j(13.0f);
                        sgVarD.h(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
                        sgVarD.h(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
                        sgVarD.f();
                        sgVarD.m(14.0f, 13.0f);
                        sgVarD.s(4.0f);
                        sgVarD.j(-4.0f);
                        sgVarD.s(-4.0f);
                        sgVarD.i(7.0f);
                        sgVarD.l(5.0f, -5.0f);
                        sgVarD.l(5.0f, 5.0f);
                        sgVarD.j(-3.0f);
                        sgVarD.f();
                        hk1.a(hk1Var, sgVarD.b, x04Var);
                        ik1VarB = hk1Var.b();
                        dk2.o = ik1VarB;
                    }
                    ik1 ik1Var = ik1VarB;
                    nj1.a(ik1Var, null, androidx.compose.foundation.layout.d.k(um2Var, 44.0f), a9.c(4291081725L), x60Var, 3504, 0);
                    s00.s(e70Var3, true, um2Var, 8.0f, x60Var);
                    hb4.b("اضغط لإرفاق صورة الإيصال 📸", null, j2, vk4.r(15), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200070, 0, 131026);
                    tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 2.0f));
                    hb4.b("يساعد الإيصال في تسريع مراجعة طلبك", null, a9.c(4289240022L), vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131058);
                    be.r(e70Var3, true, true, false);
                }
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$225$lambda$219$lambda$216$lambda$215(th2 th2Var) {
        th2Var.a("image/*");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$225$lambda$219$lambda$218$lambda$217(tp2 tp2Var, tp2 tp2Var2) {
        tp2Var.setValue(null);
        tp2Var2.setValue("");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$225$lambda$221$lambda$220(th2 th2Var) {
        th2Var.a("image/*");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$228$lambda$227$lambda$226(AppViewModel appViewModel, tp2 tp2Var, tp2 tp2Var2, tp2 tp2Var3, tp2 tp2Var4, tp2 tp2Var5) {
        boolean zRechargeScreen$lambda$153 = RechargeScreen$lambda$153(tp2Var);
        ti4 ti4Var = ti4.a;
        if (zRechargeScreen$lambda$153) {
            appViewModel.showNotification("جارٍ تجهيز الصورة...");
            return ti4Var;
        }
        Double D = f44.D(RechargeScreen$lambda$141(tp2Var2));
        if (D == null || D.doubleValue() <= 0.0d) {
            appViewModel.showNotification("يرجى إدخال مبلغ صحيح وصالح للشحن.");
            return ti4Var;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - RechargeScreen$lambda$156(tp2Var3) < 15000) {
            appViewModel.showNotification("تم إرسال طلبك للتو، انتظر قليلاً.");
            return ti4Var;
        }
        RechargeScreen$lambda$157(tp2Var3, jCurrentTimeMillis);
        appViewModel.rechargeBalance(D.doubleValue(), RechargeScreen$lambda$144(tp2Var4), RechargeScreen$lambda$150(tp2Var5));
        return ti4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 RechargeScreen$lambda$229(AppViewModel appViewModel, ka1 ka1Var, int i, int i2, x60 x60Var, int i3) {
        RechargeScreen(appViewModel, ka1Var, x60Var, ka2.T(i | 1), i2);
        return ti4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SettingsScreen(final AppViewModel appViewModel, ka1 ka1Var, x60 x60Var, int i, int i2) {
        int i3;
        ka1 ka1Var2;
        ah ahVar;
        ka1 ka1Var3;
        tp2 tp2VarF;
        Object objN;
        final tp2 tp2Var;
        Object objN2;
        tp2 tp2Var2;
        Object objN3;
        final tp2 tp2Var3;
        Object objN4;
        final tp2 tp2Var4;
        Object objN5;
        final tp2 tp2Var5;
        Object objN6;
        tp2 tp2Var6;
        Object objN7;
        tp2 tp2Var7;
        Object objN8;
        tp2 tp2Var8;
        Object objN9;
        final tp2 tp2Var9;
        Object objN10;
        tp2 tp2Var10;
        Object objN11;
        Object objN12;
        boolean zG;
        Object objN13;
        tp2 tp2Var11;
        tp2 tp2Var12;
        tp2 tp2Var13;
        tp2 tp2Var14;
        tp2 tp2Var15;
        int i4;
        int i5;
        int i6;
        int i7;
        ik1 ik1VarB;
        float f;
        float f2;
        ik1 ik1VarB2;
        boolean zI;
        Object objN14;
        e70 e70Var;
        float f3;
        ka1 ka1Var4;
        jg3 jg3VarV;
        gd3 gd3Var = gd3.x;
        appViewModel.getClass();
        e70 e70Var2 = (e70) x60Var;
        e70Var2.a0(-125005730);
        if ((i & 6) == 0) {
            i3 = i | (e70Var2.i(appViewModel) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                ka1Var2 = ka1Var;
                i3 |= e70Var2.i(ka1Var2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !e70Var2.E()) {
                ahVar = v60.a;
                if (i8 == 0) {
                    Object objN15 = e70Var2.N();
                    if (objN15 == ahVar) {
                        objN15 = new n2(27);
                        e70Var2.i0(objN15);
                    }
                    ka1Var3 = (ka1) objN15;
                } else {
                    ka1Var3 = ka1Var2;
                }
                final Context context = (Context) e70Var2.l(AndroidCompositionLocals_androidKt.b);
                tp2VarF = vk4.f(appViewModel.getUserProfile(), e70Var2);
                objN = e70Var2.N();
                if (objN == ahVar) {
                    objN = q92.u(SettingsScreen$lambda$433(tp2VarF).getName(), gd3Var);
                    e70Var2.i0(objN);
                }
                tp2Var = (tp2) objN;
                objN2 = e70Var2.N();
                if (objN2 == ahVar) {
                    objN2 = q92.u(SettingsScreen$lambda$433(tp2VarF).getPhone(), gd3Var);
                    e70Var2.i0(objN2);
                }
                tp2Var2 = (tp2) objN2;
                objN3 = e70Var2.N();
                if (objN3 == ahVar) {
                    objN3 = q92.u(SettingsScreen$lambda$433(tp2VarF).getEmail(), gd3Var);
                    e70Var2.i0(objN3);
                }
                tp2Var3 = (tp2) objN3;
                objN4 = e70Var2.N();
                if (objN4 == ahVar) {
                    objN4 = q92.u("", gd3Var);
                    e70Var2.i0(objN4);
                }
                tp2Var4 = (tp2) objN4;
                objN5 = e70Var2.N();
                if (objN5 == ahVar) {
                    objN5 = q92.u(SettingsScreen$lambda$433(tp2VarF).getAvatar(), gd3Var);
                    e70Var2.i0(objN5);
                }
                tp2Var5 = (tp2) objN5;
                objN6 = e70Var2.N();
                if (objN6 == ahVar) {
                    objN6 = q92.u(Boolean.valueOf(SettingsScreen$lambda$433(tp2VarF).getReceiveNotifications()), gd3Var);
                    e70Var2.i0(objN6);
                }
                tp2Var6 = (tp2) objN6;
                objN7 = e70Var2.N();
                if (objN7 == ahVar) {
                    objN7 = q92.u(Boolean.valueOf(SettingsScreen$lambda$433(tp2VarF).getReceiveNewProducts()), gd3Var);
                    e70Var2.i0(objN7);
                }
                tp2Var7 = (tp2) objN7;
                objN8 = e70Var2.N();
                if (objN8 == ahVar) {
                    objN8 = q92.u(SettingsScreen$lambda$433(tp2VarF).getAppLanguage(), gd3Var);
                    e70Var2.i0(objN8);
                }
                tp2Var8 = (tp2) objN8;
                objN9 = e70Var2.N();
                if (objN9 == ahVar) {
                    objN9 = q92.u(SettingsScreen$lambda$433(tp2VarF).getDisplayCurrency(), gd3Var);
                    e70Var2.i0(objN9);
                }
                tp2Var9 = (tp2) objN9;
                objN10 = e70Var2.N();
                if (objN10 == ahVar) {
                    objN10 = q92.u(SettingsScreen$lambda$433(tp2VarF).getGeminiApiKey(), gd3Var);
                    e70Var2.i0(objN10);
                }
                tp2Var10 = (tp2) objN10;
                objN11 = e70Var2.N();
                if (objN11 == ahVar) {
                    objN11 = q92.u(Boolean.FALSE, gd3Var);
                    e70Var2.i0(objN11);
                }
                final tp2 tp2Var16 = (tp2) objN11;
                objN12 = e70Var2.N();
                if (objN12 == ahVar) {
                    u70 u70Var = new u70(qh4.q(e70Var2));
                    e70Var2.i0(u70Var);
                    objN12 = u70Var;
                }
                na0 na0Var = ((u70) objN12).a;
                UserProfile userProfileSettingsScreen$lambda$433 = SettingsScreen$lambda$433(tp2VarF);
                zG = e70Var2.g(tp2VarF);
                objN13 = e70Var2.N();
                if (!zG || objN13 == ahVar) {
                    DrawerScreensKt$SettingsScreen$2$1 drawerScreensKt$SettingsScreen$2$1 = new DrawerScreensKt$SettingsScreen$2$1(tp2VarF, tp2Var, tp2Var2, tp2Var3, tp2Var4, tp2Var5, tp2Var6, tp2Var7, tp2Var8, tp2Var9, tp2Var10, null);
                    tp2Var11 = tp2Var6;
                    tp2Var12 = tp2Var7;
                    tp2Var13 = tp2Var8;
                    tp2Var14 = tp2Var10;
                    tp2Var15 = tp2Var2;
                    e70Var2.i0(drawerScreensKt$SettingsScreen$2$1);
                    objN13 = drawerScreensKt$SettingsScreen$2$1;
                } else {
                    tp2Var11 = tp2Var6;
                    tp2Var12 = tp2Var7;
                    tp2Var13 = tp2Var8;
                    tp2Var14 = tp2Var10;
                    tp2Var15 = tp2Var2;
                }
                qh4.g(e70Var2, (ab1) objN13, userProfileSettingsScreen$lambda$433);
                xm2 xm2VarM = androidx.compose.foundation.layout.a.m(ka2.V(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.c, ColorKt.getDeepNavyPurple(), fg4.g), ka2.G(e70Var2)), 16.0f, 16.0f, 16.0f, 120.0f);
                zg zgVar = d02.c;
                to toVar = x74.w;
                w30 w30VarA = u30.a(zgVar, toVar, e70Var2, 0);
                int i9 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(e70Var2, xm2VarM);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.l0();
                } else {
                    e70Var2.m(s70Var);
                }
                vc vcVar = r60.e;
                rd2.L(e70Var2, vcVar, w30VarA);
                vc vcVar2 = r60.d;
                rd2.L(e70Var2, vcVar2, h43VarN);
                vc vcVar3 = r60.f;
                if (e70Var2.O) {
                    i4 = i3;
                    if (!rp1.l(e70Var2.N(), Integer.valueOf(i9))) {
                    }
                    vc vcVar4 = r60.c;
                    rd2.L(e70Var2, vcVar4, xm2VarA);
                    um2 um2Var = um2.a;
                    xm2 xm2VarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                    uo uoVar = x74.u;
                    ka1 ka1Var5 = ka1Var3;
                    ao3 ao3VarA = zn3.a(d02.f, uoVar, e70Var2, 54);
                    i5 = e70Var2.P;
                    h43 h43VarN2 = e70Var2.n();
                    xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarN);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.m(s70Var);
                    } else {
                        e70Var2.l0();
                    }
                    rd2.L(e70Var2, vcVar, ao3VarA);
                    rd2.L(e70Var2, vcVar2, h43VarN2);
                    if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i5))) {
                        be.p(i5, e70Var2, i5, vcVar3);
                    }
                    rd2.L(e70Var2, vcVar4, xm2VarA2);
                    ao3 ao3VarA2 = zn3.a(new ch(10.0f, true, vc.r), uoVar, e70Var2, 54);
                    i6 = e70Var2.P;
                    h43 h43VarN3 = e70Var2.n();
                    xm2 xm2VarA3 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar, ao3VarA2);
                    rd2.L(e70Var2, vcVar2, h43VarN3);
                    if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i6))) {
                        be.p(i6, e70Var2, i6, vcVar3);
                    }
                    rd2.L(e70Var2, vcVar4, xm2VarA3);
                    xm2 xm2VarK = androidx.compose.foundation.layout.d.k(um2Var, 40.0f);
                    long jB = a9.b(522070331);
                    vn3 vn3Var = wn3.a;
                    xm2 xm2VarH = iy.h(androidx.compose.foundation.a.b(xm2VarK, jB, vn3Var), 1.0f, a9.c(4281092222L), vn3Var);
                    ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt = ComposableSingletons$DrawerScreensKt.INSTANCE;
                    tg0.O(ka1Var5, xm2VarH, false, null, composableSingletons$DrawerScreensKt.getLambda$615990969$app(), e70Var2, ((i4 >> 3) & 14) | 196608, 28);
                    w30 w30VarA2 = u30.a(zgVar, toVar, e70Var2, 0);
                    i7 = e70Var2.P;
                    h43 h43VarN4 = e70Var2.n();
                    xm2 xm2VarA4 = dk2.A(e70Var2, um2Var);
                    e70Var2.c0();
                    if (e70Var2.O) {
                        e70Var2.l0();
                    } else {
                        e70Var2.m(s70Var);
                    }
                    rd2.L(e70Var2, vcVar, w30VarA2);
                    rd2.L(e70Var2, vcVar2, h43VarN4);
                    if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i7))) {
                        be.p(i7, e70Var2, i7, vcVar3);
                    }
                    rd2.L(e70Var2, vcVar4, xm2VarA4);
                    GlassmorphismKt.m59GradientTextDRn_gH4("إعدادات الحساب والتطبيق", vk4.r(22), j71.f, null, e70Var2, 438, 8);
                    hb4.b("تخصيص بياناتك وصورة حسابك وعملة العرض", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
                    e70Var2.r(true);
                    e70Var2.r(true);
                    s64.a(null, wn3.b(12.0f), a9.b(570479359), 0L, 0.0f, tg0.J(1.0f, c30.c(0.5f, ColorKt.getElectricBlue())), composableSingletons$DrawerScreensKt.getLambda$1613997779$app(), e70Var2, 14156160, 57);
                    e70Var2.r(true);
                    ik1VarB = ha2.b;
                    if (ik1VarB == null) {
                        f = 1.0f;
                    } else {
                        hk1 hk1Var = new hk1("Filled.ManageAccounts", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i10 = lm4.a;
                        long j = c30.b;
                        x04 x04Var = new x04(j);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new i33(10.0f, 8.0f));
                        arrayList.add(new q33(-4.0f, 0.0f));
                        arrayList.add(new m33(4.0f, 4.0f, 0.0f, true, true, 8.0f, 0.0f));
                        arrayList.add(new m33(4.0f, 4.0f, 0.0f, true, true, -8.0f, 0.0f));
                        hk1.a(hk1Var, arrayList, x04Var);
                        x04 x04Var2 = new x04(j);
                        sg sgVarD = be.d(10.67f, 13.02f);
                        sgVarD.g(10.45f, 13.01f, 10.23f, 13.0f, 10.0f, 13.0f);
                        sgVarD.h(-2.42f, 0.0f, -4.68f, 0.67f, -6.61f, 1.82f);
                        sgVarD.g(2.51f, 15.34f, 2.0f, 16.32f, 2.0f, 17.35f);
                        sgVarD.r(20.0f);
                        sgVarD.j(9.26f);
                        sgVarD.g(10.47f, 18.87f, 10.0f, 17.49f, 10.0f, 16.0f);
                        sgVarD.g(10.0f, 14.93f, 10.25f, 13.93f, 10.67f, 13.02f);
                        sgVarD.f();
                        hk1.a(hk1Var, sgVarD.b, x04Var2);
                        x04 x04Var3 = new x04(j);
                        sg sgVarD2 = be.d(20.75f, 16.0f);
                        sgVarD2.h(0.0f, -0.22f, -0.03f, -0.42f, -0.06f, -0.63f);
                        sgVarD2.l(1.14f, -1.01f);
                        sgVarD2.l(-1.0f, -1.73f);
                        sgVarD2.l(-1.45f, 0.49f);
                        sgVarD2.h(-0.32f, -0.27f, -0.68f, -0.48f, -1.08f, -0.63f);
                        sgVarD2.k(18.0f, 11.0f);
                        sgVarD2.j(-2.0f);
                        sgVarD2.l(-0.3f, 1.49f);
                        sgVarD2.h(-0.4f, 0.15f, -0.76f, 0.36f, -1.08f, 0.63f);
                        sgVarD2.l(-1.45f, -0.49f);
                        sgVarD2.l(-1.0f, 1.73f);
                        sgVarD2.l(1.14f, 1.01f);
                        sgVarD2.h(-0.03f, 0.21f, -0.06f, 0.41f, -0.06f, 0.63f);
                        sgVarD2.p(0.03f, 0.42f, 0.06f, 0.63f);
                        sgVarD2.l(-1.14f, 1.01f);
                        sgVarD2.l(1.0f, 1.73f);
                        sgVarD2.l(1.45f, -0.49f);
                        sgVarD2.h(0.32f, 0.27f, 0.68f, 0.48f, 1.08f, 0.63f);
                        sgVarD2.k(16.0f, 21.0f);
                        sgVarD2.j(2.0f);
                        sgVarD2.l(0.3f, -1.49f);
                        sgVarD2.h(0.4f, -0.15f, 0.76f, -0.36f, 1.08f, -0.63f);
                        sgVarD2.l(1.45f, 0.49f);
                        f = 1.0f;
                        sgVarD2.l(1.0f, -1.73f);
                        sgVarD2.l(-1.14f, -1.01f);
                        sgVarD2.g(20.72f, 16.42f, 20.75f, 16.22f, 20.75f, 16.0f);
                        sgVarD2.f();
                        sgVarD2.m(17.0f, 18.0f);
                        sgVarD2.h(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                        sgVarD2.p(0.9f, -2.0f, 2.0f, -2.0f);
                        sgVarD2.p(2.0f, 0.9f, 2.0f, 2.0f);
                        sgVarD2.o(18.1f, 18.0f, 17.0f, 18.0f);
                        sgVarD2.f();
                        hk1.a(hk1Var, sgVarD2.b, x04Var3);
                        ik1VarB = hk1Var.b();
                        ha2.b = ik1VarB;
                    }
                    f2 = f;
                    SettingsPartsKt.m61SettingsCardT042LqI("تعديل البيانات الشخصية", ik1VarB, a9.c(4281062600L), null, rp1.P(113359176, new cb1() { // from class: kt0
                        @Override // defpackage.cb1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            int iIntValue = ((Integer) obj3).intValue();
                            return DrawerScreensKt.SettingsScreen$lambda$497$lambda$481(tp2Var, tp2Var3, tp2Var4, tp2Var16, (x30) obj, (x60) obj2, iIntValue);
                        }
                    }, e70Var2), e70Var2, 24966, 8);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                    ik1VarB2 = ka2.a;
                    if (ik1VarB2 == null) {
                        hk1 hk1Var2 = new hk1("Filled.PhotoCamera", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i11 = lm4.a;
                        long j2 = c30.b;
                        x04 x04Var4 = new x04(j2);
                        ArrayList arrayList2 = new ArrayList(32);
                        arrayList2.add(new i33(12.0f, 12.0f));
                        arrayList2.add(new q33(-3.2f, 0.0f));
                        arrayList2.add(new m33(3.2f, 3.2f, 0.0f, true, true, 6.4f, 0.0f));
                        arrayList2.add(new m33(3.2f, 3.2f, 0.0f, true, true, -6.4f, 0.0f));
                        hk1.a(hk1Var2, arrayList2, x04Var4);
                        x04 x04Var5 = new x04(j2);
                        sg sgVar = new sg((byte) 0, 3);
                        sgVar.m(9.0f, 2.0f);
                        sgVar.k(7.17f, 4.0f);
                        sgVar.k(4.0f, 4.0f);
                        sgVar.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        sgVar.s(12.0f);
                        sgVar.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        sgVar.j(16.0f);
                        sgVar.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        sgVar.k(22.0f, 6.0f);
                        sgVar.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        sgVar.j(-3.17f);
                        sgVar.k(15.0f, 2.0f);
                        sgVar.k(9.0f, 2.0f);
                        sgVar.f();
                        sgVar.m(12.0f, 17.0f);
                        sgVar.h(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
                        sgVar.p(2.24f, -5.0f, 5.0f, -5.0f);
                        sgVar.p(5.0f, 2.24f, 5.0f, 5.0f);
                        sgVar.p(-2.24f, 5.0f, -5.0f, 5.0f);
                        sgVar.f();
                        hk1.a(hk1Var2, sgVar.b, x04Var5);
                        ik1VarB2 = hk1Var2.b();
                        ka2.a = ik1VarB2;
                    }
                    SettingsPartsKt.m61SettingsCardT042LqI("صورة الملف الشخصي", ik1VarB2, a9.c(4290223359L), null, rp1.P(-1738311105, new ps0(1, tp2Var5), e70Var2), e70Var2, 24966, 8);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                    SettingsPartsKt.m61SettingsCardT042LqI("عملة العرض", s92.l(), a9.c(4278249078L), null, rp1.P(-1545379904, new ps0(2, tp2Var9), e70Var2), e70Var2, 24966, 8);
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 20.0f));
                    zI = e70Var2.i(appViewModel) | e70Var2.i(context);
                    objN14 = e70Var2.N();
                    if (!zI || objN14 == ahVar) {
                        e70Var = e70Var2;
                        final tp2 tp2Var17 = tp2Var15;
                        final tp2 tp2Var18 = tp2Var11;
                        final tp2 tp2Var19 = tp2Var12;
                        final tp2 tp2Var20 = tp2Var13;
                        final tp2 tp2Var21 = tp2Var14;
                        f3 = f2;
                        ka1 ka1Var6 = new ka1() { // from class: lt0
                            @Override // defpackage.ka1
                            public final Object invoke() {
                                return DrawerScreensKt.SettingsScreen$lambda$497$lambda$496$lambda$495(appViewModel, context, tp2Var, tp2Var17, tp2Var3, tp2Var4, tp2Var5, tp2Var18, tp2Var19, tp2Var20, tp2Var9, tp2Var21);
                            }
                        };
                        e70Var.i0(ka1Var6);
                        objN14 = ka1Var6;
                    } else {
                        e70Var = e70Var2;
                        f3 = f2;
                    }
                    e70 e70Var3 = e70Var;
                    SettingsPartsKt.SettingsSaveButton("حفظ التغييرات", (ka1) objN14, androidx.compose.foundation.layout.d.d(um2Var, f3), e70Var3, 390, 0);
                    e70Var2 = e70Var3;
                    tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 16.0f));
                    GlassmorphismKt.GlassPanel(androidx.compose.foundation.layout.d.d(um2Var, f3), null, composableSingletons$DrawerScreensKt.getLambda$1256869851$app(), e70Var3, 390, 2);
                    e70Var2.r(true);
                    ka1Var4 = ka1Var5;
                } else {
                    i4 = i3;
                }
                be.p(i9, e70Var2, i9, vcVar3);
                vc vcVar42 = r60.c;
                rd2.L(e70Var2, vcVar42, xm2VarA);
                um2 um2Var2 = um2.a;
                xm2 xm2VarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                uo uoVar2 = x74.u;
                ka1 ka1Var52 = ka1Var3;
                ao3 ao3VarA3 = zn3.a(d02.f, uoVar2, e70Var2, 54);
                i5 = e70Var2.P;
                h43 h43VarN22 = e70Var2.n();
                xm2 xm2VarA22 = dk2.A(e70Var2, xm2VarN2);
                e70Var2.c0();
                if (e70Var2.O) {
                }
                rd2.L(e70Var2, vcVar, ao3VarA3);
                rd2.L(e70Var2, vcVar2, h43VarN22);
                if (e70Var2.O) {
                    be.p(i5, e70Var2, i5, vcVar3);
                    rd2.L(e70Var2, vcVar42, xm2VarA22);
                    ao3 ao3VarA22 = zn3.a(new ch(10.0f, true, vc.r), uoVar2, e70Var2, 54);
                    i6 = e70Var2.P;
                    h43 h43VarN32 = e70Var2.n();
                    xm2 xm2VarA32 = dk2.A(e70Var2, um2Var2);
                    e70Var2.c0();
                    if (e70Var2.O) {
                    }
                    rd2.L(e70Var2, vcVar, ao3VarA22);
                    rd2.L(e70Var2, vcVar2, h43VarN32);
                    if (!e70Var2.O) {
                        be.p(i6, e70Var2, i6, vcVar3);
                        rd2.L(e70Var2, vcVar42, xm2VarA32);
                        xm2 xm2VarK2 = androidx.compose.foundation.layout.d.k(um2Var2, 40.0f);
                        long jB2 = a9.b(522070331);
                        vn3 vn3Var2 = wn3.a;
                        xm2 xm2VarH2 = iy.h(androidx.compose.foundation.a.b(xm2VarK2, jB2, vn3Var2), 1.0f, a9.c(4281092222L), vn3Var2);
                        ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt2 = ComposableSingletons$DrawerScreensKt.INSTANCE;
                        tg0.O(ka1Var52, xm2VarH2, false, null, composableSingletons$DrawerScreensKt2.getLambda$615990969$app(), e70Var2, ((i4 >> 3) & 14) | 196608, 28);
                        w30 w30VarA22 = u30.a(zgVar, toVar, e70Var2, 0);
                        i7 = e70Var2.P;
                        h43 h43VarN42 = e70Var2.n();
                        xm2 xm2VarA42 = dk2.A(e70Var2, um2Var2);
                        e70Var2.c0();
                        if (e70Var2.O) {
                        }
                        rd2.L(e70Var2, vcVar, w30VarA22);
                        rd2.L(e70Var2, vcVar2, h43VarN42);
                        if (!e70Var2.O) {
                            be.p(i7, e70Var2, i7, vcVar3);
                            rd2.L(e70Var2, vcVar42, xm2VarA42);
                            GlassmorphismKt.m59GradientTextDRn_gH4("إعدادات الحساب والتطبيق", vk4.r(22), j71.f, null, e70Var2, 438, 8);
                            hb4.b("تخصيص بياناتك وصورة حسابك وعملة العرض", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
                            e70Var2.r(true);
                            e70Var2.r(true);
                            s64.a(null, wn3.b(12.0f), a9.b(570479359), 0L, 0.0f, tg0.J(1.0f, c30.c(0.5f, ColorKt.getElectricBlue())), composableSingletons$DrawerScreensKt2.getLambda$1613997779$app(), e70Var2, 14156160, 57);
                            e70Var2.r(true);
                            ik1VarB = ha2.b;
                            if (ik1VarB == null) {
                            }
                            f2 = f;
                            SettingsPartsKt.m61SettingsCardT042LqI("تعديل البيانات الشخصية", ik1VarB, a9.c(4281062600L), null, rp1.P(113359176, new cb1() { // from class: kt0
                                @Override // defpackage.cb1
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int iIntValue = ((Integer) obj3).intValue();
                                    return DrawerScreensKt.SettingsScreen$lambda$497$lambda$481(tp2Var, tp2Var3, tp2Var4, tp2Var16, (x30) obj, (x60) obj2, iIntValue);
                                }
                            }, e70Var2), e70Var2, 24966, 8);
                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var2, 16.0f));
                            ik1VarB2 = ka2.a;
                            if (ik1VarB2 == null) {
                            }
                            SettingsPartsKt.m61SettingsCardT042LqI("صورة الملف الشخصي", ik1VarB2, a9.c(4290223359L), null, rp1.P(-1738311105, new ps0(1, tp2Var5), e70Var2), e70Var2, 24966, 8);
                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var2, 16.0f));
                            SettingsPartsKt.m61SettingsCardT042LqI("عملة العرض", s92.l(), a9.c(4278249078L), null, rp1.P(-1545379904, new ps0(2, tp2Var9), e70Var2), e70Var2, 24966, 8);
                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var2, 20.0f));
                            zI = e70Var2.i(appViewModel) | e70Var2.i(context);
                            objN14 = e70Var2.N();
                            if (zI) {
                                e70Var = e70Var2;
                                final tp2 tp2Var172 = tp2Var15;
                                final tp2 tp2Var182 = tp2Var11;
                                final tp2 tp2Var192 = tp2Var12;
                                final tp2 tp2Var202 = tp2Var13;
                                final tp2 tp2Var212 = tp2Var14;
                                f3 = f2;
                                ka1 ka1Var62 = new ka1() { // from class: lt0
                                    @Override // defpackage.ka1
                                    public final Object invoke() {
                                        return DrawerScreensKt.SettingsScreen$lambda$497$lambda$496$lambda$495(appViewModel, context, tp2Var, tp2Var172, tp2Var3, tp2Var4, tp2Var5, tp2Var182, tp2Var192, tp2Var202, tp2Var9, tp2Var212);
                                    }
                                };
                                e70Var.i0(ka1Var62);
                                objN14 = ka1Var62;
                                e70 e70Var32 = e70Var;
                                SettingsPartsKt.SettingsSaveButton("حفظ التغييرات", (ka1) objN14, androidx.compose.foundation.layout.d.d(um2Var2, f3), e70Var32, 390, 0);
                                e70Var2 = e70Var32;
                                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var2, 16.0f));
                                GlassmorphismKt.GlassPanel(androidx.compose.foundation.layout.d.d(um2Var2, f3), null, composableSingletons$DrawerScreensKt2.getLambda$1256869851$app(), e70Var32, 390, 2);
                                e70Var2.r(true);
                                ka1Var4 = ka1Var52;
                            }
                        }
                    }
                }
            } else {
                e70Var2.S();
                ka1Var4 = ka1Var2;
            }
            jg3VarV = e70Var2.v();
            if (jg3VarV == null) {
                jg3VarV.d = new it0(appViewModel, ka1Var4, i, i2, 1);
                return;
            }
            return;
        }
        i3 |= 48;
        ka1Var2 = ka1Var;
        if ((i3 & 19) == 18) {
            ahVar = v60.a;
            if (i8 == 0) {
            }
            final Context context2 = (Context) e70Var2.l(AndroidCompositionLocals_androidKt.b);
            tp2VarF = vk4.f(appViewModel.getUserProfile(), e70Var2);
            objN = e70Var2.N();
            if (objN == ahVar) {
            }
            tp2Var = (tp2) objN;
            objN2 = e70Var2.N();
            if (objN2 == ahVar) {
            }
            tp2Var2 = (tp2) objN2;
            objN3 = e70Var2.N();
            if (objN3 == ahVar) {
            }
            tp2Var3 = (tp2) objN3;
            objN4 = e70Var2.N();
            if (objN4 == ahVar) {
            }
            tp2Var4 = (tp2) objN4;
            objN5 = e70Var2.N();
            if (objN5 == ahVar) {
            }
            tp2Var5 = (tp2) objN5;
            objN6 = e70Var2.N();
            if (objN6 == ahVar) {
            }
            tp2Var6 = (tp2) objN6;
            objN7 = e70Var2.N();
            if (objN7 == ahVar) {
            }
            tp2Var7 = (tp2) objN7;
            objN8 = e70Var2.N();
            if (objN8 == ahVar) {
            }
            tp2Var8 = (tp2) objN8;
            objN9 = e70Var2.N();
            if (objN9 == ahVar) {
            }
            tp2Var9 = (tp2) objN9;
            objN10 = e70Var2.N();
            if (objN10 == ahVar) {
            }
            tp2Var10 = (tp2) objN10;
            objN11 = e70Var2.N();
            if (objN11 == ahVar) {
            }
            final tp2 tp2Var162 = (tp2) objN11;
            objN12 = e70Var2.N();
            if (objN12 == ahVar) {
            }
            na0 na0Var2 = ((u70) objN12).a;
            UserProfile userProfileSettingsScreen$lambda$4332 = SettingsScreen$lambda$433(tp2VarF);
            zG = e70Var2.g(tp2VarF);
            objN13 = e70Var2.N();
            if (zG) {
                DrawerScreensKt$SettingsScreen$2$1 drawerScreensKt$SettingsScreen$2$12 = new DrawerScreensKt$SettingsScreen$2$1(tp2VarF, tp2Var, tp2Var2, tp2Var3, tp2Var4, tp2Var5, tp2Var6, tp2Var7, tp2Var8, tp2Var9, tp2Var10, null);
                tp2Var11 = tp2Var6;
                tp2Var12 = tp2Var7;
                tp2Var13 = tp2Var8;
                tp2Var14 = tp2Var10;
                tp2Var15 = tp2Var2;
                e70Var2.i0(drawerScreensKt$SettingsScreen$2$12);
                objN13 = drawerScreensKt$SettingsScreen$2$12;
                qh4.g(e70Var2, (ab1) objN13, userProfileSettingsScreen$lambda$4332);
                xm2 xm2VarM2 = androidx.compose.foundation.layout.a.m(ka2.V(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.c, ColorKt.getDeepNavyPurple(), fg4.g), ka2.G(e70Var2)), 16.0f, 16.0f, 16.0f, 120.0f);
                zg zgVar2 = d02.c;
                to toVar2 = x74.w;
                w30 w30VarA3 = u30.a(zgVar2, toVar2, e70Var2, 0);
                int i92 = e70Var2.P;
                h43 h43VarN5 = e70Var2.n();
                xm2 xm2VarA5 = dk2.A(e70Var2, xm2VarM2);
                s60.h.getClass();
                s70 s70Var2 = r60.b;
                e70Var2.c0();
                if (e70Var2.O) {
                }
                vc vcVar5 = r60.e;
                rd2.L(e70Var2, vcVar5, w30VarA3);
                vc vcVar22 = r60.d;
                rd2.L(e70Var2, vcVar22, h43VarN5);
                vc vcVar32 = r60.f;
                if (e70Var2.O) {
                }
                be.p(i92, e70Var2, i92, vcVar32);
                vc vcVar422 = r60.c;
                rd2.L(e70Var2, vcVar422, xm2VarA5);
                um2 um2Var22 = um2.a;
                xm2 xm2VarN22 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var22, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                uo uoVar22 = x74.u;
                ka1 ka1Var522 = ka1Var3;
                ao3 ao3VarA32 = zn3.a(d02.f, uoVar22, e70Var2, 54);
                i5 = e70Var2.P;
                h43 h43VarN222 = e70Var2.n();
                xm2 xm2VarA222 = dk2.A(e70Var2, xm2VarN22);
                e70Var2.c0();
                if (e70Var2.O) {
                }
                rd2.L(e70Var2, vcVar5, ao3VarA32);
                rd2.L(e70Var2, vcVar22, h43VarN222);
                if (e70Var2.O) {
                }
            }
        }
        jg3VarV = e70Var2.v();
        if (jg3VarV == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserProfile SettingsScreen$lambda$433(k24 k24Var) {
        return (UserProfile) k24Var.getValue();
    }

    private static final String SettingsScreen$lambda$435(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String SettingsScreen$lambda$438(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String SettingsScreen$lambda$441(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String SettingsScreen$lambda$444(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String SettingsScreen$lambda$447(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final boolean SettingsScreen$lambda$450(tp2 tp2Var) {
        return ((Boolean) tp2Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$451(tp2 tp2Var, boolean z) {
        tp2Var.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$453(tp2 tp2Var) {
        return ((Boolean) tp2Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$454(tp2 tp2Var, boolean z) {
        tp2Var.setValue(Boolean.valueOf(z));
    }

    private static final String SettingsScreen$lambda$456(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String SettingsScreen$lambda$459(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String SettingsScreen$lambda$462(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final boolean SettingsScreen$lambda$465(tp2 tp2Var) {
        return ((Boolean) tp2Var.getValue()).booleanValue();
    }

    private static final void SettingsScreen$lambda$466(tp2 tp2Var, boolean z) {
        tp2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 SettingsScreen$lambda$497$lambda$481(tp2 tp2Var, tp2 tp2Var2, tp2 tp2Var3, tp2 tp2Var4, x30 x30Var, x60 x60Var, int i) {
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                SettingsPartsKt.SettingsFieldLabel("الاسم الكامل", null, x60Var, 6, 2);
                String strSettingsScreen$lambda$435 = SettingsScreen$lambda$435(tp2Var);
                m94 m94Var = SettingsPartsKt.settingsFieldColors(x60Var, 0);
                vn3 vn3VarB = wn3.b(20.0f);
                iu0 iu0Var = hb4.a;
                e70 e70Var2 = (e70) x60Var;
                ac4 ac4VarB = ac4.b((ac4) e70Var2.l(iu0Var), 0L, vk4.r(18), null, null, 0L, null, 0L, null, null, 16777213);
                um2 um2Var = um2.a;
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                Object objN = e70Var2.N();
                ah ahVar = v60.a;
                if (objN == ahVar) {
                    objN = new ek(14, tp2Var);
                    e70Var2.i0(objN);
                }
                ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt = ComposableSingletons$DrawerScreensKt.INSTANCE;
                az2.a(strSettingsScreen$lambda$435, (ma1) objN, xm2VarD, false, ac4VarB, null, null, composableSingletons$DrawerScreensKt.getLambda$1288672160$app(), null, null, null, null, null, true, 0, 0, vn3VarB, m94Var, e70Var2, 100663728, 12582912, 1965784);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                SettingsPartsKt.SettingsFieldLabel("البريد الإلكتروني", null, e70Var2, 6, 2);
                String strSettingsScreen$lambda$441 = SettingsScreen$lambda$441(tp2Var2);
                m94 m94Var2 = SettingsPartsKt.settingsFieldColors(e70Var2, 0);
                vn3 vn3VarB2 = wn3.b(20.0f);
                ac4 ac4VarB2 = ac4.b((ac4) e70Var2.l(iu0Var), 0L, vk4.r(18), null, null, 0L, null, 0L, null, null, 16777213);
                xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                Object objN2 = e70Var2.N();
                if (objN2 == ahVar) {
                    objN2 = new ek(15, tp2Var2);
                    e70Var2.i0(objN2);
                }
                az2.a(strSettingsScreen$lambda$441, (ma1) objN2, xm2VarD2, false, ac4VarB2, null, null, composableSingletons$DrawerScreensKt.m80getLambda$1734436649$app(), null, null, null, null, null, true, 0, 0, vn3VarB2, m94Var2, e70Var2, 100663728, 12582912, 1965784);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 4.0f));
                SettingsPartsKt.SettingsFieldLabel("كلمة المرور الجديدة", null, e70Var2, 6, 2);
                String strSettingsScreen$lambda$444 = SettingsScreen$lambda$444(tp2Var3);
                ap4 x23Var = SettingsScreen$lambda$465(tp2Var4) ? gd3.I : new x23();
                n02 n02Var = new n02(7, 0, 123);
                m94 m94Var3 = SettingsPartsKt.settingsFieldColors(e70Var2, 0);
                vn3 vn3VarB3 = wn3.b(20.0f);
                ac4 ac4VarB3 = ac4.b((ac4) e70Var2.l(iu0Var), 0L, vk4.r(18), null, null, 0L, null, 0L, null, null, 16777213);
                xm2 xm2VarD3 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                Object objN3 = e70Var2.N();
                if (objN3 == ahVar) {
                    objN3 = new ek(16, tp2Var3);
                    e70Var2.i0(objN3);
                }
                az2.a(strSettingsScreen$lambda$444, (ma1) objN3, xm2VarD3, false, ac4VarB3, null, null, composableSingletons$DrawerScreensKt.m83getLambda$2094896360$app(), rp1.P(542962679, new gk(8, tp2Var4), e70Var2), null, x23Var, n02Var, null, true, 0, 0, vn3VarB3, m94Var3, e70Var2, 905970096, 12779520, 1916120);
                hb4.b("اتركها فارغة للاحتفاظ بكلمة المرور الحالية", null, a9.c(4290360550L), vk4.r(13), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 3462, 0, 131058);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 SettingsScreen$lambda$497$lambda$481$lambda$472$lambda$471(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 SettingsScreen$lambda$497$lambda$481$lambda$474$lambda$473(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 SettingsScreen$lambda$497$lambda$481$lambda$476$lambda$475(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 SettingsScreen$lambda$497$lambda$481$lambda$480(tp2 tp2Var, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                e70 e70Var2 = (e70) x60Var;
                Object objN = e70Var2.N();
                if (objN == v60.a) {
                    objN = new ak(16, tp2Var);
                    e70Var2.i0(objN);
                }
                tg0.O((ka1) objN, null, false, null, rp1.P(-869636294, new gk(6, tp2Var), e70Var2), e70Var2, 196614, 30);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 SettingsScreen$lambda$497$lambda$481$lambda$480$lambda$478$lambda$477(tp2 tp2Var) {
        SettingsScreen$lambda$466(tp2Var, !SettingsScreen$lambda$465(tp2Var));
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 SettingsScreen$lambda$497$lambda$481$lambda$480$lambda$479(tp2 tp2Var, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                nj1.a(SettingsScreen$lambda$465(tp2Var) ? bd2.r() : rd2.v(), "عرض/إخفاء كلمة المرور", null, ColorKt.getTextGray(), x60Var, 3120, 4);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 SettingsScreen$lambda$497$lambda$488(tp2 tp2Var, x30 x30Var, x60 x60Var, int i) {
        int i2;
        e70 e70Var;
        vc vcVar;
        int i3;
        boolean z;
        um2 um2Var;
        float f;
        um2 um2Var2;
        vn3 vn3Var;
        xm2 xm2VarH;
        boolean z2;
        x60 x60Var2 = x60Var;
        vc vcVar2 = vc.r;
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var2 = (e70) x60Var2;
            if (e70Var2.E()) {
                e70Var2.S();
            } else {
                int i4 = 4;
                int size = (AppStateKt.getPRESET_AVATARS().size() + 3) / 4;
                float f2 = 12.0f;
                boolean z3 = true;
                int i5 = 6;
                w30 w30VarA = u30.a(new ch(12.0f, true, vcVar2), x74.w, x60Var2, 6);
                e70 e70Var3 = (e70) x60Var2;
                int i6 = e70Var3.P;
                h43 h43VarN = e70Var3.n();
                um2 um2Var3 = um2.a;
                xm2 xm2VarA = dk2.A(x60Var2, um2Var3);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var4 = (e70) x60Var2;
                e70Var4.c0();
                if (e70Var4.O) {
                    e70Var4.m(s70Var);
                } else {
                    e70Var4.l0();
                }
                rd2.L(x60Var2, r60.e, w30VarA);
                rd2.L(x60Var2, r60.d, h43VarN);
                vc vcVar3 = r60.f;
                if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i6))) {
                    be.p(i6, e70Var4, i6, vcVar3);
                }
                rd2.L(x60Var2, r60.c, xm2VarA);
                e70Var4.Y(498202758);
                int i7 = 0;
                while (i7 < size) {
                    ch chVar = new ch(f2, z3, vcVar2);
                    float f3 = 1.0f;
                    xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var3, 1.0f);
                    ao3 ao3VarA = zn3.a(chVar, x74.t, x60Var2, i5);
                    int i8 = e70Var4.P;
                    h43 h43VarN2 = e70Var4.n();
                    xm2 xm2VarA2 = dk2.A(x60Var2, xm2VarD);
                    s60.h.getClass();
                    s70 s70Var2 = r60.b;
                    e70Var4.c0();
                    if (e70Var4.O) {
                        e70Var4.m(s70Var2);
                    } else {
                        e70Var4.l0();
                    }
                    rd2.L(x60Var2, r60.e, ao3VarA);
                    rd2.L(x60Var2, r60.d, h43VarN2);
                    vc vcVar4 = r60.f;
                    if (e70Var4.O || !rp1.l(e70Var4.N(), Integer.valueOf(i8))) {
                        be.p(i8, e70Var4, i8, vcVar4);
                    }
                    rd2.L(x60Var2, r60.c, xm2VarA2);
                    e70Var4.Y(1228959033);
                    int i9 = 0;
                    while (i9 < i4) {
                        int i10 = (i7 * 4) + i9;
                        int size2 = AppStateKt.getPRESET_AVATARS().size();
                        co3 co3Var = co3.a;
                        if (i10 < size2) {
                            e70Var4.Y(-556831799);
                            String str = AppStateKt.getPRESET_AVATARS().get(i10);
                            boolean zL = rp1.l(SettingsScreen$lambda$447(tp2Var), str);
                            xm2 xm2VarC = androidx.compose.foundation.layout.a.c(co3Var.b(f3, z3), f3);
                            vn3 vn3Var2 = wn3.a;
                            xm2 xm2VarW = qp1.w(xm2VarC, vn3Var2);
                            if (zL) {
                                xm2 xm2VarK = cd2.K(um2Var3, 10.0f, vn3Var2, a9.c(4287323382L), a9.c(4287323382L), 4);
                                um2Var2 = um2Var3;
                                vn3Var = vn3Var2;
                                xm2VarH = iy.i(xm2VarK, 2.5f, new a92(x20.c0(new c30(a9.c(4289756415L)), new c30(a9.c(4285283327L))), null, 0L, 9187343241974906880L), vn3Var);
                            } else {
                                um2Var2 = um2Var3;
                                vn3Var = vn3Var2;
                                xm2VarH = iy.h(um2Var2, f3, a9.b(1438096639), vn3Var);
                            }
                            xm2 xm2VarJ = xm2VarW.j(xm2VarH);
                            boolean zG = e70Var4.g(str);
                            Object objN = e70Var4.N();
                            if (zG || objN == v60.a) {
                                objN = new fs0(str, tp2Var, 4);
                                e70Var4.i0(objN);
                            }
                            i2 = i7;
                            vcVar = vcVar2;
                            um2Var = um2Var2;
                            e70Var = e70Var4;
                            x60Var2 = x60Var;
                            xm2 xm2VarJ2 = androidx.compose.foundation.layout.a.j(GlassmorphismKt.m60bounceClickableT042LqI(xm2VarJ, 0.9f, 0L, false, (ka1) objN, x60Var, 48, 6), 4.0f);
                            vo voVar = x74.o;
                            hk2 hk2VarD = cq.d(voVar, false);
                            int i11 = e70Var.P;
                            h43 h43VarN3 = e70Var.n();
                            xm2 xm2VarA3 = dk2.A(x60Var2, xm2VarJ2);
                            s60.h.getClass();
                            s70 s70Var3 = r60.b;
                            e70Var.c0();
                            if (e70Var.O) {
                                e70Var.m(s70Var3);
                            } else {
                                e70Var.l0();
                            }
                            vc vcVar5 = r60.e;
                            rd2.L(x60Var2, vcVar5, hk2VarD);
                            vc vcVar6 = r60.d;
                            rd2.L(x60Var2, vcVar6, h43VarN3);
                            vc vcVar7 = r60.f;
                            if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i11))) {
                                be.p(i11, e70Var, i11, vcVar7);
                            }
                            vc vcVar8 = r60.c;
                            rd2.L(x60Var2, vcVar8, xm2VarA3);
                            i3 = size;
                            AestheticAvatarKt.AestheticAvatar(str, androidx.compose.foundation.layout.d.c, null, x60Var2, 48, 4);
                            if (zL) {
                                e70Var.Y(2140333976);
                                xm2 xm2VarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.b.a.a(androidx.compose.foundation.layout.d.k(um2Var, 24.0f), x74.s), a9.c(4286270975L), vn3Var);
                                long j = c30.d;
                                xm2 xm2VarH2 = iy.h(xm2VarB, 1.5f, j, vn3Var);
                                hk2 hk2VarD2 = cq.d(voVar, false);
                                int i12 = e70Var.P;
                                h43 h43VarN4 = e70Var.n();
                                xm2 xm2VarA4 = dk2.A(x60Var2, xm2VarH2);
                                e70Var.c0();
                                if (e70Var.O) {
                                    e70Var.m(s70Var3);
                                } else {
                                    e70Var.l0();
                                }
                                rd2.L(x60Var2, vcVar5, hk2VarD2);
                                rd2.L(x60Var2, vcVar6, h43VarN4);
                                if (e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i12))) {
                                    be.p(i12, e70Var, i12, vcVar7);
                                }
                                rd2.L(x60Var2, vcVar8, xm2VarA4);
                                nj1.a(qh4.y(), null, androidx.compose.foundation.layout.d.k(um2Var, 14.0f), j, x60Var, 3504, 0);
                                x60Var2 = x60Var;
                                z = true;
                                e70Var.r(true);
                                z2 = false;
                            } else {
                                z = true;
                                z2 = false;
                                e70Var.Y(1937025188);
                            }
                            e70Var.r(z2);
                            e70Var.r(z);
                            e70Var.r(z2);
                            f = 1.0f;
                        } else {
                            i2 = i7;
                            e70Var = e70Var4;
                            vcVar = vcVar2;
                            i3 = size;
                            z = z3;
                            um2Var = um2Var3;
                            e70Var.Y(-553349631);
                            f = 1.0f;
                            tb2.b(x60Var2, co3Var.b(1.0f, z));
                            e70Var.r(false);
                        }
                        i9++;
                        f3 = f;
                        um2Var3 = um2Var;
                        e70Var4 = e70Var;
                        i7 = i2;
                        size = i3;
                        vcVar2 = vcVar;
                        i4 = 4;
                        z3 = z;
                    }
                    e70 e70Var5 = e70Var4;
                    boolean z4 = z3;
                    e70Var5.r(false);
                    e70Var5.r(z4);
                    i7++;
                    i4 = 4;
                    f2 = 12.0f;
                    i5 = 6;
                    z3 = z4;
                }
                e70 e70Var6 = e70Var4;
                e70Var6.r(false);
                e70Var6.r(z3);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 SettingsScreen$lambda$497$lambda$488$lambda$487$lambda$486$lambda$483$lambda$482(String str, tp2 tp2Var) {
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [e70] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 SettingsScreen$lambda$497$lambda$494(tp2 tp2Var, x30 x30Var, x60 x60Var, int i) {
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (!e70Var.E()) {
                long textGray = ColorKt.getTextGray();
                long jR = vk4.r(12);
                um2 um2Var = um2.a;
                hb4.b("اختر عملة عرض المبالغ بالواجهة:", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 0.0f, 0.0f, 6.0f, 7), textGray, jR, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3510, 0, 131056);
                x60 x60Var2 = x60Var;
                ?? r9 = 1;
                ch chVar = new ch(8.0f, true, vc.r);
                float f = 1.0f;
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ao3 ao3VarA = zn3.a(chVar, x74.t, x60Var2, 6);
                e70 e70Var2 = (e70) x60Var2;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var2, xm2VarD);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var2;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var2, r60.e, ao3VarA);
                rd2.L(x60Var2, r60.d, h43VarN);
                vc vcVar = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar);
                }
                rd2.L(x60Var2, r60.c, xm2VarA);
                e70Var3.Y(476769744);
                Iterator it = x20.c0(new e13("USD", "دولار 🇺🇸"), new e13("SYP", "ليرة 🇸🇾"), new e13("EGP", "جنيه 🇪🇬")).iterator();
                while (true) {
                    int i3 = 0;
                    if (!it.hasNext()) {
                        ?? r1 = e70Var3;
                        r1.r(false);
                        r1.r(r9);
                        break;
                    }
                    e13 e13Var = (e13) it.next();
                    String str = (String) e13Var.a;
                    String str2 = (String) e13Var.b;
                    boolean zL = rp1.l(SettingsScreen$lambda$459(tp2Var), str);
                    if (f <= 0.0d) {
                        defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                        return null;
                    }
                    xm2 xm2VarH = iy.h(androidx.compose.foundation.a.b(new LayoutWeightElement(f <= Float.MAX_VALUE ? f : Float.MAX_VALUE, r9), a9.b(zL ? 867204351 : 268435455), wn3.b(12.0f)), zL ? 1.5f : f, zL ? a9.c(4289756415L) : a9.b(867671295), wn3.b(12.0f));
                    boolean zG = e70Var3.g(str);
                    Object objN = e70Var3.N();
                    if (zG || objN == v60.a) {
                        objN = new fs0(str, tp2Var, i3);
                        e70Var3.i0(objN);
                    }
                    xm2 xm2VarL = androidx.compose.foundation.layout.a.l(GlassmorphismKt.m60bounceClickableT042LqI(xm2VarH, 0.94f, 0L, false, (ka1) objN, x60Var2, 48, 6), 0.0f, 12.0f, r9);
                    hk2 hk2VarD = cq.d(x74.o, false);
                    int i4 = e70Var3.P;
                    h43 h43VarN2 = e70Var3.n();
                    xm2 xm2VarA2 = dk2.A(x60Var2, xm2VarL);
                    s60.h.getClass();
                    s70 s70Var2 = r60.b;
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var2);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(x60Var2, r60.e, hk2VarD);
                    rd2.L(x60Var2, r60.d, h43VarN2);
                    vc vcVar2 = r60.f;
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                        be.p(i4, e70Var3, i4, vcVar2);
                    }
                    rd2.L(x60Var2, r60.c, xm2VarA2);
                    e70 e70Var4 = e70Var3;
                    hb4.b(str2, null, zL ? c30.d : ColorKt.getTextGray(), vk4.r(11), zL ? j71.f : j71.d, null, 0L, null, new b94(3), 0L, 0, false, 1, 0, null, x60Var, 3072, 3072, 122322);
                    e70Var4.r(true);
                    x60Var2 = x60Var;
                    e70Var3 = e70Var4;
                    r9 = 1;
                    f = 1.0f;
                }
            } else {
                e70Var.S();
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 SettingsScreen$lambda$497$lambda$494$lambda$493$lambda$492$lambda$490$lambda$489(String str, tp2 tp2Var) {
        tp2Var.setValue(str);
        dd0.b(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 SettingsScreen$lambda$497$lambda$496$lambda$495(AppViewModel appViewModel, Context context, tp2 tp2Var, tp2 tp2Var2, tp2 tp2Var3, tp2 tp2Var4, tp2 tp2Var5, tp2 tp2Var6, tp2 tp2Var7, tp2 tp2Var8, tp2 tp2Var9, tp2 tp2Var10) {
        appViewModel.updateProfile(SettingsScreen$lambda$435(tp2Var), SettingsScreen$lambda$438(tp2Var2), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 4) != 0 ? "" : SettingsScreen$lambda$441(tp2Var3), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 8) != 0 ? "" : SettingsScreen$lambda$444(tp2Var4), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 16) != 0 ? "" : SettingsScreen$lambda$447(tp2Var5), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 32) != 0 ? true : SettingsScreen$lambda$450(tp2Var6), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 64) != 0 ? true : SettingsScreen$lambda$453(tp2Var7), (UserVerificationMethods.USER_VERIFY_HANDPRINT & 128) != 0 ? "العربية" : SettingsScreen$lambda$456(tp2Var8), (UserVerificationMethods.USER_VERIFY_HANDPRINT & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? "USD" : SettingsScreen$lambda$459(tp2Var9), (UserVerificationMethods.USER_VERIFY_HANDPRINT & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? "" : SettingsScreen$lambda$462(tp2Var10), (UserVerificationMethods.USER_VERIFY_HANDPRINT & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? "gemini" : null, (UserVerificationMethods.USER_VERIFY_HANDPRINT & 2048) != 0 ? "https://api.agentrouter.org/v1/" : null, (UserVerificationMethods.USER_VERIFY_HANDPRINT & 4096) != 0 ? "" : null);
        Toast.makeText(context, "تم حفظ وتحديث البيانات بنجاح! ✅", 0).show();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 SettingsScreen$lambda$498(AppViewModel appViewModel, ka1 ka1Var, int i, int i2, x60 x60Var, int i3) {
        SettingsScreen(appViewModel, ka1Var, x60Var, ka2.T(i | 1), i2);
        return ti4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x05f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ShamCashPaymentScreen(AppViewModel appViewModel, ka1 ka1Var, x60 x60Var, int i) {
        tp2 tp2Var;
        int i2;
        AppViewModel appViewModel2;
        boolean z;
        boolean zH;
        Object objN;
        ka1 ka1Var2;
        boolean z2;
        boolean zI;
        Object objN2;
        ka1 ka1Var3;
        e70 e70Var;
        double d;
        tp2 tp2Var2;
        boolean z3;
        char c;
        boolean z4;
        boolean z5;
        boolean zH2;
        Object objN3;
        boolean z6;
        tp2 tp2Var3;
        AppViewModel appViewModel3;
        tp2 tp2Var4;
        gd3 gd3Var = gd3.x;
        appViewModel.getClass();
        ka1Var.getClass();
        e70 e70Var2 = (e70) x60Var;
        e70Var2.a0(-1100074133);
        int i3 = (i & 6) == 0 ? i | (e70Var2.i(appViewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i3 |= e70Var2.i(ka1Var) ? 32 : 16;
        }
        int i4 = i3;
        if ((i4 & 19) == 18 && e70Var2.E()) {
            e70Var2.S();
            appViewModel2 = appViewModel;
            ka1Var3 = ka1Var;
            e70Var = e70Var2;
        } else {
            tp2 tp2VarF = vk4.f(appViewModel.getShamCashInvoice(), e70Var2);
            tp2 tp2VarF2 = vk4.f(appViewModel.getShamCashBusy(), e70Var2);
            Object objN4 = e70Var2.N();
            ah ahVar = v60.a;
            if (objN4 == ahVar) {
                objN4 = q92.u("USD", gd3Var);
                e70Var2.i0(objN4);
            }
            tp2 tp2Var5 = (tp2) objN4;
            Object objN5 = e70Var2.N();
            if (objN5 == ahVar) {
                objN5 = q92.u("", gd3Var);
                e70Var2.i0(objN5);
            }
            tp2 tp2Var6 = (tp2) objN5;
            Object objN6 = e70Var2.N();
            if (objN6 == ahVar) {
                objN6 = q92.u("", gd3Var);
                e70Var2.i0(objN6);
            }
            tp2 tp2Var7 = (tp2) objN6;
            v10 v10Var = (v10) e70Var2.l(t70.d);
            boolean zI2 = e70Var2.i(appViewModel);
            Object objN7 = e70Var2.N();
            if (zI2 || objN7 == ahVar) {
                objN7 = new DrawerScreensKt$ShamCashPaymentScreen$1$1(appViewModel, null);
                e70Var2.i0(objN7);
            }
            qh4.g(e70Var2, (ab1) objN7, ti4.a);
            xm2 xm2VarM = androidx.compose.foundation.layout.a.m(ka2.V(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.c, ColorKt.getDeepNavyPurple(), fg4.g), ka2.G(e70Var2)), 16.0f, 16.0f, 16.0f, 100.0f);
            w30 w30VarA = u30.a(d02.c, x74.w, e70Var2, 0);
            int i5 = e70Var2.P;
            h43 h43VarN = e70Var2.n();
            xm2 xm2VarA = dk2.A(e70Var2, xm2VarM);
            s60.h.getClass();
            s70 s70Var = r60.b;
            e70Var2.c0();
            if (e70Var2.O) {
                e70Var2.m(s70Var);
            } else {
                e70Var2.l0();
            }
            vc vcVar = r60.e;
            rd2.L(e70Var2, vcVar, w30VarA);
            vc vcVar2 = r60.d;
            rd2.L(e70Var2, vcVar2, h43VarN);
            vc vcVar3 = r60.f;
            if (e70Var2.O) {
                tp2Var = tp2Var5;
            } else {
                tp2Var = tp2Var5;
                if (!rp1.l(e70Var2.N(), Integer.valueOf(i5))) {
                }
                vc vcVar4 = r60.c;
                rd2.L(e70Var2, vcVar4, xm2VarA);
                uo uoVar = x74.u;
                um2 um2Var = um2.a;
                xm2 xm2VarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                ao3 ao3VarA = zn3.a(d02.a, uoVar, e70Var2, 48);
                i2 = e70Var2.P;
                h43 h43VarN2 = e70Var2.n();
                xm2 xm2VarA2 = dk2.A(e70Var2, xm2VarN);
                e70Var2.c0();
                if (e70Var2.O) {
                    e70Var2.l0();
                } else {
                    e70Var2.m(s70Var);
                }
                rd2.L(e70Var2, vcVar, ao3VarA);
                rd2.L(e70Var2, vcVar2, h43VarN2);
                if (!e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var2, i2, vcVar3);
                }
                rd2.L(e70Var2, vcVar4, xm2VarA2);
                long jB = a9.b(520093695);
                vn3 vn3Var = wn3.a;
                xm2 xm2VarH = iy.h(androidx.compose.foundation.a.b(um2Var, jB, vn3Var), 1.0f, ColorKt.getGlassBorderAccent(), vn3Var);
                ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt = ComposableSingletons$DrawerScreensKt.INSTANCE;
                tp2 tp2Var8 = tp2Var;
                tg0.O(ka1Var, xm2VarH, false, null, composableSingletons$DrawerScreensKt.getLambda$856730324$app(), e70Var2, ((i4 >> 3) & 14) | 196608, 28);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var, 16.0f));
                long j = c30.d;
                long jR = vk4.r(20);
                j71 j71Var = j71.f;
                hb4.b("دفع شام كاش التلقائي 📱", null, j, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                e70Var2.r(true);
                int i6 = 13;
                if (ShamCashPaymentScreen$lambda$234(tp2VarF) != null) {
                    e70Var2.Y(2102062230);
                    hb4.b("اختر عملة التحويل التي تود الدفع بها:", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 0.0f, 0.0f, 10.0f, 7), j, vk4.r(14), j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200118, 0, 131024);
                    e70 e70Var3 = e70Var2;
                    ch chVar = new ch(10.0f, true, vc.r);
                    float f = 1.0f;
                    xm2 xm2VarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                    float f2 = 12.0f;
                    ao3 ao3VarA2 = zn3.a(chVar, x74.t, e70Var3, 6);
                    int i7 = e70Var3.P;
                    h43 h43VarN3 = e70Var3.n();
                    xm2 xm2VarA3 = dk2.A(e70Var3, xm2VarN2);
                    e70Var3.c0();
                    if (e70Var3.O) {
                        e70Var3.m(s70Var);
                    } else {
                        e70Var3.l0();
                    }
                    rd2.L(e70Var3, vcVar, ao3VarA2);
                    rd2.L(e70Var3, vcVar2, h43VarN3);
                    if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i7))) {
                        be.p(i7, e70Var3, i7, vcVar3);
                    }
                    rd2.L(e70Var3, vcVar4, xm2VarA3);
                    e70Var3.Y(-1748662023);
                    for (e13 e13Var : x20.c0(new e13("USD", "دولار أمريكي 🇺🇸"), new e13("SYP", "ليرة سورية 🇸🇾"))) {
                        String str = (String) e13Var.a;
                        String str2 = (String) e13Var.b;
                        boolean zL = rp1.l(ShamCashPaymentScreen$lambda$237(tp2Var8), str);
                        if (f <= 0.0d) {
                            defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                            return;
                        }
                        xm2 xm2VarH2 = iy.h(androidx.compose.foundation.a.b(new LayoutWeightElement(f <= Float.MAX_VALUE ? f : Float.MAX_VALUE, true), a9.b(zL ? 855692031 : 318767103), wn3.b(f2)), f, zL ? ColorKt.getElectricBlue() : ColorKt.getGlassBorder(), wn3.b(f2));
                        boolean z7 = !ShamCashPaymentScreen$lambda$235(tp2VarF2);
                        boolean zG = e70Var3.g(str);
                        Object objN8 = e70Var3.N();
                        if (zG || objN8 == ahVar) {
                            tp2Var4 = tp2Var8;
                            objN8 = new fs0(str, tp2Var4, 3);
                            e70Var3.i0(objN8);
                        } else {
                            tp2Var4 = tp2Var8;
                        }
                        xm2 xm2VarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.a.f(xm2VarH2, z7, null, (ka1) objN8, 6), 0.0f, f2, 1);
                        hk2 hk2VarD = cq.d(x74.o, false);
                        int i8 = e70Var3.P;
                        h43 h43VarN4 = e70Var3.n();
                        xm2 xm2VarA4 = dk2.A(e70Var3, xm2VarL);
                        s60.h.getClass();
                        s70 s70Var2 = r60.b;
                        e70Var3.c0();
                        if (e70Var3.O) {
                            e70Var3.m(s70Var2);
                        } else {
                            e70Var3.l0();
                        }
                        rd2.L(e70Var3, r60.e, hk2VarD);
                        rd2.L(e70Var3, r60.d, h43VarN4);
                        vc vcVar5 = r60.f;
                        if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i8))) {
                            be.p(i8, e70Var3, i8, vcVar5);
                        }
                        rd2.L(e70Var3, r60.c, xm2VarA4);
                        e70 e70Var4 = e70Var3;
                        hb4.b(str2, null, c30.d, vk4.r(13), zL ? j71.f : j71.c, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var4, 3456, 0, 131026);
                        e70Var4.r(true);
                        e70Var3 = e70Var4;
                        tp2Var8 = tp2Var4;
                        f = 1.0f;
                        f2 = 12.0f;
                    }
                    e70 e70Var5 = e70Var3;
                    tp2 tp2Var9 = tp2Var8;
                    e70Var5.r(false);
                    e70Var5.r(true);
                    String strShamCashPaymentScreen$lambda$240 = ShamCashPaymentScreen$lambda$240(tp2Var6);
                    boolean z8 = !ShamCashPaymentScreen$lambda$235(tp2VarF2);
                    n02 n02Var = new n02(rp1.l(ShamCashPaymentScreen$lambda$237(tp2Var9), "SYP") ? 3 : 9, 0, 123);
                    long j2 = c30.d;
                    m94 m94VarP = qq1.p(j2, j2, a9.b(354294332), 0L, 0L, ColorKt.getElectricBlue(), ColorKt.getGlassBorder(), e70Var5, 2147477484);
                    vn3 vn3VarB = wn3.b(14.0f);
                    xm2 xm2VarN3 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 8.0f, 7);
                    Object objN9 = e70Var5.N();
                    if (objN9 == ahVar) {
                        d = 0.0d;
                        tp2Var2 = tp2Var6;
                        objN9 = new ek(12, tp2Var2);
                        e70Var5.i0(objN9);
                    } else {
                        d = 0.0d;
                        tp2Var2 = tp2Var6;
                    }
                    az2.a(strShamCashPaymentScreen$lambda$240, (ma1) objN9, xm2VarN3, z8, null, ComposableSingletons$DrawerScreensKt.INSTANCE.getLambda$2015193056$app(), rp1.P(-70649759, new gk(7, tp2Var9), e70Var5), null, null, null, null, n02Var, null, true, 0, 0, vn3VarB, m94VarP, e70Var5, 14156208, 12582912, 1933104);
                    hb4.b("💡 الحد الأدنى 0.5 دولار والأقصى 50 دولار. بعد إنشاء الفاتورة حوّل المبلغ المحدد بالضبط خلال 15 دقيقة.", androidx.compose.foundation.layout.a.n(um2Var, 0.0f, 0.0f, 0.0f, 20.0f, 7), a9.c(4294947584L), vk4.r(11), j71.d, null, 0L, null, null, vk4.r(16), 0, false, 0, 0, null, e70Var5, 200118, 6, 130000);
                    Double D = f44.D(z34.I0(ShamCashPaymentScreen$lambda$240(tp2Var2)).toString());
                    if (D == null || D.doubleValue() <= d) {
                        z3 = true;
                        c = 2;
                        z4 = false;
                        c03 c03Var = rs.a;
                        qs qsVarA = rs.a(ColorKt.getBrightViolet(), 0L, a9.b(865947357), e70Var5, 10);
                        vn3 vn3VarB2 = wn3.b(14.0f);
                        xm2 xm2VarF = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 48.0f);
                        zH2 = e70Var5.h(z5) | e70Var5.g(D) | e70Var5.i(appViewModel);
                        objN3 = e70Var5.N();
                        if (zH2 || objN3 == ahVar) {
                            z6 = z4;
                            tp2Var3 = tp2VarF2;
                            ys0 ys0Var = new ys0(z5, D, appViewModel, tp2Var9, 0);
                            appViewModel3 = appViewModel;
                            e70Var5.i0(ys0Var);
                            objN3 = ys0Var;
                        } else {
                            appViewModel3 = appViewModel;
                            z6 = z4;
                            tp2Var3 = tp2VarF2;
                        }
                        x20.a((ka1) objN3, xm2VarF, z5, vn3VarB2, qsVarA, null, null, null, rp1.P(-1335695286, new xs0(tp2Var3, 1), e70Var5), e70Var5, 805306416, 480);
                        e70Var5.r(z6);
                        ka1Var3 = ka1Var;
                        appViewModel2 = appViewModel3;
                        z2 = true;
                        e70Var = e70Var5;
                    } else {
                        if (rp1.l(ShamCashPaymentScreen$lambda$237(tp2Var9), "SYP")) {
                            String string = z34.I0(ShamCashPaymentScreen$lambda$240(tp2Var2)).toString();
                            for (int i9 = 0; i9 < string.length(); i9++) {
                                if (!Character.isDigit(string.charAt(i9))) {
                                    z3 = true;
                                    c = 2;
                                    z4 = false;
                                    break;
                                }
                            }
                            z3 = true;
                            c = 2;
                            z4 = false;
                        } else {
                            z4 = false;
                            List listU0 = z34.u0(z34.I0(ShamCashPaymentScreen$lambda$240(tp2Var2)).toString(), new String[]{"."}, 0, 6);
                            c = 2;
                            z3 = true;
                            if (listU0.size() <= 2) {
                                String str3 = (String) w20.Y0(1, listU0);
                                if ((str3 != null ? str3.length() : 0) <= 2) {
                                }
                            }
                            c03 c03Var2 = rs.a;
                            qs qsVarA2 = rs.a(ColorKt.getBrightViolet(), 0L, a9.b(865947357), e70Var5, 10);
                            vn3 vn3VarB22 = wn3.b(14.0f);
                            xm2 xm2VarF2 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 48.0f);
                            zH2 = e70Var5.h(z5) | e70Var5.g(D) | e70Var5.i(appViewModel);
                            objN3 = e70Var5.N();
                            if (zH2) {
                                z6 = z4;
                                tp2Var3 = tp2VarF2;
                                ys0 ys0Var2 = new ys0(z5, D, appViewModel, tp2Var9, 0);
                                appViewModel3 = appViewModel;
                                e70Var5.i0(ys0Var2);
                                objN3 = ys0Var2;
                                x20.a((ka1) objN3, xm2VarF2, z5, vn3VarB22, qsVarA2, null, null, null, rp1.P(-1335695286, new xs0(tp2Var3, 1), e70Var5), e70Var5, 805306416, 480);
                                e70Var5.r(z6);
                                ka1Var3 = ka1Var;
                                appViewModel2 = appViewModel3;
                                z2 = true;
                                e70Var = e70Var5;
                            }
                        }
                        z5 = !ShamCashPaymentScreen$lambda$235(tp2VarF2) ? z3 : z4;
                        c03 c03Var22 = rs.a;
                        qs qsVarA22 = rs.a(ColorKt.getBrightViolet(), 0L, a9.b(865947357), e70Var5, 10);
                        vn3 vn3VarB222 = wn3.b(14.0f);
                        xm2 xm2VarF22 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 48.0f);
                        zH2 = e70Var5.h(z5) | e70Var5.g(D) | e70Var5.i(appViewModel);
                        objN3 = e70Var5.N();
                        if (zH2) {
                        }
                    }
                } else {
                    int i10 = 3;
                    e70Var2.Y(2107356534);
                    ShamCashInvoice shamCashInvoiceShamCashPaymentScreen$lambda$234 = ShamCashPaymentScreen$lambda$234(tp2VarF);
                    shamCashInvoiceShamCashPaymentScreen$lambda$234.getClass();
                    String walletAddress = shamCashInvoiceShamCashPaymentScreen$lambda$234.getWalletAddress();
                    if (z34.d0(walletAddress)) {
                        walletAddress = "9685a0de3bba93e04c63396255d86de0";
                    }
                    boolean zG2 = e70Var2.g(shamCashInvoiceShamCashPaymentScreen$lambda$234);
                    Object objN10 = e70Var2.N();
                    if (zG2 || objN10 == ahVar) {
                        long expiresAtMillis = shamCashInvoiceShamCashPaymentScreen$lambda$234.getExpiresAtMillis() - System.currentTimeMillis();
                        long j3 = expiresAtMillis < 0 ? 0L : expiresAtMillis;
                        int i11 = s4.b;
                        objN10 = new g23(j3);
                        e70Var2.i0(objN10);
                    }
                    ap2 ap2Var = (ap2) objN10;
                    boolean zG3 = e70Var2.g(ap2Var) | e70Var2.g(shamCashInvoiceShamCashPaymentScreen$lambda$234);
                    Object objN11 = e70Var2.N();
                    if (zG3 || objN11 == ahVar) {
                        objN11 = new DrawerScreensKt$ShamCashPaymentScreen$2$7$1(shamCashInvoiceShamCashPaymentScreen$lambda$234, ap2Var, null);
                        e70Var2.i0(objN11);
                    }
                    qh4.g(e70Var2, (ab1) objN11, shamCashInvoiceShamCashPaymentScreen$lambda$234);
                    boolean z9 = ShamCashPaymentScreen$lambda$285$lambda$261(ap2Var) <= 0;
                    int iShamCashPaymentScreen$lambda$285$lambda$261 = (int) (ShamCashPaymentScreen$lambda$285$lambda$261(ap2Var) / 1000);
                    String str4 = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iShamCashPaymentScreen$lambda$285$lambda$261 / 60), Integer.valueOf(iShamCashPaymentScreen$lambda$285$lambda$261 % 60)}, 2));
                    appViewModel2 = appViewModel;
                    GlassmorphismKt.GlassPanel(androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7), null, rp1.P(-1232423382, new zs0(v10Var, walletAddress, appViewModel), e70Var2), e70Var2, 390, 2);
                    GlassmorphismKt.GlassPanel(androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7), null, rp1.P(-1636959981, new gw(shamCashInvoiceShamCashPaymentScreen$lambda$234, 2), e70Var2), e70Var2, 390, 2);
                    GlassmorphismKt.GlassPanel(androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7), null, rp1.P(1795703154, new at0(0, str4, z9), e70Var2), e70Var2, 390, 2);
                    String strShamCashPaymentScreen$lambda$243 = ShamCashPaymentScreen$lambda$243(tp2Var7);
                    boolean z10 = (ShamCashPaymentScreen$lambda$235(tp2VarF2) || z9) ? false : true;
                    n02 n02Var2 = new n02(3, 0, 123);
                    m94 m94VarP2 = qq1.p(j, j, a9.b(354294332), 0L, 0L, ColorKt.getElectricBlue(), ColorKt.getGlassBorder(), e70Var2, 2147477484);
                    vn3 vn3VarB3 = wn3.b(14.0f);
                    xm2 xm2VarN4 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 0.0f, 0.0f, 20.0f, 7);
                    Object objN12 = e70Var2.N();
                    if (objN12 == ahVar) {
                        objN12 = new ek(i6, tp2Var7);
                        e70Var2.i0(objN12);
                    }
                    az2.a(strShamCashPaymentScreen$lambda$243, (ma1) objN12, xm2VarN4, z10, null, composableSingletons$DrawerScreensKt.m71getLambda$1017549129$app(), composableSingletons$DrawerScreensKt.getLambda$1581394808$app(), null, null, null, null, n02Var2, null, true, 0, 0, vn3VarB3, m94VarP2, e70Var2, 14156208, 12779520, 1933104);
                    if (z34.I0(ShamCashPaymentScreen$lambda$243(tp2Var7)).toString().length() > 0) {
                        String string2 = z34.I0(ShamCashPaymentScreen$lambda$243(tp2Var7)).toString();
                        int i12 = 0;
                        while (true) {
                            if (i12 < string2.length()) {
                                if (!Character.isDigit(string2.charAt(i12))) {
                                    break;
                                } else {
                                    i12++;
                                }
                            } else if (ShamCashPaymentScreen$lambda$235(tp2VarF2) || z9) {
                                break;
                            } else {
                                z = true;
                            }
                        }
                        z = false;
                        c03 c03Var3 = rs.a;
                        qs qsVarA3 = rs.a(ColorKt.getBrightViolet(), 0L, a9.b(865947357), e70Var2, 10);
                        vn3 vn3VarB4 = wn3.b(14.0f);
                        xm2 xm2VarF3 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 48.0f);
                        zH = e70Var2.h(z) | e70Var2.i(appViewModel2) | ((i4 & 112) != 32);
                        objN = e70Var2.N();
                        if (!zH || objN == ahVar) {
                            ka1Var2 = ka1Var;
                            objN = new ys0(z, appViewModel2, ka1Var2, tp2Var7);
                            e70Var2.i0(objN);
                        } else {
                            ka1Var2 = ka1Var;
                        }
                        x20.a((ka1) objN, xm2VarF3, z, vn3VarB4, qsVarA3, null, null, null, rp1.P(-386399839, new xs0(tp2VarF2, 0), e70Var2), e70Var2, 805306416, 480);
                        tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                        boolean zShamCashPaymentScreen$lambda$235 = ShamCashPaymentScreen$lambda$235(tp2VarF2);
                        z2 = true;
                        boolean z11 = !zShamCashPaymentScreen$lambda$235;
                        xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                        zI = e70Var2.i(appViewModel2);
                        objN2 = e70Var2.N();
                        if (!zI || objN2 == ahVar) {
                            objN2 = new yk(appViewModel2, i10);
                            e70Var2.i0(objN2);
                        }
                        ka1Var3 = ka1Var2;
                        x20.g((ka1) objN2, xm2VarD, z11, null, null, null, ComposableSingletons$DrawerScreensKt.INSTANCE.getLambda$998826356$app(), e70Var2, 805306416, 504);
                        e70Var = e70Var2;
                        e70Var.r(false);
                    } else {
                        z = false;
                        c03 c03Var32 = rs.a;
                        qs qsVarA32 = rs.a(ColorKt.getBrightViolet(), 0L, a9.b(865947357), e70Var2, 10);
                        vn3 vn3VarB42 = wn3.b(14.0f);
                        xm2 xm2VarF32 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 48.0f);
                        zH = e70Var2.h(z) | e70Var2.i(appViewModel2) | ((i4 & 112) != 32);
                        objN = e70Var2.N();
                        if (zH) {
                            ka1Var2 = ka1Var;
                            objN = new ys0(z, appViewModel2, ka1Var2, tp2Var7);
                            e70Var2.i0(objN);
                            x20.a((ka1) objN, xm2VarF32, z, vn3VarB42, qsVarA32, null, null, null, rp1.P(-386399839, new xs0(tp2VarF2, 0), e70Var2), e70Var2, 805306416, 480);
                            tb2.b(e70Var2, androidx.compose.foundation.layout.d.f(um2Var, 12.0f));
                            boolean zShamCashPaymentScreen$lambda$2352 = ShamCashPaymentScreen$lambda$235(tp2VarF2);
                            z2 = true;
                            boolean z112 = !zShamCashPaymentScreen$lambda$2352;
                            xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                            zI = e70Var2.i(appViewModel2);
                            objN2 = e70Var2.N();
                            if (!zI) {
                                objN2 = new yk(appViewModel2, i10);
                                e70Var2.i0(objN2);
                                ka1Var3 = ka1Var2;
                                x20.g((ka1) objN2, xm2VarD2, z112, null, null, null, ComposableSingletons$DrawerScreensKt.INSTANCE.getLambda$998826356$app(), e70Var2, 805306416, 504);
                                e70Var = e70Var2;
                                e70Var.r(false);
                            }
                        }
                    }
                }
                e70Var.r(z2);
            }
            be.p(i5, e70Var2, i5, vcVar3);
            vc vcVar42 = r60.c;
            rd2.L(e70Var2, vcVar42, xm2VarA);
            uo uoVar2 = x74.u;
            um2 um2Var2 = um2.a;
            xm2 xm2VarN5 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.d.d(um2Var2, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
            ao3 ao3VarA3 = zn3.a(d02.a, uoVar2, e70Var2, 48);
            i2 = e70Var2.P;
            h43 h43VarN22 = e70Var2.n();
            xm2 xm2VarA22 = dk2.A(e70Var2, xm2VarN5);
            e70Var2.c0();
            if (e70Var2.O) {
            }
            rd2.L(e70Var2, vcVar, ao3VarA3);
            rd2.L(e70Var2, vcVar2, h43VarN22);
            if (!e70Var2.O) {
                be.p(i2, e70Var2, i2, vcVar3);
                rd2.L(e70Var2, vcVar42, xm2VarA22);
                long jB2 = a9.b(520093695);
                vn3 vn3Var2 = wn3.a;
                xm2 xm2VarH3 = iy.h(androidx.compose.foundation.a.b(um2Var2, jB2, vn3Var2), 1.0f, ColorKt.getGlassBorderAccent(), vn3Var2);
                ComposableSingletons$DrawerScreensKt composableSingletons$DrawerScreensKt2 = ComposableSingletons$DrawerScreensKt.INSTANCE;
                tp2 tp2Var82 = tp2Var;
                tg0.O(ka1Var, xm2VarH3, false, null, composableSingletons$DrawerScreensKt2.getLambda$856730324$app(), e70Var2, ((i4 >> 3) & 14) | 196608, 28);
                tb2.b(e70Var2, androidx.compose.foundation.layout.d.n(um2Var2, 16.0f));
                long j4 = c30.d;
                long jR2 = vk4.r(20);
                j71 j71Var2 = j71.f;
                hb4.b("دفع شام كاش التلقائي 📱", null, j4, jR2, j71Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 200070, 0, 131026);
                e70Var2.r(true);
                int i62 = 13;
                if (ShamCashPaymentScreen$lambda$234(tp2VarF) != null) {
                }
                e70Var.r(z2);
            }
        }
        jg3 jg3VarV = e70Var.v();
        if (jg3VarV != null) {
            jg3VarV.d = new qx(appViewModel2, ka1Var3, i, 2);
        }
    }

    private static final ShamCashInvoice ShamCashPaymentScreen$lambda$234(k24 k24Var) {
        return (ShamCashInvoice) k24Var.getValue();
    }

    private static final boolean ShamCashPaymentScreen$lambda$235(k24 k24Var) {
        return ((Boolean) k24Var.getValue()).booleanValue();
    }

    private static final String ShamCashPaymentScreen$lambda$237(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String ShamCashPaymentScreen$lambda$240(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    private static final String ShamCashPaymentScreen$lambda$243(tp2 tp2Var) {
        return (String) tp2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$251$lambda$250$lambda$248$lambda$247(String str, tp2 tp2Var) {
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$253$lambda$252(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$254(tp2 tp2Var, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                hb4.b(rp1.l(ShamCashPaymentScreen$lambda$237(tp2Var), "SYP") ? "أدخل المبلغ بالليرة (مثال: 70000)" : "أدخل المبلغ بالدولار (مثال: 5.0)", null, c30.c(0.5f, ColorKt.getTextGray()), 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 384, 0, 131066);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$257$lambda$256(boolean z, Double d, AppViewModel appViewModel, tp2 tp2Var) {
        if (z && d != null) {
            appViewModel.createShamCashInvoice(d.doubleValue(), ShamCashPaymentScreen$lambda$237(tp2Var));
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$258(k24 k24Var, bo3 bo3Var, x60 x60Var, int i) {
        bo3Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else if (ShamCashPaymentScreen$lambda$235(k24Var)) {
                e70 e70Var2 = (e70) x60Var;
                e70Var2.Y(1173772237);
                ja3.a(androidx.compose.foundation.layout.d.k(um2.a, 22.0f), c30.d, 2.0f, 0L, 0, e70Var2, 438, 24);
                e70Var2.r(false);
            } else {
                e70 e70Var3 = (e70) x60Var;
                e70Var3.Y(1173916046);
                hb4.b("إنشاء فاتورة الدفع 📄", null, c30.d, vk4.r(15), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var3, 200070, 0, 131026);
                e70Var3.r(false);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ShamCashPaymentScreen$lambda$285$lambda$261(ap2 ap2Var) {
        return ((g23) ap2Var).g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShamCashPaymentScreen$lambda$285$lambda$262(ap2 ap2Var, long j) {
        ((g23) ap2Var).h(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$269(v10 v10Var, String str, AppViewModel appViewModel, x30 x30Var, x60 x60Var, int i) {
        s70 s70Var;
        vc vcVar;
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(um2Var, 12.0f);
                zg zgVar = d02.c;
                to toVar = x74.w;
                w30 w30VarA = u30.a(zgVar, toVar, x60Var, 0);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarJ);
                s60.h.getClass();
                s70 s70Var2 = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var2);
                } else {
                    e70Var3.l0();
                }
                vc vcVar2 = r60.e;
                rd2.L(x60Var, vcVar2, w30VarA);
                vc vcVar3 = r60.d;
                rd2.L(x60Var, vcVar3, h43VarN);
                vc vcVar4 = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar4);
                }
                vc vcVar5 = r60.c;
                rd2.L(x60Var, vcVar5, xm2VarA);
                hb4.b("الرجاء تحويل المبلغ المطلوب إلى المعرّف أدناه لتسهيل التحويل المالي سريعاً:", null, ColorKt.getTextGray(), vk4.r(11), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131058);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 10.0f));
                xm2 xm2VarK = androidx.compose.foundation.layout.a.k(iy.h(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(um2Var, 1.0f), 0.0f, 4.0f, 1), a9.b(285212671), wn3.b(10.0f)), 1.0f, ColorKt.getGlassBorder(), wn3.b(10.0f)), 12.0f, 10.0f);
                ao3 ao3VarA = zn3.a(d02.f, x74.u, x60Var, 54);
                int i3 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(x60Var, xm2VarK);
                e70Var3.c0();
                if (e70Var3.O) {
                    s70Var = s70Var2;
                    e70Var3.m(s70Var);
                } else {
                    s70Var = s70Var2;
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar2, ao3VarA);
                rd2.L(x60Var, vcVar3, h43VarN2);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    vcVar = vcVar4;
                    be.p(i3, e70Var3, i3, vcVar);
                } else {
                    vcVar = vcVar4;
                }
                rd2.L(x60Var, vcVar5, xm2VarA2);
                if (1.0f <= 0.0d) {
                    defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                    return null;
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                w30 w30VarA2 = u30.a(zgVar, toVar, x60Var, 0);
                int i4 = e70Var3.P;
                h43 h43VarN3 = e70Var3.n();
                xm2 xm2VarA3 = dk2.A(x60Var, layoutWeightElement);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar2, w30VarA2);
                rd2.L(x60Var, vcVar3, h43VarN3);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var3, i4, vcVar);
                }
                rd2.L(x60Var, vcVar5, xm2VarA3);
                long electricBlue = ColorKt.getElectricBlue();
                long jR = vk4.r(10);
                j71 j71Var = j71.f;
                hb4.b("معرّف محفظتي شام كاش (safi khaleed) 📱", null, electricBlue, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200070, 0, 131026);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.f(um2Var, 2.0f));
                hb4.b(str, null, c30.d, vk4.r(13), j71Var, u74.c, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 130962);
                int i5 = 1;
                e70Var3.r(true);
                tb2.b(x60Var, androidx.compose.foundation.layout.d.n(um2Var, 8.0f));
                c03 c03Var = rs.a;
                qs qsVarA = rs.a(ColorKt.getBrightViolet(), 0L, 0L, x60Var, 14);
                vn3 vn3VarB = wn3.b(8.0f);
                c03 c03Var2 = new c03(12.0f, 6.0f, 12.0f, 6.0f);
                xm2 xm2VarF = androidx.compose.foundation.layout.d.f(um2Var, 32.0f);
                boolean zI = e70Var3.i(v10Var) | e70Var3.g(str) | e70Var3.i(appViewModel);
                Object objN = e70Var3.N();
                if (zI || objN == v60.a) {
                    objN = new ok(v10Var, str, appViewModel, i5);
                    e70Var3.i0(objN);
                }
                x20.a((ka1) objN, xm2VarF, false, vn3VarB, qsVarA, null, null, c03Var2, ComposableSingletons$DrawerScreensKt.INSTANCE.getLambda$909368224$app(), x60Var, 817889328, 356);
                e70Var3.r(true);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$269$lambda$268$lambda$267$lambda$266$lambda$265(v10 v10Var, String str, AppViewModel appViewModel) {
        ((l7) v10Var).a(new se(6, str, null));
        appViewModel.showNotification("تم نسخ المعرف بنجاح! 📋");
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$273(ShamCashInvoice shamCashInvoice, x30 x30Var, x60 x60Var, int i) {
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                um2 um2Var = um2.a;
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(um2Var, 12.0f);
                w30 w30VarA = u30.a(new ch(6.0f, true, vc.r), x74.w, x60Var, 6);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarJ);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                vc vcVar = r60.e;
                rd2.L(x60Var, vcVar, w30VarA);
                vc vcVar2 = r60.d;
                rd2.L(x60Var, vcVar2, h43VarN);
                vc vcVar3 = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar3);
                }
                vc vcVar4 = r60.c;
                rd2.L(x60Var, vcVar4, xm2VarA);
                xm2 xm2VarD = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ah ahVar = d02.f;
                uo uoVar = x74.u;
                ao3 ao3VarA = zn3.a(ahVar, uoVar, x60Var, 54);
                int i3 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(x60Var, xm2VarD);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar, ao3VarA);
                rd2.L(x60Var, vcVar2, h43VarN2);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var3, i3, vcVar3);
                }
                rd2.L(x60Var, vcVar4, xm2VarA2);
                hb4.b("رقم الفاتورة:", null, ColorKt.getTextGray(), vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131058);
                hb4.b(shamCashInvoice.getInvoiceNumber(), null, c30.d, vk4.r(13), j71.f, u74.c, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 130962);
                e70Var3.r(true);
                xm2 xm2VarD2 = androidx.compose.foundation.layout.d.d(um2Var, 1.0f);
                ao3 ao3VarA2 = zn3.a(ahVar, uoVar, x60Var, 54);
                int i4 = e70Var3.P;
                h43 h43VarN3 = e70Var3.n();
                xm2 xm2VarA3 = dk2.A(x60Var, xm2VarD2);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar, ao3VarA2);
                rd2.L(x60Var, vcVar2, h43VarN3);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i4))) {
                    be.p(i4, e70Var3, i4, vcVar3);
                }
                rd2.L(x60Var, vcVar4, xm2VarA3);
                hb4.b("المبلغ المطلوب تحويله بالضبط:", null, ColorKt.getTextGray(), vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3462, 0, 131058);
                hb4.b(shamCashInvoice.getAmount() + ServerSentEventKt.SPACE + (rp1.l(shamCashInvoice.getCurrency(), "SYP") ? "ليرة سورية 🇸🇾" : "دولار أمريكي 🇺🇸"), null, a9.c(4278249078L), vk4.r(14), j71.n, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 200064, 0, 131026);
                e70Var3.r(true);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$276(boolean z, String str, x30 x30Var, x60 x60Var, int i) {
        x30Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(um2.a, 1.0f), 12.0f);
                ao3 ao3VarA = zn3.a(d02.f, x74.u, x60Var, 54);
                e70 e70Var2 = (e70) x60Var;
                int i2 = e70Var2.P;
                h43 h43VarN = e70Var2.n();
                xm2 xm2VarA = dk2.A(x60Var, xm2VarJ);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70 e70Var3 = (e70) x60Var;
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                vc vcVar = r60.e;
                rd2.L(x60Var, vcVar, ao3VarA);
                vc vcVar2 = r60.d;
                rd2.L(x60Var, vcVar2, h43VarN);
                vc vcVar3 = r60.f;
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i2))) {
                    be.p(i2, e70Var3, i2, vcVar3);
                }
                vc vcVar4 = r60.c;
                rd2.L(x60Var, vcVar4, xm2VarA);
                if (1.0f <= 0.0d) {
                    defpackage.c.w(be.j("invalid weight ", 1.0f, "; must be greater than zero"));
                    return null;
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                w30 w30VarA = u30.a(d02.c, x74.w, x60Var, 0);
                int i3 = e70Var3.P;
                h43 h43VarN2 = e70Var3.n();
                xm2 xm2VarA2 = dk2.A(x60Var, layoutWeightElement);
                e70Var3.c0();
                if (e70Var3.O) {
                    e70Var3.m(s70Var);
                } else {
                    e70Var3.l0();
                }
                rd2.L(x60Var, vcVar, w30VarA);
                rd2.L(x60Var, vcVar2, h43VarN2);
                if (e70Var3.O || !rp1.l(e70Var3.N(), Integer.valueOf(i3))) {
                    be.p(i3, e70Var3, i3, vcVar3);
                }
                rd2.L(x60Var, vcVar4, xm2VarA2);
                hb4.b(z ? "حالة الفاتورة:" : "يرجى تحويل المبلغ والمطالبة خلال:", null, ColorKt.getTextGray(), vk4.r(12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 3456, 0, 131058);
                String str2 = z ? "انتهت صلاحية الفاتورة" : "شحن تلقائي فوري ⚡";
                long jC = z ? a9.c(4294922834L) : ColorKt.getElectricBlue();
                long jR = vk4.r(11);
                j71 j71Var = j71.f;
                hb4.b(str2, null, jC, jR, j71Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 199680, 0, 131026);
                e70Var3.r(true);
                hb4.b(z ? "00:00" : str, null, z ? a9.c(4294922834L) : ColorKt.getVibrantMagenta(), vk4.r(20), j71Var, u74.c, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 199680, 0, 130962);
                e70Var3.r(true);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$278$lambda$277(tp2 tp2Var, String str) {
        str.getClass();
        tp2Var.setValue(str);
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$281$lambda$280(boolean z, AppViewModel appViewModel, ka1 ka1Var, tp2 tp2Var) {
        if (z) {
            appViewModel.verifyTopUpInvoice(z34.I0(ShamCashPaymentScreen$lambda$243(tp2Var)).toString(), ka1Var);
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$282(k24 k24Var, bo3 bo3Var, x60 x60Var, int i) {
        bo3Var.getClass();
        if ((i & 17) == 16) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else if (ShamCashPaymentScreen$lambda$235(k24Var)) {
                e70 e70Var2 = (e70) x60Var;
                e70Var2.Y(-725210346);
                ja3.a(androidx.compose.foundation.layout.d.k(um2.a, 22.0f), c30.d, 2.0f, 0L, 0, e70Var2, 438, 24);
                e70Var2.r(false);
            } else {
                e70 e70Var3 = (e70) x60Var;
                e70Var3.Y(-725066878);
                hb4.b("تم الدفع ✅", null, c30.d, vk4.r(15), j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var3, 200070, 0, 131026);
                e70Var3.r(false);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ShamCashPaymentScreen$lambda$285$lambda$284$lambda$283(AppViewModel appViewModel) {
        appViewModel.clearShamCashInvoice();
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 ShamCashPaymentScreen$lambda$286(AppViewModel appViewModel, ka1 ka1Var, int i, x60 x60Var, int i2) {
        ShamCashPaymentScreen(appViewModel, ka1Var, x60Var, ka2.T(i | 1));
        return ti4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020b  */
    /* JADX INFO: renamed from: VipAvatar-TN_CM5M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m168VipAvatarTN_CM5M(final String str, final int i, final float f, xm2 xm2Var, boolean z, x60 x60Var, final int i2, final int i3) {
        int i4;
        xm2 xm2Var2;
        int i5;
        boolean z2;
        VipFrameSpec vipFrameSpec;
        VipFrameSpec vipFrameSpec2;
        int i6;
        vc vcVar;
        um2 um2Var;
        vc vcVar2;
        xm2 xm2Var3;
        boolean z3;
        vc vcVar3;
        boolean z4;
        xm2 xm2VarJ;
        xm2 xm2VarJ2;
        int i7;
        boolean z5;
        String str2;
        long jY;
        float f2;
        float f3;
        xm2 xm2Var4;
        final xm2 xm2Var5;
        final boolean z6;
        jg3 jg3VarV;
        str.getClass();
        e70 e70Var = (e70) x60Var;
        e70Var.a0(-2006523105);
        if ((i2 & 6) == 0) {
            i4 = (e70Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= e70Var.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= e70Var.d(f) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
        }
        int i8 = i3 & 8;
        if (i8 != 0) {
            i4 |= 3072;
        } else {
            if ((i2 & 3072) == 0) {
                xm2Var2 = xm2Var;
                i4 |= e70Var.g(xm2Var2) ? 2048 : UserVerificationMethods.USER_VERIFY_ALL;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    z2 = z;
                    i4 |= e70Var.h(z2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                }
                if ((i4 & 9363) == 9362 && e70Var.E()) {
                    e70Var.S();
                    xm2Var5 = xm2Var2;
                    z6 = z2;
                } else {
                    um2 um2Var2 = um2.a;
                    if (i8 != 0) {
                        xm2Var2 = um2Var2;
                    }
                    boolean z7 = i5 == 0 ? false : z2;
                    String str3 = null;
                    if (i > 0) {
                        vipFrameSpec = null;
                    } else {
                        vipFrameSpec = i >= 7 ? new VipFrameSpec(2131099803, 0.39f, 1.44f) : i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new VipFrameSpec(2131099802, 0.4f, 1.4f) : new VipFrameSpec(2131099801, 0.415f, 1.35f) : new VipFrameSpec(2131099800, 0.47f, 1.19f) : new VipFrameSpec(2131099799, 0.48f, 1.17f) : new VipFrameSpec(2131099798, 0.485f, 1.15f) : new VipFrameSpec(2131099797, 0.55f, 1.02f);
                    }
                    cm1 cm1VarL = qh4.L("vip_avatar_anim", e70Var, 0);
                    xm2 xm2Var6 = xm2Var2;
                    vipFrameSpec2 = vipFrameSpec;
                    am1 am1VarJ = qh4.j(cm1VarL, 0.0f, 360.0f, d02.y(d02.X(6000, 2, mu0.c), 1, 4), "avatar_rotation", e70Var, 29112, 0);
                    cd0 cd0Var = mu0.a;
                    am1 am1VarJ2 = qh4.j(cm1VarL, 0.96f, 1.04f, d02.y(d02.X(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, 2, cd0Var), 2, 4), "avatar_pulse", e70Var, 29112, 0);
                    am1 am1VarJ3 = qh4.j(cm1VarL, 0.3f, 0.7f, d02.y(d02.X(CredentialOption.PRIORITY_DEFAULT, 2, cd0Var), 2, 4), "avatar_glow_alpha", e70Var, 29112, 0);
                    xm2 xm2VarK = androidx.compose.foundation.layout.d.k(xm2Var6, f);
                    vo voVar = x74.o;
                    hk2 hk2VarD = cq.d(voVar, false);
                    i6 = e70Var.P;
                    h43 h43VarN = e70Var.n();
                    xm2 xm2VarA = dk2.A(e70Var, xm2VarK);
                    s60.h.getClass();
                    s70 s70Var = r60.b;
                    e70Var.c0();
                    if (e70Var.O) {
                        e70Var.l0();
                    } else {
                        e70Var.m(s70Var);
                    }
                    vc vcVar4 = r60.e;
                    rd2.L(e70Var, vcVar4, hk2VarD);
                    vc vcVar5 = r60.d;
                    rd2.L(e70Var, vcVar5, h43VarN);
                    vcVar = r60.f;
                    if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i6))) {
                        be.p(i6, e70Var, i6, vcVar);
                    }
                    vc vcVar6 = r60.c;
                    rd2.L(e70Var, vcVar6, xm2VarA);
                    float hole = (vipFrameSpec2 == null ? vipFrameSpec2.getHole() * vipFrameSpec2.getScale() : 0.72f) * f;
                    if (vipFrameSpec2 == null) {
                        e70Var.Y(62389286);
                        e70Var.r(false);
                        um2Var = um2Var2;
                        xm2VarJ = qp1.w(androidx.compose.foundation.layout.d.k(um2Var, hole), wn3.a);
                        vcVar2 = vcVar;
                        xm2Var3 = xm2Var6;
                        z3 = z7;
                        z4 = false;
                        vcVar3 = vcVar5;
                    } else {
                        um2Var = um2Var2;
                        e70Var.Y(62726721);
                        ah ahVar = v60.a;
                        switch (i) {
                            case 0:
                                vcVar2 = vcVar;
                                xm2Var3 = xm2Var6;
                                z3 = z7;
                                vcVar3 = vcVar5;
                                e70Var.Y(-1660545210);
                                z4 = false;
                                e70Var.r(false);
                                xm2 xm2VarK2 = androidx.compose.foundation.layout.d.k(um2Var, hole);
                                long jB = a9.b(520093695);
                                vn3 vn3Var = wn3.a;
                                xm2VarJ = androidx.compose.foundation.layout.a.j(iy.h(androidx.compose.foundation.a.b(xm2VarK2, jB, vn3Var), 1.5f, ColorKt.getElectricBlue(), vn3Var), 3.0f);
                                break;
                            case 1:
                                vcVar2 = vcVar;
                                xm2Var3 = xm2Var6;
                                z3 = z7;
                                vcVar3 = vcVar5;
                                e70Var.Y(-1660538394);
                                e70Var.r(false);
                                xm2 xm2VarK3 = androidx.compose.foundation.layout.d.k(um2Var, hole);
                                long jB2 = a9.b(516783922);
                                vn3 vn3Var2 = wn3.a;
                                xm2VarJ = androidx.compose.foundation.layout.a.j(iy.h(androidx.compose.foundation.a.b(xm2VarK3, jB2, vn3Var2), 2.0f, a9.c(4291657522L), vn3Var2), 3.0f);
                                z4 = false;
                                break;
                            case 2:
                                vcVar2 = vcVar;
                                xm2Var3 = xm2Var6;
                                z3 = z7;
                                vcVar3 = vcVar5;
                                e70Var.Y(-1660528122);
                                e70Var.r(false);
                                xm2 xm2VarK4 = androidx.compose.foundation.layout.d.k(um2Var, hole);
                                long jB3 = a9.b(515948736);
                                vn3 vn3Var3 = wn3.a;
                                xm2VarJ = androidx.compose.foundation.layout.a.j(iy.h(androidx.compose.foundation.layout.a.j(iy.h(androidx.compose.foundation.a.b(xm2VarK4, jB3, vn3Var3), 2.5f, a9.c(4290822336L), vn3Var3), 2.0f), 1.0f, c30.c(0.6f, c30.d), vn3Var3), 2.0f);
                                z4 = false;
                                break;
                            case 3:
                                vcVar2 = vcVar;
                                xm2Var3 = xm2Var6;
                                z3 = z7;
                                vcVar3 = vcVar5;
                                e70Var.Y(-1660487258);
                                xm2 xm2VarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, hole), a9.b(587192064), wn3.a);
                                boolean zG = ((i4 & 57344) == 16384) | e70Var.g(am1VarJ);
                                Object objN = e70Var.N();
                                if (zG || objN == ahVar) {
                                    objN = new d20(z3, am1VarJ);
                                    e70Var.i0(objN);
                                }
                                xm2VarJ = androidx.compose.foundation.layout.a.j(androidx.compose.ui.draw.a.a(xm2VarB, (ma1) objN), 4.0f);
                                z4 = false;
                                e70Var.r(false);
                                break;
                            case 4:
                                int i9 = i4;
                                vcVar2 = vcVar;
                                xm2Var3 = xm2Var6;
                                vcVar3 = vcVar5;
                                e70Var.Y(-1660435930);
                                xm2 xm2VarB2 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, hole), a9.b(503345919), wn3.a);
                                boolean zG2 = ((i9 & 57344) == 16384) | e70Var.g(am1VarJ2) | e70Var.g(am1VarJ3) | e70Var.g(am1VarJ);
                                Object objN2 = e70Var.N();
                                if (zG2 || objN2 == ahVar) {
                                    objN2 = new ks0(z7, am1VarJ2, am1VarJ3, am1VarJ, 0);
                                    z3 = z7;
                                    e70Var.i0(objN2);
                                } else {
                                    z3 = z7;
                                }
                                xm2VarJ = androidx.compose.foundation.layout.a.j(androidx.compose.ui.draw.a.a(xm2VarB2, (ma1) objN2), 4.0f);
                                z4 = false;
                                e70Var.r(false);
                                break;
                            case 5:
                                int i10 = i4;
                                vcVar2 = vcVar;
                                xm2Var3 = xm2Var6;
                                vcVar3 = vcVar5;
                                e70Var.Y(-1660384474);
                                xm2 xm2VarB3 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, hole), a9.b(587137151), wn3.a);
                                boolean zG3 = ((i10 & 57344) == 16384) | e70Var.g(am1VarJ2) | e70Var.g(am1VarJ3) | e70Var.g(am1VarJ);
                                Object objN3 = e70Var.N();
                                if (zG3 || objN3 == ahVar) {
                                    objN3 = new ks0(z7, am1VarJ2, am1VarJ3, am1VarJ, 1);
                                    e70Var.i0(objN3);
                                }
                                xm2VarJ2 = androidx.compose.foundation.layout.a.j(androidx.compose.ui.draw.a.a(xm2VarB3, (ma1) objN3), 6.0f);
                                z4 = false;
                                e70Var.r(false);
                                xm2VarJ = xm2VarJ2;
                                z3 = z7;
                                break;
                            case 6:
                                int i11 = i4;
                                xm2Var3 = xm2Var6;
                                e70Var.Y(-1660332922);
                                vcVar3 = vcVar5;
                                vcVar2 = vcVar;
                                xm2 xm2VarB4 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, hole), a9.b(570490726), wn3.a);
                                boolean zG4 = ((i11 & 57344) == 16384) | e70Var.g(am1VarJ2) | e70Var.g(am1VarJ3) | e70Var.g(am1VarJ);
                                Object objN4 = e70Var.N();
                                if (zG4 || objN4 == ahVar) {
                                    objN4 = new ks0(z7, am1VarJ2, am1VarJ3, am1VarJ, 2);
                                    e70Var.i0(objN4);
                                }
                                xm2VarJ2 = androidx.compose.foundation.layout.a.j(androidx.compose.ui.draw.a.a(xm2VarB4, (ma1) objN4), 6.0f);
                                z4 = false;
                                e70Var.r(false);
                                xm2VarJ = xm2VarJ2;
                                z3 = z7;
                                break;
                            default:
                                int i12 = i4;
                                e70Var.Y(-1660278362);
                                xm2Var3 = xm2Var6;
                                xm2 xm2VarB5 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.k(um2Var, hole), a9.b(587150131), wn3.a);
                                boolean zG5 = ((i12 & 57344) == 16384) | e70Var.g(am1VarJ2) | e70Var.g(am1VarJ3) | e70Var.g(am1VarJ);
                                Object objN5 = e70Var.N();
                                if (zG5 || objN5 == ahVar) {
                                    objN5 = new ks0(z7, am1VarJ2, am1VarJ3, am1VarJ, 3);
                                    e70Var.i0(objN5);
                                }
                                xm2 xm2VarJ3 = androidx.compose.foundation.layout.a.j(androidx.compose.ui.draw.a.a(xm2VarB5, (ma1) objN5), 6.0f);
                                z4 = false;
                                e70Var.r(false);
                                xm2VarJ = xm2VarJ3;
                                vcVar3 = vcVar5;
                                vcVar2 = vcVar;
                                z3 = z7;
                                break;
                        }
                        e70Var.r(z4);
                    }
                    hk2 hk2VarD2 = cq.d(voVar, z4);
                    i7 = e70Var.P;
                    h43 h43VarN2 = e70Var.n();
                    xm2 xm2VarA2 = dk2.A(e70Var, xm2VarJ);
                    e70Var.c0();
                    if (e70Var.O) {
                        e70Var.l0();
                    } else {
                        e70Var.m(s70Var);
                    }
                    rd2.L(e70Var, vcVar4, hk2VarD2);
                    rd2.L(e70Var, vcVar3, h43VarN2);
                    if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i7))) {
                        be.p(i7, e70Var, i7, vcVar2);
                    }
                    rd2.L(e70Var, vcVar6, xm2VarA2);
                    um2 um2Var3 = um2Var;
                    AestheticAvatarKt.AestheticAvatar(str.length() != 0 ? "avatar:custom_luffy" : str, androidx.compose.foundation.layout.d.c, null, e70Var, 48, 4);
                    e70Var = e70Var;
                    e70Var.r(true);
                    if (vipFrameSpec2 == null) {
                        e70Var.Y(71340009);
                        bk1 bk1Var = new bk1((Context) e70Var.l(AndroidCompositionLocals_androidKt.b));
                        bk1Var.c = Integer.valueOf(vipFrameSpec2.getRes());
                        bk1Var.e = new yk2("vipframe_" + vipFrameSpec2.getRes() + "_" + z3);
                        if (!z3) {
                            bk1Var.g = new bp(4, ez0.a);
                        }
                        ha2.b(bk1Var.a(), null, androidx.compose.foundation.layout.d.i(um2Var3, vipFrameSpec2.getScale() * f), o90.b, e70Var, 1572912);
                        e70Var = e70Var;
                        z5 = false;
                    } else {
                        z5 = false;
                        e70Var.Y(38599049);
                    }
                    e70Var.r(z5);
                    if (vipFrameSpec2 == null) {
                        switch (i) {
                            case 0:
                                break;
                            case 1:
                                str3 = "🥉";
                                break;
                            case 2:
                                str3 = "🥈";
                                break;
                            case 3:
                                str3 = "⭐";
                                break;
                            case 4:
                                str3 = "💎";
                                break;
                            case 5:
                                str3 = "👑";
                                break;
                            case 6:
                                str3 = "🛡️";
                                break;
                            default:
                                str3 = "⚡";
                                break;
                        }
                    }
                    str2 = str3;
                    if (str2 != null) {
                        e70Var.Y(72269016);
                        e70Var.r(false);
                        xm2Var4 = xm2Var3;
                    } else {
                        e70Var.Y(72269017);
                        switch (i) {
                            case 1:
                            case 2:
                                jY = vk4.y(0.18f * f, 4294967296L);
                                break;
                            case 3:
                            case 4:
                                jY = vk4.y(0.22f * f, 4294967296L);
                                break;
                            case 5:
                            case 6:
                                jY = vk4.y(0.28f * f, 4294967296L);
                                break;
                            default:
                                jY = vk4.y(0.32f * f, 4294967296L);
                                break;
                        }
                        xm2 xm2VarA3 = androidx.compose.foundation.layout.b.a.a(um2Var3, x74.e);
                        switch (i) {
                            case 1:
                            case 2:
                                f2 = -f;
                                f3 = 0.08f;
                                break;
                            case 3:
                            case 4:
                                f2 = -f;
                                f3 = 0.1f;
                                break;
                            case 5:
                            case 6:
                                f2 = -f;
                                f3 = 0.12f;
                                break;
                            default:
                                f2 = -f;
                                f3 = 0.14f;
                                break;
                        }
                        e70 e70Var2 = e70Var;
                        xm2Var4 = xm2Var3;
                        hb4.b(str2, androidx.compose.foundation.layout.a.h(xm2VarA3, 0.0f, f2 * f3, 1), 0L, jY, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, e70Var2, 0, 0, 131060);
                        e70Var = e70Var2;
                        e70Var.r(false);
                    }
                    e70Var.r(true);
                    xm2Var5 = xm2Var4;
                    z6 = z3;
                }
                jg3VarV = e70Var.v();
                if (jg3VarV != null) {
                    jg3VarV.d = new ab1() { // from class: ls0
                        @Override // defpackage.ab1
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return DrawerScreensKt.VipAvatar_TN_CM5M$lambda$33(str, i, f, xm2Var5, z6, i2, i3, (x60) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 24576;
            z2 = z;
            if ((i4 & 9363) == 9362) {
                um2 um2Var22 = um2.a;
                if (i8 != 0) {
                }
                if (i5 == 0) {
                }
                String str32 = null;
                if (i > 0) {
                }
                cm1 cm1VarL2 = qh4.L("vip_avatar_anim", e70Var, 0);
                xm2 xm2Var62 = xm2Var2;
                vipFrameSpec2 = vipFrameSpec;
                am1 am1VarJ4 = qh4.j(cm1VarL2, 0.0f, 360.0f, d02.y(d02.X(6000, 2, mu0.c), 1, 4), "avatar_rotation", e70Var, 29112, 0);
                cd0 cd0Var2 = mu0.a;
                am1 am1VarJ22 = qh4.j(cm1VarL2, 0.96f, 1.04f, d02.y(d02.X(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, 2, cd0Var2), 2, 4), "avatar_pulse", e70Var, 29112, 0);
                am1 am1VarJ32 = qh4.j(cm1VarL2, 0.3f, 0.7f, d02.y(d02.X(CredentialOption.PRIORITY_DEFAULT, 2, cd0Var2), 2, 4), "avatar_glow_alpha", e70Var, 29112, 0);
                xm2 xm2VarK5 = androidx.compose.foundation.layout.d.k(xm2Var62, f);
                vo voVar2 = x74.o;
                hk2 hk2VarD3 = cq.d(voVar2, false);
                i6 = e70Var.P;
                h43 h43VarN3 = e70Var.n();
                xm2 xm2VarA4 = dk2.A(e70Var, xm2VarK5);
                s60.h.getClass();
                s70 s70Var2 = r60.b;
                e70Var.c0();
                if (e70Var.O) {
                }
                vc vcVar42 = r60.e;
                rd2.L(e70Var, vcVar42, hk2VarD3);
                vc vcVar52 = r60.d;
                rd2.L(e70Var, vcVar52, h43VarN3);
                vcVar = r60.f;
                if (!e70Var.O) {
                    be.p(i6, e70Var, i6, vcVar);
                    vc vcVar62 = r60.c;
                    rd2.L(e70Var, vcVar62, xm2VarA4);
                    float hole2 = (vipFrameSpec2 == null ? vipFrameSpec2.getHole() * vipFrameSpec2.getScale() : 0.72f) * f;
                    if (vipFrameSpec2 == null) {
                    }
                    hk2 hk2VarD22 = cq.d(voVar2, z4);
                    i7 = e70Var.P;
                    h43 h43VarN22 = e70Var.n();
                    xm2 xm2VarA22 = dk2.A(e70Var, xm2VarJ);
                    e70Var.c0();
                    if (e70Var.O) {
                    }
                    rd2.L(e70Var, vcVar42, hk2VarD22);
                    rd2.L(e70Var, vcVar3, h43VarN22);
                    if (!e70Var.O) {
                        be.p(i7, e70Var, i7, vcVar2);
                        rd2.L(e70Var, vcVar62, xm2VarA22);
                        um2 um2Var32 = um2Var;
                        AestheticAvatarKt.AestheticAvatar(str.length() != 0 ? "avatar:custom_luffy" : str, androidx.compose.foundation.layout.d.c, null, e70Var, 48, 4);
                        e70Var = e70Var;
                        e70Var.r(true);
                        if (vipFrameSpec2 == null) {
                        }
                        e70Var.r(z5);
                        if (vipFrameSpec2 == null) {
                        }
                        str2 = str32;
                        if (str2 != null) {
                        }
                        e70Var.r(true);
                        xm2Var5 = xm2Var4;
                        z6 = z3;
                    }
                }
            }
            jg3VarV = e70Var.v();
            if (jg3VarV != null) {
            }
        }
        xm2Var2 = xm2Var;
        i5 = i3 & 16;
        if (i5 != 0) {
        }
        z2 = z;
        if ((i4 & 9363) == 9362) {
        }
        jg3VarV = e70Var.v();
        if (jg3VarV != null) {
        }
    }

    private static final float VipAvatar_TN_CM5M$lambda$10(k24 k24Var) {
        return ((Number) k24Var.getValue()).floatValue();
    }

    private static final float VipAvatar_TN_CM5M$lambda$11(k24 k24Var) {
        return ((Number) k24Var.getValue()).floatValue();
    }

    private static final float VipAvatar_TN_CM5M$lambda$12(k24 k24Var) {
        return ((Number) k24Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 VipAvatar_TN_CM5M$lambda$32$lambda$15$lambda$14(boolean z, k24 k24Var, qr0 qr0Var) {
        qr0Var.getClass();
        float fI0 = qr0Var.i0(3.0f);
        j74 j74Var = new j74(x20.c0(new c30(a9.c(4294956800L)), new c30(a9.c(4294966736L)), new c30(a9.c(4290283019L)), new c30(a9.c(4294956800L))), 9205357640488583168L);
        if (z) {
            float fVipAvatar_TN_CM5M$lambda$10 = VipAvatar_TN_CM5M$lambda$10(k24Var);
            long jS0 = qr0Var.s0();
            mg mgVarJ0 = qr0Var.j0();
            long jO = mgVarJ0.o();
            mgVarJ0.j().j();
            try {
                ((m40) mgVarJ0.b).B(fVipAvatar_TN_CM5M$lambda$10, jS0);
                qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
            } finally {
                be.q(mgVarJ0, jO);
            }
        } else {
            qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 VipAvatar_TN_CM5M$lambda$32$lambda$18$lambda$17(boolean z, k24 k24Var, k24 k24Var2, k24 k24Var3, qr0 qr0Var) {
        qr0Var.getClass();
        float fI0 = qr0Var.i0(3.5f);
        qr0.o0(qr0Var, a9.b(570476287), (fy3.c(qr0Var.g()) / 2.0f) * (z ? VipAvatar_TN_CM5M$lambda$11(k24Var) : 1.0f), 0L, new h44(qr0Var.i0(10.0f) * (z ? VipAvatar_TN_CM5M$lambda$12(k24Var2) : 0.5f), 0.0f, 0, 0, null, 30), 108);
        j74 j74Var = new j74(x20.c0(new c30(a9.c(4278241023L)), new c30(a9.c(4278219519L)), new c30(a9.c(4278241023L))), 9205357640488583168L);
        if (z) {
            float f = -VipAvatar_TN_CM5M$lambda$10(k24Var3);
            long jS0 = qr0Var.s0();
            mg mgVarJ0 = qr0Var.j0();
            long jO = mgVarJ0.o();
            mgVarJ0.j().j();
            try {
                ((m40) mgVarJ0.b).B(f, jS0);
                qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
            } finally {
                be.q(mgVarJ0, jO);
            }
        } else {
            qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 VipAvatar_TN_CM5M$lambda$32$lambda$21$lambda$20(boolean z, k24 k24Var, k24 k24Var2, k24 k24Var3, qr0 qr0Var) {
        qr0Var.getClass();
        float fI0 = qr0Var.i0(4.0f);
        qr0.o0(qr0Var, a9.b(872349823), (fy3.c(qr0Var.g()) / 2.0f) * (z ? VipAvatar_TN_CM5M$lambda$11(k24Var) : 1.0f), 0L, new h44(qr0Var.i0(14.0f) * (z ? VipAvatar_TN_CM5M$lambda$12(k24Var2) : 0.5f), 0.0f, 0, 0, null, 30), 108);
        j74 j74Var = new j74(x20.c0(new c30(a9.c(4294901887L)), new c30(a9.c(4294928050L)), new c30(a9.c(4294901887L))), 9205357640488583168L);
        if (z) {
            float fVipAvatar_TN_CM5M$lambda$10 = VipAvatar_TN_CM5M$lambda$10(k24Var3) * 1.5f;
            long jS0 = qr0Var.s0();
            mg mgVarJ0 = qr0Var.j0();
            long jO = mgVarJ0.o();
            mgVarJ0.j().j();
            try {
                ((m40) mgVarJ0.b).B(fVipAvatar_TN_CM5M$lambda$10, jS0);
                qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
            } finally {
                be.q(mgVarJ0, jO);
            }
        } else {
            qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 VipAvatar_TN_CM5M$lambda$32$lambda$24$lambda$23(boolean z, k24 k24Var, k24 k24Var2, k24 k24Var3, qr0 qr0Var) {
        qr0Var.getClass();
        float fI0 = qr0Var.i0(4.5f);
        qr0.o0(qr0Var, a9.b(855703398), (fy3.c(qr0Var.g()) / 2.0f) * (z ? VipAvatar_TN_CM5M$lambda$11(k24Var) : 1.0f), 0L, new h44(qr0Var.i0(16.0f) * (z ? VipAvatar_TN_CM5M$lambda$12(k24Var2) : 0.5f), 0.0f, 0, 0, null, 30), 108);
        j74 j74Var = new j74(x20.c0(new c30(a9.c(4278255462L)), new c30(a9.c(4288282572L)), new c30(a9.c(4278255462L))), 9205357640488583168L);
        if (z) {
            float f = (-VipAvatar_TN_CM5M$lambda$10(k24Var3)) * 1.8f;
            long jS0 = qr0Var.s0();
            mg mgVarJ0 = qr0Var.j0();
            long jO = mgVarJ0.o();
            mgVarJ0.j().j();
            try {
                ((m40) mgVarJ0.b).B(f, jS0);
                qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
            } finally {
                be.q(mgVarJ0, jO);
            }
        } else {
            qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 VipAvatar_TN_CM5M$lambda$32$lambda$27$lambda$26(boolean z, k24 k24Var, k24 k24Var2, k24 k24Var3, qr0 qr0Var) {
        qr0Var.getClass();
        float fI0 = qr0Var.i0(5.0f);
        qr0.o0(qr0Var, a9.b(1308570419), (fy3.c(qr0Var.g()) / 2.0f) * (z ? VipAvatar_TN_CM5M$lambda$11(k24Var) : 1.0f), 0L, new h44(qr0Var.i0(20.0f) * (z ? VipAvatar_TN_CM5M$lambda$12(k24Var2) : 0.5f), 0.0f, 0, 0, null, 30), 108);
        j74 j74Var = new j74(x20.c0(new c30(a9.c(4294914867L)), new c30(a9.c(4294940928L)), new c30(a9.c(4294914867L)), new c30(a9.c(4286513407L)), new c30(a9.c(4294914867L))), 9205357640488583168L);
        if (z) {
            float fVipAvatar_TN_CM5M$lambda$10 = VipAvatar_TN_CM5M$lambda$10(k24Var3) * 2.2f;
            long jS0 = qr0Var.s0();
            mg mgVarJ0 = qr0Var.j0();
            long jO = mgVarJ0.o();
            mgVarJ0.j().j();
            try {
                ((m40) mgVarJ0.b).B(fVipAvatar_TN_CM5M$lambda$10, jS0);
                qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
            } finally {
                be.q(mgVarJ0, jO);
            }
        } else {
            qr0.A(qr0Var, j74Var, (fy3.c(qr0Var.g()) / 2.0f) - (fI0 / 2.0f), 0L, 0.0f, new h44(fI0, 0.0f, 0, 0, null, 30), 108);
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 VipAvatar_TN_CM5M$lambda$33(String str, int i, float f, xm2 xm2Var, boolean z, int i2, int i3, x60 x60Var, int i4) {
        m168VipAvatarTN_CM5M(str, i, f, xm2Var, z, x60Var, ka2.T(i2 | 1), i3);
        return ti4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void VipGlassPanel(final int i, xm2 xm2Var, final cb1 cb1Var, x60 x60Var, final int i2, final int i3) {
        int i4;
        xm2 xm2Var2;
        long jB;
        long jB2;
        int i5;
        vc vcVar;
        int i6;
        final xm2 xm2Var3;
        jg3 jg3VarV;
        cb1Var.getClass();
        e70 e70Var = (e70) x60Var;
        e70Var.a0(-369931223);
        if ((i2 & 6) == 0) {
            i4 = (e70Var.e(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 == 0) {
            if ((i2 & 48) == 0) {
                xm2Var2 = xm2Var;
                i4 |= e70Var.g(xm2Var2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i4 |= e70Var.i(cb1Var) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
            }
            if ((i4 & 147) == 146 || !e70Var.E()) {
                um2 um2Var = um2.a;
                xm2 xm2Var4 = i7 == 0 ? um2Var : xm2Var2;
                switch (i) {
                    case 0:
                        jB = a9.b(1300978934);
                        break;
                    case 1:
                        jB = a9.b(1305313074);
                        break;
                    case 2:
                        jB = a9.b(1304477888);
                        break;
                    case 3:
                        jB = a9.b(1728042752);
                        break;
                    case 4:
                        jB = a9.b(1711326975);
                        break;
                    case 5:
                        jB = a9.c(2298413183L);
                        break;
                    case 6:
                        jB = a9.c(2281766758L);
                        break;
                    default:
                        jB = a9.c(2868851507L);
                        break;
                }
                switch (i) {
                    case 0:
                        jB2 = a9.b(445340918);
                        break;
                    case 1:
                        jB2 = a9.b(449675058);
                        break;
                    case 2:
                        jB2 = a9.b(448839872);
                        break;
                    case 3:
                        jB2 = a9.b(654300928);
                        break;
                    case 4:
                        jB2 = a9.b(637585151);
                        break;
                    case 5:
                        jB2 = a9.b(872349823);
                        break;
                    case 6:
                        jB2 = a9.b(855703398);
                        break;
                    default:
                        jB2 = a9.b(1308570419);
                        break;
                }
                long j = jB2;
                vn3 vn3VarB = wn3.b(20.0f);
                xm2 xm2VarJ = androidx.compose.foundation.layout.a.j(iy.h(androidx.compose.foundation.a.b(cd2.J(xm2Var4, 16.0f, vn3VarB, false, j, j), a9.c(3004239398L), vn3VarB), 1.0f, jB, vn3VarB), 16.0f);
                hk2 hk2VarD = cq.d(x74.d, false);
                i5 = e70Var.P;
                h43 h43VarN = e70Var.n();
                xm2 xm2VarA = dk2.A(e70Var, xm2VarJ);
                s60.h.getClass();
                s70 s70Var = r60.b;
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                vc vcVar2 = r60.e;
                rd2.L(e70Var, vcVar2, hk2VarD);
                vc vcVar3 = r60.d;
                rd2.L(e70Var, vcVar3, h43VarN);
                vcVar = r60.f;
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i5))) {
                    be.p(i5, e70Var, i5, vcVar);
                }
                vc vcVar4 = r60.c;
                rd2.L(e70Var, vcVar4, xm2VarA);
                w30 w30VarA = u30.a(d02.c, x74.w, e70Var, 0);
                i6 = e70Var.P;
                h43 h43VarN2 = e70Var.n();
                xm2 xm2VarA2 = dk2.A(e70Var, um2Var);
                e70Var.c0();
                if (e70Var.O) {
                    e70Var.l0();
                } else {
                    e70Var.m(s70Var);
                }
                rd2.L(e70Var, vcVar2, w30VarA);
                rd2.L(e70Var, vcVar3, h43VarN2);
                if (!e70Var.O || !rp1.l(e70Var.N(), Integer.valueOf(i6))) {
                    be.p(i6, e70Var, i6, vcVar);
                }
                rd2.L(e70Var, vcVar4, xm2VarA2);
                cb1Var.invoke(y30.a, e70Var, Integer.valueOf(((i4 >> 3) & 112) | 6));
                e70Var.r(true);
                e70Var.r(true);
                xm2Var3 = xm2Var4;
            } else {
                e70Var.S();
                xm2Var3 = xm2Var2;
            }
            jg3VarV = e70Var.v();
            if (jg3VarV == null) {
                jg3VarV.d = new ab1() { // from class: ts0
                    @Override // defpackage.ab1
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return DrawerScreensKt.VipGlassPanel$lambda$2(i, xm2Var3, cb1Var, i2, i3, (x60) obj, iIntValue);
                    }
                };
                return;
            }
            return;
        }
        i4 |= 48;
        xm2Var2 = xm2Var;
        if ((i2 & 384) == 0) {
        }
        if ((i4 & 147) == 146) {
            um2 um2Var2 = um2.a;
            if (i7 == 0) {
            }
            switch (i) {
            }
            switch (i) {
            }
            long j2 = jB2;
            vn3 vn3VarB2 = wn3.b(20.0f);
            xm2 xm2VarJ2 = androidx.compose.foundation.layout.a.j(iy.h(androidx.compose.foundation.a.b(cd2.J(xm2Var4, 16.0f, vn3VarB2, false, j2, j2), a9.c(3004239398L), vn3VarB2), 1.0f, jB, vn3VarB2), 16.0f);
            hk2 hk2VarD2 = cq.d(x74.d, false);
            i5 = e70Var.P;
            h43 h43VarN3 = e70Var.n();
            xm2 xm2VarA3 = dk2.A(e70Var, xm2VarJ2);
            s60.h.getClass();
            s70 s70Var2 = r60.b;
            e70Var.c0();
            if (e70Var.O) {
            }
            vc vcVar22 = r60.e;
            rd2.L(e70Var, vcVar22, hk2VarD2);
            vc vcVar32 = r60.d;
            rd2.L(e70Var, vcVar32, h43VarN3);
            vcVar = r60.f;
            if (!e70Var.O) {
                be.p(i5, e70Var, i5, vcVar);
                vc vcVar42 = r60.c;
                rd2.L(e70Var, vcVar42, xm2VarA3);
                w30 w30VarA2 = u30.a(d02.c, x74.w, e70Var, 0);
                i6 = e70Var.P;
                h43 h43VarN22 = e70Var.n();
                xm2 xm2VarA22 = dk2.A(e70Var, um2Var2);
                e70Var.c0();
                if (e70Var.O) {
                }
                rd2.L(e70Var, vcVar22, w30VarA2);
                rd2.L(e70Var, vcVar32, h43VarN22);
                if (!e70Var.O) {
                    be.p(i6, e70Var, i6, vcVar);
                    rd2.L(e70Var, vcVar42, xm2VarA22);
                    cb1Var.invoke(y30.a, e70Var, Integer.valueOf(((i4 >> 3) & 112) | 6));
                    e70Var.r(true);
                    e70Var.r(true);
                    xm2Var3 = xm2Var4;
                }
            }
        }
        jg3VarV = e70Var.v();
        if (jg3VarV == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 VipGlassPanel$lambda$2(int i, xm2 xm2Var, cb1 cb1Var, int i2, int i3, x60 x60Var, int i4) {
        VipGlassPanel(i, xm2Var, cb1Var, x60Var, ka2.T(i2 | 1), i3);
        return ti4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void VipLevelBadge(final int i, xm2 xm2Var, boolean z, x60 x60Var, final int i2, final int i3) {
        int i4;
        xm2 xm2Var2;
        int i5;
        boolean z2;
        final xm2 xm2Var3;
        final boolean z3;
        String strH;
        df4 df4Var;
        jg3 jg3VarV;
        e70 e70Var = (e70) x60Var;
        e70Var.a0(752475406);
        if ((i2 & 6) == 0) {
            i4 = (e70Var.e(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                xm2Var2 = xm2Var;
                i4 |= e70Var.g(xm2Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    z2 = z;
                    i4 |= e70Var.h(z2) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
                }
                if ((i4 & 147) == 146 && e70Var.E()) {
                    e70Var.S();
                    xm2Var3 = xm2Var2;
                    z3 = z2;
                } else {
                    xm2Var3 = i6 == 0 ? um2.a : xm2Var2;
                    z3 = i5 == 0 ? false : z2;
                    switch (i) {
                        case 0:
                            strH = "قياسي";
                            break;
                        case 1:
                            strH = "VIP 1";
                            break;
                        case 2:
                            strH = "VIP 2";
                            break;
                        case 3:
                            strH = "VIP 3";
                            break;
                        case 4:
                            strH = "VIP 4";
                            break;
                        case 5:
                            strH = "VIP 5";
                            break;
                        case 6:
                            strH = "VIP 6";
                            break;
                        default:
                            strH = s00.h(i, "VIP ");
                            break;
                    }
                    final String str = strH;
                    switch (i) {
                        case 0:
                            df4Var = new df4(new c30(a9.b(579558646)), new c30(a9.c(2290834678L)), new c30(a9.c(4290807036L)));
                            break;
                        case 1:
                            df4Var = new df4(new c30(a9.b(583892786)), new c30(a9.c(4291657522L)), new c30(a9.c(4293306485L)));
                            break;
                        case 2:
                            df4Var = new df4(new c30(a9.b(583057600)), new c30(a9.c(4290822336L)), new c30(a9.c(4294967295L)));
                            break;
                        case 3:
                            df4Var = new df4(new c30(a9.b(1040176896)), new c30(a9.c(4294956800L)), new c30(a9.c(4294959206L)));
                            break;
                        case 4:
                            df4Var = new df4(new c30(a9.b(1023439615)), new c30(a9.c(4278241023L)), new c30(a9.c(4288275967L)));
                            break;
                        case 5:
                            df4Var = new df4(new c30(a9.b(1040121983)), new c30(a9.c(4294901887L)), new c30(a9.c(4294934719L)));
                            break;
                        case 6:
                            df4Var = new df4(new c30(a9.b(1023475558)), new c30(a9.c(4278255462L)), new c30(a9.c(4286644147L)));
                            break;
                        default:
                            df4Var = new df4(new c30(a9.b(1040134963)), new c30(a9.c(4294914867L)), new c30(a9.c(4294941081L)));
                            break;
                    }
                    final df4 df4Var2 = df4Var;
                    final c03 c03Var = !z3 ? new c03(6.0f, 2.0f, 6.0f, 2.0f) : new c03(10.0f, 4.0f, 10.0f, 4.0f);
                    final long jR = vk4.r(!z3 ? 10 : 11);
                    s64.a(xm2Var3, wn3.b(12.0f), ((c30) df4Var2.a).a, 0L, 0.0f, tg0.J(1.0f, ((c30) df4Var2.b).a), rp1.P(1640872467, new ab1() { // from class: as0
                        @Override // defpackage.ab1
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return DrawerScreensKt.VipLevelBadge$lambda$8(df4Var2, c03Var, str, jR, (x60) obj, iIntValue);
                        }
                    }, e70Var), e70Var, ((i4 >> 3) & 14) | 12582912, 56);
                }
                jg3VarV = e70Var.v();
                if (jg3VarV != null) {
                    jg3VarV.d = new ab1() { // from class: vs0
                        @Override // defpackage.ab1
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return DrawerScreensKt.VipLevelBadge$lambda$9(i, xm2Var3, z3, i2, i3, (x60) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 384;
            z2 = z;
            if ((i4 & 147) == 146) {
                if (i6 == 0) {
                }
                if (i5 == 0) {
                }
                switch (i) {
                }
                final String str2 = strH;
                switch (i) {
                }
                final df4 df4Var22 = df4Var;
                final c03 c03Var2 = !z3 ? new c03(6.0f, 2.0f, 6.0f, 2.0f) : new c03(10.0f, 4.0f, 10.0f, 4.0f);
                final long jR2 = vk4.r(!z3 ? 10 : 11);
                s64.a(xm2Var3, wn3.b(12.0f), ((c30) df4Var22.a).a, 0L, 0.0f, tg0.J(1.0f, ((c30) df4Var22.b).a), rp1.P(1640872467, new ab1() { // from class: as0
                    @Override // defpackage.ab1
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return DrawerScreensKt.VipLevelBadge$lambda$8(df4Var22, c03Var2, str2, jR2, (x60) obj, iIntValue);
                    }
                }, e70Var), e70Var, ((i4 >> 3) & 14) | 12582912, 56);
            }
            jg3VarV = e70Var.v();
            if (jg3VarV != null) {
            }
        }
        xm2Var2 = xm2Var;
        i5 = i3 & 4;
        if (i5 != 0) {
        }
        z2 = z;
        if ((i4 & 147) == 146) {
        }
        jg3VarV = e70Var.v();
        if (jg3VarV != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ti4 VipLevelBadge$lambda$8(df4 df4Var, b03 b03Var, String str, long j, x60 x60Var, int i) {
        if ((i & 3) == 2) {
            e70 e70Var = (e70) x60Var;
            if (e70Var.E()) {
                e70Var.S();
            } else {
                hb4.b(str, androidx.compose.foundation.layout.a.i(um2.a, b03Var), ((c30) df4Var.c).a, j, j71.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, x60Var, 196608, 0, 131024);
            }
        }
        return ti4.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 VipLevelBadge$lambda$9(int i, xm2 xm2Var, boolean z, int i2, int i3, x60 x60Var, int i4) {
        VipLevelBadge(i, xm2Var, z, x60Var, ka2.T(i2 | 1), i3);
        return ti4.a;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:117:0x0178. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012a  */
    /* JADX INFO: renamed from: VipNameText-ciMquBY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m169VipNameTextciMquBY(final String str, final int i, final long j, xm2 xm2Var, j71 j71Var, int i2, int i3, boolean z, boolean z2, x60 x60Var, final int i4, final int i5) {
        final xm2 xm2Var2;
        int i6;
        j71 j71Var2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        xm2 xm2Var3;
        int i15;
        int i16;
        boolean z3;
        ac4 ac4Var;
        j71 j71Var3;
        j71 j71Var4;
        ac4 ac4Var2;
        j71 j71Var5;
        ac4 ac4Var3;
        ac4 ac4Var4;
        int i17;
        xm2 xm2Var4;
        final j71 j71Var6;
        e70 e70Var;
        final int i18;
        final int i19;
        final boolean z4;
        final boolean z5;
        jg3 jg3VarV;
        str.getClass();
        e70 e70Var2 = (e70) x60Var;
        e70Var2.a0(1408507900);
        int i20 = (i4 & 6) == 0 ? (e70Var2.g(str) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i20 |= e70Var2.e(i) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i20 |= e70Var2.f(j) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : 128;
        }
        int i21 = i5 & 8;
        if (i21 != 0) {
            i20 |= 3072;
        } else {
            if ((i4 & 3072) == 0) {
                xm2Var2 = xm2Var;
                i20 |= e70Var2.g(xm2Var2) ? 2048 : UserVerificationMethods.USER_VERIFY_ALL;
            }
            i6 = i5 & 16;
            if (i6 == 0) {
                i20 |= 24576;
            } else {
                if ((i4 & 24576) == 0) {
                    j71Var2 = j71Var;
                    i20 |= e70Var2.g(j71Var2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                }
                i7 = i5 & 32;
                if (i7 != 0) {
                    i20 |= 196608;
                } else {
                    if ((196608 & i4) == 0) {
                        i8 = i2;
                        i20 |= e70Var2.e(i8) ? 131072 : 65536;
                    }
                    i9 = i5 & 64;
                    if (i9 == 0) {
                        i20 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        i20 |= e70Var2.e(i3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                    }
                    i10 = i5 & 128;
                    if (i10 != 0) {
                        if ((i4 & 12582912) == 0) {
                            i11 = i20 | (e70Var2.h(z) ? 8388608 : 4194304);
                        }
                        i12 = i5 & UserVerificationMethods.USER_VERIFY_HANDPRINT;
                        if (i12 != 0) {
                            i13 = i12;
                            i14 = i11 | 100663296;
                        } else {
                            if ((i4 & 100663296) == 0) {
                                i13 = i12;
                                i11 |= e70Var2.h(z2) ? 67108864 : 33554432;
                            } else {
                                i13 = i12;
                            }
                            i14 = i11;
                        }
                        if ((i14 & 38347923) == 38347922 && e70Var2.E()) {
                            e70Var2.S();
                            z4 = z;
                            j71Var6 = j71Var2;
                            e70Var = e70Var2;
                            i19 = i8;
                            i18 = i3;
                            z5 = z2;
                        } else {
                            xm2Var3 = i21 == 0 ? um2.a : xm2Var2;
                            j71 j71Var7 = i6 == 0 ? j71.f : j71Var2;
                            i15 = i7 == 0 ? 1 : i8;
                            i16 = i9 == 0 ? 2 : i3;
                            boolean z6 = i10 == 0 ? false : z;
                            z3 = i13 == 0 ? true : z2;
                            am1 am1VarJ = qh4.j(qh4.L("vip_name_anim", e70Var2, 0), 0.0f, 2000.0f, d02.y(d02.X(2500, 2, mu0.c), 1, 4), "shimmer_offset", e70Var2, 29112, 0);
                            switch (i) {
                                case 0:
                                    j71 j71Var8 = j71Var7;
                                    ac4Var = new ac4(c30.d, j, j71Var8, 0L, null, 0, 0L, null, 16777208);
                                    j71Var3 = j71Var8;
                                    ac4Var4 = ac4Var;
                                    break;
                                case 1:
                                    j71Var4 = j71Var7;
                                    if (!z6) {
                                        ac4Var2 = new ac4(a9.c(4291657522L), j, j71Var4, 0L, null, 0, 0L, null, 16777208);
                                        ac4Var4 = ac4Var2;
                                        j71Var3 = j71Var4;
                                    } else {
                                        j71Var5 = j71Var4;
                                        ac4Var3 = new ac4(new a92(x20.c0(new c30(a9.c(4291657522L)), new c30(a9.c(4293306485L)), new c30(a9.c(4291657522L)), new c30(a9.c(4287385632L)), new c30(a9.c(4291657522L))), null, ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ) - 500.0f, 0.0f), ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ), 500.0f)), j, j71Var5, null, 33554418);
                                        j71Var3 = j71Var5;
                                        ac4Var4 = ac4Var3;
                                    }
                                    break;
                                case 2:
                                    if (!z6) {
                                        j71Var4 = j71Var7;
                                        ac4Var2 = new ac4(a9.c(4290822336L), j, j71Var4, 0L, null, 0, 0L, null, 16777208);
                                        ac4Var4 = ac4Var2;
                                        j71Var3 = j71Var4;
                                    } else {
                                        j71Var5 = j71Var7;
                                        ac4Var3 = new ac4(new a92(x20.c0(new c30(a9.c(4290822336L)), new c30(a9.c(4294967295L)), new c30(a9.c(4290822336L)), new c30(a9.c(4287270287L)), new c30(a9.c(4290822336L))), null, ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ) - 500.0f, 0.0f), ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ), 500.0f)), j, j71Var5, null, 33554418);
                                        j71Var3 = j71Var5;
                                        ac4Var4 = ac4Var3;
                                    }
                                    break;
                                case 3:
                                    if (!z6) {
                                        ac4Var = new ac4(a9.c(4294956800L), j, rp1.l(j71Var7, j71.c) ? j71.f : j71.n, 0L, new gw3(c30.c(0.5f, a9.c(2868893440L)), ka2.a(0.0f, 0.0f), 4.0f), 0, 0L, null, 16769016);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var;
                                    } else {
                                        ac4Var3 = new ac4(new a92(x20.c0(new c30(a9.c(4294956800L)), new c30(a9.c(4294966736L)), new c30(a9.c(4294956800L)), new c30(a9.c(4290283019L)), new c30(a9.c(4294956800L))), null, ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ) - 500.0f, 0.0f), ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ), 500.0f)), j, rp1.l(j71Var7, j71.c) ? j71.f : j71.n, new gw3(a9.c(2868893440L), ka2.a(0.0f, 0.0f), 8.0f), 33538034);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var3;
                                    }
                                    break;
                                case 4:
                                    if (!z6) {
                                        ac4Var = new ac4(a9.c(4278241023L), j, rp1.l(j71Var7, j71.c) ? j71.f : j71.n, 0L, new gw3(c30.c(0.5f, a9.c(2852156159L)), ka2.a(0.0f, 0.0f), 5.0f), 0, 0L, null, 16769016);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var;
                                    } else {
                                        ac4Var3 = new ac4(new a92(x20.c0(new c30(a9.c(4278241023L)), new c30(a9.c(4278219519L)), new c30(a9.c(4278241023L)), new c30(a9.c(4280193279L)), new c30(a9.c(4278241023L))), null, ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ) - 500.0f, 0.0f), ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ), 500.0f)), j, rp1.l(j71Var7, j71.c) ? j71.f : j71.n, new gw3(a9.c(2852156159L), ka2.a(0.0f, 0.0f), 10.0f), 33538034);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var3;
                                    }
                                    break;
                                case 5:
                                    if (!z6) {
                                        ac4Var = new ac4(a9.c(4294901887L), j, j71.o, 0L, new gw3(c30.c(0.5f, a9.c(2868838527L)), ka2.a(0.0f, 0.0f), 6.0f), 0, 0L, null, 16769016);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var;
                                    } else {
                                        ac4Var3 = new ac4(new a92(x20.c0(new c30(a9.c(4294901887L)), new c30(a9.c(4294928050L)), new c30(a9.c(4294901887L)), new c30(a9.c(4288217164L)), new c30(a9.c(4294901887L))), null, ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ) - 500.0f, 0.0f), ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ), 500.0f)), j, j71.o, new gw3(a9.c(2868838527L), ka2.a(0.0f, 0.0f), 12.0f), 33538034);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var3;
                                    }
                                    break;
                                case 6:
                                    if (!z6) {
                                        ac4Var = new ac4(a9.c(4278255462L), j, j71.o, 0L, new gw3(c30.c(0.5f, a9.c(2852192102L)), ka2.a(0.0f, 0.0f), 7.0f), 0, 0L, null, 16769016);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var;
                                    } else {
                                        ac4Var3 = new ac4(new a92(x20.c0(new c30(a9.c(4278255462L)), new c30(a9.c(4288282572L)), new c30(a9.c(4278255462L)), new c30(a9.c(4278216226L)), new c30(a9.c(4278255462L))), null, ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ) - 500.0f, 0.0f), ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ), 500.0f)), j, j71.o, new gw3(a9.c(2852192102L), ka2.a(0.0f, 0.0f), 14.0f), 33538034);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var3;
                                    }
                                    break;
                                default:
                                    if (!z6) {
                                        ac4Var = new ac4(a9.c(4294914867L), j, j71.o, 0L, new gw3(c30.c(0.5f, a9.c(3724489523L)), ka2.a(0.0f, 0.0f), 9.0f), 0, 0L, null, 16769016);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var;
                                    } else {
                                        ac4Var3 = new ac4(new a92(x20.c0(new c30(a9.c(4294914867L)), new c30(a9.c(4294940928L)), new c30(a9.c(4294914867L)), new c30(a9.c(4286513407L)), new c30(a9.c(4278255615L)), new c30(a9.c(4294914867L))), null, ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ) - 500.0f, 0.0f), ka2.a(VipNameText_ciMquBY$lambda$5(am1VarJ), 500.0f)), j, j71.o, new gw3(a9.c(3724489523L), ka2.a(0.0f, 0.0f), 18.0f), 33538034);
                                        j71Var3 = j71Var7;
                                        ac4Var4 = ac4Var3;
                                    }
                                    break;
                            }
                            if (z3 || i < 1) {
                                i17 = i16;
                                e70Var2.Y(-961154739);
                                int i22 = i14 >> 6;
                                xm2Var4 = xm2Var3;
                                hb4.b(str, xm2Var4, 0L, 0L, null, null, 0L, null, null, 0L, i17, false, i15, 0, ac4Var4, e70Var2, (i14 & 14) | (i22 & 112), ((i14 >> 15) & 112) | (i22 & 7168), 55292);
                                e70Var2.r(false);
                            } else {
                                e70Var2.Y(-961693054);
                                ao3 ao3VarA = zn3.a(new ch(4.0f, true, vc.r), x74.u, e70Var2, 54);
                                int i23 = e70Var2.P;
                                h43 h43VarN = e70Var2.n();
                                xm2 xm2VarA = dk2.A(e70Var2, xm2Var3);
                                s60.h.getClass();
                                s70 s70Var = r60.b;
                                e70Var2.c0();
                                if (e70Var2.O) {
                                    e70Var2.m(s70Var);
                                } else {
                                    e70Var2.l0();
                                }
                                rd2.L(e70Var2, r60.e, ao3VarA);
                                rd2.L(e70Var2, r60.d, h43VarN);
                                vc vcVar = r60.f;
                                if (e70Var2.O || !rp1.l(e70Var2.N(), Integer.valueOf(i23))) {
                                    be.p(i23, e70Var2, i23, vcVar);
                                }
                                rd2.L(e70Var2, r60.c, xm2VarA);
                                i17 = i16;
                                hb4.b(str, new LayoutWeightElement(1.0f, false), 0L, 0L, null, null, 0L, null, null, 0L, i17, false, i15, 0, ac4Var4, e70Var2, i14 & 14, ((i14 >> 15) & 112) | ((i14 >> 6) & 7168), 55292);
                                m165BlueVerificationBadgeuFdPcIQ(null, u6.u(dc4.c(j) * 0.78f, 13.0f, 22.0f), false, e70Var2, 0, 5);
                                e70Var2.r(true);
                                e70Var2.r(false);
                                xm2Var4 = xm2Var3;
                            }
                            j71Var6 = j71Var3;
                            e70Var = e70Var2;
                            xm2Var2 = xm2Var4;
                            i18 = i17;
                            i19 = i15;
                            z4 = z6;
                            z5 = z3;
                        }
                        jg3VarV = e70Var.v();
                        if (jg3VarV != null) {
                            jg3VarV.d = new ab1() { // from class: ft0
                                @Override // defpackage.ab1
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DrawerScreensKt.VipNameText_ciMquBY$lambda$7(str, i, j, xm2Var2, j71Var6, i19, i18, z4, z5, i4, i5, (x60) obj, iIntValue);
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i20 |= 12582912;
                    i11 = i20;
                    i12 = i5 & UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    if (i12 != 0) {
                    }
                    if ((i14 & 38347923) == 38347922) {
                        if (i21 == 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i7 == 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i13 == 0) {
                        }
                        am1 am1VarJ2 = qh4.j(qh4.L("vip_name_anim", e70Var2, 0), 0.0f, 2000.0f, d02.y(d02.X(2500, 2, mu0.c), 1, 4), "shimmer_offset", e70Var2, 29112, 0);
                        switch (i) {
                        }
                        if (z3) {
                            i17 = i16;
                            e70Var2.Y(-961154739);
                            int i222 = i14 >> 6;
                            xm2Var4 = xm2Var3;
                            hb4.b(str, xm2Var4, 0L, 0L, null, null, 0L, null, null, 0L, i17, false, i15, 0, ac4Var4, e70Var2, (i14 & 14) | (i222 & 112), ((i14 >> 15) & 112) | (i222 & 7168), 55292);
                            e70Var2.r(false);
                            j71Var6 = j71Var3;
                            e70Var = e70Var2;
                            xm2Var2 = xm2Var4;
                            i18 = i17;
                            i19 = i15;
                            z4 = z6;
                            z5 = z3;
                        }
                    }
                    jg3VarV = e70Var.v();
                    if (jg3VarV != null) {
                    }
                }
                i8 = i2;
                i9 = i5 & 64;
                if (i9 == 0) {
                }
                i10 = i5 & 128;
                if (i10 != 0) {
                }
                i11 = i20;
                i12 = i5 & UserVerificationMethods.USER_VERIFY_HANDPRINT;
                if (i12 != 0) {
                }
                if ((i14 & 38347923) == 38347922) {
                }
                jg3VarV = e70Var.v();
                if (jg3VarV != null) {
                }
            }
            j71Var2 = j71Var;
            i7 = i5 & 32;
            if (i7 != 0) {
            }
            i8 = i2;
            i9 = i5 & 64;
            if (i9 == 0) {
            }
            i10 = i5 & 128;
            if (i10 != 0) {
            }
            i11 = i20;
            i12 = i5 & UserVerificationMethods.USER_VERIFY_HANDPRINT;
            if (i12 != 0) {
            }
            if ((i14 & 38347923) == 38347922) {
            }
            jg3VarV = e70Var.v();
            if (jg3VarV != null) {
            }
        }
        xm2Var2 = xm2Var;
        i6 = i5 & 16;
        if (i6 == 0) {
        }
        j71Var2 = j71Var;
        i7 = i5 & 32;
        if (i7 != 0) {
        }
        i8 = i2;
        i9 = i5 & 64;
        if (i9 == 0) {
        }
        i10 = i5 & 128;
        if (i10 != 0) {
        }
        i11 = i20;
        i12 = i5 & UserVerificationMethods.USER_VERIFY_HANDPRINT;
        if (i12 != 0) {
        }
        if ((i14 & 38347923) == 38347922) {
        }
        jg3VarV = e70Var.v();
        if (jg3VarV != null) {
        }
    }

    private static final float VipNameText_ciMquBY$lambda$5(k24 k24Var) {
        return ((Number) k24Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 VipNameText_ciMquBY$lambda$7(String str, int i, long j, xm2 xm2Var, j71 j71Var, int i2, int i3, boolean z, boolean z2, int i4, int i5, x60 x60Var, int i6) {
        m169VipNameTextciMquBY(str, i, j, xm2Var, j71Var, i2, i3, z, z2, x60Var, ka2.T(i4 | 1), i5);
        return ti4.a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final ik1 getPurchaseCategoryIcon(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1354571749:
                if (str.equals("course")) {
                    return q92.r();
                }
                break;
            case 114003:
                if (str.equals("smm")) {
                    return xd2.l();
                }
                break;
            case 3565976:
                if (str.equals("tool")) {
                    return rp1.B();
                }
                break;
            case 106642798:
                if (str.equals("phone")) {
                    return u6.N();
                }
                break;
            case 849792064:
                if (str.equals("giftcard")) {
                    ik1 ik1Var = fg4.i;
                    if (ik1Var != null) {
                        return ik1Var;
                    }
                    hk1 hk1Var = new hk1("Filled.CardGiftcard", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i = lm4.a;
                    x04 x04Var = new x04(c30.b);
                    sg sgVar = new sg((byte) 0, 3);
                    sgVar.m(20.0f, 6.0f);
                    sgVar.j(-2.18f);
                    sgVar.h(0.11f, -0.31f, 0.18f, -0.65f, 0.18f, -1.0f);
                    sgVar.h(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                    sgVar.h(-1.05f, 0.0f, -1.96f, 0.54f, -2.5f, 1.35f);
                    sgVar.l(-0.5f, 0.67f);
                    sgVar.l(-0.5f, -0.68f);
                    sgVar.g(10.96f, 2.54f, 10.05f, 2.0f, 9.0f, 2.0f);
                    sgVar.g(7.34f, 2.0f, 6.0f, 3.34f, 6.0f, 5.0f);
                    sgVar.h(0.0f, 0.35f, 0.07f, 0.69f, 0.18f, 1.0f);
                    sgVar.k(4.0f, 6.0f);
                    sgVar.h(-1.11f, 0.0f, -1.99f, 0.89f, -1.99f, 2.0f);
                    sgVar.k(2.0f, 19.0f);
                    sgVar.h(0.0f, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
                    sgVar.j(16.0f);
                    sgVar.h(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
                    sgVar.k(22.0f, 8.0f);
                    sgVar.h(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
                    sgVar.f();
                    sgVar.m(15.0f, 4.0f);
                    sgVar.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                    sgVar.p(-0.45f, 1.0f, -1.0f, 1.0f);
                    sgVar.p(-1.0f, -0.45f, -1.0f, -1.0f);
                    sgVar.p(0.45f, -1.0f, 1.0f, -1.0f);
                    sgVar.f();
                    sgVar.m(9.0f, 4.0f);
                    sgVar.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                    sgVar.p(-0.45f, 1.0f, -1.0f, 1.0f);
                    sgVar.p(-1.0f, -0.45f, -1.0f, -1.0f);
                    sgVar.p(0.45f, -1.0f, 1.0f, -1.0f);
                    sgVar.f();
                    sgVar.m(20.0f, 19.0f);
                    sgVar.k(4.0f, 19.0f);
                    sgVar.s(-2.0f);
                    sgVar.j(16.0f);
                    sgVar.s(2.0f);
                    sgVar.f();
                    sgVar.m(20.0f, 14.0f);
                    sgVar.k(4.0f, 14.0f);
                    sgVar.k(4.0f, 8.0f);
                    sgVar.j(5.08f);
                    sgVar.k(7.0f, 10.83f);
                    sgVar.k(8.62f, 12.0f);
                    sgVar.k(11.0f, 8.76f);
                    sgVar.l(1.0f, -1.36f);
                    sgVar.l(1.0f, 1.36f);
                    sgVar.k(15.38f, 12.0f);
                    sgVar.k(17.0f, 10.83f);
                    sgVar.k(14.92f, 8.0f);
                    sgVar.k(20.0f, 8.0f);
                    sgVar.s(6.0f);
                    sgVar.f();
                    hk1.a(hk1Var, sgVar.b, x04Var);
                    ik1 ik1VarB = hk1Var.b();
                    fg4.i = ik1VarB;
                    return ik1VarB;
                }
                break;
            case 1984153269:
                if (str.equals("service")) {
                    return x20.P();
                }
                break;
        }
        ik1 ik1Var2 = q92.e;
        if (ik1Var2 != null) {
            return ik1Var2;
        }
        hk1 hk1Var2 = new hk1("Filled.Storefront", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = lm4.a;
        x04 x04Var2 = new x04(c30.b);
        sg sgVar2 = new sg((byte) 0, 3);
        sgVar2.m(21.9f, 8.89f);
        sgVar2.l(-1.05f, -4.37f);
        sgVar2.h(-0.22f, -0.9f, -1.0f, -1.52f, -1.91f, -1.52f);
        sgVar2.i(5.05f);
        sgVar2.g(4.15f, 3.0f, 3.36f, 3.63f, 3.15f, 4.52f);
        sgVar2.k(2.1f, 8.89f);
        sgVar2.h(-0.24f, 1.02f, -0.02f, 2.06f, 0.62f, 2.88f);
        sgVar2.g(2.8f, 11.88f, 2.91f, 11.96f, 3.0f, 12.06f);
        sgVar2.r(19.0f);
        sgVar2.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        sgVar2.j(14.0f);
        sgVar2.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        sgVar2.s(-6.94f);
        sgVar2.h(0.09f, -0.09f, 0.2f, -0.18f, 0.28f, -0.28f);
        sgVar2.g(21.92f, 10.96f, 22.15f, 9.91f, 21.9f, 8.89f);
        sgVar2.f();
        sgVar2.m(18.91f, 4.99f);
        sgVar2.l(1.05f, 4.37f);
        sgVar2.h(0.1f, 0.42f, 0.01f, 0.84f, -0.25f, 1.17f);
        sgVar2.g(19.57f, 10.71f, 19.27f, 11.0f, 18.77f, 11.0f);
        sgVar2.h(-0.61f, 0.0f, -1.14f, -0.49f, -1.21f, -1.14f);
        sgVar2.k(16.98f, 5.0f);
        sgVar2.k(18.91f, 4.99f);
        sgVar2.f();
        sgVar2.m(13.0f, 5.0f);
        sgVar2.j(1.96f);
        sgVar2.l(0.54f, 4.52f);
        sgVar2.h(0.05f, 0.39f, -0.07f, 0.78f, -0.33f, 1.07f);
        sgVar2.g(14.95f, 10.85f, 14.63f, 11.0f, 14.22f, 11.0f);
        sgVar2.g(13.55f, 11.0f, 13.0f, 10.41f, 13.0f, 9.69f);
        sgVar2.r(5.0f);
        sgVar2.f();
        sgVar2.m(8.49f, 9.52f);
        sgVar2.k(9.04f, 5.0f);
        sgVar2.i(11.0f);
        sgVar2.s(4.69f);
        sgVar2.g(11.0f, 10.41f, 10.45f, 11.0f, 9.71f, 11.0f);
        sgVar2.h(-0.34f, 0.0f, -0.65f, -0.15f, -0.89f, -0.41f);
        sgVar2.g(8.57f, 10.3f, 8.45f, 9.91f, 8.49f, 9.52f);
        sgVar2.f();
        sgVar2.m(4.04f, 9.36f);
        sgVar2.k(5.05f, 5.0f);
        sgVar2.j(1.97f);
        sgVar2.k(6.44f, 9.86f);
        sgVar2.g(6.36f, 10.51f, 5.84f, 11.0f, 5.23f, 11.0f);
        sgVar2.h(-0.49f, 0.0f, -0.8f, -0.29f, -0.93f, -0.47f);
        sgVar2.g(4.03f, 10.21f, 3.94f, 9.78f, 4.04f, 9.36f);
        sgVar2.f();
        sgVar2.m(5.0f, 19.0f);
        sgVar2.s(-6.03f);
        sgVar2.g(5.08f, 12.98f, 5.15f, 13.0f, 5.23f, 13.0f);
        sgVar2.h(0.87f, 0.0f, 1.66f, -0.36f, 2.24f, -0.95f);
        sgVar2.h(0.6f, 0.6f, 1.4f, 0.95f, 2.31f, 0.95f);
        sgVar2.h(0.87f, 0.0f, 1.65f, -0.36f, 2.23f, -0.93f);
        sgVar2.h(0.59f, 0.57f, 1.39f, 0.93f, 2.29f, 0.93f);
        sgVar2.h(0.84f, 0.0f, 1.64f, -0.35f, 2.24f, -0.95f);
        sgVar2.h(0.58f, 0.59f, 1.37f, 0.95f, 2.24f, 0.95f);
        sgVar2.h(0.08f, 0.0f, 0.15f, -0.02f, 0.23f, -0.03f);
        sgVar2.r(19.0f);
        sgVar2.i(5.0f);
        sgVar2.f();
        hk1.a(hk1Var2, sgVar2.b, x04Var2);
        ik1 ik1VarB2 = hk1Var2.b();
        q92.e = ik1VarB2;
        return ik1VarB2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final long getPurchaseCategoryTint(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1354571749:
                if (str.equals("course")) {
                    return a9.c(4289956095L);
                }
                break;
            case 114003:
                if (str.equals("smm")) {
                    return a9.c(4294918273L);
                }
                break;
            case 3565976:
                if (str.equals("tool")) {
                    return a9.c(4294938880L);
                }
                break;
            case 106642798:
                if (str.equals("phone")) {
                    return a9.c(4294956544L);
                }
                break;
            case 849792064:
                if (str.equals("giftcard")) {
                    return a9.c(4294945536L);
                }
                break;
            case 1984153269:
                if (str.equals("service")) {
                    return a9.c(4278249078L);
                }
                break;
        }
        return a9.c(4278248959L);
    }

    public static final List<VipLevelBenefit> getVIP_BENEFITS_GUIDE() {
        return VIP_BENEFITS_GUIDE;
    }

    /* JADX INFO: renamed from: payDashedBorder-4WTKRHQ, reason: not valid java name */
    private static final xm2 m170payDashedBorder4WTKRHQ(xm2 xm2Var, final long j) {
        return androidx.compose.ui.draw.a.a(xm2Var, new ma1() { // from class: dt0
            @Override // defpackage.ma1
            public final Object invoke(Object obj) {
                return DrawerScreensKt.payDashedBorder_4WTKRHQ$lambda$233(j, (qr0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti4 payDashedBorder_4WTKRHQ$lambda$233(long j, qr0 qr0Var) {
        qr0Var.getClass();
        float fI0 = qr0Var.i0(20.0f);
        qr0.B0(qr0Var, j, 0L, 0L, dk2.c(fI0, fI0), new h44(qr0Var.i0(1.5f), 0.0f, 0, 0, new za(new DashPathEffect(new float[]{14.0f, 12.0f}, 0.0f)), 14), 230);
        return ti4.a;
    }
}
