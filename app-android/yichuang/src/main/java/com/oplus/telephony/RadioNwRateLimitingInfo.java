package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioNwRateLimitingInfo implements Parcelable {
    public static final Parcelable.Creator<RadioNwRateLimitingInfo> CREATOR = new Parcelable.Creator<RadioNwRateLimitingInfo>() { // from class: com.oplus.telephony.RadioNwRateLimitingInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNwRateLimitingInfo createFromParcel(Parcel in) {
            return new RadioNwRateLimitingInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNwRateLimitingInfo[] newArray(int size) {
            return new RadioNwRateLimitingInfo[size];
        }
    };
    private int ambrDl;
    private int ambrUl;
    private int limitState;
    private int rat;

    public RadioNwRateLimitingInfo(int rat, int limitState, int ambrUl, int ambrDl) {
        this.rat = rat;
        this.limitState = limitState;
        this.ambrUl = ambrUl;
        this.ambrDl = ambrDl;
    }

    protected RadioNwRateLimitingInfo(Parcel in) {
        this.rat = in.readInt();
        this.limitState = in.readInt();
        this.ambrUl = in.readInt();
        this.ambrDl = in.readInt();
    }

    public int getRat() {
        return this.rat;
    }

    public int getLimitState() {
        return this.limitState;
    }

    public int getAmbrUl() {
        return this.ambrUl;
    }

    public int getAmbrDl() {
        return this.ambrDl;
    }

    public String toString() {
        return "rat=" + this.rat + ", limitState=" + this.limitState + ", ambrUl=" + this.ambrUl + ", ambrDl=" + this.ambrDl;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rat);
        parcel.writeInt(this.limitState);
        parcel.writeInt(this.ambrUl);
        parcel.writeInt(this.ambrDl);
    }
}
