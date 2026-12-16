package com.bytedance.android.live.browser;

import android.app.Activity;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: IJsBridgeService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J0\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H&J0\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J \u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\u001dH&J\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H 0\u001f\"\b\b\u0000\u0010 *\u00020!H&J\u0018\u0010\"\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030#2\u0006\u0010$\u001a\u00020%H&J\u0018\u0010&\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030'2\u0006\u0010(\u001a\u00020)H&J\u0018\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030'2\u0006\u0010(\u001a\u00020)H&J(\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0,2\b\u0010.\u001a\u0004\u0018\u00010/2\b\b\u0002\u00100\u001a\u000201H&J0\u00102\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030'0,2\b\u0010.\u001a\u0004\u0018\u00010/2\b\b\u0002\u00100\u001a\u000201H&J,\u00103\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030#040,2\u0006\u00105\u001a\u000206H&J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020\u001d082\u0006\u00109\u001a\u00020:H&J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001d082\u0006\u0010<\u001a\u00020=H'J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020?082\u0006\u0010@\u001a\u00020\u0004H&J\b\u0010A\u001a\u00020\u001dH&J\u0010\u0010B\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001bH&J#\u0010C\u001a\u00020\u001d\"\u0004\b\u0000\u0010 2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u0002H H&¢\u0006\u0002\u0010FR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006G"}, d2 = {"Lcom/bytedance/android/live/browser/IJsBridgeService;", "", "safeHostList", "", "", "getSafeHostList", "()Ljava/util/List;", "createJsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "activity", "Landroid/app/Activity;", "webView", "Landroid/webkit/WebView;", "webViewClient", "Landroid/webkit/WebViewClient;", "webChromeClient", "Landroid/webkit/WebChromeClient;", "type", "", "bridgeImpl", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "getNewCurrentState", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IStateObserver;", "url", "jsBridgeManager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "initPermissionCheck", "", "provideBridgeSupportWidgetClass", "Ljava/lang/Class;", "T", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "provideClipMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "view", "Landroid/view/View;", "provideCloseAndOpenMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "dialogFragment", "Landroidx/fragment/app/DialogFragment;", "provideCloseMethod", "provideDefaultStatefulMethods", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "registerPolicy", "Lcom/bytedance/android/annie/api/bridge/RegisterPolicy;", "provideDefaultStatelessMethods", "provideStateFulFragmentMethods", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "fragment", "Landroidx/fragment/app/Fragment;", "registerAnnieFactory", "Lio/reactivex/Observable;", "annieFactory", "Lcom/bytedance/android/annie/api/bridge/BaseJSBridgeMethodFactory;", "registerExternalMethodFactory", "factory", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "registerJsEventSubscriber", "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "eventName", "registerState", "registerXBridgeMethods", "sendEventToAllJsBridges", NotificationCompat.CATEGORY_EVENT, "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IJsBridgeService {
    IJsBridgeManager a(Activity activity, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient, int i);

    IJsBridgeManager a(Activity activity, com.bytedance.ies.web.jsbridge2.b bVar, int i);

    IJsBridgeManager a(ILiveHybridContainer iLiveHybridContainer, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient, int i);

    IJsBridgeManager a(ILiveHybridContainer iLiveHybridContainer, com.bytedance.ies.web.jsbridge2.b bVar, int i);

    IStateObservingService.c a(String str, IJSBridgeManager iJSBridgeManager);

    com.bytedance.ies.web.jsbridge2.e<?, ?> a(View view);

    com.bytedance.ies.web.jsbridge2.f<?, ?> a(DialogFragment dialogFragment);

    Observable<kotlin.ab> a(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory);

    Observable<kotlin.ab> a(BaseJsBridgeMethodFactory baseJsBridgeMethodFactory);

    Observable<SubscriberJsEvent> a(String str);

    List<String> a();

    Map<String, FragmentStateFulProvider<? extends com.bytedance.ies.web.jsbridge2.e<?, ?>>> a(Fragment fragment);

    Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> a(com.bytedance.ies.web.jsbridge2.y yVar, RegisterPolicy registerPolicy);

    void a(IJSBridgeManager iJSBridgeManager);

    <T> void a(String str, T t);

    com.bytedance.ies.web.jsbridge2.f<?, ?> b(DialogFragment dialogFragment);

    Map<String, e.b> b(com.bytedance.ies.web.jsbridge2.y yVar, RegisterPolicy registerPolicy);

    void b();

    <T extends LiveRecyclableWidget> Class<T> c();

    void d();

    /* compiled from: IJsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.q$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static /* synthetic */ Map a(IJsBridgeService iJsBridgeService, com.bytedance.ies.web.jsbridge2.y yVar, RegisterPolicy registerPolicy, int i, Object obj) {
            IJsBridgeService iJsBridgeService2 = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideDefaultStatefulMethods");
            }
            if ((i & 2) != 0) {
                registerPolicy = RegisterPolicy.DEFAULT;
            }
            return iJsBridgeService2.b(yVar, registerPolicy);
        }
    }
}
