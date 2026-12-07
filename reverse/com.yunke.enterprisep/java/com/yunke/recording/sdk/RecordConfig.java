package com.yunke.recording.sdk;
public class RecordConfig implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String asrPhraseId;
    private int audioSource;
    private int bitRate;
    private int channels;
    private boolean enableAsr;
    private boolean enableMessageAudioStream;
    private String extraData;
    private String notificationText;
    private String notificationTitle;
    private int sampleRate;
    private String savePath;
    private long segmentDuration;
    private long stopTime;

    public static RecordConfig()
    {
        com.yunke.recording.sdk.RecordConfig.CREATOR = new com.yunke.recording.sdk.RecordConfig$1();
        return;
    }

    private RecordConfig()
    {
        this.sampleRate = 16000;
        this.bitRate = 64000;
        this.channels = 1;
        this.audioSource = 1;
        return;
    }

    public synthetic RecordConfig(int p1)
    {
        return;
    }

    public RecordConfig(android.os.Parcel p4)
    {
        int v0_6;
        this.segmentDuration = p4.readLong();
        this.stopTime = p4.readLong();
        this.savePath = p4.readString();
        this.sampleRate = p4.readInt();
        this.bitRate = p4.readInt();
        this.channels = p4.readInt();
        this.audioSource = p4.readInt();
        int v1 = 0;
        if (p4.readInt() != 1) {
            v0_6 = 0;
        } else {
            v0_6 = 1;
        }
        this.enableMessageAudioStream = v0_6;
        this.notificationTitle = p4.readString();
        this.notificationText = p4.readString();
        this.extraData = p4.readString();
        if (p4.readInt() == 1) {
            v1 = 1;
        }
        this.enableAsr = v1;
        this.asrPhraseId = p4.readString();
        return;
    }

    public static bridge synthetic void a(com.yunke.recording.sdk.RecordConfig p0, String p1)
    {
        p0.asrPhraseId = p1;
        return;
    }

    public static bridge synthetic void b(com.yunke.recording.sdk.RecordConfig p0, int p1)
    {
        p0.audioSource = p1;
        return;
    }

    public static bridge synthetic void c(com.yunke.recording.sdk.RecordConfig p0, int p1)
    {
        p0.bitRate = p1;
        return;
    }

    public static bridge synthetic void d(com.yunke.recording.sdk.RecordConfig p0, int p1)
    {
        p0.channels = p1;
        return;
    }

    public static bridge synthetic void e(com.yunke.recording.sdk.RecordConfig p0, boolean p1)
    {
        p0.enableAsr = p1;
        return;
    }

    public static bridge synthetic void f(com.yunke.recording.sdk.RecordConfig p0, boolean p1)
    {
        p0.enableMessageAudioStream = p1;
        return;
    }

    public static com.yunke.recording.sdk.RecordConfig fromBundle(android.os.Bundle p5)
    {
        if (p5 != null) {
            com.yunke.recording.sdk.RecordConfig$Builder v0_1 = new com.yunke.recording.sdk.RecordConfig$Builder();
            if (p5.containsKey("record_duration")) {
                v0_1.segmentDurationMs(p5.getLong("record_duration", 0));
            }
            if (p5.containsKey("stop_record_time")) {
                v0_1.stopTime(p5.getLong("stop_record_time", 0));
            }
            if (p5.containsKey("file_save_path")) {
                v0_1.savePath(p5.getString("file_save_path"));
            }
            if (p5.containsKey("sample_rate")) {
                v0_1.sampleRate(p5.getInt("sample_rate"));
            }
            if (p5.containsKey("bit_rate")) {
                v0_1.bitRate(p5.getInt("bit_rate"));
            }
            if (p5.containsKey("channels")) {
                v0_1.channels(p5.getInt("channels"));
            }
            if (p5.containsKey("audio_source")) {
                v0_1.audioSource(p5.getInt("audio_source"));
            }
            if (p5.containsKey("enable_message_audio_stream")) {
                v0_1.enableMessageAudioStream(p5.getBoolean("enable_message_audio_stream"));
            }
            if (p5.containsKey("enable_asr")) {
                v0_1.enableAsr(p5.getBoolean("enable_asr"));
            }
            if (p5.containsKey("asr_phrase_id")) {
                v0_1.asrPhraseId(p5.getString("asr_phrase_id"));
            }
            if (p5.containsKey("notification_title")) {
                v0_1.notificationTitle(p5.getString("notification_title"));
            }
            if (p5.containsKey("notification_text")) {
                v0_1.notificationText(p5.getString("notification_text"));
            }
            if (p5.containsKey("extra_data")) {
                v0_1.extraData(p5.getString("extra_data"));
            }
            return v0_1.build();
        } else {
            return 0;
        }
    }

    public static bridge synthetic void g(com.yunke.recording.sdk.RecordConfig p0, String p1)
    {
        p0.extraData = p1;
        return;
    }

    public static bridge synthetic void h(com.yunke.recording.sdk.RecordConfig p0, String p1)
    {
        p0.notificationText = p1;
        return;
    }

    public static bridge synthetic void i(com.yunke.recording.sdk.RecordConfig p0, String p1)
    {
        p0.notificationTitle = p1;
        return;
    }

    public static bridge synthetic void j(com.yunke.recording.sdk.RecordConfig p0, int p1)
    {
        p0.sampleRate = p1;
        return;
    }

    public static bridge synthetic void k(com.yunke.recording.sdk.RecordConfig p0, String p1)
    {
        p0.savePath = p1;
        return;
    }

    public static bridge synthetic void l(com.yunke.recording.sdk.RecordConfig p0, long p1)
    {
        p0.segmentDuration = p1;
        return;
    }

    public static bridge synthetic void m(com.yunke.recording.sdk.RecordConfig p0, long p1)
    {
        p0.stopTime = p1;
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public String getAsrPhraseId()
    {
        return this.asrPhraseId;
    }

    public int getAudioSource()
    {
        return this.audioSource;
    }

    public int getBitRate()
    {
        return this.bitRate;
    }

    public int getChannels()
    {
        return this.channels;
    }

    public long getEffectiveStopTime()
    {
        if (this.stopTime <= System.currentTimeMillis()) {
            return (System.currentTimeMillis() + 43200000);
        } else {
            return this.stopTime;
        }
    }

    public String getExtraData()
    {
        return this.extraData;
    }

    public String getNotificationText()
    {
        return this.notificationText;
    }

    public String getNotificationTitle()
    {
        return this.notificationTitle;
    }

    public int getSampleRate()
    {
        return this.sampleRate;
    }

    public String getSavePath()
    {
        return this.savePath;
    }

    public long getSegmentDuration()
    {
        return this.segmentDuration;
    }

    public long getStopTime()
    {
        return this.stopTime;
    }

    public boolean isAsrEnabled()
    {
        return this.enableAsr;
    }

    public boolean isMessageAudioStreamEnabled()
    {
        return this.enableMessageAudioStream;
    }

    public boolean isSplitMode()
    {
        int v0_2;
        if (this.segmentDuration <= 0) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public android.os.Bundle toBundle()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putLong("record_duration", this.segmentDuration);
        v0_1.putLong("stop_record_time", this.getEffectiveStopTime());
        v0_1.putString("file_save_path", this.savePath);
        v0_1.putInt("sample_rate", this.sampleRate);
        v0_1.putInt("bit_rate", this.bitRate);
        v0_1.putInt("channels", this.channels);
        v0_1.putInt("audio_source", this.audioSource);
        v0_1.putBoolean("enable_message_audio_stream", this.enableMessageAudioStream);
        v0_1.putBoolean("enable_asr", this.enableAsr);
        String v1_7 = this.asrPhraseId;
        if (v1_7 != null) {
            v0_1.putString("asr_phrase_id", v1_7);
        }
        v0_1.putString("notification_title", this.notificationTitle);
        v0_1.putString("notification_text", this.notificationText);
        String v1_10 = this.extraData;
        if (v1_10 != null) {
            v0_1.putString("extra_data", v1_10);
        }
        return v0_1;
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        p3.writeLong(this.segmentDuration);
        p3.writeLong(this.stopTime);
        p3.writeString(this.savePath);
        p3.writeInt(this.sampleRate);
        p3.writeInt(this.bitRate);
        p3.writeInt(this.channels);
        p3.writeInt(this.audioSource);
        p3.writeInt(this.enableMessageAudioStream);
        p3.writeString(this.notificationTitle);
        p3.writeString(this.notificationText);
        p3.writeString(this.extraData);
        p3.writeInt(this.enableAsr);
        p3.writeString(this.asrPhraseId);
        return;
    }
}
