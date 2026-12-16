package WV;

import android.os.Binder;
import android.os.Parcel;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0921dn extends Binder implements InterfaceC0985en {
    public C2183xT a;

    @Override // WV.InterfaceC0985en
    public final void a(C2183xT c2183xT) {
        this.a = c2183xT;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Status status;
        parcel.enforceInterface("com.google.android.gms.fido.fido2.api.IBooleanCallback");
        boolean z = false;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            if (parcel.readInt() != 0) {
                status = (Status) Status.CREATOR.createFromParcel(parcel);
            } else {
                status = null;
            }
            this.a.a(new ApiException(status));
        } else {
            C2183xT c2183xT = this.a;
            if (parcel.readInt() != 0) {
                z = true;
            }
            c2183xT.b(Boolean.valueOf(z));
        }
        parcel2.writeNoException();
        return true;
    }
}
