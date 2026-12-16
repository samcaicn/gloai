package com.bytedance.android.live.saas.middleware.network;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.config.AppConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.chromium.CronetAppProviderManager;
import org.chromium.CronetDependManager;

/* compiled from: CornetInitTask2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/network/CornetInitTask2B;", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/live/saas/middleware/network/NetworkConfig;", "()V", "init", "", "app", "Landroid/app/Application;", "params", "unInit", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CornetInitTask2B implements ISdkInitTask<NetworkConfig> {
    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public /* synthetic */ void init(Application application, NetworkConfig networkConfig) {
        init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (NetworkConfig) ZeusTransformUtils.preCheckCast(networkConfig, NetworkConfig.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application app, NetworkConfig params) {
        Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        l.d(application, "app");
        l.d(params, "params");
        AppConfig.getInstance((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite")).setForceUseCronet(true);
        CronetDependManager.inst().setAdapter((ICronetDepend) ZeusTransformUtils.preCheckCast(CronetDependAdapter2B.INSTANCE, ICronetDepend.class, "com.byted.broadcast.lite"));
        CronetAppProviderManager.inst().setAdapter(CronetDependAdapter2B.INSTANCE);
        try {
            TTNetInit.preInitCronetKernel();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
