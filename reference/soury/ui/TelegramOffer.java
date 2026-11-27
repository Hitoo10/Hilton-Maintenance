package com.example.ui;

import com.google.firebase.messaging.Constants;
import defpackage.ha2;
import defpackage.hl2;
import defpackage.rp1;
import defpackage.s00;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\""}, d2 = {"Lcom/example/ui/TelegramOffer;", "", "id", "", "kind", Constants.ScionAnalytics.PARAM_LABEL, "quantity", "", "price", "", "sortOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDI)V", "getId", "()Ljava/lang/String;", "getKind", "getLabel", "getQuantity", "()I", "getPrice", "()D", "getSortOrder", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
public final /* data */ class TelegramOffer {
    public static final int $stable = 0;
    private final String id;
    private final String kind;
    private final String label;
    private final double price;
    private final int quantity;
    private final int sortOrder;

    public TelegramOffer(String str, String str2, String str3, int i, double d, int i2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.id = str;
        this.kind = str2;
        this.label = str3;
        this.quantity = i;
        this.price = d;
        this.sortOrder = i2;
    }

    public static /* synthetic */ TelegramOffer copy$default(TelegramOffer telegramOffer, String str, String str2, String str3, int i, double d, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = telegramOffer.id;
        }
        if ((i3 & 2) != 0) {
            str2 = telegramOffer.kind;
        }
        if ((i3 & 4) != 0) {
            str3 = telegramOffer.label;
        }
        if ((i3 & 8) != 0) {
            i = telegramOffer.quantity;
        }
        if ((i3 & 16) != 0) {
            d = telegramOffer.price;
        }
        if ((i3 & 32) != 0) {
            i2 = telegramOffer.sortOrder;
        }
        int i4 = i2;
        double d2 = d;
        return telegramOffer.copy(str, str2, str3, i, d2, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final TelegramOffer copy(String id, String kind, String label, int quantity, double price, int sortOrder) {
        id.getClass();
        kind.getClass();
        label.getClass();
        return new TelegramOffer(id, kind, label, quantity, price, sortOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelegramOffer)) {
            return false;
        }
        TelegramOffer telegramOffer = (TelegramOffer) other;
        return rp1.l(this.id, telegramOffer.id) && rp1.l(this.kind, telegramOffer.kind) && rp1.l(this.label, telegramOffer.label) && this.quantity == telegramOffer.quantity && Double.compare(this.price, telegramOffer.price) == 0 && this.sortOrder == telegramOffer.sortOrder;
    }

    public final String getId() {
        return this.id;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getLabel() {
        return this.label;
    }

    public final double getPrice() {
        return this.price;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public int hashCode() {
        return Integer.hashCode(this.sortOrder) + hl2.d(this.price, s00.c(this.quantity, hl2.f(hl2.f(this.id.hashCode() * 31, 31, this.kind), 31, this.label), 31), 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.kind;
        String str3 = this.label;
        int i = this.quantity;
        double d = this.price;
        int i2 = this.sortOrder;
        StringBuilder sbQ = s00.q("TelegramOffer(id=", str, ", kind=", str2, ", label=");
        s00.x(sbQ, str3, ", quantity=", i, ", price=");
        sbQ.append(d);
        sbQ.append(", sortOrder=");
        sbQ.append(i2);
        sbQ.append(")");
        return sbQ.toString();
    }
}
