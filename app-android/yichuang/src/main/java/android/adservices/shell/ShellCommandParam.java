package android.adservices.shell;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class ShellCommandParam implements Parcelable {
    public static final Parcelable.Creator<ShellCommandParam> CREATOR = new Parcelable.Creator<ShellCommandParam>() { // from class: android.adservices.shell.ShellCommandParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShellCommandParam createFromParcel(Parcel in) {
            return new ShellCommandParam(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShellCommandParam[] newArray(int size) {
            return new ShellCommandParam[size];
        }
    };
    private final String[] mCommandArgs;
    private final long mMaxCommandDurationMillis;

    public ShellCommandParam(long maxCommandDurationMillis, String... commandArgs) {
        this.mMaxCommandDurationMillis = maxCommandDurationMillis;
        this.mCommandArgs = (String[]) Objects.requireNonNull(commandArgs);
    }

    private ShellCommandParam(Parcel in) {
        this(in.readLong(), in.createStringArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.mMaxCommandDurationMillis);
        dest.writeStringArray(this.mCommandArgs);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ShellCommandParam)) {
            return false;
        }
        ShellCommandParam that = (ShellCommandParam) o;
        return this.mMaxCommandDurationMillis == that.mMaxCommandDurationMillis && Arrays.equals(this.mCommandArgs, that.mCommandArgs);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mMaxCommandDurationMillis), Integer.valueOf(Arrays.hashCode(this.mCommandArgs)));
    }

    public String[] getCommandArgs() {
        return this.mCommandArgs;
    }

    public long getMaxCommandDurationMillis() {
        return this.mMaxCommandDurationMillis;
    }
}
