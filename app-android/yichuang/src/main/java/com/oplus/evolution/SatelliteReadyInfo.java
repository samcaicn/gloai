package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class SatelliteReadyInfo implements Parcelable {
    public static final Parcelable.Creator<SatelliteReadyInfo> CREATOR = new Parcelable.Creator() { // from class: com.oplus.evolution.SatelliteReadyInfo.1
        @Override // android.os.Parcelable.Creator
        public SatelliteReadyInfo createFromParcel(Parcel in) {
            return new SatelliteReadyInfo(in);
        }

        @Override // android.os.Parcelable.Creator
        public SatelliteReadyInfo[] newArray(int size) {
            return new SatelliteReadyInfo[size];
        }
    };
    private static final double INVALID = -1.0d;
    public static final int SATELLITE_PREPARE_ERROR_BT = 4;
    public static final int SATELLITE_PREPARE_ERROR_CELULLAR = 3;
    public static final int SATELLITE_PREPARE_ERROR_GPS = 1;
    public static final int SATELLITE_PREPARE_ERROR_NFC = 5;
    public static final int SATELLITE_PREPARE_ERROR_NONE = 0;
    public static final int SATELLITE_PREPARE_ERROR_NOT_SPECIFIC = 100;
    public static final int SATELLITE_PREPARE_ERROR_WIFI = 2;
    private final double mAzimuthAngle;
    private final int mCode;
    private final double mEquipmentAltitude;
    private final double mEquipmentLati;
    private final long mEquipmentLocationTime;
    private final double mEquipmentLong;
    private final double mPitchAngle;
    private final double mSatelliteHeight;
    private final double mSatelliteLati;
    private final double mSatelliteLong;
    private final int mSatelliteMode;
    private final int mSlotId;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface SatelliteReadyErrorCode {
    }

    private SatelliteReadyInfo(int mode, int slotId, int code, long locatiomTime, double satelliteLong, double satelliteLati, double satelliteHeight, double equipmentLong, double equipmentLati, double equipmentAltitude, double azimuthAngle, double pitchAngle) {
        this.mSatelliteMode = mode;
        this.mSlotId = slotId;
        this.mCode = code;
        this.mEquipmentLocationTime = locatiomTime;
        this.mSatelliteLong = satelliteLong;
        this.mSatelliteLati = satelliteLati;
        this.mSatelliteHeight = satelliteHeight;
        this.mEquipmentLong = equipmentLong;
        this.mEquipmentLati = equipmentLati;
        this.mEquipmentAltitude = equipmentAltitude;
        this.mAzimuthAngle = azimuthAngle;
        this.mPitchAngle = pitchAngle;
    }

    public SatelliteReadyInfo(Parcel in) {
        this.mCode = in.readInt();
        this.mSatelliteLong = in.readDouble();
        this.mSatelliteLati = in.readDouble();
        this.mSatelliteHeight = in.readDouble();
        this.mEquipmentLong = in.readDouble();
        this.mEquipmentLati = in.readDouble();
        this.mAzimuthAngle = in.readDouble();
        this.mPitchAngle = in.readDouble();
        this.mSlotId = in.readInt();
        this.mEquipmentAltitude = in.readDouble();
        this.mEquipmentLocationTime = in.readLong();
        this.mSatelliteMode = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mCode);
        out.writeDouble(this.mSatelliteLong);
        out.writeDouble(this.mSatelliteLati);
        out.writeDouble(this.mSatelliteHeight);
        out.writeDouble(this.mEquipmentLong);
        out.writeDouble(this.mEquipmentLati);
        out.writeDouble(this.mAzimuthAngle);
        out.writeDouble(this.mPitchAngle);
        out.writeInt(this.mSlotId);
        out.writeDouble(this.mEquipmentAltitude);
        out.writeLong(this.mEquipmentLocationTime);
        out.writeInt(this.mSatelliteMode);
    }

    public SatelliteReadyInfo(SatelliteReadyInfo s) {
        this.mSatelliteMode = s.mSatelliteMode;
        this.mCode = s.mCode;
        this.mSatelliteLong = s.mSatelliteLong;
        this.mSatelliteLati = s.mSatelliteLati;
        this.mSatelliteHeight = s.mSatelliteHeight;
        this.mEquipmentLong = s.mEquipmentLong;
        this.mEquipmentLati = s.mEquipmentLati;
        this.mAzimuthAngle = s.mAzimuthAngle;
        this.mPitchAngle = s.mPitchAngle;
        this.mSlotId = s.mSlotId;
        this.mEquipmentAltitude = s.mEquipmentAltitude;
        this.mEquipmentLocationTime = s.mEquipmentLocationTime;
    }

    public int getMode() {
        return this.mSatelliteMode;
    }

    public int getSlotId() {
        return this.mSlotId;
    }

    public int getCode() {
        return this.mCode;
    }

    public double getSatelliteLong() {
        return this.mSatelliteLong;
    }

    public double getSatelliteLati() {
        return this.mSatelliteLati;
    }

    public double getSatelliteHeight() {
        return this.mSatelliteHeight;
    }

    public double getEquipmentLong() {
        return this.mEquipmentLong;
    }

    public double getEquipmentLati() {
        return this.mEquipmentLati;
    }

    public double getEquipmentAltitude() {
        return this.mEquipmentAltitude;
    }

    public double getAzimuthAngle() {
        return this.mAzimuthAngle;
    }

    public double getPitchAngle() {
        return this.mPitchAngle;
    }

    public long getEquipmentLocationTime() {
        return this.mEquipmentLocationTime;
    }

    public long getSatelliteMode() {
        return this.mSatelliteMode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Builder {
        private int mSatelliteMode = 0;
        private int mSlotId = -1;
        private int mCode = 100;
        private long mEquipmentLocationTime = -1;
        private double mSatelliteLong = SatelliteReadyInfo.INVALID;
        private double mSatelliteLati = SatelliteReadyInfo.INVALID;
        private double mSatelliteHeight = SatelliteReadyInfo.INVALID;
        private double mEquipmentLong = SatelliteReadyInfo.INVALID;
        private double mEquipmentLati = SatelliteReadyInfo.INVALID;
        private double mEquipmentAltitude = SatelliteReadyInfo.INVALID;
        private double mAzimuthAngle = SatelliteReadyInfo.INVALID;
        private double mPitchAngle = SatelliteReadyInfo.INVALID;

        public Builder setSatelliteMode(int mSatelliteMode) {
            this.mSatelliteMode = mSatelliteMode;
            return this;
        }

        public Builder setSlotId(int mSlotId) {
            this.mSlotId = mSlotId;
            return this;
        }

        public Builder setCode(int mCode) {
            this.mCode = mCode;
            return this;
        }

        public Builder setEquipmentLocationTime(long equipmentLocationTime) {
            this.mEquipmentLocationTime = equipmentLocationTime;
            return this;
        }

        public Builder setSatelliteLong(double satelliteLong) {
            this.mSatelliteLong = satelliteLong;
            return this;
        }

        public Builder setSatelliteLati(double satelliteLati) {
            this.mSatelliteLati = satelliteLati;
            return this;
        }

        public Builder setSatelliteHeight(double satelliteHeight) {
            this.mSatelliteHeight = satelliteHeight;
            return this;
        }

        public Builder setEquipmentLong(double equipmentLong) {
            this.mEquipmentLong = equipmentLong;
            return this;
        }

        public Builder setEquipmentLati(double equipmentLati) {
            this.mEquipmentLati = equipmentLati;
            return this;
        }

        public Builder setEquipmentAltitude(double equipmentAltitude) {
            this.mEquipmentAltitude = equipmentAltitude;
            return this;
        }

        public Builder setAzimuthAngle(double azimuthAngle) {
            this.mAzimuthAngle = azimuthAngle;
            return this;
        }

        public Builder setPitchAngle(double pitchAngle) {
            this.mPitchAngle = pitchAngle;
            return this;
        }

        public SatelliteReadyInfo build() {
            return new SatelliteReadyInfo(this.mSatelliteMode, this.mSlotId, this.mCode, this.mEquipmentLocationTime, this.mSatelliteLong, this.mSatelliteLati, this.mSatelliteHeight, this.mEquipmentLong, this.mEquipmentLati, this.mEquipmentAltitude, this.mAzimuthAngle, this.mPitchAngle);
        }
    }

    public int hashCode() {
        long temp = Double.doubleToLongBits(INVALID);
        int result = (1 * 31) + ((int) ((temp >>> 32) ^ temp));
        long temp2 = Double.doubleToLongBits(this.mAzimuthAngle);
        int result2 = (((result * 31) + ((int) ((temp2 >>> 32) ^ temp2))) * 31) + this.mCode;
        long temp3 = Double.doubleToLongBits(this.mEquipmentAltitude);
        int result3 = (result2 * 31) + ((int) ((temp3 >>> 32) ^ temp3));
        long temp4 = Double.doubleToLongBits(this.mEquipmentLati);
        int result4 = (((result3 * 31) + ((int) ((temp4 >>> 32) ^ temp4))) * 31) + ((int) (this.mEquipmentLocationTime ^ (this.mEquipmentLocationTime >>> 32)));
        long temp5 = Double.doubleToLongBits(this.mEquipmentLong);
        int result5 = (result4 * 31) + ((int) ((temp5 >>> 32) ^ temp5));
        long temp6 = Double.doubleToLongBits(this.mPitchAngle);
        int result6 = (result5 * 31) + ((int) ((temp6 >>> 32) ^ temp6));
        long temp7 = Double.doubleToLongBits(this.mSatelliteHeight);
        int result7 = (result6 * 31) + ((int) ((temp7 >>> 32) ^ temp7));
        long temp8 = Double.doubleToLongBits(this.mSatelliteLati);
        int result8 = (result7 * 31) + ((int) ((temp8 >>> 32) ^ temp8));
        long temp9 = Double.doubleToLongBits(this.mSatelliteLong);
        return (((((result8 * 31) + ((int) ((temp9 >>> 32) ^ temp9))) * 31) + this.mSatelliteMode) * 31) + this.mSlotId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SatelliteReadyInfo other = (SatelliteReadyInfo) obj;
        if (Double.doubleToLongBits(INVALID) == Double.doubleToLongBits(INVALID) && Double.doubleToLongBits(this.mAzimuthAngle) == Double.doubleToLongBits(other.mAzimuthAngle) && this.mCode == other.mCode && Double.doubleToLongBits(this.mEquipmentAltitude) == Double.doubleToLongBits(other.mEquipmentAltitude) && Double.doubleToLongBits(this.mEquipmentLati) == Double.doubleToLongBits(other.mEquipmentLati) && this.mEquipmentLocationTime == other.mEquipmentLocationTime && Double.doubleToLongBits(this.mEquipmentLong) == Double.doubleToLongBits(other.mEquipmentLong) && Double.doubleToLongBits(this.mPitchAngle) == Double.doubleToLongBits(other.mPitchAngle) && Double.doubleToLongBits(this.mSatelliteHeight) == Double.doubleToLongBits(other.mSatelliteHeight) && Double.doubleToLongBits(this.mSatelliteLati) == Double.doubleToLongBits(other.mSatelliteLati) && Double.doubleToLongBits(this.mSatelliteLong) == Double.doubleToLongBits(other.mSatelliteLong) && this.mSatelliteMode == other.mSatelliteMode && this.mSlotId == other.mSlotId) {
            return true;
        }
        return false;
    }

    public String toString() {
        return new StringBuffer("ReadyInfo{").append("mode=").append(this.mSatelliteMode).append("slot=").append(this.mSlotId).append(",code=").append(this.mCode).append(",mEquipmentLocationTime=").append(this.mEquipmentLocationTime).append(",Azimuth=").append(this.mAzimuthAngle).append(",Pitch=").append(this.mPitchAngle).toString();
    }
}
