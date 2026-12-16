package org.json;

import dalvik.bytecode.Opcodes;
import org.w3c.dom.traversal.NodeFilter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class JSONTokenerFast {
    private static final int TMP_BUF_LENTH = 512;
    static boolean[] excludeMap = new boolean[NodeFilter.SHOW_DOCUMENT];
    private final String in;
    private int pos;
    private final char[] tmpBuf = new char[512];

    public JSONTokenerFast(String in) {
        if (in != null && in.startsWith("\ufeff")) {
            in = in.substring(1);
        }
        this.in = in;
    }

    public Object nextValue() throws JSONException {
        int c = nextCleanInternal();
        switch (c) {
            case -1:
                throw syntaxError("End of input");
            case 34:
            case Opcodes.OP_THROW /* 39 */:
                return nextString((char) c);
            case Opcodes.OP_IPUT_OBJECT /* 91 */:
                return readArray();
            case Opcodes.OP_NEG_INT /* 123 */:
                return readObject();
            default:
                this.pos--;
                return readLiteral();
        }
    }

    private int nextCleanInternal() throws JSONException {
        int inLength = this.in.length();
        int c = this.pos;
        while (c < inLength) {
            int posTmp = c + 1;
            int c2 = this.in.charAt(c);
            if (c2 == 32 || c2 == 9 || c2 == 10 || c2 == 13) {
                c = posTmp;
            } else if (c2 == 47) {
                if (posTmp == inLength) {
                    this.pos = posTmp;
                    return c2;
                }
                char peek = this.in.charAt(posTmp);
                switch (peek) {
                    case Opcodes.OP_GOTO_32 /* 42 */:
                        int posTmp2 = posTmp + 1;
                        int commentEnd = this.in.indexOf("*/", posTmp2);
                        if (commentEnd == -1) {
                            this.pos = posTmp2;
                            throw syntaxError("Unterminated comment");
                        }
                        c = commentEnd + 2;
                        break;
                    case Opcodes.OP_CMPL_DOUBLE /* 47 */:
                        this.pos = posTmp + 1;
                        skipToEndOfLine();
                        c = this.pos;
                        break;
                    default:
                        this.pos = posTmp;
                        return c2;
                }
            } else if (c2 == 35) {
                this.pos = posTmp;
                skipToEndOfLine();
                c = this.pos;
            } else {
                this.pos = posTmp;
                return c2;
            }
        }
        this.pos = c;
        return -1;
    }

    private void skipToEndOfLine() {
        int inLength = this.in.length();
        while (this.pos < inLength) {
            char c = this.in.charAt(this.pos);
            if (c != '\r' && c != '\n') {
                this.pos++;
            } else {
                this.pos++;
                return;
            }
        }
    }

    public String nextString(char quote) throws JSONException {
        int tmpPos;
        StringBuilder builder = null;
        int i = this.pos;
        int inLength = this.in.length();
        int bufLenth = 0;
        for (int tmpPos2 = this.pos; tmpPos2 < inLength; tmpPos2 = tmpPos) {
            tmpPos = tmpPos2 + 1;
            char c = this.in.charAt(tmpPos2);
            if (c == quote) {
                if (builder != null) {
                    builder.append(this.tmpBuf, 0, bufLenth);
                    this.pos = tmpPos;
                    return builder.toString();
                }
                this.pos = tmpPos;
                return new String(this.tmpBuf, 0, bufLenth);
            }
            if (c == '\\') {
                if (tmpPos == inLength) {
                    this.pos = tmpPos;
                    throw syntaxError("Unterminated escape sequence");
                }
                this.pos = tmpPos;
                c = readEscapeCharacter();
                tmpPos = this.pos;
            }
            if (bufLenth < 512) {
                this.tmpBuf[bufLenth] = c;
                bufLenth++;
            } else {
                if (builder == null) {
                    builder = new StringBuilder(NodeFilter.SHOW_DOCUMENT_FRAGMENT);
                }
                builder.append(this.tmpBuf, 0, bufLenth);
                this.tmpBuf[0] = c;
                bufLenth = 1;
            }
        }
        throw syntaxError("Unterminated string");
    }

    private char readEscapeCharacter() throws JSONException {
        String str = this.in;
        int i = this.pos;
        this.pos = i + 1;
        char escaped = str.charAt(i);
        switch (escaped) {
            case '\"':
            case Opcodes.OP_CMPL_DOUBLE /* 47 */:
                return escaped;
            case Opcodes.OP_SGET_OBJECT /* 98 */:
                return '\b';
            case Opcodes.OP_SGET_SHORT /* 102 */:
                return '\f';
            case Opcodes.OP_INVOKE_VIRTUAL /* 110 */:
                return '\n';
            case Opcodes.OP_INVOKE_INTERFACE /* 114 */:
                return '\r';
            case Opcodes.OP_INVOKE_VIRTUAL_RANGE /* 116 */:
                return '\t';
            case Opcodes.OP_INVOKE_SUPER_RANGE /* 117 */:
                if (this.pos + 4 > this.in.length()) {
                    throw syntaxError("Unterminated escape sequence");
                }
                String hex = this.in.substring(this.pos, this.pos + 4);
                this.pos += 4;
                try {
                    return (char) Integer.parseInt(hex, 16);
                } catch (NumberFormatException e) {
                    throw syntaxError("Invalid escape sequence: " + hex);
                }
            default:
                return escaped;
        }
    }

    private Object readLiteral() throws JSONException {
        String literal = nextToInternal();
        int length = literal.length();
        if (length == 0) {
            throw syntaxError("Expected literal value");
        }
        char firstC = literal.charAt(0);
        if ((firstC == 'n' || firstC == 'N') && length == 4 && "null".equalsIgnoreCase(literal)) {
            return JSONObject.NULL;
        }
        if ((firstC == 'f' || firstC == 'F') && length == 5 && "false".equalsIgnoreCase(literal)) {
            return Boolean.FALSE;
        }
        if ((firstC == 't' || firstC == 'T') && length == 4 && "true".equalsIgnoreCase(literal)) {
            return Boolean.TRUE;
        }
        if (literal.indexOf(46) == -1) {
            int base = 10;
            String number = literal;
            if (firstC == '0' && length > 1) {
                char secondC = literal.charAt(1);
                if (secondC == 'x' || secondC == 'X') {
                    number = number.substring(2);
                    base = 16;
                } else {
                    number = number.substring(1);
                    base = 8;
                }
            }
            try {
                long longValue = Long.parseLong(number, base);
                if (longValue <= 2147483647L && longValue >= -2147483648L) {
                    return Integer.valueOf((int) longValue);
                }
                return Long.valueOf(longValue);
            } catch (NumberFormatException e) {
            }
        }
        try {
            return Double.valueOf(literal);
        } catch (NumberFormatException e2) {
            return literal;
        }
    }

    private String nextToInternal(String excluded) {
        int inLength = this.in.length();
        int start = this.pos;
        while (this.pos < inLength) {
            char c = this.in.charAt(this.pos);
            if (c != '\r' && c != '\n' && excluded.indexOf(c) == -1) {
                this.pos++;
            } else {
                return this.in.substring(start, this.pos);
            }
        }
        return this.in.substring(start);
    }

    static {
        excludeMap[123] = true;
        excludeMap[125] = true;
        excludeMap[91] = true;
        excludeMap[93] = true;
        excludeMap[47] = true;
        excludeMap[92] = true;
        excludeMap[58] = true;
        excludeMap[44] = true;
        excludeMap[61] = true;
        excludeMap[59] = true;
        excludeMap[35] = true;
        excludeMap[32] = true;
        excludeMap[9] = true;
        excludeMap[12] = true;
    }

    private String nextToInternal() {
        int inLength = this.in.length();
        int start = this.pos;
        int tmpPos = this.pos;
        while (tmpPos < inLength) {
            char c = this.in.charAt(tmpPos);
            if (c != '\r' && c != '\n' && (c >= 256 || !excludeMap[c])) {
                tmpPos++;
            } else {
                this.pos = tmpPos;
                return this.in.substring(start, tmpPos);
            }
        }
        this.pos = tmpPos;
        return this.in.substring(start);
    }

    private JSONObject readObject() throws JSONException {
        JSONObject result = new JSONObject();
        int first = nextCleanInternal();
        if (first == 125) {
            return result;
        }
        if (first != -1) {
            this.pos--;
        }
        int inLength = this.in.length();
        while (true) {
            Object name = nextValue();
            if (!(name instanceof String)) {
                if (name == null) {
                    throw syntaxError("Names cannot be null");
                }
                throw syntaxError("Names must be strings, but " + name + " is of type " + name.getClass().getName());
            }
            int separator = nextCleanInternal();
            if (separator != 58 && separator != 61) {
                throw syntaxError("Expected ':' after " + name);
            }
            if (this.pos < inLength && this.in.charAt(this.pos) == '>') {
                this.pos++;
            }
            result.put((String) name, nextValue());
            switch (nextCleanInternal()) {
                case Opcodes.OP_SPARSE_SWITCH /* 44 */:
                case Opcodes.OP_IF_GEZ /* 59 */:
                case Opcodes.OP_NEG_LONG /* 125 */:
                    return result;
                default:
                    throw syntaxError("Unterminated object");
            }
        }
    }

    private JSONArray readArray() throws JSONException {
        JSONArray result = new JSONArray();
        boolean hasTrailingSeparator = false;
        while (true) {
            switch (nextCleanInternal()) {
                case -1:
                    throw syntaxError("Unterminated array");
                case Opcodes.OP_SPARSE_SWITCH /* 44 */:
                case Opcodes.OP_IF_GEZ /* 59 */:
                    result.put((Object) null);
                    hasTrailingSeparator = true;
                    break;
                case Opcodes.OP_IPUT_BYTE /* 93 */:
                    if (hasTrailingSeparator) {
                        result.put((Object) null);
                    }
                    return result;
                default:
                    this.pos--;
                    result.put(nextValue());
                    switch (nextCleanInternal()) {
                        case Opcodes.OP_SPARSE_SWITCH /* 44 */:
                        case Opcodes.OP_IF_GEZ /* 59 */:
                            hasTrailingSeparator = true;
                            break;
                        case Opcodes.OP_IPUT_BYTE /* 93 */:
                            return result;
                        default:
                            throw syntaxError("Unterminated array");
                    }
            }
        }
    }

    public JSONException syntaxError(String message) {
        return new JSONException(message + this);
    }

    public String toString() {
        return " at character " + this.pos + " of " + this.in;
    }

    public boolean more() {
        return this.pos < this.in.length();
    }

    public char next() {
        if (this.pos >= this.in.length()) {
            return (char) 0;
        }
        String str = this.in;
        int i = this.pos;
        this.pos = i + 1;
        return str.charAt(i);
    }

    public char next(char c) throws JSONException {
        char result = next();
        if (result != c) {
            throw syntaxError("Expected " + c + " but was " + result);
        }
        return result;
    }

    public char nextClean() throws JSONException {
        int nextCleanInt = nextCleanInternal();
        if (nextCleanInt == -1) {
            return (char) 0;
        }
        return (char) nextCleanInt;
    }

    public String next(int length) throws JSONException {
        if (this.pos + length > this.in.length()) {
            throw syntaxError(length + " is out of bounds");
        }
        String result = this.in.substring(this.pos, this.pos + length);
        this.pos += length;
        return result;
    }

    public String nextTo(String excluded) {
        if (excluded == null) {
            throw new NullPointerException("excluded == null");
        }
        return nextToInternal(excluded).trim();
    }

    public String nextTo(char excluded) {
        return nextToInternal(String.valueOf(excluded)).trim();
    }

    public void skipPast(String thru) {
        int thruStart = this.in.indexOf(thru, this.pos);
        this.pos = thruStart == -1 ? this.in.length() : thru.length() + thruStart;
    }

    public char skipTo(char to) {
        int index = this.in.indexOf(to, this.pos);
        if (index != -1) {
            this.pos = index;
            return to;
        }
        return (char) 0;
    }

    public void back() {
        int i = this.pos - 1;
        this.pos = i;
        if (i == -1) {
            this.pos = 0;
        }
    }

    public static int dehexchar(char hex) {
        if (hex >= '0' && hex <= '9') {
            return hex - '0';
        }
        if (hex >= 'A' && hex <= 'F') {
            return (hex - 'A') + 10;
        }
        if (hex >= 'a' && hex <= 'f') {
            return (hex - 'a') + 10;
        }
        return -1;
    }
}
