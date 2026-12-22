package com.android.internal.telephony;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.radio.V1_0.IRadio;
import android.hardware.radio.V1_0.RadioResponseInfo;
import android.hardware.radio.data.IRadioData;
import android.hardware.radio.ims.IRadioIms;
import android.hardware.radio.ims.ImsRegistration;
import android.hardware.radio.messaging.IRadioMessaging;
import android.hardware.radio.modem.IRadioModem;
import android.hardware.radio.modem.ImeiInfo;
import android.hardware.radio.network.IRadioNetwork;
import android.hardware.radio.sim.IRadioSim;
import android.hardware.radio.voice.IRadioVoice;
import android.internal.telephony.sysprop.TelephonyProperties;
import android.net.KeepalivePacketData;
import android.net.LinkProperties;
import android.os.AsyncResult;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.IHwBinder;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.os.WorkSource;
import android.provider.Settings;
import android.telephony.AccessNetworkConstants;
import android.telephony.BarringInfo;
import android.telephony.CarrierRestrictionRules;
import android.telephony.ClientRequestStats;
import android.telephony.ImsiEncryptionInfo;
import android.telephony.ModemActivityInfo;
import android.telephony.NeighboringCellInfo;
import android.telephony.NetworkScanRequest;
import android.telephony.RadioAccessFamily;
import android.telephony.RadioAccessSpecifier;
import android.telephony.SignalThresholdInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyHistogram;
import android.telephony.TelephonyManager;
import android.telephony.data.DataProfile;
import android.telephony.data.NetworkSliceInfo;
import android.telephony.data.TrafficDescriptor;
import android.telephony.emergency.EmergencyNumber;
import android.telephony.gsm.SmsMessage;
import android.telephony.ims.feature.ConnectionFailureInfo;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.SMSDispatcher;
import com.android.internal.telephony.cat.BerTlv;
import com.android.internal.telephony.cdma.CdmaInformationRecords;
import com.android.internal.telephony.cdma.CdmaSmsBroadcastConfigInfo;
import com.android.internal.telephony.emergency.EmergencyConstants;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.gsm.SmsBroadcastConfigInfo;
import com.android.internal.telephony.imsphone.ImsCallInfo;
import com.android.internal.telephony.imsphone.ImsRttTextHandler;
import com.android.internal.telephony.metrics.ModemRestartStats;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.internal.telephony.nano.TelephonyProto;
import com.android.internal.telephony.uicc.IccCardApplicationStatus;
import com.android.internal.telephony.uicc.IccUtils;
import com.android.internal.telephony.uicc.SimPhonebookRecord;
import com.android.internal.telephony.util.NetworkStackConstants;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.internal.util.FunctionalUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class RIL extends BaseCommands implements CommandsInterface {
    public static final int FOR_ACK_WAKELOCK = 1;
    public static final int FOR_WAKELOCK = 0;
    public static final int INVALID_WAKELOCK = -1;
    protected static final int IRADIO_GET_SERVICE_DELAY_MILLIS = 1000;
    public static final int MAX_SERVICE_IDX = 7;
    public static final int MIN_SERVICE_IDX = 0;

    @VisibleForTesting
    public final PowerManager.WakeLock mAckWakeLock;
    final int mAckWakeLockTimeout;
    volatile int mAckWlSequenceNum;
    private WorkSource mActiveWakelockWorkSource;
    private final ClientWakelockTracker mClientWakelockTracker;
    private final ConcurrentHashMap<Integer, HalVersion> mCompatOverrides;
    private DataIndication mDataIndication;
    private DataResponse mDataResponse;
    private final SparseArray<BinderServiceDeathRecipient> mDeathRecipients;
    private final SparseArray<Set<Integer>> mDisabledRadioServices;

    @NonNull
    private final FeatureFlags mFeatureFlags;
    private final Map<Integer, HalVersion> mHalVersion;
    private ImsIndication mImsIndication;
    private ImsResponse mImsResponse;
    private boolean mIsCellularSupported;
    boolean mIsRadioProxyInitialized;
    Boolean mIsRadioVersion20Cached;
    Object[] mLastNITZTimeInfo;
    int mLastRadioPowerResult;
    private MessagingIndication mMessagingIndication;
    private MessagingResponse mMessagingResponse;
    private TelephonyMetrics mMetrics;
    private MockModem mMockModem;
    private ModemIndication mModemIndication;
    private ModemResponse mModemResponse;
    private NetworkIndication mNetworkIndication;
    private NetworkResponse mNetworkResponse;
    protected IOplusRIL mOplusRILImpl;
    final Integer mPhoneId;
    private WorkSource mRILDefaultWorkSource;
    private RadioBugDetector mRadioBugDetector;
    private RadioIndication mRadioIndication;
    private volatile IRadio mRadioProxy;
    private final RadioProxyDeathRecipient mRadioProxyDeathRecipient;
    private RadioResponse mRadioResponse;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    SparseArray<RILRequest> mRequestList;
    final RilHandler mRilHandler;
    private final SparseArray<AtomicLong> mServiceCookies;
    private SparseArray<RadioServiceProxy> mServiceProxies;
    private SimIndication mSimIndication;
    private SimResponse mSimResponse;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    AtomicBoolean mTestingEmergencyCall;
    private VoiceIndication mVoiceIndication;
    private VoiceResponse mVoiceResponse;

    @UnsupportedAppUsage
    @VisibleForTesting
    public final PowerManager.WakeLock mWakeLock;
    int mWakeLockCount;
    final int mWakeLockTimeout;
    volatile int mWlSequenceNum;
    public static final HalVersion RADIO_HAL_VERSION_UNSUPPORTED = HalVersion.UNSUPPORTED;
    public static final HalVersion RADIO_HAL_VERSION_UNKNOWN = HalVersion.UNKNOWN;
    public static final HalVersion RADIO_HAL_VERSION_1_1 = new HalVersion(1, 1);
    public static final HalVersion RADIO_HAL_VERSION_1_2 = new HalVersion(1, 2);
    public static final HalVersion RADIO_HAL_VERSION_1_3 = new HalVersion(1, 3);
    public static final HalVersion RADIO_HAL_VERSION_1_4 = new HalVersion(1, 4);
    public static final HalVersion RADIO_HAL_VERSION_1_5 = new HalVersion(1, 5);
    public static final HalVersion RADIO_HAL_VERSION_1_6 = new HalVersion(1, 6);
    public static final HalVersion RADIO_HAL_VERSION_2_0 = new HalVersion(2, 0);
    public static final HalVersion RADIO_HAL_VERSION_2_1 = new HalVersion(2, 1);
    public static final HalVersion RADIO_HAL_VERSION_2_2 = new HalVersion(2, 2);
    static SparseArray<TelephonyHistogram> sRilTimeHistograms = new SparseArray<>();
    static final String[] HIDL_SERVICE_NAME = {"slot1", "slot2", "slot3"};
    private static final Map<String, Integer> FEATURES_TO_SERVICES = Map.ofEntries(Map.entry("android.hardware.telephony.calling", 6), Map.entry("android.hardware.telephony.data", 1), Map.entry("android.hardware.telephony.messaging", 2), Map.entry("android.hardware.telephony.ims", 7));

    protected boolean isGetHidlServiceSync() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isLogOrTrace() {
        return true;
    }

    public static List<TelephonyHistogram> getTelephonyRILTimingHistograms() {
        ArrayList arrayList;
        synchronized (sRilTimeHistograms) {
            try {
                arrayList = new ArrayList(sRilTimeHistograms.size());
                for (int i = 0; i < sRilTimeHistograms.size(); i++) {
                    arrayList.add(new TelephonyHistogram(sRilTimeHistograms.valueAt(i)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class RilHandler extends Handler {
        public RilHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 2) {
                synchronized (RIL.this.mRequestList) {
                    try {
                        if (message.arg1 == RIL.this.mWlSequenceNum && RIL.this.clearWakeLock(0)) {
                            if (RIL.this.mRadioBugDetector != null) {
                                RIL.this.mRadioBugDetector.processWakelockTimeout();
                            }
                            int size = RIL.this.mRequestList.size();
                            RIL.this.riljLog("WAKE_LOCK_TIMEOUT mRequestList=" + size);
                            for (int i2 = 0; i2 < size; i2++) {
                                RILRequest valueAt = RIL.this.mRequestList.valueAt(i2);
                                RIL.this.riljLog(i2 + ": [" + valueAt.mSerial + "] " + RILUtils.requestToString(valueAt.mRequest));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            if (i == 4) {
                if (message.arg1 == RIL.this.mAckWlSequenceNum) {
                    RIL.this.clearWakeLock(1);
                    return;
                }
                return;
            }
            if (i == 5) {
                RILRequest findAndRemoveRequestFromList = RIL.this.findAndRemoveRequestFromList(((Integer) message.obj).intValue());
                if (findAndRemoveRequestFromList == null) {
                    return;
                }
                if (findAndRemoveRequestFromList.mResult != null) {
                    AsyncResult.forMessage(findAndRemoveRequestFromList.mResult, RIL.getResponseForTimedOutRILRequest(findAndRemoveRequestFromList), (Throwable) null);
                    findAndRemoveRequestFromList.mResult.sendToTarget();
                    RIL.this.mMetrics.writeOnRilTimeoutResponse(RIL.this.mPhoneId.intValue(), findAndRemoveRequestFromList.mSerial, findAndRemoveRequestFromList.mRequest);
                }
                RIL.this.decrementWakeLock(findAndRemoveRequestFromList);
                findAndRemoveRequestFromList.release();
                return;
            }
            if (i == 6) {
                int i3 = message.arg1;
                RIL.this.riljLog("handleMessage: EVENT_RADIO_PROXY_DEAD cookie = " + message.obj + ", service = " + RIL.serviceToString(i3) + ", service cookie = " + RIL.this.mServiceCookies.get(i3));
                if (((Long) message.obj).longValue() == ((AtomicLong) RIL.this.mServiceCookies.get(i3)).get()) {
                    RIL ril = RIL.this;
                    ril.mIsRadioProxyInitialized = false;
                    ril.resetProxyAndRequestList(i3);
                    return;
                }
                return;
            }
            if (i != 7) {
                return;
            }
            int i4 = message.arg1;
            long longValue = ((Long) message.obj).longValue();
            if (!RIL.this.mFeatureFlags.combineRilDeathHandle()) {
                RIL.this.riljLog("handleMessage: EVENT_AIDL_PROXY_DEAD cookie = " + longValue + ", service = " + RIL.serviceToString(i4) + ", cookie = " + RIL.this.mServiceCookies.get(i4));
                if (longValue == ((AtomicLong) RIL.this.mServiceCookies.get(i4)).get()) {
                    RIL ril2 = RIL.this;
                    ril2.mIsRadioProxyInitialized = false;
                    ril2.resetProxyAndRequestList(i4);
                    return;
                }
                return;
            }
            if (longValue == ((AtomicLong) RIL.this.mServiceCookies.get(i4)).get()) {
                RIL.this.riljLog("handleMessage: EVENT_AIDL_PROXY_DEAD cookie = " + longValue + ", service = " + RIL.serviceToString(i4) + ", cookie = " + RIL.this.mServiceCookies.get(i4));
                RIL ril3 = RIL.this;
                ril3.mIsRadioProxyInitialized = false;
                ril3.resetProxyAndRequestList(i4);
                RIL.this.mRilHandler.removeMessages(7);
                return;
            }
            RIL.this.riljLog("Ignore stale EVENT_AIDL_PROXY_DEAD for service " + RIL.serviceToString(i4));
        }
    }

    @VisibleForTesting
    public RadioBugDetector getRadioBugDetector() {
        if (this.mRadioBugDetector == null) {
            this.mRadioBugDetector = new RadioBugDetector(this.mContext, this.mPhoneId.intValue());
        }
        return this.mRadioBugDetector;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public static Object getResponseForTimedOutRILRequest(RILRequest rILRequest) {
        if (rILRequest != null && rILRequest.mRequest == 135) {
            return new ModemActivityInfo(0L, 0, 0, new int[ModemActivityInfo.getNumTxPowerLevels()], 0);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class RadioProxyDeathRecipient implements IHwBinder.DeathRecipient {
        RadioProxyDeathRecipient() {
        }

        public void serviceDied(long j) {
            RIL.this.riljLog("serviceDied");
            RIL.this.mRilHandler.removeMessages(6);
            RilHandler rilHandler = RIL.this.mRilHandler;
            rilHandler.sendMessageDelayed(rilHandler.obtainMessage(6, 0, 0, Long.valueOf(j)), 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class BinderServiceDeathRecipient implements IBinder.DeathRecipient {
        private IBinder mBinder;
        private long mLinkedFlags = 0;
        private final int mService;

        BinderServiceDeathRecipient(int i) {
            this.mService = i;
        }

        public void linkToDeath(IBinder iBinder) throws RemoteException {
            if (iBinder != null) {
                RIL.this.riljLog("Linked to death for service " + RIL.serviceToString(this.mService));
                this.mBinder = iBinder;
                long incrementAndGet = ((AtomicLong) RIL.this.mServiceCookies.get(this.mService)).incrementAndGet();
                this.mLinkedFlags = incrementAndGet;
                this.mBinder.linkToDeath(this, (int) incrementAndGet);
                return;
            }
            RIL.this.riljLoge("Unable to link to death for service " + RIL.serviceToString(this.mService));
        }

        public synchronized void unlinkToDeath() {
            IBinder iBinder = this.mBinder;
            if (iBinder != null) {
                iBinder.unlinkToDeath(this, (int) this.mLinkedFlags);
                this.mBinder = null;
                this.mLinkedFlags = 0L;
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            RIL.this.riljLog("Service " + RIL.serviceToString(this.mService) + " has died.");
            if (RIL.this.mFeatureFlags.combineRilDeathHandle()) {
                RilHandler rilHandler = RIL.this.mRilHandler;
                rilHandler.sendMessageAtFrontOfQueue(rilHandler.obtainMessage(7, this.mService, 0, Long.valueOf(this.mLinkedFlags)));
            } else {
                RilHandler rilHandler2 = RIL.this.mRilHandler;
                rilHandler2.sendMessage(rilHandler2.obtainMessage(7, this.mService, 0, Long.valueOf(this.mLinkedFlags)));
            }
            unlinkToDeath();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void resetProxyAndRequestList(int i) {
        try {
            if (i == 0) {
                this.mRadioProxy = null;
                this.mServiceCookies.get(i).incrementAndGet();
            } else if (this.mFeatureFlags.combineRilDeathHandle()) {
                for (int i2 = 0; i2 <= 7; i2++) {
                    if (i2 != 0) {
                        if (this.mServiceProxies.get(i2) == null) {
                            riljLoge("Null service proxy for service " + serviceToString(i2));
                        } else {
                            this.mServiceProxies.get(i2).clear();
                            this.mServiceCookies.get(i2).incrementAndGet();
                        }
                    }
                }
            } else {
                this.mServiceProxies.get(i).clear();
                this.mServiceCookies.get(i).incrementAndGet();
            }
            if (!this.mIsRadioProxyInitialized) {
                setRadioState(2, true);
                RILRequest.resetSerial();
                clearRequestList(1, false);
            }
            if (i == 0) {
                getRadioProxy();
            } else if (this.mFeatureFlags.combineRilDeathHandle()) {
                for (int i3 = 0; i3 <= 7; i3++) {
                    if (i3 != 0) {
                        if (this.mServiceProxies.get(i3) == null) {
                            riljLoge("Null service proxy for service " + serviceToString(i3));
                        } else {
                            getRadioServiceProxy(i3);
                        }
                    }
                }
            } else {
                getRadioServiceProxy(i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public boolean setModemService(String str) {
        boolean z;
        IBinder serviceBinder;
        if (str != null) {
            riljLog("Binding to MockModemService");
            this.mMockModem = null;
            this.mMockModem = new MockModem(this.mContext, str, this.mPhoneId.intValue());
            if (this.mRadioProxy != null) {
                riljLog("Disable HIDL service");
                this.mDisabledRadioServices.get(0).add(this.mPhoneId);
            }
            this.mMockModem.bindAllMockModemService();
            int i = 0;
            while (true) {
                if (i > 7) {
                    z = true;
                    break;
                }
                if (i != 0) {
                    int i2 = 0;
                    do {
                        serviceBinder = this.mMockModem.getServiceBinder(i);
                        i2++;
                        if (serviceBinder == null) {
                            riljLog("Retry(" + i2 + ") Service " + serviceToString(i));
                            try {
                                Thread.sleep(300L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        if (serviceBinder != null) {
                            break;
                        }
                    } while (i2 < 10);
                    if (serviceBinder == null) {
                        riljLoge("Service " + serviceToString(i) + " bind fail");
                        z = false;
                        break;
                    }
                }
                i++;
            }
            if (z) {
                this.mIsRadioProxyInitialized = false;
                if (this.mFeatureFlags.combineRilDeathHandle()) {
                    resetProxyAndRequestList(0);
                    resetProxyAndRequestList(1);
                } else {
                    for (int i3 = 0; i3 <= 7; i3++) {
                        resetProxyAndRequestList(i3);
                    }
                }
            }
        } else {
            z = true;
        }
        if (str == null || !z) {
            if (z) {
                riljLog("Unbinding to MockModemService");
            }
            if (this.mDisabledRadioServices.get(0).contains(this.mPhoneId)) {
                this.mDisabledRadioServices.get(0).clear();
            }
            if (this.mMockModem != null) {
                this.mMockModem = null;
                for (int i4 = 0; i4 <= 7; i4++) {
                    if (i4 == 0) {
                        if (isRadioVersion2_0()) {
                            this.mHalVersion.put(Integer.valueOf(i4), RADIO_HAL_VERSION_2_0);
                        } else {
                            this.mHalVersion.put(Integer.valueOf(i4), RADIO_HAL_VERSION_UNKNOWN);
                        }
                    } else if (isRadioServiceSupported(i4)) {
                        this.mHalVersion.put(Integer.valueOf(i4), RADIO_HAL_VERSION_UNKNOWN);
                    } else {
                        this.mHalVersion.put(Integer.valueOf(i4), RADIO_HAL_VERSION_UNSUPPORTED);
                    }
                    if (!this.mFeatureFlags.combineRilDeathHandle()) {
                        resetProxyAndRequestList(i4);
                    }
                }
                if (this.mFeatureFlags.combineRilDeathHandle()) {
                    resetProxyAndRequestList(0);
                    resetProxyAndRequestList(1);
                }
            }
        }
        return z;
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public String getModemService() {
        MockModem mockModem = this.mMockModem;
        if (mockModem != null) {
            return mockModem.getServiceName();
        }
        return "default";
    }

    @VisibleForTesting
    public void setCompatVersion(int i, @NonNull HalVersion halVersion) {
        HalVersion compatVersion = getCompatVersion(i);
        if (compatVersion != null && halVersion.greaterOrEqual(compatVersion)) {
            riljLoge("setCompatVersion with equal or greater one, ignored, halVersion=" + halVersion + ", oldVersion=" + compatVersion);
            return;
        }
        this.mCompatOverrides.put(Integer.valueOf(i), halVersion);
    }

    @VisibleForTesting
    @Nullable
    public HalVersion getCompatVersion(int i) {
        return this.mCompatOverrides.getOrDefault(Integer.valueOf(i), null);
    }

    @VisibleForTesting
    public synchronized IRadio getRadioProxy() {
        if (this.mHalVersion.containsKey(0) && this.mHalVersion.get(0).greaterOrEqual(RADIO_HAL_VERSION_2_0)) {
            return null;
        }
        if (!SubscriptionManager.isValidPhoneId(this.mPhoneId.intValue())) {
            return null;
        }
        if (!this.mIsCellularSupported) {
            return null;
        }
        if (this.mRadioProxy != null) {
            return this.mRadioProxy;
        }
        try {
        } catch (RemoteException e) {
            this.mRadioProxy = null;
            riljLoge("RadioProxy getService/setResponseFunctions: " + e);
        }
        if (this.mDisabledRadioServices.get(0).contains(this.mPhoneId)) {
            riljLoge("getRadioProxy: mRadioProxy for " + HIDL_SERVICE_NAME[this.mPhoneId.intValue()] + " is disabled");
            return null;
        }
        try {
            this.mRadioProxy = android.hardware.radio.V1_6.IRadio.getService(HIDL_SERVICE_NAME[this.mPhoneId.intValue()], true);
            this.mHalVersion.put(0, RADIO_HAL_VERSION_1_6);
        } catch (NoSuchElementException unused) {
        }
        if (this.mRadioProxy == null) {
            try {
                this.mRadioProxy = android.hardware.radio.V1_5.IRadio.getService(HIDL_SERVICE_NAME[this.mPhoneId.intValue()], true);
                this.mHalVersion.put(0, RADIO_HAL_VERSION_1_5);
            } catch (NoSuchElementException unused2) {
            }
        }
        if (this.mRadioProxy == null) {
            try {
                this.mRadioProxy = android.hardware.radio.V1_4.IRadio.getService(HIDL_SERVICE_NAME[this.mPhoneId.intValue()], true);
                this.mHalVersion.put(0, RADIO_HAL_VERSION_1_4);
            } catch (NoSuchElementException unused3) {
            }
        }
        if (this.mRadioProxy == null) {
            riljLoge("IRadio <1.4 is no longer supported.");
        }
        this.mRadioProxy = this.mOplusRILImpl.setVirtualRadio(this.mRadioProxy, this.mHalVersion);
        this.mOplusRILImpl.setResponseFunctions(this.mRadioResponse, this.mRadioIndication);
        if (this.mRadioProxy != null) {
            if (!this.mIsRadioProxyInitialized) {
                this.mIsRadioProxyInitialized = true;
                this.mRadioProxy.linkToDeath(this.mRadioProxyDeathRecipient, this.mServiceCookies.get(0).incrementAndGet());
                this.mRadioProxy.setResponseFunctions(this.mRadioResponse, this.mRadioIndication);
            }
            if (this.mRadioProxy == null) {
                riljLoge("getRadioProxy: mRadioProxy == null");
                if (!this.mDisabledRadioServices.get(0).contains(this.mPhoneId)) {
                    this.mRilHandler.removeMessages(6);
                    RilHandler rilHandler = this.mRilHandler;
                    rilHandler.sendMessageDelayed(rilHandler.obtainMessage(6, 0, 0, Long.valueOf(this.mServiceCookies.get(0).get())), 1000L);
                }
            }
            return this.mRadioProxy;
        }
        riljLoge("getRadioProxy: set mRadioProxy for " + HIDL_SERVICE_NAME[this.mPhoneId.intValue()] + " as disabled");
        return null;
    }

    @NonNull
    public <T extends RadioServiceProxy> T getRadioServiceProxy(Class<T> cls) {
        if (cls == RadioDataProxy.class) {
            return (T) getRadioServiceProxy(1);
        }
        if (cls == RadioMessagingProxy.class) {
            return (T) getRadioServiceProxy(2);
        }
        if (cls == RadioModemProxy.class) {
            return (T) getRadioServiceProxy(3);
        }
        if (cls == RadioNetworkProxy.class) {
            return (T) getRadioServiceProxy(4);
        }
        if (cls == RadioSimProxy.class) {
            return (T) getRadioServiceProxy(5);
        }
        if (cls == RadioVoiceProxy.class) {
            return (T) getRadioServiceProxy(6);
        }
        if (cls == RadioImsProxy.class) {
            return (T) getRadioServiceProxy(7);
        }
        riljLoge("getRadioServiceProxy: unrecognized " + cls);
        return null;
    }

    @NonNull
    @VisibleForTesting
    public synchronized RadioServiceProxy getRadioServiceProxy(int i) {
        IBinder serviceBinder;
        IBinder serviceBinder2;
        IBinder serviceBinder3;
        IBinder serviceBinder4;
        IBinder serviceBinder5;
        IBinder serviceBinder6;
        IBinder serviceBinder7;
        if (!SubscriptionManager.isValidPhoneId(this.mPhoneId.intValue())) {
            return this.mServiceProxies.get(i);
        }
        if (i >= 7 && !isRadioServiceSupported(i)) {
            if (i != 7) {
                riljLogw("getRadioServiceProxy: " + serviceToString(i) + " for " + HIDL_SERVICE_NAME[this.mPhoneId.intValue()] + " is not supported\n" + Log.getStackTraceString(new RuntimeException()));
            }
            return this.mServiceProxies.get(i);
        }
        if (!this.mIsCellularSupported) {
            return this.mServiceProxies.get(i);
        }
        RadioServiceProxy radioServiceProxy = this.mServiceProxies.get(i);
        if (!radioServiceProxy.isEmpty()) {
            return radioServiceProxy;
        }
        try {
        } catch (RemoteException e) {
            radioServiceProxy.clear();
            riljLoge("ServiceProxy getService/setResponseFunctions: " + e);
        }
        if (this.mMockModem == null && this.mDisabledRadioServices.get(i).contains(this.mPhoneId)) {
            riljLoge("getRadioServiceProxy: " + serviceToString(i) + " for " + HIDL_SERVICE_NAME[this.mPhoneId.intValue()] + " is disabled\n" + Log.getStackTraceString(new RuntimeException()));
            return null;
        }
        switch (i) {
            case 1:
                MockModem mockModem = this.mMockModem;
                if (mockModem == null) {
                    serviceBinder = ServiceManager.waitForDeclaredService(IRadioData.DESCRIPTOR + "/" + HIDL_SERVICE_NAME[this.mPhoneId.intValue()]);
                } else {
                    serviceBinder = mockModem.getServiceBinder(1);
                }
                if (serviceBinder != null) {
                    this.mHalVersion.put(Integer.valueOf(i), ((RadioDataProxy) radioServiceProxy).setAidl(this.mHalVersion.get(Integer.valueOf(i)), IRadioData.Stub.asInterface(serviceBinder)));
                    break;
                }
                break;
            case 2:
                MockModem mockModem2 = this.mMockModem;
                if (mockModem2 == null) {
                    serviceBinder2 = ServiceManager.waitForDeclaredService(IRadioMessaging.DESCRIPTOR + "/" + HIDL_SERVICE_NAME[this.mPhoneId.intValue()]);
                } else {
                    serviceBinder2 = mockModem2.getServiceBinder(2);
                }
                if (serviceBinder2 != null) {
                    this.mHalVersion.put(Integer.valueOf(i), ((RadioMessagingProxy) radioServiceProxy).setAidl(this.mHalVersion.get(Integer.valueOf(i)), IRadioMessaging.Stub.asInterface(serviceBinder2)));
                    break;
                }
                break;
            case 3:
                MockModem mockModem3 = this.mMockModem;
                if (mockModem3 == null) {
                    serviceBinder3 = ServiceManager.waitForDeclaredService(IRadioModem.DESCRIPTOR + "/" + HIDL_SERVICE_NAME[this.mPhoneId.intValue()]);
                } else {
                    serviceBinder3 = mockModem3.getServiceBinder(3);
                }
                if (serviceBinder3 != null) {
                    this.mHalVersion.put(Integer.valueOf(i), ((RadioModemProxy) radioServiceProxy).setAidl(this.mHalVersion.get(Integer.valueOf(i)), IRadioModem.Stub.asInterface(serviceBinder3)));
                    break;
                }
                break;
            case 4:
                MockModem mockModem4 = this.mMockModem;
                if (mockModem4 == null) {
                    serviceBinder4 = ServiceManager.waitForDeclaredService(IRadioNetwork.DESCRIPTOR + "/" + HIDL_SERVICE_NAME[this.mPhoneId.intValue()]);
                } else {
                    serviceBinder4 = mockModem4.getServiceBinder(4);
                }
                if (serviceBinder4 != null) {
                    this.mHalVersion.put(Integer.valueOf(i), ((RadioNetworkProxy) radioServiceProxy).setAidl(this.mHalVersion.get(Integer.valueOf(i)), IRadioNetwork.Stub.asInterface(serviceBinder4)));
                    break;
                }
                break;
            case 5:
                MockModem mockModem5 = this.mMockModem;
                if (mockModem5 == null) {
                    serviceBinder5 = ServiceManager.waitForDeclaredService(IRadioSim.DESCRIPTOR + "/" + HIDL_SERVICE_NAME[this.mPhoneId.intValue()]);
                } else {
                    serviceBinder5 = mockModem5.getServiceBinder(5);
                }
                if (serviceBinder5 != null) {
                    this.mHalVersion.put(Integer.valueOf(i), ((RadioSimProxy) radioServiceProxy).setAidl(this.mHalVersion.get(Integer.valueOf(i)), IRadioSim.Stub.asInterface(serviceBinder5)));
                    break;
                }
                break;
            case 6:
                MockModem mockModem6 = this.mMockModem;
                if (mockModem6 == null) {
                    serviceBinder6 = ServiceManager.waitForDeclaredService(IRadioVoice.DESCRIPTOR + "/" + HIDL_SERVICE_NAME[this.mPhoneId.intValue()]);
                } else {
                    serviceBinder6 = mockModem6.getServiceBinder(6);
                }
                if (serviceBinder6 != null) {
                    this.mHalVersion.put(Integer.valueOf(i), ((RadioVoiceProxy) radioServiceProxy).setAidl(this.mHalVersion.get(Integer.valueOf(i)), IRadioVoice.Stub.asInterface(serviceBinder6)));
                    break;
                }
                break;
            case 7:
                MockModem mockModem7 = this.mMockModem;
                if (mockModem7 == null) {
                    serviceBinder7 = ServiceManager.waitForDeclaredService(IRadioIms.DESCRIPTOR + "/" + HIDL_SERVICE_NAME[this.mPhoneId.intValue()]);
                } else {
                    serviceBinder7 = mockModem7.getServiceBinder(7);
                }
                if (serviceBinder7 != null) {
                    this.mHalVersion.put(Integer.valueOf(i), ((RadioImsProxy) radioServiceProxy).setAidl(this.mHalVersion.get(Integer.valueOf(i)), IRadioIms.Stub.asInterface(serviceBinder7)));
                    break;
                }
                break;
        }
        if (radioServiceProxy.isEmpty() && this.mHalVersion.get(Integer.valueOf(i)).less(RADIO_HAL_VERSION_2_0)) {
            try {
                this.mHalVersion.put(Integer.valueOf(i), RADIO_HAL_VERSION_1_6);
                radioServiceProxy.setHidl(this.mHalVersion.get(Integer.valueOf(i)), android.hardware.radio.V1_6.IRadio.getService(HIDL_SERVICE_NAME[this.mPhoneId.intValue()], true));
            } catch (NoSuchElementException unused) {
            }
        }
        if (radioServiceProxy.isEmpty() && this.mHalVersion.get(Integer.valueOf(i)).less(RADIO_HAL_VERSION_2_0)) {
            try {
                this.mHalVersion.put(Integer.valueOf(i), RADIO_HAL_VERSION_1_5);
                radioServiceProxy.setHidl(this.mHalVersion.get(Integer.valueOf(i)), android.hardware.radio.V1_5.IRadio.getService(HIDL_SERVICE_NAME[this.mPhoneId.intValue()], true));
            } catch (NoSuchElementException unused2) {
            }
        }
        if (radioServiceProxy.isEmpty() && this.mHalVersion.get(Integer.valueOf(i)).less(RADIO_HAL_VERSION_2_0)) {
            try {
                this.mHalVersion.put(Integer.valueOf(i), RADIO_HAL_VERSION_1_4);
                radioServiceProxy.setHidl(this.mHalVersion.get(Integer.valueOf(i)), android.hardware.radio.V1_4.IRadio.getService(HIDL_SERVICE_NAME[this.mPhoneId.intValue()], true));
            } catch (NoSuchElementException unused3) {
            }
        }
        if (radioServiceProxy.isEmpty() && this.mHalVersion.get(Integer.valueOf(i)).less(RADIO_HAL_VERSION_2_0)) {
            riljLoge("IRadio <1.4 is no longer supported.");
        }
        this.mOplusRILImpl.setVirtualServiceProxy(radioServiceProxy, i, this.mHalVersion);
        this.mOplusRILImpl.setResponseFunctions(this.mRadioResponse, this.mRadioIndication);
        if (!radioServiceProxy.isEmpty()) {
            if (radioServiceProxy.isAidl()) {
                switch (i) {
                    case 1:
                        this.mDeathRecipients.get(i).linkToDeath(((RadioDataProxy) radioServiceProxy).getAidl().asBinder());
                        ((RadioDataProxy) radioServiceProxy).getAidl().setResponseFunctions(this.mDataResponse, this.mDataIndication);
                        break;
                    case 2:
                        this.mDeathRecipients.get(i).linkToDeath(((RadioMessagingProxy) radioServiceProxy).getAidl().asBinder());
                        ((RadioMessagingProxy) radioServiceProxy).getAidl().setResponseFunctions(this.mMessagingResponse, this.mMessagingIndication);
                        break;
                    case 3:
                        this.mDeathRecipients.get(i).linkToDeath(((RadioModemProxy) radioServiceProxy).getAidl().asBinder());
                        ((RadioModemProxy) radioServiceProxy).getAidl().setResponseFunctions(this.mModemResponse, this.mModemIndication);
                        break;
                    case 4:
                        this.mDeathRecipients.get(i).linkToDeath(((RadioNetworkProxy) radioServiceProxy).getAidl().asBinder());
                        ((RadioNetworkProxy) radioServiceProxy).getAidl().setResponseFunctions(this.mNetworkResponse, this.mNetworkIndication);
                        break;
                    case 5:
                        this.mDeathRecipients.get(i).linkToDeath(((RadioSimProxy) radioServiceProxy).getAidl().asBinder());
                        ((RadioSimProxy) radioServiceProxy).getAidl().setResponseFunctions(this.mSimResponse, this.mSimIndication);
                        break;
                    case 6:
                        this.mDeathRecipients.get(i).linkToDeath(((RadioVoiceProxy) radioServiceProxy).getAidl().asBinder());
                        ((RadioVoiceProxy) radioServiceProxy).getAidl().setResponseFunctions(this.mVoiceResponse, this.mVoiceIndication);
                        break;
                    case 7:
                        this.mDeathRecipients.get(i).linkToDeath(((RadioImsProxy) radioServiceProxy).getAidl().asBinder());
                        ((RadioImsProxy) radioServiceProxy).getAidl().setResponseFunctions(this.mImsResponse, this.mImsIndication);
                        break;
                }
            } else {
                if (this.mHalVersion.get(Integer.valueOf(i)).greaterOrEqual(RADIO_HAL_VERSION_2_0)) {
                    throw new AssertionError("serviceProxy shouldn't be HIDL with HAL 2.0");
                }
                if (!this.mIsRadioProxyInitialized) {
                    this.mIsRadioProxyInitialized = true;
                    radioServiceProxy.getHidl().linkToDeath(this.mRadioProxyDeathRecipient, this.mServiceCookies.get(0).incrementAndGet());
                    radioServiceProxy.getHidl().setResponseFunctions(this.mRadioResponse, this.mRadioIndication);
                }
            }
        } else {
            riljLoge("getRadioServiceProxy: set " + serviceToString(i) + " for " + HIDL_SERVICE_NAME[this.mPhoneId.intValue()] + " as disabled\n" + Log.getStackTraceString(new RuntimeException()));
        }
        if (radioServiceProxy.isEmpty()) {
            riljLoge("getRadioServiceProxy: serviceProxy == null");
        }
        return radioServiceProxy;
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public synchronized void onSlotActiveStatusChange(boolean z) {
        int i = 0;
        try {
            this.mIsRadioProxyInitialized = false;
            if (!this.mFeatureFlags.combineRilDeathHandle()) {
                while (i <= 7) {
                    if (!z) {
                        resetProxyAndRequestList(i);
                    } else if (i == 0) {
                        getRadioProxy();
                    } else {
                        getRadioServiceProxy(i);
                    }
                    i++;
                }
            } else if (z) {
                while (i <= 7) {
                    if (i == 0) {
                        getRadioProxy();
                    } else {
                        getRadioServiceProxy(i);
                    }
                    i++;
                }
            } else {
                resetProxyAndRequestList(0);
                resetProxyAndRequestList(1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @UnsupportedAppUsage
    public RIL(Context context, int i, int i2, Integer num, @NonNull FeatureFlags featureFlags) {
        this(context, i, i2, num, null, featureFlags);
    }

    @VisibleForTesting
    public RIL(Context context, int i, int i2, Integer num, SparseArray<RadioServiceProxy> sparseArray, @NonNull FeatureFlags featureFlags) {
        super(context);
        this.mClientWakelockTracker = new ClientWakelockTracker();
        HashMap hashMap = new HashMap();
        this.mHalVersion = hashMap;
        this.mWlSequenceNum = 0;
        this.mAckWlSequenceNum = 0;
        this.mRequestList = new SparseArray<>();
        this.mLastRadioPowerResult = 0;
        this.mIsRadioProxyInitialized = false;
        this.mIsRadioVersion20Cached = null;
        this.mTestingEmergencyCall = new AtomicBoolean(false);
        this.mDisabledRadioServices = new SparseArray<>();
        this.mMetrics = TelephonyMetrics.getInstance();
        this.mRadioBugDetector = null;
        this.mRadioProxy = null;
        this.mServiceProxies = new SparseArray<>();
        this.mDeathRecipients = new SparseArray<>();
        this.mServiceCookies = new SparseArray<>();
        this.mCompatOverrides = new ConcurrentHashMap<>();
        this.mFeatureFlags = featureFlags;
        riljLog("RIL: init allowedNetworkTypes=" + i + " cdmaSubscription=" + i2 + ")");
        this.mContext = context;
        this.mCdmaSubscription = i2;
        this.mAllowedNetworkTypesBitmask = i;
        this.mPhoneType = 0;
        Integer valueOf = Integer.valueOf(num == null ? 0 : num.intValue());
        this.mPhoneId = valueOf;
        if (isRadioBugDetectionEnabled()) {
            this.mRadioBugDetector = new RadioBugDetector(context, valueOf.intValue());
        }
        try {
            if (isRadioVersion2_0()) {
                hashMap.put(0, RADIO_HAL_VERSION_2_0);
            } else {
                hashMap.put(0, RADIO_HAL_VERSION_UNKNOWN);
            }
        } catch (SecurityException e) {
            if (sparseArray == null) {
                throw e;
            }
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        this.mIsCellularSupported = !SystemProperties.getBoolean("ro.radio.noril", false) && (telephonyManager.isVoiceCapable() || telephonyManager.isSmsCapable() || telephonyManager.isDataCapable());
        this.mRadioResponse = new RadioResponse(this);
        this.mRadioIndication = new RadioIndication(this);
        this.mDataResponse = new DataResponse(this);
        this.mDataIndication = new DataIndication(this);
        this.mImsResponse = new ImsResponse(this);
        this.mImsIndication = new ImsIndication(this);
        this.mMessagingResponse = new MessagingResponse(this);
        this.mMessagingIndication = new MessagingIndication(this);
        this.mModemResponse = new ModemResponse(this);
        this.mModemIndication = new ModemIndication(this);
        this.mNetworkResponse = new NetworkResponse(this);
        this.mNetworkIndication = new NetworkIndication(this);
        this.mSimResponse = new SimResponse(this);
        this.mSimIndication = new SimIndication(this);
        this.mVoiceResponse = new VoiceResponse(this);
        this.mVoiceIndication = new VoiceIndication(this);
        this.mRilHandler = new RilHandler();
        this.mRadioProxyDeathRecipient = new RadioProxyDeathRecipient();
        for (int i3 = 0; i3 <= 7; i3++) {
            if (i3 != 0) {
                try {
                    if (isRadioServiceSupported(i3)) {
                        this.mHalVersion.put(Integer.valueOf(i3), RADIO_HAL_VERSION_UNKNOWN);
                    } else {
                        this.mHalVersion.put(Integer.valueOf(i3), RADIO_HAL_VERSION_UNSUPPORTED);
                    }
                } catch (SecurityException e2) {
                    if (sparseArray == null) {
                        throw e2;
                    }
                }
                this.mDeathRecipients.put(i3, new BinderServiceDeathRecipient(i3));
            }
            this.mDisabledRadioServices.put(i3, new HashSet());
            this.mServiceCookies.put(i3, new AtomicLong(0L));
        }
        if (sparseArray == null) {
            this.mServiceProxies.put(1, new RadioDataProxy());
            this.mServiceProxies.put(2, new RadioMessagingProxy());
            this.mServiceProxies.put(3, new RadioModemProxy());
            this.mServiceProxies.put(4, new RadioNetworkProxy());
            this.mServiceProxies.put(5, new RadioSimProxy());
            this.mServiceProxies.put(6, new RadioVoiceProxy());
            this.mServiceProxies.put(7, new RadioImsProxy());
        } else {
            this.mServiceProxies = sparseArray;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "*telephony-radio*");
        this.mWakeLock = newWakeLock;
        newWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, "RILJ_ACK_WL");
        this.mAckWakeLock = newWakeLock2;
        newWakeLock2.setReferenceCounted(false);
        this.mWakeLockTimeout = TelephonyProperties.wake_lock_timeout().orElse(Integer.valueOf(ServiceStateTracker.DEFAULT_GPRS_CHECK_PERIOD_MILLIS)).intValue();
        this.mAckWakeLockTimeout = TelephonyProperties.wake_lock_timeout().orElse(Integer.valueOf(ImsRttTextHandler.MAX_BUFFERING_DELAY_MILLIS)).intValue();
        this.mWakeLockCount = 0;
        this.mRILDefaultWorkSource = new WorkSource(context.getApplicationInfo().uid, context.getPackageName());
        this.mActiveWakelockWorkSource = new WorkSource();
        this.mOplusRILImpl = (IOplusRIL) OplusTelephonyFactory.getInstance().getFeature(IOplusRIL.DEFAULT, this.mContext, this.mPhoneId, this);
        TelephonyDevController.getInstance();
        if (sparseArray == null) {
            TelephonyDevController.registerRIL(this);
        }
        validateFeatureFlags();
        for (int i4 = 0; i4 <= 7; i4++) {
            if (isRadioVersion2_0() && !isRadioServiceSupported(i4)) {
                riljLog("Not initializing " + serviceToString(i4) + " (not supported)");
            } else {
                if (i4 == 0) {
                    getRadioProxy();
                } else if (sparseArray == null) {
                    getRadioServiceProxy(i4);
                }
                riljLog("HAL version of " + serviceToString(i4) + ": " + this.mHalVersion.get(Integer.valueOf(i4)));
            }
        }
    }

    private boolean isRadioVersion2_0() {
        Boolean bool = this.mIsRadioVersion20Cached;
        if (bool != null) {
            return bool.booleanValue();
        }
        for (int i = 1; i <= 7; i++) {
            if (isRadioServiceSupported(i)) {
                this.mIsRadioVersion20Cached = Boolean.TRUE;
                return true;
            }
        }
        this.mIsRadioVersion20Cached = Boolean.FALSE;
        return false;
    }

    private boolean isRadioServiceSupported(int i) {
        String str;
        if (i == 0) {
            return true;
        }
        switch (i) {
            case 1:
                str = IRadioData.DESCRIPTOR;
                break;
            case 2:
                str = IRadioMessaging.DESCRIPTOR;
                break;
            case 3:
                str = IRadioModem.DESCRIPTOR;
                break;
            case 4:
                str = IRadioNetwork.DESCRIPTOR;
                break;
            case 5:
                str = IRadioSim.DESCRIPTOR;
                break;
            case 6:
                str = IRadioVoice.DESCRIPTOR;
                break;
            case 7:
                str = IRadioIms.DESCRIPTOR;
                break;
            default:
                str = PhoneConfigurationManager.SSSS;
                break;
        }
        if (str.equals(PhoneConfigurationManager.SSSS)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('/');
        sb.append(HIDL_SERVICE_NAME[this.mPhoneId.intValue()]);
        return ServiceManager.isDeclared(sb.toString());
    }

    private void validateFeatureFlags() {
        PackageManager packageManager = this.mContext.getPackageManager();
        for (Map.Entry<String, Integer> entry : FEATURES_TO_SERVICES.entrySet()) {
            String key = entry.getKey();
            int intValue = entry.getValue().intValue();
            boolean hasSystemFeature = packageManager.hasSystemFeature(key);
            boolean isRadioServiceSupported = isRadioServiceSupported(intValue);
            if (hasSystemFeature && !isRadioServiceSupported) {
                riljLoge("Feature " + key + " is declared, but service " + serviceToString(intValue) + " is missing");
            }
            if (!hasSystemFeature && isRadioServiceSupported) {
                riljLoge("Service " + serviceToString(intValue) + " is available, but feature " + key + " is not declared");
            }
        }
    }

    private boolean isRadioBugDetectionEnabled() {
        return Settings.Global.getInt(this.mContext.getContentResolver(), "enable_radio_bug_detection", 1) != 0;
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void setOnNITZTime(Handler handler, int i, Object obj) {
        super.setOnNITZTime(handler, i, obj);
        if (this.mLastNITZTimeInfo != null) {
            this.mNITZTimeRegistrant.notifyRegistrant(new AsyncResult((Object) null, this.mLastNITZTimeInfo, (Throwable) null));
        }
    }

    private void addRequest(RILRequest rILRequest) {
        acquireWakeLock(rILRequest, 0);
        Trace.asyncTraceForTrackBegin(2097152L, "RIL", rILRequest.mSerial + "> " + RILUtils.requestToString(rILRequest.mRequest), rILRequest.mSerial);
        synchronized (this.mRequestList) {
            rILRequest.mStartTimeMs = SystemClock.elapsedRealtime();
            this.mRequestList.append(rILRequest.mSerial, rILRequest);
        }
    }

    private RILRequest obtainRequest(int i, Message message, WorkSource workSource) {
        RILRequest obtain = RILRequest.obtain(i, message, workSource);
        addRequest(obtain);
        return obtain;
    }

    private RILRequest obtainRequest(int i, Message message, WorkSource workSource, Object... objArr) {
        RILRequest obtain = RILRequest.obtain(i, message, workSource, objArr);
        addRequest(obtain);
        return obtain;
    }

    private void handleRadioProxyExceptionForRR(int i, String str, Exception exc) {
        riljLoge(str + ": " + exc);
        exc.printStackTrace();
        this.mIsRadioProxyInitialized = false;
        resetProxyAndRequestList(i);
    }

    private void radioServiceInvokeHelper(int i, RILRequest rILRequest, String str, FunctionalUtils.ThrowingRunnable throwingRunnable) {
        int i2 = rILRequest.mSerial;
        try {
            throwingRunnable.runOrThrow();
        } catch (RuntimeException e) {
            riljLoge(str + " RuntimeException: " + e);
            RILRequest processResponseInternal = processResponseInternal(i, i2, 39, 0);
            if (processResponseInternal != null) {
                processResponseDoneInternal(processResponseInternal, 39, 0, null);
            }
        } catch (Exception e2) {
            handleRadioProxyExceptionForRR(i, str, e2);
        }
    }

    private boolean canMakeRequest(String str, RadioServiceProxy radioServiceProxy, Message message, HalVersion halVersion) {
        int i;
        if (radioServiceProxy instanceof RadioDataProxy) {
            i = 1;
        } else if (radioServiceProxy instanceof RadioMessagingProxy) {
            i = 2;
        } else if (radioServiceProxy instanceof RadioModemProxy) {
            i = 3;
        } else if (radioServiceProxy instanceof RadioNetworkProxy) {
            i = 4;
        } else if (radioServiceProxy instanceof RadioSimProxy) {
            i = 5;
        } else if (radioServiceProxy instanceof RadioVoiceProxy) {
            i = 6;
        } else {
            i = radioServiceProxy instanceof RadioImsProxy ? 7 : 0;
        }
        if (radioServiceProxy == null || radioServiceProxy.isEmpty()) {
            riljLoge(String.format("Unable to complete %s because service %s is not available.", str, serviceToString(i)));
            if (message != null) {
                AsyncResult.forMessage(message, (Object) null, CommandException.fromRilErrno(1));
                message.sendToTarget();
            }
            return false;
        }
        if (!this.mHalVersion.get(Integer.valueOf(i)).less(halVersion)) {
            return true;
        }
        riljLoge(String.format("%s not supported on service %s < %s.", str, serviceToString(i), halVersion));
        if (message != null) {
            AsyncResult.forMessage(message, (Object) null, CommandException.fromRilErrno(6));
            message.sendToTarget();
        }
        return false;
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getIccCardStatus(Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("getIccCardStatus", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(1, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "getIccCardStatus", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda71
                public final void runOrThrow() {
                    RIL.lambda$getIccCardStatus$0(RadioSimProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getIccCardStatus$0(RadioSimProxy radioSimProxy, RILRequest rILRequest) throws Exception {
        radioSimProxy.getIccCardStatus(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplyIccPin(String str, Message message) {
        supplyIccPinForApp(str, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplyIccPinForApp(final String str, final String str2, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("supplyIccPinForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(2, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " aid = " + str2);
            radioServiceInvokeHelper(5, obtainRequest, "supplyIccPinForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda20
                public final void runOrThrow() {
                    RIL.lambda$supplyIccPinForApp$1(RadioSimProxy.this, obtainRequest, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$supplyIccPinForApp$1(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str, String str2) throws Exception {
        radioSimProxy.supplyIccPinForApp(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), RILUtils.convertNullToEmptyString(str2));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplyIccPuk(String str, String str2, Message message) {
        supplyIccPukForApp(str, str2, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplyIccPukForApp(String str, final String str2, final String str3, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("supplyIccPukForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(3, message, this.mRILDefaultWorkSource);
            final String convertNullToEmptyString = RILUtils.convertNullToEmptyString(str);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " isPukEmpty = " + convertNullToEmptyString.isEmpty() + " aid = " + str3);
            radioServiceInvokeHelper(5, obtainRequest, "supplyIccPukForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda127
                public final void runOrThrow() {
                    RIL.lambda$supplyIccPukForApp$2(RadioSimProxy.this, obtainRequest, convertNullToEmptyString, str2, str3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$supplyIccPukForApp$2(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str, String str2, String str3) throws Exception {
        radioSimProxy.supplyIccPukForApp(rILRequest.mSerial, str, RILUtils.convertNullToEmptyString(str2), RILUtils.convertNullToEmptyString(str3));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplyIccPin2(String str, Message message) {
        supplyIccPin2ForApp(str, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplyIccPin2ForApp(final String str, final String str2, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("supplyIccPin2ForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(4, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " aid = " + str2);
            radioServiceInvokeHelper(5, obtainRequest, "supplyIccPin2ForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda150
                public final void runOrThrow() {
                    RIL.lambda$supplyIccPin2ForApp$3(RadioSimProxy.this, obtainRequest, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$supplyIccPin2ForApp$3(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str, String str2) throws Exception {
        radioSimProxy.supplyIccPin2ForApp(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), RILUtils.convertNullToEmptyString(str2));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplyIccPuk2(String str, String str2, Message message) {
        supplyIccPuk2ForApp(str, str2, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplyIccPuk2ForApp(final String str, final String str2, final String str3, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("supplyIccPuk2ForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(5, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " aid = " + str3);
            radioServiceInvokeHelper(5, obtainRequest, "supplyIccPuk2ForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda172
                public final void runOrThrow() {
                    RIL.lambda$supplyIccPuk2ForApp$4(RadioSimProxy.this, obtainRequest, str, str2, str3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$supplyIccPuk2ForApp$4(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str, String str2, String str3) throws Exception {
        radioSimProxy.supplyIccPuk2ForApp(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), RILUtils.convertNullToEmptyString(str2), RILUtils.convertNullToEmptyString(str3));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void changeIccPin(String str, String str2, Message message) {
        changeIccPinForApp(str, str2, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void changeIccPinForApp(final String str, final String str2, final String str3, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("changeIccPinForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(6, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " oldPin = " + str + " newPin = " + str2 + " aid = " + str3);
            radioServiceInvokeHelper(5, obtainRequest, "changeIccPinForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda1
                public final void runOrThrow() {
                    RIL.lambda$changeIccPinForApp$5(RadioSimProxy.this, obtainRequest, str, str2, str3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$changeIccPinForApp$5(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str, String str2, String str3) throws Exception {
        radioSimProxy.changeIccPinForApp(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), RILUtils.convertNullToEmptyString(str2), RILUtils.convertNullToEmptyString(str3));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void changeIccPin2(String str, String str2, Message message) {
        changeIccPin2ForApp(str, str2, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void changeIccPin2ForApp(final String str, final String str2, final String str3, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("changeIccPin2ForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(7, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " oldPin = " + str + " newPin = " + str2 + " aid = " + str3);
            radioServiceInvokeHelper(5, obtainRequest, "changeIccPin2ForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda126
                public final void runOrThrow() {
                    RIL.lambda$changeIccPin2ForApp$6(RadioSimProxy.this, obtainRequest, str, str2, str3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$changeIccPin2ForApp$6(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str, String str2, String str3) throws Exception {
        radioSimProxy.changeIccPin2ForApp(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), RILUtils.convertNullToEmptyString(str2), RILUtils.convertNullToEmptyString(str3));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplyNetworkDepersonalization(final String str, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("supplyNetworkDepersonalization", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(8, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " netpin = " + str);
            radioServiceInvokeHelper(4, obtainRequest, "supplyNetworkDepersonalization", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda129
                public final void runOrThrow() {
                    RIL.lambda$supplyNetworkDepersonalization$7(RadioNetworkProxy.this, obtainRequest, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$supplyNetworkDepersonalization$7(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, String str) throws Exception {
        radioNetworkProxy.supplyNetworkDepersonalization(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void supplySimDepersonalization(final IccCardApplicationStatus.PersoSubState persoSubState, final String str, Message message) {
        HalVersion halVersion = this.mHalVersion.get(5);
        HalVersion halVersion2 = RADIO_HAL_VERSION_1_5;
        if (halVersion.less(halVersion2) && IccCardApplicationStatus.PersoSubState.PERSOSUBSTATE_SIM_NETWORK == persoSubState) {
            supplyNetworkDepersonalization(str, message);
            return;
        }
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("supplySimDepersonalization", radioSimProxy, message, halVersion2)) {
            final RILRequest obtainRequest = obtainRequest(CommandsInterface.GSM_SMS_FAIL_CAUSE_USIM_APP_TOOLKIT_BUSY, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " controlKey = " + str + " persoType" + persoSubState);
            radioServiceInvokeHelper(5, obtainRequest, "supplySimDepersonalization", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda164
                public final void runOrThrow() {
                    RIL.lambda$supplySimDepersonalization$8(RadioSimProxy.this, obtainRequest, persoSubState, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$supplySimDepersonalization$8(RadioSimProxy radioSimProxy, RILRequest rILRequest, IccCardApplicationStatus.PersoSubState persoSubState, String str) throws Exception {
        radioSimProxy.supplySimDepersonalization(rILRequest.mSerial, persoSubState, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getCurrentCalls(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("getCurrentCalls", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(9, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "getCurrentCalls", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda135
                public final void runOrThrow() {
                    RIL.lambda$getCurrentCalls$9(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCurrentCalls$9(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.getCurrentCalls(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void dial(String str, boolean z, EmergencyNumber emergencyNumber, boolean z2, int i, Message message) {
        dial(str, z, emergencyNumber, z2, i, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void enableModem(final boolean z, Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("enableModem", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(146, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enable = " + z);
            radioServiceInvokeHelper(3, obtainRequest, "enableModem", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda85
                public final void runOrThrow() {
                    RIL.lambda$enableModem$10(RadioModemProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$enableModem$10(RadioModemProxy radioModemProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioModemProxy.enableModem(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setSystemSelectionChannels(@NonNull final List<RadioAccessSpecifier> list, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setSystemSelectionChannels", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(210, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " setSystemSelectionChannels= " + list);
            radioServiceInvokeHelper(4, obtainRequest, "setSystemSelectionChannels", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda6
                public final void runOrThrow() {
                    RIL.lambda$setSystemSelectionChannels$11(RadioNetworkProxy.this, obtainRequest, list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSystemSelectionChannels$11(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, List list) throws Exception {
        radioNetworkProxy.setSystemSelectionChannels(rILRequest.mSerial, list);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getSystemSelectionChannels(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getSystemSelectionChannels", radioNetworkProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(219, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " getSystemSelectionChannels");
            radioServiceInvokeHelper(4, obtainRequest, "getSystemSelectionChannels", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda142
                public final void runOrThrow() {
                    RIL.lambda$getSystemSelectionChannels$12(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSystemSelectionChannels$12(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getSystemSelectionChannels(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getModemStatus(Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("getModemStatus", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(147, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(3, obtainRequest, "getModemStatus", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda74
                public final void runOrThrow() {
                    RIL.lambda$getModemStatus$13(RadioModemProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getModemStatus$13(RadioModemProxy radioModemProxy, RILRequest rILRequest) throws Exception {
        radioModemProxy.getModemStackStatus(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void dial(final String str, boolean z, EmergencyNumber emergencyNumber, boolean z2, final int i, final UUSInfo uUSInfo, Message message) {
        if (z && emergencyNumber != null) {
            emergencyDial(str, emergencyNumber, z2, i, uUSInfo, message);
            return;
        }
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("dial", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(10, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "dial", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda58
                public final void runOrThrow() {
                    RIL.lambda$dial$14(RadioVoiceProxy.this, obtainRequest, str, i, uUSInfo);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dial$14(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, String str, int i, UUSInfo uUSInfo) throws Exception {
        radioVoiceProxy.dial(rILRequest.mSerial, str, i, uUSInfo);
    }

    private void emergencyDial(final String str, final EmergencyNumber emergencyNumber, final boolean z, final int i, final UUSInfo uUSInfo, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("emergencyDial", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(205, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "emergencyDial", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda177
                public final void runOrThrow() {
                    RIL.lambda$emergencyDial$15(RadioVoiceProxy.this, obtainRequest, str, emergencyNumber, z, i, uUSInfo);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$emergencyDial$15(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, String str, EmergencyNumber emergencyNumber, boolean z, int i, UUSInfo uUSInfo) throws Exception {
        radioVoiceProxy.emergencyDial(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), emergencyNumber, z, i, uUSInfo);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getIMSI(Message message) {
        getIMSIForApp(null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getIMSIForApp(final String str, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("getIMSIForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(11, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " aid = " + str);
            radioServiceInvokeHelper(5, obtainRequest, "getIMSIForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda153
                public final void runOrThrow() {
                    RIL.lambda$getIMSIForApp$16(RadioSimProxy.this, obtainRequest, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getIMSIForApp$16(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str) throws Exception {
        radioSimProxy.getImsiForApp(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void hangupConnection(final int i, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("hangupConnection", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(12, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " gsmIndex = " + i);
            radioServiceInvokeHelper(6, obtainRequest, "hangupConnection", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda123
                public final void runOrThrow() {
                    RIL.lambda$hangupConnection$17(RadioVoiceProxy.this, obtainRequest, i);
                }
            });
            this.mOplusRILImpl.hangupConnection(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hangupConnection$17(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, int i) throws Exception {
        radioVoiceProxy.hangup(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void hangupWaitingOrBackground(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("hangupWaitingOrBackground", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(13, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "hangupWaitingOrBackground", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda38
                public final void runOrThrow() {
                    RIL.lambda$hangupWaitingOrBackground$18(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hangupWaitingOrBackground$18(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.hangupWaitingOrBackground(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void hangupForegroundResumeBackground(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("hangupForegroundResumeBackground", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(14, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "hangupForegroundResumeBackground", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda35
                public final void runOrThrow() {
                    RIL.lambda$hangupForegroundResumeBackground$19(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hangupForegroundResumeBackground$19(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.hangupForegroundResumeBackground(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void switchWaitingOrHoldingAndActive(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("switchWaitingOrHoldingAndActive", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(15, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "switchWaitingOrHoldingAndActive", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda9
                public final void runOrThrow() {
                    RIL.lambda$switchWaitingOrHoldingAndActive$20(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$switchWaitingOrHoldingAndActive$20(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.switchWaitingOrHoldingAndActive(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void conference(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("conference", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(16, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "conference", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda109
                public final void runOrThrow() {
                    RIL.lambda$conference$21(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$conference$21(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.conference(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void rejectCall(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("rejectCall", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(17, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "rejectCall", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda30
                public final void runOrThrow() {
                    RIL.lambda$rejectCall$22(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$rejectCall$22(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.rejectCall(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getLastCallFailCause(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("getLastCallFailCause", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(18, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "getLastCallFailCause", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda87
                public final void runOrThrow() {
                    RIL.lambda$getLastCallFailCause$23(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getLastCallFailCause$23(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.getLastCallFailCause(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getSignalStrength(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getSignalStrength", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(19, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "getSignalStrength", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda97
                public final void runOrThrow() {
                    RIL.lambda$getSignalStrength$24(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSignalStrength$24(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getSignalStrength(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getVoiceRegistrationState(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getVoiceRegistrationState", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(20, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            final HalVersion compatVersion = getCompatVersion(20);
            riljLog("getVoiceRegistrationState: overrideHalVersion=" + compatVersion);
            if (this.mOplusRILImpl.getVoiceRegistrationState(obtainRequest.mSerial)) {
                return;
            }
            radioServiceInvokeHelper(4, obtainRequest, "getVoiceRegistrationState", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda21
                public final void runOrThrow() {
                    RIL.lambda$getVoiceRegistrationState$25(RadioNetworkProxy.this, obtainRequest, compatVersion);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getVoiceRegistrationState$25(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, HalVersion halVersion) throws Exception {
        radioNetworkProxy.getVoiceRegistrationState(rILRequest.mSerial, halVersion);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getDataRegistrationState(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getDataRegistrationState", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(21, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            final HalVersion compatVersion = getCompatVersion(21);
            riljLog("getDataRegistrationState: overrideHalVersion=" + compatVersion);
            if (this.mOplusRILImpl.getDataRegistrationState(obtainRequest.mSerial)) {
                return;
            }
            radioServiceInvokeHelper(4, obtainRequest, "getDataRegistrationState", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda42
                public final void runOrThrow() {
                    RIL.lambda$getDataRegistrationState$26(RadioNetworkProxy.this, obtainRequest, compatVersion);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getDataRegistrationState$26(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, HalVersion halVersion) throws Exception {
        radioNetworkProxy.getDataRegistrationState(rILRequest.mSerial, halVersion);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getOperator(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getOperator", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(22, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            if (this.mOplusRILImpl.getOperator(obtainRequest.mSerial)) {
                return;
            }
            radioServiceInvokeHelper(4, obtainRequest, "getOperator", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda39
                public final void runOrThrow() {
                    RIL.lambda$getOperator$27(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getOperator$27(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getOperator(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    @UnsupportedAppUsage
    public void setRadioPower(final boolean z, final boolean z2, final boolean z3, Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("setRadioPower", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(23, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " on = " + z + " forEmergencyCall= " + z2 + " preferredForEmergencyCall=" + z3);
            radioServiceInvokeHelper(3, obtainRequest, "setRadioPower", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda116
                public final void runOrThrow() {
                    RIL.lambda$setRadioPower$28(RadioModemProxy.this, obtainRequest, z, z2, z3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setRadioPower$28(RadioModemProxy radioModemProxy, RILRequest rILRequest, boolean z, boolean z2, boolean z3) throws Exception {
        radioModemProxy.setRadioPower(rILRequest.mSerial, z, z2, z3);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendDtmf(final char c, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("sendDtmf", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(24, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "sendDtmf", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda149
                public final void runOrThrow() {
                    RIL.lambda$sendDtmf$29(RadioVoiceProxy.this, obtainRequest, c);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendDtmf$29(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, char c) throws Exception {
        radioVoiceProxy.sendDtmf(rILRequest.mSerial, c + PhoneConfigurationManager.SSSS);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendSMS(final String str, final String str2, final Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("sendSMS", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(25, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            if (this.mOplusRILImpl.sendSMS(str, str2, obtainRequest.mSerial)) {
                return;
            }
            radioServiceInvokeHelper(2, obtainRequest, "sendSMS", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda111
                public final void runOrThrow() {
                    RIL.this.lambda$sendSMS$30(radioMessagingProxy, obtainRequest, str, str2, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendSMS$30(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, String str, String str2, Message message) throws Exception {
        radioMessagingProxy.sendSms(rILRequest.mSerial, str, str2);
        this.mMetrics.writeRilSendSms(this.mPhoneId.intValue(), rILRequest.mSerial, 1, 1, getOutgoingSmsMessageId(message));
    }

    public static long getOutgoingSmsMessageId(Message message) {
        if (message == null) {
            return 0L;
        }
        Object obj = message.obj;
        if (obj instanceof SMSDispatcher.SmsTracker) {
            return ((SMSDispatcher.SmsTracker) obj).mMessageId;
        }
        return 0L;
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendSMSExpectMore(final String str, final String str2, final Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("sendSMSExpectMore", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(26, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            if (this.mOplusRILImpl.sendSMSExpectMore(str, str2, obtainRequest.mSerial)) {
                return;
            }
            radioServiceInvokeHelper(2, obtainRequest, "sendSMSExpectMore", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda101
                public final void runOrThrow() {
                    RIL.this.lambda$sendSMSExpectMore$31(radioMessagingProxy, obtainRequest, str, str2, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendSMSExpectMore$31(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, String str, String str2, Message message) throws Exception {
        radioMessagingProxy.sendSmsExpectMore(rILRequest.mSerial, str, str2);
        this.mMetrics.writeRilSendSms(this.mPhoneId.intValue(), rILRequest.mSerial, 1, 1, getOutgoingSmsMessageId(message));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setupDataCall(final int i, final DataProfile dataProfile, final boolean z, final int i2, final LinkProperties linkProperties, final int i3, final NetworkSliceInfo networkSliceInfo, final TrafficDescriptor trafficDescriptor, final boolean z2, Message message) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("setupDataCall", radioDataProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(27, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + ",reason=" + RILUtils.setupDataReasonToString(i2) + ",accessNetworkType=" + AccessNetworkConstants.AccessNetworkType.toString(i) + ",dataProfile=" + dataProfile + ",allowRoaming=" + z + ",linkProperties=" + linkProperties + ",pduSessionId=" + i3 + ",sliceInfo=" + networkSliceInfo + ",trafficDescriptor=" + trafficDescriptor + ",matchAllRuleAllowed=" + z2);
            radioServiceInvokeHelper(1, obtainRequest, "setupDataCall", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda19
                public final void runOrThrow() {
                    RIL.lambda$setupDataCall$32(RadioDataProxy.this, obtainRequest, i, dataProfile, z, i2, linkProperties, i3, networkSliceInfo, trafficDescriptor, z2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupDataCall$32(RadioDataProxy radioDataProxy, RILRequest rILRequest, int i, DataProfile dataProfile, boolean z, int i2, LinkProperties linkProperties, int i3, NetworkSliceInfo networkSliceInfo, TrafficDescriptor trafficDescriptor, boolean z2) throws Exception {
        radioDataProxy.setupDataCall(rILRequest.mSerial, i, dataProfile, z, i2, linkProperties, i3, networkSliceInfo, trafficDescriptor, z2);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void iccIO(int i, int i2, String str, int i3, int i4, int i5, String str2, String str3, Message message) {
        iccIOForApp(i, i2, str, i3, i4, i5, str2, str3, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void iccIOForApp(final int i, final int i2, final String str, final int i3, final int i4, final int i5, final String str2, final String str3, final String str4, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("iccIOForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(28, message, this.mRILDefaultWorkSource);
            if (TelephonyUtils.IS_DEBUGGABLE) {
                riljLog(obtainRequest.serialString() + "> iccIO: " + RILUtils.requestToString(obtainRequest.mRequest) + " command = 0x" + Integer.toHexString(i) + " fileId = 0x" + Integer.toHexString(i2) + " path = " + str + " p1 = " + i3 + " p2 = " + i4 + " p3 =  data = " + str2 + " aid = " + str4);
            } else {
                riljLog(obtainRequest.serialString() + "> iccIO: " + RILUtils.requestToString(obtainRequest.mRequest));
            }
            radioServiceInvokeHelper(5, obtainRequest, "iccIOForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda100
                public final void runOrThrow() {
                    RIL.lambda$iccIOForApp$33(RadioSimProxy.this, obtainRequest, i, i2, str, i3, i4, i5, str2, str3, str4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$iccIOForApp$33(RadioSimProxy radioSimProxy, RILRequest rILRequest, int i, int i2, String str, int i3, int i4, int i5, String str2, String str3, String str4) throws Exception {
        radioSimProxy.iccIoForApp(rILRequest.mSerial, i, i2, RILUtils.convertNullToEmptyString(str), i3, i4, i5, RILUtils.convertNullToEmptyString(str2), RILUtils.convertNullToEmptyString(str3), RILUtils.convertNullToEmptyString(str4));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendUSSD(final String str, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("sendUSSD", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(29, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " ussd = *******");
            radioServiceInvokeHelper(6, obtainRequest, "sendUSSD", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda115
                public final void runOrThrow() {
                    RIL.lambda$sendUSSD$34(RadioVoiceProxy.this, obtainRequest, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendUSSD$34(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, String str) throws Exception {
        radioVoiceProxy.sendUssd(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void cancelPendingUssd(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("cancelPendingUssd", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(30, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "cancelPendingUssd", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda163
                public final void runOrThrow() {
                    RIL.lambda$cancelPendingUssd$35(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$cancelPendingUssd$35(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.cancelPendingUssd(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getCLIR(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("getCLIR", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(31, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "getCLIR", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda16
                public final void runOrThrow() {
                    RIL.lambda$getCLIR$36(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCLIR$36(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.getClir(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCLIR(final int i, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("setCLIR", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(32, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " clirMode = " + i);
            radioServiceInvokeHelper(6, obtainRequest, "setCLIR", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda53
                public final void runOrThrow() {
                    RIL.lambda$setCLIR$37(RadioVoiceProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCLIR$37(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, int i) throws Exception {
        radioVoiceProxy.setClir(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void queryCallForwardStatus(final int i, final int i2, final String str, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("queryCallForwardStatus", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(33, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " cfReason = " + i + " serviceClass = " + i2);
            radioServiceInvokeHelper(6, obtainRequest, "queryCallForwardStatus", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda50
                public final void runOrThrow() {
                    RIL.lambda$queryCallForwardStatus$38(RadioVoiceProxy.this, obtainRequest, i, i2, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$queryCallForwardStatus$38(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, int i, int i2, String str) throws Exception {
        radioVoiceProxy.getCallForwardStatus(rILRequest.mSerial, i, i2, str);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCallForward(final int i, final int i2, final int i3, final String str, final int i4, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("setCallForward", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(34, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " action = " + i + " cfReason = " + i2 + " serviceClass = " + i3 + " timeSeconds = " + i4);
            radioServiceInvokeHelper(6, obtainRequest, "setCallForward", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda79
                public final void runOrThrow() {
                    RIL.lambda$setCallForward$39(RadioVoiceProxy.this, obtainRequest, i, i2, i3, str, i4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCallForward$39(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, int i, int i2, int i3, String str, int i4) throws Exception {
        radioVoiceProxy.setCallForward(rILRequest.mSerial, i, i2, i3, str, i4);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void queryCallWaiting(final int i, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("queryCallWaiting", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(35, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " serviceClass = " + i);
            radioServiceInvokeHelper(6, obtainRequest, "queryCallWaiting", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda120
                public final void runOrThrow() {
                    RIL.lambda$queryCallWaiting$40(RadioVoiceProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$queryCallWaiting$40(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, int i) throws Exception {
        radioVoiceProxy.getCallWaiting(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCallWaiting(final boolean z, final int i, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("setCallWaiting", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(36, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enable = " + z + " serviceClass = " + i);
            radioServiceInvokeHelper(6, obtainRequest, "setCallWaiting", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda13
                public final void runOrThrow() {
                    RIL.lambda$setCallWaiting$41(RadioVoiceProxy.this, obtainRequest, z, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCallWaiting$41(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, boolean z, int i) throws Exception {
        radioVoiceProxy.setCallWaiting(rILRequest.mSerial, z, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void acknowledgeLastIncomingGsmSms(final boolean z, final int i, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("acknowledgeLastIncomingGsmSms", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(37, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " success = " + z + " cause = " + i);
            radioServiceInvokeHelper(2, obtainRequest, "acknowledgeLastIncomingGsmSms", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda144
                public final void runOrThrow() {
                    RIL.lambda$acknowledgeLastIncomingGsmSms$42(RadioMessagingProxy.this, obtainRequest, z, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acknowledgeLastIncomingGsmSms$42(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, boolean z, int i) throws Exception {
        radioMessagingProxy.acknowledgeLastIncomingGsmSms(rILRequest.mSerial, z, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void acceptCall(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("acceptCall", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(40, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "acceptCall", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda54
                public final void runOrThrow() {
                    RIL.this.lambda$acceptCall$43(radioVoiceProxy, obtainRequest);
                }
            });
            this.mOplusRILImpl.acceptCall();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acceptCall$43(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.acceptCall(rILRequest.mSerial);
        this.mMetrics.writeRilAnswer(this.mPhoneId.intValue(), rILRequest.mSerial);
    }

    public void removePhoneCallTimeoutMessage() {
        this.mOplusRILImpl.removePhoneCallTimeoutMessage();
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void deactivateDataCall(final int i, final int i2, Message message) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("deactivateDataCall", radioDataProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(41, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " cid = " + i + " reason = " + RILUtils.deactivateDataReasonToString(i2));
            radioServiceInvokeHelper(1, obtainRequest, "deactivateDataCall", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda17
                public final void runOrThrow() {
                    RIL.this.lambda$deactivateDataCall$44(radioDataProxy, obtainRequest, i, i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deactivateDataCall$44(RadioDataProxy radioDataProxy, RILRequest rILRequest, int i, int i2) throws Exception {
        radioDataProxy.deactivateDataCall(rILRequest.mSerial, i, i2);
        this.mMetrics.writeRilDeactivateDataCall(this.mPhoneId.intValue(), rILRequest.mSerial, i, i2);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void queryFacilityLock(String str, String str2, int i, Message message) {
        queryFacilityLockForApp(str, str2, i, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void queryFacilityLockForApp(final String str, final String str2, final int i, final String str3, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("queryFacilityLockForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(42, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " facility = " + str + " serviceClass = " + i + " appId = " + str3);
            radioServiceInvokeHelper(5, obtainRequest, "queryFacilityLockForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda55
                public final void runOrThrow() {
                    RIL.lambda$queryFacilityLockForApp$45(RadioSimProxy.this, obtainRequest, str, str2, i, str3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$queryFacilityLockForApp$45(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str, String str2, int i, String str3) throws Exception {
        radioSimProxy.getFacilityLockForApp(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), RILUtils.convertNullToEmptyString(str2), i, RILUtils.convertNullToEmptyString(str3));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setFacilityLock(String str, boolean z, String str2, int i, Message message) {
        setFacilityLockForApp(str, z, str2, i, null, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setFacilityLockForApp(final String str, final boolean z, final String str2, final int i, final String str3, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("setFacilityLockForApp", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(43, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " facility = " + str + " lockstate = " + z + " serviceClass = " + i + " appId = " + str3);
            radioServiceInvokeHelper(5, obtainRequest, "setFacilityLockForApp", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda133
                public final void runOrThrow() {
                    RIL.lambda$setFacilityLockForApp$46(RadioSimProxy.this, obtainRequest, str, z, str2, i, str3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setFacilityLockForApp$46(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str, boolean z, String str2, int i, String str3) throws Exception {
        radioSimProxy.setFacilityLockForApp(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), z, RILUtils.convertNullToEmptyString(str2), i, RILUtils.convertNullToEmptyString(str3));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void changeBarringPassword(final String str, final String str2, final String str3, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("changeBarringPassword", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(44, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + "facility = " + str);
            radioServiceInvokeHelper(4, obtainRequest, "changeBarringPassword", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda166
                public final void runOrThrow() {
                    RIL.lambda$changeBarringPassword$47(RadioNetworkProxy.this, obtainRequest, str, str2, str3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$changeBarringPassword$47(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, String str, String str2, String str3) throws Exception {
        radioNetworkProxy.setBarringPassword(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), RILUtils.convertNullToEmptyString(str2), RILUtils.convertNullToEmptyString(str3));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getNetworkSelectionMode(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getNetworkSelectionMode", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(45, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            if (this.mOplusRILImpl.getNetworkSelectionMode(obtainRequest.mSerial)) {
                return;
            }
            radioServiceInvokeHelper(4, obtainRequest, "getNetworkSelectionMode", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda14
                public final void runOrThrow() {
                    RIL.lambda$getNetworkSelectionMode$48(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getNetworkSelectionMode$48(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getNetworkSelectionMode(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setNetworkSelectionModeAutomatic(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setNetworkSelectionModeAutomatic", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(46, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "setNetworkSelectionModeAutomatic", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda7
                public final void runOrThrow() {
                    RIL.lambda$setNetworkSelectionModeAutomatic$49(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setNetworkSelectionModeAutomatic$49(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.setNetworkSelectionModeAutomatic(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setNetworkSelectionModeManual(final String str, final int i, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setNetworkSelectionModeManual", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(47, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " operatorNumeric = " + str + ", ran = " + i);
            radioServiceInvokeHelper(4, obtainRequest, "setNetworkSelectionModeManual", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda29
                public final void runOrThrow() {
                    RIL.lambda$setNetworkSelectionModeManual$50(RadioNetworkProxy.this, obtainRequest, str, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setNetworkSelectionModeManual$50(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, String str, int i) throws Exception {
        radioNetworkProxy.setNetworkSelectionModeManual(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getAvailableNetworks(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getAvailableNetworks", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(48, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "getAvailableNetworks", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda147
                public final void runOrThrow() {
                    RIL.lambda$getAvailableNetworks$51(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAvailableNetworks$51(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getAvailableNetworks(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void startNetworkScan(final NetworkScanRequest networkScanRequest, final Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("startNetworkScan", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final HalVersion compatVersion = getCompatVersion(142);
            riljLog("startNetworkScan: overrideHalVersion=" + compatVersion);
            final RILRequest obtainRequest = obtainRequest(142, message, this.mRILDefaultWorkSource, networkScanRequest);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "startNetworkScan", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda95
                public final void runOrThrow() {
                    RIL.lambda$startNetworkScan$52(RadioNetworkProxy.this, obtainRequest, networkScanRequest, compatVersion, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startNetworkScan$52(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, NetworkScanRequest networkScanRequest, HalVersion halVersion, Message message) throws Exception {
        radioNetworkProxy.startNetworkScan(rILRequest.mSerial, networkScanRequest, halVersion, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void stopNetworkScan(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("stopNetworkScan", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(143, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "stopNetworkScan", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda99
                public final void runOrThrow() {
                    RIL.lambda$stopNetworkScan$53(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopNetworkScan$53(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.stopNetworkScan(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void startDtmf(final char c, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("startDtmf", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(49, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "startDtmf", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda72
                public final void runOrThrow() {
                    RIL.lambda$startDtmf$54(RadioVoiceProxy.this, obtainRequest, c);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startDtmf$54(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, char c) throws Exception {
        radioVoiceProxy.startDtmf(rILRequest.mSerial, c + PhoneConfigurationManager.SSSS);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void stopDtmf(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("stopDtmf", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(50, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "stopDtmf", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda134
                public final void runOrThrow() {
                    RIL.lambda$stopDtmf$55(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopDtmf$55(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.stopDtmf(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void separateConnection(final int i, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("separateConnection", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(52, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " gsmIndex = " + i);
            radioServiceInvokeHelper(6, obtainRequest, "separateConnection", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda138
                public final void runOrThrow() {
                    RIL.lambda$separateConnection$56(RadioVoiceProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$separateConnection$56(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, int i) throws Exception {
        radioVoiceProxy.separateConnection(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getBasebandVersion(Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("getBasebandVersion", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(51, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(3, obtainRequest, "getBasebandVersion", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda104
                public final void runOrThrow() {
                    RIL.lambda$getBasebandVersion$57(RadioModemProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBasebandVersion$57(RadioModemProxy radioModemProxy, RILRequest rILRequest) throws Exception {
        radioModemProxy.getBasebandVersion(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setMute(final boolean z, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("setMute", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(53, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enableMute = " + z);
            radioServiceInvokeHelper(6, obtainRequest, "setMute", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda88
                public final void runOrThrow() {
                    RIL.lambda$setMute$58(RadioVoiceProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setMute$58(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioVoiceProxy.setMute(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getMute(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("getMute", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(54, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "getMute", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda73
                public final void runOrThrow() {
                    RIL.lambda$getMute$59(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getMute$59(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.getMute(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void queryCLIP(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("queryCLIP", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(55, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "queryCLIP", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda62
                public final void runOrThrow() {
                    RIL.lambda$queryCLIP$60(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$queryCLIP$60(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.getClip(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getDataCallList(Message message) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("getDataCallList", radioDataProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(57, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(1, obtainRequest, "getDataCallList", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda80
                public final void runOrThrow() {
                    RIL.lambda$getDataCallList$61(RadioDataProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getDataCallList$61(RadioDataProxy radioDataProxy, RILRequest rILRequest) throws Exception {
        radioDataProxy.getDataCallList(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setSuppServiceNotifications(final boolean z, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setSuppServiceNotifications", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(62, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enable = " + z);
            radioServiceInvokeHelper(4, obtainRequest, "setSuppServiceNotifications", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda68
                public final void runOrThrow() {
                    RIL.lambda$setSuppServiceNotifications$62(RadioNetworkProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSuppServiceNotifications$62(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioNetworkProxy.setSuppServiceNotifications(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void writeSmsToSim(final int i, final String str, final String str2, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("writeSmsToSim", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(63, message, this.mRILDefaultWorkSource);
            radioServiceInvokeHelper(2, obtainRequest, "writeSmsToSim", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda106
                public final void runOrThrow() {
                    RIL.lambda$writeSmsToSim$63(RadioMessagingProxy.this, obtainRequest, i, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$writeSmsToSim$63(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, int i, String str, String str2) throws Exception {
        radioMessagingProxy.writeSmsToSim(rILRequest.mSerial, i, RILUtils.convertNullToEmptyString(str), RILUtils.convertNullToEmptyString(str2));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void deleteSmsOnSim(final int i, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("deleteSmsOnSim", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(64, message, this.mRILDefaultWorkSource);
            radioServiceInvokeHelper(2, obtainRequest, "deleteSmsOnSim", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda23
                public final void runOrThrow() {
                    RIL.lambda$deleteSmsOnSim$64(RadioMessagingProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$deleteSmsOnSim$64(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, int i) throws Exception {
        radioMessagingProxy.deleteSmsOnSim(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setBandMode(final int i, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setBandMode", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(65, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " bandMode = " + i);
            radioServiceInvokeHelper(4, obtainRequest, "setBandMode", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda130
                public final void runOrThrow() {
                    RIL.lambda$setBandMode$65(RadioNetworkProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setBandMode$65(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, int i) throws Exception {
        radioNetworkProxy.setBandMode(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void queryAvailableBandMode(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("queryAvailableBandMode", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(66, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "queryAvailableBandMode", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda67
                public final void runOrThrow() {
                    RIL.lambda$queryAvailableBandMode$66(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$queryAvailableBandMode$66(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getAvailableBandModes(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendEnvelope(final String str, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("sendEnvelope", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(69, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " contents = " + str);
            radioServiceInvokeHelper(5, obtainRequest, "sendEnvelope", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda69
                public final void runOrThrow() {
                    RIL.lambda$sendEnvelope$67(RadioSimProxy.this, obtainRequest, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendEnvelope$67(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str) throws Exception {
        radioSimProxy.sendEnvelope(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendTerminalResponse(final String str, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("sendTerminalResponse", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(70, message, this.mRILDefaultWorkSource);
            StringBuilder sb = new StringBuilder();
            sb.append(obtainRequest.serialString());
            sb.append("> ");
            sb.append(RILUtils.requestToString(obtainRequest.mRequest));
            sb.append(" contents = ");
            sb.append(TelephonyUtils.IS_DEBUGGABLE ? str : RILUtils.convertToCensoredTerminalResponse(str));
            riljLog(sb.toString());
            radioServiceInvokeHelper(5, obtainRequest, "sendTerminalResponse", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda84
                public final void runOrThrow() {
                    RIL.lambda$sendTerminalResponse$68(RadioSimProxy.this, obtainRequest, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendTerminalResponse$68(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str) throws Exception {
        radioSimProxy.sendTerminalResponseToSim(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendEnvelopeWithStatus(final String str, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("sendEnvelopeWithStatus", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(107, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " contents = " + str);
            radioServiceInvokeHelper(5, obtainRequest, "sendEnvelopeWithStatus", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda63
                public final void runOrThrow() {
                    RIL.lambda$sendEnvelopeWithStatus$69(RadioSimProxy.this, obtainRequest, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendEnvelopeWithStatus$69(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str) throws Exception {
        radioSimProxy.sendEnvelopeWithStatus(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void explicitCallTransfer(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("explicitCallTransfer", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(72, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "explicitCallTransfer", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda52
                public final void runOrThrow() {
                    RIL.lambda$explicitCallTransfer$70(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$explicitCallTransfer$70(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.explicitCallTransfer(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setPreferredNetworkType(int i, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setPreferredNetworkType", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(73, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " networkType = " + i);
            this.mAllowedNetworkTypesBitmask = RadioAccessFamily.getRafFromNetworkType(i);
            this.mMetrics.writeSetPreferredNetworkType(this.mPhoneId.intValue(), i);
            radioServiceInvokeHelper(4, obtainRequest, "setPreferredNetworkType", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda102
                public final void runOrThrow() {
                    RIL.this.lambda$setPreferredNetworkType$71(radioNetworkProxy, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPreferredNetworkType$71(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.setPreferredNetworkTypeBitmap(rILRequest.mSerial, this.mAllowedNetworkTypesBitmask);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getPreferredNetworkType(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getPreferredNetworkType", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(74, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "getPreferredNetworkType", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda86
                public final void runOrThrow() {
                    RIL.lambda$getPreferredNetworkType$72(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPreferredNetworkType$72(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getAllowedNetworkTypesBitmap(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setAllowedNetworkTypesBitmap(int i, Message message) {
        HalVersion halVersion = this.mHalVersion.get(4);
        HalVersion halVersion2 = RADIO_HAL_VERSION_1_6;
        if (halVersion.less(halVersion2)) {
            setPreferredNetworkType(RadioAccessFamily.getNetworkTypeFromRaf(i), message);
            return;
        }
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setAllowedNetworkTypesBitmap", radioNetworkProxy, message, halVersion2)) {
            final RILRequest obtainRequest = obtainRequest(222, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            this.mAllowedNetworkTypesBitmask = i;
            radioServiceInvokeHelper(4, obtainRequest, "setAllowedNetworkTypesBitmap", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda140
                public final void runOrThrow() {
                    RIL.this.lambda$setAllowedNetworkTypesBitmap$73(radioNetworkProxy, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAllowedNetworkTypesBitmap$73(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.setAllowedNetworkTypesBitmap(rILRequest.mSerial, this.mAllowedNetworkTypesBitmask);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getAllowedNetworkTypesBitmap(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getAllowedNetworkTypesBitmap", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(223, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "getAllowedNetworkTypesBitmap", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda156
                public final void runOrThrow() {
                    RIL.lambda$getAllowedNetworkTypesBitmap$74(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAllowedNetworkTypesBitmap$74(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getAllowedNetworkTypesBitmap(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setLocationUpdates(final boolean z, WorkSource workSource, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setLocationUpdates", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(76, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enable = " + z);
            radioServiceInvokeHelper(4, obtainRequest, "setLocationUpdates", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda170
                public final void runOrThrow() {
                    RIL.lambda$setLocationUpdates$75(RadioNetworkProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setLocationUpdates$75(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioNetworkProxy.setLocationUpdates(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void isNrDualConnectivityEnabled(Message message, WorkSource workSource) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("isNrDualConnectivityEnabled", radioNetworkProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(BerTlv.BER_EVENT_DOWNLOAD_TAG, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "isNrDualConnectivityEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda31
                public final void runOrThrow() {
                    RIL.lambda$isNrDualConnectivityEnabled$76(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isNrDualConnectivityEnabled$76(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.isNrDualConnectivityEnabled(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setNrDualConnectivityState(final int i, Message message, WorkSource workSource) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setNrDualConnectivityState", radioNetworkProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(CommandsInterface.GSM_SMS_FAIL_CAUSE_USIM_DATA_DOWNLOAD_ERROR, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enable = " + i);
            radioServiceInvokeHelper(4, obtainRequest, "setNrDualConnectivityState", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda78
                public final void runOrThrow() {
                    RIL.lambda$setNrDualConnectivityState$77(RadioNetworkProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setNrDualConnectivityState$77(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, int i) throws Exception {
        radioNetworkProxy.setNrDualConnectivityState(rILRequest.mSerial, (byte) i);
    }

    private void setVoNrEnabled(boolean z) {
        SystemProperties.set("persist.radio.is_vonr_enabled_" + this.mPhoneId, String.valueOf(z));
    }

    private boolean isVoNrEnabled() {
        return SystemProperties.getBoolean("persist.radio.is_vonr_enabled_" + this.mPhoneId, true);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void isVoNrEnabled(Message message, WorkSource workSource) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (!canMakeRequest("isVoNrEnabled", radioVoiceProxy, null, RADIO_HAL_VERSION_2_0)) {
            boolean isVoNrEnabled = isVoNrEnabled();
            if (message != null) {
                AsyncResult.forMessage(message, Boolean.valueOf(isVoNrEnabled), (Throwable) null);
                message.sendToTarget();
                return;
            }
            return;
        }
        final RILRequest obtainRequest = obtainRequest(226, message, getDefaultWorkSourceIfInvalid(workSource));
        riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
        radioServiceInvokeHelper(6, obtainRequest, "isVoNrEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda125
            public final void runOrThrow() {
                RIL.lambda$isVoNrEnabled$78(RadioVoiceProxy.this, obtainRequest);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isVoNrEnabled$78(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.isVoNrEnabled(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setVoNrEnabled(final boolean z, Message message, WorkSource workSource) {
        setVoNrEnabled(z);
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (!canMakeRequest("setVoNrEnabled", radioVoiceProxy, null, RADIO_HAL_VERSION_2_0)) {
            isNrDualConnectivityEnabled(null, workSource);
            if (message != null) {
                AsyncResult.forMessage(message, (Object) null, (Throwable) null);
                message.sendToTarget();
                return;
            }
            return;
        }
        final RILRequest obtainRequest = obtainRequest(225, message, getDefaultWorkSourceIfInvalid(workSource));
        riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
        radioServiceInvokeHelper(6, obtainRequest, "setVoNrEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda141
            public final void runOrThrow() {
                RIL.lambda$setVoNrEnabled$79(RadioVoiceProxy.this, obtainRequest, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setVoNrEnabled$79(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioVoiceProxy.setVoNrEnabled(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCdmaSubscriptionSource(final int i, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("setCdmaSubscriptionSource", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(77, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " cdmaSubscription = " + i);
            radioServiceInvokeHelper(5, obtainRequest, "setCdmaSubscriptionSource", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda40
                public final void runOrThrow() {
                    RIL.lambda$setCdmaSubscriptionSource$80(RadioSimProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCdmaSubscriptionSource$80(RadioSimProxy radioSimProxy, RILRequest rILRequest, int i) throws Exception {
        radioSimProxy.setCdmaSubscriptionSource(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void queryCdmaRoamingPreference(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("queryCdmaRoamingPreference", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(79, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "queryCdmaRoamingPreference", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda107
                public final void runOrThrow() {
                    RIL.lambda$queryCdmaRoamingPreference$81(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$queryCdmaRoamingPreference$81(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getCdmaRoamingPreference(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCdmaRoamingPreference(final int i, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setCdmaRoamingPreference", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(78, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " cdmaRoamingType = " + i);
            radioServiceInvokeHelper(4, obtainRequest, "setCdmaRoamingPreference", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda27
                public final void runOrThrow() {
                    RIL.lambda$setCdmaRoamingPreference$82(RadioNetworkProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCdmaRoamingPreference$82(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, int i) throws Exception {
        radioNetworkProxy.setCdmaRoamingPreference(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void queryTTYMode(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("queryTTYMode", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(81, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "queryTTYMode", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda4
                public final void runOrThrow() {
                    RIL.lambda$queryTTYMode$83(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$queryTTYMode$83(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.getTtyMode(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setTTYMode(final int i, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("setTTYMode", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(80, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " ttyMode = " + i);
            radioServiceInvokeHelper(6, obtainRequest, "setTTYMode", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda122
                public final void runOrThrow() {
                    RIL.lambda$setTTYMode$84(RadioVoiceProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setTTYMode$84(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, int i) throws Exception {
        radioVoiceProxy.setTtyMode(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setPreferredVoicePrivacy(final boolean z, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("setPreferredVoicePrivacy", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(82, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enable = " + z);
            radioServiceInvokeHelper(6, obtainRequest, "setPreferredVoicePrivacy", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda49
                public final void runOrThrow() {
                    RIL.lambda$setPreferredVoicePrivacy$85(RadioVoiceProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setPreferredVoicePrivacy$85(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioVoiceProxy.setPreferredVoicePrivacy(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getPreferredVoicePrivacy(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("getPreferredVoicePrivacy", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(83, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "getPreferredVoicePrivacy", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda2
                public final void runOrThrow() {
                    RIL.lambda$getPreferredVoicePrivacy$86(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPreferredVoicePrivacy$86(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.getPreferredVoicePrivacy(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendCDMAFeatureCode(final String str, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("sendCDMAFeatureCode", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(84, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " featureCode = " + Rlog.pii("RILJ", str));
            radioServiceInvokeHelper(6, obtainRequest, "sendCDMAFeatureCode", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda131
                public final void runOrThrow() {
                    RIL.lambda$sendCDMAFeatureCode$87(RadioVoiceProxy.this, obtainRequest, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendCDMAFeatureCode$87(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, String str) throws Exception {
        radioVoiceProxy.sendCdmaFeatureCode(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendBurstDtmf(final String str, final int i, final int i2, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("sendBurstDtmf", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(85, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " dtmfString = " + str + " on = " + i + " off = " + i2);
            radioServiceInvokeHelper(6, obtainRequest, "sendBurstDtmf", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda44
                public final void runOrThrow() {
                    RIL.lambda$sendBurstDtmf$88(RadioVoiceProxy.this, obtainRequest, str, i, i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendBurstDtmf$88(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, String str, int i, int i2) throws Exception {
        radioVoiceProxy.sendBurstDtmf(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), i, i2);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendCdmaSMSExpectMore(final byte[] bArr, final Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("sendCdmaSMSExpectMore", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(148, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(2, obtainRequest, "sendCdmaSMSExpectMore", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda143
                public final void runOrThrow() {
                    RIL.this.lambda$sendCdmaSMSExpectMore$89(radioMessagingProxy, obtainRequest, bArr, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendCdmaSMSExpectMore$89(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, byte[] bArr, Message message) throws Exception {
        radioMessagingProxy.sendCdmaSmsExpectMore(rILRequest.mSerial, bArr);
        if (this.mHalVersion.get(2).greaterOrEqual(RADIO_HAL_VERSION_1_5)) {
            this.mMetrics.writeRilSendSms(this.mPhoneId.intValue(), rILRequest.mSerial, 2, 2, getOutgoingSmsMessageId(message));
        }
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendCdmaSms(final byte[] bArr, final Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("sendCdmaSms", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(87, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(2, obtainRequest, "sendCdmaSms", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda175
                public final void runOrThrow() {
                    RIL.this.lambda$sendCdmaSms$90(radioMessagingProxy, obtainRequest, bArr, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendCdmaSms$90(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, byte[] bArr, Message message) throws Exception {
        radioMessagingProxy.sendCdmaSms(rILRequest.mSerial, bArr);
        this.mMetrics.writeRilSendSms(this.mPhoneId.intValue(), rILRequest.mSerial, 2, 2, getOutgoingSmsMessageId(message));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void acknowledgeLastIncomingCdmaSms(final boolean z, final int i, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("acknowledgeLastIncomingCdmaSms", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(88, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " success = " + z + " cause = " + i);
            radioServiceInvokeHelper(2, obtainRequest, "acknowledgeLastIncomingCdmaSms", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda75
                public final void runOrThrow() {
                    RIL.lambda$acknowledgeLastIncomingCdmaSms$91(RadioMessagingProxy.this, obtainRequest, z, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acknowledgeLastIncomingCdmaSms$91(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, boolean z, int i) throws Exception {
        radioMessagingProxy.acknowledgeLastIncomingCdmaSms(rILRequest.mSerial, z, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getGsmBroadcastConfig(Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("getGsmBroadcastConfig", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(89, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(2, obtainRequest, "getGsmBroadcastConfig", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda124
                public final void runOrThrow() {
                    RIL.lambda$getGsmBroadcastConfig$92(RadioMessagingProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getGsmBroadcastConfig$92(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest) throws Exception {
        radioMessagingProxy.getGsmBroadcastConfig(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setGsmBroadcastConfig(final SmsBroadcastConfigInfo[] smsBroadcastConfigInfoArr, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("setGsmBroadcastConfig", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(90, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " with " + smsBroadcastConfigInfoArr.length + " configs : ");
            for (SmsBroadcastConfigInfo smsBroadcastConfigInfo : smsBroadcastConfigInfoArr) {
                riljLog(smsBroadcastConfigInfo.toString());
            }
            radioServiceInvokeHelper(2, obtainRequest, "setGsmBroadcastConfig", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda174
                public final void runOrThrow() {
                    RIL.lambda$setGsmBroadcastConfig$93(RadioMessagingProxy.this, obtainRequest, smsBroadcastConfigInfoArr);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setGsmBroadcastConfig$93(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, SmsBroadcastConfigInfo[] smsBroadcastConfigInfoArr) throws Exception {
        radioMessagingProxy.setGsmBroadcastConfig(rILRequest.mSerial, smsBroadcastConfigInfoArr);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setGsmBroadcastActivation(final boolean z, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("setGsmBroadcastActivation", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(91, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " activate = " + z);
            radioServiceInvokeHelper(2, obtainRequest, "setGsmBroadcastActivation", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda82
                public final void runOrThrow() {
                    RIL.lambda$setGsmBroadcastActivation$94(RadioMessagingProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setGsmBroadcastActivation$94(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioMessagingProxy.setGsmBroadcastActivation(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getCdmaBroadcastConfig(Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("getCdmaBroadcastConfig", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(92, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(2, obtainRequest, "getCdmaBroadcastConfig", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda154
                public final void runOrThrow() {
                    RIL.lambda$getCdmaBroadcastConfig$95(RadioMessagingProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCdmaBroadcastConfig$95(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest) throws Exception {
        radioMessagingProxy.getCdmaBroadcastConfig(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCdmaBroadcastConfig(final CdmaSmsBroadcastConfigInfo[] cdmaSmsBroadcastConfigInfoArr, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("setCdmaBroadcastConfig", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            if (Build.isMtkPlatform() && cdmaSmsBroadcastConfigInfoArr.length == 0) {
                if (message != null) {
                    riljLog("setCdmaBroadcastConfig with 0 configs");
                    AsyncResult.forMessage(message, (Object) null, (Throwable) null);
                    message.sendToTarget();
                    return;
                }
                return;
            }
            final RILRequest obtainRequest = obtainRequest(93, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " with " + cdmaSmsBroadcastConfigInfoArr.length + " configs : ");
            for (CdmaSmsBroadcastConfigInfo cdmaSmsBroadcastConfigInfo : cdmaSmsBroadcastConfigInfoArr) {
                riljLog(cdmaSmsBroadcastConfigInfo.toString());
            }
            radioServiceInvokeHelper(2, obtainRequest, "setCdmaBroadcastConfig", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda89
                public final void runOrThrow() {
                    RIL.lambda$setCdmaBroadcastConfig$96(RadioMessagingProxy.this, obtainRequest, cdmaSmsBroadcastConfigInfoArr);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCdmaBroadcastConfig$96(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, CdmaSmsBroadcastConfigInfo[] cdmaSmsBroadcastConfigInfoArr) throws Exception {
        radioMessagingProxy.setCdmaBroadcastConfig(rILRequest.mSerial, cdmaSmsBroadcastConfigInfoArr);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCdmaBroadcastActivation(final boolean z, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("setCdmaBroadcastActivation", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(94, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " activate = " + z);
            radioServiceInvokeHelper(2, obtainRequest, "setCdmaBroadcastActivation", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda114
                public final void runOrThrow() {
                    RIL.lambda$setCdmaBroadcastActivation$97(RadioMessagingProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCdmaBroadcastActivation$97(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioMessagingProxy.setCdmaBroadcastActivation(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getCDMASubscription(Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("getCDMASubscription", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(95, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "getCDMASubscription", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda76
                public final void runOrThrow() {
                    RIL.lambda$getCDMASubscription$98(RadioSimProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCDMASubscription$98(RadioSimProxy radioSimProxy, RILRequest rILRequest) throws Exception {
        radioSimProxy.getCdmaSubscription(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void writeSmsToRuim(final int i, final byte[] bArr, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("writeSmsToRuim", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(96, message, this.mRILDefaultWorkSource);
            radioServiceInvokeHelper(2, obtainRequest, "writeSmsToRuim", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda57
                public final void runOrThrow() {
                    RIL.lambda$writeSmsToRuim$99(RadioMessagingProxy.this, obtainRequest, i, bArr);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$writeSmsToRuim$99(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, int i, byte[] bArr) throws Exception {
        radioMessagingProxy.writeSmsToRuim(rILRequest.mSerial, i, bArr);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void deleteSmsOnRuim(final int i, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("deleteSmsOnRuim", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(97, message, this.mRILDefaultWorkSource);
            radioServiceInvokeHelper(2, obtainRequest, "deleteSmsOnRuim", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda70
                public final void runOrThrow() {
                    RIL.lambda$deleteSmsOnRuim$100(RadioMessagingProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$deleteSmsOnRuim$100(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, int i) throws Exception {
        radioMessagingProxy.deleteSmsOnRuim(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getDeviceIdentity(Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("getDeviceIdentity", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(98, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(3, obtainRequest, "getDeviceIdentity", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda18
                public final void runOrThrow() {
                    RIL.lambda$getDeviceIdentity$101(RadioModemProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getDeviceIdentity$101(RadioModemProxy radioModemProxy, RILRequest rILRequest) throws Exception {
        radioModemProxy.getDeviceIdentity(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getImei(Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("getImei", radioModemProxy, message, RADIO_HAL_VERSION_2_1)) {
            final RILRequest obtainRequest = obtainRequest(152, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(3, obtainRequest, "getImei", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda128
                public final void runOrThrow() {
                    RIL.lambda$getImei$102(RadioModemProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getImei$102(RadioModemProxy radioModemProxy, RILRequest rILRequest) throws Exception {
        radioModemProxy.getImei(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void exitEmergencyCallbackMode(Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("exitEmergencyCallbackMode", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(99, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "exitEmergencyCallbackMode", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda169
                public final void runOrThrow() {
                    RIL.lambda$exitEmergencyCallbackMode$103(RadioVoiceProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$exitEmergencyCallbackMode$103(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest) throws Exception {
        radioVoiceProxy.exitEmergencyCallbackMode(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getSmscAddress(Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("getSmscAddress", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(100, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(2, obtainRequest, "getSmscAddress", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda90
                public final void runOrThrow() {
                    RIL.lambda$getSmscAddress$104(RadioMessagingProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSmscAddress$104(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest) throws Exception {
        radioMessagingProxy.getSmscAddress(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setSmscAddress(final String str, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("setSmscAddress", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(101, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " address = " + str);
            radioServiceInvokeHelper(2, obtainRequest, "setSmscAddress", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda160
                public final void runOrThrow() {
                    RIL.lambda$setSmscAddress$105(RadioMessagingProxy.this, obtainRequest, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSmscAddress$105(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, String str) throws Exception {
        radioMessagingProxy.setSmscAddress(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void reportSmsMemoryStatus(final boolean z, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("reportSmsMemoryStatus", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(102, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " available = " + z);
            radioServiceInvokeHelper(2, obtainRequest, "reportSmsMemoryStatus", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda112
                public final void runOrThrow() {
                    RIL.lambda$reportSmsMemoryStatus$106(RadioMessagingProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$reportSmsMemoryStatus$106(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioMessagingProxy.reportSmsMemoryStatus(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void reportStkServiceIsRunning(Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("reportStkServiceIsRunning", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "reportStkServiceIsRunning", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda96
                public final void runOrThrow() {
                    RIL.lambda$reportStkServiceIsRunning$107(RadioSimProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$reportStkServiceIsRunning$107(RadioSimProxy radioSimProxy, RILRequest rILRequest) throws Exception {
        radioSimProxy.reportStkServiceIsRunning(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getCdmaSubscriptionSource(Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("getCdmaSubscriptionSource", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(104, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "getCdmaSubscriptionSource", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda60
                public final void runOrThrow() {
                    RIL.lambda$getCdmaSubscriptionSource$108(RadioSimProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCdmaSubscriptionSource$108(RadioSimProxy radioSimProxy, RILRequest rILRequest) throws Exception {
        radioSimProxy.getCdmaSubscriptionSource(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void acknowledgeIncomingGsmSmsWithPdu(final boolean z, final String str, Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("acknowledgeIncomingGsmSmsWithPdu", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(106, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " success = " + z);
            radioServiceInvokeHelper(2, obtainRequest, "acknowledgeIncomingGsmSmsWithPdu", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda3
                public final void runOrThrow() {
                    RIL.lambda$acknowledgeIncomingGsmSmsWithPdu$109(RadioMessagingProxy.this, obtainRequest, z, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acknowledgeIncomingGsmSmsWithPdu$109(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, boolean z, String str) throws Exception {
        radioMessagingProxy.acknowledgeIncomingGsmSmsWithPdu(rILRequest.mSerial, z, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getVoiceRadioTechnology(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getVoiceRadioTechnology", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(108, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "getVoiceRadioTechnology", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda81
                public final void runOrThrow() {
                    RIL.lambda$getVoiceRadioTechnology$110(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getVoiceRadioTechnology$110(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getVoiceRadioTechnology(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getCellInfoList(Message message, WorkSource workSource) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getCellInfoList", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4) && !this.mOplusRILImpl.getCellInfoList(message)) {
            final RILRequest obtainRequest = obtainRequest(109, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            String nameForUid = this.mContext.getPackageManager().getNameForUid(callingUid);
            ((IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0])).oemCountGetCellInfo(callingUid, callingPid, nameForUid);
            riljLog("[POWERSTATE] getCell Uid: " + callingUid + ", Pid: " + callingPid + ", Package: " + nameForUid);
            radioServiceInvokeHelper(4, obtainRequest, "getCellInfoList", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda48
                public final void runOrThrow() {
                    RIL.lambda$getCellInfoList$111(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCellInfoList$111(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getCellInfoList(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCellInfoListRate(final int i, Message message, WorkSource workSource) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setCellInfoListRate", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(110, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " rateInMillis = " + i);
            radioServiceInvokeHelper(4, obtainRequest, "setCellInfoListRate", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda176
                public final void runOrThrow() {
                    RIL.lambda$setCellInfoListRate$112(RadioNetworkProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCellInfoListRate$112(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, int i) throws Exception {
        radioNetworkProxy.setCellInfoListRate(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setInitialAttachApn(final DataProfile dataProfile, Message message) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("setInitialAttachApn", radioDataProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(111, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + dataProfile);
            radioServiceInvokeHelper(1, obtainRequest, "setInitialAttachApn", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda157
                public final void runOrThrow() {
                    RIL.lambda$setInitialAttachApn$113(RadioDataProxy.this, obtainRequest, dataProfile);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setInitialAttachApn$113(RadioDataProxy radioDataProxy, RILRequest rILRequest, DataProfile dataProfile) throws Exception {
        radioDataProxy.setInitialAttachApn(rILRequest.mSerial, dataProfile);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getImsRegistrationState(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getImsRegistrationState", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "getImsRegistrationState", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda22
                public final void runOrThrow() {
                    RIL.lambda$getImsRegistrationState$114(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getImsRegistrationState$114(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getImsRegistrationState(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendImsGsmSms(final String str, final String str2, final int i, final int i2, final Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("sendImsGsmSms", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_ADDR, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(2, obtainRequest, "sendImsGsmSms", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda146
                public final void runOrThrow() {
                    RIL.this.lambda$sendImsGsmSms$115(radioMessagingProxy, obtainRequest, str, str2, i, i2, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendImsGsmSms$115(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, String str, String str2, int i, int i2, Message message) throws Exception {
        radioMessagingProxy.sendImsSms(rILRequest.mSerial, str, str2, null, i, i2);
        this.mMetrics.writeRilSendSms(this.mPhoneId.intValue(), rILRequest.mSerial, 3, 1, getOutgoingSmsMessageId(message));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendImsCdmaSms(final byte[] bArr, final int i, final int i2, final Message message) {
        final RadioMessagingProxy radioMessagingProxy = (RadioMessagingProxy) getRadioServiceProxy(RadioMessagingProxy.class);
        if (canMakeRequest("sendImsCdmaSms", radioMessagingProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_ADDR, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(2, obtainRequest, "sendImsCdmaSms", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda37
                public final void runOrThrow() {
                    RIL.this.lambda$sendImsCdmaSms$116(radioMessagingProxy, obtainRequest, bArr, i, i2, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendImsCdmaSms$116(RadioMessagingProxy radioMessagingProxy, RILRequest rILRequest, byte[] bArr, int i, int i2, Message message) throws Exception {
        radioMessagingProxy.sendImsSms(rILRequest.mSerial, null, null, bArr, i, i2);
        this.mMetrics.writeRilSendSms(this.mPhoneId.intValue(), rILRequest.mSerial, 3, 2, getOutgoingSmsMessageId(message));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void iccTransmitApduBasicChannel(final int i, final int i2, final int i3, final int i4, final int i5, final String str, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("iccTransmitApduBasicChannel", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INTERNAL_CALL_PREEMPT_BY_HIGH_PRIO_APN, message, this.mRILDefaultWorkSource);
            if (TelephonyUtils.IS_DEBUGGABLE) {
                riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + String.format(" cla = 0x%02X ins = 0x%02X", Integer.valueOf(i), Integer.valueOf(i2)) + String.format(" p1 = 0x%02X p2 = 0x%02X p3 = 0x%02X", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) + " data = " + str);
            } else {
                riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            }
            radioServiceInvokeHelper(5, obtainRequest, "iccTransmitApduBasicChannel", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda11
                public final void runOrThrow() {
                    RIL.lambda$iccTransmitApduBasicChannel$117(RadioSimProxy.this, obtainRequest, i, i2, i3, i4, i5, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$iccTransmitApduBasicChannel$117(RadioSimProxy radioSimProxy, RILRequest rILRequest, int i, int i2, int i3, int i4, int i5, String str) throws Exception {
        radioSimProxy.iccTransmitApduBasicChannel(rILRequest.mSerial, i, i2, i3, i4, i5, str);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void iccOpenLogicalChannel(final String str, final int i, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("iccOpenLogicalChannel", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMM_ACCESS_BARRED, message, this.mRILDefaultWorkSource);
            if (TelephonyUtils.IS_DEBUGGABLE) {
                riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " aid = " + str + " p2 = " + i);
            } else {
                riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            }
            radioServiceInvokeHelper(5, obtainRequest, "iccOpenLogicalChannel", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda10
                public final void runOrThrow() {
                    RIL.lambda$iccOpenLogicalChannel$118(RadioSimProxy.this, obtainRequest, str, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$iccOpenLogicalChannel$118(RadioSimProxy radioSimProxy, RILRequest rILRequest, String str, int i) throws Exception {
        radioSimProxy.iccOpenLogicalChannel(rILRequest.mSerial, RILUtils.convertNullToEmptyString(str), i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void iccCloseLogicalChannel(final int i, final boolean z, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("iccCloseLogicalChannel", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMERGENCY_IFACE_ONLY, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " channel = " + i + " isEs10 = " + z);
            radioServiceInvokeHelper(5, obtainRequest, "iccCloseLogicalChannel", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda159
                public final void runOrThrow() {
                    RIL.lambda$iccCloseLogicalChannel$119(RadioSimProxy.this, obtainRequest, i, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$iccCloseLogicalChannel$119(RadioSimProxy radioSimProxy, RILRequest rILRequest, int i, boolean z) throws Exception {
        radioSimProxy.iccCloseLogicalChannel(rILRequest.mSerial, i, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void iccTransmitApduLogicalChannel(final int i, final int i2, final int i3, final int i4, final int i5, final int i6, final String str, final boolean z, Message message) {
        if (i <= 0) {
            throw new RuntimeException("Invalid channel in iccTransmitApduLogicalChannel: " + i);
        }
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("iccTransmitApduLogicalChannel", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_MISMATCH, message, this.mRILDefaultWorkSource);
            if (TelephonyUtils.IS_DEBUGGABLE) {
                riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + String.format(" channel = %d", Integer.valueOf(i)) + String.format(" cla = 0x%02X ins = 0x%02X", Integer.valueOf(i2), Integer.valueOf(i3)) + String.format(" p1 = 0x%02X p2 = 0x%02X p3 = 0x%02X", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)) + " isEs10Command = " + z + " data = " + str);
            } else {
                riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            }
            radioServiceInvokeHelper(5, obtainRequest, "iccTransmitApduLogicalChannel", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda119
                public final void runOrThrow() {
                    RIL.lambda$iccTransmitApduLogicalChannel$120(RadioSimProxy.this, obtainRequest, i, i2, i3, i4, i5, i6, str, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$iccTransmitApduLogicalChannel$120(RadioSimProxy radioSimProxy, RILRequest rILRequest, int i, int i2, int i3, int i4, int i5, int i6, String str, boolean z) throws Exception {
        radioSimProxy.iccTransmitApduLogicalChannel(rILRequest.mSerial, i, i2, i3, i4, i5, i6, str, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void nvReadItem(final int i, Message message, WorkSource workSource) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("nvReadItem", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_COMPANION_IFACE_IN_USE, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " itemId = " + i);
            radioServiceInvokeHelper(3, obtainRequest, "nvReadItem", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda136
                public final void runOrThrow() {
                    RIL.lambda$nvReadItem$121(RadioModemProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$nvReadItem$121(RadioModemProxy radioModemProxy, RILRequest rILRequest, int i) throws Exception {
        radioModemProxy.nvReadItem(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void nvWriteItem(final int i, final String str, Message message, WorkSource workSource) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("nvWriteItem", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IP_ADDRESS_MISMATCH, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " itemId = " + i + " itemValue = " + str);
            radioServiceInvokeHelper(3, obtainRequest, "nvWriteItem", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda65
                public final void runOrThrow() {
                    RIL.lambda$nvWriteItem$122(RadioModemProxy.this, obtainRequest, i, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$nvWriteItem$122(RadioModemProxy radioModemProxy, RILRequest rILRequest, int i, String str) throws Exception {
        radioModemProxy.nvWriteItem(rILRequest.mSerial, i, RILUtils.convertNullToEmptyString(str));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void nvWriteCdmaPrl(final byte[] bArr, Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("nvWriteCdmaPrl", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " PreferredRoamingList = 0x" + IccUtils.bytesToHexString(bArr));
            radioServiceInvokeHelper(3, obtainRequest, "nvWriteCdmaPrl", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda165
                public final void runOrThrow() {
                    RIL.lambda$nvWriteCdmaPrl$123(RadioModemProxy.this, obtainRequest, bArr);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$nvWriteCdmaPrl$123(RadioModemProxy radioModemProxy, RILRequest rILRequest, byte[] bArr) throws Exception {
        radioModemProxy.nvWriteCdmaPrl(rILRequest.mSerial, bArr);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void nvResetConfig(final int i, Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("nvResetConfig", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMM_ACCESS_BARRED_INFINITE_RETRY, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " resetType = " + i);
            radioServiceInvokeHelper(3, obtainRequest, "nvResetConfig", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda148
                public final void runOrThrow() {
                    RIL.lambda$nvResetConfig$124(RadioModemProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$nvResetConfig$124(RadioModemProxy radioModemProxy, RILRequest rILRequest, int i) throws Exception {
        radioModemProxy.nvResetConfig(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void setUiccSubscription(final int i, final int i2, final int i3, final int i4, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("setUiccSubscription", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_AUTH_FAILURE_ON_EMERGENCY_CALL, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " slot = " + i + " appIndex = " + i2 + " subId = " + i3 + " subStatus = " + i4);
            radioServiceInvokeHelper(5, obtainRequest, "setUiccSubscription", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda8
                public final void runOrThrow() {
                    RIL.lambda$setUiccSubscription$125(RadioSimProxy.this, obtainRequest, i, i2, i3, i4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUiccSubscription$125(RadioSimProxy radioSimProxy, RILRequest rILRequest, int i, int i2, int i3, int i4) throws Exception {
        radioSimProxy.setUiccSubscription(rILRequest.mSerial, i, i2, i3, i4);
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void setDataAllowed(final boolean z, Message message) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("setDataAllowed", radioDataProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_DNS_ADDR, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " allowed = " + z);
            radioServiceInvokeHelper(1, obtainRequest, "setDataAllowed", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda93
                public final void runOrThrow() {
                    RIL.lambda$setDataAllowed$126(RadioDataProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDataAllowed$126(RadioDataProxy radioDataProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioDataProxy.setDataAllowed(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getHardwareConfig(Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("getHardwareConfig", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_OR_DNS_ADDRESS, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(3, obtainRequest, "getHardwareConfig", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda33
                public final void runOrThrow() {
                    RIL.lambda$getHardwareConfig$127(RadioModemProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getHardwareConfig$127(RadioModemProxy radioModemProxy, RILRequest rILRequest) throws Exception {
        radioModemProxy.getHardwareConfig(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void requestIccSimAuthentication(final int i, final String str, final String str2, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("requestIccSimAuthentication", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(125, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "requestIccSimAuthentication", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda36
                public final void runOrThrow() {
                    RIL.lambda$requestIccSimAuthentication$128(RadioSimProxy.this, obtainRequest, i, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestIccSimAuthentication$128(RadioSimProxy radioSimProxy, RILRequest rILRequest, int i, String str, String str2) throws Exception {
        radioSimProxy.requestIccSimAuthentication(rILRequest.mSerial, i, RILUtils.convertNullToEmptyString(str), RILUtils.convertNullToEmptyString(str2));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setDataProfile(final DataProfile[] dataProfileArr, Message message) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("setDataProfile", radioDataProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(128, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " with data profiles : ");
            for (DataProfile dataProfile : dataProfileArr) {
                riljLog(dataProfile.toString());
            }
            radioServiceInvokeHelper(1, obtainRequest, "setDataProfile", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda66
                public final void runOrThrow() {
                    RIL.lambda$setDataProfile$129(RadioDataProxy.this, obtainRequest, dataProfileArr);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDataProfile$129(RadioDataProxy radioDataProxy, RILRequest rILRequest, DataProfile[] dataProfileArr) throws Exception {
        radioDataProxy.setDataProfile(rILRequest.mSerial, dataProfileArr);
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void requestShutdown(Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("requestShutdown", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(129, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(3, obtainRequest, "requestShutdown", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda121
                public final void runOrThrow() {
                    RIL.lambda$requestShutdown$130(RadioModemProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestShutdown$130(RadioModemProxy radioModemProxy, RILRequest rILRequest) throws Exception {
        radioModemProxy.requestShutdown(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void getRadioCapability(Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("getRadioCapability", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(130, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(3, obtainRequest, "getRadioCapability", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda110
                public final void runOrThrow() {
                    RIL.lambda$getRadioCapability$131(RadioModemProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getRadioCapability$131(RadioModemProxy radioModemProxy, RILRequest rILRequest) throws Exception {
        radioModemProxy.getRadioCapability(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void setRadioCapability(final RadioCapability radioCapability, Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("setRadioCapability", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(131, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " RadioCapability = " + radioCapability.toString());
            radioServiceInvokeHelper(3, obtainRequest, "setRadioCapability", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda98
                public final void runOrThrow() {
                    RIL.lambda$setRadioCapability$132(RadioModemProxy.this, obtainRequest, radioCapability);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setRadioCapability$132(RadioModemProxy radioModemProxy, RILRequest rILRequest, RadioCapability radioCapability) throws Exception {
        radioModemProxy.setRadioCapability(rILRequest.mSerial, radioCapability);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setDataThrottling(Message message, WorkSource workSource, final int i, final long j) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("setDataThrottling", radioDataProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(NetworkStackConstants.VENDOR_SPECIFIC_IE_ID, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " dataThrottlingAction = " + i + " completionWindowMillis " + j);
            radioServiceInvokeHelper(1, obtainRequest, "setDataThrottling", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda105
                public final void runOrThrow() {
                    RIL.lambda$setDataThrottling$133(RadioDataProxy.this, obtainRequest, i, j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDataThrottling$133(RadioDataProxy radioDataProxy, RILRequest rILRequest, int i, long j) throws Exception {
        radioDataProxy.setDataThrottling(rILRequest.mSerial, (byte) i, j);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getModemActivityInfo(Message message, WorkSource workSource) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("getModemActivityInfo", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(NetworkStackConstants.ICMPV6_NEIGHBOR_SOLICITATION, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(3, obtainRequest, "getModemActivityInfo", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda137
                public final void runOrThrow() {
                    RIL.this.lambda$getModemActivityInfo$134(radioModemProxy, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getModemActivityInfo$134(RadioModemProxy radioModemProxy, RILRequest rILRequest) throws Exception {
        radioModemProxy.getModemActivityInfo(rILRequest.mSerial);
        this.mRilHandler.sendMessageDelayed(this.mRilHandler.obtainMessage(5, Integer.valueOf(rILRequest.mSerial)), 2000L);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setAllowedCarriers(final CarrierRestrictionRules carrierRestrictionRules, Message message, WorkSource workSource) {
        Objects.requireNonNull(carrierRestrictionRules, "Carrier restriction cannot be null.");
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("setAllowedCarriers", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(NetworkStackConstants.ICMPV6_NEIGHBOR_ADVERTISEMENT, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " params: " + carrierRestrictionRules);
            radioServiceInvokeHelper(5, obtainRequest, "setAllowedCarriers", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda103
                public final void runOrThrow() {
                    RIL.lambda$setAllowedCarriers$135(RadioSimProxy.this, obtainRequest, carrierRestrictionRules);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAllowedCarriers$135(RadioSimProxy radioSimProxy, RILRequest rILRequest, CarrierRestrictionRules carrierRestrictionRules) throws Exception {
        radioSimProxy.setAllowedCarriers(rILRequest.mSerial, carrierRestrictionRules);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getAllowedCarriers(Message message, WorkSource workSource) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("getAllowedCarriers", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(137, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "getAllowedCarriers", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda12
                public final void runOrThrow() {
                    RIL.lambda$getAllowedCarriers$136(RadioSimProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAllowedCarriers$136(RadioSimProxy radioSimProxy, RILRequest rILRequest) throws Exception {
        radioSimProxy.getAllowedCarriers(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendDeviceState(final int i, final boolean z, Message message) {
        final RadioModemProxy radioModemProxy = (RadioModemProxy) getRadioServiceProxy(RadioModemProxy.class);
        if (canMakeRequest("sendDeviceState", radioModemProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(138, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " " + i + ":" + z);
            radioServiceInvokeHelper(3, obtainRequest, "sendDeviceState", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda108
                public final void runOrThrow() {
                    RIL.lambda$sendDeviceState$137(RadioModemProxy.this, obtainRequest, i, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendDeviceState$137(RadioModemProxy radioModemProxy, RILRequest rILRequest, int i, boolean z) throws Exception {
        radioModemProxy.sendDeviceState(rILRequest.mSerial, i, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setUnsolResponseFilter(final int i, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setUnsolResponseFilter", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(139, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " " + i);
            radioServiceInvokeHelper(4, obtainRequest, "setUnsolResponseFilter", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda118
                public final void runOrThrow() {
                    RIL.lambda$setUnsolResponseFilter$138(RadioNetworkProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUnsolResponseFilter$138(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, int i) throws Exception {
        radioNetworkProxy.setIndicationFilter(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setSignalStrengthReportingCriteria(@NonNull final List<SignalThresholdInfo> list, @Nullable Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setSignalStrengthReportingCriteria", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(202, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "setSignalStrengthReportingCriteria", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda167
                public final void runOrThrow() {
                    RIL.lambda$setSignalStrengthReportingCriteria$139(RadioNetworkProxy.this, obtainRequest, list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSignalStrengthReportingCriteria$139(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, List list) throws Exception {
        radioNetworkProxy.setSignalStrengthReportingCriteria(rILRequest.mSerial, list);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setLinkCapacityReportingCriteria(final int i, final int i2, final int i3, final int[] iArr, final int[] iArr2, final int i4, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setLinkCapacityReportingCriteria", radioNetworkProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(203, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "setLinkCapacityReportingCriteria", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda46
                public final void runOrThrow() {
                    RIL.lambda$setLinkCapacityReportingCriteria$140(RadioNetworkProxy.this, obtainRequest, i, i2, i3, iArr, iArr2, i4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setLinkCapacityReportingCriteria$140(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, int i, int i2, int i3, int[] iArr, int[] iArr2, int i4) throws Exception {
        radioNetworkProxy.setLinkCapacityReportingCriteria(rILRequest.mSerial, i, i2, i3, iArr, iArr2, i4);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setSimCardPower(final int i, Message message, WorkSource workSource) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("setSimCardPower", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(SmsMessage.MAX_USER_DATA_BYTES, message, getDefaultWorkSourceIfInvalid(workSource));
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " " + i);
            radioServiceInvokeHelper(5, obtainRequest, "setSimCardPower", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    RIL.lambda$setSimCardPower$141(RadioSimProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSimCardPower$141(RadioSimProxy radioSimProxy, RILRequest rILRequest, int i) throws Exception {
        radioSimProxy.setSimCardPower(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCarrierInfoForImsiEncryption(final ImsiEncryptionInfo imsiEncryptionInfo, Message message) {
        Objects.requireNonNull(imsiEncryptionInfo, "ImsiEncryptionInfo cannot be null.");
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("setCarrierInfoForImsiEncryption", radioSimProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(141, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "setCarrierInfoForImsiEncryption", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda77
                public final void runOrThrow() {
                    RIL.lambda$setCarrierInfoForImsiEncryption$142(RadioSimProxy.this, obtainRequest, imsiEncryptionInfo);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCarrierInfoForImsiEncryption$142(RadioSimProxy radioSimProxy, RILRequest rILRequest, ImsiEncryptionInfo imsiEncryptionInfo) throws Exception {
        radioSimProxy.setCarrierInfoForImsiEncryption(rILRequest.mSerial, imsiEncryptionInfo);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void startNattKeepalive(final int i, final KeepalivePacketData keepalivePacketData, final int i2, final Message message) {
        Objects.requireNonNull(keepalivePacketData, "KeepaliveRequest cannot be null.");
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("startNattKeepalive", radioDataProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(144, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(1, obtainRequest, "startNattKeepalive", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda32
                public final void runOrThrow() {
                    RIL.lambda$startNattKeepalive$143(RadioDataProxy.this, obtainRequest, i, keepalivePacketData, i2, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startNattKeepalive$143(RadioDataProxy radioDataProxy, RILRequest rILRequest, int i, KeepalivePacketData keepalivePacketData, int i2, Message message) throws Exception {
        radioDataProxy.startKeepalive(rILRequest.mSerial, i, keepalivePacketData, i2, message);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void stopNattKeepalive(final int i, Message message) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("stopNattKeepalive", radioDataProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(145, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(1, obtainRequest, "stopNattKeepalive", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda47
                public final void runOrThrow() {
                    RIL.lambda$stopNattKeepalive$144(RadioDataProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopNattKeepalive$144(RadioDataProxy radioDataProxy, RILRequest rILRequest, int i) throws Exception {
        radioDataProxy.stopKeepalive(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void enableUiccApplications(final boolean z, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("enableUiccApplications", radioSimProxy, message, RADIO_HAL_VERSION_1_5)) {
            final RILRequest obtainRequest = obtainRequest(BerTlv.BER_PROACTIVE_COMMAND_TAG, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " " + z);
            radioServiceInvokeHelper(5, obtainRequest, "enableUiccApplications", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda145
                public final void runOrThrow() {
                    RIL.lambda$enableUiccApplications$145(RadioSimProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$enableUiccApplications$145(RadioSimProxy radioSimProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioSimProxy.enableUiccApplications(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void areUiccApplicationsEnabled(Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("areUiccApplicationsEnabled", radioSimProxy, message, RADIO_HAL_VERSION_1_5)) {
            final RILRequest obtainRequest = obtainRequest(209, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "areUiccApplicationsEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda51
                public final void runOrThrow() {
                    RIL.lambda$areUiccApplicationsEnabled$146(RadioSimProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$areUiccApplicationsEnabled$146(RadioSimProxy radioSimProxy, RILRequest rILRequest) throws Exception {
        radioSimProxy.areUiccApplicationsEnabled(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public boolean canToggleUiccApplicationsEnablement() {
        return canMakeRequest("canToggleUiccApplicationsEnablement", getRadioServiceProxy(RadioSimProxy.class), null, RADIO_HAL_VERSION_1_5);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void handleCallSetupRequestFromSim(final boolean z, Message message) {
        final RadioVoiceProxy radioVoiceProxy = (RadioVoiceProxy) getRadioServiceProxy(RadioVoiceProxy.class);
        if (canMakeRequest("handleCallSetupRequestFromSim", radioVoiceProxy, message, RADIO_HAL_VERSION_1_4)) {
            final RILRequest obtainRequest = obtainRequest(71, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(6, obtainRequest, "handleCallSetupRequestFromSim", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda83
                public final void runOrThrow() {
                    RIL.lambda$handleCallSetupRequestFromSim$147(RadioVoiceProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleCallSetupRequestFromSim$147(RadioVoiceProxy radioVoiceProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioVoiceProxy.handleStkCallSetupRequestFromSim(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getBarringInfo(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getBarringInfo", radioNetworkProxy, message, RADIO_HAL_VERSION_1_5)) {
            final RILRequest obtainRequest = obtainRequest(211, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "getBarringInfo", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda43
                public final void runOrThrow() {
                    RIL.lambda$getBarringInfo$148(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBarringInfo$148(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getBarringInfo(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void allocatePduSessionId(Message message) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("allocatePduSessionId", radioDataProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(215, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(1, obtainRequest, "allocatePduSessionId", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda132
                public final void runOrThrow() {
                    RIL.lambda$allocatePduSessionId$149(RadioDataProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$allocatePduSessionId$149(RadioDataProxy radioDataProxy, RILRequest rILRequest) throws Exception {
        radioDataProxy.allocatePduSessionId(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void releasePduSessionId(Message message, final int i) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("releasePduSessionId", radioDataProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(216, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(1, obtainRequest, "releasePduSessionId", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda91
                public final void runOrThrow() {
                    RIL.lambda$releasePduSessionId$150(RadioDataProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$releasePduSessionId$150(RadioDataProxy radioDataProxy, RILRequest rILRequest, int i) throws Exception {
        radioDataProxy.releasePduSessionId(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void startHandover(Message message, final int i) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("startHandover", radioDataProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(217, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(1, obtainRequest, "startHandover", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda94
                public final void runOrThrow() {
                    RIL.lambda$startHandover$151(RadioDataProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startHandover$151(RadioDataProxy radioDataProxy, RILRequest rILRequest, int i) throws Exception {
        radioDataProxy.startHandover(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void cancelHandover(Message message, final int i) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("cancelHandover", radioDataProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(218, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(1, obtainRequest, "cancelHandover", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda171
                public final void runOrThrow() {
                    RIL.lambda$cancelHandover$152(RadioDataProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$cancelHandover$152(RadioDataProxy radioDataProxy, RILRequest rILRequest, int i) throws Exception {
        radioDataProxy.cancelHandover(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getSlicingConfig(Message message) {
        final RadioDataProxy radioDataProxy = (RadioDataProxy) getRadioServiceProxy(RadioDataProxy.class);
        if (canMakeRequest("getSlicingConfig", radioDataProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(224, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(1, obtainRequest, "getSlicingConfig", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda151
                public final void runOrThrow() {
                    RIL.lambda$getSlicingConfig$153(RadioDataProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSlicingConfig$153(RadioDataProxy radioDataProxy, RILRequest rILRequest) throws Exception {
        radioDataProxy.getSlicingConfig(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void getSimPhonebookRecords(Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("getSimPhonebookRecords", radioSimProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(150, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "getSimPhonebookRecords", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda155
                public final void runOrThrow() {
                    RIL.lambda$getSimPhonebookRecords$154(RadioSimProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSimPhonebookRecords$154(RadioSimProxy radioSimProxy, RILRequest rILRequest) throws Exception {
        radioSimProxy.getSimPhonebookRecords(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void getSimPhonebookCapacity(Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("getSimPhonebookCapacity", radioSimProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(149, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(5, obtainRequest, "getSimPhonebookCapacity", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda173
                public final void runOrThrow() {
                    RIL.lambda$getSimPhonebookCapacity$155(RadioSimProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSimPhonebookCapacity$155(RadioSimProxy radioSimProxy, RILRequest rILRequest) throws Exception {
        radioSimProxy.getSimPhonebookCapacity(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void updateSimPhonebookRecord(final SimPhonebookRecord simPhonebookRecord, Message message) {
        final RadioSimProxy radioSimProxy = (RadioSimProxy) getRadioServiceProxy(RadioSimProxy.class);
        if (canMakeRequest("updateSimPhonebookRecord", radioSimProxy, message, RADIO_HAL_VERSION_1_6)) {
            final RILRequest obtainRequest = obtainRequest(151, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " with " + simPhonebookRecord.toString());
            radioServiceInvokeHelper(5, obtainRequest, "updateSimPhonebookRecord", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda161
                public final void runOrThrow() {
                    RIL.lambda$updateSimPhonebookRecord$156(RadioSimProxy.this, obtainRequest, simPhonebookRecord);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateSimPhonebookRecord$156(RadioSimProxy radioSimProxy, RILRequest rILRequest, SimPhonebookRecord simPhonebookRecord) throws Exception {
        radioSimProxy.updateSimPhonebookRecords(rILRequest.mSerial, simPhonebookRecord);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setUsageSetting(Message message, final int i) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setUsageSetting", radioNetworkProxy, message, RADIO_HAL_VERSION_2_0)) {
            final RILRequest obtainRequest = obtainRequest(227, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "setUsageSetting", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda61
                public final void runOrThrow() {
                    RIL.lambda$setUsageSetting$157(RadioNetworkProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUsageSetting$157(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, int i) throws Exception {
        radioNetworkProxy.setUsageSetting(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void getUsageSetting(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("getUsageSetting", radioNetworkProxy, message, RADIO_HAL_VERSION_2_0)) {
            final RILRequest obtainRequest = obtainRequest(228, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "getUsageSetting", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda15
                public final void runOrThrow() {
                    RIL.lambda$getUsageSetting$158(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getUsageSetting$158(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.getUsageSetting(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setSrvccCallInfo(final SrvccConnection[] srvccConnectionArr, Message message) {
        final RadioImsProxy radioImsProxy = (RadioImsProxy) getRadioServiceProxy(RadioImsProxy.class);
        if (canMakeRequest("setSrvccCallInfo", radioImsProxy, message, RADIO_HAL_VERSION_2_0)) {
            final RILRequest obtainRequest = obtainRequest(233, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(7, obtainRequest, "setSrvccCallInfo", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda41
                public final void runOrThrow() {
                    RIL.lambda$setSrvccCallInfo$159(RadioImsProxy.this, obtainRequest, srvccConnectionArr);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSrvccCallInfo$159(RadioImsProxy radioImsProxy, RILRequest rILRequest, SrvccConnection[] srvccConnectionArr) throws Exception {
        radioImsProxy.setSrvccCallInfo(rILRequest.mSerial, RILUtils.convertToHalSrvccCall(srvccConnectionArr));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void updateImsRegistrationInfo(int i, int i2, int i3, int i4, Message message) {
        final RadioImsProxy radioImsProxy = (RadioImsProxy) getRadioServiceProxy(RadioImsProxy.class);
        if (canMakeRequest("updateImsRegistrationInfo", radioImsProxy, message, RADIO_HAL_VERSION_2_0)) {
            final RILRequest obtainRequest = obtainRequest(234, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " state=" + i + ", radioTech=" + i2 + ", suggested=" + i3 + ", cap=" + i4);
            final ImsRegistration imsRegistration = new ImsRegistration();
            imsRegistration.regState = RILUtils.convertImsRegistrationState(i);
            imsRegistration.accessNetworkType = RILUtils.convertImsRegistrationTech(i2);
            imsRegistration.suggestedAction = i3;
            imsRegistration.capabilities = RILUtils.convertImsCapability(i4);
            radioServiceInvokeHelper(7, obtainRequest, "updateImsRegistrationInfo", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda162
                public final void runOrThrow() {
                    RIL.lambda$updateImsRegistrationInfo$160(RadioImsProxy.this, obtainRequest, imsRegistration);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateImsRegistrationInfo$160(RadioImsProxy radioImsProxy, RILRequest rILRequest, ImsRegistration imsRegistration) throws Exception {
        radioImsProxy.updateImsRegistrationInfo(rILRequest.mSerial, imsRegistration);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void startImsTraffic(final int i, final int i2, final int i3, final int i4, Message message) {
        final RadioImsProxy radioImsProxy = (RadioImsProxy) getRadioServiceProxy(RadioImsProxy.class);
        if (canMakeRequest("startImsTraffic", radioImsProxy, message, RADIO_HAL_VERSION_2_0)) {
            final RILRequest obtainRequest = obtainRequest(235, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + "{" + i + ", " + i2 + ", " + i3 + ", " + i4 + "}");
            radioServiceInvokeHelper(7, obtainRequest, "startImsTraffic", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda152
                public final void runOrThrow() {
                    RIL.lambda$startImsTraffic$161(RadioImsProxy.this, obtainRequest, i, i2, i3, i4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startImsTraffic$161(RadioImsProxy radioImsProxy, RILRequest rILRequest, int i, int i2, int i3, int i4) throws Exception {
        radioImsProxy.startImsTraffic(rILRequest.mSerial, i, RILUtils.convertImsTrafficType(i2), i3, RILUtils.convertImsTrafficDirection(i4));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void stopImsTraffic(final int i, Message message) {
        final RadioImsProxy radioImsProxy = (RadioImsProxy) getRadioServiceProxy(RadioImsProxy.class);
        if (canMakeRequest("stopImsTraffic", radioImsProxy, message, RADIO_HAL_VERSION_2_0)) {
            final RILRequest obtainRequest = obtainRequest(236, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + "{" + i + "}");
            radioServiceInvokeHelper(7, obtainRequest, "stopImsTraffic", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda139
                public final void runOrThrow() {
                    RIL.lambda$stopImsTraffic$162(RadioImsProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopImsTraffic$162(RadioImsProxy radioImsProxy, RILRequest rILRequest, int i) throws Exception {
        radioImsProxy.stopImsTraffic(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void triggerEpsFallback(final int i, Message message) {
        final RadioImsProxy radioImsProxy = (RadioImsProxy) getRadioServiceProxy(RadioImsProxy.class);
        if (canMakeRequest("triggerEpsFallback", radioImsProxy, message, RADIO_HAL_VERSION_2_0)) {
            final RILRequest obtainRequest = obtainRequest(238, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " reason=" + i);
            radioServiceInvokeHelper(7, obtainRequest, "triggerEpsFallback", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda92
                public final void runOrThrow() {
                    RIL.lambda$triggerEpsFallback$163(RadioImsProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$triggerEpsFallback$163(RadioImsProxy radioImsProxy, RILRequest rILRequest, int i) throws Exception {
        radioImsProxy.triggerEpsFallback(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void sendAnbrQuery(final int i, final int i2, final int i3, Message message) {
        final RadioImsProxy radioImsProxy = (RadioImsProxy) getRadioServiceProxy(RadioImsProxy.class);
        if (canMakeRequest("sendAnbrQuery", radioImsProxy, message, RADIO_HAL_VERSION_2_0)) {
            final RILRequest obtainRequest = obtainRequest(237, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(7, obtainRequest, "sendAnbrQuery", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda168
                public final void runOrThrow() {
                    RIL.lambda$sendAnbrQuery$164(RadioImsProxy.this, obtainRequest, i, i2, i3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendAnbrQuery$164(RadioImsProxy radioImsProxy, RILRequest rILRequest, int i, int i2, int i3) throws Exception {
        radioImsProxy.sendAnbrQuery(rILRequest.mSerial, i, i2, i3);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setEmergencyMode(final int i, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setEmergencyMode", radioNetworkProxy, message, RADIO_HAL_VERSION_2_1)) {
            final RILRequest obtainRequest = obtainRequest(229, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " mode=" + EmergencyConstants.emergencyModeToString(i));
            radioServiceInvokeHelper(4, obtainRequest, "setEmergencyMode", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda34
                public final void runOrThrow() {
                    RIL.lambda$setEmergencyMode$165(RadioNetworkProxy.this, obtainRequest, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setEmergencyMode$165(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, int i) throws Exception {
        radioNetworkProxy.setEmergencyMode(rILRequest.mSerial, i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void triggerEmergencyNetworkScan(@NonNull final int[] iArr, final int i, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("triggerEmergencyNetworkScan", radioNetworkProxy, message, RADIO_HAL_VERSION_2_1)) {
            final RILRequest obtainRequest = obtainRequest(230, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " networkType=" + RILUtils.accessNetworkTypesToString(iArr) + ", scanType=" + RILUtils.scanTypeToString(i));
            radioServiceInvokeHelper(4, obtainRequest, "triggerEmergencyNetworkScan", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda117
                public final void runOrThrow() {
                    RIL.lambda$triggerEmergencyNetworkScan$166(RadioNetworkProxy.this, obtainRequest, iArr, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$triggerEmergencyNetworkScan$166(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, int[] iArr, int i) throws Exception {
        radioNetworkProxy.triggerEmergencyNetworkScan(rILRequest.mSerial, RILUtils.convertEmergencyNetworkScanTrigger(iArr, i));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void cancelEmergencyNetworkScan(final boolean z, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("cancelEmergencyNetworkScan", radioNetworkProxy, message, RADIO_HAL_VERSION_2_1)) {
            final RILRequest obtainRequest = obtainRequest(231, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " resetScan=" + z);
            radioServiceInvokeHelper(4, obtainRequest, "cancelEmergencyNetworkScan", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda26
                public final void runOrThrow() {
                    RIL.lambda$cancelEmergencyNetworkScan$167(RadioNetworkProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$cancelEmergencyNetworkScan$167(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioNetworkProxy.cancelEmergencyNetworkScan(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void exitEmergencyMode(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("exitEmergencyMode", radioNetworkProxy, message, RADIO_HAL_VERSION_2_1)) {
            final RILRequest obtainRequest = obtainRequest(232, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "exitEmergencyMode", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda24
                public final void runOrThrow() {
                    RIL.lambda$exitEmergencyMode$168(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$exitEmergencyMode$168(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.exitEmergencyMode(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setNullCipherAndIntegrityEnabled(final boolean z, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setNullCipherAndIntegrityEnabled", radioNetworkProxy, message, RADIO_HAL_VERSION_2_1)) {
            final RILRequest obtainRequest = obtainRequest(239, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "setNullCipherAndIntegrityEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda113
                public final void runOrThrow() {
                    RIL.lambda$setNullCipherAndIntegrityEnabled$169(RadioNetworkProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setNullCipherAndIntegrityEnabled$169(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioNetworkProxy.setNullCipherAndIntegrityEnabled(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void isNullCipherAndIntegrityEnabled(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("isNullCipherAndIntegrityEnabled", radioNetworkProxy, message, RADIO_HAL_VERSION_2_1)) {
            final RILRequest obtainRequest = obtainRequest(CallFailCause.DIAL_MODIFIED_TO_SS, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "isNullCipherAndIntegrityEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda56
                public final void runOrThrow() {
                    RIL.lambda$isNullCipherAndIntegrityEnabled$170(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isNullCipherAndIntegrityEnabled$170(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.isNullCipherAndIntegrityEnabled(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void updateImsCallStatus(@NonNull final List<ImsCallInfo> list, Message message) {
        final RadioImsProxy radioImsProxy = (RadioImsProxy) getRadioServiceProxy(RadioImsProxy.class);
        if (canMakeRequest("updateImsCallStatus", radioImsProxy, message, RADIO_HAL_VERSION_2_0)) {
            final RILRequest obtainRequest = obtainRequest(240, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " " + list);
            radioServiceInvokeHelper(7, obtainRequest, "updateImsCallStatus", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda59
                public final void runOrThrow() {
                    RIL.lambda$updateImsCallStatus$171(RadioImsProxy.this, obtainRequest, list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateImsCallStatus$171(RadioImsProxy radioImsProxy, RILRequest rILRequest, List list) throws Exception {
        radioImsProxy.updateImsCallStatus(rILRequest.mSerial, RILUtils.convertImsCallInfo(list));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setN1ModeEnabled(final boolean z, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setN1ModeEnabled", radioNetworkProxy, message, RADIO_HAL_VERSION_2_1)) {
            final RILRequest obtainRequest = obtainRequest(CallFailCause.FDN_BLOCKED, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enable=" + z);
            radioServiceInvokeHelper(4, obtainRequest, "setN1ModeEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda45
                public final void runOrThrow() {
                    RIL.lambda$setN1ModeEnabled$172(RadioNetworkProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setN1ModeEnabled$172(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioNetworkProxy.setN1ModeEnabled(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void isN1ModeEnabled(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("isN1ModeEnabled", radioNetworkProxy, message, RADIO_HAL_VERSION_2_1)) {
            final RILRequest obtainRequest = obtainRequest(242, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "isN1ModeEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda28
                public final void runOrThrow() {
                    RIL.lambda$isN1ModeEnabled$173(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isN1ModeEnabled$173(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.isN1ModeEnabled(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setCellularIdentifierTransparencyEnabled(final boolean z, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setCellularIdentifierTransparencyEnabled", radioNetworkProxy, message, RADIO_HAL_VERSION_2_2)) {
            final RILRequest obtainRequest = obtainRequest(CallFailCause.RADIO_OFF, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enable=" + z);
            radioServiceInvokeHelper(4, obtainRequest, "setCellularIdentifierTransparencyEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda158
                public final void runOrThrow() {
                    RIL.lambda$setCellularIdentifierTransparencyEnabled$174(RadioNetworkProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCellularIdentifierTransparencyEnabled$174(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioNetworkProxy.setCellularIdentifierTransparencyEnabled(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void isCellularIdentifierTransparencyEnabled(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("isCellularIdentifierTransparencyEnabled", radioNetworkProxy, message, RADIO_HAL_VERSION_2_2)) {
            final RILRequest obtainRequest = obtainRequest(CallFailCause.DIAL_MODIFIED_TO_DIAL, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "isCellularIdentifierTransparencyEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda25
                public final void runOrThrow() {
                    RIL.lambda$isCellularIdentifierTransparencyEnabled$175(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isCellularIdentifierTransparencyEnabled$175(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.isCellularIdentifierTransparencyEnabled(rILRequest.mSerial);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setSecurityAlgorithmsUpdatedEnabled(final boolean z, Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("setSecurityAlgorithmsUpdatedEnabled", radioNetworkProxy, message, RADIO_HAL_VERSION_2_2)) {
            final RILRequest obtainRequest = obtainRequest(248, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest) + " enable=" + z);
            radioServiceInvokeHelper(4, obtainRequest, "setSecurityAlgorithmsUpdatedEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda64
                public final void runOrThrow() {
                    RIL.lambda$setSecurityAlgorithmsUpdatedEnabled$176(RadioNetworkProxy.this, obtainRequest, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSecurityAlgorithmsUpdatedEnabled$176(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest, boolean z) throws Exception {
        radioNetworkProxy.setSecurityAlgorithmsUpdatedEnabled(rILRequest.mSerial, z);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void isSecurityAlgorithmsUpdatedEnabled(Message message) {
        final RadioNetworkProxy radioNetworkProxy = (RadioNetworkProxy) getRadioServiceProxy(RadioNetworkProxy.class);
        if (canMakeRequest("isSecurityAlgorithmsUpdatedEnabled", radioNetworkProxy, message, RADIO_HAL_VERSION_2_2)) {
            final RILRequest obtainRequest = obtainRequest(CallFailCause.NO_VALID_SIM, message, this.mRILDefaultWorkSource);
            riljLog(obtainRequest.serialString() + "> " + RILUtils.requestToString(obtainRequest.mRequest));
            radioServiceInvokeHelper(4, obtainRequest, "isSecurityAlgorithmsUpdatedEnabled", new FunctionalUtils.ThrowingRunnable() { // from class: com.android.internal.telephony.RIL$$ExternalSyntheticLambda5
                public final void runOrThrow() {
                    RIL.lambda$isSecurityAlgorithmsUpdatedEnabled$177(RadioNetworkProxy.this, obtainRequest);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isSecurityAlgorithmsUpdatedEnabled$177(RadioNetworkProxy radioNetworkProxy, RILRequest rILRequest) throws Exception {
        radioNetworkProxy.isSecurityAlgorithmsUpdatedEnabled(rILRequest.mSerial);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void processIndication(int i, int i2) {
        if (i2 == 1) {
            sendAck(i);
            riljLog("Unsol response received; Sending ack to ril.cpp");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void processRequestAck(int i) {
        RILRequest rILRequest;
        synchronized (this.mRequestList) {
            rILRequest = this.mRequestList.get(i);
        }
        if (rILRequest == null) {
            riljLogw("processRequestAck: Unexpected solicited ack response! serial: " + i);
            return;
        }
        decrementWakeLock(rILRequest);
        riljLog(rILRequest.serialString() + " Ack < " + RILUtils.requestToString(rILRequest.mRequest));
    }

    @VisibleForTesting
    public RILRequest processResponse(RadioResponseInfo radioResponseInfo) {
        return processResponseInternal(0, radioResponseInfo.serial, radioResponseInfo.error, radioResponseInfo.type);
    }

    @VisibleForTesting
    public RILRequest processResponse_1_6(android.hardware.radio.V1_6.RadioResponseInfo radioResponseInfo) {
        return processResponseInternal(0, radioResponseInfo.serial, radioResponseInfo.error, radioResponseInfo.type);
    }

    public RILRequest processResponse(int i, android.hardware.radio.RadioResponseInfo radioResponseInfo) {
        return processResponseInternal(i, radioResponseInfo.serial, radioResponseInfo.error, radioResponseInfo.type);
    }

    private RILRequest processResponseInternal(int i, int i2, int i3, int i4) {
        RILRequest rILRequest;
        if (i4 == 1) {
            synchronized (this.mRequestList) {
                rILRequest = this.mRequestList.get(i2);
            }
            if (rILRequest == null) {
                riljLogw("Unexpected solicited ack response! sn: " + i2);
            } else {
                decrementWakeLock(rILRequest);
                RadioBugDetector radioBugDetector = this.mRadioBugDetector;
                if (radioBugDetector != null) {
                    radioBugDetector.detectRadioBug(rILRequest.mRequest, i3);
                }
                riljLog(rILRequest.serialString() + " Ack from " + serviceToString(i) + " < " + RILUtils.requestToString(rILRequest.mRequest));
            }
            return rILRequest;
        }
        RILRequest findAndRemoveRequestFromList = findAndRemoveRequestFromList(i2);
        if (findAndRemoveRequestFromList == null) {
            riljLoge("processResponse: Unexpected response! serial: " + i2 + ", error: " + i3);
            return null;
        }
        Trace.asyncTraceForTrackEnd(2097152L, "RIL", findAndRemoveRequestFromList.mSerial);
        addToRilHistogram(findAndRemoveRequestFromList);
        RadioBugDetector radioBugDetector2 = this.mRadioBugDetector;
        if (radioBugDetector2 != null) {
            radioBugDetector2.detectRadioBug(findAndRemoveRequestFromList.mRequest, i3);
        }
        if (i4 == 2) {
            sendAck(i);
            riljLog("Response received from " + serviceToString(i) + " for " + findAndRemoveRequestFromList.serialString() + " " + RILUtils.requestToString(findAndRemoveRequestFromList.mRequest) + " Sending ack to ril.cpp");
        }
        int i5 = findAndRemoveRequestFromList.mRequest;
        if (i5 == 3 || i5 == 5) {
            if (this.mIccStatusChangedRegistrants != null) {
                riljLog("ON enter sim puk fakeSimStatusChanged: reg count=" + this.mIccStatusChangedRegistrants.size());
                this.mIccStatusChangedRegistrants.notifyRegistrants();
            }
        } else if (i5 == 129) {
            setRadioState(2, false);
        }
        if (i3 != 0) {
            int i6 = findAndRemoveRequestFromList.mRequest;
            if ((i6 == 2 || i6 == 4 || i6 == 43 || i6 == 6 || i6 == 7) && this.mIccStatusChangedRegistrants != null) {
                riljLog("ON some errors fakeSimStatusChanged: reg count=" + this.mIccStatusChangedRegistrants.size());
                this.mIccStatusChangedRegistrants.notifyRegistrants();
            }
        } else if (findAndRemoveRequestFromList.mRequest == 14 && this.mTestingEmergencyCall.getAndSet(false) && this.mEmergencyCallbackModeRegistrant != null) {
            riljLog("testing emergency call, notify ECM Registrants");
            this.mEmergencyCallbackModeRegistrant.notifyRegistrant();
        }
        return findAndRemoveRequestFromList;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PROTECTED)
    public void processResponseDone(RILRequest rILRequest, RadioResponseInfo radioResponseInfo, Object obj) {
        processResponseDoneInternal(rILRequest, radioResponseInfo.error, radioResponseInfo.type, obj);
    }

    @VisibleForTesting
    public void processResponseDone_1_6(RILRequest rILRequest, android.hardware.radio.V1_6.RadioResponseInfo radioResponseInfo, Object obj) {
        processResponseDoneInternal(rILRequest, radioResponseInfo.error, radioResponseInfo.type, obj);
    }

    @VisibleForTesting
    public void processResponseDone(RILRequest rILRequest, android.hardware.radio.RadioResponseInfo radioResponseInfo, Object obj) {
        processResponseDoneInternal(rILRequest, radioResponseInfo.error, radioResponseInfo.type, obj);
    }

    private void processResponseDoneInternal(RILRequest rILRequest, int i, int i2, Object obj) {
        if (i == 0) {
            if (isLogOrTrace()) {
                String str = rILRequest.serialString() + "< " + RILUtils.requestToString(rILRequest.mRequest) + " " + retToString(rILRequest.mRequest, obj);
                riljLog(str);
                Trace.instantForTrack(2097152L, "RIL", str);
            }
        } else {
            if (isLogOrTrace()) {
                String str2 = rILRequest.serialString() + "< " + RILUtils.requestToString(rILRequest.mRequest) + " error " + i;
                riljLog(str2);
                Trace.instantForTrack(2097152L, "RIL", str2);
            }
            rILRequest.onError(i, obj);
        }
        processResponseCleanUp(rILRequest, i, i2, obj);
    }

    @VisibleForTesting
    public void processResponseFallback(RILRequest rILRequest, RadioResponseInfo radioResponseInfo, Object obj) {
        if (radioResponseInfo.error == 6) {
            riljLog(rILRequest.serialString() + "< " + RILUtils.requestToString(rILRequest.mRequest) + " request not supported, falling back");
        }
        processResponseCleanUp(rILRequest, radioResponseInfo.error, radioResponseInfo.type, obj);
    }

    private void processResponseCleanUp(RILRequest rILRequest, int i, int i2, Object obj) {
        if (rILRequest != null) {
            this.mMetrics.writeOnRilSolicitedResponse(this.mPhoneId.intValue(), rILRequest.mSerial, i, rILRequest.mRequest, obj);
            if (i2 == 0) {
                decrementWakeLock(rILRequest);
            }
            rILRequest.release();
        }
    }

    private void sendAck(int i) {
        RILRequest obtain = RILRequest.obtain(800, null, this.mRILDefaultWorkSource);
        acquireWakeLock(obtain, 1);
        if (i == 0) {
            IRadio radioProxy = getRadioProxy();
            if (radioProxy != null) {
                try {
                    radioProxy.responseAcknowledgement();
                } catch (RemoteException | RuntimeException e) {
                    handleRadioProxyExceptionForRR(0, "sendAck", e);
                    riljLoge("sendAck: " + e);
                }
            } else {
                riljLoge("Error trying to send ack, radioProxy = null");
            }
        } else {
            RadioServiceProxy radioServiceProxy = getRadioServiceProxy(i);
            if (!radioServiceProxy.isEmpty()) {
                try {
                    radioServiceProxy.responseAcknowledgement();
                } catch (RemoteException | RuntimeException e2) {
                    handleRadioProxyExceptionForRR(i, "sendAck", e2);
                    riljLoge("sendAck: " + e2);
                }
            } else {
                riljLoge("Error trying to send ack, serviceProxy is empty");
            }
        }
        obtain.release();
    }

    private WorkSource getDefaultWorkSourceIfInvalid(WorkSource workSource) {
        return workSource == null ? this.mRILDefaultWorkSource : workSource;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void acquireWakeLock(RILRequest rILRequest, int i) {
        synchronized (rILRequest) {
            try {
                if (rILRequest.mWakeLockType != -1) {
                    riljLog("Failed to acquire wakelock for " + rILRequest.serialString());
                    return;
                }
                if (i != 0) {
                    if (i == 1) {
                        synchronized (this.mAckWakeLock) {
                            this.mAckWakeLock.acquire();
                            this.mAckWlSequenceNum++;
                            Message obtainMessage = this.mRilHandler.obtainMessage(4);
                            obtainMessage.arg1 = this.mAckWlSequenceNum;
                            this.mRilHandler.sendMessageDelayed(obtainMessage, this.mAckWakeLockTimeout);
                        }
                        rILRequest.mWakeLockType = i;
                    }
                    riljLogw("Acquiring Invalid Wakelock type " + i);
                    return;
                }
                synchronized (this.mWakeLock) {
                    try {
                        if (this.mWakeLockCount == 0) {
                            this.mWakeLock.acquire();
                        }
                        this.mWakeLockCount++;
                        this.mWlSequenceNum++;
                        if (!this.mClientWakelockTracker.isClientActive(rILRequest.getWorkSourceClientId())) {
                            this.mActiveWakelockWorkSource.add(rILRequest.mWorkSource);
                            this.mWakeLock.setWorkSource(this.mActiveWakelockWorkSource);
                        }
                        this.mClientWakelockTracker.startTracking(rILRequest.mClientId, rILRequest.mRequest, rILRequest.mSerial, this.mWakeLockCount);
                        Message obtainMessage2 = this.mRilHandler.obtainMessage(2);
                        obtainMessage2.arg1 = this.mWlSequenceNum;
                        this.mRilHandler.sendMessageDelayed(obtainMessage2, this.mWakeLockTimeout);
                    } finally {
                    }
                }
                rILRequest.mWakeLockType = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public PowerManager.WakeLock getWakeLock(int i) {
        return i == 0 ? this.mWakeLock : this.mAckWakeLock;
    }

    @VisibleForTesting
    public RilHandler getRilHandler() {
        return this.mRilHandler;
    }

    @VisibleForTesting
    public SparseArray<RILRequest> getRilRequestList() {
        return this.mRequestList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void decrementWakeLock(RILRequest rILRequest) {
        synchronized (rILRequest) {
            try {
                int i = rILRequest.mWakeLockType;
                if (i != -1) {
                    if (i == 0) {
                        synchronized (this.mWakeLock) {
                            try {
                                ClientWakelockTracker clientWakelockTracker = this.mClientWakelockTracker;
                                String str = rILRequest.mClientId;
                                int i2 = rILRequest.mRequest;
                                int i3 = rILRequest.mSerial;
                                int i4 = this.mWakeLockCount;
                                clientWakelockTracker.stopTracking(str, i2, i3, i4 > 1 ? i4 - 1 : 0);
                                if (!this.mClientWakelockTracker.isClientActive(rILRequest.getWorkSourceClientId())) {
                                    this.mActiveWakelockWorkSource.remove(rILRequest.mWorkSource);
                                    this.mWakeLock.setWorkSource(this.mActiveWakelockWorkSource);
                                }
                                int i5 = this.mWakeLockCount;
                                if (i5 > 1) {
                                    this.mWakeLockCount = i5 - 1;
                                } else {
                                    this.mWakeLockCount = 0;
                                    this.mWakeLock.release();
                                }
                            } finally {
                            }
                        }
                    } else if (i != 1) {
                        riljLogw("Decrementing Invalid Wakelock type " + rILRequest.mWakeLockType);
                    }
                }
                rILRequest.mWakeLockType = -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean clearWakeLock(int i) {
        if (i == 0) {
            synchronized (this.mWakeLock) {
                try {
                    if (this.mWakeLockCount == 0 && !this.mWakeLock.isHeld()) {
                        return false;
                    }
                    riljLog("NOTE: mWakeLockCount is " + this.mWakeLockCount + " at time of clearing");
                    this.mWakeLockCount = 0;
                    this.mWakeLock.release();
                    this.mClientWakelockTracker.stopTrackingAll();
                    this.mActiveWakelockWorkSource = new WorkSource();
                    return true;
                } finally {
                }
            }
        }
        synchronized (this.mAckWakeLock) {
            try {
                if (!this.mAckWakeLock.isHeld()) {
                    return false;
                }
                this.mAckWakeLock.release();
                return true;
            } finally {
            }
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void clearRequestList(int i, boolean z) {
        synchronized (this.mRequestList) {
            try {
                int size = this.mRequestList.size();
                if (z) {
                    riljLog("clearRequestList  mWakeLockCount=" + this.mWakeLockCount + " mRequestList=" + size);
                }
                for (int i2 = 0; i2 < size; i2++) {
                    RILRequest valueAt = this.mRequestList.valueAt(i2);
                    if (z) {
                        riljLog(i2 + ": [" + valueAt.mSerial + "] " + RILUtils.requestToString(valueAt.mRequest));
                    }
                    valueAt.onError(i, null);
                    decrementWakeLock(valueAt);
                    valueAt.release();
                }
                this.mRequestList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage
    public RILRequest findAndRemoveRequestFromList(int i) {
        RILRequest rILRequest;
        synchronized (this.mRequestList) {
            try {
                rILRequest = this.mRequestList.get(i);
                if (rILRequest != null) {
                    this.mRequestList.remove(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rILRequest;
    }

    private void addToRilHistogram(RILRequest rILRequest) {
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() - rILRequest.mStartTimeMs);
        synchronized (sRilTimeHistograms) {
            try {
                TelephonyHistogram telephonyHistogram = sRilTimeHistograms.get(rILRequest.mRequest);
                if (telephonyHistogram == null) {
                    telephonyHistogram = new TelephonyHistogram(1, rILRequest.mRequest, 5);
                    sRilTimeHistograms.put(rILRequest.mRequest, telephonyHistogram);
                }
                telephonyHistogram.addTimeTaken(elapsedRealtime);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public RadioCapability makeStaticRadioCapability() {
        String string = this.mContext.getResources().getString(R.string.dump_heap_ready_notification);
        int rafTypeFromString = !TextUtils.isEmpty(string) ? RadioAccessFamily.rafTypeFromString(string) : 0;
        RadioCapability radioCapability = new RadioCapability(this.mPhoneId.intValue(), 0, 0, rafTypeFromString, PhoneConfigurationManager.SSSS, 1);
        riljLog("Faking RIL_REQUEST_GET_RADIO_CAPABILITY response using " + rafTypeFromString);
        return radioCapability;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage
    public static String retToString(int i, Object obj) {
        if (obj == null || i == 11 || i == 100 || i == 115 || i == 117 || i == 152 || i == 38 || i == 39) {
            return PhoneConfigurationManager.SSSS;
        }
        int i2 = 1;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            StringBuilder sb = new StringBuilder("{");
            if (length > 0) {
                sb.append(iArr[0]);
                while (i2 < length) {
                    sb.append(", ");
                    sb.append(iArr[i2]);
                    i2++;
                }
            }
            sb.append("}");
            return sb.toString();
        }
        if (obj instanceof String[]) {
            String[] strArr = (String[]) obj;
            int length2 = strArr.length;
            StringBuilder sb2 = new StringBuilder("{");
            if (length2 > 0) {
                if (i == 98) {
                    sb2.append(Rlog.pii("RILJ", strArr[0]));
                } else {
                    sb2.append(strArr[0]);
                }
                while (i2 < length2) {
                    sb2.append(", ");
                    sb2.append(strArr[i2]);
                    i2++;
                }
            }
            sb2.append("}");
            return sb2.toString();
        }
        if (i == 9) {
            StringBuilder sb3 = new StringBuilder("{");
            Iterator it = ((ArrayList) obj).iterator();
            while (it.hasNext()) {
                DriverCall driverCall = (DriverCall) it.next();
                sb3.append("[");
                sb3.append(driverCall);
                sb3.append("] ");
            }
            sb3.append("}");
            return sb3.toString();
        }
        if (i == 75) {
            StringBuilder sb4 = new StringBuilder("{");
            Iterator it2 = ((ArrayList) obj).iterator();
            while (it2.hasNext()) {
                NeighboringCellInfo neighboringCellInfo = (NeighboringCellInfo) it2.next();
                sb4.append("[");
                sb4.append(neighboringCellInfo);
                sb4.append("] ");
            }
            sb4.append("}");
            return sb4.toString();
        }
        if (i == 33) {
            StringBuilder sb5 = new StringBuilder("{");
            for (CallForwardInfo callForwardInfo : (CallForwardInfo[]) obj) {
                sb5.append("[");
                sb5.append(callForwardInfo);
                sb5.append("] ");
            }
            sb5.append("}");
            return sb5.toString();
        }
        if (i == 124) {
            StringBuilder sb6 = new StringBuilder(" ");
            Iterator it3 = ((ArrayList) obj).iterator();
            while (it3.hasNext()) {
                HardwareConfig hardwareConfig = (HardwareConfig) it3.next();
                sb6.append("[");
                sb6.append(hardwareConfig);
                sb6.append("] ");
            }
            return sb6.toString();
        }
        if (i == 235 || i == 1108) {
            StringBuilder sb7 = new StringBuilder("{");
            Object[] objArr = (Object[]) obj;
            sb7.append(((Integer) objArr[0]).intValue());
            sb7.append(", ");
            Object obj2 = objArr[1];
            if (obj2 != null) {
                ConnectionFailureInfo connectionFailureInfo = (ConnectionFailureInfo) obj2;
                sb7.append(connectionFailureInfo.getReason());
                sb7.append(", ");
                sb7.append(connectionFailureInfo.getCauseCode());
                sb7.append(", ");
                sb7.append(connectionFailureInfo.getWaitTimeMillis());
            } else {
                sb7.append("null");
            }
            sb7.append("}");
            return sb7.toString();
        }
        try {
            Class[] clsArr = new Class[0];
            if (obj.getClass().getMethod("toString", null).getDeclaringClass() != Object.class) {
                return obj.toString();
            }
        } catch (NoSuchMethodException e) {
            Rlog.e("RILJ", e.getMessage());
        }
        return RILUtils.convertToString(obj) + " [convertToString]";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeMetricsCallRing(char[] cArr) {
        this.mMetrics.writeRilCallRing(this.mPhoneId.intValue(), cArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeMetricsSrvcc(int i) {
        this.mMetrics.writeRilSrvcc(this.mPhoneId.intValue(), i);
        PhoneFactory.getPhone(this.mPhoneId.intValue()).getVoiceCallSessionStats().onRilSrvccStateChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeMetricsModemRestartEvent(String str) {
        this.mMetrics.writeModemRestartEvent(this.mPhoneId.intValue(), str);
        if (this.mPhoneId.intValue() == 0) {
            ModemRestartStats.onModemRestart(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void notifyRegistrantsRilConnectionChanged(int i) {
        this.mRilVersion = i;
        RegistrantList registrantList = this.mRilConnectedRegistrants;
        if (registrantList != null) {
            registrantList.notifyRegistrants(new AsyncResult((Object) null, new Integer(i), (Throwable) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage
    public void notifyRegistrantsCdmaInfoRec(CdmaInformationRecords cdmaInformationRecords) {
        Object obj = cdmaInformationRecords.record;
        if (obj instanceof CdmaInformationRecords.CdmaDisplayInfoRec) {
            if (this.mDisplayInfoRegistrants != null) {
                if (isLogOrTrace()) {
                    unsljLogRet(1027, cdmaInformationRecords.record);
                }
                this.mDisplayInfoRegistrants.notifyRegistrants(new AsyncResult((Object) null, cdmaInformationRecords.record, (Throwable) null));
                return;
            }
            return;
        }
        if (obj instanceof CdmaInformationRecords.CdmaSignalInfoRec) {
            if (this.mSignalInfoRegistrants != null) {
                if (isLogOrTrace()) {
                    unsljLogRet(1027, cdmaInformationRecords.record);
                }
                this.mSignalInfoRegistrants.notifyRegistrants(new AsyncResult((Object) null, cdmaInformationRecords.record, (Throwable) null));
                return;
            }
            return;
        }
        if (obj instanceof CdmaInformationRecords.CdmaNumberInfoRec) {
            if (this.mNumberInfoRegistrants != null) {
                if (isLogOrTrace()) {
                    unsljLogRet(1027, cdmaInformationRecords.record);
                }
                this.mNumberInfoRegistrants.notifyRegistrants(new AsyncResult((Object) null, cdmaInformationRecords.record, (Throwable) null));
                return;
            }
            return;
        }
        if (obj instanceof CdmaInformationRecords.CdmaRedirectingNumberInfoRec) {
            if (this.mRedirNumInfoRegistrants != null) {
                if (isLogOrTrace()) {
                    unsljLogRet(1027, cdmaInformationRecords.record);
                }
                this.mRedirNumInfoRegistrants.notifyRegistrants(new AsyncResult((Object) null, cdmaInformationRecords.record, (Throwable) null));
                return;
            }
            return;
        }
        if (obj instanceof CdmaInformationRecords.CdmaLineControlInfoRec) {
            if (this.mLineControlInfoRegistrants != null) {
                if (isLogOrTrace()) {
                    unsljLogRet(1027, cdmaInformationRecords.record);
                }
                this.mLineControlInfoRegistrants.notifyRegistrants(new AsyncResult((Object) null, cdmaInformationRecords.record, (Throwable) null));
                return;
            }
            return;
        }
        if (obj instanceof CdmaInformationRecords.CdmaT53ClirInfoRec) {
            if (this.mT53ClirInfoRegistrants != null) {
                if (isLogOrTrace()) {
                    unsljLogRet(1027, cdmaInformationRecords.record);
                }
                this.mT53ClirInfoRegistrants.notifyRegistrants(new AsyncResult((Object) null, cdmaInformationRecords.record, (Throwable) null));
                return;
            }
            return;
        }
        if (!(obj instanceof CdmaInformationRecords.CdmaT53AudioControlInfoRec) || this.mT53AudCntrlInfoRegistrants == null) {
            return;
        }
        if (isLogOrTrace()) {
            unsljLogRet(1027, cdmaInformationRecords.record);
        }
        this.mT53AudCntrlInfoRegistrants.notifyRegistrants(new AsyncResult((Object) null, cdmaInformationRecords.record, (Throwable) null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyRegistrantsImeiMappingChanged(ImeiInfo imeiInfo) {
        RegistrantList registrantList = this.mImeiInfoRegistrants;
        if (registrantList != null) {
            registrantList.notifyRegistrants(new AsyncResult((Object) null, imeiInfo, (Throwable) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage
    public void riljLog(String str) {
        Rlog.d("RILJ", str + " [PHONE" + this.mPhoneId + "]");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void riljLoge(String str) {
        Rlog.e("RILJ", str + " [PHONE" + this.mPhoneId + "]");
    }

    void riljLogw(String str) {
        Rlog.w("RILJ", str + " [PHONE" + this.mPhoneId + "]");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isLogvOrTrace() {
        return Trace.isTagEnabled(2097152L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage
    public void unsljLog(int i) {
        String responseToString = RILUtils.responseToString(i);
        riljLog("[UNSL]< " + responseToString);
        Trace.instantForTrack(2097152L, "RIL", responseToString);
        ((IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0])).oemCountUnsolMsg(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage
    public void unsljLogMore(int i, String str) {
        String str2 = RILUtils.responseToString(i) + " " + str;
        riljLog("[UNSL]< " + str2);
        Trace.instantForTrack(2097152L, "RIL", str2);
        ((IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0])).oemCountUnsolMsg(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage
    public void unsljLogRet(int i, Object obj) {
        String str = RILUtils.responseToString(i) + " " + retToString(i, obj);
        riljLog("[UNSL]< " + str);
        Trace.instantForTrack(2097152L, "RIL", str);
        ((IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0])).oemCountUnsolMsg(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UnsupportedAppUsage
    public void unsljLogvRet(int i, Object obj) {
        Trace.instantForTrack(2097152L, "RIL", RILUtils.responseToString(i) + " " + retToString(i, obj));
        ((IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0])).oemCountUnsolMsg(i);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public void setPhoneType(int i) {
        riljLog("setPhoneType=" + i + " old value=" + this.mPhoneType);
        this.mPhoneType = i;
    }

    @Override // com.android.internal.telephony.BaseCommands, com.android.internal.telephony.CommandsInterface
    public void testingEmergencyCall() {
        riljLog("testingEmergencyCall");
        this.mTestingEmergencyCall.set(true);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("RIL: " + this);
        printWriter.println(" " + this.mServiceProxies.get(1));
        printWriter.println(" " + this.mServiceProxies.get(2));
        printWriter.println(" " + this.mServiceProxies.get(3));
        printWriter.println(" " + this.mServiceProxies.get(4));
        printWriter.println(" " + this.mServiceProxies.get(5));
        printWriter.println(" " + this.mServiceProxies.get(6));
        printWriter.println(" " + this.mServiceProxies.get(7));
        printWriter.println(" mWakeLock=" + this.mWakeLock);
        printWriter.println(" mWakeLockTimeout=" + this.mWakeLockTimeout);
        synchronized (this.mRequestList) {
            try {
                synchronized (this.mWakeLock) {
                    printWriter.println(" mWakeLockCount=" + this.mWakeLockCount);
                }
                int size = this.mRequestList.size();
                printWriter.println(" mRequestList count=" + size);
                for (int i = 0; i < size; i++) {
                    RILRequest valueAt = this.mRequestList.valueAt(i);
                    printWriter.println("  [" + valueAt.mSerial + "] " + RILUtils.requestToString(valueAt.mRequest));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.println(" mLastNITZTimeInfo=" + Arrays.toString(this.mLastNITZTimeInfo));
        printWriter.println(" mLastRadioPowerResult=" + this.mLastRadioPowerResult);
        printWriter.println(" mTestingEmergencyCall=" + this.mTestingEmergencyCall.get());
        this.mClientWakelockTracker.dumpClientRequestTracker(printWriter);
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public List<ClientRequestStats> getClientRequestStats() {
        return this.mClientWakelockTracker.getClientRequestStats();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyBarringInfoChanged(@NonNull BarringInfo barringInfo) {
        this.mLastBarringInfo = barringInfo;
        this.mBarringInfoChangedRegistrants.notifyRegistrants(new AsyncResult((Object) null, barringInfo, (Throwable) null));
    }

    @Override // com.android.internal.telephony.CommandsInterface
    public HalVersion getHalVersion(int i) {
        HalVersion halVersion = this.mHalVersion.get(Integer.valueOf(i));
        if (halVersion != null) {
            return halVersion;
        }
        if (isRadioServiceSupported(i)) {
            return RADIO_HAL_VERSION_UNKNOWN;
        }
        return RADIO_HAL_VERSION_UNSUPPORTED;
    }

    public static HalVersion getServiceHalVersion(int i) {
        if (i == 1) {
            return RADIO_HAL_VERSION_2_0;
        }
        if (i == 2) {
            return RADIO_HAL_VERSION_2_1;
        }
        if (i == 3) {
            return RADIO_HAL_VERSION_2_2;
        }
        return RADIO_HAL_VERSION_UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String serviceToString(int i) {
        switch (i) {
            case 0:
                return "RADIO";
            case 1:
                return "DATA";
            case 2:
                return "MESSAGING";
            case 3:
                return "MODEM";
            case 4:
                return "NETWORK";
            case 5:
                return "SIM";
            case 6:
                return "VOICE";
            case 7:
                return "IMS";
            default:
                return "UNKNOWN:" + i;
        }
    }
}
