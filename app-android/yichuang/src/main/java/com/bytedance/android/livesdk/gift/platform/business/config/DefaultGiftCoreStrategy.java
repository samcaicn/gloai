package com.bytedance.android.livesdk.gift.platform.business.config;

import com.bytedance.android.live.base.model.user.m;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GiftStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/config/DefaultGiftCoreStrategy;", "Lcom/bytedance/android/livesdk/gift/platform/business/config/IGiftCoreStrategy;", "()V", "processHonorScore", "", "honor", "Lcom/bytedance/android/live/base/model/user/UserHonor;", "processPayGrade", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultGiftCoreStrategy implements IGiftCoreStrategy {
    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftCoreStrategy
    public boolean a(m mVar) {
        l.d(mVar, "honor");
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftCoreStrategy
    public long b(m mVar) {
        if (mVar != null) {
            return mVar.a();
        }
        return 0L;
    }
}
