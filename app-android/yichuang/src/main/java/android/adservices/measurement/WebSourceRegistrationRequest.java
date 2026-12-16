package android.adservices.measurement;

import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.InputEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class WebSourceRegistrationRequest implements Parcelable {
    private static final String ANDROID_APP_SCHEME = "android-app";
    public static final Parcelable.Creator<WebSourceRegistrationRequest> CREATOR = new Parcelable.Creator<WebSourceRegistrationRequest>() { // from class: android.adservices.measurement.WebSourceRegistrationRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebSourceRegistrationRequest createFromParcel(Parcel in) {
            return new WebSourceRegistrationRequest(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebSourceRegistrationRequest[] newArray(int size) {
            return new WebSourceRegistrationRequest[size];
        }
    };
    private static final int WEB_SOURCE_PARAMS_MAX_COUNT = 80;
    private final Uri mAppDestination;
    private final InputEvent mInputEvent;
    private final Uri mTopOriginUri;
    private final Uri mVerifiedDestination;
    private final Uri mWebDestination;
    private final List<WebSourceParams> mWebSourceParams;

    private WebSourceRegistrationRequest(Builder builder) {
        this.mWebSourceParams = builder.mWebSourceParams;
        this.mInputEvent = builder.mInputEvent;
        this.mTopOriginUri = builder.mTopOriginUri;
        this.mAppDestination = builder.mAppDestination;
        this.mWebDestination = builder.mWebDestination;
        this.mVerifiedDestination = builder.mVerifiedDestination;
    }

    private WebSourceRegistrationRequest(Parcel in) {
        Objects.requireNonNull(in);
        ArrayList<WebSourceParams> sourceRegistrations = new ArrayList<>();
        if (Build.VERSION.SDK_INT < 33) {
            in.readList(sourceRegistrations, WebSourceParams.class.getClassLoader());
        } else {
            in.readList(sourceRegistrations, WebSourceParams.class.getClassLoader(), WebSourceParams.class);
        }
        this.mWebSourceParams = sourceRegistrations;
        this.mTopOriginUri = (Uri) Uri.CREATOR.createFromParcel(in);
        if (in.readBoolean()) {
            this.mInputEvent = (InputEvent) InputEvent.CREATOR.createFromParcel(in);
        } else {
            this.mInputEvent = null;
        }
        if (in.readBoolean()) {
            this.mAppDestination = (Uri) Uri.CREATOR.createFromParcel(in);
        } else {
            this.mAppDestination = null;
        }
        if (in.readBoolean()) {
            this.mWebDestination = (Uri) Uri.CREATOR.createFromParcel(in);
        } else {
            this.mWebDestination = null;
        }
        if (in.readBoolean()) {
            this.mVerifiedDestination = (Uri) Uri.CREATOR.createFromParcel(in);
        } else {
            this.mVerifiedDestination = null;
        }
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WebSourceRegistrationRequest)) {
            return false;
        }
        WebSourceRegistrationRequest that = (WebSourceRegistrationRequest) o;
        return Objects.equals(this.mWebSourceParams, that.mWebSourceParams) && Objects.equals(this.mTopOriginUri, that.mTopOriginUri) && Objects.equals(this.mInputEvent, that.mInputEvent) && Objects.equals(this.mAppDestination, that.mAppDestination) && Objects.equals(this.mWebDestination, that.mWebDestination) && Objects.equals(this.mVerifiedDestination, that.mVerifiedDestination);
    }

    public int hashCode() {
        return Objects.hash(this.mWebSourceParams, this.mTopOriginUri, this.mInputEvent, this.mAppDestination, this.mWebDestination, this.mVerifiedDestination);
    }

    public List<WebSourceParams> getSourceParams() {
        return this.mWebSourceParams;
    }

    public Uri getTopOriginUri() {
        return this.mTopOriginUri;
    }

    public InputEvent getInputEvent() {
        return this.mInputEvent;
    }

    public Uri getAppDestination() {
        return this.mAppDestination;
    }

    public Uri getWebDestination() {
        return this.mWebDestination;
    }

    public Uri getVerifiedDestination() {
        return this.mVerifiedDestination;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Objects.requireNonNull(out);
        out.writeList(this.mWebSourceParams);
        this.mTopOriginUri.writeToParcel(out, flags);
        if (this.mInputEvent != null) {
            out.writeBoolean(true);
            this.mInputEvent.writeToParcel(out, flags);
        } else {
            out.writeBoolean(false);
        }
        if (this.mAppDestination != null) {
            out.writeBoolean(true);
            this.mAppDestination.writeToParcel(out, flags);
        } else {
            out.writeBoolean(false);
        }
        if (this.mWebDestination != null) {
            out.writeBoolean(true);
            this.mWebDestination.writeToParcel(out, flags);
        } else {
            out.writeBoolean(false);
        }
        if (this.mVerifiedDestination != null) {
            out.writeBoolean(true);
            this.mVerifiedDestination.writeToParcel(out, flags);
        } else {
            out.writeBoolean(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Uri mAppDestination;
        private InputEvent mInputEvent;
        private final Uri mTopOriginUri;
        private Uri mVerifiedDestination;
        private Uri mWebDestination;
        private final List<WebSourceParams> mWebSourceParams;

        public Builder(List<WebSourceParams> webSourceParams, Uri topOriginUri) {
            Objects.requireNonNull(webSourceParams);
            Objects.requireNonNull(topOriginUri);
            if (webSourceParams.isEmpty() || webSourceParams.size() > WebSourceRegistrationRequest.WEB_SOURCE_PARAMS_MAX_COUNT) {
                throw new IllegalArgumentException("web source params size is not within bounds, size: " + webSourceParams.size());
            }
            this.mWebSourceParams = webSourceParams;
            this.mTopOriginUri = topOriginUri;
        }

        public Builder setInputEvent(InputEvent inputEvent) {
            this.mInputEvent = inputEvent;
            return this;
        }

        public Builder setAppDestination(Uri appDestination) {
            Uri destination;
            if (appDestination != null) {
                String scheme = appDestination.getScheme();
                if (scheme == null) {
                    destination = Uri.parse("android-app://" + appDestination);
                } else {
                    if (!scheme.equals(WebSourceRegistrationRequest.ANDROID_APP_SCHEME)) {
                        throw new IllegalArgumentException(String.format("appDestination scheme must be %s or null. Received: %s", WebSourceRegistrationRequest.ANDROID_APP_SCHEME, scheme));
                    }
                    destination = appDestination;
                }
                this.mAppDestination = destination;
            }
            return this;
        }

        public Builder setWebDestination(Uri webDestination) {
            if (webDestination != null) {
                WebSourceRegistrationRequest.validateScheme("Web destination", webDestination);
                this.mWebDestination = webDestination;
            }
            return this;
        }

        public Builder setVerifiedDestination(Uri verifiedDestination) {
            this.mVerifiedDestination = verifiedDestination;
            return this;
        }

        public WebSourceRegistrationRequest build() {
            return new WebSourceRegistrationRequest(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateScheme(String name, Uri uri) throws IllegalArgumentException {
        if (uri.getScheme() == null) {
            throw new IllegalArgumentException(name + " must have a scheme.");
        }
    }
}
