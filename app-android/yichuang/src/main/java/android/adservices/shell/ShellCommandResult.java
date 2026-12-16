package android.adservices.shell;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class ShellCommandResult implements Parcelable {
    public static final Parcelable.Creator<ShellCommandResult> CREATOR = new Parcelable.Creator<ShellCommandResult>() { // from class: android.adservices.shell.ShellCommandResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShellCommandResult createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new ShellCommandResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShellCommandResult[] newArray(int size) {
            return new ShellCommandResult[size];
        }
    };
    private static final int RESULT_OK = 0;
    private final String mErr;
    private final String mOut;
    private final int mResultCode;

    private ShellCommandResult(int resultCode, String out, String err) {
        this.mResultCode = resultCode;
        this.mOut = out;
        this.mErr = err;
    }

    private ShellCommandResult(Parcel in) {
        this(in.readInt(), in.readString(), in.readString());
    }

    private ShellCommandResult(Builder builder) {
        this(builder.mResultCode, builder.mOut, builder.mErr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeInt(this.mResultCode);
        dest.writeString(this.mOut);
        dest.writeString(this.mErr);
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public boolean isSuccess() {
        return getResultCode() >= 0;
    }

    public String getOut() {
        return this.mOut;
    }

    public String getErr() {
        return this.mErr;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mErr;
        private String mOut;
        private int mResultCode = 0;

        public Builder setResultCode(int resultCode) {
            this.mResultCode = resultCode;
            return this;
        }

        public Builder setOut(String out) {
            this.mOut = out;
            return this;
        }

        public Builder setErr(String err) {
            this.mErr = err;
            return this;
        }

        public ShellCommandResult build() {
            return new ShellCommandResult(this);
        }
    }
}
