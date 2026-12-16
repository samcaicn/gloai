package com.bytedance.applog.log;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LogProcessorHolder {
    private static final CopyOnWriteArraySet<ILogProcessor> commonProcessors = new CopyOnWriteArraySet<>();
    private static final Map<String, ILogProcessor> mAppProcessors = new ConcurrentHashMap();

    public static void addProcessor(ILogProcessor iLogProcessor) {
        commonProcessors.add((ILogProcessor) ZeusTransformUtils.wrapperContextForParams(iLogProcessor, ILogProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void setProcessor(String str, ILogProcessor iLogProcessor) {
        mAppProcessors.put(str, (ILogProcessor) ZeusTransformUtils.wrapperContextForParams(iLogProcessor, ILogProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static boolean noAnyProcessor() {
        return commonProcessors.isEmpty() && mAppProcessors.isEmpty();
    }

    public static Iterator<ILogProcessor> getCommonProcessors() {
        return commonProcessors.iterator();
    }

    public static Iterator<ILogProcessor> getAppProcessors() {
        return mAppProcessors.values().iterator();
    }

    public static ILogProcessor getAppProcessor(String str) {
        if (isNotEmpty(str)) {
            return (ILogProcessor) ZeusTransformUtils.preCheckCast(mAppProcessors.get(str), ILogProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public static void commonProcess(LogInfo logInfo) {
        if (logInfo == null || commonProcessors.isEmpty()) {
            return;
        }
        Iterator<ILogProcessor> commonProcessors2 = getCommonProcessors();
        while (commonProcessors2.hasNext()) {
            ((ILogProcessor) ZeusTransformUtils.preCheckCast(commonProcessors2.next(), ILogProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onLog(logInfo);
        }
    }

    private static boolean isNotEmpty(String str) {
        return str != null && str.length() > 0;
    }
}
