package android.icu.impl.locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ParseStatus {
    int _parseLength = 0;
    int _errorIndex = -1;
    String _errorMsg = null;

    public void reset() {
        this._parseLength = 0;
        this._errorIndex = -1;
        this._errorMsg = null;
    }

    public boolean isError() {
        return this._errorIndex >= 0;
    }

    public int getErrorIndex() {
        return this._errorIndex;
    }

    public int getParseLength() {
        return this._parseLength;
    }

    public String getErrorMessage() {
        return this._errorMsg;
    }
}
