package com.google.android.gms.vision.barcode.internal.client;

import WV.AbstractC1147hG;
import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class BarcodeDetectorOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public int a;
    public boolean b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BarcodeDetectorOptions)) {
            return false;
        }
        BarcodeDetectorOptions barcodeDetectorOptions = (BarcodeDetectorOptions) obj;
        if (this.a == barcodeDetectorOptions.a && AbstractC1147hG.a(Boolean.valueOf(this.b), Boolean.valueOf(barcodeDetectorOptions.b))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        int i2 = this.a;
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(i2);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        AbstractC2176xM.b(parcel, a);
    }
}
