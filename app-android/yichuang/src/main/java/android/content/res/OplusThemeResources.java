package android.content.res;

import android.content.res.OplusThemeZipFile;
import android.os.SystemProperties;
import android.text.TextUtils;
import com.oplus.theme.OplusThemeUtil;
import oplus.content.res.OplusExtraConfiguration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusThemeResources {
    public static final int CUSTON_FLAG = 256;
    public static final String FRAMEWORK_NAME = "framework-res";
    public static final String FRAMEWORK_PACKAGE = "android";
    public static final String ICONS_NAME = "icons";
    public static final String LAUNCHER_PACKAGE = "com.android.launcher";
    public static final String LOCKSCREEN_PACKAGE = "lockscreen";
    public static final String OPLUS_NAME = "oplus-framework-res";
    public static final String OPLUS_PACKAGE = "oplus";
    public static final String SYSTEMUI = "com.android.systemui";
    private static final String TAG = "OplusThemeResources";
    public static final String THIRD_THEME_PATH = "/data/theme/";
    private static OplusThemeResourcesSystem sSystem;
    public static MetaData[] sThemeMetaPath;
    private boolean mHasDrawable;
    private boolean mHasValue;
    private MetaData mMetaData;
    private String mPackageName;
    private IResourcesImplExt mResources;
    private OplusThemeResources mWrapped;
    public static final String DEFAULT_CUSTOM_PROP = SystemProperties.get(OplusThemeUtil.CUSTOM_THEME_PATH_DEFAULT);
    public static final String SYSTEM_THEME_PATH = OplusThemeUtil.getDefaultThemePath();
    public static final String CUSTOM_THEME_PATH = OplusThemeUtil.CUSTOM_THEME_PATH;
    public static final MetaData[] DEFAULT_THEME_META = new MetaData[2];
    public static MetaData[] sCustomThemeMeta = new MetaData[2];
    public long mLastThemeChangedFlags = 0;
    public boolean mHasChangedFromInit = false;
    private final boolean debug = true;
    private boolean mIsHasWrapped = false;
    private volatile OplusThemeZipFile mPackageZipFile = null;

    static {
        DEFAULT_THEME_META[0] = new MetaData(SYSTEM_THEME_PATH, true, true, true);
        DEFAULT_THEME_META[1] = new MetaData("/data/theme/", true, true, true);
        sCustomThemeMeta[0] = new MetaData(SYSTEM_THEME_PATH, true, true, true);
        sCustomThemeMeta[1] = new MetaData(CUSTOM_THEME_PATH, true, true, true);
        sThemeMetaPath = DEFAULT_THEME_META;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class MetaData {
        public boolean supportCharSequence = true;
        public boolean supportFile = true;
        public boolean supportInt = true;
        public String themePath;

        public MetaData(String path, boolean supportInt, boolean supportCharSequence, boolean supportFile) {
            this.themePath = null;
            this.themePath = path;
        }
    }

    public OplusThemeResources(OplusThemeResources themeResources, IResourcesImplExt resources, String name, MetaData metaData) {
        this.mResources = null;
        this.mWrapped = null;
        this.mMetaData = null;
        this.mPackageName = null;
        if (themeResources != null) {
            if (themeResources.mPackageZipFile != null) {
                this.mWrapped = themeResources;
            } else {
                this.mWrapped = null;
            }
        }
        this.mMetaData = metaData;
        this.mPackageName = name;
        this.mResources = resources;
        checkUpdate();
    }

    public boolean hasValues() {
        return this.mHasValue;
    }

    public static OplusThemeResourcesSystem getSystem(IResourcesImplExt resources) {
        if (sSystem == null) {
            sSystem = OplusThemeResourcesSystem.getTopLevelThemeResources(resources);
        }
        return sSystem;
    }

    public static OplusThemeResourcesSystem getSystem() {
        return sSystem;
    }

    public static OplusThemeResources getTopLevelThemeResources(IResourcesImplExt resources, String path) {
        setThemePath(resources, path);
        OplusThemeResources themeResources = null;
        for (int i = 0; i < sThemeMetaPath.length; i++) {
            OplusThemeResources res = new OplusThemeResources(themeResources, resources, path, sThemeMetaPath[i]);
            themeResources = res;
        }
        return themeResources;
    }

    public static void setThemePath(IResourcesImplExt resources, String packageName) {
        OplusExtraConfiguration extraConfig;
        if (resources == null) {
            return;
        }
        if (FRAMEWORK_NAME.equals(packageName) || OPLUS_NAME.equals(packageName)) {
            Configuration configuration = resources.getConfiguration();
            extraConfig = configuration != null ? configuration.getOplusExtraConfiguration() : null;
        } else {
            Configuration systemConfiguration = resources.getSystemConfiguration();
            extraConfig = systemConfiguration != null ? systemConfiguration.getOplusExtraConfiguration() : null;
        }
        if (extraConfig == null) {
            return;
        }
        long themeFlag = extraConfig.mThemeChangedFlags;
        if ((themeFlag & 256) == 256) {
            if (!TextUtils.isEmpty(DEFAULT_CUSTOM_PROP) && !DEFAULT_CUSTOM_PROP.equals(CUSTOM_THEME_PATH)) {
                sCustomThemeMeta[1].themePath = extraConfig.mThemePrefix;
            }
            sThemeMetaPath = sCustomThemeMeta;
            return;
        }
        sThemeMetaPath = DEFAULT_THEME_META;
    }

    public boolean checkUpdate() {
        checkMetaPath(this.mResources, this.mPackageName);
        boolean reject = OplusBaseFile.rejectTheme(this.mResources, this.mPackageName);
        if (!reject) {
            this.mPackageZipFile = OplusThemeZipFile.getThemeZipFile(this.mMetaData, this.mPackageName, this.mResources);
        }
        if (this.mPackageZipFile != null && this.mPackageZipFile.shouldReload()) {
            this.mPackageZipFile.setResource(this.mResources);
            this.mPackageZipFile.clear();
        }
        this.mIsHasWrapped = (this.mWrapped == null || reject) ? false : true;
        this.mHasValue = (this.mPackageZipFile != null || this.mIsHasWrapped) && !reject;
        this.mHasDrawable = this.mHasValue;
        return this.mHasValue | this.mHasDrawable;
    }

    private void checkMetaPath(IResourcesImplExt resources, String packageName) {
        OplusExtraConfiguration extraConfig;
        if (resources == null || this.mMetaData == DEFAULT_THEME_META[0] || this.mMetaData == sCustomThemeMeta[0]) {
            return;
        }
        if (FRAMEWORK_NAME.equals(packageName) || OPLUS_NAME.equals(packageName)) {
            extraConfig = resources.getConfiguration().getOplusExtraConfiguration();
        } else {
            extraConfig = resources.getSystemConfiguration().getOplusExtraConfiguration();
        }
        if (extraConfig == null) {
            return;
        }
        long themeFlag = extraConfig.mThemeChangedFlags;
        this.mLastThemeChangedFlags = themeFlag;
        if ((themeFlag & 256) == 256) {
            if (!TextUtils.isEmpty(DEFAULT_CUSTOM_PROP) && !DEFAULT_CUSTOM_PROP.equals(CUSTOM_THEME_PATH)) {
                sCustomThemeMeta[1].themePath = extraConfig.mThemePrefix;
            }
            this.mMetaData = sCustomThemeMeta[1];
            return;
        }
        this.mMetaData = DEFAULT_THEME_META[1];
    }

    private boolean hasValuesInner() {
        if ((this.mPackageZipFile != null && this.mPackageZipFile.hasValues()) || (this.mIsHasWrapped && this.mWrapped.hasValuesInner())) {
            return true;
        }
        return false;
    }

    protected boolean isMutiPackage() {
        return false;
    }

    public boolean containsEntry(String path) {
        if (this.mPackageZipFile == null) {
            return false;
        }
        boolean isExists = this.mPackageZipFile.containsEntry(path);
        if (!isExists && !this.mPackageZipFile.exists() && this.mWrapped != null) {
            return this.mWrapped.mPackageZipFile.containsEntry(path);
        }
        return isExists;
    }

    public CharSequence getThemeCharSequence(int id) {
        return getThemeCharSequenceInner(id);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CharSequence getThemeCharSequenceInner(int id) {
        CharSequence res = null;
        if (this.mPackageZipFile != null) {
            checkAndInitZip(this.mPackageZipFile);
            res = this.mPackageZipFile.getCharSequence(id);
        }
        if (res == null && this.mIsHasWrapped && this.mWrapped != null) {
            checkAndInitZip(this.mWrapped.mPackageZipFile);
            CharSequence res2 = this.mWrapped.mPackageZipFile.getCharSequence(id);
            return res2;
        }
        return res;
    }

    public OplusThemeZipFile.ThemeFileInfo getThemeFileStream(int id, String path) {
        return getThemeFileStream(path);
    }

    public OplusThemeZipFile.ThemeFileInfo getPackageThemeFileStream(int index, String path) {
        return getPackageThemeFileStreamInner(index, path);
    }

    public OplusThemeZipFile.ThemeFileInfo getThemeFileStream(String path) {
        return getThemeFileStreamInner(path);
    }

    public OplusThemeZipFile.ThemeFileInfo getThemeFileStream(String path, boolean useWrap) {
        return getThemeFileStreamInner(path, useWrap);
    }

    protected OplusThemeZipFile.ThemeFileInfo getThemeFileStreamInner(String path, boolean useWrap) {
        OplusThemeZipFile.ThemeFileInfo themeFileInfo = null;
        if (this.mPackageZipFile != null && !useWrap) {
            checkAndInitZip(this.mPackageZipFile);
            themeFileInfo = this.mPackageZipFile.getInputStream(path);
        }
        if (this.mWrapped != null && this.mIsHasWrapped && useWrap) {
            checkAndInitZip(this.mWrapped.mPackageZipFile);
            return this.mWrapped.mPackageZipFile.getInputStream(path);
        }
        return themeFileInfo;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public OplusThemeZipFile.ThemeFileInfo getThemeFileStreamInner(String path) {
        OplusThemeZipFile.ThemeFileInfo themeFileInfo = null;
        checkAndInitZip(this.mPackageZipFile);
        if (this.mPackageZipFile != null) {
            themeFileInfo = this.mPackageZipFile.getInputStream(path);
        }
        if (this.mWrapped != null && themeFileInfo == null && this.mWrapped.mPackageZipFile != null && this.mIsHasWrapped) {
            checkAndInitZip(this.mWrapped.mPackageZipFile);
            OplusThemeZipFile.ThemeFileInfo themeFileInfo2 = this.mWrapped.mPackageZipFile.getInputStream(path);
            return themeFileInfo2;
        }
        return themeFileInfo;
    }

    protected OplusThemeZipFile.ThemeFileInfo getPackageThemeFileStreamInner(int index, String path) {
        OplusThemeZipFile.ThemeFileInfo themeFileInfo = null;
        checkAndInitZip(this.mPackageZipFile);
        if (this.mPackageZipFile != null) {
            themeFileInfo = this.mPackageZipFile.getInputStream(index, path);
        }
        if (this.mWrapped != null && themeFileInfo == null && this.mWrapped.mPackageZipFile != null && this.mIsHasWrapped) {
            checkAndInitZip(this.mWrapped.mPackageZipFile);
            OplusThemeZipFile.ThemeFileInfo themeFileInfo2 = this.mWrapped.mPackageZipFile.getInputStream(index, path);
            return themeFileInfo2;
        }
        return themeFileInfo;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public OplusThemeZipFile.ThemeFileInfo getIconFileStream(String path, boolean useWrap) {
        OplusThemeZipFile.ThemeFileInfo themeFileInfo = null;
        if (this.mPackageZipFile != null && !useWrap) {
            checkAndInitZip(this.mPackageZipFile);
            themeFileInfo = this.mPackageZipFile.getIconInputStream(path);
        }
        if (this.mWrapped != null && this.mIsHasWrapped && useWrap) {
            checkAndInitZip(this.mWrapped.mPackageZipFile);
            return this.mWrapped.mPackageZipFile.getIconInputStream(path);
        }
        return themeFileInfo;
    }

    public Integer getThemeInt(int id) {
        return getThemeIntInner(id);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Integer getThemeIntInner(int id) {
        Integer res = null;
        if (this.mPackageZipFile != null) {
            checkAndInitZip(this.mPackageZipFile);
            res = this.mPackageZipFile.getInt(id);
        }
        if (res == null && this.mIsHasWrapped && this.mWrapped != null) {
            checkAndInitZip(this.mWrapped.mPackageZipFile);
            Integer res2 = this.mWrapped.mPackageZipFile.getInt(id);
            return res2;
        }
        return res;
    }

    public boolean hasDrawables() {
        return this.mHasDrawable;
    }

    protected boolean hasDrawableInner() {
        boolean isValid = false;
        if (this.mPackageZipFile != null) {
            isValid = this.mPackageZipFile.hasZipDrawables();
        }
        if (!isValid && this.mIsHasWrapped && this.mWrapped != null) {
            boolean isValid2 = this.mWrapped.mPackageZipFile.hasZipDrawables();
            return isValid2;
        }
        return isValid;
    }

    public void setResource(IResourcesImplExt res) {
        this.mResources = res;
        if (this.mPackageZipFile != null) {
            this.mPackageZipFile.setResource(this.mResources);
        }
    }

    public boolean checkThemePackageExit() {
        if (this.mPackageZipFile != null) {
            return this.mPackageZipFile.exists();
        }
        return true;
    }

    private void checkAndInitZip(OplusThemeZipFile zipFile) {
        if (zipFile != null && !zipFile.mHasInit) {
            zipFile.initZipFile();
        }
    }
}
