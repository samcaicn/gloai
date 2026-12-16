package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseStrokeContent implements DrawingContent, KeyPathElementContent, BaseKeyframeAnimation.AnimationListener {
    private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
    private final List<BaseKeyframeAnimation<?, Float>> dashPatternAnimations;
    private final BaseKeyframeAnimation<?, Float> dashPatternOffsetAnimation;
    private final float[] dashPatternValues;
    protected final BaseLayer layer;
    private final LottieDrawable lottieDrawable;
    private final BaseKeyframeAnimation<?, Integer> opacityAnimation;
    final Paint paint;
    private final Path path;
    private final List<PathGroup> pathGroups;
    private final PathMeasure pm;
    private final RectF rect;
    private final Path trimPathPath;
    private final BaseKeyframeAnimation<?, Float> widthAnimation;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Paint.Cap cap, Paint.Join join, float f, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue, List<AnimatableFloatValue> list, AnimatableFloatValue animatableFloatValue2) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.pm = new PathMeasure();
        this.path = new Path();
        this.trimPathPath = new Path();
        this.rect = new RectF();
        this.pathGroups = new ArrayList();
        if (OptConfig.AB.optSwitch) {
            this.paint = new LPaint(1);
        } else {
            this.paint = new Paint(1);
        }
        this.lottieDrawable = lottieDrawable;
        this.layer = baseLayer;
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeCap(cap);
        this.paint.setStrokeJoin(join);
        this.paint.setStrokeMiter(f);
        this.opacityAnimation = animatableIntegerValue.createAnimation();
        this.widthAnimation = animatableFloatValue.createAnimation();
        if (animatableFloatValue2 == null) {
            this.dashPatternOffsetAnimation = null;
        } else {
            this.dashPatternOffsetAnimation = animatableFloatValue2.createAnimation();
        }
        this.dashPatternAnimations = new ArrayList(list2.size());
        this.dashPatternValues = new float[list2.size()];
        for (int i = 0; i < list2.size(); i++) {
            this.dashPatternAnimations.add(((AnimatableFloatValue) ZeusTransformUtils.preCheckCast(list2.get(i), AnimatableFloatValue.class, "com.byted.broadcast.lite")).createAnimation());
        }
        baseLayer.addAnimation(this.opacityAnimation);
        baseLayer.addAnimation(this.widthAnimation);
        for (int i2 = 0; i2 < this.dashPatternAnimations.size(); i2++) {
            baseLayer.addAnimation((BaseKeyframeAnimation) ZeusTransformUtils.preCheckCast(this.dashPatternAnimations.get(i2), BaseKeyframeAnimation.class, "com.byted.broadcast.lite"));
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.dashPatternOffsetAnimation;
        if (baseKeyframeAnimation != null) {
            baseLayer.addAnimation(baseKeyframeAnimation);
        }
        this.opacityAnimation.addUpdateListener(this);
        this.widthAnimation.addUpdateListener(this);
        for (int i3 = 0; i3 < list2.size(); i3++) {
            ((BaseKeyframeAnimation) ZeusTransformUtils.preCheckCast(this.dashPatternAnimations.get(i3), BaseKeyframeAnimation.class, "com.byted.broadcast.lite")).addUpdateListener(this);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.dashPatternOffsetAnimation;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.addUpdateListener(this);
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        TrimPathContent trimPathContent = null;
        for (int size = list3.size() - 1; size >= 0; size--) {
            Content content = (Content) ZeusTransformUtils.preCheckCast(list3.get(size), Content.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(content, TrimPathContent.class) && ((TrimPathContent) ZeusTransformUtils.preCheckCast(content, TrimPathContent.class, "com.byted.broadcast.lite")).getType() == ShapeTrimPath.Type.Individually) {
                trimPathContent = (TrimPathContent) ZeusTransformUtils.preCheckCast(content, TrimPathContent.class, "com.byted.broadcast.lite");
            }
        }
        if (trimPathContent != null) {
            trimPathContent.addListener(this);
        }
        PathGroup pathGroup = null;
        for (int size2 = list4.size() - 1; size2 >= 0; size2--) {
            Content content2 = (Content) ZeusTransformUtils.preCheckCast(list4.get(size2), Content.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(content2, TrimPathContent.class) && ((TrimPathContent) ZeusTransformUtils.preCheckCast(content2, TrimPathContent.class, "com.byted.broadcast.lite")).getType() == ShapeTrimPath.Type.Individually) {
                if (pathGroup != null) {
                    this.pathGroups.add(pathGroup);
                }
                pathGroup = new PathGroup((TrimPathContent) ZeusTransformUtils.preCheckCast(content2, TrimPathContent.class, "com.byted.broadcast.lite"));
                ((TrimPathContent) ZeusTransformUtils.preCheckCast(content2, TrimPathContent.class, "com.byted.broadcast.lite")).addListener(this);
            } else if (ZeusTransformUtils.instanceOf(content2, PathContent.class)) {
                if (pathGroup == null) {
                    pathGroup = new PathGroup(trimPathContent);
                }
                pathGroup.paths.add((PathContent) ZeusTransformUtils.preCheckCast(content2, PathContent.class, "com.byted.broadcast.lite"));
            }
        }
        if (pathGroup != null) {
            this.pathGroups.add(pathGroup);
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        L.beginSection("StrokeContent#draw");
        if (OptConfig.AB.optSwitch) {
            if (Utils.hasZeroScaleAxis(matrix)) {
                L.endSection("StrokeContent#draw");
                return;
            } else {
                this.paint.setAlpha(MiscUtils.clamp((int) ((((i / 255.0f) * ((IntegerKeyframeAnimation) ZeusTransformUtils.preCheckCast(this.opacityAnimation, IntegerKeyframeAnimation.class, "com.byted.broadcast.lite")).getIntValue()) / 100.0f) * 255.0f), 0, 255));
                this.paint.setStrokeWidth(((FloatKeyframeAnimation) ZeusTransformUtils.preCheckCast(this.widthAnimation, FloatKeyframeAnimation.class, "com.byted.broadcast.lite")).getFloatValue() * Utils.getScale(matrix));
            }
        } else {
            this.paint.setAlpha(MiscUtils.clamp((int) ((((i / 255.0f) * ((Integer) ZeusTransformUtils.preCheckCast(this.opacityAnimation.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) / 100.0f) * 255.0f), 0, 255));
            this.paint.setStrokeWidth(((Float) ZeusTransformUtils.preCheckCast(this.widthAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * Utils.getScale(matrix));
        }
        if (this.paint.getStrokeWidth() <= 0.0f) {
            L.endSection("StrokeContent#draw");
            return;
        }
        applyDashPatternIfNeeded(matrix);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.colorFilterAnimation;
        if (baseKeyframeAnimation != null) {
            this.paint.setColorFilter((ColorFilter) ZeusTransformUtils.preCheckCast(baseKeyframeAnimation.getValue(), ColorFilter.class, "com.byted.broadcast.lite"));
        }
        for (int i2 = 0; i2 < this.pathGroups.size(); i2++) {
            PathGroup pathGroup = (PathGroup) ZeusTransformUtils.preCheckCast(this.pathGroups.get(i2), PathGroup.class, "com.byted.broadcast.lite");
            if (pathGroup.trimPath != null) {
                applyTrimPath(canvas, pathGroup, matrix);
            } else {
                L.beginSection("StrokeContent#buildPath");
                this.path.reset();
                for (int size = pathGroup.paths.size() - 1; size >= 0; size--) {
                    this.path.addPath(((PathContent) ZeusTransformUtils.preCheckCast(pathGroup.paths.get(size), PathContent.class, "com.byted.broadcast.lite")).getPath(), matrix);
                }
                L.endSection("StrokeContent#buildPath");
                L.beginSection("StrokeContent#drawPath");
                canvas.drawPath(this.path, this.paint);
                L.endSection("StrokeContent#drawPath");
            }
        }
        L.endSection("StrokeContent#draw");
    }

    private void applyTrimPath(Canvas canvas, PathGroup pathGroup, Matrix matrix) {
        L.beginSection("StrokeContent#applyTrimPath");
        if (pathGroup.trimPath == null) {
            L.endSection("StrokeContent#applyTrimPath");
            return;
        }
        this.path.reset();
        int size = pathGroup.paths.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                this.path.addPath(((PathContent) ZeusTransformUtils.preCheckCast(pathGroup.paths.get(size), PathContent.class, "com.byted.broadcast.lite")).getPath(), matrix);
            }
        }
        this.pm.setPath(this.path, false);
        float length = this.pm.getLength();
        while (this.pm.nextContour()) {
            length += this.pm.getLength();
        }
        float floatValue = (((Float) ZeusTransformUtils.preCheckCast(pathGroup.trimPath.getOffset().getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * length) / 360.0f;
        float floatValue2 = ((((Float) ZeusTransformUtils.preCheckCast(pathGroup.trimPath.getStart().getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * length) / 100.0f) + floatValue;
        float floatValue3 = ((((Float) ZeusTransformUtils.preCheckCast(pathGroup.trimPath.getEnd().getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * length) / 100.0f) + floatValue;
        float f = 0.0f;
        for (int size2 = pathGroup.paths.size() - 1; size2 >= 0; size2--) {
            this.trimPathPath.set(((PathContent) ZeusTransformUtils.preCheckCast(pathGroup.paths.get(size2), PathContent.class, "com.byted.broadcast.lite")).getPath());
            this.trimPathPath.transform(matrix);
            this.pm.setPath(this.trimPathPath, false);
            float length2 = this.pm.getLength();
            if (floatValue3 > length) {
                float f2 = floatValue3 - length;
                if (f2 < f + length2 && f < f2) {
                    Utils.applyTrimPathIfNeeded(this.trimPathPath, floatValue2 > length ? (floatValue2 - length) / length2 : 0.0f, Math.min(f2 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.trimPathPath, this.paint);
                    f += length2;
                }
            }
            float f3 = f + length2;
            if (f3 >= floatValue2 && f <= floatValue3) {
                if (f3 <= floatValue3 && floatValue2 < f) {
                    canvas.drawPath(this.trimPathPath, this.paint);
                } else {
                    Utils.applyTrimPathIfNeeded(this.trimPathPath, floatValue2 < f ? 0.0f : (floatValue2 - f) / length2, floatValue3 <= f3 ? (floatValue3 - f) / length2 : 1.0f, 0.0f);
                    canvas.drawPath(this.trimPathPath, this.paint);
                }
            }
            f += length2;
        }
        L.endSection("StrokeContent#applyTrimPath");
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        float floatValue;
        L.beginSection("StrokeContent#getBounds");
        this.path.reset();
        for (int i = 0; i < this.pathGroups.size(); i++) {
            PathGroup pathGroup = (PathGroup) ZeusTransformUtils.preCheckCast(this.pathGroups.get(i), PathGroup.class, "com.byted.broadcast.lite");
            for (int i2 = 0; i2 < pathGroup.paths.size(); i2++) {
                this.path.addPath(((PathContent) ZeusTransformUtils.preCheckCast(pathGroup.paths.get(i2), PathContent.class, "com.byted.broadcast.lite")).getPath(), matrix);
            }
        }
        this.path.computeBounds(this.rect, false);
        if (OptConfig.AB.optSwitch) {
            floatValue = ((FloatKeyframeAnimation) ZeusTransformUtils.preCheckCast(this.widthAnimation, FloatKeyframeAnimation.class, "com.byted.broadcast.lite")).getFloatValue();
        } else {
            floatValue = ((Float) ZeusTransformUtils.preCheckCast(this.widthAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        }
        RectF rectF2 = this.rect;
        float f = floatValue / 2.0f;
        rectF2.set(rectF2.left - f, this.rect.top - f, this.rect.right + f, this.rect.bottom + f);
        rectF.set(this.rect);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        L.endSection("StrokeContent#getBounds");
    }

    private void applyDashPatternIfNeeded(Matrix matrix) {
        L.beginSection("StrokeContent#applyDashPattern");
        if (this.dashPatternAnimations.isEmpty()) {
            L.endSection("StrokeContent#applyDashPattern");
            return;
        }
        float scale = Utils.getScale(matrix);
        for (int i = 0; i < this.dashPatternAnimations.size(); i++) {
            this.dashPatternValues[i] = ((Float) ZeusTransformUtils.preCheckCast(((BaseKeyframeAnimation) ZeusTransformUtils.preCheckCast(this.dashPatternAnimations.get(i), BaseKeyframeAnimation.class, "com.byted.broadcast.lite")).getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.dashPatternValues;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.dashPatternValues;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.dashPatternValues;
            fArr3[i] = fArr3[i] * scale;
        }
        float f = 0.0f;
        if (OptConfig.AB.optSwitch) {
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.dashPatternOffsetAnimation;
            if (baseKeyframeAnimation != null) {
                f = ((Float) ZeusTransformUtils.preCheckCast(baseKeyframeAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * scale;
            }
        } else {
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.dashPatternOffsetAnimation;
            if (baseKeyframeAnimation2 != null) {
                f = ((Float) ZeusTransformUtils.preCheckCast(baseKeyframeAnimation2.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
            }
        }
        this.paint.setPathEffect(new DashPathEffect(this.dashPatternValues, f));
        L.endSection("StrokeContent#applyDashPattern");
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), keyPath2, this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation;
        if (t == LottieProperty.OPACITY) {
            this.opacityAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.STROKE_WIDTH) {
            this.widthAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.COLOR_FILTER) {
            if (OptConfig.AB.optSwitch && (baseKeyframeAnimation = this.colorFilterAnimation) != null) {
                this.layer.removeAnimation(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.colorFilterAnimation = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.colorFilterAnimation = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.addUpdateListener(this);
            this.layer.addAnimation(this.colorFilterAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class PathGroup {
        private final List<PathContent> paths;
        private final TrimPathContent trimPath;

        private PathGroup(TrimPathContent trimPathContent) {
            this.paths = new ArrayList();
            this.trimPath = trimPathContent;
        }
    }
}
