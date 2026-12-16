package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioNrCellInfo implements Parcelable {
    public static final Parcelable.Creator<RadioNrCellInfo> CREATOR = new Parcelable.Creator<RadioNrCellInfo>() { // from class: com.oplus.telephony.RadioNrCellInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNrCellInfo createFromParcel(Parcel in) {
            return new RadioNrCellInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNrCellInfo[] newArray(int size) {
            return new RadioNrCellInfo[size];
        }
    };
    public int arfcn;
    public int band;
    public int bandwidth;
    public int beam;
    public int bler;
    public int pci;
    public int rsrp;
    public int rsrq;
    public int scs;
    public int sinr;

    public RadioNrCellInfo(int band, int bandwidth, int arfcn, int pci, int rsrp, int rsrq, int sinr, int bler, int scs, int beam) {
        this.band = band;
        this.bandwidth = bandwidth;
        this.arfcn = arfcn;
        this.pci = pci;
        this.rsrp = rsrp;
        this.rsrq = rsrq;
        this.sinr = sinr;
        this.bler = bler;
        this.scs = scs;
        this.beam = beam;
    }

    protected RadioNrCellInfo(Parcel in) {
        this.band = in.readInt();
        this.bandwidth = in.readInt();
        this.arfcn = in.readInt();
        this.pci = in.readInt();
        this.rsrp = in.readInt();
        this.rsrq = in.readInt();
        this.sinr = in.readInt();
        this.bler = in.readInt();
        this.scs = in.readInt();
        this.beam = in.readInt();
    }

    public String toString() {
        return "band=" + this.band + ", bandwidth=" + this.bandwidth + ", arfcn=*, pci=*, rsrp=" + this.rsrp + ", rsrq=" + this.rsrq + ", sinr=" + this.sinr + ", bler=" + this.bler + ", scs=" + this.scs + ", beam=" + this.beam;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.band);
        parcel.writeInt(this.bandwidth);
        parcel.writeInt(this.arfcn);
        parcel.writeInt(this.pci);
        parcel.writeInt(this.rsrp);
        parcel.writeInt(this.rsrq);
        parcel.writeInt(this.sinr);
        parcel.writeInt(this.bler);
        parcel.writeInt(this.scs);
        parcel.writeInt(this.beam);
    }
}
