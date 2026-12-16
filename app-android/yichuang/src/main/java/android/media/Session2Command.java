package android.media;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class Session2Command implements Parcelable {
    public static final int COMMAND_CODE_CUSTOM = 0;

    @NonNull
    public static final Parcelable.Creator<Session2Command> CREATOR = new Parcelable.Creator<Session2Command>() { // from class: android.media.Session2Command.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Session2Command createFromParcel(Parcel parcel) {
            return new Session2Command(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Session2Command[] newArray(int i) {
            return new Session2Command[i];
        }
    };
    private final int mCommandCode;
    private final String mCustomAction;
    private final Bundle mCustomExtras;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Session2Command(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("commandCode shouldn't be COMMAND_CODE_CUSTOM");
        }
        this.mCommandCode = i;
        this.mCustomAction = null;
        this.mCustomExtras = null;
    }

    public Session2Command(@NonNull String str, @Nullable Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("action shouldn't be null");
        }
        this.mCommandCode = 0;
        this.mCustomAction = str;
        this.mCustomExtras = bundle;
    }

    Session2Command(Parcel parcel) {
        this.mCommandCode = parcel.readInt();
        this.mCustomAction = parcel.readString();
        this.mCustomExtras = parcel.readBundle();
    }

    public int getCommandCode() {
        return this.mCommandCode;
    }

    @Nullable
    public String getCustomAction() {
        return this.mCustomAction;
    }

    @Nullable
    public Bundle getCustomExtras() {
        return this.mCustomExtras;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        if (parcel == null) {
            throw new IllegalArgumentException("parcel shouldn't be null");
        }
        parcel.writeInt(this.mCommandCode);
        parcel.writeString(this.mCustomAction);
        parcel.writeBundle(this.mCustomExtras);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Session2Command)) {
            return false;
        }
        Session2Command session2Command = (Session2Command) obj;
        return this.mCommandCode == session2Command.mCommandCode && TextUtils.equals(this.mCustomAction, session2Command.mCustomAction);
    }

    public int hashCode() {
        return Objects.hash(this.mCustomAction, Integer.valueOf(this.mCommandCode));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class Result {
        public static final int RESULT_ERROR_UNKNOWN_ERROR = -1;
        public static final int RESULT_INFO_SKIPPED = 1;
        public static final int RESULT_SUCCESS = 0;
        private final int mResultCode;
        private final Bundle mResultData;

        public Result(int i, @Nullable Bundle bundle) {
            this.mResultCode = i;
            this.mResultData = bundle;
        }

        public int getResultCode() {
            return this.mResultCode;
        }

        @Nullable
        public Bundle getResultData() {
            return this.mResultData;
        }
    }
}
