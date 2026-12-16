package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.internal.LocationRequestInternal;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0674Zz implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        LocationRequest locationRequest = null;
        ArrayList arrayList = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        long j = Long.MAX_VALUE;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i != 1) {
                if (i != 5) {
                    if (i != 8) {
                        if (i != 9) {
                            switch (i) {
                                case 11:
                                    z3 = AbstractC2112wM.m(parcel, readInt);
                                    break;
                                case 12:
                                    z4 = AbstractC2112wM.m(parcel, readInt);
                                    break;
                                case 13:
                                    AbstractC2112wM.g(parcel, readInt);
                                    break;
                                case 14:
                                    j = AbstractC2112wM.q(parcel, readInt);
                                    break;
                                default:
                                    AbstractC2112wM.s(parcel, readInt);
                                    break;
                            }
                        } else {
                            z2 = AbstractC2112wM.m(parcel, readInt);
                        }
                    } else {
                        z = AbstractC2112wM.m(parcel, readInt);
                    }
                } else {
                    arrayList = AbstractC2112wM.j(parcel, readInt, ClientIdentity.CREATOR);
                }
            } else {
                locationRequest = (LocationRequest) AbstractC2112wM.f(parcel, readInt, LocationRequest.CREATOR);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new LocationRequestInternal(locationRequest, arrayList, z, z2, z3, z4, j);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LocationRequestInternal[i];
    }
}
