package com.yunke.helper.ui;
public class WindowLookPhoto extends android.widget.FrameLayout {
    private android.widget.ImageView a;
    private android.widget.ImageView b;
    private android.view.View c;

    public WindowLookPhoto(android.content.Context p1)
    {
        super(p1);
        super.f(p1);
        return;
    }

    public static synthetic void a(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_look_photo");
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.WindowLookPhoto p1, com.yunke.common.net.entity.material.ImageViewLocationEntity p2, int p3, int p4, int p5, int p6, android.animation.ValueAnimator p7)
    {
        p1.getClass();
        float v7_1 = p7.getAnimatedFraction();
        float v0_2 = (((float) p2.getX()) + (((float) p3) * v7_1));
        Float v3_3 = (((float) p2.getY()) + (((float) p4) * v7_1));
        p1.a.setX(v0_2);
        p1.a.setY(v3_3);
        Integer v4_9 = ((int) ((((float) p2.getWidth()) + (((float) p5) * v7_1)) + 1056964608));
        String v2_5 = ((int) ((((float) p2.getHeight()) + (((float) p6) * v7_1)) + 1056964608));
        android.view.View v5_5 = p1.a.getLayoutParams();
        v5_5.width = v4_9;
        v5_5.height = v2_5;
        p1.a.setLayoutParams(v5_5);
        p1.c.setAlpha(v7_1);
        p1.setAlpha(v7_1);
        String.format("%s %s %s %S", new Object[] {Float.valueOf(v0_2), Float.valueOf(v3_3), Integer.valueOf(v4_9), Integer.valueOf(v2_5)}));
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.WindowLookPhoto p1, android.animation.ValueAnimator p2)
    {
        p1.getClass();
        p1.setAlpha((1065353216 - p2.getAnimatedFraction()));
        return;
    }

    static bridge synthetic android.widget.ImageView d(com.yunke.helper.ui.WindowLookPhoto p0)
    {
        return p0.b;
    }

    static synthetic void e(com.yunke.helper.ui.WindowLookPhoto p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void f(android.content.Context p2)
    {
        android.view.LayoutInflater.from(p2).inflate(2131560542, this);
        this.a = ((android.widget.ImageView) this.findViewById(2131363392));
        this.b = ((android.widget.ImageView) this.findViewById(2131363708));
        this.c = this.findViewById(2131366344);
        this.b.setOnClickListener(new com.yunke.helper.ui.n9());
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.setVisibility(0);
        return;
    }

    public void setVisibility(int p13)
    {
        if (p13 != null) {
            this.b.setVisibility(8);
            int v4_12 = new android.animation.ValueAnimator();
            v4_12.setIntValues(new int[] {0, 1}));
            v4_12.setDuration(200);
            v4_12.setInterpolator(new android.view.animation.DecelerateInterpolator());
            v4_12.addUpdateListener(new com.yunke.helper.ui.p9(this));
            v4_12.addListener(new com.yunke.helper.ui.WindowLookPhoto$2(this, p13));
            v4_12.start();
            return;
        } else {
            int v4_1 = com.yunke.common.utils.b0.h("json_browser_photo_entity", "");
            if (!android.text.TextUtils.isEmpty(v4_1)) {
                com.yunke.common.net.entity.material.ImageViewLocationEntity v7_1 = ((com.yunke.common.net.entity.material.ImageViewLocationEntity) new com.google.gson.Gson().fromJson(v4_1, com.yunke.common.net.entity.material.ImageViewLocationEntity));
                this.a.setX(((float) v7_1.getX()));
                this.a.setY(((float) v7_1.getY()));
                int v4_7 = this.a.getLayoutParams();
                v4_7.width = v7_1.getWidth();
                v4_7.height = v7_1.getHeight();
                this.a.setLayoutParams(v4_7);
                com.yunke.common.h.a().i(this.getContext(), v7_1.getUrl(), this.a);
                super.setVisibility(p13);
                int v8_1 = (- v7_1.getX());
                int v9 = (- v7_1.getY());
                int v10 = (com.yunke.common.utils.e0.c(this.getContext()) - v7_1.getWidth());
                int v11 = (com.yunke.common.utils.e0.b(this.getContext()) - v7_1.getHeight());
                android.animation.ValueAnimator v13_9 = new android.animation.ValueAnimator();
                v13_9.setIntValues(new int[] {0, 1}));
                v13_9.setDuration(200);
                v13_9.setInterpolator(new android.view.animation.AccelerateInterpolator());
                v13_9.addUpdateListener(new com.yunke.helper.ui.o9(this, v7_1, v8_1, v9, v10, v11));
                v13_9.addListener(new com.yunke.helper.ui.WindowLookPhoto$1(this, v7_1));
                v13_9.start();
                return;
            } else {
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_look_photo");
                return;
            }
        }
    }
}
