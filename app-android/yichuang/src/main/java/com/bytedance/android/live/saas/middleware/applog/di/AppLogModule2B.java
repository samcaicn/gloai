package com.bytedance.android.live.saas.middleware.applog.di;

import com.bytedance.android.live.saas.middleware.applog.AppLogConfig;
import com.bytedance.android.live.saas.middleware.applog.AppLogImp2B;
import com.bytedance.android.live.saas.middleware.applog.AppLogInitTask2B;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.di.FuncEnumKey;
import com.bytedance.android.live.saas.middleware.di.FuncType;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import javax.inject.Named;
import kotlin.Metadata;

/* compiled from: AppLogModule2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/applog/di/AppLogModule2B;", "", "()V", "provideFunction", "Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "Lcom/bytedance/android/live/saas/middleware/applog/IAppLog;", "Lcom/bytedance/android/live/saas/middleware/applog/AppLogConfig;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AppLogModule2B {
    @Provides
    @Named(AppLogImp2B.TAG)
    @FuncEnumKey(FuncType.TYPE_TOB)
    @IntoMap
    public final BaseFunction<IAppLog, AppLogConfig> provideFunction() {
        return (BaseFunction) ZeusTransformUtils.preCheckCast(new BaseFunction<IAppLog, AppLogConfig>() { // from class: com.bytedance.android.live.saas.middleware.applog.di.AppLogModule2B$provideFunction$1
            @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
            public IAppLog getImpl() {
                return (IAppLog) ZeusTransformUtils.preCheckCast(new AppLogImp2B(), IAppLog.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
            public ISdkInitTask<AppLogConfig> getTask() {
                return (ISdkInitTask) ZeusTransformUtils.preCheckCast(new AppLogInitTask2B(), ISdkInitTask.class, "com.byted.broadcast.lite");
            }
        }, BaseFunction.class, "com.byted.broadcast.lite");
    }
}
