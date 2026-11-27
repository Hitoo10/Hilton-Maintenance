package com.example.ui.screens;

import defpackage.be;
import defpackage.c30;
import defpackage.ci4;
import defpackage.ha2;
import defpackage.hl2;
import defpackage.qh0;
import defpackage.rp1;
import defpackage.s00;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0011¨\u0006%"}, d2 = {"Lcom/example/ui/screens/SubService;", "", "", "id", LinkHeader.Parameters.Title, "description", "emoji", "Lc30;", "accentColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLqh0;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5-0d7_KjU", "()J", "component5", "copy-xwkQ0AY", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/example/ui/screens/SubService;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitle", "getDescription", "getEmoji", "J", "getAccentColor-0d7_KjU", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
public final /* data */ class SubService {
    public static final int $stable = 0;
    private final long accentColor;
    private final String description;
    private final String emoji;
    private final String id;
    private final String title;

    private SubService(String str, String str2, String str3, String str4, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.id = str;
        this.title = str2;
        this.description = str3;
        this.emoji = str4;
        this.accentColor = j;
    }

    /* JADX INFO: renamed from: copy-xwkQ0AY$default, reason: not valid java name */
    public static /* synthetic */ SubService m216copyxwkQ0AY$default(SubService subService, String str, String str2, String str3, String str4, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subService.id;
        }
        if ((i & 2) != 0) {
            str2 = subService.title;
        }
        if ((i & 4) != 0) {
            str3 = subService.description;
        }
        if ((i & 8) != 0) {
            str4 = subService.emoji;
        }
        if ((i & 16) != 0) {
            j = subService.accentColor;
        }
        long j2 = j;
        return subService.m218copyxwkQ0AY(str, str2, str3, str4, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccentColor() {
        return this.accentColor;
    }

    /* JADX INFO: renamed from: copy-xwkQ0AY, reason: not valid java name */
    public final SubService m218copyxwkQ0AY(String id, String title, String description, String emoji, long accentColor) {
        id.getClass();
        title.getClass();
        description.getClass();
        emoji.getClass();
        return new SubService(id, title, description, emoji, accentColor, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubService)) {
            return false;
        }
        SubService subService = (SubService) other;
        if (!rp1.l(this.id, subService.id) || !rp1.l(this.title, subService.title) || !rp1.l(this.description, subService.description) || !rp1.l(this.emoji, subService.emoji)) {
            return false;
        }
        long j = this.accentColor;
        long j2 = subService.accentColor;
        int i = c30.k;
        return ci4.a(j, j2);
    }

    /* JADX INFO: renamed from: getAccentColor-0d7_KjU, reason: not valid java name */
    public final long m219getAccentColor0d7_KjU() {
        return this.accentColor;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iF = hl2.f(hl2.f(hl2.f(this.id.hashCode() * 31, 31, this.title), 31, this.description), 31, this.emoji);
        long j = this.accentColor;
        int i = c30.k;
        return Long.hashCode(j) + iF;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.emoji;
        String strI = c30.i(this.accentColor);
        StringBuilder sbQ = s00.q("SubService(id=", str, ", title=", str2, ", description=");
        be.w(sbQ, str3, ", emoji=", str4, ", accentColor=");
        return s00.n(sbQ, strI, ")");
    }

    public /* synthetic */ SubService(String str, String str2, String str3, String str4, long j, qh0 qh0Var) {
        this(str, str2, str3, str4, j);
    }
}
