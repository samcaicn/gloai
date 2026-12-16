package android.media;

import android.os.SystemProperties;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AudioSystemExtImpl implements IAudioSystemExt {
    private static final String OPLUS_FEATURE_STEPLESS_VOLUME_PROP = "ro.oplus.audio.support.stepless_volume";
    private static final int STEPLESS_VOLUME_INDEX_MAX_LOWER_BOUND = 100;
    private static final int STEPLESS_VOLUME_SCALE_FACTOR = 10;
    public static AudioSystemExtImpl sInstance;

    public void getDefaultVolume(int streamType) {
        int defaultCallVolume;
        if (streamType == 3) {
            int defaultMusicVolume = SystemProperties.getInt("ro.config.media_vol_default", -1);
            if (defaultMusicVolume != -1) {
                AudioSystem.DEFAULT_STREAM_VOLUME[3] = defaultMusicVolume;
            }
            if (SystemProperties.getBoolean(OPLUS_FEATURE_STEPLESS_VOLUME_PROP, false) && AudioSystem.DEFAULT_STREAM_VOLUME[3] < 100) {
                int[] iArr = AudioSystem.DEFAULT_STREAM_VOLUME;
                iArr[3] = iArr[3] * 10;
                return;
            }
            return;
        }
        if (streamType == 0 && (defaultCallVolume = SystemProperties.getInt("ro.config.vc_call_vol_default", -1)) != -1) {
            AudioSystem.DEFAULT_STREAM_VOLUME[0] = defaultCallVolume;
        }
    }

    public static AudioSystemExtImpl getInstance(Object obj) {
        AudioSystemExtImpl audioSystemExtImpl;
        synchronized (AudioSystemExtImpl.class) {
            if (sInstance == null) {
                sInstance = new AudioSystemExtImpl();
            }
            audioSystemExtImpl = sInstance;
        }
        return audioSystemExtImpl;
    }
}
