package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.net.KeepalivePacketData;
import android.net.NetworkAgent;
import android.net.NetworkAgentConfig;
import android.net.NetworkCapabilities;
import android.net.NetworkProvider;
import android.net.NetworkScore;
import android.net.QosFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.SubscriptionManager;
import android.util.ArraySet;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.data.TelephonyNetworkAgent;
import com.android.internal.telephony.satellite.SatelliteSessionController;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.time.Duration;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class TelephonyNetworkAgent extends NetworkAgent {
    private final long NETWORK_LINGER_TIME_DDS;
    private final long NETWORK_LINGER_TIME_NON_DDS;
    private final int TEARDOWN_DELAY_TIMEOUT_DDS;
    private final int TEARDOWN_DELAY_TIMEOUT_NON_DDS;
    private boolean mAbandoned;

    @NonNull
    private final DataNetwork mDataNetwork;
    private final int mId;
    private Handler mInternalHandler;
    private final LocalLog mLocalLog;
    private final String mLogTag;
    private IOplusPhoneSwitcher mOplusPhoneSwitcher;
    protected final Phone mPhone;
    private PhoneSwitcher mPhoneSwitcher;
    private int mScore;

    @NonNull
    private final Set<TelephonyNetworkAgentCallback> mTelephonyNetworkAgentCallbacks;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static abstract class TelephonyNetworkAgentCallback extends DataCallback {
        public void onQosCallbackRegistered(int i, @NonNull QosFilter qosFilter) {
        }

        public void onQosCallbackUnregistered(int i) {
        }

        public void onStartSocketKeepalive(int i, @NonNull Duration duration, @NonNull KeepalivePacketData keepalivePacketData) {
        }

        public void onStopSocketKeepalive(int i) {
        }

        public void onValidationStatus(int i, @Nullable Uri uri) {
        }

        public TelephonyNetworkAgentCallback(@NonNull Executor executor) {
            super(executor);
        }
    }

    public TelephonyNetworkAgent(@NonNull Phone phone, @NonNull Looper looper, @NonNull DataNetwork dataNetwork, @NonNull NetworkScore networkScore, @NonNull NetworkAgentConfig networkAgentConfig, @NonNull NetworkProvider networkProvider, @NonNull TelephonyNetworkAgentCallback telephonyNetworkAgentCallback) {
        super(phone.getContext(), looper, "TelephonyNetworkAgent", new NetworkCapabilities.Builder(dataNetwork.getNetworkCapabilities()).addCapability(21).build(), dataNetwork.getLinkProperties(), networkScore, networkAgentConfig, networkProvider);
        this.mLocalLog = new LocalLog(128);
        this.mAbandoned = false;
        ArraySet arraySet = new ArraySet();
        this.mTelephonyNetworkAgentCallbacks = arraySet;
        this.NETWORK_LINGER_TIME_NON_DDS = 2000L;
        this.TEARDOWN_DELAY_TIMEOUT_NON_DDS = 3000;
        this.NETWORK_LINGER_TIME_DDS = SatelliteSessionController.DEFAULT_SATELLITE_STAY_AT_LISTENING_FROM_RECEIVING_MILLIS;
        this.TEARDOWN_DELAY_TIMEOUT_DDS = 0;
        register();
        this.mDataNetwork = dataNetwork;
        arraySet.add(telephonyNetworkAgentCallback);
        int netId = getNetwork().getNetId();
        this.mId = netId;
        this.mLogTag = "TNA-" + netId;
        this.mPhone = phone;
        this.mOplusPhoneSwitcher = (IOplusPhoneSwitcher) OplusTelephonyFactory.getInstance().getFeature(IOplusPhoneSwitcher.DEFAULT, phone.getContext());
        if (Build.isQcomPlatform() || this.mOplusPhoneSwitcher.isNeedAvoidPdnActiveDeactive()) {
            this.mScore = networkScore.getLegacyInt();
            this.mPhoneSwitcher = PhoneSwitcher.getInstance();
            InternalHandler internalHandler = new InternalHandler(looper);
            this.mInternalHandler = internalHandler;
            this.mPhoneSwitcher.registerForActivePhoneSwitch(internalHandler, 1, null);
        }
        log("TelephonyNetworkAgent created, nc=" + new NetworkCapabilities.Builder(dataNetwork.getNetworkCapabilities()).addCapability(21).build() + ", score=" + networkScore);
    }

    public void onNetworkUnwanted() {
        if (Build.isQcomPlatform() || this.mOplusPhoneSwitcher.isNeedAvoidPdnActiveDeactive()) {
            log("onNetworkUnwanted - no-op");
        } else if (this.mAbandoned) {
            log("The agent is already abandoned. Ignored onNetworkUnwanted.");
        } else {
            this.mDataNetwork.lambda$tearDownWhenConditionMet$10(1);
        }
    }

    public int getId() {
        return this.mId;
    }

    public void onValidationStatus(final int i, @Nullable final Uri uri) {
        if (this.mAbandoned) {
            log("The agent is already abandoned. Ignored onValidationStatus.");
        } else {
            this.mTelephonyNetworkAgentCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    TelephonyNetworkAgent.lambda$onValidationStatus$1(i, uri, (TelephonyNetworkAgent.TelephonyNetworkAgentCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onValidationStatus$1(final int i, final Uri uri, final TelephonyNetworkAgentCallback telephonyNetworkAgentCallback) {
        telephonyNetworkAgentCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                TelephonyNetworkAgent.TelephonyNetworkAgentCallback.this.onValidationStatus(i, uri);
            }
        });
    }

    public void onBandwidthUpdateRequested() {
        loge("onBandwidthUpdateRequested: RIL.pullLceData is not supported anymore.");
    }

    public void onStartSocketKeepalive(final int i, @NonNull final Duration duration, @NonNull final KeepalivePacketData keepalivePacketData) {
        if (this.mAbandoned) {
            log("The agent is already abandoned. Ignored onStartSocketKeepalive.");
        } else {
            this.mTelephonyNetworkAgentCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    TelephonyNetworkAgent.lambda$onStartSocketKeepalive$3(i, duration, keepalivePacketData, (TelephonyNetworkAgent.TelephonyNetworkAgentCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onStartSocketKeepalive$3(final int i, final Duration duration, final KeepalivePacketData keepalivePacketData, final TelephonyNetworkAgentCallback telephonyNetworkAgentCallback) {
        telephonyNetworkAgentCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                TelephonyNetworkAgent.TelephonyNetworkAgentCallback.this.onStartSocketKeepalive(i, duration, keepalivePacketData);
            }
        });
    }

    public void onStopSocketKeepalive(final int i) {
        if (this.mAbandoned) {
            log("The agent is already abandoned. Ignored onStopSocketKeepalive.");
        } else {
            this.mTelephonyNetworkAgentCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    TelephonyNetworkAgent.lambda$onStopSocketKeepalive$5(i, (TelephonyNetworkAgent.TelephonyNetworkAgentCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onStopSocketKeepalive$5(final int i, final TelephonyNetworkAgentCallback telephonyNetworkAgentCallback) {
        telephonyNetworkAgentCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                TelephonyNetworkAgent.TelephonyNetworkAgentCallback.this.onStopSocketKeepalive(i);
            }
        });
    }

    public void onQosCallbackRegistered(final int i, @NonNull final QosFilter qosFilter) {
        if (this.mAbandoned) {
            log("The agent is already abandoned. Ignored onQosCallbackRegistered.");
        } else {
            this.mTelephonyNetworkAgentCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    TelephonyNetworkAgent.lambda$onQosCallbackRegistered$7(i, qosFilter, (TelephonyNetworkAgent.TelephonyNetworkAgentCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onQosCallbackRegistered$7(final int i, final QosFilter qosFilter, final TelephonyNetworkAgentCallback telephonyNetworkAgentCallback) {
        telephonyNetworkAgentCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                TelephonyNetworkAgent.TelephonyNetworkAgentCallback.this.onQosCallbackRegistered(i, qosFilter);
            }
        });
    }

    public void onQosCallbackUnregistered(final int i) {
        if (this.mAbandoned) {
            log("The agent is already abandoned. Ignored onQosCallbackUnregistered.");
        } else {
            this.mTelephonyNetworkAgentCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    TelephonyNetworkAgent.lambda$onQosCallbackUnregistered$9(i, (TelephonyNetworkAgent.TelephonyNetworkAgentCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onQosCallbackUnregistered$9(final int i, final TelephonyNetworkAgentCallback telephonyNetworkAgentCallback) {
        telephonyNetworkAgentCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.TelephonyNetworkAgent$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                TelephonyNetworkAgent.TelephonyNetworkAgentCallback.this.onQosCallbackUnregistered(i);
            }
        });
    }

    public void abandon() {
        this.mAbandoned = true;
        unregisterAfterReplacement(5000);
    }

    public void clearTeardownDelay() {
        setTeardownDelayMillis(0);
    }

    public void registerCallback(@NonNull TelephonyNetworkAgentCallback telephonyNetworkAgentCallback) {
        this.mTelephonyNetworkAgentCallbacks.add(telephonyNetworkAgentCallback);
    }

    public void unregisterCallback(@NonNull TelephonyNetworkAgentCallback telephonyNetworkAgentCallback) {
        this.mTelephonyNetworkAgentCallbacks.remove(telephonyNetworkAgentCallback);
    }

    public synchronized void reset() {
        setTeardownDelayMillis(0);
    }

    protected void log(@NonNull String str) {
        Rlog.d(this.mLogTag, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loge(@NonNull String str) {
        Rlog.e(this.mLogTag, str);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println(this.mLogTag + ":");
        androidUtilIndentingPrintWriter.increaseIndent();
        androidUtilIndentingPrintWriter.println("Local logs:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.decreaseIndent();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class InternalHandler extends Handler {
        public InternalHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                if (TelephonyNetworkAgent.this.mDataNetwork.getNetworkCapabilities().hasCapability(12)) {
                    TelephonyNetworkAgent.this.onActivePhoneSwitch();
                }
            } else {
                TelephonyNetworkAgent.this.loge("Unknown message = " + message.what);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onActivePhoneSwitch() {
        long j;
        int i;
        boolean z = false;
        if (this.mPhone.getSubId() == SubscriptionManager.getActiveDataSubscriptionId()) {
            j = SatelliteSessionController.DEFAULT_SATELLITE_STAY_AT_LISTENING_FROM_RECEIVING_MILLIS;
            i = 0;
            z = true;
        } else {
            j = 2000;
            i = 3000;
        }
        log("onActivePhoneSwitch: setTransportPrimary = " + z);
        setLingerDuration(Duration.ofMillis(j));
        setTeardownDelayMillis(i);
        sendNetworkScore(new NetworkScore.Builder().setLegacyInt(this.mScore).setTransportPrimary(z).build());
    }

    public void onNetworkDestroyed() {
        if (Build.isQcomPlatform() || this.mOplusPhoneSwitcher.isNeedAvoidPdnActiveDeactive()) {
            log("onNetworkDestroyed - tearing down");
            this.mPhoneSwitcher.unregisterForActivePhoneSwitch(this.mInternalHandler);
            this.mInternalHandler = null;
            this.mDataNetwork.lambda$tearDownWhenConditionMet$10(1);
        }
    }
}
