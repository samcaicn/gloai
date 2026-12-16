package com.baidu.tiny.yu.UD.ab;

import com.baidu.tiny.yu.UD.ab.ab.e;
import com.baidu.tiny.yu.UD.ab.ab.f;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public abstract class a implements Closeable {
    private String a;

    private void b() throws IOException {
        f fVar = new f();
        byte[] a = a("AndroidManifest.xml");
        if (a != null) {
            a(a, fVar);
            this.a = fVar.a();
            return;
        }
        throw new com.baidu.tiny.yu.UD.ab.yu.a("Manifest file not found");
    }

    public String a() throws IOException {
        if (this.a == null) {
            b();
        }
        return this.a;
    }

    public abstract byte[] a(String str) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    private void a(byte[] bArr, e eVar) throws IOException {
        com.baidu.tiny.yu.UD.ab.ab.a aVar = new com.baidu.tiny.yu.UD.ab.ab.a(ByteBuffer.wrap(bArr));
        aVar.a(eVar);
        aVar.a();
    }
}
