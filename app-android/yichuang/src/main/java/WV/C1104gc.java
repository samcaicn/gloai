package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.vision.barcode.Barcode;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1104gc implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable, com.google.android.gms.vision.barcode.Barcode$CalendarDateTime] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        String str = null;
        int i6 = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    i6 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 4:
                    i2 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 5:
                    i3 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 6:
                    i4 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 7:
                    i5 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 8:
                    z = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 9:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = i;
        abstractSafeParcelable.b = i6;
        abstractSafeParcelable.c = i2;
        abstractSafeParcelable.d = i3;
        abstractSafeParcelable.e = i4;
        abstractSafeParcelable.f = i5;
        abstractSafeParcelable.g = z;
        abstractSafeParcelable.h = str;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new Barcode.CalendarDateTime[i];
    }
}
