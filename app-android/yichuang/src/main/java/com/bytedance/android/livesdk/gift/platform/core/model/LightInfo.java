package com.bytedance.android.livesdk.gift.platform.core.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PrivilegeEntranceInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\n\u001a\u00020\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/model/LightInfo;", "", "isOn", "", "image", "Lcom/bytedance/android/live/base/model/ImageModel;", "(ZLcom/bytedance/android/live/base/model/ImageModel;)V", "getImage", "()Lcom/bytedance/android/live/base/model/ImageModel;", "()Z", "canShowWebp", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.c.e, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LightInfo {

    /* renamed from: a, reason: from toString */
    @SerializedName("is_on")
    private final boolean isOn;

    /* renamed from: b, reason: from toString */
    @SerializedName("image")
    private final ImageModel image;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LightInfo() {
        /*
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 3
            r3.<init>(r0, r1, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.model.LightInfo.<init>():void");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LightInfo.class)) {
            return false;
        }
        LightInfo lightInfo = (LightInfo) ZeusTransformUtils.preCheckCast(other, LightInfo.class, "com.byted.broadcast.lite");
        return this.isOn == lightInfo.isOn && l.a(this.image, lightInfo.image);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.isOn;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ImageModel imageModel = this.image;
        return i + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public String toString() {
        return "LightInfo(isOn=" + this.isOn + ", image=" + this.image + ")";
    }

    public LightInfo(boolean z, ImageModel imageModel) {
        this.isOn = z;
        this.image = imageModel;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsOn() {
        return this.isOn;
    }

    public /* synthetic */ LightInfo(boolean z, ImageModel imageModel, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite") : imageModel);
    }

    /* renamed from: c, reason: from getter */
    public final ImageModel getImage() {
        return this.image;
    }

    public final boolean a() {
        ImageModel imageModel = this.image;
        return (imageModel == null || imageModel.getUrls() == null || this.image.getUrls().size() <= 0) ? false : true;
    }
}
