package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.value.LottieValueCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ContentGroup implements DrawingContent, PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {
    private final List<Content> contents;
    private final LottieDrawable lottieDrawable;
    private final Matrix matrix;
    private final String name;
    private final Path path;
    private List<PathContent> pathContents;
    private final RectF rect;
    private TransformKeyframeAnimation transformAnimation;

    private static List<Content> contentsFromModels(LottieDrawable lottieDrawable, BaseLayer baseLayer, List<ContentModel> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i = 0; i < list2.size(); i++) {
            Content content = ((ContentModel) ZeusTransformUtils.preCheckCast(list2.get(i), ContentModel.class, "com.byted.broadcast.lite")).toContent(lottieDrawable, baseLayer);
            if (content != null) {
                arrayList.add(content);
            }
        }
        return arrayList;
    }

    static AnimatableTransform findTransform(List<ContentModel> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        for (int i = 0; i < list2.size(); i++) {
            ContentModel contentModel = (ContentModel) ZeusTransformUtils.preCheckCast(list2.get(i), ContentModel.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(contentModel, AnimatableTransform.class)) {
                return (AnimatableTransform) ZeusTransformUtils.preCheckCast(contentModel, AnimatableTransform.class, "com.byted.broadcast.lite");
            }
        }
        return null;
    }

    public ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeGroup shapeGroup) {
        this(lottieDrawable, baseLayer, shapeGroup.getName(), contentsFromModels(lottieDrawable, baseLayer, shapeGroup.getItems()), findTransform(shapeGroup.getItems()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, String str, List<Content> list, AnimatableTransform animatableTransform) {
        List<Content> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.matrix = new Matrix();
        this.path = new Path();
        this.rect = new RectF();
        this.name = str;
        this.lottieDrawable = lottieDrawable;
        this.contents = list2;
        if (animatableTransform != null) {
            TransformKeyframeAnimation createAnimation = animatableTransform.createAnimation();
            this.transformAnimation = createAnimation;
            createAnimation.addAnimationsToLayer(baseLayer);
            this.transformAnimation.addListener(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list2.size() - 1; size >= 0; size--) {
            Content content = (Content) ZeusTransformUtils.preCheckCast(list2.get(size), Content.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(content, GreedyContent.class)) {
                arrayList.add((GreedyContent) ZeusTransformUtils.preCheckCast(content, GreedyContent.class, "com.byted.broadcast.lite"));
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((GreedyContent) ZeusTransformUtils.preCheckCast(arrayList.get(size2), GreedyContent.class, "com.byted.broadcast.lite")).absorbContent(list2.listIterator(list2.size()));
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList(list3.size() + this.contents.size());
        arrayList.addAll(list3);
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            Content content = (Content) ZeusTransformUtils.preCheckCast(this.contents.get(size), Content.class, "com.byted.broadcast.lite");
            content.setContents(arrayList, this.contents.subList(0, size));
            arrayList.add(content);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<PathContent> getPathList() {
        if (this.pathContents == null) {
            this.pathContents = new ArrayList();
            for (int i = 0; i < this.contents.size(); i++) {
                Content content = (Content) ZeusTransformUtils.preCheckCast(this.contents.get(i), Content.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(content, PathContent.class)) {
                    this.pathContents.add((PathContent) ZeusTransformUtils.preCheckCast(content, PathContent.class, "com.byted.broadcast.lite"));
                }
            }
        }
        return this.pathContents;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Matrix getTransformationMatrix() {
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            return transformKeyframeAnimation.getMatrix();
        }
        this.matrix.reset();
        return this.matrix;
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        this.matrix.reset();
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            this.matrix.set(transformKeyframeAnimation.getMatrix());
        }
        this.path.reset();
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            Content content = (Content) ZeusTransformUtils.preCheckCast(this.contents.get(size), Content.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(content, PathContent.class)) {
                this.path.addPath(((PathContent) ZeusTransformUtils.preCheckCast(content, PathContent.class, "com.byted.broadcast.lite")).getPath(), this.matrix);
            }
        }
        return this.path;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        this.matrix.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            this.matrix.preConcat(transformKeyframeAnimation.getMatrix());
            i = (int) ((((((Integer) ZeusTransformUtils.preCheckCast(this.transformAnimation.getOpacity().getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() / 100.0f) * i) / 255.0f) * 255.0f);
        }
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            Content content = this.contents.get(size);
            if (ZeusTransformUtils.instanceOf(content, DrawingContent.class)) {
                ((DrawingContent) ZeusTransformUtils.preCheckCast(content, DrawingContent.class, "com.byted.broadcast.lite")).draw(canvas, this.matrix, i);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        this.matrix.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            this.matrix.preConcat(transformKeyframeAnimation.getMatrix());
        }
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            Content content = (Content) ZeusTransformUtils.preCheckCast(this.contents.get(size), Content.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(content, DrawingContent.class)) {
                ((DrawingContent) ZeusTransformUtils.preCheckCast(content, DrawingContent.class, "com.byted.broadcast.lite")).getBounds(this.rect, this.matrix);
                if (OptConfig.AB.optSwitch) {
                    ((DrawingContent) ZeusTransformUtils.preCheckCast(content, DrawingContent.class, "com.byted.broadcast.lite")).getBounds(this.rect, this.matrix);
                    rectF.union(this.rect);
                } else if (rectF.isEmpty()) {
                    rectF.set(this.rect);
                } else {
                    rectF.set(Math.min(rectF.left, this.rect.left), Math.min(rectF.top, this.rect.top), Math.max(rectF.right, this.rect.right), Math.max(rectF.bottom, this.rect.bottom));
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        List<KeyPath> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (keyPath.matches(getName(), i)) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.addKey(getName());
                if (keyPath.fullyResolvesTo(getName(), i)) {
                    list2.add(keyPath2.resolve(this));
                }
            }
            if (keyPath.propagateToChildren(getName(), i)) {
                int incrementDepthBy = i + keyPath.incrementDepthBy(getName(), i);
                for (int i2 = 0; i2 < this.contents.size(); i2++) {
                    Content content = (Content) ZeusTransformUtils.preCheckCast(this.contents.get(i2), Content.class, "com.byted.broadcast.lite");
                    if (ZeusTransformUtils.instanceOf(content, KeyPathElement.class)) {
                        ((KeyPathElement) ZeusTransformUtils.preCheckCast(content, KeyPathElement.class, "com.byted.broadcast.lite")).resolveKeyPath(keyPath, incrementDepthBy, list2, keyPath2);
                    }
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            transformKeyframeAnimation.applyValueCallback(t, lottieValueCallback);
        }
    }
}
