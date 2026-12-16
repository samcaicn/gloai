package android.content.pm.pkg;

import android.content.pm.overlay.OverlayPaths;
import java.util.Map;
import java.util.Set;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface FrameworkPackageUserState {
    public static final FrameworkPackageUserState DEFAULT = new FrameworkPackageUserStateDefault();

    OverlayPaths getAllOverlayPaths();

    long getCeDataInode();

    Set<String> getDisabledComponents();

    int getDistractionFlags();

    Set<String> getEnabledComponents();

    int getEnabledState();

    String getHarmfulAppWarning();

    int getInstallReason();

    String getLastDisableAppCaller();

    int getOplusFreezeState();

    OverlayPaths getOverlayPaths();

    Map<String, OverlayPaths> getSharedLibraryOverlayPaths();

    String getSplashScreenTheme();

    int getUninstallReason();

    boolean ignorePackageDisabledInIsEnabled(int i, long j);

    boolean isComponentDisabled(String str);

    boolean isComponentEnabled(String str);

    boolean isHidden();

    boolean isInstalled();

    boolean isInstantApp();

    boolean isNotLaunched();

    boolean isStopped();

    boolean isSuspended();

    boolean isVirtualPreload();
}
