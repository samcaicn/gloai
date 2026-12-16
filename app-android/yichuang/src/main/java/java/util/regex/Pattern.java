package java.util.regex;

import android.compat.Compatibility;
import com.android.icu.util.regex.PatternNative;
import dalvik.system.VMRuntime;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Spliterators;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import jdk.internal.util.ArraysSupport;
import libcore.util.EmptyArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Pattern implements Serializable {
    private static final int ALL_FLAGS = 127;
    public static final int CANON_EQ = 128;
    public static final int CASE_INSENSITIVE = 2;
    public static final int COMMENTS = 4;
    public static final int DOTALL = 32;
    private static final String FASTSPLIT_METACHARACTERS = "\\?*+[](){}^$.|";
    public static final int LITERAL = 16;
    public static final int MULTILINE = 8;
    public static final long SPLIT_AS_STREAM_RETURNS_SINGLE_EMPTY_STRING = 288845345;
    public static final int UNICODE_CASE = 64;
    public static final int UNICODE_CHARACTER_CLASS = 256;
    public static final int UNIX_LINES = 1;
    private static final long serialVersionUID = 5073258162644648461L;
    private final int flags;
    transient PatternNative nativePattern;
    private final String pattern;

    public static Pattern compile(String regex) {
        return new Pattern(regex, 0);
    }

    public static Pattern compile(String regex, int flags) {
        return new Pattern(regex, flags);
    }

    public String pattern() {
        return this.pattern;
    }

    public String toString() {
        return this.pattern;
    }

    public Matcher matcher(CharSequence input) {
        Matcher m = new Matcher(this, input);
        return m;
    }

    public int flags() {
        return this.flags;
    }

    public static boolean matches(String regex, CharSequence input) {
        Pattern p = compile(regex);
        Matcher m = p.matcher(input);
        return m.matches();
    }

    public String[] split(CharSequence input, int limit) {
        String[] fast = fastSplit(this.pattern, input.toString(), limit);
        if (fast != null) {
            return fast;
        }
        int index = 0;
        boolean matchLimited = limit > 0;
        ArrayList<String> matchList = new ArrayList<>();
        Matcher m = matcher(input);
        while (m.find()) {
            if (!matchLimited || matchList.size() < limit - 1) {
                if (index == 0 && index == m.start() && m.start() == m.end()) {
                    int targetSdkVersion = VMRuntime.getRuntime().getTargetSdkVersion();
                    if (targetSdkVersion > 28) {
                    }
                }
                int targetSdkVersion2 = m.start();
                String match = input.subSequence(index, targetSdkVersion2).toString();
                matchList.add(match);
                index = m.end();
            } else if (matchList.size() == limit - 1) {
                String match2 = input.subSequence(index, input.length()).toString();
                matchList.add(match2);
                index = m.end();
            }
        }
        if (index == 0) {
            return new String[]{input.toString()};
        }
        if (!matchLimited || matchList.size() < limit) {
            matchList.add(input.subSequence(index, input.length()).toString());
        }
        int resultSize = matchList.size();
        if (limit == 0) {
            while (resultSize > 0 && matchList.get(resultSize - 1).isEmpty()) {
                resultSize--;
            }
        }
        String[] result = new String[resultSize];
        return (String[]) matchList.subList(0, resultSize).toArray(result);
    }

    public static String[] fastSplit(String re, String input, int limit) {
        int end;
        int len = re.length();
        if (len == 0) {
            return null;
        }
        char ch = re.charAt(0);
        if (len == 1) {
            if (Character.isSurrogate(ch) || FASTSPLIT_METACHARACTERS.indexOf(ch) != -1) {
                return null;
            }
        } else {
            if (len != 2 || ch != '\\') {
                return null;
            }
            ch = re.charAt(1);
            if (FASTSPLIT_METACHARACTERS.indexOf(ch) == -1) {
                return null;
            }
        }
        if (input.isEmpty()) {
            return new String[]{String.EMPTY};
        }
        int separatorCount = 0;
        int begin = 0;
        while (separatorCount + 1 != limit && (end = input.indexOf(ch, begin)) != -1) {
            separatorCount++;
            begin = end + 1;
        }
        int lastPartEnd = input.length();
        if (limit == 0 && begin == lastPartEnd) {
            if (separatorCount == lastPartEnd) {
                return EmptyArray.STRING;
            }
            do {
                begin--;
            } while (input.charAt(begin - 1) == ch);
            separatorCount -= input.length() - begin;
            lastPartEnd = begin;
        }
        String[] result = new String[separatorCount + 1];
        int begin2 = 0;
        for (int i = 0; i != separatorCount; i++) {
            int end2 = input.indexOf(ch, begin2);
            result[i] = input.substring(begin2, end2);
            begin2 = end2 + 1;
        }
        result[separatorCount] = input.substring(begin2, lastPartEnd);
        return result;
    }

    public String[] split(CharSequence input) {
        return split(input, 0);
    }

    public static String quote(String s) {
        int indexOf;
        int slashEIndex = s.indexOf("\\E");
        if (slashEIndex == -1) {
            return "\\Q" + s + "\\E";
        }
        int lenHint = s.length();
        int lenHint2 = ArraysSupport.SOFT_MAX_ARRAY_LENGTH;
        if (lenHint < ArraysSupport.SOFT_MAX_ARRAY_LENGTH - lenHint) {
            lenHint2 = lenHint << 1;
        }
        StringBuilder sb = new StringBuilder(lenHint2);
        sb.append("\\Q");
        int current = 0;
        do {
            sb.append((CharSequence) s, current, slashEIndex).append("\\E\\\\E\\Q");
            current = slashEIndex + 2;
            indexOf = s.indexOf("\\E", current);
            slashEIndex = indexOf;
        } while (indexOf != -1);
        return sb.append((CharSequence) s, current, s.length()).append("\\E").toString();
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        compile();
    }

    private Pattern(String p, int f) {
        if ((f & 128) != 0) {
            throw new IllegalArgumentException("CANON_EQ flag isn't supported");
        }
        if ((f & 256) != 0) {
            throw new IllegalArgumentException("UNICODE_CHARACTER_CLASS flag not supported");
        }
        if ((f & (-128)) != 0) {
            throw new IllegalArgumentException("Unknown flag 0x" + Integer.toHexString(f));
        }
        this.pattern = p;
        this.flags = f;
        compile();
    }

    private void compile() throws PatternSyntaxException {
        if (this.pattern == null) {
            throw new NullPointerException("pattern == null");
        }
        String icuPattern = this.pattern;
        if ((this.flags & 16) != 0) {
            icuPattern = quote(this.pattern);
        }
        int icuFlags = this.flags & 47;
        this.nativePattern = PatternNative.create(icuPattern, icuFlags);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$asPredicate$0(String s) {
        return matcher(s).find();
    }

    public Predicate<String> asPredicate() {
        return new Predicate() { // from class: java.util.regex.Pattern$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$asPredicate$0;
                lambda$asPredicate$0 = Pattern.this.lambda$asPredicate$0((String) obj);
                return lambda$asPredicate$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$asMatchPredicate$1(String s) {
        return matcher(s).matches();
    }

    public Predicate<String> asMatchPredicate() {
        return new Predicate() { // from class: java.util.regex.Pattern$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$asMatchPredicate$1;
                lambda$asMatchPredicate$1 = Pattern.this.lambda$asMatchPredicate$1((String) obj);
                return lambda$asMatchPredicate$1;
            }
        };
    }

    public Stream<String> splitAsStream(final CharSequence input) {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new Iterator<String>() { // from class: java.util.regex.Pattern.1MatcherIterator
            private int current;
            private int emptyElementCount;
            private Matcher matcher;
            private String nextElement;

            @Override // java.util.Iterator
            public String next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                if (this.emptyElementCount == 0) {
                    String n = this.nextElement;
                    this.nextElement = null;
                    return n;
                }
                this.emptyElementCount--;
                return String.EMPTY;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.matcher == null) {
                    this.matcher = Pattern.this.matcher(input);
                    if (input.length() == 0 && VMRuntime.getSdkVersion() >= 34 && Compatibility.isChangeEnabled(Pattern.SPLIT_AS_STREAM_RETURNS_SINGLE_EMPTY_STRING)) {
                        this.emptyElementCount = 1;
                    } else {
                        this.emptyElementCount = 0;
                    }
                }
                if (this.nextElement != null || this.emptyElementCount > 0) {
                    return true;
                }
                if (this.current == input.length()) {
                    return false;
                }
                while (this.matcher.find()) {
                    this.nextElement = input.subSequence(this.current, this.matcher.start()).toString();
                    this.current = this.matcher.end();
                    if (!this.nextElement.isEmpty()) {
                        return true;
                    }
                    if (this.current > 0) {
                        this.emptyElementCount++;
                    }
                }
                this.nextElement = input.subSequence(this.current, input.length()).toString();
                this.current = input.length();
                if (!this.nextElement.isEmpty()) {
                    return true;
                }
                this.emptyElementCount = 0;
                this.nextElement = null;
                return false;
            }
        }, 272), false);
    }
}
