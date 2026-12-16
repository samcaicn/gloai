package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.value.LottieValueCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CompositionLayer extends BaseLayer {
    private Boolean hasMasks;
    private Boolean hasMatte;
    private final List<BaseLayer> layers;
    private final RectF newClipRect;
    private final RectF rect;
    private BaseKeyframeAnimation<Float, Float> timeRemapping;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositionLayer(LottieDrawable lottieDrawable, Layer layer, List<Layer> list, LottieComposition lottieComposition) {
        super(lottieDrawable, layer);
        int i;
        BaseLayer baseLayer;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.layers = new ArrayList();
        this.rect = new RectF();
        this.newClipRect = new RectF();
        AnimatableFloatValue timeRemapping = layer.getTimeRemapping();
        if (timeRemapping != null) {
            BaseKeyframeAnimation<Float, Float> createAnimation = timeRemapping.createAnimation();
            this.timeRemapping = createAnimation;
            addAnimation(createAnimation);
            this.timeRemapping.addUpdateListener(this);
        } else {
            this.timeRemapping = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(lottieComposition.getLayers().size());
        int size = list2.size() - 1;
        BaseLayer baseLayer2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = (Layer) ZeusTransformUtils.preCheckCast(list2.get(size), Layer.class, "com.byted.broadcast.lite");
            BaseLayer forModel = BaseLayer.forModel(layer2, lottieDrawable, lottieComposition);
            if (forModel != null) {
                longSparseArray.put(forModel.getLayerModel().getId(), forModel);
                if (baseLayer2 != null) {
                    baseLayer2.setMatteLayer(forModel);
                    baseLayer2 = null;
                } else {
                    this.layers.add(0, forModel);
                    int i2 = AnonymousClass1.$SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType[layer2.getMatteType().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        baseLayer2 = forModel;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            BaseLayer baseLayer3 = (BaseLayer) ZeusTransformUtils.preCheckCast(longSparseArray.get(longSparseArray.keyAt(i)), BaseLayer.class, "com.byted.broadcast.lite");
            if (baseLayer3 != null && (baseLayer = (BaseLayer) ZeusTransformUtils.preCheckCast(longSparseArray.get(baseLayer3.getLayerModel().getParentId()), BaseLayer.class, "com.byted.broadcast.lite")) != null) {
                baseLayer3.setParentLayer(baseLayer);
            }
        }
    }

    /* renamed from: com.airbnb.lottie.model.layer.CompositionLayer$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            $SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType = iArr;
            try {
                iArr[Layer.MatteType.Add.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType[Layer.MatteType.Invert.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    void drawLayer(Canvas canvas, Matrix matrix, int i) {
        L.beginSection("CompositionLayer#draw");
        canvas.save();
        this.newClipRect.set(0.0f, 0.0f, this.layerModel.getPreCompWidth(), this.layerModel.getPreCompHeight());
        matrix.mapRect(this.newClipRect);
        for (int size = this.layers.size() - 1; size >= 0; size--) {
            if (!this.newClipRect.isEmpty() ? canvas.clipRect(this.newClipRect) : true) {
                ((BaseLayer) ZeusTransformUtils.preCheckCast(this.layers.get(size), BaseLayer.class, "com.byted.broadcast.lite")).draw(canvas, matrix, i);
            }
        }
        canvas.restore();
        L.endSection("CompositionLayer#draw");
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        super.getBounds(rectF, matrix);
        getBoundsInner(rectF, matrix);
    }

    private void getBoundsInner(RectF rectF, Matrix matrix) {
        if (OptConfig.AB.optSwitch) {
            for (int size = this.layers.size() - 1; size >= 0; size--) {
                this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
                ((BaseLayer) ZeusTransformUtils.preCheckCast(this.layers.get(size), BaseLayer.class, "com.byted.broadcast.lite")).getBoundsApplyParent(this.rect, this.boundsMatrix);
                rectF.union(this.rect);
            }
            return;
        }
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size2 = this.layers.size() - 1; size2 >= 0; size2--) {
            ((BaseLayer) ZeusTransformUtils.preCheckCast(this.layers.get(size2), BaseLayer.class, "com.byted.broadcast.lite")).getBounds(this.rect, this.boundsMatrix);
            if (rectF.isEmpty()) {
                rectF.set(this.rect);
            } else {
                rectF.set(Math.min(rectF.left, this.rect.left), Math.min(rectF.top, this.rect.top), Math.max(rectF.right, this.rect.right), Math.max(rectF.bottom, this.rect.bottom));
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void getBoundsApplyParent(RectF rectF, Matrix matrix) {
        super.getBoundsApplyParent(rectF, matrix);
        getBoundsInner(rectF, matrix);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void setProgress(float f) {
        super.setProgress(f);
        if (OptConfig.AB.optSwitch) {
            if (this.timeRemapping != null) {
                f = ((((Float) ZeusTransformUtils.preCheckCast(this.timeRemapping.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * this.layerModel.getComposition().getFrameRate()) - this.layerModel.getComposition().getStartFrame()) / (this.lottieDrawable.getComposition().getDurationFrames() + 0.01f);
            }
            if (this.timeRemapping == null) {
                f -= this.layerModel.getStartProgress();
            }
            if (this.layerModel.getTimeStretch() != 0.0f) {
                f /= this.layerModel.getTimeStretch();
            }
            for (int size = this.layers.size() - 1; size >= 0; size--) {
                ((BaseLayer) ZeusTransformUtils.preCheckCast(this.layers.get(size), BaseLayer.class, "com.byted.broadcast.lite")).setProgress(f);
            }
            return;
        }
        if (this.timeRemapping != null) {
            f = (((Float) ZeusTransformUtils.preCheckCast(this.timeRemapping.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * 1000.0f) / this.lottieDrawable.getComposition().getDuration();
        }
        if (this.layerModel.getTimeStretch() != 0.0f) {
            f /= this.layerModel.getTimeStretch();
        }
        float startProgress = f - this.layerModel.getStartProgress();
        for (int size2 = this.layers.size() - 1; size2 >= 0; size2--) {
            ((BaseLayer) ZeusTransformUtils.preCheckCast(this.layers.get(size2), BaseLayer.class, "com.byted.broadcast.lite")).setProgress(startProgress);
        }
    }

    public boolean hasMasks() {
        if (this.hasMasks == null) {
            for (int size = this.layers.size() - 1; size >= 0; size--) {
                BaseLayer baseLayer = (BaseLayer) ZeusTransformUtils.preCheckCast(this.layers.get(size), BaseLayer.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(baseLayer, ShapeLayer.class)) {
                    if (baseLayer.hasMasksOnThisLayer()) {
                        this.hasMasks = true;
                        return true;
                    }
                } else if (ZeusTransformUtils.instanceOf(baseLayer, CompositionLayer.class) && ((CompositionLayer) ZeusTransformUtils.preCheckCast(baseLayer, CompositionLayer.class, "com.byted.broadcast.lite")).hasMasks()) {
                    this.hasMasks = true;
                    return true;
                }
            }
            this.hasMasks = false;
        }
        return this.hasMasks.booleanValue();
    }

    public boolean hasMatte() {
        if (this.hasMatte == null) {
            if (hasMatteOnThisLayer()) {
                this.hasMatte = true;
                return true;
            }
            for (int size = this.layers.size() - 1; size >= 0; size--) {
                if (((BaseLayer) ZeusTransformUtils.preCheckCast(this.layers.get(size), BaseLayer.class, "com.byted.broadcast.lite")).hasMatteOnThisLayer()) {
                    this.hasMatte = true;
                    return true;
                }
            }
            this.hasMatte = false;
        }
        return this.hasMatte.booleanValue();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void resolveChildKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        List<KeyPath> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        for (int i2 = 0; i2 < this.layers.size(); i2++) {
            ((BaseLayer) ZeusTransformUtils.preCheckCast(this.layers.get(i2), BaseLayer.class, "com.byted.broadcast.lite")).resolveKeyPath(keyPath, i, list2, keyPath2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        super.addValueCallback(t, lottieValueCallback);
        if (t == LottieProperty.TIME_REMAP) {
            if (lottieValueCallback == null) {
                if (OptConfig.AB.optSwitch) {
                    BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.timeRemapping;
                    if (baseKeyframeAnimation != null) {
                        baseKeyframeAnimation.setValueCallback(null);
                        return;
                    }
                    return;
                }
                this.timeRemapping = null;
                return;
            }
            this.timeRemapping = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            if (OptConfig.AB.optSwitch) {
                this.timeRemapping.addUpdateListener(this);
            }
            addAnimation(this.timeRemapping);
        }
    }
}
