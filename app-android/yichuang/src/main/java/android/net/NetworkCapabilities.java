package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.android.net.BpfNetMapsConstants;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.connectivity.com.android.net.module.util.BitUtils;
import android.net.connectivity.com.android.net.module.util.CollectionUtils;
import android.net.connectivity.com.android.net.module.util.NetworkCapabilitiesUtils;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import android.util.Range;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class NetworkCapabilities implements Parcelable {
    private static final long ALL_VALID_CAPABILITIES = 274877906943L;
    private static final int ALL_VALID_ENTERPRISE_IDS;
    private static final int ALL_VALID_TRANSPORTS;
    public static final long CONNECTIVITY_MANAGED_CAPABILITIES = 17498112;
    public static final Parcelable.Creator<NetworkCapabilities> CREATOR;
    private static final long DEFAULT_CAPABILITIES;
    public static final int LINK_BANDWIDTH_UNSPECIFIED = 0;
    private static final int MAX_NET_CAPABILITY = 37;
    public static final int MAX_TRANSPORT = 10;
    public static final int MIN_TRANSPORT = 0;
    private static final long MUTABLE_CAPABILITIES = 4617879552L;

    @SystemApi
    public static final int NET_CAPABILITY_BIP = 31;
    public static final int NET_CAPABILITY_CAPTIVE_PORTAL = 17;
    public static final int NET_CAPABILITY_CBS = 5;
    public static final int NET_CAPABILITY_DUN = 2;
    public static final int NET_CAPABILITY_EIMS = 10;
    public static final int NET_CAPABILITY_ENTERPRISE = 29;
    public static final int NET_CAPABILITY_FOREGROUND = 19;
    public static final int NET_CAPABILITY_FOTA = 3;
    public static final int NET_CAPABILITY_HEAD_UNIT = 32;
    public static final int NET_CAPABILITY_IA = 7;
    public static final int NET_CAPABILITY_IMS = 4;
    public static final int NET_CAPABILITY_INTERNET = 12;
    public static final int NET_CAPABILITY_LOCAL_NETWORK = 36;
    public static final int NET_CAPABILITY_MCX = 23;
    public static final int NET_CAPABILITY_MMS = 0;
    public static final int NET_CAPABILITY_MMTEL = 33;
    public static final int NET_CAPABILITY_NOT_BANDWIDTH_CONSTRAINED = 37;
    public static final int NET_CAPABILITY_NOT_CONGESTED = 20;
    public static final int NET_CAPABILITY_NOT_METERED = 11;
    public static final int NET_CAPABILITY_NOT_RESTRICTED = 13;
    public static final int NET_CAPABILITY_NOT_ROAMING = 18;
    public static final int NET_CAPABILITY_NOT_SUSPENDED = 21;

    @SystemApi
    public static final int NET_CAPABILITY_NOT_VCN_MANAGED = 28;
    public static final int NET_CAPABILITY_NOT_VPN = 15;

    @SystemApi
    public static final int NET_CAPABILITY_OEM_PAID = 22;

    @SystemApi
    public static final int NET_CAPABILITY_OEM_PRIVATE = 26;

    @SystemApi
    public static final int NET_CAPABILITY_PARTIAL_CONNECTIVITY = 24;
    public static final int NET_CAPABILITY_PRIORITIZE_BANDWIDTH = 35;
    public static final int NET_CAPABILITY_PRIORITIZE_LATENCY = 34;
    public static final int NET_CAPABILITY_RCS = 8;
    public static final int NET_CAPABILITY_SUPL = 1;
    public static final int NET_CAPABILITY_TEMPORARILY_NOT_METERED = 25;
    public static final int NET_CAPABILITY_TRUSTED = 14;
    public static final int NET_CAPABILITY_VALIDATED = 16;

    @SystemApi
    public static final int NET_CAPABILITY_VEHICLE_INTERNAL = 27;

    @SystemApi
    public static final int NET_CAPABILITY_VSIM = 30;
    public static final int NET_CAPABILITY_WIFI_P2P = 6;
    public static final int NET_CAPABILITY_XCAP = 9;
    public static final int NET_ENTERPRISE_ID_1 = 1;
    public static final int NET_ENTERPRISE_ID_2 = 2;
    public static final int NET_ENTERPRISE_ID_3 = 3;
    public static final int NET_ENTERPRISE_ID_4 = 4;
    public static final int NET_ENTERPRISE_ID_5 = 5;
    private static final long NON_REQUESTABLE_CAPABILITIES = 4349427712L;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final long REDACT_ALL = -1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final long REDACT_FOR_ACCESS_FINE_LOCATION = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final long REDACT_FOR_LOCAL_MAC_ADDRESS = 2;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final long REDACT_FOR_NETWORK_SETTINGS = 4;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final long REDACT_NONE = 0;
    public static final int SIGNAL_STRENGTH_UNSPECIFIED = Integer.MIN_VALUE;
    private static final String TAG = "NetworkCapabilities";
    private static final long TEST_NETWORKS_ALLOWED_CAPABILITIES = 137744394240L;
    private static final long TEST_NETWORKS_EXTRA_ALLOWED_CAPABILITIES_ON_NON_CELL = 292;
    public static final int TRANSPORT_BLUETOOTH = 2;
    public static final int TRANSPORT_CELLULAR = 0;
    public static final int TRANSPORT_ETHERNET = 3;
    public static final int TRANSPORT_LOWPAN = 6;
    private static final String[] TRANSPORT_NAMES;
    public static final int TRANSPORT_SATELLITE = 10;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int TRANSPORT_TEST = 7;
    public static final int TRANSPORT_THREAD = 9;
    public static final int TRANSPORT_USB = 8;
    public static final int TRANSPORT_VPN = 4;
    public static final int TRANSPORT_WIFI = 1;
    public static final int TRANSPORT_WIFI_AWARE = 5;
    private static final long UNRESTRICTED_TEST_NETWORKS_ALLOWED_TRANSPORTS = 152;
    private int[] mAdministratorUids;
    private final ArraySet<Integer> mAllowedUids;
    private int mEnterpriseId;
    private long mForbiddenNetworkCapabilities;
    private int mLinkDownBandwidthKbps;
    private int mLinkUpBandwidthKbps;
    private long mNetworkCapabilities;
    private NetworkSpecifier mNetworkSpecifier;
    private int mOwnerUid;
    private boolean mPrivateDnsBroken;
    private String mRequestorPackageName;
    private int mRequestorUid;
    private String mSSID;
    private int mSignalStrength;
    private ArraySet<Integer> mSubIds;
    private TransportInfo mTransportInfo;
    private long mTransportTypes;
    private ArraySet<UidRange> mUids;
    private List<Network> mUnderlyingNetworks;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface EnterpriseId {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Flags {
        static final String FLAG_FORBIDDEN_CAPABILITY = "com.android.net.flags.forbidden_capability";
        static final String FLAG_NET_CAPABILITY_LOCAL_NETWORK = "com.android.net.flags.net_capability_local_network";
        static final String NET_CAPABILITY_NOT_BANDWIDTH_CONSTRAINED = "com.android.net.flags.net_capability_not_bandwidth_constrained";
        static final String REQUEST_RESTRICTED_WIFI = "com.android.net.flags.request_restricted_wifi";
        static final String SUPPORT_TRANSPORT_SATELLITE = "com.android.net.flags.support_transport_satellite";
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface NetCapability {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface RedactionType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface Transport {
    }

    static {
        int enterpriseIds = 0;
        for (int i = 1; i <= 5; i++) {
            enterpriseIds |= 1 << i;
        }
        ALL_VALID_ENTERPRISE_IDS = enterpriseIds;
        long defaultCapabilities = SdkLevel.isAtLeastV() ? 57344 | 137438953472L : 57344L;
        DEFAULT_CAPABILITIES = defaultCapabilities;
        int transports = 0;
        for (int i2 = 0; i2 <= 10; i2++) {
            transports |= 1 << i2;
        }
        ALL_VALID_TRANSPORTS = transports;
        TRANSPORT_NAMES = new String[]{"CELLULAR", "WIFI", "BLUETOOTH", "ETHERNET", "VPN", "WIFI_AWARE", "LOWPAN", "TEST", "USB", "THREAD", "SATELLITE"};
        CREATOR = new Parcelable.Creator<NetworkCapabilities>() { // from class: android.net.NetworkCapabilities.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NetworkCapabilities createFromParcel(Parcel in) {
                NetworkCapabilities netCap = new NetworkCapabilities();
                netCap.mNetworkCapabilities = in.readLong() & NetworkCapabilities.ALL_VALID_CAPABILITIES;
                netCap.mForbiddenNetworkCapabilities = in.readLong() & NetworkCapabilities.ALL_VALID_CAPABILITIES;
                netCap.mTransportTypes = in.readLong() & NetworkCapabilities.ALL_VALID_TRANSPORTS;
                netCap.mLinkUpBandwidthKbps = in.readInt();
                netCap.mLinkDownBandwidthKbps = in.readInt();
                netCap.mNetworkSpecifier = (NetworkSpecifier) in.readParcelable(null);
                netCap.mTransportInfo = (TransportInfo) in.readParcelable(null);
                netCap.mSignalStrength = in.readInt();
                netCap.mUids = readParcelableArraySet(in, null);
                int[] allowedUids = in.createIntArray();
                netCap.mAllowedUids.ensureCapacity(allowedUids.length);
                for (int uid : allowedUids) {
                    netCap.mAllowedUids.add(Integer.valueOf(uid));
                }
                netCap.mSSID = in.readString();
                netCap.mPrivateDnsBroken = in.readBoolean();
                netCap.setAdministratorUids(in.createIntArray());
                netCap.mOwnerUid = in.readInt();
                netCap.mRequestorUid = in.readInt();
                netCap.mRequestorPackageName = in.readString();
                netCap.mSubIds = new ArraySet();
                int[] subIdInts = (int[]) Objects.requireNonNull(in.createIntArray());
                for (int i3 : subIdInts) {
                    netCap.mSubIds.add(Integer.valueOf(i3));
                }
                netCap.setUnderlyingNetworks(in.createTypedArrayList(Network.CREATOR));
                netCap.mEnterpriseId = in.readInt() & NetworkCapabilities.ALL_VALID_ENTERPRISE_IDS;
                return netCap;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NetworkCapabilities[] newArray(int size) {
                return new NetworkCapabilities[size];
            }

            /* JADX WARN: Multi-variable type inference failed */
            private <T extends Parcelable> ArraySet<T> readParcelableArraySet(Parcel parcel, ClassLoader classLoader) {
                int readInt = parcel.readInt();
                if (readInt < 0) {
                    return null;
                }
                ArraySet<T> arraySet = (ArraySet<T>) new ArraySet(readInt);
                for (int i3 = 0; i3 < readInt; i3++) {
                    arraySet.add(parcel.readParcelable(classLoader));
                }
                return arraySet;
            }
        };
    }

    public int getEnterpriseIdsInternal() {
        return this.mEnterpriseId;
    }

    public int[] getEnterpriseIds() {
        if (hasCapability(29) && this.mEnterpriseId == 0) {
            return new int[]{1};
        }
        return BitUtils.unpackBits(this.mEnterpriseId);
    }

    public boolean hasEnterpriseId(int enterpriseId) {
        if (enterpriseId == 1 && hasCapability(29) && this.mEnterpriseId == 0) {
            return true;
        }
        return isValidEnterpriseId(enterpriseId) && (((long) this.mEnterpriseId) & (1 << enterpriseId)) != 0;
    }

    public NetworkCapabilities() {
        this.mOwnerUid = -1;
        this.mAdministratorUids = new int[0];
        this.mLinkUpBandwidthKbps = 0;
        this.mLinkDownBandwidthKbps = 0;
        this.mNetworkSpecifier = null;
        this.mTransportInfo = null;
        this.mSignalStrength = Integer.MIN_VALUE;
        this.mUids = null;
        this.mAllowedUids = new ArraySet<>();
        this.mSubIds = new ArraySet<>();
        clearAll();
        this.mNetworkCapabilities = DEFAULT_CAPABILITIES;
    }

    public NetworkCapabilities(NetworkCapabilities nc) {
        this(nc, 0L);
    }

    public NetworkCapabilities(NetworkCapabilities nc, long redactions) {
        this.mOwnerUid = -1;
        this.mAdministratorUids = new int[0];
        this.mLinkUpBandwidthKbps = 0;
        this.mLinkDownBandwidthKbps = 0;
        this.mNetworkSpecifier = null;
        this.mTransportInfo = null;
        this.mSignalStrength = Integer.MIN_VALUE;
        this.mUids = null;
        this.mAllowedUids = new ArraySet<>();
        this.mSubIds = new ArraySet<>();
        if (nc != null) {
            set(nc);
        }
        if (this.mTransportInfo != null) {
            this.mTransportInfo = nc.mTransportInfo.makeCopy(redactions);
        }
    }

    public void clearAll() {
        this.mForbiddenNetworkCapabilities = 0L;
        this.mTransportTypes = 0L;
        this.mNetworkCapabilities = 0L;
        this.mLinkDownBandwidthKbps = 0;
        this.mLinkUpBandwidthKbps = 0;
        this.mNetworkSpecifier = null;
        this.mTransportInfo = null;
        this.mSignalStrength = Integer.MIN_VALUE;
        this.mUids = null;
        this.mAllowedUids.clear();
        this.mAdministratorUids = new int[0];
        this.mOwnerUid = -1;
        this.mSSID = null;
        this.mPrivateDnsBroken = false;
        this.mRequestorUid = -1;
        this.mRequestorPackageName = null;
        this.mSubIds = new ArraySet<>();
        this.mUnderlyingNetworks = null;
        this.mEnterpriseId = 0;
    }

    public void set(NetworkCapabilities nc) {
        this.mNetworkCapabilities = nc.mNetworkCapabilities;
        this.mTransportTypes = nc.mTransportTypes;
        this.mLinkUpBandwidthKbps = nc.mLinkUpBandwidthKbps;
        this.mLinkDownBandwidthKbps = nc.mLinkDownBandwidthKbps;
        this.mNetworkSpecifier = nc.mNetworkSpecifier;
        if (nc.getTransportInfo() != null) {
            setTransportInfo(nc.getTransportInfo());
        } else {
            setTransportInfo(null);
        }
        this.mSignalStrength = nc.mSignalStrength;
        this.mUids = nc.mUids != null ? new ArraySet<>((ArraySet) nc.mUids) : null;
        setAllowedUids(nc.mAllowedUids);
        setAdministratorUids(nc.getAdministratorUids());
        this.mOwnerUid = nc.mOwnerUid;
        this.mForbiddenNetworkCapabilities = nc.mForbiddenNetworkCapabilities;
        this.mSSID = nc.mSSID;
        this.mPrivateDnsBroken = nc.mPrivateDnsBroken;
        this.mRequestorUid = nc.mRequestorUid;
        this.mRequestorPackageName = nc.mRequestorPackageName;
        this.mSubIds = new ArraySet<>((ArraySet) nc.mSubIds);
        this.mUnderlyingNetworks = nc.mUnderlyingNetworks;
        this.mEnterpriseId = nc.mEnterpriseId;
    }

    public NetworkCapabilities addCapability(int capability) {
        if (!isValidCapability(capability)) {
            Log.e(TAG, "addCapability is called with invalid capability: " + capability);
            return this;
        }
        this.mNetworkCapabilities |= 1 << capability;
        this.mForbiddenNetworkCapabilities &= ~(1 << capability);
        return this;
    }

    public void addForbiddenCapability(int capability) {
        if (!isValidCapability(capability)) {
            Log.e(TAG, "addForbiddenCapability is called with invalid capability: " + capability);
        } else {
            this.mForbiddenNetworkCapabilities |= 1 << capability;
            this.mNetworkCapabilities &= ~(1 << capability);
        }
    }

    public NetworkCapabilities removeCapability(int capability) {
        if (!isValidCapability(capability)) {
            Log.e(TAG, "removeCapability is called with invalid capability: " + capability);
            return this;
        }
        long mask = ~(1 << capability);
        this.mNetworkCapabilities &= mask;
        return this;
    }

    public NetworkCapabilities removeForbiddenCapability(int capability) {
        if (!isValidCapability(capability)) {
            Log.e(TAG, "removeForbiddenCapability is called with invalid capability: " + capability);
            return this;
        }
        this.mForbiddenNetworkCapabilities &= ~(1 << capability);
        return this;
    }

    public NetworkCapabilities removeAllForbiddenCapabilities() {
        this.mForbiddenNetworkCapabilities = 0L;
        return this;
    }

    public NetworkCapabilities setCapability(int capability, boolean value) {
        if (value) {
            addCapability(capability);
        } else {
            removeCapability(capability);
        }
        return this;
    }

    public long getCapabilitiesInternal() {
        return this.mNetworkCapabilities;
    }

    public int[] getCapabilities() {
        return BitUtils.unpackBits(this.mNetworkCapabilities);
    }

    public int[] getForbiddenCapabilities() {
        return BitUtils.unpackBits(this.mForbiddenNetworkCapabilities);
    }

    public void setCapabilities(int[] capabilities, int[] forbiddenCapabilities) {
        this.mNetworkCapabilities = BitUtils.packBits(capabilities);
        this.mForbiddenNetworkCapabilities = BitUtils.packBits(forbiddenCapabilities);
    }

    @Deprecated
    public void setCapabilities(int[] capabilities) {
        setCapabilities(capabilities, new int[0]);
    }

    public NetworkCapabilities addEnterpriseId(int enterpriseId) {
        checkValidEnterpriseId(enterpriseId);
        this.mEnterpriseId |= 1 << enterpriseId;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NetworkCapabilities removeEnterpriseId(int enterpriseId) {
        checkValidEnterpriseId(enterpriseId);
        int mask = ~(1 << enterpriseId);
        this.mEnterpriseId &= mask;
        return this;
    }

    public void setUnderlyingNetworks(List<Network> networks) {
        this.mUnderlyingNetworks = networks == null ? null : Collections.unmodifiableList(new ArrayList(networks));
    }

    @SystemApi
    public List<Network> getUnderlyingNetworks() {
        return this.mUnderlyingNetworks;
    }

    private boolean equalsUnderlyingNetworks(NetworkCapabilities nc) {
        return Objects.equals(getUnderlyingNetworks(), nc.getUnderlyingNetworks());
    }

    public boolean hasCapability(int capability) {
        return isValidCapability(capability) && (this.mNetworkCapabilities & (1 << capability)) != 0;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public boolean hasForbiddenCapability(int capability) {
        return isValidCapability(capability) && (this.mForbiddenNetworkCapabilities & (1 << capability)) != 0;
    }

    public boolean hasConnectivityManagedCapability() {
        return ((this.mNetworkCapabilities & CONNECTIVITY_MANAGED_CAPABILITIES) == 0 && this.mForbiddenNetworkCapabilities == 0) ? false : true;
    }

    @SystemApi
    public static String getCapabilityCarrierName(int capability) {
        if (capability == 29) {
            return capabilityNameOf(capability);
        }
        return null;
    }

    public String describeFirstNonRequestableCapability() {
        long nonRequestable = (this.mNetworkCapabilities | this.mForbiddenNetworkCapabilities) & NON_REQUESTABLE_CAPABILITIES;
        if (nonRequestable != 0) {
            return capabilityNameOf(BitUtils.unpackBits(nonRequestable)[0]);
        }
        if (this.mLinkUpBandwidthKbps != 0 || this.mLinkDownBandwidthKbps != 0) {
            return "link bandwidth";
        }
        if (hasSignalStrength()) {
            return "signalStrength";
        }
        if (isPrivateDnsBroken()) {
            return "privateDnsBroken";
        }
        return null;
    }

    private boolean equalsEnterpriseCapabilitiesId(NetworkCapabilities nc) {
        return nc.mEnterpriseId == this.mEnterpriseId;
    }

    private boolean satisfiedByEnterpriseCapabilitiesId(NetworkCapabilities nc) {
        int requestedEnterpriseCapabilitiesId = this.mEnterpriseId;
        int providedEnterpriseCapabailitiesId = nc.mEnterpriseId;
        if ((providedEnterpriseCapabailitiesId & requestedEnterpriseCapabilitiesId) == requestedEnterpriseCapabilitiesId) {
            return true;
        }
        return providedEnterpriseCapabailitiesId == 0 && ((long) requestedEnterpriseCapabilitiesId) == 2;
    }

    private boolean satisfiedByNetCapabilities(NetworkCapabilities nc, boolean onlyImmutable) {
        long requestedCapabilities = this.mNetworkCapabilities;
        long requestedForbiddenCapabilities = this.mForbiddenNetworkCapabilities;
        long providedCapabilities = nc.mNetworkCapabilities;
        if (onlyImmutable) {
            requestedCapabilities &= -4617879553L;
            requestedForbiddenCapabilities &= -4617879553L;
        }
        return (providedCapabilities & requestedCapabilities) == requestedCapabilities && (requestedForbiddenCapabilities & providedCapabilities) == 0;
    }

    public boolean equalsNetCapabilities(NetworkCapabilities nc) {
        return nc.mNetworkCapabilities == this.mNetworkCapabilities && nc.mForbiddenNetworkCapabilities == this.mForbiddenNetworkCapabilities;
    }

    private boolean equalsNetCapabilitiesRequestable(NetworkCapabilities that) {
        return (this.mNetworkCapabilities & (-4349427713L)) == (that.mNetworkCapabilities & (-4349427713L)) && (this.mForbiddenNetworkCapabilities & (-4349427713L)) == ((-4349427713L) & that.mForbiddenNetworkCapabilities);
    }

    public void maybeMarkCapabilitiesRestricted() {
        if (NetworkCapabilitiesUtils.inferRestrictedCapability(this.mNetworkCapabilities)) {
            removeCapability(13);
        }
    }

    @Deprecated
    public void restrictCapabilitesForTestNetwork(int creatorUid) {
        restrictCapabilitiesForTestNetwork(creatorUid);
    }

    public void restrictCapabilitiesForTestNetwork(int creatorUid) {
        long originalCapabilities = this.mNetworkCapabilities;
        long originalTransportTypes = this.mTransportTypes;
        NetworkSpecifier originalSpecifier = this.mNetworkSpecifier;
        int originalSignalStrength = this.mSignalStrength;
        int originalOwnerUid = getOwnerUid();
        int[] originalAdministratorUids = getAdministratorUids();
        TransportInfo originalTransportInfo = getTransportInfo();
        Set<Integer> originalSubIds = getSubscriptionIds();
        Set<Integer> originalAllowedUids = new ArraySet<>(this.mAllowedUids);
        clearAll();
        if (0 != (BpfNetMapsConstants.PENALTY_BOX_ADMIN_MATCH & originalCapabilities)) {
            this.mTransportTypes = (originalTransportTypes & UNRESTRICTED_TEST_NETWORKS_ALLOWED_TRANSPORTS) | 128;
        } else {
            this.mTransportTypes = originalTransportTypes | 128;
        }
        if (hasSingleTransport(7)) {
            setSubscriptionIds(originalSubIds);
        }
        this.mNetworkCapabilities = TEST_NETWORKS_ALLOWED_CAPABILITIES & originalCapabilities;
        if (!hasTransport(0)) {
            this.mNetworkCapabilities |= TEST_NETWORKS_EXTRA_ALLOWED_CAPABILITIES_ON_NON_CELL & originalCapabilities;
        }
        this.mNetworkSpecifier = originalSpecifier;
        this.mSignalStrength = originalSignalStrength;
        this.mTransportInfo = originalTransportInfo;
        this.mAllowedUids.addAll(originalAllowedUids);
        if (originalOwnerUid == creatorUid) {
            setOwnerUid(creatorUid);
        }
        if (CollectionUtils.contains(originalAdministratorUids, creatorUid)) {
            setAdministratorUids(new int[]{creatorUid});
        }
    }

    public static boolean isValidTransport(int transportType) {
        return transportType >= 0 && transportType <= 10;
    }

    public NetworkCapabilities addTransportType(int transportType) {
        checkValidTransportType(transportType);
        this.mTransportTypes |= 1 << transportType;
        setNetworkSpecifier(this.mNetworkSpecifier);
        return this;
    }

    public NetworkCapabilities removeTransportType(int transportType) {
        checkValidTransportType(transportType);
        this.mTransportTypes &= ~(1 << transportType);
        setNetworkSpecifier(this.mNetworkSpecifier);
        return this;
    }

    public NetworkCapabilities setTransportType(int transportType, boolean value) {
        if (value) {
            addTransportType(transportType);
        } else {
            removeTransportType(transportType);
        }
        return this;
    }

    @SystemApi
    public int[] getTransportTypes() {
        return BitUtils.unpackBits(this.mTransportTypes);
    }

    public long getTransportTypesInternal() {
        return this.mTransportTypes;
    }

    public void setTransportTypes(int[] transportTypes) {
        this.mTransportTypes = BitUtils.packBits(transportTypes);
    }

    public boolean hasTransport(int transportType) {
        return isValidTransport(transportType) && (this.mTransportTypes & ((long) (1 << transportType))) != 0;
    }

    public boolean hasSingleTransport(int transportType) {
        return this.mTransportTypes == ((long) (1 << transportType));
    }

    public boolean hasSingleTransportBesidesTest(int transportType) {
        return (this.mTransportTypes & (-129)) == ((long) (1 << transportType));
    }

    private boolean satisfiedByTransportTypes(NetworkCapabilities nc) {
        return this.mTransportTypes == 0 || (this.mTransportTypes & nc.mTransportTypes) != 0;
    }

    public boolean equalsTransportTypes(NetworkCapabilities nc) {
        return nc.mTransportTypes == this.mTransportTypes;
    }

    public NetworkCapabilities setOwnerUid(int uid) {
        this.mOwnerUid = uid;
        return this;
    }

    public int getOwnerUid() {
        return this.mOwnerUid;
    }

    private boolean equalsOwnerUid(NetworkCapabilities nc) {
        return this.mOwnerUid == nc.mOwnerUid;
    }

    public NetworkCapabilities setAdministratorUids(int[] administratorUids) {
        this.mAdministratorUids = Arrays.copyOf(administratorUids, administratorUids.length);
        Arrays.sort(this.mAdministratorUids);
        for (int i = 0; i < this.mAdministratorUids.length - 1; i++) {
            if (this.mAdministratorUids[i] >= this.mAdministratorUids[i + 1]) {
                throw new IllegalArgumentException("All administrator UIDs must be unique");
            }
        }
        return this;
    }

    @SystemApi
    public int[] getAdministratorUids() {
        return Arrays.copyOf(this.mAdministratorUids, this.mAdministratorUids.length);
    }

    public boolean equalsAdministratorUids(NetworkCapabilities nc) {
        return Arrays.equals(this.mAdministratorUids, nc.mAdministratorUids);
    }

    public NetworkCapabilities setLinkUpstreamBandwidthKbps(int upKbps) {
        this.mLinkUpBandwidthKbps = upKbps;
        return this;
    }

    public int getLinkUpstreamBandwidthKbps() {
        return this.mLinkUpBandwidthKbps;
    }

    public NetworkCapabilities setLinkDownstreamBandwidthKbps(int downKbps) {
        this.mLinkDownBandwidthKbps = downKbps;
        return this;
    }

    public int getLinkDownstreamBandwidthKbps() {
        return this.mLinkDownBandwidthKbps;
    }

    private boolean satisfiedByLinkBandwidths(NetworkCapabilities nc) {
        return this.mLinkUpBandwidthKbps <= nc.mLinkUpBandwidthKbps && this.mLinkDownBandwidthKbps <= nc.mLinkDownBandwidthKbps;
    }

    private boolean equalsLinkBandwidths(NetworkCapabilities nc) {
        return this.mLinkUpBandwidthKbps == nc.mLinkUpBandwidthKbps && this.mLinkDownBandwidthKbps == nc.mLinkDownBandwidthKbps;
    }

    public static int minBandwidth(int a, int b) {
        if (a == 0) {
            return b;
        }
        if (b == 0) {
            return a;
        }
        return Math.min(a, b);
    }

    public static int maxBandwidth(int a, int b) {
        return Math.max(a, b);
    }

    public NetworkCapabilities setNetworkSpecifier(NetworkSpecifier networkSpecifier) {
        if (networkSpecifier != null && this.mTransportTypes != 128 && Long.bitCount(this.mTransportTypes & (-129)) != 1 && !specifierAcceptableForMultipleTransports(this.mTransportTypes)) {
            throw new IllegalStateException("Must have a single non-test transport specified to use setNetworkSpecifier");
        }
        this.mNetworkSpecifier = networkSpecifier;
        return this;
    }

    private boolean specifierAcceptableForMultipleTransports(long transportTypes) {
        return ((-129) & transportTypes) == 1025;
    }

    public NetworkCapabilities setTransportInfo(TransportInfo transportInfo) {
        this.mTransportInfo = transportInfo;
        return this;
    }

    public NetworkSpecifier getNetworkSpecifier() {
        return this.mNetworkSpecifier;
    }

    public TransportInfo getTransportInfo() {
        return this.mTransportInfo;
    }

    private boolean satisfiedBySpecifier(NetworkCapabilities nc) {
        return this.mNetworkSpecifier == null || this.mNetworkSpecifier.canBeSatisfiedBy(nc.mNetworkSpecifier) || (nc.mNetworkSpecifier instanceof MatchAllNetworkSpecifier);
    }

    private boolean equalsSpecifier(NetworkCapabilities nc) {
        return Objects.equals(this.mNetworkSpecifier, nc.mNetworkSpecifier);
    }

    private boolean equalsTransportInfo(NetworkCapabilities nc) {
        return Objects.equals(this.mTransportInfo, nc.mTransportInfo);
    }

    public NetworkCapabilities setSignalStrength(int signalStrength) {
        this.mSignalStrength = signalStrength;
        return this;
    }

    public boolean hasSignalStrength() {
        return this.mSignalStrength > Integer.MIN_VALUE;
    }

    public int getSignalStrength() {
        return this.mSignalStrength;
    }

    private boolean satisfiedBySignalStrength(NetworkCapabilities nc) {
        return this.mSignalStrength <= nc.mSignalStrength;
    }

    private boolean equalsSignalStrength(NetworkCapabilities nc) {
        return this.mSignalStrength == nc.mSignalStrength;
    }

    public NetworkCapabilities setSingleUid(int uid) {
        this.mUids = new ArraySet<>(1);
        this.mUids.add(new UidRange(uid, uid));
        return this;
    }

    public NetworkCapabilities setUids(Set<Range<Integer>> uids) {
        this.mUids = UidRange.fromIntRanges(uids);
        return this;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public Set<Range<Integer>> getUids() {
        return UidRange.toIntRanges(this.mUids);
    }

    public Set<UidRange> getUidRanges() {
        if (this.mUids == null) {
            return null;
        }
        return new ArraySet((ArraySet) this.mUids);
    }

    public boolean appliesToUid(int uid) {
        if (this.mUids == null) {
            return true;
        }
        Iterator<UidRange> it = this.mUids.iterator();
        while (it.hasNext()) {
            UidRange range = it.next();
            if (range.contains(uid)) {
                return true;
            }
        }
        return false;
    }

    public boolean equalsUids(NetworkCapabilities nc) {
        return UidRange.hasSameUids(nc.mUids, this.mUids);
    }

    public boolean satisfiedByUids(NetworkCapabilities nc) {
        if (nc.mUids == null || this.mUids == null) {
            return true;
        }
        Iterator<UidRange> it = this.mUids.iterator();
        while (it.hasNext()) {
            UidRange requiredRange = it.next();
            if (requiredRange.contains(nc.mOwnerUid)) {
                return true;
            }
            if (!nc.appliesToUidRange(requiredRange)) {
                return false;
            }
        }
        return true;
    }

    public boolean appliesToUidRange(UidRange requiredRange) {
        if (this.mUids == null) {
            return true;
        }
        Iterator<UidRange> it = this.mUids.iterator();
        while (it.hasNext()) {
            UidRange uidRange = it.next();
            if (uidRange.containsRange(requiredRange)) {
                return true;
            }
        }
        return false;
    }

    public void setAllowedUids(Set<Integer> uids) {
        if (uids == this.mAllowedUids) {
            return;
        }
        Objects.requireNonNull(uids);
        this.mAllowedUids.clear();
        this.mAllowedUids.addAll(uids);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public Set<Integer> getAllowedUids() {
        return new ArraySet((ArraySet) this.mAllowedUids);
    }

    public ArraySet<Integer> getAllowedUidsNoCopy() {
        return this.mAllowedUids;
    }

    public boolean isUidWithAccess(int uid) {
        return this.mAllowedUids.contains(Integer.valueOf(uid));
    }

    public boolean hasAllowedUids() {
        return !this.mAllowedUids.isEmpty();
    }

    private boolean equalsAllowedUids(NetworkCapabilities other) {
        return this.mAllowedUids.equals(other.mAllowedUids);
    }

    public NetworkCapabilities setSSID(String ssid) {
        this.mSSID = ssid;
        return this;
    }

    @SystemApi
    public String getSsid() {
        return this.mSSID;
    }

    public boolean equalsSSID(NetworkCapabilities nc) {
        return Objects.equals(this.mSSID, nc.mSSID);
    }

    public boolean satisfiedBySSID(NetworkCapabilities nc) {
        return this.mSSID == null || this.mSSID.equals(nc.mSSID);
    }

    private boolean satisfiedByNetworkCapabilities(NetworkCapabilities nc, boolean onlyImmutable) {
        return nc != null && satisfiedByNetCapabilities(nc, onlyImmutable) && satisfiedByTransportTypes(nc) && (onlyImmutable || satisfiedByLinkBandwidths(nc)) && satisfiedBySpecifier(nc) && satisfiedByEnterpriseCapabilitiesId(nc) && ((onlyImmutable || satisfiedBySignalStrength(nc)) && ((onlyImmutable || satisfiedByUids(nc)) && ((onlyImmutable || satisfiedBySSID(nc)) && ((onlyImmutable || satisfiedByRequestor(nc)) && (onlyImmutable || satisfiedBySubscriptionIds(nc))))));
    }

    @SystemApi
    public boolean satisfiedByNetworkCapabilities(NetworkCapabilities nc) {
        return satisfiedByNetworkCapabilities(nc, false);
    }

    public boolean satisfiedByImmutableNetworkCapabilities(NetworkCapabilities nc) {
        return satisfiedByNetworkCapabilities(nc, true);
    }

    public String describeImmutableDifferences(NetworkCapabilities that) {
        if (that == null) {
            return "other NetworkCapabilities was null";
        }
        StringJoiner joiner = new StringJoiner(", ");
        long oldImmutableCapabilities = this.mNetworkCapabilities & (-4617881601L);
        long newImmutableCapabilities = (-4617881601L) & that.mNetworkCapabilities;
        if (oldImmutableCapabilities != newImmutableCapabilities) {
            String before = capabilityNamesOf(BitUtils.unpackBits(oldImmutableCapabilities));
            String after = capabilityNamesOf(BitUtils.unpackBits(newImmutableCapabilities));
            joiner.add(String.format("immutable capabilities changed: %s -> %s", before, after));
        }
        if (!equalsSpecifier(that)) {
            NetworkSpecifier before2 = getNetworkSpecifier();
            NetworkSpecifier after2 = that.getNetworkSpecifier();
            joiner.add(String.format("specifier changed: %s -> %s", before2, after2));
        }
        if (!equalsTransportTypes(that)) {
            String before3 = transportNamesOf(getTransportTypes());
            String after3 = transportNamesOf(that.getTransportTypes());
            joiner.add(String.format("transports changed: %s -> %s", before3, after3));
        }
        String before4 = joiner.toString();
        return before4;
    }

    public String describeCapsDifferencesFrom(NetworkCapabilities old) {
        long oldCaps = old == null ? 0L : old.mNetworkCapabilities;
        return BitUtils.describeDifferences(oldCaps, this.mNetworkCapabilities, new NetworkCapabilities$$ExternalSyntheticLambda1());
    }

    public boolean equalRequestableCapabilities(NetworkCapabilities nc) {
        return nc != null && equalsNetCapabilitiesRequestable(nc) && equalsTransportTypes(nc) && equalsSpecifier(nc);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof NetworkCapabilities)) {
            return false;
        }
        NetworkCapabilities that = (NetworkCapabilities) obj;
        return equalsNetCapabilities(that) && equalsTransportTypes(that) && equalsLinkBandwidths(that) && equalsSignalStrength(that) && equalsSpecifier(that) && equalsTransportInfo(that) && equalsUids(that) && equalsAllowedUids(that) && equalsSSID(that) && equalsOwnerUid(that) && equalsPrivateDnsBroken(that) && equalsRequestor(that) && equalsAdministratorUids(that) && equalsSubscriptionIds(that) && equalsUnderlyingNetworks(that) && equalsEnterpriseCapabilitiesId(that);
    }

    public int hashCode() {
        return ((int) (this.mNetworkCapabilities & (-1))) + (((int) (this.mNetworkCapabilities >> 32)) * 3) + (((int) (this.mForbiddenNetworkCapabilities & (-1))) * 5) + (((int) (this.mForbiddenNetworkCapabilities >> 32)) * 7) + (((int) ((-1) & this.mTransportTypes)) * 11) + (((int) (this.mTransportTypes >> 32)) * 13) + (this.mLinkUpBandwidthKbps * 17) + (this.mLinkDownBandwidthKbps * 19) + (Objects.hashCode(this.mNetworkSpecifier) * 23) + (this.mSignalStrength * 29) + (this.mOwnerUid * 31) + (Objects.hashCode(this.mUids) * 37) + (Objects.hashCode(this.mAllowedUids) * 41) + (Objects.hashCode(this.mSSID) * 43) + (Objects.hashCode(this.mTransportInfo) * 47) + (Objects.hashCode(Boolean.valueOf(this.mPrivateDnsBroken)) * 53) + (Objects.hashCode(Integer.valueOf(this.mRequestorUid)) * 59) + (Objects.hashCode(this.mRequestorPackageName) * 61) + (Arrays.hashCode(this.mAdministratorUids) * 67) + (Objects.hashCode(this.mSubIds) * 71) + (Objects.hashCode(this.mUnderlyingNetworks) * 73) + (this.mEnterpriseId * 79);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private <T extends Parcelable> void writeParcelableArraySet(Parcel in, ArraySet<T> val, int flags) {
        int size = val != null ? val.size() : -1;
        in.writeInt(size);
        for (int i = 0; i < size; i++) {
            in.writeParcelable(val.valueAt(i), flags);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.mNetworkCapabilities & ALL_VALID_CAPABILITIES);
        dest.writeLong(this.mForbiddenNetworkCapabilities & ALL_VALID_CAPABILITIES);
        dest.writeLong(this.mTransportTypes & ALL_VALID_TRANSPORTS);
        dest.writeInt(this.mLinkUpBandwidthKbps);
        dest.writeInt(this.mLinkDownBandwidthKbps);
        dest.writeParcelable((Parcelable) this.mNetworkSpecifier, flags);
        dest.writeParcelable((Parcelable) this.mTransportInfo, flags);
        dest.writeInt(this.mSignalStrength);
        writeParcelableArraySet(dest, this.mUids, flags);
        dest.writeIntArray(CollectionUtils.toIntArray(this.mAllowedUids));
        dest.writeString(this.mSSID);
        dest.writeBoolean(this.mPrivateDnsBroken);
        dest.writeIntArray(getAdministratorUids());
        dest.writeInt(this.mOwnerUid);
        dest.writeInt(this.mRequestorUid);
        dest.writeString(this.mRequestorPackageName);
        dest.writeIntArray(CollectionUtils.toIntArray(this.mSubIds));
        dest.writeTypedList(this.mUnderlyingNetworks);
        dest.writeInt(this.mEnterpriseId & ALL_VALID_ENTERPRISE_IDS);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        if (0 != this.mTransportTypes) {
            sb.append(" Transports: ");
            BitUtils.appendStringRepresentationOfBitMaskToStringBuilder(sb, this.mTransportTypes, new BitUtils.NameOf() { // from class: android.net.NetworkCapabilities$$ExternalSyntheticLambda0
                @Override // android.net.connectivity.com.android.net.module.util.BitUtils.NameOf
                public final String nameOf(int i) {
                    return NetworkCapabilities.transportNameOf(i);
                }
            }, "|");
        }
        if (0 != this.mNetworkCapabilities) {
            sb.append(" Capabilities: ");
            BitUtils.appendStringRepresentationOfBitMaskToStringBuilder(sb, this.mNetworkCapabilities, new NetworkCapabilities$$ExternalSyntheticLambda1(), "&");
        }
        if (0 != this.mForbiddenNetworkCapabilities) {
            sb.append(" Forbidden: ");
            BitUtils.appendStringRepresentationOfBitMaskToStringBuilder(sb, this.mForbiddenNetworkCapabilities, new NetworkCapabilities$$ExternalSyntheticLambda1(), "&");
        }
        if (this.mLinkUpBandwidthKbps > 0) {
            sb.append(" LinkUpBandwidth>=").append(this.mLinkUpBandwidthKbps).append("Kbps");
        }
        if (this.mLinkDownBandwidthKbps > 0) {
            sb.append(" LinkDnBandwidth>=").append(this.mLinkDownBandwidthKbps).append("Kbps");
        }
        if (this.mNetworkSpecifier != null) {
            sb.append(" Specifier: <").append(this.mNetworkSpecifier).append(">");
        }
        if (this.mTransportInfo != null) {
            sb.append(" TransportInfo: <").append(this.mTransportInfo).append(">");
        }
        if (hasSignalStrength()) {
            sb.append(" SignalStrength: ").append(this.mSignalStrength);
        }
        if (this.mUids != null) {
            if (1 == this.mUids.size() && this.mUids.valueAt(0).count() == 1) {
                sb.append(" Uid: ").append(this.mUids.valueAt(0).start);
            } else {
                sb.append(" Uids: <").append(this.mUids).append(">");
            }
        }
        if (hasAllowedUids()) {
            sb.append(" AllowedUids: <").append(this.mAllowedUids).append(">");
        }
        if (this.mOwnerUid != -1) {
            sb.append(" OwnerUid: ").append(this.mOwnerUid);
        }
        if (this.mAdministratorUids != null && this.mAdministratorUids.length != 0) {
            sb.append(" AdminUids: ").append(Arrays.toString(this.mAdministratorUids));
        }
        if (this.mRequestorUid != -1) {
            sb.append(" RequestorUid: ").append(this.mRequestorUid);
        }
        if (this.mRequestorPackageName != null) {
            sb.append(" RequestorPkg: ").append(this.mRequestorPackageName);
        }
        if (this.mSSID != null) {
            sb.append(" SSID: ").append(this.mSSID);
        }
        if (this.mPrivateDnsBroken) {
            sb.append(" PrivateDnsBroken");
        }
        if (!this.mSubIds.isEmpty()) {
            sb.append(" SubscriptionIds: ").append(this.mSubIds);
        }
        if (this.mEnterpriseId != 0) {
            sb.append(" EnterpriseId: ");
            BitUtils.appendStringRepresentationOfBitMaskToStringBuilder(sb, this.mEnterpriseId, new BitUtils.NameOf() { // from class: android.net.NetworkCapabilities$$ExternalSyntheticLambda2
                @Override // android.net.connectivity.com.android.net.module.util.BitUtils.NameOf
                public final String nameOf(int i) {
                    String enterpriseIdNameOf;
                    enterpriseIdNameOf = NetworkCapabilities.enterpriseIdNameOf(i);
                    return enterpriseIdNameOf;
                }
            }, "&");
        }
        sb.append(" UnderlyingNetworks: ");
        if (this.mUnderlyingNetworks != null) {
            sb.append("[");
            StringJoiner joiner = new StringJoiner(",");
            for (int i = 0; i < this.mUnderlyingNetworks.size(); i++) {
                joiner.add(this.mUnderlyingNetworks.get(i).toString());
            }
            sb.append(joiner.toString());
            sb.append("]");
        } else {
            sb.append("Null");
        }
        sb.append("]");
        return sb.toString();
    }

    public static String capabilityNamesOf(int[] capabilities) {
        StringJoiner joiner = new StringJoiner("|");
        if (capabilities != null) {
            for (int c : capabilities) {
                joiner.add(capabilityNameOf(c));
            }
        }
        return joiner.toString();
    }

    public static String capabilityNameOf(int capability) {
        switch (capability) {
            case 0:
                return "MMS";
            case 1:
                return "SUPL";
            case 2:
                return "DUN";
            case 3:
                return "FOTA";
            case 4:
                return "IMS";
            case 5:
                return "CBS";
            case 6:
                return "WIFI_P2P";
            case 7:
                return "IA";
            case 8:
                return "RCS";
            case 9:
                return "XCAP";
            case 10:
                return "EIMS";
            case 11:
                return "NOT_METERED";
            case 12:
                return "INTERNET";
            case 13:
                return "NOT_RESTRICTED";
            case 14:
                return "TRUSTED";
            case 15:
                return "NOT_VPN";
            case 16:
                return "VALIDATED";
            case 17:
                return "CAPTIVE_PORTAL";
            case 18:
                return "NOT_ROAMING";
            case 19:
                return "FOREGROUND";
            case 20:
                return "NOT_CONGESTED";
            case 21:
                return "NOT_SUSPENDED";
            case 22:
                return "OEM_PAID";
            case 23:
                return "MCX";
            case 24:
                return "PARTIAL_CONNECTIVITY";
            case 25:
                return "TEMPORARILY_NOT_METERED";
            case 26:
                return "OEM_PRIVATE";
            case 27:
                return "VEHICLE_INTERNAL";
            case 28:
                return "NOT_VCN_MANAGED";
            case 29:
                return "ENTERPRISE";
            case 30:
                return "VSIM";
            case 31:
                return "BIP";
            case 32:
                return "HEAD_UNIT";
            case 33:
                return "MMTEL";
            case 34:
                return "PRIORITIZE_LATENCY";
            case NET_CAPABILITY_PRIORITIZE_BANDWIDTH /* 35 */:
                return "PRIORITIZE_BANDWIDTH";
            case NET_CAPABILITY_LOCAL_NETWORK /* 36 */:
                return "LOCAL_NETWORK";
            case 37:
                return "NOT_BANDWIDTH_CONSTRAINED";
            default:
                return Integer.toString(capability);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String enterpriseIdNameOf(int capability) {
        return Integer.toString(capability);
    }

    public static String transportNamesOf(int[] types) {
        StringJoiner joiner = new StringJoiner("|");
        if (types != null) {
            for (int t : types) {
                joiner.add(transportNameOf(t));
            }
        }
        return joiner.toString();
    }

    public static String transportNameOf(int transport) {
        if (!isValidTransport(transport)) {
            return "UNKNOWN";
        }
        return TRANSPORT_NAMES[transport];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkValidTransportType(int transport) {
        if (!isValidTransport(transport)) {
            throw new IllegalArgumentException("Invalid TransportType " + transport);
        }
    }

    private static boolean isValidCapability(int capability) {
        return capability >= 0 && capability <= 37;
    }

    private static boolean isValidEnterpriseId(int enterpriseId) {
        return enterpriseId >= 1 && enterpriseId <= 5;
    }

    private static void checkValidEnterpriseId(int enterpriseId) {
        if (!isValidEnterpriseId(enterpriseId)) {
            throw new IllegalArgumentException("enterprise capability identifier " + enterpriseId + " is out of range");
        }
    }

    public boolean isMetered() {
        return !hasCapability(11);
    }

    @SystemApi
    public boolean isPrivateDnsBroken() {
        return this.mPrivateDnsBroken;
    }

    public void setPrivateDnsBroken(boolean broken) {
        this.mPrivateDnsBroken = broken;
    }

    private boolean equalsPrivateDnsBroken(NetworkCapabilities nc) {
        return this.mPrivateDnsBroken == nc.mPrivateDnsBroken;
    }

    public NetworkCapabilities setRequestorUid(int uid) {
        this.mRequestorUid = uid;
        return this;
    }

    public int getRequestorUid() {
        return this.mRequestorUid;
    }

    public NetworkCapabilities setRequestorPackageName(String packageName) {
        this.mRequestorPackageName = packageName;
        return this;
    }

    public String getRequestorPackageName() {
        return this.mRequestorPackageName;
    }

    public NetworkCapabilities setRequestorUidAndPackageName(int uid, String packageName) {
        return setRequestorUid(uid).setRequestorPackageName(packageName);
    }

    private boolean satisfiedByRequestor(NetworkCapabilities nc) {
        if (this.mRequestorUid == -1 || nc.mRequestorUid == -1) {
            return true;
        }
        if (this.mRequestorUid != nc.mRequestorUid) {
            return false;
        }
        if (nc.mRequestorPackageName == null || this.mRequestorPackageName == null) {
            return true;
        }
        return TextUtils.equals(this.mRequestorPackageName, nc.mRequestorPackageName);
    }

    private boolean equalsRequestor(NetworkCapabilities nc) {
        return this.mRequestorUid == nc.mRequestorUid && TextUtils.equals(this.mRequestorPackageName, nc.mRequestorPackageName);
    }

    public NetworkCapabilities setSubscriptionIds(Set<Integer> subIds) {
        this.mSubIds = new ArraySet<>((Collection) Objects.requireNonNull(subIds));
        return this;
    }

    public Set<Integer> getSubscriptionIds() {
        return new ArraySet((ArraySet) this.mSubIds);
    }

    private boolean equalsSubscriptionIds(NetworkCapabilities nc) {
        return Objects.equals(this.mSubIds, nc.mSubIds);
    }

    private boolean satisfiedBySubscriptionIds(NetworkCapabilities nc) {
        if (this.mSubIds.isEmpty()) {
            return true;
        }
        if (nc.mSubIds.isEmpty()) {
            return false;
        }
        Iterator<Integer> it = nc.mSubIds.iterator();
        while (it.hasNext()) {
            Integer subId = it.next();
            if (this.mSubIds.contains(subId)) {
                return true;
            }
        }
        return false;
    }

    public long getApplicableRedactions() {
        if (this.mTransportInfo == null) {
            return 0L;
        }
        return this.mTransportInfo.getApplicableRedactions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NetworkCapabilities removeDefaultCapabilites() {
        this.mNetworkCapabilities &= ~DEFAULT_CAPABILITIES;
        return this;
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private final NetworkCapabilities mCaps;

        public Builder() {
            this.mCaps = new NetworkCapabilities();
        }

        public Builder(NetworkCapabilities nc) {
            Objects.requireNonNull(nc);
            this.mCaps = new NetworkCapabilities(nc);
        }

        public static Builder withoutDefaultCapabilities() {
            NetworkCapabilities nc = new NetworkCapabilities();
            nc.removeDefaultCapabilites();
            return new Builder(nc);
        }

        public Builder addTransportType(int transportType) {
            NetworkCapabilities.checkValidTransportType(transportType);
            this.mCaps.addTransportType(transportType);
            return this;
        }

        public Builder removeTransportType(int transportType) {
            NetworkCapabilities.checkValidTransportType(transportType);
            this.mCaps.removeTransportType(transportType);
            return this;
        }

        public Builder addCapability(int capability) {
            this.mCaps.setCapability(capability, true);
            return this;
        }

        public Builder removeCapability(int capability) {
            this.mCaps.setCapability(capability, false);
            return this;
        }

        public Builder addForbiddenCapability(int capability) {
            this.mCaps.addForbiddenCapability(capability);
            return this;
        }

        public Builder removeForbiddenCapability(int capability) {
            this.mCaps.removeForbiddenCapability(capability);
            return this;
        }

        public Builder addEnterpriseId(int enterpriseId) {
            this.mCaps.addEnterpriseId(enterpriseId);
            return this;
        }

        public Builder removeEnterpriseId(int enterpriseId) {
            this.mCaps.removeEnterpriseId(enterpriseId);
            return this;
        }

        public Builder setOwnerUid(int ownerUid) {
            this.mCaps.setOwnerUid(ownerUid);
            return this;
        }

        public Builder setAdministratorUids(int[] administratorUids) {
            Objects.requireNonNull(administratorUids);
            this.mCaps.setAdministratorUids(administratorUids);
            return this;
        }

        public Builder setLinkUpstreamBandwidthKbps(int upKbps) {
            this.mCaps.setLinkUpstreamBandwidthKbps(upKbps);
            return this;
        }

        public Builder setLinkDownstreamBandwidthKbps(int downKbps) {
            this.mCaps.setLinkDownstreamBandwidthKbps(downKbps);
            return this;
        }

        public Builder setNetworkSpecifier(NetworkSpecifier specifier) {
            this.mCaps.setNetworkSpecifier(specifier);
            return this;
        }

        public Builder setTransportInfo(TransportInfo info) {
            this.mCaps.setTransportInfo(info);
            return this;
        }

        public Builder setSignalStrength(int signalStrength) {
            this.mCaps.setSignalStrength(signalStrength);
            return this;
        }

        public Builder setSsid(String ssid) {
            this.mCaps.setSSID(ssid);
            return this;
        }

        public Builder setRequestorUid(int uid) {
            this.mCaps.setRequestorUid(uid);
            return this;
        }

        public Builder setRequestorPackageName(String packageName) {
            this.mCaps.setRequestorPackageName(packageName);
            return this;
        }

        @SystemApi
        public Builder setSubscriptionIds(Set<Integer> subIds) {
            this.mCaps.setSubscriptionIds(subIds);
            return this;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public Builder setUids(Set<Range<Integer>> uids) {
            this.mCaps.setUids(uids);
            return this;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public Builder setAllowedUids(Set<Integer> uids) {
            Objects.requireNonNull(uids);
            this.mCaps.setAllowedUids(uids);
            return this;
        }

        public Builder setUnderlyingNetworks(List<Network> networks) {
            this.mCaps.setUnderlyingNetworks(networks);
            return this;
        }

        public NetworkCapabilities build() {
            if (this.mCaps.getOwnerUid() != -1 && !CollectionUtils.contains(this.mCaps.getAdministratorUids(), this.mCaps.getOwnerUid())) {
                throw new IllegalStateException("The owner UID must be included in  administrator UIDs.");
            }
            if (this.mCaps.getEnterpriseIds().length != 0 && !this.mCaps.hasCapability(29)) {
                throw new IllegalStateException("Enterprise capability identifier is applicable only with ENTERPRISE capability.");
            }
            return new NetworkCapabilities(this.mCaps);
        }
    }
}
