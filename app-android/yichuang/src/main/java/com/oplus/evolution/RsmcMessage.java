package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RsmcMessage implements Parcelable {
    public static final Parcelable.Creator<RsmcMessage> CREATOR = new Parcelable.Creator<RsmcMessage>() { // from class: com.oplus.evolution.RsmcMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcMessage createFromParcel(Parcel in) {
            return new RsmcMessage(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcMessage[] newArray(int size) {
            return new RsmcMessage[size];
        }
    };
    private int idx;
    private String message;
    private String[] senderNumber;
    private int simId;
    private int type;

    public RsmcMessage(int type, int idx, String[] senderNumber, String message, int simId) {
        this.type = type;
        this.idx = idx;
        this.senderNumber = senderNumber;
        this.message = message;
        this.simId = simId;
    }

    public RsmcMessage(RsmcMessage msg) {
        this.type = msg.type;
        this.idx = msg.idx;
        this.senderNumber = msg.senderNumber;
        this.message = msg.message;
        this.simId = msg.simId;
    }

    public int getType() {
        return this.type;
    }

    public int getIdx() {
        return this.idx;
    }

    public String[] getSenderNumber() {
        return this.senderNumber;
    }

    public int getSimId() {
        return this.simId;
    }

    public String getMessage() {
        return this.message;
    }

    protected RsmcMessage(Parcel in) {
        this.type = in.readInt();
        this.idx = in.readInt();
        this.senderNumber = in.readStringArray();
        this.message = in.readString16();
        this.simId = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeInt(this.idx);
        dest.writeStringArray(this.senderNumber);
        dest.writeString16(this.message);
        dest.writeInt(this.simId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getStability() {
        return super.getStability();
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RsmcMessage other = (RsmcMessage) obj;
        if (this.type == other.type && this.idx == other.idx && this.senderNumber == other.senderNumber && this.message == other.message) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "Msg [type=" + this.type + ", idx=" + this.idx + "]";
    }
}
