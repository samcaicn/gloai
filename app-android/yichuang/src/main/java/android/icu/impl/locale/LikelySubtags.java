package android.icu.impl.locale;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.UResource;
import android.icu.text.Bidi;
import android.icu.util.BytesTrie;
import android.icu.util.Region;
import android.icu.util.ULocale;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.TreeMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class LikelySubtags {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG_OUTPUT = false;
    public static final LikelySubtags INSTANCE = new LikelySubtags(Data.load());
    private static final String PSEUDO_ACCENTS_PREFIX = "'";
    private static final String PSEUDO_BIDI_PREFIX = "+";
    private static final String PSEUDO_CRACKED_PREFIX = ",";
    public static final int SKIP_SCRIPT = 1;
    private final int defaultLsrIndex;
    private final Map<String, String> languageAliases;
    private final LSR[] lsrs;
    private final Map<String, String> regionAliases;
    private final BytesTrie trie;
    private final long[] trieFirstLetterStates = new long[26];
    private final long trieUndState;
    private final long trieUndZzzzState;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Data {
        public final Map<String, String> languageAliases;
        public final LSR[] lsrs;
        public final Map<String, String> regionAliases;
        public final byte[] trie;

        public Data(Map<String, String> languageAliases, Map<String, String> regionAliases, byte[] trie, LSR[] lsrs) {
            this.languageAliases = languageAliases;
            this.regionAliases = regionAliases;
            this.trie = trie;
            this.lsrs = lsrs;
        }

        private static UResource.Value getValue(UResource.Table table, String key, UResource.Value value) {
            if (!table.findValue(key, value)) {
                throw new MissingResourceException("langInfo.res missing data", "", "likely/" + key);
            }
            return value;
        }

        public static Data load() throws MissingResourceException {
            Map<String, String> languageAliases;
            Map<String, String> regionAliases;
            ICUResourceBundle langInfo = ICUResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "langInfo", ICUResourceBundle.ICU_DATA_CLASS_LOADER, ICUResourceBundle.OpenType.DIRECT);
            UResource.Value value = langInfo.getValueWithFallback("likely");
            UResource.Table likelyTable = value.getTable();
            if (likelyTable.findValue("languageAliases", value)) {
                String[] pairs = value.getStringArray();
                languageAliases = new HashMap<>(pairs.length / 2);
                for (int i = 0; i < pairs.length; i += 2) {
                    languageAliases.put(pairs[i], pairs[i + 1]);
                }
            } else {
                languageAliases = Collections.emptyMap();
            }
            if (likelyTable.findValue("regionAliases", value)) {
                String[] pairs2 = value.getStringArray();
                regionAliases = new HashMap<>(pairs2.length / 2);
                for (int i2 = 0; i2 < pairs2.length; i2 += 2) {
                    regionAliases.put(pairs2[i2], pairs2[i2 + 1]);
                }
            } else {
                regionAliases = Collections.emptyMap();
            }
            ByteBuffer buffer = getValue(likelyTable, "trie", value).getBinary();
            byte[] trie = new byte[buffer.remaining()];
            buffer.get(trie);
            String[] m49 = getValue(likelyTable, "m49", value).getStringArray();
            LSR[] lsrs = LSR.decodeInts(getValue(likelyTable, "lsrnum", value).getIntVector(), m49);
            return new Data(languageAliases, regionAliases, trie, lsrs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || !getClass().equals(other.getClass())) {
                return false;
            }
            Data od = (Data) other;
            if (this.languageAliases.equals(od.languageAliases) && this.regionAliases.equals(od.regionAliases) && Arrays.equals(this.trie, od.trie) && Arrays.equals(this.lsrs, od.lsrs)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return 1;
        }
    }

    private LikelySubtags(Data data) {
        this.languageAliases = data.languageAliases;
        this.regionAliases = data.regionAliases;
        this.trie = new BytesTrie(data.trie, 0);
        this.lsrs = data.lsrs;
        this.trie.next(42);
        this.trieUndState = this.trie.getState64();
        this.trie.next(42);
        this.trieUndZzzzState = this.trie.getState64();
        this.trie.next(42);
        this.defaultLsrIndex = this.trie.getValue();
        this.trie.reset();
        for (char c = 'a'; c <= 'z'; c = (char) (c + 1)) {
            BytesTrie.Result result = this.trie.next(c);
            if (result == BytesTrie.Result.NO_VALUE) {
                this.trieFirstLetterStates[c - 'a'] = this.trie.getState64();
            }
            this.trie.reset();
        }
    }

    public ULocale canonicalize(ULocale locale) {
        String lang = locale.getLanguage();
        String lang2 = this.languageAliases.get(lang);
        String region = locale.getCountry();
        String region2 = this.regionAliases.get(region);
        if (lang2 != null || region2 != null) {
            return new ULocale(lang2 == null ? lang : lang2, locale.getScript(), region2 == null ? region : region2);
        }
        return locale;
    }

    private static String getCanonical(Map<String, String> aliases, String alias) {
        String canonical = aliases.get(alias);
        return canonical == null ? alias : canonical;
    }

    public LSR makeMaximizedLsrFrom(ULocale locale, boolean returnInputIfUnmatch) {
        String name = locale.getName();
        if (name.startsWith("@x=")) {
            String tag = locale.toLanguageTag();
            return new LSR(tag, "", "", 7);
        }
        LSR max = makeMaximizedLsr(locale.getLanguage(), locale.getScript(), locale.getCountry(), locale.getVariant(), returnInputIfUnmatch);
        if (max.language.isEmpty() && max.script.isEmpty() && max.region.isEmpty()) {
            return new LSR(locale.getLanguage(), locale.getScript(), locale.getCountry(), 7);
        }
        return max;
    }

    public LSR makeMaximizedLsrFrom(Locale locale) {
        String tag = locale.toLanguageTag();
        if (tag.startsWith("x-") || tag.startsWith("und-x-")) {
            return new LSR(tag, "", "", 7);
        }
        return makeMaximizedLsr(locale.getLanguage(), locale.getScript(), locale.getCountry(), locale.getVariant(), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ce, code lost:
    
        if (r13.equals("PSBIDI") != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.icu.impl.locale.LSR makeMaximizedLsr(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.locale.LikelySubtags.makeMaximizedLsr(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):android.icu.impl.locale.LSR");
    }

    private boolean isMacroregion(String region) {
        Region.RegionType type = Region.getInstance(region).getType();
        return type == Region.RegionType.WORLD || type == Region.RegionType.CONTINENT || type == Region.RegionType.SUBCONTINENT;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.icu.impl.locale.LSR maximize(java.lang.String r21, java.lang.String r22, java.lang.String r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.locale.LikelySubtags.maximize(java.lang.String, java.lang.String, java.lang.String, boolean):android.icu.impl.locale.LSR");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int compareLikely(LSR lsr, LSR other, int likelyInfo) {
        int index;
        int index2;
        if (!lsr.language.equals(other.language)) {
            return -4;
        }
        if (!lsr.script.equals(other.script)) {
            if (likelyInfo >= 0 && (likelyInfo & 2) == 0) {
                index2 = likelyInfo >> 2;
            } else {
                index2 = getLikelyIndex(lsr.language, "");
                likelyInfo = index2 << 2;
            }
            LSR likely = this.lsrs[index2];
            if (lsr.script.equals(likely.script)) {
                return likelyInfo | 1;
            }
            return likelyInfo & (-2);
        }
        if (!lsr.region.equals(other.region)) {
            if (likelyInfo >= 0 && (likelyInfo & 2) != 0) {
                index = likelyInfo >> 2;
            } else {
                index = getLikelyIndex(lsr.language, lsr.region);
                likelyInfo = (index << 2) | 2;
            }
            LSR likely2 = this.lsrs[index];
            if (lsr.region.equals(likely2.region)) {
                return likelyInfo | 1;
            }
            return likelyInfo & (-2);
        }
        return likelyInfo & (-2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getLikelyIndex(java.lang.String r12, java.lang.String r13) {
        /*
            r11 = this;
            java.lang.String r0 = "und"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto La
            java.lang.String r12 = ""
        La:
            java.lang.String r0 = "Zzzz"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r13 = ""
        L14:
            android.icu.util.BytesTrie r0 = new android.icu.util.BytesTrie
            android.icu.util.BytesTrie r1 = r11.trie
            r0.<init>(r1)
            int r1 = r12.length()
            r2 = 2
            r3 = 1
            r4 = 0
            r6 = 0
            if (r1 < r2) goto L45
            char r1 = r12.charAt(r6)
            int r1 = r1 + (-97)
            r2 = r1
            if (r1 < 0) goto L45
            r1 = 25
            if (r2 > r1) goto L45
            long[] r1 = r11.trieFirstLetterStates
            r7 = r1[r2]
            r9 = r7
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 == 0) goto L45
            android.icu.util.BytesTrie r1 = r0.resetToState64(r9)
            int r1 = trieNext(r1, r12, r3)
            goto L49
        L45:
            int r1 = trieNext(r0, r12, r6)
        L49:
            if (r1 < 0) goto L50
            long r7 = r0.getState64()
            goto L57
        L50:
            long r7 = r11.trieUndState
            r0.resetToState64(r7)
            r7 = 0
        L57:
            java.lang.String r2 = ""
            if (r1 <= 0) goto L5f
            if (r1 != r3) goto L80
            r1 = 0
            goto L80
        L5f:
            int r1 = trieNext(r0, r13, r6)
            if (r1 < 0) goto L6a
            long r7 = r0.getState64()
            goto L80
        L6a:
            int r3 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r3 != 0) goto L74
            long r3 = r11.trieUndZzzzState
            r0.resetToState64(r3)
            goto L80
        L74:
            r0.resetToState64(r7)
            int r1 = trieNext(r0, r2, r6)
            long r7 = r0.getState64()
        L80:
            if (r1 <= 0) goto L83
            goto L88
        L83:
            int r1 = trieNext(r0, r2, r6)
        L88:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.locale.LikelySubtags.getLikelyIndex(java.lang.String, java.lang.String):int");
    }

    private static final int trieNext(BytesTrie iter, String s, int i) {
        BytesTrie.Result result;
        if (s.isEmpty()) {
            result = iter.next(42);
        } else {
            int end = s.length() - 1;
            while (true) {
                int c = s.charAt(i);
                if (i < end) {
                    if (!iter.next(c).hasNext()) {
                        return -1;
                    }
                    i++;
                } else {
                    BytesTrie.Result result2 = iter.next(c | 128);
                    result = result2;
                    break;
                }
            }
        }
        switch (result) {
            case NO_MATCH:
                return -1;
            case NO_VALUE:
                return 0;
            case INTERMEDIATE_VALUE:
                return 1;
            case FINAL_VALUE:
                return iter.getValue();
            default:
                return -1;
        }
    }

    public LSR minimizeSubtags(String languageIn, String scriptIn, String regionIn, ULocale.Minimize fieldToFavor) {
        LSR max = maximize(languageIn, scriptIn, regionIn, true);
        if (!max.language.isEmpty() || !max.region.isEmpty() || !max.script.isEmpty()) {
            LSR test = maximize(max.language, "", "", true);
            if (test.isEquivalentTo(max)) {
                return new LSR(max.language, "", "", 0);
            }
            if (ULocale.Minimize.FAVOR_REGION == fieldToFavor) {
                LSR test2 = maximize(max.language, "", max.region, true);
                if (!test2.isEquivalentTo(max)) {
                    LSR test3 = maximize(max.language, max.script, "", true);
                    if (test3.isEquivalentTo(max)) {
                        return new LSR(max.language, max.script, "", 0);
                    }
                } else {
                    return new LSR(max.language, "", max.region, 0);
                }
            } else {
                LSR test4 = maximize(max.language, max.script, "", true);
                if (!test4.isEquivalentTo(max)) {
                    LSR test5 = maximize(max.language, "", max.region, true);
                    if (test5.isEquivalentTo(max)) {
                        return new LSR(max.language, "", max.region, 0);
                    }
                } else {
                    return new LSR(max.language, max.script, "", 0);
                }
            }
            return new LSR(max.language, max.script, max.region, 0);
        }
        return new LSR(languageIn, scriptIn, regionIn, 7);
    }

    private Map<String, LSR> getTable() {
        Map<String, LSR> map = new TreeMap<>();
        StringBuilder sb = new StringBuilder();
        Iterator<BytesTrie.Entry> iterator2 = this.trie.iterator2();
        while (iterator2.hasNext()) {
            BytesTrie.Entry entry = iterator2.next();
            sb.setLength(0);
            int length = entry.bytesLength();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                byte b = entry.byteAt(i);
                if (b == 42) {
                    sb.append("*-");
                } else if (b >= 0) {
                    sb.append((char) b);
                } else {
                    sb.append((char) (b & Bidi.LEVEL_DEFAULT_RTL)).append('-');
                }
                i = i2;
            }
            sb.setLength(sb.length() - 1);
            map.put(sb.toString(), this.lsrs[entry.value]);
        }
        return map;
    }

    public String toString() {
        return getTable().toString();
    }
}
