package WV;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.window.InputTransferToken;
import org.chromium.content.common.InputTransferTokenWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0801bw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Parcelable.Creator creator;
        if (parcel.readInt() == 1 && Build.VERSION.SDK_INT >= 35) {
            creator = InputTransferToken.CREATOR;
            return new InputTransferTokenWrapper(AbstractC0736aw.b(creator.createFromParcel(parcel)));
        }
        throw new RuntimeException("not reached");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new InputTransferTokenWrapper[i];
    }
}
