package android.icu.impl.locale;

import android.icu.impl.locale.LSR;
import android.icu.lang.UCharacter;
import android.icu.lang.UProperty;
import android.icu.lang.UScript;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class LSR {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final boolean DEBUG_OUTPUT = false;
    public static final int DONT_CARE_FLAGS = 0;
    public static final int EXPLICIT_LANGUAGE = 4;
    public static final int EXPLICIT_LSR = 7;
    public static final int EXPLICIT_REGION = 1;
    public static final int EXPLICIT_SCRIPT = 2;
    public static final int IMPLICIT_LSR = 0;
    public static final int REGION_INDEX_LIMIT = 1677;
    public final int flags;
    public final String language;
    public final String region;
    final int regionIndex;
    public final String script;

    public LSR(String language, String script, String region, int flags) {
        this.language = language;
        this.script = script;
        this.region = region;
        this.regionIndex = indexForRegion(region);
        this.flags = flags;
    }

    public static final int indexForRegion(String region) {
        int a;
        int b;
        int c;
        int b2;
        if (region.length() == 2) {
            int a2 = region.charAt(0) - 'A';
            if (a2 < 0 || 25 < a2 || region.charAt(1) - 'A' < 0 || 25 < b2) {
                return 0;
            }
            return (a2 * 26) + b2 + 1001;
        }
        if (region.length() != 3 || region.charAt(0) - '0' < 0 || 9 < a || region.charAt(1) - '0' < 0 || 9 < b || region.charAt(2) - '0' < 0 || 9 < c) {
            return 0;
        }
        return (((a * 10) + b) * 10) + c + 1;
    }

    public String toString() {
        StringBuilder result = new StringBuilder(this.language);
        if (!this.script.isEmpty()) {
            result.append('-').append(this.script);
        }
        if (!this.region.isEmpty()) {
            result.append('-').append(this.region);
        }
        return result.toString();
    }

    public boolean isEquivalentTo(LSR other) {
        return this.language.equals(other.language) && this.script.equals(other.script) && this.region.equals(other.region);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && obj.getClass() == getClass()) {
                LSR other = (LSR) obj;
                if (!this.language.equals(other.language) || !this.script.equals(other.script) || !this.region.equals(other.region) || this.flags != other.flags) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Objects.hash(this.language, this.script, this.region, Integer.valueOf(this.flags));
    }

    private int encodeLanguageToInt() {
        return (this.language.charAt(0) - 'a') + 1 + (((this.language.charAt(1) - 'a') + 1) * 27) + (this.language.length() != 2 ? ((this.language.charAt(2) - 'a') + 1) * 729 : 0);
    }

    private int encodeScriptToInt() {
        int ret = UScript.getCodeFromName(this.script);
        return ret;
    }

    private int encodeRegionToInt(List<String> m49) {
        if (this.region.length() == 3) {
            int index = m49.indexOf(this.region);
            if (index < 0) {
                throw new IllegalStateException("Please add '" + this.region + "' to M49 in LocaleDistanceMapper.java");
            }
            return index;
        }
        return (this.region.charAt(0) - 'A') + 1 + (((this.region.charAt(1) - 'A') + 1) * 27);
    }

    public int encodeToIntForResource(List<String> m49) {
        return (encodeLanguageToInt() + (encodeRegionToInt(m49) * 19683)) | (encodeScriptToInt() << 24);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class CachedDecoder {
        private final String[] m49;
        private static final String[] DECODED_ZERO = {"", "", ""};
        private static final String[] DECODED_ONE = {"skip", "script", ""};
        private final HashMap<Integer, String> langsCache = new HashMap<>(556);
        private final HashMap<Integer, String> scriptsCache = new HashMap<>(UCharacter.getIntPropertyMaxValue(UProperty.SCRIPT));
        private final HashMap<Integer, String> regionsCache = new HashMap<>(253);

        CachedDecoder(String[] m49) {
            this.m49 = m49;
        }

        String[] decode(int encoded) {
            String region;
            if (encoded == 0) {
                return DECODED_ZERO;
            }
            if (encoded == 1) {
                return DECODED_ONE;
            }
            int encodedLang = encoded & 16777215;
            String lang = this.langsCache.computeIfAbsent(Integer.valueOf(encodedLang % 19683), new Function() { // from class: android.icu.impl.locale.LSR$CachedDecoder$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String language;
                    language = LSR.CachedDecoder.toLanguage(((Integer) obj).intValue());
                    return language;
                }
            });
            int encodedScript = (encoded >> 24) & 255;
            String script = this.scriptsCache.computeIfAbsent(Integer.valueOf(encodedScript), new Function() { // from class: android.icu.impl.locale.LSR$CachedDecoder$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return UScript.getShortName(((Integer) obj).intValue());
                }
            });
            int encodedRegion = ((16777215 & encoded) / 19683) % 729;
            if (encodedRegion < 27) {
                region = this.m49[encodedRegion];
            } else {
                region = this.regionsCache.computeIfAbsent(Integer.valueOf(encodedRegion), new Function() { // from class: android.icu.impl.locale.LSR$CachedDecoder$$ExternalSyntheticLambda2
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        String region2;
                        region2 = LSR.CachedDecoder.toRegion(((Integer) obj).intValue());
                        return region2;
                    }
                });
            }
            return new String[]{lang, script, region};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String toLanguage(int encoded) {
            StringBuilder res = new StringBuilder(3);
            res.append((char) (((encoded % 27) - 1) + 97));
            res.append((char) ((((encoded / 27) % 27) - 1) + 97));
            if (encoded / 729 != 0) {
                res.append((char) (((encoded / 729) - 1) + 97));
            }
            return res.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String toRegion(int encoded) {
            StringBuilder res = new StringBuilder(3);
            res.append((char) (((encoded % 27) - 1) + 65));
            res.append((char) ((((encoded / 27) % 27) - 1) + 65));
            return res.toString();
        }
    }

    public static LSR[] decodeInts(int[] nums, String[] m49) {
        LSR[] lsrs = new LSR[nums.length];
        CachedDecoder decoder = new CachedDecoder(m49);
        for (int i = 0; i < nums.length; i++) {
            int encoded = nums[i];
            String[] lsrStrings = decoder.decode(encoded);
            lsrs[i] = new LSR(lsrStrings[0], lsrStrings[1], lsrStrings[2], 0);
        }
        return lsrs;
    }
}
