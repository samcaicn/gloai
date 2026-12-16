package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioLteCellInfo implements Parcelable {
    public static final Parcelable.Creator<RadioLteCellInfo> CREATOR = new Parcelable.Creator<RadioLteCellInfo>() { // from class: com.oplus.telephony.RadioLteCellInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioLteCellInfo createFromParcel(Parcel in) {
            return new RadioLteCellInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioLteCellInfo[] newArray(int size) {
            return new RadioLteCellInfo[size];
        }
    };
    int arfcn;
    boolean isAvailable;
    int pci;

    public RadioLteCellInfo(int pci, int arfcn, boolean isAvailable) {
        this.pci = pci;
        this.arfcn = arfcn;
        this.isAvailable = isAvailable;
    }

    public int getPci() {
        return this.pci;
    }

    public void setPci(int pci) {
        this.pci = pci;
    }

    public int getArfcn() {
        return this.arfcn;
    }

    public void setArfcn(int arfcn) {
        this.arfcn = arfcn;
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public RadioLteCellInfo() {
    }

    public RadioLteCellInfo(Parcel in) {
        this.pci = in.readInt();
        this.arfcn = in.readInt();
        this.isAvailable = in.readBoolean();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.pci);
        parcel.writeInt(this.arfcn);
        parcel.writeBoolean(this.isAvailable);
    }
}
