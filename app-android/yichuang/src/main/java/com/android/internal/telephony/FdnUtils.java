package com.android.internal.telephony;

import com.android.internal.telephony.uicc.AdnRecord;
import com.android.internal.telephony.uicc.AdnRecordCache;
import com.android.internal.telephony.uicc.IccConstants;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.telephony.uicc.UiccCardApplication;
import com.android.internal.telephony.uicc.UiccController;
import com.android.internal.telephony.uicc.UiccProfile;
import com.android.telephony.Rlog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.PatternSyntaxException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class FdnUtils {
    private static final String LOG_TAG = "FdnUtils";

    public static boolean isNumberBlockedByFDN(int i, String str, String str2) {
        if (isFdnEnabled(i)) {
            return !isFDN(str, str2, getFdnList(i));
        }
        return false;
    }

    public static boolean isFdnEnabled(int i) {
        UiccCardApplication uiccCardApplication = getUiccCardApplication(i);
        if (uiccCardApplication == null || !uiccCardApplication.getIccFdnAvailable()) {
            return false;
        }
        return uiccCardApplication.getIccFdnEnabled();
    }

    public static boolean isSuppServiceRequestBlockedByFdn(int i, ArrayList<String> arrayList, String str) {
        if (!isFdnEnabled(i)) {
            return false;
        }
        ArrayList<AdnRecord> fdnList = getFdnList(i);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            if (isFDN(it.next(), str, fdnList)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isFDN(java.lang.String r5, java.lang.String r6, java.util.ArrayList<com.android.internal.telephony.uicc.AdnRecord> r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L72
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L72
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 == 0) goto L10
            goto L72
        L10:
            com.android.i18n.phonenumbers.PhoneNumberUtil r1 = com.android.i18n.phonenumbers.PhoneNumberUtil.getInstance()
            r2 = 0
            com.android.i18n.phonenumbers.Phonenumber$PhoneNumber r6 = r1.parse(r5, r6)     // Catch: com.android.i18n.phonenumbers.NumberParseException -> L28
            com.android.i18n.phonenumbers.PhoneNumberUtil$PhoneNumberFormat r3 = com.android.i18n.phonenumbers.PhoneNumberUtil.PhoneNumberFormat.E164     // Catch: com.android.i18n.phonenumbers.NumberParseException -> L28
            java.lang.String r1 = r1.format(r6, r3)     // Catch: com.android.i18n.phonenumbers.NumberParseException -> L28
            long r3 = r6.getNationalNumber()     // Catch: com.android.i18n.phonenumbers.NumberParseException -> L29
            java.lang.String r2 = java.lang.String.valueOf(r3)     // Catch: com.android.i18n.phonenumbers.NumberParseException -> L29
            goto L34
        L28:
            r1 = r2
        L29:
            java.lang.String r6 = com.android.internal.telephony.FdnUtils.LOG_TAG
            java.lang.String r3 = "isFDN: could not parse dialStr"
            com.android.telephony.Rlog.w(r6, r3)
            java.lang.String r5 = extractSMSC(r5)
        L34:
            java.util.Iterator r6 = r7.iterator()
        L38:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L71
            java.lang.Object r7 = r6.next()
            com.android.internal.telephony.uicc.AdnRecord r7 = (com.android.internal.telephony.uicc.AdnRecord) r7
            java.lang.String r7 = r7.getNumber()
            boolean r3 = android.text.TextUtils.isEmpty(r7)
            if (r3 == 0) goto L4f
            goto L38
        L4f:
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            r4 = 1
            if (r3 != 0) goto L5d
            boolean r3 = r1.startsWith(r7)
            if (r3 == 0) goto L5d
            return r4
        L5d:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L6a
            boolean r3 = r2.startsWith(r7)
            if (r3 == 0) goto L6a
            return r4
        L6a:
            boolean r7 = r5.startsWith(r7)
            if (r7 == 0) goto L38
            return r4
        L71:
            return r0
        L72:
            java.lang.String r5 = com.android.internal.telephony.FdnUtils.LOG_TAG
            java.lang.String r6 = "isFDN: unexpected null value"
            com.android.telephony.Rlog.w(r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.FdnUtils.isFDN(java.lang.String, java.lang.String, java.util.ArrayList):boolean");
    }

    private static ArrayList<AdnRecord> getFdnList(int i) {
        IccRecords iccRecords;
        AdnRecordCache adnCache;
        UiccCardApplication uiccCardApplication = getUiccCardApplication(i);
        if (uiccCardApplication == null || (iccRecords = uiccCardApplication.getIccRecords()) == null || (adnCache = iccRecords.getAdnCache()) == null) {
            return null;
        }
        return adnCache.getRecordsIfLoaded(IccConstants.EF_FDN);
    }

    private static UiccCardApplication getUiccCardApplication(int i) {
        UiccProfile uiccProfileForPhone = UiccController.getInstance().getUiccProfileForPhone(i);
        if (uiccProfileForPhone == null) {
            return null;
        }
        return uiccProfileForPhone.getApplication(1);
    }

    private static String extractSMSC(String str) {
        String[] split;
        try {
            if (str.contains(",")) {
                split = str.split(",");
            } else {
                split = str.contains("@") ? str.split("@") : null;
            }
            if (split != null && split.length >= 1) {
                if (split[0].contains("\"")) {
                    split[0] = split[0].replaceAll("\"", PhoneConfigurationManager.SSSS);
                }
                return split[0];
            }
        } catch (PatternSyntaxException e) {
            Rlog.w(LOG_TAG, "extractSMSC: Could not extract number from dialStr " + e);
        }
        return str;
    }
}
