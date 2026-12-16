package android.icu.impl;

import android.icu.impl.ICUResourceBundle;
import android.icu.text.BreakIterator;
import android.icu.text.FilteredBreakIteratorBuilder;
import android.icu.text.UCharacterIterator;
import android.icu.util.BytesTrie;
import android.icu.util.CharsTrie;
import android.icu.util.CharsTrieBuilder;
import android.icu.util.ICUCloneNotSupportedException;
import android.icu.util.StringTrieBuilder;
import android.icu.util.ULocale;
import java.text.CharacterIterator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class SimpleFilteredSentenceBreakIterator extends BreakIterator {
    private CharsTrie backwardsTrie;
    private BreakIterator delegate;
    private CharsTrie forwardsPartialTrie;
    private UCharacterIterator text;

    public SimpleFilteredSentenceBreakIterator(BreakIterator adoptBreakIterator, CharsTrie forwardsPartialTrie, CharsTrie backwardsTrie) {
        this.delegate = adoptBreakIterator;
        this.forwardsPartialTrie = forwardsPartialTrie;
        this.backwardsTrie = backwardsTrie;
    }

    private final void resetState() {
        this.text = UCharacterIterator.getInstance((CharacterIterator) this.delegate.getText().clone());
    }

    private final boolean breakExceptionAt(int n) {
        BytesTrie.Result nextForCodePoint;
        BytesTrie.Result r;
        int bestPosn = -1;
        int bestValue = -1;
        this.text.setIndex(n);
        this.backwardsTrie.reset();
        if (this.text.previousCodePoint() != 32) {
            this.text.nextCodePoint();
        }
        do {
            int uch = this.text.previousCodePoint();
            if (uch < 0) {
                break;
            }
            r = this.backwardsTrie.nextForCodePoint(uch);
            if (r.hasValue()) {
                bestPosn = this.text.getIndex();
                bestValue = this.backwardsTrie.getValue();
            }
        } while (r.hasNext());
        this.backwardsTrie.reset();
        if (bestPosn >= 0) {
            if (bestValue == 2) {
                return true;
            }
            if (bestValue == 1 && this.forwardsPartialTrie != null) {
                this.forwardsPartialTrie.reset();
                BytesTrie.Result rfwd = BytesTrie.Result.INTERMEDIATE_VALUE;
                this.text.setIndex(bestPosn);
                do {
                    int uch2 = this.text.nextCodePoint();
                    if (uch2 == -1) {
                        break;
                    }
                    nextForCodePoint = this.forwardsPartialTrie.nextForCodePoint(uch2);
                    rfwd = nextForCodePoint;
                } while (nextForCodePoint.hasNext());
                this.forwardsPartialTrie.reset();
                return rfwd.matches();
            }
            return false;
        }
        return false;
    }

    private final int internalNext(int n) {
        if (n == -1 || this.backwardsTrie == null) {
            return n;
        }
        resetState();
        int textLen = this.text.getLength();
        while (n != -1 && n != textLen) {
            if (breakExceptionAt(n)) {
                n = this.delegate.next();
            } else {
                return n;
            }
        }
        return n;
    }

    private final int internalPrev(int n) {
        if (n == 0 || n == -1 || this.backwardsTrie == null) {
            return n;
        }
        resetState();
        while (n != -1 && n != 0) {
            if (breakExceptionAt(n)) {
                n = this.delegate.previous();
            } else {
                return n;
            }
        }
        return n;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        SimpleFilteredSentenceBreakIterator other = (SimpleFilteredSentenceBreakIterator) obj;
        if (!this.delegate.equals(other.delegate) || !this.text.equals(other.text) || !this.backwardsTrie.equals(other.backwardsTrie) || !this.forwardsPartialTrie.equals(other.forwardsPartialTrie)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.forwardsPartialTrie.hashCode() * 39) + (this.backwardsTrie.hashCode() * 11) + this.delegate.hashCode();
    }

    @Override // android.icu.text.BreakIterator
    public Object clone() {
        SimpleFilteredSentenceBreakIterator other = (SimpleFilteredSentenceBreakIterator) super.clone();
        try {
            if (this.delegate != null) {
                other.delegate = (BreakIterator) this.delegate.clone();
            }
            if (this.text != null) {
                other.text = (UCharacterIterator) this.text.clone();
            }
            if (this.backwardsTrie != null) {
                other.backwardsTrie = this.backwardsTrie.m428clone();
            }
            if (this.forwardsPartialTrie != null) {
                other.forwardsPartialTrie = this.forwardsPartialTrie.m428clone();
            }
            return other;
        } catch (CloneNotSupportedException e) {
            throw new ICUCloneNotSupportedException(e);
        }
    }

    @Override // android.icu.text.BreakIterator
    public int first() {
        return this.delegate.first();
    }

    @Override // android.icu.text.BreakIterator
    public int preceding(int offset) {
        return internalPrev(this.delegate.preceding(offset));
    }

    @Override // android.icu.text.BreakIterator
    public int previous() {
        return internalPrev(this.delegate.previous());
    }

    @Override // android.icu.text.BreakIterator
    public int current() {
        return this.delegate.current();
    }

    @Override // android.icu.text.BreakIterator
    public boolean isBoundary(int offset) {
        if (!this.delegate.isBoundary(offset)) {
            return false;
        }
        if (this.backwardsTrie == null) {
            return true;
        }
        resetState();
        return !breakExceptionAt(offset);
    }

    @Override // android.icu.text.BreakIterator
    public int next() {
        return internalNext(this.delegate.next());
    }

    @Override // android.icu.text.BreakIterator
    public int next(int n) {
        return internalNext(this.delegate.next(n));
    }

    @Override // android.icu.text.BreakIterator
    public int following(int offset) {
        return internalNext(this.delegate.following(offset));
    }

    @Override // android.icu.text.BreakIterator
    public int last() {
        return this.delegate.last();
    }

    @Override // android.icu.text.BreakIterator
    public CharacterIterator getText() {
        return this.delegate.getText();
    }

    @Override // android.icu.text.BreakIterator
    public void setText(CharacterIterator newText) {
        this.delegate.setText(newText);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Builder extends FilteredBreakIteratorBuilder {
        static final int AddToForward = 2;
        static final int MATCH = 2;
        static final int PARTIAL = 1;
        static final int SuppressInReverse = 1;
        private HashSet<CharSequence> filterSet;

        public Builder(Locale loc) {
            this(ULocale.forLocale(loc));
        }

        public Builder(ULocale loc) {
            this.filterSet = new HashSet<>();
            ICUResourceBundle rb = ICUResourceBundle.getBundleInstance(ICUData.ICU_BRKITR_BASE_NAME, loc, ICUResourceBundle.OpenType.LOCALE_ROOT);
            ICUResourceBundle breaks = rb.findWithFallback("exceptions/SentenceBreak");
            if (breaks != null) {
                int size = breaks.getSize();
                for (int index = 0; index < size; index++) {
                    ICUResourceBundle b = (ICUResourceBundle) breaks.get(index);
                    String br = b.getString();
                    this.filterSet.add(br);
                }
            }
        }

        public Builder() {
            this.filterSet = new HashSet<>();
        }

        @Override // android.icu.text.FilteredBreakIteratorBuilder
        public boolean suppressBreakAfter(CharSequence str) {
            return this.filterSet.add(str);
        }

        @Override // android.icu.text.FilteredBreakIteratorBuilder
        public boolean unsuppressBreakAfter(CharSequence str) {
            return this.filterSet.remove(str);
        }

        @Override // android.icu.text.FilteredBreakIteratorBuilder
        public BreakIterator wrapIteratorWithFilter(BreakIterator adoptBreakIterator) {
            CharsTrie charsTrie;
            CharsTrie backwardsTrie;
            int fwdCount;
            CharsTrie backwardsTrie2;
            CharsTrie backwardsTrie3;
            int fwdCount2;
            CharsTrie backwardsTrie4;
            if (this.filterSet.isEmpty()) {
                return adoptBreakIterator;
            }
            CharsTrieBuilder builder = new CharsTrieBuilder();
            CharsTrieBuilder builder2 = new CharsTrieBuilder();
            int revCount = 0;
            int fwdCount3 = 0;
            int subCount = this.filterSet.size();
            CharSequence[] ustrs = new CharSequence[subCount];
            int[] partials = new int[subCount];
            CharsTrie backwardsTrie5 = null;
            CharsTrie forwardsPartialTrie = null;
            int i = 0;
            Iterator<CharSequence> it = this.filterSet.iterator();
            while (true) {
                charsTrie = null;
                if (!it.hasNext()) {
                    break;
                }
                CharSequence s = it.next();
                ustrs[i] = s;
                partials[i] = 0;
                i++;
            }
            int i2 = 0;
            while (i2 < subCount) {
                String thisStr = ustrs[i2].toString();
                int nn = thisStr.indexOf(46);
                if (nn <= -1) {
                    fwdCount = fwdCount3;
                    backwardsTrie2 = backwardsTrie5;
                    backwardsTrie3 = charsTrie;
                } else if (nn + 1 == thisStr.length()) {
                    fwdCount = fwdCount3;
                    backwardsTrie2 = backwardsTrie5;
                    backwardsTrie3 = null;
                } else {
                    int sameAs = -1;
                    int j = 0;
                    while (j < subCount) {
                        if (j == i2) {
                            fwdCount2 = fwdCount3;
                            backwardsTrie4 = backwardsTrie5;
                        } else {
                            fwdCount2 = fwdCount3;
                            int fwdCount4 = nn + 1;
                            backwardsTrie4 = backwardsTrie5;
                            if (thisStr.regionMatches(0, ustrs[j].toString(), 0, fwdCount4)) {
                                if (partials[j] == 0) {
                                    partials[j] = 3;
                                } else if ((partials[j] & 1) != 0) {
                                    sameAs = j;
                                }
                            }
                        }
                        j++;
                        fwdCount3 = fwdCount2;
                        backwardsTrie5 = backwardsTrie4;
                    }
                    fwdCount = fwdCount3;
                    backwardsTrie2 = backwardsTrie5;
                    if (sameAs != -1 || partials[i2] != 0) {
                        backwardsTrie3 = null;
                    } else {
                        backwardsTrie3 = null;
                        StringBuilder prefix = new StringBuilder(thisStr.substring(0, nn + 1));
                        prefix.reverse();
                        builder.add(prefix, 1);
                        revCount++;
                        partials[i2] = 3;
                    }
                }
                i2++;
                charsTrie = backwardsTrie3;
                fwdCount3 = fwdCount;
                backwardsTrie5 = backwardsTrie2;
            }
            CharsTrie backwardsTrie6 = backwardsTrie5;
            for (int i3 = 0; i3 < subCount; i3++) {
                String thisStr2 = ustrs[i3].toString();
                if (partials[i3] == 0) {
                    StringBuilder reversed = new StringBuilder(thisStr2).reverse();
                    builder.add(reversed, 2);
                    revCount++;
                } else {
                    builder2.add(thisStr2, 2);
                    fwdCount3++;
                }
            }
            if (revCount <= 0) {
                backwardsTrie = backwardsTrie6;
            } else {
                backwardsTrie = builder.build(StringTrieBuilder.Option.FAST);
            }
            if (fwdCount3 > 0) {
                forwardsPartialTrie = builder2.build(StringTrieBuilder.Option.FAST);
            }
            return new SimpleFilteredSentenceBreakIterator(adoptBreakIterator, forwardsPartialTrie, backwardsTrie);
        }
    }
}
