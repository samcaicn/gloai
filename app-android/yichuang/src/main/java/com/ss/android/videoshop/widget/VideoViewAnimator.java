package com.ss.android.videoshop.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoViewAnimator {
    private boolean showAnimation;
    private ArrayList<Animator> animatorList = new ArrayList<>();
    private float scaleX = 1.0f;
    private float scaleY = 1.0f;
    private float translationX = 0.0f;
    private float translationY = 0.0f;
    private float rotation = 0.0f;
    private float rotationX = 0.0f;
    private float rotationY = 0.0f;
    private int duration = MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE;
    private Animator.AnimatorListener animatorListener = null;
    private TimeInterpolator interpolator = new AccelerateDecelerateInterpolator();

    public VideoViewAnimator(boolean z) {
        this.showAnimation = z;
    }

    public void addOtherAnimator(Animator animator) {
        this.animatorList.add(animator);
    }

    public void addOtherView(View view) {
        this.animatorList.add(ObjectAnimator.ofFloat(view, "rotation", this.rotation));
        this.animatorList.add(ObjectAnimator.ofFloat(view, "rotationX", this.rotationX));
        this.animatorList.add(ObjectAnimator.ofFloat(view, "rotationY", this.rotationY));
        this.animatorList.add(ObjectAnimator.ofFloat(view, "scaleX", this.scaleX));
        this.animatorList.add(ObjectAnimator.ofFloat(view, "scaleY", this.scaleY));
        this.animatorList.add(ObjectAnimator.ofFloat(view, "translationX", this.translationX));
        this.animatorList.add(ObjectAnimator.ofFloat(view, "translationY", this.translationY));
    }

    private void buildVideoViewAnimation(com.ss.android.videoshop.mediaview.b bVar) {
        com.ss.android.videoshop.mediaview.b bVar2 = (com.ss.android.videoshop.mediaview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.android.videoshop.mediaview.b.class, "com.byted.broadcast.lite");
        this.animatorList.add(ObjectAnimator.ofFloat(bVar2.getGestureView(), "rotation", this.rotation));
        this.animatorList.add(ObjectAnimator.ofFloat(bVar2.getGestureView(), "rotationX", this.rotationX));
        this.animatorList.add(ObjectAnimator.ofFloat(bVar2.getGestureView(), "rotationY", this.rotationY));
        this.animatorList.add(ObjectAnimator.ofFloat(bVar2.getGestureView(), "scaleX", this.scaleX));
        this.animatorList.add(ObjectAnimator.ofFloat(bVar2.getGestureView(), "scaleY", this.scaleY));
        this.animatorList.add(ObjectAnimator.ofFloat(bVar2.getGestureView(), "translationX", this.translationX));
        this.animatorList.add(ObjectAnimator.ofFloat(bVar2.getGestureView(), "translationY", this.translationY));
    }

    public boolean isShowAnimation() {
        return this.showAnimation;
    }

    public void resizeWithAnimation(com.ss.android.videoshop.mediaview.b bVar) {
        buildVideoViewAnimation((com.ss.android.videoshop.mediaview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.android.videoshop.mediaview.b.class, "com.byted.broadcast.lite"));
        try {
            AnimatorSet animatorSet = new AnimatorSet();
            Animator.AnimatorListener animatorListener = this.animatorListener;
            if (animatorListener != null) {
                animatorSet.addListener(animatorListener);
            }
            animatorSet.playTogether(this.animatorList);
            animatorSet.setDuration(this.duration).setInterpolator(this.interpolator);
            animatorSet.start();
        } catch (Exception unused) {
        }
    }

    public void resizeWithoutAnimation(com.ss.android.videoshop.mediaview.b bVar) {
        com.ss.android.videoshop.mediaview.b bVar2 = (com.ss.android.videoshop.mediaview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.android.videoshop.mediaview.b.class, "com.byted.broadcast.lite");
        bVar2.rotate(this.rotation, this.rotationX, this.rotationY);
        bVar2.scale(this.scaleX, this.scaleY, false);
        bVar2.translate(this.translationX, this.translationY);
    }

    public VideoViewAnimator setAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.animatorListener = (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite");
        return this;
    }

    public VideoViewAnimator setDuration(int i) {
        this.duration = i;
        return this;
    }

    public VideoViewAnimator setRotation(float f2) {
        this.rotation = f2;
        return this;
    }

    public VideoViewAnimator setRotationX(float f2) {
        this.rotationX = f2;
        return this;
    }

    public VideoViewAnimator setRotationY(float f2) {
        this.rotationY = f2;
        return this;
    }

    public VideoViewAnimator setScaleX(float f2) {
        this.scaleX = f2;
        return this;
    }

    public VideoViewAnimator setScaleY(float f2) {
        this.scaleY = f2;
        return this;
    }

    public VideoViewAnimator setInterpolator(TimeInterpolator timeInterpolator) {
        this.interpolator = (TimeInterpolator) ZeusTransformUtils.wrapperContextForParams(timeInterpolator, TimeInterpolator.class, "com.byted.broadcast.lite");
        return this;
    }

    public VideoViewAnimator setTranslationX(float f2) {
        this.translationX = f2;
        return this;
    }

    public VideoViewAnimator setTranslationY(float f2) {
        this.translationY = f2;
        return this;
    }
}
