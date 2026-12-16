package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioNasSysInfo implements Parcelable {
    public static final Parcelable.Creator<RadioNasSysInfo> CREATOR = new Parcelable.Creator<RadioNasSysInfo>() { // from class: com.oplus.telephony.RadioNasSysInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNasSysInfo createFromParcel(Parcel in) {
            return new RadioNasSysInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNasSysInfo[] newArray(int size) {
            return new RadioNasSysInfo[size];
        }
    };
    public int lteRegDomain;
    public byte lteRejCause;
    public boolean voiceSupportOnLte;

    public RadioNasSysInfo(int lteRegDomain, byte lteRejCause, boolean voiceSupportOnLte) {
        this.lteRegDomain = lteRegDomain;
        this.lteRejCause = lteRejCause;
        this.voiceSupportOnLte = voiceSupportOnLte;
    }

    protected RadioNasSysInfo(Parcel in) {
        this.lteRegDomain = in.readInt();
        this.lteRejCause = in.readByte();
        this.voiceSupportOnLte = in.readBoolean();
    }

    public String toString() {
        return "RadioNasSysInfo{ lteRegDomain = " + this.lteRegDomain + ", lteRejCause = " + ((int) this.lteRejCause) + ", voiceSupportOnLte = " + this.voiceSupportOnLte + " }";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.lteRegDomain);
        parcel.writeByte(this.lteRejCause);
        parcel.writeBoolean(this.voiceSupportOnLte);
    }
}
