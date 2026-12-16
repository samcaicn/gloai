package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class QmsFwPlmn implements Parcelable {
    public static final Parcelable.Creator<QmsFwPlmn> CREATOR = new Parcelable.Creator<QmsFwPlmn>() { // from class: com.oplus.telephony.QmsFwPlmn.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QmsFwPlmn createFromParcel(Parcel in) {
            QmsFwPlmn plmn = new QmsFwPlmn();
            plmn.mMcc = in.readInt();
            plmn.mMnc = in.readInt();
            plmn.mPcsDigit = in.readByte() != 0;
            return plmn;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QmsFwPlmn[] newArray(int size) {
            return new QmsFwPlmn[size];
        }
    };
    public int mMcc;
    public int mMnc;
    public boolean mPcsDigit;

    public QmsFwPlmn(int mcc, int mnc, boolean pcs) {
        this.mMcc = mcc;
        this.mMnc = mnc;
        this.mPcsDigit = pcs;
    }

    private QmsFwPlmn() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mMcc);
        parcel.writeInt(this.mMnc);
        parcel.writeByte(this.mPcsDigit ? (byte) 1 : (byte) 0);
    }
}
