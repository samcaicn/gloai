package android.icu.impl.coll;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class CollationLoader {
    private static volatile String rootRules = null;

    private CollationLoader() {
    }

    private static void loadRootRules() {
        if (rootRules != null) {
            return;
        }
        synchronized (CollationLoader.class) {
            if (rootRules == null) {
                UResourceBundle rootBundle = UResourceBundle.getBundleInstance(ICUData.ICU_COLLATION_BASE_NAME, ULocale.ROOT);
                rootRules = rootBundle.getString("UCARules");
            }
        }
    }

    public static String getRootRules() {
        loadRootRules();
        return rootRules;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static final class ASCII {
        private ASCII() {
        }

        static String toLowerCase(String s) {
            int i = 0;
            while (i < s.length()) {
                char c = s.charAt(i);
                if ('A' > c || c > 'Z') {
                    i++;
                } else {
                    StringBuilder sb = new StringBuilder(s.length());
                    sb.append((CharSequence) s, 0, i).append((char) (c + ' '));
                    while (true) {
                        i++;
                        if (i < s.length()) {
                            char c2 = s.charAt(i);
                            if ('A' <= c2 && c2 <= 'Z') {
                                c2 = (char) (c2 + ' ');
                            }
                            sb.append(c2);
                        } else {
                            return sb.toString();
                        }
                    }
                }
            }
            return s;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String loadRules(ULocale locale, String collationType) {
        UResourceBundle bundle = UResourceBundle.getBundleInstance(ICUData.ICU_COLLATION_BASE_NAME, locale);
        UResourceBundle data = ((ICUResourceBundle) bundle).getWithFallback("collations/" + ASCII.toLowerCase(collationType));
        String rules = data.getString("Sequence");
        return rules;
    }

    private static final UResourceBundle findWithFallback(UResourceBundle table, String entryName) {
        return ((ICUResourceBundle) table).findWithFallback(entryName);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r8.equals("root") != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bd, code lost:
    
        if (r5.equals("root") != false) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.icu.util.ULocale] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, android.icu.util.ULocale] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.icu.util.ULocale] */
    /* JADX WARN: Type inference failed for: r7v4, types: [T, java.lang.Object, android.icu.util.ULocale] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.icu.impl.coll.CollationTailoring loadTailoring(android.icu.util.ULocale r20, android.icu.util.Output<android.icu.util.ULocale> r21) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.CollationLoader.loadTailoring(android.icu.util.ULocale, android.icu.util.Output):android.icu.impl.coll.CollationTailoring");
    }
}
