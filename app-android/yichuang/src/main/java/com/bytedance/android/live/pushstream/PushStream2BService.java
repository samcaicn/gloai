package com.bytedance.android.live.pushstream;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PushStream2BService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/pushstream/PushStream2BService;", "Lcom/bytedance/android/live/pushstream/IStreamToBService;", "()V", "getLiveStream", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "config", "Lcom/bytedance/android/live/pushstream/LiveStreamConfig;", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PushStream2BService implements IStreamToBService {
    @Override // com.bytedance.android.live.pushstream.IStreamToBService
    public b a(h hVar) {
        l.d(hVar, "config");
        return (b) ZeusTransformUtils.preCheckCast(new TTSDKLiveStream(hVar), b.class, "com.byted.broadcast.lite");
    }
}
