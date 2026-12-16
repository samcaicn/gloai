package com.android.internal.telephony.data;

import java.util.function.ToIntFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public final /* synthetic */ class DataNetwork$$ExternalSyntheticLambda1 implements ToIntFunction {
    public final /* synthetic */ DataConfigManager f$0;

    public /* synthetic */ DataNetwork$$ExternalSyntheticLambda1(DataConfigManager dataConfigManager) {
        this.f$0 = dataConfigManager;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return this.f$0.getNetworkCapabilityPriority(((Integer) obj).intValue());
    }
}
