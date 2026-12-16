package com.tencent.liteav.audio;

import android.text.TextUtils;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@JNINamespace("liteav::manager")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class TXAudioEffectManagerImpl implements TXAudioEffectManager {
    private static final int EFFECT_PLAYER_ID_TYPE = 2;
    private static final String TAG = "TXAudioEffectManagerImpl";
    private List<Integer> mEffectIdList = new ArrayList();
    private long mNativeAudioEffectMgr;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class AudioBgmParams {
        private TXAudioEffectManager.AudioMusicParam mParams;

        public AudioBgmParams(TXAudioEffectManager.AudioMusicParam audioMusicParam) {
            this.mParams = audioMusicParam;
        }

        @CalledByNative("AudioBgmParams")
        public long getEndTimeMS() {
            return this.mParams.endTimeMS;
        }

        @CalledByNative("AudioBgmParams")
        public int getLoopCount() {
            return this.mParams.loopCount;
        }

        @CalledByNative("AudioBgmParams")
        public String getPath() {
            return this.mParams.path;
        }

        @CalledByNative("AudioBgmParams")
        public long getStartTimeMS() {
            return this.mParams.startTimeMS;
        }

        @CalledByNative("AudioBgmParams")
        public boolean isPublish() {
            return this.mParams.publish;
        }

        @CalledByNative("AudioBgmParams")
        public boolean isShortFile() {
            return this.mParams.isShortFile;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class MusicPlayObserver {
        private TXAudioEffectManager.TXMusicPlayObserver mListener;

        public MusicPlayObserver(TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver) {
            this.mListener = tXMusicPlayObserver;
        }

        @CalledByNative("MusicPlayObserver")
        public void onComplete(long j, int i) {
            TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver = this.mListener;
            if (tXMusicPlayObserver != null) {
                tXMusicPlayObserver.onComplete((int) j, i);
            }
        }

        @CalledByNative("MusicPlayObserver")
        public void onPlayProgress(long j, long j2, long j3) {
            TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver = this.mListener;
            if (tXMusicPlayObserver != null) {
                tXMusicPlayObserver.onPlayProgress((int) j, j2, j3);
            }
        }

        @CalledByNative("MusicPlayObserver")
        public void onStart(long j, int i) {
            TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver = this.mListener;
            if (tXMusicPlayObserver != null) {
                tXMusicPlayObserver.onStart((int) j, i);
            }
        }
    }

    public TXAudioEffectManagerImpl(long j) {
        this.mNativeAudioEffectMgr = 0L;
        this.mNativeAudioEffectMgr = j;
    }

    private static long convertToEffectId(int i) {
        return i | 8589934592L;
    }

    private static native void nativeDestroy(long j);

    private static native void nativeEnableAudioEarMonitoring(long j, boolean z);

    private static native long nativeGetMusicCurrentPosInMS(long j, long j2);

    private static native long nativeGetMusicDurationInMS(long j, String str);

    private static native void nativePausePlayMusic(long j, long j2);

    private static native void nativeResumePlayMusic(long j, long j2);

    private static native void nativeSeekMusicToPosInMS(long j, long j2, long j3);

    private static native void nativeSetAllMusicVolume(long j, int i);

    private static native void nativeSetAudioEarMonitoringVolume(long j, int i);

    private static native void nativeSetMusicObserver(long j, long j2, MusicPlayObserver musicPlayObserver);

    private static native void nativeSetMusicPitch(long j, long j2, float f);

    private static native void nativeSetMusicPlayoutVolume(long j, long j2, int i);

    private static native void nativeSetMusicPublishVolume(long j, long j2, int i);

    private static native void nativeSetMusicSpeedRate(long j, long j2, float f);

    private static native void nativeSetVoiceCaptureVolume(long j, int i);

    private static native void nativeSetVoiceChangerType(long j, int i);

    private static native void nativeSetVoicePitch(long j, double d);

    private static native void nativeSetVoiceReverbType(long j, int i);

    private static native void nativeStartPlayMusic(long j, long j2, AudioBgmParams audioBgmParams);

    private static native void nativeStopPlayMusic(long j, long j2);

    public static TXAudioEffectManager.TXVoiceChangerType voiceChangerTypeFromInt(int i) {
        if (i == 0) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_0;
        }
        if (i == 1) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_1;
        }
        if (i == 2) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_2;
        }
        if (i == 3) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_3;
        }
        if (i == 4) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_4;
        }
        if (i == 5) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_5;
        }
        if (i == 6) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_6;
        }
        if (i == 7) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_7;
        }
        if (i == 8) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_8;
        }
        if (i == 9) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_9;
        }
        if (i == 10) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_10;
        }
        if (i == 11) {
            return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_11;
        }
        return TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_0;
    }

    public static TXAudioEffectManager.TXVoiceReverbType voiceReverbTypeFromInt(int i) {
        if (i == 0) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_0;
        }
        if (i == 1) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_1;
        }
        if (i == 2) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_2;
        }
        if (i == 3) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_3;
        }
        if (i == 4) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_4;
        }
        if (i == 5) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_5;
        }
        if (i == 6) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_6;
        }
        if (i == 7) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_7;
        }
        if (i == 8) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_8;
        }
        if (i == 9) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_9;
        }
        if (i == 10) {
            return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_10;
        }
        return TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_0;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void enableVoiceEarMonitor(boolean z) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeEnableAudioEarMonitoring(j, z);
        }
    }

    public void finalize() {
        super.finalize();
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeDestroy(j);
            this.mNativeAudioEffectMgr = 0L;
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public long getMusicCurrentPosInMS(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            return nativeGetMusicCurrentPosInMS(j, i);
        }
        return 0L;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public long getMusicDurationInMS(String str) {
        if (TextUtils.isEmpty(str)) {
            LiteavLog.e(TAG, "getMusicDurationInMS invalid params");
            return 0L;
        }
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            return nativeGetMusicDurationInMS(j, str);
        }
        return 0L;
    }

    public void pauseAudioEffect(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativePausePlayMusic(j, convertToEffectId(i));
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void pausePlayMusic(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativePausePlayMusic(j, i);
        }
    }

    public void playAudioEffect(TXAudioEffectManager.AudioMusicParam audioMusicParam) {
        if (audioMusicParam != null && !TextUtils.isEmpty(audioMusicParam.path)) {
            long j = this.mNativeAudioEffectMgr;
            if (j != 0) {
                nativeStartPlayMusic(j, convertToEffectId(audioMusicParam.id), new AudioBgmParams(audioMusicParam));
                synchronized (this) {
                    this.mEffectIdList.add(Integer.valueOf(audioMusicParam.id));
                }
                return;
            }
            return;
        }
        LiteavLog.e(TAG, "startPlayMusic invalid params");
    }

    public void resumeAudioEffect(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeResumePlayMusic(j, convertToEffectId(i));
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void resumePlayMusic(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeResumePlayMusic(j, i);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void seekMusicToPosInMS(int i, int i2) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSeekMusicToPosInMS(j, i, i2);
        }
    }

    public void setAllAudioEffectsVolume(int i) {
        if (this.mNativeAudioEffectMgr != 0) {
            synchronized (this) {
                Iterator<Integer> it = this.mEffectIdList.iterator();
                while (it.hasNext()) {
                    setAudioEffectVolume(it.next().intValue(), i);
                }
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setAllMusicVolume(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetAllMusicVolume(j, i);
        }
    }

    public void setAudioEffectVolume(int i, int i2) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicPlayoutVolume(j, convertToEffectId(i), i2);
            nativeSetMusicPublishVolume(this.mNativeAudioEffectMgr, convertToEffectId(i), i2);
        }
    }

    public void setEffectObserver(int i, TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            if (tXMusicPlayObserver != null) {
                nativeSetMusicObserver(j, convertToEffectId(i), new MusicPlayObserver(tXMusicPlayObserver));
            } else {
                nativeSetMusicObserver(j, convertToEffectId(i), null);
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicObserver(int i, TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            if (tXMusicPlayObserver != null) {
                nativeSetMusicObserver(j, i, new MusicPlayObserver(tXMusicPlayObserver));
            } else {
                nativeSetMusicObserver(j, i, null);
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicPitch(int i, float f) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicPitch(j, i, f);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicPlayoutVolume(int i, int i2) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicPlayoutVolume(j, i, i2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicPublishVolume(int i, int i2) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicPublishVolume(j, i, i2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicSpeedRate(int i, float f) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicSpeedRate(j, i, f);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceCaptureVolume(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetVoiceCaptureVolume(j, i);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceChangerType(TXAudioEffectManager.TXVoiceChangerType tXVoiceChangerType) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetVoiceChangerType(j, tXVoiceChangerType.getNativeValue());
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceEarMonitorVolume(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetAudioEarMonitoringVolume(j, i);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoicePitch(double d) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetVoicePitch(j, d);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceReverbType(TXAudioEffectManager.TXVoiceReverbType tXVoiceReverbType) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetVoiceReverbType(j, tXVoiceReverbType.getNativeValue());
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public boolean startPlayMusic(TXAudioEffectManager.AudioMusicParam audioMusicParam) {
        if (audioMusicParam != null && !TextUtils.isEmpty(audioMusicParam.path)) {
            long j = this.mNativeAudioEffectMgr;
            if (j == 0) {
                return true;
            }
            nativeStartPlayMusic(j, audioMusicParam.id, new AudioBgmParams(audioMusicParam));
            return true;
        }
        LiteavLog.e(TAG, "startPlayMusic invalid params");
        return false;
    }

    public void stopAllAudioEffects() {
        if (this.mNativeAudioEffectMgr != 0) {
            synchronized (this) {
                for (Integer num : this.mEffectIdList) {
                    nativeSetMusicObserver(this.mNativeAudioEffectMgr, convertToEffectId(num.intValue()), null);
                    nativeStopPlayMusic(this.mNativeAudioEffectMgr, convertToEffectId(num.intValue()));
                }
                this.mEffectIdList.clear();
            }
        }
    }

    public void stopAudioEffect(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicObserver(j, convertToEffectId(i), null);
            nativeStopPlayMusic(this.mNativeAudioEffectMgr, convertToEffectId(i));
            synchronized (this) {
                int indexOf = this.mEffectIdList.indexOf(Integer.valueOf(i));
                if (indexOf >= 0) {
                    this.mEffectIdList.remove(indexOf);
                }
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void stopPlayMusic(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeStopPlayMusic(j, i);
        }
    }
}
