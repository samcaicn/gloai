package com.yunke.live.business.hook.audio;
public final class AudioPCMHookManager {
    public static final com.yunke.live.business.hook.audio.AudioPCMHookManager$Companion Companion = None;
    private static final boolean ENABLE_PCM_SAVE = True;
    public static final int VIDEO_CHANNEL_1 = 1;
    public static final int VIDEO_CHANNEL_2 = 2;
    public static final int VIDEO_CHANNEL_3 = 3;
    private final int MSG_BG;
    private final int MSG_BG_ENV;
    private final int MSG_PLAYER_AUDIO;
    private final int MSG_SUB;
    private final int MSG_VIDEO_CHANNEL_1;
    private final int MSG_VIDEO_CHANNEL_2;
    private final int MSG_VIDEO_CHANNEL_3;
    private final kotlinx.coroutines.flow.q _hookStateFlow;
    private final kotlin.c bgChannelAudioPcmStore$delegate;
    private float bgChannelVolume;
    private final kotlin.c bgEnvironmentChannelAudioPcmStore$delegate;
    private com.yunke.live.business.hook.audio.CleanMicSource cleanMicSource;
    private final android.content.Context context;
    private kotlinx.coroutines.u1 headsetListenerJob;
    private boolean isAudioRecordStart;
    private boolean isPickUp;
    private boolean isRegisterHookListener;
    private final android.hardware.HookAudioListener mAudioHookListener;
    private com.yunke.live.business.hook.audio.MicNoiseFilter micNoiseFilter;
    private float micVolume;
    private com.yunke.live.business.hook.audio.WavFileRecorder mixedWavRecorder;
    private android.os.Handler pcmHandler;
    private android.os.HandlerThread pcmHandlerThread;
    private final kotlin.c playerAudioChannelStore$delegate;
    private float playerAudioVolume;
    private com.yunke.live.business.hook.audio.WavFileRecorder rawWavRecorder;
    private final kotlin.c subChannelAudioPcmStore$delegate;
    private int targetChannelCount;
    private int targetSampleRate;
    private final kotlin.c videoChannel1AudioPcmStore$delegate;
    private float videoChannel1Volume;
    private final kotlin.c videoChannel2AudioPcmStore$delegate;
    private float videoChannel2Volume;
    private final kotlin.c videoChannel3AudioPcmStore$delegate;
    private float videoChannel3Volume;

    static AudioPCMHookManager()
    {
        com.yunke.live.business.hook.audio.AudioPCMHookManager.Companion = new com.yunke.live.business.hook.audio.AudioPCMHookManager$Companion(0);
        return;
    }

