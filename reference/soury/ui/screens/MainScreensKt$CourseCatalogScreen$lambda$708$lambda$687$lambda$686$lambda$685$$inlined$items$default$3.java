package com.example.ui.screens;

import defpackage.ab1;
import defpackage.lf1;
import defpackage.t32;
import defpackage.u12;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lt32;", "", "it", "Llf1;", "invoke-_-orMbw", "(Lt32;I)J", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class MainScreensKt$CourseCatalogScreen$lambda$708$lambda$687$lambda$686$lambda$685$$inlined$items$default$3 extends u12 implements ab1 {
    final /* synthetic */ List $items;
    final /* synthetic */ ab1 $span;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainScreensKt$CourseCatalogScreen$lambda$708$lambda$687$lambda$686$lambda$685$$inlined$items$default$3(ab1 ab1Var, List list) {
        super(2);
        this.$span = ab1Var;
        this.$items = list;
    }

    @Override // defpackage.ab1
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new lf1(m197invoke_orMbw((t32) obj, ((Number) obj2).intValue()));
    }

    /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
    public final long m197invoke_orMbw(t32 t32Var, int i) {
        return ((lf1) this.$span.invoke(t32Var, this.$items.get(i))).a;
    }
}
