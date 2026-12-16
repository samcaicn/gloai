package android.adservices.measurement;

import android.adservices.adselection.ReportInteractionInput$$ExternalSyntheticLambda2;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.InputEvent;
import com.android.adservices.AdServicesParcelableUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class SourceRegistrationRequest implements Parcelable {
    public static final Parcelable.Creator<SourceRegistrationRequest> CREATOR = new Parcelable.Creator<SourceRegistrationRequest>() { // from class: android.adservices.measurement.SourceRegistrationRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SourceRegistrationRequest createFromParcel(Parcel in) {
            return new SourceRegistrationRequest(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SourceRegistrationRequest[] newArray(int size) {
            return new SourceRegistrationRequest[size];
        }
    };
    private static final int REGISTRATION_URIS_MAX_COUNT = 20;
    private final InputEvent mInputEvent;
    private final List<Uri> mRegistrationUris;

    private SourceRegistrationRequest(Builder builder) {
        this.mRegistrationUris = builder.mRegistrationUris;
        this.mInputEvent = builder.mInputEvent;
    }

    private SourceRegistrationRequest(Parcel in) {
        Objects.requireNonNull(in);
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT < 33) {
            in.readList(arrayList, Uri.class.getClassLoader());
        } else {
            in.readList(arrayList, Uri.class.getClassLoader(), Uri.class);
        }
        this.mRegistrationUris = arrayList;
        Parcelable.Creator creator = InputEvent.CREATOR;
        Objects.requireNonNull(creator);
        this.mInputEvent = (InputEvent) AdServicesParcelableUtil.readNullableFromParcel(in, new ReportInteractionInput$$ExternalSyntheticLambda2(creator));
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SourceRegistrationRequest)) {
            return false;
        }
        SourceRegistrationRequest that = (SourceRegistrationRequest) o;
        return Objects.equals(this.mRegistrationUris, that.mRegistrationUris) && Objects.equals(this.mInputEvent, that.mInputEvent);
    }

    public int hashCode() {
        return Objects.hash(this.mRegistrationUris, this.mInputEvent);
    }

    public List<Uri> getRegistrationUris() {
        return this.mRegistrationUris;
    }

    public InputEvent getInputEvent() {
        return this.mInputEvent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, final int flags) {
        Objects.requireNonNull(out);
        out.writeList(this.mRegistrationUris);
        AdServicesParcelableUtil.writeNullableToParcel(out, this.mInputEvent, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.measurement.SourceRegistrationRequest$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((InputEvent) obj).writeToParcel(parcel, flags);
            }
        });
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private InputEvent mInputEvent;
        private final List<Uri> mRegistrationUris;

        public Builder(List<Uri> registrationUris) {
            Objects.requireNonNull(registrationUris);
            if (registrationUris.isEmpty() || registrationUris.size() > 20) {
                throw new IllegalArgumentException(String.format("Requests should have at least 1 and at most %d URIs. Request has %d URIs.", 20, Integer.valueOf(registrationUris.size())));
            }
            for (Uri registrationUri : registrationUris) {
                if (registrationUri.getScheme() == null || !registrationUri.getScheme().equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("registrationUri must have an HTTPS scheme");
                }
            }
            this.mRegistrationUris = registrationUris;
        }

        public Builder setInputEvent(InputEvent inputEvent) {
            this.mInputEvent = inputEvent;
            return this;
        }

        public SourceRegistrationRequest build() {
            return new SourceRegistrationRequest(this);
        }
    }
}
