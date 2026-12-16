package android.icu.impl.units;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.IllegalIcuArgumentException;
import android.icu.impl.UResource;
import android.icu.impl.number.Padder;
import android.icu.impl.units.MeasureUnitImpl;
import android.icu.impl.units.UnitsConverter;
import android.icu.impl.units.UnitsData;
import android.icu.util.MeasureUnit;
import android.icu.util.UResourceBundle;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ConversionRates {
    private HashMap<String, ConversionRateInfo> mapToConversionRate;

    public ConversionRates() {
        ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "units");
        ConversionRatesSink sink = new ConversionRatesSink();
        resource.getAllItemsWithFallback(UnitsData.Constants.CONVERSION_UNIT_TABLE_NAME, sink);
        this.mapToConversionRate = sink.getMapToConversionRate();
    }

    private UnitsConverter.Factor getFactorToBase(SingleUnitImpl singleUnit) {
        int power = singleUnit.getDimensionality();
        MeasureUnit.MeasurePrefix unitPrefix = singleUnit.getPrefix();
        UnitsConverter.Factor result = UnitsConverter.Factor.processFactor(this.mapToConversionRate.get(singleUnit.getSimpleUnitID()).getConversionRate());
        return result.applyPrefix(unitPrefix).power(power);
    }

    public UnitsConverter.Factor getFactorToBase(MeasureUnitImpl measureUnit) {
        UnitsConverter.Factor result = new UnitsConverter.Factor();
        Iterator<SingleUnitImpl> it = measureUnit.getSingleUnits().iterator();
        while (it.hasNext()) {
            SingleUnitImpl singleUnit = it.next();
            result = result.multiply(getFactorToBase(singleUnit));
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BigDecimal getOffset(MeasureUnitImpl source, MeasureUnitImpl target, UnitsConverter.Factor sourceToBase, UnitsConverter.Factor targetToBase, UnitsConverter.Convertibility convertibility) {
        if (convertibility != UnitsConverter.Convertibility.CONVERTIBLE) {
            return BigDecimal.valueOf(0L);
        }
        if (!checkSimpleUnit(source) || !checkSimpleUnit(target)) {
            return BigDecimal.valueOf(0L);
        }
        String sourceSimpleIdentifier = source.getSingleUnits().get(0).getSimpleUnitID();
        String targetSimpleIdentifier = target.getSingleUnits().get(0).getSimpleUnitID();
        BigDecimal sourceOffset = this.mapToConversionRate.get(sourceSimpleIdentifier).getOffset();
        BigDecimal targetOffset = this.mapToConversionRate.get(targetSimpleIdentifier).getOffset();
        return sourceOffset.subtract(targetOffset).divide(targetToBase.getConversionRate(), MathContext.DECIMAL128);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getSpecialMappingName(MeasureUnitImpl simpleUnit) {
        if (!checkSimpleUnit(simpleUnit)) {
            return null;
        }
        String simpleIdentifier = simpleUnit.getSingleUnits().get(0).getSimpleUnitID();
        return this.mapToConversionRate.get(simpleIdentifier).getSpecialMappingName();
    }

    public MeasureUnitImpl extractCompoundBaseUnit(MeasureUnitImpl measureUnit) {
        ArrayList<SingleUnitImpl> baseUnits = extractBaseUnits(measureUnit);
        MeasureUnitImpl result = new MeasureUnitImpl();
        Iterator<SingleUnitImpl> it = baseUnits.iterator();
        while (it.hasNext()) {
            SingleUnitImpl baseUnit = it.next();
            result.appendSingleUnit(baseUnit);
        }
        return result;
    }

    public ArrayList<SingleUnitImpl> extractBaseUnits(MeasureUnitImpl measureUnitImpl) {
        ArrayList<SingleUnitImpl> result = new ArrayList<>();
        ArrayList<SingleUnitImpl> singleUnits = measureUnitImpl.getSingleUnits();
        Iterator<SingleUnitImpl> it = singleUnits.iterator();
        while (it.hasNext()) {
            SingleUnitImpl singleUnit = it.next();
            result.addAll(extractBaseUnits(singleUnit));
        }
        return result;
    }

    public ArrayList<SingleUnitImpl> extractBaseUnits(SingleUnitImpl singleUnit) {
        String target = this.mapToConversionRate.get(singleUnit.getSimpleUnitID()).getTarget();
        MeasureUnitImpl targetImpl = MeasureUnitImpl.UnitsParser.parseForIdentifier(target);
        targetImpl.applyDimensionality(singleUnit.getDimensionality());
        return targetImpl.getSingleUnits();
    }

    public String extractSystems(SingleUnitImpl singleUnit) {
        return this.mapToConversionRate.get(singleUnit.getSimpleUnitID()).getSystems();
    }

    private boolean checkSimpleUnit(MeasureUnitImpl measureUnitImpl) {
        if (measureUnitImpl.getComplexity() != MeasureUnit.Complexity.SINGLE) {
            return false;
        }
        SingleUnitImpl singleUnit = measureUnitImpl.getSingleUnits().get(0);
        return singleUnit.getPrefix() == MeasureUnit.MeasurePrefix.ONE && singleUnit.getDimensionality() == 1;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ConversionRatesSink extends UResource.Sink {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private HashMap<String, ConversionRateInfo> mapToConversionRate = new HashMap<>();

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Key key2 = key;
            UResource.Value value2 = value;
            UResource.Table conversionRateTable = value.getTable();
            int i = 0;
            while (conversionRateTable.getKeyAndValue(i, key2, value2)) {
                String simpleUnit = key.toString();
                UResource.Table simpleUnitConversionInfo = value.getTable();
                String target = null;
                String factor = null;
                String offset = "0";
                String special = null;
                String systems = null;
                for (int j = 0; simpleUnitConversionInfo.getKeyAndValue(j, key2, value2); j++) {
                    String keyString = key.toString();
                    String valueString = value.toString().replaceAll(Padder.FALLBACK_PADDING_STRING, "");
                    if ("target".equals(keyString)) {
                        target = valueString;
                    } else if ("factor".equals(keyString)) {
                        factor = valueString;
                    } else if ("offset".equals(keyString)) {
                        offset = valueString;
                    } else if ("special".equals(keyString)) {
                        special = valueString;
                    } else if ("systems".equals(keyString)) {
                        systems = value.toString();
                    }
                }
                this.mapToConversionRate.put(simpleUnit, new ConversionRateInfo(simpleUnit, target, factor, offset, special, systems));
                i++;
                key2 = key;
                value2 = value;
            }
        }

        public HashMap<String, ConversionRateInfo> getMapToConversionRate() {
            return this.mapToConversionRate;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ConversionRateInfo {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final String conversionRate;
        private final BigDecimal offset;
        private final String simpleUnit;
        private final String specialMappingName;
        private final String systems;
        private final String target;

        public ConversionRateInfo(String simpleUnit, String target, String conversionRate, String offset, String special, String systems) {
            this.simpleUnit = simpleUnit;
            this.target = target;
            this.conversionRate = conversionRate;
            this.offset = forNumberWithDivision(offset);
            this.specialMappingName = special;
            this.systems = systems;
        }

        private static BigDecimal forNumberWithDivision(String numberWithDivision) {
            String[] numbers = numberWithDivision.split("/");
            if (numbers.length == 1) {
                return new BigDecimal(numbers[0]);
            }
            return new BigDecimal(numbers[0]).divide(new BigDecimal(numbers[1]), MathContext.DECIMAL128);
        }

        public String getTarget() {
            return this.target;
        }

        public BigDecimal getOffset() {
            return this.offset;
        }

        public String getConversionRate() {
            if (this.conversionRate == null) {
                throw new IllegalIcuArgumentException("trying to use a null conversion rate (for special?)");
            }
            return this.conversionRate;
        }

        public String getSpecialMappingName() {
            return this.specialMappingName;
        }

        public String getSystems() {
            return this.systems;
        }
    }
}
