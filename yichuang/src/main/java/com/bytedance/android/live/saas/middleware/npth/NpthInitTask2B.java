package com.bytedance.android.live.saas.middleware.npth;

import android.app.Application;
import android.content.Context;
import com.apm.insight.AttachUserData;
import com.apm.insight.MonitorCrash;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.BDLiveSdkSubject;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.monitor.MonitorContext2B;
import com.bytedance.android.live.saas.middleware.utils.PluginInfoUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: NpthInitTask2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J \u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0006H\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/npth/NpthInitTask2B;", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/live/saas/middleware/npth/NpthConfig;", "()V", "PACKAGE_NAMES", "", "", "[Ljava/lang/String;", "SO_LIST", "channel", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "customDataCallback", "Lcom/bytedance/android/live/saas/middleware/npth/NpthAttachUserData;", "initialized", "", "init", "", "app", "Landroid/app/Application;", "p", "initNpth", "did", "unInit", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NpthInitTask2B implements ISdkInitTask<NpthConfig> {
    private NpthAttachUserData customDataCallback;
    private boolean initialized;
    private final String[] PACKAGE_NAMES = {"com.ss", "com.ttnet", "com.bytedance", "openlive"};
    private final String[] SO_LIST = {"libttffmpeg.so", "libsscronet.so", "libttmplayer.so", "libttopenssl.so", "libavmdl.so", "libttcrypto.so", "libmetasec_ml.so", "libttlicense.so", "libttboringssl.so", "libkeva.so", "libcjtfcc.so", "libyuv.so", "libalog.so", "libgeckox_bspatch.so", "libvideodec.so", "libbuffer.so", "libttEncrypt.so"};
    private CompositeDisposable compositeDisposable = new CompositeDisposable();
    private String channel = "";

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public /* synthetic */ void init(Application application, NpthConfig npthConfig) {
        init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (NpthConfig) ZeusTransformUtils.preCheckCast(npthConfig, NpthConfig.class, "com.byted.broadcast.lite"));
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        l.d(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application app, final NpthConfig p) {
        final Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        l.d(application, "app");
        l.d(p, "p");
        if (p.getInitEnable()) {
            this.channel = BDLiveSdk.getAppInfo().channel();
            this.customDataCallback = new NpthAttachUserData(p);
            IAppLog appLog = BDLiveSdk.appLog();
            String did = appLog != null ? appLog.getDid() : null;
            if (did != null) {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(did, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    initNpth(application, p, did);
                    return;
                }
            }
            this.compositeDisposable.add(BDLiveSdkSubject.INSTANCE.getIdSubject().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<n<? extends String, ? extends String>>(this, application, p) { // from class: com.bytedance.android.live.saas.middleware.npth.NpthInitTask2B$init$disposable$1
                final /* synthetic */ Application $app;
                final /* synthetic */ NpthConfig $p;
                final /* synthetic */ NpthInitTask2B this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.$app = application2;
                    this.$p = p;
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
                        this.this$0.initNpth((Application) ZeusTransformUtils.wrapperContextForParams(this.$app, Application.class, "com.byted.broadcast.lite"), this.$p, str);
                    }
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initNpth(Application app, NpthConfig p, String did) {
        Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        String[] strArr = (String[]) p.getParams().get("PACKAGE_NAMES");
        if (strArr == null) {
            strArr = new String[0];
        }
        String[] strArr2 = (String[]) p.getParams().get("SO_LIST");
        if (strArr2 == null) {
            strArr2 = new String[0];
        }
        MonitorCrash.Config build = MonitorCrash.Config.sdk(MonitorContext2B.sdkAppId).versionCode(PluginInfoUtils.INSTANCE.getPluginVersionCode()).versionName(PluginInfoUtils.INSTANCE.getPluginVersionName()).enableAnrMonitor(false).enableNativeCrash(false).build();
        build.setDeviceId(did);
        build.setChannel(this.channel);
        String[] strArr3 = (String[]) j.a(this.PACKAGE_NAMES, strArr);
        build.setPackageName((String[]) Arrays.copyOf(strArr3, strArr3.length));
        build.setSoList((String[]) j.a(this.SO_LIST, strArr2));
        MonitorCrash addTags = MonitorCrash.initSDK((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(application.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), build).setCustomDataCallback((AttachUserData) ZeusTransformUtils.preCheckCast(this.customDataCallback, AttachUserData.class, "com.byted.broadcast.lite")).addTags("host_app_id", p.getAppId()).addTags("plugin_version_code", String.valueOf(PluginInfoUtils.INSTANCE.getPluginVersionCode())).addTags("run_in_live_process", BDLiveSdk.getAppInfo().runInLiveProcess() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Iterator<Map.Entry<String, Object>> it = p.getParams().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            addTags.addTags((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), String.valueOf(entry.getValue()));
        }
        this.initialized = true;
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
        this.compositeDisposable.dispose();
    }
}
