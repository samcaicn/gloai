package com.google.android.gms.safebrowsing;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SafeBrowsingResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int a;
    public final int b;
    public final int[] c;

    public SafeBrowsingResponse(int i, int i2, int[] iArr) {
        this.b = i2;
        this.a = i;
        this.c = iArr;
    }

    public final String toString() {
        return "SafeBrowsingResponse{threatType=" + this.b + ", status=" + this.a + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(this.b);
        AbstractC2176xM.h(parcel, 4, this.c);
        AbstractC2176xM.b(parcel, a);
    }
}
