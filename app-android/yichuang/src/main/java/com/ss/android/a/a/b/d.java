package com.ss.android.a.a.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BasicLineFormatter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    public static final d a = new d();

    public com.ss.android.a.a.e.b a(com.ss.android.a.a.e.b bVar) {
        if (bVar != null) {
            bVar.a();
            return bVar;
        }
        return new com.ss.android.a.a.e.b(64);
    }

    public com.ss.android.a.a.e.b a(com.ss.android.a.a.e.b bVar, com.ss.android.a.a.b bVar2) {
        com.ss.android.a.a.b bVar3 = (com.ss.android.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.ss.android.a.a.b.class, "com.byted.broadcast.lite");
        if (bVar3 == null) {
            throw new IllegalArgumentException("Header may not be null");
        }
        if (ZeusTransformUtils.instanceOf(bVar3, com.ss.android.a.a.a.class)) {
            return ((com.ss.android.a.a.a) ZeusTransformUtils.preCheckCast(bVar3, com.ss.android.a.a.a.class, "com.byted.broadcast.lite")).a();
        }
        com.ss.android.a.a.e.b a2 = a(bVar);
        b(a2, bVar3);
        return a2;
    }

    public void b(com.ss.android.a.a.e.b bVar, com.ss.android.a.a.b bVar2) {
        com.ss.android.a.a.b bVar3 = (com.ss.android.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.ss.android.a.a.b.class, "com.byted.broadcast.lite");
        String b = bVar3.b();
        String c = bVar3.c();
        int length = b.length() + 2;
        if (c != null) {
            length += c.length();
        }
        bVar.b(length);
        bVar.a(b);
        bVar.a(": ");
        if (c != null) {
            bVar.a(c);
        }
    }
}
