package WV;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1476mP extends AbstractC2156x2 {
    public final /* synthetic */ int a = 0;

    @Override // WV.AbstractC2156x2
    public final A2 a(Context context, Looper looper, C0264Ke c0264Ke, Object obj, InterfaceC0536Ur interfaceC0536Ur, InterfaceC0562Vr interfaceC0562Vr) {
        switch (this.a) {
            case 0:
                C1859sP c1859sP = c0264Ke.e;
                Integer num = c0264Ke.f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                if (c1859sP != null) {
                    bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                    bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                    bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                    bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                    bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                    bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                    bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                    bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                }
                return new C1604oP(context, looper, c0264Ke, bundle, interfaceC0536Ur, interfaceC0562Vr);
            default:
                obj.getClass();
                throw new ClassCastException();
        }
    }
}
