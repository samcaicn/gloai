package com.bytedance.android.live.browser.webview.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.android.live.browser.utils.LiveBrowserDomainUtils;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.live.core.utils.ai;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.user.b;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.depend.HostBoeParams;
import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.u.b.t;
import com.bytedance.android.livesdk.u.b.y;
import com.bytedance.android.livesdk.u.c.j;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ttnet.config.AppConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: WebViewUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static String f3236a = null;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f3237b = false;

    public static boolean a(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }

    public static void a(HashMap<String, String> hashMap, String str, JSONObject jSONObject) {
        if (hashMap == null) {
            return;
        }
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys != null && keys.hasNext()) {
                try {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    String optString = jSONObject.optString(str2);
                    if (!StringUtils.isEmpty(str2) && !StringUtils.isEmpty(optString)) {
                        hashMap.put(str2, optString);
                    }
                } catch (Exception unused) {
                }
            }
        }
        if (StringUtils.isEmpty(str)) {
            return;
        }
        hashMap.put("User-Agent", str);
    }

    public static void a(String str, WebView webView, String str2, boolean z) {
        HostBoeParams hostBoeParams;
        if (webView == null || StringUtils.isEmpty(str)) {
            return;
        }
        boolean a2 = a(str);
        if (a2 && z && StringUtils.isEmpty(str2)) {
            str2 = "https://nativeapp.toutiao.com";
        }
        if (!a2) {
            str2 = null;
        }
        HashMap hashMap = new HashMap();
        if (!StringUtils.isEmpty(str2)) {
            hashMap.put("Referer", str2);
        }
        if (k.a() && (hostBoeParams = ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getHostBoeParams()) != null) {
            if (hostBoeParams.getBoeEnable()) {
                hashMap.put("X-TT-ENV", hostBoeParams.getBoeLane());
            } else if (hostBoeParams.getPpeEnable()) {
                hashMap.put("X-TT-ENV", hostBoeParams.getPpeLane());
                hashMap.put("X-USE-PPE", "1");
            }
        }
        a(str, webView, hashMap);
    }

    public static void a(WebView webView, String str, ValueCallback<String> valueCallback) {
        ValueCallback<String> valueCallback2 = (ValueCallback) ZeusTransformUtils.wrapperContextForParams(valueCallback, ValueCallback.class, "com.byted.broadcast.lite");
        if (webView != null && Build.VERSION.SDK_INT >= 19) {
            webView.evaluateJavascript("ttwebview:/*" + str + "*/;", valueCallback2);
        }
    }

    public static void a(String str, WebView webView, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (webView == null || StringUtils.isEmpty(str)) {
            return;
        }
        boolean a2 = a(str);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        boolean z = true;
        try {
            z = true ^ TextUtils.equals(Uri.parse(str).getQueryParameter("keep_origin_url"), "1");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (a2 && context != null && z) {
            str = AppConfig.getInstance(context).filterUrlOnUIThread(str);
        }
        String b2 = b(str);
        if (map2 != null && !map2.isEmpty()) {
            webView.loadUrl(b2, map2);
        } else {
            ai.a(webView, b2);
        }
    }

    public static String b(String str) {
        String secUid;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        i a2 = i.b.a((a) null, 0L);
        Room room = a2 != null ? (Room) ZeusTransformUtils.preCheckCast(a2.a().a(), Room.class, "com.byted.broadcast.lite") : null;
        long id = room == null ? 0L : room.getId();
        String ownerUserId = room == null ? "" : room.getOwnerUserId();
        if (room == null) {
            secUid = String.valueOf(ownerUserId);
        } else {
            secUid = room.getOwner() != null ? room.getOwner().getSecUid() : "";
        }
        String b2 = ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().b();
        String secUid2 = ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().a().getSecUid();
        String log_pb = room == null ? "" : room.getLog_pb();
        String requestId = room == null ? "" : room.getRequestId();
        com.bytedance.android.livesdk.u.b.i a3 = h.a().a(s.class);
        String str19 = "video_id";
        Room room2 = room;
        if (ZeusTransformUtils.instanceOf(a3, t.class)) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(a3, t.class, "com.byted.broadcast.lite");
            str4 = requestId;
            String str20 = tVar.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
            str3 = log_pb;
            String str21 = tVar.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
            if (tVar.a().containsKey("action_type")) {
                str2 = "action_type";
                str14 = (String) ZeusTransformUtils.preCheckCast(tVar.a().get("action_type"), String.class, "com.byted.broadcast.lite");
            } else {
                str2 = "action_type";
                str14 = "";
            }
            if (tVar.a().containsKey("video_id")) {
                str15 = str14;
                str16 = (String) ZeusTransformUtils.preCheckCast(tVar.a().get("video_id"), String.class, "com.byted.broadcast.lite");
            } else {
                str15 = str14;
                str16 = "";
            }
            if (tVar.a().containsKey("gd_label")) {
                str17 = str16;
                str18 = (String) ZeusTransformUtils.preCheckCast(tVar.a().get("gd_label"), String.class, "com.byted.broadcast.lite");
            } else {
                str17 = str16;
                str18 = "";
            }
            Map a4 = tVar.a();
            com.bytedance.android.livesdk.u.k.a(str20, str21, a4);
            String str22 = (String) ZeusTransformUtils.preCheckCast(a4.get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            String str23 = (String) ZeusTransformUtils.preCheckCast(a4.get("enter_method"), String.class, "com.byted.broadcast.lite");
            str7 = str22;
            str8 = str23;
            str6 = str17;
            String str24 = str15;
            str9 = str18;
            str5 = str24;
        } else {
            str2 = "action_type";
            str3 = log_pb;
            str4 = requestId;
            str5 = "";
            str6 = str5;
            str7 = str6;
            str8 = str7;
            str9 = str8;
        }
        com.bytedance.android.livesdk.u.b.i a5 = h.a().a(Room.class);
        String str25 = str6;
        String str26 = ZeusTransformUtils.instanceOf(a5, y.class) ? (String) ZeusTransformUtils.preCheckCast(((y) ZeusTransformUtils.preCheckCast(a5, y.class, "com.byted.broadcast.lite")).a().get("lottery_id"), String.class, "com.byted.broadcast.lite") : "";
        Uri parse = Uri.parse(str);
        boolean z = false;
        String str27 = str26;
        List<String> a6 = LiveBrowserDomainUtils.f2491a.a();
        if (parse.getHost() != null) {
            Iterator<String> it = a6.iterator();
            while (it.hasNext()) {
                str10 = str19;
                if (a(parse.getHost(), (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                    z = true;
                    break;
                }
                str19 = str10;
            }
        }
        str10 = str19;
        if (z) {
            str11 = "com.byted.broadcast.lite";
            str12 = str;
        } else {
            HashMap hashMap = new HashMap();
            str11 = "com.byted.broadcast.lite";
            str12 = str;
            hashMap.put("url", str12);
            hashMap.put("safeJsbHostList", a6);
            f.a(com.bytedance.android.live.core.monitor.e.b("ttlive_webview_jsb_safe_host"), 1, hashMap);
        }
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        if (!z || queryParameterNames == null) {
            return str12;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        if (!queryParameterNames.contains("room_id") && id != 0) {
            buildUpon.appendQueryParameter("room_id", String.valueOf(id));
        }
        if (!queryParameterNames.contains("anchor_id") && !StringUtils.isEmpty(ownerUserId)) {
            buildUpon.appendQueryParameter("anchor_id", ownerUserId);
        }
        if (!queryParameterNames.contains("sec_anchor_id")) {
            buildUpon.appendQueryParameter("sec_anchor_id", secUid);
        }
        if (!queryParameterNames.contains("user_id")) {
            buildUpon.appendQueryParameter("user_id", String.valueOf(b2));
        }
        if (!queryParameterNames.contains("sec_user_id")) {
            buildUpon.appendQueryParameter("sec_user_id", secUid2);
        }
        if (!queryParameterNames.contains("enter_from_merge")) {
            buildUpon.appendQueryParameter("enter_from_merge", str7);
        }
        if (!queryParameterNames.contains("enter_method")) {
            buildUpon.appendQueryParameter("enter_method", str8);
        }
        String str28 = str2;
        if (!queryParameterNames.contains(str28)) {
            buildUpon.appendQueryParameter(str28, str5);
        }
        if (!queryParameterNames.contains("log_pb") && !TextUtils.isEmpty(str3)) {
            buildUpon.appendQueryParameter("log_pb", str3);
        }
        if (!queryParameterNames.contains("request_id") && !TextUtils.isEmpty(str4)) {
            buildUpon.appendQueryParameter("request_id", str4);
        }
        String str29 = str10;
        if (!queryParameterNames.contains(str29) && !TextUtils.isEmpty(str25)) {
            buildUpon.appendQueryParameter(str29, str25);
        }
        if (!queryParameterNames.contains(str28) && !TextUtils.isEmpty(str5)) {
            buildUpon.appendQueryParameter(str28, str5);
        }
        if (!queryParameterNames.contains("gd_label") && !TextUtils.isEmpty(str9)) {
            buildUpon.appendQueryParameter("gd_label", str9);
        }
        if (!queryParameterNames.contains("lottery_id") && !TextUtils.isEmpty(str27)) {
            buildUpon.appendQueryParameter("lottery_id", str27);
        }
        if (room2 != null && !queryParameterNames.contains("allow_gift")) {
            buildUpon.appendQueryParameter("allow_gift", a(room2) ? "1" : "0");
        }
        if (room2 != null && !queryParameterNames.contains("allow_exchange")) {
            buildUpon.appendQueryParameter("allow_exchange", com.bytedance.android.live.recharge.e.b.a.c() ? "1" : "0");
        }
        if (k.a()) {
            str13 = str11;
            HostBoeParams hostBoeParams = ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, str13)).getHostBoeParams();
            if (hostBoeParams != null && (hostBoeParams.getPpeEnable() || hostBoeParams.getBoeEnable())) {
                buildUpon.appendQueryParameter("device_id", BDLiveSdk.appLog().getDid());
            }
        } else {
            str13 = str11;
        }
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, str13);
        if (iWalletService != null) {
            Map hostWalletSetting = iWalletService.getHostWalletSetting();
            buildUpon.appendQueryParameter("currency_name", (String) ZeusTransformUtils.preCheckCast(hostWalletSetting.get("vcd_coin_mark"), String.class, str13));
            buildUpon.appendQueryParameter("short_currency_name", (String) ZeusTransformUtils.preCheckCast(hostWalletSetting.get("vcd_short_coin_mark"), String.class, str13));
            buildUpon.appendQueryParameter("point_name", (String) ZeusTransformUtils.preCheckCast(hostWalletSetting.get("vcd_point_mark"), String.class, str13));
        }
        return buildUpon.build().toString();
    }

    public static boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || str.length() < str2.length() || !str.endsWith(str2)) {
            return false;
        }
        if (!str2.equals(str)) {
            if (!str.endsWith("." + str2)) {
                return false;
            }
        }
        return true;
    }

    public static String a(Context context, WebView webView) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (webView != null) {
            String userAgentString = webView.getSettings().getUserAgentString();
            if (!StringUtils.isEmpty(userAgentString)) {
                c(userAgentString);
                return userAgentString;
            }
        }
        if (!StringUtils.isEmpty(f3236a)) {
            return f3236a;
        }
        c(JellyBeanMR1V17Compat.getWebViewDefaultUserAgent(context2));
        if (!StringUtils.isEmpty(f3236a)) {
            return f3236a;
        }
        if (!f3237b && webView == null && ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            f3237b = true;
            try {
                WebView webView2 = new WebView(context2);
                c(webView2.getSettings().getUserAgentString());
                webView2.destroy();
            } catch (Throwable unused) {
            }
        }
        return f3236a;
    }

    private static void c(String str) {
        f3236a = str;
        j.a().c(str);
    }

    private static boolean a(Room room) {
        return room == null || room.allowGift();
    }
}
