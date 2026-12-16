package android.adservices.customaudience;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class TrustedBiddingData implements Parcelable {
    public static final Parcelable.Creator<TrustedBiddingData> CREATOR = new Parcelable.Creator<TrustedBiddingData>() { // from class: android.adservices.customaudience.TrustedBiddingData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrustedBiddingData createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new TrustedBiddingData(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrustedBiddingData[] newArray(int size) {
            return new TrustedBiddingData[size];
        }
    };
    private final List<String> mTrustedBiddingKeys;
    private final Uri mTrustedBiddingUri;

    private TrustedBiddingData(Builder builder) {
        this.mTrustedBiddingUri = builder.mTrustedBiddingUri;
        this.mTrustedBiddingKeys = builder.mTrustedBiddingKeys;
    }

    private TrustedBiddingData(Parcel in) {
        Objects.requireNonNull(in);
        this.mTrustedBiddingUri = (Uri) Uri.CREATOR.createFromParcel(in);
        this.mTrustedBiddingKeys = in.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        this.mTrustedBiddingUri.writeToParcel(dest, flags);
        dest.writeStringList(this.mTrustedBiddingKeys);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Uri getTrustedBiddingUri() {
        return this.mTrustedBiddingUri;
    }

    public List<String> getTrustedBiddingKeys() {
        return this.mTrustedBiddingKeys;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TrustedBiddingData)) {
            return false;
        }
        TrustedBiddingData that = (TrustedBiddingData) o;
        return this.mTrustedBiddingUri.equals(that.mTrustedBiddingUri) && this.mTrustedBiddingKeys.equals(that.mTrustedBiddingKeys);
    }

    public int hashCode() {
        return Objects.hash(this.mTrustedBiddingUri, this.mTrustedBiddingKeys);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private List<String> mTrustedBiddingKeys;
        private Uri mTrustedBiddingUri;

        public Builder setTrustedBiddingUri(Uri trustedBiddingUri) {
            Objects.requireNonNull(trustedBiddingUri);
            this.mTrustedBiddingUri = trustedBiddingUri;
            return this;
        }

        public Builder setTrustedBiddingKeys(List<String> trustedBiddingKeys) {
            Objects.requireNonNull(trustedBiddingKeys);
            this.mTrustedBiddingKeys = trustedBiddingKeys;
            return this;
        }

        public TrustedBiddingData build() {
            Objects.requireNonNull(this.mTrustedBiddingUri);
            Objects.requireNonNull(this.mTrustedBiddingKeys);
            return new TrustedBiddingData(this);
        }
    }
}
