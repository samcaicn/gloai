package android.icu.text;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class UnicodeFilter implements UnicodeMatcher {
    public abstract boolean contains(int i);

    @Override // android.icu.text.UnicodeMatcher
    public int matches(Replaceable text, int[] offset, int limit, boolean incremental) {
        if (offset[0] < limit) {
            int c = text.char32At(offset[0]);
            if (contains(c)) {
                offset[0] = offset[0] + UTF16.getCharCount(c);
                return 2;
            }
        }
        if (offset[0] <= limit || !contains(text.char32At(offset[0]))) {
            return (incremental && offset[0] == limit) ? 1 : 0;
        }
        offset[0] = offset[0] - 1;
        if (offset[0] >= 0) {
            offset[0] = offset[0] - (UTF16.getCharCount(text.char32At(offset[0])) - 1);
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public UnicodeFilter() {
    }
}
