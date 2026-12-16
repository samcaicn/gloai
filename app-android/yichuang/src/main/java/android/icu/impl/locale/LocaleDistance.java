package android.icu.impl.locale;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.UResource;
import android.icu.text.Bidi;
import android.icu.util.BytesTrie;
import android.icu.util.LocaleMatcher;
import android.icu.util.ULocale;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class LocaleDistance {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ABOVE_THRESHOLD = 100;
    private static final boolean DEBUG_OUTPUT = false;
    private static final int DISTANCE_FRACTION_MASK = 7;
    private static final int DISTANCE_INT_SHIFT = 7;
    private static final int DISTANCE_IS_FINAL = 256;
    private static final int DISTANCE_IS_FINAL_OR_SKIP_SCRIPT = 384;
    private static final int DISTANCE_MASK = 1023;
    private static final int DISTANCE_SHIFT = 3;
    public static final int DISTANCE_SKIP_SCRIPT = 128;
    public static final int END_OF_SUBTAG = 128;
    private static final int INDEX_NEG_1 = -1024;
    private static final int INDEX_SHIFT = 10;
    public static final LocaleDistance INSTANCE = new LocaleDistance(Data.load());
    public static final int IX_DEF_LANG_DISTANCE = 0;
    public static final int IX_DEF_REGION_DISTANCE = 2;
    public static final int IX_DEF_SCRIPT_DISTANCE = 1;
    public static final int IX_LIMIT = 4;
    public static final int IX_MIN_REGION_DISTANCE = 3;
    private final int defaultDemotionPerDesiredLocale;
    private final int defaultLanguageDistance;
    private final int defaultRegionDistance;
    private final int defaultScriptDistance;
    private final int minRegionDistance;
    private final Set<LSR> paradigmLSRs;
    private final String[] partitionArrays;
    private final byte[] regionToPartitionsIndex;
    private final BytesTrie trie;

    public static final int shiftDistance(int distance) {
        return distance << 3;
    }

    public static final int getShiftedDistance(int indexAndDistance) {
        return indexAndDistance & 1023;
    }

    public static final double getDistanceDouble(int indexAndDistance) {
        double shiftedDistance = getShiftedDistance(indexAndDistance);
        return shiftedDistance / 8.0d;
    }

    public static final int getDistanceFloor(int indexAndDistance) {
        return (indexAndDistance & 1023) >> 3;
    }

    public static final int getIndex(int indexAndDistance) {
        return indexAndDistance >> 10;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Data {
        public int[] distances;
        public Set<LSR> paradigmLSRs;
        public String[] partitionArrays;
        public byte[] regionToPartitionsIndex;
        public byte[] trie;

        public Data(byte[] trie, byte[] regionToPartitionsIndex, String[] partitionArrays, Set<LSR> paradigmLSRs, int[] distances) {
            this.trie = trie;
            this.regionToPartitionsIndex = regionToPartitionsIndex;
            this.partitionArrays = partitionArrays;
            this.paradigmLSRs = paradigmLSRs;
            this.distances = distances;
        }

        private static UResource.Value getValue(UResource.Table table, String key, UResource.Value value) {
            if (!table.findValue(key, value)) {
                throw new MissingResourceException("langInfo.res missing data", "", "match/" + key);
            }
            return value;
        }

        public static Data load() throws MissingResourceException {
            Set<LSR> paradigmLSRs;
            ICUResourceBundle langInfo = ICUResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "langInfo", ICUResourceBundle.ICU_DATA_CLASS_LOADER, ICUResourceBundle.OpenType.DIRECT);
            UResource.Value value = langInfo.getValueWithFallback("match");
            UResource.Table matchTable = value.getTable();
            ByteBuffer buffer = getValue(matchTable, "trie", value).getBinary();
            byte[] trie = new byte[buffer.remaining()];
            buffer.get(trie);
            ByteBuffer buffer2 = getValue(matchTable, "regionToPartitions", value).getBinary();
            byte[] regionToPartitions = new byte[buffer2.remaining()];
            buffer2.get(regionToPartitions);
            if (regionToPartitions.length < 1677) {
                throw new MissingResourceException("langInfo.res binary data too short", "", "match/regionToPartitions");
            }
            String[] partitions = getValue(matchTable, "partitions", value).getStringArray();
            if (matchTable.findValue("paradigmnum", value)) {
                String[] m49 = getValue(langInfo.getValueWithFallback("likely").getTable(), "m49", value).getStringArray();
                LSR[] paradigms = LSR.decodeInts(getValue(matchTable, "paradigmnum", value).getIntVector(), m49);
                Set<LSR> paradigmLSRs2 = new LinkedHashSet<>(Arrays.asList(paradigms));
                paradigmLSRs = paradigmLSRs2;
            } else {
                Set<LSR> paradigmLSRs3 = Collections.emptySet();
                paradigmLSRs = paradigmLSRs3;
            }
            int[] distances = getValue(matchTable, "distances", value).getIntVector();
            if (distances.length < 4) {
                throw new MissingResourceException("langInfo.res intvector too short", "", "match/distances");
            }
            return new Data(trie, regionToPartitions, partitions, paradigmLSRs, distances);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || !getClass().equals(other.getClass())) {
                return false;
            }
            Data od = (Data) other;
            if (Arrays.equals(this.trie, od.trie) && Arrays.equals(this.regionToPartitionsIndex, od.regionToPartitionsIndex) && Arrays.equals(this.partitionArrays, od.partitionArrays) && this.paradigmLSRs.equals(od.paradigmLSRs) && Arrays.equals(this.distances, od.distances)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return 1;
        }
    }

    private LocaleDistance(Data data) {
        this.trie = new BytesTrie(data.trie, 0);
        this.regionToPartitionsIndex = data.regionToPartitionsIndex;
        this.partitionArrays = data.partitionArrays;
        this.paradigmLSRs = data.paradigmLSRs;
        this.defaultLanguageDistance = data.distances[0];
        this.defaultScriptDistance = data.distances[1];
        this.defaultRegionDistance = data.distances[2];
        this.minRegionDistance = data.distances[3];
        LSR en = new LSR("en", "Latn", "US", 7);
        LSR enGB = new LSR("en", "Latn", "GB", 7);
        int indexAndDistance = getBestIndexAndDistance(en, new LSR[]{enGB}, 1, shiftDistance(50), LocaleMatcher.FavorSubtag.LANGUAGE, LocaleMatcher.Direction.WITH_ONE_WAY);
        this.defaultDemotionPerDesiredLocale = getDistanceFloor(indexAndDistance);
    }

    public int testOnlyDistance(ULocale desired, ULocale supported, int threshold, LocaleMatcher.FavorSubtag favorSubtag) {
        LSR supportedLSR = LikelySubtags.INSTANCE.makeMaximizedLsrFrom(supported, false);
        LSR desiredLSR = LikelySubtags.INSTANCE.makeMaximizedLsrFrom(desired, false);
        int indexAndDistance = getBestIndexAndDistance(desiredLSR, new LSR[]{supportedLSR}, 1, shiftDistance(threshold), favorSubtag, LocaleMatcher.Direction.WITH_ONE_WAY);
        return getDistanceFloor(indexAndDistance);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getBestIndexAndDistance(android.icu.impl.locale.LSR r26, android.icu.impl.locale.LSR[] r27, int r28, int r29, android.icu.util.LocaleMatcher.FavorSubtag r30, android.icu.util.LocaleMatcher.Direction r31) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.locale.LocaleDistance.getBestIndexAndDistance(android.icu.impl.locale.LSR, android.icu.impl.locale.LSR[], int, int, android.icu.util.LocaleMatcher$FavorSubtag, android.icu.util.LocaleMatcher$Direction):int");
    }

    private boolean isMatch(LSR desired, LSR supported, int shiftedThreshold, LocaleMatcher.FavorSubtag favorSubtag) {
        return getBestIndexAndDistance(desired, new LSR[]{supported}, 1, shiftedThreshold, favorSubtag, null) >= 0;
    }

    private static final int getDesSuppScriptDistance(BytesTrie iter, long startState, String desired, String supported) {
        int distance;
        int distance2 = trieNext(iter, desired, false);
        if (distance2 >= 0) {
            distance2 = trieNext(iter, supported, true);
        }
        if (distance2 < 0) {
            BytesTrie.Result result = iter.resetToState64(startState).next(42);
            if (desired.equals(supported)) {
                distance = 0;
            } else {
                distance = iter.getValue();
            }
            if (result == BytesTrie.Result.FINAL_VALUE) {
                return distance | 256;
            }
            return distance;
        }
        return distance2;
    }

    private static final int getRegionPartitionsDistance(BytesTrie iter, long startState, String desiredPartitions, String supportedPartitions, int threshold) {
        int d;
        int desLength = desiredPartitions.length();
        int suppLength = supportedPartitions.length();
        if (desLength == 1 && suppLength == 1) {
            BytesTrie.Result result = iter.next(desiredPartitions.charAt(0) | 128);
            if (result.hasNext()) {
                BytesTrie.Result result2 = iter.next(supportedPartitions.charAt(0) | 128);
                if (result2.hasValue()) {
                    return iter.getValue();
                }
            }
            return getFallbackRegionDistance(iter, startState);
        }
        int regionDistance = 0;
        boolean star = false;
        int di = 0;
        while (true) {
            int di2 = di + 1;
            BytesTrie.Result result3 = iter.next(desiredPartitions.charAt(di) | 128);
            if (result3.hasNext()) {
                long desState = suppLength > 1 ? iter.getState64() : 0L;
                int d2 = 0;
                while (true) {
                    int si = d2 + 1;
                    BytesTrie.Result result4 = iter.next(supportedPartitions.charAt(d2) | 128);
                    if (result4.hasValue()) {
                        d = iter.getValue();
                    } else if (star) {
                        d = 0;
                    } else {
                        d = getFallbackRegionDistance(iter, startState);
                        star = true;
                    }
                    if (d > threshold) {
                        return d;
                    }
                    if (regionDistance < d) {
                        regionDistance = d;
                    }
                    if (si >= suppLength) {
                        break;
                    }
                    iter.resetToState64(desState);
                    d2 = si;
                }
            } else if (!star) {
                int d3 = getFallbackRegionDistance(iter, startState);
                if (d3 > threshold) {
                    return d3;
                }
                if (regionDistance < d3) {
                    regionDistance = d3;
                }
                star = true;
            }
            if (di2 < desLength) {
                iter.resetToState64(startState);
                di = di2;
            } else {
                return regionDistance;
            }
        }
    }

    private static final int getFallbackRegionDistance(BytesTrie iter, long startState) {
        iter.resetToState64(startState).next(42);
        int distance = iter.getValue();
        return distance;
    }

    private static final int trieNext(BytesTrie iter, String s, boolean wantValue) {
        if (s.isEmpty()) {
            return -1;
        }
        int i = 0;
        int end = s.length() - 1;
        while (true) {
            int c = s.charAt(i);
            if (i < end) {
                if (!iter.next(c).hasNext()) {
                    return -1;
                }
                i++;
            } else {
                BytesTrie.Result result = iter.next(c | 128);
                if (wantValue) {
                    if (result.hasValue()) {
                        int value = iter.getValue();
                        if (result == BytesTrie.Result.FINAL_VALUE) {
                            return value | 256;
                        }
                        return value;
                    }
                } else if (result.hasNext()) {
                    return 0;
                }
                return -1;
            }
        }
    }

    public String toString() {
        return testOnlyGetDistanceTable().toString();
    }

    private String partitionsForRegion(LSR lsr) {
        int pIndex = this.regionToPartitionsIndex[lsr.regionIndex];
        return this.partitionArrays[pIndex];
    }

    public boolean isParadigmLSR(LSR lsr) {
        for (LSR plsr : this.paradigmLSRs) {
            if (lsr.isEquivalentTo(plsr)) {
                return true;
            }
        }
        return false;
    }

    public int getDefaultScriptDistance() {
        return this.defaultScriptDistance;
    }

    int getDefaultRegionDistance() {
        return this.defaultRegionDistance;
    }

    public int getDefaultDemotionPerDesiredLocale() {
        return this.defaultDemotionPerDesiredLocale;
    }

    public Map<String, Integer> testOnlyGetDistanceTable() {
        Map<String, Integer> map = new TreeMap<>();
        StringBuilder sb = new StringBuilder();
        Iterator<BytesTrie.Entry> iterator2 = this.trie.iterator2();
        while (iterator2.hasNext()) {
            BytesTrie.Entry entry = iterator2.next();
            sb.setLength(0);
            int length = entry.bytesLength();
            for (int i = 0; i < length; i++) {
                byte b = entry.byteAt(i);
                if (b == 42) {
                    sb.append("*-*-");
                } else if (b >= 0) {
                    sb.append((char) b);
                } else {
                    sb.append((char) (b & Bidi.LEVEL_DEFAULT_RTL)).append('-');
                }
            }
            sb.setLength(sb.length() - 1);
            map.put(sb.toString(), Integer.valueOf(entry.value));
        }
        return map;
    }

    public void testOnlyPrintDistanceTable() {
        for (Map.Entry<String, Integer> mapping : testOnlyGetDistanceTable().entrySet()) {
            String suffix = "";
            int value = mapping.getValue().intValue();
            if ((value & 128) != 0) {
                value &= -129;
                suffix = " skip script";
            }
            System.out.println(mapping.getKey() + '=' + value + suffix);
        }
    }
}
