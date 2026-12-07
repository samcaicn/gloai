package com.yunke.material.tools.photo;
 class LookPhoto3Activity$a implements com.github.chrisbanes.photoview.k {
    final synthetic com.yunke.material.tools.photo.LookPhoto3Activity a;

    LookPhoto3Activity$a(com.yunke.material.tools.photo.LookPhoto3Activity p1)
    {
        this.a = p1;
        return;
    }

    public void onViewTap(android.view.View p1, float p2, float p3)
    {
        com.yunke.material.tools.photo.SmoothImageView v1_0 = this.a;
        v1_0.b.setBackgroundColor(v1_0.getResources().getColor(com.yunke.helper.material.R$color.colorsh));
        com.yunke.material.tools.photo.LookPhoto3Activity.T(this.a).setVisibility(8);
        com.yunke.material.tools.photo.LookPhoto3Activity.R(this.a).setVisibility(8);
        com.yunke.material.tools.photo.LookPhoto3Activity.Q(this.a).setVisibility(0);
        com.yunke.material.tools.photo.LookPhoto3Activity.Q(this.a).k();
        return;
    }
}
