package com.bytedance.android.live.saas.middleware.sec;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.BDLiveSdkSubject;
import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.monitor.MonitorContext2B;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.mobsec.metasec.ml.MSConfig;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.n;

/* compiled from: SecInitTask2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/sec/SecInitTask2B;", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/live/saas/middleware/sec/SecConfig;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "init", "", "app", "Landroid/app/Application;", "params", "unInit", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SecInitTask2B implements ISdkInitTask<SecConfig> {
    private static final String SEC_LICENSE = "AO6rh4+nJHqvn6ehuAqvGlWMAv0ZfM6wEcamJMuc4hya0xm2DGtKvzdHuVCuQP5CnTy+huhTS+uFqbLf9KI8N443KKYrkI+cSJ6pbuzZPclzXj1dJVaSWdn5rx/heJ5kZkyciqH1bBRz/D4P5B0MJCMbIjUqRhTvx/lpXV4WKgpgIDHYQjlA6+rsgxCAT7GA94GPdyewUKCJXi5/QjKP/tzZRK/ee5DfQDsNdrvzL50uIP1E";
    private CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public /* synthetic */ void init(Application application, SecConfig secConfig) {
        init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (SecConfig) ZeusTransformUtils.preCheckCast(secConfig, SecConfig.class, "com.byted.broadcast.lite"));
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        l.d(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application app, final SecConfig params) {
        Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        l.d(application, "app");
        l.d(params, "params");
        String id = params.getId();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(id, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            IAppInfo appInfo = BDLiveSdk.getAppInfo();
            id = String.valueOf((appInfo != null ? Integer.valueOf(appInfo.appId()) : null).intValue());
        }
        MSConfig.Builder builder = new MSConfig.Builder(MonitorContext2B.sdkAppId, id, SEC_LICENSE);
        IAppLog appLog = BDLiveSdk.appLog();
        String did = appLog != null ? appLog.getDid() : null;
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(did, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence2 == null || charSequence2.length() == 0)) {
            builder.setBDDeviceID(did);
        }
        IAppLog appLog2 = BDLiveSdk.appLog();
        CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.preCheckCast(appLog2 != null ? appLog2.getDid() : null, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence3 == null || charSequence3.length() == 0)) {
            builder.setInstallID(did);
        }
        builder.setClientType(1);
        boolean init = MSManagerUtils.init((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(application.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), builder.build());
        final w.b bVar = new w.b();
        bVar.a = -1;
        IHostPermissionWrapper hostPermission = params.getHostPermission();
        if (hostPermission != null) {
            if (!hostPermission.isCanUsePhoneState() || !hostPermission.isCanUseWifiState() || !hostPermission.isCanUseWriteExternal() || !hostPermission.isCanGetAndUseAndroidID()) {
                bVar.a = 5;
            } else if (!hostPermission.alist()) {
                bVar.a = -1;
            }
        }
        this.compositeDisposable.add(BDLiveSdkSubject.INSTANCE.getIdSubject().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<n<? extends String, ? extends String>>() { // from class: com.bytedance.android.live.saas.middleware.sec.SecInitTask2B$init$disposable$1
            public /* synthetic */ void accept(Object obj) {
                accept((n<String, String>) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
            }

            public final void accept(n<String, String> nVar) {
                l.d(nVar, "it");
                MSManager mSManager = MSManagerUtils.get(MonitorContext2B.sdkAppId);
                String str = (String) ZeusTransformUtils.preCheckCast(nVar.a(), String.class, "com.byted.broadcast.lite");
                if (str != null) {
                    mSManager.setBDDeviceID(str);
                }
                String str2 = (String) ZeusTransformUtils.preCheckCast(nVar.b(), String.class, "com.byted.broadcast.lite");
                if (str2 != null) {
                    mSManager.setInstallID(str2);
                }
                if (SecConfig.this.getHostPermission() != null) {
                    mSManager.setCollectMode(bVar.a);
                }
                mSManager.report("live sec init : did change");
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
        MSManager mSManager = MSManagerUtils.get(MonitorContext2B.sdkAppId);
        if (params.getHostPermission() != null) {
            mSManager.setCollectMode(bVar.a);
        }
        mSManager.report("live sec init : cold launch");
        Log.i("ISdkInitTask", "init: end " + init);
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
        this.compositeDisposable.dispose();
    }
}
