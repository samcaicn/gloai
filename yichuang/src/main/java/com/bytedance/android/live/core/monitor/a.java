package com.bytedance.android.live.core.monitor;

import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static void a(JSONObject jSONObject, String str, long j) {
        try {
            jSONObject.put(str, j);
        } catch (JSONException e) {
            Logger.e("BaseMonitor", "", e);
        }
    }

    public static void a(JSONObject jSONObject, String str, int i) {
        try {
            jSONObject.put(str, i);
        } catch (JSONException e) {
            Logger.e("BaseMonitor", "", e);
        }
    }

    public static void a(JSONObject jSONObject, String str, float f) {
        try {
            jSONObject.put(str, f);
        } catch (JSONException e) {
            Logger.e("BaseMonitor", "", e);
        }
    }

    public static void a(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            Logger.e("BaseMonitor", "", e);
        }
    }

    public static void a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e) {
            Logger.e("BaseMonitor", "", e);
        }
    }

    /* compiled from: BaseMonitor.java */
    /* renamed from: com.bytedance.android.live.core.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum EnumC0099a {
        COMMON("common"),
        ENTER_ROOM("enter_room"),
        BROADCAST("broadcast"),
        HYBRID("hybrid"),
        PAY("pay");

        private String f;

        public static EnumC0099a valueOf(String str) {
            return (EnumC0099a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0099a.class, str), EnumC0099a.class, "com.byted.broadcast.lite");
        }

        EnumC0099a(String str) {
            this.f = str;
        }

        public String a() {
            return this.f;
        }
    }
}
