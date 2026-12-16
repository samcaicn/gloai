package android.content.pm;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class OplusCustomizeManagerInternal {
    public abstract List<String> getInstallSourceList();

    public abstract boolean isAppInstallAllowed(String str);

    public abstract boolean isInstallSourceEnable();

    public abstract void sendBroadcastForDisallowStore();
}
