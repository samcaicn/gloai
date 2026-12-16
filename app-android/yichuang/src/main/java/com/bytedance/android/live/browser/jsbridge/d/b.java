package com.bytedance.android.live.browser.jsbridge.d;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.event.ShowFollowGuideEvent;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.av;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.ap;
import com.bytedance.android.livesdk.schema.interfaces.c;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.ies.web.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OpenLiveMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements d {

    /* renamed from: a, reason: collision with root package name */
    protected WeakReference<Context> f2567a;

    public b(WeakReference<Context> weakReference) {
        this.f2567a = weakReference;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void call(com.bytedance.ies.web.a.h r23, org.json.JSONObject r24) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.d.b.call(com.bytedance.ies.web.a.h, org.json.JSONObject):void");
    }

    private void a(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        WeakReference<Context> weakReference;
        if (jSONObject == null || (weakReference = this.f2567a) == null) {
            jSONObject2.put("code", 0);
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return;
        }
        ap apVar = new ap();
        apVar.a(context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_follow_guide_default_text, "string", "ttlive_live_follow_guide_default_text")));
        com.bytedance.android.livesdk.ak.a.a().a(new ShowFollowGuideEvent(apVar));
    }

    private void b(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        if (jSONObject == null) {
            jSONObject2.put("code", 0);
            return;
        }
        com.bytedance.android.live.broadcast.api.model.a aVar = new com.bytedance.android.live.broadcast.api.model.a();
        String optString = jSONObject.optString("title", "");
        String optString2 = jSONObject.optString("content", "");
        aVar.f2338c = jSONObject.optBoolean("isfirst", false);
        aVar.f2336a = optString;
        aVar.f2337b = optString2;
        com.bytedance.android.livesdk.ak.a.a().a(aVar);
    }

    private void c(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        if (jSONObject == null) {
            jSONObject2.put("code", 0);
            return;
        }
        String optString = jSONObject.optString("item_id");
        UrlBuilder urlBuilder = new UrlBuilder("sslocal://detail/video");
        urlBuilder.addParam("groupid", optString);
        urlBuilder.addParam("item_id", optString);
        urlBuilder.addParam("aggr_type", "2");
        urlBuilder.addParam("enter_from", jSONObject.optString("enter_from", "click_live_room"));
        urlBuilder.addParam("category_name", jSONObject.optString("category_name", "live_room"));
        ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(this.f2567a.get(), Context.class, "com.byted.broadcast.lite"), urlBuilder.build());
    }

    private void d(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        if (jSONObject == null) {
            jSONObject2.put("code", 0);
            return;
        }
        ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(this.f2567a.get(), Context.class, "com.byted.broadcast.lite"), new UrlBuilder("snssdk1128://aweme/detail/" + jSONObject.optString("item_id")).build());
        jSONObject2.put("code", 1);
    }

    private void e(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        if (jSONObject == null) {
            jSONObject2.put("code", 0);
            return;
        }
        String optString = jSONObject.optString("user_id");
        if (TextUtils.isEmpty(optString)) {
            jSONObject2.put("code", 0);
            return;
        }
        if (TextUtils.isEmpty(jSONObject.optString("sec_user_id"))) {
            jSONObject.optString("sec_uid");
        }
        jSONObject2.put("code", ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().showUserProfile(optString, jSONObject.optString("type"), new HashMap(), (Context) ZeusTransformUtils.preCheckCast(this.f2567a.get(), Context.class, "com.byted.broadcast.lite")) ? 1 : 0);
    }

    private void f(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        long j;
        if (jSONObject == null || !jSONObject.has("room_id")) {
            jSONObject2.put("code", 0);
            return;
        }
        WeakReference<Context> weakReference = this.f2567a;
        Context context = weakReference != null ? (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite") : null;
        if (context == null) {
            jSONObject2.put("code", 0);
            return;
        }
        String string = jSONObject.getString("room_id");
        String optString = jSONObject.optString("form_label", "");
        long parseLong = Long.parseLong(string);
        try {
            j = Long.parseLong(jSONObject.optString("portal_id"));
        } catch (NumberFormatException unused) {
            j = 0;
        }
        if (j > 0) {
            j.b().a("ttlive_portal", "openRoom portalId=" + j);
        }
        Bundle a2 = a(jSONObject.has("log_extra") ? jSONObject.getJSONObject("log_extra") : null);
        if (a2 == null) {
            a2 = new Bundle();
        }
        a2.putString("from_lable", optString);
        if (((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().openRoom(context, new c.a().a(parseLong).e(jSONObject.optString("enter_from", "web")).d(jSONObject.optString("enter_from", "web")).f(jSONObject.optString("enter_from", "web")).s(jSONObject.optString("enter_from_merge", "h5")).b(j).a(jSONObject.optBoolean("gift_panel", false)).b(jSONObject.optBoolean("prop_panel", false)).c(jSONObject.optBoolean("follow_guide", false)).d(jSONObject.optBoolean("fans_club_msg_guide", false)).n(jSONObject.optString("fans_club_msg_content")).o(jSONObject.optString("fans_club_msg_source")).t(jSONObject.optString("enter_method", "h5")).a(jSONObject.optBoolean("is_open_profile_panel", false), jSONObject.optBoolean("is_pick3", false)).v(String.valueOf("non-connect-pk".equals(optString))).a(a2))) {
            jSONObject2.put("code", 1);
        } else {
            jSONObject2.put("code", 0);
        }
    }

    private void g(JSONObject jSONObject, JSONObject jSONObject2) {
        WeakReference<Context> weakReference = this.f2567a;
        Context context = weakReference != null ? (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite") : null;
        f user = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user();
        if (user.d()) {
            return;
        }
        user.a(context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_message, "string", "ttlive_login_dialog_message"))).setFromType(-1).build()).subscribe(new g());
        if (jSONObject2 != null) {
            try {
                jSONObject2.put("code", 1);
            } catch (JSONException unused) {
            }
        }
    }

    private void h(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        String str = "";
        if (jSONObject != null) {
            jSONObject.optInt("feedback_id", -1);
            str = jSONObject.optString("source", "");
        }
        WeakReference<Context> weakReference = this.f2567a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).openFeedBack(str, (Context) ZeusTransformUtils.preCheckCast(this.f2567a.get(), Context.class, "com.byted.broadcast.lite"));
        jSONObject2.put("code", 1);
    }

    private void i(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        if (jSONObject == null) {
            jSONObject2.put("code", 0);
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(this.f2567a.get(), Context.class, "com.byted.broadcast.lite");
        ((IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).openFeedBack(jSONObject.optString("source"), context);
        if (ZeusTransformUtils.instanceOf(context, Activity.class)) {
            ((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).finish();
        }
        jSONObject2.put("code", 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0222  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(org.json.JSONObject r35, org.json.JSONObject r36, boolean r37) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.d.b.a(org.json.JSONObject, org.json.JSONObject, boolean):void");
    }

    private void j(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Context context = (Context) ZeusTransformUtils.preCheckCast(this.f2567a.get(), Context.class, "com.byted.broadcast.lite");
        if (jSONObject == null || this.f2567a == null) {
            jSONObject2.put("code", 0);
            return;
        }
        String optString = jSONObject.optString("url");
        String optString2 = jSONObject.optString("title");
        String optString3 = jSONObject.optString("hide_nav_bar");
        ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildFullScreenWebPage(context, optString).b(optString2).d(TextUtils.equals(jSONObject.optString("hide_status_bar"), "1")).d(jSONObject.optString("status_bar_color")).f(jSONObject.optString("status_bar_bg_color")).b(TextUtils.equals(optString3, "1")).e(TextUtils.equals(jSONObject.optString("hide_system_video_poster"), "1")).f(TextUtils.equals(jSONObject.optString("show_back"), "1")).g(TextUtils.equals(jSONObject.optString("enable_share"), "1")).h(a(optString)).a();
        jSONObject2.put("code", 1);
    }

    private void k(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Context context = (Context) ZeusTransformUtils.preCheckCast(this.f2567a.get(), Context.class, "com.byted.broadcast.lite");
        if (jSONObject == null || this.f2567a == null) {
            jSONObject2.put("code", 0);
            return;
        }
        String optString = jSONObject.optString("url");
        Bundle bundle = new Bundle();
        bundle.putBoolean("hide_nav_bar", jSONObject.optInt("hide_nav_bar", 0) == 1);
        bundle.putBoolean("hide_status_bar", jSONObject.optInt("hide_status_bar", 0) == 1);
        bundle.putString("status_bar_color", jSONObject.optString("status_bar_color"));
        bundle.putString("status_bar_bg_color", jSONObject.optString("status_bar_bg_color"));
        bundle.putInt("bundle_web_view_background_color", an.b(ZeusTransformUtils.mapRes(R.color.ttlive_bg_feed, "color", "ttlive_bg_feed")));
        bundle.putBoolean("bundle_user_webview_title", true);
        bundle.putBoolean("support_exchange_theme", false);
        bundle.putBoolean("use_annie", a(optString));
        ((IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).openLiveLynx(optString, bundle, context);
        jSONObject2.put("code", 1);
    }

    private void l(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String str;
        String str2;
        String str3;
        str = "H5";
        if (jSONObject != null) {
            r2 = TextUtils.equals("half", jSONObject.optString("type", "")) ? 1 : 2;
            String optString = jSONObject.optString("enter_from", "H5");
            str3 = jSONObject.optString("click_type", "H5");
            JSONObject optJSONObject = jSONObject.optJSONObject("args");
            str2 = optJSONObject != null ? optJSONObject.optString("charge_reason", "H5") : "H5";
            str = optString;
        } else {
            str2 = "H5";
            str3 = str2;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new av(r2, str, str3, str2));
        jSONObject2.put("code", 1);
    }

    private void m(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject == null) {
            jSONObject2.put("code", 0);
            return;
        }
        String string = jSONObject.getString("url");
        Context context = (Context) ZeusTransformUtils.preCheckCast(this.f2567a.get(), Context.class, "com.byted.broadcast.lite");
        if (context != null && ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle(context, string)) {
            jSONObject2.put("code", 1);
        } else {
            jSONObject2.put("code", 0);
        }
    }

    private Bundle a(JSONObject jSONObject) throws Exception {
        Bundle bundle = new Bundle();
        if (jSONObject == null) {
            return bundle;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            Object obj = jSONObject.get(str);
            if (ZeusTransformUtils.instanceOf(obj, Boolean.class) || ZeusTransformUtils.instanceOf(obj, Byte.class) || ZeusTransformUtils.instanceOf(obj, Character.class) || ZeusTransformUtils.instanceOf(obj, Double.class) || ZeusTransformUtils.instanceOf(obj, Float.class) || ZeusTransformUtils.instanceOf(obj, Integer.class) || ZeusTransformUtils.instanceOf(obj, Long.class) || ZeusTransformUtils.instanceOf(obj, Short.class) || ZeusTransformUtils.instanceOf(obj, String.class)) {
                bundle.putString(str, String.valueOf(obj));
            }
        }
        return bundle;
    }

    public boolean a(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("engine_type");
        if (TextUtils.equals(queryParameter, "old")) {
            return false;
        }
        if (TextUtils.equals(queryParameter, "new")) {
            return true;
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_ANNIE_CONTAINER.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
