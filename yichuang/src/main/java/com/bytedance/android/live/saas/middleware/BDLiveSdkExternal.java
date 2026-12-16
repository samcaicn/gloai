package com.bytedance.android.live.saas.middleware;

import android.content.Context;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BDLiveSdkExternal.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J3\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u0002H\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/BDLiveSdkExternal;", "Lcom/bytedance/android/live/saas/middleware/IBDLiveSdkInit;", "()V", "initialize", "", "T", "context", "sdkConfig", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;", "appInfo", "Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "async", "", "(Ljava/lang/Object;Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;Lcom/bytedance/android/live/saas/middleware/IAppInfo;Z)V", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BDLiveSdkExternal implements IBDLiveSdkInit {
    public static final BDLiveSdkExternal INSTANCE = new BDLiveSdkExternal();

    private BDLiveSdkExternal() {
    }

    @Override // com.bytedance.android.live.saas.middleware.IBDLiveSdkInit
    public <T> void initialize(T context, BDLiveSdkConfig sdkConfig, IAppInfo appInfo, boolean async) {
        IAppInfo iAppInfo = (IAppInfo) ZeusTransformUtils.wrapperContextForParams(appInfo, IAppInfo.class, "com.byted.broadcast.lite");
        l.d(sdkConfig, "sdkConfig");
        l.d(iAppInfo, "appInfo");
        if (ZeusTransformUtils.instanceOf(context, Context.class)) {
            BDLiveSdk.initialize((Context) ZeusTransformUtils.preCheckCast(context, Context.class, "com.byted.broadcast.lite"), sdkConfig, iAppInfo, async);
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("context is not Context"), Throwable.class, "com.byted.broadcast.lite"));
    }
}
