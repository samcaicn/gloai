package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioNeighborCellInfo implements Parcelable {
    public static final Parcelable.Creator<RadioNeighborCellInfo> CREATOR = new Parcelable.Creator<RadioNeighborCellInfo>() { // from class: com.oplus.telephony.RadioNeighborCellInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNeighborCellInfo createFromParcel(Parcel in) {
            return new RadioNeighborCellInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNeighborCellInfo[] newArray(int size) {
            return new RadioNeighborCellInfo[size];
        }
    };
    public int arfcn;
    public int pci;
    public int rat;
    public RadioSignalInfo signal_info;

    public RadioNeighborCellInfo(int rat, int arfcn, int pci, RadioSignalInfo signal_info) {
        this.rat = rat;
        this.arfcn = arfcn;
        this.pci = pci;
        this.signal_info = signal_info;
    }

    protected RadioNeighborCellInfo(Parcel in) {
        this.rat = in.readInt();
        this.arfcn = in.readInt();
        this.pci = in.readInt();
        this.signal_info = (RadioSignalInfo) in.readParcelable(RadioSignalInfo.class.getClassLoader());
    }

    public String toString() {
        return "[" + this.rat + " " + this.arfcn + " " + this.pci + " " + this.signal_info + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rat);
        parcel.writeInt(this.arfcn);
        parcel.writeInt(this.pci);
        parcel.writeParcelable(this.signal_info, 0);
    }
}
