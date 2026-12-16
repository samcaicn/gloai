package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.vision.barcode.Barcode;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0188Hg implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r9v2, types: [com.google.android.gms.vision.barcode.Barcode$ContactInfo, java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        Barcode.PersonName personName = null;
        String str = null;
        String str2 = null;
        Barcode.Phone[] phoneArr = null;
        Barcode.Email[] emailArr = null;
        String[] strArr = null;
        Barcode.Address[] addressArr = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    personName = (Barcode.PersonName) AbstractC2112wM.f(parcel, readInt, Barcode.PersonName.CREATOR);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 4:
                    str2 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 5:
                    phoneArr = (Barcode.Phone[]) AbstractC2112wM.i(parcel, readInt, Barcode.Phone.CREATOR);
                    break;
                case 6:
                    emailArr = (Barcode.Email[]) AbstractC2112wM.i(parcel, readInt, Barcode.Email.CREATOR);
                    break;
                case 7:
                    strArr = AbstractC2112wM.h(parcel, readInt);
                    break;
                case 8:
                    addressArr = (Barcode.Address[]) AbstractC2112wM.i(parcel, readInt, Barcode.Address.CREATOR);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = personName;
        abstractSafeParcelable.b = str;
        abstractSafeParcelable.c = str2;
        abstractSafeParcelable.d = phoneArr;
        abstractSafeParcelable.e = emailArr;
        abstractSafeParcelable.f = strArr;
        abstractSafeParcelable.g = addressArr;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new Barcode.ContactInfo[i];
    }
}
