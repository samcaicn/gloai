package java.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class StringTokenizer implements Enumeration<Object> {
    private int currentPosition;
    private int[] delimiterCodePoints;
    private String delimiters;
    private boolean delimsChanged;
    private boolean hasSurrogates;
    private int maxDelimCodePoint;
    private int maxPosition;
    private int newPosition;
    private boolean retDelims;
    private String str;

    private void setMaxDelimCodePoint() {
        if (this.delimiters == null) {
            this.maxDelimCodePoint = 0;
            return;
        }
        int m = 0;
        int count = 0;
        int i = 0;
        while (i < this.delimiters.length()) {
            int c = this.delimiters.charAt(i);
            if (c >= 55296 && c <= 57343) {
                c = this.delimiters.codePointAt(i);
                this.hasSurrogates = true;
            }
            if (m < c) {
                m = c;
            }
            count++;
            i += Character.charCount(c);
        }
        this.maxDelimCodePoint = m;
        if (this.hasSurrogates) {
            this.delimiterCodePoints = new int[count];
            int i2 = 0;
            int j = 0;
            while (i2 < count) {
                int c2 = this.delimiters.codePointAt(j);
                this.delimiterCodePoints[i2] = c2;
                i2++;
                j += Character.charCount(c2);
            }
        }
    }

    public StringTokenizer(String str, String delim, boolean returnDelims) {
        this.hasSurrogates = false;
        this.currentPosition = 0;
        this.newPosition = -1;
        this.delimsChanged = false;
        this.str = str;
        this.maxPosition = str.length();
        this.delimiters = delim;
        this.retDelims = returnDelims;
        setMaxDelimCodePoint();
    }

    public StringTokenizer(String str, String delim) {
        this(str, delim, false);
    }

    public StringTokenizer(String str) {
        this(str, " \t\n\r\f", false);
    }

    private int skipDelimiters(int startPos) {
        if (this.delimiters == null) {
            throw new NullPointerException();
        }
        int position = startPos;
        while (!this.retDelims && position < this.maxPosition) {
            if (!this.hasSurrogates) {
                char c = this.str.charAt(position);
                if (c > this.maxDelimCodePoint || this.delimiters.indexOf(c) < 0) {
                    break;
                }
                position++;
            } else {
                int c2 = this.str.codePointAt(position);
                if (c2 > this.maxDelimCodePoint || !isDelimiter(c2)) {
                    break;
                }
                position += Character.charCount(c2);
            }
        }
        return position;
    }

    private int scanToken(int startPos) {
        int position = startPos;
        while (position < this.maxPosition) {
            if (!this.hasSurrogates) {
                char c = this.str.charAt(position);
                if (c <= this.maxDelimCodePoint && this.delimiters.indexOf(c) >= 0) {
                    break;
                }
                position++;
            } else {
                int c2 = this.str.codePointAt(position);
                if (c2 <= this.maxDelimCodePoint && isDelimiter(c2)) {
                    break;
                }
                position += Character.charCount(c2);
            }
        }
        if (this.retDelims && startPos == position) {
            if (!this.hasSurrogates) {
                char c3 = this.str.charAt(position);
                if (c3 <= this.maxDelimCodePoint && this.delimiters.indexOf(c3) >= 0) {
                    return position + 1;
                }
                return position;
            }
            int c4 = this.str.codePointAt(position);
            if (c4 <= this.maxDelimCodePoint && isDelimiter(c4)) {
                return position + Character.charCount(c4);
            }
            return position;
        }
        return position;
    }

    private boolean isDelimiter(int codePoint) {
        for (int delimiterCodePoint : this.delimiterCodePoints) {
            if (delimiterCodePoint == codePoint) {
                return true;
            }
        }
        return false;
    }

    public boolean hasMoreTokens() {
        this.newPosition = skipDelimiters(this.currentPosition);
        return this.newPosition < this.maxPosition;
    }

    public String nextToken() {
        this.currentPosition = (this.newPosition < 0 || this.delimsChanged) ? skipDelimiters(this.currentPosition) : this.newPosition;
        this.delimsChanged = false;
        this.newPosition = -1;
        if (this.currentPosition >= this.maxPosition) {
            throw new NoSuchElementException();
        }
        int start = this.currentPosition;
        this.currentPosition = scanToken(this.currentPosition);
        return this.str.substring(start, this.currentPosition);
    }

    public String nextToken(String delim) {
        this.delimiters = delim;
        this.delimsChanged = true;
        setMaxDelimCodePoint();
        return nextToken();
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return hasMoreTokens();
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        return nextToken();
    }

    public int countTokens() {
        int currpos;
        int count = 0;
        int currpos2 = this.currentPosition;
        while (currpos2 < this.maxPosition && (currpos = skipDelimiters(currpos2)) < this.maxPosition) {
            currpos2 = scanToken(currpos);
            count++;
        }
        return count;
    }
}
