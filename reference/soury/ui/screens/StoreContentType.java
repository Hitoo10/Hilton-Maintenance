package com.example.ui.screens;

import defpackage.bx0;
import defpackage.ha2;
import defpackage.iy;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/example/ui/screens/StoreContentType;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE", "TEXT", "LINK", "FILE_PY", "FILE_APK", "FILE_ZIP", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
public final class StoreContentType {
    private static final /* synthetic */ bx0 $ENTRIES;
    private static final /* synthetic */ StoreContentType[] $VALUES;
    public static final StoreContentType IMAGE = new StoreContentType("IMAGE", 0);
    public static final StoreContentType TEXT = new StoreContentType("TEXT", 1);
    public static final StoreContentType LINK = new StoreContentType("LINK", 2);
    public static final StoreContentType FILE_PY = new StoreContentType("FILE_PY", 3);
    public static final StoreContentType FILE_APK = new StoreContentType("FILE_APK", 4);
    public static final StoreContentType FILE_ZIP = new StoreContentType("FILE_ZIP", 5);

    private static final /* synthetic */ StoreContentType[] $values() {
        return new StoreContentType[]{IMAGE, TEXT, LINK, FILE_PY, FILE_APK, FILE_ZIP};
    }

    static {
        StoreContentType[] storeContentTypeArr$values = $values();
        $VALUES = storeContentTypeArr$values;
        $ENTRIES = iy.t(storeContentTypeArr$values);
    }

    private StoreContentType(String str, int i) {
    }

    public static bx0 getEntries() {
        return $ENTRIES;
    }

    public static StoreContentType valueOf(String str) {
        return (StoreContentType) Enum.valueOf(StoreContentType.class, str);
    }

    public static StoreContentType[] values() {
        return (StoreContentType[]) $VALUES.clone();
    }
}
