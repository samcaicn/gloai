package com.android.internal.telephony.satellite;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.AsyncResult;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.telephony.DropBoxManagerLoggerBackend;
import android.telephony.IBooleanConsumer;
import android.telephony.IIntegerConsumer;
import android.telephony.PersistentLogger;
import android.telephony.Rlog;
import android.telephony.satellite.SatelliteManager;
import android.telephony.satellite.stub.INtnSignalStrengthConsumer;
import android.telephony.satellite.stub.ISatellite;
import android.telephony.satellite.stub.ISatelliteCapabilitiesConsumer;
import android.telephony.satellite.stub.ISatelliteListener;
import android.telephony.satellite.stub.NtnSignalStrength;
import android.telephony.satellite.stub.PointingInfo;
import android.telephony.satellite.stub.SatelliteCapabilities;
import android.telephony.satellite.stub.SatelliteDatagram;
import android.text.TextUtils;
import android.util.Pair;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.ExponentialBackoff;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.RegistrantList;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.satellite.SatelliteModemInterface;
import com.android.internal.util.FunctionalUtils;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SatelliteModemInterface {

    @NonNull
    private static SatelliteModemInterface sInstance;

    @NonNull
    private final Context mContext;

    @NonNull
    private final SatelliteListener mDemoListener;

    @NonNull
    private final DemoSimulator mDemoSimulator;

    @NonNull
    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected final ExponentialBackoff mExponentialBackoff;
    private boolean mIsBinding;
    private boolean mIsBound;
    private boolean mIsSatelliteServiceSupported;

    @Nullable
    private PersistentLogger mPersistentLogger;

    @NonNull
    private final SatelliteController mSatelliteController;

    @Nullable
    private ISatellite mSatelliteService;

    @Nullable
    private SatelliteServiceConnection mSatelliteServiceConnection;

    @NonNull
    private final SatelliteListener mVendorListener;

    @NonNull
    private final Object mLock = new Object();

    @NonNull
    private String mVendorSatellitePackageName = PhoneConfigurationManager.SSSS;

    @NonNull
    private final RegistrantList mSatelliteProvisionStateChangedRegistrants = new RegistrantList();

    @NonNull
    private final RegistrantList mSatellitePositionInfoChangedRegistrants = new RegistrantList();

    @NonNull
    private final RegistrantList mDatagramTransferStateChangedRegistrants = new RegistrantList();

    @NonNull
    private final RegistrantList mSatelliteModemStateChangedRegistrants = new RegistrantList();

    @NonNull
    private final RegistrantList mPendingDatagramsRegistrants = new RegistrantList();

    @NonNull
    private final RegistrantList mSatelliteDatagramsReceivedRegistrants = new RegistrantList();

    @NonNull
    private final RegistrantList mNtnSignalStrengthChangedRegistrants = new RegistrantList();

    @NonNull
    private final RegistrantList mSatelliteCapabilitiesChangedRegistrants = new RegistrantList();

    @NonNull
    private final RegistrantList mSatelliteSupportedStateChangedRegistrants = new RegistrantList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class SatelliteListener extends ISatelliteListener.Stub {
        private final boolean mIsDemoListener;

        public void onRegistrationFailure(int i) {
        }

        SatelliteListener(boolean z) {
            this.mIsDemoListener = z;
        }

        public void onSatelliteProvisionStateChanged(boolean z) {
            SatelliteModemInterface.this.mSatelliteProvisionStateChangedRegistrants.notifyResult(Boolean.valueOf(z));
        }

        public void onSatelliteDatagramReceived(SatelliteDatagram satelliteDatagram, int i) {
            if (notifyResultIfExpectedListener()) {
                SatelliteModemInterface.this.plogd("onSatelliteDatagramReceived: pendingCount=" + i);
                SatelliteModemInterface.this.mSatelliteDatagramsReceivedRegistrants.notifyResult(new Pair(SatelliteServiceUtils.fromSatelliteDatagram(satelliteDatagram), Integer.valueOf(i)));
            }
        }

        public void onPendingDatagrams() {
            if (notifyResultIfExpectedListener()) {
                SatelliteModemInterface.this.plogd("onPendingDatagrams");
                SatelliteModemInterface.this.mPendingDatagramsRegistrants.notifyResult(null);
            }
        }

        public void onSatellitePositionChanged(PointingInfo pointingInfo) {
            SatelliteModemInterface.this.mSatellitePositionInfoChangedRegistrants.notifyResult(SatelliteServiceUtils.fromPointingInfo(pointingInfo));
        }

        public void onSatelliteModemStateChanged(int i) {
            int i2;
            if (notifyModemStateChanged(i)) {
                SatelliteModemInterface.this.mSatelliteModemStateChangedRegistrants.notifyResult(Integer.valueOf(SatelliteServiceUtils.fromSatelliteModemState(i)));
                if (i != 0) {
                    i2 = 1;
                    if (i == 1) {
                        i2 = 4;
                    } else if (i != 2) {
                        i2 = -1;
                    }
                } else {
                    i2 = 0;
                }
                SatelliteModemInterface.this.mDatagramTransferStateChangedRegistrants.notifyResult(Integer.valueOf(i2));
            }
        }

        public void onNtnSignalStrengthChanged(NtnSignalStrength ntnSignalStrength) {
            if (notifyResultIfExpectedListener()) {
                SatelliteModemInterface.this.mNtnSignalStrengthChangedRegistrants.notifyResult(SatelliteServiceUtils.fromNtnSignalStrength(ntnSignalStrength));
            }
        }

        public void onSatelliteCapabilitiesChanged(SatelliteCapabilities satelliteCapabilities) {
            SatelliteModemInterface.this.mSatelliteCapabilitiesChangedRegistrants.notifyResult(SatelliteServiceUtils.fromSatelliteCapabilities(satelliteCapabilities));
        }

        public void onSatelliteSupportedStateChanged(boolean z) {
            SatelliteModemInterface.this.mSatelliteSupportedStateChangedRegistrants.notifyResult(Boolean.valueOf(z));
        }

        private boolean notifyResultIfExpectedListener() {
            return this.mIsDemoListener == SatelliteModemInterface.this.mSatelliteController.isDemoModeEnabled();
        }

        private boolean notifyModemStateChanged(int i) {
            return notifyResultIfExpectedListener() || i == 4 || i == 5;
        }
    }

    public static SatelliteModemInterface getInstance() {
        if (sInstance == null) {
            loge("SatelliteModemInterface was not yet initialized.");
        }
        return sInstance;
    }

    public static SatelliteModemInterface make(@NonNull Context context, SatelliteController satelliteController, @NonNull FeatureFlags featureFlags) {
        if (sInstance == null) {
            sInstance = new SatelliteModemInterface(context, satelliteController, Looper.getMainLooper(), featureFlags);
        }
        return sInstance;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected SatelliteModemInterface(@NonNull Context context, SatelliteController satelliteController, @NonNull Looper looper, @NonNull FeatureFlags featureFlags) {
        this.mPersistentLogger = null;
        if (isSatellitePersistentLoggingEnabled(context, featureFlags)) {
            this.mPersistentLogger = new PersistentLogger(DropBoxManagerLoggerBackend.getInstance(context));
        }
        this.mContext = context;
        this.mDemoSimulator = DemoSimulator.make(context, satelliteController);
        this.mVendorListener = new SatelliteListener(false);
        this.mDemoListener = new SatelliteListener(true);
        this.mIsSatelliteServiceSupported = getSatelliteServiceSupport();
        this.mSatelliteController = satelliteController;
        ExponentialBackoff exponentialBackoff = new ExponentialBackoff(2000L, 64000L, 2, looper, new Runnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteModemInterface.this.lambda$new$0();
            }
        });
        this.mExponentialBackoff = exponentialBackoff;
        exponentialBackoff.start();
        plogd("Created SatelliteModemInterface. Attempting to bind to SatelliteService.");
        bindService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        synchronized (this.mLock) {
            try {
                if (this.mIsBound) {
                    if (this.mSatelliteService == null) {
                    }
                }
                if (!this.mIsBinding) {
                    if (this.mSatelliteServiceConnection != null) {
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

    @Nullable
    public ISatellite getService() {
        return this.mSatelliteService;
    }

    @NonNull
    private String getSatellitePackageName() {
        if (!TextUtils.isEmpty(this.mVendorSatellitePackageName)) {
            return this.mVendorSatellitePackageName;
        }
        return TextUtils.emptyIfNull(this.mContext.getResources().getString(R.string.edit_accessibility_shortcut_menu_button));
    }

    private boolean getSatelliteServiceSupport() {
        return !TextUtils.isEmpty(getSatellitePackageName());
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected void bindService() {
        synchronized (this.mLock) {
            if (!this.mIsBinding && !this.mIsBound) {
                this.mIsBinding = true;
                String satellitePackageName = getSatellitePackageName();
                if (TextUtils.isEmpty(satellitePackageName)) {
                    ploge("Unable to bind to the satellite service because the package is undefined.");
                    synchronized (this.mLock) {
                        this.mIsBinding = false;
                    }
                    this.mExponentialBackoff.stop();
                    return;
                }
                Intent intent = new Intent("android.telephony.satellite.SatelliteService");
                intent.setPackage(satellitePackageName);
                this.mSatelliteServiceConnection = new SatelliteServiceConnection();
                plogd("Binding to " + satellitePackageName);
                try {
                    if (this.mContext.bindService(intent, this.mSatelliteServiceConnection, 1)) {
                        plogd("Successfully bound to the satellite service.");
                        return;
                    }
                    synchronized (this.mLock) {
                        this.mIsBinding = false;
                    }
                    this.mExponentialBackoff.notifyFailed();
                    ploge("Error binding to the satellite service. Retrying in " + this.mExponentialBackoff.getCurrentDelay() + " ms.");
                } catch (Exception e) {
                    synchronized (this.mLock) {
                        this.mIsBinding = false;
                        this.mExponentialBackoff.notifyFailed();
                        ploge("Exception binding to the satellite service. Retrying in " + this.mExponentialBackoff.getCurrentDelay() + " ms. Exception: " + e);
                    }
                }
            }
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected void unbindService() {
        disconnectSatelliteService();
        this.mContext.unbindService(this.mSatelliteServiceConnection);
        this.mSatelliteServiceConnection = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectSatelliteService() {
        this.mSatelliteService = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class SatelliteServiceConnection implements ServiceConnection {
        private SatelliteServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            SatelliteModemInterface.this.plogd("onServiceConnected: ComponentName=" + componentName);
            synchronized (SatelliteModemInterface.this.mLock) {
                SatelliteModemInterface.this.mIsBound = true;
                SatelliteModemInterface.this.mIsBinding = false;
            }
            SatelliteModemInterface.this.mSatelliteService = ISatellite.Stub.asInterface(iBinder);
            SatelliteModemInterface.this.mExponentialBackoff.stop();
            try {
                SatelliteModemInterface.this.mSatelliteService.setSatelliteListener(SatelliteModemInterface.this.mVendorListener);
                SatelliteModemInterface.this.mDemoSimulator.setSatelliteListener(SatelliteModemInterface.this.mDemoListener);
            } catch (RemoteException e) {
                SatelliteModemInterface.this.plogd("setSatelliteListener: RemoteException " + e);
            }
            SatelliteModemInterface.this.mSatelliteController.onSatelliteServiceConnected();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SatelliteModemInterface.this.ploge("onServiceDisconnected: Waiting for reconnect.");
            synchronized (SatelliteModemInterface.this.mLock) {
                SatelliteModemInterface.this.mIsBinding = false;
            }
            SatelliteModemInterface.this.disconnectSatelliteService();
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            SatelliteModemInterface.this.ploge("onBindingDied: Unbinding and rebinding service.");
            synchronized (SatelliteModemInterface.this.mLock) {
                SatelliteModemInterface.this.mIsBound = false;
                SatelliteModemInterface.this.mIsBinding = false;
            }
            SatelliteModemInterface.this.unbindService();
            SatelliteModemInterface.this.mExponentialBackoff.start();
        }
    }

    public void registerForSatelliteProvisionStateChanged(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mSatelliteProvisionStateChangedRegistrants.add(handler, i, obj);
    }

    public void unregisterForSatelliteProvisionStateChanged(@NonNull Handler handler) {
        this.mSatelliteProvisionStateChangedRegistrants.remove(handler);
    }

    public void registerForSatellitePositionInfoChanged(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mSatellitePositionInfoChangedRegistrants.add(handler, i, obj);
    }

    public void unregisterForSatellitePositionInfoChanged(@NonNull Handler handler) {
        this.mSatellitePositionInfoChangedRegistrants.remove(handler);
    }

    public void registerForDatagramTransferStateChanged(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mDatagramTransferStateChangedRegistrants.add(handler, i, obj);
    }

    public void unregisterForDatagramTransferStateChanged(@NonNull Handler handler) {
        this.mDatagramTransferStateChangedRegistrants.remove(handler);
    }

    public void registerForSatelliteModemStateChanged(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mSatelliteModemStateChangedRegistrants.add(handler, i, obj);
    }

    public void unregisterForSatelliteModemStateChanged(@NonNull Handler handler) {
        this.mSatelliteModemStateChangedRegistrants.remove(handler);
    }

    public void registerForPendingDatagrams(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mPendingDatagramsRegistrants.add(handler, i, obj);
    }

    public void unregisterForPendingDatagrams(@NonNull Handler handler) {
        this.mPendingDatagramsRegistrants.remove(handler);
    }

    public void registerForSatelliteDatagramsReceived(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mSatelliteDatagramsReceivedRegistrants.add(handler, i, obj);
    }

    public void unregisterForSatelliteDatagramsReceived(@NonNull Handler handler) {
        this.mSatelliteDatagramsReceivedRegistrants.remove(handler);
    }

    public void registerForNtnSignalStrengthChanged(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mNtnSignalStrengthChangedRegistrants.add(handler, i, obj);
    }

    public void unregisterForNtnSignalStrengthChanged(@NonNull Handler handler) {
        this.mNtnSignalStrengthChangedRegistrants.remove(handler);
    }

    public void registerForSatelliteCapabilitiesChanged(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mSatelliteCapabilitiesChangedRegistrants.add(handler, i, obj);
    }

    public void unregisterForSatelliteCapabilitiesChanged(@NonNull Handler handler) {
        this.mSatelliteCapabilitiesChangedRegistrants.remove(handler);
    }

    public void registerForSatelliteSupportedStateChanged(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mSatelliteSupportedStateChangedRegistrants.add(handler, i, obj);
    }

    public void unregisterForSatelliteSupportedStateChanged(@NonNull Handler handler) {
        this.mSatelliteSupportedStateChangedRegistrants.remove(handler);
    }

    public void requestSatelliteListeningEnabled(boolean z, int i, @Nullable Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestSatelliteListeningEnabled(z, i, new AnonymousClass1(message));
                return;
            } catch (RemoteException e) {
                ploge("requestSatelliteListeningEnabled: RemoteException " + e);
                if (message != null) {
                    sendMessageWithResult(message, null, 3);
                    return;
                }
                return;
            }
        }
        ploge("requestSatelliteListeningEnabled: Satellite service is unavailable.");
        if (message != null) {
            sendMessageWithResult(message, null, 10);
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass1 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass1(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestSatelliteListeningEnabled: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$1$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.AnonymousClass1.lambda$accept$0(message, fromSatelliteError);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$accept$0(Message message, int i) throws Exception {
            if (message != null) {
                SatelliteModemInterface.sendMessageWithResult(message, null, i);
            }
        }
    }

    public void enableCellularModemWhileSatelliteModeIsOn(boolean z, @Nullable Message message) {
        if (this.mSatelliteService != null) {
            try {
                IIntegerConsumer anonymousClass2 = new AnonymousClass2(message);
                if (this.mSatelliteController.isDemoModeEnabled()) {
                    this.mDemoSimulator.enableCellularModemWhileSatelliteModeIsOn(z, anonymousClass2);
                } else {
                    this.mSatelliteService.enableCellularModemWhileSatelliteModeIsOn(z, anonymousClass2);
                }
                return;
            } catch (RemoteException e) {
                ploge("enableCellularModemWhileSatelliteModeIsOn: RemoteException " + e);
                if (message != null) {
                    sendMessageWithResult(message, null, 3);
                    return;
                }
                return;
            }
        }
        ploge("enableCellularModemWhileSatelliteModeIsOn: Satellite service is unavailable.");
        if (message != null) {
            sendMessageWithResult(message, null, 10);
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass2 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass2(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("enableCellularModemWhileSatelliteModeIsOn: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$2$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.AnonymousClass2.lambda$accept$0(message, fromSatelliteError);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$accept$0(Message message, int i) throws Exception {
            if (message != null) {
                SatelliteModemInterface.sendMessageWithResult(message, null, i);
            }
        }
    }

    public void requestSatelliteEnabled(boolean z, boolean z2, boolean z3, @NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestSatelliteEnabled(z, z2, z3, new AnonymousClass3(message));
                return;
            } catch (RemoteException e) {
                ploge("setSatelliteEnabled: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("setSatelliteEnabled: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass3 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass3(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("setSatelliteEnabled: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$3$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void requestIsSatelliteEnabled(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestIsSatelliteEnabled(new AnonymousClass4(message), new AnonymousClass5(message));
                return;
            } catch (RemoteException e) {
                ploge("requestIsSatelliteEnabled: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("requestIsSatelliteEnabled: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass4 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass4(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestIsSatelliteEnabled: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$4$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass5 extends IBooleanConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass5(Message message) {
            this.val$message = message;
        }

        public void accept(boolean z) {
            final int[] iArr = {z ? 1 : 0};
            SatelliteModemInterface.this.plogd("requestIsSatelliteEnabled: " + Arrays.toString(iArr));
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$5$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, iArr, 0);
                }
            });
        }
    }

    public void requestIsSatelliteSupported(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestIsSatelliteSupported(new AnonymousClass6(message), new AnonymousClass7(message));
                return;
            } catch (RemoteException e) {
                ploge("requestIsSatelliteSupported: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("requestIsSatelliteSupported: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$6, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass6 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass6(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestIsSatelliteSupported: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$6$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$7, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass7 extends IBooleanConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass7(Message message) {
            this.val$message = message;
        }

        public void accept(final boolean z) {
            SatelliteModemInterface.this.plogd("requestIsSatelliteSupported: " + z);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$7$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.AnonymousClass7.lambda$accept$0(message, z);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$accept$0(Message message, boolean z) throws Exception {
            SatelliteModemInterface.sendMessageWithResult(message, Boolean.valueOf(z), 0);
        }
    }

    public void requestSatelliteCapabilities(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestSatelliteCapabilities(new AnonymousClass8(message), new AnonymousClass9(message));
                return;
            } catch (RemoteException e) {
                ploge("requestSatelliteCapabilities: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("requestSatelliteCapabilities: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass8 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass8(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestSatelliteCapabilities: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$8$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$9, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass9 extends ISatelliteCapabilitiesConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass9(Message message) {
            this.val$message = message;
        }

        public void accept(SatelliteCapabilities satelliteCapabilities) {
            final android.telephony.satellite.SatelliteCapabilities fromSatelliteCapabilities = SatelliteServiceUtils.fromSatelliteCapabilities(satelliteCapabilities);
            SatelliteModemInterface.this.plogd("requestSatelliteCapabilities: " + fromSatelliteCapabilities);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$9$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, fromSatelliteCapabilities, 0);
                }
            });
        }
    }

    public void startSendingSatellitePointingInfo(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.startSendingSatellitePointingInfo(new AnonymousClass10(message));
                return;
            } catch (RemoteException e) {
                ploge("startSendingSatellitePointingInfo: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("startSendingSatellitePointingInfo: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$10, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass10 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass10(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("startSendingSatellitePointingInfo: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$10$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void stopSendingSatellitePointingInfo(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.stopSendingSatellitePointingInfo(new AnonymousClass11(message));
                return;
            } catch (RemoteException e) {
                ploge("stopSendingSatellitePointingInfo: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("stopSendingSatellitePointingInfo: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$11, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass11 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass11(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("stopSendingSatellitePointingInfo: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$11$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void provisionSatelliteService(@NonNull String str, @NonNull byte[] bArr, @NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.provisionSatelliteService(str, bArr, new AnonymousClass12(message));
                return;
            } catch (RemoteException e) {
                ploge("provisionSatelliteService: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("provisionSatelliteService: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$12, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass12 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass12(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("provisionSatelliteService: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$12$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void deprovisionSatelliteService(@NonNull String str, @NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.deprovisionSatelliteService(str, new AnonymousClass13(message));
                return;
            } catch (RemoteException e) {
                ploge("deprovisionSatelliteService: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("deprovisionSatelliteService: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$13, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass13 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass13(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("deprovisionSatelliteService: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$13$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void requestIsSatelliteProvisioned(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestIsSatelliteProvisioned(new AnonymousClass14(message), new AnonymousClass15(message));
                return;
            } catch (RemoteException e) {
                ploge("requestIsSatelliteProvisioned: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("requestIsSatelliteProvisioned: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$14, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass14 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass14(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestIsSatelliteProvisioned: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$14$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$15, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass15 extends IBooleanConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass15(Message message) {
            this.val$message = message;
        }

        public void accept(boolean z) {
            final int[] iArr = {z ? 1 : 0};
            SatelliteModemInterface.this.plogd("requestIsSatelliteProvisioned: " + Arrays.toString(iArr));
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$15$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, iArr, 0);
                }
            });
        }
    }

    public void pollPendingSatelliteDatagrams(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.pollPendingSatelliteDatagrams(new AnonymousClass16(message));
                return;
            } catch (RemoteException e) {
                ploge("pollPendingDatagrams: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("pollPendingDatagrams: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$16, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass16 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass16(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("pollPendingDatagrams: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$16$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void sendSatelliteDatagram(@NonNull android.telephony.satellite.SatelliteDatagram satelliteDatagram, boolean z, boolean z2, @NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.sendSatelliteDatagram(SatelliteServiceUtils.toSatelliteDatagram(satelliteDatagram), z, new AnonymousClass17(message));
                return;
            } catch (RemoteException e) {
                ploge("sendDatagram: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("sendDatagram: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$17, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass17 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass17(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("sendDatagram: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$17$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void requestSatelliteModemState(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestSatelliteModemState(new AnonymousClass18(message), new AnonymousClass19(message));
                return;
            } catch (RemoteException e) {
                ploge("requestSatelliteModemState: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("requestSatelliteModemState: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$18, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass18 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass18(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestSatelliteModemState: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$18$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$19, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass19 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass19(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteModemState = SatelliteServiceUtils.fromSatelliteModemState(i);
            SatelliteModemInterface.this.plogd("requestSatelliteModemState: " + fromSatelliteModemState);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$19$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.AnonymousClass19.lambda$accept$0(message, fromSatelliteModemState);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$accept$0(Message message, int i) throws Exception {
            SatelliteModemInterface.sendMessageWithResult(message, Integer.valueOf(i), 0);
        }
    }

    public void requestTimeForNextSatelliteVisibility(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestTimeForNextSatelliteVisibility(new AnonymousClass20(message), new AnonymousClass21(message));
                return;
            } catch (RemoteException e) {
                ploge("requestTimeForNextSatelliteVisibility: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("requestTimeForNextSatelliteVisibility: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$20, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass20 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass20(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestTimeForNextSatelliteVisibility: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$20$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$21, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass21 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass21(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int[] iArr = {i};
            SatelliteModemInterface.this.plogd("requestTimeForNextSatelliteVisibility: " + Arrays.toString(iArr));
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$21$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, iArr, 0);
                }
            });
        }
    }

    public void setSatellitePlmn(@NonNull int i, @NonNull List<String> list, @NonNull List<String> list2, @NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.setSatellitePlmn(i, list, list2, new AnonymousClass22(message));
                return;
            } catch (RemoteException e) {
                ploge("setSatellitePlmn: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("setSatellitePlmn: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$22, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass22 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass22(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("setSatellitePlmn: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$22$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void requestSetSatelliteEnabledForCarrier(@NonNull int i, @NonNull boolean z, @NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.setSatelliteEnabledForCarrier(i, z, new AnonymousClass23(message));
                return;
            } catch (RemoteException e) {
                ploge("requestSetSatelliteEnabledForCarrier: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("requestSetSatelliteEnabledForCarrier: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 11);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$23, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass23 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass23(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestSetSatelliteEnabledForCarrier: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$23$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void requestIsSatelliteEnabledForCarrier(@NonNull int i, @NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestIsSatelliteEnabledForCarrier(i, new AnonymousClass24(message), new AnonymousClass25(message));
                return;
            } catch (RemoteException e) {
                ploge("requestIsSatelliteEnabledForCarrier: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("requestIsSatelliteEnabledForCarrier: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$24, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass24 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass24(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestIsSatelliteEnabledForCarrier: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$24$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$25, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass25 extends IBooleanConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass25(Message message) {
            this.val$message = message;
        }

        public void accept(boolean z) {
            final int[] iArr = {z ? 1 : 0};
            SatelliteModemInterface.this.plogd("requestIsSatelliteEnabledForCarrier: " + Arrays.toString(iArr));
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$25$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, iArr, 0);
                }
            });
        }
    }

    public void requestNtnSignalStrength(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.requestSignalStrength(new AnonymousClass26(message), new AnonymousClass27(message));
                return;
            } catch (RemoteException e) {
                ploge("requestNtnSignalStrength: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("requestNtnSignalStrength: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$26, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass26 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass26(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("requestNtnSignalStrength: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$26$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$27, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass27 extends INtnSignalStrengthConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass27(Message message) {
            this.val$message = message;
        }

        public void accept(NtnSignalStrength ntnSignalStrength) {
            final android.telephony.satellite.NtnSignalStrength fromNtnSignalStrength = SatelliteServiceUtils.fromNtnSignalStrength(ntnSignalStrength);
            SatelliteModemInterface.this.plogd("requestNtnSignalStrength: " + fromNtnSignalStrength);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$27$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, fromNtnSignalStrength, 0);
                }
            });
        }
    }

    public void startSendingNtnSignalStrength(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.startSendingNtnSignalStrength(new AnonymousClass28(message));
                return;
            } catch (RemoteException e) {
                ploge("startSendingNtnSignalStrength: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("startSendingNtnSignalStrength: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$28, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass28 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass28(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("startSendingNtnSignalStrength: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$28$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void stopSendingNtnSignalStrength(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.stopSendingNtnSignalStrength(new AnonymousClass29(message));
                return;
            } catch (RemoteException e) {
                ploge("stopSendingNtnSignalStrength: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("stopSendingNtnSignalStrength: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$29, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass29 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass29(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("stopSendingNtnSignalStrength: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$29$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public void abortSendingSatelliteDatagrams(@NonNull Message message) {
        ISatellite iSatellite = this.mSatelliteService;
        if (iSatellite != null) {
            try {
                iSatellite.abortSendingSatelliteDatagrams(new AnonymousClass30(message));
                return;
            } catch (RemoteException e) {
                ploge("abortSendingSatelliteDatagrams: RemoteException " + e);
                sendMessageWithResult(message, null, 3);
                return;
            }
        }
        ploge("abortSendingSatelliteDatagrams: Satellite service is unavailable.");
        sendMessageWithResult(message, null, 10);
    }

    /* renamed from: com.android.internal.telephony.satellite.SatelliteModemInterface$30, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass30 extends IIntegerConsumer.Stub {
        final /* synthetic */ Message val$message;

        AnonymousClass30(Message message) {
            this.val$message = message;
        }

        public void accept(int i) {
            final int fromSatelliteError = SatelliteServiceUtils.fromSatelliteError(i);
            SatelliteModemInterface.this.plogd("abortSendingSatelliteDatagrams: " + fromSatelliteError);
            final Message message = this.val$message;
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.satellite.SatelliteModemInterface$30$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    SatelliteModemInterface.sendMessageWithResult(message, null, fromSatelliteError);
                }
            });
        }
    }

    public boolean isSatelliteServiceSupported() {
        return this.mIsSatelliteServiceSupported;
    }

    public boolean isSatelliteServiceConnected() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mSatelliteService != null;
        }
        return z;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void setSatelliteServicePackageName(@Nullable String str) {
        plogd("setSatelliteServicePackageName: config_satellite_service_package is updated, new packageName=" + str);
        this.mExponentialBackoff.stop();
        if (this.mSatelliteServiceConnection != null) {
            synchronized (this.mLock) {
                this.mIsBound = false;
                this.mIsBinding = false;
            }
            unbindService();
        }
        if (str == null || str.equals("null")) {
            this.mVendorSatellitePackageName = PhoneConfigurationManager.SSSS;
        } else {
            this.mVendorSatellitePackageName = str;
        }
        this.mIsSatelliteServiceSupported = getSatelliteServiceSupport();
        bindService();
        this.mExponentialBackoff.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public static void sendMessageWithResult(@NonNull Message message, @Nullable Object obj, int i) {
        AsyncResult.forMessage(message, obj, i == 0 ? null : new SatelliteManager.SatelliteException(i));
        message.sendToTarget();
    }

    private static void loge(@NonNull String str) {
        Rlog.e("SatelliteModemInterface", str);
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
        Rlog.d("SatelliteModemInterface", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.debug("SatelliteModemInterface", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ploge(@NonNull String str) {
        Rlog.e("SatelliteModemInterface", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.error("SatelliteModemInterface", str);
        }
    }
}
