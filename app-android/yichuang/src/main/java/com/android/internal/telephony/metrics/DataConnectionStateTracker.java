package com.android.internal.telephony.metrics;

import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.HandlerThread;
import android.telephony.PhysicalChannelConfig;
import android.telephony.PreciseDataConnectionState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.TelephonyStatsLog;
import com.android.internal.telephony.flags.Flags;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataConnectionStateTracker {
    private static final SparseArray<DataConnectionStateTracker> sDataConnectionStateTracker = new SparseArray<>();
    private final Executor mExecutor;
    private Phone mPhone;
    private int mSubId;
    private TelephonyListenerImpl mTelephonyListener;
    private HashMap<Integer, PreciseDataConnectionState> mLastPreciseDataConnectionState = new HashMap<>();
    private int mActiveDataSubId = -1;
    private int mChannelCountEnum = 0;
    private final SubscriptionManager.OnSubscriptionsChangedListener mSubscriptionsChangedListener = new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.internal.telephony.metrics.DataConnectionStateTracker.1
        @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
        public void onSubscriptionsChanged() {
            int subId;
            if (DataConnectionStateTracker.this.mPhone == null || DataConnectionStateTracker.this.mSubId == (subId = DataConnectionStateTracker.this.mPhone.getSubId()) || subId == -1) {
                return;
            }
            DataConnectionStateTracker.this.unregisterTelephonyListener();
            DataConnectionStateTracker.this.mSubId = subId;
            DataConnectionStateTracker dataConnectionStateTracker = DataConnectionStateTracker.this;
            dataConnectionStateTracker.registerTelephonyListener(dataConnectionStateTracker.mSubId);
        }
    };

    private DataConnectionStateTracker() {
        HandlerThread handlerThread = new HandlerThread(DataConnectionStateTracker.class.getSimpleName());
        handlerThread.start();
        this.mExecutor = new HandlerExecutor(new Handler(handlerThread.getLooper()));
    }

    public static synchronized DataConnectionStateTracker getInstance(int i) {
        synchronized (DataConnectionStateTracker.class) {
            SparseArray<DataConnectionStateTracker> sparseArray = sDataConnectionStateTracker;
            DataConnectionStateTracker dataConnectionStateTracker = sparseArray.get(i);
            if (dataConnectionStateTracker != null) {
                return dataConnectionStateTracker;
            }
            DataConnectionStateTracker dataConnectionStateTracker2 = new DataConnectionStateTracker();
            sparseArray.put(i, dataConnectionStateTracker2);
            return dataConnectionStateTracker2;
        }
    }

    public void start(Phone phone) {
        this.mPhone = phone;
        int subId = phone.getSubId();
        this.mSubId = subId;
        registerTelephonyListener(subId);
        SubscriptionManager subscriptionManager = (SubscriptionManager) this.mPhone.getContext().getSystemService(SubscriptionManager.class);
        if (subscriptionManager != null) {
            subscriptionManager.addOnSubscriptionsChangedListener(this.mExecutor, this.mSubscriptionsChangedListener);
        }
    }

    public void stop() {
        Phone phone = this.mPhone;
        if (phone == null) {
            return;
        }
        SubscriptionManager subscriptionManager = (SubscriptionManager) phone.getContext().getSystemService(SubscriptionManager.class);
        if (subscriptionManager != null) {
            subscriptionManager.removeOnSubscriptionsChangedListener(this.mSubscriptionsChangedListener);
        }
        unregisterTelephonyListener();
        this.mPhone = null;
        this.mLastPreciseDataConnectionState.clear();
    }

    public int getDataState(int i) {
        if (this.mLastPreciseDataConnectionState.containsKey(Integer.valueOf(i))) {
            return this.mLastPreciseDataConnectionState.get(Integer.valueOf(i)).getState();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerTelephonyListener(int i) {
        TelephonyManager telephonyManager;
        if (i == -1 || (telephonyManager = (TelephonyManager) this.mPhone.getContext().getSystemService(TelephonyManager.class)) == null) {
            return;
        }
        TelephonyListenerImpl telephonyListenerImpl = new TelephonyListenerImpl(this.mExecutor);
        this.mTelephonyListener = telephonyListenerImpl;
        telephonyListenerImpl.register(telephonyManager.createForSubscriptionId(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterTelephonyListener() {
        TelephonyListenerImpl telephonyListenerImpl = this.mTelephonyListener;
        if (telephonyListenerImpl != null) {
            telephonyListenerImpl.unregister();
            this.mTelephonyListener = null;
        }
    }

    @VisibleForTesting
    public void notifyDataConnectionStateChanged(PreciseDataConnectionState preciseDataConnectionState) {
        List<Integer> apnTypes = preciseDataConnectionState.getApnSetting().getApnTypes();
        if (apnTypes != null) {
            for (Integer num : apnTypes) {
                num.intValue();
                this.mLastPreciseDataConnectionState.put(num, preciseDataConnectionState);
            }
        }
        this.mPhone.getVoiceCallSessionStats().onPreciseDataConnectionStateChanged(preciseDataConnectionState);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getActiveDataSubId() {
        SparseArray<DataConnectionStateTracker> sparseArray = sDataConnectionStateTracker;
        if (sparseArray.size() == 0) {
            return -1;
        }
        return sparseArray.valueAt(0).mActiveDataSubId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logRATChanges(int i) {
        if (this.mSubId != i || this.mActiveDataSubId == i) {
            return;
        }
        int currentDataRat = this.mPhone.getServiceStateTracker().getServiceStateStats().getCurrentDataRat();
        int i2 = 0;
        while (true) {
            SparseArray<DataConnectionStateTracker> sparseArray = sDataConnectionStateTracker;
            if (i2 >= sparseArray.size()) {
                return;
            }
            DataConnectionStateTracker valueAt = sparseArray.valueAt(0);
            if (valueAt.mSubId == this.mActiveDataSubId && currentDataRat != valueAt.mPhone.getServiceStateTracker().getServiceStateStats().getCurrentDataRat()) {
                TelephonyStatsLog.write(854, currentDataRat);
            }
            i2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class TelephonyListenerImpl extends TelephonyCallback implements TelephonyCallback.PreciseDataConnectionStateListener, TelephonyCallback.ActiveDataSubscriptionIdListener, TelephonyCallback.PhysicalChannelConfigListener {
        private final Executor mExecutor;
        private TelephonyManager mTelephonyManager = null;

        TelephonyListenerImpl(Executor executor) {
            this.mExecutor = executor;
        }

        public void register(TelephonyManager telephonyManager) {
            if (telephonyManager == null) {
                return;
            }
            this.mTelephonyManager = telephonyManager;
            telephonyManager.registerTelephonyCallback(this.mExecutor, this);
        }

        public void unregister() {
            TelephonyManager telephonyManager = this.mTelephonyManager;
            if (telephonyManager != null) {
                telephonyManager.unregisterTelephonyCallback(this);
                this.mTelephonyManager = null;
            }
        }

        @Override // android.telephony.TelephonyCallback.PreciseDataConnectionStateListener
        public void onPreciseDataConnectionStateChanged(PreciseDataConnectionState preciseDataConnectionState) {
            DataConnectionStateTracker.this.notifyDataConnectionStateChanged(preciseDataConnectionState);
        }

        @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
        public void onActiveDataSubscriptionIdChanged(int i) {
            if (Flags.dataRatMetricEnabled()) {
                DataConnectionStateTracker.this.logRATChanges(i);
            }
            DataConnectionStateTracker.this.mActiveDataSubId = i;
        }

        @Override // android.telephony.TelephonyCallback.PhysicalChannelConfigListener
        public void onPhysicalChannelConfigChanged(List<PhysicalChannelConfig> list) {
            logChannelChange(list);
        }

        private void logChannelChange(List<PhysicalChannelConfig> list) {
            int size = list.size();
            int i = 1;
            if (size != 0 && size != 1) {
                i = 2;
                if (size != 2) {
                    i = 3;
                    if (size != 3) {
                        i = 4;
                        if (size != 4) {
                            i = 5;
                        }
                    }
                }
            }
            if (DataConnectionStateTracker.this.mChannelCountEnum != i) {
                if (DataConnectionStateTracker.this.mSubId != DataConnectionStateTracker.this.mActiveDataSubId) {
                    TelephonyStatsLog.write(882, i);
                }
                DataConnectionStateTracker.this.mChannelCountEnum = i;
            }
        }
    }
}
