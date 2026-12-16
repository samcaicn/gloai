package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.utils.Utils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ShapeContent implements PathContent, BaseKeyframeAnimation.AnimationListener {
    private boolean isPathValid;
    private final LottieDrawable lottieDrawable;
    private final String name;
    private final Path path = new Path();
    private final BaseKeyframeAnimation<?, Path> shapeAnimation;
    private TrimPathContent trimPath;
    private CompoundTrimPathContent trimPaths;

    public ShapeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapePath shapePath) {
        if (OptConfig.AB.optSwitch) {
            this.trimPaths = new CompoundTrimPathContent();
        }
        this.name = shapePath.getName();
        this.lottieDrawable = lottieDrawable;
        BaseKeyframeAnimation<ShapeData, Path> createAnimation = shapePath.getShapePath().createAnimation();
        this.shapeAnimation = createAnimation;
        baseLayer.addAnimation(createAnimation);
        createAnimation.addUpdateListener(this);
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
        this.path.set((Path) ZeusTransformUtils.preCheckCast(this.shapeAnimation.getValue(), Path.class, "com.byted.broadcast.lite"));
        this.path.setFillType(Path.FillType.EVEN_ODD);
        if (OptConfig.AB.optSwitch && (compoundTrimPathContent = this.trimPaths) != null) {
            compoundTrimPathContent.apply(this.path);
        } else {
            Utils.applyTrimPathIfNeeded(this.path, this.trimPath);
        }
        this.isPathValid = true;
        return this.path;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }
}
