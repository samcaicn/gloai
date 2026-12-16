package android.bluetooth.le;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class DistanceMeasurementResult implements Parcelable {
    public static final Parcelable.Creator<DistanceMeasurementResult> CREATOR = new Parcelable.Creator<DistanceMeasurementResult>() { // from class: android.bluetooth.le.DistanceMeasurementResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DistanceMeasurementResult createFromParcel(Parcel in) {
            return new Builder(in.readDouble(), in.readDouble()).setAzimuthAngle(in.readDouble()).setErrorAzimuthAngle(in.readDouble()).setAltitudeAngle(in.readDouble()).setErrorAltitudeAngle(in.readDouble()).setDelaySpreadMeters(in.readDouble()).setConfidenceLevel(in.readDouble()).setDetectedAttackLevel(in.readInt()).setVelocityMetersPerSecond(in.readDouble()).build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DistanceMeasurementResult[] newArray(int size) {
            return new DistanceMeasurementResult[size];
        }
    };

    @SystemApi
    public static final int NADM_ATTACK_IS_EXTREMELY_LIKELY = 6;

    @SystemApi
    public static final int NADM_ATTACK_IS_EXTREMELY_UNLIKELY = 0;

    @SystemApi
    public static final int NADM_ATTACK_IS_LIKELY = 4;

    @SystemApi
    public static final int NADM_ATTACK_IS_POSSIBLE = 3;

    @SystemApi
    public static final int NADM_ATTACK_IS_UNLIKELY = 2;

    @SystemApi
    public static final int NADM_ATTACK_IS_VERY_LIKELY = 5;

    @SystemApi
    public static final int NADM_ATTACK_IS_VERY_UNLIKELY = 1;

    @SystemApi
    public static final int NADM_UNKNOWN = 255;
    private final double mAltitudeAngle;
    private final double mAzimuthAngle;
    private final double mConfidenceLevel;
    private final double mDelaySpreadMeters;
    private final int mDetectedAttackLevel;
    private final double mErrorAltitudeAngle;
    private final double mErrorAzimuthAngle;
    private final double mErrorMeters;
    private final double mMeters;
    private final double mVelocityMetersPerSecond;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    @interface Nadm {
    }

    private DistanceMeasurementResult(double meters, double errorMeters, double azimuthAngle, double errorAzimuthAngle, double altitudeAngle, double errorAltitudeAngle, double delaySpreadMeters, double confidenceLevel, int detectedAttackLevel, double velocityMetersPerSecond) {
        this.mMeters = meters;
        this.mErrorMeters = errorMeters;
        this.mAzimuthAngle = azimuthAngle;
        this.mErrorAzimuthAngle = errorAzimuthAngle;
        this.mAltitudeAngle = altitudeAngle;
        this.mErrorAltitudeAngle = errorAltitudeAngle;
        this.mDelaySpreadMeters = delaySpreadMeters;
        this.mConfidenceLevel = confidenceLevel;
        this.mDetectedAttackLevel = detectedAttackLevel;
        this.mVelocityMetersPerSecond = velocityMetersPerSecond;
    }

    @SystemApi
    public double getResultMeters() {
        return this.mMeters;
    }

    @SystemApi
    public double getErrorMeters() {
        return this.mErrorMeters;
    }

    @SystemApi
    public double getAzimuthAngle() {
        return this.mAzimuthAngle;
    }

    @SystemApi
    public double getErrorAzimuthAngle() {
        return this.mErrorAzimuthAngle;
    }

    @SystemApi
    public double getAltitudeAngle() {
        return this.mAltitudeAngle;
    }

    @SystemApi
    public double getErrorAltitudeAngle() {
        return this.mErrorAltitudeAngle;
    }

    @SystemApi
    public double getDelaySpreadMeters() {
        return this.mDelaySpreadMeters;
    }

    @SystemApi
    public double getConfidenceLevel() {
        return this.mConfidenceLevel;
    }

    @SystemApi
    public int getDetectedAttackLevel() {
        return this.mDetectedAttackLevel;
    }

    @SystemApi
    public double getVelocityMetersPerSecond() {
        return this.mVelocityMetersPerSecond;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeDouble(this.mMeters);
        out.writeDouble(this.mErrorMeters);
        out.writeDouble(this.mAzimuthAngle);
        out.writeDouble(this.mErrorAzimuthAngle);
        out.writeDouble(this.mAltitudeAngle);
        out.writeDouble(this.mErrorAltitudeAngle);
        out.writeDouble(this.mDelaySpreadMeters);
        out.writeDouble(this.mConfidenceLevel);
        out.writeInt(this.mDetectedAttackLevel);
        out.writeDouble(this.mVelocityMetersPerSecond);
    }

    public String toString() {
        return "DistanceMeasurement[meters: " + this.mMeters + ", errorMeters: " + this.mErrorMeters + ", azimuthAngle: " + this.mAzimuthAngle + ", errorAzimuthAngle: " + this.mErrorAzimuthAngle + ", altitudeAngle: " + this.mAltitudeAngle + ", errorAltitudeAngle: " + this.mErrorAltitudeAngle + ", delaySpreadMeters: " + this.mDelaySpreadMeters + ", confidenceLevel: " + this.mConfidenceLevel + ", detectedAttackLevel: " + this.mDetectedAttackLevel + ", velocityMetersPerSecond: " + this.mVelocityMetersPerSecond + "]";
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private double mErrorMeters;
        private double mMeters;
        private double mAzimuthAngle = Double.NaN;
        private double mErrorAzimuthAngle = Double.NaN;
        private double mAltitudeAngle = Double.NaN;
        private double mErrorAltitudeAngle = Double.NaN;
        private double mDelaySpreadMeters = Double.NaN;
        private double mConfidenceLevel = Double.NaN;
        private int mDetectedAttackLevel = 255;
        private double mVelocityMetersPerSecond = Double.NaN;

        public Builder(double meters, double errorMeters) {
            this.mMeters = Double.NaN;
            this.mErrorMeters = Double.NaN;
            if (Double.isNaN(meters) || meters < 0.0d) {
                throw new IllegalArgumentException("meters must be >= 0.0 and not NaN: " + meters);
            }
            if (Double.isNaN(errorMeters) || errorMeters < 0.0d) {
                throw new IllegalArgumentException("errorMeters must be >= 0.0 and not NaN: " + errorMeters);
            }
            this.mMeters = meters;
            this.mErrorMeters = errorMeters;
        }

        @SystemApi
        public Builder setAzimuthAngle(double angle) {
            if (angle > 360.0d || angle < 0.0d) {
                throw new IllegalArgumentException("angle must be in the range from 0.0 to 360.0 : " + angle);
            }
            this.mAzimuthAngle = angle;
            return this;
        }

        @SystemApi
        public Builder setErrorAzimuthAngle(double angle) {
            if (angle > 360.0d || angle < 0.0d) {
                throw new IllegalArgumentException("error angle must be in the range from 0.0 to 360.0 : " + angle);
            }
            this.mErrorAzimuthAngle = angle;
            return this;
        }

        @SystemApi
        public Builder setAltitudeAngle(double angle) {
            if (angle > 90.0d || angle < -90.0d) {
                throw new IllegalArgumentException("angle must be in the range from -90.0 to 90.0 : " + angle);
            }
            this.mAltitudeAngle = angle;
            return this;
        }

        @SystemApi
        public Builder setErrorAltitudeAngle(double angle) {
            if (angle > 180.0d || angle < 0.0d) {
                throw new IllegalArgumentException("error angle must be in the range from 0.0 to 180.0 : " + angle);
            }
            this.mErrorAltitudeAngle = angle;
            return this;
        }

        @SystemApi
        public Builder setDelaySpreadMeters(double delaySpreadMeters) {
            if (delaySpreadMeters < 0.0d) {
                throw new IllegalArgumentException("delaySpreadMeters must be > 0.0");
            }
            this.mDelaySpreadMeters = delaySpreadMeters;
            return this;
        }

        @SystemApi
        public Builder setConfidenceLevel(double confidenceLevel) {
            if (confidenceLevel > 1.0d || confidenceLevel < 0.0d) {
                throw new IllegalArgumentException("error confidenceLevel must be in the range from 0.0 to 100.0 : " + confidenceLevel);
            }
            this.mConfidenceLevel = confidenceLevel;
            return this;
        }

        @SystemApi
        public Builder setDetectedAttackLevel(int detectedAttackLevel) {
            switch (detectedAttackLevel) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 255:
                    this.mDetectedAttackLevel = detectedAttackLevel;
                    return this;
                default:
                    throw new IllegalArgumentException("Invalid value " + detectedAttackLevel);
            }
        }

        @SystemApi
        public Builder setVelocityMetersPerSecond(double velocityMetersPerSecond) {
            this.mVelocityMetersPerSecond = velocityMetersPerSecond;
            return this;
        }

        @SystemApi
        public DistanceMeasurementResult build() {
            return new DistanceMeasurementResult(this.mMeters, this.mErrorMeters, this.mAzimuthAngle, this.mErrorAzimuthAngle, this.mAltitudeAngle, this.mErrorAltitudeAngle, this.mDelaySpreadMeters, this.mConfidenceLevel, this.mDetectedAttackLevel, this.mVelocityMetersPerSecond);
        }
    }
}
