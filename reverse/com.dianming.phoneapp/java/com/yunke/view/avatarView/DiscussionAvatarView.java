package com.yunke.view.avatarView;
public class DiscussionAvatarView extends android.view.ViewGroup {
    private int a;
    private float b;
    private android.content.Context c;
    private android.view.LayoutInflater d;
    private boolean e;
    private int f;
    private int g;
    private android.animation.ValueAnimator h;
    private boolean i;
    private boolean j;
    private int k;

    public DiscussionAvatarView(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public DiscussionAvatarView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public DiscussionAvatarView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.f(p1, p2);
        return;
    }

    static bridge synthetic boolean a(com.yunke.view.avatarView.DiscussionAvatarView p0)
    {
        return p0.e;
    }

    static bridge synthetic void b(com.yunke.view.avatarView.DiscussionAvatarView p0, int p1)
    {
        p0.g = p1;
        return;
    }

    private void f(android.content.Context p4, android.util.AttributeSet p5)
    {
        this.c = p4;
        this.d = android.view.LayoutInflater.from(p4);
        android.content.res.TypedArray v5_1 = p4.obtainStyledAttributes(p5, com.yunke.enterprise.R$styleable.DiscussionAvatarView);
        int v0_0 = v5_1.getInteger(com.yunke.enterprise.R$styleable.DiscussionAvatarView_dav_radius, 13);
        this.b = v5_1.getFloat(com.yunke.enterprise.R$styleable.DiscussionAvatarView_dav_space, 1056964608);
        this.f = v5_1.getInteger(com.yunke.enterprise.R$styleable.DiscussionAvatarView_dav_max_count, 6);
        this.e = v5_1.getBoolean(com.yunke.enterprise.R$styleable.DiscussionAvatarView_dav_is_last_complete, 1);
        this.i = v5_1.getBoolean(com.yunke.enterprise.R$styleable.DiscussionAvatarView_dav_is_show_animation, 1);
        int v1_8 = com.yunke.enterprise.R$styleable.DiscussionAvatarView_dav_is_show_frame;
        this.j = v5_1.getBoolean(v1_8, 1);
        this.k = v5_1.getColor(v1_8, -65536);
        this.a = com.yunke.common.utils.h.a(p4, v0_0);
        v5_1.recycle();
        return;
    }

    private void g(android.content.Context p1, String p2, android.widget.ImageView p3)
    {
        ((com.bumptech.glide.l) com.bumptech.glide.b.F(p1).O(p2).L0(new com.yunke.common.e())).p1(p3);
        return;
    }

    private void h(android.content.Context p3, String p4, android.widget.ImageView p5, int p6)
    {
        ((com.bumptech.glide.l) com.bumptech.glide.b.F(p3).O(p4).L0(new com.yunke.common.f(p3, 2, p6))).p1(p5);
        return;
    }

