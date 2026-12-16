package WV;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GetServiceRequest;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Br, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0043Br implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        Scope[] scopeArr = GetServiceRequest.o;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.p;
        Feature[] featureArr2 = featureArr;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        boolean z2 = false;
        String str = null;
        IBinder iBinder = null;
        Account account = null;
        String str2 = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 2:
                    i2 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    i3 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 4:
                    str = AbstractC2112wM.g(parcel, readInt);
                    break;
                case 5:
                    iBinder = AbstractC2112wM.o(parcel, readInt);
                    break;
                case 6:
                    scopeArr = (Scope[]) AbstractC2112wM.i(parcel, readInt, Scope.CREATOR);
                    break;
                case 7:
                    bundle = AbstractC2112wM.a(parcel, readInt);
                    break;
                case 8:
                    account = (Account) AbstractC2112wM.f(parcel, readInt, Account.CREATOR);
                    break;
                case 9:
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
                case 10:
                    featureArr = (Feature[]) AbstractC2112wM.i(parcel, readInt, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) AbstractC2112wM.i(parcel, readInt, Feature.CREATOR);
                    break;
                case 12:
                    z = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 13:
                    i4 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 14:
                    z2 = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 15:
                    str2 = AbstractC2112wM.g(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new GetServiceRequest(i, i2, i3, str, iBinder, scopeArr, bundle, account, featureArr, featureArr2, z, i4, z2, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
