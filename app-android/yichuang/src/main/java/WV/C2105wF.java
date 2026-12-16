package WV;

import android.nfc.tech.TagTechnology;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wF, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2105wF {
    public final TagTechnology a;
    public final C2041vF b;
    public boolean c;
    public final String d;

    public C2105wF(TagTechnology tagTechnology, C2041vF c2041vF, byte[] bArr) {
        String sb;
        this.a = tagTechnology;
        this.b = c2041vF;
        if (bArr.length < 0) {
            sb = null;
        } else {
            StringBuilder sb2 = new StringBuilder(bArr.length * 3);
            for (byte b : bArr) {
                if (sb2.length() > 0) {
                    sb2.append(":");
                }
                sb2.append(String.format("%02x", Integer.valueOf(b & 255)));
            }
            sb = sb2.toString();
        }
        this.d = sb;
    }

    public final void a() {
        TagTechnology tagTechnology = this.a;
        if (!tagTechnology.isConnected()) {
            tagTechnology.connect();
            this.c = true;
        }
    }
}
