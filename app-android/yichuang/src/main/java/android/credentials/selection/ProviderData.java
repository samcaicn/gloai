package android.credentials.selection;

import android.annotation.NonNull;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.AnnotationValidations;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class ProviderData implements Parcelable {
    public static final String EXTRA_DISABLED_PROVIDER_DATA_LIST = "android.credentials.selection.extra.DISABLED_PROVIDER_DATA_LIST";
    public static final String EXTRA_ENABLED_PROVIDER_DATA_LIST = "android.credentials.selection.extra.ENABLED_PROVIDER_DATA_LIST";
    private final String mProviderFlattenedComponentName;

    public ProviderData(String providerFlattenedComponentName) {
        this.mProviderFlattenedComponentName = providerFlattenedComponentName;
    }

    public String getProviderFlattenedComponentName() {
        return this.mProviderFlattenedComponentName;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ProviderData(Parcel in) {
        String providerFlattenedComponentName = in.readString8();
        this.mProviderFlattenedComponentName = providerFlattenedComponentName;
        AnnotationValidations.validate(NonNull.class, (NonNull) null, this.mProviderFlattenedComponentName);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString8(this.mProviderFlattenedComponentName);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
