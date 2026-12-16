package java.io;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class OptionalDataException extends ObjectStreamException {
    private static final long serialVersionUID = -8011121865681257820L;
    public boolean eof;
    public int length;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OptionalDataException(int len) {
        this.eof = false;
        this.length = len;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OptionalDataException(boolean end) {
        this.length = 0;
        this.eof = end;
    }
}
