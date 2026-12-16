package android.icu.impl.units;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.IllegalIcuArgumentException;
import android.icu.impl.UResource;
import android.icu.impl.units.UnitPreferences;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UnitsData {
    private static int[] simpleUnitCategories;
    private static String[] simpleUnits;
    private ConversionRates conversionRates = new ConversionRates();
    private UnitPreferences unitPreferences = new UnitPreferences();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Constants {
        public static final String CATEGORY_TABLE_NAME = "unitQuantities";
        public static final String CONVERSION_UNIT_TABLE_NAME = "convertUnits";
        public static final String DEFAULT_REGION = "001";
        public static final String DEFAULT_USAGE = "default";
        public static final String UNIT_PREFERENCE_TABLE_NAME = "unitPreferenceData";
        public static final int kCompoundPartOffset = 128;
        public static final int kInitialCompoundPartOffset = 192;
        public static final int kPowerPartOffset = 256;
        public static final int kPrefixOffset = 64;
        public static final int kSimpleUnitOffset = 512;
    }

    static {
        simpleUnits = null;
        simpleUnitCategories = null;
        ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "units");
        SimpleUnitIdentifiersSink sink = new SimpleUnitIdentifiersSink();
        resource.getAllItemsWithFallback(Constants.CONVERSION_UNIT_TABLE_NAME, sink);
        simpleUnits = sink.simpleUnits;
        simpleUnitCategories = sink.simpleUnitCategories;
    }

    public static String[] getSimpleUnits() {
        return simpleUnits;
    }

    public ConversionRates getConversionRates() {
        return this.conversionRates;
    }

    public UnitPreferences getUnitPreferences() {
        return this.unitPreferences;
    }

    public static int getCategoryIndexOfSimpleUnit(int simpleUnitIndex) {
        return simpleUnitCategories[simpleUnitIndex];
    }

    public String getCategory(MeasureUnitImpl measureUnit) {
        MeasureUnitImpl baseMeasureUnitImpl = getConversionRates().extractCompoundBaseUnit(measureUnit);
        baseMeasureUnitImpl.serialize();
        String identifier = baseMeasureUnitImpl.getIdentifier();
        Integer index = Categories.baseUnitToIndex.get(identifier);
        if (index == null) {
            baseMeasureUnitImpl.takeReciprocal();
            baseMeasureUnitImpl.serialize();
            String identifier2 = baseMeasureUnitImpl.getIdentifier();
            index = Categories.baseUnitToIndex.get(identifier2);
        }
        baseMeasureUnitImpl.takeReciprocal();
        MeasureUnitImpl simplifiedUnit = baseMeasureUnitImpl.copyAndSimplify();
        if (index == null) {
            simplifiedUnit.serialize();
            String identifier3 = simplifiedUnit.getIdentifier();
            index = Categories.baseUnitToIndex.get(identifier3);
        }
        if (index == null) {
            simplifiedUnit.takeReciprocal();
            simplifiedUnit.serialize();
            String identifier4 = simplifiedUnit.getIdentifier();
            index = Categories.baseUnitToIndex.get(identifier4);
        }
        if (index == null) {
            throw new IllegalIcuArgumentException("This unit does not has a category" + measureUnit.getIdentifier());
        }
        return Categories.indexToCategory[index.intValue()];
    }

    public UnitPreferences.UnitPreference[] getPreferencesFor(String category, String usage, ULocale locale) {
        return this.unitPreferences.getPreferencesFor(category, usage, locale, this);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class SimpleUnitIdentifiersSink extends UResource.Sink {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        String[] simpleUnits = null;
        int[] simpleUnitCategories = null;

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Table simpleUnitsTable = value.getTable();
            ArrayList<String> simpleUnits = new ArrayList<>();
            ArrayList<Integer> simpleUnitCategories = new ArrayList<>();
            for (int i = 0; simpleUnitsTable.getKeyAndValue(i, key, value); i++) {
                if (!key.toString().equals("kilogram")) {
                    UResource.Table table = value.getTable();
                    if (table.findValue("target", value)) {
                        String target = value.getString();
                        simpleUnits.add(key.toString());
                        simpleUnitCategories.add(Categories.baseUnitToIndex.get(target));
                    }
                }
            }
            this.simpleUnits = (String[]) simpleUnits.toArray(new String[0]);
            this.simpleUnitCategories = new int[simpleUnitCategories.size()];
            Iterator<Integer> iter = simpleUnitCategories.iterator();
            for (int i2 = 0; i2 < this.simpleUnitCategories.length; i2++) {
                this.simpleUnitCategories[i2] = iter.next().intValue();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Categories {
        static HashMap<String, Integer> baseUnitToIndex;
        static String[] indexToCategory;

        static {
            ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "units");
            CategoriesSink sink = new CategoriesSink();
            resource.getAllItemsWithFallback(Constants.CATEGORY_TABLE_NAME, sink);
            baseUnitToIndex = sink.mapFromUnitToIndex;
            indexToCategory = (String[]) sink.categories.toArray(new String[0]);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class CategoriesSink extends UResource.Sink {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        HashMap<String, Integer> mapFromUnitToIndex = new HashMap<>();
        ArrayList<String> categories = new ArrayList<>();

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Array categoryArray = value.getArray();
            for (int i = 0; categoryArray.getValue(i, value); i++) {
                UResource.Table table = value.getTable();
                table.getKeyAndValue(0, key, value);
                this.mapFromUnitToIndex.put(key.toString(), Integer.valueOf(this.categories.size()));
                this.categories.add(value.toString());
            }
        }
    }
}
