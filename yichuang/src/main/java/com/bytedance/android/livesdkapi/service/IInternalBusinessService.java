package com.bytedance.android.livesdkapi.service;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.jsb.IExternalAnnieLifecycle;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.state.AppState;
import com.bytedance.android.livesdkapi.sti.ISTIService;
import com.bytedance.applog.server.Api;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: IInternalBusinessService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\"\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J$\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u001eH&J'\u0010\u001f\u001a\u0002H \"\b\b\u0000\u0010 *\u00020\u00012\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u0002H H&¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020%H&J\u001a\u0010&\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0012\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010)H&J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010\u001a\u001a\u00020\u0016H&J#\u0010-\u001a\u00020\u0003\"\u0004\b\u0000\u0010 2\u0006\u0010.\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u0002H H&¢\u0006\u0002\u0010/¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdkapi/service/IInternalBusinessService;", "", "asyncCommerceGoodsPageStatus", "", "status", "", "changeRoomWindowCount", "add", "", "createHybrideCard", "Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveAnnieComponent;", "context", "Landroid/content/Context;", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "lifecycle", "Lcom/bytedance/android/livesdkapi/jsb/IExternalAnnieLifecycle;", "createLynxComponent", "Lcom/bytedance/android/livesdkapi/service/IExternalLynxComponent;", "activity", "Landroid/app/Activity;", "url", "", "callback", "Lcom/bytedance/android/livesdkapi/service/IExternalLiveLynxCallback;", "enqueueEvent", "eventName", Api.COL_PARAM, "Lorg/json/JSONObject;", "getAppState", "Lcom/bytedance/android/livesdkapi/room/state/AppState;", "getLiveSettingValue", "T", Api.KEY_ENCRYPT_RESP_KEY, "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getSTIService", "Lcom/bytedance/android/livesdkapi/sti/ISTIService;", "handleSchema", "injectRoomControllerProvider", "controllerProvider", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomControllerProvider;", "registerJsEventSubscriber", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "sendEventToAllJsBridges", Api.KEY_V1, "(Ljava/lang/String;Ljava/lang/Object;)V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IInternalBusinessService {
    void asyncCommerceGoodsPageStatus(int status);

    void changeRoomWindowCount(boolean add);

    IExternalLiveAnnieComponent createHybrideCard(Context context, Uri uri, IExternalAnnieLifecycle lifecycle);

    IExternalLynxComponent createLynxComponent(Activity activity, String url, IExternalLiveLynxCallback callback);

    void enqueueEvent(String eventName, JSONObject params);

    AppState getAppState();

    <T> T getLiveSettingValue(String key, T defaultValue);

    ISTIService getSTIService();

    void handleSchema(Context context, Uri uri);

    void injectRoomControllerProvider(ILiveRoomControllerProvider controllerProvider);

    Observable<SubscriberJsEvent> registerJsEventSubscriber(String eventName);

    <T> void sendEventToAllJsBridges(String event, T params);
}
