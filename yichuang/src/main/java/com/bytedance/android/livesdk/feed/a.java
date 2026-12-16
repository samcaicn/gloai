package com.bytedance.android.livesdk.feed;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ApiCallBack.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface a {
    void a(EnumC0094a enumC0094a, String str);

    void a(EnumC0094a enumC0094a, String str, com.bytedance.android.live.base.model.feed.a aVar);

    void a(EnumC0094a enumC0094a, String str, Throwable th);

    /* compiled from: ApiCallBack.java */
    /* renamed from: com.bytedance.android.livesdk.feed.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum EnumC0094a {
        REFRESH,
        LOAD_MORE;

        public static EnumC0094a valueOf(String str) {
            return (EnumC0094a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0094a.class, str), EnumC0094a.class, "com.byted.broadcast.lite");
        }
    }
}
