package com.android.internal.telephony;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.telephony.Rlog;
import android.util.Pair;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.TelephonyCountryDetector;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.IntPredicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class TelephonyCountryDetector extends Handler {
    private static final boolean DEBUG = !"user".equals(Build.TYPE);
    private static final long TIME_BETWEEN_LOCATION_UPDATES_MILLIS = TimeUnit.HOURS.toMillis(12);
    protected static final long WAIT_FOR_LOCATION_UPDATE_REQUEST_QUOTA_RESET_TIMEOUT_MILLIS = TimeUnit.MINUTES.toMillis(30);
    private static TelephonyCountryDetector sInstance;

    @NonNull
    private final ConnectivityManager mConnectivityManager;

    @NonNull
    private final Geocoder mGeocoder;

    @GuardedBy({"mLock"})
    private boolean mIsCountryCodesOverridden;

    @GuardedBy({"mLock"})
    private boolean mIsLocationUpdateRequested;

    @GuardedBy({"mLock"})
    private String mLocationCountryCode;

    @GuardedBy({"mLock"})
    private long mLocationCountryCodeUpdatedTimestampNanos;

    @NonNull
    private final LocationListener mLocationListener;

    @NonNull
    private final LocationManager mLocationManager;

    @NonNull
    private final Object mLock;

    @NonNull
    @GuardedBy({"mLock"})
    private final Map<Integer, NetworkCountryCodeInfo> mNetworkCountryCodeInfoPerPhone;

    @GuardedBy({"mLock"})
    private Map<String, Long> mOverriddenCachedNetworkCountryCodes;

    @GuardedBy({"mLock"})
    private List<String> mOverriddenCurrentNetworkCountryCodes;

    @GuardedBy({"mLock"})
    private String mOverriddenLocationCountryCode;

    @GuardedBy({"mLock"})
    private long mOverriddenLocationCountryCodeUpdatedTimestampNanos;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class TelephonyGeocodeListener implements Geocoder.GeocodeListener {
        private long mLocationUpdatedTime;

        TelephonyGeocodeListener(long j) {
            this.mLocationUpdatedTime = j;
        }

        @Override // android.location.Geocoder.GeocodeListener
        public void onGeocode(List<Address> list) {
            if (list != null && !list.isEmpty()) {
                TelephonyCountryDetector.logd("onGeocode: addresses is available");
                TelephonyCountryDetector.this.sendRequestAsync(2, new Pair(list.get(0).getCountryCode(), Long.valueOf(this.mLocationUpdatedTime)));
                return;
            }
            TelephonyCountryDetector.logd("onGeocode: addresses is not available");
        }

        @Override // android.location.Geocoder.GeocodeListener
        public void onError(String str) {
            TelephonyCountryDetector.loge("GeocodeListener.onError=" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class NetworkCountryCodeInfo {
        public String countryCode;
        public int phoneId;
        public long timestamp;

        private NetworkCountryCodeInfo() {
        }

        public String toString() {
            return "NetworkCountryCodeInfo[phoneId: " + this.phoneId + ", countryCode: " + this.countryCode + ", timestamp: " + this.timestamp + "]";
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected TelephonyCountryDetector(@NonNull Looper looper, @NonNull Context context, @NonNull LocationManager locationManager, @NonNull ConnectivityManager connectivityManager) {
        super(looper);
        this.mLock = new Object();
        this.mNetworkCountryCodeInfoPerPhone = new HashMap();
        this.mLocationCountryCode = null;
        this.mOverriddenLocationCountryCode = null;
        this.mIsLocationUpdateRequested = false;
        this.mLocationCountryCodeUpdatedTimestampNanos = 0L;
        this.mOverriddenLocationCountryCodeUpdatedTimestampNanos = 0L;
        this.mOverriddenCurrentNetworkCountryCodes = null;
        this.mOverriddenCachedNetworkCountryCodes = new HashMap();
        this.mIsCountryCodesOverridden = false;
        this.mLocationListener = new LocationListener() { // from class: com.android.internal.telephony.TelephonyCountryDetector.1
            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                StringBuilder sb = new StringBuilder();
                sb.append("onLocationChanged: ");
                sb.append(location != null);
                TelephonyCountryDetector.logd(sb.toString());
                if (location != null) {
                    TelephonyCountryDetector.this.sendRequestAsync(1, location);
                }
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
                TelephonyCountryDetector.logd("onProviderDisabled: provider=" + str);
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
                TelephonyCountryDetector.logd("onProviderEnabled: provider=" + str);
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i, Bundle bundle) {
                TelephonyCountryDetector.logd("onStatusChanged: provider=" + str + ", status=" + i + ", extras=" + bundle);
            }
        };
        this.mLocationManager = locationManager;
        this.mGeocoder = new Geocoder(context);
        this.mConnectivityManager = connectivityManager;
        initialize();
    }

    public static synchronized TelephonyCountryDetector getInstance(@NonNull Context context) {
        TelephonyCountryDetector telephonyCountryDetector;
        synchronized (TelephonyCountryDetector.class) {
            try {
                if (sInstance == null) {
                    HandlerThread handlerThread = new HandlerThread("TelephonyCountryDetector");
                    handlerThread.start();
                    sInstance = new TelephonyCountryDetector(handlerThread.getLooper(), context, (LocationManager) context.getSystemService(LocationManager.class), (ConnectivityManager) context.getSystemService(ConnectivityManager.class));
                }
                telephonyCountryDetector = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return telephonyCountryDetector;
    }

    @NonNull
    public List<String> getCurrentNetworkCountryIso() {
        synchronized (this.mLock) {
            try {
                if (this.mIsCountryCodesOverridden) {
                    logd("mOverriddenCurrentNetworkCountryCodes=" + String.join(", ", this.mOverriddenCurrentNetworkCountryCodes));
                    return this.mOverriddenCurrentNetworkCountryCodes;
                }
                ArrayList arrayList = new ArrayList();
                for (Phone phone : PhoneFactory.getPhones()) {
                    String networkCountryIsoForPhone = getNetworkCountryIsoForPhone(phone);
                    if (isValid(networkCountryIsoForPhone)) {
                        String upperCase = networkCountryIsoForPhone.toUpperCase(Locale.US);
                        if (!arrayList.contains(upperCase)) {
                            arrayList.add(upperCase);
                        }
                    } else {
                        logd("getCurrentNetworkCountryIso: invalid countryIso=" + networkCountryIsoForPhone + " for phoneId=" + phone.getPhoneId() + ", subId=" + phone.getSubId());
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public Pair<String, Long> getCachedLocationCountryIsoInfo() {
        synchronized (this.mLock) {
            try {
                if (this.mIsCountryCodesOverridden) {
                    logd("mOverriddenLocationCountryCode=" + this.mOverriddenLocationCountryCode + " will be used");
                    return new Pair<>(this.mOverriddenLocationCountryCode, Long.valueOf(this.mOverriddenLocationCountryCodeUpdatedTimestampNanos));
                }
                return new Pair<>(this.mLocationCountryCode, Long.valueOf(this.mLocationCountryCodeUpdatedTimestampNanos));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public Map<String, Long> getCachedNetworkCountryIsoInfo() {
        synchronized (this.mLock) {
            try {
                if (this.mIsCountryCodesOverridden) {
                    logd("mOverriddenCachedNetworkCountryCodes = " + String.join(", ", this.mOverriddenCachedNetworkCountryCodes.keySet()) + " will be used");
                    return this.mOverriddenCachedNetworkCountryCodes;
                }
                HashMap hashMap = new HashMap();
                for (NetworkCountryCodeInfo networkCountryCodeInfo : this.mNetworkCountryCodeInfoPerPhone.values()) {
                    boolean containsKey = hashMap.containsKey(networkCountryCodeInfo.countryCode);
                    if (!containsKey || (containsKey && ((Long) hashMap.get(networkCountryCodeInfo.countryCode)).longValue() < networkCountryCodeInfo.timestamp)) {
                        hashMap.put(networkCountryCodeInfo.countryCode, Long.valueOf(networkCountryCodeInfo.timestamp));
                    }
                }
                return hashMap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            queryCountryCodeForLocation((Location) message.obj);
            return;
        }
        if (i == 2) {
            setLocationCountryCode((Pair) message.obj);
            return;
        }
        if (i == 3) {
            handleNetworkCountryCodeChangedEvent((NetworkCountryCodeInfo) message.obj);
            return;
        }
        if (i == 4 || i == 5) {
            evaluateRequestingLocationUpdates();
            return;
        }
        logw("CountryDetectorHandler: unexpected message code: " + message.what);
    }

    public void onNetworkCountryCodeChanged(@NonNull Phone phone, @Nullable String str) {
        NetworkCountryCodeInfo networkCountryCodeInfo = new NetworkCountryCodeInfo();
        networkCountryCodeInfo.phoneId = phone.getPhoneId();
        networkCountryCodeInfo.countryCode = str;
        sendRequestAsync(3, networkCountryCodeInfo);
    }

    public boolean setCountryCodes(boolean z, @NonNull List<String> list, @NonNull Map<String, Long> map, String str, long j) {
        if (!isMockModemAllowed()) {
            logd("setCountryCodes: mock modem is not allowed");
            return false;
        }
        logd("setCountryCodes: currentNetworkCountryCodes=" + String.join(", ", list) + ", locationCountryCode=" + str + ", locationCountryCodeTimestampNanos" + j + ", reset=" + z + ", cachedNetworkCountryCodes=" + String.join(", ", map.keySet()));
        synchronized (this.mLock) {
            try {
                if (z) {
                    this.mIsCountryCodesOverridden = false;
                } else {
                    this.mIsCountryCodesOverridden = true;
                    this.mOverriddenCachedNetworkCountryCodes = map;
                    this.mOverriddenCurrentNetworkCountryCodes = list;
                    this.mOverriddenLocationCountryCode = str;
                    this.mOverriddenLocationCountryCodeUpdatedTimestampNanos = j;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected void queryCountryCodeForLocation(@NonNull Location location) {
        this.mGeocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1, new TelephonyGeocodeListener(location.getElapsedRealtimeNanos()));
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected long getElapsedRealtimeNanos() {
        return SystemClock.elapsedRealtimeNanos();
    }

    private void initialize() {
        evaluateRequestingLocationUpdates();
        registerForWifiConnectivityStateChanged();
    }

    private boolean isGeoCoderImplemented() {
        return Geocoder.isPresent();
    }

    private void registerForLocationUpdates() {
        if (!isGeoCoderImplemented()) {
            logd("Geocoder is not implemented on the device");
            return;
        }
        synchronized (this.mLock) {
            try {
                if (this.mIsLocationUpdateRequested) {
                    logd("Already registered for location updates");
                    return;
                }
                logd("Registering for location updates");
                this.mLocationManager.requestLocationUpdates("passive", TIME_BETWEEN_LOCATION_UPDATES_MILLIS, 2000.0f, this.mLocationListener);
                this.mIsLocationUpdateRequested = true;
                this.mLocationListener.onLocationChanged(getLastKnownLocation());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    private Location getLastKnownLocation() {
        Iterator<String> it = this.mLocationManager.getProviders(true).iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = this.mLocationManager.getLastKnownLocation(it.next());
            if (lastKnownLocation != null && (location == null || location.getElapsedRealtimeNanos() < lastKnownLocation.getElapsedRealtimeNanos())) {
                location = lastKnownLocation;
            }
        }
        return location;
    }

    private void unregisterForLocationUpdates() {
        synchronized (this.mLock) {
            try {
                if (!this.mIsLocationUpdateRequested) {
                    logd("Location update was not requested yet");
                } else {
                    if (isLocationUpdateRequestQuotaExceeded()) {
                        logd("Removing location updates will be re-evaluated after the quota is refilled");
                        return;
                    }
                    this.mLocationManager.removeUpdates(this.mLocationListener);
                    this.mIsLocationUpdateRequested = false;
                    sendMessageDelayed(obtainMessage(5), WAIT_FOR_LOCATION_UPDATE_REQUEST_QUOTA_RESET_TIMEOUT_MILLIS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean isLocationUpdateRequestQuotaExceeded() {
        return hasMessages(5);
    }

    private boolean shouldRequestLocationUpdate() {
        return getCurrentNetworkCountryIso().isEmpty() && isWifiNetworkConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRequestAsync(int i, @NonNull Object obj) {
        obtainMessage(i, obj).sendToTarget();
    }

    private void handleNetworkCountryCodeChangedEvent(@NonNull NetworkCountryCodeInfo networkCountryCodeInfo) {
        logd("currentNetworkCountryCodeInfo=" + networkCountryCodeInfo);
        if (isValid(networkCountryCodeInfo.countryCode)) {
            synchronized (this.mLock) {
                NetworkCountryCodeInfo computeIfAbsent = this.mNetworkCountryCodeInfoPerPhone.computeIfAbsent(Integer.valueOf(networkCountryCodeInfo.phoneId), new Function() { // from class: com.android.internal.telephony.TelephonyCountryDetector$$ExternalSyntheticLambda0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        TelephonyCountryDetector.NetworkCountryCodeInfo lambda$handleNetworkCountryCodeChangedEvent$0;
                        lambda$handleNetworkCountryCodeChangedEvent$0 = TelephonyCountryDetector.lambda$handleNetworkCountryCodeChangedEvent$0((Integer) obj);
                        return lambda$handleNetworkCountryCodeChangedEvent$0;
                    }
                });
                computeIfAbsent.phoneId = networkCountryCodeInfo.phoneId;
                computeIfAbsent.timestamp = getElapsedRealtimeNanos();
                computeIfAbsent.countryCode = networkCountryCodeInfo.countryCode.toUpperCase(Locale.US);
            }
        } else {
            logd("handleNetworkCountryCodeChangedEvent: Got invalid or empty country code for phoneId=" + networkCountryCodeInfo.phoneId);
            synchronized (this.mLock) {
                try {
                    if (this.mNetworkCountryCodeInfoPerPhone.containsKey(Integer.valueOf(networkCountryCodeInfo.phoneId))) {
                        this.mNetworkCountryCodeInfoPerPhone.get(Integer.valueOf(networkCountryCodeInfo.phoneId)).timestamp = getElapsedRealtimeNanos();
                    }
                } finally {
                }
            }
        }
        evaluateRequestingLocationUpdates();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ NetworkCountryCodeInfo lambda$handleNetworkCountryCodeChangedEvent$0(Integer num) {
        return new NetworkCountryCodeInfo();
    }

    private void setLocationCountryCode(@NonNull Pair<String, Long> pair) {
        logd("Set location country code to: " + ((String) pair.first));
        if (!isValid((String) pair.first)) {
            logd("Received invalid location country code");
            return;
        }
        synchronized (this.mLock) {
            this.mLocationCountryCode = ((String) pair.first).toUpperCase(Locale.US);
            this.mLocationCountryCodeUpdatedTimestampNanos = ((Long) pair.second).longValue();
        }
    }

    private String getNetworkCountryIsoForPhone(@NonNull Phone phone) {
        ServiceStateTracker serviceStateTracker = phone.getServiceStateTracker();
        if (serviceStateTracker == null) {
            logw("getNetworkCountryIsoForPhone: serviceStateTracker is null");
            return null;
        }
        LocaleTracker localeTracker = serviceStateTracker.getLocaleTracker();
        if (localeTracker == null) {
            logw("getNetworkCountryIsoForPhone: localeTracker is null");
            return null;
        }
        return localeTracker.getCurrentCountry();
    }

    private void registerForWifiConnectivityStateChanged() {
        logd("registerForWifiConnectivityStateChanged");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(1);
        this.mConnectivityManager.registerNetworkCallback(builder.build(), new ConnectivityManager.NetworkCallback() { // from class: com.android.internal.telephony.TelephonyCountryDetector.2
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                TelephonyCountryDetector.logd("Wifi network available: " + network);
                TelephonyCountryDetector.this.sendRequestAsync(4, null);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                TelephonyCountryDetector.logd("Wifi network lost: " + network);
                TelephonyCountryDetector.this.sendRequestAsync(4, null);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                TelephonyCountryDetector.logd("Wifi network unavailable");
                TelephonyCountryDetector.this.sendRequestAsync(4, null);
            }
        });
    }

    private void evaluateRequestingLocationUpdates() {
        if (shouldRequestLocationUpdate()) {
            registerForLocationUpdates();
        } else {
            unregisterForLocationUpdates();
        }
    }

    private boolean isWifiNetworkConnected() {
        NetworkCapabilities networkCapabilities = this.mConnectivityManager.getNetworkCapabilities(this.mConnectivityManager.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasTransport(1) && networkCapabilities.hasCapability(12);
    }

    private static boolean isValid(String str) {
        return str != null && str.length() == 2 && str.chars().allMatch(new IntPredicate() { // from class: com.android.internal.telephony.TelephonyCountryDetector$$ExternalSyntheticLambda1
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return Character.isLetterOrDigit(i);
            }
        });
    }

    private static boolean isMockModemAllowed() {
        return DEBUG || SystemProperties.getBoolean("persist.radio.allow_mock_modem", false) || SystemProperties.getBoolean("ro.boot.radio.allow_mock_modem", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logd(@NonNull String str) {
        Rlog.d("TelephonyCountryDetector", str);
    }

    private static void logw(@NonNull String str) {
        Rlog.w("TelephonyCountryDetector", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loge(@NonNull String str) {
        Rlog.e("TelephonyCountryDetector", str);
    }
}
