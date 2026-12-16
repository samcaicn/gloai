package jxl.format;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class ScriptStyle {
    private String string;
    private int value;
    private static ScriptStyle[] styles = new ScriptStyle[0];
    public static final ScriptStyle NORMAL_SCRIPT = new ScriptStyle(0, "normal");
    public static final ScriptStyle SUPERSCRIPT = new ScriptStyle(1, "super");
    public static final ScriptStyle SUBSCRIPT = new ScriptStyle(2, "sub");

    public ScriptStyle(int i2, String str) {
        this.value = i2;
        this.string = str;
        ScriptStyle[] scriptStyleArr = styles;
        ScriptStyle[] scriptStyleArr2 = new ScriptStyle[scriptStyleArr.length + 1];
        styles = scriptStyleArr2;
        System.arraycopy(scriptStyleArr, 0, scriptStyleArr2, 0, scriptStyleArr.length);
        styles[scriptStyleArr.length] = this;
    }

    public static ScriptStyle getStyle(int i2) {
        int i3 = 0;
        while (true) {
            ScriptStyle[] scriptStyleArr = styles;
            if (i3 < scriptStyleArr.length) {
                if (scriptStyleArr[i3].getValue() == i2) {
                    return styles[i3];
                }
                i3++;
            } else {
                return NORMAL_SCRIPT;
            }
        }
    }

    public String getDescription() {
        return this.string;
    }

    public int getValue() {
        return this.value;
    }
}
