package com.google.android.gms.phenotype;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class GenericDimension extends AbstractSafeParcelable implements Comparable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int a;
    public final int b;

    public GenericDimension(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        GenericDimension genericDimension = (GenericDimension) obj;
        int i = genericDimension.a;
        int i2 = this.a;
        if (i2 >= i) {
            if (i2 <= i) {
                int i3 = this.b;
                int i4 = genericDimension.b;
                if (i3 < i4) {
                    return -1;
                }
                if (i3 > i4) {
                    return 1;
                }
                return 0;
            }
            return 1;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        GenericDimension genericDimension;
        int i;
        int i2;
        int i3;
        int i4;
        if ((obj instanceof GenericDimension) && (i2 = this.a) >= (i = (genericDimension = (GenericDimension) obj).a) && i2 <= i && (i3 = this.b) >= (i4 = genericDimension.b) && i3 <= i4) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return "GenericDimension(" + this.a + ", " + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 1, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.b);
        AbstractC2176xM.b(parcel, a);
    }
}
