package java.util;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.CharBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import sun.util.locale.LanguageTag;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Scanner implements Iterator<String>, Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String BOOLEAN_PATTERN = "true|false";
    private static final int BUFFER_SIZE = 1024;
    private static final String LINE_PATTERN = ".*(\r\n|[\n\r\u2028\u2029\u0085])|.+$";
    private static final String LINE_SEPARATOR_PATTERN = "\r\n|[\n\r\u2028\u2029\u0085]";
    private static volatile Pattern boolPattern;
    private static volatile Pattern linePattern;
    private static volatile Pattern separatorPattern;
    private int SIMPLE_GROUP_INDEX;
    private CharBuffer buf;
    private boolean closed;
    private Pattern decimalPattern;
    private String decimalSeparator;
    private int defaultRadix;
    private Pattern delimPattern;
    private String digits;
    private Pattern floatPattern;
    private String groupSeparator;
    private Pattern hasNextPattern;
    private int hasNextPosition;
    private String hasNextResult;
    private String infinityString;
    private Pattern integerPattern;
    private IOException lastException;
    private Locale locale;
    private boolean matchValid;
    private Matcher matcher;
    int modCount;
    private String nanString;
    private boolean needInput;
    private String negativePrefix;
    private String negativeSuffix;
    private String non0Digit;
    private PatternLRUCache patternCache;
    private int position;
    private String positivePrefix;
    private String positiveSuffix;
    private int radix;
    private int savedScannerPosition;
    private boolean skipped;
    private Readable source;
    private boolean sourceClosed;
    private Object typeCache;
    private static Pattern WHITESPACE_PATTERN = Pattern.compile("\\p{javaWhitespace}+");
    private static Pattern FIND_ANY_PATTERN = Pattern.compile("(?s).*");
    private static Pattern NON_ASCII_DIGIT = Pattern.compile("[\\p{javaDigit}&&[^0-9]]");

    private static Pattern boolPattern() {
        Pattern bp = boolPattern;
        if (bp == null) {
            Pattern bp2 = Pattern.compile(BOOLEAN_PATTERN, 2);
            boolPattern = bp2;
            return bp2;
        }
        return bp;
    }

    private String buildIntegerPatternString() {
        String radixDigits = this.digits.substring(0, this.radix);
        String digit = "((?i)[" + radixDigits + "\\p{javaDigit}])";
        String non0RadixDigits = "((?i)[" + this.digits.substring(1, this.radix) + "]|(" + this.non0Digit + "))";
        String groupedNumeral = "(" + non0RadixDigits + digit + "?" + digit + "?(" + this.groupSeparator + digit + digit + digit + ")+)";
        String numeral = "((" + digit + "++)|" + groupedNumeral + ")";
        String javaStyleInteger = "([-+]?(" + numeral + "))";
        String negativeInteger = this.negativePrefix + numeral + this.negativeSuffix;
        String positiveInteger = this.positivePrefix + numeral + this.positiveSuffix;
        return "(" + javaStyleInteger + ")|(" + positiveInteger + ")|(" + negativeInteger + ")";
    }

    private Pattern integerPattern() {
        if (this.integerPattern == null) {
            this.integerPattern = this.patternCache.forName(buildIntegerPatternString());
        }
        return this.integerPattern;
    }

    private static Pattern separatorPattern() {
        Pattern sp = separatorPattern;
        if (sp == null) {
            Pattern sp2 = Pattern.compile(LINE_SEPARATOR_PATTERN);
            separatorPattern = sp2;
            return sp2;
        }
        return sp;
    }

    private static Pattern linePattern() {
        Pattern lp = linePattern;
        if (lp == null) {
            Pattern lp2 = Pattern.compile(LINE_PATTERN);
            linePattern = lp2;
            return lp2;
        }
        return lp;
    }

    private void buildFloatAndDecimalPattern() {
        String exponent = "([eE][+-]?(([0-9\\p{javaDigit}]))+)?";
        String groupedNumeral = "(" + this.non0Digit + "(([0-9\\p{javaDigit}]))?(([0-9\\p{javaDigit}]))?(" + this.groupSeparator + "(([0-9\\p{javaDigit}]))(([0-9\\p{javaDigit}]))(([0-9\\p{javaDigit}])))+)";
        String numeral = "(((([0-9\\p{javaDigit}]))++)|" + groupedNumeral + ")";
        String decimalNumeral = "(" + numeral + "|" + numeral + this.decimalSeparator + "(([0-9\\p{javaDigit}]))*+|" + this.decimalSeparator + "(([0-9\\p{javaDigit}]))++)";
        String nonNumber = "(NaN|" + this.nanString + "|Infinity|" + this.infinityString + ")";
        String positiveFloat = "(" + this.positivePrefix + decimalNumeral + this.positiveSuffix + exponent + ")";
        String negativeFloat = "(" + this.negativePrefix + decimalNumeral + this.negativeSuffix + exponent + ")";
        String decimal = "(([-+]?" + decimalNumeral + exponent + ")|" + positiveFloat + "|" + negativeFloat + ")";
        String positiveNonNumber = "(" + this.positivePrefix + nonNumber + this.positiveSuffix + ")";
        String negativeNonNumber = "(" + this.negativePrefix + nonNumber + this.negativeSuffix + ")";
        String signedNonNumber = "(([-+]?" + nonNumber + ")|" + positiveNonNumber + "|" + negativeNonNumber + ")";
        this.floatPattern = Pattern.compile(decimal + "|[-+]?0[xX][0-9a-fA-F]*\\.[0-9a-fA-F]+([pP][-+]?[0-9]+)?|" + signedNonNumber);
        this.decimalPattern = Pattern.compile(decimal);
    }

    private Pattern floatPattern() {
        if (this.floatPattern == null) {
            buildFloatAndDecimalPattern();
        }
        return this.floatPattern;
    }

    private Pattern decimalPattern() {
        if (this.decimalPattern == null) {
            buildFloatAndDecimalPattern();
        }
        return this.decimalPattern;
    }

    private Scanner(Readable source, Pattern pattern) {
        this.sourceClosed = $assertionsDisabled;
        this.needInput = $assertionsDisabled;
        this.skipped = $assertionsDisabled;
        this.savedScannerPosition = -1;
        this.typeCache = null;
        this.matchValid = $assertionsDisabled;
        this.closed = $assertionsDisabled;
        this.radix = 10;
        this.defaultRadix = 10;
        this.locale = null;
        this.patternCache = new PatternLRUCache(7);
        this.groupSeparator = "\\,";
        this.decimalSeparator = "\\.";
        this.nanString = "NaN";
        this.infinityString = "Infinity";
        this.positivePrefix = String.EMPTY;
        this.negativePrefix = "\\-";
        this.positiveSuffix = String.EMPTY;
        this.negativeSuffix = String.EMPTY;
        this.digits = "0123456789abcdefghijklmnopqrstuvwxyz";
        this.non0Digit = "[\\p{javaDigit}&&[^0]]";
        this.SIMPLE_GROUP_INDEX = 5;
        this.source = source;
        this.delimPattern = pattern;
        this.buf = CharBuffer.allocate(1024);
        this.buf.limit(0);
        this.matcher = this.delimPattern.matcher(this.buf);
        this.matcher.useTransparentBounds(true);
        this.matcher.useAnchoringBounds($assertionsDisabled);
        useLocale(Locale.getDefault(Locale.Category.FORMAT));
    }

    public Scanner(Readable source) {
        this((Readable) Objects.requireNonNull(source, "source"), WHITESPACE_PATTERN);
    }

    public Scanner(InputStream source) {
        this(new InputStreamReader(source), WHITESPACE_PATTERN);
    }

    public Scanner(InputStream source, String charsetName) {
        this(source, toCharset(charsetName));
    }

    public Scanner(InputStream source, Charset charset) {
        this(makeReadable((InputStream) Objects.requireNonNull(source, "source"), charset), WHITESPACE_PATTERN);
    }

    private static Charset toCharset(String csn) {
        Objects.requireNonNull(csn, "charsetName");
        try {
            return Charset.forName(csn);
        } catch (IllegalCharsetNameException | UnsupportedCharsetException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static Readable makeReadable(Path source, Charset charset) throws IOException {
        Objects.requireNonNull(charset, "charset");
        return makeReadable(Files.newInputStream(source, new OpenOption[0]), charset);
    }

    private static Readable makeReadable(InputStream source, Charset charset) {
        Objects.requireNonNull(charset, "charset");
        return new InputStreamReader(source, charset);
    }

    public Scanner(File source) throws FileNotFoundException {
        this(new FileInputStream(source).getChannel());
    }

    public Scanner(File source, String charsetName) throws FileNotFoundException {
        this((File) Objects.requireNonNull(source), toDecoder(charsetName));
    }

    public Scanner(File source, Charset charset) throws IOException {
        this((File) Objects.requireNonNull(source), charset.newDecoder());
    }

    private Scanner(File source, CharsetDecoder dec) throws FileNotFoundException {
        this(makeReadable(new FileInputStream(source).getChannel(), dec));
    }

    private static CharsetDecoder toDecoder(String charsetName) {
        if (charsetName == null) {
            throw new IllegalArgumentException("charsetName == null");
        }
        try {
            return Charset.forName(charsetName).newDecoder();
        } catch (IllegalCharsetNameException | UnsupportedCharsetException e) {
            throw new IllegalArgumentException(charsetName);
        }
    }

    private static Readable makeReadable(ReadableByteChannel source, CharsetDecoder dec) {
        return Channels.newReader(source, dec, -1);
    }

    private static Readable makeReadable(ReadableByteChannel source, Charset charset) {
        Objects.requireNonNull(charset, "charset");
        return Channels.newReader(source, charset);
    }

    public Scanner(Path source) throws IOException {
        this(Files.newInputStream(source, new OpenOption[0]));
    }

    public Scanner(Path source, String charsetName) throws IOException {
        this((Path) Objects.requireNonNull(source), toCharset(charsetName));
    }

    public Scanner(Path source, Charset charset) throws IOException {
        this(makeReadable(source, charset));
    }

    public Scanner(String source) {
        this(new StringReader(source), WHITESPACE_PATTERN);
    }

    public Scanner(ReadableByteChannel source) {
        this(makeReadable((ReadableByteChannel) Objects.requireNonNull(source, "source")), WHITESPACE_PATTERN);
    }

    private static Readable makeReadable(ReadableByteChannel source) {
        return makeReadable(source, Charset.defaultCharset().newDecoder());
    }

    public Scanner(ReadableByteChannel source, String charsetName) {
        this(makeReadable((ReadableByteChannel) Objects.requireNonNull(source, "source"), toDecoder(charsetName)), WHITESPACE_PATTERN);
    }

    public Scanner(ReadableByteChannel source, Charset charset) {
        this(makeReadable((ReadableByteChannel) Objects.requireNonNull(source, "source"), charset), WHITESPACE_PATTERN);
    }

    private void saveState() {
        this.savedScannerPosition = this.position;
    }

    private void revertState() {
        this.position = this.savedScannerPosition;
        this.savedScannerPosition = -1;
        this.skipped = $assertionsDisabled;
    }

    private boolean revertState(boolean b) {
        this.position = this.savedScannerPosition;
        this.savedScannerPosition = -1;
        this.skipped = $assertionsDisabled;
        return b;
    }

    private void cacheResult() {
        this.hasNextResult = this.matcher.group();
        this.hasNextPosition = this.matcher.end();
        this.hasNextPattern = this.matcher.pattern();
    }

    private void cacheResult(String result) {
        this.hasNextResult = result;
        this.hasNextPosition = this.matcher.end();
        this.hasNextPattern = this.matcher.pattern();
    }

    private void clearCaches() {
        this.hasNextPattern = null;
        this.typeCache = null;
    }

    private String getCachedResult() {
        this.position = this.hasNextPosition;
        this.hasNextPattern = null;
        this.typeCache = null;
        return this.hasNextResult;
    }

    private void useTypeCache() {
        if (this.closed) {
            throw new IllegalStateException("Scanner closed");
        }
        this.position = this.hasNextPosition;
        this.hasNextPattern = null;
        this.typeCache = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readInput() {
        int n;
        if (this.buf.limit() == this.buf.capacity()) {
            makeSpace();
        }
        int p = this.buf.position();
        this.buf.position(this.buf.limit());
        this.buf.limit(this.buf.capacity());
        try {
            n = this.source.read(this.buf);
        } catch (IOException ioe) {
            this.lastException = ioe;
            n = -1;
        }
        if (n == -1) {
            this.sourceClosed = true;
            this.needInput = $assertionsDisabled;
        }
        if (n > 0) {
            this.needInput = $assertionsDisabled;
        }
        this.buf.limit(this.buf.position());
        this.buf.position(p);
        this.matcher.reset(this.buf);
    }

    private boolean makeSpace() {
        clearCaches();
        int offset = this.savedScannerPosition == -1 ? this.position : this.savedScannerPosition;
        this.buf.position(offset);
        if (offset > 0) {
            this.buf.compact();
            translateSavedIndexes(offset);
            this.position -= offset;
            this.buf.flip();
            return true;
        }
        int newSize = this.buf.capacity() * 2;
        CharBuffer newBuf = CharBuffer.allocate(newSize);
        newBuf.put(this.buf);
        newBuf.flip();
        translateSavedIndexes(offset);
        this.position -= offset;
        this.buf = newBuf;
        this.matcher.reset(this.buf);
        return true;
    }

    private void translateSavedIndexes(int offset) {
        if (this.savedScannerPosition != -1) {
            this.savedScannerPosition -= offset;
        }
    }

    private void throwFor() {
        this.skipped = $assertionsDisabled;
        if (this.sourceClosed && this.position == this.buf.limit()) {
            throw new NoSuchElementException();
        }
        throw new InputMismatchException();
    }

    private boolean hasTokenInBuffer() {
        this.matchValid = $assertionsDisabled;
        this.matcher.usePattern(this.delimPattern);
        this.matcher.region(this.position, this.buf.limit());
        if (this.matcher.lookingAt()) {
            if (this.matcher.hitEnd() && !this.sourceClosed) {
                this.needInput = true;
                return $assertionsDisabled;
            }
            this.position = this.matcher.end();
        }
        if (this.position == this.buf.limit()) {
            return $assertionsDisabled;
        }
        return true;
    }

    private String getCompleteTokenInBuffer(Pattern pattern) {
        this.matchValid = $assertionsDisabled;
        this.matcher.usePattern(this.delimPattern);
        if (!this.skipped) {
            this.matcher.region(this.position, this.buf.limit());
            if (this.matcher.lookingAt()) {
                if (this.matcher.hitEnd() && !this.sourceClosed) {
                    this.needInput = true;
                    return null;
                }
                this.skipped = true;
                this.position = this.matcher.end();
            }
        }
        if (this.position == this.buf.limit()) {
            if (this.sourceClosed) {
                return null;
            }
            this.needInput = true;
            return null;
        }
        this.matcher.region(this.position, this.buf.limit());
        boolean foundNextDelim = this.matcher.find();
        if (foundNextDelim && this.matcher.end() == this.position) {
            foundNextDelim = this.matcher.find();
        }
        if (foundNextDelim) {
            if (this.matcher.requireEnd() && !this.sourceClosed) {
                this.needInput = true;
                return null;
            }
            int tokenEnd = this.matcher.start();
            if (pattern == null) {
                pattern = FIND_ANY_PATTERN;
            }
            this.matcher.usePattern(pattern);
            this.matcher.region(this.position, tokenEnd);
            if (!this.matcher.matches()) {
                return null;
            }
            String s = this.matcher.group();
            this.position = this.matcher.end();
            return s;
        }
        if (this.sourceClosed) {
            if (pattern == null) {
                pattern = FIND_ANY_PATTERN;
            }
            this.matcher.usePattern(pattern);
            this.matcher.region(this.position, this.buf.limit());
            if (!this.matcher.matches()) {
                return null;
            }
            String s2 = this.matcher.group();
            this.position = this.matcher.end();
            return s2;
        }
        this.needInput = true;
        return null;
    }

    private boolean findPatternInBuffer(Pattern pattern, int horizon) {
        this.matchValid = $assertionsDisabled;
        this.matcher.usePattern(pattern);
        int bufferLimit = this.buf.limit();
        int horizonLimit = -1;
        int searchLimit = bufferLimit;
        if (horizon > 0 && (horizonLimit = this.position + horizon) < bufferLimit) {
            searchLimit = horizonLimit;
        }
        this.matcher.region(this.position, searchLimit);
        if (this.matcher.find()) {
            if (this.matcher.hitEnd() && !this.sourceClosed) {
                if (searchLimit != horizonLimit) {
                    this.needInput = true;
                    return $assertionsDisabled;
                }
                if (searchLimit == horizonLimit && this.matcher.requireEnd()) {
                    this.needInput = true;
                    return $assertionsDisabled;
                }
            }
            this.position = this.matcher.end();
            return true;
        }
        if (this.sourceClosed) {
            return $assertionsDisabled;
        }
        if (horizon == 0 || searchLimit != horizonLimit) {
            this.needInput = true;
        }
        return $assertionsDisabled;
    }

    private boolean matchPatternInBuffer(Pattern pattern) {
        this.matchValid = $assertionsDisabled;
        this.matcher.usePattern(pattern);
        this.matcher.region(this.position, this.buf.limit());
        if (this.matcher.lookingAt()) {
            if (this.matcher.hitEnd() && !this.sourceClosed) {
                this.needInput = true;
                return $assertionsDisabled;
            }
            this.position = this.matcher.end();
            return true;
        }
        if (this.sourceClosed) {
            return $assertionsDisabled;
        }
        this.needInput = true;
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureOpen() {
        if (this.closed) {
            throw new IllegalStateException("Scanner closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        if (this.source instanceof Closeable) {
            try {
                ((Closeable) this.source).close();
            } catch (IOException ioe) {
                this.lastException = ioe;
            }
        }
        this.sourceClosed = true;
        this.source = null;
        this.closed = true;
    }

    public IOException ioException() {
        return this.lastException;
    }

    public Pattern delimiter() {
        return this.delimPattern;
    }

    public Scanner useDelimiter(Pattern pattern) {
        this.modCount++;
        this.delimPattern = pattern;
        return this;
    }

    public Scanner useDelimiter(String pattern) {
        this.modCount++;
        this.delimPattern = this.patternCache.forName(pattern);
        return this;
    }

    public Locale locale() {
        return this.locale;
    }

    public Scanner useLocale(Locale locale) {
        if (locale.equals(this.locale)) {
            return this;
        }
        this.modCount++;
        this.locale = locale;
        NumberFormat nf = NumberFormat.getNumberInstance(locale);
        DecimalFormatSymbols dfs = DecimalFormatSymbols.getInstance(locale);
        DecimalFormat df = (DecimalFormat) nf;
        this.groupSeparator = "\\x{" + Integer.toHexString(dfs.getGroupingSeparator()) + "}";
        this.decimalSeparator = "\\x{" + Integer.toHexString(dfs.getDecimalSeparator()) + "}";
        this.nanString = Pattern.quote(dfs.getNaN());
        this.infinityString = Pattern.quote(dfs.getInfinity());
        this.positivePrefix = df.getPositivePrefix();
        if (!this.positivePrefix.isEmpty()) {
            this.positivePrefix = Pattern.quote(this.positivePrefix);
        }
        this.negativePrefix = df.getNegativePrefix();
        if (!this.negativePrefix.isEmpty()) {
            this.negativePrefix = Pattern.quote(this.negativePrefix);
        }
        this.positiveSuffix = df.getPositiveSuffix();
        if (!this.positiveSuffix.isEmpty()) {
            this.positiveSuffix = Pattern.quote(this.positiveSuffix);
        }
        this.negativeSuffix = df.getNegativeSuffix();
        if (!this.negativeSuffix.isEmpty()) {
            this.negativeSuffix = Pattern.quote(this.negativeSuffix);
        }
        this.integerPattern = null;
        this.floatPattern = null;
        return this;
    }

    public int radix() {
        return this.defaultRadix;
    }

    public Scanner useRadix(int radix) {
        if (radix < 2 || radix > 36) {
            throw new IllegalArgumentException("radix:" + radix);
        }
        if (this.defaultRadix == radix) {
            return this;
        }
        this.modCount++;
        this.defaultRadix = radix;
        this.integerPattern = null;
        return this;
    }

    private void setRadix(int radix) {
        if (radix < 2 || radix > 36) {
            throw new IllegalArgumentException("radix:" + radix);
        }
        if (this.radix != radix) {
            this.integerPattern = null;
            this.radix = radix;
        }
    }

    public MatchResult match() {
        if (!this.matchValid) {
            throw new IllegalStateException("No match result available");
        }
        return this.matcher.toMatchResult();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("java.util.Scanner");
        sb.append("[delimiters=" + ((Object) this.delimPattern) + "]");
        sb.append("[position=" + this.position + "]");
        sb.append("[match valid=" + this.matchValid + "]");
        sb.append("[need input=" + this.needInput + "]");
        sb.append("[source closed=" + this.sourceClosed + "]");
        sb.append("[skipped=" + this.skipped + "]");
        sb.append("[group separator=" + this.groupSeparator + "]");
        sb.append("[decimal separator=" + this.decimalSeparator + "]");
        sb.append("[positive prefix=" + this.positivePrefix + "]");
        sb.append("[negative prefix=" + this.negativePrefix + "]");
        sb.append("[positive suffix=" + this.positiveSuffix + "]");
        sb.append("[negative suffix=" + this.negativeSuffix + "]");
        sb.append("[NaN string=" + this.nanString + "]");
        sb.append("[infinity string=" + this.infinityString + "]");
        return sb.toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ensureOpen();
        saveState();
        this.modCount++;
        while (!this.sourceClosed) {
            if (hasTokenInBuffer()) {
                return revertState(true);
            }
            readInput();
        }
        boolean result = hasTokenInBuffer();
        return revertState(result);
    }

    @Override // java.util.Iterator
    public String next() {
        ensureOpen();
        clearCaches();
        this.modCount++;
        while (true) {
            String token = getCompleteTokenInBuffer(null);
            if (token != null) {
                this.matchValid = true;
                this.skipped = $assertionsDisabled;
                return token;
            }
            if (this.needInput) {
                readInput();
            } else {
                throwFor();
            }
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    public boolean hasNext(String pattern) {
        return hasNext(this.patternCache.forName(pattern));
    }

    public String next(String pattern) {
        return next(this.patternCache.forName(pattern));
    }

    public boolean hasNext(Pattern pattern) {
        ensureOpen();
        if (pattern == null) {
            throw new NullPointerException();
        }
        this.hasNextPattern = null;
        saveState();
        this.modCount++;
        while (getCompleteTokenInBuffer(pattern) == null) {
            if (this.needInput) {
                readInput();
            } else {
                return revertState($assertionsDisabled);
            }
        }
        this.matchValid = true;
        cacheResult();
        return revertState(true);
    }

    public String next(Pattern pattern) {
        ensureOpen();
        if (pattern == null) {
            throw new NullPointerException();
        }
        this.modCount++;
        if (this.hasNextPattern == pattern) {
            return getCachedResult();
        }
        clearCaches();
        while (true) {
            String token = getCompleteTokenInBuffer(pattern);
            if (token != null) {
                this.matchValid = true;
                this.skipped = $assertionsDisabled;
                return token;
            }
            if (this.needInput) {
                readInput();
            } else {
                throwFor();
            }
        }
    }

    public boolean hasNextLine() {
        saveState();
        this.modCount++;
        String result = findWithinHorizon(linePattern(), 0);
        if (result != null) {
            MatchResult mr = match();
            String lineSep = mr.group(1);
            if (lineSep != null) {
                result = result.substring(0, result.length() - lineSep.length());
                cacheResult(result);
            } else {
                cacheResult();
            }
        }
        revertState();
        if (result != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    public String nextLine() {
        this.modCount++;
        if (this.hasNextPattern == linePattern()) {
            return getCachedResult();
        }
        clearCaches();
        String result = findWithinHorizon(linePattern, 0);
        if (result == null) {
            throw new NoSuchElementException("No line found");
        }
        MatchResult mr = match();
        String lineSep = mr.group(1);
        if (lineSep != null) {
            result = result.substring(0, result.length() - lineSep.length());
        }
        if (result == null) {
            throw new NoSuchElementException();
        }
        return result;
    }

    public String findInLine(String pattern) {
        return findInLine(this.patternCache.forName(pattern));
    }

    public String findInLine(Pattern pattern) {
        int endPosition;
        ensureOpen();
        if (pattern == null) {
            throw new NullPointerException();
        }
        clearCaches();
        this.modCount++;
        saveState();
        while (true) {
            if (findPatternInBuffer(separatorPattern(), 0)) {
                endPosition = this.matcher.start();
                break;
            }
            if (this.needInput) {
                readInput();
            } else {
                endPosition = this.buf.limit();
                break;
            }
        }
        revertState();
        int horizonForLine = endPosition - this.position;
        if (horizonForLine == 0) {
            return null;
        }
        return findWithinHorizon(pattern, horizonForLine);
    }

    public String findWithinHorizon(String pattern, int horizon) {
        return findWithinHorizon(this.patternCache.forName(pattern), horizon);
    }

    public String findWithinHorizon(Pattern pattern, int horizon) {
        ensureOpen();
        if (pattern == null) {
            throw new NullPointerException();
        }
        if (horizon < 0) {
            throw new IllegalArgumentException("horizon < 0");
        }
        clearCaches();
        this.modCount++;
        while (!findPatternInBuffer(pattern, horizon)) {
            if (this.needInput) {
                readInput();
            } else {
                return null;
            }
        }
        this.matchValid = true;
        return this.matcher.group();
    }

    public Scanner skip(Pattern pattern) {
        ensureOpen();
        if (pattern == null) {
            throw new NullPointerException();
        }
        clearCaches();
        this.modCount++;
        while (!matchPatternInBuffer(pattern)) {
            if (this.needInput) {
                readInput();
            } else {
                throw new NoSuchElementException();
            }
        }
        this.matchValid = true;
        this.position = this.matcher.end();
        return this;
    }

    public Scanner skip(String pattern) {
        return skip(this.patternCache.forName(pattern));
    }

    public boolean hasNextBoolean() {
        return hasNext(boolPattern());
    }

    public boolean nextBoolean() {
        clearCaches();
        return Boolean.parseBoolean(next(boolPattern()));
    }

    public boolean hasNextByte() {
        return hasNextByte(this.defaultRadix);
    }

    public boolean hasNextByte(int radix) {
        String s;
        setRadix(radix);
        boolean result = hasNext(integerPattern());
        if (result) {
            try {
                if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                    s = processIntegerToken(this.hasNextResult);
                } else {
                    s = this.hasNextResult;
                }
                this.typeCache = Byte.valueOf(Byte.parseByte(s, radix));
                return result;
            } catch (NumberFormatException e) {
                return $assertionsDisabled;
            }
        }
        return result;
    }

    public byte nextByte() {
        return nextByte(this.defaultRadix);
    }

    public byte nextByte(int radix) {
        if (this.typeCache != null && (this.typeCache instanceof Byte) && this.radix == radix) {
            byte val = ((Byte) this.typeCache).byteValue();
            useTypeCache();
            return val;
        }
        setRadix(radix);
        clearCaches();
        try {
            String s = next(integerPattern());
            if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                s = processIntegerToken(s);
            }
            return Byte.parseByte(s, radix);
        } catch (NumberFormatException nfe) {
            this.position = this.matcher.start();
            throw new InputMismatchException(nfe.getMessage());
        }
    }

    public boolean hasNextShort() {
        return hasNextShort(this.defaultRadix);
    }

    public boolean hasNextShort(int radix) {
        String s;
        setRadix(radix);
        boolean result = hasNext(integerPattern());
        if (result) {
            try {
                if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                    s = processIntegerToken(this.hasNextResult);
                } else {
                    s = this.hasNextResult;
                }
                this.typeCache = Short.valueOf(Short.parseShort(s, radix));
                return result;
            } catch (NumberFormatException e) {
                return $assertionsDisabled;
            }
        }
        return result;
    }

    public short nextShort() {
        return nextShort(this.defaultRadix);
    }

    public short nextShort(int radix) {
        if (this.typeCache != null && (this.typeCache instanceof Short) && this.radix == radix) {
            short val = ((Short) this.typeCache).shortValue();
            useTypeCache();
            return val;
        }
        setRadix(radix);
        clearCaches();
        try {
            String s = next(integerPattern());
            if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                s = processIntegerToken(s);
            }
            return Short.parseShort(s, radix);
        } catch (NumberFormatException nfe) {
            this.position = this.matcher.start();
            throw new InputMismatchException(nfe.getMessage());
        }
    }

    public boolean hasNextInt() {
        return hasNextInt(this.defaultRadix);
    }

    public boolean hasNextInt(int radix) {
        String s;
        setRadix(radix);
        boolean result = hasNext(integerPattern());
        if (result) {
            try {
                if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                    s = processIntegerToken(this.hasNextResult);
                } else {
                    s = this.hasNextResult;
                }
                this.typeCache = Integer.valueOf(Integer.parseInt(s, radix));
                return result;
            } catch (NumberFormatException e) {
                return $assertionsDisabled;
            }
        }
        return result;
    }

    private String processIntegerToken(String token) {
        String result = token.replaceAll(String.EMPTY + this.groupSeparator, String.EMPTY);
        boolean isNegative = $assertionsDisabled;
        int preLen = this.negativePrefix.length();
        if (preLen > 0 && result.startsWith(this.negativePrefix)) {
            isNegative = true;
            result = result.substring(preLen);
        }
        int sufLen = this.negativeSuffix.length();
        if (sufLen > 0 && result.endsWith(this.negativeSuffix)) {
            isNegative = true;
            result = result.substring(result.length() - sufLen, result.length());
        }
        if (isNegative) {
            return LanguageTag.SEP + result;
        }
        return result;
    }

    public int nextInt() {
        return nextInt(this.defaultRadix);
    }

    public int nextInt(int radix) {
        if (this.typeCache != null && (this.typeCache instanceof Integer) && this.radix == radix) {
            int val = ((Integer) this.typeCache).intValue();
            useTypeCache();
            return val;
        }
        setRadix(radix);
        clearCaches();
        try {
            String s = next(integerPattern());
            if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                s = processIntegerToken(s);
            }
            return Integer.parseInt(s, radix);
        } catch (NumberFormatException nfe) {
            this.position = this.matcher.start();
            throw new InputMismatchException(nfe.getMessage());
        }
    }

    public boolean hasNextLong() {
        return hasNextLong(this.defaultRadix);
    }

    public boolean hasNextLong(int radix) {
        String s;
        setRadix(radix);
        boolean result = hasNext(integerPattern());
        if (result) {
            try {
                if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                    s = processIntegerToken(this.hasNextResult);
                } else {
                    s = this.hasNextResult;
                }
                this.typeCache = Long.valueOf(Long.parseLong(s, radix));
                return result;
            } catch (NumberFormatException e) {
                return $assertionsDisabled;
            }
        }
        return result;
    }

    public long nextLong() {
        return nextLong(this.defaultRadix);
    }

    public long nextLong(int radix) {
        if (this.typeCache != null && (this.typeCache instanceof Long) && this.radix == radix) {
            long val = ((Long) this.typeCache).longValue();
            useTypeCache();
            return val;
        }
        setRadix(radix);
        clearCaches();
        try {
            String s = next(integerPattern());
            if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                s = processIntegerToken(s);
            }
            return Long.parseLong(s, radix);
        } catch (NumberFormatException nfe) {
            this.position = this.matcher.start();
            throw new InputMismatchException(nfe.getMessage());
        }
    }

    private String processFloatToken(String token) {
        String result = token.replaceAll(this.groupSeparator, String.EMPTY);
        if (!this.decimalSeparator.equals("\\.")) {
            result = result.replaceAll(this.decimalSeparator, ".");
        }
        boolean isNegative = $assertionsDisabled;
        int preLen = this.negativePrefix.length();
        if (preLen > 0 && result.startsWith(this.negativePrefix)) {
            isNegative = true;
            result = result.substring(preLen);
        }
        int sufLen = this.negativeSuffix.length();
        if (sufLen > 0 && result.endsWith(this.negativeSuffix)) {
            isNegative = true;
            result = result.substring(result.length() - sufLen, result.length());
        }
        if (result.equals(this.nanString)) {
            result = "NaN";
        }
        if (result.equals(this.infinityString)) {
            result = "Infinity";
        }
        if (result.equals("∞")) {
            result = "Infinity";
        }
        if (isNegative) {
            result = LanguageTag.SEP + result;
        }
        Matcher m = NON_ASCII_DIGIT.matcher(result);
        if (m.find()) {
            StringBuilder inASCII = new StringBuilder();
            for (int i = 0; i < result.length(); i++) {
                char nextChar = result.charAt(i);
                if (Character.isDigit(nextChar)) {
                    int d = Character.digit(nextChar, 10);
                    if (d != -1) {
                        inASCII.append(d);
                    } else {
                        inASCII.append(nextChar);
                    }
                } else {
                    inASCII.append(nextChar);
                }
            }
            return inASCII.toString();
        }
        return result;
    }

    public boolean hasNextFloat() {
        setRadix(10);
        boolean result = hasNext(floatPattern());
        if (result) {
            try {
                String s = processFloatToken(this.hasNextResult);
                this.typeCache = Float.valueOf(Float.parseFloat(s));
                return result;
            } catch (NumberFormatException e) {
                return $assertionsDisabled;
            }
        }
        return result;
    }

    public float nextFloat() {
        if (this.typeCache != null && (this.typeCache instanceof Float)) {
            float val = ((Float) this.typeCache).floatValue();
            useTypeCache();
            return val;
        }
        setRadix(10);
        clearCaches();
        try {
            return Float.parseFloat(processFloatToken(next(floatPattern())));
        } catch (NumberFormatException nfe) {
            this.position = this.matcher.start();
            throw new InputMismatchException(nfe.getMessage());
        }
    }

    public boolean hasNextDouble() {
        setRadix(10);
        boolean result = hasNext(floatPattern());
        if (result) {
            try {
                String s = processFloatToken(this.hasNextResult);
                this.typeCache = Double.valueOf(Double.parseDouble(s));
                return result;
            } catch (NumberFormatException e) {
                return $assertionsDisabled;
            }
        }
        return result;
    }

    public double nextDouble() {
        if (this.typeCache != null && (this.typeCache instanceof Double)) {
            double val = ((Double) this.typeCache).doubleValue();
            useTypeCache();
            return val;
        }
        setRadix(10);
        clearCaches();
        try {
            return Double.parseDouble(processFloatToken(next(floatPattern())));
        } catch (NumberFormatException nfe) {
            this.position = this.matcher.start();
            throw new InputMismatchException(nfe.getMessage());
        }
    }

    public boolean hasNextBigInteger() {
        return hasNextBigInteger(this.defaultRadix);
    }

    public boolean hasNextBigInteger(int radix) {
        String s;
        setRadix(radix);
        boolean result = hasNext(integerPattern());
        if (result) {
            try {
                if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                    s = processIntegerToken(this.hasNextResult);
                } else {
                    s = this.hasNextResult;
                }
                this.typeCache = new BigInteger(s, radix);
                return result;
            } catch (NumberFormatException e) {
                return $assertionsDisabled;
            }
        }
        return result;
    }

    public BigInteger nextBigInteger() {
        return nextBigInteger(this.defaultRadix);
    }

    public BigInteger nextBigInteger(int radix) {
        if (this.typeCache != null) {
            Object obj = this.typeCache;
            if (obj instanceof BigInteger) {
                BigInteger val = (BigInteger) obj;
                if (this.radix == radix) {
                    useTypeCache();
                    return val;
                }
            }
        }
        setRadix(radix);
        clearCaches();
        try {
            String s = next(integerPattern());
            if (this.matcher.group(this.SIMPLE_GROUP_INDEX) == null) {
                s = processIntegerToken(s);
            }
            return new BigInteger(s, radix);
        } catch (NumberFormatException nfe) {
            this.position = this.matcher.start();
            throw new InputMismatchException(nfe.getMessage());
        }
    }

    public boolean hasNextBigDecimal() {
        setRadix(10);
        boolean result = hasNext(decimalPattern());
        if (result) {
            try {
                String s = processFloatToken(this.hasNextResult);
                this.typeCache = new BigDecimal(s);
                return result;
            } catch (NumberFormatException e) {
                return $assertionsDisabled;
            }
        }
        return result;
    }

    public BigDecimal nextBigDecimal() {
        if (this.typeCache != null) {
            Object obj = this.typeCache;
            if (obj instanceof BigDecimal) {
                BigDecimal val = (BigDecimal) obj;
                useTypeCache();
                return val;
            }
        }
        setRadix(10);
        clearCaches();
        try {
            String s = processFloatToken(next(decimalPattern()));
            return new BigDecimal(s);
        } catch (NumberFormatException nfe) {
            this.position = this.matcher.start();
            throw new InputMismatchException(nfe.getMessage());
        }
    }

    public Scanner reset() {
        this.delimPattern = WHITESPACE_PATTERN;
        useLocale(Locale.getDefault(Locale.Category.FORMAT));
        useRadix(10);
        clearCaches();
        this.modCount++;
        return this;
    }

    public Stream<String> tokens() {
        ensureOpen();
        Stream<String> stream = StreamSupport.stream(new TokenSpliterator(), $assertionsDisabled);
        return (Stream) stream.onClose(new Scanner$$ExternalSyntheticLambda0(this));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    class TokenSpliterator extends Spliterators.AbstractSpliterator<String> {
        int expectedCount;

        TokenSpliterator() {
            super(Long.MAX_VALUE, 1296);
            this.expectedCount = -1;
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super String> cons) {
            if (this.expectedCount >= 0 && this.expectedCount != Scanner.this.modCount) {
                throw new ConcurrentModificationException();
            }
            if (Scanner.this.hasNext()) {
                String token = Scanner.this.next();
                this.expectedCount = Scanner.this.modCount;
                cons.accept(token);
                if (this.expectedCount != Scanner.this.modCount) {
                    throw new ConcurrentModificationException();
                }
                return true;
            }
            this.expectedCount = Scanner.this.modCount;
            return Scanner.$assertionsDisabled;
        }
    }

    public Stream<MatchResult> findAll(Pattern pattern) {
        Objects.requireNonNull(pattern);
        ensureOpen();
        Stream<MatchResult> stream = StreamSupport.stream(new FindSpliterator(pattern), $assertionsDisabled);
        return (Stream) stream.onClose(new Scanner$$ExternalSyntheticLambda0(this));
    }

    public Stream<MatchResult> findAll(String patString) {
        Objects.requireNonNull(patString);
        ensureOpen();
        return findAll(this.patternCache.forName(patString));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class FindSpliterator extends Spliterators.AbstractSpliterator<MatchResult> {
        private boolean advance;
        int expectedCount;
        final Pattern pattern;

        FindSpliterator(Pattern pattern) {
            super(Long.MAX_VALUE, 1296);
            this.expectedCount = -1;
            this.advance = Scanner.$assertionsDisabled;
            this.pattern = pattern;
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super MatchResult> cons) {
            Scanner.this.ensureOpen();
            if (this.expectedCount >= 0) {
                if (this.expectedCount != Scanner.this.modCount) {
                    throw new ConcurrentModificationException();
                }
            } else {
                Scanner.this.matchValid = Scanner.$assertionsDisabled;
                Scanner.this.matcher.usePattern(this.pattern);
                this.expectedCount = Scanner.this.modCount;
            }
            while (!nextInBuffer()) {
                if (!Scanner.this.needInput) {
                    return Scanner.$assertionsDisabled;
                }
                Scanner.this.readInput();
            }
            cons.accept(Scanner.this.matcher.toMatchResult());
            if (this.expectedCount != Scanner.this.modCount) {
                throw new ConcurrentModificationException();
            }
            return true;
        }

        private boolean nextInBuffer() {
            boolean z = this.advance;
            boolean z2 = Scanner.$assertionsDisabled;
            if (z) {
                if (Scanner.this.position + 1 > Scanner.this.buf.limit()) {
                    if (!Scanner.this.sourceClosed) {
                        Scanner.this.needInput = true;
                    }
                    return Scanner.$assertionsDisabled;
                }
                Scanner.this.position++;
                this.advance = Scanner.$assertionsDisabled;
            }
            Scanner.this.matcher.region(Scanner.this.position, Scanner.this.buf.limit());
            if (Scanner.this.matcher.find() && (!Scanner.this.matcher.hitEnd() || Scanner.this.sourceClosed)) {
                Scanner.this.position = Scanner.this.matcher.end();
                if (Scanner.this.matcher.start() == Scanner.this.position) {
                    z2 = true;
                }
                this.advance = z2;
                return true;
            }
            if (!Scanner.this.sourceClosed) {
                Scanner.this.needInput = true;
            }
            return Scanner.$assertionsDisabled;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class PatternLRUCache {
        private Pattern[] oa = null;
        private final int size;

        PatternLRUCache(int size) {
            this.size = size;
        }

        boolean hasName(Pattern p, String s) {
            return p.pattern().equals(s);
        }

        void moveToFront(Object[] oa, int i) {
            Object ob = oa[i];
            for (int j = i; j > 0; j--) {
                oa[j] = oa[j - 1];
            }
            oa[0] = ob;
        }

        Pattern forName(String name) {
            if (this.oa == null) {
                Pattern[] temp = new Pattern[this.size];
                this.oa = temp;
            } else {
                for (int i = 0; i < this.oa.length; i++) {
                    Pattern ob = this.oa[i];
                    if (ob != null && hasName(ob, name)) {
                        if (i > 0) {
                            moveToFront(this.oa, i);
                        }
                        return ob;
                    }
                }
            }
            Pattern ob2 = Pattern.compile(name);
            this.oa[this.oa.length - 1] = ob2;
            moveToFront(this.oa, this.oa.length - 1);
            return ob2;
        }
    }
}