    public void c(String p11)
    {
        if ((this.f > 0) && (!android.text.TextUtils.isEmpty(p11))) {
            com.yunke.view.avatarView.DiscussionAvatarView$b v0_3 = this.h;
            if (v0_3 != null) {
                v0_3.cancel();
            }
            com.yunke.view.avatarView.DiscussionAvatarView$b v0_13 = this.getChildCount();
            android.widget.ImageView v7_1 = ((android.widget.ImageView) this.d.inflate(com.yunke.enterprise.R$layout.item_avatar, this, 0));
            com.yunke.common.h.a().f(this.c, p11, v7_1, this.j, this.k);
            if (!this.e) {
                this.addView(v7_1, 0);
            } else {
                this.addView(v7_1);
            }
            if (v0_13 >= this.f) {
                if (!this.i) {
                    this.g = 0;
                    if (!this.e) {
                        this.removeViewAt((this.getChildCount() - 1));
                    } else {
                        this.removeViewAt(0);
                        return;
                    }
                } else {
                    android.animation.ValueAnimator v11_9;
                    android.animation.ValueAnimator v11_7 = this.getChildCount();
                    if (!this.e) {
                        v11_9 = this.getChildAt((v11_7 - 1));
                    } else {
                        v11_9 = this.getChildAt(0);
                    }
                    com.yunke.view.avatarView.DiscussionAvatarView$b v0_9 = android.animation.ValueAnimator.ofInt(new int[] {0, ((int) (((float) v11_9.getMeasuredWidth()) * this.b))}));
                    this.h = v0_9;
                    v0_9.setDuration(1000);
                    this.h.addUpdateListener(new com.yunke.view.avatarView.DiscussionAvatarView$a(this, v7_1, v11_9));
                    this.h.addListener(new com.yunke.view.avatarView.DiscussionAvatarView$b(this));
                    this.h.start();
                    return;
                }
            }
        }
        return;
    }

    public void d(java.util.ArrayList p11)
    {
        this.removeAllViews();
        if (p11 != null) {
            int v0 = p11.size();
            this.f = v0;
            int v2 = 0;
            while (v2 < v0) {
                android.widget.ImageView v7_1 = ((android.widget.ImageView) this.d.inflate(com.yunke.enterprise.R$layout.item_avatar, this, 0));
                if (!this.e) {
                    com.yunke.common.h.a().f(this.c, ((String) p11.get(((v0 - v2) - 1))), v7_1, this.j, this.k);
                } else {
                    com.yunke.common.h.a().f(this.c, ((String) p11.get(v2)), v7_1, this.j, this.k);
                }
                this.addView(v7_1);
                v2++;
            }
        }
        return;
    }

    public void e(java.util.ArrayList p12)
    {
        this.removeAllViews();
        if (p12 != null) {
            int v0 = p12.size();
            this.f = v0;
            int v2 = 0;
            while (v2 < v0) {
                android.widget.ImageView v7_1 = ((android.widget.ImageView) this.d.inflate(com.yunke.enterprise.R$layout.item_avatar, this, 0));
                if (!this.e) {
                    com.yunke.common.h.a().g(this.c, ((String) p12.get(((v0 - v2) - 1))), v7_1, this.j, this.k, com.yunke.enterprise.R$drawable.ic_round_head);
                } else {
                    com.yunke.common.h.a().g(this.c, ((String) p12.get(v2)), v7_1, this.j, this.k, com.yunke.enterprise.R$drawable.ic_round_head);
                }
                this.addView(v7_1);
                v2++;
            }
        }
        return;
    }

    protected void onLayout(boolean p6, int p7, int p8, int p9, int p10)
    {
        p6 = this.getChildCount();
        int v7_0 = this.g;
        int v8_0 = (- v7_0);
        int v7_3 = (- v7_0);
        p10 = 0;
        while (p10 < p6) {
            float v0_2;
            if (!this.e) {
                v0_2 = this.getChildAt(((p6 - p10) - 1));
            } else {
                v0_2 = this.getChildAt(p10);
            }
            float v1_0 = v0_2.getMeasuredWidth();
            int v2 = v0_2.getMeasuredHeight();
            if (p10 != 0) {
                v7_3 = ((int) (((float) v7_3) + (((float) v1_0) * this.b)));
            } else {
                v7_3 += v1_0;
            }
            v0_2.layout(v8_0, 0, v7_3, v2);
            v8_0 = ((int) (((float) v8_0) + (((float) v1_0) * this.b)));
            p10++;
        }
        return;
    }

    protected void onMeasure(int p12, int p13)
    {
        super.onMeasure(p12, p13);
        int v0 = android.view.View$MeasureSpec.getSize(p13);
        int v1 = android.view.View$MeasureSpec.getMode(p13);
        int v2 = android.view.View$MeasureSpec.getMode(p12);
        int v3 = android.view.View$MeasureSpec.getSize(p12);
        int v4 = this.getChildCount();
        int v5 = 0;
        int v6_0 = 0;
        int v7 = 0;
        while (v5 < v4) {
            int v8_0 = this.getChildAt(v5);
            float v9_0 = v8_0.getLayoutParams();
            float v10_1 = (this.a * 2);
            v9_0.width = v10_1;
            v9_0.height = v10_1;
            v8_0.setLayoutParams(v9_0);
            this.measureChild(v8_0, p12, p13);
            float v9_1 = v8_0.getMeasuredWidth();
            int v8_1 = v8_0.getMeasuredHeight();
            if (v5 < this.f) {
                if (v5 != 0) {
                    v6_0 = ((int) (((float) v6_0) + (((float) v9_1) * this.b)));
                } else {
                    v6_0 += v9_1;
                }
            }
            v7 = Math.max(v7, v8_1);
            v5++;
        }
        if (v2 != 1073741824) {
            v3 = v6_0;
        }
        if (v1 != 1073741824) {
            v0 = v7;
        }
        this.setMeasuredDimension(v3, v0);
        return;
    }

    public void setMaxCount(int p4)
    {
        this.f = p4;
        int v4_1 = this.getChildCount();
        if (v4_1 > this.f) {
            int v1 = 0;
            while (v1 < (v4_1 - this.f)) {
                if (!this.e) {
                    this.removeViewAt((this.getChildCount() - 1));
                } else {
                    this.removeViewAt(0);
                }
                v1++;
            }
        }
        return;
    }
}
