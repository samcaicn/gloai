package android.app.backup;

import android.app.backup.FullBackup;
import android.util.ArraySet;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BackupAgentExtImpl implements IBackupAgentExt {
    private final BackupAgent mBackupAgent;

    public BackupAgentExtImpl(Object base) {
        this.mBackupAgent = (BackupAgent) base;
    }

    public String getExternalRootDomainToken() {
        return FullBackupExtImpl.MANAGED_EXTERNAL_ROOT_TREE_TOKEN;
    }

    public void handleOplusExternalRootDomain(String packageName, Map<String, Set<FullBackup.BackupScheme.PathWithRequiredFlags>> includeMap, Set<FullBackup.BackupScheme.PathWithRequiredFlags> filterSet, ArraySet<String> traversalExcludeSet, FullBackupDataOutput data) throws IOException {
        if (includeMap.get(FullBackupExtImpl.MANAGED_EXTERNAL_ROOT_TREE_TOKEN) != null) {
            this.mBackupAgent.getWrapper().applyXmlFiltersAndDoFullBackupForDomain(packageName, FullBackupExtImpl.MANAGED_EXTERNAL_ROOT_TREE_TOKEN, includeMap, filterSet, traversalExcludeSet, data);
        }
    }
}
