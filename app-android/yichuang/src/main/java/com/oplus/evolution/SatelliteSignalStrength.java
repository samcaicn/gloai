package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;
import android.telephony.Rlog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class SatelliteSignalStrength implements Parcelable {
    public static final Parcelable.Creator<SatelliteSignalStrength> CREATOR = new Parcelable.Creator() { // from class: com.oplus.evolution.SatelliteSignalStrength.1
        @Override // android.os.Parcelable.Creator
        public SatelliteSignalStrength createFromParcel(Parcel in) {
            return new SatelliteSignalStrength(in);
        }

        @Override // android.os.Parcelable.Creator
        public SatelliteSignalStrength[] newArray(int size) {
            return new SatelliteSignalStrength[size];
        }
    };
    public static final int INVALID = Integer.MAX_VALUE;
    private static final String LOG_TAG = "SatelliteSignalStrength";
    public static final int SIGNAL_STRENGTH_GOOD = 3;
    public static final int SIGNAL_STRENGTH_GREAT = 4;
    public static final int SIGNAL_STRENGTH_MODERATE = 2;
    public static final int SIGNAL_STRENGTH_NONE_OR_UNKNOWN = 0;
    public static final int SIGNAL_STRENGTH_POOR = 1;
    private final int mEcno;
    int mLevel;
    private final int mRscp;
    private final int mRsrp;
    private final int mRsrq;
    private final int mRssi;
    private final int mSnr;
    private final int mSsRsrp;
    private final int mSsRsrq;
    private final int mSsSinr;

    public SatelliteSignalStrength() {
        this.mLevel = 0;
        this.mRssi = Integer.MAX_VALUE;
        this.mSnr = Integer.MAX_VALUE;
        this.mRscp = Integer.MAX_VALUE;
        this.mEcno = Integer.MAX_VALUE;
        this.mRsrq = Integer.MAX_VALUE;
        this.mRsrp = Integer.MAX_VALUE;
        this.mSsRsrq = Integer.MAX_VALUE;
        this.mSsRsrp = Integer.MAX_VALUE;
        this.mSsSinr = Integer.MAX_VALUE;
    }

    public SatelliteSignalStrength(int rssi, int snr, int rscp, int ecno, int rsrq, int rsrp, int ssRsrq, int ssRsrp, int ssSinr) {
        this.mLevel = 0;
        this.mRssi = rssi;
        this.mSnr = snr;
        this.mRscp = rscp;
        this.mEcno = ecno;
        this.mRsrq = rsrq;
        this.mRsrp = rsrp;
        this.mSsRsrq = ssRsrq;
        this.mSsRsrp = ssRsrp;
        this.mSsSinr = ssSinr;
    }

    public SatelliteSignalStrength(Parcel in) {
        this.mLevel = 0;
        this.mRssi = in.readInt();
        this.mSnr = in.readInt();
        this.mRscp = in.readInt();
        this.mEcno = in.readInt();
        this.mRsrq = in.readInt();
        this.mRsrp = in.readInt();
        this.mSsRsrq = in.readInt();
        this.mSsRsrp = in.readInt();
        this.mSsSinr = in.readInt();
        this.mLevel = in.readInt();
    }

    public SatelliteSignalStrength(SatelliteSignalStrength s) {
        this.mLevel = 0;
        this.mRssi = s.getRssi();
        this.mSnr = s.getSnr();
        this.mRscp = s.getRscp();
        this.mEcno = s.getEcno();
        this.mRsrq = s.getRsrq();
        this.mRsrp = s.getRsrp();
        this.mSsRsrq = s.getSsRsrq();
        this.mSsRsrp = s.getSsRsrp();
        this.mSsSinr = s.getSsSinr();
        this.mLevel = s.getLevel();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mRssi);
        out.writeInt(this.mSnr);
        out.writeInt(this.mRscp);
        out.writeInt(this.mEcno);
        out.writeInt(this.mRsrq);
        out.writeInt(this.mRsrp);
        out.writeInt(this.mSsRsrq);
        out.writeInt(this.mSsRsrp);
        out.writeInt(this.mSsSinr);
        out.writeInt(this.mLevel);
    }

    public void updateLevel(int mode, int[] thresholds) {
        switch (mode) {
            case 1:
                this.mLevel = updateTTLevelWithMeasure(this.mRssi, thresholds);
                return;
            case 2:
                this.mLevel = updateBDLevelWithMeasure(this.mRssi, thresholds);
                return;
            default:
                return;
        }
    }

    private int updateBDLevelWithMeasure(int measure, int[] thresholds) {
        return 0;
    }

    private int updateTTLevelWithMeasure(int measure, int[] thresholds) {
        int[] tempThresholds = thresholds;
        if (tempThresholds == null || tempThresholds.length < SatelliteSignalThresholdInfo.TT_THRESHOLDS_INT_DEF.length) {
            tempThresholds = SatelliteSignalThresholdInfo.TT_THRESHOLDS_INT_DEF;
        }
        if (measure >= tempThresholds[0]) {
            return 4;
        }
        if (measure >= tempThresholds[1]) {
            return 3;
        }
        if (measure >= tempThresholds[2]) {
            return 2;
        }
        if (measure < tempThresholds[3]) {
            return 0;
        }
        return 1;
    }

    public int getLevel() {
        return this.mLevel;
    }

    public int getRssi() {
        return this.mRssi;
    }

    public int getSnr() {
        return this.mSnr;
    }

    public int getRscp() {
        return this.mRscp;
    }

    public int getEcno() {
        return this.mEcno;
    }

    public int getRsrq() {
        return this.mRsrq;
    }

    public int getRsrp() {
        return this.mRsrp;
    }

    public int getSsRsrq() {
        return this.mSsRsrq;
    }

    public int getSsRsrp() {
        return this.mSsRsrp;
    }

    public int getSsSinr() {
        return this.mSsSinr;
    }

    public int hashCode() {
        int result = (1 * 31) + this.mEcno;
        return (((((((((((((((((result * 31) + this.mRscp) * 31) + this.mRsrp) * 31) + this.mRsrq) * 31) + this.mRssi) * 31) + this.mSnr) * 31) + this.mSsRsrq) * 31) + this.mSsRsrp) * 31) + this.mSsSinr) * 31) + this.mLevel;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SatelliteSignalStrength other = (SatelliteSignalStrength) obj;
        if (this.mEcno == other.mEcno && this.mRscp == other.mRscp && this.mRsrp == other.mRsrp && this.mRsrq == other.mRsrq && this.mRssi == other.mRssi && this.mSnr == other.mSnr && this.mSsRsrq == other.mSsRsrq && this.mSsRsrp == other.mSsRsrp && this.mSsSinr == other.mSsSinr && this.mLevel == other.mLevel) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "SatelliteSignalStrength [Level=" + this.mLevel + ", Rssi=" + this.mRssi + ", Snr=" + this.mSnr + ", Rscp=" + this.mRscp + ", Ecno=" + this.mEcno + ", Rsrq=" + this.mRsrq + ", Rsrp=" + this.mRsrp + ", SsRsrq=" + this.mSsRsrq + ", SsRsrp=" + this.mSsRsrp + ", SsSinr=" + this.mSsSinr + "]";
    }

    private static void log(String s) {
        Rlog.d(LOG_TAG, s);
    }
}
