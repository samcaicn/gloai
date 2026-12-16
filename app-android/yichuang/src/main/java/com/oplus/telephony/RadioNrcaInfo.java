package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioNrcaInfo implements Parcelable {
    public static final Parcelable.Creator<RadioNrcaInfo> CREATOR = new Parcelable.Creator<RadioNrcaInfo>() { // from class: com.oplus.telephony.RadioNrcaInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNrcaInfo createFromParcel(Parcel in) {
            return new RadioNrcaInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNrcaInfo[] newArray(int size) {
            return new RadioNrcaInfo[size];
        }
    };
    public static final int DIAGNOSE_NR5G_MAX_LTE_CELLS_NUM = 12;
    public static final int DIAGNOSE_NR5G_MAX_NR5G_CELLS_NUM = 5;
    public ArrayList<RadioNr5gMl1Dlm2CarrierConfig> carrierConfig;
    public byte numCarriers;

    public RadioNrcaInfo(byte numCarriers, ArrayList<RadioNr5gMl1Dlm2CarrierConfig> carrierConfig) {
        this.numCarriers = numCarriers;
        this.carrierConfig = carrierConfig;
    }

    protected RadioNrcaInfo(Parcel in) {
        this.numCarriers = in.readByte();
        this.carrierConfig = new ArrayList<>();
        in.readTypedList(this.carrierConfig, RadioNr5gMl1Dlm2CarrierConfig.CREATOR);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RadioNrcaInfo{numCarriers: " + ((int) this.numCarriers) + ", ");
        if (this.numCarriers > 0) {
            for (int i = 0; i < this.numCarriers; i++) {
                sb.append("ccId: " + ((int) this.carrierConfig.get(i).ccId) + ", ");
                sb.append("sccId: " + ((int) this.carrierConfig.get(i).sccId) + ", ");
                sb.append("pci: " + this.carrierConfig.get(i).pci + ", ");
                sb.append("dlState: " + this.carrierConfig.get(i).dlState + ", ");
                sb.append("dlEarfcn: " + this.carrierConfig.get(i).dlEarfcn + ", ");
                sb.append("band: " + this.carrierConfig.get(i).band + ", ");
                sb.append("dlBandwidth: " + this.carrierConfig.get(i).dlBandwidth + ", ");
                sb.append("ulState: " + this.carrierConfig.get(i).ulState + ", ");
                sb.append("ulBandwith: " + this.carrierConfig.get(i).ulBandwith + "]");
                if (i != this.numCarriers - 1) {
                    sb.append(", ");
                }
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.numCarriers);
        parcel.writeTypedList(this.carrierConfig);
    }
}
