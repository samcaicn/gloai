package java.util;

import android.compat.Compatibility;
import dalvik.system.VMRuntime;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import java.sql.Types;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalQueries;
import java.time.temporal.UnsupportedTemporalTypeException;
import java.util.Locale;
import jdk.internal.math.FormattedFloatingDecimal;
import libcore.icu.DecimalFormatData;
import libcore.icu.LocaleData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Formatter implements Closeable, Flushable {
    public static final long ENABLE_STRICT_FORMATTER_VALIDATION = 270674727;
    private static final char ZERO_SENTINEL = 65534;
    private Appendable a;
    private final Locale l;
    private IOException lastException;
    private char zero;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public enum BigDecimalLayoutForm {
        SCIENTIFIC,
        DECIMAL_FLOAT
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface FormatString {
        int index();

        void print(Object obj, Locale locale) throws IOException;

        String toString();
    }

    /* renamed from: -$$Nest$smisStrictValidationEnabled, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m303$$Nest$smisStrictValidationEnabled() {
        return isStrictValidationEnabled();
    }

    private static Charset toCharset(String csn) throws UnsupportedEncodingException {
        Objects.requireNonNull(csn, "charsetName");
        try {
            return Charset.forName(csn);
        } catch (IllegalCharsetNameException | UnsupportedCharsetException e) {
            throw new UnsupportedEncodingException(csn);
        }
    }

    private static final Appendable nonNullAppendable(Appendable a) {
        if (a == null) {
            return new StringBuilder();
        }
        return a;
    }

    private Formatter(Locale l, Appendable a) {
        this.zero = ZERO_SENTINEL;
        this.a = a;
        this.l = l;
    }

    private Formatter(Charset charset, Locale l, File file) throws FileNotFoundException {
        this(l, new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset)));
    }

    public Formatter() {
        this(Locale.getDefault(Locale.Category.FORMAT), new StringBuilder());
    }

    public Formatter(Appendable a) {
        this(Locale.getDefault(Locale.Category.FORMAT), nonNullAppendable(a));
    }

    public Formatter(Locale l) {
        this(l, new StringBuilder());
    }

    public Formatter(Appendable a, Locale l) {
        this(l, nonNullAppendable(a));
    }

    public Formatter(String fileName) throws FileNotFoundException {
        this(Locale.getDefault(Locale.Category.FORMAT), new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName))));
    }

    public Formatter(String fileName, String csn) throws FileNotFoundException, UnsupportedEncodingException {
        this(fileName, csn, Locale.getDefault(Locale.Category.FORMAT));
    }

    public Formatter(String fileName, String csn, Locale l) throws FileNotFoundException, UnsupportedEncodingException {
        this(toCharset(csn), l, new File(fileName));
    }

    public Formatter(String fileName, Charset charset, Locale l) throws IOException {
        this((Charset) Objects.requireNonNull(charset, "charset"), l, new File(fileName));
    }

    public Formatter(File file) throws FileNotFoundException {
        this(Locale.getDefault(Locale.Category.FORMAT), new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file))));
    }

    public Formatter(File file, String csn) throws FileNotFoundException, UnsupportedEncodingException {
        this(file, csn, Locale.getDefault(Locale.Category.FORMAT));
    }

    public Formatter(File file, String csn, Locale l) throws FileNotFoundException, UnsupportedEncodingException {
        this(toCharset(csn), l, file);
    }

    public Formatter(File file, Charset charset, Locale l) throws IOException {
        this((Charset) Objects.requireNonNull(charset, "charset"), l, file);
    }

    public Formatter(PrintStream ps) {
        this(Locale.getDefault(Locale.Category.FORMAT), (Appendable) Objects.requireNonNull(ps));
    }

    public Formatter(OutputStream os) {
        this(Locale.getDefault(Locale.Category.FORMAT), new BufferedWriter(new OutputStreamWriter(os)));
    }

    public Formatter(OutputStream os, String csn) throws UnsupportedEncodingException {
        this(os, csn, Locale.getDefault(Locale.Category.FORMAT));
    }

    public Formatter(OutputStream os, String csn, Locale l) throws UnsupportedEncodingException {
        this(l, new BufferedWriter(new OutputStreamWriter(os, csn)));
    }

    public Formatter(OutputStream os, Charset charset, Locale l) {
        this(l, new BufferedWriter(new OutputStreamWriter(os, charset)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public char zero() {
        char zero = this.zero;
        if (zero == 65534) {
            if (this.l != null && !this.l.equals(Locale.US)) {
                DecimalFormatData decimalFormatData = DecimalFormatData.getInstance(LocaleData.mapInvalidAndNullLocales(this.l));
                return decimalFormatData.getZeroDigit();
            }
            this.zero = '0';
            return '0';
        }
        return zero;
    }

    public Locale locale() {
        ensureOpen();
        return this.l;
    }

    public Appendable out() {
        ensureOpen();
        return this.a;
    }

    public String toString() {
        ensureOpen();
        return this.a.toString();
    }

    @Override // java.io.Flushable
    public void flush() {
        ensureOpen();
        if (this.a instanceof Flushable) {
            try {
                ((Flushable) this.a).flush();
            } catch (IOException ioe) {
                this.lastException = ioe;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.a == null) {
            return;
        }
        try {
            try {
                if (this.a instanceof Closeable) {
                    ((Closeable) this.a).close();
                }
            } catch (IOException ioe) {
                this.lastException = ioe;
            }
        } finally {
            this.a = null;
        }
    }

    private void ensureOpen() {
        if (this.a == null) {
            throw new FormatterClosedException();
        }
    }

    public IOException ioException() {
        return this.lastException;
    }

    public Formatter format(String format, Object... args) {
        return format(this.l, format, args);
    }

    public Formatter format(Locale l, String format, Object... args) {
        ensureOpen();
        int last = -1;
        int lasto = -1;
        List<FormatString> fsa = parse(format);
        for (int i = 0; i < fsa.size(); i++) {
            FormatString fs = fsa.get(i);
            int index = fs.index();
            Object obj = null;
            switch (index) {
                case -2:
                    fs.print(null, l);
                    break;
                case -1:
                    if (last < 0 || (args != null && last > args.length - 1)) {
                        throw new MissingFormatArgumentException(fs.toString());
                    }
                    if (args != null) {
                        obj = args[last];
                    }
                    fs.print(obj, l);
                    break;
                    break;
                case 0:
                    lasto++;
                    last = lasto;
                    if (args != null && lasto > args.length - 1) {
                        throw new MissingFormatArgumentException(fs.toString());
                    }
                    obj = args[lasto];
                    fs.print(obj, l);
                    break;
                default:
                    last = index - 1;
                    if (args != null) {
                        try {
                            if (last > args.length - 1) {
                                throw new MissingFormatArgumentException(fs.toString());
                            }
                        } catch (IOException x) {
                            this.lastException = x;
                            break;
                        }
                    }
                    if (args != null) {
                        obj = args[last];
                    }
                    fs.print(obj, l);
                    break;
            }
        }
        return this;
    }

    private List<FormatString> parse(String s) {
        ArrayList<FormatString> al = new ArrayList<>();
        int i = 0;
        int len = s.length();
        while (i < len) {
            int nextPercent = s.indexOf(37, i);
            if (s.charAt(i) != '%') {
                int plainTextStart = i;
                int plainTextEnd = nextPercent == -1 ? len : nextPercent;
                al.add(new FixedString(s, plainTextStart, plainTextEnd));
                i = plainTextEnd;
            } else {
                FormatSpecifierParser fsp = new FormatSpecifierParser(s, i + 1);
                al.add(fsp.getFormatSpecifier());
                i = fsp.getEndIdx();
            }
        }
        return al;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class FormatSpecifierParser {
        private static final String FLAGS = ",-(+# 0<";
        private String conv;
        private int cursor;
        private String flags;
        private final String format;
        private FormatSpecifier fs;
        private String index;
        private String precision;
        private String tT;
        private String width;

        public FormatSpecifierParser(String format, int startIdx) {
            this.format = format;
            this.cursor = startIdx;
            if (nextIsInt()) {
                String nint = nextInt();
                if (peek() == '$') {
                    this.index = nint;
                    advance();
                } else if (nint.charAt(0) == '0') {
                    back(nint.length());
                } else {
                    this.width = nint;
                }
            }
            this.flags = String.EMPTY;
            while (this.width == null && FLAGS.indexOf(peek()) >= 0) {
                this.flags += advance();
            }
            if (this.width == null && nextIsInt()) {
                this.width = nextInt();
            }
            if (peek() == '.') {
                advance();
                if (!nextIsInt()) {
                    throw new IllegalFormatPrecisionException(peek());
                }
                this.precision = nextInt();
            }
            if (peek() == 't' || peek() == 'T') {
                this.tT = String.valueOf(advance());
            }
            this.conv = String.valueOf(advance());
            this.fs = new FormatSpecifier(this.index, this.flags, this.width, this.precision, this.tT, this.conv);
        }

        private String nextInt() {
            int strBegin = this.cursor;
            while (nextIsInt()) {
                advance();
            }
            return this.format.substring(strBegin, this.cursor);
        }

        private boolean nextIsInt() {
            return !isEnd() && Character.isDigit(peek());
        }

        private char peek() {
            if (isEnd()) {
                throw new UnknownFormatConversionException("End of String");
            }
            return this.format.charAt(this.cursor);
        }

        private char advance() {
            if (isEnd()) {
                throw new UnknownFormatConversionException("End of String");
            }
            String str = this.format;
            int i = this.cursor;
            this.cursor = i + 1;
            return str.charAt(i);
        }

        private void back(int len) {
            this.cursor -= len;
        }

        private boolean isEnd() {
            return this.cursor == this.format.length();
        }

        public FormatSpecifier getFormatSpecifier() {
            return this.fs;
        }

        public int getEndIdx() {
            return this.cursor;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class FixedString implements FormatString {
        private final int end;
        private final String s;
        private final int start;

        FixedString(String s, int start, int end) {
            this.s = s;
            this.start = start;
            this.end = end;
        }

        @Override // java.util.Formatter.FormatString
        public int index() {
            return -2;
        }

        @Override // java.util.Formatter.FormatString
        public void print(Object arg, Locale l) throws IOException {
            Formatter.this.a.append(this.s, this.start, this.end);
        }

        @Override // java.util.Formatter.FormatString
        public String toString() {
            return this.s.substring(this.start, this.end);
        }
    }

    private static boolean isStrictValidationEnabled() {
        return VMRuntime.getSdkVersion() >= 35 && Compatibility.isChangeEnabled(ENABLE_STRICT_FORMATTER_VALIDATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class FormatSpecifier implements FormatString {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private char c;
        private boolean dt;
        private Flags f;
        private int index;
        private int precision;
        private int width;

        private void index(String s) {
            if (s != null) {
                try {
                    this.index = Integer.parseInt(s);
                    if (Formatter.m303$$Nest$smisStrictValidationEnabled() && this.index <= 0) {
                        throw new IllegalFormatArgumentIndexException(this.index);
                    }
                } catch (NumberFormatException e) {
                    if (Formatter.m303$$Nest$smisStrictValidationEnabled()) {
                        throw new IllegalFormatArgumentIndexException(Integer.MIN_VALUE);
                    }
                    this.index = -1;
                }
            }
        }

        @Override // java.util.Formatter.FormatString
        public int index() {
            return this.index;
        }

        private void flags(String s) {
            this.f = Flags.parse(s, 0, s.length());
            if (this.f.contains(Flags.PREVIOUS)) {
                this.index = -1;
            }
        }

        private void width(String s) {
            this.width = -1;
            if (s != null) {
                try {
                    this.width = Integer.parseInt(s);
                    if (this.width < 0) {
                        throw new IllegalFormatWidthException(this.width);
                    }
                } catch (NumberFormatException e) {
                    if (Formatter.m303$$Nest$smisStrictValidationEnabled()) {
                        throw new IllegalFormatWidthException(Integer.MIN_VALUE);
                    }
                }
            }
        }

        private void precision(String s) {
            this.precision = -1;
            if (s != null) {
                try {
                    this.precision = Integer.parseInt(s);
                    if (this.precision < 0) {
                        throw new IllegalFormatPrecisionException(this.precision);
                    }
                } catch (NumberFormatException e) {
                    if (Formatter.m303$$Nest$smisStrictValidationEnabled()) {
                        throw new IllegalFormatPrecisionException(Integer.MIN_VALUE);
                    }
                }
            }
        }

        private void conversion(char conv) {
            this.c = conv;
            if (!this.dt) {
                if (!Conversion.isValid(this.c)) {
                    throw new UnknownFormatConversionException(String.valueOf(this.c));
                }
                if (Character.isUpperCase(this.c)) {
                    this.f.add(Flags.UPPERCASE);
                    this.c = Character.toLowerCase(this.c);
                }
                if (Conversion.isText(this.c)) {
                    this.index = -2;
                }
            }
        }

        FormatSpecifier(char conv) {
            this.index = 0;
            this.f = Flags.NONE;
            this.width = -1;
            this.precision = -1;
            this.dt = false;
            this.c = conv;
            if (Character.isUpperCase(conv)) {
                this.f = Flags.UPPERCASE;
                this.c = Character.toLowerCase(conv);
            }
            if (Conversion.isText(conv)) {
                this.index = -2;
            }
        }

        FormatSpecifier(String indexStr, String flagsStr, String widthStr, String precisionStr, String tTStr, String convStr) {
            this.index = 0;
            this.f = Flags.NONE;
            this.width = -1;
            this.precision = -1;
            this.dt = false;
            index(indexStr);
            flags(flagsStr);
            width(widthStr);
            precision(precisionStr);
            if (tTStr != null) {
                this.dt = true;
                if (tTStr.equals("T")) {
                    this.f.add(Flags.UPPERCASE);
                }
            }
            conversion(convStr.charAt(0));
            if (this.dt) {
                checkDateTime();
                return;
            }
            if (Conversion.isGeneral(this.c)) {
                checkGeneral();
                return;
            }
            if (Conversion.isCharacter(this.c)) {
                checkCharacter();
                return;
            }
            if (Conversion.isInteger(this.c)) {
                checkInteger();
            } else if (Conversion.isFloat(this.c)) {
                checkFloat();
            } else {
                if (Conversion.isText(this.c)) {
                    checkText();
                    return;
                }
                throw new UnknownFormatConversionException(String.valueOf(this.c));
            }
        }

        @Override // java.util.Formatter.FormatString
        public void print(Object arg, Locale l) throws IOException {
            if (this.dt) {
                printDateTime(arg, l);
                return;
            }
            switch (this.c) {
                case '%':
                    print("%", l);
                    return;
                case 'a':
                case 'e':
                case 'f':
                case 'g':
                    printFloat(arg, l);
                    return;
                case 'b':
                    printBoolean(arg, l);
                    return;
                case 'c':
                    printCharacter(arg, l);
                    return;
                case 'd':
                case 'o':
                case 'x':
                    printInteger(arg, l);
                    return;
                case 'h':
                    printHashCode(arg, l);
                    return;
                case 'n':
                    Formatter.this.a.append(System.lineSeparator());
                    return;
                case 's':
                    printString(arg, l);
                    return;
                default:
                    return;
            }
        }

        private void printInteger(Object arg, Locale l) throws IOException {
            if (arg == null) {
                print("null", l);
                return;
            }
            if (arg instanceof Byte) {
                print(((Byte) arg).byteValue(), l);
                return;
            }
            if (arg instanceof Short) {
                print(((Short) arg).shortValue(), l);
                return;
            }
            if (arg instanceof Integer) {
                print(((Integer) arg).intValue(), l);
                return;
            }
            if (arg instanceof Long) {
                print(((Long) arg).longValue(), l);
            } else if (arg instanceof BigInteger) {
                print((BigInteger) arg, l);
            } else {
                failConversion(this.c, arg);
            }
        }

        private void printFloat(Object arg, Locale l) throws IOException {
            if (arg == null) {
                print("null", l);
                return;
            }
            if (arg instanceof Float) {
                print(((Float) arg).floatValue(), l);
                return;
            }
            if (arg instanceof Double) {
                print(((Double) arg).doubleValue(), l);
            } else if (arg instanceof BigDecimal) {
                print((BigDecimal) arg, l);
            } else {
                failConversion(this.c, arg);
            }
        }

        private void printDateTime(Object arg, Locale l) throws IOException {
            if (arg == null) {
                print("null", l);
                return;
            }
            Calendar cal = null;
            if (arg instanceof Long) {
                cal = Calendar.getInstance(l == null ? Locale.US : l);
                cal.setTimeInMillis(((Long) arg).longValue());
            } else if (arg instanceof Date) {
                cal = Calendar.getInstance(l == null ? Locale.US : l);
                cal.setTime((Date) arg);
            } else if (arg instanceof Calendar) {
                cal = (Calendar) ((Calendar) arg).clone();
                cal.setLenient(true);
            } else {
                if (arg instanceof TemporalAccessor) {
                    print((TemporalAccessor) arg, this.c, l);
                    return;
                }
                failConversion(this.c, arg);
            }
            print(cal, this.c, l);
        }

        private void printCharacter(Object arg, Locale l) throws IOException {
            if (arg == null) {
                print("null", l);
                return;
            }
            String s = null;
            if (arg instanceof Character) {
                s = ((Character) arg).toString();
            } else if (arg instanceof Byte) {
                byte i = ((Byte) arg).byteValue();
                if (Character.isValidCodePoint(i)) {
                    s = new String(Character.toChars(i));
                } else {
                    throw new IllegalFormatCodePointException(i);
                }
            } else if (arg instanceof Short) {
                short i2 = ((Short) arg).shortValue();
                if (Character.isValidCodePoint(i2)) {
                    s = new String(Character.toChars(i2));
                } else {
                    throw new IllegalFormatCodePointException(i2);
                }
            } else if (arg instanceof Integer) {
                int i3 = ((Integer) arg).intValue();
                if (Character.isValidCodePoint(i3)) {
                    s = new String(Character.toChars(i3));
                } else {
                    throw new IllegalFormatCodePointException(i3);
                }
            } else {
                failConversion(this.c, arg);
            }
            print(s, l);
        }

        private void printString(Object arg, Locale l) throws IOException {
            if (arg instanceof Formattable) {
                Formatter fmt = Formatter.this;
                if (fmt.locale() != l) {
                    fmt = new Formatter(fmt.out(), l);
                }
                ((Formattable) arg).formatTo(fmt, this.f.valueOf(), this.width, this.precision);
                return;
            }
            if (this.f.contains(Flags.ALTERNATE)) {
                failMismatch(Flags.ALTERNATE, 's');
            }
            if (arg == null) {
                print("null", l);
            } else {
                print(arg.toString(), l);
            }
        }

        private void printBoolean(Object arg, Locale l) throws IOException {
            String s;
            if (arg != null) {
                if (arg instanceof Boolean) {
                    s = ((Boolean) arg).toString();
                } else {
                    s = Boolean.toString(true);
                }
            } else {
                s = Boolean.toString(false);
            }
            print(s, l);
        }

        private void printHashCode(Object arg, Locale l) throws IOException {
            String s;
            if (arg == null) {
                s = "null";
            } else {
                s = Integer.toHexString(arg.hashCode());
            }
            print(s, l);
        }

        private void print(String s, Locale l) throws IOException {
            if (this.precision != -1 && this.precision < s.length()) {
                s = s.substring(0, this.precision);
            }
            if (this.f.contains(Flags.UPPERCASE)) {
                s = toUpperCaseWithLocale(s, l);
            }
            appendJustified(Formatter.this.a, s);
        }

        private String toUpperCaseWithLocale(String s, Locale l) {
            return s.toUpperCase((Locale) Objects.requireNonNullElse(l, Locale.getDefault(Locale.Category.FORMAT)));
        }

        private void appendJustified(Appendable a, CharSequence cs) throws IOException {
            if (this.width == -1) {
                a.append(cs);
                return;
            }
            boolean padRight = this.f.contains(Flags.LEFT_JUSTIFY);
            int sp = this.width - cs.length();
            if (padRight) {
                a.append(cs);
            }
            for (int i = 0; i < sp; i++) {
                a.append(' ');
            }
            if (!padRight) {
                a.append(cs);
            }
        }

        @Override // java.util.Formatter.FormatString
        public String toString() {
            StringBuilder sb = new StringBuilder("%");
            Flags dupf = this.f.dup().remove(Flags.UPPERCASE);
            sb.append(dupf.toString());
            if (this.index > 0) {
                sb.append(this.index).append('$');
            }
            if (this.width != -1) {
                sb.append(this.width);
            }
            if (this.precision != -1) {
                sb.append('.').append(this.precision);
            }
            if (this.dt) {
                sb.append(this.f.contains(Flags.UPPERCASE) ? 'T' : 't');
            }
            sb.append(this.f.contains(Flags.UPPERCASE) ? Character.toUpperCase(this.c) : this.c);
            return sb.toString();
        }

        private void checkGeneral() {
            if ((this.c == 'b' || this.c == 'h') && this.f.contains(Flags.ALTERNATE)) {
                failMismatch(Flags.ALTERNATE, this.c);
            }
            if (this.width == -1 && this.f.contains(Flags.LEFT_JUSTIFY)) {
                throw new MissingFormatWidthException(toString());
            }
            checkBadFlags(Flags.PLUS, Flags.LEADING_SPACE, Flags.ZERO_PAD, Flags.GROUP, Flags.PARENTHESES);
        }

        private void checkDateTime() {
            if (this.precision != -1) {
                throw new IllegalFormatPrecisionException(this.precision);
            }
            if (!DateTime.isValid(this.c)) {
                throw new UnknownFormatConversionException("t" + this.c);
            }
            checkBadFlags(Flags.ALTERNATE, Flags.PLUS, Flags.LEADING_SPACE, Flags.ZERO_PAD, Flags.GROUP, Flags.PARENTHESES);
            if (this.width == -1 && this.f.contains(Flags.LEFT_JUSTIFY)) {
                throw new MissingFormatWidthException(toString());
            }
        }

        private void checkCharacter() {
            if (this.precision != -1) {
                throw new IllegalFormatPrecisionException(this.precision);
            }
            checkBadFlags(Flags.ALTERNATE, Flags.PLUS, Flags.LEADING_SPACE, Flags.ZERO_PAD, Flags.GROUP, Flags.PARENTHESES);
            if (this.width == -1 && this.f.contains(Flags.LEFT_JUSTIFY)) {
                throw new MissingFormatWidthException(toString());
            }
        }

        private void checkInteger() {
            checkNumeric();
            if (this.precision != -1) {
                throw new IllegalFormatPrecisionException(this.precision);
            }
            if (this.c == 'd') {
                checkBadFlags(Flags.ALTERNATE);
            } else if (this.c == 'o') {
                checkBadFlags(Flags.GROUP);
            } else {
                checkBadFlags(Flags.GROUP);
            }
        }

        private void checkBadFlags(Flags... badFlags) {
            for (Flags badFlag : badFlags) {
                if (this.f.contains(badFlag)) {
                    failMismatch(badFlag, this.c);
                }
            }
        }

        private void checkFloat() {
            checkNumeric();
            if (this.c != 'f') {
                if (this.c == 'a') {
                    checkBadFlags(Flags.PARENTHESES, Flags.GROUP);
                } else if (this.c == 'e') {
                    checkBadFlags(Flags.GROUP);
                } else if (this.c == 'g') {
                    checkBadFlags(Flags.ALTERNATE);
                }
            }
        }

        private void checkNumeric() {
            if (this.width != -1 && this.width < 0) {
                throw new IllegalFormatWidthException(this.width);
            }
            if (this.precision != -1 && this.precision < 0) {
                throw new IllegalFormatPrecisionException(this.precision);
            }
            if (this.width == -1 && (this.f.contains(Flags.LEFT_JUSTIFY) || this.f.contains(Flags.ZERO_PAD))) {
                throw new MissingFormatWidthException(toString());
            }
            if ((this.f.contains(Flags.PLUS) && this.f.contains(Flags.LEADING_SPACE)) || (this.f.contains(Flags.LEFT_JUSTIFY) && this.f.contains(Flags.ZERO_PAD))) {
                throw new IllegalFormatFlagsException(this.f.toString());
            }
        }

        private void checkText() {
            if (this.precision != -1) {
                throw new IllegalFormatPrecisionException(this.precision);
            }
            switch (this.c) {
                case '%':
                    if (this.f.valueOf() != Flags.LEFT_JUSTIFY.valueOf() && this.f.valueOf() != Flags.NONE.valueOf()) {
                        throw new IllegalFormatFlagsException(this.f.toString());
                    }
                    if (this.width == -1 && this.f.contains(Flags.LEFT_JUSTIFY)) {
                        throw new MissingFormatWidthException(toString());
                    }
                    return;
                case 'n':
                    if (this.width != -1) {
                        throw new IllegalFormatWidthException(this.width);
                    }
                    if (this.f.valueOf() != Flags.NONE.valueOf()) {
                        throw new IllegalFormatFlagsException(this.f.toString());
                    }
                    return;
                default:
                    return;
            }
        }

        private void print(byte value, Locale l) throws IOException {
            long v = value;
            if (value < 0 && (this.c == 'o' || this.c == 'x')) {
                v += 256;
            }
            print(v, l);
        }

        private void print(short value, Locale l) throws IOException {
            long v = value;
            if (value < 0 && (this.c == 'o' || this.c == 'x')) {
                v += 65536;
            }
            print(v, l);
        }

        private void print(int value, Locale l) throws IOException {
            long v = value;
            if (value < 0 && (this.c == 'o' || this.c == 'x')) {
                v += 4294967296L;
            }
            print(v, l);
        }

        private void print(long value, Locale l) throws IOException {
            int len;
            int len2;
            StringBuilder sb = new StringBuilder();
            if (this.c == 'd') {
                boolean neg = value < 0;
                String valueStr = Long.toString(value, 10);
                leadingSign(sb, neg);
                localizedMagnitude(sb, valueStr, neg ? 1 : 0, this.f, adjustWidth(this.width, this.f, neg), l);
                trailingSign(sb, neg);
            } else if (this.c == 'o') {
                checkBadFlags(Flags.PARENTHESES, Flags.LEADING_SPACE, Flags.PLUS);
                String s = Long.toOctalString(value);
                if (this.f.contains(Flags.ALTERNATE)) {
                    len2 = s.length() + 1;
                } else {
                    len2 = s.length();
                }
                if (this.f.contains(Flags.ALTERNATE)) {
                    sb.append('0');
                }
                if (this.f.contains(Flags.ZERO_PAD)) {
                    trailingZeros(sb, this.width - len2);
                }
                sb.append(s);
            } else if (this.c == 'x') {
                checkBadFlags(Flags.PARENTHESES, Flags.LEADING_SPACE, Flags.PLUS);
                String s2 = Long.toHexString(value);
                if (this.f.contains(Flags.ALTERNATE)) {
                    len = s2.length() + 2;
                } else {
                    len = s2.length();
                }
                if (this.f.contains(Flags.ALTERNATE)) {
                    sb.append(this.f.contains(Flags.UPPERCASE) ? "0X" : "0x");
                }
                if (this.f.contains(Flags.ZERO_PAD)) {
                    trailingZeros(sb, this.width - len);
                }
                if (this.f.contains(Flags.UPPERCASE)) {
                    s2 = toUpperCaseWithLocale(s2, l);
                }
                sb.append(s2);
            }
            appendJustified(Formatter.this.a, sb);
        }

        private StringBuilder leadingSign(StringBuilder sb, boolean neg) {
            if (!neg) {
                if (this.f.contains(Flags.PLUS)) {
                    sb.append('+');
                } else if (this.f.contains(Flags.LEADING_SPACE)) {
                    sb.append(' ');
                }
            } else if (this.f.contains(Flags.PARENTHESES)) {
                sb.append('(');
            } else {
                sb.append('-');
            }
            return sb;
        }

        private StringBuilder trailingSign(StringBuilder sb, boolean neg) {
            if (neg && this.f.contains(Flags.PARENTHESES)) {
                sb.append(')');
            }
            return sb;
        }

        private void print(BigInteger value, Locale l) throws IOException {
            StringBuilder sb = new StringBuilder();
            boolean neg = value.signum() == -1;
            BigInteger v = value.abs();
            leadingSign(sb, neg);
            if (this.c == 'd') {
                localizedMagnitude(sb, v.toString(), 0, this.f, adjustWidth(this.width, this.f, neg), l);
            } else if (this.c == 'o') {
                String s = v.toString(8);
                int len = s.length() + sb.length();
                if (neg && this.f.contains(Flags.PARENTHESES)) {
                    len++;
                }
                if (this.f.contains(Flags.ALTERNATE)) {
                    len++;
                    sb.append('0');
                }
                if (this.f.contains(Flags.ZERO_PAD)) {
                    trailingZeros(sb, this.width - len);
                }
                sb.append(s);
            } else if (this.c == 'x') {
                String s2 = v.toString(16);
                int len2 = s2.length() + sb.length();
                if (neg && this.f.contains(Flags.PARENTHESES)) {
                    len2++;
                }
                if (this.f.contains(Flags.ALTERNATE)) {
                    len2 += 2;
                    sb.append(this.f.contains(Flags.UPPERCASE) ? "0X" : "0x");
                }
                if (this.f.contains(Flags.ZERO_PAD)) {
                    trailingZeros(sb, this.width - len2);
                }
                if (this.f.contains(Flags.UPPERCASE)) {
                    s2 = toUpperCaseWithLocale(s2, l);
                }
                sb.append(s2);
            }
            trailingSign(sb, value.signum() == -1);
            appendJustified(Formatter.this.a, sb);
        }

        private void print(float value, Locale l) throws IOException {
            print(value, l);
        }

        private void print(double value, Locale l) throws IOException {
            StringBuilder sb = new StringBuilder();
            boolean neg = Double.compare(value, 0.0d) == -1;
            if (!Double.isNaN(value)) {
                double v = Math.abs(value);
                leadingSign(sb, neg);
                if (!Double.isInfinite(v)) {
                    print(sb, v, l, this.f, this.c, this.precision, neg);
                } else {
                    sb.append(this.f.contains(Flags.UPPERCASE) ? "INFINITY" : "Infinity");
                }
                trailingSign(sb, neg);
            } else {
                sb.append(this.f.contains(Flags.UPPERCASE) ? "NAN" : "NaN");
            }
            appendJustified(Formatter.this.a, sb);
        }

        private void print(StringBuilder sb, double value, Locale l, Flags f, char c, int precision, boolean neg) throws IOException {
            int expRounded;
            char[] exp;
            int prec;
            int newW;
            int newW2;
            int newW3;
            String lowerCase;
            if (c == 'e') {
                int prec2 = precision == -1 ? 6 : precision;
                FormattedFloatingDecimal fd = FormattedFloatingDecimal.valueOf(value, prec2, FormattedFloatingDecimal.Form.SCIENTIFIC);
                StringBuilder mant = new StringBuilder().append(fd.getMantissa());
                addZeros(mant, prec2);
                if (f.contains(Flags.ALTERNATE) && prec2 == 0) {
                    mant.append('.');
                }
                char[] exp2 = value == 0.0d ? new char[]{'+', '0', '0'} : fd.getExponent();
                int newW4 = this.width;
                if (this.width != -1) {
                    int newW5 = adjustWidth((this.width - exp2.length) - 1, f, neg);
                    newW3 = newW5;
                } else {
                    newW3 = newW4;
                }
                localizedMagnitude(sb, mant, 0, f, newW3, l);
                Locale separatorLocale = l != null ? l : Locale.getDefault();
                DecimalFormatData formatData = DecimalFormatData.getInstance(separatorLocale);
                if (f.contains(Flags.UPPERCASE)) {
                    lowerCase = formatData.getExponentSeparator().toUpperCase(separatorLocale);
                } else {
                    lowerCase = formatData.getExponentSeparator().toLowerCase(separatorLocale);
                }
                sb.append(lowerCase);
                char sign = exp2[0];
                sb.append(sign);
                localizedMagnitudeExp(sb, exp2, 1, l);
                return;
            }
            if (c == 'f') {
                int prec3 = precision == -1 ? 6 : precision;
                StringBuilder mant2 = new StringBuilder().append(FormattedFloatingDecimal.valueOf(value, prec3, FormattedFloatingDecimal.Form.DECIMAL_FLOAT).getMantissa());
                addZeros(mant2, prec3);
                if (f.contains(Flags.ALTERNATE) && prec3 == 0) {
                    mant2.append('.');
                }
                int newW6 = this.width;
                if (this.width != -1) {
                    int newW7 = adjustWidth(this.width, f, neg);
                    newW2 = newW7;
                } else {
                    newW2 = newW6;
                }
                localizedMagnitude(sb, mant2, 0, f, newW2, l);
                return;
            }
            if (c != 'g') {
                if (c == 'a') {
                    int prec4 = precision;
                    if (precision == -1) {
                        prec4 = 0;
                    } else if (precision == 0) {
                        prec4 = 1;
                    }
                    String s = hexDouble(value, prec4);
                    StringBuilder va = new StringBuilder();
                    boolean upper = f.contains(Flags.UPPERCASE);
                    sb.append(upper ? "0X" : "0x");
                    if (f.contains(Flags.ZERO_PAD)) {
                        int leadingCharacters = 2;
                        if (f.contains(Flags.LEADING_SPACE) || f.contains(Flags.PLUS) || neg) {
                            leadingCharacters = 3;
                        }
                        trailingZeros(sb, (this.width - s.length()) - leadingCharacters);
                    }
                    int idx = s.indexOf(112);
                    if (upper) {
                        String tmp = s.substring(0, idx);
                        va.append(tmp.toUpperCase(Locale.ROOT));
                    } else {
                        va.append((CharSequence) s, 0, idx);
                    }
                    if (prec4 != 0) {
                        addZeros(va, prec4);
                    }
                    sb.append((CharSequence) va);
                    sb.append(upper ? 'P' : 'p');
                    sb.append((CharSequence) s, idx + 1, s.length());
                    return;
                }
                return;
            }
            int prec5 = precision;
            if (precision == -1) {
                prec5 = 6;
            } else if (precision == 0) {
                prec5 = 1;
            }
            StringBuilder mant3 = new StringBuilder();
            if (value == 0.0d) {
                mant3.append('0');
                exp = null;
                expRounded = 0;
            } else {
                FormattedFloatingDecimal fd2 = FormattedFloatingDecimal.valueOf(value, prec5, FormattedFloatingDecimal.Form.GENERAL);
                char[] exp3 = fd2.getExponent();
                mant3.append(fd2.getMantissa());
                expRounded = fd2.getExponentRounded();
                exp = exp3;
            }
            if (exp != null) {
                prec = prec5 - 1;
            } else {
                prec = prec5 - (expRounded + 1);
            }
            addZeros(mant3, prec);
            if (f.contains(Flags.ALTERNATE) && prec == 0) {
                mant3.append('.');
            }
            int newW8 = this.width;
            if (this.width == -1) {
                newW = newW8;
            } else if (exp != null) {
                int newW9 = adjustWidth((this.width - exp.length) - 1, f, neg);
                newW = newW9;
            } else {
                int newW10 = adjustWidth(this.width, f, neg);
                newW = newW10;
            }
            char[] exp4 = exp;
            localizedMagnitude(sb, mant3, 0, f, newW, l);
            if (exp4 != null) {
                sb.append(f.contains(Flags.UPPERCASE) ? 'E' : 'e');
                char sign2 = exp4[0];
                sb.append(sign2);
                localizedMagnitudeExp(sb, exp4, 1, l);
            }
        }

        private void addZeros(StringBuilder sb, int prec) {
            int len = sb.length();
            int i = 0;
            while (i < len && sb.charAt(i) != '.') {
                i++;
            }
            int i2 = 0;
            if (i == len) {
                i2 = 1;
            }
            int outPrec = (len - i) - (i2 ^ 1);
            if (outPrec == prec) {
                return;
            }
            if (i2 != 0) {
                sb.append('.');
            }
            trailingZeros(sb, prec - outPrec);
        }

        private String hexDouble(double d, int prec) {
            double d2;
            if (!Double.isFinite(d) || d == 0.0d || prec == 0 || prec >= 13) {
                return Double.toHexString(d).substring(2);
            }
            int exponent = Math.getExponent(d);
            boolean subnormal = exponent == -1023;
            if (subnormal) {
                double scaleUp = Math.scalb(1.0d, 54);
                d2 = d * scaleUp;
                exponent = Math.getExponent(d2);
            } else {
                d2 = d;
            }
            int precision = (prec * 4) + 1;
            int shiftDistance = 53 - precision;
            long doppel = Double.doubleToLongBits(d2);
            long newSignif = (Long.MAX_VALUE & doppel) >> shiftDistance;
            long roundingBits = (~((-1) << shiftDistance)) & doppel;
            boolean leastZero = (newSignif & 1) == 0;
            boolean round = ((1 << (shiftDistance + (-1))) & roundingBits) != 0;
            boolean sticky = shiftDistance > 1 && ((~(1 << (shiftDistance + (-1)))) & roundingBits) != 0;
            if ((leastZero && round && sticky) || (!leastZero && round)) {
                newSignif++;
            }
            long signBit = Long.MIN_VALUE & doppel;
            double result = Double.longBitsToDouble(signBit | (newSignif << shiftDistance));
            if (Double.isInfinite(result)) {
                return "1.0p1024";
            }
            String res = Double.toHexString(result).substring(2);
            if (!subnormal) {
                return res;
            }
            int idx = res.indexOf(112);
            if (idx == -1) {
                return null;
            }
            String exp = res.substring(idx + 1);
            int iexp = Integer.parseInt(exp) - 54;
            return res.substring(0, idx) + "p" + Integer.toString(iexp);
        }

        private void print(BigDecimal value, Locale l) throws IOException {
            if (this.c == 'a') {
                failConversion(this.c, value);
            }
            StringBuilder sb = new StringBuilder();
            boolean neg = value.signum() == -1;
            BigDecimal v = value.abs();
            leadingSign(sb, neg);
            print(sb, v, l, this.f, this.c, this.precision, neg);
            trailingSign(sb, neg);
            appendJustified(Formatter.this.a, sb);
        }

        private void print(StringBuilder sb, BigDecimal value, Locale l, Flags f, char c, int precision, boolean neg) throws IOException {
            int prec;
            int compPrec;
            int nzeros;
            BigDecimal value2 = value;
            if (c == 'e') {
                int prec2 = precision != -1 ? precision : 6;
                int scale = value.scale();
                int origPrec = value.precision();
                if (prec2 <= origPrec - 1) {
                    compPrec = 0;
                    nzeros = prec2 + 1;
                } else {
                    compPrec = prec2 - (origPrec - 1);
                    nzeros = origPrec;
                }
                MathContext mc = new MathContext(nzeros);
                BigDecimal v = new BigDecimal(value.unscaledValue(), scale, mc);
                BigDecimalLayout bdl = new BigDecimalLayout(v.unscaledValue(), v.scale(), BigDecimalLayoutForm.SCIENTIFIC);
                StringBuilder mant = bdl.mantissa();
                if ((origPrec == 1 || !bdl.hasDot()) && (compPrec > 0 || f.contains(Flags.ALTERNATE))) {
                    mant.append('.');
                }
                trailingZeros(mant, compPrec);
                StringBuilder exp = bdl.exponent();
                int newW = this.width;
                int newW2 = newW;
                if (this.width != -1) {
                    newW2 = adjustWidth((this.width - exp.length()) - 1, f, neg);
                }
                localizedMagnitude(sb, mant, 0, f, newW2, l);
                sb.append(f.contains(Flags.UPPERCASE) ? 'E' : 'e');
                Flags flags = f.dup().remove(Flags.GROUP);
                char sign = exp.charAt(0);
                sb.append(sign);
                sb.append((CharSequence) localizedMagnitude(null, exp, 1, flags, -1, l));
                return;
            }
            if (c != 'f') {
                if (c == 'g') {
                    if (precision == -1) {
                        prec = 6;
                    } else if (precision != 0) {
                        prec = precision;
                    } else {
                        prec = 1;
                    }
                    BigDecimal value3 = value2.round(new MathContext(prec));
                    if (value3.equals(BigDecimal.ZERO) || (value3.compareTo(BigDecimal.valueOf(1L, 4)) != -1 && value3.compareTo(BigDecimal.valueOf(1L, -prec)) == -1)) {
                        int e = (-value3.scale()) + (value3.unscaledValue().toString().length() - 1);
                        print(sb, value3, l, f, 'f', (prec - e) - 1, neg);
                    } else {
                        print(sb, value3, l, f, 'e', prec - 1, neg);
                    }
                    return;
                }
                if (c == 'a') {
                }
                return;
            }
            int prec3 = precision != -1 ? precision : 6;
            int scale2 = value.scale();
            if (scale2 > prec3) {
                int compPrec2 = value.precision();
                if (compPrec2 <= scale2) {
                    value2 = value2.setScale(prec3, RoundingMode.HALF_UP);
                } else {
                    value2 = new BigDecimal(value.unscaledValue(), scale2, new MathContext(compPrec2 - (scale2 - prec3)));
                }
            }
            BigDecimalLayout bdl2 = new BigDecimalLayout(value2.unscaledValue(), value2.scale(), BigDecimalLayoutForm.DECIMAL_FLOAT);
            StringBuilder mant2 = bdl2.mantissa();
            int nzeros2 = bdl2.scale() < prec3 ? prec3 - bdl2.scale() : 0;
            if (bdl2.scale() == 0 && (f.contains(Flags.ALTERNATE) || nzeros2 > 0)) {
                mant2.append('.');
            }
            trailingZeros(mant2, nzeros2);
            localizedMagnitude(sb, mant2, 0, f, adjustWidth(this.width, f, neg), l);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public class BigDecimalLayout {
            private boolean dot = false;
            private StringBuilder exp;
            private StringBuilder mant;
            private int scale;

            public BigDecimalLayout(BigInteger intVal, int scale, BigDecimalLayoutForm form) {
                layout(intVal, scale, form);
            }

            public boolean hasDot() {
                return this.dot;
            }

            public int scale() {
                return this.scale;
            }

            public StringBuilder mantissa() {
                return this.mant;
            }

            public StringBuilder exponent() {
                return this.exp;
            }

            private void layout(BigInteger intVal, int scale, BigDecimalLayoutForm form) {
                String coeff = intVal.toString();
                this.scale = scale;
                int len = coeff.length();
                this.mant = new StringBuilder(len + 14);
                if (scale == 0) {
                    if (len > 1) {
                        this.mant.append(coeff.charAt(0));
                        if (form == BigDecimalLayoutForm.SCIENTIFIC) {
                            this.mant.append('.');
                            this.dot = true;
                            this.mant.append((CharSequence) coeff, 1, len);
                            this.exp = new StringBuilder("+");
                            if (len < 10) {
                                this.exp.append('0').append(len - 1);
                                return;
                            } else {
                                this.exp.append(len - 1);
                                return;
                            }
                        }
                        this.mant.append((CharSequence) coeff, 1, len);
                        return;
                    }
                    this.mant.append(coeff);
                    if (form == BigDecimalLayoutForm.SCIENTIFIC) {
                        this.exp = new StringBuilder("+00");
                        return;
                    }
                    return;
                }
                if (form == BigDecimalLayoutForm.DECIMAL_FLOAT) {
                    if (scale >= len) {
                        this.mant.append("0.");
                        this.dot = true;
                        FormatSpecifier.this.trailingZeros(this.mant, scale - len);
                        this.mant.append(coeff);
                        return;
                    }
                    if (scale > 0) {
                        int pad = len - scale;
                        this.mant.append((CharSequence) coeff, 0, pad);
                        this.mant.append('.');
                        this.dot = true;
                        this.mant.append((CharSequence) coeff, pad, len);
                        return;
                    }
                    this.mant.append((CharSequence) coeff, 0, len);
                    if (intVal.signum() != 0) {
                        FormatSpecifier.this.trailingZeros(this.mant, -scale);
                    }
                    this.scale = 0;
                    return;
                }
                this.mant.append(coeff.charAt(0));
                if (len > 1) {
                    this.mant.append('.');
                    this.dot = true;
                    this.mant.append((CharSequence) coeff, 1, len);
                }
                this.exp = new StringBuilder();
                long adjusted = (-scale) + (len - 1);
                if (adjusted != 0) {
                    long abs = Math.abs(adjusted);
                    this.exp.append(adjusted < 0 ? '-' : '+');
                    if (abs < 10) {
                        this.exp.append('0');
                    }
                    this.exp.append(abs);
                    return;
                }
                this.exp.append("+00");
            }
        }

        private int adjustWidth(int width, Flags f, boolean neg) {
            if (width == -1 || !neg || !f.contains(Flags.PARENTHESES)) {
                return width;
            }
            int newW = width - 1;
            return newW;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void trailingZeros(StringBuilder sb, int nzeros) {
            for (int i = 0; i < nzeros; i++) {
                sb.append('0');
            }
        }

        private void print(Calendar t, char c, Locale l) throws IOException {
            StringBuilder sb = new StringBuilder();
            print(sb, t, c, l);
            if (this.f.contains(Flags.UPPERCASE)) {
                appendJustified(Formatter.this.a, toUpperCaseWithLocale(sb.toString(), l));
            } else {
                appendJustified(Formatter.this.a, sb);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0304, code lost:
        
            return r11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private java.lang.Appendable print(java.lang.StringBuilder r18, java.util.Calendar r19, char r20, java.util.Locale r21) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 908
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.Formatter.FormatSpecifier.print(java.lang.StringBuilder, java.util.Calendar, char, java.util.Locale):java.lang.Appendable");
        }

        private void print(TemporalAccessor t, char c, Locale l) throws IOException {
            StringBuilder sb = new StringBuilder();
            print(sb, t, c, l);
            if (this.f.contains(Flags.UPPERCASE)) {
                appendJustified(Formatter.this.a, toUpperCaseWithLocale(sb.toString(), l));
            } else {
                appendJustified(Formatter.this.a, sb);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0016. Please report as an issue. */
        private Appendable print(StringBuilder sb, TemporalAccessor t, char c, Locale l) throws IOException {
            int i;
            int size;
            Flags flags;
            if (sb == null) {
                sb = new StringBuilder();
            }
            try {
                switch (c) {
                    case 'A':
                    case 'a':
                        int i2 = (t.get(ChronoField.DAY_OF_WEEK) % 7) + 1;
                        Locale lt = (Locale) Objects.requireNonNullElse(l, Locale.US);
                        DateFormatSymbols dfs = DateFormatSymbols.getInstance(lt);
                        if (c == 'A') {
                            sb.append(dfs.getWeekdays()[i2]);
                        } else {
                            sb.append(dfs.getShortWeekdays()[i2]);
                        }
                        return sb;
                    case 'B':
                    case 'b':
                    case 'h':
                        int i3 = t.get(ChronoField.MONTH_OF_YEAR) - 1;
                        Locale lt2 = (Locale) Objects.requireNonNullElse(l, Locale.US);
                        DateFormatSymbols dfs2 = DateFormatSymbols.getInstance(lt2);
                        if (c == 'B') {
                            sb.append(dfs2.getMonths()[i3]);
                        } else {
                            sb.append(dfs2.getShortMonths()[i3]);
                        }
                        return sb;
                    case 'C':
                    case 'Y':
                    case 'y':
                        int i4 = t.get(ChronoField.YEAR_OF_ERA);
                        switch (c) {
                            case 'C':
                                i4 /= 100;
                                size = 2;
                                break;
                            case 'Y':
                                size = 4;
                                break;
                            case 'y':
                                i4 %= 100;
                                size = 2;
                                break;
                            default:
                                size = 2;
                                break;
                        }
                        Flags flags2 = Flags.ZERO_PAD;
                        sb.append((CharSequence) localizedMagnitude(null, i4, flags2, size, l));
                        return sb;
                    case 'D':
                        print(sb, t, 'm', l).append('/');
                        print(sb, t, 'd', l).append('/');
                        print(sb, t, 'y', l);
                        return sb;
                    case 'E':
                    case 'G':
                    case 'J':
                    case 'K':
                    case 'O':
                    case 'P':
                    case 'U':
                    case 'V':
                    case 'W':
                    case 'X':
                    case Types.DATE /* 91 */:
                    case Types.TIME /* 92 */:
                    case Types.TIMESTAMP /* 93 */:
                    case '^':
                    case '_':
                    case '`':
                    case 'f':
                    case 'g':
                    case 'i':
                    case 'n':
                    case 'o':
                    case 'q':
                    case 't':
                    case 'u':
                    case 'v':
                    case 'w':
                    case 'x':
                    default:
                        return sb;
                    case Types.DATALINK /* 70 */:
                        print(sb, t, 'Y', l).append('-');
                        print(sb, t, 'm', l).append('-');
                        print(sb, t, 'd', l);
                        return sb;
                    case 'H':
                        int i5 = t.get(ChronoField.HOUR_OF_DAY);
                        sb.append((CharSequence) localizedMagnitude(null, i5, Flags.ZERO_PAD, 2, l));
                        return sb;
                    case 'I':
                        int i6 = t.get(ChronoField.CLOCK_HOUR_OF_AMPM);
                        sb.append((CharSequence) localizedMagnitude(null, i6, Flags.ZERO_PAD, 2, l));
                        return sb;
                    case 'L':
                        int i7 = t.get(ChronoField.MILLI_OF_SECOND);
                        Flags flags3 = Flags.ZERO_PAD;
                        sb.append((CharSequence) localizedMagnitude(null, i7, flags3, 3, l));
                        return sb;
                    case 'M':
                        int i8 = t.get(ChronoField.MINUTE_OF_HOUR);
                        Flags flags4 = Flags.ZERO_PAD;
                        sb.append((CharSequence) localizedMagnitude(null, i8, flags4, 2, l));
                        return sb;
                    case 'N':
                        try {
                            i = t.get(ChronoField.NANO_OF_SECOND);
                        } catch (UnsupportedTemporalTypeException e) {
                            i = t.get(ChronoField.MILLI_OF_SECOND) * 1000000;
                        }
                        Flags flags5 = Flags.ZERO_PAD;
                        sb.append((CharSequence) localizedMagnitude(null, i, flags5, 9, l));
                        return sb;
                    case 'Q':
                        long i9 = (t.getLong(ChronoField.INSTANT_SECONDS) * 1000) + t.getLong(ChronoField.MILLI_OF_SECOND);
                        Flags flags6 = Flags.NONE;
                        sb.append((CharSequence) localizedMagnitude(null, i9, flags6, this.width, l));
                        return sb;
                    case 'R':
                    case 'T':
                        print(sb, t, 'H', l).append(':');
                        print(sb, t, 'M', l);
                        if (c == 'T') {
                            sb.append(':');
                            print(sb, t, 'S', l);
                        }
                        return sb;
                    case 'S':
                        int i10 = t.get(ChronoField.SECOND_OF_MINUTE);
                        Flags flags7 = Flags.ZERO_PAD;
                        sb.append((CharSequence) localizedMagnitude(null, i10, flags7, 2, l));
                        return sb;
                    case 'Z':
                        ZoneId zid = (ZoneId) t.query(TemporalQueries.zone());
                        if (zid == null) {
                            throw new IllegalFormatConversionException(c, t.getClass());
                        }
                        if (!(zid instanceof ZoneOffset) && t.isSupported(ChronoField.INSTANT_SECONDS)) {
                            Instant instant = Instant.from(t);
                            sb.append(TimeZone.getTimeZone(zid.getId()).getDisplayName(zid.getRules().isDaylightSavings(instant), 0, (Locale) Objects.requireNonNullElse(l, Locale.US)));
                        } else {
                            sb.append(zid.getId());
                        }
                        return sb;
                    case 'c':
                        print(sb, t, 'a', l).append(' ');
                        print(sb, t, 'b', l).append(' ');
                        print(sb, t, 'd', l).append(' ');
                        print(sb, t, 'T', l).append(' ');
                        print(sb, t, 'Z', l).append(' ');
                        print(sb, t, 'Y', l);
                        return sb;
                    case 'd':
                    case 'e':
                        int i11 = t.get(ChronoField.DAY_OF_MONTH);
                        if (c == 'd') {
                            flags = Flags.ZERO_PAD;
                        } else {
                            flags = Flags.NONE;
                        }
                        sb.append((CharSequence) localizedMagnitude(null, i11, flags, 2, l));
                        return sb;
                    case 'j':
                        int i12 = t.get(ChronoField.DAY_OF_YEAR);
                        Flags flags8 = Flags.ZERO_PAD;
                        sb.append((CharSequence) localizedMagnitude(null, i12, flags8, 3, l));
                        return sb;
                    case 'k':
                        int i13 = t.get(ChronoField.HOUR_OF_DAY);
                        sb.append((CharSequence) localizedMagnitude(null, i13, Flags.NONE, 2, l));
                        return sb;
                    case 'l':
                        int i14 = t.get(ChronoField.CLOCK_HOUR_OF_AMPM);
                        sb.append((CharSequence) localizedMagnitude(null, i14, Flags.NONE, 2, l));
                        return sb;
                    case 'm':
                        int i15 = t.get(ChronoField.MONTH_OF_YEAR);
                        Flags flags9 = Flags.ZERO_PAD;
                        sb.append((CharSequence) localizedMagnitude(null, i15, flags9, 2, l));
                        return sb;
                    case 'p':
                        String[] ampm = {"AM", "PM"};
                        if (l != null && l != Locale.US) {
                            ampm = DateFormatSymbols.getInstance(l).getAmPmStrings();
                        }
                        String s = ampm[t.get(ChronoField.AMPM_OF_DAY)];
                        sb.append(s.toLowerCase((Locale) Objects.requireNonNullElse(l, Locale.getDefault(Locale.Category.FORMAT))));
                        return sb;
                    case 'r':
                        print(sb, t, 'I', l).append(':');
                        print(sb, t, 'M', l).append(':');
                        print(sb, t, 'S', l).append(' ');
                        StringBuilder tsb = new StringBuilder();
                        print(tsb, t, 'p', l);
                        sb.append(toUpperCaseWithLocale(tsb.toString(), l));
                        return sb;
                    case 's':
                        long i16 = t.getLong(ChronoField.INSTANT_SECONDS);
                        Flags flags10 = Flags.NONE;
                        sb.append((CharSequence) localizedMagnitude(null, i16, flags10, this.width, l));
                        return sb;
                    case 'z':
                        int i17 = t.get(ChronoField.OFFSET_SECONDS);
                        boolean neg = i17 < 0;
                        sb.append(neg ? '-' : '+');
                        if (neg) {
                            i17 = -i17;
                        }
                        int min = i17 / 60;
                        int offset = ((min / 60) * 100) + (min % 60);
                        Flags flags11 = Flags.ZERO_PAD;
                        sb.append((CharSequence) localizedMagnitude(null, offset, flags11, 4, l));
                        return sb;
                }
            } catch (DateTimeException e2) {
                throw new IllegalFormatConversionException(c, t.getClass());
            }
        }

        private void failMismatch(Flags f, char c) {
            String fs = f.toString();
            throw new FormatFlagsConversionMismatchException(fs, c);
        }

        private void failConversion(char c, Object arg) {
            throw new IllegalFormatConversionException(c, arg.getClass());
        }

        private char getZero(Locale l) {
            if (l != null && !l.equals(Formatter.this.locale())) {
                DecimalFormatData decimalFormatData = DecimalFormatData.getInstance(LocaleData.mapInvalidAndNullLocales(l));
                return decimalFormatData.getZeroDigit();
            }
            return Formatter.this.zero();
        }

        private StringBuilder localizedMagnitude(StringBuilder sb, long value, Flags f, int width, Locale l) {
            return localizedMagnitude(sb, Long.toString(value, 10), 0, f, width, l);
        }

        private StringBuilder localizedMagnitude(StringBuilder sb, CharSequence value, int offset, Flags f, int width, Locale l) {
            StringBuilder sb2;
            CharSequence charSequence = value;
            if (sb != null) {
                sb2 = sb;
            } else {
                sb2 = new StringBuilder();
            }
            int begin = sb2.length();
            char zero = getZero(l);
            char grpSep = 0;
            int grpSize = -1;
            char decSep = 0;
            int len = value.length();
            int dot = len;
            int j = offset;
            while (true) {
                if (j >= len) {
                    break;
                }
                if (charSequence.charAt(j) != '.') {
                    j++;
                } else {
                    dot = j;
                    break;
                }
            }
            if (dot < len) {
                if (l == null || l.equals(Locale.US)) {
                    decSep = '.';
                } else {
                    DecimalFormatSymbols dfs = DecimalFormatSymbols.getInstance(l);
                    decSep = dfs.getDecimalSeparator();
                }
            }
            if (f.contains(Flags.GROUP)) {
                if (l == null || l.equals(Locale.US)) {
                    grpSep = ',';
                    grpSize = 3;
                } else {
                    DecimalFormatSymbols dfs2 = DecimalFormatSymbols.getInstance(l);
                    grpSep = dfs2.getGroupingSeparator();
                    DecimalFormat df = (DecimalFormat) NumberFormat.getIntegerInstance(l);
                    grpSize = df.getGroupingSize();
                    if (!df.isGroupingUsed() || grpSize == 0) {
                        grpSep = 0;
                    }
                }
            }
            int j2 = offset;
            while (j2 < len) {
                if (j2 == dot) {
                    sb2.append(decSep);
                    grpSep = 0;
                } else {
                    char c = charSequence.charAt(j2);
                    sb2.append((char) ((c - '0') + zero));
                    if (grpSep != 0 && j2 != dot - 1 && (dot - j2) % grpSize == 1) {
                        sb2.append(grpSep);
                    }
                }
                j2++;
                charSequence = value;
            }
            if (width != -1 && f.contains(Flags.ZERO_PAD)) {
                for (int k = sb2.length(); k < width; k++) {
                    sb2.insert(begin, zero);
                }
            }
            return sb2;
        }

        private void localizedMagnitudeExp(StringBuilder sb, char[] value, int offset, Locale l) {
            char zero = getZero(l);
            int len = value.length;
            for (int j = offset; j < len; j++) {
                char c = value[j];
                sb.append((char) ((c - '0') + zero));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Flags {
        private int flags;
        static final Flags NONE = new Flags(0);
        static final Flags LEFT_JUSTIFY = new Flags(1);
        static final Flags UPPERCASE = new Flags(2);
        static final Flags ALTERNATE = new Flags(4);
        static final Flags PLUS = new Flags(8);
        static final Flags LEADING_SPACE = new Flags(16);
        static final Flags ZERO_PAD = new Flags(32);
        static final Flags GROUP = new Flags(64);
        static final Flags PARENTHESES = new Flags(128);
        static final Flags PREVIOUS = new Flags(256);

        private Flags(int f) {
            this.flags = f;
        }

        public int valueOf() {
            return this.flags;
        }

        public boolean contains(Flags f) {
            return (this.flags & f.valueOf()) == f.valueOf();
        }

        public Flags dup() {
            return new Flags(this.flags);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Flags add(Flags f) {
            this.flags |= f.valueOf();
            return this;
        }

        public Flags remove(Flags f) {
            this.flags &= ~f.valueOf();
            return this;
        }

        public static Flags parse(String s, int start, int end) {
            Flags f = new Flags(0);
            for (int i = start; i < end; i++) {
                char c = s.charAt(i);
                Flags v = parse(c);
                if (f.contains(v)) {
                    throw new DuplicateFormatFlagsException(v.toString());
                }
                f.add(v);
            }
            return f;
        }

        private static Flags parse(char c) {
            switch (c) {
                case ' ':
                    return LEADING_SPACE;
                case '#':
                    return ALTERNATE;
                case '(':
                    return PARENTHESES;
                case '+':
                    return PLUS;
                case ',':
                    return GROUP;
                case '-':
                    return LEFT_JUSTIFY;
                case '0':
                    return ZERO_PAD;
                case '<':
                    return PREVIOUS;
                default:
                    throw new UnknownFormatFlagsException(String.valueOf(c));
            }
        }

        public static String toString(Flags f) {
            return f.toString();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (contains(LEFT_JUSTIFY)) {
                sb.append('-');
            }
            if (contains(UPPERCASE)) {
                sb.append('^');
            }
            if (contains(ALTERNATE)) {
                sb.append('#');
            }
            if (contains(PLUS)) {
                sb.append('+');
            }
            if (contains(LEADING_SPACE)) {
                sb.append(' ');
            }
            if (contains(ZERO_PAD)) {
                sb.append('0');
            }
            if (contains(GROUP)) {
                sb.append(',');
            }
            if (contains(PARENTHESES)) {
                sb.append('(');
            }
            if (contains(PREVIOUS)) {
                sb.append('<');
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Conversion {
        static final char BOOLEAN = 'b';
        static final char BOOLEAN_UPPER = 'B';
        static final char CHARACTER = 'c';
        static final char CHARACTER_UPPER = 'C';
        static final char DATE_TIME = 't';
        static final char DATE_TIME_UPPER = 'T';
        static final char DECIMAL_FLOAT = 'f';
        static final char DECIMAL_INTEGER = 'd';
        static final char GENERAL = 'g';
        static final char GENERAL_UPPER = 'G';
        static final char HASHCODE = 'h';
        static final char HASHCODE_UPPER = 'H';
        static final char HEXADECIMAL_FLOAT = 'a';
        static final char HEXADECIMAL_FLOAT_UPPER = 'A';
        static final char HEXADECIMAL_INTEGER = 'x';
        static final char HEXADECIMAL_INTEGER_UPPER = 'X';
        static final char LINE_SEPARATOR = 'n';
        static final char OCTAL_INTEGER = 'o';
        static final char PERCENT_SIGN = '%';
        static final char SCIENTIFIC = 'e';
        static final char SCIENTIFIC_UPPER = 'E';
        static final char STRING = 's';
        static final char STRING_UPPER = 'S';

        private Conversion() {
        }

        static boolean isValid(char c) {
            switch (c) {
                case '%':
                case 'A':
                case 'B':
                case 'C':
                case 'E':
                case 'G':
                case 'H':
                case 'S':
                case 'X':
                case 'a':
                case 'b':
                case 'c':
                case 'd':
                case 'e':
                case 'f':
                case 'g':
                case 'h':
                case 'n':
                case 'o':
                case 's':
                case 'x':
                    return true;
                default:
                    return false;
            }
        }

        static boolean isGeneral(char c) {
            switch (c) {
                case 'B':
                case 'H':
                case 'S':
                case 'b':
                case 'h':
                case 's':
                    return true;
                default:
                    return false;
            }
        }

        static boolean isCharacter(char c) {
            switch (c) {
                case 'C':
                case 'c':
                    return true;
                default:
                    return false;
            }
        }

        static boolean isInteger(char c) {
            switch (c) {
                case 'X':
                case 'd':
                case 'o':
                case 'x':
                    return true;
                default:
                    return false;
            }
        }

        static boolean isFloat(char c) {
            switch (c) {
                case 'A':
                case 'E':
                case 'G':
                case 'a':
                case 'e':
                case 'f':
                case 'g':
                    return true;
                default:
                    return false;
            }
        }

        static boolean isText(char c) {
            switch (c) {
                case '%':
                case 'n':
                    return true;
                default:
                    return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class DateTime {
        static final char AM_PM = 'p';
        static final char CENTURY = 'C';
        static final char DATE = 'D';
        static final char DATE_TIME = 'c';
        static final char DAY_OF_MONTH = 'e';
        static final char DAY_OF_MONTH_0 = 'd';
        static final char DAY_OF_YEAR = 'j';
        static final char HOUR = 'l';
        static final char HOUR_0 = 'I';
        static final char HOUR_OF_DAY = 'k';
        static final char HOUR_OF_DAY_0 = 'H';
        static final char ISO_STANDARD_DATE = 'F';
        static final char MILLISECOND = 'L';
        static final char MILLISECOND_SINCE_EPOCH = 'Q';
        static final char MINUTE = 'M';
        static final char MONTH = 'm';
        static final char NAME_OF_DAY = 'A';
        static final char NAME_OF_DAY_ABBREV = 'a';
        static final char NAME_OF_MONTH = 'B';
        static final char NAME_OF_MONTH_ABBREV = 'b';
        static final char NAME_OF_MONTH_ABBREV_X = 'h';
        static final char NANOSECOND = 'N';
        static final char SECOND = 'S';
        static final char SECONDS_SINCE_EPOCH = 's';
        static final char TIME = 'T';
        static final char TIME_12_HOUR = 'r';
        static final char TIME_24_HOUR = 'R';
        static final char YEAR_2 = 'y';
        static final char YEAR_4 = 'Y';
        static final char ZONE = 'Z';
        static final char ZONE_NUMERIC = 'z';

        private DateTime() {
        }

        static boolean isValid(char c) {
            switch (c) {
                case 'A':
                case 'B':
                case 'C':
                case 'D':
                case Types.DATALINK /* 70 */:
                case 'H':
                case 'I':
                case 'L':
                case 'M':
                case 'N':
                case 'Q':
                case 'R':
                case 'S':
                case 'T':
                case 'Y':
                case 'Z':
                case 'a':
                case 'b':
                case 'c':
                case 'd':
                case 'e':
                case 'h':
                case 'j':
                case 'k':
                case 'l':
                case 'm':
                case 'p':
                case 'r':
                case 's':
                case 'y':
                case 'z':
                    return true;
                case 'E':
                case 'G':
                case 'J':
                case 'K':
                case 'O':
                case 'P':
                case 'U':
                case 'V':
                case 'W':
                case 'X':
                case Types.DATE /* 91 */:
                case Types.TIME /* 92 */:
                case Types.TIMESTAMP /* 93 */:
                case '^':
                case '_':
                case '`':
                case 'f':
                case 'g':
                case 'i':
                case 'n':
                case 'o':
                case 'q':
                case 't':
                case 'u':
                case 'v':
                case 'w':
                case 'x':
                default:
                    return false;
            }
        }
    }
}
