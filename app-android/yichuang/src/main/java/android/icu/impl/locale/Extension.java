package android.icu.impl.locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class Extension {
    private char _key;
    protected String _value;

    /* JADX INFO: Access modifiers changed from: protected */
    public Extension(char key) {
        this._key = key;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Extension(char key, String value) {
        this._key = key;
        this._value = value;
    }

    public char getKey() {
        return this._key;
    }

    public String getValue() {
        return this._value;
    }

    public String getID() {
        return this._key + LanguageTag.SEP + this._value;
    }

    public String toString() {
        return getID();
    }
}
