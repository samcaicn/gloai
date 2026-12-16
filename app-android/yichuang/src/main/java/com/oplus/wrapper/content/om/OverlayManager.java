package com.oplus.wrapper.content.om;

import android.os.UserHandle;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OverlayManager {
    private final android.content.om.OverlayManager mOverlayManager;

    public OverlayManager(android.content.om.OverlayManager overlayManager) {
        this.mOverlayManager = overlayManager;
    }

    public void setEnabled(String packageName, boolean enable, UserHandle user) throws SecurityException, IllegalStateException {
        this.mOverlayManager.setEnabled(packageName, enable, user);
    }

    public List<android.content.om.OverlayInfo> getOverlayInfosForTarget(String targetPackageName, UserHandle user) {
        return this.mOverlayManager.getOverlayInfosForTarget(targetPackageName, user);
    }
}
