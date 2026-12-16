package android.app.backup;

import android.app.backup.FullBackup;
import android.content.Context;
import android.content.integrity.InstallerAllowedByManifestFormula;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBackupSchemeExt {
    default void initExternalRootDir(Context context) {
    }

    default void parseOplusBackupScheme(String packageName, Map<String, Set<FullBackup.BackupScheme.PathWithRequiredFlags>> includes, Set<FullBackup.BackupScheme.PathWithRequiredFlags> excludes) {
    }

    default String getExternalRootDomain() {
        return InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
    }

    default boolean isExternalRootDomain(String domain) {
        return false;
    }

    default String getExternalRootDomainToken() {
        return InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
    }

    default boolean isExternalRootDomainToken(String domainToken) {
        return false;
    }

    default File getExternalRootDir() {
        return null;
    }

    default String getExternalRootDirCanonicalPathOrNull() throws IOException {
        throw new IOException("default impl of getExternalRootDirCanonicalPath in ext");
    }
}
