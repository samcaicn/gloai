package android.icu.util;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.number.Padder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class Region implements Comparable<Region> {
    private static final String OUTLYING_OCEANIA_REGION_ID = "QO";
    private static final String UNKNOWN_REGION_ID = "ZZ";
    private static final String WORLD_ID = "001";
    private int code;
    private String id;
    private RegionType type;
    private static boolean regionDataIsLoaded = false;
    private static Map<String, Region> regionIDMap = null;
    private static Map<Integer, Region> numericCodeMap = null;
    private static Map<String, Region> regionAliases = null;
    private static ArrayList<Region> regions = null;
    private static ArrayList<Set<Region>> availableRegions = null;
    private Region containingRegion = null;
    private Set<Region> containedRegions = new TreeSet();
    private List<Region> preferredValues = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum RegionType {
        UNKNOWN,
        TERRITORY,
        WORLD,
        CONTINENT,
        SUBCONTINENT,
        GROUPING,
        DEPRECATED
    }

    private Region() {
    }

    private static synchronized void loadRegionData() {
        UResourceBundle mapping;
        UResourceBundle mapping2;
        String parent;
        UResourceBundle codeMappings;
        UResourceBundle territoryAlias;
        Region r;
        Region r2;
        UResourceBundle regionList;
        UResourceBundle regionRegular;
        UResourceBundle regionMacro;
        List<String> regionCodes;
        UResourceBundle regionUnknown;
        synchronized (Region.class) {
            if (regionDataIsLoaded) {
                return;
            }
            regionAliases = new HashMap();
            regionIDMap = new HashMap();
            numericCodeMap = new HashMap();
            availableRegions = new ArrayList<>(RegionType.values().length);
            UResourceBundle metadata = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "metadata", ICUResourceBundle.ICU_DATA_CLASS_LOADER);
            UResourceBundle metadataAlias = metadata.get("alias");
            UResourceBundle territoryAlias2 = metadataAlias.get("territory");
            UResourceBundle supplementalData = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "supplementalData", ICUResourceBundle.ICU_DATA_CLASS_LOADER);
            UResourceBundle codeMappings2 = supplementalData.get("codeMappings");
            UResourceBundle idValidity = supplementalData.get("idValidity");
            UResourceBundle regionList2 = idValidity.get("region");
            UResourceBundle regionRegular2 = regionList2.get("regular");
            UResourceBundle regionMacro2 = regionList2.get("macroregion");
            UResourceBundle regionUnknown2 = regionList2.get("unknown");
            UResourceBundle territoryContainment = supplementalData.get("territoryContainment");
            UResourceBundle worldContainment = territoryContainment.get("001");
            UResourceBundle groupingContainment = territoryContainment.get("grouping");
            String[] continentsArr = worldContainment.getStringArray();
            List<String> continents = Arrays.asList(continentsArr);
            Enumeration<String> groupings = groupingContainment.getKeys();
            List<String> regionCodes2 = new ArrayList<>();
            List<String> allRegions = new ArrayList<>();
            allRegions.addAll(Arrays.asList(regionRegular2.getStringArray()));
            allRegions.addAll(Arrays.asList(regionMacro2.getStringArray()));
            allRegions.add(regionUnknown2.getString());
            Iterator<String> it = allRegions.iterator();
            while (it.hasNext()) {
                String r3 = it.next();
                Iterator<String> it2 = it;
                List<String> allRegions2 = allRegions;
                int rangeMarkerLocation = r3.indexOf("~");
                if (rangeMarkerLocation > 0) {
                    regionList = regionList2;
                    StringBuilder regionName = new StringBuilder(r3);
                    regionRegular = regionRegular2;
                    char endRange = regionName.charAt(rangeMarkerLocation + 1);
                    regionName.setLength(rangeMarkerLocation);
                    regionMacro = regionMacro2;
                    char lastChar = regionName.charAt(rangeMarkerLocation - 1);
                    while (lastChar <= endRange) {
                        String newRegion = regionName.toString();
                        char endRange2 = endRange;
                        List<String> regionCodes3 = regionCodes2;
                        regionCodes3.add(newRegion);
                        lastChar = (char) (lastChar + 1);
                        regionName.setCharAt(rangeMarkerLocation - 1, lastChar);
                        regionUnknown2 = regionUnknown2;
                        regionCodes2 = regionCodes3;
                        endRange = endRange2;
                    }
                    regionCodes = regionCodes2;
                    regionUnknown = regionUnknown2;
                } else {
                    regionList = regionList2;
                    regionRegular = regionRegular2;
                    regionMacro = regionMacro2;
                    regionCodes = regionCodes2;
                    regionUnknown = regionUnknown2;
                    regionCodes.add(r3);
                }
                regionUnknown2 = regionUnknown;
                it = it2;
                regionList2 = regionList;
                allRegions = allRegions2;
                regionMacro2 = regionMacro;
                regionCodes2 = regionCodes;
                regionRegular2 = regionRegular;
            }
            List<String> regionCodes4 = regionCodes2;
            regions = new ArrayList<>(regionCodes4.size());
            for (String id : regionCodes4) {
                Region r4 = new Region();
                r4.id = id;
                r4.type = RegionType.TERRITORY;
                regionIDMap.put(id, r4);
                if (id.matches("[0-9]{3}")) {
                    r4.code = Integer.valueOf(id).intValue();
                    numericCodeMap.put(Integer.valueOf(r4.code), r4);
                    r4.type = RegionType.SUBCONTINENT;
                } else {
                    r4.code = -1;
                }
                regions.add(r4);
            }
            int i = 0;
            while (i < territoryAlias2.getSize()) {
                UResourceBundle res = territoryAlias2.get(i);
                String aliasFrom = res.getKey();
                String aliasTo = res.get("replacement").getString();
                if (!regionIDMap.containsKey(aliasTo) || regionIDMap.containsKey(aliasFrom)) {
                    territoryAlias = territoryAlias2;
                    if (regionIDMap.containsKey(aliasFrom)) {
                        r = regionIDMap.get(aliasFrom);
                    } else {
                        r = new Region();
                        r.id = aliasFrom;
                        regionIDMap.put(aliasFrom, r);
                        if (aliasFrom.matches("[0-9]{3}")) {
                            r.code = Integer.valueOf(aliasFrom).intValue();
                            numericCodeMap.put(Integer.valueOf(r.code), r);
                        } else {
                            r.code = -1;
                        }
                        regions.add(r);
                    }
                    r.type = RegionType.DEPRECATED;
                    List<String> aliasToRegionStrings = Arrays.asList(aliasTo.split(Padder.FALLBACK_PADDING_STRING));
                    r.preferredValues = new ArrayList();
                    Iterator<String> it3 = aliasToRegionStrings.iterator();
                    while (it3.hasNext()) {
                        String s = it3.next();
                        Iterator<String> it4 = it3;
                        List<String> aliasToRegionStrings2 = aliasToRegionStrings;
                        if (!regionIDMap.containsKey(s)) {
                            r2 = r;
                        } else {
                            r2 = r;
                            r.preferredValues.add(regionIDMap.get(s));
                        }
                        it3 = it4;
                        r = r2;
                        aliasToRegionStrings = aliasToRegionStrings2;
                    }
                } else {
                    territoryAlias = territoryAlias2;
                    regionAliases.put(aliasFrom, regionIDMap.get(aliasTo));
                }
                i++;
                territoryAlias2 = territoryAlias;
            }
            int i2 = 0;
            while (i2 < codeMappings2.getSize()) {
                UResourceBundle mapping3 = codeMappings2.get(i2);
                if (mapping3.getType() == 8) {
                    String[] codeMappingStrings = mapping3.getStringArray();
                    String codeMappingID = codeMappingStrings[0];
                    Integer codeMappingNumber = Integer.valueOf(codeMappingStrings[1]);
                    String codeMapping3Letter = codeMappingStrings[2];
                    if (!regionIDMap.containsKey(codeMappingID)) {
                        codeMappings = codeMappings2;
                    } else {
                        Region r5 = regionIDMap.get(codeMappingID);
                        codeMappings = codeMappings2;
                        r5.code = codeMappingNumber.intValue();
                        numericCodeMap.put(Integer.valueOf(r5.code), r5);
                        regionAliases.put(codeMapping3Letter, r5);
                    }
                } else {
                    codeMappings = codeMappings2;
                }
                i2++;
                codeMappings2 = codeMappings;
            }
            if (regionIDMap.containsKey("001")) {
                Region r6 = regionIDMap.get("001");
                r6.type = RegionType.WORLD;
            }
            if (regionIDMap.containsKey(UNKNOWN_REGION_ID)) {
                Region r7 = regionIDMap.get(UNKNOWN_REGION_ID);
                r7.type = RegionType.UNKNOWN;
            }
            for (String continent : continents) {
                if (regionIDMap.containsKey(continent)) {
                    Region r8 = regionIDMap.get(continent);
                    r8.type = RegionType.CONTINENT;
                }
            }
            while (groupings.hasMoreElements()) {
                String grouping = groupings.nextElement();
                if (regionIDMap.containsKey(grouping)) {
                    Region r9 = regionIDMap.get(grouping);
                    r9.type = RegionType.GROUPING;
                }
            }
            if (regionIDMap.containsKey(OUTLYING_OCEANIA_REGION_ID)) {
                Region r10 = regionIDMap.get(OUTLYING_OCEANIA_REGION_ID);
                r10.type = RegionType.SUBCONTINENT;
            }
            for (int i3 = 0; i3 < territoryContainment.getSize(); i3++) {
                UResourceBundle mapping4 = territoryContainment.get(i3);
                String parent2 = mapping4.getKey();
                if (!parent2.equals("containedGroupings") && !parent2.equals("deprecated")) {
                    if (!parent2.equals("grouping")) {
                        Region parentRegion = regionIDMap.get(parent2);
                        int j = 0;
                        while (j < mapping4.getSize()) {
                            String child = mapping4.getString(j);
                            Region childRegion = regionIDMap.get(child);
                            if (parentRegion == null || childRegion == null) {
                                mapping2 = mapping4;
                                parent = parent2;
                            } else {
                                mapping2 = mapping4;
                                parentRegion.containedRegions.add(childRegion);
                                parent = parent2;
                                if (parentRegion.getType() != RegionType.GROUPING) {
                                    childRegion.containingRegion = parentRegion;
                                }
                            }
                            j++;
                            mapping4 = mapping2;
                            parent2 = parent;
                        }
                    }
                }
            }
            for (int i4 = 0; i4 < groupingContainment.getSize(); i4++) {
                UResourceBundle mapping5 = groupingContainment.get(i4);
                Region parentRegion2 = regionIDMap.get(mapping5.getKey());
                int j2 = 0;
                while (j2 < mapping5.getSize()) {
                    String child2 = mapping5.getString(j2);
                    Region childRegion2 = regionIDMap.get(child2);
                    if (parentRegion2 == null || childRegion2 == null) {
                        mapping = mapping5;
                    } else {
                        mapping = mapping5;
                        parentRegion2.containedRegions.add(childRegion2);
                    }
                    j2++;
                    mapping5 = mapping;
                }
            }
            for (int i5 = 0; i5 < RegionType.values().length; i5++) {
                availableRegions.add(new TreeSet());
            }
            Iterator<Region> it5 = regions.iterator();
            while (it5.hasNext()) {
                Region ar = it5.next();
                Set<Region> currentSet = availableRegions.get(ar.type.ordinal());
                currentSet.add(ar);
                availableRegions.set(ar.type.ordinal(), currentSet);
            }
            regionDataIsLoaded = true;
        }
    }

    public static Region getInstance(String id) {
        if (id == null) {
            throw new NullPointerException();
        }
        loadRegionData();
        Region r = regionIDMap.get(id);
        if (r == null) {
            r = regionAliases.get(id);
        }
        if (r == null) {
            throw new IllegalArgumentException("Unknown region id: " + id);
        }
        if (r.type == RegionType.DEPRECATED && r.preferredValues.size() == 1) {
            return r.preferredValues.get(0);
        }
        return r;
    }

    public static Region getInstance(int code) {
        loadRegionData();
        Region r = numericCodeMap.get(Integer.valueOf(code));
        if (r == null) {
            String pad = "";
            if (code < 10) {
                pad = "00";
            } else if (code < 100) {
                pad = "0";
            }
            String id = pad + Integer.toString(code);
            r = regionAliases.get(id);
        }
        if (r == null) {
            throw new IllegalArgumentException("Unknown region code: " + code);
        }
        if (r.type == RegionType.DEPRECATED && r.preferredValues.size() == 1) {
            return r.preferredValues.get(0);
        }
        return r;
    }

    public static Set<Region> getAvailable(RegionType type) {
        loadRegionData();
        return Collections.unmodifiableSet(availableRegions.get(type.ordinal()));
    }

    public Region getContainingRegion() {
        loadRegionData();
        return this.containingRegion;
    }

    public Region getContainingRegion(RegionType type) {
        loadRegionData();
        if (this.containingRegion == null) {
            return null;
        }
        if (this.containingRegion.type.equals(type)) {
            return this.containingRegion;
        }
        return this.containingRegion.getContainingRegion(type);
    }

    public Set<Region> getContainedRegions() {
        loadRegionData();
        return Collections.unmodifiableSet(this.containedRegions);
    }

    public Set<Region> getContainedRegions(RegionType type) {
        loadRegionData();
        Set<Region> result = new TreeSet<>();
        Set<Region> cr = getContainedRegions();
        for (Region r : cr) {
            if (r.getType() == type) {
                result.add(r);
            } else {
                result.addAll(r.getContainedRegions(type));
            }
        }
        return Collections.unmodifiableSet(result);
    }

    public List<Region> getPreferredValues() {
        loadRegionData();
        if (this.type == RegionType.DEPRECATED) {
            return Collections.unmodifiableList(this.preferredValues);
        }
        return null;
    }

    public boolean contains(Region other) {
        loadRegionData();
        if (this.containedRegions.contains(other)) {
            return true;
        }
        for (Region cr : this.containedRegions) {
            if (cr.contains(other)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return this.id;
    }

    public int getNumericCode() {
        return this.code;
    }

    public RegionType getType() {
        return this.type;
    }

    @Override // java.lang.Comparable
    public int compareTo(Region other) {
        return this.id.compareTo(other.id);
    }
}
