package com.yunke.shenlanvoice.recorderlib.recorder;
public class RecordConfig implements java.io.Serializable {
    private int channelConfig;
    private int encodingConfig;
    private com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat format;
    private String recordDir;
    private int sampleRate;

    public RecordConfig()
    {
        this.format = com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.WAV;
        this.channelConfig = 16;
        this.encodingConfig = 2;
        this.sampleRate = 16000;
        String v0_1 = java.util.Locale.getDefault();
        Object[] v1_1 = new Object[1];
        v1_1[0] = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        this.recordDir = String.format(v0_1, "%s/Record/", v1_1);
        return;
    }

    public RecordConfig(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat p5)
    {
        this.format = com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.WAV;
        this.channelConfig = 16;
        this.encodingConfig = 2;
        this.sampleRate = 16000;
        String v0_1 = java.util.Locale.getDefault();
        Object[] v1_1 = new Object[1];
        v1_1[0] = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        this.recordDir = String.format(v0_1, "%s/Record/", v1_1);
        this.format = p5;
        return;
    }

    public RecordConfig(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat p5, int p6, int p7, int p8)
    {
        this.format = com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.WAV;
        this.channelConfig = 16;
        this.encodingConfig = 2;
        this.sampleRate = 16000;
        String v0_1 = java.util.Locale.getDefault();
        Object[] v1_1 = new Object[1];
        v1_1[0] = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        this.recordDir = String.format(v0_1, "%s/Record/", v1_1);
        this.format = p5;
        this.channelConfig = p6;
        this.encodingConfig = p7;
        this.sampleRate = p8;
        return;
    }

    public int getChannelConfig()
    {
        return this.channelConfig;
    }

    public int getChannelCount()
    {
        int v0_0 = this.channelConfig;
        if (v0_0 != 16) {
            if (v0_0 != 12) {
                return 0;
            } else {
                return 2;
            }
        } else {
            return 1;
        }
    }

    public int getEncoding()
    {
        if (this.format != com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.MP3) {
            int v0_2 = this.encodingConfig;
            if (v0_2 != 3) {
                if (v0_2 != 2) {
                    return 0;
                } else {
                    return 16;
                }
            } else {
                return 8;
            }
        } else {
            return 16;
        }
    }

    public int getEncodingConfig()
    {
        if (this.format != com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.MP3) {
            return this.encodingConfig;
        } else {
            return 2;
        }
    }

    public com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat getFormat()
    {
        return this.format;
    }

    public int getRealEncoding()
    {
        int v0_0 = this.encodingConfig;
        if (v0_0 != 3) {
            if (v0_0 != 2) {
                return 0;
            } else {
                return 16;
            }
        } else {
            return 8;
        }
    }

    public String getRecordDir()
    {
        return this.recordDir;
    }

    public int getSampleRate()
    {
        return this.sampleRate;
    }

    public com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig setChannelConfig(int p1)
    {
        this.channelConfig = p1;
        return this;
    }

    public com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig setEncodingConfig(int p1)
    {
        this.encodingConfig = p1;
        return this;
    }

    public com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig setFormat(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat p1)
    {
        this.format = p1;
        return this;
    }

    public void setRecordDir(String p1)
    {
        this.recordDir = p1;
        return;
    }

    public com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig setSampleRate(int p1)
    {
        this.sampleRate = p1;
        return this;
    }

    public String toString()
    {
        String v0_0 = java.util.Locale.getDefault();
        Object[] v1_1 = new Object[4];
        v1_1[0] = this.format;
        v1_1[1] = Integer.valueOf(this.sampleRate);
        v1_1[2] = Integer.valueOf(this.getEncoding());
        v1_1[3] = Integer.valueOf(this.getChannelCount());
        return String.format(v0_0, "录制格式： %s,采样率：%sHz,位宽：%s bit,声道数：%s", v1_1);
    }
}
