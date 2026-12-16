package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdFilters implements Parcelable {
    public static final String APP_INSTALL_FIELD_NAME = "app_install";
    public static final Parcelable.Creator<AdFilters> CREATOR = new Parcelable.Creator<AdFilters>() { // from class: android.adservices.common.AdFilters.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdFilters createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdFilters(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdFilters[] newArray(int size) {
            return new AdFilters[size];
        }
    };
    public static final String FREQUENCY_CAP_FIELD_NAME = "frequency_cap";
    private final AppInstallFilters mAppInstallFilters;
    private final FrequencyCapFilters mFrequencyCapFilters;

    private AdFilters(Builder builder) {
        Objects.requireNonNull(builder);
        this.mFrequencyCapFilters = builder.mFrequencyCapFilters;
        this.mAppInstallFilters = builder.mAppInstallFilters;
    }

    private AdFilters(Parcel in) {
        Objects.requireNonNull(in);
        final Parcelable.Creator<FrequencyCapFilters> creator = FrequencyCapFilters.CREATOR;
        Objects.requireNonNull(creator);
        this.mFrequencyCapFilters = (FrequencyCapFilters) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.common.AdFilters$$ExternalSyntheticLambda2
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                return (FrequencyCapFilters) creator.createFromParcel(parcel);
            }
        });
        final Parcelable.Creator<AppInstallFilters> creator2 = AppInstallFilters.CREATOR;
        Objects.requireNonNull(creator2);
        this.mAppInstallFilters = (AppInstallFilters) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.common.AdFilters$$ExternalSyntheticLambda3
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                return (AppInstallFilters) creator2.createFromParcel(parcel);
            }
        });
    }

    public FrequencyCapFilters getFrequencyCapFilters() {
        return this.mFrequencyCapFilters;
    }

    public AppInstallFilters getAppInstallFilters() {
        return this.mAppInstallFilters;
    }

    public int getSizeInBytes() {
        int size = this.mFrequencyCapFilters != null ? 0 + this.mFrequencyCapFilters.getSizeInBytes() : 0;
        if (this.mAppInstallFilters != null) {
            return size + this.mAppInstallFilters.getSizeInBytes();
        }
        return size;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject toReturn = new JSONObject();
        if (this.mFrequencyCapFilters != null) {
            toReturn.put(FREQUENCY_CAP_FIELD_NAME, this.mFrequencyCapFilters.toJson());
        }
        if (this.mAppInstallFilters != null) {
            toReturn.put(APP_INSTALL_FIELD_NAME, this.mAppInstallFilters.toJson());
        }
        return toReturn;
    }

    public static AdFilters fromJson(JSONObject json) throws JSONException {
        Builder builder = new Builder();
        if (json.has(FREQUENCY_CAP_FIELD_NAME)) {
            builder.setFrequencyCapFilters(FrequencyCapFilters.fromJson(json.getJSONObject(FREQUENCY_CAP_FIELD_NAME)));
        }
        if (json.has(APP_INSTALL_FIELD_NAME)) {
            builder.setAppInstallFilters(AppInstallFilters.fromJson(json.getJSONObject(APP_INSTALL_FIELD_NAME)));
        }
        return builder.build();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        Objects.requireNonNull(dest);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mFrequencyCapFilters, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.common.AdFilters$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((FrequencyCapFilters) obj).writeToParcel(parcel, flags);
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mAppInstallFilters, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.common.AdFilters$$ExternalSyntheticLambda1
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((AppInstallFilters) obj).writeToParcel(parcel, flags);
            }
        });
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdFilters)) {
            return false;
        }
        AdFilters adFilters = (AdFilters) o;
        return Objects.equals(this.mFrequencyCapFilters, adFilters.mFrequencyCapFilters) && Objects.equals(this.mAppInstallFilters, adFilters.mAppInstallFilters);
    }

    public int hashCode() {
        return Objects.hash(this.mFrequencyCapFilters, this.mAppInstallFilters);
    }

    public String toString() {
        return "AdFilters{mFrequencyCapFilters=" + this.mFrequencyCapFilters + ", mAppInstallFilters=" + this.mAppInstallFilters + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private AppInstallFilters mAppInstallFilters;
        private FrequencyCapFilters mFrequencyCapFilters;

        public Builder setFrequencyCapFilters(FrequencyCapFilters frequencyCapFilters) {
            this.mFrequencyCapFilters = frequencyCapFilters;
            return this;
        }

        public Builder setAppInstallFilters(AppInstallFilters appInstallFilters) {
            this.mAppInstallFilters = appInstallFilters;
            return this;
        }

        public AdFilters build() {
            return new AdFilters(this);
        }
    }
}
