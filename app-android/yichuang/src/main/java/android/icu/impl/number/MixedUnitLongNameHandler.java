package android.icu.impl.number;

import android.icu.impl.FormattedStringBuilder;
import android.icu.impl.SimpleFormatterImpl;
import android.icu.impl.StandardPlural;
import android.icu.impl.number.LongNameMultiplexer;
import android.icu.impl.number.Modifier;
import android.icu.number.LocalizedNumberFormatter;
import android.icu.number.NumberFormatter;
import android.icu.text.ListFormatter;
import android.icu.text.PluralRules;
import android.icu.text.SimpleFormatter;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MixedUnitLongNameHandler implements MicroPropsGenerator, ModifierStore, LongNameMultiplexer.ParentlessMicroPropsGenerator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private LocalizedNumberFormatter fIntegerFormatter;
    private ListFormatter fListFormatter;
    private List<String[]> fMixedUnitData;
    private final MicroPropsGenerator parent;
    private final PluralRules rules;

    private MixedUnitLongNameHandler(PluralRules rules, MicroPropsGenerator parent) {
        this.rules = rules;
        this.parent = parent;
    }

    public static MixedUnitLongNameHandler forMeasureUnit(ULocale locale, MeasureUnit mixedUnit, NumberFormatter.UnitWidth width, String unitDisplayCase, PluralRules rules, MicroPropsGenerator parent) {
        MixedUnitLongNameHandler result = new MixedUnitLongNameHandler(rules, parent);
        List<MeasureUnit> individualUnits = mixedUnit.splitToSingleUnits();
        result.fMixedUnitData = new ArrayList();
        for (int i = 0; i < individualUnits.size(); i++) {
            String[] unitData = new String[LongNameHandler.ARRAY_LENGTH];
            LongNameHandler.getMeasureData(locale, individualUnits.get(i), width, unitDisplayCase, unitData);
            result.fMixedUnitData.add(unitData);
        }
        ListFormatter.Width listWidth = ListFormatter.Width.SHORT;
        if (width == NumberFormatter.UnitWidth.NARROW) {
            listWidth = ListFormatter.Width.NARROW;
        } else if (width == NumberFormatter.UnitWidth.FULL_NAME) {
            listWidth = ListFormatter.Width.WIDE;
        }
        result.fListFormatter = ListFormatter.getInstance(locale, ListFormatter.Type.UNITS, listWidth);
        result.fIntegerFormatter = NumberFormatter.withLocale(locale);
        return result;
    }

    @Override // android.icu.impl.number.MicroPropsGenerator
    public MicroProps processQuantity(DecimalQuantity quantity) {
        MicroProps micros = this.parent.processQuantity(quantity);
        micros.modOuter = getMixedUnitModifier(quantity, micros);
        return micros;
    }

    @Override // android.icu.impl.number.LongNameMultiplexer.ParentlessMicroPropsGenerator
    public MicroProps processQuantityWithMicros(DecimalQuantity quantity, MicroProps micros) {
        micros.modOuter = getMixedUnitModifier(quantity, micros);
        return micros;
    }

    @Override // android.icu.impl.number.ModifierStore
    public Modifier getModifier(Modifier.Signum signum, StandardPlural plural) {
        return null;
    }

    private Modifier getMixedUnitModifier(DecimalQuantity quantity, MicroProps micros) {
        if (micros.mixedMeasures.size() == 0) {
            throw new UnsupportedOperationException();
        }
        List<String> outputMeasuresList = new ArrayList<>();
        StandardPlural quantityPlural = StandardPlural.OTHER;
        for (int i = 0; i < micros.mixedMeasures.size(); i++) {
            if (i == micros.indexOfQuantity) {
                if (i > 0 && quantity.isNegative()) {
                    quantity.negate();
                }
                quantityPlural = RoundingUtils.getPluralSafe(micros.rounder, this.rules, quantity);
                String quantitySimpleFormat = LongNameHandler.getWithPlural(this.fMixedUnitData.get(i), quantityPlural);
                SimpleFormatter finalFormatter = SimpleFormatter.compileMinMaxArguments(quantitySimpleFormat, 0, 1);
                outputMeasuresList.add(finalFormatter.format("{0}"));
            } else {
                DecimalQuantity fdec = new DecimalQuantity_DualStorageBCD(micros.mixedMeasures.get(i).getNumber());
                if (i > 0 && fdec.isNegative()) {
                    fdec.negate();
                }
                StandardPlural pluralForm = RoundingUtils.getPluralSafe(micros.rounder, this.rules, fdec);
                String simpleFormat = LongNameHandler.getWithPlural(this.fMixedUnitData.get(i), pluralForm);
                SimpleFormatter compiledFormatter = SimpleFormatter.compileMinMaxArguments(simpleFormat, 0, 1);
                FormattedStringBuilder appendable = new FormattedStringBuilder();
                this.fIntegerFormatter.formatImpl(fdec, appendable);
                outputMeasuresList.add(compiledFormatter.format(appendable.toString()));
            }
        }
        String premixedFormatPattern = this.fListFormatter.format(outputMeasuresList);
        StringBuilder sb = new StringBuilder();
        String premixedCompiled = SimpleFormatterImpl.compileToStringMinMaxArguments(premixedFormatPattern, sb, 0, 1);
        Modifier.Parameters params = new Modifier.Parameters();
        params.obj = this;
        params.signum = Modifier.Signum.POS_ZERO;
        params.plural = quantityPlural;
        return new SimpleModifier(premixedCompiled, null, false, params);
    }
}
