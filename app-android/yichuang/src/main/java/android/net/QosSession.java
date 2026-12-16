package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class QosSession implements Parcelable {
    public static final Parcelable.Creator<QosSession> CREATOR = new Parcelable.Creator<QosSession>() { // from class: android.net.QosSession.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QosSession createFromParcel(Parcel in) {
            return new QosSession(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QosSession[] newArray(int size) {
            return new QosSession[size];
        }
    };
    public static final int TYPE_EPS_BEARER = 1;
    public static final int TYPE_NR_BEARER = 2;
    private final int mSessionId;
    private final int mSessionType;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    @interface QosSessionType {
    }

    public long getUniqueId() {
        return (this.mSessionType << 32) | this.mSessionId;
    }

    public int getSessionId() {
        return this.mSessionId;
    }

    public int getSessionType() {
        return this.mSessionType;
    }

    public QosSession(int sessionId, int sessionType) {
        this.mSessionId = sessionId;
        this.mSessionType = sessionType;
    }

    public String toString() {
        return "QosSession{mSessionId=" + this.mSessionId + ", mSessionType=" + this.mSessionType + '}';
    }

    private QosSession(Parcel in) {
        this.mSessionId = in.readInt();
        this.mSessionType = in.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mSessionId);
        dest.writeInt(this.mSessionType);
    }
}
