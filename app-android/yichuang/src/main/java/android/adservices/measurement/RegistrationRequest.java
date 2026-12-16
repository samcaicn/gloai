package android.adservices.measurement;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.InputEvent;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class RegistrationRequest implements Parcelable {
    public static final Parcelable.Creator<RegistrationRequest> CREATOR = new Parcelable.Creator<RegistrationRequest>() { // from class: android.adservices.measurement.RegistrationRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RegistrationRequest createFromParcel(Parcel in) {
            return new RegistrationRequest(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RegistrationRequest[] newArray(int size) {
            return new RegistrationRequest[size];
        }
    };
    public static final int INVALID = 0;
    public static final int REGISTER_SOURCE = 1;
    public static final int REGISTER_TRIGGER = 2;
    private final String mAdIdValue;
    private final String mAppPackageName;
    private final InputEvent mInputEvent;
    private final boolean mIsAdIdPermissionGranted;
    private final int mRegistrationType;
    private final Uri mRegistrationUri;
    private final long mRequestTime;
    private final String mSdkPackageName;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface RegistrationType {
    }

    private RegistrationRequest(Builder builder) {
        this.mRegistrationType = builder.mRegistrationType;
        this.mRegistrationUri = builder.mRegistrationUri;
        this.mInputEvent = builder.mInputEvent;
        this.mAppPackageName = builder.mAppPackageName;
        this.mSdkPackageName = builder.mSdkPackageName;
        this.mRequestTime = builder.mRequestTime;
        this.mIsAdIdPermissionGranted = builder.mIsAdIdPermissionGranted;
        this.mAdIdValue = builder.mAdIdValue;
    }

    private RegistrationRequest(Parcel in) {
        this.mRegistrationType = in.readInt();
        this.mRegistrationUri = (Uri) Uri.CREATOR.createFromParcel(in);
        this.mAppPackageName = in.readString();
        this.mSdkPackageName = in.readString();
        boolean hasInputEvent = in.readBoolean();
        if (hasInputEvent) {
            this.mInputEvent = (InputEvent) InputEvent.CREATOR.createFromParcel(in);
        } else {
            this.mInputEvent = null;
        }
        this.mRequestTime = in.readLong();
        this.mIsAdIdPermissionGranted = in.readBoolean();
        boolean hasAdIdValue = in.readBoolean();
        if (hasAdIdValue) {
            this.mAdIdValue = in.readString();
        } else {
            this.mAdIdValue = null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Objects.requireNonNull(out);
        out.writeInt(this.mRegistrationType);
        this.mRegistrationUri.writeToParcel(out, flags);
        out.writeString(this.mAppPackageName);
        out.writeString(this.mSdkPackageName);
        if (this.mInputEvent != null) {
            out.writeBoolean(true);
            this.mInputEvent.writeToParcel(out, flags);
        } else {
            out.writeBoolean(false);
        }
        out.writeLong(this.mRequestTime);
        out.writeBoolean(this.mIsAdIdPermissionGranted);
        if (this.mAdIdValue != null) {
            out.writeBoolean(true);
            out.writeString(this.mAdIdValue);
        } else {
            out.writeBoolean(false);
        }
    }

    public int getRegistrationType() {
        return this.mRegistrationType;
    }

    public Uri getRegistrationUri() {
        return this.mRegistrationUri;
    }

    public InputEvent getInputEvent() {
        return this.mInputEvent;
    }

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    public String getSdkPackageName() {
        return this.mSdkPackageName;
    }

    public long getRequestTime() {
        return this.mRequestTime;
    }

    public boolean isAdIdPermissionGranted() {
        return this.mIsAdIdPermissionGranted;
    }

    public String getAdIdValue() {
        return this.mAdIdValue;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mAdIdValue;
        private final String mAppPackageName;
        private InputEvent mInputEvent;
        private boolean mIsAdIdPermissionGranted;
        private final int mRegistrationType;
        private final Uri mRegistrationUri;
        private long mRequestTime;
        private final String mSdkPackageName;

        public Builder(int type, Uri registrationUri, String appPackageName, String sdkPackageName) {
            if (type != 1 && type != 2) {
                throw new IllegalArgumentException("Invalid registrationType");
            }
            Objects.requireNonNull(registrationUri);
            if (registrationUri.getScheme() == null || !registrationUri.getScheme().equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("registrationUri must have an HTTPS scheme");
            }
            Objects.requireNonNull(appPackageName);
            Objects.requireNonNull(sdkPackageName);
            this.mRegistrationType = type;
            this.mRegistrationUri = registrationUri;
            this.mAppPackageName = appPackageName;
            this.mSdkPackageName = sdkPackageName;
        }

        public Builder setInputEvent(InputEvent event) {
            this.mInputEvent = event;
            return this;
        }

        public Builder setRequestTime(long requestTime) {
            this.mRequestTime = requestTime;
            return this;
        }

        public Builder setAdIdPermissionGranted(boolean adIdPermissionGranted) {
            this.mIsAdIdPermissionGranted = adIdPermissionGranted;
            return this;
        }

        public Builder setAdIdValue(String adIdValue) {
            this.mAdIdValue = adIdValue;
            return this;
        }

        public RegistrationRequest build() {
            if (this.mRegistrationType != 1 && this.mRegistrationType != 2) {
                throw new IllegalArgumentException("Invalid registrationType");
            }
            return new RegistrationRequest(this);
        }
    }
}
