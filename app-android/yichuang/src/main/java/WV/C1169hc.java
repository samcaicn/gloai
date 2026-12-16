package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.vision.barcode.Barcode;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1169hc implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r9v2, types: [com.google.android.gms.vision.barcode.Barcode$CalendarEvent, java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Barcode.CalendarDateTime calendarDateTime = null;
        Barcode.CalendarDateTime calendarDateTime2 = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    str2 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 4:
                    str3 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 5:
                    str4 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 6:
                    str5 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 7:
                    calendarDateTime = (Barcode.CalendarDateTime) AbstractC2112wM.f(parcel, readInt, Barcode.CalendarDateTime.CREATOR);
                    break;
                case 8:
                    calendarDateTime2 = (Barcode.CalendarDateTime) AbstractC2112wM.f(parcel, readInt, Barcode.CalendarDateTime.CREATOR);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = str;
        abstractSafeParcelable.b = str2;
        abstractSafeParcelable.c = str3;
        abstractSafeParcelable.d = str4;
        abstractSafeParcelable.e = str5;
        abstractSafeParcelable.f = calendarDateTime;
        abstractSafeParcelable.g = calendarDateTime2;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new Barcode.CalendarEvent[i];
    }
}
