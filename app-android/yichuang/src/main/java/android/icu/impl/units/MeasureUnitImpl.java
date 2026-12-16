package android.icu.impl.units;

import android.icu.impl.locale.LanguageTag;
import android.icu.util.BytesTrie;
import android.icu.util.CharsTrie;
import android.icu.util.CharsTrieBuilder;
import android.icu.util.ICUCloneNotSupportedException;
import android.icu.util.MeasureUnit;
import android.icu.util.StringTrieBuilder;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MeasureUnitImpl {
    private MeasureUnit.Complexity complexity;
    private String identifier;
    private final ArrayList<SingleUnitImpl> singleUnits;

    public MeasureUnitImpl() {
        this.identifier = null;
        this.complexity = MeasureUnit.Complexity.SINGLE;
        this.singleUnits = new ArrayList<>();
    }

    public MeasureUnitImpl(SingleUnitImpl singleUnit) {
        this();
        appendSingleUnit(singleUnit);
    }

    public static MeasureUnitImpl forIdentifier(String identifier) {
        return UnitsParser.parseForIdentifier(identifier);
    }

    public static MeasureUnitImpl forCurrencyCode(String currencyCode) {
        MeasureUnitImpl result = new MeasureUnitImpl();
        result.identifier = currencyCode;
        return result;
    }

    public MeasureUnitImpl copy() {
        MeasureUnitImpl result = new MeasureUnitImpl();
        result.complexity = this.complexity;
        result.identifier = this.identifier;
        Iterator<SingleUnitImpl> it = this.singleUnits.iterator();
        while (it.hasNext()) {
            SingleUnitImpl singleUnit = it.next();
            result.singleUnits.add(singleUnit.copy());
        }
        return result;
    }

    public MeasureUnitImpl copyAndSimplify() {
        MeasureUnitImpl result = new MeasureUnitImpl();
        Iterator<SingleUnitImpl> it = getSingleUnits().iterator();
        while (it.hasNext()) {
            SingleUnitImpl singleUnit = it.next();
            boolean unitExist = false;
            Iterator<SingleUnitImpl> it2 = result.getSingleUnits().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                SingleUnitImpl resultSingleUnit = it2.next();
                if (resultSingleUnit.getSimpleUnitID().compareTo(singleUnit.getSimpleUnitID()) == 0 && resultSingleUnit.getPrefix().getIdentifier().compareTo(singleUnit.getPrefix().getIdentifier()) == 0) {
                    unitExist = true;
                    resultSingleUnit.setDimensionality(resultSingleUnit.getDimensionality() + singleUnit.getDimensionality());
                    break;
                }
            }
            if (!unitExist) {
                result.appendSingleUnit(singleUnit);
            }
        }
        return result;
    }

    public ArrayList<SingleUnitImpl> getSingleUnits() {
        return this.singleUnits;
    }

    public void takeReciprocal() {
        this.identifier = null;
        Iterator<SingleUnitImpl> it = this.singleUnits.iterator();
        while (it.hasNext()) {
            SingleUnitImpl singleUnit = it.next();
            singleUnit.setDimensionality(singleUnit.getDimensionality() * (-1));
        }
    }

    public ArrayList<MeasureUnitImplWithIndex> extractIndividualUnitsWithIndices() {
        ArrayList<MeasureUnitImplWithIndex> result = new ArrayList<>();
        if (getComplexity() == MeasureUnit.Complexity.MIXED) {
            int i = 0;
            Iterator<SingleUnitImpl> it = getSingleUnits().iterator();
            while (it.hasNext()) {
                SingleUnitImpl singleUnit = it.next();
                result.add(new MeasureUnitImplWithIndex(i, new MeasureUnitImpl(singleUnit)));
                i++;
            }
            return result;
        }
        result.add(new MeasureUnitImplWithIndex(0, copy()));
        return result;
    }

    public void applyDimensionality(int dimensionality) {
        Iterator<SingleUnitImpl> it = this.singleUnits.iterator();
        while (it.hasNext()) {
            SingleUnitImpl singleUnit = it.next();
            singleUnit.setDimensionality(singleUnit.getDimensionality() * dimensionality);
        }
    }

    public boolean appendSingleUnit(SingleUnitImpl singleUnit) {
        this.identifier = null;
        if (singleUnit == null) {
            return false;
        }
        SingleUnitImpl oldUnit = null;
        Iterator<SingleUnitImpl> it = this.singleUnits.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SingleUnitImpl candidate = it.next();
            if (candidate.isCompatibleWith(singleUnit)) {
                oldUnit = candidate;
                break;
            }
        }
        if (oldUnit != null) {
            oldUnit.setDimensionality(oldUnit.getDimensionality() + singleUnit.getDimensionality());
            return false;
        }
        this.singleUnits.add(singleUnit.copy());
        if (this.singleUnits.size() > 1 && this.complexity == MeasureUnit.Complexity.SINGLE) {
            setComplexity(MeasureUnit.Complexity.COMPOUND);
        }
        return true;
    }

    public MeasureUnit build() {
        return MeasureUnit.fromMeasureUnitImpl(this);
    }

    public SingleUnitImpl getSingleUnitImpl() {
        if (this.singleUnits.size() == 0) {
            return new SingleUnitImpl();
        }
        if (this.singleUnits.size() == 1) {
            return this.singleUnits.get(0).copy();
        }
        throw new UnsupportedOperationException();
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public MeasureUnit.Complexity getComplexity() {
        return this.complexity;
    }

    public void setComplexity(MeasureUnit.Complexity complexity) {
        this.complexity = complexity;
    }

    public void serialize() {
        if (getSingleUnits().size() == 0) {
            return;
        }
        if (this.complexity == MeasureUnit.Complexity.COMPOUND) {
            Collections.sort(getSingleUnits(), new SingleUnitComparator());
        }
        StringBuilder result = new StringBuilder();
        boolean beforePer = true;
        boolean firstTimeNegativeDimension = false;
        Iterator<SingleUnitImpl> it = getSingleUnits().iterator();
        while (it.hasNext()) {
            SingleUnitImpl singleUnit = it.next();
            if (beforePer && singleUnit.getDimensionality() < 0) {
                beforePer = false;
                firstTimeNegativeDimension = true;
            } else if (singleUnit.getDimensionality() < 0) {
                firstTimeNegativeDimension = false;
            }
            if (getComplexity() == MeasureUnit.Complexity.MIXED) {
                if (result.length() != 0) {
                    result.append("-and-");
                }
            } else if (firstTimeNegativeDimension) {
                if (result.length() == 0) {
                    result.append("per-");
                } else {
                    result.append("-per-");
                }
            } else if (result.length() != 0) {
                result.append(LanguageTag.SEP);
            }
            result.append(singleUnit.getNeutralIdentifier());
        }
        this.identifier = result.toString();
    }

    public String toString() {
        return "MeasureUnitImpl [" + build().getIdentifier() + "]";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum CompoundPart {
        PER(0),
        TIMES(1),
        AND(2);

        private final int index;

        CompoundPart(int index) {
            this.index = index;
        }

        public static CompoundPart getCompoundPartFromTrieIndex(int trieIndex) {
            int index = trieIndex - 128;
            switch (index) {
                case 0:
                    return PER;
                case 1:
                    return TIMES;
                case 2:
                    return AND;
                default:
                    throw new AssertionError("CompoundPart index must be 0, 1 or 2");
            }
        }

        public int getTrieIndex() {
            return this.index + 128;
        }

        public int getValue() {
            return this.index;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum PowerPart {
        P2(2),
        P3(3),
        P4(4),
        P5(5),
        P6(6),
        P7(7),
        P8(8),
        P9(9),
        P10(10),
        P11(11),
        P12(12),
        P13(13),
        P14(14),
        P15(15);

        private final int power;

        PowerPart(int power) {
            this.power = power;
        }

        public static int getPowerFromTrieIndex(int trieIndex) {
            return trieIndex - 256;
        }

        public int getTrieIndex() {
            return this.power + 256;
        }

        public int getValue() {
            return this.power;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum InitialCompoundPart {
        INITIAL_COMPOUND_PART_PER(0);

        private final int index;

        InitialCompoundPart(int powerIndex) {
            this.index = powerIndex;
        }

        public static InitialCompoundPart getInitialCompoundPartFromTrieIndex(int trieIndex) {
            int index = trieIndex - 192;
            if (index == 0) {
                return INITIAL_COMPOUND_PART_PER;
            }
            throw new IllegalArgumentException("Incorrect trieIndex");
        }

        public int getTrieIndex() {
            return this.index + 192;
        }

        public int getValue() {
            return this.index;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class MeasureUnitImplWithIndex {
        int index;
        MeasureUnitImpl unitImpl;

        MeasureUnitImplWithIndex(int index, MeasureUnitImpl unitImpl) {
            this.index = index;
            this.unitImpl = unitImpl;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class UnitsParser {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static MeasureUnit.MeasurePrefix[] measurePrefixValues = MeasureUnit.MeasurePrefix.values();
        private static volatile CharsTrie savedTrie;
        private final String fSource;
        private final CharsTrie trie;
        private int fIndex = 0;
        private boolean fAfterPer = false;
        private boolean fSawAnd = false;

        static {
            savedTrie = null;
            CharsTrieBuilder trieBuilder = new CharsTrieBuilder();
            for (MeasureUnit.MeasurePrefix unitPrefix : measurePrefixValues) {
                trieBuilder.add(unitPrefix.getIdentifier(), getTrieIndexForPrefix(unitPrefix));
            }
            trieBuilder.add("-per-", CompoundPart.PER.getTrieIndex());
            trieBuilder.add(LanguageTag.SEP, CompoundPart.TIMES.getTrieIndex());
            trieBuilder.add("-and-", CompoundPart.AND.getTrieIndex());
            trieBuilder.add("per-", InitialCompoundPart.INITIAL_COMPOUND_PART_PER.getTrieIndex());
            trieBuilder.add("square-", PowerPart.P2.getTrieIndex());
            trieBuilder.add("cubic-", PowerPart.P3.getTrieIndex());
            trieBuilder.add("pow2-", PowerPart.P2.getTrieIndex());
            trieBuilder.add("pow3-", PowerPart.P3.getTrieIndex());
            trieBuilder.add("pow4-", PowerPart.P4.getTrieIndex());
            trieBuilder.add("pow5-", PowerPart.P5.getTrieIndex());
            trieBuilder.add("pow6-", PowerPart.P6.getTrieIndex());
            trieBuilder.add("pow7-", PowerPart.P7.getTrieIndex());
            trieBuilder.add("pow8-", PowerPart.P8.getTrieIndex());
            trieBuilder.add("pow9-", PowerPart.P9.getTrieIndex());
            trieBuilder.add("pow10-", PowerPart.P10.getTrieIndex());
            trieBuilder.add("pow11-", PowerPart.P11.getTrieIndex());
            trieBuilder.add("pow12-", PowerPart.P12.getTrieIndex());
            trieBuilder.add("pow13-", PowerPart.P13.getTrieIndex());
            trieBuilder.add("pow14-", PowerPart.P14.getTrieIndex());
            trieBuilder.add("pow15-", PowerPart.P15.getTrieIndex());
            String[] simpleUnits = UnitsData.getSimpleUnits();
            for (int i = 0; i < simpleUnits.length; i++) {
                trieBuilder.add(simpleUnits[i], i + 512);
            }
            savedTrie = trieBuilder.build(StringTrieBuilder.Option.FAST);
        }

        private UnitsParser(String identifier) {
            this.fSource = identifier;
            try {
                this.trie = savedTrie.m428clone();
            } catch (CloneNotSupportedException e) {
                throw new ICUCloneNotSupportedException();
            }
        }

        public static MeasureUnitImpl parseForIdentifier(String identifier) {
            if (identifier == null || identifier.isEmpty()) {
                return null;
            }
            UnitsParser parser = new UnitsParser(identifier);
            return parser.parse();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static MeasureUnit.MeasurePrefix getPrefixFromTrieIndex(int trieIndex) {
            return measurePrefixValues[trieIndex - 64];
        }

        private static int getTrieIndexForPrefix(MeasureUnit.MeasurePrefix prefix) {
            return prefix.ordinal() + 64;
        }

        private MeasureUnitImpl parse() {
            MeasureUnitImpl result = new MeasureUnitImpl();
            if (this.fSource.isEmpty()) {
                return null;
            }
            while (hasNext()) {
                this.fSawAnd = false;
                SingleUnitImpl singleUnit = nextSingleUnit();
                boolean added = result.appendSingleUnit(singleUnit);
                if (this.fSawAnd && !added) {
                    throw new IllegalArgumentException("Two similar units are not allowed in a mixed unit.");
                }
                if (result.singleUnits.size() >= 2) {
                    MeasureUnit.Complexity complexity = this.fSawAnd ? MeasureUnit.Complexity.MIXED : MeasureUnit.Complexity.COMPOUND;
                    if (result.getSingleUnits().size() == 2) {
                        result.setComplexity(complexity);
                    } else if (result.getComplexity() != complexity) {
                        throw new IllegalArgumentException("Can't have mixed compound units");
                    }
                }
            }
            return result;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:38:0x003c. Please report as an issue. */
        private SingleUnitImpl nextSingleUnit() {
            SingleUnitImpl result = new SingleUnitImpl();
            int state = 0;
            boolean atStart = this.fIndex == 0;
            Token token = nextToken();
            if (atStart) {
                if (token.getType() == Token.Type.TYPE_INITIAL_COMPOUND_PART) {
                    this.fAfterPer = true;
                    result.setDimensionality(-1);
                    token = nextToken();
                }
            } else {
                if (token.getType() != Token.Type.TYPE_COMPOUND_PART) {
                    throw new IllegalArgumentException("token type must be TYPE_COMPOUND_PART");
                }
                CompoundPart compoundPart = CompoundPart.getCompoundPartFromTrieIndex(token.getMatch());
                switch (compoundPart) {
                    case PER:
                        if (this.fSawAnd) {
                            throw new IllegalArgumentException("Mixed compound units not yet supported");
                        }
                        this.fAfterPer = true;
                        result.setDimensionality(-1);
                        token = nextToken();
                        break;
                    case TIMES:
                        if (this.fAfterPer) {
                            result.setDimensionality(-1);
                        }
                        token = nextToken();
                        break;
                    case AND:
                        if (this.fAfterPer) {
                            throw new IllegalArgumentException("Can't start with \"-and-\", and mixed compound units");
                        }
                        this.fSawAnd = true;
                        token = nextToken();
                        break;
                    default:
                        token = nextToken();
                        break;
                }
            }
            while (true) {
                switch (token.getType().ordinal()) {
                    case 1:
                        if (state > 1) {
                            throw new IllegalArgumentException();
                        }
                        result.setPrefix(token.getPrefix());
                        state = 2;
                        break;
                    case 2:
                    case 3:
                    default:
                        throw new IllegalArgumentException();
                    case 4:
                        if (state > 0) {
                            throw new IllegalArgumentException();
                        }
                        result.setDimensionality(result.getDimensionality() * token.getPower());
                        state = 1;
                        break;
                    case 5:
                        result.setSimpleUnit(token.getSimpleUnitIndex(), UnitsData.getSimpleUnits());
                        return result;
                }
                if (!hasNext()) {
                    throw new IllegalArgumentException("We ran out of tokens before finding a complete single unit.");
                }
                token = nextToken();
            }
        }

        private boolean hasNext() {
            return this.fIndex < this.fSource.length();
        }

        private Token nextToken() {
            this.trie.reset();
            int match = -1;
            int previ = -1;
            while (this.fIndex < this.fSource.length()) {
                CharsTrie charsTrie = this.trie;
                String str = this.fSource;
                int i = this.fIndex;
                this.fIndex = i + 1;
                BytesTrie.Result result = charsTrie.next(str.charAt(i));
                if (result == BytesTrie.Result.NO_MATCH) {
                    break;
                }
                if (result != BytesTrie.Result.NO_VALUE) {
                    match = this.trie.getValue();
                    previ = this.fIndex;
                    if (result == BytesTrie.Result.FINAL_VALUE) {
                        break;
                    }
                    if (result != BytesTrie.Result.INTERMEDIATE_VALUE) {
                        throw new IllegalArgumentException("result must has an intermediate value");
                    }
                }
            }
            if (match < 0) {
                throw new IllegalArgumentException("Encountered unknown token starting at index " + previ);
            }
            this.fIndex = previ;
            return new Token(match);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        public static class Token {
            static final /* synthetic */ boolean $assertionsDisabled = false;
            private final int fMatch;
            private final Type type;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
            public enum Type {
                TYPE_UNDEFINED,
                TYPE_PREFIX,
                TYPE_COMPOUND_PART,
                TYPE_INITIAL_COMPOUND_PART,
                TYPE_POWER_PART,
                TYPE_SIMPLE_UNIT
            }

            public Token(int fMatch) {
                this.fMatch = fMatch;
                this.type = calculateType(fMatch);
            }

            public Type getType() {
                return this.type;
            }

            public MeasureUnit.MeasurePrefix getPrefix() {
                return UnitsParser.getPrefixFromTrieIndex(this.fMatch);
            }

            public int getMatch() {
                return this.fMatch;
            }

            public InitialCompoundPart getInitialCompoundPart() {
                return InitialCompoundPart.getInitialCompoundPartFromTrieIndex(this.fMatch);
            }

            public int getPower() {
                return PowerPart.getPowerFromTrieIndex(this.fMatch);
            }

            public int getSimpleUnitIndex() {
                return this.fMatch - 512;
            }

            private Type calculateType(int fMatch) {
                if (fMatch <= 0) {
                    throw new AssertionError("fMatch must have a positive value");
                }
                if (fMatch < 128) {
                    return Type.TYPE_PREFIX;
                }
                if (fMatch < 192) {
                    return Type.TYPE_COMPOUND_PART;
                }
                if (fMatch < 256) {
                    return Type.TYPE_INITIAL_COMPOUND_PART;
                }
                if (fMatch < 512) {
                    return Type.TYPE_POWER_PART;
                }
                return Type.TYPE_SIMPLE_UNIT;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class MeasureUnitImplComparator implements Comparator<MeasureUnitImpl> {
        private final ConversionRates conversionRates;

        public MeasureUnitImplComparator(ConversionRates conversionRates) {
            this.conversionRates = conversionRates;
        }

        @Override // java.util.Comparator
        public int compare(MeasureUnitImpl o1, MeasureUnitImpl o2) {
            String special1 = this.conversionRates.getSpecialMappingName(o1);
            String special2 = this.conversionRates.getSpecialMappingName(o2);
            if (special1 != null || special2 != null) {
                if (special1 == null) {
                    return -1;
                }
                if (special2 == null) {
                    return 1;
                }
                return special1.compareTo(special2);
            }
            BigDecimal factor1 = this.conversionRates.getFactorToBase(o1).getConversionRate();
            BigDecimal factor2 = this.conversionRates.getFactorToBase(o2).getConversionRate();
            return factor1.compareTo(factor2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    static class MeasureUnitImplWithIndexComparator implements Comparator<MeasureUnitImplWithIndex> {
        private MeasureUnitImplComparator measureUnitImplComparator;

        public MeasureUnitImplWithIndexComparator(ConversionRates conversionRates) {
            this.measureUnitImplComparator = new MeasureUnitImplComparator(conversionRates);
        }

        @Override // java.util.Comparator
        public int compare(MeasureUnitImplWithIndex o1, MeasureUnitImplWithIndex o2) {
            return this.measureUnitImplComparator.compare(o1.unitImpl, o2.unitImpl);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    static class SingleUnitComparator implements Comparator<SingleUnitImpl> {
        SingleUnitComparator() {
        }

        @Override // java.util.Comparator
        public int compare(SingleUnitImpl o1, SingleUnitImpl o2) {
            return o1.compareTo(o2);
        }
    }
}
