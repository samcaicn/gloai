package com.bytedance.android.live.saas.middleware.monitor;

import android.app.Application;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.BDLiveSdkSubject;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: MonitorProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"com/bytedance/android/live/saas/middleware/monitor/MonitorProxy$getMonitorInitTask$1", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/live/saas/middleware/monitor/MonitorConfig;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "initialized", "", "getInitialized", "()Z", "setInitialized", "(Z)V", "init", "", "app", "Landroid/app/Application;", "params", "unInit", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MonitorProxy$getMonitorInitTask$1 implements ISdkInitTask<MonitorConfig> {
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

    public final boolean getInitialized() {
        return this.initialized;
    }

    public final void setInitialized(boolean z) {
        this.initialized = z;
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application app, final MonitorConfig params) {
        final Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        l.d(application, "app");
        l.d(params, "params");
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog == null) {
            l.a();
        }
        String did = appLog.getDid();
        if (did != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(did, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                IMonitorReport monitorReport = params.getMonitorReport();
                if (monitorReport != null) {
                    monitorReport.init(application);
                }
                this.initialized = true;
                return;
            }
        }
        this.compositeDisposable.add(BDLiveSdkSubject.INSTANCE.getIdSubject().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<n<? extends String, ? extends String>>(this, params, application) { // from class: com.bytedance.android.live.saas.middleware.monitor.MonitorProxy$getMonitorInitTask$1$init$disposable$1
            final /* synthetic */ Application $app;
            final /* synthetic */ MonitorConfig $params;
            final /* synthetic */ MonitorProxy$getMonitorInitTask$1 this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.$app = application2;
            }

            public /* synthetic */ void accept(Object obj) {
                accept((n<String, String>) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
            }

            public final void accept(n<String, String> nVar) {
                l.d(nVar, "it");
                if (((String) ZeusTransformUtils.preCheckCast(nVar.a(), String.class, "com.byted.broadcast.lite")) == null || this.this$0.getInitialized()) {
                    return;
                }
                IMonitorReport monitorReport2 = this.$params.getMonitorReport();
                if (monitorReport2 != null) {
                    monitorReport2.init(this.$app);
                }
                this.this$0.setInitialized(true);
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
        this.compositeDisposable.dispose();
    }
}
