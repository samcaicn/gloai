package android.icu.impl.units;

import android.icu.impl.IllegalIcuArgumentException;
import android.icu.util.MeasureUnit;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UnitsConverter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final BigDecimal[] minMetersPerSecForBeaufort = {BigDecimal.valueOf(0.0d), BigDecimal.valueOf(0.3d), BigDecimal.valueOf(1.6d), BigDecimal.valueOf(3.4d), BigDecimal.valueOf(5.5d), BigDecimal.valueOf(8.0d), BigDecimal.valueOf(10.8d), BigDecimal.valueOf(13.9d), BigDecimal.valueOf(17.2d), BigDecimal.valueOf(20.8d), BigDecimal.valueOf(24.5d), BigDecimal.valueOf(28.5d), BigDecimal.valueOf(32.7d), BigDecimal.valueOf(36.9d), BigDecimal.valueOf(41.4d), BigDecimal.valueOf(46.1d), BigDecimal.valueOf(51.1d), BigDecimal.valueOf(55.8d), BigDecimal.valueOf(61.4d)};
    private BigDecimal conversionRate;
    private BigDecimal offset;
    private boolean reciprocal;
    private String specialSource;
    private String specialTarget;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ConversionInfo {
        public BigDecimal conversionRate;
        public BigDecimal offset;
        public boolean reciprocal;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum Convertibility {
        CONVERTIBLE,
        RECIPROCAL,
        UNCONVERTIBLE
    }

    public UnitsConverter(String sourceIdentifier, String targetIdentifier) {
        this(MeasureUnitImpl.forIdentifier(sourceIdentifier), MeasureUnitImpl.forIdentifier(targetIdentifier), new ConversionRates());
    }

    public UnitsConverter(MeasureUnitImpl source, MeasureUnitImpl target, ConversionRates conversionRates) {
        Convertibility convertibility = extractConvertibility(source, target, conversionRates);
        if (convertibility != Convertibility.CONVERTIBLE && convertibility != Convertibility.RECIPROCAL) {
            throw new IllegalIcuArgumentException("input units must be convertible or reciprocal");
        }
        this.specialSource = conversionRates.getSpecialMappingName(source);
        this.specialTarget = conversionRates.getSpecialMappingName(target);
        if (this.specialSource == null && this.specialTarget == null) {
            Factor sourceToBase = conversionRates.getFactorToBase(source);
            Factor targetToBase = conversionRates.getFactorToBase(target);
            if (convertibility == Convertibility.CONVERTIBLE) {
                this.conversionRate = sourceToBase.divide(targetToBase).getConversionRate();
            } else {
                this.conversionRate = sourceToBase.multiply(targetToBase).getConversionRate();
            }
            this.reciprocal = convertibility == Convertibility.RECIPROCAL;
            this.offset = conversionRates.getOffset(source, target, sourceToBase, targetToBase, convertibility);
            return;
        }
        this.reciprocal = false;
        this.offset = BigDecimal.ZERO;
        if (this.specialSource == null) {
            this.conversionRate = conversionRates.getFactorToBase(source).getConversionRate();
        } else if (this.specialTarget == null) {
            this.conversionRate = conversionRates.getFactorToBase(target).getConversionRate();
        } else {
            this.conversionRate = BigDecimal.ONE;
        }
    }

    public static Convertibility extractConvertibility(MeasureUnitImpl source, MeasureUnitImpl target, ConversionRates conversionRates) {
        ArrayList<SingleUnitImpl> sourceSingleUnits = conversionRates.extractBaseUnits(source);
        ArrayList<SingleUnitImpl> targetSingleUnits = conversionRates.extractBaseUnits(target);
        HashMap<String, Integer> dimensionMap = new HashMap<>();
        insertInMap(dimensionMap, sourceSingleUnits, 1);
        insertInMap(dimensionMap, targetSingleUnits, -1);
        if (areDimensionsZeroes(dimensionMap)) {
            return Convertibility.CONVERTIBLE;
        }
        insertInMap(dimensionMap, targetSingleUnits, 2);
        return areDimensionsZeroes(dimensionMap) ? Convertibility.RECIPROCAL : Convertibility.UNCONVERTIBLE;
    }

    private static void insertInMap(HashMap<String, Integer> dimensionMap, ArrayList<SingleUnitImpl> singleUnits, int multiplier) {
        Iterator<SingleUnitImpl> it = singleUnits.iterator();
        while (it.hasNext()) {
            SingleUnitImpl singleUnit = it.next();
            if (dimensionMap.containsKey(singleUnit.getSimpleUnitID())) {
                dimensionMap.put(singleUnit.getSimpleUnitID(), Integer.valueOf(dimensionMap.get(singleUnit.getSimpleUnitID()).intValue() + (singleUnit.getDimensionality() * multiplier)));
            } else {
                dimensionMap.put(singleUnit.getSimpleUnitID(), Integer.valueOf(singleUnit.getDimensionality() * multiplier));
            }
        }
    }

    private static boolean areDimensionsZeroes(HashMap<String, Integer> dimensionMap) {
        for (Integer value : dimensionMap.values()) {
            if (!value.equals(0)) {
                return false;
            }
        }
        return true;
    }

    public BigDecimal convert(BigDecimal inputValue) {
        BigDecimal base;
        if (this.specialSource != null || this.specialTarget != null) {
            if (this.specialSource != null) {
                base = this.specialSource.equals("beaufort") ? scaleToBase(inputValue, minMetersPerSecForBeaufort) : inputValue;
            } else {
                base = inputValue.multiply(this.conversionRate);
            }
            if (this.specialTarget != null) {
                BigDecimal result = this.specialTarget.equals("beaufort") ? baseToScale(base, minMetersPerSecForBeaufort) : base;
                return result;
            }
            BigDecimal result2 = base.divide(this.conversionRate, MathContext.DECIMAL128);
            return result2;
        }
        BigDecimal result3 = inputValue.multiply(this.conversionRate).add(this.offset);
        if (this.reciprocal) {
            if (result3.compareTo(BigDecimal.ZERO) == 0) {
                return BigDecimal.ZERO;
            }
            return BigDecimal.ONE.divide(result3, MathContext.DECIMAL128);
        }
        return result3;
    }

    public BigDecimal convertInverse(BigDecimal inputValue) {
        BigDecimal base;
        BigDecimal result = inputValue;
        if (this.specialSource != null || this.specialTarget != null) {
            if (this.specialTarget != null) {
                base = this.specialTarget.equals("beaufort") ? scaleToBase(inputValue, minMetersPerSecForBeaufort) : inputValue;
            } else {
                base = inputValue.multiply(this.conversionRate);
            }
            if (this.specialSource != null) {
                return this.specialSource.equals("beaufort") ? baseToScale(base, minMetersPerSecForBeaufort) : base;
            }
            return base.divide(this.conversionRate, MathContext.DECIMAL128);
        }
        if (this.reciprocal) {
            if (result.compareTo(BigDecimal.ZERO) == 0) {
                return BigDecimal.ZERO;
            }
            result = BigDecimal.ONE.divide(result, MathContext.DECIMAL128);
        }
        return result.subtract(this.offset).divide(this.conversionRate, MathContext.DECIMAL128);
    }

    private BigDecimal scaleToBase(BigDecimal scaleValue, BigDecimal[] minBaseForScaleValues) {
        BigDecimal pointFive = BigDecimal.valueOf(0.5d);
        BigDecimal scaleAdjust = scaleValue.abs().add(pointFive);
        BigDecimal scaleAdjustCapped = scaleAdjust.min(BigDecimal.valueOf(minBaseForScaleValues.length - 2));
        int scaleIndex = scaleAdjustCapped.intValue();
        return minBaseForScaleValues[scaleIndex].add(minBaseForScaleValues[scaleIndex + 1]).multiply(pointFive);
    }

    private BigDecimal baseToScale(BigDecimal baseValue, BigDecimal[] minBaseForScaleValues) {
        int scaleIndex = Arrays.binarySearch(minBaseForScaleValues, baseValue.abs());
        if (scaleIndex < 0) {
            scaleIndex = (-scaleIndex) - 2;
        }
        int scaleMax = minBaseForScaleValues.length - 2;
        if (scaleIndex > scaleMax) {
            scaleIndex = scaleMax;
        }
        return BigDecimal.valueOf(scaleIndex);
    }

    public ConversionInfo getConversionInfo() {
        ConversionInfo result = new ConversionInfo();
        result.conversionRate = this.conversionRate;
        result.offset = this.offset;
        result.reciprocal = this.reciprocal;
        return result;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Factor {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int exponentFtToM = 0;
        private int exponentPi = 0;
        private int exponentGravity = 0;
        private int exponentG = 0;
        private int exponentGalImpToM3 = 0;
        private int exponentLbToKg = 0;
        private int exponentGlucoseMolarMass = 0;
        private int exponentItemPerMole = 0;
        private int exponentMetersPerAU = 0;
        private int exponentSecPerJulianYear = 0;
        private int exponentSpeedOfLightMetersPerSecond = 0;
        private int exponentShoToM3 = 0;
        private int exponentTsuboToM2 = 0;
        private int exponentShakuToM = 0;
        private int exponentAMU = 0;
        private BigDecimal factorNum = BigDecimal.valueOf(1L);
        private BigDecimal factorDen = BigDecimal.valueOf(1L);

        public static Factor processFactor(String factor) {
            String[] fractions = factor.replaceAll("\\s+", "").split("/");
            if (fractions.length == 1) {
                return processFactorWithoutDivision(fractions[0]);
            }
            Factor num = processFactorWithoutDivision(fractions[0]);
            Factor den = processFactorWithoutDivision(fractions[1]);
            return num.divide(den);
        }

        private static Factor processFactorWithoutDivision(String factorWithoutDivision) {
            Factor result = new Factor();
            for (String poweredEntity : factorWithoutDivision.split(Pattern.quote("*"))) {
                result.addPoweredEntity(poweredEntity);
            }
            return result;
        }

        protected Factor copy() {
            Factor result = new Factor();
            result.factorNum = this.factorNum;
            result.factorDen = this.factorDen;
            result.exponentFtToM = this.exponentFtToM;
            result.exponentPi = this.exponentPi;
            result.exponentGravity = this.exponentGravity;
            result.exponentG = this.exponentG;
            result.exponentGalImpToM3 = this.exponentGalImpToM3;
            result.exponentLbToKg = this.exponentLbToKg;
            result.exponentGlucoseMolarMass = this.exponentGlucoseMolarMass;
            result.exponentItemPerMole = this.exponentItemPerMole;
            result.exponentMetersPerAU = this.exponentMetersPerAU;
            result.exponentSecPerJulianYear = this.exponentSecPerJulianYear;
            result.exponentSpeedOfLightMetersPerSecond = this.exponentSpeedOfLightMetersPerSecond;
            result.exponentShoToM3 = this.exponentShoToM3;
            result.exponentTsuboToM2 = this.exponentTsuboToM2;
            result.exponentShakuToM = this.exponentShakuToM;
            result.exponentAMU = this.exponentAMU;
            return result;
        }

        public BigDecimal getConversionRate() {
            Factor resultCollector = copy();
            resultCollector.multiply(new BigDecimal("0.3048"), this.exponentFtToM);
            resultCollector.multiply(new BigDecimal("411557987.0").divide(new BigDecimal("131002976.0"), MathContext.DECIMAL128), this.exponentPi);
            resultCollector.multiply(new BigDecimal("9.80665"), this.exponentGravity);
            resultCollector.multiply(new BigDecimal("6.67408E-11"), this.exponentG);
            resultCollector.multiply(new BigDecimal("0.00454609"), this.exponentGalImpToM3);
            resultCollector.multiply(new BigDecimal("0.45359237"), this.exponentLbToKg);
            resultCollector.multiply(new BigDecimal("180.1557"), this.exponentGlucoseMolarMass);
            resultCollector.multiply(new BigDecimal("6.02214076E+23"), this.exponentItemPerMole);
            resultCollector.multiply(new BigDecimal("149597870700"), this.exponentMetersPerAU);
            resultCollector.multiply(new BigDecimal("31557600"), this.exponentSecPerJulianYear);
            resultCollector.multiply(new BigDecimal("299792458"), this.exponentSpeedOfLightMetersPerSecond);
            resultCollector.multiply(new BigDecimal("0.001803906836964688204"), this.exponentShoToM3);
            resultCollector.multiply(new BigDecimal("3.305785123966942"), this.exponentTsuboToM2);
            resultCollector.multiply(new BigDecimal("0.033057851239669"), this.exponentShakuToM);
            resultCollector.multiply(new BigDecimal("1.66053878283E-27"), this.exponentAMU);
            return resultCollector.factorNum.divide(resultCollector.factorDen, MathContext.DECIMAL128);
        }

        private void multiply(BigDecimal value, int power) {
            if (power == 0) {
                return;
            }
            BigDecimal absPoweredValue = value.pow(Math.abs(power), MathContext.DECIMAL128);
            if (power > 0) {
                this.factorNum = this.factorNum.multiply(absPoweredValue);
            } else {
                this.factorDen = this.factorDen.multiply(absPoweredValue);
            }
        }

        public Factor applyPrefix(MeasureUnit.MeasurePrefix unitPrefix) {
            Factor result = copy();
            if (unitPrefix == MeasureUnit.MeasurePrefix.ONE) {
                return result;
            }
            int base = unitPrefix.getBase();
            int power = unitPrefix.getPower();
            BigDecimal absFactor = BigDecimal.valueOf(base).pow(Math.abs(power), MathContext.DECIMAL128);
            if (power < 0) {
                result.factorDen = this.factorDen.multiply(absFactor);
                return result;
            }
            result.factorNum = this.factorNum.multiply(absFactor);
            return result;
        }

        public Factor power(int power) {
            Factor result = new Factor();
            if (power == 0) {
                return result;
            }
            if (power > 0) {
                result.factorNum = this.factorNum.pow(power);
                result.factorDen = this.factorDen.pow(power);
            } else {
                result.factorNum = this.factorDen.pow(power * (-1));
                result.factorDen = this.factorNum.pow(power * (-1));
            }
            result.exponentFtToM = this.exponentFtToM * power;
            result.exponentPi = this.exponentPi * power;
            result.exponentGravity = this.exponentGravity * power;
            result.exponentG = this.exponentG * power;
            result.exponentGalImpToM3 = this.exponentGalImpToM3 * power;
            result.exponentLbToKg = this.exponentLbToKg * power;
            result.exponentGlucoseMolarMass = this.exponentGlucoseMolarMass * power;
            result.exponentItemPerMole = this.exponentItemPerMole * power;
            result.exponentMetersPerAU = this.exponentMetersPerAU * power;
            result.exponentSecPerJulianYear = this.exponentSecPerJulianYear * power;
            result.exponentSpeedOfLightMetersPerSecond = this.exponentSpeedOfLightMetersPerSecond * power;
            result.exponentShoToM3 = this.exponentShoToM3 * power;
            result.exponentTsuboToM2 = this.exponentTsuboToM2 * power;
            result.exponentShakuToM = this.exponentShakuToM * power;
            result.exponentAMU = this.exponentAMU * power;
            return result;
        }

        public Factor divide(Factor other) {
            Factor result = new Factor();
            result.factorNum = this.factorNum.multiply(other.factorDen);
            result.factorDen = this.factorDen.multiply(other.factorNum);
            result.exponentFtToM = this.exponentFtToM - other.exponentFtToM;
            result.exponentPi = this.exponentPi - other.exponentPi;
            result.exponentGravity = this.exponentGravity - other.exponentGravity;
            result.exponentG = this.exponentG - other.exponentG;
            result.exponentGalImpToM3 = this.exponentGalImpToM3 - other.exponentGalImpToM3;
            result.exponentLbToKg = this.exponentLbToKg - other.exponentLbToKg;
            result.exponentGlucoseMolarMass = this.exponentGlucoseMolarMass - other.exponentGlucoseMolarMass;
            result.exponentItemPerMole = this.exponentItemPerMole - other.exponentItemPerMole;
            result.exponentMetersPerAU = this.exponentMetersPerAU - other.exponentMetersPerAU;
            result.exponentSecPerJulianYear = this.exponentSecPerJulianYear - other.exponentSecPerJulianYear;
            result.exponentSpeedOfLightMetersPerSecond = this.exponentSpeedOfLightMetersPerSecond - other.exponentSpeedOfLightMetersPerSecond;
            result.exponentShoToM3 = this.exponentShoToM3 - other.exponentShoToM3;
            result.exponentTsuboToM2 = this.exponentTsuboToM2 - other.exponentTsuboToM2;
            result.exponentShakuToM = this.exponentShakuToM - other.exponentShakuToM;
            result.exponentAMU = this.exponentAMU - other.exponentAMU;
            return result;
        }

        public Factor multiply(Factor other) {
            Factor result = new Factor();
            result.factorNum = this.factorNum.multiply(other.factorNum);
            result.factorDen = this.factorDen.multiply(other.factorDen);
            result.exponentFtToM = this.exponentFtToM + other.exponentFtToM;
            result.exponentPi = this.exponentPi + other.exponentPi;
            result.exponentGravity = this.exponentGravity + other.exponentGravity;
            result.exponentG = this.exponentG + other.exponentG;
            result.exponentGalImpToM3 = this.exponentGalImpToM3 + other.exponentGalImpToM3;
            result.exponentLbToKg = this.exponentLbToKg + other.exponentLbToKg;
            result.exponentGlucoseMolarMass = this.exponentGlucoseMolarMass + other.exponentGlucoseMolarMass;
            result.exponentItemPerMole = this.exponentItemPerMole + other.exponentItemPerMole;
            result.exponentMetersPerAU = this.exponentMetersPerAU + other.exponentMetersPerAU;
            result.exponentSecPerJulianYear = this.exponentSecPerJulianYear + other.exponentSecPerJulianYear;
            result.exponentSpeedOfLightMetersPerSecond = this.exponentSpeedOfLightMetersPerSecond + other.exponentSpeedOfLightMetersPerSecond;
            result.exponentShoToM3 = this.exponentShoToM3 + other.exponentShoToM3;
            result.exponentTsuboToM2 = this.exponentTsuboToM2 + other.exponentTsuboToM2;
            result.exponentShakuToM = this.exponentShakuToM + other.exponentShakuToM;
            result.exponentAMU = this.exponentAMU + other.exponentAMU;
            return result;
        }

        private void addPoweredEntity(String poweredEntity) {
            String[] entities = poweredEntity.split(Pattern.quote("^"));
            int power = entities.length == 2 ? Integer.parseInt(entities[1]) : 1;
            addEntity(entities[0], power);
        }

        private void addEntity(String entity, int power) {
            if ("ft_to_m".equals(entity)) {
                this.exponentFtToM += power;
                return;
            }
            if ("ft2_to_m2".equals(entity)) {
                this.exponentFtToM += power * 2;
                return;
            }
            if ("ft3_to_m3".equals(entity)) {
                this.exponentFtToM += power * 3;
                return;
            }
            if ("in3_to_m3".equals(entity)) {
                this.exponentFtToM += power * 3;
                this.factorDen = this.factorDen.multiply(BigDecimal.valueOf(Math.pow(12.0d, 3.0d)));
                return;
            }
            if ("gal_to_m3".equals(entity)) {
                this.factorNum = this.factorNum.multiply(BigDecimal.valueOf(231L));
                this.exponentFtToM += power * 3;
                this.factorDen = this.factorDen.multiply(BigDecimal.valueOf(1728L));
                return;
            }
            if ("gal_imp_to_m3".equals(entity)) {
                this.exponentGalImpToM3 += power;
                return;
            }
            if ("G".equals(entity)) {
                this.exponentG += power;
                return;
            }
            if ("gravity".equals(entity)) {
                this.exponentGravity += power;
                return;
            }
            if ("lb_to_kg".equals(entity)) {
                this.exponentLbToKg += power;
                return;
            }
            if ("glucose_molar_mass".equals(entity)) {
                this.exponentGlucoseMolarMass += power;
                return;
            }
            if ("item_per_mole".equals(entity)) {
                this.exponentItemPerMole += power;
                return;
            }
            if ("meters_per_AU".equals(entity)) {
                this.exponentMetersPerAU += power;
                return;
            }
            if ("PI".equals(entity)) {
                this.exponentPi += power;
                return;
            }
            if ("sec_per_julian_year".equals(entity)) {
                this.exponentSecPerJulianYear += power;
                return;
            }
            if ("speed_of_light_meters_per_second".equals(entity)) {
                this.exponentSpeedOfLightMetersPerSecond += power;
                return;
            }
            if ("sho_to_m3".equals(entity)) {
                this.exponentShoToM3 += power;
                return;
            }
            if ("tsubo_to_m2".equals(entity)) {
                this.exponentTsuboToM2 += power;
                return;
            }
            if ("shaku_to_m".equals(entity)) {
                this.exponentShakuToM += power;
            } else if ("AMU".equals(entity)) {
                this.exponentAMU += power;
            } else {
                BigDecimal decimalEntity = new BigDecimal(entity).pow(power, MathContext.DECIMAL128);
                this.factorNum = this.factorNum.multiply(decimalEntity);
            }
        }
    }

    public String toString() {
        return "UnitsConverter [conversionRate=" + this.conversionRate + ", offset=" + this.offset + "]";
    }
}
