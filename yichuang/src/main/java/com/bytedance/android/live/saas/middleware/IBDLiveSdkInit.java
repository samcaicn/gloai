package com.bytedance.android.live.saas.middleware;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IBDLiveSdkInit.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J5\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u0002H\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/IBDLiveSdkInit;", "", "initialize", "", "T", "context", "sdkConfig", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;", "appInfo", "Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "async", "", "(Ljava/lang/Object;Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;Lcom/bytedance/android/live/saas/middleware/IAppInfo;Z)V", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IBDLiveSdkInit {
    <T> void initialize(T context, BDLiveSdkConfig sdkConfig, IAppInfo appInfo, boolean async);

    /* compiled from: IBDLiveSdkInit.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void initialize$default(IBDLiveSdkInit iBDLiveSdkInit, Object obj, BDLiveSdkConfig bDLiveSdkConfig, IAppInfo iAppInfo, boolean z, int i, Object obj2) {
            IBDLiveSdkInit iBDLiveSdkInit2 = (IBDLiveSdkInit) ZeusTransformUtils.wrapperContextForParams(iBDLiveSdkInit, IBDLiveSdkInit.class, "com.byted.broadcast.lite");
            IAppInfo iAppInfo2 = (IAppInfo) ZeusTransformUtils.wrapperContextForParams(iAppInfo, IAppInfo.class, "com.byted.broadcast.lite");
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initialize");
            }
            if ((i & 8) != 0) {
                z = false;
            }
            iBDLiveSdkInit2.initialize(obj, bDLiveSdkConfig, iAppInfo2, z);
        }
    }
}
