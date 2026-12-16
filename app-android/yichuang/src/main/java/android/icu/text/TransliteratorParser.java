package android.icu.text;

import android.icu.impl.IllegalIcuArgumentException;
import android.icu.impl.PatternProps;
import android.icu.impl.Utility;
import android.icu.lang.UCharacter;
import android.icu.text.Normalizer;
import android.icu.text.RuleBasedTransliterator;
import android.icu.text.TransliteratorIDParser;
import java.text.ParsePosition;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class TransliteratorParser {
    private static final char ALT_FORWARD_RULE_OP = 8594;
    private static final char ALT_FUNCTION = 8710;
    private static final char ALT_FWDREV_RULE_OP = 8596;
    private static final char ALT_REVERSE_RULE_OP = 8592;
    private static final char ANCHOR_START = '^';
    private static final char CONTEXT_ANTE = '{';
    private static final char CONTEXT_POST = '}';
    private static final char CURSOR_OFFSET = '@';
    private static final char CURSOR_POS = '|';
    private static final char DOT = '.';
    private static final String DOT_SET = "[^[:Zp:][:Zl:]\\r\\n$]";
    private static final char END_OF_RULE = ';';
    private static final char ESCAPE = '\\';
    private static final char FORWARD_RULE_OP = '>';
    private static final char FUNCTION = '&';
    private static final char FWDREV_RULE_OP = '~';
    private static final String HALF_ENDERS = "=><←→↔;";
    private static final String ID_TOKEN = "::";
    private static final int ID_TOKEN_LEN = 2;
    private static final char KLEENE_STAR = '*';
    private static final char ONE_OR_MORE = '+';
    private static final String OPERATORS = "=><←→↔";
    private static final char QUOTE = '\'';
    private static final char REVERSE_RULE_OP = '<';
    private static final char RULE_COMMENT_CHAR = '#';
    private static final char SEGMENT_CLOSE = ')';
    private static final char SEGMENT_OPEN = '(';
    private static final char VARIABLE_DEF_OP = '=';
    private static final char ZERO_OR_ONE = '?';
    public UnicodeSet compoundFilter;
    private RuleBasedTransliterator.Data curData;
    public List<RuleBasedTransliterator.Data> dataVector;
    private int direction;
    private int dotStandIn = -1;
    public List<String> idBlockVector;
    private ParseData parseData;
    private List<StringMatcher> segmentObjects;
    private StringBuffer segmentStandins;
    private String undefinedVariableName;
    private char variableLimit;
    private Map<String, char[]> variableNames;
    private char variableNext;
    private List<Object> variablesVector;
    private static UnicodeSet ILLEGAL_TOP = new UnicodeSet("[\\)]");
    private static UnicodeSet ILLEGAL_SEG = new UnicodeSet("[\\{\\}\\|\\@]");
    private static UnicodeSet ILLEGAL_FUNC = new UnicodeSet("[\\^\\(\\.\\*\\+\\?\\{\\}\\|\\@]");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public class ParseData implements SymbolTable {
        private ParseData() {
        }

        @Override // android.icu.text.SymbolTable
        public char[] lookup(String name) {
            return (char[]) TransliteratorParser.this.variableNames.get(name);
        }

        @Override // android.icu.text.SymbolTable
        public UnicodeMatcher lookupMatcher(int ch) {
            int i = ch - TransliteratorParser.this.curData.variablesBase;
            if (i >= 0 && i < TransliteratorParser.this.variablesVector.size()) {
                return (UnicodeMatcher) TransliteratorParser.this.variablesVector.get(i);
            }
            return null;
        }

        @Override // android.icu.text.SymbolTable
        public String parseReference(String text, ParsePosition pos, int limit) {
            int start = pos.getIndex();
            int i = start;
            while (i < limit) {
                char c = text.charAt(i);
                if ((i == start && !UCharacter.isUnicodeIdentifierStart(c)) || !UCharacter.isUnicodeIdentifierPart(c)) {
                    break;
                }
                i++;
            }
            if (i == start) {
                return null;
            }
            pos.setIndex(i);
            return text.substring(start, i);
        }

        public boolean isMatcher(int ch) {
            int i = ch - TransliteratorParser.this.curData.variablesBase;
            if (i >= 0 && i < TransliteratorParser.this.variablesVector.size()) {
                return TransliteratorParser.this.variablesVector.get(i) instanceof UnicodeMatcher;
            }
            return true;
        }

        public boolean isReplacer(int ch) {
            int i = ch - TransliteratorParser.this.curData.variablesBase;
            if (i >= 0 && i < TransliteratorParser.this.variablesVector.size()) {
                return TransliteratorParser.this.variablesVector.get(i) instanceof UnicodeReplacer;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class RuleBody {
        abstract String handleNextLine();

        abstract void reset();

        private RuleBody() {
        }

        String nextLine() {
            String s;
            String s2 = handleNextLine();
            if (s2 != null && s2.length() > 0 && s2.charAt(s2.length() - 1) == '\\') {
                StringBuilder b = new StringBuilder(s2);
                do {
                    b.deleteCharAt(b.length() - 1);
                    s = handleNextLine();
                    if (s != null) {
                        b.append(s);
                        if (s.length() <= 0) {
                            break;
                        }
                    } else {
                        break;
                    }
                } while (s.charAt(s.length() - 1) == '\\');
                return b.toString();
            }
            return s2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class RuleArray extends RuleBody {
        String[] array;
        int i;

        public RuleArray(String[] array) {
            super();
            this.array = array;
            this.i = 0;
        }

        @Override // android.icu.text.TransliteratorParser.RuleBody
        public String handleNextLine() {
            if (this.i >= this.array.length) {
                return null;
            }
            String[] strArr = this.array;
            int i = this.i;
            this.i = i + 1;
            return strArr[i];
        }

        @Override // android.icu.text.TransliteratorParser.RuleBody
        public void reset() {
            this.i = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class RuleHalf {
        public boolean anchorEnd;
        public boolean anchorStart;
        public int ante;
        public int cursor;
        public int cursorOffset;
        private int cursorOffsetPos;
        private int nextSegmentNumber;
        public int post;
        public String text;

        private RuleHalf() {
            this.cursor = -1;
            this.ante = -1;
            this.post = -1;
            this.cursorOffset = 0;
            this.cursorOffsetPos = 0;
            this.anchorStart = false;
            this.anchorEnd = false;
            this.nextSegmentNumber = 1;
        }

        public int parse(String rule, int pos, int limit, TransliteratorParser parser) {
            StringBuffer buf = new StringBuffer();
            int pos2 = parseSection(rule, pos, limit, parser, buf, TransliteratorParser.ILLEGAL_TOP, false);
            this.text = buf.toString();
            if (this.cursorOffset > 0 && this.cursor != this.cursorOffsetPos) {
                TransliteratorParser.syntaxError("Misplaced |", rule, pos);
            }
            return pos2;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0113. Please report as an issue. */
        private int parseSection(String rule, int pos, int limit, TransliteratorParser parser, StringBuffer buf, UnicodeSet illegal, boolean isSegment) {
            int i;
            int i2;
            ParsePosition pp;
            int pos2;
            int varLimit;
            int quoteLimit;
            int bufStart;
            RuleHalf ruleHalf;
            int[] iref;
            ParsePosition pp2;
            int quoteLimit2;
            int pos3;
            int qlimit;
            int qstart;
            int min;
            char c;
            RuleHalf ruleHalf2 = this;
            int[] iref2 = new int[1];
            int bufStart2 = buf.length();
            ParsePosition pp3 = null;
            int quoteStart = -1;
            int quoteLimit3 = -1;
            int varStart = -1;
            int varLimit2 = -1;
            int pos4 = pos;
            while (pos4 < limit) {
                int pos5 = pos4 + 1;
                char c2 = rule.charAt(pos4);
                if (PatternProps.isWhiteSpace(c2)) {
                    pos4 = pos5;
                } else {
                    if (TransliteratorParser.HALF_ENDERS.indexOf(c2) >= 0) {
                        if (!isSegment) {
                            i = varLimit2;
                            i2 = quoteLimit3;
                        } else {
                            TransliteratorParser.syntaxError("Unclosed segment", rule, pos);
                            i = varLimit2;
                            i2 = quoteLimit3;
                        }
                    } else {
                        if (ruleHalf2.anchorEnd) {
                            TransliteratorParser.syntaxError("Malformed variable reference", rule, pos);
                        }
                        if (UnicodeSet.resemblesPattern(rule, pos5 - 1)) {
                            if (pp3 != null) {
                                pp = pp3;
                            } else {
                                pp = new ParsePosition(0);
                            }
                            pp.setIndex(pos5 - 1);
                            buf.append(parser.parseSet(rule, pp));
                            pp3 = pp;
                            pos4 = pp.getIndex();
                        } else if (c2 == '\\') {
                            if (pos5 == limit) {
                                TransliteratorParser.syntaxError("Trailing backslash", rule, pos);
                            }
                            int cpAndLength = Utility.unescapeAndLengthAt(rule, pos5);
                            if (cpAndLength < 0) {
                                TransliteratorParser.syntaxError("Malformed escape", rule, pos);
                            }
                            int escaped = Utility.cpFromCodePointAndLength(cpAndLength);
                            int pos6 = Utility.lengthFromCodePointAndLength(cpAndLength) + pos5;
                            parser.checkVariableRange(escaped, rule, pos);
                            UTF16.append(buf, escaped);
                            pos4 = pos6;
                        } else if (c2 == '\'') {
                            int iq = rule.indexOf(39, pos5);
                            if (iq == pos5) {
                                buf.append(c2);
                                pos4 = pos5 + 1;
                            } else {
                                quoteStart = buf.length();
                                while (true) {
                                    if (iq < 0) {
                                        TransliteratorParser.syntaxError("Unterminated quote", rule, pos);
                                    }
                                    buf.append(rule.substring(pos5, iq));
                                    pos5 = iq + 1;
                                    if (pos5 < limit && rule.charAt(pos5) == '\'') {
                                        iq = rule.indexOf(39, pos5 + 1);
                                    }
                                }
                                quoteLimit3 = buf.length();
                                for (int iq2 = quoteStart; iq2 < quoteLimit3; iq2++) {
                                    parser.checkVariableRange(buf.charAt(iq2), rule, pos);
                                }
                                pos4 = pos5;
                            }
                        } else {
                            parser.checkVariableRange(c2, rule, pos);
                            if (illegal.contains(c2)) {
                                TransliteratorParser.syntaxError("Illegal character '" + c2 + '\'', rule, pos);
                            }
                            switch (c2) {
                                case '$':
                                    pos2 = pos5;
                                    varLimit = varLimit2;
                                    quoteLimit = quoteLimit3;
                                    bufStart = bufStart2;
                                    int[] iref3 = iref2;
                                    if (pos2 == limit) {
                                        ruleHalf = this;
                                        iref = iref3;
                                        ruleHalf.anchorEnd = true;
                                        quoteLimit2 = 1;
                                        pos4 = pos2;
                                        varLimit2 = varLimit;
                                        ruleHalf2 = ruleHalf;
                                        iref2 = iref;
                                        quoteLimit3 = quoteLimit;
                                        bufStart2 = bufStart;
                                        break;
                                    } else {
                                        ruleHalf = this;
                                        iref = iref3;
                                        int r = UCharacter.digit(rule.charAt(pos2), 10);
                                        if (r >= 1 && r <= 9) {
                                            iref[0] = pos2;
                                            int r2 = Utility.parseNumber(rule, iref, 10);
                                            if (r2 < 0) {
                                                TransliteratorParser.syntaxError("Undefined segment reference", rule, pos);
                                            }
                                            pos3 = iref[0];
                                            buf.append(parser.getSegmentStandin(r2));
                                            varLimit2 = varLimit;
                                            quoteLimit2 = 1;
                                        } else {
                                            if (pp3 != null) {
                                                pp2 = pp3;
                                            } else {
                                                pp2 = new ParsePosition(0);
                                            }
                                            pp2.setIndex(pos2);
                                            String name = parser.parseData.parseReference(rule, pp2, limit);
                                            if (name == null) {
                                                quoteLimit2 = 1;
                                                ruleHalf.anchorEnd = true;
                                                pp3 = pp2;
                                                pos4 = pos2;
                                                varLimit2 = varLimit;
                                                ruleHalf2 = ruleHalf;
                                                iref2 = iref;
                                                quoteLimit3 = quoteLimit;
                                                bufStart2 = bufStart;
                                            } else {
                                                quoteLimit2 = 1;
                                                int pos7 = pp2.getIndex();
                                                varStart = buf.length();
                                                parser.appendVariableDef(name, buf);
                                                pp3 = pp2;
                                                pos3 = pos7;
                                                varLimit2 = buf.length();
                                            }
                                        }
                                        pos4 = pos3;
                                        ruleHalf2 = ruleHalf;
                                        iref2 = iref;
                                        quoteLimit3 = quoteLimit;
                                        bufStart2 = bufStart;
                                    }
                                    break;
                                case '&':
                                case 8710:
                                    int varLimit3 = varLimit2;
                                    quoteLimit = quoteLimit3;
                                    bufStart = bufStart2;
                                    int[] iref4 = iref2;
                                    iref4[0] = pos5;
                                    TransliteratorIDParser.SingleID single = TransliteratorIDParser.parseFilterID(rule, iref4);
                                    if (single == null || !Utility.parseChar(rule, iref4, TransliteratorParser.SEGMENT_OPEN)) {
                                        TransliteratorParser.syntaxError("Invalid function", rule, pos);
                                    }
                                    Transliterator t = single.getInstance();
                                    if (t == null) {
                                        TransliteratorParser.syntaxError("Invalid function ID", rule, pos);
                                    }
                                    int bufSegStart = buf.length();
                                    int pos8 = parseSection(rule, iref4[0], limit, parser, buf, TransliteratorParser.ILLEGAL_FUNC, true);
                                    FunctionReplacer r3 = new FunctionReplacer(t, new StringReplacer(buf.substring(bufSegStart), parser.curData));
                                    buf.setLength(bufSegStart);
                                    buf.append(parser.generateStandInFor(r3));
                                    quoteLimit2 = 1;
                                    pos4 = pos8;
                                    varLimit2 = varLimit3;
                                    iref = iref4;
                                    ruleHalf = this;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                                case '(':
                                    int bufSegStart2 = buf.length();
                                    int segmentNumber = ruleHalf2.nextSegmentNumber;
                                    ruleHalf2.nextSegmentNumber = segmentNumber + 1;
                                    quoteLimit = quoteLimit3;
                                    bufStart = bufStart2;
                                    int pos9 = parseSection(rule, pos5, limit, parser, buf, TransliteratorParser.ILLEGAL_SEG, true);
                                    StringMatcher m = new StringMatcher(buf.substring(bufSegStart2), segmentNumber, parser.curData);
                                    parser.setSegmentObject(segmentNumber, m);
                                    buf.setLength(bufSegStart2);
                                    buf.append(parser.getSegmentStandin(segmentNumber));
                                    quoteLimit2 = 1;
                                    pos4 = pos9;
                                    iref = iref2;
                                    varLimit2 = varLimit2;
                                    ruleHalf = this;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                                case ')':
                                    i = varLimit2;
                                    i2 = quoteLimit3;
                                    break;
                                case '*':
                                case '+':
                                case '?':
                                    if (isSegment && buf.length() == bufStart2) {
                                        TransliteratorParser.syntaxError("Misplaced quantifier", rule, pos);
                                        pos2 = pos5;
                                        varLimit = varLimit2;
                                        quoteLimit = quoteLimit3;
                                        bufStart = bufStart2;
                                        iref = iref2;
                                        ruleHalf = ruleHalf2;
                                        quoteLimit2 = 1;
                                    } else {
                                        if (buf.length() == quoteLimit3) {
                                            int qstart2 = quoteStart;
                                            qlimit = quoteLimit3;
                                            qstart = qstart2;
                                        } else {
                                            int qstart3 = buf.length();
                                            if (qstart3 == varLimit2) {
                                                int qstart4 = varStart;
                                                qlimit = varLimit2;
                                                qstart = qstart4;
                                            } else {
                                                int qstart5 = buf.length();
                                                int qstart6 = qstart5 - 1;
                                                qlimit = qstart6 + 1;
                                                qstart = qstart6;
                                            }
                                        }
                                        try {
                                            UnicodeMatcher m2 = new StringMatcher(buf.toString(), qstart, qlimit, 0, parser.curData);
                                            switch (c2) {
                                                case '+':
                                                    min = 1;
                                                    c = 65535;
                                                    break;
                                                case '?':
                                                    min = 0;
                                                    c = 1;
                                                    break;
                                                default:
                                                    min = 0;
                                                    c = 65535;
                                                    break;
                                            }
                                            int max = varLimit2;
                                            UnicodeMatcher m3 = new Quantifier(m2, min, c);
                                            buf.setLength(qstart);
                                            buf.append(parser.generateStandInFor(m3));
                                            pos2 = pos5;
                                            bufStart = bufStart2;
                                            iref = iref2;
                                            ruleHalf = ruleHalf2;
                                            varLimit = max;
                                            quoteLimit = quoteLimit3;
                                            quoteLimit2 = 1;
                                        } catch (RuntimeException e) {
                                            String precontext = pos5 < 50 ? rule.substring(0, pos5) : "..." + rule.substring(pos5 - 50, pos5);
                                            String postContext = limit - pos5 <= 50 ? rule.substring(pos5, limit) : rule.substring(pos5, pos5 + 50) + "...";
                                            throw new IllegalIcuArgumentException("Failure in rule: " + precontext + "$$$" + postContext).initCause((Throwable) e);
                                        }
                                    }
                                    pos4 = pos2;
                                    varLimit2 = varLimit;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                                case '.':
                                    buf.append(parser.getDotStandIn());
                                    pos2 = pos5;
                                    varLimit = varLimit2;
                                    quoteLimit = quoteLimit3;
                                    bufStart = bufStart2;
                                    iref = iref2;
                                    ruleHalf = ruleHalf2;
                                    quoteLimit2 = 1;
                                    pos4 = pos2;
                                    varLimit2 = varLimit;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                                case '@':
                                    if (ruleHalf2.cursorOffset < 0) {
                                        if (buf.length() > 0) {
                                            TransliteratorParser.syntaxError("Misplaced " + c2, rule, pos);
                                        }
                                        ruleHalf2.cursorOffset--;
                                        pos2 = pos5;
                                        varLimit = varLimit2;
                                        quoteLimit = quoteLimit3;
                                        bufStart = bufStart2;
                                        iref = iref2;
                                        ruleHalf = ruleHalf2;
                                        quoteLimit2 = 1;
                                    } else if (ruleHalf2.cursorOffset > 0) {
                                        if (buf.length() != ruleHalf2.cursorOffsetPos || ruleHalf2.cursor >= 0) {
                                            TransliteratorParser.syntaxError("Misplaced " + c2, rule, pos);
                                        }
                                        ruleHalf2.cursorOffset++;
                                        pos2 = pos5;
                                        varLimit = varLimit2;
                                        quoteLimit = quoteLimit3;
                                        bufStart = bufStart2;
                                        iref = iref2;
                                        ruleHalf = ruleHalf2;
                                        quoteLimit2 = 1;
                                    } else if (ruleHalf2.cursor == 0 && buf.length() == 0) {
                                        ruleHalf2.cursorOffset = -1;
                                        pos2 = pos5;
                                        varLimit = varLimit2;
                                        quoteLimit = quoteLimit3;
                                        bufStart = bufStart2;
                                        iref = iref2;
                                        ruleHalf = ruleHalf2;
                                        quoteLimit2 = 1;
                                    } else if (ruleHalf2.cursor < 0) {
                                        ruleHalf2.cursorOffsetPos = buf.length();
                                        ruleHalf2.cursorOffset = 1;
                                        pos2 = pos5;
                                        varLimit = varLimit2;
                                        quoteLimit = quoteLimit3;
                                        bufStart = bufStart2;
                                        iref = iref2;
                                        ruleHalf = ruleHalf2;
                                        quoteLimit2 = 1;
                                    } else {
                                        TransliteratorParser.syntaxError("Misplaced " + c2, rule, pos);
                                        pos2 = pos5;
                                        varLimit = varLimit2;
                                        quoteLimit = quoteLimit3;
                                        bufStart = bufStart2;
                                        iref = iref2;
                                        ruleHalf = ruleHalf2;
                                        quoteLimit2 = 1;
                                    }
                                    pos4 = pos2;
                                    varLimit2 = varLimit;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                                case '^':
                                    if (buf.length() == 0 && !ruleHalf2.anchorStart) {
                                        ruleHalf2.anchorStart = true;
                                        pos2 = pos5;
                                        varLimit = varLimit2;
                                        quoteLimit = quoteLimit3;
                                        bufStart = bufStart2;
                                        iref = iref2;
                                        ruleHalf = ruleHalf2;
                                        quoteLimit2 = 1;
                                    } else {
                                        TransliteratorParser.syntaxError("Misplaced anchor start", rule, pos);
                                        pos2 = pos5;
                                        varLimit = varLimit2;
                                        quoteLimit = quoteLimit3;
                                        bufStart = bufStart2;
                                        iref = iref2;
                                        ruleHalf = ruleHalf2;
                                        quoteLimit2 = 1;
                                    }
                                    pos4 = pos2;
                                    varLimit2 = varLimit;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                                case '{':
                                    if (ruleHalf2.ante >= 0) {
                                        TransliteratorParser.syntaxError("Multiple ante contexts", rule, pos);
                                    }
                                    ruleHalf2.ante = buf.length();
                                    pos2 = pos5;
                                    varLimit = varLimit2;
                                    quoteLimit = quoteLimit3;
                                    bufStart = bufStart2;
                                    iref = iref2;
                                    ruleHalf = ruleHalf2;
                                    quoteLimit2 = 1;
                                    pos4 = pos2;
                                    varLimit2 = varLimit;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                                case '|':
                                    if (ruleHalf2.cursor >= 0) {
                                        TransliteratorParser.syntaxError("Multiple cursors", rule, pos);
                                    }
                                    ruleHalf2.cursor = buf.length();
                                    pos2 = pos5;
                                    varLimit = varLimit2;
                                    quoteLimit = quoteLimit3;
                                    bufStart = bufStart2;
                                    iref = iref2;
                                    ruleHalf = ruleHalf2;
                                    quoteLimit2 = 1;
                                    pos4 = pos2;
                                    varLimit2 = varLimit;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                                case '}':
                                    if (ruleHalf2.post >= 0) {
                                        TransliteratorParser.syntaxError("Multiple post contexts", rule, pos);
                                    }
                                    ruleHalf2.post = buf.length();
                                    pos2 = pos5;
                                    varLimit = varLimit2;
                                    quoteLimit = quoteLimit3;
                                    bufStart = bufStart2;
                                    iref = iref2;
                                    ruleHalf = ruleHalf2;
                                    quoteLimit2 = 1;
                                    pos4 = pos2;
                                    varLimit2 = varLimit;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                                default:
                                    pos2 = pos5;
                                    varLimit = varLimit2;
                                    quoteLimit = quoteLimit3;
                                    bufStart = bufStart2;
                                    iref = iref2;
                                    ruleHalf = ruleHalf2;
                                    quoteLimit2 = 1;
                                    if (c2 >= '!' && c2 <= '~' && ((c2 < '0' || c2 > '9') && ((c2 < 'A' || c2 > 'Z') && (c2 < 'a' || c2 > 'z')))) {
                                        TransliteratorParser.syntaxError("Unquoted " + c2, rule, pos);
                                    }
                                    buf.append(c2);
                                    pos4 = pos2;
                                    varLimit2 = varLimit;
                                    ruleHalf2 = ruleHalf;
                                    iref2 = iref;
                                    quoteLimit3 = quoteLimit;
                                    bufStart2 = bufStart;
                                    break;
                            }
                        }
                    }
                    return pos5;
                }
            }
            return pos4;
        }

        void removeContext() {
            this.text = this.text.substring(this.ante < 0 ? 0 : this.ante, this.post < 0 ? this.text.length() : this.post);
            this.post = -1;
            this.ante = -1;
            this.anchorEnd = false;
            this.anchorStart = false;
        }

        public boolean isValidOutput(TransliteratorParser parser) {
            int i = 0;
            while (i < this.text.length()) {
                int c = UTF16.charAt(this.text, i);
                i += UTF16.getCharCount(c);
                if (!parser.parseData.isReplacer(c)) {
                    return false;
                }
            }
            return true;
        }

        public boolean isValidInput(TransliteratorParser parser) {
            int i = 0;
            while (i < this.text.length()) {
                int c = UTF16.charAt(this.text, i);
                i += UTF16.getCharCount(c);
                if (!parser.parseData.isMatcher(c)) {
                    return false;
                }
            }
            return true;
        }
    }

    public void parse(String rules, int dir) {
        parseRules(new RuleArray(new String[]{rules}), dir);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x025d A[Catch: IllegalArgumentException -> 0x028c, LOOP:4: B:100:0x0255->B:102:0x025d, LOOP_END, TryCatch #3 {IllegalArgumentException -> 0x028c, blocks: (B:84:0x0238, B:86:0x023c, B:91:0x0245, B:95:0x024c, B:96:0x0253, B:100:0x0255, B:102:0x025d, B:104:0x026d, B:106:0x0276, B:108:0x0285), top: B:83:0x0238 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020b A[LOOP:3: B:78:0x0203->B:80:0x020b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x023c A[Catch: IllegalArgumentException -> 0x028c, TryCatch #3 {IllegalArgumentException -> 0x028c, blocks: (B:84:0x0238, B:86:0x023c, B:91:0x0245, B:95:0x024c, B:96:0x0253, B:100:0x0255, B:102:0x025d, B:104:0x026d, B:106:0x0276, B:108:0x0285), top: B:83:0x0238 }] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void parseRules(android.icu.text.TransliteratorParser.RuleBody r22, int r23) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.TransliteratorParser.parseRules(android.icu.text.TransliteratorParser$RuleBody, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0039, code lost:
    
        if (android.icu.text.TransliteratorParser.OPERATORS.indexOf(r8) < 0) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parseRule(java.lang.String r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.TransliteratorParser.parseRule(java.lang.String, int, int):int");
    }

    private void setVariableRange(int start, int end) {
        if (start > end || start < 0 || end > 65535) {
            throw new IllegalIcuArgumentException("Invalid variable range " + start + ", " + end);
        }
        this.curData.variablesBase = (char) start;
        if (this.dataVector.size() == 0) {
            this.variableNext = (char) start;
            this.variableLimit = (char) (end + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkVariableRange(int ch, String rule, int start) {
        if (ch >= this.curData.variablesBase && ch < this.variableLimit) {
            syntaxError("Variable range character in rule", rule, start);
        }
    }

    private void pragmaMaximumBackup(int backup) {
        throw new IllegalIcuArgumentException("use maximum backup pragma not implemented yet");
    }

    private void pragmaNormalizeRules(Normalizer.Mode mode) {
        throw new IllegalIcuArgumentException("use normalize rules pragma not implemented yet");
    }

    static boolean resemblesPragma(String rule, int pos, int limit) {
        return Utility.parsePattern(rule, pos, limit, "use ", null) >= 0;
    }

    private int parsePragma(String rule, int pos, int limit) {
        int[] array = new int[2];
        int pos2 = pos + 4;
        int p = Utility.parsePattern(rule, pos2, limit, "~variable range # #~;", array);
        if (p >= 0) {
            setVariableRange(array[0], array[1]);
            return p;
        }
        int p2 = Utility.parsePattern(rule, pos2, limit, "~maximum backup #~;", array);
        if (p2 >= 0) {
            pragmaMaximumBackup(array[0]);
            return p2;
        }
        int p3 = Utility.parsePattern(rule, pos2, limit, "~nfd rules~;", null);
        if (p3 >= 0) {
            pragmaNormalizeRules(Normalizer.NFD);
            return p3;
        }
        int p4 = Utility.parsePattern(rule, pos2, limit, "~nfc rules~;", null);
        if (p4 >= 0) {
            pragmaNormalizeRules(Normalizer.NFC);
            return p4;
        }
        return -1;
    }

    static final void syntaxError(String msg, String rule, int start) {
        int end = ruleEnd(rule, start, rule.length());
        throw new IllegalIcuArgumentException(msg + " in \"" + Utility.escape(rule.substring(start, end)) + '\"');
    }

    static final int ruleEnd(String rule, int start, int limit) {
        int end = Utility.quotedIndexOf(rule, start, limit, ";");
        if (end < 0) {
            return limit;
        }
        return end;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final char parseSet(String rule, ParsePosition pos) {
        UnicodeSet set = new UnicodeSet(rule, pos, this.parseData);
        if (this.variableNext >= this.variableLimit) {
            throw new RuntimeException("Private use variables exhausted");
        }
        set.compact();
        return generateStandInFor(set);
    }

    char generateStandInFor(Object obj) {
        for (int i = 0; i < this.variablesVector.size(); i++) {
            if (this.variablesVector.get(i) == obj) {
                return (char) (this.curData.variablesBase + i);
            }
        }
        int i2 = this.variableNext;
        if (i2 >= this.variableLimit) {
            throw new RuntimeException("Variable range exhausted");
        }
        this.variablesVector.add(obj);
        char c = this.variableNext;
        this.variableNext = (char) (c + 1);
        return c;
    }

    public char getSegmentStandin(int seg) {
        if (this.segmentStandins.length() < seg) {
            this.segmentStandins.setLength(seg);
        }
        char c = this.segmentStandins.charAt(seg - 1);
        if (c == 0) {
            if (this.variableNext >= this.variableLimit) {
                throw new RuntimeException("Variable range exhausted");
            }
            char c2 = this.variableNext;
            this.variableNext = (char) (c2 + 1);
            this.variablesVector.add(null);
            this.segmentStandins.setCharAt(seg - 1, c2);
            return c2;
        }
        return c;
    }

    public void setSegmentObject(int seg, StringMatcher obj) {
        while (this.segmentObjects.size() < seg) {
            this.segmentObjects.add(null);
        }
        int index = getSegmentStandin(seg) - this.curData.variablesBase;
        if (this.segmentObjects.get(seg - 1) != null || this.variablesVector.get(index) != null) {
            throw new RuntimeException();
        }
        this.segmentObjects.set(seg - 1, obj);
        this.variablesVector.set(index, obj);
    }

    char getDotStandIn() {
        if (this.dotStandIn == -1) {
            this.dotStandIn = generateStandInFor(new UnicodeSet(DOT_SET));
        }
        return (char) this.dotStandIn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void appendVariableDef(String name, StringBuffer buf) {
        char[] ch = this.variableNames.get(name);
        if (ch == null) {
            if (this.undefinedVariableName == null) {
                this.undefinedVariableName = name;
                if (this.variableNext >= this.variableLimit) {
                    throw new RuntimeException("Private use variables exhausted");
                }
                char c = (char) (this.variableLimit - 1);
                this.variableLimit = c;
                buf.append(c);
                return;
            }
            throw new IllegalIcuArgumentException("Undefined variable $" + name);
        }
        buf.append(ch);
    }
}
