package com.yunke.audio.hook;
 class AudioFSHookManagerProxy$IHookAudioListenerWrapper extends com.yunke.audio.hook.IHookAudioListener$Stub {
    private final android.hardware.HookAudioListener mCallback;

    public AudioFSHookManagerProxy$IHookAudioListenerWrapper(android.hardware.HookAudioListener p1)
    {
        this.mCallback = p1;
        return;
    }

    public void hookProcessRecordBuffer(int p1, byte[] p2, int p3)
    {
        android.hardware.HookAudioListener v0_1 = this.mCallback;
        if (v0_1 != null) {
            v0_1.hookProcessRecordBuffer(p1, p2, p3);
        }
        return;
    }

    public void hookStartRecord(int p1, int p2, int p3, int p4)
    {
        android.hardware.HookAudioListener v0_1 = this.mCallback;
        if (v0_1 != null) {
            v0_1.hookStartRecord(p1, p2, p3, p4);
        }
        return;
    }

    public void hookStopRecord(int p1)
    {
        android.hardware.HookAudioListener v0_1 = this.mCallback;
        if (v0_1 != null) {
            v0_1.hookStopRecord(p1);
        }
        return;
    }
}
