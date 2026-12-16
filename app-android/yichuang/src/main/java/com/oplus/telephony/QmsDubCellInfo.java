package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class QmsDubCellInfo implements Parcelable {
    public static final Parcelable.Creator<QmsDubCellInfo> CREATOR = new Parcelable.Creator<QmsDubCellInfo>() { // from class: com.oplus.telephony.QmsDubCellInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QmsDubCellInfo createFromParcel(Parcel in) {
            QmsDubCellInfo info = new QmsDubCellInfo();
            info.mCgi = in.readLong();
            info.mArfcn = in.readInt();
            info.mBand = in.readInt();
            info.mPci = in.readInt();
            info.mBitmask = in.readInt();
            info.mPlmn = (QmsFwPlmn) in.readParcelable(QmsFwPlmn.class.getClassLoader());
            return info;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QmsDubCellInfo[] newArray(int size) {
            return new QmsDubCellInfo[size];
        }
    };
    public int mArfcn;
    public int mBand;
    public int mBitmask;
    public long mCgi;
    public int mPci;
    public QmsFwPlmn mPlmn;

    public QmsDubCellInfo(long cgi, int arfcn, int band, int pci, int mask, QmsFwPlmn plmn) {
        this.mCgi = cgi;
        this.mArfcn = arfcn;
        this.mBand = band;
        this.mPci = pci;
        this.mBitmask = mask;
        this.mPlmn = plmn;
    }

    private QmsDubCellInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.mCgi);
        dest.writeInt(this.mArfcn);
        dest.writeInt(this.mBand);
        dest.writeInt(this.mPci);
        dest.writeInt(this.mBitmask);
        dest.writeParcelable(this.mPlmn, flags);
    }
}
