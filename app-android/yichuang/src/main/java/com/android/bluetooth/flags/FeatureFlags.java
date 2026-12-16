package com.android.bluetooth.flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface FeatureFlags {
    boolean a2dpAsyncAllowLowLatency();

    boolean a2dpConcurrentSourceSink();

    boolean a2dpIgnoreStartedWhenResponder();

    boolean a2dpOffloadCodecExtensibility();

    boolean a2dpServiceLooper();

    boolean absVolumeSdpConflict();

    boolean airplaneModeXBleOn();

    boolean allowSwitchingHidAndHogp();

    boolean androidHeadtrackerService();

    boolean apiGetConnectionStateUsingIdentityAddress();

    boolean ashaAsrc();

    boolean asymmetricPhyForUnidirectionalCis();

    boolean audioPortBinderInheritRt();

    boolean audioRoutingCentralization();

    boolean autoConnectOnHfpWhenNoA2dpDevice();

    boolean autoConnectOnMultipleHfpWhenNoA2dpDevice();

    boolean autoOnFeature();

    boolean avdtpErrorCodes();

    boolean avoidStaticLoadingOfNative();

    boolean avrcpConnectA2dpDelayed();

    boolean avrcpSdpRecords();

    boolean bleCheckDataLengthOnLegacyAdvertising();

    boolean bleContextMapRemoveFix();

    boolean bleGattServerUseAddressTypeInConnection();

    boolean bleScanAdvMetricsRedesign();

    boolean bluetoothPowerTelemetry();

    boolean bondTransportAfterBondCancelFix();

    boolean breakUhidPollingEarly();

    boolean browsingRefactor();

    boolean btSocketApiL2capCid();

    boolean btSystemContextReport();

    boolean btaAgCmdBrsfAllowUint32();

    boolean btaAvSetconfigRejTypeConfusion();

    boolean btaAvUsePeerCodec();

    boolean btaDmDeferDeviceDiscoveryStateChangeUntilRnrComplete();

    boolean btaDmDiscStuckInCancellingFix();

    boolean btaDmDiscoverBoth();

    boolean cancelPairingOnlyOnDisconnectedTransport();

    boolean channelSounding();

    boolean channelSoundingInStack();

    boolean cleanupLeOnlyDeviceType();

    boolean clearCollisionStateOnPairingComplete();

    boolean closeRfcommInsteadOfReset();

    boolean connectHidAfterServiceDiscovery();

    boolean continueServiceDiscoveryWhenCancelDeviceDiscovery();

    boolean correctBondTypeOfLoadedDevices();

    boolean deviceIotConfigLogging();

    boolean divideLongSingleGapData();

    boolean doNotReplaceExistingCodWithUncategorizedCod();

    boolean dumpsysAcquireStackWhenExecuting();

    boolean enableHapByDefault();

    boolean enableSniffOffload();

    boolean encryptedAdvertisingData();

    boolean ensureValidAdvFlag();

    boolean enumerateGattErrors();

    boolean explicitKillFromSystemServer();

    boolean fastBindToApp();

    boolean fixHfpQual19();

    boolean fixLeOobPairingBypass();

    boolean fixLePairingPasskeyEntryBypass();

    boolean fixNonconnectableScannableAdvertisement();

    boolean fixPairingFailureReasonFromRemote();

    boolean flossSeparateHostPrivacyAndLlprivacy();

    boolean forceBredrForSdpRetry();

    boolean gattCleanupRestrictedHandles();

    boolean gattDropAclOnOutOfResourcesFix();

    boolean gattFixDeviceBusy();

    boolean gattReconnectOnBtOnFix();

    boolean gattRediscoverOnCanceled();

    boolean gdxDeviceDiscovery();

    boolean gdxServiceDiscovery();

    boolean getAddressTypeApi();

    boolean handleDeliverySendingFailureEvents();

    boolean headsetClientAmHfVolumeSymmetric();

    boolean headtrackerCodecCapability();

    boolean hfpCodecAptxVoice();

    boolean hidReportQueuing();

    boolean higherL2capFlushThreshold();

    boolean identityAddressNullIfUnknown();

    boolean ignoreBondTypeForLe();

    boolean isScoManagedByAudio();

    boolean keepHfpActiveDuringLeaudioHandover();

    boolean keepStoppedMediaBrowserService();

    boolean keyMissingAsOrderedBroadcast();

    boolean keyMissingBroadcast();

    boolean keyMissingClassicDevice();

    boolean killInsteadOfExit();

    boolean l2capLeDoNotAdjustMinInterval();

    boolean l2capPCcbCheckRewrite();

    boolean l2capTxCompleteCbInfo();

    boolean leAudioBaseEcosystemInterval();

    boolean leAudioDevTypeDetectionFix();

    boolean leAudioSupportUnidirectionalVoiceAssistant();

    boolean leInquiryDuration();

    boolean lePeriodicScanningReassembler();

    boolean leScanFixRemoteException();

    boolean leScanUseAddressType();

    boolean leScanUseUidForImportance();

    boolean leaudioActiveDeviceManagerGroupHandlingFix();

    boolean leaudioAddSamplingFrequencies();

    boolean leaudioAllowLeaudioOnlyDevices();

    boolean leaudioAllowedContextMask();

    boolean leaudioApiSynchronizedBlockFix();

    boolean leaudioBigDependsOnAudioState();

    boolean leaudioBroadcastAssistantHandleCommandStatuses();

    boolean leaudioBroadcastAssistantPeripheralEntrustment();

    boolean leaudioBroadcastAudioHandoverPolicies();

    boolean leaudioBroadcastDestroyAfterTimeout();

    boolean leaudioBroadcastExtractPeriodicScannerFromStateMachine();

    boolean leaudioBroadcastFeatureSupport();

    boolean leaudioBroadcastMonitorSourceSyncStatus();

    boolean leaudioBroadcastStopOnStreamingRequest();

    boolean leaudioBroadcastVolumeControlForConnectedDevices();

    boolean leaudioBroadcastVolumeControlWithSetVolume();

    boolean leaudioCallbackOnGroupStreamStatus();

    boolean leaudioCodecConfigCallbackOrderFix();

    boolean leaudioDynamicSpatialAudio();

    boolean leaudioEnableHealthBasedActions();

    boolean leaudioGettingActiveStateSupport();

    boolean leaudioHalClientAsrc();

    boolean leaudioMcsTbsAuthorizationRebondFix();

    boolean leaudioMonoLocationErrata();

    boolean leaudioMulticodecAidlSupport();

    boolean leaudioMultipleVocsInstancesApi();

    boolean leaudioNoContextValidateStreamingRequest();

    boolean leaudioQuickLeaudioToggleSwitchFix();

    boolean leaudioResumeActiveAfterHfpHandover();

    boolean leaudioStartRequestStateMutexCheck();

    boolean leaudioStartStreamRaceFix();

    boolean leaudioSynchronizeStart();

    boolean leaudioUnicastInactivateDeviceBasedOnContext();

    boolean leaudioUseAudioModeListener();

    boolean leaudioVolumeChangeOnRingtoneFix();

    boolean loadDidConfigFromSysprops();

    boolean mapLimitNotification();

    boolean mcpAllowPlayWithoutActivePlayer();

    boolean metadataApiInactiveAudioDeviceUponConnection();

    boolean mfiHasUuid();

    boolean msftAddrTrackingQuirk();

    boolean nrpaNonConnectableAdv();

    boolean oppFixMultipleNotificationsIssues();

    boolean oppIgnoreContentObserverAfterServiceStop();

    boolean oppStartActivityDirectlyFromNotification();

    boolean pairingOnUnknownTransport();

    boolean phyToNative();

    boolean pretendNetworkService();

    boolean preventHogpReconnectWhenConnected();

    boolean randomizeDeviceLevelMediaIds();

    boolean readModelNumFix();

    boolean removeAddressMapOnUnbond();

    boolean resetAfterCollision();

    boolean resetAgStateOnCollision();

    boolean resetPairingOnlyForRelatedServiceDiscovery();

    boolean respectBleScanSetting();

    boolean retryEscoWithZeroRetransmissionEffort();

    boolean rfcommAlwaysUseMitm();

    boolean rfcommBypassPostToMain();

    boolean rnrPresentDuringServiceDiscovery();

    boolean rnrResetStateAtCancel();

    boolean rnrStoreDeviceType();

    boolean rnrValidatePageScanRepetitionMode();

    boolean runBleAudioTicksInWorkerThread();

    boolean runClockRecoveryInWorkerThread();

    boolean saveInitialHidConnectionPolicy();

    boolean scanManagerRefactor();

    boolean scanRecordManufacturerDataMerge();

    boolean secDontClearKeysOnEncryptionErr();

    boolean separateServiceAndDeviceDiscovery();

    boolean settingsCanControlHapPreset();

    boolean sinkAudioPolicyHandover();

    boolean skipUnknownRobustCaching();

    boolean stackSdpDetectNilPropertyType();

    boolean stackSdpDisconnectWhenCancelInPendingState();

    boolean supportExclusiveManager();

    boolean supportMetadataDeviceTypesApis();

    boolean suppressHidRejectionBroadcast();

    boolean synchronousBtaSec();

    boolean systemServerMessenger();

    boolean temporaryPairingDeviceProperties();

    boolean uncachePlayerWhenBrowsedPlayerChanges();

    boolean unixFileSocketCreationFailure();

    boolean updateInquiryResultOnFlagChange();

    boolean useDspCodecWhenControllerDoesNotSupport();

    boolean useEntireMessageHandle();

    boolean useLeShimConnectionMapGuard();

    boolean useLocalOobExtendedCommand();

    boolean vcpMuteUnmute();
}
