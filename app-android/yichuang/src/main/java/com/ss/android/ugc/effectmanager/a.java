package com.ss.android.ugc.effectmanager;

import android.content.Context;
import com.ss.ugc.effectplatform.EffectConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DownloadableModelConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    private final Context a;
    private EffectConfig b;

    /* compiled from: DownloadableModelConfig.java */
    /* renamed from: com.ss.android.ugc.effectmanager.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum EnumC0015a {
        TEST,
        ONLINE;

        public static EnumC0015a valueOf(String str) {
            return (EnumC0015a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0015a.class, str), EnumC0015a.class, "com.byted.broadcast.lite");
        }
    }

    public EffectConfig a() {
        return this.b;
    }

    public Context getContext() {
        return this.a;
    }
}
