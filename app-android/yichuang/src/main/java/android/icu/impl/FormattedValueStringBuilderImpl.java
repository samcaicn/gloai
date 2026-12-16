package android.icu.impl;

import android.icu.impl.FormattedStringBuilder;
import android.icu.impl.StaticUnicodeSets;
import android.icu.text.ConstrainedFieldPosition;
import android.icu.text.ListFormatter;
import android.icu.text.NumberFormat;
import android.icu.text.UFormat;
import android.icu.text.UnicodeSet;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;
import java.text.FieldPosition;
import java.text.Format;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class FormattedValueStringBuilderImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class SpanFieldPlaceholder implements FormattedStringBuilder.FieldWrapper {
        public int length;
        public Format.Field normalField;
        public UFormat.SpanField spanField;
        public int start;
        public Object value;

        @Override // android.icu.impl.FormattedStringBuilder.FieldWrapper
        public Format.Field unwrap() {
            return this.normalField;
        }
    }

    public static int findSpan(FormattedStringBuilder self, Object value) {
        for (int i = self.zero; i < self.zero + self.length; i++) {
            if ((self.fields[i] instanceof SpanFieldPlaceholder) && ((SpanFieldPlaceholder) self.fields[i]).value.equals(value)) {
                return i - self.zero;
            }
        }
        return -1;
    }

    public static void applySpanRange(FormattedStringBuilder self, UFormat.SpanField spanField, Object value, int start, int end) {
        for (int i = self.zero + start; i < self.zero + end; i++) {
            Object oldField = self.fields[i];
            SpanFieldPlaceholder newField = new SpanFieldPlaceholder();
            newField.spanField = spanField;
            newField.normalField = (Format.Field) oldField;
            newField.value = value;
            newField.start = start;
            newField.length = end - start;
            self.fields[i] = newField;
        }
    }

    public static boolean nextFieldPosition(FormattedStringBuilder self, FieldPosition fp) {
        Format.Field rawField = fp.getFieldAttribute();
        if (rawField == null) {
            if (fp.getField() == 0) {
                rawField = NumberFormat.Field.INTEGER;
            } else {
                if (fp.getField() != 1) {
                    return false;
                }
                rawField = NumberFormat.Field.FRACTION;
            }
        }
        if (!(rawField instanceof NumberFormat.Field)) {
            throw new IllegalArgumentException("You must pass an instance of android.icu.text.NumberFormat.Field as your FieldPosition attribute.  You passed: " + rawField.getClass().toString());
        }
        ConstrainedFieldPosition cfpos = new ConstrainedFieldPosition();
        cfpos.constrainField(rawField);
        cfpos.setState(rawField, null, fp.getBeginIndex(), fp.getEndIndex());
        if (nextPosition(self, cfpos, null)) {
            fp.setBeginIndex(cfpos.getStart());
            fp.setEndIndex(cfpos.getLimit());
            return true;
        }
        if (rawField == NumberFormat.Field.FRACTION && fp.getEndIndex() == 0) {
            boolean inside = false;
            int i = self.zero;
            while (i < self.zero + self.length) {
                if (isIntOrGroup(self.fields[i]) || self.fields[i] == NumberFormat.Field.DECIMAL_SEPARATOR) {
                    inside = true;
                } else if (inside) {
                    break;
                }
                i++;
            }
            fp.setBeginIndex(i - self.zero);
            fp.setEndIndex(i - self.zero);
        }
        return false;
    }

    public static AttributedCharacterIterator toCharacterIterator(FormattedStringBuilder self, Format.Field numericField) {
        ConstrainedFieldPosition cfpos = new ConstrainedFieldPosition();
        AttributedString as = new AttributedString(self.toString());
        while (nextPosition(self, cfpos, numericField)) {
            Object value = cfpos.getFieldValue();
            if (value == null) {
                value = cfpos.getField();
            }
            as.addAttribute(cfpos.getField(), value, cfpos.getStart(), cfpos.getLimit());
        }
        return as.getIterator();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class NullField extends Format.Field {
        static final NullField END = new NullField("end");
        private static final long serialVersionUID = 1;

        private NullField(String name) {
            super(name);
        }
    }

    public static boolean nextPosition(FormattedStringBuilder self, ConstrainedFieldPosition cfpos, Format.Field numericField) {
        int fieldStart = -1;
        Object currField = null;
        boolean prevIsSpan = false;
        if (cfpos.getLimit() > 0) {
            prevIsSpan = (cfpos.getField() instanceof UFormat.SpanField) && cfpos.getStart() < cfpos.getLimit();
        }
        boolean prevIsNumeric = false;
        if (numericField != null) {
            prevIsNumeric = cfpos.getField() == numericField;
        }
        boolean prevIsInteger = cfpos.getField() == NumberFormat.Field.INTEGER;
        int i = self.zero + cfpos.getLimit();
        while (i <= self.zero + self.length) {
            Object _field = i < self.zero + self.length ? self.fields[i] : NullField.END;
            if (currField != null) {
                if (currField != _field) {
                    int end = i - self.zero;
                    if (isTrimmable(currField)) {
                        end = trimBack(self, end);
                    }
                    if (end <= fieldStart) {
                        fieldStart = -1;
                        currField = null;
                        i--;
                    } else {
                        int start = fieldStart;
                        if (isTrimmable(currField)) {
                            start = trimFront(self, start);
                        }
                        cfpos.setState((Format.Field) currField, null, start, end);
                        return true;
                    }
                } else {
                    continue;
                }
            } else {
                int end2 = self.zero;
                if (i > end2 && prevIsSpan) {
                    SpanFieldPlaceholder ph = (SpanFieldPlaceholder) self.fields[i - 1];
                    if (ph.normalField == ListFormatter.Field.ELEMENT) {
                        if (cfpos.matchesField(ListFormatter.Field.ELEMENT, null)) {
                            int fieldStart2 = (i - self.zero) - ph.length;
                            int fieldStart3 = ph.length;
                            int end3 = fieldStart3 + fieldStart2;
                            cfpos.setState(ListFormatter.Field.ELEMENT, null, fieldStart2, end3);
                            return true;
                        }
                    } else {
                        i -= ph.length;
                        _field = ((SpanFieldPlaceholder) self.fields[i]).normalField;
                    }
                }
                if (cfpos.matchesField(NumberFormat.Field.INTEGER, null) && i > self.zero && !prevIsInteger && !prevIsNumeric && isIntOrGroup(self.fields[i - 1]) && !isIntOrGroup(_field)) {
                    int j = i - 1;
                    while (j >= self.zero && isIntOrGroup(self.fields[j])) {
                        j--;
                    }
                    cfpos.setState(NumberFormat.Field.INTEGER, null, (j - self.zero) + 1, i - self.zero);
                    return true;
                }
                if (numericField != null && cfpos.matchesField(numericField, null) && i > self.zero && !prevIsNumeric && isNumericField(self.fields[i - 1]) && !isNumericField(_field)) {
                    int j2 = i - 1;
                    while (j2 >= self.zero && isNumericField(self.fields[j2])) {
                        j2--;
                    }
                    cfpos.setState(numericField, null, (j2 - self.zero) + 1, i - self.zero);
                    return true;
                }
                SpanFieldPlaceholder ph2 = null;
                if (_field instanceof SpanFieldPlaceholder) {
                    ph2 = (SpanFieldPlaceholder) _field;
                    _field = ph2.normalField;
                }
                if (ph2 != null && (ph2.start == -1 || ph2.start == i - self.zero)) {
                    if (cfpos.matchesField(ph2.spanField, ph2.value)) {
                        int fieldStart4 = i - self.zero;
                        int end4 = ph2.length + fieldStart4;
                        cfpos.setState(ph2.spanField, ph2.value, fieldStart4, end4);
                        return true;
                    }
                    if (ph2.normalField == ListFormatter.Field.ELEMENT) {
                        if (cfpos.matchesField(ListFormatter.Field.ELEMENT, null)) {
                            int fieldStart5 = i - self.zero;
                            int end5 = ph2.length + fieldStart5;
                            cfpos.setState(ListFormatter.Field.ELEMENT, null, fieldStart5, end5);
                            return true;
                        }
                        i += ph2.length - 1;
                    }
                } else if (_field != NumberFormat.Field.INTEGER && _field != null && _field != NullField.END && cfpos.matchesField((Format.Field) _field, null)) {
                    fieldStart = i - self.zero;
                    currField = _field;
                }
                prevIsSpan = false;
                prevIsNumeric = false;
                prevIsInteger = false;
            }
            i++;
        }
        cfpos.setState(cfpos.getField(), cfpos.getFieldValue(), self.length, self.length);
        return false;
    }

    private static boolean isIntOrGroup(Object field) {
        Object field2 = FormattedStringBuilder.unwrapField(field);
        return field2 == NumberFormat.Field.INTEGER || field2 == NumberFormat.Field.GROUPING_SEPARATOR;
    }

    private static boolean isNumericField(Object field) {
        Object field2 = FormattedStringBuilder.unwrapField(field);
        return field2 == null || NumberFormat.Field.class.isAssignableFrom(field2.getClass());
    }

    private static boolean isTrimmable(Object field) {
        return (field == NumberFormat.Field.GROUPING_SEPARATOR || (field instanceof ListFormatter.Field)) ? false : true;
    }

    private static int trimBack(FormattedStringBuilder self, int limit) {
        return StaticUnicodeSets.get(StaticUnicodeSets.Key.DEFAULT_IGNORABLES).spanBack(self, limit, UnicodeSet.SpanCondition.CONTAINED);
    }

    private static int trimFront(FormattedStringBuilder self, int start) {
        return StaticUnicodeSets.get(StaticUnicodeSets.Key.DEFAULT_IGNORABLES).span(self, start, UnicodeSet.SpanCondition.CONTAINED);
    }
}
