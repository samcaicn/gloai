package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioCellularCellInfos implements Parcelable {
    public static final Parcelable.Creator<RadioCellularCellInfos> CREATOR = new Parcelable.Creator<RadioCellularCellInfos>() { // from class: com.oplus.telephony.RadioCellularCellInfos.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioCellularCellInfos createFromParcel(Parcel in) {
            return new RadioCellularCellInfos(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioCellularCellInfos[] newArray(int size) {
            return new RadioCellularCellInfos[size];
        }
    };
    public RadioNeighborCellInfo[] radioNeighborCellInfos;
    public RadioServingCellInfo radioServingCellInfo;

    public RadioCellularCellInfos(RadioServingCellInfo radioServingCellInfo, RadioNeighborCellInfo[] radioNeighborCellInfos) {
        this.radioServingCellInfo = radioServingCellInfo;
        this.radioNeighborCellInfos = radioNeighborCellInfos;
    }

    protected RadioCellularCellInfos(Parcel in) {
        this.radioServingCellInfo = (RadioServingCellInfo) in.readParcelable(RadioServingCellInfo.class.getClassLoader());
        this.radioNeighborCellInfos = (RadioNeighborCellInfo[]) in.createTypedArray(RadioNeighborCellInfo.CREATOR);
    }

    public String toString() {
        String str = "radioServingCellInfo:" + this.radioServingCellInfo + " ";
        for (int i = 0; i < this.radioNeighborCellInfos.length; i++) {
            str = str + "radioNeighborCellInfos[" + i + "]" + this.radioNeighborCellInfos[i] + ", ";
        }
        return str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.radioServingCellInfo, 0);
        parcel.writeTypedArray(this.radioNeighborCellInfos, i);
    }
}
