package com.android.internal.telephony.nano;

import android.telephony.gsm.SmsMessage;
import com.android.internal.telephony.CallFailCause;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.RadioNVItems;
import com.android.internal.telephony.cat.BerTlv;
import com.android.internal.telephony.imsphone.ImsRttTextHandler;
import com.android.internal.telephony.nano.TelephonyProto;
import com.android.internal.telephony.protobuf.nano.CodedInputByteBufferNano;
import com.android.internal.telephony.protobuf.nano.CodedOutputByteBufferNano;
import com.android.internal.telephony.protobuf.nano.ExtendableMessageNano;
import com.android.internal.telephony.protobuf.nano.InternalNano;
import com.android.internal.telephony.protobuf.nano.InvalidProtocolBufferNanoException;
import com.android.internal.telephony.protobuf.nano.MessageNano;
import com.android.internal.telephony.protobuf.nano.WireFormatNano;
import com.android.internal.telephony.util.DnsPacket;
import com.android.internal.telephony.util.NetworkStackConstants;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface PersistAtomsProto {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class PersistAtoms extends ExtendableMessageNano<PersistAtoms> {
        private static volatile PersistAtoms[] _emptyArray;
        public int autoDataSwitchToggleCount;
        public String buildFingerprint;
        public CarrierIdMismatch[] carrierIdMismatch;
        public int carrierIdTableVersion;
        public CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStats;
        public long carrierRoamingSatelliteControllerStatsPullTimestampMillis;
        public CarrierRoamingSatelliteSession[] carrierRoamingSatelliteSession;
        public long carrierRoamingSatelliteSessionPullTimestampMillis;
        public CellularDataServiceSwitch[] cellularDataServiceSwitch;
        public long cellularDataServiceSwitchPullTimestampMillis;
        public CellularServiceState[] cellularServiceState;
        public long cellularServiceStatePullTimestampMillis;
        public DataCallSession[] dataCallSession;
        public long dataCallSessionPullTimestampMillis;
        public DataNetworkValidation[] dataNetworkValidation;
        public long dataNetworkValidationPullTimestampMillis;
        public long emergencyNumberPullTimestampMillis;
        public EmergencyNumbersInfo[] emergencyNumbersInfo;
        public GbaEvent[] gbaEvent;
        public long gbaEventPullTimestampMillis;
        public ImsDedicatedBearerEvent[] imsDedicatedBearerEvent;
        public long imsDedicatedBearerEventPullTimestampMillis;
        public ImsDedicatedBearerListenerEvent[] imsDedicatedBearerListenerEvent;
        public long imsDedicatedBearerListenerEventPullTimestampMillis;
        public ImsRegistrationFeatureTagStats[] imsRegistrationFeatureTagStats;
        public long imsRegistrationFeatureTagStatsPullTimestampMillis;
        public ImsRegistrationServiceDescStats[] imsRegistrationServiceDescStats;
        public long imsRegistrationServiceDescStatsPullTimestampMillis;
        public ImsRegistrationStats[] imsRegistrationStats;
        public long imsRegistrationStatsPullTimestampMillis;
        public ImsRegistrationTermination[] imsRegistrationTermination;
        public long imsRegistrationTerminationPullTimestampMillis;
        public IncomingSms[] incomingSms;
        public long incomingSmsPullTimestampMillis;
        public NetworkRequests[] networkRequests;
        public long networkRequestsPullTimestampMillis;
        public NetworkRequestsV2[] networkRequestsV2;
        public long networkRequestsV2PullTimestampMillis;
        public OutgoingShortCodeSms[] outgoingShortCodeSms;
        public long outgoingShortCodeSmsPullTimestampMillis;
        public OutgoingSms[] outgoingSms;
        public long outgoingSmsPullTimestampMillis;
        public PresenceNotifyEvent[] presenceNotifyEvent;
        public long presenceNotifyEventPullTimestampMillis;
        public RcsAcsProvisioningStats[] rcsAcsProvisioningStats;
        public long rcsAcsProvisioningStatsPullTimestampMillis;
        public RcsClientProvisioningStats[] rcsClientProvisioningStats;
        public long rcsClientProvisioningStatsPullTimestampMillis;
        public SatelliteAccessController[] satelliteAccessController;
        public long satelliteAccessControllerPullTimestampMillis;
        public SatelliteConfigUpdater[] satelliteConfigUpdater;
        public long satelliteConfigUpdaterPullTimestampMillis;
        public SatelliteController[] satelliteController;
        public long satelliteControllerPullTimestampMillis;
        public SatelliteEntitlement[] satelliteEntitlement;
        public long satelliteEntitlementPullTimestampMillis;
        public SatelliteIncomingDatagram[] satelliteIncomingDatagram;
        public long satelliteIncomingDatagramPullTimestampMillis;
        public SatelliteOutgoingDatagram[] satelliteOutgoingDatagram;
        public long satelliteOutgoingDatagramPullTimestampMillis;
        public SatelliteProvision[] satelliteProvision;
        public long satelliteProvisionPullTimestampMillis;
        public SatelliteSession[] satelliteSession;
        public long satelliteSessionPullTimestampMillis;
        public SatelliteSosMessageRecommender[] satelliteSosMessageRecommender;
        public long satelliteSosMessageRecommenderPullTimestampMillis;
        public SipDelegateStats[] sipDelegateStats;
        public long sipDelegateStatsPullTimestampMillis;
        public SipMessageResponse[] sipMessageResponse;
        public long sipMessageResponsePullTimestampMillis;
        public SipTransportFeatureTagStats[] sipTransportFeatureTagStats;
        public long sipTransportFeatureTagStatsPullTimestampMillis;
        public SipTransportSession[] sipTransportSession;
        public long sipTransportSessionPullTimestampMillis;
        public UceEventStats[] uceEventStats;
        public long uceEventStatsPullTimestampMillis;
        public UnmeteredNetworks[] unmeteredNetworks;
        public VoiceCallRatUsage[] voiceCallRatUsage;
        public long voiceCallRatUsagePullTimestampMillis;
        public VoiceCallSession[] voiceCallSession;
        public long voiceCallSessionPullTimestampMillis;

        public static PersistAtoms[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new PersistAtoms[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public PersistAtoms() {
            clear();
        }

        public PersistAtoms clear() {
            this.voiceCallRatUsage = VoiceCallRatUsage.emptyArray();
            this.voiceCallRatUsagePullTimestampMillis = 0L;
            this.voiceCallSession = VoiceCallSession.emptyArray();
            this.voiceCallSessionPullTimestampMillis = 0L;
            this.incomingSms = IncomingSms.emptyArray();
            this.incomingSmsPullTimestampMillis = 0L;
            this.outgoingSms = OutgoingSms.emptyArray();
            this.outgoingSmsPullTimestampMillis = 0L;
            this.carrierIdMismatch = CarrierIdMismatch.emptyArray();
            this.carrierIdTableVersion = 0;
            this.dataCallSession = DataCallSession.emptyArray();
            this.dataCallSessionPullTimestampMillis = 0L;
            this.cellularServiceState = CellularServiceState.emptyArray();
            this.cellularServiceStatePullTimestampMillis = 0L;
            this.cellularDataServiceSwitch = CellularDataServiceSwitch.emptyArray();
            this.cellularDataServiceSwitchPullTimestampMillis = 0L;
            this.imsRegistrationTermination = ImsRegistrationTermination.emptyArray();
            this.imsRegistrationTerminationPullTimestampMillis = 0L;
            this.imsRegistrationStats = ImsRegistrationStats.emptyArray();
            this.imsRegistrationStatsPullTimestampMillis = 0L;
            this.buildFingerprint = PhoneConfigurationManager.SSSS;
            this.networkRequests = NetworkRequests.emptyArray();
            this.networkRequestsPullTimestampMillis = 0L;
            this.imsRegistrationFeatureTagStats = ImsRegistrationFeatureTagStats.emptyArray();
            this.imsRegistrationFeatureTagStatsPullTimestampMillis = 0L;
            this.rcsClientProvisioningStats = RcsClientProvisioningStats.emptyArray();
            this.rcsClientProvisioningStatsPullTimestampMillis = 0L;
            this.rcsAcsProvisioningStats = RcsAcsProvisioningStats.emptyArray();
            this.rcsAcsProvisioningStatsPullTimestampMillis = 0L;
            this.sipDelegateStats = SipDelegateStats.emptyArray();
            this.sipDelegateStatsPullTimestampMillis = 0L;
            this.sipTransportFeatureTagStats = SipTransportFeatureTagStats.emptyArray();
            this.sipTransportFeatureTagStatsPullTimestampMillis = 0L;
            this.sipMessageResponse = SipMessageResponse.emptyArray();
            this.sipMessageResponsePullTimestampMillis = 0L;
            this.sipTransportSession = SipTransportSession.emptyArray();
            this.sipTransportSessionPullTimestampMillis = 0L;
            this.imsDedicatedBearerListenerEvent = ImsDedicatedBearerListenerEvent.emptyArray();
            this.imsDedicatedBearerListenerEventPullTimestampMillis = 0L;
            this.imsDedicatedBearerEvent = ImsDedicatedBearerEvent.emptyArray();
            this.imsDedicatedBearerEventPullTimestampMillis = 0L;
            this.imsRegistrationServiceDescStats = ImsRegistrationServiceDescStats.emptyArray();
            this.imsRegistrationServiceDescStatsPullTimestampMillis = 0L;
            this.uceEventStats = UceEventStats.emptyArray();
            this.uceEventStatsPullTimestampMillis = 0L;
            this.presenceNotifyEvent = PresenceNotifyEvent.emptyArray();
            this.presenceNotifyEventPullTimestampMillis = 0L;
            this.gbaEvent = GbaEvent.emptyArray();
            this.gbaEventPullTimestampMillis = 0L;
            this.networkRequestsV2 = NetworkRequestsV2.emptyArray();
            this.networkRequestsV2PullTimestampMillis = 0L;
            this.unmeteredNetworks = UnmeteredNetworks.emptyArray();
            this.outgoingShortCodeSms = OutgoingShortCodeSms.emptyArray();
            this.outgoingShortCodeSmsPullTimestampMillis = 0L;
            this.autoDataSwitchToggleCount = 0;
            this.emergencyNumbersInfo = EmergencyNumbersInfo.emptyArray();
            this.emergencyNumberPullTimestampMillis = 0L;
            this.satelliteController = SatelliteController.emptyArray();
            this.satelliteControllerPullTimestampMillis = 0L;
            this.satelliteSession = SatelliteSession.emptyArray();
            this.satelliteSessionPullTimestampMillis = 0L;
            this.satelliteIncomingDatagram = SatelliteIncomingDatagram.emptyArray();
            this.satelliteIncomingDatagramPullTimestampMillis = 0L;
            this.satelliteOutgoingDatagram = SatelliteOutgoingDatagram.emptyArray();
            this.satelliteOutgoingDatagramPullTimestampMillis = 0L;
            this.satelliteProvision = SatelliteProvision.emptyArray();
            this.satelliteProvisionPullTimestampMillis = 0L;
            this.satelliteSosMessageRecommender = SatelliteSosMessageRecommender.emptyArray();
            this.satelliteSosMessageRecommenderPullTimestampMillis = 0L;
            this.dataNetworkValidation = DataNetworkValidation.emptyArray();
            this.dataNetworkValidationPullTimestampMillis = 0L;
            this.carrierRoamingSatelliteSession = CarrierRoamingSatelliteSession.emptyArray();
            this.carrierRoamingSatelliteSessionPullTimestampMillis = 0L;
            this.carrierRoamingSatelliteControllerStats = CarrierRoamingSatelliteControllerStats.emptyArray();
            this.carrierRoamingSatelliteControllerStatsPullTimestampMillis = 0L;
            this.satelliteEntitlement = SatelliteEntitlement.emptyArray();
            this.satelliteEntitlementPullTimestampMillis = 0L;
            this.satelliteConfigUpdater = SatelliteConfigUpdater.emptyArray();
            this.satelliteConfigUpdaterPullTimestampMillis = 0L;
            this.satelliteAccessController = SatelliteAccessController.emptyArray();
            this.satelliteAccessControllerPullTimestampMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            VoiceCallRatUsage[] voiceCallRatUsageArr = this.voiceCallRatUsage;
            int i = 0;
            if (voiceCallRatUsageArr != null && voiceCallRatUsageArr.length > 0) {
                int i2 = 0;
                while (true) {
                    VoiceCallRatUsage[] voiceCallRatUsageArr2 = this.voiceCallRatUsage;
                    if (i2 >= voiceCallRatUsageArr2.length) {
                        break;
                    }
                    VoiceCallRatUsage voiceCallRatUsage = voiceCallRatUsageArr2[i2];
                    if (voiceCallRatUsage != null) {
                        codedOutputByteBufferNano.writeMessage(1, voiceCallRatUsage);
                    }
                    i2++;
                }
            }
            long j = this.voiceCallRatUsagePullTimestampMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(2, j);
            }
            VoiceCallSession[] voiceCallSessionArr = this.voiceCallSession;
            if (voiceCallSessionArr != null && voiceCallSessionArr.length > 0) {
                int i3 = 0;
                while (true) {
                    VoiceCallSession[] voiceCallSessionArr2 = this.voiceCallSession;
                    if (i3 >= voiceCallSessionArr2.length) {
                        break;
                    }
                    VoiceCallSession voiceCallSession = voiceCallSessionArr2[i3];
                    if (voiceCallSession != null) {
                        codedOutputByteBufferNano.writeMessage(3, voiceCallSession);
                    }
                    i3++;
                }
            }
            long j2 = this.voiceCallSessionPullTimestampMillis;
            if (j2 != 0) {
                codedOutputByteBufferNano.writeInt64(4, j2);
            }
            IncomingSms[] incomingSmsArr = this.incomingSms;
            if (incomingSmsArr != null && incomingSmsArr.length > 0) {
                int i4 = 0;
                while (true) {
                    IncomingSms[] incomingSmsArr2 = this.incomingSms;
                    if (i4 >= incomingSmsArr2.length) {
                        break;
                    }
                    IncomingSms incomingSms = incomingSmsArr2[i4];
                    if (incomingSms != null) {
                        codedOutputByteBufferNano.writeMessage(5, incomingSms);
                    }
                    i4++;
                }
            }
            long j3 = this.incomingSmsPullTimestampMillis;
            if (j3 != 0) {
                codedOutputByteBufferNano.writeInt64(6, j3);
            }
            OutgoingSms[] outgoingSmsArr = this.outgoingSms;
            if (outgoingSmsArr != null && outgoingSmsArr.length > 0) {
                int i5 = 0;
                while (true) {
                    OutgoingSms[] outgoingSmsArr2 = this.outgoingSms;
                    if (i5 >= outgoingSmsArr2.length) {
                        break;
                    }
                    OutgoingSms outgoingSms = outgoingSmsArr2[i5];
                    if (outgoingSms != null) {
                        codedOutputByteBufferNano.writeMessage(7, outgoingSms);
                    }
                    i5++;
                }
            }
            long j4 = this.outgoingSmsPullTimestampMillis;
            if (j4 != 0) {
                codedOutputByteBufferNano.writeInt64(8, j4);
            }
            CarrierIdMismatch[] carrierIdMismatchArr = this.carrierIdMismatch;
            if (carrierIdMismatchArr != null && carrierIdMismatchArr.length > 0) {
                int i6 = 0;
                while (true) {
                    CarrierIdMismatch[] carrierIdMismatchArr2 = this.carrierIdMismatch;
                    if (i6 >= carrierIdMismatchArr2.length) {
                        break;
                    }
                    CarrierIdMismatch carrierIdMismatch = carrierIdMismatchArr2[i6];
                    if (carrierIdMismatch != null) {
                        codedOutputByteBufferNano.writeMessage(9, carrierIdMismatch);
                    }
                    i6++;
                }
            }
            int i7 = this.carrierIdTableVersion;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(10, i7);
            }
            DataCallSession[] dataCallSessionArr = this.dataCallSession;
            if (dataCallSessionArr != null && dataCallSessionArr.length > 0) {
                int i8 = 0;
                while (true) {
                    DataCallSession[] dataCallSessionArr2 = this.dataCallSession;
                    if (i8 >= dataCallSessionArr2.length) {
                        break;
                    }
                    DataCallSession dataCallSession = dataCallSessionArr2[i8];
                    if (dataCallSession != null) {
                        codedOutputByteBufferNano.writeMessage(11, dataCallSession);
                    }
                    i8++;
                }
            }
            long j5 = this.dataCallSessionPullTimestampMillis;
            if (j5 != 0) {
                codedOutputByteBufferNano.writeInt64(12, j5);
            }
            CellularServiceState[] cellularServiceStateArr = this.cellularServiceState;
            if (cellularServiceStateArr != null && cellularServiceStateArr.length > 0) {
                int i9 = 0;
                while (true) {
                    CellularServiceState[] cellularServiceStateArr2 = this.cellularServiceState;
                    if (i9 >= cellularServiceStateArr2.length) {
                        break;
                    }
                    CellularServiceState cellularServiceState = cellularServiceStateArr2[i9];
                    if (cellularServiceState != null) {
                        codedOutputByteBufferNano.writeMessage(13, cellularServiceState);
                    }
                    i9++;
                }
            }
            long j6 = this.cellularServiceStatePullTimestampMillis;
            if (j6 != 0) {
                codedOutputByteBufferNano.writeInt64(14, j6);
            }
            CellularDataServiceSwitch[] cellularDataServiceSwitchArr = this.cellularDataServiceSwitch;
            if (cellularDataServiceSwitchArr != null && cellularDataServiceSwitchArr.length > 0) {
                int i10 = 0;
                while (true) {
                    CellularDataServiceSwitch[] cellularDataServiceSwitchArr2 = this.cellularDataServiceSwitch;
                    if (i10 >= cellularDataServiceSwitchArr2.length) {
                        break;
                    }
                    CellularDataServiceSwitch cellularDataServiceSwitch = cellularDataServiceSwitchArr2[i10];
                    if (cellularDataServiceSwitch != null) {
                        codedOutputByteBufferNano.writeMessage(15, cellularDataServiceSwitch);
                    }
                    i10++;
                }
            }
            long j7 = this.cellularDataServiceSwitchPullTimestampMillis;
            if (j7 != 0) {
                codedOutputByteBufferNano.writeInt64(16, j7);
            }
            ImsRegistrationTermination[] imsRegistrationTerminationArr = this.imsRegistrationTermination;
            if (imsRegistrationTerminationArr != null && imsRegistrationTerminationArr.length > 0) {
                int i11 = 0;
                while (true) {
                    ImsRegistrationTermination[] imsRegistrationTerminationArr2 = this.imsRegistrationTermination;
                    if (i11 >= imsRegistrationTerminationArr2.length) {
                        break;
                    }
                    ImsRegistrationTermination imsRegistrationTermination = imsRegistrationTerminationArr2[i11];
                    if (imsRegistrationTermination != null) {
                        codedOutputByteBufferNano.writeMessage(17, imsRegistrationTermination);
                    }
                    i11++;
                }
            }
            long j8 = this.imsRegistrationTerminationPullTimestampMillis;
            if (j8 != 0) {
                codedOutputByteBufferNano.writeInt64(18, j8);
            }
            ImsRegistrationStats[] imsRegistrationStatsArr = this.imsRegistrationStats;
            if (imsRegistrationStatsArr != null && imsRegistrationStatsArr.length > 0) {
                int i12 = 0;
                while (true) {
                    ImsRegistrationStats[] imsRegistrationStatsArr2 = this.imsRegistrationStats;
                    if (i12 >= imsRegistrationStatsArr2.length) {
                        break;
                    }
                    ImsRegistrationStats imsRegistrationStats = imsRegistrationStatsArr2[i12];
                    if (imsRegistrationStats != null) {
                        codedOutputByteBufferNano.writeMessage(19, imsRegistrationStats);
                    }
                    i12++;
                }
            }
            long j9 = this.imsRegistrationStatsPullTimestampMillis;
            if (j9 != 0) {
                codedOutputByteBufferNano.writeInt64(20, j9);
            }
            if (!this.buildFingerprint.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(21, this.buildFingerprint);
            }
            NetworkRequests[] networkRequestsArr = this.networkRequests;
            if (networkRequestsArr != null && networkRequestsArr.length > 0) {
                int i13 = 0;
                while (true) {
                    NetworkRequests[] networkRequestsArr2 = this.networkRequests;
                    if (i13 >= networkRequestsArr2.length) {
                        break;
                    }
                    NetworkRequests networkRequests = networkRequestsArr2[i13];
                    if (networkRequests != null) {
                        codedOutputByteBufferNano.writeMessage(22, networkRequests);
                    }
                    i13++;
                }
            }
            long j10 = this.networkRequestsPullTimestampMillis;
            if (j10 != 0) {
                codedOutputByteBufferNano.writeInt64(23, j10);
            }
            ImsRegistrationFeatureTagStats[] imsRegistrationFeatureTagStatsArr = this.imsRegistrationFeatureTagStats;
            if (imsRegistrationFeatureTagStatsArr != null && imsRegistrationFeatureTagStatsArr.length > 0) {
                int i14 = 0;
                while (true) {
                    ImsRegistrationFeatureTagStats[] imsRegistrationFeatureTagStatsArr2 = this.imsRegistrationFeatureTagStats;
                    if (i14 >= imsRegistrationFeatureTagStatsArr2.length) {
                        break;
                    }
                    ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats = imsRegistrationFeatureTagStatsArr2[i14];
                    if (imsRegistrationFeatureTagStats != null) {
                        codedOutputByteBufferNano.writeMessage(24, imsRegistrationFeatureTagStats);
                    }
                    i14++;
                }
            }
            long j11 = this.imsRegistrationFeatureTagStatsPullTimestampMillis;
            if (j11 != 0) {
                codedOutputByteBufferNano.writeInt64(25, j11);
            }
            RcsClientProvisioningStats[] rcsClientProvisioningStatsArr = this.rcsClientProvisioningStats;
            if (rcsClientProvisioningStatsArr != null && rcsClientProvisioningStatsArr.length > 0) {
                int i15 = 0;
                while (true) {
                    RcsClientProvisioningStats[] rcsClientProvisioningStatsArr2 = this.rcsClientProvisioningStats;
                    if (i15 >= rcsClientProvisioningStatsArr2.length) {
                        break;
                    }
                    RcsClientProvisioningStats rcsClientProvisioningStats = rcsClientProvisioningStatsArr2[i15];
                    if (rcsClientProvisioningStats != null) {
                        codedOutputByteBufferNano.writeMessage(26, rcsClientProvisioningStats);
                    }
                    i15++;
                }
            }
            long j12 = this.rcsClientProvisioningStatsPullTimestampMillis;
            if (j12 != 0) {
                codedOutputByteBufferNano.writeInt64(27, j12);
            }
            RcsAcsProvisioningStats[] rcsAcsProvisioningStatsArr = this.rcsAcsProvisioningStats;
            if (rcsAcsProvisioningStatsArr != null && rcsAcsProvisioningStatsArr.length > 0) {
                int i16 = 0;
                while (true) {
                    RcsAcsProvisioningStats[] rcsAcsProvisioningStatsArr2 = this.rcsAcsProvisioningStats;
                    if (i16 >= rcsAcsProvisioningStatsArr2.length) {
                        break;
                    }
                    RcsAcsProvisioningStats rcsAcsProvisioningStats = rcsAcsProvisioningStatsArr2[i16];
                    if (rcsAcsProvisioningStats != null) {
                        codedOutputByteBufferNano.writeMessage(28, rcsAcsProvisioningStats);
                    }
                    i16++;
                }
            }
            long j13 = this.rcsAcsProvisioningStatsPullTimestampMillis;
            if (j13 != 0) {
                codedOutputByteBufferNano.writeInt64(29, j13);
            }
            SipDelegateStats[] sipDelegateStatsArr = this.sipDelegateStats;
            if (sipDelegateStatsArr != null && sipDelegateStatsArr.length > 0) {
                int i17 = 0;
                while (true) {
                    SipDelegateStats[] sipDelegateStatsArr2 = this.sipDelegateStats;
                    if (i17 >= sipDelegateStatsArr2.length) {
                        break;
                    }
                    SipDelegateStats sipDelegateStats = sipDelegateStatsArr2[i17];
                    if (sipDelegateStats != null) {
                        codedOutputByteBufferNano.writeMessage(30, sipDelegateStats);
                    }
                    i17++;
                }
            }
            long j14 = this.sipDelegateStatsPullTimestampMillis;
            if (j14 != 0) {
                codedOutputByteBufferNano.writeInt64(31, j14);
            }
            SipTransportFeatureTagStats[] sipTransportFeatureTagStatsArr = this.sipTransportFeatureTagStats;
            if (sipTransportFeatureTagStatsArr != null && sipTransportFeatureTagStatsArr.length > 0) {
                int i18 = 0;
                while (true) {
                    SipTransportFeatureTagStats[] sipTransportFeatureTagStatsArr2 = this.sipTransportFeatureTagStats;
                    if (i18 >= sipTransportFeatureTagStatsArr2.length) {
                        break;
                    }
                    SipTransportFeatureTagStats sipTransportFeatureTagStats = sipTransportFeatureTagStatsArr2[i18];
                    if (sipTransportFeatureTagStats != null) {
                        codedOutputByteBufferNano.writeMessage(32, sipTransportFeatureTagStats);
                    }
                    i18++;
                }
            }
            long j15 = this.sipTransportFeatureTagStatsPullTimestampMillis;
            if (j15 != 0) {
                codedOutputByteBufferNano.writeInt64(33, j15);
            }
            SipMessageResponse[] sipMessageResponseArr = this.sipMessageResponse;
            if (sipMessageResponseArr != null && sipMessageResponseArr.length > 0) {
                int i19 = 0;
                while (true) {
                    SipMessageResponse[] sipMessageResponseArr2 = this.sipMessageResponse;
                    if (i19 >= sipMessageResponseArr2.length) {
                        break;
                    }
                    SipMessageResponse sipMessageResponse = sipMessageResponseArr2[i19];
                    if (sipMessageResponse != null) {
                        codedOutputByteBufferNano.writeMessage(34, sipMessageResponse);
                    }
                    i19++;
                }
            }
            long j16 = this.sipMessageResponsePullTimestampMillis;
            if (j16 != 0) {
                codedOutputByteBufferNano.writeInt64(35, j16);
            }
            SipTransportSession[] sipTransportSessionArr = this.sipTransportSession;
            if (sipTransportSessionArr != null && sipTransportSessionArr.length > 0) {
                int i20 = 0;
                while (true) {
                    SipTransportSession[] sipTransportSessionArr2 = this.sipTransportSession;
                    if (i20 >= sipTransportSessionArr2.length) {
                        break;
                    }
                    SipTransportSession sipTransportSession = sipTransportSessionArr2[i20];
                    if (sipTransportSession != null) {
                        codedOutputByteBufferNano.writeMessage(36, sipTransportSession);
                    }
                    i20++;
                }
            }
            long j17 = this.sipTransportSessionPullTimestampMillis;
            if (j17 != 0) {
                codedOutputByteBufferNano.writeInt64(37, j17);
            }
            ImsDedicatedBearerListenerEvent[] imsDedicatedBearerListenerEventArr = this.imsDedicatedBearerListenerEvent;
            if (imsDedicatedBearerListenerEventArr != null && imsDedicatedBearerListenerEventArr.length > 0) {
                int i21 = 0;
                while (true) {
                    ImsDedicatedBearerListenerEvent[] imsDedicatedBearerListenerEventArr2 = this.imsDedicatedBearerListenerEvent;
                    if (i21 >= imsDedicatedBearerListenerEventArr2.length) {
                        break;
                    }
                    ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent = imsDedicatedBearerListenerEventArr2[i21];
                    if (imsDedicatedBearerListenerEvent != null) {
                        codedOutputByteBufferNano.writeMessage(38, imsDedicatedBearerListenerEvent);
                    }
                    i21++;
                }
            }
            long j18 = this.imsDedicatedBearerListenerEventPullTimestampMillis;
            if (j18 != 0) {
                codedOutputByteBufferNano.writeInt64(39, j18);
            }
            ImsDedicatedBearerEvent[] imsDedicatedBearerEventArr = this.imsDedicatedBearerEvent;
            if (imsDedicatedBearerEventArr != null && imsDedicatedBearerEventArr.length > 0) {
                int i22 = 0;
                while (true) {
                    ImsDedicatedBearerEvent[] imsDedicatedBearerEventArr2 = this.imsDedicatedBearerEvent;
                    if (i22 >= imsDedicatedBearerEventArr2.length) {
                        break;
                    }
                    ImsDedicatedBearerEvent imsDedicatedBearerEvent = imsDedicatedBearerEventArr2[i22];
                    if (imsDedicatedBearerEvent != null) {
                        codedOutputByteBufferNano.writeMessage(40, imsDedicatedBearerEvent);
                    }
                    i22++;
                }
            }
            long j19 = this.imsDedicatedBearerEventPullTimestampMillis;
            if (j19 != 0) {
                codedOutputByteBufferNano.writeInt64(41, j19);
            }
            ImsRegistrationServiceDescStats[] imsRegistrationServiceDescStatsArr = this.imsRegistrationServiceDescStats;
            if (imsRegistrationServiceDescStatsArr != null && imsRegistrationServiceDescStatsArr.length > 0) {
                int i23 = 0;
                while (true) {
                    ImsRegistrationServiceDescStats[] imsRegistrationServiceDescStatsArr2 = this.imsRegistrationServiceDescStats;
                    if (i23 >= imsRegistrationServiceDescStatsArr2.length) {
                        break;
                    }
                    ImsRegistrationServiceDescStats imsRegistrationServiceDescStats = imsRegistrationServiceDescStatsArr2[i23];
                    if (imsRegistrationServiceDescStats != null) {
                        codedOutputByteBufferNano.writeMessage(42, imsRegistrationServiceDescStats);
                    }
                    i23++;
                }
            }
            long j20 = this.imsRegistrationServiceDescStatsPullTimestampMillis;
            if (j20 != 0) {
                codedOutputByteBufferNano.writeInt64(43, j20);
            }
            UceEventStats[] uceEventStatsArr = this.uceEventStats;
            if (uceEventStatsArr != null && uceEventStatsArr.length > 0) {
                int i24 = 0;
                while (true) {
                    UceEventStats[] uceEventStatsArr2 = this.uceEventStats;
                    if (i24 >= uceEventStatsArr2.length) {
                        break;
                    }
                    UceEventStats uceEventStats = uceEventStatsArr2[i24];
                    if (uceEventStats != null) {
                        codedOutputByteBufferNano.writeMessage(44, uceEventStats);
                    }
                    i24++;
                }
            }
            long j21 = this.uceEventStatsPullTimestampMillis;
            if (j21 != 0) {
                codedOutputByteBufferNano.writeInt64(45, j21);
            }
            PresenceNotifyEvent[] presenceNotifyEventArr = this.presenceNotifyEvent;
            if (presenceNotifyEventArr != null && presenceNotifyEventArr.length > 0) {
                int i25 = 0;
                while (true) {
                    PresenceNotifyEvent[] presenceNotifyEventArr2 = this.presenceNotifyEvent;
                    if (i25 >= presenceNotifyEventArr2.length) {
                        break;
                    }
                    PresenceNotifyEvent presenceNotifyEvent = presenceNotifyEventArr2[i25];
                    if (presenceNotifyEvent != null) {
                        codedOutputByteBufferNano.writeMessage(46, presenceNotifyEvent);
                    }
                    i25++;
                }
            }
            long j22 = this.presenceNotifyEventPullTimestampMillis;
            if (j22 != 0) {
                codedOutputByteBufferNano.writeInt64(47, j22);
            }
            GbaEvent[] gbaEventArr = this.gbaEvent;
            if (gbaEventArr != null && gbaEventArr.length > 0) {
                int i26 = 0;
                while (true) {
                    GbaEvent[] gbaEventArr2 = this.gbaEvent;
                    if (i26 >= gbaEventArr2.length) {
                        break;
                    }
                    GbaEvent gbaEvent = gbaEventArr2[i26];
                    if (gbaEvent != null) {
                        codedOutputByteBufferNano.writeMessage(48, gbaEvent);
                    }
                    i26++;
                }
            }
            long j23 = this.gbaEventPullTimestampMillis;
            if (j23 != 0) {
                codedOutputByteBufferNano.writeInt64(49, j23);
            }
            NetworkRequestsV2[] networkRequestsV2Arr = this.networkRequestsV2;
            if (networkRequestsV2Arr != null && networkRequestsV2Arr.length > 0) {
                int i27 = 0;
                while (true) {
                    NetworkRequestsV2[] networkRequestsV2Arr2 = this.networkRequestsV2;
                    if (i27 >= networkRequestsV2Arr2.length) {
                        break;
                    }
                    NetworkRequestsV2 networkRequestsV2 = networkRequestsV2Arr2[i27];
                    if (networkRequestsV2 != null) {
                        codedOutputByteBufferNano.writeMessage(50, networkRequestsV2);
                    }
                    i27++;
                }
            }
            long j24 = this.networkRequestsV2PullTimestampMillis;
            if (j24 != 0) {
                codedOutputByteBufferNano.writeInt64(51, j24);
            }
            UnmeteredNetworks[] unmeteredNetworksArr = this.unmeteredNetworks;
            if (unmeteredNetworksArr != null && unmeteredNetworksArr.length > 0) {
                int i28 = 0;
                while (true) {
                    UnmeteredNetworks[] unmeteredNetworksArr2 = this.unmeteredNetworks;
                    if (i28 >= unmeteredNetworksArr2.length) {
                        break;
                    }
                    UnmeteredNetworks unmeteredNetworks = unmeteredNetworksArr2[i28];
                    if (unmeteredNetworks != null) {
                        codedOutputByteBufferNano.writeMessage(52, unmeteredNetworks);
                    }
                    i28++;
                }
            }
            OutgoingShortCodeSms[] outgoingShortCodeSmsArr = this.outgoingShortCodeSms;
            if (outgoingShortCodeSmsArr != null && outgoingShortCodeSmsArr.length > 0) {
                int i29 = 0;
                while (true) {
                    OutgoingShortCodeSms[] outgoingShortCodeSmsArr2 = this.outgoingShortCodeSms;
                    if (i29 >= outgoingShortCodeSmsArr2.length) {
                        break;
                    }
                    OutgoingShortCodeSms outgoingShortCodeSms = outgoingShortCodeSmsArr2[i29];
                    if (outgoingShortCodeSms != null) {
                        codedOutputByteBufferNano.writeMessage(53, outgoingShortCodeSms);
                    }
                    i29++;
                }
            }
            long j25 = this.outgoingShortCodeSmsPullTimestampMillis;
            if (j25 != 0) {
                codedOutputByteBufferNano.writeInt64(54, j25);
            }
            int i30 = this.autoDataSwitchToggleCount;
            if (i30 != 0) {
                codedOutputByteBufferNano.writeInt32(55, i30);
            }
            EmergencyNumbersInfo[] emergencyNumbersInfoArr = this.emergencyNumbersInfo;
            if (emergencyNumbersInfoArr != null && emergencyNumbersInfoArr.length > 0) {
                int i31 = 0;
                while (true) {
                    EmergencyNumbersInfo[] emergencyNumbersInfoArr2 = this.emergencyNumbersInfo;
                    if (i31 >= emergencyNumbersInfoArr2.length) {
                        break;
                    }
                    EmergencyNumbersInfo emergencyNumbersInfo = emergencyNumbersInfoArr2[i31];
                    if (emergencyNumbersInfo != null) {
                        codedOutputByteBufferNano.writeMessage(56, emergencyNumbersInfo);
                    }
                    i31++;
                }
            }
            long j26 = this.emergencyNumberPullTimestampMillis;
            if (j26 != 0) {
                codedOutputByteBufferNano.writeInt64(57, j26);
            }
            SatelliteController[] satelliteControllerArr = this.satelliteController;
            if (satelliteControllerArr != null && satelliteControllerArr.length > 0) {
                int i32 = 0;
                while (true) {
                    SatelliteController[] satelliteControllerArr2 = this.satelliteController;
                    if (i32 >= satelliteControllerArr2.length) {
                        break;
                    }
                    SatelliteController satelliteController = satelliteControllerArr2[i32];
                    if (satelliteController != null) {
                        codedOutputByteBufferNano.writeMessage(58, satelliteController);
                    }
                    i32++;
                }
            }
            long j27 = this.satelliteControllerPullTimestampMillis;
            if (j27 != 0) {
                codedOutputByteBufferNano.writeInt64(59, j27);
            }
            SatelliteSession[] satelliteSessionArr = this.satelliteSession;
            if (satelliteSessionArr != null && satelliteSessionArr.length > 0) {
                int i33 = 0;
                while (true) {
                    SatelliteSession[] satelliteSessionArr2 = this.satelliteSession;
                    if (i33 >= satelliteSessionArr2.length) {
                        break;
                    }
                    SatelliteSession satelliteSession = satelliteSessionArr2[i33];
                    if (satelliteSession != null) {
                        codedOutputByteBufferNano.writeMessage(60, satelliteSession);
                    }
                    i33++;
                }
            }
            long j28 = this.satelliteSessionPullTimestampMillis;
            if (j28 != 0) {
                codedOutputByteBufferNano.writeInt64(61, j28);
            }
            SatelliteIncomingDatagram[] satelliteIncomingDatagramArr = this.satelliteIncomingDatagram;
            if (satelliteIncomingDatagramArr != null && satelliteIncomingDatagramArr.length > 0) {
                int i34 = 0;
                while (true) {
                    SatelliteIncomingDatagram[] satelliteIncomingDatagramArr2 = this.satelliteIncomingDatagram;
                    if (i34 >= satelliteIncomingDatagramArr2.length) {
                        break;
                    }
                    SatelliteIncomingDatagram satelliteIncomingDatagram = satelliteIncomingDatagramArr2[i34];
                    if (satelliteIncomingDatagram != null) {
                        codedOutputByteBufferNano.writeMessage(62, satelliteIncomingDatagram);
                    }
                    i34++;
                }
            }
            long j29 = this.satelliteIncomingDatagramPullTimestampMillis;
            if (j29 != 0) {
                codedOutputByteBufferNano.writeInt64(63, j29);
            }
            SatelliteOutgoingDatagram[] satelliteOutgoingDatagramArr = this.satelliteOutgoingDatagram;
            if (satelliteOutgoingDatagramArr != null && satelliteOutgoingDatagramArr.length > 0) {
                int i35 = 0;
                while (true) {
                    SatelliteOutgoingDatagram[] satelliteOutgoingDatagramArr2 = this.satelliteOutgoingDatagram;
                    if (i35 >= satelliteOutgoingDatagramArr2.length) {
                        break;
                    }
                    SatelliteOutgoingDatagram satelliteOutgoingDatagram = satelliteOutgoingDatagramArr2[i35];
                    if (satelliteOutgoingDatagram != null) {
                        codedOutputByteBufferNano.writeMessage(64, satelliteOutgoingDatagram);
                    }
                    i35++;
                }
            }
            long j30 = this.satelliteOutgoingDatagramPullTimestampMillis;
            if (j30 != 0) {
                codedOutputByteBufferNano.writeInt64(65, j30);
            }
            SatelliteProvision[] satelliteProvisionArr = this.satelliteProvision;
            if (satelliteProvisionArr != null && satelliteProvisionArr.length > 0) {
                int i36 = 0;
                while (true) {
                    SatelliteProvision[] satelliteProvisionArr2 = this.satelliteProvision;
                    if (i36 >= satelliteProvisionArr2.length) {
                        break;
                    }
                    SatelliteProvision satelliteProvision = satelliteProvisionArr2[i36];
                    if (satelliteProvision != null) {
                        codedOutputByteBufferNano.writeMessage(66, satelliteProvision);
                    }
                    i36++;
                }
            }
            long j31 = this.satelliteProvisionPullTimestampMillis;
            if (j31 != 0) {
                codedOutputByteBufferNano.writeInt64(67, j31);
            }
            SatelliteSosMessageRecommender[] satelliteSosMessageRecommenderArr = this.satelliteSosMessageRecommender;
            if (satelliteSosMessageRecommenderArr != null && satelliteSosMessageRecommenderArr.length > 0) {
                int i37 = 0;
                while (true) {
                    SatelliteSosMessageRecommender[] satelliteSosMessageRecommenderArr2 = this.satelliteSosMessageRecommender;
                    if (i37 >= satelliteSosMessageRecommenderArr2.length) {
                        break;
                    }
                    SatelliteSosMessageRecommender satelliteSosMessageRecommender = satelliteSosMessageRecommenderArr2[i37];
                    if (satelliteSosMessageRecommender != null) {
                        codedOutputByteBufferNano.writeMessage(68, satelliteSosMessageRecommender);
                    }
                    i37++;
                }
            }
            long j32 = this.satelliteSosMessageRecommenderPullTimestampMillis;
            if (j32 != 0) {
                codedOutputByteBufferNano.writeInt64(69, j32);
            }
            DataNetworkValidation[] dataNetworkValidationArr = this.dataNetworkValidation;
            if (dataNetworkValidationArr != null && dataNetworkValidationArr.length > 0) {
                int i38 = 0;
                while (true) {
                    DataNetworkValidation[] dataNetworkValidationArr2 = this.dataNetworkValidation;
                    if (i38 >= dataNetworkValidationArr2.length) {
                        break;
                    }
                    DataNetworkValidation dataNetworkValidation = dataNetworkValidationArr2[i38];
                    if (dataNetworkValidation != null) {
                        codedOutputByteBufferNano.writeMessage(70, dataNetworkValidation);
                    }
                    i38++;
                }
            }
            long j33 = this.dataNetworkValidationPullTimestampMillis;
            if (j33 != 0) {
                codedOutputByteBufferNano.writeInt64(71, j33);
            }
            CarrierRoamingSatelliteSession[] carrierRoamingSatelliteSessionArr = this.carrierRoamingSatelliteSession;
            if (carrierRoamingSatelliteSessionArr != null && carrierRoamingSatelliteSessionArr.length > 0) {
                int i39 = 0;
                while (true) {
                    CarrierRoamingSatelliteSession[] carrierRoamingSatelliteSessionArr2 = this.carrierRoamingSatelliteSession;
                    if (i39 >= carrierRoamingSatelliteSessionArr2.length) {
                        break;
                    }
                    CarrierRoamingSatelliteSession carrierRoamingSatelliteSession = carrierRoamingSatelliteSessionArr2[i39];
                    if (carrierRoamingSatelliteSession != null) {
                        codedOutputByteBufferNano.writeMessage(72, carrierRoamingSatelliteSession);
                    }
                    i39++;
                }
            }
            long j34 = this.carrierRoamingSatelliteSessionPullTimestampMillis;
            if (j34 != 0) {
                codedOutputByteBufferNano.writeInt64(73, j34);
            }
            CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStatsArr = this.carrierRoamingSatelliteControllerStats;
            if (carrierRoamingSatelliteControllerStatsArr != null && carrierRoamingSatelliteControllerStatsArr.length > 0) {
                int i40 = 0;
                while (true) {
                    CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStatsArr2 = this.carrierRoamingSatelliteControllerStats;
                    if (i40 >= carrierRoamingSatelliteControllerStatsArr2.length) {
                        break;
                    }
                    CarrierRoamingSatelliteControllerStats carrierRoamingSatelliteControllerStats = carrierRoamingSatelliteControllerStatsArr2[i40];
                    if (carrierRoamingSatelliteControllerStats != null) {
                        codedOutputByteBufferNano.writeMessage(74, carrierRoamingSatelliteControllerStats);
                    }
                    i40++;
                }
            }
            long j35 = this.carrierRoamingSatelliteControllerStatsPullTimestampMillis;
            if (j35 != 0) {
                codedOutputByteBufferNano.writeInt64(75, j35);
            }
            SatelliteEntitlement[] satelliteEntitlementArr = this.satelliteEntitlement;
            if (satelliteEntitlementArr != null && satelliteEntitlementArr.length > 0) {
                int i41 = 0;
                while (true) {
                    SatelliteEntitlement[] satelliteEntitlementArr2 = this.satelliteEntitlement;
                    if (i41 >= satelliteEntitlementArr2.length) {
                        break;
                    }
                    SatelliteEntitlement satelliteEntitlement = satelliteEntitlementArr2[i41];
                    if (satelliteEntitlement != null) {
                        codedOutputByteBufferNano.writeMessage(76, satelliteEntitlement);
                    }
                    i41++;
                }
            }
            long j36 = this.satelliteEntitlementPullTimestampMillis;
            if (j36 != 0) {
                codedOutputByteBufferNano.writeInt64(77, j36);
            }
            SatelliteConfigUpdater[] satelliteConfigUpdaterArr = this.satelliteConfigUpdater;
            if (satelliteConfigUpdaterArr != null && satelliteConfigUpdaterArr.length > 0) {
                int i42 = 0;
                while (true) {
                    SatelliteConfigUpdater[] satelliteConfigUpdaterArr2 = this.satelliteConfigUpdater;
                    if (i42 >= satelliteConfigUpdaterArr2.length) {
                        break;
                    }
                    SatelliteConfigUpdater satelliteConfigUpdater = satelliteConfigUpdaterArr2[i42];
                    if (satelliteConfigUpdater != null) {
                        codedOutputByteBufferNano.writeMessage(78, satelliteConfigUpdater);
                    }
                    i42++;
                }
            }
            long j37 = this.satelliteConfigUpdaterPullTimestampMillis;
            if (j37 != 0) {
                codedOutputByteBufferNano.writeInt64(79, j37);
            }
            SatelliteAccessController[] satelliteAccessControllerArr = this.satelliteAccessController;
            if (satelliteAccessControllerArr != null && satelliteAccessControllerArr.length > 0) {
                while (true) {
                    SatelliteAccessController[] satelliteAccessControllerArr2 = this.satelliteAccessController;
                    if (i >= satelliteAccessControllerArr2.length) {
                        break;
                    }
                    SatelliteAccessController satelliteAccessController = satelliteAccessControllerArr2[i];
                    if (satelliteAccessController != null) {
                        codedOutputByteBufferNano.writeMessage(80, satelliteAccessController);
                    }
                    i++;
                }
            }
            long j38 = this.satelliteAccessControllerPullTimestampMillis;
            if (j38 != 0) {
                codedOutputByteBufferNano.writeInt64(81, j38);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            VoiceCallRatUsage[] voiceCallRatUsageArr = this.voiceCallRatUsage;
            int i = 0;
            if (voiceCallRatUsageArr != null && voiceCallRatUsageArr.length > 0) {
                int i2 = 0;
                while (true) {
                    VoiceCallRatUsage[] voiceCallRatUsageArr2 = this.voiceCallRatUsage;
                    if (i2 >= voiceCallRatUsageArr2.length) {
                        break;
                    }
                    VoiceCallRatUsage voiceCallRatUsage = voiceCallRatUsageArr2[i2];
                    if (voiceCallRatUsage != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, voiceCallRatUsage);
                    }
                    i2++;
                }
            }
            long j = this.voiceCallRatUsagePullTimestampMillis;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(2, j);
            }
            VoiceCallSession[] voiceCallSessionArr = this.voiceCallSession;
            if (voiceCallSessionArr != null && voiceCallSessionArr.length > 0) {
                int i3 = 0;
                while (true) {
                    VoiceCallSession[] voiceCallSessionArr2 = this.voiceCallSession;
                    if (i3 >= voiceCallSessionArr2.length) {
                        break;
                    }
                    VoiceCallSession voiceCallSession = voiceCallSessionArr2[i3];
                    if (voiceCallSession != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, voiceCallSession);
                    }
                    i3++;
                }
            }
            long j2 = this.voiceCallSessionPullTimestampMillis;
            if (j2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, j2);
            }
            IncomingSms[] incomingSmsArr = this.incomingSms;
            if (incomingSmsArr != null && incomingSmsArr.length > 0) {
                int i4 = 0;
                while (true) {
                    IncomingSms[] incomingSmsArr2 = this.incomingSms;
                    if (i4 >= incomingSmsArr2.length) {
                        break;
                    }
                    IncomingSms incomingSms = incomingSmsArr2[i4];
                    if (incomingSms != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, incomingSms);
                    }
                    i4++;
                }
            }
            long j3 = this.incomingSmsPullTimestampMillis;
            if (j3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(6, j3);
            }
            OutgoingSms[] outgoingSmsArr = this.outgoingSms;
            if (outgoingSmsArr != null && outgoingSmsArr.length > 0) {
                int i5 = 0;
                while (true) {
                    OutgoingSms[] outgoingSmsArr2 = this.outgoingSms;
                    if (i5 >= outgoingSmsArr2.length) {
                        break;
                    }
                    OutgoingSms outgoingSms = outgoingSmsArr2[i5];
                    if (outgoingSms != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, outgoingSms);
                    }
                    i5++;
                }
            }
            long j4 = this.outgoingSmsPullTimestampMillis;
            if (j4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(8, j4);
            }
            CarrierIdMismatch[] carrierIdMismatchArr = this.carrierIdMismatch;
            if (carrierIdMismatchArr != null && carrierIdMismatchArr.length > 0) {
                int i6 = 0;
                while (true) {
                    CarrierIdMismatch[] carrierIdMismatchArr2 = this.carrierIdMismatch;
                    if (i6 >= carrierIdMismatchArr2.length) {
                        break;
                    }
                    CarrierIdMismatch carrierIdMismatch = carrierIdMismatchArr2[i6];
                    if (carrierIdMismatch != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(9, carrierIdMismatch);
                    }
                    i6++;
                }
            }
            int i7 = this.carrierIdTableVersion;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, i7);
            }
            DataCallSession[] dataCallSessionArr = this.dataCallSession;
            if (dataCallSessionArr != null && dataCallSessionArr.length > 0) {
                int i8 = 0;
                while (true) {
                    DataCallSession[] dataCallSessionArr2 = this.dataCallSession;
                    if (i8 >= dataCallSessionArr2.length) {
                        break;
                    }
                    DataCallSession dataCallSession = dataCallSessionArr2[i8];
                    if (dataCallSession != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(11, dataCallSession);
                    }
                    i8++;
                }
            }
            long j5 = this.dataCallSessionPullTimestampMillis;
            if (j5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(12, j5);
            }
            CellularServiceState[] cellularServiceStateArr = this.cellularServiceState;
            if (cellularServiceStateArr != null && cellularServiceStateArr.length > 0) {
                int i9 = 0;
                while (true) {
                    CellularServiceState[] cellularServiceStateArr2 = this.cellularServiceState;
                    if (i9 >= cellularServiceStateArr2.length) {
                        break;
                    }
                    CellularServiceState cellularServiceState = cellularServiceStateArr2[i9];
                    if (cellularServiceState != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(13, cellularServiceState);
                    }
                    i9++;
                }
            }
            long j6 = this.cellularServiceStatePullTimestampMillis;
            if (j6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(14, j6);
            }
            CellularDataServiceSwitch[] cellularDataServiceSwitchArr = this.cellularDataServiceSwitch;
            if (cellularDataServiceSwitchArr != null && cellularDataServiceSwitchArr.length > 0) {
                int i10 = 0;
                while (true) {
                    CellularDataServiceSwitch[] cellularDataServiceSwitchArr2 = this.cellularDataServiceSwitch;
                    if (i10 >= cellularDataServiceSwitchArr2.length) {
                        break;
                    }
                    CellularDataServiceSwitch cellularDataServiceSwitch = cellularDataServiceSwitchArr2[i10];
                    if (cellularDataServiceSwitch != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(15, cellularDataServiceSwitch);
                    }
                    i10++;
                }
            }
            long j7 = this.cellularDataServiceSwitchPullTimestampMillis;
            if (j7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(16, j7);
            }
            ImsRegistrationTermination[] imsRegistrationTerminationArr = this.imsRegistrationTermination;
            if (imsRegistrationTerminationArr != null && imsRegistrationTerminationArr.length > 0) {
                int i11 = 0;
                while (true) {
                    ImsRegistrationTermination[] imsRegistrationTerminationArr2 = this.imsRegistrationTermination;
                    if (i11 >= imsRegistrationTerminationArr2.length) {
                        break;
                    }
                    ImsRegistrationTermination imsRegistrationTermination = imsRegistrationTerminationArr2[i11];
                    if (imsRegistrationTermination != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(17, imsRegistrationTermination);
                    }
                    i11++;
                }
            }
            long j8 = this.imsRegistrationTerminationPullTimestampMillis;
            if (j8 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(18, j8);
            }
            ImsRegistrationStats[] imsRegistrationStatsArr = this.imsRegistrationStats;
            if (imsRegistrationStatsArr != null && imsRegistrationStatsArr.length > 0) {
                int i12 = 0;
                while (true) {
                    ImsRegistrationStats[] imsRegistrationStatsArr2 = this.imsRegistrationStats;
                    if (i12 >= imsRegistrationStatsArr2.length) {
                        break;
                    }
                    ImsRegistrationStats imsRegistrationStats = imsRegistrationStatsArr2[i12];
                    if (imsRegistrationStats != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(19, imsRegistrationStats);
                    }
                    i12++;
                }
            }
            long j9 = this.imsRegistrationStatsPullTimestampMillis;
            if (j9 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(20, j9);
            }
            if (!this.buildFingerprint.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(21, this.buildFingerprint);
            }
            NetworkRequests[] networkRequestsArr = this.networkRequests;
            if (networkRequestsArr != null && networkRequestsArr.length > 0) {
                int i13 = 0;
                while (true) {
                    NetworkRequests[] networkRequestsArr2 = this.networkRequests;
                    if (i13 >= networkRequestsArr2.length) {
                        break;
                    }
                    NetworkRequests networkRequests = networkRequestsArr2[i13];
                    if (networkRequests != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(22, networkRequests);
                    }
                    i13++;
                }
            }
            long j10 = this.networkRequestsPullTimestampMillis;
            if (j10 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(23, j10);
            }
            ImsRegistrationFeatureTagStats[] imsRegistrationFeatureTagStatsArr = this.imsRegistrationFeatureTagStats;
            if (imsRegistrationFeatureTagStatsArr != null && imsRegistrationFeatureTagStatsArr.length > 0) {
                int i14 = 0;
                while (true) {
                    ImsRegistrationFeatureTagStats[] imsRegistrationFeatureTagStatsArr2 = this.imsRegistrationFeatureTagStats;
                    if (i14 >= imsRegistrationFeatureTagStatsArr2.length) {
                        break;
                    }
                    ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats = imsRegistrationFeatureTagStatsArr2[i14];
                    if (imsRegistrationFeatureTagStats != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(24, imsRegistrationFeatureTagStats);
                    }
                    i14++;
                }
            }
            long j11 = this.imsRegistrationFeatureTagStatsPullTimestampMillis;
            if (j11 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(25, j11);
            }
            RcsClientProvisioningStats[] rcsClientProvisioningStatsArr = this.rcsClientProvisioningStats;
            if (rcsClientProvisioningStatsArr != null && rcsClientProvisioningStatsArr.length > 0) {
                int i15 = 0;
                while (true) {
                    RcsClientProvisioningStats[] rcsClientProvisioningStatsArr2 = this.rcsClientProvisioningStats;
                    if (i15 >= rcsClientProvisioningStatsArr2.length) {
                        break;
                    }
                    RcsClientProvisioningStats rcsClientProvisioningStats = rcsClientProvisioningStatsArr2[i15];
                    if (rcsClientProvisioningStats != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(26, rcsClientProvisioningStats);
                    }
                    i15++;
                }
            }
            long j12 = this.rcsClientProvisioningStatsPullTimestampMillis;
            if (j12 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(27, j12);
            }
            RcsAcsProvisioningStats[] rcsAcsProvisioningStatsArr = this.rcsAcsProvisioningStats;
            if (rcsAcsProvisioningStatsArr != null && rcsAcsProvisioningStatsArr.length > 0) {
                int i16 = 0;
                while (true) {
                    RcsAcsProvisioningStats[] rcsAcsProvisioningStatsArr2 = this.rcsAcsProvisioningStats;
                    if (i16 >= rcsAcsProvisioningStatsArr2.length) {
                        break;
                    }
                    RcsAcsProvisioningStats rcsAcsProvisioningStats = rcsAcsProvisioningStatsArr2[i16];
                    if (rcsAcsProvisioningStats != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(28, rcsAcsProvisioningStats);
                    }
                    i16++;
                }
            }
            long j13 = this.rcsAcsProvisioningStatsPullTimestampMillis;
            if (j13 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(29, j13);
            }
            SipDelegateStats[] sipDelegateStatsArr = this.sipDelegateStats;
            if (sipDelegateStatsArr != null && sipDelegateStatsArr.length > 0) {
                int i17 = 0;
                while (true) {
                    SipDelegateStats[] sipDelegateStatsArr2 = this.sipDelegateStats;
                    if (i17 >= sipDelegateStatsArr2.length) {
                        break;
                    }
                    SipDelegateStats sipDelegateStats = sipDelegateStatsArr2[i17];
                    if (sipDelegateStats != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(30, sipDelegateStats);
                    }
                    i17++;
                }
            }
            long j14 = this.sipDelegateStatsPullTimestampMillis;
            if (j14 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(31, j14);
            }
            SipTransportFeatureTagStats[] sipTransportFeatureTagStatsArr = this.sipTransportFeatureTagStats;
            if (sipTransportFeatureTagStatsArr != null && sipTransportFeatureTagStatsArr.length > 0) {
                int i18 = 0;
                while (true) {
                    SipTransportFeatureTagStats[] sipTransportFeatureTagStatsArr2 = this.sipTransportFeatureTagStats;
                    if (i18 >= sipTransportFeatureTagStatsArr2.length) {
                        break;
                    }
                    SipTransportFeatureTagStats sipTransportFeatureTagStats = sipTransportFeatureTagStatsArr2[i18];
                    if (sipTransportFeatureTagStats != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(32, sipTransportFeatureTagStats);
                    }
                    i18++;
                }
            }
            long j15 = this.sipTransportFeatureTagStatsPullTimestampMillis;
            if (j15 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(33, j15);
            }
            SipMessageResponse[] sipMessageResponseArr = this.sipMessageResponse;
            if (sipMessageResponseArr != null && sipMessageResponseArr.length > 0) {
                int i19 = 0;
                while (true) {
                    SipMessageResponse[] sipMessageResponseArr2 = this.sipMessageResponse;
                    if (i19 >= sipMessageResponseArr2.length) {
                        break;
                    }
                    SipMessageResponse sipMessageResponse = sipMessageResponseArr2[i19];
                    if (sipMessageResponse != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(34, sipMessageResponse);
                    }
                    i19++;
                }
            }
            long j16 = this.sipMessageResponsePullTimestampMillis;
            if (j16 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(35, j16);
            }
            SipTransportSession[] sipTransportSessionArr = this.sipTransportSession;
            if (sipTransportSessionArr != null && sipTransportSessionArr.length > 0) {
                int i20 = 0;
                while (true) {
                    SipTransportSession[] sipTransportSessionArr2 = this.sipTransportSession;
                    if (i20 >= sipTransportSessionArr2.length) {
                        break;
                    }
                    SipTransportSession sipTransportSession = sipTransportSessionArr2[i20];
                    if (sipTransportSession != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(36, sipTransportSession);
                    }
                    i20++;
                }
            }
            long j17 = this.sipTransportSessionPullTimestampMillis;
            if (j17 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(37, j17);
            }
            ImsDedicatedBearerListenerEvent[] imsDedicatedBearerListenerEventArr = this.imsDedicatedBearerListenerEvent;
            if (imsDedicatedBearerListenerEventArr != null && imsDedicatedBearerListenerEventArr.length > 0) {
                int i21 = 0;
                while (true) {
                    ImsDedicatedBearerListenerEvent[] imsDedicatedBearerListenerEventArr2 = this.imsDedicatedBearerListenerEvent;
                    if (i21 >= imsDedicatedBearerListenerEventArr2.length) {
                        break;
                    }
                    ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent = imsDedicatedBearerListenerEventArr2[i21];
                    if (imsDedicatedBearerListenerEvent != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(38, imsDedicatedBearerListenerEvent);
                    }
                    i21++;
                }
            }
            long j18 = this.imsDedicatedBearerListenerEventPullTimestampMillis;
            if (j18 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(39, j18);
            }
            ImsDedicatedBearerEvent[] imsDedicatedBearerEventArr = this.imsDedicatedBearerEvent;
            if (imsDedicatedBearerEventArr != null && imsDedicatedBearerEventArr.length > 0) {
                int i22 = 0;
                while (true) {
                    ImsDedicatedBearerEvent[] imsDedicatedBearerEventArr2 = this.imsDedicatedBearerEvent;
                    if (i22 >= imsDedicatedBearerEventArr2.length) {
                        break;
                    }
                    ImsDedicatedBearerEvent imsDedicatedBearerEvent = imsDedicatedBearerEventArr2[i22];
                    if (imsDedicatedBearerEvent != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(40, imsDedicatedBearerEvent);
                    }
                    i22++;
                }
            }
            long j19 = this.imsDedicatedBearerEventPullTimestampMillis;
            if (j19 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(41, j19);
            }
            ImsRegistrationServiceDescStats[] imsRegistrationServiceDescStatsArr = this.imsRegistrationServiceDescStats;
            if (imsRegistrationServiceDescStatsArr != null && imsRegistrationServiceDescStatsArr.length > 0) {
                int i23 = 0;
                while (true) {
                    ImsRegistrationServiceDescStats[] imsRegistrationServiceDescStatsArr2 = this.imsRegistrationServiceDescStats;
                    if (i23 >= imsRegistrationServiceDescStatsArr2.length) {
                        break;
                    }
                    ImsRegistrationServiceDescStats imsRegistrationServiceDescStats = imsRegistrationServiceDescStatsArr2[i23];
                    if (imsRegistrationServiceDescStats != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(42, imsRegistrationServiceDescStats);
                    }
                    i23++;
                }
            }
            long j20 = this.imsRegistrationServiceDescStatsPullTimestampMillis;
            if (j20 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(43, j20);
            }
            UceEventStats[] uceEventStatsArr = this.uceEventStats;
            if (uceEventStatsArr != null && uceEventStatsArr.length > 0) {
                int i24 = 0;
                while (true) {
                    UceEventStats[] uceEventStatsArr2 = this.uceEventStats;
                    if (i24 >= uceEventStatsArr2.length) {
                        break;
                    }
                    UceEventStats uceEventStats = uceEventStatsArr2[i24];
                    if (uceEventStats != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(44, uceEventStats);
                    }
                    i24++;
                }
            }
            long j21 = this.uceEventStatsPullTimestampMillis;
            if (j21 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(45, j21);
            }
            PresenceNotifyEvent[] presenceNotifyEventArr = this.presenceNotifyEvent;
            if (presenceNotifyEventArr != null && presenceNotifyEventArr.length > 0) {
                int i25 = 0;
                while (true) {
                    PresenceNotifyEvent[] presenceNotifyEventArr2 = this.presenceNotifyEvent;
                    if (i25 >= presenceNotifyEventArr2.length) {
                        break;
                    }
                    PresenceNotifyEvent presenceNotifyEvent = presenceNotifyEventArr2[i25];
                    if (presenceNotifyEvent != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(46, presenceNotifyEvent);
                    }
                    i25++;
                }
            }
            long j22 = this.presenceNotifyEventPullTimestampMillis;
            if (j22 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(47, j22);
            }
            GbaEvent[] gbaEventArr = this.gbaEvent;
            if (gbaEventArr != null && gbaEventArr.length > 0) {
                int i26 = 0;
                while (true) {
                    GbaEvent[] gbaEventArr2 = this.gbaEvent;
                    if (i26 >= gbaEventArr2.length) {
                        break;
                    }
                    GbaEvent gbaEvent = gbaEventArr2[i26];
                    if (gbaEvent != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(48, gbaEvent);
                    }
                    i26++;
                }
            }
            long j23 = this.gbaEventPullTimestampMillis;
            if (j23 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(49, j23);
            }
            NetworkRequestsV2[] networkRequestsV2Arr = this.networkRequestsV2;
            if (networkRequestsV2Arr != null && networkRequestsV2Arr.length > 0) {
                int i27 = 0;
                while (true) {
                    NetworkRequestsV2[] networkRequestsV2Arr2 = this.networkRequestsV2;
                    if (i27 >= networkRequestsV2Arr2.length) {
                        break;
                    }
                    NetworkRequestsV2 networkRequestsV2 = networkRequestsV2Arr2[i27];
                    if (networkRequestsV2 != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(50, networkRequestsV2);
                    }
                    i27++;
                }
            }
            long j24 = this.networkRequestsV2PullTimestampMillis;
            if (j24 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(51, j24);
            }
            UnmeteredNetworks[] unmeteredNetworksArr = this.unmeteredNetworks;
            if (unmeteredNetworksArr != null && unmeteredNetworksArr.length > 0) {
                int i28 = 0;
                while (true) {
                    UnmeteredNetworks[] unmeteredNetworksArr2 = this.unmeteredNetworks;
                    if (i28 >= unmeteredNetworksArr2.length) {
                        break;
                    }
                    UnmeteredNetworks unmeteredNetworks = unmeteredNetworksArr2[i28];
                    if (unmeteredNetworks != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(52, unmeteredNetworks);
                    }
                    i28++;
                }
            }
            OutgoingShortCodeSms[] outgoingShortCodeSmsArr = this.outgoingShortCodeSms;
            if (outgoingShortCodeSmsArr != null && outgoingShortCodeSmsArr.length > 0) {
                int i29 = 0;
                while (true) {
                    OutgoingShortCodeSms[] outgoingShortCodeSmsArr2 = this.outgoingShortCodeSms;
                    if (i29 >= outgoingShortCodeSmsArr2.length) {
                        break;
                    }
                    OutgoingShortCodeSms outgoingShortCodeSms = outgoingShortCodeSmsArr2[i29];
                    if (outgoingShortCodeSms != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(53, outgoingShortCodeSms);
                    }
                    i29++;
                }
            }
            long j25 = this.outgoingShortCodeSmsPullTimestampMillis;
            if (j25 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(54, j25);
            }
            int i30 = this.autoDataSwitchToggleCount;
            if (i30 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(55, i30);
            }
            EmergencyNumbersInfo[] emergencyNumbersInfoArr = this.emergencyNumbersInfo;
            if (emergencyNumbersInfoArr != null && emergencyNumbersInfoArr.length > 0) {
                int i31 = 0;
                while (true) {
                    EmergencyNumbersInfo[] emergencyNumbersInfoArr2 = this.emergencyNumbersInfo;
                    if (i31 >= emergencyNumbersInfoArr2.length) {
                        break;
                    }
                    EmergencyNumbersInfo emergencyNumbersInfo = emergencyNumbersInfoArr2[i31];
                    if (emergencyNumbersInfo != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(56, emergencyNumbersInfo);
                    }
                    i31++;
                }
            }
            long j26 = this.emergencyNumberPullTimestampMillis;
            if (j26 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(57, j26);
            }
            SatelliteController[] satelliteControllerArr = this.satelliteController;
            if (satelliteControllerArr != null && satelliteControllerArr.length > 0) {
                int i32 = 0;
                while (true) {
                    SatelliteController[] satelliteControllerArr2 = this.satelliteController;
                    if (i32 >= satelliteControllerArr2.length) {
                        break;
                    }
                    SatelliteController satelliteController = satelliteControllerArr2[i32];
                    if (satelliteController != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(58, satelliteController);
                    }
                    i32++;
                }
            }
            long j27 = this.satelliteControllerPullTimestampMillis;
            if (j27 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(59, j27);
            }
            SatelliteSession[] satelliteSessionArr = this.satelliteSession;
            if (satelliteSessionArr != null && satelliteSessionArr.length > 0) {
                int i33 = 0;
                while (true) {
                    SatelliteSession[] satelliteSessionArr2 = this.satelliteSession;
                    if (i33 >= satelliteSessionArr2.length) {
                        break;
                    }
                    SatelliteSession satelliteSession = satelliteSessionArr2[i33];
                    if (satelliteSession != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(60, satelliteSession);
                    }
                    i33++;
                }
            }
            long j28 = this.satelliteSessionPullTimestampMillis;
            if (j28 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(61, j28);
            }
            SatelliteIncomingDatagram[] satelliteIncomingDatagramArr = this.satelliteIncomingDatagram;
            if (satelliteIncomingDatagramArr != null && satelliteIncomingDatagramArr.length > 0) {
                int i34 = 0;
                while (true) {
                    SatelliteIncomingDatagram[] satelliteIncomingDatagramArr2 = this.satelliteIncomingDatagram;
                    if (i34 >= satelliteIncomingDatagramArr2.length) {
                        break;
                    }
                    SatelliteIncomingDatagram satelliteIncomingDatagram = satelliteIncomingDatagramArr2[i34];
                    if (satelliteIncomingDatagram != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(62, satelliteIncomingDatagram);
                    }
                    i34++;
                }
            }
            long j29 = this.satelliteIncomingDatagramPullTimestampMillis;
            if (j29 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(63, j29);
            }
            SatelliteOutgoingDatagram[] satelliteOutgoingDatagramArr = this.satelliteOutgoingDatagram;
            if (satelliteOutgoingDatagramArr != null && satelliteOutgoingDatagramArr.length > 0) {
                int i35 = 0;
                while (true) {
                    SatelliteOutgoingDatagram[] satelliteOutgoingDatagramArr2 = this.satelliteOutgoingDatagram;
                    if (i35 >= satelliteOutgoingDatagramArr2.length) {
                        break;
                    }
                    SatelliteOutgoingDatagram satelliteOutgoingDatagram = satelliteOutgoingDatagramArr2[i35];
                    if (satelliteOutgoingDatagram != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(64, satelliteOutgoingDatagram);
                    }
                    i35++;
                }
            }
            long j30 = this.satelliteOutgoingDatagramPullTimestampMillis;
            if (j30 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(65, j30);
            }
            SatelliteProvision[] satelliteProvisionArr = this.satelliteProvision;
            if (satelliteProvisionArr != null && satelliteProvisionArr.length > 0) {
                int i36 = 0;
                while (true) {
                    SatelliteProvision[] satelliteProvisionArr2 = this.satelliteProvision;
                    if (i36 >= satelliteProvisionArr2.length) {
                        break;
                    }
                    SatelliteProvision satelliteProvision = satelliteProvisionArr2[i36];
                    if (satelliteProvision != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(66, satelliteProvision);
                    }
                    i36++;
                }
            }
            long j31 = this.satelliteProvisionPullTimestampMillis;
            if (j31 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(67, j31);
            }
            SatelliteSosMessageRecommender[] satelliteSosMessageRecommenderArr = this.satelliteSosMessageRecommender;
            if (satelliteSosMessageRecommenderArr != null && satelliteSosMessageRecommenderArr.length > 0) {
                int i37 = 0;
                while (true) {
                    SatelliteSosMessageRecommender[] satelliteSosMessageRecommenderArr2 = this.satelliteSosMessageRecommender;
                    if (i37 >= satelliteSosMessageRecommenderArr2.length) {
                        break;
                    }
                    SatelliteSosMessageRecommender satelliteSosMessageRecommender = satelliteSosMessageRecommenderArr2[i37];
                    if (satelliteSosMessageRecommender != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(68, satelliteSosMessageRecommender);
                    }
                    i37++;
                }
            }
            long j32 = this.satelliteSosMessageRecommenderPullTimestampMillis;
            if (j32 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(69, j32);
            }
            DataNetworkValidation[] dataNetworkValidationArr = this.dataNetworkValidation;
            if (dataNetworkValidationArr != null && dataNetworkValidationArr.length > 0) {
                int i38 = 0;
                while (true) {
                    DataNetworkValidation[] dataNetworkValidationArr2 = this.dataNetworkValidation;
                    if (i38 >= dataNetworkValidationArr2.length) {
                        break;
                    }
                    DataNetworkValidation dataNetworkValidation = dataNetworkValidationArr2[i38];
                    if (dataNetworkValidation != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(70, dataNetworkValidation);
                    }
                    i38++;
                }
            }
            long j33 = this.dataNetworkValidationPullTimestampMillis;
            if (j33 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(71, j33);
            }
            CarrierRoamingSatelliteSession[] carrierRoamingSatelliteSessionArr = this.carrierRoamingSatelliteSession;
            if (carrierRoamingSatelliteSessionArr != null && carrierRoamingSatelliteSessionArr.length > 0) {
                int i39 = 0;
                while (true) {
                    CarrierRoamingSatelliteSession[] carrierRoamingSatelliteSessionArr2 = this.carrierRoamingSatelliteSession;
                    if (i39 >= carrierRoamingSatelliteSessionArr2.length) {
                        break;
                    }
                    CarrierRoamingSatelliteSession carrierRoamingSatelliteSession = carrierRoamingSatelliteSessionArr2[i39];
                    if (carrierRoamingSatelliteSession != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(72, carrierRoamingSatelliteSession);
                    }
                    i39++;
                }
            }
            long j34 = this.carrierRoamingSatelliteSessionPullTimestampMillis;
            if (j34 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(73, j34);
            }
            CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStatsArr = this.carrierRoamingSatelliteControllerStats;
            if (carrierRoamingSatelliteControllerStatsArr != null && carrierRoamingSatelliteControllerStatsArr.length > 0) {
                int i40 = 0;
                while (true) {
                    CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStatsArr2 = this.carrierRoamingSatelliteControllerStats;
                    if (i40 >= carrierRoamingSatelliteControllerStatsArr2.length) {
                        break;
                    }
                    CarrierRoamingSatelliteControllerStats carrierRoamingSatelliteControllerStats = carrierRoamingSatelliteControllerStatsArr2[i40];
                    if (carrierRoamingSatelliteControllerStats != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(74, carrierRoamingSatelliteControllerStats);
                    }
                    i40++;
                }
            }
            long j35 = this.carrierRoamingSatelliteControllerStatsPullTimestampMillis;
            if (j35 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(75, j35);
            }
            SatelliteEntitlement[] satelliteEntitlementArr = this.satelliteEntitlement;
            if (satelliteEntitlementArr != null && satelliteEntitlementArr.length > 0) {
                int i41 = 0;
                while (true) {
                    SatelliteEntitlement[] satelliteEntitlementArr2 = this.satelliteEntitlement;
                    if (i41 >= satelliteEntitlementArr2.length) {
                        break;
                    }
                    SatelliteEntitlement satelliteEntitlement = satelliteEntitlementArr2[i41];
                    if (satelliteEntitlement != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(76, satelliteEntitlement);
                    }
                    i41++;
                }
            }
            long j36 = this.satelliteEntitlementPullTimestampMillis;
            if (j36 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(77, j36);
            }
            SatelliteConfigUpdater[] satelliteConfigUpdaterArr = this.satelliteConfigUpdater;
            if (satelliteConfigUpdaterArr != null && satelliteConfigUpdaterArr.length > 0) {
                int i42 = 0;
                while (true) {
                    SatelliteConfigUpdater[] satelliteConfigUpdaterArr2 = this.satelliteConfigUpdater;
                    if (i42 >= satelliteConfigUpdaterArr2.length) {
                        break;
                    }
                    SatelliteConfigUpdater satelliteConfigUpdater = satelliteConfigUpdaterArr2[i42];
                    if (satelliteConfigUpdater != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(78, satelliteConfigUpdater);
                    }
                    i42++;
                }
            }
            long j37 = this.satelliteConfigUpdaterPullTimestampMillis;
            if (j37 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(79, j37);
            }
            SatelliteAccessController[] satelliteAccessControllerArr = this.satelliteAccessController;
            if (satelliteAccessControllerArr != null && satelliteAccessControllerArr.length > 0) {
                while (true) {
                    SatelliteAccessController[] satelliteAccessControllerArr2 = this.satelliteAccessController;
                    if (i >= satelliteAccessControllerArr2.length) {
                        break;
                    }
                    SatelliteAccessController satelliteAccessController = satelliteAccessControllerArr2[i];
                    if (satelliteAccessController != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(80, satelliteAccessController);
                    }
                    i++;
                }
            }
            long j38 = this.satelliteAccessControllerPullTimestampMillis;
            return j38 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(81, j38) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public PersistAtoms mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 10:
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                        VoiceCallRatUsage[] voiceCallRatUsageArr = this.voiceCallRatUsage;
                        int length = voiceCallRatUsageArr == null ? 0 : voiceCallRatUsageArr.length;
                        int i = repeatedFieldArrayLength + length;
                        VoiceCallRatUsage[] voiceCallRatUsageArr2 = new VoiceCallRatUsage[i];
                        if (length != 0) {
                            System.arraycopy(voiceCallRatUsageArr, 0, voiceCallRatUsageArr2, 0, length);
                        }
                        while (length < i - 1) {
                            VoiceCallRatUsage voiceCallRatUsage = new VoiceCallRatUsage();
                            voiceCallRatUsageArr2[length] = voiceCallRatUsage;
                            codedInputByteBufferNano.readMessage(voiceCallRatUsage);
                            codedInputByteBufferNano.readTag();
                            length++;
                        }
                        VoiceCallRatUsage voiceCallRatUsage2 = new VoiceCallRatUsage();
                        voiceCallRatUsageArr2[length] = voiceCallRatUsage2;
                        codedInputByteBufferNano.readMessage(voiceCallRatUsage2);
                        this.voiceCallRatUsage = voiceCallRatUsageArr2;
                        break;
                    case 16:
                        this.voiceCallRatUsagePullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 26:
                        int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                        VoiceCallSession[] voiceCallSessionArr = this.voiceCallSession;
                        int length2 = voiceCallSessionArr == null ? 0 : voiceCallSessionArr.length;
                        int i2 = repeatedFieldArrayLength2 + length2;
                        VoiceCallSession[] voiceCallSessionArr2 = new VoiceCallSession[i2];
                        if (length2 != 0) {
                            System.arraycopy(voiceCallSessionArr, 0, voiceCallSessionArr2, 0, length2);
                        }
                        while (length2 < i2 - 1) {
                            VoiceCallSession voiceCallSession = new VoiceCallSession();
                            voiceCallSessionArr2[length2] = voiceCallSession;
                            codedInputByteBufferNano.readMessage(voiceCallSession);
                            codedInputByteBufferNano.readTag();
                            length2++;
                        }
                        VoiceCallSession voiceCallSession2 = new VoiceCallSession();
                        voiceCallSessionArr2[length2] = voiceCallSession2;
                        codedInputByteBufferNano.readMessage(voiceCallSession2);
                        this.voiceCallSession = voiceCallSessionArr2;
                        break;
                    case 32:
                        this.voiceCallSessionPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 42:
                        int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                        IncomingSms[] incomingSmsArr = this.incomingSms;
                        int length3 = incomingSmsArr == null ? 0 : incomingSmsArr.length;
                        int i3 = repeatedFieldArrayLength3 + length3;
                        IncomingSms[] incomingSmsArr2 = new IncomingSms[i3];
                        if (length3 != 0) {
                            System.arraycopy(incomingSmsArr, 0, incomingSmsArr2, 0, length3);
                        }
                        while (length3 < i3 - 1) {
                            IncomingSms incomingSms = new IncomingSms();
                            incomingSmsArr2[length3] = incomingSms;
                            codedInputByteBufferNano.readMessage(incomingSms);
                            codedInputByteBufferNano.readTag();
                            length3++;
                        }
                        IncomingSms incomingSms2 = new IncomingSms();
                        incomingSmsArr2[length3] = incomingSms2;
                        codedInputByteBufferNano.readMessage(incomingSms2);
                        this.incomingSms = incomingSmsArr2;
                        break;
                    case 48:
                        this.incomingSmsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 58:
                        int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                        OutgoingSms[] outgoingSmsArr = this.outgoingSms;
                        int length4 = outgoingSmsArr == null ? 0 : outgoingSmsArr.length;
                        int i4 = repeatedFieldArrayLength4 + length4;
                        OutgoingSms[] outgoingSmsArr2 = new OutgoingSms[i4];
                        if (length4 != 0) {
                            System.arraycopy(outgoingSmsArr, 0, outgoingSmsArr2, 0, length4);
                        }
                        while (length4 < i4 - 1) {
                            OutgoingSms outgoingSms = new OutgoingSms();
                            outgoingSmsArr2[length4] = outgoingSms;
                            codedInputByteBufferNano.readMessage(outgoingSms);
                            codedInputByteBufferNano.readTag();
                            length4++;
                        }
                        OutgoingSms outgoingSms2 = new OutgoingSms();
                        outgoingSmsArr2[length4] = outgoingSms2;
                        codedInputByteBufferNano.readMessage(outgoingSms2);
                        this.outgoingSms = outgoingSmsArr2;
                        break;
                    case 64:
                        this.outgoingSmsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case RadioNVItems.RIL_NV_LTE_SCAN_PRIORITY_25 /* 74 */:
                        int repeatedFieldArrayLength5 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 74);
                        CarrierIdMismatch[] carrierIdMismatchArr = this.carrierIdMismatch;
                        int length5 = carrierIdMismatchArr == null ? 0 : carrierIdMismatchArr.length;
                        int i5 = repeatedFieldArrayLength5 + length5;
                        CarrierIdMismatch[] carrierIdMismatchArr2 = new CarrierIdMismatch[i5];
                        if (length5 != 0) {
                            System.arraycopy(carrierIdMismatchArr, 0, carrierIdMismatchArr2, 0, length5);
                        }
                        while (length5 < i5 - 1) {
                            CarrierIdMismatch carrierIdMismatch = new CarrierIdMismatch();
                            carrierIdMismatchArr2[length5] = carrierIdMismatch;
                            codedInputByteBufferNano.readMessage(carrierIdMismatch);
                            codedInputByteBufferNano.readTag();
                            length5++;
                        }
                        CarrierIdMismatch carrierIdMismatch2 = new CarrierIdMismatch();
                        carrierIdMismatchArr2[length5] = carrierIdMismatch2;
                        codedInputByteBufferNano.readMessage(carrierIdMismatch2);
                        this.carrierIdMismatch = carrierIdMismatchArr2;
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.carrierIdTableVersion = codedInputByteBufferNano.readInt32();
                        break;
                    case 90:
                        int repeatedFieldArrayLength6 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 90);
                        DataCallSession[] dataCallSessionArr = this.dataCallSession;
                        int length6 = dataCallSessionArr == null ? 0 : dataCallSessionArr.length;
                        int i6 = repeatedFieldArrayLength6 + length6;
                        DataCallSession[] dataCallSessionArr2 = new DataCallSession[i6];
                        if (length6 != 0) {
                            System.arraycopy(dataCallSessionArr, 0, dataCallSessionArr2, 0, length6);
                        }
                        while (length6 < i6 - 1) {
                            DataCallSession dataCallSession = new DataCallSession();
                            dataCallSessionArr2[length6] = dataCallSession;
                            codedInputByteBufferNano.readMessage(dataCallSession);
                            codedInputByteBufferNano.readTag();
                            length6++;
                        }
                        DataCallSession dataCallSession2 = new DataCallSession();
                        dataCallSessionArr2[length6] = dataCallSession2;
                        codedInputByteBufferNano.readMessage(dataCallSession2);
                        this.dataCallSession = dataCallSessionArr2;
                        break;
                    case 96:
                        this.dataCallSessionPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 106:
                        int repeatedFieldArrayLength7 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 106);
                        CellularServiceState[] cellularServiceStateArr = this.cellularServiceState;
                        int length7 = cellularServiceStateArr == null ? 0 : cellularServiceStateArr.length;
                        int i7 = repeatedFieldArrayLength7 + length7;
                        CellularServiceState[] cellularServiceStateArr2 = new CellularServiceState[i7];
                        if (length7 != 0) {
                            System.arraycopy(cellularServiceStateArr, 0, cellularServiceStateArr2, 0, length7);
                        }
                        while (length7 < i7 - 1) {
                            CellularServiceState cellularServiceState = new CellularServiceState();
                            cellularServiceStateArr2[length7] = cellularServiceState;
                            codedInputByteBufferNano.readMessage(cellularServiceState);
                            codedInputByteBufferNano.readTag();
                            length7++;
                        }
                        CellularServiceState cellularServiceState2 = new CellularServiceState();
                        cellularServiceStateArr2[length7] = cellularServiceState2;
                        codedInputByteBufferNano.readMessage(cellularServiceState2);
                        this.cellularServiceState = cellularServiceStateArr2;
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                        this.cellularServiceStatePullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_AUTH_FAILURE_ON_EMERGENCY_CALL /* 122 */:
                        int repeatedFieldArrayLength8 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_AUTH_FAILURE_ON_EMERGENCY_CALL);
                        CellularDataServiceSwitch[] cellularDataServiceSwitchArr = this.cellularDataServiceSwitch;
                        int length8 = cellularDataServiceSwitchArr == null ? 0 : cellularDataServiceSwitchArr.length;
                        int i8 = repeatedFieldArrayLength8 + length8;
                        CellularDataServiceSwitch[] cellularDataServiceSwitchArr2 = new CellularDataServiceSwitch[i8];
                        if (length8 != 0) {
                            System.arraycopy(cellularDataServiceSwitchArr, 0, cellularDataServiceSwitchArr2, 0, length8);
                        }
                        while (length8 < i8 - 1) {
                            CellularDataServiceSwitch cellularDataServiceSwitch = new CellularDataServiceSwitch();
                            cellularDataServiceSwitchArr2[length8] = cellularDataServiceSwitch;
                            codedInputByteBufferNano.readMessage(cellularDataServiceSwitch);
                            codedInputByteBufferNano.readTag();
                            length8++;
                        }
                        CellularDataServiceSwitch cellularDataServiceSwitch2 = new CellularDataServiceSwitch();
                        cellularDataServiceSwitchArr2[length8] = cellularDataServiceSwitch2;
                        codedInputByteBufferNano.readMessage(cellularDataServiceSwitch2);
                        this.cellularDataServiceSwitch = cellularDataServiceSwitchArr2;
                        break;
                    case 128:
                        this.cellularDataServiceSwitchPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 138:
                        int repeatedFieldArrayLength9 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 138);
                        ImsRegistrationTermination[] imsRegistrationTerminationArr = this.imsRegistrationTermination;
                        int length9 = imsRegistrationTerminationArr == null ? 0 : imsRegistrationTerminationArr.length;
                        int i9 = repeatedFieldArrayLength9 + length9;
                        ImsRegistrationTermination[] imsRegistrationTerminationArr2 = new ImsRegistrationTermination[i9];
                        if (length9 != 0) {
                            System.arraycopy(imsRegistrationTerminationArr, 0, imsRegistrationTerminationArr2, 0, length9);
                        }
                        while (length9 < i9 - 1) {
                            ImsRegistrationTermination imsRegistrationTermination = new ImsRegistrationTermination();
                            imsRegistrationTerminationArr2[length9] = imsRegistrationTermination;
                            codedInputByteBufferNano.readMessage(imsRegistrationTermination);
                            codedInputByteBufferNano.readTag();
                            length9++;
                        }
                        ImsRegistrationTermination imsRegistrationTermination2 = new ImsRegistrationTermination();
                        imsRegistrationTerminationArr2[length9] = imsRegistrationTermination2;
                        codedInputByteBufferNano.readMessage(imsRegistrationTermination2);
                        this.imsRegistrationTermination = imsRegistrationTerminationArr2;
                        break;
                    case 144:
                        this.imsRegistrationTerminationPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 154:
                        int repeatedFieldArrayLength10 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 154);
                        ImsRegistrationStats[] imsRegistrationStatsArr = this.imsRegistrationStats;
                        int length10 = imsRegistrationStatsArr == null ? 0 : imsRegistrationStatsArr.length;
                        int i10 = repeatedFieldArrayLength10 + length10;
                        ImsRegistrationStats[] imsRegistrationStatsArr2 = new ImsRegistrationStats[i10];
                        if (length10 != 0) {
                            System.arraycopy(imsRegistrationStatsArr, 0, imsRegistrationStatsArr2, 0, length10);
                        }
                        while (length10 < i10 - 1) {
                            ImsRegistrationStats imsRegistrationStats = new ImsRegistrationStats();
                            imsRegistrationStatsArr2[length10] = imsRegistrationStats;
                            codedInputByteBufferNano.readMessage(imsRegistrationStats);
                            codedInputByteBufferNano.readTag();
                            length10++;
                        }
                        ImsRegistrationStats imsRegistrationStats2 = new ImsRegistrationStats();
                        imsRegistrationStatsArr2[length10] = imsRegistrationStats2;
                        codedInputByteBufferNano.readMessage(imsRegistrationStats2);
                        this.imsRegistrationStats = imsRegistrationStatsArr2;
                        break;
                    case SmsMessage.MAX_USER_DATA_SEPTETS /* 160 */:
                        this.imsRegistrationStatsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 170:
                        this.buildFingerprint = codedInputByteBufferNano.readString();
                        break;
                    case 178:
                        int repeatedFieldArrayLength11 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 178);
                        NetworkRequests[] networkRequestsArr = this.networkRequests;
                        int length11 = networkRequestsArr == null ? 0 : networkRequestsArr.length;
                        int i11 = repeatedFieldArrayLength11 + length11;
                        NetworkRequests[] networkRequestsArr2 = new NetworkRequests[i11];
                        if (length11 != 0) {
                            System.arraycopy(networkRequestsArr, 0, networkRequestsArr2, 0, length11);
                        }
                        while (length11 < i11 - 1) {
                            NetworkRequests networkRequests = new NetworkRequests();
                            networkRequestsArr2[length11] = networkRequests;
                            codedInputByteBufferNano.readMessage(networkRequests);
                            codedInputByteBufferNano.readTag();
                            length11++;
                        }
                        NetworkRequests networkRequests2 = new NetworkRequests();
                        networkRequestsArr2[length11] = networkRequests2;
                        codedInputByteBufferNano.readMessage(networkRequests2);
                        this.networkRequests = networkRequestsArr2;
                        break;
                    case 184:
                        this.networkRequestsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 194:
                        int repeatedFieldArrayLength12 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 194);
                        ImsRegistrationFeatureTagStats[] imsRegistrationFeatureTagStatsArr = this.imsRegistrationFeatureTagStats;
                        int length12 = imsRegistrationFeatureTagStatsArr == null ? 0 : imsRegistrationFeatureTagStatsArr.length;
                        int i12 = repeatedFieldArrayLength12 + length12;
                        ImsRegistrationFeatureTagStats[] imsRegistrationFeatureTagStatsArr2 = new ImsRegistrationFeatureTagStats[i12];
                        if (length12 != 0) {
                            System.arraycopy(imsRegistrationFeatureTagStatsArr, 0, imsRegistrationFeatureTagStatsArr2, 0, length12);
                        }
                        while (length12 < i12 - 1) {
                            ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats = new ImsRegistrationFeatureTagStats();
                            imsRegistrationFeatureTagStatsArr2[length12] = imsRegistrationFeatureTagStats;
                            codedInputByteBufferNano.readMessage(imsRegistrationFeatureTagStats);
                            codedInputByteBufferNano.readTag();
                            length12++;
                        }
                        ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats2 = new ImsRegistrationFeatureTagStats();
                        imsRegistrationFeatureTagStatsArr2[length12] = imsRegistrationFeatureTagStats2;
                        codedInputByteBufferNano.readMessage(imsRegistrationFeatureTagStats2);
                        this.imsRegistrationFeatureTagStats = imsRegistrationFeatureTagStatsArr2;
                        break;
                    case ImsRttTextHandler.MAX_BUFFERING_DELAY_MILLIS /* 200 */:
                        this.imsRegistrationFeatureTagStatsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 210:
                        int repeatedFieldArrayLength13 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 210);
                        RcsClientProvisioningStats[] rcsClientProvisioningStatsArr = this.rcsClientProvisioningStats;
                        int length13 = rcsClientProvisioningStatsArr == null ? 0 : rcsClientProvisioningStatsArr.length;
                        int i13 = repeatedFieldArrayLength13 + length13;
                        RcsClientProvisioningStats[] rcsClientProvisioningStatsArr2 = new RcsClientProvisioningStats[i13];
                        if (length13 != 0) {
                            System.arraycopy(rcsClientProvisioningStatsArr, 0, rcsClientProvisioningStatsArr2, 0, length13);
                        }
                        while (length13 < i13 - 1) {
                            RcsClientProvisioningStats rcsClientProvisioningStats = new RcsClientProvisioningStats();
                            rcsClientProvisioningStatsArr2[length13] = rcsClientProvisioningStats;
                            codedInputByteBufferNano.readMessage(rcsClientProvisioningStats);
                            codedInputByteBufferNano.readTag();
                            length13++;
                        }
                        RcsClientProvisioningStats rcsClientProvisioningStats2 = new RcsClientProvisioningStats();
                        rcsClientProvisioningStatsArr2[length13] = rcsClientProvisioningStats2;
                        codedInputByteBufferNano.readMessage(rcsClientProvisioningStats2);
                        this.rcsClientProvisioningStats = rcsClientProvisioningStatsArr2;
                        break;
                    case 216:
                        this.rcsClientProvisioningStatsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 226:
                        int repeatedFieldArrayLength14 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 226);
                        RcsAcsProvisioningStats[] rcsAcsProvisioningStatsArr = this.rcsAcsProvisioningStats;
                        int length14 = rcsAcsProvisioningStatsArr == null ? 0 : rcsAcsProvisioningStatsArr.length;
                        int i14 = repeatedFieldArrayLength14 + length14;
                        RcsAcsProvisioningStats[] rcsAcsProvisioningStatsArr2 = new RcsAcsProvisioningStats[i14];
                        if (length14 != 0) {
                            System.arraycopy(rcsAcsProvisioningStatsArr, 0, rcsAcsProvisioningStatsArr2, 0, length14);
                        }
                        while (length14 < i14 - 1) {
                            RcsAcsProvisioningStats rcsAcsProvisioningStats = new RcsAcsProvisioningStats();
                            rcsAcsProvisioningStatsArr2[length14] = rcsAcsProvisioningStats;
                            codedInputByteBufferNano.readMessage(rcsAcsProvisioningStats);
                            codedInputByteBufferNano.readTag();
                            length14++;
                        }
                        RcsAcsProvisioningStats rcsAcsProvisioningStats2 = new RcsAcsProvisioningStats();
                        rcsAcsProvisioningStatsArr2[length14] = rcsAcsProvisioningStats2;
                        codedInputByteBufferNano.readMessage(rcsAcsProvisioningStats2);
                        this.rcsAcsProvisioningStats = rcsAcsProvisioningStatsArr2;
                        break;
                    case 232:
                        this.rcsAcsProvisioningStatsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 242:
                        int repeatedFieldArrayLength15 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 242);
                        SipDelegateStats[] sipDelegateStatsArr = this.sipDelegateStats;
                        int length15 = sipDelegateStatsArr == null ? 0 : sipDelegateStatsArr.length;
                        int i15 = repeatedFieldArrayLength15 + length15;
                        SipDelegateStats[] sipDelegateStatsArr2 = new SipDelegateStats[i15];
                        if (length15 != 0) {
                            System.arraycopy(sipDelegateStatsArr, 0, sipDelegateStatsArr2, 0, length15);
                        }
                        while (length15 < i15 - 1) {
                            SipDelegateStats sipDelegateStats = new SipDelegateStats();
                            sipDelegateStatsArr2[length15] = sipDelegateStats;
                            codedInputByteBufferNano.readMessage(sipDelegateStats);
                            codedInputByteBufferNano.readTag();
                            length15++;
                        }
                        SipDelegateStats sipDelegateStats2 = new SipDelegateStats();
                        sipDelegateStatsArr2[length15] = sipDelegateStats2;
                        codedInputByteBufferNano.readMessage(sipDelegateStats2);
                        this.sipDelegateStats = sipDelegateStatsArr2;
                        break;
                    case 248:
                        this.sipDelegateStatsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case CallFailCause.RADIO_RELEASE_NORMAL /* 258 */:
                        int repeatedFieldArrayLength16 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, CallFailCause.RADIO_RELEASE_NORMAL);
                        SipTransportFeatureTagStats[] sipTransportFeatureTagStatsArr = this.sipTransportFeatureTagStats;
                        int length16 = sipTransportFeatureTagStatsArr == null ? 0 : sipTransportFeatureTagStatsArr.length;
                        int i16 = repeatedFieldArrayLength16 + length16;
                        SipTransportFeatureTagStats[] sipTransportFeatureTagStatsArr2 = new SipTransportFeatureTagStats[i16];
                        if (length16 != 0) {
                            System.arraycopy(sipTransportFeatureTagStatsArr, 0, sipTransportFeatureTagStatsArr2, 0, length16);
                        }
                        while (length16 < i16 - 1) {
                            SipTransportFeatureTagStats sipTransportFeatureTagStats = new SipTransportFeatureTagStats();
                            sipTransportFeatureTagStatsArr2[length16] = sipTransportFeatureTagStats;
                            codedInputByteBufferNano.readMessage(sipTransportFeatureTagStats);
                            codedInputByteBufferNano.readTag();
                            length16++;
                        }
                        SipTransportFeatureTagStats sipTransportFeatureTagStats2 = new SipTransportFeatureTagStats();
                        sipTransportFeatureTagStatsArr2[length16] = sipTransportFeatureTagStats2;
                        codedInputByteBufferNano.readMessage(sipTransportFeatureTagStats2);
                        this.sipTransportFeatureTagStats = sipTransportFeatureTagStatsArr2;
                        break;
                    case 264:
                        this.sipTransportFeatureTagStatsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 274:
                        int repeatedFieldArrayLength17 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 274);
                        SipMessageResponse[] sipMessageResponseArr = this.sipMessageResponse;
                        int length17 = sipMessageResponseArr == null ? 0 : sipMessageResponseArr.length;
                        int i17 = repeatedFieldArrayLength17 + length17;
                        SipMessageResponse[] sipMessageResponseArr2 = new SipMessageResponse[i17];
                        if (length17 != 0) {
                            System.arraycopy(sipMessageResponseArr, 0, sipMessageResponseArr2, 0, length17);
                        }
                        while (length17 < i17 - 1) {
                            SipMessageResponse sipMessageResponse = new SipMessageResponse();
                            sipMessageResponseArr2[length17] = sipMessageResponse;
                            codedInputByteBufferNano.readMessage(sipMessageResponse);
                            codedInputByteBufferNano.readTag();
                            length17++;
                        }
                        SipMessageResponse sipMessageResponse2 = new SipMessageResponse();
                        sipMessageResponseArr2[length17] = sipMessageResponse2;
                        codedInputByteBufferNano.readMessage(sipMessageResponse2);
                        this.sipMessageResponse = sipMessageResponseArr2;
                        break;
                    case 280:
                        this.sipMessageResponsePullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 290:
                        int repeatedFieldArrayLength18 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 290);
                        SipTransportSession[] sipTransportSessionArr = this.sipTransportSession;
                        int length18 = sipTransportSessionArr == null ? 0 : sipTransportSessionArr.length;
                        int i18 = repeatedFieldArrayLength18 + length18;
                        SipTransportSession[] sipTransportSessionArr2 = new SipTransportSession[i18];
                        if (length18 != 0) {
                            System.arraycopy(sipTransportSessionArr, 0, sipTransportSessionArr2, 0, length18);
                        }
                        while (length18 < i18 - 1) {
                            SipTransportSession sipTransportSession = new SipTransportSession();
                            sipTransportSessionArr2[length18] = sipTransportSession;
                            codedInputByteBufferNano.readMessage(sipTransportSession);
                            codedInputByteBufferNano.readTag();
                            length18++;
                        }
                        SipTransportSession sipTransportSession2 = new SipTransportSession();
                        sipTransportSessionArr2[length18] = sipTransportSession2;
                        codedInputByteBufferNano.readMessage(sipTransportSession2);
                        this.sipTransportSession = sipTransportSessionArr2;
                        break;
                    case 296:
                        this.sipTransportSessionPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 306:
                        int repeatedFieldArrayLength19 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 306);
                        ImsDedicatedBearerListenerEvent[] imsDedicatedBearerListenerEventArr = this.imsDedicatedBearerListenerEvent;
                        int length19 = imsDedicatedBearerListenerEventArr == null ? 0 : imsDedicatedBearerListenerEventArr.length;
                        int i19 = repeatedFieldArrayLength19 + length19;
                        ImsDedicatedBearerListenerEvent[] imsDedicatedBearerListenerEventArr2 = new ImsDedicatedBearerListenerEvent[i19];
                        if (length19 != 0) {
                            System.arraycopy(imsDedicatedBearerListenerEventArr, 0, imsDedicatedBearerListenerEventArr2, 0, length19);
                        }
                        while (length19 < i19 - 1) {
                            ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent = new ImsDedicatedBearerListenerEvent();
                            imsDedicatedBearerListenerEventArr2[length19] = imsDedicatedBearerListenerEvent;
                            codedInputByteBufferNano.readMessage(imsDedicatedBearerListenerEvent);
                            codedInputByteBufferNano.readTag();
                            length19++;
                        }
                        ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent2 = new ImsDedicatedBearerListenerEvent();
                        imsDedicatedBearerListenerEventArr2[length19] = imsDedicatedBearerListenerEvent2;
                        codedInputByteBufferNano.readMessage(imsDedicatedBearerListenerEvent2);
                        this.imsDedicatedBearerListenerEvent = imsDedicatedBearerListenerEventArr2;
                        break;
                    case 312:
                        this.imsDedicatedBearerListenerEventPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 322:
                        int repeatedFieldArrayLength20 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 322);
                        ImsDedicatedBearerEvent[] imsDedicatedBearerEventArr = this.imsDedicatedBearerEvent;
                        int length20 = imsDedicatedBearerEventArr == null ? 0 : imsDedicatedBearerEventArr.length;
                        int i20 = repeatedFieldArrayLength20 + length20;
                        ImsDedicatedBearerEvent[] imsDedicatedBearerEventArr2 = new ImsDedicatedBearerEvent[i20];
                        if (length20 != 0) {
                            System.arraycopy(imsDedicatedBearerEventArr, 0, imsDedicatedBearerEventArr2, 0, length20);
                        }
                        while (length20 < i20 - 1) {
                            ImsDedicatedBearerEvent imsDedicatedBearerEvent = new ImsDedicatedBearerEvent();
                            imsDedicatedBearerEventArr2[length20] = imsDedicatedBearerEvent;
                            codedInputByteBufferNano.readMessage(imsDedicatedBearerEvent);
                            codedInputByteBufferNano.readTag();
                            length20++;
                        }
                        ImsDedicatedBearerEvent imsDedicatedBearerEvent2 = new ImsDedicatedBearerEvent();
                        imsDedicatedBearerEventArr2[length20] = imsDedicatedBearerEvent2;
                        codedInputByteBufferNano.readMessage(imsDedicatedBearerEvent2);
                        this.imsDedicatedBearerEvent = imsDedicatedBearerEventArr2;
                        break;
                    case 328:
                        this.imsDedicatedBearerEventPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 338:
                        int repeatedFieldArrayLength21 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 338);
                        ImsRegistrationServiceDescStats[] imsRegistrationServiceDescStatsArr = this.imsRegistrationServiceDescStats;
                        int length21 = imsRegistrationServiceDescStatsArr == null ? 0 : imsRegistrationServiceDescStatsArr.length;
                        int i21 = repeatedFieldArrayLength21 + length21;
                        ImsRegistrationServiceDescStats[] imsRegistrationServiceDescStatsArr2 = new ImsRegistrationServiceDescStats[i21];
                        if (length21 != 0) {
                            System.arraycopy(imsRegistrationServiceDescStatsArr, 0, imsRegistrationServiceDescStatsArr2, 0, length21);
                        }
                        while (length21 < i21 - 1) {
                            ImsRegistrationServiceDescStats imsRegistrationServiceDescStats = new ImsRegistrationServiceDescStats();
                            imsRegistrationServiceDescStatsArr2[length21] = imsRegistrationServiceDescStats;
                            codedInputByteBufferNano.readMessage(imsRegistrationServiceDescStats);
                            codedInputByteBufferNano.readTag();
                            length21++;
                        }
                        ImsRegistrationServiceDescStats imsRegistrationServiceDescStats2 = new ImsRegistrationServiceDescStats();
                        imsRegistrationServiceDescStatsArr2[length21] = imsRegistrationServiceDescStats2;
                        codedInputByteBufferNano.readMessage(imsRegistrationServiceDescStats2);
                        this.imsRegistrationServiceDescStats = imsRegistrationServiceDescStatsArr2;
                        break;
                    case 344:
                        this.imsRegistrationServiceDescStatsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 354:
                        int repeatedFieldArrayLength22 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 354);
                        UceEventStats[] uceEventStatsArr = this.uceEventStats;
                        int length22 = uceEventStatsArr == null ? 0 : uceEventStatsArr.length;
                        int i22 = repeatedFieldArrayLength22 + length22;
                        UceEventStats[] uceEventStatsArr2 = new UceEventStats[i22];
                        if (length22 != 0) {
                            System.arraycopy(uceEventStatsArr, 0, uceEventStatsArr2, 0, length22);
                        }
                        while (length22 < i22 - 1) {
                            UceEventStats uceEventStats = new UceEventStats();
                            uceEventStatsArr2[length22] = uceEventStats;
                            codedInputByteBufferNano.readMessage(uceEventStats);
                            codedInputByteBufferNano.readTag();
                            length22++;
                        }
                        UceEventStats uceEventStats2 = new UceEventStats();
                        uceEventStatsArr2[length22] = uceEventStats2;
                        codedInputByteBufferNano.readMessage(uceEventStats2);
                        this.uceEventStats = uceEventStatsArr2;
                        break;
                    case 360:
                        this.uceEventStatsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 370:
                        int repeatedFieldArrayLength23 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 370);
                        PresenceNotifyEvent[] presenceNotifyEventArr = this.presenceNotifyEvent;
                        int length23 = presenceNotifyEventArr == null ? 0 : presenceNotifyEventArr.length;
                        int i23 = repeatedFieldArrayLength23 + length23;
                        PresenceNotifyEvent[] presenceNotifyEventArr2 = new PresenceNotifyEvent[i23];
                        if (length23 != 0) {
                            System.arraycopy(presenceNotifyEventArr, 0, presenceNotifyEventArr2, 0, length23);
                        }
                        while (length23 < i23 - 1) {
                            PresenceNotifyEvent presenceNotifyEvent = new PresenceNotifyEvent();
                            presenceNotifyEventArr2[length23] = presenceNotifyEvent;
                            codedInputByteBufferNano.readMessage(presenceNotifyEvent);
                            codedInputByteBufferNano.readTag();
                            length23++;
                        }
                        PresenceNotifyEvent presenceNotifyEvent2 = new PresenceNotifyEvent();
                        presenceNotifyEventArr2[length23] = presenceNotifyEvent2;
                        codedInputByteBufferNano.readMessage(presenceNotifyEvent2);
                        this.presenceNotifyEvent = presenceNotifyEventArr2;
                        break;
                    case 376:
                        this.presenceNotifyEventPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 386:
                        int repeatedFieldArrayLength24 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 386);
                        GbaEvent[] gbaEventArr = this.gbaEvent;
                        int length24 = gbaEventArr == null ? 0 : gbaEventArr.length;
                        int i24 = repeatedFieldArrayLength24 + length24;
                        GbaEvent[] gbaEventArr2 = new GbaEvent[i24];
                        if (length24 != 0) {
                            System.arraycopy(gbaEventArr, 0, gbaEventArr2, 0, length24);
                        }
                        while (length24 < i24 - 1) {
                            GbaEvent gbaEvent = new GbaEvent();
                            gbaEventArr2[length24] = gbaEvent;
                            codedInputByteBufferNano.readMessage(gbaEvent);
                            codedInputByteBufferNano.readTag();
                            length24++;
                        }
                        GbaEvent gbaEvent2 = new GbaEvent();
                        gbaEventArr2[length24] = gbaEvent2;
                        codedInputByteBufferNano.readMessage(gbaEvent2);
                        this.gbaEvent = gbaEventArr2;
                        break;
                    case 392:
                        this.gbaEventPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 402:
                        int repeatedFieldArrayLength25 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 402);
                        NetworkRequestsV2[] networkRequestsV2Arr = this.networkRequestsV2;
                        int length25 = networkRequestsV2Arr == null ? 0 : networkRequestsV2Arr.length;
                        int i25 = repeatedFieldArrayLength25 + length25;
                        NetworkRequestsV2[] networkRequestsV2Arr2 = new NetworkRequestsV2[i25];
                        if (length25 != 0) {
                            System.arraycopy(networkRequestsV2Arr, 0, networkRequestsV2Arr2, 0, length25);
                        }
                        while (length25 < i25 - 1) {
                            NetworkRequestsV2 networkRequestsV2 = new NetworkRequestsV2();
                            networkRequestsV2Arr2[length25] = networkRequestsV2;
                            codedInputByteBufferNano.readMessage(networkRequestsV2);
                            codedInputByteBufferNano.readTag();
                            length25++;
                        }
                        NetworkRequestsV2 networkRequestsV22 = new NetworkRequestsV2();
                        networkRequestsV2Arr2[length25] = networkRequestsV22;
                        codedInputByteBufferNano.readMessage(networkRequestsV22);
                        this.networkRequestsV2 = networkRequestsV2Arr2;
                        break;
                    case 408:
                        this.networkRequestsV2PullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 418:
                        int repeatedFieldArrayLength26 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 418);
                        UnmeteredNetworks[] unmeteredNetworksArr = this.unmeteredNetworks;
                        int length26 = unmeteredNetworksArr == null ? 0 : unmeteredNetworksArr.length;
                        int i26 = repeatedFieldArrayLength26 + length26;
                        UnmeteredNetworks[] unmeteredNetworksArr2 = new UnmeteredNetworks[i26];
                        if (length26 != 0) {
                            System.arraycopy(unmeteredNetworksArr, 0, unmeteredNetworksArr2, 0, length26);
                        }
                        while (length26 < i26 - 1) {
                            UnmeteredNetworks unmeteredNetworks = new UnmeteredNetworks();
                            unmeteredNetworksArr2[length26] = unmeteredNetworks;
                            codedInputByteBufferNano.readMessage(unmeteredNetworks);
                            codedInputByteBufferNano.readTag();
                            length26++;
                        }
                        UnmeteredNetworks unmeteredNetworks2 = new UnmeteredNetworks();
                        unmeteredNetworksArr2[length26] = unmeteredNetworks2;
                        codedInputByteBufferNano.readMessage(unmeteredNetworks2);
                        this.unmeteredNetworks = unmeteredNetworksArr2;
                        break;
                    case 426:
                        int repeatedFieldArrayLength27 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 426);
                        OutgoingShortCodeSms[] outgoingShortCodeSmsArr = this.outgoingShortCodeSms;
                        int length27 = outgoingShortCodeSmsArr == null ? 0 : outgoingShortCodeSmsArr.length;
                        int i27 = repeatedFieldArrayLength27 + length27;
                        OutgoingShortCodeSms[] outgoingShortCodeSmsArr2 = new OutgoingShortCodeSms[i27];
                        if (length27 != 0) {
                            System.arraycopy(outgoingShortCodeSmsArr, 0, outgoingShortCodeSmsArr2, 0, length27);
                        }
                        while (length27 < i27 - 1) {
                            OutgoingShortCodeSms outgoingShortCodeSms = new OutgoingShortCodeSms();
                            outgoingShortCodeSmsArr2[length27] = outgoingShortCodeSms;
                            codedInputByteBufferNano.readMessage(outgoingShortCodeSms);
                            codedInputByteBufferNano.readTag();
                            length27++;
                        }
                        OutgoingShortCodeSms outgoingShortCodeSms2 = new OutgoingShortCodeSms();
                        outgoingShortCodeSmsArr2[length27] = outgoingShortCodeSms2;
                        codedInputByteBufferNano.readMessage(outgoingShortCodeSms2);
                        this.outgoingShortCodeSms = outgoingShortCodeSmsArr2;
                        break;
                    case 432:
                        this.outgoingShortCodeSmsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 440:
                        this.autoDataSwitchToggleCount = codedInputByteBufferNano.readInt32();
                        break;
                    case 450:
                        int repeatedFieldArrayLength28 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 450);
                        EmergencyNumbersInfo[] emergencyNumbersInfoArr = this.emergencyNumbersInfo;
                        int length28 = emergencyNumbersInfoArr == null ? 0 : emergencyNumbersInfoArr.length;
                        int i28 = repeatedFieldArrayLength28 + length28;
                        EmergencyNumbersInfo[] emergencyNumbersInfoArr2 = new EmergencyNumbersInfo[i28];
                        if (length28 != 0) {
                            System.arraycopy(emergencyNumbersInfoArr, 0, emergencyNumbersInfoArr2, 0, length28);
                        }
                        while (length28 < i28 - 1) {
                            EmergencyNumbersInfo emergencyNumbersInfo = new EmergencyNumbersInfo();
                            emergencyNumbersInfoArr2[length28] = emergencyNumbersInfo;
                            codedInputByteBufferNano.readMessage(emergencyNumbersInfo);
                            codedInputByteBufferNano.readTag();
                            length28++;
                        }
                        EmergencyNumbersInfo emergencyNumbersInfo2 = new EmergencyNumbersInfo();
                        emergencyNumbersInfoArr2[length28] = emergencyNumbersInfo2;
                        codedInputByteBufferNano.readMessage(emergencyNumbersInfo2);
                        this.emergencyNumbersInfo = emergencyNumbersInfoArr2;
                        break;
                    case 456:
                        this.emergencyNumberPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 466:
                        int repeatedFieldArrayLength29 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 466);
                        SatelliteController[] satelliteControllerArr = this.satelliteController;
                        int length29 = satelliteControllerArr == null ? 0 : satelliteControllerArr.length;
                        int i29 = repeatedFieldArrayLength29 + length29;
                        SatelliteController[] satelliteControllerArr2 = new SatelliteController[i29];
                        if (length29 != 0) {
                            System.arraycopy(satelliteControllerArr, 0, satelliteControllerArr2, 0, length29);
                        }
                        while (length29 < i29 - 1) {
                            SatelliteController satelliteController = new SatelliteController();
                            satelliteControllerArr2[length29] = satelliteController;
                            codedInputByteBufferNano.readMessage(satelliteController);
                            codedInputByteBufferNano.readTag();
                            length29++;
                        }
                        SatelliteController satelliteController2 = new SatelliteController();
                        satelliteControllerArr2[length29] = satelliteController2;
                        codedInputByteBufferNano.readMessage(satelliteController2);
                        this.satelliteController = satelliteControllerArr2;
                        break;
                    case 472:
                        this.satelliteControllerPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 482:
                        int repeatedFieldArrayLength30 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 482);
                        SatelliteSession[] satelliteSessionArr = this.satelliteSession;
                        int length30 = satelliteSessionArr == null ? 0 : satelliteSessionArr.length;
                        int i30 = repeatedFieldArrayLength30 + length30;
                        SatelliteSession[] satelliteSessionArr2 = new SatelliteSession[i30];
                        if (length30 != 0) {
                            System.arraycopy(satelliteSessionArr, 0, satelliteSessionArr2, 0, length30);
                        }
                        while (length30 < i30 - 1) {
                            SatelliteSession satelliteSession = new SatelliteSession();
                            satelliteSessionArr2[length30] = satelliteSession;
                            codedInputByteBufferNano.readMessage(satelliteSession);
                            codedInputByteBufferNano.readTag();
                            length30++;
                        }
                        SatelliteSession satelliteSession2 = new SatelliteSession();
                        satelliteSessionArr2[length30] = satelliteSession2;
                        codedInputByteBufferNano.readMessage(satelliteSession2);
                        this.satelliteSession = satelliteSessionArr2;
                        break;
                    case 488:
                        this.satelliteSessionPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 498:
                        int repeatedFieldArrayLength31 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 498);
                        SatelliteIncomingDatagram[] satelliteIncomingDatagramArr = this.satelliteIncomingDatagram;
                        int length31 = satelliteIncomingDatagramArr == null ? 0 : satelliteIncomingDatagramArr.length;
                        int i31 = repeatedFieldArrayLength31 + length31;
                        SatelliteIncomingDatagram[] satelliteIncomingDatagramArr2 = new SatelliteIncomingDatagram[i31];
                        if (length31 != 0) {
                            System.arraycopy(satelliteIncomingDatagramArr, 0, satelliteIncomingDatagramArr2, 0, length31);
                        }
                        while (length31 < i31 - 1) {
                            SatelliteIncomingDatagram satelliteIncomingDatagram = new SatelliteIncomingDatagram();
                            satelliteIncomingDatagramArr2[length31] = satelliteIncomingDatagram;
                            codedInputByteBufferNano.readMessage(satelliteIncomingDatagram);
                            codedInputByteBufferNano.readTag();
                            length31++;
                        }
                        SatelliteIncomingDatagram satelliteIncomingDatagram2 = new SatelliteIncomingDatagram();
                        satelliteIncomingDatagramArr2[length31] = satelliteIncomingDatagram2;
                        codedInputByteBufferNano.readMessage(satelliteIncomingDatagram2);
                        this.satelliteIncomingDatagram = satelliteIncomingDatagramArr2;
                        break;
                    case 504:
                        this.satelliteIncomingDatagramPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 514:
                        int repeatedFieldArrayLength32 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 514);
                        SatelliteOutgoingDatagram[] satelliteOutgoingDatagramArr = this.satelliteOutgoingDatagram;
                        int length32 = satelliteOutgoingDatagramArr == null ? 0 : satelliteOutgoingDatagramArr.length;
                        int i32 = repeatedFieldArrayLength32 + length32;
                        SatelliteOutgoingDatagram[] satelliteOutgoingDatagramArr2 = new SatelliteOutgoingDatagram[i32];
                        if (length32 != 0) {
                            System.arraycopy(satelliteOutgoingDatagramArr, 0, satelliteOutgoingDatagramArr2, 0, length32);
                        }
                        while (length32 < i32 - 1) {
                            SatelliteOutgoingDatagram satelliteOutgoingDatagram = new SatelliteOutgoingDatagram();
                            satelliteOutgoingDatagramArr2[length32] = satelliteOutgoingDatagram;
                            codedInputByteBufferNano.readMessage(satelliteOutgoingDatagram);
                            codedInputByteBufferNano.readTag();
                            length32++;
                        }
                        SatelliteOutgoingDatagram satelliteOutgoingDatagram2 = new SatelliteOutgoingDatagram();
                        satelliteOutgoingDatagramArr2[length32] = satelliteOutgoingDatagram2;
                        codedInputByteBufferNano.readMessage(satelliteOutgoingDatagram2);
                        this.satelliteOutgoingDatagram = satelliteOutgoingDatagramArr2;
                        break;
                    case 520:
                        this.satelliteOutgoingDatagramPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 530:
                        int repeatedFieldArrayLength33 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 530);
                        SatelliteProvision[] satelliteProvisionArr = this.satelliteProvision;
                        int length33 = satelliteProvisionArr == null ? 0 : satelliteProvisionArr.length;
                        int i33 = repeatedFieldArrayLength33 + length33;
                        SatelliteProvision[] satelliteProvisionArr2 = new SatelliteProvision[i33];
                        if (length33 != 0) {
                            System.arraycopy(satelliteProvisionArr, 0, satelliteProvisionArr2, 0, length33);
                        }
                        while (length33 < i33 - 1) {
                            SatelliteProvision satelliteProvision = new SatelliteProvision();
                            satelliteProvisionArr2[length33] = satelliteProvision;
                            codedInputByteBufferNano.readMessage(satelliteProvision);
                            codedInputByteBufferNano.readTag();
                            length33++;
                        }
                        SatelliteProvision satelliteProvision2 = new SatelliteProvision();
                        satelliteProvisionArr2[length33] = satelliteProvision2;
                        codedInputByteBufferNano.readMessage(satelliteProvision2);
                        this.satelliteProvision = satelliteProvisionArr2;
                        break;
                    case 536:
                        this.satelliteProvisionPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case NetworkStackConstants.DHCP6_CLIENT_PORT /* 546 */:
                        int repeatedFieldArrayLength34 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, NetworkStackConstants.DHCP6_CLIENT_PORT);
                        SatelliteSosMessageRecommender[] satelliteSosMessageRecommenderArr = this.satelliteSosMessageRecommender;
                        int length34 = satelliteSosMessageRecommenderArr == null ? 0 : satelliteSosMessageRecommenderArr.length;
                        int i34 = repeatedFieldArrayLength34 + length34;
                        SatelliteSosMessageRecommender[] satelliteSosMessageRecommenderArr2 = new SatelliteSosMessageRecommender[i34];
                        if (length34 != 0) {
                            System.arraycopy(satelliteSosMessageRecommenderArr, 0, satelliteSosMessageRecommenderArr2, 0, length34);
                        }
                        while (length34 < i34 - 1) {
                            SatelliteSosMessageRecommender satelliteSosMessageRecommender = new SatelliteSosMessageRecommender();
                            satelliteSosMessageRecommenderArr2[length34] = satelliteSosMessageRecommender;
                            codedInputByteBufferNano.readMessage(satelliteSosMessageRecommender);
                            codedInputByteBufferNano.readTag();
                            length34++;
                        }
                        SatelliteSosMessageRecommender satelliteSosMessageRecommender2 = new SatelliteSosMessageRecommender();
                        satelliteSosMessageRecommenderArr2[length34] = satelliteSosMessageRecommender2;
                        codedInputByteBufferNano.readMessage(satelliteSosMessageRecommender2);
                        this.satelliteSosMessageRecommender = satelliteSosMessageRecommenderArr2;
                        break;
                    case 552:
                        this.satelliteSosMessageRecommenderPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 562:
                        int repeatedFieldArrayLength35 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 562);
                        DataNetworkValidation[] dataNetworkValidationArr = this.dataNetworkValidation;
                        int length35 = dataNetworkValidationArr == null ? 0 : dataNetworkValidationArr.length;
                        int i35 = repeatedFieldArrayLength35 + length35;
                        DataNetworkValidation[] dataNetworkValidationArr2 = new DataNetworkValidation[i35];
                        if (length35 != 0) {
                            System.arraycopy(dataNetworkValidationArr, 0, dataNetworkValidationArr2, 0, length35);
                        }
                        while (length35 < i35 - 1) {
                            DataNetworkValidation dataNetworkValidation = new DataNetworkValidation();
                            dataNetworkValidationArr2[length35] = dataNetworkValidation;
                            codedInputByteBufferNano.readMessage(dataNetworkValidation);
                            codedInputByteBufferNano.readTag();
                            length35++;
                        }
                        DataNetworkValidation dataNetworkValidation2 = new DataNetworkValidation();
                        dataNetworkValidationArr2[length35] = dataNetworkValidation2;
                        codedInputByteBufferNano.readMessage(dataNetworkValidation2);
                        this.dataNetworkValidation = dataNetworkValidationArr2;
                        break;
                    case 568:
                        this.dataNetworkValidationPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 578:
                        int repeatedFieldArrayLength36 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 578);
                        CarrierRoamingSatelliteSession[] carrierRoamingSatelliteSessionArr = this.carrierRoamingSatelliteSession;
                        int length36 = carrierRoamingSatelliteSessionArr == null ? 0 : carrierRoamingSatelliteSessionArr.length;
                        int i36 = repeatedFieldArrayLength36 + length36;
                        CarrierRoamingSatelliteSession[] carrierRoamingSatelliteSessionArr2 = new CarrierRoamingSatelliteSession[i36];
                        if (length36 != 0) {
                            System.arraycopy(carrierRoamingSatelliteSessionArr, 0, carrierRoamingSatelliteSessionArr2, 0, length36);
                        }
                        while (length36 < i36 - 1) {
                            CarrierRoamingSatelliteSession carrierRoamingSatelliteSession = new CarrierRoamingSatelliteSession();
                            carrierRoamingSatelliteSessionArr2[length36] = carrierRoamingSatelliteSession;
                            codedInputByteBufferNano.readMessage(carrierRoamingSatelliteSession);
                            codedInputByteBufferNano.readTag();
                            length36++;
                        }
                        CarrierRoamingSatelliteSession carrierRoamingSatelliteSession2 = new CarrierRoamingSatelliteSession();
                        carrierRoamingSatelliteSessionArr2[length36] = carrierRoamingSatelliteSession2;
                        codedInputByteBufferNano.readMessage(carrierRoamingSatelliteSession2);
                        this.carrierRoamingSatelliteSession = carrierRoamingSatelliteSessionArr2;
                        break;
                    case 584:
                        this.carrierRoamingSatelliteSessionPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 594:
                        int repeatedFieldArrayLength37 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 594);
                        CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStatsArr = this.carrierRoamingSatelliteControllerStats;
                        int length37 = carrierRoamingSatelliteControllerStatsArr == null ? 0 : carrierRoamingSatelliteControllerStatsArr.length;
                        int i37 = repeatedFieldArrayLength37 + length37;
                        CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStatsArr2 = new CarrierRoamingSatelliteControllerStats[i37];
                        if (length37 != 0) {
                            System.arraycopy(carrierRoamingSatelliteControllerStatsArr, 0, carrierRoamingSatelliteControllerStatsArr2, 0, length37);
                        }
                        while (length37 < i37 - 1) {
                            CarrierRoamingSatelliteControllerStats carrierRoamingSatelliteControllerStats = new CarrierRoamingSatelliteControllerStats();
                            carrierRoamingSatelliteControllerStatsArr2[length37] = carrierRoamingSatelliteControllerStats;
                            codedInputByteBufferNano.readMessage(carrierRoamingSatelliteControllerStats);
                            codedInputByteBufferNano.readTag();
                            length37++;
                        }
                        CarrierRoamingSatelliteControllerStats carrierRoamingSatelliteControllerStats2 = new CarrierRoamingSatelliteControllerStats();
                        carrierRoamingSatelliteControllerStatsArr2[length37] = carrierRoamingSatelliteControllerStats2;
                        codedInputByteBufferNano.readMessage(carrierRoamingSatelliteControllerStats2);
                        this.carrierRoamingSatelliteControllerStats = carrierRoamingSatelliteControllerStatsArr2;
                        break;
                    case 600:
                        this.carrierRoamingSatelliteControllerStatsPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 610:
                        int repeatedFieldArrayLength38 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 610);
                        SatelliteEntitlement[] satelliteEntitlementArr = this.satelliteEntitlement;
                        int length38 = satelliteEntitlementArr == null ? 0 : satelliteEntitlementArr.length;
                        int i38 = repeatedFieldArrayLength38 + length38;
                        SatelliteEntitlement[] satelliteEntitlementArr2 = new SatelliteEntitlement[i38];
                        if (length38 != 0) {
                            System.arraycopy(satelliteEntitlementArr, 0, satelliteEntitlementArr2, 0, length38);
                        }
                        while (length38 < i38 - 1) {
                            SatelliteEntitlement satelliteEntitlement = new SatelliteEntitlement();
                            satelliteEntitlementArr2[length38] = satelliteEntitlement;
                            codedInputByteBufferNano.readMessage(satelliteEntitlement);
                            codedInputByteBufferNano.readTag();
                            length38++;
                        }
                        SatelliteEntitlement satelliteEntitlement2 = new SatelliteEntitlement();
                        satelliteEntitlementArr2[length38] = satelliteEntitlement2;
                        codedInputByteBufferNano.readMessage(satelliteEntitlement2);
                        this.satelliteEntitlement = satelliteEntitlementArr2;
                        break;
                    case 616:
                        this.satelliteEntitlementPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 626:
                        int repeatedFieldArrayLength39 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 626);
                        SatelliteConfigUpdater[] satelliteConfigUpdaterArr = this.satelliteConfigUpdater;
                        int length39 = satelliteConfigUpdaterArr == null ? 0 : satelliteConfigUpdaterArr.length;
                        int i39 = repeatedFieldArrayLength39 + length39;
                        SatelliteConfigUpdater[] satelliteConfigUpdaterArr2 = new SatelliteConfigUpdater[i39];
                        if (length39 != 0) {
                            System.arraycopy(satelliteConfigUpdaterArr, 0, satelliteConfigUpdaterArr2, 0, length39);
                        }
                        while (length39 < i39 - 1) {
                            SatelliteConfigUpdater satelliteConfigUpdater = new SatelliteConfigUpdater();
                            satelliteConfigUpdaterArr2[length39] = satelliteConfigUpdater;
                            codedInputByteBufferNano.readMessage(satelliteConfigUpdater);
                            codedInputByteBufferNano.readTag();
                            length39++;
                        }
                        SatelliteConfigUpdater satelliteConfigUpdater2 = new SatelliteConfigUpdater();
                        satelliteConfigUpdaterArr2[length39] = satelliteConfigUpdater2;
                        codedInputByteBufferNano.readMessage(satelliteConfigUpdater2);
                        this.satelliteConfigUpdater = satelliteConfigUpdaterArr2;
                        break;
                    case 632:
                        this.satelliteConfigUpdaterPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 642:
                        int repeatedFieldArrayLength40 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 642);
                        SatelliteAccessController[] satelliteAccessControllerArr = this.satelliteAccessController;
                        int length40 = satelliteAccessControllerArr == null ? 0 : satelliteAccessControllerArr.length;
                        int i40 = repeatedFieldArrayLength40 + length40;
                        SatelliteAccessController[] satelliteAccessControllerArr2 = new SatelliteAccessController[i40];
                        if (length40 != 0) {
                            System.arraycopy(satelliteAccessControllerArr, 0, satelliteAccessControllerArr2, 0, length40);
                        }
                        while (length40 < i40 - 1) {
                            SatelliteAccessController satelliteAccessController = new SatelliteAccessController();
                            satelliteAccessControllerArr2[length40] = satelliteAccessController;
                            codedInputByteBufferNano.readMessage(satelliteAccessController);
                            codedInputByteBufferNano.readTag();
                            length40++;
                        }
                        SatelliteAccessController satelliteAccessController2 = new SatelliteAccessController();
                        satelliteAccessControllerArr2[length40] = satelliteAccessController2;
                        codedInputByteBufferNano.readMessage(satelliteAccessController2);
                        this.satelliteAccessController = satelliteAccessControllerArr2;
                        break;
                    case 648:
                        this.satelliteAccessControllerPullTimestampMillis = codedInputByteBufferNano.readInt64();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static PersistAtoms parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (PersistAtoms) MessageNano.mergeFrom(new PersistAtoms(), bArr);
        }

        public static PersistAtoms parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new PersistAtoms().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class VoiceCallSession extends ExtendableMessageNano<VoiceCallSession> {
        private static volatile VoiceCallSession[] _emptyArray;
        public int bandAtEnd;
        public int bearerAtEnd;
        public int bearerAtStart;
        public int callComposerStatus;
        public int callDuration;
        public int carrierId;
        public long codecBitmask;
        public int concurrentCallCountAtEnd;
        public int concurrentCallCountAtStart;
        public int direction;
        public int disconnectExtraCode;
        public String disconnectExtraMessage;
        public int disconnectReasonCode;
        public int foldState;
        public boolean handoverInProgress;
        public boolean isEmergency;
        public boolean isEsim;
        public boolean isIwlanCrossSimAtConnected;
        public boolean isIwlanCrossSimAtEnd;
        public boolean isIwlanCrossSimAtStart;
        public boolean isMultiSim;
        public boolean isMultiparty;
        public boolean isNtn;
        public boolean isRoaming;
        public int lastKnownRat;
        public int mainCodecQuality;
        public int ratAtConnected;
        public int ratAtEnd;
        public int ratAtStart;
        public long ratSwitchCount;
        public long ratSwitchCountAfterConnected;
        public boolean rttEnabled;
        public long setupBeginMillis;
        public int setupDurationMillis;
        public boolean setupFailed;
        public int signalStrengthAtEnd;
        public int simSlotIndex;
        public long srvccCancellationCount;
        public boolean srvccCompleted;
        public long srvccFailureCount;
        public boolean supportsBusinessCallComposer;
        public boolean videoEnabled;
        public boolean vonrEnabled;

        public static VoiceCallSession[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new VoiceCallSession[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public VoiceCallSession() {
            clear();
        }

        public VoiceCallSession clear() {
            this.bearerAtStart = 0;
            this.bearerAtEnd = 0;
            this.direction = 0;
            this.setupFailed = false;
            this.disconnectReasonCode = 0;
            this.disconnectExtraCode = 0;
            this.disconnectExtraMessage = PhoneConfigurationManager.SSSS;
            this.ratAtStart = 0;
            this.ratAtEnd = 0;
            this.ratSwitchCount = 0L;
            this.codecBitmask = 0L;
            this.concurrentCallCountAtStart = 0;
            this.concurrentCallCountAtEnd = 0;
            this.simSlotIndex = 0;
            this.isMultiSim = false;
            this.isEsim = false;
            this.carrierId = 0;
            this.srvccCompleted = false;
            this.srvccFailureCount = 0L;
            this.srvccCancellationCount = 0L;
            this.rttEnabled = false;
            this.isEmergency = false;
            this.isRoaming = false;
            this.signalStrengthAtEnd = 0;
            this.bandAtEnd = 0;
            this.setupDurationMillis = 0;
            this.mainCodecQuality = 0;
            this.videoEnabled = false;
            this.ratAtConnected = 0;
            this.isMultiparty = false;
            this.callDuration = 0;
            this.lastKnownRat = 0;
            this.foldState = 0;
            this.ratSwitchCountAfterConnected = 0L;
            this.handoverInProgress = false;
            this.isIwlanCrossSimAtStart = false;
            this.isIwlanCrossSimAtEnd = false;
            this.isIwlanCrossSimAtConnected = false;
            this.vonrEnabled = false;
            this.isNtn = false;
            this.supportsBusinessCallComposer = false;
            this.callComposerStatus = 0;
            this.setupBeginMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.bearerAtStart;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.bearerAtEnd;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.direction;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            boolean z = this.setupFailed;
            if (z) {
                codedOutputByteBufferNano.writeBool(5, z);
            }
            int i4 = this.disconnectReasonCode;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i4);
            }
            int i5 = this.disconnectExtraCode;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i5);
            }
            if (!this.disconnectExtraMessage.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(8, this.disconnectExtraMessage);
            }
            int i6 = this.ratAtStart;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(9, i6);
            }
            int i7 = this.ratAtEnd;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(10, i7);
            }
            long j = this.ratSwitchCount;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(11, j);
            }
            long j2 = this.codecBitmask;
            if (j2 != 0) {
                codedOutputByteBufferNano.writeInt64(12, j2);
            }
            int i8 = this.concurrentCallCountAtStart;
            if (i8 != 0) {
                codedOutputByteBufferNano.writeInt32(13, i8);
            }
            int i9 = this.concurrentCallCountAtEnd;
            if (i9 != 0) {
                codedOutputByteBufferNano.writeInt32(14, i9);
            }
            int i10 = this.simSlotIndex;
            if (i10 != 0) {
                codedOutputByteBufferNano.writeInt32(15, i10);
            }
            boolean z2 = this.isMultiSim;
            if (z2) {
                codedOutputByteBufferNano.writeBool(16, z2);
            }
            boolean z3 = this.isEsim;
            if (z3) {
                codedOutputByteBufferNano.writeBool(17, z3);
            }
            int i11 = this.carrierId;
            if (i11 != 0) {
                codedOutputByteBufferNano.writeInt32(18, i11);
            }
            boolean z4 = this.srvccCompleted;
            if (z4) {
                codedOutputByteBufferNano.writeBool(19, z4);
            }
            long j3 = this.srvccFailureCount;
            if (j3 != 0) {
                codedOutputByteBufferNano.writeInt64(20, j3);
            }
            long j4 = this.srvccCancellationCount;
            if (j4 != 0) {
                codedOutputByteBufferNano.writeInt64(21, j4);
            }
            boolean z5 = this.rttEnabled;
            if (z5) {
                codedOutputByteBufferNano.writeBool(22, z5);
            }
            boolean z6 = this.isEmergency;
            if (z6) {
                codedOutputByteBufferNano.writeBool(23, z6);
            }
            boolean z7 = this.isRoaming;
            if (z7) {
                codedOutputByteBufferNano.writeBool(24, z7);
            }
            int i12 = this.signalStrengthAtEnd;
            if (i12 != 0) {
                codedOutputByteBufferNano.writeInt32(25, i12);
            }
            int i13 = this.bandAtEnd;
            if (i13 != 0) {
                codedOutputByteBufferNano.writeInt32(26, i13);
            }
            int i14 = this.setupDurationMillis;
            if (i14 != 0) {
                codedOutputByteBufferNano.writeInt32(27, i14);
            }
            int i15 = this.mainCodecQuality;
            if (i15 != 0) {
                codedOutputByteBufferNano.writeInt32(28, i15);
            }
            boolean z8 = this.videoEnabled;
            if (z8) {
                codedOutputByteBufferNano.writeBool(29, z8);
            }
            int i16 = this.ratAtConnected;
            if (i16 != 0) {
                codedOutputByteBufferNano.writeInt32(30, i16);
            }
            boolean z9 = this.isMultiparty;
            if (z9) {
                codedOutputByteBufferNano.writeBool(31, z9);
            }
            int i17 = this.callDuration;
            if (i17 != 0) {
                codedOutputByteBufferNano.writeInt32(32, i17);
            }
            int i18 = this.lastKnownRat;
            if (i18 != 0) {
                codedOutputByteBufferNano.writeInt32(33, i18);
            }
            int i19 = this.foldState;
            if (i19 != 0) {
                codedOutputByteBufferNano.writeInt32(34, i19);
            }
            long j5 = this.ratSwitchCountAfterConnected;
            if (j5 != 0) {
                codedOutputByteBufferNano.writeInt64(35, j5);
            }
            boolean z10 = this.handoverInProgress;
            if (z10) {
                codedOutputByteBufferNano.writeBool(36, z10);
            }
            boolean z11 = this.isIwlanCrossSimAtStart;
            if (z11) {
                codedOutputByteBufferNano.writeBool(37, z11);
            }
            boolean z12 = this.isIwlanCrossSimAtEnd;
            if (z12) {
                codedOutputByteBufferNano.writeBool(38, z12);
            }
            boolean z13 = this.isIwlanCrossSimAtConnected;
            if (z13) {
                codedOutputByteBufferNano.writeBool(39, z13);
            }
            boolean z14 = this.vonrEnabled;
            if (z14) {
                codedOutputByteBufferNano.writeBool(40, z14);
            }
            boolean z15 = this.isNtn;
            if (z15) {
                codedOutputByteBufferNano.writeBool(41, z15);
            }
            boolean z16 = this.supportsBusinessCallComposer;
            if (z16) {
                codedOutputByteBufferNano.writeBool(42, z16);
            }
            int i20 = this.callComposerStatus;
            if (i20 != 0) {
                codedOutputByteBufferNano.writeInt32(43, i20);
            }
            long j6 = this.setupBeginMillis;
            if (j6 != 0) {
                codedOutputByteBufferNano.writeInt64(10001, j6);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.bearerAtStart;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.bearerAtEnd;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.direction;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            boolean z = this.setupFailed;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, z);
            }
            int i4 = this.disconnectReasonCode;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i4);
            }
            int i5 = this.disconnectExtraCode;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i5);
            }
            if (!this.disconnectExtraMessage.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(8, this.disconnectExtraMessage);
            }
            int i6 = this.ratAtStart;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(9, i6);
            }
            int i7 = this.ratAtEnd;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, i7);
            }
            long j = this.ratSwitchCount;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(11, j);
            }
            long j2 = this.codecBitmask;
            if (j2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(12, j2);
            }
            int i8 = this.concurrentCallCountAtStart;
            if (i8 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(13, i8);
            }
            int i9 = this.concurrentCallCountAtEnd;
            if (i9 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(14, i9);
            }
            int i10 = this.simSlotIndex;
            if (i10 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(15, i10);
            }
            boolean z2 = this.isMultiSim;
            if (z2) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(16, z2);
            }
            boolean z3 = this.isEsim;
            if (z3) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(17, z3);
            }
            int i11 = this.carrierId;
            if (i11 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(18, i11);
            }
            boolean z4 = this.srvccCompleted;
            if (z4) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(19, z4);
            }
            long j3 = this.srvccFailureCount;
            if (j3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(20, j3);
            }
            long j4 = this.srvccCancellationCount;
            if (j4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(21, j4);
            }
            boolean z5 = this.rttEnabled;
            if (z5) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(22, z5);
            }
            boolean z6 = this.isEmergency;
            if (z6) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(23, z6);
            }
            boolean z7 = this.isRoaming;
            if (z7) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(24, z7);
            }
            int i12 = this.signalStrengthAtEnd;
            if (i12 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(25, i12);
            }
            int i13 = this.bandAtEnd;
            if (i13 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(26, i13);
            }
            int i14 = this.setupDurationMillis;
            if (i14 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(27, i14);
            }
            int i15 = this.mainCodecQuality;
            if (i15 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(28, i15);
            }
            boolean z8 = this.videoEnabled;
            if (z8) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(29, z8);
            }
            int i16 = this.ratAtConnected;
            if (i16 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(30, i16);
            }
            boolean z9 = this.isMultiparty;
            if (z9) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(31, z9);
            }
            int i17 = this.callDuration;
            if (i17 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(32, i17);
            }
            int i18 = this.lastKnownRat;
            if (i18 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(33, i18);
            }
            int i19 = this.foldState;
            if (i19 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(34, i19);
            }
            long j5 = this.ratSwitchCountAfterConnected;
            if (j5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(35, j5);
            }
            boolean z10 = this.handoverInProgress;
            if (z10) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(36, z10);
            }
            boolean z11 = this.isIwlanCrossSimAtStart;
            if (z11) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(37, z11);
            }
            boolean z12 = this.isIwlanCrossSimAtEnd;
            if (z12) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(38, z12);
            }
            boolean z13 = this.isIwlanCrossSimAtConnected;
            if (z13) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(39, z13);
            }
            boolean z14 = this.vonrEnabled;
            if (z14) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(40, z14);
            }
            boolean z15 = this.isNtn;
            if (z15) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(41, z15);
            }
            boolean z16 = this.supportsBusinessCallComposer;
            if (z16) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(42, z16);
            }
            int i20 = this.callComposerStatus;
            if (i20 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(43, i20);
            }
            long j6 = this.setupBeginMillis;
            return j6 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(10001, j6) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public VoiceCallSession mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.bearerAtStart = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.bearerAtEnd = codedInputByteBufferNano.readInt32();
                        break;
                    case 24:
                        this.direction = codedInputByteBufferNano.readInt32();
                        break;
                    case 40:
                        this.setupFailed = codedInputByteBufferNano.readBool();
                        break;
                    case 48:
                        this.disconnectReasonCode = codedInputByteBufferNano.readInt32();
                        break;
                    case 56:
                        this.disconnectExtraCode = codedInputByteBufferNano.readInt32();
                        break;
                    case 66:
                        this.disconnectExtraMessage = codedInputByteBufferNano.readString();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.ratAtStart = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.ratAtEnd = codedInputByteBufferNano.readInt32();
                        break;
                    case CallFailCause.INCOMPATIBLE_DESTINATION /* 88 */:
                        this.ratSwitchCount = codedInputByteBufferNano.readInt64();
                        break;
                    case 96:
                        this.codecBitmask = codedInputByteBufferNano.readInt64();
                        break;
                    case 104:
                        this.concurrentCallCountAtStart = codedInputByteBufferNano.readInt32();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                        this.concurrentCallCountAtEnd = codedInputByteBufferNano.readInt32();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH /* 120 */:
                        this.simSlotIndex = codedInputByteBufferNano.readInt32();
                        break;
                    case 128:
                        this.isMultiSim = codedInputByteBufferNano.readBool();
                        break;
                    case NetworkStackConstants.ICMPV6_NEIGHBOR_ADVERTISEMENT /* 136 */:
                        this.isEsim = codedInputByteBufferNano.readBool();
                        break;
                    case 144:
                        this.carrierId = codedInputByteBufferNano.readInt32();
                        break;
                    case 152:
                        this.srvccCompleted = codedInputByteBufferNano.readBool();
                        break;
                    case SmsMessage.MAX_USER_DATA_SEPTETS /* 160 */:
                        this.srvccFailureCount = codedInputByteBufferNano.readInt64();
                        break;
                    case 168:
                        this.srvccCancellationCount = codedInputByteBufferNano.readInt64();
                        break;
                    case 176:
                        this.rttEnabled = codedInputByteBufferNano.readBool();
                        break;
                    case 184:
                        this.isEmergency = codedInputByteBufferNano.readBool();
                        break;
                    case DnsPacket.DnsRecord.NAME_COMPRESSION /* 192 */:
                        this.isRoaming = codedInputByteBufferNano.readBool();
                        break;
                    case ImsRttTextHandler.MAX_BUFFERING_DELAY_MILLIS /* 200 */:
                        this.signalStrengthAtEnd = codedInputByteBufferNano.readInt32();
                        break;
                    case BerTlv.BER_PROACTIVE_COMMAND_TAG /* 208 */:
                        this.bandAtEnd = codedInputByteBufferNano.readInt32();
                        break;
                    case 216:
                        this.setupDurationMillis = codedInputByteBufferNano.readInt32();
                        break;
                    case 224:
                        this.mainCodecQuality = codedInputByteBufferNano.readInt32();
                        break;
                    case 232:
                        this.videoEnabled = codedInputByteBufferNano.readBool();
                        break;
                    case 240:
                        this.ratAtConnected = codedInputByteBufferNano.readInt32();
                        break;
                    case 248:
                        this.isMultiparty = codedInputByteBufferNano.readBool();
                        break;
                    case 256:
                        this.callDuration = codedInputByteBufferNano.readInt32();
                        break;
                    case 264:
                        this.lastKnownRat = codedInputByteBufferNano.readInt32();
                        break;
                    case 272:
                        this.foldState = codedInputByteBufferNano.readInt32();
                        break;
                    case 280:
                        this.ratSwitchCountAfterConnected = codedInputByteBufferNano.readInt64();
                        break;
                    case 288:
                        this.handoverInProgress = codedInputByteBufferNano.readBool();
                        break;
                    case 296:
                        this.isIwlanCrossSimAtStart = codedInputByteBufferNano.readBool();
                        break;
                    case 304:
                        this.isIwlanCrossSimAtEnd = codedInputByteBufferNano.readBool();
                        break;
                    case 312:
                        this.isIwlanCrossSimAtConnected = codedInputByteBufferNano.readBool();
                        break;
                    case 320:
                        this.vonrEnabled = codedInputByteBufferNano.readBool();
                        break;
                    case 328:
                        this.isNtn = codedInputByteBufferNano.readBool();
                        break;
                    case 336:
                        this.supportsBusinessCallComposer = codedInputByteBufferNano.readBool();
                        break;
                    case 344:
                        this.callComposerStatus = codedInputByteBufferNano.readInt32();
                        break;
                    case 80008:
                        this.setupBeginMillis = codedInputByteBufferNano.readInt64();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static VoiceCallSession parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (VoiceCallSession) MessageNano.mergeFrom(new VoiceCallSession(), bArr);
        }

        public static VoiceCallSession parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new VoiceCallSession().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class VoiceCallRatUsage extends ExtendableMessageNano<VoiceCallRatUsage> {
        private static volatile VoiceCallRatUsage[] _emptyArray;
        public long callCount;
        public int carrierId;
        public int rat;
        public long totalDurationMillis;

        public static VoiceCallRatUsage[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new VoiceCallRatUsage[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public VoiceCallRatUsage() {
            clear();
        }

        public VoiceCallRatUsage clear() {
            this.carrierId = 0;
            this.rat = 0;
            this.totalDurationMillis = 0L;
            this.callCount = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.rat;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            long j = this.totalDurationMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(3, j);
            }
            long j2 = this.callCount;
            if (j2 != 0) {
                codedOutputByteBufferNano.writeInt64(4, j2);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.rat;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            long j = this.totalDurationMillis;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(3, j);
            }
            long j2 = this.callCount;
            return j2 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(4, j2) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public VoiceCallRatUsage mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.rat = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.totalDurationMillis = codedInputByteBufferNano.readInt64();
                } else if (readTag != 32) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.callCount = codedInputByteBufferNano.readInt64();
                }
            }
        }

        public static VoiceCallRatUsage parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (VoiceCallRatUsage) MessageNano.mergeFrom(new VoiceCallRatUsage(), bArr);
        }

        public static VoiceCallRatUsage parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new VoiceCallRatUsage().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class IncomingSms extends ExtendableMessageNano<IncomingSms> {
        private static volatile IncomingSms[] _emptyArray;
        public boolean blocked;
        public int carrierId;
        public int count;
        public int error;
        public int hashCode;
        public boolean isEmergency;
        public boolean isEsim;
        public boolean isManagedProfile;
        public boolean isMultiSim;
        public boolean isNtn;
        public boolean isRoaming;
        public long messageId;
        public int rat;
        public int receivedParts;
        public int simSlotIndex;
        public int smsFormat;
        public int smsTech;
        public int smsType;
        public int totalParts;

        public static IncomingSms[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new IncomingSms[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public IncomingSms() {
            clear();
        }

        public IncomingSms clear() {
            this.smsFormat = 0;
            this.smsTech = 0;
            this.rat = 0;
            this.smsType = 0;
            this.totalParts = 0;
            this.receivedParts = 0;
            this.blocked = false;
            this.error = 0;
            this.isRoaming = false;
            this.simSlotIndex = 0;
            this.isMultiSim = false;
            this.isEsim = false;
            this.carrierId = 0;
            this.messageId = 0L;
            this.count = 0;
            this.isManagedProfile = false;
            this.isNtn = false;
            this.isEmergency = false;
            this.hashCode = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.smsFormat;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.smsTech;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.rat;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.smsType;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            int i5 = this.totalParts;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i5);
            }
            int i6 = this.receivedParts;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i6);
            }
            boolean z = this.blocked;
            if (z) {
                codedOutputByteBufferNano.writeBool(7, z);
            }
            int i7 = this.error;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(8, i7);
            }
            boolean z2 = this.isRoaming;
            if (z2) {
                codedOutputByteBufferNano.writeBool(9, z2);
            }
            int i8 = this.simSlotIndex;
            if (i8 != 0) {
                codedOutputByteBufferNano.writeInt32(10, i8);
            }
            boolean z3 = this.isMultiSim;
            if (z3) {
                codedOutputByteBufferNano.writeBool(11, z3);
            }
            boolean z4 = this.isEsim;
            if (z4) {
                codedOutputByteBufferNano.writeBool(12, z4);
            }
            int i9 = this.carrierId;
            if (i9 != 0) {
                codedOutputByteBufferNano.writeInt32(13, i9);
            }
            long j = this.messageId;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(14, j);
            }
            int i10 = this.count;
            if (i10 != 0) {
                codedOutputByteBufferNano.writeInt32(15, i10);
            }
            boolean z5 = this.isManagedProfile;
            if (z5) {
                codedOutputByteBufferNano.writeBool(16, z5);
            }
            boolean z6 = this.isNtn;
            if (z6) {
                codedOutputByteBufferNano.writeBool(17, z6);
            }
            boolean z7 = this.isEmergency;
            if (z7) {
                codedOutputByteBufferNano.writeBool(18, z7);
            }
            int i11 = this.hashCode;
            if (i11 != 0) {
                codedOutputByteBufferNano.writeInt32(10001, i11);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.smsFormat;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.smsTech;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.rat;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.smsType;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            int i5 = this.totalParts;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i5);
            }
            int i6 = this.receivedParts;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i6);
            }
            boolean z = this.blocked;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(7, z);
            }
            int i7 = this.error;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, i7);
            }
            boolean z2 = this.isRoaming;
            if (z2) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(9, z2);
            }
            int i8 = this.simSlotIndex;
            if (i8 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, i8);
            }
            boolean z3 = this.isMultiSim;
            if (z3) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(11, z3);
            }
            boolean z4 = this.isEsim;
            if (z4) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(12, z4);
            }
            int i9 = this.carrierId;
            if (i9 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(13, i9);
            }
            long j = this.messageId;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(14, j);
            }
            int i10 = this.count;
            if (i10 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(15, i10);
            }
            boolean z5 = this.isManagedProfile;
            if (z5) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(16, z5);
            }
            boolean z6 = this.isNtn;
            if (z6) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(17, z6);
            }
            boolean z7 = this.isEmergency;
            if (z7) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(18, z7);
            }
            int i11 = this.hashCode;
            return i11 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(10001, i11) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public IncomingSms mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.smsFormat = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.smsTech = codedInputByteBufferNano.readInt32();
                        break;
                    case 24:
                        this.rat = codedInputByteBufferNano.readInt32();
                        break;
                    case 32:
                        this.smsType = codedInputByteBufferNano.readInt32();
                        break;
                    case 40:
                        this.totalParts = codedInputByteBufferNano.readInt32();
                        break;
                    case 48:
                        this.receivedParts = codedInputByteBufferNano.readInt32();
                        break;
                    case 56:
                        this.blocked = codedInputByteBufferNano.readBool();
                        break;
                    case 64:
                        this.error = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.isRoaming = codedInputByteBufferNano.readBool();
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.simSlotIndex = codedInputByteBufferNano.readInt32();
                        break;
                    case CallFailCause.INCOMPATIBLE_DESTINATION /* 88 */:
                        this.isMultiSim = codedInputByteBufferNano.readBool();
                        break;
                    case 96:
                        this.isEsim = codedInputByteBufferNano.readBool();
                        break;
                    case 104:
                        this.carrierId = codedInputByteBufferNano.readInt32();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                        this.messageId = codedInputByteBufferNano.readInt64();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH /* 120 */:
                        this.count = codedInputByteBufferNano.readInt32();
                        break;
                    case 128:
                        this.isManagedProfile = codedInputByteBufferNano.readBool();
                        break;
                    case NetworkStackConstants.ICMPV6_NEIGHBOR_ADVERTISEMENT /* 136 */:
                        this.isNtn = codedInputByteBufferNano.readBool();
                        break;
                    case 144:
                        this.isEmergency = codedInputByteBufferNano.readBool();
                        break;
                    case 80008:
                        this.hashCode = codedInputByteBufferNano.readInt32();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static IncomingSms parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (IncomingSms) MessageNano.mergeFrom(new IncomingSms(), bArr);
        }

        public static IncomingSms parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new IncomingSms().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class OutgoingSms extends ExtendableMessageNano<OutgoingSms> {
        private static volatile OutgoingSms[] _emptyArray;
        public int carrierId;
        public int count;
        public int errorCode;
        public int hashCode;
        public long intervalMillis;
        public boolean isEmergency;
        public boolean isEsim;
        public boolean isFromDefaultApp;
        public boolean isManagedProfile;
        public boolean isMultiSim;
        public boolean isNtn;
        public boolean isRoaming;
        public long messageId;
        public int networkErrorCode;
        public int rat;
        public int retryId;
        public int sendErrorCode;
        public int sendResult;
        public int simSlotIndex;
        public int smsFormat;
        public int smsTech;

        public static OutgoingSms[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new OutgoingSms[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public OutgoingSms() {
            clear();
        }

        public OutgoingSms clear() {
            this.smsFormat = 0;
            this.smsTech = 0;
            this.rat = 0;
            this.sendResult = 0;
            this.errorCode = 0;
            this.isRoaming = false;
            this.isFromDefaultApp = false;
            this.simSlotIndex = 0;
            this.isMultiSim = false;
            this.isEsim = false;
            this.carrierId = 0;
            this.messageId = 0L;
            this.retryId = 0;
            this.intervalMillis = 0L;
            this.count = 0;
            this.sendErrorCode = 0;
            this.networkErrorCode = 0;
            this.isManagedProfile = false;
            this.isEmergency = false;
            this.isNtn = false;
            this.hashCode = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.smsFormat;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.smsTech;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.rat;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.sendResult;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            int i5 = this.errorCode;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i5);
            }
            boolean z = this.isRoaming;
            if (z) {
                codedOutputByteBufferNano.writeBool(6, z);
            }
            boolean z2 = this.isFromDefaultApp;
            if (z2) {
                codedOutputByteBufferNano.writeBool(7, z2);
            }
            int i6 = this.simSlotIndex;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(8, i6);
            }
            boolean z3 = this.isMultiSim;
            if (z3) {
                codedOutputByteBufferNano.writeBool(9, z3);
            }
            boolean z4 = this.isEsim;
            if (z4) {
                codedOutputByteBufferNano.writeBool(10, z4);
            }
            int i7 = this.carrierId;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(11, i7);
            }
            long j = this.messageId;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(12, j);
            }
            int i8 = this.retryId;
            if (i8 != 0) {
                codedOutputByteBufferNano.writeInt32(13, i8);
            }
            long j2 = this.intervalMillis;
            if (j2 != 0) {
                codedOutputByteBufferNano.writeInt64(14, j2);
            }
            int i9 = this.count;
            if (i9 != 0) {
                codedOutputByteBufferNano.writeInt32(15, i9);
            }
            int i10 = this.sendErrorCode;
            if (i10 != 0) {
                codedOutputByteBufferNano.writeInt32(16, i10);
            }
            int i11 = this.networkErrorCode;
            if (i11 != 0) {
                codedOutputByteBufferNano.writeInt32(17, i11);
            }
            boolean z5 = this.isManagedProfile;
            if (z5) {
                codedOutputByteBufferNano.writeBool(18, z5);
            }
            boolean z6 = this.isEmergency;
            if (z6) {
                codedOutputByteBufferNano.writeBool(19, z6);
            }
            boolean z7 = this.isNtn;
            if (z7) {
                codedOutputByteBufferNano.writeBool(20, z7);
            }
            int i12 = this.hashCode;
            if (i12 != 0) {
                codedOutputByteBufferNano.writeInt32(10001, i12);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.smsFormat;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.smsTech;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.rat;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.sendResult;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            int i5 = this.errorCode;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i5);
            }
            boolean z = this.isRoaming;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(6, z);
            }
            boolean z2 = this.isFromDefaultApp;
            if (z2) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(7, z2);
            }
            int i6 = this.simSlotIndex;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, i6);
            }
            boolean z3 = this.isMultiSim;
            if (z3) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(9, z3);
            }
            boolean z4 = this.isEsim;
            if (z4) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(10, z4);
            }
            int i7 = this.carrierId;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(11, i7);
            }
            long j = this.messageId;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(12, j);
            }
            int i8 = this.retryId;
            if (i8 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(13, i8);
            }
            long j2 = this.intervalMillis;
            if (j2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(14, j2);
            }
            int i9 = this.count;
            if (i9 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(15, i9);
            }
            int i10 = this.sendErrorCode;
            if (i10 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(16, i10);
            }
            int i11 = this.networkErrorCode;
            if (i11 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(17, i11);
            }
            boolean z5 = this.isManagedProfile;
            if (z5) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(18, z5);
            }
            boolean z6 = this.isEmergency;
            if (z6) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(19, z6);
            }
            boolean z7 = this.isNtn;
            if (z7) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(20, z7);
            }
            int i12 = this.hashCode;
            return i12 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(10001, i12) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public OutgoingSms mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.smsFormat = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.smsTech = codedInputByteBufferNano.readInt32();
                        break;
                    case 24:
                        this.rat = codedInputByteBufferNano.readInt32();
                        break;
                    case 32:
                        this.sendResult = codedInputByteBufferNano.readInt32();
                        break;
                    case 40:
                        this.errorCode = codedInputByteBufferNano.readInt32();
                        break;
                    case 48:
                        this.isRoaming = codedInputByteBufferNano.readBool();
                        break;
                    case 56:
                        this.isFromDefaultApp = codedInputByteBufferNano.readBool();
                        break;
                    case 64:
                        this.simSlotIndex = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.isMultiSim = codedInputByteBufferNano.readBool();
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.isEsim = codedInputByteBufferNano.readBool();
                        break;
                    case CallFailCause.INCOMPATIBLE_DESTINATION /* 88 */:
                        this.carrierId = codedInputByteBufferNano.readInt32();
                        break;
                    case 96:
                        this.messageId = codedInputByteBufferNano.readInt64();
                        break;
                    case 104:
                        this.retryId = codedInputByteBufferNano.readInt32();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                        this.intervalMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH /* 120 */:
                        this.count = codedInputByteBufferNano.readInt32();
                        break;
                    case 128:
                        this.sendErrorCode = codedInputByteBufferNano.readInt32();
                        break;
                    case NetworkStackConstants.ICMPV6_NEIGHBOR_ADVERTISEMENT /* 136 */:
                        this.networkErrorCode = codedInputByteBufferNano.readInt32();
                        break;
                    case 144:
                        this.isManagedProfile = codedInputByteBufferNano.readBool();
                        break;
                    case 152:
                        this.isEmergency = codedInputByteBufferNano.readBool();
                        break;
                    case SmsMessage.MAX_USER_DATA_SEPTETS /* 160 */:
                        this.isNtn = codedInputByteBufferNano.readBool();
                        break;
                    case 80008:
                        this.hashCode = codedInputByteBufferNano.readInt32();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static OutgoingSms parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (OutgoingSms) MessageNano.mergeFrom(new OutgoingSms(), bArr);
        }

        public static OutgoingSms parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new OutgoingSms().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class CarrierIdMismatch extends ExtendableMessageNano<CarrierIdMismatch> {
        private static volatile CarrierIdMismatch[] _emptyArray;
        public String gid1;
        public String mccMnc;
        public String pnn;
        public String spn;

        public static CarrierIdMismatch[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new CarrierIdMismatch[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public CarrierIdMismatch() {
            clear();
        }

        public CarrierIdMismatch clear() {
            this.mccMnc = PhoneConfigurationManager.SSSS;
            this.gid1 = PhoneConfigurationManager.SSSS;
            this.spn = PhoneConfigurationManager.SSSS;
            this.pnn = PhoneConfigurationManager.SSSS;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!this.mccMnc.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(1, this.mccMnc);
            }
            if (!this.gid1.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(2, this.gid1);
            }
            if (!this.spn.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(3, this.spn);
            }
            if (!this.pnn.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(4, this.pnn);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            if (!this.mccMnc.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.mccMnc);
            }
            if (!this.gid1.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.gid1);
            }
            if (!this.spn.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.spn);
            }
            return !this.pnn.equals(PhoneConfigurationManager.SSSS) ? computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(4, this.pnn) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public CarrierIdMismatch mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    this.mccMnc = codedInputByteBufferNano.readString();
                } else if (readTag == 18) {
                    this.gid1 = codedInputByteBufferNano.readString();
                } else if (readTag == 26) {
                    this.spn = codedInputByteBufferNano.readString();
                } else if (readTag != 34) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.pnn = codedInputByteBufferNano.readString();
                }
            }
        }

        public static CarrierIdMismatch parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (CarrierIdMismatch) MessageNano.mergeFrom(new CarrierIdMismatch(), bArr);
        }

        public static CarrierIdMismatch parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new CarrierIdMismatch().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class DataCallSession extends ExtendableMessageNano<DataCallSession> {
        private static volatile DataCallSession[] _emptyArray;
        public int apnTypeBitmask;
        public int bandAtEnd;
        public int carrierId;
        public int deactivateReason;
        public int dimension;
        public long durationMinutes;
        public int failureCause;
        public int[] handoverFailureCauses;
        public int[] handoverFailureRat;
        public int ipType;
        public boolean isEsim;
        public boolean isIwlanCrossSim;
        public boolean isMultiSim;
        public boolean isNonDds;
        public boolean isNtn;
        public boolean isOpportunistic;
        public boolean isProvisioningProfile;
        public boolean isRoaming;
        public boolean isSatelliteTransport;
        public boolean ongoing;
        public boolean oosAtEnd;
        public int ratAtEnd;
        public long ratSwitchCount;
        public boolean setupFailed;
        public int suggestedRetryMillis;

        public static DataCallSession[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new DataCallSession[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public DataCallSession() {
            clear();
        }

        public DataCallSession clear() {
            this.dimension = 0;
            this.isMultiSim = false;
            this.isEsim = false;
            this.apnTypeBitmask = 0;
            this.carrierId = 0;
            this.isRoaming = false;
            this.ratAtEnd = 0;
            this.oosAtEnd = false;
            this.ratSwitchCount = 0L;
            this.isOpportunistic = false;
            this.ipType = 0;
            this.setupFailed = false;
            this.failureCause = 0;
            this.suggestedRetryMillis = 0;
            this.deactivateReason = 0;
            this.durationMinutes = 0L;
            this.ongoing = false;
            this.bandAtEnd = 0;
            int[] iArr = WireFormatNano.EMPTY_INT_ARRAY;
            this.handoverFailureCauses = iArr;
            this.handoverFailureRat = iArr;
            this.isNonDds = false;
            this.isIwlanCrossSim = false;
            this.isNtn = false;
            this.isSatelliteTransport = false;
            this.isProvisioningProfile = false;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.dimension;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            boolean z = this.isMultiSim;
            if (z) {
                codedOutputByteBufferNano.writeBool(2, z);
            }
            boolean z2 = this.isEsim;
            if (z2) {
                codedOutputByteBufferNano.writeBool(3, z2);
            }
            int i2 = this.apnTypeBitmask;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i2);
            }
            int i3 = this.carrierId;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i3);
            }
            boolean z3 = this.isRoaming;
            if (z3) {
                codedOutputByteBufferNano.writeBool(7, z3);
            }
            int i4 = this.ratAtEnd;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(8, i4);
            }
            boolean z4 = this.oosAtEnd;
            if (z4) {
                codedOutputByteBufferNano.writeBool(9, z4);
            }
            long j = this.ratSwitchCount;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(10, j);
            }
            boolean z5 = this.isOpportunistic;
            if (z5) {
                codedOutputByteBufferNano.writeBool(11, z5);
            }
            int i5 = this.ipType;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(12, i5);
            }
            boolean z6 = this.setupFailed;
            if (z6) {
                codedOutputByteBufferNano.writeBool(13, z6);
            }
            int i6 = this.failureCause;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(14, i6);
            }
            int i7 = this.suggestedRetryMillis;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(15, i7);
            }
            int i8 = this.deactivateReason;
            if (i8 != 0) {
                codedOutputByteBufferNano.writeInt32(16, i8);
            }
            long j2 = this.durationMinutes;
            if (j2 != 0) {
                codedOutputByteBufferNano.writeInt64(17, j2);
            }
            boolean z7 = this.ongoing;
            if (z7) {
                codedOutputByteBufferNano.writeBool(18, z7);
            }
            int i9 = this.bandAtEnd;
            if (i9 != 0) {
                codedOutputByteBufferNano.writeInt32(19, i9);
            }
            int[] iArr = this.handoverFailureCauses;
            int i10 = 0;
            if (iArr != null && iArr.length > 0) {
                int i11 = 0;
                while (true) {
                    int[] iArr2 = this.handoverFailureCauses;
                    if (i11 >= iArr2.length) {
                        break;
                    }
                    codedOutputByteBufferNano.writeInt32(20, iArr2[i11]);
                    i11++;
                }
            }
            int[] iArr3 = this.handoverFailureRat;
            if (iArr3 != null && iArr3.length > 0) {
                while (true) {
                    int[] iArr4 = this.handoverFailureRat;
                    if (i10 >= iArr4.length) {
                        break;
                    }
                    codedOutputByteBufferNano.writeInt32(21, iArr4[i10]);
                    i10++;
                }
            }
            boolean z8 = this.isNonDds;
            if (z8) {
                codedOutputByteBufferNano.writeBool(22, z8);
            }
            boolean z9 = this.isIwlanCrossSim;
            if (z9) {
                codedOutputByteBufferNano.writeBool(23, z9);
            }
            boolean z10 = this.isNtn;
            if (z10) {
                codedOutputByteBufferNano.writeBool(24, z10);
            }
            boolean z11 = this.isSatelliteTransport;
            if (z11) {
                codedOutputByteBufferNano.writeBool(25, z11);
            }
            boolean z12 = this.isProvisioningProfile;
            if (z12) {
                codedOutputByteBufferNano.writeBool(26, z12);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int[] iArr;
            int[] iArr2;
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.dimension;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            boolean z = this.isMultiSim;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(2, z);
            }
            boolean z2 = this.isEsim;
            if (z2) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, z2);
            }
            int i2 = this.apnTypeBitmask;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i2);
            }
            int i3 = this.carrierId;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i3);
            }
            boolean z3 = this.isRoaming;
            if (z3) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(7, z3);
            }
            int i4 = this.ratAtEnd;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, i4);
            }
            boolean z4 = this.oosAtEnd;
            if (z4) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(9, z4);
            }
            long j = this.ratSwitchCount;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(10, j);
            }
            boolean z5 = this.isOpportunistic;
            if (z5) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(11, z5);
            }
            int i5 = this.ipType;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(12, i5);
            }
            boolean z6 = this.setupFailed;
            if (z6) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(13, z6);
            }
            int i6 = this.failureCause;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(14, i6);
            }
            int i7 = this.suggestedRetryMillis;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(15, i7);
            }
            int i8 = this.deactivateReason;
            if (i8 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(16, i8);
            }
            long j2 = this.durationMinutes;
            if (j2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(17, j2);
            }
            boolean z7 = this.ongoing;
            if (z7) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(18, z7);
            }
            int i9 = this.bandAtEnd;
            if (i9 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(19, i9);
            }
            int[] iArr3 = this.handoverFailureCauses;
            int i10 = 0;
            if (iArr3 != null && iArr3.length > 0) {
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    iArr2 = this.handoverFailureCauses;
                    if (i11 >= iArr2.length) {
                        break;
                    }
                    i12 += CodedOutputByteBufferNano.computeInt32SizeNoTag(iArr2[i11]);
                    i11++;
                }
                computeSerializedSize = computeSerializedSize + i12 + (iArr2.length * 2);
            }
            int[] iArr4 = this.handoverFailureRat;
            if (iArr4 != null && iArr4.length > 0) {
                int i13 = 0;
                while (true) {
                    iArr = this.handoverFailureRat;
                    if (i10 >= iArr.length) {
                        break;
                    }
                    i13 += CodedOutputByteBufferNano.computeInt32SizeNoTag(iArr[i10]);
                    i10++;
                }
                computeSerializedSize = computeSerializedSize + i13 + (iArr.length * 2);
            }
            boolean z8 = this.isNonDds;
            if (z8) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(22, z8);
            }
            boolean z9 = this.isIwlanCrossSim;
            if (z9) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(23, z9);
            }
            boolean z10 = this.isNtn;
            if (z10) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(24, z10);
            }
            boolean z11 = this.isSatelliteTransport;
            if (z11) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(25, z11);
            }
            boolean z12 = this.isProvisioningProfile;
            return z12 ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(26, z12) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public DataCallSession mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.dimension = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.isMultiSim = codedInputByteBufferNano.readBool();
                        break;
                    case 24:
                        this.isEsim = codedInputByteBufferNano.readBool();
                        break;
                    case 40:
                        this.apnTypeBitmask = codedInputByteBufferNano.readInt32();
                        break;
                    case 48:
                        this.carrierId = codedInputByteBufferNano.readInt32();
                        break;
                    case 56:
                        this.isRoaming = codedInputByteBufferNano.readBool();
                        break;
                    case 64:
                        this.ratAtEnd = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.oosAtEnd = codedInputByteBufferNano.readBool();
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.ratSwitchCount = codedInputByteBufferNano.readInt64();
                        break;
                    case CallFailCause.INCOMPATIBLE_DESTINATION /* 88 */:
                        this.isOpportunistic = codedInputByteBufferNano.readBool();
                        break;
                    case 96:
                        this.ipType = codedInputByteBufferNano.readInt32();
                        break;
                    case 104:
                        this.setupFailed = codedInputByteBufferNano.readBool();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                        this.failureCause = codedInputByteBufferNano.readInt32();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH /* 120 */:
                        this.suggestedRetryMillis = codedInputByteBufferNano.readInt32();
                        break;
                    case 128:
                        this.deactivateReason = codedInputByteBufferNano.readInt32();
                        break;
                    case NetworkStackConstants.ICMPV6_NEIGHBOR_ADVERTISEMENT /* 136 */:
                        this.durationMinutes = codedInputByteBufferNano.readInt64();
                        break;
                    case 144:
                        this.ongoing = codedInputByteBufferNano.readBool();
                        break;
                    case 152:
                        this.bandAtEnd = codedInputByteBufferNano.readInt32();
                        break;
                    case SmsMessage.MAX_USER_DATA_SEPTETS /* 160 */:
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, SmsMessage.MAX_USER_DATA_SEPTETS);
                        int[] iArr = this.handoverFailureCauses;
                        int length = iArr == null ? 0 : iArr.length;
                        int i = repeatedFieldArrayLength + length;
                        int[] iArr2 = new int[i];
                        if (length != 0) {
                            System.arraycopy(iArr, 0, iArr2, 0, length);
                        }
                        while (length < i - 1) {
                            iArr2[length] = codedInputByteBufferNano.readInt32();
                            codedInputByteBufferNano.readTag();
                            length++;
                        }
                        iArr2[length] = codedInputByteBufferNano.readInt32();
                        this.handoverFailureCauses = iArr2;
                        break;
                    case 162:
                        int pushLimit = codedInputByteBufferNano.pushLimit(codedInputByteBufferNano.readRawVarint32());
                        int position = codedInputByteBufferNano.getPosition();
                        int i2 = 0;
                        while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                            codedInputByteBufferNano.readInt32();
                            i2++;
                        }
                        codedInputByteBufferNano.rewindToPosition(position);
                        int[] iArr3 = this.handoverFailureCauses;
                        int length2 = iArr3 == null ? 0 : iArr3.length;
                        int i3 = i2 + length2;
                        int[] iArr4 = new int[i3];
                        if (length2 != 0) {
                            System.arraycopy(iArr3, 0, iArr4, 0, length2);
                        }
                        while (length2 < i3) {
                            iArr4[length2] = codedInputByteBufferNano.readInt32();
                            length2++;
                        }
                        this.handoverFailureCauses = iArr4;
                        codedInputByteBufferNano.popLimit(pushLimit);
                        break;
                    case 168:
                        int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 168);
                        int[] iArr5 = this.handoverFailureRat;
                        int length3 = iArr5 == null ? 0 : iArr5.length;
                        int i4 = repeatedFieldArrayLength2 + length3;
                        int[] iArr6 = new int[i4];
                        if (length3 != 0) {
                            System.arraycopy(iArr5, 0, iArr6, 0, length3);
                        }
                        while (length3 < i4 - 1) {
                            iArr6[length3] = codedInputByteBufferNano.readInt32();
                            codedInputByteBufferNano.readTag();
                            length3++;
                        }
                        iArr6[length3] = codedInputByteBufferNano.readInt32();
                        this.handoverFailureRat = iArr6;
                        break;
                    case 170:
                        int pushLimit2 = codedInputByteBufferNano.pushLimit(codedInputByteBufferNano.readRawVarint32());
                        int position2 = codedInputByteBufferNano.getPosition();
                        int i5 = 0;
                        while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                            codedInputByteBufferNano.readInt32();
                            i5++;
                        }
                        codedInputByteBufferNano.rewindToPosition(position2);
                        int[] iArr7 = this.handoverFailureRat;
                        int length4 = iArr7 == null ? 0 : iArr7.length;
                        int i6 = i5 + length4;
                        int[] iArr8 = new int[i6];
                        if (length4 != 0) {
                            System.arraycopy(iArr7, 0, iArr8, 0, length4);
                        }
                        while (length4 < i6) {
                            iArr8[length4] = codedInputByteBufferNano.readInt32();
                            length4++;
                        }
                        this.handoverFailureRat = iArr8;
                        codedInputByteBufferNano.popLimit(pushLimit2);
                        break;
                    case 176:
                        this.isNonDds = codedInputByteBufferNano.readBool();
                        break;
                    case 184:
                        this.isIwlanCrossSim = codedInputByteBufferNano.readBool();
                        break;
                    case DnsPacket.DnsRecord.NAME_COMPRESSION /* 192 */:
                        this.isNtn = codedInputByteBufferNano.readBool();
                        break;
                    case ImsRttTextHandler.MAX_BUFFERING_DELAY_MILLIS /* 200 */:
                        this.isSatelliteTransport = codedInputByteBufferNano.readBool();
                        break;
                    case BerTlv.BER_PROACTIVE_COMMAND_TAG /* 208 */:
                        this.isProvisioningProfile = codedInputByteBufferNano.readBool();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static DataCallSession parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (DataCallSession) MessageNano.mergeFrom(new DataCallSession(), bArr);
        }

        public static DataCallSession parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new DataCallSession().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class CellularServiceState extends ExtendableMessageNano<CellularServiceState> {
        private static volatile CellularServiceState[] _emptyArray;
        public int carrierId;
        public int dataRat;
        public int dataRoamingType;
        public int foldState;
        public boolean isDataEnabled;
        public boolean isEmergencyOnly;
        public boolean isEndc;
        public boolean isInternetPdnUp;
        public boolean isIwlanCrossSim;
        public boolean isMultiSim;
        public boolean isNtn;
        public long lastUsedMillis;
        public boolean overrideVoiceService;
        public int simSlotIndex;
        public long totalTimeMillis;
        public int voiceRat;
        public int voiceRoamingType;

        public static CellularServiceState[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new CellularServiceState[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public CellularServiceState() {
            clear();
        }

        public CellularServiceState clear() {
            this.voiceRat = 0;
            this.dataRat = 0;
            this.voiceRoamingType = 0;
            this.dataRoamingType = 0;
            this.isEndc = false;
            this.simSlotIndex = 0;
            this.isMultiSim = false;
            this.carrierId = 0;
            this.totalTimeMillis = 0L;
            this.isEmergencyOnly = false;
            this.isInternetPdnUp = false;
            this.foldState = 0;
            this.overrideVoiceService = false;
            this.isDataEnabled = false;
            this.isIwlanCrossSim = false;
            this.isNtn = false;
            this.lastUsedMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.voiceRat;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.dataRat;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.voiceRoamingType;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.dataRoamingType;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            boolean z = this.isEndc;
            if (z) {
                codedOutputByteBufferNano.writeBool(5, z);
            }
            int i5 = this.simSlotIndex;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i5);
            }
            boolean z2 = this.isMultiSim;
            if (z2) {
                codedOutputByteBufferNano.writeBool(7, z2);
            }
            int i6 = this.carrierId;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(8, i6);
            }
            long j = this.totalTimeMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(9, j);
            }
            boolean z3 = this.isEmergencyOnly;
            if (z3) {
                codedOutputByteBufferNano.writeBool(10, z3);
            }
            boolean z4 = this.isInternetPdnUp;
            if (z4) {
                codedOutputByteBufferNano.writeBool(11, z4);
            }
            int i7 = this.foldState;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(12, i7);
            }
            boolean z5 = this.overrideVoiceService;
            if (z5) {
                codedOutputByteBufferNano.writeBool(13, z5);
            }
            boolean z6 = this.isDataEnabled;
            if (z6) {
                codedOutputByteBufferNano.writeBool(14, z6);
            }
            boolean z7 = this.isIwlanCrossSim;
            if (z7) {
                codedOutputByteBufferNano.writeBool(15, z7);
            }
            boolean z8 = this.isNtn;
            if (z8) {
                codedOutputByteBufferNano.writeBool(16, z8);
            }
            long j2 = this.lastUsedMillis;
            if (j2 != 0) {
                codedOutputByteBufferNano.writeInt64(10001, j2);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.voiceRat;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.dataRat;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.voiceRoamingType;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.dataRoamingType;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            boolean z = this.isEndc;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, z);
            }
            int i5 = this.simSlotIndex;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i5);
            }
            boolean z2 = this.isMultiSim;
            if (z2) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(7, z2);
            }
            int i6 = this.carrierId;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, i6);
            }
            long j = this.totalTimeMillis;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(9, j);
            }
            boolean z3 = this.isEmergencyOnly;
            if (z3) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(10, z3);
            }
            boolean z4 = this.isInternetPdnUp;
            if (z4) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(11, z4);
            }
            int i7 = this.foldState;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(12, i7);
            }
            boolean z5 = this.overrideVoiceService;
            if (z5) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(13, z5);
            }
            boolean z6 = this.isDataEnabled;
            if (z6) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(14, z6);
            }
            boolean z7 = this.isIwlanCrossSim;
            if (z7) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(15, z7);
            }
            boolean z8 = this.isNtn;
            if (z8) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(16, z8);
            }
            long j2 = this.lastUsedMillis;
            return j2 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(10001, j2) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public CellularServiceState mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.voiceRat = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.dataRat = codedInputByteBufferNano.readInt32();
                        break;
                    case 24:
                        this.voiceRoamingType = codedInputByteBufferNano.readInt32();
                        break;
                    case 32:
                        this.dataRoamingType = codedInputByteBufferNano.readInt32();
                        break;
                    case 40:
                        this.isEndc = codedInputByteBufferNano.readBool();
                        break;
                    case 48:
                        this.simSlotIndex = codedInputByteBufferNano.readInt32();
                        break;
                    case 56:
                        this.isMultiSim = codedInputByteBufferNano.readBool();
                        break;
                    case 64:
                        this.carrierId = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.totalTimeMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.isEmergencyOnly = codedInputByteBufferNano.readBool();
                        break;
                    case CallFailCause.INCOMPATIBLE_DESTINATION /* 88 */:
                        this.isInternetPdnUp = codedInputByteBufferNano.readBool();
                        break;
                    case 96:
                        this.foldState = codedInputByteBufferNano.readInt32();
                        break;
                    case 104:
                        this.overrideVoiceService = codedInputByteBufferNano.readBool();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                        this.isDataEnabled = codedInputByteBufferNano.readBool();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH /* 120 */:
                        this.isIwlanCrossSim = codedInputByteBufferNano.readBool();
                        break;
                    case 128:
                        this.isNtn = codedInputByteBufferNano.readBool();
                        break;
                    case 80008:
                        this.lastUsedMillis = codedInputByteBufferNano.readInt64();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static CellularServiceState parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (CellularServiceState) MessageNano.mergeFrom(new CellularServiceState(), bArr);
        }

        public static CellularServiceState parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new CellularServiceState().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class CellularDataServiceSwitch extends ExtendableMessageNano<CellularDataServiceSwitch> {
        private static volatile CellularDataServiceSwitch[] _emptyArray;
        public int carrierId;
        public boolean isMultiSim;
        public long lastUsedMillis;
        public int ratFrom;
        public int ratTo;
        public int simSlotIndex;
        public int switchCount;

        public static CellularDataServiceSwitch[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new CellularDataServiceSwitch[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public CellularDataServiceSwitch() {
            clear();
        }

        public CellularDataServiceSwitch clear() {
            this.ratFrom = 0;
            this.ratTo = 0;
            this.simSlotIndex = 0;
            this.isMultiSim = false;
            this.carrierId = 0;
            this.switchCount = 0;
            this.lastUsedMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.ratFrom;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.ratTo;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.simSlotIndex;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            boolean z = this.isMultiSim;
            if (z) {
                codedOutputByteBufferNano.writeBool(4, z);
            }
            int i4 = this.carrierId;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i4);
            }
            int i5 = this.switchCount;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i5);
            }
            long j = this.lastUsedMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(10001, j);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.ratFrom;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.ratTo;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.simSlotIndex;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            boolean z = this.isMultiSim;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(4, z);
            }
            int i4 = this.carrierId;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i4);
            }
            int i5 = this.switchCount;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i5);
            }
            long j = this.lastUsedMillis;
            return j != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(10001, j) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public CellularDataServiceSwitch mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.ratFrom = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.ratTo = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.simSlotIndex = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.isMultiSim = codedInputByteBufferNano.readBool();
                } else if (readTag == 40) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 48) {
                    this.switchCount = codedInputByteBufferNano.readInt32();
                } else if (readTag != 80008) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.lastUsedMillis = codedInputByteBufferNano.readInt64();
                }
            }
        }

        public static CellularDataServiceSwitch parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (CellularDataServiceSwitch) MessageNano.mergeFrom(new CellularDataServiceSwitch(), bArr);
        }

        public static CellularDataServiceSwitch parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new CellularDataServiceSwitch().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class ImsRegistrationTermination extends ExtendableMessageNano<ImsRegistrationTermination> {
        private static volatile ImsRegistrationTermination[] _emptyArray;
        public int carrierId;
        public int count;
        public int extraCode;
        public String extraMessage;
        public boolean isIwlanCrossSim;
        public boolean isMultiSim;
        public long lastUsedMillis;
        public int ratAtEnd;
        public int reasonCode;
        public boolean setupFailed;

        public static ImsRegistrationTermination[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new ImsRegistrationTermination[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public ImsRegistrationTermination() {
            clear();
        }

        public ImsRegistrationTermination clear() {
            this.carrierId = 0;
            this.isMultiSim = false;
            this.ratAtEnd = 0;
            this.setupFailed = false;
            this.reasonCode = 0;
            this.extraCode = 0;
            this.extraMessage = PhoneConfigurationManager.SSSS;
            this.count = 0;
            this.isIwlanCrossSim = false;
            this.lastUsedMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            boolean z = this.isMultiSim;
            if (z) {
                codedOutputByteBufferNano.writeBool(2, z);
            }
            int i2 = this.ratAtEnd;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i2);
            }
            boolean z2 = this.setupFailed;
            if (z2) {
                codedOutputByteBufferNano.writeBool(4, z2);
            }
            int i3 = this.reasonCode;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i3);
            }
            int i4 = this.extraCode;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i4);
            }
            if (!this.extraMessage.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(7, this.extraMessage);
            }
            int i5 = this.count;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(8, i5);
            }
            boolean z3 = this.isIwlanCrossSim;
            if (z3) {
                codedOutputByteBufferNano.writeBool(9, z3);
            }
            long j = this.lastUsedMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(10001, j);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            boolean z = this.isMultiSim;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(2, z);
            }
            int i2 = this.ratAtEnd;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i2);
            }
            boolean z2 = this.setupFailed;
            if (z2) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(4, z2);
            }
            int i3 = this.reasonCode;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i3);
            }
            int i4 = this.extraCode;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i4);
            }
            if (!this.extraMessage.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, this.extraMessage);
            }
            int i5 = this.count;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, i5);
            }
            boolean z3 = this.isIwlanCrossSim;
            if (z3) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(9, z3);
            }
            long j = this.lastUsedMillis;
            return j != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(10001, j) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public ImsRegistrationTermination mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.carrierId = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.isMultiSim = codedInputByteBufferNano.readBool();
                        break;
                    case 24:
                        this.ratAtEnd = codedInputByteBufferNano.readInt32();
                        break;
                    case 32:
                        this.setupFailed = codedInputByteBufferNano.readBool();
                        break;
                    case 40:
                        this.reasonCode = codedInputByteBufferNano.readInt32();
                        break;
                    case 48:
                        this.extraCode = codedInputByteBufferNano.readInt32();
                        break;
                    case 58:
                        this.extraMessage = codedInputByteBufferNano.readString();
                        break;
                    case 64:
                        this.count = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.isIwlanCrossSim = codedInputByteBufferNano.readBool();
                        break;
                    case 80008:
                        this.lastUsedMillis = codedInputByteBufferNano.readInt64();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static ImsRegistrationTermination parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (ImsRegistrationTermination) MessageNano.mergeFrom(new ImsRegistrationTermination(), bArr);
        }

        public static ImsRegistrationTermination parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new ImsRegistrationTermination().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class ImsRegistrationStats extends ExtendableMessageNano<ImsRegistrationStats> {
        private static volatile ImsRegistrationStats[] _emptyArray;
        public int carrierId;
        public boolean isIwlanCrossSim;
        public long lastUsedMillis;
        public int rat;
        public long registeredMillis;
        public int registeredTimes;
        public long registeringMillis;
        public int simSlotIndex;
        public long smsAvailableMillis;
        public long smsCapableMillis;
        public long unregisteredMillis;
        public long utAvailableMillis;
        public long utCapableMillis;
        public long videoAvailableMillis;
        public long videoCapableMillis;
        public long voiceAvailableMillis;
        public long voiceCapableMillis;

        public static ImsRegistrationStats[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new ImsRegistrationStats[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public ImsRegistrationStats() {
            clear();
        }

        public ImsRegistrationStats clear() {
            this.carrierId = 0;
            this.simSlotIndex = 0;
            this.rat = 0;
            this.registeredMillis = 0L;
            this.voiceCapableMillis = 0L;
            this.voiceAvailableMillis = 0L;
            this.smsCapableMillis = 0L;
            this.smsAvailableMillis = 0L;
            this.videoCapableMillis = 0L;
            this.videoAvailableMillis = 0L;
            this.utCapableMillis = 0L;
            this.utAvailableMillis = 0L;
            this.registeringMillis = 0L;
            this.unregisteredMillis = 0L;
            this.isIwlanCrossSim = false;
            this.registeredTimes = 0;
            this.lastUsedMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.simSlotIndex;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.rat;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            long j = this.registeredMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(4, j);
            }
            long j2 = this.voiceCapableMillis;
            if (j2 != 0) {
                codedOutputByteBufferNano.writeInt64(5, j2);
            }
            long j3 = this.voiceAvailableMillis;
            if (j3 != 0) {
                codedOutputByteBufferNano.writeInt64(6, j3);
            }
            long j4 = this.smsCapableMillis;
            if (j4 != 0) {
                codedOutputByteBufferNano.writeInt64(7, j4);
            }
            long j5 = this.smsAvailableMillis;
            if (j5 != 0) {
                codedOutputByteBufferNano.writeInt64(8, j5);
            }
            long j6 = this.videoCapableMillis;
            if (j6 != 0) {
                codedOutputByteBufferNano.writeInt64(9, j6);
            }
            long j7 = this.videoAvailableMillis;
            if (j7 != 0) {
                codedOutputByteBufferNano.writeInt64(10, j7);
            }
            long j8 = this.utCapableMillis;
            if (j8 != 0) {
                codedOutputByteBufferNano.writeInt64(11, j8);
            }
            long j9 = this.utAvailableMillis;
            if (j9 != 0) {
                codedOutputByteBufferNano.writeInt64(12, j9);
            }
            long j10 = this.registeringMillis;
            if (j10 != 0) {
                codedOutputByteBufferNano.writeInt64(13, j10);
            }
            long j11 = this.unregisteredMillis;
            if (j11 != 0) {
                codedOutputByteBufferNano.writeInt64(14, j11);
            }
            boolean z = this.isIwlanCrossSim;
            if (z) {
                codedOutputByteBufferNano.writeBool(15, z);
            }
            int i4 = this.registeredTimes;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(17, i4);
            }
            long j12 = this.lastUsedMillis;
            if (j12 != 0) {
                codedOutputByteBufferNano.writeInt64(10001, j12);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.simSlotIndex;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.rat;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            long j = this.registeredMillis;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, j);
            }
            long j2 = this.voiceCapableMillis;
            if (j2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(5, j2);
            }
            long j3 = this.voiceAvailableMillis;
            if (j3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(6, j3);
            }
            long j4 = this.smsCapableMillis;
            if (j4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(7, j4);
            }
            long j5 = this.smsAvailableMillis;
            if (j5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(8, j5);
            }
            long j6 = this.videoCapableMillis;
            if (j6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(9, j6);
            }
            long j7 = this.videoAvailableMillis;
            if (j7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(10, j7);
            }
            long j8 = this.utCapableMillis;
            if (j8 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(11, j8);
            }
            long j9 = this.utAvailableMillis;
            if (j9 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(12, j9);
            }
            long j10 = this.registeringMillis;
            if (j10 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(13, j10);
            }
            long j11 = this.unregisteredMillis;
            if (j11 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(14, j11);
            }
            boolean z = this.isIwlanCrossSim;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(15, z);
            }
            int i4 = this.registeredTimes;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(17, i4);
            }
            long j12 = this.lastUsedMillis;
            return j12 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(10001, j12) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public ImsRegistrationStats mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.carrierId = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.simSlotIndex = codedInputByteBufferNano.readInt32();
                        break;
                    case 24:
                        this.rat = codedInputByteBufferNano.readInt32();
                        break;
                    case 32:
                        this.registeredMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 40:
                        this.voiceCapableMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 48:
                        this.voiceAvailableMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 56:
                        this.smsCapableMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 64:
                        this.smsAvailableMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.videoCapableMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.videoAvailableMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case CallFailCause.INCOMPATIBLE_DESTINATION /* 88 */:
                        this.utCapableMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 96:
                        this.utAvailableMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 104:
                        this.registeringMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                        this.unregisteredMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH /* 120 */:
                        this.isIwlanCrossSim = codedInputByteBufferNano.readBool();
                        break;
                    case NetworkStackConstants.ICMPV6_NEIGHBOR_ADVERTISEMENT /* 136 */:
                        this.registeredTimes = codedInputByteBufferNano.readInt32();
                        break;
                    case 80008:
                        this.lastUsedMillis = codedInputByteBufferNano.readInt64();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static ImsRegistrationStats parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (ImsRegistrationStats) MessageNano.mergeFrom(new ImsRegistrationStats(), bArr);
        }

        public static ImsRegistrationStats parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new ImsRegistrationStats().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class NetworkRequests extends ExtendableMessageNano<NetworkRequests> {
        private static volatile NetworkRequests[] _emptyArray;
        public int carrierId;
        public int enterpriseReleaseCount;
        public int enterpriseRequestCount;

        public static NetworkRequests[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new NetworkRequests[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public NetworkRequests() {
            clear();
        }

        public NetworkRequests clear() {
            this.carrierId = 0;
            this.enterpriseRequestCount = 0;
            this.enterpriseReleaseCount = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.enterpriseRequestCount;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.enterpriseReleaseCount;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.enterpriseRequestCount;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.enterpriseReleaseCount;
            return i3 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(3, i3) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public NetworkRequests mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.enterpriseRequestCount = codedInputByteBufferNano.readInt32();
                } else if (readTag != 24) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.enterpriseReleaseCount = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static NetworkRequests parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (NetworkRequests) MessageNano.mergeFrom(new NetworkRequests(), bArr);
        }

        public static NetworkRequests parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new NetworkRequests().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class NetworkRequestsV2 extends ExtendableMessageNano<NetworkRequestsV2> {
        private static volatile NetworkRequestsV2[] _emptyArray;
        public int capability;
        public int carrierId;
        public int requestCount;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public interface NetworkCapability {
            public static final int CBS = 3;
            public static final int ENTERPRISE = 4;
            public static final int PRIORITIZE_BANDWIDTH = 2;
            public static final int PRIORITIZE_LATENCY = 1;
            public static final int SATELLITE_EIMS_RESTRICTED = 9;
            public static final int SATELLITE_IMS_RESTRICTED = 7;
            public static final int SATELLITE_INTERNET_RESTRICTED = 5;
            public static final int SATELLITE_MMS_RESTRICTED = 6;
            public static final int SATELLITE_SUPL_RESTRICTED = 10;
            public static final int SATELLITE_XCAP_RESTRICTED = 8;
            public static final int UNKNOWN = 0;
        }

        public static NetworkRequestsV2[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new NetworkRequestsV2[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public NetworkRequestsV2() {
            clear();
        }

        public NetworkRequestsV2 clear() {
            this.carrierId = 0;
            this.capability = 0;
            this.requestCount = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.capability;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.requestCount;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.capability;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.requestCount;
            return i3 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(3, i3) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public NetworkRequestsV2 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    int readInt32 = codedInputByteBufferNano.readInt32();
                    switch (readInt32) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            this.capability = readInt32;
                            break;
                    }
                } else if (readTag != 24) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.requestCount = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static NetworkRequestsV2 parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (NetworkRequestsV2) MessageNano.mergeFrom(new NetworkRequestsV2(), bArr);
        }

        public static NetworkRequestsV2 parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new NetworkRequestsV2().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class ImsRegistrationFeatureTagStats extends ExtendableMessageNano<ImsRegistrationFeatureTagStats> {
        private static volatile ImsRegistrationFeatureTagStats[] _emptyArray;
        public int carrierId;
        public int featureTagName;
        public long registeredMillis;
        public int registrationTech;
        public int slotId;

        public static ImsRegistrationFeatureTagStats[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new ImsRegistrationFeatureTagStats[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public ImsRegistrationFeatureTagStats() {
            clear();
        }

        public ImsRegistrationFeatureTagStats clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.featureTagName = 0;
            this.registrationTech = 0;
            this.registeredMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.featureTagName;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.registrationTech;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            long j = this.registeredMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(5, j);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.featureTagName;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.registrationTech;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            long j = this.registeredMillis;
            return j != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(5, j) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public ImsRegistrationFeatureTagStats mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.featureTagName = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.registrationTech = codedInputByteBufferNano.readInt32();
                } else if (readTag != 40) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.registeredMillis = codedInputByteBufferNano.readInt64();
                }
            }
        }

        public static ImsRegistrationFeatureTagStats parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (ImsRegistrationFeatureTagStats) MessageNano.mergeFrom(new ImsRegistrationFeatureTagStats(), bArr);
        }

        public static ImsRegistrationFeatureTagStats parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new ImsRegistrationFeatureTagStats().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class RcsClientProvisioningStats extends ExtendableMessageNano<RcsClientProvisioningStats> {
        private static volatile RcsClientProvisioningStats[] _emptyArray;
        public int carrierId;
        public int count;
        public int event;
        public int slotId;

        public static RcsClientProvisioningStats[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new RcsClientProvisioningStats[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public RcsClientProvisioningStats() {
            clear();
        }

        public RcsClientProvisioningStats clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.event = 0;
            this.count = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.event;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.count;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.event;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.count;
            return i4 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(4, i4) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public RcsClientProvisioningStats mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.event = codedInputByteBufferNano.readInt32();
                } else if (readTag != 32) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.count = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static RcsClientProvisioningStats parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (RcsClientProvisioningStats) MessageNano.mergeFrom(new RcsClientProvisioningStats(), bArr);
        }

        public static RcsClientProvisioningStats parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new RcsClientProvisioningStats().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class RcsAcsProvisioningStats extends ExtendableMessageNano<RcsAcsProvisioningStats> {
        private static volatile RcsAcsProvisioningStats[] _emptyArray;
        public int carrierId;
        public int count;
        public boolean isSingleRegistrationEnabled;
        public int responseCode;
        public int responseType;
        public int slotId;
        public long stateTimerMillis;

        public static RcsAcsProvisioningStats[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new RcsAcsProvisioningStats[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public RcsAcsProvisioningStats() {
            clear();
        }

        public RcsAcsProvisioningStats clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.responseCode = 0;
            this.responseType = 0;
            this.isSingleRegistrationEnabled = false;
            this.count = 0;
            this.stateTimerMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.responseCode;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.responseType;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            boolean z = this.isSingleRegistrationEnabled;
            if (z) {
                codedOutputByteBufferNano.writeBool(5, z);
            }
            int i5 = this.count;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i5);
            }
            long j = this.stateTimerMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(7, j);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.responseCode;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.responseType;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            boolean z = this.isSingleRegistrationEnabled;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, z);
            }
            int i5 = this.count;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i5);
            }
            long j = this.stateTimerMillis;
            return j != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(7, j) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public RcsAcsProvisioningStats mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.responseCode = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.responseType = codedInputByteBufferNano.readInt32();
                } else if (readTag == 40) {
                    this.isSingleRegistrationEnabled = codedInputByteBufferNano.readBool();
                } else if (readTag == 48) {
                    this.count = codedInputByteBufferNano.readInt32();
                } else if (readTag != 56) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.stateTimerMillis = codedInputByteBufferNano.readInt64();
                }
            }
        }

        public static RcsAcsProvisioningStats parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (RcsAcsProvisioningStats) MessageNano.mergeFrom(new RcsAcsProvisioningStats(), bArr);
        }

        public static RcsAcsProvisioningStats parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new RcsAcsProvisioningStats().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SipDelegateStats extends ExtendableMessageNano<SipDelegateStats> {
        private static volatile SipDelegateStats[] _emptyArray;
        public int carrierId;
        public int destroyReason;
        public int dimension;
        public int slotId;
        public long uptimeMillis;

        public static SipDelegateStats[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SipDelegateStats[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SipDelegateStats() {
            clear();
        }

        public SipDelegateStats clear() {
            this.dimension = 0;
            this.carrierId = 0;
            this.slotId = 0;
            this.destroyReason = 0;
            this.uptimeMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.dimension;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.carrierId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.slotId;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.destroyReason;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            long j = this.uptimeMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(5, j);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.dimension;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.carrierId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.slotId;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.destroyReason;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            long j = this.uptimeMillis;
            return j != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(5, j) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SipDelegateStats mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.dimension = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.destroyReason = codedInputByteBufferNano.readInt32();
                } else if (readTag != 40) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.uptimeMillis = codedInputByteBufferNano.readInt64();
                }
            }
        }

        public static SipDelegateStats parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SipDelegateStats) MessageNano.mergeFrom(new SipDelegateStats(), bArr);
        }

        public static SipDelegateStats parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SipDelegateStats().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SipTransportFeatureTagStats extends ExtendableMessageNano<SipTransportFeatureTagStats> {
        private static volatile SipTransportFeatureTagStats[] _emptyArray;
        public long associatedMillis;
        public int carrierId;
        public int featureTagName;
        public int sipTransportDeniedReason;
        public int sipTransportDeregisteredReason;
        public int slotId;

        public static SipTransportFeatureTagStats[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SipTransportFeatureTagStats[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SipTransportFeatureTagStats() {
            clear();
        }

        public SipTransportFeatureTagStats clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.featureTagName = 0;
            this.sipTransportDeniedReason = 0;
            this.sipTransportDeregisteredReason = 0;
            this.associatedMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.featureTagName;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.sipTransportDeniedReason;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            int i5 = this.sipTransportDeregisteredReason;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i5);
            }
            long j = this.associatedMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(6, j);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.featureTagName;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.sipTransportDeniedReason;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            int i5 = this.sipTransportDeregisteredReason;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i5);
            }
            long j = this.associatedMillis;
            return j != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(6, j) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SipTransportFeatureTagStats mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.featureTagName = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.sipTransportDeniedReason = codedInputByteBufferNano.readInt32();
                } else if (readTag == 40) {
                    this.sipTransportDeregisteredReason = codedInputByteBufferNano.readInt32();
                } else if (readTag != 48) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.associatedMillis = codedInputByteBufferNano.readInt64();
                }
            }
        }

        public static SipTransportFeatureTagStats parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SipTransportFeatureTagStats) MessageNano.mergeFrom(new SipTransportFeatureTagStats(), bArr);
        }

        public static SipTransportFeatureTagStats parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SipTransportFeatureTagStats().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SipMessageResponse extends ExtendableMessageNano<SipMessageResponse> {
        private static volatile SipMessageResponse[] _emptyArray;
        public int carrierId;
        public int count;
        public int messageError;
        public int sipMessageDirection;
        public int sipMessageMethod;
        public int sipMessageResponse;
        public int slotId;

        public static SipMessageResponse[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SipMessageResponse[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SipMessageResponse() {
            clear();
        }

        public SipMessageResponse clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.sipMessageMethod = 0;
            this.sipMessageResponse = 0;
            this.sipMessageDirection = 0;
            this.messageError = 0;
            this.count = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.sipMessageMethod;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.sipMessageResponse;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            int i5 = this.sipMessageDirection;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i5);
            }
            int i6 = this.messageError;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i6);
            }
            int i7 = this.count;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i7);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.sipMessageMethod;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.sipMessageResponse;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            int i5 = this.sipMessageDirection;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i5);
            }
            int i6 = this.messageError;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i6);
            }
            int i7 = this.count;
            return i7 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(7, i7) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SipMessageResponse mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.sipMessageMethod = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.sipMessageResponse = codedInputByteBufferNano.readInt32();
                } else if (readTag == 40) {
                    this.sipMessageDirection = codedInputByteBufferNano.readInt32();
                } else if (readTag == 48) {
                    this.messageError = codedInputByteBufferNano.readInt32();
                } else if (readTag != 56) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.count = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static SipMessageResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SipMessageResponse) MessageNano.mergeFrom(new SipMessageResponse(), bArr);
        }

        public static SipMessageResponse parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SipMessageResponse().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SipTransportSession extends ExtendableMessageNano<SipTransportSession> {
        private static volatile SipTransportSession[] _emptyArray;
        public int carrierId;
        public int endedGracefullyCount;
        public boolean isEndedGracefully;
        public int sessionCount;
        public int sessionMethod;
        public int sipMessageDirection;
        public int sipResponse;
        public int slotId;

        public static SipTransportSession[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SipTransportSession[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SipTransportSession() {
            clear();
        }

        public SipTransportSession clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.sessionMethod = 0;
            this.sipMessageDirection = 0;
            this.sipResponse = 0;
            this.sessionCount = 0;
            this.endedGracefullyCount = 0;
            this.isEndedGracefully = false;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.sessionMethod;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.sipMessageDirection;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            int i5 = this.sipResponse;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i5);
            }
            int i6 = this.sessionCount;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i6);
            }
            int i7 = this.endedGracefullyCount;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i7);
            }
            boolean z = this.isEndedGracefully;
            if (z) {
                codedOutputByteBufferNano.writeBool(10001, z);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.sessionMethod;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.sipMessageDirection;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            int i5 = this.sipResponse;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i5);
            }
            int i6 = this.sessionCount;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i6);
            }
            int i7 = this.endedGracefullyCount;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i7);
            }
            boolean z = this.isEndedGracefully;
            return z ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(10001, z) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SipTransportSession mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.sessionMethod = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.sipMessageDirection = codedInputByteBufferNano.readInt32();
                } else if (readTag == 40) {
                    this.sipResponse = codedInputByteBufferNano.readInt32();
                } else if (readTag == 48) {
                    this.sessionCount = codedInputByteBufferNano.readInt32();
                } else if (readTag == 56) {
                    this.endedGracefullyCount = codedInputByteBufferNano.readInt32();
                } else if (readTag != 80008) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.isEndedGracefully = codedInputByteBufferNano.readBool();
                }
            }
        }

        public static SipTransportSession parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SipTransportSession) MessageNano.mergeFrom(new SipTransportSession(), bArr);
        }

        public static SipTransportSession parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SipTransportSession().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class ImsDedicatedBearerListenerEvent extends ExtendableMessageNano<ImsDedicatedBearerListenerEvent> {
        private static volatile ImsDedicatedBearerListenerEvent[] _emptyArray;
        public int carrierId;
        public boolean dedicatedBearerEstablished;
        public int eventCount;
        public int qci;
        public int ratAtEnd;
        public int slotId;

        public static ImsDedicatedBearerListenerEvent[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new ImsDedicatedBearerListenerEvent[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public ImsDedicatedBearerListenerEvent() {
            clear();
        }

        public ImsDedicatedBearerListenerEvent clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.ratAtEnd = 0;
            this.qci = 0;
            this.dedicatedBearerEstablished = false;
            this.eventCount = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.ratAtEnd;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.qci;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            boolean z = this.dedicatedBearerEstablished;
            if (z) {
                codedOutputByteBufferNano.writeBool(5, z);
            }
            int i5 = this.eventCount;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i5);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.ratAtEnd;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.qci;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            boolean z = this.dedicatedBearerEstablished;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, z);
            }
            int i5 = this.eventCount;
            return i5 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(6, i5) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public ImsDedicatedBearerListenerEvent mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.ratAtEnd = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.qci = codedInputByteBufferNano.readInt32();
                } else if (readTag == 40) {
                    this.dedicatedBearerEstablished = codedInputByteBufferNano.readBool();
                } else if (readTag != 48) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.eventCount = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static ImsDedicatedBearerListenerEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (ImsDedicatedBearerListenerEvent) MessageNano.mergeFrom(new ImsDedicatedBearerListenerEvent(), bArr);
        }

        public static ImsDedicatedBearerListenerEvent parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new ImsDedicatedBearerListenerEvent().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class ImsDedicatedBearerEvent extends ExtendableMessageNano<ImsDedicatedBearerEvent> {
        private static volatile ImsDedicatedBearerEvent[] _emptyArray;
        public int bearerState;
        public int carrierId;
        public int count;
        public boolean hasListeners;
        public boolean localConnectionInfoReceived;
        public int qci;
        public int ratAtEnd;
        public boolean remoteConnectionInfoReceived;
        public int slotId;

        public static ImsDedicatedBearerEvent[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new ImsDedicatedBearerEvent[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public ImsDedicatedBearerEvent() {
            clear();
        }

        public ImsDedicatedBearerEvent clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.ratAtEnd = 0;
            this.qci = 0;
            this.bearerState = 0;
            this.localConnectionInfoReceived = false;
            this.remoteConnectionInfoReceived = false;
            this.hasListeners = false;
            this.count = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.ratAtEnd;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.qci;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            int i5 = this.bearerState;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i5);
            }
            boolean z = this.localConnectionInfoReceived;
            if (z) {
                codedOutputByteBufferNano.writeBool(6, z);
            }
            boolean z2 = this.remoteConnectionInfoReceived;
            if (z2) {
                codedOutputByteBufferNano.writeBool(7, z2);
            }
            boolean z3 = this.hasListeners;
            if (z3) {
                codedOutputByteBufferNano.writeBool(8, z3);
            }
            int i6 = this.count;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(9, i6);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.ratAtEnd;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.qci;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            int i5 = this.bearerState;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i5);
            }
            boolean z = this.localConnectionInfoReceived;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(6, z);
            }
            boolean z2 = this.remoteConnectionInfoReceived;
            if (z2) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(7, z2);
            }
            boolean z3 = this.hasListeners;
            if (z3) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(8, z3);
            }
            int i6 = this.count;
            return i6 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(9, i6) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public ImsDedicatedBearerEvent mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.ratAtEnd = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.qci = codedInputByteBufferNano.readInt32();
                } else if (readTag == 40) {
                    this.bearerState = codedInputByteBufferNano.readInt32();
                } else if (readTag == 48) {
                    this.localConnectionInfoReceived = codedInputByteBufferNano.readBool();
                } else if (readTag == 56) {
                    this.remoteConnectionInfoReceived = codedInputByteBufferNano.readBool();
                } else if (readTag == 64) {
                    this.hasListeners = codedInputByteBufferNano.readBool();
                } else if (readTag != 72) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.count = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static ImsDedicatedBearerEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (ImsDedicatedBearerEvent) MessageNano.mergeFrom(new ImsDedicatedBearerEvent(), bArr);
        }

        public static ImsDedicatedBearerEvent parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new ImsDedicatedBearerEvent().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class ImsRegistrationServiceDescStats extends ExtendableMessageNano<ImsRegistrationServiceDescStats> {
        private static volatile ImsRegistrationServiceDescStats[] _emptyArray;
        public int carrierId;
        public long publishedMillis;
        public int registrationTech;
        public int serviceIdName;
        public float serviceIdVersion;
        public int slotId;

        public static ImsRegistrationServiceDescStats[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new ImsRegistrationServiceDescStats[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public ImsRegistrationServiceDescStats() {
            clear();
        }

        public ImsRegistrationServiceDescStats clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.serviceIdName = 0;
            this.serviceIdVersion = 0.0f;
            this.registrationTech = 0;
            this.publishedMillis = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.serviceIdName;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            if (Float.floatToIntBits(this.serviceIdVersion) != Float.floatToIntBits(0.0f)) {
                codedOutputByteBufferNano.writeFloat(4, this.serviceIdVersion);
            }
            int i4 = this.registrationTech;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i4);
            }
            long j = this.publishedMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(6, j);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.serviceIdName;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            if (Float.floatToIntBits(this.serviceIdVersion) != Float.floatToIntBits(0.0f)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeFloatSize(4, this.serviceIdVersion);
            }
            int i4 = this.registrationTech;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i4);
            }
            long j = this.publishedMillis;
            return j != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(6, j) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public ImsRegistrationServiceDescStats mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.serviceIdName = codedInputByteBufferNano.readInt32();
                } else if (readTag == 37) {
                    this.serviceIdVersion = codedInputByteBufferNano.readFloat();
                } else if (readTag == 40) {
                    this.registrationTech = codedInputByteBufferNano.readInt32();
                } else if (readTag != 48) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.publishedMillis = codedInputByteBufferNano.readInt64();
                }
            }
        }

        public static ImsRegistrationServiceDescStats parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (ImsRegistrationServiceDescStats) MessageNano.mergeFrom(new ImsRegistrationServiceDescStats(), bArr);
        }

        public static ImsRegistrationServiceDescStats parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new ImsRegistrationServiceDescStats().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class UceEventStats extends ExtendableMessageNano<UceEventStats> {
        private static volatile UceEventStats[] _emptyArray;
        public int carrierId;
        public int commandCode;
        public int count;
        public int networkResponse;
        public int slotId;
        public boolean successful;
        public int type;

        public static UceEventStats[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new UceEventStats[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public UceEventStats() {
            clear();
        }

        public UceEventStats clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.type = 0;
            this.successful = false;
            this.commandCode = 0;
            this.networkResponse = 0;
            this.count = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.type;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            boolean z = this.successful;
            if (z) {
                codedOutputByteBufferNano.writeBool(4, z);
            }
            int i4 = this.commandCode;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i4);
            }
            int i5 = this.networkResponse;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i5);
            }
            int i6 = this.count;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i6);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.type;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            boolean z = this.successful;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(4, z);
            }
            int i4 = this.commandCode;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i4);
            }
            int i5 = this.networkResponse;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i5);
            }
            int i6 = this.count;
            return i6 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(7, i6) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public UceEventStats mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.type = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.successful = codedInputByteBufferNano.readBool();
                } else if (readTag == 40) {
                    this.commandCode = codedInputByteBufferNano.readInt32();
                } else if (readTag == 48) {
                    this.networkResponse = codedInputByteBufferNano.readInt32();
                } else if (readTag != 56) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.count = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static UceEventStats parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (UceEventStats) MessageNano.mergeFrom(new UceEventStats(), bArr);
        }

        public static UceEventStats parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new UceEventStats().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class PresenceNotifyEvent extends ExtendableMessageNano<PresenceNotifyEvent> {
        private static volatile PresenceNotifyEvent[] _emptyArray;
        public int carrierId;
        public boolean contentBodyReceived;
        public int count;
        public int mmtelCapsCount;
        public int noCapsCount;
        public int rcsCapsCount;
        public int reason;
        public int slotId;

        public static PresenceNotifyEvent[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new PresenceNotifyEvent[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public PresenceNotifyEvent() {
            clear();
        }

        public PresenceNotifyEvent clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.reason = 0;
            this.contentBodyReceived = false;
            this.rcsCapsCount = 0;
            this.mmtelCapsCount = 0;
            this.noCapsCount = 0;
            this.count = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.reason;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            boolean z = this.contentBodyReceived;
            if (z) {
                codedOutputByteBufferNano.writeBool(4, z);
            }
            int i4 = this.rcsCapsCount;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i4);
            }
            int i5 = this.mmtelCapsCount;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i5);
            }
            int i6 = this.noCapsCount;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i6);
            }
            int i7 = this.count;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(8, i7);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.reason;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            boolean z = this.contentBodyReceived;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(4, z);
            }
            int i4 = this.rcsCapsCount;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i4);
            }
            int i5 = this.mmtelCapsCount;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i5);
            }
            int i6 = this.noCapsCount;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i6);
            }
            int i7 = this.count;
            return i7 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(8, i7) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public PresenceNotifyEvent mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.reason = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.contentBodyReceived = codedInputByteBufferNano.readBool();
                } else if (readTag == 40) {
                    this.rcsCapsCount = codedInputByteBufferNano.readInt32();
                } else if (readTag == 48) {
                    this.mmtelCapsCount = codedInputByteBufferNano.readInt32();
                } else if (readTag == 56) {
                    this.noCapsCount = codedInputByteBufferNano.readInt32();
                } else if (readTag != 64) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.count = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static PresenceNotifyEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (PresenceNotifyEvent) MessageNano.mergeFrom(new PresenceNotifyEvent(), bArr);
        }

        public static PresenceNotifyEvent parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new PresenceNotifyEvent().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class GbaEvent extends ExtendableMessageNano<GbaEvent> {
        private static volatile GbaEvent[] _emptyArray;
        public int carrierId;
        public int count;
        public int failedReason;
        public int slotId;
        public boolean successful;

        public static GbaEvent[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new GbaEvent[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public GbaEvent() {
            clear();
        }

        public GbaEvent clear() {
            this.carrierId = 0;
            this.slotId = 0;
            this.successful = false;
            this.failedReason = 0;
            this.count = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            boolean z = this.successful;
            if (z) {
                codedOutputByteBufferNano.writeBool(3, z);
            }
            int i3 = this.failedReason;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i3);
            }
            int i4 = this.count;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i4);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.slotId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            boolean z = this.successful;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, z);
            }
            int i3 = this.failedReason;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i3);
            }
            int i4 = this.count;
            return i4 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(5, i4) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public GbaEvent mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.slotId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.successful = codedInputByteBufferNano.readBool();
                } else if (readTag == 32) {
                    this.failedReason = codedInputByteBufferNano.readInt32();
                } else if (readTag != 40) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.count = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static GbaEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (GbaEvent) MessageNano.mergeFrom(new GbaEvent(), bArr);
        }

        public static GbaEvent parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new GbaEvent().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class UnmeteredNetworks extends ExtendableMessageNano<UnmeteredNetworks> {
        private static volatile UnmeteredNetworks[] _emptyArray;
        public int carrierId;
        public int phoneId;
        public long unmeteredNetworksBitmask;

        public static UnmeteredNetworks[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new UnmeteredNetworks[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public UnmeteredNetworks() {
            clear();
        }

        public UnmeteredNetworks clear() {
            this.phoneId = 0;
            this.carrierId = 0;
            this.unmeteredNetworksBitmask = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.phoneId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.carrierId;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            long j = this.unmeteredNetworksBitmask;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(3, j);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.phoneId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.carrierId;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            long j = this.unmeteredNetworksBitmask;
            return j != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(3, j) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public UnmeteredNetworks mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.phoneId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag != 24) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.unmeteredNetworksBitmask = codedInputByteBufferNano.readInt64();
                }
            }
        }

        public static UnmeteredNetworks parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (UnmeteredNetworks) MessageNano.mergeFrom(new UnmeteredNetworks(), bArr);
        }

        public static UnmeteredNetworks parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new UnmeteredNetworks().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class OutgoingShortCodeSms extends ExtendableMessageNano<OutgoingShortCodeSms> {
        private static volatile OutgoingShortCodeSms[] _emptyArray;
        public int category;
        public int shortCodeSmsCount;
        public int xmlVersion;

        public static OutgoingShortCodeSms[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new OutgoingShortCodeSms[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public OutgoingShortCodeSms() {
            clear();
        }

        public OutgoingShortCodeSms clear() {
            this.category = 0;
            this.xmlVersion = 0;
            this.shortCodeSmsCount = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.category;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.xmlVersion;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.shortCodeSmsCount;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.category;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.xmlVersion;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.shortCodeSmsCount;
            return i3 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(3, i3) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public OutgoingShortCodeSms mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.category = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.xmlVersion = codedInputByteBufferNano.readInt32();
                } else if (readTag != 24) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.shortCodeSmsCount = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static OutgoingShortCodeSms parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (OutgoingShortCodeSms) MessageNano.mergeFrom(new OutgoingShortCodeSms(), bArr);
        }

        public static OutgoingShortCodeSms parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new OutgoingShortCodeSms().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class EmergencyNumbersInfo extends ExtendableMessageNano<EmergencyNumbersInfo> {
        private static volatile EmergencyNumbersInfo[] _emptyArray;
        public int assetVersion;
        public String countryIso;
        public boolean isDbVersionIgnored;
        public String mnc;
        public String number;
        public int otaVersion;
        public int route;
        public int[] serviceCategories;
        public int[] sources;
        public String[] urns;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public interface CallRoute {
            public static final int EMERGENCY_CALL_ROUTE_EMERGENCY = 1;
            public static final int EMERGENCY_CALL_ROUTE_NORMAL = 2;
            public static final int EMERGENCY_CALL_ROUTE_UNKNOWN = 0;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public interface ServiceCategory {
            public static final int EMERGENCY_SERVICE_CATEGORY_AIEC = 7;
            public static final int EMERGENCY_SERVICE_CATEGORY_AMBULANCE = 2;
            public static final int EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE = 3;
            public static final int EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD = 4;
            public static final int EMERGENCY_SERVICE_CATEGORY_MIEC = 6;
            public static final int EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE = 5;
            public static final int EMERGENCY_SERVICE_CATEGORY_POLICE = 1;
            public static final int EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED = 0;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public interface Source {
            public static final int EMERGENCY_NUMBER_SOURCE_DATABASE = 2;
            public static final int EMERGENCY_NUMBER_SOURCE_DEFAULT = 4;
            public static final int EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG = 3;
            public static final int EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING = 0;
            public static final int EMERGENCY_NUMBER_SOURCE_SIM = 1;
        }

        public static EmergencyNumbersInfo[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new EmergencyNumbersInfo[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public EmergencyNumbersInfo() {
            clear();
        }

        public EmergencyNumbersInfo clear() {
            this.isDbVersionIgnored = false;
            this.assetVersion = 0;
            this.otaVersion = 0;
            this.number = PhoneConfigurationManager.SSSS;
            this.countryIso = PhoneConfigurationManager.SSSS;
            this.mnc = PhoneConfigurationManager.SSSS;
            this.route = 0;
            this.urns = WireFormatNano.EMPTY_STRING_ARRAY;
            int[] iArr = WireFormatNano.EMPTY_INT_ARRAY;
            this.serviceCategories = iArr;
            this.sources = iArr;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            boolean z = this.isDbVersionIgnored;
            if (z) {
                codedOutputByteBufferNano.writeBool(1, z);
            }
            int i = this.assetVersion;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(2, i);
            }
            int i2 = this.otaVersion;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i2);
            }
            if (!this.number.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(4, this.number);
            }
            if (!this.countryIso.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(5, this.countryIso);
            }
            if (!this.mnc.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(6, this.mnc);
            }
            int i3 = this.route;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i3);
            }
            String[] strArr = this.urns;
            int i4 = 0;
            if (strArr != null && strArr.length > 0) {
                int i5 = 0;
                while (true) {
                    String[] strArr2 = this.urns;
                    if (i5 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i5];
                    if (str != null) {
                        codedOutputByteBufferNano.writeString(8, str);
                    }
                    i5++;
                }
            }
            int[] iArr = this.serviceCategories;
            if (iArr != null && iArr.length > 0) {
                int i6 = 0;
                while (true) {
                    int[] iArr2 = this.serviceCategories;
                    if (i6 >= iArr2.length) {
                        break;
                    }
                    codedOutputByteBufferNano.writeInt32(9, iArr2[i6]);
                    i6++;
                }
            }
            int[] iArr3 = this.sources;
            if (iArr3 != null && iArr3.length > 0) {
                while (true) {
                    int[] iArr4 = this.sources;
                    if (i4 >= iArr4.length) {
                        break;
                    }
                    codedOutputByteBufferNano.writeInt32(10, iArr4[i4]);
                    i4++;
                }
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int[] iArr;
            int computeSerializedSize = super.computeSerializedSize();
            boolean z = this.isDbVersionIgnored;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z);
            }
            int i = this.assetVersion;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i);
            }
            int i2 = this.otaVersion;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i2);
            }
            if (!this.number.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.number);
            }
            if (!this.countryIso.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.countryIso);
            }
            if (!this.mnc.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.mnc);
            }
            int i3 = this.route;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i3);
            }
            String[] strArr = this.urns;
            int i4 = 0;
            if (strArr != null && strArr.length > 0) {
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    String[] strArr2 = this.urns;
                    if (i5 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i5];
                    if (str != null) {
                        i7++;
                        i6 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                    }
                    i5++;
                }
                computeSerializedSize = computeSerializedSize + i6 + i7;
            }
            int[] iArr2 = this.serviceCategories;
            if (iArr2 != null && iArr2.length > 0) {
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    iArr = this.serviceCategories;
                    if (i8 >= iArr.length) {
                        break;
                    }
                    i9 += CodedOutputByteBufferNano.computeInt32SizeNoTag(iArr[i8]);
                    i8++;
                }
                computeSerializedSize = computeSerializedSize + i9 + iArr.length;
            }
            int[] iArr3 = this.sources;
            if (iArr3 == null || iArr3.length <= 0) {
                return computeSerializedSize;
            }
            int i10 = 0;
            while (true) {
                int[] iArr4 = this.sources;
                if (i4 < iArr4.length) {
                    i10 += CodedOutputByteBufferNano.computeInt32SizeNoTag(iArr4[i4]);
                    i4++;
                } else {
                    return computeSerializedSize + i10 + iArr4.length;
                }
            }
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public EmergencyNumbersInfo mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.isDbVersionIgnored = codedInputByteBufferNano.readBool();
                        break;
                    case 16:
                        this.assetVersion = codedInputByteBufferNano.readInt32();
                        break;
                    case 24:
                        this.otaVersion = codedInputByteBufferNano.readInt32();
                        break;
                    case 34:
                        this.number = codedInputByteBufferNano.readString();
                        break;
                    case 42:
                        this.countryIso = codedInputByteBufferNano.readString();
                        break;
                    case 50:
                        this.mnc = codedInputByteBufferNano.readString();
                        break;
                    case 56:
                        int readInt32 = codedInputByteBufferNano.readInt32();
                        if (readInt32 != 0 && readInt32 != 1 && readInt32 != 2) {
                            break;
                        } else {
                            this.route = readInt32;
                            break;
                        }
                    case 66:
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 66);
                        String[] strArr = this.urns;
                        int length = strArr == null ? 0 : strArr.length;
                        int i = repeatedFieldArrayLength + length;
                        String[] strArr2 = new String[i];
                        if (length != 0) {
                            System.arraycopy(strArr, 0, strArr2, 0, length);
                        }
                        while (length < i - 1) {
                            strArr2[length] = codedInputByteBufferNano.readString();
                            codedInputByteBufferNano.readTag();
                            length++;
                        }
                        strArr2[length] = codedInputByteBufferNano.readString();
                        this.urns = strArr2;
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 72);
                        int[] iArr = new int[repeatedFieldArrayLength2];
                        int i2 = 0;
                        for (int i3 = 0; i3 < repeatedFieldArrayLength2; i3++) {
                            if (i3 != 0) {
                                codedInputByteBufferNano.readTag();
                            }
                            int readInt322 = codedInputByteBufferNano.readInt32();
                            switch (readInt322) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                    iArr[i2] = readInt322;
                                    i2++;
                                    break;
                            }
                        }
                        if (i2 == 0) {
                            break;
                        } else {
                            int[] iArr2 = this.serviceCategories;
                            int length2 = iArr2 == null ? 0 : iArr2.length;
                            if (length2 == 0 && i2 == repeatedFieldArrayLength2) {
                                this.serviceCategories = iArr;
                                break;
                            } else {
                                int[] iArr3 = new int[length2 + i2];
                                if (length2 != 0) {
                                    System.arraycopy(iArr2, 0, iArr3, 0, length2);
                                }
                                System.arraycopy(iArr, 0, iArr3, length2, i2);
                                this.serviceCategories = iArr3;
                                break;
                            }
                        }
                    case RadioNVItems.RIL_NV_LTE_SCAN_PRIORITY_25 /* 74 */:
                        int pushLimit = codedInputByteBufferNano.pushLimit(codedInputByteBufferNano.readRawVarint32());
                        int position = codedInputByteBufferNano.getPosition();
                        int i4 = 0;
                        while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                            switch (codedInputByteBufferNano.readInt32()) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                    i4++;
                                    break;
                            }
                        }
                        if (i4 != 0) {
                            codedInputByteBufferNano.rewindToPosition(position);
                            int[] iArr4 = this.serviceCategories;
                            int length3 = iArr4 == null ? 0 : iArr4.length;
                            int[] iArr5 = new int[i4 + length3];
                            if (length3 != 0) {
                                System.arraycopy(iArr4, 0, iArr5, 0, length3);
                            }
                            while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                                int readInt323 = codedInputByteBufferNano.readInt32();
                                switch (readInt323) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                        iArr5[length3] = readInt323;
                                        length3++;
                                        break;
                                }
                            }
                            this.serviceCategories = iArr5;
                        }
                        codedInputByteBufferNano.popLimit(pushLimit);
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 80);
                        int[] iArr6 = new int[repeatedFieldArrayLength3];
                        int i5 = 0;
                        for (int i6 = 0; i6 < repeatedFieldArrayLength3; i6++) {
                            if (i6 != 0) {
                                codedInputByteBufferNano.readTag();
                            }
                            int readInt324 = codedInputByteBufferNano.readInt32();
                            if (readInt324 == 0 || readInt324 == 1 || readInt324 == 2 || readInt324 == 3 || readInt324 == 4) {
                                iArr6[i5] = readInt324;
                                i5++;
                            }
                        }
                        if (i5 == 0) {
                            break;
                        } else {
                            int[] iArr7 = this.sources;
                            int length4 = iArr7 == null ? 0 : iArr7.length;
                            if (length4 == 0 && i5 == repeatedFieldArrayLength3) {
                                this.sources = iArr6;
                                break;
                            } else {
                                int[] iArr8 = new int[length4 + i5];
                                if (length4 != 0) {
                                    System.arraycopy(iArr7, 0, iArr8, 0, length4);
                                }
                                System.arraycopy(iArr6, 0, iArr8, length4, i5);
                                this.sources = iArr8;
                                break;
                            }
                        }
                    case RadioNVItems.RIL_NV_LTE_BSR_MAX_TIME /* 82 */:
                        int pushLimit2 = codedInputByteBufferNano.pushLimit(codedInputByteBufferNano.readRawVarint32());
                        int position2 = codedInputByteBufferNano.getPosition();
                        int i7 = 0;
                        while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                            int readInt325 = codedInputByteBufferNano.readInt32();
                            if (readInt325 == 0 || readInt325 == 1 || readInt325 == 2 || readInt325 == 3 || readInt325 == 4) {
                                i7++;
                            }
                        }
                        if (i7 != 0) {
                            codedInputByteBufferNano.rewindToPosition(position2);
                            int[] iArr9 = this.sources;
                            int length5 = iArr9 == null ? 0 : iArr9.length;
                            int[] iArr10 = new int[i7 + length5];
                            if (length5 != 0) {
                                System.arraycopy(iArr9, 0, iArr10, 0, length5);
                            }
                            while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                                int readInt326 = codedInputByteBufferNano.readInt32();
                                if (readInt326 == 0 || readInt326 == 1 || readInt326 == 2 || readInt326 == 3 || readInt326 == 4) {
                                    iArr10[length5] = readInt326;
                                    length5++;
                                }
                            }
                            this.sources = iArr10;
                        }
                        codedInputByteBufferNano.popLimit(pushLimit2);
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static EmergencyNumbersInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (EmergencyNumbersInfo) MessageNano.mergeFrom(new EmergencyNumbersInfo(), bArr);
        }

        public static EmergencyNumbersInfo parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new EmergencyNumbersInfo().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteController extends ExtendableMessageNano<SatelliteController> {
        private static volatile SatelliteController[] _emptyArray;
        public int countOfAllowedSatelliteAccess;
        public int countOfDatagramTypeKeepAliveFail;
        public int countOfDatagramTypeKeepAliveSuccess;
        public int countOfDatagramTypeLocationSharingFail;
        public int countOfDatagramTypeLocationSharingSuccess;
        public int countOfDatagramTypeSosSmsFail;
        public int countOfDatagramTypeSosSmsSuccess;
        public int countOfDemoModeIncomingDatagramFail;
        public int countOfDemoModeIncomingDatagramSuccess;
        public int countOfDemoModeOutgoingDatagramFail;
        public int countOfDemoModeOutgoingDatagramSuccess;
        public int countOfDemoModeSatelliteServiceEnablementsFail;
        public int countOfDemoModeSatelliteServiceEnablementsSuccess;
        public int countOfDeprovisionFail;
        public int countOfDeprovisionSuccess;
        public int countOfDisallowedSatelliteAccess;
        public int countOfIncomingDatagramFail;
        public int countOfIncomingDatagramSuccess;
        public int countOfOutgoingDatagramFail;
        public int countOfOutgoingDatagramSuccess;
        public int countOfProvisionFail;
        public int countOfProvisionSuccess;
        public int countOfSatelliteAccessCheckFail;
        public int countOfSatelliteServiceEnablementsFail;
        public int countOfSatelliteServiceEnablementsSuccess;
        public int totalBatteryChargedTimeSec;
        public int totalBatteryConsumptionPercent;
        public int totalServiceUptimeSec;

        public static SatelliteController[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteController[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteController() {
            clear();
        }

        public SatelliteController clear() {
            this.countOfSatelliteServiceEnablementsSuccess = 0;
            this.countOfSatelliteServiceEnablementsFail = 0;
            this.countOfOutgoingDatagramSuccess = 0;
            this.countOfOutgoingDatagramFail = 0;
            this.countOfIncomingDatagramSuccess = 0;
            this.countOfIncomingDatagramFail = 0;
            this.countOfDatagramTypeSosSmsSuccess = 0;
            this.countOfDatagramTypeSosSmsFail = 0;
            this.countOfDatagramTypeLocationSharingSuccess = 0;
            this.countOfDatagramTypeLocationSharingFail = 0;
            this.countOfProvisionSuccess = 0;
            this.countOfProvisionFail = 0;
            this.countOfDeprovisionSuccess = 0;
            this.countOfDeprovisionFail = 0;
            this.totalServiceUptimeSec = 0;
            this.totalBatteryConsumptionPercent = 0;
            this.totalBatteryChargedTimeSec = 0;
            this.countOfDemoModeSatelliteServiceEnablementsSuccess = 0;
            this.countOfDemoModeSatelliteServiceEnablementsFail = 0;
            this.countOfDemoModeOutgoingDatagramSuccess = 0;
            this.countOfDemoModeOutgoingDatagramFail = 0;
            this.countOfDemoModeIncomingDatagramSuccess = 0;
            this.countOfDemoModeIncomingDatagramFail = 0;
            this.countOfDatagramTypeKeepAliveSuccess = 0;
            this.countOfDatagramTypeKeepAliveFail = 0;
            this.countOfAllowedSatelliteAccess = 0;
            this.countOfDisallowedSatelliteAccess = 0;
            this.countOfSatelliteAccessCheckFail = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.countOfSatelliteServiceEnablementsSuccess;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.countOfSatelliteServiceEnablementsFail;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.countOfOutgoingDatagramSuccess;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.countOfOutgoingDatagramFail;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            int i5 = this.countOfIncomingDatagramSuccess;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i5);
            }
            int i6 = this.countOfIncomingDatagramFail;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i6);
            }
            int i7 = this.countOfDatagramTypeSosSmsSuccess;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i7);
            }
            int i8 = this.countOfDatagramTypeSosSmsFail;
            if (i8 != 0) {
                codedOutputByteBufferNano.writeInt32(8, i8);
            }
            int i9 = this.countOfDatagramTypeLocationSharingSuccess;
            if (i9 != 0) {
                codedOutputByteBufferNano.writeInt32(9, i9);
            }
            int i10 = this.countOfDatagramTypeLocationSharingFail;
            if (i10 != 0) {
                codedOutputByteBufferNano.writeInt32(10, i10);
            }
            int i11 = this.countOfProvisionSuccess;
            if (i11 != 0) {
                codedOutputByteBufferNano.writeInt32(11, i11);
            }
            int i12 = this.countOfProvisionFail;
            if (i12 != 0) {
                codedOutputByteBufferNano.writeInt32(12, i12);
            }
            int i13 = this.countOfDeprovisionSuccess;
            if (i13 != 0) {
                codedOutputByteBufferNano.writeInt32(13, i13);
            }
            int i14 = this.countOfDeprovisionFail;
            if (i14 != 0) {
                codedOutputByteBufferNano.writeInt32(14, i14);
            }
            int i15 = this.totalServiceUptimeSec;
            if (i15 != 0) {
                codedOutputByteBufferNano.writeInt32(15, i15);
            }
            int i16 = this.totalBatteryConsumptionPercent;
            if (i16 != 0) {
                codedOutputByteBufferNano.writeInt32(16, i16);
            }
            int i17 = this.totalBatteryChargedTimeSec;
            if (i17 != 0) {
                codedOutputByteBufferNano.writeInt32(17, i17);
            }
            int i18 = this.countOfDemoModeSatelliteServiceEnablementsSuccess;
            if (i18 != 0) {
                codedOutputByteBufferNano.writeInt32(18, i18);
            }
            int i19 = this.countOfDemoModeSatelliteServiceEnablementsFail;
            if (i19 != 0) {
                codedOutputByteBufferNano.writeInt32(19, i19);
            }
            int i20 = this.countOfDemoModeOutgoingDatagramSuccess;
            if (i20 != 0) {
                codedOutputByteBufferNano.writeInt32(20, i20);
            }
            int i21 = this.countOfDemoModeOutgoingDatagramFail;
            if (i21 != 0) {
                codedOutputByteBufferNano.writeInt32(21, i21);
            }
            int i22 = this.countOfDemoModeIncomingDatagramSuccess;
            if (i22 != 0) {
                codedOutputByteBufferNano.writeInt32(22, i22);
            }
            int i23 = this.countOfDemoModeIncomingDatagramFail;
            if (i23 != 0) {
                codedOutputByteBufferNano.writeInt32(23, i23);
            }
            int i24 = this.countOfDatagramTypeKeepAliveSuccess;
            if (i24 != 0) {
                codedOutputByteBufferNano.writeInt32(24, i24);
            }
            int i25 = this.countOfDatagramTypeKeepAliveFail;
            if (i25 != 0) {
                codedOutputByteBufferNano.writeInt32(25, i25);
            }
            int i26 = this.countOfAllowedSatelliteAccess;
            if (i26 != 0) {
                codedOutputByteBufferNano.writeInt32(26, i26);
            }
            int i27 = this.countOfDisallowedSatelliteAccess;
            if (i27 != 0) {
                codedOutputByteBufferNano.writeInt32(27, i27);
            }
            int i28 = this.countOfSatelliteAccessCheckFail;
            if (i28 != 0) {
                codedOutputByteBufferNano.writeInt32(28, i28);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.countOfSatelliteServiceEnablementsSuccess;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.countOfSatelliteServiceEnablementsFail;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.countOfOutgoingDatagramSuccess;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.countOfOutgoingDatagramFail;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            int i5 = this.countOfIncomingDatagramSuccess;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i5);
            }
            int i6 = this.countOfIncomingDatagramFail;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i6);
            }
            int i7 = this.countOfDatagramTypeSosSmsSuccess;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i7);
            }
            int i8 = this.countOfDatagramTypeSosSmsFail;
            if (i8 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, i8);
            }
            int i9 = this.countOfDatagramTypeLocationSharingSuccess;
            if (i9 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(9, i9);
            }
            int i10 = this.countOfDatagramTypeLocationSharingFail;
            if (i10 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, i10);
            }
            int i11 = this.countOfProvisionSuccess;
            if (i11 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(11, i11);
            }
            int i12 = this.countOfProvisionFail;
            if (i12 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(12, i12);
            }
            int i13 = this.countOfDeprovisionSuccess;
            if (i13 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(13, i13);
            }
            int i14 = this.countOfDeprovisionFail;
            if (i14 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(14, i14);
            }
            int i15 = this.totalServiceUptimeSec;
            if (i15 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(15, i15);
            }
            int i16 = this.totalBatteryConsumptionPercent;
            if (i16 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(16, i16);
            }
            int i17 = this.totalBatteryChargedTimeSec;
            if (i17 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(17, i17);
            }
            int i18 = this.countOfDemoModeSatelliteServiceEnablementsSuccess;
            if (i18 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(18, i18);
            }
            int i19 = this.countOfDemoModeSatelliteServiceEnablementsFail;
            if (i19 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(19, i19);
            }
            int i20 = this.countOfDemoModeOutgoingDatagramSuccess;
            if (i20 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(20, i20);
            }
            int i21 = this.countOfDemoModeOutgoingDatagramFail;
            if (i21 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(21, i21);
            }
            int i22 = this.countOfDemoModeIncomingDatagramSuccess;
            if (i22 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(22, i22);
            }
            int i23 = this.countOfDemoModeIncomingDatagramFail;
            if (i23 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(23, i23);
            }
            int i24 = this.countOfDatagramTypeKeepAliveSuccess;
            if (i24 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(24, i24);
            }
            int i25 = this.countOfDatagramTypeKeepAliveFail;
            if (i25 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(25, i25);
            }
            int i26 = this.countOfAllowedSatelliteAccess;
            if (i26 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(26, i26);
            }
            int i27 = this.countOfDisallowedSatelliteAccess;
            if (i27 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(27, i27);
            }
            int i28 = this.countOfSatelliteAccessCheckFail;
            return i28 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(28, i28) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteController mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.countOfSatelliteServiceEnablementsSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.countOfSatelliteServiceEnablementsFail = codedInputByteBufferNano.readInt32();
                        break;
                    case 24:
                        this.countOfOutgoingDatagramSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 32:
                        this.countOfOutgoingDatagramFail = codedInputByteBufferNano.readInt32();
                        break;
                    case 40:
                        this.countOfIncomingDatagramSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 48:
                        this.countOfIncomingDatagramFail = codedInputByteBufferNano.readInt32();
                        break;
                    case 56:
                        this.countOfDatagramTypeSosSmsSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 64:
                        this.countOfDatagramTypeSosSmsFail = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.countOfDatagramTypeLocationSharingSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.countOfDatagramTypeLocationSharingFail = codedInputByteBufferNano.readInt32();
                        break;
                    case CallFailCause.INCOMPATIBLE_DESTINATION /* 88 */:
                        this.countOfProvisionSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 96:
                        this.countOfProvisionFail = codedInputByteBufferNano.readInt32();
                        break;
                    case 104:
                        this.countOfDeprovisionSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                        this.countOfDeprovisionFail = codedInputByteBufferNano.readInt32();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH /* 120 */:
                        this.totalServiceUptimeSec = codedInputByteBufferNano.readInt32();
                        break;
                    case 128:
                        this.totalBatteryConsumptionPercent = codedInputByteBufferNano.readInt32();
                        break;
                    case NetworkStackConstants.ICMPV6_NEIGHBOR_ADVERTISEMENT /* 136 */:
                        this.totalBatteryChargedTimeSec = codedInputByteBufferNano.readInt32();
                        break;
                    case 144:
                        this.countOfDemoModeSatelliteServiceEnablementsSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 152:
                        this.countOfDemoModeSatelliteServiceEnablementsFail = codedInputByteBufferNano.readInt32();
                        break;
                    case SmsMessage.MAX_USER_DATA_SEPTETS /* 160 */:
                        this.countOfDemoModeOutgoingDatagramSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 168:
                        this.countOfDemoModeOutgoingDatagramFail = codedInputByteBufferNano.readInt32();
                        break;
                    case 176:
                        this.countOfDemoModeIncomingDatagramSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 184:
                        this.countOfDemoModeIncomingDatagramFail = codedInputByteBufferNano.readInt32();
                        break;
                    case DnsPacket.DnsRecord.NAME_COMPRESSION /* 192 */:
                        this.countOfDatagramTypeKeepAliveSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case ImsRttTextHandler.MAX_BUFFERING_DELAY_MILLIS /* 200 */:
                        this.countOfDatagramTypeKeepAliveFail = codedInputByteBufferNano.readInt32();
                        break;
                    case BerTlv.BER_PROACTIVE_COMMAND_TAG /* 208 */:
                        this.countOfAllowedSatelliteAccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 216:
                        this.countOfDisallowedSatelliteAccess = codedInputByteBufferNano.readInt32();
                        break;
                    case 224:
                        this.countOfSatelliteAccessCheckFail = codedInputByteBufferNano.readInt32();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static SatelliteController parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteController) MessageNano.mergeFrom(new SatelliteController(), bArr);
        }

        public static SatelliteController parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteController().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteSession extends ExtendableMessageNano<SatelliteSession> {
        private static volatile SatelliteSession[] _emptyArray;
        public int count;
        public int countOfIncomingDatagramFailed;
        public int countOfIncomingDatagramSuccess;
        public int countOfOutgoingDatagramFailed;
        public int countOfOutgoingDatagramSuccess;
        public long initializationProcessingTimeMillis;
        public boolean isDemoMode;
        public int maxNtnSignalStrengthLevel;
        public int satelliteServiceInitializationResult;
        public int satelliteServiceTerminationResult;
        public int satelliteTechnology;
        public int sessionDurationSeconds;
        public long terminationProcessingTimeMillis;

        public static SatelliteSession[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteSession[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteSession() {
            clear();
        }

        public SatelliteSession clear() {
            this.satelliteServiceInitializationResult = 0;
            this.satelliteTechnology = 0;
            this.count = 0;
            this.satelliteServiceTerminationResult = 0;
            this.initializationProcessingTimeMillis = 0L;
            this.terminationProcessingTimeMillis = 0L;
            this.sessionDurationSeconds = 0;
            this.countOfOutgoingDatagramSuccess = 0;
            this.countOfOutgoingDatagramFailed = 0;
            this.countOfIncomingDatagramSuccess = 0;
            this.countOfIncomingDatagramFailed = 0;
            this.isDemoMode = false;
            this.maxNtnSignalStrengthLevel = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.satelliteServiceInitializationResult;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.satelliteTechnology;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.count;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.satelliteServiceTerminationResult;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            long j = this.initializationProcessingTimeMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(5, j);
            }
            long j2 = this.terminationProcessingTimeMillis;
            if (j2 != 0) {
                codedOutputByteBufferNano.writeInt64(6, j2);
            }
            int i5 = this.sessionDurationSeconds;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i5);
            }
            int i6 = this.countOfOutgoingDatagramSuccess;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(8, i6);
            }
            int i7 = this.countOfOutgoingDatagramFailed;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(9, i7);
            }
            int i8 = this.countOfIncomingDatagramSuccess;
            if (i8 != 0) {
                codedOutputByteBufferNano.writeInt32(10, i8);
            }
            int i9 = this.countOfIncomingDatagramFailed;
            if (i9 != 0) {
                codedOutputByteBufferNano.writeInt32(11, i9);
            }
            boolean z = this.isDemoMode;
            if (z) {
                codedOutputByteBufferNano.writeBool(12, z);
            }
            int i10 = this.maxNtnSignalStrengthLevel;
            if (i10 != 0) {
                codedOutputByteBufferNano.writeInt32(13, i10);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.satelliteServiceInitializationResult;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.satelliteTechnology;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.count;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.satelliteServiceTerminationResult;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            long j = this.initializationProcessingTimeMillis;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(5, j);
            }
            long j2 = this.terminationProcessingTimeMillis;
            if (j2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(6, j2);
            }
            int i5 = this.sessionDurationSeconds;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i5);
            }
            int i6 = this.countOfOutgoingDatagramSuccess;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, i6);
            }
            int i7 = this.countOfOutgoingDatagramFailed;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(9, i7);
            }
            int i8 = this.countOfIncomingDatagramSuccess;
            if (i8 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, i8);
            }
            int i9 = this.countOfIncomingDatagramFailed;
            if (i9 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(11, i9);
            }
            boolean z = this.isDemoMode;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(12, z);
            }
            int i10 = this.maxNtnSignalStrengthLevel;
            return i10 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(13, i10) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteSession mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.satelliteServiceInitializationResult = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.satelliteTechnology = codedInputByteBufferNano.readInt32();
                        break;
                    case 24:
                        this.count = codedInputByteBufferNano.readInt32();
                        break;
                    case 32:
                        this.satelliteServiceTerminationResult = codedInputByteBufferNano.readInt32();
                        break;
                    case 40:
                        this.initializationProcessingTimeMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 48:
                        this.terminationProcessingTimeMillis = codedInputByteBufferNano.readInt64();
                        break;
                    case 56:
                        this.sessionDurationSeconds = codedInputByteBufferNano.readInt32();
                        break;
                    case 64:
                        this.countOfOutgoingDatagramSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.countOfOutgoingDatagramFailed = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.countOfIncomingDatagramSuccess = codedInputByteBufferNano.readInt32();
                        break;
                    case CallFailCause.INCOMPATIBLE_DESTINATION /* 88 */:
                        this.countOfIncomingDatagramFailed = codedInputByteBufferNano.readInt32();
                        break;
                    case 96:
                        this.isDemoMode = codedInputByteBufferNano.readBool();
                        break;
                    case 104:
                        this.maxNtnSignalStrengthLevel = codedInputByteBufferNano.readInt32();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static SatelliteSession parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteSession) MessageNano.mergeFrom(new SatelliteSession(), bArr);
        }

        public static SatelliteSession parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteSession().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteIncomingDatagram extends ExtendableMessageNano<SatelliteIncomingDatagram> {
        private static volatile SatelliteIncomingDatagram[] _emptyArray;
        public int datagramSizeBytes;
        public long datagramTransferTimeMillis;
        public boolean isDemoMode;
        public int resultCode;

        public static SatelliteIncomingDatagram[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteIncomingDatagram[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteIncomingDatagram() {
            clear();
        }

        public SatelliteIncomingDatagram clear() {
            this.resultCode = 0;
            this.datagramSizeBytes = 0;
            this.datagramTransferTimeMillis = 0L;
            this.isDemoMode = false;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.resultCode;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.datagramSizeBytes;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            long j = this.datagramTransferTimeMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(3, j);
            }
            boolean z = this.isDemoMode;
            if (z) {
                codedOutputByteBufferNano.writeBool(4, z);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.resultCode;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.datagramSizeBytes;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            long j = this.datagramTransferTimeMillis;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(3, j);
            }
            boolean z = this.isDemoMode;
            return z ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(4, z) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteIncomingDatagram mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.resultCode = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.datagramSizeBytes = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.datagramTransferTimeMillis = codedInputByteBufferNano.readInt64();
                } else if (readTag != 32) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.isDemoMode = codedInputByteBufferNano.readBool();
                }
            }
        }

        public static SatelliteIncomingDatagram parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteIncomingDatagram) MessageNano.mergeFrom(new SatelliteIncomingDatagram(), bArr);
        }

        public static SatelliteIncomingDatagram parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteIncomingDatagram().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteOutgoingDatagram extends ExtendableMessageNano<SatelliteOutgoingDatagram> {
        private static volatile SatelliteOutgoingDatagram[] _emptyArray;
        public int datagramSizeBytes;
        public long datagramTransferTimeMillis;
        public int datagramType;
        public boolean isDemoMode;
        public int resultCode;

        public static SatelliteOutgoingDatagram[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteOutgoingDatagram[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteOutgoingDatagram() {
            clear();
        }

        public SatelliteOutgoingDatagram clear() {
            this.datagramType = 0;
            this.resultCode = 0;
            this.datagramSizeBytes = 0;
            this.datagramTransferTimeMillis = 0L;
            this.isDemoMode = false;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.datagramType;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.resultCode;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.datagramSizeBytes;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            long j = this.datagramTransferTimeMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(4, j);
            }
            boolean z = this.isDemoMode;
            if (z) {
                codedOutputByteBufferNano.writeBool(5, z);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.datagramType;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.resultCode;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.datagramSizeBytes;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            long j = this.datagramTransferTimeMillis;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, j);
            }
            boolean z = this.isDemoMode;
            return z ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(5, z) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteOutgoingDatagram mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.datagramType = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.resultCode = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.datagramSizeBytes = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.datagramTransferTimeMillis = codedInputByteBufferNano.readInt64();
                } else if (readTag != 40) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.isDemoMode = codedInputByteBufferNano.readBool();
                }
            }
        }

        public static SatelliteOutgoingDatagram parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteOutgoingDatagram) MessageNano.mergeFrom(new SatelliteOutgoingDatagram(), bArr);
        }

        public static SatelliteOutgoingDatagram parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteOutgoingDatagram().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteProvision extends ExtendableMessageNano<SatelliteProvision> {
        private static volatile SatelliteProvision[] _emptyArray;
        public boolean isCanceled;
        public boolean isProvisionRequest;
        public int provisioningTimeSec;
        public int resultCode;

        public static SatelliteProvision[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteProvision[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteProvision() {
            clear();
        }

        public SatelliteProvision clear() {
            this.resultCode = 0;
            this.provisioningTimeSec = 0;
            this.isProvisionRequest = false;
            this.isCanceled = false;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.resultCode;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.provisioningTimeSec;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            boolean z = this.isProvisionRequest;
            if (z) {
                codedOutputByteBufferNano.writeBool(3, z);
            }
            boolean z2 = this.isCanceled;
            if (z2) {
                codedOutputByteBufferNano.writeBool(4, z2);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.resultCode;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.provisioningTimeSec;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            boolean z = this.isProvisionRequest;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, z);
            }
            boolean z2 = this.isCanceled;
            return z2 ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(4, z2) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteProvision mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.resultCode = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.provisioningTimeSec = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.isProvisionRequest = codedInputByteBufferNano.readBool();
                } else if (readTag != 32) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.isCanceled = codedInputByteBufferNano.readBool();
                }
            }
        }

        public static SatelliteProvision parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteProvision) MessageNano.mergeFrom(new SatelliteProvision(), bArr);
        }

        public static SatelliteProvision parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteProvision().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteSosMessageRecommender extends ExtendableMessageNano<SatelliteSosMessageRecommender> {
        private static volatile SatelliteSosMessageRecommender[] _emptyArray;
        public int cellularServiceState;
        public int count;
        public int countOfTimerStarted;
        public boolean isDisplaySosMessageSent;
        public boolean isImsRegistered;
        public boolean isMultiSim;
        public boolean isSatelliteAllowedInCurrentLocation;
        public int recommendingHandoverType;

        public static SatelliteSosMessageRecommender[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteSosMessageRecommender[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteSosMessageRecommender() {
            clear();
        }

        public SatelliteSosMessageRecommender clear() {
            this.isDisplaySosMessageSent = false;
            this.countOfTimerStarted = 0;
            this.isImsRegistered = false;
            this.cellularServiceState = 0;
            this.count = 0;
            this.isMultiSim = false;
            this.recommendingHandoverType = 0;
            this.isSatelliteAllowedInCurrentLocation = false;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            boolean z = this.isDisplaySosMessageSent;
            if (z) {
                codedOutputByteBufferNano.writeBool(1, z);
            }
            int i = this.countOfTimerStarted;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(2, i);
            }
            boolean z2 = this.isImsRegistered;
            if (z2) {
                codedOutputByteBufferNano.writeBool(3, z2);
            }
            int i2 = this.cellularServiceState;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i2);
            }
            int i3 = this.count;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i3);
            }
            boolean z3 = this.isMultiSim;
            if (z3) {
                codedOutputByteBufferNano.writeBool(6, z3);
            }
            int i4 = this.recommendingHandoverType;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i4);
            }
            boolean z4 = this.isSatelliteAllowedInCurrentLocation;
            if (z4) {
                codedOutputByteBufferNano.writeBool(8, z4);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            boolean z = this.isDisplaySosMessageSent;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z);
            }
            int i = this.countOfTimerStarted;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i);
            }
            boolean z2 = this.isImsRegistered;
            if (z2) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, z2);
            }
            int i2 = this.cellularServiceState;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i2);
            }
            int i3 = this.count;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i3);
            }
            boolean z3 = this.isMultiSim;
            if (z3) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(6, z3);
            }
            int i4 = this.recommendingHandoverType;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i4);
            }
            boolean z4 = this.isSatelliteAllowedInCurrentLocation;
            return z4 ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(8, z4) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteSosMessageRecommender mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.isDisplaySosMessageSent = codedInputByteBufferNano.readBool();
                } else if (readTag == 16) {
                    this.countOfTimerStarted = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.isImsRegistered = codedInputByteBufferNano.readBool();
                } else if (readTag == 32) {
                    this.cellularServiceState = codedInputByteBufferNano.readInt32();
                } else if (readTag == 40) {
                    this.count = codedInputByteBufferNano.readInt32();
                } else if (readTag == 48) {
                    this.isMultiSim = codedInputByteBufferNano.readBool();
                } else if (readTag == 56) {
                    this.recommendingHandoverType = codedInputByteBufferNano.readInt32();
                } else if (readTag != 64) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.isSatelliteAllowedInCurrentLocation = codedInputByteBufferNano.readBool();
                }
            }
        }

        public static SatelliteSosMessageRecommender parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteSosMessageRecommender) MessageNano.mergeFrom(new SatelliteSosMessageRecommender(), bArr);
        }

        public static SatelliteSosMessageRecommender parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteSosMessageRecommender().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class DataNetworkValidation extends ExtendableMessageNano<DataNetworkValidation> {
        private static volatile DataNetworkValidation[] _emptyArray;
        public int apnTypeBitmask;
        public long elapsedTimeInMillis;
        public boolean handoverAttempted;
        public int networkType;
        public int networkValidationCount;
        public int signalStrength;
        public int validationResult;

        public static DataNetworkValidation[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new DataNetworkValidation[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public DataNetworkValidation() {
            clear();
        }

        public DataNetworkValidation clear() {
            this.networkType = 0;
            this.apnTypeBitmask = 0;
            this.signalStrength = 0;
            this.validationResult = 0;
            this.elapsedTimeInMillis = 0L;
            this.handoverAttempted = false;
            this.networkValidationCount = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.networkType;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.apnTypeBitmask;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.signalStrength;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.validationResult;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            long j = this.elapsedTimeInMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(5, j);
            }
            boolean z = this.handoverAttempted;
            if (z) {
                codedOutputByteBufferNano.writeBool(6, z);
            }
            int i5 = this.networkValidationCount;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i5);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.networkType;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.apnTypeBitmask;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.signalStrength;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.validationResult;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            long j = this.elapsedTimeInMillis;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(5, j);
            }
            boolean z = this.handoverAttempted;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(6, z);
            }
            int i5 = this.networkValidationCount;
            return i5 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(7, i5) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public DataNetworkValidation mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.networkType = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.apnTypeBitmask = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.signalStrength = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.validationResult = codedInputByteBufferNano.readInt32();
                } else if (readTag == 40) {
                    this.elapsedTimeInMillis = codedInputByteBufferNano.readInt64();
                } else if (readTag == 48) {
                    this.handoverAttempted = codedInputByteBufferNano.readBool();
                } else if (readTag != 56) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.networkValidationCount = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static DataNetworkValidation parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (DataNetworkValidation) MessageNano.mergeFrom(new DataNetworkValidation(), bArr);
        }

        public static DataNetworkValidation parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new DataNetworkValidation().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class CarrierRoamingSatelliteSession extends ExtendableMessageNano<CarrierRoamingSatelliteSession> {
        private static volatile CarrierRoamingSatelliteSession[] _emptyArray;
        public int avgDurationOfSatelliteConnectionSec;
        public int carrierId;
        public int countOfIncomingMms;
        public int countOfIncomingSms;
        public int countOfOutgoingMms;
        public int countOfOutgoingSms;
        public boolean isNtnRoamingInHomeCountry;
        public int numberOfSatelliteConnections;
        public int rsrpAvg;
        public int rsrpMedian;
        public int rssnrAvg;
        public int rssnrMedian;
        public int satelliteConnectionGapAvgSec;
        public int satelliteConnectionGapMaxSec;
        public int satelliteConnectionGapMinSec;
        public int totalSatelliteModeTimeSec;

        public static CarrierRoamingSatelliteSession[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new CarrierRoamingSatelliteSession[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public CarrierRoamingSatelliteSession() {
            clear();
        }

        public CarrierRoamingSatelliteSession clear() {
            this.carrierId = 0;
            this.isNtnRoamingInHomeCountry = false;
            this.totalSatelliteModeTimeSec = 0;
            this.numberOfSatelliteConnections = 0;
            this.avgDurationOfSatelliteConnectionSec = 0;
            this.satelliteConnectionGapMinSec = 0;
            this.satelliteConnectionGapAvgSec = 0;
            this.satelliteConnectionGapMaxSec = 0;
            this.rsrpAvg = 0;
            this.rsrpMedian = 0;
            this.rssnrAvg = 0;
            this.rssnrMedian = 0;
            this.countOfIncomingSms = 0;
            this.countOfOutgoingSms = 0;
            this.countOfIncomingMms = 0;
            this.countOfOutgoingMms = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            boolean z = this.isNtnRoamingInHomeCountry;
            if (z) {
                codedOutputByteBufferNano.writeBool(2, z);
            }
            int i2 = this.totalSatelliteModeTimeSec;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i2);
            }
            int i3 = this.numberOfSatelliteConnections;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i3);
            }
            int i4 = this.avgDurationOfSatelliteConnectionSec;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i4);
            }
            int i5 = this.satelliteConnectionGapMinSec;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i5);
            }
            int i6 = this.satelliteConnectionGapAvgSec;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i6);
            }
            int i7 = this.satelliteConnectionGapMaxSec;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(8, i7);
            }
            int i8 = this.rsrpAvg;
            if (i8 != 0) {
                codedOutputByteBufferNano.writeInt32(9, i8);
            }
            int i9 = this.rsrpMedian;
            if (i9 != 0) {
                codedOutputByteBufferNano.writeInt32(10, i9);
            }
            int i10 = this.rssnrAvg;
            if (i10 != 0) {
                codedOutputByteBufferNano.writeInt32(11, i10);
            }
            int i11 = this.rssnrMedian;
            if (i11 != 0) {
                codedOutputByteBufferNano.writeInt32(12, i11);
            }
            int i12 = this.countOfIncomingSms;
            if (i12 != 0) {
                codedOutputByteBufferNano.writeInt32(13, i12);
            }
            int i13 = this.countOfOutgoingSms;
            if (i13 != 0) {
                codedOutputByteBufferNano.writeInt32(14, i13);
            }
            int i14 = this.countOfIncomingMms;
            if (i14 != 0) {
                codedOutputByteBufferNano.writeInt32(15, i14);
            }
            int i15 = this.countOfOutgoingMms;
            if (i15 != 0) {
                codedOutputByteBufferNano.writeInt32(16, i15);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            boolean z = this.isNtnRoamingInHomeCountry;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(2, z);
            }
            int i2 = this.totalSatelliteModeTimeSec;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i2);
            }
            int i3 = this.numberOfSatelliteConnections;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i3);
            }
            int i4 = this.avgDurationOfSatelliteConnectionSec;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i4);
            }
            int i5 = this.satelliteConnectionGapMinSec;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i5);
            }
            int i6 = this.satelliteConnectionGapAvgSec;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i6);
            }
            int i7 = this.satelliteConnectionGapMaxSec;
            if (i7 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, i7);
            }
            int i8 = this.rsrpAvg;
            if (i8 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(9, i8);
            }
            int i9 = this.rsrpMedian;
            if (i9 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, i9);
            }
            int i10 = this.rssnrAvg;
            if (i10 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(11, i10);
            }
            int i11 = this.rssnrMedian;
            if (i11 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(12, i11);
            }
            int i12 = this.countOfIncomingSms;
            if (i12 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(13, i12);
            }
            int i13 = this.countOfOutgoingSms;
            if (i13 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(14, i13);
            }
            int i14 = this.countOfIncomingMms;
            if (i14 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(15, i14);
            }
            int i15 = this.countOfOutgoingMms;
            return i15 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(16, i15) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public CarrierRoamingSatelliteSession mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.carrierId = codedInputByteBufferNano.readInt32();
                        break;
                    case 16:
                        this.isNtnRoamingInHomeCountry = codedInputByteBufferNano.readBool();
                        break;
                    case 24:
                        this.totalSatelliteModeTimeSec = codedInputByteBufferNano.readInt32();
                        break;
                    case 32:
                        this.numberOfSatelliteConnections = codedInputByteBufferNano.readInt32();
                        break;
                    case 40:
                        this.avgDurationOfSatelliteConnectionSec = codedInputByteBufferNano.readInt32();
                        break;
                    case 48:
                        this.satelliteConnectionGapMinSec = codedInputByteBufferNano.readInt32();
                        break;
                    case 56:
                        this.satelliteConnectionGapAvgSec = codedInputByteBufferNano.readInt32();
                        break;
                    case 64:
                        this.satelliteConnectionGapMaxSec = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                        this.rsrpAvg = codedInputByteBufferNano.readInt32();
                        break;
                    case RadioNVItems.RIL_NV_LTE_NEXT_SCAN /* 80 */:
                        this.rsrpMedian = codedInputByteBufferNano.readInt32();
                        break;
                    case CallFailCause.INCOMPATIBLE_DESTINATION /* 88 */:
                        this.rssnrAvg = codedInputByteBufferNano.readInt32();
                        break;
                    case 96:
                        this.rssnrMedian = codedInputByteBufferNano.readInt32();
                        break;
                    case 104:
                        this.countOfIncomingSms = codedInputByteBufferNano.readInt32();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                        this.countOfOutgoingSms = codedInputByteBufferNano.readInt32();
                        break;
                    case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_AND_POL_FAMILY_MISMATCH /* 120 */:
                        this.countOfIncomingMms = codedInputByteBufferNano.readInt32();
                        break;
                    case 128:
                        this.countOfOutgoingMms = codedInputByteBufferNano.readInt32();
                        break;
                    default:
                        if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                            return this;
                        }
                        break;
                }
            }
        }

        public static CarrierRoamingSatelliteSession parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (CarrierRoamingSatelliteSession) MessageNano.mergeFrom(new CarrierRoamingSatelliteSession(), bArr);
        }

        public static CarrierRoamingSatelliteSession parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new CarrierRoamingSatelliteSession().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class CarrierRoamingSatelliteControllerStats extends ExtendableMessageNano<CarrierRoamingSatelliteControllerStats> {
        private static volatile CarrierRoamingSatelliteControllerStats[] _emptyArray;
        public int configDataSource;
        public int countOfEntitlementStatusQueryRequest;
        public int countOfSatelliteConfigUpdateRequest;
        public int countOfSatelliteNotificationDisplayed;
        public int satelliteSessionGapAvgSec;
        public int satelliteSessionGapMaxSec;
        public int satelliteSessionGapMinSec;

        public static CarrierRoamingSatelliteControllerStats[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new CarrierRoamingSatelliteControllerStats[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public CarrierRoamingSatelliteControllerStats() {
            clear();
        }

        public CarrierRoamingSatelliteControllerStats clear() {
            this.configDataSource = 0;
            this.countOfEntitlementStatusQueryRequest = 0;
            this.countOfSatelliteConfigUpdateRequest = 0;
            this.countOfSatelliteNotificationDisplayed = 0;
            this.satelliteSessionGapMinSec = 0;
            this.satelliteSessionGapAvgSec = 0;
            this.satelliteSessionGapMaxSec = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.configDataSource;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.countOfEntitlementStatusQueryRequest;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.countOfSatelliteConfigUpdateRequest;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.countOfSatelliteNotificationDisplayed;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            int i5 = this.satelliteSessionGapMinSec;
            if (i5 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i5);
            }
            int i6 = this.satelliteSessionGapAvgSec;
            if (i6 != 0) {
                codedOutputByteBufferNano.writeInt32(6, i6);
            }
            int i7 = this.satelliteSessionGapMaxSec;
            if (i7 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i7);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.configDataSource;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.countOfEntitlementStatusQueryRequest;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.countOfSatelliteConfigUpdateRequest;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.countOfSatelliteNotificationDisplayed;
            if (i4 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
            }
            int i5 = this.satelliteSessionGapMinSec;
            if (i5 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i5);
            }
            int i6 = this.satelliteSessionGapAvgSec;
            if (i6 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i6);
            }
            int i7 = this.satelliteSessionGapMaxSec;
            return i7 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(7, i7) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public CarrierRoamingSatelliteControllerStats mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.configDataSource = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.countOfEntitlementStatusQueryRequest = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.countOfSatelliteConfigUpdateRequest = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.countOfSatelliteNotificationDisplayed = codedInputByteBufferNano.readInt32();
                } else if (readTag == 40) {
                    this.satelliteSessionGapMinSec = codedInputByteBufferNano.readInt32();
                } else if (readTag == 48) {
                    this.satelliteSessionGapAvgSec = codedInputByteBufferNano.readInt32();
                } else if (readTag != 56) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.satelliteSessionGapMaxSec = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static CarrierRoamingSatelliteControllerStats parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (CarrierRoamingSatelliteControllerStats) MessageNano.mergeFrom(new CarrierRoamingSatelliteControllerStats(), bArr);
        }

        public static CarrierRoamingSatelliteControllerStats parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new CarrierRoamingSatelliteControllerStats().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteEntitlement extends ExtendableMessageNano<SatelliteEntitlement> {
        private static volatile SatelliteEntitlement[] _emptyArray;
        public int carrierId;
        public int count;
        public int entitlementStatus;
        public boolean isRetry;
        public int result;

        public static SatelliteEntitlement[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteEntitlement[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteEntitlement() {
            clear();
        }

        public SatelliteEntitlement clear() {
            this.carrierId = 0;
            this.result = 0;
            this.entitlementStatus = 0;
            this.isRetry = false;
            this.count = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.result;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.entitlementStatus;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            boolean z = this.isRetry;
            if (z) {
                codedOutputByteBufferNano.writeBool(4, z);
            }
            int i4 = this.count;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(5, i4);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.result;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.entitlementStatus;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            boolean z = this.isRetry;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(4, z);
            }
            int i4 = this.count;
            return i4 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(5, i4) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteEntitlement mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.result = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.entitlementStatus = codedInputByteBufferNano.readInt32();
                } else if (readTag == 32) {
                    this.isRetry = codedInputByteBufferNano.readBool();
                } else if (readTag != 40) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.count = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static SatelliteEntitlement parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteEntitlement) MessageNano.mergeFrom(new SatelliteEntitlement(), bArr);
        }

        public static SatelliteEntitlement parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteEntitlement().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteConfigUpdater extends ExtendableMessageNano<SatelliteConfigUpdater> {
        private static volatile SatelliteConfigUpdater[] _emptyArray;
        public int carrierConfigResult;
        public int configVersion;
        public int count;
        public int oemConfigResult;

        public static SatelliteConfigUpdater[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteConfigUpdater[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteConfigUpdater() {
            clear();
        }

        public SatelliteConfigUpdater clear() {
            this.configVersion = 0;
            this.oemConfigResult = 0;
            this.carrierConfigResult = 0;
            this.count = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.configVersion;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            int i2 = this.oemConfigResult;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(2, i2);
            }
            int i3 = this.carrierConfigResult;
            if (i3 != 0) {
                codedOutputByteBufferNano.writeInt32(3, i3);
            }
            int i4 = this.count;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(4, i4);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.configVersion;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            int i2 = this.oemConfigResult;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, i2);
            }
            int i3 = this.carrierConfigResult;
            if (i3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
            }
            int i4 = this.count;
            return i4 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(4, i4) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteConfigUpdater mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.configVersion = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.oemConfigResult = codedInputByteBufferNano.readInt32();
                } else if (readTag == 24) {
                    this.carrierConfigResult = codedInputByteBufferNano.readInt32();
                } else if (readTag != 32) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.count = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static SatelliteConfigUpdater parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteConfigUpdater) MessageNano.mergeFrom(new SatelliteConfigUpdater(), bArr);
        }

        public static SatelliteConfigUpdater parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteConfigUpdater().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteAccessController extends ExtendableMessageNano<SatelliteAccessController> {
        private static volatile SatelliteAccessController[] _emptyArray;
        public int accessControlType;
        public int configDataSource;
        public String[] countryCodes;
        public boolean isAllowed;
        public boolean isEmergency;
        public long locationQueryTimeMillis;
        public long onDeviceLookupTimeMillis;
        public int resultCode;
        public long totalCheckingTimeMillis;

        public static SatelliteAccessController[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteAccessController[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteAccessController() {
            clear();
        }

        public SatelliteAccessController clear() {
            this.accessControlType = 0;
            this.locationQueryTimeMillis = 0L;
            this.onDeviceLookupTimeMillis = 0L;
            this.totalCheckingTimeMillis = 0L;
            this.isAllowed = false;
            this.isEmergency = false;
            this.resultCode = 0;
            this.countryCodes = WireFormatNano.EMPTY_STRING_ARRAY;
            this.configDataSource = 0;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.accessControlType;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            long j = this.locationQueryTimeMillis;
            if (j != 0) {
                codedOutputByteBufferNano.writeInt64(2, j);
            }
            long j2 = this.onDeviceLookupTimeMillis;
            if (j2 != 0) {
                codedOutputByteBufferNano.writeInt64(3, j2);
            }
            long j3 = this.totalCheckingTimeMillis;
            if (j3 != 0) {
                codedOutputByteBufferNano.writeInt64(4, j3);
            }
            boolean z = this.isAllowed;
            if (z) {
                codedOutputByteBufferNano.writeBool(5, z);
            }
            boolean z2 = this.isEmergency;
            if (z2) {
                codedOutputByteBufferNano.writeBool(6, z2);
            }
            int i2 = this.resultCode;
            if (i2 != 0) {
                codedOutputByteBufferNano.writeInt32(7, i2);
            }
            String[] strArr = this.countryCodes;
            if (strArr != null && strArr.length > 0) {
                int i3 = 0;
                while (true) {
                    String[] strArr2 = this.countryCodes;
                    if (i3 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i3];
                    if (str != null) {
                        codedOutputByteBufferNano.writeString(8, str);
                    }
                    i3++;
                }
            }
            int i4 = this.configDataSource;
            if (i4 != 0) {
                codedOutputByteBufferNano.writeInt32(9, i4);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.accessControlType;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            long j = this.locationQueryTimeMillis;
            if (j != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(2, j);
            }
            long j2 = this.onDeviceLookupTimeMillis;
            if (j2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(3, j2);
            }
            long j3 = this.totalCheckingTimeMillis;
            if (j3 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, j3);
            }
            boolean z = this.isAllowed;
            if (z) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, z);
            }
            boolean z2 = this.isEmergency;
            if (z2) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(6, z2);
            }
            int i2 = this.resultCode;
            if (i2 != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i2);
            }
            String[] strArr = this.countryCodes;
            if (strArr != null && strArr.length > 0) {
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    String[] strArr2 = this.countryCodes;
                    if (i3 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i3];
                    if (str != null) {
                        i5++;
                        i4 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                    }
                    i3++;
                }
                computeSerializedSize = computeSerializedSize + i4 + i5;
            }
            int i6 = this.configDataSource;
            return i6 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(9, i6) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteAccessController mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.accessControlType = codedInputByteBufferNano.readInt32();
                } else if (readTag == 16) {
                    this.locationQueryTimeMillis = codedInputByteBufferNano.readInt64();
                } else if (readTag == 24) {
                    this.onDeviceLookupTimeMillis = codedInputByteBufferNano.readInt64();
                } else if (readTag == 32) {
                    this.totalCheckingTimeMillis = codedInputByteBufferNano.readInt64();
                } else if (readTag == 40) {
                    this.isAllowed = codedInputByteBufferNano.readBool();
                } else if (readTag == 48) {
                    this.isEmergency = codedInputByteBufferNano.readBool();
                } else if (readTag == 56) {
                    this.resultCode = codedInputByteBufferNano.readInt32();
                } else if (readTag == 66) {
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 66);
                    String[] strArr = this.countryCodes;
                    int length = strArr == null ? 0 : strArr.length;
                    int i = repeatedFieldArrayLength + length;
                    String[] strArr2 = new String[i];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i - 1) {
                        strArr2[length] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    strArr2[length] = codedInputByteBufferNano.readString();
                    this.countryCodes = strArr2;
                } else if (readTag != 72) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.configDataSource = codedInputByteBufferNano.readInt32();
                }
            }
        }

        public static SatelliteAccessController parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteAccessController) MessageNano.mergeFrom(new SatelliteAccessController(), bArr);
        }

        public static SatelliteAccessController parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteAccessController().mergeFrom(codedInputByteBufferNano);
        }
    }
}
