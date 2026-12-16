package android.net;

import android.content.Context;
import android.net.ConnectivityDiagnosticsManager;
import android.net.IConnectivityDiagnosticsCallback;
import android.os.Binder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.os.RemoteException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ConnectivityDiagnosticsManager {
    public static final Map<ConnectivityDiagnosticsCallback, ConnectivityDiagnosticsBinder> sCallbacks = new ConcurrentHashMap();
    private final Context mContext;
    private final IConnectivityManager mService;

    public ConnectivityDiagnosticsManager(Context context, IConnectivityManager service) {
        this.mContext = (Context) Objects.requireNonNull(context, "missing context");
        this.mService = (IConnectivityManager) Objects.requireNonNull(service, "missing IConnectivityManager");
    }

    public static boolean persistableBundleEquals(PersistableBundle a, PersistableBundle b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null || !Objects.equals(a.keySet(), b.keySet())) {
            return false;
        }
        for (String key : a.keySet()) {
            if (!Objects.equals(a.get(key), b.get(key))) {
                return false;
            }
        }
        return true;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class ConnectivityReport implements Parcelable {
        public static final Parcelable.Creator<ConnectivityReport> CREATOR = new Parcelable.Creator<ConnectivityReport>() { // from class: android.net.ConnectivityDiagnosticsManager.ConnectivityReport.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ConnectivityReport createFromParcel(Parcel in) {
                return new ConnectivityReport((Network) in.readParcelable(null), in.readLong(), (LinkProperties) in.readParcelable(null), (NetworkCapabilities) in.readParcelable(null), (PersistableBundle) in.readParcelable(null));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ConnectivityReport[] newArray(int size) {
                return new ConnectivityReport[size];
            }
        };
        public static final String KEY_NETWORK_PROBES_ATTEMPTED_BITMASK = "networkProbesAttempted";
        public static final String KEY_NETWORK_PROBES_SUCCEEDED_BITMASK = "networkProbesSucceeded";
        public static final String KEY_NETWORK_VALIDATION_RESULT = "networkValidationResult";
        public static final int NETWORK_PROBE_DNS = 4;
        public static final int NETWORK_PROBE_FALLBACK = 32;
        public static final int NETWORK_PROBE_HTTP = 8;
        public static final int NETWORK_PROBE_HTTPS = 16;
        public static final int NETWORK_PROBE_PRIVATE_DNS = 64;
        public static final int NETWORK_VALIDATION_RESULT_INVALID = 0;
        public static final int NETWORK_VALIDATION_RESULT_PARTIALLY_VALID = 2;
        public static final int NETWORK_VALIDATION_RESULT_SKIPPED = 3;
        public static final int NETWORK_VALIDATION_RESULT_VALID = 1;
        private final PersistableBundle mAdditionalInfo;
        private final LinkProperties mLinkProperties;
        private final Network mNetwork;
        private final NetworkCapabilities mNetworkCapabilities;
        private final long mReportTimestamp;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public @interface ConnectivityReportBundleKeys {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public @interface NetworkProbe {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public @interface NetworkValidationResult {
        }

        public ConnectivityReport(Network network, long reportTimestamp, LinkProperties linkProperties, NetworkCapabilities networkCapabilities, PersistableBundle additionalInfo) {
            this.mNetwork = network;
            this.mReportTimestamp = reportTimestamp;
            this.mLinkProperties = new LinkProperties(linkProperties);
            this.mNetworkCapabilities = new NetworkCapabilities(networkCapabilities);
            this.mAdditionalInfo = additionalInfo;
        }

        public Network getNetwork() {
            return this.mNetwork;
        }

        public long getReportTimestamp() {
            return this.mReportTimestamp;
        }

        public LinkProperties getLinkProperties() {
            return new LinkProperties(this.mLinkProperties);
        }

        public NetworkCapabilities getNetworkCapabilities() {
            return new NetworkCapabilities(this.mNetworkCapabilities);
        }

        public PersistableBundle getAdditionalInfo() {
            return new PersistableBundle(this.mAdditionalInfo);
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ConnectivityReport)) {
                return false;
            }
            ConnectivityReport that = (ConnectivityReport) o;
            return this.mReportTimestamp == that.mReportTimestamp && this.mNetwork.equals(that.mNetwork) && this.mLinkProperties.equals(that.mLinkProperties) && this.mNetworkCapabilities.equals(that.mNetworkCapabilities) && ConnectivityDiagnosticsManager.persistableBundleEquals(this.mAdditionalInfo, that.mAdditionalInfo);
        }

        public int hashCode() {
            return Objects.hash(this.mNetwork, Long.valueOf(this.mReportTimestamp), this.mLinkProperties, this.mNetworkCapabilities, this.mAdditionalInfo);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.mNetwork, flags);
            dest.writeLong(this.mReportTimestamp);
            dest.writeParcelable(this.mLinkProperties, flags);
            dest.writeParcelable(this.mNetworkCapabilities, flags);
            dest.writeParcelable(this.mAdditionalInfo, flags);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class DataStallReport implements Parcelable {
        public static final Parcelable.Creator<DataStallReport> CREATOR = new Parcelable.Creator<DataStallReport>() { // from class: android.net.ConnectivityDiagnosticsManager.DataStallReport.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DataStallReport createFromParcel(Parcel in) {
                return new DataStallReport((Network) in.readParcelable(null), in.readLong(), in.readInt(), (LinkProperties) in.readParcelable(null), (NetworkCapabilities) in.readParcelable(null), (PersistableBundle) in.readParcelable(null));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DataStallReport[] newArray(int size) {
                return new DataStallReport[size];
            }
        };
        public static final int DETECTION_METHOD_DNS_EVENTS = 1;
        public static final int DETECTION_METHOD_TCP_METRICS = 2;
        public static final String KEY_DNS_CONSECUTIVE_TIMEOUTS = "dnsConsecutiveTimeouts";
        public static final String KEY_TCP_METRICS_COLLECTION_PERIOD_MILLIS = "tcpMetricsCollectionPeriodMillis";
        public static final String KEY_TCP_PACKET_FAIL_RATE = "tcpPacketFailRate";
        private final int mDetectionMethod;
        private final LinkProperties mLinkProperties;
        private final Network mNetwork;
        private final NetworkCapabilities mNetworkCapabilities;
        private long mReportTimestamp;
        private final PersistableBundle mStallDetails;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public @interface DataStallReportBundleKeys {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public @interface DetectionMethod {
        }

        public DataStallReport(Network network, long reportTimestamp, int detectionMethod, LinkProperties linkProperties, NetworkCapabilities networkCapabilities, PersistableBundle stallDetails) {
            this.mNetwork = network;
            this.mReportTimestamp = reportTimestamp;
            this.mDetectionMethod = detectionMethod;
            this.mLinkProperties = new LinkProperties(linkProperties);
            this.mNetworkCapabilities = new NetworkCapabilities(networkCapabilities);
            this.mStallDetails = stallDetails;
        }

        public Network getNetwork() {
            return this.mNetwork;
        }

        public long getReportTimestamp() {
            return this.mReportTimestamp;
        }

        public int getDetectionMethod() {
            return this.mDetectionMethod;
        }

        public LinkProperties getLinkProperties() {
            return new LinkProperties(this.mLinkProperties);
        }

        public NetworkCapabilities getNetworkCapabilities() {
            return new NetworkCapabilities(this.mNetworkCapabilities);
        }

        public PersistableBundle getStallDetails() {
            return new PersistableBundle(this.mStallDetails);
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof DataStallReport)) {
                return false;
            }
            DataStallReport that = (DataStallReport) o;
            return this.mReportTimestamp == that.mReportTimestamp && this.mDetectionMethod == that.mDetectionMethod && this.mNetwork.equals(that.mNetwork) && this.mLinkProperties.equals(that.mLinkProperties) && this.mNetworkCapabilities.equals(that.mNetworkCapabilities) && ConnectivityDiagnosticsManager.persistableBundleEquals(this.mStallDetails, that.mStallDetails);
        }

        public int hashCode() {
            return Objects.hash(this.mNetwork, Long.valueOf(this.mReportTimestamp), Integer.valueOf(this.mDetectionMethod), this.mLinkProperties, this.mNetworkCapabilities, this.mStallDetails);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.mNetwork, flags);
            dest.writeLong(this.mReportTimestamp);
            dest.writeInt(this.mDetectionMethod);
            dest.writeParcelable(this.mLinkProperties, flags);
            dest.writeParcelable(this.mNetworkCapabilities, flags);
            dest.writeParcelable(this.mStallDetails, flags);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class ConnectivityDiagnosticsBinder extends IConnectivityDiagnosticsCallback.Stub {
        private final ConnectivityDiagnosticsCallback mCb;
        private final Executor mExecutor;

        public ConnectivityDiagnosticsBinder(ConnectivityDiagnosticsCallback cb, Executor executor) {
            this.mCb = cb;
            this.mExecutor = executor;
        }

        @Override // android.net.IConnectivityDiagnosticsCallback
        public void onConnectivityReportAvailable(final ConnectivityReport report) {
            long token = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.ConnectivityDiagnosticsManager$ConnectivityDiagnosticsBinder$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ConnectivityDiagnosticsManager.ConnectivityDiagnosticsBinder.this.lambda$onConnectivityReportAvailable$0(report);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onConnectivityReportAvailable$0(ConnectivityReport report) {
            this.mCb.onConnectivityReportAvailable(report);
        }

        @Override // android.net.IConnectivityDiagnosticsCallback
        public void onDataStallSuspected(final DataStallReport report) {
            long token = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.ConnectivityDiagnosticsManager$ConnectivityDiagnosticsBinder$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ConnectivityDiagnosticsManager.ConnectivityDiagnosticsBinder.this.lambda$onDataStallSuspected$1(report);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDataStallSuspected$1(DataStallReport report) {
            this.mCb.onDataStallSuspected(report);
        }

        @Override // android.net.IConnectivityDiagnosticsCallback
        public void onNetworkConnectivityReported(final Network network, final boolean hasConnectivity) {
            long token = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.ConnectivityDiagnosticsManager$ConnectivityDiagnosticsBinder$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ConnectivityDiagnosticsManager.ConnectivityDiagnosticsBinder.this.lambda$onNetworkConnectivityReported$2(network, hasConnectivity);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNetworkConnectivityReported$2(Network network, boolean hasConnectivity) {
            this.mCb.onNetworkConnectivityReported(network, hasConnectivity);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class ConnectivityDiagnosticsCallback {
        public void onConnectivityReportAvailable(ConnectivityReport report) {
        }

        public void onDataStallSuspected(DataStallReport report) {
        }

        public void onNetworkConnectivityReported(Network network, boolean hasConnectivity) {
        }
    }

    public void registerConnectivityDiagnosticsCallback(NetworkRequest request, Executor e, ConnectivityDiagnosticsCallback callback) {
        ConnectivityDiagnosticsBinder binder = new ConnectivityDiagnosticsBinder(callback, e);
        if (sCallbacks.putIfAbsent(callback, binder) != null) {
            throw new IllegalArgumentException("Callback is currently registered");
        }
        try {
            this.mService.registerConnectivityDiagnosticsCallback(binder, request, this.mContext.getOpPackageName());
        } catch (RemoteException exception) {
            exception.rethrowFromSystemServer();
        }
    }

    public void unregisterConnectivityDiagnosticsCallback(ConnectivityDiagnosticsCallback callback) {
        ConnectivityDiagnosticsBinder binder = sCallbacks.remove(callback);
        if (binder == null) {
            return;
        }
        try {
            this.mService.unregisterConnectivityDiagnosticsCallback(binder);
        } catch (RemoteException exception) {
            exception.rethrowFromSystemServer();
        }
    }
}
