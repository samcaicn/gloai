package android.icu.text;

import android.icu.lang.UScript;
import android.icu.text.Transliterator;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.MissingResourceException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class AnyTransliterator extends Transliterator {
    static final String ANY = "Any";
    static final String LATIN_PIVOT = "-Latin;Latin-";
    static final String NULL_ID = "Null";
    static final char TARGET_SEP = '-';
    static final char VARIANT_SEP = '/';
    private ConcurrentHashMap<Integer, Transliterator> cache;
    private String target;
    private int targetScript;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class WidthFix {
        private static final String ID = "[[:dt=Nar:][:dt=Wide:]] nfkd";
        static final Transliterator INSTANCE = Transliterator.getInstance(ID);

        private WidthFix() {
        }
    }

    @Override // android.icu.text.Transliterator
    protected void handleTransliterate(Replaceable text, Transliterator.Position pos, boolean isIncremental) {
        int allStart = pos.start;
        int allLimit = pos.limit;
        ScriptRunIterator it = new ScriptRunIterator(text, pos.contextStart, pos.contextLimit);
        while (it.next()) {
            if (it.limit > allStart) {
                Transliterator t = getTransliterator(it.scriptCode);
                if (t == null) {
                    pos.start = it.limit;
                } else {
                    boolean incremental = isIncremental && it.limit >= allLimit;
                    pos.start = Math.max(allStart, it.start);
                    pos.limit = Math.min(allLimit, it.limit);
                    int limit = pos.limit;
                    t.filteredTransliterate(text, pos, incremental);
                    int delta = pos.limit - limit;
                    allLimit += delta;
                    it.adjustLimit(delta);
                    if (it.limit >= allLimit) {
                        break;
                    }
                }
            }
        }
        pos.limit = allLimit;
    }

    private AnyTransliterator(String id, String theTarget, String theVariant, int theTargetScript) {
        super(id, null);
        this.targetScript = theTargetScript;
        this.cache = new ConcurrentHashMap<>();
        this.target = theTarget;
        if (theVariant.length() > 0) {
            this.target = theTarget + VARIANT_SEP + theVariant;
        }
    }

    public AnyTransliterator(String id, UnicodeFilter filter, String target2, int targetScript2, Transliterator widthFix2, ConcurrentHashMap<Integer, Transliterator> cache2) {
        super(id, filter);
        this.targetScript = targetScript2;
        this.cache = cache2;
        this.target = target2;
    }

    private Transliterator getTransliterator(int source) {
        if (source == this.targetScript || source == -1) {
            if (isWide(this.targetScript)) {
                return null;
            }
            return WidthFix.INSTANCE;
        }
        Integer key = Integer.valueOf(source);
        Transliterator t = this.cache.get(key);
        if (t == null) {
            String sourceName = UScript.getName(source);
            String id = sourceName + TARGET_SEP + this.target;
            try {
                t = Transliterator.getInstance(id, 0);
            } catch (RuntimeException e) {
            }
            if (t == null) {
                String id2 = sourceName + LATIN_PIVOT + this.target;
                try {
                    t = Transliterator.getInstance(id2, 0);
                } catch (RuntimeException e2) {
                }
            }
            if (t != null) {
                if (!isWide(this.targetScript)) {
                    List<Transliterator> v = new ArrayList<>();
                    v.add(WidthFix.INSTANCE);
                    v.add(t);
                    t = new CompoundTransliterator(v);
                }
                Transliterator prevCachedT = this.cache.putIfAbsent(key, t);
                if (prevCachedT != null) {
                    return prevCachedT;
                }
                return t;
            }
            if (!isWide(this.targetScript)) {
                return WidthFix.INSTANCE;
            }
            return t;
        }
        return t;
    }

    private boolean isWide(int script) {
        return script == 5 || script == 17 || script == 18 || script == 20 || script == 22;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void register() {
        HashMap<String, Set<String>> seen = new HashMap<>();
        Enumeration<String> s = Transliterator.getAvailableSources();
        while (s.hasMoreElements()) {
            String source = s.nextElement();
            if (!source.equalsIgnoreCase(ANY)) {
                Enumeration<String> t = Transliterator.getAvailableTargets(source);
                while (t.hasMoreElements()) {
                    String target = t.nextElement();
                    int targetScript = scriptNameToCode(target);
                    if (targetScript != -1) {
                        Set<String> seenVariants = seen.get(target);
                        if (seenVariants == null) {
                            Set<String> hashSet = new HashSet<>();
                            seenVariants = hashSet;
                            seen.put(target, hashSet);
                        }
                        Enumeration<String> v = Transliterator.getAvailableVariants(source, target);
                        while (v.hasMoreElements()) {
                            String variant = v.nextElement();
                            if (!seenVariants.contains(variant)) {
                                seenVariants.add(variant);
                                String id = TransliteratorIDParser.STVtoID(ANY, target, variant);
                                AnyTransliterator trans = new AnyTransliterator(id, target, variant, targetScript);
                                Transliterator.registerInstance(trans);
                                Transliterator.registerSpecialInverse(target, NULL_ID, false);
                            }
                        }
                    }
                }
            }
        }
    }

    private static int scriptNameToCode(String name) {
        try {
            int[] codes = UScript.getCode(name);
            if (codes != null) {
                return codes[0];
            }
            return -1;
        } catch (MissingResourceException e) {
            return -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class ScriptRunIterator {
        public int limit;
        public int scriptCode;
        public int start;
        private Replaceable text;
        private int textLimit;
        private int textStart;

        public ScriptRunIterator(Replaceable text, int start, int limit) {
            this.text = text;
            this.textStart = start;
            this.textLimit = limit;
            this.limit = start;
        }

        /* JADX WARN: Incorrect condition in loop: B:13:0x0031 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean next() {
            /*
                r5 = this;
                r0 = -1
                r5.scriptCode = r0
                int r1 = r5.limit
                r5.start = r1
                int r1 = r5.start
                int r2 = r5.textLimit
                if (r1 != r2) goto Lf
                r0 = 0
                return r0
            Lf:
                int r1 = r5.start
                int r2 = r5.textStart
                r3 = 1
                if (r1 <= r2) goto L2d
                android.icu.text.Replaceable r1 = r5.text
                int r2 = r5.start
                int r2 = r2 - r3
                int r1 = r1.char32At(r2)
                int r2 = android.icu.lang.UScript.getScript(r1)
                if (r2 == 0) goto L27
                if (r2 != r3) goto L2d
            L27:
                int r4 = r5.start
                int r4 = r4 - r3
                r5.start = r4
                goto Lf
            L2d:
                int r1 = r5.limit
                int r2 = r5.textLimit
                if (r1 >= r2) goto L55
                android.icu.text.Replaceable r1 = r5.text
                int r2 = r5.limit
                int r1 = r1.char32At(r2)
                int r2 = android.icu.lang.UScript.getScript(r1)
                if (r2 == 0) goto L4f
                if (r2 == r3) goto L4f
                int r4 = r5.scriptCode
                if (r4 != r0) goto L4a
                r5.scriptCode = r2
                goto L4f
            L4a:
                int r4 = r5.scriptCode
                if (r2 == r4) goto L4f
                goto L55
            L4f:
                int r4 = r5.limit
                int r4 = r4 + r3
                r5.limit = r4
                goto L2d
            L55:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: android.icu.text.AnyTransliterator.ScriptRunIterator.next():boolean");
        }

        public void adjustLimit(int delta) {
            this.limit += delta;
            this.textLimit += delta;
        }
    }

    public Transliterator safeClone() {
        UnicodeFilter filter = getFilter();
        if (filter != null && (filter instanceof UnicodeSet)) {
            filter = new UnicodeSet((UnicodeSet) filter);
        }
        return new AnyTransliterator(getID(), filter, this.target, this.targetScript, null, this.cache);
    }

    @Override // android.icu.text.Transliterator
    public void addSourceTargetSet(UnicodeSet inputFilter, UnicodeSet sourceSet, UnicodeSet targetSet) {
        UnicodeSet myFilter = getFilterAsUnicodeSet(inputFilter);
        sourceSet.addAll(myFilter);
        if (myFilter.size() != 0) {
            targetSet.addAll(0, 1114111);
        }
    }
}
