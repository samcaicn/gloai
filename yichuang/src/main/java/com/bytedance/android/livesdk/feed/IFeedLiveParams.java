package com.bytedance.android.livesdk.feed;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import kotlin.Metadata;

/* compiled from: IFeedLiveParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\nH&J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/feed/IFeedLiveParams;", "", "getCurrentItemTab", "Lcom/bytedance/android/livesdk/feed/model/ItemTab;", "getDrawFeedUrl", "", "getDrawerPage", "getEnterFromMerge", "getEnterMethod", "getFeedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "getLiveConfig", "Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IFeedLiveParams {
    com.bytedance.android.livesdk.feed.k_.f d();

    FeedType g();

    LiveCoverConfig h();

    String i();

    String j();

    String k();

    String l();
}
