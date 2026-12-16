package com.bytedance.android.livesdkapi.depend.antispam;

import android.content.Context;
import com.bytedance.android.livesdkapi.util.url.BasicNameValuePair;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IAntiSpam {
    String encrypt(String str);

    String getUrlSafe(String str, List<BasicNameValuePair> list, boolean z);

    boolean isRobotVerifyException(Exception exc);

    void report(String str);

    void robotVerifyMarkSourceFromVideo(String str, String str2);

    void setRobotVerifySource(String str);

    void startSensor(Context context, String str);

    void stopSensor(Context context);

    void upload(Context context, String str);
}
