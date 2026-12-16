package com.iflytek.sparkchain.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.iflytek.sparkchain.core.Auth;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class DeviceIdUtil {
    public static String fa() {
        return "";
    }

    @SuppressLint({"HardwareIds"})
    public static String fb() {
        try {
            return Settings.Secure.getString(getContext().getContentResolver(), "android_id");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @SuppressLint({"HardwareIds"})
    public static String fc() {
        return "";
    }

    public static String fd() {
        return "";
    }

    public static String fe() {
        return "";
    }

    public static boolean ff() {
        return false;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    public static String fg() {
        return "";
    }

    public static String fh() {
        return "";
    }

    public static Context getContext() {
        return Auth.c().a();
    }

    public static int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }
}
