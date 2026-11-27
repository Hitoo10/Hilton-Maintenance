package com.example.ui;

import defpackage.bd2;
import defpackage.be;
import defpackage.dv3;
import defpackage.ev3;
import defpackage.fv3;
import defpackage.h70;
import defpackage.ha2;
import defpackage.mz1;
import defpackage.qh0;
import defpackage.rp1;
import defpackage.wu3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0083\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0016R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010!\u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\u0016¨\u0006)"}, d2 = {"Lcom/example/ui/SupabaseServiceCoverRow;", "", "", "categoryId", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfv3;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lfv3;)V", "self", "Lh70;", "output", "Lwu3;", "serialDesc", "Lti4;", "write$Self$app", "(Lcom/example/ui/SupabaseServiceCoverRow;Lh70;Lwu3;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/example/ui/SupabaseServiceCoverRow;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCategoryId", "getCategoryId$annotations", "()V", "getImageUrl", "getImageUrl$annotations", "Companion", "$serializer", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
@ev3
final /* data */ class SupabaseServiceCoverRow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String categoryId;
    private final String imageUrl;

    public /* synthetic */ SupabaseServiceCoverRow(int i, String str, String str2, fv3 fv3Var) {
        if (3 != (i & 3)) {
            bd2.G(i, 3, SupabaseServiceCoverRow$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.categoryId = str;
        this.imageUrl = str2;
    }

    public static /* synthetic */ SupabaseServiceCoverRow copy$default(SupabaseServiceCoverRow supabaseServiceCoverRow, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = supabaseServiceCoverRow.categoryId;
        }
        if ((i & 2) != 0) {
            str2 = supabaseServiceCoverRow.imageUrl;
        }
        return supabaseServiceCoverRow.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$app(SupabaseServiceCoverRow self, h70 output, wu3 serialDesc) {
        output.u(serialDesc, 0, self.categoryId);
        output.u(serialDesc, 1, self.imageUrl);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final SupabaseServiceCoverRow copy(String categoryId, String imageUrl) {
        categoryId.getClass();
        imageUrl.getClass();
        return new SupabaseServiceCoverRow(categoryId, imageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupabaseServiceCoverRow)) {
            return false;
        }
        SupabaseServiceCoverRow supabaseServiceCoverRow = (SupabaseServiceCoverRow) other;
        return rp1.l(this.categoryId, supabaseServiceCoverRow.categoryId) && rp1.l(this.imageUrl, supabaseServiceCoverRow.imageUrl);
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public int hashCode() {
        return this.imageUrl.hashCode() + (this.categoryId.hashCode() * 31);
    }

    public String toString() {
        return be.l("SupabaseServiceCoverRow(categoryId=", this.categoryId, ", imageUrl=", this.imageUrl, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/example/ui/SupabaseServiceCoverRow$Companion;", "", "<init>", "()V", "Lmz1;", "Lcom/example/ui/SupabaseServiceCoverRow;", "serializer", "()Lmz1;", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
    public static final class Companion {
        private Companion() {
        }

        public final mz1 serializer() {
            return SupabaseServiceCoverRow$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(qh0 qh0Var) {
            this();
        }
    }

    @dv3("category_id")
    public static /* synthetic */ void getCategoryId$annotations() {
    }

    @dv3("image_url")
    public static /* synthetic */ void getImageUrl$annotations() {
    }

    public SupabaseServiceCoverRow(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.categoryId = str;
        this.imageUrl = str2;
    }
}
