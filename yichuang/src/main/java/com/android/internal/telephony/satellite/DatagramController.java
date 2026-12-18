package com.android.internal.telephony.satellite;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Looper;
import android.os.SystemProperties;
import android.telephony.DropBoxManagerLoggerBackend;
import android.telephony.PersistentLogger;
import android.telephony.Rlog;
import android.telephony.satellite.ISatelliteDatagramCallback;
import android.telephony.satellite.SatelliteDatagram;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.data.KeepaliveStatus;
import com.android.internal.telephony.flags.FeatureFlags;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DatagramController {
    public static final int BOOLEAN_TYPE_WAIT_FOR_DEVICE_ALIGNMENT_IN_DEMO_DATAGRAM = 1;
    public static final int ROUNDING_UNIT = 10;
    public static final int TIMEOUT_TYPE_ALIGN = 1;
    public static final int TIMEOUT_TYPE_DATAGRAM_DELAY_IN_DEMO_MODE = 4;
    public static final int TIMEOUT_TYPE_DATAGRAM_WAIT_FOR_CONNECTED_STATE = 2;
    public static final int TIMEOUT_TYPE_WAIT_FOR_DATAGRAM_SENDING_RESPONSE = 3;

    @NonNull
    private static DatagramController sInstance;

    @NonNull
    private final Context mContext;

    @NonNull
    private final DatagramDispatcher mDatagramDispatcher;

    @NonNull
    private final DatagramReceiver mDatagramReceiver;

    @NonNull
    private final FeatureFlags mFeatureFlags;

    @Nullable
    private PersistentLogger mPersistentLogger;

    @NonNull
    private final PointingAppController mPointingAppController;

    @GuardedBy({"mLock"})
    private int mReceiveSubId;

    @GuardedBy({"mLock"})
    private int mSendSubId;
    public static final long MAX_DATAGRAM_ID = (long) Math.pow(2.0d, 16.0d);
    public static final long SATELLITE_ALIGN_TIMEOUT = TimeUnit.SECONDS.toMillis(30);
    private static final boolean DEBUG = !"user".equals(Build.TYPE);
    private final Object mLock = new Object();

    @GuardedBy({"mLock"})
    private int mDatagramType = 0;

    @GuardedBy({"mLock"})
    private int mSendDatagramTransferState = 0;

    @GuardedBy({"mLock"})
    private int mSendPendingCount = 0;

    @GuardedBy({"mLock"})
    private int mSendErrorCode = 0;

    @GuardedBy({"mLock"})
    private int mReceiveDatagramTransferState = 0;

    @GuardedBy({"mLock"})
    private int mReceivePendingCount = 0;

    @GuardedBy({"mLock"})
    private int mReceiveErrorCode = 0;
    private boolean mIsDemoMode = false;
    private long mAlignTimeoutDuration = SATELLITE_ALIGN_TIMEOUT;

    @GuardedBy({"mLock"})
    private int mSatelltieModemState = -1;
    private long mDatagramWaitTimeForConnectedState = getDatagramWaitForConnectedStateTimeoutMillis();
    private long mModemImageSwitchingDuration = getSatelliteModemImageSwitchingDurationMillis();
    private boolean mWaitForDeviceAlignmentInDemoDatagram = getWaitForDeviceAlignmentInDemoDatagramFromResources();
    private long mDatagramWaitTimeForConnectedStateForLastMessage = getDatagramWaitForConnectedStateForLastMessageTimeoutMillis();

    @GuardedBy({"mLock"})
    private final List<SatelliteDatagram> mDemoModeDatagramList = new ArrayList();

    public static DatagramController getInstance() {
        if (sInstance == null) {
            loge("DatagramController was not yet initialized.");
        }
        return sInstance;
    }

    public static DatagramController make(@NonNull Context context, @NonNull Looper looper, @NonNull FeatureFlags featureFlags, @NonNull PointingAppController pointingAppController) {
        if (sInstance == null) {
            sInstance = new DatagramController(context, looper, featureFlags, pointingAppController);
        }
        return sInstance;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public DatagramController(@NonNull Context context, @NonNull Looper looper, @NonNull FeatureFlags featureFlags, @NonNull PointingAppController pointingAppController) {
        this.mPersistentLogger = null;
        this.mContext = context;
        this.mFeatureFlags = featureFlags;
        this.mPointingAppController = pointingAppController;
        this.mDatagramDispatcher = DatagramDispatcher.make(context, looper, featureFlags, this);
        this.mDatagramReceiver = DatagramReceiver.make(context, looper, featureFlags, this);
        if (isSatellitePersistentLoggingEnabled(context, featureFlags)) {
            this.mPersistentLogger = new PersistentLogger(DropBoxManagerLoggerBackend.getInstance(context));
        }
    }

    public int registerForSatelliteDatagram(int i, @NonNull ISatelliteDatagramCallback iSatelliteDatagramCallback) {
        return this.mDatagramReceiver.registerForSatelliteDatagram(i, iSatelliteDatagramCallback);
    }

    public void unregisterForSatelliteDatagram(int i, @NonNull ISatelliteDatagramCallback iSatelliteDatagramCallback) {
        this.mDatagramReceiver.unregisterForSatelliteDatagram(i, iSatelliteDatagramCallback);
    }

    public void pollPendingSatelliteDatagrams(int i, @NonNull Consumer<Integer> consumer) {
        plogd("pollPendingSatelliteDatagrams");
        this.mDatagramReceiver.pollPendingSatelliteDatagrams(i, consumer);
    }

    public void sendSatelliteDatagram(int i, int i2, @NonNull SatelliteDatagram satelliteDatagram, boolean z, @NonNull Consumer<Integer> consumer) {
        this.mDatagramDispatcher.sendSatelliteDatagram(i, i2, satelliteDatagram, z, consumer);
    }

    public void updateSendStatus(int i, int i2, int i3, int i4, int i5) {
        synchronized (this.mLock) {
            try {
                plogd("updateSendStatus subId: " + i + " datagramType: " + i2 + " datagramTransferState: " + i3 + " sendPendingCount: " + i4 + " errorCode: " + i5);
                if (shouldSuppressDatagramTransferStateUpdate(i2)) {
                    plogd("Ignore the request to update send status");
                    return;
                }
                this.mSendSubId = i;
                this.mDatagramType = i2;
                this.mSendDatagramTransferState = i3;
                this.mSendPendingCount = i4;
                this.mSendErrorCode = i5;
                notifyDatagramTransferStateChangedToSessionController();
                this.mPointingAppController.updateSendDatagramTransferState(this.mSendSubId, this.mDatagramType, this.mSendDatagramTransferState, this.mSendPendingCount, this.mSendErrorCode);
                retryPollPendingDatagramsInDemoMode();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean shouldSuppressDatagramTransferStateUpdate(int i) {
        synchronized (this.mLock) {
            try {
                if (SatelliteController.getInstance().isSatelliteAttachRequired()) {
                    return i == 3 && this.mSatelltieModemState == 6;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void updateReceiveStatus(int i, int i2, int i3, int i4) {
        synchronized (this.mLock) {
            plogd("updateReceiveStatus subId: " + i + " datagramTransferState: " + i2 + " receivePendingCount: " + i3 + " errorCode: " + i4);
            this.mReceiveSubId = i;
            this.mReceiveDatagramTransferState = i2;
            this.mReceivePendingCount = i3;
            this.mReceiveErrorCode = i4;
            notifyDatagramTransferStateChangedToSessionController();
            this.mPointingAppController.updateReceiveDatagramTransferState(this.mReceiveSubId, this.mReceiveDatagramTransferState, this.mReceivePendingCount, this.mReceiveErrorCode);
            retryPollPendingDatagramsInDemoMode();
        }
        if (isPollingInIdleState()) {
            this.mDatagramDispatcher.retrySendingDatagrams();
        }
    }

    public int getReceivePendingCount() {
        return this.mReceivePendingCount;
    }

    public void onSatelliteModemStateChanged(int i) {
        synchronized (this.mLock) {
            this.mSatelltieModemState = i;
        }
        this.mDatagramDispatcher.onSatelliteModemStateChanged(i);
        this.mDatagramReceiver.onSatelliteModemStateChanged(i);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void setDeviceAlignedWithSatellite(boolean z) {
        this.mDatagramDispatcher.setDeviceAlignedWithSatellite(z);
        this.mDatagramReceiver.setDeviceAlignedWithSatellite(z);
        if (z) {
            retryPollPendingDatagramsInDemoMode();
        }
    }

    @VisibleForTesting
    public boolean isReceivingDatagrams() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mReceiveDatagramTransferState == 4;
        }
        return z;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public boolean needsWaitingForSatelliteConnected(int i) {
        synchronized (this.mLock) {
            try {
                if (!SatelliteController.getInstance().isSatelliteAttachRequired()) {
                    return false;
                }
                if (i == 3 && this.mSatelltieModemState == 6) {
                    return false;
                }
                int i2 = this.mSatelltieModemState;
                return (i2 == 7 || i2 == 2) ? false : true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isSendingInIdleState() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mSendDatagramTransferState == 0;
        }
        return z;
    }

    public boolean isPollingInIdleState() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mReceiveDatagramTransferState == 0;
        }
        return z;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void setDemoMode(boolean z) {
        this.mIsDemoMode = z;
        this.mDatagramDispatcher.setDemoMode(z);
        this.mDatagramReceiver.setDemoMode(z);
        if (!z) {
            synchronized (this.mLock) {
                this.mDemoModeDatagramList.clear();
            }
            setDeviceAlignedWithSatellite(false);
        }
        plogd("setDemoMode: mIsDemoMode=" + this.mIsDemoMode);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public SatelliteDatagram popDemoModeDatagram() {
        SatelliteDatagram remove;
        if (!this.mIsDemoMode) {
            return null;
        }
        synchronized (this.mLock) {
            try {
                plogd("popDemoModeDatagram");
                remove = this.mDemoModeDatagramList.size() > 0 ? this.mDemoModeDatagramList.remove(0) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return remove;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void pushDemoModeDatagram(int i, SatelliteDatagram satelliteDatagram) {
        if (this.mIsDemoMode && SatelliteServiceUtils.isSosMessage(i)) {
            synchronized (this.mLock) {
                this.mDemoModeDatagramList.add(satelliteDatagram);
                plogd("pushDemoModeDatagram size=" + this.mDemoModeDatagramList.size());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getSatelliteAlignedTimeoutDuration() {
        return this.mAlignTimeoutDuration;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public long getDatagramWaitTimeForConnectedState(boolean z) {
        long j;
        synchronized (this.mLock) {
            try {
                if (z) {
                    j = this.mDatagramWaitTimeForConnectedStateForLastMessage;
                } else {
                    j = this.mDatagramWaitTimeForConnectedState;
                }
                logd("getDatagramWaitTimeForConnectedState: isLastSosMessage=" + z + ", timeout=" + j + ", modemState=" + this.mSatelltieModemState);
                int i = this.mSatelltieModemState;
                if (i != 4 && i != 0) {
                    return j;
                }
                return j + this.mModemImageSwitchingDuration;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setDatagramControllerTimeoutDuration(boolean z, int i, long j) {
        if (!isMockModemAllowed()) {
            ploge("Updating timeout duration is not allowed");
            return false;
        }
        plogd("setDatagramControllerTimeoutDuration: timeoutMillis=" + j + ", reset=" + z + ", timeoutType=" + i);
        if (i == 1) {
            if (z) {
                this.mAlignTimeoutDuration = SATELLITE_ALIGN_TIMEOUT;
            } else {
                this.mAlignTimeoutDuration = j;
            }
        } else if (i == 2) {
            if (z) {
                this.mDatagramWaitTimeForConnectedState = getDatagramWaitForConnectedStateTimeoutMillis();
                this.mModemImageSwitchingDuration = getSatelliteModemImageSwitchingDurationMillis();
            } else {
                this.mDatagramWaitTimeForConnectedState = j;
                this.mModemImageSwitchingDuration = 0L;
            }
        } else if (i == 3) {
            this.mDatagramDispatcher.setWaitTimeForDatagramSendingResponse(z, j);
        } else if (i == 4) {
            this.mDatagramDispatcher.setTimeoutDatagramDelayInDemoMode(z, j);
        } else {
            ploge("Invalid timeout type " + i);
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setDatagramControllerBooleanConfig(boolean z, int i, boolean z2) {
        if (!isMockModemAllowed()) {
            loge("Updating boolean config is not allowed");
            return false;
        }
        logd("setDatagramControllerTimeoutDuration: booleanType=" + i + ", reset=" + z + ", enable=" + z2);
        if (i == 1) {
            if (z) {
                this.mWaitForDeviceAlignmentInDemoDatagram = getWaitForDeviceAlignmentInDemoDatagramFromResources();
            } else {
                this.mWaitForDeviceAlignmentInDemoDatagram = z2;
            }
            return true;
        }
        loge("Invalid boolean type " + i);
        return false;
    }

    private boolean isMockModemAllowed() {
        return DEBUG || SystemProperties.getBoolean("persist.radio.allow_mock_modem", false);
    }

    private void notifyDatagramTransferStateChangedToSessionController() {
        SatelliteSessionController satelliteSessionController = SatelliteSessionController.getInstance();
        if (satelliteSessionController == null) {
            ploge("notifyDatagramTransferStateChangeToSessionController: SatelliteSessionController is not initialized yet");
        } else {
            satelliteSessionController.onDatagramTransferStateChanged(this.mSendDatagramTransferState, this.mReceiveDatagramTransferState);
        }
    }

    private long getDatagramWaitForConnectedStateTimeoutMillis() {
        return this.mContext.getResources().getInteger(R.integer.config_displayWhiteBalanceBrightnessSensorRate);
    }

    private long getSatelliteModemImageSwitchingDurationMillis() {
        return this.mContext.getResources().getInteger(R.integer.leanback_setup_alpha_backward_out_content_delay);
    }

    private long getDatagramWaitForConnectedStateForLastMessageTimeoutMillis() {
        return this.mContext.getResources().getInteger(R.integer.config_displayWhiteBalanceBrightnessFilterHorizon);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setShouldSendDatagramToModemInDemoMode(boolean z) {
        this.mDatagramDispatcher.setShouldSendDatagramToModemInDemoMode(Boolean.valueOf(z));
    }

    private void retryPollPendingDatagramsInDemoMode() {
        synchronized (this.mLock) {
            try {
                if (this.mIsDemoMode && isSendingInIdleState() && isPollingInIdleState() && !this.mDemoModeDatagramList.isEmpty()) {
                    pollPendingSatelliteDatagrams(KeepaliveStatus.INVALID_HANDLE, new Consumer<Integer>() { // from class: com.android.internal.telephony.satellite.DatagramController.1
                        @Override // java.util.function.Consumer
                        public void accept(Integer num) {
                            if (num.intValue() != 0) {
                                DatagramController.this.plogd("retryPollPendingDatagramsInDemoMode result: " + num);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public boolean waitForAligningToSatellite(boolean z) {
        if (z) {
            return false;
        }
        return getWaitForDeviceAlignmentInDemoDatagram();
    }

    private boolean getWaitForDeviceAlignmentInDemoDatagram() {
        return this.mWaitForDeviceAlignmentInDemoDatagram;
    }

    private boolean getWaitForDeviceAlignmentInDemoDatagramFromResources() {
        try {
            return this.mContext.getResources().getBoolean(17891973);
        } catch (Resources.NotFoundException e) {
            loge("getWaitForDeviceAlignmentInDemoDatagram: ex=" + e);
            return false;
        }
    }

    private static void logd(@NonNull String str) {
        Rlog.d("DatagramController", str);
    }

    private static void loge(@NonNull String str) {
        Rlog.e("DatagramController", str);
    }

    private boolean isSatellitePersistentLoggingEnabled(@NonNull Context context, @NonNull FeatureFlags featureFlags) {
        if (featureFlags.satellitePersistentLogging()) {
            return true;
        }
        try {
            return context.getResources().getBoolean(17891675);
        } catch (RuntimeException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void plogd(@NonNull String str) {
        Rlog.d("DatagramController", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.debug("DatagramController", str);
        }
    }

    private void ploge(@NonNull String str) {
        Rlog.e("DatagramController", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.error("DatagramController", str);
        }
    }
}
