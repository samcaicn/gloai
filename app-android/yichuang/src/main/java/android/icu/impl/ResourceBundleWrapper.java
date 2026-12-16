package android.icu.impl;

import android.icu.impl.locale.BaseLocale;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.MissingResourceException;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class ResourceBundleWrapper extends UResourceBundle {
    private static CacheBase<String, ResourceBundleWrapper, Loader> BUNDLE_CACHE = new SoftCache<String, ResourceBundleWrapper, Loader>() { // from class: android.icu.impl.ResourceBundleWrapper.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.icu.impl.CacheBase
        public ResourceBundleWrapper createInstance(String unusedKey, Loader loader) {
            return loader.load();
        }
    };
    private static final boolean DEBUG = ICUDebug.enabled("resourceBundleWrapper");
    private String baseName;
    private ResourceBundle bundle;
    private List<String> keys;
    private String localeID;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class Loader {
        abstract ResourceBundleWrapper load();

        private Loader() {
        }
    }

    private ResourceBundleWrapper(ResourceBundle bundle) {
        this.bundle = null;
        this.localeID = null;
        this.baseName = null;
        this.keys = null;
        this.bundle = bundle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.icu.util.UResourceBundle, java.util.ResourceBundle
    public Object handleGetObject(String aKey) {
        ResourceBundleWrapper current = this;
        Object obj = null;
        while (true) {
            if (current == null) {
                break;
            }
            try {
                obj = current.bundle.getObject(aKey);
                break;
            } catch (MissingResourceException e) {
                current = (ResourceBundleWrapper) current.getParent();
            }
        }
        if (obj == null) {
            throw new MissingResourceException("Can't find resource for bundle " + this.baseName + ", key " + aKey, getClass().getName(), aKey);
        }
        return obj;
    }

    @Override // android.icu.util.UResourceBundle, java.util.ResourceBundle
    public Enumeration<String> getKeys() {
        return Collections.enumeration(this.keys);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initKeysVector() {
        this.keys = new ArrayList();
        for (ResourceBundleWrapper current = this; current != null; current = (ResourceBundleWrapper) current.getParent()) {
            Enumeration<String> e = current.bundle.getKeys();
            while (e.hasMoreElements()) {
                String elem = e.nextElement();
                if (!this.keys.contains(elem)) {
                    this.keys.add(elem);
                }
            }
        }
    }

    @Override // android.icu.util.UResourceBundle
    protected String getLocaleID() {
        return this.localeID;
    }

    @Override // android.icu.util.UResourceBundle
    protected String getBaseName() {
        return this.bundle.getClass().getName().replace('.', '/');
    }

    @Override // android.icu.util.UResourceBundle
    public ULocale getULocale() {
        return new ULocale(this.localeID);
    }

    @Override // android.icu.util.UResourceBundle
    public UResourceBundle getParent() {
        return (UResourceBundle) this.parent;
    }

    public static ResourceBundleWrapper getBundleInstance(String baseName, String localeID, ClassLoader root, boolean disableFallback) {
        ResourceBundleWrapper b;
        if (root == null) {
            root = ClassLoaderUtil.getClassLoader();
        }
        if (disableFallback) {
            b = instantiateBundle(baseName, localeID, null, root, disableFallback);
        } else {
            b = instantiateBundle(baseName, localeID, ULocale.getDefault().getBaseName(), root, disableFallback);
        }
        if (b == null) {
            String separator = BaseLocale.SEP;
            if (baseName.indexOf(47) >= 0) {
                separator = "/";
            }
            throw new MissingResourceException("Could not find the bundle " + baseName + separator + localeID, "", "");
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean localeIDStartsWithLangSubtag(String localeID, String lang) {
        return localeID.startsWith(lang) && (localeID.length() == lang.length() || localeID.charAt(lang.length()) == '_');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ResourceBundleWrapper instantiateBundle(final String baseName, final String localeID, final String defaultID, final ClassLoader root, final boolean disableFallback) {
        String name = localeID.isEmpty() ? baseName : baseName + '_' + localeID;
        String cacheKey = disableFallback ? name : name + '#' + defaultID;
        final String str = name;
        return BUNDLE_CACHE.getInstance(cacheKey, new Loader() { // from class: android.icu.impl.ResourceBundleWrapper.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // android.icu.impl.ResourceBundleWrapper.Loader
            public ResourceBundleWrapper load() {
                ResourceBundleWrapper parent = null;
                int i = localeID.lastIndexOf(95);
                boolean loadFromProperties = false;
                boolean parentIsRoot = false;
                if (i != -1) {
                    String locName = localeID.substring(0, i);
                    parent = ResourceBundleWrapper.instantiateBundle(baseName, locName, defaultID, root, disableFallback);
                } else if (!localeID.isEmpty()) {
                    parent = ResourceBundleWrapper.instantiateBundle(baseName, "", defaultID, root, disableFallback);
                    parentIsRoot = true;
                }
                ResourceBundleWrapper b = null;
                try {
                    ResourceBundle bx = (ResourceBundle) root.loadClass(str).asSubclass(ResourceBundle.class).newInstance();
                    b = new ResourceBundleWrapper(bx);
                    if (parent != null) {
                        b.setParent(parent);
                    }
                    b.baseName = baseName;
                    b.localeID = localeID;
                } catch (ClassNotFoundException e) {
                    loadFromProperties = true;
                } catch (Exception e2) {
                    if (ResourceBundleWrapper.DEBUG) {
                        System.out.println("failure");
                    }
                    if (ResourceBundleWrapper.DEBUG) {
                        System.out.println(e2);
                    }
                } catch (NoClassDefFoundError e3) {
                    loadFromProperties = true;
                }
                if (loadFromProperties) {
                    try {
                        final String resName = str.replace('.', '/') + ".properties";
                        InputStream stream = (InputStream) AccessController.doPrivileged(new PrivilegedAction<InputStream>() { // from class: android.icu.impl.ResourceBundleWrapper.2.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // java.security.PrivilegedAction
                            public InputStream run() {
                                return root.getResourceAsStream(resName);
                            }
                        });
                        if (stream != null) {
                            InputStream stream2 = new BufferedInputStream(stream);
                            try {
                                try {
                                    try {
                                        b = new ResourceBundleWrapper(new PropertyResourceBundle(stream2));
                                        if (parent != null) {
                                            b.setParent(parent);
                                        }
                                        b.baseName = baseName;
                                        b.localeID = localeID;
                                        stream2.close();
                                    } catch (Exception e4) {
                                    }
                                } catch (Throwable th) {
                                    try {
                                        stream2.close();
                                    } catch (Exception e5) {
                                    }
                                    throw th;
                                }
                            } catch (Exception e6) {
                                stream2.close();
                            }
                        }
                        if (b == null && !disableFallback && !localeID.isEmpty() && localeID.indexOf(95) < 0 && !ResourceBundleWrapper.localeIDStartsWithLangSubtag(defaultID, localeID)) {
                            b = ResourceBundleWrapper.instantiateBundle(baseName, defaultID, defaultID, root, disableFallback);
                        }
                        if (b == null && (!parentIsRoot || !disableFallback)) {
                            b = parent;
                        }
                    } catch (Exception e7) {
                        if (ResourceBundleWrapper.DEBUG) {
                            System.out.println("failure");
                        }
                        if (ResourceBundleWrapper.DEBUG) {
                            System.out.println(e7);
                        }
                    }
                }
                if (b != null) {
                    b.initKeysVector();
                } else if (ResourceBundleWrapper.DEBUG) {
                    System.out.println("Returning null for " + baseName + BaseLocale.SEP + localeID);
                }
                return b;
            }
        });
    }
}
