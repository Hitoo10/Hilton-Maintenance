package com.example.ui;

import defpackage.ha2;
import defpackage.hl2;
import defpackage.rp1;
import defpackage.s00;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/example/ui/QuizQuestionUi;", "", "questionId", "", "question", "options", "", "timeLimitSeconds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getQuestionId", "()Ljava/lang/String;", "getQuestion", "getOptions", "()Ljava/util/List;", "getTimeLimitSeconds", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
public final /* data */ class QuizQuestionUi {
    public static final int $stable = 8;
    private final List<String> options;
    private final String question;
    private final String questionId;
    private final int timeLimitSeconds;

    public QuizQuestionUi(String str, String str2, List<String> list, int i) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.questionId = str;
        this.question = str2;
        this.options = list;
        this.timeLimitSeconds = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuizQuestionUi copy$default(QuizQuestionUi quizQuestionUi, String str, String str2, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = quizQuestionUi.questionId;
        }
        if ((i2 & 2) != 0) {
            str2 = quizQuestionUi.question;
        }
        if ((i2 & 4) != 0) {
            list = quizQuestionUi.options;
        }
        if ((i2 & 8) != 0) {
            i = quizQuestionUi.timeLimitSeconds;
        }
        return quizQuestionUi.copy(str, str2, list, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    public final List<String> component3() {
        return this.options;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTimeLimitSeconds() {
        return this.timeLimitSeconds;
    }

    public final QuizQuestionUi copy(String questionId, String question, List<String> options, int timeLimitSeconds) {
        questionId.getClass();
        question.getClass();
        options.getClass();
        return new QuizQuestionUi(questionId, question, options, timeLimitSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuizQuestionUi)) {
            return false;
        }
        QuizQuestionUi quizQuestionUi = (QuizQuestionUi) other;
        return rp1.l(this.questionId, quizQuestionUi.questionId) && rp1.l(this.question, quizQuestionUi.question) && rp1.l(this.options, quizQuestionUi.options) && this.timeLimitSeconds == quizQuestionUi.timeLimitSeconds;
    }

    public final List<String> getOptions() {
        return this.options;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getQuestionId() {
        return this.questionId;
    }

    public final int getTimeLimitSeconds() {
        return this.timeLimitSeconds;
    }

    public int hashCode() {
        return Integer.hashCode(this.timeLimitSeconds) + ((this.options.hashCode() + hl2.f(this.questionId.hashCode() * 31, 31, this.question)) * 31);
    }

    public String toString() {
        String str = this.questionId;
        String str2 = this.question;
        List<String> list = this.options;
        int i = this.timeLimitSeconds;
        StringBuilder sbQ = s00.q("QuizQuestionUi(questionId=", str, ", question=", str2, ", options=");
        sbQ.append(list);
        sbQ.append(", timeLimitSeconds=");
        sbQ.append(i);
        sbQ.append(")");
        return sbQ.toString();
    }
}
