package com.bytedance.android.livesdk.feed.api;

import com.bytedance.android.livesdk.feed.openui.OpenLiveListFactory;
import com.bytedance.android.livesdk.feed.repository.open.OpenDislikeRepository;
import com.bytedance.android.livesdk.feed.repository.open.OpenFeedRepository;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.IDislikeRepository;
import com.bytedance.android.livesdkapi.feed.IOpenFeedRepository;
import com.bytedance.android.livesdkapi.feed.IOpenFeedService;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: OpenFeedService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/feed/api/OpenFeedService;", "Lcom/bytedance/android/livesdkapi/feed/IOpenFeedService;", "()V", "getDislikeRepository", "Lcom/bytedance/android/livesdkapi/feed/IDislikeRepository;", "getFeedRepository", "Lcom/bytedance/android/livesdkapi/feed/IOpenFeedRepository;", "getOpenLiveListFactory", "Lcom/bytedance/android/livesdkapi/feed/open/IOpenLiveListFactory;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.api.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenFeedService implements IOpenFeedService {
    public IOpenFeedRepository getFeedRepository() {
        return (IOpenFeedRepository) ZeusTransformUtils.preCheckCast(new OpenFeedRepository(), IOpenFeedRepository.class, "com.byted.broadcast.lite");
    }

    public IDislikeRepository getDislikeRepository() {
        return (IDislikeRepository) ZeusTransformUtils.preCheckCast(new OpenDislikeRepository(), IDislikeRepository.class, "com.byted.broadcast.lite");
    }

    public IOpenLiveListFactory getOpenLiveListFactory() {
        return (IOpenLiveListFactory) ZeusTransformUtils.preCheckCast(OpenLiveListFactory.a, IOpenLiveListFactory.class, "com.byted.broadcast.lite");
    }
}
