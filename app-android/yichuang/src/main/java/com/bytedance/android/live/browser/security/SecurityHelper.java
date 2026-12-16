package com.bytedance.android.live.browser.security;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.live.browser.webview.SSWebView;
import com.bytedance.android.live.browser.webview.config.LiveHybridSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.b;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.ttnet.config.AppConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: SecurityHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/browser/security/SecurityHelper;", "", "()V", "fixHttpCookie", "", "url", "fixJsbPassWhiteList", "", "view", "Landroid/webkit/WebView;", "safeUrl", "getShareCookieHostList", "", "isHttpCookieWhiteList", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SecurityHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final SecurityHelper f2476a = new SecurityHelper();

    private SecurityHelper() {
    }

    @JvmStatic
    public static final void a(WebView webView, String str) {
        if (ZeusTransformUtils.instanceOf(webView, SSWebView.class)) {
            ((SSWebView) ZeusTransformUtils.preCheckCast(webView, SSWebView.class, "com.byted.broadcast.lite")).setPageStartUrl(str);
        }
    }

    @JvmStatic
    public static final String a(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return str;
        }
        if (str == null) {
            l.a();
        }
        if (!n.b(str, "http", false, 2, (Object) null)) {
            return str;
        }
        SettingKey<Boolean> settingKey = LiveHybridSettingKeys.ENABLE_SHARE_COOKIE_URL_TO_HTTPS;
        l.b(settingKey, "LiveHybridSettingKeys.EN…SHARE_COOKIE_URL_TO_HTTPS");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return str;
        }
        SecurityHelper securityHelper = f2476a;
        if (securityHelper.c(str)) {
            return str;
        }
        List<String> b2 = securityHelper.b(str);
        if (!n.b(str, "http", false, 2, (Object) null) || b2 == null || !(!((Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            return str;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("url", str);
        h.a().a("live_sdk_webview_http_cookie", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
        return n.b(str, "http://", "https://", false, 4, (Object) null);
    }

    private final List<String> b(String str) {
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        if (application != null) {
            return AppConfig.getInstance((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite")).getShareCookieHostList(str);
        }
        return null;
    }

    private final boolean c(String str) {
        SettingKey<List<String>> settingKey = LiveHybridSettingKeys.SHARE_COOKIE_URL_TO_HTTPS_LIST;
        l.b(settingKey, "LiveHybridSettingKeys.SH…_COOKIE_URL_TO_HTTPS_LIST");
        List list = (List) ZeusTransformUtils.preCheckCast(settingKey.getValue(), List.class, "com.byted.broadcast.lite");
        l.b(list, "whiteList");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            l.b(str2, "it");
            if (n.c(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
