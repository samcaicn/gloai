package WV;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.signin.internal.SignInResponse;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1732qP implements Runnable {
    public final /* synthetic */ SignInResponse a;
    public final /* synthetic */ BinderC1795rP b;

    public RunnableC1732qP(BinderC1795rP binderC1795rP, SignInResponse signInResponse) {
        this.a = signInResponse;
        this.b = binderC1795rP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        BinderC1795rP binderC1795rP = this.b;
        binderC1795rP.getClass();
        SignInResponse signInResponse = this.a;
        ConnectionResult connectionResult = signInResponse.b;
        if (connectionResult.b == 0) {
            ResolveAccountResponse resolveAccountResponse = signInResponse.c;
            ConnectionResult connectionResult2 = resolveAccountResponse.c;
            if (connectionResult2.b == 0) {
                C0990es c0990es = binderC1795rP.g;
                InterfaceC0862ct S = resolveAccountResponse.S();
                c0990es.getClass();
                if (S != null && (set = binderC1795rP.d) != null) {
                    c0990es.c = S;
                    c0990es.d = set;
                    if (c0990es.e) {
                        ((com.google.android.gms.common.internal.a) c0990es.a).k(S, set);
                    }
                } else {
                    Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                    c0990es.b(new ConnectionResult(4));
                }
            } else {
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(connectionResult2)), new Exception());
                binderC1795rP.g.b(connectionResult2);
                binderC1795rP.f.f();
                return;
            }
        } else {
            binderC1795rP.g.b(connectionResult);
        }
        binderC1795rP.f.f();
    }
}
