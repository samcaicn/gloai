package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.vision.barcode.Barcode;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1944tk implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.vision.barcode.Barcode$DriverLicense, java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String g;
        int t = AbstractC2112wM.t(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (readInt & 65535) {
                case 2:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    str3 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 4:
                    str4 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 5:
                    str5 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 6:
                    str6 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 7:
                    str7 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 8:
                    str8 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 9:
                    str9 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 10:
                    str10 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 11:
                    str11 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 12:
                    str12 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 13:
                    str13 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 14:
                    str14 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 15:
                    g = AbstractC2112wM.g(parcel, readInt);
                    continue;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
            g = str2;
            str2 = g;
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = str;
        abstractSafeParcelable.b = str3;
        abstractSafeParcelable.c = str4;
        abstractSafeParcelable.d = str5;
        abstractSafeParcelable.e = str6;
        abstractSafeParcelable.f = str7;
        abstractSafeParcelable.g = str8;
        abstractSafeParcelable.h = str9;
        abstractSafeParcelable.i = str10;
        abstractSafeParcelable.j = str11;
        abstractSafeParcelable.k = str12;
        abstractSafeParcelable.l = str13;
        abstractSafeParcelable.m = str14;
        abstractSafeParcelable.n = str2;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new Barcode.DriverLicense[i];
    }
}
