package com.google.android.gms.safebrowsing.internal;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class SafeBrowsingRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final String a;
    public final List b;
    public final int c;

    public SafeBrowsingRequest(String str, List list, int i) {
        this.a = str;
        this.b = list;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.k(parcel, 2, this.a);
        AbstractC2176xM.i(parcel, this.b);
        AbstractC2176xM.f(parcel, 4, 4);
        parcel.writeInt(this.c);
        AbstractC2176xM.b(parcel, a);
    }
}
