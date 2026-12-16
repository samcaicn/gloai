package com.bytedance.android.livesdk.account.impl;

import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;

/* compiled from: DouyinOpenSDKBrickModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/account/impl/DouyinOpenSDKBrickModule;", "", "()V", "provideDouyinOpenSDKService", "Lcom/bytedance/android/livesdk/account/api/IAuthAbility;", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* renamed from: com.bytedance.android.livesdk.account.impl.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinOpenSDKBrickModule {
    @Provides
    @Singleton
    public final IAuthAbility a() {
        return (IAuthAbility) ZeusTransformUtils.preCheckCast(new DouyinOpenSDKAbility(), IAuthAbility.class, "com.byted.broadcast.lite");
    }
}
