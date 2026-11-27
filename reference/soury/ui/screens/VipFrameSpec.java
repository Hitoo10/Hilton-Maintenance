package com.example.ui.screens;

import defpackage.ha2;
import defpackage.s00;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-76ee38f7cd3702c03ca2bee960bc24a73d90eb2c54954bef5a3cb28ab72936bb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/example/ui/screens/VipFrameSpec;", "", "res", "", "hole", "", "scale", "<init>", "(IFF)V", "getRes", "()I", "getHole", "()F", "getScale", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = ha2.i)
final /* data */ class VipFrameSpec {
    private final float hole;
    private final int res;
    private final float scale;

    public VipFrameSpec(int i, float f, float f2) {
        this.res = i;
        this.hole = f;
        this.scale = f2;
    }

    public static /* synthetic */ VipFrameSpec copy$default(VipFrameSpec vipFrameSpec, int i, float f, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = vipFrameSpec.res;
        }
        if ((i2 & 2) != 0) {
            f = vipFrameSpec.hole;
        }
        if ((i2 & 4) != 0) {
            f2 = vipFrameSpec.scale;
        }
        return vipFrameSpec.copy(i, f, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRes() {
        return this.res;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getHole() {
        return this.hole;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    public final VipFrameSpec copy(int res, float hole, float scale) {
        return new VipFrameSpec(res, hole, scale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipFrameSpec)) {
            return false;
        }
        VipFrameSpec vipFrameSpec = (VipFrameSpec) other;
        return this.res == vipFrameSpec.res && Float.compare(this.hole, vipFrameSpec.hole) == 0 && Float.compare(this.scale, vipFrameSpec.scale) == 0;
    }

    public final float getHole() {
        return this.hole;
    }

    public final int getRes() {
        return this.res;
    }

    public final float getScale() {
        return this.scale;
    }

    public int hashCode() {
        return Float.hashCode(this.scale) + s00.b(this.hole, Integer.hashCode(this.res) * 31, 31);
    }

    public String toString() {
        return "VipFrameSpec(res=" + this.res + ", hole=" + this.hole + ", scale=" + this.scale + ")";
    }
}
