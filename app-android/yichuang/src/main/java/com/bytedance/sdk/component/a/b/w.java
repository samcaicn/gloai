package com.bytedance.sdk.component.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: Protocol.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum w {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    private final String e;

    public static w valueOf(String str) {
        return (w) ZeusTransformUtils.preCheckCast(Enum.valueOf(w.class, str), w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    w(String str) {
        this.e = str;
    }

    public static w a(String str) throws IOException {
        w wVar = HTTP_1_0;
        if (str.equals(wVar.e)) {
            return wVar;
        }
        w wVar2 = HTTP_1_1;
        if (str.equals(wVar2.e)) {
            return wVar2;
        }
        w wVar3 = HTTP_2;
        if (str.equals(wVar3.e)) {
            return wVar3;
        }
        w wVar4 = SPDY_3;
        if (str.equals(wVar4.e)) {
            return wVar4;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.e;
    }
}
