package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioTxRxInfo implements Parcelable {
    public static final Parcelable.Creator<RadioTxRxInfo> CREATOR = new Parcelable.Creator<RadioTxRxInfo>() { // from class: com.oplus.telephony.RadioTxRxInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioTxRxInfo createFromParcel(Parcel in) {
            return new RadioTxRxInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioTxRxInfo[] newArray(int size) {
            return new RadioTxRxInfo[size];
        }
    };
    private RadioRxChainInfo mRxChain0;
    private int mRxChain0Valid;
    private RadioRxChainInfo mRxChain1;
    private int mRxChain1Valid;
    private RadioRxChainInfo mRxChain2;
    private int mRxChain2Valid;
    private RadioRxChainInfo mRxChain3;
    private int mRxChain3Valid;
    private RadioTxInfo mTx;
    private int mTxValid;

    public RadioTxRxInfo(int mRxChain0Valid, RadioRxChainInfo mRxChain0, int mRxChain1Valid, RadioRxChainInfo mRxChain1, int mRxChain2Valid, RadioRxChainInfo mRxChain2, int mRxChain3Valid, RadioRxChainInfo mRxChain3, int mTxValid, RadioTxInfo mTx) {
        this.mRxChain0Valid = mRxChain0Valid;
        this.mRxChain0 = mRxChain0;
        this.mRxChain1Valid = mRxChain1Valid;
        this.mRxChain1 = mRxChain1;
        this.mRxChain2Valid = mRxChain2Valid;
        this.mRxChain2 = mRxChain2;
        this.mRxChain3Valid = mRxChain3Valid;
        this.mRxChain3 = mRxChain3;
        this.mTxValid = mTxValid;
        this.mTx = mTx;
    }

    protected RadioTxRxInfo(Parcel in) {
        this.mRxChain0Valid = in.readInt();
        this.mRxChain0 = (RadioRxChainInfo) in.readParcelable(RadioRxChainInfo.class.getClassLoader());
        this.mRxChain1Valid = in.readInt();
        this.mRxChain1 = (RadioRxChainInfo) in.readParcelable(RadioRxChainInfo.class.getClassLoader());
        this.mRxChain2Valid = in.readInt();
        this.mRxChain2 = (RadioRxChainInfo) in.readParcelable(RadioRxChainInfo.class.getClassLoader());
        this.mRxChain3Valid = in.readInt();
        this.mRxChain3 = (RadioRxChainInfo) in.readParcelable(RadioRxChainInfo.class.getClassLoader());
        this.mTxValid = in.readInt();
        this.mTx = (RadioTxInfo) in.readParcelable(RadioTxInfo.class.getClassLoader());
    }

    public int getRxChain0Valid() {
        return this.mRxChain0Valid;
    }

    public int getRxChain1Valid() {
        return this.mRxChain1Valid;
    }

    public int getRxChain2Valid() {
        return this.mRxChain2Valid;
    }

    public int getRxChain3Valid() {
        return this.mRxChain3Valid;
    }

    public int getTxValid() {
        return this.mTxValid;
    }

    public RadioRxChainInfo getRxChain0() {
        return this.mRxChain0;
    }

    public RadioRxChainInfo getRxChain1() {
        return this.mRxChain1;
    }

    public RadioRxChainInfo getRxChain2() {
        return this.mRxChain2;
    }

    public RadioRxChainInfo getRxChain3() {
        return this.mRxChain3;
    }

    public RadioTxInfo getTx() {
        return this.mTx;
    }

    public String toString() {
        return "mRxChain0Valid=" + this.mRxChain0Valid + ", mRxChain0=(" + this.mRxChain0.toString() + "), mRxChain1Valid=" + this.mRxChain1Valid + ", mRxChain1=(" + this.mRxChain1.toString() + ")," + this.mRxChain2Valid + ", mRxChain2=(" + this.mRxChain2.toString() + "), mRxChain3Valid=" + this.mRxChain3Valid + ", mRxChain3=(" + this.mRxChain3.toString() + "),mTxValid=" + this.mTxValid + ", mTx=(" + this.mTx.toString() + ")";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mRxChain0Valid);
        parcel.writeParcelable(this.mRxChain0, i);
        parcel.writeInt(this.mRxChain1Valid);
        parcel.writeParcelable(this.mRxChain1, i);
        parcel.writeInt(this.mRxChain2Valid);
        parcel.writeParcelable(this.mRxChain2, i);
        parcel.writeInt(this.mRxChain3Valid);
        parcel.writeParcelable(this.mRxChain3, i);
        parcel.writeInt(this.mTxValid);
        parcel.writeParcelable(this.mTx, i);
    }
}
