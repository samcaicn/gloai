package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioVonrBackoffInfo implements Parcelable {
    public static final Parcelable.Creator<RadioVonrBackoffInfo> CREATOR = new Parcelable.Creator<RadioVonrBackoffInfo>() { // from class: com.oplus.telephony.RadioVonrBackoffInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioVonrBackoffInfo createFromParcel(Parcel in) {
            return new RadioVonrBackoffInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioVonrBackoffInfo[] newArray(int size) {
            return new RadioVonrBackoffInfo[size];
        }
    };
    private int mEarfcn;
    private int mLtePci;
    private int mLteRsrp;
    private int mLteRsrq;
    private int mLteSinr;
    private int mNarfcn;
    private int mNrPci;
    private int mNrRsrp;
    private int mNrSinr;

    public RadioVonrBackoffInfo(int narfcn, int nrPci, int nrRsrp, int nrSinr, int earfcn, int ltePci, int lteRsrp, int lteRsrq, int lteSinr) {
        this.mNarfcn = narfcn;
        this.mNrPci = nrPci;
        this.mNrRsrp = nrRsrp;
        this.mNrSinr = nrSinr;
        this.mEarfcn = earfcn;
        this.mLtePci = ltePci;
        this.mLteRsrp = lteRsrp;
        this.mLteRsrq = lteRsrq;
        this.mLteSinr = lteSinr;
    }

    protected RadioVonrBackoffInfo(Parcel in) {
        this.mNarfcn = in.readInt();
        this.mNrPci = in.readInt();
        this.mNrRsrp = in.readInt();
        this.mNrSinr = in.readInt();
        this.mEarfcn = in.readInt();
        this.mLtePci = in.readInt();
        this.mLteRsrp = in.readInt();
        this.mLteRsrq = in.readInt();
        this.mLteSinr = in.readInt();
    }

    public int getNarfcn() {
        return this.mNarfcn;
    }

    public int getNrPci() {
        return this.mNrPci;
    }

    public int getNrRsrp() {
        return this.mNrRsrp;
    }

    public int getNrSinr() {
        return this.mNrSinr;
    }

    public int getEarfcn() {
        return this.mEarfcn;
    }

    public int getLtePci() {
        return this.mLtePci;
    }

    public int getLteRsrp() {
        return this.mLteRsrp;
    }

    public int getLteRsrq() {
        return this.mLteRsrq;
    }

    public int getLteSinr() {
        return this.mLteSinr;
    }

    public String toString() {
        return "narfcn:" + this.mNarfcn + ", nrPci:" + this.mNrPci + ", nrRsrp:" + this.mNrRsrp + ", nrSinr:" + this.mNrSinr + ", earfcn:" + this.mEarfcn + ", ltePci:" + this.mLtePci + ", lteRsrp:" + this.mLteRsrp + ", lteRsrq:" + this.mLteRsrq + ", lteSinr:" + this.mLteSinr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mNarfcn);
        parcel.writeInt(this.mNrPci);
        parcel.writeInt(this.mNrRsrp);
        parcel.writeInt(this.mNrSinr);
        parcel.writeInt(this.mEarfcn);
        parcel.writeInt(this.mLtePci);
        parcel.writeInt(this.mLteRsrp);
        parcel.writeInt(this.mLteRsrq);
        parcel.writeInt(this.mLteSinr);
    }
}
