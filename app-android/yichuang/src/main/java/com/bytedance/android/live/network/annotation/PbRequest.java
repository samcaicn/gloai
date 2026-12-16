package com.bytedance.android.live.network.annotation;

import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public @interface PbRequest {
    SwitchType value();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum SwitchType {
        ROOM("room"),
        RANK_LIST("rank_list"),
        FEED(FileUtils.FEED_CACHE),
        REPORT("report"),
        POPULAR("popular"),
        LUCKY_BOX("lucky_box"),
        GIFT("gift"),
        RECHARGE("recharge"),
        SCREEN_CHAT("screen_chat"),
        PREVIEW("preview"),
        OTHER("other");

        public final String key;

        public static SwitchType valueOf(String str) {
            return (SwitchType) ZeusTransformUtils.preCheckCast(Enum.valueOf(SwitchType.class, str), SwitchType.class, "com.byted.broadcast.lite");
        }

        SwitchType(String str) {
            this.key = str;
        }
    }
}
