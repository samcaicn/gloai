package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RsmcKeyAuthResult implements Parcelable {
    public static final Parcelable.Creator<RsmcKeyAuthResult> CREATOR = new Parcelable.Creator<RsmcKeyAuthResult>() { // from class: com.oplus.evolution.RsmcKeyAuthResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcKeyAuthResult createFromParcel(Parcel in) {
            return new RsmcKeyAuthResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcKeyAuthResult[] newArray(int size) {
            return new RsmcKeyAuthResult[size];
        }
    };
    private final int code;
    private final String msg;
    private final int remainMsgCount;

    public RsmcKeyAuthResult(int code, int remainMsgCount, String msg) {
        this.code = code;
        this.remainMsgCount = remainMsgCount;
        this.msg = msg;
    }

    protected RsmcKeyAuthResult(Parcel in) {
        this.code = in.readInt();
        this.remainMsgCount = in.readInt();
        this.msg = in.readString16NoHelper();
    }

    public int getCode() {
        return this.code;
    }

    public int getRemainMsgCount() {
        return this.remainMsgCount;
    }

    public String getMsg() {
        return this.msg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.code);
        dest.writeInt(this.remainMsgCount);
        dest.writeString16NoHelper(this.msg);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RsmcKeyAuthResult)) {
            return false;
        }
        RsmcKeyAuthResult that = (RsmcKeyAuthResult) o;
        return this.code == that.code && this.remainMsgCount == that.remainMsgCount && Objects.equals(this.msg, that.msg);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.code), Integer.valueOf(this.remainMsgCount), this.msg);
    }

    public String toString() {
        return "KeyAndAuthResult{code=" + this.code + ", remainMsgCount=" + this.remainMsgCount + ", msg='" + this.msg + "'}";
    }
}
