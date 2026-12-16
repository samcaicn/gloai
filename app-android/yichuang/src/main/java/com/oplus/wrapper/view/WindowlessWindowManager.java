package com.oplus.wrapper.view;

import android.content.res.Configuration;
import android.os.IBinder;
import android.window.InputTransferToken;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WindowlessWindowManager {
    private final android.view.WindowlessWindowManager mWindowlessWindowManager;

    @Deprecated
    public WindowlessWindowManager(Configuration configuration, android.view.SurfaceControl rootSurface, IBinder hostInputToken) {
        throw new RuntimeException("up android-V not supported");
    }

    public WindowlessWindowManager(Configuration configuration, android.view.SurfaceControl rootSurface, InputTransferToken hostInputTransferToken) {
        this.mWindowlessWindowManager = new android.view.WindowlessWindowManager(configuration, rootSurface, hostInputTransferToken);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public android.view.WindowlessWindowManager getWindowlessWindowManager() {
        return this.mWindowlessWindowManager;
    }
}
