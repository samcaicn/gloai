package sun.util.locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Extension {
    private String id;
    private final char key;
    private String value;

    /* JADX INFO: Access modifiers changed from: protected */
    public Extension(char key) {
        this.key = key;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Extension(char key, String value) {
        this.key = key;
        setValue(value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setValue(String value) {
        this.value = value;
        this.id = this.key + LanguageTag.SEP + value;
    }

    public char getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public String getID() {
        return this.id;
    }

    public String toString() {
        return getID();
    }
}
