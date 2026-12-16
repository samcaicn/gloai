package gov.nist.core;

import java.text.ParseException;
import java.util.Hashtable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class LexerCore extends StringTokenizer {
    public static final int ALPHA = 4099;
    static final char ALPHADIGIT_VALID_CHARS = 65533;
    static final char ALPHA_VALID_CHARS = 65535;
    public static final int AND = 38;
    public static final int AT = 64;
    public static final int BACKSLASH = 92;
    public static final int BACK_QUOTE = 96;
    public static final int BAR = 124;
    public static final int COLON = 58;
    public static final int DIGIT = 4098;
    static final char DIGIT_VALID_CHARS = 65534;
    public static final int DOLLAR = 36;
    public static final int DOT = 46;
    public static final int DOUBLEQUOTE = 34;
    public static final int END = 4096;
    public static final int EQUALS = 61;
    public static final int EXCLAMATION = 33;
    public static final int GREATER_THAN = 62;
    public static final int HAT = 94;
    public static final int HT = 9;
    public static final int ID = 4095;
    public static final int LESS_THAN = 60;
    public static final int LPAREN = 40;
    public static final int L_CURLY = 123;
    public static final int L_SQUARE_BRACKET = 91;
    public static final int MINUS = 45;
    public static final int NULL = 0;
    public static final int PERCENT = 37;
    public static final int PLUS = 43;
    public static final int POUND = 35;
    public static final int QUESTION = 63;
    public static final int QUOTE = 39;
    public static final int RPAREN = 41;
    public static final int R_CURLY = 125;
    public static final int R_SQUARE_BRACKET = 93;
    public static final int SAFE = 4094;
    public static final int SEMICOLON = 59;
    public static final int SLASH = 47;
    public static final int SP = 32;
    public static final int STAR = 42;
    public static final int START = 2048;
    public static final int TILDE = 126;
    public static final int UNDERSCORE = 95;
    public static final int WHITESPACE = 4097;
    protected static final Hashtable globalSymbolTable = new Hashtable();
    protected static final Hashtable lexerTables = new Hashtable();
    protected Hashtable currentLexer;
    protected String currentLexerName;
    protected Token currentMatch;

    protected LexerCore() {
        this.currentLexer = new Hashtable();
        this.currentLexerName = "charLexer";
    }

    public LexerCore(String str, String str2) {
        super(str2);
        this.currentLexerName = str;
    }

    public static String charAsString(char c2) {
        return String.valueOf(c2);
    }

    public static final boolean isTokenChar(char c2) {
        if (isAlphaDigit(c2)) {
            return true;
        }
        switch (c2) {
            case '!':
            case '%':
            case '\'':
            case '*':
            case '+':
            case '-':
            case '.':
            case '_':
            case '`':
            case '~':
                return true;
            default:
                return false;
        }
    }

    public void SPorHT() {
        try {
            char lookAhead = lookAhead(0);
            while (true) {
                if (lookAhead != ' ' && lookAhead != '\t') {
                    return;
                }
                consume(1);
                lookAhead = lookAhead(0);
            }
        } catch (ParseException e2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addKeyword(String str, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        this.currentLexer.put(str, valueOf);
        if (globalSymbolTable.containsKey(valueOf)) {
            return;
        }
        globalSymbolTable.put(valueOf, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Hashtable addLexer(String str) {
        this.currentLexer = (Hashtable) lexerTables.get(str);
        if (this.currentLexer == null) {
            this.currentLexer = new Hashtable();
            lexerTables.put(str, this.currentLexer);
        }
        return this.currentLexer;
    }

    public String byteStringNoComma() {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            try {
                char lookAhead = lookAhead(0);
                if (lookAhead == '\n' || lookAhead == ',') {
                    break;
                }
                consume(1);
                stringBuffer.append(lookAhead);
            } catch (ParseException e2) {
            }
        }
        return stringBuffer.toString();
    }

    public String byteStringNoSemicolon() {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            try {
                char lookAhead = lookAhead(0);
                if (lookAhead == 0 || lookAhead == '\n' || lookAhead == ';' || lookAhead == ',') {
                    break;
                }
                consume(1);
                stringBuffer.append(lookAhead);
            } catch (ParseException e2) {
                return stringBuffer.toString();
            }
        }
        return stringBuffer.toString();
    }

    public String byteStringNoSlash() {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            try {
                char lookAhead = lookAhead(0);
                if (lookAhead == 0 || lookAhead == '\n' || lookAhead == '/') {
                    break;
                }
                consume(1);
                stringBuffer.append(lookAhead);
            } catch (ParseException e2) {
                return stringBuffer.toString();
            }
        }
        return stringBuffer.toString();
    }

    public String charAsString(int i2) {
        return this.buffer.substring(this.ptr, this.ptr + i2);
    }

    public String comment() throws ParseException {
        StringBuffer stringBuffer = new StringBuffer();
        if (lookAhead(0) != '(') {
            return null;
        }
        consume(1);
        while (true) {
            char nextChar = getNextChar();
            if (nextChar == ')') {
                return stringBuffer.toString();
            }
            if (nextChar == 0) {
                throw new ParseException(this.buffer + " :unexpected EOL", this.ptr);
            }
            if (nextChar == '\\') {
                stringBuffer.append(nextChar);
                char nextChar2 = getNextChar();
                if (nextChar2 == 0) {
                    throw new ParseException(this.buffer + " : unexpected EOL", this.ptr);
                }
                stringBuffer.append(nextChar2);
            } else {
                stringBuffer.append(nextChar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[Catch: ParseException -> 0x003b, LOOP:0: B:2:0x0001->B:18:0x0036, LOOP_END, TRY_LEAVE, TryCatch #0 {ParseException -> 0x003b, blocks: (B:3:0x0001, B:5:0x0007, B:8:0x0011, B:9:0x0013, B:14:0x0031, B:23:0x001a, B:24:0x0020, B:25:0x0026, B:18:0x0036), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void consumeValidChars(char[] r9) {
        /*
            r8 = this;
            int r0 = r9.length
        L1:
            boolean r1 = r8.hasMoreChars()     // Catch: java.text.ParseException -> L3b
            if (r1 == 0) goto L3a
            r1 = 0
            char r2 = r8.lookAhead(r1)     // Catch: java.text.ParseException -> L3b
            r3 = 0
            r4 = 0
        Le:
            r5 = 1
            if (r4 >= r0) goto L34
            char r6 = r9[r4]     // Catch: java.text.ParseException -> L3b
            switch(r6) {
                case 65533: goto L26;
                case 65534: goto L20;
                case 65535: goto L1a;
                default: goto L16;
            }     // Catch: java.text.ParseException -> L3b
        L16:
            if (r2 != r6) goto L2c
            r7 = r5
            goto L2d
        L1a:
            boolean r7 = isAlpha(r2)     // Catch: java.text.ParseException -> L3b
            r3 = r7
            goto L2e
        L20:
            boolean r7 = isDigit(r2)     // Catch: java.text.ParseException -> L3b
            r3 = r7
            goto L2e
        L26:
            boolean r7 = isAlphaDigit(r2)     // Catch: java.text.ParseException -> L3b
            r3 = r7
            goto L2e
        L2c:
            r7 = r1
        L2d:
            r3 = r7
        L2e:
            if (r3 == 0) goto L31
            goto L34
        L31:
            int r4 = r4 + 1
            goto Le
        L34:
            if (r3 == 0) goto L3a
            r8.consume(r5)     // Catch: java.text.ParseException -> L3b
            goto L1
        L3a:
            goto L3c
        L3b:
            r1 = move-exception
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gov.nist.core.LexerCore.consumeValidChars(char[]):void");
    }

    public ParseException createParseException() {
        return new ParseException(this.buffer, this.ptr);
    }

    public String getBuffer() {
        return this.buffer;
    }

    public String getNextId() {
        return ttoken();
    }

    public Token getNextToken() {
        return this.currentMatch;
    }

    public int getPtr() {
        return this.ptr;
    }

    public String getRest() {
        if (this.ptr >= this.buffer.length()) {
            return null;
        }
        return this.buffer.substring(this.ptr);
    }

    public String getString(char c2) throws ParseException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            char lookAhead = lookAhead(0);
            if (lookAhead == 0) {
                throw new ParseException(this.buffer + "unexpected EOL", this.ptr);
            }
            if (lookAhead == c2) {
                consume(1);
                return stringBuffer.toString();
            }
            if (lookAhead == '\\') {
                consume(1);
                char lookAhead2 = lookAhead(0);
                if (lookAhead2 == 0) {
                    throw new ParseException(this.buffer + "unexpected EOL", this.ptr);
                }
                consume(1);
                stringBuffer.append(lookAhead2);
            } else {
                consume(1);
                stringBuffer.append(lookAhead);
            }
        }
    }

    public String lookupToken(int i2) {
        return i2 > 2048 ? (String) globalSymbolTable.get(Integer.valueOf(i2)) : Character.valueOf((char) i2).toString();
    }

    public int markInputPosition() {
        return this.ptr;
    }

    public Token match(int i2) throws ParseException {
        if (Debug.parserDebug) {
            Debug.println("match " + i2);
        }
        if (i2 <= 2048 || i2 >= 4096) {
            if (i2 > 4096) {
                char lookAhead = lookAhead(0);
                if (i2 == 4098) {
                    if (!isDigit(lookAhead)) {
                        throw new ParseException(this.buffer + "\nExpecting DIGIT", this.ptr);
                    }
                    this.currentMatch = new Token();
                    this.currentMatch.tokenValue = String.valueOf(lookAhead);
                    this.currentMatch.tokenType = i2;
                    consume(1);
                } else if (i2 == 4099) {
                    if (!isAlpha(lookAhead)) {
                        throw new ParseException(this.buffer + "\nExpecting ALPHA", this.ptr);
                    }
                    this.currentMatch = new Token();
                    this.currentMatch.tokenValue = String.valueOf(lookAhead);
                    this.currentMatch.tokenType = i2;
                    consume(1);
                }
            } else {
                char c2 = (char) i2;
                char lookAhead2 = lookAhead(0);
                if (lookAhead2 != c2) {
                    throw new ParseException(this.buffer + "\nExpecting  >>>" + c2 + "<<< got >>>" + lookAhead2 + "<<<", this.ptr);
                }
                consume(1);
            }
        } else if (i2 == 4095) {
            if (!startsId()) {
                throw new ParseException(this.buffer + "\nID expected", this.ptr);
            }
            String nextId = getNextId();
            this.currentMatch = new Token();
            this.currentMatch.tokenValue = nextId;
            this.currentMatch.tokenType = 4095;
        } else if (i2 != 4094) {
            String nextId2 = getNextId();
            Integer num = (Integer) this.currentLexer.get(nextId2.toUpperCase());
            if (num == null || num.intValue() != i2) {
                throw new ParseException(this.buffer + "\nUnexpected Token : " + nextId2, this.ptr);
            }
            this.currentMatch = new Token();
            this.currentMatch.tokenValue = nextId2;
            this.currentMatch.tokenType = i2;
        } else {
            if (!startsSafeToken()) {
                throw new ParseException(this.buffer + "\nID expected", this.ptr);
            }
            String ttokenSafe = ttokenSafe();
            this.currentMatch = new Token();
            this.currentMatch.tokenValue = ttokenSafe;
            this.currentMatch.tokenType = SAFE;
        }
        return this.currentMatch;
    }

    public String number() throws ParseException {
        int i2 = this.ptr;
        try {
            if (!isDigit(lookAhead(0))) {
                throw new ParseException(this.buffer + ": Unexpected token at " + lookAhead(0), this.ptr);
            }
            consume(1);
            while (isDigit(lookAhead(0))) {
                consume(1);
            }
            return this.buffer.substring(i2, this.ptr);
        } catch (ParseException e2) {
            return this.buffer.substring(i2, this.ptr);
        }
    }

    public String peekNextId() {
        int i2 = this.ptr;
        String ttoken = ttoken();
        this.savedPtr = this.ptr;
        this.ptr = i2;
        return ttoken;
    }

    public Token peekNextToken() throws ParseException {
        return peekNextToken(1)[0];
    }

    public Token[] peekNextToken(int i2) throws ParseException {
        int i3 = this.ptr;
        Token[] tokenArr = new Token[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            Token token = new Token();
            if (startsId()) {
                String ttoken = ttoken();
                token.tokenValue = ttoken;
                String upperCase = ttoken.toUpperCase();
                if (this.currentLexer.containsKey(upperCase)) {
                    token.tokenType = ((Integer) this.currentLexer.get(upperCase)).intValue();
                } else {
                    token.tokenType = 4095;
                }
            } else {
                char nextChar = getNextChar();
                token.tokenValue = String.valueOf(nextChar);
                if (isAlpha(nextChar)) {
                    token.tokenType = 4099;
                } else if (isDigit(nextChar)) {
                    token.tokenType = 4098;
                } else {
                    token.tokenType = nextChar;
                }
            }
            tokenArr[i4] = token;
        }
        this.savedPtr = this.ptr;
        this.ptr = i3;
        return tokenArr;
    }

    public String quotedString() throws ParseException {
        int i2 = this.ptr + 1;
        if (lookAhead(0) != '\"') {
            return null;
        }
        consume(1);
        while (true) {
            char nextChar = getNextChar();
            if (nextChar == '\"') {
                return this.buffer.substring(i2, this.ptr - 1);
            }
            if (nextChar == 0) {
                throw new ParseException(this.buffer + " :unexpected EOL", this.ptr);
            }
            if (nextChar == '\\') {
                consume(1);
            }
        }
    }

    public void rewindInputPosition(int i2) {
        this.ptr = i2;
    }

    public void selectLexer(String str) {
        this.currentLexerName = str;
    }

    public boolean startsId() {
        try {
            return isTokenChar(lookAhead(0));
        } catch (ParseException e2) {
            return false;
        }
    }

    public boolean startsSafeToken() {
        try {
            char lookAhead = lookAhead(0);
            if (isAlphaDigit(lookAhead)) {
                return true;
            }
            switch (lookAhead) {
                case '!':
                case '\"':
                case '#':
                case '$':
                case '%':
                case '\'':
                case '*':
                case '+':
                case '-':
                case '.':
                case '/':
                case ':':
                case ';':
                case '=':
                case '?':
                case '@':
                case '[':
                case ']':
                case '^':
                case '_':
                case '`':
                case '{':
                case '|':
                case '}':
                case '~':
                    return true;
                default:
                    return false;
            }
        } catch (ParseException e2) {
            return false;
        }
    }

    public String ttoken() {
        int i2 = this.ptr;
        while (hasMoreChars() && isTokenChar(lookAhead(0))) {
            try {
                consume(1);
            } catch (ParseException e2) {
                return null;
            }
        }
        return this.buffer.substring(i2, this.ptr);
    }

    public String ttokenSafe() {
        int i2 = this.ptr;
        while (hasMoreChars()) {
            try {
                char lookAhead = lookAhead(0);
                if (isAlphaDigit(lookAhead)) {
                    consume(1);
                } else {
                    boolean z = false;
                    switch (lookAhead) {
                        case '!':
                        case '\"':
                        case '#':
                        case '$':
                        case '%':
                        case '\'':
                        case '*':
                        case '+':
                        case '-':
                        case '.':
                        case '/':
                        case ':':
                        case ';':
                        case '?':
                        case '@':
                        case '[':
                        case ']':
                        case '^':
                        case '_':
                        case '`':
                        case '{':
                        case '|':
                        case '}':
                        case '~':
                            z = true;
                            break;
                    }
                    if (!z) {
                        return this.buffer.substring(i2, this.ptr);
                    }
                    consume(1);
                }
            } catch (ParseException e2) {
                return null;
            }
        }
        return this.buffer.substring(i2, this.ptr);
    }
}
