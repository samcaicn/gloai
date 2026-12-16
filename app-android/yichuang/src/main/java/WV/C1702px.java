package WV;

import android.util.Log;
import org.chromium.components.ip_protection_auth.IpProtectionByteArrayCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.px, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1702px implements IpProtectionByteArrayCallback {
    public final IpProtectionByteArrayCallback a;
    public final /* synthetic */ C1766qx b;

    public C1702px(C1766qx c1766qx, IpProtectionByteArrayCallback ipProtectionByteArrayCallback) {
        this.b = c1766qx;
        this.a = ipProtectionByteArrayCallback;
        synchronized (c1766qx.a) {
            c1766qx.b.add(ipProtectionByteArrayCallback);
        }
    }

    @Override // org.chromium.components.ip_protection_auth.IpProtectionByteArrayCallback
    public final void a(byte[] bArr) {
        IpProtectionByteArrayCallback b = b();
        if (b != null) {
            b.a(bArr);
        }
    }

    public final IpProtectionByteArrayCallback b() {
        boolean remove;
        synchronized (this.b.a) {
            remove = this.b.b.remove(this.a);
        }
        if (!remove) {
            Log.w("cr_IppAuthClient", "callback already used");
            return null;
        }
        return this.a;
    }

    @Override // org.chromium.components.ip_protection_auth.IpProtectionByteArrayCallback
    public final void onError(int i) {
        IpProtectionByteArrayCallback b = b();
        if (b != null) {
            b.onError(i);
        }
    }
}
