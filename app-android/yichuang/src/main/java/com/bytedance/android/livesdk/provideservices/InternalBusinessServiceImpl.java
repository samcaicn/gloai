package com.bytedance.android.livesdk.provideservices;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.w;
import com.bytedance.android.live.browser.x;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.provideservices.wrapper.LynxCallbackProxy;
import com.bytedance.android.livesdk.provideservices.wrapper.LynxComponentProxy;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.jsb.IExternalAnnieLifecycle;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.android.livesdkapi.room.IExternalFunctionInjector;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.state.AppState;
import com.bytedance.android.livesdkapi.service.IExternalLiveLynxCallback;
import com.bytedance.android.livesdkapi.service.IExternalLynxComponent;
import com.bytedance.android.livesdkapi.service.IInternalBusinessService;
import com.bytedance.android.livesdkapi.sti.ISTIService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: InternalBusinessServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J'\u0010 \u001a\u0002H!\"\b\b\u0000\u0010!*\u00020\"2\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u0002H!H\u0016¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020'H\u0016J\u001a\u0010(\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J#\u0010/\u001a\u00020\u0004\"\u0004\b\u0000\u0010!2\u0006\u00100\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u0002H!H\u0016¢\u0006\u0002\u00101¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/provideservices/InternalBusinessServiceImpl;", "Lcom/bytedance/android/livesdkapi/service/IInternalBusinessService;", "()V", "asyncCommerceGoodsPageStatus", "", "status", "", "changeRoomWindowCount", "add", "", "createHybrideCard", "Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveAnnieComponent;", "context", "Landroid/content/Context;", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "lifecycle", "Lcom/bytedance/android/livesdkapi/jsb/IExternalAnnieLifecycle;", "createLynxComponent", "Lcom/bytedance/android/livesdkapi/service/IExternalLynxComponent;", "activity", "Landroid/app/Activity;", "url", "", "callback", "Lcom/bytedance/android/livesdkapi/service/IExternalLiveLynxCallback;", "enqueueEvent", "eventName", Api.COL_PARAM, "Lorg/json/JSONObject;", "getAppState", "Lcom/bytedance/android/livesdkapi/room/state/AppState;", "getLiveSettingValue", "T", "", Api.KEY_ENCRYPT_RESP_KEY, "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getSTIService", "Lcom/bytedance/android/livesdkapi/sti/ISTIService;", "handleSchema", "injectRoomControllerProvider", "controllerProvider", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomControllerProvider;", "registerJsEventSubscriber", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "sendEventToAllJsBridges", Api.KEY_V1, "(Ljava/lang/String;Ljava/lang/Object;)V", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.provideservices.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class InternalBusinessServiceImpl implements IInternalBusinessService {
    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public void injectRoomControllerProvider(ILiveRoomControllerProvider controllerProvider) {
        ILiveRoomControllerProvider iLiveRoomControllerProvider = (ILiveRoomControllerProvider) ZeusTransformUtils.wrapperContextForParams(controllerProvider, ILiveRoomControllerProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IExternalFunctionInjector.class), IExternalFunctionInjector.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLiveRoomControllerProvider == null) {
            l.a();
        }
        iExternalFunctionInjector.injectRoomControllerProvider(iLiveRoomControllerProvider);
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public void asyncCommerceGoodsPageStatus(int status) {
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eo;
        l.b(cVar, "LivePluginProperties.COMMERCE_GOODS_PAGE_STATUS");
        cVar.setValue(Integer.valueOf(status));
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public void handleSchema(Context context, Uri uri) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(uri, AppConstants.BUNDLE_URI);
        h.k().i().handle(context2, uri.toString());
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public <T> T getLiveSettingValue(String key, T defaultValue) {
        l.d(key, Api.KEY_ENCRYPT_RESP_KEY);
        l.d(defaultValue, "defaultValue");
        if (l.a(key, "live_new_common_slot")) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_NEW_COMMON_SLOT;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_NEW_COMMON_SLOT");
            Object value = settingKey.getValue();
            if (!ZeusTransformUtils.instanceOf(value, Object.class)) {
                value = null;
            }
            return value != null ? (T) value : defaultValue;
        }
        T t = (T) n.a("key_ttlive_sdk_setting", key, (Type) ZeusTransformUtils.preCheckCast(defaultValue.getClass(), Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), defaultValue);
        l.b(t, "SettingUtil.getValue(Set…class.java, defaultValue)");
        return t;
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public ISTIService getSTIService() {
        return (ISTIService) ZeusTransformUtils.preCheckCast(STIServiceImpl.a, ISTIService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public IExternalLynxComponent createLynxComponent(Activity activity, String url, IExternalLiveLynxCallback callback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IExternalLiveLynxCallback iExternalLiveLynxCallback = (IExternalLiveLynxCallback) ZeusTransformUtils.wrapperContextForParams(callback, IExternalLiveLynxCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(activity2, "activity");
        l.d(url, "url");
        com.bytedance.android.live.lynx.a.a a = IBrowserService.b.a((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), activity2, 0, url, false, (x) null, (w) ZeusTransformUtils.preCheckCast(new LynxCallbackProxy(iExternalLiveLynxCallback), w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 18, (Object) null);
        if (a != null) {
            return (IExternalLynxComponent) ZeusTransformUtils.preCheckCast(new LynxComponentProxy(a), IExternalLynxComponent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public Observable<SubscriberJsEvent> registerJsEventSubscriber(String eventName) {
        l.d(eventName, "eventName");
        return ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).registerJsEventSubscriber(eventName);
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public <T> void sendEventToAllJsBridges(String event, T params) {
        l.d(event, Api.KEY_V1);
        ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).sendEventToAllJsBridges(event, params);
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public void enqueueEvent(String eventName, JSONObject params) {
        l.d(eventName, "eventName");
        l.d(params, Api.COL_PARAM);
        ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).enqueueEvent(eventName, params);
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public void changeRoomWindowCount(boolean add) {
        if (add) {
            com.bytedance.android.livesdk.c.a().b();
        } else {
            com.bytedance.android.livesdk.c.a().c();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public IExternalLiveAnnieComponent createHybrideCard(Context context, Uri uri, IExternalAnnieLifecycle lifecycle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IExternalAnnieLifecycle iExternalAnnieLifecycle = (IExternalAnnieLifecycle) ZeusTransformUtils.wrapperContextForParams(lifecycle, IExternalAnnieLifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(uri, AppConstants.BUNDLE_URI);
        l.d(iExternalAnnieLifecycle, "lifecycle");
        IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IExternalBrowserService.class), IExternalBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IExternalLiveAnnieComponent createHybrideCard = iExternalBrowserService != null ? iExternalBrowserService.createHybrideCard(context2, uri, iExternalAnnieLifecycle) : null;
        StringBuilder sb = new StringBuilder();
        sb.append("createHybrideCard service=");
        Object obj = iExternalBrowserService;
        if (iExternalBrowserService == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(" hybridCard=");
        sb.append(createHybrideCard != null ? createHybrideCard : "null");
        Log.d("shopping-debug", sb.toString());
        return createHybrideCard;
    }

    @Override // com.bytedance.android.livesdkapi.service.IInternalBusinessService
    public AppState getAppState() {
        AppState appState = new AppState();
        appState.setAppName(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appName());
        appState.setClientKey(BDLiveSdk.getAppInfo().clientKey());
        return appState;
    }
}
