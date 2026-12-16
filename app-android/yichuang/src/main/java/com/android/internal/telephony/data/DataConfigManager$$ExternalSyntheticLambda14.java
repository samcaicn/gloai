package com.android.internal.telephony.data;

import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public final /* synthetic */ class DataConfigManager$$ExternalSyntheticLambda14 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Integer.valueOf(DataUtils.apnTypeToNetworkCapability(((Integer) obj).intValue()));
    }
}
