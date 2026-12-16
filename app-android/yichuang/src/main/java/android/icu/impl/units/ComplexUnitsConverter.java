package android.icu.impl.units;

import android.icu.impl.number.DecimalQuantity;
import android.icu.impl.number.DecimalQuantity_DualStorageBCD;
import android.icu.impl.units.MeasureUnitImpl;
import android.icu.number.Precision;
import android.icu.util.Measure;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ComplexUnitsConverter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final BigDecimal EPSILON = BigDecimal.valueOf(Math.ulp(1.0d));
    public static final BigDecimal EPSILON_MULTIPLIER = BigDecimal.valueOf(1L).add(EPSILON);
    private MeasureUnitImpl inputUnit_;
    public ArrayList<UnitsConverter> unitsConverters_;
    public List<MeasureUnitImpl.MeasureUnitImplWithIndex> units_;

    public ComplexUnitsConverter(MeasureUnitImpl targetUnit, ConversionRates conversionRates) {
        this.units_ = targetUnit.extractIndividualUnitsWithIndices();
        this.inputUnit_ = this.units_.get(0).unitImpl;
        MeasureUnitImpl.MeasureUnitImplComparator comparator = new MeasureUnitImpl.MeasureUnitImplComparator(conversionRates);
        for (MeasureUnitImpl.MeasureUnitImplWithIndex unitWithIndex : this.units_) {
            if (comparator.compare(unitWithIndex.unitImpl, this.inputUnit_) > 0) {
                this.inputUnit_ = unitWithIndex.unitImpl;
            }
        }
        init(conversionRates);
    }

    public ComplexUnitsConverter(String inputUnitIdentifier, String outputUnitsIdentifier) {
        this(MeasureUnitImpl.forIdentifier(inputUnitIdentifier), MeasureUnitImpl.forIdentifier(outputUnitsIdentifier), new ConversionRates());
    }

    public ComplexUnitsConverter(MeasureUnitImpl inputUnit, MeasureUnitImpl outputUnits, ConversionRates conversionRates) {
        this.inputUnit_ = inputUnit;
        this.units_ = outputUnits.extractIndividualUnitsWithIndices();
        init(conversionRates);
    }

    private void init(ConversionRates conversionRates) {
        Collections.sort(this.units_, Collections.reverseOrder(new MeasureUnitImpl.MeasureUnitImplWithIndexComparator(conversionRates)));
        this.unitsConverters_ = new ArrayList<>();
        int n = this.units_.size();
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                this.unitsConverters_.add(new UnitsConverter(this.inputUnit_, this.units_.get(i).unitImpl, conversionRates));
            } else {
                this.unitsConverters_.add(new UnitsConverter(this.units_.get(i - 1).unitImpl, this.units_.get(i).unitImpl, conversionRates));
            }
        }
    }

    public boolean greaterThanOrEqual(BigDecimal quantity, BigDecimal limit) {
        return this.unitsConverters_.get(0).convert(quantity).multiply(EPSILON_MULTIPLIER).compareTo(limit) >= 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ComplexConverterResult {
        public final int indexOfQuantity;
        public final List<Measure> measures;

        ComplexConverterResult(int indexOfQuantity, List<Measure> measures) {
            this.indexOfQuantity = indexOfQuantity;
            this.measures = measures;
        }
    }

    public ComplexConverterResult convert(BigDecimal quantity, Precision rounder) {
        BigInteger sign = BigInteger.ONE;
        if (quantity.compareTo(BigDecimal.ZERO) < 0 && this.unitsConverters_.size() > 1) {
            quantity = quantity.abs();
            sign = sign.negate();
        }
        List<BigInteger> intValues = new ArrayList<>(this.unitsConverters_.size() - 1);
        int n = this.unitsConverters_.size();
        for (int i = 0; i < n; i++) {
            quantity = this.unitsConverters_.get(i).convert(quantity);
            if (i < n - 1) {
                BigInteger flooredQuantity = quantity.multiply(EPSILON_MULTIPLIER).setScale(0, RoundingMode.FLOOR).toBigInteger();
                intValues.add(flooredQuantity);
                BigDecimal remainder = quantity.subtract(BigDecimal.valueOf(flooredQuantity.longValue()));
                if (remainder.compareTo(BigDecimal.ZERO) == -1) {
                    quantity = BigDecimal.ZERO;
                } else {
                    quantity = remainder;
                }
            }
        }
        BigDecimal quantity2 = applyRounder(intValues, quantity, rounder);
        List<Measure> measures = new ArrayList<>(this.unitsConverters_.size());
        for (int i2 = 0; i2 < this.unitsConverters_.size(); i2++) {
            measures.add(null);
        }
        int indexOfQuantity = -1;
        int n2 = this.unitsConverters_.size();
        for (int i3 = 0; i3 < n2; i3++) {
            if (i3 < n2 - 1) {
                Measure measure = new Measure(intValues.get(i3).multiply(sign), this.units_.get(i3).unitImpl.build());
                measures.set(this.units_.get(i3).index, measure);
            } else {
                indexOfQuantity = this.units_.get(i3).index;
                Measure measure2 = new Measure(quantity2.multiply(BigDecimal.valueOf(sign.longValue())), this.units_.get(i3).unitImpl.build());
                measures.set(indexOfQuantity, measure2);
            }
        }
        return new ComplexConverterResult(indexOfQuantity, measures);
    }

    private BigDecimal applyRounder(List<BigInteger> intValues, BigDecimal quantity, Precision rounder) {
        if (rounder == null) {
            return quantity;
        }
        DecimalQuantity quantityBCD = new DecimalQuantity_DualStorageBCD(quantity);
        rounder.apply(quantityBCD);
        BigDecimal quantity2 = quantityBCD.toBigDecimal();
        if (intValues.size() == 0) {
            return quantity2;
        }
        int lastIndex = this.unitsConverters_.size() - 1;
        BigDecimal carry = this.unitsConverters_.get(lastIndex).convertInverse(quantity2).multiply(EPSILON_MULTIPLIER).setScale(0, RoundingMode.FLOOR);
        if (carry.compareTo(BigDecimal.ZERO) <= 0) {
            return quantity2;
        }
        BigDecimal quantity3 = quantity2.subtract(this.unitsConverters_.get(lastIndex).convert(carry));
        intValues.set(lastIndex - 1, intValues.get(lastIndex - 1).add(carry.toBigInteger()));
        for (int j = lastIndex - 1; j > 0; j--) {
            BigDecimal carry2 = this.unitsConverters_.get(j).convertInverse(BigDecimal.valueOf(intValues.get(j).longValue())).multiply(EPSILON_MULTIPLIER).setScale(0, RoundingMode.FLOOR);
            if (carry2.compareTo(BigDecimal.ZERO) <= 0) {
                break;
            }
            intValues.set(j, intValues.get(j).subtract(this.unitsConverters_.get(j).convert(carry2).toBigInteger()));
            intValues.set(j - 1, intValues.get(j - 1).add(carry2.toBigInteger()));
        }
        return quantity3;
    }

    public String toString() {
        return "ComplexUnitsConverter [unitsConverters_=" + this.unitsConverters_ + ", units_=" + this.units_ + "]";
    }
}
