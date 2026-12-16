package com.bytedance.android.livesdkapi.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AvatarBorderViewController implements ILiveBorderAnimControllerWrapper {
    private static final int ANIMATION_DURATION_TIME = 800;
    private static final int CIRCLE_ANIMATION_DURATION_TIME = 640;
    public static final String TAG = "AvatarBorderViewController";
    private static boolean isFollowPageResumed = false;
    private ValueAnimator animator;
    private AnimatorSet animatorSet;
    private LiveCircleView avartarCircleView;
    private User curUser;
    private boolean isCircleRunning;
    private boolean isLiving;
    protected boolean isOfficialAuthor;
    private boolean isRunning;
    private View liveAvatarView;
    public String mEventType;
    protected Class sceneClazz;
    private View unliveAvatarView;
    private ValueAnimator valueAnimator;
    protected boolean isCloseAnim = false;
    private boolean isFeed = false;
    private boolean canPlayAnimation = true;
    private boolean isFollowSkyLiveAnimScene = false;
    private boolean isIgnoreFollowSkyLiveAnimStartWhenPageNotResume = false;
    private View.OnAttachStateChangeListener attachListener = new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.livesdkapi.view.AvatarBorderViewController.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (AvatarBorderViewController.this.isLiving) {
                AvatarBorderViewController.this.showLiveEffect();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AvatarBorderViewController.this.stopLiveEffect();
        }
    };

    public boolean needCallStartAnim() {
        return true;
    }

    public boolean needCallStopAnim() {
        return true;
    }

    public boolean shouldShowLiveEffect(User user) {
        return true;
    }

    public AvatarBorderViewController(boolean z, View view, View view2, LiveCircleView liveCircleView) {
        this.liveAvatarView = view;
        this.unliveAvatarView = view2;
        this.avartarCircleView = liveCircleView;
        this.isLiving = z;
        liveCircleView.setVisibility(z ? 0 : 8);
        view.addOnAttachStateChangeListener(this.attachListener);
    }

    public AvatarBorderViewController(boolean z, View view, View view2, LiveCircleView liveCircleView, boolean z2) {
        this.liveAvatarView = view;
        this.unliveAvatarView = view2;
        this.avartarCircleView = liveCircleView;
        this.isLiving = z;
        if (z2) {
            liveCircleView.setVisibility(z ? 0 : 8);
        }
        view.addOnAttachStateChangeListener(this.attachListener);
    }

    public AvatarBorderViewController() {
    }

    public void bind(User user, Class cls) {
        bind(user, cls, false);
    }

    public void bind(User user, Class cls, boolean z) {
        this.isOfficialAuthor = z;
        this.curUser = user;
        this.sceneClazz = cls;
        this.isLiving = shouldShowLiveEffect(user);
        this.liveAvatarView.removeOnAttachStateChangeListener(this.attachListener);
        this.liveAvatarView.addOnAttachStateChangeListener(this.attachListener);
        if (user != null) {
            Log.d(TAG, "bind() called with: isLiving = [" + this.isLiving + "   name:" + user.getNickName());
        }
        if (this.isLiving) {
            this.avartarCircleView.postInvalidate();
            showLiveEffect();
        } else {
            stopLiveEffect();
        }
    }

    public void setCloseAnim(boolean z) {
        this.isCloseAnim = z;
    }

    public void showLiveEffect() {
        setVisibility(0);
        startAnimation();
    }

    public void stopLiveEffect() {
        endAnimation();
        setVisibility(8);
    }

    public void startAnimation() {
        this.isIgnoreFollowSkyLiveAnimStartWhenPageNotResume = false;
        boolean shouldShowLiveEffect = shouldShowLiveEffect(this.curUser);
        this.isLiving = shouldShowLiveEffect;
        if (!shouldShowLiveEffect) {
            stopLiveEffect();
            return;
        }
        if (this.isRunning || this.isCloseAnim) {
            return;
        }
        createAnimation();
        this.animatorSet.play(this.valueAnimator);
        this.isRunning = true;
        this.animatorSet.start();
    }

    private void createAnimation() {
        if (this.valueAnimator == null) {
            LiveCircleView liveCircleView = this.avartarCircleView;
            if (liveCircleView != null) {
                liveCircleView.isCatonFuncOptEnabled = false;
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 800);
            this.valueAnimator = ofInt;
            ofInt.setRepeatCount(-1);
            this.valueAnimator.setRepeatMode(1);
            this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdkapi.view.AvatarBorderViewController.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    float f = animatedFraction <= 0.5f ? 1.0f - ((animatedFraction / 0.5f) * 0.08f) : 0.92f + (((animatedFraction - 0.5f) / 0.5f) * 0.08f);
                    if (AvatarBorderViewController.this.liveAvatarView != null) {
                        AvatarBorderViewController.this.liveAvatarView.setScaleX(f);
                        AvatarBorderViewController.this.liveAvatarView.setScaleY(f);
                    }
                    if (intValue < 730 || intValue >= 740 || AvatarBorderViewController.this.isCircleRunning) {
                        return;
                    }
                    AvatarBorderViewController.this.isCircleRunning = true;
                    if (AvatarBorderViewController.this.animator != null) {
                        AvatarBorderViewController.this.animator.start();
                    }
                }
            });
        }
        if (this.animator == null) {
            ValueAnimator ofInt2 = ValueAnimator.ofInt(0, 800);
            this.animator = ofInt2;
            ofInt2.setRepeatCount(-1);
            this.animator.setRepeatMode(1);
            this.animator.setDuration(800L);
            this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdkapi.view.AvatarBorderViewController.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                    if (intValue < 0 || intValue > AvatarBorderViewController.CIRCLE_ANIMATION_DURATION_TIME) {
                        return;
                    }
                    float f = (intValue * 1.0f) / 640.0f;
                    if (AvatarBorderViewController.this.avartarCircleView != null) {
                        AvatarBorderViewController.this.avartarCircleView.setFraction(f);
                    }
                }
            });
            this.animator.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdkapi.view.AvatarBorderViewController.4
                private int count = 0;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    this.count++;
                }
            });
        }
        if (this.animatorSet == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.animatorSet = animatorSet;
            animatorSet.setDuration(800L);
            this.animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdkapi.view.AvatarBorderViewController.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    if (AvatarBorderViewController.this.animator != null) {
                        AvatarBorderViewController.this.animator.cancel();
                    }
                    if (AvatarBorderViewController.this.valueAnimator != null) {
                        AvatarBorderViewController.this.valueAnimator.cancel();
                    }
                    AvatarBorderViewController.this.isRunning = false;
                    AvatarBorderViewController.this.isCircleRunning = false;
                }
            });
        }
    }

    public void endAnimation() {
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.isRunning = false;
            this.isCircleRunning = false;
        }
        this.isIgnoreFollowSkyLiveAnimStartWhenPageNotResume = false;
    }

    public void resetAllStatue() {
        endAnimation();
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        View view = this.liveAvatarView;
        if (view != null) {
            view.removeOnAttachStateChangeListener(this.attachListener);
            this.liveAvatarView.setScaleX(1.0f);
            this.liveAvatarView.setScaleY(1.0f);
        }
    }

    public void setVisibility(int i) {
        if (i == 0) {
            LiveCircleView liveCircleView = this.avartarCircleView;
            if (liveCircleView != null) {
                liveCircleView.setVisibility(0);
            }
            View view = this.liveAvatarView;
            if (view != null) {
                view.setVisibility(0);
                View view2 = this.unliveAvatarView;
                if (view2 == null || this.liveAvatarView == view2) {
                    return;
                }
                view2.setVisibility(8);
                return;
            }
            return;
        }
        LiveCircleView liveCircleView2 = this.avartarCircleView;
        if (liveCircleView2 != null) {
            liveCircleView2.setVisibility(8);
        }
        View view3 = this.liveAvatarView;
        if (view3 != null && view3 != this.unliveAvatarView) {
            view3.setVisibility(8);
        }
        View view4 = this.unliveAvatarView;
        if (view4 != null) {
            view4.setVisibility(0);
        }
    }

    public void setIsFeed(boolean z) {
        this.isFeed = z;
    }

    public void setCanPlayAnimationOpt() {
        this.canPlayAnimation = false;
    }

    public void setCanPlayAnimation(boolean z) {
        this.canPlayAnimation = z;
    }

    public void setIsFollowSkyLiveAnimScene(boolean z) {
        this.isFollowSkyLiveAnimScene = z;
    }

    public static void setIsFollowPageResumed(boolean z) {
        isFollowPageResumed = z;
    }

    public void onFollowSkyLivListAnimationCanPlay() {
        if (this.isIgnoreFollowSkyLiveAnimStartWhenPageNotResume) {
            startAnimation();
            this.isIgnoreFollowSkyLiveAnimStartWhenPageNotResume = false;
        }
    }

    private void createCombineAnimation() {
        if (this.valueAnimator == null) {
            LiveCircleView liveCircleView = this.avartarCircleView;
            if (liveCircleView != null) {
                liveCircleView.isCatonFuncOptEnabled = false;
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 800);
            this.valueAnimator = ofInt;
            ofInt.setRepeatCount(-1);
            this.valueAnimator.setRepeatMode(1);
            this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdkapi.view.AvatarBorderViewController.6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    float f = animatedFraction <= 0.5f ? 1.0f - ((animatedFraction / 0.5f) * 0.12f) : 0.88f + (((animatedFraction - 0.5f) / 0.5f) * 0.12f);
                    if (AvatarBorderViewController.this.liveAvatarView != null) {
                        AvatarBorderViewController.this.liveAvatarView.setScaleX(f);
                        AvatarBorderViewController.this.liveAvatarView.setScaleY(f);
                    }
                    if (animatedFraction > 0.8f || AvatarBorderViewController.this.avartarCircleView == null) {
                        return;
                    }
                    AvatarBorderViewController.this.avartarCircleView.setFraction(animatedFraction / 0.8f);
                }
            });
            this.valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdkapi.view.AvatarBorderViewController.7
                private int count = 0;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    this.count++;
                }
            });
        }
        if (this.animatorSet == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.animatorSet = animatorSet;
            animatorSet.setDuration(800L);
            this.animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdkapi.view.AvatarBorderViewController.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    if (AvatarBorderViewController.this.valueAnimator != null) {
                        AvatarBorderViewController.this.valueAnimator.cancel();
                    }
                    if (AvatarBorderViewController.this.liveAvatarView != null) {
                        AvatarBorderViewController.this.liveAvatarView.setScaleX(1.0f);
                        AvatarBorderViewController.this.liveAvatarView.setScaleY(1.0f);
                    }
                    if (AvatarBorderViewController.this.avartarCircleView != null) {
                        AvatarBorderViewController.this.avartarCircleView.setFraction(0.0f);
                    }
                    AvatarBorderViewController.this.isRunning = false;
                }
            });
        }
    }

    public boolean isAnimating() {
        return this.isRunning || this.isCircleRunning;
    }

    public void startAnimation(ImageView imageView, View view) {
        startAnimation();
    }

    public void endAnimation(ImageView imageView, View view) {
        endAnimation();
    }
}
