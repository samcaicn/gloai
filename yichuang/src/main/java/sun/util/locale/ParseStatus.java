package sun.util.locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ParseStatus {
    int errorIndex;
    String errorMsg;
    int parseLength;

    public ParseStatus() {
        reset();
    }

    public void reset() {
        this.parseLength = 0;
        this.errorIndex = -1;
        this.errorMsg = null;
    }

    public boolean isError() {
        return this.errorIndex >= 0;
    }

    public int getErrorIndex() {
        return this.errorIndex;
    }

    public int getParseLength() {
        return this.parseLength;
    }

    public String getErrorMessage() {
        return this.errorMsg;
    }
}
