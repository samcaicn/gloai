package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.ContourParcel;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Fm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0142Fm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        int i2 = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = Float.MAX_VALUE;
        float f9 = Float.MAX_VALUE;
        float f10 = Float.MAX_VALUE;
        LandmarkParcel[] landmarkParcelArr = null;
        ContourParcel[] contourParcelArr = null;
        float f11 = -1.0f;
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
                    f = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 4:
                    f2 = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 5:
                    f3 = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 6:
                    f4 = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 7:
                    f8 = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 8:
                    f9 = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 9:
                    landmarkParcelArr = (LandmarkParcel[]) AbstractC2112wM.i(parcel, readInt, LandmarkParcel.CREATOR);
                    break;
                case 10:
                    f5 = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 11:
                    f6 = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 12:
                    f7 = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 13:
                    contourParcelArr = (ContourParcel[]) AbstractC2112wM.i(parcel, readInt, ContourParcel.CREATOR);
                    break;
                case 14:
                    f10 = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 15:
                    f11 = AbstractC2112wM.n(parcel, readInt);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new FaceParcel(i, i2, f, f2, f3, f4, f8, f9, f10, landmarkParcelArr, f5, f6, f7, contourParcelArr, f11);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new FaceParcel[i];
    }
}
