package android.telephony;

import android.content.Context;
import android.content.Intent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IPhoneNumberUtilsExt {
    default String getNumberFromIntent(Intent intent, Context context, String number) {
        return number;
    }

    default String stripSeparators(String phoneNumber) {
        return phoneNumber;
    }
}
