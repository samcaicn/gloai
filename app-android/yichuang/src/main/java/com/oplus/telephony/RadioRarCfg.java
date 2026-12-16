package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioRarCfg implements Parcelable {
    public static final Parcelable.Creator<RadioRarCfg> CREATOR = new Parcelable.Creator<RadioRarCfg>() { // from class: com.oplus.telephony.RadioRarCfg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioRarCfg createFromParcel(Parcel in) {
            return new RadioRarCfg(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioRarCfg[] newArray(int size) {
            return new RadioRarCfg[size];
        }
    };
    public int mLteRarFailCnt;
    public int mNrRarFailCnt;

    public RadioRarCfg(int lteRarFailCnt, int nrRarFailCnt) {
        this.mLteRarFailCnt = lteRarFailCnt;
        this.mNrRarFailCnt = nrRarFailCnt;
    }

    protected RadioRarCfg(Parcel in) {
        this.mLteRarFailCnt = in.readInt();
        this.mNrRarFailCnt = in.readInt();
    }

    public String toString() {
        return "[" + this.mLteRarFailCnt + " " + this.mNrRarFailCnt + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mLteRarFailCnt);
        parcel.writeInt(this.mNrRarFailCnt);
    }
}
