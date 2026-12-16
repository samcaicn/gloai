package android.adservices.adselection;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdSelectionInput implements Parcelable {
    public static final Parcelable.Creator<AdSelectionInput> CREATOR = new Parcelable.Creator<AdSelectionInput>() { // from class: android.adservices.adselection.AdSelectionInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionInput createFromParcel(Parcel in) {
            return new AdSelectionInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionInput[] newArray(int size) {
            return new AdSelectionInput[size];
        }
    };
    private final AdSelectionConfig mAdSelectionConfig;
    private final String mCallerPackageName;

    private AdSelectionInput(AdSelectionConfig adSelectionConfig, String callerPackageName) {
        Objects.requireNonNull(adSelectionConfig);
        this.mAdSelectionConfig = adSelectionConfig;
        this.mCallerPackageName = callerPackageName;
    }

    private AdSelectionInput(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdSelectionConfig = AdSelectionConfig.CREATOR.createFromParcel(in);
        this.mCallerPackageName = in.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        this.mAdSelectionConfig.writeToParcel(dest, flags);
        dest.writeString(this.mCallerPackageName);
    }

    public AdSelectionConfig getAdSelectionConfig() {
        return this.mAdSelectionConfig;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private AdSelectionConfig mAdSelectionConfig;
        private String mCallerPackageName;

        public Builder setAdSelectionConfig(AdSelectionConfig adSelectionConfig) {
            Objects.requireNonNull(adSelectionConfig);
            this.mAdSelectionConfig = adSelectionConfig;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public AdSelectionInput build() {
            Objects.requireNonNull(this.mAdSelectionConfig);
            Objects.requireNonNull(this.mCallerPackageName);
            return new AdSelectionInput(this.mAdSelectionConfig, this.mCallerPackageName);
        }
    }
}
