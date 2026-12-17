package com.bytedance.android.live.core.feed;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.feed.LiveFeedUrlLiveChannelClickConfig;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedOutFlowHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/core/feed/LiveFeedOutFlowHelper;", "", "()V", "getOutFlowFeedUrl", "", "enterFromMerge", "enterMethod", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.feed.LiveFeedOutFlowHelper, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveFeedOutFlowHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveFeedOutFlowHelper f3364a = new LiveFeedOutFlowHelper();

    @JvmStatic
    public static final String a(String str, String str2) {
        return a(str, str2, null, 4, null);
    }

    private LiveFeedOutFlowHelper() {
    }

    public static /* synthetic */ String a(String str, String str2, FeedType feedType, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            feedType = FeedType.COMMON_FEED;
        }
        return a(str, str2, feedType);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @JvmStatic
    public static final String a(String str, String str2, FeedType feedType) {
        String str3;
        l.d(feedType, "feedType");
        if (LiveFeedDynamicHelperV2.a() && LiveFeedDynamicHelperV2.a(str, str2, LiveFeedType.OUT_FLOW).getLiveFeedUrl() != null) {
            String liveFeedUrl = LiveFeedDynamicHelperV2.a(str, str2, LiveFeedType.OUT_FLOW).getLiveFeedUrl();
            if (liveFeedUrl == null) {
                l.a();
            }
            return liveFeedUrl;
        }
        if (l.a(str2, "top_portrait")) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_FEED_TOP_PORTRAINT_CLICK;
            l.b(settingKey, "LiveConfigSettingKeys.LI…_FEED_TOP_PORTRAINT_CLICK");
            String str4 = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
            if (str4 == null) {
                str4 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=160007&hidden_banner=1&content_type=1";
            }
            LiveFeedDynamicHelperV2.f3361a.a(str, str2, LiveFeedType.OUT_FLOW, str4, true);
            return str4;
        }
        str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=160008";
        if (feedType == FeedType.FOLLOW_FEED) {
            SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_FEED_HOMEPAGE_FOLLOW_CLICK;
            l.b(settingKey2, "LiveConfigSettingKeys.LI…EED_HOMEPAGE_FOLLOW_CLICK");
            String str5 = (String) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), String.class, "com.byted.broadcast.lite");
            str3 = str5 != null ? str5 : "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=160008";
            LiveFeedDynamicHelperV2.f3361a.a(str, str2, LiveFeedType.OUT_FLOW, str3, true);
            return str3;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1847412456:
                    if (str.equals("live_channel_book")) {
                        SettingKey settingKey3 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey3, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig == null || (str3 = liveFeedUrlLiveChannelClickConfig.getLiveChannelBook()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162011";
                            break;
                        }
                    }
                    break;
                case -1847389817:
                    if (str.equals("live_channel_chat")) {
                        SettingKey settingKey4 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey4, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig2 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig2 == null || (str3 = liveFeedUrlLiveChannelClickConfig2.getLiveChannelChat()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162006";
                            break;
                        }
                    }
                    break;
                case -1847388262:
                    if (str.equals("live_channel_city")) {
                        SettingKey settingKey5 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey5, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig3 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey5.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig3 == null || (str3 = liveFeedUrlLiveChannelClickConfig3.getLiveChannelCity()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162004";
                            break;
                        }
                    }
                    break;
                case -1847277023:
                    if (str.equals("live_channel_game")) {
                        SettingKey settingKey6 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey6, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig4 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey6.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig4 == null || (str3 = liveFeedUrlLiveChannelClickConfig4.getLiveChannelGame()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162007";
                            break;
                        }
                    }
                    break;
                case -1427445216:
                    if (str.equals("live_channel_follow")) {
                        SettingKey settingKey7 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey7, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig5 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey7.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig5 == null || (str3 = liveFeedUrlLiveChannelClickConfig5.getLiveChannelFollow()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162005";
                            break;
                        }
                    }
                    break;
                case -1424869930:
                    if (str.equals("live_channel_music")) {
                        SettingKey settingKey8 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey8, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig6 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey8.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig6 == null || (str3 = liveFeedUrlLiveChannelClickConfig6.getLiveChannelMusic()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162009";
                            break;
                        }
                    }
                    break;
                case -1416746781:
                    if (str.equals("live_channel_voice")) {
                        SettingKey settingKey9 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey9, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig7 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey9.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig7 == null || (str3 = liveFeedUrlLiveChannelClickConfig7.getLiveChannelVoice()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162002";
                            break;
                        }
                    }
                    break;
                case -1271119582:
                    if (str.equals("homepage_follow")) {
                        SettingKey settingKey10 = LiveConfigSettingKeys.LIVE_FEED_HOMEPAGE_FOLLOW_CLICK;
                        l.b(settingKey10, "LiveConfigSettingKeys.LI…EED_HOMEPAGE_FOLLOW_CLICK");
                        String str6 = (String) ZeusTransformUtils.preCheckCast(settingKey10.getValue(), String.class, "com.byted.broadcast.lite");
                        if (str6 != null) {
                            str3 = str6;
                            break;
                        }
                    }
                    break;
                case 573843632:
                    if (str.equals("live_channel")) {
                        SettingKey settingKey11 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey11, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig8 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey11.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig8 == null || (str3 = liveFeedUrlLiveChannelClickConfig8.getLiveChannel()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162001";
                            break;
                        }
                    }
                    break;
                case 1299954133:
                    if (str.equals("live_channel_science")) {
                        SettingKey settingKey12 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey12, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig9 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey12.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig9 == null || (str3 = liveFeedUrlLiveChannelClickConfig9.getLiveChannelScience()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162010";
                            break;
                        }
                    }
                    break;
                case 1405897398:
                    if (str.equals("live_channel_fm")) {
                        SettingKey settingKey13 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey13, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig10 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey13.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig10 == null || (str3 = liveFeedUrlLiveChannelClickConfig10.getLiveChannelFm()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162003";
                            break;
                        }
                    }
                    break;
                case 1691937916:
                    if (str.equals("homepage_hot")) {
                        SettingKey settingKey14 = LiveConfigSettingKeys.LIVE_FEED_HOMEPEGE_HOT_CLICK;
                        l.b(settingKey14, "LiveConfigSettingKeys.LIVE_FEED_HOMEPEGE_HOT_CLICK");
                        str3 = (String) ZeusTransformUtils.preCheckCast(settingKey14.getValue(), String.class, "com.byted.broadcast.lite");
                        if (str3 == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=94349539470&hidden_banner=1";
                            break;
                        }
                    }
                    break;
                case 1968422935:
                    if (str.equals("live_channel_shopping")) {
                        SettingKey settingKey15 = LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK;
                        l.b(settingKey15, "LiveConfigSettingKeys.LIVE_FEED_LIVE_CHANNEL_CLICK");
                        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig11 = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(settingKey15.getValue(), LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
                        if (liveFeedUrlLiveChannelClickConfig11 == null || (str3 = liveFeedUrlLiveChannelClickConfig11.getLiveChannelShopping()) == null) {
                            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162008";
                            break;
                        }
                    }
                    break;
            }
            LiveFeedDynamicHelperV2.f3361a.a(str, str2, LiveFeedType.OUT_FLOW, str3, !n.c((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("channel_id=999999", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null));
            return str3;
        }
        str3 = LiveFeedUrlDynamicHelper.f3368a.a(str, str2, LiveFeedType.OUT_FLOW);
        LiveFeedDynamicHelperV2.f3361a.a(str, str2, LiveFeedType.OUT_FLOW, str3, !n.c((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("channel_id=999999", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null));
        return str3;
    }
}
