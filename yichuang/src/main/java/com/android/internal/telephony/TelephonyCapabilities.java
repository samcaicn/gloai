package com.android.internal.telephony;

import android.R;
import androidx.annotation.NonNull;
import android.compat.annotation.UnsupportedAppUsage;
import android.os.Build;
import android.os.SystemProperties;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.telephony.Rlog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class TelephonyCapabilities {
    public static boolean canDistinguishDialingAndConnected(int i) {
        return i == 1;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public static boolean supportsAdn(int i) {
        return i == 1;
    }

    private TelephonyCapabilities() {
    }

    public static boolean supportsEcm(Phone phone) {
        Rlog.d("TelephonyCapabilities", "supportsEcm: Phone type = " + phone.getPhoneType() + " Ims Phone = " + phone.getImsPhone());
        if (phone.getPhoneType() != 2) {
            return (Build.isMtkPlatform() && phone.getPhoneType() == 1) || phone.getImsPhone() != null;
        }
        return true;
    }

    public static boolean supportsOtasp(Phone phone) {
        return phone.getPhoneType() == 2;
    }

    public static boolean supportsVoiceMessageCount(Phone phone) {
        return phone.getVoiceMessageCount() != -1;
    }

    public static boolean supportsNetworkSelection(Phone phone) {
        return phone.getPhoneType() == 1;
    }

    public static int getDeviceIdLabel(Phone phone) {
        if (phone.getPhoneType() == 1) {
            return R.string.mediasize_na_gvrnmt_letter;
        }
        if (phone.getPhoneType() == 2) {
            return R.string.permlab_killBackgroundProcesses;
        }
        Rlog.w("TelephonyCapabilities", "getDeviceIdLabel: no known label for phone " + phone.getPhoneName());
        return 0;
    }

    public static boolean supportsConferenceCallManagement(Phone phone) {
        return phone.getPhoneType() == 1 || phone.getPhoneType() == 3;
    }

    public static boolean supportsHoldAndUnhold(Phone phone) {
        return phone.getPhoneType() == 1 || phone.getPhoneType() == 3 || phone.getPhoneType() == 5;
    }

    public static boolean supportsAnswerAndHold(Phone phone) {
        return phone.getPhoneType() == 1 || phone.getPhoneType() == 3;
    }

    public static boolean minimalTelephonyCdmCheck(@NonNull FeatureFlags featureFlags) {
        if (SystemProperties.getInt("ro.vendor.api_level", Build.VERSION.DEVICE_INITIAL_SDK_INT) < 35) {
            return false;
        }
        return featureFlags.minimalTelephonyCdmCheck();
    }
}
