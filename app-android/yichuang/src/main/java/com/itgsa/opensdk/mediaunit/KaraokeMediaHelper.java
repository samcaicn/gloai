package com.itgsa.opensdk.mediaunit;

import android.content.Context;
import android.os.SystemProperties;
import com.oplus.content.OplusFeatureConfigManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class KaraokeMediaHelper {
    private static final String EXPORT_ONEPLUS = "export_OnePlus";
    private static final String PROP_STOCK_TYPE = "ro.oplus.image.my_stock.type";
    private static final int SDK_VERSION = 10000;
    private static final String TAG = KaraokeMediaHelper.class.getSimpleName();
    private static final int UNSUPPORT = -1;
    private MediaInterface mediaInterface;

    public KaraokeMediaHelper(Context context) {
        this.mediaInterface = new MediaUnitClientImpl(context);
    }

    public int getVersion() {
        return 10000;
    }

    public boolean isDeviceSupportKaraoke() {
        String stockType = SystemProperties.get(PROP_STOCK_TYPE);
        if (stockType.equals(EXPORT_ONEPLUS)) {
            return false;
        }
        boolean isKaraokeSupport = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.audio.karaoke_v2.support");
        return isKaraokeSupport;
    }

    public String getKaraokeSupportParameters() {
        return "{ \"audioTrackParam\":[\n                      {\"streamType\":\"3\",\n                       \"sampleRate\":\"48000\",\n                       \"format\":\"2\",\n                       \"flag\":\"8\"\n                      }],\n         \"audioRecordParam\":[\n                      {\"streamType\":\"default\",\n                       \"sampleRate\":\"48000\",\n                       \"format\":\"2\",\n                       \"flag\":\"8\",\n                       \"source\":\"1\"}],\n         \"isSupportExtSpeakerParam\":false,\n         \"isAppSupportKaraoke\":false,\n         \"setExtSpeakerParam\":false,\n         \"getExtSpeakerParam\":false,\n         \"getMicVolParam\":false,\n         \"getPlayFeedbackParam\":false,\n         \"getListenRecordSame\":false,\n         \"getExtEqualizerType\":false,\n         \"getExtMixerSoundType\":false     }";
    }

    public void openKTVDevice() {
        if (this.mediaInterface == null) {
            return;
        }
        this.mediaInterface.openKTVDevice();
    }

    public void closeKTVDevice() {
        if (this.mediaInterface == null) {
            return;
        }
        this.mediaInterface.closeKTVDevice();
    }

    public boolean isAppSupportKaraoke(String appName) {
        return true;
    }

    public void setListenRecordSame(int param) {
        if (this.mediaInterface == null) {
            return;
        }
        this.mediaInterface.setListenRecordSame(param);
    }

    public void setMixerSoundType(int param) {
        if (this.mediaInterface == null) {
            return;
        }
        this.mediaInterface.setMixerSoundType(param);
    }

    public void setPlayFeedbackParam(int param) {
        if (this.mediaInterface == null) {
            return;
        }
        this.mediaInterface.setPlayFeedbackParam(param);
    }

    public void setMicVolParam(int param) {
        if (this.mediaInterface == null) {
            return;
        }
        this.mediaInterface.setMicVolParam(param);
    }

    public void setExtSpeakerParam(int param) {
        throw new UnsupportedOperationException("method not support!");
    }

    public int getExtSpeakerParam() {
        throw new UnsupportedOperationException("method not support!");
    }

    public int getPlayFeedbackParam() {
        throw new UnsupportedOperationException("method not support!");
    }

    public int getMicVolParam() {
        throw new UnsupportedOperationException("method not support!");
    }

    public int getListenRecordSame() {
        throw new UnsupportedOperationException("method not support!");
    }

    public void setToneMode(int toneValue) {
        if (this.mediaInterface == null) {
            return;
        }
        this.mediaInterface.setToneMode(toneValue);
    }

    public void setEqualizerType(int equalizerType) {
        if (this.mediaInterface == null) {
            return;
        }
        this.mediaInterface.setEqualizerType(equalizerType);
    }
}
