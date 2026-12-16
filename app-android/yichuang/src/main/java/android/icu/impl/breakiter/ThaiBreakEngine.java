package android.icu.impl.breakiter;

import android.icu.lang.UCharacter;
import android.icu.lang.UProperty;
import android.icu.text.UnicodeSet;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ThaiBreakEngine extends DictionaryBreakEngine {
    private static final byte THAI_LOOKAHEAD = 3;
    private static final char THAI_MAIYAMOK = 3654;
    private static final byte THAI_MIN_WORD = 2;
    private static final byte THAI_MIN_WORD_SPAN = 4;
    private static final char THAI_PAIYANNOI = 3631;
    private static final byte THAI_PREFIX_COMBINE_THRESHOLD = 3;
    private static final byte THAI_ROOT_COMBINE_THRESHOLD = 3;
    private UnicodeSet fBeginWordSet;
    private DictionaryMatcher fDictionary;
    private UnicodeSet fEndWordSet;
    private UnicodeSet fMarkSet;
    private UnicodeSet fSuffixSet;

    public ThaiBreakEngine() throws IOException {
        UnicodeSet thaiWordSet = new UnicodeSet("[[:Thai:]&[:LineBreak=SA:]]");
        this.fMarkSet = new UnicodeSet("[[:Thai:]&[:LineBreak=SA:]&[:M:]]");
        this.fMarkSet.add(32);
        this.fBeginWordSet = new UnicodeSet(3585, 3630, 3648, 3652);
        this.fSuffixSet = new UnicodeSet();
        this.fSuffixSet.add(3631);
        this.fSuffixSet.add(3654);
        thaiWordSet.compact();
        this.fEndWordSet = new UnicodeSet(thaiWordSet);
        this.fEndWordSet.remove(3633);
        this.fEndWordSet.remove(3648, 3652);
        this.fMarkSet.compact();
        this.fEndWordSet.compact();
        this.fBeginWordSet.compact();
        this.fSuffixSet.compact();
        thaiWordSet.freeze();
        this.fMarkSet.freeze();
        this.fEndWordSet.freeze();
        this.fBeginWordSet.freeze();
        this.fSuffixSet.freeze();
        setCharacters(thaiWordSet);
        this.fDictionary = DictionaryData.loadDictionaryFor("Thai");
    }

    public boolean equals(Object obj) {
        return obj instanceof ThaiBreakEngine;
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // android.icu.impl.breakiter.DictionaryBreakEngine, android.icu.impl.breakiter.LanguageBreakEngine
    public boolean handles(int c) {
        int script = UCharacter.getIntPropertyValue(c, UProperty.SCRIPT);
        return script == 38;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0047, code lost:
    
        if (r17.getIndex() < r19) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0054, code lost:
    
        if (r5[(r3 + 1) % 3].candidates(r17, r16.fDictionary, r19) <= 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0056, code lost:
    
        r5[r3 % 3].markCurrent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0061, code lost:
    
        if (r17.getIndex() < r19) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x006f, code lost:
    
        if (r5[(r3 + 2) % 3].candidates(r17, r16.fDictionary, r19) <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0082, code lost:
    
        if (r5[(r3 + 1) % 3].backUp(r17) != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0071, code lost:
    
        r5[r3 % 3].markCurrent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x008c, code lost:
    
        if (r5[r3 % 3].backUp(r17) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x008e, code lost:
    
        r6 = r5[r3 % 3].acceptMarked(r17);
        r3 = r3 + 1;
     */
    @Override // android.icu.impl.breakiter.DictionaryBreakEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int divideUpDictionaryRange(java.text.CharacterIterator r17, int r18, int r19, android.icu.impl.breakiter.DictionaryBreakEngine.DequeI r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.breakiter.ThaiBreakEngine.divideUpDictionaryRange(java.text.CharacterIterator, int, int, android.icu.impl.breakiter.DictionaryBreakEngine$DequeI, boolean):int");
    }
}
