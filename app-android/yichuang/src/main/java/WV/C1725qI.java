package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.clearcut.internal.PlayLoggerContext;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1725qI implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        boolean z3 = true;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 4:
                    i2 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 5:
                    str2 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 6:
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
                case 7:
                    z3 = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 8:
                    str3 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 9:
                    z = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 10:
                    i3 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 11:
                    int r = AbstractC2112wM.r(parcel, readInt);
                    if (r == 0) {
                        num = null;
                        break;
                    } else if (r == 4) {
                        num = Integer.valueOf(parcel.readInt());
                        break;
                    } else {
                        throw new SafeParcelReader$ParseException("Expected size 4 got " + r + " (0x" + Integer.toHexString(r) + ")", parcel);
                    }
                case 12:
                    z2 = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 13:
                    i4 = AbstractC2112wM.p(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new PlayLoggerContext(str, i, i2, str2, z3, str3, z, i3, num, z2, i4);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new PlayLoggerContext[i];
    }
}
