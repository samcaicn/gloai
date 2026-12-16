package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class SatelliteServiceState implements Parcelable {
    public static final int CAUSE_TYPE_3GPP = 0;
    public static final int CAUSE_TYPE_VND = 1;
    public static final Parcelable.Creator<SatelliteServiceState> CREATOR = new Parcelable.Creator() { // from class: com.oplus.evolution.SatelliteServiceState.1
        @Override // android.os.Parcelable.Creator
        public SatelliteServiceState createFromParcel(Parcel in) {
            return new SatelliteServiceState(in);
        }

        @Override // android.os.Parcelable.Creator
        public SatelliteServiceState[] newArray(int size) {
            return new SatelliteServiceState[size];
        }
    };
    public static final int INVALID = -1;
    public static final int STATE_IN_SERVICE = 0;
    public static final int STATE_IN_SERVICE_LOCAL = 1;
    public static final int STATE_IN_SERVICE_ROAMING = 5;
    public static final int STATE_NOT_REG_AND_SEARCHING = 0;
    public static final int STATE_OUT_OF_SERVICE = 1;
    public static final int STATE_REG_DENIED = 3;
    public static final int STATE_SEARCHING = 2;
    public static final int STATE_UNKNOW = 4;
    private int mArfcn;
    private int mBmId;
    private long mBmLat;
    private long mBmLong;
    private int mCauseType;
    private int mCi;
    private int mLac;
    private int mRegState;
    private int mRejectCause;

    public SatelliteServiceState() {
        this.mRegState = -1;
        this.mLac = -1;
        this.mCi = -1;
        this.mArfcn = -1;
        this.mBmId = -1;
        this.mBmLong = -1L;
        this.mBmLat = -1L;
        this.mCauseType = -1;
        this.mRejectCause = -1;
    }

    public SatelliteServiceState(int regState, int lac, int ci, int arfcn, int bmId, long bmLong, long bmLat, int causeType, int rejectCause) {
        this.mRegState = regState;
        this.mLac = lac;
        this.mCi = ci;
        this.mArfcn = arfcn;
        this.mBmId = bmId;
        this.mBmLong = bmLong;
        this.mBmLat = bmLat;
        this.mCauseType = causeType;
        this.mRejectCause = rejectCause;
    }

    public SatelliteServiceState(Parcel in) {
        this.mRegState = in.readInt();
        this.mLac = in.readInt();
        this.mCi = in.readInt();
        this.mArfcn = in.readInt();
        this.mBmId = in.readInt();
        this.mBmLong = in.readLong();
        this.mBmLat = in.readLong();
        this.mCauseType = in.readInt();
        this.mRejectCause = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mRegState);
        out.writeInt(this.mLac);
        out.writeInt(this.mCi);
        out.writeInt(this.mArfcn);
        out.writeInt(this.mBmId);
        out.writeLong(this.mBmLong);
        out.writeLong(this.mBmLat);
        out.writeInt(this.mCauseType);
        out.writeInt(this.mRejectCause);
    }

    public SatelliteServiceState(SatelliteServiceState s) {
        this.mRegState = s.getRegState();
        this.mLac = s.getLac();
        this.mCi = s.getCi();
        this.mArfcn = s.getArfcn();
        this.mBmId = s.getBmId();
        this.mBmLong = s.getBmLong().longValue();
        this.mBmLat = s.getBmLat().longValue();
        this.mCauseType = s.getCauseType();
        this.mRejectCause = s.getRejectCause();
    }

    public int getRegState() {
        return this.mRegState;
    }

    public int getLac() {
        return this.mLac;
    }

    public int getCi() {
        return this.mCi;
    }

    public int getArfcn() {
        return this.mArfcn;
    }

    public int getBmId() {
        return this.mBmId;
    }

    public Long getBmLong() {
        return Long.valueOf(this.mBmLong);
    }

    public Long getBmLat() {
        return Long.valueOf(this.mBmLat);
    }

    public int getCauseType() {
        return this.mCauseType;
    }

    public int getRejectCause() {
        return this.mRejectCause;
    }

    public void setRegState(int mRegState) {
        this.mRegState = mRegState;
    }

    public void setLac(int mLac) {
        this.mLac = mLac;
    }

    public void setCi(int mCi) {
        this.mCi = mCi;
    }

    public void setArfcn(int mArfcn) {
        this.mArfcn = mArfcn;
    }

    public void setBmId(int mBmId) {
        this.mBmId = mBmId;
    }

    public void setBmLong(int mBmLong) {
        this.mBmLong = mBmLong;
    }

    public void setBmLat(int mBmLat) {
        this.mBmLat = mBmLat;
    }

    public void setCauseType(int causeType) {
        this.mCauseType = causeType;
    }

    public void setRejectCause(int rejectCause) {
        this.mRejectCause = rejectCause;
    }

    public int getState() {
        switch (this.mRegState) {
            case 1:
            case 5:
                return 0;
            default:
                return 1;
        }
    }

    public boolean isInservice() {
        return getState() == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int hashCode() {
        int result = (1 * 31) + this.mArfcn;
        return (((((((((((((((result * 31) + this.mBmId) * 31) + ((int) (this.mBmLat ^ (this.mBmLat >>> 32)))) * 31) + ((int) (this.mBmLong ^ (this.mBmLong >>> 32)))) * 31) + this.mCauseType) * 31) + this.mCi) * 31) + this.mLac) * 31) + this.mRegState) * 31) + this.mRejectCause;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SatelliteServiceState other = (SatelliteServiceState) obj;
        if (this.mArfcn == other.mArfcn && this.mBmId == other.mBmId && this.mBmLat == other.mBmLat && this.mBmLong == other.mBmLong && this.mCauseType == other.mCauseType && this.mCi == other.mCi && this.mLac == other.mLac && this.mRegState == other.mRegState && this.mRejectCause == other.mRejectCause) {
            return true;
        }
        return false;
    }

    public String toString() {
        return new StringBuffer("Ss{").append("InService=").append(isInservice()).append(",Lac=").append(this.mLac).append(",Ci=").append(this.mCi).append(",Arfcn=").append(this.mArfcn).append(",BmId=").append(this.mBmId).append(",BmLat=").append(this.mBmLat).append(",BmLong=").append(this.mBmLong).append(",RejectCause=" + this.mRejectCause).toString();
    }
}
