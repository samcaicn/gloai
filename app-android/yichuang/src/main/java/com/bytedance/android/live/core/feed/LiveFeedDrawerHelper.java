package com.bytedance.android.live.core.feed;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.feed.LiveFeedUrlDrawerConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedDrawerHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\\LiveFeedDrawerHelper\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\\LiveFeedDrawerHelper\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\\LiveFeedDrawerHelper\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\\LiveFeedDrawerHelper\u0010\u0005\u001a\u0004\u0018\u00010\u00062\\LiveFeedDrawerHelper\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\\LiveFeedDrawerHelper\u001a\u00020\u00062\\LiveFeedDrawerHelper\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/core/feed/LiveFeedDrawerHelper;", "", "()V", "canShowMoreEntrance", "", "enterFromMerge", "", "enterMethod", "getLiveFeedUrlDrawer", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.feed.LiveFeedDrawerHelper, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveFeedDrawerHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveFeedDrawerHelper f3360a = new LiveFeedDrawerHelper();

    private LiveFeedDrawerHelper() {
    }

    @JvmStatic
    public static final String a(String str) {
        String str2;
        if (LiveFeedDynamicHelperV2.a() && LiveFeedDynamicHelperV2.a(str, "", LiveFeedType.DRAWER).getLiveFeedUrl() != null) {
            String liveFeedUrl = LiveFeedDynamicHelperV2.a(str, "", LiveFeedType.DRAWER).getLiveFeedUrl();
            if (liveFeedUrl == null) {
                l.a();
            }
            return liveFeedUrl;
        }
        if (l.a(str, "live_merge_task")) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_FEED_DRAWER;
            l.LiveFeedDrawerHelper(settingKey, "LiveConfigSettingKeys.LIVE_FEED_DRAWER");
            LiveFeedUrlDrawerConfig liveFeedUrlDrawerConfig = (LiveFeedUrlDrawerConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveFeedUrlDrawerConfig.class, "com.byted.broadcast.lite");
            if (liveFeedUrlDrawerConfig != null) {
                liveFeedUrlDrawerConfig.getDrawerHotTask();
            }
        }
        SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_FEED_DRAWER;
        l.LiveFeedDrawerHelper(settingKey2, "LiveConfigSettingKeys.LIVE_FEED_DRAWER");
        LiveFeedUrlDrawerConfig liveFeedUrlDrawerConfig2 = (LiveFeedUrlDrawerConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), LiveFeedUrlDrawerConfig.class, "com.byted.broadcast.lite");
        if (liveFeedUrlDrawerConfig2 == null || (str2 = liveFeedUrlDrawerConfig2.getDrawerHot()) == null) {
            str2 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=161001";
        }
        LiveFeedDynamicHelperV2.f3361a.a(str, "", LiveFeedType.DRAWER, str2, true);
        return str2;
    }

    @JvmStatic
    public static final boolean a(String str, String str2) {
        if (LiveFeedDynamicHelperV2.a()) {
            return LiveFeedDynamicHelperV2.a(str, str2, LiveFeedType.INNER_FLOW).getCanDraw();
        }
        return true;
    }
}
