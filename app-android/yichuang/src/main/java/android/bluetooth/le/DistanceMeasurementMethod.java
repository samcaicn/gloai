package android.bluetooth.le;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class DistanceMeasurementMethod implements Parcelable {
    public static final Parcelable.Creator<DistanceMeasurementMethod> CREATOR = new Parcelable.Creator<DistanceMeasurementMethod>() { // from class: android.bluetooth.le.DistanceMeasurementMethod.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DistanceMeasurementMethod createFromParcel(Parcel in) {
            return new Builder(in.readInt()).setAzimuthAngleSupported(in.readBoolean()).setAltitudeAngleSupported(in.readBoolean()).build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DistanceMeasurementMethod[] newArray(int size) {
            return new DistanceMeasurementMethod[size];
        }
    };

    @SystemApi
    public static final int DISTANCE_MEASUREMENT_METHOD_AUTO = 0;

    @SystemApi
    public static final int DISTANCE_MEASUREMENT_METHOD_CHANNEL_SOUNDING = 2;

    @SystemApi
    public static final int DISTANCE_MEASUREMENT_METHOD_RSSI = 1;
    private final int mId;
    private final boolean mIsAltitudeAngleSupported;
    private final boolean mIsAzimuthAngleSupported;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    @interface DistanceMeasurementMethodId {
    }

    private DistanceMeasurementMethod(int id, boolean isAzimuthAngleSupported, boolean isAltitudeAngleSupported) {
        this.mId = id;
        this.mIsAzimuthAngleSupported = isAzimuthAngleSupported;
        this.mIsAltitudeAngleSupported = isAltitudeAngleSupported;
    }

    @SystemApi
    public double getId() {
        return this.mId;
    }

    @SystemApi
    public boolean isAzimuthAngleSupported() {
        return this.mIsAzimuthAngleSupported;
    }

    @SystemApi
    public boolean isAltitudeAngleSupported() {
        return this.mIsAltitudeAngleSupported;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mId);
        out.writeBoolean(this.mIsAzimuthAngleSupported);
        out.writeBoolean(this.mIsAltitudeAngleSupported);
    }

    public String toString() {
        return "DistanceMeasurementMethod[id: " + this.mId + ", isAzimuthAngleSupported: " + this.mIsAzimuthAngleSupported + ", isAltitudeAngleSupported: " + this.mIsAltitudeAngleSupported + "]";
    }

    public boolean equals(Object o) {
        if (o == null || !(o instanceof DistanceMeasurementMethod)) {
            return false;
        }
        DistanceMeasurementMethod u = (DistanceMeasurementMethod) o;
        if (this.mId != u.getId()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mId));
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private int mId;
        private boolean mIsAzimuthAngleSupported = false;
        private boolean mIsAltitudeAngleSupported = false;

        public Builder(int id) {
            switch (id) {
                case 0:
                case 1:
                case 2:
                    this.mId = id;
                    return;
                default:
                    throw new IllegalArgumentException("unknown method id " + id);
            }
        }

        @SystemApi
        public Builder setAzimuthAngleSupported(boolean supported) {
            this.mIsAzimuthAngleSupported = supported;
            return this;
        }

        @SystemApi
        public Builder setAltitudeAngleSupported(boolean supported) {
            this.mIsAltitudeAngleSupported = supported;
            return this;
        }

        @SystemApi
        public DistanceMeasurementMethod build() {
            return new DistanceMeasurementMethod(this.mId, this.mIsAzimuthAngleSupported, this.mIsAltitudeAngleSupported);
        }
    }
}
