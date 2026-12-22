package com.android.internal.telephony;

import com.android.internal.telephony.uicc.UiccCardApplication;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IPhoneWrapper {
    default RegistrantList getMmiRegistrants() {
        return null;
    }

    default AtomicReference<UiccCardApplication> getUiccApplication() {
        return null;
    }

    default boolean hasHoRegistrants() {
        return false;
    }

    default void migrateFrom(Phone phone) {
    }
}
