package com.bytedance.android.tools.a.a.a;

/* compiled from: BytesProtoAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static int a(int i, byte[] bArr) {
        int length = bArr.length;
        return length + com.bytedance.android.tools.a.a.a.e(length) + com.bytedance.android.tools.a.a.a.e((i << 3) | 0);
    }

    public static void a(com.bytedance.android.tools.a.a.a aVar, int i, byte[] bArr) {
        aVar.b((i << 3) | 2);
        aVar.b(bArr.length);
        aVar.a(bArr);
    }
}
