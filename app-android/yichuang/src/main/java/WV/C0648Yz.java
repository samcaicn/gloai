package WV;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.libs.identity.ClientIdentity;
import com.google.android.gms.location.LocationRequest;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0648Yz implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        WorkSource workSource = new WorkSource();
        int i = 102;
        long j = 3600000;
        long j2 = 600000;
        long j3 = 0;
        long j4 = Long.MAX_VALUE;
        long j5 = Long.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        float f = 0.0f;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        long j6 = -1;
        ClientIdentity clientIdentity = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 2:
                    j = AbstractC2112wM.q(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    j2 = AbstractC2112wM.q(parcel, readInt);
                    break;
                case 4:
                case 14:
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
                case 5:
                    j4 = AbstractC2112wM.q(parcel, readInt);
                    break;
                case 6:
                    i2 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 7:
                    f = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 8:
                    j3 = AbstractC2112wM.q(parcel, readInt);
                    break;
                case 9:
                    z = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 10:
                    j5 = AbstractC2112wM.q(parcel, readInt);
                    break;
                case 11:
                    j6 = AbstractC2112wM.q(parcel, readInt);
                    break;
                case 12:
                    i3 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 13:
                    i4 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 15:
                    z2 = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 16:
                    workSource = (WorkSource) AbstractC2112wM.f(parcel, readInt, WorkSource.CREATOR);
                    break;
                case 17:
                    clientIdentity = (ClientIdentity) AbstractC2112wM.f(parcel, readInt, ClientIdentity.CREATOR);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new LocationRequest(i, j, j2, j3, j4, j5, i2, f, z, j6, i3, i4, z2, workSource, clientIdentity);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LocationRequest[i];
    }
}
