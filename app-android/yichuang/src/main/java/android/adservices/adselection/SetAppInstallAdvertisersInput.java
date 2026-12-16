package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.util.Objects;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class SetAppInstallAdvertisersInput implements Parcelable {
    public static final Parcelable.Creator<SetAppInstallAdvertisersInput> CREATOR = new Parcelable.Creator<SetAppInstallAdvertisersInput>() { // from class: android.adservices.adselection.SetAppInstallAdvertisersInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SetAppInstallAdvertisersInput createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new SetAppInstallAdvertisersInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SetAppInstallAdvertisersInput[] newArray(int size) {
            return new SetAppInstallAdvertisersInput[size];
        }
    };
    private final Set<AdTechIdentifier> mAdvertisers;
    private final String mCallerPackageName;

    private SetAppInstallAdvertisersInput(Set<AdTechIdentifier> advertisers, String callerPackageName) {
        Objects.requireNonNull(advertisers);
        Objects.requireNonNull(callerPackageName);
        this.mAdvertisers = advertisers;
        this.mCallerPackageName = callerPackageName;
    }

    private SetAppInstallAdvertisersInput(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdvertisers = AdServicesParcelableUtil.readSetFromParcel(in, AdTechIdentifier.CREATOR);
        this.mCallerPackageName = in.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        AdServicesParcelableUtil.writeSetToParcel(dest, this.mAdvertisers);
        dest.writeString(this.mCallerPackageName);
    }

    public Set<AdTechIdentifier> getAdvertisers() {
        return this.mAdvertisers;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Set<AdTechIdentifier> mAdvertisers;
        private String mCallerPackageName;

        public Builder setAdvertisers(Set<AdTechIdentifier> advertisers) {
            Objects.requireNonNull(advertisers);
            this.mAdvertisers = advertisers;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public SetAppInstallAdvertisersInput build() {
            Objects.requireNonNull(this.mAdvertisers);
            Objects.requireNonNull(this.mCallerPackageName);
            return new SetAppInstallAdvertisersInput(this.mAdvertisers, this.mCallerPackageName);
        }
    }
}
