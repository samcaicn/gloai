package android.net;

import android.annotation.SystemApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.connectivity.com.android.net.module.util.ConnectivitySettingsUtils;
import android.net.connectivity.com.android.net.module.util.ProxyUtils;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import android.util.Range;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Duration;
import java.util.Set;
import java.util.StringJoiner;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ConnectivitySettingsManager {
    public static final String CAPTIVE_PORTAL_HTTP_URL = "captive_portal_http_url";
    public static final String CAPTIVE_PORTAL_MODE = "captive_portal_mode";
    public static final int CAPTIVE_PORTAL_MODE_AVOID = 2;
    public static final int CAPTIVE_PORTAL_MODE_IGNORE = 0;
    public static final int CAPTIVE_PORTAL_MODE_PROMPT = 1;
    public static final String CONNECTIVITY_RELEASE_PENDING_INTENT_DELAY_MS = "connectivity_release_pending_intent_delay_ms";
    public static final String DATA_ACTIVITY_TIMEOUT_MOBILE = "data_activity_timeout_mobile";
    public static final String DATA_ACTIVITY_TIMEOUT_WIFI = "data_activity_timeout_wifi";
    private static final int DNS_RESOLVER_DEFAULT_MAX_SAMPLES = 64;
    private static final int DNS_RESOLVER_DEFAULT_MIN_SAMPLES = 8;
    public static final String DNS_RESOLVER_MAX_SAMPLES = "dns_resolver_max_samples";
    public static final String DNS_RESOLVER_MIN_SAMPLES = "dns_resolver_min_samples";
    public static final String DNS_RESOLVER_SAMPLE_VALIDITY_SECONDS = "dns_resolver_sample_validity_seconds";
    public static final String DNS_RESOLVER_SUCCESS_THRESHOLD_PERCENT = "dns_resolver_success_threshold_percent";
    public static final String GLOBAL_HTTP_PROXY_EXCLUSION_LIST = "global_http_proxy_exclusion_list";
    public static final String GLOBAL_HTTP_PROXY_HOST = "global_http_proxy_host";
    public static final String GLOBAL_HTTP_PROXY_PAC = "global_proxy_pac_url";
    public static final String GLOBAL_HTTP_PROXY_PORT = "global_http_proxy_port";
    public static final String INGRESS_RATE_LIMIT_BYTES_PER_SECOND = "ingress_rate_limit_bytes_per_second";
    public static final String MOBILE_DATA_ALWAYS_ON = "mobile_data_always_on";
    public static final String MOBILE_DATA_PREFERRED_UIDS = "mobile_data_preferred_uids";
    public static final String NETWORK_AVOID_BAD_WIFI = "network_avoid_bad_wifi";
    public static final int NETWORK_AVOID_BAD_WIFI_AVOID = 2;
    public static final int NETWORK_AVOID_BAD_WIFI_IGNORE = 0;
    public static final int NETWORK_AVOID_BAD_WIFI_PROMPT = 1;
    public static final String NETWORK_METERED_MULTIPATH_PREFERENCE = "network_metered_multipath_preference";
    public static final String NETWORK_SWITCH_NOTIFICATION_DAILY_LIMIT = "network_switch_notification_daily_limit";
    public static final String NETWORK_SWITCH_NOTIFICATION_RATE_LIMIT_MILLIS = "network_switch_notification_rate_limit_millis";
    public static final String PRIVATE_DNS_DEFAULT_MODE = "private_dns_default_mode";
    public static final String PRIVATE_DNS_MODE = "private_dns_mode";
    public static final int PRIVATE_DNS_MODE_OFF = 1;
    public static final int PRIVATE_DNS_MODE_OPPORTUNISTIC = 2;
    public static final int PRIVATE_DNS_MODE_PROVIDER_HOSTNAME = 3;
    public static final String PRIVATE_DNS_SPECIFIER = "private_dns_specifier";
    private static final String TAG = ConnectivitySettingsManager.class.getSimpleName();
    public static final String UIDS_ALLOWED_ON_RESTRICTED_NETWORKS = "uids_allowed_on_restricted_networks";
    public static final String WIFI_ALWAYS_REQUESTED = "wifi_always_requested";

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface CaptivePortalMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface NetworkAvoidBadWifi {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface PrivateDnsMode {
    }

    private ConnectivitySettingsManager() {
    }

    public static Duration getMobileDataActivityTimeout(Context context, Duration def) {
        int timeout = Settings.Global.getInt(context.getContentResolver(), DATA_ACTIVITY_TIMEOUT_MOBILE, (int) def.getSeconds());
        return Duration.ofSeconds(timeout);
    }

    public static void setMobileDataActivityTimeout(Context context, Duration timeout) {
        Settings.Global.putInt(context.getContentResolver(), DATA_ACTIVITY_TIMEOUT_MOBILE, (int) timeout.getSeconds());
    }

    public static Duration getWifiDataActivityTimeout(Context context, Duration def) {
        int timeout = Settings.Global.getInt(context.getContentResolver(), DATA_ACTIVITY_TIMEOUT_WIFI, (int) def.getSeconds());
        return Duration.ofSeconds(timeout);
    }

    public static void setWifiDataActivityTimeout(Context context, Duration timeout) {
        Settings.Global.putInt(context.getContentResolver(), DATA_ACTIVITY_TIMEOUT_WIFI, (int) timeout.getSeconds());
    }

    public static Duration getDnsResolverSampleValidityDuration(Context context, Duration def) {
        int duration = Settings.Global.getInt(context.getContentResolver(), DNS_RESOLVER_SAMPLE_VALIDITY_SECONDS, (int) def.getSeconds());
        return Duration.ofSeconds(duration);
    }

    public static void setDnsResolverSampleValidityDuration(Context context, Duration duration) {
        int time = (int) duration.getSeconds();
        if (time <= 0) {
            throw new IllegalArgumentException("Invalid duration");
        }
        Settings.Global.putInt(context.getContentResolver(), DNS_RESOLVER_SAMPLE_VALIDITY_SECONDS, time);
    }

    public static int getDnsResolverSuccessThresholdPercent(Context context, int def) {
        return Settings.Global.getInt(context.getContentResolver(), DNS_RESOLVER_SUCCESS_THRESHOLD_PERCENT, def);
    }

    public static void setDnsResolverSuccessThresholdPercent(Context context, int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Percent must be 0~100");
        }
        Settings.Global.putInt(context.getContentResolver(), DNS_RESOLVER_SUCCESS_THRESHOLD_PERCENT, percent);
    }

    public static Range<Integer> getDnsResolverSampleRanges(Context context) {
        int minSamples = Settings.Global.getInt(context.getContentResolver(), DNS_RESOLVER_MIN_SAMPLES, 8);
        int maxSamples = Settings.Global.getInt(context.getContentResolver(), DNS_RESOLVER_MAX_SAMPLES, 64);
        return new Range<>(Integer.valueOf(minSamples), Integer.valueOf(maxSamples));
    }

    public static void setDnsResolverSampleRanges(Context context, Range<Integer> range) {
        if (range.getLower().intValue() < 0 || range.getUpper().intValue() > 64) {
            throw new IllegalArgumentException("Argument must be 0~64");
        }
        Settings.Global.putInt(context.getContentResolver(), DNS_RESOLVER_MIN_SAMPLES, range.getLower().intValue());
        Settings.Global.putInt(context.getContentResolver(), DNS_RESOLVER_MAX_SAMPLES, range.getUpper().intValue());
    }

    public static int getNetworkSwitchNotificationMaximumDailyCount(Context context, int def) {
        return Settings.Global.getInt(context.getContentResolver(), NETWORK_SWITCH_NOTIFICATION_DAILY_LIMIT, def);
    }

    public static void setNetworkSwitchNotificationMaximumDailyCount(Context context, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count must be more than 0.");
        }
        Settings.Global.putInt(context.getContentResolver(), NETWORK_SWITCH_NOTIFICATION_DAILY_LIMIT, count);
    }

    public static Duration getNetworkSwitchNotificationRateDuration(Context context, Duration def) {
        int duration = Settings.Global.getInt(context.getContentResolver(), NETWORK_SWITCH_NOTIFICATION_RATE_LIMIT_MILLIS, (int) def.toMillis());
        return Duration.ofMillis(duration);
    }

    public static void setNetworkSwitchNotificationRateDuration(Context context, Duration duration) {
        int time = (int) duration.toMillis();
        if (time < 0) {
            throw new IllegalArgumentException("Invalid duration.");
        }
        Settings.Global.putInt(context.getContentResolver(), NETWORK_SWITCH_NOTIFICATION_RATE_LIMIT_MILLIS, time);
    }

    public static String getCaptivePortalHttpUrl(Context context) {
        return Settings.Global.getString(context.getContentResolver(), CAPTIVE_PORTAL_HTTP_URL);
    }

    public static void setCaptivePortalHttpUrl(Context context, String url) {
        Settings.Global.putString(context.getContentResolver(), CAPTIVE_PORTAL_HTTP_URL, url);
    }

    public static int getCaptivePortalMode(Context context, int def) {
        return Settings.Global.getInt(context.getContentResolver(), CAPTIVE_PORTAL_MODE, def);
    }

    public static void setCaptivePortalMode(Context context, int mode) {
        if (mode != 0 && mode != 1 && mode != 2) {
            throw new IllegalArgumentException("Invalid captive portal mode");
        }
        Settings.Global.putInt(context.getContentResolver(), CAPTIVE_PORTAL_MODE, mode);
    }

    public static ProxyInfo getGlobalProxy(Context context) {
        String host = Settings.Global.getString(context.getContentResolver(), GLOBAL_HTTP_PROXY_HOST);
        int port = Settings.Global.getInt(context.getContentResolver(), GLOBAL_HTTP_PROXY_PORT, 0);
        String exclusionList = Settings.Global.getString(context.getContentResolver(), GLOBAL_HTTP_PROXY_EXCLUSION_LIST);
        String pacFileUrl = Settings.Global.getString(context.getContentResolver(), GLOBAL_HTTP_PROXY_PAC);
        if (TextUtils.isEmpty(host) && TextUtils.isEmpty(pacFileUrl)) {
            return null;
        }
        if (TextUtils.isEmpty(pacFileUrl)) {
            return ProxyInfo.buildDirectProxy(host, port, ProxyUtils.exclusionStringAsList(exclusionList));
        }
        return ProxyInfo.buildPacProxy(Uri.parse(pacFileUrl));
    }

    public static void setGlobalProxy(Context context, ProxyInfo proxyInfo) {
        PackageManager pm;
        String host = proxyInfo.getHost();
        int port = proxyInfo.getPort();
        String exclusionList = proxyInfo.getExclusionListAsString();
        String pacFileUrl = proxyInfo.getPacFileUrl().toString();
        if (!TextUtils.isEmpty(pacFileUrl) && (pm = context.getPackageManager()) != null && !pm.hasSystemFeature("android.software.webview")) {
            Log.wtf(TAG, "PAC proxy can't be installed on a device without FEATURE_WEBVIEW");
        }
        if (TextUtils.isEmpty(pacFileUrl)) {
            Settings.Global.putString(context.getContentResolver(), GLOBAL_HTTP_PROXY_HOST, host);
            Settings.Global.putInt(context.getContentResolver(), GLOBAL_HTTP_PROXY_PORT, port);
            Settings.Global.putString(context.getContentResolver(), GLOBAL_HTTP_PROXY_EXCLUSION_LIST, exclusionList);
            Settings.Global.putString(context.getContentResolver(), GLOBAL_HTTP_PROXY_PAC, ProxyInfo.LOCAL_EXCL_LIST);
            return;
        }
        Settings.Global.putString(context.getContentResolver(), GLOBAL_HTTP_PROXY_PAC, pacFileUrl);
        Settings.Global.putString(context.getContentResolver(), GLOBAL_HTTP_PROXY_HOST, ProxyInfo.LOCAL_EXCL_LIST);
        Settings.Global.putInt(context.getContentResolver(), GLOBAL_HTTP_PROXY_PORT, 0);
        Settings.Global.putString(context.getContentResolver(), GLOBAL_HTTP_PROXY_EXCLUSION_LIST, ProxyInfo.LOCAL_EXCL_LIST);
    }

    public static void clearGlobalProxy(Context context) {
        Settings.Global.putString(context.getContentResolver(), GLOBAL_HTTP_PROXY_HOST, ProxyInfo.LOCAL_EXCL_LIST);
        Settings.Global.putInt(context.getContentResolver(), GLOBAL_HTTP_PROXY_PORT, 0);
        Settings.Global.putString(context.getContentResolver(), GLOBAL_HTTP_PROXY_EXCLUSION_LIST, ProxyInfo.LOCAL_EXCL_LIST);
        Settings.Global.putString(context.getContentResolver(), GLOBAL_HTTP_PROXY_PAC, ProxyInfo.LOCAL_EXCL_LIST);
    }

    public static int getPrivateDnsMode(Context context) {
        return ConnectivitySettingsUtils.getPrivateDnsMode(context);
    }

    public static void setPrivateDnsMode(Context context, int mode) {
        ConnectivitySettingsUtils.setPrivateDnsMode(context, mode);
    }

    public static String getPrivateDnsHostname(Context context) {
        return ConnectivitySettingsUtils.getPrivateDnsHostname(context);
    }

    public static void setPrivateDnsHostname(Context context, String specifier) {
        ConnectivitySettingsUtils.setPrivateDnsHostname(context, specifier);
    }

    public static String getPrivateDnsDefaultMode(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "private_dns_default_mode");
    }

    public static void setPrivateDnsDefaultMode(Context context, int mode) {
        if (mode != 1 && mode != 2 && mode != 3) {
            throw new IllegalArgumentException("Invalid private dns mode");
        }
        Settings.Global.putString(context.getContentResolver(), "private_dns_default_mode", ConnectivitySettingsUtils.getPrivateDnsModeAsString(mode));
    }

    public static Duration getConnectivityKeepPendingIntentDuration(Context context, Duration def) {
        int duration = Settings.Secure.getInt(context.getContentResolver(), CONNECTIVITY_RELEASE_PENDING_INTENT_DELAY_MS, (int) def.toMillis());
        return Duration.ofMillis(duration);
    }

    public static void setConnectivityKeepPendingIntentDuration(Context context, Duration duration) {
        int time = (int) duration.toMillis();
        if (time < 0) {
            throw new IllegalArgumentException("Invalid duration.");
        }
        Settings.Secure.putInt(context.getContentResolver(), CONNECTIVITY_RELEASE_PENDING_INTENT_DELAY_MS, time);
    }

    public static boolean getMobileDataAlwaysOn(Context context, boolean z) {
        return Settings.Global.getInt(context.getContentResolver(), MOBILE_DATA_ALWAYS_ON, z ? 1 : 0) != 0;
    }

    public static void setMobileDataAlwaysOn(Context context, boolean z) {
        Settings.Global.putInt(context.getContentResolver(), MOBILE_DATA_ALWAYS_ON, z ? 1 : 0);
    }

    public static boolean getWifiAlwaysRequested(Context context, boolean z) {
        return Settings.Global.getInt(context.getContentResolver(), WIFI_ALWAYS_REQUESTED, z ? 1 : 0) != 0;
    }

    public static void setWifiAlwaysRequested(Context context, boolean z) {
        Settings.Global.putInt(context.getContentResolver(), WIFI_ALWAYS_REQUESTED, z ? 1 : 0);
    }

    public static int getNetworkAvoidBadWifi(Context context) {
        String setting = Settings.Global.getString(context.getContentResolver(), NETWORK_AVOID_BAD_WIFI);
        if ("0".equals(setting)) {
            return 0;
        }
        if ("1".equals(setting)) {
            return 2;
        }
        return 1;
    }

    public static void setNetworkAvoidBadWifi(Context context, int value) {
        String setting;
        if (value == 0) {
            setting = "0";
        } else if (value == 2) {
            setting = "1";
        } else if (value == 1) {
            setting = null;
        } else {
            throw new IllegalArgumentException("Invalid avoid bad wifi setting");
        }
        Settings.Global.putString(context.getContentResolver(), NETWORK_AVOID_BAD_WIFI, setting);
    }

    public static String getNetworkMeteredMultipathPreference(Context context) {
        return Settings.Global.getString(context.getContentResolver(), NETWORK_METERED_MULTIPATH_PREFERENCE);
    }

    public static void setNetworkMeteredMultipathPreference(Context context, String preference) {
        if (Integer.valueOf(preference).intValue() != 1 && Integer.valueOf(preference).intValue() != 2 && Integer.valueOf(preference).intValue() != 4) {
            throw new IllegalArgumentException("Invalid private dns mode");
        }
        Settings.Global.putString(context.getContentResolver(), NETWORK_METERED_MULTIPATH_PREFERENCE, preference);
    }

    private static Set<Integer> getUidSetFromString(String uidList) {
        Set<Integer> uids = new ArraySet<>();
        if (TextUtils.isEmpty(uidList)) {
            return uids;
        }
        for (String uid : uidList.split(";")) {
            uids.add(Integer.valueOf(uid));
        }
        return uids;
    }

    private static String getUidStringFromSet(Set<Integer> uidList) {
        StringJoiner joiner = new StringJoiner(";");
        for (Integer uid : uidList) {
            if (uid.intValue() < 0 || UserHandle.getAppId(uid.intValue()) > 19999) {
                throw new IllegalArgumentException("Invalid uid");
            }
            joiner.add(uid.toString());
        }
        return joiner.toString();
    }

    public static Set<Integer> getMobileDataPreferredUids(Context context) {
        String uidList = Settings.Secure.getString(context.getContentResolver(), MOBILE_DATA_PREFERRED_UIDS);
        return getUidSetFromString(uidList);
    }

    public static void setMobileDataPreferredUids(Context context, Set<Integer> uidList) {
        String uids = getUidStringFromSet(uidList);
        Settings.Secure.putString(context.getContentResolver(), MOBILE_DATA_PREFERRED_UIDS, uids);
    }

    public static Set<Integer> getUidsAllowedOnRestrictedNetworks(Context context) {
        String uidList = Settings.Global.getString(context.getContentResolver(), UIDS_ALLOWED_ON_RESTRICTED_NETWORKS);
        return getUidSetFromString(uidList);
    }

    private static boolean isCallingFromSystem() {
        int uid = Binder.getCallingUid();
        int pid = Binder.getCallingPid();
        if (uid == 1000 && pid == Process.myPid()) {
            return true;
        }
        return false;
    }

    public static void setUidsAllowedOnRestrictedNetworks(Context context, Set<Integer> uidList) {
        boolean calledFromSystem = isCallingFromSystem();
        if (!calledFromSystem) {
            if (!Build.isDebuggable()) {
                throw new SecurityException("Only system can set this setting.");
            }
            context.enforceCallingOrSelfPermission("android.permission.NETWORK_SETTINGS", "Requires NETWORK_SETTINGS permission");
        }
        String uids = getUidStringFromSet(uidList);
        Settings.Global.putString(context.getContentResolver(), UIDS_ALLOWED_ON_RESTRICTED_NETWORKS, uids);
    }

    public static long getIngressRateLimitInBytesPerSecond(Context context) {
        return Settings.Global.getLong(context.getContentResolver(), INGRESS_RATE_LIMIT_BYTES_PER_SECOND, -1L);
    }

    public static void setIngressRateLimitInBytesPerSecond(Context context, long rateLimitInBytesPerSec) {
        if (rateLimitInBytesPerSec < -1) {
            throw new IllegalArgumentException("Rate limit must be within the range [-1, Integer.MAX_VALUE]");
        }
        Settings.Global.putLong(context.getContentResolver(), INGRESS_RATE_LIMIT_BYTES_PER_SECOND, rateLimitInBytesPerSec);
    }
}
