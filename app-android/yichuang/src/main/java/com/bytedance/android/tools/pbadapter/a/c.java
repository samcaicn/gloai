package com.bytedance.android.tools.pbadapter.a;

import com.bytedance.android.tools.pbadapter.a.d;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: InputStreamSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class c extends d.a {
    private final InputStream a;
    private final int b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(InputStream inputStream) {
        int i;
        this.a = inputStream;
        try {
            i = inputStream.available();
        } catch (IOException unused) {
            i = -1;
        }
        this.b = i;
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final boolean a() throws IOException {
        return this.a.available() > 0;
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final void a(long j) throws IOException {
        this.a.skip(j);
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final byte b() throws IOException {
        return (byte) this.a.read();
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final byte[] b(long j) throws IOException {
        byte[] bArr = new byte[(int) j];
        this.a.read(bArr);
        return bArr;
    }

    @Override // com.bytedance.android.tools.pbadapter.a.d.b
    public final String c(long j) throws IOException {
        return new String(b(j));
    }
}
