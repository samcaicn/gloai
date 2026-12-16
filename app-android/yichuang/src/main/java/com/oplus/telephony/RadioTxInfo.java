package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioTxInfo implements Parcelable {
    public static final Parcelable.Creator<RadioTxInfo> CREATOR = new Parcelable.Creator<RadioTxInfo>() { // from class: com.oplus.telephony.RadioTxInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioTxInfo createFromParcel(Parcel in) {
            return new RadioTxInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioTxInfo[] newArray(int size) {
            return new RadioTxInfo[size];
        }
    };
    private int mIsInTraffic;
    private int mTxPwr;

    public RadioTxInfo(int mIsInTraffic, int mTxPwr) {
        this.mIsInTraffic = mIsInTraffic;
        this.mTxPwr = mTxPwr;
    }

    protected RadioTxInfo(Parcel in) {
        this.mIsInTraffic = in.readInt();
        this.mTxPwr = in.readInt();
    }

    public int getIsInTraffic() {
        return this.mIsInTraffic;
    }

    public int getTxPwr() {
        return this.mTxPwr;
    }

    public String toString() {
        return "mIsInTraffic=" + this.mIsInTraffic + ", mTxPwr=" + this.mTxPwr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mIsInTraffic);
        parcel.writeInt(this.mTxPwr);
    }
}
