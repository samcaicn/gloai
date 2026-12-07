package com.yunke.wrapper;
public final enum class WaveMode extends java.lang.Enum {
    public static final enum com.yunke.wrapper.WaveMode a;
    public static final enum com.yunke.wrapper.WaveMode b;
    private static final synthetic com.yunke.wrapper.WaveMode[] c;

    static WaveMode()
    {
        com.yunke.wrapper.WaveMode.a = new com.yunke.wrapper.WaveMode("UP_DOWN", 0);
        com.yunke.wrapper.WaveMode.b = new com.yunke.wrapper.WaveMode("LEFT_RIGHT", 1);
        com.yunke.wrapper.WaveMode.c = com.yunke.wrapper.WaveMode.a();
        return;
    }

    private WaveMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.wrapper.WaveMode[] a()
    {
        return new com.yunke.wrapper.WaveMode[] {com.yunke.wrapper.WaveMode.a, com.yunke.wrapper.WaveMode.b});
    }

    public static com.yunke.wrapper.WaveMode valueOf(String p1)
    {
        return ((com.yunke.wrapper.WaveMode) Enum.valueOf(com.yunke.wrapper.WaveMode, p1));
    }

    public static com.yunke.wrapper.WaveMode[] values()
    {
        return ((com.yunke.wrapper.WaveMode[]) com.yunke.wrapper.WaveMode.c.clone());
    }
}