    public AudioPCMHookManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.context = p2;
        this.videoChannel1AudioPcmStore$delegate = kotlin.d.a(com.yunke.live.business.hook.audio.AudioPCMHookManager$videoChannel1AudioPcmStore$2.INSTANCE);
        this.videoChannel2AudioPcmStore$delegate = kotlin.d.a(com.yunke.live.business.hook.audio.AudioPCMHookManager$videoChannel2AudioPcmStore$2.INSTANCE);
        this.videoChannel3AudioPcmStore$delegate = kotlin.d.a(com.yunke.live.business.hook.audio.AudioPCMHookManager$videoChannel3AudioPcmStore$2.INSTANCE);
        this.subChannelAudioPcmStore$delegate = kotlin.d.a(com.yunke.live.business.hook.audio.AudioPCMHookManager$subChannelAudioPcmStore$2.INSTANCE);
        this.bgChannelAudioPcmStore$delegate = kotlin.d.a(com.yunke.live.business.hook.audio.AudioPCMHookManager$bgChannelAudioPcmStore$2.INSTANCE);
        this.bgEnvironmentChannelAudioPcmStore$delegate = kotlin.d.a(com.yunke.live.business.hook.audio.AudioPCMHookManager$bgEnvironmentChannelAudioPcmStore$2.INSTANCE);
        this.playerAudioChannelStore$delegate = kotlin.d.a(com.yunke.live.business.hook.audio.AudioPCMHookManager$playerAudioChannelStore$2.INSTANCE);
        this.playerAudioVolume = 1065353216;
        this.bgChannelVolume = 1045220557;
        this.videoChannel1Volume = 1065353216;
        this.videoChannel2Volume = 1065353216;
        this.videoChannel3Volume = 1065353216;
        this.targetSampleRate = 48000;
        this.targetChannelCount = 2;
        this._hookStateFlow = kotlinx.coroutines.flow.z.a(Boolean.FALSE);
        this.MSG_VIDEO_CHANNEL_2 = 1;
        this.MSG_VIDEO_CHANNEL_3 = 2;
        this.MSG_SUB = 3;
        this.MSG_BG = 4;
        this.MSG_BG_ENV = 5;
        this.MSG_PLAYER_AUDIO = 6;
        this.mAudioHookListener = new com.yunke.live.business.hook.audio.AudioPCMHookManager$mAudioHookListener$1(this);
        return;
    }

    public static synthetic boolean a(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, android.os.Message p1)
    {
        return com.yunke.live.business.hook.audio.AudioPCMHookManager.createPCMHandler$lambda$0(p0, p1);
    }

    public static final synthetic com.yunke.live.business.hook.audio.AudioPcmStore access$getBgChannelAudioPcmStore(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.getBgChannelAudioPcmStore();
    }

    public static final synthetic com.yunke.live.business.hook.audio.AudioPcmStore access$getBgEnvironmentChannelAudioPcmStore(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.getBgEnvironmentChannelAudioPcmStore();
    }

    public static final synthetic com.yunke.live.business.hook.audio.CleanMicSource access$getCleanMicSource$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.cleanMicSource;
    }

    public static final synthetic float access$getMainChannelVolumeWhenInteraction(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.getMainChannelVolumeWhenInteraction();
    }

    public static final synthetic com.yunke.live.business.hook.audio.MicNoiseFilter access$getMicNoiseFilter$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.micNoiseFilter;
    }

    public static final synthetic float access$getMicVolume$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.micVolume;
    }

    public static final synthetic com.yunke.live.business.hook.audio.WavFileRecorder access$getMixedWavRecorder$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.mixedWavRecorder;
    }

    public static final synthetic com.yunke.live.business.hook.audio.AudioPcmStore access$getPlayerAudioChannelStore(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.getPlayerAudioChannelStore();
    }

    public static final synthetic float access$getPlayerAudioVolume$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.playerAudioVolume;
    }

    public static final synthetic com.yunke.live.business.hook.audio.WavFileRecorder access$getRawWavRecorder$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.rawWavRecorder;
    }

    public static final synthetic com.yunke.live.business.hook.audio.AudioPcmStore access$getSubChannelAudioPcmStore(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.getSubChannelAudioPcmStore();
    }

    public static final synthetic int access$getTargetChannelCount$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.targetChannelCount;
    }

    public static final synthetic com.yunke.live.business.hook.audio.AudioPcmStore access$getVideoChannel1AudioPcmStore(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.getVideoChannel1AudioPcmStore();
    }

    public static final synthetic float access$getVideoChannel1Volume$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.videoChannel1Volume;
    }

    public static final synthetic com.yunke.live.business.hook.audio.AudioPcmStore access$getVideoChannel2AudioPcmStore(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.getVideoChannel2AudioPcmStore();
    }

    public static final synthetic float access$getVideoChannel2Volume$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.videoChannel2Volume;
    }

    public static final synthetic com.yunke.live.business.hook.audio.AudioPcmStore access$getVideoChannel3AudioPcmStore(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.getVideoChannel3AudioPcmStore();
    }

    public static final synthetic float access$getVideoChannel3Volume$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.videoChannel3Volume;
    }

    public static final synthetic kotlinx.coroutines.flow.q access$get_hookStateFlow$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0._hookStateFlow;
    }

    public static final synthetic boolean access$isPickUp$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        return p0.isPickUp;
    }

    public static final synthetic byte[] access$mixMultipleVideoChannels(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, byte[] p1, byte[] p2, byte[] p3, byte[] p4, byte[] p5, byte[] p6, byte[] p7, byte[] p8, float p9, float p10, float p11, float p12, float p13)
    {
        return p0.mixMultipleVideoChannels(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    public static final synthetic void access$setAudioRecordStart$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, boolean p1)
    {
        p0.isAudioRecordStart = p1;
        return;
    }

    public static final synthetic void access$setMicNoiseFilter$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, com.yunke.live.business.hook.audio.MicNoiseFilter p1)
    {
        p0.micNoiseFilter = p1;
        return;
    }

    public static final synthetic void access$setTargetChannelCount$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, int p1)
    {
        p0.targetChannelCount = p1;
        return;
    }

    public static final synthetic void access$setTargetSampleRate$p(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, int p1)
    {
        p0.targetSampleRate = p1;
        return;
    }

    public static final synthetic void access$startMixedWavRecorder(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        p0.startMixedWavRecorder();
        return;
    }

    public static final synthetic void access$stopMixedWavRecorder(com.yunke.live.business.hook.audio.AudioPCMHookManager p0)
    {
        p0.stopMixedWavRecorder();
        return;
    }

    private final void cancelHeadsetListenerJob()
    {
        kotlinx.coroutines.u1 v0 = this.headsetListenerJob;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.headsetListenerJob = 0;
        return;
    }

    private final void createPCMHandler()
    {
        android.os.Looper v1_0 = this.pcmHandlerThread;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
        this.pcmHandler = new android.os.Handler(v1_0.getLooper(), new com.yunke.live.business.hook.audio.a(this));
        return;
    }

    private static final boolean createPCMHandler$lambda$0(com.yunke.live.business.hook.audio.AudioPCMHookManager p3, android.os.Message p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "msg");
        try {
            byte[] v0_7 = p4.what;
        } catch (com.yunke.live.business.hook.audio.AudioPcmStore v3_8) {
            timber.log.Timber.a.s(v3_8);
            return 1;
        }
        if (v0_7 != p3.MSG_VIDEO_CHANNEL_1) {
            if (v0_7 != p3.MSG_VIDEO_CHANNEL_2) {
                if (v0_7 != p3.MSG_VIDEO_CHANNEL_3) {
                    if (v0_7 != p3.MSG_SUB) {
                        if (v0_7 != p3.MSG_BG) {
                            if (v0_7 != p3.MSG_BG_ENV) {
                                if (v0_7 != p3.MSG_PLAYER_AUDIO) {
                                    return 1;
                                } else {
                                    com.yunke.live.business.hook.audio.AudioPcmStore v3_1 = p3.getPlayerAudioChannelStore();
                                    byte[] v0_2 = p4.obj;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type kotlin.ByteArray");
                                    v3_1.putPcm(((byte[]) v0_2), p4.arg1, p4.arg2);
                                    return 1;
                                }
                            } else {
                                com.yunke.live.business.hook.audio.AudioPcmStore v3_2 = p3.getBgEnvironmentChannelAudioPcmStore();
                                byte[] v0_4 = p4.obj;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4, "null cannot be cast to non-null type kotlin.ByteArray");
                                v3_2.putPcm(((byte[]) v0_4), p4.arg1, p4.arg2);
                                return 1;
                            }
                        } else {
                            com.yunke.live.business.hook.audio.AudioPcmStore v3_3 = p3.getBgChannelAudioPcmStore();
                            byte[] v0_6 = p4.obj;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6, "null cannot be cast to non-null type kotlin.ByteArray");
                            v3_3.putPcm(((byte[]) v0_6), p4.arg1, p4.arg2);
                            return 1;
                        }
                    } else {
                        com.yunke.live.business.hook.audio.AudioPcmStore v3_4 = p3.getSubChannelAudioPcmStore();
                        byte[] v0_9 = p4.obj;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9, "null cannot be cast to non-null type kotlin.ByteArray");
                        v3_4.putPcm(((byte[]) v0_9), p4.arg1, p4.arg2);
                        return 1;
                    }
                } else {
                    com.yunke.live.business.hook.audio.AudioPcmStore v3_5 = p3.getVideoChannel3AudioPcmStore();
                    byte[] v0_11 = p4.obj;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_11, "null cannot be cast to non-null type kotlin.ByteArray");
                    v3_5.putPcm(((byte[]) v0_11), p4.arg1, p4.arg2);
                    return 1;
                }
            } else {
                com.yunke.live.business.hook.audio.AudioPcmStore v3_6 = p3.getVideoChannel2AudioPcmStore();
                byte[] v0_13 = p4.obj;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13, "null cannot be cast to non-null type kotlin.ByteArray");
                v3_6.putPcm(((byte[]) v0_13), p4.arg1, p4.arg2);
                return 1;
            }
        } else {
            com.yunke.live.business.hook.audio.AudioPcmStore v3_7 = p3.getVideoChannel1AudioPcmStore();
            byte[] v0_15 = p4.obj;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_15, "null cannot be cast to non-null type kotlin.ByteArray");
            v3_7.putPcm(((byte[]) v0_15), p4.arg1, p4.arg2);
            return 1;
        }
    }

    private final com.yunke.live.business.hook.audio.AudioPcmStore getBgChannelAudioPcmStore()
    {
        return ((com.yunke.live.business.hook.audio.AudioPcmStore) this.bgChannelAudioPcmStore$delegate.getValue());
    }

    private final com.yunke.live.business.hook.audio.AudioPcmStore getBgEnvironmentChannelAudioPcmStore()
    {
        return ((com.yunke.live.business.hook.audio.AudioPcmStore) this.bgEnvironmentChannelAudioPcmStore$delegate.getValue());
    }

    private final float getMainChannelVolumeWhenInteraction()
    {
        float v1_9 = com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController().h();
        if (v1_9 != 0) {
            float v1_10 = v1_9.getInteractionVoiceVolume();
            if (v1_10 == 0) {
                return com.yunke.api.live.LiveConfig.a.w();
            } else {
                return (((float) v1_10.intValue()) / 1120403456);
            }
        } else {
            return 1065353216;
        }
    }

    private final com.yunke.live.business.hook.audio.AudioPcmStore getPlayerAudioChannelStore()
    {
        return ((com.yunke.live.business.hook.audio.AudioPcmStore) this.playerAudioChannelStore$delegate.getValue());
    }

    private final com.yunke.live.business.hook.audio.AudioPcmStore getSubChannelAudioPcmStore()
    {
        return ((com.yunke.live.business.hook.audio.AudioPcmStore) this.subChannelAudioPcmStore$delegate.getValue());
    }

    private final com.yunke.live.business.hook.audio.AudioPcmStore getVideoChannel1AudioPcmStore()
    {
        return ((com.yunke.live.business.hook.audio.AudioPcmStore) this.videoChannel1AudioPcmStore$delegate.getValue());
    }

    private final com.yunke.live.business.hook.audio.AudioPcmStore getVideoChannel2AudioPcmStore()
    {
        return ((com.yunke.live.business.hook.audio.AudioPcmStore) this.videoChannel2AudioPcmStore$delegate.getValue());
    }

    private final com.yunke.live.business.hook.audio.AudioPcmStore getVideoChannel3AudioPcmStore()
    {
        return ((com.yunke.live.business.hook.audio.AudioPcmStore) this.videoChannel3AudioPcmStore$delegate.getValue());
    }

    private final byte[] mixMultipleVideoChannels(byte[] p1, byte[] p2, byte[] p3, byte[] p4, byte[] p5, byte[] p6, byte[] p7, byte[] p8, float p9, float p10, float p11, float p12, float p13)
    {
        if (p5 != null) {
            p8 = p5;
        } else {
            if (p7 != 0) {
                p8 = p7;
            }
        }
        float v0_1;
        if (p5 == null) {
            if (p7 == 0) {
                v0_1 = com.yunke.api.live.LiveConfig.a.i();
            } else {
                v0_1 = this.bgChannelVolume;
            }
        } else {
            v0_1 = 1065353216;
        }
        return hardwarebuffer.HardwareBufferJni.getInstance().mixPcmData(p1, p2, p3, p4, p6, p8, p9, p10, p11, p12, p13, v0_1);
    }

    public static synthetic void setBgChannelSampleRate$default(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 10;
        }
        p0.setBgChannelSampleRate(p1, p2, p3);
        return;
    }

    public static synthetic void setBgEnvironmentChannelSampleRate$default(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 10;
        }
        p0.setBgEnvironmentChannelSampleRate(p1, p2, p3);
        return;
    }

    public static synthetic void setMainChannelSampleRate$default(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 10;
        }
        p0.setMainChannelSampleRate(p1, p2, p3);
        return;
    }

    public static synthetic void setPlayerAudioChannelSampleRate$default(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 10;
        }
        p0.setPlayerAudioChannelSampleRate(p1, p2, p3);
        return;
    }

    public static synthetic void setSubChannelSampleRate$default(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 200;
        }
        p0.setSubChannelSampleRate(p1, p2, p3);
        return;
    }

    public static synthetic void setVideoChannelSampleRate$default(com.yunke.live.business.hook.audio.AudioPCMHookManager p0, int p1, int p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 10;
        }
        p0.setVideoChannelSampleRate(p1, p2, p3, p4);
        return;
    }

    private final void startHeadsetListener()
    {
        com.yunke.base.utils.o.a.d();
        return;
    }

    private final void startMixedWavRecorder()
    {
        if ((this.mixedWavRecorder == null) || (this.rawWavRecorder == null)) {
            try {
                java.io.File v0_1 = this.context.getExternalFilesDir("mixed_audio");
            } catch (java.io.File v0_4) {
                String v1_5 = new Object[0];
                timber.log.Timber.a.v("PCMHook").t(v0_4, "启动 WAV 录制失败", v1_5);
                return;
            }
            if (v0_1 == null) {
                v0_1 = this.context.getFilesDir();
            }
            String v1_0 = System.currentTimeMillis();
            if (this.rawWavRecorder == null) {
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("raw_");
                v3_2.append(v1_0);
                v3_2.append(".wav");
                com.yunke.live.business.hook.audio.WavFileRecorder v5_2 = new com.yunke.live.business.hook.audio.WavFileRecorder(new java.io.File(v0_1, v3_2.toString()), this.targetSampleRate, this.targetChannelCount, 0, 8, 0);
                v5_2.start();
                this.rawWavRecorder = v5_2;
            }
            if (this.mixedWavRecorder == null) {
                StringBuilder v3_6 = new StringBuilder();
                v3_6.append("mixed_");
                v3_6.append(v1_0);
                v3_6.append(".wav");
                com.yunke.live.business.hook.audio.WavFileRecorder v5_5 = new com.yunke.live.business.hook.audio.WavFileRecorder(new java.io.File(v0_1, v3_6.toString()), this.targetSampleRate, this.targetChannelCount, 0, 8, 0);
                v5_5.start();
                this.mixedWavRecorder = v5_5;
            }
        }
        return;
    }

    private final void stopMixedWavRecorder()
    {
        int v0_0 = this.rawWavRecorder;
        if (v0_0 != 0) {
            v0_0.stop();
        }
        this.rawWavRecorder = 0;
        com.yunke.live.business.hook.audio.WavFileRecorder v1 = this.mixedWavRecorder;
        if (v1 != null) {
            v1.stop();
        }
        this.mixedWavRecorder = 0;
        return;
    }

    public final void changeMainChannelSampleRate(int p2, int p3)
    {
        this.changeVideoChannelSampleRate(1, p2, p3);
        return;
    }

    public final void changeVideoChannelSampleRate(int p4, int p5, int p6)
    {
        com.yunke.live.business.hook.audio.AudioPcmStore v3_1;
        if (p4 == 1) {
            v3_1 = this.getVideoChannel1AudioPcmStore();
        } else {
            if (p4 == 2) {
                v3_1 = this.getVideoChannel2AudioPcmStore();
            } else {
                if (p4 == 3) {
                    v3_1 = this.getVideoChannel3AudioPcmStore();
                } else {
                    com.yunke.live.business.hook.audio.AudioPcmStore v3_5 = timber.log.Timber.a.v("PCMHook");
                    Object[] v5_3 = new StringBuilder();
                    v5_3.append("无效的视频通道ID: ");
                    v5_3.append(p4);
                    Object[] v5_4 = new Object[0];
                    v3_5.r(v5_3.toString(), v5_4);
                    return;
                }
            }
        }
        v3_1.setSampleRate(p5, p6);
        com.yunke.live.business.hook.audio.AudioPcmStore v3_3 = timber.log.Timber.a.v("PCMHook");
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("改变视频通道 ");
        v0_3.append(p4);
        v0_3.append(" 采样率: ");
        v0_3.append(p5);
        v0_3.append(", 通道数: ");
        v0_3.append(p6);
        Object[] v5_1 = new Object[0];
        v3_3.a(v0_3.toString(), v5_1);
        return;
    }

    public final void clearAllPcm()
    {
        this.getVideoChannel1AudioPcmStore().clearAllPcm();
        this.getVideoChannel2AudioPcmStore().clearAllPcm();
        this.getVideoChannel3AudioPcmStore().clearAllPcm();
        this.getSubChannelAudioPcmStore().clearAllPcm();
        this.getBgChannelAudioPcmStore().clearAllPcm();
        this.getBgEnvironmentChannelAudioPcmStore().clearAllPcm();
        this.getPlayerAudioChannelStore().clearAllPcm();
        return;
    }

    public final void clearPlayerAudioChannelPcm()
    {
        this.getPlayerAudioChannelStore().clearAllPcm();
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.v("PCMHook").a("清除播放器音频通道数据", v0_2);
        return;
    }

    public final void clearVideoChannelPcm(int p3)
    {
        if (p3 == 1) {
            this.getVideoChannel1AudioPcmStore().clearAllPcm();
            return;
        } else {
            if (p3 == 2) {
                this.getVideoChannel2AudioPcmStore().clearAllPcm();
                return;
            } else {
                if (p3 == 3) {
                    this.getVideoChannel3AudioPcmStore().clearAllPcm();
                    return;
                } else {
                    com.yunke.live.business.hook.audio.AudioPcmStore v2_3 = timber.log.Timber.a.v("PCMHook");
                    Object[] v0_4 = new StringBuilder();
                    v0_4.append("无效的视频通道ID: ");
                    v0_4.append(p3);
                    Object[] v0_6 = new Object[0];
                    v2_3.r(v0_4.toString(), v0_6);
                    return;
                }
            }
        }
    }

    public final kotlinx.coroutines.flow.y getHookStateFlow()
    {
        return this._hookStateFlow;
    }

    public final int getMainChannelPcmQueueSize()
    {
        return this.getVideoChannelPcmQueueSize(1);
    }

    public final int getVideoChannelPcmQueueSize(int p3)
    {
        if (p3 == 1) {
            return this.getVideoChannel1AudioPcmStore().getPcmQueueSize();
        } else {
            if (p3 == 2) {
                return this.getVideoChannel2AudioPcmStore().getPcmQueueSize();
            } else {
                if (p3 == 3) {
                    return this.getVideoChannel3AudioPcmStore().getPcmQueueSize();
                } else {
                    int v2_6 = timber.log.Timber.a.v("PCMHook");
                    int v0_4 = new StringBuilder();
                    v0_4.append("无效的视频通道ID: ");
                    v0_4.append(p3);
                    Object[] v1_1 = new Object[0];
                    v2_6.r(v0_4.toString(), v1_1);
                    return 0;
                }
            }
        }
    }

    public final boolean isAudioHookStart()
    {
        if ((!this.isAudioRecordStart) || (!this.isRegisterHookListener)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void putBgChannelPcm(byte[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pcmData");
        if ((this.getBgChannelAudioPcmStore().getSourceSampleRate() != this.targetSampleRate) || (this.getBgChannelAudioPcmStore().getChannelCount() != this.targetChannelCount)) {
            com.yunke.live.business.hook.audio.AudioPcmStore v0_2 = this.pcmHandler;
            if (v0_2 != null) {
                android.os.Message v3_2 = v0_2.obtainMessage(this.MSG_BG, this.targetSampleRate, this.targetChannelCount, p4);
                if (v3_2 != null) {
                    v3_2.sendToTarget();
                }
            }
            return;
        } else {
            this.getBgChannelAudioPcmStore().putPcm(p4, this.targetSampleRate, this.targetChannelCount);
            return;
        }
    }

    public final void putBgEnvChannelPcm(byte[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pcmData");
        if ((this.getBgEnvironmentChannelAudioPcmStore().getSourceSampleRate() != this.targetSampleRate) || (this.getBgEnvironmentChannelAudioPcmStore().getChannelCount() != this.targetChannelCount)) {
            com.yunke.live.business.hook.audio.AudioPcmStore v0_2 = this.pcmHandler;
            if (v0_2 != null) {
                android.os.Message v3_2 = v0_2.obtainMessage(this.MSG_BG_ENV, this.targetSampleRate, this.targetChannelCount, p4);
                if (v3_2 != null) {
                    v3_2.sendToTarget();
                }
            }
            return;
        } else {
            this.getBgEnvironmentChannelAudioPcmStore().putPcm(p4, this.targetSampleRate, this.targetChannelCount);
            return;
        }
    }

    public final void putMainChannelPcm(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pcmData");
        this.putVideoChannelPcm(1, p2);
        return;
    }

    public final void putPlayerAudioChannelPcm(byte[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pcmData");
        if ((this.getPlayerAudioChannelStore().getSourceSampleRate() != this.targetSampleRate) || (this.getPlayerAudioChannelStore().getChannelCount() != this.targetChannelCount)) {
            com.yunke.live.business.hook.audio.AudioPcmStore v0_2 = this.pcmHandler;
            if (v0_2 != null) {
                android.os.Message v3_2 = v0_2.obtainMessage(this.MSG_PLAYER_AUDIO, this.targetSampleRate, this.targetChannelCount, p4);
                if (v3_2 != null) {
                    v3_2.sendToTarget();
                }
            }
            return;
        } else {
            this.getPlayerAudioChannelStore().putPcm(p4, this.targetSampleRate, this.targetChannelCount);
            return;
        }
    }

    public final void putSubChannelPcm(byte[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pcmData");
        if ((this.getSubChannelAudioPcmStore().getSourceSampleRate() != this.targetSampleRate) || (this.getSubChannelAudioPcmStore().getChannelCount() != this.targetChannelCount)) {
            com.yunke.live.business.hook.audio.AudioPcmStore v0_2 = this.pcmHandler;
            if (v0_2 != null) {
                android.os.Message v3_2 = v0_2.obtainMessage(this.MSG_SUB, this.targetSampleRate, this.targetChannelCount, p4);
                if (v3_2 != null) {
                    v3_2.sendToTarget();
                }
            }
            return;
        } else {
            this.getSubChannelAudioPcmStore().putPcm(p4, this.targetSampleRate, this.targetChannelCount);
            return;
        }
    }

    public final void putVideoChannelPcm(int p5, byte[] p6)
    {
        com.yunke.live.business.hook.audio.AudioPcmStore v3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "pcmData");
        if (p5 == 1) {
            v3 = this.getVideoChannel1AudioPcmStore();
        } else {
            if (p5 == 2) {
                v3 = this.getVideoChannel2AudioPcmStore();
            } else {
                if (p5 == 3) {
                    v3 = this.getVideoChannel3AudioPcmStore();
                } else {
                    android.os.Message v4_5 = timber.log.Timber.a.v("PCMHook");
                    Object[] v6_3 = new StringBuilder();
                    v6_3.append("无效的视频通道ID: ");
                    v6_3.append(p5);
                    Object[] v6_5 = new Object[0];
                    v4_5.r(v6_3.toString(), v6_5);
                    return;
                }
            }
        }
        int v5_1;
        if (p5 == 1) {
            v5_1 = this.MSG_VIDEO_CHANNEL_1;
            if (v3.getSourceSampleRate() == this.targetSampleRate) {
                int v1_1 = this.targetChannelCount;
                if (v3.getChannelCount() == v1_1) {
                    v3.putPcm(p6, this.targetSampleRate, v1_1);
                    return;
                }
            }
            android.os.Handler v0_4 = this.pcmHandler;
            if (v0_4 != null) {
                android.os.Message v4_2 = v0_4.obtainMessage(v5_1, this.targetSampleRate, this.targetChannelCount, p6);
                if (v4_2 != null) {
                    v4_2.sendToTarget();
                }
            }
        } else {
            if (p5 == 2) {
                v5_1 = this.MSG_VIDEO_CHANNEL_2;
            } else {
                if (p5 == 3) {
                    v5_1 = this.MSG_VIDEO_CHANNEL_3;
                }
            }
        }
        return;
    }

    public final void registerHook()
    {
        this.isAudioRecordStart = 0;
        this.isRegisterHookListener = 1;
        this.clearAllPcm();
        String v1_6 = com.yunke.live.business.hook.audio.AudioHookManagerWrapper.Companion.getInstance();
        Boolean v2_0 = this.context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getApplicationContext(...)");
        v1_6.registerHookListener(v2_0, this.mAudioHookListener);
        Boolean v2_1 = new Object[0];
        timber.log.Timber.a.a("registerHook", v2_1);
        this._hookStateFlow.setValue(Boolean.FALSE);
        com.yunke.live.business.i.a.f(0);
        android.os.HandlerThread v0_2 = new android.os.HandlerThread("pcm-handler-thread");
        this.pcmHandlerThread = v0_2;
        v0_2.start();
        this.createPCMHandler();
        this.startHeadsetListener();
        return;
    }

    public final void setBgChannelSampleRate(int p1, int p2, int p3)
    {
        this.getBgChannelAudioPcmStore().init(p1, p2, p3);
        return;
    }

    public final void setBgChannelVolume(float p3)
    {
        this.bgChannelVolume = kotlin.ranges.a.k(p3, 0, 1065353216);
        timber.log.Timber$b v3_3 = timber.log.Timber.a.v("PCMHook");
        String v2_2 = this.bgChannelVolume;
        Object[] v0_2 = new StringBuilder();
        v0_2.append("设置背景音乐音量: ");
        v0_2.append(v2_2);
        Object[] v0_4 = new Object[0];
        v3_3.a(v0_2.toString(), v0_4);
        return;
    }

    public final void setBgEnvironmentChannelSampleRate(int p1, int p2, int p3)
    {
        this.getBgEnvironmentChannelAudioPcmStore().init(p1, p2, p3);
        return;
    }

    public final void setMainChannelSampleRate(int p2, int p3, int p4)
    {
        this.setVideoChannelSampleRate(1, p2, p3, p4);
        return;
    }

    public final void setPickUp(boolean p5, float p6)
    {
        this.isPickUp = p5;
        this.micVolume = p6;
        timber.log.Timber$b v0_0 = timber.log.Timber.a;
        Object[] v1_2 = new StringBuilder();
        v1_2.append("setPickUp = ");
        v1_2.append(p5);
        v1_2.append(", micVolume = ");
        v1_2.append(p6);
        StringBuilder v2_0 = new Object[0];
        v0_0.a(v1_2.toString(), v2_0);
        if (p5 == 0) {
            int v5_1 = this.cleanMicSource;
            if (v5_1 != 0) {
                v5_1.stop();
            }
            this.cleanMicSource = 0;
            return;
        } else {
            int v5_3 = this.cleanMicSource;
            if (v5_3 != 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
                if (v5_3.isRunning()) {
                    return;
                }
            }
            String v6_4;
            int v5_6 = new com.yunke.live.business.hook.audio.CleanMicSource(this.targetSampleRate, this.targetChannelCount);
            String v6_3 = v5_6.start();
            timber.log.Timber$b v0_1 = v0_0.v("CleanMicSource");
            if (v6_3 == null) {
                v6_4 = "FAILED";
            } else {
                v6_4 = "started";
            }
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("pickup on → clean mic ");
            v2_4.append(v6_4);
            Object[] v1_3 = new Object[0];
            v0_1.k(v2_4.toString(), v1_3);
            this.cleanMicSource = v5_6;
            return;
        }
    }

    public final void setPlayerAudioChannelSampleRate(int p2, int p3, int p4)
    {
        this.getPlayerAudioChannelStore().init(p2, p3, p4);
        timber.log.Timber$b v1_3 = timber.log.Timber.a.v("PCMHook");
        StringBuilder v4_3 = new StringBuilder();
        v4_3.append("设置播放器音频通道采样率: ");
        v4_3.append(p2);
        v4_3.append(", 通道数: ");
        v4_3.append(p3);
        Object[] v3_2 = new Object[0];
        v1_3.a(v4_3.toString(), v3_2);
        return;
    }

    public final void setPlayerAudioVolume(float p3)
    {
        this.playerAudioVolume = kotlin.ranges.a.k(p3, 0, 1065353216);
        timber.log.Timber$b v3_3 = timber.log.Timber.a.v("PCMHook");
        String v2_2 = this.playerAudioVolume;
        Object[] v0_2 = new StringBuilder();
        v0_2.append("设置播放器音频音量: ");
        v0_2.append(v2_2);
        Object[] v0_4 = new Object[0];
        v3_3.a(v0_2.toString(), v0_4);
        return;
    }

    public final void setSubChannelSampleRate(int p1, int p2, int p3)
    {
        this.getSubChannelAudioPcmStore().init(p1, p2, p3);
        return;
    }

    public final void setVideoChannelSampleRate(int p4, int p5, int p6, int p7)
    {
        com.yunke.live.business.hook.audio.AudioPcmStore v3_1;
        if (p4 == 1) {
            v3_1 = this.getVideoChannel1AudioPcmStore();
        } else {
            if (p4 == 2) {
                v3_1 = this.getVideoChannel2AudioPcmStore();
            } else {
                if (p4 == 3) {
                    v3_1 = this.getVideoChannel3AudioPcmStore();
                } else {
                    com.yunke.live.business.hook.audio.AudioPcmStore v3_5 = timber.log.Timber.a.v("PCMHook");
                    Object[] v5_3 = new StringBuilder();
                    v5_3.append("无效的视频通道ID: ");
                    v5_3.append(p4);
                    Object[] v5_4 = new Object[0];
                    v3_5.r(v5_3.toString(), v5_4);
                    return;
                }
            }
        }
        v3_1.init(p5, p6, p7);
        com.yunke.live.business.hook.audio.AudioPcmStore v3_3 = timber.log.Timber.a.v("PCMHook");
        StringBuilder v7_2 = new StringBuilder();
        v7_2.append("设置视频通道 ");
        v7_2.append(p4);
        v7_2.append(" 采样率: ");
        v7_2.append(p5);
        v7_2.append(", 通道数: ");
        v7_2.append(p6);
        Object[] v5_1 = new Object[0];
        v3_3.a(v7_2.toString(), v5_1);
        return;
    }

    public final void setVideoChannelVolume(int p4, float p5)
    {
        Object[] v5_2 = kotlin.ranges.a.k(p5, 0, 1065353216);
        if (p4 == 1) {
            this.videoChannel1Volume = v5_2;
            timber.log.Timber$b v3_1 = timber.log.Timber.a.v("PCMHook");
            String v4_2 = new StringBuilder();
            v4_2.append("设置视频通道1音量: ");
            v4_2.append(v5_2);
            Object[] v5_1 = new Object[0];
            v3_1.a(v4_2.toString(), v5_1);
            return;
        } else {
            if (p4 == 2) {
                this.videoChannel2Volume = v5_2;
                timber.log.Timber$b v3_3 = timber.log.Timber.a.v("PCMHook");
                String v4_5 = new StringBuilder();
                v4_5.append("设置视频通道2音量: ");
                v4_5.append(v5_2);
                Object[] v5_3 = new Object[0];
                v3_3.a(v4_5.toString(), v5_3);
                return;
            } else {
                if (p4 == 3) {
                    this.videoChannel3Volume = v5_2;
                    timber.log.Timber$b v3_5 = timber.log.Timber.a.v("PCMHook");
                    String v4_8 = new StringBuilder();
                    v4_8.append("设置视频通道3音量: ");
                    v4_8.append(v5_2);
                    Object[] v5_4 = new Object[0];
                    v3_5.a(v4_8.toString(), v5_4);
                    return;
                } else {
                    timber.log.Timber$b v3_7 = timber.log.Timber.a.v("PCMHook");
                    Object[] v5_6 = new StringBuilder();
                    v5_6.append("无效的视频通道ID: ");
                    v5_6.append(p4);
                    Object[] v5_7 = new Object[0];
                    v3_7.r(v5_6.toString(), v5_7);
                    return;
                }
            }
        }
    }

    public final void unRegisterHook()
    {
        this.isAudioRecordStart = 0;
        this.isRegisterHookListener = 0;
        this.cancelHeadsetListenerJob();
        this.stopMixedWavRecorder();
        this.clearAllPcm();
        android.os.Handler v1_4 = com.yunke.live.business.hook.audio.AudioHookManagerWrapper.Companion.getInstance();
        Boolean v2_0 = this.context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getApplicationContext(...)");
        v1_4.unRegisterHookListener(v2_0);
        this._hookStateFlow.setValue(Boolean.FALSE);
        com.yunke.live.business.i.a.f(0);
        int v0_1 = this.pcmHandlerThread;
        if (v0_1 != 0) {
            v0_1.quit();
        }
        this.pcmHandlerThread = 0;
        android.os.Handler v1_2 = this.pcmHandler;
        if (v1_2 != null) {
            v1_2.removeCallbacksAndMessages(0);
        }
        this.pcmHandler = 0;
        return;
    }
}
