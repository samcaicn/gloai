package android.server.accessibility;

import android.content.ComponentName;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IAccessibilityUserStateExt {
    public static final int COLOR_STATE_DIRECT_ENABLED = 128;

    default boolean getAccessibilityUserState(Set<ComponentName> enabledServices) {
        return false;
    }
}
