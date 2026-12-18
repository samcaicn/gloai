package com.lynx.tasm.b_;

import com.bytedance.applog.server.Api;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LynxImpressionEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends b {
    private String a;
    private HashMap<String, Object> b;

    public e(int i, String str) {
        super(i, str);
    }

    public static e a(int i) {
        return new e(i, "attach");
    }

    public static e b(int i) {
        return new e(i, "detach");
    }

    public void a(String str, HashMap<String, Object> hashMap) {
        this.a = str;
        this.b = hashMap;
    }

    @Override // com.lynx.tasm.b_.b
    public Map<String, Object> a() {
        HashMap<String, Object> hashMap = this.b;
        if (hashMap == null) {
            return null;
        }
        return hashMap;
    }

    @Override // com.lynx.tasm.b_.b
    public String b() {
        String str = this.a;
        return str != null ? str : Api.COL_PARAM;
    }
}
