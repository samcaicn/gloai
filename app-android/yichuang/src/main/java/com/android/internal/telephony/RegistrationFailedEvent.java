package com.android.internal.telephony;

import androidx.annotation.NonNull;
import android.telephony.CellIdentity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class RegistrationFailedEvent {
    public final int additionalCauseCode;
    public final int causeCode;
    public final CellIdentity cellIdentity;
    public final String chosenPlmn;
    public final int domain;

    public RegistrationFailedEvent(@NonNull CellIdentity cellIdentity, @NonNull String str, int i, int i2, int i3) {
        this.cellIdentity = cellIdentity;
        this.chosenPlmn = str;
        this.domain = i;
        this.causeCode = i2;
        this.additionalCauseCode = i3;
    }

    public String toString() {
        return "{CellIdentity=" + this.cellIdentity + ", chosenPlmn=" + this.chosenPlmn + ", domain=" + this.domain + ", causeCode=" + this.causeCode + ", additionalCauseCode=" + this.additionalCauseCode;
    }
}
