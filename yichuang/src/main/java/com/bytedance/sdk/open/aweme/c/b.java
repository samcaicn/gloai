package com.bytedance.sdk.open.aweme.c;

import com.bytedance.applog.server.Api;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public String a;
    public String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private com.bytedance.sdk.open.aweme.c.a_.a g;

    public b(String str, String str2, String str3, String str4) {
        com.bytedance.sdk.open.aweme.c.a_.a aVar = new com.bytedance.sdk.open.aweme.c.a_.a();
        this.g = aVar;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        aVar.a("client_key", str);
        this.g.a("sdk_name", str2);
        this.g.a(Api.KEY_SDK_VERSION, str3);
    }

    public com.bytedance.sdk.open.aweme.c.a_.a a() {
        return this.g;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }
}
