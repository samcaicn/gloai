package n.a.a.b.e;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: MacBasedPRF.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a implements d {
    public Mac a;
    public int b;
    public String c;

    public a(String str) {
        this.c = str;
        try {
            Mac mac = Mac.getInstance(str);
            this.a = mac;
            this.b = mac.getMacLength();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // n.a.a.b.e.d
    public byte[] a(byte[] bArr) {
        return this.a.doFinal(bArr);
    }

    @Override // n.a.a.b.e.d
    public int b() {
        return this.b;
    }

    @Override // n.a.a.b.e.d
    public void c(byte[] bArr) {
        try {
            this.a.init(new SecretKeySpec(bArr, this.c));
        } catch (InvalidKeyException e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] d() {
        return this.a.doFinal();
    }

    public void e(byte[] bArr, int i2, int i3) {
        try {
            this.a.update(bArr, i2, i3);
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        }
    }
}
