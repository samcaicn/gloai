package com.android.internal.telephony.metrics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.telephony.AnomalyReporter;
import android.telephony.CarrierConfigManager;
import android.telephony.PreciseDataConnectionState;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import android.telephony.data.ApnSetting;
import android.telephony.ims.ImsReasonInfo;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.Connection;
import com.android.internal.telephony.GsmCdmaConnection;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.ServiceStateTracker;
import com.android.internal.telephony.analytics.TelephonyAnalytics;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.imsphone.ImsPhoneConnection;
import com.android.internal.telephony.nano.PersistAtomsProto;
import com.android.internal.telephony.satellite.SatelliteController;
import com.android.internal.telephony.uicc.UiccController;
import com.android.telephony.Rlog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class VoiceCallSessionStats {
    private static final String TAG = "VoiceCallSessionStats";

    @NonNull
    private final FeatureFlags mFlags;
    private final Phone mPhone;
    private final int mPhoneId;
    private final SatelliteController mSatelliteController;
    private static final SparseIntArray CS_CODEC_MAP = buildGsmCdmaCodecMap();
    private static final SparseIntArray IMS_CODEC_MAP = buildImsCodecMap();
    private static final SparseIntArray CALL_DURATION_MAP = buildCallDurationMap();
    private static final UUID CONCURRENT_CALL_ANOMALY_UUID = UUID.fromString("76780b5a-623e-48a4-be3f-925e05177c9c");
    private final SparseArray<PersistAtomsProto.VoiceCallSession> mCallProtos = new SparseArray<>();
    private final SparseArray<LongSparseArray<Integer>> mCodecUsage = new SparseArray<>();
    private final VoiceCallRatTracker mRatUsage = new VoiceCallRatTracker();
    private final PersistAtomsStorage mAtomsStorage = PhoneFactory.getMetricsCollector().getAtomsStorage();
    private final UiccController mUiccController = UiccController.getInstance();
    private final DeviceStateHelper mDeviceStateHelper = PhoneFactory.getMetricsCollector().getDeviceStateHelper();
    private final VonrHelper mVonrHelper = PhoneFactory.getMetricsCollector().getVonrHelper();

    private int getCodecQuality(int i) {
        switch (i) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                return 1;
            case 2:
            case 6:
            case 18:
                return 2;
            case 19:
                return 3;
            case 20:
                return 4;
            default:
                return 0;
        }
    }

    public VoiceCallSessionStats(int i, Phone phone, @NonNull FeatureFlags featureFlags) {
        this.mPhoneId = i;
        this.mPhone = phone;
        this.mFlags = featureFlags;
        DataConnectionStateTracker.getInstance(i).start(phone);
        this.mSatelliteController = SatelliteController.getInstance();
    }

    public synchronized void onRilAcceptCall(List<Connection> list) {
        Iterator<Connection> it = list.iterator();
        while (it.hasNext()) {
            acceptCall(it.next());
        }
    }

    public synchronized void onRilDial(Connection connection) {
        addCall(connection);
    }

    public synchronized void onRilCallListChanged(List<GsmCdmaConnection> list) {
        TelephonyAnalytics telephonyAnalytics;
        TelephonyAnalytics.CallAnalytics callAnalytics;
        try {
            for (GsmCdmaConnection gsmCdmaConnection : list) {
                int connectionId = getConnectionId(gsmCdmaConnection);
                if (!this.mCallProtos.contains(connectionId)) {
                    if (gsmCdmaConnection.getDisconnectCause() == 0) {
                        addCall(gsmCdmaConnection);
                        checkCallSetup(gsmCdmaConnection, this.mCallProtos.get(connectionId));
                    } else {
                        logd("onRilCallListChanged: skip adding disconnected connection, connectionId=%d", Integer.valueOf(connectionId));
                    }
                } else {
                    PersistAtomsProto.VoiceCallSession voiceCallSession = this.mCallProtos.get(connectionId);
                    checkCallSetup(gsmCdmaConnection, voiceCallSession);
                    if (gsmCdmaConnection.getDisconnectCause() != 0) {
                        voiceCallSession.bearerAtEnd = getBearer(gsmCdmaConnection);
                        voiceCallSession.disconnectReasonCode = gsmCdmaConnection.getDisconnectCause();
                        voiceCallSession.disconnectExtraCode = gsmCdmaConnection.getPreciseDisconnectCause();
                        voiceCallSession.disconnectExtraMessage = gsmCdmaConnection.getVendorDisconnectCause();
                        voiceCallSession.callDuration = classifyCallDuration(gsmCdmaConnection.getDurationMillis());
                        Phone phone = this.mPhone;
                        if (phone != null && (telephonyAnalytics = phone.getTelephonyAnalytics()) != null && (callAnalytics = telephonyAnalytics.getCallAnalytics()) != null) {
                            boolean z = voiceCallSession.isEmergency;
                            Phone phone2 = this.mPhone;
                            callAnalytics.onCallTerminated(z, false, getVoiceRatWithVoNRFix(phone2, phone2.getServiceState(), voiceCallSession.bearerAtEnd), voiceCallSession.simSlotIndex, voiceCallSession.disconnectReasonCode);
                        }
                        finishCall(connectionId);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onImsDial(ImsPhoneConnection imsPhoneConnection) {
        addCall(imsPhoneConnection);
        if (imsPhoneConnection.hasRttTextStream()) {
            setRttStarted(imsPhoneConnection);
        }
    }

    public synchronized void onImsCallReceived(ImsPhoneConnection imsPhoneConnection) {
        addCall(imsPhoneConnection);
        if (imsPhoneConnection.hasRttTextStream()) {
            setRttStarted(imsPhoneConnection);
        }
    }

    public synchronized void onImsAcceptCall(List<Connection> list) {
        Iterator<Connection> it = list.iterator();
        while (it.hasNext()) {
            acceptCall(it.next());
        }
    }

    public synchronized void onImsCallStartFailed(@Nullable ImsPhoneConnection imsPhoneConnection, ImsReasonInfo imsReasonInfo) {
        onImsCallTerminated(imsPhoneConnection, imsReasonInfo);
    }

    public synchronized void onImsCallTerminated(@Nullable ImsPhoneConnection imsPhoneConnection, ImsReasonInfo imsReasonInfo) {
        try {
            if (imsPhoneConnection == null) {
                List<Integer> imsConnectionIds = getImsConnectionIds();
                if (imsConnectionIds.size() == 1) {
                    loge("onImsCallTerminated: ending IMS call w/ conn=null", new Object[0]);
                    finishImsCall(imsConnectionIds.get(0).intValue(), imsReasonInfo, 0L);
                } else {
                    loge("onImsCallTerminated: %d IMS calls w/ conn=null", Integer.valueOf(imsConnectionIds.size()));
                }
            } else {
                int connectionId = getConnectionId(imsPhoneConnection);
                if (this.mCallProtos.contains(connectionId)) {
                    finishImsCall(connectionId, imsReasonInfo, imsPhoneConnection.getDurationMillis());
                } else {
                    loge("onImsCallTerminated: untracked connection, connectionId=%d", Integer.valueOf(connectionId));
                    addCall(imsPhoneConnection);
                    finishImsCall(connectionId, imsReasonInfo, imsPhoneConnection.getDurationMillis());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onRttStarted(ImsPhoneConnection imsPhoneConnection) {
        setRttStarted(imsPhoneConnection);
    }

    public synchronized void onAudioCodecChanged(Connection connection, int i) {
        int connectionId = getConnectionId(connection);
        PersistAtomsProto.VoiceCallSession voiceCallSession = this.mCallProtos.get(connectionId);
        if (voiceCallSession == null) {
            loge("onAudioCodecChanged: untracked connection, connectionId=%d", Integer.valueOf(connectionId));
            return;
        }
        int audioQualityToCodec = audioQualityToCodec(voiceCallSession.bearerAtEnd, i);
        voiceCallSession.codecBitmask |= 1 << audioQualityToCodec;
        if (this.mCodecUsage.contains(connectionId)) {
            this.mCodecUsage.get(connectionId).append(getTimeMillis(), Integer.valueOf(audioQualityToCodec));
        } else {
            LongSparseArray<Integer> longSparseArray = new LongSparseArray<>();
            longSparseArray.append(getTimeMillis(), Integer.valueOf(audioQualityToCodec));
            this.mCodecUsage.put(connectionId, longSparseArray);
        }
    }

    public synchronized void onVideoStateChange(ImsPhoneConnection imsPhoneConnection, int i) {
        int connectionId = getConnectionId(imsPhoneConnection);
        PersistAtomsProto.VoiceCallSession voiceCallSession = this.mCallProtos.get(connectionId);
        if (voiceCallSession == null) {
            loge("onVideoStateChange: untracked connection, connectionId=%d", Integer.valueOf(connectionId));
            return;
        }
        logd("onVideoStateChange: video state=%d, connectionId=%d", Integer.valueOf(i), Integer.valueOf(connectionId));
        if (i != 0) {
            voiceCallSession.videoEnabled = true;
        }
    }

    public synchronized void onMultipartyChange(ImsPhoneConnection imsPhoneConnection, boolean z) {
        int connectionId = getConnectionId(imsPhoneConnection);
        PersistAtomsProto.VoiceCallSession voiceCallSession = this.mCallProtos.get(connectionId);
        if (voiceCallSession == null) {
            loge("onMultipartyChange: untracked connection, connectionId=%d", Integer.valueOf(connectionId));
            return;
        }
        logd("onMultipartyChange: isMultiparty=%b, connectionId=%d", Boolean.valueOf(z), Integer.valueOf(connectionId));
        if (z) {
            voiceCallSession.isMultiparty = true;
        }
    }

    public synchronized void onCallStateChanged(Call call) {
        try {
            Iterator<Connection> it = call.getConnections().iterator();
            while (it.hasNext()) {
                Connection next = it.next();
                int connectionId = getConnectionId(next);
                PersistAtomsProto.VoiceCallSession voiceCallSession = this.mCallProtos.get(connectionId);
                if (voiceCallSession != null) {
                    checkCallSetup(next, voiceCallSession);
                } else {
                    loge("onCallStateChanged: untracked connection, connectionId=%d", Integer.valueOf(connectionId));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onRilSrvccStateChanged(int i) {
        ArrayList<Connection> arrayList;
        List<Integer> list;
        try {
            if (this.mPhone.getImsPhone() != null) {
                arrayList = this.mPhone.getImsPhone().getHandoverConnection();
            } else {
                loge("onRilSrvccStateChanged: ImsPhone is null", new Object[0]);
                arrayList = null;
            }
            if (arrayList == null) {
                list = getImsConnectionIds();
                loge("onRilSrvccStateChanged: ImsPhone has no handover, we have %d", Integer.valueOf(list.size()));
            } else {
                list = (List) arrayList.stream().map(new Function() { // from class: com.android.internal.telephony.metrics.VoiceCallSessionStats$$ExternalSyntheticLambda0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        int connectionId;
                        connectionId = VoiceCallSessionStats.getConnectionId((Connection) obj);
                        return Integer.valueOf(connectionId);
                    }
                }).collect(Collectors.toList());
            }
            if (i == 1) {
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    int intValue = it.next().intValue();
                    if (this.mCallProtos.get(intValue) != null) {
                        PersistAtomsProto.VoiceCallSession voiceCallSession = this.mCallProtos.get(intValue);
                        voiceCallSession.srvccCompleted = true;
                        voiceCallSession.bearerAtEnd = 1;
                        Phone phone = this.mPhone;
                        updateRatAtEnd(voiceCallSession, getVoiceRatWithVoNRFix(phone, phone.getServiceState(), voiceCallSession.bearerAtEnd));
                    }
                }
            } else if (i == 2) {
                Iterator<Integer> it2 = list.iterator();
                while (it2.hasNext()) {
                    int intValue2 = it2.next().intValue();
                    if (this.mCallProtos.get(intValue2) != null) {
                        this.mCallProtos.get(intValue2).srvccFailureCount++;
                    }
                }
            } else if (i == 3) {
                Iterator<Integer> it3 = list.iterator();
                while (it3.hasNext()) {
                    int intValue3 = it3.next().intValue();
                    if (this.mCallProtos.get(intValue3) != null) {
                        this.mCallProtos.get(intValue3).srvccCancellationCount++;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onServiceStateChanged(ServiceState serviceState) {
        if (hasCalls()) {
            updateRatTracker(serviceState);
        }
    }

    public synchronized void onPreciseDataConnectionStateChanged(PreciseDataConnectionState preciseDataConnectionState) {
        if (hasCalls()) {
            updateVoiceCallSessionBearerState(preciseDataConnectionState);
        }
    }

    private void acceptCall(Connection connection) {
        int connectionId = getConnectionId(connection);
        if (this.mCallProtos.contains(connectionId)) {
            logd("acceptCall: resetting setup info, connectionId=%d", Integer.valueOf(connectionId));
            this.mCallProtos.get(connectionId).setupBeginMillis = getTimeMillis();
            return;
        }
        loge("acceptCall: untracked connection, connectionId=%d", Integer.valueOf(connectionId));
    }

    private void addCall(Connection connection) {
        int connectionId = getConnectionId(connection);
        if (this.mCallProtos.contains(connectionId)) {
            loge("addCall: already tracked connection, connectionId=%d, connectionInfo=%s", Integer.valueOf(connectionId), connection);
            return;
        }
        int bearer = getBearer(connection);
        ServiceState serviceState = getServiceState();
        int voiceRatWithVoNRFix = getVoiceRatWithVoNRFix(this.mPhone, serviceState, bearer);
        int videoState = connection.getVideoState();
        PersistAtomsProto.VoiceCallSession voiceCallSession = new PersistAtomsProto.VoiceCallSession();
        if (this.mFlags.vonrEnabledMetric()) {
            this.mVonrHelper.updateVonrEnabledState();
        }
        voiceCallSession.bearerAtStart = bearer;
        voiceCallSession.bearerAtEnd = bearer;
        voiceCallSession.direction = getDirection(connection);
        voiceCallSession.setupFailed = true;
        voiceCallSession.disconnectReasonCode = connection.getDisconnectCause();
        voiceCallSession.disconnectExtraCode = connection.getPreciseDisconnectCause();
        voiceCallSession.disconnectExtraMessage = connection.getVendorDisconnectCause();
        voiceCallSession.ratAtStart = voiceRatWithVoNRFix;
        voiceCallSession.ratAtConnected = 0;
        voiceCallSession.ratAtEnd = voiceRatWithVoNRFix;
        voiceCallSession.ratSwitchCount = 0L;
        voiceCallSession.ratSwitchCountAfterConnected = 0L;
        voiceCallSession.codecBitmask = 0L;
        voiceCallSession.simSlotIndex = this.mPhoneId;
        voiceCallSession.isMultiSim = SimSlotState.isMultiSim();
        voiceCallSession.isEsim = SimSlotState.isEsim(this.mPhoneId);
        voiceCallSession.carrierId = this.mPhone.getCarrierId();
        voiceCallSession.srvccCompleted = false;
        voiceCallSession.srvccFailureCount = 0L;
        voiceCallSession.srvccCancellationCount = 0L;
        voiceCallSession.rttEnabled = false;
        voiceCallSession.isEmergency = connection.isEmergencyCall() || connection.isNetworkIdentifiedEmergencyCall();
        voiceCallSession.isRoaming = ServiceStateStats.isNetworkRoaming(serviceState);
        voiceCallSession.isMultiparty = connection.isMultiparty();
        voiceCallSession.lastKnownRat = voiceRatWithVoNRFix;
        voiceCallSession.videoEnabled = videoState != 0;
        voiceCallSession.handoverInProgress = isHandoverInProgress(bearer, voiceCallSession.isEmergency);
        boolean isCrossSimCall = isCrossSimCall(connection);
        voiceCallSession.isIwlanCrossSimAtStart = isCrossSimCall;
        voiceCallSession.isIwlanCrossSimAtEnd = isCrossSimCall;
        voiceCallSession.isIwlanCrossSimAtConnected = isCrossSimCall;
        if (getDirection(connection) == 2) {
            voiceCallSession.setupBeginMillis = 0L;
        } else {
            voiceCallSession.setupBeginMillis = getTimeMillis();
        }
        int audioQualityToCodec = audioQualityToCodec(bearer, connection.getAudioCodec());
        if (audioQualityToCodec != 0) {
            voiceCallSession.codecBitmask = 1 << audioQualityToCodec;
        }
        int size = this.mCallProtos.size();
        voiceCallSession.concurrentCallCountAtStart = size;
        if (size > 3) {
            AnomalyReporter.reportAnomaly(CONCURRENT_CALL_ANOMALY_UUID, "Anomalous number of concurrent calls");
        }
        this.mCallProtos.put(connectionId, voiceCallSession);
        updateRatTracker(serviceState);
    }

    private void finishCall(int i) {
        PersistAtomsProto.VoiceCallSession voiceCallSession = this.mCallProtos.get(i);
        if (voiceCallSession == null) {
            loge("finishCall: could not find call to be removed, connectionId=%d", Integer.valueOf(i));
            return;
        }
        if (voiceCallSession.setupFailed && voiceCallSession.setupBeginMillis != 0 && voiceCallSession.setupDurationMillis == 0) {
            voiceCallSession.setupDurationMillis = (int) (getTimeMillis() - voiceCallSession.setupBeginMillis);
        }
        this.mCallProtos.delete(i);
        voiceCallSession.concurrentCallCountAtEnd = this.mCallProtos.size();
        voiceCallSession.signalStrengthAtEnd = getSignalStrength(voiceCallSession.ratAtEnd);
        voiceCallSession.mainCodecQuality = finalizeMainCodecQuality(i);
        voiceCallSession.setupBeginMillis = 0L;
        if (voiceCallSession.disconnectExtraMessage == null) {
            voiceCallSession.disconnectExtraMessage = PhoneConfigurationManager.SSSS;
        }
        if (voiceCallSession.carrierId <= 0) {
            voiceCallSession.carrierId = this.mPhone.getCarrierId();
        }
        updateRatAtEnd(voiceCallSession, getVoiceRatWithVoNRFix(this.mPhone, getServiceState(), voiceCallSession.bearerAtEnd));
        voiceCallSession.foldState = this.mDeviceStateHelper.getFoldState();
        if (this.mFlags.vonrEnabledMetric()) {
            voiceCallSession.vonrEnabled = this.mVonrHelper.getVonrEnabled(this.mPhone.getSubId());
        }
        voiceCallSession.supportsBusinessCallComposer = isBusinessCallSupported();
        voiceCallSession.callComposerStatus = getCallComposerStatusForPhone() + 1;
        SatelliteController satelliteController = this.mSatelliteController;
        voiceCallSession.isNtn = satelliteController != null ? satelliteController.isInSatelliteModeForCarrierRoaming(this.mPhone) : false;
        this.mAtomsStorage.addVoiceCallSession(voiceCallSession);
        if (hasCalls()) {
            return;
        }
        this.mRatUsage.conclude(getTimeMillis());
        this.mAtomsStorage.addVoiceCallRatUsage(this.mRatUsage);
        this.mRatUsage.clear();
    }

    private void setRttStarted(ImsPhoneConnection imsPhoneConnection) {
        int connectionId = getConnectionId(imsPhoneConnection);
        PersistAtomsProto.VoiceCallSession voiceCallSession = this.mCallProtos.get(connectionId);
        if (voiceCallSession == null) {
            loge("onRttStarted: untracked connection, connectionId=%d", Integer.valueOf(connectionId));
            return;
        }
        if (voiceCallSession.bearerAtStart != getBearer(imsPhoneConnection) || voiceCallSession.bearerAtEnd != getBearer(imsPhoneConnection)) {
            loge("onRttStarted: connection bearer mismatch but proceeding, connectionId=%d", Integer.valueOf(connectionId));
        }
        voiceCallSession.rttEnabled = true;
    }

    private Set<Integer> getConnectionIds() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.mCallProtos.size(); i++) {
            hashSet.add(Integer.valueOf(this.mCallProtos.keyAt(i)));
        }
        return hashSet;
    }

    private List<Integer> getImsConnectionIds() {
        ArrayList arrayList = new ArrayList(this.mCallProtos.size());
        for (int i = 0; i < this.mCallProtos.size(); i++) {
            if (this.mCallProtos.valueAt(i).bearerAtEnd == 2) {
                arrayList.add(Integer.valueOf(this.mCallProtos.keyAt(i)));
            }
        }
        return arrayList;
    }

    private boolean hasCalls() {
        return this.mCallProtos.size() > 0;
    }

    private void checkCallSetup(Connection connection, PersistAtomsProto.VoiceCallSession voiceCallSession) {
        if (voiceCallSession.setupBeginMillis != 0 && isSetupFinished(connection.getCall())) {
            voiceCallSession.setupDurationMillis = (int) (getTimeMillis() - voiceCallSession.setupBeginMillis);
            voiceCallSession.setupBeginMillis = 0L;
        }
        if (voiceCallSession.setupFailed && connection.getState() == Call.State.ACTIVE) {
            voiceCallSession.setupFailed = false;
            voiceCallSession.ratAtConnected = getVoiceRatWithVoNRFix(this.mPhone, getServiceState(), voiceCallSession.bearerAtEnd);
            voiceCallSession.isIwlanCrossSimAtConnected = isCrossSimCall(connection);
            resetCodecList(connection);
        }
    }

    private void updateRatTracker(ServiceState serviceState) {
        this.mRatUsage.add(this.mPhone.getCarrierId(), getVoiceRatWithVoNRFix(this.mPhone, serviceState, 0), getTimeMillis(), getConnectionIds());
        for (int i = 0; i < this.mCallProtos.size(); i++) {
            PersistAtomsProto.VoiceCallSession valueAt = this.mCallProtos.valueAt(i);
            int voiceRatWithVoNRFix = getVoiceRatWithVoNRFix(this.mPhone, serviceState, valueAt.bearerAtEnd);
            updateRatAtEnd(valueAt, voiceRatWithVoNRFix);
            valueAt.bandAtEnd = voiceRatWithVoNRFix == 18 ? 0 : ServiceStateStats.getBand(serviceState);
        }
    }

    private void updateRatAtEnd(PersistAtomsProto.VoiceCallSession voiceCallSession, int i) {
        if (voiceCallSession.ratAtEnd != i) {
            voiceCallSession.ratSwitchCount++;
            if (!voiceCallSession.setupFailed) {
                voiceCallSession.ratSwitchCountAfterConnected++;
            }
            voiceCallSession.ratAtEnd = i;
            if (i != 0) {
                voiceCallSession.lastKnownRat = i;
            }
        }
        voiceCallSession.isIwlanCrossSimAtEnd = isCrossSimCall(this.mPhone);
    }

    private void finishImsCall(int i, ImsReasonInfo imsReasonInfo, long j) {
        TelephonyAnalytics telephonyAnalytics;
        TelephonyAnalytics.CallAnalytics callAnalytics;
        PersistAtomsProto.VoiceCallSession voiceCallSession = this.mCallProtos.get(i);
        voiceCallSession.bearerAtEnd = 2;
        voiceCallSession.disconnectReasonCode = imsReasonInfo.mCode;
        voiceCallSession.disconnectExtraCode = imsReasonInfo.mExtraCode;
        voiceCallSession.disconnectExtraMessage = ImsStats.filterExtraMessage(imsReasonInfo.mExtraMessage);
        voiceCallSession.callDuration = classifyCallDuration(j);
        Phone phone = this.mPhone;
        if (phone != null && (telephonyAnalytics = phone.getTelephonyAnalytics()) != null && (callAnalytics = telephonyAnalytics.getCallAnalytics()) != null) {
            boolean z = voiceCallSession.isEmergency;
            Phone phone2 = this.mPhone;
            callAnalytics.onCallTerminated(z, true, getVoiceRatWithVoNRFix(phone2, phone2.getServiceState(), voiceCallSession.bearerAtEnd), voiceCallSession.simSlotIndex, voiceCallSession.disconnectReasonCode);
        }
        finishCall(i);
    }

    @Nullable
    private ServiceState getServiceState() {
        ServiceStateTracker serviceStateTracker = this.mPhone.getServiceStateTracker();
        if (serviceStateTracker != null) {
            return serviceStateTracker.getServiceState();
        }
        return null;
    }

    private static int getDirection(Connection connection) {
        return connection.isIncoming() ? 2 : 1;
    }

    private static int getBearer(Connection connection) {
        int phoneType = connection.getPhoneType();
        if (phoneType == 1 || phoneType == 2) {
            return 1;
        }
        if (phoneType == 5) {
            return 2;
        }
        loge("getBearer: unknown phoneType=%d", Integer.valueOf(phoneType));
        return 0;
    }

    private int getSignalStrength(int i) {
        if (i == 18) {
            return getSignalStrengthWifi();
        }
        return getSignalStrengthCellular();
    }

    private int getSignalStrengthWifi() {
        WifiManager wifiManager = (WifiManager) this.mPhone.getContext().getSystemService("wifi");
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        if (connectionInfo == null) {
            return 0;
        }
        int calculateSignalLevel = wifiManager.calculateSignalLevel(connectionInfo.getRssi());
        int maxSignalLevel = wifiManager.getMaxSignalLevel();
        int i = (calculateSignalLevel * 4) / maxSignalLevel;
        logd("WiFi level: " + i + " (" + calculateSignalLevel + "/" + maxSignalLevel + ")", new Object[0]);
        return i;
    }

    private int getSignalStrengthCellular() {
        return this.mPhone.getSignalStrength().getLevel();
    }

    private boolean isHandoverInProgress(int i, boolean z) {
        if (i != 2) {
            return false;
        }
        return DataConnectionStateTracker.getInstance(this.mPhoneId).getDataState(z ? 512 : 64) == 5;
    }

    @VisibleForTesting
    private static int getVoiceRatWithVoNRFix(Phone phone, @Nullable ServiceState serviceState, int i) {
        if (serviceState == null) {
            return 0;
        }
        ImsPhone imsPhone = (ImsPhone) phone.getImsPhone();
        if (i != 1 && imsPhone != null) {
            int imsVoiceRadioTech = imsPhone.getImsStats().getImsVoiceRadioTech();
            int rat = ServiceStateStats.getRat(serviceState, 2);
            if (imsVoiceRadioTech != 0 && (imsVoiceRadioTech == 18 || rat != 0)) {
                int voiceRat = ServiceStateStats.getVoiceRat(phone, serviceState, i);
                if (imsVoiceRadioTech != 18) {
                    imsVoiceRadioTech = rat;
                }
                logd("getVoiceRatWithVoNRFix: oldRat=%d, newRat=%d", Integer.valueOf(voiceRat), Integer.valueOf(imsVoiceRadioTech));
                return imsVoiceRadioTech;
            }
        }
        return ServiceStateStats.getRat(serviceState, 1);
    }

    private void resetCodecList(Connection connection) {
        int connectionId = getConnectionId(connection);
        LongSparseArray<Integer> longSparseArray = this.mCodecUsage.get(connectionId);
        if (longSparseArray != null) {
            Integer valueAt = longSparseArray.valueAt(longSparseArray.size() - 1);
            valueAt.intValue();
            LongSparseArray<Integer> longSparseArray2 = new LongSparseArray<>();
            longSparseArray2.append(getTimeMillis(), valueAt);
            this.mCodecUsage.put(connectionId, longSparseArray2);
        }
    }

    private int finalizeMainCodecQuality(int i) {
        if (!this.mCodecUsage.contains(i)) {
            return 0;
        }
        LongSparseArray<Integer> longSparseArray = this.mCodecUsage.get(i);
        this.mCodecUsage.delete(i);
        longSparseArray.put(getTimeMillis(), 0);
        long[] jArr = new long[5];
        int i2 = 0;
        int i3 = 0;
        while (i2 < longSparseArray.size() - 1) {
            int i4 = i2 + 1;
            long keyAt = longSparseArray.keyAt(i4) - longSparseArray.keyAt(i2);
            int codecQuality = getCodecQuality(longSparseArray.valueAt(i2).intValue());
            jArr[codecQuality] = jArr[codecQuality] + keyAt;
            i3 = (int) (i3 + keyAt);
            i2 = i4;
        }
        logd("Time per codec quality = " + Arrays.toString(jArr), new Object[0]);
        long j = (long) ((i3 * 70) / 100);
        long j2 = 0;
        for (int i5 = 4; i5 >= 0; i5--) {
            j2 += jArr[i5];
            if (j2 >= j) {
                return i5;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.telephony.metrics.VoiceCallSessionStats$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$internal$telephony$Call$State;

        static {
            int[] iArr = new int[Call.State.values().length];
            $SwitchMap$com$android$internal$telephony$Call$State = iArr;
            try {
                iArr[Call.State.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$Call$State[Call.State.ALERTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static boolean isSetupFinished(@Nullable Call call) {
        if (call == null) {
            return false;
        }
        int i = AnonymousClass1.$SwitchMap$com$android$internal$telephony$Call$State[call.getState().ordinal()];
        return i == 1 || i == 2;
    }

    private static int audioQualityToCodec(int i, int i2) {
        if (i == 1) {
            return CS_CODEC_MAP.get(i2, 0);
        }
        if (i == 2) {
            return IMS_CODEC_MAP.get(i2, 0);
        }
        loge("audioQualityToCodec: unknown bearer %d", Integer.valueOf(i));
        return 0;
    }

    private static int classifyCallDuration(long j) {
        int i = 0;
        if (j == 0) {
            return 0;
        }
        while (true) {
            SparseIntArray sparseIntArray = CALL_DURATION_MAP;
            if (i >= sparseIntArray.size()) {
                return 6;
            }
            if (j < sparseIntArray.keyAt(i)) {
                return sparseIntArray.valueAt(i);
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getConnectionId(Connection connection) {
        if (connection == null) {
            return 0;
        }
        return (int) connection.getCreateTime();
    }

    private boolean isCrossSimCall(Connection connection) {
        if (connection instanceof ImsPhoneConnection) {
            return ((ImsPhoneConnection) connection).isCrossSimCall();
        }
        return false;
    }

    private boolean isCrossSimCall(Phone phone) {
        return phone.getImsPhone() != null && phone.getImsPhone().getImsRegistrationTech() == 2;
    }

    private int getCallComposerStatusForPhone() {
        TelephonyManager telephonyManager = (TelephonyManager) this.mPhone.getContext().getSystemService(TelephonyManager.class);
        if (telephonyManager == null) {
            return 0;
        }
        return telephonyManager.createForSubscriptionId(this.mPhone.getSubId()).getCallComposerStatus();
    }

    private boolean isBusinessCallSupported() {
        PersistableBundle persistableBundle;
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mPhone.getContext().getSystemService("carrier_config");
        if (carrierConfigManager == null) {
            return false;
        }
        try {
            persistableBundle = carrierConfigManager.getConfigForSubId(this.mPhone.getSubId(), "supports_business_call_composer_bool");
        } catch (RuntimeException unused) {
            loge("CarrierConfigLoader is not available.", new Object[0]);
            persistableBundle = null;
        }
        if (persistableBundle == null || persistableBundle.isEmpty()) {
            return false;
        }
        return persistableBundle.getBoolean("supports_business_call_composer_bool");
    }

    @VisibleForTesting
    protected long getTimeMillis() {
        return SystemClock.elapsedRealtime();
    }

    private static void logd(String str, Object... objArr) {
        Rlog.d(TAG, String.format(str, objArr));
    }

    private static void loge(String str, Object... objArr) {
        Rlog.e(TAG, String.format(str, objArr));
    }

    private static SparseIntArray buildGsmCdmaCodecMap() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(1, 1);
        sparseIntArray.put(2, 2);
        sparseIntArray.put(3, 8);
        sparseIntArray.put(4, 9);
        sparseIntArray.put(5, 10);
        sparseIntArray.put(6, 4);
        sparseIntArray.put(7, 5);
        sparseIntArray.put(8, 6);
        sparseIntArray.put(9, 7);
        return sparseIntArray;
    }

    private static SparseIntArray buildImsCodecMap() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(1, 1);
        sparseIntArray.put(2, 2);
        sparseIntArray.put(3, 3);
        sparseIntArray.put(4, 4);
        sparseIntArray.put(5, 5);
        sparseIntArray.put(6, 6);
        sparseIntArray.put(7, 7);
        sparseIntArray.put(8, 8);
        sparseIntArray.put(9, 9);
        sparseIntArray.put(10, 10);
        sparseIntArray.put(11, 11);
        sparseIntArray.put(12, 12);
        sparseIntArray.put(13, 13);
        sparseIntArray.put(14, 14);
        sparseIntArray.put(15, 15);
        sparseIntArray.put(16, 16);
        sparseIntArray.put(17, 17);
        sparseIntArray.put(18, 18);
        sparseIntArray.put(19, 19);
        sparseIntArray.put(20, 20);
        return sparseIntArray;
    }

    private static SparseIntArray buildCallDurationMap() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(ServiceStateTracker.DEFAULT_GPRS_CHECK_PERIOD_MILLIS, 1);
        sparseIntArray.put(300000, 2);
        sparseIntArray.put(600000, 3);
        sparseIntArray.put(1800000, 4);
        sparseIntArray.put(3600000, 5);
        return sparseIntArray;
    }

    private void updateVoiceCallSessionBearerState(PreciseDataConnectionState preciseDataConnectionState) {
        ApnSetting apnSetting = preciseDataConnectionState.getApnSetting();
        if (apnSetting == null) {
            return;
        }
        int apnTypeBitmask = apnSetting.getApnTypeBitmask();
        int i = apnTypeBitmask & 64;
        if (i == 0 && (apnTypeBitmask & 512) == 0) {
            return;
        }
        for (int i2 = 0; i2 < this.mCallProtos.size(); i2++) {
            PersistAtomsProto.VoiceCallSession valueAt = this.mCallProtos.valueAt(i2);
            if (valueAt.bearerAtEnd == 2) {
                if (!valueAt.isEmergency && i != 0) {
                    updateHandoverState(valueAt, preciseDataConnectionState.getState());
                }
                if (valueAt.isEmergency && (apnTypeBitmask & 512) != 0) {
                    updateHandoverState(valueAt, preciseDataConnectionState.getState());
                }
            }
        }
    }

    private void updateHandoverState(PersistAtomsProto.VoiceCallSession voiceCallSession, int i) {
        if (i == 5) {
            voiceCallSession.handoverInProgress = true;
        } else {
            voiceCallSession.handoverInProgress = false;
        }
    }
}
