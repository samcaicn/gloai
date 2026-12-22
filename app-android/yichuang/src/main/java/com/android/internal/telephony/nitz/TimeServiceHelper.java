package com.android.internal.telephony.nitz;

import androidx.annotation.NonNull;
import android.app.timedetector.TelephonyTimeSuggestion;
import android.app.timezonedetector.TelephonyTimeZoneSuggestion;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.IndentingPrintWriter;
import java.io.PrintWriter;

@VisibleForTesting
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface TimeServiceHelper {
    void dumpLogs(IndentingPrintWriter indentingPrintWriter);

    void dumpState(PrintWriter printWriter);

    void maybeSuggestDeviceTimeZone(@NonNull TelephonyTimeZoneSuggestion telephonyTimeZoneSuggestion);

    void suggestDeviceTime(@NonNull TelephonyTimeSuggestion telephonyTimeSuggestion);
}
