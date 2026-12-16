package com.bytedance.android.live.core.feed;

import androidx.core.os.EnvironmentCompat;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.feed.LiveFeedUrlLiveMergeClickConfig;
import com.bytedance.android.livesdk.config.feed.LiveFeedUrlNoOutflowDrawConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedInnerFlowHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007J&\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/core/feed/LiveFeedInnerFlowHelper;", "", "()V", "getInnerFlowFeedUrlFromEnterFromMerge", "", "enterFromMerge", "enterMethod", "getLiveFeedUrlDraw", "feedUrl", "isUniqueApp", "", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.feed.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveFeedInnerFlowHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveFeedInnerFlowHelper f3363a = new LiveFeedInnerFlowHelper();

    private LiveFeedInnerFlowHelper() {
    }

    private final boolean a() {
        int appId = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appId();
        return appId == 247160 || appId == 196730 || appId == 6822;
    }

    @JvmStatic
    public static final String a(String str, String str2, String str3) {
        if (f3363a.a()) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_FEED_UNIQUE_DRAW;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_FEED_UNIQUE_DRAW");
            String str4 = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
            LiveFeedDynamicHelperV2.f3361a.a(str2, str3, LiveFeedType.INNER_FLOW, str4, true);
            l.b(str4, "liveFeedUrl");
            return str4;
        }
        if (l.a("homepage_hot", str2)) {
            SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_FEED_HOMEPAGE_HOT_DRAW;
            l.b(settingKey2, "LiveConfigSettingKeys.LIVE_FEED_HOMEPAGE_HOT_DRAW");
            String str5 = (String) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), String.class, "com.byted.broadcast.lite");
            if (str5 == null) {
                str5 = "https://webcast-open.douyin.com/webcast/openapi/feed/?is_draw=1&channel_id=160002";
            }
            LiveFeedDynamicHelperV2.f3361a.a(str2, str3, LiveFeedType.INNER_FLOW, str5, true);
            return str5;
        }
        if (str != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                LiveFeedDynamicHelperV2.f3361a.a(str2, str3, LiveFeedType.INNER_FLOW, str, true);
                return str;
            }
        }
        if (l.a(str3, "top_portrait")) {
            SettingKey settingKey3 = LiveConfigSettingKeys.LIVE_FEED_TOP_PORTRAINT_CLICK;
            l.b(settingKey3, "LiveConfigSettingKeys.LI…_FEED_TOP_PORTRAINT_CLICK");
            String str6 = (String) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), String.class, "com.byted.broadcast.lite");
            if (str6 == null) {
                str6 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=160007&hidden_banner=1&content_type=1";
            }
            LiveFeedDynamicHelperV2.f3361a.a(str2 != null ? str2 : "", str3, LiveFeedType.INNER_FLOW, str6, true);
            return str6;
        }
        if (str2 != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                return a(str2, str3);
            }
        }
        LiveFeedDynamicHelperV2.f3361a.a(str2 != null ? str2 : "", str3 != null ? str3 : "", LiveFeedType.INNER_FLOW, "https://webcast-open.douyin.com/webcast/openapi/feed/?is_draw=1&channel_id=999999", false);
        return "https://webcast-open.douyin.com/webcast/openapi/feed/?is_draw=1&channel_id=999999";
    }

    @JvmStatic
    public static final String a(String str, String str2) {
        String str3;
        String str4;
        String str5;
        l.d(str, "enterFromMerge");
        if (f3363a.a()) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_FEED_UNIQUE_DRAW;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_FEED_UNIQUE_DRAW");
            String str6 = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
            LiveFeedDynamicHelperV2.f3361a.a(str, str2, LiveFeedType.INNER_FLOW, str6, true);
            l.b(str6, "liveFeedUrl");
            return str6;
        }
        if (l.a("live_merge", str)) {
            SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_FEED_LIVE_MERGE_CLICK;
            l.b(settingKey2, "LiveConfigSettingKeys.LIVE_FEED_LIVE_MERGE_CLICK");
            LiveFeedUrlLiveMergeClickConfig liveFeedUrlLiveMergeClickConfig = (LiveFeedUrlLiveMergeClickConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), LiveFeedUrlLiveMergeClickConfig.class, "com.byted.broadcast.lite");
            if (liveFeedUrlLiveMergeClickConfig == null || (str5 = liveFeedUrlLiveMergeClickConfig.getLiveFeedUrl()) == null) {
                str5 = "https://webcast-open.douyin.com/webcast/openapi/feed/?is_draw=1&channel_id=160001";
            }
            LiveFeedDynamicHelperV2.f3361a.a(str, str2, LiveFeedType.INNER_FLOW, str5, true);
            return str5;
        }
        if (l.a("live_merge_task", str)) {
            SettingKey settingKey3 = LiveConfigSettingKeys.LIVE_FEED_NO_OUTFLOW_DRAW;
            l.b(settingKey3, "LiveConfigSettingKeys.LIVE_FEED_NO_OUTFLOW_DRAW");
            LiveFeedUrlNoOutflowDrawConfig liveFeedUrlNoOutflowDrawConfig = (LiveFeedUrlNoOutflowDrawConfig) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), LiveFeedUrlNoOutflowDrawConfig.class, "com.byted.broadcast.lite");
            if (liveFeedUrlNoOutflowDrawConfig == null || (str4 = liveFeedUrlNoOutflowDrawConfig.getLiveMergeTask()) == null) {
                str4 = "https://webcast-open.douyin.com/webcast/openapi/feed/?is_draw=1&channel_id=164001";
            }
            LiveFeedDynamicHelperV2.f3361a.a(str, str2, LiveFeedType.INNER_FLOW, str4, true);
            return str4;
        }
        if (n.b(str, "ad_", false, 2, (Object) null)) {
            SettingKey settingKey4 = LiveConfigSettingKeys.LIVE_FEED_NO_OUTFLOW_DRAW;
            l.b(settingKey4, "LiveConfigSettingKeys.LIVE_FEED_NO_OUTFLOW_DRAW");
            LiveFeedUrlNoOutflowDrawConfig liveFeedUrlNoOutflowDrawConfig2 = (LiveFeedUrlNoOutflowDrawConfig) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), LiveFeedUrlNoOutflowDrawConfig.class, "com.byted.broadcast.lite");
            if (liveFeedUrlNoOutflowDrawConfig2 == null || (str3 = liveFeedUrlNoOutflowDrawConfig2.getLiveFeedUrlAd()) == null) {
                str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?is_draw=1&channel_id=166003";
            }
            LiveFeedDynamicHelperV2.f3361a.a(str, str2, LiveFeedType.INNER_FLOW, str3, true);
            return str3;
        }
        if (l.a(EnvironmentCompat.MEDIA_UNKNOWN, str)) {
            SettingKey settingKey5 = LiveConfigSettingKeys.LIVE_FEED_UNKNOWN_DRAW;
            l.b(settingKey5, "LiveConfigSettingKeys.LIVE_FEED_UNKNOWN_DRAW");
            String str7 = (String) ZeusTransformUtils.preCheckCast(settingKey5.getValue(), String.class, "com.byted.broadcast.lite");
            if (str7 == null) {
                str7 = "https://webcast-open.douyin.com/webcast/openapi/feed/?is_draw=1&channel_id=999999";
            }
            LiveFeedDynamicHelperV2.f3361a.a(str, str2, LiveFeedType.INNER_FLOW, str7, false);
            return str7;
        }
        return LiveFeedOutFlowHelper.a(str, null, null, 6, null);
    }
}
