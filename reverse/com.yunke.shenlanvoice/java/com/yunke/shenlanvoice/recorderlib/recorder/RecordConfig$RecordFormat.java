package com.yunke.shenlanvoice.recorderlib.recorder;
public final enum class RecordConfig$RecordFormat extends java.lang.Enum {
    private static final synthetic com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat[] $VALUES;
    public static final enum com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat MP3;
    public static final enum com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat PCM;
    public static final enum com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat WAV;
    private String extension;

    private static synthetic com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat[] $values()
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat[] v0_1 = new com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat[3];
        v0_1[0] = com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.MP3;
        v0_1[1] = com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.WAV;
        v0_1[2] = com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.PCM;
        return v0_1;
    }

    static RecordConfig$RecordFormat()
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.MP3 = new com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat("MP3", 0, ".mp3");
        com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.WAV = new com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat("WAV", 1, ".wav");
        com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.PCM = new com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat("PCM", 2, ".pcm");
        com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.$VALUES = com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.$values();
        return;
    }

    private RecordConfig$RecordFormat(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.extension = p3;
        return;
    }

    public static com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat valueOf(String p1)
    {
        return ((com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat) Enum.valueOf(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat, p1));
    }

    public static com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat[] values()
    {
        return ((com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat[]) com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.$VALUES.clone());
    }

    public String getExtension()
    {
        return this.extension;
    }
}
