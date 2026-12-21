package com.android.internal.accessibility.util;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ComponentName;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArraySet;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.internal.accessibility.common.ShortcutConstants;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.StringJoiner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class ShortcutUtils {
    private static final TextUtils.SimpleStringSplitter sStringColonSplitter = new TextUtils.SimpleStringSplitter(ShortcutConstants.SERVICES_SEPARATOR);

    private ShortcutUtils() {
    }

    @Deprecated
    public static void optInValueToSettings(Context context, int shortcutType, String componentId) {
        StringJoiner joiner = new StringJoiner(String.valueOf(ShortcutConstants.SERVICES_SEPARATOR));
        String targetKey = convertToKey(shortcutType);
        String targetString = Settings.Secure.getString(context.getContentResolver(), targetKey);
        if (isComponentIdExistingInSettings(context, shortcutType, componentId)) {
            return;
        }
        if (!TextUtils.isEmpty(targetString)) {
            joiner.add(targetString);
        }
        joiner.add(componentId);
        Settings.Secure.putString(context.getContentResolver(), targetKey, joiner.toString());
    }

    @Deprecated
    public static void optOutValueFromSettings(Context context, int shortcutType, String componentId) {
        StringJoiner joiner = new StringJoiner(String.valueOf(ShortcutConstants.SERVICES_SEPARATOR));
        String targetsKey = convertToKey(shortcutType);
        String targetsValue = Settings.Secure.getString(context.getContentResolver(), targetsKey);
        if (TextUtils.isEmpty(targetsValue)) {
            return;
        }
        sStringColonSplitter.setString(targetsValue);
        while (sStringColonSplitter.hasNext()) {
            String id = sStringColonSplitter.next();
            if (!TextUtils.isEmpty(id) && !componentId.equals(id)) {
                joiner.add(id);
            }
        }
        Settings.Secure.putString(context.getContentResolver(), targetsKey, joiner.toString());
    }

    public static boolean isComponentIdExistingInSettings(Context context, int shortcutType, String componentId) {
        String targetKey = convertToKey(shortcutType);
        String targetString = Settings.Secure.getString(context.getContentResolver(), targetKey);
        if (TextUtils.isEmpty(targetString)) {
            return false;
        }
        sStringColonSplitter.setString(targetString);
        while (sStringColonSplitter.hasNext()) {
            String id = sStringColonSplitter.next();
            if (componentId.equals(id)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isShortcutContained(Context context, int shortcutType, String componentId) {
        AccessibilityManager am = (AccessibilityManager) context.getSystemService("accessibility");
        List<String> requiredTargets = am.getAccessibilityShortcutTargets(shortcutType);
        return requiredTargets.contains(componentId);
    }

    public static String convertToKey(int type) {
        switch (type) {
            case 1:
                return "accessibility_button_targets";
            case 2:
                return "accessibility_shortcut_target_service";
            case 4:
                return "accessibility_display_magnification_enabled";
            case 8:
                return "accessibility_magnification_two_finger_triple_tap_enabled";
            case 16:
                return "accessibility_qs_targets";
            default:
                throw new IllegalArgumentException("Unsupported user shortcut type: " + type);
        }
    }

    public static void updateInvisibleToggleAccessibilityServiceEnableState(Context context, Set<String> componentNames, int userId) {
        AccessibilityManager am = (AccessibilityManager) context.getSystemService("accessibility");
        if (am == null) {
            return;
        }
        List<AccessibilityServiceInfo> installedServices = am.getInstalledAccessibilityServiceList();
        Set<String> invisibleToggleServices = new ArraySet<>();
        for (AccessibilityServiceInfo serviceInfo : installedServices) {
            if (AccessibilityUtils.getAccessibilityServiceFragmentType(serviceInfo) == 1) {
                invisibleToggleServices.add(serviceInfo.getComponentName().flattenToString());
            }
        }
        Set<String> servicesWithShortcuts = new ArraySet<>();
        for (int shortcutType : ShortcutConstants.USER_SHORTCUT_TYPES) {
            servicesWithShortcuts.addAll(getShortcutTargetsFromSettings(context, shortcutType, userId));
        }
        for (String componentName : componentNames) {
            if (invisibleToggleServices.contains(componentName)) {
                boolean enableA11yService = servicesWithShortcuts.contains(componentName);
                AccessibilityUtils.setAccessibilityServiceState(context, ComponentName.unflattenFromString(componentName), enableA11yService, userId);
            }
        }
    }

    public static Set<String> getShortcutTargetsFromSettings(Context context, int shortcutType, int userId) {
        String targetKey = convertToKey(shortcutType);
        if ("accessibility_display_magnification_enabled".equals(targetKey) || "accessibility_magnification_two_finger_triple_tap_enabled".equals(targetKey)) {
            boolean magnificationEnabled = Settings.Secure.getIntForUser(context.getContentResolver(), targetKey, 0, userId) == 1;
            return magnificationEnabled ? Set.of(AccessibilityShortcutController.MAGNIFICATION_CONTROLLER_NAME) : Collections.emptySet();
        }
        String targetString = Settings.Secure.getStringForUser(context.getContentResolver(), targetKey, userId);
        if (TextUtils.isEmpty(targetString)) {
            return Collections.emptySet();
        }
        Set<String> targets = new ArraySet<>();
        sStringColonSplitter.setString(targetString);
        while (sStringColonSplitter.hasNext()) {
            targets.add(sStringColonSplitter.next());
        }
        return Collections.unmodifiableSet(targets);
    }
}
