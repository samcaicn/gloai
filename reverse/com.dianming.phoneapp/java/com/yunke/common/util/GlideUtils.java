package com.yunke.common.util;
public final class GlideUtils {
    public static final com.yunke.common.util.GlideUtils a;

    static GlideUtils()
    {
        com.yunke.common.util.GlideUtils.a = new com.yunke.common.util.GlideUtils();
        return;
    }

    private GlideUtils()
    {
        return;
    }

    public static synthetic void x(com.yunke.common.util.GlideUtils p6, android.content.Context p7, Integer p8, android.widget.ImageView p9, float p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 1;
        }
        p6.t(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic void y(com.yunke.common.util.GlideUtils p7, android.content.Context p8, String p9, android.widget.ImageView p10, float p11, boolean p12, int p13, int p14, Object p15)
    {
        if ((p14 & 16) != 0) {
            p12 = 1;
        }
        p7.w(p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic void z(com.yunke.common.util.GlideUtils p6, android.content.Context p7, String p8, android.widget.ImageView p9, float p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 1;
        }
        p6.v(p7, p8, p9, p10, p11);
        return;
    }

    public final void A(android.content.Context p5, android.net.Uri p6, android.widget.ImageView p7, float p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "imageView");
        if (p6 != null) {
            com.bumptech.glide.request.i v8_2 = new com.bumptech.glide.load.n[1];
            v8_2[0] = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p8), 0, jp.wasabeef.glide.transformations.k$b.a);
            com.bumptech.glide.request.i v8_4 = com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.h(v8_2)).D(100000);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "bitmapTransform(\n       …me((100 * 1000).toLong())");
            com.bumptech.glide.b.F(p5).K(p6).V0(((com.bumptech.glide.request.i) v8_4)).p1(p7);
        }
        return;
    }

    public final void B(android.content.Context p6, String p7, android.widget.ImageView p8, float p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "imageView");
        if (p7 != null) {
            com.bumptech.glide.load.resource.bitmap.n v2_1 = new com.bumptech.glide.load.resource.bitmap.n();
            jp.wasabeef.glide.transformations.k v3_0 = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p9), 0, jp.wasabeef.glide.transformations.k$b.a);
            com.bumptech.glide.request.i v9_3 = new com.bumptech.glide.load.n[2];
            v9_3[0] = v2_1;
            v9_3[1] = v3_0;
            com.bumptech.glide.request.i v9_5 = com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.h(v9_3)).D(100000);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "bitmapTransform(\n       …me((100 * 1000).toLong())");
            com.bumptech.glide.b.F(p6).O(p7).V0(((com.bumptech.glide.request.i) v9_5)).p1(p8);
        }
        return;
    }

    public final void C(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        com.bumptech.glide.b.F(p2).O(p3).E1();
        return;
    }

    public final void a(android.content.Context p2, String p3, com.bumptech.glide.request.h p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "requestListener");
        com.bumptech.glide.b.F(p2).D().y1(p3).U0(p4).E1();
        return;
    }

    public final void b(android.content.Context p2, String p3, kotlin.jvm.functions.Function1 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "success");
        com.bumptech.glide.b.F(p2).u().y1(p3).m1(new com.yunke.common.util.GlideUtils$loadBitmap$1(p4));
        return;
    }

    public final void c(android.content.Context p6, String p7, android.widget.ImageView p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "imageView");
        String v1_3 = new com.bumptech.glide.load.resource.bitmap.n();
        jp.wasabeef.glide.transformations.i v2_0 = new jp.wasabeef.glide.transformations.i();
        com.bumptech.glide.load.n[] v3_1 = new com.bumptech.glide.load.n[2];
        v3_1[0] = v1_3;
        v3_1[1] = v2_0;
        com.bumptech.glide.request.i v0_2 = com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.h(v3_1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "bitmapTransform(\n       …              )\n        )");
        com.bumptech.glide.b.F(p6).O(p7).V0(v0_2).p1(p8);
        return;
    }

    public final void d(android.content.Context p5, String p6, android.widget.ImageView p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "imageView");
        int v1_2 = new com.bumptech.glide.load.resource.bitmap.n();
        jp.wasabeef.glide.transformations.b v2_0 = new jp.wasabeef.glide.transformations.b(p8);
        com.bumptech.glide.request.i v8_2 = new com.bumptech.glide.load.n[2];
        v8_2[0] = v1_2;
        v8_2[1] = v2_0;
        com.bumptech.glide.request.i v8_3 = com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.h(v8_2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "bitmapTransform(\n       …              )\n        )");
        com.bumptech.glide.b.F(p5).O(p6).V0(v8_3).p1(p7);
        return;
    }

    public final void e(android.content.Context p4, String p5, android.widget.ImageView p6, int p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "imageView");
        com.bumptech.glide.load.resource.bitmap.n v1_1 = new com.bumptech.glide.load.resource.bitmap.n();
        jp.wasabeef.glide.transformations.b v2_0 = new jp.wasabeef.glide.transformations.b(p7, p8);
        com.bumptech.glide.request.i v7_2 = new com.bumptech.glide.load.n[2];
        v7_2[0] = v1_1;
        v7_2[1] = v2_0;
        com.bumptech.glide.request.i v7_3 = com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.h(v7_2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "bitmapTransform(\n       …              )\n        )");
        com.bumptech.glide.b.F(p4).O(p5).V0(v7_3).p1(p6);
        return;
    }

    public final void f(android.content.Context p3, int p4, android.widget.ImageView p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imageView");
        com.bumptech.glide.request.i v0_3 = ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).k()).z0(com.bumptech.glide.i.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "RequestOptions()\n       … .priority(Priority.HIGH)");
        com.bumptech.glide.b.F(p3).M(Integer.valueOf(p4)).V0(((com.bumptech.glide.request.i) v0_3)).p1(p5);
        return;
    }

    public final void g(android.content.Context p3, android.net.Uri p4, android.widget.ImageView p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "uri");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imageView");
        com.bumptech.glide.request.i v0_4 = ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).k()).z0(com.bumptech.glide.i.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "RequestOptions()\n       … .priority(Priority.HIGH)");
        com.bumptech.glide.b.F(p3).K(p4).V0(((com.bumptech.glide.request.i) v0_4)).p1(p5);
        return;
    }

    public final void h(android.content.Context p3, String p4, android.widget.ImageView p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imageView");
        com.bumptech.glide.request.i v0_4 = ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).k()).z0(com.bumptech.glide.i.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "RequestOptions()\n       … .priority(Priority.HIGH)");
        com.bumptech.glide.b.F(p3).O(p4).V0(((com.bumptech.glide.request.i) v0_4)).p1(p5);
        return;
    }

    public final void i(android.content.Context p4, String p5, android.widget.ImageView p6, float p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "imageView");
        com.bumptech.glide.load.resource.bitmap.n v1_1 = new com.bumptech.glide.load.resource.bitmap.n();
        jp.wasabeef.glide.transformations.f v2_0 = new jp.wasabeef.glide.transformations.f(com.blankj.utilcode.util.k1.b(p7), p8);
        com.bumptech.glide.request.i v7_3 = new com.bumptech.glide.load.n[2];
        v7_3[0] = v1_1;
        v7_3[1] = v2_0;
        com.bumptech.glide.request.i v7_4 = com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.h(v7_3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "bitmapTransform(\n       …              )\n        )");
        com.bumptech.glide.b.F(p4).O(p5).V0(v7_4).p1(p6);
        return;
    }

    public final void j(android.content.Context p2, int p3, android.widget.ImageView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imageView");
        com.bumptech.glide.b.F(p2).M(Integer.valueOf(p3)).V0(new com.bumptech.glide.request.i()).r1(new com.yunke.common.util.GlideUtils$loadGif$2()).p1(p4);
        return;
    }

    public final void k(android.content.Context p2, String p3, android.widget.ImageView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imageView");
        com.bumptech.glide.b.F(p2).O(p3).V0(new com.bumptech.glide.request.i()).r1(new com.yunke.common.util.GlideUtils$loadGif$1()).p1(p4);
        return;
    }

    public final void l(android.content.Context p2, android.net.Uri p3, android.widget.ImageView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "uri");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imageView");
        com.bumptech.glide.b.F(p2).K(p3).V0(new com.bumptech.glide.request.i()).p1(p4);
        return;
    }

    public final void m(android.content.Context p2, String p3, android.widget.ImageView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imageView");
        com.bumptech.glide.b.F(p2).O(p3).V0(new com.bumptech.glide.request.i()).p1(p4);
        return;
    }

    public final void n(android.content.Context p2, int p3, android.widget.ImageView p4, int p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imageView");
        com.bumptech.glide.request.i v5_1 = ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().w0(p5, p6)).z0(com.bumptech.glide.i.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "RequestOptions()\n       … .priority(Priority.HIGH)");
        com.bumptech.glide.b.F(p2).M(Integer.valueOf(p3)).V0(((com.bumptech.glide.request.i) v5_1)).p1(p4);
        return;
    }

    public final void o(android.content.Context p2, String p3, android.widget.ImageView p4, int p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imageView");
        com.bumptech.glide.request.i v5_2 = ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().w0(p5, p6)).z0(com.bumptech.glide.i.b);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "RequestOptions()\n       … .priority(Priority.HIGH)");
        com.bumptech.glide.b.F(p2).O(p3).V0(((com.bumptech.glide.request.i) v5_2)).p1(p4);
        return;
    }

    public final void p(android.content.Context p3, String p4, android.widget.ImageView p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imageView");
        com.bumptech.glide.request.i v0_1 = new com.bumptech.glide.request.i().I0(1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "RequestOptions()\n       …   .skipMemoryCache(true)");
        com.bumptech.glide.b.F(p3).O(p4).V0(((com.bumptech.glide.request.i) v0_1)).p1(p5);
        return;
    }

    public final void q(android.content.Context p2, int p3, android.widget.ImageView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imageView");
        com.bumptech.glide.b.F(p2).M(Integer.valueOf(p3)).V0(new com.bumptech.glide.request.i()).p1(p4);
        return;
    }

    public final void r(android.content.Context p6, android.net.Uri p7, android.widget.ImageView p8, float p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "imageView");
        if (p7 != null) {
            com.bumptech.glide.load.resource.bitmap.n v2_1 = new com.bumptech.glide.load.resource.bitmap.n();
            jp.wasabeef.glide.transformations.k v3_0 = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p9), 0, jp.wasabeef.glide.transformations.k$b.a);
            com.bumptech.glide.request.i v9_3 = new com.bumptech.glide.load.n[2];
            v9_3[0] = v2_1;
            v9_3[1] = v3_0;
            com.bumptech.glide.request.i v9_4 = com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.h(v9_3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "bitmapTransform(\n       …          )\n            )");
            com.bumptech.glide.b.F(p6).K(p7).V0(v9_4).p1(p8);
        }
        return;
    }

    public final void s(android.content.Context p6, String p7, android.widget.ImageView p8, float p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "imageView");
        if (p7 != null) {
            com.bumptech.glide.load.resource.bitmap.n v2_1 = new com.bumptech.glide.load.resource.bitmap.n();
            jp.wasabeef.glide.transformations.k v3_0 = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p9), 0, jp.wasabeef.glide.transformations.k$b.a);
            com.bumptech.glide.request.i v9_3 = new com.bumptech.glide.load.n[2];
            v9_3[0] = v2_1;
            v9_3[1] = v3_0;
            com.bumptech.glide.request.i v9_4 = com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.h(v9_3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "bitmapTransform(\n       …          )\n            )");
            com.bumptech.glide.b.F(p6).O(p7).V0(v9_4).p1(p8);
        }
        return;
    }

    public final void t(android.content.Context p6, Integer p7, android.widget.ImageView p8, float p9, boolean p10)
    {
        com.bumptech.glide.load.h v10_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "imageView");
        if (p10 == null) {
            com.bumptech.glide.load.n[] v9_2 = new com.bumptech.glide.load.n[1];
            v9_2[0] = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p9), 0, jp.wasabeef.glide.transformations.k$b.a);
            v10_1 = new com.bumptech.glide.load.h(v9_2);
        } else {
            jp.wasabeef.glide.transformations.k v2_2 = new com.bumptech.glide.load.resource.bitmap.n();
            jp.wasabeef.glide.transformations.k$b v3_2 = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p9), 0, jp.wasabeef.glide.transformations.k$b.a);
            com.bumptech.glide.load.n[] v9_5 = new com.bumptech.glide.load.n[2];
            v9_5[0] = v2_2;
            v9_5[1] = v3_2;
            v10_1 = new com.bumptech.glide.load.h(v9_5);
        }
        if (p7 != null) {
            com.bumptech.glide.request.i v7_1 = com.yunke.enterprise.R$drawable.default_image;
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p6).v().w1(p7).x(v7_1)).x0(v7_1)).V0(com.bumptech.glide.request.i.U0(v10_1)).p1(p8);
        }
        return;
    }

    public final void u(android.content.Context p5, String p6, android.widget.ImageView p7, float p8, jp.wasabeef.glide.transformations.k$b p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "imageView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "type");
        com.bumptech.glide.load.resource.bitmap.n v1_0 = new com.bumptech.glide.load.resource.bitmap.n();
        jp.wasabeef.glide.transformations.k v2_1 = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p8), 0, p9);
        com.bumptech.glide.request.i v8_3 = new com.bumptech.glide.load.n[2];
        v8_3[0] = v1_0;
        v8_3[1] = v2_1;
        com.bumptech.glide.request.i v8_4 = com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.h(v8_3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "bitmapTransform(\n       …              )\n        )");
        com.bumptech.glide.b.F(p5).O(p6).V0(v8_4).p1(p7);
        return;
    }

    public final void v(android.content.Context p6, String p7, android.widget.ImageView p8, float p9, boolean p10)
    {
        com.bumptech.glide.load.h v10_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "imageView");
        if (p10 == null) {
            com.bumptech.glide.load.n[] v9_2 = new com.bumptech.glide.load.n[1];
            v9_2[0] = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p9), 0, jp.wasabeef.glide.transformations.k$b.a);
            v10_1 = new com.bumptech.glide.load.h(v9_2);
        } else {
            jp.wasabeef.glide.transformations.k v2_2 = new com.bumptech.glide.load.resource.bitmap.n();
            jp.wasabeef.glide.transformations.k$b v3_2 = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p9), 0, jp.wasabeef.glide.transformations.k$b.a);
            com.bumptech.glide.load.n[] v9_5 = new com.bumptech.glide.load.n[2];
            v9_5[0] = v2_2;
            v9_5[1] = v3_2;
            v10_1 = new com.bumptech.glide.load.h(v9_5);
        }
        if (p7 != null) {
            com.bumptech.glide.request.i v7_1 = com.yunke.enterprise.R$drawable.default_image;
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p6).O(p7).x(v7_1)).x0(v7_1)).V0(com.bumptech.glide.request.i.U0(v10_1)).p1(p8);
        }
        return;
    }

    public final void w(android.content.Context p6, String p7, android.widget.ImageView p8, float p9, boolean p10, int p11)
    {
        com.bumptech.glide.load.h v10_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "imageView");
        if (p10 == null) {
            com.bumptech.glide.load.n[] v9_2 = new com.bumptech.glide.load.n[1];
            v9_2[0] = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p9), 0, jp.wasabeef.glide.transformations.k$b.a);
            v10_1 = new com.bumptech.glide.load.h(v9_2);
        } else {
            jp.wasabeef.glide.transformations.k v2_2 = new com.bumptech.glide.load.resource.bitmap.n();
            jp.wasabeef.glide.transformations.k$b v3_2 = new jp.wasabeef.glide.transformations.k(com.blankj.utilcode.util.k1.b(p9), 0, jp.wasabeef.glide.transformations.k$b.a);
            com.bumptech.glide.load.n[] v9_5 = new com.bumptech.glide.load.n[2];
            v9_5[0] = v2_2;
            v9_5[1] = v3_2;
            v10_1 = new com.bumptech.glide.load.h(v9_5);
        }
        if (p7 != null) {
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p6).v().y1(p7).x(p11)).x0(p11)).V0(com.bumptech.glide.request.i.U0(v10_1)).p1(p8);
        }
        return;
    }
}
