package android.adservices.customaudience;

import android.adservices.common.AdSelectionSignals;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;

/* compiled from: D8$$SyntheticClass */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final /* synthetic */ class CustomAudience$$ExternalSyntheticLambda6 implements AdServicesParcelableUtil.ParcelReader {
    public final /* synthetic */ Parcelable.Creator f$0;

    @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
    public final Object read(Parcel parcel) {
        return (AdSelectionSignals) this.f$0.createFromParcel(parcel);
    }
}
