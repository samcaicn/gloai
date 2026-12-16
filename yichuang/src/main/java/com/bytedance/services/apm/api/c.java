package com.bytedance.services.apm.api;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: HttpResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private int a;
    private Map<String, String> b;
    private byte[] c;

    public c(int i, byte[] bArr) {
        this.a = i;
        this.c = bArr;
    }

    public c(int i, Map<String, String> map, byte[] bArr) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = i;
        this.b = map2;
        this.c = bArr;
    }

    public int a() {
        return this.a;
    }

    public byte[] b() {
        return this.c;
    }

    public Map<String, String> c() {
        return this.b;
    }
}
