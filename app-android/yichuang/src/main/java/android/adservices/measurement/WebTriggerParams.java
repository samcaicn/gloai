package android.adservices.measurement;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class WebTriggerParams implements Parcelable {
    public static final Parcelable.Creator<WebTriggerParams> CREATOR = new Parcelable.Creator<WebTriggerParams>() { // from class: android.adservices.measurement.WebTriggerParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebTriggerParams createFromParcel(Parcel in) {
            return new WebTriggerParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebTriggerParams[] newArray(int size) {
            return new WebTriggerParams[size];
        }
    };
    private final boolean mDebugKeyAllowed;
    private final Uri mRegistrationUri;

    private WebTriggerParams(Builder builder) {
        this.mRegistrationUri = builder.mRegistrationUri;
        this.mDebugKeyAllowed = builder.mDebugKeyAllowed;
    }

    private WebTriggerParams(Parcel in) {
        this.mRegistrationUri = (Uri) Uri.CREATOR.createFromParcel(in);
        this.mDebugKeyAllowed = in.readBoolean();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WebTriggerParams)) {
            return false;
        }
        WebTriggerParams that = (WebTriggerParams) o;
        return this.mDebugKeyAllowed == that.mDebugKeyAllowed && Objects.equals(this.mRegistrationUri, that.mRegistrationUri);
    }

    public int hashCode() {
        return Objects.hash(this.mRegistrationUri, Boolean.valueOf(this.mDebugKeyAllowed));
    }

    public Uri getRegistrationUri() {
        return this.mRegistrationUri;
    }

    public boolean isDebugKeyAllowed() {
        return this.mDebugKeyAllowed;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Objects.requireNonNull(out);
        this.mRegistrationUri.writeToParcel(out, flags);
        out.writeBoolean(this.mDebugKeyAllowed);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private boolean mDebugKeyAllowed;
        private final Uri mRegistrationUri;

        public Builder(Uri registrationUri) {
            Objects.requireNonNull(registrationUri);
            if (registrationUri.getScheme() == null || !registrationUri.getScheme().equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("registrationUri must have an HTTPS scheme");
            }
            this.mRegistrationUri = registrationUri;
            this.mDebugKeyAllowed = false;
        }

        public Builder setDebugKeyAllowed(boolean debugKeyAllowed) {
            this.mDebugKeyAllowed = debugKeyAllowed;
            return this;
        }

        public WebTriggerParams build() {
            return new WebTriggerParams(this);
        }
    }
}
