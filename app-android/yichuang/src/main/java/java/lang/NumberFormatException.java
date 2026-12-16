package java.lang;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class NumberFormatException extends IllegalArgumentException {
    static final long serialVersionUID = -2848938806368998894L;

    public NumberFormatException() {
    }

    public NumberFormatException(String s) {
        super(s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static NumberFormatException forInputString(String s, int radix) {
        String str;
        StringBuilder append = new StringBuilder().append("For input string: \"").append(s).append("\"");
        if (radix == 10) {
            str = String.EMPTY;
        } else {
            str = " under radix " + radix;
        }
        return new NumberFormatException(append.append(str).toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static NumberFormatException forCharSequence(CharSequence s, int beginIndex, int endIndex, int errorIndex) {
        return new NumberFormatException("Error at index " + (errorIndex - beginIndex) + " in: \"" + ((Object) s.subSequence(beginIndex, endIndex)) + "\"");
    }
}
