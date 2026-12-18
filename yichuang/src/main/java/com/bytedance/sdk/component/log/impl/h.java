package com.bytedance.sdk.component.log.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ILogNetDepend.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface h {
    byte[] encrypt(byte[] bArr, int i);

    JSONObject encryptBodyWithCBC(JSONObject jSONObject);

    String getAdSDKVersionName();

    String getAid();

    String getAndroidId(Context context);

    String getAppChannel(Context context);

    String getAppLogUrl();

    String getAppVersion();

    String getBuildSerial(Context context);

    int getDensityDpi(Context context);

    String getDid(Context context);

    String getETAppLogUrl();

    long getExtraUserId(String str);

    int getExtraUt(String str);

    String getImei(Context context);

    String getInnerAppName();

    String getLocalLanguage();

    String getMCC();

    String getMNC();

    String getMacAddress();

    String getNetworkTypeString(Context context);

    String getOAID();

    String getPackageName();

    String getPluginVersionName();

    String getRom();

    float getScreenBright();

    int getScreenHeight(Context context);

    long getScreenShotTime();

    int getScreenWidth(Context context);

    ArrayList<String> getSignInfo(Context context, String str);

    String getSimOp(Context context);

    String getStatsLogUrl();

    String getVersionCode();

    boolean isPlugin();

    boolean isReportEt();

    boolean isScreenOn();

    boolean isTablet(Context context);

    boolean isTv(Context context);

    void processResult(int i, List<com.bytedance.sdk.component.log.impl.c_.a> list);

    com.bytedance.sdk.component.log.impl.d_.h providerPostExecutor();
}
