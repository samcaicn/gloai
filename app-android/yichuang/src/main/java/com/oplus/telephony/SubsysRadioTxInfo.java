package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class SubsysRadioTxInfo implements Parcelable {
    public static final Parcelable.Creator<SubsysRadioTxInfo> CREATOR = new Parcelable.Creator<SubsysRadioTxInfo>() { // from class: com.oplus.telephony.SubsysRadioTxInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubsysRadioTxInfo createFromParcel(Parcel in) {
            return new SubsysRadioTxInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubsysRadioTxInfo[] newArray(int size) {
            return new SubsysRadioTxInfo[size];
        }
    };
    public int ant;
    public int band;
    public int bandwidth;
    public int dbm;
    public int dlChannel;
    public int dutycycle;
    public int modulation;
    public int onOff;
    public int paIndex;
    public int radioTech;
    public int rbNumber;
    public int scs;
    public int startRb;
    public int subband;
    public int ulChannel;
    public int waveform;

    public SubsysRadioTxInfo(int radioTech, int band, int bandwidth, int ulChannel, int dlChannel, int dbm, int onOff, int ant, int startRb, int rbNumber, int subband, int paIndex, int dutycycle, int waveform, int modulation, int scs) {
        this.radioTech = radioTech;
        this.band = band;
        this.bandwidth = bandwidth;
        this.ulChannel = ulChannel;
        this.dlChannel = dlChannel;
        this.dbm = dbm;
        this.onOff = onOff;
        this.ant = ant;
        this.startRb = startRb;
        this.rbNumber = rbNumber;
        this.subband = subband;
        this.paIndex = paIndex;
        this.dutycycle = dutycycle;
        this.waveform = waveform;
        this.modulation = modulation;
        this.scs = scs;
    }

    public SubsysRadioTxInfo(Parcel in) {
        this.radioTech = in.readInt();
        this.band = in.readInt();
        this.bandwidth = in.readInt();
        this.ulChannel = in.readInt();
        this.dlChannel = in.readInt();
        this.dbm = in.readInt();
        this.onOff = in.readInt();
        this.ant = in.readInt();
        this.startRb = in.readInt();
        this.rbNumber = in.readInt();
        this.subband = in.readInt();
        this.paIndex = in.readInt();
        this.dutycycle = in.readInt();
        this.waveform = in.readInt();
        this.modulation = in.readInt();
        this.scs = in.readInt();
    }

    public String toString() {
        return "[" + this.radioTech + " " + this.band + " " + this.subband + " " + this.bandwidth + " " + this.ulChannel + " " + this.dlChannel + " " + this.dbm + " " + this.onOff + " " + this.ant + " " + this.paIndex + " " + this.dutycycle + " " + this.waveform + " " + this.modulation + " " + this.scs + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.radioTech);
        parcel.writeInt(this.band);
        parcel.writeInt(this.bandwidth);
        parcel.writeInt(this.ulChannel);
        parcel.writeInt(this.dlChannel);
        parcel.writeInt(this.dbm);
        parcel.writeInt(this.onOff);
        parcel.writeInt(this.ant);
        parcel.writeInt(this.startRb);
        parcel.writeInt(this.rbNumber);
        parcel.writeInt(this.subband);
        parcel.writeInt(this.paIndex);
        parcel.writeInt(this.dutycycle);
        parcel.writeInt(this.waveform);
        parcel.writeInt(this.modulation);
        parcel.writeInt(this.scs);
    }
}
