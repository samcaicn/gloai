package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class WifiQoeStatPreData implements Parcelable {
    public static final Parcelable.Creator<WifiQoeStatPreData> CREATOR = new Parcelable.Creator<WifiQoeStatPreData>() { // from class: com.oplus.telephony.WifiQoeStatPreData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WifiQoeStatPreData createFromParcel(Parcel in) {
            return new WifiQoeStatPreData(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WifiQoeStatPreData[] newArray(int size) {
            return new WifiQoeStatPreData[size];
        }
    };
    public String mBssid;
    public int mChload;
    public float mInstantPer;
    public int mL3RxRetry;
    public int mL3RxRetryRate;
    public int mL3RxSuccess;
    public int mL3RxTput;
    public int mL3TxRetry;
    public float mL3TxRetryRate;
    public int mL3TxSuccess;
    public int mL3TxTput;
    public int mLinkLayerTxTotal;
    public double mPreData;
    public int mRssi;
    public int mRtt;
    public int mRunningAppType;
    public int mRxSuccessDiff;
    public int mRxrate;
    public int mTxRetryDiff;
    public int mTxRetryTotal;
    public int mTxSuccessDiff;
    public int mTxSuccessTotal;
    public int mTxrate;

    public WifiQoeStatPreData(String bssid, int rssi, int txRate, int rxRate, int chload, int txSuccessDiff, int txSuccessTotal, int txRetryDiff, int txRetryTotal, int rxSuccessDiff, int l3TxTput, int l3RxTput, int l3TxSuccess, int l3TxRetry, int l3RxSuccess, int l3RxRetry, int l3RxRetryRate, int rtt, int linkLayerTxTotal, int runningAppType, float instantPer, float l3TxRetryRate, double preData) {
        this.mBssid = bssid;
        this.mRssi = rssi;
        this.mTxrate = txRate;
        this.mRxrate = rxRate;
        this.mChload = chload;
        this.mTxSuccessDiff = txSuccessDiff;
        this.mTxSuccessTotal = txSuccessTotal;
        this.mTxRetryDiff = txRetryDiff;
        this.mTxRetryTotal = txRetryTotal;
        this.mRxSuccessDiff = rxSuccessDiff;
        this.mL3TxTput = l3TxTput;
        this.mL3RxTput = l3RxTput;
        this.mL3TxSuccess = l3TxSuccess;
        this.mL3TxRetry = l3TxRetry;
        this.mL3RxSuccess = l3RxSuccess;
        this.mL3RxRetry = l3RxRetry;
        this.mL3RxRetryRate = l3RxRetryRate;
        this.mRtt = rtt;
        this.mLinkLayerTxTotal = linkLayerTxTotal;
        this.mRunningAppType = runningAppType;
        this.mInstantPer = instantPer;
        this.mL3TxRetryRate = l3TxRetryRate;
        this.mPreData = preData;
    }

    public WifiQoeStatPreData(Parcel in) {
        this.mBssid = in.readString();
        this.mRssi = in.readInt();
        this.mTxrate = in.readInt();
        this.mRxrate = in.readInt();
        this.mChload = in.readInt();
        this.mTxSuccessDiff = in.readInt();
        this.mTxSuccessTotal = in.readInt();
        this.mTxRetryDiff = in.readInt();
        this.mTxRetryTotal = in.readInt();
        this.mRxSuccessDiff = in.readInt();
        this.mL3TxTput = in.readInt();
        this.mL3RxTput = in.readInt();
        this.mL3TxSuccess = in.readInt();
        this.mL3TxRetry = in.readInt();
        this.mL3RxSuccess = in.readInt();
        this.mL3RxRetry = in.readInt();
        this.mL3RxRetryRate = in.readInt();
        this.mRtt = in.readInt();
        this.mLinkLayerTxTotal = in.readInt();
        this.mRunningAppType = in.readInt();
        this.mInstantPer = in.readFloat();
        this.mL3TxRetryRate = in.readFloat();
        this.mPreData = in.readDouble();
    }

    public WifiQoeStatPreData() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mBssid);
        dest.writeInt(this.mRssi);
        dest.writeInt(this.mTxrate);
        dest.writeInt(this.mRxrate);
        dest.writeInt(this.mChload);
        dest.writeInt(this.mTxSuccessDiff);
        dest.writeInt(this.mTxSuccessTotal);
        dest.writeInt(this.mTxRetryDiff);
        dest.writeInt(this.mTxRetryTotal);
        dest.writeInt(this.mRxSuccessDiff);
        dest.writeInt(this.mL3TxTput);
        dest.writeInt(this.mL3RxTput);
        dest.writeInt(this.mL3TxSuccess);
        dest.writeInt(this.mL3TxRetry);
        dest.writeInt(this.mL3RxSuccess);
        dest.writeInt(this.mL3RxRetry);
        dest.writeInt(this.mL3RxRetryRate);
        dest.writeInt(this.mRtt);
        dest.writeInt(this.mLinkLayerTxTotal);
        dest.writeInt(this.mRunningAppType);
        dest.writeFloat(this.mInstantPer);
        dest.writeFloat(this.mL3TxRetryRate);
        dest.writeDouble(this.mPreData);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "WifiQoeStatPreData{mBssid=" + this.mBssid + ",mRssi=" + this.mRssi + ",mTxrate=" + this.mTxrate + ",mRxrate=" + this.mRxrate + ",mChload=" + this.mChload + ",mTxSuccessDiff=" + this.mTxSuccessDiff + ",mTxSuccessTotal=" + this.mTxSuccessTotal + ",mTxRetryDiff=" + this.mTxRetryDiff + ",mTxRetryTotal=" + this.mTxRetryTotal + ",mRxSuccessDiff=" + this.mRxSuccessDiff + ",mL3TxTput=" + this.mL3TxTput + ",mL3RxTput=" + this.mL3RxTput + ",mL3TxSuccess=" + this.mL3TxSuccess + ",mL3TxRetry=" + this.mL3TxRetry + ",mL3RxSuccess=" + this.mL3RxSuccess + ",mL3RxRetry=" + this.mL3RxRetry + ",mL3RxRetryRate=" + this.mL3RxRetryRate + ",mRtt=" + this.mRtt + ",mLinkLayerTxTotal=" + this.mLinkLayerTxTotal + ",mRunningAppType=" + this.mRunningAppType + ",mInstantPer=" + this.mInstantPer + ",mL3TxRetryRate=" + this.mL3TxRetryRate + ",mPreData=" + this.mPreData + "}";
    }
}
