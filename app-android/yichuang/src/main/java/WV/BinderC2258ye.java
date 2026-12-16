package WV;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ye, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC2258ye extends AbstractBinderC0597Xa implements InterfaceC1121gt {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC2258ye(int i, Object obj) {
        super("com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks");
        this.a = i;
        this.b = obj;
    }

    @Override // WV.InterfaceC1121gt
    public void D(Status status) {
        switch (this.a) {
            case 0:
                ((C2183xT) this.b).b(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                Status status = (Status) AbstractC0367Oe.a(parcel, Status.CREATOR);
                AbstractBinderC0597Xa.K(parcel);
                v(status);
                return true;
            case 2:
                AbstractBinderC0597Xa.K(parcel);
                throw new UnsupportedOperationException();
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                parcel.readLong();
                AbstractBinderC0597Xa.K(parcel);
                throw new UnsupportedOperationException();
            case 4:
                AbstractBinderC0597Xa.K(parcel);
                throw new UnsupportedOperationException();
            case 5:
                parcel.readLong();
                AbstractBinderC0597Xa.K(parcel);
                throw new UnsupportedOperationException();
            case 6:
                AbstractBinderC0597Xa.K(parcel);
                throw new UnsupportedOperationException();
            case 7:
                AbstractBinderC0597Xa.K(parcel);
                throw new UnsupportedOperationException();
            case 8:
                Status status2 = (Status) AbstractC0367Oe.a(parcel, Status.CREATOR);
                AbstractBinderC0597Xa.K(parcel);
                D(status2);
                return true;
            default:
                return false;
        }
    }

    @Override // WV.InterfaceC1121gt
    public void v(Status status) {
        switch (this.a) {
            case 1:
                ((C2322ze) this.b).d(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
