package com.example.ui.screens;

import defpackage.ha2;
import defpackage.hl2;
import defpackage.rp1;
import defpackage.s00;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/example/ui/screens/InstagramServiceOption;", "", ContentDisposition.Parameters.Name, "", "id", "pricePer1000", "", "emoji", "details", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getId", "getPricePer1000", "()D", "getEmoji", "getDetails", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
public final /* data */ class InstagramServiceOption {
    public static final int $stable = 0;
    private final String details;
    private final String emoji;
    private final String id;
    private final String name;
    private final double pricePer1000;

    public InstagramServiceOption(String str, String str2, double d, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.name = str;
        this.id = str2;
        this.pricePer1000 = d;
        this.emoji = str3;
        this.details = str4;
    }

    public static /* synthetic */ InstagramServiceOption copy$default(InstagramServiceOption instagramServiceOption, String str, String str2, double d, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instagramServiceOption.name;
        }
        if ((i & 2) != 0) {
            str2 = instagramServiceOption.id;
        }
        if ((i & 4) != 0) {
            d = instagramServiceOption.pricePer1000;
        }
        if ((i & 8) != 0) {
            str3 = instagramServiceOption.emoji;
        }
        if ((i & 16) != 0) {
            str4 = instagramServiceOption.details;
        }
        double d2 = d;
        return instagramServiceOption.copy(str, str2, d2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getPricePer1000() {
        return this.pricePer1000;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDetails() {
        return this.details;
    }

    public final InstagramServiceOption copy(String name, String id, double pricePer1000, String emoji, String details) {
        name.getClass();
        id.getClass();
        emoji.getClass();
        details.getClass();
        return new InstagramServiceOption(name, id, pricePer1000, emoji, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstagramServiceOption)) {
            return false;
        }
        InstagramServiceOption instagramServiceOption = (InstagramServiceOption) other;
        return rp1.l(this.name, instagramServiceOption.name) && rp1.l(this.id, instagramServiceOption.id) && Double.compare(this.pricePer1000, instagramServiceOption.pricePer1000) == 0 && rp1.l(this.emoji, instagramServiceOption.emoji) && rp1.l(this.details, instagramServiceOption.details);
    }

    public final String getDetails() {
        return this.details;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final double getPricePer1000() {
        return this.pricePer1000;
    }

    public int hashCode() {
        return this.details.hashCode() + hl2.f(hl2.d(this.pricePer1000, hl2.f(this.name.hashCode() * 31, 31, this.id), 31), 31, this.emoji);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.id;
        double d = this.pricePer1000;
        String str3 = this.emoji;
        String str4 = this.details;
        StringBuilder sbQ = s00.q("InstagramServiceOption(name=", str, ", id=", str2, ", pricePer1000=");
        sbQ.append(d);
        sbQ.append(", emoji=");
        sbQ.append(str3);
        return hl2.p(sbQ, ", details=", str4, ")");
    }
}
