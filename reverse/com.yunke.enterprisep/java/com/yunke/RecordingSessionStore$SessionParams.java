package com.yunke;
public final class RecordingSessionStore$SessionParams {
    public boolean asrEnabled;
    public String asrPhraseId;
    public int audioSource;
    public int bitRate;
    public String callerPackage;
    public int channels;
    public boolean enableMessageAudioStream;
    public String extraData;
    public String fileSavePath;
    public String notificationText;
    public String notificationTitle;
    public long recordDuration;
    public int sampleRate;
    public long stopRecordTime;

    public RecordingSessionStore$SessionParams()
    {
        this.sampleRate = 16000;
        this.bitRate = 64000;
        this.channels = 1;
        this.audioSource = 1;
        return;
    }

    public static com.yunke.RecordingSessionStore$SessionParams fromIntent(android.content.Intent p6)
    {
        com.yunke.RecordingSessionStore$SessionParams v0_1 = new com.yunke.RecordingSessionStore$SessionParams();
        if (p6 != null) {
            v0_1.recordDuration = p6.getLongExtra("record_duration", 0);
            v0_1.stopRecordTime = p6.getLongExtra("stop_record_time", 0);
            v0_1.fileSavePath = p6.getStringExtra("file_save_path");
            v0_1.sampleRate = p6.getIntExtra("sample_rate", 16000);
            v0_1.bitRate = p6.getIntExtra("bit_rate", 64000);
            v0_1.channels = p6.getIntExtra("channels", 1);
            v0_1.audioSource = p6.getIntExtra("audio_source", 1);
            v0_1.enableMessageAudioStream = p6.getBooleanExtra("enable_message_audio_stream", 0);
            v0_1.asrEnabled = p6.getBooleanExtra("enable_asr", 0);
            v0_1.asrPhraseId = p6.getStringExtra("asr_phrase_id");
            v0_1.notificationTitle = p6.getStringExtra("notification_title");
            v0_1.notificationText = p6.getStringExtra("notification_text");
            v0_1.callerPackage = p6.getStringExtra("caller_package");
            v0_1.extraData = p6.getStringExtra("extra_data");
            return v0_1;
        } else {
            return v0_1;
        }
    }

    public static com.yunke.RecordingSessionStore$SessionParams fromJson(org.json.JSONObject p6)
    {
        com.yunke.RecordingSessionStore$SessionParams v0_1 = new com.yunke.RecordingSessionStore$SessionParams();
        v0_1.recordDuration = p6.optLong("record_duration", 0);
        v0_1.stopRecordTime = p6.optLong("stop_record_time", 0);
        v0_1.fileSavePath = com.yunke.RecordingSessionStore$SessionParams.optString(p6, "file_save_path");
        v0_1.sampleRate = p6.optInt("sample_rate", 16000);
        v0_1.bitRate = p6.optInt("bit_rate", 64000);
        v0_1.channels = p6.optInt("channels", 1);
        v0_1.audioSource = p6.optInt("audio_source", 1);
        v0_1.enableMessageAudioStream = p6.optBoolean("enable_message_audio_stream", 0);
        v0_1.asrEnabled = p6.optBoolean("enable_asr", 0);
        v0_1.asrPhraseId = com.yunke.RecordingSessionStore$SessionParams.optString(p6, "asr_phrase_id");
        v0_1.notificationTitle = com.yunke.RecordingSessionStore$SessionParams.optString(p6, "notification_title");
        v0_1.notificationText = com.yunke.RecordingSessionStore$SessionParams.optString(p6, "notification_text");
        v0_1.callerPackage = com.yunke.RecordingSessionStore$SessionParams.optString(p6, "caller_package");
        v0_1.extraData = com.yunke.RecordingSessionStore$SessionParams.optString(p6, "extra_data");
        return v0_1;
    }

    private static String optString(org.json.JSONObject p2, String p3)
    {
        String v1 = 0;
        if (!p2.isNull(p3)) {
            String v2_1 = p2.optString(p3, 0);
            if (!android.text.TextUtils.isEmpty(v2_1)) {
                v1 = v2_1;
            }
            return v1;
        } else {
            return 0;
        }
    }

