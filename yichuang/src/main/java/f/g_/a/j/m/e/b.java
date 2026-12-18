package f.g_.a.j.m.e;

import androidx.annotation.NonNull;
import f.g_.a.j.k.s;
import f.g_.a.p.i;

/* compiled from: BytesResource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements s<byte[]> {
    public final byte[] a;

    public b(byte[] bArr) {
        i.d(bArr);
        this.a = bArr;
    }

    @Override // f.g_.a.j.k.s
    public void a() {
    }

    @Override // f.g_.a.j.k.s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.a;
    }

    @Override // f.g_.a.j.k.s
    @NonNull
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // f.g_.a.j.k.s
    public int getSize() {
        return this.a.length;
    }
}
