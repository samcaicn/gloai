package com.yunke.helper.ui.wxcontacts.adapter;
public final class AddressBookLabelEditAdapter$startAnimation$1 implements android.view.animation.Animation$AnimationListener {
    final synthetic android.view.ViewGroup a;
    final synthetic android.widget.ImageView b;
    final synthetic android.view.View c;

    AddressBookLabelEditAdapter$startAnimation$1(android.view.ViewGroup p1, android.widget.ImageView p2, android.view.View p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        this.a.removeView(this.b);
        if (this.c.getVisibility() != 0) {
            this.c.setVisibility(0);
        }
        return;
    }

    public void onAnimationRepeat(android.view.animation.Animation p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        return;
    }

    public void onAnimationStart(android.view.animation.Animation p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        return;
    }
}
