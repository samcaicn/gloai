package android.icu.text;

import android.icu.impl.Utility;
import android.icu.text.RuleBasedTransliterator;
import android.icu.text.Transliterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class TransliterationRule {
    static final int ANCHOR_END = 2;
    static final int ANCHOR_START = 1;
    private StringMatcher anteContext;
    private int anteContextLength;
    private final RuleBasedTransliterator.Data data;
    byte flags;
    private StringMatcher key;
    private int keyLength;
    private UnicodeReplacer output;
    private String pattern;
    private StringMatcher postContext;
    UnicodeMatcher[] segments;

    public TransliterationRule(String input, int anteContextPos, int postContextPos, String output, int cursorPos, int cursorOffset, UnicodeMatcher[] segs, boolean anchorStart, boolean anchorEnd, RuleBasedTransliterator.Data theData) {
        int cursorPos2 = cursorPos;
        this.data = theData;
        if (anteContextPos < 0) {
            this.anteContextLength = 0;
        } else {
            if (anteContextPos > input.length()) {
                throw new IllegalArgumentException("Invalid ante context");
            }
            this.anteContextLength = anteContextPos;
        }
        if (postContextPos < 0) {
            this.keyLength = input.length() - this.anteContextLength;
        } else {
            if (postContextPos >= this.anteContextLength && postContextPos <= input.length()) {
                this.keyLength = postContextPos - this.anteContextLength;
            }
            throw new IllegalArgumentException("Invalid post context");
        }
        if (cursorPos2 < 0) {
            cursorPos2 = output.length();
        } else if (cursorPos2 > output.length()) {
            throw new IllegalArgumentException("Invalid cursor position");
        }
        this.segments = segs;
        this.pattern = input;
        this.flags = (byte) 0;
        if (anchorStart) {
            this.flags = (byte) (this.flags | 1);
        }
        if (anchorEnd) {
            this.flags = (byte) (this.flags | 2);
        }
        this.anteContext = null;
        if (this.anteContextLength > 0) {
            this.anteContext = new StringMatcher(this.pattern.substring(0, this.anteContextLength), 0, this.data);
        }
        this.key = null;
        if (this.keyLength > 0) {
            this.key = new StringMatcher(this.pattern.substring(this.anteContextLength, this.anteContextLength + this.keyLength), 0, this.data);
        }
        int postContextLength = (this.pattern.length() - this.keyLength) - this.anteContextLength;
        this.postContext = null;
        if (postContextLength > 0) {
            this.postContext = new StringMatcher(this.pattern.substring(this.anteContextLength + this.keyLength), 0, this.data);
        }
        this.output = new StringReplacer(output, cursorPos2 + cursorOffset, this.data);
    }

    public int getAnteContextLength() {
        return this.anteContextLength + ((this.flags & 1) == 0 ? 0 : 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int getIndexValue() {
        if (this.anteContextLength == this.pattern.length()) {
            return -1;
        }
        int c = UTF16.charAt(this.pattern, this.anteContextLength);
        if (this.data.lookupMatcher(c) == null) {
            return c & 255;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean matchesIndexValue(int v) {
        UnicodeMatcher m = this.key != null ? this.key : this.postContext;
        if (m != null) {
            return m.matchesIndexValue(v);
        }
        return true;
    }

    public boolean masks(TransliterationRule r2) {
        int len = this.pattern.length();
        int left = this.anteContextLength;
        int left2 = r2.anteContextLength;
        int right = this.pattern.length() - left;
        int right2 = r2.pattern.length() - left2;
        if (left != left2 || right != right2 || this.keyLength > r2.keyLength || !r2.pattern.regionMatches(0, this.pattern, 0, len)) {
            return left <= left2 && (right < right2 || (right == right2 && this.keyLength <= r2.keyLength)) && r2.pattern.regionMatches(left2 - left, this.pattern, 0, len);
        }
        if (this.flags != r2.flags) {
            if ((this.flags & 1) == 0 && (this.flags & 2) == 0) {
                return true;
            }
            return ((r2.flags & 1) == 0 || (r2.flags & 2) == 0) ? false : true;
        }
        return true;
    }

    static final int posBefore(Replaceable str, int pos) {
        if (pos > 0) {
            return pos - UTF16.getCharCount(str.char32At(pos - 1));
        }
        return pos - 1;
    }

    static final int posAfter(Replaceable str, int pos) {
        if (pos >= 0 && pos < str.length()) {
            return UTF16.getCharCount(str.char32At(pos)) + pos;
        }
        return pos + 1;
    }

    public int matchAndReplace(Replaceable text, Transliterator.Position pos, boolean incremental) {
        int match;
        if (this.segments != null) {
            for (int i = 0; i < this.segments.length; i++) {
                ((StringMatcher) this.segments[i]).resetMatch();
            }
        }
        int anteLimit = posBefore(text, pos.contextStart);
        int[] intRef = {posBefore(text, pos.start)};
        if (this.anteContext != null && this.anteContext.matches(text, intRef, anteLimit, false) != 2) {
            return 0;
        }
        int match2 = intRef[0];
        int minOText = posAfter(text, match2);
        if ((this.flags & 1) != 0 && match2 != anteLimit) {
            return 0;
        }
        intRef[0] = pos.start;
        if (this.key != null && (match = this.key.matches(text, intRef, pos.limit, incremental)) != 2) {
            return match;
        }
        int match3 = intRef[0];
        if (this.postContext != null) {
            if (incremental && match3 == pos.limit) {
                return 1;
            }
            int match4 = this.postContext.matches(text, intRef, pos.contextLimit, incremental);
            if (match4 != 2) {
                return match4;
            }
        }
        int oText = intRef[0];
        if ((this.flags & 2) != 0) {
            if (oText != pos.contextLimit) {
                return 0;
            }
            if (incremental) {
                return 1;
            }
        }
        int newLength = this.output.replace(text, pos.start, match3, intRef);
        int lenDelta = newLength - (match3 - pos.start);
        int newStart = intRef[0];
        pos.limit += lenDelta;
        pos.contextLimit += lenDelta;
        pos.start = Math.max(minOText, Math.min(Math.min(oText + lenDelta, pos.limit), newStart));
        return 2;
    }

    public String toRule(boolean escapeUnprintable) {
        StringBuffer rule = new StringBuffer();
        StringBuffer quoteBuf = new StringBuffer();
        boolean emitBraces = (this.anteContext == null && this.postContext == null) ? false : true;
        if ((this.flags & 1) != 0) {
            rule.append('^');
        }
        Utility.appendToRule(rule, this.anteContext, escapeUnprintable, quoteBuf);
        if (emitBraces) {
            Utility.appendToRule(rule, 123, true, escapeUnprintable, quoteBuf);
        }
        Utility.appendToRule(rule, this.key, escapeUnprintable, quoteBuf);
        if (emitBraces) {
            Utility.appendToRule(rule, 125, true, escapeUnprintable, quoteBuf);
        }
        Utility.appendToRule(rule, this.postContext, escapeUnprintable, quoteBuf);
        if ((this.flags & 2) != 0) {
            rule.append(SymbolTable.SYMBOL_REF);
        }
        Utility.appendToRule(rule, " > ", true, escapeUnprintable, quoteBuf);
        Utility.appendToRule(rule, this.output.toReplacerPattern(escapeUnprintable), true, escapeUnprintable, quoteBuf);
        Utility.appendToRule(rule, 59, true, escapeUnprintable, quoteBuf);
        return rule.toString();
    }

    public String toString() {
        return '{' + toRule(true) + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addSourceTargetSet(UnicodeSet filter, UnicodeSet sourceSet, UnicodeSet targetSet, UnicodeSet revisiting) {
        int limit = this.anteContextLength + this.keyLength;
        UnicodeSet tempSource = new UnicodeSet();
        UnicodeSet temp = new UnicodeSet();
        int i = this.anteContextLength;
        while (i < limit) {
            int ch = UTF16.charAt(this.pattern, i);
            i += UTF16.getCharCount(ch);
            UnicodeMatcher matcher = this.data.lookupMatcher(ch);
            if (matcher == null) {
                if (!filter.contains(ch)) {
                    return;
                } else {
                    tempSource.add(ch);
                }
            } else {
                try {
                    if (!filter.containsSome((UnicodeSet) matcher)) {
                        return;
                    } else {
                        matcher.addMatchSetTo(tempSource);
                    }
                } catch (ClassCastException e) {
                    temp.clear();
                    matcher.addMatchSetTo(temp);
                    if (!filter.containsSome(temp)) {
                        return;
                    } else {
                        tempSource.addAll(temp);
                    }
                }
            }
        }
        sourceSet.addAll(tempSource);
        this.output.addReplacementSetTo(targetSet);
    }
}
