package com.umeng.analytics.pro;

import com.umeng.analytics.pro.ck;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* compiled from: TSerializer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ca {
    private final ByteArrayOutputStream a;
    private final dc b;
    private cq c;

    public ca() {
        this(new ck.a());
    }

    public byte[] a(br brVar) {
        this.a.reset();
        brVar.write(this.c);
        return this.a.toByteArray();
    }

    public String b(br brVar) {
        return new String(a(brVar));
    }

    public ca(cs csVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.a = byteArrayOutputStream;
        dc dcVar = new dc(byteArrayOutputStream);
        this.b = dcVar;
        this.c = csVar.a(dcVar);
    }

    public String a(br brVar, String str) {
        try {
            return new String(a(brVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new bx("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }
}
