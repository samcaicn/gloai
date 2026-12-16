package android.content;

import android.os.SystemProperties;
import android.util.Log;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ClipboardManagerExtImpl implements IClipboardManagerExt {
    private static final String CLASS_DELIMITER = ";";
    private static final boolean DEBUG = false;
    private static final String DEFAULT_PKG = "default";
    private static final String METHOD_DELIMITER = ",";
    private static final String TAG = "ClipboardService-ClipboardManagerExt";
    private static Map<String, String> sCurrentUserPath;
    private static Map<String, Map<String, String>> sCurrentUserWritePath;
    private static final boolean DEBUG_LOG_LOCAL = SystemProperties.getBoolean("persist.sys.assert.panic.test_local", false);
    private static final boolean DEBUG_LOG = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    public ClipboardManagerExtImpl(Object obj) {
    }

    public boolean adjustBeforeGetPrimaryClip(Context context, String pkg, int userId) {
        try {
            Map<String, String> currentUserPath = sCurrentUserPath;
            if (currentUserPath == null || currentUserPath.isEmpty()) {
                sCurrentUserPath = getCurrentUserPathInfo();
            }
            StackTraceElement[] elements = Thread.currentThread().getStackTrace();
            for (StackTraceElement element : elements) {
                String keyClassName = element.getClassName().split("\\$")[0];
                if (sCurrentUserPath.containsKey(keyClassName)) {
                    String valueMethod = sCurrentUserPath.get(keyClassName);
                    boolean userClip = "?".equals(valueMethod) ? true : Pattern.matches(valueMethod, element.getMethodName());
                    if (DEBUG_LOG) {
                        Log.d(TAG, "package: " + pkg + " getPrimaryClip from user: " + userClip);
                    }
                    return userClip;
                }
            }
        } catch (Exception e) {
            Log.d(TAG, "hookGetPrimaryClip has exception");
        }
        return false;
    }

    public ClipData hookGetPrimaryClip(String pkg, int userId) {
        return getUserPrimaryClip(pkg, userId);
    }

    private ClipData getUserPrimaryClip(String pkg, int userId) {
        return OplusClipboardManager.getUserPrimaryClip(pkg, userId);
    }

    private Map<String, String> getUserPathInfo() {
        return OplusClipboardManager.getUserPathInfo();
    }

    private static Map<String, String> getLocalRuleMap() {
        Map<String, String> localMap = new HashMap<>();
        localMap.put("android.widget.TextView", "canPasteAsPlainText|canPaste|paste");
        localMap.put("android.widget.Editor", "onClick|onActionItemClicked");
        localMap.put("android.view.View", "performLongClick|performClick");
        localMap.put("org.chromium.ui.base.Clipboard", "?");
        localMap.put("com.xunmeng.pinduoduo.search.widgets.SearchSuggestionEditText", "onTextContextMenuItem");
        localMap.put("com.tencent.mm.ui.widget.edittext.PasterEditText", "onTextContextMenuItem");
        localMap.put("com.tencent.mm.pluginsdk.ui.chat.ChatFooter", "onLongClick");
        return localMap;
    }

    private Map<String, String> getCurrentUserPathInfo() {
        Map<String, String> remoteUserPathInfo = getUserPathInfo();
        Map<String, String> userPathInfo = getLocalRuleMap();
        if (remoteUserPathInfo != null) {
            userPathInfo.putAll(remoteUserPathInfo);
        }
        return userPathInfo;
    }

    private Map<String, String> getUserWriteClipboardPathInfo() {
        return OplusClipboardManager.getUserWriteClipboardPathInfo();
    }

    public void checkBeforeSetPrimaryClip(String pkg, ClipData clipData) {
        try {
            clipData.getClipDataWrapper().getExtImpl().setPrimaryClipPackage(pkg);
            Map<String, Map<String, String>> currentUserPath = sCurrentUserWritePath;
            if (currentUserPath == null || currentUserPath.isEmpty()) {
                sCurrentUserWritePath = getCurrentUserWriteClipboardPathInfo();
            }
            if (sCurrentUserWritePath.containsKey(pkg)) {
                boolean isUserWrite = false;
                StackTraceElement[] elements = Thread.currentThread().getStackTrace();
                for (StackTraceElement element : elements) {
                    String keyClassName = element.getClassName().split("\\$")[0];
                    if (DEBUG_LOG_LOCAL) {
                        Log.d(TAG, "checkBeforeSetPrimaryClip StackTraceElement class name: " + element.getClassName());
                        Log.d(TAG, "checkBeforeSetPrimaryClip StackTraceElement method name: " + element.getMethodName());
                        Log.d(TAG, "checkBeforeSetPrimaryClip: keyClassName=" + keyClassName);
                    }
                    for (Map.Entry<String, Map<String, String>> entry : sCurrentUserWritePath.entrySet()) {
                        if (!pkg.equals(entry.getKey()) && !"default".equals(entry.getKey())) {
                            if (DEBUG_LOG_LOCAL) {
                                Log.d(TAG, "checkBeforeSetPrimaryClip: current path not contain the key class");
                            }
                        }
                        isUserWrite = checkCurrentPackage(keyClassName, entry.getValue(), element);
                        if (isUserWrite) {
                            break;
                        }
                    }
                    if (isUserWrite) {
                        break;
                    }
                }
                clipData.getClipDataWrapper().getExtImpl().setIsWriteByUser(isUserWrite);
                if (DEBUG_LOG) {
                    Log.d(TAG, "checkBeforeSetPrimaryClip: package=" + pkg + " setPrimaryClip from user=" + isUserWrite);
                }
            }
        } catch (Exception e) {
            Log.d(TAG, "checkBeforeSetPrimaryClip has exception");
        }
    }

    private boolean checkCurrentPackage(String keyClassName, Map<String, String> userPath, StackTraceElement element) {
        if (!userPath.containsKey(keyClassName)) {
            return false;
        }
        String valueMethod = userPath.get(keyClassName);
        return "?".equals(valueMethod) || Pattern.matches(valueMethod, element.getMethodName());
    }

    private static Map<String, Map<String, String>> getLocalUserWriteRuleMap() {
        Map<String, Map<String, String>> localMapofHashMap = new HashMap<>();
        Map<String, String> localMap = new HashMap<>();
        localMap.put("android.widget.TextView", "onTextContextMenuItem");
        localMap.put("android.widget.Editor", "onClick|onActionItemClicked");
        localMap.put("com.android.internal.widget.floatingtoolbar.LocalFloatingToolbarPopup", "onMenuItemClick");
        localMap.put("android.view.View", "performLongClick|performClick");
        localMap.put("org.chromium.ui.base.Clipboard", "?");
        localMapofHashMap.put("default", localMap);
        return localMapofHashMap;
    }

    private Map<String, Map<String, String>> getCurrentUserWriteClipboardPathInfo() {
        Map<String, String> remoteUserPathInfo = getUserWriteClipboardPathInfo();
        Map<String, Map<String, String>> userPathInfo = getLocalUserWriteRuleMap();
        if (remoteUserPathInfo != null) {
            Map<String, Map<String, String>> remoteUserPathInfoMap = new HashMap<>();
            for (Map.Entry<String, String> entry : remoteUserPathInfo.entrySet()) {
                String packageName = entry.getKey();
                String value = entry.getValue();
                Map<String, String> map = new HashMap<>();
                String[] classParts = value.split(CLASS_DELIMITER);
                if (DEBUG_LOG_LOCAL) {
                    Log.d(TAG, "getCurrentUserWriteClipBoardPathInfo: key=" + packageName + " classParts=" + Arrays.toString(classParts));
                }
                for (String classPart : classParts) {
                    String[] classAndMethod = classPart.split(METHOD_DELIMITER);
                    if (classAndMethod.length == 2) {
                        String className = classAndMethod[0];
                        String methodName = classAndMethod[1];
                        map.put(className, methodName);
                    }
                }
                remoteUserPathInfoMap.put(packageName, map);
            }
            userPathInfo.putAll(remoteUserPathInfoMap);
        }
        return userPathInfo;
    }
}
