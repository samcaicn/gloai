package android.net;

import android.annotation.SystemApi;
import android.app.usage.NetworkStatsManager;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.connectivity.com.android.net.module.util.CollectionUtils;
import android.net.connectivity.com.android.net.module.util.NetworkIdentityUtils;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class NetworkTemplate implements Parcelable {
    public static final int MATCH_BLUETOOTH = 8;
    public static final int MATCH_CARRIER = 10;
    public static final int MATCH_ETHERNET = 5;
    public static final int MATCH_MOBILE = 1;
    public static final int MATCH_PROXY = 9;
    public static final int MATCH_TEST = 11;
    public static final int MATCH_WIFI = 4;
    public static final int NETWORK_TYPE_ALL = -1;
    public static final int OEM_MANAGED_ALL = -1;
    public static final int OEM_MANAGED_NO = 0;
    public static final int OEM_MANAGED_PAID = 1;
    public static final int OEM_MANAGED_PRIVATE = 2;
    public static final int OEM_MANAGED_YES = -2;
    private final int mDefaultNetwork;
    private final int mMatchRule;
    private final String[] mMatchSubscriberIds;
    private final String[] mMatchWifiNetworkKeys;
    private final int mMetered;
    private final int mOemManaged;
    private final int mRatType;
    private final int mRoaming;
    private static final String TAG = NetworkTemplate.class.getSimpleName();
    public static final String WIFI_NETWORKID_ALL = null;
    public static final String WIFI_NETWORK_KEY_ALL = WIFI_NETWORKID_ALL;
    public static final Parcelable.Creator<NetworkTemplate> CREATOR = new Parcelable.Creator<NetworkTemplate>() { // from class: android.net.NetworkTemplate.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkTemplate createFromParcel(Parcel in) {
            return new NetworkTemplate(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkTemplate[] newArray(int size) {
            return new NetworkTemplate[size];
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface OemManaged {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface TemplateMatchRule {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isKnownMatchRule(int rule) {
        switch (rule) {
            case 1:
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
            case 11:
                return true;
            case 2:
            case 3:
            case 6:
            case 7:
            default:
                return false;
        }
    }

    private static Set<String> setOf(String item) {
        if (item == null) {
            Set<String> set = new HashSet<>();
            set.add(null);
            return Collections.unmodifiableSet(set);
        }
        return Set.of(item);
    }

    private static void throwAtLeastU() {
        if (SdkLevel.isAtLeastU()) {
            throw new UnsupportedOperationException("Method not supported on Android U or above");
        }
    }

    @Deprecated
    public static NetworkTemplate buildTemplateMobileAll(String subscriberId) {
        return new Builder(1).setMeteredness(1).setSubscriberIds(setOf(subscriberId)).build();
    }

    @Deprecated
    public static NetworkTemplate buildTemplateMobileWildcard() {
        return new Builder(1).setMeteredness(1).build();
    }

    @Deprecated
    public static NetworkTemplate buildTemplateWifiWildcard() {
        return new Builder(4).build();
    }

    @Deprecated
    public static NetworkTemplate buildTemplateWifi() {
        return buildTemplateWifiWildcard();
    }

    @Deprecated
    public static NetworkTemplate buildTemplateEthernet() {
        return new Builder(5).build();
    }

    public static NetworkTemplate buildTemplateBluetooth() {
        return new Builder(8).build();
    }

    public static NetworkTemplate buildTemplateProxy() {
        return new NetworkTemplate(9, null, null);
    }

    public static NetworkTemplate buildTemplateCarrierMetered(String subscriberId) {
        throwAtLeastU();
        return new Builder(10).setSubscriberIds(Set.of(subscriberId)).setMeteredness(1).build();
    }

    public static NetworkTemplate buildTemplateMobileWithRatType(String subscriberId, int ratType, int metered) {
        Set<String> of;
        throwAtLeastU();
        Builder builder = new Builder(1);
        if (TextUtils.isEmpty(subscriberId)) {
            of = Collections.emptySet();
        } else {
            of = Set.of(subscriberId);
        }
        return builder.setSubscriberIds(of).setMeteredness(metered).setRatType(ratType).build();
    }

    public static NetworkTemplate buildTemplateWifi(String wifiNetworkKey) {
        return new Builder(4).setWifiNetworkKeys(Set.of(wifiNetworkKey)).build();
    }

    public static NetworkTemplate buildTemplateWifi(String wifiNetworkKey, String subscriberId) {
        Set<String> of;
        throwAtLeastU();
        Builder subscriberIds = new Builder(4).setSubscriberIds(setOf(subscriberId));
        if (wifiNetworkKey == null) {
            of = Collections.emptySet();
        } else {
            of = Set.of(wifiNetworkKey);
        }
        return subscriberIds.setWifiNetworkKeys(of).build();
    }

    private static void checkValidMatchSubscriberIds(int matchRule, String[] matchSubscriberIds) {
        switch (matchRule) {
            case 1:
                int firstSdk = Build.VERSION.DEVICE_INITIAL_SDK_INT;
                if (firstSdk > 33 && CollectionUtils.contains(matchSubscriberIds, (Object) null)) {
                    throw new IllegalArgumentException("checkValidMatchSubscriberIds list of ids may not contain null for rule " + getMatchRuleName(matchRule));
                }
                return;
            case 10:
                if (matchSubscriberIds.length == 0) {
                    throw new IllegalArgumentException("matchSubscriberIds may not contain null for rule " + getMatchRuleName(matchRule));
                }
                if (CollectionUtils.contains(matchSubscriberIds, (Object) null)) {
                    throw new IllegalArgumentException("matchSubscriberIds may not contain null for rule " + getMatchRuleName(matchRule));
                }
                return;
            default:
                return;
        }
    }

    @Deprecated
    public NetworkTemplate(int matchRule, String subscriberId, String wifiNetworkKey) {
        this(getBackwardsCompatibleMatchRule(matchRule), subscriberId != null ? new String[]{subscriberId} : new String[0], wifiNetworkKey != null ? new String[]{wifiNetworkKey} : new String[0], getMeterednessForBackwardsCompatibility(matchRule), -1, -1, -1, -1);
        if (matchRule == 6 || matchRule == 7) {
            Log.e(TAG, "Use MATCH_MOBILE with empty subscriberIds or MATCH_WIFI with empty wifiNetworkKeys instead of template with matchRule=" + matchRule);
        }
    }

    private static int getBackwardsCompatibleMatchRule(int matchRule) {
        if (6 == matchRule) {
            return 1;
        }
        if (7 == matchRule) {
            return 4;
        }
        return matchRule;
    }

    private static int getMeterednessForBackwardsCompatibility(int matchRule) {
        return (getBackwardsCompatibleMatchRule(matchRule) == 1 || matchRule == 10) ? 1 : -1;
    }

    public NetworkTemplate(int matchRule, String subscriberId, String[] matchSubscriberIds, String wifiNetworkKey) {
        this(getBackwardsCompatibleMatchRule(matchRule), matchSubscriberIds, wifiNetworkKey != null ? new String[]{wifiNetworkKey} : new String[0], getMeterednessForBackwardsCompatibility(matchRule), -1, -1, -1, -1);
    }

    public NetworkTemplate(int matchRule, String subscriberId, String[] matchSubscriberIds, String[] matchWifiNetworkKeys, int metered, int roaming, int defaultNetwork, int ratType, int oemManaged, int subscriberIdMatchRule) {
        this(getBackwardsCompatibleMatchRule(matchRule), matchSubscriberIds == null ? new String[0] : matchSubscriberIds, matchWifiNetworkKeys, metered, roaming, defaultNetwork, ratType, oemManaged);
        throwAtLeastU();
    }

    public NetworkTemplate(int matchRule, String[] matchSubscriberIds, String[] matchWifiNetworkKeys, int metered, int roaming, int defaultNetwork, int ratType, int oemManaged) {
        Objects.requireNonNull(matchWifiNetworkKeys);
        Objects.requireNonNull(matchSubscriberIds);
        this.mMatchRule = matchRule;
        this.mMatchSubscriberIds = matchSubscriberIds;
        this.mMatchWifiNetworkKeys = matchWifiNetworkKeys;
        this.mMetered = metered;
        this.mRoaming = roaming;
        this.mDefaultNetwork = defaultNetwork;
        this.mRatType = ratType;
        this.mOemManaged = oemManaged;
        checkValidMatchSubscriberIds(matchRule, matchSubscriberIds);
        if (!isKnownMatchRule(matchRule)) {
            throw new IllegalArgumentException("Unknown network template rule " + matchRule + " will not match any identity.");
        }
    }

    private NetworkTemplate(Parcel in) {
        this.mMatchRule = in.readInt();
        this.mMatchSubscriberIds = in.createStringArray();
        this.mMatchWifiNetworkKeys = in.createStringArray();
        this.mMetered = in.readInt();
        this.mRoaming = in.readInt();
        this.mDefaultNetwork = in.readInt();
        this.mRatType = in.readInt();
        this.mOemManaged = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mMatchRule);
        dest.writeStringArray(this.mMatchSubscriberIds);
        dest.writeStringArray(this.mMatchWifiNetworkKeys);
        dest.writeInt(this.mMetered);
        dest.writeInt(this.mRoaming);
        dest.writeInt(this.mDefaultNetwork);
        dest.writeInt(this.mRatType);
        dest.writeInt(this.mOemManaged);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder("NetworkTemplate: ");
        builder.append("matchRule=").append(getMatchRuleName(this.mMatchRule));
        if (this.mMatchSubscriberIds != null) {
            builder.append(", matchSubscriberIds=").append(Arrays.toString(NetworkIdentityUtils.scrubSubscriberIds(this.mMatchSubscriberIds)));
        }
        builder.append(", matchWifiNetworkKeys=").append(Arrays.toString(this.mMatchWifiNetworkKeys));
        if (this.mMetered != -1) {
            builder.append(", metered=").append(NetworkStats.meteredToString(this.mMetered));
        }
        if (this.mRoaming != -1) {
            builder.append(", roaming=").append(NetworkStats.roamingToString(this.mRoaming));
        }
        if (this.mDefaultNetwork != -1) {
            builder.append(", defaultNetwork=").append(NetworkStats.defaultNetworkToString(this.mDefaultNetwork));
        }
        if (this.mRatType != -1) {
            builder.append(", ratType=").append(this.mRatType);
        }
        if (this.mOemManaged != -1) {
            builder.append(", oemManaged=").append(getOemManagedNames(this.mOemManaged));
        }
        return builder.toString();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mMatchRule), Integer.valueOf(Arrays.hashCode(this.mMatchSubscriberIds)), Integer.valueOf(Arrays.hashCode(this.mMatchWifiNetworkKeys)), Integer.valueOf(this.mMetered), Integer.valueOf(this.mRoaming), Integer.valueOf(this.mDefaultNetwork), Integer.valueOf(this.mRatType), Integer.valueOf(this.mOemManaged));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NetworkTemplate)) {
            return false;
        }
        NetworkTemplate other = (NetworkTemplate) obj;
        return this.mMatchRule == other.mMatchRule && this.mMetered == other.mMetered && this.mRoaming == other.mRoaming && this.mDefaultNetwork == other.mDefaultNetwork && this.mRatType == other.mRatType && this.mOemManaged == other.mOemManaged && Arrays.equals(this.mMatchSubscriberIds, other.mMatchSubscriberIds) && Arrays.equals(this.mMatchWifiNetworkKeys, other.mMatchWifiNetworkKeys);
    }

    public boolean isMatchRuleMobile() {
        switch (this.mMatchRule) {
            case 1:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public int getMatchRule() {
        return this.mMatchRule;
    }

    @Deprecated
    public String getSubscriberId() {
        if (CollectionUtils.isEmpty(this.mMatchSubscriberIds)) {
            return null;
        }
        return this.mMatchSubscriberIds[0];
    }

    public Set<String> getSubscriberIds() {
        return new ArraySet(Arrays.asList(this.mMatchSubscriberIds));
    }

    public Set<String> getWifiNetworkKeys() {
        return new ArraySet(Arrays.asList(this.mMatchWifiNetworkKeys));
    }

    public String getNetworkId() {
        if (getWifiNetworkKeys().isEmpty()) {
            return null;
        }
        return getWifiNetworkKeys().iterator().next();
    }

    public int getMeteredness() {
        return this.mMetered;
    }

    public int getRoaming() {
        return this.mRoaming;
    }

    public int getDefaultNetworkStatus() {
        return this.mDefaultNetwork;
    }

    public int getRatType() {
        return this.mRatType;
    }

    public int getOemManaged() {
        return this.mOemManaged;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public boolean matches(NetworkIdentity ident) {
        Objects.requireNonNull(ident);
        if (!matchesMetered(ident) || !matchesRoaming(ident) || !matchesDefaultNetwork(ident) || !matchesOemNetwork(ident)) {
            return false;
        }
        switch (this.mMatchRule) {
            case 1:
                return matchesMobile(ident);
            case 2:
            case 3:
            case 6:
            case 7:
            default:
                return false;
            case 4:
                return matchesWifi(ident);
            case 5:
                return matchesEthernet(ident);
            case 8:
                return matchesBluetooth(ident);
            case 9:
                return matchesProxy(ident);
            case 10:
                return matchesCarrier(ident);
            case 11:
                return matchesTest(ident);
        }
    }

    private boolean matchesMetered(NetworkIdentity ident) {
        if (this.mMetered == -1) {
            return true;
        }
        if (this.mMetered == 1 && ident.mMetered) {
            return true;
        }
        return this.mMetered == 0 && !ident.mMetered;
    }

    private boolean matchesRoaming(NetworkIdentity ident) {
        if (this.mRoaming == -1) {
            return true;
        }
        if (this.mRoaming == 1 && ident.mRoaming) {
            return true;
        }
        return this.mRoaming == 0 && !ident.mRoaming;
    }

    private boolean matchesDefaultNetwork(NetworkIdentity ident) {
        if (this.mDefaultNetwork == -1) {
            return true;
        }
        if (this.mDefaultNetwork == 1 && ident.mDefaultNetwork) {
            return true;
        }
        return this.mDefaultNetwork == 0 && !ident.mDefaultNetwork;
    }

    private boolean matchesOemNetwork(NetworkIdentity ident) {
        return this.mOemManaged == -1 || (this.mOemManaged == -2 && ident.mOemManaged != 0) || this.mOemManaged == ident.mOemManaged;
    }

    private boolean matchesCollapsedRatType(NetworkIdentity ident) {
        return this.mRatType == -1 || NetworkStatsManager.getCollapsedRatType(this.mRatType) == NetworkStatsManager.getCollapsedRatType(ident.mRatType);
    }

    public boolean matchesSubscriberId(String subscriberId) {
        return this.mMatchSubscriberIds.length == 0 || CollectionUtils.contains(this.mMatchSubscriberIds, subscriberId);
    }

    private boolean matchesWifiNetworkKey(String wifiNetworkKey) {
        if (wifiNetworkKey == null) {
            return CollectionUtils.isEmpty(this.mMatchWifiNetworkKeys);
        }
        return CollectionUtils.isEmpty(this.mMatchWifiNetworkKeys) || CollectionUtils.contains(this.mMatchWifiNetworkKeys, wifiNetworkKey);
    }

    private boolean matchesMobile(NetworkIdentity ident) {
        if (ident.mType == 6) {
            return true;
        }
        return (CollectionUtils.isEmpty(this.mMatchSubscriberIds) || CollectionUtils.contains(this.mMatchSubscriberIds, ident.mSubscriberId)) && ident.mType == 0 && matchesCollapsedRatType(ident);
    }

    private boolean matchesWifi(NetworkIdentity ident) {
        switch (ident.mType) {
            case 1:
                return matchesSubscriberId(ident.mSubscriberId) && matchesWifiNetworkKey(ident.mWifiNetworkKey);
            case 13:
                return CollectionUtils.isEmpty(this.mMatchWifiNetworkKeys);
            default:
                return false;
        }
    }

    private boolean matchesEthernet(NetworkIdentity ident) {
        if (ident.mType == 9) {
            return true;
        }
        return false;
    }

    private boolean matchesCarrier(NetworkIdentity ident) {
        return (ident.mSubscriberId == null || CollectionUtils.isEmpty(this.mMatchSubscriberIds) || !CollectionUtils.contains(this.mMatchSubscriberIds, ident.mSubscriberId)) ? false : true;
    }

    private boolean matchesTest(NetworkIdentity ident) {
        return ident.mType == 18 && (CollectionUtils.isEmpty(this.mMatchWifiNetworkKeys) || CollectionUtils.contains(this.mMatchWifiNetworkKeys, ident.mWifiNetworkKey));
    }

    private boolean matchesBluetooth(NetworkIdentity ident) {
        if (ident.mType == 7) {
            return true;
        }
        return false;
    }

    private boolean matchesProxy(NetworkIdentity ident) {
        return ident.mType == 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getMatchRuleName(int matchRule) {
        switch (matchRule) {
            case 1:
                return "MOBILE";
            case 2:
            case 3:
            case 6:
            case 7:
            default:
                return "UNKNOWN(" + matchRule + ")";
            case 4:
                return "WIFI";
            case 5:
                return "ETHERNET";
            case 8:
                return "BLUETOOTH";
            case 9:
                return "PROXY";
            case 10:
                return "CARRIER";
            case 11:
                return "TEST";
        }
    }

    private static String getOemManagedNames(int oemManaged) {
        switch (oemManaged) {
            case -2:
                return "OEM_MANAGED_YES";
            case -1:
                return "OEM_MANAGED_ALL";
            case 0:
                return "OEM_MANAGED_NO";
            default:
                return NetworkIdentity.getOemManagedNames(oemManaged);
        }
    }

    public static NetworkTemplate normalize(NetworkTemplate template, String[] merged) {
        return normalizeImpl(template, Collections.singletonList(merged));
    }

    public static NetworkTemplate normalize(NetworkTemplate template, List<String[]> mergedList) {
        throwAtLeastU();
        return normalizeImpl(template, mergedList);
    }

    private static NetworkTemplate normalizeImpl(NetworkTemplate template, List<String[]> mergedList) {
        if (CollectionUtils.isEmpty(template.mMatchSubscriberIds)) {
            return template;
        }
        for (String[] merged : mergedList) {
            if (CollectionUtils.contains(merged, template.mMatchSubscriberIds[0])) {
                String[] matchWifiNetworkKeys = template.mMatchWifiNetworkKeys;
                return new NetworkTemplate(template.mMatchRule, merged, CollectionUtils.isEmpty(matchWifiNetworkKeys) ? new String[0] : new String[]{matchWifiNetworkKeys[0]}, (template.mMatchRule == 1 || template.mMatchRule == 10) ? 1 : -1, -1, -1, -1, -1);
            }
        }
        return template;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private int mDefaultNetwork;
        private final int mMatchRule;
        private final SortedSet<String> mMatchSubscriberIds = new TreeSet(Comparator.nullsFirst(Comparator.naturalOrder()));
        private final SortedSet<String> mMatchWifiNetworkKeys = new TreeSet();
        private int mMetered;
        private int mOemManaged;
        private int mRatType;
        private int mRoaming;

        public Builder(int matchRule) {
            assertRequestableMatchRule(matchRule);
            this.mMatchRule = matchRule;
            this.mMetered = -1;
            this.mRoaming = -1;
            this.mDefaultNetwork = -1;
            this.mRatType = -1;
            this.mOemManaged = -1;
        }

        public Builder setSubscriberIds(Set<String> subscriberIds) {
            Objects.requireNonNull(subscriberIds);
            this.mMatchSubscriberIds.clear();
            this.mMatchSubscriberIds.addAll(subscriberIds);
            return this;
        }

        public Builder setWifiNetworkKeys(Set<String> wifiNetworkKeys) {
            Objects.requireNonNull(wifiNetworkKeys);
            for (String key : wifiNetworkKeys) {
                if (key == null) {
                    throw new IllegalArgumentException("Null is not a valid key");
                }
            }
            this.mMatchWifiNetworkKeys.clear();
            this.mMatchWifiNetworkKeys.addAll(wifiNetworkKeys);
            return this;
        }

        public Builder setMeteredness(int metered) {
            this.mMetered = metered;
            return this;
        }

        public Builder setRoaming(int roaming) {
            this.mRoaming = roaming;
            return this;
        }

        public Builder setDefaultNetworkStatus(int defaultNetwork) {
            this.mDefaultNetwork = defaultNetwork;
            return this;
        }

        public Builder setRatType(int ratType) {
            this.mRatType = ratType;
            return this;
        }

        public Builder setOemManaged(int oemManaged) {
            this.mOemManaged = oemManaged;
            return this;
        }

        private static void assertRequestableMatchRule(int matchRule) {
            if (!NetworkTemplate.isKnownMatchRule(matchRule)) {
                throw new IllegalArgumentException("Invalid match rule: " + NetworkTemplate.getMatchRuleName(matchRule));
            }
        }

        private void assertRequestableParameters() {
            validateWifiNetworkKeys();
        }

        private void validateWifiNetworkKeys() {
            if (this.mMatchRule != 4 && this.mMatchRule != 11 && !this.mMatchWifiNetworkKeys.isEmpty()) {
                throw new IllegalArgumentException("Trying to build non wifi match rule: " + this.mMatchRule + " with wifi network keys");
            }
        }

        public NetworkTemplate build() {
            assertRequestableParameters();
            return new NetworkTemplate(this.mMatchRule, (String[]) this.mMatchSubscriberIds.toArray(new String[0]), (String[]) this.mMatchWifiNetworkKeys.toArray(new String[0]), this.mMetered, this.mRoaming, this.mDefaultNetwork, this.mRatType, this.mOemManaged);
        }
    }
}
