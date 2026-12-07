package com.yunke.common;
public class h {
    private static com.yunke.common.h a;

    private h()
    {
        return;
    }

    public static com.yunke.common.h a()
    {
        if (com.yunke.common.h.a == null) {
            if (com.yunke.common.h.a == null) {
                com.yunke.common.h.a = new com.yunke.common.h();
            }
        }
        return com.yunke.common.h.a;
    }

    private void b(android.content.Context p2, String p3, android.widget.ImageView p4)
    {
        this.c(p2, p3, p4, -1);
        return;
    }

    private void c(android.content.Context p1, String p2, android.widget.ImageView p3, int p4)
    {
        if (p4 <= 0) {
            int v2_1 = com.yunke.enterprise.R$drawable.default_material_head;
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p1).O(p2).L0(new com.yunke.common.e())).x(v2_1)).x0(v2_1)).p1(p3);
            return;
        } else {
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p1).O(p2).L0(new com.yunke.common.e())).x(p4)).x0(p4)).p1(p3);
            return;
        }
    }

    private void d(android.content.Context p1, String p2, android.widget.ImageView p3, int p4)
    {
        this.d(p1, p2, p3, p4);
        return;
    }

    private void e(android.content.Context p3, String p4, android.widget.ImageView p5, int p6, int p7)
    {
        if (p7 <= null) {
            int v4_1 = com.yunke.enterprise.R$drawable.default_material_head;
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p3).O(p4).L0(new com.yunke.common.f(p3, 2, p6))).x(v4_1)).x0(v4_1)).p1(p5);
            return;
        } else {
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p3).O(p4).L0(new com.yunke.common.f(p3, 2, p6))).x(p7)).x0(p7)).p1(p5);
            return;
        }
    }

    public void f(android.content.Context p8, String p9, android.widget.ImageView p10, boolean p11, int p12)
    {
        this.g(p8, p9, p10, p11, p12, -1);
        return;
    }

    public void g(android.content.Context p2, String p3, android.widget.ImageView p4, boolean p5, int p6, int p7)
    {
        if (p2 != null) {
            if (!(p2 instanceof android.app.Activity)) {
                if (p5 == null) {
                    this.c(p2, p3, p4, p7);
                } else {
                    this.e(p2, p3, p4, p6, p7);
                    return;
                }
            } else {
                if (!((android.app.Activity) p2).isDestroyed()) {
                    if (p5 == null) {
                        this.c(p2, p3, p4, p7);
                        return;
                    } else {
                        this.e(p2, p3, p4, p6, p7);
                        return;
                    }
                }
            }
        }
        return;
    }

    public void h(android.content.Context p1, Integer p2, android.widget.ImageView p3)
    {
        com.bumptech.glide.b.F(p1).M(p2).p1(p3);
        return;
    }

    public void i(android.content.Context p1, String p2, android.widget.ImageView p3)
    {
        com.bumptech.glide.b.F(p1).O(p2).p1(p3);
        return;
    }

    public void j(android.content.Context p1, String p2, android.widget.ImageView p3, int p4)
    {
        ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p1).O(p2).x(p4)).x0(p4)).p1(p3);
        return;
    }

    public void k(android.content.Context p1, String p2, android.widget.ImageView p3)
    {
        int v2_1 = com.yunke.enterprise.R$drawable.ic_default_avater;
        ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p1).O(p2).V0(com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.resource.bitmap.p())).x(v2_1)).x0(v2_1)).p1(p3);
        return;
    }

    public void l(android.content.Context p4, String p5, android.widget.ImageView p6)
    {
        int v1_0 = com.yunke.enterprise.R$drawable.default_image;
        com.bumptech.glide.b.F(p4).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().D(4000000)).i()).x(v1_0)).x0(v1_0))).O(p5).p1(p6);
        return;
    }
}
