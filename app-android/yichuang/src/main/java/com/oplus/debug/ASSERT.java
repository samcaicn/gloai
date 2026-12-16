package com.oplus.debug;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.OplusAssertTip;
import android.os.SystemProperties;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ASSERT {
    private static final String ASSERT_STATE = "persist.sys.assert.state";
    private static final int IS_GZIPPED = 4;
    private static final String TAG = "DEBUGLOG.ASSERT";
    private static OplusAssertTip mFunctionProxy = null;

    protected ASSERT() {
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0318 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x030a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0338 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x032a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean epitaph(java.io.File r24, java.lang.String r25, int r26, android.content.Context r27) {
        /*
            Method dump skipped, instructions count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.debug.ASSERT.epitaph(java.io.File, java.lang.String, int, android.content.Context):boolean");
    }

    public static void copyTombstoneToAssert(String filePath) {
        if (SystemProperties.get("persist.sys.assert.panic", "false").equals("true") || SystemProperties.get("persist.sys.assert.panic.camera", "false").equals("true")) {
            SystemProperties.set("sys.tombstone.file", filePath);
            SystemProperties.set("ctl.start", "tranfer_tomb");
        }
    }

    public static boolean copyAssert(InputStream inputStream, String destFileString) {
        if (!SystemProperties.get("persist.sys.assert.panic", "false").equals("true") && !SystemProperties.get("persist.sys.assert.panic.camera", "false").equals("true")) {
            return true;
        }
        Date dt = new Date();
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
        String now = df.format(dt);
        String DestPath = SystemProperties.get("sys.oplus.logkit.assertlog", "");
        File destFile = new File(DestPath + "/" + (destFileString + "-" + now + ".txt"));
        Log.d(TAG, "copyAssert destFile=" + destFile);
        try {
            if (destFile.exists()) {
                destFile.delete();
            }
            OutputStream out = new FileOutputStream(destFile);
            try {
                byte[] buffer = new byte[4096];
                while (true) {
                    int bytesRead = inputStream.read(buffer);
                    if (bytesRead < 0) {
                        return true;
                    }
                    out.write(buffer, 0, bytesRead);
                    out.flush();
                }
            } finally {
                out.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void copyAnrToAssert(String filePath, int pid) {
        if (filePath != null) {
            SimpleDateFormat sAnrFileDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS");
            String formattedDate = sAnrFileDateFormat.format(new Date());
            String tracesName = "traces_" + pid + "_" + formattedDate + ".txt";
            if (SystemProperties.get("persist.sys.assert.panic", "false").equals("true") || SystemProperties.get("persist.sys.assert.panic.camera", "false").equals("true")) {
                SystemProperties.set("sys.anr.srcfile", filePath);
                SystemProperties.set("sys.anr.destfile", tracesName);
                SystemProperties.set("ctl.start", "tranfer_anr");
                copyBinderInfo();
            }
        }
    }

    private static String getAppName(Context c, String packageName) {
        if (packageName == null) {
            Log.w(TAG, "The package name is null, cann't get the app label");
            return null;
        }
        PackageManager pm = c.getPackageManager();
        try {
            ApplicationInfo ai = pm.getApplicationInfo(packageName, 0);
            return ai.loadLabel(pm).toString();
        } catch (Exception e) {
            Log.e(TAG, "getAppName failed: " + e);
            return null;
        }
    }

    public static void copyBinderInfo() {
        SystemProperties.set("ctl.start", "copybinderinfo");
    }
}
