package com.bytedance.android.live.browser.jsbridge;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.d.subscribe.IDataObservableProvider;
import com.bytedance.android.annie.api.d.subscribe.IDataProvider;
import com.bytedance.android.annie.service.bridge.IJSBridgeService;
import com.bytedance.android.annie.service.data.DataShareRegisterCenter;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.a.observable.CurrentUserState;
import com.bytedance.android.live.browser.jsbridge.a.p000b.LogState;
import com.bytedance.android.live.browser.jsbridge.a.p000b.NetworkState;
import com.bytedance.android.live.browser.jsbridge.a.p000b.SettingsState;
import com.bytedance.android.live.browser.jsbridge.newmethods.AuthPermissionMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.CallPhoneMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ClipScreenMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.CloseOpenMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.CommentMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.DialogMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.DismissFinishPageMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV2Method;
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
import com.bytedance.android.live.browser.jsbridge.newmethods.ResetHostVerifyMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.RoomCenterDialogMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.SharedKVMethods;
import com.bytedance.android.live.browser.jsbridge.newmethods.ShowStikerMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.StartAnimationEventMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.SyncCertificationStatusMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.VibratePhoneMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.WebDialogPullDownCloseMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.WebDialogPullDownHeightMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.WebViewNavigationMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ZhimaMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ah;
import com.bytedance.android.live.browser.jsbridge.newmethods.as;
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
import com.bytedance.android.live.browser.jsbridge.state.StateObserver;
import com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget;
import com.bytedance.android.live.browser.utils.LiveBrowserDomainUtils;
import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.w;

