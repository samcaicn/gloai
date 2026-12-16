package android.content.res;

import android.app.ActivityThread;
import android.app.OplusActivityManager;
import android.app.OplusUxIconConstants;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.content.res.OplusThemeResources;
import android.text.TextUtils;
import android.util.Log;
import android.util.Slog;
import com.oplus.theme.OplusThemeUtil;
import com.oplus.theme.OplusThirdPartUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Enumeration;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import oplus.content.res.OplusExtraConfiguration;
import oplus.util.OplusDisplayUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusThemeZipFile extends OplusBaseFile {
    private static final int ASSETS_THEME_FILE_INDEX_CN = 3;
    private static final int ASSETS_THEME_FILE_INDEX_EN = 4;
    private static final int ASSETS_THEME_FILE_INDEX_TW = 5;
    private static final int ASSETS_THEME_FILE_USE_COUNT = 3;
    private static final String TAG = "OplusThemeZipFile";
    protected boolean mHasInit;
    private long mLastModifyTime;
    private OplusThemeResources.MetaData mMetaData;
    private String mPath;
    private String mThemePkgName;
    private MultiZipFile mZipFile;
    private static final String[] RESOURCES_PATHS = {"res/drawable", "framework-res/res/drawable", "oplus-framework-res/res/drawable", "res/drawable"};
    private static final String[] ASSETS_THEME_VALUE_FILES = {"assets/colors.xml", "framework-res/assets/colors.xml", "oplus-framework-res/assets/colors.xml", "assets/values-cn/colors.xml", "assets/values-en/colors.xml", "assets/values-tw/colors.xml"};
    private static final ConcurrentHashMap<String, ZipEntry> mEntryCache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Boolean> mCustomValidQueue = new ConcurrentHashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class ThemeFileInfo {
        public int mDensity;
        public InputStream mInput;
        public long mSize;

        /* JADX INFO: Access modifiers changed from: package-private */
        public ThemeFileInfo(InputStream input, long size) {
            this.mInput = input;
            this.mSize = size;
        }
    }

    public OplusThemeZipFile(String path, OplusThemeResources.MetaData metaData, String themeName, String packageName, IResourcesImplExt baseResources) {
        super(packageName, baseResources, metaData.supportInt, metaData.supportCharSequence, metaData.supportFile);
        this.mLastModifyTime = -1L;
        this.mPath = null;
        this.mThemePkgName = null;
        this.mMetaData = null;
        this.mZipFile = null;
        this.mHasInit = false;
        this.mLastModifyTime = -1L;
        this.mPath = path;
        this.mMetaData = metaData;
        this.mThemePkgName = themeName;
    }

    public boolean initZipFile() {
        if (isCutsomZipInValid(this.mThemePkgName, this.mMetaData, this.mBaseResources)) {
            this.mHasInit = true;
            return false;
        }
        checkPathForUser();
        boolean flag = false;
        if (this.mZipFile != null) {
            clear();
        }
        openZipFile();
        if (this.mPackageName.equals(OplusThemeResources.FRAMEWORK_PACKAGE) || this.mPackageName.equals(OplusThemeResources.OPLUS_PACKAGE)) {
            loadThemeValues(0, this.mZipFile);
            flag = true;
        } else if (this.mZipFile != null) {
            for (int i = 0; i < 3; i++) {
                loadThemeValues(i, this.mZipFile);
            }
            flag = true;
        }
        this.mHasInit = flag;
        return flag;
    }

    public ThemeFileInfo getInputStream(String path) {
        return getInputStream(0, path);
    }

    public ThemeFileInfo getInputStream(int index, String path) {
        if (!this.mMetaData.supportFile || this.mZipFile == null) {
            return null;
        }
        if (path.endsWith(".xml")) {
            ThemeFileInfo themeFileInfo = getInputStreamThemeFilePath(path, ".xml", OplusUxIconConstants.IconLoader.PNG_REG, index);
            if (themeFileInfo == null) {
                themeFileInfo = getInputStreamThemeFilePath(path, ".xml", ".9.png", index);
            }
            if (themeFileInfo == null) {
                return getInputStreamThemeFilePath(path, ".xml", ".webp", index);
            }
            return themeFileInfo;
        }
        if (path.endsWith(".9.png")) {
            ThemeFileInfo themeFileInfo2 = getInputStreamThemeFilePath(path, ".9.png", ".9.png", index);
            if (themeFileInfo2 == null) {
                themeFileInfo2 = getInputStreamThemeFilePath(path, ".9.png", OplusUxIconConstants.IconLoader.PNG_REG, index);
            }
            if (themeFileInfo2 == null) {
                return getInputStreamThemeFilePath(path, ".9.png", ".webp", index);
            }
            return themeFileInfo2;
        }
        if (path.endsWith(OplusUxIconConstants.IconLoader.PNG_REG)) {
            ThemeFileInfo themeFileInfo3 = getInputStreamThemeFilePath(path, OplusUxIconConstants.IconLoader.PNG_REG, OplusUxIconConstants.IconLoader.PNG_REG, index);
            if (themeFileInfo3 == null) {
                themeFileInfo3 = getInputStreamThemeFilePath(path, OplusUxIconConstants.IconLoader.PNG_REG, ".9.png", index);
            }
            if (themeFileInfo3 == null) {
                return getInputStreamThemeFilePath(path, OplusUxIconConstants.IconLoader.PNG_REG, ".webp", index);
            }
            return themeFileInfo3;
        }
        if (path.endsWith(".webp")) {
            ThemeFileInfo themeFileInfo4 = getInputStreamThemeFilePath(path, ".webp", ".webp", index);
            if (themeFileInfo4 == null) {
                themeFileInfo4 = getInputStreamThemeFilePath(path, ".webp", ".9.png", index);
            }
            if (themeFileInfo4 == null) {
                return getInputStreamThemeFilePath(path, ".webp", OplusUxIconConstants.IconLoader.PNG_REG, index);
            }
            return themeFileInfo4;
        }
        return getInputStreamInner(index, path, this.mZipFile, false);
    }

    private ThemeFileInfo getInputStreamThemeFilePath(String originalPath, String notConvertedType, String convertedType, int index) {
        String path = originalPath;
        if (!notConvertedType.equals(convertedType)) {
            path = originalPath.replace(notConvertedType, convertedType);
        }
        ThemeFileInfo themeFileInfo = getInputStreamInner(index, path, this.mZipFile, false);
        return themeFileInfo;
    }

    public ThemeFileInfo getIconInputStream(String path) {
        if (!this.mMetaData.supportFile || this.mZipFile == null) {
            return null;
        }
        ThemeFileInfo themeFileInfo = getInputStreamInner(0, path, this.mZipFile, true);
        if (path.endsWith(".xml") && themeFileInfo == null) {
            return getInputStreamInner(0, path.substring(0, path.lastIndexOf(".")) + OplusUxIconConstants.IconLoader.PNG_REG, this.mZipFile, true);
        }
        return themeFileInfo;
    }

    public boolean isZipFileValid(boolean isCheck) {
        boolean valid = true;
        if (!isCheck) {
            return true;
        }
        File file = new File(this.mPath);
        long modifyTime = file.lastModified();
        if (!file.exists() || (this.mLastModifyTime != -1 && this.mLastModifyTime != modifyTime)) {
            valid = false;
            if (DEBUG_THEME) {
                Log.e(TAG, "check zip invalid: " + this.mPath + " mLastModifyTime= " + this.mLastModifyTime + " modifyTime= " + modifyTime);
            }
        }
        return valid;
    }

    public boolean shouldReload() {
        File file = new File(this.mPath);
        long modifyTime = file.lastModified();
        if (!file.exists()) {
            return false;
        }
        if (this.mLastModifyTime != -1 && this.mLastModifyTime == modifyTime) {
            return false;
        }
        return true;
    }

    public boolean containsEntry(String s) {
        if (this.mZipFile != null && this.mZipFile.getEntry(s) != null) {
            return true;
        }
        return false;
    }

    public boolean exists() {
        return new File(this.mPath).exists();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static synchronized OplusThemeZipFile getThemeZipFile(OplusThemeResources.MetaData metadata, String packageName, IResourcesImplExt resources) {
        String path;
        boolean isPackageFile;
        OplusThemeZipFile themeZipFile;
        synchronized (OplusThemeZipFile.class) {
            if (metadata == null) {
                return null;
            }
            String process = ActivityThread.currentPackageName();
            for (String suffix : PACKAGE_DISABLE_LIST) {
                if (process != null && process.contains(suffix)) {
                    return null;
                }
            }
            String path2 = getValidZipPath(metadata, packageName, resources);
            boolean isPackageFile2 = isValidThemeFile(path2);
            if ("com.android.launcher".equalsIgnoreCase(packageName) && !isPackageFile2) {
                String path3 = getValidZipPath(metadata, OplusThirdPartUtil.ZIPLAUNCHER, resources);
                path = path3;
                isPackageFile = isValidThemeFile(path3);
            } else {
                path = path2;
                isPackageFile = isPackageFile2;
            }
            if (!isPackageFile) {
                return null;
            }
            WeakReference weakreference = sCacheFiles.get(path);
            if (weakreference != null) {
                themeZipFile = (OplusThemeZipFile) weakreference.get();
            } else {
                themeZipFile = null;
            }
            if (themeZipFile != null) {
                return themeZipFile;
            }
            OplusThemeZipFile themeZipFile2 = new OplusThemeZipFile(path, metadata, packageName, getPackageName(packageName), resources);
            sCacheFiles.put(path, new WeakReference(themeZipFile2));
            return themeZipFile2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean hasZipDrawables() {
        boolean hasDrawable = false;
        if (this.mZipFile == null) {
            return false;
        }
        synchronized (this.mZipFile) {
            try {
                Enumeration<?> entrys = this.mZipFile.entries();
                while (true) {
                    if (!entrys.hasMoreElements()) {
                        break;
                    }
                    ZipEntry enumEntry = entrys.nextElement();
                    if (enumEntry != null && !enumEntry.isDirectory() && enumEntry.getName() != null && enumEntry.getName().contains(RESOURCES_PATHS[0])) {
                        hasDrawable = true;
                        break;
                    }
                }
            } catch (IllegalArgumentException e) {
                if (DEBUG_THEME) {
                    Log.e(TAG, "Exception when hasZipDrawables, msg = " + e.toString());
                }
            }
        }
        return hasDrawable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void clear() {
        clean(this.mZipFile);
        mEntryCache.clear();
        mCustomValidQueue.clear();
        this.mHasInit = false;
    }

    private static boolean isValidThemeFile(String path) {
        boolean isValid = false;
        File packageFile = new File(path);
        try {
            try {
                if (packageFile.exists()) {
                    if (!packageFile.isDirectory()) {
                        isValid = true;
                    }
                }
            } catch (Exception e) {
                if (DEBUG_THEME) {
                    Log.e(TAG, "isValidThemeFile Exception e: " + e);
                }
            }
            return isValid;
        } finally {
        }
    }

    private static String getValidZipPath(OplusThemeResources.MetaData metadata, String packageName, IResourcesImplExt resources) {
        OplusExtraConfiguration extraConfig;
        String path;
        if (OplusThemeResources.SYSTEM_THEME_PATH.equalsIgnoreCase(metadata.themePath)) {
            String path2 = metadata.themePath + packageName;
            return path2;
        }
        if (OplusThemeResources.FRAMEWORK_NAME.equals(packageName) || OplusThemeResources.OPLUS_NAME.equals(packageName)) {
            Configuration configuration = resources.getConfiguration();
            extraConfig = configuration != null ? configuration.getOplusExtraConfiguration() : null;
        } else {
            Configuration systemConfiguration = resources.getSystemConfiguration();
            extraConfig = systemConfiguration != null ? systemConfiguration.getOplusExtraConfiguration() : null;
        }
        if (extraConfig == null || (extraConfig.mThemeChangedFlags & 256) != 0) {
            path = metadata.themePath + packageName;
        } else {
            int userId = extraConfig.mUserId;
            if (userId <= 0) {
                path = metadata.themePath + packageName;
            } else {
                path = metadata.themePath + userId + "/" + packageName;
            }
        }
        if (OplusThirdPartUtil.ZIPLAUNCHER.equals(packageName) && path.startsWith("/data/theme/") && extraConfig != null && extraConfig.mThemeChangedFlags == 1) {
            if (DEBUG_THEME) {
                Log.v(TAG, "using default theme, do not change launcher icon to third theme, do not use the /data/theme for launcher.");
            }
            return "";
        }
        return path;
    }

    private ThemeFileInfo getInputStreamInner(int index, String path, MultiZipFile file, boolean isCheck) {
        ThemeFileInfo themeFileInfo = getZipInputStream(path, file, isCheck);
        if (themeFileInfo == null && file != null) {
            String str2 = RESOURCES_PATHS[index];
            int i = path.lastIndexOf("/");
            if (i > 0) {
                String str1 = path.substring(i);
                int j = 0;
                while (true) {
                    if (j >= sDensities.length) {
                        break;
                    }
                    String temp = str2 + OplusDisplayUtils.getDensitySuffix(sDensities[j]) + str1;
                    if (path.equalsIgnoreCase(temp) || (themeFileInfo = getZipInputStream(temp, file, isCheck)) == null) {
                        j++;
                    } else if (sDensities[j] > 1) {
                        themeFileInfo.mDensity = sDensities[j];
                    }
                }
            }
        }
        return themeFileInfo;
    }

    private ThemeFileInfo getZipInputStream(String path, MultiZipFile file, boolean isCheck) {
        InputStream inputStream;
        if (file == null) {
            return null;
        }
        try {
            ZipEntry zipEntry = mEntryCache.get(path);
            if (zipEntry == null && isZipFileValid(isCheck)) {
                zipEntry = this.mZipFile.getEntry(path);
            }
            if (zipEntry == null || !isZipFileValid(isCheck) || (inputStream = file.getInputStream(zipEntry)) == null) {
                return null;
            }
            mEntryCache.put(path, zipEntry);
            ThemeFileInfo themeFileInfo = new ThemeFileInfo(inputStream, zipEntry.getSize());
            return themeFileInfo;
        } catch (Exception e) {
            Slog.e(TAG, "OplusThemeZipFile Exception e: " + e + " path= " + path + " file= " + file);
            return null;
        }
    }

    private synchronized void openZipFile() {
        File file = new File(this.mPath);
        if (file.exists() && !file.isDirectory()) {
            this.mLastModifyTime = file.lastModified();
            if (this.mLastModifyTime != -1) {
                try {
                    this.mZipFile = new MultiZipFile(file);
                } catch (Exception exception) {
                    if (DEBUG_THEME) {
                        Log.w(TAG, "openZipFile Exception e: " + exception + " path= " + this.mPath);
                    }
                }
            }
        } else {
            this.mZipFile = null;
        }
    }

    private void loadThemeValues(int index, MultiZipFile file) {
        int i = sDensities.length - 1;
        Object[] suffix = {OplusDisplayUtils.getDensitySuffix(sDensities[i])};
        ThemeFileInfo themeFileInfo = getZipInputStream(String.format(ASSETS_THEME_VALUE_FILES[index], suffix), file, false);
        parseXmlStream(index, themeFileInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public final class MultiZipFile extends ZipFile {
        public MultiZipFile(File file) throws IOException {
            super(file);
        }
    }

    private void checkPathForUser() {
        if ("com.android.systemui".equals(this.mPackageName) && "/data/theme/".equals(this.mMetaData.themePath)) {
            OplusExtraConfiguration extraConfig = this.mBaseResources.getSystemConfiguration().getOplusExtraConfiguration();
            int userId = extraConfig == null ? 0 : extraConfig.mUserId;
            if (userId <= 0) {
                this.mPath = this.mMetaData.themePath + this.mPackageName;
            } else {
                this.mPath = this.mMetaData.themePath + userId + "/" + this.mPackageName;
            }
        }
    }

    private static boolean isCutsomZipInValid(String themePkgName, OplusThemeResources.MetaData metadata, IResourcesImplExt resources) {
        OplusExtraConfiguration extraConfig;
        boolean include;
        int index;
        ApplicationInfo info;
        if (sNightWhites.contains(themePkgName) || (extraConfig = resources.getSystemConfiguration().getOplusExtraConfiguration()) == null || (extraConfig.mThemeChangedFlags & 256) == 0) {
            return false;
        }
        String[] strArr = OPLUS_CUSTOM_CHECK_LIST;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                include = false;
                break;
            }
            String pkg = strArr[i];
            if (!themePkgName.equals(pkg)) {
                i++;
            } else {
                include = true;
                break;
            }
        }
        if (!include) {
            return false;
        }
        Boolean valid = mCustomValidQueue.get(themePkgName);
        if (valid != null) {
            return valid.booleanValue();
        }
        String themeData = "";
        try {
            IPackageManager packageManager = ActivityThread.getPackageManager();
            String appPkg = themePkgName;
            if (OplusThemeResources.FRAMEWORK_NAME.equals(themePkgName) || OplusThemeResources.OPLUS_NAME.equals(themePkgName)) {
                appPkg = "com.android.systemui";
            }
            if (packageManager != null && (info = packageManager.getApplicationInfo(appPkg, 128L, extraConfig.mUserId)) != null && info.metaData != null) {
                themeData = info.metaData.getString(OplusThemeUtil.THEME_VERSION_META_DATA);
            }
        } catch (Exception e) {
            Slog.e(TAG, "getThemeMetaData exception: " + e.toString());
        }
        if (TextUtils.isEmpty(themeData)) {
            return false;
        }
        int start = themeData.indexOf(".");
        int end = themeData.lastIndexOf(".");
        if (start < 0 || end < 0) {
            return false;
        }
        String version = themeData.substring(start + 1, end);
        if (TextUtils.isEmpty(version)) {
            return false;
        }
        String appStartVersion = themeData.substring(0, start) + "0";
        String themeVersion = "";
        String realProp = "";
        try {
            OplusActivityManager activityManager = new OplusActivityManager();
            themeVersion = activityManager.getAppThemeVersion(themePkgName, false);
            if (!TextUtils.isEmpty(themeVersion) && (index = themeVersion.indexOf(".")) > 0) {
                realProp = themeVersion.substring(0, index);
            }
        } catch (Exception e2) {
            Slog.e(TAG, "getThemeMetaData RemoteException: " + e2.toString());
        }
        if ((TextUtils.isEmpty(realProp) || realProp.equals(appStartVersion)) && (TextUtils.isEmpty(themeVersion) || themeVersion.contains(version))) {
            mCustomValidQueue.put(themePkgName, false);
            return false;
        }
        mCustomValidQueue.put(themePkgName, true);
        return true;
    }
}
