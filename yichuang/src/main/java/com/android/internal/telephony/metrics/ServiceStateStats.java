package com.android.internal.telephony.metrics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.os.SystemClock;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.ServiceState;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.DisplayInfoController$$ExternalSyntheticLambda0;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.ServiceStateTracker;
import com.android.internal.telephony.data.DataNetwork;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.flags.Flags;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.metrics.ServiceStateStats;
import com.android.internal.telephony.nano.PersistAtomsProto;
import com.android.internal.telephony.satellite.SatelliteController;
import com.android.telephony.Rlog;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ServiceStateStats extends DataNetworkController.DataNetworkControllerCallback {
    private static final String TAG = "ServiceStateStats";
    private int mCurrentDataRat;
    private final DeviceStateHelper mDeviceStateHelper;
    private boolean mExistAnyConnectedInternetPdn;
    private final AtomicReference<TimestampedServiceState> mLastState;
    private final AtomicBoolean mOverrideVoiceService;
    private final Phone mPhone;
    private final PersistAtomsStorage mStorage;

    public ServiceStateStats(Phone phone) {
        super(new DisplayInfoController$$ExternalSyntheticLambda0());
        this.mLastState = new AtomicReference<>(new TimestampedServiceState(null, 0L));
        this.mOverrideVoiceService = new AtomicBoolean(false);
        this.mCurrentDataRat = 0;
        this.mPhone = phone;
        this.mStorage = PhoneFactory.getMetricsCollector().getAtomsStorage();
        this.mDeviceStateHelper = PhoneFactory.getMetricsCollector().getDeviceStateHelper();
    }

    public void conclude() {
        final long timeMillis = getTimeMillis();
        addServiceState(this.mLastState.getAndUpdate(new UnaryOperator() { // from class: com.android.internal.telephony.metrics.ServiceStateStats$$ExternalSyntheticLambda4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ServiceStateStats.TimestampedServiceState lambda$conclude$0;
                lambda$conclude$0 = ServiceStateStats.lambda$conclude$0(timeMillis, (ServiceStateStats.TimestampedServiceState) obj);
                return lambda$conclude$0;
            }
        }), timeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TimestampedServiceState lambda$conclude$0(long j, TimestampedServiceState timestampedServiceState) {
        return new TimestampedServiceState(timestampedServiceState.mServiceState, j);
    }

    public void onImsVoiceRegistrationChanged() {
        final long timeMillis = getTimeMillis();
        addServiceState(this.mLastState.getAndUpdate(new UnaryOperator() { // from class: com.android.internal.telephony.metrics.ServiceStateStats$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ServiceStateStats.TimestampedServiceState lambda$onImsVoiceRegistrationChanged$1;
                lambda$onImsVoiceRegistrationChanged$1 = ServiceStateStats.this.lambda$onImsVoiceRegistrationChanged$1(timeMillis, (ServiceStateStats.TimestampedServiceState) obj);
                return lambda$onImsVoiceRegistrationChanged$1;
            }
        }), timeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ TimestampedServiceState lambda$onImsVoiceRegistrationChanged$1(long j, TimestampedServiceState timestampedServiceState) {
        if (timestampedServiceState.mServiceState == null) {
            return new TimestampedServiceState(null, j);
        }
        PersistAtomsProto.CellularServiceState copyOf = copyOf(timestampedServiceState.mServiceState);
        Phone phone = this.mPhone;
        copyOf.voiceRat = getVoiceRat(phone, getServiceStateForPhone(phone));
        copyOf.isIwlanCrossSim = isCrossSimCallingRegistered(this.mPhone);
        return new TimestampedServiceState(copyOf, j);
    }

    public void registerDataNetworkControllerCallback() {
        this.mPhone.getDataNetworkController().registerDataNetworkControllerCallback(this);
    }

    @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
    public void onConnectedInternetDataNetworksChanged(@NonNull Set<DataNetwork> set) {
        boolean z = !set.isEmpty();
        if (this.mExistAnyConnectedInternetPdn != z) {
            this.mExistAnyConnectedInternetPdn = z;
            onInternetDataNetworkChanged(z);
        }
    }

    public void onServiceStateChanged(ServiceState serviceState) {
        long timeMillis = getTimeMillis();
        if (isModemOff(serviceState)) {
            addServiceState(this.mLastState.getAndSet(new TimestampedServiceState(null, timeMillis)), timeMillis);
        } else {
            SatelliteController satelliteController = SatelliteController.getInstance();
            PersistAtomsProto.CellularServiceState cellularServiceState = new PersistAtomsProto.CellularServiceState();
            cellularServiceState.voiceRat = getVoiceRat(this.mPhone, serviceState);
            cellularServiceState.dataRat = getRat(serviceState, 2);
            cellularServiceState.voiceRoamingType = getNetworkRoamingState(serviceState, 1);
            cellularServiceState.dataRoamingType = getNetworkRoamingState(serviceState, 2);
            cellularServiceState.isEndc = isEndc(serviceState);
            cellularServiceState.simSlotIndex = this.mPhone.getPhoneId();
            cellularServiceState.isMultiSim = SimSlotState.isMultiSim();
            cellularServiceState.carrierId = this.mPhone.getCarrierId();
            cellularServiceState.isEmergencyOnly = isEmergencyOnly(serviceState);
            cellularServiceState.isInternetPdnUp = isInternetPdnUp(this.mPhone);
            cellularServiceState.foldState = this.mDeviceStateHelper.getFoldState();
            cellularServiceState.overrideVoiceService = this.mOverrideVoiceService.get();
            cellularServiceState.isDataEnabled = this.mPhone.getDataSettingsManager().isDataEnabled();
            cellularServiceState.isIwlanCrossSim = isCrossSimCallingRegistered(this.mPhone);
            cellularServiceState.isNtn = satelliteController != null && satelliteController.isInSatelliteModeForCarrierRoaming(this.mPhone);
            TimestampedServiceState andSet = this.mLastState.getAndSet(new TimestampedServiceState(cellularServiceState, timeMillis));
            addServiceStateAndSwitch(andSet, timeMillis, getDataServiceSwitch(andSet.mServiceState, cellularServiceState));
        }
        if (Flags.dataRatMetricEnabled()) {
            writeDataRatAtom(serviceState);
        }
    }

    public void onFoldStateChanged(final int i) {
        final long timeMillis = getTimeMillis();
        PersistAtomsProto.CellularServiceState cellularServiceState = this.mLastState.get().mServiceState;
        if (cellularServiceState == null || cellularServiceState.foldState == i) {
            return;
        }
        addServiceState(this.mLastState.getAndUpdate(new UnaryOperator() { // from class: com.android.internal.telephony.metrics.ServiceStateStats$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ServiceStateStats.TimestampedServiceState lambda$onFoldStateChanged$2;
                lambda$onFoldStateChanged$2 = ServiceStateStats.lambda$onFoldStateChanged$2(timeMillis, i, (ServiceStateStats.TimestampedServiceState) obj);
                return lambda$onFoldStateChanged$2;
            }
        }), timeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TimestampedServiceState lambda$onFoldStateChanged$2(long j, int i, TimestampedServiceState timestampedServiceState) {
        if (timestampedServiceState.mServiceState == null) {
            return new TimestampedServiceState(null, j);
        }
        PersistAtomsProto.CellularServiceState copyOf = copyOf(timestampedServiceState.mServiceState);
        copyOf.foldState = i;
        return new TimestampedServiceState(copyOf, j);
    }

    public void onVoiceServiceStateOverrideChanged(boolean z) {
        if (z == this.mOverrideVoiceService.get()) {
            return;
        }
        this.mOverrideVoiceService.set(z);
        final long timeMillis = getTimeMillis();
        addServiceState(this.mLastState.getAndUpdate(new UnaryOperator() { // from class: com.android.internal.telephony.metrics.ServiceStateStats$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ServiceStateStats.TimestampedServiceState lambda$onVoiceServiceStateOverrideChanged$3;
                lambda$onVoiceServiceStateOverrideChanged$3 = ServiceStateStats.this.lambda$onVoiceServiceStateOverrideChanged$3(timeMillis, (ServiceStateStats.TimestampedServiceState) obj);
                return lambda$onVoiceServiceStateOverrideChanged$3;
            }
        }), timeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ TimestampedServiceState lambda$onVoiceServiceStateOverrideChanged$3(long j, TimestampedServiceState timestampedServiceState) {
        if (timestampedServiceState.mServiceState == null) {
            return new TimestampedServiceState(null, j);
        }
        PersistAtomsProto.CellularServiceState copyOf = copyOf(timestampedServiceState.mServiceState);
        copyOf.overrideVoiceService = this.mOverrideVoiceService.get();
        return new TimestampedServiceState(copyOf, j);
    }

    private void addServiceState(TimestampedServiceState timestampedServiceState, long j) {
        addServiceStateAndSwitch(timestampedServiceState, j, null);
    }

    private void addServiceStateAndSwitch(TimestampedServiceState timestampedServiceState, long j, @Nullable PersistAtomsProto.CellularDataServiceSwitch cellularDataServiceSwitch) {
        if (timestampedServiceState.mServiceState == null) {
            return;
        }
        if (j >= timestampedServiceState.mTimestamp) {
            PersistAtomsProto.CellularServiceState copyOf = copyOf(timestampedServiceState.mServiceState);
            copyOf.totalTimeMillis = j - timestampedServiceState.mTimestamp;
            this.mStorage.addCellularServiceStateAndCellularDataServiceSwitch(copyOf, cellularDataServiceSwitch);
            return;
        }
        Rlog.e(TAG, "addServiceState: durationMillis<0");
    }

    @Nullable
    private PersistAtomsProto.CellularDataServiceSwitch getDataServiceSwitch(@Nullable PersistAtomsProto.CellularServiceState cellularServiceState, PersistAtomsProto.CellularServiceState cellularServiceState2) {
        if (cellularServiceState == null || cellularServiceState.isMultiSim != cellularServiceState2.isMultiSim || cellularServiceState.carrierId != cellularServiceState2.carrierId || cellularServiceState.dataRat == cellularServiceState2.dataRat) {
            return null;
        }
        PersistAtomsProto.CellularDataServiceSwitch cellularDataServiceSwitch = new PersistAtomsProto.CellularDataServiceSwitch();
        cellularDataServiceSwitch.ratFrom = cellularServiceState.dataRat;
        cellularDataServiceSwitch.ratTo = cellularServiceState2.dataRat;
        cellularDataServiceSwitch.isMultiSim = cellularServiceState2.isMultiSim;
        cellularDataServiceSwitch.simSlotIndex = cellularServiceState2.simSlotIndex;
        cellularDataServiceSwitch.carrierId = cellularServiceState2.carrierId;
        cellularDataServiceSwitch.switchCount = 1;
        return cellularDataServiceSwitch;
    }

    @Nullable
    private static ServiceState getServiceStateForPhone(Phone phone) {
        ServiceStateTracker serviceStateTracker = phone.getServiceStateTracker();
        if (serviceStateTracker != null) {
            return serviceStateTracker.getServiceState();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getBand(Phone phone) {
        return getBand(getServiceStateForPhone(phone));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getBand(@androidx.annotation.Nullable android.telephony.ServiceState r5) {
        /*
            r0 = 0
            if (r5 != 0) goto Lb
            java.lang.String r5 = com.android.internal.telephony.metrics.ServiceStateStats.TAG
            java.lang.String r1 = "getBand: serviceState=null"
            com.android.telephony.Rlog.w(r5, r1)
            return r0
        Lb:
            int r1 = r5.getChannelNumber()
            r2 = 2
            int r3 = getRat(r5, r2)
            if (r3 != 0) goto L1a
            int r3 = r5.getVoiceNetworkType()
        L1a:
            r5 = 1
            if (r3 == r5) goto L60
            if (r3 == r2) goto L60
            r5 = 3
            if (r3 == r5) goto L5b
            r5 = 13
            if (r3 == r5) goto L56
            r5 = 15
            if (r3 == r5) goto L5b
            r5 = 16
            if (r3 == r5) goto L60
            r5 = 19
            if (r3 == r5) goto L56
            r5 = 20
            if (r3 == r5) goto L51
            switch(r3) {
                case 8: goto L5b;
                case 9: goto L5b;
                case 10: goto L5b;
                default: goto L39;
            }
        L39:
            java.lang.String r5 = com.android.internal.telephony.metrics.ServiceStateStats.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "getBand: unknown WWAN RAT "
            r2.append(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.android.telephony.Rlog.w(r5, r2)
            r5 = r0
            goto L64
        L51:
            int r5 = android.telephony.AccessNetworkUtils.getOperatingBandForNrarfcn(r1)
            goto L64
        L56:
            int r5 = android.telephony.AccessNetworkUtils.getOperatingBandForEarfcn(r1)
            goto L64
        L5b:
            int r5 = android.telephony.AccessNetworkUtils.getOperatingBandForUarfcn(r1)
            goto L64
        L60:
            int r5 = android.telephony.AccessNetworkUtils.getOperatingBandForArfcn(r1)
        L64:
            r2 = -1
            if (r5 != r2) goto L86
            java.lang.String r5 = com.android.internal.telephony.metrics.ServiceStateStats.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "getBand: band invalid for rat="
            r2.append(r4)
            r2.append(r3)
            java.lang.String r3 = " ch="
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.android.telephony.Rlog.w(r5, r1)
            return r0
        L86:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.metrics.ServiceStateStats.getBand(android.telephony.ServiceState):int");
    }

    private static PersistAtomsProto.CellularServiceState copyOf(PersistAtomsProto.CellularServiceState cellularServiceState) {
        PersistAtomsProto.CellularServiceState cellularServiceState2 = new PersistAtomsProto.CellularServiceState();
        cellularServiceState2.voiceRat = cellularServiceState.voiceRat;
        cellularServiceState2.dataRat = cellularServiceState.dataRat;
        cellularServiceState2.voiceRoamingType = cellularServiceState.voiceRoamingType;
        cellularServiceState2.dataRoamingType = cellularServiceState.dataRoamingType;
        cellularServiceState2.isEndc = cellularServiceState.isEndc;
        cellularServiceState2.simSlotIndex = cellularServiceState.simSlotIndex;
        cellularServiceState2.isMultiSim = cellularServiceState.isMultiSim;
        cellularServiceState2.carrierId = cellularServiceState.carrierId;
        cellularServiceState2.totalTimeMillis = cellularServiceState.totalTimeMillis;
        cellularServiceState2.isEmergencyOnly = cellularServiceState.isEmergencyOnly;
        cellularServiceState2.isInternetPdnUp = cellularServiceState.isInternetPdnUp;
        cellularServiceState2.foldState = cellularServiceState.foldState;
        cellularServiceState2.overrideVoiceService = cellularServiceState.overrideVoiceService;
        cellularServiceState2.isDataEnabled = cellularServiceState.isDataEnabled;
        cellularServiceState2.isIwlanCrossSim = cellularServiceState.isIwlanCrossSim;
        cellularServiceState2.isNtn = cellularServiceState.isNtn;
        return cellularServiceState2;
    }

    private static boolean isModemOff(ServiceState serviceState) {
        return serviceState.getVoiceRegState() == 3;
    }

    static int getVoiceRat(Phone phone, @Nullable ServiceState serviceState) {
        return getVoiceRat(phone, serviceState, 0);
    }

    @VisibleForTesting
    public static int getVoiceRat(Phone phone, @Nullable ServiceState serviceState, int i) {
        int imsVoiceRadioTech;
        if (serviceState == null) {
            return 0;
        }
        ImsPhone imsPhone = (ImsPhone) phone.getImsPhone();
        if (i != 1 && imsPhone != null && (imsVoiceRadioTech = imsPhone.getImsStats().getImsVoiceRadioTech()) != 0 && (imsVoiceRadioTech == 18 || getRat(serviceState, 2) != 0)) {
            return imsVoiceRadioTech;
        }
        if (i == 2) {
            return 0;
        }
        return getRat(serviceState, 1);
    }

    private boolean isCrossSimCallingRegistered(Phone phone) {
        return phone.getImsPhone() != null && phone.getImsPhone().getImsRegistrationTech() == 2;
    }

    public static int getRat(ServiceState serviceState, int i) {
        NetworkRegistrationInfo networkRegistrationInfo = serviceState.getNetworkRegistrationInfo(i, 1);
        if (networkRegistrationInfo == null || !networkRegistrationInfo.isInService()) {
            return 0;
        }
        return networkRegistrationInfo.getAccessNetworkTechnology();
    }

    private static boolean isEmergencyOnly(ServiceState serviceState) {
        NetworkRegistrationInfo networkRegistrationInfo = serviceState.getNetworkRegistrationInfo(1, 1);
        return (networkRegistrationInfo == null || networkRegistrationInfo.isInService() || !networkRegistrationInfo.isEmergencyEnabled()) ? false : true;
    }

    private static boolean isEndc(ServiceState serviceState) {
        if (getRat(serviceState, 2) != 13) {
            return false;
        }
        int nrState = serviceState.getNrState();
        return nrState == 3 || nrState == 2;
    }

    private static boolean isInternetPdnUp(Phone phone) {
        DataNetworkController dataNetworkController = phone.getDataNetworkController();
        return dataNetworkController != null && dataNetworkController.getInternetDataNetworkState() == 2;
    }

    private void onInternetDataNetworkChanged(final boolean z) {
        final long timeMillis = getTimeMillis();
        addServiceState(this.mLastState.getAndUpdate(new UnaryOperator() { // from class: com.android.internal.telephony.metrics.ServiceStateStats$$ExternalSyntheticLambda3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ServiceStateStats.TimestampedServiceState lambda$onInternetDataNetworkChanged$4;
                lambda$onInternetDataNetworkChanged$4 = ServiceStateStats.lambda$onInternetDataNetworkChanged$4(timeMillis, z, (ServiceStateStats.TimestampedServiceState) obj);
                return lambda$onInternetDataNetworkChanged$4;
            }
        }), timeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TimestampedServiceState lambda$onInternetDataNetworkChanged$4(long j, boolean z, TimestampedServiceState timestampedServiceState) {
        if (timestampedServiceState.mServiceState == null) {
            return new TimestampedServiceState(null, j);
        }
        PersistAtomsProto.CellularServiceState copyOf = copyOf(timestampedServiceState.mServiceState);
        copyOf.isInternetPdnUp = z;
        return new TimestampedServiceState(copyOf, j);
    }

    private static int getNetworkRoamingState(ServiceState serviceState, int i) {
        NetworkRegistrationInfo networkRegistrationInfo = serviceState.getNetworkRegistrationInfo(i, 1);
        if (networkRegistrationInfo == null) {
            return 0;
        }
        int roamingType = networkRegistrationInfo.getRoamingType();
        if (networkRegistrationInfo.isNetworkRoaming() && roamingType == 0) {
            return 1;
        }
        return roamingType;
    }

    public static boolean isNetworkRoaming(ServiceState serviceState, int i) {
        NetworkRegistrationInfo networkRegistrationInfo;
        return (serviceState == null || (networkRegistrationInfo = serviceState.getNetworkRegistrationInfo(i, 1)) == null || !networkRegistrationInfo.isNetworkRoaming()) ? false : true;
    }

    public static boolean isNetworkRoaming(ServiceState serviceState) {
        return isNetworkRoaming(serviceState, 1) || isNetworkRoaming(serviceState, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void writeDataRatAtom(@androidx.annotation.NonNull android.telephony.ServiceState r12) {
        /*
            r11 = this;
            int r0 = com.android.internal.telephony.metrics.DataConnectionStateTracker.getActiveDataSubId()
            com.android.internal.telephony.Phone r1 = r11.mPhone
            int r1 = r1.getSubId()
            if (r0 == r1) goto Ld
            return
        Ld:
            r0 = 2
            r1 = 1
            android.telephony.NetworkRegistrationInfo r2 = r12.getNetworkRegistrationInfo(r0, r1)
            if (r2 != 0) goto L16
            return
        L16:
            int r2 = r2.getAccessNetworkTechnology()
            int r3 = r12.getNrFrequencyRange()
            int r12 = r12.getNrState()
            com.android.internal.telephony.Phone r4 = r11.mPhone
            int r4 = r4.getSubId()
            boolean r4 = android.telephony.SubscriptionManager.isValidSubscriptionId(r4)
            if (r4 != 0) goto L31
        L2e:
            r0 = r1
            goto L7f
        L31:
            r4 = 14
            r5 = 3
            if (r2 == r4) goto L7e
            r4 = 15
            if (r2 == r4) goto L7e
            if (r2 == r5) goto L7e
            r4 = 8
            if (r2 == r4) goto L7e
            r6 = 9
            if (r2 == r6) goto L7e
            r7 = 10
            if (r2 == r7) goto L7e
            r7 = 5
            if (r2 == r7) goto L7e
            r8 = 6
            if (r2 == r8) goto L7e
            r9 = 12
            if (r2 != r9) goto L53
            goto L7e
        L53:
            r9 = 7
            if (r2 == r9) goto L7f
            if (r2 == r1) goto L7f
            if (r2 == r0) goto L7f
            r1 = 4
            if (r2 == r1) goto L7f
            r10 = 16
            if (r2 != r10) goto L62
            goto L7f
        L62:
            r10 = 20
            if (r2 != r10) goto L6c
            if (r3 == r1) goto L6a
            r0 = r4
            goto L7f
        L6a:
            r0 = r6
            goto L7f
        L6c:
            r4 = 13
            if (r2 != r4) goto L7c
            if (r12 != r5) goto L78
            if (r3 == r1) goto L76
            r0 = r8
            goto L7f
        L76:
            r0 = r9
            goto L7f
        L78:
            if (r12 != r0) goto L2e
            r0 = r7
            goto L7f
        L7c:
            r0 = 0
            goto L7f
        L7e:
            r0 = r5
        L7f:
            int r12 = r11.mCurrentDataRat
            if (r0 == r12) goto L8a
            r12 = 854(0x356, float:1.197E-42)
            com.android.internal.telephony.TelephonyStatsLog.write(r12, r0)
            r11.mCurrentDataRat = r0
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.metrics.ServiceStateStats.writeDataRatAtom(android.telephony.ServiceState):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getCurrentDataRat() {
        return this.mCurrentDataRat;
    }

    @VisibleForTesting
    protected long getTimeMillis() {
        return SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class TimestampedServiceState {
        private final PersistAtomsProto.CellularServiceState mServiceState;
        private final long mTimestamp;

        TimestampedServiceState(PersistAtomsProto.CellularServiceState cellularServiceState, long j) {
            this.mServiceState = cellularServiceState;
            this.mTimestamp = j;
        }
    }
}
