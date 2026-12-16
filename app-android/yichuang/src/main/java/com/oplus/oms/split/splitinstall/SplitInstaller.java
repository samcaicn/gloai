package com.oplus.oms.split.splitinstall;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface SplitInstaller {
    void install(int i, List<SplitVersionInfo> list);

    void skipInstall(int i, SplitInstallInternalSessionState splitInstallInternalSessionState);
}
