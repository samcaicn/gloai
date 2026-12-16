package android.content.pm;

import android.content.pm.PackageManager;
import android.os.UserHandle;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class CrossProfileAppsInternal {
    public abstract List<UserHandle> getTargetUserProfiles(String str, int i);

    public abstract void setInteractAcrossProfilesAppOp(String str, int i, int i2);

    public abstract boolean verifyPackageHasInteractAcrossProfilePermission(String str, int i) throws PackageManager.NameNotFoundException;

    public abstract boolean verifyUidHasInteractAcrossProfilePermission(String str, int i);
}
