package com.bytedance.android.live.saas.middleware.utuid;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.dy.saas.utuid.network.IUtUidNetwork;
import com.bytedance.android.dy.saas.utuid.UtUidConfig;
import com.bytedance.android.dy.saas.utuid.UtUidStoreImpl;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.BDLiveSdkSubject;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.monitor.IMonitorReport;
import com.bytedance.android.live.saas.middleware.utuid.network.NetworkUtUidImpl;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: UtUidInitTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J@\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u001c\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000f0\u000eH\u0002J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u001c\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0007H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/utuid/UtUidInitTask;", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/dy/saas/utuid/UtUidConfig;", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "fetchFromNet", "", "app", "Landroid/app/Application;", "params", "did", "", "idSubject", "Lio/reactivex/subjects/PublishSubject;", "Lkotlin/Pair;", "init", "loadFromCache", "reportUtUidResult", "success", "", "thr", "", "unInit", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class UtUidInitTask implements ISdkInitTask<e> {
    private Disposable disposable;

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public /* synthetic */ void init(Application application, e eVar) {
        init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (e) ZeusTransformUtils.preCheckCast(eVar, e.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application application, e eVar) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        l.d(application2, "app");
        l.d(eVar, "params");
        if (n.a((CharSequence) ZeusTransformUtils.preCheckCast(eVar.d(), CharSequence.class, "com.byted.broadcast.lite"))) {
            eVar.a("pangle_235429");
        }
        if (n.a((CharSequence) ZeusTransformUtils.preCheckCast(eVar.e(), CharSequence.class, "com.byted.broadcast.lite"))) {
            eVar.b("2c8a3fd7a52b1d5d15597b1908169ccd");
        }
        glide.a_.a((a) ZeusTransformUtils.preCheckCast(new NetworkUtUidImpl(), a.class, "com.byted.broadcast.lite"));
        IAppLog appLog = BDLiveSdk.appLog();
        fetchFromNet(application2, eVar, appLog != null ? appLog.getDid() : null, BDLiveSdkSubject.INSTANCE.getIdSubject());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.live.saas.middleware.utuid.UtUidInitTask$fetchFromNet$callback$1, java.lang.Object] */
    private final void fetchFromNet(Application application, final e eVar, String str, PublishSubject<kotlin.n<String, String>> publishSubject) {
        final Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        final var r0 = new com.bytedance.android.dy.saas.b.a<Boolean, Throwable>(this, application2, eVar) { // from class: com.bytedance.android.live.saas.middleware.utuid.UtUidInitTask$fetchFromNet$callback$1
            final /* synthetic */ Application $app;
            final /* synthetic */ e $params;
            final /* synthetic */ UtUidInitTask this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                Application application3 = (Application) ZeusTransformUtils.wrapperContextForParams(application2, Application.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.$app = application3;
                this.$params = eVar;
            }

            public /* synthetic */ void onError(Object obj) {
                onError((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public /* synthetic */ void onSuccess(Object obj) {
                onSuccess(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            }

            public void onSuccess(boolean success) {
                if (!success) {
                    this.this$0.loadFromCache((Application) ZeusTransformUtils.wrapperContextForParams(this.$app, Application.class, "com.byted.broadcast.lite"), this.$params);
                }
                UtUidInitTask.reportUtUidResult$default(this.this$0, success, null, 2, null);
                if (success) {
                    IAppLog appLog = BDLiveSdk.appLog();
                    if (appLog != null) {
                        appLog.addCustomHeader("c_ut", glide.a_.b());
                    }
                    IAppLog appLog2 = BDLiveSdk.appLog();
                    if (appLog2 != null) {
                        appLog2.addCustomHeader("c_uid", glide.a_.c());
                    }
                    IAppLog appLog3 = BDLiveSdk.appLog();
                    if (appLog3 != null) {
                        appLog3.addCustomHeader("nature_open_id", glide.a_.g());
                    }
                }
            }

            public void onError(Throwable t) {
                l.d(t, "t");
                this.this$0.loadFromCache((Application) ZeusTransformUtils.wrapperContextForParams(this.$app, Application.class, "com.byted.broadcast.lite"), this.$params);
                this.this$0.reportUtUidResult(false, t);
            }
        };
        if (str != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                glide.a_.a(application2, eVar, str, (com.bytedance.android.dy.saas.b.a) ZeusTransformUtils.preCheckCast((Object) r0, com.bytedance.android.dy.saas.b.a.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        this.disposable = publishSubject.filter((Predicate) ZeusTransformUtils.preCheckCast(new Predicate<kotlin.n<? extends String, ? extends String>>() { // from class: com.bytedance.android.live.saas.middleware.utuid.UtUidInitTask$fetchFromNet$1
            public /* synthetic */ boolean test(Object obj) {
                return test((kotlin.n<String, String>) ZeusTransformUtils.preCheckCast(obj, kotlin.n.class, "com.byted.broadcast.lite"));
            }

            public final boolean test(kotlin.n<String, String> nVar) {
                l.d(nVar, "it");
                String str2 = (String) ZeusTransformUtils.preCheckCast(nVar.a(), String.class, "com.byted.broadcast.lite");
                if (str2 != null) {
                    return ((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0;
                }
                return false;
            }
        }, Predicate.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<kotlin.n<? extends String, ? extends String>>(application2, eVar, r0) { // from class: com.bytedance.android.live.saas.middleware.utuid.UtUidInitTask$fetchFromNet$2
            final /* synthetic */ Application $app;
            final /* synthetic */ UtUidInitTask$fetchFromNet$callback$1 $callback;
            final /* synthetic */ e $params;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$app = (Application) ZeusTransformUtils.wrapperContextForParams(application2, Application.class, "com.byted.broadcast.lite");
                this.$params = eVar;
                this.$callback = r0;
            }

            public /* synthetic */ void accept(Object obj) {
                accept((kotlin.n<String, String>) ZeusTransformUtils.preCheckCast(obj, kotlin.n.class, "com.byted.broadcast.lite"));
            }

            public final void accept(kotlin.n<String, String> nVar) {
                f fVar = glide.a_;
                Application application3 = this.$app;
                e eVar2 = this.$params;
                Object a = nVar.a();
                if (a == null) {
                    l.a();
                }
                fVar.a(application3, eVar2, (String) ZeusTransformUtils.preCheckCast(a, String.class, "com.byted.broadcast.lite"), (com.bytedance.android.dy.saas.b.a) ZeusTransformUtils.preCheckCast(this.$callback, com.bytedance.android.dy.saas.b.a.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadFromCache(Application application, e eVar) {
        glide.a_.a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), eVar, (com.bytedance.android.dy.saas.b.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.dy.saas.b.a<Boolean, Throwable>() { // from class: com.bytedance.android.live.saas.middleware.utuid.UtUidInitTask$loadFromCache$1
            public /* synthetic */ void onError(Object obj) {
                onError((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public /* synthetic */ void onSuccess(Object obj) {
                onSuccess(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            }

            public void onSuccess(boolean loaded) {
                UtUidInitTask.reportUtUidResult$default(UtUidInitTask.this, loaded, null, 2, null);
                if (loaded) {
                    IAppLog appLog = BDLiveSdk.appLog();
                    if (appLog != null) {
                        appLog.addCustomHeader("c_ut", glide.a_.b());
                    }
                    IAppLog appLog2 = BDLiveSdk.appLog();
                    if (appLog2 != null) {
                        appLog2.addCustomHeader("c_uid", glide.a_.c());
                    }
                    IAppLog appLog3 = BDLiveSdk.appLog();
                    if (appLog3 != null) {
                        appLog3.addCustomHeader("nature_open_id", glide.a_.g());
                    }
                }
            }

            public void onError(Throwable t) {
                l.d(t, "t");
                UtUidInitTask.this.reportUtUidResult(false, t);
            }
        }, com.bytedance.android.dy.saas.b.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void reportUtUidResult$default(UtUidInitTask utUidInitTask, boolean z, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
        }
        utUidInitTask.reportUtUidResult(z, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportUtUidResult(boolean success, Throwable thr) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", success ? 1 : 0);
        if (thr != null) {
            jSONObject.put("msg", thr.getMessage());
            StackTraceElement[] stackTrace = thr.getStackTrace();
            l.b(stackTrace, "thr.stackTrace");
            jSONObject.put("stacktrace", j.a(stackTrace, (CharSequence) ZeusTransformUtils.preCheckCast("\n", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) ZeusTransformUtils.preCheckCast(UtUidInitTask$reportUtUidResult$1.INSTANCE, Function1.class, "com.byted.broadcast.lite"), 30, (Object) null));
        }
        IMonitorReport monitor = BDLiveSdk.getMonitor();
        if (monitor != null) {
            monitor.monitorCommonLog("livesdk_utuid_status", jSONObject);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
