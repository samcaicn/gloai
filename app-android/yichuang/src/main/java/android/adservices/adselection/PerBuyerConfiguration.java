package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class PerBuyerConfiguration implements Parcelable {
    public static final Parcelable.Creator<PerBuyerConfiguration> CREATOR = new Parcelable.Creator<PerBuyerConfiguration>() { // from class: android.adservices.adselection.PerBuyerConfiguration.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PerBuyerConfiguration createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new PerBuyerConfiguration(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PerBuyerConfiguration[] newArray(int size) {
            return new PerBuyerConfiguration[size];
        }
    };
    private final AdTechIdentifier mBuyer;
    private final int mTargetInputSizeBytes;

    private PerBuyerConfiguration(Parcel in) {
        this.mBuyer = AdTechIdentifier.CREATOR.createFromParcel(in);
        this.mTargetInputSizeBytes = in.readInt();
    }

    private PerBuyerConfiguration(AdTechIdentifier buyer, int targetInputSizeBytes) {
        Objects.requireNonNull(buyer, "Buyer must be set.");
        this.mBuyer = buyer;
        this.mTargetInputSizeBytes = targetInputSizeBytes;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        this.mBuyer.writeToParcel(dest, flags);
        dest.writeInt(this.mTargetInputSizeBytes);
    }

    public AdTechIdentifier getBuyer() {
        return this.mBuyer;
    }

    public int getTargetInputSizeBytes() {
        return this.mTargetInputSizeBytes;
    }

    public boolean equals(Object o) {
        if (!(o instanceof PerBuyerConfiguration)) {
            return false;
        }
        PerBuyerConfiguration perBuyerConfiguration = (PerBuyerConfiguration) o;
        return Objects.equals(this.mBuyer, perBuyerConfiguration.mBuyer) && this.mTargetInputSizeBytes == perBuyerConfiguration.mTargetInputSizeBytes;
    }

    public int hashCode() {
        return Objects.hash(this.mBuyer, Integer.valueOf(this.mTargetInputSizeBytes));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private AdTechIdentifier mBuyer = null;
        private int mTargetInputSizeBytes;

        public Builder setBuyer(AdTechIdentifier buyer) {
            Objects.requireNonNull(buyer);
            this.mBuyer = buyer;
            return this;
        }

        public Builder setTargetInputSizeBytes(int targetInputSizeB) {
            this.mTargetInputSizeBytes = targetInputSizeB;
            return this;
        }

        public PerBuyerConfiguration build() {
            Objects.requireNonNull(this.mBuyer);
            if (this.mTargetInputSizeBytes < 0) {
                throw new IllegalArgumentException("Target input size must be non-negative.");
            }
            return new PerBuyerConfiguration(this.mBuyer, this.mTargetInputSizeBytes);
        }
    }
}
