package com.android.internal.telephony.satellite;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncResult;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.telephony.DropBoxManagerLoggerBackend;
import android.telephony.PersistentLogger;
import android.telephony.Rlog;
import android.telephony.satellite.ISatelliteTransmissionUpdateCallback;
import android.telephony.satellite.PointingInfo;
import android.telephony.satellite.SatelliteManager;
import android.text.TextUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.satellite.PointingAppController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class PointingAppController {
    private static final boolean DEBUG = !"user".equals(Build.TYPE);

    @NonNull
    private static PointingAppController sInstance;

    @NonNull
    private ActivityManager mActivityManager;

    @NonNull
    private final Context mContext;

    @NonNull
    private final FeatureFlags mFeatureFlags;

    @Nullable
    private PersistentLogger mPersistentLogger;

    @NonNull
    private String mPointingUiPackageName = PhoneConfigurationManager.SSSS;

    @NonNull
    private String mPointingUiClassName = PhoneConfigurationManager.SSSS;

    @NonNull
    public UidImportanceListener mUidImportanceListener = new UidImportanceListener();
    private final ConcurrentHashMap<Integer, SatelliteTransmissionUpdateHandler> mSatelliteTransmissionUpdateHandlers = new ConcurrentHashMap<>();
    private boolean mStartedSatelliteTransmissionUpdates = false;
    private boolean mLastNeedFullScreenPointingUI = false;
    private boolean mLastIsDemoMode = false;
    private boolean mLastIsEmergency = false;
    private boolean mListenerForPointingUIRegistered = false;

    public static PointingAppController getInstance() {
        if (sInstance == null) {
            loge("PointingAppController was not yet initialized.");
        }
        return sInstance;
    }

    public static PointingAppController make(@NonNull Context context, @NonNull FeatureFlags featureFlags) {
        if (sInstance == null) {
            sInstance = new PointingAppController(context, featureFlags);
        }
        return sInstance;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public PointingAppController(@NonNull Context context, @NonNull FeatureFlags featureFlags) {
        this.mPersistentLogger = null;
        this.mContext = context;
        this.mFeatureFlags = featureFlags;
        this.mActivityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        if (isSatellitePersistentLoggingEnabled(context, featureFlags)) {
            this.mPersistentLogger = new PersistentLogger(DropBoxManagerLoggerBackend.getInstance(context));
        }
    }

    @VisibleForTesting
    public void setStartedSatelliteTransmissionUpdates(boolean z) {
        this.mStartedSatelliteTransmissionUpdates = z;
    }

    @VisibleForTesting
    public boolean getStartedSatelliteTransmissionUpdates() {
        return this.mStartedSatelliteTransmissionUpdates;
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class UidImportanceListener implements ActivityManager.OnUidImportanceListener {
        public UidImportanceListener() {
        }

        public void onUidImportance(int i, int i2) {
            if (i2 != 1000) {
                return;
            }
            String[] packagesForUid = PointingAppController.this.mContext.getPackageManager().getPackagesForUid(i);
            final String pointingUiPackageName = PointingAppController.this.getPointingUiPackageName();
            if (packagesForUid != null) {
                Stream stream = Arrays.stream(packagesForUid);
                Objects.requireNonNull(pointingUiPackageName);
                if (stream.anyMatch(new Predicate() { // from class: com.android.internal.telephony.satellite.PointingAppController$UidImportanceListener$$ExternalSyntheticLambda0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return pointingUiPackageName.contains((String) obj);
                    }
                })) {
                    PointingAppController.this.plogd("Restarting pointingUI");
                    PointingAppController pointingAppController = PointingAppController.this;
                    pointingAppController.startPointingUI(pointingAppController.mLastNeedFullScreenPointingUI, PointingAppController.this.mLastIsDemoMode, PointingAppController.this.mLastIsEmergency);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class DatagramTransferStateHandlerRequest {
        public int datagramTransferState;
        public int datagramType;
        public int errorCode;
        public int pendingCount;

        DatagramTransferStateHandlerRequest(int i, int i2, int i3, int i4) {
            this.datagramType = i;
            this.datagramTransferState = i2;
            this.pendingCount = i3;
            this.errorCode = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteTransmissionUpdateHandler extends Handler {
        public static final int EVENT_DATAGRAM_TRANSFER_STATE_CHANGED = 4;
        public static final int EVENT_POSITION_INFO_CHANGED = 1;
        public static final int EVENT_RECEIVE_DATAGRAM_STATE_CHANGED = 3;
        public static final int EVENT_SEND_DATAGRAM_STATE_CHANGED = 2;
        private final ConcurrentHashMap<IBinder, ISatelliteTransmissionUpdateCallback> mListeners;

        SatelliteTransmissionUpdateHandler(Looper looper) {
            super(looper);
            this.mListeners = new ConcurrentHashMap<>();
        }

        public void addListener(ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback) {
            this.mListeners.put(iSatelliteTransmissionUpdateCallback.asBinder(), iSatelliteTransmissionUpdateCallback);
        }

        public void removeListener(ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback) {
            this.mListeners.remove(iSatelliteTransmissionUpdateCallback.asBinder());
        }

        public boolean hasListeners() {
            return !this.mListeners.isEmpty();
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i == 1) {
                final PointingInfo pointingInfo = (PointingInfo) ((AsyncResult) message.obj).result;
                final ArrayList arrayList = new ArrayList();
                this.mListeners.values().forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.PointingAppController$SatelliteTransmissionUpdateHandler$$ExternalSyntheticLambda0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        PointingAppController.SatelliteTransmissionUpdateHandler.lambda$handleMessage$0(pointingInfo, arrayList, (ISatelliteTransmissionUpdateCallback) obj);
                    }
                });
                arrayList.forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.PointingAppController$SatelliteTransmissionUpdateHandler$$ExternalSyntheticLambda1
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        PointingAppController.SatelliteTransmissionUpdateHandler.this.lambda$handleMessage$1((IBinder) obj);
                    }
                });
                return;
            }
            if (i == 2) {
                PointingAppController.logd("Received EVENT_SEND_DATAGRAM_STATE_CHANGED");
                final DatagramTransferStateHandlerRequest datagramTransferStateHandlerRequest = (DatagramTransferStateHandlerRequest) message.obj;
                final ArrayList arrayList2 = new ArrayList();
                this.mListeners.values().forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.PointingAppController$SatelliteTransmissionUpdateHandler$$ExternalSyntheticLambda2
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        PointingAppController.SatelliteTransmissionUpdateHandler.lambda$handleMessage$2(PointingAppController.DatagramTransferStateHandlerRequest.this, arrayList2, (ISatelliteTransmissionUpdateCallback) obj);
                    }
                });
                arrayList2.forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.PointingAppController$SatelliteTransmissionUpdateHandler$$ExternalSyntheticLambda3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        PointingAppController.SatelliteTransmissionUpdateHandler.this.lambda$handleMessage$3((IBinder) obj);
                    }
                });
                return;
            }
            if (i == 3) {
                PointingAppController.logd("Received EVENT_RECEIVE_DATAGRAM_STATE_CHANGED");
                final DatagramTransferStateHandlerRequest datagramTransferStateHandlerRequest2 = (DatagramTransferStateHandlerRequest) message.obj;
                final ArrayList arrayList3 = new ArrayList();
                this.mListeners.values().forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.PointingAppController$SatelliteTransmissionUpdateHandler$$ExternalSyntheticLambda4
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        PointingAppController.SatelliteTransmissionUpdateHandler.lambda$handleMessage$4(PointingAppController.DatagramTransferStateHandlerRequest.this, arrayList3, (ISatelliteTransmissionUpdateCallback) obj);
                    }
                });
                arrayList3.forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.PointingAppController$SatelliteTransmissionUpdateHandler$$ExternalSyntheticLambda5
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        PointingAppController.SatelliteTransmissionUpdateHandler.this.lambda$handleMessage$5((IBinder) obj);
                    }
                });
                return;
            }
            if (i == 4) {
                PointingAppController.logd("Receive EVENT_DATAGRAM_TRANSFER_STATE_CHANGED state=" + ((Integer) ((AsyncResult) message.obj).result).intValue());
                return;
            }
            PointingAppController.loge("SatelliteTransmissionUpdateHandler unknown event: " + message.what);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$handleMessage$0(PointingInfo pointingInfo, List list, ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback) {
            try {
                iSatelliteTransmissionUpdateCallback.onSatellitePositionChanged(pointingInfo);
            } catch (RemoteException e) {
                PointingAppController.logd("EVENT_POSITION_INFO_CHANGED RemoteException: " + e);
                list.add(iSatelliteTransmissionUpdateCallback.asBinder());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleMessage$1(IBinder iBinder) {
            this.mListeners.remove(iBinder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$handleMessage$2(DatagramTransferStateHandlerRequest datagramTransferStateHandlerRequest, List list, ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback) {
            try {
                iSatelliteTransmissionUpdateCallback.onSendDatagramStateChanged(datagramTransferStateHandlerRequest.datagramType, datagramTransferStateHandlerRequest.datagramTransferState, datagramTransferStateHandlerRequest.pendingCount, datagramTransferStateHandlerRequest.errorCode);
            } catch (RemoteException e) {
                PointingAppController.logd("EVENT_SEND_DATAGRAM_STATE_CHANGED RemoteException: " + e);
                list.add(iSatelliteTransmissionUpdateCallback.asBinder());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleMessage$3(IBinder iBinder) {
            this.mListeners.remove(iBinder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$handleMessage$4(DatagramTransferStateHandlerRequest datagramTransferStateHandlerRequest, List list, ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback) {
            try {
                iSatelliteTransmissionUpdateCallback.onReceiveDatagramStateChanged(datagramTransferStateHandlerRequest.datagramTransferState, datagramTransferStateHandlerRequest.pendingCount, datagramTransferStateHandlerRequest.errorCode);
            } catch (RemoteException e) {
                PointingAppController.logd("EVENT_RECEIVE_DATAGRAM_STATE_CHANGED RemoteException: " + e);
                list.add(iSatelliteTransmissionUpdateCallback.asBinder());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleMessage$5(IBinder iBinder) {
            this.mListeners.remove(iBinder);
        }
    }

    public void registerForSatelliteTransmissionUpdates(int i, ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback) {
        SatelliteTransmissionUpdateHandler satelliteTransmissionUpdateHandler = this.mSatelliteTransmissionUpdateHandlers.get(Integer.valueOf(i));
        if (satelliteTransmissionUpdateHandler != null) {
            satelliteTransmissionUpdateHandler.addListener(iSatelliteTransmissionUpdateCallback);
            return;
        }
        SatelliteTransmissionUpdateHandler satelliteTransmissionUpdateHandler2 = new SatelliteTransmissionUpdateHandler(Looper.getMainLooper());
        satelliteTransmissionUpdateHandler2.addListener(iSatelliteTransmissionUpdateCallback);
        this.mSatelliteTransmissionUpdateHandlers.put(Integer.valueOf(i), satelliteTransmissionUpdateHandler2);
        SatelliteModemInterface.getInstance().registerForSatellitePositionInfoChanged(satelliteTransmissionUpdateHandler2, 1, null);
        SatelliteModemInterface.getInstance().registerForDatagramTransferStateChanged(satelliteTransmissionUpdateHandler2, 4, null);
    }

    public void unregisterForSatelliteTransmissionUpdates(int i, Consumer<Integer> consumer, ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback) {
        SatelliteTransmissionUpdateHandler satelliteTransmissionUpdateHandler = this.mSatelliteTransmissionUpdateHandlers.get(Integer.valueOf(i));
        if (satelliteTransmissionUpdateHandler != null) {
            satelliteTransmissionUpdateHandler.removeListener(iSatelliteTransmissionUpdateCallback);
            if (satelliteTransmissionUpdateHandler.hasListeners()) {
                consumer.accept(0);
                return;
            }
            this.mSatelliteTransmissionUpdateHandlers.remove(Integer.valueOf(i));
            SatelliteModemInterface satelliteModemInterface = SatelliteModemInterface.getInstance();
            satelliteModemInterface.unregisterForSatellitePositionInfoChanged(satelliteTransmissionUpdateHandler);
            satelliteModemInterface.unregisterForDatagramTransferStateChanged(satelliteTransmissionUpdateHandler);
        }
    }

    public void startSatelliteTransmissionUpdates(@NonNull Message message) {
        if (this.mStartedSatelliteTransmissionUpdates) {
            plogd("startSatelliteTransmissionUpdates: already started");
            AsyncResult.forMessage(message, (Object) null, new SatelliteManager.SatelliteException(0));
            message.sendToTarget();
        } else {
            SatelliteModemInterface.getInstance().startSendingSatellitePointingInfo(message);
            this.mStartedSatelliteTransmissionUpdates = true;
        }
    }

    public void stopSatelliteTransmissionUpdates(@NonNull Message message) {
        setStartedSatelliteTransmissionUpdates(false);
        SatelliteModemInterface.getInstance().stopSendingSatellitePointingInfo(message);
    }

    public void startPointingUI(boolean z, boolean z2, boolean z3) {
        Intent launchIntentForPackage;
        String pointingUiPackageName = getPointingUiPackageName();
        if (TextUtils.isEmpty(pointingUiPackageName)) {
            plogd("startPointingUI: config_pointing_ui_package is not set. Ignore the request");
            return;
        }
        String pointingUiClassName = getPointingUiClassName();
        if (!TextUtils.isEmpty(pointingUiClassName)) {
            launchIntentForPackage = new Intent().setComponent(new ComponentName(pointingUiPackageName, pointingUiClassName)).setFlags(268435456);
        } else {
            launchIntentForPackage = this.mContext.getPackageManager().getLaunchIntentForPackage(pointingUiPackageName);
        }
        if (launchIntentForPackage == null) {
            ploge("startPointingUI: launchIntent is null");
            return;
        }
        plogd("startPointingUI: needFullScreenPointingUI: " + z + ", isDemoMode: " + z2 + ", isEmergency: " + z3);
        launchIntentForPackage.putExtra("needFullScreen", z);
        launchIntentForPackage.putExtra("isDemoMode", z2);
        launchIntentForPackage.putExtra("isEmergency", z3);
        try {
            if (!this.mListenerForPointingUIRegistered) {
                this.mActivityManager.addOnUidImportanceListener(this.mUidImportanceListener, 1000);
                this.mListenerForPointingUIRegistered = true;
            }
            this.mLastNeedFullScreenPointingUI = z;
            this.mLastIsDemoMode = z2;
            this.mLastIsEmergency = z3;
            this.mContext.startActivity(launchIntentForPackage);
        } catch (ActivityNotFoundException e) {
            ploge("startPointingUI: Pointing UI app activity is not found, ex=" + e);
        }
    }

    public void removeListenerForPointingUI() {
        if (this.mListenerForPointingUIRegistered) {
            this.mActivityManager.removeOnUidImportanceListener(this.mUidImportanceListener);
            this.mListenerForPointingUIRegistered = false;
        }
    }

    public void updateSendDatagramTransferState(int i, int i2, int i3, int i4, int i5) {
        DatagramTransferStateHandlerRequest datagramTransferStateHandlerRequest = new DatagramTransferStateHandlerRequest(i2, i3, i4, i5);
        SatelliteTransmissionUpdateHandler satelliteTransmissionUpdateHandler = this.mSatelliteTransmissionUpdateHandlers.get(Integer.valueOf(i));
        if (satelliteTransmissionUpdateHandler != null) {
            satelliteTransmissionUpdateHandler.obtainMessage(2, datagramTransferStateHandlerRequest).sendToTarget();
            return;
        }
        ploge("SatelliteTransmissionUpdateHandler not found for subId: " + i);
    }

    public void updateReceiveDatagramTransferState(int i, int i2, int i3, int i4) {
        DatagramTransferStateHandlerRequest datagramTransferStateHandlerRequest = new DatagramTransferStateHandlerRequest(0, i2, i3, i4);
        SatelliteTransmissionUpdateHandler satelliteTransmissionUpdateHandler = this.mSatelliteTransmissionUpdateHandlers.get(Integer.valueOf(i));
        if (satelliteTransmissionUpdateHandler != null) {
            satelliteTransmissionUpdateHandler.obtainMessage(3, datagramTransferStateHandlerRequest).sendToTarget();
            return;
        }
        ploge(" SatelliteTransmissionUpdateHandler not found for subId: " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setSatellitePointingUiClassName(@Nullable String str, @Nullable String str2) {
        if (!isMockModemAllowed()) {
            ploge("setSatellitePointingUiClassName: modifying satellite pointing UI package and class name is not allowed");
            return false;
        }
        plogd("setSatellitePointingUiClassName: config_pointing_ui_package is updated, new packageName=" + str + ", config_pointing_ui_class new className=" + str2);
        if (str == null || str.equals("null")) {
            this.mPointingUiPackageName = PhoneConfigurationManager.SSSS;
            this.mPointingUiClassName = PhoneConfigurationManager.SSSS;
            return true;
        }
        this.mPointingUiPackageName = str;
        if (str2 == null || str2.equals("null")) {
            this.mPointingUiClassName = PhoneConfigurationManager.SSSS;
            return true;
        }
        this.mPointingUiClassName = str2;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public String getPointingUiPackageName() {
        if (!TextUtils.isEmpty(this.mPointingUiPackageName)) {
            return this.mPointingUiPackageName;
        }
        return TextUtils.emptyIfNull(this.mContext.getResources().getString(R.string.display_manager_overlay_display_secure_suffix));
    }

    @NonNull
    private String getPointingUiClassName() {
        if (!TextUtils.isEmpty(this.mPointingUiClassName)) {
            return this.mPointingUiClassName;
        }
        return TextUtils.emptyIfNull(this.mContext.getResources().getString(R.string.display_manager_overlay_display_name));
    }

    private boolean isMockModemAllowed() {
        return DEBUG || SystemProperties.getBoolean("persist.radio.allow_mock_modem", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logd(@NonNull String str) {
        Rlog.d("PointingAppController", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loge(@NonNull String str) {
        Rlog.e("PointingAppController", str);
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
        Rlog.d("PointingAppController", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.debug("PointingAppController", str);
        }
    }

    private void ploge(@NonNull String str) {
        Rlog.e("PointingAppController", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.error("PointingAppController", str);
        }
    }
}
