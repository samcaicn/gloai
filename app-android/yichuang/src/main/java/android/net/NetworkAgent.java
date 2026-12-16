package android.net;

import android.annotation.SystemApi;
import android.content.Context;
import android.net.INetworkAgent;
import android.net.NetworkInfo;
import android.net.NetworkScore;
import android.net.connectivity.android.net.LocalNetworkConfig;
import android.net.connectivity.android.net.QosFilterParcelable;
import android.net.connectivity.org.chromium.base.TimeUtils;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.telephony.data.EpsBearerQosSessionAttributes;
import android.telephony.data.NrQosSessionAttributes;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class NetworkAgent {
    private static final int BASE = 200;
    private static final long BW_REFRESH_MIN_WIN_MS = 500;
    public static final int CMD_ADD_KEEPALIVE_PACKET_FILTER = 216;
    public static final int CMD_DSCP_POLICY_STATUS = 228;
    public static final int CMD_NETWORK_CREATED = 222;
    public static final int CMD_NETWORK_DESTROYED = 223;
    public static final int CMD_PREVENT_AUTOMATIC_RECONNECT = 215;
    public static final int CMD_REGISTER_QOS_CALLBACK = 220;
    public static final int CMD_REMOVE_KEEPALIVE_PACKET_FILTER = 217;
    public static final int CMD_REPORT_NETWORK_STATUS = 207;
    public static final int CMD_REQUEST_BANDWIDTH_UPDATE = 210;
    public static final int CMD_SAVE_ACCEPT_UNVALIDATED = 209;
    public static final int CMD_SET_SIGNAL_STRENGTH_THRESHOLDS = 214;
    public static final int CMD_START_SOCKET_KEEPALIVE = 211;
    public static final int CMD_STOP_SOCKET_KEEPALIVE = 212;
    public static final int CMD_SUSPECT_BAD = 200;
    public static final int CMD_UNREGISTER_QOS_CALLBACK = 221;
    private static final boolean DBG = true;
    public static final int DSCP_POLICY_STATUS_DELETED = 4;
    public static final int DSCP_POLICY_STATUS_INSUFFICIENT_PROCESSING_RESOURCES = 3;
    public static final int DSCP_POLICY_STATUS_POLICY_NOT_FOUND = 5;
    public static final int DSCP_POLICY_STATUS_REQUESTED_CLASSIFIER_NOT_SUPPORTED = 2;
    public static final int DSCP_POLICY_STATUS_REQUEST_DECLINED = 1;
    public static final int DSCP_POLICY_STATUS_SUCCESS = 0;
    public static final int EVENT_ADD_DSCP_POLICY = 225;
    private static final int EVENT_AGENT_CONNECTED = 218;
    private static final int EVENT_AGENT_DISCONNECTED = 219;
    public static final int EVENT_LINGER_DURATION_CHANGED = 224;
    public static final int EVENT_LOCAL_NETWORK_CONFIG_CHANGED = 230;
    public static final int EVENT_NETWORK_CAPABILITIES_CHANGED = 202;
    public static final int EVENT_NETWORK_INFO_CHANGED = 201;
    public static final int EVENT_NETWORK_PROPERTIES_CHANGED = 203;
    public static final int EVENT_NETWORK_SCORE_CHANGED = 204;
    public static final int EVENT_REMOVE_ALL_DSCP_POLICIES = 227;
    public static final int EVENT_REMOVE_DSCP_POLICY = 226;
    public static final int EVENT_SET_EXPLICITLY_SELECTED = 208;
    public static final int EVENT_SOCKET_KEEPALIVE = 213;
    public static final int EVENT_TEARDOWN_DELAY_CHANGED = 206;
    public static final int EVENT_UNDERLYING_NETWORKS_CHANGED = 205;
    public static final int EVENT_UNREGISTER_AFTER_REPLACEMENT = 229;
    public static final int INVALID_NETWORK = 2;
    public static final int MAX_TEARDOWN_DELAY_MS = 5000;
    public static final int MIN_LINGER_TIMER_MS = 2000;
    public static final String REDIRECT_URL_KEY = "redirect URL";
    public static final int VALIDATION_STATUS_NOT_VALID = 2;
    public static final int VALIDATION_STATUS_VALID = 1;
    public static final int VALID_NETWORK = 1;
    private static final boolean VDBG = false;
    public static final int WIFI_BASE_SCORE = 60;
    private final String LOG_TAG;
    private AtomicBoolean mBandwidthUpdatePending;
    private boolean mBandwidthUpdateScheduled;
    private final Handler mHandler;
    private volatile InitialConfiguration mInitialConfiguration;
    private volatile long mLastBwRefreshTime;
    private volatile Network mNetwork;
    private NetworkInfo mNetworkInfo;
    private final ArrayList<RegistryAction> mPreConnectedQueue;
    private final Object mRegisterLock;
    private volatile INetworkAgentRegistry mRegistry;
    public final int providerId;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface DscpPolicyStatus {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface RegistryAction {
        void execute(INetworkAgentRegistry iNetworkAgentRegistry) throws RemoteException;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface ValidationStatus {
    }

    private static NetworkInfo getLegacyNetworkInfo(NetworkAgentConfig config) {
        NetworkInfo ni = new NetworkInfo(config.legacyType, config.legacySubType, config.legacyTypeName, config.legacySubTypeName);
        ni.setIsAvailable(DBG);
        ni.setDetailedState(NetworkInfo.DetailedState.CONNECTING, null, config.getLegacyExtraInfo());
        return ni;
    }

    public NetworkAgent(Context context, Looper looper, String logTag, NetworkCapabilities nc, LinkProperties lp, int score, NetworkAgentConfig config, NetworkProvider provider) {
        this(context, looper, logTag, nc, lp, new NetworkScore.Builder().setLegacyInt(score).build(), config, provider);
    }

    public NetworkAgent(Context context, Looper looper, String logTag, NetworkCapabilities nc, LinkProperties lp, NetworkScore score, NetworkAgentConfig config, NetworkProvider provider) {
        this(context, looper, logTag, nc, lp, null, score, config, provider);
    }

    public NetworkAgent(Context context, Looper looper, String logTag, NetworkCapabilities nc, LinkProperties lp, LocalNetworkConfig localNetworkConfig, NetworkScore score, NetworkAgentConfig config, NetworkProvider provider) {
        this(looper, context, logTag, nc, lp, localNetworkConfig, score, config, provider == null ? -1 : provider.getProviderId(), getLegacyNetworkInfo(config));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private static class InitialConfiguration {
        public final NetworkCapabilities capabilities;
        public final NetworkAgentConfig config;
        public final Context context;
        public final NetworkInfo info;
        public final LocalNetworkConfig localNetworkConfig;
        public final LinkProperties properties;
        public final NetworkScore score;

        InitialConfiguration(Context context, NetworkCapabilities capabilities, LinkProperties properties, LocalNetworkConfig localNetworkConfig, NetworkScore score, NetworkAgentConfig config, NetworkInfo info) {
            this.context = context;
            this.capabilities = capabilities;
            this.properties = properties;
            this.score = score;
            this.config = config;
            this.info = info;
            this.localNetworkConfig = localNetworkConfig;
        }
    }

    private NetworkAgent(Looper looper, Context context, String logTag, NetworkCapabilities nc, LinkProperties lp, LocalNetworkConfig localNetworkConfig, NetworkScore score, NetworkAgentConfig config, int providerId, NetworkInfo ni) {
        this.mPreConnectedQueue = new ArrayList<>();
        this.mLastBwRefreshTime = 0L;
        this.mBandwidthUpdateScheduled = false;
        this.mBandwidthUpdatePending = new AtomicBoolean(false);
        this.mRegisterLock = new Object();
        this.mHandler = new NetworkAgentHandler(looper);
        this.LOG_TAG = logTag;
        this.mNetworkInfo = new NetworkInfo(ni);
        this.providerId = providerId;
        if (ni != null && nc != null && lp != null) {
            this.mInitialConfiguration = new InitialConfiguration(context, new NetworkCapabilities(nc, 0L), new LinkProperties(lp), localNetworkConfig, score, config, ni);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private class NetworkAgentHandler extends Handler {
        NetworkAgentHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            boolean z = NetworkAgent.DBG;
            switch (i) {
                case 200:
                    NetworkAgent.this.log("Unhandled Message " + msg);
                    return;
                case NetworkAgent.EVENT_NETWORK_INFO_CHANGED /* 201 */:
                case NetworkAgent.EVENT_NETWORK_CAPABILITIES_CHANGED /* 202 */:
                case NetworkAgent.EVENT_NETWORK_PROPERTIES_CHANGED /* 203 */:
                case NetworkAgent.EVENT_NETWORK_SCORE_CHANGED /* 204 */:
                case NetworkAgent.EVENT_UNDERLYING_NETWORKS_CHANGED /* 205 */:
                case NetworkAgent.EVENT_TEARDOWN_DELAY_CHANGED /* 206 */:
                case NetworkAgent.EVENT_SET_EXPLICITLY_SELECTED /* 208 */:
                case NetworkAgent.EVENT_SOCKET_KEEPALIVE /* 213 */:
                case NetworkAgent.EVENT_LINGER_DURATION_CHANGED /* 224 */:
                case NetworkAgent.EVENT_ADD_DSCP_POLICY /* 225 */:
                case NetworkAgent.EVENT_REMOVE_DSCP_POLICY /* 226 */:
                case NetworkAgent.EVENT_REMOVE_ALL_DSCP_POLICIES /* 227 */:
                default:
                    return;
                case NetworkAgent.CMD_REPORT_NETWORK_STATUS /* 207 */:
                    String redirectUrl = ((Bundle) msg.obj).getString(NetworkAgent.REDIRECT_URL_KEY);
                    Uri uri = null;
                    if (redirectUrl != null) {
                        try {
                            uri = Uri.parse(redirectUrl);
                        } catch (Exception e) {
                            Log.wtf(NetworkAgent.this.LOG_TAG, "Surprising URI : " + redirectUrl, e);
                        }
                    }
                    NetworkAgent.this.onValidationStatus(msg.arg1, uri);
                    return;
                case NetworkAgent.CMD_SAVE_ACCEPT_UNVALIDATED /* 209 */:
                    NetworkAgent networkAgent = NetworkAgent.this;
                    if (msg.arg1 == 0) {
                        z = false;
                    }
                    networkAgent.onSaveAcceptUnvalidated(z);
                    return;
                case NetworkAgent.CMD_REQUEST_BANDWIDTH_UPDATE /* 210 */:
                    long currentTimeMs = System.currentTimeMillis();
                    if (currentTimeMs >= NetworkAgent.this.mLastBwRefreshTime + NetworkAgent.BW_REFRESH_MIN_WIN_MS) {
                        NetworkAgent.this.mBandwidthUpdateScheduled = false;
                        if (!NetworkAgent.this.mBandwidthUpdatePending.getAndSet(NetworkAgent.DBG)) {
                            NetworkAgent.this.onBandwidthUpdateRequested();
                            return;
                        }
                        return;
                    }
                    if (!NetworkAgent.this.mBandwidthUpdateScheduled) {
                        long waitTime = ((NetworkAgent.this.mLastBwRefreshTime + NetworkAgent.BW_REFRESH_MIN_WIN_MS) - currentTimeMs) + 1;
                        NetworkAgent.this.mBandwidthUpdateScheduled = sendEmptyMessageDelayed(NetworkAgent.CMD_REQUEST_BANDWIDTH_UPDATE, waitTime);
                        return;
                    }
                    return;
                case NetworkAgent.CMD_START_SOCKET_KEEPALIVE /* 211 */:
                    NetworkAgent.this.onStartSocketKeepalive(msg.arg1, Duration.ofSeconds(msg.arg2), (KeepalivePacketData) msg.obj);
                    return;
                case NetworkAgent.CMD_STOP_SOCKET_KEEPALIVE /* 212 */:
                    NetworkAgent.this.onStopSocketKeepalive(msg.arg1);
                    return;
                case NetworkAgent.CMD_SET_SIGNAL_STRENGTH_THRESHOLDS /* 214 */:
                    NetworkAgent.this.onSignalStrengthThresholdsUpdated((int[]) msg.obj);
                    return;
                case NetworkAgent.CMD_PREVENT_AUTOMATIC_RECONNECT /* 215 */:
                    NetworkAgent.this.onAutomaticReconnectDisabled();
                    return;
                case NetworkAgent.CMD_ADD_KEEPALIVE_PACKET_FILTER /* 216 */:
                    NetworkAgent.this.onAddKeepalivePacketFilter(msg.arg1, (KeepalivePacketData) msg.obj);
                    return;
                case NetworkAgent.CMD_REMOVE_KEEPALIVE_PACKET_FILTER /* 217 */:
                    NetworkAgent.this.onRemoveKeepalivePacketFilter(msg.arg1);
                    return;
                case NetworkAgent.EVENT_AGENT_CONNECTED /* 218 */:
                    if (NetworkAgent.this.mRegistry != null) {
                        NetworkAgent.this.log("Received new connection while already connected!");
                        return;
                    }
                    synchronized (NetworkAgent.this.mPreConnectedQueue) {
                        INetworkAgentRegistry registry = (INetworkAgentRegistry) msg.obj;
                        NetworkAgent.this.mRegistry = registry;
                        Iterator it = NetworkAgent.this.mPreConnectedQueue.iterator();
                        while (it.hasNext()) {
                            RegistryAction a = (RegistryAction) it.next();
                            try {
                                a.execute(registry);
                            } catch (RemoteException e2) {
                                Log.wtf(NetworkAgent.this.LOG_TAG, "Communication error with registry", e2);
                            }
                        }
                        NetworkAgent.this.mPreConnectedQueue.clear();
                    }
                    return;
                case NetworkAgent.EVENT_AGENT_DISCONNECTED /* 219 */:
                    NetworkAgent.this.log("NetworkAgent channel lost");
                    NetworkAgent.this.onNetworkUnwanted();
                    synchronized (NetworkAgent.this.mPreConnectedQueue) {
                        NetworkAgent.this.mRegistry = null;
                    }
                    return;
                case NetworkAgent.CMD_REGISTER_QOS_CALLBACK /* 220 */:
                    NetworkAgent.this.onQosCallbackRegistered(msg.arg1, (QosFilter) msg.obj);
                    return;
                case 221:
                    NetworkAgent.this.onQosCallbackUnregistered(msg.arg1);
                    return;
                case NetworkAgent.CMD_NETWORK_CREATED /* 222 */:
                    NetworkAgent.this.onNetworkCreated();
                    return;
                case NetworkAgent.CMD_NETWORK_DESTROYED /* 223 */:
                    NetworkAgent.this.onNetworkDestroyed();
                    return;
                case NetworkAgent.CMD_DSCP_POLICY_STATUS /* 228 */:
                    NetworkAgent.this.onDscpPolicyStatusUpdated(msg.arg1, msg.arg2);
                    return;
            }
        }
    }

    public Network register() {
        synchronized (this.mRegisterLock) {
            if (this.mNetwork != null) {
                throw new IllegalStateException("Agent already registered");
            }
            ConnectivityManager cm = (ConnectivityManager) this.mInitialConfiguration.context.getSystemService("connectivity");
            if (this.mInitialConfiguration.localNetworkConfig == null) {
                this.mNetwork = cm.registerNetworkAgent(new NetworkAgentBinder(this.mHandler), new NetworkInfo(this.mInitialConfiguration.info), this.mInitialConfiguration.properties, this.mInitialConfiguration.capabilities, this.mInitialConfiguration.score, this.mInitialConfiguration.config, this.providerId);
            } else {
                this.mNetwork = cm.registerNetworkAgent(new NetworkAgentBinder(this.mHandler), new NetworkInfo(this.mInitialConfiguration.info), this.mInitialConfiguration.properties, this.mInitialConfiguration.capabilities, this.mInitialConfiguration.localNetworkConfig, this.mInitialConfiguration.score, this.mInitialConfiguration.config, this.providerId);
            }
            this.mInitialConfiguration = null;
        }
        return this.mNetwork;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private static class NetworkAgentBinder extends INetworkAgent.Stub {
        private static final String LOG_TAG = NetworkAgentBinder.class.getSimpleName();
        private final Handler mHandler;

        private NetworkAgentBinder(Handler handler) {
            this.mHandler = handler;
        }

        @Override // android.net.INetworkAgent
        public void onRegistered(INetworkAgentRegistry registry) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.EVENT_AGENT_CONNECTED, registry));
        }

        @Override // android.net.INetworkAgent
        public void onDisconnected() {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.EVENT_AGENT_DISCONNECTED));
        }

        @Override // android.net.INetworkAgent
        public void onBandwidthUpdateRequested() {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_REQUEST_BANDWIDTH_UPDATE));
        }

        @Override // android.net.INetworkAgent
        public void onValidationStatusChanged(int validationStatus, String captivePortalUrl) {
            Bundle redirectUrlBundle = new Bundle();
            redirectUrlBundle.putString(NetworkAgent.REDIRECT_URL_KEY, captivePortalUrl);
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_REPORT_NETWORK_STATUS, validationStatus, 0, redirectUrlBundle));
        }

        @Override // android.net.INetworkAgent
        public void onSaveAcceptUnvalidated(boolean z) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_SAVE_ACCEPT_UNVALIDATED, z ? 1 : 0, 0));
        }

        @Override // android.net.INetworkAgent
        public void onStartNattSocketKeepalive(int slot, int intervalDurationMs, NattKeepalivePacketData packetData) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_START_SOCKET_KEEPALIVE, slot, intervalDurationMs, packetData));
        }

        @Override // android.net.INetworkAgent
        public void onStartTcpSocketKeepalive(int slot, int intervalDurationMs, TcpKeepalivePacketData packetData) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_START_SOCKET_KEEPALIVE, slot, intervalDurationMs, packetData));
        }

        @Override // android.net.INetworkAgent
        public void onStopSocketKeepalive(int slot) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_STOP_SOCKET_KEEPALIVE, slot, 0));
        }

        @Override // android.net.INetworkAgent
        public void onSignalStrengthThresholdsUpdated(int[] thresholds) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_SET_SIGNAL_STRENGTH_THRESHOLDS, thresholds));
        }

        @Override // android.net.INetworkAgent
        public void onPreventAutomaticReconnect() {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_PREVENT_AUTOMATIC_RECONNECT));
        }

        @Override // android.net.INetworkAgent
        public void onAddNattKeepalivePacketFilter(int slot, NattKeepalivePacketData packetData) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_ADD_KEEPALIVE_PACKET_FILTER, slot, 0, packetData));
        }

        @Override // android.net.INetworkAgent
        public void onAddTcpKeepalivePacketFilter(int slot, TcpKeepalivePacketData packetData) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_ADD_KEEPALIVE_PACKET_FILTER, slot, 0, packetData));
        }

        @Override // android.net.INetworkAgent
        public void onRemoveKeepalivePacketFilter(int slot) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_REMOVE_KEEPALIVE_PACKET_FILTER, slot, 0));
        }

        @Override // android.net.INetworkAgent
        public void onQosFilterCallbackRegistered(int qosCallbackId, QosFilterParcelable qosFilterParcelable) {
            if (qosFilterParcelable.getQosFilter() != null) {
                this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_REGISTER_QOS_CALLBACK, qosCallbackId, 0, qosFilterParcelable.getQosFilter()));
            } else {
                Log.wtf(LOG_TAG, "onQosFilterCallbackRegistered: qos filter is null.");
            }
        }

        @Override // android.net.INetworkAgent
        public void onQosCallbackUnregistered(int qosCallbackId) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(221, qosCallbackId, 0, null));
        }

        @Override // android.net.INetworkAgent
        public void onNetworkCreated() {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_NETWORK_CREATED));
        }

        @Override // android.net.INetworkAgent
        public void onNetworkDestroyed() {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_NETWORK_DESTROYED));
        }

        @Override // android.net.INetworkAgent
        public void onDscpPolicyStatusUpdated(int policyId, int status) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(NetworkAgent.CMD_DSCP_POLICY_STATUS, policyId, status));
        }
    }

    public INetworkAgent registerForTest(Network network) {
        log("Registering NetworkAgent for test");
        synchronized (this.mRegisterLock) {
            this.mNetwork = network;
            this.mInitialConfiguration = null;
        }
        return new NetworkAgentBinder(this.mHandler);
    }

    public boolean waitForIdle(long timeoutMs) {
        final ConditionVariable cv = new ConditionVariable(false);
        Handler handler = this.mHandler;
        Objects.requireNonNull(cv);
        handler.post(new Runnable() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                cv.open();
            }
        });
        return cv.block(timeoutMs);
    }

    public Network getNetwork() {
        return this.mNetwork;
    }

    private void queueOrSendMessage(RegistryAction action) {
        synchronized (this.mPreConnectedQueue) {
            if (this.mRegistry != null) {
                try {
                    action.execute(this.mRegistry);
                } catch (RemoteException e) {
                    Log.wtf(this.LOG_TAG, "Error executing registry action", e);
                }
            } else {
                this.mPreConnectedQueue.add(action);
            }
        }
    }

    public void sendLinkProperties(LinkProperties linkProperties) {
        Objects.requireNonNull(linkProperties);
        final LinkProperties lp = new LinkProperties(linkProperties);
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda3
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendLinkProperties(LinkProperties.this);
            }
        });
    }

    public void setUnderlyingNetworks(List<Network> underlyingNetworks) {
        final ArrayList<Network> underlyingArray = underlyingNetworks != null ? new ArrayList<>(underlyingNetworks) : null;
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda17
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendUnderlyingNetworks(underlyingArray);
            }
        });
    }

    public void markConnected() {
        this.mNetworkInfo.setDetailedState(NetworkInfo.DetailedState.CONNECTED, null, this.mNetworkInfo.getExtraInfo());
        queueOrSendNetworkInfo(this.mNetworkInfo);
    }

    public void unregister() {
        this.mNetworkInfo.setDetailedState(NetworkInfo.DetailedState.DISCONNECTED, null, null);
        queueOrSendNetworkInfo(this.mNetworkInfo);
    }

    public void setTeardownDelayMillis(final int teardownDelayMillis) {
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda6
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendTeardownDelayMs(teardownDelayMillis);
            }
        });
    }

    public void unregisterAfterReplacement(final int timeoutMillis) {
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda9
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendUnregisterAfterReplacement(timeoutMillis);
            }
        });
    }

    @SystemApi
    @Deprecated
    public void setLegacySubtype(int legacySubtype, String legacySubtypeName) {
        this.mNetworkInfo.setSubtype(legacySubtype, legacySubtypeName);
        queueOrSendNetworkInfo(this.mNetworkInfo);
    }

    @Deprecated
    public void setLegacyExtraInfo(String extraInfo) {
        this.mNetworkInfo.setExtraInfo(extraInfo);
        queueOrSendNetworkInfo(this.mNetworkInfo);
    }

    public final void sendNetworkInfo(NetworkInfo networkInfo) {
        queueOrSendNetworkInfo(networkInfo);
    }

    private void queueOrSendNetworkInfo(NetworkInfo networkInfo) {
        final NetworkInfo ni = new NetworkInfo(networkInfo);
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda18
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendNetworkInfo(NetworkInfo.this);
            }
        });
    }

    public void sendNetworkCapabilities(NetworkCapabilities networkCapabilities) {
        Objects.requireNonNull(networkCapabilities);
        this.mBandwidthUpdatePending.set(false);
        this.mLastBwRefreshTime = System.currentTimeMillis();
        final NetworkCapabilities nc = new NetworkCapabilities(networkCapabilities, 0L);
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda15
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendNetworkCapabilities(NetworkCapabilities.this);
            }
        });
    }

    public void sendLocalNetworkConfig(final LocalNetworkConfig config) {
        Objects.requireNonNull(config);
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda7
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendLocalNetworkConfig(LocalNetworkConfig.this);
            }
        });
    }

    public void sendNetworkScore(final NetworkScore score) {
        Objects.requireNonNull(score);
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda12
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendScore(NetworkScore.this);
            }
        });
    }

    public void sendNetworkScore(int score) {
        sendNetworkScore(new NetworkScore.Builder().setLegacyInt(score).build());
    }

    public void explicitlySelected(boolean acceptUnvalidated) {
        explicitlySelected(DBG, acceptUnvalidated);
    }

    public void explicitlySelected(final boolean explicitlySelected, final boolean acceptUnvalidated) {
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda8
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendExplicitlySelected(explicitlySelected, acceptUnvalidated);
            }
        });
    }

    public void onNetworkUnwanted() {
        unwanted();
    }

    protected void unwanted() {
    }

    @SystemApi
    public void onBandwidthUpdateRequested() {
        pollLceData();
    }

    protected void pollLceData() {
    }

    public void onValidationStatus(int status, Uri redirectUri) {
        networkStatus(status, redirectUri == null ? ProxyInfo.LOCAL_EXCL_LIST : redirectUri.toString());
    }

    protected void networkStatus(int status, String redirectUrl) {
    }

    public void onSaveAcceptUnvalidated(boolean accept) {
        saveAcceptUnvalidated(accept);
    }

    protected void saveAcceptUnvalidated(boolean accept) {
    }

    public void onNetworkCreated() {
    }

    public void onNetworkDestroyed() {
    }

    public void onDscpPolicyStatusUpdated(int policyId, int status) {
    }

    public void onStartSocketKeepalive(int slot, Duration interval, KeepalivePacketData packet) {
        long intervalSeconds = interval.getSeconds();
        if (intervalSeconds < 10 || intervalSeconds > TimeUtils.SECONDS_PER_HOUR) {
            throw new IllegalArgumentException("Interval needs to be comprised between 10 and 3600 but was " + intervalSeconds);
        }
        Message msg = this.mHandler.obtainMessage(CMD_START_SOCKET_KEEPALIVE, slot, (int) intervalSeconds, packet);
        startSocketKeepalive(msg);
        msg.recycle();
    }

    protected void startSocketKeepalive(Message msg) {
        onSocketKeepaliveEvent(msg.arg1, -30);
    }

    public void onStopSocketKeepalive(int slot) {
        Message msg = this.mHandler.obtainMessage(CMD_STOP_SOCKET_KEEPALIVE, slot, 0, null);
        stopSocketKeepalive(msg);
        msg.recycle();
    }

    protected void stopSocketKeepalive(Message msg) {
        onSocketKeepaliveEvent(msg.arg1, -30);
    }

    public final void sendSocketKeepaliveEvent(final int slot, final int event) {
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda10
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendSocketKeepaliveEvent(slot, event);
            }
        });
    }

    public void onSocketKeepaliveEvent(int slot, int reason) {
        sendSocketKeepaliveEvent(slot, reason);
    }

    public void onAddKeepalivePacketFilter(int slot, KeepalivePacketData packet) {
        Message msg = this.mHandler.obtainMessage(CMD_ADD_KEEPALIVE_PACKET_FILTER, slot, 0, packet);
        addKeepalivePacketFilter(msg);
        msg.recycle();
    }

    protected void addKeepalivePacketFilter(Message msg) {
    }

    public void onRemoveKeepalivePacketFilter(int slot) {
        Message msg = this.mHandler.obtainMessage(CMD_REMOVE_KEEPALIVE_PACKET_FILTER, slot, 0, null);
        removeKeepalivePacketFilter(msg);
        msg.recycle();
    }

    protected void removeKeepalivePacketFilter(Message msg) {
    }

    public void onSignalStrengthThresholdsUpdated(int[] thresholds) {
        setSignalStrengthThresholds(thresholds);
    }

    protected void setSignalStrengthThresholds(int[] thresholds) {
    }

    public void onAutomaticReconnectDisabled() {
        preventAutomaticReconnect();
    }

    protected void preventAutomaticReconnect() {
    }

    public void onQosCallbackRegistered(int qosCallbackId, QosFilter filter) {
    }

    public void onQosCallbackUnregistered(int qosCallbackId) {
    }

    public final void sendQosSessionAvailable(final int qosCallbackId, final int sessionId, final QosSessionAttributes attributes) {
        Objects.requireNonNull(attributes, "The attributes must be non-null");
        if (attributes instanceof EpsBearerQosSessionAttributes) {
            queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda13
                @Override // android.net.NetworkAgent.RegistryAction
                public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                    iNetworkAgentRegistry.sendEpsQosSessionAvailable(qosCallbackId, new QosSession(sessionId, 1), (EpsBearerQosSessionAttributes) attributes);
                }
            });
        } else if (attributes instanceof NrQosSessionAttributes) {
            queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda14
                @Override // android.net.NetworkAgent.RegistryAction
                public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                    iNetworkAgentRegistry.sendNrQosSessionAvailable(qosCallbackId, new QosSession(sessionId, 2), (NrQosSessionAttributes) attributes);
                }
            });
        }
    }

    public final void sendQosSessionLost(final int qosCallbackId, final int sessionId, final int qosSessionType) {
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda0
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendQosSessionLost(qosCallbackId, new QosSession(sessionId, qosSessionType));
            }
        });
    }

    public final void sendQosCallbackError(final int qosCallbackId, final int exceptionType) {
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda1
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendQosCallbackError(qosCallbackId, exceptionType);
            }
        });
    }

    public void setLingerDuration(Duration duration) {
        Objects.requireNonNull(duration);
        final long durationMs = duration.toMillis();
        if (durationMs < 2000 || durationMs > 2147483647L) {
            throw new IllegalArgumentException("Duration must be within [2000,2147483647]ms");
        }
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda11
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendLingerDuration((int) durationMs);
            }
        });
    }

    public void sendAddDscpPolicy(final DscpPolicy policy) {
        Objects.requireNonNull(policy);
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda2
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendAddDscpPolicy(DscpPolicy.this);
            }
        });
    }

    public void sendRemoveDscpPolicy(final int policyId) {
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda4
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendRemoveDscpPolicy(policyId);
            }
        });
    }

    public void sendRemoveAllDscpPolicies() {
        queueOrSendMessage(new RegistryAction() { // from class: android.net.NetworkAgent$$ExternalSyntheticLambda5
            @Override // android.net.NetworkAgent.RegistryAction
            public final void execute(INetworkAgentRegistry iNetworkAgentRegistry) {
                iNetworkAgentRegistry.sendRemoveAllDscpPolicies();
            }
        });
    }

    protected void log(String s) {
        Log.d(this.LOG_TAG, "NetworkAgent: " + s);
    }
}
