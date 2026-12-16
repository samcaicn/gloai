package com.iflytek.sparkchain.core;

import android.content.Context;
import android.util.Log;
import com.iflytek.sparkchain.core.BaseLibrary;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class Auth {
    private static String h;
    private final String a;
    private int b;
    private int c;
    private Context d;
    private CoreListener e;
    private AuthListener f;
    public boolean g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class b {
        private static Auth a = new Auth();
    }

    static {
        try {
            System.loadLibrary("SparkChain");
        } catch (Exception e) {
            Log.e("AEE", "loadLibrary:" + e.toString());
        }
        h = "1.0.0";
    }

    private Auth() {
        this.a = getClass().getSimpleName();
        this.b = -1;
        this.c = -1;
        this.e = null;
        this.f = null;
        this.g = false;
    }

    public static Auth c() {
        return b.a;
    }

    public Context a() {
        return this.d;
    }

    public void a(int i, int i2) {
        this.b = i;
        this.c = i2;
        AuthListener authListener = this.f;
        if (authListener == null && (authListener = this.e) == null) {
            return;
        }
        authListener.onAuthStateChange(ErrType.valueOf(i), i2);
    }

    public void a(Context context) {
        this.d = context;
        if (context == null) {
            this.b = -1;
            this.c = -1;
        }
    }

    public void a(Context context, BaseLibrary.Params params) {
        this.c = -1;
        int initAndCheck = initAndCheck(context, params.getAppId(), params.getApiKey(), params.getApiSecret(), params.getAuthType(), params.getLicenseFile(), params.getWorkDir(), params.isLogOpen(), params.isiLogOpen(), params.getiLogMaxCount(), params.getiLogMaxSize(), params.isRecordOpen(), params.getCustomDeviceId(), params.getAuthInterval(), params.getResDir(), params.getBatchID(), params.getCfgFile(), params.getAbility(), params.getApiType());
        Log.i(this.a, "auth init ret:" + initAndCheck);
        a(ErrType.AUTH.getValue(), initAndCheck);
        this.g = true;
    }

    public void a(AuthListener authListener) {
        this.f = authListener;
    }

    public void a(CoreListener coreListener) {
        this.e = coreListener;
    }

    public String b() {
        return getDeviceId(this.d);
    }

    public void b(Context context, BaseLibrary.Params params) {
        Log.i(this.a, "require oaid");
        a(context, params);
    }

    public native String getDeviceId(Context context);

    public native int getOaIdWeightValue();

    public native int getState();

    public native int initAndCheck(Context context, String str, String str2, String str3, int i, String str4, String str5, boolean z, boolean z2, int i2, long j, boolean z3, String str6, int i3, String str7, String str8, String str9, String str10, int i4);

    public native int release();

    public native void reset(Context context);
}
