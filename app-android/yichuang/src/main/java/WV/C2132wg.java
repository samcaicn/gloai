package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2132wg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArr = null;
        int[] iArr2 = null;
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) AbstractC2112wM.f(parcel, readInt, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    z = AbstractC2112wM.m(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    z2 = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 4:
                    iArr = AbstractC2112wM.d(parcel, readInt);
                    break;
                case 5:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 6:
                    iArr2 = AbstractC2112wM.d(parcel, readInt);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, z, z2, iArr, i, iArr2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ConnectionTelemetryConfiguration[i];
    }
}
