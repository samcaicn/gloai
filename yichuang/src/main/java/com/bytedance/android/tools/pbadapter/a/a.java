package com.bytedance.android.tools.pbadapter.a;

import com.bytedance.android.tools.pbadapter.a.d;
import java.nio.charset.Charset;

/* compiled from: ByteArraySource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class a extends d.a {
    private static final Charset a = Charset.forName("UTF-8");
    private final byte[] b;
    private int c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(byte[] bArr) {
        this.b = bArr;
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final boolean a() {
        return this.b.length - this.c > 0;
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final void a(long j) {
        this.c = (int) (this.c + j);
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final byte b() {
        byte[] bArr = this.b;
        int i = this.c;
        this.c = i + 1;
        return bArr[i];
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final byte[] b(long j) {
        int i = (int) j;
        byte[] bArr = new byte[i];
        System.arraycopy(this.b, this.c, bArr, 0, i);
        this.c += i;
        return bArr;
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final String c(long j) {
        String str = new String(this.b, this.c, (int) j, a);
        this.c = (int) (this.c + j);
        return str;
    }
}
