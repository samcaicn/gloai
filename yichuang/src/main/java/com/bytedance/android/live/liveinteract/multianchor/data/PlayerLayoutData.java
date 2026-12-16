package com.bytedance.android.live.liveinteract.multianchor.data;

import com.bytedance.android.livesdkapi.model.CropSeiData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PlayerLayoutData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/data/PlayerLayoutData;", "", "width", "", "height", "topMargin", "leftMargin", "gravity", "(IIIII)V", "getGravity", "()I", "getHeight", "getLeftMargin", "getTopMargin", "getWidth", "component1", "component2", "component3", "component4", "component5", "copy", "crop", "cropSeiData", "Lcom/bytedance/android/livesdkapi/model/CropSeiData;", "equals", "", "other", "getCorePlayerLayoutData", "Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "sei", "", "hashCode", "toString", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.b.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class PlayerLayoutData {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final int width;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final int height;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final int topMargin;

    /* renamed from: d, reason: from toString */
    private final int leftMargin;

    /* renamed from: e, reason: from toString */
    private final int gravity;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PlayerLayoutData.class)) {
            return false;
        }
        PlayerLayoutData playerLayoutData = (PlayerLayoutData) ZeusTransformUtils.preCheckCast(other, PlayerLayoutData.class, "com.byted.broadcast.lite");
        return this.width == playerLayoutData.width && this.height == playerLayoutData.height && this.topMargin == playerLayoutData.topMargin && this.leftMargin == playerLayoutData.leftMargin && this.gravity == playerLayoutData.gravity;
    }

    public int hashCode() {
        return (((((((this.width * 31) + this.height) * 31) + this.topMargin) * 31) + this.leftMargin) * 31) + this.gravity;
    }

    public String toString() {
        return "PlayerLayoutData(width=" + this.width + ", height=" + this.height + ", topMargin=" + this.topMargin + ", leftMargin=" + this.leftMargin + ", gravity=" + this.gravity + ")";
    }

    public PlayerLayoutData(int i, int i2, int i3, int i4, int i5) {
        this.width = i;
        this.height = i2;
        this.topMargin = i3;
        this.leftMargin = i4;
        this.gravity = i5;
    }

    /* renamed from: a, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* renamed from: b, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: c, reason: from getter */
    public final int getTopMargin() {
        return this.topMargin;
    }

    /* renamed from: d, reason: from getter */
    public final int getLeftMargin() {
        return this.leftMargin;
    }

    /* renamed from: e, reason: from getter */
    public final int getGravity() {
        return this.gravity;
    }

    public final PlayerLayoutData a(CropSeiData cropSeiData) {
        if (cropSeiData == null) {
            return this;
        }
        return new PlayerLayoutData((int) ((this.width * cropSeiData.cropW) / cropSeiData.strideW), (int) ((this.height * cropSeiData.cropH) / cropSeiData.strideH), ((int) ((this.height * cropSeiData.cropY) / cropSeiData.strideH)) + this.topMargin, ((int) ((this.width * cropSeiData.cropX) / cropSeiData.strideW)) + this.leftMargin, 51);
    }
}
