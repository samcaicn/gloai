package android.icu.impl.breakiter;

import java.text.CharacterIterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
abstract class DictionaryMatcher {
    public abstract int getType();

    public abstract int matches(CharacterIterator characterIterator, int i, int[] iArr, int[] iArr2, int i2, int[] iArr3);

    public int matches(CharacterIterator text, int maxLength, int[] lengths, int[] count, int limit) {
        return matches(text, maxLength, lengths, count, limit, null);
    }
}
