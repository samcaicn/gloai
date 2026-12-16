package com.bytedance.android.live.core.feed;

import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.ba;
import com.bytedance.android.livesdk.config.feed.LiveFeedDynamic;
import com.bytedance.android.livesdk.config.feed.LiveFeedDynamicConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: LiveFeedDynamicHelperV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J$\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J4\u0010\f\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u0004J\u0012\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/core/feed/LiveFeedDynamicHelperV2;", "", "()V", "enable", "", "getLiveFeedFromDynamic", "Lcom/bytedance/android/livesdk/config/feed/LiveFeedDynamic;", "enterFromMerge", "", "enterMethod", "liveFeedType", "Lcom/bytedance/android/live/core/feed/LiveFeedType;", "monitorFeed", "", "type", "liveFeedUrl", "success", "optChannelId", "url", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.feed.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveFeedDynamicHelperV2 {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveFeedDynamicHelperV2 f3361a = new LiveFeedDynamicHelperV2();

    private LiveFeedDynamicHelperV2() {
    }

    @JvmStatic
    public static final LiveFeedDynamic a(String str, String str2, LiveFeedType liveFeedType) {
        List dynamicOutFlow;
        LiveFeedDynamic liveFeedDynamic;
        String liveFeedUrl;
        boolean z;
        l.d(liveFeedType, "liveFeedType");
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_FEED_UNKNOWN_DRAW;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_FEED_UNKNOWN_DRAW");
        String str3 = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
        if (str3 == null) {
            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?is_draw=1&channel_id=999999";
        }
        String str4 = str3;
        int i = d.f3362a[liveFeedType.ordinal()];
        if (i == 1) {
            SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_FEED_DYNAMIC_CONFIG_V2;
            l.b(settingKey2, "LiveConfigSettingKeys.LIVE_FEED_DYNAMIC_CONFIG_V2");
            dynamicOutFlow = ((LiveFeedDynamicConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), LiveFeedDynamicConfig.class, "com.byted.broadcast.lite")).getDynamicOutFlow();
        } else if (i == 2) {
            SettingKey settingKey3 = LiveConfigSettingKeys.LIVE_FEED_DYNAMIC_CONFIG_V2;
            l.b(settingKey3, "LiveConfigSettingKeys.LIVE_FEED_DYNAMIC_CONFIG_V2");
            dynamicOutFlow = ((LiveFeedDynamicConfig) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), LiveFeedDynamicConfig.class, "com.byted.broadcast.lite")).getDynamicInnerFlow();
        } else {
            if (i != 3) {
                throw new kotlin.l();
            }
            SettingKey settingKey4 = LiveConfigSettingKeys.LIVE_FEED_DYNAMIC_CONFIG_V2;
            l.b(settingKey4, "LiveConfigSettingKeys.LIVE_FEED_DYNAMIC_CONFIG_V2");
            dynamicOutFlow = ((LiveFeedDynamicConfig) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), LiveFeedDynamicConfig.class, "com.byted.broadcast.lite")).getDynamicDrawer();
        }
        if (dynamicOutFlow == null || af.a(dynamicOutFlow)) {
            if (liveFeedType != LiveFeedType.DRAWER) {
                f3361a.a(str, str2, liveFeedType, str4, false);
            }
            return new LiveFeedDynamic((String) null, str4, false, 5, (kotlin.jvm.internal.g) null);
        }
        LiveFeedDynamic liveFeedDynamic2 = (LiveFeedDynamic) ZeusTransformUtils.preCheckCast((Object) null, LiveFeedDynamic.class, "com.byted.broadcast.lite");
        String str5 = str + '-' + str2;
        Iterator it = dynamicOutFlow.iterator();
        while (it.hasNext()) {
            LiveFeedDynamic liveFeedDynamic3 = (LiveFeedDynamic) ZeusTransformUtils.preCheckCast(it.next(), LiveFeedDynamic.class, "com.byted.broadcast.lite");
            String enterSource = liveFeedDynamic3.getEnterSource();
            if (enterSource != null) {
                if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(enterSource, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str5, CharSequence.class, "com.byted.broadcast.lite"))) {
                    String a2 = n.a(enterSource, "*", "", false, 4, (Object) null);
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"))) {
                        if (n.b(enterSource, "*", false, 2, (Object) null)) {
                            if (n.c(str5, a2, false, 2, (Object) null)) {
                            }
                        }
                        if (n.c(enterSource, "*", false, 2, (Object) null)) {
                            if (n.b(str5, a2, false, 2, (Object) null)) {
                            }
                        }
                        if (n.b(enterSource, "*", false, 2, (Object) null) && n.c(enterSource, "*", false, 2, (Object) null) && n.c((CharSequence) ZeusTransformUtils.preCheckCast(str5, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                        }
                    }
                }
                liveFeedDynamic = liveFeedDynamic3;
                break;
            }
        }
        liveFeedDynamic = liveFeedDynamic2;
        if (liveFeedDynamic == null || l.a(liveFeedDynamic.getLiveFeedUrl(), str4)) {
            if (liveFeedType != LiveFeedType.DRAWER) {
                f3361a.a(str, str2, liveFeedType, str4, false);
            }
            return new LiveFeedDynamic((String) null, str4, false, 5, (kotlin.jvm.internal.g) null);
        }
        if (liveFeedType != LiveFeedType.DRAWER) {
            LiveFeedDynamicHelperV2 liveFeedDynamicHelperV2 = f3361a;
            String liveFeedUrl2 = liveFeedDynamic.getLiveFeedUrl();
            String liveFeedUrl3 = liveFeedDynamic.getLiveFeedUrl();
            if (liveFeedUrl3 != null && n.c((CharSequence) ZeusTransformUtils.preCheckCast(liveFeedUrl3, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("channel_id=999999", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                z = false;
                liveFeedDynamicHelperV2.a(str, str2, liveFeedType, liveFeedUrl2, z);
            }
            z = true;
            liveFeedDynamicHelperV2.a(str, str2, liveFeedType, liveFeedUrl2, z);
        }
        return (!ba.a.a(f3361a.a(liveFeedDynamic.getLiveFeedUrl()), str2, str) || (liveFeedUrl = liveFeedDynamic.getLiveFeedUrl()) == null) ? liveFeedDynamic : LiveFeedDynamic.copy$default(liveFeedDynamic, (String) null, com.bytedance.android.livesdk.ac.a.a.a().b(liveFeedUrl), false, 5, (Object) null);
    }

    public final void a(String str, String str2, LiveFeedType liveFeedType, String str3, boolean z) {
        l.d(liveFeedType, "type");
        kotlin.n[] nVarArr = new kotlin.n[5];
        nVarArr[0] = t.a("enter_from_merge", str);
        nVarArr[1] = t.a("enter_method", str2);
        nVarArr[2] = t.a("result", z ? "success" : "error");
        nVarArr[3] = t.a("feed_type", liveFeedType.a());
        nVarArr[4] = t.a("live_feed_url", str3);
        com.bytedance.android.livesdk.u.h.a().a("livesdk_live_feed_result", ak.a(nVarArr), new Object[0]);
    }

    @JvmStatic
    public static final boolean a() {
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_FEED_DYNAMIC_CONFIG_V2;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_FEED_DYNAMIC_CONFIG_V2");
        return ((LiveFeedDynamicConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveFeedDynamicConfig.class, "com.byted.broadcast.lite")).getEnable();
    }

    private final String a(String str) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        return charSequence == null || charSequence.length() == 0 ? "" : n.a(n.b(str, "channel_id=", (String) null, 2, (Object) null), '&', (String) null, 2, (Object) null);
    }
}
