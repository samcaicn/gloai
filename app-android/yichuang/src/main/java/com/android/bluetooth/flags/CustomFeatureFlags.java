package com.android.bluetooth.flags;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class CustomFeatureFlags implements FeatureFlags {
    private BiPredicate<String, Predicate<FeatureFlags>> mGetValueImpl;
    private Set<String> mReadOnlyFlagsSet = new HashSet(Arrays.asList(Flags.FLAG_A2DP_ASYNC_ALLOW_LOW_LATENCY, Flags.FLAG_A2DP_CONCURRENT_SOURCE_SINK, Flags.FLAG_A2DP_IGNORE_STARTED_WHEN_RESPONDER, Flags.FLAG_A2DP_OFFLOAD_CODEC_EXTENSIBILITY, Flags.FLAG_A2DP_SERVICE_LOOPER, Flags.FLAG_ABS_VOLUME_SDP_CONFLICT, Flags.FLAG_AIRPLANE_MODE_X_BLE_ON, Flags.FLAG_ALLOW_SWITCHING_HID_AND_HOGP, Flags.FLAG_ANDROID_HEADTRACKER_SERVICE, Flags.FLAG_API_GET_CONNECTION_STATE_USING_IDENTITY_ADDRESS, Flags.FLAG_ASHA_ASRC, Flags.FLAG_ASYMMETRIC_PHY_FOR_UNIDIRECTIONAL_CIS, Flags.FLAG_AUDIO_ROUTING_CENTRALIZATION, Flags.FLAG_AUTO_CONNECT_ON_HFP_WHEN_NO_A2DP_DEVICE, Flags.FLAG_AUTO_CONNECT_ON_MULTIPLE_HFP_WHEN_NO_A2DP_DEVICE, Flags.FLAG_AUTO_ON_FEATURE, Flags.FLAG_AVDTP_ERROR_CODES, Flags.FLAG_AVOID_STATIC_LOADING_OF_NATIVE, Flags.FLAG_AVRCP_CONNECT_A2DP_DELAYED, Flags.FLAG_AVRCP_SDP_RECORDS, Flags.FLAG_BLE_CHECK_DATA_LENGTH_ON_LEGACY_ADVERTISING, Flags.FLAG_BLE_CONTEXT_MAP_REMOVE_FIX, Flags.FLAG_BLE_GATT_SERVER_USE_ADDRESS_TYPE_IN_CONNECTION, Flags.FLAG_BLE_SCAN_ADV_METRICS_REDESIGN, Flags.FLAG_BLUETOOTH_POWER_TELEMETRY, Flags.FLAG_BOND_TRANSPORT_AFTER_BOND_CANCEL_FIX, Flags.FLAG_BREAK_UHID_POLLING_EARLY, Flags.FLAG_BROWSING_REFACTOR, Flags.FLAG_BT_SOCKET_API_L2CAP_CID, Flags.FLAG_BT_SYSTEM_CONTEXT_REPORT, Flags.FLAG_BTA_AG_CMD_BRSF_ALLOW_UINT32, Flags.FLAG_BTA_AV_SETCONFIG_REJ_TYPE_CONFUSION, Flags.FLAG_BTA_AV_USE_PEER_CODEC, Flags.FLAG_BTA_DM_DEFER_DEVICE_DISCOVERY_STATE_CHANGE_UNTIL_RNR_COMPLETE, Flags.FLAG_BTA_DM_DISC_STUCK_IN_CANCELLING_FIX, Flags.FLAG_BTA_DM_DISCOVER_BOTH, Flags.FLAG_CANCEL_PAIRING_ONLY_ON_DISCONNECTED_TRANSPORT, Flags.FLAG_CHANNEL_SOUNDING, Flags.FLAG_CHANNEL_SOUNDING_IN_STACK, Flags.FLAG_CLEANUP_LE_ONLY_DEVICE_TYPE, Flags.FLAG_CLEAR_COLLISION_STATE_ON_PAIRING_COMPLETE, Flags.FLAG_CLOSE_RFCOMM_INSTEAD_OF_RESET, Flags.FLAG_CONNECT_HID_AFTER_SERVICE_DISCOVERY, Flags.FLAG_CONTINUE_SERVICE_DISCOVERY_WHEN_CANCEL_DEVICE_DISCOVERY, Flags.FLAG_CORRECT_BOND_TYPE_OF_LOADED_DEVICES, Flags.FLAG_DEVICE_IOT_CONFIG_LOGGING, Flags.FLAG_DIVIDE_LONG_SINGLE_GAP_DATA, Flags.FLAG_DO_NOT_REPLACE_EXISTING_COD_WITH_UNCATEGORIZED_COD, Flags.FLAG_DUMPSYS_ACQUIRE_STACK_WHEN_EXECUTING, Flags.FLAG_ENABLE_HAP_BY_DEFAULT, Flags.FLAG_ENABLE_SNIFF_OFFLOAD, Flags.FLAG_ENCRYPTED_ADVERTISING_DATA, Flags.FLAG_ENSURE_VALID_ADV_FLAG, Flags.FLAG_ENUMERATE_GATT_ERRORS, Flags.FLAG_FAST_BIND_TO_APP, Flags.FLAG_FIX_HFP_QUAL_1_9, Flags.FLAG_FIX_LE_OOB_PAIRING_BYPASS, Flags.FLAG_FIX_LE_PAIRING_PASSKEY_ENTRY_BYPASS, Flags.FLAG_FIX_NONCONNECTABLE_SCANNABLE_ADVERTISEMENT, Flags.FLAG_FIX_PAIRING_FAILURE_REASON_FROM_REMOTE, Flags.FLAG_FLOSS_SEPARATE_HOST_PRIVACY_AND_LLPRIVACY, Flags.FLAG_FORCE_BREDR_FOR_SDP_RETRY, Flags.FLAG_GATT_CLEANUP_RESTRICTED_HANDLES, Flags.FLAG_GATT_DROP_ACL_ON_OUT_OF_RESOURCES_FIX, Flags.FLAG_GATT_FIX_DEVICE_BUSY, Flags.FLAG_GATT_RECONNECT_ON_BT_ON_FIX, Flags.FLAG_GATT_REDISCOVER_ON_CANCELED, Flags.FLAG_GDX_DEVICE_DISCOVERY, Flags.FLAG_GDX_SERVICE_DISCOVERY, Flags.FLAG_GET_ADDRESS_TYPE_API, Flags.FLAG_HANDLE_DELIVERY_SENDING_FAILURE_EVENTS, Flags.FLAG_HEADSET_CLIENT_AM_HF_VOLUME_SYMMETRIC, Flags.FLAG_HEADTRACKER_CODEC_CAPABILITY, Flags.FLAG_HFP_CODEC_APTX_VOICE, Flags.FLAG_HID_REPORT_QUEUING, Flags.FLAG_HIGHER_L2CAP_FLUSH_THRESHOLD, Flags.FLAG_IDENTITY_ADDRESS_NULL_IF_UNKNOWN, Flags.FLAG_IGNORE_BOND_TYPE_FOR_LE, Flags.FLAG_IS_SCO_MANAGED_BY_AUDIO, Flags.FLAG_KEEP_HFP_ACTIVE_DURING_LEAUDIO_HANDOVER, Flags.FLAG_KEEP_STOPPED_MEDIA_BROWSER_SERVICE, Flags.FLAG_KEY_MISSING_AS_ORDERED_BROADCAST, Flags.FLAG_KEY_MISSING_BROADCAST, Flags.FLAG_KEY_MISSING_CLASSIC_DEVICE, Flags.FLAG_KILL_INSTEAD_OF_EXIT, Flags.FLAG_L2CAP_LE_DO_NOT_ADJUST_MIN_INTERVAL, Flags.FLAG_L2CAP_P_CCB_CHECK_REWRITE, Flags.FLAG_L2CAP_TX_COMPLETE_CB_INFO, Flags.FLAG_LE_AUDIO_BASE_ECOSYSTEM_INTERVAL, Flags.FLAG_LE_AUDIO_DEV_TYPE_DETECTION_FIX, Flags.FLAG_LE_AUDIO_SUPPORT_UNIDIRECTIONAL_VOICE_ASSISTANT, Flags.FLAG_LE_INQUIRY_DURATION, Flags.FLAG_LE_PERIODIC_SCANNING_REASSEMBLER, Flags.FLAG_LE_SCAN_FIX_REMOTE_EXCEPTION, Flags.FLAG_LE_SCAN_USE_ADDRESS_TYPE, Flags.FLAG_LE_SCAN_USE_UID_FOR_IMPORTANCE, Flags.FLAG_LEAUDIO_ACTIVE_DEVICE_MANAGER_GROUP_HANDLING_FIX, Flags.FLAG_LEAUDIO_ADD_SAMPLING_FREQUENCIES, Flags.FLAG_LEAUDIO_ALLOW_LEAUDIO_ONLY_DEVICES, Flags.FLAG_LEAUDIO_ALLOWED_CONTEXT_MASK, Flags.FLAG_LEAUDIO_API_SYNCHRONIZED_BLOCK_FIX, Flags.FLAG_LEAUDIO_BIG_DEPENDS_ON_AUDIO_STATE, Flags.FLAG_LEAUDIO_BROADCAST_ASSISTANT_HANDLE_COMMAND_STATUSES, Flags.FLAG_LEAUDIO_BROADCAST_ASSISTANT_PERIPHERAL_ENTRUSTMENT, Flags.FLAG_LEAUDIO_BROADCAST_AUDIO_HANDOVER_POLICIES, Flags.FLAG_LEAUDIO_BROADCAST_DESTROY_AFTER_TIMEOUT, Flags.FLAG_LEAUDIO_BROADCAST_EXTRACT_PERIODIC_SCANNER_FROM_STATE_MACHINE, Flags.FLAG_LEAUDIO_BROADCAST_FEATURE_SUPPORT, Flags.FLAG_LEAUDIO_BROADCAST_MONITOR_SOURCE_SYNC_STATUS, Flags.FLAG_LEAUDIO_BROADCAST_STOP_ON_STREAMING_REQUEST, Flags.FLAG_LEAUDIO_BROADCAST_VOLUME_CONTROL_FOR_CONNECTED_DEVICES, Flags.FLAG_LEAUDIO_BROADCAST_VOLUME_CONTROL_WITH_SET_VOLUME, Flags.FLAG_LEAUDIO_CALLBACK_ON_GROUP_STREAM_STATUS, Flags.FLAG_LEAUDIO_CODEC_CONFIG_CALLBACK_ORDER_FIX, Flags.FLAG_LEAUDIO_DYNAMIC_SPATIAL_AUDIO, Flags.FLAG_LEAUDIO_ENABLE_HEALTH_BASED_ACTIONS, Flags.FLAG_LEAUDIO_GETTING_ACTIVE_STATE_SUPPORT, Flags.FLAG_LEAUDIO_HAL_CLIENT_ASRC, Flags.FLAG_LEAUDIO_MCS_TBS_AUTHORIZATION_REBOND_FIX, Flags.FLAG_LEAUDIO_MONO_LOCATION_ERRATA, Flags.FLAG_LEAUDIO_MULTICODEC_AIDL_SUPPORT, Flags.FLAG_LEAUDIO_MULTIPLE_VOCS_INSTANCES_API, Flags.FLAG_LEAUDIO_NO_CONTEXT_VALIDATE_STREAMING_REQUEST, Flags.FLAG_LEAUDIO_QUICK_LEAUDIO_TOGGLE_SWITCH_FIX, Flags.FLAG_LEAUDIO_RESUME_ACTIVE_AFTER_HFP_HANDOVER, Flags.FLAG_LEAUDIO_START_REQUEST_STATE_MUTEX_CHECK, Flags.FLAG_LEAUDIO_START_STREAM_RACE_FIX, Flags.FLAG_LEAUDIO_SYNCHRONIZE_START, Flags.FLAG_LEAUDIO_UNICAST_INACTIVATE_DEVICE_BASED_ON_CONTEXT, Flags.FLAG_LEAUDIO_USE_AUDIO_MODE_LISTENER, Flags.FLAG_LEAUDIO_VOLUME_CHANGE_ON_RINGTONE_FIX, Flags.FLAG_LOAD_DID_CONFIG_FROM_SYSPROPS, Flags.FLAG_MAP_LIMIT_NOTIFICATION, Flags.FLAG_MCP_ALLOW_PLAY_WITHOUT_ACTIVE_PLAYER, Flags.FLAG_METADATA_API_INACTIVE_AUDIO_DEVICE_UPON_CONNECTION, Flags.FLAG_MFI_HAS_UUID, Flags.FLAG_MSFT_ADDR_TRACKING_QUIRK, Flags.FLAG_NRPA_NON_CONNECTABLE_ADV, Flags.FLAG_OPP_FIX_MULTIPLE_NOTIFICATIONS_ISSUES, Flags.FLAG_OPP_IGNORE_CONTENT_OBSERVER_AFTER_SERVICE_STOP, Flags.FLAG_OPP_START_ACTIVITY_DIRECTLY_FROM_NOTIFICATION, Flags.FLAG_PAIRING_ON_UNKNOWN_TRANSPORT, Flags.FLAG_PHY_TO_NATIVE, Flags.FLAG_PRETEND_NETWORK_SERVICE, Flags.FLAG_PREVENT_HOGP_RECONNECT_WHEN_CONNECTED, Flags.FLAG_RANDOMIZE_DEVICE_LEVEL_MEDIA_IDS, Flags.FLAG_READ_MODEL_NUM_FIX, Flags.FLAG_REMOVE_ADDRESS_MAP_ON_UNBOND, Flags.FLAG_RESET_AFTER_COLLISION, Flags.FLAG_RESET_AG_STATE_ON_COLLISION, Flags.FLAG_RESET_PAIRING_ONLY_FOR_RELATED_SERVICE_DISCOVERY, Flags.FLAG_RESPECT_BLE_SCAN_SETTING, Flags.FLAG_RETRY_ESCO_WITH_ZERO_RETRANSMISSION_EFFORT, Flags.FLAG_RFCOMM_ALWAYS_USE_MITM, Flags.FLAG_RFCOMM_BYPASS_POST_TO_MAIN, Flags.FLAG_RNR_PRESENT_DURING_SERVICE_DISCOVERY, Flags.FLAG_RNR_RESET_STATE_AT_CANCEL, Flags.FLAG_RNR_STORE_DEVICE_TYPE, Flags.FLAG_RNR_VALIDATE_PAGE_SCAN_REPETITION_MODE, Flags.FLAG_RUN_BLE_AUDIO_TICKS_IN_WORKER_THREAD, Flags.FLAG_RUN_CLOCK_RECOVERY_IN_WORKER_THREAD, Flags.FLAG_SAVE_INITIAL_HID_CONNECTION_POLICY, Flags.FLAG_SCAN_MANAGER_REFACTOR, Flags.FLAG_SCAN_RECORD_MANUFACTURER_DATA_MERGE, Flags.FLAG_SEC_DONT_CLEAR_KEYS_ON_ENCRYPTION_ERR, Flags.FLAG_SEPARATE_SERVICE_AND_DEVICE_DISCOVERY, Flags.FLAG_SETTINGS_CAN_CONTROL_HAP_PRESET, Flags.FLAG_SINK_AUDIO_POLICY_HANDOVER, Flags.FLAG_SKIP_UNKNOWN_ROBUST_CACHING, Flags.FLAG_STACK_SDP_DETECT_NIL_PROPERTY_TYPE, Flags.FLAG_STACK_SDP_DISCONNECT_WHEN_CANCEL_IN_PENDING_STATE, Flags.FLAG_SUPPORT_EXCLUSIVE_MANAGER, Flags.FLAG_SUPPORT_METADATA_DEVICE_TYPES_APIS, Flags.FLAG_SUPPRESS_HID_REJECTION_BROADCAST, Flags.FLAG_SYNCHRONOUS_BTA_SEC, Flags.FLAG_SYSTEM_SERVER_MESSENGER, Flags.FLAG_TEMPORARY_PAIRING_DEVICE_PROPERTIES, Flags.FLAG_UNCACHE_PLAYER_WHEN_BROWSED_PLAYER_CHANGES, Flags.FLAG_UNIX_FILE_SOCKET_CREATION_FAILURE, Flags.FLAG_UPDATE_INQUIRY_RESULT_ON_FLAG_CHANGE, Flags.FLAG_USE_DSP_CODEC_WHEN_CONTROLLER_DOES_NOT_SUPPORT, Flags.FLAG_USE_ENTIRE_MESSAGE_HANDLE, Flags.FLAG_USE_LE_SHIM_CONNECTION_MAP_GUARD, Flags.FLAG_USE_LOCAL_OOB_EXTENDED_COMMAND, Flags.FLAG_VCP_MUTE_UNMUTE, ""));

    public CustomFeatureFlags(BiPredicate<String, Predicate<FeatureFlags>> getValueImpl) {
        this.mGetValueImpl = getValueImpl;
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpAsyncAllowLowLatency() {
        return getValue(Flags.FLAG_A2DP_ASYNC_ALLOW_LOW_LATENCY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda12
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).a2dpAsyncAllowLowLatency();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpConcurrentSourceSink() {
        return getValue(Flags.FLAG_A2DP_CONCURRENT_SOURCE_SINK, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda126
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).a2dpConcurrentSourceSink();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpIgnoreStartedWhenResponder() {
        return getValue(Flags.FLAG_A2DP_IGNORE_STARTED_WHEN_RESPONDER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda50
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).a2dpIgnoreStartedWhenResponder();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpOffloadCodecExtensibility() {
        return getValue(Flags.FLAG_A2DP_OFFLOAD_CODEC_EXTENSIBILITY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).a2dpOffloadCodecExtensibility();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean a2dpServiceLooper() {
        return getValue(Flags.FLAG_A2DP_SERVICE_LOOPER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda123
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).a2dpServiceLooper();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean absVolumeSdpConflict() {
        return getValue(Flags.FLAG_ABS_VOLUME_SDP_CONFLICT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda184
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).absVolumeSdpConflict();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean airplaneModeXBleOn() {
        return getValue(Flags.FLAG_AIRPLANE_MODE_X_BLE_ON, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda149
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).airplaneModeXBleOn();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean allowSwitchingHidAndHogp() {
        return getValue(Flags.FLAG_ALLOW_SWITCHING_HID_AND_HOGP, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda35
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).allowSwitchingHidAndHogp();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean androidHeadtrackerService() {
        return getValue(Flags.FLAG_ANDROID_HEADTRACKER_SERVICE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda127
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).androidHeadtrackerService();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean apiGetConnectionStateUsingIdentityAddress() {
        return getValue(Flags.FLAG_API_GET_CONNECTION_STATE_USING_IDENTITY_ADDRESS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda14
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).apiGetConnectionStateUsingIdentityAddress();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean ashaAsrc() {
        return getValue(Flags.FLAG_ASHA_ASRC, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda160
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).ashaAsrc();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean asymmetricPhyForUnidirectionalCis() {
        return getValue(Flags.FLAG_ASYMMETRIC_PHY_FOR_UNIDIRECTIONAL_CIS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda178
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).asymmetricPhyForUnidirectionalCis();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean audioPortBinderInheritRt() {
        return getValue(Flags.FLAG_AUDIO_PORT_BINDER_INHERIT_RT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda102
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).audioPortBinderInheritRt();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean audioRoutingCentralization() {
        return getValue(Flags.FLAG_AUDIO_ROUTING_CENTRALIZATION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda115
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).audioRoutingCentralization();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean autoConnectOnHfpWhenNoA2dpDevice() {
        return getValue(Flags.FLAG_AUTO_CONNECT_ON_HFP_WHEN_NO_A2DP_DEVICE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda61
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).autoConnectOnHfpWhenNoA2dpDevice();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean autoConnectOnMultipleHfpWhenNoA2dpDevice() {
        return getValue(Flags.FLAG_AUTO_CONNECT_ON_MULTIPLE_HFP_WHEN_NO_A2DP_DEVICE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda151
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).autoConnectOnMultipleHfpWhenNoA2dpDevice();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean autoOnFeature() {
        return getValue(Flags.FLAG_AUTO_ON_FEATURE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda179
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).autoOnFeature();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean avdtpErrorCodes() {
        return getValue(Flags.FLAG_AVDTP_ERROR_CODES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda158
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).avdtpErrorCodes();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean avoidStaticLoadingOfNative() {
        return getValue(Flags.FLAG_AVOID_STATIC_LOADING_OF_NATIVE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda45
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).avoidStaticLoadingOfNative();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean avrcpConnectA2dpDelayed() {
        return getValue(Flags.FLAG_AVRCP_CONNECT_A2DP_DELAYED, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda161
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).avrcpConnectA2dpDelayed();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean avrcpSdpRecords() {
        return getValue(Flags.FLAG_AVRCP_SDP_RECORDS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda85
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).avrcpSdpRecords();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bleCheckDataLengthOnLegacyAdvertising() {
        return getValue(Flags.FLAG_BLE_CHECK_DATA_LENGTH_ON_LEGACY_ADVERTISING, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda40
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).bleCheckDataLengthOnLegacyAdvertising();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bleContextMapRemoveFix() {
        return getValue(Flags.FLAG_BLE_CONTEXT_MAP_REMOVE_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda116
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).bleContextMapRemoveFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bleGattServerUseAddressTypeInConnection() {
        return getValue(Flags.FLAG_BLE_GATT_SERVER_USE_ADDRESS_TYPE_IN_CONNECTION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda162
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).bleGattServerUseAddressTypeInConnection();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bleScanAdvMetricsRedesign() {
        return getValue(Flags.FLAG_BLE_SCAN_ADV_METRICS_REDESIGN, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda156
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).bleScanAdvMetricsRedesign();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bluetoothPowerTelemetry() {
        return getValue(Flags.FLAG_BLUETOOTH_POWER_TELEMETRY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda139
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).bluetoothPowerTelemetry();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean bondTransportAfterBondCancelFix() {
        return getValue(Flags.FLAG_BOND_TRANSPORT_AFTER_BOND_CANCEL_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda68
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).bondTransportAfterBondCancelFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean breakUhidPollingEarly() {
        return getValue(Flags.FLAG_BREAK_UHID_POLLING_EARLY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda155
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).breakUhidPollingEarly();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean browsingRefactor() {
        return getValue(Flags.FLAG_BROWSING_REFACTOR, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda11
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).browsingRefactor();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btSocketApiL2capCid() {
        return getValue(Flags.FLAG_BT_SOCKET_API_L2CAP_CID, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda16
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).btSocketApiL2capCid();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btSystemContextReport() {
        return getValue(Flags.FLAG_BT_SYSTEM_CONTEXT_REPORT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda36
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).btSystemContextReport();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaAgCmdBrsfAllowUint32() {
        return getValue(Flags.FLAG_BTA_AG_CMD_BRSF_ALLOW_UINT32, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda89
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).btaAgCmdBrsfAllowUint32();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaAvSetconfigRejTypeConfusion() {
        return getValue(Flags.FLAG_BTA_AV_SETCONFIG_REJ_TYPE_CONFUSION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda65
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).btaAvSetconfigRejTypeConfusion();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaAvUsePeerCodec() {
        return getValue(Flags.FLAG_BTA_AV_USE_PEER_CODEC, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda37
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).btaAvUsePeerCodec();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaDmDeferDeviceDiscoveryStateChangeUntilRnrComplete() {
        return getValue(Flags.FLAG_BTA_DM_DEFER_DEVICE_DISCOVERY_STATE_CHANGE_UNTIL_RNR_COMPLETE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda75
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).btaDmDeferDeviceDiscoveryStateChangeUntilRnrComplete();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaDmDiscStuckInCancellingFix() {
        return getValue(Flags.FLAG_BTA_DM_DISC_STUCK_IN_CANCELLING_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda168
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).btaDmDiscStuckInCancellingFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean btaDmDiscoverBoth() {
        return getValue(Flags.FLAG_BTA_DM_DISCOVER_BOTH, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda84
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).btaDmDiscoverBoth();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean cancelPairingOnlyOnDisconnectedTransport() {
        return getValue(Flags.FLAG_CANCEL_PAIRING_ONLY_ON_DISCONNECTED_TRANSPORT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda55
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).cancelPairingOnlyOnDisconnectedTransport();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean channelSounding() {
        return getValue(Flags.FLAG_CHANNEL_SOUNDING, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda60
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).channelSounding();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean channelSoundingInStack() {
        return getValue(Flags.FLAG_CHANNEL_SOUNDING_IN_STACK, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda108
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).channelSoundingInStack();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean cleanupLeOnlyDeviceType() {
        return getValue(Flags.FLAG_CLEANUP_LE_ONLY_DEVICE_TYPE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda148
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).cleanupLeOnlyDeviceType();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean clearCollisionStateOnPairingComplete() {
        return getValue(Flags.FLAG_CLEAR_COLLISION_STATE_ON_PAIRING_COMPLETE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda172
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).clearCollisionStateOnPairingComplete();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean closeRfcommInsteadOfReset() {
        return getValue(Flags.FLAG_CLOSE_RFCOMM_INSTEAD_OF_RESET, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda38
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).closeRfcommInsteadOfReset();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean connectHidAfterServiceDiscovery() {
        return getValue(Flags.FLAG_CONNECT_HID_AFTER_SERVICE_DISCOVERY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).connectHidAfterServiceDiscovery();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean continueServiceDiscoveryWhenCancelDeviceDiscovery() {
        return getValue(Flags.FLAG_CONTINUE_SERVICE_DISCOVERY_WHEN_CANCEL_DEVICE_DISCOVERY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda173
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).continueServiceDiscoveryWhenCancelDeviceDiscovery();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean correctBondTypeOfLoadedDevices() {
        return getValue(Flags.FLAG_CORRECT_BOND_TYPE_OF_LOADED_DEVICES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda124
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).correctBondTypeOfLoadedDevices();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean deviceIotConfigLogging() {
        return getValue(Flags.FLAG_DEVICE_IOT_CONFIG_LOGGING, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda78
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).deviceIotConfigLogging();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean divideLongSingleGapData() {
        return getValue(Flags.FLAG_DIVIDE_LONG_SINGLE_GAP_DATA, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda43
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).divideLongSingleGapData();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean doNotReplaceExistingCodWithUncategorizedCod() {
        return getValue(Flags.FLAG_DO_NOT_REPLACE_EXISTING_COD_WITH_UNCATEGORIZED_COD, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda112
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).doNotReplaceExistingCodWithUncategorizedCod();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean dumpsysAcquireStackWhenExecuting() {
        return getValue(Flags.FLAG_DUMPSYS_ACQUIRE_STACK_WHEN_EXECUTING, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda132
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).dumpsysAcquireStackWhenExecuting();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean enableHapByDefault() {
        return getValue(Flags.FLAG_ENABLE_HAP_BY_DEFAULT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda71
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).enableHapByDefault();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean enableSniffOffload() {
        return getValue(Flags.FLAG_ENABLE_SNIFF_OFFLOAD, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda69
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).enableSniffOffload();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean encryptedAdvertisingData() {
        return getValue(Flags.FLAG_ENCRYPTED_ADVERTISING_DATA, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda58
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).encryptedAdvertisingData();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean ensureValidAdvFlag() {
        return getValue(Flags.FLAG_ENSURE_VALID_ADV_FLAG, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda79
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).ensureValidAdvFlag();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean enumerateGattErrors() {
        return getValue(Flags.FLAG_ENUMERATE_GATT_ERRORS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda152
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).enumerateGattErrors();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean explicitKillFromSystemServer() {
        return getValue(Flags.FLAG_EXPLICIT_KILL_FROM_SYSTEM_SERVER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda133
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).explicitKillFromSystemServer();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fastBindToApp() {
        return getValue(Flags.FLAG_FAST_BIND_TO_APP, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda145
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).fastBindToApp();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixHfpQual19() {
        return getValue(Flags.FLAG_FIX_HFP_QUAL_1_9, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda117
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).fixHfpQual19();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixLeOobPairingBypass() {
        return getValue(Flags.FLAG_FIX_LE_OOB_PAIRING_BYPASS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda175
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).fixLeOobPairingBypass();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixLePairingPasskeyEntryBypass() {
        return getValue(Flags.FLAG_FIX_LE_PAIRING_PASSKEY_ENTRY_BYPASS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda120
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).fixLePairingPasskeyEntryBypass();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixNonconnectableScannableAdvertisement() {
        return getValue(Flags.FLAG_FIX_NONCONNECTABLE_SCANNABLE_ADVERTISEMENT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda101
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).fixNonconnectableScannableAdvertisement();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean fixPairingFailureReasonFromRemote() {
        return getValue(Flags.FLAG_FIX_PAIRING_FAILURE_REASON_FROM_REMOTE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda150
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).fixPairingFailureReasonFromRemote();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean flossSeparateHostPrivacyAndLlprivacy() {
        return getValue(Flags.FLAG_FLOSS_SEPARATE_HOST_PRIVACY_AND_LLPRIVACY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda118
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).flossSeparateHostPrivacyAndLlprivacy();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean forceBredrForSdpRetry() {
        return getValue(Flags.FLAG_FORCE_BREDR_FOR_SDP_RETRY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda91
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).forceBredrForSdpRetry();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattCleanupRestrictedHandles() {
        return getValue(Flags.FLAG_GATT_CLEANUP_RESTRICTED_HANDLES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda5
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).gattCleanupRestrictedHandles();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattDropAclOnOutOfResourcesFix() {
        return getValue(Flags.FLAG_GATT_DROP_ACL_ON_OUT_OF_RESOURCES_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda28
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).gattDropAclOnOutOfResourcesFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattFixDeviceBusy() {
        return getValue(Flags.FLAG_GATT_FIX_DEVICE_BUSY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda67
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).gattFixDeviceBusy();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattReconnectOnBtOnFix() {
        return getValue(Flags.FLAG_GATT_RECONNECT_ON_BT_ON_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda44
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).gattReconnectOnBtOnFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gattRediscoverOnCanceled() {
        return getValue(Flags.FLAG_GATT_REDISCOVER_ON_CANCELED, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda181
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).gattRediscoverOnCanceled();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gdxDeviceDiscovery() {
        return getValue(Flags.FLAG_GDX_DEVICE_DISCOVERY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).gdxDeviceDiscovery();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean gdxServiceDiscovery() {
        return getValue(Flags.FLAG_GDX_SERVICE_DISCOVERY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda105
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).gdxServiceDiscovery();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean getAddressTypeApi() {
        return getValue(Flags.FLAG_GET_ADDRESS_TYPE_API, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda141
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).getAddressTypeApi();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean handleDeliverySendingFailureEvents() {
        return getValue(Flags.FLAG_HANDLE_DELIVERY_SENDING_FAILURE_EVENTS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda42
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).handleDeliverySendingFailureEvents();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean headsetClientAmHfVolumeSymmetric() {
        return getValue(Flags.FLAG_HEADSET_CLIENT_AM_HF_VOLUME_SYMMETRIC, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda46
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).headsetClientAmHfVolumeSymmetric();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean headtrackerCodecCapability() {
        return getValue(Flags.FLAG_HEADTRACKER_CODEC_CAPABILITY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda114
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).headtrackerCodecCapability();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean hfpCodecAptxVoice() {
        return getValue(Flags.FLAG_HFP_CODEC_APTX_VOICE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda9
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).hfpCodecAptxVoice();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean hidReportQueuing() {
        return getValue(Flags.FLAG_HID_REPORT_QUEUING, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda47
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).hidReportQueuing();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean higherL2capFlushThreshold() {
        return getValue(Flags.FLAG_HIGHER_L2CAP_FLUSH_THRESHOLD, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda106
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).higherL2capFlushThreshold();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean identityAddressNullIfUnknown() {
        return getValue(Flags.FLAG_IDENTITY_ADDRESS_NULL_IF_UNKNOWN, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda137
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).identityAddressNullIfUnknown();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean ignoreBondTypeForLe() {
        return getValue(Flags.FLAG_IGNORE_BOND_TYPE_FOR_LE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda159
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).ignoreBondTypeForLe();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean isScoManagedByAudio() {
        return getValue(Flags.FLAG_IS_SCO_MANAGED_BY_AUDIO, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda144
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).isScoManagedByAudio();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keepHfpActiveDuringLeaudioHandover() {
        return getValue(Flags.FLAG_KEEP_HFP_ACTIVE_DURING_LEAUDIO_HANDOVER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda20
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).keepHfpActiveDuringLeaudioHandover();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keepStoppedMediaBrowserService() {
        return getValue(Flags.FLAG_KEEP_STOPPED_MEDIA_BROWSER_SERVICE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda130
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).keepStoppedMediaBrowserService();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keyMissingAsOrderedBroadcast() {
        return getValue(Flags.FLAG_KEY_MISSING_AS_ORDERED_BROADCAST, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda59
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).keyMissingAsOrderedBroadcast();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keyMissingBroadcast() {
        return getValue(Flags.FLAG_KEY_MISSING_BROADCAST, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda27
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).keyMissingBroadcast();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean keyMissingClassicDevice() {
        return getValue(Flags.FLAG_KEY_MISSING_CLASSIC_DEVICE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda140
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).keyMissingClassicDevice();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean killInsteadOfExit() {
        return getValue(Flags.FLAG_KILL_INSTEAD_OF_EXIT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda88
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).killInsteadOfExit();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean l2capLeDoNotAdjustMinInterval() {
        return getValue(Flags.FLAG_L2CAP_LE_DO_NOT_ADJUST_MIN_INTERVAL, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda13
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).l2capLeDoNotAdjustMinInterval();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean l2capPCcbCheckRewrite() {
        return getValue(Flags.FLAG_L2CAP_P_CCB_CHECK_REWRITE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda154
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).l2capPCcbCheckRewrite();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean l2capTxCompleteCbInfo() {
        return getValue(Flags.FLAG_L2CAP_TX_COMPLETE_CB_INFO, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda146
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).l2capTxCompleteCbInfo();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leAudioBaseEcosystemInterval() {
        return getValue(Flags.FLAG_LE_AUDIO_BASE_ECOSYSTEM_INTERVAL, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda22
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leAudioBaseEcosystemInterval();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leAudioDevTypeDetectionFix() {
        return getValue(Flags.FLAG_LE_AUDIO_DEV_TYPE_DETECTION_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda104
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leAudioDevTypeDetectionFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leAudioSupportUnidirectionalVoiceAssistant() {
        return getValue(Flags.FLAG_LE_AUDIO_SUPPORT_UNIDIRECTIONAL_VOICE_ASSISTANT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda86
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leAudioSupportUnidirectionalVoiceAssistant();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leInquiryDuration() {
        return getValue(Flags.FLAG_LE_INQUIRY_DURATION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leInquiryDuration();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean lePeriodicScanningReassembler() {
        return getValue(Flags.FLAG_LE_PERIODIC_SCANNING_REASSEMBLER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda94
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).lePeriodicScanningReassembler();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leScanFixRemoteException() {
        return getValue(Flags.FLAG_LE_SCAN_FIX_REMOTE_EXCEPTION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda48
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leScanFixRemoteException();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leScanUseAddressType() {
        return getValue(Flags.FLAG_LE_SCAN_USE_ADDRESS_TYPE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda143
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leScanUseAddressType();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leScanUseUidForImportance() {
        return getValue(Flags.FLAG_LE_SCAN_USE_UID_FOR_IMPORTANCE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda122
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leScanUseUidForImportance();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioActiveDeviceManagerGroupHandlingFix() {
        return getValue(Flags.FLAG_LEAUDIO_ACTIVE_DEVICE_MANAGER_GROUP_HANDLING_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda63
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioActiveDeviceManagerGroupHandlingFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioAddSamplingFrequencies() {
        return getValue(Flags.FLAG_LEAUDIO_ADD_SAMPLING_FREQUENCIES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda185
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioAddSamplingFrequencies();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioAllowLeaudioOnlyDevices() {
        return getValue(Flags.FLAG_LEAUDIO_ALLOW_LEAUDIO_ONLY_DEVICES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda170
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioAllowLeaudioOnlyDevices();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioAllowedContextMask() {
        return getValue(Flags.FLAG_LEAUDIO_ALLOWED_CONTEXT_MASK, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda109
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioAllowedContextMask();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioApiSynchronizedBlockFix() {
        return getValue(Flags.FLAG_LEAUDIO_API_SYNCHRONIZED_BLOCK_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda183
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioApiSynchronizedBlockFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBigDependsOnAudioState() {
        return getValue(Flags.FLAG_LEAUDIO_BIG_DEPENDS_ON_AUDIO_STATE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda29
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBigDependsOnAudioState();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastAssistantHandleCommandStatuses() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_ASSISTANT_HANDLE_COMMAND_STATUSES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda53
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastAssistantHandleCommandStatuses();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastAssistantPeripheralEntrustment() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_ASSISTANT_PERIPHERAL_ENTRUSTMENT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda93
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastAssistantPeripheralEntrustment();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastAudioHandoverPolicies() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_AUDIO_HANDOVER_POLICIES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda164
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastAudioHandoverPolicies();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastDestroyAfterTimeout() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_DESTROY_AFTER_TIMEOUT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda87
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastDestroyAfterTimeout();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastExtractPeriodicScannerFromStateMachine() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_EXTRACT_PERIODIC_SCANNER_FROM_STATE_MACHINE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda113
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastExtractPeriodicScannerFromStateMachine();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastFeatureSupport() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_FEATURE_SUPPORT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda176
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastFeatureSupport();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastMonitorSourceSyncStatus() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_MONITOR_SOURCE_SYNC_STATUS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda103
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastMonitorSourceSyncStatus();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastStopOnStreamingRequest() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_STOP_ON_STREAMING_REQUEST, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda72
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastStopOnStreamingRequest();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastVolumeControlForConnectedDevices() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_VOLUME_CONTROL_FOR_CONNECTED_DEVICES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda51
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastVolumeControlForConnectedDevices();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioBroadcastVolumeControlWithSetVolume() {
        return getValue(Flags.FLAG_LEAUDIO_BROADCAST_VOLUME_CONTROL_WITH_SET_VOLUME, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda166
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioBroadcastVolumeControlWithSetVolume();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioCallbackOnGroupStreamStatus() {
        return getValue(Flags.FLAG_LEAUDIO_CALLBACK_ON_GROUP_STREAM_STATUS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda95
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioCallbackOnGroupStreamStatus();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioCodecConfigCallbackOrderFix() {
        return getValue(Flags.FLAG_LEAUDIO_CODEC_CONFIG_CALLBACK_ORDER_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda165
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioCodecConfigCallbackOrderFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioDynamicSpatialAudio() {
        return getValue(Flags.FLAG_LEAUDIO_DYNAMIC_SPATIAL_AUDIO, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda70
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioDynamicSpatialAudio();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioEnableHealthBasedActions() {
        return getValue(Flags.FLAG_LEAUDIO_ENABLE_HEALTH_BASED_ACTIONS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda66
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioEnableHealthBasedActions();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioGettingActiveStateSupport() {
        return getValue(Flags.FLAG_LEAUDIO_GETTING_ACTIVE_STATE_SUPPORT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda76
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioGettingActiveStateSupport();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioHalClientAsrc() {
        return getValue(Flags.FLAG_LEAUDIO_HAL_CLIENT_ASRC, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda23
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioHalClientAsrc();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioMcsTbsAuthorizationRebondFix() {
        return getValue(Flags.FLAG_LEAUDIO_MCS_TBS_AUTHORIZATION_REBOND_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda26
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioMcsTbsAuthorizationRebondFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioMonoLocationErrata() {
        return getValue(Flags.FLAG_LEAUDIO_MONO_LOCATION_ERRATA, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda182
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioMonoLocationErrata();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioMulticodecAidlSupport() {
        return getValue(Flags.FLAG_LEAUDIO_MULTICODEC_AIDL_SUPPORT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda62
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioMulticodecAidlSupport();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioMultipleVocsInstancesApi() {
        return getValue(Flags.FLAG_LEAUDIO_MULTIPLE_VOCS_INSTANCES_API, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda153
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioMultipleVocsInstancesApi();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioNoContextValidateStreamingRequest() {
        return getValue(Flags.FLAG_LEAUDIO_NO_CONTEXT_VALIDATE_STREAMING_REQUEST, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda25
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioNoContextValidateStreamingRequest();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioQuickLeaudioToggleSwitchFix() {
        return getValue(Flags.FLAG_LEAUDIO_QUICK_LEAUDIO_TOGGLE_SWITCH_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda180
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioQuickLeaudioToggleSwitchFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioResumeActiveAfterHfpHandover() {
        return getValue(Flags.FLAG_LEAUDIO_RESUME_ACTIVE_AFTER_HFP_HANDOVER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda110
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioResumeActiveAfterHfpHandover();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioStartRequestStateMutexCheck() {
        return getValue(Flags.FLAG_LEAUDIO_START_REQUEST_STATE_MUTEX_CHECK, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda77
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioStartRequestStateMutexCheck();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioStartStreamRaceFix() {
        return getValue(Flags.FLAG_LEAUDIO_START_STREAM_RACE_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda96
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioStartStreamRaceFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioSynchronizeStart() {
        return getValue(Flags.FLAG_LEAUDIO_SYNCHRONIZE_START, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda119
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioSynchronizeStart();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioUnicastInactivateDeviceBasedOnContext() {
        return getValue(Flags.FLAG_LEAUDIO_UNICAST_INACTIVATE_DEVICE_BASED_ON_CONTEXT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda92
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioUnicastInactivateDeviceBasedOnContext();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioUseAudioModeListener() {
        return getValue(Flags.FLAG_LEAUDIO_USE_AUDIO_MODE_LISTENER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda128
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioUseAudioModeListener();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean leaudioVolumeChangeOnRingtoneFix() {
        return getValue(Flags.FLAG_LEAUDIO_VOLUME_CHANGE_ON_RINGTONE_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).leaudioVolumeChangeOnRingtoneFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean loadDidConfigFromSysprops() {
        return getValue(Flags.FLAG_LOAD_DID_CONFIG_FROM_SYSPROPS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda21
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).loadDidConfigFromSysprops();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean mapLimitNotification() {
        return getValue(Flags.FLAG_MAP_LIMIT_NOTIFICATION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda142
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).mapLimitNotification();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean mcpAllowPlayWithoutActivePlayer() {
        return getValue(Flags.FLAG_MCP_ALLOW_PLAY_WITHOUT_ACTIVE_PLAYER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda49
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).mcpAllowPlayWithoutActivePlayer();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean metadataApiInactiveAudioDeviceUponConnection() {
        return getValue(Flags.FLAG_METADATA_API_INACTIVE_AUDIO_DEVICE_UPON_CONNECTION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda147
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).metadataApiInactiveAudioDeviceUponConnection();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean mfiHasUuid() {
        return getValue(Flags.FLAG_MFI_HAS_UUID, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda30
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).mfiHasUuid();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean msftAddrTrackingQuirk() {
        return getValue(Flags.FLAG_MSFT_ADDR_TRACKING_QUIRK, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda18
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).msftAddrTrackingQuirk();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean nrpaNonConnectableAdv() {
        return getValue(Flags.FLAG_NRPA_NON_CONNECTABLE_ADV, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda131
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).nrpaNonConnectableAdv();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean oppFixMultipleNotificationsIssues() {
        return getValue(Flags.FLAG_OPP_FIX_MULTIPLE_NOTIFICATIONS_ISSUES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda82
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).oppFixMultipleNotificationsIssues();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean oppIgnoreContentObserverAfterServiceStop() {
        return getValue(Flags.FLAG_OPP_IGNORE_CONTENT_OBSERVER_AFTER_SERVICE_STOP, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda171
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).oppIgnoreContentObserverAfterServiceStop();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean oppStartActivityDirectlyFromNotification() {
        return getValue(Flags.FLAG_OPP_START_ACTIVITY_DIRECTLY_FROM_NOTIFICATION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda125
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).oppStartActivityDirectlyFromNotification();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean pairingOnUnknownTransport() {
        return getValue(Flags.FLAG_PAIRING_ON_UNKNOWN_TRANSPORT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda157
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).pairingOnUnknownTransport();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean phyToNative() {
        return getValue(Flags.FLAG_PHY_TO_NATIVE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda80
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).phyToNative();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean pretendNetworkService() {
        return getValue(Flags.FLAG_PRETEND_NETWORK_SERVICE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda99
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).pretendNetworkService();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean preventHogpReconnectWhenConnected() {
        return getValue(Flags.FLAG_PREVENT_HOGP_RECONNECT_WHEN_CONNECTED, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda74
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).preventHogpReconnectWhenConnected();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean randomizeDeviceLevelMediaIds() {
        return getValue(Flags.FLAG_RANDOMIZE_DEVICE_LEVEL_MEDIA_IDS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda57
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).randomizeDeviceLevelMediaIds();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean readModelNumFix() {
        return getValue(Flags.FLAG_READ_MODEL_NUM_FIX, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda177
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).readModelNumFix();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean removeAddressMapOnUnbond() {
        return getValue(Flags.FLAG_REMOVE_ADDRESS_MAP_ON_UNBOND, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda39
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).removeAddressMapOnUnbond();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean resetAfterCollision() {
        return getValue(Flags.FLAG_RESET_AFTER_COLLISION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda56
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).resetAfterCollision();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean resetAgStateOnCollision() {
        return getValue(Flags.FLAG_RESET_AG_STATE_ON_COLLISION, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda90
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).resetAgStateOnCollision();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean resetPairingOnlyForRelatedServiceDiscovery() {
        return getValue(Flags.FLAG_RESET_PAIRING_ONLY_FOR_RELATED_SERVICE_DISCOVERY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda73
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).resetPairingOnlyForRelatedServiceDiscovery();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean respectBleScanSetting() {
        return getValue(Flags.FLAG_RESPECT_BLE_SCAN_SETTING, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda15
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).respectBleScanSetting();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean retryEscoWithZeroRetransmissionEffort() {
        return getValue(Flags.FLAG_RETRY_ESCO_WITH_ZERO_RETRANSMISSION_EFFORT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda41
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).retryEscoWithZeroRetransmissionEffort();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rfcommAlwaysUseMitm() {
        return getValue(Flags.FLAG_RFCOMM_ALWAYS_USE_MITM, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda186
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).rfcommAlwaysUseMitm();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rfcommBypassPostToMain() {
        return getValue(Flags.FLAG_RFCOMM_BYPASS_POST_TO_MAIN, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda17
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).rfcommBypassPostToMain();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rnrPresentDuringServiceDiscovery() {
        return getValue(Flags.FLAG_RNR_PRESENT_DURING_SERVICE_DISCOVERY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).rnrPresentDuringServiceDiscovery();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rnrResetStateAtCancel() {
        return getValue(Flags.FLAG_RNR_RESET_STATE_AT_CANCEL, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda169
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).rnrResetStateAtCancel();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rnrStoreDeviceType() {
        return getValue(Flags.FLAG_RNR_STORE_DEVICE_TYPE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda54
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).rnrStoreDeviceType();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean rnrValidatePageScanRepetitionMode() {
        return getValue(Flags.FLAG_RNR_VALIDATE_PAGE_SCAN_REPETITION_MODE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda64
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).rnrValidatePageScanRepetitionMode();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean runBleAudioTicksInWorkerThread() {
        return getValue(Flags.FLAG_RUN_BLE_AUDIO_TICKS_IN_WORKER_THREAD, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda33
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).runBleAudioTicksInWorkerThread();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean runClockRecoveryInWorkerThread() {
        return getValue(Flags.FLAG_RUN_CLOCK_RECOVERY_IN_WORKER_THREAD, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda8
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).runClockRecoveryInWorkerThread();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean saveInitialHidConnectionPolicy() {
        return getValue(Flags.FLAG_SAVE_INITIAL_HID_CONNECTION_POLICY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda31
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).saveInitialHidConnectionPolicy();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean scanManagerRefactor() {
        return getValue(Flags.FLAG_SCAN_MANAGER_REFACTOR, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda138
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).scanManagerRefactor();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean scanRecordManufacturerDataMerge() {
        return getValue(Flags.FLAG_SCAN_RECORD_MANUFACTURER_DATA_MERGE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda19
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).scanRecordManufacturerDataMerge();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean secDontClearKeysOnEncryptionErr() {
        return getValue(Flags.FLAG_SEC_DONT_CLEAR_KEYS_ON_ENCRYPTION_ERR, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda83
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).secDontClearKeysOnEncryptionErr();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean separateServiceAndDeviceDiscovery() {
        return getValue(Flags.FLAG_SEPARATE_SERVICE_AND_DEVICE_DISCOVERY, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda98
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).separateServiceAndDeviceDiscovery();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean settingsCanControlHapPreset() {
        return getValue(Flags.FLAG_SETTINGS_CAN_CONTROL_HAP_PRESET, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda121
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).settingsCanControlHapPreset();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean sinkAudioPolicyHandover() {
        return getValue(Flags.FLAG_SINK_AUDIO_POLICY_HANDOVER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda107
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).sinkAudioPolicyHandover();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean skipUnknownRobustCaching() {
        return getValue(Flags.FLAG_SKIP_UNKNOWN_ROBUST_CACHING, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda34
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).skipUnknownRobustCaching();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean stackSdpDetectNilPropertyType() {
        return getValue(Flags.FLAG_STACK_SDP_DETECT_NIL_PROPERTY_TYPE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda111
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).stackSdpDetectNilPropertyType();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean stackSdpDisconnectWhenCancelInPendingState() {
        return getValue(Flags.FLAG_STACK_SDP_DISCONNECT_WHEN_CANCEL_IN_PENDING_STATE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda135
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).stackSdpDisconnectWhenCancelInPendingState();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean supportExclusiveManager() {
        return getValue(Flags.FLAG_SUPPORT_EXCLUSIVE_MANAGER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda24
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).supportExclusiveManager();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean supportMetadataDeviceTypesApis() {
        return getValue(Flags.FLAG_SUPPORT_METADATA_DEVICE_TYPES_APIS, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda32
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).supportMetadataDeviceTypesApis();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean suppressHidRejectionBroadcast() {
        return getValue(Flags.FLAG_SUPPRESS_HID_REJECTION_BROADCAST, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda81
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).suppressHidRejectionBroadcast();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean synchronousBtaSec() {
        return getValue(Flags.FLAG_SYNCHRONOUS_BTA_SEC, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda129
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).synchronousBtaSec();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean systemServerMessenger() {
        return getValue(Flags.FLAG_SYSTEM_SERVER_MESSENGER, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda167
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).systemServerMessenger();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean temporaryPairingDeviceProperties() {
        return getValue(Flags.FLAG_TEMPORARY_PAIRING_DEVICE_PROPERTIES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda10
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).temporaryPairingDeviceProperties();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean uncachePlayerWhenBrowsedPlayerChanges() {
        return getValue(Flags.FLAG_UNCACHE_PLAYER_WHEN_BROWSED_PLAYER_CHANGES, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).uncachePlayerWhenBrowsedPlayerChanges();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean unixFileSocketCreationFailure() {
        return getValue(Flags.FLAG_UNIX_FILE_SOCKET_CREATION_FAILURE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda100
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).unixFileSocketCreationFailure();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean updateInquiryResultOnFlagChange() {
        return getValue(Flags.FLAG_UPDATE_INQUIRY_RESULT_ON_FLAG_CHANGE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda174
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).updateInquiryResultOnFlagChange();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean useDspCodecWhenControllerDoesNotSupport() {
        return getValue(Flags.FLAG_USE_DSP_CODEC_WHEN_CONTROLLER_DOES_NOT_SUPPORT, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda134
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).useDspCodecWhenControllerDoesNotSupport();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean useEntireMessageHandle() {
        return getValue(Flags.FLAG_USE_ENTIRE_MESSAGE_HANDLE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda97
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).useEntireMessageHandle();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean useLeShimConnectionMapGuard() {
        return getValue(Flags.FLAG_USE_LE_SHIM_CONNECTION_MAP_GUARD, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda136
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).useLeShimConnectionMapGuard();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean useLocalOobExtendedCommand() {
        return getValue(Flags.FLAG_USE_LOCAL_OOB_EXTENDED_COMMAND, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda52
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).useLocalOobExtendedCommand();
            }
        });
    }

    @Override // com.android.bluetooth.flags.FeatureFlags
    public boolean vcpMuteUnmute() {
        return getValue(Flags.FLAG_VCP_MUTE_UNMUTE, new Predicate() { // from class: com.android.bluetooth.flags.CustomFeatureFlags$$ExternalSyntheticLambda163
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).vcpMuteUnmute();
            }
        });
    }

    public boolean isFlagReadOnlyOptimized(String flagName) {
        if (this.mReadOnlyFlagsSet.contains(flagName) && isOptimizationEnabled()) {
            return true;
        }
        return false;
    }

    private boolean isOptimizationEnabled() {
        return false;
    }

    protected boolean getValue(String flagName, Predicate<FeatureFlags> getter) {
        return this.mGetValueImpl.test(flagName, getter);
    }

    public List<String> getFlagNames() {
        return Arrays.asList(Flags.FLAG_A2DP_ASYNC_ALLOW_LOW_LATENCY, Flags.FLAG_A2DP_CONCURRENT_SOURCE_SINK, Flags.FLAG_A2DP_IGNORE_STARTED_WHEN_RESPONDER, Flags.FLAG_A2DP_OFFLOAD_CODEC_EXTENSIBILITY, Flags.FLAG_A2DP_SERVICE_LOOPER, Flags.FLAG_ABS_VOLUME_SDP_CONFLICT, Flags.FLAG_AIRPLANE_MODE_X_BLE_ON, Flags.FLAG_ALLOW_SWITCHING_HID_AND_HOGP, Flags.FLAG_ANDROID_HEADTRACKER_SERVICE, Flags.FLAG_API_GET_CONNECTION_STATE_USING_IDENTITY_ADDRESS, Flags.FLAG_ASHA_ASRC, Flags.FLAG_ASYMMETRIC_PHY_FOR_UNIDIRECTIONAL_CIS, Flags.FLAG_AUDIO_PORT_BINDER_INHERIT_RT, Flags.FLAG_AUDIO_ROUTING_CENTRALIZATION, Flags.FLAG_AUTO_CONNECT_ON_HFP_WHEN_NO_A2DP_DEVICE, Flags.FLAG_AUTO_CONNECT_ON_MULTIPLE_HFP_WHEN_NO_A2DP_DEVICE, Flags.FLAG_AUTO_ON_FEATURE, Flags.FLAG_AVDTP_ERROR_CODES, Flags.FLAG_AVOID_STATIC_LOADING_OF_NATIVE, Flags.FLAG_AVRCP_CONNECT_A2DP_DELAYED, Flags.FLAG_AVRCP_SDP_RECORDS, Flags.FLAG_BLE_CHECK_DATA_LENGTH_ON_LEGACY_ADVERTISING, Flags.FLAG_BLE_CONTEXT_MAP_REMOVE_FIX, Flags.FLAG_BLE_GATT_SERVER_USE_ADDRESS_TYPE_IN_CONNECTION, Flags.FLAG_BLE_SCAN_ADV_METRICS_REDESIGN, Flags.FLAG_BLUETOOTH_POWER_TELEMETRY, Flags.FLAG_BOND_TRANSPORT_AFTER_BOND_CANCEL_FIX, Flags.FLAG_BREAK_UHID_POLLING_EARLY, Flags.FLAG_BROWSING_REFACTOR, Flags.FLAG_BT_SOCKET_API_L2CAP_CID, Flags.FLAG_BT_SYSTEM_CONTEXT_REPORT, Flags.FLAG_BTA_AG_CMD_BRSF_ALLOW_UINT32, Flags.FLAG_BTA_AV_SETCONFIG_REJ_TYPE_CONFUSION, Flags.FLAG_BTA_AV_USE_PEER_CODEC, Flags.FLAG_BTA_DM_DEFER_DEVICE_DISCOVERY_STATE_CHANGE_UNTIL_RNR_COMPLETE, Flags.FLAG_BTA_DM_DISC_STUCK_IN_CANCELLING_FIX, Flags.FLAG_BTA_DM_DISCOVER_BOTH, Flags.FLAG_CANCEL_PAIRING_ONLY_ON_DISCONNECTED_TRANSPORT, Flags.FLAG_CHANNEL_SOUNDING, Flags.FLAG_CHANNEL_SOUNDING_IN_STACK, Flags.FLAG_CLEANUP_LE_ONLY_DEVICE_TYPE, Flags.FLAG_CLEAR_COLLISION_STATE_ON_PAIRING_COMPLETE, Flags.FLAG_CLOSE_RFCOMM_INSTEAD_OF_RESET, Flags.FLAG_CONNECT_HID_AFTER_SERVICE_DISCOVERY, Flags.FLAG_CONTINUE_SERVICE_DISCOVERY_WHEN_CANCEL_DEVICE_DISCOVERY, Flags.FLAG_CORRECT_BOND_TYPE_OF_LOADED_DEVICES, Flags.FLAG_DEVICE_IOT_CONFIG_LOGGING, Flags.FLAG_DIVIDE_LONG_SINGLE_GAP_DATA, Flags.FLAG_DO_NOT_REPLACE_EXISTING_COD_WITH_UNCATEGORIZED_COD, Flags.FLAG_DUMPSYS_ACQUIRE_STACK_WHEN_EXECUTING, Flags.FLAG_ENABLE_HAP_BY_DEFAULT, Flags.FLAG_ENABLE_SNIFF_OFFLOAD, Flags.FLAG_ENCRYPTED_ADVERTISING_DATA, Flags.FLAG_ENSURE_VALID_ADV_FLAG, Flags.FLAG_ENUMERATE_GATT_ERRORS, Flags.FLAG_EXPLICIT_KILL_FROM_SYSTEM_SERVER, Flags.FLAG_FAST_BIND_TO_APP, Flags.FLAG_FIX_HFP_QUAL_1_9, Flags.FLAG_FIX_LE_OOB_PAIRING_BYPASS, Flags.FLAG_FIX_LE_PAIRING_PASSKEY_ENTRY_BYPASS, Flags.FLAG_FIX_NONCONNECTABLE_SCANNABLE_ADVERTISEMENT, Flags.FLAG_FIX_PAIRING_FAILURE_REASON_FROM_REMOTE, Flags.FLAG_FLOSS_SEPARATE_HOST_PRIVACY_AND_LLPRIVACY, Flags.FLAG_FORCE_BREDR_FOR_SDP_RETRY, Flags.FLAG_GATT_CLEANUP_RESTRICTED_HANDLES, Flags.FLAG_GATT_DROP_ACL_ON_OUT_OF_RESOURCES_FIX, Flags.FLAG_GATT_FIX_DEVICE_BUSY, Flags.FLAG_GATT_RECONNECT_ON_BT_ON_FIX, Flags.FLAG_GATT_REDISCOVER_ON_CANCELED, Flags.FLAG_GDX_DEVICE_DISCOVERY, Flags.FLAG_GDX_SERVICE_DISCOVERY, Flags.FLAG_GET_ADDRESS_TYPE_API, Flags.FLAG_HANDLE_DELIVERY_SENDING_FAILURE_EVENTS, Flags.FLAG_HEADSET_CLIENT_AM_HF_VOLUME_SYMMETRIC, Flags.FLAG_HEADTRACKER_CODEC_CAPABILITY, Flags.FLAG_HFP_CODEC_APTX_VOICE, Flags.FLAG_HID_REPORT_QUEUING, Flags.FLAG_HIGHER_L2CAP_FLUSH_THRESHOLD, Flags.FLAG_IDENTITY_ADDRESS_NULL_IF_UNKNOWN, Flags.FLAG_IGNORE_BOND_TYPE_FOR_LE, Flags.FLAG_IS_SCO_MANAGED_BY_AUDIO, Flags.FLAG_KEEP_HFP_ACTIVE_DURING_LEAUDIO_HANDOVER, Flags.FLAG_KEEP_STOPPED_MEDIA_BROWSER_SERVICE, Flags.FLAG_KEY_MISSING_AS_ORDERED_BROADCAST, Flags.FLAG_KEY_MISSING_BROADCAST, Flags.FLAG_KEY_MISSING_CLASSIC_DEVICE, Flags.FLAG_KILL_INSTEAD_OF_EXIT, Flags.FLAG_L2CAP_LE_DO_NOT_ADJUST_MIN_INTERVAL, Flags.FLAG_L2CAP_P_CCB_CHECK_REWRITE, Flags.FLAG_L2CAP_TX_COMPLETE_CB_INFO, Flags.FLAG_LE_AUDIO_BASE_ECOSYSTEM_INTERVAL, Flags.FLAG_LE_AUDIO_DEV_TYPE_DETECTION_FIX, Flags.FLAG_LE_AUDIO_SUPPORT_UNIDIRECTIONAL_VOICE_ASSISTANT, Flags.FLAG_LE_INQUIRY_DURATION, Flags.FLAG_LE_PERIODIC_SCANNING_REASSEMBLER, Flags.FLAG_LE_SCAN_FIX_REMOTE_EXCEPTION, Flags.FLAG_LE_SCAN_USE_ADDRESS_TYPE, Flags.FLAG_LE_SCAN_USE_UID_FOR_IMPORTANCE, Flags.FLAG_LEAUDIO_ACTIVE_DEVICE_MANAGER_GROUP_HANDLING_FIX, Flags.FLAG_LEAUDIO_ADD_SAMPLING_FREQUENCIES, Flags.FLAG_LEAUDIO_ALLOW_LEAUDIO_ONLY_DEVICES, Flags.FLAG_LEAUDIO_ALLOWED_CONTEXT_MASK, Flags.FLAG_LEAUDIO_API_SYNCHRONIZED_BLOCK_FIX, Flags.FLAG_LEAUDIO_BIG_DEPENDS_ON_AUDIO_STATE, Flags.FLAG_LEAUDIO_BROADCAST_ASSISTANT_HANDLE_COMMAND_STATUSES, Flags.FLAG_LEAUDIO_BROADCAST_ASSISTANT_PERIPHERAL_ENTRUSTMENT, Flags.FLAG_LEAUDIO_BROADCAST_AUDIO_HANDOVER_POLICIES, Flags.FLAG_LEAUDIO_BROADCAST_DESTROY_AFTER_TIMEOUT, Flags.FLAG_LEAUDIO_BROADCAST_EXTRACT_PERIODIC_SCANNER_FROM_STATE_MACHINE, Flags.FLAG_LEAUDIO_BROADCAST_FEATURE_SUPPORT, Flags.FLAG_LEAUDIO_BROADCAST_MONITOR_SOURCE_SYNC_STATUS, Flags.FLAG_LEAUDIO_BROADCAST_STOP_ON_STREAMING_REQUEST, Flags.FLAG_LEAUDIO_BROADCAST_VOLUME_CONTROL_FOR_CONNECTED_DEVICES, Flags.FLAG_LEAUDIO_BROADCAST_VOLUME_CONTROL_WITH_SET_VOLUME, Flags.FLAG_LEAUDIO_CALLBACK_ON_GROUP_STREAM_STATUS, Flags.FLAG_LEAUDIO_CODEC_CONFIG_CALLBACK_ORDER_FIX, Flags.FLAG_LEAUDIO_DYNAMIC_SPATIAL_AUDIO, Flags.FLAG_LEAUDIO_ENABLE_HEALTH_BASED_ACTIONS, Flags.FLAG_LEAUDIO_GETTING_ACTIVE_STATE_SUPPORT, Flags.FLAG_LEAUDIO_HAL_CLIENT_ASRC, Flags.FLAG_LEAUDIO_MCS_TBS_AUTHORIZATION_REBOND_FIX, Flags.FLAG_LEAUDIO_MONO_LOCATION_ERRATA, Flags.FLAG_LEAUDIO_MULTICODEC_AIDL_SUPPORT, Flags.FLAG_LEAUDIO_MULTIPLE_VOCS_INSTANCES_API, Flags.FLAG_LEAUDIO_NO_CONTEXT_VALIDATE_STREAMING_REQUEST, Flags.FLAG_LEAUDIO_QUICK_LEAUDIO_TOGGLE_SWITCH_FIX, Flags.FLAG_LEAUDIO_RESUME_ACTIVE_AFTER_HFP_HANDOVER, Flags.FLAG_LEAUDIO_START_REQUEST_STATE_MUTEX_CHECK, Flags.FLAG_LEAUDIO_START_STREAM_RACE_FIX, Flags.FLAG_LEAUDIO_SYNCHRONIZE_START, Flags.FLAG_LEAUDIO_UNICAST_INACTIVATE_DEVICE_BASED_ON_CONTEXT, Flags.FLAG_LEAUDIO_USE_AUDIO_MODE_LISTENER, Flags.FLAG_LEAUDIO_VOLUME_CHANGE_ON_RINGTONE_FIX, Flags.FLAG_LOAD_DID_CONFIG_FROM_SYSPROPS, Flags.FLAG_MAP_LIMIT_NOTIFICATION, Flags.FLAG_MCP_ALLOW_PLAY_WITHOUT_ACTIVE_PLAYER, Flags.FLAG_METADATA_API_INACTIVE_AUDIO_DEVICE_UPON_CONNECTION, Flags.FLAG_MFI_HAS_UUID, Flags.FLAG_MSFT_ADDR_TRACKING_QUIRK, Flags.FLAG_NRPA_NON_CONNECTABLE_ADV, Flags.FLAG_OPP_FIX_MULTIPLE_NOTIFICATIONS_ISSUES, Flags.FLAG_OPP_IGNORE_CONTENT_OBSERVER_AFTER_SERVICE_STOP, Flags.FLAG_OPP_START_ACTIVITY_DIRECTLY_FROM_NOTIFICATION, Flags.FLAG_PAIRING_ON_UNKNOWN_TRANSPORT, Flags.FLAG_PHY_TO_NATIVE, Flags.FLAG_PRETEND_NETWORK_SERVICE, Flags.FLAG_PREVENT_HOGP_RECONNECT_WHEN_CONNECTED, Flags.FLAG_RANDOMIZE_DEVICE_LEVEL_MEDIA_IDS, Flags.FLAG_READ_MODEL_NUM_FIX, Flags.FLAG_REMOVE_ADDRESS_MAP_ON_UNBOND, Flags.FLAG_RESET_AFTER_COLLISION, Flags.FLAG_RESET_AG_STATE_ON_COLLISION, Flags.FLAG_RESET_PAIRING_ONLY_FOR_RELATED_SERVICE_DISCOVERY, Flags.FLAG_RESPECT_BLE_SCAN_SETTING, Flags.FLAG_RETRY_ESCO_WITH_ZERO_RETRANSMISSION_EFFORT, Flags.FLAG_RFCOMM_ALWAYS_USE_MITM, Flags.FLAG_RFCOMM_BYPASS_POST_TO_MAIN, Flags.FLAG_RNR_PRESENT_DURING_SERVICE_DISCOVERY, Flags.FLAG_RNR_RESET_STATE_AT_CANCEL, Flags.FLAG_RNR_STORE_DEVICE_TYPE, Flags.FLAG_RNR_VALIDATE_PAGE_SCAN_REPETITION_MODE, Flags.FLAG_RUN_BLE_AUDIO_TICKS_IN_WORKER_THREAD, Flags.FLAG_RUN_CLOCK_RECOVERY_IN_WORKER_THREAD, Flags.FLAG_SAVE_INITIAL_HID_CONNECTION_POLICY, Flags.FLAG_SCAN_MANAGER_REFACTOR, Flags.FLAG_SCAN_RECORD_MANUFACTURER_DATA_MERGE, Flags.FLAG_SEC_DONT_CLEAR_KEYS_ON_ENCRYPTION_ERR, Flags.FLAG_SEPARATE_SERVICE_AND_DEVICE_DISCOVERY, Flags.FLAG_SETTINGS_CAN_CONTROL_HAP_PRESET, Flags.FLAG_SINK_AUDIO_POLICY_HANDOVER, Flags.FLAG_SKIP_UNKNOWN_ROBUST_CACHING, Flags.FLAG_STACK_SDP_DETECT_NIL_PROPERTY_TYPE, Flags.FLAG_STACK_SDP_DISCONNECT_WHEN_CANCEL_IN_PENDING_STATE, Flags.FLAG_SUPPORT_EXCLUSIVE_MANAGER, Flags.FLAG_SUPPORT_METADATA_DEVICE_TYPES_APIS, Flags.FLAG_SUPPRESS_HID_REJECTION_BROADCAST, Flags.FLAG_SYNCHRONOUS_BTA_SEC, Flags.FLAG_SYSTEM_SERVER_MESSENGER, Flags.FLAG_TEMPORARY_PAIRING_DEVICE_PROPERTIES, Flags.FLAG_UNCACHE_PLAYER_WHEN_BROWSED_PLAYER_CHANGES, Flags.FLAG_UNIX_FILE_SOCKET_CREATION_FAILURE, Flags.FLAG_UPDATE_INQUIRY_RESULT_ON_FLAG_CHANGE, Flags.FLAG_USE_DSP_CODEC_WHEN_CONTROLLER_DOES_NOT_SUPPORT, Flags.FLAG_USE_ENTIRE_MESSAGE_HANDLE, Flags.FLAG_USE_LE_SHIM_CONNECTION_MAP_GUARD, Flags.FLAG_USE_LOCAL_OOB_EXTENDED_COMMAND, Flags.FLAG_VCP_MUTE_UNMUTE);
    }
}
