package android.adservices.adselection;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdSelectionResponse implements Parcelable {
    public static final Parcelable.Creator<AdSelectionResponse> CREATOR = new Parcelable.Creator<AdSelectionResponse>() { // from class: android.adservices.adselection.AdSelectionResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionResponse createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdSelectionResponse(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionResponse[] newArray(int size) {
            return new AdSelectionResponse[size];
        }
    };
    private final long mAdSelectionId;
    private final Uri mRenderUri;

    private AdSelectionResponse(long adSelectionId, Uri renderUri) {
        Objects.requireNonNull(renderUri);
        this.mAdSelectionId = adSelectionId;
        this.mRenderUri = renderUri;
    }

    private AdSelectionResponse(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdSelectionId = in.readLong();
        this.mRenderUri = (Uri) Uri.CREATOR.createFromParcel(in);
    }

    public Uri getRenderUri() {
        return this.mRenderUri;
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public boolean equals(Object o) {
        if (!(o instanceof AdSelectionResponse)) {
            return false;
        }
        AdSelectionResponse adSelectionResponse = (AdSelectionResponse) o;
        return this.mAdSelectionId == adSelectionResponse.mAdSelectionId && Objects.equals(this.mRenderUri, adSelectionResponse.mRenderUri);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mAdSelectionId), this.mRenderUri);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeLong(this.mAdSelectionId);
        this.mRenderUri.writeToParcel(dest, flags);
    }

    public String toString() {
        return "AdSelectionResponse{mAdSelectionId=" + this.mAdSelectionId + ", mRenderUri=" + this.mRenderUri + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private long mAdSelectionId = 0;
        private Uri mRenderUri;

        public Builder setAdSelectionId(long adSelectionId) {
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setRenderUri(Uri renderUri) {
            Objects.requireNonNull(renderUri);
            this.mRenderUri = renderUri;
            return this;
        }

        public AdSelectionResponse build() {
            Objects.requireNonNull(this.mRenderUri);
            Preconditions.checkArgument(this.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            return new AdSelectionResponse(this.mAdSelectionId, this.mRenderUri);
        }
    }
}
