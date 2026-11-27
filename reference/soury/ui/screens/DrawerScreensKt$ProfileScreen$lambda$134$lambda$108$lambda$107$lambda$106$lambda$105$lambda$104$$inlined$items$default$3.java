package com.example.ui.screens;

import defpackage.ma1;
import defpackage.u12;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "index", "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class DrawerScreensKt$ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104$$inlined$items$default$3 extends u12 implements ma1 {
    final /* synthetic */ ma1 $contentType;
    final /* synthetic */ List $items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerScreensKt$ProfileScreen$lambda$134$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104$$inlined$items$default$3(ma1 ma1Var, List list) {
        super(1);
        this.$contentType = ma1Var;
        this.$items = list;
    }

    public final Object invoke(int i) {
        return this.$contentType.invoke(this.$items.get(i));
    }

    @Override // defpackage.ma1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }
}
