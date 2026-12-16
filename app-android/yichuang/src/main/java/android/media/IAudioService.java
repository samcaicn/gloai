package android.media;

import android.app.ActivityThread;
import android.bluetooth.BluetoothDevice;
import android.content.AttributionSource;
import android.hardware.camera2.params.TonemapCurve;
import android.media.IAudioDeviceVolumeDispatcher;
import android.media.IAudioFocusDispatcher;
import android.media.IAudioModeDispatcher;
import android.media.IAudioRoutesObserver;
import android.media.IAudioServerStateDispatcher;
import android.media.ICapturePresetDevicesRoleDispatcher;
import android.media.ICommunicationDeviceDispatcher;
import android.media.IDeviceVolumeBehaviorDispatcher;
import android.media.IDevicesForAttributesCallback;
import android.media.ILoudnessCodecUpdatesDispatcher;
import android.media.IMuteAwaitConnectionCallback;
import android.media.IPlaybackConfigDispatcher;
import android.media.IPreferredMixerAttributesDispatcher;
import android.media.IRecordingConfigDispatcher;
import android.media.IRingtonePlayer;
import android.media.ISpatializerCallback;
import android.media.ISpatializerHeadToSoundStagePoseCallback;
import android.media.ISpatializerHeadTrackerAvailableCallback;
import android.media.ISpatializerHeadTrackingModeCallback;
import android.media.ISpatializerOutputCallback;
import android.media.IStrategyNonDefaultDevicesDispatcher;
import android.media.IStrategyPreferredDevicesDispatcher;
import android.media.IStreamAliasingDispatcher;
import android.media.IVolumeController;
import android.media.PlayerBase;
import android.media.audiopolicy.AudioMixingRule;
import android.media.audiopolicy.IAudioPolicyCallback;
import android.media.projection.IMediaProjection;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.PermissionEnforcer;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.view.KeyEvent;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface IAudioService extends IInterface {
    int abandonAudioFocus(IAudioFocusDispatcher iAudioFocusDispatcher, String str, AudioAttributes audioAttributes, String str2) throws RemoteException;

    int abandonAudioFocusForTest(IAudioFocusDispatcher iAudioFocusDispatcher, String str, AudioAttributes audioAttributes, String str2) throws RemoteException;

    void addAssistantServicesUids(int[] iArr) throws RemoteException;

    void addLoudnessCodecInfo(int i, int i2, LoudnessCodecInfo loudnessCodecInfo) throws RemoteException;

    int addMixForPolicy(android.media.audiopolicy.AudioPolicyConfig audioPolicyConfig, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void addOnDevicesForAttributesChangedListener(AudioAttributes audioAttributes, IDevicesForAttributesCallback iDevicesForAttributesCallback) throws RemoteException;

    void addSpatializerCompatibleAudioDevice(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    void adjustStreamVolume(int i, int i2, int i3, String str) throws RemoteException;

    void adjustStreamVolumeForUid(int i, int i2, int i3, String str, int i4, int i5, UserHandle userHandle, int i6) throws RemoteException;

    void adjustStreamVolumeWithAttribution(int i, int i2, int i3, String str, String str2) throws RemoteException;

    void adjustSuggestedStreamVolume(int i, int i2, int i3) throws RemoteException;

    void adjustSuggestedStreamVolumeForUid(int i, int i2, int i3, String str, int i4, int i5, UserHandle userHandle, int i6) throws RemoteException;

    void adjustVolume(int i, int i2) throws RemoteException;

    void adjustVolumeGroupVolume(int i, int i2, int i3, String str) throws RemoteException;

    boolean areNavigationRepeatSoundEffectsEnabled() throws RemoteException;

    void cacheBinauralRecordParameters(String str) throws RemoteException;

    void cacheParameters(String str) throws RemoteException;

    boolean canBeSpatialized(AudioAttributes audioAttributes, AudioFormat audioFormat) throws RemoteException;

    void cancelMuteAwaitConnection(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    int clearFadeManagerConfigurationForFocusLoss() throws RemoteException;

    int clearPreferredDevicesForCapturePreset(int i) throws RemoteException;

    int clearPreferredMixerAttributes(AudioAttributes audioAttributes, int i) throws RemoteException;

    void disableSafeMediaVolume(String str) throws RemoteException;

    int dispatchFocusChange(AudioFocusInfo audioFocusInfo, int i, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    int dispatchFocusChangeWithFade(AudioFocusInfo audioFocusInfo, int i, IAudioPolicyCallback iAudioPolicyCallback, List<AudioFocusInfo> list, FadeManagerConfiguration fadeManagerConfiguration) throws RemoteException;

    boolean enterAudioFocusFreezeForTest(IBinder iBinder, int[] iArr) throws RemoteException;

    boolean exitAudioFocusFreezeForTest(IBinder iBinder) throws RemoteException;

    void forceComputeCsdOnAllDevices(boolean z) throws RemoteException;

    void forceRemoteSubmixFullVolume(boolean z, IBinder iBinder) throws RemoteException;

    void forceUseFrameworkMel(boolean z) throws RemoteException;

    void forceVolumeControlStream(int i, IBinder iBinder) throws RemoteException;

    int[] getActiveAssistantServiceUids() throws RemoteException;

    List<AudioPlaybackConfiguration> getActivePlaybackConfigurations() throws RemoteException;

    List<AudioRecordingConfiguration> getActiveRecordingConfigurations() throws RemoteException;

    int getActualHeadTrackingMode() throws RemoteException;

    long getAdditionalOutputDeviceDelay(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    int getAllowedCapturePolicy() throws RemoteException;

    int[] getAssistantServicesUids() throws RemoteException;

    List<android.media.audiopolicy.AudioProductStrategy> getAudioProductStrategies() throws RemoteException;

    List<android.media.audiopolicy.AudioVolumeGroup> getAudioVolumeGroups() throws RemoteException;

    int[] getAvailableCommunicationDeviceIds() throws RemoteException;

    int getBleCgVolume() throws RemoteException;

    int getBluetoothAudioDeviceCategory(String str) throws RemoteException;

    int getBluetoothAudioDeviceCategory_legacy(String str, boolean z) throws RemoteException;

    int getCommunicationDevice() throws RemoteException;

    float getCsd() throws RemoteException;

    int getCurrentAudioFocus() throws RemoteException;

    VolumeInfo getDefaultVolumeInfo() throws RemoteException;

    int getDesiredHeadTrackingMode() throws RemoteException;

    int getDeviceMaskForStream(int i) throws RemoteException;

    VolumeInfo getDeviceVolume(VolumeInfo volumeInfo, AudioDeviceAttributes audioDeviceAttributes, String str) throws RemoteException;

    int getDeviceVolumeBehavior(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    List<AudioDeviceAttributes> getDevicesForAttributes(AudioAttributes audioAttributes) throws RemoteException;

    List<AudioDeviceAttributes> getDevicesForAttributesUnprotected(AudioAttributes audioAttributes) throws RemoteException;

    int getEncodedSurroundMode(int i) throws RemoteException;

    FadeManagerConfiguration getFadeManagerConfigurationForFocusLoss() throws RemoteException;

    long getFadeOutDurationOnFocusLossMillis(AudioAttributes audioAttributes) throws RemoteException;

    List getFocusDuckedUidsForTest() throws RemoteException;

    long getFocusFadeOutDurationForTest() throws RemoteException;

    int getFocusRampTimeMs(int i, AudioAttributes audioAttributes) throws RemoteException;

    List<AudioFocusInfo> getFocusStack() throws RemoteException;

    long getFocusUnmuteDelayAfterFadeOutForTest() throws RemoteException;

    AudioHalVersionInfo getHalVersion() throws RemoteException;

    List getIndependentStreamTypes() throws RemoteException;

    int getLastAudibleStreamVolume(int i) throws RemoteException;

    int getLastAudibleVolumeForVolumeGroup(int i) throws RemoteException;

    int getLastHfpScoVolume() throws RemoteException;

    PersistableBundle getLoudnessParams(LoudnessCodecInfo loudnessCodecInfo) throws RemoteException;

    long getMaxAdditionalOutputDeviceDelay(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    int getMode() throws RemoteException;

    AudioDeviceAttributes getMutingExpectedDevice() throws RemoteException;

    List<AudioDeviceAttributes> getNonDefaultDevicesForStrategy(int i) throws RemoteException;

    float getOutputRs2UpperBound() throws RemoteException;

    String getParameters(String str) throws RemoteException;

    List<AudioDeviceAttributes> getPreferredDevicesForCapturePreset(int i) throws RemoteException;

    List<AudioDeviceAttributes> getPreferredDevicesForStrategy(int i) throws RemoteException;

    List<android.media.audiopolicy.AudioMix> getRegisteredPolicyMixes() throws RemoteException;

    List getReportedSurroundFormats() throws RemoteException;

    int getRingerModeExternal() throws RemoteException;

    int getRingerModeInternal() throws RemoteException;

    IRingtonePlayer getRingtonePlayer() throws RemoteException;

    List<AudioDeviceAttributes> getSpatializerCompatibleAudioDevices() throws RemoteException;

    int getSpatializerImmersiveAudioLevel() throws RemoteException;

    int getSpatializerOutput() throws RemoteException;

    void getSpatializerParameter(int i, byte[] bArr) throws RemoteException;

    int getStreamMaxVolume(int i) throws RemoteException;

    int getStreamMinVolume(int i) throws RemoteException;

    int getStreamTypeAlias(int i) throws RemoteException;

    int getStreamVolume(int i) throws RemoteException;

    int[] getSupportedHeadTrackingModes() throws RemoteException;

    int[] getSupportedSystemUsages() throws RemoteException;

    Map getSurroundFormats() throws RemoteException;

    int getUiSoundsStreamType() throws RemoteException;

    int getVibrateSetting(int i) throws RemoteException;

    IVolumeController getVolumeController() throws RemoteException;

    int getVolumeGroupMaxVolumeIndex(int i) throws RemoteException;

    int getVolumeGroupMinVolumeIndex(int i) throws RemoteException;

    int getVolumeGroupVolumeIndex(int i) throws RemoteException;

    void handleBluetoothA2dpActiveDeviceChange(BluetoothDevice bluetoothDevice, int i, int i2, boolean z, int i3) throws RemoteException;

    void handleBluetoothActiveDeviceChanged(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2, BluetoothProfileConnectionInfo bluetoothProfileConnectionInfo) throws RemoteException;

    void handleVolumeKey(KeyEvent keyEvent, boolean z, String str, String str2) throws RemoteException;

    boolean hasHapticChannels(Uri uri) throws RemoteException;

    boolean hasHeadTracker(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    boolean hasRegisteredDynamicPolicy() throws RemoteException;

    boolean isAudioServerRunning() throws RemoteException;

    boolean isBluetoothA2dpOn() throws RemoteException;

    boolean isBluetoothAudioDeviceCategoryFixed(String str) throws RemoteException;

    boolean isBluetoothLeCgOn() throws RemoteException;

    boolean isBluetoothScoOn() throws RemoteException;

    boolean isBluetoothVariableLatencyEnabled() throws RemoteException;

    boolean isCallScreeningModeSupported() throws RemoteException;

    boolean isCameraSoundForced() throws RemoteException;

    boolean isCsdAsAFeatureAvailable() throws RemoteException;

    boolean isCsdAsAFeatureEnabled() throws RemoteException;

    boolean isCsdEnabled() throws RemoteException;

    boolean isHdmiSystemAudioSupported() throws RemoteException;

    boolean isHeadTrackerAvailable() throws RemoteException;

    boolean isHeadTrackerEnabled(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    boolean isHomeSoundEffectEnabled() throws RemoteException;

    boolean isHotwordStreamSupported(boolean z) throws RemoteException;

    boolean isMasterMute() throws RemoteException;

    boolean isMicrophoneMuted() throws RemoteException;

    boolean isMusicActive(boolean z) throws RemoteException;

    boolean isPstnCallAudioInterceptable() throws RemoteException;

    boolean isSpatializerAvailable() throws RemoteException;

    boolean isSpatializerAvailableForDevice(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    boolean isSpatializerEnabled() throws RemoteException;

    boolean isSpeakerphoneOn() throws RemoteException;

    boolean isStreamAffectedByMute(int i) throws RemoteException;

    boolean isStreamAffectedByRingerMode(int i) throws RemoteException;

    boolean isStreamMutableByUi(int i) throws RemoteException;

    boolean isStreamMute(int i) throws RemoteException;

    boolean isSurroundFormatEnabled(int i) throws RemoteException;

    boolean isUltrasoundSupported() throws RemoteException;

    boolean isValidRingerMode(int i) throws RemoteException;

    boolean isVolumeControlUsingVolumeGroups() throws RemoteException;

    boolean isVolumeFixed() throws RemoteException;

    boolean isVolumeGroupMuted(int i) throws RemoteException;

    boolean loadSoundEffects() throws RemoteException;

    void lowerVolumeToRs1(String str) throws RemoteException;

    void muteAwaitConnection(int[] iArr, AudioDeviceAttributes audioDeviceAttributes, long j) throws RemoteException;

    void notifyVolumeControllerVisible(IVolumeController iVolumeController, boolean z) throws RemoteException;

    void oplusRegisterModeDispatcher(IAudioModeDispatcher iAudioModeDispatcher) throws RemoteException;

    void playSoundEffect(int i, int i2) throws RemoteException;

    void playSoundEffectVolume(int i, float f) throws RemoteException;

    void playerAttributes(int i, AudioAttributes audioAttributes) throws RemoteException;

    void playerEvent(int i, int i2, int i3) throws RemoteException;

    void playerHasOpPlayAudio(int i, boolean z) throws RemoteException;

    void playerSessionId(int i, int i2) throws RemoteException;

    void portEvent(int i, int i2, PersistableBundle persistableBundle) throws RemoteException;

    void recenterHeadTracker() throws RemoteException;

    void recorderEvent(int i, int i2) throws RemoteException;

    String registerAudioPolicy(android.media.audiopolicy.AudioPolicyConfig audioPolicyConfig, IAudioPolicyCallback iAudioPolicyCallback, boolean z, boolean z2, boolean z3, boolean z4, IMediaProjection iMediaProjection, AttributionSource attributionSource) throws RemoteException;

    void registerAudioServerStateDispatcher(IAudioServerStateDispatcher iAudioServerStateDispatcher) throws RemoteException;

    void registerCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher iCapturePresetDevicesRoleDispatcher) throws RemoteException;

    void registerCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher iCommunicationDeviceDispatcher) throws RemoteException;

    void registerDeviceVolumeBehaviorDispatcher(boolean z, IDeviceVolumeBehaviorDispatcher iDeviceVolumeBehaviorDispatcher) throws RemoteException;

    void registerDeviceVolumeDispatcherForAbsoluteVolume(boolean z, IAudioDeviceVolumeDispatcher iAudioDeviceVolumeDispatcher, String str, AudioDeviceAttributes audioDeviceAttributes, List<VolumeInfo> list, boolean z2, int i) throws RemoteException;

    void registerHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback iSpatializerHeadToSoundStagePoseCallback) throws RemoteException;

    void registerLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher iLoudnessCodecUpdatesDispatcher) throws RemoteException;

    void registerModeDispatcher(IAudioModeDispatcher iAudioModeDispatcher) throws RemoteException;

    void registerMuteAwaitConnectionDispatcher(IMuteAwaitConnectionCallback iMuteAwaitConnectionCallback, boolean z) throws RemoteException;

    void registerPlaybackCallback(IPlaybackConfigDispatcher iPlaybackConfigDispatcher) throws RemoteException;

    void registerPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher iPreferredMixerAttributesDispatcher) throws RemoteException;

    void registerRecordingCallback(IRecordingConfigDispatcher iRecordingConfigDispatcher) throws RemoteException;

    void registerSpatializerCallback(ISpatializerCallback iSpatializerCallback) throws RemoteException;

    void registerSpatializerHeadTrackerAvailableCallback(ISpatializerHeadTrackerAvailableCallback iSpatializerHeadTrackerAvailableCallback, boolean z) throws RemoteException;

    void registerSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback iSpatializerHeadTrackingModeCallback) throws RemoteException;

    void registerSpatializerOutputCallback(ISpatializerOutputCallback iSpatializerOutputCallback) throws RemoteException;

    void registerStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher iStrategyNonDefaultDevicesDispatcher) throws RemoteException;

    void registerStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher iStrategyPreferredDevicesDispatcher) throws RemoteException;

    void registerStreamAliasingDispatcher(IStreamAliasingDispatcher iStreamAliasingDispatcher, boolean z) throws RemoteException;

    void releasePlayer(int i) throws RemoteException;

    void releaseRecorder(int i) throws RemoteException;

    void reloadAudioSettings() throws RemoteException;

    void removeAssistantServicesUids(int[] iArr) throws RemoteException;

    int removeDeviceAsNonDefaultForStrategy(int i, AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    void removeLoudnessCodecInfo(int i, LoudnessCodecInfo loudnessCodecInfo) throws RemoteException;

    int removeMixForPolicy(android.media.audiopolicy.AudioPolicyConfig audioPolicyConfig, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void removeOnDevicesForAttributesChangedListener(IDevicesForAttributesCallback iDevicesForAttributesCallback) throws RemoteException;

    int removePreferredDevicesForStrategy(int i) throws RemoteException;

    void removeSpatializerCompatibleAudioDevice(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    int removeUidDeviceAffinity(IAudioPolicyCallback iAudioPolicyCallback, int i) throws RemoteException;

    int removeUserIdDeviceAffinity(IAudioPolicyCallback iAudioPolicyCallback, int i) throws RemoteException;

    int requestAudioFocus(AudioAttributes audioAttributes, int i, IBinder iBinder, IAudioFocusDispatcher iAudioFocusDispatcher, String str, String str2, String str3, int i2, IAudioPolicyCallback iAudioPolicyCallback, int i3) throws RemoteException;

    int requestAudioFocusForTest(AudioAttributes audioAttributes, int i, IBinder iBinder, IAudioFocusDispatcher iAudioFocusDispatcher, String str, String str2, int i2, int i3, int i4) throws RemoteException;

    int rescaleCgVolumeIndexToHfpVolumeIndex(int i) throws RemoteException;

    boolean sendFocusLoss(AudioFocusInfo audioFocusInfo, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void setA2dpSuspended(boolean z) throws RemoteException;

    void setActiveAssistantServiceUids(int[] iArr) throws RemoteException;

    boolean setAdditionalOutputDeviceDelay(AudioDeviceAttributes audioDeviceAttributes, long j) throws RemoteException;

    int setAllowedCapturePolicy(int i) throws RemoteException;

    void setBluetoothA2dpOn(boolean z) throws RemoteException;

    boolean setBluetoothAudioDeviceCategory(String str, int i) throws RemoteException;

    void setBluetoothAudioDeviceCategory_legacy(String str, boolean z, int i) throws RemoteException;

    void setBluetoothScoOn(boolean z) throws RemoteException;

    void setBluetoothVariableLatencyEnabled(boolean z) throws RemoteException;

    boolean setCommunicationDevice(IBinder iBinder, int i) throws RemoteException;

    void setCsd(float f) throws RemoteException;

    void setCsdAsAFeatureEnabled(boolean z) throws RemoteException;

    void setDesiredHeadTrackingMode(int i) throws RemoteException;

    int setDeviceAsNonDefaultForStrategy(int i, AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    void setDeviceVolume(VolumeInfo volumeInfo, AudioDeviceAttributes audioDeviceAttributes, String str) throws RemoteException;

    void setDeviceVolumeBehavior(AudioDeviceAttributes audioDeviceAttributes, int i, String str) throws RemoteException;

    boolean setEncodedSurroundMode(int i) throws RemoteException;

    int setFadeManagerConfigurationForFocusLoss(FadeManagerConfiguration fadeManagerConfiguration) throws RemoteException;

    int setFocusPropertiesForPolicy(int i, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void setFocusRequestResultFromExtPolicy(AudioFocusInfo audioFocusInfo, int i, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    int setHdmiSystemAudioSupported(boolean z) throws RemoteException;

    void setHeadTrackerEnabled(boolean z, AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    void setHomeSoundEffectEnabled(boolean z) throws RemoteException;

    void setIPDeviceConnectionState(AudioDeviceAttributes audioDeviceAttributes, int i, String str, IBinder iBinder, boolean z) throws RemoteException;

    void setLeAudioSuspended(boolean z) throws RemoteException;

    void setMasterMute(boolean z, int i, String str, int i2, String str2) throws RemoteException;

    void setMicrophoneMute(boolean z, String str, int i, String str2) throws RemoteException;

    void setMicrophoneMuteFromSwitch(boolean z) throws RemoteException;

    void setMode(int i, IBinder iBinder, String str) throws RemoteException;

    void setMultiAudioFocusEnabled(boolean z) throws RemoteException;

    void setNavigationRepeatSoundEffectsEnabled(boolean z) throws RemoteException;

    void setNotifAliasRingForTest(boolean z) throws RemoteException;

    void setOutputRs2UpperBound(float f) throws RemoteException;

    void setParameters(String str) throws RemoteException;

    int setPreferredDevicesForCapturePreset(int i, List<AudioDeviceAttributes> list) throws RemoteException;

    int setPreferredDevicesForStrategy(int i, List<AudioDeviceAttributes> list) throws RemoteException;

    int setPreferredMixerAttributes(AudioAttributes audioAttributes, int i, AudioMixerAttributes audioMixerAttributes) throws RemoteException;

    void setRingerModeExternal(int i, String str) throws RemoteException;

    void setRingerModeInternal(int i, String str) throws RemoteException;

    void setRingtonePlayer(IRingtonePlayer iRingtonePlayer) throws RemoteException;

    void setRttEnabled(boolean z) throws RemoteException;

    void setSpatializerEnabled(boolean z) throws RemoteException;

    void setSpatializerGlobalTransform(float[] fArr) throws RemoteException;

    void setSpatializerParameter(int i, byte[] bArr) throws RemoteException;

    void setSpeakerphoneOn(IBinder iBinder, boolean z) throws RemoteException;

    void setStreamVolume(int i, int i2, int i3, String str) throws RemoteException;

    void setStreamVolumeForUid(int i, int i2, int i3, String str, int i4, int i5, UserHandle userHandle, int i6) throws RemoteException;

    boolean setStreamVolumePermission() throws RemoteException;

    void setStreamVolumeWithAttribution(int i, int i2, int i3, String str, String str2) throws RemoteException;

    void setSupportedSystemUsages(int[] iArr) throws RemoteException;

    boolean setSurroundFormatEnabled(int i, boolean z) throws RemoteException;

    void setTestDeviceConnectionState(AudioDeviceAttributes audioDeviceAttributes, boolean z) throws RemoteException;

    int setUidDeviceAffinity(IAudioPolicyCallback iAudioPolicyCallback, int i, int[] iArr, String[] strArr) throws RemoteException;

    int setUserIdDeviceAffinity(IAudioPolicyCallback iAudioPolicyCallback, int i, int[] iArr, String[] strArr) throws RemoteException;

    void setVibrateSetting(int i, int i2) throws RemoteException;

    void setVolumeController(IVolumeController iVolumeController) throws RemoteException;

    void setVolumeGroupVolumeIndex(int i, int i2, int i3, String str, String str2) throws RemoteException;

    void setVolumePolicy(VolumePolicy volumePolicy) throws RemoteException;

    void setWiredDeviceConnectionState(AudioDeviceAttributes audioDeviceAttributes, int i, String str) throws RemoteException;

    boolean shouldNotificationSoundPlay(AudioAttributes audioAttributes) throws RemoteException;

    boolean shouldVibrate(int i) throws RemoteException;

    void startBluetoothSco(IBinder iBinder, int i) throws RemoteException;

    void startBluetoothScoVirtualCall(IBinder iBinder) throws RemoteException;

    void startLoudnessCodecUpdates(int i) throws RemoteException;

    AudioRoutesInfo startWatchingRoutes(IAudioRoutesObserver iAudioRoutesObserver) throws RemoteException;

    void stopBluetoothSco(IBinder iBinder) throws RemoteException;

    void stopLoudnessCodecUpdates(int i) throws RemoteException;

    boolean supportsBluetoothVariableLatency() throws RemoteException;

    int trackPlayer(PlayerBase.PlayerIdCard playerIdCard) throws RemoteException;

    int trackRecorder(IBinder iBinder) throws RemoteException;

    void unloadSoundEffects() throws RemoteException;

    void unregisterAudioFocusClient(String str) throws RemoteException;

    void unregisterAudioPolicy(IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void unregisterAudioPolicyAsync(IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void unregisterAudioServerStateDispatcher(IAudioServerStateDispatcher iAudioServerStateDispatcher) throws RemoteException;

    void unregisterCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher iCapturePresetDevicesRoleDispatcher) throws RemoteException;

    void unregisterCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher iCommunicationDeviceDispatcher) throws RemoteException;

    void unregisterHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback iSpatializerHeadToSoundStagePoseCallback) throws RemoteException;

    void unregisterLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher iLoudnessCodecUpdatesDispatcher) throws RemoteException;

    void unregisterModeDispatcher(IAudioModeDispatcher iAudioModeDispatcher) throws RemoteException;

    void unregisterPlaybackCallback(IPlaybackConfigDispatcher iPlaybackConfigDispatcher) throws RemoteException;

    void unregisterPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher iPreferredMixerAttributesDispatcher) throws RemoteException;

    void unregisterRecordingCallback(IRecordingConfigDispatcher iRecordingConfigDispatcher) throws RemoteException;

    void unregisterSpatializerCallback(ISpatializerCallback iSpatializerCallback) throws RemoteException;

    void unregisterSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback iSpatializerHeadTrackingModeCallback) throws RemoteException;

    void unregisterSpatializerOutputCallback(ISpatializerOutputCallback iSpatializerOutputCallback) throws RemoteException;

    void unregisterStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher iStrategyNonDefaultDevicesDispatcher) throws RemoteException;

    void unregisterStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher iStrategyPreferredDevicesDispatcher) throws RemoteException;

    int updateMixingRulesForPolicy(android.media.audiopolicy.AudioMix[] audioMixArr, AudioMixingRule[] audioMixingRuleArr, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static class Default implements IAudioService {
        @Override // android.media.IAudioService
        public int trackPlayer(PlayerBase.PlayerIdCard pic) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void playerAttributes(int piid, AudioAttributes attr) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void playerEvent(int piid, int event, int eventId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void releasePlayer(int piid) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int trackRecorder(IBinder recorder) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void recorderEvent(int riid, int event) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void releaseRecorder(int riid) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void playerSessionId(int piid, int sessionId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void portEvent(int portId, int event, PersistableBundle extras) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustStreamVolume(int streamType, int direction, int flags, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustStreamVolumeWithAttribution(int streamType, int direction, int flags, String callingPackage, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setStreamVolume(int streamType, int index, int flags, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setStreamVolumeWithAttribution(int streamType, int index, int flags, String callingPackage, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setDeviceVolume(VolumeInfo vi, AudioDeviceAttributes ada, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public VolumeInfo getDeviceVolume(VolumeInfo vi, AudioDeviceAttributes ada, String callingPackage) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void handleVolumeKey(KeyEvent event, boolean isOnTv, String callingPackage, String caller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isStreamMute(int streamType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void forceRemoteSubmixFullVolume(boolean startForcing, IBinder cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isMasterMute() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setMasterMute(boolean mute, int flags, String callingPackage, int userId, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getStreamVolume(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getBleCgVolume() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getLastHfpScoVolume() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int rescaleCgVolumeIndexToHfpVolumeIndex(int index) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getStreamMinVolume(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getStreamMaxVolume(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List<android.media.audiopolicy.AudioVolumeGroup> getAudioVolumeGroups() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void setVolumeGroupVolumeIndex(int groupId, int index, int flags, String callingPackage, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getVolumeGroupVolumeIndex(int groupId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getVolumeGroupMaxVolumeIndex(int groupId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getVolumeGroupMinVolumeIndex(int groupId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getLastAudibleVolumeForVolumeGroup(int groupId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isVolumeGroupMuted(int groupId) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void adjustVolumeGroupVolume(int groupId, int direction, int flags, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getLastAudibleStreamVolume(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setSupportedSystemUsages(int[] systemUsages) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int[] getSupportedSystemUsages() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public List<android.media.audiopolicy.AudioProductStrategy> getAudioProductStrategies() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean isMicrophoneMuted() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isUltrasoundSupported() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isHotwordStreamSupported(boolean lookbackAudio) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setMicrophoneMute(boolean on, String callingPackage, int userId, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setMicrophoneMuteFromSwitch(boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setRingerModeExternal(int ringerMode, String caller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setRingerModeInternal(int ringerMode, String caller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getRingerModeExternal() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getRingerModeInternal() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isValidRingerMode(int ringerMode) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setVibrateSetting(int vibrateType, int vibrateSetting) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getVibrateSetting(int vibrateType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean shouldVibrate(int vibrateType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setMode(int mode, IBinder cb, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getMode() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void playSoundEffect(int effectType, int userId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void playSoundEffectVolume(int effectType, float volume) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean loadSoundEffects() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void unloadSoundEffects() throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void reloadAudioSettings() throws RemoteException {
        }

        @Override // android.media.IAudioService
        public Map getSurroundFormats() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public List getReportedSurroundFormats() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean setSurroundFormatEnabled(int audioFormat, boolean enabled) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isSurroundFormatEnabled(int audioFormat) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean setEncodedSurroundMode(int mode) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int getEncodedSurroundMode(int targetSdkVersion) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setSpeakerphoneOn(IBinder cb, boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isSpeakerphoneOn() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setBluetoothScoOn(boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setA2dpSuspended(boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setLeAudioSuspended(boolean enable) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothScoOn() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothLeCgOn() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setBluetoothA2dpOn(boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothA2dpOn() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int requestAudioFocus(AudioAttributes aa, int durationHint, IBinder cb, IAudioFocusDispatcher fd, String clientId, String callingPackageName, String attributionTag, int flags, IAudioPolicyCallback pcb, int sdk) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int abandonAudioFocus(IAudioFocusDispatcher fd, String clientId, AudioAttributes aa, String callingPackageName) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void unregisterAudioFocusClient(String clientId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getCurrentAudioFocus() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void startBluetoothSco(IBinder cb, int targetSdkVersion) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void startBluetoothScoVirtualCall(IBinder cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void stopBluetoothSco(IBinder cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void forceVolumeControlStream(int streamType, IBinder cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setRingtonePlayer(IRingtonePlayer player) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public IRingtonePlayer getRingtonePlayer() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int getUiSoundsStreamType() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List getIndependentStreamTypes() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int getStreamTypeAlias(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isVolumeControlUsingVolumeGroups() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerStreamAliasingDispatcher(IStreamAliasingDispatcher isad, boolean register) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setNotifAliasRingForTest(boolean alias) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setWiredDeviceConnectionState(AudioDeviceAttributes aa, int state, String caller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setIPDeviceConnectionState(AudioDeviceAttributes aa, int state, String caller, IBinder cb, boolean suppressNoisyIntent) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void handleBluetoothA2dpActiveDeviceChange(BluetoothDevice device, int state, int profile, boolean suppressNoisyIntent, int a2dpVolume) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public AudioRoutesInfo startWatchingRoutes(IAudioRoutesObserver observer) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean isCameraSoundForced() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setVolumeController(IVolumeController controller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public IVolumeController getVolumeController() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void notifyVolumeControllerVisible(IVolumeController controller, boolean visible) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isStreamAffectedByRingerMode(int streamType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isStreamAffectedByMute(int streamType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isStreamMutableByUi(int streamType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void disableSafeMediaVolume(String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void lowerVolumeToRs1(String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public float getOutputRs2UpperBound() throws RemoteException {
            return TonemapCurve.LEVEL_BLACK;
        }

        @Override // android.media.IAudioService
        public void setOutputRs2UpperBound(float rs2Value) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public float getCsd() throws RemoteException {
            return TonemapCurve.LEVEL_BLACK;
        }

        @Override // android.media.IAudioService
        public void setCsd(float csd) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void forceUseFrameworkMel(boolean useFrameworkMel) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void forceComputeCsdOnAllDevices(boolean computeCsdOnAllDevices) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isCsdEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isCsdAsAFeatureAvailable() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isCsdAsAFeatureEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setCsdAsAFeatureEnabled(boolean csdToggleValue) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setBluetoothAudioDeviceCategory_legacy(String address, boolean isBle, int deviceCategory) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getBluetoothAudioDeviceCategory_legacy(String address, boolean isBle) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean setBluetoothAudioDeviceCategory(String address, int deviceCategory) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int getBluetoothAudioDeviceCategory(String address) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothAudioDeviceCategoryFixed(String address) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int setHdmiSystemAudioSupported(boolean on) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isHdmiSystemAudioSupported() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public String registerAudioPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb, boolean hasFocusListener, boolean isFocusPolicy, boolean isTestFocusPolicy, boolean isVolumeController, IMediaProjection projection, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void unregisterAudioPolicyAsync(IAudioPolicyCallback pcb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<android.media.audiopolicy.AudioMix> getRegisteredPolicyMixes() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void unregisterAudioPolicy(IAudioPolicyCallback pcb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int addMixForPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removeMixForPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int updateMixingRulesForPolicy(android.media.audiopolicy.AudioMix[] mixesToUpdate, AudioMixingRule[] updatedMixingRules, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int setFocusPropertiesForPolicy(int duckingBehavior, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setVolumePolicy(VolumePolicy policy) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean hasRegisteredDynamicPolicy() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerRecordingCallback(IRecordingConfigDispatcher rcdb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterRecordingCallback(IRecordingConfigDispatcher rcdb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<AudioRecordingConfiguration> getActiveRecordingConfigurations() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void registerPlaybackCallback(IPlaybackConfigDispatcher pcdb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterPlaybackCallback(IPlaybackConfigDispatcher pcdb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<AudioPlaybackConfiguration> getActivePlaybackConfigurations() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int getFocusRampTimeMs(int focusGain, AudioAttributes attr) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int dispatchFocusChange(AudioFocusInfo afi, int focusChange, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int dispatchFocusChangeWithFade(AudioFocusInfo afi, int focusChange, IAudioPolicyCallback pcb, List<AudioFocusInfo> otherActiveAfis, FadeManagerConfiguration transientFadeMgrConfig) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void playerHasOpPlayAudio(int piid, boolean hasOpPlayAudio) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void handleBluetoothActiveDeviceChanged(BluetoothDevice newDevice, BluetoothDevice previousDevice, BluetoothProfileConnectionInfo info) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setFocusRequestResultFromExtPolicy(AudioFocusInfo afi, int requestResult, IAudioPolicyCallback pcb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerAudioServerStateDispatcher(IAudioServerStateDispatcher asd) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterAudioServerStateDispatcher(IAudioServerStateDispatcher asd) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isAudioServerRunning() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int setUidDeviceAffinity(IAudioPolicyCallback pcb, int uid, int[] deviceTypes, String[] deviceAddresses) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removeUidDeviceAffinity(IAudioPolicyCallback pcb, int uid) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int setUserIdDeviceAffinity(IAudioPolicyCallback pcb, int userId, int[] deviceTypes, String[] deviceAddresses) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removeUserIdDeviceAffinity(IAudioPolicyCallback pcb, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean hasHapticChannels(Uri uri) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isCallScreeningModeSupported() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int setPreferredDevicesForStrategy(int strategy, List<AudioDeviceAttributes> devices) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removePreferredDevicesForStrategy(int strategy) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getPreferredDevicesForStrategy(int strategy) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int setDeviceAsNonDefaultForStrategy(int strategy, AudioDeviceAttributes device) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removeDeviceAsNonDefaultForStrategy(int strategy, AudioDeviceAttributes device) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getNonDefaultDevicesForStrategy(int strategy) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getDevicesForAttributes(AudioAttributes attributes) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getDevicesForAttributesUnprotected(AudioAttributes attributes) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void addOnDevicesForAttributesChangedListener(AudioAttributes attributes, IDevicesForAttributesCallback callback) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void removeOnDevicesForAttributesChangedListener(IDevicesForAttributesCallback callback) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int setAllowedCapturePolicy(int capturePolicy) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getAllowedCapturePolicy() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void registerStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setRttEnabled(boolean rttEnabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setDeviceVolumeBehavior(AudioDeviceAttributes device, int deviceVolumeBehavior, String pkgName) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getDeviceVolumeBehavior(AudioDeviceAttributes device) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setParameters(String keyValuePairs) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public String getParameters(String keyValuePairs) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean setStreamVolumePermission() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void cacheBinauralRecordParameters(String kvpairs) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void oplusRegisterModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setMultiAudioFocusEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void cacheParameters(String keyValuePairs) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int setPreferredDevicesForCapturePreset(int capturePreset, List<AudioDeviceAttributes> devices) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int clearPreferredDevicesForCapturePreset(int capturePreset) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getPreferredDevicesForCapturePreset(int capturePreset) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void registerCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustSuggestedStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustVolume(int direction, int flags) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustSuggestedStreamVolume(int direction, int suggestedStreamType, int flags) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isMusicActive(boolean remotely) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int getDeviceMaskForStream(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int[] getAvailableCommunicationDeviceIds() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean setCommunicationDevice(IBinder cb, int portId) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int getCommunicationDevice() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void registerCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean areNavigationRepeatSoundEffectsEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setNavigationRepeatSoundEffectsEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isHomeSoundEffectEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setHomeSoundEffectEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean setAdditionalOutputDeviceDelay(AudioDeviceAttributes device, long delayMillis) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public long getAdditionalOutputDeviceDelay(AudioDeviceAttributes device) throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public long getMaxAdditionalOutputDeviceDelay(AudioDeviceAttributes device) throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public int requestAudioFocusForTest(AudioAttributes aa, int durationHint, IBinder cb, IAudioFocusDispatcher fd, String clientId, String callingPackageName, int flags, int uid, int sdk) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int abandonAudioFocusForTest(IAudioFocusDispatcher fd, String clientId, AudioAttributes aa, String callingPackageName) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public long getFadeOutDurationOnFocusLossMillis(AudioAttributes aa) throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public List getFocusDuckedUidsForTest() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public long getFocusFadeOutDurationForTest() throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public long getFocusUnmuteDelayAfterFadeOutForTest() throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public boolean enterAudioFocusFreezeForTest(IBinder cb, int[] uids) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean exitAudioFocusFreezeForTest(IBinder cb) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getSpatializerImmersiveAudioLevel() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isSpatializerEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isSpatializerAvailable() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isSpatializerAvailableForDevice(AudioDeviceAttributes device) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean hasHeadTracker(AudioDeviceAttributes device) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setHeadTrackerEnabled(boolean enabled, AudioDeviceAttributes device) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isHeadTrackerEnabled(AudioDeviceAttributes device) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isHeadTrackerAvailable() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerSpatializerHeadTrackerAvailableCallback(ISpatializerHeadTrackerAvailableCallback cb, boolean register) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setSpatializerEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean canBeSpatialized(AudioAttributes aa, AudioFormat af) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerSpatializerCallback(ISpatializerCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterSpatializerCallback(ISpatializerCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getSpatializerCompatibleAudioDevices() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void addSpatializerCompatibleAudioDevice(AudioDeviceAttributes ada) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void removeSpatializerCompatibleAudioDevice(AudioDeviceAttributes ada) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setDesiredHeadTrackingMode(int mode) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getDesiredHeadTrackingMode() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int[] getSupportedHeadTrackingModes() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int getActualHeadTrackingMode() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setSpatializerGlobalTransform(float[] transform) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void recenterHeadTracker() throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setSpatializerParameter(int key, byte[] value) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void getSpatializerParameter(int key, byte[] value) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getSpatializerOutput() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void registerSpatializerOutputCallback(ISpatializerOutputCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterSpatializerOutputCallback(ISpatializerOutputCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isVolumeFixed() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public VolumeInfo getDefaultVolumeInfo() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean isPstnCallAudioInterceptable() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void muteAwaitConnection(int[] usagesToMute, AudioDeviceAttributes dev, long timeOutMs) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void cancelMuteAwaitConnection(AudioDeviceAttributes dev) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public AudioDeviceAttributes getMutingExpectedDevice() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void registerMuteAwaitConnectionDispatcher(IMuteAwaitConnectionCallback cb, boolean register) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setTestDeviceConnectionState(AudioDeviceAttributes device, boolean connected) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerDeviceVolumeBehaviorDispatcher(boolean register, IDeviceVolumeBehaviorDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<AudioFocusInfo> getFocusStack() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean sendFocusLoss(AudioFocusInfo focusLoser, IAudioPolicyCallback apcb) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void addAssistantServicesUids(int[] assistantUID) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void removeAssistantServicesUids(int[] assistantUID) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setActiveAssistantServiceUids(int[] activeUids) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int[] getAssistantServicesUids() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int[] getActiveAssistantServiceUids() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void registerDeviceVolumeDispatcherForAbsoluteVolume(boolean register, IAudioDeviceVolumeDispatcher cb, String packageName, AudioDeviceAttributes device, List<VolumeInfo> volumes, boolean handlesvolumeAdjustment, int volumeBehavior) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public AudioHalVersionInfo getHalVersion() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int setPreferredMixerAttributes(AudioAttributes aa, int portId, AudioMixerAttributes mixerAttributes) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int clearPreferredMixerAttributes(AudioAttributes aa, int portId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void registerPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean supportsBluetoothVariableLatency() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setBluetoothVariableLatencyEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothVariableLatencyEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void startLoudnessCodecUpdates(int sessionId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void stopLoudnessCodecUpdates(int sessionId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void addLoudnessCodecInfo(int sessionId, int mediaCodecHash, LoudnessCodecInfo codecInfo) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void removeLoudnessCodecInfo(int sessionId, LoudnessCodecInfo codecInfo) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public PersistableBundle getLoudnessParams(LoudnessCodecInfo codecInfo) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int setFadeManagerConfigurationForFocusLoss(FadeManagerConfiguration fmcForFocusLoss) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int clearFadeManagerConfigurationForFocusLoss() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public FadeManagerConfiguration getFadeManagerConfigurationForFocusLoss() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean shouldNotificationSoundPlay(AudioAttributes aa) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class Stub extends Binder implements IAudioService {
        public static final String DESCRIPTOR = "android.media.IAudioService";
        static final int TRANSACTION_abandonAudioFocus = 75;
        static final int TRANSACTION_abandonAudioFocusForTest = 202;
        static final int TRANSACTION_addAssistantServicesUids = 253;
        static final int TRANSACTION_addLoudnessCodecInfo = 271;
        static final int TRANSACTION_addMixForPolicy = 124;
        static final int TRANSACTION_addOnDevicesForAttributesChangedListener = 159;
        static final int TRANSACTION_addSpatializerCompatibleAudioDevice = 229;
        static final int TRANSACTION_adjustStreamVolume = 10;
        static final int TRANSACTION_adjustStreamVolumeForUid = 182;
        static final int TRANSACTION_adjustStreamVolumeWithAttribution = 11;
        static final int TRANSACTION_adjustSuggestedStreamVolume = 186;
        static final int TRANSACTION_adjustSuggestedStreamVolumeForUid = 183;
        static final int TRANSACTION_adjustVolume = 185;
        static final int TRANSACTION_adjustVolumeGroupVolume = 34;
        static final int TRANSACTION_areNavigationRepeatSoundEffectsEnabled = 194;
        static final int TRANSACTION_cacheBinauralRecordParameters = 173;
        static final int TRANSACTION_cacheParameters = 176;
        static final int TRANSACTION_canBeSpatialized = 221;
        static final int TRANSACTION_cancelMuteAwaitConnection = 246;
        static final int TRANSACTION_clearFadeManagerConfigurationForFocusLoss = 275;
        static final int TRANSACTION_clearPreferredDevicesForCapturePreset = 178;
        static final int TRANSACTION_clearPreferredMixerAttributes = 261;
        static final int TRANSACTION_disableSafeMediaVolume = 101;
        static final int TRANSACTION_dispatchFocusChange = 137;
        static final int TRANSACTION_dispatchFocusChangeWithFade = 138;
        static final int TRANSACTION_enterAudioFocusFreezeForTest = 207;
        static final int TRANSACTION_exitAudioFocusFreezeForTest = 208;
        static final int TRANSACTION_forceComputeCsdOnAllDevices = 108;
        static final int TRANSACTION_forceRemoteSubmixFullVolume = 18;
        static final int TRANSACTION_forceUseFrameworkMel = 107;
        static final int TRANSACTION_forceVolumeControlStream = 81;
        static final int TRANSACTION_getActiveAssistantServiceUids = 257;
        static final int TRANSACTION_getActivePlaybackConfigurations = 135;
        static final int TRANSACTION_getActiveRecordingConfigurations = 132;
        static final int TRANSACTION_getActualHeadTrackingMode = 234;
        static final int TRANSACTION_getAdditionalOutputDeviceDelay = 199;
        static final int TRANSACTION_getAllowedCapturePolicy = 162;
        static final int TRANSACTION_getAssistantServicesUids = 256;
        static final int TRANSACTION_getAudioProductStrategies = 38;
        static final int TRANSACTION_getAudioVolumeGroups = 27;
        static final int TRANSACTION_getAvailableCommunicationDeviceIds = 189;
        static final int TRANSACTION_getBleCgVolume = 22;
        static final int TRANSACTION_getBluetoothAudioDeviceCategory = 116;
        static final int TRANSACTION_getBluetoothAudioDeviceCategory_legacy = 114;
        static final int TRANSACTION_getCommunicationDevice = 191;
        static final int TRANSACTION_getCsd = 105;
        static final int TRANSACTION_getCurrentAudioFocus = 77;
        static final int TRANSACTION_getDefaultVolumeInfo = 243;
        static final int TRANSACTION_getDesiredHeadTrackingMode = 232;
        static final int TRANSACTION_getDeviceMaskForStream = 188;
        static final int TRANSACTION_getDeviceVolume = 15;
        static final int TRANSACTION_getDeviceVolumeBehavior = 169;
        static final int TRANSACTION_getDevicesForAttributes = 157;
        static final int TRANSACTION_getDevicesForAttributesUnprotected = 158;
        static final int TRANSACTION_getEncodedSurroundMode = 64;
        static final int TRANSACTION_getFadeManagerConfigurationForFocusLoss = 276;
        static final int TRANSACTION_getFadeOutDurationOnFocusLossMillis = 203;
        static final int TRANSACTION_getFocusDuckedUidsForTest = 204;
        static final int TRANSACTION_getFocusFadeOutDurationForTest = 205;
        static final int TRANSACTION_getFocusRampTimeMs = 136;
        static final int TRANSACTION_getFocusStack = 251;
        static final int TRANSACTION_getFocusUnmuteDelayAfterFadeOutForTest = 206;
        static final int TRANSACTION_getHalVersion = 259;
        static final int TRANSACTION_getIndependentStreamTypes = 85;
        static final int TRANSACTION_getLastAudibleStreamVolume = 35;
        static final int TRANSACTION_getLastAudibleVolumeForVolumeGroup = 32;
        static final int TRANSACTION_getLastHfpScoVolume = 23;
        static final int TRANSACTION_getLoudnessParams = 273;
        static final int TRANSACTION_getMaxAdditionalOutputDeviceDelay = 200;
        static final int TRANSACTION_getMode = 53;
        static final int TRANSACTION_getMutingExpectedDevice = 247;
        static final int TRANSACTION_getNonDefaultDevicesForStrategy = 156;
        static final int TRANSACTION_getOutputRs2UpperBound = 103;
        static final int TRANSACTION_getParameters = 171;
        static final int TRANSACTION_getPreferredDevicesForCapturePreset = 179;
        static final int TRANSACTION_getPreferredDevicesForStrategy = 153;
        static final int TRANSACTION_getRegisteredPolicyMixes = 122;
        static final int TRANSACTION_getReportedSurroundFormats = 60;
        static final int TRANSACTION_getRingerModeExternal = 46;
        static final int TRANSACTION_getRingerModeInternal = 47;
        static final int TRANSACTION_getRingtonePlayer = 83;
        static final int TRANSACTION_getSpatializerCompatibleAudioDevices = 228;
        static final int TRANSACTION_getSpatializerImmersiveAudioLevel = 211;
        static final int TRANSACTION_getSpatializerOutput = 239;
        static final int TRANSACTION_getSpatializerParameter = 238;
        static final int TRANSACTION_getStreamMaxVolume = 26;
        static final int TRANSACTION_getStreamMinVolume = 25;
        static final int TRANSACTION_getStreamTypeAlias = 86;
        static final int TRANSACTION_getStreamVolume = 21;
        static final int TRANSACTION_getSupportedHeadTrackingModes = 233;
        static final int TRANSACTION_getSupportedSystemUsages = 37;
        static final int TRANSACTION_getSurroundFormats = 59;
        static final int TRANSACTION_getUiSoundsStreamType = 84;
        static final int TRANSACTION_getVibrateSetting = 50;
        static final int TRANSACTION_getVolumeController = 96;
        static final int TRANSACTION_getVolumeGroupMaxVolumeIndex = 30;
        static final int TRANSACTION_getVolumeGroupMinVolumeIndex = 31;
        static final int TRANSACTION_getVolumeGroupVolumeIndex = 29;
        static final int TRANSACTION_handleBluetoothA2dpActiveDeviceChange = 92;
        static final int TRANSACTION_handleBluetoothActiveDeviceChanged = 140;
        static final int TRANSACTION_handleVolumeKey = 16;
        static final int TRANSACTION_hasHapticChannels = 149;
        static final int TRANSACTION_hasHeadTracker = 215;
        static final int TRANSACTION_hasRegisteredDynamicPolicy = 129;
        static final int TRANSACTION_isAudioServerRunning = 144;
        static final int TRANSACTION_isBluetoothA2dpOn = 73;
        static final int TRANSACTION_isBluetoothAudioDeviceCategoryFixed = 117;
        static final int TRANSACTION_isBluetoothLeCgOn = 71;
        static final int TRANSACTION_isBluetoothScoOn = 70;
        static final int TRANSACTION_isBluetoothVariableLatencyEnabled = 266;
        static final int TRANSACTION_isCallScreeningModeSupported = 150;
        static final int TRANSACTION_isCameraSoundForced = 94;
        static final int TRANSACTION_isCsdAsAFeatureAvailable = 110;
        static final int TRANSACTION_isCsdAsAFeatureEnabled = 111;
        static final int TRANSACTION_isCsdEnabled = 109;
        static final int TRANSACTION_isHdmiSystemAudioSupported = 119;
        static final int TRANSACTION_isHeadTrackerAvailable = 218;
        static final int TRANSACTION_isHeadTrackerEnabled = 217;
        static final int TRANSACTION_isHomeSoundEffectEnabled = 196;
        static final int TRANSACTION_isHotwordStreamSupported = 41;
        static final int TRANSACTION_isMasterMute = 19;
        static final int TRANSACTION_isMicrophoneMuted = 39;
        static final int TRANSACTION_isMusicActive = 187;
        static final int TRANSACTION_isPstnCallAudioInterceptable = 244;
        static final int TRANSACTION_isSpatializerAvailable = 213;
        static final int TRANSACTION_isSpatializerAvailableForDevice = 214;
        static final int TRANSACTION_isSpatializerEnabled = 212;
        static final int TRANSACTION_isSpeakerphoneOn = 66;
        static final int TRANSACTION_isStreamAffectedByMute = 99;
        static final int TRANSACTION_isStreamAffectedByRingerMode = 98;
        static final int TRANSACTION_isStreamMutableByUi = 100;
        static final int TRANSACTION_isStreamMute = 17;
        static final int TRANSACTION_isSurroundFormatEnabled = 62;
        static final int TRANSACTION_isUltrasoundSupported = 40;
        static final int TRANSACTION_isValidRingerMode = 48;
        static final int TRANSACTION_isVolumeControlUsingVolumeGroups = 87;
        static final int TRANSACTION_isVolumeFixed = 242;
        static final int TRANSACTION_isVolumeGroupMuted = 33;
        static final int TRANSACTION_loadSoundEffects = 56;
        static final int TRANSACTION_lowerVolumeToRs1 = 102;
        static final int TRANSACTION_muteAwaitConnection = 245;
        static final int TRANSACTION_notifyVolumeControllerVisible = 97;
        static final int TRANSACTION_oplusRegisterModeDispatcher = 174;
        static final int TRANSACTION_playSoundEffect = 54;
        static final int TRANSACTION_playSoundEffectVolume = 55;
        static final int TRANSACTION_playerAttributes = 2;
        static final int TRANSACTION_playerEvent = 3;
        static final int TRANSACTION_playerHasOpPlayAudio = 139;
        static final int TRANSACTION_playerSessionId = 8;
        static final int TRANSACTION_portEvent = 9;
        static final int TRANSACTION_recenterHeadTracker = 236;
        static final int TRANSACTION_recorderEvent = 6;
        static final int TRANSACTION_registerAudioPolicy = 120;
        static final int TRANSACTION_registerAudioServerStateDispatcher = 142;
        static final int TRANSACTION_registerCapturePresetDevicesRoleDispatcher = 180;
        static final int TRANSACTION_registerCommunicationDeviceDispatcher = 192;
        static final int TRANSACTION_registerDeviceVolumeBehaviorDispatcher = 250;
        static final int TRANSACTION_registerDeviceVolumeDispatcherForAbsoluteVolume = 258;
        static final int TRANSACTION_registerHeadToSoundstagePoseCallback = 226;
        static final int TRANSACTION_registerLoudnessCodecUpdatesDispatcher = 267;
        static final int TRANSACTION_registerModeDispatcher = 209;
        static final int TRANSACTION_registerMuteAwaitConnectionDispatcher = 248;
        static final int TRANSACTION_registerPlaybackCallback = 133;
        static final int TRANSACTION_registerPreferredMixerAttributesDispatcher = 262;
        static final int TRANSACTION_registerRecordingCallback = 130;
        static final int TRANSACTION_registerSpatializerCallback = 222;
        static final int TRANSACTION_registerSpatializerHeadTrackerAvailableCallback = 219;
        static final int TRANSACTION_registerSpatializerHeadTrackingCallback = 224;
        static final int TRANSACTION_registerSpatializerOutputCallback = 240;
        static final int TRANSACTION_registerStrategyNonDefaultDevicesDispatcher = 165;
        static final int TRANSACTION_registerStrategyPreferredDevicesDispatcher = 163;
        static final int TRANSACTION_registerStreamAliasingDispatcher = 88;
        static final int TRANSACTION_releasePlayer = 4;
        static final int TRANSACTION_releaseRecorder = 7;
        static final int TRANSACTION_reloadAudioSettings = 58;
        static final int TRANSACTION_removeAssistantServicesUids = 254;
        static final int TRANSACTION_removeDeviceAsNonDefaultForStrategy = 155;
        static final int TRANSACTION_removeLoudnessCodecInfo = 272;
        static final int TRANSACTION_removeMixForPolicy = 125;
        static final int TRANSACTION_removeOnDevicesForAttributesChangedListener = 160;
        static final int TRANSACTION_removePreferredDevicesForStrategy = 152;
        static final int TRANSACTION_removeSpatializerCompatibleAudioDevice = 230;
        static final int TRANSACTION_removeUidDeviceAffinity = 146;
        static final int TRANSACTION_removeUserIdDeviceAffinity = 148;
        static final int TRANSACTION_requestAudioFocus = 74;
        static final int TRANSACTION_requestAudioFocusForTest = 201;
        static final int TRANSACTION_rescaleCgVolumeIndexToHfpVolumeIndex = 24;
        static final int TRANSACTION_sendFocusLoss = 252;
        static final int TRANSACTION_setA2dpSuspended = 68;
        static final int TRANSACTION_setActiveAssistantServiceUids = 255;
        static final int TRANSACTION_setAdditionalOutputDeviceDelay = 198;
        static final int TRANSACTION_setAllowedCapturePolicy = 161;
        static final int TRANSACTION_setBluetoothA2dpOn = 72;
        static final int TRANSACTION_setBluetoothAudioDeviceCategory = 115;
        static final int TRANSACTION_setBluetoothAudioDeviceCategory_legacy = 113;
        static final int TRANSACTION_setBluetoothScoOn = 67;
        static final int TRANSACTION_setBluetoothVariableLatencyEnabled = 265;
        static final int TRANSACTION_setCommunicationDevice = 190;
        static final int TRANSACTION_setCsd = 106;
        static final int TRANSACTION_setCsdAsAFeatureEnabled = 112;
        static final int TRANSACTION_setDesiredHeadTrackingMode = 231;
        static final int TRANSACTION_setDeviceAsNonDefaultForStrategy = 154;
        static final int TRANSACTION_setDeviceVolume = 14;
        static final int TRANSACTION_setDeviceVolumeBehavior = 168;
        static final int TRANSACTION_setEncodedSurroundMode = 63;
        static final int TRANSACTION_setFadeManagerConfigurationForFocusLoss = 274;
        static final int TRANSACTION_setFocusPropertiesForPolicy = 127;
        static final int TRANSACTION_setFocusRequestResultFromExtPolicy = 141;
        static final int TRANSACTION_setHdmiSystemAudioSupported = 118;
        static final int TRANSACTION_setHeadTrackerEnabled = 216;
        static final int TRANSACTION_setHomeSoundEffectEnabled = 197;
        static final int TRANSACTION_setIPDeviceConnectionState = 91;
        static final int TRANSACTION_setLeAudioSuspended = 69;
        static final int TRANSACTION_setMasterMute = 20;
        static final int TRANSACTION_setMicrophoneMute = 42;
        static final int TRANSACTION_setMicrophoneMuteFromSwitch = 43;
        static final int TRANSACTION_setMode = 52;
        static final int TRANSACTION_setMultiAudioFocusEnabled = 175;
        static final int TRANSACTION_setNavigationRepeatSoundEffectsEnabled = 195;
        static final int TRANSACTION_setNotifAliasRingForTest = 89;
        static final int TRANSACTION_setOutputRs2UpperBound = 104;
        static final int TRANSACTION_setParameters = 170;
        static final int TRANSACTION_setPreferredDevicesForCapturePreset = 177;
        static final int TRANSACTION_setPreferredDevicesForStrategy = 151;
        static final int TRANSACTION_setPreferredMixerAttributes = 260;
        static final int TRANSACTION_setRingerModeExternal = 44;
        static final int TRANSACTION_setRingerModeInternal = 45;
        static final int TRANSACTION_setRingtonePlayer = 82;
        static final int TRANSACTION_setRttEnabled = 167;
        static final int TRANSACTION_setSpatializerEnabled = 220;
        static final int TRANSACTION_setSpatializerGlobalTransform = 235;
        static final int TRANSACTION_setSpatializerParameter = 237;
        static final int TRANSACTION_setSpeakerphoneOn = 65;
        static final int TRANSACTION_setStreamVolume = 12;
        static final int TRANSACTION_setStreamVolumeForUid = 184;
        static final int TRANSACTION_setStreamVolumePermission = 172;
        static final int TRANSACTION_setStreamVolumeWithAttribution = 13;
        static final int TRANSACTION_setSupportedSystemUsages = 36;
        static final int TRANSACTION_setSurroundFormatEnabled = 61;
        static final int TRANSACTION_setTestDeviceConnectionState = 249;
        static final int TRANSACTION_setUidDeviceAffinity = 145;
        static final int TRANSACTION_setUserIdDeviceAffinity = 147;
        static final int TRANSACTION_setVibrateSetting = 49;
        static final int TRANSACTION_setVolumeController = 95;
        static final int TRANSACTION_setVolumeGroupVolumeIndex = 28;
        static final int TRANSACTION_setVolumePolicy = 128;
        static final int TRANSACTION_setWiredDeviceConnectionState = 90;
        static final int TRANSACTION_shouldNotificationSoundPlay = 277;
        static final int TRANSACTION_shouldVibrate = 51;
        static final int TRANSACTION_startBluetoothSco = 78;
        static final int TRANSACTION_startBluetoothScoVirtualCall = 79;
        static final int TRANSACTION_startLoudnessCodecUpdates = 269;
        static final int TRANSACTION_startWatchingRoutes = 93;
        static final int TRANSACTION_stopBluetoothSco = 80;
        static final int TRANSACTION_stopLoudnessCodecUpdates = 270;
        static final int TRANSACTION_supportsBluetoothVariableLatency = 264;
        static final int TRANSACTION_trackPlayer = 1;
        static final int TRANSACTION_trackRecorder = 5;
        static final int TRANSACTION_unloadSoundEffects = 57;
        static final int TRANSACTION_unregisterAudioFocusClient = 76;
        static final int TRANSACTION_unregisterAudioPolicy = 123;
        static final int TRANSACTION_unregisterAudioPolicyAsync = 121;
        static final int TRANSACTION_unregisterAudioServerStateDispatcher = 143;
        static final int TRANSACTION_unregisterCapturePresetDevicesRoleDispatcher = 181;
        static final int TRANSACTION_unregisterCommunicationDeviceDispatcher = 193;
        static final int TRANSACTION_unregisterHeadToSoundstagePoseCallback = 227;
        static final int TRANSACTION_unregisterLoudnessCodecUpdatesDispatcher = 268;
        static final int TRANSACTION_unregisterModeDispatcher = 210;
        static final int TRANSACTION_unregisterPlaybackCallback = 134;
        static final int TRANSACTION_unregisterPreferredMixerAttributesDispatcher = 263;
        static final int TRANSACTION_unregisterRecordingCallback = 131;
        static final int TRANSACTION_unregisterSpatializerCallback = 223;
        static final int TRANSACTION_unregisterSpatializerHeadTrackingCallback = 225;
        static final int TRANSACTION_unregisterSpatializerOutputCallback = 241;
        static final int TRANSACTION_unregisterStrategyNonDefaultDevicesDispatcher = 166;
        static final int TRANSACTION_unregisterStrategyPreferredDevicesDispatcher = 164;
        static final int TRANSACTION_updateMixingRulesForPolicy = 126;
        private final PermissionEnforcer mEnforcer;
        static final String[] PERMISSIONS_setDeviceVolume = {"android.permission.MODIFY_AUDIO_ROUTING", "android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED"};
        static final String[] PERMISSIONS_getDeviceVolume = {"android.permission.MODIFY_AUDIO_ROUTING", "android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED"};
        static final String[] PERMISSIONS_getAudioVolumeGroups = {"android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", "android.permission.MODIFY_AUDIO_ROUTING"};
        static final String[] PERMISSIONS_setVolumeGroupVolumeIndex = {"android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", "android.permission.MODIFY_AUDIO_ROUTING"};
        static final String[] PERMISSIONS_getVolumeGroupVolumeIndex = {"android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", "android.permission.MODIFY_AUDIO_ROUTING"};
        static final String[] PERMISSIONS_getVolumeGroupMaxVolumeIndex = {"android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", "android.permission.MODIFY_AUDIO_ROUTING"};
        static final String[] PERMISSIONS_getVolumeGroupMinVolumeIndex = {"android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", "android.permission.MODIFY_AUDIO_ROUTING"};
        static final String[] PERMISSIONS_setDeviceVolumeBehavior = {"android.permission.MODIFY_AUDIO_ROUTING", "android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED"};
        static final String[] PERMISSIONS_getDeviceVolumeBehavior = {"android.permission.MODIFY_AUDIO_ROUTING", "android.permission.QUERY_AUDIO_STATE", "android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED"};

        public Stub(PermissionEnforcer enforcer) {
            attachInterface(this, DESCRIPTOR);
            if (enforcer == null) {
                throw new IllegalArgumentException("enforcer cannot be null");
            }
            this.mEnforcer = enforcer;
        }

        @Deprecated
        public Stub() {
            this(PermissionEnforcer.fromContext(ActivityThread.currentActivityThread().getSystemContext()));
        }

        public static IAudioService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IAudioService)) {
                return (IAudioService) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "trackPlayer";
                case 2:
                    return "playerAttributes";
                case 3:
                    return "playerEvent";
                case 4:
                    return "releasePlayer";
                case 5:
                    return "trackRecorder";
                case 6:
                    return "recorderEvent";
                case 7:
                    return "releaseRecorder";
                case 8:
                    return "playerSessionId";
                case 9:
                    return "portEvent";
                case 10:
                    return "adjustStreamVolume";
                case 11:
                    return "adjustStreamVolumeWithAttribution";
                case 12:
                    return "setStreamVolume";
                case 13:
                    return "setStreamVolumeWithAttribution";
                case 14:
                    return "setDeviceVolume";
                case 15:
                    return "getDeviceVolume";
                case 16:
                    return "handleVolumeKey";
                case 17:
                    return "isStreamMute";
                case 18:
                    return "forceRemoteSubmixFullVolume";
                case 19:
                    return "isMasterMute";
                case 20:
                    return "setMasterMute";
                case 21:
                    return AudioManager.VOLUME_CACHING_API;
                case 22:
                    return "getBleCgVolume";
                case 23:
                    return "getLastHfpScoVolume";
                case 24:
                    return "rescaleCgVolumeIndexToHfpVolumeIndex";
                case 25:
                    return AudioManager.VOLUME_MIN_CACHING_API;
                case 26:
                    return AudioManager.VOLUME_MAX_CACHING_API;
                case 27:
                    return "getAudioVolumeGroups";
                case 28:
                    return "setVolumeGroupVolumeIndex";
                case 29:
                    return "getVolumeGroupVolumeIndex";
                case 30:
                    return "getVolumeGroupMaxVolumeIndex";
                case 31:
                    return "getVolumeGroupMinVolumeIndex";
                case 32:
                    return "getLastAudibleVolumeForVolumeGroup";
                case 33:
                    return "isVolumeGroupMuted";
                case 34:
                    return "adjustVolumeGroupVolume";
                case 35:
                    return "getLastAudibleStreamVolume";
                case 36:
                    return "setSupportedSystemUsages";
                case 37:
                    return "getSupportedSystemUsages";
                case 38:
                    return "getAudioProductStrategies";
                case 39:
                    return "isMicrophoneMuted";
                case 40:
                    return "isUltrasoundSupported";
                case 41:
                    return "isHotwordStreamSupported";
                case 42:
                    return "setMicrophoneMute";
                case 43:
                    return "setMicrophoneMuteFromSwitch";
                case 44:
                    return "setRingerModeExternal";
                case 45:
                    return "setRingerModeInternal";
                case 46:
                    return "getRingerModeExternal";
                case 47:
                    return "getRingerModeInternal";
                case 48:
                    return "isValidRingerMode";
                case 49:
                    return "setVibrateSetting";
                case 50:
                    return "getVibrateSetting";
                case 51:
                    return "shouldVibrate";
                case 52:
                    return "setMode";
                case 53:
                    return "getMode";
                case 54:
                    return "playSoundEffect";
                case 55:
                    return "playSoundEffectVolume";
                case 56:
                    return "loadSoundEffects";
                case 57:
                    return "unloadSoundEffects";
                case 58:
                    return "reloadAudioSettings";
                case 59:
                    return "getSurroundFormats";
                case 60:
                    return "getReportedSurroundFormats";
                case 61:
                    return "setSurroundFormatEnabled";
                case 62:
                    return "isSurroundFormatEnabled";
                case 63:
                    return "setEncodedSurroundMode";
                case 64:
                    return "getEncodedSurroundMode";
                case 65:
                    return "setSpeakerphoneOn";
                case 66:
                    return "isSpeakerphoneOn";
                case 67:
                    return "setBluetoothScoOn";
                case 68:
                    return "setA2dpSuspended";
                case 69:
                    return "setLeAudioSuspended";
                case 70:
                    return "isBluetoothScoOn";
                case 71:
                    return "isBluetoothLeCgOn";
                case 72:
                    return "setBluetoothA2dpOn";
                case 73:
                    return "isBluetoothA2dpOn";
                case 74:
                    return "requestAudioFocus";
                case 75:
                    return "abandonAudioFocus";
                case 76:
                    return "unregisterAudioFocusClient";
                case 77:
                    return "getCurrentAudioFocus";
                case 78:
                    return "startBluetoothSco";
                case 79:
                    return "startBluetoothScoVirtualCall";
                case 80:
                    return "stopBluetoothSco";
                case 81:
                    return "forceVolumeControlStream";
                case 82:
                    return "setRingtonePlayer";
                case 83:
                    return "getRingtonePlayer";
                case 84:
                    return "getUiSoundsStreamType";
                case 85:
                    return "getIndependentStreamTypes";
                case 86:
                    return "getStreamTypeAlias";
                case 87:
                    return "isVolumeControlUsingVolumeGroups";
                case 88:
                    return "registerStreamAliasingDispatcher";
                case 89:
                    return "setNotifAliasRingForTest";
                case 90:
                    return "setWiredDeviceConnectionState";
                case 91:
                    return "setIPDeviceConnectionState";
                case 92:
                    return "handleBluetoothA2dpActiveDeviceChange";
                case 93:
                    return "startWatchingRoutes";
                case 94:
                    return "isCameraSoundForced";
                case 95:
                    return "setVolumeController";
                case 96:
                    return "getVolumeController";
                case 97:
                    return "notifyVolumeControllerVisible";
                case 98:
                    return "isStreamAffectedByRingerMode";
                case 99:
                    return "isStreamAffectedByMute";
                case 100:
                    return "isStreamMutableByUi";
                case 101:
                    return "disableSafeMediaVolume";
                case 102:
                    return "lowerVolumeToRs1";
                case 103:
                    return "getOutputRs2UpperBound";
                case 104:
                    return "setOutputRs2UpperBound";
                case 105:
                    return "getCsd";
                case 106:
                    return "setCsd";
                case 107:
                    return "forceUseFrameworkMel";
                case 108:
                    return "forceComputeCsdOnAllDevices";
                case 109:
                    return "isCsdEnabled";
                case 110:
                    return "isCsdAsAFeatureAvailable";
                case 111:
                    return "isCsdAsAFeatureEnabled";
                case 112:
                    return "setCsdAsAFeatureEnabled";
                case 113:
                    return "setBluetoothAudioDeviceCategory_legacy";
                case 114:
                    return "getBluetoothAudioDeviceCategory_legacy";
                case 115:
                    return "setBluetoothAudioDeviceCategory";
                case 116:
                    return "getBluetoothAudioDeviceCategory";
                case 117:
                    return "isBluetoothAudioDeviceCategoryFixed";
                case 118:
                    return "setHdmiSystemAudioSupported";
                case 119:
                    return "isHdmiSystemAudioSupported";
                case 120:
                    return "registerAudioPolicy";
                case 121:
                    return "unregisterAudioPolicyAsync";
                case 122:
                    return "getRegisteredPolicyMixes";
                case 123:
                    return "unregisterAudioPolicy";
                case 124:
                    return "addMixForPolicy";
                case 125:
                    return "removeMixForPolicy";
                case 126:
                    return "updateMixingRulesForPolicy";
                case 127:
                    return "setFocusPropertiesForPolicy";
                case 128:
                    return "setVolumePolicy";
                case 129:
                    return "hasRegisteredDynamicPolicy";
                case 130:
                    return "registerRecordingCallback";
                case 131:
                    return "unregisterRecordingCallback";
                case 132:
                    return "getActiveRecordingConfigurations";
                case 133:
                    return "registerPlaybackCallback";
                case 134:
                    return "unregisterPlaybackCallback";
                case 135:
                    return "getActivePlaybackConfigurations";
                case 136:
                    return "getFocusRampTimeMs";
                case 137:
                    return "dispatchFocusChange";
                case 138:
                    return "dispatchFocusChangeWithFade";
                case 139:
                    return "playerHasOpPlayAudio";
                case 140:
                    return "handleBluetoothActiveDeviceChanged";
                case 141:
                    return "setFocusRequestResultFromExtPolicy";
                case 142:
                    return "registerAudioServerStateDispatcher";
                case 143:
                    return "unregisterAudioServerStateDispatcher";
                case 144:
                    return "isAudioServerRunning";
                case 145:
                    return "setUidDeviceAffinity";
                case 146:
                    return "removeUidDeviceAffinity";
                case 147:
                    return "setUserIdDeviceAffinity";
                case 148:
                    return "removeUserIdDeviceAffinity";
                case 149:
                    return "hasHapticChannels";
                case 150:
                    return "isCallScreeningModeSupported";
                case 151:
                    return "setPreferredDevicesForStrategy";
                case 152:
                    return "removePreferredDevicesForStrategy";
                case 153:
                    return "getPreferredDevicesForStrategy";
                case 154:
                    return "setDeviceAsNonDefaultForStrategy";
                case 155:
                    return "removeDeviceAsNonDefaultForStrategy";
                case 156:
                    return "getNonDefaultDevicesForStrategy";
                case 157:
                    return "getDevicesForAttributes";
                case 158:
                    return "getDevicesForAttributesUnprotected";
                case 159:
                    return "addOnDevicesForAttributesChangedListener";
                case 160:
                    return "removeOnDevicesForAttributesChangedListener";
                case 161:
                    return "setAllowedCapturePolicy";
                case 162:
                    return "getAllowedCapturePolicy";
                case 163:
                    return "registerStrategyPreferredDevicesDispatcher";
                case 164:
                    return "unregisterStrategyPreferredDevicesDispatcher";
                case 165:
                    return "registerStrategyNonDefaultDevicesDispatcher";
                case 166:
                    return "unregisterStrategyNonDefaultDevicesDispatcher";
                case 167:
                    return "setRttEnabled";
                case 168:
                    return "setDeviceVolumeBehavior";
                case 169:
                    return "getDeviceVolumeBehavior";
                case 170:
                    return "setParameters";
                case 171:
                    return "getParameters";
                case 172:
                    return "setStreamVolumePermission";
                case 173:
                    return "cacheBinauralRecordParameters";
                case 174:
                    return "oplusRegisterModeDispatcher";
                case 175:
                    return "setMultiAudioFocusEnabled";
                case 176:
                    return "cacheParameters";
                case 177:
                    return "setPreferredDevicesForCapturePreset";
                case 178:
                    return "clearPreferredDevicesForCapturePreset";
                case 179:
                    return "getPreferredDevicesForCapturePreset";
                case 180:
                    return "registerCapturePresetDevicesRoleDispatcher";
                case 181:
                    return "unregisterCapturePresetDevicesRoleDispatcher";
                case 182:
                    return "adjustStreamVolumeForUid";
                case 183:
                    return "adjustSuggestedStreamVolumeForUid";
                case 184:
                    return "setStreamVolumeForUid";
                case 185:
                    return "adjustVolume";
                case 186:
                    return "adjustSuggestedStreamVolume";
                case 187:
                    return "isMusicActive";
                case 188:
                    return "getDeviceMaskForStream";
                case 189:
                    return "getAvailableCommunicationDeviceIds";
                case 190:
                    return "setCommunicationDevice";
                case 191:
                    return "getCommunicationDevice";
                case 192:
                    return "registerCommunicationDeviceDispatcher";
                case 193:
                    return "unregisterCommunicationDeviceDispatcher";
                case 194:
                    return "areNavigationRepeatSoundEffectsEnabled";
                case 195:
                    return "setNavigationRepeatSoundEffectsEnabled";
                case 196:
                    return "isHomeSoundEffectEnabled";
                case 197:
                    return "setHomeSoundEffectEnabled";
                case 198:
                    return "setAdditionalOutputDeviceDelay";
                case 199:
                    return "getAdditionalOutputDeviceDelay";
                case 200:
                    return "getMaxAdditionalOutputDeviceDelay";
                case 201:
                    return "requestAudioFocusForTest";
                case 202:
                    return "abandonAudioFocusForTest";
                case 203:
                    return "getFadeOutDurationOnFocusLossMillis";
                case 204:
                    return "getFocusDuckedUidsForTest";
                case 205:
                    return "getFocusFadeOutDurationForTest";
                case TRANSACTION_getFocusUnmuteDelayAfterFadeOutForTest /* 206 */:
                    return "getFocusUnmuteDelayAfterFadeOutForTest";
                case 207:
                    return "enterAudioFocusFreezeForTest";
                case 208:
                    return "exitAudioFocusFreezeForTest";
                case 209:
                    return "registerModeDispatcher";
                case 210:
                    return "unregisterModeDispatcher";
                case 211:
                    return "getSpatializerImmersiveAudioLevel";
                case TRANSACTION_isSpatializerEnabled /* 212 */:
                    return "isSpatializerEnabled";
                case TRANSACTION_isSpatializerAvailable /* 213 */:
                    return "isSpatializerAvailable";
                case TRANSACTION_isSpatializerAvailableForDevice /* 214 */:
                    return "isSpatializerAvailableForDevice";
                case TRANSACTION_hasHeadTracker /* 215 */:
                    return "hasHeadTracker";
                case TRANSACTION_setHeadTrackerEnabled /* 216 */:
                    return "setHeadTrackerEnabled";
                case TRANSACTION_isHeadTrackerEnabled /* 217 */:
                    return "isHeadTrackerEnabled";
                case TRANSACTION_isHeadTrackerAvailable /* 218 */:
                    return "isHeadTrackerAvailable";
                case TRANSACTION_registerSpatializerHeadTrackerAvailableCallback /* 219 */:
                    return "registerSpatializerHeadTrackerAvailableCallback";
                case TRANSACTION_setSpatializerEnabled /* 220 */:
                    return "setSpatializerEnabled";
                case TRANSACTION_canBeSpatialized /* 221 */:
                    return "canBeSpatialized";
                case TRANSACTION_registerSpatializerCallback /* 222 */:
                    return "registerSpatializerCallback";
                case TRANSACTION_unregisterSpatializerCallback /* 223 */:
                    return "unregisterSpatializerCallback";
                case 224:
                    return "registerSpatializerHeadTrackingCallback";
                case TRANSACTION_unregisterSpatializerHeadTrackingCallback /* 225 */:
                    return "unregisterSpatializerHeadTrackingCallback";
                case 226:
                    return "registerHeadToSoundstagePoseCallback";
                case TRANSACTION_unregisterHeadToSoundstagePoseCallback /* 227 */:
                    return "unregisterHeadToSoundstagePoseCallback";
                case 228:
                    return "getSpatializerCompatibleAudioDevices";
                case 229:
                    return "addSpatializerCompatibleAudioDevice";
                case TRANSACTION_removeSpatializerCompatibleAudioDevice /* 230 */:
                    return "removeSpatializerCompatibleAudioDevice";
                case TRANSACTION_setDesiredHeadTrackingMode /* 231 */:
                    return "setDesiredHeadTrackingMode";
                case TRANSACTION_getDesiredHeadTrackingMode /* 232 */:
                    return "getDesiredHeadTrackingMode";
                case 233:
                    return "getSupportedHeadTrackingModes";
                case TRANSACTION_getActualHeadTrackingMode /* 234 */:
                    return "getActualHeadTrackingMode";
                case TRANSACTION_setSpatializerGlobalTransform /* 235 */:
                    return "setSpatializerGlobalTransform";
                case TRANSACTION_recenterHeadTracker /* 236 */:
                    return "recenterHeadTracker";
                case TRANSACTION_setSpatializerParameter /* 237 */:
                    return "setSpatializerParameter";
                case TRANSACTION_getSpatializerParameter /* 238 */:
                    return "getSpatializerParameter";
                case 239:
                    return "getSpatializerOutput";
                case 240:
                    return "registerSpatializerOutputCallback";
                case 241:
                    return "unregisterSpatializerOutputCallback";
                case 242:
                    return "isVolumeFixed";
                case 243:
                    return "getDefaultVolumeInfo";
                case 244:
                    return "isPstnCallAudioInterceptable";
                case 245:
                    return "muteAwaitConnection";
                case 246:
                    return "cancelMuteAwaitConnection";
                case 247:
                    return "getMutingExpectedDevice";
                case 248:
                    return "registerMuteAwaitConnectionDispatcher";
                case 249:
                    return "setTestDeviceConnectionState";
                case 250:
                    return "registerDeviceVolumeBehaviorDispatcher";
                case 251:
                    return "getFocusStack";
                case 252:
                    return "sendFocusLoss";
                case 253:
                    return "addAssistantServicesUids";
                case 254:
                    return "removeAssistantServicesUids";
                case 255:
                    return "setActiveAssistantServiceUids";
                case 256:
                    return "getAssistantServicesUids";
                case 257:
                    return "getActiveAssistantServiceUids";
                case 258:
                    return "registerDeviceVolumeDispatcherForAbsoluteVolume";
                case 259:
                    return "getHalVersion";
                case 260:
                    return "setPreferredMixerAttributes";
                case 261:
                    return "clearPreferredMixerAttributes";
                case TRANSACTION_registerPreferredMixerAttributesDispatcher /* 262 */:
                    return "registerPreferredMixerAttributesDispatcher";
                case 263:
                    return "unregisterPreferredMixerAttributesDispatcher";
                case TRANSACTION_supportsBluetoothVariableLatency /* 264 */:
                    return "supportsBluetoothVariableLatency";
                case TRANSACTION_setBluetoothVariableLatencyEnabled /* 265 */:
                    return "setBluetoothVariableLatencyEnabled";
                case TRANSACTION_isBluetoothVariableLatencyEnabled /* 266 */:
                    return "isBluetoothVariableLatencyEnabled";
                case TRANSACTION_registerLoudnessCodecUpdatesDispatcher /* 267 */:
                    return "registerLoudnessCodecUpdatesDispatcher";
                case TRANSACTION_unregisterLoudnessCodecUpdatesDispatcher /* 268 */:
                    return "unregisterLoudnessCodecUpdatesDispatcher";
                case TRANSACTION_startLoudnessCodecUpdates /* 269 */:
                    return "startLoudnessCodecUpdates";
                case TRANSACTION_stopLoudnessCodecUpdates /* 270 */:
                    return "stopLoudnessCodecUpdates";
                case TRANSACTION_addLoudnessCodecInfo /* 271 */:
                    return "addLoudnessCodecInfo";
                case TRANSACTION_removeLoudnessCodecInfo /* 272 */:
                    return "removeLoudnessCodecInfo";
                case TRANSACTION_getLoudnessParams /* 273 */:
                    return "getLoudnessParams";
                case TRANSACTION_setFadeManagerConfigurationForFocusLoss /* 274 */:
                    return "setFadeManagerConfigurationForFocusLoss";
                case TRANSACTION_clearFadeManagerConfigurationForFocusLoss /* 275 */:
                    return "clearFadeManagerConfigurationForFocusLoss";
                case TRANSACTION_getFadeManagerConfigurationForFocusLoss /* 276 */:
                    return "getFadeManagerConfigurationForFocusLoss";
                case TRANSACTION_shouldNotificationSoundPlay /* 277 */:
                    return "shouldNotificationSoundPlay";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    PlayerBase.PlayerIdCard _arg0 = (PlayerBase.PlayerIdCard) data.readTypedObject(PlayerBase.PlayerIdCard.CREATOR);
                    data.enforceNoDataAvail();
                    int _result = trackPlayer(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    AudioAttributes _arg1 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    playerAttributes(_arg02, _arg1);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg12 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    playerEvent(_arg03, _arg12, _arg2);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    releasePlayer(_arg04);
                    return true;
                case 5:
                    IBinder _arg05 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int _result2 = trackRecorder(_arg05);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    recorderEvent(_arg06, _arg13);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    releaseRecorder(_arg07);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    playerSessionId(_arg08, _arg14);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    int _arg15 = data.readInt();
                    PersistableBundle _arg22 = (PersistableBundle) data.readTypedObject(PersistableBundle.CREATOR);
                    data.enforceNoDataAvail();
                    portEvent(_arg09, _arg15, _arg22);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    int _arg16 = data.readInt();
                    int _arg23 = data.readInt();
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    adjustStreamVolume(_arg010, _arg16, _arg23, _arg3);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    int _arg17 = data.readInt();
                    int _arg24 = data.readInt();
                    String _arg32 = data.readString();
                    String _arg4 = data.readString();
                    data.enforceNoDataAvail();
                    adjustStreamVolumeWithAttribution(_arg011, _arg17, _arg24, _arg32, _arg4);
                    reply.writeNoException();
                    return true;
                case 12:
                    int _arg012 = data.readInt();
                    int _arg18 = data.readInt();
                    int _arg25 = data.readInt();
                    String _arg33 = data.readString();
                    data.enforceNoDataAvail();
                    setStreamVolume(_arg012, _arg18, _arg25, _arg33);
                    reply.writeNoException();
                    return true;
                case 13:
                    int _arg013 = data.readInt();
                    int _arg19 = data.readInt();
                    int _arg26 = data.readInt();
                    String _arg34 = data.readString();
                    String _arg42 = data.readString();
                    data.enforceNoDataAvail();
                    setStreamVolumeWithAttribution(_arg013, _arg19, _arg26, _arg34, _arg42);
                    reply.writeNoException();
                    return true;
                case 14:
                    VolumeInfo _arg014 = (VolumeInfo) data.readTypedObject(VolumeInfo.CREATOR);
                    AudioDeviceAttributes _arg110 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    String _arg27 = data.readString();
                    data.enforceNoDataAvail();
                    setDeviceVolume(_arg014, _arg110, _arg27);
                    reply.writeNoException();
                    return true;
                case 15:
                    VolumeInfo _arg015 = (VolumeInfo) data.readTypedObject(VolumeInfo.CREATOR);
                    AudioDeviceAttributes _arg111 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    String _arg28 = data.readString();
                    data.enforceNoDataAvail();
                    VolumeInfo _result3 = getDeviceVolume(_arg015, _arg111, _arg28);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 16:
                    KeyEvent _arg016 = (KeyEvent) data.readTypedObject(KeyEvent.CREATOR);
                    boolean _arg112 = data.readBoolean();
                    String _arg29 = data.readString();
                    String _arg35 = data.readString();
                    data.enforceNoDataAvail();
                    handleVolumeKey(_arg016, _arg112, _arg29, _arg35);
                    return true;
                case 17:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result4 = isStreamMute(_arg017);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 18:
                    boolean _arg018 = data.readBoolean();
                    IBinder _arg113 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    forceRemoteSubmixFullVolume(_arg018, _arg113);
                    reply.writeNoException();
                    return true;
                case 19:
                    boolean _result5 = isMasterMute();
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 20:
                    boolean _arg019 = data.readBoolean();
                    int _arg114 = data.readInt();
                    String _arg210 = data.readString();
                    int _arg36 = data.readInt();
                    String _arg43 = data.readString();
                    data.enforceNoDataAvail();
                    setMasterMute(_arg019, _arg114, _arg210, _arg36, _arg43);
                    reply.writeNoException();
                    return true;
                case 21:
                    int _arg020 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result6 = getStreamVolume(_arg020);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 22:
                    int _result7 = getBleCgVolume();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 23:
                    int _result8 = getLastHfpScoVolume();
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 24:
                    int _arg021 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result9 = rescaleCgVolumeIndexToHfpVolumeIndex(_arg021);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 25:
                    int _arg022 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result10 = getStreamMinVolume(_arg022);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 26:
                    int _arg023 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result11 = getStreamMaxVolume(_arg023);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 27:
                    List<android.media.audiopolicy.AudioVolumeGroup> _result12 = getAudioVolumeGroups();
                    reply.writeNoException();
                    reply.writeTypedList(_result12, 1);
                    return true;
                case 28:
                    int _arg024 = data.readInt();
                    int _arg115 = data.readInt();
                    int _arg211 = data.readInt();
                    String _arg37 = data.readString();
                    String _arg44 = data.readString();
                    data.enforceNoDataAvail();
                    setVolumeGroupVolumeIndex(_arg024, _arg115, _arg211, _arg37, _arg44);
                    reply.writeNoException();
                    return true;
                case 29:
                    int _arg025 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result13 = getVolumeGroupVolumeIndex(_arg025);
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 30:
                    int _arg026 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result14 = getVolumeGroupMaxVolumeIndex(_arg026);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 31:
                    int _arg027 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result15 = getVolumeGroupMinVolumeIndex(_arg027);
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 32:
                    int _arg028 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result16 = getLastAudibleVolumeForVolumeGroup(_arg028);
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 33:
                    int _arg029 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result17 = isVolumeGroupMuted(_arg029);
                    reply.writeNoException();
                    reply.writeBoolean(_result17);
                    return true;
                case 34:
                    int _arg030 = data.readInt();
                    int _arg116 = data.readInt();
                    int _arg212 = data.readInt();
                    String _arg38 = data.readString();
                    data.enforceNoDataAvail();
                    adjustVolumeGroupVolume(_arg030, _arg116, _arg212, _arg38);
                    reply.writeNoException();
                    return true;
                case 35:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result18 = getLastAudibleStreamVolume(_arg031);
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 36:
                    int[] _arg032 = data.createIntArray();
                    data.enforceNoDataAvail();
                    setSupportedSystemUsages(_arg032);
                    reply.writeNoException();
                    return true;
                case 37:
                    int[] _result19 = getSupportedSystemUsages();
                    reply.writeNoException();
                    reply.writeIntArray(_result19);
                    return true;
                case 38:
                    List<android.media.audiopolicy.AudioProductStrategy> _result20 = getAudioProductStrategies();
                    reply.writeNoException();
                    reply.writeTypedList(_result20, 1);
                    return true;
                case 39:
                    boolean _result21 = isMicrophoneMuted();
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 40:
                    boolean _result22 = isUltrasoundSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 41:
                    boolean _arg033 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result23 = isHotwordStreamSupported(_arg033);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 42:
                    boolean _arg034 = data.readBoolean();
                    String _arg117 = data.readString();
                    int _arg213 = data.readInt();
                    String _arg39 = data.readString();
                    data.enforceNoDataAvail();
                    setMicrophoneMute(_arg034, _arg117, _arg213, _arg39);
                    reply.writeNoException();
                    return true;
                case 43:
                    boolean _arg035 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setMicrophoneMuteFromSwitch(_arg035);
                    return true;
                case 44:
                    int _arg036 = data.readInt();
                    String _arg118 = data.readString();
                    data.enforceNoDataAvail();
                    setRingerModeExternal(_arg036, _arg118);
                    reply.writeNoException();
                    return true;
                case 45:
                    int _arg037 = data.readInt();
                    String _arg119 = data.readString();
                    data.enforceNoDataAvail();
                    setRingerModeInternal(_arg037, _arg119);
                    reply.writeNoException();
                    return true;
                case 46:
                    int _result24 = getRingerModeExternal();
                    reply.writeNoException();
                    reply.writeInt(_result24);
                    return true;
                case 47:
                    int _result25 = getRingerModeInternal();
                    reply.writeNoException();
                    reply.writeInt(_result25);
                    return true;
                case 48:
                    int _arg038 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result26 = isValidRingerMode(_arg038);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 49:
                    int _arg039 = data.readInt();
                    int _arg120 = data.readInt();
                    data.enforceNoDataAvail();
                    setVibrateSetting(_arg039, _arg120);
                    reply.writeNoException();
                    return true;
                case 50:
                    int _arg040 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result27 = getVibrateSetting(_arg040);
                    reply.writeNoException();
                    reply.writeInt(_result27);
                    return true;
                case 51:
                    int _arg041 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result28 = shouldVibrate(_arg041);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 52:
                    int _arg042 = data.readInt();
                    IBinder _arg121 = data.readStrongBinder();
                    String _arg214 = data.readString();
                    data.enforceNoDataAvail();
                    setMode(_arg042, _arg121, _arg214);
                    reply.writeNoException();
                    return true;
                case 53:
                    int _result29 = getMode();
                    reply.writeNoException();
                    reply.writeInt(_result29);
                    return true;
                case 54:
                    int _arg043 = data.readInt();
                    int _arg122 = data.readInt();
                    data.enforceNoDataAvail();
                    playSoundEffect(_arg043, _arg122);
                    return true;
                case 55:
                    int _arg044 = data.readInt();
                    float _arg123 = data.readFloat();
                    data.enforceNoDataAvail();
                    playSoundEffectVolume(_arg044, _arg123);
                    return true;
                case 56:
                    boolean _result30 = loadSoundEffects();
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 57:
                    unloadSoundEffects();
                    return true;
                case 58:
                    reloadAudioSettings();
                    return true;
                case 59:
                    Map _result31 = getSurroundFormats();
                    reply.writeNoException();
                    reply.writeMap(_result31);
                    return true;
                case 60:
                    List _result32 = getReportedSurroundFormats();
                    reply.writeNoException();
                    reply.writeList(_result32);
                    return true;
                case 61:
                    int _arg045 = data.readInt();
                    boolean _arg124 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result33 = setSurroundFormatEnabled(_arg045, _arg124);
                    reply.writeNoException();
                    reply.writeBoolean(_result33);
                    return true;
                case 62:
                    int _arg046 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result34 = isSurroundFormatEnabled(_arg046);
                    reply.writeNoException();
                    reply.writeBoolean(_result34);
                    return true;
                case 63:
                    int _arg047 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result35 = setEncodedSurroundMode(_arg047);
                    reply.writeNoException();
                    reply.writeBoolean(_result35);
                    return true;
                case 64:
                    int _arg048 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result36 = getEncodedSurroundMode(_arg048);
                    reply.writeNoException();
                    reply.writeInt(_result36);
                    return true;
                case 65:
                    IBinder _arg049 = data.readStrongBinder();
                    boolean _arg125 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSpeakerphoneOn(_arg049, _arg125);
                    reply.writeNoException();
                    return true;
                case 66:
                    boolean _result37 = isSpeakerphoneOn();
                    reply.writeNoException();
                    reply.writeBoolean(_result37);
                    return true;
                case 67:
                    boolean _arg050 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBluetoothScoOn(_arg050);
                    reply.writeNoException();
                    return true;
                case 68:
                    boolean _arg051 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setA2dpSuspended(_arg051);
                    reply.writeNoException();
                    return true;
                case 69:
                    boolean _arg052 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setLeAudioSuspended(_arg052);
                    reply.writeNoException();
                    return true;
                case 70:
                    boolean _result38 = isBluetoothScoOn();
                    reply.writeNoException();
                    reply.writeBoolean(_result38);
                    return true;
                case 71:
                    boolean _result39 = isBluetoothLeCgOn();
                    reply.writeNoException();
                    reply.writeBoolean(_result39);
                    return true;
                case 72:
                    boolean _arg053 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBluetoothA2dpOn(_arg053);
                    reply.writeNoException();
                    return true;
                case 73:
                    boolean _result40 = isBluetoothA2dpOn();
                    reply.writeNoException();
                    reply.writeBoolean(_result40);
                    return true;
                case 74:
                    return onTransact$requestAudioFocus$(data, reply);
                case 75:
                    IAudioFocusDispatcher _arg054 = IAudioFocusDispatcher.Stub.asInterface(data.readStrongBinder());
                    String _arg126 = data.readString();
                    AudioAttributes _arg215 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    String _arg310 = data.readString();
                    data.enforceNoDataAvail();
                    int _result41 = abandonAudioFocus(_arg054, _arg126, _arg215, _arg310);
                    reply.writeNoException();
                    reply.writeInt(_result41);
                    return true;
                case 76:
                    String _arg055 = data.readString();
                    data.enforceNoDataAvail();
                    unregisterAudioFocusClient(_arg055);
                    reply.writeNoException();
                    return true;
                case 77:
                    int _result42 = getCurrentAudioFocus();
                    reply.writeNoException();
                    reply.writeInt(_result42);
                    return true;
                case 78:
                    IBinder _arg056 = data.readStrongBinder();
                    int _arg127 = data.readInt();
                    data.enforceNoDataAvail();
                    startBluetoothSco(_arg056, _arg127);
                    reply.writeNoException();
                    return true;
                case 79:
                    IBinder _arg057 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    startBluetoothScoVirtualCall(_arg057);
                    reply.writeNoException();
                    return true;
                case 80:
                    IBinder _arg058 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    stopBluetoothSco(_arg058);
                    reply.writeNoException();
                    return true;
                case 81:
                    int _arg059 = data.readInt();
                    IBinder _arg128 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    forceVolumeControlStream(_arg059, _arg128);
                    reply.writeNoException();
                    return true;
                case 82:
                    IRingtonePlayer _arg060 = IRingtonePlayer.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setRingtonePlayer(_arg060);
                    reply.writeNoException();
                    return true;
                case 83:
                    IRingtonePlayer _result43 = getRingtonePlayer();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result43);
                    return true;
                case 84:
                    int _result44 = getUiSoundsStreamType();
                    reply.writeNoException();
                    reply.writeInt(_result44);
                    return true;
                case 85:
                    List _result45 = getIndependentStreamTypes();
                    reply.writeNoException();
                    reply.writeList(_result45);
                    return true;
                case 86:
                    int _arg061 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result46 = getStreamTypeAlias(_arg061);
                    reply.writeNoException();
                    reply.writeInt(_result46);
                    return true;
                case 87:
                    boolean _result47 = isVolumeControlUsingVolumeGroups();
                    reply.writeNoException();
                    reply.writeBoolean(_result47);
                    return true;
                case 88:
                    IStreamAliasingDispatcher _arg062 = IStreamAliasingDispatcher.Stub.asInterface(data.readStrongBinder());
                    boolean _arg129 = data.readBoolean();
                    data.enforceNoDataAvail();
                    registerStreamAliasingDispatcher(_arg062, _arg129);
                    reply.writeNoException();
                    return true;
                case 89:
                    boolean _arg063 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotifAliasRingForTest(_arg063);
                    reply.writeNoException();
                    return true;
                case 90:
                    AudioDeviceAttributes _arg064 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    int _arg130 = data.readInt();
                    String _arg216 = data.readString();
                    data.enforceNoDataAvail();
                    setWiredDeviceConnectionState(_arg064, _arg130, _arg216);
                    reply.writeNoException();
                    return true;
                case 91:
                    AudioDeviceAttributes _arg065 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    int _arg131 = data.readInt();
                    String _arg217 = data.readString();
                    IBinder _arg311 = data.readStrongBinder();
                    boolean _arg45 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setIPDeviceConnectionState(_arg065, _arg131, _arg217, _arg311, _arg45);
                    reply.writeNoException();
                    return true;
                case 92:
                    BluetoothDevice _arg066 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg132 = data.readInt();
                    int _arg218 = data.readInt();
                    boolean _arg312 = data.readBoolean();
                    int _arg46 = data.readInt();
                    data.enforceNoDataAvail();
                    handleBluetoothA2dpActiveDeviceChange(_arg066, _arg132, _arg218, _arg312, _arg46);
                    reply.writeNoException();
                    return true;
                case 93:
                    IAudioRoutesObserver _arg067 = IAudioRoutesObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    AudioRoutesInfo _result48 = startWatchingRoutes(_arg067);
                    reply.writeNoException();
                    reply.writeTypedObject(_result48, 1);
                    return true;
                case 94:
                    boolean _result49 = isCameraSoundForced();
                    reply.writeNoException();
                    reply.writeBoolean(_result49);
                    return true;
                case 95:
                    IVolumeController _arg068 = IVolumeController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setVolumeController(_arg068);
                    reply.writeNoException();
                    return true;
                case 96:
                    IVolumeController _result50 = getVolumeController();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result50);
                    return true;
                case 97:
                    IVolumeController _arg069 = IVolumeController.Stub.asInterface(data.readStrongBinder());
                    boolean _arg133 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyVolumeControllerVisible(_arg069, _arg133);
                    reply.writeNoException();
                    return true;
                case 98:
                    int _arg070 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result51 = isStreamAffectedByRingerMode(_arg070);
                    reply.writeNoException();
                    reply.writeBoolean(_result51);
                    return true;
                case 99:
                    int _arg071 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result52 = isStreamAffectedByMute(_arg071);
                    reply.writeNoException();
                    reply.writeBoolean(_result52);
                    return true;
                case 100:
                    int _arg072 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result53 = isStreamMutableByUi(_arg072);
                    reply.writeNoException();
                    reply.writeBoolean(_result53);
                    return true;
                case 101:
                    String _arg073 = data.readString();
                    data.enforceNoDataAvail();
                    disableSafeMediaVolume(_arg073);
                    reply.writeNoException();
                    return true;
                case 102:
                    String _arg074 = data.readString();
                    data.enforceNoDataAvail();
                    lowerVolumeToRs1(_arg074);
                    return true;
                case 103:
                    float _result54 = getOutputRs2UpperBound();
                    reply.writeNoException();
                    reply.writeFloat(_result54);
                    return true;
                case 104:
                    float _arg075 = data.readFloat();
                    data.enforceNoDataAvail();
                    setOutputRs2UpperBound(_arg075);
                    return true;
                case 105:
                    float _result55 = getCsd();
                    reply.writeNoException();
                    reply.writeFloat(_result55);
                    return true;
                case 106:
                    float _arg076 = data.readFloat();
                    data.enforceNoDataAvail();
                    setCsd(_arg076);
                    return true;
                case 107:
                    boolean _arg077 = data.readBoolean();
                    data.enforceNoDataAvail();
                    forceUseFrameworkMel(_arg077);
                    return true;
                case 108:
                    boolean _arg078 = data.readBoolean();
                    data.enforceNoDataAvail();
                    forceComputeCsdOnAllDevices(_arg078);
                    return true;
                case 109:
                    boolean _result56 = isCsdEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result56);
                    return true;
                case 110:
                    boolean _result57 = isCsdAsAFeatureAvailable();
                    reply.writeNoException();
                    reply.writeBoolean(_result57);
                    return true;
                case 111:
                    boolean _result58 = isCsdAsAFeatureEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result58);
                    return true;
                case 112:
                    boolean _arg079 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setCsdAsAFeatureEnabled(_arg079);
                    return true;
                case 113:
                    String _arg080 = data.readString();
                    boolean _arg134 = data.readBoolean();
                    int _arg219 = data.readInt();
                    data.enforceNoDataAvail();
                    setBluetoothAudioDeviceCategory_legacy(_arg080, _arg134, _arg219);
                    return true;
                case 114:
                    String _arg081 = data.readString();
                    boolean _arg135 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result59 = getBluetoothAudioDeviceCategory_legacy(_arg081, _arg135);
                    reply.writeNoException();
                    reply.writeInt(_result59);
                    return true;
                case 115:
                    String _arg082 = data.readString();
                    int _arg136 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result60 = setBluetoothAudioDeviceCategory(_arg082, _arg136);
                    reply.writeNoException();
                    reply.writeBoolean(_result60);
                    return true;
                case 116:
                    String _arg083 = data.readString();
                    data.enforceNoDataAvail();
                    int _result61 = getBluetoothAudioDeviceCategory(_arg083);
                    reply.writeNoException();
                    reply.writeInt(_result61);
                    return true;
                case 117:
                    String _arg084 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result62 = isBluetoothAudioDeviceCategoryFixed(_arg084);
                    reply.writeNoException();
                    reply.writeBoolean(_result62);
                    return true;
                case 118:
                    boolean _arg085 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result63 = setHdmiSystemAudioSupported(_arg085);
                    reply.writeNoException();
                    reply.writeInt(_result63);
                    return true;
                case 119:
                    boolean _result64 = isHdmiSystemAudioSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result64);
                    return true;
                case 120:
                    android.media.audiopolicy.AudioPolicyConfig _arg086 = (android.media.audiopolicy.AudioPolicyConfig) data.readTypedObject(android.media.audiopolicy.AudioPolicyConfig.CREATOR);
                    IAudioPolicyCallback _arg137 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    boolean _arg220 = data.readBoolean();
                    boolean _arg313 = data.readBoolean();
                    boolean _arg47 = data.readBoolean();
                    boolean _arg5 = data.readBoolean();
                    IMediaProjection _arg6 = IMediaProjection.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg7 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    String _result65 = registerAudioPolicy(_arg086, _arg137, _arg220, _arg313, _arg47, _arg5, _arg6, _arg7);
                    reply.writeNoException();
                    reply.writeString(_result65);
                    return true;
                case 121:
                    IAudioPolicyCallback _arg087 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterAudioPolicyAsync(_arg087);
                    return true;
                case 122:
                    List<android.media.audiopolicy.AudioMix> _result66 = getRegisteredPolicyMixes();
                    reply.writeNoException();
                    reply.writeTypedList(_result66, 1);
                    return true;
                case 123:
                    IAudioPolicyCallback _arg088 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterAudioPolicy(_arg088);
                    reply.writeNoException();
                    return true;
                case 124:
                    android.media.audiopolicy.AudioPolicyConfig _arg089 = (android.media.audiopolicy.AudioPolicyConfig) data.readTypedObject(android.media.audiopolicy.AudioPolicyConfig.CREATOR);
                    IAudioPolicyCallback _arg138 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result67 = addMixForPolicy(_arg089, _arg138);
                    reply.writeNoException();
                    reply.writeInt(_result67);
                    return true;
                case 125:
                    android.media.audiopolicy.AudioPolicyConfig _arg090 = (android.media.audiopolicy.AudioPolicyConfig) data.readTypedObject(android.media.audiopolicy.AudioPolicyConfig.CREATOR);
                    IAudioPolicyCallback _arg139 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result68 = removeMixForPolicy(_arg090, _arg139);
                    reply.writeNoException();
                    reply.writeInt(_result68);
                    return true;
                case 126:
                    android.media.audiopolicy.AudioMix[] _arg091 = (android.media.audiopolicy.AudioMix[]) data.createTypedArray(android.media.audiopolicy.AudioMix.CREATOR);
                    AudioMixingRule[] _arg140 = (AudioMixingRule[]) data.createTypedArray(AudioMixingRule.CREATOR);
                    IAudioPolicyCallback _arg221 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result69 = updateMixingRulesForPolicy(_arg091, _arg140, _arg221);
                    reply.writeNoException();
                    reply.writeInt(_result69);
                    return true;
                case 127:
                    int _arg092 = data.readInt();
                    IAudioPolicyCallback _arg141 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result70 = setFocusPropertiesForPolicy(_arg092, _arg141);
                    reply.writeNoException();
                    reply.writeInt(_result70);
                    return true;
                case 128:
                    VolumePolicy _arg093 = (VolumePolicy) data.readTypedObject(VolumePolicy.CREATOR);
                    data.enforceNoDataAvail();
                    setVolumePolicy(_arg093);
                    reply.writeNoException();
                    return true;
                case 129:
                    boolean _result71 = hasRegisteredDynamicPolicy();
                    reply.writeNoException();
                    reply.writeBoolean(_result71);
                    return true;
                case 130:
                    IRecordingConfigDispatcher _arg094 = IRecordingConfigDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerRecordingCallback(_arg094);
                    reply.writeNoException();
                    return true;
                case 131:
                    IRecordingConfigDispatcher _arg095 = IRecordingConfigDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterRecordingCallback(_arg095);
                    return true;
                case 132:
                    List<AudioRecordingConfiguration> _result72 = getActiveRecordingConfigurations();
                    reply.writeNoException();
                    reply.writeTypedList(_result72, 1);
                    return true;
                case 133:
                    IPlaybackConfigDispatcher _arg096 = IPlaybackConfigDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerPlaybackCallback(_arg096);
                    reply.writeNoException();
                    return true;
                case 134:
                    IPlaybackConfigDispatcher _arg097 = IPlaybackConfigDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterPlaybackCallback(_arg097);
                    return true;
                case 135:
                    List<AudioPlaybackConfiguration> _result73 = getActivePlaybackConfigurations();
                    reply.writeNoException();
                    reply.writeTypedList(_result73, 1);
                    return true;
                case 136:
                    int _arg098 = data.readInt();
                    AudioAttributes _arg142 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result74 = getFocusRampTimeMs(_arg098, _arg142);
                    reply.writeNoException();
                    reply.writeInt(_result74);
                    return true;
                case 137:
                    AudioFocusInfo _arg099 = (AudioFocusInfo) data.readTypedObject(AudioFocusInfo.CREATOR);
                    int _arg143 = data.readInt();
                    IAudioPolicyCallback _arg222 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result75 = dispatchFocusChange(_arg099, _arg143, _arg222);
                    reply.writeNoException();
                    reply.writeInt(_result75);
                    return true;
                case 138:
                    AudioFocusInfo _arg0100 = (AudioFocusInfo) data.readTypedObject(AudioFocusInfo.CREATOR);
                    int _arg144 = data.readInt();
                    IAudioPolicyCallback _arg223 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    List<AudioFocusInfo> _arg314 = data.createTypedArrayList(AudioFocusInfo.CREATOR);
                    FadeManagerConfiguration _arg48 = (FadeManagerConfiguration) data.readTypedObject(FadeManagerConfiguration.CREATOR);
                    data.enforceNoDataAvail();
                    int _result76 = dispatchFocusChangeWithFade(_arg0100, _arg144, _arg223, _arg314, _arg48);
                    reply.writeNoException();
                    reply.writeInt(_result76);
                    return true;
                case 139:
                    int _arg0101 = data.readInt();
                    boolean _arg145 = data.readBoolean();
                    data.enforceNoDataAvail();
                    playerHasOpPlayAudio(_arg0101, _arg145);
                    return true;
                case 140:
                    BluetoothDevice _arg0102 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    BluetoothDevice _arg146 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    BluetoothProfileConnectionInfo _arg224 = (BluetoothProfileConnectionInfo) data.readTypedObject(BluetoothProfileConnectionInfo.CREATOR);
                    data.enforceNoDataAvail();
                    handleBluetoothActiveDeviceChanged(_arg0102, _arg146, _arg224);
                    reply.writeNoException();
                    return true;
                case 141:
                    AudioFocusInfo _arg0103 = (AudioFocusInfo) data.readTypedObject(AudioFocusInfo.CREATOR);
                    int _arg147 = data.readInt();
                    IAudioPolicyCallback _arg225 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setFocusRequestResultFromExtPolicy(_arg0103, _arg147, _arg225);
                    return true;
                case 142:
                    IAudioServerStateDispatcher _arg0104 = IAudioServerStateDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerAudioServerStateDispatcher(_arg0104);
                    reply.writeNoException();
                    return true;
                case 143:
                    IAudioServerStateDispatcher _arg0105 = IAudioServerStateDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterAudioServerStateDispatcher(_arg0105);
                    return true;
                case 144:
                    boolean _result77 = isAudioServerRunning();
                    reply.writeNoException();
                    reply.writeBoolean(_result77);
                    return true;
                case 145:
                    IAudioPolicyCallback _arg0106 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg148 = data.readInt();
                    int[] _arg226 = data.createIntArray();
                    String[] _arg315 = data.createStringArray();
                    data.enforceNoDataAvail();
                    int _result78 = setUidDeviceAffinity(_arg0106, _arg148, _arg226, _arg315);
                    reply.writeNoException();
                    reply.writeInt(_result78);
                    return true;
                case 146:
                    IAudioPolicyCallback _arg0107 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg149 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result79 = removeUidDeviceAffinity(_arg0107, _arg149);
                    reply.writeNoException();
                    reply.writeInt(_result79);
                    return true;
                case 147:
                    IAudioPolicyCallback _arg0108 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg150 = data.readInt();
                    int[] _arg227 = data.createIntArray();
                    String[] _arg316 = data.createStringArray();
                    data.enforceNoDataAvail();
                    int _result80 = setUserIdDeviceAffinity(_arg0108, _arg150, _arg227, _arg316);
                    reply.writeNoException();
                    reply.writeInt(_result80);
                    return true;
                case 148:
                    IAudioPolicyCallback _arg0109 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg151 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result81 = removeUserIdDeviceAffinity(_arg0109, _arg151);
                    reply.writeNoException();
                    reply.writeInt(_result81);
                    return true;
                case 149:
                    Uri _arg0110 = (Uri) data.readTypedObject(Uri.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result82 = hasHapticChannels(_arg0110);
                    reply.writeNoException();
                    reply.writeBoolean(_result82);
                    return true;
                case 150:
                    boolean _result83 = isCallScreeningModeSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result83);
                    return true;
                case 151:
                    int _arg0111 = data.readInt();
                    List<AudioDeviceAttributes> _arg152 = data.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result84 = setPreferredDevicesForStrategy(_arg0111, _arg152);
                    reply.writeNoException();
                    reply.writeInt(_result84);
                    return true;
                case 152:
                    int _arg0112 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result85 = removePreferredDevicesForStrategy(_arg0112);
                    reply.writeNoException();
                    reply.writeInt(_result85);
                    return true;
                case 153:
                    int _arg0113 = data.readInt();
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result86 = getPreferredDevicesForStrategy(_arg0113);
                    reply.writeNoException();
                    reply.writeTypedList(_result86, 1);
                    return true;
                case 154:
                    int _arg0114 = data.readInt();
                    AudioDeviceAttributes _arg153 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result87 = setDeviceAsNonDefaultForStrategy(_arg0114, _arg153);
                    reply.writeNoException();
                    reply.writeInt(_result87);
                    return true;
                case 155:
                    int _arg0115 = data.readInt();
                    AudioDeviceAttributes _arg154 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result88 = removeDeviceAsNonDefaultForStrategy(_arg0115, _arg154);
                    reply.writeNoException();
                    reply.writeInt(_result88);
                    return true;
                case 156:
                    int _arg0116 = data.readInt();
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result89 = getNonDefaultDevicesForStrategy(_arg0116);
                    reply.writeNoException();
                    reply.writeTypedList(_result89, 1);
                    return true;
                case 157:
                    AudioAttributes _arg0117 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result90 = getDevicesForAttributes(_arg0117);
                    reply.writeNoException();
                    reply.writeTypedList(_result90, 1);
                    return true;
                case 158:
                    AudioAttributes _arg0118 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result91 = getDevicesForAttributesUnprotected(_arg0118);
                    reply.writeNoException();
                    reply.writeTypedList(_result91, 1);
                    return true;
                case 159:
                    AudioAttributes _arg0119 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    IDevicesForAttributesCallback _arg155 = IDevicesForAttributesCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    addOnDevicesForAttributesChangedListener(_arg0119, _arg155);
                    reply.writeNoException();
                    return true;
                case 160:
                    IDevicesForAttributesCallback _arg0120 = IDevicesForAttributesCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    removeOnDevicesForAttributesChangedListener(_arg0120);
                    return true;
                case 161:
                    int _arg0121 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result92 = setAllowedCapturePolicy(_arg0121);
                    reply.writeNoException();
                    reply.writeInt(_result92);
                    return true;
                case 162:
                    int _result93 = getAllowedCapturePolicy();
                    reply.writeNoException();
                    reply.writeInt(_result93);
                    return true;
                case 163:
                    IStrategyPreferredDevicesDispatcher _arg0122 = IStrategyPreferredDevicesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerStrategyPreferredDevicesDispatcher(_arg0122);
                    reply.writeNoException();
                    return true;
                case 164:
                    IStrategyPreferredDevicesDispatcher _arg0123 = IStrategyPreferredDevicesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterStrategyPreferredDevicesDispatcher(_arg0123);
                    return true;
                case 165:
                    IStrategyNonDefaultDevicesDispatcher _arg0124 = IStrategyNonDefaultDevicesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerStrategyNonDefaultDevicesDispatcher(_arg0124);
                    reply.writeNoException();
                    return true;
                case 166:
                    IStrategyNonDefaultDevicesDispatcher _arg0125 = IStrategyNonDefaultDevicesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterStrategyNonDefaultDevicesDispatcher(_arg0125);
                    return true;
                case 167:
                    boolean _arg0126 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setRttEnabled(_arg0126);
                    return true;
                case 168:
                    AudioDeviceAttributes _arg0127 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    int _arg156 = data.readInt();
                    String _arg228 = data.readString();
                    data.enforceNoDataAvail();
                    setDeviceVolumeBehavior(_arg0127, _arg156, _arg228);
                    reply.writeNoException();
                    return true;
                case 169:
                    AudioDeviceAttributes _arg0128 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result94 = getDeviceVolumeBehavior(_arg0128);
                    reply.writeNoException();
                    reply.writeInt(_result94);
                    return true;
                case 170:
                    String _arg0129 = data.readString();
                    data.enforceNoDataAvail();
                    setParameters(_arg0129);
                    reply.writeNoException();
                    return true;
                case 171:
                    String _arg0130 = data.readString();
                    data.enforceNoDataAvail();
                    String _result95 = getParameters(_arg0130);
                    reply.writeNoException();
                    reply.writeString(_result95);
                    return true;
                case 172:
                    boolean _result96 = setStreamVolumePermission();
                    reply.writeNoException();
                    reply.writeBoolean(_result96);
                    return true;
                case 173:
                    String _arg0131 = data.readString();
                    data.enforceNoDataAvail();
                    cacheBinauralRecordParameters(_arg0131);
                    reply.writeNoException();
                    return true;
                case 174:
                    IAudioModeDispatcher _arg0132 = IAudioModeDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    oplusRegisterModeDispatcher(_arg0132);
                    reply.writeNoException();
                    return true;
                case 175:
                    boolean _arg0133 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setMultiAudioFocusEnabled(_arg0133);
                    return true;
                case 176:
                    String _arg0134 = data.readString();
                    data.enforceNoDataAvail();
                    cacheParameters(_arg0134);
                    reply.writeNoException();
                    return true;
                case 177:
                    int _arg0135 = data.readInt();
                    List<AudioDeviceAttributes> _arg157 = data.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result97 = setPreferredDevicesForCapturePreset(_arg0135, _arg157);
                    reply.writeNoException();
                    reply.writeInt(_result97);
                    return true;
                case 178:
                    int _arg0136 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result98 = clearPreferredDevicesForCapturePreset(_arg0136);
                    reply.writeNoException();
                    reply.writeInt(_result98);
                    return true;
                case 179:
                    int _arg0137 = data.readInt();
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result99 = getPreferredDevicesForCapturePreset(_arg0137);
                    reply.writeNoException();
                    reply.writeTypedList(_result99, 1);
                    return true;
                case 180:
                    ICapturePresetDevicesRoleDispatcher _arg0138 = ICapturePresetDevicesRoleDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCapturePresetDevicesRoleDispatcher(_arg0138);
                    reply.writeNoException();
                    return true;
                case 181:
                    ICapturePresetDevicesRoleDispatcher _arg0139 = ICapturePresetDevicesRoleDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterCapturePresetDevicesRoleDispatcher(_arg0139);
                    return true;
                case 182:
                    int _arg0140 = data.readInt();
                    int _arg158 = data.readInt();
                    int _arg229 = data.readInt();
                    String _arg317 = data.readString();
                    int _arg49 = data.readInt();
                    int _arg52 = data.readInt();
                    UserHandle _arg62 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    int _arg72 = data.readInt();
                    data.enforceNoDataAvail();
                    adjustStreamVolumeForUid(_arg0140, _arg158, _arg229, _arg317, _arg49, _arg52, _arg62, _arg72);
                    return true;
                case 183:
                    int _arg0141 = data.readInt();
                    int _arg159 = data.readInt();
                    int _arg230 = data.readInt();
                    String _arg318 = data.readString();
                    int _arg410 = data.readInt();
                    int _arg53 = data.readInt();
                    UserHandle _arg63 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    int _arg73 = data.readInt();
                    data.enforceNoDataAvail();
                    adjustSuggestedStreamVolumeForUid(_arg0141, _arg159, _arg230, _arg318, _arg410, _arg53, _arg63, _arg73);
                    return true;
                case 184:
                    int _arg0142 = data.readInt();
                    int _arg160 = data.readInt();
                    int _arg231 = data.readInt();
                    String _arg319 = data.readString();
                    int _arg411 = data.readInt();
                    int _arg54 = data.readInt();
                    UserHandle _arg64 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    int _arg74 = data.readInt();
                    data.enforceNoDataAvail();
                    setStreamVolumeForUid(_arg0142, _arg160, _arg231, _arg319, _arg411, _arg54, _arg64, _arg74);
                    return true;
                case 185:
                    int _arg0143 = data.readInt();
                    int _arg161 = data.readInt();
                    data.enforceNoDataAvail();
                    adjustVolume(_arg0143, _arg161);
                    return true;
                case 186:
                    int _arg0144 = data.readInt();
                    int _arg162 = data.readInt();
                    int _arg232 = data.readInt();
                    data.enforceNoDataAvail();
                    adjustSuggestedStreamVolume(_arg0144, _arg162, _arg232);
                    return true;
                case 187:
                    boolean _arg0145 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result100 = isMusicActive(_arg0145);
                    reply.writeNoException();
                    reply.writeBoolean(_result100);
                    return true;
                case 188:
                    int _arg0146 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result101 = getDeviceMaskForStream(_arg0146);
                    reply.writeNoException();
                    reply.writeInt(_result101);
                    return true;
                case 189:
                    int[] _result102 = getAvailableCommunicationDeviceIds();
                    reply.writeNoException();
                    reply.writeIntArray(_result102);
                    return true;
                case 190:
                    IBinder _arg0147 = data.readStrongBinder();
                    int _arg163 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result103 = setCommunicationDevice(_arg0147, _arg163);
                    reply.writeNoException();
                    reply.writeBoolean(_result103);
                    return true;
                case 191:
                    int _result104 = getCommunicationDevice();
                    reply.writeNoException();
                    reply.writeInt(_result104);
                    return true;
                case 192:
                    ICommunicationDeviceDispatcher _arg0148 = ICommunicationDeviceDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCommunicationDeviceDispatcher(_arg0148);
                    reply.writeNoException();
                    return true;
                case 193:
                    ICommunicationDeviceDispatcher _arg0149 = ICommunicationDeviceDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterCommunicationDeviceDispatcher(_arg0149);
                    return true;
                case 194:
                    boolean _result105 = areNavigationRepeatSoundEffectsEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result105);
                    return true;
                case 195:
                    boolean _arg0150 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNavigationRepeatSoundEffectsEnabled(_arg0150);
                    return true;
                case 196:
                    boolean _result106 = isHomeSoundEffectEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result106);
                    return true;
                case 197:
                    boolean _arg0151 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setHomeSoundEffectEnabled(_arg0151);
                    return true;
                case 198:
                    AudioDeviceAttributes _arg0152 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    long _arg164 = data.readLong();
                    data.enforceNoDataAvail();
                    boolean _result107 = setAdditionalOutputDeviceDelay(_arg0152, _arg164);
                    reply.writeNoException();
                    reply.writeBoolean(_result107);
                    return true;
                case 199:
                    AudioDeviceAttributes _arg0153 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    long _result108 = getAdditionalOutputDeviceDelay(_arg0153);
                    reply.writeNoException();
                    reply.writeLong(_result108);
                    return true;
                case 200:
                    AudioDeviceAttributes _arg0154 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    long _result109 = getMaxAdditionalOutputDeviceDelay(_arg0154);
                    reply.writeNoException();
                    reply.writeLong(_result109);
                    return true;
                case 201:
                    return onTransact$requestAudioFocusForTest$(data, reply);
                case 202:
                    IAudioFocusDispatcher _arg0155 = IAudioFocusDispatcher.Stub.asInterface(data.readStrongBinder());
                    String _arg165 = data.readString();
                    AudioAttributes _arg233 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    String _arg320 = data.readString();
                    data.enforceNoDataAvail();
                    int _result110 = abandonAudioFocusForTest(_arg0155, _arg165, _arg233, _arg320);
                    reply.writeNoException();
                    reply.writeInt(_result110);
                    return true;
                case 203:
                    AudioAttributes _arg0156 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    long _result111 = getFadeOutDurationOnFocusLossMillis(_arg0156);
                    reply.writeNoException();
                    reply.writeLong(_result111);
                    return true;
                case 204:
                    List _result112 = getFocusDuckedUidsForTest();
                    reply.writeNoException();
                    reply.writeList(_result112);
                    return true;
                case 205:
                    long _result113 = getFocusFadeOutDurationForTest();
                    reply.writeNoException();
                    reply.writeLong(_result113);
                    return true;
                case TRANSACTION_getFocusUnmuteDelayAfterFadeOutForTest /* 206 */:
                    long _result114 = getFocusUnmuteDelayAfterFadeOutForTest();
                    reply.writeNoException();
                    reply.writeLong(_result114);
                    return true;
                case 207:
                    IBinder _arg0157 = data.readStrongBinder();
                    int[] _arg166 = data.createIntArray();
                    data.enforceNoDataAvail();
                    boolean _result115 = enterAudioFocusFreezeForTest(_arg0157, _arg166);
                    reply.writeNoException();
                    reply.writeBoolean(_result115);
                    return true;
                case 208:
                    IBinder _arg0158 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result116 = exitAudioFocusFreezeForTest(_arg0158);
                    reply.writeNoException();
                    reply.writeBoolean(_result116);
                    return true;
                case 209:
                    IAudioModeDispatcher _arg0159 = IAudioModeDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerModeDispatcher(_arg0159);
                    reply.writeNoException();
                    return true;
                case 210:
                    IAudioModeDispatcher _arg0160 = IAudioModeDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterModeDispatcher(_arg0160);
                    return true;
                case 211:
                    int _result117 = getSpatializerImmersiveAudioLevel();
                    reply.writeNoException();
                    reply.writeInt(_result117);
                    return true;
                case TRANSACTION_isSpatializerEnabled /* 212 */:
                    boolean _result118 = isSpatializerEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result118);
                    return true;
                case TRANSACTION_isSpatializerAvailable /* 213 */:
                    boolean _result119 = isSpatializerAvailable();
                    reply.writeNoException();
                    reply.writeBoolean(_result119);
                    return true;
                case TRANSACTION_isSpatializerAvailableForDevice /* 214 */:
                    AudioDeviceAttributes _arg0161 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result120 = isSpatializerAvailableForDevice(_arg0161);
                    reply.writeNoException();
                    reply.writeBoolean(_result120);
                    return true;
                case TRANSACTION_hasHeadTracker /* 215 */:
                    AudioDeviceAttributes _arg0162 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result121 = hasHeadTracker(_arg0162);
                    reply.writeNoException();
                    reply.writeBoolean(_result121);
                    return true;
                case TRANSACTION_setHeadTrackerEnabled /* 216 */:
                    boolean _arg0163 = data.readBoolean();
                    AudioDeviceAttributes _arg167 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    setHeadTrackerEnabled(_arg0163, _arg167);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isHeadTrackerEnabled /* 217 */:
                    AudioDeviceAttributes _arg0164 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result122 = isHeadTrackerEnabled(_arg0164);
                    reply.writeNoException();
                    reply.writeBoolean(_result122);
                    return true;
                case TRANSACTION_isHeadTrackerAvailable /* 218 */:
                    boolean _result123 = isHeadTrackerAvailable();
                    reply.writeNoException();
                    reply.writeBoolean(_result123);
                    return true;
                case TRANSACTION_registerSpatializerHeadTrackerAvailableCallback /* 219 */:
                    ISpatializerHeadTrackerAvailableCallback _arg0165 = ISpatializerHeadTrackerAvailableCallback.Stub.asInterface(data.readStrongBinder());
                    boolean _arg168 = data.readBoolean();
                    data.enforceNoDataAvail();
                    registerSpatializerHeadTrackerAvailableCallback(_arg0165, _arg168);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setSpatializerEnabled /* 220 */:
                    boolean _arg0166 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSpatializerEnabled(_arg0166);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_canBeSpatialized /* 221 */:
                    AudioAttributes _arg0167 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    AudioFormat _arg169 = (AudioFormat) data.readTypedObject(AudioFormat.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result124 = canBeSpatialized(_arg0167, _arg169);
                    reply.writeNoException();
                    reply.writeBoolean(_result124);
                    return true;
                case TRANSACTION_registerSpatializerCallback /* 222 */:
                    ISpatializerCallback _arg0168 = ISpatializerCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerSpatializerCallback(_arg0168);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_unregisterSpatializerCallback /* 223 */:
                    ISpatializerCallback _arg0169 = ISpatializerCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterSpatializerCallback(_arg0169);
                    reply.writeNoException();
                    return true;
                case 224:
                    ISpatializerHeadTrackingModeCallback _arg0170 = ISpatializerHeadTrackingModeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerSpatializerHeadTrackingCallback(_arg0170);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_unregisterSpatializerHeadTrackingCallback /* 225 */:
                    ISpatializerHeadTrackingModeCallback _arg0171 = ISpatializerHeadTrackingModeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterSpatializerHeadTrackingCallback(_arg0171);
                    reply.writeNoException();
                    return true;
                case 226:
                    ISpatializerHeadToSoundStagePoseCallback _arg0172 = ISpatializerHeadToSoundStagePoseCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerHeadToSoundstagePoseCallback(_arg0172);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_unregisterHeadToSoundstagePoseCallback /* 227 */:
                    ISpatializerHeadToSoundStagePoseCallback _arg0173 = ISpatializerHeadToSoundStagePoseCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterHeadToSoundstagePoseCallback(_arg0173);
                    reply.writeNoException();
                    return true;
                case 228:
                    List<AudioDeviceAttributes> _result125 = getSpatializerCompatibleAudioDevices();
                    reply.writeNoException();
                    reply.writeTypedList(_result125, 1);
                    return true;
                case 229:
                    AudioDeviceAttributes _arg0174 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    addSpatializerCompatibleAudioDevice(_arg0174);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_removeSpatializerCompatibleAudioDevice /* 230 */:
                    AudioDeviceAttributes _arg0175 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    removeSpatializerCompatibleAudioDevice(_arg0175);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setDesiredHeadTrackingMode /* 231 */:
                    int _arg0176 = data.readInt();
                    data.enforceNoDataAvail();
                    setDesiredHeadTrackingMode(_arg0176);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getDesiredHeadTrackingMode /* 232 */:
                    int _result126 = getDesiredHeadTrackingMode();
                    reply.writeNoException();
                    reply.writeInt(_result126);
                    return true;
                case 233:
                    int[] _result127 = getSupportedHeadTrackingModes();
                    reply.writeNoException();
                    reply.writeIntArray(_result127);
                    return true;
                case TRANSACTION_getActualHeadTrackingMode /* 234 */:
                    int _result128 = getActualHeadTrackingMode();
                    reply.writeNoException();
                    reply.writeInt(_result128);
                    return true;
                case TRANSACTION_setSpatializerGlobalTransform /* 235 */:
                    float[] _arg0177 = data.createFloatArray();
                    data.enforceNoDataAvail();
                    setSpatializerGlobalTransform(_arg0177);
                    return true;
                case TRANSACTION_recenterHeadTracker /* 236 */:
                    recenterHeadTracker();
                    return true;
                case TRANSACTION_setSpatializerParameter /* 237 */:
                    int _arg0178 = data.readInt();
                    byte[] _arg170 = data.createByteArray();
                    data.enforceNoDataAvail();
                    setSpatializerParameter(_arg0178, _arg170);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getSpatializerParameter /* 238 */:
                    int _arg0179 = data.readInt();
                    byte[] _arg171 = data.createByteArray();
                    data.enforceNoDataAvail();
                    getSpatializerParameter(_arg0179, _arg171);
                    reply.writeNoException();
                    reply.writeByteArray(_arg171);
                    return true;
                case 239:
                    int _result129 = getSpatializerOutput();
                    reply.writeNoException();
                    reply.writeInt(_result129);
                    return true;
                case 240:
                    ISpatializerOutputCallback _arg0180 = ISpatializerOutputCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerSpatializerOutputCallback(_arg0180);
                    reply.writeNoException();
                    return true;
                case 241:
                    ISpatializerOutputCallback _arg0181 = ISpatializerOutputCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterSpatializerOutputCallback(_arg0181);
                    reply.writeNoException();
                    return true;
                case 242:
                    boolean _result130 = isVolumeFixed();
                    reply.writeNoException();
                    reply.writeBoolean(_result130);
                    return true;
                case 243:
                    VolumeInfo _result131 = getDefaultVolumeInfo();
                    reply.writeNoException();
                    reply.writeTypedObject(_result131, 1);
                    return true;
                case 244:
                    boolean _result132 = isPstnCallAudioInterceptable();
                    reply.writeNoException();
                    reply.writeBoolean(_result132);
                    return true;
                case 245:
                    int[] _arg0182 = data.createIntArray();
                    AudioDeviceAttributes _arg172 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    long _arg234 = data.readLong();
                    data.enforceNoDataAvail();
                    muteAwaitConnection(_arg0182, _arg172, _arg234);
                    return true;
                case 246:
                    AudioDeviceAttributes _arg0183 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    cancelMuteAwaitConnection(_arg0183);
                    return true;
                case 247:
                    AudioDeviceAttributes _result133 = getMutingExpectedDevice();
                    reply.writeNoException();
                    reply.writeTypedObject(_result133, 1);
                    return true;
                case 248:
                    IMuteAwaitConnectionCallback _arg0184 = IMuteAwaitConnectionCallback.Stub.asInterface(data.readStrongBinder());
                    boolean _arg173 = data.readBoolean();
                    data.enforceNoDataAvail();
                    registerMuteAwaitConnectionDispatcher(_arg0184, _arg173);
                    reply.writeNoException();
                    return true;
                case 249:
                    AudioDeviceAttributes _arg0185 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    boolean _arg174 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setTestDeviceConnectionState(_arg0185, _arg174);
                    reply.writeNoException();
                    return true;
                case 250:
                    boolean _arg0186 = data.readBoolean();
                    IDeviceVolumeBehaviorDispatcher _arg175 = IDeviceVolumeBehaviorDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerDeviceVolumeBehaviorDispatcher(_arg0186, _arg175);
                    reply.writeNoException();
                    return true;
                case 251:
                    List<AudioFocusInfo> _result134 = getFocusStack();
                    reply.writeNoException();
                    reply.writeTypedList(_result134, 1);
                    return true;
                case 252:
                    AudioFocusInfo _arg0187 = (AudioFocusInfo) data.readTypedObject(AudioFocusInfo.CREATOR);
                    IAudioPolicyCallback _arg176 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result135 = sendFocusLoss(_arg0187, _arg176);
                    reply.writeNoException();
                    reply.writeBoolean(_result135);
                    return true;
                case 253:
                    int[] _arg0188 = data.createIntArray();
                    data.enforceNoDataAvail();
                    addAssistantServicesUids(_arg0188);
                    reply.writeNoException();
                    return true;
                case 254:
                    int[] _arg0189 = data.createIntArray();
                    data.enforceNoDataAvail();
                    removeAssistantServicesUids(_arg0189);
                    reply.writeNoException();
                    return true;
                case 255:
                    int[] _arg0190 = data.createIntArray();
                    data.enforceNoDataAvail();
                    setActiveAssistantServiceUids(_arg0190);
                    reply.writeNoException();
                    return true;
                case 256:
                    int[] _result136 = getAssistantServicesUids();
                    reply.writeNoException();
                    reply.writeIntArray(_result136);
                    return true;
                case 257:
                    int[] _result137 = getActiveAssistantServiceUids();
                    reply.writeNoException();
                    reply.writeIntArray(_result137);
                    return true;
                case 258:
                    boolean _arg0191 = data.readBoolean();
                    IAudioDeviceVolumeDispatcher _arg177 = IAudioDeviceVolumeDispatcher.Stub.asInterface(data.readStrongBinder());
                    String _arg235 = data.readString();
                    AudioDeviceAttributes _arg321 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    List<VolumeInfo> _arg412 = data.createTypedArrayList(VolumeInfo.CREATOR);
                    boolean _arg55 = data.readBoolean();
                    int _arg65 = data.readInt();
                    data.enforceNoDataAvail();
                    registerDeviceVolumeDispatcherForAbsoluteVolume(_arg0191, _arg177, _arg235, _arg321, _arg412, _arg55, _arg65);
                    reply.writeNoException();
                    return true;
                case 259:
                    AudioHalVersionInfo _result138 = getHalVersion();
                    reply.writeNoException();
                    reply.writeTypedObject(_result138, 1);
                    return true;
                case 260:
                    AudioAttributes _arg0192 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    int _arg178 = data.readInt();
                    AudioMixerAttributes _arg236 = (AudioMixerAttributes) data.readTypedObject(AudioMixerAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result139 = setPreferredMixerAttributes(_arg0192, _arg178, _arg236);
                    reply.writeNoException();
                    reply.writeInt(_result139);
                    return true;
                case 261:
                    AudioAttributes _arg0193 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    int _arg179 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result140 = clearPreferredMixerAttributes(_arg0193, _arg179);
                    reply.writeNoException();
                    reply.writeInt(_result140);
                    return true;
                case TRANSACTION_registerPreferredMixerAttributesDispatcher /* 262 */:
                    IPreferredMixerAttributesDispatcher _arg0194 = IPreferredMixerAttributesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerPreferredMixerAttributesDispatcher(_arg0194);
                    reply.writeNoException();
                    return true;
                case 263:
                    IPreferredMixerAttributesDispatcher _arg0195 = IPreferredMixerAttributesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterPreferredMixerAttributesDispatcher(_arg0195);
                    return true;
                case TRANSACTION_supportsBluetoothVariableLatency /* 264 */:
                    boolean _result141 = supportsBluetoothVariableLatency();
                    reply.writeNoException();
                    reply.writeBoolean(_result141);
                    return true;
                case TRANSACTION_setBluetoothVariableLatencyEnabled /* 265 */:
                    boolean _arg0196 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBluetoothVariableLatencyEnabled(_arg0196);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isBluetoothVariableLatencyEnabled /* 266 */:
                    boolean _result142 = isBluetoothVariableLatencyEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result142);
                    return true;
                case TRANSACTION_registerLoudnessCodecUpdatesDispatcher /* 267 */:
                    ILoudnessCodecUpdatesDispatcher _arg0197 = ILoudnessCodecUpdatesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerLoudnessCodecUpdatesDispatcher(_arg0197);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_unregisterLoudnessCodecUpdatesDispatcher /* 268 */:
                    ILoudnessCodecUpdatesDispatcher _arg0198 = ILoudnessCodecUpdatesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterLoudnessCodecUpdatesDispatcher(_arg0198);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_startLoudnessCodecUpdates /* 269 */:
                    int _arg0199 = data.readInt();
                    data.enforceNoDataAvail();
                    startLoudnessCodecUpdates(_arg0199);
                    return true;
                case TRANSACTION_stopLoudnessCodecUpdates /* 270 */:
                    int _arg0200 = data.readInt();
                    data.enforceNoDataAvail();
                    stopLoudnessCodecUpdates(_arg0200);
                    return true;
                case TRANSACTION_addLoudnessCodecInfo /* 271 */:
                    int _arg0201 = data.readInt();
                    int _arg180 = data.readInt();
                    LoudnessCodecInfo _arg237 = (LoudnessCodecInfo) data.readTypedObject(LoudnessCodecInfo.CREATOR);
                    data.enforceNoDataAvail();
                    addLoudnessCodecInfo(_arg0201, _arg180, _arg237);
                    return true;
                case TRANSACTION_removeLoudnessCodecInfo /* 272 */:
                    int _arg0202 = data.readInt();
                    LoudnessCodecInfo _arg181 = (LoudnessCodecInfo) data.readTypedObject(LoudnessCodecInfo.CREATOR);
                    data.enforceNoDataAvail();
                    removeLoudnessCodecInfo(_arg0202, _arg181);
                    return true;
                case TRANSACTION_getLoudnessParams /* 273 */:
                    LoudnessCodecInfo _arg0203 = (LoudnessCodecInfo) data.readTypedObject(LoudnessCodecInfo.CREATOR);
                    data.enforceNoDataAvail();
                    PersistableBundle _result143 = getLoudnessParams(_arg0203);
                    reply.writeNoException();
                    reply.writeTypedObject(_result143, 1);
                    return true;
                case TRANSACTION_setFadeManagerConfigurationForFocusLoss /* 274 */:
                    FadeManagerConfiguration _arg0204 = (FadeManagerConfiguration) data.readTypedObject(FadeManagerConfiguration.CREATOR);
                    data.enforceNoDataAvail();
                    int _result144 = setFadeManagerConfigurationForFocusLoss(_arg0204);
                    reply.writeNoException();
                    reply.writeInt(_result144);
                    return true;
                case TRANSACTION_clearFadeManagerConfigurationForFocusLoss /* 275 */:
                    int _result145 = clearFadeManagerConfigurationForFocusLoss();
                    reply.writeNoException();
                    reply.writeInt(_result145);
                    return true;
                case TRANSACTION_getFadeManagerConfigurationForFocusLoss /* 276 */:
                    FadeManagerConfiguration _result146 = getFadeManagerConfigurationForFocusLoss();
                    reply.writeNoException();
                    reply.writeTypedObject(_result146, 1);
                    return true;
                case TRANSACTION_shouldNotificationSoundPlay /* 277 */:
                    AudioAttributes _arg0205 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result147 = shouldNotificationSoundPlay(_arg0205);
                    reply.writeNoException();
                    reply.writeBoolean(_result147);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
        public static class Proxy implements IAudioService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.media.IAudioService
            public int trackPlayer(PlayerBase.PlayerIdCard pic) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(pic, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playerAttributes(int piid, AudioAttributes attr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    _data.writeTypedObject(attr, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playerEvent(int piid, int event, int eventId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    _data.writeInt(event);
                    _data.writeInt(eventId);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void releasePlayer(int piid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int trackRecorder(IBinder recorder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(recorder);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void recorderEvent(int riid, int event) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(riid);
                    _data.writeInt(event);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void releaseRecorder(int riid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(riid);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playerSessionId(int piid, int sessionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    _data.writeInt(sessionId);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void portEvent(int portId, int event, PersistableBundle extras) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(portId);
                    _data.writeInt(event);
                    _data.writeTypedObject(extras, 0);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustStreamVolume(int streamType, int direction, int flags, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustStreamVolumeWithAttribution(int streamType, int direction, int flags, String callingPackage, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setStreamVolume(int streamType, int index, int flags, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(index);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setStreamVolumeWithAttribution(int streamType, int index, int flags, String callingPackage, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(index);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setDeviceVolume(VolumeInfo vi, AudioDeviceAttributes ada, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(vi, 0);
                    _data.writeTypedObject(ada, 0);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public VolumeInfo getDeviceVolume(VolumeInfo vi, AudioDeviceAttributes ada, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(vi, 0);
                    _data.writeTypedObject(ada, 0);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    VolumeInfo _result = (VolumeInfo) _reply.readTypedObject(VolumeInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void handleVolumeKey(KeyEvent event, boolean isOnTv, String callingPackage, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(event, 0);
                    _data.writeBoolean(isOnTv);
                    _data.writeString(callingPackage);
                    _data.writeString(caller);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isStreamMute(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void forceRemoteSubmixFullVolume(boolean startForcing, IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(startForcing);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isMasterMute() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMasterMute(boolean mute, int flags, String callingPackage, int userId, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(mute);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    _data.writeInt(userId);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamVolume(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getBleCgVolume() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getLastHfpScoVolume() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int rescaleCgVolumeIndexToHfpVolumeIndex(int index) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(index);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamMinVolume(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamMaxVolume(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<android.media.audiopolicy.AudioVolumeGroup> getAudioVolumeGroups() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    List<android.media.audiopolicy.AudioVolumeGroup> _result = _reply.createTypedArrayList(android.media.audiopolicy.AudioVolumeGroup.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setVolumeGroupVolumeIndex(int groupId, int index, int flags, String callingPackage, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    _data.writeInt(index);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getVolumeGroupVolumeIndex(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getVolumeGroupMaxVolumeIndex(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getVolumeGroupMinVolumeIndex(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getLastAudibleVolumeForVolumeGroup(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isVolumeGroupMuted(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustVolumeGroupVolume(int groupId, int direction, int flags, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getLastAudibleStreamVolume(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSupportedSystemUsages(int[] systemUsages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(systemUsages);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getSupportedSystemUsages() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<android.media.audiopolicy.AudioProductStrategy> getAudioProductStrategies() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    List<android.media.audiopolicy.AudioProductStrategy> _result = _reply.createTypedArrayList(android.media.audiopolicy.AudioProductStrategy.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isMicrophoneMuted() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isUltrasoundSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHotwordStreamSupported(boolean lookbackAudio) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(lookbackAudio);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMicrophoneMute(boolean on, String callingPackage, int userId, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    _data.writeString(callingPackage);
                    _data.writeInt(userId);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMicrophoneMuteFromSwitch(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(43, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setRingerModeExternal(int ringerMode, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(ringerMode);
                    _data.writeString(caller);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setRingerModeInternal(int ringerMode, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(ringerMode);
                    _data.writeString(caller);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getRingerModeExternal() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getRingerModeInternal() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isValidRingerMode(int ringerMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(ringerMode);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setVibrateSetting(int vibrateType, int vibrateSetting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(vibrateType);
                    _data.writeInt(vibrateSetting);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getVibrateSetting(int vibrateType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(vibrateType);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean shouldVibrate(int vibrateType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(vibrateType);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMode(int mode, IBinder cb, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeStrongBinder(cb);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playSoundEffect(int effectType, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(effectType);
                    _data.writeInt(userId);
                    this.mRemote.transact(54, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playSoundEffectVolume(int effectType, float volume) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(effectType);
                    _data.writeFloat(volume);
                    this.mRemote.transact(55, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean loadSoundEffects() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unloadSoundEffects() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(57, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void reloadAudioSettings() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(58, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public Map getSurroundFormats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List getReportedSurroundFormats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setSurroundFormatEnabled(int audioFormat, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(audioFormat);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSurroundFormatEnabled(int audioFormat) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(audioFormat);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setEncodedSurroundMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getEncodedSurroundMode(int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSpeakerphoneOn(IBinder cb, boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    _data.writeBoolean(on);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSpeakerphoneOn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setBluetoothScoOn(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setA2dpSuspended(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setLeAudioSuspended(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothScoOn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothLeCgOn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setBluetoothA2dpOn(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothA2dpOn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int requestAudioFocus(AudioAttributes aa, int durationHint, IBinder cb, IAudioFocusDispatcher fd, String clientId, String callingPackageName, String attributionTag, int flags, IAudioPolicyCallback pcb, int sdk) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(durationHint);
                    _data.writeStrongBinder(cb);
                    _data.writeStrongInterface(fd);
                    _data.writeString(clientId);
                    _data.writeString(callingPackageName);
                    _data.writeString(attributionTag);
                    _data.writeInt(flags);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(sdk);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int abandonAudioFocus(IAudioFocusDispatcher fd, String clientId, AudioAttributes aa, String callingPackageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(fd);
                    _data.writeString(clientId);
                    _data.writeTypedObject(aa, 0);
                    _data.writeString(callingPackageName);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterAudioFocusClient(String clientId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(clientId);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getCurrentAudioFocus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void startBluetoothSco(IBinder cb, int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void startBluetoothScoVirtualCall(IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void stopBluetoothSco(IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void forceVolumeControlStream(int streamType, IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setRingtonePlayer(IRingtonePlayer player) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(player);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public IRingtonePlayer getRingtonePlayer() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                    IRingtonePlayer _result = IRingtonePlayer.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getUiSoundsStreamType() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List getIndependentStreamTypes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamTypeAlias(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isVolumeControlUsingVolumeGroups() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerStreamAliasingDispatcher(IStreamAliasingDispatcher isad, boolean register) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(isad);
                    _data.writeBoolean(register);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setNotifAliasRingForTest(boolean alias) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(alias);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setWiredDeviceConnectionState(AudioDeviceAttributes aa, int state, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(state);
                    _data.writeString(caller);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setIPDeviceConnectionState(AudioDeviceAttributes aa, int state, String caller, IBinder cb, boolean suppressNoisyIntent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(state);
                    _data.writeString(caller);
                    _data.writeStrongBinder(cb);
                    _data.writeBoolean(suppressNoisyIntent);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void handleBluetoothA2dpActiveDeviceChange(BluetoothDevice device, int state, int profile, boolean suppressNoisyIntent, int a2dpVolume) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(state);
                    _data.writeInt(profile);
                    _data.writeBoolean(suppressNoisyIntent);
                    _data.writeInt(a2dpVolume);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public AudioRoutesInfo startWatchingRoutes(IAudioRoutesObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    AudioRoutesInfo _result = (AudioRoutesInfo) _reply.readTypedObject(AudioRoutesInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCameraSoundForced() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setVolumeController(IVolumeController controller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public IVolumeController getVolumeController() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    IVolumeController _result = IVolumeController.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void notifyVolumeControllerVisible(IVolumeController controller, boolean visible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    _data.writeBoolean(visible);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isStreamAffectedByRingerMode(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isStreamAffectedByMute(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isStreamMutableByUi(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void disableSafeMediaVolume(String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void lowerVolumeToRs1(String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(102, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public float getOutputRs2UpperBound() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setOutputRs2UpperBound(float rs2Value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(rs2Value);
                    this.mRemote.transact(104, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public float getCsd() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setCsd(float csd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(csd);
                    this.mRemote.transact(106, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void forceUseFrameworkMel(boolean useFrameworkMel) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(useFrameworkMel);
                    this.mRemote.transact(107, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void forceComputeCsdOnAllDevices(boolean computeCsdOnAllDevices) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(computeCsdOnAllDevices);
                    this.mRemote.transact(108, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCsdEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCsdAsAFeatureAvailable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCsdAsAFeatureEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setCsdAsAFeatureEnabled(boolean csdToggleValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(csdToggleValue);
                    this.mRemote.transact(112, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setBluetoothAudioDeviceCategory_legacy(String address, boolean isBle, int deviceCategory) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeBoolean(isBle);
                    _data.writeInt(deviceCategory);
                    this.mRemote.transact(113, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getBluetoothAudioDeviceCategory_legacy(String address, boolean isBle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeBoolean(isBle);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setBluetoothAudioDeviceCategory(String address, int deviceCategory) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeInt(deviceCategory);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getBluetoothAudioDeviceCategory(String address) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothAudioDeviceCategoryFixed(String address) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setHdmiSystemAudioSupported(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHdmiSystemAudioSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String registerAudioPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb, boolean hasFocusListener, boolean isFocusPolicy, boolean isTestFocusPolicy, boolean isVolumeController, IMediaProjection projection, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(policyConfig, 0);
                    _data.writeStrongInterface(pcb);
                    _data.writeBoolean(hasFocusListener);
                    _data.writeBoolean(isFocusPolicy);
                    _data.writeBoolean(isTestFocusPolicy);
                    _data.writeBoolean(isVolumeController);
                    _data.writeStrongInterface(projection);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterAudioPolicyAsync(IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(121, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<android.media.audiopolicy.AudioMix> getRegisteredPolicyMixes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                    List<android.media.audiopolicy.AudioMix> _result = _reply.createTypedArrayList(android.media.audiopolicy.AudioMix.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterAudioPolicy(IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int addMixForPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(policyConfig, 0);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removeMixForPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(policyConfig, 0);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int updateMixingRulesForPolicy(android.media.audiopolicy.AudioMix[] mixesToUpdate, AudioMixingRule[] updatedMixingRules, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedArray(mixesToUpdate, 0);
                    _data.writeTypedArray(updatedMixingRules, 0);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setFocusPropertiesForPolicy(int duckingBehavior, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(duckingBehavior);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setVolumePolicy(VolumePolicy policy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(policy, 0);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean hasRegisteredDynamicPolicy() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(129, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerRecordingCallback(IRecordingConfigDispatcher rcdb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(rcdb);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterRecordingCallback(IRecordingConfigDispatcher rcdb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(rcdb);
                    this.mRemote.transact(131, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioRecordingConfiguration> getActiveRecordingConfigurations() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                    List<AudioRecordingConfiguration> _result = _reply.createTypedArrayList(AudioRecordingConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerPlaybackCallback(IPlaybackConfigDispatcher pcdb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcdb);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterPlaybackCallback(IPlaybackConfigDispatcher pcdb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcdb);
                    this.mRemote.transact(134, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioPlaybackConfiguration> getActivePlaybackConfigurations() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                    List<AudioPlaybackConfiguration> _result = _reply.createTypedArrayList(AudioPlaybackConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getFocusRampTimeMs(int focusGain, AudioAttributes attr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(focusGain);
                    _data.writeTypedObject(attr, 0);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int dispatchFocusChange(AudioFocusInfo afi, int focusChange, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(afi, 0);
                    _data.writeInt(focusChange);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int dispatchFocusChangeWithFade(AudioFocusInfo afi, int focusChange, IAudioPolicyCallback pcb, List<AudioFocusInfo> otherActiveAfis, FadeManagerConfiguration transientFadeMgrConfig) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(afi, 0);
                    _data.writeInt(focusChange);
                    _data.writeStrongInterface(pcb);
                    _data.writeTypedList(otherActiveAfis, 0);
                    _data.writeTypedObject(transientFadeMgrConfig, 0);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playerHasOpPlayAudio(int piid, boolean hasOpPlayAudio) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    _data.writeBoolean(hasOpPlayAudio);
                    this.mRemote.transact(139, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void handleBluetoothActiveDeviceChanged(BluetoothDevice newDevice, BluetoothDevice previousDevice, BluetoothProfileConnectionInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(newDevice, 0);
                    _data.writeTypedObject(previousDevice, 0);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(140, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setFocusRequestResultFromExtPolicy(AudioFocusInfo afi, int requestResult, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(afi, 0);
                    _data.writeInt(requestResult);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(141, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerAudioServerStateDispatcher(IAudioServerStateDispatcher asd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(asd);
                    this.mRemote.transact(142, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterAudioServerStateDispatcher(IAudioServerStateDispatcher asd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(asd);
                    this.mRemote.transact(143, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isAudioServerRunning() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setUidDeviceAffinity(IAudioPolicyCallback pcb, int uid, int[] deviceTypes, String[] deviceAddresses) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(uid);
                    _data.writeIntArray(deviceTypes);
                    _data.writeStringArray(deviceAddresses);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removeUidDeviceAffinity(IAudioPolicyCallback pcb, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(uid);
                    this.mRemote.transact(146, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setUserIdDeviceAffinity(IAudioPolicyCallback pcb, int userId, int[] deviceTypes, String[] deviceAddresses) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(userId);
                    _data.writeIntArray(deviceTypes);
                    _data.writeStringArray(deviceAddresses);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removeUserIdDeviceAffinity(IAudioPolicyCallback pcb, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(userId);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean hasHapticChannels(Uri uri) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uri, 0);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCallScreeningModeSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setPreferredDevicesForStrategy(int strategy, List<AudioDeviceAttributes> devices) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    _data.writeTypedList(devices, 0);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removePreferredDevicesForStrategy(int strategy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getPreferredDevicesForStrategy(int strategy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    this.mRemote.transact(153, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setDeviceAsNonDefaultForStrategy(int strategy, AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(154, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removeDeviceAsNonDefaultForStrategy(int strategy, AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(155, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getNonDefaultDevicesForStrategy(int strategy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    this.mRemote.transact(156, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getDevicesForAttributes(AudioAttributes attributes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributes, 0);
                    this.mRemote.transact(157, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getDevicesForAttributesUnprotected(AudioAttributes attributes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributes, 0);
                    this.mRemote.transact(158, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void addOnDevicesForAttributesChangedListener(AudioAttributes attributes, IDevicesForAttributesCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributes, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(159, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void removeOnDevicesForAttributesChangedListener(IDevicesForAttributesCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(160, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setAllowedCapturePolicy(int capturePolicy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(capturePolicy);
                    this.mRemote.transact(161, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getAllowedCapturePolicy() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(162, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(163, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(164, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(165, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(166, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setRttEnabled(boolean rttEnabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(rttEnabled);
                    this.mRemote.transact(167, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setDeviceVolumeBehavior(AudioDeviceAttributes device, int deviceVolumeBehavior, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(deviceVolumeBehavior);
                    _data.writeString(pkgName);
                    this.mRemote.transact(168, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getDeviceVolumeBehavior(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(169, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setParameters(String keyValuePairs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keyValuePairs);
                    this.mRemote.transact(170, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String getParameters(String keyValuePairs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keyValuePairs);
                    this.mRemote.transact(171, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setStreamVolumePermission() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(172, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void cacheBinauralRecordParameters(String kvpairs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(kvpairs);
                    this.mRemote.transact(173, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void oplusRegisterModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(174, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMultiAudioFocusEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(175, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void cacheParameters(String keyValuePairs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keyValuePairs);
                    this.mRemote.transact(176, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setPreferredDevicesForCapturePreset(int capturePreset, List<AudioDeviceAttributes> devices) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(capturePreset);
                    _data.writeTypedList(devices, 0);
                    this.mRemote.transact(177, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int clearPreferredDevicesForCapturePreset(int capturePreset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(capturePreset);
                    this.mRemote.transact(178, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getPreferredDevicesForCapturePreset(int capturePreset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(capturePreset);
                    this.mRemote.transact(179, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(180, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(181, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeTypedObject(userHandle, 0);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(182, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustSuggestedStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeTypedObject(userHandle, 0);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(183, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeTypedObject(userHandle, 0);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(184, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustVolume(int direction, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    this.mRemote.transact(185, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustSuggestedStreamVolume(int direction, int suggestedStreamType, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(direction);
                    _data.writeInt(suggestedStreamType);
                    _data.writeInt(flags);
                    this.mRemote.transact(186, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isMusicActive(boolean remotely) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(remotely);
                    this.mRemote.transact(187, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getDeviceMaskForStream(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(188, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getAvailableCommunicationDeviceIds() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(189, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setCommunicationDevice(IBinder cb, int portId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    _data.writeInt(portId);
                    this.mRemote.transact(190, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getCommunicationDevice() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(191, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(192, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(193, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean areNavigationRepeatSoundEffectsEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(194, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setNavigationRepeatSoundEffectsEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(195, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHomeSoundEffectEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(196, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setHomeSoundEffectEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(197, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setAdditionalOutputDeviceDelay(AudioDeviceAttributes device, long delayMillis) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeLong(delayMillis);
                    this.mRemote.transact(198, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getAdditionalOutputDeviceDelay(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(199, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getMaxAdditionalOutputDeviceDelay(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(200, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int requestAudioFocusForTest(AudioAttributes aa, int durationHint, IBinder cb, IAudioFocusDispatcher fd, String clientId, String callingPackageName, int flags, int uid, int sdk) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(durationHint);
                    _data.writeStrongBinder(cb);
                    _data.writeStrongInterface(fd);
                    _data.writeString(clientId);
                    _data.writeString(callingPackageName);
                    _data.writeInt(flags);
                    _data.writeInt(uid);
                    _data.writeInt(sdk);
                    this.mRemote.transact(201, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int abandonAudioFocusForTest(IAudioFocusDispatcher fd, String clientId, AudioAttributes aa, String callingPackageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(fd);
                    _data.writeString(clientId);
                    _data.writeTypedObject(aa, 0);
                    _data.writeString(callingPackageName);
                    this.mRemote.transact(202, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getFadeOutDurationOnFocusLossMillis(AudioAttributes aa) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    this.mRemote.transact(203, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List getFocusDuckedUidsForTest() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(204, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getFocusFadeOutDurationForTest() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(205, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getFocusUnmuteDelayAfterFadeOutForTest() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getFocusUnmuteDelayAfterFadeOutForTest, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean enterAudioFocusFreezeForTest(IBinder cb, int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(207, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean exitAudioFocusFreezeForTest(IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(208, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(209, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(210, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getSpatializerImmersiveAudioLevel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(211, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSpatializerEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isSpatializerEnabled, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSpatializerAvailable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isSpatializerAvailable, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSpatializerAvailableForDevice(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(Stub.TRANSACTION_isSpatializerAvailableForDevice, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean hasHeadTracker(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(Stub.TRANSACTION_hasHeadTracker, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setHeadTrackerEnabled(boolean enabled, AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(Stub.TRANSACTION_setHeadTrackerEnabled, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHeadTrackerEnabled(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(Stub.TRANSACTION_isHeadTrackerEnabled, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHeadTrackerAvailable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isHeadTrackerAvailable, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerSpatializerHeadTrackerAvailableCallback(ISpatializerHeadTrackerAvailableCallback cb, boolean register) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    _data.writeBoolean(register);
                    this.mRemote.transact(Stub.TRANSACTION_registerSpatializerHeadTrackerAvailableCallback, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSpatializerEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(Stub.TRANSACTION_setSpatializerEnabled, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean canBeSpatialized(AudioAttributes aa, AudioFormat af) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeTypedObject(af, 0);
                    this.mRemote.transact(Stub.TRANSACTION_canBeSpatialized, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerSpatializerCallback(ISpatializerCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(Stub.TRANSACTION_registerSpatializerCallback, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterSpatializerCallback(ISpatializerCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterSpatializerCallback, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(224, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterSpatializerHeadTrackingCallback, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(226, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterHeadToSoundstagePoseCallback, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getSpatializerCompatibleAudioDevices() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(228, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void addSpatializerCompatibleAudioDevice(AudioDeviceAttributes ada) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(ada, 0);
                    this.mRemote.transact(229, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void removeSpatializerCompatibleAudioDevice(AudioDeviceAttributes ada) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(ada, 0);
                    this.mRemote.transact(Stub.TRANSACTION_removeSpatializerCompatibleAudioDevice, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setDesiredHeadTrackingMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(Stub.TRANSACTION_setDesiredHeadTrackingMode, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getDesiredHeadTrackingMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getDesiredHeadTrackingMode, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getSupportedHeadTrackingModes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(233, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getActualHeadTrackingMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getActualHeadTrackingMode, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSpatializerGlobalTransform(float[] transform) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloatArray(transform);
                    this.mRemote.transact(Stub.TRANSACTION_setSpatializerGlobalTransform, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void recenterHeadTracker() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_recenterHeadTracker, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSpatializerParameter(int key, byte[] value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(key);
                    _data.writeByteArray(value);
                    this.mRemote.transact(Stub.TRANSACTION_setSpatializerParameter, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void getSpatializerParameter(int key, byte[] value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(key);
                    _data.writeByteArray(value);
                    this.mRemote.transact(Stub.TRANSACTION_getSpatializerParameter, _data, _reply, 0);
                    _reply.readException();
                    _reply.readByteArray(value);
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getSpatializerOutput() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(239, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerSpatializerOutputCallback(ISpatializerOutputCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(240, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterSpatializerOutputCallback(ISpatializerOutputCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(241, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isVolumeFixed() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(242, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public VolumeInfo getDefaultVolumeInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(243, _data, _reply, 0);
                    _reply.readException();
                    VolumeInfo _result = (VolumeInfo) _reply.readTypedObject(VolumeInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isPstnCallAudioInterceptable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(244, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void muteAwaitConnection(int[] usagesToMute, AudioDeviceAttributes dev, long timeOutMs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(usagesToMute);
                    _data.writeTypedObject(dev, 0);
                    _data.writeLong(timeOutMs);
                    this.mRemote.transact(245, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void cancelMuteAwaitConnection(AudioDeviceAttributes dev) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(dev, 0);
                    this.mRemote.transact(246, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public AudioDeviceAttributes getMutingExpectedDevice() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(247, _data, _reply, 0);
                    _reply.readException();
                    AudioDeviceAttributes _result = (AudioDeviceAttributes) _reply.readTypedObject(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerMuteAwaitConnectionDispatcher(IMuteAwaitConnectionCallback cb, boolean register) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    _data.writeBoolean(register);
                    this.mRemote.transact(248, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setTestDeviceConnectionState(AudioDeviceAttributes device, boolean connected) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeBoolean(connected);
                    this.mRemote.transact(249, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerDeviceVolumeBehaviorDispatcher(boolean register, IDeviceVolumeBehaviorDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(register);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(250, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioFocusInfo> getFocusStack() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(251, _data, _reply, 0);
                    _reply.readException();
                    List<AudioFocusInfo> _result = _reply.createTypedArrayList(AudioFocusInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean sendFocusLoss(AudioFocusInfo focusLoser, IAudioPolicyCallback apcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(focusLoser, 0);
                    _data.writeStrongInterface(apcb);
                    this.mRemote.transact(252, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void addAssistantServicesUids(int[] assistantUID) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(assistantUID);
                    this.mRemote.transact(253, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void removeAssistantServicesUids(int[] assistantUID) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(assistantUID);
                    this.mRemote.transact(254, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setActiveAssistantServiceUids(int[] activeUids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(activeUids);
                    this.mRemote.transact(255, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getAssistantServicesUids() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(256, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getActiveAssistantServiceUids() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(257, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerDeviceVolumeDispatcherForAbsoluteVolume(boolean register, IAudioDeviceVolumeDispatcher cb, String packageName, AudioDeviceAttributes device, List<VolumeInfo> volumes, boolean handlesvolumeAdjustment, int volumeBehavior) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(register);
                    _data.writeStrongInterface(cb);
                    _data.writeString(packageName);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedList(volumes, 0);
                    _data.writeBoolean(handlesvolumeAdjustment);
                    _data.writeInt(volumeBehavior);
                    this.mRemote.transact(258, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public AudioHalVersionInfo getHalVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(259, _data, _reply, 0);
                    _reply.readException();
                    AudioHalVersionInfo _result = (AudioHalVersionInfo) _reply.readTypedObject(AudioHalVersionInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setPreferredMixerAttributes(AudioAttributes aa, int portId, AudioMixerAttributes mixerAttributes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(portId);
                    _data.writeTypedObject(mixerAttributes, 0);
                    this.mRemote.transact(260, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int clearPreferredMixerAttributes(AudioAttributes aa, int portId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(portId);
                    this.mRemote.transact(261, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(Stub.TRANSACTION_registerPreferredMixerAttributesDispatcher, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(263, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean supportsBluetoothVariableLatency() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_supportsBluetoothVariableLatency, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setBluetoothVariableLatencyEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(Stub.TRANSACTION_setBluetoothVariableLatencyEnabled, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothVariableLatencyEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isBluetoothVariableLatencyEnabled, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(Stub.TRANSACTION_registerLoudnessCodecUpdatesDispatcher, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterLoudnessCodecUpdatesDispatcher, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void startLoudnessCodecUpdates(int sessionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(sessionId);
                    this.mRemote.transact(Stub.TRANSACTION_startLoudnessCodecUpdates, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void stopLoudnessCodecUpdates(int sessionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(sessionId);
                    this.mRemote.transact(Stub.TRANSACTION_stopLoudnessCodecUpdates, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void addLoudnessCodecInfo(int sessionId, int mediaCodecHash, LoudnessCodecInfo codecInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(sessionId);
                    _data.writeInt(mediaCodecHash);
                    _data.writeTypedObject(codecInfo, 0);
                    this.mRemote.transact(Stub.TRANSACTION_addLoudnessCodecInfo, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void removeLoudnessCodecInfo(int sessionId, LoudnessCodecInfo codecInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(sessionId);
                    _data.writeTypedObject(codecInfo, 0);
                    this.mRemote.transact(Stub.TRANSACTION_removeLoudnessCodecInfo, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public PersistableBundle getLoudnessParams(LoudnessCodecInfo codecInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(codecInfo, 0);
                    this.mRemote.transact(Stub.TRANSACTION_getLoudnessParams, _data, _reply, 0);
                    _reply.readException();
                    PersistableBundle _result = (PersistableBundle) _reply.readTypedObject(PersistableBundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setFadeManagerConfigurationForFocusLoss(FadeManagerConfiguration fmcForFocusLoss) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(fmcForFocusLoss, 0);
                    this.mRemote.transact(Stub.TRANSACTION_setFadeManagerConfigurationForFocusLoss, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int clearFadeManagerConfigurationForFocusLoss() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_clearFadeManagerConfigurationForFocusLoss, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public FadeManagerConfiguration getFadeManagerConfigurationForFocusLoss() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getFadeManagerConfigurationForFocusLoss, _data, _reply, 0);
                    _reply.readException();
                    FadeManagerConfiguration _result = (FadeManagerConfiguration) _reply.readTypedObject(FadeManagerConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean shouldNotificationSoundPlay(AudioAttributes aa) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    this.mRemote.transact(Stub.TRANSACTION_shouldNotificationSoundPlay, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        protected void setDeviceVolume_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_setDeviceVolume, getCallingPid(), getCallingUid());
        }

        protected void getDeviceVolume_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getDeviceVolume, getCallingPid(), getCallingUid());
        }

        protected void setMasterMute_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getAudioVolumeGroups_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getAudioVolumeGroups, getCallingPid(), getCallingUid());
        }

        protected void setVolumeGroupVolumeIndex_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_setVolumeGroupVolumeIndex, getCallingPid(), getCallingUid());
        }

        protected void getVolumeGroupVolumeIndex_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getVolumeGroupVolumeIndex, getCallingPid(), getCallingUid());
        }

        protected void getVolumeGroupMaxVolumeIndex_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getVolumeGroupMaxVolumeIndex, getCallingPid(), getCallingUid());
        }

        protected void getVolumeGroupMinVolumeIndex_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getVolumeGroupMinVolumeIndex, getCallingPid(), getCallingUid());
        }

        protected void getLastAudibleVolumeForVolumeGroup_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.QUERY_AUDIO_STATE", getCallingPid(), getCallingUid());
        }

        protected void getLastAudibleStreamVolume_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.QUERY_AUDIO_STATE", getCallingPid(), getCallingUid());
        }

        protected void setSupportedSystemUsages_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getSupportedSystemUsages_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getAudioProductStrategies_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void isUltrasoundSupported_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.ACCESS_ULTRASOUND", getCallingPid(), getCallingUid());
        }

        protected void isHotwordStreamSupported_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.CAPTURE_AUDIO_HOTWORD", getCallingPid(), getCallingUid());
        }

        protected void setEncodedSurroundMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.WRITE_SETTINGS", getCallingPid(), getCallingUid());
        }

        protected void setA2dpSuspended_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.BLUETOOTH_STACK", getCallingPid(), getCallingUid());
        }

        protected void setLeAudioSuspended_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.BLUETOOTH_STACK", getCallingPid(), getCallingUid());
        }

        private boolean onTransact$requestAudioFocus$(Parcel data, Parcel reply) throws RemoteException {
            AudioAttributes _arg0 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
            int _arg1 = data.readInt();
            IBinder _arg2 = data.readStrongBinder();
            IAudioFocusDispatcher _arg3 = IAudioFocusDispatcher.Stub.asInterface(data.readStrongBinder());
            String _arg4 = data.readString();
            String _arg5 = data.readString();
            String _arg6 = data.readString();
            int _arg7 = data.readInt();
            IAudioPolicyCallback _arg8 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
            int _arg9 = data.readInt();
            data.enforceNoDataAvail();
            int _result = requestAudioFocus(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        protected void setRingtonePlayer_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.REMOTE_AUDIO_PLAYBACK", getCallingPid(), getCallingUid());
        }

        protected void getIndependentStreamTypes_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void getStreamTypeAlias_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void isVolumeControlUsingVolumeGroups_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void registerStreamAliasingDispatcher_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void setNotifAliasRingForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void setWiredDeviceConnectionState_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getOutputRs2UpperBound_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void setOutputRs2UpperBound_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void getCsd_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void setCsd_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void forceUseFrameworkMel_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void forceComputeCsdOnAllDevices_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void isCsdEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void isCsdAsAFeatureAvailable_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void isCsdAsAFeatureEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void setCsdAsAFeatureEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void setBluetoothAudioDeviceCategory_legacy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void getBluetoothAudioDeviceCategory_legacy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void setBluetoothAudioDeviceCategory_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void getBluetoothAudioDeviceCategory_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void isBluetoothAudioDeviceCategoryFixed_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void updateMixingRulesForPolicy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void dispatchFocusChangeWithFade_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void handleBluetoothActiveDeviceChanged_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.BLUETOOTH_STACK", getCallingPid(), getCallingUid());
        }

        protected void setPreferredDevicesForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void removePreferredDevicesForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getPreferredDevicesForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void setDeviceAsNonDefaultForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void removeDeviceAsNonDefaultForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getNonDefaultDevicesForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void setDeviceVolumeBehavior_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_setDeviceVolumeBehavior, getCallingPid(), getCallingUid());
        }

        protected void getDeviceVolumeBehavior_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getDeviceVolumeBehavior, getCallingPid(), getCallingUid());
        }

        protected void setMultiAudioFocusEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void clearPreferredDevicesForCapturePreset_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getPreferredDevicesForCapturePreset_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        private boolean onTransact$requestAudioFocusForTest$(Parcel data, Parcel reply) throws RemoteException {
            AudioAttributes _arg0 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
            int _arg1 = data.readInt();
            IBinder _arg2 = data.readStrongBinder();
            IAudioFocusDispatcher _arg3 = IAudioFocusDispatcher.Stub.asInterface(data.readStrongBinder());
            String _arg4 = data.readString();
            String _arg5 = data.readString();
            int _arg6 = data.readInt();
            int _arg7 = data.readInt();
            int _arg8 = data.readInt();
            data.enforceNoDataAvail();
            int _result = requestAudioFocusForTest(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        protected void getFocusDuckedUidsForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.QUERY_AUDIO_STATE", getCallingPid(), getCallingUid());
        }

        protected void getFocusFadeOutDurationForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.QUERY_AUDIO_STATE", getCallingPid(), getCallingUid());
        }

        protected void getFocusUnmuteDelayAfterFadeOutForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.QUERY_AUDIO_STATE", getCallingPid(), getCallingUid());
        }

        protected void enterAudioFocusFreezeForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void exitAudioFocusFreezeForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void isSpatializerAvailableForDevice_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void hasHeadTracker_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void setHeadTrackerEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void isHeadTrackerEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void setSpatializerEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void registerSpatializerHeadTrackingCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void unregisterSpatializerHeadTrackingCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void registerHeadToSoundstagePoseCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void unregisterHeadToSoundstagePoseCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void getSpatializerCompatibleAudioDevices_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void addSpatializerCompatibleAudioDevice_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void removeSpatializerCompatibleAudioDevice_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void setDesiredHeadTrackingMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void getDesiredHeadTrackingMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void getSupportedHeadTrackingModes_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void getActualHeadTrackingMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void setSpatializerGlobalTransform_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void recenterHeadTracker_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void setSpatializerParameter_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void getSpatializerParameter_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void getSpatializerOutput_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void registerSpatializerOutputCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void unregisterSpatializerOutputCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_DEFAULT_AUDIO_EFFECTS", getCallingPid(), getCallingUid());
        }

        protected void isPstnCallAudioInterceptable_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.CALL_AUDIO_INTERCEPTION", getCallingPid(), getCallingUid());
        }

        protected void getMutingExpectedDevice_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void registerMuteAwaitConnectionDispatcher_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getFocusStack_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void addAssistantServicesUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void removeAssistantServicesUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void setActiveAssistantServiceUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getAssistantServicesUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void getActiveAssistantServiceUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void supportsBluetoothVariableLatency_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void setBluetoothVariableLatencyEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void isBluetoothVariableLatencyEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_ROUTING", getCallingPid(), getCallingUid());
        }

        protected void setFadeManagerConfigurationForFocusLoss_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void clearFadeManagerConfigurationForFocusLoss_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void getFadeManagerConfigurationForFocusLoss_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED", getCallingPid(), getCallingUid());
        }

        protected void shouldNotificationSoundPlay_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.QUERY_AUDIO_STATE", getCallingPid(), getCallingUid());
        }

        public int getMaxTransactionId() {
            return TRANSACTION_getFadeManagerConfigurationForFocusLoss;
        }
    }
}
