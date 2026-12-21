package f.g_.a.j.m.h;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import f.g_.a.i.a;

/* compiled from: GifBitmapProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b implements a.InterfaceC0044a {
    public final f.g_.a.j.k.x.e a;

    @Nullable
    public final f.g_.a.j.k.x.b b;

    public b(f.g_.a.j.k.x.e eVar, @Nullable f.g_.a.j.k.x.b bVar) {
        this.a = eVar;
        this.b = bVar;
    }

    @Override // f.g_.a.i.a.InterfaceC0044a
    @NonNull
    public Bitmap a(int i, int i2, @NonNull Bitmap.Config config) {
        return this.a.e(i, i2, config);
    }

    @Override // f.g_.a.i.a.InterfaceC0044a
    @NonNull
    public int[] b(int i) {
        f.g_.a.j.k.x.b bVar = this.b;
        if (bVar == null) {
            return new int[i];
        }
        return (int[]) bVar.e(i, int[].class);
    }

    @Override // f.g_.a.i.a.InterfaceC0044a
    public void c(@NonNull Bitmap bitmap) {
        this.a.c(bitmap);
    }

    @Override // f.g_.a.i.a.InterfaceC0044a
    public void d(@NonNull byte[] bArr) {
        f.g_.a.j.k.x.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.d(bArr);
    }

    @Override // f.g_.a.i.a.InterfaceC0044a
    @NonNull
    public byte[] e(int i) {
        f.g_.a.j.k.x.b bVar = this.b;
        if (bVar == null) {
            return new byte[i];
        }
        return (byte[]) bVar.e(i, byte[].class);
    }

    @Override // f.g_.a.i.a.InterfaceC0044a
    public void f(@NonNull int[] iArr) {
        f.g_.a.j.k.x.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.d(iArr);
    }
}
