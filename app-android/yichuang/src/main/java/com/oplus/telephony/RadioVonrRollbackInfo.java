package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioVonrRollbackInfo implements Parcelable {
    public static final Parcelable.Creator<RadioVonrRollbackInfo> CREATOR = new Parcelable.Creator<RadioVonrRollbackInfo>() { // from class: com.oplus.telephony.RadioVonrRollbackInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioVonrRollbackInfo createFromParcel(Parcel in) {
            return new RadioVonrRollbackInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioVonrRollbackInfo[] newArray(int size) {
            return new RadioVonrRollbackInfo[size];
        }
    };
    private int mNarfcn;
    private int mNrPci;
    private int mNrRsrp;
    private int mNrSinr;

    public RadioVonrRollbackInfo(int narfcn, int nrPci, int nrRsrp, int nrSinr) {
        this.mNarfcn = narfcn;
        this.mNrPci = nrPci;
        this.mNrRsrp = nrRsrp;
        this.mNrSinr = nrSinr;
    }

    protected RadioVonrRollbackInfo(Parcel in) {
        this.mNarfcn = in.readInt();
        this.mNrPci = in.readInt();
        this.mNrRsrp = in.readInt();
        this.mNrSinr = in.readInt();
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

    public String toString() {
        return "narfcn:" + this.mNarfcn + ", nrPci:" + this.mNrPci + ", nrRsrp:" + this.mNrRsrp + ", nrSinr:" + this.mNrSinr;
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
    }
}
