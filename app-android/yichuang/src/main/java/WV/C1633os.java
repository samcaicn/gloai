package WV;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.os, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1633os implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Uri uri = null;
        String str5 = null;
        String str6 = null;
        ArrayList arrayList = null;
        String str7 = null;
        String str8 = null;
        long j = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    str2 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 4:
                    str3 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 5:
                    str4 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 6:
                    uri = (Uri) AbstractC2112wM.f(parcel, readInt, Uri.CREATOR);
                    break;
                case 7:
                    str5 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 8:
                    j = AbstractC2112wM.q(parcel, readInt);
                    break;
                case 9:
                    str6 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 10:
                    arrayList = AbstractC2112wM.j(parcel, readInt, Scope.CREATOR);
                    break;
                case 11:
                    str7 = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 12:
                    str8 = AbstractC2112wM.g(parcel, readInt);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new GoogleSignInAccount(str, str2, str3, str4, uri, str5, j, str6, arrayList, str7, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }
}
