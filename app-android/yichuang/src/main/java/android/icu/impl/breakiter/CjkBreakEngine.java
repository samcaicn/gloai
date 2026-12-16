package android.icu.impl.breakiter;

import android.icu.impl.ICUConfig;
import android.icu.impl.ICUData;
import android.icu.lang.UCharacter;
import android.icu.text.UnicodeSet;
import android.icu.text.UnicodeSetIterator;
import android.icu.util.UResourceBundle;
import android.icu.util.UResourceBundleIterator;
import java.io.IOException;
import java.text.CharacterIterator;
import java.util.HashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class CjkBreakEngine extends DictionaryBreakEngine {
    private static final int kMaxKatakanaGroupLength = 20;
    private static final int kMaxKatakanaLength = 8;
    private static final int kint32max = Integer.MAX_VALUE;
    private static final int maxSnlp = 255;
    private UnicodeSet fClosePunctuationSet;
    private DictionaryMatcher fDictionary;
    private UnicodeSet fDigitOrOpenPunctuationOrAlphabetSet;
    private UnicodeSet fHangulWordSet = new UnicodeSet("[\\uac00-\\ud7a3]");
    private MlBreakEngine fMlBreakEngine;
    private HashSet<String> fSkipSet;
    private boolean isCj;

    public CjkBreakEngine(boolean korean) throws IOException {
        this.fDictionary = null;
        this.isCj = false;
        this.fHangulWordSet.freeze();
        this.fDigitOrOpenPunctuationOrAlphabetSet = new UnicodeSet("[[:Nd:][:Pi:][:Ps:][:Alphabetic:]]");
        this.fDigitOrOpenPunctuationOrAlphabetSet.freeze();
        this.fClosePunctuationSet = new UnicodeSet("[[:Pc:][:Pd:][:Pe:][:Pf:][:Po:]]");
        this.fClosePunctuationSet.freeze();
        this.fSkipSet = new HashSet<>();
        this.fDictionary = DictionaryData.loadDictionaryFor("Hira");
        if (korean) {
            setCharacters(this.fHangulWordSet);
            return;
        }
        this.isCj = true;
        UnicodeSet cjSet = new UnicodeSet("[[:Han:][:Hiragana:][:Katakana:]\\u30fc\\uff70\\uff9e\\uff9f]");
        setCharacters(cjSet);
        if (Boolean.parseBoolean(ICUConfig.get("android.icu.impl.breakiter.useMLPhraseBreaking", "false"))) {
            this.fMlBreakEngine = new MlBreakEngine(this.fDigitOrOpenPunctuationOrAlphabetSet, this.fClosePunctuationSet);
        } else {
            initializeJapanesePhraseParamater();
        }
    }

    private void initializeJapanesePhraseParamater() {
        loadJapaneseExtensions();
        loadHiragana();
    }

    private void loadJapaneseExtensions() {
        UResourceBundle rb = UResourceBundle.getBundleInstance(ICUData.ICU_BRKITR_BASE_NAME, "ja");
        UResourceBundle bundle = rb.get("extensions");
        UResourceBundleIterator iterator = bundle.getIterator();
        while (iterator.hasNext()) {
            this.fSkipSet.add(iterator.nextString());
        }
    }

    private void loadHiragana() {
        UnicodeSet hiraganaWordSet = new UnicodeSet("[:Hiragana:]");
        hiraganaWordSet.freeze();
        UnicodeSetIterator iterator = new UnicodeSetIterator(hiraganaWordSet);
        while (iterator.next()) {
            this.fSkipSet.add(iterator.getString());
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof CjkBreakEngine) {
            CjkBreakEngine other = (CjkBreakEngine) obj;
            return this.fSet.equals(other.fSet);
        }
        return false;
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    private static int getKatakanaCost(int wordlength) {
        int[] katakanaCost = {8192, 984, 408, 240, UCharacter.UnicodeBlock.PLAYING_CARDS_ID, 252, 300, 372, 480};
        if (wordlength > 8) {
            return 8192;
        }
        return katakanaCost[wordlength];
    }

    private static boolean isKatakana(int value) {
        return (value >= 12449 && value <= 12542 && value != 12539) || (value >= 65382 && value <= 65439);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x014d, code lost:
    
        if (r7[0] == 1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0178  */
    @Override // android.icu.impl.breakiter.DictionaryBreakEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int divideUpDictionaryRange(java.text.CharacterIterator r31, int r32, int r33, android.icu.impl.breakiter.DictionaryBreakEngine.DequeI r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.breakiter.CjkBreakEngine.divideUpDictionaryRange(java.text.CharacterIterator, int, int, android.icu.impl.breakiter.DictionaryBreakEngine$DequeI, boolean):int");
    }

    private String getPatternFromText(CharacterIterator text, StringBuffer sb, int start, int length) {
        sb.setLength(0);
        if (length > 0) {
            text.setIndex(start);
            sb.append(text.current());
            for (int i = 1; i < length; i++) {
                sb.append(text.next());
            }
        }
        return sb.toString();
    }
}
