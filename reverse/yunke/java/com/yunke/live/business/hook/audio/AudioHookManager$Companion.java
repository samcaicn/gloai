package com.yunke.live.business.hook.audio;
public final class AudioHookManager$Companion {

    private AudioHookManager$Companion()
    {
        return;
    }

    public synthetic AudioHookManager$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.live.business.hook.audio.AudioHookManager create()
    {
        com.yunke.live.business.hook.audio.DefaultAudioHookManager v1_0 = com.yunke.base.utils.o.a;
        if (!v1_0.c()) {
            if (!v1_0.d()) {
                if (!v1_0.a()) {
                    if (!com.yunke.base.utils.DeviceBrandUtil.a.j()) {
                        com.yunke.live.business.hook.audio.DefaultAudioHookManager v1_3 = new com.yunke.live.business.hook.audio.DefaultAudioHookManager;
                        v1_3();
                        return v1_3;
                    } else {
                        com.yunke.live.business.hook.audio.DefaultAudioHookManager v1_4 = new com.yunke.live.business.hook.audio.OPPOAudioHookManager;
                        v1_4();
                        return v1_4;
                    }
                } else {
                    com.yunke.live.business.hook.audio.DefaultAudioHookManager v1_5 = new com.yunke.live.business.hook.audio.AllowHookDeviceAudioHookManager;
                    v1_5();
                    return v1_5;
                }
            } else {
                com.yunke.live.business.hook.audio.DefaultAudioHookManager v1_6 = new com.yunke.live.business.hook.audio.RealmeGTAudioHookManager;
                v1_6();
                return v1_6;
            }
        } else {
            com.yunke.live.business.hook.audio.DefaultAudioHookManager v1_7 = new com.yunke.live.business.hook.audio.Realme12ProAudioHookManager;
            v1_7();
            return v1_7;
        }
    }

    public final boolean isAllowRegisterHookListener(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "packageName");
        if ((!com.yunke.base.utils.o.a.c()) && (!kotlin.jvm.internal.Intrinsics.areEqual(p1, "com.yunke.seeder_director"))) {
            return 0;
        } else {
            return 1;
        }
    }
}
