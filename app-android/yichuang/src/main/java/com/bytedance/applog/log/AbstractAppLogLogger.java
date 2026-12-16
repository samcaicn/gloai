package com.bytedance.applog.log;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class AbstractAppLogLogger implements IAppLogLogger {
    private static final char CHAR_PLACEHOLDER = ' ';
    private static final Map<String, IAppLogLogger> loggerMap = new ConcurrentHashMap();
    private String appId;
    private final List<String> loggerTags;

    public AbstractAppLogLogger() {
        ArrayList arrayList = new ArrayList();
        this.loggerTags = arrayList;
        arrayList.add("logger@" + hashCode());
    }

    @Override // com.bytedance.applog.log.IAppLogLogger
    public void setAppId(String str) {
        this.appId = str;
        loggerMap.put(str, this);
        debug("Current logger bind to appId {}", str);
    }

    public static IAppLogLogger getLogger(String str) {
        return (IAppLogLogger) ZeusTransformUtils.preCheckCast(loggerMap.get(str), IAppLogLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void process(int i, int i2, List<String> list, Throwable th, String str, Object... objArr) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (LogProcessorHolder.noAnyProcessor()) {
            return;
        }
        LogInfo build = LogInfo.builder().appId(this.appId).category(i).level(i2).thread(Thread.currentThread().getName()).throwable(th).tags(getTags(list2)).message(format(str, objArr)).build();
        LogProcessorHolder.commonProcess(build);
        ILogProcessor appProcessor = LogProcessorHolder.getAppProcessor(this.appId);
        if (appProcessor != null) {
            appProcessor.onLog(build);
        }
    }

    public List<String> getTags(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 != null && list2.size() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.loggerTags);
            arrayList.addAll(list2);
            return arrayList;
        }
        return this.loggerTags;
    }

    public String format(String str, Object... objArr) {
        try {
            StringBuilder sb = new StringBuilder();
            if (objArr != null && objArr.length != 0 && str.contains("{}")) {
                int length = str.length();
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    char charAt = str.charAt(i);
                    char charAt2 = i < length + (-1) ? str.charAt(i + 1) : CHAR_PLACEHOLDER;
                    if (charAt == '{' && charAt2 == '}') {
                        if (i2 < objArr.length) {
                            sb.append(toString(objArr[i2]));
                            i2++;
                        }
                        i++;
                    } else {
                        sb.append(charAt);
                    }
                    i++;
                }
                return sb.toString();
            }
            sb.append(str);
            return sb.toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    private String toString(Object obj) {
        return obj != null ? obj.toString() : "";
    }
}
