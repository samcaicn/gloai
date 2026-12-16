package android.icu.impl;

import android.icu.impl.ICUResourceBundleImpl;
import android.icu.impl.ICUResourceBundleReader;
import android.icu.impl.URLHandler;
import android.icu.impl.UResource;
import android.icu.impl.locale.BaseLocale;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;
import android.icu.util.UResourceBundleIterator;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ICUResourceBundle extends UResourceBundle {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int ALIAS = 3;
    public static final int ARRAY16 = 9;
    private static final String DEFAULT_TAG = "default";
    private static final String FULL_LOCALE_NAMES_LIST = "fullLocaleNames.lst";
    private static final char HYPHEN = '-';
    private static final String ICUDATA = "ICUDATA";
    private static final String ICU_RESOURCE_INDEX = "res_index";
    protected static final String INSTALLED_LOCALES = "InstalledLocales";
    private static final String LOCALE = "LOCALE";
    public static final String NO_INHERITANCE_MARKER = "∅∅∅";
    public static final int RES_BOGUS = -1;
    private static final char RES_PATH_SEP_CHAR = '/';
    private static final String RES_PATH_SEP_STR = "/";
    public static final int STRING_V2 = 6;
    public static final int TABLE16 = 5;
    public static final int TABLE32 = 4;
    private ICUResourceBundle container;
    protected String key;
    WholeBundle wholeBundle;
    public static final ClassLoader ICU_DATA_CLASS_LOADER = ClassLoaderUtil.getClassLoader(ICUData.class);
    private static CacheBase<String, ICUResourceBundle, Loader> BUNDLE_CACHE = new SoftCache<String, ICUResourceBundle, Loader>() { // from class: android.icu.impl.ICUResourceBundle.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.icu.impl.CacheBase
        public ICUResourceBundle createInstance(String unusedKey, Loader loader) {
            return loader.load();
        }
    };
    private static final boolean DEBUG = ICUDebug.enabled("localedata");
    private static CacheBase<String, AvailEntry, ClassLoader> GET_AVAILABLE_CACHE = new SoftCache<String, AvailEntry, ClassLoader>() { // from class: android.icu.impl.ICUResourceBundle.3
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.icu.impl.CacheBase
        public AvailEntry createInstance(String key, ClassLoader loader) {
            return new AvailEntry(key, loader);
        }
    };
    private static final Comparator<String[]> COMPARE_FIRST_ELEMENT = new Comparator<String[]>() { // from class: android.icu.impl.ICUResourceBundle.4
        @Override // java.util.Comparator
        public int compare(String[] pair1, String[] pair2) {
            return pair1[0].compareTo(pair2[0]);
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum OpenType {
        LOCALE_DEFAULT_ROOT,
        LOCALE_ROOT,
        LOCALE_ONLY,
        DIRECT
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class WholeBundle {
        String baseName;
        ClassLoader loader;
        String localeID;
        ICUResourceBundleReader reader;
        Set<String> topLevelKeys;
        ULocale ulocale;

        WholeBundle(String baseName, String localeID, ClassLoader loader, ICUResourceBundleReader reader) {
            this.baseName = baseName;
            this.localeID = localeID;
            this.ulocale = new ULocale(localeID);
            this.loader = loader;
            this.reader = reader;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class Loader {
        abstract ICUResourceBundle load();

        private Loader() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ca A[EDGE_INSN: B:86:0x00ca->B:44:0x00ca BREAK  A[LOOP:2: B:33:0x009e->B:85:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.icu.util.ULocale getFunctionalEquivalent(java.lang.String r20, java.lang.ClassLoader r21, java.lang.String r22, java.lang.String r23, android.icu.util.ULocale r24, boolean[] r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.ICUResourceBundle.getFunctionalEquivalent(java.lang.String, java.lang.ClassLoader, java.lang.String, java.lang.String, android.icu.util.ULocale, boolean[], boolean):android.icu.util.ULocale");
    }

    public static final String[] getKeywordValues(String baseName, String keyword) {
        Set<String> keywords = new HashSet<>();
        ULocale[] locales = getAvailEntry(baseName, ICU_DATA_CLASS_LOADER).getULocaleList(ULocale.AvailableType.DEFAULT);
        for (ULocale uLocale : locales) {
            try {
                UResourceBundle b = UResourceBundle.getBundleInstance(baseName, uLocale);
                ICUResourceBundle irb = (ICUResourceBundle) b.getObject(keyword);
                Enumeration<String> e = irb.getKeys();
                while (e.hasMoreElements()) {
                    String s = e.nextElement();
                    if (!"default".equals(s) && !s.startsWith("private-")) {
                        keywords.add(s);
                    }
                }
            } catch (Throwable th) {
            }
        }
        return (String[]) keywords.toArray(new String[0]);
    }

    public ICUResourceBundle getWithFallback(String path) throws MissingResourceException {
        ICUResourceBundle result = findResourceWithFallback(path, this, null);
        if (result == null) {
            throw new MissingResourceException("Can't find resource for bundle " + getClass().getName() + ", key " + getType(), path, getKey());
        }
        if (result.getType() == 0 && result.getString().equals(NO_INHERITANCE_MARKER)) {
            throw new MissingResourceException("Encountered NO_INHERITANCE_MARKER", path, getKey());
        }
        return result;
    }

    public ICUResourceBundle at(int index) {
        return (ICUResourceBundle) handleGet(index, (HashMap<String, String>) null, this);
    }

    public ICUResourceBundle at(String key) {
        if (this instanceof ICUResourceBundleImpl.ResourceTable) {
            return (ICUResourceBundle) handleGet(key, (HashMap<String, String>) null, this);
        }
        return null;
    }

    @Override // android.icu.util.UResourceBundle
    public ICUResourceBundle findTopLevel(int index) {
        return (ICUResourceBundle) super.findTopLevel(index);
    }

    @Override // android.icu.util.UResourceBundle
    public ICUResourceBundle findTopLevel(String aKey) {
        return (ICUResourceBundle) super.findTopLevel(aKey);
    }

    public ICUResourceBundle findWithFallback(String path) {
        return findResourceWithFallback(path, this, null);
    }

    public String findStringWithFallback(String path) {
        return findStringWithFallback(path, this, null);
    }

    public String getStringWithFallback(String path) throws MissingResourceException {
        String result = findStringWithFallback(path, this, null);
        if (result == null) {
            throw new MissingResourceException("Can't find resource for bundle " + getClass().getName() + ", key " + getType(), path, getKey());
        }
        if (result.equals(NO_INHERITANCE_MARKER)) {
            throw new MissingResourceException("Encountered NO_INHERITANCE_MARKER", path, getKey());
        }
        return result;
    }

    public UResource.Value getValueWithFallback(String path) throws MissingResourceException {
        ICUResourceBundle rb;
        if (path.isEmpty()) {
            rb = this;
        } else {
            rb = findResourceWithFallback(path, this, null);
            if (rb == null) {
                throw new MissingResourceException("Can't find resource for bundle " + getClass().getName() + ", key " + getType(), path, getKey());
            }
        }
        ICUResourceBundleReader.ReaderValue readerValue = new ICUResourceBundleReader.ReaderValue();
        ICUResourceBundleImpl impl = (ICUResourceBundleImpl) rb;
        readerValue.reader = impl.wholeBundle.reader;
        readerValue.res = impl.getResource();
        return readerValue;
    }

    public void getAllItemsWithFallbackNoFail(String path, UResource.Sink sink) {
        try {
            getAllItemsWithFallback(path, sink);
        } catch (MissingResourceException e) {
        }
    }

    public void getAllItemsWithFallback(String path, UResource.Sink sink) throws MissingResourceException {
        ICUResourceBundle rb;
        int numPathKeys = countPathKeys(path);
        if (numPathKeys == 0) {
            rb = this;
        } else {
            int depth = getResDepth();
            String[] pathKeys = new String[depth + numPathKeys];
            getResPathKeys(path, numPathKeys, pathKeys, depth);
            ICUResourceBundle rb2 = findResourceWithFallback(pathKeys, depth, this, null);
            if (rb2 == null) {
                throw new MissingResourceException("Can't find resource for bundle " + getClass().getName() + ", key " + getType(), path, getKey());
            }
            rb = rb2;
        }
        UResource.Key key = new UResource.Key();
        ICUResourceBundleReader.ReaderValue readerValue = new ICUResourceBundleReader.ReaderValue();
        rb.getAllItemsWithFallback(key, readerValue, sink, this);
    }

    public void getAllChildrenWithFallback(String path, final UResource.Sink sink) throws MissingResourceException {
        getAllItemsWithFallback(path, new UResource.Sink() { // from class: android.icu.impl.ICUResourceBundle.1AllChildrenSink
            @Override // android.icu.impl.UResource.Sink
            public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
                UResource.Table itemsTable = value.getTable();
                for (int i = 0; itemsTable.getKeyAndValue(i, key, value); i++) {
                    if (value.getType() == 3) {
                        String aliasPath = value.getAliasString();
                        ICUResourceBundle aliasedResource = ICUResourceBundle.getAliasedResource(aliasPath, ICUResourceBundle.this.wholeBundle.loader, "", null, 0, null, null, ICUResourceBundle.this);
                        ICUResourceBundleImpl aliasedResourceImpl = (ICUResourceBundleImpl) aliasedResource;
                        ICUResourceBundleReader.ReaderValue aliasedValue = new ICUResourceBundleReader.ReaderValue();
                        aliasedValue.reader = aliasedResourceImpl.wholeBundle.reader;
                        aliasedValue.res = aliasedResourceImpl.getResource();
                        if (aliasedValue.getType() != 2) {
                            sink.put(key, aliasedValue, noFallback);
                        } else {
                            int aliasedValueType = 2;
                            String tablePath = aliasPath.substring("/LOCALE/".length());
                            UResource.Key keyCopy = key.m90clone();
                            sink.put(keyCopy, aliasedValue, noFallback);
                            for (int i2 = 2; aliasedValueType == i2 && aliasedResource.getParent() != null; i2 = 2) {
                                ICUResourceBundle newAliasedResource = aliasedResource.getParent().findWithFallback(tablePath);
                                if (newAliasedResource.key.equals(aliasedResource.key)) {
                                    aliasedResource = newAliasedResource;
                                } else {
                                    String tablePath2 = tablePath.substring(0, tablePath.lastIndexOf(47)) + ICUResourceBundle.RES_PATH_SEP_STR + newAliasedResource.key;
                                    aliasedResource = ICUResourceBundle.this.findWithFallback(tablePath2);
                                    tablePath = tablePath2;
                                }
                                ICUResourceBundleImpl aliasedResourceImpl2 = (ICUResourceBundleImpl) aliasedResource;
                                ICUResourceBundleReader.ReaderValue aliasedValue2 = new ICUResourceBundleReader.ReaderValue();
                                aliasedValue2.reader = aliasedResourceImpl2.wholeBundle.reader;
                                aliasedValue2.res = aliasedResourceImpl2.getResource();
                                aliasedValueType = aliasedValue2.getType();
                                UResource.Key keyCopy2 = key.m90clone();
                                sink.put(keyCopy2, aliasedValue2, noFallback);
                            }
                        }
                    } else {
                        sink.put(key, value, noFallback);
                    }
                }
            }
        });
    }

    private void getAllItemsWithFallback(UResource.Key key, ICUResourceBundleReader.ReaderValue readerValue, UResource.Sink sink, UResourceBundle requested) {
        ICUResourceBundle rb;
        ICUResourceBundleImpl impl = (ICUResourceBundleImpl) this;
        readerValue.reader = impl.wholeBundle.reader;
        readerValue.res = impl.getResource();
        key.setString(this.key != null ? this.key : "");
        sink.put(key, readerValue, this.parent == null);
        if (this.parent != null) {
            ICUResourceBundle parentBundle = (ICUResourceBundle) this.parent;
            int depth = getResDepth();
            if (depth == 0) {
                rb = parentBundle;
            } else {
                String[] pathKeys = new String[depth];
                getResPathKeys(pathKeys, depth);
                rb = findResourceWithFallback(pathKeys, 0, parentBundle, requested);
            }
            if (rb != null) {
                rb.getAllItemsWithFallback(key, readerValue, sink, requested);
            }
        }
    }

    public static Set<String> getAvailableLocaleNameSet(String bundlePrefix, ClassLoader loader) {
        return getAvailEntry(bundlePrefix, loader).getLocaleNameSet();
    }

    public static Set<String> getFullLocaleNameSet() {
        return getFullLocaleNameSet(ICUData.ICU_BASE_NAME, ICU_DATA_CLASS_LOADER);
    }

    public static Set<String> getFullLocaleNameSet(String bundlePrefix, ClassLoader loader) {
        return getAvailEntry(bundlePrefix, loader).getFullLocaleNameSet();
    }

    public static Set<String> getAvailableLocaleNameSet() {
        return getAvailableLocaleNameSet(ICUData.ICU_BASE_NAME, ICU_DATA_CLASS_LOADER);
    }

    public static final ULocale[] getAvailableULocales(String baseName, ClassLoader loader, ULocale.AvailableType type) {
        return getAvailEntry(baseName, loader).getULocaleList(type);
    }

    public static final ULocale[] getAvailableULocales() {
        return getAvailableULocales(ICUData.ICU_BASE_NAME, ICU_DATA_CLASS_LOADER, ULocale.AvailableType.DEFAULT);
    }

    public static final ULocale[] getAvailableULocales(ULocale.AvailableType type) {
        return getAvailableULocales(ICUData.ICU_BASE_NAME, ICU_DATA_CLASS_LOADER, type);
    }

    public static final ULocale[] getAvailableULocales(String baseName, ClassLoader loader) {
        return getAvailableULocales(baseName, loader, ULocale.AvailableType.DEFAULT);
    }

    public static final Locale[] getAvailableLocales(String baseName, ClassLoader loader, ULocale.AvailableType type) {
        return getAvailEntry(baseName, loader).getLocaleList(type);
    }

    public static final Locale[] getAvailableLocales() {
        return getAvailableLocales(ICUData.ICU_BASE_NAME, ICU_DATA_CLASS_LOADER, ULocale.AvailableType.DEFAULT);
    }

    public static final Locale[] getAvailableLocales(ULocale.AvailableType type) {
        return getAvailableLocales(ICUData.ICU_BASE_NAME, ICU_DATA_CLASS_LOADER, type);
    }

    public static final Locale[] getAvailableLocales(String baseName, ClassLoader loader) {
        return getAvailableLocales(baseName, loader, ULocale.AvailableType.DEFAULT);
    }

    public static final Locale[] getLocaleList(ULocale[] ulocales) {
        ArrayList<Locale> list = new ArrayList<>(ulocales.length);
        HashSet<Locale> uniqueSet = new HashSet<>();
        for (ULocale uLocale : ulocales) {
            Locale loc = uLocale.toLocale();
            if (!uniqueSet.contains(loc)) {
                list.add(loc);
                uniqueSet.add(loc);
            }
        }
        int i = list.size();
        return (Locale[]) list.toArray(new Locale[i]);
    }

    @Override // android.icu.util.UResourceBundle, java.util.ResourceBundle
    public Locale getLocale() {
        return getULocale().toLocale();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class AvailableLocalesSink extends UResource.Sink {
        EnumMap<ULocale.AvailableType, ULocale[]> output;

        public AvailableLocalesSink(EnumMap<ULocale.AvailableType, ULocale[]> output) {
            this.output = output;
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            ULocale.AvailableType type;
            UResource.Table resIndexTable = value.getTable();
            for (int i = 0; resIndexTable.getKeyAndValue(i, key, value); i++) {
                if (key.contentEquals(ICUResourceBundle.INSTALLED_LOCALES)) {
                    type = ULocale.AvailableType.DEFAULT;
                } else if (key.contentEquals("AliasLocales")) {
                    type = ULocale.AvailableType.ONLY_LEGACY_ALIASES;
                }
                UResource.Table availableLocalesTable = value.getTable();
                ULocale[] locales = new ULocale[availableLocalesTable.getSize()];
                for (int j = 0; availableLocalesTable.getKeyAndValue(j, key, value); j++) {
                    locales[j] = new ULocale(key.toString());
                }
                this.output.put((EnumMap<ULocale.AvailableType, ULocale[]>) type, (ULocale.AvailableType) locales);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumMap<ULocale.AvailableType, ULocale[]> createULocaleList(String baseName, ClassLoader root) {
        ICUResourceBundle rb = (ICUResourceBundle) UResourceBundle.instantiateBundle(baseName, ICU_RESOURCE_INDEX, root, true);
        EnumMap<ULocale.AvailableType, ULocale[]> result = new EnumMap<>((Class<ULocale.AvailableType>) ULocale.AvailableType.class);
        AvailableLocalesSink sink = new AvailableLocalesSink(result);
        rb.getAllItemsWithFallback("", sink);
        return result;
    }

    private static final void addLocaleIDsFromIndexBundle(String baseName, ClassLoader root, Set<String> locales) {
        try {
            ICUResourceBundle bundle = (ICUResourceBundle) UResourceBundle.instantiateBundle(baseName, ICU_RESOURCE_INDEX, root, true);
            UResourceBundleIterator iter = ((ICUResourceBundle) bundle.get(INSTALLED_LOCALES)).getIterator();
            iter.reset();
            while (iter.hasNext()) {
                String locstr = iter.next().getKey();
                locales.add(locstr);
            }
        } catch (MissingResourceException e) {
            if (DEBUG) {
                System.out.println("couldn't find " + baseName + RES_PATH_SEP_CHAR + ICU_RESOURCE_INDEX + ".res");
                Thread.dumpStack();
            }
        }
    }

    private static final void addBundleBaseNamesFromClassLoader(final String bn, final ClassLoader root, final Set<String> names) {
        AccessController.doPrivileged(new PrivilegedAction<Void>() { // from class: android.icu.impl.ICUResourceBundle.2
            @Override // java.security.PrivilegedAction
            public Void run() {
                Enumeration<URL> urls;
                try {
                    urls = root.getResources(bn);
                } catch (IOException e) {
                    if (ICUResourceBundle.DEBUG) {
                        System.out.println("ouch: " + e.getMessage());
                    }
                }
                if (urls == null) {
                    return null;
                }
                URLHandler.URLVisitor v = new URLHandler.URLVisitor() { // from class: android.icu.impl.ICUResourceBundle.2.1
                    @Override // android.icu.impl.URLHandler.URLVisitor
                    public void visit(String s) {
                        if (s.endsWith(".res")) {
                            String locstr = s.substring(0, s.length() - 4);
                            names.add(locstr);
                        }
                    }
                };
                while (urls.hasMoreElements()) {
                    URL url = urls.nextElement();
                    URLHandler handler = URLHandler.get(url);
                    if (handler != null) {
                        handler.guide(v, false);
                    } else if (ICUResourceBundle.DEBUG) {
                        System.out.println("handler for " + url + " is null");
                    }
                }
                return null;
            }
        });
    }

    private static void addLocaleIDsFromListFile(String bn, ClassLoader root, Set<String> locales) {
        try {
            InputStream s = root.getResourceAsStream(bn + FULL_LOCALE_NAMES_LIST);
            if (s != null) {
                BufferedReader br = new BufferedReader(new InputStreamReader(s, "ASCII"));
                while (true) {
                    try {
                        String line = br.readLine();
                        if (line != null) {
                            if (line.length() != 0 && !line.startsWith("#")) {
                                locales.add(line);
                            }
                        } else {
                            br.close();
                            return;
                        }
                    } catch (Throwable th) {
                        br.close();
                        throw th;
                    }
                }
            }
        } catch (IOException e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<String> createFullLocaleNameSet(String baseName, ClassLoader loader) {
        String folder;
        String bn = baseName.endsWith(RES_PATH_SEP_STR) ? baseName : baseName + RES_PATH_SEP_STR;
        Set<String> set = new HashSet<>();
        String skipScan = ICUConfig.get("android.icu.impl.ICUResourceBundle.skipRuntimeLocaleResourceScan", "false");
        if (!skipScan.equalsIgnoreCase("true")) {
            addBundleBaseNamesFromClassLoader(bn, loader, set);
            if (baseName.startsWith(ICUData.ICU_BASE_NAME)) {
                if (baseName.length() == ICUData.ICU_BASE_NAME.length()) {
                    folder = "";
                } else if (baseName.charAt(ICUData.ICU_BASE_NAME.length()) == '/') {
                    folder = baseName.substring(ICUData.ICU_BASE_NAME.length() + 1);
                } else {
                    folder = null;
                }
                if (folder != null) {
                    ICUBinary.addBaseNamesInFileFolder(folder, ".res", set);
                }
            }
            set.remove(ICU_RESOURCE_INDEX);
            Iterator<String> iter = set.iterator();
            while (iter.hasNext()) {
                String name = iter.next();
                if (name.length() == 1 || name.length() > 3) {
                    if (name.indexOf(95) < 0) {
                        iter.remove();
                    }
                }
            }
        }
        if (set.isEmpty()) {
            if (DEBUG) {
                System.out.println("unable to enumerate data files in " + baseName);
            }
            addLocaleIDsFromListFile(bn, loader, set);
        }
        if (set.isEmpty()) {
            addLocaleIDsFromIndexBundle(baseName, loader, set);
        }
        set.remove("root");
        set.add(ULocale.ROOT.toString());
        return Collections.unmodifiableSet(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<String> createLocaleNameSet(String baseName, ClassLoader loader) {
        HashSet<String> set = new HashSet<>();
        addLocaleIDsFromIndexBundle(baseName, loader, set);
        return Collections.unmodifiableSet(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class AvailEntry {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private volatile Set<String> fullNameSet;
        private ClassLoader loader;
        private volatile Locale[] locales;
        private volatile Set<String> nameSet;
        private String prefix;
        private volatile EnumMap<ULocale.AvailableType, ULocale[]> ulocales;

        AvailEntry(String prefix, ClassLoader loader) {
            this.prefix = prefix;
            this.loader = loader;
        }

        ULocale[] getULocaleList(ULocale.AvailableType type) {
            if (this.ulocales == null) {
                synchronized (this) {
                    if (this.ulocales == null) {
                        this.ulocales = ICUResourceBundle.createULocaleList(this.prefix, this.loader);
                    }
                }
            }
            return this.ulocales.get(type);
        }

        Locale[] getLocaleList(ULocale.AvailableType type) {
            if (this.locales == null) {
                getULocaleList(type);
                synchronized (this) {
                    if (this.locales == null) {
                        this.locales = ICUResourceBundle.getLocaleList(this.ulocales.get(type));
                    }
                }
            }
            return this.locales;
        }

        Set<String> getLocaleNameSet() {
            if (this.nameSet == null) {
                synchronized (this) {
                    if (this.nameSet == null) {
                        this.nameSet = ICUResourceBundle.createLocaleNameSet(this.prefix, this.loader);
                    }
                }
            }
            return this.nameSet;
        }

        Set<String> getFullLocaleNameSet() {
            if (this.fullNameSet == null) {
                synchronized (this) {
                    if (this.fullNameSet == null) {
                        this.fullNameSet = ICUResourceBundle.createFullLocaleNameSet(this.prefix, this.loader);
                    }
                }
            }
            return this.fullNameSet;
        }
    }

    private static AvailEntry getAvailEntry(String key, ClassLoader loader) {
        return GET_AVAILABLE_CACHE.getInstance(key, loader);
    }

    private static final ICUResourceBundle findResourceWithFallback(String path, UResourceBundle actualBundle, UResourceBundle requested) {
        if (path.length() == 0) {
            return null;
        }
        ICUResourceBundle base = (ICUResourceBundle) actualBundle;
        int depth = base.getResDepth();
        int numPathKeys = countPathKeys(path);
        String[] keys = new String[depth + numPathKeys];
        getResPathKeys(path, numPathKeys, keys, depth);
        return findResourceWithFallback(keys, depth, base, requested);
    }

    private static final ICUResourceBundle findResourceWithFallback(String[] keys, int depth, ICUResourceBundle base, UResourceBundle requested) {
        if (requested == null) {
            requested = base;
        }
        while (true) {
            int depth2 = depth + 1;
            String subKey = keys[depth];
            ICUResourceBundle sub = (ICUResourceBundle) base.handleGet(subKey, (HashMap<String, String>) null, requested);
            if (sub == null) {
                int depth3 = depth2 - 1;
                ICUResourceBundle nextBase = base.getParent();
                if (nextBase == null) {
                    return null;
                }
                int baseDepth = base.getResDepth();
                if (depth3 != baseDepth) {
                    String[] newKeys = new String[(keys.length - depth3) + baseDepth];
                    System.arraycopy(keys, depth3, newKeys, baseDepth, keys.length - depth3);
                    keys = newKeys;
                }
                base.getResPathKeys(keys, baseDepth);
                base = nextBase;
                depth = 0;
            } else {
                if (depth2 == keys.length) {
                    return sub;
                }
                base = sub;
                depth = depth2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x006f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.lang.String findStringWithFallback(java.lang.String r18, android.icu.util.UResourceBundle r19, android.icu.util.UResourceBundle r20) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.ICUResourceBundle.findStringWithFallback(java.lang.String, android.icu.util.UResourceBundle, android.icu.util.UResourceBundle):java.lang.String");
    }

    private int getResDepth() {
        if (this.container == null) {
            return 0;
        }
        return this.container.getResDepth() + 1;
    }

    private void getResPathKeys(String[] keys, int depth) {
        ICUResourceBundle b = this;
        while (depth > 0) {
            depth--;
            keys[depth] = b.key;
            b = b.container;
        }
    }

    private static int countPathKeys(String path) {
        if (path.isEmpty()) {
            return 0;
        }
        int num = 1;
        for (int i = 0; i < path.length(); i++) {
            if (path.charAt(i) == '/') {
                num++;
            }
        }
        return num;
    }

    private static void getResPathKeys(String path, int num, String[] keys, int start) {
        if (num == 0) {
            return;
        }
        if (num == 1) {
            keys[start] = path;
            return;
        }
        int i = 0;
        while (true) {
            int j = path.indexOf(47, i);
            int start2 = start + 1;
            keys[start] = path.substring(i, j);
            if (num == 2) {
                keys[start2] = path.substring(j + 1);
                return;
            } else {
                i = j + 1;
                num--;
                start = start2;
            }
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof ICUResourceBundle) {
            ICUResourceBundle o = (ICUResourceBundle) other;
            if (getBaseName().equals(o.getBaseName()) && getLocaleID().equals(o.getLocaleID())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return 42;
    }

    public static ICUResourceBundle getBundleInstance(String baseName, String localeID, ClassLoader root, boolean disableFallback) {
        return getBundleInstance(baseName, localeID, root, disableFallback ? OpenType.DIRECT : OpenType.LOCALE_DEFAULT_ROOT);
    }

    public static ICUResourceBundle getBundleInstance(String baseName, ULocale locale, OpenType openType) {
        if (locale == null) {
            locale = ULocale.getDefault();
        }
        return getBundleInstance(baseName, locale.getBaseName(), ICU_DATA_CLASS_LOADER, openType);
    }

    public static ICUResourceBundle getBundleInstance(String baseName, String localeID, ClassLoader root, OpenType openType) {
        ICUResourceBundle b;
        if (baseName == null) {
            baseName = ICUData.ICU_BASE_NAME;
        }
        String localeID2 = ULocale.getBaseName(localeID);
        if (openType == OpenType.LOCALE_DEFAULT_ROOT) {
            b = instantiateBundle(baseName, localeID2, null, ULocale.getDefault().getBaseName(), root, openType);
        } else {
            b = instantiateBundle(baseName, localeID2, null, null, root, openType);
        }
        if (b == null) {
            throw new MissingResourceException("Could not find the bundle " + baseName + RES_PATH_SEP_STR + localeID2 + ".res", "", "");
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean localeIDStartsWithLangSubtag(String localeID, String lang) {
        return localeID.startsWith(lang) && (localeID.length() == lang.length() || localeID.charAt(lang.length()) == '_');
    }

    private static String getExplicitParent(String localeID) {
        return LocaleFallbackData.PARENT_LOCALE_TABLE.get(localeID);
    }

    private static String getDefaultScript(String language, String region) {
        String localeID = language + BaseLocale.SEP + region;
        String result = LocaleFallbackData.DEFAULT_SCRIPT_TABLE.get(localeID);
        if (result == null) {
            result = LocaleFallbackData.DEFAULT_SCRIPT_TABLE.get(language);
        }
        if (result == null) {
            return "Latn";
        }
        return result;
    }

    public static String getParentLocaleID(String name, String origName, OpenType openType) {
        String parentID;
        if (name.endsWith(BaseLocale.SEP) || !ULocale.getVariant(name).isEmpty()) {
            int lastUnderbarPos = name.lastIndexOf(95);
            if (lastUnderbarPos >= 0) {
                return name.substring(0, lastUnderbarPos);
            }
            return null;
        }
        ULocale nameLocale = new ULocale(name);
        String language = nameLocale.getLanguage();
        String script = nameLocale.getScript();
        String region = nameLocale.getCountry();
        if (openType == OpenType.LOCALE_DEFAULT_ROOT && (parentID = getExplicitParent(name)) != null) {
            if (parentID.equals("root")) {
                return null;
            }
            return parentID;
        }
        if (!script.isEmpty() && !region.isEmpty()) {
            return getDefaultScript(language, region).equals(script) ? language + BaseLocale.SEP + region : language + BaseLocale.SEP + script;
        }
        if (!region.isEmpty()) {
            String origNameScript = ULocale.getScript(origName);
            return !origNameScript.isEmpty() ? language + BaseLocale.SEP + origNameScript : language + BaseLocale.SEP + getDefaultScript(language, region);
        }
        if (script.isEmpty()) {
            return null;
        }
        if (openType != OpenType.LOCALE_DEFAULT_ROOT || getDefaultScript(language, null).equals(script)) {
            return language;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ICUResourceBundle instantiateBundle(final String baseName, final String localeID, final String origLocaleID, final String defaultID, final ClassLoader root, final OpenType openType) {
        String str;
        final String fullName = ICUResourceBundleReader.getFullName(baseName, localeID);
        char openTypeChar = (char) (openType.ordinal() + 48);
        if (openType != OpenType.LOCALE_DEFAULT_ROOT) {
            str = fullName + '#' + openTypeChar;
        } else {
            str = fullName + '#' + openTypeChar + '#' + defaultID;
        }
        String cacheKey = str;
        return BUNDLE_CACHE.getInstance(cacheKey, new Loader() { // from class: android.icu.impl.ICUResourceBundle.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // android.icu.impl.ICUResourceBundle.Loader
            public ICUResourceBundle load() {
                if (ICUResourceBundle.DEBUG) {
                    System.out.println("Creating " + fullName);
                }
                String rootLocale = baseName.indexOf(46) == -1 ? "root" : "";
                String localeName = localeID.isEmpty() ? rootLocale : localeID;
                ICUResourceBundle b = ICUResourceBundle.createBundle(baseName, localeName, root);
                if (ICUResourceBundle.DEBUG) {
                    System.out.println("The bundle created is: " + b + " and openType=" + openType + " and bundle.getNoFallback=" + (b != null && b.getNoFallback()));
                }
                if (openType == OpenType.DIRECT || (b != null && b.getNoFallback())) {
                    return b;
                }
                if (b == null) {
                    OpenType localOpenType = openType;
                    if (openType == OpenType.LOCALE_DEFAULT_ROOT && localeName.equals(defaultID)) {
                        localOpenType = OpenType.LOCALE_ROOT;
                    }
                    String origLocaleName = origLocaleID != null ? origLocaleID : localeName;
                    String fallbackLocaleID = ICUResourceBundle.getParentLocaleID(localeName, origLocaleName, openType);
                    if (fallbackLocaleID != null) {
                        return ICUResourceBundle.instantiateBundle(baseName, fallbackLocaleID, origLocaleName, defaultID, root, localOpenType);
                    }
                    if (localOpenType != OpenType.LOCALE_DEFAULT_ROOT || ICUResourceBundle.localeIDStartsWithLangSubtag(defaultID, localeName)) {
                        return (localOpenType == OpenType.LOCALE_ONLY || rootLocale.isEmpty()) ? b : ICUResourceBundle.createBundle(baseName, rootLocale, root);
                    }
                    return ICUResourceBundle.instantiateBundle(baseName, defaultID, null, defaultID, root, localOpenType);
                }
                UResourceBundle parent = null;
                String localeName2 = b.getLocaleID();
                int i = localeName2.lastIndexOf(95);
                String parentLocaleName = ((ICUResourceBundleImpl.ResourceTable) b).findString("%%Parent");
                if (parentLocaleName != null) {
                    parent = ICUResourceBundle.instantiateBundle(baseName, parentLocaleName, null, defaultID, root, openType);
                } else if (i != -1) {
                    parent = ICUResourceBundle.instantiateBundle(baseName, localeName2.substring(0, i), null, defaultID, root, openType);
                } else if (!localeName2.equals(rootLocale)) {
                    parent = ICUResourceBundle.instantiateBundle(baseName, rootLocale, null, defaultID, root, openType);
                }
                if (!b.equals(parent)) {
                    b.setParent(parent);
                }
                return b;
            }
        });
    }

    ICUResourceBundle get(String aKey, HashMap<String, String> aliasesVisited, UResourceBundle requested) {
        ICUResourceBundle obj = (ICUResourceBundle) handleGet(aKey, aliasesVisited, requested);
        if (obj == null) {
            obj = getParent();
            if (obj != null) {
                obj = obj.get(aKey, aliasesVisited, requested);
            }
            if (obj == null) {
                String fullName = ICUResourceBundleReader.getFullName(getBaseName(), getLocaleID());
                throw new MissingResourceException("Can't find resource for bundle " + fullName + ", key " + aKey, getClass().getName(), aKey);
            }
        }
        return obj;
    }

    public static ICUResourceBundle createBundle(String baseName, String localeID, ClassLoader root) {
        ICUResourceBundleReader reader = ICUResourceBundleReader.getReader(baseName, localeID, root);
        if (reader == null) {
            return null;
        }
        return getBundle(reader, baseName, localeID, root);
    }

    @Override // android.icu.util.UResourceBundle
    protected String getLocaleID() {
        return this.wholeBundle.localeID;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.UResourceBundle
    public String getBaseName() {
        return this.wholeBundle.baseName;
    }

    @Override // android.icu.util.UResourceBundle
    public ULocale getULocale() {
        return this.wholeBundle.ulocale;
    }

    public boolean isRoot() {
        return this.wholeBundle.localeID.isEmpty() || this.wholeBundle.localeID.equals("root");
    }

    @Override // android.icu.util.UResourceBundle
    public ICUResourceBundle getParent() {
        return (ICUResourceBundle) this.parent;
    }

    @Override // java.util.ResourceBundle
    protected void setParent(ResourceBundle parent) {
        this.parent = parent;
    }

    @Override // android.icu.util.UResourceBundle
    public String getKey() {
        return this.key;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getNoFallback() {
        return this.wholeBundle.reader.getNoFallback();
    }

    private static ICUResourceBundle getBundle(ICUResourceBundleReader reader, String baseName, String localeID, ClassLoader loader) {
        int rootRes = reader.getRootResource();
        if (ICUResourceBundleReader.URES_IS_TABLE(ICUResourceBundleReader.RES_GET_TYPE(rootRes))) {
            WholeBundle wb = new WholeBundle(baseName, localeID, loader, reader);
            ICUResourceBundleImpl.ResourceTable rootTable = new ICUResourceBundleImpl.ResourceTable(wb, rootRes);
            String aliasString = rootTable.findString("%%ALIAS");
            return aliasString != null ? (ICUResourceBundle) UResourceBundle.getBundleInstance(baseName, aliasString) : rootTable;
        }
        throw new IllegalStateException("Invalid format error");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ICUResourceBundle(WholeBundle wholeBundle) {
        this.wholeBundle = wholeBundle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ICUResourceBundle(ICUResourceBundle container, String key) {
        this.key = key;
        this.wholeBundle = container.wholeBundle;
        this.container = container;
        this.parent = container.parent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static ICUResourceBundle getAliasedResource(ICUResourceBundle base, String[] keys, int depth, String key, int _resource, HashMap<String, String> aliasesVisited, UResourceBundle requested) {
        WholeBundle wholeBundle = base.wholeBundle;
        ClassLoader loaderToUse = wholeBundle.loader;
        String rpath = wholeBundle.reader.getAlias(_resource);
        String baseName = wholeBundle.baseName;
        int baseDepth = base.getResDepth();
        String[] baseKeyPath = new String[baseDepth + 1];
        base.getResPathKeys(baseKeyPath, baseDepth);
        baseKeyPath[baseDepth] = key;
        return getAliasedResource(rpath, loaderToUse, baseName, keys, depth, baseKeyPath, aliasesVisited, requested);
    }

    protected static ICUResourceBundle getAliasedResource(String rpath, ClassLoader loaderToUse, String baseName, String[] keys, int depth, String[] baseKeyPath, HashMap<String, String> aliasesVisited, UResourceBundle requested) {
        HashMap<String, String> aliasesVisited2;
        String locale;
        String bundleName;
        ClassLoader loaderToUse2;
        int numKeys;
        String[] keys2;
        int idx;
        String keyPath = null;
        if (aliasesVisited != null) {
            aliasesVisited2 = aliasesVisited;
        } else {
            aliasesVisited2 = new HashMap<>();
        }
        if (aliasesVisited2.get(rpath) != null) {
            throw new IllegalArgumentException("Circular references in the resource bundles");
        }
        aliasesVisited2.put(rpath, "");
        if (rpath.indexOf(47) == 0) {
            int i = rpath.indexOf(47, 1);
            int j = rpath.indexOf(47, i + 1);
            bundleName = rpath.substring(1, i);
            if (j < 0) {
                locale = rpath.substring(i + 1);
            } else {
                locale = rpath.substring(i + 1, j);
                keyPath = rpath.substring(j + 1, rpath.length());
            }
            if (bundleName.equals(ICUDATA)) {
                bundleName = ICUData.ICU_BASE_NAME;
                loaderToUse2 = ICU_DATA_CLASS_LOADER;
            } else if (bundleName.indexOf(ICUDATA) > -1 && (idx = bundleName.indexOf(45)) > -1) {
                bundleName = "android/icu/impl/data/icudt75b/" + bundleName.substring(idx + 1, bundleName.length());
                loaderToUse2 = ICU_DATA_CLASS_LOADER;
            } else {
                loaderToUse2 = loaderToUse;
            }
        } else {
            int i2 = rpath.indexOf(47);
            if (i2 != -1) {
                String locale2 = rpath.substring(0, i2);
                keyPath = rpath.substring(i2 + 1);
                locale = locale2;
            } else {
                locale = rpath;
            }
            bundleName = baseName;
            loaderToUse2 = loaderToUse;
        }
        ICUResourceBundle sub = null;
        if (bundleName.equals(LOCALE)) {
            String keyPath2 = rpath.substring(LOCALE.length() + 2, rpath.length());
            ICUResourceBundle bundle = (ICUResourceBundle) requested;
            while (bundle.container != null) {
                bundle = bundle.container;
            }
            sub = findResourceWithFallback(keyPath2, bundle, null);
        } else {
            ICUResourceBundle bundle2 = getBundleInstance(bundleName, locale, loaderToUse2, false);
            if (keyPath != null) {
                numKeys = countPathKeys(keyPath);
                if (numKeys <= 0) {
                    keys2 = keys;
                } else {
                    keys2 = new String[numKeys];
                    getResPathKeys(keyPath, numKeys, keys2, 0);
                }
            } else if (keys != null) {
                numKeys = depth;
                keys2 = keys;
            } else {
                numKeys = baseKeyPath.length;
                keys2 = baseKeyPath;
            }
            if (numKeys > 0) {
                sub = bundle2;
                for (int i3 = 0; sub != null && i3 < numKeys; i3++) {
                    sub = sub.get(keys2[i3], aliasesVisited2, requested);
                }
            }
        }
        if (sub == null) {
            throw new MissingResourceException(locale, baseName, baseKeyPath[baseKeyPath.length - 1]);
        }
        return sub;
    }

    @Deprecated
    public final Set<String> getTopLevelKeySet() {
        return this.wholeBundle.topLevelKeys;
    }

    @Deprecated
    public final void setTopLevelKeySet(Set<String> keySet) {
        this.wholeBundle.topLevelKeys = keySet;
    }

    @Override // android.icu.util.UResourceBundle
    protected Enumeration<String> handleGetKeys() {
        return Collections.enumeration(handleKeySet());
    }

    @Override // android.icu.util.UResourceBundle
    protected boolean isTopLevelResource() {
        return this.container == null;
    }
}
