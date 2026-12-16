package com.bytedance.bdinstall;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InstallUrl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ak implements Cloneable {
    private final String a;
    private final String b;

    public static ak a(String str) {
        return new ak(str + "/service/2/device_register/", str + "/service/2/app_alert_check/");
    }

    public ak(String str, String str2) {
        this.a = b(str);
        this.b = b(str2);
    }

    private String b(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("https")) {
            return str;
        }
        throw new IllegalArgumentException("url protocol should be https");
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String toString() {
        return "{r='" + this.a + "', a='" + this.b + "'}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(obj, ak.class) && TextUtils.equals(this.b, ((ak) ZeusTransformUtils.preCheckCast(obj, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b) && TextUtils.equals(this.a, ((ak) ZeusTransformUtils.preCheckCast(obj, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }
}
