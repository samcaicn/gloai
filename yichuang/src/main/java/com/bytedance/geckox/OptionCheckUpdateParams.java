package com.bytedance.geckox;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.policy.loop.model.LoopInterval;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OptionCheckUpdateParams {
    private boolean lazyUpdate;
    private GeckoUpdateListener listener;
    private LoopInterval.LoopLevel loopLevel;
    private boolean enableThrottle = true;
    private Map<String, Map<String, Object>> customParam = new HashMap();
    private boolean enableRetry = true;
    private boolean enableDownloadAutoRetry = true;
    private int updatePriority = 1;
    private boolean innerRequestByUser = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ChannelUpdatePriority {
        public static final int HIGH = 2;
        public static final int LOW = 0;
        public static final int MIDDLE = 1;
        public static final int USE_INTERACTION = 3;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface CustomValue {
        Object getValue();
    }

    public boolean isEnableThrottle() {
        return this.enableThrottle;
    }

    public GeckoUpdateListener getListener() {
        return this.listener;
    }

    public Map<String, Map<String, Object>> getCustomParam() {
        return this.customParam;
    }

    public boolean isEnableRetry() {
        return this.enableRetry;
    }

    public LoopInterval.LoopLevel getLoopLevel() {
        return this.loopLevel;
    }

    public boolean isLazyUpdate() {
        return this.lazyUpdate;
    }

    public boolean isEnableDownloadAutoRetry() {
        return this.enableDownloadAutoRetry;
    }

    public int getChannelUpdatePriority() {
        return this.updatePriority;
    }

    public boolean getInnerRequestByUser() {
        return this.innerRequestByUser;
    }

    public OptionCheckUpdateParams setEnableThrottle(boolean z) {
        this.enableThrottle = z;
        return this;
    }

    public OptionCheckUpdateParams setListener(GeckoUpdateListener geckoUpdateListener) {
        this.listener = geckoUpdateListener;
        return this;
    }

    public OptionCheckUpdateParams setCustomParam(Map<String, Map<String, Object>> map) {
        this.customParam = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public OptionCheckUpdateParams setEnableRetry(boolean z) {
        this.enableRetry = z;
        return this;
    }

    public OptionCheckUpdateParams setEnableDownloadAutoRetry(boolean z) {
        this.enableDownloadAutoRetry = z;
        return this;
    }

    public OptionCheckUpdateParams setLoopLevel(LoopInterval.LoopLevel loopLevel) {
        this.loopLevel = loopLevel;
        return this;
    }

    public OptionCheckUpdateParams setLazyUpdate(boolean z) {
        this.lazyUpdate = z;
        return this;
    }

    public OptionCheckUpdateParams setChannelUpdatePriority(int i) {
        this.updatePriority = i;
        return this;
    }

    public OptionCheckUpdateParams setInnerRequestByUser(boolean z) {
        this.innerRequestByUser = z;
        return this;
    }
}
