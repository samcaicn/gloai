package f.m.c.j;

import android.graphics.Bitmap;

/* compiled from: PlanarYUVLuminanceSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e extends f.m.c.c {
    public final byte[] c;
    public final int d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f324f;
    public final int g;

    public e(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        super(i5, i6);
        if (i5 + i3 <= i && i6 + i4 <= i2) {
            this.c = bArr;
            this.d = i;
            this.e = i2;
            this.f324f = i3;
            this.g = i4;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }

    @Override // f.m.c.c
    public byte[] b() {
        int d = d();
        int a = a();
        int i = this.d;
        if (d == i && a == this.e) {
            return this.c;
        }
        int i2 = d * a;
        byte[] bArr = new byte[i2];
        int i3 = (this.g * i) + this.f324f;
        if (d == i) {
            System.arraycopy(this.c, i3, bArr, 0, i2);
            return bArr;
        }
        byte[] bArr2 = this.c;
        for (int i4 = 0; i4 < a; i4++) {
            System.arraycopy(bArr2, i3, bArr, i4 * d, d);
            i3 += this.d;
        }
        return bArr;
    }

    @Override // f.m.c.c
    public byte[] c(int i, byte[] bArr) {
        if (i >= 0 && i < a()) {
            int d = d();
            if (bArr == null || bArr.length < d) {
                bArr = new byte[d];
            }
            System.arraycopy(this.c, ((i + this.g) * this.d) + this.f324f, bArr, 0, d);
            return bArr;
        }
        throw new IllegalArgumentException("Requested row is outside the image: " + i);
    }

    public Bitmap g() {
        int d = d();
        int a = a();
        int[] iArr = new int[d * a];
        byte[] bArr = this.c;
        int i = (this.g * this.d) + this.f324f;
        for (int i2 = 0; i2 < a; i2++) {
            int i3 = i2 * d;
            for (int i4 = 0; i4 < d; i4++) {
                iArr[i3 + i4] = ((bArr[i + i4] & 255) * 65793) | (-16777216);
            }
            i += this.d;
        }
        Bitmap createBitmap = Bitmap.createBitmap(d, a, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr, 0, d, 0, 0, d, a);
        return createBitmap;
    }
}
