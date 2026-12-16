package com.tencent.liteav.videoproducer.preprocessor;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.beauty.b.l;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import java.util.HashMap;
import java.util.Map;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class BeautyProcessor extends com.tencent.liteav.videobase.a.h {
    private static final String TAG = "TXCBeautyManager";
    private a mBeautyManagerStatusListener;
    private final boolean mIsEnterPriseProEnabled;

    @NonNull
    private final IVideoReporter mReporter;
    private com.tencent.liteav.videobase.a.b mCurrentBeautyFilter = null;
    private int mBeautyStyle = -1;
    private float mBeautyLevel = 0.0f;
    private float mWhitenessLevel = 0.0f;
    private float mRuddyLevel = 0.0f;
    private float mSharpnessLevel = 0.4f;
    private boolean mIsPerformanceMode = true;
    private float mUserSetSharpnessLevel = 0.0f;
    private final Map<String, String> mBeautyStats = new HashMap();
    private final SparseArray<com.tencent.liteav.videobase.a.b> mBeautyFilters = new SparseArray<>();
    private final com.tencent.liteav.beauty.b.l mMotionFilter = new com.tencent.liteav.beauty.b.l() { // from class: com.tencent.liteav.a.a.1
        @Override // com.tencent.liteav.videobase.a.b
        public final boolean canBeSkipped() {
            return true;
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface a {
        void onBeautyStatsChanged(String str);
    }

    public BeautyProcessor(@NonNull Context context, boolean z, @NonNull IVideoReporter iVideoReporter) {
        this.mReporter = iVideoReporter;
        this.mIsEnterPriseProEnabled = z;
    }

    private float getSharpnessLevel() {
        float f = this.mUserSetSharpnessLevel;
        if (f != 0.0f) {
            return f;
        }
        if (!this.mIsPerformanceMode) {
            com.tencent.liteav.base.util.n nVar = this.mOutputSize;
            if (Math.min(nVar.a, nVar.b) >= 540) {
                return 0.4f;
            }
        }
        return 0.0f;
    }

    public static /* synthetic */ void lambda$setBeautyLevel$1(BeautyProcessor beautyProcessor, float f) {
        beautyProcessor.updateBeautyInternal(beautyProcessor.mBeautyStyle, f, beautyProcessor.mWhitenessLevel, beautyProcessor.mRuddyLevel, beautyProcessor.mSharpnessLevel);
        if (f > 0.0f) {
            com.tencent.liteav.beauty.a.b(beautyProcessor.mReporter);
        }
        beautyProcessor.updateStatsInternal("beautyLevel", f);
    }

    public static /* synthetic */ void lambda$setPerformanceMode$6(BeautyProcessor beautyProcessor, boolean z) {
        beautyProcessor.mIsPerformanceMode = z;
        beautyProcessor.updateSharpenLevelInternal();
    }

    public static /* synthetic */ void lambda$setRuddyLevel$4(BeautyProcessor beautyProcessor, float f) {
        beautyProcessor.updateBeautyInternal(beautyProcessor.mBeautyStyle, beautyProcessor.mBeautyLevel, beautyProcessor.mWhitenessLevel, f, beautyProcessor.mSharpnessLevel);
        if (f > 0.0f) {
            com.tencent.liteav.beauty.a.e(beautyProcessor.mReporter);
        }
        beautyProcessor.updateStatsInternal("ruddyLevel", f);
    }

    public static /* synthetic */ void lambda$setSharpenLevel$3(BeautyProcessor beautyProcessor, float f) {
        beautyProcessor.mUserSetSharpnessLevel = com.tencent.liteav.base.util.g.a(f, 0.0f, 0.9f);
        LiteavLog.d(TAG, "mUserSetSharpnessLevel: " + beautyProcessor.mUserSetSharpnessLevel);
        beautyProcessor.updateSharpenLevelInternal();
    }

    public static /* synthetic */ void lambda$setWhitenessLevel$2(BeautyProcessor beautyProcessor, float f) {
        beautyProcessor.updateBeautyInternal(beautyProcessor.mBeautyStyle, beautyProcessor.mBeautyLevel, f, beautyProcessor.mRuddyLevel, beautyProcessor.mSharpnessLevel);
        if (f > 0.0f) {
            com.tencent.liteav.beauty.a.c(beautyProcessor.mReporter);
        }
        beautyProcessor.updateStatsInternal("whiteLevel", f);
    }

    private void setScalableCosmeticTypeLevel(l.a aVar, int i) {
        LiteavLog.d(TAG, "setScalableCosmeticTypeLevel %s %d", aVar, Integer.valueOf(i));
        if (!this.mIsEnterPriseProEnabled) {
            LiteavLog.i(TAG, "need support EnterPrise above!!!");
        } else if (i > 0) {
            com.tencent.liteav.beauty.a.a(this.mReporter, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBeautyInternal(int i, float f, float f2, float f3, float f4) {
        com.tencent.liteav.base.util.n nVar = this.mOutputSize;
        if (nVar.a == -1 || nVar.b == -1) {
            return;
        }
        if (this.mBeautyStyle != i) {
            updateStatsOnDraw("beautyStyle", i);
        }
        com.tencent.liteav.videobase.a.b bVar = this.mBeautyFilters.get(i);
        if (bVar == null) {
            if (i == 0) {
                bVar = new com.tencent.liteav.beauty.b.b.a();
            } else if (i == 1) {
                bVar = new com.tencent.liteav.beauty.b.c.a();
            } else if (i != 2) {
                bVar = new com.tencent.liteav.beauty.b.a();
            } else {
                bVar = new com.tencent.liteav.beauty.b.a.a();
            }
            bVar.initialize(this.mTexturePool);
            com.tencent.liteav.base.util.n nVar2 = this.mOutputSize;
            bVar.onOutputSizeChanged(nVar2.a, nVar2.b);
            this.mBeautyFilters.put(i, bVar);
        }
        com.tencent.liteav.beauty.b.b bVar2 = (com.tencent.liteav.beauty.b.b) bVar;
        bVar2.a(f);
        bVar2.c(f3);
        bVar2.b(f2);
        bVar2.d(f4);
        if (this.mBeautyStyle == i && com.tencent.liteav.videobase.utils.f.a(this.mBeautyLevel, f) && com.tencent.liteav.videobase.utils.f.a(this.mWhitenessLevel, f2) && com.tencent.liteav.videobase.utils.f.a(this.mRuddyLevel, f3) && com.tencent.liteav.videobase.utils.f.a(this.mSharpnessLevel, f4)) {
            return;
        }
        this.mBeautyStyle = i;
        this.mBeautyLevel = f;
        this.mWhitenessLevel = f2;
        this.mRuddyLevel = f3;
        this.mSharpnessLevel = f4;
        removeAllFilterAndInterceptor();
        this.mCurrentBeautyFilter = null;
        if (!(isLessOrEqualZero(this.mBeautyLevel) && isLessOrEqualZero(this.mRuddyLevel) && isLessOrEqualZero(this.mWhitenessLevel))) {
            addFilter(bVar);
            this.mCurrentBeautyFilter = bVar;
        }
        addFilter(this.mMotionFilter);
    }

    private void updateSharpenLevelInternal() {
        float sharpnessLevel = getSharpnessLevel();
        LiteavLog.d(TAG, "sharpnessLevel: ".concat(String.valueOf(sharpnessLevel)));
        updateBeautyInternal(this.mBeautyStyle, this.mBeautyLevel, this.mWhitenessLevel, this.mRuddyLevel, sharpnessLevel);
        if (sharpnessLevel > 0.0f) {
            com.tencent.liteav.beauty.a.d(this.mReporter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStatsInternal(String str, float f) {
        this.mBeautyStats.put(str, String.valueOf(f));
        if (this.mBeautyManagerStatusListener == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.mBeautyStats.entrySet()) {
            sb.append(entry.getKey());
            sb.append(":");
            sb.append(entry.getValue());
            sb.append(" ");
        }
        this.mBeautyManagerStatusListener.onBeautyStatsChanged("{" + ((Object) sb) + "}");
    }

    @Override // com.tencent.liteav.videobase.a.b
    public boolean canBeSkipped() {
        return canBeSkipped(this.mCurrentBeautyFilter) && this.mMotionFilter.canBeSkipped();
    }

    @Override // com.tencent.liteav.videobase.a.h, com.tencent.liteav.videobase.a.b
    public void onInit(com.tencent.liteav.videobase.frame.e eVar) {
        super.onInit(eVar);
        this.mMotionFilter.initialize(eVar);
        int i = this.mBeautyStyle;
        updateBeautyInternal(i == -1 ? 0 : i, this.mBeautyLevel, this.mWhitenessLevel, this.mRuddyLevel, this.mSharpnessLevel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.liteav.videobase.a.h, com.tencent.liteav.videobase.a.b
    public void onOutputSizeChanged(int i, int i2) {
        super.onOutputSizeChanged(i, i2);
        this.mMotionFilter.onOutputSizeChanged(i, i2);
        float sharpnessLevel = getSharpnessLevel();
        for (int i3 = 0; i3 < this.mBeautyFilters.size(); i3++) {
            com.tencent.liteav.videobase.a.b valueAt = this.mBeautyFilters.valueAt(i3);
            valueAt.onOutputSizeChanged(i, i2);
            if (valueAt instanceof com.tencent.liteav.beauty.b.b) {
                ((com.tencent.liteav.beauty.b.b) valueAt).d(sharpnessLevel);
            }
        }
        int i4 = this.mBeautyStyle;
        updateBeautyInternal(i4 == -1 ? 0 : i4, this.mBeautyLevel, this.mWhitenessLevel, this.mRuddyLevel, sharpnessLevel);
    }

    @Override // com.tencent.liteav.videobase.a.h, com.tencent.liteav.videobase.a.b
    public void onUninit() {
        super.onUninit();
        this.mMotionFilter.uninitialize();
        for (int i = 0; i < this.mBeautyFilters.size(); i++) {
            this.mBeautyFilters.valueAt(i).uninitialize();
        }
    }

    public void setAIDetectListener(com.tencent.liteav.videobase.base.a aVar) {
    }

    @CalledByNative
    public void setBeautyLevel(float f) {
        float a2 = com.tencent.liteav.base.util.g.a(f, 0.0f, 0.9f);
        LiteavLog.d(TAG, "setBeautyLevel beautyLevel:".concat(String.valueOf(f)));
        runOnDraw(b.a(this, a2));
    }

    public void setBeautyManagerStatusListener(a aVar) {
        this.mBeautyManagerStatusListener = aVar;
    }

    @CalledByNative
    public void setBeautyStyle(int i) {
        LiteavLog.d(TAG, "setBeautyStyle beautyStyle:".concat(String.valueOf(i)));
        runOnDraw(com.tencent.liteav.videoproducer.preprocessor.a.a(this, i));
    }

    @CalledByNative
    public void setChinLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.CHIN_SCALE, i);
        updateStatsOnDraw("chinLevel", i);
    }

    @CalledByNative
    public void setEyeAngleLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.EYE_ANGLE, i);
        updateStatsOnDraw("eyeAngleLevel", i);
    }

    @CalledByNative
    public void setEyeDistanceLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.EYE_DISTANCE, i);
        updateStatsOnDraw("eyeDistanceLevel", i);
    }

    @CalledByNative
    public void setEyeLightenLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.EYE_LIGHTEN, i);
        updateStatsOnDraw("eyeLightenLevel", i);
    }

    @CalledByNative
    public void setEyeScaleLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.EYE_SCALE, i);
        updateStatsOnDraw("eyeBigScale", i);
    }

    @CalledByNative
    public void setFaceBeautyLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.BASIC3, i);
        updateStatsOnDraw("faceBeautyLevel", i);
    }

    @CalledByNative
    public void setFaceNarrowLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.FACE_NARROW, i);
        updateStatsOnDraw("faceNarrowLevel", i);
    }

    @CalledByNative
    public void setFaceShortLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.FACE_SHORT, i);
        updateStatsOnDraw("faceShortLevel", i);
    }

    @CalledByNative
    public void setFaceSlimLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.FACE_SLIM, i);
        updateStatsOnDraw("faceSlimLevel", i);
    }

    @CalledByNative
    public void setFaceVLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.FACE_V_SHAPE, i);
        updateStatsOnDraw("faceVLevel", i);
    }

    @CalledByNative
    public void setForeheadLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.FOREHEAD, i);
        updateStatsOnDraw("foreheadLevel", i);
    }

    public void setHomeOrientation(int i) {
    }

    @CalledByNative
    public void setLipsThicknessLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.LIPS_THICKNESS, i);
        updateStatsOnDraw("lipsThicknessLevel", i);
    }

    @CalledByNative
    public void setMotionMute(boolean z) {
        LiteavLog.d(TAG, "setMotionMute motionMute:".concat(String.valueOf(z)));
    }

    @CalledByNative
    public void setMotionTmpl(String str) {
        LiteavLog.d(TAG, "setMotionTmpl tmplPath:".concat(String.valueOf(str)));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.tencent.liteav.beauty.a.g(this.mReporter);
    }

    @CalledByNative
    public void setMouthShapeLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.MOUTH_SHAPE, i);
        updateStatsOnDraw("mouthShapeLevel", i);
    }

    @CalledByNative
    public void setNosePositionLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.NOSE_POSITION, i);
        updateStatsOnDraw("nosePositionLevel", i);
    }

    @CalledByNative
    public void setNoseSlimLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.NOSE_SLIM, i);
        updateStatsOnDraw("noseSlimLevel", i);
    }

    @CalledByNative
    public void setNoseWingLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.NOSE_WING, i);
        updateStatsOnDraw("noseWingLevel", i);
    }

    public void setPerformanceMode(boolean z) {
        LiteavLog.d(TAG, "setPerformanceMode: ".concat(String.valueOf(z)));
        runOnDraw(g.a(this, z));
    }

    @CalledByNative
    public void setPounchRemoveLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.REMOVE_POUNCH, i);
        updateStatsOnDraw("pounchRemoveLevel", i);
    }

    @CalledByNative
    public void setRuddyLevel(float f) {
        float a2 = com.tencent.liteav.base.util.g.a(f, 0.0f, 0.9f);
        LiteavLog.d(TAG, "setRuddyLevel ruddyLevel:".concat(String.valueOf(f)));
        runOnDraw(e.a(this, a2));
    }

    @CalledByNative
    public void setSharpenLevel(float f) {
        runOnDraw(d.a(this, f));
    }

    @CalledByNative
    public void setSmileLinesRemoveLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.REMOVE_SMILE_LINES, i);
        updateStatsOnDraw("smileLinesRemoveLevel", i);
    }

    @CalledByNative
    public void setToothWhitenLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.TOOTH_WHITEN, i);
        updateStatsOnDraw("toothWhitenLevel", i);
    }

    @CalledByNative
    public void setWhitenessLevel(float f) {
        float a2 = com.tencent.liteav.base.util.g.a(f, 0.0f, 0.9f);
        LiteavLog.d(TAG, "setWhitenessLevel whitenessLevel:".concat(String.valueOf(f)));
        runOnDraw(c.a(this, a2));
    }

    @CalledByNative
    public void setWrinkleRemoveLevel(int i) {
        setScalableCosmeticTypeLevel(l.a.REMOVE_WRINKLES, i);
        updateStatsOnDraw("wrinkleRemoveLevel", i);
    }

    public void updateStatsOnDraw(String str, int i) {
        runOnDraw(f.a(this, str, i));
    }

    private boolean canBeSkipped(com.tencent.liteav.videobase.a.b bVar) {
        if (bVar == null) {
            return true;
        }
        return bVar.canBeSkipped();
    }
}
