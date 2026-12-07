package com.yunke.view.avatarView;
 class DiscussionAvatarView$a implements android.animation.ValueAnimator$AnimatorUpdateListener {
    final synthetic android.widget.ImageView a;
    final synthetic android.view.View b;
    final synthetic com.yunke.view.avatarView.DiscussionAvatarView c;

    DiscussionAvatarView$a(com.yunke.view.avatarView.DiscussionAvatarView p1, android.widget.ImageView p2, android.view.View p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator p5)
    {
        com.yunke.view.avatarView.DiscussionAvatarView.b(this.c, ((Integer) p5.getAnimatedValue()).intValue());
        com.yunke.view.avatarView.DiscussionAvatarView v5_2 = (((float) p5.getCurrentPlayTime()) / ((float) p5.getDuration()));
        this.a.setAlpha(v5_2);
        this.b.setAlpha((1065353216 - v5_2));
        this.c.requestLayout();
        return;
    }
}
