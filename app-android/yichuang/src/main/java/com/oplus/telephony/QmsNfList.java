package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class QmsNfList implements Parcelable {
    public static final Parcelable.Creator<QmsNfList> CREATOR = new Parcelable.Creator<QmsNfList>() { // from class: com.oplus.telephony.QmsNfList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QmsNfList createFromParcel(Parcel in) {
            int arfcn = in.readInt();
            int band = in.readInt();
            int plmnSize = in.readInt();
            byte scsType = in.readByte();
            QmsFwPlmn[] plmns = (QmsFwPlmn[]) in.readParcelableArray(QmsFwPlmn.class.getClassLoader());
            return new QmsNfList(arfcn, band, plmnSize, scsType, plmns);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QmsNfList[] newArray(int size) {
            return new QmsNfList[size];
        }
    };
    public int mArfcn;
    public int mBand;
    public QmsFwPlmn[] mPlmn;
    public int mPlmnSize;
    public byte mScsType;

    public QmsNfList(int arfcn, int band, int size, byte type, QmsFwPlmn[] plmn) {
        this.mArfcn = arfcn;
        this.mBand = band;
        this.mPlmnSize = size;
        this.mScsType = type;
        this.mPlmn = plmn;
    }

    private QmsNfList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mArfcn);
        dest.writeInt(this.mBand);
        dest.writeInt(this.mPlmnSize);
        dest.writeByte(this.mScsType);
        dest.writeParcelableArray(this.mPlmn, flags);
    }
}
