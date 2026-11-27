package com.example.ui;

import defpackage.ai;
import defpackage.h32;
import defpackage.ha2;
import defpackage.n2;
import defpackage.p74;
import defpackage.z34;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001a!\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0006\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u001b\u0010\u0010\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0011"}, d2 = {"", "serviceName", "", "serviceId", "classifySmmPlatform", "(Ljava/lang/String;J)Ljava/lang/String;", "WORKER_BASE_URL", "Ljava/lang/String;", "Lokhttp3/OkHttpClient;", "sharedHttpClient$delegate", "Lh32;", "getSharedHttpClient", "()Lokhttp3/OkHttpClient;", "sharedHttpClient", "numbersHttpClient$delegate", "getNumbersHttpClient", "numbersHttpClient", "app"}, k = 2, mv = {2, 2, 0}, xi = ha2.i)
public final class AppViewModelKt {
    public static final String WORKER_BASE_URL = "https://alsourimaak-supabase.blak9055.workers.dev";
    private static final h32 sharedHttpClient$delegate = new p74(new n2(5));
    private static final h32 numbersHttpClient$delegate = new p74(new n2(6));

    /* JADX INFO: Access modifiers changed from: private */
    public static final String classifySmmPlatform(String str, long j) {
        String str2 = "telegram";
        if (!ai.B0(new Long[]{762L, 763L, 764L, 765L, 767L, 768L}).contains(Long.valueOf(j))) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (z34.S(lowerCase, "تيك توك", false) || z34.S(lowerCase, "تيكتوك", false) || z34.S(lowerCase, "tiktok", false)) {
                return "tiktok";
            }
            if (!z34.S(lowerCase, "تيليجرام", false) && !z34.S(lowerCase, "تلجرام", false) && !z34.S(lowerCase, "تيلجرام", false) && !z34.S(lowerCase, "telegram", false)) {
                str2 = "facebook";
                if (!z34.S(lowerCase, "فيسبوك", false) && !z34.S(lowerCase, "فيس بوك", false) && !z34.S(lowerCase, "facebook", false)) {
                    str2 = "whatsapp";
                    if (!z34.S(lowerCase, "واتساب", false) && !z34.S(lowerCase, "واتس اب", false) && !z34.S(lowerCase, "whatsapp", false)) {
                        str2 = "youtube";
                        if (!z34.S(lowerCase, "يوتيوب", false) && !z34.S(lowerCase, "youtube", false)) {
                            str2 = "snapchat";
                            if (!z34.S(lowerCase, "سناب شات", false) && !z34.S(lowerCase, "سناب", false) && !z34.S(lowerCase, "snapchat", false)) {
                                str2 = "instagram";
                                if (!z34.S(lowerCase, "انستغرام", false) && !z34.S(lowerCase, "إنستغرام", false) && !z34.S(lowerCase, "انستقرام", false) && !z34.S(lowerCase, "instagram", false) && (z34.S(lowerCase, "تويتر", false) || z34.S(lowerCase, "twitter", false))) {
                                    return null;
                                }
                            }
                        }
                    }
                }
            }
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient getNumbersHttpClient() {
        return (OkHttpClient) numbersHttpClient$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient getSharedHttpClient() {
        return (OkHttpClient) sharedHttpClient$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient numbersHttpClient_delegate$lambda$1() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builder.connectTimeout(30L, timeUnit).readTimeout(70L, timeUnit).writeTimeout(30L, timeUnit).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient sharedHttpClient_delegate$lambda$0() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builder.connectTimeout(15L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).build();
    }
}
