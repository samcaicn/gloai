package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.phenotype.ExperimentTokens;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0855cm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        String str = null;
        byte[] bArr = null;
        byte[][] bArr2 = null;
        byte[][] bArr3 = null;
        byte[][] bArr4 = null;
        byte[][] bArr5 = null;
        int[] iArr = null;
        byte[][] bArr6 = null;
        int[] iArr2 = null;
        byte[][] bArr7 = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    bArr = AbstractC2112wM.b(parcel, readInt);
                    break;
                case 4:
                    bArr2 = AbstractC2112wM.c(parcel, readInt);
                    break;
                case 5:
                    bArr3 = AbstractC2112wM.c(parcel, readInt);
                    break;
                case 6:
                    bArr4 = AbstractC2112wM.c(parcel, readInt);
                    break;
                case 7:
                    bArr5 = AbstractC2112wM.c(parcel, readInt);
                    break;
                case 8:
                    iArr = AbstractC2112wM.d(parcel, readInt);
                    break;
                case 9:
                    bArr6 = AbstractC2112wM.c(parcel, readInt);
                    break;
                case 10:
                    iArr2 = AbstractC2112wM.d(parcel, readInt);
                    break;
                case 11:
                    bArr7 = AbstractC2112wM.c(parcel, readInt);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new ExperimentTokens(str, bArr, bArr2, bArr3, bArr4, bArr5, iArr, bArr6, iArr2, bArr7);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ExperimentTokens[i];
    }
}
