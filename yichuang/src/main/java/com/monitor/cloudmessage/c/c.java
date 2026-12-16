package com.monitor.cloudmessage.c;

import java.util.HashMap;

/* compiled from: ConsumerResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c {
    public boolean a;
    public String b;
    public HashMap<String, String> c;

    private c(boolean z, String str, HashMap<String, String> hashMap) {
        this.a = z;
        this.b = str;
        this.c = hashMap;
    }

    public static c a(boolean z, String str, HashMap<String, String> hashMap) {
        return new c(z, str, hashMap);
    }
}
