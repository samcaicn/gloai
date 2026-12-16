package com.monitor.cloudmessage.c;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import org.json.JSONObject;

/* compiled from: CloudMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    public String a;
    public String b;
    public String c;

    /* renamed from: d, reason: collision with root package name */
    public JSONObject f135d;

    /* renamed from: e, reason: collision with root package name */
    @Deprecated
    private long f136e;

    /* renamed from: f, reason: collision with root package name */
    private String f137f;

    public static a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            a aVar = new a();
            JSONObject jSONObject = new JSONObject(str);
            aVar.c = jSONObject.optString("command_id");
            aVar.b = jSONObject.optString(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE);
            String optString = jSONObject.optString("params");
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(optString)) {
                jSONObject2 = new JSONObject(optString);
            }
            aVar.a = optString;
            aVar.f135d = jSONObject2;
            aVar.f137f = str;
            return aVar;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String toString() {
        return "CloudMessage{mParams='" + this.a + "', mType=" + this.b + ", send_time=" + this.f136e + ", command_id='" + this.c + "'}";
    }
}
