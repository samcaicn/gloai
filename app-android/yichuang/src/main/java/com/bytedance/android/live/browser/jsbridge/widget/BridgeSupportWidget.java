package com.bytedance.android.live.browser.jsbridge.widget;

import android.app.Activity;
import com.bytedance.android.annie.api.d.subscribe.IDataObservableProvider;
import com.bytedance.android.annie.service.data.DataShareRegisterCenter;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.JsBridgeService;
import com.bytedance.android.live.browser.jsbridge.newmethods.RegisterMessageMethod;
import com.bytedance.android.live.browser.jsbridge.state.BaseState;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.observable.CurrentRoomState;
import com.bytedance.android.live.browser.jsbridge.state.observable.CurrentUserState;
import com.bytedance.android.live.browser.jsbridge.state.p001b.DouPlusState;
import com.bytedance.android.live.browser.jsbridge.state.p001b.LinkMicState;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.k;
import kotlin.t;

/* compiled from: BridgeSupportWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0016\u001a\u00020\u00172\u0010\u0010\u0018\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00172\u0010\u0010\u0018\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001d\u001a\u00020\u0017H\u0016J\u0018\u0010\u001e\u001a\u00020\u0017*\u00020\u00102\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 H\u0002R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/widget/BridgeSupportWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "<set-?>", "Lcom/bytedance/android/live/browser/jsbridge/JsBridgeService;", "jsBridgeService", "getJsBridgeService", "()Lcom/bytedance/android/live/browser/jsbridge/JsBridgeService;", "setJsBridgeService", "(Lcom/bytedance/android/live/browser/jsbridge/JsBridgeService;)V", "Lcom/google/gson/Gson;", "jsGson", "getJsGson", "()Lcom/google/gson/Gson;", "setJsGson", "(Lcom/google/gson/Gson;)V", "Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;", "stateObservingService", "getStateObservingService", "()Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;", "setStateObservingService", "(Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;)V", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "autoDisposeRegister", "state", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseState;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BridgeSupportWidget extends LiveRecyclableWidget {

    /* renamed from: a, reason: collision with root package name */
    public JsBridgeService f3078a;

    /* renamed from: b, reason: collision with root package name */
    public StateObservingService f3079b;

    /* renamed from: c, reason: collision with root package name */
    public Gson f3080c;

    @Inject
    public final void a(JsBridgeService jsBridgeService) {
        l.d(jsBridgeService, "<set-?>");
        this.f3078a = jsBridgeService;
    }

    @Inject
    public final void a(StateObservingService stateObservingService) {
        l.d(stateObservingService, "<set-?>");
        this.f3079b = stateObservingService;
    }

    @Inject
    public final void a(Gson gson) {
        l.d(gson, "<set-?>");
        this.f3080c = gson;
    }

    public void a(Object[] objArr) {
        BrowserServiceImpl.INSTANCE.a().d().a(this);
    }

    public void b(Object[] objArr) {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            JsBridgeService jsBridgeService = this.f3078a;
            if (jsBridgeService == null) {
                l.c("jsBridgeService");
            }
            ((y) ZeusTransformUtils.preCheckCast(jsBridgeService.a((BaseJsBridgeMethodFactory) ZeusTransformUtils.preCheckCast(new a(), BaseJsBridgeMethodFactory.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a();
            JsBridgeService jsBridgeService2 = this.f3078a;
            if (jsBridgeService2 == null) {
                l.c("jsBridgeService");
            }
            ((y) ZeusTransformUtils.preCheckCast(jsBridgeService2.a((BaseJsBridgeMethodFactory) ZeusTransformUtils.preCheckCast(new b(), BaseJsBridgeMethodFactory.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a();
            StateObservingService stateObservingService = this.f3079b;
            if (stateObservingService == null) {
                l.c("stateObservingService");
            }
            a(stateObservingService, (BaseState) ZeusTransformUtils.preCheckCast(new CurrentRoomState(aVar), BaseState.class, "com.byted.broadcast.lite"));
            a(stateObservingService, (BaseState) ZeusTransformUtils.preCheckCast(new DouPlusState(aVar), BaseState.class, "com.byted.broadcast.lite"));
            a(stateObservingService, (BaseState) ZeusTransformUtils.preCheckCast(new LinkMicState(aVar), BaseState.class, "com.byted.broadcast.lite"));
            IStateObservingService.b bVar = stateObservingService.a().get(IStateObservingService.d.CURRENT_USER.getI());
            if (!ZeusTransformUtils.instanceOf(bVar, CurrentUserState.class)) {
                bVar = null;
            }
            CurrentUserState currentUserState = (CurrentUserState) ZeusTransformUtils.preCheckCast(bVar, CurrentUserState.class, "com.byted.broadcast.lite");
            if (currentUserState != null) {
                currentUserState.a(aVar);
            }
            DataShareRegisterCenter.f1712a.a((IDataObservableProvider) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.browser.jsbridge.a.observable.CurrentRoomState(this.dataCenter), IDataObservableProvider.class, "com.byted.broadcast.lite")).subscribe();
        }
    }

    /* compiled from: BridgeSupportWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/browser/jsbridge/widget/BridgeSupportWidget$onLoad$1", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "provideStatelessMethods", "", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "manager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends BaseJsBridgeMethodFactory {
        a() {
        }

        @Override // com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory
        public Map<String, f<?, ?>> b(IJsBridgeManager iJsBridgeManager) {
            l.d((IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite"), "manager");
            return ak.a(t.a("gotoLive", new com.bytedance.android.live.browser.jsbridge.f.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a(BridgeSupportWidget.this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), BridgeSupportWidget.this.dataCenter)));
        }
    }

    /* compiled from: BridgeSupportWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/browser/jsbridge/widget/BridgeSupportWidget$onLoad$2", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "provideStatefulMethods", "", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "manager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "provideStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends BaseJsBridgeMethodFactory {
        b() {
        }

        @Override // com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory
        public Map<String, f<?, ?>> b(IJsBridgeManager iJsBridgeManager) {
            l.d((IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite"), "manager");
            return ak.a(t.a("gotoLive", new com.bytedance.android.live.browser.jsbridge.f.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a(BridgeSupportWidget.this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), BridgeSupportWidget.this.dataCenter)));
        }

        /* compiled from: BridgeSupportWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\tH\u0016R\u001b\u0010\u0002\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"com/bytedance/android/live/browser/jsbridge/widget/BridgeSupportWidget$onLoad$2$provideStatefulMethods$1", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "registerMethod", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/RegisterMessageMethod;", "getRegisterMethod", "()Lcom/bytedance/android/live/browser/jsbridge/newmethods/RegisterMessageMethod;", "registerMethod$delegate", "Lkotlin/Lazy;", "provideMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a implements e.b {

            /* renamed from: b, reason: collision with root package name */
            private final g f3084b = h.a(k.c, (Function0) ZeusTransformUtils.preCheckCast(new C0093a(), Function0.class, "com.byted.broadcast.lite"));

            public final RegisterMessageMethod a() {
                return (RegisterMessageMethod) ZeusTransformUtils.preCheckCast(this.f3084b.a(), RegisterMessageMethod.class, "com.byted.broadcast.lite");
            }

            a() {
            }

            /* compiled from: BridgeSupportWidget.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/RegisterMessageMethod;", "invoke"}, k = 3, mv = {1, 1, 16})
            /* renamed from: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$b$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            static final class C0093a extends m implements Function0<RegisterMessageMethod> {
                C0093a() {
                    super(0);
                }

                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final RegisterMessageMethod invoke() {
                    com.bytedance.ies.sdk.widgets.a aVar = BridgeSupportWidget.this.dataCenter;
                    l.b(aVar, "dataCenter");
                    return new RegisterMessageMethod(aVar);
                }
            }

            public e<?, ?> provideMethod() {
                return (e) ZeusTransformUtils.preCheckCast(a(), e.class, "com.byted.broadcast.lite");
            }
        }

        @Override // com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory
        public Map<String, e.b> c(IJsBridgeManager iJsBridgeManager) {
            l.d((IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite"), "manager");
            return ak.a(t.a("registerMessage", new a()));
        }
    }

    public void a_() {
        StateObservingService stateObservingService = this.f3079b;
        if (stateObservingService == null) {
            l.c("stateObservingService");
        }
        IStateObservingService.b bVar = stateObservingService.a().get(IStateObservingService.d.CURRENT_USER.name());
        if (!ZeusTransformUtils.instanceOf(bVar, CurrentUserState.class)) {
            bVar = null;
        }
        CurrentUserState currentUserState = (CurrentUserState) ZeusTransformUtils.preCheckCast(bVar, CurrentUserState.class, "com.byted.broadcast.lite");
        if (currentUserState != null) {
            currentUserState.a((com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(StateObservingService stateObservingService, BaseState<?> baseState) {
        ((y) ZeusTransformUtils.preCheckCast(stateObservingService.a(baseState).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a();
    }
}
