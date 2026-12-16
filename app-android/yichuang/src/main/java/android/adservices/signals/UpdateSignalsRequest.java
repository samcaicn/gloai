package android.adservices.signals;

import android.net.Uri;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class UpdateSignalsRequest {
    private final Uri mUpdateUri;

    private UpdateSignalsRequest(Uri updateUri) {
        Objects.requireNonNull(updateUri, "updateUri must not be null in UpdateSignalsRequest");
        this.mUpdateUri = updateUri;
    }

    public Uri getUpdateUri() {
        return this.mUpdateUri;
    }

    public boolean equals(Object o) {
        if (!(o instanceof UpdateSignalsRequest)) {
            return false;
        }
        UpdateSignalsRequest other = (UpdateSignalsRequest) o;
        return this.mUpdateUri.equals(other.mUpdateUri);
    }

    public int hashCode() {
        return Objects.hash(this.mUpdateUri);
    }

    public String toString() {
        return "UpdateSignalsRequest{updateUri=" + this.mUpdateUri + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Uri mUpdateUri;

        public Builder(Uri updateUri) {
            Objects.requireNonNull(updateUri);
            this.mUpdateUri = updateUri;
        }

        public Builder setUpdateUri(Uri updateUri) {
            Objects.requireNonNull(updateUri, "updateUri must not be null in UpdateSignalsRequest");
            this.mUpdateUri = updateUri;
            return this;
        }

        public UpdateSignalsRequest build() {
            return new UpdateSignalsRequest(this.mUpdateUri);
        }
    }
}
