package org.chromium.components.ip_protection_auth;

import J.N;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BindCallbackListener implements IpProtectionAuthServiceCallback {
    public long a;

    public BindCallbackListener(long j) {
        this.a = j;
    }

    @Override // org.chromium.components.ip_protection_auth.IpProtectionAuthServiceCallback
    public final void a(IpProtectionAuthClient ipProtectionAuthClient) {
        long j = this.a;
        if (j != 0) {
            N.VJO(47, j, ipProtectionAuthClient);
            this.a = 0L;
            return;
        }
        throw new IllegalStateException("callback already used");
    }

    @Override // org.chromium.components.ip_protection_auth.IpProtectionAuthServiceCallback
    public final void b(String str) {
        long j = this.a;
        if (j != 0) {
            N.VJO(46, j, str);
            this.a = 0L;
            return;
        }
        throw new IllegalStateException("callback already used");
    }
}
