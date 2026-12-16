package android.icu.impl.breakiter;

import android.icu.impl.breakiter.DictionaryBreakEngine;
import java.text.CharacterIterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public interface LanguageBreakEngine {
    int findBreaks(CharacterIterator characterIterator, int i, int i2, DictionaryBreakEngine.DequeI dequeI, boolean z);

    boolean handles(int i);
}
