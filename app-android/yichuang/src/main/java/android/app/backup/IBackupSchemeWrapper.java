package android.app.backup;

import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBackupSchemeWrapper {
    default IBackupSchemeExt getExtImpl() {
        return new IBackupSchemeExt() { // from class: android.app.backup.IBackupSchemeWrapper.1
        };
    }

    default int getBackupDestination() {
        return 0;
    }

    default String getTokenForXmlDomain(String domain) {
        return null;
    }

    default File extractCanonicalFile(File domain, String filePathFromXml) {
        return null;
    }

    default File getDirectoryForCriteriaDomain(String domain) {
        return null;
    }
}
