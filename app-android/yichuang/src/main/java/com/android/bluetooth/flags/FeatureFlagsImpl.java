package com.android.bluetooth.flags;

import android.provider.DeviceConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class FeatureFlagsImpl implements FeatureFlags {
    private static boolean bluetooth_is_cached = false;
    private static boolean audioPortBinderInheritRt = true;
    private static boolean explicitKillFromSystemServer = true;

    private void load_overrides_bluetooth() {
        try {
            DeviceConfig.Properties properties = DeviceConfig.getProperties("bluetooth", new String[0]);
            audioPortBinderInheritRt = properties.getBoolean(Flags.FLAG_AUDIO_PORT_BINDER_INHERIT_RT, true);
            explicitKillFromSystemServer = properties.getBoolean(Flags.FLAG_EXPLICIT_KILL_FROM_SYSTEM_SERVER, true);
            bluetooth_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace bluetooth from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpAsyncAllowLowLatency() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpConcurrentSourceSink() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpIgnoreStartedWhenResponder() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpOffloadCodecExtensibility() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpServiceLooper() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean absVolumeSdpConflict() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean airplaneModeXBleOn() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean allowSwitchingHidAndHogp() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean androidHeadtrackerService() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean apiGetConnectionStateUsingIdentityAddress() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean ashaAsrc() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean asymmetricPhyForUnidirectionalCis() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean audioPortBinderInheritRt() {
        if (!bluetooth_is_cached) {
            load_overrides_bluetooth();
        }
        return audioPortBinderInheritRt;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean audioRoutingCentralization() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean autoConnectOnHfpWhenNoA2dpDevice() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean autoConnectOnMultipleHfpWhenNoA2dpDevice() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean autoOnFeature() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean avdtpErrorCodes() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean avoidStaticLoadingOfNative() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean avrcpConnectA2dpDelayed() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean avrcpSdpRecords() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bleCheckDataLengthOnLegacyAdvertising() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bleContextMapRemoveFix() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bleGattServerUseAddressTypeInConnection() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bleScanAdvMetricsRedesign() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bluetoothPowerTelemetry() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bondTransportAfterBondCancelFix() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean breakUhidPollingEarly() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean browsingRefactor() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btSocketApiL2capCid() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btSystemContextReport() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaAgCmdBrsfAllowUint32() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaAvSetconfigRejTypeConfusion() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaAvUsePeerCodec() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaDmDeferDeviceDiscoveryStateChangeUntilRnrComplete() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaDmDiscStuckInCancellingFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaDmDiscoverBoth() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean cancelPairingOnlyOnDisconnectedTransport() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean channelSounding() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean channelSoundingInStack() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean cleanupLeOnlyDeviceType() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean clearCollisionStateOnPairingComplete() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean closeRfcommInsteadOfReset() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean connectHidAfterServiceDiscovery() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean continueServiceDiscoveryWhenCancelDeviceDiscovery() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean correctBondTypeOfLoadedDevices() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean deviceIotConfigLogging() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean divideLongSingleGapData() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean doNotReplaceExistingCodWithUncategorizedCod() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean dumpsysAcquireStackWhenExecuting() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean enableHapByDefault() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean enableSniffOffload() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean encryptedAdvertisingData() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean ensureValidAdvFlag() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean enumerateGattErrors() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean explicitKillFromSystemServer() {
        if (!bluetooth_is_cached) {
            load_overrides_bluetooth();
        }
        return explicitKillFromSystemServer;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fastBindToApp() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixHfpQual19() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixLeOobPairingBypass() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixLePairingPasskeyEntryBypass() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixNonconnectableScannableAdvertisement() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixPairingFailureReasonFromRemote() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean flossSeparateHostPrivacyAndLlprivacy() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean forceBredrForSdpRetry() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattCleanupRestrictedHandles() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattDropAclOnOutOfResourcesFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattFixDeviceBusy() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattReconnectOnBtOnFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattRediscoverOnCanceled() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gdxDeviceDiscovery() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gdxServiceDiscovery() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean getAddressTypeApi() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean handleDeliverySendingFailureEvents() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean headsetClientAmHfVolumeSymmetric() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean headtrackerCodecCapability() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean hfpCodecAptxVoice() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean hidReportQueuing() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean higherL2capFlushThreshold() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean identityAddressNullIfUnknown() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean ignoreBondTypeForLe() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean isScoManagedByAudio() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keepHfpActiveDuringLeaudioHandover() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keepStoppedMediaBrowserService() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keyMissingAsOrderedBroadcast() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keyMissingBroadcast() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keyMissingClassicDevice() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean killInsteadOfExit() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean l2capLeDoNotAdjustMinInterval() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean l2capPCcbCheckRewrite() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean l2capTxCompleteCbInfo() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leAudioBaseEcosystemInterval() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leAudioDevTypeDetectionFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leAudioSupportUnidirectionalVoiceAssistant() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leInquiryDuration() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean lePeriodicScanningReassembler() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leScanFixRemoteException() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leScanUseAddressType() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leScanUseUidForImportance() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioActiveDeviceManagerGroupHandlingFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioAddSamplingFrequencies() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioAllowLeaudioOnlyDevices() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioAllowedContextMask() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioApiSynchronizedBlockFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBigDependsOnAudioState() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastAssistantHandleCommandStatuses() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastAssistantPeripheralEntrustment() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastAudioHandoverPolicies() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastDestroyAfterTimeout() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastExtractPeriodicScannerFromStateMachine() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastFeatureSupport() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastMonitorSourceSyncStatus() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastStopOnStreamingRequest() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastVolumeControlForConnectedDevices() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastVolumeControlWithSetVolume() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioCallbackOnGroupStreamStatus() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioCodecConfigCallbackOrderFix() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioDynamicSpatialAudio() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioEnableHealthBasedActions() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioGettingActiveStateSupport() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioHalClientAsrc() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioMcsTbsAuthorizationRebondFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioMonoLocationErrata() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioMulticodecAidlSupport() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioMultipleVocsInstancesApi() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioNoContextValidateStreamingRequest() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioQuickLeaudioToggleSwitchFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioResumeActiveAfterHfpHandover() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioStartRequestStateMutexCheck() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioStartStreamRaceFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioSynchronizeStart() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioUnicastInactivateDeviceBasedOnContext() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioUseAudioModeListener() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioVolumeChangeOnRingtoneFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean loadDidConfigFromSysprops() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean mapLimitNotification() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean mcpAllowPlayWithoutActivePlayer() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean metadataApiInactiveAudioDeviceUponConnection() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean mfiHasUuid() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean msftAddrTrackingQuirk() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean nrpaNonConnectableAdv() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean oppFixMultipleNotificationsIssues() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean oppIgnoreContentObserverAfterServiceStop() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean oppStartActivityDirectlyFromNotification() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean pairingOnUnknownTransport() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean phyToNative() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean pretendNetworkService() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean preventHogpReconnectWhenConnected() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean randomizeDeviceLevelMediaIds() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean readModelNumFix() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean removeAddressMapOnUnbond() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean resetAfterCollision() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean resetAgStateOnCollision() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean resetPairingOnlyForRelatedServiceDiscovery() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean respectBleScanSetting() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean retryEscoWithZeroRetransmissionEffort() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rfcommAlwaysUseMitm() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rfcommBypassPostToMain() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rnrPresentDuringServiceDiscovery() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rnrResetStateAtCancel() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rnrStoreDeviceType() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rnrValidatePageScanRepetitionMode() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean runBleAudioTicksInWorkerThread() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean runClockRecoveryInWorkerThread() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean saveInitialHidConnectionPolicy() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean scanManagerRefactor() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean scanRecordManufacturerDataMerge() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean secDontClearKeysOnEncryptionErr() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean separateServiceAndDeviceDiscovery() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean settingsCanControlHapPreset() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean sinkAudioPolicyHandover() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean skipUnknownRobustCaching() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean stackSdpDetectNilPropertyType() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean stackSdpDisconnectWhenCancelInPendingState() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean supportExclusiveManager() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean supportMetadataDeviceTypesApis() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean suppressHidRejectionBroadcast() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean synchronousBtaSec() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean systemServerMessenger() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean temporaryPairingDeviceProperties() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean uncachePlayerWhenBrowsedPlayerChanges() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean unixFileSocketCreationFailure() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean updateInquiryResultOnFlagChange() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean useDspCodecWhenControllerDoesNotSupport() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean useEntireMessageHandle() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean useLeShimConnectionMapGuard() {
        return false;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean useLocalOobExtendedCommand() {
        return true;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean vcpMuteUnmute() {
        return false;
    }
}
