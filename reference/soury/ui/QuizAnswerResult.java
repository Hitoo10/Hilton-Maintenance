package com.example.ui;

import defpackage.ha2;
import defpackage.rp1;
import defpackage.s00;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/example/ui/QuizAnswerResult;", "", "result", "", "points", "", "correctIndex", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "getResult", "()Ljava/lang/String;", "getPoints", "()I", "getCorrectIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;ILjava/lang/Integer;)Lcom/example/ui/QuizAnswerResult;", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
public final /* data */ class QuizAnswerResult {
    public static final int $stable = 0;
    private final Integer correctIndex;
    private final int points;
    private final String result;

    public QuizAnswerResult(String str, int i, Integer num) {
        str.getClass();
        this.result = str;
        this.points = i;
        this.correctIndex = num;
    }

    public static /* synthetic */ QuizAnswerResult copy$default(QuizAnswerResult quizAnswerResult, String str, int i, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = quizAnswerResult.result;
        }
        if ((i2 & 2) != 0) {
            i = quizAnswerResult.points;
        }
        if ((i2 & 4) != 0) {
            num = quizAnswerResult.correctIndex;
        }
        return quizAnswerResult.copy(str, i, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPoints() {
        return this.points;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCorrectIndex() {
        return this.correctIndex;
    }

    public final QuizAnswerResult copy(String result, int points, Integer correctIndex) {
        result.getClass();
        return new QuizAnswerResult(result, points, correctIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuizAnswerResult)) {
            return false;
        }
        QuizAnswerResult quizAnswerResult = (QuizAnswerResult) other;
        return rp1.l(this.result, quizAnswerResult.result) && this.points == quizAnswerResult.points && rp1.l(this.correctIndex, quizAnswerResult.correctIndex);
    }

    public final Integer getCorrectIndex() {
        return this.correctIndex;
    }

    public final int getPoints() {
        return this.points;
    }

    public final String getResult() {
        return this.result;
    }

    public int hashCode() {
        int iC = s00.c(this.points, this.result.hashCode() * 31, 31);
        Integer num = this.correctIndex;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "QuizAnswerResult(result=" + this.result + ", points=" + this.points + ", correctIndex=" + this.correctIndex + ")";
    }
}
