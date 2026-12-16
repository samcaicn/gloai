package com.google.android.gms.signin.internal;

import WV.AbstractC2176xM;
import WV.BL;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class RecordConsentByConsentResultResponse extends AbstractSafeParcelable implements BL {
    public static final Parcelable.Creator CREATOR = new Object();
    public final ArrayList a;
    public final String b;

    public RecordConsentByConsentResultResponse(ArrayList arrayList, String str) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        ArrayList arrayList = this.a;
        if (arrayList != null) {
            int a2 = AbstractC2176xM.a(parcel, 1);
            parcel.writeStringList(arrayList);
            AbstractC2176xM.b(parcel, a2);
        }
        AbstractC2176xM.k(parcel, 2, this.b);
        AbstractC2176xM.b(parcel, a);
    }
}
