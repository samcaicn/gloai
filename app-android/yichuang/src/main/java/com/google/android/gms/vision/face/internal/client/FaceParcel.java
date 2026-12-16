package com.google.android.gms.vision.face.internal.client;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class FaceParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final LandmarkParcel[] j;
    public final float k;
    public final float l;
    public final float m;
    public final ContourParcel[] n;
    public final float o;

    public FaceParcel(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, LandmarkParcel[] landmarkParcelArr, float f8, float f9, float f10, ContourParcel[] contourParcelArr, float f11) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
        this.i = f7;
        this.j = landmarkParcelArr;
        this.k = f8;
        this.l = f9;
        this.m = f10;
        this.n = contourParcelArr;
        this.o = f11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 1, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.b);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeFloat(this.c);
        AbstractC2176xM.f(parcel, 4, 4);
        parcel.writeFloat(this.d);
        AbstractC2176xM.f(parcel, 5, 4);
        parcel.writeFloat(this.e);
        AbstractC2176xM.f(parcel, 6, 4);
        parcel.writeFloat(this.f);
        AbstractC2176xM.f(parcel, 7, 4);
        parcel.writeFloat(this.g);
        AbstractC2176xM.f(parcel, 8, 4);
        parcel.writeFloat(this.h);
        AbstractC2176xM.m(parcel, 9, this.j, i);
        AbstractC2176xM.f(parcel, 10, 4);
        parcel.writeFloat(this.k);
        AbstractC2176xM.f(parcel, 11, 4);
        parcel.writeFloat(this.l);
        AbstractC2176xM.f(parcel, 12, 4);
        parcel.writeFloat(this.m);
        AbstractC2176xM.m(parcel, 13, this.n, i);
        AbstractC2176xM.f(parcel, 14, 4);
        parcel.writeFloat(this.i);
        AbstractC2176xM.f(parcel, 15, 4);
        parcel.writeFloat(this.o);
        AbstractC2176xM.b(parcel, a);
    }
}
