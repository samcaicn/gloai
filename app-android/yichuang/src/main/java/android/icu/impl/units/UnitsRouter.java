package android.icu.impl.units;

import android.icu.impl.IllegalIcuArgumentException;
import android.icu.impl.number.MicroProps;
import android.icu.impl.units.ComplexUnitsConverter;
import android.icu.impl.units.MeasureUnitImpl;
import android.icu.impl.units.UnitPreferences;
import android.icu.number.Precision;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UnitsRouter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ArrayList<ConverterPreference> converterPreferences_;
    private ArrayList<MeasureUnit> outputUnits_;

    public UnitsRouter(String inputUnitIdentifier, ULocale locale, String usage) {
        this(MeasureUnitImpl.forIdentifier(inputUnitIdentifier), locale, usage);
    }

    public UnitsRouter(MeasureUnitImpl inputUnit, ULocale locale, String usage) {
        UnitsRouter unitsRouter = this;
        unitsRouter.outputUnits_ = new ArrayList<>();
        unitsRouter.converterPreferences_ = new ArrayList<>();
        UnitsData data = new UnitsData();
        String category = data.getCategory(inputUnit);
        UnitPreferences.UnitPreference[] unitPreferences = data.getPreferencesFor(category, usage, locale);
        int i = 0;
        while (i < unitPreferences.length) {
            UnitPreferences.UnitPreference preference = unitPreferences[i];
            MeasureUnitImpl complexTargetUnitImpl = MeasureUnitImpl.UnitsParser.parseForIdentifier(preference.getUnit());
            String precision = preference.getSkeleton();
            if (!precision.isEmpty() && !precision.startsWith("precision-increment")) {
                throw new AssertionError("Only `precision-increment` is allowed");
            }
            unitsRouter.outputUnits_.add(complexTargetUnitImpl.build());
            unitsRouter.converterPreferences_.add(new ConverterPreference(inputUnit, complexTargetUnitImpl, preference.getGeq(), precision, data.getConversionRates()));
            i++;
            unitsRouter = this;
            data = data;
        }
    }

    public RouteResult route(BigDecimal quantity, MicroProps micros) {
        Precision rounder = micros == null ? null : micros.rounder;
        ConverterPreference converterPreference = null;
        Iterator<ConverterPreference> it = this.converterPreferences_.iterator();
        while (it.hasNext()) {
            ConverterPreference itr = it.next();
            converterPreference = itr;
            if (converterPreference.converter.greaterThanOrEqual(quantity.abs(), converterPreference.limit)) {
                break;
            }
        }
        if (rounder != null && (rounder instanceof Precision.BogusRounder)) {
            Precision.BogusRounder bogus = (Precision.BogusRounder) rounder;
            rounder = converterPreference.precision.length() > 0 ? bogus.into(parseSkeletonToPrecision(converterPreference.precision)) : bogus.into(Precision.integer().withMinDigits(2));
        }
        if (micros != null) {
            micros.rounder = rounder;
        }
        return new RouteResult(converterPreference.converter.convert(quantity, rounder), converterPreference.targetUnit);
    }

    private static Precision parseSkeletonToPrecision(String precisionSkeleton) {
        if (!precisionSkeleton.startsWith("precision-increment/")) {
            throw new IllegalIcuArgumentException("precisionSkeleton is only precision-increment");
        }
        String incrementValue = precisionSkeleton.substring("precision-increment/".length());
        return Precision.increment(new BigDecimal(incrementValue));
    }

    public List<MeasureUnit> getOutputUnits() {
        return this.outputUnits_;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ConverterPreference {
        final ComplexUnitsConverter converter;
        final BigDecimal limit;
        final String precision;
        final MeasureUnitImpl targetUnit;

        public ConverterPreference(MeasureUnitImpl source, MeasureUnitImpl targetUnit, String precision, ConversionRates conversionRates) {
            this(source, targetUnit, BigDecimal.valueOf(Double.MIN_VALUE), precision, conversionRates);
        }

        public ConverterPreference(MeasureUnitImpl source, MeasureUnitImpl targetUnit, BigDecimal limit, String precision, ConversionRates conversionRates) {
            this.converter = new ComplexUnitsConverter(source, targetUnit, conversionRates);
            this.limit = limit;
            this.precision = precision;
            this.targetUnit = targetUnit;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public class RouteResult {
        public final ComplexUnitsConverter.ComplexConverterResult complexConverterResult;
        public final MeasureUnitImpl outputUnit;

        RouteResult(ComplexUnitsConverter.ComplexConverterResult complexConverterResult, MeasureUnitImpl outputUnit) {
            this.complexConverterResult = complexConverterResult;
            this.outputUnit = outputUnit;
        }
    }
}
