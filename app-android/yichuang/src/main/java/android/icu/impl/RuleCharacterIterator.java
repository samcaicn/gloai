package android.icu.impl;

import android.icu.text.SymbolTable;
import android.icu.text.UTF16;
import java.text.ParsePosition;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class RuleCharacterIterator {
    public static final int DONE = -1;
    public static final int PARSE_ESCAPES = 2;
    public static final int PARSE_VARIABLES = 1;
    public static final int SKIP_WHITESPACE = 4;
    private String buf;
    private int bufPos;
    private boolean isEscaped;
    private ParsePosition pos;
    private SymbolTable sym;
    private String text;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Position {
        private String buf;
        private int bufPos;
        private int posIndex;
    }

    public RuleCharacterIterator(String text, SymbolTable sym, ParsePosition pos) {
        if (text == null || pos.getIndex() > text.length()) {
            throw new IllegalArgumentException();
        }
        this.text = text;
        this.sym = sym;
        this.pos = pos;
        this.buf = null;
    }

    public boolean atEnd() {
        return this.buf == null && this.pos.getIndex() == this.text.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
    
        if (r0 != 92) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        if ((r7 & 2) == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        r1 = android.icu.impl.Utility.unescapeAndLengthAt(getCurrentBuffer(), getCurrentBufferPos());
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (r1 < 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
    
        r0 = android.icu.impl.Utility.cpFromCodePointAndLength(r1);
        jumpahead(android.icu.impl.Utility.lengthFromCodePointAndLength(r1));
        r6.isEscaped = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009d, code lost:
    
        throw new java.lang.IllegalArgumentException("Invalid escape");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009e, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int next(int r7) {
        /*
            r6 = this;
            r0 = -1
            r1 = 0
            r6.isEscaped = r1
        L4:
            int r0 = r6._current()
            int r2 = android.icu.text.UTF16.getCharCount(r0)
            r6._advance(r2)
            r2 = 36
            if (r0 != r2) goto L65
            java.lang.String r2 = r6.buf
            if (r2 != 0) goto L65
            r2 = r7 & 1
            if (r2 == 0) goto L65
            android.icu.text.SymbolTable r2 = r6.sym
            if (r2 == 0) goto L65
            android.icu.text.SymbolTable r2 = r6.sym
            java.lang.String r3 = r6.text
            java.text.ParsePosition r4 = r6.pos
            java.lang.String r5 = r6.text
            int r5 = r5.length()
            java.lang.String r2 = r2.parseReference(r3, r4, r5)
            if (r2 != 0) goto L32
            goto L9e
        L32:
            r6.bufPos = r1
            android.icu.text.SymbolTable r3 = r6.sym
            char[] r3 = r3.lookup(r2)
            r4 = 0
            if (r3 == 0) goto L4a
            int r5 = r3.length
            if (r5 != 0) goto L42
            r6.buf = r4
        L42:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r3)
            r6.buf = r4
            goto L4
        L4a:
            r6.buf = r4
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Undefined variable: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            r1.<init>(r4)
            throw r1
        L65:
            r2 = r7 & 4
            if (r2 == 0) goto L70
            boolean r2 = android.icu.impl.PatternProps.isWhiteSpace(r0)
            if (r2 == 0) goto L70
            goto L4
        L70:
            r1 = 92
            if (r0 != r1) goto L9e
            r1 = r7 & 2
            if (r1 == 0) goto L9e
        L79:
            java.lang.String r1 = r6.getCurrentBuffer()
            int r2 = r6.getCurrentBufferPos()
            int r1 = android.icu.impl.Utility.unescapeAndLengthAt(r1, r2)
            if (r1 < 0) goto L96
            int r0 = android.icu.impl.Utility.cpFromCodePointAndLength(r1)
            int r2 = android.icu.impl.Utility.lengthFromCodePointAndLength(r1)
            r6.jumpahead(r2)
            r2 = 1
            r6.isEscaped = r2
            goto L9e
        L96:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid escape"
            r2.<init>(r3)
            throw r2
        L9e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.RuleCharacterIterator.next(int):int");
    }

    public boolean isEscaped() {
        return this.isEscaped;
    }

    public boolean inVariable() {
        return this.buf != null;
    }

    public Position getPos(Position p) {
        if (p == null) {
            p = new Position();
        }
        p.buf = this.buf;
        p.bufPos = this.bufPos;
        p.posIndex = this.pos.getIndex();
        return p;
    }

    public void setPos(Position p) {
        this.buf = p.buf;
        this.pos.setIndex(p.posIndex);
        this.bufPos = p.bufPos;
    }

    public void skipIgnored(int options) {
        if ((options & 4) == 0) {
            return;
        }
        while (true) {
            int a = _current();
            if (PatternProps.isWhiteSpace(a)) {
                _advance(UTF16.getCharCount(a));
            } else {
                return;
            }
        }
    }

    public String getCurrentBuffer() {
        if (this.buf != null) {
            return this.buf;
        }
        return this.text;
    }

    public int getCurrentBufferPos() {
        if (this.buf != null) {
            return this.bufPos;
        }
        return this.pos.getIndex();
    }

    public void jumpahead(int count) {
        if (count < 0) {
            throw new IllegalArgumentException();
        }
        if (this.buf != null) {
            this.bufPos += count;
            if (this.bufPos > this.buf.length()) {
                throw new IllegalArgumentException();
            }
            if (this.bufPos == this.buf.length()) {
                this.buf = null;
                return;
            }
            return;
        }
        int i = this.pos.getIndex() + count;
        this.pos.setIndex(i);
        if (i > this.text.length()) {
            throw new IllegalArgumentException();
        }
    }

    public String toString() {
        int b = this.pos.getIndex();
        return this.text.substring(0, b) + '|' + this.text.substring(b);
    }

    private int _current() {
        if (this.buf != null) {
            return UTF16.charAt(this.buf, this.bufPos);
        }
        int i = this.pos.getIndex();
        if (i < this.text.length()) {
            return UTF16.charAt(this.text, i);
        }
        return -1;
    }

    private void _advance(int count) {
        if (this.buf != null) {
            this.bufPos += count;
            if (this.bufPos == this.buf.length()) {
                this.buf = null;
                return;
            }
            return;
        }
        this.pos.setIndex(this.pos.getIndex() + count);
        if (this.pos.getIndex() > this.text.length()) {
            this.pos.setIndex(this.text.length());
        }
    }
}
