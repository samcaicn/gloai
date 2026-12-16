package android.icu.impl.coll;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UTF16CollationIterator extends CollationIterator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected int limit;
    protected int pos;
    protected CharSequence seq;
    protected int start;

    public UTF16CollationIterator(CollationData d) {
        super(d);
    }

    public UTF16CollationIterator(CollationData d, boolean numeric, CharSequence s, int p) {
        super(d, numeric);
        this.seq = s;
        this.start = 0;
        this.pos = p;
        this.limit = s.length();
    }

    @Override // android.icu.impl.coll.CollationIterator
    public boolean equals(Object other) {
        if (!super.equals(other)) {
            return false;
        }
        UTF16CollationIterator o = (UTF16CollationIterator) other;
        return this.pos - this.start == o.pos - o.start;
    }

    @Override // android.icu.impl.coll.CollationIterator
    public int hashCode() {
        return 42;
    }

    @Override // android.icu.impl.coll.CollationIterator
    public void resetToOffset(int newOffset) {
        reset();
        this.pos = this.start + newOffset;
    }

    @Override // android.icu.impl.coll.CollationIterator
    public int getOffset() {
        return this.pos - this.start;
    }

    public void setText(boolean numeric, CharSequence s, int p) {
        reset(numeric);
        this.seq = s;
        this.start = 0;
        this.pos = p;
        this.limit = s.length();
    }

    @Override // android.icu.impl.coll.CollationIterator
    public int nextCodePoint() {
        if (this.pos == this.limit) {
            return -1;
        }
        CharSequence charSequence = this.seq;
        int i = this.pos;
        this.pos = i + 1;
        char c = charSequence.charAt(i);
        if (Character.isHighSurrogate(c) && this.pos != this.limit) {
            char trail = this.seq.charAt(this.pos);
            if (Character.isLowSurrogate(trail)) {
                this.pos++;
                return Character.toCodePoint(c, trail);
            }
        }
        return c;
    }

    @Override // android.icu.impl.coll.CollationIterator
    public int previousCodePoint() {
        if (this.pos == this.start) {
            return -1;
        }
        CharSequence charSequence = this.seq;
        int i = this.pos - 1;
        this.pos = i;
        char c = charSequence.charAt(i);
        if (Character.isLowSurrogate(c) && this.pos != this.start) {
            char lead = this.seq.charAt(this.pos - 1);
            if (Character.isHighSurrogate(lead)) {
                this.pos--;
                return Character.toCodePoint(lead, c);
            }
        }
        return c;
    }

    @Override // android.icu.impl.coll.CollationIterator
    protected long handleNextCE32() {
        if (this.pos == this.limit) {
            return -4294967104L;
        }
        CharSequence charSequence = this.seq;
        int i = this.pos;
        this.pos = i + 1;
        char c = charSequence.charAt(i);
        return makeCodePointAndCE32Pair(c, this.trie.getFromU16SingleLead(c));
    }

    @Override // android.icu.impl.coll.CollationIterator
    protected char handleGetTrailSurrogate() {
        if (this.pos == this.limit) {
            return (char) 0;
        }
        char trail = this.seq.charAt(this.pos);
        if (Character.isLowSurrogate(trail)) {
            this.pos++;
        }
        return trail;
    }

    @Override // android.icu.impl.coll.CollationIterator
    protected void forwardNumCodePoints(int num) {
        while (num > 0 && this.pos != this.limit) {
            CharSequence charSequence = this.seq;
            int i = this.pos;
            this.pos = i + 1;
            char c = charSequence.charAt(i);
            num--;
            if (Character.isHighSurrogate(c) && this.pos != this.limit && Character.isLowSurrogate(this.seq.charAt(this.pos))) {
                this.pos++;
            }
        }
    }

    @Override // android.icu.impl.coll.CollationIterator
    protected void backwardNumCodePoints(int num) {
        while (num > 0 && this.pos != this.start) {
            CharSequence charSequence = this.seq;
            int i = this.pos - 1;
            this.pos = i;
            char c = charSequence.charAt(i);
            num--;
            if (Character.isLowSurrogate(c) && this.pos != this.start && Character.isHighSurrogate(this.seq.charAt(this.pos - 1))) {
                this.pos--;
            }
        }
    }
}
