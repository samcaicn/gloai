package com.lansosdk.box;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import glide.a_.a_.b;
import glide.a_.c_.p0;
import glide.a_.c_.s;
import glide.a_.c_.y;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LanSoEditor {
    public static final String TAG = "LanSongSDK";
    public static String VERSION = "5.6.2";
    public static AtomicBoolean isLoadLanSongSDK;

    static {
        System.loadLibrary("VisionSDKPixel");
        isLoadLanSongSDK = new AtomicBoolean(false);
    }

    public static String copyAssets(Context context, String str) {
        String str2 = context.getFilesDir().getAbsolutePath() + "/" + str;
        try {
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            }
            InputStream open = context.getResources().getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[7168];
            while (true) {
                int read = open.read(bArr);
                if (read <= 0) {
                    fileOutputStream.close();
                    open.close();
                    return str2;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String getAndroidVersion() {
        int i = Build.VERSION.SDK_INT;
        switch (i) {
            case 18:
                return "Android-4.3";
            case 19:
                return "Android-4.4";
            case 20:
                return "Android-4.4W";
            case 21:
                return "Android-5.0";
            case 22:
                return "Android-5.1";
            case 23:
                return "Android-6.0";
            case 24:
                return "Android-7.0";
            case 25:
                return "Android-7.1.1";
            case 26:
                return "Android-8.0";
            case 27:
                return "Android-8.1";
            case 28:
                return "Android-9.0";
            case 29:
                return "Android-10";
            case 30:
                return "Android-11";
            case 31:
                return "Android-12";
            case 32:
            default:
                return "unknown-API=" + i;
            case 33:
                return "Android-13";
            case 34:
                return "Android-14";
        }
    }

    public static String getVersionInfo() {
        return Build.MODEL + " version: " + VERSION + " build:  " + y.a;
    }

    @Deprecated
    public static void initSDK(Context context, String str) {
        if (isLoadLanSongSDK.get()) {
            return;
        }
        isLoadLanSongSDK.set(true);
        y.c(context);
        initSo(context, str);
        setTempFileDir(context.getFilesDir() + "/lansongBox/");
        s.g();
        y.a();
        printSDKVersion(context);
        setupAiModel(context);
    }

    public static void initSDKV2(Context context, byte[] bArr, String str, String str2) {
        if (isLoadLanSongSDK.get()) {
            return;
        }
        isLoadLanSongSDK.set(true);
        y.c(context);
        if (str2 == null) {
            str2 = context.getFilesDir().getAbsolutePath();
        }
        LSONativeShaderLib.initSDKV2(context, bArr, bArr.length, str, str2, copyAssets(context, "lanSongEncodeV2.lso"));
        setTempFileDir(context.getFilesDir() + "/lansongBox/");
        s.g();
        y.a();
        printSDKVersion(context);
        setupAiModel(context);
    }

    private static void initSo(Context context, String str) {
        String copyAssets = copyAssets(context, str);
        if (copyAssets == null) {
            Log.e(TAG, "key name is error. string is : " + str);
            return;
        }
        byte[] readBytesFromFile = readBytesFromFile(copyAssets);
        if (readBytesFromFile == null || readBytesFromFile.length <= 0) {
            return;
        }
        nativeInitSDK(context, readBytesFromFile, readBytesFromFile.length);
    }

    public static boolean isAiMattingAuth() {
        return LSONativeShaderLib.isAiMattingAuth();
    }

    public static boolean isGreenMattingAuth() {
        return LSONativeShaderLib.isGreenMattingAuth();
    }

    public static boolean isLayerRenderAuth() {
        return LSONativeShaderLib.isLayerRenderAuth();
    }

    private static native void nativeInitSDK(Context context, byte[] bArr, int i);

    public static void printSDKVersion(Context context) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        String str = "| \tVERSION:  " + VERSION + " build:  " + y.a;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (context != null && context.getResources() != null) {
            displayMetrics = context.getResources().getDisplayMetrics();
        }
        String str2 = "| \tSystem Time is:Year:" + i + " Month:" + i2 + " Build.MODEL:--->" + Build.MODEL + "<---VERSION:" + getAndroidVersion() + " display screen size:" + displayMetrics.widthPixels + " x " + displayMetrics.heightPixels;
        s.f("------------------------------LanSongSDK--------------------------------------------------------------------");
        s.f("| ");
        s.f(str2);
        s.f(str);
        s.f("| ");
        s.f("------------------------------------------------------------------------------------------------------------");
    }

    public static byte[] readBytesFromFile(String str) {
        File file = new File(str);
        if (!file.exists()) {
            s.d("File doesn't exist! path: " + str);
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            if (fileInputStream.getChannel().size() == 0) {
                Log.d(TAG, "The license FileInputStream has no content!");
                return null;
            }
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            return bArr;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void setDebugMode(boolean z) {
        s.i(z);
    }

    public static void setSDKLogOutListener(p0 p0Var) {
        s.j(p0Var);
    }

    public static void setTempFileDir(String str) {
        y.d(str);
    }

    public static void setupAiModel(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            b.f(context);
            return;
        }
        Log.i(TAG, "LSOMattingAuth error. min support android system vision is 8.0;  version is." + i);
    }
}
