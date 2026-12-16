package android.adservices.signals;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class UpdateSignalsInput implements Parcelable {
    public static final Parcelable.Creator<UpdateSignalsInput> CREATOR = new Parcelable.Creator<UpdateSignalsInput>() { // from class: android.adservices.signals.UpdateSignalsInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UpdateSignalsInput createFromParcel(Parcel in) {
            return new UpdateSignalsInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UpdateSignalsInput[] newArray(int size) {
            return new UpdateSignalsInput[size];
        }
    };
    private final String mCallerPackageName;
    private final Uri mUpdateUri;

    private UpdateSignalsInput(Uri updateUri, String callerPackageName) {
        Objects.requireNonNull(updateUri);
        Objects.requireNonNull(callerPackageName);
        this.mUpdateUri = updateUri;
        this.mCallerPackageName = callerPackageName;
    }

    private UpdateSignalsInput(Parcel in) {
        Objects.requireNonNull(in);
        Uri updateUri = (Uri) Uri.CREATOR.createFromParcel(in);
        Objects.requireNonNull(updateUri);
        this.mUpdateUri = updateUri;
        String callerPackageName = in.readString();
        Objects.requireNonNull(callerPackageName);
        this.mCallerPackageName = callerPackageName;
    }

    public Uri getUpdateUri() {
        return this.mUpdateUri;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        this.mUpdateUri.writeToParcel(dest, flags);
        dest.writeString(this.mCallerPackageName);
    }

    public boolean equals(Object o) {
        if (!(o instanceof UpdateSignalsInput)) {
            return false;
        }
        UpdateSignalsInput that = (UpdateSignalsInput) o;
        return this.mUpdateUri.equals(that.mUpdateUri) && this.mCallerPackageName.equals(that.mCallerPackageName);
    }

    public int hashCode() {
        return Objects.hash(this.mUpdateUri, this.mCallerPackageName);
    }

    public String toString() {
        return "UpdateSignalsInput{mUpdateUri=" + this.mUpdateUri + ", mCallerPackageName='" + this.mCallerPackageName + "'}";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mCallerPackageName;
        private Uri mUpdateUri;

        public Builder(Uri updateUri, String callerPackageName) {
            Objects.requireNonNull(updateUri);
            Objects.requireNonNull(callerPackageName);
            this.mUpdateUri = updateUri;
            this.mCallerPackageName = callerPackageName;
        }

        public Builder setUpdateUri(Uri updateUri) {
            Objects.requireNonNull(updateUri);
            this.mUpdateUri = updateUri;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public UpdateSignalsInput build() {
            return new UpdateSignalsInput(this.mUpdateUri, this.mCallerPackageName);
        }
    }
}
