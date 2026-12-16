package com.bytedance.android.live.saas.middleware.network;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: NetworkProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/saas/middleware/network/NetworkProxy$create$2", "Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "", "Lcom/bytedance/android/live/saas/middleware/network/NetworkConfig;", "getTask", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NetworkProxy$create$2 extends BaseFunction<Object, NetworkConfig> {
    final /* synthetic */ NetworkConfig $conf;
    final /* synthetic */ NetworkInitTask $networkTask;
    final /* synthetic */ NetworkProxy this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NetworkProxy$create$2(NetworkProxy networkProxy, NetworkConfig networkConfig, NetworkInitTask networkInitTask) {
        this.this$0 = networkProxy;
        this.$conf = networkConfig;
        this.$networkTask = networkInitTask;
    }

    @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
    public ISdkInitTask<NetworkConfig> getTask() {
        if (this.$conf.getStandalone() && this.$conf.getCornet()) {
            return (ISdkInitTask) ZeusTransformUtils.preCheckCast(new NetworkProxy$create$2$getTask$1(this), ISdkInitTask.class, "com.byted.broadcast.lite");
        }
        return (ISdkInitTask) ZeusTransformUtils.preCheckCast(this.$conf.getStandalone() ? this.$networkTask : null, ISdkInitTask.class, "com.byted.broadcast.lite");
    }
}
