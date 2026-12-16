package WV;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.play.core.integrity.StandardIntegrityException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VQ extends AbstractBinderC0597Xa implements InterfaceC0227It {
    public final C2183xT a;
    public final /* synthetic */ XQ b;
    public final /* synthetic */ int c;
    public final GA d;
    public final /* synthetic */ XQ e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VQ(XQ xq, C2183xT c2183xT, byte b) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = xq;
        this.a = c2183xT;
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        Parcelable.Creator creator = Bundle.CREATOR;
        if (i != 2) {
            if (i != 3) {
                C2183xT c2183xT = this.a;
                XQ xq = this.b;
                if (i != 4) {
                    if (i != 5) {
                        return false;
                    }
                    AbstractBinderC0597Xa.K(parcel);
                    xq.e.d(c2183xT);
                    return true;
                }
                AbstractBinderC0597Xa.K(parcel);
                xq.e.d(c2183xT);
                return true;
            }
            Bundle bundle = (Bundle) AbstractC0367Oe.a(parcel, creator);
            AbstractBinderC0597Xa.K(parcel);
            s(bundle);
            return true;
        }
        Bundle bundle2 = (Bundle) AbstractC0367Oe.a(parcel, creator);
        AbstractBinderC0597Xa.K(parcel);
        b(bundle2);
        return true;
    }

    public final void L(Bundle bundle) {
        this.b.e.d(this.a);
    }

    public final void M(Bundle bundle) {
        this.b.e.d(this.a);
    }

    @Override // WV.InterfaceC0227It
    public void b(Bundle bundle) {
        switch (this.c) {
            case 1:
                M(bundle);
                this.d.b("onWarmUpExpressIntegrityToken", new Object[0]);
                this.e.d.getClass();
                int i = bundle.getInt("error");
                StandardIntegrityException standardIntegrityException = null;
                if (i != 0) {
                    standardIntegrityException = new StandardIntegrityException(i, null);
                }
                C2183xT c2183xT = this.a;
                if (standardIntegrityException != null) {
                    c2183xT.c(standardIntegrityException);
                    return;
                } else {
                    c2183xT.a.n(Long.valueOf(bundle.getLong("warm.up.sid")));
                    return;
                }
            default:
                M(bundle);
                return;
        }
    }

    @Override // WV.InterfaceC0227It
    public void s(Bundle bundle) {
        switch (this.c) {
            case 0:
                L(bundle);
                this.d.b("onRequestExpressIntegrityToken", new Object[0]);
                this.e.d.getClass();
                int i = bundle.getInt("error");
                StandardIntegrityException standardIntegrityException = null;
                if (i != 0) {
                    standardIntegrityException = new StandardIntegrityException(i, null);
                }
                C2183xT c2183xT = this.a;
                if (standardIntegrityException != null) {
                    c2183xT.c(standardIntegrityException);
                    return;
                }
                bundle.getLong("request.token.sid");
                Process.myUid();
                Process.myPid();
                String string = bundle.getString("token");
                if (string != null) {
                    c2183xT.a.n(new C0705aR(string));
                    return;
                }
                throw new NullPointerException("Null token");
            default:
                L(bundle);
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VQ(XQ xq, C2183xT c2183xT, int i) {
        this(xq, c2183xT, (byte) 0);
        this.c = i;
        switch (i) {
            case 1:
                this.e = xq;
                this(xq, c2183xT, (byte) 0);
                this.d = new GA("OnWarmUpIntegrityTokenCallback");
                return;
            default:
                this.e = xq;
                this.d = new GA("OnRequestIntegrityTokenCallback");
                return;
        }
    }
}
