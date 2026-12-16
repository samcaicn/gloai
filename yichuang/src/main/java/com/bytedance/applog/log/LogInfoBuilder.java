package com.bytedance.applog.log;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LogInfoBuilder {
    private final LogInfo logInfo = new LogInfo();

    public LogInfoBuilder() {
        time(System.currentTimeMillis());
    }

    public LogInfoBuilder time(long j) {
        this.logInfo.setTime(j);
        return this;
    }

    public LogInfoBuilder appId(String str) {
        this.logInfo.setAppId(str);
        return this;
    }

    public LogInfoBuilder thread(String str) {
        this.logInfo.setThread(str);
        return this;
    }

    public LogInfoBuilder level(int i) {
        this.logInfo.setLevel(i);
        return this;
    }

    public LogInfoBuilder category(int i) {
        this.logInfo.setCategory(i);
        return this;
    }

    public LogInfoBuilder tags(List<String> list) {
        this.logInfo.setTags((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this;
    }

    public LogInfoBuilder message(String str) {
        this.logInfo.setMessage(str);
        return this;
    }

    public LogInfoBuilder throwable(Throwable th) {
        this.logInfo.setThrowable(th);
        return this;
    }

    public LogInfo build() {
        return this.logInfo;
    }
}
