package com.tencent.liteav.videoproducer2.preprocessor;

import android.graphics.Bitmap;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoproducer.preprocessor.BeautyProcessor;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class VideoEffectManager {
    private final BeautyProcessor mBeautyProcessor;
    private float mLookupMixLevel = 0.5f;
    private final a mPreprocessor;

    @CalledByNative
    public VideoEffectManager(VideoPreprocessor2Proxy videoPreprocessor2Proxy) {
        a preprocessor = videoPreprocessor2Proxy.getPreprocessor();
        this.mPreprocessor = preprocessor;
        this.mBeautyProcessor = preprocessor.a.c;
    }

    @CalledByNative
    public void setBeautyLevel(float f) {
        this.mBeautyProcessor.setBeautyLevel(f);
    }

    @CalledByNative
    public void setBeautyStyle(int i) {
        this.mBeautyProcessor.setBeautyStyle(i);
    }

    @CalledByNative
    public void setFilter(Bitmap bitmap) {
        a aVar = this.mPreprocessor;
        aVar.a.a(1.0f, bitmap, this.mLookupMixLevel, null, 0.0f);
    }

    @CalledByNative
    public void setFilterStrength(float f) {
        a aVar = this.mPreprocessor;
        LiteavLog.i("VideoPreprocessor2", "setFilterMixLevel: ".concat(String.valueOf(f)));
        aVar.d = f;
        aVar.a.a(f);
    }

    @CalledByNative
    public void setGreenScreenFile(String str) {
        a aVar = this.mPreprocessor;
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 18) {
            LiteavLog.i("VideoPreprocessor2", "setGreenScreenFile: path=" + str + ", isLoop=false");
            aVar.a.a(str, false);
        }
    }

    @CalledByNative
    public void setRuddyLevel(float f) {
        this.mBeautyProcessor.setRuddyLevel(f);
    }

    @CalledByNative
    public void setSharpenLevel(float f) {
        this.mBeautyProcessor.setSharpenLevel(f);
    }

    @CalledByNative
    public void setWatermark(Bitmap bitmap, float f, float f2, float f3) {
        this.mPreprocessor.a.a(bitmap, f, f2, f3);
    }

    @CalledByNative
    public void setWhitenessLevel(float f) {
        this.mBeautyProcessor.setWhitenessLevel(f);
    }
}
