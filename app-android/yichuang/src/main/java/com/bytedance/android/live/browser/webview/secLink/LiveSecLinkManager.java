package com.bytedance.android.live.browser.webview.secLink;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.live.browser.utils.LiveBrowserDomainUtils;
import com.bytedance.android.live.browser.webview.config.LiveHybridSettingKeys;
import com.bytedance.android.live.browser.webview.view.RoundSecLinkRectWebView;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.b;
import com.bytedance.e.c.a;
import com.bytedance.e.c.a.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveSecLinkManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007J\u001e\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010\u0013\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/browser/webview/secLink/LiveSecLinkManager;", "", "()V", "TAG", "", "secLinkCnConfig", "Lcom/bytedance/android/live/browser/webview/secLink/SecLinkCnConfig;", "getGenerateAsyncStrategy", "Lcom/bytedance/webx/seclink/base/ISecLinkStrategy;", "view", "Landroid/webkit/WebView;", "scene", "getInterceptionUrl", "url", "strategy", "initLiveSecLink", "", "isOpenSecLinkConfig", "", "shouldOverrideUrlLoading", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSecLinkManager {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveSecLinkManager f3224a = new LiveSecLinkManager();

    /* renamed from: b, reason: collision with root package name */
    private static final b f3225b = new b();

    private LiveSecLinkManager() {
    }

    @JvmStatic
    public static final void a() {
        if (f3224a.b()) {
            if (a.b()) {
                com.bytedance.android.live.core.b.a.c("LiveSecLinkManager", "SecLink already initialized");
                return;
            }
            b bVar = f3225b;
            String a2 = bVar.a();
            Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite")) || application == null) {
                return;
            }
            a.a((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"), a2, bVar.b(), bVar.c());
            a.a(LiveBrowserDomainUtils.f2491a.a());
            SettingKey<List<String>> settingKey = LiveHybridSettingKeys.HYBRID_SECLINK_WHITE_LIST;
            l.b(settingKey, "LiveHybridSettingKeys.HYBRID_SECLINK_WHITE_LIST");
            a.a((List) ZeusTransformUtils.preCheckCast(settingKey.getValue(), List.class, "com.byted.broadcast.lite"));
        }
    }

    @JvmStatic
    public static final String a(String str, c cVar) {
        String str2;
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        if (!f3224a.b() || !a.b() || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return str;
        }
        if (cVar2 != null) {
            str2 = cVar2.a(str);
            l.b(str2, "strategy.handleLoadUrl(url)");
        } else {
            str2 = "";
        }
        return TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")) ? str : str2;
    }

    @JvmStatic
    public static final void a(WebView webView, String str) {
        if (f3224a.b() && a.b() && ZeusTransformUtils.instanceOf(webView, RoundSecLinkRectWebView.class)) {
            ((RoundSecLinkRectWebView) ZeusTransformUtils.preCheckCast(webView, RoundSecLinkRectWebView.class, "com.byted.broadcast.lite")).getCurrentStrategy().b(str);
        }
    }

    @JvmStatic
    public static final c b(WebView webView, String str) {
        if (f3224a.b()) {
            return a.a(webView, str);
        }
        return null;
    }

    private final boolean b() {
        SettingKey<Boolean> settingKey = LiveHybridSettingKeys.OPEN_HYBRID_SECLINK_CONFIG;
        l.b(settingKey, "LiveHybridSettingKeys.OPEN_HYBRID_SECLINK_CONFIG");
        Boolean value = settingKey.getValue();
        l.b(value, "LiveHybridSettingKeys.OP…BRID_SECLINK_CONFIG.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
