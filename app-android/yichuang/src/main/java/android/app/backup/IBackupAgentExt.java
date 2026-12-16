package android.app.backup;

import android.app.backup.FullBackup;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.util.ArraySet;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBackupAgentExt {
    default String getExternalRootDomainToken() {
        return InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
    }

    default void handleOplusExternalRootDomain(String packageName, Map<String, Set<FullBackup.BackupScheme.PathWithRequiredFlags>> includeMap, Set<FullBackup.BackupScheme.PathWithRequiredFlags> filterSet, ArraySet<String> traversalExcludeSet, FullBackupDataOutput data) throws IOException {
        throw new IOException("default impl of handleOplusExternalRootDomain in ext");
    }
}
