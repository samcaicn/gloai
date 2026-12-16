package com.bytedance.android.live.saas.middleware.monitor;

import android.app.Application;
import android.content.Context;
import com.apmplus.sdk.event.SDKEventIDynamicParams;
import com.apmplus.sdk.event.SDKEventInitConfig;
import com.apmplus.sdk.event.SDKEventManager;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.BDLiveSdkSubject;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.framwork.core.apm.SDKMonitor;
import com.bytedance.framwork.core.apm.SDKMonitorUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Collections;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.n;
import org.json.JSONObject;

/* compiled from: MonitorInitTask2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u001e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J \u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/monitor/MonitorInitTask2B;", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/live/saas/middleware/monitor/MonitorConfig;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "initialized", "", "init", "", "app", "Landroid/app/Application;", "params", "initMonitorById", "context", "Landroid/content/Context;", "appId", "", "did", "initMonitorByIdV2", "unInit", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MonitorInitTask2B implements ISdkInitTask<MonitorConfig> {
    private CompositeDisposable compositeDisposable = new CompositeDisposable();
    private boolean initialized;

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public /* synthetic */ void init(Application application, MonitorConfig monitorConfig) {
        init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (MonitorConfig) ZeusTransformUtils.preCheckCast(monitorConfig, MonitorConfig.class, "com.byted.broadcast.lite"));
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        l.d(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application app, final MonitorConfig params) {
        final Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        l.d(application, "app");
        l.d(params, "params");
        if (params.getInitEnable()) {
            IAppLog appLog = BDLiveSdk.appLog();
            if (appLog == null) {
                l.a();
            }
            String did = appLog.getDid();
            if (did != null) {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(did, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(application.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context, "app.applicationContext");
                    String appId = params.getAppId();
                    if (appId == null) {
                        l.a();
                    }
                    initMonitorByIdV2(context, appId, did);
                    return;
                }
            }
            this.compositeDisposable.add(BDLiveSdkSubject.INSTANCE.getIdSubject().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<n<? extends String, ? extends String>>(this, application, params) { // from class: com.bytedance.android.live.saas.middleware.monitor.MonitorInitTask2B$init$disposable$1
                final /* synthetic */ Application $app;
                final /* synthetic */ MonitorConfig $params;
                final /* synthetic */ MonitorInitTask2B this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.$app = application2;
                    this.$params = params;
                }

                public /* synthetic */ void accept(Object obj) {
                    accept((n<String, String>) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
                }

                public final void accept(n<String, String> nVar) {
                    boolean z;
                    l.d(nVar, "it");
                    String str = (String) ZeusTransformUtils.preCheckCast(nVar.a(), String.class, "com.byted.broadcast.lite");
                    if (str != null) {
                        z = this.this$0.initialized;
                        if (z) {
                            return;
                        }
                        MonitorInitTask2B monitorInitTask2B = this.this$0;
                        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.$app.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                        l.b(context2, "app.applicationContext");
                        String appId2 = this.$params.getAppId();
                        if (appId2 == null) {
                            l.a();
                        }
                        monitorInitTask2B.initMonitorByIdV2((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite"), appId2, str);
                    }
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    public final void initMonitorById(Context context, String appId, String did) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(appId, "appId");
        l.d(did, "did");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aid", MonitorContext2B.sdkAppId);
            jSONObject.put("device_id", did);
            jSONObject.put("host_aid", appId);
            jSONObject.put("app_version", "2.1.1.4");
            jSONObject.put("channel", BDLiveSdk.getAppInfo().channel());
            jSONObject.put("update_version_code", 21140000);
            jSONObject.put("app_version_code", BDLiveSdk.getAppInfo().versionCode());
            jSONObject.put("app_version_name", BDLiveSdk.getAppInfo().versionName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SDKMonitorUtils.setConfigUrl(MonitorContext2B.sdkAppId, s.a("https://tbm.snssdk.com/settings/get"));
        SDKMonitorUtils.setDefaultReportUrl(MonitorContext2B.sdkAppId, Collections.singletonList("https://tbm.snssdk.com/monitor/collect/c/performance/"));
        SDKMonitorUtils.initMonitor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), MonitorContext2B.sdkAppId, jSONObject, BDLiveSdk.getAppInfo().isDebug(), (SDKMonitor.IGetExtendParams) ZeusTransformUtils.preCheckCast(new SDKMonitor.IGetExtendParams() { // from class: com.bytedance.android.live.saas.middleware.monitor.MonitorInitTask2B$initMonitorById$1
            public Map<String, String> getCommonParams() {
                return null;
            }

            public String getSessionId() {
                return null;
            }
        }, SDKMonitor.IGetExtendParams.class, "com.byted.broadcast.lite"));
        this.initialized = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initMonitorByIdV2(Context context, String appId, final String did) {
        SDKEventManager.init(SDKEventInitConfig.builder().aid(MonitorContext2B.sdkAppId).context((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).channel(BDLiveSdk.getAppInfo().channel()).appVersion("2.1.1.4").updateVersionCode("21140000").hostAid(appId).debugMode(BDLiveSdk.getAppInfo().isDebug()).setDynamicParams((SDKEventIDynamicParams) ZeusTransformUtils.preCheckCast(new SDKEventIDynamicParams() { // from class: com.bytedance.android.live.saas.middleware.monitor.MonitorInitTask2B$initMonitorByIdV2$builder$1
            public String getUserId() {
                return "";
            }

            /* renamed from: getDid, reason: from getter */
            public String get$did() {
                return did;
            }
        }, SDKEventIDynamicParams.class, "com.byted.broadcast.lite")).build());
        this.initialized = true;
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
        this.compositeDisposable.dispose();
    }
}
