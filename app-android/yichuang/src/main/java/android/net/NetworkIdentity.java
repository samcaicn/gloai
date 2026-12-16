package android.net;

import android.annotation.SystemApi;
import android.content.Context;
import android.net.connectivity.com.android.net.module.util.BitUtils;
import android.net.connectivity.com.android.net.module.util.CollectionUtils;
import android.net.connectivity.com.android.net.module.util.NetworkIdentityUtils;
import android.net.wifi.WifiInfo;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.proto.ProtoOutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Objects;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class NetworkIdentity {
    private static final int MAX_NETWORK_TYPE = 18;
    private static final int MIN_NETWORK_TYPE = 0;
    public static final int OEM_NONE = 0;
    public static final int OEM_PAID = 1;
    public static final int OEM_PRIVATE = 2;
    public static final int SUBTYPE_COMBINED = -1;
    private static final long SUPPORTED_OEM_MANAGED_TYPES = 3;
    private static final String TAG = "NetworkIdentity";
    static final int TYPE_TEST = 18;
    final boolean mDefaultNetwork;
    final boolean mMetered;
    final int mOemManaged;
    final int mRatType;
    final boolean mRoaming;
    final int mSubId;
    final String mSubscriberId;
    final int mType;
    final String mWifiNetworkKey;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface OemManaged {
    }

    public NetworkIdentity(int type, int ratType, String subscriberId, String wifiNetworkKey, boolean roaming, boolean metered, boolean defaultNetwork, int oemManaged, int subId) {
        this.mType = type;
        this.mRatType = ratType;
        this.mSubscriberId = subscriberId;
        this.mWifiNetworkKey = wifiNetworkKey;
        this.mRoaming = roaming;
        this.mMetered = metered;
        this.mDefaultNetwork = defaultNetwork;
        this.mOemManaged = oemManaged;
        this.mSubId = subId;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mType), Integer.valueOf(this.mRatType), this.mSubscriberId, this.mWifiNetworkKey, Boolean.valueOf(this.mRoaming), Boolean.valueOf(this.mMetered), Boolean.valueOf(this.mDefaultNetwork), Integer.valueOf(this.mOemManaged), Integer.valueOf(this.mSubId));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NetworkIdentity)) {
            return false;
        }
        NetworkIdentity ident = (NetworkIdentity) obj;
        return this.mType == ident.mType && this.mRatType == ident.mRatType && this.mRoaming == ident.mRoaming && Objects.equals(this.mSubscriberId, ident.mSubscriberId) && Objects.equals(this.mWifiNetworkKey, ident.mWifiNetworkKey) && this.mMetered == ident.mMetered && this.mDefaultNetwork == ident.mDefaultNetwork && this.mOemManaged == ident.mOemManaged && this.mSubId == ident.mSubId;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder("{");
        builder.append("type=").append(this.mType);
        builder.append(", ratType=");
        if (this.mRatType == -1) {
            builder.append("COMBINED");
        } else {
            builder.append(this.mRatType);
        }
        if (this.mSubscriberId != null) {
            builder.append(", subscriberId=").append(NetworkIdentityUtils.scrubSubscriberId(this.mSubscriberId));
        }
        if (this.mWifiNetworkKey != null) {
            builder.append(", wifiNetworkKey=").append(this.mWifiNetworkKey);
        }
        if (this.mRoaming) {
            builder.append(", ROAMING");
        }
        builder.append(", metered=").append(this.mMetered);
        builder.append(", defaultNetwork=").append(this.mDefaultNetwork);
        builder.append(", oemManaged=").append(getOemManagedNames(this.mOemManaged));
        builder.append(", subId=").append(this.mSubId);
        return builder.append("}").toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getOemManagedNames(int oemManaged) {
        if (oemManaged == 0) {
            return "OEM_NONE";
        }
        int[] bitPositions = BitUtils.unpackBits(oemManaged);
        ArrayList<String> oemManagedNames = new ArrayList<>();
        for (int position : bitPositions) {
            oemManagedNames.add(nameOfOemManaged(1 << position));
        }
        return String.join(",", oemManagedNames);
    }

    private static String nameOfOemManaged(int oemManagedBit) {
        switch (oemManagedBit) {
            case 1:
                return "OEM_PAID";
            case 2:
                return "OEM_PRIVATE";
            default:
                return "Invalid(" + oemManagedBit + ")";
        }
    }

    public void dumpDebug(ProtoOutputStream proto, long tag) {
        long start = proto.start(tag);
        proto.write(1120986464257L, this.mType);
        proto.write(1133871366148L, this.mRoaming);
        proto.write(1133871366149L, this.mMetered);
        proto.write(1133871366150L, this.mDefaultNetwork);
        proto.write(1120986464263L, this.mOemManaged);
        proto.end(start);
    }

    public int getType() {
        return this.mType;
    }

    public int getRatType() {
        return this.mRatType;
    }

    public String getSubscriberId() {
        return this.mSubscriberId;
    }

    public String getWifiNetworkKey() {
        return this.mWifiNetworkKey;
    }

    public boolean getRoaming() {
        return this.mRoaming;
    }

    public boolean isRoaming() {
        return this.mRoaming;
    }

    public boolean getMetered() {
        return this.mMetered;
    }

    public boolean isMetered() {
        return this.mMetered;
    }

    public boolean getDefaultNetwork() {
        return this.mDefaultNetwork;
    }

    public boolean isDefaultNetwork() {
        return this.mDefaultNetwork;
    }

    public int getOemManaged() {
        return this.mOemManaged;
    }

    public int getSubId() {
        return this.mSubId;
    }

    @Deprecated
    public static NetworkIdentity buildNetworkIdentity(Context context, NetworkStateSnapshot snapshot, boolean defaultNetwork, int ratType) {
        Builder builder = new Builder().setNetworkStateSnapshot(snapshot).setDefaultNetwork(defaultNetwork).setSubId(snapshot.getSubId());
        if (snapshot.getLegacyType() == 0 && ratType != -1) {
            builder.setRatType(ratType);
        }
        return builder.build();
    }

    public static int getOemBitfield(NetworkCapabilities nc) {
        int oemManaged = 0;
        if (nc.hasCapability(22)) {
            oemManaged = 0 | 1;
        }
        if (nc.hasCapability(26)) {
            return oemManaged | 2;
        }
        return oemManaged;
    }

    public static int compare(NetworkIdentity left, NetworkIdentity right) {
        Objects.requireNonNull(right);
        int res = Integer.compare(left.mType, right.mType);
        if (res == 0) {
            res = Integer.compare(left.mRatType, right.mRatType);
        }
        if (res == 0 && left.mSubscriberId != null && right.mSubscriberId != null) {
            res = left.mSubscriberId.compareTo(right.mSubscriberId);
        }
        if (res == 0 && left.mWifiNetworkKey != null && right.mWifiNetworkKey != null) {
            res = left.mWifiNetworkKey.compareTo(right.mWifiNetworkKey);
        }
        if (res == 0) {
            res = Boolean.compare(left.mRoaming, right.mRoaming);
        }
        if (res == 0) {
            res = Boolean.compare(left.mMetered, right.mMetered);
        }
        if (res == 0) {
            res = Boolean.compare(left.mDefaultNetwork, right.mDefaultNetwork);
        }
        if (res == 0) {
            res = Integer.compare(left.mOemManaged, right.mOemManaged);
        }
        if (res == 0) {
            return Integer.compare(left.mSubId, right.mSubId);
        }
        return res;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private int mType = -1;
        private int mRatType = -1;
        private String mSubscriberId = null;
        private String mWifiNetworkKey = null;
        private boolean mRoaming = false;
        private boolean mMetered = false;
        private boolean mDefaultNetwork = false;
        private int mOemManaged = 0;
        private int mSubId = -1;

        public Builder setNetworkStateSnapshot(NetworkStateSnapshot snapshot) {
            setType(snapshot.getLegacyType());
            setSubscriberId(snapshot.getSubscriberId());
            setRoaming(!snapshot.getNetworkCapabilities().hasCapability(18));
            setMetered(!snapshot.getNetworkCapabilities().hasCapability(11));
            setOemManaged(NetworkIdentity.getOemBitfield(snapshot.getNetworkCapabilities()));
            if (this.mType == 1) {
                NetworkCapabilities nc = snapshot.getNetworkCapabilities();
                TransportInfo transportInfo = nc.getTransportInfo();
                if (transportInfo instanceof WifiInfo) {
                    WifiInfo info = (WifiInfo) transportInfo;
                    if (info.getNetworkKey() == null) {
                        Log.wtf(NetworkIdentity.TAG, "WifiInfo contains a null wifiNetworkKey and it will be set into NetworkIdentity, netId=" + snapshot.getNetwork() + "NetworkCapabilities=" + nc);
                    }
                    setWifiNetworkKey(info.getNetworkKey());
                }
            } else if (this.mType == 18) {
                TestNetworkSpecifier networkSpecifier = snapshot.getNetworkCapabilities().getNetworkSpecifier();
                if (networkSpecifier instanceof TestNetworkSpecifier) {
                    setWifiNetworkKey(networkSpecifier.getInterfaceName());
                }
            }
            return this;
        }

        public Builder setType(int type) {
            if ((type < 0 || 18 < type) && type != -1) {
                throw new IllegalArgumentException("Invalid network type: " + type);
            }
            this.mType = type;
            return this;
        }

        public Builder setRatType(int ratType) {
            if (!CollectionUtils.contains(TelephonyManager.getAllNetworkTypes(), ratType) && ratType != 0 && ratType != -2) {
                throw new IllegalArgumentException("Invalid ratType " + ratType);
            }
            this.mRatType = ratType;
            return this;
        }

        public Builder clearRatType() {
            this.mRatType = -1;
            return this;
        }

        public Builder setSubscriberId(String subscriberId) {
            this.mSubscriberId = subscriberId;
            return this;
        }

        public Builder setWifiNetworkKey(String wifiNetworkKey) {
            this.mWifiNetworkKey = wifiNetworkKey;
            return this;
        }

        public Builder setRoaming(boolean roaming) {
            this.mRoaming = roaming;
            return this;
        }

        public Builder setMetered(boolean metered) {
            this.mMetered = metered;
            return this;
        }

        public Builder setDefaultNetwork(boolean defaultNetwork) {
            this.mDefaultNetwork = defaultNetwork;
            return this;
        }

        public Builder setOemManaged(int oemManaged) {
            if (((-4) & oemManaged) != 0) {
                throw new IllegalArgumentException("Invalid value for OemManaged : " + oemManaged);
            }
            this.mOemManaged = oemManaged;
            return this;
        }

        public Builder setSubId(int subId) {
            this.mSubId = subId;
            return this;
        }

        private void ensureValidParameters() {
            if (this.mType != 0 && this.mRatType != -1) {
                throw new IllegalArgumentException("Invalid ratType " + this.mRatType + " for type " + this.mType);
            }
            if (this.mType != 1 && this.mType != 18 && this.mWifiNetworkKey != null) {
                throw new IllegalArgumentException("Invalid wifi network key for type " + this.mType);
            }
        }

        public NetworkIdentity build() {
            ensureValidParameters();
            return new NetworkIdentity(this.mType, this.mRatType, this.mSubscriberId, this.mWifiNetworkKey, this.mRoaming, this.mMetered, this.mDefaultNetwork, this.mOemManaged, this.mSubId);
        }
    }
}
