package WV;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.vision.barcode.Barcode;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.da, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0908da implements Parcelable.Creator {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0030. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable, com.google.android.gms.vision.barcode.Barcode] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Barcode.WiFi wiFi;
        Barcode.ContactInfo contactInfo;
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        Barcode.ContactInfo contactInfo2 = null;
        String str = null;
        Point[] pointArr = null;
        Barcode.Email email = null;
        Barcode.Phone phone = null;
        Barcode.Sms sms = null;
        Barcode.WiFi wiFi2 = null;
        byte[] bArr = null;
        Barcode.DriverLicense driverLicense = null;
        Barcode.GeoPoint geoPoint = null;
        Barcode.CalendarEvent calendarEvent = null;
        Barcode.UrlBookmark urlBookmark = null;
        double d = 0.0d;
        int i2 = 0;
        boolean z = false;
        String str2 = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (readInt & 65535) {
                case 2:
                    wiFi = wiFi2;
                    i = AbstractC2112wM.p(parcel, readInt);
                    contactInfo = contactInfo2;
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    wiFi = wiFi2;
                    str2 = AbstractC2112wM.g(parcel, readInt);
                    contactInfo = contactInfo2;
                    break;
                case 4:
                    wiFi = wiFi2;
                    str = AbstractC2112wM.g(parcel, readInt);
                    contactInfo = contactInfo2;
                    break;
                case 5:
                    wiFi = wiFi2;
                    i2 = AbstractC2112wM.p(parcel, readInt);
                    contactInfo = contactInfo2;
                    break;
                case 6:
                    wiFi = wiFi2;
                    pointArr = (Point[]) AbstractC2112wM.i(parcel, readInt, Point.CREATOR);
                    contactInfo = contactInfo2;
                    break;
                case 7:
                    wiFi = wiFi2;
                    email = (Barcode.Email) AbstractC2112wM.f(parcel, readInt, Barcode.Email.CREATOR);
                    contactInfo = contactInfo2;
                    break;
                case 8:
                    wiFi = wiFi2;
                    phone = (Barcode.Phone) AbstractC2112wM.f(parcel, readInt, Barcode.Phone.CREATOR);
                    contactInfo = contactInfo2;
                    break;
                case 9:
                    wiFi = wiFi2;
                    sms = (Barcode.Sms) AbstractC2112wM.f(parcel, readInt, Barcode.Sms.CREATOR);
                    contactInfo = contactInfo2;
                    break;
                case 10:
                    wiFi2 = (Barcode.WiFi) AbstractC2112wM.f(parcel, readInt, Barcode.WiFi.CREATOR);
                    wiFi = wiFi2;
                    contactInfo = contactInfo2;
                    break;
                case 11:
                    wiFi = wiFi2;
                    urlBookmark = (Barcode.UrlBookmark) AbstractC2112wM.f(parcel, readInt, Barcode.UrlBookmark.CREATOR);
                    contactInfo = contactInfo2;
                    break;
                case 12:
                    wiFi = wiFi2;
                    geoPoint = (Barcode.GeoPoint) AbstractC2112wM.f(parcel, readInt, Barcode.GeoPoint.CREATOR);
                    contactInfo = contactInfo2;
                    break;
                case 13:
                    wiFi = wiFi2;
                    calendarEvent = (Barcode.CalendarEvent) AbstractC2112wM.f(parcel, readInt, Barcode.CalendarEvent.CREATOR);
                    contactInfo = contactInfo2;
                    break;
                case 14:
                    wiFi = wiFi2;
                    contactInfo = (Barcode.ContactInfo) AbstractC2112wM.f(parcel, readInt, Barcode.ContactInfo.CREATOR);
                    break;
                case 15:
                    wiFi = wiFi2;
                    driverLicense = (Barcode.DriverLicense) AbstractC2112wM.f(parcel, readInt, Barcode.DriverLicense.CREATOR);
                    contactInfo = contactInfo2;
                    break;
                case 16:
                    wiFi = wiFi2;
                    bArr = AbstractC2112wM.b(parcel, readInt);
                    contactInfo = contactInfo2;
                    break;
                case 17:
                    z = AbstractC2112wM.m(parcel, readInt);
                    wiFi = wiFi2;
                    contactInfo = contactInfo2;
                    break;
                case 18:
                    AbstractC2112wM.l(parcel, readInt, 8);
                    wiFi = wiFi2;
                    d = parcel.readDouble();
                    contactInfo = contactInfo2;
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    wiFi = wiFi2;
                    contactInfo = contactInfo2;
                    break;
            }
            contactInfo2 = contactInfo;
            wiFi2 = wiFi;
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = i;
        abstractSafeParcelable.b = str2;
        abstractSafeParcelable.o = bArr;
        abstractSafeParcelable.c = str;
        abstractSafeParcelable.d = i2;
        abstractSafeParcelable.e = pointArr;
        abstractSafeParcelable.p = z;
        abstractSafeParcelable.q = d;
        abstractSafeParcelable.f = email;
        abstractSafeParcelable.g = phone;
        abstractSafeParcelable.h = sms;
        abstractSafeParcelable.i = wiFi2;
        abstractSafeParcelable.j = urlBookmark;
        abstractSafeParcelable.k = geoPoint;
        abstractSafeParcelable.l = calendarEvent;
        abstractSafeParcelable.m = contactInfo2;
        abstractSafeParcelable.n = driverLicense;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new Barcode[i];
    }
}