/* compiled from: JsBridgeService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J0\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010$\u001a\u00020%H\u0016J0\u0010\u001a\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020'2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0005H\u0002J\u0018\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u000202H\u0016J\u0018\u00103\u001a\b\u0012\u0004\u0012\u0002H504\"\b\b\u0000\u00105*\u000206H\u0016J\u0018\u00107\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003082\u0006\u00109\u001a\u00020:H\u0016J\u0018\u0010;\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030<2\u0006\u0010=\u001a\u00020>H\u0016J\u0018\u0010?\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030<2\u0006\u0010=\u001a\u00020>H\u0016J&\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020B0A2\b\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020FH\u0016J.\u0010G\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030<0A2\b\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020FH\u0016J,\u0010H\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003080I0A2\u0006\u0010J\u001a\u00020KH\u0016J\u0016\u0010L\u001a\b\u0012\u0004\u0012\u0002020M2\u0006\u0010N\u001a\u00020\u0010H\u0016J\u0016\u0010O\u001a\b\u0012\u0004\u0012\u0002020M2\u0006\u0010+\u001a\u00020\u0005H\u0016J\u0016\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0M2\u0006\u0010R\u001a\u00020\u0016H\u0016J\b\u0010S\u001a\u000202H\u0016J\u0010\u0010T\u001a\u0002022\u0006\u0010/\u001a\u000200H\u0016J#\u0010U\u001a\u000202\"\u0004\b\u0000\u001052\u0006\u0010V\u001a\u00020\u00162\u0006\u0010W\u001a\u0002H5H\u0016¢\u0006\u0002\u0010XR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0017\u0010\u0018¨\u0006Y"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/JsBridgeService;", "Lcom/bytedance/android/live/browser/IJsBridgeService;", "()V", "factoryCollection", "", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "getFactoryCollection", "()Ljava/util/Collection;", "kv", "Lcom/bytedance/android/tools/superkv/IDataStore;", "getKv", "()Lcom/bytedance/android/tools/superkv/IDataStore;", "kv$delegate", "Lkotlin/Lazy;", "mAnnieFactoryCollection", "", "Lcom/bytedance/android/annie/api/bridge/BaseJSBridgeMethodFactory;", "mFactoryCollection", "managerCollection", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeManager;", "safeHostList", "", "", "getSafeHostList", "()Ljava/util/List;", "safeHostList$delegate", "createJsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "activity", "Landroid/app/Activity;", "webView", "Landroid/webkit/WebView;", "webViewClient", "Landroid/webkit/WebViewClient;", "webChromeClient", "Landroid/webkit/WebChromeClient;", "type", "", "bridgeImpl", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "getCompatAnnieMethodRegister", "factory", "getNewCurrentState", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IStateObserver;", "url", "jsBridgeManager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "initPermissionCheck", "", "provideBridgeSupportWidgetClass", "Ljava/lang/Class;", "T", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "provideClipMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "view", "Landroid/view/View;", "provideCloseAndOpenMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "dialogFragment", "Landroidx/fragment/app/DialogFragment;", "provideCloseMethod", "provideDefaultStatefulMethods", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "registerPolicy", "Lcom/bytedance/android/annie/api/bridge/RegisterPolicy;", "provideDefaultStatelessMethods", "provideStateFulFragmentMethods", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "fragment", "Landroidx/fragment/app/Fragment;", "registerAnnieFactory", "Lio/reactivex/Observable;", "annieFactory", "registerExternalMethodFactory", "registerJsEventSubscriber", "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "eventName", "registerState", "registerXBridgeMethods", "sendEventToAllJsBridges", NotificationCompat.CATEGORY_EVENT, "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeService implements IJsBridgeService {

    /* renamed from: a, reason: collision with root package name */
    private final Collection<JsBridgeManager> f2816a = (Collection) ZeusTransformUtils.preCheckCast(new CopyOnWriteArraySet(), Collection.class, "com.byted.broadcast.lite");

    /* renamed from: b, reason: collision with root package name */
    private final Collection<BaseJsBridgeMethodFactory> f2817b = (Collection) ZeusTransformUtils.preCheckCast(new CopyOnWriteArraySet(), Collection.class, "com.byted.broadcast.lite");

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.g f2818c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(f.f2847a, Function0.class, "com.byted.broadcast.lite"));
    private final Collection<BaseJSBridgeMethodFactory> d = (Collection) ZeusTransformUtils.preCheckCast(new CopyOnWriteArraySet(), Collection.class, "com.byted.broadcast.lite");
    private final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(ap.f2841a, Function0.class, "com.byted.broadcast.lite"));

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00010\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ah */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class ah<T> implements ObservableOnSubscribe<T> {

        /* renamed from: a, reason: collision with root package name */
        public static final ah f2827a = new ah();

        ah() {
        }

        public final void subscribe(ObservableEmitter<kotlin.ab> observableEmitter) {
            kotlin.jvm.internal.l.d((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite"), "it");
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00010\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$aj */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class aj<T> implements ObservableOnSubscribe<T> {

        /* renamed from: a, reason: collision with root package name */
        public static final aj f2830a = new aj();

        aj() {
        }

        public final void subscribe(ObservableEmitter<kotlin.ab> observableEmitter) {
            kotlin.jvm.internal.l.d((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite"), "it");
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00010\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ak */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class ak<T> implements ObservableOnSubscribe<T> {

        /* renamed from: a, reason: collision with root package name */
        public static final ak f2831a = new ak();

        ak() {
        }

        public final void subscribe(ObservableEmitter<kotlin.ab> observableEmitter) {
            kotlin.jvm.internal.l.d((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite"), "it");
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00010\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$am */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class am<T> implements ObservableOnSubscribe<T> {

        /* renamed from: a, reason: collision with root package name */
        public static final am f2835a = new am();

        am() {
        }

        public final void subscribe(ObservableEmitter<kotlin.ab> observableEmitter) {
            kotlin.jvm.internal.l.d((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite"), "it");
        }
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public List<String> a() {
        return (List) ZeusTransformUtils.preCheckCast(this.e.a(), List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function1<JsBridgeManager, kotlin.ab> {
        a() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((JsBridgeManager) ZeusTransformUtils.preCheckCast(obj, JsBridgeManager.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(JsBridgeManager jsBridgeManager) {
            kotlin.jvm.internal.l.d(jsBridgeManager, "it");
            JsBridgeService.this.f2816a.remove(jsBridgeManager);
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ProgressDialogMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class aa implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final aa f2820a = new aa();

        aa() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ay a() {
            return new ay();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/AlertMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class ab implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final ab f2821a = new ab();

        ab() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.live.browser.jsbridge.newmethods.c a() {
            return new com.bytedance.android.live.browser.jsbridge.newmethods.c();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/AlertMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class ac implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final ac f2822a = new ac();

        ac() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.live.browser.jsbridge.newmethods.c a() {
            return new com.bytedance.android.live.browser.jsbridge.newmethods.c();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function1<JsBridgeManager, kotlin.ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((JsBridgeManager) ZeusTransformUtils.preCheckCast(obj, JsBridgeManager.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(JsBridgeManager jsBridgeManager) {
            kotlin.jvm.internal.l.d(jsBridgeManager, "it");
            JsBridgeService.this.f2816a.remove(jsBridgeManager);
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function1<JsBridgeManager, kotlin.ab> {
        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((JsBridgeManager) ZeusTransformUtils.preCheckCast(obj, JsBridgeManager.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(JsBridgeManager jsBridgeManager) {
            kotlin.jvm.internal.l.d(jsBridgeManager, "it");
            JsBridgeService.this.f2816a.remove(jsBridgeManager);
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function1<JsBridgeManager, kotlin.ab> {
        d() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((JsBridgeManager) ZeusTransformUtils.preCheckCast(obj, JsBridgeManager.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(JsBridgeManager jsBridgeManager) {
            kotlin.jvm.internal.l.d(jsBridgeManager, "it");
            JsBridgeService.this.f2816a.remove(jsBridgeManager);
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenGalleryMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final g f2848a = new g();

        g() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final as a() {
            return new as();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/RoomCenterDialogMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final h f2849a = new h();

        h() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final RoomCenterDialogMethod a() {
            return new RoomCenterDialogMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/NotificationSettingMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class i implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final i f2850a = new i();

        i() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final NotificationSettingMethod a() {
            return new NotificationSettingMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/CallPhoneMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class j implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final j f2851a = new j();

        j() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CallPhoneMethod a() {
            return new CallPhoneMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/SetFansStatusMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class k implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final k f2852a = new k();

        k() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final bg a() {
            return new bg();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/StartAnimationEventMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final l f2853a = new l();

        l() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final StartAnimationEventMethod a() {
            return new StartAnimationEventMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class m implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final m f2854a = new m();

        m() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final DialogMethod a() {
            return new DialogMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/CommentMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class n implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final n f2855a = new n();

        n() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final CommentMethod a() {
            return new CommentMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/AuthPermissionMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class o implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final o f2856a = new o();

        o() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final AuthPermissionMethod a() {
            return new AuthPermissionMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/FetchPbMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class q implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final q f2858a = new q();

        q() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.live.browser.jsbridge.newmethods.y a() {
            return new com.bytedance.android.live.browser.jsbridge.newmethods.y();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenTimeScheduleMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class r implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final r f2859a = new r();

        r() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final OpenTimeScheduleMethod a() {
            return new OpenTimeScheduleMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/MuteLiveRoomMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class s implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final s f2860a = new s();

        s() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final MuteLiveRoomMethod a() {
            return new MuteLiveRoomMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/TransformWidgetOperationMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class t implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final t f2861a = new t();

        t() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final bp a() {
            return new bp();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AppInfoMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class u implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.y f2862a;

        u(com.bytedance.ies.web.jsbridge2.y yVar) {
            this.f2862a = yVar;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.b a() {
            com.bytedance.ies.web.jsbridge2.y yVar = this.f2862a;
            return new com.bytedance.android.livesdk.jsbridge.methods.b(yVar != null ? yVar.a() : null);
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/SyncCertificationStatusMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class v implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final v f2863a = new v();

        v() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final SyncCertificationStatusMethod a() {
            return new SyncCertificationStatusMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/VibratePhoneMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class w implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final w f2864a = new w();

        w() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final VibratePhoneMethod a() {
            return new VibratePhoneMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ObserveShakeMobileMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class x implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final x f2865a = new x();

        x() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ObserveShakeMobileMethod a() {
            return new ObserveShakeMobileMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ZhimaMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class y implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final y f2866a = new y();

        y() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ZhimaMethod a() {
            return new ZhimaMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenVerifyMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class z implements e.b {

        /* renamed from: a, reason: collision with root package name */
        public static final z f2867a = new z();

        z() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final OpenVerifyMethod a() {
            return new OpenVerifyMethod();
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/tools/superkv/IDataStore;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.tools.a.e> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f2847a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.tools.a.e invoke() {
            return com.bytedance.android.tools.a.i.a("__jsb_permission");
        }
    }

    public final Collection<BaseJsBridgeMethodFactory> e() {
        return this.f2817b;
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ap */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class ap extends kotlin.jvm.internal.m implements Function0<List<? extends String>> {

        /* renamed from: a, reason: collision with root package name */
        public static final ap f2841a = new ap();

        ap() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke() {
            return LiveBrowserDomainUtils.f2491a.a();
        }
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public void b() {
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public IJsBridgeManager a(ILiveHybridContainer iLiveHybridContainer, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient, int i2) {
        ILiveHybridContainer iLiveHybridContainer2 = (ILiveHybridContainer) ZeusTransformUtils.wrapperContextForParams(iLiveHybridContainer, ILiveHybridContainer.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iLiveHybridContainer2, "container");
        kotlin.jvm.internal.l.d(webView, "webView");
        kotlin.jvm.internal.l.d(webViewClient, "webViewClient");
        kotlin.jvm.internal.l.d(webChromeClient, "webChromeClient");
        JsBridgeManager jsBridgeManager = new JsBridgeManager(iLiveHybridContainer2, webView, webViewClient, webChromeClient, i2, (Function1<? super JsBridgeManager, kotlin.ab>) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite"));
        this.f2816a.add(jsBridgeManager);
        return (IJsBridgeManager) ZeusTransformUtils.preCheckCast(jsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public IJsBridgeManager a(Activity activity, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient, int i2) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(webView, "webView");
        kotlin.jvm.internal.l.d(webViewClient, "webViewClient");
        kotlin.jvm.internal.l.d(webChromeClient, "webChromeClient");
        JsBridgeManager jsBridgeManager = new JsBridgeManager(activity2, webView, webViewClient, webChromeClient, i2, (Function1<? super JsBridgeManager, kotlin.ab>) ZeusTransformUtils.preCheckCast(new b(), Function1.class, "com.byted.broadcast.lite"));
        this.f2816a.add(jsBridgeManager);
        return (IJsBridgeManager) ZeusTransformUtils.preCheckCast(jsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public IJsBridgeManager a(Activity activity, com.bytedance.ies.web.jsbridge2.b bVar, int i2) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(bVar, "bridgeImpl");
        JsBridgeManager jsBridgeManager = new JsBridgeManager(activity2, bVar, i2, (Function1<? super JsBridgeManager, kotlin.ab>) ZeusTransformUtils.preCheckCast(new c(), Function1.class, "com.byted.broadcast.lite"));
        this.f2816a.add(jsBridgeManager);
        return (IJsBridgeManager) ZeusTransformUtils.preCheckCast(jsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public IJsBridgeManager a(ILiveHybridContainer iLiveHybridContainer, com.bytedance.ies.web.jsbridge2.b bVar, int i2) {
        ILiveHybridContainer iLiveHybridContainer2 = (ILiveHybridContainer) ZeusTransformUtils.wrapperContextForParams(iLiveHybridContainer, ILiveHybridContainer.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iLiveHybridContainer2, "container");
        kotlin.jvm.internal.l.d(bVar, "bridgeImpl");
        JsBridgeManager jsBridgeManager = new JsBridgeManager(iLiveHybridContainer2, bVar, i2, (Function1<? super JsBridgeManager, kotlin.ab>) ZeusTransformUtils.preCheckCast(new d(), Function1.class, "com.byted.broadcast.lite"));
        this.f2816a.add(jsBridgeManager);
        return (IJsBridgeManager) ZeusTransformUtils.preCheckCast(jsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public <T> void a(String str, T t2) {
        kotlin.jvm.internal.l.d(str, NotificationCompat.CATEGORY_EVENT);
        Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f2816a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((JsBridgeManager) ZeusTransformUtils.preCheckCast(it.next(), JsBridgeManager.class, "com.byted.broadcast.lite")).a().a(str, t2);
        }
        ((IJSBridgeService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IJSBridgeService.class), IJSBridgeService.class, "com.byted.broadcast.lite")).a(str, t2);
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public Observable<kotlin.ab> a(BaseJsBridgeMethodFactory baseJsBridgeMethodFactory) {
        kotlin.jvm.internal.l.d(baseJsBridgeMethodFactory, "factory");
        if (this.f2817b.add(baseJsBridgeMethodFactory)) {
            BaseJSBridgeMethodFactory b2 = b(baseJsBridgeMethodFactory);
            ((IJSBridgeService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IJSBridgeService.class), IJSBridgeService.class, "com.byted.broadcast.lite")).a(b2);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f2816a, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((JsBridgeManager) ZeusTransformUtils.preCheckCast(it.next(), JsBridgeManager.class, "com.byted.broadcast.lite")).a(baseJsBridgeMethodFactory);
            }
            Observable<kotlin.ab> doOnDispose = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(ak.f2831a, ObservableOnSubscribe.class, "com.byted.broadcast.lite")).doOnDispose((Action) ZeusTransformUtils.preCheckCast(new al(b2, baseJsBridgeMethodFactory), Action.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(doOnDispose, "Observable.create<Unit> …actory)\n                }");
            return doOnDispose;
        }
        Observable<kotlin.ab> create = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(am.f2835a, ObservableOnSubscribe.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(create, "Observable.create {}");
        return create;
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$al */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class al implements Action {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseJSBridgeMethodFactory f2833b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ BaseJsBridgeMethodFactory f2834c;

        al(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory, BaseJsBridgeMethodFactory baseJsBridgeMethodFactory) {
            this.f2833b = baseJSBridgeMethodFactory;
            this.f2834c = baseJsBridgeMethodFactory;
        }

        public final void run() {
            ((IJSBridgeService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IJSBridgeService.class), IJSBridgeService.class, "com.byted.broadcast.lite")).b(this.f2833b);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(JsBridgeService.this.f2816a, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((JsBridgeManager) ZeusTransformUtils.preCheckCast(it.next(), JsBridgeManager.class, "com.byted.broadcast.lite")).b(this.f2834c);
            }
            JsBridgeService.this.f2817b.remove(this.f2834c);
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u001c\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/live/browser/jsbridge/JsBridgeService$getCompatAnnieMethodRegister$1", "Lcom/bytedance/android/annie/api/bridge/BaseJSBridgeMethodFactory;", "getCompatJSBridge", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "manager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "provideLegacyMethods", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "provideStatefulMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "provideStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e extends BaseJSBridgeMethodFactory {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseJsBridgeMethodFactory f2845a;

        e(BaseJsBridgeMethodFactory baseJsBridgeMethodFactory) {
            this.f2845a = baseJsBridgeMethodFactory;
        }

        @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
        public Map<String, com.bytedance.ies.web.a.d> c(IJSBridgeManager iJSBridgeManager) {
            IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(iJSBridgeManager2, "manager");
            return this.f2845a.a(g(iJSBridgeManager2));
        }

        @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
        public Map<String, e.b> b(IJSBridgeManager iJSBridgeManager) {
            IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(iJSBridgeManager2, "manager");
            return this.f2845a.c(g(iJSBridgeManager2));
        }

        @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
        public Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> a(IJSBridgeManager iJSBridgeManager) {
            IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(iJSBridgeManager2, "manager");
            return this.f2845a.b(g(iJSBridgeManager2));
        }

        /* compiled from: JsBridgeService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000q\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u001c\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#H\u0016J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%H\u0016J0\u0010 \u001a\u00020\u0018\"\u0004\b\u0000\u0010&\"\u0004\b\u0001\u0010'2\u0006\u0010!\u001a\u00020\u00162\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u0002H&\u0012\u0004\u0012\u0002H'0(H\u0016J\b\u0010)\u001a\u00020\u0018H\u0016J'\u0010*\u001a\u00020\u0018\"\b\b\u0000\u0010+*\u00020,2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010-\u001a\u0002H+H\u0016¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u00060"}, d2 = {"com/bytedance/android/live/browser/jsbridge/JsBridgeService$getCompatAnnieMethodRegister$1$getCompatJSBridge$1", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "exposedMethodFactory", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeMethodFactory;", "getExposedMethodFactory", "()Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeMethodFactory;", "jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "getJsBridge2", "()Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "supportJsBridge", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2IESSupport;", "getSupportJsBridge", "()Lcom/bytedance/ies/web/jsbridge2/JsBridge2IESSupport;", "getContainer", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "getMethodNameList", "", "", "onGeolocationPermissionsHidePrompt", "", "onGeolocationPermissionsShowPrompt", "origin", "callback", "Landroid/webkit/GeolocationPermissions$Callback;", "registerFromFactory", "factory", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "registerMethod", "name", "method", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", "", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "unregisterFromFactory", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.l$e$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a implements IJsBridgeManager {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ IJSBridgeManager f2846a;

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public void a(String str, GeolocationPermissions.Callback callback) {
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public void d() {
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            /* renamed from: f */
            public ILiveHybridContainer getF() {
                return null;
            }

            a(IJSBridgeManager iJSBridgeManager) {
                this.f2846a = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            /* renamed from: getActivity */
            public Activity getK() {
                return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2846a.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public com.bytedance.ies.web.jsbridge2.y a() {
                return this.f2846a.b();
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public com.bytedance.ies.web.jsbridge2.z b() {
                return this.f2846a.c();
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public <T> void a(String str, T t) {
                kotlin.jvm.internal.l.d(str, "name");
                kotlin.jvm.internal.l.d(t, "data");
                this.f2846a.a(str, (String) t);
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public void c() {
                this.f2846a.a();
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public <P, R> void a(String str, com.bytedance.ies.web.jsbridge2.f<P, R> fVar) {
                kotlin.jvm.internal.l.d(str, "name");
                kotlin.jvm.internal.l.d(fVar, "method");
                this.f2846a.a(str, (com.bytedance.ies.web.jsbridge2.f) fVar);
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public void a(String str, e.b bVar) {
                e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(str, "name");
                kotlin.jvm.internal.l.d(bVar2, "provider");
                this.f2846a.a(str, bVar2);
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public void a(String str, com.bytedance.ies.web.a.d dVar) {
                com.bytedance.ies.web.a.d dVar2 = (com.bytedance.ies.web.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(str, "name");
                kotlin.jvm.internal.l.d(dVar2, "method");
                this.f2846a.a(str, dVar2);
            }

            @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeManager
            public List<String> e() {
                return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
        }

        private final IJsBridgeManager g(IJSBridgeManager iJSBridgeManager) {
            return (IJsBridgeManager) ZeusTransformUtils.preCheckCast(new a((IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite")), IJsBridgeManager.class, "com.byted.broadcast.lite");
        }
    }

    private final BaseJSBridgeMethodFactory b(BaseJsBridgeMethodFactory baseJsBridgeMethodFactory) {
        return (BaseJSBridgeMethodFactory) ZeusTransformUtils.preCheckCast(new e(baseJsBridgeMethodFactory), BaseJSBridgeMethodFactory.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public Observable<SubscriberJsEvent> a(String str) {
        kotlin.jvm.internal.l.d(str, "eventName");
        w.d dVar = new w.d();
        dVar.a = (com.bytedance.ies.xbridge.c.d) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.xbridge.c.d.class, "com.byted.broadcast.lite");
        Observable<SubscriberJsEvent> doOnDispose = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new an(dVar, str), ObservableOnSubscribe.class, "com.byted.broadcast.lite")).doOnDispose((Action) ZeusTransformUtils.preCheckCast(new ao(dVar, str), Action.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(doOnDispose, "Observable.create<Subscr…)\n            }\n        }");
        return doOnDispose;
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/ObservableEmitter;", "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$an */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class an<T> implements ObservableOnSubscribe<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ w.d f2836a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2837b;

        an(w.d dVar, String str) {
            this.f2836a = dVar;
            this.f2837b = str;
        }

        public final void subscribe(ObservableEmitter<SubscriberJsEvent> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(observableEmitter2, "emitter");
            this.f2836a.a = (com.bytedance.ies.xbridge.c.d) ZeusTransformUtils.preCheckCast(new com.bytedance.ies.xbridge.c.d(observableEmitter2) { // from class: com.bytedance.android.live.browser.jsbridge.l.an.1

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ ObservableEmitter f2838a;

                {
                    this.f2838a = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter2, ObservableEmitter.class, "com.byted.broadcast.lite");
                }

                public void a(com.bytedance.ies.xbridge.c.c cVar) {
                    kotlin.jvm.internal.l.d(cVar, "jsEvent");
                    ObservableEmitter observableEmitter3 = this.f2838a;
                    String a2 = cVar.a();
                    com.bytedance.ies.xbridge.n b2 = cVar.b();
                    observableEmitter3.onNext(new SubscriberJsEvent(a2, b2 != null ? b2.b() : null));
                }
            }, com.bytedance.ies.xbridge.c.d.class, "com.byted.broadcast.lite");
            String str = this.f2837b;
            com.bytedance.ies.xbridge.c.d dVar = (com.bytedance.ies.xbridge.c.d) ZeusTransformUtils.preCheckCast(this.f2836a.a, com.bytedance.ies.xbridge.c.d.class, "com.byted.broadcast.lite");
            if (dVar == null) {
                kotlin.jvm.internal.l.a();
            }
            com.bytedance.ies.xbridge.c.b.a(str, dVar);
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ao */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class ao implements Action {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ w.d f2839a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2840b;

        ao(w.d dVar, String str) {
            this.f2839a = dVar;
            this.f2840b = str;
        }

        public final void run() {
            com.bytedance.ies.xbridge.c.d dVar = (com.bytedance.ies.xbridge.c.d) ZeusTransformUtils.preCheckCast(this.f2839a.a, com.bytedance.ies.xbridge.c.d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                com.bytedance.ies.xbridge.c.b.b(this.f2840b, dVar);
            }
        }
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public <T extends LiveRecyclableWidget> Class<T> c() {
        return BridgeSupportWidget.class;
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public com.bytedance.ies.web.jsbridge2.f<?, ?> a(DialogFragment dialogFragment) {
        kotlin.jvm.internal.l.d(dialogFragment, "dialogFragment");
        return (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.browser.jsbridge.newmethods.r(dialogFragment), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public com.bytedance.ies.web.jsbridge2.f<?, ?> b(DialogFragment dialogFragment) {
        kotlin.jvm.internal.l.d(dialogFragment, "dialogFragment");
        return (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(new CloseOpenMethod(null, dialogFragment), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public Map<String, e.b> b(com.bytedance.ies.web.jsbridge2.y yVar, RegisterPolicy registerPolicy) {
        kotlin.jvm.internal.l.d(registerPolicy, "registerPolicy");
        return kotlin.collections.ak.a(new kotlin.n[]{kotlin.t.a("openGallery", g.f2848a), kotlin.t.a("openTimeSchedule", r.f2859a), kotlin.t.a("vibrate", w.f2864a), kotlin.t.a("observeShakeMobile", x.f2865a), kotlin.t.a("openZmCert", y.f2866a), kotlin.t.a("openHostVerify", z.f2867a), kotlin.t.a("liveLoading", aa.f2820a), kotlin.t.a("app.showModal", ab.f2821a), kotlin.t.a("showModal", ac.f2822a), kotlin.t.a("webcastAlertModal", h.f2849a), kotlin.t.a("handleNotificationSettings", i.f2850a), kotlin.t.a("callPhone", j.f2851a), kotlin.t.a("setFansStatus", k.f2852a), kotlin.t.a("startAnimationEvent", l.f2853a), kotlin.t.a("dialog", m.f2854a), kotlin.t.a("comment", n.f2855a), kotlin.t.a("authorization", o.f2856a), kotlin.t.a("fetch", new p(yVar)), kotlin.t.a("fetchPb", q.f2858a), kotlin.t.a("muteLiveRoom", s.f2860a), kotlin.t.a("commercialComponentOperation", t.f2861a), kotlin.t.a("appInfo", new u(yVar)), kotlin.t.a("syncCertificationStatus", v.f2863a)});
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a4\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0001¨\u0006\u00010\u0001¨\u0006\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "", "kotlin.jvm.PlatformType", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class p implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.y f2857a;

        p(com.bytedance.ies.web.jsbridge2.y yVar) {
            this.f2857a = yVar;
        }

        public final com.bytedance.ies.web.jsbridge2.e<Object, Object> provideMethod() {
            Object xVar;
            SettingKey settingKey = LiveConfigSettingKeys.USE_NEW_FETCH_JSB_METHOD;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.USE_NEW_FETCH_JSB_METHOD");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.US…EW_FETCH_JSB_METHOD.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                com.bytedance.ies.web.jsbridge2.y yVar = this.f2857a;
                xVar = new FetchV2Method(yVar != null ? yVar.a() : null);
            } else {
                com.bytedance.ies.web.jsbridge2.y yVar2 = this.f2857a;
                xVar = new com.bytedance.android.live.browser.jsbridge.newmethods.x(yVar2 != null ? yVar2.a() : null);
            }
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(xVar, com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> a(com.bytedance.ies.web.jsbridge2.y yVar, RegisterPolicy registerPolicy) {
        kotlin.jvm.internal.l.d(registerPolicy, "registerPolicy");
        kotlin.n[] nVarArr = new kotlin.n[38];
        nVarArr[0] = kotlin.t.a("getXTtToken", new com.bytedance.android.live.browser.jsbridge.newmethods.aa());
        nVarArr[1] = kotlin.t.a("toast", new bo());
        nVarArr[2] = kotlin.t.a("sendLogV3", new be());
        nVarArr[3] = kotlin.t.a("sendLogV1", new bf());
        nVarArr[4] = kotlin.t.a("reportADLog", new bb());
        nVarArr[5] = kotlin.t.a("open_webview_action", new ax());
        nVarArr[6] = kotlin.t.a("sendMonitor", new com.bytedance.android.live.browser.jsbridge.newmethods.al());
        nVarArr[7] = kotlin.t.a("setBannerVisibility", new com.bytedance.android.live.browser.jsbridge.newmethods.e());
        nVarArr[8] = kotlin.t.a("closeLiveRoom", new com.bytedance.android.live.browser.jsbridge.newmethods.q());
        nVarArr[9] = kotlin.t.a("isTeenMode", new com.bytedance.android.live.browser.jsbridge.newmethods.ag());
        nVarArr[10] = kotlin.t.a("sendPokemon", new com.bytedance.android.live.browser.jsbridge.newmethods.ai());
        nVarArr[11] = kotlin.t.a("statusNotification", new com.bytedance.android.live.browser.jsbridge.newmethods.an());
        nVarArr[12] = kotlin.t.a("resetHostVerify", new ResetHostVerifyMethod());
        nVarArr[13] = kotlin.t.a("saveLocalData", new bd());
        nVarArr[14] = kotlin.t.a("openCashVerify", new OpenCashVerifyMethod());
        nVarArr[15] = kotlin.t.a("addRedDot", new com.bytedance.android.live.browser.jsbridge.newmethods.b());
        nVarArr[16] = kotlin.t.a("openPKPanel", new au());
        nVarArr[17] = kotlin.t.a("monitorLynx", new com.bytedance.android.live.browser.jsbridge.newmethods.ak());
        nVarArr[18] = kotlin.t.a("openPanel", new OpenPanelMethod());
        nVarArr[19] = kotlin.t.a("webviewNavigation", new WebViewNavigationMethod(yVar != null ? yVar.a() : null));
        nVarArr[20] = kotlin.t.a("setBottomBannerVisibility", new com.bytedance.android.live.browser.jsbridge.newmethods.f());
        nVarArr[21] = kotlin.t.a("fansClubMsgGuide", new bl());
        nVarArr[22] = kotlin.t.a("pull_down_height", new WebDialogPullDownHeightMethod());
        nVarArr[23] = kotlin.t.a("dialogPullDownClose", new WebDialogPullDownCloseMethod());
        nVarArr[24] = kotlin.t.a("openFaceStickerPanel", new ShowStikerMethod());
        nVarArr[25] = kotlin.t.a("webcastBroadcast", new com.bytedance.android.live.browser.jsbridge.newmethods.g());
        nVarArr[26] = kotlin.t.a("getClientSetting", new ReadSettingMethod());
        nVarArr[27] = kotlin.t.a("__getCurrentState", new GetCurrentStateMethod());
        nVarArr[28] = kotlin.t.a("GetMaixuRoomStatus", new com.bytedance.android.live.browser.jsbridge.newmethods.af());
        nVarArr[29] = kotlin.t.a("getMaixuRoomStatus", new com.bytedance.android.live.browser.jsbridge.newmethods.af());
        nVarArr[30] = kotlin.t.a("isInstalledApp", new com.bytedance.android.live.browser.jsbridge.newmethods.m());
        nVarArr[31] = kotlin.t.a("openCommentPanel", new OpenCommentPanelMethod());
        nVarArr[32] = kotlin.t.a("handleSharedKv", new SharedKVMethods());
        nVarArr[33] = kotlin.t.a("reportStarEvent", new LiveLoggerMethod());
        nVarArr[34] = kotlin.t.a("dismissFinishPage", new DismissFinishPageMethod());
        nVarArr[35] = kotlin.t.a("setStorage", new ah.c());
        nVarArr[36] = kotlin.t.a("getStorage", new ah.a());
        nVarArr[37] = kotlin.t.a("removeStorage", new ah.b());
        return kotlin.collections.ak.a(nVarArr);
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/browser/jsbridge/JsBridgeService$provideStateFulFragmentMethods$1", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/android/live/browser/jsbridge/upload/UploadPhotoMethod;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "provideRealMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ad */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ad extends FragmentStateFulProvider<com.bytedance.android.live.browser.jsbridge.i.b> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f2823a;

        ad(Fragment fragment) {
            this.f2823a = fragment;
        }

        @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
        public com.bytedance.ies.web.jsbridge2.e<?, ?> b() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.browser.jsbridge.i.b(this.f2823a), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.api.container.HybridFragment.b
        public void a(int i, int i2, Intent intent) {
            com.bytedance.android.live.browser.jsbridge.i.b bVar = (com.bytedance.android.live.browser.jsbridge.i.b) ZeusTransformUtils.preCheckCast(a(), com.bytedance.android.live.browser.jsbridge.i.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.a(i, i2, intent);
            }
        }
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public Map<String, FragmentStateFulProvider<? extends com.bytedance.ies.web.jsbridge2.e<?, ?>>> a(Fragment fragment) {
        kotlin.jvm.internal.l.d(fragment, "fragment");
        return kotlin.collections.ak.a(new kotlin.n[]{kotlin.t.a("uploadPhoto", new ad(fragment)), kotlin.t.a("uploadPicture", new ae(fragment)), kotlin.t.a("uploadVideo", new af(fragment)), kotlin.t.a("upload", new ag(fragment))});
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/browser/jsbridge/JsBridgeService$provideStateFulFragmentMethods$2", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/android/live/browser/jsbridge/upload/UploadPhotoV2Method;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "provideRealMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ae */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ae extends FragmentStateFulProvider<com.bytedance.android.live.browser.jsbridge.i.c> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f2824a;

        ae(Fragment fragment) {
            this.f2824a = fragment;
        }

        @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
        public com.bytedance.ies.web.jsbridge2.e<?, ?> b() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.browser.jsbridge.i.c(this.f2824a), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.api.container.HybridFragment.b
        public void a(int i, int i2, Intent intent) {
            com.bytedance.android.live.browser.jsbridge.i.c cVar = (com.bytedance.android.live.browser.jsbridge.i.c) ZeusTransformUtils.preCheckCast(a(), com.bytedance.android.live.browser.jsbridge.i.c.class, "com.byted.broadcast.lite");
            if (cVar != null) {
                cVar.a(i, i2, intent);
            }
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/browser/jsbridge/JsBridgeService$provideStateFulFragmentMethods$3", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/android/live/browser/jsbridge/upload/UploadVideoMethod;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "provideRealMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$af */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class af extends FragmentStateFulProvider<com.bytedance.android.live.browser.jsbridge.i.d> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f2825a;

        af(Fragment fragment) {
            this.f2825a = fragment;
        }

        @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
        public com.bytedance.ies.web.jsbridge2.e<?, ?> b() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.browser.jsbridge.i.d(this.f2825a), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.api.container.HybridFragment.b
        public void a(int i, int i2, Intent intent) {
            com.bytedance.android.live.browser.jsbridge.i.d dVar = (com.bytedance.android.live.browser.jsbridge.i.d) ZeusTransformUtils.preCheckCast(a(), com.bytedance.android.live.browser.jsbridge.i.d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                dVar.a(i, i2, intent);
            }
        }
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/browser/jsbridge/JsBridgeService$provideStateFulFragmentMethods$4", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/android/live/browser/jsbridge/upload/EncryptedUploadMethod;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "provideRealMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ag */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ag extends FragmentStateFulProvider<com.bytedance.android.live.browser.jsbridge.i.a> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f2826a;

        ag(Fragment fragment) {
            this.f2826a = fragment;
        }

        @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
        public com.bytedance.ies.web.jsbridge2.e<?, ?> b() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.browser.jsbridge.i.a(this.f2826a), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.api.container.HybridFragment.b
        public void a(int i, int i2, Intent intent) {
            com.bytedance.android.live.browser.jsbridge.i.a aVar = (com.bytedance.android.live.browser.jsbridge.i.a) ZeusTransformUtils.preCheckCast(a(), com.bytedance.android.live.browser.jsbridge.i.a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                aVar.a(i, i2, intent);
            }
        }
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public com.bytedance.ies.web.jsbridge2.e<?, ?> a(View view) {
        kotlin.jvm.internal.l.d(view, "view");
        return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(new ClipScreenMethod(view), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public IStateObservingService.c a(String str, IJSBridgeManager iJSBridgeManager) {
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(iJSBridgeManager2, "jsBridgeManager");
        return (IStateObservingService.c) ZeusTransformUtils.preCheckCast(new StateObserver(), IStateObservingService.c.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public void d() {
        com.bytedance.ies.sdk.widgets.a aVar = null;
        DataShareRegisterCenter.f1712a.a((IDataObservableProvider) ZeusTransformUtils.preCheckCast(new CurrentUserState(aVar, 1, aVar), IDataObservableProvider.class, "com.byted.broadcast.lite")).subscribe();
        DataShareRegisterCenter.f1712a.a((IDataProvider) ZeusTransformUtils.preCheckCast(new LogState(), IDataProvider.class, "com.byted.broadcast.lite"));
        DataShareRegisterCenter.f1712a.a((IDataProvider) ZeusTransformUtils.preCheckCast(new NetworkState(), IDataProvider.class, "com.byted.broadcast.lite"));
        DataShareRegisterCenter.f1712a.a((IDataProvider) ZeusTransformUtils.preCheckCast(new SettingsState(), IDataProvider.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public void a(IJSBridgeManager iJSBridgeManager) {
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iJSBridgeManager2, "jsBridgeManager");
        ((IHostWebView) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostWebView.class), IHostWebView.class, "com.byted.broadcast.lite")).initXBridge();
        XbridgeManager.f3086a.a(iJSBridgeManager2);
    }

    @Override // com.bytedance.android.live.browser.IJsBridgeService
    public Observable<kotlin.ab> a(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory) {
        kotlin.jvm.internal.l.d(baseJSBridgeMethodFactory, "annieFactory");
        if (this.d.add(baseJSBridgeMethodFactory)) {
            ((IJSBridgeService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IJSBridgeService.class), IJSBridgeService.class, "com.byted.broadcast.lite")).a(baseJSBridgeMethodFactory);
            Observable<kotlin.ab> doOnDispose = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(ah.f2827a, ObservableOnSubscribe.class, "com.byted.broadcast.lite")).doOnDispose((Action) ZeusTransformUtils.preCheckCast(new ai(baseJSBridgeMethodFactory), Action.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(doOnDispose, "Observable.create<Unit> …actory)\n                }");
            return doOnDispose;
        }
        Observable<kotlin.ab> create = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(aj.f2830a, ObservableOnSubscribe.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(create, "Observable.create {}");
        return create;
    }

    /* compiled from: JsBridgeService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.l$ai */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class ai implements Action {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseJSBridgeMethodFactory f2829b;

        ai(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory) {
            this.f2829b = baseJSBridgeMethodFactory;
        }

        public final void run() {
            ((IJSBridgeService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IJSBridgeService.class), IJSBridgeService.class, "com.byted.broadcast.lite")).b(this.f2829b);
            JsBridgeService.this.d.remove(this.f2829b);
        }
    }
}
