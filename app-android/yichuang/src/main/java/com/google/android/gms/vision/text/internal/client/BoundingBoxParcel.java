package com.google.android.gms.vision.text.internal.client;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class BoundingBoxParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public BoundingBoxParcel(int i, int i2, int i3, int i4, float f) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(this.b);
        AbstractC2176xM.f(parcel, 4, 4);
        parcel.writeInt(this.c);
        AbstractC2176xM.f(parcel, 5, 4);
        parcel.writeInt(this.d);
        AbstractC2176xM.f(parcel, 6, 4);
        parcel.writeFloat(this.e);
        AbstractC2176xM.b(parcel, a);
    }
}
