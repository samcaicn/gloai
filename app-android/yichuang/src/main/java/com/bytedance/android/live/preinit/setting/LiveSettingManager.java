package com.bytedance.android.live.preinit.setting;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.sp.TTOpenLiveSettingUtil;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.util.LiveSDKConstUtil;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveSettingManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0003J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/preinit/setting/LiveSettingManager;", "", "()V", "ASYNC_SETTING", "", "SETTING_PATH", "getSettingsTasksInIoThread", "", "context", "Landroid/content/Context;", "syncLiveSDKSettings", "livehostadapter_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveSettingManager {
    public static final String ASYNC_SETTING = "enable_async_settings";
    public static final LiveSettingManager INSTANCE = new LiveSettingManager();
    public static final String SETTING_PATH = "/webcast/openapi/setting/";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSettingManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/google/gson/JsonObject;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<JsonObject> {
        final /* synthetic */ Context a;

        b(Context context) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JsonObject jsonObject) {
            TTOpenLiveSettingUtil.updateSettings(this.a, jsonObject);
        }
    }

    private LiveSettingManager() {
    }

    public final void syncLiveSDKSettings(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        if (TTOpenLiveSettingUtil.isAsyncSettingEnable()) {
            Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context3, "context.applicationContext");
            getSettingsTasksInIoThread(context3);
        } else {
            Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context4, "context.applicationContext");
            new SettingsGetTask(context4).execute1(new String[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSettingManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "Lcom/google/gson/JsonObject;", "subscribe"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements ObservableOnSubscribe<T> {
        public static final a a = new a();

        a() {
        }

        public final void subscribe(ObservableEmitter<JsonObject> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            l.d(observableEmitter2, "it");
            IHostNetwork iHostNetwork = (IHostNetwork) ZeusTransformUtils.preCheckCast(e.a(IHostNetwork.class), IHostNetwork.class, "com.byted.broadcast.lite");
            String hostDomain = iHostNetwork != null ? iHostNetwork.getHostDomain() : null;
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(hostDomain, CharSequence.class, "com.byted.broadcast.lite"))) {
                UrlBuilder urlBuilder = new UrlBuilder("https://" + hostDomain + LiveSettingManager.SETTING_PATH);
                IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
                urlBuilder.addParam("webcast_app_id", iHostContext != null ? iHostContext.appId() : 0);
                String sdkVersion = LiveSDKConstUtil.getSdkVersion();
                l.b(sdkVersion, "it");
                if (!(((CharSequence) ZeusTransformUtils.preCheckCast(sdkVersion, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                    sdkVersion = null;
                }
                if (sdkVersion != null) {
                    urlBuilder.addParam("webcast_sdk_version", sdkVersion);
                }
                try {
                    String str = NetworkClient.getDefault().get(urlBuilder.build());
                    l.b(str, "it");
                    String str2 = ((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? str : null;
                    if (str2 != null) {
                        LiveInitSettingKeys.canReadPerformanceSettings = true;
                        JsonObject a2 = ((LiveSDKSettingResponse) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str2, LiveSDKSettingResponse.class), LiveSDKSettingResponse.class, "com.byted.broadcast.lite")).getA();
                        if (a2 != null) {
                            observableEmitter2.onNext(a2);
                        }
                    }
                } catch (Exception e) {
                    com.bytedance.android.live.core.b_.a.b("ttlive_error", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            observableEmitter2.onComplete();
        }
    }

    private final void getSettingsTasksInIoThread(Context context) {
        Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(a.a, ObservableOnSubscribe.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite"));
    }
}
