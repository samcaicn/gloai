package com.yunke.live.business.hook.audio;
public final class AudioPCMHookManager$mAudioHookListener$1 implements android.hardware.HookAudioListener {
    final synthetic com.yunke.live.business.hook.audio.AudioPCMHookManager this$0;

    public AudioPCMHookManager$mAudioHookListener$1(com.yunke.live.business.hook.audio.AudioPCMHookManager p1)
    {
        this.this$0 = p1;
        return;
    }

    private final void replaceWithCleanMicIfNeeded(byte[] p1, int p2, int p3, int p4)
    {
        if (com.yunke.live.business.hook.audio.AudioPCMHookManager.access$isPickUp$p(this.this$0)) {
            byte[] v0_3 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getCleanMicSource$p(this.this$0);
            if ((v0_3 != null) && (v0_3.isRunning())) {
                byte[] v0_1 = v0_3.readPcm(p2);
                if (v0_1 != null) {
                    System.arraycopy(v0_1, 0, p1, 0, p2);
                    return;
                }
            }
        }
        return;
    }

    public void hookProcessRecordBuffer(int p2, byte[] p3, int p4)
    {
        this.hookProcessRecordBuffer(p2, p3, p4, 1065353216);
        return;
    }

    public void hookProcessRecordBuffer(int p18, byte[] p19, int p20, float p21)
    {
        if ((p19 != null) && ((!com.yunke.live.business.HeadsetDetectionManager.a.e()) && ((this.this$0.isAudioHookStart()) && ((p20 != 1364) && (p20 != 640))))) {
            if (com.yunke.live.business.hook.audio.AudioPCMHookManager.access$isPickUp$p(this.this$0)) {
                long v1_11 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getMicNoiseFilter$p(this.this$0);
                if ((v1_11 != 0) && (v1_11.isEnabled() == 1)) {
                    long v1_14 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getMicNoiseFilter$p(this.this$0);
                    if (v1_14 != 0) {
                        v1_14.process(p19, p20, com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getTargetChannelCount$p(this.this$0));
                    }
                }
            }
            long v1_33;
            long v3_5 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getVideoChannel1AudioPcmStore(this.this$0).getPcm(p20);
            byte[] v4 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getVideoChannel2AudioPcmStore(this.this$0).getPcm(p20);
            long v5_1 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getVideoChannel3AudioPcmStore(this.this$0).getPcm(p20);
            byte[] v6 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getSubChannelAudioPcmStore(this.this$0).getPcm(p20);
            byte[] v8 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getBgChannelAudioPcmStore(this.this$0).getPcm(p20);
            byte[] v9 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getBgEnvironmentChannelAudioPcmStore(this.this$0).getPcm(p20);
            byte[] v7 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getPlayerAudioChannelStore(this.this$0).getPcm(p20);
            if (!com.yunke.live.business.hook.audio.AudioPCMHookManager.access$isPickUp$p(this.this$0)) {
                v1_33 = 0;
            } else {
                v1_33 = (com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getMicVolume$p(this.this$0) * p21);
            }
            com.yunke.live.business.hook.audio.MicNoiseFilter v10 = v1_33;
            long v1_37;
            if (v6 == null) {
                v1_37 = 1065353216;
            } else {
                v1_37 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getMainChannelVolumeWhenInteraction(this.this$0);
            }
            float v11_1 = this.this$0;
            long v1_4 = com.yunke.live.business.hook.audio.AudioPCMHookManager.access$mixMultipleVideoChannels(v11_1, p19, v3_5, v4, v5_1, v6, v7, v8, v9, v10, (com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getVideoChannel1Volume$p(v11_1) * v1_37), (com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getVideoChannel2Volume$p(this.this$0) * v1_37), (com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getVideoChannel3Volume$p(this.this$0) * v1_37), (com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getPlayerAudioVolume$p(this.this$0) * v1_37));
            if (v1_4 == 0) {
                if (!com.yunke.live.business.hook.audio.AudioPCMHookManager.access$isPickUp$p(this.this$0)) {
                    kotlin.collections.h.j(p19, 0, 0, p20);
                }
            } else {
                System.arraycopy(v1_4, 0, p19, 0, v1_4.length);
            }
            com.yunke.live.business.hook.audio.SimLabAudioTap v0_4 = com.yunke.live.business.hook.audio.SimLabAudioTap.INSTANCE;
            if (v0_4.bufferedBytes() >= 0) {
                v0_4.enqueue(p19, p20);
            }
        }
        return;
    }

    public void hookStartRecord(int p5, int p6, int p7, int p8)
    {
        timber.log.Timber$b v0_0 = timber.log.Timber.a;
        com.yunke.live.business.hook.audio.MicNoiseFilter v1_1 = v0_0.v("PCMHook");
        String v2_6 = new StringBuilder();
        v2_6.append("hookStartRecord:id=");
        v2_6.append(p5);
        v2_6.append(", sampleRate=");
        v2_6.append(p6);
        v2_6.append(", channel=");
        v2_6.append(p7);
        v2_6.append(", format=");
        v2_6.append(p8);
        String v2_0 = new Object[0];
        v1_1.k(v2_6.toString(), v2_0);
        if ((p6 != 16000) && (p6 != 8000)) {
            if ((com.yunke.live.business.hook.audio.AudioPCMHookManager.access$getMicNoiseFilter$p(this.this$0) == null) && ((p6 > 0) && (p7 > 0))) {
                com.yunke.live.business.hook.audio.AudioPCMHookManager v5_8 = this.this$0;
                com.yunke.live.business.hook.audio.MicNoiseFilter v1_3 = new com.yunke.live.business.hook.audio.MicNoiseFilter(p6, p7);
                timber.log.Timber$b v0_1 = v0_0.v("MicNoiseFilter");
                String v2_4 = new StringBuilder();
                v2_4.append("initialized: ");
                v2_4.append(p6);
                v2_4.append("Hz ch=");
                v2_4.append(p7);
                Object[] v8_2 = new Object[0];
                v0_1.k(v2_4.toString(), v8_2);
                com.yunke.live.business.hook.audio.AudioPCMHookManager.access$setMicNoiseFilter$p(v5_8, v1_3);
            }
            com.yunke.live.business.hook.audio.AudioPCMHookManager.access$setAudioRecordStart$p(this.this$0, 1);
            com.yunke.live.business.hook.audio.AudioPCMHookManager.access$setTargetSampleRate$p(this.this$0, p6);
            com.yunke.live.business.hook.audio.AudioPCMHookManager.access$setTargetChannelCount$p(this.this$0, p7);
            com.yunke.live.business.hook.audio.AudioPCMHookManager.access$get_hookStateFlow$p(this.this$0).setValue(Boolean.TRUE);
            com.yunke.live.business.i.a.f(1);
            return;
        } else {
            return;
        }
    }

    public void hookStopRecord(int p3)
    {
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("PCMHook");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("hookStopRecord：id=");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        v2_1.k(v0_4.toString(), v0_2);
        return;
    }
}
