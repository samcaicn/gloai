package android.adservices.measurement;

import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class WebTriggerRegistrationRequest implements Parcelable {
    public static final Parcelable.Creator<WebTriggerRegistrationRequest> CREATOR = new Parcelable.Creator<WebTriggerRegistrationRequest>() { // from class: android.adservices.measurement.WebTriggerRegistrationRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebTriggerRegistrationRequest createFromParcel(Parcel in) {
            return new WebTriggerRegistrationRequest(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebTriggerRegistrationRequest[] newArray(int size) {
            return new WebTriggerRegistrationRequest[size];
        }
    };
    private static final int WEB_TRIGGER_PARAMS_MAX_COUNT = 80;
    private final Uri mDestination;
    private final List<WebTriggerParams> mWebTriggerParams;

    private WebTriggerRegistrationRequest(Builder builder) {
        this.mWebTriggerParams = builder.mWebTriggerParams;
        this.mDestination = builder.mDestination;
    }

    private WebTriggerRegistrationRequest(Parcel in) {
        Objects.requireNonNull(in);
        ArrayList<WebTriggerParams> webTriggerParams = new ArrayList<>();
        if (Build.VERSION.SDK_INT < 33) {
            in.readList(webTriggerParams, WebTriggerParams.class.getClassLoader());
        } else {
            in.readList(webTriggerParams, WebTriggerParams.class.getClassLoader(), WebTriggerParams.class);
        }
        this.mWebTriggerParams = webTriggerParams;
        this.mDestination = (Uri) Uri.CREATOR.createFromParcel(in);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WebTriggerRegistrationRequest)) {
            return false;
        }
        WebTriggerRegistrationRequest that = (WebTriggerRegistrationRequest) o;
        return Objects.equals(this.mWebTriggerParams, that.mWebTriggerParams) && Objects.equals(this.mDestination, that.mDestination);
    }

    public int hashCode() {
        return Objects.hash(this.mWebTriggerParams, this.mDestination);
    }

    public List<WebTriggerParams> getTriggerParams() {
        return this.mWebTriggerParams;
    }

    public Uri getDestination() {
        return this.mDestination;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Objects.requireNonNull(out);
        out.writeList(this.mWebTriggerParams);
        this.mDestination.writeToParcel(out, flags);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private final Uri mDestination;
        private List<WebTriggerParams> mWebTriggerParams;

        public Builder(List<WebTriggerParams> webTriggerParams, Uri destination) {
            Objects.requireNonNull(webTriggerParams);
            if (webTriggerParams.isEmpty() || webTriggerParams.size() > WebTriggerRegistrationRequest.WEB_TRIGGER_PARAMS_MAX_COUNT) {
                throw new IllegalArgumentException("web trigger params size is not within bounds, size: " + webTriggerParams.size());
            }
            Objects.requireNonNull(destination);
            if (destination.getScheme() == null) {
                throw new IllegalArgumentException("Destination origin must have a scheme.");
            }
            this.mWebTriggerParams = webTriggerParams;
            this.mDestination = destination;
        }

        public WebTriggerRegistrationRequest build() {
            return new WebTriggerRegistrationRequest(this);
        }
    }
}
