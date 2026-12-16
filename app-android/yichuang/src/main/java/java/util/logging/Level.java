package java.util.logging;

import java.io.Serializable;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Level implements Serializable {
    private static final long serialVersionUID = -8176160795706313070L;
    private transient Locale cachedLocale;
    private transient String localizedLevelName;
    private final String name;
    private final String resourceBundleName;
    private final int value;
    private static final String defaultBundle = "sun.util.logging.resources.logging";
    public static final Level OFF = new Level("OFF", Integer.MAX_VALUE, defaultBundle);
    public static final Level SEVERE = new Level("SEVERE", 1000, defaultBundle);
    public static final Level WARNING = new Level("WARNING", 900, defaultBundle);
    public static final Level INFO = new Level("INFO", 800, defaultBundle);
    public static final Level CONFIG = new Level("CONFIG", 700, defaultBundle);
    public static final Level FINE = new Level("FINE", 500, defaultBundle);
    public static final Level FINER = new Level("FINER", HttpURLConnection.HTTP_BAD_REQUEST, defaultBundle);
    public static final Level FINEST = new Level("FINEST", HttpURLConnection.HTTP_MULT_CHOICE, defaultBundle);
    public static final Level ALL = new Level("ALL", Integer.MIN_VALUE, defaultBundle);

    protected Level(String name, int value) {
        this(name, value, null);
    }

    protected Level(String name, int value, String resourceBundleName) {
        this(name, value, resourceBundleName, true);
    }

    private Level(String name, int value, String resourceBundleName, boolean visible) {
        if (name == null) {
            throw new NullPointerException();
        }
        this.name = name;
        this.value = value;
        this.resourceBundleName = resourceBundleName;
        this.localizedLevelName = resourceBundleName == null ? name : null;
        this.cachedLocale = null;
        if (visible) {
            KnownLevel.add(this);
        }
    }

    public String getResourceBundleName() {
        return this.resourceBundleName;
    }

    public String getName() {
        return this.name;
    }

    public String getLocalizedName() {
        return getLocalizedLevelName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String getLevelName() {
        return this.name;
    }

    private String computeLocalizedLevelName(Locale newLocale) {
        ResourceBundle rb = ResourceBundle.getBundle(this.resourceBundleName, newLocale, Thread.currentThread().getContextClassLoader());
        String localizedName = rb.getString(this.name);
        boolean isDefaultBundle = defaultBundle.equals(this.resourceBundleName);
        if (!isDefaultBundle) {
            return localizedName;
        }
        Locale rbLocale = rb.getLocale();
        Locale locale = (Locale.ROOT.equals(rbLocale) || this.name.equals(localizedName.toUpperCase(Locale.ROOT))) ? Locale.ROOT : rbLocale;
        return Locale.ROOT.equals(locale) ? this.name : localizedName.toUpperCase(locale);
    }

    final String getCachedLocalizedLevelName() {
        if (this.localizedLevelName != null && this.cachedLocale != null && this.cachedLocale.equals(Locale.getDefault())) {
            return this.localizedLevelName;
        }
        if (this.resourceBundleName == null) {
            return this.name;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized String getLocalizedLevelName() {
        String cachedLocalizedName = getCachedLocalizedLevelName();
        if (cachedLocalizedName != null) {
            return cachedLocalizedName;
        }
        Locale newLocale = Locale.getDefault();
        try {
            this.localizedLevelName = computeLocalizedLevelName(newLocale);
        } catch (Exception e) {
            this.localizedLevelName = this.name;
        }
        this.cachedLocale = newLocale;
        return this.localizedLevelName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Level findLevel(String name) {
        if (name == null) {
            throw new NullPointerException();
        }
        KnownLevel level = KnownLevel.findByName(name);
        if (level != null) {
            return level.mirroredLevel;
        }
        try {
            int x = Integer.parseInt(name);
            KnownLevel level2 = KnownLevel.findByValue(x);
            if (level2 == null) {
                new Level(name, x);
                level2 = KnownLevel.findByValue(x);
            }
            Level levelObject = level2.mirroredLevel;
            return levelObject;
        } catch (NumberFormatException e) {
            KnownLevel level3 = KnownLevel.findByLocalizedLevelName(name);
            if (level3 != null) {
                return level3.mirroredLevel;
            }
            return null;
        }
    }

    public final String toString() {
        return this.name;
    }

    public final int intValue() {
        return this.value;
    }

    private Object readResolve() {
        KnownLevel o = KnownLevel.matches(this);
        if (o != null) {
            return o.levelObject;
        }
        Level level = new Level(this.name, this.value, this.resourceBundleName);
        return level;
    }

    public static synchronized Level parse(String name) throws IllegalArgumentException {
        synchronized (Level.class) {
            name.length();
            KnownLevel level = KnownLevel.findByName(name);
            if (level != null) {
                return level.levelObject;
            }
            try {
                int x = Integer.parseInt(name);
                KnownLevel level2 = KnownLevel.findByValue(x);
                if (level2 == null) {
                    new Level(name, x);
                    level2 = KnownLevel.findByValue(x);
                }
                Level levelObject = level2.levelObject;
                return levelObject;
            } catch (NumberFormatException e) {
                KnownLevel level3 = KnownLevel.findByLocalizedLevelName(name);
                if (level3 != null) {
                    return level3.levelObject;
                }
                throw new IllegalArgumentException("Bad level \"" + name + "\"");
            }
        }
    }

    public boolean equals(Object ox) {
        try {
            Level lx = (Level) ox;
            return lx.value == this.value;
        } catch (Exception e) {
            return false;
        }
    }

    public int hashCode() {
        return this.value;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class KnownLevel {
        final Level levelObject;
        final Level mirroredLevel;
        private static Map<String, List<KnownLevel>> nameToLevels = new HashMap();
        private static Map<Integer, List<KnownLevel>> intToLevels = new HashMap();

        KnownLevel(Level l) {
            this.levelObject = l;
            if (l.getClass() == Level.class) {
                this.mirroredLevel = l;
            } else {
                this.mirroredLevel = new Level(l.name, l.value, l.resourceBundleName, false);
            }
        }

        static synchronized void add(Level l) {
            synchronized (KnownLevel.class) {
                KnownLevel o = new KnownLevel(l);
                List<KnownLevel> list = nameToLevels.get(l.name);
                if (list == null) {
                    list = new ArrayList();
                    nameToLevels.put(l.name, list);
                }
                list.add(o);
                List<KnownLevel> list2 = intToLevels.get(Integer.valueOf(l.value));
                if (list2 == null) {
                    list2 = new ArrayList();
                    intToLevels.put(Integer.valueOf(l.value), list2);
                }
                list2.add(o);
            }
        }

        static synchronized KnownLevel findByName(String name) {
            synchronized (KnownLevel.class) {
                List<KnownLevel> list = nameToLevels.get(name);
                if (list == null) {
                    return null;
                }
                return list.get(0);
            }
        }

        static synchronized KnownLevel findByValue(int value) {
            synchronized (KnownLevel.class) {
                List<KnownLevel> list = intToLevels.get(Integer.valueOf(value));
                if (list == null) {
                    return null;
                }
                return list.get(0);
            }
        }

        static synchronized KnownLevel findByLocalizedLevelName(String name) {
            synchronized (KnownLevel.class) {
                for (List<KnownLevel> levels : nameToLevels.values()) {
                    for (KnownLevel l : levels) {
                        String lname = l.levelObject.getLocalizedLevelName();
                        if (name.equals(lname)) {
                            return l;
                        }
                    }
                }
                return null;
            }
        }

        static synchronized KnownLevel matches(Level l) {
            synchronized (KnownLevel.class) {
                List<KnownLevel> list = nameToLevels.get(l.name);
                if (list != null) {
                    for (KnownLevel level : list) {
                        Level other = level.mirroredLevel;
                        Class<?> cls = level.levelObject.getClass();
                        if (l.value == other.value && (l.resourceBundleName == other.resourceBundleName || (l.resourceBundleName != null && l.resourceBundleName.equals(other.resourceBundleName)))) {
                            if (cls == l.getClass()) {
                                return level;
                            }
                        }
                    }
                }
                return null;
            }
        }
    }
}
