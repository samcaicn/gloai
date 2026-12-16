package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioIdcOffsetConfig implements Parcelable {
    public static final Parcelable.Creator<RadioIdcOffsetConfig> CREATOR = new Parcelable.Creator<RadioIdcOffsetConfig>() { // from class: com.oplus.telephony.RadioIdcOffsetConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioIdcOffsetConfig createFromParcel(Parcel in) {
            return new RadioIdcOffsetConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioIdcOffsetConfig[] newArray(int size) {
            return new RadioIdcOffsetConfig[size];
        }
    };
    public int mEndFreq;
    public int mOffset;
    public int mStartFreq;
    public int mValid;

    public RadioIdcOffsetConfig(int valid, int startFreq, int endFreq, int offset) {
        this.mValid = valid;
        this.mStartFreq = startFreq;
        this.mEndFreq = endFreq;
        this.mOffset = offset;
    }

    public RadioIdcOffsetConfig(Parcel in) {
        this.mValid = in.readInt();
        this.mStartFreq = in.readInt();
        this.mEndFreq = in.readInt();
        this.mOffset = in.readInt();
    }

    public String toString() {
        return "[" + this.mValid + " " + this.mStartFreq + " " + this.mEndFreq + " " + this.mOffset + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mValid);
        parcel.writeInt(this.mStartFreq);
        parcel.writeInt(this.mEndFreq);
        parcel.writeInt(this.mOffset);
    }
}
