package com.google.android.gms.vision.internal.client;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class FrameMetadataParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        int i2 = this.a;
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        AbstractC2176xM.f(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        AbstractC2176xM.f(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        AbstractC2176xM.f(parcel, 6, 4);
        parcel.writeInt(i5);
        AbstractC2176xM.b(parcel, a);
    }
}
