package com.bytedance.android.livesdk.player.model;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ExtraSurfaceParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JS\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\fHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/player/model/ExtraSurfaceParams;", "", "x", "", "y", "width", "hight", "surface", "Landroid/view/Surface;", "surfaceHolder", "Landroid/view/SurfaceHolder;", "cropType", "", "(FFFFLandroid/view/Surface;Landroid/view/SurfaceHolder;I)V", "getCropType", "()I", "getHight", "()F", "getSurface", "()Landroid/view/Surface;", "getSurfaceHolder", "()Landroid/view/SurfaceHolder;", "getWidth", "getX", "getY", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.c.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class ExtraSurfaceParams {

    /* renamed from: a, reason: from toString */
    private final float x;

    /* renamed from: b, reason: from toString */
    private final float y;

    /* renamed from: c, reason: from toString */
    private final float width;

    /* renamed from: d, reason: from toString */
    private final float hight;

    /* renamed from: e, reason: from toString */
    private final Surface surface;

    /* renamed from: f, reason: from toString */
    private final SurfaceHolder surfaceHolder;

    /* renamed from: g, reason: from toString */
    private final int cropType;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ExtraSurfaceParams.class)) {
            return false;
        }
        ExtraSurfaceParams extraSurfaceParams = (ExtraSurfaceParams) ZeusTransformUtils.preCheckCast(other, ExtraSurfaceParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return Float.compare(this.x, extraSurfaceParams.x) == 0 && Float.compare(this.y, extraSurfaceParams.y) == 0 && Float.compare(this.width, extraSurfaceParams.width) == 0 && Float.compare(this.hight, extraSurfaceParams.hight) == 0 && l.a(this.surface, extraSurfaceParams.surface) && l.a(this.surfaceHolder, extraSurfaceParams.surfaceHolder) && this.cropType == extraSurfaceParams.cropType;
    }

    public int hashCode() {
        int floatToIntBits = ((((((Float.floatToIntBits(this.x) * 31) + Float.floatToIntBits(this.y)) * 31) + Float.floatToIntBits(this.width)) * 31) + Float.floatToIntBits(this.hight)) * 31;
        Surface surface = this.surface;
        int hashCode = (floatToIntBits + (surface != null ? surface.hashCode() : 0)) * 31;
        SurfaceHolder surfaceHolder = this.surfaceHolder;
        return ((hashCode + (surfaceHolder != null ? surfaceHolder.hashCode() : 0)) * 31) + this.cropType;
    }

    public String toString() {
        return "ExtraSurfaceParams(x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", hight=" + this.hight + ", surface=" + this.surface + ", surfaceHolder=" + this.surfaceHolder + ", cropType=" + this.cropType + ")";
    }

    public ExtraSurfaceParams(float f, float f2, float f3, float f4, Surface surface, SurfaceHolder surfaceHolder, int i) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.hight = f4;
        this.surface = surface;
        this.surfaceHolder = surfaceHolder2;
        this.cropType = i;
    }

    /* renamed from: a, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* renamed from: b, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* renamed from: c, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* renamed from: d, reason: from getter */
    public final float getHight() {
        return this.hight;
    }

    public /* synthetic */ ExtraSurfaceParams(float f, float f2, float f3, float f4, Surface surface, SurfaceHolder surfaceHolder, int i, int i2, g gVar) {
        this(f, f2, f3, f4, (i2 & 16) != 0 ? (Surface) ZeusTransformUtils.preCheckCast((Object) null, Surface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : surface, (i2 & 32) != 0 ? (SurfaceHolder) ZeusTransformUtils.preCheckCast((Object) null, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 64) != 0 ? 0 : i);
    }

    /* renamed from: e, reason: from getter */
    public final Surface getSurface() {
        return this.surface;
    }

    /* renamed from: f, reason: from getter */
    public final SurfaceHolder getSurfaceHolder() {
        return this.surfaceHolder;
    }

    /* renamed from: g, reason: from getter */
    public final int getCropType() {
        return this.cropType;
    }
}
