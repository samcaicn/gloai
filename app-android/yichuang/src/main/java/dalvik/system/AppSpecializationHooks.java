package dalvik.system;

import android.annotation.SystemApi;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class AppSpecializationHooks {
    private AppSpecializationHooks() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void handleCompatChangesBeforeBindingApplication() {
        com.android.i18n.system.AppSpecializationHooks.handleCompatChangesBeforeBindingApplication();
    }
}
