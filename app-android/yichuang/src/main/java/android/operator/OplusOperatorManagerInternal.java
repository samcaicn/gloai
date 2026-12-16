package android.operator;

import java.util.HashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class OplusOperatorManagerInternal {
    public abstract void changePackagesStatusForNewUser(int i);

    public abstract void deleteFirstSwitchNoneClearFile();

    public abstract void deleteFirstSwitchNoneClearFileInEngineerMasterClear();

    public abstract HashSet<String> getGrantedRuntimePermissionsPostInstall(String str);

    public abstract HashSet<String> getGrantedRuntimePermissionsPreload(String str, boolean z);

    public abstract void testInternal();
}
