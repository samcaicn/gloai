package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.usagereporting.UsageReportingOptInOptions;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1484mX implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        ArrayList<String> arrayList = null;
        String str = null;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    z = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 4:
                    int r = AbstractC2112wM.r(parcel, readInt);
                    int dataPosition = parcel.dataPosition();
                    if (r == 0) {
                        arrayList = null;
                        break;
                    } else {
                        arrayList = parcel.createStringArrayList();
                        parcel.setDataPosition(dataPosition + r);
                        break;
                    }
                case 5:
                    i2 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 6:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 7:
                    z2 = AbstractC2112wM.m(parcel, readInt);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new UsageReportingOptInOptions(i, z, arrayList, i2, str, z2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new UsageReportingOptInOptions[i];
    }
}
