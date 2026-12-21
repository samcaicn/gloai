package com.android.internal.telephony.satellite;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.AsyncResult;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.telephony.DropBoxManagerLoggerBackend;
import android.telephony.PersistentLogger;
import android.telephony.satellite.ISatelliteModemStateCallback;
import android.telephony.satellite.stub.ISatelliteGateway;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.ExponentialBackoff;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.State;
import com.android.internal.telephony.StateMachine;
import com.android.internal.telephony.flags.FeatureFlags;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SatelliteSessionController extends StateMachine {
    private static final boolean DEBUG = !"user".equals(Build.TYPE);
    public static final long DEFAULT_SATELLITE_STAY_AT_LISTENING_FROM_RECEIVING_MILLIS = 30000;
    public static final long DEFAULT_SATELLITE_STAY_AT_LISTENING_FROM_SENDING_MILLIS = 180000;
    public static final long DEMO_MODE_SATELLITE_STAY_AT_LISTENING_MILLIS = 3000;
    protected static final int EVENT_NB_IOT_INACTIVITY_TIMER_TIMED_OUT = 6;
    public static final String SATELLITE_STAY_AT_LISTENING_FROM_RECEIVING_MILLIS = "satellite_stay_at_listening_from_receiving_millis";
    public static final String SATELLITE_STAY_AT_LISTENING_FROM_SENDING_MILLIS = "satellite_stay_at_listening_from_sending_millis";

    @NonNull
    private static SatelliteSessionController sInstance;

    @NonNull
    private final ConnectedState mConnectedState;

    @NonNull
    private final Context mContext;
    private int mCurrentState;

    @NonNull
    private final DatagramController mDatagramController;

    @NonNull
    private final DisablingState mDisablingState;

    @NonNull
    private final EnablingState mEnablingState;

    @NonNull
    private final ExponentialBackoff mExponentialBackoff;

    @NonNull
    private final IdleState mIdleState;
    private boolean mIsBinding;
    private boolean mIsBound;
    private boolean mIsDemoMode;

    @NonNull
    @GuardedBy({"mLock"})
    private boolean mIsDisableCellularModemInProgress;
    final boolean mIsSatelliteSupported;

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected AtomicBoolean mIsSendingTriggeredDuringTransferringState;
    private final ConcurrentHashMap<IBinder, ISatelliteModemStateCallback> mListeners;

    @NonNull
    private final ListeningState mListeningState;

    @NonNull
    private final Object mLock;

    @NonNull
    private final NotConnectedState mNotConnectedState;

    @Nullable
    private PersistentLogger mPersistentLogger;

    @NonNull
    private final PowerOffState mPowerOffState;

    @NonNull
    private final SatelliteController mSatelliteController;

    @Nullable
    private ISatelliteGateway mSatelliteGatewayService;

    @Nullable
    private SatelliteGatewayServiceConnection mSatelliteGatewayServiceConnection;
    private String mSatelliteGatewayServicePackageName;

    @NonNull
    private final SatelliteModemInterface mSatelliteModemInterface;
    private long mSatelliteNbIotInactivityTimeoutMillis;
    private long mSatelliteStayAtListeningFromReceivingMillis;
    private long mSatelliteStayAtListeningFromSendingMillis;

    @NonNull
    private final TransferringState mTransferringState;

    @NonNull
    private final UnavailableState mUnavailableState;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isReceiving(int i) {
        return i == 4 || i == 5 || i == 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSending(int i) {
        return i == 1 || i == 2;
    }

    public static SatelliteSessionController getInstance() {
        if (sInstance == null) {
            Log.e("SatelliteSessionController", "SatelliteSessionController was not yet initialized.");
        }
        return sInstance;
    }

    public static SatelliteSessionController make(@NonNull Context context, @NonNull Looper looper, @NonNull FeatureFlags featureFlags, boolean z) {
        SatelliteSessionController satelliteSessionController = sInstance;
        if (satelliteSessionController == null || z != satelliteSessionController.mIsSatelliteSupported) {
            sInstance = new SatelliteSessionController(context, looper, featureFlags, z, SatelliteModemInterface.getInstance());
        }
        return sInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected SatelliteSessionController(@NonNull Context context, @NonNull Looper looper, @NonNull FeatureFlags featureFlags, boolean z, @NonNull SatelliteModemInterface satelliteModemInterface) {
        super("SatelliteSessionController", looper);
        this.mLock = new Object();
        this.mSatelliteGatewayServicePackageName = PhoneConfigurationManager.SSSS;
        UnavailableState unavailableState = new UnavailableState();
        this.mUnavailableState = unavailableState;
        PowerOffState powerOffState = new PowerOffState();
        this.mPowerOffState = powerOffState;
        EnablingState enablingState = new EnablingState();
        this.mEnablingState = enablingState;
        DisablingState disablingState = new DisablingState();
        this.mDisablingState = disablingState;
        IdleState idleState = new IdleState();
        this.mIdleState = idleState;
        TransferringState transferringState = new TransferringState();
        this.mTransferringState = transferringState;
        ListeningState listeningState = new ListeningState();
        this.mListeningState = listeningState;
        NotConnectedState notConnectedState = new NotConnectedState();
        this.mNotConnectedState = notConnectedState;
        ConnectedState connectedState = new ConnectedState();
        this.mConnectedState = connectedState;
        this.mIsDemoMode = false;
        this.mIsDisableCellularModemInProgress = false;
        this.mPersistentLogger = null;
        if (isSatellitePersistentLoggingEnabled(context, featureFlags)) {
            this.mPersistentLogger = new PersistentLogger(DropBoxManagerLoggerBackend.getInstance(context));
        }
        this.mContext = context;
        this.mSatelliteModemInterface = satelliteModemInterface;
        this.mSatelliteController = SatelliteController.getInstance();
        this.mDatagramController = DatagramController.getInstance();
        this.mSatelliteStayAtListeningFromSendingMillis = getSatelliteStayAtListeningFromSendingMillis();
        this.mSatelliteStayAtListeningFromReceivingMillis = getSatelliteStayAtListeningFromReceivingMillis();
        this.mSatelliteNbIotInactivityTimeoutMillis = getSatelliteNbIotInactivityTimeoutMillis();
        this.mListeners = new ConcurrentHashMap<>();
        this.mIsSendingTriggeredDuringTransferringState = new AtomicBoolean(false);
        this.mCurrentState = -1;
        this.mIsSatelliteSupported = z;
        this.mExponentialBackoff = new ExponentialBackoff(2000L, 64000L, 2, looper, new Runnable() { // from class: com.android.internal.telephony.satellite.SatelliteSessionController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteSessionController.this.lambda$new$0();
            }
        });
        addState(unavailableState);
        addState(powerOffState);
        addState(enablingState);
        addState(disablingState);
        addState(idleState);
        addState(transferringState);
        addState(listeningState);
        addState(notConnectedState);
        addState(connectedState);
        setInitialState(z);
        start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        synchronized (this.mLock) {
            try {
                if (this.mIsBound) {
                    if (this.mSatelliteGatewayService == null) {
                    }
                }
                if (!this.mIsBinding) {
                    if (this.mSatelliteGatewayServiceConnection != null) {
                        synchronized (this.mLock) {
                            this.mIsBound = false;
                            this.mIsBinding = false;
                        }
                        unbindService();
                    }
                    bindService();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void onDatagramTransferStateChanged(int i, int i2) {
        sendMessage(1, new DatagramTransferState(i, i2));
        if (i == 1) {
            this.mIsSendingTriggeredDuringTransferringState.set(true);
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void onSatelliteEnabledStateChanged(boolean z) {
        sendMessage(3, Boolean.valueOf(z));
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void onSatelliteEnablementStarted(boolean z) {
        sendMessage(7, Boolean.valueOf(z));
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void onSatelliteEnablementFailed() {
        sendMessage(8);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void onSatelliteModemStateChanged(int i) {
        sendMessage(4, i);
    }

    public void registerForSatelliteModemStateChanged(@NonNull ISatelliteModemStateCallback iSatelliteModemStateCallback) {
        try {
            iSatelliteModemStateCallback.onSatelliteModemStateChanged(this.mCurrentState);
            this.mListeners.put(iSatelliteModemStateCallback.asBinder(), iSatelliteModemStateCallback);
        } catch (RemoteException e) {
            ploge("registerForSatelliteModemStateChanged: Got RemoteException ex=" + e);
        }
    }

    public void unregisterForSatelliteModemStateChanged(@NonNull ISatelliteModemStateCallback iSatelliteModemStateCallback) {
        this.mListeners.remove(iSatelliteModemStateCallback.asBinder());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setSatelliteListeningTimeoutDuration(long j) {
        if (!isMockModemAllowed()) {
            ploge("Updating listening timeout duration is not allowed");
            return false;
        }
        plogd("setSatelliteListeningTimeoutDuration: timeoutMillis=" + j);
        if (j == 0) {
            this.mSatelliteStayAtListeningFromSendingMillis = getSatelliteStayAtListeningFromSendingMillis();
            this.mSatelliteStayAtListeningFromReceivingMillis = getSatelliteStayAtListeningFromReceivingMillis();
            this.mSatelliteNbIotInactivityTimeoutMillis = getSatelliteNbIotInactivityTimeoutMillis();
            return true;
        }
        this.mSatelliteStayAtListeningFromSendingMillis = j;
        this.mSatelliteStayAtListeningFromReceivingMillis = j;
        this.mSatelliteNbIotInactivityTimeoutMillis = j;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setSatelliteGatewayServicePackageName(@Nullable String str) {
        if (!isMockModemAllowed()) {
            ploge("setSatelliteGatewayServicePackageName: modifying satellite gateway service package name is not allowed");
            return false;
        }
        plogd("setSatelliteGatewayServicePackageName: config_satellite_gateway_service_package is updated, new packageName=" + str);
        if (str == null || str.equals("null")) {
            this.mSatelliteGatewayServicePackageName = PhoneConfigurationManager.SSSS;
        } else {
            this.mSatelliteGatewayServicePackageName = str;
        }
        if (this.mSatelliteGatewayServiceConnection == null) {
            return true;
        }
        synchronized (this.mLock) {
            this.mIsBound = false;
            this.mIsBinding = false;
        }
        unbindService();
        bindService();
        return true;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void setDemoMode(boolean z) {
        this.mIsDemoMode = z;
    }

    public boolean isInEnablingState() {
        plogd("isInEnablingState: getCurrentState=" + getCurrentState());
        return getCurrentState() == this.mEnablingState;
    }

    private boolean isDemoMode() {
        return this.mIsDemoMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DatagramTransferState {
        public int receiveState;
        public int sendState;

        DatagramTransferState(int i, int i2) {
            this.sendState = i;
            this.receiveState = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class UnavailableState extends State {
        private UnavailableState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            SatelliteSessionController.this.plogd("Entering UnavailableState");
            SatelliteSessionController.this.mCurrentState = 5;
            SatelliteSessionController.this.notifyStateChangedEvent(5);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            SatelliteSessionController.this.ploge("UnavailableState: receive msg " + SatelliteSessionController.this.getWhatToString(message.what) + " unexpectedly");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class PowerOffState extends State {
        private PowerOffState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            SatelliteSessionController.this.plogd("Entering PowerOffState");
            SatelliteSessionController.this.mCurrentState = 4;
            SatelliteSessionController.this.mIsSendingTriggeredDuringTransferringState.set(false);
            synchronized (SatelliteSessionController.this.mLock) {
                SatelliteSessionController.this.mIsDisableCellularModemInProgress = false;
            }
            SatelliteSessionController.this.unbindService();
            SatelliteSessionController.this.stopNbIotInactivityTimer();
            DemoSimulator.getInstance().onSatelliteModeOff();
            SatelliteSessionController.this.notifyStateChangedEvent(4);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            SatelliteSessionController.this.plogd("Exiting PowerOffState");
            SatelliteSessionController.this.plogd("Attempting to bind to SatelliteGatewayService.");
            SatelliteSessionController.this.bindService();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            SatelliteSessionController.this.plogd("PowerOffState: processing " + SatelliteSessionController.this.getWhatToString(message.what));
            if (message.what != 7) {
                return true;
            }
            handleSatelliteEnablementStarted(((Boolean) message.obj).booleanValue());
            return true;
        }

        private void handleSatelliteEnablementStarted(boolean z) {
            if (z) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mEnablingState);
            } else {
                SatelliteSessionController.this.plogw("Unexpected satellite disablement started in PowerOff state");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class EnablingState extends State {
        private EnablingState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            SatelliteSessionController.this.plogd("Entering EnablingState");
            SatelliteSessionController.this.mCurrentState = 8;
            SatelliteSessionController.this.notifyStateChangedEvent(8);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            SatelliteSessionController.this.plogd("Exiting EnablingState");
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            SatelliteSessionController.this.plogd("EnablingState: processing " + SatelliteSessionController.this.getWhatToString(message.what));
            int i = message.what;
            if (i == 3) {
                handleSatelliteEnabledStateChanged(((Boolean) message.obj).booleanValue());
                return true;
            }
            if (i == 4) {
                SatelliteSessionController.this.deferMessage(message);
                return true;
            }
            if (i != 8) {
                return true;
            }
            SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
            satelliteSessionController.transitionTo(satelliteSessionController.mPowerOffState);
            return true;
        }

        private void handleSatelliteEnabledStateChanged(boolean z) {
            if (!z) {
                SatelliteSessionController.this.removeDeferredMessages(4);
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mPowerOffState);
            } else {
                if (SatelliteSessionController.this.mSatelliteController.isSatelliteAttachRequired()) {
                    SatelliteSessionController satelliteSessionController2 = SatelliteSessionController.this;
                    satelliteSessionController2.transitionTo(satelliteSessionController2.mNotConnectedState);
                } else {
                    SatelliteSessionController satelliteSessionController3 = SatelliteSessionController.this;
                    satelliteSessionController3.transitionTo(satelliteSessionController3.mIdleState);
                }
                DemoSimulator.getInstance().onSatelliteModeOn();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class DisablingState extends State {
        private DisablingState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            SatelliteSessionController.this.plogd("Entering DisablingState");
            SatelliteSessionController.this.mCurrentState = 9;
            SatelliteSessionController.this.notifyStateChangedEvent(9);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            SatelliteSessionController.this.plogd("Exiting DisablingState");
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            SatelliteSessionController.this.plogd("DisablingState: processing " + SatelliteSessionController.this.getWhatToString(message.what));
            if (message.what != 3) {
                return true;
            }
            handleSatelliteEnabledStateChanged(((Boolean) message.obj).booleanValue());
            return true;
        }

        private void handleSatelliteEnabledStateChanged(boolean z) {
            if (z) {
                SatelliteSessionController.this.plogw("Unexpected power on event while disabling satellite");
            } else {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mPowerOffState);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class IdleState extends State {
        private IdleState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            SatelliteSessionController.this.plogd("Entering IdleState");
            SatelliteSessionController.this.mCurrentState = 0;
            SatelliteSessionController.this.mIsSendingTriggeredDuringTransferringState.set(false);
            SatelliteSessionController.this.stopNbIotInactivityTimer();
            SatelliteSessionController.this.mSatelliteModemInterface.enableCellularModemWhileSatelliteModeIsOn(true, null);
            SatelliteSessionController.this.notifyStateChangedEvent(0);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            SatelliteSessionController.this.plogd("IdleState: processing " + SatelliteSessionController.this.getWhatToString(message.what));
            int i = message.what;
            if (i == 1) {
                handleEventDatagramTransferStateChanged((DatagramTransferState) message.obj);
            } else if (i == 3) {
                SatelliteSessionController.this.handleSatelliteEnabledStateChanged(!((Boolean) message.obj).booleanValue(), "IdleState");
            } else if (i == 5) {
                handleEventDisableCellularModemWhileSatelliteModeIsOnDone((AsyncResult) message.obj);
            } else if (i == 7) {
                SatelliteSessionController.this.handleSatelliteEnablementStarted(((Boolean) message.obj).booleanValue());
            }
            return true;
        }

        private void handleEventDatagramTransferStateChanged(@NonNull DatagramTransferState datagramTransferState) {
            int i;
            int i2 = datagramTransferState.sendState;
            if (i2 == 1 || (i = datagramTransferState.receiveState) == 4) {
                if (SatelliteSessionController.this.mSatelliteController.isSatelliteAttachRequired()) {
                    SatelliteSessionController.this.ploge("Unexpected transferring state received for NB-IOT NTN");
                    return;
                } else {
                    SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                    satelliteSessionController.transitionTo(satelliteSessionController.mTransferringState);
                    return;
                }
            }
            if (i2 == 8 || i == 8) {
                if (SatelliteSessionController.this.mSatelliteController.isSatelliteAttachRequired()) {
                    disableCellularModemWhileSatelliteModeIsOn();
                } else {
                    SatelliteSessionController.this.ploge("Unexpected transferring state received for non-NB-IOT NTN");
                }
            }
        }

        private void handleEventDisableCellularModemWhileSatelliteModeIsOnDone(@NonNull AsyncResult asyncResult) {
            synchronized (SatelliteSessionController.this.mLock) {
                try {
                    if (SatelliteSessionController.this.mIsDisableCellularModemInProgress) {
                        if (SatelliteServiceUtils.getSatelliteError(asyncResult, "DisableCellularModemWhileSatelliteModeIsOnDone") == 0) {
                            SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                            satelliteSessionController.transitionTo(satelliteSessionController.mNotConnectedState);
                        }
                        SatelliteSessionController.this.mIsDisableCellularModemInProgress = false;
                    } else {
                        SatelliteSessionController.this.ploge("DisableCellularModemWhileSatelliteModeIsOn is not in progress");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void disableCellularModemWhileSatelliteModeIsOn() {
            synchronized (SatelliteSessionController.this.mLock) {
                try {
                    if (SatelliteSessionController.this.mIsDisableCellularModemInProgress) {
                        SatelliteSessionController.this.plogd("Cellular scanning is already being disabled");
                        return;
                    }
                    SatelliteSessionController.this.mIsDisableCellularModemInProgress = true;
                    SatelliteSessionController.this.mSatelliteModemInterface.enableCellularModemWhileSatelliteModeIsOn(false, SatelliteSessionController.this.obtainMessage(5));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            SatelliteSessionController.this.plogd("Exiting IdleState");
            if (SatelliteSessionController.this.mSatelliteController.isSatelliteAttachRequired()) {
                return;
            }
            SatelliteSessionController.this.mSatelliteModemInterface.enableCellularModemWhileSatelliteModeIsOn(false, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class TransferringState extends State {
        private TransferringState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            SatelliteSessionController.this.plogd("Entering TransferringState");
            SatelliteSessionController.this.stopNbIotInactivityTimer();
            SatelliteSessionController.this.mCurrentState = 2;
            SatelliteSessionController.this.notifyStateChangedEvent(2);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            SatelliteSessionController.this.plogd("TransferringState: processing " + SatelliteSessionController.this.getWhatToString(message.what));
            int i = message.what;
            if (i == 1) {
                handleEventDatagramTransferStateChanged((DatagramTransferState) message.obj);
                return true;
            }
            if (i == 7) {
                SatelliteSessionController.this.handleSatelliteEnablementStarted(((Boolean) message.obj).booleanValue());
            } else if (i == 3) {
                SatelliteSessionController.this.handleSatelliteEnabledStateChanged(!((Boolean) message.obj).booleanValue(), "TransferringState");
            } else if (i == 4) {
                handleEventSatelliteModemStateChange(message.arg1);
            }
            return true;
        }

        private void handleEventDatagramTransferStateChanged(@NonNull DatagramTransferState datagramTransferState) {
            if (SatelliteSessionController.this.isSending(datagramTransferState.sendState) || SatelliteSessionController.this.isReceiving(datagramTransferState.receiveState)) {
                return;
            }
            if (SatelliteSessionController.this.mSatelliteController.isSatelliteAttachRequired()) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mConnectedState);
            } else if (datagramTransferState.sendState == 3 || datagramTransferState.receiveState == 7) {
                SatelliteSessionController satelliteSessionController2 = SatelliteSessionController.this;
                satelliteSessionController2.transitionTo(satelliteSessionController2.mIdleState);
            } else {
                SatelliteSessionController satelliteSessionController3 = SatelliteSessionController.this;
                satelliteSessionController3.transitionTo(satelliteSessionController3.mListeningState);
            }
        }

        private void handleEventSatelliteModemStateChange(int i) {
            if (i == 6) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mNotConnectedState);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class ListeningState extends State {
        private ListeningState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            SatelliteSessionController.this.plogd("Entering ListeningState");
            SatelliteSessionController.this.mCurrentState = 1;
            SatelliteSessionController.this.sendMessageDelayed(2, updateListeningMode(true));
            SatelliteSessionController.this.mIsSendingTriggeredDuringTransferringState.set(false);
            SatelliteSessionController.this.notifyStateChangedEvent(1);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            SatelliteSessionController.this.plogd("Exiting ListeningState");
            SatelliteSessionController.this.removeMessages(2);
            updateListeningMode(false);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            SatelliteSessionController.this.plogd("ListeningState: processing " + SatelliteSessionController.this.getWhatToString(message.what));
            int i = message.what;
            if (i == 1) {
                handleEventDatagramTransferStateChanged((DatagramTransferState) message.obj);
            } else if (i == 2) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mIdleState);
            } else if (i == 3) {
                SatelliteSessionController.this.handleSatelliteEnabledStateChanged(!((Boolean) message.obj).booleanValue(), "ListeningState");
            } else if (i == 7) {
                SatelliteSessionController.this.handleSatelliteEnablementStarted(((Boolean) message.obj).booleanValue());
            }
            return true;
        }

        private long updateListeningMode(boolean z) {
            long j;
            if (SatelliteSessionController.this.mIsSendingTriggeredDuringTransferringState.get()) {
                j = SatelliteSessionController.this.mSatelliteStayAtListeningFromSendingMillis;
            } else {
                j = SatelliteSessionController.this.mSatelliteStayAtListeningFromReceivingMillis;
            }
            SatelliteSessionController.this.mSatelliteModemInterface.requestSatelliteListeningEnabled(z, (int) j, null);
            return j;
        }

        private void handleEventDatagramTransferStateChanged(@NonNull DatagramTransferState datagramTransferState) {
            if (datagramTransferState.sendState == 1 || datagramTransferState.receiveState == 4) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mTransferringState);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class NotConnectedState extends State {
        private NotConnectedState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            SatelliteSessionController.this.plogd("Entering NotConnectedState");
            SatelliteSessionController.this.mCurrentState = 6;
            SatelliteSessionController.this.notifyStateChangedEvent(6);
            SatelliteSessionController.this.startNbIotInactivityTimer();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            SatelliteSessionController.this.plogd("Exiting NotConnectedState");
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            SatelliteSessionController.this.plogd("NotConnectedState: processing " + SatelliteSessionController.this.getWhatToString(message.what));
            int i = message.what;
            if (i == 1) {
                handleEventDatagramTransferStateChanged((DatagramTransferState) message.obj);
            } else if (i == 3) {
                SatelliteSessionController.this.handleSatelliteEnabledStateChanged(!((Boolean) message.obj).booleanValue(), "NotConnectedState");
            } else if (i == 4) {
                handleEventSatelliteModemStateChanged(message.arg1);
            } else if (i == 6) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mIdleState);
            } else if (i == 7) {
                SatelliteSessionController.this.handleSatelliteEnablementStarted(((Boolean) message.obj).booleanValue());
            }
            return true;
        }

        private void handleEventSatelliteModemStateChanged(int i) {
            if (i == 7) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mConnectedState);
            }
        }

        private void handleEventDatagramTransferStateChanged(@NonNull DatagramTransferState datagramTransferState) {
            int i;
            int i2 = datagramTransferState.sendState;
            if (i2 == 8 || (i = datagramTransferState.receiveState) == 8) {
                SatelliteSessionController.this.stopNbIotInactivityTimer();
                return;
            }
            if (i2 == 0 && i == 0) {
                SatelliteSessionController.this.startNbIotInactivityTimer();
            } else if (SatelliteSessionController.this.isSending(i2) || SatelliteSessionController.this.isReceiving(datagramTransferState.receiveState)) {
                SatelliteSessionController.this.restartNbIotInactivityTimer();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class ConnectedState extends State {
        private ConnectedState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            SatelliteSessionController.this.plogd("Entering ConnectedState");
            SatelliteSessionController.this.mCurrentState = 7;
            SatelliteSessionController.this.notifyStateChangedEvent(7);
            SatelliteSessionController.this.startNbIotInactivityTimer();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            SatelliteSessionController.this.plogd("Exiting ConnectedState");
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            SatelliteSessionController.this.plogd("ConnectedState: processing " + SatelliteSessionController.this.getWhatToString(message.what));
            int i = message.what;
            if (i == 1) {
                handleEventDatagramTransferStateChanged((DatagramTransferState) message.obj);
            } else if (i == 3) {
                SatelliteSessionController.this.handleSatelliteEnabledStateChanged(!((Boolean) message.obj).booleanValue(), "ConnectedState");
            } else if (i == 4) {
                handleEventSatelliteModemStateChanged(message.arg1);
            } else if (i == 6) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mIdleState);
            } else if (i == 7) {
                SatelliteSessionController.this.handleSatelliteEnablementStarted(((Boolean) message.obj).booleanValue());
            }
            return true;
        }

        private void handleEventSatelliteModemStateChanged(int i) {
            if (i == 6) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mNotConnectedState);
            }
        }

        private void handleEventDatagramTransferStateChanged(@NonNull DatagramTransferState datagramTransferState) {
            if (SatelliteSessionController.this.isSending(datagramTransferState.sendState) || SatelliteSessionController.this.isReceiving(datagramTransferState.receiveState)) {
                SatelliteSessionController satelliteSessionController = SatelliteSessionController.this;
                satelliteSessionController.transitionTo(satelliteSessionController.mTransferringState);
            }
        }
    }

    @Override // com.android.internal.telephony.StateMachine
    protected String getWhatToString(int i) {
        switch (i) {
            case 1:
                return "EVENT_DATAGRAM_TRANSFER_STATE_CHANGED";
            case 2:
                return "EVENT_LISTENING_TIMER_TIMEOUT";
            case 3:
                return "EVENT_SATELLITE_ENABLED_STATE_CHANGED";
            case 4:
                return "EVENT_SATELLITE_MODEM_STATE_CHANGED";
            case 5:
                return "EVENT_DISABLE_CELLULAR_MODEM_WHILE_SATELLITE_MODE_IS_ON_DONE";
            case 6:
                return "EVENT_NB_IOT_INACTIVITY_TIMER_TIMED_OUT";
            case 7:
                return "EVENT_SATELLITE_ENABLEMENT_STARTED";
            case 8:
                return "EVENT_SATELLITE_ENABLEMENT_FAILED";
            default:
                return "UNKNOWN EVENT " + i;
        }
    }

    private void setInitialState(boolean z) {
        if (z) {
            setInitialState(this.mPowerOffState);
        } else {
            setInitialState(this.mUnavailableState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyStateChangedEvent(final int i) {
        this.mDatagramController.onSatelliteModemStateChanged(i);
        final ArrayList arrayList = new ArrayList();
        this.mListeners.values().forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteSessionController$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SatelliteSessionController.this.lambda$notifyStateChangedEvent$1(i, arrayList, (ISatelliteModemStateCallback) obj);
            }
        });
        arrayList.forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteSessionController$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SatelliteSessionController.this.lambda$notifyStateChangedEvent$2((ISatelliteModemStateCallback) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyStateChangedEvent$1(int i, List list, ISatelliteModemStateCallback iSatelliteModemStateCallback) {
        try {
            iSatelliteModemStateCallback.onSatelliteModemStateChanged(i);
        } catch (RemoteException e) {
            plogd("notifyStateChangedEvent RemoteException: " + e);
            list.add(iSatelliteModemStateCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyStateChangedEvent$2(ISatelliteModemStateCallback iSatelliteModemStateCallback) {
        this.mListeners.remove(iSatelliteModemStateCallback.asBinder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSatelliteEnabledStateChanged(boolean z, String str) {
        if (z) {
            transitionTo(this.mPowerOffState);
            return;
        }
        ploge(str + ": Unexpected satellite radio powered-on state changed event");
    }

    @NonNull
    private String getSatelliteGatewayPackageName() {
        if (!TextUtils.isEmpty(this.mSatelliteGatewayServicePackageName)) {
            return this.mSatelliteGatewayServicePackageName;
        }
        return TextUtils.emptyIfNull(this.mContext.getResources().getString(R.string.editTextMenuTitle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindService() {
        synchronized (this.mLock) {
            if (!this.mIsBinding && !this.mIsBound) {
                this.mIsBinding = true;
                this.mExponentialBackoff.start();
                String satelliteGatewayPackageName = getSatelliteGatewayPackageName();
                if (TextUtils.isEmpty(satelliteGatewayPackageName)) {
                    ploge("Unable to bind to the satellite gateway service because the package is undefined.");
                    synchronized (this.mLock) {
                        this.mIsBinding = false;
                    }
                    this.mExponentialBackoff.stop();
                    return;
                }
                Intent intent = new Intent("android.telephony.satellite.SatelliteGatewayService");
                intent.setPackage(satelliteGatewayPackageName);
                SatelliteGatewayServiceConnection satelliteGatewayServiceConnection = new SatelliteGatewayServiceConnection();
                this.mSatelliteGatewayServiceConnection = satelliteGatewayServiceConnection;
                try {
                    if (this.mContext.bindService(intent, satelliteGatewayServiceConnection, 1)) {
                        plogd("Successfully bound to the satellite gateway service.");
                        return;
                    }
                    synchronized (this.mLock) {
                        this.mIsBinding = false;
                    }
                    this.mExponentialBackoff.notifyFailed();
                    ploge("Error binding to the satellite gateway service. Retrying in " + this.mExponentialBackoff.getCurrentDelay() + " ms.");
                } catch (Exception e) {
                    synchronized (this.mLock) {
                        this.mIsBinding = false;
                        this.mExponentialBackoff.notifyFailed();
                        ploge("Exception binding to the satellite gateway service. Retrying in " + this.mExponentialBackoff.getCurrentDelay() + " ms. Exception: " + e);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unbindService() {
        plogd("unbindService");
        this.mExponentialBackoff.stop();
        this.mSatelliteGatewayService = null;
        synchronized (this.mLock) {
            this.mIsBinding = false;
            this.mIsBound = false;
        }
        SatelliteGatewayServiceConnection satelliteGatewayServiceConnection = this.mSatelliteGatewayServiceConnection;
        if (satelliteGatewayServiceConnection != null) {
            this.mContext.unbindService(satelliteGatewayServiceConnection);
            this.mSatelliteGatewayServiceConnection = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class SatelliteGatewayServiceConnection implements ServiceConnection {
        private SatelliteGatewayServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            SatelliteSessionController.this.plogd("onServiceConnected: ComponentName=" + componentName);
            synchronized (SatelliteSessionController.this.mLock) {
                SatelliteSessionController.this.mIsBound = true;
                SatelliteSessionController.this.mIsBinding = false;
            }
            SatelliteSessionController.this.mSatelliteGatewayService = ISatelliteGateway.Stub.asInterface(iBinder);
            SatelliteSessionController.this.mExponentialBackoff.stop();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SatelliteSessionController.this.ploge("onServiceDisconnected: Waiting for reconnect.");
            synchronized (SatelliteSessionController.this.mLock) {
                SatelliteSessionController.this.mIsBinding = false;
                SatelliteSessionController.this.mIsBound = false;
            }
            SatelliteSessionController.this.mSatelliteGatewayService = null;
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            SatelliteSessionController.this.ploge("onBindingDied: Unbinding and rebinding service.");
            synchronized (SatelliteSessionController.this.mLock) {
                SatelliteSessionController.this.mIsBound = false;
                SatelliteSessionController.this.mIsBinding = false;
            }
            SatelliteSessionController.this.unbindService();
            SatelliteSessionController.this.mExponentialBackoff.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSatelliteEnablementStarted(boolean z) {
        if (z) {
            return;
        }
        transitionTo(this.mDisablingState);
    }

    private boolean isMockModemAllowed() {
        return DEBUG || SystemProperties.getBoolean("persist.radio.allow_mock_modem", false);
    }

    private long getSatelliteStayAtListeningFromSendingMillis() {
        return isDemoMode() ? DEMO_MODE_SATELLITE_STAY_AT_LISTENING_MILLIS : this.mContext.getResources().getInteger(R.integer.leanback_setup_alpha_forward_in_content_duration);
    }

    private long getSatelliteStayAtListeningFromReceivingMillis() {
        return isDemoMode() ? DEMO_MODE_SATELLITE_STAY_AT_LISTENING_MILLIS : this.mContext.getResources().getInteger(R.integer.leanback_setup_alpha_forward_in_content_delay);
    }

    private long getSatelliteNbIotInactivityTimeoutMillis() {
        int integer;
        if (isDemoMode()) {
            integer = this.mContext.getResources().getInteger(R.integer.leanback_setup_alpha_backward_in_content_delay);
        } else {
            integer = this.mContext.getResources().getInteger(R.integer.leanback_setup_alpha_backward_out_content_duration);
        }
        return integer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restartNbIotInactivityTimer() {
        stopNbIotInactivityTimer();
        startNbIotInactivityTimer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startNbIotInactivityTimer() {
        if (isNbIotInactivityTimerStarted()) {
            plogd("NB IOT inactivity timer is already started");
            return;
        }
        DatagramController datagramController = DatagramController.getInstance();
        if (datagramController.isSendingInIdleState() && datagramController.isPollingInIdleState()) {
            sendMessageDelayed(6, this.mSatelliteNbIotInactivityTimeoutMillis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopNbIotInactivityTimer() {
        removeMessages(6);
    }

    private boolean isNbIotInactivityTimerStarted() {
        return hasMessages(6);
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
        logd(str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.debug("SatelliteSessionController", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void plogw(@NonNull String str) {
        logw(str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.warn("SatelliteSessionController", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ploge(@NonNull String str) {
        loge(str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.error("SatelliteSessionController", str);
        }
    }
}
