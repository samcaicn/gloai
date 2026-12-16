package com.bytedance.android.livesdk.gift.middleware.di;

import com.bytedance.android.livesdk.gift.middleware.config.DouyinChangeTabAndVerticalConfigFactory;
import com.bytedance.android.livesdk.gift.middleware.config.DouyinConfigFactory;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftConfigFactory;
import com.bytedance.android.livesdk.gift.platform.core.utils.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;

/* compiled from: DouyinConfigModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/middleware/di/DouyinConfigModule;", "", "()V", "provideConfigStore", "Lcom/bytedance/android/livesdk/gift/platform/business/config/IGiftConfigFactory;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* renamed from: com.bytedance.android.livesdk.gift.middleware.di.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinConfigModule {
    @Provides
    @Singleton
    public final IGiftConfigFactory a() {
        if (e.b()) {
            return (IGiftConfigFactory) ZeusTransformUtils.preCheckCast(new DouyinChangeTabAndVerticalConfigFactory(), IGiftConfigFactory.class, "com.byted.broadcast.lite");
        }
        return (IGiftConfigFactory) ZeusTransformUtils.preCheckCast(new DouyinConfigFactory(), IGiftConfigFactory.class, "com.byted.broadcast.lite");
    }
}
