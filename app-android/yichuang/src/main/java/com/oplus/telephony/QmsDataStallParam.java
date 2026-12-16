package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class QmsDataStallParam implements Parcelable {
    public static final Parcelable.Creator<QmsDataStallParam> CREATOR = new Parcelable.Creator<QmsDataStallParam>() { // from class: com.oplus.telephony.QmsDataStallParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QmsDataStallParam createFromParcel(Parcel in) {
            QmsDataStallParam param = new QmsDataStallParam();
            param.mExpectedPacketCount = in.readInt();
            param.mExpectedDataRate = in.readInt();
            param.mLostPacketCount = in.readInt();
            param.mMeasureInterval = in.readInt();
            param.mDataStallStatus = in.readByte() != 0;
            param.mTrafficDirection = QmsTrafficDirection.values()[in.readInt()];
            param.mApplicationType = QmsApplicationType.values()[in.readInt()];
            return param;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QmsDataStallParam[] newArray(int size) {
            return new QmsDataStallParam[size];
        }
    };
    public QmsApplicationType mApplicationType;
    public boolean mDataStallStatus;
    public int mExpectedDataRate;
    public int mExpectedPacketCount;
    public int mLostPacketCount;
    public int mMeasureInterval;
    public QmsTrafficDirection mTrafficDirection;

    public QmsDataStallParam(int epc, int edr, int lpc, int mi, boolean state, QmsTrafficDirection td, QmsApplicationType apptype) {
        this.mExpectedPacketCount = epc;
        this.mExpectedDataRate = edr;
        this.mLostPacketCount = lpc;
        this.mMeasureInterval = mi;
        this.mDataStallStatus = state;
        this.mTrafficDirection = td;
        this.mApplicationType = apptype;
    }

    private QmsDataStallParam() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mExpectedPacketCount);
        parcel.writeInt(this.mExpectedDataRate);
        parcel.writeInt(this.mLostPacketCount);
        parcel.writeInt(this.mMeasureInterval);
        parcel.writeByte(this.mDataStallStatus ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mTrafficDirection.ordinal());
        parcel.writeInt(this.mApplicationType.ordinal());
    }
}
