package com.bytedance.android.livesdk.chatroom.utils;

import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FeedStyleUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    public static boolean a(a aVar) {
        return aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_live_new_feed_style", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
