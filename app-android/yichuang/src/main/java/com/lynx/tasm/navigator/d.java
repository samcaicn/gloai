package com.lynx.tasm.navigator;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: LynxRoute.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private String a;
    private String b;
    private Map<String, Object> c;

    public d(String str, Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        this.b = str;
        this.c = map2;
        this.a = str;
    }

    public String a() {
        return this.a;
    }
}
