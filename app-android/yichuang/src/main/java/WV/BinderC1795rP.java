package WV;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.signin.internal.SignInRequest;
import com.google.android.gms.signin.internal.SignInResponse;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC1795rP extends AbstractBinderC0597Xa implements InterfaceC0536Ur, InterfaceC0562Vr {
    public final Context a;
    public final HandlerC0710aW b;
    public final C1476mP c;
    public final Set d;
    public final C0264Ke e;
    public C1604oP f;
    public C0990es g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1795rP(Context context, HandlerC0710aW handlerC0710aW, C0264Ke c0264Ke) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
        C1476mP c1476mP = AbstractC1540nP.a;
        this.a = context;
        this.b = handlerC0710aW;
        this.e = c0264Ke;
        this.d = c0264Ke.a;
        this.c = c1476mP;
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                AbstractBinderC0597Xa.K(parcel);
                break;
            case 4:
                AbstractBinderC0597Xa.K(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                AbstractBinderC0597Xa.K(parcel);
                break;
            case 7:
                AbstractBinderC0597Xa.K(parcel);
                break;
            case 8:
                SignInResponse signInResponse = (SignInResponse) AbstractC0367Oe.a(parcel, SignInResponse.CREATOR);
                AbstractBinderC0597Xa.K(parcel);
                this.b.post(new RunnableC1732qP(this, signInResponse));
                break;
            case 9:
                AbstractBinderC0597Xa.K(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // WV.InterfaceC0562Vr
    public final void n(ConnectionResult connectionResult) {
        this.g.b(connectionResult);
    }

    @Override // WV.InterfaceC0536Ur
    public final void t(int i) {
        C0990es c0990es = this.g;
        C0797bs c0797bs = (C0797bs) c0990es.f.j.get(c0990es.b);
        if (c0797bs != null) {
            if (c0797bs.i) {
                c0797bs.k(new ConnectionResult(17));
            } else {
                c0797bs.t(i);
            }
        }
    }

    @Override // WV.InterfaceC0536Ur
    public final void w() {
        C1604oP c1604oP = this.f;
        c1604oP.getClass();
        try {
            ResolveAccountRequest v = c1604oP.v();
            InterfaceC0539Uu interfaceC0539Uu = (InterfaceC0539Uu) c1604oP.m();
            SignInRequest signInRequest = new SignInRequest(1, v);
            C0487Su c0487Su = (C0487Su) interfaceC0539Uu;
            Parcel n = c0487Su.n();
            AbstractC0367Oe.b(n, signInRequest);
            AbstractC0367Oe.c(n, this);
            c0487Su.w(n, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.b.post(new RunnableC1732qP(this, new SignInResponse(1, new ConnectionResult(8, null), null)));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }
}
