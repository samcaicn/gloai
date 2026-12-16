package com.google.android.gms.common;

import WV.AbstractC2176xM;
import WV.C1017fG;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final String a;
    public final int b;
    public final long c;

    public Feature(long j, String str) {
        this.a = str;
        this.c = j;
        this.b = -1;
    }

    public final long S() {
        long j = this.c;
        if (j == -1) {
            return this.b;
        }
        return j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            String str = this.a;
            if (((str != null && str.equals(feature.a)) || (str == null && feature.a == null)) && S() == feature.S()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(S())});
    }

    public final String toString() {
        C1017fG c1017fG = new C1017fG(this);
        c1017fG.a(this.a, "name");
        c1017fG.a(Long.valueOf(S()), "version");
        return c1017fG.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.k(parcel, 1, this.a);
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.b);
        long S = S();
        AbstractC2176xM.f(parcel, 3, 8);
        parcel.writeLong(S);
        AbstractC2176xM.b(parcel, a);
    }

    public Feature(String str, int i, long j) {
        this.a = str;
        this.b = i;
        this.c = j;
    }
}
