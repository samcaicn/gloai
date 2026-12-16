package WV;

import java.security.PrivateKey;
import org.chromium.android_webview.AwContentsClientBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.n7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1522n7 {
    public final int a;
    public final String b;
    public final int c;
    public boolean d;
    public final /* synthetic */ AwContentsClientBridge e;

    public C1522n7(AwContentsClientBridge awContentsClientBridge, int i, String str, int i2) {
        this.e = awContentsClientBridge;
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final void a(PrivateKey privateKey, byte[][] bArr) {
        AwContentsClientBridge awContentsClientBridge = this.e;
        long j = awContentsClientBridge.c;
        if (j == 0) {
            return;
        }
        J.N.VIJOOO(0, this.a, j, awContentsClientBridge, bArr, privateKey);
    }
}
