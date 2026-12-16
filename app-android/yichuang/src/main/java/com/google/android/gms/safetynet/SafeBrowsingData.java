package com.google.android.gms.safetynet;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class SafeBrowsingData extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.k(parcel, 2, this.a);
        AbstractC2176xM.j(parcel, 3, this.b, i);
        AbstractC2176xM.j(parcel, 4, this.c, i);
        AbstractC2176xM.f(parcel, 5, 8);
        parcel.writeLong(this.d);
        AbstractC2176xM.d(parcel, 6, this.e);
        AbstractC2176xM.b(parcel, a);
        this.c = null;
    }
}
