package android.hardware.fingerprint;

import android.annotation.NonNull;
import android.hardware.biometrics.AuthenticateOptions;
import android.hardware.biometrics.common.AuthenticateReason;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.AnnotationValidations;
import java.lang.annotation.Annotation;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public final class FingerprintAuthenticateOptions implements AuthenticateOptions, Parcelable {
    public static final Parcelable.Creator<FingerprintAuthenticateOptions> CREATOR = new Parcelable.Creator<FingerprintAuthenticateOptions>() { // from class: android.hardware.fingerprint.FingerprintAuthenticateOptions.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FingerprintAuthenticateOptions[] newArray(int size) {
            return new FingerprintAuthenticateOptions[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FingerprintAuthenticateOptions createFromParcel(Parcel in) {
            return new FingerprintAuthenticateOptions(in);
        }
    };
    private String mAttributionTag;
    private final int mDisplayState;
    private final boolean mIgnoreEnrollmentState;
    private String mOpPackageName;
    private int mSensorId;
    private final int mUserId;
    private AuthenticateReason.Vendor mVendorReason;

    /* renamed from: -$$Nest$smdefaultAttributionTag, reason: not valid java name */
    static /* bridge */ /* synthetic */ String m389$$Nest$smdefaultAttributionTag() {
        return defaultAttributionTag();
    }

    /* renamed from: -$$Nest$smdefaultDisplayState, reason: not valid java name */
    static /* bridge */ /* synthetic */ int m390$$Nest$smdefaultDisplayState() {
        return defaultDisplayState();
    }

    /* renamed from: -$$Nest$smdefaultIgnoreEnrollmentState, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m391$$Nest$smdefaultIgnoreEnrollmentState() {
        return defaultIgnoreEnrollmentState();
    }

    /* renamed from: -$$Nest$smdefaultOpPackageName, reason: not valid java name */
    static /* bridge */ /* synthetic */ String m392$$Nest$smdefaultOpPackageName() {
        return defaultOpPackageName();
    }

    /* renamed from: -$$Nest$smdefaultSensorId, reason: not valid java name */
    static /* bridge */ /* synthetic */ int m393$$Nest$smdefaultSensorId() {
        return defaultSensorId();
    }

    /* renamed from: -$$Nest$smdefaultUserId, reason: not valid java name */
    static /* bridge */ /* synthetic */ int m394$$Nest$smdefaultUserId() {
        return defaultUserId();
    }

    /* renamed from: -$$Nest$smdefaultVendorReason, reason: not valid java name */
    static /* bridge */ /* synthetic */ AuthenticateReason.Vendor m395$$Nest$smdefaultVendorReason() {
        return defaultVendorReason();
    }

    private static int defaultUserId() {
        return 0;
    }

    private static int defaultSensorId() {
        return -1;
    }

    private static boolean defaultIgnoreEnrollmentState() {
        return false;
    }

    private static int defaultDisplayState() {
        return 0;
    }

    private static String defaultOpPackageName() {
        return "";
    }

    private static String defaultAttributionTag() {
        return null;
    }

    private static AuthenticateReason.Vendor defaultVendorReason() {
        return null;
    }

    FingerprintAuthenticateOptions(int userId, int sensorId, boolean ignoreEnrollmentState, int displayState, String opPackageName, String attributionTag, AuthenticateReason.Vendor vendorReason) {
        this.mUserId = userId;
        this.mSensorId = sensorId;
        this.mIgnoreEnrollmentState = ignoreEnrollmentState;
        this.mDisplayState = displayState;
        AnnotationValidations.validate(AuthenticateOptions.DisplayState.class, (Annotation) null, this.mDisplayState);
        this.mOpPackageName = opPackageName;
        AnnotationValidations.validate(NonNull.class, (NonNull) null, this.mOpPackageName);
        this.mAttributionTag = attributionTag;
        this.mVendorReason = vendorReason;
    }

    @Override // android.hardware.biometrics.AuthenticateOptions
    public int getUserId() {
        return this.mUserId;
    }

    @Override // android.hardware.biometrics.AuthenticateOptions
    public int getSensorId() {
        return this.mSensorId;
    }

    public boolean isIgnoreEnrollmentState() {
        return this.mIgnoreEnrollmentState;
    }

    @Override // android.hardware.biometrics.AuthenticateOptions
    public int getDisplayState() {
        return this.mDisplayState;
    }

    @Override // android.hardware.biometrics.AuthenticateOptions
    public String getOpPackageName() {
        return this.mOpPackageName;
    }

    @Override // android.hardware.biometrics.AuthenticateOptions
    public String getAttributionTag() {
        return this.mAttributionTag;
    }

    public AuthenticateReason.Vendor getVendorReason() {
        return this.mVendorReason;
    }

    public FingerprintAuthenticateOptions setSensorId(int value) {
        this.mSensorId = value;
        return this;
    }

    public FingerprintAuthenticateOptions setOpPackageName(String value) {
        this.mOpPackageName = value;
        AnnotationValidations.validate(NonNull.class, (NonNull) null, this.mOpPackageName);
        return this;
    }

    public FingerprintAuthenticateOptions setAttributionTag(String value) {
        this.mAttributionTag = value;
        return this;
    }

    public FingerprintAuthenticateOptions setVendorReason(AuthenticateReason.Vendor value) {
        this.mVendorReason = value;
        return this;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FingerprintAuthenticateOptions that = (FingerprintAuthenticateOptions) o;
        if (this.mUserId == that.mUserId && this.mSensorId == that.mSensorId && this.mIgnoreEnrollmentState == that.mIgnoreEnrollmentState && this.mDisplayState == that.mDisplayState && Objects.equals(this.mOpPackageName, that.mOpPackageName) && Objects.equals(this.mAttributionTag, that.mAttributionTag) && Objects.equals(this.mVendorReason, that.mVendorReason)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int _hash = (1 * 31) + this.mUserId;
        return (((((((((((_hash * 31) + this.mSensorId) * 31) + Boolean.hashCode(this.mIgnoreEnrollmentState)) * 31) + this.mDisplayState) * 31) + Objects.hashCode(this.mOpPackageName)) * 31) + Objects.hashCode(this.mAttributionTag)) * 31) + Objects.hashCode(this.mVendorReason);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        byte flg = this.mIgnoreEnrollmentState ? (byte) (0 | 4) : (byte) 0;
        if (this.mAttributionTag != null) {
            flg = (byte) (flg | 32);
        }
        if (this.mVendorReason != null) {
            flg = (byte) (flg | 64);
        }
        dest.writeByte(flg);
        dest.writeInt(this.mUserId);
        dest.writeInt(this.mSensorId);
        dest.writeInt(this.mDisplayState);
        dest.writeString(this.mOpPackageName);
        if (this.mAttributionTag != null) {
            dest.writeString(this.mAttributionTag);
        }
        if (this.mVendorReason != null) {
            dest.writeTypedObject(this.mVendorReason, flags);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    FingerprintAuthenticateOptions(Parcel in) {
        byte flg = in.readByte();
        boolean ignoreEnrollmentState = (flg & 4) != 0;
        int userId = in.readInt();
        int sensorId = in.readInt();
        int displayState = in.readInt();
        String opPackageName = in.readString();
        String attributionTag = (flg & 32) == 0 ? null : in.readString();
        AuthenticateReason.Vendor vendorReason = (flg & 64) == 0 ? null : (AuthenticateReason.Vendor) in.readTypedObject(AuthenticateReason.Vendor.CREATOR);
        this.mUserId = userId;
        this.mSensorId = sensorId;
        this.mIgnoreEnrollmentState = ignoreEnrollmentState;
        this.mDisplayState = displayState;
        AnnotationValidations.validate(AuthenticateOptions.DisplayState.class, (Annotation) null, this.mDisplayState);
        this.mOpPackageName = opPackageName;
        AnnotationValidations.validate(NonNull.class, (NonNull) null, this.mOpPackageName);
        this.mAttributionTag = attributionTag;
        this.mVendorReason = vendorReason;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static final class Builder {
        private String mAttributionTag;
        private long mBuilderFieldsSet = 0;
        private int mDisplayState;
        private boolean mIgnoreEnrollmentState;
        private String mOpPackageName;
        private int mSensorId;
        private int mUserId;
        private AuthenticateReason.Vendor mVendorReason;

        public Builder setUserId(int value) {
            checkNotUsed();
            this.mBuilderFieldsSet |= 1;
            this.mUserId = value;
            return this;
        }

        public Builder setSensorId(int value) {
            checkNotUsed();
            this.mBuilderFieldsSet |= 2;
            this.mSensorId = value;
            return this;
        }

        public Builder setIgnoreEnrollmentState(boolean value) {
            checkNotUsed();
            this.mBuilderFieldsSet |= 4;
            this.mIgnoreEnrollmentState = value;
            return this;
        }

        public Builder setDisplayState(int value) {
            checkNotUsed();
            this.mBuilderFieldsSet |= 8;
            this.mDisplayState = value;
            return this;
        }

        public Builder setOpPackageName(String value) {
            checkNotUsed();
            this.mBuilderFieldsSet |= 16;
            this.mOpPackageName = value;
            return this;
        }

        public Builder setAttributionTag(String value) {
            checkNotUsed();
            this.mBuilderFieldsSet |= 32;
            this.mAttributionTag = value;
            return this;
        }

        public Builder setVendorReason(AuthenticateReason.Vendor value) {
            checkNotUsed();
            this.mBuilderFieldsSet |= 64;
            this.mVendorReason = value;
            return this;
        }

        public FingerprintAuthenticateOptions build() {
            checkNotUsed();
            this.mBuilderFieldsSet |= 128;
            if ((this.mBuilderFieldsSet & 1) == 0) {
                this.mUserId = FingerprintAuthenticateOptions.m394$$Nest$smdefaultUserId();
            }
            if ((this.mBuilderFieldsSet & 2) == 0) {
                this.mSensorId = FingerprintAuthenticateOptions.m393$$Nest$smdefaultSensorId();
            }
            if ((this.mBuilderFieldsSet & 4) == 0) {
                this.mIgnoreEnrollmentState = FingerprintAuthenticateOptions.m391$$Nest$smdefaultIgnoreEnrollmentState();
            }
            if ((this.mBuilderFieldsSet & 8) == 0) {
                this.mDisplayState = FingerprintAuthenticateOptions.m390$$Nest$smdefaultDisplayState();
            }
            if ((this.mBuilderFieldsSet & 16) == 0) {
                this.mOpPackageName = FingerprintAuthenticateOptions.m392$$Nest$smdefaultOpPackageName();
            }
            if ((this.mBuilderFieldsSet & 32) == 0) {
                this.mAttributionTag = FingerprintAuthenticateOptions.m389$$Nest$smdefaultAttributionTag();
            }
            if ((this.mBuilderFieldsSet & 64) == 0) {
                this.mVendorReason = FingerprintAuthenticateOptions.m395$$Nest$smdefaultVendorReason();
            }
            FingerprintAuthenticateOptions o = new FingerprintAuthenticateOptions(this.mUserId, this.mSensorId, this.mIgnoreEnrollmentState, this.mDisplayState, this.mOpPackageName, this.mAttributionTag, this.mVendorReason);
            return o;
        }

        private void checkNotUsed() {
            if ((this.mBuilderFieldsSet & 128) != 0) {
                throw new IllegalStateException("This Builder should not be reused. Use a new Builder instance instead");
            }
        }
    }

    @Deprecated
    private void __metadata() {
    }
}
