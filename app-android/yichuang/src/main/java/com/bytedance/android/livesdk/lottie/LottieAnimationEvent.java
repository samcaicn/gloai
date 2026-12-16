package com.bytedance.android.livesdk.lottie;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LottieAnimationEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/lottie/LottieAnimationEvent;", "", "assetId", "", "autoFinish", "", "callback", "Lcom/bytedance/android/livesdk/lottie/ILottieAnimationCallback;", "(JZLcom/bytedance/android/livesdk/lottie/ILottieAnimationCallback;)V", "getAssetId", "()J", "getAutoFinish", "()Z", "getCallback", "()Lcom/bytedance/android/livesdk/lottie/ILottieAnimationCallback;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.lottie.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LottieAnimationEvent {

    /* renamed from: a, reason: from toString */
    private final long assetId;

    /* renamed from: b, reason: from toString */
    private final boolean autoFinish;

    /* renamed from: c, reason: from toString */
    private final ILottieAnimationCallback callback;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LottieAnimationEvent.class)) {
            return false;
        }
        LottieAnimationEvent lottieAnimationEvent = (LottieAnimationEvent) ZeusTransformUtils.preCheckCast(other, LottieAnimationEvent.class, "com.byted.broadcast.lite");
        return this.assetId == lottieAnimationEvent.assetId && this.autoFinish == lottieAnimationEvent.autoFinish && l.a(this.callback, lottieAnimationEvent.callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = hashCode.hashCode(this.assetId) * 31;
        boolean z = this.autoFinish;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        ILottieAnimationCallback iLottieAnimationCallback = this.callback;
        return i2 + (iLottieAnimationCallback != null ? iLottieAnimationCallback.hashCode() : 0);
    }

    public String toString() {
        return "LottieAnimationEvent(assetId=" + this.assetId + ", autoFinish=" + this.autoFinish + ", callback=" + this.callback + ")";
    }

    public LottieAnimationEvent(long j, boolean z, ILottieAnimationCallback iLottieAnimationCallback) {
        ILottieAnimationCallback iLottieAnimationCallback2 = (ILottieAnimationCallback) ZeusTransformUtils.wrapperContextForParams(iLottieAnimationCallback, ILottieAnimationCallback.class, "com.byted.broadcast.lite");
        l.d(iLottieAnimationCallback2, "callback");
        this.assetId = j;
        this.autoFinish = z;
        this.callback = iLottieAnimationCallback2;
    }

    /* renamed from: a, reason: from getter */
    public final long getAssetId() {
        return this.assetId;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getAutoFinish() {
        return this.autoFinish;
    }

    /* renamed from: c, reason: from getter */
    public final ILottieAnimationCallback getCallback() {
        return this.callback;
    }
}
