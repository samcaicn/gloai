package android.content.pm;

import android.app.IOplusCommonInjector;
import android.common.OplusFeatureCache;
import android.content.pm.IPackageParserExt;
import android.content.pm.PackageParser;
import android.content.pm.pkg.FrameworkPackageUserState;
import android.content.res.OplusThemeResources;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import com.android.internal.telephony.OplusTelephonyIntents;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PackageParserExtImpl implements IPackageParserExt {
    private static final HashMap<String, String> LEGACY_MAP = new HashMap<>();
    private static final String LEGACY_PREFIX = "oppo";
    private static final String OPLUS_PREFIX = "oplus";
    private static final String PACKAGE_OPLUS = "oplus";
    private PackageParser mPackageParser;

    static {
        if (!TextUtils.isEmpty(LEGACY_PREFIX)) {
            LEGACY_MAP.put("oplus.permission.OPLUS_COMPONENT_SAFE".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX).replace(OplusThemeResources.OPLUS_PACKAGE.toUpperCase(), LEGACY_PREFIX.toUpperCase()), "oplus.permission.OPLUS_COMPONENT_SAFE");
            LEGACY_MAP.put("com.oplus.permission.safe.PRIVATE".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.PRIVATE");
            LEGACY_MAP.put("com.oplus.permission.safe.RUS".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.RUS");
            LEGACY_MAP.put("com.oplus.permission.safe.SAU".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.SAU");
            LEGACY_MAP.put("com.oplus.permission.safe.FACE".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.FACE");
            LEGACY_MAP.put("com.oplus.permission.safe.FINGERPRINT".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.FINGERPRINT");
            LEGACY_MAP.put("com.oplus.permission.safe.BACKUP".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.BACKUP");
            LEGACY_MAP.put(OplusTelephonyIntents.OPLUS_SAFE_SECURITY_PERMISSION.replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), OplusTelephonyIntents.OPLUS_SAFE_SECURITY_PERMISSION);
            LEGACY_MAP.put("com.oplus.permission.safe.PERSISTENT".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.PERSISTENT");
            LEGACY_MAP.put("com.oplus.permission.safe.FINANCIAL".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.FINANCIAL");
            LEGACY_MAP.put("com.oplus.permission.safe.AUTHENTICATE".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.AUTHENTICATE");
            LEGACY_MAP.put("com.oplus.permission.safe.KEY_EVENT".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.KEY_EVENT");
            LEGACY_MAP.put("com.oplus.permission.safe.PASSWORD".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.PASSWORD");
            LEGACY_MAP.put("com.oplus.permission.safe.ACCOUNTS".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.ACCOUNTS");
            LEGACY_MAP.put("com.oplus.permission.safe.SAFE_MANAGER".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.SAFE_MANAGER");
            LEGACY_MAP.put("com.oplus.permission.safe.APP_MANAGER".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.APP_MANAGER");
            LEGACY_MAP.put("com.oplus.permission.safe.DCS".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.DCS");
            LEGACY_MAP.put("com.oplus.permission.safe.UPDATE".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.UPDATE");
            LEGACY_MAP.put("com.oplus.permission.safe.PUSH".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.PUSH");
            LEGACY_MAP.put(OplusTelephonyIntents.OPLUS_DEEPTHINKER_SAFE_PERMISSION.replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), OplusTelephonyIntents.OPLUS_DEEPTHINKER_SAFE_PERMISSION);
            LEGACY_MAP.put("com.oplus.permission.safe.MMS".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.MMS");
            LEGACY_MAP.put("com.oplus.permission.safe.PHONE".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.PHONE");
            LEGACY_MAP.put("com.oplus.permission.safe.KEYGUARD".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.KEYGUARD");
            LEGACY_MAP.put("com.oplus.permission.safe.LOCATION".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.LOCATION");
            LEGACY_MAP.put("com.oplus.permission.safe.NFC".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.NFC");
            LEGACY_MAP.put("com.oplus.permission.safe.CONNECTIVITY".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.CONNECTIVITY");
            LEGACY_MAP.put("com.oplus.permission.safe.BLUETOOTH".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.BLUETOOTH");
            LEGACY_MAP.put("com.oplus.permission.safe.CAMERA".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.CAMERA");
            LEGACY_MAP.put("com.oplus.permission.safe.PICTURE".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.PICTURE");
            LEGACY_MAP.put("com.oplus.permission.safe.CLIPBOARD".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.CLIPBOARD");
            LEGACY_MAP.put("com.oplus.permission.safe.LOG".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.LOG");
            LEGACY_MAP.put("com.oplus.permission.safe.CLOUD".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.CLOUD");
            LEGACY_MAP.put("com.oplus.permission.safe.SENSOR".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.SENSOR");
            LEGACY_MAP.put("com.oplus.permission.safe.IOT".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.IOT");
            LEGACY_MAP.put("com.oplus.permission.safe.PROTECT".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.PROTECT");
            LEGACY_MAP.put("com.oplus.permission.safe.SDCARD".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.SDCARD");
            LEGACY_MAP.put("com.oplus.permission.safe.USB".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.USB");
            LEGACY_MAP.put("com.oplus.permission.safe.EMAIL".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.EMAIL");
            LEGACY_MAP.put("com.oplus.permission.safe.SETTINGS".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.SETTINGS");
            LEGACY_MAP.put("com.oplus.permission.safe.MEDIA".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.MEDIA");
            LEGACY_MAP.put("com.oplus.permission.safe.GAME".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.GAME");
            LEGACY_MAP.put("com.oplus.permission.safe.ASSISTANT".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.ASSISTANT");
            LEGACY_MAP.put("com.oplus.permission.safe.SMART_HOME".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.SMART_HOME");
            LEGACY_MAP.put("com.oplus.permission.safe.WEAR".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.WEAR");
            LEGACY_MAP.put("com.oplus.permission.safe.VOICE".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.VOICE");
            LEGACY_MAP.put("com.oplus.permission.safe.ENTERTAINMENT".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.ENTERTAINMENT");
            LEGACY_MAP.put("com.oplus.permission.safe.ACCESSIBILITY".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.ACCESSIBILITY");
            LEGACY_MAP.put("com.oplus.permission.safe.SHARE".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.SHARE");
            LEGACY_MAP.put("com.oplus.permission.safe.READ_COMMON".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.READ_COMMON");
            LEGACY_MAP.put("com.oplus.permission.safe.SETTINGS_SEARCH".replace(OplusThemeResources.OPLUS_PACKAGE, LEGACY_PREFIX), "com.oplus.permission.safe.SETTINGS_SEARCH");
        }
    }

    public PackageParserExtImpl(Object base) {
        this.mPackageParser = (PackageParser) base;
    }

    public static void adjustPermissionInParseBaseApkTags(PackageParser.Package pkg) {
        if (pkg == null || pkg.requestedPermissions == null || pkg.requestedPermissions.size() == 0) {
            return;
        }
        Set<Map.Entry<String, String>> permissionEntrys = LEGACY_MAP.entrySet();
        for (Map.Entry<String, String> entry : permissionEntrys) {
            String permissionNameOld = entry.getKey();
            String permissionNameNew = entry.getValue();
            if (pkg.requestedPermissions.contains(permissionNameOld) && !pkg.requestedPermissions.contains(permissionNameNew)) {
                pkg.requestedPermissions.add(permissionNameNew);
            }
            if (pkg.requestedPermissions.contains(permissionNameNew) && !pkg.requestedPermissions.contains(permissionNameOld)) {
                pkg.requestedPermissions.add(permissionNameOld);
            }
        }
    }

    public void hookSetMaxAspectRatio(PackageParser.Package owner, float maxAspectRatio) {
        owner.applicationInfo.maxAspectRatio = maxAspectRatio;
    }

    public void hookParseActivityAlias(PackageParser.Activity a, Resources res, XmlResourceParser parser, PackageParser.Activity target) {
        ((IOplusCommonInjector) OplusFeatureCache.getOrCreate(IOplusCommonInjector.DEFAULT, new Object[0])).hookActivityAliasTheme(a, res, parser, target);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class StaticExtImpl implements IPackageParserExt.IStaticExt {
        private StaticExtImpl() {
        }

        public static StaticExtImpl getInstance(Object obj) {
            return LazyHolder.INSTANCE;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class LazyHolder {
            private static final StaticExtImpl INSTANCE = new StaticExtImpl();

            private LazyHolder() {
            }
        }

        public boolean skipValidateName(String pkgName) {
            return OplusThemeResources.OPLUS_PACKAGE.equals(pkgName);
        }

        public void adjustPermissionInParseBaseApkCommon(PackageParser.Package pkg) {
            if (pkg == null || pkg.requestedPermissions == null || pkg.requestedPermissions.size() == 0) {
                return;
            }
            Set<Map.Entry<String, String>> permissionEntrys = PackageParserExtImpl.LEGACY_MAP.entrySet();
            for (Map.Entry<String, String> entry : permissionEntrys) {
                String permissionNameOld = entry.getKey();
                String permissionNameNew = entry.getValue();
                if (pkg.requestedPermissions.contains(permissionNameOld) && !pkg.requestedPermissions.contains(permissionNameNew)) {
                    pkg.requestedPermissions.add(permissionNameNew);
                }
                if (pkg.requestedPermissions.contains(permissionNameNew) && !pkg.requestedPermissions.contains(permissionNameOld)) {
                    pkg.requestedPermissions.add(permissionNameOld);
                }
            }
        }

        public void hookUpdateApplicationInfo(IApplicationInfoExt applicationInfoExt, FrameworkPackageUserState state) {
            if (applicationInfoExt != null && state != null) {
                applicationInfoExt.setOplusFreezeState(state.getOplusFreezeState());
            }
        }
    }
}
