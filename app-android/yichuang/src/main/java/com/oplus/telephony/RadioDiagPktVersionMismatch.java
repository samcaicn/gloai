package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioDiagPktVersionMismatch implements Parcelable {
    public static final Parcelable.Creator<RadioDiagPktVersionMismatch> CREATOR = new Parcelable.Creator<RadioDiagPktVersionMismatch>() { // from class: com.oplus.telephony.RadioDiagPktVersionMismatch.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioDiagPktVersionMismatch createFromParcel(Parcel in) {
            return new RadioDiagPktVersionMismatch(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioDiagPktVersionMismatch[] newArray(int size) {
            return new RadioDiagPktVersionMismatch[size];
        }
    };
    public int newVersion;
    public int oldVersion;
    public int pktId;
    public int pktType;

    public RadioDiagPktVersionMismatch(int pktType, int pktId, int oldVersion, int newVersion) {
        this.pktType = pktType;
        this.pktId = pktId;
        this.oldVersion = oldVersion;
        this.newVersion = newVersion;
    }

    protected RadioDiagPktVersionMismatch(Parcel in) {
        this.pktType = in.readInt();
        this.pktId = in.readInt();
        this.oldVersion = in.readInt();
        this.newVersion = in.readInt();
    }

    public String toString() {
        return "RadioDiagPktVersionMismatch{ pktType = " + this.pktType + ", pktId = " + this.pktId + ", oldVersion = " + this.oldVersion + ", newVersion = " + this.newVersion + " }";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.pktType);
        parcel.writeInt(this.pktId);
        parcel.writeInt(this.oldVersion);
        parcel.writeInt(this.newVersion);
    }
}
