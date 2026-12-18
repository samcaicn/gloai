package com.bytedance.android.livesdk.provider.outer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ErrorMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public int a;
    public String b;
    public String c;
    public String d;

    public b(int i, String str, String str2, String str3) {
        this.a = -1;
        this.b = "";
        this.c = "";
        this.d = MagicNumber.UNKNOWN;
        this.a = i;
        this.b = str;
        this.d = str3;
        this.c = str2;
    }

    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", this.a);
            jSONObject.put("message", this.b);
            jSONObject.put("extra", this.c);
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return super.toString();
        }
    }

    public static b a(Object obj, String str, String str2) {
        int i = -1;
        String str3 = MagicNumber.UNKNOWN;
        if (obj == null) {
            return new b(-1, MagicNumber.UNKNOWN, str, str2);
        }
        if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.base.c_.b.class)) {
            i = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.c_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
            str3 = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.c_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
        if (ZeusTransformUtils.instanceOf(obj, IOException.class)) {
            i = -2;
            str3 = ((IOException) ZeusTransformUtils.preCheckCast(obj, IOException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMessage();
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            str3 = obj.toString();
        }
        return new b(i, str3, str, str2);
    }

    public static String b(Object obj, String str, String str2) {
        return a(obj, str, str2).toString();
    }
}
