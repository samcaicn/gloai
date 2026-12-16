package com.bytedance.android.tools.a;

/* compiled from: Adler32Java.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static long a(byte[] bArr, int i, int i2) {
        long j = 1;
        long j2 = 0;
        for (int i3 = i; i3 < i + i2; i3++) {
            j = (j + bArr[i3]) % 65521;
            j2 = (j2 + j) % 65521;
        }
        return (j2 << 16) + j;
    }
}
