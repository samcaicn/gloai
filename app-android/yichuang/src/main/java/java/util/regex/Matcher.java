package java.util.regex;

import android.compat.Compatibility;
import com.android.icu.util.regex.MatcherNative;
import dalvik.system.VMRuntime;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Matcher implements MatchResult {
    public static final long DISALLOW_INVALID_GROUP_REFERENCE = 247079863;
    int from;
    int[] groups;
    private boolean matchFound;
    int modCount;
    private MatcherNative nativeMatcher;
    private CharSequence originalInput;
    private Pattern parentPattern;
    String text;
    int to;
    int appendPos = 0;
    boolean transparentBounds = false;
    boolean anchoringBounds = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Matcher(Pattern parent, CharSequence text) {
        usePattern(parent);
        reset(text);
    }

    public Pattern pattern() {
        return this.parentPattern;
    }

    public MatchResult toMatchResult() {
        ensureMatch();
        return toMatchResult(this.text.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MatchResult toMatchResult(String text) {
        return new ImmutableMatchResult(this.matchFound ? start() : -1, this.matchFound ? end() : -1, groupCount(), (int[]) this.groups.clone(), text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class ImmutableMatchResult implements MatchResult {
        private final int first;
        private final int groupCount;
        private final int[] groups;
        private final int last;
        private final String text;

        ImmutableMatchResult(int first, int last, int groupCount, int[] groups, String text) {
            this.first = first;
            this.last = last;
            this.groupCount = groupCount;
            this.groups = groups;
            this.text = text;
        }

        @Override // java.util.regex.MatchResult
        public int start() {
            checkMatch();
            return this.first;
        }

        @Override // java.util.regex.MatchResult
        public int start(int group) {
            checkMatch();
            if (group < 0 || group > this.groupCount) {
                throw new IndexOutOfBoundsException("No group " + group);
            }
            return this.groups[group * 2];
        }

        @Override // java.util.regex.MatchResult
        public int end() {
            checkMatch();
            return this.last;
        }

        @Override // java.util.regex.MatchResult
        public int end(int group) {
            checkMatch();
            if (group < 0 || group > this.groupCount) {
                throw new IndexOutOfBoundsException("No group " + group);
            }
            return this.groups[(group * 2) + 1];
        }

        @Override // java.util.regex.MatchResult
        public int groupCount() {
            return this.groupCount;
        }

        @Override // java.util.regex.MatchResult
        public String group() {
            checkMatch();
            return group(0);
        }

        @Override // java.util.regex.MatchResult
        public String group(int group) {
            checkMatch();
            if (group < 0 || group > this.groupCount) {
                throw new IndexOutOfBoundsException("No group " + group);
            }
            if (this.groups[group * 2] == -1 || this.groups[(group * 2) + 1] == -1) {
                return null;
            }
            return this.text.subSequence(this.groups[group * 2], this.groups[(group * 2) + 1]).toString();
        }

        private void checkMatch() {
            if (this.first < 0) {
                throw new IllegalStateException("No match found");
            }
        }
    }

    public Matcher usePattern(Pattern newPattern) {
        if (newPattern == null) {
            throw new IllegalArgumentException("Pattern cannot be null");
        }
        synchronized (this) {
            this.nativeMatcher = MatcherNative.create(newPattern.nativePattern);
        }
        this.parentPattern = newPattern;
        if (this.text != null) {
            resetForInput();
        }
        this.groups = new int[(groupCount() + 1) * 2];
        this.matchFound = false;
        this.modCount++;
        return this;
    }

    public Matcher reset() {
        Matcher matcher = reset(this.originalInput, 0, this.originalInput.length());
        this.modCount++;
        return matcher;
    }

    public Matcher reset(CharSequence input) {
        return reset(input, 0, input.length());
    }

    @Override // java.util.regex.MatchResult
    public int start() {
        return start(0);
    }

    @Override // java.util.regex.MatchResult
    public int start(int group) {
        ensureMatch();
        if (group < 0 || group > groupCount()) {
            throw new IndexOutOfBoundsException("No group " + group);
        }
        return this.groups[group * 2];
    }

    public int start(String name) {
        return this.groups[getMatchedGroupIndex(name) * 2];
    }

    @Override // java.util.regex.MatchResult
    public int end() {
        return end(0);
    }

    @Override // java.util.regex.MatchResult
    public int end(int group) {
        ensureMatch();
        if (group < 0 || group > groupCount()) {
            throw new IndexOutOfBoundsException("No group " + group);
        }
        return this.groups[(group * 2) + 1];
    }

    public int end(String name) {
        return this.groups[(getMatchedGroupIndex(name) * 2) + 1];
    }

    @Override // java.util.regex.MatchResult
    public String group() {
        return group(0);
    }

    @Override // java.util.regex.MatchResult
    public String group(int group) {
        ensureMatch();
        if (group < 0 || group > groupCount()) {
            throw new IndexOutOfBoundsException("No group " + group);
        }
        if (this.groups[group * 2] == -1 || this.groups[(group * 2) + 1] == -1) {
            return null;
        }
        return getSubSequence(this.groups[group * 2], this.groups[(group * 2) + 1]).toString();
    }

    public String group(String name) {
        int group = getMatchedGroupIndex(name);
        if (this.groups[group * 2] == -1 || this.groups[(group * 2) + 1] == -1) {
            return null;
        }
        return getSubSequence(this.groups[group * 2], this.groups[(group * 2) + 1]).toString();
    }

    @Override // java.util.regex.MatchResult
    public int groupCount() {
        int groupCount;
        synchronized (this) {
            groupCount = this.nativeMatcher.groupCount();
        }
        return groupCount;
    }

    public boolean matches() {
        synchronized (this) {
            this.matchFound = this.nativeMatcher.matches(this.groups);
        }
        this.modCount++;
        return this.matchFound;
    }

    public boolean find() {
        synchronized (this) {
            this.matchFound = this.nativeMatcher.findNext(this.groups);
        }
        this.modCount++;
        return this.matchFound;
    }

    public boolean find(int start) {
        int limit = getTextLength();
        if (start < 0 || start > limit) {
            throw new IndexOutOfBoundsException("Illegal start index");
        }
        reset();
        synchronized (this) {
            this.matchFound = this.nativeMatcher.find(start, this.groups);
        }
        this.modCount++;
        return this.matchFound;
    }

    public boolean lookingAt() {
        synchronized (this) {
            this.matchFound = this.nativeMatcher.lookingAt(this.groups);
        }
        this.modCount++;
        return this.matchFound;
    }

    public static String quoteReplacement(String s) {
        if (s.indexOf(92) == -1 && s.indexOf(36) == -1) {
            return s;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\' || c == '$') {
                sb.append('\\');
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public Matcher appendReplacement(StringBuffer sb, String replacement) {
        StringBuilder result = new StringBuilder();
        appendReplacementInternal(result, replacement);
        sb.append((CharSequence) this.text, this.appendPos, start());
        sb.append((CharSequence) result);
        this.appendPos = end();
        this.modCount++;
        return this;
    }

    private void appendReplacementInternal(StringBuilder sb, String replacement) {
        if (VMRuntime.getSdkVersion() >= 34 && Compatibility.isChangeEnabled(DISALLOW_INVALID_GROUP_REFERENCE)) {
            appendExpandedReplacement(replacement, sb);
        } else {
            appendEvaluated(sb, replacement);
        }
    }

    public void appendEvaluated(StringBuilder buffer, String s) {
        boolean escape = false;
        boolean dollar = false;
        boolean escapeNamedGroup = false;
        int escapeNamedGroupStart = -1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\' && !escape) {
                escape = true;
            } else if (c == '$' && !escape) {
                dollar = true;
            } else if (c >= '0' && c <= '9' && dollar && !escapeNamedGroup) {
                String groupValue = group(c - '0');
                if (groupValue != null) {
                    buffer.append(groupValue);
                }
                dollar = false;
            } else if (c == '{' && dollar) {
                escapeNamedGroup = true;
                escapeNamedGroupStart = i;
            } else if (c != '}' || !dollar || !escapeNamedGroup) {
                if (c == '}' || !dollar || !escapeNamedGroup) {
                    buffer.append(c);
                    dollar = false;
                    escape = false;
                    escapeNamedGroup = false;
                }
            } else {
                String groupValue2 = group(s.substring(escapeNamedGroupStart + 1, i));
                if (groupValue2 != null) {
                    buffer.append(groupValue2);
                }
                dollar = false;
                escapeNamedGroup = false;
            }
        }
        if (escape) {
            throw new IllegalArgumentException("character to be escaped is missing");
        }
        if (dollar) {
            throw new IllegalArgumentException("Illegal group reference: group index is missing");
        }
        if (escapeNamedGroup) {
            throw new IllegalArgumentException("Missing ending brace '}' from replacement string");
        }
    }

    public Matcher appendReplacement(StringBuilder sb, String replacement) {
        ensureMatch();
        StringBuilder result = new StringBuilder();
        appendReplacementInternal(result, replacement);
        sb.append((CharSequence) this.text, this.appendPos, start());
        sb.append((CharSequence) result);
        this.appendPos = end();
        this.modCount++;
        return this;
    }

    public StringBuilder appendExpandedReplacement(String replacement, StringBuilder result) {
        int refNum;
        int cursor = 0;
        while (cursor < replacement.length()) {
            char nextChar = replacement.charAt(cursor);
            if (nextChar == '\\') {
                int cursor2 = cursor + 1;
                if (cursor2 == replacement.length()) {
                    throw new IllegalArgumentException("character to be escaped is missing");
                }
                result.append(replacement.charAt(cursor2));
                cursor = cursor2 + 1;
            } else if (nextChar == '$') {
                int cursor3 = cursor + 1;
                if (cursor3 == replacement.length()) {
                    throw new IllegalArgumentException("Illegal group reference: group index is missing");
                }
                char nextChar2 = replacement.charAt(cursor3);
                if (nextChar2 == '{') {
                    int cursor4 = cursor3 + 1;
                    StringBuilder gsb = new StringBuilder();
                    while (cursor4 < replacement.length()) {
                        nextChar2 = replacement.charAt(cursor4);
                        if (!ASCII.isLower(nextChar2) && !ASCII.isUpper(nextChar2) && !ASCII.isDigit(nextChar2)) {
                            break;
                        }
                        gsb.append(nextChar2);
                        cursor4++;
                    }
                    if (gsb.length() == 0) {
                        throw new IllegalArgumentException("named capturing group has 0 length name");
                    }
                    if (nextChar2 != '}') {
                        throw new IllegalArgumentException("named capturing group is missing trailing '}'");
                    }
                    String gname = gsb.toString();
                    if (ASCII.isDigit(gname.charAt(0))) {
                        throw new IllegalArgumentException("capturing group name {" + gname + "} starts with digit character");
                    }
                    int groupIndex = this.nativeMatcher.getMatchedGroupIndex(gname);
                    if (groupIndex < 0) {
                        throw new IllegalArgumentException("No group with name {" + gname + "}");
                    }
                    refNum = groupIndex;
                    cursor = cursor4 + 1;
                } else {
                    refNum = nextChar2 - '0';
                    if (refNum < 0 || refNum > 9) {
                        throw new IllegalArgumentException("Illegal group reference");
                    }
                    cursor = cursor3 + 1;
                    boolean done = false;
                    while (!done && cursor < replacement.length()) {
                        int nextDigit = replacement.charAt(cursor) - '0';
                        if (nextDigit < 0 || nextDigit > 9) {
                            break;
                        }
                        int newRefNum = (refNum * 10) + nextDigit;
                        if (groupCount() < newRefNum) {
                            done = true;
                        } else {
                            refNum = newRefNum;
                            cursor++;
                        }
                    }
                }
                if (start(refNum) != -1 && end(refNum) != -1) {
                    result.append((CharSequence) this.text, start(refNum), end(refNum));
                }
            } else {
                result.append(nextChar);
                cursor++;
            }
        }
        return result;
    }

    public StringBuffer appendTail(StringBuffer sb) {
        if (this.appendPos < this.to) {
            sb.append(this.text.substring(this.appendPos, this.to));
        }
        return sb;
    }

    public StringBuilder appendTail(StringBuilder sb) {
        if (this.appendPos < this.to) {
            sb.append(this.text.substring(this.appendPos, this.to));
        }
        return sb;
    }

    public String replaceAll(String replacement) {
        boolean result;
        reset();
        boolean result2 = find();
        if (result2) {
            StringBuilder sb = new StringBuilder();
            do {
                appendReplacement(sb, replacement);
                result = find();
            } while (result);
            appendTail(sb);
            return sb.toString();
        }
        return this.text.toString();
    }

    public String replaceAll(Function<MatchResult, String> replacer) {
        boolean result;
        Objects.requireNonNull(replacer);
        reset();
        boolean result2 = find();
        if (result2) {
            StringBuilder sb = new StringBuilder();
            do {
                int ec = this.modCount;
                String replacement = replacer.apply(this);
                if (ec != this.modCount) {
                    throw new ConcurrentModificationException();
                }
                appendReplacement(sb, replacement);
                result = find();
            } while (result);
            appendTail(sb);
            return sb.toString();
        }
        return this.text.toString();
    }

    public Stream<MatchResult> results() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new Iterator<MatchResult>() { // from class: java.util.regex.Matcher.1MatchResultIterator
            String textAsString;
            int state = -1;
            int expectedCount = -1;

            @Override // java.util.Iterator
            public MatchResult next() {
                if (this.expectedCount >= 0 && this.expectedCount != Matcher.this.modCount) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.state = -1;
                return Matcher.this.toMatchResult(this.textAsString);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.state >= 0) {
                    return this.state == 1;
                }
                if (this.expectedCount >= 0 && this.expectedCount != Matcher.this.modCount) {
                    return true;
                }
                boolean find = Matcher.this.find();
                if (find && this.state < 0) {
                    this.textAsString = Matcher.this.text.toString();
                }
                this.state = find ? 1 : 0;
                this.expectedCount = Matcher.this.modCount;
                return find;
            }

            @Override // java.util.Iterator
            public void forEachRemaining(Consumer<? super MatchResult> action) {
                if (this.expectedCount >= 0 && this.expectedCount != Matcher.this.modCount) {
                    throw new ConcurrentModificationException();
                }
                int s = this.state;
                if (s == 0) {
                    return;
                }
                this.state = 0;
                this.expectedCount = -1;
                if (s < 0 && !Matcher.this.find()) {
                    return;
                }
                this.textAsString = Matcher.this.text.toString();
                do {
                    int ec = Matcher.this.modCount;
                    action.accept(Matcher.this.toMatchResult(this.textAsString));
                    if (ec != Matcher.this.modCount) {
                        throw new ConcurrentModificationException();
                    }
                } while (Matcher.this.find());
            }
        }, 272), false);
    }

    public String replaceFirst(String replacement) {
        if (replacement == null) {
            throw new NullPointerException("replacement");
        }
        reset();
        if (!find()) {
            return this.text.toString();
        }
        StringBuilder sb = new StringBuilder();
        appendReplacement(sb, replacement);
        appendTail(sb);
        return sb.toString();
    }

    public String replaceFirst(Function<MatchResult, String> replacer) {
        Objects.requireNonNull(replacer);
        reset();
        if (!find()) {
            return this.text.toString();
        }
        StringBuilder sb = new StringBuilder();
        int ec = this.modCount;
        String replacement = replacer.apply(this);
        if (ec != this.modCount) {
            throw new ConcurrentModificationException();
        }
        appendReplacement(sb, replacement);
        appendTail(sb);
        return sb.toString();
    }

    public Matcher region(int start, int end) {
        return reset(this.originalInput, start, end);
    }

    public int regionStart() {
        return this.from;
    }

    public int regionEnd() {
        return this.to;
    }

    public boolean hasTransparentBounds() {
        return this.transparentBounds;
    }

    public Matcher useTransparentBounds(boolean b) {
        synchronized (this) {
            this.transparentBounds = b;
            this.nativeMatcher.useTransparentBounds(b);
        }
        return this;
    }

    public boolean hasAnchoringBounds() {
        return this.anchoringBounds;
    }

    public Matcher useAnchoringBounds(boolean b) {
        synchronized (this) {
            this.anchoringBounds = b;
            this.nativeMatcher.useAnchoringBounds(b);
        }
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("java.util.regex.Matcher").append("[pattern=").append((Object) pattern()).append(" region=").append(regionStart()).append(',').append(regionEnd()).append(" lastmatch=");
        if (this.matchFound && group() != null) {
            sb.append(group());
        }
        sb.append(']');
        return sb.toString();
    }

    public boolean hitEnd() {
        boolean hitEnd;
        synchronized (this) {
            hitEnd = this.nativeMatcher.hitEnd();
        }
        return hitEnd;
    }

    public boolean requireEnd() {
        boolean requireEnd;
        synchronized (this) {
            requireEnd = this.nativeMatcher.requireEnd();
        }
        return requireEnd;
    }

    int getTextLength() {
        return this.text.length();
    }

    CharSequence getSubSequence(int beginIndex, int endIndex) {
        return this.text.subSequence(beginIndex, endIndex);
    }

    private Matcher reset(CharSequence input, int start, int end) {
        if (input == null) {
            throw new IllegalArgumentException("input == null");
        }
        if (start < 0 || end < 0 || start > input.length() || end > input.length() || start > end) {
            throw new IndexOutOfBoundsException();
        }
        this.originalInput = input;
        this.text = input.toString();
        this.from = start;
        this.to = end;
        resetForInput();
        this.matchFound = false;
        this.appendPos = 0;
        this.modCount++;
        return this;
    }

    private void resetForInput() {
        synchronized (this) {
            this.nativeMatcher.setInput(this.text, this.from, this.to);
            this.nativeMatcher.useAnchoringBounds(this.anchoringBounds);
            this.nativeMatcher.useTransparentBounds(this.transparentBounds);
        }
    }

    private void ensureMatch() {
        if (!this.matchFound) {
            throw new IllegalStateException("No successful match so far");
        }
    }

    private int getMatchedGroupIndex(String name) {
        ensureMatch();
        int result = this.nativeMatcher.getMatchedGroupIndex(name);
        if (result < 0) {
            throw new IllegalArgumentException("No capturing group in the pattern with the name " + name);
        }
        return result;
    }
}
