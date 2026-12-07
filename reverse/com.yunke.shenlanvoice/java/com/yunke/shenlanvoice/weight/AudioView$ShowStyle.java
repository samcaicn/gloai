package com.yunke.shenlanvoice.weight;
public final enum class AudioView$ShowStyle extends java.lang.Enum {
    private static final synthetic com.yunke.shenlanvoice.weight.AudioView$ShowStyle[] $VALUES;
    public static final enum com.yunke.shenlanvoice.weight.AudioView$ShowStyle STYLE_ALL;
    public static final enum com.yunke.shenlanvoice.weight.AudioView$ShowStyle STYLE_HOLLOW_LUMP;
    public static final enum com.yunke.shenlanvoice.weight.AudioView$ShowStyle STYLE_NOTHING;
    public static final enum com.yunke.shenlanvoice.weight.AudioView$ShowStyle STYLE_WAVE;

    private static synthetic com.yunke.shenlanvoice.weight.AudioView$ShowStyle[] $values()
    {
        com.yunke.shenlanvoice.weight.AudioView$ShowStyle[] v0_1 = new com.yunke.shenlanvoice.weight.AudioView$ShowStyle[4];
        v0_1[0] = com.yunke.shenlanvoice.weight.AudioView$ShowStyle.STYLE_HOLLOW_LUMP;
        v0_1[1] = com.yunke.shenlanvoice.weight.AudioView$ShowStyle.STYLE_WAVE;
        v0_1[2] = com.yunke.shenlanvoice.weight.AudioView$ShowStyle.STYLE_NOTHING;
        v0_1[3] = com.yunke.shenlanvoice.weight.AudioView$ShowStyle.STYLE_ALL;
        return v0_1;
    }

    static AudioView$ShowStyle()
    {
        com.yunke.shenlanvoice.weight.AudioView$ShowStyle.STYLE_HOLLOW_LUMP = new com.yunke.shenlanvoice.weight.AudioView$ShowStyle("STYLE_HOLLOW_LUMP", 0);
        com.yunke.shenlanvoice.weight.AudioView$ShowStyle.STYLE_WAVE = new com.yunke.shenlanvoice.weight.AudioView$ShowStyle("STYLE_WAVE", 1);
        com.yunke.shenlanvoice.weight.AudioView$ShowStyle.STYLE_NOTHING = new com.yunke.shenlanvoice.weight.AudioView$ShowStyle("STYLE_NOTHING", 2);
        com.yunke.shenlanvoice.weight.AudioView$ShowStyle.STYLE_ALL = new com.yunke.shenlanvoice.weight.AudioView$ShowStyle("STYLE_ALL", 3);
        com.yunke.shenlanvoice.weight.AudioView$ShowStyle.$VALUES = com.yunke.shenlanvoice.weight.AudioView$ShowStyle.$values();
        return;
    }

    private AudioView$ShowStyle(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.shenlanvoice.weight.AudioView$ShowStyle getStyle(String p5)
    {
        com.yunke.shenlanvoice.weight.AudioView$ShowStyle[] v0 = com.yunke.shenlanvoice.weight.AudioView$ShowStyle.values();
        int v2 = 0;
        while (v2 < v0.length) {
            com.yunke.shenlanvoice.weight.AudioView$ShowStyle v3 = v0[v2];
            if (!v3.name().equals(p5)) {
                v2++;
            } else {
                return v3;
            }
        }
        return com.yunke.shenlanvoice.weight.AudioView$ShowStyle.STYLE_NOTHING;
    }

    public static com.yunke.shenlanvoice.weight.AudioView$ShowStyle valueOf(String p1)
    {
        return ((com.yunke.shenlanvoice.weight.AudioView$ShowStyle) Enum.valueOf(com.yunke.shenlanvoice.weight.AudioView$ShowStyle, p1));
    }

    public static com.yunke.shenlanvoice.weight.AudioView$ShowStyle[] values()
    {
        return ((com.yunke.shenlanvoice.weight.AudioView$ShowStyle[]) com.yunke.shenlanvoice.weight.AudioView$ShowStyle.$VALUES.clone());
    }
}
