package WV;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Parcel;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC1308jn extends Binder implements InterfaceC0985en {
    public final /* synthetic */ int a;
    public C2183xT b;
    public String c;

    public BinderC1308jn() {
        this.a = 1;
        this.c = "com.google.android.gms.fido.fido2.api.ICredentialListCallback";
    }

    @Override // WV.InterfaceC0985en
    public final void a(C2183xT c2183xT) {
        switch (this.a) {
            case 0:
                this.b = c2183xT;
                return;
            default:
                this.b = c2183xT;
                return;
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Status status;
        Status status2;
        switch (this.a) {
            case 0:
                if (i != 1) {
                    return false;
                }
                parcel.enforceInterface(this.c);
                PendingIntent pendingIntent = null;
                if (parcel.readInt() != 0) {
                    status = (Status) Status.CREATOR.createFromParcel(parcel);
                } else {
                    status = null;
                }
                if (parcel.readInt() != 0) {
                    pendingIntent = (PendingIntent) PendingIntent.CREATOR.createFromParcel(parcel);
                }
                if (status.S()) {
                    this.b.b(pendingIntent);
                } else {
                    this.b.a(new ApiException(status));
                }
                parcel2.writeNoException();
                return true;
            default:
                parcel.enforceInterface(this.c);
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    if (parcel.readInt() != 0) {
                        status2 = (Status) Status.CREATOR.createFromParcel(parcel);
                    } else {
                        status2 = null;
                    }
                    this.b.a(new ApiException(status2));
                } else {
                    try {
                        this.b.b(AbstractC0727an.f(parcel));
                    } catch (IllegalArgumentException e) {
                        this.b.a(e);
                    }
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public BinderC1308jn(String str) {
        this.a = 0;
        this.c = str;
    }
}
