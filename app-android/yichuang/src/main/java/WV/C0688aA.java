package WV;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.internal.LocationRequestInternal;
import com.google.android.gms.location.internal.LocationRequestUpdateData;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0688aA implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 1;
        LocationRequestInternal locationRequestInternal = null;
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinder3 = null;
        String str = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 2:
                    locationRequestInternal = (LocationRequestInternal) AbstractC2112wM.f(parcel, readInt, LocationRequestInternal.CREATOR);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    iBinder = AbstractC2112wM.o(parcel, readInt);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) AbstractC2112wM.f(parcel, readInt, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinder2 = AbstractC2112wM.o(parcel, readInt);
                    break;
                case 6:
                    iBinder3 = AbstractC2112wM.o(parcel, readInt);
                    break;
                case 7:
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
                case 8:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new LocationRequestUpdateData(i, locationRequestInternal, iBinder, iBinder2, pendingIntent, iBinder3, str);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LocationRequestUpdateData[i];
    }
}
