package android.icu.impl;

import android.icu.util.Output;
import android.icu.util.SimpleTimeZone;
import android.icu.util.TimeZone;
import android.icu.util.UResourceBundle;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class ZoneMeta {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean ASSERT = false;
    private static SoftReference<Set<String>> REF_CANONICAL_SYSTEM_LOCATION_ZONES = null;
    private static SoftReference<Set<String>> REF_CANONICAL_SYSTEM_ZONES = null;
    private static SoftReference<Set<String>> REF_SYSTEM_ZONES = null;
    private static final String ZONEINFORESNAME = "zoneinfo64";
    private static final String kCUSTOM_TZ_PREFIX = "GMT";
    private static final String kGMT_ID = "GMT";
    private static final int kMAX_CUSTOM_HOUR = 23;
    private static final int kMAX_CUSTOM_MIN = 59;
    private static final int kMAX_CUSTOM_SEC = 59;
    private static final String kNAMES = "Names";
    private static final String kREGIONS = "Regions";
    private static final String kWorld = "001";
    private static final String kZONES = "Zones";
    private static String[] ZONEIDS = null;
    private static ICUCache<String, String> CANONICAL_ID_CACHE = new SimpleCache();
    private static ICUCache<String, String> REGION_CACHE = new SimpleCache();
    private static ICUCache<String, Boolean> SINGLE_COUNTRY_CACHE = new SimpleCache();
    private static final SystemTimeZoneCache SYSTEM_ZONE_CACHE = new SystemTimeZoneCache();
    private static final CustomTimeZoneCache CUSTOM_ZONE_CACHE = new CustomTimeZoneCache();

    private static synchronized Set<String> getSystemZIDs() {
        Set<String> systemZones;
        synchronized (ZoneMeta.class) {
            systemZones = null;
            if (REF_SYSTEM_ZONES != null) {
                systemZones = REF_SYSTEM_ZONES.get();
            }
            if (systemZones == null) {
                Set<String> systemIDs = new TreeSet<>();
                String[] allIDs = getZoneIDs();
                for (String id : allIDs) {
                    if (!id.equals(TimeZone.UNKNOWN_ZONE_ID)) {
                        systemIDs.add(id);
                    }
                }
                systemZones = Collections.unmodifiableSet(systemIDs);
                REF_SYSTEM_ZONES = new SoftReference<>(systemZones);
            }
        }
        return systemZones;
    }

    private static synchronized Set<String> getCanonicalSystemZIDs() {
        Set<String> canonicalSystemZones;
        synchronized (ZoneMeta.class) {
            canonicalSystemZones = null;
            if (REF_CANONICAL_SYSTEM_ZONES != null) {
                canonicalSystemZones = REF_CANONICAL_SYSTEM_ZONES.get();
            }
            if (canonicalSystemZones == null) {
                Set<String> canonicalSystemIDs = new TreeSet<>();
                String[] allIDs = getZoneIDs();
                for (String id : allIDs) {
                    if (!id.equals(TimeZone.UNKNOWN_ZONE_ID)) {
                        String canonicalID = getCanonicalCLDRID(id);
                        if (id.equals(canonicalID)) {
                            canonicalSystemIDs.add(id);
                        }
                    }
                }
                canonicalSystemZones = Collections.unmodifiableSet(canonicalSystemIDs);
                REF_CANONICAL_SYSTEM_ZONES = new SoftReference<>(canonicalSystemZones);
            }
        }
        return canonicalSystemZones;
    }

    private static synchronized Set<String> getCanonicalSystemLocationZIDs() {
        Set<String> canonicalSystemLocationZones;
        String region;
        synchronized (ZoneMeta.class) {
            canonicalSystemLocationZones = null;
            if (REF_CANONICAL_SYSTEM_LOCATION_ZONES != null) {
                canonicalSystemLocationZones = REF_CANONICAL_SYSTEM_LOCATION_ZONES.get();
            }
            if (canonicalSystemLocationZones == null) {
                Set<String> canonicalSystemLocationIDs = new TreeSet<>();
                String[] allIDs = getZoneIDs();
                for (String id : allIDs) {
                    if (!id.equals(TimeZone.UNKNOWN_ZONE_ID)) {
                        String canonicalID = getCanonicalCLDRID(id);
                        if (id.equals(canonicalID) && (region = getRegion(id)) != null && !region.equals("001")) {
                            canonicalSystemLocationIDs.add(id);
                        }
                    }
                }
                canonicalSystemLocationZones = Collections.unmodifiableSet(canonicalSystemLocationIDs);
                REF_CANONICAL_SYSTEM_LOCATION_ZONES = new SoftReference<>(canonicalSystemLocationZones);
            }
        }
        return canonicalSystemLocationZones;
    }

    public static Set<String> getAvailableIDs(TimeZone.SystemTimeZoneType type, String region, Integer rawOffset) {
        Set<String> baseSet;
        TimeZone z;
        switch (type) {
            case ANY:
                baseSet = getSystemZIDs();
                break;
            case CANONICAL:
                baseSet = getCanonicalSystemZIDs();
                break;
            case CANONICAL_LOCATION:
                baseSet = getCanonicalSystemLocationZIDs();
                break;
            default:
                throw new IllegalArgumentException("Unknown SystemTimeZoneType");
        }
        if (region == null && rawOffset == null) {
            return baseSet;
        }
        if (region != null) {
            region = region.toUpperCase(Locale.ENGLISH);
        }
        Set<String> result = new TreeSet<>();
        for (String id : baseSet) {
            if (region != null) {
                String r = getRegion(id);
                if (!region.equals(r)) {
                }
            }
            if (rawOffset == null || ((z = getSystemTimeZone(id)) != null && rawOffset.equals(Integer.valueOf(z.getRawOffset())))) {
                result.add(id);
            }
        }
        if (result.isEmpty()) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(result);
    }

    public static synchronized int countEquivalentIDs(String id) {
        int count;
        synchronized (ZoneMeta.class) {
            count = 0;
            UResourceBundle res = openOlsonResource(null, id);
            if (res != null) {
                try {
                    UResourceBundle links = res.get("links");
                    int[] v = links.getIntVector();
                    count = v.length;
                } catch (MissingResourceException e) {
                }
            }
        }
        return count;
    }

    public static synchronized String getEquivalentID(String id, int index) {
        String result;
        synchronized (ZoneMeta.class) {
            result = "";
            if (index >= 0) {
                UResourceBundle res = openOlsonResource(null, id);
                if (res != null) {
                    int zoneIdx = -1;
                    try {
                        UResourceBundle links = res.get("links");
                        int[] zones = links.getIntVector();
                        if (index < zones.length) {
                            zoneIdx = zones[index];
                        }
                    } catch (MissingResourceException e) {
                    }
                    if (zoneIdx >= 0) {
                        String tmp = getZoneID(zoneIdx);
                        if (tmp != null) {
                            result = tmp;
                        }
                    }
                }
            }
        }
        return result;
    }

    private static synchronized String[] getZoneIDs() {
        String[] strArr;
        synchronized (ZoneMeta.class) {
            if (ZONEIDS == null) {
                try {
                    UResourceBundle top = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, ZONEINFORESNAME, ICUResourceBundle.ICU_DATA_CLASS_LOADER);
                    ZONEIDS = top.getStringArray(kNAMES);
                } catch (MissingResourceException e) {
                }
            }
            if (ZONEIDS == null) {
                ZONEIDS = new String[0];
            }
            strArr = ZONEIDS;
        }
        return strArr;
    }

    private static String getZoneID(int idx) {
        if (idx >= 0) {
            String[] ids = getZoneIDs();
            if (idx < ids.length) {
                return ids[idx];
            }
            return null;
        }
        return null;
    }

    private static int getZoneIndex(String zid) {
        String[] all = getZoneIDs();
        if (all.length <= 0) {
            return -1;
        }
        int start = 0;
        int limit = all.length;
        int lastMid = Integer.MAX_VALUE;
        while (true) {
            int mid = (start + limit) / 2;
            if (lastMid == mid) {
                return -1;
            }
            lastMid = mid;
            int r = zid.compareTo(all[mid]);
            if (r == 0) {
                return mid;
            }
            if (r < 0) {
                limit = mid;
            } else {
                start = mid;
            }
        }
    }

    public static String getCanonicalCLDRID(TimeZone tz) {
        if (tz instanceof OlsonTimeZone) {
            return ((OlsonTimeZone) tz).getCanonicalID();
        }
        return getCanonicalCLDRID(tz.getID());
    }

    public static String getCanonicalCLDRID(String tzid) {
        String canonical = CANONICAL_ID_CACHE.get(tzid);
        if (canonical == null) {
            canonical = findCLDRCanonicalID(tzid);
            if (canonical == null) {
                try {
                    int zoneIdx = getZoneIndex(tzid);
                    if (zoneIdx >= 0) {
                        UResourceBundle top = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, ZONEINFORESNAME, ICUResourceBundle.ICU_DATA_CLASS_LOADER);
                        UResourceBundle zones = top.get(kZONES);
                        UResourceBundle zone = zones.get(zoneIdx);
                        if (zone.getType() == 7) {
                            tzid = getZoneID(zone.getInt());
                            canonical = findCLDRCanonicalID(tzid);
                        }
                        if (canonical == null) {
                            canonical = tzid;
                        }
                    }
                } catch (MissingResourceException e) {
                }
            }
            if (canonical != null) {
                CANONICAL_ID_CACHE.put(tzid, canonical);
            }
        }
        return canonical;
    }

    private static String findCLDRCanonicalID(String tzid) {
        String canonical = null;
        String tzidKey = tzid.replace('/', ':');
        try {
            UResourceBundle keyTypeData = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "keyTypeData", ICUResourceBundle.ICU_DATA_CLASS_LOADER);
            UResourceBundle typeMap = keyTypeData.get("typeMap");
            UResourceBundle typeKeys = typeMap.get("timezone");
            try {
                typeKeys.get(tzidKey);
                canonical = tzid;
            } catch (MissingResourceException e) {
            }
            if (canonical == null) {
                UResourceBundle typeAlias = keyTypeData.get("typeAlias");
                UResourceBundle aliasesForKey = typeAlias.get("timezone");
                return aliasesForKey.getString(tzidKey);
            }
            return canonical;
        } catch (MissingResourceException e2) {
            return canonical;
        }
    }

    public static String getIanaID(String tzid) {
        String canonicalID = getCanonicalCLDRID(tzid);
        if (canonicalID == null) {
            return null;
        }
        UResourceBundle keyTypeData = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "keyTypeData", ICUResourceBundle.ICU_DATA_CLASS_LOADER);
        UResourceBundle ianaMap = keyTypeData.get("ianaMap");
        UResourceBundle ianaTzMap = ianaMap.get("timezone");
        try {
            return ianaTzMap.getString(canonicalID.replace('/', ':'));
        } catch (MissingResourceException e) {
            return canonicalID;
        }
    }

    public static String getRegion(String tzid) {
        int zoneIdx;
        String region = REGION_CACHE.get(tzid);
        if (region == null && (zoneIdx = getZoneIndex(tzid)) >= 0) {
            try {
                UResourceBundle top = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, ZONEINFORESNAME, ICUResourceBundle.ICU_DATA_CLASS_LOADER);
                UResourceBundle regions = top.get(kREGIONS);
                if (zoneIdx < regions.getSize()) {
                    region = regions.getString(zoneIdx);
                }
            } catch (MissingResourceException e) {
            }
            if (region != null) {
                REGION_CACHE.put(tzid, region);
            }
        }
        return region;
    }

    public static String getCanonicalCountry(String tzid) {
        String country = getRegion(tzid);
        if (country != null && country.equals("001")) {
            return null;
        }
        return country;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.Boolean] */
    public static String getCanonicalCountry(String tzid, Output<Boolean> isPrimary) {
        isPrimary.value = Boolean.FALSE;
        String country = getRegion(tzid);
        if (country != null && country.equals("001")) {
            return null;
        }
        Boolean singleZone = SINGLE_COUNTRY_CACHE.get(tzid);
        if (singleZone == null) {
            Set<String> ids = TimeZone.getAvailableIDs(TimeZone.SystemTimeZoneType.CANONICAL_LOCATION, country, null);
            singleZone = Boolean.valueOf(ids.size() <= 1);
            SINGLE_COUNTRY_CACHE.put(tzid, singleZone);
        }
        if (singleZone.booleanValue()) {
            isPrimary.value = Boolean.TRUE;
        } else {
            try {
                UResourceBundle bundle = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "metaZones");
                UResourceBundle primaryZones = bundle.get("primaryZones");
                String primaryZone = primaryZones.getString(country);
                if (tzid.equals(primaryZone)) {
                    isPrimary.value = Boolean.TRUE;
                } else {
                    String canonicalID = getCanonicalCLDRID(tzid);
                    if (canonicalID != null && canonicalID.equals(primaryZone)) {
                        isPrimary.value = Boolean.TRUE;
                    }
                }
            } catch (MissingResourceException e) {
            }
        }
        return country;
    }

    public static UResourceBundle openOlsonResource(UResourceBundle top, String id) {
        int zoneIdx = getZoneIndex(id);
        if (zoneIdx < 0) {
            return null;
        }
        if (top == null) {
            try {
                top = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, ZONEINFORESNAME, ICUResourceBundle.ICU_DATA_CLASS_LOADER);
            } catch (MissingResourceException e) {
                return null;
            }
        }
        UResourceBundle zones = top.get(kZONES);
        UResourceBundle zone = zones.get(zoneIdx);
        if (zone.getType() == 7) {
            zone = zones.get(zone.getInt());
        }
        UResourceBundle res = zone;
        return res;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class SystemTimeZoneCache extends SoftCache<String, OlsonTimeZone, String> {
        private SystemTimeZoneCache() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.icu.impl.CacheBase
        public OlsonTimeZone createInstance(String key, String data) {
            OlsonTimeZone tz = null;
            try {
                UResourceBundle top = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, ZoneMeta.ZONEINFORESNAME, ICUResourceBundle.ICU_DATA_CLASS_LOADER);
                UResourceBundle res = ZoneMeta.openOlsonResource(top, data);
                if (res == null) {
                    return null;
                }
                tz = new OlsonTimeZone(top, res, data);
                tz.freeze();
                return tz;
            } catch (MissingResourceException e) {
                return tz;
            }
        }
    }

    public static OlsonTimeZone getSystemTimeZone(String id) {
        return SYSTEM_ZONE_CACHE.getInstance(id, id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class CustomTimeZoneCache extends SoftCache<Integer, SimpleTimeZone, int[]> {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private CustomTimeZoneCache() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.icu.impl.CacheBase
        public SimpleTimeZone createInstance(Integer key, int[] data) {
            String id = ZoneMeta.formatCustomID(data[1], data[2], data[3], data[0] < 0);
            int offset = data[0] * ((((data[1] * 60) + data[2]) * 60) + data[3]) * 1000;
            SimpleTimeZone tz = new SimpleTimeZone(offset, id);
            tz.freeze();
            return tz;
        }
    }

    public static SimpleTimeZone getCustomTimeZone(String id) {
        int[] fields = new int[4];
        if (parseCustomID(id, fields)) {
            Integer key = Integer.valueOf(fields[0] * (fields[1] | (fields[2] << 5) | (fields[3] << 11)));
            return CUSTOM_ZONE_CACHE.getInstance(key, fields);
        }
        return null;
    }

    public static String getCustomID(String id) {
        int[] fields = new int[4];
        if (parseCustomID(id, fields)) {
            return formatCustomID(fields[1], fields[2], fields[3], fields[0] < 0);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0057. Please report as an issue. */
    static boolean parseCustomID(String id, int[] fields) {
        if (id != null && id.length() > "GMT".length() && id.substring(0, 3).equalsIgnoreCase("GMT")) {
            int sign = 1;
            int min = 0;
            int sec = 0;
            int[] pos = {"GMT".length()};
            if (id.charAt(pos[0]) == '-') {
                sign = -1;
            } else if (id.charAt(pos[0]) != '+') {
                return false;
            }
            pos[0] = pos[0] + 1;
            int start = pos[0];
            int hour = Utility.parseNumber(id, pos, 10);
            if (pos[0] != id.length()) {
                if (pos[0] - start < 1 || pos[0] - start > 2 || id.charAt(pos[0]) != ':') {
                    return false;
                }
                pos[0] = pos[0] + 1;
                if (id.length() == pos[0]) {
                    return false;
                }
                int start2 = pos[0];
                min = Utility.parseNumber(id, pos, 10);
                if (pos[0] - start2 != 2) {
                    return false;
                }
                if (id.length() > pos[0]) {
                    if (id.charAt(pos[0]) != ':') {
                        return false;
                    }
                    pos[0] = pos[0] + 1;
                    int start3 = pos[0];
                    sec = Utility.parseNumber(id, pos, 10);
                    if (pos[0] - start3 != 2 || id.length() > pos[0]) {
                        return false;
                    }
                }
            } else {
                int length = pos[0] - start;
                switch (length) {
                    case 1:
                    case 2:
                        break;
                    case 3:
                    case 4:
                        min = hour % 100;
                        hour /= 100;
                        break;
                    case 5:
                    case 6:
                        sec = hour % 100;
                        min = (hour / 100) % 100;
                        hour /= 10000;
                        break;
                    default:
                        return false;
                }
            }
            if (hour <= 23 && min <= 59 && sec <= 59) {
                if (fields != null) {
                    if (fields.length >= 1) {
                        fields[0] = sign;
                    }
                    if (fields.length >= 2) {
                        fields[1] = hour;
                    }
                    if (fields.length >= 3) {
                        fields[2] = min;
                    }
                    if (fields.length >= 4) {
                        fields[3] = sec;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static SimpleTimeZone getCustomTimeZone(int offset) {
        boolean negative = false;
        int tmp = offset;
        if (offset < 0) {
            negative = true;
            tmp = -offset;
        }
        int tmp2 = tmp / 1000;
        int sec = tmp2 % 60;
        int tmp3 = tmp2 / 60;
        int min = tmp3 % 60;
        int hour = tmp3 / 60;
        String zid = formatCustomID(hour, min, sec, negative);
        return new SimpleTimeZone(offset, zid);
    }

    static String formatCustomID(int hour, int min, int sec, boolean negative) {
        StringBuilder zid = new StringBuilder("GMT");
        if (hour != 0 || min != 0) {
            if (negative) {
                zid.append('-');
            } else {
                zid.append('+');
            }
            if (hour < 10) {
                zid.append('0');
            }
            zid.append(hour);
            zid.append(':');
            if (min < 10) {
                zid.append('0');
            }
            zid.append(min);
            if (sec != 0) {
                zid.append(':');
                if (sec < 10) {
                    zid.append('0');
                }
                zid.append(sec);
            }
        }
        return zid.toString();
    }

    public static String getShortID(TimeZone tz) {
        String canonicalID;
        if (tz instanceof OlsonTimeZone) {
            canonicalID = ((OlsonTimeZone) tz).getCanonicalID();
        } else {
            canonicalID = getCanonicalCLDRID(tz.getID());
        }
        if (canonicalID == null) {
            return null;
        }
        return getShortIDFromCanonical(canonicalID);
    }

    public static String getShortID(String id) {
        String canonicalID = getCanonicalCLDRID(id);
        if (canonicalID == null) {
            return null;
        }
        return getShortIDFromCanonical(canonicalID);
    }

    private static String getShortIDFromCanonical(String canonicalID) {
        String tzidKey = canonicalID.replace('/', ':');
        try {
            UResourceBundle keyTypeData = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "keyTypeData", ICUResourceBundle.ICU_DATA_CLASS_LOADER);
            UResourceBundle typeMap = keyTypeData.get("typeMap");
            UResourceBundle typeKeys = typeMap.get("timezone");
            String shortID = typeKeys.getString(tzidKey);
            return shortID;
        } catch (MissingResourceException e) {
            return null;
        }
    }
}
