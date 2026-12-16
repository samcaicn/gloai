package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioAsdivState implements Parcelable {
    public static final int ASDIV_STATE_MAX = 100;
    public static final Parcelable.Creator<RadioAsdivState> CREATOR = new Parcelable.Creator<RadioAsdivState>() { // from class: com.oplus.telephony.RadioAsdivState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioAsdivState createFromParcel(Parcel in) {
            return new RadioAsdivState(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioAsdivState[] newArray(int size) {
            return new RadioAsdivState[size];
        }
    };
    public int length;
    public int[] position;
    public int[] rat;
    public int[] sub;

    public RadioAsdivState(int[] rat, int[] sub, int[] position, int length) {
        if (rat.length > 0) {
            this.rat = new int[rat.length];
            for (int i = 0; i < rat.length; i++) {
                this.rat[i] = rat[i];
            }
        } else {
            this.rat = null;
        }
        if (sub.length > 0) {
            this.sub = new int[sub.length];
            for (int i2 = 0; i2 < sub.length; i2++) {
                this.sub[i2] = sub[i2];
            }
        } else {
            this.sub = null;
        }
        if (position.length > 0) {
            this.position = new int[position.length];
            for (int i3 = 0; i3 < position.length; i3++) {
                this.position[i3] = position[i3];
            }
        } else {
            this.position = null;
        }
        this.length = length;
    }

    protected RadioAsdivState(Parcel in) {
        this.rat = new int[in.readInt()];
        in.readIntArray(this.rat);
        this.sub = new int[in.readInt()];
        in.readIntArray(this.sub);
        this.position = new int[in.readInt()];
        in.readIntArray(this.position);
        this.length = in.readInt();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RadioAsdivState{");
        if (this.rat.length > 0) {
            sb.append("[");
            for (int i = 0; i < 100; i++) {
                sb.append(this.rat[i]);
                if (i < 99) {
                    sb.append(", ");
                }
            }
            sb.append("], ");
        }
        if (this.sub.length > 0) {
            sb.append("[");
            for (int i2 = 0; i2 < 100; i2++) {
                sb.append(this.sub[i2]);
                if (i2 < 99) {
                    sb.append(", ");
                }
            }
            sb.append("], ");
        }
        if (this.position.length > 0) {
            sb.append("[");
            for (int i3 = 0; i3 < 100; i3++) {
                sb.append(this.position[i3]);
                if (i3 < 99) {
                    sb.append(", ");
                }
            }
            sb.append("], ");
        }
        sb.append(this.length + "}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rat.length);
        parcel.writeIntArray(this.rat);
        parcel.writeInt(this.sub.length);
        parcel.writeIntArray(this.sub);
        parcel.writeInt(this.position.length);
        parcel.writeIntArray(this.position);
        parcel.writeInt(this.length);
    }
}
