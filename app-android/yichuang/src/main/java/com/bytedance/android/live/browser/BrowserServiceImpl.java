package com.bytedance.android.live.browser;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.api.monitor.ICommonLifecycle;
import com.bytedance.android.annie.service.setting.IAnnieSettingService;
import com.bytedance.android.brick.runtime.BrickDynamicProxy;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.bytedance.android.live.browser.jsbridge.event.WebDialogShowEvent;
import com.bytedance.android.live.browser.mointor.LiveWebViewMonitorInnerHelper;
import com.bytedance.android.live.browser.utils.OnCreateContainerEvent;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.browser.webview.fragment.WebDialogBuilder;
import com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper;
import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ax;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.config.TTLiveWebOfflineConfig;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: BrowserServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u0093\u00012\u00020\u0001:\u0002\u0093\u0001B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u001e\u0010&\u001a\u00020\u001d2\u0014\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020*0)0(H\u0016J\u0010\u0010+\u001a\u00020#2\u0006\u0010\"\u001a\u00020#H\u0016J\u0018\u0010,\u001a\u00020-2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010.\u001a\u00020/2\u0006\u0010\"\u001a\u00020#H\u0016J$\u00100\u001a\u00020/2\u0006\u0010\"\u001a\u00020#2\b\u00101\u001a\u0004\u0018\u00010#2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0010\u00104\u001a\u00020/2\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J \u00109\u001a\u00020:2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010;\u001a\u00020#H\u0016J\u0018\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0016J<\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010>\u001a\u00020?2\u0006\u0010D\u001a\u00020E2\u0006\u0010\"\u001a\u00020#2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020#2\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J<\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010>\u001a\u00020?2\u0006\u0010D\u001a\u00020E2\u0006\u0010\"\u001a\u00020#2\u0006\u0010K\u001a\u00020%2\u0006\u0010F\u001a\u00020G2\b\u0010I\u001a\u0004\u0018\u00010JH\u0016JD\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010>\u001a\u00020?2\u0006\u0010\"\u001a\u00020#2\b\u0010I\u001a\u0004\u0018\u00010J2\u0016\u0010L\u001a\u0012\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010M2\u0006\u0010D\u001a\u00020EH\u0016J<\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010N\u001a\u00020O2\u0006\u0010\"\u001a\u00020#2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020#2\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J\u001a\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00107\u001a\u000208H\u0016J$\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00107\u001a\u0002082\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J4\u0010R\u001a\u00020S2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\b\u0010I\u001a\u0004\u0018\u00010J2\b\u0010T\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010U\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J\u001a\u0010V\u001a\u00020W2\u0006\u0010>\u001a\u00020?2\b\u0010X\u001a\u0004\u0018\u00010YH\u0016J$\u0010V\u001a\u00020W2\u0006\u0010>\u001a\u00020?2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0016J,\u0010V\u001a\u00020W2\u0006\u0010>\u001a\u00020?2\u0006\u0010\"\u001a\u00020#2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0016J\b\u0010\\\u001a\u00020\u001dH\u0016J\u0018\u0010]\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020#2\u0006\u0010_\u001a\u000203H\u0016J\u0010\u0010`\u001a\u00020#2\u0006\u0010\"\u001a\u00020#H\u0016J\u0012\u0010a\u001a\u0004\u0018\u00010/2\u0006\u0010b\u001a\u00020#H\u0016J$\u0010c\u001a\u0004\u0018\u00010d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010hH\u0016J$\u0010i\u001a\u0004\u0018\u00010j2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010hH\u0016J.\u0010i\u001a\u0004\u0018\u00010j2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010h2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u000e\u0010k\u001a\b\u0012\u0004\u0012\u00020m0lH\u0016J\b\u0010n\u001a\u00020\u001dH\u0016J\b\u0010o\u001a\u00020\u001dH\u0016J\b\u0010p\u001a\u00020\u001dH\u0016J.\u0010q\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010r\u001a\u00020#2\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010#0MH\u0016J\u0012\u0010s\u001a\u00020\u001d2\b\u0010t\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010u\u001a\n\u0012\u0004\u0012\u0002Hv\u0018\u00010)\"\b\b\u0000\u0010v*\u00020wH\u0016J\u001a\u0010x\u001a\n\u0012\u0004\u0012\u0002Hv\u0018\u00010)\"\b\b\u0000\u0010v*\u00020wH\u0016J\u0016\u0010y\u001a\b\u0012\u0004\u0012\u00020\u001d0z2\u0006\u0010{\u001a\u00020|H\u0016J\u0016\u0010}\u001a\b\u0012\u0004\u0012\u00020~0z2\u0006\u0010^\u001a\u00020#H\u0016J7\u0010\u007f\u001a\u00020\u001d2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\u0006\u0010\"\u001a\u00020#2\u0007\u0010\u0082\u0001\u001a\u00020#2\u0007\u0010\u0083\u0001\u001a\u00020E2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010#H\u0016J&\u0010\u0085\u0001\u001a\u00020\u001d\"\u0004\b\u0000\u0010v2\u0007\u0010\u0086\u0001\u001a\u00020#2\u0006\u0010_\u001a\u0002HvH\u0016¢\u0006\u0003\u0010\u0087\u0001J2\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010h2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016J2\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010h2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016J\u0011\u0010\u008d\u0001\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u001b\u0010\u008e\u0001\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H\u0016J\n\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0016R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0003\u001a\u0004\u0018\u00010\u0016@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u0094\u0001"}, d2 = {"Lcom/bytedance/android/live/browser/BrowserServiceImpl;", "Lcom/bytedance/android/live/browser/IBrowserService;", "()V", "<set-?>", "Lcom/bytedance/android/live/browser/IH5Service;", "h5Service", "getH5Service", "()Lcom/bytedance/android/live/browser/IH5Service;", "setH5Service", "(Lcom/bytedance/android/live/browser/IH5Service;)V", "Lcom/bytedance/android/live/browser/IJsBridgeService;", "jsBridgeService", "getJsBridgeService", "()Lcom/bytedance/android/live/browser/IJsBridgeService;", "setJsBridgeService", "(Lcom/bytedance/android/live/browser/IJsBridgeService;)V", "Lcom/bytedance/android/live/browser/ILynxService;", "lynxService", "getLynxService", "()Lcom/bytedance/android/live/browser/ILynxService;", "setLynxService", "(Lcom/bytedance/android/live/browser/ILynxService;)V", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "prefetchProcessor", "getPrefetchProcessor", "()Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "setPrefetchProcessor", "(Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;)V", "addHybridDebugTool", "", "context", "Landroid/content/Context;", "viewGroup", "Landroid/view/ViewGroup;", "url", "", "isLynx", "", "addXBridgeList", "arrayList", "Ljava/util/ArrayList;", "Ljava/lang/Class;", "", "appendCommonParams", "buildFullScreenWebPage", "Lcom/bytedance/android/live/browser/webview/IFullScreenWebPageBuilder;", "buildHostWebDialog", "Lcom/bytedance/android/live/browser/webview/fragment/IWebDialogBuilder;", "buildLynxDialog", "fallbackSchema", "data", "Lorg/json/JSONObject;", "buildWebDialog", "createBrowserFragment", "Lcom/bytedance/android/livesdkapi/base/ILiveBrowserFragment;", "bundle", "Landroid/os/Bundle;", "createFullScreenWebViewDialog", "Lcom/bytedance/android/live/core/widget/BaseDialogFragment;", "fromLabel", "createJsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "activity", "Landroid/app/Activity;", "bridgeImpl", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "createLynxComponent", "Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "presetWidth", "", "threadStrategy", "Lcom/bytedance/android/live/browser/LynxThreadStrategy;", "oriScheme", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "loadTaro", "initData", "", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "createLynxFragment", "Landroidx/fragment/app/Fragment;", "createOpenLynxComponent", "Lcom/bytedance/android/live/lynx/api/IOpenLynxComponent;", "resPrefix", "createSimpleBrowserFragment", "createWebViewRecord", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "pageFinishedListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "pageErrorListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "dismissAllWebDialogs", "enqueueEvent", "eventName", "params", "filterRequestUrl", "generateWebDialogBuilder", "scheme", "getHybridCard", "Lcom/bytedance/android/annie/api/card/HybridCard;", "uri", "Landroid/net/Uri;", "commonLifecycle", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "getHybridFragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "getOfflinePatterns", "", "Ljava/util/regex/Pattern;", "idleInit", "initAnnieGecko", "initPrefetch", "openHybridUserProfilePage", "userId", "prepareRemoteDebug", "result", "provideBridgeSupportWidgetClass", "T", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "provideTestWidgetClass", "registerExternalMethodFactory", "Lio/reactivex/Observable;", "factory", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "registerJsEventSubscriber", "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "reportLynxFetchJsbError", "lynxView", "Landroid/view/View;", "method", "statusCode", "errMsg", "sendEventToAllJsBridges", NotificationCompat.CATEGORY_EVENT, "(Ljava/lang/String;Ljava/lang/Object;)V", "showHybridDialog", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "showHybridDialogWithListener", "tryInitEnvIfNeeded", "updateAnnieSetting", "settings", "Lcom/google/gson/JsonObject;", "webViewMonitorHelper", "Lcom/bytedance/android/live/browser/webview/monitor/ILiveWebViewMonitorHelperWrapper;", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class BrowserServiceImpl implements IBrowserService {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final com.bytedance.android.live.browser.di.j diComponent;
    public IH5Service h5Service;
    public IJsBridgeService jsBridgeService;
    public ILynxService lynxService;
    private IPrefetchProcessor prefetchProcessor;

    public BrowserServiceImpl() {
        InvocationHandler invocationHandler = (InvocationHandler) ZeusTransformUtils.preCheckCast(b.f2386a, InvocationHandler.class, "com.byted.broadcast.lite");
        BrickDynamicProxy.f1923a.b(ILynxService.class, invocationHandler);
        BrickDynamicProxy.f1923a.b(IInnerToolService.class, invocationHandler);
        com.bytedance.android.live.m.e.a(IBrowserService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.m.e.a(IExternalBrowserService.class, (IService) ZeusTransformUtils.preCheckCast(new ExternalBrowserService(), IService.class, "com.byted.broadcast.lite"));
        diComponent.a(this);
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        iJsBridgeService.b();
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        iH5Service.c();
    }

    public final IPrefetchProcessor getPrefetchProcessor() {
        return this.prefetchProcessor;
    }

    @Inject
    public final void setPrefetchProcessor(IPrefetchProcessor iPrefetchProcessor) {
        this.prefetchProcessor = (IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, "com.byted.broadcast.lite");
    }

    public final IJsBridgeService getJsBridgeService() {
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        return iJsBridgeService;
    }

    @Inject
    public final void setJsBridgeService(IJsBridgeService iJsBridgeService) {
        IJsBridgeService iJsBridgeService2 = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iJsBridgeService2, "<set-?>");
        this.jsBridgeService = iJsBridgeService2;
    }

    public final IH5Service getH5Service() {
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        return iH5Service;
    }

    @Inject
    public final void setH5Service(IH5Service iH5Service) {
        IH5Service iH5Service2 = (IH5Service) ZeusTransformUtils.wrapperContextForParams(iH5Service, IH5Service.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iH5Service2, "<set-?>");
        this.h5Service = iH5Service2;
    }

    public final ILynxService getLynxService() {
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        return iLynxService;
    }

    @Inject
    public final void setLynxService(ILynxService iLynxService) {
        ILynxService iLynxService2 = (ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iLynxService2, "<set-?>");
        this.lynxService = iLynxService2;
    }

    /* compiled from: BrowserServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00050\u00052,\u0010\u0006\u001a(\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00070\u0007H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "proxy", "method", "Ljava/lang/reflect/Method;", "args", "", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        public static final b f2386a = new b();

        b() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            StringBuilder sb = new StringBuilder();
            sb.append("Dynamic proxy : ");
            kotlin.jvm.internal.l.b(method, "method");
            sb.append(method.getName());
            sb.append(", args: ");
            sb.append(objArr);
            com.bytedance.android.live.core.b.a.d("Brick", sb.toString());
            return com.bytedance.android.brick.runtime.c.a(method);
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebViewRecord createWebViewRecord(Activity activity, IBrowserService.d dVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IBrowserService.d dVar2 = (IBrowserService.d) ZeusTransformUtils.wrapperContextForParams(dVar, IBrowserService.d.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        return iH5Service.a(activity2, dVar2, (IBrowserService.c) null);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebViewRecord createWebViewRecord(Activity activity, IBrowserService.d dVar, IBrowserService.c cVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IBrowserService.d dVar2 = (IBrowserService.d) ZeusTransformUtils.wrapperContextForParams(dVar, IBrowserService.d.class, "com.byted.broadcast.lite");
        IBrowserService.c cVar2 = (IBrowserService.c) ZeusTransformUtils.wrapperContextForParams(cVar, IBrowserService.c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        return iH5Service.a(activity2, dVar2, cVar2);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public com.bytedance.android.live.lynx.a.a createLynxComponent(Activity activity, int i, String str, boolean z, LynxThreadStrategy lynxThreadStrategy, LynxCallback lynxCallback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(lynxThreadStrategy, "threadStrategy");
        return createLynxComponent(activity2, i, str, lynxThreadStrategy, "", lynxCallback);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public com.bytedance.android.live.lynx.a.b createOpenLynxComponent(Context context, int i, LynxThreadStrategy lynxThreadStrategy, LynxCallback lynxCallback, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(lynxThreadStrategy, "threadStrategy");
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        return iLynxService.a(context2, Integer.valueOf(i), lynxThreadStrategy, lynxCallback, str);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public com.bytedance.android.live.lynx.a.a createLynxComponent(Activity activity, int i, String str, LynxThreadStrategy lynxThreadStrategy, String str2, LynxCallback lynxCallback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(lynxThreadStrategy, "threadStrategy");
        kotlin.jvm.internal.l.d(str2, "oriScheme");
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        return iLynxService.a(activity2, Integer.valueOf(i), str, lynxThreadStrategy, str2, lynxCallback);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public com.bytedance.android.live.lynx.a.a createLynxComponent(ILiveHybridContainer iLiveHybridContainer, String str, int i, LynxThreadStrategy lynxThreadStrategy, String str2, LynxCallback lynxCallback) {
        ILiveHybridContainer iLiveHybridContainer2 = (ILiveHybridContainer) ZeusTransformUtils.wrapperContextForParams(iLiveHybridContainer, ILiveHybridContainer.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iLiveHybridContainer2, "container");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(lynxThreadStrategy, "threadStrategy");
        kotlin.jvm.internal.l.d(str2, "oriScheme");
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        return iLynxService.a(iLiveHybridContainer2, str, Integer.valueOf(i), lynxThreadStrategy, str2, lynxCallback);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void addHybridDebugTool(Context context, ViewGroup viewGroup, String url, boolean isLynx) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(viewGroup, "viewGroup");
        kotlin.jvm.internal.l.d(url, "url");
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        iLynxService.a(context2, viewGroup, url, isLynx);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void dismissAllWebDialogs() {
        Annie.a((Activity) null, 1, (Object) null);
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        iH5Service.b();
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void initPrefetch() {
        IPrefetchProcessor iPrefetchProcessor = this.prefetchProcessor;
        if (iPrefetchProcessor != null) {
            iPrefetchProcessor.a();
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebDialogBuilder buildWebDialog(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        IPrefetchProcessor iPrefetchProcessor = this.prefetchProcessor;
        if (iPrefetchProcessor != null) {
            iPrefetchProcessor.a(str);
        }
        return new WebDialogBuilder(str).a(BaseHybridParamVo.b.H5);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebDialogBuilder buildHostWebDialog(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        return new WebDialogBuilder(str).a(BaseHybridParamVo.b.HOST_H5);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public com.bytedance.android.live.lynx.a.a createLynxComponent(Activity activity, String str, LynxCallback lynxCallback, Map<String, ? extends Object> map, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(str, "url");
        IPrefetchProcessor iPrefetchProcessor = this.prefetchProcessor;
        if (iPrefetchProcessor != null) {
            iPrefetchProcessor.a(str);
        }
        com.bytedance.android.live.lynx.a.a createLynxComponent = createLynxComponent(activity2, i, str, false, LynxThreadStrategy.ALL_ON_UI, lynxCallback);
        if (createLynxComponent != null) {
            createLynxComponent.a(str, map2);
        }
        return createLynxComponent;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebViewRecord createWebViewRecord(Activity activity, String str, IBrowserService.d dVar, IBrowserService.c cVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IBrowserService.d dVar2 = (IBrowserService.d) ZeusTransformUtils.wrapperContextForParams(dVar, IBrowserService.d.class, "com.byted.broadcast.lite");
        IBrowserService.c cVar2 = (IBrowserService.c) ZeusTransformUtils.wrapperContextForParams(cVar, IBrowserService.c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(str, "url");
        IPrefetchProcessor iPrefetchProcessor = this.prefetchProcessor;
        if (iPrefetchProcessor != null) {
            iPrefetchProcessor.a(str);
        }
        return createWebViewRecord(activity2, dVar2, cVar2);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebDialogBuilder buildLynxDialog(String str, String str2, JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(str, "url");
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_LYNX_ADD_COMMON_PARAM;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_LYNX_ADD_COMMON_PARAM");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…NX_ADD_COMMON_PARAM.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            IH5Service iH5Service = this.h5Service;
            if (iH5Service == null) {
                kotlin.jvm.internal.l.c("h5Service");
            }
            str = iH5Service.a(str);
        }
        IPrefetchProcessor iPrefetchProcessor = this.prefetchProcessor;
        if (iPrefetchProcessor != null) {
            iPrefetchProcessor.a(str);
        }
        return new WebDialogBuilder(str, str2, jSONObject).a(BaseHybridParamVo.b.LYNX);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebDialogBuilder generateWebDialogBuilder(String str) {
        IWebDialogBuilder buildWebDialog;
        IWebDialogBuilder g;
        kotlin.jvm.internal.l.d(str, "scheme");
        try {
            Uri parse = Uri.parse(str);
            kotlin.jvm.internal.l.b(parse, "uri");
            String host = parse.getHost();
            String queryParameter = parse.getQueryParameter("url");
            if (queryParameter != null) {
                kotlin.jvm.internal.l.b(queryParameter, "uri.getQueryParameter(\"url\") ?: return null");
                if (kotlin.jvm.internal.l.a(host, "webcast_lynxview")) {
                    buildWebDialog = buildLynxDialog(queryParameter, parse.getQueryParameter("fallback_url"), null);
                } else {
                    buildWebDialog = buildWebDialog(queryParameter);
                }
                String a2 = ax.a(parse, "type", "bottom");
                if (kotlin.jvm.internal.l.a(ax.a(parse, "gravity", "bottom"), "bottom")) {
                    g = buildWebDialog.a(ax.a(parse, "radius", 8), ax.a(parse, "radius", 8), 0, 0).g(80);
                } else {
                    g = buildWebDialog.f(ax.a(parse, "radius", 8)).g(17);
                }
                return g.d(ax.a(parse, "height", IBrowserService.DEFAULT_HALF_SCREEN_HEIGHT_DP_PORTRAIT)).c(ax.a(parse, "width", (int) an.e(an.b()))).e(ax.a(parse, "margin", 0)).a(ax.a(parse, "height_percent", 0)).b(ax.a(parse, "width_percent", 0)).j(ax.a(parse, "rate_height", -1)).k(ax.a(parse, "pull_down_indicator_not_show", 1) == 1).k(ax.a(parse, "pull_down_height", 0)).h(ax.a(parse, "show_back", 0) == 1).g(ax.a(parse, "show_close", 0) == 1).i(ax.a(parse, "pull_down_close", 0) == 1).b(ax.a(parse, "landscape_custom_height", 0) == 1).c(ax.a(parse, "landscape_custom_width", 0) == 1).i(ax.a(parse, "lynx_thread", 0)).l(ax.a(parse, "window_floating", 1) == 1).m(ax.a(parse, "abandon_coordinate", 0) == 1).n(ax.a(parse, "enable_lynx_bg", 0) == 1).d(str).c(a2);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IFullScreenWebPageBuilder buildFullScreenWebPage(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "url");
        IPrefetchProcessor iPrefetchProcessor = this.prefetchProcessor;
        if (iPrefetchProcessor != null) {
            iPrefetchProcessor.a(str);
        }
        OnCreateContainerEvent.a();
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        return iH5Service.b(context2, str);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public ILiveBrowserFragment createBrowserFragment(Bundle bundle) {
        kotlin.jvm.internal.l.d(bundle, "bundle");
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        return iH5Service.a(bundle);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public Fragment createLynxFragment(Context context, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(bundle, "bundle");
        HybridFragment hybridFragment = null;
        if (bundle.getBoolean("use_annie")) {
            String string = bundle.getString("original_scheme");
            if (string != null) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite");
                int i = 1;
                if (!(!(charSequence == null || kotlin.e.n.a(charSequence)))) {
                    string = null;
                }
                if (string != null) {
                    Uri parse = Uri.parse(string);
                    kotlin.jvm.internal.l.b(parse, "Uri.parse(it)");
                    hybridFragment = getHybridFragment(context2, parse, (CommonLifecycle) ZeusTransformUtils.preCheckCast(new AnnieLifecycleProxy(hybridFragment, i, hybridFragment), CommonLifecycle.class, "com.byted.broadcast.lite"));
                }
            }
            return (Fragment) ZeusTransformUtils.preCheckCast(hybridFragment, Fragment.class, "com.byted.broadcast.lite");
        }
        return createLynxFragment(context2, bundle, null);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public Fragment createLynxFragment(Context context, Bundle bundle, LynxCallback lynxCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(bundle, "bundle");
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        return iLynxService.a(context2, bundle, lynxCallback);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public <T extends LiveRecyclableWidget> Class<T> provideTestWidgetClass() {
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        return iLynxService.b();
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public <T extends LiveRecyclableWidget> Class<T> provideBridgeSupportWidgetClass() {
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        return iJsBridgeService.c();
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void tryInitEnvIfNeeded(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        iLynxService.a(context2);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public <T> void sendEventToAllJsBridges(String event, T params) {
        kotlin.jvm.internal.l.d(event, NotificationCompat.CATEGORY_EVENT);
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        iJsBridgeService.a(event, (String) params);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public ILiveWebViewMonitorHelperWrapper webViewMonitorHelper() {
        return (ILiveWebViewMonitorHelperWrapper) ZeusTransformUtils.preCheckCast(LiveWebViewMonitorInnerHelper.f2460b, ILiveWebViewMonitorHelperWrapper.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public Observable<kotlin.ab> registerExternalMethodFactory(BaseJsBridgeMethodFactory baseJsBridgeMethodFactory) {
        kotlin.jvm.internal.l.d(baseJsBridgeMethodFactory, "factory");
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        return iJsBridgeService.a(baseJsBridgeMethodFactory);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public Observable<SubscriberJsEvent> registerJsEventSubscriber(String eventName) {
        kotlin.jvm.internal.l.d(eventName, "eventName");
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        return iJsBridgeService.a(eventName);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public com.bytedance.android.live.core.widget.a createFullScreenWebViewDialog(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(str2, "fromLabel");
        IPrefetchProcessor iPrefetchProcessor = this.prefetchProcessor;
        if (iPrefetchProcessor != null) {
            iPrefetchProcessor.a(str);
        }
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        return iH5Service.a(context2, str, str2);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public String filterRequestUrl(String url) {
        kotlin.jvm.internal.l.d(url, "url");
        String a2 = com.bytedance.android.live.browser.jsbridge.b.a(url);
        kotlin.jvm.internal.l.b(a2, "ApiHookImpl.filterRequestUrl(url)");
        return a2;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public String appendCommonParams(String url) {
        kotlin.jvm.internal.l.d(url, "url");
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        return iH5Service.a(url);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IJsBridgeManager createJsBridgeManager(Activity activity, com.bytedance.ies.web.jsbridge2.b bVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(bVar, "bridgeImpl");
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        return iJsBridgeService.a(activity2, bVar, 1);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void idleInit() {
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        iH5Service.c();
    }

    /* compiled from: BrowserServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/browser/BrowserServiceImpl$Companion;", "", "()V", "diComponent", "Lcom/bytedance/android/live/browser/di/_HybridComponent;", "getDiComponent", "()Lcom/bytedance/android/live/browser/di/_HybridComponent;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.BrowserServiceImpl$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final com.bytedance.android.live.browser.di.j a() {
            return BrowserServiceImpl.diComponent;
        }
    }

    static {
        com.bytedance.android.live.browser.di.j a2 = com.bytedance.android.live.browser.di.a.a();
        kotlin.jvm.internal.l.b(a2, "Dagger_HybridComponent.create()");
        diComponent = a2;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void addXBridgeList(ArrayList<Class<? extends Object>> arrayList) {
        kotlin.jvm.internal.l.d(arrayList, "arrayList");
        JsBridgeUtils.f3143a.a(arrayList);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void enqueueEvent(String eventName, JSONObject params) {
        kotlin.jvm.internal.l.d(eventName, "eventName");
        kotlin.jvm.internal.l.d(params, "params");
        com.bytedance.ies.xbridge.c.b.a(new com.bytedance.ies.xbridge.c.a(eventName, System.currentTimeMillis(), (com.bytedance.ies.xbridge.n) ZeusTransformUtils.preCheckCast(new com.bytedance.ies.xbridge.model.a.a.d(params), com.bytedance.ies.xbridge.n.class, "com.byted.broadcast.lite")));
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public ILiveBrowserFragment createSimpleBrowserFragment(Bundle bundle) {
        kotlin.jvm.internal.l.d(bundle, "bundle");
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        return iH5Service.b(bundle);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public List<Pattern> getOfflinePatterns() {
        List<Pattern> offlinePatterns = TTLiveWebOfflineConfig.getOfflinePatterns();
        kotlin.jvm.internal.l.b(offlinePatterns, "TTLiveWebOfflineConfig.getOfflinePatterns()");
        return offlinePatterns;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void reportLynxFetchJsbError(View lynxView, String url, String method, int statusCode, String errMsg) {
        kotlin.jvm.internal.l.d(lynxView, "lynxView");
        kotlin.jvm.internal.l.d(url, "url");
        kotlin.jvm.internal.l.d(method, "method");
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        if (iLynxService != null) {
            iLynxService.a(lynxView, url, method, statusCode, errMsg);
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle, DialogInterface.OnDismissListener onDismissListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(uri, "uri");
        OnCreateContainerEvent.b();
        return showHybridDialogWithListener(context2, uri, commonLifecycle, onDismissListener2);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public HybridDialog showHybridDialogWithListener(Context context, Uri uri, CommonLifecycle commonLifecycle, DialogInterface.OnDismissListener onDismissListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(uri, "uri");
        AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        annieInitHelper.a(iJsBridgeService, iLynxService, iH5Service, this.prefetchProcessor);
        AnnieInitHelper.f2400a.a(context2);
        HybridDialog a2 = Annie.a(context2, uri, (ICommonLifecycle) ZeusTransformUtils.preCheckCast(commonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite"));
        if (a2 == null) {
            return null;
        }
        a2.a((HybridDialog.a) ZeusTransformUtils.preCheckCast(new c(a2, uri, onDismissListener2), HybridDialog.a.class, "com.byted.broadcast.lite"));
        return a2;
    }

    /* compiled from: BrowserServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/browser/BrowserServiceImpl$showHybridDialogWithListener$1$1", "Lcom/bytedance/android/annie/api/container/HybridDialog$IDialogActionListener;", "onDismiss", "", "onShow", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements HybridDialog.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HybridDialog f2387a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Uri f2388b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ DialogInterface.OnDismissListener f2389c;

        c(HybridDialog hybridDialog, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
            DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
            this.f2387a = hybridDialog;
            this.f2388b = uri;
            this.f2389c = onDismissListener2;
        }

        @Override // com.bytedance.android.annie.api.container.HybridDialog.a
        public void a() {
            com.bytedance.android.livesdk.c.a().b();
            com.bytedance.android.livesdk.ak.a.a().a(new WebDialogShowEvent(this.f2388b.getQueryParameter("url")));
        }

        @Override // com.bytedance.android.annie.api.container.HybridDialog.a
        public void b() {
            DialogInterface.OnDismissListener onDismissListener = this.f2389c;
            if (onDismissListener != null) {
                onDismissListener.onDismiss((DialogInterface) ZeusTransformUtils.preCheckCast(this.f2387a.getDialog(), DialogInterface.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.livesdk.c.a().c();
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(uri, "uri");
        AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        annieInitHelper.a(iJsBridgeService, iLynxService, iH5Service, this.prefetchProcessor);
        AnnieInitHelper.f2400a.a(context2);
        return Annie.a(context2, uri, commonLifecycle);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(uri, "uri");
        return getHybridFragment(context2, uri, commonLifecycle, null);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(uri, "uri");
        AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
        IJsBridgeService iJsBridgeService = this.jsBridgeService;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        IH5Service iH5Service = this.h5Service;
        if (iH5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        annieInitHelper.a(iJsBridgeService, iLynxService, iH5Service, this.prefetchProcessor);
        AnnieInitHelper.f2400a.a(context2);
        return Annie.a(uri, (ICommonLifecycle) ZeusTransformUtils.preCheckCast(commonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite"), bundle);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void openHybridUserProfilePage(Context context, String userId, Map<String, String> data) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(data, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(userId, "userId");
        kotlin.jvm.internal.l.d(map, "data");
        Bundle bundle = new Bundle();
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_PROFILE_LYNX_URL;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PROFILE_LYNX_URL");
        String str = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
        bundle.putBoolean("use_annie", true);
        String queryParameter = Uri.parse(str).getQueryParameter("url");
        String uri = Uri.parse(queryParameter).buildUpon().appendQueryParameter("target_user_open_id", userId).build().toString();
        kotlin.jvm.internal.l.b(uri, "Uri.parse(originUrl)\n   …)\n            .toString()");
        kotlin.jvm.internal.l.b(str, "scheme");
        String encode = Uri.encode(queryParameter);
        kotlin.jvm.internal.l.b(encode, "Uri.encode(originUrl)");
        String encode2 = Uri.encode(uri);
        kotlin.jvm.internal.l.b(encode2, "Uri.encode(newUrl)");
        String a2 = kotlin.e.n.a(str, encode, encode2, false, 4, (Object) null);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema(context2, Uri.parse(a2));
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void initAnnieGecko() {
        AnnieInitHelper.f2400a.a();
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void updateAnnieSetting(Context context, JsonObject settings) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(settings, "settings");
        ((IAnnieSettingService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IAnnieSettingService.class), IAnnieSettingService.class, "com.byted.broadcast.lite")).a(context2, settings);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void prepareRemoteDebug(String result) {
        ILynxService iLynxService = this.lynxService;
        if (iLynxService == null) {
            kotlin.jvm.internal.l.c("lynxService");
        }
        iLynxService.a(result);
    }
}
