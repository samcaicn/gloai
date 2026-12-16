package android.icu.impl;

import android.icu.text.NumberFormat;
import android.icu.text.SymbolTable;
import java.text.Format;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class FormattedStringBuilder implements CharSequence, Appendable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final FormattedStringBuilder EMPTY = new FormattedStringBuilder();
    private static final Map<Object, Character> fieldToDebugChar = new HashMap();
    int appendOffset;
    Object appendableField;
    char[] chars;
    Object[] fields;
    int length;
    int zero;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public interface FieldWrapper {
        Format.Field unwrap();
    }

    static {
        fieldToDebugChar.put(NumberFormat.Field.SIGN, '-');
        fieldToDebugChar.put(NumberFormat.Field.INTEGER, Character.valueOf(UCharacterProperty.LATIN_SMALL_LETTER_I_));
        fieldToDebugChar.put(NumberFormat.Field.FRACTION, 'f');
        fieldToDebugChar.put(NumberFormat.Field.EXPONENT, 'e');
        fieldToDebugChar.put(NumberFormat.Field.EXPONENT_SIGN, '+');
        fieldToDebugChar.put(NumberFormat.Field.EXPONENT_SYMBOL, 'E');
        fieldToDebugChar.put(NumberFormat.Field.DECIMAL_SEPARATOR, '.');
        fieldToDebugChar.put(NumberFormat.Field.GROUPING_SEPARATOR, ',');
        fieldToDebugChar.put(NumberFormat.Field.PERCENT, '%');
        fieldToDebugChar.put(NumberFormat.Field.PERMILLE, (char) 8240);
        fieldToDebugChar.put(NumberFormat.Field.CURRENCY, Character.valueOf(SymbolTable.SYMBOL_REF));
        fieldToDebugChar.put(NumberFormat.Field.MEASURE_UNIT, 'u');
        fieldToDebugChar.put(NumberFormat.Field.COMPACT, 'C');
    }

    public static Format.Field unwrapField(Object field) {
        if (field == null) {
            return null;
        }
        if (field instanceof FieldWrapper) {
            return ((FieldWrapper) field).unwrap();
        }
        if (field instanceof Format.Field) {
            return (Format.Field) field;
        }
        throw new AssertionError("Not a field: " + field);
    }

    public FormattedStringBuilder() {
        this(40);
    }

    public FormattedStringBuilder(int capacity) {
        this.appendOffset = 0;
        this.appendableField = null;
        this.chars = new char[capacity];
        this.fields = new Object[capacity];
        this.zero = capacity / 2;
        this.length = 0;
    }

    public FormattedStringBuilder(FormattedStringBuilder source) {
        this.appendOffset = 0;
        this.appendableField = null;
        copyFrom(source);
    }

    public void copyFrom(FormattedStringBuilder source) {
        this.chars = Arrays.copyOf(source.chars, source.chars.length);
        this.fields = Arrays.copyOf(source.fields, source.fields.length);
        this.zero = source.zero;
        this.length = source.length;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.length;
    }

    public int codePointCount() {
        return Character.codePointCount(this, 0, length());
    }

    @Override // java.lang.CharSequence
    public char charAt(int index) {
        return this.chars[this.zero + index];
    }

    public Object fieldAt(int index) {
        return this.fields[this.zero + index];
    }

    public int getFirstCodePoint() {
        if (this.length == 0) {
            return -1;
        }
        return Character.codePointAt(this.chars, this.zero, this.zero + this.length);
    }

    public int getLastCodePoint() {
        if (this.length == 0) {
            return -1;
        }
        return Character.codePointBefore(this.chars, this.zero + this.length, this.zero);
    }

    public int codePointAt(int index) {
        return Character.codePointAt(this.chars, this.zero + index, this.zero + this.length);
    }

    public int codePointBefore(int index) {
        return Character.codePointBefore(this.chars, this.zero + index, this.zero);
    }

    public FormattedStringBuilder clear() {
        this.zero = getCapacity() / 2;
        this.length = 0;
        return this;
    }

    public void setAppendIndex(int index) {
        this.appendOffset = this.length - index;
    }

    public int appendChar16(char codeUnit, Object field) {
        return insertChar16(this.length - this.appendOffset, codeUnit, field);
    }

    public int insertChar16(int index, char codeUnit, Object field) {
        int position = prepareForInsert(index, 1);
        this.chars[position] = codeUnit;
        this.fields[position] = field;
        return 1;
    }

    public int appendCodePoint(int codePoint, Object field) {
        return insertCodePoint(this.length - this.appendOffset, codePoint, field);
    }

    public int insertCodePoint(int index, int codePoint, Object field) {
        int count = Character.charCount(codePoint);
        int position = prepareForInsert(index, count);
        Character.toChars(codePoint, this.chars, position);
        this.fields[position] = field;
        if (count == 2) {
            this.fields[position + 1] = field;
        }
        return count;
    }

    public int append(CharSequence sequence, Object field) {
        return insert(this.length - this.appendOffset, sequence, field);
    }

    public int insert(int index, CharSequence sequence, Object field) {
        if (sequence.length() == 0) {
            return 0;
        }
        if (sequence.length() == 1) {
            return insertCodePoint(index, sequence.charAt(0), field);
        }
        return insert(index, sequence, 0, sequence.length(), field);
    }

    public int insert(int index, CharSequence sequence, int start, int end, Object field) {
        int count = end - start;
        int position = prepareForInsert(index, count);
        for (int i = 0; i < count; i++) {
            this.chars[position + i] = sequence.charAt(start + i);
            this.fields[position + i] = field;
        }
        return count;
    }

    public int splice(int startThis, int endThis, CharSequence sequence, int startOther, int endOther, Object field) {
        int position;
        int thisLength = endThis - startThis;
        int otherLength = endOther - startOther;
        int count = otherLength - thisLength;
        if (count > 0) {
            position = prepareForInsert(startThis, count);
        } else {
            int position2 = -count;
            position = remove(startThis, position2);
        }
        for (int i = 0; i < otherLength; i++) {
            this.chars[position + i] = sequence.charAt(startOther + i);
            this.fields[position + i] = field;
        }
        return count;
    }

    public int append(char[] chars, Object[] fields) {
        return insert(this.length - this.appendOffset, chars, fields);
    }

    public int insert(int index, char[] chars, Object[] fields) {
        int count = chars.length;
        if (count == 0) {
            return 0;
        }
        int position = prepareForInsert(index, count);
        for (int i = 0; i < count; i++) {
            this.chars[position + i] = chars[i];
            this.fields[position + i] = fields == null ? null : fields[i];
        }
        return count;
    }

    public int append(FormattedStringBuilder other) {
        return insert(this.length - this.appendOffset, other);
    }

    public int insert(int index, FormattedStringBuilder other) {
        if (this == other) {
            throw new IllegalArgumentException("Cannot call insert/append on myself");
        }
        int count = other.length;
        if (count == 0) {
            return 0;
        }
        int position = prepareForInsert(index, count);
        for (int i = 0; i < count; i++) {
            this.chars[position + i] = other.charAt(i);
            this.fields[position + i] = other.fieldAt(i);
        }
        return count;
    }

    private int prepareForInsert(int index, int count) {
        if (index == -1) {
            index = this.length;
        }
        if (index == 0 && this.zero - count >= 0) {
            this.zero -= count;
            this.length += count;
            return this.zero;
        }
        if (index == this.length && this.zero + this.length + count < getCapacity()) {
            this.length += count;
            return (this.zero + this.length) - count;
        }
        return prepareForInsertHelper(index, count);
    }

    private int prepareForInsertHelper(int index, int count) {
        int oldCapacity = getCapacity();
        int oldZero = this.zero;
        char[] oldChars = this.chars;
        Object[] oldFields = this.fields;
        if (this.length + count > oldCapacity) {
            int newCapacity = (this.length + count) * 2;
            int newZero = (newCapacity / 2) - ((this.length + count) / 2);
            char[] newChars = new char[newCapacity];
            Object[] newFields = new Object[newCapacity];
            System.arraycopy(oldChars, oldZero, newChars, newZero, index);
            System.arraycopy(oldChars, oldZero + index, newChars, newZero + index + count, this.length - index);
            System.arraycopy(oldFields, oldZero, newFields, newZero, index);
            System.arraycopy(oldFields, oldZero + index, newFields, newZero + index + count, this.length - index);
            this.chars = newChars;
            this.fields = newFields;
            this.zero = newZero;
            this.length += count;
        } else {
            int newZero2 = (oldCapacity / 2) - ((this.length + count) / 2);
            System.arraycopy(oldChars, oldZero, oldChars, newZero2, this.length);
            System.arraycopy(oldChars, newZero2 + index, oldChars, newZero2 + index + count, this.length - index);
            System.arraycopy(oldFields, oldZero, oldFields, newZero2, this.length);
            System.arraycopy(oldFields, newZero2 + index, oldFields, newZero2 + index + count, this.length - index);
            this.zero = newZero2;
            this.length += count;
        }
        return this.zero + index;
    }

    private int remove(int index, int count) {
        int position = this.zero + index;
        System.arraycopy(this.chars, position + count, this.chars, position, (this.length - index) - count);
        System.arraycopy(this.fields, position + count, this.fields, position, (this.length - index) - count);
        this.length -= count;
        return position;
    }

    private int getCapacity() {
        return this.chars.length;
    }

    @Override // java.lang.CharSequence
    @Deprecated
    public CharSequence subSequence(int start, int end) {
        FormattedStringBuilder other = new FormattedStringBuilder(this);
        other.zero = this.zero + start;
        other.length = end - start;
        return other;
    }

    public String subString(int start, int end) {
        if (start < 0 || end > this.length || end < start) {
            throw new IndexOutOfBoundsException();
        }
        return new String(this.chars, this.zero + start, end - start);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.chars, this.zero, this.length);
    }

    public String toDebugString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<FormattedStringBuilder [");
        sb.append(toString());
        sb.append("] [");
        for (int i = this.zero; i < this.zero + this.length; i++) {
            if (this.fields[i] == null) {
                sb.append('n');
            } else if (fieldToDebugChar.containsKey(this.fields[i])) {
                sb.append(fieldToDebugChar.get(this.fields[i]));
            } else {
                sb.append('?');
            }
        }
        sb.append("]>");
        return sb.toString();
    }

    public char[] toCharArray() {
        return Arrays.copyOfRange(this.chars, this.zero, this.zero + this.length);
    }

    public Object[] toFieldArray() {
        return Arrays.copyOfRange(this.fields, this.zero, this.zero + this.length);
    }

    public void setAppendableField(Object field) {
        this.appendableField = field;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence csq) {
        insert(this.length - this.appendOffset, csq, this.appendableField);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence csq, int start, int end) {
        insert(this.length - this.appendOffset, csq, start, end, this.appendableField);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(char c) {
        insertChar16(this.length - this.appendOffset, c, this.appendableField);
        return this;
    }

    public boolean contentEquals(char[] chars, Object[] fields) {
        if (chars.length != this.length || fields.length != this.length) {
            return false;
        }
        for (int i = 0; i < this.length; i++) {
            if (this.chars[this.zero + i] != chars[i] || unwrapField(this.fields[this.zero + i]) != unwrapField(fields[i])) {
                return false;
            }
        }
        return true;
    }

    public boolean contentEquals(FormattedStringBuilder other) {
        if (this.length != other.length) {
            return false;
        }
        for (int i = 0; i < this.length; i++) {
            if (charAt(i) != other.charAt(i) || unwrapField(fieldAt(i)) != unwrapField(other.fieldAt(i))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        throw new UnsupportedOperationException("Don't call #hashCode() or #equals() on a mutable.");
    }

    public boolean equals(Object other) {
        throw new UnsupportedOperationException("Don't call #hashCode() or #equals() on a mutable.");
    }
}
