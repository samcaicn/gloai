package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0650Zb extends C0716ac {
    public final int e;
    public final int f;

    public C0650Zb(byte[] bArr, int i, int i2) {
        super(bArr);
        C0716ac.c(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // WV.C0716ac
    public final byte b(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(AbstractC0657Zi.a(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(S2.a(i, "Index > length: ", i2, ", "));
        }
        return this.b[this.e + i];
    }

    @Override // WV.C0716ac
    public final void e(byte[] bArr, int i) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // WV.C0716ac
    public final int f() {
        return this.e;
    }

    @Override // WV.C0716ac
    public final byte g(int i) {
        return this.b[this.e + i];
    }

    @Override // WV.C0716ac
    public final int size() {
        return this.f;
    }
}
