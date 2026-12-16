package android.icu.impl.units;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.UResource;
import android.icu.impl.units.UnitsData;
import android.icu.util.UResourceBundle;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UnitPreferences {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Map<String, String> measurementSystem;
    private HashMap<String, HashMap<String, UnitPreference[]>> mapToUnitPreferences;

    static {
        Map<String, String> tempMS = new HashMap<>();
        tempMS.put("metric", UnitsData.Constants.DEFAULT_REGION);
        tempMS.put("ussystem", "US");
        tempMS.put("uksystem", "GB");
        measurementSystem = Collections.unmodifiableMap(tempMS);
    }

    public UnitPreferences() {
        this.mapToUnitPreferences = new HashMap<>();
        ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "units");
        UnitPreferencesSink sink = new UnitPreferencesSink();
        resource.getAllItemsWithFallback(UnitsData.Constants.UNIT_PREFERENCE_TABLE_NAME, sink);
        this.mapToUnitPreferences = sink.getMapToUnitPreferences();
    }

    public static String formMapKey(String category, String usage) {
        return category + "++" + usage;
    }

    private static String[] getAllUsages(String usage) {
        ArrayList<String> result = new ArrayList<>();
        result.add(usage);
        int i = usage.length();
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            if (usage.charAt(i) == '-') {
                result.add(usage.substring(0, i));
            }
        }
        if (!usage.equals(UnitsData.Constants.DEFAULT_USAGE)) {
            result.add(UnitsData.Constants.DEFAULT_USAGE);
        }
        return (String[]) result.toArray(new String[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.icu.impl.units.UnitPreferences.UnitPreference[] getPreferencesFor(java.lang.String r23, java.lang.String r24, android.icu.util.ULocale r25, android.icu.impl.units.UnitsData r26) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.units.UnitPreferences.getPreferencesFor(java.lang.String, java.lang.String, android.icu.util.ULocale, android.icu.impl.units.UnitsData):android.icu.impl.units.UnitPreferences$UnitPreference[]");
    }

    private UnitPreference[] getUnitPreferences(String category, String usage, String region) {
        String key = formMapKey(category, usage);
        if (this.mapToUnitPreferences.containsKey(key)) {
            HashMap<String, UnitPreference[]> unitPreferencesMap = this.mapToUnitPreferences.get(key);
            if (unitPreferencesMap.containsKey(region)) {
                UnitPreference[] result = unitPreferencesMap.get(region);
                return result;
            }
            UnitPreference[] result2 = unitPreferencesMap.get(UnitsData.Constants.DEFAULT_REGION);
            return result2;
        }
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class UnitPreference {
        private final BigDecimal geq;
        private final String skeleton;
        private final String unit;

        public UnitPreference(String unit, String geq, String skeleton) {
            this.unit = unit;
            this.geq = geq == null ? BigDecimal.valueOf(Double.MIN_VALUE) : new BigDecimal(geq);
            this.skeleton = skeleton == null ? "" : skeleton;
        }

        public String getUnit() {
            return this.unit;
        }

        public BigDecimal getGeq() {
            return this.geq;
        }

        public String getSkeleton() {
            return this.skeleton;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class UnitPreferencesSink extends UResource.Sink {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private HashMap<String, HashMap<String, UnitPreference[]>> mapToUnitPreferences = new HashMap<>();

        public HashMap<String, HashMap<String, UnitPreference[]>> getMapToUnitPreferences() {
            return this.mapToUnitPreferences;
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Key key2 = key;
            UResource.Value value2 = value;
            UResource.Table categoryTable = value.getTable();
            int i = 0;
            while (categoryTable.getKeyAndValue(i, key2, value2)) {
                String category = key.toString();
                UResource.Table usageTable = value.getTable();
                int j = 0;
                while (usageTable.getKeyAndValue(j, key2, value2)) {
                    String usage = key.toString();
                    UResource.Table regionTable = value.getTable();
                    int k = 0;
                    while (regionTable.getKeyAndValue(k, key2, value2)) {
                        String region = key.toString();
                        UResource.Array preferencesTable = value.getArray();
                        ArrayList<UnitPreference> unitPreferences = new ArrayList<>();
                        int l = 0;
                        while (preferencesTable.getValue(l, value2)) {
                            UResource.Table singlePrefTable = value.getTable();
                            String unit = null;
                            UResource.Table categoryTable2 = categoryTable;
                            String geq = "1";
                            UResource.Table usageTable2 = usageTable;
                            String skeleton = "";
                            UResource.Table regionTable2 = regionTable;
                            int m = 0;
                            while (singlePrefTable.getKeyAndValue(m, key2, value2)) {
                                String keyString = key.toString();
                                if ("unit".equals(keyString)) {
                                    unit = value.getString();
                                } else if ("geq".equals(keyString)) {
                                    geq = value.getString();
                                } else if ("skeleton".equals(keyString)) {
                                    skeleton = value.getString();
                                }
                                m++;
                                key2 = key;
                                value2 = value;
                            }
                            unitPreferences.add(new UnitPreference(unit, geq, skeleton));
                            l++;
                            key2 = key;
                            value2 = value;
                            categoryTable = categoryTable2;
                            usageTable = usageTable2;
                            regionTable = regionTable2;
                        }
                        insertUnitPreferences(category, usage, region, (UnitPreference[]) unitPreferences.toArray(new UnitPreference[0]));
                        k++;
                        key2 = key;
                        value2 = value;
                        categoryTable = categoryTable;
                        usageTable = usageTable;
                        regionTable = regionTable;
                    }
                    j++;
                    key2 = key;
                    value2 = value;
                }
                i++;
                key2 = key;
                value2 = value;
            }
        }

        private void insertUnitPreferences(String category, String usage, String region, UnitPreference[] unitPreferences) {
            HashMap<String, UnitPreference[]> shouldInsert;
            String key = UnitPreferences.formMapKey(category, usage);
            if (this.mapToUnitPreferences.containsKey(key)) {
                shouldInsert = this.mapToUnitPreferences.get(key);
            } else {
                shouldInsert = new HashMap<>();
                this.mapToUnitPreferences.put(key, shouldInsert);
            }
            shouldInsert.put(region, unitPreferences);
        }
    }
}
