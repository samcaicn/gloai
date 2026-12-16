package com.android.internal.telephony.metrics;

import android.telephony.CellularIdentifierDisclosure;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.TelephonyStatsLog;
import com.android.telephony.Rlog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class CellularSecurityTransparencyStats {
    public void logIdentifierDisclosure(CellularIdentifierDisclosure cellularIdentifierDisclosure, String str, String str2, boolean z) {
        int i;
        int i2;
        int parsePlmnPartOrDefault = parsePlmnPartOrDefault(str, "SIM MCC");
        int parsePlmnPartOrDefault2 = parsePlmnPartOrDefault(str2, "SIM MNC");
        String plmn = cellularIdentifierDisclosure.getPlmn();
        if (plmn != null) {
            String[] split = plmn.split("-");
            if (split.length == 2) {
                int parsePlmnPartOrDefault3 = parsePlmnPartOrDefault(split[0], "disclosure MCC");
                i2 = parsePlmnPartOrDefault(split[1], "disclosure MNC");
                i = parsePlmnPartOrDefault3;
                writeIdentifierDisclosure(parsePlmnPartOrDefault, parsePlmnPartOrDefault2, i, i2, cellularIdentifierDisclosure.getCellularIdentifier(), cellularIdentifierDisclosure.getNasProtocolMessage(), cellularIdentifierDisclosure.isEmergency(), z);
            }
        }
        i = -1;
        i2 = -1;
        writeIdentifierDisclosure(parsePlmnPartOrDefault, parsePlmnPartOrDefault2, i, i2, cellularIdentifierDisclosure.getCellularIdentifier(), cellularIdentifierDisclosure.getNasProtocolMessage(), cellularIdentifierDisclosure.isEmergency(), z);
    }

    private int parsePlmnPartOrDefault(String str, String str2) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            Rlog.d("CellularSecurityTransparencyStats", "Failed to parse " + str2 + ": " + str);
            return -1;
        }
    }

    @VisibleForTesting
    public void writeIdentifierDisclosure(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        TelephonyStatsLog.write(800, i, i2, i3, i4, i5, i6, z, z2);
    }
}
