package gov.nist.core;

import java.text.ParseException;
import java.util.Vector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class StringTokenizer {
    protected String buffer;
    protected int bufferLen;
    protected int ptr;
    protected int savedPtr;

    /* JADX INFO: Access modifiers changed from: protected */
    public StringTokenizer() {
    }

    public StringTokenizer(String str) {
        this.buffer = str;
        this.bufferLen = str.length();
        this.ptr = 0;
    }

    public static String getSDPFieldName(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.substring(0, str.indexOf(Separators.EQUALS));
        } catch (IndexOutOfBoundsException e2) {
            return null;
        }
    }

    public static boolean isAlpha(char c2) {
        return c2 <= 127 ? (c2 >= 'a' && c2 <= 'z') || (c2 >= 'A' && c2 <= 'Z') : Character.isLowerCase(c2) || Character.isUpperCase(c2);
    }

    public static boolean isAlphaDigit(char c2) {
        return c2 <= 127 ? (c2 >= 'a' && c2 <= 'z') || (c2 >= 'A' && c2 <= 'Z') || (c2 <= '9' && c2 >= '0') : Character.isLowerCase(c2) || Character.isUpperCase(c2) || Character.isDigit(c2);
    }

    public static boolean isDigit(char c2) {
        return c2 <= 127 ? c2 <= '9' && c2 >= '0' : Character.isDigit(c2);
    }

    public static boolean isHexDigit(char c2) {
        return (c2 >= 'A' && c2 <= 'F') || (c2 >= 'a' && c2 <= 'f') || isDigit(c2);
    }

    public void consume() {
        this.ptr = this.savedPtr;
    }

    public void consume(int i2) {
        this.ptr += i2;
    }

    public String getLine() {
        int i2 = this.ptr;
        while (this.ptr < this.bufferLen && this.buffer.charAt(this.ptr) != '\n') {
            this.ptr++;
        }
        if (this.ptr < this.bufferLen && this.buffer.charAt(this.ptr) == '\n') {
            this.ptr++;
        }
        return this.buffer.substring(i2, this.ptr);
    }

    public Vector<String> getLines() {
        Vector<String> vector = new Vector<>();
        while (hasMoreChars()) {
            vector.addElement(getLine());
        }
        return vector;
    }

    public char getNextChar() throws ParseException {
        if (this.ptr >= this.bufferLen) {
            throw new ParseException(this.buffer + " getNextChar: End of buffer", this.ptr);
        }
        String str = this.buffer;
        int i2 = this.ptr;
        this.ptr = i2 + 1;
        return str.charAt(i2);
    }

    public String getNextToken(char c2) throws ParseException {
        int i2 = this.ptr;
        while (true) {
            char lookAhead = lookAhead(0);
            if (lookAhead == c2) {
                return this.buffer.substring(i2, this.ptr);
            }
            if (lookAhead == 0) {
                throw new ParseException("EOL reached", 0);
            }
            consume(1);
        }
    }

    public boolean hasMoreChars() {
        return this.ptr < this.bufferLen;
    }

    public char lookAhead() throws ParseException {
        return lookAhead(0);
    }

    public char lookAhead(int i2) throws ParseException {
        try {
            return this.buffer.charAt(this.ptr + i2);
        } catch (IndexOutOfBoundsException e2) {
            return (char) 0;
        }
    }

    public String nextToken() {
        int i2 = this.ptr;
        while (this.ptr < this.bufferLen) {
            char charAt = this.buffer.charAt(this.ptr);
            this.ptr++;
            if (charAt == '\n') {
                break;
            }
        }
        return this.buffer.substring(i2, this.ptr);
    }

    public String peekLine() {
        int i2 = this.ptr;
        String line = getLine();
        this.ptr = i2;
        return line;
    }
}
