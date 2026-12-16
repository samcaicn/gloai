package android.adservices.adselection;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class PersistAdSelectionResultResponse implements Parcelable {
    public static final Parcelable.Creator<PersistAdSelectionResultResponse> CREATOR = new Parcelable.Creator<PersistAdSelectionResultResponse>() { // from class: android.adservices.adselection.PersistAdSelectionResultResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PersistAdSelectionResultResponse createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new PersistAdSelectionResultResponse(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PersistAdSelectionResultResponse[] newArray(int size) {
            return new PersistAdSelectionResultResponse[size];
        }
    };
    private final Uri mAdRenderUri;
    private final long mAdSelectionId;

    private PersistAdSelectionResultResponse(long adSelectionId, Uri adRenderUri) {
        Objects.requireNonNull(adRenderUri);
        this.mAdSelectionId = adSelectionId;
        this.mAdRenderUri = adRenderUri;
    }

    private PersistAdSelectionResultResponse(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdSelectionId = in.readLong();
        this.mAdRenderUri = (Uri) Uri.CREATOR.createFromParcel(in);
    }

    public boolean equals(Object o) {
        if (!(o instanceof PersistAdSelectionResultResponse)) {
            return false;
        }
        PersistAdSelectionResultResponse response = (PersistAdSelectionResultResponse) o;
        return this.mAdSelectionId == response.mAdSelectionId && Objects.equals(this.mAdRenderUri, response.mAdRenderUri);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mAdSelectionId), this.mAdRenderUri);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public Uri getAdRenderUri() {
        return this.mAdRenderUri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        Objects.requireNonNull(this.mAdRenderUri);
        dest.writeLong(this.mAdSelectionId);
        this.mAdRenderUri.writeToParcel(dest, flags);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Uri mAdRenderUri;
        private long mAdSelectionId;

        public Builder setAdSelectionId(long adSelectionId) {
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setAdRenderUri(Uri adRenderUri) {
            Objects.requireNonNull(adRenderUri);
            this.mAdRenderUri = adRenderUri;
            return this;
        }

        public PersistAdSelectionResultResponse build() {
            Objects.requireNonNull(this.mAdRenderUri);
            Preconditions.checkArgument(this.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            return new PersistAdSelectionResultResponse(this.mAdSelectionId, this.mAdRenderUri);
        }
    }
}
