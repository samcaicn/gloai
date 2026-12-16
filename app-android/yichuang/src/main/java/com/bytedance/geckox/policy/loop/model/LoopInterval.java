package com.bytedance.geckox.policy.loop.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LoopInterval {

    @SerializedName(EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)
    private int interval;

    public int getInterval() {
        return this.interval;
    }

    public LoopInterval(int i) {
        this.interval = i;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum LoopLevel {
        lv_1(1),
        lv_2(2),
        lv_3(3);

        private int level;

        public static LoopLevel valueOf(String str) {
            return (LoopLevel) ZeusTransformUtils.preCheckCast(Enum.valueOf(LoopLevel.class, str), LoopLevel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        LoopLevel(int i) {
            this.level = i;
        }

        public int getLevel() {
            return this.level;
        }
    }
}
