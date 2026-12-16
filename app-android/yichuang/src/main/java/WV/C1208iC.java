package WV;

import java.nio.charset.StandardCharsets;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1208iC {
    public static final char[] d = "0123456789ABCDEF".toCharArray();
    public final byte[] a;
    public byte[] b;
    public byte[] c;

    public C1208iC(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.a = bArr;
        this.b = bArr2;
        this.c = bArr3;
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] >>> 4;
            char[] cArr = d;
            sb.append(cArr[i2]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    public final String toString() {
        return new String(this.a, StandardCharsets.UTF_8);
    }
}
