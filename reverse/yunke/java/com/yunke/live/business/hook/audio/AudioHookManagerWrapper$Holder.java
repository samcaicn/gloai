package com.yunke.live.business.hook.audio;
final class AudioHookManagerWrapper$Holder {
    public static final com.yunke.live.business.hook.audio.AudioHookManagerWrapper$Holder INSTANCE;
    private static final com.yunke.live.business.hook.audio.AudioHookManagerWrapper instance;

    static AudioHookManagerWrapper$Holder()
    {
        com.yunke.live.business.hook.audio.AudioHookManagerWrapper$Holder.INSTANCE = new com.yunke.live.business.hook.audio.AudioHookManagerWrapper$Holder();
        com.yunke.live.business.hook.audio.AudioHookManagerWrapper$Holder.instance = new com.yunke.live.business.hook.audio.AudioHookManagerWrapper(0);
        return;
    }

    private AudioHookManagerWrapper$Holder()
    {
        return;
    }

    public final com.yunke.live.business.hook.audio.AudioHookManagerWrapper getInstance()
    {
        return com.yunke.live.business.hook.audio.AudioHookManagerWrapper$Holder.instance;
    }
}
