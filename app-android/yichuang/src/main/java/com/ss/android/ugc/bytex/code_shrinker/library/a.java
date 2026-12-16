package com.ss.android.ugc.bytex.code_shrinker.library;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ShrinkType.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum a {
    INVOKE,
    DEFINE,
    INVOKE_AND_DEFINE;


    /* renamed from: d, reason: collision with root package name */
    public static final a f304d = INVOKE;

    public static a valueOf(String str) {
        return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
    }
}