    public boolean sameSessionAs(com.yunke.RecordingSessionStore$SessionParams p4)
    {
        int v0 = 0;
        if (p4) {
            if ((android.text.TextUtils.equals(this.fileSavePath, p4.fileSavePath)) && ((this.sampleRate == p4.sampleRate) && ((this.bitRate == p4.bitRate) && ((this.channels == p4.channels) && ((this.audioSource == p4.audioSource) && ((this.enableMessageAudioStream == p4.enableMessageAudioStream) && ((this.asrEnabled == p4.asrEnabled) && ((android.text.TextUtils.equals(this.asrPhraseId, p4.asrPhraseId)) && ((android.text.TextUtils.equals(this.callerPackage, p4.callerPackage)) && (android.text.TextUtils.equals(this.extraData, p4.extraData))))))))))) {
                v0 = 1;
            }
            return v0;
        } else {
            return 0;
        }
    }

    public android.content.Intent toIntent(android.content.Context p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(p4, com.yunke.ThirdPartyRecordingService);
        v0_1.putExtra("record_duration", this.recordDuration);
        v0_1.putExtra("stop_record_time", this.stopRecordTime);
        v0_1.putExtra("file_save_path", this.fileSavePath);
        v0_1.putExtra("sample_rate", this.sampleRate);
        v0_1.putExtra("bit_rate", this.bitRate);
        v0_1.putExtra("channels", this.channels);
        v0_1.putExtra("audio_source", this.audioSource);
        v0_1.putExtra("enable_message_audio_stream", this.enableMessageAudioStream);
        v0_1.putExtra("enable_asr", this.asrEnabled);
        String v4_8 = this.asrPhraseId;
        if (v4_8 != null) {
            v0_1.putExtra("asr_phrase_id", v4_8);
        }
        String v4_9 = this.notificationTitle;
        if (v4_9 != null) {
            v0_1.putExtra("notification_title", v4_9);
        }
        String v4_10 = this.notificationText;
        if (v4_10 != null) {
            v0_1.putExtra("notification_text", v4_10);
        }
        String v4_11 = this.callerPackage;
        if (v4_11 != null) {
            v0_1.putExtra("caller_package", v4_11);
        }
        String v4_12 = this.extraData;
        if (v4_12 != null) {
            v0_1.putExtra("extra_data", v4_12);
        }
        return v0_1;
    }

    public org.json.JSONObject toJson()
    {
        org.json.JSONObject v0_1 = new org.json.JSONObject();
        try {
            v0_1.put("record_duration", this.recordDuration);
            v0_1.put("stop_record_time", this.stopRecordTime);
            Object v2_0 = this.fileSavePath;
        } catch (String v1_13) {
            Object v2_14 = new StringBuilder("SessionParams.toJson: ");
            v2_14.append(v1_13.getMessage());
            com.yunkelib.common.utils.YunKeLog.e("RecordingSessionStore", v2_14.toString());
            return v0_1;
        }
        if (v2_0 == null) {
            v2_0 = org.json.JSONObject.NULL;
        }
        v0_1.put("file_save_path", v2_0);
        v0_1.put("sample_rate", this.sampleRate);
        v0_1.put("bit_rate", this.bitRate);
        v0_1.put("channels", this.channels);
        v0_1.put("audio_source", this.audioSource);
        v0_1.put("enable_message_audio_stream", this.enableMessageAudioStream);
        v0_1.put("enable_asr", this.asrEnabled);
        Object v2_8 = this.asrPhraseId;
        if (v2_8 == null) {
            v2_8 = org.json.JSONObject.NULL;
        }
        v0_1.put("asr_phrase_id", v2_8);
        Object v2_9 = this.notificationTitle;
        if (v2_9 == null) {
            v2_9 = org.json.JSONObject.NULL;
        }
        v0_1.put("notification_title", v2_9);
        Object v2_10 = this.notificationText;
        if (v2_10 == null) {
            v2_10 = org.json.JSONObject.NULL;
        }
        v0_1.put("notification_text", v2_10);
        Object v2_11 = this.callerPackage;
        if (v2_11 == null) {
            v2_11 = org.json.JSONObject.NULL;
        }
        v0_1.put("caller_package", v2_11);
        Object v2_12 = this.extraData;
        if (v2_12 == null) {
            v2_12 = org.json.JSONObject.NULL;
        }
        v0_1.put("extra_data", v2_12);
        return v0_1;
    }
}
