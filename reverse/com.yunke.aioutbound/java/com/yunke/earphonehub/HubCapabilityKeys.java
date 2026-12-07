package com.yunke.earphonehub;
public final class HubCapabilityKeys {
    public static final String AUDIO_FORMATS = "audio.formats";
    public static final String AUDIO_SAMPLE_RATE = "audio.sampleRate";
    public static final String BUTTON_EAR_DISTINGUISHABLE = "button.earDistinguishable";
    public static final String BUTTON_GESTURES = "button.gestures";
    public static final com.yunke.earphonehub.HubCapabilityKeys INSTANCE = None;
    public static final String POLICY_LISTEN_DURING_AI_CALL = "policy.listenDuringAiCall";
    public static final String RECORDING_AMBIENT = "recording.ambient";
    public static final String RECORDING_AMBIENT_CHANNELS = "recording.ambient.channels";
    public static final String RECORDING_CALL = "recording.call";
    public static final String RECORDING_CALL_CHANNELS = "recording.call.channels";

    static HubCapabilityKeys()
    {
        com.yunke.earphonehub.HubCapabilityKeys.INSTANCE = new com.yunke.earphonehub.HubCapabilityKeys();
        return;
    }

    private HubCapabilityKeys()
    {
        return;
    }
}
