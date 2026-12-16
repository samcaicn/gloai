package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Objects;

@SystemApi(client = SystemApi.Client.PRIVILEGED_APPS)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class VpnTransportInfo implements TransportInfo, Parcelable {
    public static final Parcelable.Creator<VpnTransportInfo> CREATOR = new Parcelable.Creator<VpnTransportInfo>() { // from class: android.net.VpnTransportInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VpnTransportInfo createFromParcel(Parcel in) {
            return new VpnTransportInfo(in.readInt(), in.readString(), in.readBoolean(), in.readBoolean());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VpnTransportInfo[] newArray(int size) {
            return new VpnTransportInfo[size];
        }
    };
    private static final int UPSIDE_DOWN_CAKE = 34;
    private final boolean mBypassable;
    private final boolean mLongLivedTcpConnectionsExpensive;
    private final String mSessionId;
    private final int mType;

    @Override // android.net.TransportInfo
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public long getApplicableRedactions() {
        return 4L;
    }

    @Override // android.net.TransportInfo
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public VpnTransportInfo makeCopy(long redactions) {
        return new VpnTransportInfo(this.mType, (4 & redactions) != 0 ? null : this.mSessionId, this.mBypassable, this.mLongLivedTcpConnectionsExpensive);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @Deprecated
    public VpnTransportInfo(int type, String sessionId) {
        this(type, sessionId, false, false);
    }

    public VpnTransportInfo(int type, String sessionId, boolean bypassable, boolean longLivedTcpConnectionsExpensive) {
        this.mType = type;
        this.mSessionId = sessionId;
        this.mBypassable = bypassable;
        this.mLongLivedTcpConnectionsExpensive = longLivedTcpConnectionsExpensive;
    }

    public boolean isBypassable() {
        if (!SdkLevel.isAtLeastU()) {
            throw new UnsupportedOperationException("Not supported before U");
        }
        return this.mBypassable;
    }

    public boolean areLongLivedTcpConnectionsExpensive() {
        return this.mLongLivedTcpConnectionsExpensive;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public String getSessionId() {
        return this.mSessionId;
    }

    public int getType() {
        return this.mType;
    }

    public boolean equals(Object o) {
        if (!(o instanceof VpnTransportInfo)) {
            return false;
        }
        VpnTransportInfo that = (VpnTransportInfo) o;
        return this.mType == that.mType && TextUtils.equals(this.mSessionId, that.mSessionId) && this.mBypassable == that.mBypassable && this.mLongLivedTcpConnectionsExpensive == that.mLongLivedTcpConnectionsExpensive;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mType), this.mSessionId, Boolean.valueOf(this.mBypassable), Boolean.valueOf(this.mLongLivedTcpConnectionsExpensive));
    }

    public String toString() {
        return String.format("VpnTransportInfo{type=%d, sessionId=%s, bypassable=%b longLivedTcpConnectionsExpensive=%b}", Integer.valueOf(this.mType), this.mSessionId, Boolean.valueOf(this.mBypassable), Boolean.valueOf(this.mLongLivedTcpConnectionsExpensive));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mType);
        dest.writeString(this.mSessionId);
        dest.writeBoolean(this.mBypassable);
        dest.writeBoolean(this.mLongLivedTcpConnectionsExpensive);
    }
}
