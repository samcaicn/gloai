package com.android.internal.telephony.metrics;

import androidx.annotation.Nullable;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.CarrierServicesSmsFilter;
import com.android.internal.telephony.RILUtils$$ExternalSyntheticLambda0;
import com.android.internal.telephony.data.KeepaliveStatus;
import com.android.internal.telephony.nano.PersistAtomsProto;
import com.android.internal.telephony.protobuf.nano.MessageNano;
import com.android.internal.util.ArrayUtils;
import com.android.telephony.Rlog;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class PersistAtomsStorage {
    private static final String TAG = "PersistAtomsStorage";
    private static final SecureRandom sRandom = new SecureRandom();

    @VisibleForTesting
    protected PersistAtomsProto.PersistAtoms mAtoms;
    private final Context mContext;
    private final Handler mHandler;
    private final HandlerThread mHandlerThread;
    private final int mMaxNumCarrierIdMismatches;
    private final int mMaxNumCellularDataSwitches;
    private final int mMaxNumCellularServiceStates;
    private final int mMaxNumDataCallSessions;
    private final int mMaxNumDataNetworkValidation;
    private final int mMaxNumDedicatedBearerEventStats;
    private final int mMaxNumDedicatedBearerListenerEventStats;
    private final int mMaxNumGbaEventStats;
    private final int mMaxNumImsRegistrationFeatureStats;
    private final int mMaxNumImsRegistrationServiceDescStats;
    private final int mMaxNumImsRegistrationStats;
    private final int mMaxNumImsRegistrationTerminations;
    private final int mMaxNumPresenceNotifyEventStats;
    private final int mMaxNumRcsAcsProvisioningStats;
    private final int mMaxNumRcsClientProvisioningStats;
    private final int mMaxNumSatelliteStats;
    private final int mMaxNumSipDelegateStats;
    private final int mMaxNumSipMessageResponseStats;
    private final int mMaxNumSipTransportFeatureTagStats;
    private final int mMaxNumSipTransportSessionStats;
    private final int mMaxNumSms;
    private final int mMaxNumUceEventStats;
    private final int mMaxNumVoiceCallSessions;
    private final int mMaxOutgoingShortCodeSms;

    @VisibleForTesting
    protected boolean mSaveImmediately;
    private final VoiceCallRatTracker mVoiceCallRatTracker;
    private final int mMaxNumSatelliteControllerStats = 1;
    private final int mMaxNumCarrierRoamingSatelliteSessionStats = 1;
    private Runnable mSaveRunnable = new Runnable() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage.1
        @Override // java.lang.Runnable
        public void run() {
            PersistAtomsStorage.this.saveAtomsToFileNow();
        }
    };

    public PersistAtomsStorage(Context context) {
        this.mContext = context;
        if (context.getPackageManager().hasSystemFeature("android.hardware.ram.low")) {
            Rlog.i(TAG, "Low RAM device");
            this.mMaxNumVoiceCallSessions = 10;
            this.mMaxNumSms = 5;
            this.mMaxNumCarrierIdMismatches = 8;
            this.mMaxNumDataCallSessions = 5;
            this.mMaxNumCellularServiceStates = 10;
            this.mMaxNumCellularDataSwitches = 5;
            this.mMaxNumImsRegistrationStats = 5;
            this.mMaxNumImsRegistrationTerminations = 5;
            this.mMaxNumImsRegistrationFeatureStats = 15;
            this.mMaxNumRcsClientProvisioningStats = 5;
            this.mMaxNumRcsAcsProvisioningStats = 5;
            this.mMaxNumSipMessageResponseStats = 10;
            this.mMaxNumSipTransportSessionStats = 10;
            this.mMaxNumSipDelegateStats = 5;
            this.mMaxNumSipTransportFeatureTagStats = 15;
            this.mMaxNumDedicatedBearerListenerEventStats = 5;
            this.mMaxNumDedicatedBearerEventStats = 5;
            this.mMaxNumImsRegistrationServiceDescStats = 15;
            this.mMaxNumUceEventStats = 5;
            this.mMaxNumPresenceNotifyEventStats = 10;
            this.mMaxNumGbaEventStats = 5;
            this.mMaxOutgoingShortCodeSms = 5;
            this.mMaxNumSatelliteStats = 5;
            this.mMaxNumDataNetworkValidation = 5;
        } else {
            this.mMaxNumVoiceCallSessions = 50;
            this.mMaxNumSms = 25;
            this.mMaxNumCarrierIdMismatches = 40;
            this.mMaxNumDataCallSessions = 15;
            this.mMaxNumCellularServiceStates = 50;
            this.mMaxNumCellularDataSwitches = 50;
            this.mMaxNumImsRegistrationStats = 10;
            this.mMaxNumImsRegistrationTerminations = 10;
            this.mMaxNumImsRegistrationFeatureStats = 25;
            this.mMaxNumRcsClientProvisioningStats = 10;
            this.mMaxNumRcsAcsProvisioningStats = 10;
            this.mMaxNumSipMessageResponseStats = 25;
            this.mMaxNumSipTransportSessionStats = 25;
            this.mMaxNumSipDelegateStats = 10;
            this.mMaxNumSipTransportFeatureTagStats = 25;
            this.mMaxNumDedicatedBearerListenerEventStats = 10;
            this.mMaxNumDedicatedBearerEventStats = 10;
            this.mMaxNumImsRegistrationServiceDescStats = 25;
            this.mMaxNumUceEventStats = 25;
            this.mMaxNumPresenceNotifyEventStats = 50;
            this.mMaxNumGbaEventStats = 10;
            this.mMaxOutgoingShortCodeSms = 10;
            this.mMaxNumSatelliteStats = 15;
            this.mMaxNumDataNetworkValidation = 15;
        }
        PersistAtomsProto.PersistAtoms loadAtomsFromFile = loadAtomsFromFile();
        this.mAtoms = loadAtomsFromFile;
        this.mVoiceCallRatTracker = VoiceCallRatTracker.fromProto(loadAtomsFromFile.voiceCallRatUsage);
        HandlerThread handlerThread = new HandlerThread("PersistAtomsThread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper());
        this.mSaveImmediately = false;
    }

    public synchronized void addVoiceCallSession(PersistAtomsProto.VoiceCallSession voiceCallSession) {
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        persistAtoms.voiceCallSession = (PersistAtomsProto.VoiceCallSession[]) insertAtRandomPlace(persistAtoms.voiceCallSession, voiceCallSession, this.mMaxNumVoiceCallSessions);
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        Rlog.d(TAG, "Add new voice call session: " + voiceCallSession.toString());
    }

    public synchronized void addVoiceCallRatUsage(VoiceCallRatTracker voiceCallRatTracker) {
        this.mVoiceCallRatTracker.mergeWith(voiceCallRatTracker);
        this.mAtoms.voiceCallRatUsage = this.mVoiceCallRatTracker.toProto();
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
    }

    public synchronized void addIncomingSms(PersistAtomsProto.IncomingSms incomingSms) {
        incomingSms.hashCode = SmsStats.getSmsHashCode(incomingSms);
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        persistAtoms.incomingSms = (PersistAtomsProto.IncomingSms[]) insertAtRandomPlace(persistAtoms.incomingSms, incomingSms, this.mMaxNumSms);
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        Rlog.d(TAG, "Add new incoming SMS atom: " + incomingSms.toString());
    }

    public synchronized void addOutgoingSms(PersistAtomsProto.OutgoingSms outgoingSms) {
        int i;
        try {
            outgoingSms.hashCode = SmsStats.getSmsHashCode(outgoingSms);
            for (PersistAtomsProto.OutgoingSms outgoingSms2 : this.mAtoms.outgoingSms) {
                if (outgoingSms2.messageId == outgoingSms.messageId && (i = outgoingSms2.retryId) >= outgoingSms.retryId) {
                    outgoingSms.retryId = i + 1;
                }
            }
            PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
            persistAtoms.outgoingSms = (PersistAtomsProto.OutgoingSms[]) insertAtRandomPlace(persistAtoms.outgoingSms, outgoingSms, this.mMaxNumSms);
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
            Rlog.d(TAG, "Add new outgoing SMS atom: " + outgoingSms.toString());
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addCellularServiceStateAndCellularDataServiceSwitch(PersistAtomsProto.CellularServiceState cellularServiceState, @Nullable PersistAtomsProto.CellularDataServiceSwitch cellularDataServiceSwitch) {
        try {
            PersistAtomsProto.CellularServiceState find = find(cellularServiceState);
            if (find != null) {
                find.totalTimeMillis += cellularServiceState.totalTimeMillis;
                find.lastUsedMillis = getWallTimeMillis();
            } else {
                cellularServiceState.lastUsedMillis = getWallTimeMillis();
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.cellularServiceState = (PersistAtomsProto.CellularServiceState[]) insertAtRandomPlace(persistAtoms.cellularServiceState, cellularServiceState, this.mMaxNumCellularServiceStates);
            }
            if (cellularDataServiceSwitch != null) {
                PersistAtomsProto.CellularDataServiceSwitch find2 = find(cellularDataServiceSwitch);
                if (find2 != null) {
                    find2.switchCount += cellularDataServiceSwitch.switchCount;
                    find2.lastUsedMillis = getWallTimeMillis();
                } else {
                    cellularDataServiceSwitch.lastUsedMillis = getWallTimeMillis();
                    PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
                    persistAtoms2.cellularDataServiceSwitch = (PersistAtomsProto.CellularDataServiceSwitch[]) insertAtRandomPlace(persistAtoms2.cellularDataServiceSwitch, cellularDataServiceSwitch, this.mMaxNumCellularDataSwitches);
                }
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addDataCallSession(PersistAtomsProto.DataCallSession dataCallSession) {
        try {
            int findIndex = findIndex(dataCallSession);
            if (findIndex >= 0) {
                PersistAtomsProto.DataCallSession dataCallSession2 = this.mAtoms.dataCallSession[findIndex];
                dataCallSession.ratSwitchCount += dataCallSession2.ratSwitchCount;
                dataCallSession.durationMinutes += dataCallSession2.durationMinutes;
                dataCallSession.handoverFailureCauses = IntStream.concat(Arrays.stream(dataCallSession.handoverFailureCauses), Arrays.stream(dataCallSession2.handoverFailureCauses)).limit(15L).toArray();
                dataCallSession.handoverFailureRat = IntStream.concat(Arrays.stream(dataCallSession.handoverFailureRat), Arrays.stream(dataCallSession2.handoverFailureRat)).limit(15L).toArray();
                this.mAtoms.dataCallSession[findIndex] = dataCallSession;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.dataCallSession = (PersistAtomsProto.DataCallSession[]) insertAtRandomPlace(persistAtoms.dataCallSession, dataCallSession, this.mMaxNumDataCallSessions);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean addCarrierIdMismatch(PersistAtomsProto.CarrierIdMismatch carrierIdMismatch) {
        try {
            if (find(carrierIdMismatch) != null) {
                return false;
            }
            PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
            PersistAtomsProto.CarrierIdMismatch[] carrierIdMismatchArr = persistAtoms.carrierIdMismatch;
            int length = carrierIdMismatchArr.length;
            int i = this.mMaxNumCarrierIdMismatches;
            if (length == i) {
                System.arraycopy(carrierIdMismatchArr, 1, carrierIdMismatchArr, 0, i - 1);
                this.mAtoms.carrierIdMismatch[this.mMaxNumCarrierIdMismatches - 1] = carrierIdMismatch;
            } else {
                persistAtoms.carrierIdMismatch = (PersistAtomsProto.CarrierIdMismatch[]) ArrayUtils.appendElement(PersistAtomsProto.CarrierIdMismatch.class, carrierIdMismatchArr, carrierIdMismatch, true);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addImsRegistrationStats(PersistAtomsProto.ImsRegistrationStats imsRegistrationStats) {
        try {
            PersistAtomsProto.ImsRegistrationStats find = find(imsRegistrationStats);
            if (find != null) {
                find.registeredMillis += imsRegistrationStats.registeredMillis;
                find.voiceCapableMillis += imsRegistrationStats.voiceCapableMillis;
                find.voiceAvailableMillis += imsRegistrationStats.voiceAvailableMillis;
                find.smsCapableMillis += imsRegistrationStats.smsCapableMillis;
                find.smsAvailableMillis += imsRegistrationStats.smsAvailableMillis;
                find.videoCapableMillis += imsRegistrationStats.videoCapableMillis;
                find.videoAvailableMillis += imsRegistrationStats.videoAvailableMillis;
                find.utCapableMillis += imsRegistrationStats.utCapableMillis;
                find.utAvailableMillis += imsRegistrationStats.utAvailableMillis;
                find.registeringMillis += imsRegistrationStats.registeringMillis;
                find.unregisteredMillis += imsRegistrationStats.unregisteredMillis;
                find.registeredTimes += imsRegistrationStats.registeredTimes;
                find.lastUsedMillis = getWallTimeMillis();
            } else {
                imsRegistrationStats.lastUsedMillis = getWallTimeMillis();
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.imsRegistrationStats = (PersistAtomsProto.ImsRegistrationStats[]) insertAtRandomPlace(persistAtoms.imsRegistrationStats, imsRegistrationStats, this.mMaxNumImsRegistrationStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addImsRegistrationTermination(PersistAtomsProto.ImsRegistrationTermination imsRegistrationTermination) {
        try {
            PersistAtomsProto.ImsRegistrationTermination find = find(imsRegistrationTermination);
            if (find != null) {
                find.count += imsRegistrationTermination.count;
                find.lastUsedMillis = getWallTimeMillis();
            } else {
                imsRegistrationTermination.lastUsedMillis = getWallTimeMillis();
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.imsRegistrationTermination = (PersistAtomsProto.ImsRegistrationTermination[]) insertAtRandomPlace(persistAtoms.imsRegistrationTermination, imsRegistrationTermination, this.mMaxNumImsRegistrationTerminations);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean setCarrierIdTableVersion(int i) {
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (persistAtoms.carrierIdTableVersion >= i) {
            return false;
        }
        persistAtoms.carrierIdTableVersion = i;
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        return true;
    }

    public synchronized void recordToggledAutoDataSwitch() {
        this.mAtoms.autoDataSwitchToggleCount++;
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
    }

    public synchronized void addNetworkRequestsV2(PersistAtomsProto.NetworkRequestsV2 networkRequestsV2) {
        try {
            PersistAtomsProto.NetworkRequestsV2 find = find(networkRequestsV2);
            if (find != null) {
                find.requestCount += networkRequestsV2.requestCount;
            } else {
                PersistAtomsProto.NetworkRequestsV2 networkRequestsV22 = new PersistAtomsProto.NetworkRequestsV2();
                networkRequestsV22.capability = networkRequestsV2.capability;
                networkRequestsV22.carrierId = networkRequestsV2.carrierId;
                networkRequestsV22.requestCount = networkRequestsV2.requestCount;
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.networkRequestsV2 = (PersistAtomsProto.NetworkRequestsV2[]) ArrayUtils.appendElement(PersistAtomsProto.NetworkRequestsV2.class, persistAtoms.networkRequestsV2, networkRequestsV22, true);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addImsRegistrationFeatureTagStats(PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats) {
        try {
            PersistAtomsProto.ImsRegistrationFeatureTagStats find = find(imsRegistrationFeatureTagStats);
            if (find != null) {
                find.registeredMillis += imsRegistrationFeatureTagStats.registeredMillis;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.imsRegistrationFeatureTagStats = (PersistAtomsProto.ImsRegistrationFeatureTagStats[]) insertAtRandomPlace(persistAtoms.imsRegistrationFeatureTagStats, imsRegistrationFeatureTagStats, this.mMaxNumImsRegistrationFeatureStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addRcsClientProvisioningStats(PersistAtomsProto.RcsClientProvisioningStats rcsClientProvisioningStats) {
        try {
            PersistAtomsProto.RcsClientProvisioningStats find = find(rcsClientProvisioningStats);
            if (find != null) {
                find.count++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.rcsClientProvisioningStats = (PersistAtomsProto.RcsClientProvisioningStats[]) insertAtRandomPlace(persistAtoms.rcsClientProvisioningStats, rcsClientProvisioningStats, this.mMaxNumRcsClientProvisioningStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addRcsAcsProvisioningStats(PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats) {
        try {
            PersistAtomsProto.RcsAcsProvisioningStats find = find(rcsAcsProvisioningStats);
            if (find != null) {
                find.count++;
                find.stateTimerMillis += rcsAcsProvisioningStats.stateTimerMillis;
            } else {
                rcsAcsProvisioningStats.count = 1;
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.rcsAcsProvisioningStats = (PersistAtomsProto.RcsAcsProvisioningStats[]) insertAtRandomPlace(persistAtoms.rcsAcsProvisioningStats, rcsAcsProvisioningStats, this.mMaxNumRcsAcsProvisioningStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addSipDelegateStats(PersistAtomsProto.SipDelegateStats sipDelegateStats) {
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        persistAtoms.sipDelegateStats = (PersistAtomsProto.SipDelegateStats[]) insertAtRandomPlace(persistAtoms.sipDelegateStats, sipDelegateStats, this.mMaxNumSipDelegateStats);
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
    }

    public synchronized void addSipTransportFeatureTagStats(PersistAtomsProto.SipTransportFeatureTagStats sipTransportFeatureTagStats) {
        try {
            PersistAtomsProto.SipTransportFeatureTagStats find = find(sipTransportFeatureTagStats);
            if (find != null) {
                find.associatedMillis += sipTransportFeatureTagStats.associatedMillis;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.sipTransportFeatureTagStats = (PersistAtomsProto.SipTransportFeatureTagStats[]) insertAtRandomPlace(persistAtoms.sipTransportFeatureTagStats, sipTransportFeatureTagStats, this.mMaxNumSipTransportFeatureTagStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addSipMessageResponse(PersistAtomsProto.SipMessageResponse sipMessageResponse) {
        try {
            PersistAtomsProto.SipMessageResponse find = find(sipMessageResponse);
            if (find != null) {
                find.count++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.sipMessageResponse = (PersistAtomsProto.SipMessageResponse[]) insertAtRandomPlace(persistAtoms.sipMessageResponse, sipMessageResponse, this.mMaxNumSipMessageResponseStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addCompleteSipTransportSession(PersistAtomsProto.SipTransportSession sipTransportSession) {
        try {
            PersistAtomsProto.SipTransportSession find = find(sipTransportSession);
            if (find != null) {
                find.sessionCount++;
                if (sipTransportSession.isEndedGracefully) {
                    find.endedGracefullyCount++;
                }
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.sipTransportSession = (PersistAtomsProto.SipTransportSession[]) insertAtRandomPlace(persistAtoms.sipTransportSession, sipTransportSession, this.mMaxNumSipTransportSessionStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addImsDedicatedBearerListenerEvent(PersistAtomsProto.ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent) {
        try {
            PersistAtomsProto.ImsDedicatedBearerListenerEvent find = find(imsDedicatedBearerListenerEvent);
            if (find != null) {
                find.eventCount++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.imsDedicatedBearerListenerEvent = (PersistAtomsProto.ImsDedicatedBearerListenerEvent[]) insertAtRandomPlace(persistAtoms.imsDedicatedBearerListenerEvent, imsDedicatedBearerListenerEvent, this.mMaxNumDedicatedBearerListenerEventStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addImsDedicatedBearerEvent(PersistAtomsProto.ImsDedicatedBearerEvent imsDedicatedBearerEvent) {
        try {
            PersistAtomsProto.ImsDedicatedBearerEvent find = find(imsDedicatedBearerEvent);
            if (find != null) {
                find.count++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.imsDedicatedBearerEvent = (PersistAtomsProto.ImsDedicatedBearerEvent[]) insertAtRandomPlace(persistAtoms.imsDedicatedBearerEvent, imsDedicatedBearerEvent, this.mMaxNumDedicatedBearerEventStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addImsRegistrationServiceDescStats(PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats) {
        try {
            PersistAtomsProto.ImsRegistrationServiceDescStats find = find(imsRegistrationServiceDescStats);
            if (find != null) {
                find.publishedMillis += imsRegistrationServiceDescStats.publishedMillis;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.imsRegistrationServiceDescStats = (PersistAtomsProto.ImsRegistrationServiceDescStats[]) insertAtRandomPlace(persistAtoms.imsRegistrationServiceDescStats, imsRegistrationServiceDescStats, this.mMaxNumImsRegistrationServiceDescStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addUceEventStats(PersistAtomsProto.UceEventStats uceEventStats) {
        try {
            PersistAtomsProto.UceEventStats find = find(uceEventStats);
            if (find != null) {
                find.count++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.uceEventStats = (PersistAtomsProto.UceEventStats[]) insertAtRandomPlace(persistAtoms.uceEventStats, uceEventStats, this.mMaxNumUceEventStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addPresenceNotifyEvent(PersistAtomsProto.PresenceNotifyEvent presenceNotifyEvent) {
        try {
            PersistAtomsProto.PresenceNotifyEvent find = find(presenceNotifyEvent);
            if (find != null) {
                find.rcsCapsCount += presenceNotifyEvent.rcsCapsCount;
                find.mmtelCapsCount += presenceNotifyEvent.mmtelCapsCount;
                find.noCapsCount += presenceNotifyEvent.noCapsCount;
                find.count += presenceNotifyEvent.count;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.presenceNotifyEvent = (PersistAtomsProto.PresenceNotifyEvent[]) insertAtRandomPlace(persistAtoms.presenceNotifyEvent, presenceNotifyEvent, this.mMaxNumPresenceNotifyEventStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addGbaEvent(PersistAtomsProto.GbaEvent gbaEvent) {
        try {
            PersistAtomsProto.GbaEvent find = find(gbaEvent);
            if (find != null) {
                find.count++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.gbaEvent = (PersistAtomsProto.GbaEvent[]) insertAtRandomPlace(persistAtoms.gbaEvent, gbaEvent, this.mMaxNumGbaEventStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addUnmeteredNetworks(int i, int i2, long j) {
        try {
            PersistAtomsProto.UnmeteredNetworks findUnmeteredNetworks = findUnmeteredNetworks(i);
            if (findUnmeteredNetworks == null) {
                PersistAtomsProto.UnmeteredNetworks unmeteredNetworks = new PersistAtomsProto.UnmeteredNetworks();
                unmeteredNetworks.phoneId = i;
                unmeteredNetworks.carrierId = i2;
                unmeteredNetworks.unmeteredNetworksBitmask = j;
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.unmeteredNetworks = (PersistAtomsProto.UnmeteredNetworks[]) ArrayUtils.appendElement(PersistAtomsProto.UnmeteredNetworks.class, persistAtoms.unmeteredNetworks, unmeteredNetworks, true);
            } else {
                if (findUnmeteredNetworks.carrierId != i2) {
                    findUnmeteredNetworks.carrierId = i2;
                    findUnmeteredNetworks.unmeteredNetworksBitmask = 0L;
                }
                long j2 = findUnmeteredNetworks.unmeteredNetworksBitmask;
                if ((j2 | j) != j2) {
                    findUnmeteredNetworks.unmeteredNetworksBitmask = j2 | j;
                }
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addOutgoingShortCodeSms(PersistAtomsProto.OutgoingShortCodeSms outgoingShortCodeSms) {
        try {
            PersistAtomsProto.OutgoingShortCodeSms find = find(outgoingShortCodeSms);
            if (find != null) {
                find.shortCodeSmsCount++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.outgoingShortCodeSms = (PersistAtomsProto.OutgoingShortCodeSms[]) insertAtRandomPlace(persistAtoms.outgoingShortCodeSms, outgoingShortCodeSms, this.mMaxOutgoingShortCodeSms);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addSatelliteControllerStats(PersistAtomsProto.SatelliteController satelliteController) {
        try {
            PersistAtomsProto.SatelliteController[] satelliteControllerArr = this.mAtoms.satelliteController;
            if (satelliteControllerArr != null) {
                if (satelliteControllerArr.length == 0) {
                }
                PersistAtomsProto.SatelliteController satelliteController2 = satelliteControllerArr[0];
                satelliteController2.countOfSatelliteServiceEnablementsSuccess += satelliteController.countOfSatelliteServiceEnablementsSuccess;
                satelliteController2.countOfSatelliteServiceEnablementsFail += satelliteController.countOfSatelliteServiceEnablementsFail;
                satelliteController2.countOfOutgoingDatagramSuccess += satelliteController.countOfOutgoingDatagramSuccess;
                satelliteController2.countOfOutgoingDatagramFail += satelliteController.countOfOutgoingDatagramFail;
                satelliteController2.countOfIncomingDatagramSuccess += satelliteController.countOfIncomingDatagramSuccess;
                satelliteController2.countOfIncomingDatagramFail += satelliteController.countOfIncomingDatagramFail;
                satelliteController2.countOfDatagramTypeSosSmsSuccess += satelliteController.countOfDatagramTypeSosSmsSuccess;
                satelliteController2.countOfDatagramTypeSosSmsFail += satelliteController.countOfDatagramTypeSosSmsFail;
                satelliteController2.countOfDatagramTypeLocationSharingSuccess += satelliteController.countOfDatagramTypeLocationSharingSuccess;
                satelliteController2.countOfDatagramTypeLocationSharingFail += satelliteController.countOfDatagramTypeLocationSharingFail;
                satelliteController2.countOfProvisionSuccess += satelliteController.countOfProvisionSuccess;
                satelliteController2.countOfProvisionFail += satelliteController.countOfProvisionFail;
                satelliteController2.countOfDeprovisionSuccess += satelliteController.countOfDeprovisionSuccess;
                satelliteController2.countOfDeprovisionFail += satelliteController.countOfDeprovisionFail;
                satelliteController2.totalServiceUptimeSec += satelliteController.totalServiceUptimeSec;
                satelliteController2.totalBatteryConsumptionPercent += satelliteController.totalBatteryConsumptionPercent;
                satelliteController2.totalBatteryChargedTimeSec += satelliteController.totalBatteryChargedTimeSec;
                satelliteController2.countOfDemoModeSatelliteServiceEnablementsSuccess += satelliteController.countOfDemoModeSatelliteServiceEnablementsSuccess;
                satelliteController2.countOfDemoModeSatelliteServiceEnablementsFail += satelliteController.countOfDemoModeSatelliteServiceEnablementsFail;
                satelliteController2.countOfDemoModeOutgoingDatagramSuccess += satelliteController.countOfDemoModeOutgoingDatagramSuccess;
                satelliteController2.countOfDemoModeOutgoingDatagramFail += satelliteController.countOfDemoModeOutgoingDatagramFail;
                satelliteController2.countOfDemoModeIncomingDatagramSuccess += satelliteController.countOfDemoModeIncomingDatagramSuccess;
                satelliteController2.countOfDemoModeIncomingDatagramFail += satelliteController.countOfDemoModeIncomingDatagramFail;
                satelliteController2.countOfDatagramTypeKeepAliveSuccess += satelliteController.countOfDatagramTypeKeepAliveSuccess;
                satelliteController2.countOfDatagramTypeKeepAliveFail += satelliteController.countOfDatagramTypeKeepAliveFail;
                satelliteController2.countOfAllowedSatelliteAccess += satelliteController.countOfAllowedSatelliteAccess;
                satelliteController2.countOfDisallowedSatelliteAccess += satelliteController.countOfDisallowedSatelliteAccess;
                satelliteController2.countOfSatelliteAccessCheckFail += satelliteController.countOfSatelliteAccessCheckFail;
                this.mAtoms.satelliteController = satelliteControllerArr;
                saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
            }
            satelliteControllerArr = new PersistAtomsProto.SatelliteController[]{new PersistAtomsProto.SatelliteController()};
            PersistAtomsProto.SatelliteController satelliteController22 = satelliteControllerArr[0];
            satelliteController22.countOfSatelliteServiceEnablementsSuccess += satelliteController.countOfSatelliteServiceEnablementsSuccess;
            satelliteController22.countOfSatelliteServiceEnablementsFail += satelliteController.countOfSatelliteServiceEnablementsFail;
            satelliteController22.countOfOutgoingDatagramSuccess += satelliteController.countOfOutgoingDatagramSuccess;
            satelliteController22.countOfOutgoingDatagramFail += satelliteController.countOfOutgoingDatagramFail;
            satelliteController22.countOfIncomingDatagramSuccess += satelliteController.countOfIncomingDatagramSuccess;
            satelliteController22.countOfIncomingDatagramFail += satelliteController.countOfIncomingDatagramFail;
            satelliteController22.countOfDatagramTypeSosSmsSuccess += satelliteController.countOfDatagramTypeSosSmsSuccess;
            satelliteController22.countOfDatagramTypeSosSmsFail += satelliteController.countOfDatagramTypeSosSmsFail;
            satelliteController22.countOfDatagramTypeLocationSharingSuccess += satelliteController.countOfDatagramTypeLocationSharingSuccess;
            satelliteController22.countOfDatagramTypeLocationSharingFail += satelliteController.countOfDatagramTypeLocationSharingFail;
            satelliteController22.countOfProvisionSuccess += satelliteController.countOfProvisionSuccess;
            satelliteController22.countOfProvisionFail += satelliteController.countOfProvisionFail;
            satelliteController22.countOfDeprovisionSuccess += satelliteController.countOfDeprovisionSuccess;
            satelliteController22.countOfDeprovisionFail += satelliteController.countOfDeprovisionFail;
            satelliteController22.totalServiceUptimeSec += satelliteController.totalServiceUptimeSec;
            satelliteController22.totalBatteryConsumptionPercent += satelliteController.totalBatteryConsumptionPercent;
            satelliteController22.totalBatteryChargedTimeSec += satelliteController.totalBatteryChargedTimeSec;
            satelliteController22.countOfDemoModeSatelliteServiceEnablementsSuccess += satelliteController.countOfDemoModeSatelliteServiceEnablementsSuccess;
            satelliteController22.countOfDemoModeSatelliteServiceEnablementsFail += satelliteController.countOfDemoModeSatelliteServiceEnablementsFail;
            satelliteController22.countOfDemoModeOutgoingDatagramSuccess += satelliteController.countOfDemoModeOutgoingDatagramSuccess;
            satelliteController22.countOfDemoModeOutgoingDatagramFail += satelliteController.countOfDemoModeOutgoingDatagramFail;
            satelliteController22.countOfDemoModeIncomingDatagramSuccess += satelliteController.countOfDemoModeIncomingDatagramSuccess;
            satelliteController22.countOfDemoModeIncomingDatagramFail += satelliteController.countOfDemoModeIncomingDatagramFail;
            satelliteController22.countOfDatagramTypeKeepAliveSuccess += satelliteController.countOfDatagramTypeKeepAliveSuccess;
            satelliteController22.countOfDatagramTypeKeepAliveFail += satelliteController.countOfDatagramTypeKeepAliveFail;
            satelliteController22.countOfAllowedSatelliteAccess += satelliteController.countOfAllowedSatelliteAccess;
            satelliteController22.countOfDisallowedSatelliteAccess += satelliteController.countOfDisallowedSatelliteAccess;
            satelliteController22.countOfSatelliteAccessCheckFail += satelliteController.countOfSatelliteAccessCheckFail;
            this.mAtoms.satelliteController = satelliteControllerArr;
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addSatelliteSessionStats(PersistAtomsProto.SatelliteSession satelliteSession) {
        try {
            PersistAtomsProto.SatelliteSession find = find(satelliteSession);
            if (find != null) {
                find.count++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.satelliteSession = (PersistAtomsProto.SatelliteSession[]) insertAtRandomPlace(persistAtoms.satelliteSession, satelliteSession, this.mMaxNumSatelliteStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addSatelliteIncomingDatagramStats(PersistAtomsProto.SatelliteIncomingDatagram satelliteIncomingDatagram) {
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        persistAtoms.satelliteIncomingDatagram = (PersistAtomsProto.SatelliteIncomingDatagram[]) insertAtRandomPlace(persistAtoms.satelliteIncomingDatagram, satelliteIncomingDatagram, this.mMaxNumSatelliteStats);
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
    }

    public synchronized void addSatelliteOutgoingDatagramStats(PersistAtomsProto.SatelliteOutgoingDatagram satelliteOutgoingDatagram) {
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        persistAtoms.satelliteOutgoingDatagram = (PersistAtomsProto.SatelliteOutgoingDatagram[]) insertAtRandomPlace(persistAtoms.satelliteOutgoingDatagram, satelliteOutgoingDatagram, this.mMaxNumSatelliteStats);
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
    }

    public synchronized void addSatelliteProvisionStats(PersistAtomsProto.SatelliteProvision satelliteProvision) {
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        persistAtoms.satelliteProvision = (PersistAtomsProto.SatelliteProvision[]) insertAtRandomPlace(persistAtoms.satelliteProvision, satelliteProvision, this.mMaxNumSatelliteStats);
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
    }

    public synchronized void addSatelliteSosMessageRecommenderStats(PersistAtomsProto.SatelliteSosMessageRecommender satelliteSosMessageRecommender) {
        try {
            PersistAtomsProto.SatelliteSosMessageRecommender find = find(satelliteSosMessageRecommender);
            if (find != null) {
                find.count++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.satelliteSosMessageRecommender = (PersistAtomsProto.SatelliteSosMessageRecommender[]) insertAtRandomPlace(persistAtoms.satelliteSosMessageRecommender, satelliteSosMessageRecommender, this.mMaxNumSatelliteStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addDataNetworkValidation(PersistAtomsProto.DataNetworkValidation dataNetworkValidation) {
        try {
            PersistAtomsProto.DataNetworkValidation find = find(dataNetworkValidation);
            if (find != null) {
                int i = find.networkValidationCount;
                int i2 = dataNetworkValidation.networkValidationCount;
                int i3 = i + i2;
                long j = ((dataNetworkValidation.elapsedTimeInMillis * i2) + (find.elapsedTimeInMillis * i)) / i3;
                find.networkValidationCount = i3;
                find.elapsedTimeInMillis = j;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.dataNetworkValidation = (PersistAtomsProto.DataNetworkValidation[]) insertAtRandomPlace(persistAtoms.dataNetworkValidation, dataNetworkValidation, this.mMaxNumDataCallSessions);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addCarrierRoamingSatelliteSessionStats(PersistAtomsProto.CarrierRoamingSatelliteSession carrierRoamingSatelliteSession) {
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        persistAtoms.carrierRoamingSatelliteSession = (PersistAtomsProto.CarrierRoamingSatelliteSession[]) insertAtRandomPlace(persistAtoms.carrierRoamingSatelliteSession, carrierRoamingSatelliteSession, 1);
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
    }

    public synchronized void addCarrierRoamingSatelliteControllerStats(PersistAtomsProto.CarrierRoamingSatelliteControllerStats carrierRoamingSatelliteControllerStats) {
        try {
            PersistAtomsProto.CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStatsArr = this.mAtoms.carrierRoamingSatelliteControllerStats;
            if (carrierRoamingSatelliteControllerStatsArr != null) {
                if (carrierRoamingSatelliteControllerStatsArr.length == 0) {
                }
                PersistAtomsProto.CarrierRoamingSatelliteControllerStats carrierRoamingSatelliteControllerStats2 = carrierRoamingSatelliteControllerStatsArr[0];
                carrierRoamingSatelliteControllerStats2.configDataSource = carrierRoamingSatelliteControllerStats.configDataSource;
                carrierRoamingSatelliteControllerStats2.countOfEntitlementStatusQueryRequest += carrierRoamingSatelliteControllerStats.countOfEntitlementStatusQueryRequest;
                carrierRoamingSatelliteControllerStats2.countOfSatelliteConfigUpdateRequest += carrierRoamingSatelliteControllerStats.countOfSatelliteConfigUpdateRequest;
                carrierRoamingSatelliteControllerStats2.countOfSatelliteNotificationDisplayed += carrierRoamingSatelliteControllerStats.countOfSatelliteNotificationDisplayed;
                carrierRoamingSatelliteControllerStats2.satelliteSessionGapMinSec = carrierRoamingSatelliteControllerStats.satelliteSessionGapMinSec;
                carrierRoamingSatelliteControllerStats2.satelliteSessionGapAvgSec = carrierRoamingSatelliteControllerStats.satelliteSessionGapAvgSec;
                carrierRoamingSatelliteControllerStats2.satelliteSessionGapMaxSec = carrierRoamingSatelliteControllerStats.satelliteSessionGapMaxSec;
                this.mAtoms.carrierRoamingSatelliteControllerStats = carrierRoamingSatelliteControllerStatsArr;
                saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
            }
            carrierRoamingSatelliteControllerStatsArr = new PersistAtomsProto.CarrierRoamingSatelliteControllerStats[]{new PersistAtomsProto.CarrierRoamingSatelliteControllerStats()};
            PersistAtomsProto.CarrierRoamingSatelliteControllerStats carrierRoamingSatelliteControllerStats22 = carrierRoamingSatelliteControllerStatsArr[0];
            carrierRoamingSatelliteControllerStats22.configDataSource = carrierRoamingSatelliteControllerStats.configDataSource;
            carrierRoamingSatelliteControllerStats22.countOfEntitlementStatusQueryRequest += carrierRoamingSatelliteControllerStats.countOfEntitlementStatusQueryRequest;
            carrierRoamingSatelliteControllerStats22.countOfSatelliteConfigUpdateRequest += carrierRoamingSatelliteControllerStats.countOfSatelliteConfigUpdateRequest;
            carrierRoamingSatelliteControllerStats22.countOfSatelliteNotificationDisplayed += carrierRoamingSatelliteControllerStats.countOfSatelliteNotificationDisplayed;
            carrierRoamingSatelliteControllerStats22.satelliteSessionGapMinSec = carrierRoamingSatelliteControllerStats.satelliteSessionGapMinSec;
            carrierRoamingSatelliteControllerStats22.satelliteSessionGapAvgSec = carrierRoamingSatelliteControllerStats.satelliteSessionGapAvgSec;
            carrierRoamingSatelliteControllerStats22.satelliteSessionGapMaxSec = carrierRoamingSatelliteControllerStats.satelliteSessionGapMaxSec;
            this.mAtoms.carrierRoamingSatelliteControllerStats = carrierRoamingSatelliteControllerStatsArr;
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addSatelliteEntitlementStats(PersistAtomsProto.SatelliteEntitlement satelliteEntitlement) {
        try {
            PersistAtomsProto.SatelliteEntitlement find = find(satelliteEntitlement);
            if (find != null) {
                find.count++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.satelliteEntitlement = (PersistAtomsProto.SatelliteEntitlement[]) insertAtRandomPlace(persistAtoms.satelliteEntitlement, satelliteEntitlement, this.mMaxNumSatelliteStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addSatelliteConfigUpdaterStats(PersistAtomsProto.SatelliteConfigUpdater satelliteConfigUpdater) {
        try {
            PersistAtomsProto.SatelliteConfigUpdater find = find(satelliteConfigUpdater);
            if (find != null) {
                find.count++;
            } else {
                PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
                persistAtoms.satelliteConfigUpdater = (PersistAtomsProto.SatelliteConfigUpdater[]) insertAtRandomPlace(persistAtoms.satelliteConfigUpdater, satelliteConfigUpdater, this.mMaxNumSatelliteStats);
            }
            saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addSatelliteAccessControllerStats(PersistAtomsProto.SatelliteAccessController satelliteAccessController) {
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        persistAtoms.satelliteAccessController = (PersistAtomsProto.SatelliteAccessController[]) insertAtRandomPlace(persistAtoms.satelliteAccessController, satelliteAccessController, this.mMaxNumSatelliteStats);
        saveAtomsToFile(CarrierServicesSmsFilter.FILTER_COMPLETE_TIMEOUT_MS);
    }

    @Nullable
    public synchronized PersistAtomsProto.VoiceCallSession[] getVoiceCallSessions(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.voiceCallSessionPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.voiceCallSessionPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.VoiceCallSession[] voiceCallSessionArr = persistAtoms2.voiceCallSession;
        persistAtoms2.voiceCallSession = new PersistAtomsProto.VoiceCallSession[0];
        saveAtomsToFile(500);
        return voiceCallSessionArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.VoiceCallRatUsage[] getVoiceCallRatUsages(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.voiceCallRatUsagePullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.voiceCallRatUsagePullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.VoiceCallRatUsage[] voiceCallRatUsageArr = this.mAtoms.voiceCallRatUsage;
        this.mVoiceCallRatTracker.clear();
        this.mAtoms.voiceCallRatUsage = new PersistAtomsProto.VoiceCallRatUsage[0];
        saveAtomsToFile(500);
        return voiceCallRatUsageArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.IncomingSms[] getIncomingSms(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.incomingSmsPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.incomingSmsPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.IncomingSms[] incomingSmsArr = persistAtoms2.incomingSms;
        persistAtoms2.incomingSms = new PersistAtomsProto.IncomingSms[0];
        saveAtomsToFile(500);
        return incomingSmsArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.OutgoingSms[] getOutgoingSms(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.outgoingSmsPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.outgoingSmsPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.OutgoingSms[] outgoingSmsArr = persistAtoms2.outgoingSms;
        persistAtoms2.outgoingSms = new PersistAtomsProto.OutgoingSms[0];
        saveAtomsToFile(500);
        return outgoingSmsArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.DataCallSession[] getDataCallSessions(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.dataCallSessionPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.dataCallSessionPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.DataCallSession[] dataCallSessionArr = persistAtoms2.dataCallSession;
        persistAtoms2.dataCallSession = new PersistAtomsProto.DataCallSession[0];
        saveAtomsToFile(500);
        for (PersistAtomsProto.DataCallSession dataCallSession : dataCallSessionArr) {
            sortBaseOnArray(dataCallSession.handoverFailureCauses, dataCallSession.handoverFailureRat);
        }
        return dataCallSessionArr;
    }

    private void sortBaseOnArray(final int[] iArr, int[] iArr2) {
        if (iArr2.length != iArr.length) {
            return;
        }
        int[] array = IntStream.range(0, iArr.length).boxed().sorted(Comparator.comparingInt(new ToIntFunction() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda3
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                int lambda$sortBaseOnArray$0;
                lambda$sortBaseOnArray$0 = PersistAtomsStorage.lambda$sortBaseOnArray$0(iArr, (Integer) obj);
                return lambda$sortBaseOnArray$0;
            }
        })).mapToInt(new RILUtils$$ExternalSyntheticLambda0()).toArray();
        int[] copyOf = Arrays.copyOf(iArr, iArr.length);
        int[] copyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        for (int i = 0; i < array.length; i++) {
            iArr[i] = copyOf[array[i]];
            iArr2[i] = copyOf2[array[i]];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sortBaseOnArray$0(int[] iArr, Integer num) {
        return iArr[num.intValue()];
    }

    @Nullable
    public synchronized PersistAtomsProto.CellularServiceState[] getCellularServiceStates(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.cellularServiceStatePullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.cellularServiceStatePullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.CellularServiceState[] cellularServiceStateArr = this.mAtoms.cellularServiceState;
        Arrays.stream(cellularServiceStateArr).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((PersistAtomsProto.CellularServiceState) obj).lastUsedMillis = 0L;
            }
        });
        this.mAtoms.cellularServiceState = new PersistAtomsProto.CellularServiceState[0];
        saveAtomsToFile(500);
        return cellularServiceStateArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.CellularDataServiceSwitch[] getCellularDataServiceSwitches(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.cellularDataServiceSwitchPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.cellularDataServiceSwitchPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.CellularDataServiceSwitch[] cellularDataServiceSwitchArr = this.mAtoms.cellularDataServiceSwitch;
        Arrays.stream(cellularDataServiceSwitchArr).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((PersistAtomsProto.CellularDataServiceSwitch) obj).lastUsedMillis = 0L;
            }
        });
        this.mAtoms.cellularDataServiceSwitch = new PersistAtomsProto.CellularDataServiceSwitch[0];
        saveAtomsToFile(500);
        return cellularDataServiceSwitchArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.ImsRegistrationStats[] getImsRegistrationStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        long j2 = wallTimeMillis - persistAtoms.imsRegistrationStatsPullTimestampMillis;
        if (j2 <= j) {
            return null;
        }
        persistAtoms.imsRegistrationStatsPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.ImsRegistrationStats[] imsRegistrationStatsArr = this.mAtoms.imsRegistrationStats;
        Arrays.stream(imsRegistrationStatsArr).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((PersistAtomsProto.ImsRegistrationStats) obj).lastUsedMillis = 0L;
            }
        });
        this.mAtoms.imsRegistrationStats = new PersistAtomsProto.ImsRegistrationStats[0];
        saveAtomsToFile(500);
        return normalizeData(imsRegistrationStatsArr, j2);
    }

    @Nullable
    public synchronized PersistAtomsProto.ImsRegistrationTermination[] getImsRegistrationTerminations(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.imsRegistrationTerminationPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.imsRegistrationTerminationPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.ImsRegistrationTermination[] imsRegistrationTerminationArr = this.mAtoms.imsRegistrationTermination;
        Arrays.stream(imsRegistrationTerminationArr).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((PersistAtomsProto.ImsRegistrationTermination) obj).lastUsedMillis = 0L;
            }
        });
        this.mAtoms.imsRegistrationTermination = new PersistAtomsProto.ImsRegistrationTermination[0];
        saveAtomsToFile(500);
        return imsRegistrationTerminationArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.NetworkRequestsV2[] getNetworkRequestsV2(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.networkRequestsV2PullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.networkRequestsV2PullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.NetworkRequestsV2[] networkRequestsV2Arr = persistAtoms2.networkRequestsV2;
        persistAtoms2.networkRequestsV2 = new PersistAtomsProto.NetworkRequestsV2[0];
        saveAtomsToFile(500);
        return networkRequestsV2Arr;
    }

    public synchronized int getAutoDataSwitchToggleCount() {
        int i;
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        i = persistAtoms.autoDataSwitchToggleCount;
        if (i > 0) {
            persistAtoms.autoDataSwitchToggleCount = 0;
            saveAtomsToFile(500);
        }
        return i;
    }

    @Nullable
    public synchronized PersistAtomsProto.ImsRegistrationFeatureTagStats[] getImsRegistrationFeatureTagStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.rcsAcsProvisioningStatsPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.imsRegistrationFeatureTagStatsPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.ImsRegistrationFeatureTagStats[] imsRegistrationFeatureTagStatsArr = persistAtoms2.imsRegistrationFeatureTagStats;
        persistAtoms2.imsRegistrationFeatureTagStats = new PersistAtomsProto.ImsRegistrationFeatureTagStats[0];
        saveAtomsToFile(500);
        return imsRegistrationFeatureTagStatsArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.RcsClientProvisioningStats[] getRcsClientProvisioningStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.rcsClientProvisioningStatsPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.rcsClientProvisioningStatsPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.RcsClientProvisioningStats[] rcsClientProvisioningStatsArr = persistAtoms2.rcsClientProvisioningStats;
        persistAtoms2.rcsClientProvisioningStats = new PersistAtomsProto.RcsClientProvisioningStats[0];
        saveAtomsToFile(500);
        return rcsClientProvisioningStatsArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.RcsAcsProvisioningStats[] getRcsAcsProvisioningStats(long j) {
        try {
            long wallTimeMillis = getWallTimeMillis();
            PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
            long j2 = wallTimeMillis - persistAtoms.rcsAcsProvisioningStatsPullTimestampMillis;
            if (j2 <= j) {
                return null;
            }
            persistAtoms.rcsAcsProvisioningStatsPullTimestampMillis = getWallTimeMillis();
            PersistAtomsProto.RcsAcsProvisioningStats[] rcsAcsProvisioningStatsArr = this.mAtoms.rcsAcsProvisioningStats;
            for (PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats : rcsAcsProvisioningStatsArr) {
                if (j2 > 86400000) {
                    rcsAcsProvisioningStats.stateTimerMillis = normalizeDurationTo24H(rcsAcsProvisioningStats.stateTimerMillis, j2);
                }
            }
            this.mAtoms.rcsAcsProvisioningStats = new PersistAtomsProto.RcsAcsProvisioningStats[0];
            saveAtomsToFile(500);
            return rcsAcsProvisioningStatsArr;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public synchronized PersistAtomsProto.SipDelegateStats[] getSipDelegateStats(long j) {
        try {
            long wallTimeMillis = getWallTimeMillis();
            PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
            long j2 = wallTimeMillis - persistAtoms.sipDelegateStatsPullTimestampMillis;
            if (j2 <= j) {
                return null;
            }
            persistAtoms.sipDelegateStatsPullTimestampMillis = getWallTimeMillis();
            PersistAtomsProto.SipDelegateStats[] sipDelegateStatsArr = this.mAtoms.sipDelegateStats;
            for (PersistAtomsProto.SipDelegateStats sipDelegateStats : sipDelegateStatsArr) {
                if (j2 > 86400000) {
                    sipDelegateStats.uptimeMillis = normalizeDurationTo24H(sipDelegateStats.uptimeMillis, j2);
                }
            }
            this.mAtoms.sipDelegateStats = new PersistAtomsProto.SipDelegateStats[0];
            saveAtomsToFile(500);
            return sipDelegateStatsArr;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public synchronized PersistAtomsProto.SipTransportFeatureTagStats[] getSipTransportFeatureTagStats(long j) {
        try {
            long wallTimeMillis = getWallTimeMillis();
            PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
            long j2 = wallTimeMillis - persistAtoms.sipTransportFeatureTagStatsPullTimestampMillis;
            if (j2 <= j) {
                return null;
            }
            persistAtoms.sipTransportFeatureTagStatsPullTimestampMillis = getWallTimeMillis();
            PersistAtomsProto.SipTransportFeatureTagStats[] sipTransportFeatureTagStatsArr = this.mAtoms.sipTransportFeatureTagStats;
            for (PersistAtomsProto.SipTransportFeatureTagStats sipTransportFeatureTagStats : sipTransportFeatureTagStatsArr) {
                if (j2 > 86400000) {
                    sipTransportFeatureTagStats.associatedMillis = normalizeDurationTo24H(sipTransportFeatureTagStats.associatedMillis, j2);
                }
            }
            this.mAtoms.sipTransportFeatureTagStats = new PersistAtomsProto.SipTransportFeatureTagStats[0];
            saveAtomsToFile(500);
            return sipTransportFeatureTagStatsArr;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public synchronized PersistAtomsProto.SipMessageResponse[] getSipMessageResponse(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.sipMessageResponsePullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.sipMessageResponsePullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SipMessageResponse[] sipMessageResponseArr = persistAtoms2.sipMessageResponse;
        persistAtoms2.sipMessageResponse = new PersistAtomsProto.SipMessageResponse[0];
        saveAtomsToFile(500);
        return sipMessageResponseArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SipTransportSession[] getSipTransportSession(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.sipTransportSessionPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.sipTransportSessionPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SipTransportSession[] sipTransportSessionArr = persistAtoms2.sipTransportSession;
        persistAtoms2.sipTransportSession = new PersistAtomsProto.SipTransportSession[0];
        saveAtomsToFile(500);
        return sipTransportSessionArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.ImsDedicatedBearerListenerEvent[] getImsDedicatedBearerListenerEvent(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.imsDedicatedBearerListenerEventPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.imsDedicatedBearerListenerEventPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.ImsDedicatedBearerListenerEvent[] imsDedicatedBearerListenerEventArr = persistAtoms2.imsDedicatedBearerListenerEvent;
        persistAtoms2.imsDedicatedBearerListenerEvent = new PersistAtomsProto.ImsDedicatedBearerListenerEvent[0];
        saveAtomsToFile(500);
        return imsDedicatedBearerListenerEventArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.ImsDedicatedBearerEvent[] getImsDedicatedBearerEvent(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.imsDedicatedBearerEventPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.imsDedicatedBearerEventPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.ImsDedicatedBearerEvent[] imsDedicatedBearerEventArr = persistAtoms2.imsDedicatedBearerEvent;
        persistAtoms2.imsDedicatedBearerEvent = new PersistAtomsProto.ImsDedicatedBearerEvent[0];
        saveAtomsToFile(500);
        return imsDedicatedBearerEventArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.ImsRegistrationServiceDescStats[] getImsRegistrationServiceDescStats(long j) {
        try {
            long wallTimeMillis = getWallTimeMillis();
            PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
            long j2 = wallTimeMillis - persistAtoms.imsRegistrationServiceDescStatsPullTimestampMillis;
            if (j2 <= j) {
                return null;
            }
            persistAtoms.imsRegistrationServiceDescStatsPullTimestampMillis = getWallTimeMillis();
            PersistAtomsProto.ImsRegistrationServiceDescStats[] imsRegistrationServiceDescStatsArr = this.mAtoms.imsRegistrationServiceDescStats;
            for (PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats : imsRegistrationServiceDescStatsArr) {
                if (j2 > 86400000) {
                    imsRegistrationServiceDescStats.publishedMillis = normalizeDurationTo24H(imsRegistrationServiceDescStats.publishedMillis, j2);
                }
            }
            this.mAtoms.imsRegistrationServiceDescStats = new PersistAtomsProto.ImsRegistrationServiceDescStats[0];
            saveAtomsToFile(500);
            return imsRegistrationServiceDescStatsArr;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public synchronized PersistAtomsProto.UceEventStats[] getUceEventStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.uceEventStatsPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.uceEventStatsPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.UceEventStats[] uceEventStatsArr = persistAtoms2.uceEventStats;
        persistAtoms2.uceEventStats = new PersistAtomsProto.UceEventStats[0];
        saveAtomsToFile(500);
        return uceEventStatsArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.PresenceNotifyEvent[] getPresenceNotifyEvent(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.presenceNotifyEventPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.presenceNotifyEventPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.PresenceNotifyEvent[] presenceNotifyEventArr = persistAtoms2.presenceNotifyEvent;
        persistAtoms2.presenceNotifyEvent = new PersistAtomsProto.PresenceNotifyEvent[0];
        saveAtomsToFile(500);
        return presenceNotifyEventArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.GbaEvent[] getGbaEvent(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.gbaEventPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.gbaEventPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.GbaEvent[] gbaEventArr = persistAtoms2.gbaEvent;
        persistAtoms2.gbaEvent = new PersistAtomsProto.GbaEvent[0];
        saveAtomsToFile(500);
        return gbaEventArr;
    }

    public synchronized long getUnmeteredNetworks(int i, int i2) {
        PersistAtomsProto.UnmeteredNetworks findUnmeteredNetworks = findUnmeteredNetworks(i);
        long j = 0;
        if (findUnmeteredNetworks == null) {
            return 0L;
        }
        if (findUnmeteredNetworks.carrierId == i2) {
            j = findUnmeteredNetworks.unmeteredNetworksBitmask;
        }
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        persistAtoms.unmeteredNetworks = (PersistAtomsProto.UnmeteredNetworks[]) sanitizeAtoms((PersistAtomsProto.UnmeteredNetworks[]) ArrayUtils.removeElement(PersistAtomsProto.UnmeteredNetworks.class, persistAtoms.unmeteredNetworks, findUnmeteredNetworks), PersistAtomsProto.UnmeteredNetworks.class);
        saveAtomsToFile(500);
        return j;
    }

    @Nullable
    public synchronized PersistAtomsProto.OutgoingShortCodeSms[] getOutgoingShortCodeSms(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.outgoingShortCodeSmsPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.outgoingShortCodeSmsPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.OutgoingShortCodeSms[] outgoingShortCodeSmsArr = persistAtoms2.outgoingShortCodeSms;
        persistAtoms2.outgoingShortCodeSms = new PersistAtomsProto.OutgoingShortCodeSms[0];
        saveAtomsToFile(500);
        return outgoingShortCodeSmsArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SatelliteController[] getSatelliteControllerStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.satelliteControllerPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.satelliteControllerPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SatelliteController[] satelliteControllerArr = persistAtoms2.satelliteController;
        persistAtoms2.satelliteController = new PersistAtomsProto.SatelliteController[0];
        saveAtomsToFile(500);
        return satelliteControllerArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SatelliteSession[] getSatelliteSessionStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.satelliteSessionPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.satelliteSessionPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SatelliteSession[] satelliteSessionArr = persistAtoms2.satelliteSession;
        persistAtoms2.satelliteSession = new PersistAtomsProto.SatelliteSession[0];
        saveAtomsToFile(500);
        return satelliteSessionArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SatelliteIncomingDatagram[] getSatelliteIncomingDatagramStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.satelliteIncomingDatagramPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.satelliteIncomingDatagramPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SatelliteIncomingDatagram[] satelliteIncomingDatagramArr = persistAtoms2.satelliteIncomingDatagram;
        persistAtoms2.satelliteIncomingDatagram = new PersistAtomsProto.SatelliteIncomingDatagram[0];
        saveAtomsToFile(500);
        return satelliteIncomingDatagramArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SatelliteOutgoingDatagram[] getSatelliteOutgoingDatagramStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.satelliteOutgoingDatagramPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.satelliteOutgoingDatagramPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SatelliteOutgoingDatagram[] satelliteOutgoingDatagramArr = persistAtoms2.satelliteOutgoingDatagram;
        persistAtoms2.satelliteOutgoingDatagram = new PersistAtomsProto.SatelliteOutgoingDatagram[0];
        saveAtomsToFile(500);
        return satelliteOutgoingDatagramArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SatelliteProvision[] getSatelliteProvisionStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.satelliteProvisionPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.satelliteProvisionPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SatelliteProvision[] satelliteProvisionArr = persistAtoms2.satelliteProvision;
        persistAtoms2.satelliteProvision = new PersistAtomsProto.SatelliteProvision[0];
        saveAtomsToFile(500);
        return satelliteProvisionArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SatelliteSosMessageRecommender[] getSatelliteSosMessageRecommenderStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.satelliteSosMessageRecommenderPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.satelliteSosMessageRecommenderPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SatelliteSosMessageRecommender[] satelliteSosMessageRecommenderArr = persistAtoms2.satelliteSosMessageRecommender;
        persistAtoms2.satelliteSosMessageRecommender = new PersistAtomsProto.SatelliteSosMessageRecommender[0];
        saveAtomsToFile(500);
        return satelliteSosMessageRecommenderArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.DataNetworkValidation[] getDataNetworkValidation(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.dataNetworkValidationPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.dataNetworkValidationPullTimestampMillis = wallTimeMillis;
        PersistAtomsProto.DataNetworkValidation[] dataNetworkValidationArr = persistAtoms.dataNetworkValidation;
        persistAtoms.dataNetworkValidation = new PersistAtomsProto.DataNetworkValidation[0];
        saveAtomsToFile(500);
        return dataNetworkValidationArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.CarrierRoamingSatelliteSession[] getCarrierRoamingSatelliteSessionStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.carrierRoamingSatelliteSessionPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.carrierRoamingSatelliteSessionPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.CarrierRoamingSatelliteSession[] carrierRoamingSatelliteSessionArr = persistAtoms2.carrierRoamingSatelliteSession;
        persistAtoms2.carrierRoamingSatelliteSession = new PersistAtomsProto.CarrierRoamingSatelliteSession[0];
        saveAtomsToFile(500);
        return carrierRoamingSatelliteSessionArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.CarrierRoamingSatelliteControllerStats[] getCarrierRoamingSatelliteControllerStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.carrierRoamingSatelliteControllerStatsPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.carrierRoamingSatelliteControllerStatsPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStatsArr = persistAtoms2.carrierRoamingSatelliteControllerStats;
        persistAtoms2.carrierRoamingSatelliteControllerStats = new PersistAtomsProto.CarrierRoamingSatelliteControllerStats[0];
        saveAtomsToFile(500);
        return carrierRoamingSatelliteControllerStatsArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SatelliteEntitlement[] getSatelliteEntitlementStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.satelliteEntitlementPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.satelliteEntitlementPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SatelliteEntitlement[] satelliteEntitlementArr = persistAtoms2.satelliteEntitlement;
        persistAtoms2.satelliteEntitlement = new PersistAtomsProto.SatelliteEntitlement[0];
        saveAtomsToFile(500);
        return satelliteEntitlementArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SatelliteConfigUpdater[] getSatelliteConfigUpdaterStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.satelliteConfigUpdaterPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.satelliteConfigUpdaterPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SatelliteConfigUpdater[] satelliteConfigUpdaterArr = persistAtoms2.satelliteConfigUpdater;
        persistAtoms2.satelliteConfigUpdater = new PersistAtomsProto.SatelliteConfigUpdater[0];
        saveAtomsToFile(500);
        return satelliteConfigUpdaterArr;
    }

    @Nullable
    public synchronized PersistAtomsProto.SatelliteAccessController[] getSatelliteAccessControllerStats(long j) {
        long wallTimeMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms = this.mAtoms;
        if (wallTimeMillis - persistAtoms.satelliteAccessControllerPullTimestampMillis <= j) {
            return null;
        }
        persistAtoms.satelliteAccessControllerPullTimestampMillis = getWallTimeMillis();
        PersistAtomsProto.PersistAtoms persistAtoms2 = this.mAtoms;
        PersistAtomsProto.SatelliteAccessController[] satelliteAccessControllerArr = persistAtoms2.satelliteAccessController;
        persistAtoms2.satelliteAccessController = new PersistAtomsProto.SatelliteAccessController[0];
        saveAtomsToFile(500);
        return satelliteAccessControllerArr;
    }

    public synchronized void flushAtoms() {
        saveAtomsToFile(0);
    }

    public synchronized void clearAtoms() {
        this.mAtoms = makeNewPersistAtoms();
        saveAtomsToFile(0);
    }

    private PersistAtomsProto.PersistAtoms loadAtomsFromFile() {
        try {
            PersistAtomsProto.PersistAtoms parseFrom = PersistAtomsProto.PersistAtoms.parseFrom(Files.readAllBytes(this.mContext.getFileStreamPath("persist_atoms.pb").toPath()));
            if (!Build.FINGERPRINT.equals(parseFrom.buildFingerprint)) {
                Rlog.d(TAG, "Build changed");
                return makeNewPersistAtoms();
            }
            parseFrom.voiceCallRatUsage = (PersistAtomsProto.VoiceCallRatUsage[]) sanitizeAtoms(parseFrom.voiceCallRatUsage, PersistAtomsProto.VoiceCallRatUsage.class);
            parseFrom.voiceCallSession = (PersistAtomsProto.VoiceCallSession[]) sanitizeAtoms(parseFrom.voiceCallSession, PersistAtomsProto.VoiceCallSession.class, this.mMaxNumVoiceCallSessions);
            parseFrom.incomingSms = (PersistAtomsProto.IncomingSms[]) sanitizeAtoms(parseFrom.incomingSms, PersistAtomsProto.IncomingSms.class, this.mMaxNumSms);
            parseFrom.outgoingSms = (PersistAtomsProto.OutgoingSms[]) sanitizeAtoms(parseFrom.outgoingSms, PersistAtomsProto.OutgoingSms.class, this.mMaxNumSms);
            parseFrom.carrierIdMismatch = (PersistAtomsProto.CarrierIdMismatch[]) sanitizeAtoms(parseFrom.carrierIdMismatch, PersistAtomsProto.CarrierIdMismatch.class, this.mMaxNumCarrierIdMismatches);
            parseFrom.dataCallSession = (PersistAtomsProto.DataCallSession[]) sanitizeAtoms(parseFrom.dataCallSession, PersistAtomsProto.DataCallSession.class, this.mMaxNumDataCallSessions);
            parseFrom.cellularServiceState = (PersistAtomsProto.CellularServiceState[]) sanitizeAtoms(parseFrom.cellularServiceState, PersistAtomsProto.CellularServiceState.class, this.mMaxNumCellularServiceStates);
            parseFrom.cellularDataServiceSwitch = (PersistAtomsProto.CellularDataServiceSwitch[]) sanitizeAtoms(parseFrom.cellularDataServiceSwitch, PersistAtomsProto.CellularDataServiceSwitch.class, this.mMaxNumCellularDataSwitches);
            parseFrom.imsRegistrationStats = (PersistAtomsProto.ImsRegistrationStats[]) sanitizeAtoms(parseFrom.imsRegistrationStats, PersistAtomsProto.ImsRegistrationStats.class, this.mMaxNumImsRegistrationStats);
            parseFrom.imsRegistrationTermination = (PersistAtomsProto.ImsRegistrationTermination[]) sanitizeAtoms(parseFrom.imsRegistrationTermination, PersistAtomsProto.ImsRegistrationTermination.class, this.mMaxNumImsRegistrationTerminations);
            parseFrom.networkRequestsV2 = (PersistAtomsProto.NetworkRequestsV2[]) sanitizeAtoms(parseFrom.networkRequestsV2, PersistAtomsProto.NetworkRequestsV2.class);
            parseFrom.imsRegistrationFeatureTagStats = (PersistAtomsProto.ImsRegistrationFeatureTagStats[]) sanitizeAtoms(parseFrom.imsRegistrationFeatureTagStats, PersistAtomsProto.ImsRegistrationFeatureTagStats.class, this.mMaxNumImsRegistrationFeatureStats);
            parseFrom.rcsClientProvisioningStats = (PersistAtomsProto.RcsClientProvisioningStats[]) sanitizeAtoms(parseFrom.rcsClientProvisioningStats, PersistAtomsProto.RcsClientProvisioningStats.class, this.mMaxNumRcsClientProvisioningStats);
            parseFrom.rcsAcsProvisioningStats = (PersistAtomsProto.RcsAcsProvisioningStats[]) sanitizeAtoms(parseFrom.rcsAcsProvisioningStats, PersistAtomsProto.RcsAcsProvisioningStats.class, this.mMaxNumRcsAcsProvisioningStats);
            parseFrom.sipDelegateStats = (PersistAtomsProto.SipDelegateStats[]) sanitizeAtoms(parseFrom.sipDelegateStats, PersistAtomsProto.SipDelegateStats.class, this.mMaxNumSipDelegateStats);
            parseFrom.sipTransportFeatureTagStats = (PersistAtomsProto.SipTransportFeatureTagStats[]) sanitizeAtoms(parseFrom.sipTransportFeatureTagStats, PersistAtomsProto.SipTransportFeatureTagStats.class, this.mMaxNumSipTransportFeatureTagStats);
            parseFrom.sipMessageResponse = (PersistAtomsProto.SipMessageResponse[]) sanitizeAtoms(parseFrom.sipMessageResponse, PersistAtomsProto.SipMessageResponse.class, this.mMaxNumSipMessageResponseStats);
            parseFrom.sipTransportSession = (PersistAtomsProto.SipTransportSession[]) sanitizeAtoms(parseFrom.sipTransportSession, PersistAtomsProto.SipTransportSession.class, this.mMaxNumSipTransportSessionStats);
            parseFrom.imsDedicatedBearerListenerEvent = (PersistAtomsProto.ImsDedicatedBearerListenerEvent[]) sanitizeAtoms(parseFrom.imsDedicatedBearerListenerEvent, PersistAtomsProto.ImsDedicatedBearerListenerEvent.class, this.mMaxNumDedicatedBearerListenerEventStats);
            parseFrom.imsDedicatedBearerEvent = (PersistAtomsProto.ImsDedicatedBearerEvent[]) sanitizeAtoms(parseFrom.imsDedicatedBearerEvent, PersistAtomsProto.ImsDedicatedBearerEvent.class, this.mMaxNumDedicatedBearerEventStats);
            parseFrom.imsRegistrationServiceDescStats = (PersistAtomsProto.ImsRegistrationServiceDescStats[]) sanitizeAtoms(parseFrom.imsRegistrationServiceDescStats, PersistAtomsProto.ImsRegistrationServiceDescStats.class, this.mMaxNumImsRegistrationServiceDescStats);
            parseFrom.uceEventStats = (PersistAtomsProto.UceEventStats[]) sanitizeAtoms(parseFrom.uceEventStats, PersistAtomsProto.UceEventStats.class, this.mMaxNumUceEventStats);
            parseFrom.presenceNotifyEvent = (PersistAtomsProto.PresenceNotifyEvent[]) sanitizeAtoms(parseFrom.presenceNotifyEvent, PersistAtomsProto.PresenceNotifyEvent.class, this.mMaxNumPresenceNotifyEventStats);
            parseFrom.gbaEvent = (PersistAtomsProto.GbaEvent[]) sanitizeAtoms(parseFrom.gbaEvent, PersistAtomsProto.GbaEvent.class, this.mMaxNumGbaEventStats);
            parseFrom.unmeteredNetworks = (PersistAtomsProto.UnmeteredNetworks[]) sanitizeAtoms(parseFrom.unmeteredNetworks, PersistAtomsProto.UnmeteredNetworks.class);
            parseFrom.outgoingShortCodeSms = (PersistAtomsProto.OutgoingShortCodeSms[]) sanitizeAtoms(parseFrom.outgoingShortCodeSms, PersistAtomsProto.OutgoingShortCodeSms.class, this.mMaxOutgoingShortCodeSms);
            parseFrom.satelliteController = (PersistAtomsProto.SatelliteController[]) sanitizeAtoms(parseFrom.satelliteController, PersistAtomsProto.SatelliteController.class, 1);
            parseFrom.satelliteSession = (PersistAtomsProto.SatelliteSession[]) sanitizeAtoms(parseFrom.satelliteSession, PersistAtomsProto.SatelliteSession.class, this.mMaxNumSatelliteStats);
            parseFrom.satelliteIncomingDatagram = (PersistAtomsProto.SatelliteIncomingDatagram[]) sanitizeAtoms(parseFrom.satelliteIncomingDatagram, PersistAtomsProto.SatelliteIncomingDatagram.class, this.mMaxNumSatelliteStats);
            parseFrom.satelliteOutgoingDatagram = (PersistAtomsProto.SatelliteOutgoingDatagram[]) sanitizeAtoms(parseFrom.satelliteOutgoingDatagram, PersistAtomsProto.SatelliteOutgoingDatagram.class, this.mMaxNumSatelliteStats);
            parseFrom.satelliteProvision = (PersistAtomsProto.SatelliteProvision[]) sanitizeAtoms(parseFrom.satelliteProvision, PersistAtomsProto.SatelliteProvision.class, this.mMaxNumSatelliteStats);
            parseFrom.satelliteSosMessageRecommender = (PersistAtomsProto.SatelliteSosMessageRecommender[]) sanitizeAtoms(parseFrom.satelliteSosMessageRecommender, PersistAtomsProto.SatelliteSosMessageRecommender.class, this.mMaxNumSatelliteStats);
            parseFrom.dataNetworkValidation = (PersistAtomsProto.DataNetworkValidation[]) sanitizeAtoms(parseFrom.dataNetworkValidation, PersistAtomsProto.DataNetworkValidation.class, this.mMaxNumDataNetworkValidation);
            parseFrom.carrierRoamingSatelliteSession = (PersistAtomsProto.CarrierRoamingSatelliteSession[]) sanitizeAtoms(parseFrom.carrierRoamingSatelliteSession, PersistAtomsProto.CarrierRoamingSatelliteSession.class, this.mMaxNumSatelliteStats);
            parseFrom.carrierRoamingSatelliteControllerStats = (PersistAtomsProto.CarrierRoamingSatelliteControllerStats[]) sanitizeAtoms(parseFrom.carrierRoamingSatelliteControllerStats, PersistAtomsProto.CarrierRoamingSatelliteControllerStats.class, 1);
            parseFrom.satelliteEntitlement = (PersistAtomsProto.SatelliteEntitlement[]) sanitizeAtoms(parseFrom.satelliteEntitlement, PersistAtomsProto.SatelliteEntitlement.class, this.mMaxNumSatelliteStats);
            parseFrom.satelliteConfigUpdater = (PersistAtomsProto.SatelliteConfigUpdater[]) sanitizeAtoms(parseFrom.satelliteConfigUpdater, PersistAtomsProto.SatelliteConfigUpdater.class, this.mMaxNumSatelliteStats);
            parseFrom.satelliteAccessController = (PersistAtomsProto.SatelliteAccessController[]) sanitizeAtoms(parseFrom.satelliteAccessController, PersistAtomsProto.SatelliteAccessController.class, this.mMaxNumSatelliteStats);
            parseFrom.voiceCallRatUsagePullTimestampMillis = sanitizeTimestamp(parseFrom.voiceCallRatUsagePullTimestampMillis);
            parseFrom.voiceCallSessionPullTimestampMillis = sanitizeTimestamp(parseFrom.voiceCallSessionPullTimestampMillis);
            parseFrom.incomingSmsPullTimestampMillis = sanitizeTimestamp(parseFrom.incomingSmsPullTimestampMillis);
            parseFrom.outgoingSmsPullTimestampMillis = sanitizeTimestamp(parseFrom.outgoingSmsPullTimestampMillis);
            parseFrom.dataCallSessionPullTimestampMillis = sanitizeTimestamp(parseFrom.dataCallSessionPullTimestampMillis);
            parseFrom.cellularServiceStatePullTimestampMillis = sanitizeTimestamp(parseFrom.cellularServiceStatePullTimestampMillis);
            parseFrom.cellularDataServiceSwitchPullTimestampMillis = sanitizeTimestamp(parseFrom.cellularDataServiceSwitchPullTimestampMillis);
            parseFrom.imsRegistrationStatsPullTimestampMillis = sanitizeTimestamp(parseFrom.imsRegistrationStatsPullTimestampMillis);
            parseFrom.imsRegistrationTerminationPullTimestampMillis = sanitizeTimestamp(parseFrom.imsRegistrationTerminationPullTimestampMillis);
            parseFrom.networkRequestsV2PullTimestampMillis = sanitizeTimestamp(parseFrom.networkRequestsV2PullTimestampMillis);
            parseFrom.imsRegistrationFeatureTagStatsPullTimestampMillis = sanitizeTimestamp(parseFrom.imsRegistrationFeatureTagStatsPullTimestampMillis);
            parseFrom.rcsClientProvisioningStatsPullTimestampMillis = sanitizeTimestamp(parseFrom.rcsClientProvisioningStatsPullTimestampMillis);
            parseFrom.rcsAcsProvisioningStatsPullTimestampMillis = sanitizeTimestamp(parseFrom.rcsAcsProvisioningStatsPullTimestampMillis);
            parseFrom.sipDelegateStatsPullTimestampMillis = sanitizeTimestamp(parseFrom.sipDelegateStatsPullTimestampMillis);
            parseFrom.sipTransportFeatureTagStatsPullTimestampMillis = sanitizeTimestamp(parseFrom.sipTransportFeatureTagStatsPullTimestampMillis);
            parseFrom.sipMessageResponsePullTimestampMillis = sanitizeTimestamp(parseFrom.sipMessageResponsePullTimestampMillis);
            parseFrom.sipTransportSessionPullTimestampMillis = sanitizeTimestamp(parseFrom.sipTransportSessionPullTimestampMillis);
            parseFrom.imsDedicatedBearerListenerEventPullTimestampMillis = sanitizeTimestamp(parseFrom.imsDedicatedBearerListenerEventPullTimestampMillis);
            parseFrom.imsDedicatedBearerEventPullTimestampMillis = sanitizeTimestamp(parseFrom.imsDedicatedBearerEventPullTimestampMillis);
            parseFrom.imsRegistrationServiceDescStatsPullTimestampMillis = sanitizeTimestamp(parseFrom.imsRegistrationServiceDescStatsPullTimestampMillis);
            parseFrom.uceEventStatsPullTimestampMillis = sanitizeTimestamp(parseFrom.uceEventStatsPullTimestampMillis);
            parseFrom.presenceNotifyEventPullTimestampMillis = sanitizeTimestamp(parseFrom.presenceNotifyEventPullTimestampMillis);
            parseFrom.gbaEventPullTimestampMillis = sanitizeTimestamp(parseFrom.gbaEventPullTimestampMillis);
            parseFrom.outgoingShortCodeSmsPullTimestampMillis = sanitizeTimestamp(parseFrom.outgoingShortCodeSmsPullTimestampMillis);
            parseFrom.satelliteControllerPullTimestampMillis = sanitizeTimestamp(parseFrom.satelliteControllerPullTimestampMillis);
            parseFrom.satelliteSessionPullTimestampMillis = sanitizeTimestamp(parseFrom.satelliteSessionPullTimestampMillis);
            parseFrom.satelliteIncomingDatagramPullTimestampMillis = sanitizeTimestamp(parseFrom.satelliteIncomingDatagramPullTimestampMillis);
            parseFrom.satelliteOutgoingDatagramPullTimestampMillis = sanitizeTimestamp(parseFrom.satelliteOutgoingDatagramPullTimestampMillis);
            parseFrom.satelliteProvisionPullTimestampMillis = sanitizeTimestamp(parseFrom.satelliteProvisionPullTimestampMillis);
            parseFrom.satelliteSosMessageRecommenderPullTimestampMillis = sanitizeTimestamp(parseFrom.satelliteSosMessageRecommenderPullTimestampMillis);
            parseFrom.dataNetworkValidationPullTimestampMillis = sanitizeTimestamp(parseFrom.dataNetworkValidationPullTimestampMillis);
            parseFrom.carrierRoamingSatelliteSessionPullTimestampMillis = sanitizeTimestamp(parseFrom.carrierRoamingSatelliteSessionPullTimestampMillis);
            parseFrom.carrierRoamingSatelliteControllerStatsPullTimestampMillis = sanitizeTimestamp(parseFrom.carrierRoamingSatelliteControllerStatsPullTimestampMillis);
            parseFrom.satelliteEntitlementPullTimestampMillis = sanitizeTimestamp(parseFrom.satelliteEntitlementPullTimestampMillis);
            parseFrom.satelliteConfigUpdaterPullTimestampMillis = sanitizeTimestamp(parseFrom.satelliteConfigUpdaterPullTimestampMillis);
            parseFrom.satelliteAccessControllerPullTimestampMillis = sanitizeTimestamp(parseFrom.satelliteAccessControllerPullTimestampMillis);
            return parseFrom;
        } catch (NoSuchFileException unused) {
            Rlog.d(TAG, "PersistAtoms file not found");
            return makeNewPersistAtoms();
        } catch (IOException | NullPointerException e) {
            Rlog.e(TAG, "cannot load/parse PersistAtoms", e);
            return makeNewPersistAtoms();
        }
    }

    private synchronized void saveAtomsToFile(int i) {
        this.mHandler.removeCallbacks(this.mSaveRunnable);
        if (i <= 0 || this.mSaveImmediately || !this.mHandler.postDelayed(this.mSaveRunnable, i)) {
            saveAtomsToFileNow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void saveAtomsToFileNow() {
        FileOutputStream openFileOutput;
        try {
            openFileOutput = this.mContext.openFileOutput("persist_atoms.pb", 0);
        } catch (IOException e) {
            Rlog.e(TAG, "cannot save PersistAtoms", e);
        }
        try {
            openFileOutput.write(MessageNano.toByteArray(this.mAtoms));
            openFileOutput.close();
        } catch (Throwable th) {
            if (openFileOutput != null) {
                try {
                    openFileOutput.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Nullable
    private PersistAtomsProto.CellularServiceState find(PersistAtomsProto.CellularServiceState cellularServiceState) {
        for (PersistAtomsProto.CellularServiceState cellularServiceState2 : this.mAtoms.cellularServiceState) {
            if (cellularServiceState2.voiceRat == cellularServiceState.voiceRat && cellularServiceState2.dataRat == cellularServiceState.dataRat && cellularServiceState2.voiceRoamingType == cellularServiceState.voiceRoamingType && cellularServiceState2.dataRoamingType == cellularServiceState.dataRoamingType && cellularServiceState2.isEndc == cellularServiceState.isEndc && cellularServiceState2.simSlotIndex == cellularServiceState.simSlotIndex && cellularServiceState2.isMultiSim == cellularServiceState.isMultiSim && cellularServiceState2.carrierId == cellularServiceState.carrierId && cellularServiceState2.isEmergencyOnly == cellularServiceState.isEmergencyOnly && cellularServiceState2.isInternetPdnUp == cellularServiceState.isInternetPdnUp && cellularServiceState2.foldState == cellularServiceState.foldState && cellularServiceState2.overrideVoiceService == cellularServiceState.overrideVoiceService && cellularServiceState2.isDataEnabled == cellularServiceState.isDataEnabled && cellularServiceState2.isIwlanCrossSim == cellularServiceState.isIwlanCrossSim && cellularServiceState2.isNtn == cellularServiceState.isNtn) {
                return cellularServiceState2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.CellularDataServiceSwitch find(PersistAtomsProto.CellularDataServiceSwitch cellularDataServiceSwitch) {
        for (PersistAtomsProto.CellularDataServiceSwitch cellularDataServiceSwitch2 : this.mAtoms.cellularDataServiceSwitch) {
            if (cellularDataServiceSwitch2.ratFrom == cellularDataServiceSwitch.ratFrom && cellularDataServiceSwitch2.ratTo == cellularDataServiceSwitch.ratTo && cellularDataServiceSwitch2.simSlotIndex == cellularDataServiceSwitch.simSlotIndex && cellularDataServiceSwitch2.isMultiSim == cellularDataServiceSwitch.isMultiSim && cellularDataServiceSwitch2.carrierId == cellularDataServiceSwitch.carrierId) {
                return cellularDataServiceSwitch2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.CarrierIdMismatch find(PersistAtomsProto.CarrierIdMismatch carrierIdMismatch) {
        for (PersistAtomsProto.CarrierIdMismatch carrierIdMismatch2 : this.mAtoms.carrierIdMismatch) {
            if (carrierIdMismatch2.mccMnc.equals(carrierIdMismatch.mccMnc) && carrierIdMismatch2.gid1.equals(carrierIdMismatch.gid1) && carrierIdMismatch2.spn.equals(carrierIdMismatch.spn) && carrierIdMismatch2.pnn.equals(carrierIdMismatch.pnn)) {
                return carrierIdMismatch2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.ImsRegistrationStats find(PersistAtomsProto.ImsRegistrationStats imsRegistrationStats) {
        for (PersistAtomsProto.ImsRegistrationStats imsRegistrationStats2 : this.mAtoms.imsRegistrationStats) {
            if (imsRegistrationStats2.carrierId == imsRegistrationStats.carrierId && imsRegistrationStats2.simSlotIndex == imsRegistrationStats.simSlotIndex && imsRegistrationStats2.rat == imsRegistrationStats.rat && imsRegistrationStats2.isIwlanCrossSim == imsRegistrationStats.isIwlanCrossSim) {
                return imsRegistrationStats2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.ImsRegistrationTermination find(PersistAtomsProto.ImsRegistrationTermination imsRegistrationTermination) {
        for (PersistAtomsProto.ImsRegistrationTermination imsRegistrationTermination2 : this.mAtoms.imsRegistrationTermination) {
            if (imsRegistrationTermination2.carrierId == imsRegistrationTermination.carrierId && imsRegistrationTermination2.isMultiSim == imsRegistrationTermination.isMultiSim && imsRegistrationTermination2.ratAtEnd == imsRegistrationTermination.ratAtEnd && imsRegistrationTermination2.isIwlanCrossSim == imsRegistrationTermination.isIwlanCrossSim && imsRegistrationTermination2.setupFailed == imsRegistrationTermination.setupFailed && imsRegistrationTermination2.reasonCode == imsRegistrationTermination.reasonCode && imsRegistrationTermination2.extraCode == imsRegistrationTermination.extraCode && imsRegistrationTermination2.extraMessage.equals(imsRegistrationTermination.extraMessage)) {
                return imsRegistrationTermination2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.NetworkRequestsV2 find(PersistAtomsProto.NetworkRequestsV2 networkRequestsV2) {
        for (PersistAtomsProto.NetworkRequestsV2 networkRequestsV22 : this.mAtoms.networkRequestsV2) {
            if (networkRequestsV22.carrierId == networkRequestsV2.carrierId && networkRequestsV22.capability == networkRequestsV2.capability) {
                return networkRequestsV22;
            }
        }
        return null;
    }

    private int findIndex(PersistAtomsProto.DataCallSession dataCallSession) {
        int i = 0;
        while (true) {
            PersistAtomsProto.DataCallSession[] dataCallSessionArr = this.mAtoms.dataCallSession;
            if (i >= dataCallSessionArr.length) {
                return -1;
            }
            if (dataCallSessionArr[i].dimension == dataCallSession.dimension) {
                return i;
            }
            i++;
        }
    }

    @Nullable
    private PersistAtomsProto.ImsDedicatedBearerListenerEvent find(PersistAtomsProto.ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent) {
        for (PersistAtomsProto.ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent2 : this.mAtoms.imsDedicatedBearerListenerEvent) {
            if (imsDedicatedBearerListenerEvent2.carrierId == imsDedicatedBearerListenerEvent.carrierId && imsDedicatedBearerListenerEvent2.slotId == imsDedicatedBearerListenerEvent.slotId && imsDedicatedBearerListenerEvent2.ratAtEnd == imsDedicatedBearerListenerEvent.ratAtEnd && imsDedicatedBearerListenerEvent2.qci == imsDedicatedBearerListenerEvent.qci && imsDedicatedBearerListenerEvent2.dedicatedBearerEstablished == imsDedicatedBearerListenerEvent.dedicatedBearerEstablished) {
                return imsDedicatedBearerListenerEvent2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.ImsDedicatedBearerEvent find(PersistAtomsProto.ImsDedicatedBearerEvent imsDedicatedBearerEvent) {
        for (PersistAtomsProto.ImsDedicatedBearerEvent imsDedicatedBearerEvent2 : this.mAtoms.imsDedicatedBearerEvent) {
            if (imsDedicatedBearerEvent2.carrierId == imsDedicatedBearerEvent.carrierId && imsDedicatedBearerEvent2.slotId == imsDedicatedBearerEvent.slotId && imsDedicatedBearerEvent2.ratAtEnd == imsDedicatedBearerEvent.ratAtEnd && imsDedicatedBearerEvent2.qci == imsDedicatedBearerEvent.qci && imsDedicatedBearerEvent2.bearerState == imsDedicatedBearerEvent.bearerState && imsDedicatedBearerEvent2.localConnectionInfoReceived == imsDedicatedBearerEvent.localConnectionInfoReceived && imsDedicatedBearerEvent2.remoteConnectionInfoReceived == imsDedicatedBearerEvent.remoteConnectionInfoReceived && imsDedicatedBearerEvent2.hasListeners == imsDedicatedBearerEvent.hasListeners) {
                return imsDedicatedBearerEvent2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.ImsRegistrationFeatureTagStats find(PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats) {
        for (PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats2 : this.mAtoms.imsRegistrationFeatureTagStats) {
            if (imsRegistrationFeatureTagStats2.carrierId == imsRegistrationFeatureTagStats.carrierId && imsRegistrationFeatureTagStats2.slotId == imsRegistrationFeatureTagStats.slotId && imsRegistrationFeatureTagStats2.featureTagName == imsRegistrationFeatureTagStats.featureTagName && imsRegistrationFeatureTagStats2.registrationTech == imsRegistrationFeatureTagStats.registrationTech) {
                return imsRegistrationFeatureTagStats2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.RcsClientProvisioningStats find(PersistAtomsProto.RcsClientProvisioningStats rcsClientProvisioningStats) {
        for (PersistAtomsProto.RcsClientProvisioningStats rcsClientProvisioningStats2 : this.mAtoms.rcsClientProvisioningStats) {
            if (rcsClientProvisioningStats2.carrierId == rcsClientProvisioningStats.carrierId && rcsClientProvisioningStats2.slotId == rcsClientProvisioningStats.slotId && rcsClientProvisioningStats2.event == rcsClientProvisioningStats.event) {
                return rcsClientProvisioningStats2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.RcsAcsProvisioningStats find(PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats) {
        for (PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats2 : this.mAtoms.rcsAcsProvisioningStats) {
            if (rcsAcsProvisioningStats2.carrierId == rcsAcsProvisioningStats.carrierId && rcsAcsProvisioningStats2.slotId == rcsAcsProvisioningStats.slotId && rcsAcsProvisioningStats2.responseCode == rcsAcsProvisioningStats.responseCode && rcsAcsProvisioningStats2.responseType == rcsAcsProvisioningStats.responseType && rcsAcsProvisioningStats2.isSingleRegistrationEnabled == rcsAcsProvisioningStats.isSingleRegistrationEnabled) {
                return rcsAcsProvisioningStats2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.SipMessageResponse find(PersistAtomsProto.SipMessageResponse sipMessageResponse) {
        for (PersistAtomsProto.SipMessageResponse sipMessageResponse2 : this.mAtoms.sipMessageResponse) {
            if (sipMessageResponse2.carrierId == sipMessageResponse.carrierId && sipMessageResponse2.slotId == sipMessageResponse.slotId && sipMessageResponse2.sipMessageMethod == sipMessageResponse.sipMessageMethod && sipMessageResponse2.sipMessageResponse == sipMessageResponse.sipMessageResponse && sipMessageResponse2.sipMessageDirection == sipMessageResponse.sipMessageDirection && sipMessageResponse2.messageError == sipMessageResponse.messageError) {
                return sipMessageResponse2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.SipTransportSession find(PersistAtomsProto.SipTransportSession sipTransportSession) {
        for (PersistAtomsProto.SipTransportSession sipTransportSession2 : this.mAtoms.sipTransportSession) {
            if (sipTransportSession2.carrierId == sipTransportSession.carrierId && sipTransportSession2.slotId == sipTransportSession.slotId && sipTransportSession2.sessionMethod == sipTransportSession.sessionMethod && sipTransportSession2.sipMessageDirection == sipTransportSession.sipMessageDirection && sipTransportSession2.sipResponse == sipTransportSession.sipResponse) {
                return sipTransportSession2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.ImsRegistrationServiceDescStats find(PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats) {
        for (PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats2 : this.mAtoms.imsRegistrationServiceDescStats) {
            if (imsRegistrationServiceDescStats2.carrierId == imsRegistrationServiceDescStats.carrierId && imsRegistrationServiceDescStats2.slotId == imsRegistrationServiceDescStats.slotId && imsRegistrationServiceDescStats2.serviceIdName == imsRegistrationServiceDescStats.serviceIdName && imsRegistrationServiceDescStats2.serviceIdVersion == imsRegistrationServiceDescStats.serviceIdVersion && imsRegistrationServiceDescStats2.registrationTech == imsRegistrationServiceDescStats.registrationTech) {
                return imsRegistrationServiceDescStats2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.UceEventStats find(PersistAtomsProto.UceEventStats uceEventStats) {
        for (PersistAtomsProto.UceEventStats uceEventStats2 : this.mAtoms.uceEventStats) {
            if (uceEventStats2.carrierId == uceEventStats.carrierId && uceEventStats2.slotId == uceEventStats.slotId && uceEventStats2.type == uceEventStats.type && uceEventStats2.successful == uceEventStats.successful && uceEventStats2.commandCode == uceEventStats.commandCode && uceEventStats2.networkResponse == uceEventStats.networkResponse) {
                return uceEventStats2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.PresenceNotifyEvent find(PersistAtomsProto.PresenceNotifyEvent presenceNotifyEvent) {
        for (PersistAtomsProto.PresenceNotifyEvent presenceNotifyEvent2 : this.mAtoms.presenceNotifyEvent) {
            if (presenceNotifyEvent2.carrierId == presenceNotifyEvent.carrierId && presenceNotifyEvent2.slotId == presenceNotifyEvent.slotId && presenceNotifyEvent2.reason == presenceNotifyEvent.reason && presenceNotifyEvent2.contentBodyReceived == presenceNotifyEvent.contentBodyReceived) {
                return presenceNotifyEvent2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.GbaEvent find(PersistAtomsProto.GbaEvent gbaEvent) {
        for (PersistAtomsProto.GbaEvent gbaEvent2 : this.mAtoms.gbaEvent) {
            if (gbaEvent2.carrierId == gbaEvent.carrierId && gbaEvent2.slotId == gbaEvent.slotId && gbaEvent2.successful == gbaEvent.successful && gbaEvent2.failedReason == gbaEvent.failedReason) {
                return gbaEvent2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.SipTransportFeatureTagStats find(PersistAtomsProto.SipTransportFeatureTagStats sipTransportFeatureTagStats) {
        for (PersistAtomsProto.SipTransportFeatureTagStats sipTransportFeatureTagStats2 : this.mAtoms.sipTransportFeatureTagStats) {
            if (sipTransportFeatureTagStats2.carrierId == sipTransportFeatureTagStats.carrierId && sipTransportFeatureTagStats2.slotId == sipTransportFeatureTagStats.slotId && sipTransportFeatureTagStats2.featureTagName == sipTransportFeatureTagStats.featureTagName && sipTransportFeatureTagStats2.sipTransportDeregisteredReason == sipTransportFeatureTagStats.sipTransportDeregisteredReason && sipTransportFeatureTagStats2.sipTransportDeniedReason == sipTransportFeatureTagStats.sipTransportDeniedReason) {
                return sipTransportFeatureTagStats2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.UnmeteredNetworks findUnmeteredNetworks(int i) {
        for (PersistAtomsProto.UnmeteredNetworks unmeteredNetworks : this.mAtoms.unmeteredNetworks) {
            if (unmeteredNetworks.phoneId == i) {
                return unmeteredNetworks;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.OutgoingShortCodeSms find(PersistAtomsProto.OutgoingShortCodeSms outgoingShortCodeSms) {
        for (PersistAtomsProto.OutgoingShortCodeSms outgoingShortCodeSms2 : this.mAtoms.outgoingShortCodeSms) {
            if (outgoingShortCodeSms2.category == outgoingShortCodeSms.category && outgoingShortCodeSms2.xmlVersion == outgoingShortCodeSms.xmlVersion) {
                return outgoingShortCodeSms2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.SatelliteSession find(PersistAtomsProto.SatelliteSession satelliteSession) {
        for (PersistAtomsProto.SatelliteSession satelliteSession2 : this.mAtoms.satelliteSession) {
            if (satelliteSession2.satelliteServiceInitializationResult == satelliteSession.satelliteServiceInitializationResult && satelliteSession2.satelliteTechnology == satelliteSession.satelliteTechnology && satelliteSession2.satelliteServiceTerminationResult == satelliteSession.satelliteServiceTerminationResult && satelliteSession2.initializationProcessingTimeMillis == satelliteSession.initializationProcessingTimeMillis && satelliteSession2.terminationProcessingTimeMillis == satelliteSession.terminationProcessingTimeMillis && satelliteSession2.sessionDurationSeconds == satelliteSession.sessionDurationSeconds && satelliteSession2.countOfOutgoingDatagramSuccess == satelliteSession.countOfOutgoingDatagramSuccess && satelliteSession2.countOfOutgoingDatagramFailed == satelliteSession.countOfOutgoingDatagramFailed && satelliteSession2.countOfIncomingDatagramSuccess == satelliteSession.countOfIncomingDatagramSuccess && satelliteSession2.countOfIncomingDatagramFailed == satelliteSession.countOfIncomingDatagramFailed && satelliteSession2.isDemoMode == satelliteSession.isDemoMode && satelliteSession2.maxNtnSignalStrengthLevel == satelliteSession.maxNtnSignalStrengthLevel) {
                return satelliteSession2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.SatelliteSosMessageRecommender find(PersistAtomsProto.SatelliteSosMessageRecommender satelliteSosMessageRecommender) {
        for (PersistAtomsProto.SatelliteSosMessageRecommender satelliteSosMessageRecommender2 : this.mAtoms.satelliteSosMessageRecommender) {
            if (satelliteSosMessageRecommender2.isDisplaySosMessageSent == satelliteSosMessageRecommender.isDisplaySosMessageSent && satelliteSosMessageRecommender2.countOfTimerStarted == satelliteSosMessageRecommender.countOfTimerStarted && satelliteSosMessageRecommender2.isImsRegistered == satelliteSosMessageRecommender.isImsRegistered && satelliteSosMessageRecommender2.cellularServiceState == satelliteSosMessageRecommender.cellularServiceState && satelliteSosMessageRecommender2.isMultiSim == satelliteSosMessageRecommender.isMultiSim && satelliteSosMessageRecommender2.recommendingHandoverType == satelliteSosMessageRecommender.recommendingHandoverType) {
                return satelliteSosMessageRecommender2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.DataNetworkValidation find(PersistAtomsProto.DataNetworkValidation dataNetworkValidation) {
        for (PersistAtomsProto.DataNetworkValidation dataNetworkValidation2 : this.mAtoms.dataNetworkValidation) {
            if (dataNetworkValidation2.networkType == dataNetworkValidation.networkType && dataNetworkValidation2.apnTypeBitmask == dataNetworkValidation.apnTypeBitmask && dataNetworkValidation2.signalStrength == dataNetworkValidation.signalStrength && dataNetworkValidation2.validationResult == dataNetworkValidation.validationResult && dataNetworkValidation2.handoverAttempted == dataNetworkValidation.handoverAttempted) {
                return dataNetworkValidation2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.SatelliteEntitlement find(PersistAtomsProto.SatelliteEntitlement satelliteEntitlement) {
        for (PersistAtomsProto.SatelliteEntitlement satelliteEntitlement2 : this.mAtoms.satelliteEntitlement) {
            if (satelliteEntitlement2.carrierId == satelliteEntitlement.carrierId && satelliteEntitlement2.result == satelliteEntitlement.result && satelliteEntitlement2.entitlementStatus == satelliteEntitlement.entitlementStatus && satelliteEntitlement2.isRetry == satelliteEntitlement.isRetry) {
                return satelliteEntitlement2;
            }
        }
        return null;
    }

    @Nullable
    private PersistAtomsProto.SatelliteConfigUpdater find(PersistAtomsProto.SatelliteConfigUpdater satelliteConfigUpdater) {
        for (PersistAtomsProto.SatelliteConfigUpdater satelliteConfigUpdater2 : this.mAtoms.satelliteConfigUpdater) {
            if (satelliteConfigUpdater2.configVersion == satelliteConfigUpdater.configVersion && satelliteConfigUpdater2.oemConfigResult == satelliteConfigUpdater.oemConfigResult && satelliteConfigUpdater2.carrierConfigResult == satelliteConfigUpdater.carrierConfigResult) {
                return satelliteConfigUpdater2;
            }
        }
        return null;
    }

    private static <T> T[] insertAtRandomPlace(T[] tArr, T t, int i) {
        int length = tArr.length;
        int i2 = length + 1;
        boolean z = i2 > i;
        if (!z) {
            i = i2;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i);
        if (i2 == 1) {
            tArr2[0] = t;
        } else if (z) {
            if ((t instanceof PersistAtomsProto.OutgoingSms) || (t instanceof PersistAtomsProto.IncomingSms)) {
                mergeSmsOrEvictInFullStorage(tArr2, t);
            } else {
                tArr2[findItemToEvict(tArr)] = t;
            }
        } else {
            int nextInt = sRandom.nextInt(i2);
            tArr2[length] = tArr2[nextInt];
            tArr2[nextInt] = t;
        }
        return tArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void mergeSmsOrEvictInFullStorage(T[] tArr, T t) {
        new SparseIntArray();
        int i = -1;
        int i2 = KeepaliveStatus.INVALID_HANDLE;
        for (int i3 = 0; i3 < tArr.length; i3++) {
            if (areSmsMergeable(tArr[i3], t)) {
                tArr[i3] = mergeSms(tArr[i3], t);
                return;
            }
            int smsCount = getSmsCount(tArr[i3]);
            if (smsCount < i2) {
                i = i3;
                i2 = smsCount;
            }
        }
        tArr[i] = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> int getSmsHashCode(T t) {
        return t instanceof PersistAtomsProto.OutgoingSms ? ((PersistAtomsProto.OutgoingSms) t).hashCode : ((PersistAtomsProto.IncomingSms) t).hashCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> int getSmsCount(T t) {
        return t instanceof PersistAtomsProto.OutgoingSms ? ((PersistAtomsProto.OutgoingSms) t).count : ((PersistAtomsProto.IncomingSms) t).count;
    }

    private static <T> boolean areSmsMergeable(T t, T t2) {
        return getSmsHashCode(t) == getSmsHashCode(t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T mergeSms(T t, T t2) {
        if (t instanceof PersistAtomsProto.OutgoingSms) {
            PersistAtomsProto.OutgoingSms outgoingSms = (PersistAtomsProto.OutgoingSms) t;
            PersistAtomsProto.OutgoingSms outgoingSms2 = (PersistAtomsProto.OutgoingSms) t2;
            long j = outgoingSms.intervalMillis;
            int i = outgoingSms.count;
            long j2 = outgoingSms2.intervalMillis;
            int i2 = outgoingSms2.count;
            outgoingSms.intervalMillis = ((j * i) + (j2 * i2)) / (i + i2);
            outgoingSms.count = i + i2;
        } else if (t instanceof PersistAtomsProto.IncomingSms) {
            ((PersistAtomsProto.IncomingSms) t).count += ((PersistAtomsProto.IncomingSms) t2).count;
        }
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> int findItemToEvict(T[] tArr) {
        if (tArr instanceof PersistAtomsProto.CellularServiceState[]) {
            final PersistAtomsProto.CellularServiceState[] cellularServiceStateArr = (PersistAtomsProto.CellularServiceState[]) tArr;
            return IntStream.range(0, cellularServiceStateArr.length).reduce(new IntBinaryOperator() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda5
                @Override // java.util.function.IntBinaryOperator
                public final int applyAsInt(int i, int i2) {
                    int lambda$findItemToEvict$5;
                    lambda$findItemToEvict$5 = PersistAtomsStorage.lambda$findItemToEvict$5(cellularServiceStateArr, i, i2);
                    return lambda$findItemToEvict$5;
                }
            }).getAsInt();
        }
        if (tArr instanceof PersistAtomsProto.CellularDataServiceSwitch[]) {
            final PersistAtomsProto.CellularDataServiceSwitch[] cellularDataServiceSwitchArr = (PersistAtomsProto.CellularDataServiceSwitch[]) tArr;
            return IntStream.range(0, cellularDataServiceSwitchArr.length).reduce(new IntBinaryOperator() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda6
                @Override // java.util.function.IntBinaryOperator
                public final int applyAsInt(int i, int i2) {
                    int lambda$findItemToEvict$6;
                    lambda$findItemToEvict$6 = PersistAtomsStorage.lambda$findItemToEvict$6(cellularDataServiceSwitchArr, i, i2);
                    return lambda$findItemToEvict$6;
                }
            }).getAsInt();
        }
        if (tArr instanceof PersistAtomsProto.ImsRegistrationStats[]) {
            final PersistAtomsProto.ImsRegistrationStats[] imsRegistrationStatsArr = (PersistAtomsProto.ImsRegistrationStats[]) tArr;
            return IntStream.range(0, imsRegistrationStatsArr.length).reduce(new IntBinaryOperator() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda7
                @Override // java.util.function.IntBinaryOperator
                public final int applyAsInt(int i, int i2) {
                    int lambda$findItemToEvict$7;
                    lambda$findItemToEvict$7 = PersistAtomsStorage.lambda$findItemToEvict$7(imsRegistrationStatsArr, i, i2);
                    return lambda$findItemToEvict$7;
                }
            }).getAsInt();
        }
        if (tArr instanceof PersistAtomsProto.ImsRegistrationTermination[]) {
            final PersistAtomsProto.ImsRegistrationTermination[] imsRegistrationTerminationArr = (PersistAtomsProto.ImsRegistrationTermination[]) tArr;
            return IntStream.range(0, imsRegistrationTerminationArr.length).reduce(new IntBinaryOperator() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda8
                @Override // java.util.function.IntBinaryOperator
                public final int applyAsInt(int i, int i2) {
                    int lambda$findItemToEvict$8;
                    lambda$findItemToEvict$8 = PersistAtomsStorage.lambda$findItemToEvict$8(imsRegistrationTerminationArr, i, i2);
                    return lambda$findItemToEvict$8;
                }
            }).getAsInt();
        }
        if (tArr instanceof PersistAtomsProto.VoiceCallSession[]) {
            final PersistAtomsProto.VoiceCallSession[] voiceCallSessionArr = (PersistAtomsProto.VoiceCallSession[]) tArr;
            int[] array = IntStream.range(0, voiceCallSessionArr.length).filter(new IntPredicate() { // from class: com.android.internal.telephony.metrics.PersistAtomsStorage$$ExternalSyntheticLambda9
                @Override // java.util.function.IntPredicate
                public final boolean test(int i) {
                    boolean lambda$findItemToEvict$9;
                    lambda$findItemToEvict$9 = PersistAtomsStorage.lambda$findItemToEvict$9(voiceCallSessionArr, i);
                    return lambda$findItemToEvict$9;
                }
            }).toArray();
            if (array.length > 0) {
                return array[sRandom.nextInt(array.length)];
            }
        }
        return sRandom.nextInt(tArr.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$findItemToEvict$5(PersistAtomsProto.CellularServiceState[] cellularServiceStateArr, int i, int i2) {
        return cellularServiceStateArr[i].lastUsedMillis < cellularServiceStateArr[i2].lastUsedMillis ? i : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$findItemToEvict$6(PersistAtomsProto.CellularDataServiceSwitch[] cellularDataServiceSwitchArr, int i, int i2) {
        return cellularDataServiceSwitchArr[i].lastUsedMillis < cellularDataServiceSwitchArr[i2].lastUsedMillis ? i : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$findItemToEvict$7(PersistAtomsProto.ImsRegistrationStats[] imsRegistrationStatsArr, int i, int i2) {
        return imsRegistrationStatsArr[i].lastUsedMillis < imsRegistrationStatsArr[i2].lastUsedMillis ? i : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$findItemToEvict$8(PersistAtomsProto.ImsRegistrationTermination[] imsRegistrationTerminationArr, int i, int i2) {
        return imsRegistrationTerminationArr[i].lastUsedMillis < imsRegistrationTerminationArr[i2].lastUsedMillis ? i : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$findItemToEvict$9(PersistAtomsProto.VoiceCallSession[] voiceCallSessionArr, int i) {
        return !voiceCallSessionArr[i].isEmergency;
    }

    private <T> T[] sanitizeAtoms(T[] tArr, Class<T> cls) {
        return (T[]) ArrayUtils.emptyIfNull(tArr, cls);
    }

    private <T> T[] sanitizeAtoms(T[] tArr, Class<T> cls, int i) {
        T[] tArr2 = (T[]) sanitizeAtoms(tArr, cls);
        return tArr2.length > i ? (T[]) Arrays.copyOf(tArr2, i) : tArr2;
    }

    private long sanitizeTimestamp(long j) {
        return j <= 0 ? getWallTimeMillis() : j;
    }

    private PersistAtomsProto.ImsRegistrationStats[] normalizeData(PersistAtomsProto.ImsRegistrationStats[] imsRegistrationStatsArr, long j) {
        for (int i = 0; i < imsRegistrationStatsArr.length; i++) {
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats = imsRegistrationStatsArr[i];
            imsRegistrationStats.registeredMillis = normalizeDurationTo24H(imsRegistrationStats.registeredMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats2 = imsRegistrationStatsArr[i];
            imsRegistrationStats2.voiceCapableMillis = normalizeDurationTo24H(imsRegistrationStats2.voiceCapableMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats3 = imsRegistrationStatsArr[i];
            imsRegistrationStats3.voiceAvailableMillis = normalizeDurationTo24H(imsRegistrationStats3.voiceAvailableMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats4 = imsRegistrationStatsArr[i];
            imsRegistrationStats4.smsCapableMillis = normalizeDurationTo24H(imsRegistrationStats4.smsCapableMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats5 = imsRegistrationStatsArr[i];
            imsRegistrationStats5.smsAvailableMillis = normalizeDurationTo24H(imsRegistrationStats5.smsAvailableMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats6 = imsRegistrationStatsArr[i];
            imsRegistrationStats6.videoCapableMillis = normalizeDurationTo24H(imsRegistrationStats6.videoCapableMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats7 = imsRegistrationStatsArr[i];
            imsRegistrationStats7.videoAvailableMillis = normalizeDurationTo24H(imsRegistrationStats7.videoAvailableMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats8 = imsRegistrationStatsArr[i];
            imsRegistrationStats8.utCapableMillis = normalizeDurationTo24H(imsRegistrationStats8.utCapableMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats9 = imsRegistrationStatsArr[i];
            imsRegistrationStats9.utAvailableMillis = normalizeDurationTo24H(imsRegistrationStats9.utAvailableMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats10 = imsRegistrationStatsArr[i];
            imsRegistrationStats10.registeringMillis = normalizeDurationTo24H(imsRegistrationStats10.registeringMillis, j);
            PersistAtomsProto.ImsRegistrationStats imsRegistrationStats11 = imsRegistrationStatsArr[i];
            imsRegistrationStats11.unregisteredMillis = normalizeDurationTo24H(imsRegistrationStats11.unregisteredMillis, j);
        }
        return imsRegistrationStatsArr;
    }

    private long normalizeDurationTo24H(long j, long j2) {
        return (((j / 1000) * 86400) / (j2 < 1000 ? 1L : j2 / 1000)) * 1000;
    }

    private PersistAtomsProto.PersistAtoms makeNewPersistAtoms() {
        PersistAtomsProto.PersistAtoms persistAtoms = new PersistAtomsProto.PersistAtoms();
        long wallTimeMillis = getWallTimeMillis();
        persistAtoms.buildFingerprint = Build.FINGERPRINT;
        persistAtoms.voiceCallRatUsagePullTimestampMillis = wallTimeMillis;
        persistAtoms.voiceCallSessionPullTimestampMillis = wallTimeMillis;
        persistAtoms.incomingSmsPullTimestampMillis = wallTimeMillis;
        persistAtoms.outgoingSmsPullTimestampMillis = wallTimeMillis;
        persistAtoms.carrierIdTableVersion = -1;
        persistAtoms.dataCallSessionPullTimestampMillis = wallTimeMillis;
        persistAtoms.cellularServiceStatePullTimestampMillis = wallTimeMillis;
        persistAtoms.cellularDataServiceSwitchPullTimestampMillis = wallTimeMillis;
        persistAtoms.imsRegistrationStatsPullTimestampMillis = wallTimeMillis;
        persistAtoms.imsRegistrationTerminationPullTimestampMillis = wallTimeMillis;
        persistAtoms.networkRequestsPullTimestampMillis = wallTimeMillis;
        persistAtoms.networkRequestsV2PullTimestampMillis = wallTimeMillis;
        persistAtoms.imsRegistrationFeatureTagStatsPullTimestampMillis = wallTimeMillis;
        persistAtoms.rcsClientProvisioningStatsPullTimestampMillis = wallTimeMillis;
        persistAtoms.rcsAcsProvisioningStatsPullTimestampMillis = wallTimeMillis;
        persistAtoms.sipDelegateStatsPullTimestampMillis = wallTimeMillis;
        persistAtoms.sipTransportFeatureTagStatsPullTimestampMillis = wallTimeMillis;
        persistAtoms.sipMessageResponsePullTimestampMillis = wallTimeMillis;
        persistAtoms.sipTransportSessionPullTimestampMillis = wallTimeMillis;
        persistAtoms.imsDedicatedBearerListenerEventPullTimestampMillis = wallTimeMillis;
        persistAtoms.imsDedicatedBearerEventPullTimestampMillis = wallTimeMillis;
        persistAtoms.imsRegistrationServiceDescStatsPullTimestampMillis = wallTimeMillis;
        persistAtoms.uceEventStatsPullTimestampMillis = wallTimeMillis;
        persistAtoms.presenceNotifyEventPullTimestampMillis = wallTimeMillis;
        persistAtoms.gbaEventPullTimestampMillis = wallTimeMillis;
        persistAtoms.outgoingShortCodeSmsPullTimestampMillis = wallTimeMillis;
        persistAtoms.satelliteControllerPullTimestampMillis = wallTimeMillis;
        persistAtoms.satelliteSessionPullTimestampMillis = wallTimeMillis;
        persistAtoms.satelliteIncomingDatagramPullTimestampMillis = wallTimeMillis;
        persistAtoms.satelliteOutgoingDatagramPullTimestampMillis = wallTimeMillis;
        persistAtoms.satelliteProvisionPullTimestampMillis = wallTimeMillis;
        persistAtoms.satelliteSosMessageRecommenderPullTimestampMillis = wallTimeMillis;
        persistAtoms.dataNetworkValidationPullTimestampMillis = wallTimeMillis;
        persistAtoms.carrierRoamingSatelliteSessionPullTimestampMillis = wallTimeMillis;
        persistAtoms.carrierRoamingSatelliteControllerStatsPullTimestampMillis = wallTimeMillis;
        persistAtoms.satelliteEntitlementPullTimestampMillis = wallTimeMillis;
        persistAtoms.satelliteConfigUpdaterPullTimestampMillis = wallTimeMillis;
        persistAtoms.satelliteAccessControllerPullTimestampMillis = wallTimeMillis;
        Rlog.d(TAG, "created new PersistAtoms");
        return persistAtoms;
    }

    @VisibleForTesting
    protected long getWallTimeMillis() {
        return System.currentTimeMillis();
    }
}
