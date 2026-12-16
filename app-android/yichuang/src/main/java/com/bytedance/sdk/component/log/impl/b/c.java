package com.bytedance.sdk.component.log.impl.b;

import android.util.Log;
import com.bytedance.sdk.component.log.impl.i;

/* compiled from: LDebug.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    public static void a(String str) {
        try {
            if (i.d().l().isDebug()) {
                String debugLogTag = i.d().l().getDebugLogTag();
                if (debugLogTag == null) {
                    debugLogTag = "";
                }
                Log.d(debugLogTag + "ad_log_", str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void b(String str) {
        try {
            if (i.d().l().isDebug()) {
                String debugLogTag = i.d().l().getDebugLogTag();
                if (debugLogTag == null) {
                    debugLogTag = "";
                }
                Log.e(debugLogTag + "ad_log_", str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(String str, String str2) {
        try {
            if (i.d().l().isDebug()) {
                String debugLogTag = i.d().l().getDebugLogTag();
                if (debugLogTag == null) {
                    debugLogTag = "";
                }
                Log.d((debugLogTag + "ad_log_") + str, str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void b(String str, String str2) {
        try {
            if (i.d().l().isDebug()) {
                String debugLogTag = i.d().l().getDebugLogTag();
                if (debugLogTag == null) {
                    debugLogTag = "";
                }
                Log.e((debugLogTag + "ad_log_") + str, str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
