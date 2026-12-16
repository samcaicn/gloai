package com.bytedance.android.livesdk.player.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: LiveStreamSdkParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/player/model/LiveStreamSdkParams;", "", "()V", "vrInfo", "Lcom/bytedance/android/livesdk/player/model/LiveStreamVrInfo;", "getVrInfo", "()Lcom/bytedance/android/livesdk/player/model/LiveStreamVrInfo;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.c.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveStreamSdkParams {

    @SerializedName("VR")
    private final LiveStreamVrInfo a;

    /* renamed from: a, reason: from getter */
    public final LiveStreamVrInfo getA() {
        return this.a;
    }
}
