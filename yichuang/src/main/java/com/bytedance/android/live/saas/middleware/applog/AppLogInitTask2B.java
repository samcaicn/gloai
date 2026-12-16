package com.bytedance.android.live.saas.middleware.applog;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.BDLiveSdkSubject;
import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.login.ILogin;
import com.bytedance.android.live.saas.middleware.utils.PluginInfoUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.UriConfig;
import com.bytedance.applog.util.EventsSenderUtils;
import com.bytedance.ies.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: AppLogInitTask2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0002J\b\u0010\u0015\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/applog/AppLogInitTask2B;", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/live/saas/middleware/applog/AppLogConfig;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "attachUid", "", "uid", "", "getProp", "key", "init", "app", "Landroid/app/Application;", "params", "initToBLogSDK", "unInit", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AppLogInitTask2B implements ISdkInitTask<AppLogConfig> {
    private static boolean appLogInit;
    private CompositeDisposable compositeDisposable = new CompositeDisposable();

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = TAG;
    private static final String TAG = TAG;

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public /* synthetic */ void init(Application application, AppLogConfig appLogConfig) {
        init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (AppLogConfig) ZeusTransformUtils.preCheckCast(appLogConfig, AppLogConfig.class, "com.byted.broadcast.lite"));
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        l.d(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    /* compiled from: AppLogInitTask2B.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/applog/AppLogInitTask2B$Companion;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "appLogInit", "", "getAppLogInit", "()Z", "setAppLogInit", "(Z)V", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final String getTAG() {
            return AppLogInitTask2B.TAG;
        }

        public final boolean getAppLogInit() {
            return AppLogInitTask2B.appLogInit;
        }

        public final void setAppLogInit(boolean z) {
            AppLogInitTask2B.appLogInit = z;
        }
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application app, AppLogConfig params) {
        Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        l.d(application, "app");
        l.d(params, "params");
        initToBLogSDK(application, params);
    }

    private final void initToBLogSDK(Application app, AppLogConfig params) {
        Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        if (appLogInit) {
            Log.d(TAG, "applog already init");
            return;
        }
        appLogInit = true;
        IAppInfo appInfo = BDLiveSdk.getAppInfo();
        if (params.getAppLogId() == null) {
            Log.e(TAG, "initToBLogSDK: params.appLogId == null");
        }
        InitConfig initConfig = new InitConfig("352969", appInfo.channel());
        initConfig.setAppName("com.bytedance.openaweme");
        if (appInfo.isDebug() && appInfo.isBoe()) {
            a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "applog_stats").a();
            initConfig.setUriConfig(UriConfig.createByDomain("https://boe.i.snssdk.com", (String[]) null));
            AppLog.getDid();
        } else {
            initConfig.setUriConfig(0);
        }
        initConfig.setVersion(appInfo.versionName());
        initConfig.setVersionCode(appInfo.versionCode());
        initConfig.setLocalTest(l.a("true", getProp("debug.ttlive.applog.local_test")));
        initConfig.setUpdateVersionCode(appInfo.updateVersionCode());
        initConfig.setAutoStart(true);
        initConfig.setMacEnable(false);
        initConfig.setImeiEnable(false);
        try {
            if (params.isStopOnEnterBackground()) {
                initConfig.setStopOnEnterBackgroundEnabled(true);
                initConfig.setHandleLifeCycle(true);
            }
        } catch (Throwable unused) {
            Log.i("live init", "applog init error: stop on background");
        }
        AppLog.init((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"), initConfig);
        AppLog.addDataObserver((IDataObserver) ZeusTransformUtils.preCheckCast(new IDataObserver() { // from class: com.bytedance.android.live.saas.middleware.applog.AppLogInitTask2B$initToBLogSDK$1
            public void onAbVidsChange(String p0, String p1) {
            }

            public void onRemoteAbConfigGet(boolean p0, JSONObject p1) {
            }

            public void onRemoteConfigGet(boolean p0, JSONObject p1) {
            }

            public void onIdLoaded(String did, String iid, String ssid) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(did, CharSequence.class, "com.byted.broadcast.lite");
                if (charSequence == null || charSequence.length() == 0) {
                    CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(iid, CharSequence.class, "com.byted.broadcast.lite");
                    if (charSequence2 == null || charSequence2.length() == 0) {
                        return;
                    }
                }
                BDLiveSdkSubject.INSTANCE.getIdSubject().onNext(new n(did, iid));
            }

            public void onRemoteIdGet(boolean changed, String oldDid, String newDid, String oldIid, String newIid, String oldSsid, String newSsid) {
                if (changed) {
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(oldDid, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(newDid, CharSequence.class, "com.byted.broadcast.lite")) && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(newIid, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(oldIid, CharSequence.class, "com.byted.broadcast.lite"))) {
                        return;
                    }
                    BDLiveSdkSubject.INSTANCE.getIdSubject().onNext(new n(newDid, newIid));
                }
            }
        }, IDataObserver.class, "com.byted.broadcast.lite"));
        if (appInfo.isDebug() || initConfig.getLocalTest() || l.a(initConfig.getChannel(), "local_test")) {
            EventsSenderUtils.setEventsSenderEnable("352969", true, (Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"));
            EventsSenderUtils.setEventVerifyHost("352969", "https://log.snssdk.com");
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        String appLogId = params.getAppLogId();
        l.b(appLogId, "params.appLogId");
        map.put("origin_app_id", appLogId);
        map.put("origin_app_name", BDLiveSdk.getAppInfo().appName());
        map.put("sdk_version_code", String.valueOf(2114));
        map.put("sdk_version_name", "2.1.1.4");
        map.put("plugin_version_code", Long.valueOf(PluginInfoUtils.INSTANCE.getPluginVersionCode()));
        map.put("plugin_version_name", PluginInfoUtils.INSTANCE.getPluginVersionName());
        AppLog.setHeaderInfo((HashMap) ZeusTransformUtils.preCheckCast(map, HashMap.class, "com.byted.broadcast.lite"));
        ILogin iLogin = (ILogin) ZeusTransformUtils.preCheckCast(BDLiveSdk.getImp(ILogin.class), ILogin.class, "com.byted.broadcast.lite");
        if (iLogin != null) {
            String uid = iLogin.getUid();
            if (((CharSequence) ZeusTransformUtils.preCheckCast(uid, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                attachUid(uid);
                return;
            }
            Disposable subscribe = iLogin.getUidObservable().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<String>() { // from class: com.bytedance.android.live.saas.middleware.applog.AppLogInitTask2B$initToBLogSDK$$inlined$apply$lambda$1
                public /* synthetic */ void accept(Object obj) {
                    accept((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
                }

                public final void accept(String str) {
                    l.b(str, "it");
                    if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                        AppLogInitTask2B.this.attachUid(str);
                    }
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
            if (subscribe != null) {
                this.compositeDisposable.add(subscribe);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attachUid(String uid) {
        AppLog.setHeaderInfo("openid", uid);
        AppLog.setUserUniqueID(uid);
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
        this.compositeDisposable.clear();
    }

    public final String getProp(String key) {
        l.d(key, "key");
        try {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", "com.byted.broadcast.lite");
            Object invoke = forName.getDeclaredMethod("get", String.class).invoke(forName, key);
            if (invoke != null) {
                return (String) ZeusTransformUtils.preCheckCast(invoke, String.class, "com.byted.broadcast.lite");
            }
            throw new u("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable unused) {
            return "";
        }
    }
}
