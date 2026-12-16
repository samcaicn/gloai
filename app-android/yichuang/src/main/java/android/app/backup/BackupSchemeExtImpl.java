package android.app.backup;

import android.app.backup.FullBackup;
import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import com.oplus.app.backup.OplusBackupManager;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BackupSchemeExtImpl implements IBackupSchemeExt {
    private static final String ILLEGAL_SCHEME_MESSAGE = "Illegal backupScheme field, check your backupScheme";
    public static final int INDEX_DOMAIN = 1;
    public static final int INDEX_INCLUDE = 0;
    public static final int INDEX_PATH = 2;
    public static final int OPLUS_BACKUP_FILTER_RULE_LENGTH = 3;
    private static final String TAG = "BackupSchemeExtImpl";
    public static final String TAG_EXCLUDE = "exclude";
    public static final String TAG_INCLUDE = "include";
    public static final String XML_TAG_DATABASE = "database";
    public static final String XML_TAG_EXTERNAL_ROOT = "external_root";
    public static final String XML_TAG_FILE = "file";
    public static final String XML_TAG_ROOT = "root";
    public static final String XML_TAG_SHAREDPREF = "sharedpref";
    public static final String XML_TAG_SHARED_STORAGE = "shared";
    private File EXTERNAL_ROOT_DIR;
    private final FullBackup.BackupScheme mBackupScheme;
    private String mDatabaseDir;
    private String mExternalRootDir;
    private String mFilesDir;
    private String mRootDir;
    private String mSharedPrefDir;
    private String mSharedStorageDir;

    public BackupSchemeExtImpl(Object base) {
        this.mBackupScheme = (FullBackup.BackupScheme) base;
    }

    public void initExternalRootDir(Context context) {
        if (Process.myUid() != 1000) {
            this.EXTERNAL_ROOT_DIR = context.getExternalFilesDir(null).getParentFile();
        } else {
            this.EXTERNAL_ROOT_DIR = null;
        }
        try {
            this.mFilesDir = initDirFromDomain(XML_TAG_FILE);
            this.mDatabaseDir = initDirFromDomain(XML_TAG_DATABASE);
            this.mSharedPrefDir = initDirFromDomain(XML_TAG_SHAREDPREF);
            this.mRootDir = initDirFromDomain(XML_TAG_ROOT);
            if (this.EXTERNAL_ROOT_DIR != null) {
                this.mExternalRootDir = this.EXTERNAL_ROOT_DIR.getCanonicalPath();
            }
            File storageRoot = Environment.getExternalStorageDirectory();
            if (storageRoot != null) {
                this.mSharedStorageDir = storageRoot.getCanonicalPath();
            }
        } catch (IOException e) {
            Log.e(TAG, "init dirs error", e);
        }
    }

    public void parseOplusBackupScheme(String packageName, Map<String, Set<FullBackup.BackupScheme.PathWithRequiredFlags>> includes, Set<FullBackup.BackupScheme.PathWithRequiredFlags> excludes) {
        List<String> oplusFilterRules;
        if (packageName == null || includes == null || excludes == null || this.mBackupScheme.getWrapper().getBackupDestination() != 3) {
            return;
        }
        includes.clear();
        excludes.clear();
        try {
            OplusBackupManager obm = OplusBackupManager.getOplusBackupManager();
            if (obm != null && (oplusFilterRules = obm.getBackupFilterRule(packageName)) != null) {
                try {
                    parseOplusFilterRules(oplusFilterRules, includes, excludes);
                } catch (IllegalArgumentException e) {
                    obm.handleBackupSchemeFieldError(packageName);
                }
            }
        } catch (Exception e2) {
            Log.e(TAG, "parseOplusBackupScheme: error", e2);
        }
    }

    public String getExternalRootDomain() {
        return "external_root";
    }

    public boolean isExternalRootDomain(String domain) {
        return "external_root".equals(domain);
    }

    public String getExternalRootDomainToken() {
        return FullBackupExtImpl.MANAGED_EXTERNAL_ROOT_TREE_TOKEN;
    }

    public boolean isExternalRootDomainToken(String domainToken) {
        return FullBackupExtImpl.MANAGED_EXTERNAL_ROOT_TREE_TOKEN.equals(domainToken);
    }

    public File getExternalRootDir() {
        return this.EXTERNAL_ROOT_DIR;
    }

    public String getExternalRootDirCanonicalPathOrNull() throws IOException {
        if (this.EXTERNAL_ROOT_DIR != null) {
            return this.EXTERNAL_ROOT_DIR.getCanonicalPath();
        }
        return null;
    }

    private void parseOplusFilterRules(List<String> filterRules, Map<String, Set<FullBackup.BackupScheme.PathWithRequiredFlags>> includes, Set<FullBackup.BackupScheme.PathWithRequiredFlags> excludes) {
        boolean hasSharedRule = false;
        if (filterRules == null) {
            return;
        }
        for (String item : filterRules) {
            String[] ruleItem = handleRuleItem(item);
            if (ruleItem == null || ruleItem.length != 3 || ruleItem[0].isEmpty() || ruleItem[1].isEmpty() || ruleItem[2].isEmpty()) {
                throw new IllegalArgumentException(ILLEGAL_SCHEME_MESSAGE);
            }
            String includeOrExclude = ruleItem[0];
            String domain = ruleItem[1];
            String childPath = ruleItem[2];
            if (XML_TAG_SHARED_STORAGE.equals(domain)) {
                hasSharedRule = true;
            } else {
                insertRuleItem(includes, excludes, includeOrExclude, domain, childPath);
            }
        }
        if (hasSharedRule && includes.size() == 0) {
            insertRuleItem(includes, excludes, TAG_INCLUDE, XML_TAG_FILE, "none");
        }
    }

    private String[] handleRuleItem(String item) {
        if (item == null) {
            Log.w(TAG, "handleRuleItem: item is null");
            return null;
        }
        String itemTrim = item.trim();
        if (itemTrim.isEmpty()) {
            Log.w(TAG, "handleRuleItem trimmed item is empty");
            return null;
        }
        if (itemTrim.startsWith(TAG_INCLUDE) || itemTrim.startsWith(TAG_EXCLUDE)) {
            return splitFilterRule(itemTrim);
        }
        if (itemTrim.startsWith("/")) {
            return convertFilterRule(itemTrim);
        }
        return null;
    }

    public static String[] splitFilterRule(String rule) {
        String[] result = new String[3];
        String ruleTrimmed = rule.trim();
        int spaceIndex = ruleTrimmed.indexOf(" ");
        if (spaceIndex == -1) {
            Log.w(TAG, "splitFilterRule: firstSpaceIndex is -1");
            return null;
        }
        result[0] = ruleTrimmed.substring(0, spaceIndex);
        String ruleSubTrimmed = ruleTrimmed.substring(spaceIndex + 1).trim();
        int spaceIndex2 = ruleSubTrimmed.indexOf(" ");
        if (spaceIndex2 == -1) {
            Log.w(TAG, "splitFilterRule: secondSpaceIndex is -1");
            return null;
        }
        result[1] = ruleSubTrimmed.substring(0, spaceIndex2);
        result[2] = ruleSubTrimmed.substring(spaceIndex2 + 1).trim();
        return result;
    }

    private String[] convertFilterRule(String rule) {
        try {
            String canonicalPath = new File(rule).getCanonicalPath();
            String str = ".";
            if (!TextUtils.isEmpty(this.mFilesDir) && canonicalPath.startsWith(this.mFilesDir)) {
                String subPath = canonicalPath.substring(this.mFilesDir.length());
                if (!subPath.isEmpty()) {
                    str = subPath;
                }
                return new String[]{TAG_INCLUDE, XML_TAG_FILE, str};
            }
            String subPath2 = this.mDatabaseDir;
            if (!TextUtils.isEmpty(subPath2) && canonicalPath.startsWith(this.mDatabaseDir)) {
                String subPath3 = canonicalPath.substring(this.mDatabaseDir.length());
                if (!subPath3.isEmpty()) {
                    str = subPath3;
                }
                return new String[]{TAG_INCLUDE, XML_TAG_DATABASE, str};
            }
            String subPath4 = this.mSharedPrefDir;
            if (!TextUtils.isEmpty(subPath4) && canonicalPath.startsWith(this.mSharedPrefDir)) {
                String subPath5 = canonicalPath.substring(this.mSharedPrefDir.length());
                if (!subPath5.isEmpty()) {
                    str = subPath5;
                }
                return new String[]{TAG_INCLUDE, XML_TAG_SHAREDPREF, str};
            }
            String subPath6 = this.mRootDir;
            if (!TextUtils.isEmpty(subPath6) && canonicalPath.startsWith(this.mRootDir)) {
                String subPath7 = canonicalPath.substring(this.mRootDir.length());
                if (!subPath7.isEmpty()) {
                    str = subPath7;
                }
                return new String[]{TAG_INCLUDE, XML_TAG_ROOT, str};
            }
            String subPath8 = this.mExternalRootDir;
            if (!TextUtils.isEmpty(subPath8) && canonicalPath.startsWith(this.mExternalRootDir)) {
                String subPath9 = canonicalPath.substring(this.mExternalRootDir.length());
                if (!subPath9.isEmpty()) {
                    str = subPath9;
                }
                return new String[]{TAG_INCLUDE, "external_root", str};
            }
            String subPath10 = this.mSharedStorageDir;
            if (!TextUtils.isEmpty(subPath10) && canonicalPath.startsWith(this.mSharedStorageDir)) {
                String subPath11 = canonicalPath.substring(this.mSharedStorageDir.length());
                if (!subPath11.isEmpty()) {
                    str = subPath11;
                }
                return new String[]{TAG_INCLUDE, XML_TAG_SHARED_STORAGE, str};
            }
            return null;
        } catch (IOException e) {
            Log.e(TAG, "convertFilterRule: error", e);
            return null;
        }
    }

    private void insertRuleItem(Map<String, Set<FullBackup.BackupScheme.PathWithRequiredFlags>> includes, Set<FullBackup.BackupScheme.PathWithRequiredFlags> excludes, String includeOrExclude, String domain, String childPath) {
        File domainDirectory = this.mBackupScheme.getWrapper().getDirectoryForCriteriaDomain(domain);
        if (domainDirectory == null) {
            throw new IllegalArgumentException(ILLEGAL_SCHEME_MESSAGE);
        }
        if (TextUtils.isEmpty(childPath)) {
            throw new IllegalArgumentException(ILLEGAL_SCHEME_MESSAGE);
        }
        File canonicalFile = new File(domainDirectory, childPath);
        try {
            if (TAG_INCLUDE.equals(includeOrExclude)) {
                String domainToken = this.mBackupScheme.getWrapper().getTokenForXmlDomain(domain);
                Set<FullBackup.BackupScheme.PathWithRequiredFlags> includeSet = includes.get(domainToken);
                if (includeSet == null) {
                    includeSet = new ArraySet();
                    includes.put(domainToken, includeSet);
                }
                includeSet.add(new FullBackup.BackupScheme.PathWithRequiredFlags(canonicalFile.getCanonicalPath(), 0));
            } else if (TAG_EXCLUDE.equals(includeOrExclude)) {
                excludes.add(new FullBackup.BackupScheme.PathWithRequiredFlags(canonicalFile.getCanonicalPath(), 0));
            } else {
                throw new IllegalArgumentException(ILLEGAL_SCHEME_MESSAGE);
            }
        } catch (IOException e) {
            Log.e(TAG, "file not found", e);
        }
    }

    private String initDirFromDomain(String domain) {
        try {
            File domainFile = this.mBackupScheme.getWrapper().getDirectoryForCriteriaDomain(domain);
            if (domainFile == null) {
                return null;
            }
            return domainFile.getCanonicalPath();
        } catch (IOException e) {
            Log.e(TAG, "initDirFromDomain has exception: " + e);
            return null;
        }
    }
}
