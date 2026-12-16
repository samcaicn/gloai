package com.google.android.gms.vision.text.internal.client;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class TextRecognizerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final String a;

    public TextRecognizerOptions(String str) {
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.k(parcel, 2, this.a);
        AbstractC2176xM.b(parcel, a);
    }

    public TextRecognizerOptions() {
        this(null);
    }
}
