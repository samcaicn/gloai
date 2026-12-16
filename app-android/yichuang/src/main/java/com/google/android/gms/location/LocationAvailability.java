package com.google.android.gms.location;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int a;

    public LocationAvailability(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationAvailability) || this.a != ((LocationAvailability) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        boolean z;
        if (this.a < 1000) {
            z = true;
        } else {
            z = false;
        }
        return "LocationAvailability[" + z + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 4, 4);
        int i3 = this.a;
        parcel.writeInt(i3);
        if (i3 < 1000) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        AbstractC2176xM.f(parcel, 6, 4);
        parcel.writeInt(i2);
        AbstractC2176xM.b(parcel, a);
    }
}
