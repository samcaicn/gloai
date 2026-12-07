package com.yunke.stream.bean;
public class AudioStreamMessage {
    private static final int BITS_PER_SAMPLE = 16;
    public static final String DIRECTION_MIXED = "mixed";
    public static final String DIRECTION_RECV = "recv";
    public static final String DIRECTION_SEND = "send";
    private static final String TAG = "AudioStreamMessage";
    private static final String VERSION = "1.0";
    private String audioData;
    private String audioType;
    private int bitsPerSample;
    private String callId;
    private int channels;
    private String deviceId;
    private String direction;
    private String phoneNumber;
    private int sampleRate;
    private long timestamp;
    private String version;

    public AudioStreamMessage()
    {
        this.version = "1.0";
        this.direction = "mixed";
        this.bitsPerSample = 16;
        return;
    }

    public static com.yunke.stream.bean.AudioStreamMessage create(String p7, String p8, byte[] p9, int p10, int p11)
    {
        return com.yunke.stream.bean.AudioStreamMessage.create(p7, p8, p9, p10, p11, 0, "mixed");
    }

    public static com.yunke.stream.bean.AudioStreamMessage create(String p10, String p11, byte[] p12, int p13, int p14, int p15, int p16, String p17, String p18)
    {
        return com.yunke.stream.bean.AudioStreamMessage.create(p10, p11, p12, p13, p14, p15, p16, p17, p18, 0);
    }

    public static com.yunke.stream.bean.AudioStreamMessage create(String p1, String p2, byte[] p3, int p4, int p5, int p6, int p7, String p8, String p9, String p10)
    {
        com.yunke.stream.bean.AudioStreamMessage v0_1 = new com.yunke.stream.bean.AudioStreamMessage();
        v0_1.setCallId(p10);
        v0_1.setDeviceId(p1);
        v0_1.setPhoneNumber(p2);
        v0_1.setTimestamp(System.currentTimeMillis());
        v0_1.setSampleRate(p6);
        v0_1.setChannels(p7);
        if (p9 == null) {
            p9 = "mixed";
        }
        v0_1.setDirection(p9);
        v0_1.setAudioData(android.util.Base64.encodeToString(p3, p4, p5, 2));
        v0_1.setAudioType(p8);
        return v0_1;
    }

    public static com.yunke.stream.bean.AudioStreamMessage create(String p7, String p8, byte[] p9, int p10, int p11, String p12)
    {
        return com.yunke.stream.bean.AudioStreamMessage.create(p7, p8, p9, p10, p11, 0, p12);
    }

    public static com.yunke.stream.bean.AudioStreamMessage create(String p9, String p10, byte[] p11, int p12, int p13, String p14, String p15)
    {
        return com.yunke.stream.bean.AudioStreamMessage.create(p9, p10, p11, 0, p11.length, p12, p13, p14, p15);
    }

    public String getAudioData()
    {
        return this.audioData;
    }

    public String getAudioType()
    {
        return this.audioType;
    }

    public int getBitsPerSample()
    {
        return this.bitsPerSample;
    }

    public String getCallId()
    {
        return this.callId;
    }

    public int getChannels()
    {
        return this.channels;
    }

    public String getDeviceId()
    {
        return this.deviceId;
    }

    public String getDirection()
    {
        return this.direction;
    }

    public String getPhoneNumber()
    {
        return this.phoneNumber;
    }

    public int getSampleRate()
    {
        return this.sampleRate;
    }

    public long getTimestamp()
    {
        return this.timestamp;
    }

    public String getVersion()
    {
        return this.version;
    }

    public void setAudioData(String p1)
    {
        this.audioData = p1;
        return;
    }

    public void setAudioType(String p1)
    {
        this.audioType = p1;
        return;
    }

    public void setBitsPerSample(int p1)
    {
        this.bitsPerSample = p1;
        return;
    }

    public void setCallId(String p1)
    {
        this.callId = p1;
        return;
    }

    public void setChannels(int p1)
    {
        this.channels = p1;
        return;
    }

    public void setDeviceId(String p1)
    {
        this.deviceId = p1;
        return;
    }

    public void setDirection(String p1)
    {
        this.direction = p1;
        return;
    }

    public void setPhoneNumber(String p1)
    {
        this.phoneNumber = p1;
        return;
    }

    public void setSampleRate(int p1)
    {
        this.sampleRate = p1;
        return;
    }

    public void setTimestamp(long p1)
    {
        this.timestamp = p1;
        return;
    }

    public void setVersion(String p1)
    {
        this.version = p1;
        return;
    }

    public String toJson()
    {
        try {
            String v0_1 = new org.json.JSONObject();
            v0_1.put("version", this.version);
            String v1_9 = this.callId;
        } catch (org.json.JSONException) {
            return "{}";
        }
        if (v1_9 != null) {
            v0_1.put("callId", v1_9);
        }
        v0_1.put("deviceId", this.deviceId);
        v0_1.put("phoneNumber", this.phoneNumber);
        v0_1.put("direction", this.direction);
        v0_1.put("timestamp", this.timestamp);
        v0_1.put("sampleRate", this.sampleRate);
        v0_1.put("channels", this.channels);
        v0_1.put("bitsPerSample", this.bitsPerSample);
        v0_1.put("audioData", this.audioData);
        String v1_8 = this.audioType;
        if (v1_8 != null) {
            v0_1.put("audioType", v1_8);
        }
        return v0_1.toString();
    }

    public String toString()
    {
        int v1_15;
        String v0_1 = new StringBuilder("AudioStreamMessage{version=\'");
        v0_1.append(this.version);
        v0_1.append("\', deviceId=\'");
        v0_1.append(this.deviceId);
        v0_1.append("\', phoneNumber=\'");
        v0_1.append(this.phoneNumber);
        v0_1.append("\', direction=\'");
        v0_1.append(this.direction);
        v0_1.append("\', timestamp=");
        v0_1.append(this.timestamp);
        v0_1.append(", sampleRate=");
        v0_1.append(this.sampleRate);
        v0_1.append(", channels=");
        v0_1.append(this.channels);
        v0_1.append(", bitsPerSample=");
        v0_1.append(this.bitsPerSample);
        v0_1.append(", audioDataLength=");
        int v1_14 = this.audioData;
        if (v1_14 == 0) {
            v1_15 = 0;
        } else {
            v1_15 = v1_14.length();
        }
        return androidx.constraintlayout.core.motion.utils.a.o(v0_1, v1_15, 125);
    }
}
