package com.android.ims.rcs.uce.eab;

import android.database.Cursor;
import java.util.function.Predicate;

/* compiled from: D8$$SyntheticClass */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public final /* synthetic */ class EabControllerImpl$$ExternalSyntheticLambda1 implements Predicate {
    public final /* synthetic */ EabControllerImpl f$0;

    public /* synthetic */ EabControllerImpl$$ExternalSyntheticLambda1(EabControllerImpl eabControllerImpl) {
        this.f$0 = eabControllerImpl;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean isAvailabilityExpired;
        isAvailabilityExpired = this.f$0.isAvailabilityExpired((Cursor) obj);
        return isAvailabilityExpired;
    }
}
