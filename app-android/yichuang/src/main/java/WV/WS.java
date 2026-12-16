package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.vision.text.internal.client.SymbolBoxParcel;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WS implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        while (parcel.dataPosition() < t) {
            AbstractC2112wM.s(parcel, parcel.readInt());
        }
        AbstractC2112wM.k(parcel, t);
        return new SymbolBoxParcel();
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new SymbolBoxParcel[i];
    }
}
