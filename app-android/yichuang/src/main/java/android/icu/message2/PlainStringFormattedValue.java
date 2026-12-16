package android.icu.message2;

import android.icu.text.ConstrainedFieldPosition;
import android.icu.text.FormattedValue;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.text.AttributedCharacterIterator;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class PlainStringFormattedValue implements FormattedValue {
    private final String value;

    @Deprecated
    public PlainStringFormattedValue(String value) {
        if (value == null) {
            throw new IllegalAccessError("Should not try to wrap a null in a formatted value");
        }
        this.value = value;
    }

    @Override // java.lang.CharSequence
    @Deprecated
    public int length() {
        if (this.value == null) {
            return 0;
        }
        return this.value.length();
    }

    @Override // java.lang.CharSequence
    @Deprecated
    public char charAt(int index) {
        return this.value.charAt(index);
    }

    @Override // java.lang.CharSequence
    @Deprecated
    public CharSequence subSequence(int start, int end) {
        return this.value.subSequence(start, end);
    }

    @Override // android.icu.text.FormattedValue
    @Deprecated
    public <A extends Appendable> A appendTo(A appendable) {
        try {
            appendable.append(this.value);
            return appendable;
        } catch (IOException e) {
            throw new UncheckedIOException("problem appending", e);
        }
    }

    @Override // android.icu.text.FormattedValue
    @Deprecated
    public boolean nextPosition(ConstrainedFieldPosition cfpos) {
        throw new RuntimeException("nextPosition not yet implemented");
    }

    @Override // android.icu.text.FormattedValue
    @Deprecated
    public AttributedCharacterIterator toCharacterIterator() {
        throw new RuntimeException("toCharacterIterator not yet implemented");
    }

    @Override // android.icu.text.FormattedValue, java.lang.CharSequence
    @Deprecated
    public String toString() {
        return this.value;
    }
}
