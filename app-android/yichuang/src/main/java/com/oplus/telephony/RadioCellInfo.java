package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioCellInfo implements Parcelable {
    public static final Parcelable.Creator<RadioCellInfo> CREATOR = new Parcelable.Creator<RadioCellInfo>() { // from class: com.oplus.telephony.RadioCellInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioCellInfo createFromParcel(Parcel in) {
            return new RadioCellInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioCellInfo[] newArray(int size) {
            return new RadioCellInfo[size];
        }
    };
    public int arfcn;
    public int band;
    public int bandwidth;
    public int cellid;
    public int lac;
    public int mcc;
    public int mnc;
    public int nr5g_scs;
    public int rat;
    public int rrc_status;
    public int rssi;
    public int sinr;
    public int tx_power;

    public RadioCellInfo(int rat, int mcc, int mnc, int lac, int cellid, int arfcn, int band, int rssi, int sinr, int rrc_status, int tx_power, int bandwidth, int nr5g_scs) {
        this.rat = rat;
        this.mcc = mcc;
        this.mnc = mnc;
        this.lac = lac;
        this.cellid = cellid;
        this.arfcn = arfcn;
        this.band = band;
        this.rssi = rssi;
        this.sinr = sinr;
        this.rrc_status = rrc_status;
        this.tx_power = tx_power;
        this.bandwidth = bandwidth;
        this.nr5g_scs = nr5g_scs;
    }

    protected RadioCellInfo(Parcel in) {
        this.rat = in.readInt();
        this.mcc = in.readInt();
        this.mnc = in.readInt();
        this.lac = in.readInt();
        this.cellid = in.readInt();
        this.arfcn = in.readInt();
        this.band = in.readInt();
        this.rssi = in.readInt();
        this.sinr = in.readInt();
        this.rrc_status = in.readInt();
        this.tx_power = in.readInt();
        this.bandwidth = in.readInt();
        this.nr5g_scs = in.readInt();
    }

    public String toString() {
        return "rat=" + this.rat + ", cc=*, nc=*, lac=*, cellid=*, arfcn=*, band=" + this.band + ", rssi=" + this.rssi + ", sinr=" + this.sinr + ", rrc_status" + this.rrc_status + ", tx_power=" + this.tx_power + ", bandwidth=" + this.bandwidth + ", nr5g_scs=" + this.nr5g_scs;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rat);
        parcel.writeInt(this.mcc);
        parcel.writeInt(this.mnc);
        parcel.writeInt(this.lac);
        parcel.writeInt(this.cellid);
        parcel.writeInt(this.arfcn);
        parcel.writeInt(this.band);
        parcel.writeInt(this.rssi);
        parcel.writeInt(this.sinr);
        parcel.writeInt(this.rrc_status);
        parcel.writeInt(this.tx_power);
        parcel.writeInt(this.bandwidth);
        parcel.writeInt(this.nr5g_scs);
    }
}
