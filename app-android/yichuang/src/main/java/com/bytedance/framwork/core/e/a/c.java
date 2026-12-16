package com.bytedance.framwork.core.e.a;

import org.json.JSONObject;

/* compiled from: LogItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private long a;
    private long b;
    private byte[] c;

    public c(byte[] bArr, long j, long j2) {
        this.c = bArr;
        this.a = j2;
        this.b = j;
    }

    public byte[] a() {
        return this.c;
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return this.b;
    }

    public String toString() {
        try {
            return new JSONObject(new String(this.c)).toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
