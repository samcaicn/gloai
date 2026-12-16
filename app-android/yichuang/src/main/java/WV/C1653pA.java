package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.clearcut.LogEventParcelable;
import com.google.android.gms.clearcut.internal.DataCollectionIdentifierParcelable;
import com.google.android.gms.clearcut.internal.LogVerifierResultParcelable;
import com.google.android.gms.clearcut.internal.PlayLoggerContext;
import com.google.android.gms.phenotype.ExperimentTokens;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1653pA implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        PlayLoggerContext playLoggerContext = null;
        byte[] bArr = null;
        int[] iArr = null;
        String[] strArr = null;
        int[] iArr2 = null;
        byte[][] bArr2 = null;
        ExperimentTokens[] experimentTokensArr = null;
        LogVerifierResultParcelable logVerifierResultParcelable = null;
        String[] strArr2 = null;
        DataCollectionIdentifierParcelable dataCollectionIdentifierParcelable = null;
        boolean z = true;
        int i = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    playLoggerContext = (PlayLoggerContext) AbstractC2112wM.f(parcel, readInt, PlayLoggerContext.CREATOR);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    bArr = AbstractC2112wM.b(parcel, readInt);
                    break;
                case 4:
                    iArr = AbstractC2112wM.d(parcel, readInt);
                    break;
                case 5:
                    strArr = AbstractC2112wM.h(parcel, readInt);
                    break;
                case 6:
                    iArr2 = AbstractC2112wM.d(parcel, readInt);
                    break;
                case 7:
                    bArr2 = AbstractC2112wM.c(parcel, readInt);
                    break;
                case 8:
                    z = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 9:
                    experimentTokensArr = (ExperimentTokens[]) AbstractC2112wM.i(parcel, readInt, ExperimentTokens.CREATOR);
                    break;
                case 10:
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
                case 11:
                    logVerifierResultParcelable = (LogVerifierResultParcelable) AbstractC2112wM.f(parcel, readInt, LogVerifierResultParcelable.CREATOR);
                    break;
                case 12:
                    strArr2 = AbstractC2112wM.h(parcel, readInt);
                    break;
                case 13:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 14:
                    dataCollectionIdentifierParcelable = (DataCollectionIdentifierParcelable) AbstractC2112wM.f(parcel, readInt, DataCollectionIdentifierParcelable.CREATOR);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new LogEventParcelable(playLoggerContext, bArr, iArr, strArr, iArr2, bArr2, z, experimentTokensArr, logVerifierResultParcelable, strArr2, i, dataCollectionIdentifierParcelable);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LogEventParcelable[i];
    }
}
