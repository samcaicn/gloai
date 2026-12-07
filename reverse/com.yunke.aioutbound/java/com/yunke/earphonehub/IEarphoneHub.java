package com.yunke.earphonehub;
public interface IEarphoneHub implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.earphonehub.IEarphoneHub";

    public abstract void abandonButtonFocus(String p0);

    public abstract void closeAudioStream(String p0, int p1);

    public abstract void closeSession(String p0);

    public abstract int getApiVersion();

    public abstract com.yunke.earphonehub.HubAvailability getAvailability(String p0);

    public abstract android.os.Bundle getCapabilities();

    public abstract com.yunke.earphonehub.EarphoneState getState(String p0);

    public abstract com.yunke.earphonehub.StreamResult openAudioStream(String p0, com.yunke.earphonehub.StreamSpec p1);

    public abstract com.yunke.earphonehub.SessionResult openSession(String p0, int p1, String[] p2, com.yunke.earphonehub.IEarphoneHubCallback p3);

    public abstract void releaseRecording(String p0);

    public abstract com.yunke.earphonehub.RequestResult requestButtonFocus(String p0);

    public abstract com.yunke.earphonehub.RequestResult requestRecording(String p0, com.yunke.earphonehub.RecordOptions p1);
}
