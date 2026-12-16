package android.security;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class Scrypt {
    native byte[] nativeScrypt(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4);

    public byte[] scrypt(byte[] password, byte[] salt, int n, int r, int p, int outLen) {
        return nativeScrypt(password, salt, n, r, p, outLen);
    }
}
