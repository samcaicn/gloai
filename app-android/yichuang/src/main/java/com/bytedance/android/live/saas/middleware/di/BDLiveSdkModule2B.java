package com.bytedance.android.live.saas.middleware.di;

import com.bytedance.android.live.saas.middleware.BDLiveSdkExternal;
import com.bytedance.android.live.saas.middleware.IBDLiveSdkInit;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;

/* compiled from: BDLiveSdkModule2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/di/BDLiveSdkModule2B;", "", "()V", "provideFunction", "Lcom/bytedance/android/live/saas/middleware/IBDLiveSdkInit;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BDLiveSdkModule2B {
    @Provides
    @IntoSet
    public final IBDLiveSdkInit provideFunction() {
        return (IBDLiveSdkInit) ZeusTransformUtils.preCheckCast(BDLiveSdkExternal.INSTANCE, IBDLiveSdkInit.class, "com.byted.broadcast.lite");
    }
}
