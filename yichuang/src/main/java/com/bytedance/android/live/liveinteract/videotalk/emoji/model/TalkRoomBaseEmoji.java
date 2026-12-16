package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TalkRoomBaseEmoji {
    public transient Type type = Type.NormalEmoji;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum Type {
        DummyEmoji,
        NormalEmoji;

        public static Type valueOf(String str) {
            return (Type) ZeusTransformUtils.preCheckCast(Enum.valueOf(Type.class, str), Type.class, "com.byted.broadcast.lite");
        }
    }
}
