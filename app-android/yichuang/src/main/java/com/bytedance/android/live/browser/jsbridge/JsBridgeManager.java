package com.bytedance.android.live.browser.jsbridge;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.jsbridge.base.IResultCode;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.bytedance.android.live.browser.jsbridge.base.ResultCodeEnumSerializer;
import com.bytedance.android.live.browser.jsbridge.newmethods.AuthPermissionMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.CallPhoneMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.CanIUseMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.CloseOpenMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.CommentMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.DialogMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.DismissFinishPageMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV2Method;
import com.bytedance.android.live.browser.jsbridge.newmethods.GetContainerIdMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.GetCurrentStateMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.LiveLoggerMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.MuteLiveRoomMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.NotificationSettingMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ObserveShakeMobileMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenCashVerifyMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenCommentPanelMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenPanelMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenTimeScheduleMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenVerifyMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ReadSettingMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.RefreshGiftPanelContentMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ResetHostVerifyMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.RoomCenterDialogMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.SetSideslipMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.SharedKVMethods;
import com.bytedance.android.live.browser.jsbridge.newmethods.ShowStikerMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.StartAnimationEventMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.SyncCertificationStatusMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.VibratePhoneMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.WebDialogPullDownCloseMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.WebDialogPullDownHeightMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.WebViewNavigationMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ZhimaMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ag;
import com.bytedance.android.live.browser.jsbridge.newmethods.ah;
import com.bytedance.android.live.browser.jsbridge.newmethods.ai;
import com.bytedance.android.live.browser.jsbridge.newmethods.al;
import com.bytedance.android.live.browser.jsbridge.newmethods.an;
import com.bytedance.android.live.browser.jsbridge.newmethods.au;
import com.bytedance.android.live.browser.jsbridge.newmethods.ax;
import com.bytedance.android.live.browser.jsbridge.newmethods.ay;
import com.bytedance.android.live.browser.jsbridge.newmethods.bb;
import com.bytedance.android.live.browser.jsbridge.newmethods.bd;
import com.bytedance.android.live.browser.jsbridge.newmethods.be;
import com.bytedance.android.live.browser.jsbridge.newmethods.bf;
import com.bytedance.android.live.browser.jsbridge.newmethods.bg;
import com.bytedance.android.live.browser.jsbridge.newmethods.bl;
import com.bytedance.android.live.browser.jsbridge.newmethods.bo;
import com.bytedance.android.live.browser.jsbridge.newmethods.bp;
import com.bytedance.android.live.browser.jsbridge.newmethods.hybrid.HybridTitleMethod;
import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.jsb.ExternalJsBridgeMethodInjector;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.web.jsbridge2.e;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.SetsKt;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: JsBridgeManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 ^2\u00020\u0001:\u0001^BC\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fBC\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u0012B3\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u0015B3\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u0016B+\b\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u0018J(\u0010>\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010>\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\n\u0010?\u001a\u0004\u0018\u00010\u0003H\u0016J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020:09H\u0016J\b\u0010A\u001a\u00020\u000eH\u0016J\u001c\u0010B\u001a\u00020\u000e2\b\u0010C\u001a\u0004\u0018\u00010:2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\b\u0010F\u001a\u00020\u000eH\u0002J\b\u0010G\u001a\u00020\u000eH\u0002J\u0014\u0010H\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020J0IH\u0003J\u001c\u0010K\u001a\u0016\u0012\u0004\u0012\u00020:\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030L0IH\u0003J\b\u0010M\u001a\u00020\u000eH\u0002J\u0010\u0010N\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020!H\u0016J\u0018\u0010P\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020:2\u0006\u0010R\u001a\u00020SH\u0016J\u0018\u0010P\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020:2\u0006\u0010T\u001a\u00020JH\u0016J0\u0010P\u001a\u00020\u000e\"\u0004\b\u0000\u0010U\"\u0004\b\u0001\u0010V2\u0006\u0010Q\u001a\u00020:2\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u0002HU\u0012\u0004\u0012\u0002HV0LH\u0016J\b\u0010W\u001a\u00020\u000eH\u0016J'\u0010X\u001a\u00020\u000e\"\b\b\u0000\u0010Y*\u00020Z2\u0006\u0010Q\u001a\u00020:2\u0006\u0010[\u001a\u0002HYH\u0016¢\u0006\u0002\u0010\\J\u0010\u0010]\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020!H\u0016R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0018\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R$\u00103\u001a\u0002022\u0006\u00101\u001a\u000202@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020:09X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006_"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/JsBridgeManager;", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "webView", "Landroid/webkit/WebView;", "webViewClient", "Landroid/webkit/WebViewClient;", "webChromeClient", "Landroid/webkit/WebChromeClient;", "hybridType", "", "onRelease", "Lkotlin/Function1;", "", "(Lcom/bytedance/android/live/container/ILiveHybridContainer;Landroid/webkit/WebView;Landroid/webkit/WebViewClient;Landroid/webkit/WebChromeClient;ILkotlin/jvm/functions/Function1;)V", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;Landroid/webkit/WebView;Landroid/webkit/WebViewClient;Landroid/webkit/WebChromeClient;ILkotlin/jvm/functions/Function1;)V", "bridgeImpl", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "(Lcom/bytedance/android/live/container/ILiveHybridContainer;Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;ILkotlin/jvm/functions/Function1;)V", "(Landroid/app/Activity;Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;ILkotlin/jvm/functions/Function1;)V", "onReleased", "(Landroid/app/Activity;ILkotlin/jvm/functions/Function1;)V", "_jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "_supportJsBridge", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2IESSupport;", "getActivity", "()Landroid/app/Activity;", "appliedFactories", "Ljava/util/HashSet;", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "Lkotlin/collections/HashSet;", "contextRef", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "exposedMethodFactory", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeMethodFactory;", "getExposedMethodFactory", "()Lcom/bytedance/android/live/browser/jsbridge/JsBridgeMethodFactory;", "geoDlg", "Landroid/app/AlertDialog;", "getHybridType", "()I", "jsBridge2", "getJsBridge2", "()Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "<set-?>", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeService;", "jsBridgeService", "getJsBridgeService", "()Lcom/bytedance/android/live/browser/jsbridge/JsBridgeService;", "setJsBridgeService", "(Lcom/bytedance/android/live/browser/jsbridge/JsBridgeService;)V", "methodNameList", "", "", "supportJsBridge", "getSupportJsBridge", "()Lcom/bytedance/ies/web/jsbridge2/JsBridge2IESSupport;", "createJsBridge", "getContainer", "getMethodNameList", "onGeolocationPermissionsHidePrompt", "onGeolocationPermissionsShowPrompt", "origin", "callback", "Landroid/webkit/GeolocationPermissions$Callback;", "postInit", "registerDefaultMethods", "registerDefaultStatefulMethods", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "registerDefaultStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "registerExternalMethods", "registerFromFactory", "factory", "registerMethod", "name", "method", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "provider", "P", "R", "release", "sendJsEvent", "T", "", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "unregisterFromFactory", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeManager implements IJsBridgeManager {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2710b = new a(null);
    private static final kotlin.g n = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.f2752a, Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: a, reason: collision with root package name */
    public JsBridgeService f2711a;

    /* renamed from: c, reason: collision with root package name */
    private final HashSet<BaseJsBridgeMethodFactory> f2712c;
    private final WeakReference<Context> d;
    private WeakReference<AlertDialog> e;
    private ILiveHybridContainer f;
    private final List<String> g;
    private com.bytedance.ies.web.jsbridge2.y h;
    private com.bytedance.ies.web.jsbridge2.z i;
    private final JsBridgeMethodFactory j;
    private final Activity k;
    private final int l;
    private final Function1<JsBridgeManager, kotlin.ab> m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/CanIUseMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class aa implements e.b {
        aa() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CanIUseMethod a() {
            return new CanIUseMethod((IJsBridgeManager) ZeusTransformUtils.preCheckCast(JsBridgeManager.this, IJsBridgeManager.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/VibratePhoneMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ab implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final ab f2744a = new ab();

        ab() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final VibratePhoneMethod a() {
            return new VibratePhoneMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ObserveShakeMobileMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ac implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final ac f2745a = new ac();

        ac() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ObserveShakeMobileMethod a() {
            return new ObserveShakeMobileMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ZhimaMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$ad */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ad implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final ad f2746a = new ad();

        ad() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ZhimaMethod a() {
            return new ZhimaMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenVerifyMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$ae */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ae implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final ae f2747a = new ae();

        ae() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final OpenVerifyMethod a() {
            return new OpenVerifyMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ProgressDialogMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$af */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class af implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final af f2748a = new af();

        af() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ay a() {
            return new ay();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AppInfoMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements e.b {
        g() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.b a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.b(JsBridgeManager.a(JsBridgeManager.this).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/AlertMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final h f2792a = new h();

        h() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.live.browser.jsbridge.newmethods.c a() {
            return new com.bytedance.android.live.browser.jsbridge.newmethods.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/AlertMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final i f2793a = new i();

        i() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.live.browser.jsbridge.newmethods.c a() {
            return new com.bytedance.android.live.browser.jsbridge.newmethods.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/RoomCenterDialogMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final j f2794a = new j();

        j() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final RoomCenterDialogMethod a() {
            return new RoomCenterDialogMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/NotificationSettingMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final k f2795a = new k();

        k() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final NotificationSettingMethod a() {
            return new NotificationSettingMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/CallPhoneMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class l implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final l f2796a = new l();

        l() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CallPhoneMethod a() {
            return new CallPhoneMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/SetFansStatusMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class m implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final m f2797a = new m();

        m() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final bg a() {
            return new bg();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/StartAnimationEventMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class n implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final n f2798a = new n();

        n() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final StartAnimationEventMethod a() {
            return new StartAnimationEventMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class o implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final o f2799a = new o();

        o() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final DialogMethod a() {
            return new DialogMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/CommentMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class p implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final p f2800a = new p();

        p() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CommentMethod a() {
            return new CommentMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/AuthPermissionMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class q implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final q f2801a = new q();

        q() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final AuthPermissionMethod a() {
            return new AuthPermissionMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenTimeScheduleMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class r implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final r f2802a = new r();

        r() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final OpenTimeScheduleMethod a() {
            return new OpenTimeScheduleMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/FetchPbMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class t implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final t f2804a = new t();

        t() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.live.browser.jsbridge.newmethods.y a() {
            return new com.bytedance.android.live.browser.jsbridge.newmethods.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/MuteLiveRoomMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class u implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final u f2805a = new u();

        u() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final MuteLiveRoomMethod a() {
            return new MuteLiveRoomMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/TransformWidgetOperationMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class v implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final v f2806a = new v();

        v() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final bp a() {
            return new bp();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/hybrid/HybridTitleMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class w implements e.b {
        w() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final HybridTitleMethod a() {
            return new HybridTitleMethod(JsBridgeManager.this.getF());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/SyncCertificationStatusMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class x implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final x f2808a = new x();

        x() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final SyncCertificationStatusMethod a() {
            return new SyncCertificationStatusMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/RefreshGiftPanelContentMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class y implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final y f2809a = new y();

        y() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final RefreshGiftPanelContentMethod a() {
            return new RefreshGiftPanelContentMethod();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/GetContainerIdMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class z implements e.b {
        z() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final GetContainerIdMethod a() {
            return new GetContainerIdMethod(JsBridgeManager.this.getF());
        }
    }

    private JsBridgeManager(Activity activity, int i2, Function1<? super JsBridgeManager, kotlin.ab> function1) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        Function1<JsBridgeManager, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        this.k = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        this.l = i2;
        this.m = function12;
        this.f2712c = new HashSet<>();
        this.d = new WeakReference<>(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"));
        this.g = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.j = new JsBridgeMethodFactory();
        BrowserServiceImpl.INSTANCE.a().d().a(this);
    }

    public static final /* synthetic */ com.bytedance.ies.web.jsbridge2.y a(JsBridgeManager jsBridgeManager) {
        com.bytedance.ies.web.jsbridge2.y yVar = jsBridgeManager.h;
        if (yVar == null) {
            kotlin.jvm.internal.l.c("_jsBridge2");
        }
        return yVar;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    /* renamed from: getActivity, reason: from getter */
    public Activity getK() {
        return this.k;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public com.bytedance.ies.web.jsbridge2.y a() {
        com.bytedance.ies.web.jsbridge2.y yVar = this.h;
        if (yVar == null) {
            kotlin.jvm.internal.l.c("_jsBridge2");
        }
        return yVar;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public com.bytedance.ies.web.jsbridge2.z b() {
        com.bytedance.ies.web.jsbridge2.z zVar = this.i;
        if (zVar == null) {
            kotlin.jvm.internal.l.c("_supportJsBridge");
        }
        return zVar;
    }

    @Inject
    public final void a(JsBridgeService jsBridgeService) {
        kotlin.jvm.internal.l.d(jsBridgeService, "<set-?>");
        this.f2711a = jsBridgeService;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public JsBridgeManager(com.bytedance.android.live.container.ILiveHybridContainer r4, android.webkit.WebView r5, android.webkit.WebViewClient r6, android.webkit.WebChromeClient r7, int r8, kotlin.jvm.functions.Function1<? super com.bytedance.android.live.browser.jsbridge.JsBridgeManager, kotlin.ab> r9) {
        /*
            r3 = this;
            java.lang.Class<com.bytedance.android.live.b.b> r0 = com.bytedance.android.live.container.ILiveHybridContainer.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.live.b.b r4 = (com.bytedance.android.live.container.ILiveHybridContainer) r4
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "webView"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "webViewClient"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "webChromeClient"
            kotlin.jvm.internal.l.d(r7, r0)
            java.lang.String r0 = "onRelease"
            kotlin.jvm.internal.l.d(r9, r0)
            android.app.Activity r0 = r4.h()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.app.Activity> r2 = android.app.Activity.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.app.Activity r0 = (android.app.Activity) r0
            r3.<init>(r0, r8, r9)
            r3.f = r4
            android.app.Activity r4 = com.volcengine.zeus.transform.ZeusTransformUtils.getActivity(r3, r1)
            r3.a(r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.JsBridgeManager.<init>(com.bytedance.android.live.b.b, android.webkit.WebView, android.webkit.WebViewClient, android.webkit.WebChromeClient, int, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public JsBridgeManager(android.app.Activity r3, android.webkit.WebView r4, android.webkit.WebViewClient r5, android.webkit.WebChromeClient r6, int r7, kotlin.jvm.functions.Function1<? super com.bytedance.android.live.browser.jsbridge.JsBridgeManager, kotlin.ab> r8) {
        /*
            r2 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.app.Activity r3 = (android.app.Activity) r3
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "webView"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "webViewClient"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "webChromeClient"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "onRelease"
            kotlin.jvm.internal.l.d(r8, r0)
            r2.<init>(r3, r7, r8)
            r2.a(r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.JsBridgeManager.<init>(android.app.Activity, android.webkit.WebView, android.webkit.WebViewClient, android.webkit.WebChromeClient, int, kotlin.jvm.functions.Function1):void");
    }

    private final void a(Activity activity, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient) {
        com.bytedance.ies.web.jsbridge2.y yVar;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        com.bytedance.ies.web.jsbridge2.l a2 = com.bytedance.ies.web.jsbridge2.y.a(webView);
        a2.a((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"));
        a2.a((com.bytedance.ies.web.jsbridge2.o) ZeusTransformUtils.preCheckCast(new c(), com.bytedance.ies.web.jsbridge2.o.class, "com.byted.broadcast.lite"));
        a2.a((com.bytedance.ies.web.jsbridge2.s) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.browser.mointor.a(webView), com.bytedance.ies.web.jsbridge2.s.class, "com.byted.broadcast.lite"));
        a2.b(false);
        a2.c(true);
        JsBridgeService jsBridgeService = this.f2711a;
        if (jsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        a2.a((Collection) ZeusTransformUtils.preCheckCast(jsBridgeService.a(), Collection.class, "com.byted.broadcast.lite"));
        a2.a("ToutiaoJSBridge");
        SettingKey settingKey = LiveConfigSettingKeys.JSB_ENABLE_PERMISSION_CHECK;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.JSB_ENABLE_PERMISSION_CHECK");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.JS…LE_PERMISSION_CHECK.value");
        a2.a(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        a2.b("webcast");
        com.bytedance.ies.web.jsbridge2.y b2 = a2.b();
        kotlin.jvm.internal.l.b(b2, "JsBridge2.createWith(web…ebcast\"\n        }.build()");
        this.h = b2;
        com.bytedance.ies.web.jsbridge2.z a3 = com.bytedance.ies.web.jsbridge2.z.a(webView, a()).c("bytedance").a(webViewClient).a(webChromeClient);
        JsBridgeService jsBridgeService2 = this.f2711a;
        if (jsBridgeService2 == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        com.bytedance.ies.web.jsbridge2.z a4 = a3.b(jsBridgeService2.a()).a(f2710b.a());
        kotlin.jvm.internal.l.b(a4, "JsBridge2IESSupport.from…ublicFunc(publicFuncList)");
        this.i = a4;
        SettingKey settingKey2 = LiveConfigSettingKeys.JSB_ENABLE_HOST_METHOD_IMPORT;
        kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.JS…ENABLE_HOST_METHOD_IMPORT");
        Object value2 = settingKey2.getValue();
        kotlin.jvm.internal.l.b(value2, "LiveConfigSettingKeys.JS…_HOST_METHOD_IMPORT.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (yVar = (com.bytedance.ies.web.jsbridge2.y) ZeusTransformUtils.preCheckCast(((IHostWebView) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostWebView.class), IHostWebView.class, "com.byted.broadcast.lite")).createJsBridge2((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), a()), com.bytedance.ies.web.jsbridge2.y.class, "com.byted.broadcast.lite")) != null) {
            a().a("host", yVar);
        }
        h();
    }

    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u0005\"\b\b\u0000\u0010\u0003*\u00020\n2\u0006\u0010\u000b\u001a\u0002H\u0003H\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"com/bytedance/android/live/browser/jsbridge/JsBridgeManager$createJsBridge$1$1", "Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "fromRawData", "T", "data", "", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "toRawData", "", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements com.bytedance.ies.web.jsbridge2.o {
        c() {
        }

        public <T> T a(String str, Type type) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "data");
            kotlin.jvm.internal.l.d(type2, "type");
            return (T) GsonHelper.get().fromJson(str, type2);
        }

        public <T> String a(T t) {
            String json;
            kotlin.jvm.internal.l.d(t, "value");
            Class<?> cls = t.getClass();
            if (kotlin.jvm.internal.l.a(cls, JsonObject.class) || kotlin.jvm.internal.l.a(cls, JsonArray.class)) {
                return t.toString();
            }
            if (kotlin.jvm.internal.l.a(cls, String.class)) {
                return t.toString();
            }
            if (ZeusTransformUtils.instanceOf(t, IResultModel.class)) {
                GsonBuilder builder = GsonHelper.builder();
                builder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
                json = builder.create().toJson(t);
            } else {
                json = GsonHelper.get().toJson(t);
            }
            kotlin.jvm.internal.l.b(json, "if (value is IResultMode…                        }");
            return json;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public JsBridgeManager(com.bytedance.android.live.container.ILiveHybridContainer r4, com.bytedance.ies.web.jsbridge2.b r5, int r6, kotlin.jvm.functions.Function1<? super com.bytedance.android.live.browser.jsbridge.JsBridgeManager, kotlin.ab> r7) {
        /*
            r3 = this;
            java.lang.Class<com.bytedance.android.live.b.b> r0 = com.bytedance.android.live.container.ILiveHybridContainer.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.live.b.b r4 = (com.bytedance.android.live.container.ILiveHybridContainer) r4
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "bridgeImpl"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "onRelease"
            kotlin.jvm.internal.l.d(r7, r0)
            android.app.Activity r0 = r4.h()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.app.Activity> r2 = android.app.Activity.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.app.Activity r0 = (android.app.Activity) r0
            r3.<init>(r0, r6, r7)
            r3.f = r4
            android.app.Activity r4 = com.volcengine.zeus.transform.ZeusTransformUtils.getActivity(r3, r1)
            r3.a(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.JsBridgeManager.<init>(com.bytedance.android.live.b.b, com.bytedance.ies.web.jsbridge2.b, int, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public JsBridgeManager(android.app.Activity r3, com.bytedance.ies.web.jsbridge2.b r4, int r5, kotlin.jvm.functions.Function1<? super com.bytedance.android.live.browser.jsbridge.JsBridgeManager, kotlin.ab> r6) {
        /*
            r2 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.app.Activity r3 = (android.app.Activity) r3
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "bridgeImpl"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "onRelease"
            kotlin.jvm.internal.l.d(r6, r0)
            r2.<init>(r3, r5, r6)
            r2.a(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.JsBridgeManager.<init>(android.app.Activity, com.bytedance.ies.web.jsbridge2.b, int, kotlin.jvm.functions.Function1):void");
    }

    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/browser/jsbridge/JsBridgeManager$createJsBridge$3", "Lcom/bytedance/ies/web/jsbridge2/AbsHybridViewLazy;", "getViewOnce", "Landroid/view/View;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends com.bytedance.ies.web.jsbridge2.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.b f2775a;

        d(com.bytedance.ies.web.jsbridge2.b bVar) {
            this.f2775a = bVar;
        }

        public View a() {
            return this.f2775a.a();
        }
    }

    private final void a(Activity activity, com.bytedance.ies.web.jsbridge2.b bVar) {
        com.bytedance.ies.web.jsbridge2.l a2 = com.bytedance.ies.web.jsbridge2.y.a((com.bytedance.ies.web.jsbridge2.a) ZeusTransformUtils.preCheckCast(new d(bVar), com.bytedance.ies.web.jsbridge2.a.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(bVar).b(false).c(true).a("ToutiaoJSBridge");
        JsBridgeService jsBridgeService = this.f2711a;
        if (jsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        com.bytedance.ies.web.jsbridge2.y b2 = a2.a((Collection) ZeusTransformUtils.preCheckCast(jsBridgeService.a(), Collection.class, "com.byted.broadcast.lite")).a((com.bytedance.ies.web.jsbridge2.o) ZeusTransformUtils.preCheckCast(new e(), com.bytedance.ies.web.jsbridge2.o.class, "com.byted.broadcast.lite")).a(false).b("webcast").b();
        kotlin.jvm.internal.l.b(b2, "JsBridge2.create(object …\n                .build()");
        this.h = b2;
        com.bytedance.ies.web.jsbridge2.z a3 = com.bytedance.ies.web.jsbridge2.z.a((WebView) null, a());
        kotlin.jvm.internal.l.b(a3, "JsBridge2IESSupport.from(null, jsBridge2)");
        this.i = a3;
        h();
    }

    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u0005\"\b\b\u0000\u0010\u0003*\u00020\n2\u0006\u0010\u000b\u001a\u0002H\u0003H\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"com/bytedance/android/live/browser/jsbridge/JsBridgeManager$createJsBridge$5", "Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "fromRawData", "T", "data", "", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "toRawData", "", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements com.bytedance.ies.web.jsbridge2.o {
        e() {
        }

        public <T> T a(String str, Type type) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "data");
            kotlin.jvm.internal.l.d(type2, "type");
            return (T) GsonHelper.get().fromJson(str, type2);
        }

        public <T> String a(T t) {
            String json;
            kotlin.jvm.internal.l.d(t, "value");
            Class<?> cls = t.getClass();
            if (kotlin.jvm.internal.l.a(cls, JsonObject.class) || kotlin.jvm.internal.l.a(cls, JsonArray.class)) {
                return t.toString();
            }
            if (kotlin.jvm.internal.l.a(cls, String.class)) {
                return t.toString();
            }
            if (ZeusTransformUtils.instanceOf(t, IResultModel.class)) {
                GsonBuilder builder = GsonHelper.builder();
                builder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
                json = builder.create().toJson(t);
            } else {
                json = GsonHelper.get().toJson(t);
            }
            kotlin.jvm.internal.l.b(json, "if (value is IResultMode…                        }");
            return json;
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public <T> void a(String str, T t2) {
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(t2, "data");
        if (a().c()) {
            return;
        }
        a().a(str, t2);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public void a(String str, GeolocationPermissions.Callback callback) {
        Activity activity;
        AlertDialog alertDialog;
        GeolocationPermissions.Callback callback2 = (GeolocationPermissions.Callback) ZeusTransformUtils.wrapperContextForParams(callback, GeolocationPermissions.Callback.class, "com.byted.broadcast.lite");
        if (StringUtils.isEmpty(str) || (activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(this.d.get(), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        kotlin.jvm.internal.l.b(activity, "ContextUtil.contextToAct…ntextRef.get()) ?: return");
        WeakReference<AlertDialog> weakReference = this.e;
        if (weakReference != null && (alertDialog = (AlertDialog) ZeusTransformUtils.preCheckCast(weakReference.get(), AlertDialog.class, "com.byted.broadcast.lite")) != null) {
            kotlin.jvm.internal.l.b(alertDialog, "it");
            if (!alertDialog.isShowing()) {
                alertDialog = null;
            }
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"));
        builder.setTitle(ZeusTransformUtils.mapRes(R.string.ttlive_geo_dlg_title, "string", "ttlive_geo_dlg_title"));
        builder.setMessage((CharSequence) ZeusTransformUtils.preCheckCast(activity.getString(ZeusTransformUtils.mapRes(R.string.ttlive_geo_dlg_message, "string", "ttlive_geo_dlg_message"), new Object[]{str}), CharSequence.class, "com.byted.broadcast.lite"));
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new f(activity, str, callback2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        builder.setNegativeButton(ZeusTransformUtils.mapRes(R.string.ttlive_geo_dlg_disallow, "string", "ttlive_geo_dlg_disallow"), onClickListener);
        builder.setPositiveButton(ZeusTransformUtils.mapRes(R.string.ttlive_geo_dlg_allow, "string", "ttlive_geo_dlg_allow"), onClickListener);
        builder.setCancelable(false);
        this.e = new WeakReference<>(builder.show());
    }

    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick", "com/bytedance/android/live/browser/jsbridge/JsBridgeManager$onGeolocationPermissionsShowPrompt$builder$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f2788a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2789b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ GeolocationPermissions.Callback f2790c;

        f(Activity activity, String str, GeolocationPermissions.Callback callback) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            GeolocationPermissions.Callback callback2 = (GeolocationPermissions.Callback) ZeusTransformUtils.wrapperContextForParams(callback, GeolocationPermissions.Callback.class, "com.byted.broadcast.lite");
            this.f2788a = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.f2789b = str;
            this.f2790c = callback2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dialogInterface2, "dialog");
            if (i == -2) {
                GeolocationPermissions.Callback callback = this.f2790c;
                if (callback != null) {
                    callback.invoke(this.f2789b, false, false);
                }
                dialogInterface2.dismiss();
                return;
            }
            if (i == -1) {
                GeolocationPermissions.Callback callback2 = this.f2790c;
                if (callback2 != null) {
                    callback2.invoke(this.f2789b, true, true);
                }
                dialogInterface2.dismiss();
            }
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public void d() {
        AlertDialog alertDialog;
        WeakReference<AlertDialog> weakReference = this.e;
        if (weakReference == null || (alertDialog = (AlertDialog) ZeusTransformUtils.preCheckCast(weakReference.get(), AlertDialog.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        kotlin.jvm.internal.l.b(alertDialog, "it");
        if (!alertDialog.isShowing()) {
            alertDialog = null;
        }
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public void c() {
        String yVar;
        a().b();
        b().b();
        this.f2712c.clear();
        this.m.invoke(this);
        ILiveHybridContainer f2 = getF();
        if (f2 == null || (yVar = f2.i()) == null) {
            yVar = a().toString();
        }
        com.bytedance.ies.xbridge.c.b.a(yVar);
    }

    public void a(BaseJsBridgeMethodFactory baseJsBridgeMethodFactory) {
        kotlin.jvm.internal.l.d(baseJsBridgeMethodFactory, "factory");
        if (this.f2712c.add(baseJsBridgeMethodFactory)) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(baseJsBridgeMethodFactory.a((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
            }
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJsBridgeMethodFactory.b((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry2.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
            }
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJsBridgeMethodFactory.c((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it3.hasNext()) {
                Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry3.getValue(), e.b.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public void b(BaseJsBridgeMethodFactory baseJsBridgeMethodFactory) {
        kotlin.jvm.internal.l.d(baseJsBridgeMethodFactory, "factory");
        if (this.f2712c.remove(baseJsBridgeMethodFactory)) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(SetsKt.plus(SetsKt.plus(baseJsBridgeMethodFactory.a((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite")).keySet(), (Iterable) ZeusTransformUtils.preCheckCast(baseJsBridgeMethodFactory.b((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite")).keySet(), Iterable.class, "com.byted.broadcast.lite")), (Iterable) ZeusTransformUtils.preCheckCast(baseJsBridgeMethodFactory.c((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite")).keySet(), Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                a().a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public <P, R> void a(String str, com.bytedance.ies.web.jsbridge2.f<P, R> fVar) {
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(fVar, "method");
        a().a(str, fVar);
        this.g.add(str);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(bVar2, "provider");
        a().a(str, bVar2);
        this.g.add(str);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public void a(String str, com.bytedance.ies.web.a.d dVar) {
        com.bytedance.ies.web.a.d dVar2 = (com.bytedance.ies.web.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(dVar2, "method");
        b().a(str, dVar2);
        this.g.add(str);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    public List<String> e() {
        return this.g;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
    /* renamed from: f, reason: from getter */
    public ILiveHybridContainer getF() {
        return this.f;
    }

    private final void h() {
        j();
        i();
        JsBridgeService jsBridgeService = this.f2711a;
        if (jsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(jsBridgeService.e(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            BaseJsBridgeMethodFactory baseJsBridgeMethodFactory = (BaseJsBridgeMethodFactory) ZeusTransformUtils.preCheckCast(it.next(), BaseJsBridgeMethodFactory.class, "com.byted.broadcast.lite");
            this.f2712c.add(baseJsBridgeMethodFactory);
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJsBridgeMethodFactory.b((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
            }
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJsBridgeMethodFactory.c((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry2.getValue(), e.b.class, "com.byted.broadcast.lite"));
            }
            Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJsBridgeMethodFactory.a((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it4.hasNext()) {
                Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it4.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry3.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void i() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(ExternalJsBridgeMethodInjector.INSTANCE.getStatelessMethodsProviders(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Map) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(it.next(), Function0.class, "com.byted.broadcast.lite")).invoke(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
            }
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(ExternalJsBridgeMethodInjector.INSTANCE.getStatefulMethodsProviders(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            Iterator it4 = ((Map) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(it3.next(), Function0.class, "com.byted.broadcast.lite")).invoke(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it4.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry2.getValue(), e.b.class, "com.byted.broadcast.lite"));
            }
        }
        Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(ExternalJsBridgeMethodInjector.INSTANCE.getLegacyMethodsProviders(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it5.hasNext()) {
            Iterator it6 = ((Map) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(it5.next(), Function0.class, "com.byted.broadcast.lite")).invoke(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it6.hasNext()) {
                Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it6.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry3.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void j() {
        a().a((com.bytedance.ies.web.jsbridge2.v) ZeusTransformUtils.preCheckCast(b(), com.bytedance.ies.web.jsbridge2.v.class, "com.byted.broadcast.lite"));
        Iterator<Map.Entry<String, com.bytedance.ies.web.jsbridge2.f<?, ?>>> it = k().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
        }
        Iterator<Map.Entry<String, e.b>> it2 = l().entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry2.getValue(), e.b.class, "com.byted.broadcast.lite"));
        }
        XbridgeManager.f3086a.a(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), (IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite"), this.l);
        ah.a((IJsBridgeManager) ZeusTransformUtils.preCheckCast(this, IJsBridgeManager.class, "com.byted.broadcast.lite"));
    }

    @Deprecated(message = "旧容器注册jsb,新增jsb勿用", replaceWith = @ReplaceWith(expression = "JsBridgeService.provideDefaultStatelessMethods", imports = {}))
    private final Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> k() {
        return ak.a(new kotlin.n[]{kotlin.t.a("getXTtToken", new com.bytedance.android.live.browser.jsbridge.newmethods.aa()), kotlin.t.a("toast", new bo()), kotlin.t.a("sendLogV3", new be()), kotlin.t.a("sendLogV1", new bf()), kotlin.t.a("reportADLog", new bb()), kotlin.t.a("open_webview_action", new ax()), kotlin.t.a("sendMonitor", new al()), kotlin.t.a("setBannerVisibility", new com.bytedance.android.live.browser.jsbridge.newmethods.e()), kotlin.t.a(ILivePushWrapper.ClickTypeWrapper.CLOSE, new com.bytedance.android.live.browser.jsbridge.newmethods.r(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"))), kotlin.t.a("closeLiveRoom", new com.bytedance.android.live.browser.jsbridge.newmethods.q()), kotlin.t.a("setSideslip", new SetSideslipMethod(getF())), kotlin.t.a("isTeenMode", new ag()), kotlin.t.a("sendPokemon", new ai()), kotlin.t.a("statusNotification", new an()), kotlin.t.a("resetHostVerify", new ResetHostVerifyMethod()), kotlin.t.a("saveLocalData", new bd()), kotlin.t.a("openCashVerify", new OpenCashVerifyMethod()), kotlin.t.a("addRedDot", new com.bytedance.android.live.browser.jsbridge.newmethods.b()), kotlin.t.a("openPKPanel", new au()), kotlin.t.a("monitorLynx", new com.bytedance.android.live.browser.jsbridge.newmethods.ak()), kotlin.t.a("openPanel", new OpenPanelMethod()), kotlin.t.a("webviewNavigation", new WebViewNavigationMethod(a().a())), kotlin.t.a("setBottomBannerVisibility", new com.bytedance.android.live.browser.jsbridge.newmethods.f()), kotlin.t.a("fansClubMsgGuide", new bl()), kotlin.t.a("pull_down_height", new WebDialogPullDownHeightMethod()), kotlin.t.a("dialogPullDownClose", new WebDialogPullDownCloseMethod()), kotlin.t.a("openFaceStickerPanel", new ShowStikerMethod()), kotlin.t.a("webcastBroadcast", new com.bytedance.android.live.browser.jsbridge.newmethods.g()), kotlin.t.a("getClientSetting", new ReadSettingMethod()), kotlin.t.a("__getCurrentState", new GetCurrentStateMethod()), kotlin.t.a("GetMaixuRoomStatus", new com.bytedance.android.live.browser.jsbridge.newmethods.af()), kotlin.t.a("getMaixuRoomStatus", new com.bytedance.android.live.browser.jsbridge.newmethods.af()), kotlin.t.a("isInstalledApp", new com.bytedance.android.live.browser.jsbridge.newmethods.m()), kotlin.t.a("openCommentPanel", new OpenCommentPanelMethod()), kotlin.t.a("handleSharedKv", new SharedKVMethods()), kotlin.t.a("reportStarEvent", new LiveLoggerMethod()), kotlin.t.a("closeAndOpen", new CloseOpenMethod(ZeusTransformUtils.getActivity(this, "com.byted.broadcast.lite"), null, 2, null)), kotlin.t.a("dismissFinishPage", new DismissFinishPageMethod())});
    }

    @Deprecated(message = "旧容器注册jsb,新增jsb勿用", replaceWith = @ReplaceWith(expression = "JsBridgeService.provideDefaultStatefulMethods", imports = {}))
    private final Map<String, e.b> l() {
        return ak.a(new kotlin.n[]{kotlin.t.a("appInfo", new g()), kotlin.t.a("openTimeSchedule", r.f2802a), kotlin.t.a("getContainerID", new z()), kotlin.t.a("canIUse", new aa()), kotlin.t.a("vibrate", ab.f2744a), kotlin.t.a("observeShakeMobile", ac.f2745a), kotlin.t.a("openZmCert", ad.f2746a), kotlin.t.a("openHostVerify", ae.f2747a), kotlin.t.a("liveLoading", af.f2748a), kotlin.t.a("app.showModal", h.f2792a), kotlin.t.a("showModal", i.f2793a), kotlin.t.a("webcastAlertModal", j.f2794a), kotlin.t.a("handleNotificationSettings", k.f2795a), kotlin.t.a("callPhone", l.f2796a), kotlin.t.a("setFansStatus", m.f2797a), kotlin.t.a("startAnimationEvent", n.f2798a), kotlin.t.a("dialog", o.f2799a), kotlin.t.a("comment", p.f2800a), kotlin.t.a("authorization", q.f2801a), kotlin.t.a("fetch", new s()), kotlin.t.a("fetchPb", t.f2804a), kotlin.t.a("muteLiveRoom", u.f2805a), kotlin.t.a("commercialComponentOperation", v.f2806a), kotlin.t.a("setTitle", new w()), kotlin.t.a("syncCertificationStatus", x.f2808a), kotlin.t.a("refreshGiftPanelContent", y.f2809a)});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a4\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0001¨\u0006\u00010\u0001¨\u0006\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "", "kotlin.jvm.PlatformType", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class s implements e.b {
        s() {
        }

        public final com.bytedance.ies.web.jsbridge2.e<Object, Object> provideMethod() {
            SettingKey settingKey = LiveConfigSettingKeys.USE_NEW_FETCH_JSB_METHOD;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.USE_NEW_FETCH_JSB_METHOD");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.US…EW_FETCH_JSB_METHOD.value");
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? new FetchV2Method(JsBridgeManager.a(JsBridgeManager.this).a()) : new com.bytedance.android.live.browser.jsbridge.newmethods.x(JsBridgeManager.a(JsBridgeManager.this).a()), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/JsBridgeManager$Companion;", "", "()V", "publicFuncList", "", "", "getPublicFuncList", "()Ljava/util/List;", "publicFuncList$delegate", "Lkotlin/Lazy;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> a() {
            kotlin.g gVar = JsBridgeManager.n;
            a aVar = JsBridgeManager.f2710b;
            return (List) ZeusTransformUtils.preCheckCast(gVar.a(), List.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: JsBridgeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<List<String>> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f2752a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke() {
            SettingKey settingKey = LiveConfigSettingKeys.PUBLIC_METHOD_AUTH_CONTROL;
            kotlin.jvm.internal.l.b(settingKey, "PUBLIC_METHOD_AUTH_CONTROL");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return (List) ZeusTransformUtils.preCheckCast(kotlin.collections.s.d(new String[]{"config", "appInfo", "login", "logout", ILivePushWrapper.ClickTypeWrapper.CLOSE, "gallery", "toggleGalleryBars", "slideShow", "relatedShow", "toast", "slideDownload", "requestChangeOrientation", "adInfo"}), List.class, "com.byted.broadcast.lite");
            }
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
    }
}
