package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.MethodInvocation;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oD, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1592oD implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        long j = 0;
        long j2 = 0;
        String str = null;
        String str2 = null;
        int i5 = -1;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 2:
                    i2 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    i3 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 4:
                    j = AbstractC2112wM.q(parcel, readInt);
                    break;
                case 5:
                    j2 = AbstractC2112wM.q(parcel, readInt);
                    break;
                case 6:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 7:
                    str2 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 8:
                    i4 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 9:
                    i5 = AbstractC2112wM.p(parcel, readInt);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new MethodInvocation(i, i2, i3, j, j2, str, str2, i4, i5);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new MethodInvocation[i];
    }
}
