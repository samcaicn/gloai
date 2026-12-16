package com.bytedance.android.live.saas.middleware.monitor;

import android.app.Application;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class IMonitorReport {
    public abstract void ensureNotReachHere(Throwable th, String str);

    public void init(Application application) {
    }

    public abstract void monitorApiError(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject);

    public abstract void monitorCommonLog(String str, String str2, JSONObject jSONObject);

    public abstract void monitorCommonLog(String str, JSONObject jSONObject);

    public abstract void monitorDebugReal(String str);

    public abstract void monitorDebugReal(String str, String str2);

    public abstract void monitorDirectOnCount(String str, String str2, float f);

    public abstract void monitorDirectOnTimer(String str, String str2, float f);

    public abstract void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2);

    public abstract void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    public abstract void monitorOnCount(String str, String str2);

    public abstract void monitorOnCount(String str, String str2, float f);

    public abstract void monitorOnStore(String str, String str2, float f);

    public abstract void monitorOnTimer(String str, String str2, float f);

    public abstract void monitorSLA(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject);

    public abstract void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2);

    public abstract void monitorStatusRate(String str, int i, JSONObject jSONObject);
}
