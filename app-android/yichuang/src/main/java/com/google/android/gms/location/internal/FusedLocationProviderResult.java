package com.google.android.gms.location.internal;

import WV.AbstractC2176xM;
import WV.BL;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FusedLocationProviderResult extends AbstractSafeParcelable implements BL {
    public static final Parcelable.Creator CREATOR = new Object();
    public final Status a;

    public FusedLocationProviderResult(Status status) {
        this.a = status;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.j(parcel, 1, this.a, i);
        AbstractC2176xM.b(parcel, a);
    }
}
