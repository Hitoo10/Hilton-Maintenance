package com.example.ui.screens;

import defpackage.bx0;
import defpackage.ha2;
import defpackage.iy;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/example/ui/screens/QuizStage;", "", "<init>", "(Ljava/lang/String;I)V", "CATEGORY_SELECTION", "QUESTION", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
public final class QuizStage {
    private static final /* synthetic */ bx0 $ENTRIES;
    private static final /* synthetic */ QuizStage[] $VALUES;
    public static final QuizStage CATEGORY_SELECTION = new QuizStage("CATEGORY_SELECTION", 0);
    public static final QuizStage QUESTION = new QuizStage("QUESTION", 1);

    private static final /* synthetic */ QuizStage[] $values() {
        return new QuizStage[]{CATEGORY_SELECTION, QUESTION};
    }

    static {
        QuizStage[] quizStageArr$values = $values();
        $VALUES = quizStageArr$values;
        $ENTRIES = iy.t(quizStageArr$values);
    }

    private QuizStage(String str, int i) {
    }

    public static bx0 getEntries() {
        return $ENTRIES;
    }

    public static QuizStage valueOf(String str) {
        return (QuizStage) Enum.valueOf(QuizStage.class, str);
    }

    public static QuizStage[] values() {
        return (QuizStage[]) $VALUES.clone();
    }
}
