package WV;

import java.util.HashSet;
import org.chromium.components.ip_protection_auth.IpProtectionByteArrayCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1766qx {
    public final Object a = new Object();
    public final HashSet b = new HashSet();

    public final void a() {
        int i;
        IpProtectionByteArrayCallback[] ipProtectionByteArrayCallbackArr;
        synchronized (this.a) {
            ipProtectionByteArrayCallbackArr = (IpProtectionByteArrayCallback[]) this.b.toArray(new IpProtectionByteArrayCallback[0]);
            this.b.clear();
        }
        for (IpProtectionByteArrayCallback ipProtectionByteArrayCallback : ipProtectionByteArrayCallbackArr) {
            ipProtectionByteArrayCallback.onError(2);
        }
    }
}
