package android.adservices.adselection;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdSelectionFromOutcomesInput implements Parcelable {
    public static final Parcelable.Creator<AdSelectionFromOutcomesInput> CREATOR = new Parcelable.Creator<AdSelectionFromOutcomesInput>() { // from class: android.adservices.adselection.AdSelectionFromOutcomesInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionFromOutcomesInput createFromParcel(Parcel source) {
            return new AdSelectionFromOutcomesInput(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionFromOutcomesInput[] newArray(int size) {
            return new AdSelectionFromOutcomesInput[size];
        }
    };
    private final AdSelectionFromOutcomesConfig mAdSelectionFromOutcomesConfig;
    private final String mCallerPackageName;

    private AdSelectionFromOutcomesInput(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, String callerPackageName) {
        Objects.requireNonNull(adSelectionFromOutcomesConfig);
        Objects.requireNonNull(callerPackageName);
        this.mAdSelectionFromOutcomesConfig = adSelectionFromOutcomesConfig;
        this.mCallerPackageName = callerPackageName;
    }

    private AdSelectionFromOutcomesInput(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdSelectionFromOutcomesConfig = AdSelectionFromOutcomesConfig.CREATOR.createFromParcel(in);
        this.mCallerPackageName = in.readString();
    }

    public AdSelectionFromOutcomesConfig getAdSelectionFromOutcomesConfig() {
        return this.mAdSelectionFromOutcomesConfig;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdSelectionFromOutcomesInput)) {
            return false;
        }
        AdSelectionFromOutcomesInput that = (AdSelectionFromOutcomesInput) o;
        return Objects.equals(this.mAdSelectionFromOutcomesConfig, that.mAdSelectionFromOutcomesConfig) && Objects.equals(this.mCallerPackageName, that.mCallerPackageName);
    }

    public int hashCode() {
        return Objects.hash(this.mAdSelectionFromOutcomesConfig, this.mCallerPackageName);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        this.mAdSelectionFromOutcomesConfig.writeToParcel(dest, flags);
        dest.writeString(this.mCallerPackageName);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private AdSelectionFromOutcomesConfig mAdSelectionFromOutcomesConfig;
        private String mCallerPackageName;

        public Builder setAdSelectionFromOutcomesConfig(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig) {
            Objects.requireNonNull(adSelectionFromOutcomesConfig);
            this.mAdSelectionFromOutcomesConfig = adSelectionFromOutcomesConfig;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public AdSelectionFromOutcomesInput build() {
            Objects.requireNonNull(this.mAdSelectionFromOutcomesConfig);
            Objects.requireNonNull(this.mCallerPackageName);
            return new AdSelectionFromOutcomesInput(this.mAdSelectionFromOutcomesConfig, this.mCallerPackageName);
        }
    }
}
