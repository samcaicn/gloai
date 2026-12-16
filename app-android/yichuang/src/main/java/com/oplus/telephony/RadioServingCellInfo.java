package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioServingCellInfo implements Parcelable {
    public static final Parcelable.Creator<RadioServingCellInfo> CREATOR = new Parcelable.Creator<RadioServingCellInfo>() { // from class: com.oplus.telephony.RadioServingCellInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioServingCellInfo createFromParcel(Parcel in) {
            return new RadioServingCellInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioServingCellInfo[] newArray(int size) {
            return new RadioServingCellInfo[size];
        }
    };
    public int arfcn;
    public int band;
    public int bandwidth;
    public long cid;
    public int doppler;
    public int enter_time;
    public byte is_hst_cell;
    public byte is_uli_cell;
    public int mcc;
    public int mnc;
    public int nr5g_scs;
    public int pci;
    public int rat;
    public RadioSignalInfo signalInfo;
    public int tac;
    public int ul_arfcn;
    public int ul_bandwidth;

    public RadioServingCellInfo(int enter_time, int rat, int mcc, int mnc, int tac, long cid, int pci, int band, int arfcn, int bandwidth, RadioSignalInfo signalInfo, int ul_arfcn, int ul_bandwidth, int doppler, int nr5g_scs, byte is_uli_cell, byte is_hst_cell) {
        this.enter_time = enter_time;
        this.rat = rat;
        this.mcc = mcc;
        this.mnc = mnc;
        this.tac = tac;
        this.cid = cid;
        this.pci = pci;
        this.band = band;
        this.arfcn = arfcn;
        this.bandwidth = bandwidth;
        this.signalInfo = signalInfo;
        this.ul_arfcn = ul_arfcn;
        this.ul_bandwidth = ul_bandwidth;
        this.doppler = doppler;
        this.nr5g_scs = nr5g_scs;
        this.is_uli_cell = is_uli_cell;
        this.is_hst_cell = is_hst_cell;
    }

    protected RadioServingCellInfo(Parcel in) {
        this.enter_time = in.readInt();
        this.rat = in.readInt();
        this.mcc = in.readInt();
        this.mnc = in.readInt();
        this.tac = in.readInt();
        this.cid = in.readLong();
        this.pci = in.readInt();
        this.band = in.readInt();
        this.arfcn = in.readInt();
        this.bandwidth = in.readInt();
        this.signalInfo = (RadioSignalInfo) in.readTypedObject(RadioSignalInfo.CREATOR);
        this.ul_arfcn = in.readInt();
        this.ul_bandwidth = in.readInt();
        this.doppler = in.readInt();
        this.nr5g_scs = in.readInt();
        this.is_uli_cell = in.readByte();
        this.is_hst_cell = in.readByte();
    }

    public String toString() {
        return "enter_time=" + this.enter_time + ", rat=" + this.rat + ", mcc=" + this.mcc + ", mnc=" + this.mnc + ", tac=" + this.tac + ", cid=" + this.cid + ", pci=" + this.pci + ", band=" + this.band + ", arfcn=" + this.arfcn + ", bandwidth=" + this.bandwidth + ", signalInfo=" + this.signalInfo + ", ul_arfcn=" + this.ul_arfcn + ", ul_bandwidth=" + this.ul_bandwidth + ", doppler=" + this.doppler + ", nr5g_scs=" + this.nr5g_scs + ", is_uli_cell=" + ((int) this.is_uli_cell) + ", is_hst_cell=" + ((int) this.is_hst_cell);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.enter_time);
        parcel.writeInt(this.rat);
        parcel.writeInt(this.mcc);
        parcel.writeInt(this.mnc);
        parcel.writeInt(this.tac);
        parcel.writeLong(this.cid);
        parcel.writeInt(this.pci);
        parcel.writeInt(this.band);
        parcel.writeInt(this.arfcn);
        parcel.writeInt(this.bandwidth);
        parcel.writeTypedObject(this.signalInfo, i);
        parcel.writeInt(this.ul_arfcn);
        parcel.writeInt(this.ul_bandwidth);
        parcel.writeInt(this.doppler);
        parcel.writeInt(this.nr5g_scs);
        parcel.writeByte(this.is_uli_cell);
        parcel.writeByte(this.is_hst_cell);
    }
}
