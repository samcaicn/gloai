package WV;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EM extends AbstractBinderC0597Xa {
    public final /* synthetic */ C2183xT a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EM(C2183xT c2183xT) {
        super("com.google.android.gms.safetynet.internal.ISafetyNetCallbacks");
        this.a = c2183xT;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [WV.xL, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [WV.CM, WV.BL, java.lang.Object] */
    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = false;
                    if (i != 4) {
                        if (i != 6) {
                            if (i != 8) {
                                if (i != 10) {
                                    if (i != 11) {
                                        if (i != 15) {
                                            if (i != 16) {
                                                return false;
                                            }
                                            parcel.readString();
                                            parcel.readInt();
                                            AbstractBinderC0597Xa.K(parcel);
                                            throw new UnsupportedOperationException();
                                        }
                                        AbstractBinderC0597Xa.K(parcel);
                                        throw new UnsupportedOperationException();
                                    }
                                    AbstractBinderC0597Xa.K(parcel);
                                    throw new UnsupportedOperationException();
                                }
                                parcel.readInt();
                                AbstractBinderC0597Xa.K(parcel);
                                throw new UnsupportedOperationException();
                            }
                            AbstractBinderC0597Xa.K(parcel);
                            throw new UnsupportedOperationException();
                        }
                        AbstractBinderC0597Xa.K(parcel);
                        throw new UnsupportedOperationException();
                    }
                    Status status = (Status) AbstractC0367Oe.a(parcel, Status.CREATOR);
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    AbstractBinderC0597Xa.K(parcel);
                    ?? obj = new Object();
                    obj.a = status;
                    obj.b = z;
                    ?? obj2 = new Object();
                    obj2.a = obj;
                    IT.a(status, obj2, this.a);
                    return true;
                }
                AbstractBinderC0597Xa.K(parcel);
                throw new UnsupportedOperationException();
            }
            parcel.readString();
            AbstractBinderC0597Xa.K(parcel);
            throw new UnsupportedOperationException();
        }
        AbstractBinderC0597Xa.K(parcel);
        throw new UnsupportedOperationException();
    }
}
