package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class CyberSenseCellBeamInfo implements Parcelable {
    private static final int UNAVAILABLE = -1;
    private int mRsrp;
    private int mRsrq;
    private int mSsbIndex;
    private static final String TAG = CyberSenseCellBeamInfo.class.getSimpleName();
    public static final Parcelable.Creator<CyberSenseCellBeamInfo> CREATOR = new Parcelable.Creator<CyberSenseCellBeamInfo>() { // from class: com.oplus.telephony.CyberSenseCellBeamInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CyberSenseCellBeamInfo createFromParcel(Parcel in) {
            return new CyberSenseCellBeamInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CyberSenseCellBeamInfo[] newArray(int size) {
            return new CyberSenseCellBeamInfo[size];
        }
    };

    public CyberSenseCellBeamInfo() {
    }

    public CyberSenseCellBeamInfo(int ssbIndex, int rsrp, int rsrq) {
        this.mSsbIndex = ssbIndex;
        this.mRsrp = rsrp;
        this.mRsrq = rsrq;
    }

    public CyberSenseCellBeamInfo(Parcel in) {
        this.mSsbIndex = in.readInt();
        this.mRsrp = in.readInt();
        this.mRsrq = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mSsbIndex);
        dest.writeInt(this.mRsrp);
        dest.writeInt(this.mRsrq);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CyberSenseCellBeamInfo that = (CyberSenseCellBeamInfo) o;
        if (this.mSsbIndex == that.mSsbIndex && this.mRsrp == that.mRsrp && this.mRsrq == that.mRsrq) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSsbIndex), Integer.valueOf(this.mRsrp), Integer.valueOf(this.mRsrq));
    }

    public String toString() {
        return "CyberSenseCellBeamInfo{mSsbIndex=" + this.mSsbIndex + ", mRsrp=" + this.mRsrp + ", mRsrq=" + this.mRsrq + '}';
    }

    public int getSsbIndex() {
        return this.mSsbIndex;
    }

    public void setSsbIndex(int index) {
        this.mSsbIndex = index;
    }

    public int getRsrp() {
        return this.mRsrp;
    }

    public void setRsrp(int rsrp) {
        this.mRsrp = rsrp;
    }

    public int getRsrq() {
        return this.mRsrq;
    }

    public void setRsrq(int rsrq) {
        this.mRsrq = rsrq;
    }
}
