package com.google.android.gms.vision.face.internal.client;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class FaceSettingsParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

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
        boolean z = this.d;
        AbstractC2176xM.f(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        AbstractC2176xM.f(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        AbstractC2176xM.f(parcel, 7, 4);
        parcel.writeFloat(f);
        AbstractC2176xM.b(parcel, a);
    }
}
