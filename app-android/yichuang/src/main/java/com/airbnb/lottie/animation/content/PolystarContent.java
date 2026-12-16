package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PolystarContent implements KeyPathElementContent, PathContent, BaseKeyframeAnimation.AnimationListener {
    private static final float POLYGON_MAGIC_NUMBER = 0.25f;
    private static final float POLYSTAR_MAGIC_NUMBER = 0.47829f;
    private final BaseKeyframeAnimation<?, Float> innerRadiusAnimation;
    private final BaseKeyframeAnimation<?, Float> innerRoundednessAnimation;
    private boolean isPathValid;
    private final LottieDrawable lottieDrawable;
    private final String name;
    private final BaseKeyframeAnimation<?, Float> outerRadiusAnimation;
    private final BaseKeyframeAnimation<?, Float> outerRoundednessAnimation;
    private final Path path = new Path();
    private final BaseKeyframeAnimation<?, Float> pointsAnimation;
    private final BaseKeyframeAnimation<?, PointF> positionAnimation;
    private final BaseKeyframeAnimation<?, Float> rotationAnimation;
    private TrimPathContent trimPath;
    private CompoundTrimPathContent trimPaths;
    private final PolystarShape.Type type;

    public PolystarContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, PolystarShape polystarShape) {
        if (OptConfig.AB.optSwitch) {
            this.trimPaths = new CompoundTrimPathContent();
        }
        this.lottieDrawable = lottieDrawable;
        this.name = polystarShape.getName();
        PolystarShape.Type type = polystarShape.getType();
        this.type = type;
        BaseKeyframeAnimation<Float, Float> createAnimation = polystarShape.getPoints().createAnimation();
        this.pointsAnimation = createAnimation;
        BaseKeyframeAnimation<PointF, PointF> createAnimation2 = polystarShape.getPosition().createAnimation();
        this.positionAnimation = createAnimation2;
        BaseKeyframeAnimation<Float, Float> createAnimation3 = polystarShape.getRotation().createAnimation();
        this.rotationAnimation = createAnimation3;
        BaseKeyframeAnimation<Float, Float> createAnimation4 = polystarShape.getOuterRadius().createAnimation();
        this.outerRadiusAnimation = createAnimation4;
        BaseKeyframeAnimation<Float, Float> createAnimation5 = polystarShape.getOuterRoundedness().createAnimation();
        this.outerRoundednessAnimation = createAnimation5;
        if (type == PolystarShape.Type.Star) {
            this.innerRadiusAnimation = polystarShape.getInnerRadius().createAnimation();
            this.innerRoundednessAnimation = polystarShape.getInnerRoundedness().createAnimation();
        } else {
            this.innerRadiusAnimation = null;
            this.innerRoundednessAnimation = null;
        }
        baseLayer.addAnimation(createAnimation);
        baseLayer.addAnimation(createAnimation2);
        baseLayer.addAnimation(createAnimation3);
        baseLayer.addAnimation(createAnimation4);
        baseLayer.addAnimation(createAnimation5);
        if (type == PolystarShape.Type.Star) {
            baseLayer.addAnimation(this.innerRadiusAnimation);
            baseLayer.addAnimation(this.innerRoundednessAnimation);
        }
        createAnimation.addUpdateListener(this);
        createAnimation2.addUpdateListener(this);
        createAnimation3.addUpdateListener(this);
        createAnimation4.addUpdateListener(this);
        createAnimation5.addUpdateListener(this);
        if (type == PolystarShape.Type.Star) {
            this.innerRadiusAnimation.addUpdateListener(this);
            this.innerRoundednessAnimation.addUpdateListener(this);
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        invalidate();
    }

    private void invalidate() {
        this.isPathValid = false;
        this.lottieDrawable.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        for (int i = 0; i < list3.size(); i++) {
            Content content = (Content) ZeusTransformUtils.preCheckCast(list3.get(i), Content.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(content, TrimPathContent.class) && ((TrimPathContent) ZeusTransformUtils.preCheckCast(content, TrimPathContent.class, "com.byted.broadcast.lite")).getType() == ShapeTrimPath.Type.Simultaneously) {
                if (OptConfig.AB.optSwitch && this.trimPaths != null) {
                    TrimPathContent trimPathContent = (TrimPathContent) ZeusTransformUtils.preCheckCast(content, TrimPathContent.class, "com.byted.broadcast.lite");
                    this.trimPaths.addTrimPath(trimPathContent);
                    trimPathContent.addListener(this);
                } else {
                    TrimPathContent trimPathContent2 = (TrimPathContent) ZeusTransformUtils.preCheckCast(content, TrimPathContent.class, "com.byted.broadcast.lite");
                    this.trimPath = trimPathContent2;
                    trimPathContent2.addListener(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        CompoundTrimPathContent compoundTrimPathContent;
        if (this.isPathValid) {
            return this.path;
        }
        this.path.reset();
        int i = AnonymousClass1.$SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type[this.type.ordinal()];
        if (i == 1) {
            createStarPath();
        } else if (i == 2) {
            createPolygonPath();
        }
        this.path.close();
        if (OptConfig.AB.optSwitch && (compoundTrimPathContent = this.trimPaths) != null) {
            compoundTrimPathContent.apply(this.path);
        } else {
            Utils.applyTrimPathIfNeeded(this.path, this.trimPath);
        }
        this.isPathValid = true;
        return this.path;
    }

    /* renamed from: com.airbnb.lottie.animation.content.PolystarContent$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            $SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type = iArr;
            try {
                iArr[PolystarShape.Type.Star.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type[PolystarShape.Type.Polygon.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    private void createStarPath() {
        float f;
        int i;
        float f2;
        float cos;
        double d;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        String str;
        double d2;
        double d3;
        String str2 = "com.byted.broadcast.lite";
        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(this.pointsAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        double radians = Math.toRadians((this.rotationAnimation == null ? 0.0d : ((Float) ZeusTransformUtils.preCheckCast(r2.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue()) - 90.0d);
        double d4 = floatValue;
        float f10 = (float) (6.283185307179586d / d4);
        float f11 = f10 / 2.0f;
        float f12 = floatValue - ((int) floatValue);
        int i2 = (f12 > 0.0f ? 1 : (f12 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (1.0f - f12) * f11;
        }
        float floatValue2 = ((Float) ZeusTransformUtils.preCheckCast(this.outerRadiusAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        float floatValue3 = ((Float) ZeusTransformUtils.preCheckCast(this.innerRadiusAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.innerRoundednessAnimation;
        float floatValue4 = baseKeyframeAnimation != null ? ((Float) ZeusTransformUtils.preCheckCast(baseKeyframeAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() / 100.0f : 0.0f;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.outerRoundednessAnimation;
        float floatValue5 = baseKeyframeAnimation2 != null ? ((Float) ZeusTransformUtils.preCheckCast(baseKeyframeAnimation2.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() / 100.0f : 0.0f;
        if (i2 != 0) {
            float f13 = ((floatValue2 - floatValue3) * f12) + floatValue3;
            f = floatValue4;
            i = i2;
            double d5 = f13;
            f2 = floatValue3;
            cos = (float) (d5 * Math.cos(radians));
            float sin = (float) (d5 * Math.sin(radians));
            this.path.moveTo(cos, sin);
            d = radians + ((f10 * f12) / 2.0f);
            f3 = sin;
            f4 = f13;
        } else {
            f = floatValue4;
            i = i2;
            f2 = floatValue3;
            double d6 = floatValue2;
            cos = (float) (Math.cos(radians) * d6);
            float sin2 = (float) (d6 * Math.sin(radians));
            this.path.moveTo(cos, sin2);
            d = radians + f11;
            f3 = sin2;
            f4 = 0.0f;
        }
        double ceil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f14 = floatValue5;
        float f15 = cos;
        boolean z = false;
        while (true) {
            double d7 = i3;
            if (d7 < ceil) {
                float f16 = z ? floatValue2 : f2;
                if (f4 == 0.0f || d7 != ceil - 2.0d) {
                    f5 = f10;
                    f6 = f11;
                } else {
                    f5 = f10;
                    f6 = (f10 * f12) / 2.0f;
                }
                if (f4 == 0.0f || d7 != ceil - 1.0d) {
                    f7 = f6;
                    f8 = floatValue2;
                    f9 = f16;
                    str = str2;
                } else {
                    f7 = f6;
                    str = str2;
                    f8 = floatValue2;
                    f9 = f4;
                }
                double d8 = f9;
                float cos2 = (float) (d8 * Math.cos(d));
                float sin3 = (float) (d8 * Math.sin(d));
                if (f == 0.0f && f14 == 0.0f) {
                    this.path.lineTo(cos2, sin3);
                    d2 = d;
                    d3 = ceil;
                } else {
                    d2 = d;
                    d3 = ceil;
                    float f17 = f15;
                    double atan2 = (float) (Math.atan2(f3, f17) - 1.5707963267948966d);
                    float cos3 = (float) Math.cos(atan2);
                    float sin4 = (float) Math.sin(atan2);
                    double atan22 = (float) (Math.atan2(sin3, cos2) - 1.5707963267948966d);
                    float cos4 = (float) Math.cos(atan22);
                    float sin5 = (float) Math.sin(atan22);
                    float f18 = z ? f : f14;
                    float f19 = z ? f14 : f;
                    float f20 = z ? f2 : f8;
                    float f21 = z ? f8 : f2;
                    float f22 = f20 * f18 * POLYSTAR_MAGIC_NUMBER;
                    float f23 = cos3 * f22;
                    float f24 = f22 * sin4;
                    float f25 = f21 * f19 * POLYSTAR_MAGIC_NUMBER;
                    float f26 = cos4 * f25;
                    float f27 = f25 * sin5;
                    if (i != 0) {
                        if (i3 == 0) {
                            f23 *= f12;
                            f24 *= f12;
                        } else if (d7 == d3 - 1.0d) {
                            f26 *= f12;
                            f27 *= f12;
                        }
                    }
                    this.path.cubicTo(f17 - f23, f3 - f24, cos2 + f26, sin3 + f27, cos2, sin3);
                }
                d = d2 + f7;
                z = !z;
                i3++;
                f3 = sin3;
                f15 = cos2;
                str2 = str;
                floatValue2 = f8;
                f10 = f5;
                ceil = d3;
            } else {
                PointF pointF = (PointF) ZeusTransformUtils.preCheckCast(this.positionAnimation.getValue(), PointF.class, str2);
                this.path.offset(pointF.x, pointF.y);
                this.path.close();
                return;
            }
        }
    }

    private void createPolygonPath() {
        String str;
        double d;
        double d2;
        int i;
        String str2 = "com.byted.broadcast.lite";
        int floor = (int) Math.floor(((Float) ZeusTransformUtils.preCheckCast(this.pointsAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue());
        double radians = Math.toRadians((this.rotationAnimation == null ? 0.0d : ((Float) ZeusTransformUtils.preCheckCast(r2.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue()) - 90.0d);
        double d3 = floor;
        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(this.outerRoundednessAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() / 100.0f;
        float floatValue2 = ((Float) ZeusTransformUtils.preCheckCast(this.outerRadiusAnimation.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        double d4 = floatValue2;
        float cos = (float) (Math.cos(radians) * d4);
        float sin = (float) (Math.sin(radians) * d4);
        this.path.moveTo(cos, sin);
        double d5 = (float) (6.283185307179586d / d3);
        double d6 = radians + d5;
        double ceil = Math.ceil(d3);
        int i2 = 0;
        while (i2 < ceil) {
            float cos2 = (float) (Math.cos(d6) * d4);
            double d7 = ceil;
            float sin2 = (float) (d4 * Math.sin(d6));
            if (floatValue != 0.0f) {
                d2 = d4;
                str = str2;
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                float sin3 = (float) Math.sin(atan2);
                d = d6;
                i = i2;
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float cos4 = (float) Math.cos(atan22);
                float sin4 = (float) Math.sin(atan22);
                float f = floatValue2 * floatValue * POLYGON_MAGIC_NUMBER;
                this.path.cubicTo(cos - (cos3 * f), sin - (sin3 * f), cos2 + (cos4 * f), sin2 + (f * sin4), cos2, sin2);
            } else {
                str = str2;
                d = d6;
                d2 = d4;
                i = i2;
                this.path.lineTo(cos2, sin2);
            }
            d6 = d + d5;
            i2 = i + 1;
            sin = sin2;
            cos = cos2;
            str2 = str;
            ceil = d7;
            d4 = d2;
        }
        PointF pointF = (PointF) ZeusTransformUtils.preCheckCast(this.positionAnimation.getValue(), PointF.class, str2);
        this.path.offset(pointF.x, pointF.y);
        this.path.close();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), keyPath2, this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2;
        if (t == LottieProperty.POLYSTAR_POINTS) {
            this.pointsAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.POLYSTAR_ROTATION) {
            this.rotationAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.POSITION) {
            this.positionAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.POLYSTAR_INNER_RADIUS && (baseKeyframeAnimation2 = this.innerRadiusAnimation) != null) {
            baseKeyframeAnimation2.setValueCallback(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.POLYSTAR_OUTER_RADIUS) {
            this.outerRadiusAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.POLYSTAR_INNER_ROUNDEDNESS && (baseKeyframeAnimation = this.innerRoundednessAnimation) != null) {
            baseKeyframeAnimation.setValueCallback(lottieValueCallback);
        } else if (t == LottieProperty.POLYSTAR_OUTER_ROUNDEDNESS) {
            this.outerRoundednessAnimation.setValueCallback(lottieValueCallback);
        }
    }
}
