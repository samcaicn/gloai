package com.bytedance.android.live.core.utils;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: FeedUrl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0006R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/core/utils/FeedUrl;", "", "()V", "feedUrl", "", "getFeedUrl", "()Ljava/lang/String;", "setFeedUrl", "(Ljava/lang/String;)V", "followFeedUrl", "getFollowFeedUrl", "setFollowFeedUrl", "multiFeedUrl", "getMultiFeedUrl", "topFollowUrl", "getTopFollowUrl", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.utils.FeedUrl, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FeedUrl {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3674a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("feed_url")
    private String f3675b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("follow_feed_url")
    private String f3676c;

    @SerializedName("top_follow_url")
    private final String d;

    @SerializedName("multi_feed_url")
    private final String e;

    @JvmStatic
    public static final String a(int i) {
        return f3674a.a(i);
    }

    /* compiled from: FeedUrl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/core/utils/FeedUrl$Companion;", "", "()V", "default", "", "follow_default", "rank_default", "getFeedUrl", "feedType", "", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.utils.FeedUrl$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final String a(int i) {
            String f3675b;
            String f3676c;
            String d;
            String e;
            switch (i) {
                case 1000:
                    SettingKey settingKey = LiveConfigSettingKeys.LIVE_FEED_URL;
                    kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_FEED_URL");
                    FeedUrl feedUrl = (FeedUrl) ZeusTransformUtils.preCheckCast(settingKey.getValue(), FeedUrl.class, "com.byted.broadcast.lite");
                    if (feedUrl != null && (f3675b = feedUrl.getF3675b()) != null) {
                        if (((CharSequence) ZeusTransformUtils.preCheckCast(f3675b, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                            SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_FEED_URL;
                            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_FEED_URL");
                            FeedUrl feedUrl2 = (FeedUrl) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), FeedUrl.class, "com.byted.broadcast.lite");
                            String f3675b2 = feedUrl2 != null ? feedUrl2.getF3675b() : null;
                            if (f3675b2 != null) {
                                return f3675b2;
                            }
                            kotlin.jvm.internal.l.a();
                            return f3675b2;
                        }
                    }
                    break;
                case 1001:
                    SettingKey settingKey3 = LiveConfigSettingKeys.LIVE_FEED_URL;
                    kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LIVE_FEED_URL");
                    FeedUrl feedUrl3 = (FeedUrl) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), FeedUrl.class, "com.byted.broadcast.lite");
                    if (feedUrl3 == null || (f3676c = feedUrl3.getF3676c()) == null) {
                        return "https://webcast-open.douyin.com/webcast/openapi/feed/";
                    }
                    if (!(((CharSequence) ZeusTransformUtils.preCheckCast(f3676c, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                        return "https://webcast-open.douyin.com/webcast/openapi/feed/";
                    }
                    SettingKey settingKey4 = LiveConfigSettingKeys.LIVE_FEED_URL;
                    kotlin.jvm.internal.l.b(settingKey4, "LiveConfigSettingKeys.LIVE_FEED_URL");
                    FeedUrl feedUrl4 = (FeedUrl) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), FeedUrl.class, "com.byted.broadcast.lite");
                    String f3676c2 = feedUrl4 != null ? feedUrl4.getF3676c() : null;
                    if (f3676c2 != null) {
                        return f3676c2;
                    }
                    kotlin.jvm.internal.l.a();
                    return f3676c2;
                case 1003:
                    SettingKey settingKey5 = LiveConfigSettingKeys.LIVE_FEED_URL;
                    kotlin.jvm.internal.l.b(settingKey5, "LiveConfigSettingKeys.LIVE_FEED_URL");
                    FeedUrl feedUrl5 = (FeedUrl) ZeusTransformUtils.preCheckCast(settingKey5.getValue(), FeedUrl.class, "com.byted.broadcast.lite");
                    if (feedUrl5 == null || (d = feedUrl5.getD()) == null) {
                        return "https://webcast-open.douyin.com/webcast/openapi/feed/";
                    }
                    if (!(((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                        return "https://webcast-open.douyin.com/webcast/openapi/feed/";
                    }
                    SettingKey settingKey6 = LiveConfigSettingKeys.LIVE_FEED_URL;
                    kotlin.jvm.internal.l.b(settingKey6, "LiveConfigSettingKeys.LIVE_FEED_URL");
                    FeedUrl feedUrl6 = (FeedUrl) ZeusTransformUtils.preCheckCast(settingKey6.getValue(), FeedUrl.class, "com.byted.broadcast.lite");
                    String d2 = feedUrl6 != null ? feedUrl6.getD() : null;
                    if (d2 != null) {
                        return d2;
                    }
                    kotlin.jvm.internal.l.a();
                    return d2;
                case 1004:
                    SettingKey settingKey7 = LiveConfigSettingKeys.LIVE_FEED_URL;
                    kotlin.jvm.internal.l.b(settingKey7, "LiveConfigSettingKeys.LIVE_FEED_URL");
                    FeedUrl feedUrl7 = (FeedUrl) ZeusTransformUtils.preCheckCast(settingKey7.getValue(), FeedUrl.class, "com.byted.broadcast.lite");
                    if (feedUrl7 != null && (e = feedUrl7.getE()) != null) {
                        if (((CharSequence) ZeusTransformUtils.preCheckCast(e, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                            SettingKey settingKey8 = LiveConfigSettingKeys.LIVE_FEED_URL;
                            kotlin.jvm.internal.l.b(settingKey8, "LiveConfigSettingKeys.LIVE_FEED_URL");
                            FeedUrl feedUrl8 = (FeedUrl) ZeusTransformUtils.preCheckCast(settingKey8.getValue(), FeedUrl.class, "com.byted.broadcast.lite");
                            String e2 = feedUrl8 != null ? feedUrl8.getE() : null;
                            if (e2 != null) {
                                return e2;
                            }
                            kotlin.jvm.internal.l.a();
                            return e2;
                        }
                    }
                    break;
            }
            return "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=162001";
        }
    }

    /* renamed from: a, reason: from getter */
    public final String getF3675b() {
        return this.f3675b;
    }

    /* renamed from: b, reason: from getter */
    public final String getF3676c() {
        return this.f3676c;
    }

    /* renamed from: c, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final String getE() {
        return this.e;
    }
}
