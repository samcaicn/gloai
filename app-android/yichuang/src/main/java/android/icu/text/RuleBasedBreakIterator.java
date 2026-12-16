package android.icu.text;

import android.icu.impl.CharacterIteration;
import android.icu.impl.ICUBinary;
import android.icu.impl.ICUDebug;
import android.icu.impl.RBBIDataWrapper;
import android.icu.impl.breakiter.BurmeseBreakEngine;
import android.icu.impl.breakiter.CjkBreakEngine;
import android.icu.impl.breakiter.DictionaryBreakEngine;
import android.icu.impl.breakiter.KhmerBreakEngine;
import android.icu.impl.breakiter.LSTMBreakEngine;
import android.icu.impl.breakiter.LanguageBreakEngine;
import android.icu.impl.breakiter.LaoBreakEngine;
import android.icu.impl.breakiter.ThaiBreakEngine;
import android.icu.impl.breakiter.UnhandledBreakEngine;
import android.icu.lang.UCharacter;
import android.icu.lang.UProperty;
import android.icu.util.CodePointTrie;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.text.CharacterIterator;
import java.util.Iterator;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class RuleBasedBreakIterator extends BreakIterator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String RBBI_DEBUG_ARG = "rbbi";
    private static final int RBBI_END = 2;
    private static final int RBBI_RUN = 1;
    private static final int RBBI_START = 0;
    private static final int START_STATE = 1;
    private static final int STOP_STATE = 0;
    private static final boolean TRACE;

    @Deprecated
    public static final String fDebugEnv;
    private static final ConcurrentLinkedQueue<LanguageBreakEngine> gAllBreakEngines;
    private static final UnhandledBreakEngine gUnhandledBreakEngine;
    private BreakCache fBreakCache;
    private DictionaryCache fDictionaryCache;
    private int fDictionaryCharCount;
    private boolean fDone;
    private int[] fLookAheadMatches;
    private boolean fPhraseBreaking;
    private int fPosition;

    @Deprecated
    public RBBIDataWrapper fRData;
    private int fRuleStatusIndex;
    private CharacterIterator fText;

    static {
        TRACE = ICUDebug.enabled(RBBI_DEBUG_ARG) && ICUDebug.value(RBBI_DEBUG_ARG).indexOf("trace") >= 0;
        gUnhandledBreakEngine = new UnhandledBreakEngine();
        gAllBreakEngines = new ConcurrentLinkedQueue<>();
        gAllBreakEngines.add(gUnhandledBreakEngine);
        fDebugEnv = ICUDebug.enabled(RBBI_DEBUG_ARG) ? ICUDebug.value(RBBI_DEBUG_ARG) : null;
    }

    private RuleBasedBreakIterator() {
        this.fText = new java.text.StringCharacterIterator("");
        this.fBreakCache = new BreakCache();
        this.fPhraseBreaking = false;
        this.fDictionaryCache = new DictionaryCache();
        this.fDictionaryCharCount = 0;
    }

    public static RuleBasedBreakIterator getInstanceFromCompiledRules(InputStream is) throws IOException {
        RuleBasedBreakIterator This = new RuleBasedBreakIterator();
        This.fRData = RBBIDataWrapper.get(ICUBinary.getByteBufferFromInputStreamAndCloseStream(is));
        This.fLookAheadMatches = new int[This.fRData.fFTable.fLookAheadResultsSize];
        return This;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static RuleBasedBreakIterator getInstanceFromCompiledRules(ByteBuffer bytes, boolean phraseBreaking) throws IOException {
        RuleBasedBreakIterator instance = getInstanceFromCompiledRules(bytes);
        instance.fPhraseBreaking = phraseBreaking;
        return instance;
    }

    @Deprecated
    public static RuleBasedBreakIterator getInstanceFromCompiledRules(ByteBuffer bytes) throws IOException {
        RuleBasedBreakIterator This = new RuleBasedBreakIterator();
        This.fRData = RBBIDataWrapper.get(bytes);
        This.fLookAheadMatches = new int[This.fRData.fFTable.fLookAheadResultsSize];
        return This;
    }

    public RuleBasedBreakIterator(String rules) {
        this();
        try {
            ByteArrayOutputStream ruleOS = new ByteArrayOutputStream();
            compileRules(rules, ruleOS);
            this.fRData = RBBIDataWrapper.get(ByteBuffer.wrap(ruleOS.toByteArray()));
            this.fLookAheadMatches = new int[this.fRData.fFTable.fLookAheadResultsSize];
        } catch (IOException e) {
            RuntimeException rte = new RuntimeException("RuleBasedBreakIterator rule compilation internal error: " + e.getMessage());
            throw rte;
        }
    }

    @Override // android.icu.text.BreakIterator
    public Object clone() {
        RuleBasedBreakIterator result = (RuleBasedBreakIterator) super.clone();
        if (this.fText != null) {
            result.fText = (CharacterIterator) this.fText.clone();
        }
        result.fLookAheadMatches = new int[this.fRData.fFTable.fLookAheadResultsSize];
        Objects.requireNonNull(result);
        result.fBreakCache = new BreakCache(this.fBreakCache);
        Objects.requireNonNull(result);
        result.fDictionaryCache = new DictionaryCache(this.fDictionaryCache);
        return result;
    }

    public boolean equals(Object that) {
        if (that == null) {
            return false;
        }
        if (this == that) {
            return true;
        }
        try {
            RuleBasedBreakIterator other = (RuleBasedBreakIterator) that;
            if (this.fRData != other.fRData && (this.fRData == null || other.fRData == null)) {
                return false;
            }
            if (this.fRData != null && other.fRData != null && !this.fRData.fRuleSource.equals(other.fRData.fRuleSource)) {
                return false;
            }
            if (this.fText == null && other.fText == null) {
                return true;
            }
            if (this.fText != null && other.fText != null && this.fText.equals(other.fText)) {
                if (this.fPosition != other.fPosition) {
                    return false;
                }
                return true;
            }
            return false;
        } catch (ClassCastException e) {
            return false;
        }
    }

    public String toString() {
        if (this.fRData == null) {
            return "";
        }
        String retStr = this.fRData.fRuleSource;
        return retStr;
    }

    public int hashCode() {
        return this.fRData.fRuleSource.hashCode();
    }

    @Deprecated
    public void dump(PrintStream out) {
        if (out == null) {
            out = System.out;
        }
        this.fRData.dump(out);
    }

    public static void compileRules(String rules, OutputStream ruleBinary) throws IOException {
        RBBIRuleBuilder.compileRules(rules, ruleBinary);
    }

    @Override // android.icu.text.BreakIterator
    public int first() {
        if (this.fText == null) {
            return -1;
        }
        this.fText.first();
        int start = this.fText.getIndex();
        if (!this.fBreakCache.seek(start)) {
            this.fBreakCache.populateNear(start);
        }
        this.fBreakCache.current();
        return this.fPosition;
    }

    @Override // android.icu.text.BreakIterator
    public int last() {
        if (this.fText == null) {
            return -1;
        }
        int endPos = this.fText.getEndIndex();
        isBoundary(endPos);
        return endPos;
    }

    @Override // android.icu.text.BreakIterator
    public int next(int n) {
        int result = 0;
        if (n > 0) {
            while (n > 0 && result != -1) {
                result = next();
                n--;
            }
            return result;
        }
        if (n < 0) {
            while (n < 0 && result != -1) {
                result = previous();
                n++;
            }
            return result;
        }
        return current();
    }

    @Override // android.icu.text.BreakIterator
    public int next() {
        this.fBreakCache.next();
        if (this.fDone) {
            return -1;
        }
        return this.fPosition;
    }

    @Override // android.icu.text.BreakIterator
    public int previous() {
        this.fBreakCache.previous();
        if (this.fDone) {
            return -1;
        }
        return this.fPosition;
    }

    @Override // android.icu.text.BreakIterator
    public int following(int startPos) {
        if (startPos < this.fText.getBeginIndex()) {
            return first();
        }
        this.fBreakCache.following(CISetIndex32(this.fText, startPos));
        if (this.fDone) {
            return -1;
        }
        return this.fPosition;
    }

    @Override // android.icu.text.BreakIterator
    public int preceding(int offset) {
        if (this.fText == null || offset > this.fText.getEndIndex()) {
            int adjustedOffset = last();
            return adjustedOffset;
        }
        if (offset < this.fText.getBeginIndex()) {
            return first();
        }
        this.fBreakCache.preceding(offset);
        if (this.fDone) {
            return -1;
        }
        return this.fPosition;
    }

    protected static final void checkOffset(int offset, CharacterIterator text) {
        if (offset < text.getBeginIndex() || offset > text.getEndIndex()) {
            throw new IllegalArgumentException("offset out of bounds");
        }
    }

    @Override // android.icu.text.BreakIterator
    public boolean isBoundary(int offset) {
        checkOffset(offset, this.fText);
        int adjustedOffset = CISetIndex32(this.fText, offset);
        boolean result = false;
        if (this.fBreakCache.seek(adjustedOffset) || this.fBreakCache.populateNear(adjustedOffset)) {
            result = this.fBreakCache.current() == offset;
        }
        if (!result) {
            next();
        }
        return result;
    }

    @Override // android.icu.text.BreakIterator
    public int current() {
        if (this.fText != null) {
            return this.fPosition;
        }
        return -1;
    }

    @Override // android.icu.text.BreakIterator
    public int getRuleStatus() {
        int idx = this.fRuleStatusIndex + this.fRData.fStatusTable[this.fRuleStatusIndex];
        int tagVal = this.fRData.fStatusTable[idx];
        return tagVal;
    }

    @Override // android.icu.text.BreakIterator
    public int getRuleStatusVec(int[] fillInArray) {
        int numStatusVals = this.fRData.fStatusTable[this.fRuleStatusIndex];
        if (fillInArray != null) {
            int numToCopy = Math.min(numStatusVals, fillInArray.length);
            for (int i = 0; i < numToCopy; i++) {
                fillInArray[i] = this.fRData.fStatusTable[this.fRuleStatusIndex + i + 1];
            }
        }
        return numStatusVals;
    }

    @Override // android.icu.text.BreakIterator
    public CharacterIterator getText() {
        return this.fText;
    }

    @Override // android.icu.text.BreakIterator
    public void setText(CharacterIterator newText) {
        if (newText != null) {
            this.fBreakCache.reset(newText.getBeginIndex(), 0);
        } else {
            this.fBreakCache.reset();
        }
        this.fDictionaryCache.reset();
        this.fText = newText;
        first();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LanguageBreakEngine getLanguageBreakEngine(int c) {
        LanguageBreakEngine eng;
        Iterator<LanguageBreakEngine> it = gAllBreakEngines.iterator();
        while (it.hasNext()) {
            LanguageBreakEngine candidate = it.next();
            if (candidate.handles(c)) {
                return candidate;
            }
        }
        synchronized (gAllBreakEngines) {
            Iterator<LanguageBreakEngine> it2 = gAllBreakEngines.iterator();
            while (it2.hasNext()) {
                LanguageBreakEngine candidate2 = it2.next();
                if (candidate2.handles(c)) {
                    return candidate2;
                }
            }
            int script = UCharacter.getIntPropertyValue(c, UProperty.SCRIPT);
            if (script == 22 || script == 20) {
                script = 17;
            }
            try {
                switch (script) {
                    case 17:
                        eng = new CjkBreakEngine(false);
                        break;
                    case 18:
                        eng = new CjkBreakEngine(true);
                        break;
                    case 23:
                        eng = new KhmerBreakEngine();
                        break;
                    case 24:
                        eng = new LaoBreakEngine();
                        break;
                    case 28:
                        try {
                            eng = LSTMBreakEngine.create(script, LSTMBreakEngine.createData(script));
                            break;
                        } catch (MissingResourceException e) {
                            eng = new BurmeseBreakEngine();
                            break;
                        }
                    case 38:
                        try {
                            eng = LSTMBreakEngine.create(script, LSTMBreakEngine.createData(script));
                            break;
                        } catch (MissingResourceException e2) {
                            eng = new ThaiBreakEngine();
                            break;
                        }
                    default:
                        gUnhandledBreakEngine.handleChar(c);
                        eng = gUnhandledBreakEngine;
                        break;
                }
            } catch (IOException e3) {
                eng = null;
            }
            if (eng != null && eng != gUnhandledBreakEngine) {
                gAllBreakEngines.add(eng);
            }
            return eng;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int handleNext() {
        int mode;
        String str;
        CodePointTrie trie;
        int i;
        int lookaheadResult;
        int result;
        if (TRACE) {
            System.out.println("Handle Next   pos      char  state category");
        }
        this.fRuleStatusIndex = 0;
        this.fDictionaryCharCount = 0;
        CharacterIterator text = this.fText;
        CodePointTrie trie2 = this.fRData.fTrie;
        char[] stateTable = this.fRData.fFTable.fTable;
        int initialPosition = this.fPosition;
        text.setIndex(initialPosition);
        int result2 = initialPosition;
        int c = text.current();
        if (c >= 55296 && (c = CharacterIteration.nextTrail32(text, c)) == Integer.MAX_VALUE) {
            this.fDone = true;
            return -1;
        }
        char c2 = 1;
        int row = this.fRData.getRowIndex(1);
        short category = 3;
        int flagsState = this.fRData.fFTable.fFlags;
        int dictStart = this.fRData.fFTable.fDictCategoriesStart;
        String str2 = "            ";
        if ((flagsState & 2) == 0) {
            mode = 1;
        } else {
            category = 2;
            if (!TRACE) {
                result = result2;
            } else {
                result = result2;
                System.out.print("            " + RBBIDataWrapper.intToString(text.getIndex(), 5));
                System.out.print(RBBIDataWrapper.intToHexString(c, 10));
                System.out.println(RBBIDataWrapper.intToString(1, 7) + RBBIDataWrapper.intToString(2, 6));
            }
            mode = 0;
            result2 = result;
        }
        while (c2 != 0) {
            if (c == Integer.MAX_VALUE) {
                if (mode == 2) {
                    break;
                }
                mode = 2;
                str = str2;
                trie = trie2;
                category = 1;
            } else if (mode == 1) {
                short category2 = (short) trie2.get(c);
                if (category2 >= dictStart) {
                    this.fDictionaryCharCount++;
                }
                if (!TRACE) {
                    str = str2;
                    trie = trie2;
                    i = 6;
                } else {
                    str = str2;
                    trie = trie2;
                    System.out.print(str2 + RBBIDataWrapper.intToString(text.getIndex(), 5));
                    System.out.print(RBBIDataWrapper.intToHexString(c, 10));
                    i = 6;
                    System.out.println(RBBIDataWrapper.intToString(c2, 7) + RBBIDataWrapper.intToString(category2, 6));
                }
                int c3 = text.next();
                if (c3 < 55296) {
                    c = c3;
                    category = category2;
                } else {
                    c = CharacterIteration.nextTrail32(text, c3);
                    category = category2;
                }
            } else {
                str = str2;
                trie = trie2;
                mode = 1;
            }
            c2 = stateTable[row + 3 + category];
            row = this.fRData.getRowIndex(c2);
            char c4 = stateTable[row + 0];
            if (c4 == 1) {
                int result3 = text.getIndex();
                if (c >= 65536 && c <= 1114111) {
                    result3--;
                }
                this.fRuleStatusIndex = stateTable[row + 2];
                result2 = result3;
            } else if (c4 > 1 && (lookaheadResult = this.fLookAheadMatches[c4]) >= 0) {
                this.fRuleStatusIndex = stateTable[row + 2];
                this.fPosition = lookaheadResult;
                return lookaheadResult;
            }
            char c5 = stateTable[row + 1];
            if (c5 != 0) {
                int pos = text.getIndex();
                if (c >= 65536 && c <= 1114111) {
                    pos--;
                }
                this.fLookAheadMatches[c5] = pos;
            }
            str2 = str;
            trie2 = trie;
        }
        if (result2 == initialPosition) {
            if (TRACE) {
                System.out.println("Iterator did not move. Advancing by 1.");
            }
            text.setIndex(initialPosition);
            CharacterIteration.next32(text);
            result2 = text.getIndex();
            this.fRuleStatusIndex = 0;
        }
        this.fPosition = result2;
        if (TRACE) {
            System.out.println("result = " + result2);
        }
        return result2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int handleSafePrevious(int fromPosition) {
        CharacterIterator text = this.fText;
        CodePointTrie trie = this.fRData.fTrie;
        char[] stateTable = this.fRData.fRTable.fTable;
        CISetIndex32(text, fromPosition);
        if (TRACE) {
            System.out.print("Handle Previous   pos   char  state category");
        }
        if (text.getIndex() == text.getBeginIndex()) {
            return -1;
        }
        char state = 1;
        int row = this.fRData.getRowIndex(1);
        for (int c = CharacterIteration.previous32(text); c != Integer.MAX_VALUE; c = CharacterIteration.previous32(text)) {
            short category = (short) trie.get(c);
            if (TRACE) {
                System.out.print("            " + RBBIDataWrapper.intToString(text.getIndex(), 5));
                System.out.print(RBBIDataWrapper.intToHexString(c, 10));
                System.out.println(RBBIDataWrapper.intToString(state, 7) + RBBIDataWrapper.intToString(category, 6));
            }
            state = stateTable[row + 3 + category];
            row = this.fRData.getRowIndex(state);
            if (state == 0) {
                break;
            }
        }
        int result = text.getIndex();
        if (TRACE) {
            System.out.println("result = " + result);
        }
        return result;
    }

    private static int CISetIndex32(CharacterIterator ci, int index) {
        if (index <= ci.getBeginIndex()) {
            ci.first();
        } else if (index >= ci.getEndIndex()) {
            ci.setIndex(ci.getEndIndex());
        } else if (Character.isLowSurrogate(ci.setIndex(index)) && !Character.isHighSurrogate(ci.previous())) {
            ci.next();
        }
        return ci.getIndex();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public class DictionaryCache {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        int fBoundary;
        DictionaryBreakEngine.DequeI fBreaks;
        int fFirstRuleStatusIndex;
        int fLimit;
        int fOtherRuleStatusIndex;
        int fPositionInCache;
        int fStart;
        int fStatusIndex;

        void reset() {
            this.fPositionInCache = -1;
            this.fStart = 0;
            this.fLimit = 0;
            this.fFirstRuleStatusIndex = 0;
            this.fOtherRuleStatusIndex = 0;
            this.fBreaks.removeAllElements();
        }

        boolean following(int fromPos) {
            if (fromPos >= this.fLimit || fromPos < this.fStart) {
                this.fPositionInCache = -1;
                return false;
            }
            if (this.fPositionInCache >= 0 && this.fPositionInCache < this.fBreaks.size() && this.fBreaks.elementAt(this.fPositionInCache) == fromPos) {
                this.fPositionInCache++;
                if (this.fPositionInCache >= this.fBreaks.size()) {
                    this.fPositionInCache = -1;
                    return false;
                }
                this.fBoundary = this.fBreaks.elementAt(this.fPositionInCache);
                this.fStatusIndex = this.fOtherRuleStatusIndex;
                return true;
            }
            this.fPositionInCache = 0;
            while (this.fPositionInCache < this.fBreaks.size()) {
                int r = this.fBreaks.elementAt(this.fPositionInCache);
                if (r <= fromPos) {
                    this.fPositionInCache++;
                } else {
                    this.fBoundary = r;
                    this.fStatusIndex = this.fOtherRuleStatusIndex;
                    return true;
                }
            }
            this.fPositionInCache = -1;
            return false;
        }

        boolean preceding(int fromPos) {
            if (fromPos <= this.fStart || fromPos > this.fLimit) {
                this.fPositionInCache = -1;
                return false;
            }
            if (fromPos == this.fLimit) {
                this.fPositionInCache = this.fBreaks.size() - 1;
                if (this.fPositionInCache >= 0) {
                }
            }
            if (this.fPositionInCache > 0 && this.fPositionInCache < this.fBreaks.size() && this.fBreaks.elementAt(this.fPositionInCache) == fromPos) {
                this.fPositionInCache--;
                int r = this.fBreaks.elementAt(this.fPositionInCache);
                this.fBoundary = r;
                this.fStatusIndex = r == this.fStart ? this.fFirstRuleStatusIndex : this.fOtherRuleStatusIndex;
                return true;
            }
            if (this.fPositionInCache == 0) {
                this.fPositionInCache = -1;
                return false;
            }
            this.fPositionInCache = this.fBreaks.size() - 1;
            while (this.fPositionInCache >= 0) {
                int r2 = this.fBreaks.elementAt(this.fPositionInCache);
                if (r2 >= fromPos) {
                    this.fPositionInCache--;
                } else {
                    this.fBoundary = r2;
                    this.fStatusIndex = r2 == this.fStart ? this.fFirstRuleStatusIndex : this.fOtherRuleStatusIndex;
                    return true;
                }
            }
            this.fPositionInCache = -1;
            return false;
        }

        void populateDictionary(int startPos, int endPos, int firstRuleStatus, int otherRuleStatus) {
            if (endPos - startPos <= 1) {
                return;
            }
            reset();
            this.fFirstRuleStatusIndex = firstRuleStatus;
            this.fOtherRuleStatusIndex = otherRuleStatus;
            RuleBasedBreakIterator.this.fText.setIndex(startPos);
            int c = CharacterIteration.current32(RuleBasedBreakIterator.this.fText);
            int category = (short) RuleBasedBreakIterator.this.fRData.fTrie.get(c);
            int dictStart = RuleBasedBreakIterator.this.fRData.fFTable.fDictCategoriesStart;
            int foundBreakCount = 0;
            int c2 = c;
            int category2 = category;
            while (true) {
                int current = RuleBasedBreakIterator.this.fText.getIndex();
                if (current < endPos && category2 < dictStart) {
                    c2 = CharacterIteration.next32(RuleBasedBreakIterator.this.fText);
                    category2 = (short) RuleBasedBreakIterator.this.fRData.fTrie.get(c2);
                } else {
                    if (current >= endPos) {
                        break;
                    }
                    LanguageBreakEngine lbe = RuleBasedBreakIterator.this.getLanguageBreakEngine(c2);
                    if (lbe != null) {
                        foundBreakCount += lbe.findBreaks(RuleBasedBreakIterator.this.fText, startPos, endPos, this.fBreaks, RuleBasedBreakIterator.this.fPhraseBreaking);
                    }
                    c2 = CharacterIteration.current32(RuleBasedBreakIterator.this.fText);
                    category2 = (short) RuleBasedBreakIterator.this.fRData.fTrie.get(c2);
                }
            }
            if (foundBreakCount > 0) {
                if (startPos < this.fBreaks.elementAt(0)) {
                    this.fBreaks.offer(startPos);
                }
                if (endPos > this.fBreaks.peek()) {
                    this.fBreaks.push(endPos);
                }
                this.fPositionInCache = 0;
                this.fStart = this.fBreaks.elementAt(0);
                this.fLimit = this.fBreaks.peek();
            }
        }

        DictionaryCache() {
            this.fPositionInCache = -1;
            this.fBreaks = new DictionaryBreakEngine.DequeI();
        }

        DictionaryCache(DictionaryCache src) {
            try {
                this.fBreaks = (DictionaryBreakEngine.DequeI) src.fBreaks.clone();
                this.fPositionInCache = src.fPositionInCache;
                this.fStart = src.fStart;
                this.fLimit = src.fLimit;
                this.fFirstRuleStatusIndex = src.fFirstRuleStatusIndex;
                this.fOtherRuleStatusIndex = src.fOtherRuleStatusIndex;
                this.fBoundary = src.fBoundary;
                this.fStatusIndex = src.fStatusIndex;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public class BreakCache {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final int CACHE_SIZE = 128;
        static final boolean RetainCachePosition = false;
        static final boolean UpdateCachePosition = true;
        int[] fBoundaries;
        int fBufIdx;
        int fEndBufIdx;
        DictionaryBreakEngine.DequeI fSideBuffer;
        int fStartBufIdx;
        short[] fStatuses;
        int fTextIdx;

        BreakCache() {
            this.fBoundaries = new int[128];
            this.fStatuses = new short[128];
            this.fSideBuffer = new DictionaryBreakEngine.DequeI();
            reset();
        }

        void reset(int pos, int ruleStatus) {
            this.fStartBufIdx = 0;
            this.fEndBufIdx = 0;
            this.fTextIdx = pos;
            this.fBufIdx = 0;
            this.fBoundaries[0] = pos;
            this.fStatuses[0] = (short) ruleStatus;
        }

        void reset() {
            reset(0, 0);
        }

        void next() {
            if (this.fBufIdx == this.fEndBufIdx) {
                RuleBasedBreakIterator.this.fDone = !populateFollowing();
                RuleBasedBreakIterator.this.fPosition = this.fTextIdx;
                RuleBasedBreakIterator.this.fRuleStatusIndex = this.fStatuses[this.fBufIdx];
                return;
            }
            this.fBufIdx = modChunkSize(this.fBufIdx + 1);
            RuleBasedBreakIterator ruleBasedBreakIterator = RuleBasedBreakIterator.this;
            int i = this.fBoundaries[this.fBufIdx];
            ruleBasedBreakIterator.fPosition = i;
            this.fTextIdx = i;
            RuleBasedBreakIterator.this.fRuleStatusIndex = this.fStatuses[this.fBufIdx];
        }

        void previous() {
            int initialBufIdx = this.fBufIdx;
            if (this.fBufIdx == this.fStartBufIdx) {
                populatePreceding();
            } else {
                this.fBufIdx = modChunkSize(this.fBufIdx - 1);
                this.fTextIdx = this.fBoundaries[this.fBufIdx];
            }
            RuleBasedBreakIterator.this.fDone = this.fBufIdx == initialBufIdx;
            RuleBasedBreakIterator.this.fPosition = this.fTextIdx;
            RuleBasedBreakIterator.this.fRuleStatusIndex = this.fStatuses[this.fBufIdx];
        }

        void following(int startPos) {
            if (startPos == this.fTextIdx || seek(startPos) || populateNear(startPos)) {
                RuleBasedBreakIterator.this.fDone = false;
                next();
            }
        }

        void preceding(int startPos) {
            if (startPos == this.fTextIdx || seek(startPos) || populateNear(startPos)) {
                if (startPos == this.fTextIdx) {
                    previous();
                } else {
                    current();
                }
            }
        }

        int current() {
            RuleBasedBreakIterator.this.fPosition = this.fTextIdx;
            RuleBasedBreakIterator.this.fRuleStatusIndex = this.fStatuses[this.fBufIdx];
            RuleBasedBreakIterator.this.fDone = false;
            return this.fTextIdx;
        }

        boolean populateNear(int position) {
            boolean retainCache;
            int startOfText = RuleBasedBreakIterator.this.fText.getBeginIndex();
            int aBoundary = -1;
            int ruleStatusIndex = 0;
            if (position > this.fBoundaries[this.fStartBufIdx] - 15 && position < this.fBoundaries[this.fEndBufIdx] + 15) {
                retainCache = true;
            } else if (position <= startOfText + 15) {
                retainCache = false;
                aBoundary = startOfText;
            } else {
                int backupPos = RuleBasedBreakIterator.this.handleSafePrevious(position);
                if (this.fBoundaries[this.fEndBufIdx] < position && this.fBoundaries[this.fEndBufIdx] >= backupPos - 15) {
                    retainCache = true;
                } else if (backupPos < startOfText + 15) {
                    aBoundary = startOfText;
                    retainCache = this.fBoundaries[this.fStartBufIdx] <= position + 15;
                } else {
                    retainCache = false;
                    RuleBasedBreakIterator.this.fPosition = backupPos;
                    aBoundary = RuleBasedBreakIterator.this.handleNext();
                    if (aBoundary == backupPos + 1 || (aBoundary == backupPos + 2 && Character.isHighSurrogate(RuleBasedBreakIterator.this.fText.setIndex(backupPos)) && Character.isLowSurrogate(RuleBasedBreakIterator.this.fText.next()))) {
                        aBoundary = RuleBasedBreakIterator.this.handleNext();
                    }
                    if (aBoundary == -1) {
                        aBoundary = RuleBasedBreakIterator.this.fText.getEndIndex();
                    }
                    ruleStatusIndex = RuleBasedBreakIterator.this.fRuleStatusIndex;
                }
            }
            if (!retainCache) {
                reset(aBoundary, ruleStatusIndex);
            }
            if (this.fBoundaries[this.fEndBufIdx] >= position) {
                if (this.fBoundaries[this.fStartBufIdx] <= position) {
                    return true;
                }
                while (this.fBoundaries[this.fStartBufIdx] > position) {
                    populatePreceding();
                }
                this.fBufIdx = this.fStartBufIdx;
                this.fTextIdx = this.fBoundaries[this.fBufIdx];
                while (this.fTextIdx < position) {
                    next();
                }
                if (this.fTextIdx > position) {
                    previous();
                }
                return true;
            }
            while (this.fBoundaries[this.fEndBufIdx] < position) {
                if (!populateFollowing()) {
                    return false;
                }
            }
            this.fBufIdx = this.fEndBufIdx;
            this.fTextIdx = this.fBoundaries[this.fBufIdx];
            while (this.fTextIdx > position) {
                previous();
            }
            return true;
        }

        boolean populateFollowing() {
            int pos;
            int fromPosition = this.fBoundaries[this.fEndBufIdx];
            short s = this.fStatuses[this.fEndBufIdx];
            if (RuleBasedBreakIterator.this.fDictionaryCache.following(fromPosition)) {
                addFollowing(RuleBasedBreakIterator.this.fDictionaryCache.fBoundary, RuleBasedBreakIterator.this.fDictionaryCache.fStatusIndex, true);
                return true;
            }
            RuleBasedBreakIterator.this.fPosition = fromPosition;
            int pos2 = RuleBasedBreakIterator.this.handleNext();
            if (pos2 == -1) {
                return false;
            }
            int ruleStatusIdx = RuleBasedBreakIterator.this.fRuleStatusIndex;
            if (RuleBasedBreakIterator.this.fDictionaryCharCount > 0) {
                RuleBasedBreakIterator.this.fDictionaryCache.populateDictionary(fromPosition, pos2, s, ruleStatusIdx);
                if (RuleBasedBreakIterator.this.fDictionaryCache.following(fromPosition)) {
                    addFollowing(RuleBasedBreakIterator.this.fDictionaryCache.fBoundary, RuleBasedBreakIterator.this.fDictionaryCache.fStatusIndex, true);
                    return true;
                }
            }
            addFollowing(pos2, ruleStatusIdx, true);
            for (int count = 0; count < 6 && (pos = RuleBasedBreakIterator.this.handleNext()) != -1 && RuleBasedBreakIterator.this.fDictionaryCharCount <= 0; count++) {
                addFollowing(pos, RuleBasedBreakIterator.this.fRuleStatusIndex, false);
            }
            return true;
        }

        boolean populatePreceding() {
            int position;
            int positionStatusIdx;
            int textBegin = RuleBasedBreakIterator.this.fText.getBeginIndex();
            int fromPosition = this.fBoundaries[this.fStartBufIdx];
            if (fromPosition == textBegin) {
                return false;
            }
            if (RuleBasedBreakIterator.this.fDictionaryCache.preceding(fromPosition)) {
                addPreceding(RuleBasedBreakIterator.this.fDictionaryCache.fBoundary, RuleBasedBreakIterator.this.fDictionaryCache.fStatusIndex, true);
                return true;
            }
            int backupPosition = fromPosition;
            do {
                int backupPosition2 = backupPosition - 30;
                if (backupPosition2 <= textBegin) {
                    backupPosition = textBegin;
                } else {
                    backupPosition = RuleBasedBreakIterator.this.handleSafePrevious(backupPosition2);
                }
                if (backupPosition == -1 || backupPosition == textBegin) {
                    position = textBegin;
                    positionStatusIdx = 0;
                } else {
                    RuleBasedBreakIterator.this.fPosition = backupPosition;
                    position = RuleBasedBreakIterator.this.handleNext();
                    if (position == backupPosition + 1 || (position == backupPosition + 2 && Character.isHighSurrogate(RuleBasedBreakIterator.this.fText.setIndex(backupPosition)) && Character.isLowSurrogate(RuleBasedBreakIterator.this.fText.next()))) {
                        position = RuleBasedBreakIterator.this.handleNext();
                    }
                    positionStatusIdx = RuleBasedBreakIterator.this.fRuleStatusIndex;
                }
            } while (position >= fromPosition);
            this.fSideBuffer.removeAllElements();
            this.fSideBuffer.push(position);
            this.fSideBuffer.push(positionStatusIdx);
            do {
                RuleBasedBreakIterator.this.fPosition = position;
                int prevPosition = position;
                int prevStatusIdx = positionStatusIdx;
                position = RuleBasedBreakIterator.this.handleNext();
                positionStatusIdx = RuleBasedBreakIterator.this.fRuleStatusIndex;
                if (position == -1) {
                    break;
                }
                boolean segmentHandledByDictionary = false;
                if (RuleBasedBreakIterator.this.fDictionaryCharCount != 0) {
                    RuleBasedBreakIterator.this.fDictionaryCache.populateDictionary(prevPosition, position, prevStatusIdx, positionStatusIdx);
                    while (RuleBasedBreakIterator.this.fDictionaryCache.following(prevPosition)) {
                        position = RuleBasedBreakIterator.this.fDictionaryCache.fBoundary;
                        positionStatusIdx = RuleBasedBreakIterator.this.fDictionaryCache.fStatusIndex;
                        segmentHandledByDictionary = true;
                        if (position >= fromPosition) {
                            break;
                        }
                        this.fSideBuffer.push(position);
                        this.fSideBuffer.push(positionStatusIdx);
                        prevPosition = position;
                    }
                }
                if (!segmentHandledByDictionary && position < fromPosition) {
                    this.fSideBuffer.push(position);
                    this.fSideBuffer.push(positionStatusIdx);
                }
            } while (position < fromPosition);
            boolean success = false;
            if (!this.fSideBuffer.isEmpty()) {
                int positionStatusIdx2 = this.fSideBuffer.pop();
                int position2 = this.fSideBuffer.pop();
                addPreceding(position2, positionStatusIdx2, true);
                success = true;
            }
            while (!this.fSideBuffer.isEmpty()) {
                int positionStatusIdx3 = this.fSideBuffer.pop();
                int position3 = this.fSideBuffer.pop();
                if (!addPreceding(position3, positionStatusIdx3, false)) {
                    break;
                }
            }
            return success;
        }

        void addFollowing(int position, int ruleStatusIdx, boolean update) {
            int nextIdx = modChunkSize(this.fEndBufIdx + 1);
            if (nextIdx == this.fStartBufIdx) {
                this.fStartBufIdx = modChunkSize(this.fStartBufIdx + 6);
            }
            this.fBoundaries[nextIdx] = position;
            this.fStatuses[nextIdx] = (short) ruleStatusIdx;
            this.fEndBufIdx = nextIdx;
            if (update) {
                this.fBufIdx = nextIdx;
                this.fTextIdx = position;
            }
        }

        boolean addPreceding(int position, int ruleStatusIdx, boolean update) {
            int nextIdx = modChunkSize(this.fStartBufIdx - 1);
            if (nextIdx == this.fEndBufIdx) {
                if (this.fBufIdx == this.fEndBufIdx && !update) {
                    return false;
                }
                this.fEndBufIdx = modChunkSize(this.fEndBufIdx - 1);
            }
            this.fBoundaries[nextIdx] = position;
            this.fStatuses[nextIdx] = (short) ruleStatusIdx;
            this.fStartBufIdx = nextIdx;
            if (update) {
                this.fBufIdx = nextIdx;
                this.fTextIdx = position;
            }
            return true;
        }

        boolean seek(int pos) {
            if (pos < this.fBoundaries[this.fStartBufIdx] || pos > this.fBoundaries[this.fEndBufIdx]) {
                return false;
            }
            if (pos == this.fBoundaries[this.fStartBufIdx]) {
                this.fBufIdx = this.fStartBufIdx;
                this.fTextIdx = this.fBoundaries[this.fBufIdx];
                return true;
            }
            if (pos == this.fBoundaries[this.fEndBufIdx]) {
                this.fBufIdx = this.fEndBufIdx;
                this.fTextIdx = this.fBoundaries[this.fBufIdx];
                return true;
            }
            int min = this.fStartBufIdx;
            int max = this.fEndBufIdx;
            while (min != max) {
                int probe = modChunkSize(((min + max) + (min > max ? 128 : 0)) / 2);
                if (this.fBoundaries[probe] > pos) {
                    max = probe;
                } else {
                    min = modChunkSize(probe + 1);
                }
            }
            this.fBufIdx = modChunkSize(max - 1);
            this.fTextIdx = this.fBoundaries[this.fBufIdx];
            return true;
        }

        BreakCache(BreakCache src) {
            this.fBoundaries = new int[128];
            this.fStatuses = new short[128];
            this.fSideBuffer = new DictionaryBreakEngine.DequeI();
            this.fStartBufIdx = src.fStartBufIdx;
            this.fEndBufIdx = src.fEndBufIdx;
            this.fTextIdx = src.fTextIdx;
            this.fBufIdx = src.fBufIdx;
            this.fBoundaries = (int[]) src.fBoundaries.clone();
            this.fStatuses = (short[]) src.fStatuses.clone();
            this.fSideBuffer = new DictionaryBreakEngine.DequeI();
        }

        void dumpCache() {
            System.out.printf("fTextIdx:%d   fBufIdx:%d%n", Integer.valueOf(this.fTextIdx), Integer.valueOf(this.fBufIdx));
            int i = this.fStartBufIdx;
            while (true) {
                System.out.printf("%d  %d%n", Integer.valueOf(i), Integer.valueOf(this.fBoundaries[i]));
                if (i != this.fEndBufIdx) {
                    i = modChunkSize(i + 1);
                } else {
                    return;
                }
            }
        }

        private final int modChunkSize(int index) {
            return index & 127;
        }
    }
}
