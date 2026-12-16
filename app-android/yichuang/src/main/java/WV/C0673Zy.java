package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.vision.text.internal.client.BoundingBoxParcel;
import com.google.android.gms.vision.text.internal.client.LineBoxParcel;
import com.google.android.gms.vision.text.internal.client.WordBoxParcel;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0673Zy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        WordBoxParcel[] wordBoxParcelArr = null;
        BoundingBoxParcel boundingBoxParcel = null;
        BoundingBoxParcel boundingBoxParcel2 = null;
        BoundingBoxParcel boundingBoxParcel3 = null;
        String str = null;
        String str2 = null;
        float f = 0.0f;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    wordBoxParcelArr = (WordBoxParcel[]) AbstractC2112wM.i(parcel, readInt, WordBoxParcel.CREATOR);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    boundingBoxParcel = (BoundingBoxParcel) AbstractC2112wM.f(parcel, readInt, BoundingBoxParcel.CREATOR);
                    break;
                case 4:
                    boundingBoxParcel2 = (BoundingBoxParcel) AbstractC2112wM.f(parcel, readInt, BoundingBoxParcel.CREATOR);
                    break;
                case 5:
                    boundingBoxParcel3 = (BoundingBoxParcel) AbstractC2112wM.f(parcel, readInt, BoundingBoxParcel.CREATOR);
                    break;
                case 6:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 7:
                    f = AbstractC2112wM.n(parcel, readInt);
                    break;
                case 8:
                    str2 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 9:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 10:
                    z = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 11:
                    i2 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 12:
                    i3 = AbstractC2112wM.p(parcel, readInt);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new LineBoxParcel(wordBoxParcelArr, boundingBoxParcel, boundingBoxParcel2, boundingBoxParcel3, str, f, str2, i, z, i2, i3);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LineBoxParcel[i];
    }
}
