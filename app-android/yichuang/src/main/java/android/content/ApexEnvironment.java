package android.content;

import android.annotation.SystemApi;
import android.os.Environment;
import android.os.UserHandle;
import java.io.File;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class ApexEnvironment {
    private static final String APEX_DATA = "apexdata";
    private final String mApexModuleName;

    public static ApexEnvironment getApexEnvironment(String apexModuleName) {
        Objects.requireNonNull(apexModuleName, "apexModuleName cannot be null");
        return new ApexEnvironment(apexModuleName);
    }

    private ApexEnvironment(String apexModuleName) {
        this.mApexModuleName = apexModuleName;
    }

    public File getDeviceProtectedDataDir() {
        return Environment.buildPath(Environment.getDataMiscDirectory(), new String[]{APEX_DATA, this.mApexModuleName});
    }

    public File getDeviceProtectedDataDirForUser(UserHandle user) {
        return Environment.buildPath(Environment.getDataMiscDeDirectory(user.getIdentifier()), new String[]{APEX_DATA, this.mApexModuleName});
    }

    public File getCredentialProtectedDataDirForUser(UserHandle user) {
        return Environment.buildPath(Environment.getDataMiscCeDirectory(user.getIdentifier()), new String[]{APEX_DATA, this.mApexModuleName});
    }
}
