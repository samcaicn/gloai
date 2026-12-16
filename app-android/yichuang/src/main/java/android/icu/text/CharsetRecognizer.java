package android.icu.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class CharsetRecognizer {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract String getName();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract CharsetMatch match(CharsetDetector charsetDetector);

    public String getLanguage() {
        return null;
    }
}
