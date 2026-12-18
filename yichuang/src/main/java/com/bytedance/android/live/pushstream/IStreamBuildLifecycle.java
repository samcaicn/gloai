package com.bytedance.android.live.pushstream;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.ss.avframework.livestreamv2.c_.j;
import kotlin.Metadata;

/* compiled from: IStreamBuildLifecycle.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/pushstream/IStreamBuildLifecycle;", "", "onLiveCoreBuild", "", "builder", "Lcom/ss/avframework/livestreamv2/core/LiveCore$Builder;", "onStartCaptureBefore", "liveCore", "Lcom/ss/avframework/livestreamv2/core/LiveCore;", "livepushstream-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IStreamBuildLifecycle {
    void a(j.a aVar);
}
