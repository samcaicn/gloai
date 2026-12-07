package com.yunke.stream.bean;
public class AudioControlMessage {
    public static final String COMMAND_END = "end";
    public static final String COMMAND_HEARTBEAT = "heartbeat";
    public static final String COMMAND_START = "start";
    private static final String TAG = "AudioControlMessage";
    private String callId;
    private String command;
    private String deviceId;
    private String phoneNumber;
    private String reason;
    private long timestamp;

    public AudioControlMessage()
    {
        this.timestamp = System.currentTimeMillis();
        return;
    }

    public static com.yunke.stream.bean.AudioControlMessage createEnd(String p1, String p2, String p3)
    {
        return com.yunke.stream.bean.AudioControlMessage.createEnd(p1, p2, p3, 0);
    }

    public static com.yunke.stream.bean.AudioControlMessage createEnd(String p2, String p3, String p4, String p5)
    {
        com.yunke.stream.bean.AudioControlMessage v0_1 = new com.yunke.stream.bean.AudioControlMessage();
        v0_1.setCommand("end");
        v0_1.setCallId(p5);
        v0_1.setDeviceId(p2);
        v0_1.setPhoneNumber(p3);
        v0_1.setReason(p4);
        return v0_1;
    }

    public static com.yunke.stream.bean.AudioControlMessage createStart(String p1, String p2)
    {
        return com.yunke.stream.bean.AudioControlMessage.createStart(p1, p2, 0);
    }

    public static com.yunke.stream.bean.AudioControlMessage createStart(String p2, String p3, String p4)
    {
        com.yunke.stream.bean.AudioControlMessage v0_1 = new com.yunke.stream.bean.AudioControlMessage();
        v0_1.setCommand("start");
        v0_1.setCallId(p4);
        v0_1.setDeviceId(p2);
        v0_1.setPhoneNumber(p3);
        v0_1.setReason("通话开始");
        return v0_1;
    }

    public String getCallId()
    {
        return this.callId;
    }

    public String getCommand()
    {
        return this.command;
    }

    public String getDeviceId()
    {
        return this.deviceId;
    }

    public String getPhoneNumber()
    {
        return this.phoneNumber;
    }

    public String getReason()
    {
        return this.reason;
    }

    public long getTimestamp()
    {
        return this.timestamp;
    }

    public void setCallId(String p1)
    {
        this.callId = p1;
        return;
    }

    public void setCommand(String p1)
    {
        this.command = p1;
        return;
    }

    public void setDeviceId(String p1)
    {
        this.deviceId = p1;
        return;
    }

    public void setPhoneNumber(String p1)
    {
        this.phoneNumber = p1;
        return;
    }

    public void setReason(String p1)
    {
        this.reason = p1;
        return;
    }

    public void setTimestamp(long p1)
    {
        this.timestamp = p1;
        return;
    }

    public String toJson()
    {
        try {
            String v0_1 = new org.json.JSONObject();
            v0_1.put("command", this.command);
            String v1_5 = this.callId;
        } catch (org.json.JSONException) {
            return "{}";
        }
        if (v1_5 != null) {
            v0_1.put("callId", v1_5);
        }
        v0_1.put("deviceId", this.deviceId);
        v0_1.put("phoneNumber", this.phoneNumber);
        v0_1.put("reason", this.reason);
        v0_1.put("timestamp", this.timestamp);
        return v0_1.toString();
    }

    public String toString()
    {
        String v0_1 = new StringBuilder("AudioControlMessage{command=\'");
        v0_1.append(this.command);
        v0_1.append("\', deviceId=\'");
        v0_1.append(this.deviceId);
        v0_1.append("\', phoneNumber=\'");
        v0_1.append(this.phoneNumber);
        v0_1.append("\', reason=\'");
        v0_1.append(this.reason);
        v0_1.append("\', timestamp=");
        return androidx.work.impl.f.q(v0_1, this.timestamp, 125);
    }
}
