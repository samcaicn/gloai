package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class RemoveAdCounterHistogramOverrideInput implements Parcelable {
    public static final Parcelable.Creator<RemoveAdCounterHistogramOverrideInput> CREATOR = new Parcelable.Creator<RemoveAdCounterHistogramOverrideInput>() { // from class: android.adservices.adselection.RemoveAdCounterHistogramOverrideInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoveAdCounterHistogramOverrideInput createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new RemoveAdCounterHistogramOverrideInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoveAdCounterHistogramOverrideInput[] newArray(int size) {
            return new RemoveAdCounterHistogramOverrideInput[size];
        }
    };
    private final int mAdCounterKey;
    private final int mAdEventType;
    private final AdTechIdentifier mBuyer;

    private RemoveAdCounterHistogramOverrideInput(Builder builder) {
        Objects.requireNonNull(builder);
        this.mAdEventType = builder.mAdEventType;
        this.mAdCounterKey = builder.mAdCounterKey;
        this.mBuyer = builder.mBuyer;
    }

    private RemoveAdCounterHistogramOverrideInput(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdEventType = in.readInt();
        this.mAdCounterKey = in.readInt();
        this.mBuyer = AdTechIdentifier.fromString(in.readString());
    }

    public int getAdEventType() {
        return this.mAdEventType;
    }

    public int getAdCounterKey() {
        return this.mAdCounterKey;
    }

    public AdTechIdentifier getBuyer() {
        return this.mBuyer;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "RemoveAdCounterHistogramOverrideInput{mAdEventType=" + this.mAdEventType + ", mAdCounterKey=" + this.mAdCounterKey + ", mBuyer=" + this.mBuyer + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeInt(this.mAdEventType);
        dest.writeInt(this.mAdCounterKey);
        dest.writeString(this.mBuyer.toString());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private int mAdCounterKey;
        private int mAdEventType = -1;
        private AdTechIdentifier mBuyer;

        public Builder setAdEventType(int adEventType) {
            this.mAdEventType = adEventType;
            return this;
        }

        public Builder setAdCounterKey(int adCounterKey) {
            this.mAdCounterKey = adCounterKey;
            return this;
        }

        public Builder setBuyer(AdTechIdentifier buyer) {
            Objects.requireNonNull(buyer, SetAdCounterHistogramOverrideRequest.NULL_BUYER_MESSAGE);
            this.mBuyer = buyer;
            return this;
        }

        public RemoveAdCounterHistogramOverrideInput build() throws NullPointerException, IllegalArgumentException {
            Preconditions.checkArgument(this.mAdEventType != -1, UpdateAdCounterHistogramRequest.UNSET_AD_EVENT_TYPE_MESSAGE);
            Objects.requireNonNull(this.mBuyer, SetAdCounterHistogramOverrideRequest.NULL_BUYER_MESSAGE);
            return new RemoveAdCounterHistogramOverrideInput(this);
        }
    }
}
