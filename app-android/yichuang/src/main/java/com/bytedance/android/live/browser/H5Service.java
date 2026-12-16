package com.bytedance.android.live.browser;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.c.fragment.AnnieFragment;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory;
import com.bytedance.android.live.browser.jsbridge.newmethods.CalendarMethod;
import com.bytedance.android.live.browser.mointor.LiveWebViewMonitorInnerHelper;
import com.bytedance.android.live.browser.webview.FullScreenWebPageBuilder;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.live.browser.webview.WebViewDownloadConfig;
import com.bytedance.android.live.browser.webview.WebViewRecord;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieFragment;
import com.bytedance.android.live.browser.webview.fragment.f;
import com.bytedance.android.live.browser.webview.view.RoundRectWebView;
import com.bytedance.android.live.browser.webview.view.RoundSecLinkRectWebView;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.monitor.webview.c;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* compiled from: H5Service.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 H2\u00020\u0001:\u0001HB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J \u0010 \u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000bH\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J$\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020/H\u0016J2\u00101\u001a\u0002022\u0006\u0010\u001e\u001a\u00020\u001f2\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020705042\u0006\u00108\u001a\u000209H\u0016J\u001c\u0010:\u001a\u0004\u0018\u00010;2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010<\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010=\u001a\u0004\u0018\u00010;2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0016\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\fJ\u000e\u0010A\u001a\u00020/2\u0006\u0010@\u001a\u00020\fJ\u000e\u0010B\u001a\u00020/2\u0006\u0010C\u001a\u00020;J\u0010\u0010D\u001a\u00020E2\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u000e\u0010F\u001a\u00020/2\u0006\u0010@\u001a\u00020\fJ\u000e\u0010G\u001a\u00020/2\u0006\u0010@\u001a\u00020\fR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006I"}, d2 = {"Lcom/bytedance/android/live/browser/H5Service;", "Lcom/bytedance/android/live/browser/IH5Service;", "()V", "jsBridgeService", "Lcom/bytedance/android/live/browser/IJsBridgeService;", "getJsBridgeService", "()Lcom/bytedance/android/live/browser/IJsBridgeService;", "setJsBridgeService", "(Lcom/bytedance/android/live/browser/IJsBridgeService;)V", "prepareShowingWebDialogMap", "", "", "Lcom/bytedance/android/live/browser/webview/fragment/WebDialogFragment;", "showingWebDialogList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/fragment/app/DialogFragment;", "webViewConfig", "Lcom/bytedance/android/live/browser/webview/WebViewConfig;", "getWebViewConfig", "()Lcom/bytedance/android/live/browser/webview/WebViewConfig;", "webViewConfig$delegate", "Lkotlin/Lazy;", "appendCommonParams", "url", "createBrowserFragment", "Lcom/bytedance/android/livesdkapi/base/ILiveBrowserFragment;", "bundle", "Landroid/os/Bundle;", "createFullScreenWebPageBuilder", "Lcom/bytedance/android/live/browser/webview/IFullScreenWebPageBuilder;", "context", "Landroid/content/Context;", "createFullScreenWebViewDialog", "Lcom/bytedance/android/live/core/widget/BaseDialogFragment;", "fromLabel", "createProxyAnnieFragment", "Lcom/bytedance/android/annie/container/fragment/AnnieFragment;", "createSimpleBrowserFragment", "createWebViewRecord", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "activity", "Landroid/app/Activity;", "pageFinishedListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "pageErrorListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "dismissAllWebDialogs", "", "initWebViewMonitor", "provideCalendarMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "permissionResponse", "Lio/reactivex/subjects/PublishSubject;", "Landroid/util/Pair;", "", "", "fragment", "Landroidx/fragment/app/Fragment;", "provideSafeWebView", "Landroid/webkit/WebView;", "scene", "provideWebView", "registerPrepareWebDialog", "scheme", "dialogFragment", "registerWebDialog", "releaseWebView", "webView", "showWebViewDownloadConfirm", "", "unregisterPrepareWebDialog", "unregisterWebDialog", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class H5Service implements IH5Service {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2502b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    @Inject
    public IJsBridgeService f2503a;

    /* renamed from: c, reason: collision with root package name */
    private final CopyOnWriteArrayList<DialogFragment> f2504c = new CopyOnWriteArrayList<>();
    private final Map<String, com.bytedance.android.live.browser.webview.fragment.r> d = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    private final kotlin.g e;

    public final com.bytedance.android.live.browser.webview.h a() {
        return (com.bytedance.android.live.browser.webview.h) ZeusTransformUtils.preCheckCast(this.e.a(), com.bytedance.android.live.browser.webview.h.class, "com.byted.broadcast.lite");
    }

    /* compiled from: H5Service.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/CalendarMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f2506a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ PublishSubject f2507b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f2508c;

        c(Context context, PublishSubject publishSubject, Fragment fragment) {
            this.f2506a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.f2507b = publishSubject;
            this.f2508c = fragment;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CalendarMethod a() {
            return new CalendarMethod(this.f2506a, (ICalendarManager.IPermissionHandler) ZeusTransformUtils.preCheckCast(new ICalendarManager.IPermissionHandler() { // from class: com.bytedance.android.live.browser.i.c.1

                /* compiled from: H5Service.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "p", "Landroid/util/Pair;", "", "", "test"}, k = 3, mv = {1, 1, 16})
                /* renamed from: com.bytedance.android.live.browser.i$c$1$a */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                static final class a<T> implements Predicate<Pair<Integer, int[]>> {

                    /* renamed from: a, reason: collision with root package name */
                    public static final a f2510a = new a();

                    a() {
                    }

                    public /* synthetic */ boolean test(Object obj) {
                        return a((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, "com.byted.broadcast.lite"));
                    }

                    public final boolean a(Pair<Integer, int[]> pair) {
                        kotlin.jvm.internal.l.d(pair, "p");
                        Integer num = (Integer) ZeusTransformUtils.preCheckCast(pair.first, Integer.class, "com.byted.broadcast.lite");
                        return num != null && num.intValue() == 1000;
                    }
                }

                /* compiled from: H5Service.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "p", "Landroid/util/Pair;", "", "apply"}, k = 3, mv = {1, 1, 16})
                /* renamed from: com.bytedance.android.live.browser.i$c$1$b */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                static final class b<T, R> implements Function<T, R> {

                    /* renamed from: a, reason: collision with root package name */
                    public static final b f2511a = new b();

                    b() {
                    }

                    public /* synthetic */ Object apply(Object obj) {
                        return a((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, "com.byted.broadcast.lite"));
                    }

                    public final int[] a(Pair<Integer, int[]> pair) {
                        kotlin.jvm.internal.l.d(pair, "p");
                        return (int[]) pair.second;
                    }
                }

                public Single<int[]> requestCalendarPermission() {
                    Single<int[]> firstOrError = c.this.f2507b.filter((Predicate) ZeusTransformUtils.preCheckCast(a.f2510a, Predicate.class, "com.byted.broadcast.lite")).map((Function) ZeusTransformUtils.preCheckCast(b.f2511a, Function.class, "com.byted.broadcast.lite")).firstOrError();
                    kotlin.jvm.internal.l.b(firstOrError, "permissionResponse.filte…p.second }.firstOrError()");
                    Fragment fragment = c.this.f2508c;
                    Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(kotlin.collections.s.b(new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"}), Collection.class, "com.byted.broadcast.lite")).toArray(new String[0]);
                    Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                    ZeusTransformUtils.requestPermissions(fragment, (String[]) array, 1000, "com.byted.broadcast.lite");
                    return firstOrError;
                }
            }, ICalendarManager.IPermissionHandler.class, "com.byted.broadcast.lite"));
        }
    }

    public H5Service() {
        BrowserServiceImpl.INSTANCE.a().c().a(this);
        IJsBridgeService iJsBridgeService = this.f2503a;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        iJsBridgeService.a((BaseJsBridgeMethodFactory) ZeusTransformUtils.preCheckCast(WebViewJsBridgeFactory.f2431a, BaseJsBridgeMethodFactory.class, "com.byted.broadcast.lite")).subscribe();
        IJsBridgeService iJsBridgeService2 = this.f2503a;
        if (iJsBridgeService2 == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        iJsBridgeService2.a((BaseJSBridgeMethodFactory) ZeusTransformUtils.preCheckCast(JsBridgeFactoryForAnnie.f3137a, BaseJSBridgeMethodFactory.class, "com.byted.broadcast.lite")).subscribe();
        this.e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.f2512a, Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: H5Service.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/webview/WebViewConfig;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.i$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.live.browser.webview.h> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f2512a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.browser.webview.h invoke() {
            return new com.bytedance.android.live.browser.webview.h();
        }
    }

    public final void a(com.bytedance.android.live.browser.webview.fragment.r rVar) {
        kotlin.jvm.internal.l.d(rVar, "dialogFragment");
        this.f2504c.add(rVar);
    }

    public final void b(com.bytedance.android.live.browser.webview.fragment.r rVar) {
        kotlin.jvm.internal.l.d(rVar, "dialogFragment");
        this.f2504c.remove(rVar);
    }

    public final void a(String str, com.bytedance.android.live.browser.webview.fragment.r rVar) {
        com.bytedance.android.live.browser.webview.fragment.r rVar2;
        kotlin.jvm.internal.l.d(str, "scheme");
        kotlin.jvm.internal.l.d(rVar, "dialogFragment");
        SettingKey settingKey = LiveConfigSettingKeys.HYBRID_DEBOUNCE_SWITCH;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.HYBRID_DEBOUNCE_SWITCH");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num == null || num.intValue() != 1 || (rVar2 = (com.bytedance.android.live.browser.webview.fragment.r) ZeusTransformUtils.preCheckCast(this.d.put(str, rVar), com.bytedance.android.live.browser.webview.fragment.r.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        rVar2.dismissAllowingStateLoss();
    }

    public final void c(com.bytedance.android.live.browser.webview.fragment.r rVar) {
        kotlin.jvm.internal.l.d(rVar, "dialogFragment");
        SettingKey settingKey = LiveConfigSettingKeys.HYBRID_DEBOUNCE_SWITCH;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.HYBRID_DEBOUNCE_SWITCH");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 1) {
            Iterator<Map.Entry<String, com.bytedance.android.live.browser.webview.fragment.r>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (kotlin.jvm.internal.l.a((com.bytedance.android.live.browser.webview.fragment.r) ZeusTransformUtils.preCheckCast(entry.getValue(), com.bytedance.android.live.browser.webview.fragment.r.class, "com.byted.broadcast.lite"), rVar)) {
                    this.d.remove(entry.getKey());
                    return;
                }
            }
        }
    }

    public final WebView a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.browser.webview.k.a();
        RoundRectWebView roundRectWebView = new RoundRectWebView(context2);
        com.bytedance.android.live.browser.webview.k.a(context2 != null ? context2.getClass().getName() : "other");
        a().a((WebView) ZeusTransformUtils.preCheckCast(roundRectWebView, WebView.class, "com.byted.broadcast.lite"));
        return (WebView) ZeusTransformUtils.preCheckCast(roundRectWebView, WebView.class, "com.byted.broadcast.lite");
    }

    public final WebView a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.browser.webview.k.a();
        RoundSecLinkRectWebView roundSecLinkRectWebView = new RoundSecLinkRectWebView(context2, str);
        com.bytedance.android.live.browser.webview.k.a(context2 != null ? context2.getClass().getName() : "other");
        a().a((WebView) ZeusTransformUtils.preCheckCast(roundSecLinkRectWebView, WebView.class, "com.byted.broadcast.lite"));
        return (WebView) ZeusTransformUtils.preCheckCast(roundSecLinkRectWebView, WebView.class, "com.byted.broadcast.lite");
    }

    public final void a(WebView webView) {
        kotlin.jvm.internal.l.d(webView, "webView");
        try {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_WEBVIEW_RELEASE_WHEN_DESTROY;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…VIEW_RELEASE_WHEN_DESTROY");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…ELEASE_WHEN_DESTROY.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                webView.destroy();
            }
        } catch (Exception e) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("url", webView.getUrl());
            map.put("error_detail", e.toString());
            com.bytedance.android.live.core.monitor.f.a(com.bytedance.android.live.core.monitor.e.b("webview_destroy_exception"), 1, (Map<String, Object>) map);
        }
        LiveWebViewMonitorInnerHelper.f2460b.a().b(webView);
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public void b() {
        Iterator<DialogFragment> it = this.f2504c.iterator();
        while (it.hasNext()) {
            ((DialogFragment) ZeusTransformUtils.preCheckCast(it.next(), DialogFragment.class, "com.byted.broadcast.lite")).dismissAllowingStateLoss();
        }
        this.f2504c.clear();
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public void c() {
        c.a b2 = com.bytedance.android.monitor.webview.i.a().d().a((com.bytedance.android.monitor.webview.a) ZeusTransformUtils.preCheckCast(b.f2505a, com.bytedance.android.monitor.webview.a.class, "com.byted.broadcast.lite")).a(true).b(false);
        SettingKey settingKey = LiveSettingKeys.WEBVIEW_MONITOR_SLARDAR_SWITCH_SET;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.WEBVIEW_MONITOR_SLARDAR_SWITCH_SET");
        com.bytedance.android.monitor.webview.i.a().b(b2.a((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite")).a((com.bytedance.android.monitor.webview.d) ZeusTransformUtils.preCheckCast(com.bytedance.android.monitor.webview.f.a(), com.bytedance.android.monitor.webview.d.class, "com.byted.broadcast.lite")));
    }

    /* compiled from: H5Service.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "serviceName", "", NotificationCompat.CATEGORY_STATUS, "", "duration", "Lorg/json/JSONObject;", "extra", "monitorStatusAndDuration"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements com.bytedance.android.monitor.webview.a {

        /* renamed from: a, reason: collision with root package name */
        public static final b f2505a = new b();

        b() {
        }

        public final void a(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
            com.bytedance.android.live.core.monitor.f.a(str, i, jSONObject, jSONObject2);
        }
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public IWebViewRecord a(Activity activity, IBrowserService.d dVar, IBrowserService.c cVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IBrowserService.d dVar2 = (IBrowserService.d) ZeusTransformUtils.wrapperContextForParams(dVar, IBrowserService.d.class, "com.byted.broadcast.lite");
        IBrowserService.c cVar2 = (IBrowserService.c) ZeusTransformUtils.wrapperContextForParams(cVar, IBrowserService.c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        return (IWebViewRecord) ZeusTransformUtils.preCheckCast(new WebViewRecord(activity2, dVar2, cVar2), IWebViewRecord.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public IFullScreenWebPageBuilder b(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "url");
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(new FullScreenWebPageBuilder(context2, str), IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public ILiveBrowserFragment a(Bundle bundle) {
        kotlin.jvm.internal.l.d(bundle, "bundle");
        ILiveBrowserFragment b2 = com.bytedance.android.live.browser.webview.fragment.n.b(bundle);
        kotlin.jvm.internal.l.b(b2, "TTLiveBrowserFragment.newInstance(bundle)");
        return b2;
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public com.bytedance.android.live.core.widget.a a(Context context, String str, String str2) {
        kotlin.jvm.internal.l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(str2, "fromLabel");
        com.bytedance.android.live.core.widget.a a2 = f.a.a(str).a(false).b(str2).a();
        kotlin.jvm.internal.l.b(a2, "FullWebDialogFragment.Bu…mLabel(fromLabel).build()");
        return a2;
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public String a(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        String b2 = com.bytedance.android.live.browser.webview.util.c.b(str);
        kotlin.jvm.internal.l.b(b2, "WebViewUtil.appendLiveCommonParam(url)");
        return b2;
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public ILiveBrowserFragment b(Bundle bundle) {
        kotlin.jvm.internal.l.d(bundle, "bundle");
        com.bytedance.android.live.browser.webview.fragment.l b2 = com.bytedance.android.live.browser.webview.fragment.l.b(bundle);
        kotlin.jvm.internal.l.b(b2, "SimpleBrowserFragment.newInstance(bundle)");
        return (ILiveBrowserFragment) ZeusTransformUtils.preCheckCast(b2, ILiveBrowserFragment.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public AnnieFragment d() {
        return (AnnieFragment) ZeusTransformUtils.preCheckCast(new LiveAnnieFragment(), AnnieFragment.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public boolean b(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        SettingKey<WebViewDownloadConfig> settingKey = com.bytedance.android.live.browser.webview.j.i;
        kotlin.jvm.internal.l.b(settingKey, "WebViewKeys.WEB_VIEW_DOWNLOAD_CONFIG");
        return ((WebViewDownloadConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), WebViewDownloadConfig.class, "com.byted.broadcast.lite")).a(str);
    }

    @Override // com.bytedance.android.live.browser.IH5Service
    public e.b a(Context context, PublishSubject<Pair<Integer, int[]>> publishSubject, Fragment fragment) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(publishSubject, "permissionResponse");
        kotlin.jvm.internal.l.d(fragment, "fragment");
        return (e.b) ZeusTransformUtils.preCheckCast(new c(context2, publishSubject, fragment), e.b.class, "com.byted.broadcast.lite");
    }

    /* compiled from: H5Service.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/browser/H5Service$Companion;", "", "()V", "REQUEST_CODE_CALENDAR", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
