package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class CyberSenseCellInfo implements Parcelable {
    public static final int RAT_LTE = 1;
    public static final int RAT_NR = 2;
    public static final int RAT_UNKNOWN = 0;
    public static final int RAT_WIFI = 3;
    private static final int UNAVAILABLE = -1;
    private static final long UNAVAILABLE_LONG = -1;
    private int mArfcn;
    private int mBandWidth;
    private ArrayList<CyberSenseCellBeamInfo> mBeamInfo;
    private int mCa;
    private long mCid;
    private int mDoppler;
    private int mMcc;
    private int mMnc;
    private int mNsa;
    private int mPci;
    private int mRat;
    private int mRsrp;
    private int mRsrq;
    private int mRssi;
    private int mSsbIndex;
    private int mTac;
    private long mTimeStamp;
    private static final String TAG = CyberSenseCellInfo.class.getSimpleName();
    public static final Parcelable.Creator<CyberSenseCellInfo> CREATOR = new Parcelable.Creator<CyberSenseCellInfo>() { // from class: com.oplus.telephony.CyberSenseCellInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CyberSenseCellInfo createFromParcel(Parcel in) {
            return CyberSenseCellInfo.createFromParcelBody(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CyberSenseCellInfo[] newArray(int size) {
            return new CyberSenseCellInfo[size];
        }
    };

    public CyberSenseCellInfo() {
        this.mRat = 0;
        this.mTimeStamp = UNAVAILABLE_LONG;
        this.mCid = UNAVAILABLE_LONG;
        this.mPci = -1;
        this.mMcc = -1;
        this.mMnc = -1;
        this.mTac = -1;
        this.mArfcn = -1;
        this.mBandWidth = -1;
        this.mRsrp = -1;
        this.mRsrq = -1;
        this.mRssi = -1;
        this.mSsbIndex = -1;
        this.mCa = -1;
        this.mNsa = -1;
        this.mDoppler = -1;
        this.mBeamInfo = new ArrayList<>();
    }

    public CyberSenseCellInfo(Parcel in) {
        this.mRat = in.readInt();
        this.mTimeStamp = in.readLong();
        this.mCid = in.readLong();
        this.mPci = in.readInt();
        this.mMcc = in.readInt();
        this.mMnc = in.readInt();
        this.mTac = in.readInt();
        this.mArfcn = in.readInt();
        this.mBandWidth = in.readInt();
        this.mRsrp = in.readInt();
        this.mRsrq = in.readInt();
        this.mRssi = in.readInt();
        this.mSsbIndex = in.readInt();
        this.mCa = in.readInt();
        this.mNsa = in.readInt();
        this.mDoppler = in.readInt();
        this.mBeamInfo = new ArrayList<>();
        in.readTypedList(this.mBeamInfo, CyberSenseCellBeamInfo.CREATOR);
    }

    public CyberSenseCellInfo(int rat, long timeStamp, long cid, int pci, int mcc, int mnc, int tac, int arfcn, int bw, int rsrp, int rsrq, int rssi, int ssbIndex, int isCa, int isNsa, int offset, ArrayList<CyberSenseCellBeamInfo> beamInfos) {
        this.mRat = rat;
        this.mTimeStamp = timeStamp;
        this.mCid = cid;
        this.mPci = pci;
        this.mMcc = mcc;
        this.mMnc = mnc;
        this.mTac = tac;
        this.mArfcn = arfcn;
        this.mBandWidth = bw;
        this.mRsrp = rsrp;
        this.mRsrq = rsrq;
        this.mRssi = rssi;
        this.mSsbIndex = ssbIndex;
        this.mCa = isCa;
        this.mNsa = isNsa;
        this.mDoppler = offset;
        this.mBeamInfo = beamInfos;
    }

    protected static CyberSenseCellInfo createFromParcelBody(Parcel in) {
        return new CyberSenseCellInfo(in);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mRat);
        dest.writeLong(this.mTimeStamp);
        dest.writeLong(this.mCid);
        dest.writeInt(this.mPci);
        dest.writeInt(this.mMcc);
        dest.writeInt(this.mMnc);
        dest.writeInt(this.mTac);
        dest.writeInt(this.mArfcn);
        dest.writeInt(this.mBandWidth);
        dest.writeInt(this.mRsrp);
        dest.writeInt(this.mRsrq);
        dest.writeInt(this.mRssi);
        dest.writeInt(this.mSsbIndex);
        dest.writeInt(this.mCa);
        dest.writeInt(this.mNsa);
        dest.writeInt(this.mDoppler);
        dest.writeTypedList(this.mBeamInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mRat), Long.valueOf(this.mTimeStamp), Long.valueOf(this.mCid), Integer.valueOf(this.mPci), Integer.valueOf(this.mMcc), Integer.valueOf(this.mMnc), Integer.valueOf(this.mTac), Integer.valueOf(this.mArfcn), Integer.valueOf(this.mBandWidth), Integer.valueOf(this.mRsrp), Integer.valueOf(this.mRsrq), Integer.valueOf(this.mRssi), Integer.valueOf(this.mSsbIndex), Integer.valueOf(this.mCa), Integer.valueOf(this.mNsa), Integer.valueOf(this.mDoppler), this.mBeamInfo);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CyberSenseCellInfo)) {
            return false;
        }
        CyberSenseCellInfo cellInfo = (CyberSenseCellInfo) o;
        return this.mRat == cellInfo.mRat && this.mTimeStamp == cellInfo.mTimeStamp && this.mCid == cellInfo.mCid && this.mPci == cellInfo.mPci && this.mMcc == cellInfo.mMcc && this.mMnc == cellInfo.mMnc && this.mTac == cellInfo.mTac && this.mArfcn == cellInfo.mArfcn && this.mBandWidth == cellInfo.mBandWidth && this.mRsrp == cellInfo.mRsrp && this.mRsrq == cellInfo.mRsrq && this.mRssi == cellInfo.mRssi && this.mSsbIndex == cellInfo.mSsbIndex && this.mCa == cellInfo.mCa && this.mNsa == cellInfo.mNsa && this.mDoppler == cellInfo.mDoppler && this.mBeamInfo.equals(cellInfo.mBeamInfo);
    }

    public long getCid() {
        return this.mCid;
    }

    public void setCid(long mCid) {
        this.mCid = mCid;
    }

    public int getPci() {
        return this.mPci;
    }

    public void setPci(int mPci) {
        this.mPci = mPci;
    }

    public int getMcc() {
        return this.mMcc;
    }

    public void setMcc(int mMcc) {
        this.mMcc = mMcc;
    }

    public int getMnc() {
        return this.mMnc;
    }

    public void setMnc(int mMnc) {
        this.mMnc = mMnc;
    }

    public int getTac() {
        return this.mTac;
    }

    public void setTac(int mTac) {
        this.mTac = mTac;
    }

    public int getArfcn() {
        return this.mArfcn;
    }

    public void setArfcn(int mArfcn) {
        this.mArfcn = mArfcn;
    }

    public int getBandWidth() {
        return this.mBandWidth;
    }

    public void setBandWidth(int mBandWidth) {
        this.mBandWidth = mBandWidth;
    }

    public int getRsrp() {
        return this.mRsrp;
    }

    public void setRsrp(int mRsrp) {
        this.mRsrp = mRsrp;
    }

    public int getRsrq() {
        return this.mRsrq;
    }

    public void setRsrq(int mRsrq) {
        this.mRsrq = mRsrq;
    }

    public int getRssi() {
        return this.mRssi;
    }

    public void setRssi(int mRssi) {
        this.mRssi = mRssi;
    }

    public int getIsCA() {
        return this.mCa;
    }

    public void setIsCA(int isCA) {
        this.mCa = isCA;
    }

    public int getIsNsa() {
        return this.mNsa;
    }

    public void setIsNsa(int isNsa) {
        this.mNsa = isNsa;
    }

    public int getDopplerOffset() {
        return this.mDoppler;
    }

    public void setDopplerOffset(int offset) {
        this.mDoppler = offset;
    }

    public int getRat() {
        return this.mRat;
    }

    public void setRat(int mRat) {
        this.mRat = mRat;
    }

    public long getTimeStamp() {
        return this.mTimeStamp;
    }

    public void setTimeStamp(long mTimeStamp) {
        this.mTimeStamp = mTimeStamp;
    }

    public int getSsbIndex() {
        return this.mSsbIndex;
    }

    public void setSsbIndex(int mSsbIndex) {
        this.mSsbIndex = mSsbIndex;
    }

    public ArrayList<CyberSenseCellBeamInfo> getBeamInfo() {
        return this.mBeamInfo;
    }

    public void setBeamInfo(ArrayList<CyberSenseCellBeamInfo> beamInfo) {
        this.mBeamInfo = beamInfo;
    }

    public String toString() {
        return TAG + ":{mRat=" + this.mRat + ",timeStamp=" + this.mTimeStamp + ",mCid=" + this.mCid + ",mPci=" + this.mPci + ",mMcc=" + this.mMcc + ",mMnc=" + this.mMnc + ",mTac=" + this.mTac + ",mArfcn=" + this.mArfcn + ",mBandWidth=" + this.mBandWidth + ",mRsrp=" + this.mRsrp + ",mRsrq=" + this.mRsrq + ",mRssi=" + this.mRssi + ",mSsbIndex=" + this.mSsbIndex + ",isCA=" + this.mCa + ",isNsa=" + this.mNsa + ",dopplerOffset=" + this.mDoppler + "}";
    }
}
