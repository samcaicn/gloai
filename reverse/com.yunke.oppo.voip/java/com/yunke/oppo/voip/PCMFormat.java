package com.yunke.oppo.voip;
public final enum class PCMFormat extends java.lang.Enum {
    private static final synthetic com.yunke.oppo.voip.PCMFormat[] $VALUES;
    public static final enum com.yunke.oppo.voip.PCMFormat PCM_16BIT;
    public static final enum com.yunke.oppo.voip.PCMFormat PCM_8BIT;
    private int audioFormat;
    private int bytesPerFrame;

    private static synthetic com.yunke.oppo.voip.PCMFormat[] $values()
    {
        return new com.yunke.oppo.voip.PCMFormat[] {com.yunke.oppo.voip.PCMFormat.PCM_8BIT, com.yunke.oppo.voip.PCMFormat.PCM_16BIT});
    }

    static PCMFormat()
    {
        com.yunke.oppo.voip.PCMFormat.PCM_8BIT = new com.yunke.oppo.voip.PCMFormat("PCM_8BIT", 0, 1, 3);
        com.yunke.oppo.voip.PCMFormat.PCM_16BIT = new com.yunke.oppo.voip.PCMFormat("PCM_16BIT", 1, 2, 2);
        com.yunke.oppo.voip.PCMFormat.$VALUES = com.yunke.oppo.voip.PCMFormat.$values();
        return;
    }

    private PCMFormat(String p1, int p2, int p3, int p4)
    {
        super(p1, p2);
        super.bytesPerFrame = p3;
        super.audioFormat = p4;
        return;
    }

    public static com.yunke.oppo.voip.PCMFormat valueOf(String p1)
    {
        return ((com.yunke.oppo.voip.PCMFormat) Enum.valueOf(com.yunke.oppo.voip.PCMFormat, p1));
    }

    public static com.yunke.oppo.voip.PCMFormat[] values()
    {
        return ((com.yunke.oppo.voip.PCMFormat[]) com.yunke.oppo.voip.PCMFormat.$VALUES.clone());
    }

    public int getAudioFormat()
    {
        return this.audioFormat;
    }

    public int getBytesPerFrame()
    {
        return this.bytesPerFrame;
    }
}
