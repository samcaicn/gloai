package android.icu.impl.number.parse;

import android.icu.impl.StringSegment;
import android.icu.impl.number.parse.NumberParseMatcher;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class SeriesMatcher implements NumberParseMatcher {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected List<NumberParseMatcher> matchers = null;
    protected boolean frozen = false;

    public void addMatcher(NumberParseMatcher matcher) {
        if (this.matchers == null) {
            this.matchers = new ArrayList();
        }
        this.matchers.add(matcher);
    }

    public void freeze() {
        this.frozen = true;
    }

    public int length() {
        if (this.matchers == null) {
            return 0;
        }
        return this.matchers.size();
    }

    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public boolean match(StringSegment segment, ParsedNumber result) {
        if (this.matchers == null) {
            return false;
        }
        ParsedNumber backup = new ParsedNumber();
        backup.copyFrom(result);
        int initialOffset = segment.getOffset();
        boolean maybeMore = true;
        int i = 0;
        while (i < this.matchers.size()) {
            NumberParseMatcher matcher = this.matchers.get(i);
            int matcherOffset = segment.getOffset();
            if (segment.length() != 0) {
                maybeMore = matcher.match(segment, result);
            } else {
                maybeMore = true;
            }
            boolean success = segment.getOffset() != matcherOffset;
            boolean isFlexible = matcher instanceof NumberParseMatcher.Flexible;
            if (!success || !isFlexible) {
                if (success) {
                    i++;
                    if (i < this.matchers.size() && segment.getOffset() != result.charEnd && result.charEnd > matcherOffset) {
                        segment.setOffset(result.charEnd);
                    }
                } else if (isFlexible) {
                    i++;
                } else {
                    segment.setOffset(initialOffset);
                    result.copyFrom(backup);
                    return maybeMore;
                }
            }
        }
        return maybeMore;
    }

    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public boolean smokeTest(StringSegment segment) {
        if (this.matchers == null) {
            return false;
        }
        return this.matchers.get(0).smokeTest(segment);
    }

    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public void postProcess(ParsedNumber result) {
        if (this.matchers == null) {
            return;
        }
        for (int i = 0; i < this.matchers.size(); i++) {
            NumberParseMatcher matcher = this.matchers.get(i);
            matcher.postProcess(result);
        }
    }

    public String toString() {
        return "<SeriesMatcher " + this.matchers + ">";
    }
}
