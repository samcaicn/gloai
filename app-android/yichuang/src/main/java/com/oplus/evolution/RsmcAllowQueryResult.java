package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RsmcAllowQueryResult implements Parcelable {
    public static final Parcelable.Creator<RsmcAllowQueryResult> CREATOR = new Parcelable.Creator<RsmcAllowQueryResult>() { // from class: com.oplus.evolution.RsmcAllowQueryResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcAllowQueryResult createFromParcel(Parcel in) {
            return new RsmcAllowQueryResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcAllowQueryResult[] newArray(int size) {
            return new RsmcAllowQueryResult[size];
        }
    };
    private int cause;
    private int code;
    private int extra;

    public RsmcAllowQueryResult() {
    }

    public RsmcAllowQueryResult(int code, int cause, int extra) {
        this.code = code;
        this.cause = cause;
        this.extra = extra;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setCause(int cause) {
        this.cause = cause;
    }

    public void setExtra(int extra) {
        this.extra = extra;
    }

    protected RsmcAllowQueryResult(Parcel in) {
        this.code = in.readInt();
        this.cause = in.readInt();
        this.extra = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.code);
        dest.writeInt(this.cause);
        dest.writeInt(this.extra);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.code;
    }

    public int getCause() {
        return this.cause;
    }

    public int getExtra() {
        return this.extra;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RsmcAllowQueryResult)) {
            return false;
        }
        RsmcAllowQueryResult that = (RsmcAllowQueryResult) o;
        return this.code == that.code && this.cause == that.cause && this.extra == that.extra;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.code), Integer.valueOf(this.cause), Integer.valueOf(this.extra));
    }

    public String toString() {
        return "AllowQueryResult{code=" + this.code + ", cause=" + this.cause + ", extra=" + this.extra + '}';
    }
}
