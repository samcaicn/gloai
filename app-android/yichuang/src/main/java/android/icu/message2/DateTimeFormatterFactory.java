package android.icu.message2;

import android.icu.impl.locale.LanguageTag;
import android.icu.text.DateFormat;
import android.icu.util.GregorianCalendar;
import android.icu.util.SimpleTimeZone;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class DateTimeFormatterFactory implements FormatterFactory {
    private static final Pattern ISO_PATTERN = Pattern.compile("^(([0-9]{4})-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])){1}(T([01][0-9]|2[0-3]):([0-5][0-9]):([0-5][0-9])(\\.[0-9]{1,3})?(Z|[+-]((0[0-9]|1[0-3]):[0-5][0-9]|14:00))?)?$");
    private final String kind;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public DateTimeFormatterFactory(String kind) {
        char c;
        switch (kind.hashCode()) {
            case 3076014:
                if (kind.equals("date")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3560141:
                if (kind.equals("time")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1793702779:
                if (kind.equals("datetime")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
                break;
            default:
                kind = "datetime";
                break;
        }
        this.kind = kind;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static int stringToStyle(String option) {
        char c;
        switch (option.hashCode()) {
            case -1078030475:
                if (option.equals("medium")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3154575:
                if (option.equals("full")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3327612:
                if (option.equals("long")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 109413500:
                if (option.equals("short")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            default:
                throw new IllegalArgumentException("Invalid datetime style: " + option);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c8, code lost:
    
        if (r11.equals("datetime") != false) goto L60;
     */
    @Override // android.icu.message2.FormatterFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.icu.message2.Formatter createFormatter(java.util.Locale r14, java.util.Map<java.lang.String, java.lang.Object> r15) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.message2.DateTimeFormatterFactory.createFormatter(java.util.Locale, java.util.Map):android.icu.message2.Formatter");
    }

    private static int getDateTimeStyle(Map<String, Object> options, String key) {
        String opt = OptUtils.getString(options, key);
        if (opt != null) {
            return stringToStyle(opt);
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0128, code lost:
    
        if (r1.equals("2-digit") != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d8, code lost:
    
        if (r1.equals("long") != false) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getDateFieldOptions(java.util.Map<java.lang.String, java.lang.Object> r13) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.message2.DateTimeFormatterFactory.getDateFieldOptions(java.util.Map):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0156, code lost:
    
        if (r2.equals("short") != false) goto L111;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getTimeFieldOptions(java.util.Map<java.lang.String, java.lang.Object> r13) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.message2.DateTimeFormatterFactory.getTimeFieldOptions(java.util.Map):java.lang.String");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class DateTimeFormatter implements Formatter {
        private final DateFormat icuFormatter;
        private final Locale locale;

        private DateTimeFormatter(Locale locale, DateFormat df) {
            this.locale = locale;
            this.icuFormatter = df;
        }

        @Override // android.icu.message2.Formatter
        public FormattedPlaceholder format(Object toFormat, Map<String, Object> variableOptions) {
            if (toFormat == null) {
                return null;
            }
            if (toFormat instanceof CharSequence) {
                toFormat = DateTimeFormatterFactory.parseIso8601(toFormat.toString());
                if (toFormat instanceof CharSequence) {
                    return new FormattedPlaceholder(toFormat, new PlainStringFormattedValue("{|" + toFormat + "|}"));
                }
            }
            if (toFormat instanceof Calendar) {
                TimeZone tz = ((Calendar) toFormat).getTimeZone();
                long milis = ((Calendar) toFormat).getTimeInMillis();
                android.icu.util.TimeZone icuTz = android.icu.util.TimeZone.getTimeZone(tz.getID());
                android.icu.util.Calendar calendar = android.icu.util.Calendar.getInstance(icuTz, this.locale);
                calendar.setTimeInMillis(milis);
                toFormat = calendar;
            }
            String result = this.icuFormatter.format(toFormat);
            return new FormattedPlaceholder(toFormat, new PlainStringFormattedValue(result));
        }

        @Override // android.icu.message2.Formatter
        public String formatToString(Object toFormat, Map<String, Object> variableOptions) {
            FormattedPlaceholder result = format(toFormat, variableOptions);
            if (result != null) {
                return result.toString();
            }
            return null;
        }
    }

    private static Integer safeParse(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object parseIso8601(String text) {
        Integer millisecond;
        Matcher m = ISO_PATTERN.matcher(text);
        if (!m.find() || m.groupCount() != 12 || m.group().isEmpty()) {
            return text;
        }
        Integer year = safeParse(m.group(2));
        Integer month = safeParse(m.group(3));
        Integer day = safeParse(m.group(4));
        Integer hour = safeParse(m.group(6));
        Integer minute = safeParse(m.group(7));
        Integer second = safeParse(m.group(8));
        Integer.valueOf(0);
        if (m.group(9) != null) {
            String z = (m.group(9) + "000").substring(1, 4);
            millisecond = safeParse(z);
        } else {
            millisecond = 0;
        }
        String tzPart = m.group(10);
        if (hour == null) {
            hour = 0;
            minute = 0;
            second = 0;
        }
        GregorianCalendar gc = new GregorianCalendar(year.intValue(), month.intValue() - 1, day.intValue(), hour.intValue(), minute.intValue(), second.intValue());
        gc.set(14, millisecond.intValue());
        if (tzPart != null) {
            if (tzPart.equals("Z")) {
                gc.setTimeZone(android.icu.util.TimeZone.GMT_ZONE);
            } else {
                int sign = tzPart.startsWith(LanguageTag.SEP) ? -1 : 1;
                String[] tzParts = tzPart.substring(1).split(":");
                if (tzParts.length == 2) {
                    Integer tzHour = safeParse(tzParts[0]);
                    Integer tzMin = safeParse(tzParts[1]);
                    if (tzHour != null && tzMin != null) {
                        int offset = ((tzHour.intValue() * 60) + tzMin.intValue()) * sign * 60 * 1000;
                        gc.setTimeZone(new SimpleTimeZone(offset, "offset"));
                    }
                }
            }
        }
        return gc;
    }
}
