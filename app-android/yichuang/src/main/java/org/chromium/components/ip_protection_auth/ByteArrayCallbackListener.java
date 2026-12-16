package org.chromium.components.ip_protection_auth;

import J.N;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ByteArrayCallbackListener implements IpProtectionByteArrayCallback {
    public long a;

    public ByteArrayCallbackListener(long j) {
        this.a = j;
    }

    @Override // org.chromium.components.ip_protection_auth.IpProtectionByteArrayCallback
    public final void a(byte[] bArr) {
        long j = this.a;
        if (j != 0) {
            N.VJO(48, j, bArr);
            this.a = 0L;
            return;
        }
        throw new IllegalStateException("callback already used");
    }

    @Override // org.chromium.components.ip_protection_auth.IpProtectionByteArrayCallback
    public final void onError(int i) {
        long j = this.a;
        if (j != 0) {
            N.VIJ(5, i, j);
            this.a = 0L;
            return;
        }
        throw new IllegalStateException("callback already used");
    }
}
