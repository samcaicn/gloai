package com.bytedance.android.livesdk.chatroom.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.h_;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.RankInfoList;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* compiled from: NewFeedStyleUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class r {
    private static boolean b() {
        return true;
    }

    public static void a(Bundle bundle, a aVar) {
        String str;
        if (bundle == null || aVar == null) {
            return;
        }
        Bundle a = h.a(bundle);
        boolean z = bundle.getBoolean("live.intent.extra.FROM_NEW_STYLE", false) || (a != null && a.getBoolean("live.intent.extra.FROM_NEW_STYLE", false)) || b() || k.a();
        String string = bundle.getString("enter_from_live_source");
        if (TextUtils.isEmpty(string) && a != null) {
            string = a.getString("enter_from_live_source");
        }
        if (z) {
            bundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", z);
            bundle.putString("enter_from_live_source", string);
            if (a != null) {
                a.putBoolean("live.intent.extra.FROM_NEW_STYLE", z);
                a.putString("enter_from_live_source", string);
            }
            String string2 = bundle.getString("live.intent.extra.FEED_URL", "");
            if (StringUtils.isEmpty(string2)) {
                str = a != null ? a.getString("live.intent.extra.FEED_URL", "") : "";
                if (!StringUtils.isEmpty(str) || !StringUtils.isEmpty(e(bundle))) {
                    string2 = str;
                }
                aVar.a("data_live_new_feed_style", Boolean.valueOf(z));
                aVar.a("data_live_first_enter_source", string);
                aVar.a("data_live_new_feed_url", str);
            }
            bundle.putString("live.intent.extra.FEED_URL", string2);
            if (a != null) {
                a.putString("live.intent.extra.FEED_URL", string2);
            }
            str = string2;
            aVar.a("data_live_new_feed_style", Boolean.valueOf(z));
            aVar.a("data_live_first_enter_source", string);
            aVar.a("data_live_new_feed_url", str);
        }
    }

    private static String e(Bundle bundle) {
        Map<String, Object> feedTab;
        return bundle == null ? "" : ((!"push".equals(bundle.getString("enter_from_merge")) && !"push".equals(bundle.getString("enter_method"))) || TTLiveSDK.hostService() == null || TTLiveSDK.hostService().hostFeed() == null || (feedTab = TTLiveSDK.hostService().hostFeed().getFeedTab(-1L)) == null || !ZeusTransformUtils.instanceOf(feedTab.get(IHostFeed.KEY_FEED_URL), String.class)) ? "" : (String) ZeusTransformUtils.preCheckCast(feedTab.get(IHostFeed.KEY_FEED_URL), String.class, "com.byted.broadcast.lite");
    }

    public static boolean a(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        if (bundle.getLong("live.intent.extra.LOAD_DURATION", 0L) > 0) {
            return true;
        }
        Bundle a = h.a(bundle);
        return a != null && a.getLong("live.intent.extra.LOAD_DURATION", 0L) > 0;
    }

    public static String b(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        Bundle a = h.a(bundle);
        boolean z = false;
        if (bundle.getBoolean("live.intent.extra.FROM_NEW_STYLE", false) || (a != null && a.getBoolean("live.intent.extra.FROM_NEW_STYLE", false))) {
            z = true;
        }
        if (!z) {
            return "";
        }
        String string = bundle.getString("live.intent.extra.FEED_URL", "");
        if (StringUtils.isEmpty(string)) {
            string = a != null ? a.getString("live.intent.extra.FEED_URL", "") : "";
            if (StringUtils.isEmpty(string)) {
                return "";
            }
        }
        return string;
    }

    public static boolean c(Bundle bundle) {
        if (bundle != null) {
            Bundle a = h.a(bundle);
            if (IHostAction.IBeautyValueChangeService.GENDER_FEMALE.equals(bundle.getString("enable_feed_drawer", IHostAction.IBeautyValueChangeService.GENDER_MALE)) || (a != null && IHostAction.IBeautyValueChangeService.GENDER_FEMALE.equals(a.getString("enable_feed_drawer", IHostAction.IBeautyValueChangeService.GENDER_MALE)))) {
                bundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", true);
                bundle.putString("live.intent.extra.WINDOW_MODE", "full_screen");
                bundle.putString("live.intent.extra.FEED_URL", c());
                return true;
            }
        }
        return false;
    }

    private static String c() {
        Map<String, Object> feedTab;
        return (TTLiveSDK.hostService() == null || TTLiveSDK.hostService().hostFeed() == null || (feedTab = TTLiveSDK.hostService().hostFeed().getFeedTab(-1L)) == null || !ZeusTransformUtils.instanceOf(feedTab.get(IHostFeed.KEY_FEED_URL), String.class)) ? "" : (String) ZeusTransformUtils.preCheckCast(feedTab.get(IHostFeed.KEY_FEED_URL), String.class, "com.byted.broadcast.lite");
    }

    public static boolean a(a aVar) {
        return aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_live_new_feed_style", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public static boolean d(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        if (bundle.getBoolean("live.intent.extra.FROM_NEW_STYLE", false)) {
            return true;
        }
        Bundle a = h.a(bundle);
        return a != null && a.getBoolean("live.intent.extra.FROM_NEW_STYLE", false);
    }

    public static void b(Bundle bundle, a aVar) {
        if (bundle == null || aVar == null || !((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_live_new_feed_style", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        bundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_live_new_feed_style", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        bundle.putString("enter_from_live_source", (String) ZeusTransformUtils.preCheckCast(aVar.b("data_live_first_enter_source", ""), String.class, "com.byted.broadcast.lite"));
        bundle.putString("live.intent.extra.WINDOW_MODE", "full_screen");
        bundle.putString("live.intent.extra.FEED_URL", (String) ZeusTransformUtils.preCheckCast(aVar.b("data_live_new_feed_url", ""), String.class, "com.byted.broadcast.lite"));
    }

    public static void a(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null || !bundle2.getBoolean("live.intent.extra.FROM_NEW_STYLE", false)) {
            return;
        }
        bundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", bundle2.getBoolean("live.intent.extra.FROM_NEW_STYLE", false));
        bundle.putString("enter_from_live_source", bundle2.getString("enter_from_live_source"));
        bundle.putString("live.intent.extra.WINDOW_MODE", "full_screen");
        bundle.putString("live.intent.extra.FEED_URL", bundle2.getString("live.intent.extra.FEED_URL", ""));
    }

    public static void a(boolean z, Bundle bundle) {
        i a = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (!d(bundle) || a == null) {
            return;
        }
        String str = "full_screen";
        if (z && bundle.containsKey("live.intent.extra.WINDOW_MODE")) {
            str = bundle.getString("live.intent.extra.WINDOW_MODE", "full_screen");
        }
        a.a("live_window_mode", str);
    }

    public static List<String> a() {
        if (LiveSettingKeys.LIVE_RANK_INFO_LIST.getValue() != null && ((RankInfoList) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_RANK_INFO_LIST.getValue(), RankInfoList.class, "com.byted.broadcast.lite")).getMoreAnchorUrls() != null && ((RankInfoList) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_RANK_INFO_LIST.getValue(), RankInfoList.class, "com.byted.broadcast.lite")).getMoreAnchorUrls().size() > 0) {
            return ((RankInfoList) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_RANK_INFO_LIST.getValue(), RankInfoList.class, "com.byted.broadcast.lite")).getMoreAnchorUrls();
        }
        return Arrays.asList("https://p1-webcast-dycdn.byteimg.com/img/webcast/6690142627768568584~tplv-resize:400:400.jpeg", "https://p3-dy.byteimg.com/aweme/1080x1080/24023000230ca9e85dd48.jpeg", "https://p9-dy.byteimg.com/aweme/720x720/1cb25000672c8dded103b.jpeg", "https://p9-dy.byteimg.com/aweme/720x720/2ce9d0006872c3f3d5886.jpeg", "https://p3-dy.byteimg.com/aweme/720x720/2409f0005bf8faaa4e78b.jpeg");
    }
}
