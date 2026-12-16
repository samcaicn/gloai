package com.bytedance.android.live.saas.middleware.network;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.bytedance.android.live.saas.middleware.utils.CornetPlugin;
import com.bytedance.android.live.saas.middleware.utils.SoDirInstaller;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: NetworkProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\tH\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"com/bytedance/android/live/saas/middleware/network/NetworkProxy$create$2$getTask$1", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/live/saas/middleware/network/NetworkConfig;", "cornetTask", "getCornetTask", "()Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "setCornetTask", "(Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;)V", "init", "", "app", "Landroid/app/Application;", "params", "unInit", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NetworkProxy$create$2$getTask$1 implements ISdkInitTask<NetworkConfig> {
    private ISdkInitTask<NetworkConfig> cornetTask;
    final /* synthetic */ NetworkProxy$create$2 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NetworkProxy$create$2$getTask$1(NetworkProxy$create$2 networkProxy$create$2) {
        ISdkInitTask<NetworkConfig> task;
        this.this$0 = networkProxy$create$2;
        if (networkProxy$create$2.$conf.isCornet2B()) {
            BaseFunction<Object, NetworkConfig> baseFunction = networkProxy$create$2.this$0.getCornetFunction().get(FuncType.TYPE_TOB);
            if (baseFunction == null) {
                l.a();
            }
            task = ((BaseFunction) ZeusTransformUtils.preCheckCast(baseFunction, BaseFunction.class, "com.byted.broadcast.lite")).getTask();
        } else {
            BaseFunction<Object, NetworkConfig> baseFunction2 = networkProxy$create$2.this$0.getCornetFunction().get(FuncType.TYPE_INHOUSE);
            if (baseFunction2 == null) {
                l.a();
            }
            task = ((BaseFunction) ZeusTransformUtils.preCheckCast(baseFunction2, BaseFunction.class, "com.byted.broadcast.lite")).getTask();
        }
        this.cornetTask = task;
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public /* synthetic */ void init(Application application, NetworkConfig networkConfig) {
        init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (NetworkConfig) ZeusTransformUtils.preCheckCast(networkConfig, NetworkConfig.class, "com.byted.broadcast.lite"));
    }

    public final ISdkInitTask<NetworkConfig> getCornetTask() {
        return this.cornetTask;
    }

    public final void setCornetTask(ISdkInitTask<NetworkConfig> iSdkInitTask) {
        this.cornetTask = (ISdkInitTask) ZeusTransformUtils.wrapperContextForParams(iSdkInitTask, ISdkInitTask.class, "com.byted.broadcast.lite");
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application app, final NetworkConfig params) {
        final Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        l.d(application, "app");
        l.d(params, "params");
        this.this$0.$networkTask.init2(application, params);
        if (!CornetPlugin.INSTANCE.isCornetSoInstalled((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"))) {
            CornetPlugin.INSTANCE.downloadCornetSo((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"), (ISoDownload) ZeusTransformUtils.preCheckCast(new ISoDownload(this, application, params) { // from class: com.bytedance.android.live.saas.middleware.network.NetworkProxy$create$2$getTask$1$init$1
                final /* synthetic */ Application $app;
                final /* synthetic */ NetworkConfig $params;
                final /* synthetic */ NetworkProxy$create$2$getTask$1 this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.$app = application2;
                    this.$params = params;
                }

                @Override // com.bytedance.android.live.saas.middleware.network.ISoDownload
                public void onCornetSoDownloadSuccess() {
                    SoDirInstaller.installNativeLibraryPath(CornetPlugin.INSTANCE.getClass().getClassLoader(), new File(CornetPlugin.INSTANCE.getCornetSoPath((Context) ZeusTransformUtils.preCheckCast(this.$app, Context.class, "com.byted.broadcast.lite"))));
                    ISdkInitTask<NetworkConfig> cornetTask = this.this$0.getCornetTask();
                    if (cornetTask != null) {
                        cornetTask.init(this.$app, this.$params);
                    }
                }
            }, ISoDownload.class, "com.byted.broadcast.lite"));
            return;
        }
        ISdkInitTask<NetworkConfig> iSdkInitTask = this.cornetTask;
        if (iSdkInitTask != null) {
            iSdkInitTask.init(application, params);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
        this.this$0.$networkTask.unInit();
        ISdkInitTask<NetworkConfig> iSdkInitTask = this.cornetTask;
        if (iSdkInitTask != null) {
            iSdkInitTask.unInit();
        }
    }
}
