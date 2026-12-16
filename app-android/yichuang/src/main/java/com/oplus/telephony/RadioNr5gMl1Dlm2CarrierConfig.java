package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioNr5gMl1Dlm2CarrierConfig implements Parcelable {
    public static final Parcelable.Creator<RadioNr5gMl1Dlm2CarrierConfig> CREATOR = new Parcelable.Creator<RadioNr5gMl1Dlm2CarrierConfig>() { // from class: com.oplus.telephony.RadioNr5gMl1Dlm2CarrierConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNr5gMl1Dlm2CarrierConfig createFromParcel(Parcel in) {
            return new RadioNr5gMl1Dlm2CarrierConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNr5gMl1Dlm2CarrierConfig[] newArray(int size) {
            return new RadioNr5gMl1Dlm2CarrierConfig[size];
        }
    };
    public int band;
    public byte ccId;
    public int dlBandwidth;
    public int dlEarfcn;
    public int dlState;
    public int pci;
    public byte sccId;
    public int ulBandwith;
    public int ulState;

    public RadioNr5gMl1Dlm2CarrierConfig(byte ccId, byte sccId, int pci, int dlState, int dlEarfcn, int band, int dlBandwidth, int ulState, int ulBandwith) {
        this.ccId = ccId;
        this.sccId = sccId;
        this.pci = pci;
        this.dlState = dlState;
        this.dlEarfcn = dlEarfcn;
        this.band = band;
        this.dlBandwidth = dlBandwidth;
        this.ulState = ulState;
        this.ulBandwith = ulBandwith;
    }

    protected RadioNr5gMl1Dlm2CarrierConfig(Parcel in) {
        this.ccId = in.readByte();
        this.sccId = in.readByte();
        this.pci = in.readInt();
        this.dlState = in.readInt();
        this.dlEarfcn = in.readInt();
        this.band = in.readInt();
        this.dlBandwidth = in.readInt();
        this.ulState = in.readInt();
        this.ulBandwith = in.readInt();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RadioNr5gMl1Dlm2CarrierConfig{ccId: " + ((int) this.ccId) + ", sccId: " + ((int) this.sccId) + ", pci: " + this.pci + ", dlState: " + this.dlState + ", dlEarfcn: " + this.dlEarfcn + ", band: " + this.band + ", dlBandwidth: " + this.dlBandwidth + ",ulState: " + this.ulState + ",ulBandwith: " + this.ulBandwith + "}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.ccId);
        parcel.writeByte(this.sccId);
        parcel.writeInt(this.pci);
        parcel.writeInt(this.dlState);
        parcel.writeInt(this.dlEarfcn);
        parcel.writeInt(this.band);
        parcel.writeInt(this.dlBandwidth);
        parcel.writeInt(this.ulState);
        parcel.writeInt(this.ulBandwith);
    }
}
