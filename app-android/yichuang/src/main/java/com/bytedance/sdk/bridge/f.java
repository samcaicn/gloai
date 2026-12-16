package com.bytedance.sdk.bridge;

import com.bytedance.sdk.bridge.annotation.BridgePrivilege;
import com.bytedance.sdk.bridge.annotation.BridgeSyncType;
import java.lang.reflect.Method;

/* compiled from: BridgeMethodInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private final Method a;
    private final String b;

    @BridgePrivilege
    private final String c;

    @BridgeSyncType
    private final String d;
    private final g[] e;

    public f(Method method, String str, String str2, String str3, g[] gVarArr) {
        this.a = method;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = gVarArr;
    }

    public Method a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.d;
    }

    public g[] d() {
        return this.e;
    }
}
