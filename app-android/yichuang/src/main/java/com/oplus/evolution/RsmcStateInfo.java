package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RsmcStateInfo implements Parcelable {
    public static final Parcelable.Creator<RsmcStateInfo> CREATOR = new Parcelable.Creator<RsmcStateInfo>() { // from class: com.oplus.evolution.RsmcStateInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcStateInfo createFromParcel(Parcel in) {
            return new RsmcStateInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcStateInfo[] newArray(int size) {
            return new RsmcStateInfo[size];
        }
    };
    private int mAzimuthDelta;
    private int mCnr;
    private int mPitchAngleDelta;
    private int mSateIdx;

    public RsmcStateInfo(int azimuthDelta, int pitchAngleDelta, int cnr, int sateIdx) {
        this.mAzimuthDelta = azimuthDelta;
        this.mPitchAngleDelta = pitchAngleDelta;
        this.mCnr = cnr;
        this.mSateIdx = sateIdx;
    }

    public RsmcStateInfo(RsmcStateInfo info) {
        this.mAzimuthDelta = info.mAzimuthDelta;
        this.mPitchAngleDelta = info.mPitchAngleDelta;
        this.mCnr = info.mCnr;
        this.mSateIdx = info.mSateIdx;
    }

    protected RsmcStateInfo(Parcel in) {
        this.mAzimuthDelta = in.readInt();
        this.mPitchAngleDelta = in.readInt();
        this.mCnr = in.readInt();
        this.mSateIdx = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mAzimuthDelta);
        dest.writeInt(this.mPitchAngleDelta);
        dest.writeInt(this.mCnr);
        dest.writeInt(this.mSateIdx);
    }

    public int getAzimuthDelta() {
        return this.mAzimuthDelta;
    }

    public int getPitchAngleDelta() {
        return this.mPitchAngleDelta;
    }

    public int getCnr() {
        return this.mCnr;
    }

    public int getSateIdx() {
        return this.mSateIdx;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getStability() {
        return super.getStability();
    }

    public int hashCode() {
        int result = (1 * 31) + this.mAzimuthDelta;
        return (((((result * 31) + this.mPitchAngleDelta) * 31) + this.mCnr) * 31) + this.mSateIdx;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RsmcStateInfo other = (RsmcStateInfo) obj;
        if (this.mAzimuthDelta == other.mAzimuthDelta && this.mPitchAngleDelta == other.mPitchAngleDelta && this.mCnr == other.mCnr && this.mSateIdx == other.mSateIdx) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "StateInfo [Azimuth=" + this.mAzimuthDelta + ", Pitch=" + this.mPitchAngleDelta + ", Cnr=" + this.mCnr + ", SateIdx=" + this.mSateIdx + "]";
    }
}
