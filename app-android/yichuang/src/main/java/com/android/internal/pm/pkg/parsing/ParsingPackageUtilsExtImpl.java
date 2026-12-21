package com.android.internal.pm.pkg.parsing;

import android.content.pm.ApplicationInfo;
import android.content.pm.IApplicationInfoExt;
import android.content.pm.OplusPackageManager;
import android.content.res.OplusThemeResources;
import android.content.res.XmlBlock;
import android.content.res.XmlResourceParser;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Slog;
import com.android.internal.pm.pkg.component.ParsedUsesPermissionImpl;
import com.android.internal.telephony.OplusTelephonyIntents;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ParsingPackageUtilsExtImpl implements IParsingPackageUtilsExt {
    private static final HashMap<String, String> LEGACY_MAP = new HashMap<>();
    private static final String LEGACY_PREFIX = "oppo";
    private static final String OPLUS_PREFIX = "oplus";
    private static final String PACKAGE_OPLUS = "oplus";
    private static final int SKIP_ANDROID_TAG_CHECK = 745;
    private static final String TAG = "ParsingPackageUtilsExtImpl";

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

    public ParsingPackageUtilsExtImpl(Object base) {
    }

    public void adjustPermissionInParseBaseApkTags(ParsingPackage pkg) {
        if (pkg == null || pkg.getRequestedPermissions() == null || pkg.getRequestedPermissions().size() == 0) {
            return;
        }
        Set<Map.Entry<String, String>> permissionEntrys = LEGACY_MAP.entrySet();
        for (Map.Entry<String, String> entry : permissionEntrys) {
            String permissionNameOld = entry.getKey();
            String permissionNameNew = entry.getValue();
            if (pkg.getRequestedPermissions().contains(permissionNameOld) && !pkg.getRequestedPermissions().contains(permissionNameNew)) {
                pkg.addUsesPermission(new ParsedUsesPermissionImpl(permissionNameNew, 0));
            }
            if (pkg.getRequestedPermissions().contains(permissionNameNew) && !pkg.getRequestedPermissions().contains(permissionNameOld)) {
                pkg.addUsesPermission(new ParsedUsesPermissionImpl(permissionNameOld, 0));
            }
        }
    }

    public void adjustResultInGenerateApplicationInfoUnchecked(ApplicationInfo ai, int state, IApplicationInfoExt applicationInfoExt) {
        if (applicationInfoExt != null) {
            applicationInfoExt.setOplusFreezeState(state);
        }
    }

    public void adjustXmlValidator(String packageName, XmlResourceParser parser) {
        if (TextUtils.isEmpty(packageName) || parser == null) {
            return;
        }
        try {
            OplusPackageManager pm = new OplusPackageManager();
            boolean bootCompleted = SystemProperties.getBoolean("sys.boot_completed", false);
            Slog.d(TAG, "adjustXmlValidator skip verify tag packageName: " + packageName + " , bootCompleted: " + bootCompleted);
            if ((!bootCompleted || pm.inCptWhiteList(SKIP_ANDROID_TAG_CHECK, packageName)) && (parser instanceof XmlBlock.Parser)) {
                XmlBlock.Parser xmlParser = (XmlBlock.Parser) parser;
                Field field = XmlBlock.Parser.class.getDeclaredField("mValidator");
                field.setAccessible(true);
                field.set(xmlParser, null);
            }
        } catch (IllegalAccessException | NoSuchFieldException e) {
            Slog.d(TAG, "adjustXmlValidator exception occur", e);
        } catch (Exception ex) {
            Slog.d(TAG, "adjustXmlValidator unknown exception occur", ex);
        }
    }
}
