package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class SubsysRadioTxInfo2 implements Parcelable {
    public static final Parcelable.Creator<SubsysRadioTxInfo2> CREATOR = new Parcelable.Creator<SubsysRadioTxInfo2>() { // from class: com.oplus.telephony.SubsysRadioTxInfo2.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubsysRadioTxInfo2 createFromParcel(Parcel in) {
            return new SubsysRadioTxInfo2(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubsysRadioTxInfo2[] newArray(int size) {
            return new SubsysRadioTxInfo2[size];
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
    public int rxState;
    public int scs;
    public int startRb;
    public int subband;
    public int txParam1;
    public int txParam2;
    public int txParam3;
    public int txParam4;
    public int txParam5;
    public int txRoute;
    public int txState;
    public int ulChannel;
    public int waveform;

    public SubsysRadioTxInfo2(int radioTech, int band, int bandwidth, int ulChannel, int dlChannel, int dbm, int onOff, int ant, int startRb, int rbNumber, int subband, int paIndex, int dutycycle, int waveform, int modulation, int scs, int txRoute, int txState, int rxState, int tP1, int tP2, int tP3, int tP4, int tP5) {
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
        this.txRoute = txRoute;
        this.txState = txState;
        this.rxState = rxState;
        this.txParam1 = tP1;
        this.txParam2 = tP2;
        this.txParam3 = tP3;
        this.txParam4 = tP4;
        this.txParam5 = tP5;
    }

    public SubsysRadioTxInfo2(Parcel in) {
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
        this.txRoute = in.readInt();
        this.txState = in.readInt();
        this.rxState = in.readInt();
        this.txParam1 = in.readInt();
        this.txParam2 = in.readInt();
        this.txParam3 = in.readInt();
        this.txParam4 = in.readInt();
        this.txParam5 = in.readInt();
    }

    public String toString() {
        return "[" + this.radioTech + " " + this.band + " " + this.subband + " " + this.bandwidth + " " + this.ulChannel + " " + this.dlChannel + " " + this.dbm + " " + this.onOff + " " + this.ant + " " + this.paIndex + " " + this.dutycycle + " " + this.waveform + " " + this.modulation + " " + this.scs + " " + this.txRoute + " " + this.txState + " " + this.rxState + " " + this.txParam1 + " " + this.txParam2 + " " + this.txParam3 + " " + this.txParam4 + " " + this.txParam5 + "]";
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
        parcel.writeInt(this.txRoute);
        parcel.writeInt(this.txState);
        parcel.writeInt(this.rxState);
        parcel.writeInt(this.txParam1);
        parcel.writeInt(this.txParam2);
        parcel.writeInt(this.txParam3);
        parcel.writeInt(this.txParam4);
        parcel.writeInt(this.txParam5);
    }
}
