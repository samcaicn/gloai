package android.icu.impl;

import android.icu.lang.UCharacter;
import android.icu.text.UnicodeSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class StringSegment implements CharSequence {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int end;
    private boolean foldCase;
    private int start = 0;
    private final String str;

    public StringSegment(String str, boolean foldCase) {
        this.str = str;
        this.end = str.length();
        this.foldCase = foldCase;
    }

    public int getOffset() {
        return this.start;
    }

    public void setOffset(int start) {
        this.start = start;
    }

    public void adjustOffset(int delta) {
        this.start += delta;
    }

    public void adjustOffsetByCodePoint() {
        this.start += Character.charCount(getCodePoint());
    }

    public void setLength(int length) {
        this.end = this.start + length;
    }

    public void resetLength() {
        this.end = this.str.length();
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.end - this.start;
    }

    @Override // java.lang.CharSequence
    public char charAt(int index) {
        return this.str.charAt(this.start + index);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int start, int end) {
        return this.str.subSequence(this.start + start, this.start + end);
    }

    public int getCodePoint() {
        char lead = this.str.charAt(this.start);
        if (Character.isHighSurrogate(lead) && this.start + 1 < this.end) {
            char trail = this.str.charAt(this.start + 1);
            if (Character.isLowSurrogate(trail)) {
                return Character.toCodePoint(lead, trail);
            }
        }
        return lead;
    }

    public int codePointAt(int index) {
        return this.str.codePointAt(this.start + index);
    }

    public boolean startsWith(int otherCp) {
        return codePointsEqual(getCodePoint(), otherCp, this.foldCase);
    }

    public boolean startsWith(UnicodeSet uniset) {
        int cp = getCodePoint();
        if (cp == -1) {
            return false;
        }
        return uniset.contains(cp);
    }

    public boolean startsWith(CharSequence other) {
        if (other == null || other.length() == 0 || length() == 0) {
            return false;
        }
        int cp1 = Character.codePointAt(this, 0);
        int cp2 = Character.codePointAt(other, 0);
        return codePointsEqual(cp1, cp2, this.foldCase);
    }

    public int getCommonPrefixLength(CharSequence other) {
        return getPrefixLengthInternal(other, this.foldCase);
    }

    public int getCaseSensitivePrefixLength(CharSequence other) {
        return getPrefixLengthInternal(other, false);
    }

    private int getPrefixLengthInternal(CharSequence other, boolean foldCase) {
        int offset = 0;
        while (offset < Math.min(length(), other.length())) {
            int cp1 = Character.codePointAt(this, offset);
            int cp2 = Character.codePointAt(other, offset);
            if (!codePointsEqual(cp1, cp2, foldCase)) {
                break;
            }
            offset += Character.charCount(cp1);
        }
        return offset;
    }

    private static final boolean codePointsEqual(int cp1, int cp2, boolean foldCase) {
        if (cp1 == cp2) {
            return true;
        }
        if (foldCase && UCharacter.foldCase(cp1, true) == UCharacter.foldCase(cp2, true)) {
            return true;
        }
        return false;
    }

    public boolean contentEquals(CharSequence other) {
        return Utility.charSequenceEquals(this, other);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.str.substring(0, this.start) + "[" + this.str.substring(this.start, this.end) + "]" + this.str.substring(this.end);
    }

    public String asString() {
        return this.str.substring(this.start, this.end);
    }
}
