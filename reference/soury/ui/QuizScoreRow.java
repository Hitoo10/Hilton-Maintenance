package com.example.ui;

import defpackage.dv3;
import defpackage.ev3;
import defpackage.fv3;
import defpackage.h70;
import defpackage.ha2;
import defpackage.hl2;
import defpackage.mz1;
import defpackage.qh0;
import defpackage.wu3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0083\b\u0018\u0000 #2\u00020\u0001:\u0002$#B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\tJ'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0014¨\u0006%"}, d2 = {"Lcom/example/ui/QuizScoreRow;", "", "", "points", "<init>", "(I)V", "seen0", "Lfv3;", "serializationConstructorMarker", "(IILfv3;)V", "self", "Lh70;", "output", "Lwu3;", "serialDesc", "Lti4;", "write$Self$app", "(Lcom/example/ui/QuizScoreRow;Lh70;Lwu3;)V", "write$Self", "component1", "()I", "copy", "(I)Lcom/example/ui/QuizScoreRow;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getPoints", "getPoints$annotations", "()V", "Companion", "$serializer", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
@ev3
final /* data */ class QuizScoreRow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int points;

    public /* synthetic */ QuizScoreRow(int i, int i2, fv3 fv3Var) {
        if ((i & 1) == 0) {
            this.points = 0;
        } else {
            this.points = i2;
        }
    }

    public static /* synthetic */ QuizScoreRow copy$default(QuizScoreRow quizScoreRow, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = quizScoreRow.points;
        }
        return quizScoreRow.copy(i);
    }

    public static final /* synthetic */ void write$Self$app(QuizScoreRow self, h70 output, wu3 serialDesc) {
        if (!output.f(serialDesc) && self.points == 0) {
            return;
        }
        output.s(0, self.points, serialDesc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPoints() {
        return this.points;
    }

    public final QuizScoreRow copy(int points) {
        return new QuizScoreRow(points);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QuizScoreRow) && this.points == ((QuizScoreRow) other).points;
    }

    public final int getPoints() {
        return this.points;
    }

    public int hashCode() {
        return Integer.hashCode(this.points);
    }

    public String toString() {
        return hl2.i(this.points, "QuizScoreRow(points=", ")");
    }

    /* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/example/ui/QuizScoreRow$Companion;", "", "<init>", "()V", "Lmz1;", "Lcom/example/ui/QuizScoreRow;", "serializer", "()Lmz1;", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
    public static final class Companion {
        private Companion() {
        }

        public final mz1 serializer() {
            return QuizScoreRow$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(qh0 qh0Var) {
            this();
        }
    }

    public QuizScoreRow() {
        this(0, 1, (qh0) null);
    }

    public QuizScoreRow(int i) {
        this.points = i;
    }

    @dv3("points")
    public static /* synthetic */ void getPoints$annotations() {
    }

    public /* synthetic */ QuizScoreRow(int i, int i2, qh0 qh0Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
