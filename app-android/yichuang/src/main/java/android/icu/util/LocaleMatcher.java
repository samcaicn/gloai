package android.icu.util;

import android.icu.impl.locale.LSR;
import android.icu.impl.locale.LikelySubtags;
import android.icu.impl.locale.LocaleDistance;
import android.icu.util.ULocale;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class LocaleMatcher {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean TRACE_MATCHER = false;
    private final Locale defaultLocale;
    private final ULocale defaultULocale;
    private final int demotionPerDesiredLocale;
    private final Direction direction;
    private final FavorSubtag favorSubtag;
    private final int[] supportedIndexes;
    private final LSR[] supportedLSRs;
    private final int supportedLSRsLength;
    private final Locale[] supportedLocales;
    private final Map<LSR, Integer> supportedLsrToIndex;
    private final ULocale[] supportedULocales;
    private final int thresholdDistance;
    private static final LSR UND_LSR = new LSR("und", "", "", 7);
    private static final ULocale UND_ULOCALE = new ULocale("und");
    private static final Locale UND_LOCALE = new Locale("und");
    private static final Locale EMPTY_LOCALE = new Locale("");

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum Demotion {
        NONE,
        REGION
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum Direction {
        WITH_ONE_WAY,
        ONLY_TWO_WAY
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum FavorSubtag {
        LANGUAGE,
        SCRIPT
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class LsrIterator implements Iterator<LSR> {
        int bestDesiredIndex;

        public abstract void rememberCurrent(int i);

        private LsrIterator() {
            this.bestDesiredIndex = -1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Result {
        private final int desiredIndex;
        private final Locale desiredLocale;
        private final ULocale desiredULocale;
        private final int supportedIndex;
        private final Locale supportedLocale;
        private final ULocale supportedULocale;

        private Result(ULocale udesired, ULocale usupported, Locale desired, Locale supported, int desIndex, int suppIndex) {
            this.desiredULocale = udesired;
            this.supportedULocale = usupported;
            this.desiredLocale = desired;
            this.supportedLocale = supported;
            this.desiredIndex = desIndex;
            this.supportedIndex = suppIndex;
        }

        public ULocale getDesiredULocale() {
            return (this.desiredULocale != null || this.desiredLocale == null) ? this.desiredULocale : ULocale.forLocale(this.desiredLocale);
        }

        public Locale getDesiredLocale() {
            return (this.desiredLocale != null || this.desiredULocale == null) ? this.desiredLocale : this.desiredULocale.toLocale();
        }

        public ULocale getSupportedULocale() {
            return this.supportedULocale;
        }

        public Locale getSupportedLocale() {
            return this.supportedLocale;
        }

        public int getDesiredIndex() {
            return this.desiredIndex;
        }

        public int getSupportedIndex() {
            return this.supportedIndex;
        }

        public ULocale makeResolvedULocale() {
            ULocale bestDesired = getDesiredULocale();
            if (this.supportedULocale == null || bestDesired == null || this.supportedULocale.equals(bestDesired)) {
                return this.supportedULocale;
            }
            ULocale.Builder b = new ULocale.Builder().setLocale(this.supportedULocale);
            String region = bestDesired.getCountry();
            if (!region.isEmpty()) {
                b.setRegion(region);
            }
            String variants = bestDesired.getVariant();
            if (!variants.isEmpty()) {
                b.setVariant(variants);
            }
            Iterator<Character> it = bestDesired.getExtensionKeys().iterator();
            while (it.hasNext()) {
                char extensionKey = it.next().charValue();
                b.setExtension(extensionKey, bestDesired.getExtension(extensionKey));
            }
            return b.build();
        }

        public Locale makeResolvedLocale() {
            ULocale resolved = makeResolvedULocale();
            if (resolved != null) {
                return resolved.toLocale();
            }
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Builder {
        private ULocale defaultLocale;
        private Demotion demotion;
        private Direction direction;
        private FavorSubtag favor;
        private ULocale maxDistanceDesired;
        private ULocale maxDistanceSupported;
        private List<ULocale> supportedLocales;
        private int thresholdDistance;
        private boolean withDefault;

        private Builder() {
            this.thresholdDistance = -1;
            this.withDefault = true;
        }

        public Builder setSupportedLocales(String locales) {
            return setSupportedULocales(LocalePriorityList.add(locales).build().getULocales());
        }

        public Builder setSupportedULocales(Collection<ULocale> locales) {
            this.supportedLocales = new ArrayList(locales);
            return this;
        }

        public Builder setSupportedLocales(Collection<Locale> locales) {
            this.supportedLocales = new ArrayList(locales.size());
            for (Locale locale : locales) {
                this.supportedLocales.add(ULocale.forLocale(locale));
            }
            return this;
        }

        public Builder addSupportedULocale(ULocale locale) {
            if (this.supportedLocales == null) {
                this.supportedLocales = new ArrayList();
            }
            this.supportedLocales.add(locale);
            return this;
        }

        public Builder addSupportedLocale(Locale locale) {
            return addSupportedULocale(ULocale.forLocale(locale));
        }

        public Builder setNoDefaultLocale() {
            this.defaultLocale = null;
            this.withDefault = false;
            return this;
        }

        public Builder setDefaultULocale(ULocale defaultLocale) {
            this.defaultLocale = defaultLocale;
            this.withDefault = true;
            return this;
        }

        public Builder setDefaultLocale(Locale defaultLocale) {
            this.defaultLocale = ULocale.forLocale(defaultLocale);
            this.withDefault = true;
            return this;
        }

        public Builder setFavorSubtag(FavorSubtag subtag) {
            this.favor = subtag;
            return this;
        }

        public Builder setDemotionPerDesiredLocale(Demotion demotion) {
            this.demotion = demotion;
            return this;
        }

        public Builder setDirection(Direction direction) {
            this.direction = direction;
            return this;
        }

        public Builder setMaxDistance(Locale desired, Locale supported) {
            if (desired == null || supported == null) {
                throw new IllegalArgumentException("desired/supported locales must not be null");
            }
            return setMaxDistance(ULocale.forLocale(desired), ULocale.forLocale(supported));
        }

        public Builder setMaxDistance(ULocale desired, ULocale supported) {
            if (desired == null || supported == null) {
                throw new IllegalArgumentException("desired/supported locales must not be null");
            }
            this.maxDistanceDesired = desired;
            this.maxDistanceSupported = supported;
            return this;
        }

        @Deprecated
        public Builder internalSetThresholdDistance(int thresholdDistance) {
            if (thresholdDistance > 100) {
                thresholdDistance = 100;
            }
            this.thresholdDistance = thresholdDistance;
            return this;
        }

        public LocaleMatcher build() {
            return new LocaleMatcher(this);
        }

        public String toString() {
            StringBuilder s = new StringBuilder().append("{LocaleMatcher.Builder");
            if (this.supportedLocales != null && !this.supportedLocales.isEmpty()) {
                s.append(" supported={").append(this.supportedLocales).append('}');
            }
            if (this.defaultLocale != null) {
                s.append(" default=").append(this.defaultLocale);
            }
            if (this.favor != null) {
                s.append(" distance=").append(this.favor);
            }
            if (this.thresholdDistance >= 0) {
                s.append(String.format(" threshold=%d", Integer.valueOf(this.thresholdDistance)));
            }
            if (this.demotion != null) {
                s.append(" demotion=").append(this.demotion);
            }
            return s.append('}').toString();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public LocaleMatcher(LocalePriorityList supportedLocales) {
        this(builder().setSupportedULocales(supportedLocales.getULocales()));
    }

    public LocaleMatcher(String supportedLocales) {
        this(builder().setSupportedLocales(supportedLocales));
    }

    private LocaleMatcher(Builder builder) {
        int threshold;
        ULocale udef = builder.defaultLocale;
        Locale def = null;
        LSR defLSR = null;
        if (udef != null) {
            def = udef.toLocale();
            defLSR = getMaximalLsrOrUnd(udef);
        }
        int i = 0;
        int supportedLocalesLength = builder.supportedLocales != null ? builder.supportedLocales.size() : 0;
        this.supportedULocales = new ULocale[supportedLocalesLength];
        this.supportedLocales = new Locale[supportedLocalesLength];
        LSR[] lsrs = new LSR[supportedLocalesLength];
        int i2 = 0;
        if (supportedLocalesLength > 0) {
            for (ULocale locale : builder.supportedLocales) {
                this.supportedULocales[i2] = locale;
                this.supportedLocales[i2] = locale.toLocale();
                lsrs[i2] = getMaximalLsrOrUnd(locale);
                i2++;
            }
        }
        this.supportedLsrToIndex = new HashMap(supportedLocalesLength);
        this.supportedLSRs = new LSR[supportedLocalesLength];
        this.supportedIndexes = new int[supportedLocalesLength];
        int suppLength = 0;
        byte[] order = new byte[supportedLocalesLength];
        int numParadigms = 0;
        int i3 = 0;
        ULocale[] uLocaleArr = this.supportedULocales;
        int length = uLocaleArr.length;
        int i4 = 0;
        while (i4 < length) {
            ULocale locale2 = uLocaleArr[i4];
            LSR lsr = lsrs[i3];
            if (defLSR == null && builder.withDefault) {
                udef = locale2;
                def = this.supportedLocales[i];
                defLSR = lsr;
                suppLength = putIfAbsent(lsr, i, suppLength);
            } else if (defLSR != null && lsr.isEquivalentTo(defLSR)) {
                suppLength = putIfAbsent(lsr, i3, suppLength);
            } else if (LocaleDistance.INSTANCE.isParadigmLSR(lsr)) {
                order[i3] = 2;
                numParadigms++;
            } else {
                order[i3] = 3;
            }
            i3++;
            i4++;
            i = 0;
        }
        int paradigmLimit = suppLength + numParadigms;
        for (int i5 = 0; i5 < supportedLocalesLength && suppLength < paradigmLimit; i5++) {
            if (order[i5] == 2) {
                suppLength = putIfAbsent(lsrs[i5], i5, suppLength);
            }
        }
        for (int i6 = 0; i6 < supportedLocalesLength; i6++) {
            if (order[i6] == 3) {
                suppLength = putIfAbsent(lsrs[i6], i6, suppLength);
            }
        }
        this.supportedLSRsLength = suppLength;
        this.defaultULocale = udef;
        this.defaultLocale = def;
        this.demotionPerDesiredLocale = builder.demotion == Demotion.NONE ? 0 : LocaleDistance.INSTANCE.getDefaultDemotionPerDesiredLocale();
        this.favorSubtag = builder.favor;
        this.direction = builder.direction;
        if (builder.thresholdDistance >= 0) {
            threshold = builder.thresholdDistance;
        } else if (builder.maxDistanceDesired != null) {
            int indexAndDistance = LocaleDistance.INSTANCE.getBestIndexAndDistance(getMaximalLsrOrUnd(builder.maxDistanceDesired), new LSR[]{getMaximalLsrOrUnd(builder.maxDistanceSupported)}, 1, LocaleDistance.shiftDistance(100), this.favorSubtag, this.direction);
            threshold = 1 + LocaleDistance.getDistanceFloor(indexAndDistance);
        } else {
            threshold = LocaleDistance.INSTANCE.getDefaultScriptDistance();
        }
        this.thresholdDistance = threshold;
    }

    private final int putIfAbsent(LSR lsr, int i, int suppLength) {
        if (!this.supportedLsrToIndex.containsKey(lsr)) {
            this.supportedLsrToIndex.put(lsr, Integer.valueOf(i));
            this.supportedLSRs[suppLength] = lsr;
            int suppLength2 = suppLength + 1;
            this.supportedIndexes[suppLength] = i;
            return suppLength2;
        }
        return suppLength;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LSR getMaximalLsrOrUnd(ULocale locale) {
        if (locale.equals(UND_ULOCALE)) {
            return UND_LSR;
        }
        return LikelySubtags.INSTANCE.makeMaximizedLsrFrom(locale, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LSR getMaximalLsrOrUnd(Locale locale) {
        if (locale.equals(UND_LOCALE) || locale.equals(EMPTY_LOCALE)) {
            return UND_LSR;
        }
        return LikelySubtags.INSTANCE.makeMaximizedLsrFrom(locale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class ULocaleLsrIterator extends LsrIterator {
        private ULocale current;
        private Iterator<ULocale> locales;
        private ULocale remembered;

        ULocaleLsrIterator(Iterator<ULocale> locales) {
            super();
            this.locales = locales;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.locales.hasNext();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public LSR next() {
            this.current = this.locales.next();
            return LocaleMatcher.getMaximalLsrOrUnd(this.current);
        }

        @Override // android.icu.util.LocaleMatcher.LsrIterator
        public void rememberCurrent(int desiredIndex) {
            this.bestDesiredIndex = desiredIndex;
            this.remembered = this.current;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class LocaleLsrIterator extends LsrIterator {
        private Locale current;
        private Iterator<Locale> locales;
        private Locale remembered;

        LocaleLsrIterator(Iterator<Locale> locales) {
            super();
            this.locales = locales;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.locales.hasNext();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public LSR next() {
            this.current = this.locales.next();
            return LocaleMatcher.getMaximalLsrOrUnd(this.current);
        }

        @Override // android.icu.util.LocaleMatcher.LsrIterator
        public void rememberCurrent(int desiredIndex) {
            this.bestDesiredIndex = desiredIndex;
            this.remembered = this.current;
        }
    }

    public ULocale getBestMatch(ULocale desiredLocale) {
        LSR desiredLSR = getMaximalLsrOrUnd(desiredLocale);
        int suppIndex = getBestSuppIndex(desiredLSR, null);
        return suppIndex >= 0 ? this.supportedULocales[suppIndex] : this.defaultULocale;
    }

    public ULocale getBestMatch(Iterable<ULocale> desiredLocales) {
        Iterator<ULocale> desiredIter = desiredLocales.iterator();
        if (!desiredIter.hasNext()) {
            return this.defaultULocale;
        }
        ULocaleLsrIterator lsrIter = new ULocaleLsrIterator(desiredIter);
        LSR desiredLSR = lsrIter.next();
        int suppIndex = getBestSuppIndex(desiredLSR, lsrIter);
        return suppIndex >= 0 ? this.supportedULocales[suppIndex] : this.defaultULocale;
    }

    public ULocale getBestMatch(String desiredLocaleList) {
        return getBestMatch(LocalePriorityList.add(desiredLocaleList).build());
    }

    public Locale getBestLocale(Locale desiredLocale) {
        LSR desiredLSR = getMaximalLsrOrUnd(desiredLocale);
        int suppIndex = getBestSuppIndex(desiredLSR, null);
        return suppIndex >= 0 ? this.supportedLocales[suppIndex] : this.defaultLocale;
    }

    public Locale getBestLocale(Iterable<Locale> desiredLocales) {
        Iterator<Locale> desiredIter = desiredLocales.iterator();
        if (!desiredIter.hasNext()) {
            return this.defaultLocale;
        }
        LocaleLsrIterator lsrIter = new LocaleLsrIterator(desiredIter);
        LSR desiredLSR = lsrIter.next();
        int suppIndex = getBestSuppIndex(desiredLSR, lsrIter);
        return suppIndex >= 0 ? this.supportedLocales[suppIndex] : this.defaultLocale;
    }

    private Result defaultResult() {
        return new Result(null, this.defaultULocale, null, this.defaultLocale, -1, -1);
    }

    private Result makeResult(ULocale desiredLocale, ULocaleLsrIterator lsrIter, int suppIndex) {
        if (suppIndex < 0) {
            return defaultResult();
        }
        if (desiredLocale != null) {
            return new Result(desiredLocale, this.supportedULocales[suppIndex], null, this.supportedLocales[suppIndex], 0, suppIndex);
        }
        return new Result(lsrIter.remembered, this.supportedULocales[suppIndex], null, this.supportedLocales[suppIndex], lsrIter.bestDesiredIndex, suppIndex);
    }

    private Result makeResult(Locale desiredLocale, LocaleLsrIterator lsrIter, int suppIndex) {
        if (suppIndex < 0) {
            return defaultResult();
        }
        if (desiredLocale != null) {
            return new Result(null, this.supportedULocales[suppIndex], desiredLocale, this.supportedLocales[suppIndex], 0, suppIndex);
        }
        return new Result(null, this.supportedULocales[suppIndex], lsrIter.remembered, this.supportedLocales[suppIndex], lsrIter.bestDesiredIndex, suppIndex);
    }

    public Result getBestMatchResult(ULocale desiredLocale) {
        LSR desiredLSR = getMaximalLsrOrUnd(desiredLocale);
        int suppIndex = getBestSuppIndex(desiredLSR, null);
        return makeResult(desiredLocale, (ULocaleLsrIterator) null, suppIndex);
    }

    public Result getBestMatchResult(Iterable<ULocale> desiredLocales) {
        Iterator<ULocale> desiredIter = desiredLocales.iterator();
        if (!desiredIter.hasNext()) {
            return defaultResult();
        }
        ULocaleLsrIterator lsrIter = new ULocaleLsrIterator(desiredIter);
        LSR desiredLSR = lsrIter.next();
        int suppIndex = getBestSuppIndex(desiredLSR, lsrIter);
        return makeResult((ULocale) null, lsrIter, suppIndex);
    }

    public Result getBestLocaleResult(Locale desiredLocale) {
        LSR desiredLSR = getMaximalLsrOrUnd(desiredLocale);
        int suppIndex = getBestSuppIndex(desiredLSR, null);
        return makeResult(desiredLocale, (LocaleLsrIterator) null, suppIndex);
    }

    public Result getBestLocaleResult(Iterable<Locale> desiredLocales) {
        Iterator<Locale> desiredIter = desiredLocales.iterator();
        if (!desiredIter.hasNext()) {
            return defaultResult();
        }
        LocaleLsrIterator lsrIter = new LocaleLsrIterator(desiredIter);
        LSR desiredLSR = lsrIter.next();
        int suppIndex = getBestSuppIndex(desiredLSR, lsrIter);
        return makeResult((Locale) null, lsrIter, suppIndex);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        r3 = r12.supportedIndexes[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getBestSuppIndex(android.icu.impl.locale.LSR r13, android.icu.util.LocaleMatcher.LsrIterator r14) {
        /*
            r12 = this;
            r0 = 0
            r1 = -1
            r2 = 0
            int r3 = r12.thresholdDistance
            int r3 = android.icu.impl.locale.LocaleDistance.shiftDistance(r3)
        L9:
            java.util.Map<android.icu.impl.locale.LSR, java.lang.Integer> r4 = r12.supportedLsrToIndex
            java.lang.Object r4 = r4.get(r13)
            r11 = r4
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto L1e
            int r4 = r11.intValue()
            if (r14 == 0) goto L1d
            r14.rememberCurrent(r0)
        L1d:
            return r4
        L1e:
            android.icu.impl.locale.LocaleDistance r4 = android.icu.impl.locale.LocaleDistance.INSTANCE
            android.icu.impl.locale.LSR[] r6 = r12.supportedLSRs
            int r7 = r12.supportedLSRsLength
            android.icu.util.LocaleMatcher$FavorSubtag r9 = r12.favorSubtag
            android.icu.util.LocaleMatcher$Direction r10 = r12.direction
            r5 = r13
            r8 = r3
            int r4 = r4.getBestIndexAndDistance(r5, r6, r7, r8, r9, r10)
            if (r4 < 0) goto L3d
            int r3 = android.icu.impl.locale.LocaleDistance.getShiftedDistance(r4)
            if (r14 == 0) goto L39
            r14.rememberCurrent(r0)
        L39:
            int r1 = android.icu.impl.locale.LocaleDistance.getIndex(r4)
        L3d:
            int r5 = r12.demotionPerDesiredLocale
            int r5 = android.icu.impl.locale.LocaleDistance.shiftDistance(r5)
            int r5 = r3 - r5
            r3 = r5
            if (r5 > 0) goto L49
            goto L5d
        L49:
            if (r14 == 0) goto L5d
            boolean r5 = r14.hasNext()
            if (r5 != 0) goto L52
            goto L5d
        L52:
            java.lang.Object r5 = r14.next()
            r13 = r5
            android.icu.impl.locale.LSR r13 = (android.icu.impl.locale.LSR) r13
            int r0 = r0 + 1
            goto L9
        L5d:
            if (r1 >= 0) goto L61
            r3 = -1
            return r3
        L61:
            int[] r3 = r12.supportedIndexes
            r3 = r3[r1]
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.LocaleMatcher.getBestSuppIndex(android.icu.impl.locale.LSR, android.icu.util.LocaleMatcher$LsrIterator):int");
    }

    public boolean isMatch(Locale desired, Locale supported) {
        int indexAndDistance = LocaleDistance.INSTANCE.getBestIndexAndDistance(getMaximalLsrOrUnd(desired), new LSR[]{getMaximalLsrOrUnd(supported)}, 1, LocaleDistance.shiftDistance(this.thresholdDistance), this.favorSubtag, this.direction);
        return indexAndDistance >= 0;
    }

    public boolean isMatch(ULocale desired, ULocale supported) {
        int indexAndDistance = LocaleDistance.INSTANCE.getBestIndexAndDistance(getMaximalLsrOrUnd(desired), new LSR[]{getMaximalLsrOrUnd(supported)}, 1, LocaleDistance.shiftDistance(this.thresholdDistance), this.favorSubtag, this.direction);
        return indexAndDistance >= 0;
    }

    @Deprecated
    public double match(ULocale desired, ULocale desiredMax, ULocale supported, ULocale supportedMax) {
        int indexAndDistance = LocaleDistance.INSTANCE.getBestIndexAndDistance(getMaximalLsrOrUnd(desired), new LSR[]{getMaximalLsrOrUnd(supported)}, 1, LocaleDistance.shiftDistance(this.thresholdDistance), this.favorSubtag, this.direction);
        double distance = LocaleDistance.getDistanceDouble(indexAndDistance);
        return (100.0d - distance) / 100.0d;
    }

    public ULocale canonicalize(ULocale locale) {
        return LikelySubtags.INSTANCE.canonicalize(locale);
    }

    public String toString() {
        StringBuilder s = new StringBuilder().append("{LocaleMatcher");
        if (this.supportedLSRsLength > 0) {
            s.append(" supportedLSRs={").append(this.supportedLSRs[0]);
            for (int i = 1; i < this.supportedLSRsLength; i++) {
                s.append(", ").append(this.supportedLSRs[i]);
            }
            s.append('}');
        }
        s.append(" default=").append(this.defaultULocale);
        if (this.favorSubtag != null) {
            s.append(" favor=").append(this.favorSubtag);
        }
        if (this.direction != null) {
            s.append(" direction=").append(this.direction);
        }
        if (this.thresholdDistance >= 0) {
            s.append(String.format(" threshold=%d", Integer.valueOf(this.thresholdDistance)));
        }
        s.append(String.format(" demotion=%d", Integer.valueOf(this.demotionPerDesiredLocale)));
        return s.append('}').toString();
    }
}
