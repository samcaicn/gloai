package com.yunke.view.avatarView;
 class DiscussionAvatarView$b extends android.animation.AnimatorListenerAdapter {
    final synthetic com.yunke.view.avatarView.DiscussionAvatarView a;

    DiscussionAvatarView$b(com.yunke.view.avatarView.DiscussionAvatarView p1)
    {
        this.a = p1;
        return;
    }

    public void onAnimationEnd(android.animation.Animator p5)
    {
        super.onAnimationEnd(p5);
        com.yunke.view.avatarView.DiscussionAvatarView.b(this.a, 0);
        int v5_5 = this.a.getChildCount();
        boolean v1_1 = 0;
        while (v1_1 < v5_5) {
            this.a.getChildAt(v1_1).setAlpha(1065353216);
            v1_1++;
        }
        if (!com.yunke.view.avatarView.DiscussionAvatarView.a(this.a)) {
            this.a.removeViewAt((v5_5 - 1));
            return;
        } else {
            this.a.removeViewAt(0);
            return;
        }
    }
}
