package com.bytedance.android.live.browser;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper;
import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: IBrowserService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 y2\u00020\u0001:\u0005yz{|}J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u001e\u0010\f\u001a\u00020\u00032\u0014\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f0\u000eH&J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH'J&\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H'J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH'J \u0010\u001f\u001a\u00020 2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010!\u001a\u00020\tH'J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H&JB\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020+2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u000100H'JB\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020+2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u00101\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u000100H'JF\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010$\u001a\u00020%2\u0006\u0010\b\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u0001002\u0018\b\u0002\u00102\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u0001032\u0006\u0010*\u001a\u00020+H'JB\u0010(\u001a\u0004\u0018\u00010)2\u0006\u00104\u001a\u0002052\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u000100H'J\u001a\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH'J$\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u000100H'J8\u00108\u001a\u0002092\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u0001002\b\u0010:\u001a\u0004\u0018\u00010\tH'J\u0010\u0010;\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH'J\u001a\u0010<\u001a\u00020=2\u0006\u0010$\u001a\u00020%2\b\u0010>\u001a\u0004\u0018\u00010?H'J&\u0010<\u001a\u00020=2\u0006\u0010$\u001a\u00020%2\b\u0010>\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010AH'J.\u0010<\u001a\u00020=2\u0006\u0010$\u001a\u00020%2\u0006\u0010\b\u001a\u00020\t2\b\u0010>\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010AH'J\b\u0010B\u001a\u00020\u0003H&J\u0018\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020\u0019H&J\u0010\u0010F\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH'J\u0012\u0010G\u001a\u0004\u0018\u00010\u00152\u0006\u0010H\u001a\u00020\tH'J&\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010K\u001a\u00020L2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010NH&J&\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010K\u001a\u00020L2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010NH&J2\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010K\u001a\u00020L2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J\u000e\u0010Q\u001a\b\u0012\u0004\u0012\u00020S0RH&J\b\u0010T\u001a\u00020\u0003H&J\b\u0010U\u001a\u00020\u0003H&J\b\u0010V\u001a\u00020\u0003H&J.\u0010W\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\t2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t03H&J\u0012\u0010Y\u001a\u00020\u00032\b\u0010Z\u001a\u0004\u0018\u00010\tH&J\u001a\u0010[\u001a\n\u0012\u0004\u0012\u0002H\\\u0018\u00010\u000f\"\b\b\u0000\u0010\\*\u00020]H&J\u001a\u0010^\u001a\n\u0012\u0004\u0012\u0002H\\\u0018\u00010\u000f\"\b\b\u0000\u0010\\*\u00020]H&J\u0016\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00030`2\u0006\u0010a\u001a\u00020bH'J\u0016\u0010c\u001a\b\u0012\u0004\u0012\u00020d0`2\u0006\u0010D\u001a\u00020\tH&J2\u0010e\u001a\u00020\u00032\u0006\u0010f\u001a\u00020g2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010h\u001a\u00020\t2\u0006\u0010i\u001a\u00020+2\b\u0010j\u001a\u0004\u0018\u00010\tH&J#\u0010k\u001a\u00020\u0003\"\u0004\b\u0000\u0010\\2\u0006\u0010l\u001a\u00020\t2\u0006\u0010E\u001a\u0002H\\H&¢\u0006\u0002\u0010mJ2\u0010n\u001a\u0004\u0018\u00010o2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010K\u001a\u00020L2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010p\u001a\u0004\u0018\u00010qH&J0\u0010r\u001a\u0004\u0018\u00010o2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010K\u001a\u00020L2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010N2\b\u0010p\u001a\u0004\u0018\u00010qH&J\u0010\u0010s\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010u\u001a\u00020vH&J\b\u0010w\u001a\u00020xH&¨\u0006~"}, d2 = {"Lcom/bytedance/android/live/browser/IBrowserService;", "Lcom/bytedance/android/live/base/IService;", "addHybridDebugTool", "", "context", "Landroid/content/Context;", "viewGroup", "Landroid/view/ViewGroup;", "url", "", "isLynx", "", "addXBridgeList", "arrayList", "Ljava/util/ArrayList;", "Ljava/lang/Class;", "", "appendCommonParams", "buildFullScreenWebPage", "Lcom/bytedance/android/live/browser/webview/IFullScreenWebPageBuilder;", "buildHostWebDialog", "Lcom/bytedance/android/live/browser/webview/fragment/IWebDialogBuilder;", "buildLynxDialog", "fallbackSchema", "data", "Lorg/json/JSONObject;", "buildWebDialog", "createBrowserFragment", "Lcom/bytedance/android/livesdkapi/base/ILiveBrowserFragment;", "bundle", "Landroid/os/Bundle;", "createFullScreenWebViewDialog", "Lcom/bytedance/android/live/core/widget/BaseDialogFragment;", "fromLabel", "createJsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "activity", "Landroid/app/Activity;", "bridgeImpl", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "createLynxComponent", "Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "presetWidth", "", "threadStrategy", "Lcom/bytedance/android/live/browser/LynxThreadStrategy;", "oriScheme", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "loadTaro", "initData", "", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "createLynxFragment", "Landroidx/fragment/app/Fragment;", "createOpenLynxComponent", "Lcom/bytedance/android/live/lynx/api/IOpenLynxComponent;", "resPrefix", "createSimpleBrowserFragment", "createWebViewRecord", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "pageFinishedListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "pageErrorListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "dismissAllWebDialogs", "enqueueEvent", "eventName", "params", "filterRequestUrl", "generateWebDialogBuilder", "scheme", "getHybridCard", "Lcom/bytedance/android/annie/api/card/HybridCard;", "uri", "Landroid/net/Uri;", "commonLifecycle", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "getHybridFragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "getOfflinePatterns", "", "Ljava/util/regex/Pattern;", "idleInit", "initAnnieGecko", "initPrefetch", "openHybridUserProfilePage", "userId", "prepareRemoteDebug", "result", "provideBridgeSupportWidgetClass", "T", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "provideTestWidgetClass", "registerExternalMethodFactory", "Lio/reactivex/Observable;", "factory", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "registerJsEventSubscriber", "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "reportLynxFetchJsbError", "lynxView", "Landroid/view/View;", "method", "statusCode", "errMsg", "sendEventToAllJsBridges", NotificationCompat.CATEGORY_EVENT, "(Ljava/lang/String;Ljava/lang/Object;)V", "showHybridDialog", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "showHybridDialogWithListener", "tryInitEnvIfNeeded", "updateAnnieSetting", "settings", "Lcom/google/gson/JsonObject;", "webViewMonitorHelper", "Lcom/bytedance/android/live/browser/webview/monitor/ILiveWebViewMonitorHelperWrapper;", "Companion", "HybridPageErrorListener", "HybridPageFinishListener", "PageErrorListener", "PageFinishedListener", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IBrowserService extends IService {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f2399a;
    public static final int DEFAULT_HALF_SCREEN_HEIGHT_DP_LANDSCAPE = 320;
    public static final int DEFAULT_HALF_SCREEN_HEIGHT_DP_PORTRAIT = 400;
    public static final int DEFAULT_HALF_SCREEN_RADIUS_DP = 8;
    public static final int DEFAULT_HALF_SCREEN_WIDTH_DP_LANDSCAPE = 240;
    public static final int DEFAULT_HALF_SCREEN_WIDTH_DP_PORTRAIT = 300;

    /* compiled from: IBrowserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "", "onReceiveError", "", "webView", "Landroid/webkit/WebView;", "url", "", NotificationCompat.CATEGORY_MESSAGE, "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void onReceiveError(WebView webView, String url, String msg);
    }

    /* compiled from: IBrowserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "", "onPageFinished", "", "webView", "Landroid/webkit/WebView;", "url", "", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d {
        void onPageFinished(WebView webView, String url);
    }

    void addHybridDebugTool(Context context, ViewGroup viewGroup, String url, boolean isLynx);

    void addXBridgeList(ArrayList<Class<? extends Object>> arrayList);

    String appendCommonParams(String url);

    @Deprecated(message = "新增代码勿用此方法")
    IFullScreenWebPageBuilder buildFullScreenWebPage(Context context, String str);

    @Deprecated(message = "新增代码勿用此方法")
    IWebDialogBuilder buildHostWebDialog(String str);

    @Deprecated(message = "新增代码勿用此方法")
    IWebDialogBuilder buildLynxDialog(String str, String str2, JSONObject jSONObject);

    @Deprecated(message = "新增代码勿用此方法")
    IWebDialogBuilder buildWebDialog(String str);

    @Deprecated(message = "新增代码勿用此方法")
    ILiveBrowserFragment createBrowserFragment(Bundle bundle);

    @Deprecated(message = "新增代码勿用此方法")
    com.bytedance.android.live.core.widget.a createFullScreenWebViewDialog(Context context, String str, String str2);

    IJsBridgeManager createJsBridgeManager(Activity activity, com.bytedance.ies.web.jsbridge2.b bVar);

    @Deprecated(message = "新增代码勿用此方法")
    com.bytedance.android.live.lynx.a.a createLynxComponent(Activity activity, int i, String str, LynxThreadStrategy lynxThreadStrategy, String str2, LynxCallback lynxCallback);

    @Deprecated(message = "新增代码勿用此方法")
    com.bytedance.android.live.lynx.a.a createLynxComponent(Activity activity, int i, String str, boolean z, LynxThreadStrategy lynxThreadStrategy, LynxCallback lynxCallback);

    @Deprecated(message = "新增代码勿用此方法")
    com.bytedance.android.live.lynx.a.a createLynxComponent(Activity activity, String str, LynxCallback lynxCallback, Map<String, ? extends Object> map, int i);

    @Deprecated(message = "新增代码勿用此方法")
    com.bytedance.android.live.lynx.a.a createLynxComponent(ILiveHybridContainer iLiveHybridContainer, String str, int i, LynxThreadStrategy lynxThreadStrategy, String str2, LynxCallback lynxCallback);

    @Deprecated(message = "新增代码勿用此方法")
    Fragment createLynxFragment(Context context, Bundle bundle);

    @Deprecated(message = "新增代码勿用此方法")
    Fragment createLynxFragment(Context context, Bundle bundle, LynxCallback lynxCallback);

    @Deprecated(message = "新增代码勿用此方法")
    com.bytedance.android.live.lynx.a.b createOpenLynxComponent(Context context, int i, LynxThreadStrategy lynxThreadStrategy, LynxCallback lynxCallback, String str);

    @Deprecated(message = "新增代码勿用此方法")
    ILiveBrowserFragment createSimpleBrowserFragment(Bundle bundle);

    @Deprecated(message = "新增代码勿用此方法")
    IWebViewRecord createWebViewRecord(Activity activity, d dVar);

    @Deprecated(message = "新增代码勿用此方法")
    IWebViewRecord createWebViewRecord(Activity activity, d dVar, c cVar);

    @Deprecated(message = "新增代码勿用此方法")
    IWebViewRecord createWebViewRecord(Activity activity, String str, d dVar, c cVar);

    void dismissAllWebDialogs();

    void enqueueEvent(String eventName, JSONObject params);

    @Deprecated(message = "新增代码勿用此方法")
    String filterRequestUrl(String url);

    IWebDialogBuilder generateWebDialogBuilder(String str);

    HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle);

    HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle);

    HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle);

    List<Pattern> getOfflinePatterns();

    void idleInit();

    void initAnnieGecko();

    void initPrefetch();

    void openHybridUserProfilePage(Context context, String userId, Map<String, String> data);

    void prepareRemoteDebug(String result);

    <T extends LiveRecyclableWidget> Class<T> provideBridgeSupportWidgetClass();

    <T extends LiveRecyclableWidget> Class<T> provideTestWidgetClass();

    Observable<kotlin.ab> registerExternalMethodFactory(BaseJsBridgeMethodFactory baseJsBridgeMethodFactory);

    Observable<SubscriberJsEvent> registerJsEventSubscriber(String eventName);

    void reportLynxFetchJsbError(View lynxView, String url, String method, int statusCode, String errMsg);

    <T> void sendEventToAllJsBridges(String event, T params);

    HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle, DialogInterface.OnDismissListener onDismissListener);

    HybridDialog showHybridDialogWithListener(Context context, Uri uri, CommonLifecycle commonLifecycle, DialogInterface.OnDismissListener onDismissListener);

    void tryInitEnvIfNeeded(Context context);

    void updateAnnieSetting(Context context, JsonObject settings);

    ILiveWebViewMonitorHelperWrapper webViewMonitorHelper();

    /* compiled from: IBrowserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/IBrowserService$Companion;", "", "()V", "DEFAULT_HALF_SCREEN_HEIGHT_DP_LANDSCAPE", "", "DEFAULT_HALF_SCREEN_HEIGHT_DP_PORTRAIT", "DEFAULT_HALF_SCREEN_RADIUS_DP", "DEFAULT_HALF_SCREEN_WIDTH_DP_LANDSCAPE", "DEFAULT_HALF_SCREEN_WIDTH_DP_PORTRAIT", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.IBrowserService$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f2399a = new Companion();

        private Companion() {
        }
    }

    /* compiled from: IBrowserService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {
        public static /* synthetic */ com.bytedance.android.live.lynx.a.a a(IBrowserService iBrowserService, Activity activity, int i, String str, boolean z, LynxThreadStrategy lynxThreadStrategy, LynxCallback lynxCallback, int i2, Object obj) {
            IBrowserService iBrowserService2 = (IBrowserService) ZeusTransformUtils.wrapperContextForParams(iBrowserService, IBrowserService.class, "com.byted.broadcast.lite");
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            if (obj == null) {
                return iBrowserService2.createLynxComponent(activity2, (i2 & 2) != 0 ? -1 : i, str, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? LynxThreadStrategy.ALL_ON_UI : lynxThreadStrategy, lynxCallback);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLynxComponent");
        }

        public static /* synthetic */ IWebDialogBuilder a(IBrowserService iBrowserService, String str, String str2, JSONObject jSONObject, int i, Object obj) {
            IBrowserService iBrowserService2 = (IBrowserService) ZeusTransformUtils.wrapperContextForParams(iBrowserService, IBrowserService.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildLynxDialog");
            }
            if ((i & 4) != 0) {
                jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, "com.byted.broadcast.lite");
            }
            return iBrowserService2.buildLynxDialog(str, str2, jSONObject);
        }
    }
}
