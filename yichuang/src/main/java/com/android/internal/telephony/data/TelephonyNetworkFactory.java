package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.NetworkScore;
import android.net.TelephonyNetworkSpecifier;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.telephony.SubscriptionManager;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.IOplusDataManager;
import com.android.internal.telephony.IOplusDataStrategy;
import com.android.internal.telephony.IndentingPrintWriter;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.NetworkFactory;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.OplusTelephonyUtils;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.metrics.NetworkRequestsStats;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class TelephonyNetworkFactory extends NetworkFactory {
    protected static final boolean DBG = true;

    @VisibleForTesting
    public static final int EVENT_ACTIVE_PHONE_SWITCH = 1;

    @VisibleForTesting
    public static final int EVENT_SUBSCRIPTION_CHANGED = 2;
    public final String LOG_TAG;
    private final AccessNetworksManager mAccessNetworksManager;

    @NonNull
    private final FeatureFlags mFlags;

    @VisibleForTesting
    public final Handler mInternalHandler;
    private final LocalLog mLocalLog;
    private final Map<TelephonyNetworkRequest, Integer> mNetworkRequests;
    private final Phone mPhone;
    private final PhoneSwitcher mPhoneSwitcher;
    private int mSubscriptionId;
    private ITelephonyNetworkFactoryWrapper mWrapper;

    private static int getAction(boolean z, boolean z2) {
        if (z || !z2) {
            return (!z || z2) ? 0 : 2;
        }
        return 1;
    }

    public TelephonyNetworkFactory(@NonNull Looper looper, @NonNull Phone phone, @NonNull FeatureFlags featureFlags) {
        super(looper, phone.getContext(), "TelephonyNetworkFactory[" + phone.getPhoneId() + "]", null);
        this.mLocalLog = new LocalLog(256);
        this.mNetworkRequests = new HashMap();
        this.mWrapper = new TelephonyNetworkFactoryWrapper();
        this.mPhone = phone;
        this.mFlags = featureFlags;
        InternalHandler internalHandler = new InternalHandler(looper);
        this.mInternalHandler = internalHandler;
        this.mAccessNetworksManager = phone.getAccessNetworksManager();
        setCapabilityFilter(makeNetworkFilterByPhoneId(phone.getPhoneId()));
        setScoreFilter(50);
        PhoneSwitcher phoneSwitcher = PhoneSwitcher.getInstance();
        this.mPhoneSwitcher = phoneSwitcher;
        this.LOG_TAG = "TelephonyNetworkFactory[" + phone.getPhoneId() + "]";
        phoneSwitcher.registerForActivePhoneSwitch(internalHandler, 1, null);
        this.mSubscriptionId = -1;
        ((SubscriptionManager) phone.getContext().getSystemService(SubscriptionManager.class)).addOnSubscriptionsChangedListener(new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.internal.telephony.data.TelephonyNetworkFactory.1
            @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
            public void onSubscriptionsChanged() {
                TelephonyNetworkFactory.this.mInternalHandler.sendEmptyMessage(2);
            }
        });
        register();
    }

    private NetworkCapabilities makeNetworkFilterByPhoneId(int i) {
        return makeNetworkFilter(SubscriptionManager.getSubscriptionId(i));
    }

    @VisibleForTesting
    public NetworkCapabilities makeNetworkFilter(int i) {
        NetworkCapabilities.Builder networkSpecifier = new NetworkCapabilities.Builder().addTransportType(0).addCapability(0).addCapability(1).addCapability(2).addCapability(3).addCapability(4).addCapability(5).addCapability(7).addCapability(8).addCapability(33).addCapability(9).addCapability(29).addCapability(10).addCapability(13).addCapability(28).addCapability(12).addCapability(31).addCapability(30).addCapability(23).addCapability(34).addCapability(35).addEnterpriseId(1).addEnterpriseId(2).addEnterpriseId(3).addEnterpriseId(4).addEnterpriseId(5).setNetworkSpecifier(new TelephonyNetworkSpecifier.Builder().setSubscriptionId(i).build());
        if (this.mFlags.satelliteInternet()) {
            try {
                networkSpecifier.addTransportType(10);
            } catch (IllegalArgumentException unused) {
                log("TRANSPORT_SATELLITE is not supported.");
            }
        }
        IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
        if (iOplusDataManager != null) {
            iOplusDataManager.addSliceNetworkCapabilityAllForBuilder(networkSpecifier);
        }
        return networkSpecifier.build();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class InternalHandler extends Handler {
        InternalHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                TelephonyNetworkFactory.this.onActivePhoneSwitch();
                return;
            }
            if (i == 2) {
                TelephonyNetworkFactory.this.onSubIdChange();
            } else if (i == 3) {
                TelephonyNetworkFactory.this.onNeedNetworkFor(message);
            } else {
                if (i != 4) {
                    return;
                }
                TelephonyNetworkFactory.this.onReleaseNetworkFor(message);
            }
        }
    }

    private int getTransportTypeFromNetworkRequest(TelephonyNetworkRequest telephonyNetworkRequest) {
        int apnTypeNetworkCapability = telephonyNetworkRequest.getApnTypeNetworkCapability();
        if (apnTypeNetworkCapability >= 0) {
            return this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(apnTypeNetworkCapability);
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onActivePhoneSwitch() {
        if (OplusTelephonyUtils.isQcomPlatform()) {
            if (this.mSubscriptionId == SubscriptionManager.getActiveDataSubscriptionId()) {
                logl("onActivePhoneSwitch: set primary flag for phoneId: " + this.mPhone.getPhoneId());
                setScoreFilter(new NetworkScore.Builder().setLegacyInt(50).setTransportPrimary(true).build());
            } else {
                setScoreFilter(new NetworkScore.Builder().setLegacyInt(50).setTransportPrimary(false).build());
            }
        }
        IOplusDataStrategy iOplusDataStrategy = (IOplusDataStrategy) OplusTelephonyFactory.getInstance().getFeature(IOplusDataStrategy.DEFAULT, this.mPhone.getContext());
        logl("onActivePhoneSwitch");
        for (Map.Entry<TelephonyNetworkRequest, Integer> entry : this.mNetworkRequests.entrySet()) {
            TelephonyNetworkRequest key = entry.getKey();
            boolean z = entry.getValue().intValue() != -1;
            boolean shouldApplyNetworkRequest = this.mPhoneSwitcher.shouldApplyNetworkRequest(key, this.mPhone.getPhoneId());
            int action = getAction(z, shouldApplyNetworkRequest);
            if (action != 0 && !iOplusDataStrategy.shouldIgnoreCapabilityCheck(key.getNativeNetworkRequest(), getAction(z, shouldApplyNetworkRequest))) {
                StringBuilder sb = new StringBuilder();
                sb.append("onActivePhoneSwitch: ");
                sb.append(action == 1 ? "Requesting" : "Releasing");
                sb.append(" network request ");
                sb.append(key);
                logl(sb.toString());
                int transportTypeFromNetworkRequest = getTransportTypeFromNetworkRequest(key);
                if (action == 1) {
                    NetworkRequestsStats.addNetworkRequest(key.getNativeNetworkRequest(), this.mSubscriptionId);
                    this.mPhone.getDataNetworkController().addNetworkRequest(key);
                } else if (action == 2) {
                    this.mPhone.getDataNetworkController().removeNetworkRequest(key);
                }
                this.mNetworkRequests.put(key, Integer.valueOf(shouldApplyNetworkRequest ? transportTypeFromNetworkRequest : -1));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSubIdChange() {
        int subscriptionId = SubscriptionManager.getSubscriptionId(this.mPhone.getPhoneId());
        if (this.mSubscriptionId != subscriptionId) {
            logl("onSubIdChange " + this.mSubscriptionId + "->" + subscriptionId);
            this.mSubscriptionId = subscriptionId;
            setCapabilityFilter(makeNetworkFilter(subscriptionId));
        }
    }

    @Override // com.android.internal.telephony.NetworkFactory
    public void needNetworkFor(@NonNull NetworkRequest networkRequest) {
        Message obtainMessage = this.mInternalHandler.obtainMessage(3);
        obtainMessage.obj = networkRequest;
        obtainMessage.sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNeedNetworkFor(@NonNull Message message) {
        TelephonyNetworkRequest telephonyNetworkRequest = new TelephonyNetworkRequest((NetworkRequest) message.obj, this.mPhone, this.mFlags);
        boolean shouldApplyNetworkRequest = this.mPhoneSwitcher.shouldApplyNetworkRequest(telephonyNetworkRequest, this.mPhone.getPhoneId());
        this.mNetworkRequests.put(telephonyNetworkRequest, Integer.valueOf(shouldApplyNetworkRequest ? getTransportTypeFromNetworkRequest(telephonyNetworkRequest) : -1));
        IOplusDataStrategy iOplusDataStrategy = (IOplusDataStrategy) OplusTelephonyFactory.getInstance().getFeature(IOplusDataStrategy.DEFAULT, this.mPhone.getContext());
        if (shouldApplyNetworkRequest && iOplusDataStrategy.isDisableDataWhenWifiConnected(telephonyNetworkRequest.getNativeNetworkRequest())) {
            logl("onNeedNetworkFor: unable to setup data");
            return;
        }
        logl("onNeedNetworkFor " + telephonyNetworkRequest + " shouldApply " + shouldApplyNetworkRequest);
        if (shouldApplyNetworkRequest || iOplusDataStrategy.shouldIgnoreCapabilityCheck(telephonyNetworkRequest.getNativeNetworkRequest(), 1)) {
            NetworkRequestsStats.addNetworkRequest(telephonyNetworkRequest.getNativeNetworkRequest(), this.mSubscriptionId);
            this.mPhone.getDataNetworkController().addNetworkRequest(telephonyNetworkRequest);
        }
    }

    @Override // com.android.internal.telephony.NetworkFactory
    public void releaseNetworkFor(@NonNull NetworkRequest networkRequest) {
        if ("preversion".equals(SystemProperties.get("ro.oplus.image.my_engineering.type", "null")) && "22113".equals(SystemProperties.get("ro.product.supported_versions", "null"))) {
            log("add debug" + Log.getStackTraceString(new Throwable()));
        }
        Message obtainMessage = this.mInternalHandler.obtainMessage(4);
        obtainMessage.obj = networkRequest;
        obtainMessage.sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onReleaseNetworkFor(@NonNull Message message) {
        TelephonyNetworkRequest telephonyNetworkRequest = new TelephonyNetworkRequest((NetworkRequest) message.obj, this.mPhone, this.mFlags);
        boolean z = this.mNetworkRequests.get(telephonyNetworkRequest).intValue() != -1;
        this.mNetworkRequests.remove(telephonyNetworkRequest);
        IOplusDataStrategy iOplusDataStrategy = (IOplusDataStrategy) OplusTelephonyFactory.getInstance().getFeature(IOplusDataStrategy.DEFAULT, this.mPhone.getContext());
        if (z) {
            iOplusDataStrategy.releaseNetworkRequest(telephonyNetworkRequest.getNativeNetworkRequest());
        }
        logl("onReleaseNetworkFor " + telephonyNetworkRequest + " applied " + z);
        if (z || iOplusDataStrategy.shouldIgnoreCapabilityCheck(telephonyNetworkRequest.getNativeNetworkRequest(), 2)) {
            this.mPhone.getDataNetworkController().removeNetworkRequest(telephonyNetworkRequest);
        }
    }

    public ITelephonyNetworkFactoryWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class TelephonyNetworkFactoryWrapper implements ITelephonyNetworkFactoryWrapper {
        public TelephonyNetworkFactoryWrapper() {
        }

        @Override // com.android.internal.telephony.data.ITelephonyNetworkFactoryWrapper
        public void applyDualDataRecommendation() {
            TelephonyNetworkFactory.this.mInternalHandler.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.NetworkFactory
    public void log(String str) {
        Rlog.d(this.LOG_TAG, str);
    }

    protected void logl(String str) {
        log(str);
        this.mLocalLog.log(str);
    }

    @Override // com.android.internal.telephony.NetworkFactory
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("TelephonyNetworkFactory-" + this.mPhone.getPhoneId());
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("Network Requests:");
        indentingPrintWriter.increaseIndent();
        for (Map.Entry<TelephonyNetworkRequest, Integer> entry : this.mNetworkRequests.entrySet()) {
            TelephonyNetworkRequest key = entry.getKey();
            int intValue = entry.getValue().intValue();
            StringBuilder sb = new StringBuilder();
            sb.append(key);
            sb.append(intValue != -1 ? " applied on " + intValue : " not applied");
            indentingPrintWriter.println(sb.toString());
        }
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.print("Local logs:");
        indentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, indentingPrintWriter, strArr);
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.decreaseIndent();
    }
}
