package com.android.internal.telephony;

import com.android.telephony.Rlog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DebugService {
    private static String TAG = "DebugService";

    public DebugService() {
        log("DebugService:");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0042, code lost:
    
        if (r0.equals("--metrics") != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dump(java.io.FileDescriptor r7, java.io.PrintWriter r8, java.lang.String[] r9) {
        /*
            r6 = this;
            if (r9 == 0) goto L80
            int r6 = r9.length
            if (r6 <= 0) goto L80
            r6 = 0
            r0 = r9[r6]
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 3
            r4 = 1
            r5 = 4
            switch(r1) {
                case -1953159389: goto L3c;
                case 513805138: goto L32;
                case 674382917: goto L28;
                case 950313125: goto L1e;
                case 1524367541: goto L14;
                default: goto L13;
            }
        L13:
            goto L45
        L14:
            java.lang.String r6 = "--clearatoms"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L45
            r6 = r5
            goto L46
        L1e:
            java.lang.String r6 = "--metricsproto"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L45
            r6 = r4
            goto L46
        L28:
            java.lang.String r6 = "--saveatoms"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L45
            r6 = r3
            goto L46
        L32:
            java.lang.String r6 = "--metricsprototext"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L45
            r6 = r2
            goto L46
        L3c:
            java.lang.String r1 = "--metrics"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L45
            goto L46
        L45:
            r6 = -1
        L46:
            if (r6 == 0) goto L73
            if (r6 == r4) goto L73
            if (r6 == r2) goto L73
            if (r6 == r3) goto L62
            if (r6 == r5) goto L51
            goto L80
        L51:
            boolean r6 = android.os.Build.IS_DEBUGGABLE
            if (r6 == 0) goto L61
            java.lang.String r6 = "Clearing atoms.."
            log(r6)
            com.android.internal.telephony.metrics.MetricsCollector r6 = com.android.internal.telephony.PhoneFactory.getMetricsCollector()
            r6.clearAtomsStorage()
        L61:
            return
        L62:
            boolean r6 = android.os.Build.IS_DEBUGGABLE
            if (r6 == 0) goto L72
            java.lang.String r6 = "Saving atoms.."
            log(r6)
            com.android.internal.telephony.metrics.MetricsCollector r6 = com.android.internal.telephony.PhoneFactory.getMetricsCollector()
            r6.flushAtomsStorage()
        L72:
            return
        L73:
            java.lang.String r6 = "Collecting telephony metrics.."
            log(r6)
            com.android.internal.telephony.metrics.TelephonyMetrics r6 = com.android.internal.telephony.metrics.TelephonyMetrics.getInstance()
            r6.dump(r7, r8, r9)
            return
        L80:
            java.lang.String r6 = "Dump telephony."
            log(r6)
            com.android.internal.telephony.PhoneFactory.dump(r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.DebugService.dump(java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    private static void log(String str) {
        Rlog.d(TAG, "DebugService " + str);
    }
}
