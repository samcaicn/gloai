package com.bytedance.android.live.saas.middleware.base;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FunctionFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JC\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0006*\u00020\u00012\u0006\u0010\u0007\u001a\u0002H\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/base/FunctionFactory;", "", "()V", "provide", "Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "T", "C", "configParams", "configuration", "Lcom/bytedance/android/live/saas/middleware/base/IConfiguration;", "(Ljava/lang/Object;Lcom/bytedance/android/live/saas/middleware/base/IConfiguration;)Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FunctionFactory {
    public static final FunctionFactory INSTANCE = new FunctionFactory();

    private FunctionFactory() {
    }

    public final <T, C> BaseFunction<T, C> provide(C configParams, IConfiguration<T, C> configuration) {
        IConfiguration iConfiguration = (IConfiguration) ZeusTransformUtils.wrapperContextForParams(configuration, IConfiguration.class, "com.byted.broadcast.lite");
        l.d(configParams, "configParams");
        l.d(iConfiguration, "configuration");
        BaseFunction<T, C> create = iConfiguration.create(configParams);
        create.setMParams(configParams);
        return create;
    }
}
