package com.oplus.database.sqlite;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSQLiteConnection {
    private static final String TAG = "OplusSQLiteConnection";
    private static boolean sLoadSuccess;

    private static native int nativeRegisterCustomFunction(String str, long j, int i, long j2);

    static {
        boolean loadSuccess = true;
        try {
            try {
                System.loadLibrary("oplusSqlConnection");
            } catch (UnsatisfiedLinkError e) {
                Log.e(TAG, "loadLibrary " + e);
                loadSuccess = false;
            }
        } finally {
            sLoadSuccess = loadSuccess;
        }
    }

    private OplusSQLiteConnection() {
    }

    public static boolean isLoadSuccess() {
        return sLoadSuccess;
    }

    public static int registerCustomFunction(String name, long point, int count, long function) {
        if (sLoadSuccess) {
            return nativeRegisterCustomFunction(name, point, count, function);
        }
        Log.e(TAG, "registerCustomFunction but sLoadSuccess is false");
        return -1;
    }
}
