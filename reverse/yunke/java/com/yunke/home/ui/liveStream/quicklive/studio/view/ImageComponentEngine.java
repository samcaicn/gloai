package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class ImageComponentEngine extends com.yunke.home.ui.liveStream.quicklive.studio.view.a {
    public final String e;
    public final boolean f;
    public int g;
    public final android.os.Handler h;
    public Runnable i;
    public j4.l j;
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog k;

    public ImageComponentEngine(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2, com.lansosdk.box.LSOLayerRender p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layerRender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imagePath");
        super(p2, p3);
        super.e = p4;
        super.f = p5;
        super.h = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static final void B(com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p4, com.yunke.api.studio.model.BaseComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$comp");
        try {
            p4.C();
            p4.P();
            p4.j();
            timber.log.Timber$a v1_0 = p4.g().T1();
            Exception v4_1 = p4.d();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
            v1_0.k0(v4_1, p5);
            timber.log.Timber$a v1_1 = p5.getId();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("Component deleted: ");
            v2_1.append(v1_1);
            StringBuilder v2_2 = new Object[0];
            timber.log.Timber.a.a(v2_1.toString(), v2_2);
            return;
        } catch (Exception v4_3) {
            String v5_1 = p5.getId();
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("Failed to delete component: ");
            v2_4.append(v5_1);
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.f(v4_3, v2_4.toString(), v0_3);
            return;
        }
    }

    public static final void E(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$imagePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$localPath");
        java.io.InputStream v5_8 = new java.net.URL(p5).openConnection();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_8, "null cannot be cast to non-null type java.net.HttpURLConnection");
        java.io.InputStream v5_1 = ((java.net.HttpURLConnection) v5_8);
        v5_1.setConnectTimeout(10000);
        v5_1.setReadTimeout(30000);
        if (v5_1.getResponseCode() != 200) {
            java.io.InputStream v5_2 = v5_1.getResponseCode();
            Throwable v6_2 = new StringBuilder();
            v6_2.append("download fail HTTP ");
            v6_2.append(v5_2);
            android.util.Log.e("IMG_FIX", v6_2.toString());
            return;
        } else {
            Throwable v1_7 = new java.io.File(p6);
            Throwable v6_3 = v1_7.getParentFile();
            if (v6_3 != null) {
                v6_3.mkdirs();
            }
            java.io.InputStream v5_4 = v5_1.getInputStream();
            try {
                Throwable v6_5 = new java.io.FileOutputStream(v1_7);
                try {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
                    kotlin.io.a.b(v5_4, v6_5, 0, 2, 0);
                } catch (Throwable v1_8) {
                    try {
                        throw v1_8;
                    } catch (Throwable v2_2) {
                        kotlin.io.b.a(v6_5, v1_8);
                        throw v2_2;
                    }
                }
                kotlin.io.b.a(v6_5, 0);
                kotlin.io.b.a(v5_4, 0);
                v1_7.length();
                return;
            } catch (Throwable v6_6) {
                try {
                    throw v6_6;
                } catch (Throwable v1_10) {
                    kotlin.io.b.a(v5_4, v6_6);
                    throw v1_10;
                }
            }
        }
    }

    public static final void O(com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p4, java.util.List p5, com.yunke.api.studio.model.ImageComponent p6, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$imagePaths");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$component");
        Object[] v0_1 = ((p4.g + 1) % p5.size());
        p4.g = v0_1;
        android.os.Handler v5_1 = p5.get(v0_1);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Switching to image[");
        v2_1.append(v0_1);
        v2_1.append("]: ");
        v2_1.append(v5_1);
        Object[] v0_5 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v0_5);
        p4.Q();
        if (p6.isAutoSwitch()) {
            android.os.Handler v5_4 = p4.h;
            Runnable v4_1 = p4.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
            v5_4.postDelayed(v4_1, p7);
        }
        return;
    }

    public static synthetic void p(com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p0, java.util.List p1, com.yunke.api.studio.model.ImageComponent p2, long p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine.O(p0, p1, p2, p3);
        return;
    }

    public static synthetic void q(com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p0, com.yunke.api.studio.model.BaseComponent p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine.B(p0, p1);
        return;
    }

    public static synthetic void r(String p0, String p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine.E(p0, p1);
        return;
    }

    public static final synthetic void s(com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void t(com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p0, com.luck.picture.lib.entity.LocalMedia p1)
    {
        p0.J(p1);
        return;
    }

    public static final synthetic void u(com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog p1)
    {
        p0.k = p1;
        return;
    }

    public final void A()
    {
        com.yunke.api.studio.model.BaseComponent v0 = this.c();
        if (v0 != null) {
            this.h.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.m(this, v0));
            return;
        } else {
            return;
        }
    }

    public void C()
    {
        Object[] v0_0 = this.k;
        if (v0_0 != null) {
            v0_0.p();
        }
        this.k = 0;
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a("Image edit dialog dismissed", v0_3);
        return;
    }

    public final String D(String p4)
    {
        if (kotlin.text.t.F(p4, "http", 0, 2, 0)) {
            String v3_1 = com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p4);
            if (!new java.io.File(v3_1).exists()) {
                Thread v0_6 = new Thread(new com.yunke.home.ui.liveStream.quicklive.studio.view.l(p4, v3_1));
                v0_6.start();
                v0_6.join(5000);
                return v3_1;
            } else {
                return v3_1;
            }
        } else {
            return p4;
        }
    }

    public final int F()
    {
        return this.g;
    }

    public final kotlin.Pair G(String p6)
    {
        Integer v1 = Integer.valueOf(0);
        try {
            kotlin.Pair v5_5 = this.D(p6);
            timber.log.Timber$a v6_5 = new android.graphics.BitmapFactory$Options();
            v6_5.inJustDecodeBounds = 1;
            android.graphics.BitmapFactory.decodeFile(v5_5, v6_5);
            kotlin.Pair v5_1 = v6_5.outWidth;
            timber.log.Timber$a v6_1 = v6_5.outHeight;
            String v3_1 = new StringBuilder();
            v3_1.append("Image size: ");
            v3_1.append(v5_1);
            v3_1.append("x");
            v3_1.append(v6_1);
            Object[] v4_2 = new Object[0];
            timber.log.Timber.a.a(v3_1.toString(), v4_2);
            return new kotlin.Pair(Integer.valueOf(v5_1), Integer.valueOf(v6_1));
        } catch (kotlin.Pair v5_3) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.f(v5_3, "Failed to get image size", v0_1);
            kotlin.Pair v5_4 = new kotlin.Pair;
            v5_4(v1, v1);
            return v5_4;
        }
    }

    public void H()
    {
        String v3_1 = this.e;
        Object[] v1_2 = new StringBuilder();
        v1_2.append("ImageComponentEngine init with path: ");
        v1_2.append(v3_1);
        Object[] v1_0 = new Object[0];
        timber.log.Timber.a.a(v1_2.toString(), v1_0);
        return;
    }

    public final void I()
    {
        boolean v0_1;
        boolean v0_0 = this.c();
        if (!(v0_0 instanceof com.yunke.api.studio.model.ImageComponent)) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.api.studio.model.ImageComponent) v0_0);
        }
        if (v0_1) {
            boolean v0_2 = v0_1.isGif();
            j1.f.c(this.g()).e(k1.d.c()).h(1).c(0).a(0).b(v0_2).d(1).g(l2.a.g()).forResult(new com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine$onAddImage$1(v0_2, this));
        }
        return;
    }

    public final void J(com.luck.picture.lib.entity.LocalMedia p4)
    {
        java.util.List v0_1;
        java.util.List v0_0 = this.c();
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog v2_1 = 0;
        if (!(v0_0 instanceof com.yunke.api.studio.model.ImageComponent)) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.api.studio.model.ImageComponent) v0_0);
        }
        if (v0_1 != null) {
            java.util.List v0_2 = v0_1.getImagePathList();
            boolean v4_1 = p4.getRealPath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getRealPath(...)");
            v0_2.add(v4_1);
            this.T();
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog v3_1 = this.k;
            if ((v3_1 instanceof com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog)) {
                v2_1 = ((com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog) v3_1);
            }
            if (v2_1 != null) {
                v2_1.n0();
            }
        }
        return;
    }

    public final void K()
    {
        timber.log.Timber$a v0_4;
        timber.log.Timber$a v0_0 = this.c();
        if (!(v0_0 instanceof com.yunke.api.studio.model.ImageComponent)) {
            v0_4 = 0;
        } else {
            v0_4 = ((com.yunke.api.studio.model.ImageComponent) v0_0);
        }
        if (v0_4 != null) {
            String v1_5 = this.d();
            if (v1_5 != null) {
                Object[] v2_4 = ((((v0_4.getRotation() - 1119092736) % int v3_1) + 1135869952) % 1135869952);
                v0_4.setRotation(v2_4);
                try {
                    v1_5.setRotation(v2_4);
                    this.i().requestRender();
                    this.g().a2().R(v0_4);
                    timber.log.Timber$a v0_2 = new StringBuilder();
                    v0_2.append("Rotated left 90°, new rotation=");
                    v0_2.append(v2_4);
                    String v1_3 = new Object[0];
                    timber.log.Timber.a.a(v0_2.toString(), v1_3);
                    return;
                } catch (Exception v4_4) {
                    Object[] v2_5 = new Object[0];
                    timber.log.Timber.a.t(v4_4, "Failed to rotate layer left 90°", v2_5);
                    return;
                }
            }
        }
        return;
    }

    public final void L(com.yunke.api.studio.model.ImageComponent p1, com.LanSongSDK.box.LSOCamLayer p2, float p3, float p4)
    {
        p1.saveCurrentSizeAndPosition();
        p1.setWidth(p3);
        p1.setHeight(p4);
        p1.setX(0);
        p1.setY(0);
        p1.setFullScreen(1);
        p2.setScaledValue(p3, p4);
        p2.setPosition((p3 / ((float) 2)), (p4 / ((float) 2)));
        String v1_3 = new StringBuilder();
        v1_3.append("Set full screen: size=(");
        v1_3.append(p3);
        v1_3.append(" x ");
        v1_3.append(p4);
        v1_3.append(")");
        Object[] v2_5 = new Object[0];
        timber.log.Timber.a.a(v1_3.toString(), v2_5);
        return;
    }

    public final void M(boolean p8)
    {
        String v1_0 = this.d();
        if (v1_0 != null) {
            Object[] v0_6;
            Object[] v0_5 = this.c();
            if (!(v0_5 instanceof com.yunke.api.studio.model.ImageComponent)) {
                v0_6 = 0;
            } else {
                v0_6 = ((com.yunke.api.studio.model.ImageComponent) v0_5);
            }
            if (v0_6 != null) {
                v0_6.setGreenMattingEnabled(p8);
                this.g().a2().R(v0_6);
            }
            com.yunke.home.ui.liveStream.quicklive.studio.view.a.b(this, v1_0, 0, Boolean.valueOf(p8), 0, 10, 0);
            Object[] v0_2 = new StringBuilder();
            v0_2.append("Green matting set to: ");
            v0_2.append(p8);
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.a(v0_2.toString(), v0_4);
            return;
        } else {
            return;
        }
    }

    public final void N(com.yunke.api.studio.model.ImageComponent p7)
    {
        this.P();
        java.util.List v2 = p7.getAllImagePaths();
        if (v2.size() > 1) {
            long v4 = kotlin.ranges.a.e(p7.getSwitchInterval(), 500);
            Object[] v0_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.k(this, v2, p7, v4);
            this.i = v0_1;
            timber.log.Timber$a v6_1 = this.h;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v6_1.postDelayed(v0_1, v4);
            String v7_2 = new StringBuilder();
            v7_2.append("Image switching started, interval: ");
            v7_2.append(v4);
            v7_2.append("ms");
            Object[] v0_5 = new Object[0];
            timber.log.Timber.a.a(v7_2.toString(), v0_5);
            return;
        } else {
            return;
        }
    }

    public final void P()
    {
        Object[] v0_0 = this.i;
        if (v0_0 != null) {
            this.h.removeCallbacks(v0_0);
            this.i = 0;
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.a("Image switching stopped", v0_3);
        }
        return;
    }

    public final void Q()
    {
        timber.log.Timber$a v0_0 = this.d();
        if (v0_0 != null) {
            android.graphics.Bitmap v1_6;
            android.graphics.Bitmap v1_5 = this.c();
            if (!(v1_5 instanceof com.yunke.api.studio.model.ImageComponent)) {
                v1_6 = 0;
            } else {
                v1_6 = ((com.yunke.api.studio.model.ImageComponent) v1_5);
            }
            if (v1_6 != null) {
                android.graphics.Bitmap v1_0 = v1_6.getAllImagePaths();
                if (this.g >= v1_0.size()) {
                    this.g = 0;
                }
                android.graphics.Bitmap v1_2 = ((String) v1_0.get(this.g));
                try {
                    if (com.yunke.base.utils.u.a.a(v1_2)) {
                        v1_2 = com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v1_2);
                    }
                } catch (com.lansosdk.box.LSOLayerRender v7_1) {
                    timber.log.Timber.a.s(v7_1);
                }
                android.graphics.Bitmap v1_4 = android.graphics.BitmapFactory.decodeFile(this.D(v1_2));
                String v3_3 = this.g;
                Object[] v5_1 = new StringBuilder();
                v5_1.append("switchImage: ");
                v5_1.append(v3_3);
                Object[] v5_2 = new Object[0];
                timber.log.Timber.a.a(v5_1.toString(), v5_2);
                v0_0.switchBitmap(v1_4, 0);
                this.i().requestRender();
                return;
            }
        }
        return;
    }

    public final void R(int p4)
    {
        Object[] v0_4;
        Object[] v0_0 = this.c();
        if (!(v0_0 instanceof com.yunke.api.studio.model.ImageComponent)) {
            v0_4 = 0;
        } else {
            v0_4 = ((com.yunke.api.studio.model.ImageComponent) v0_0);
        }
        if (v0_4 != null) {
            StringBuilder v1_3 = v0_4.getAllImagePaths();
            if ((p4) && (p4 < v1_3.size())) {
                this.P();
                this.g = p4;
                this.Q();
                if ((v0_4.isMultiImageMode()) && (v0_4.isAutoSwitch())) {
                    this.N(v0_4);
                }
            } else {
                Object[] v0_1 = v1_3.size();
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("Invalid image index: ");
                v1_2.append(p4);
                v1_2.append(", total: ");
                v1_2.append(v0_1);
                Object[] v0_3 = new Object[0];
                timber.log.Timber.a.r(v1_2.toString(), v0_3);
                return;
            }
        }
        return;
    }

    public final void S()
    {
        String v0_2;
        String v0_0 = this.c();
        if (!(v0_0 instanceof com.yunke.api.studio.model.ImageComponent)) {
            v0_2 = 0;
        } else {
            v0_2 = ((com.yunke.api.studio.model.ImageComponent) v0_0);
        }
        if (v0_2 != null) {
            Object[] v1_6 = this.d();
            if (v1_6 != null) {
                String v2_2 = ((float) this.g().U1());
                float v3_2 = ((float) this.g().S1());
                if (!v0_2.isFullScreen()) {
                    this.L(v0_2, v1_6, v2_2, v3_2);
                } else {
                    this.y(v0_2, v1_6, v2_2, v3_2);
                }
                this.i().requestRender();
                this.g().a2().R(v0_2);
                String v0_3 = v0_2.isFullScreen();
                Object[] v1_4 = new StringBuilder();
                v1_4.append("Full screen toggled: ");
                v1_4.append(v0_3);
                Object[] v1_5 = new Object[0];
                timber.log.Timber.a.a(v1_4.toString(), v1_5);
                return;
            }
        }
        return;
    }

    public final void T()
    {
        int v0_1;
        int v0_0 = this.c();
        if (!(v0_0 instanceof com.yunke.api.studio.model.ImageComponent)) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.api.studio.model.ImageComponent) v0_0);
        }
        if (v0_1 != 0) {
            this.P();
            if ((v0_1.isMultiImageMode()) && (v0_1.isAutoSwitch())) {
                this.N(v0_1);
            }
        }
        return;
    }

    public void j()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("ImageComponentEngine release", v1_1);
        this.P();
        this.j = 0;
        this.k = 0;
        return;
    }

    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog n()
    {
        int v5;
        Object[] v0_0 = this.c();
        if (!(v0_0 instanceof com.yunke.api.studio.model.ImageComponent)) {
            v5 = 0;
        } else {
            v5 = ((com.yunke.api.studio.model.ImageComponent) v0_0);
        }
        if (v5 != 0) {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog v3_1 = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog(this.f(), v5, this, new com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine$showEditDialog$dialog$1(this), new com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine$showEditDialog$dialog$2(this, v5));
            this.k = v3_1;
            timber.log.Timber$a v9_1 = new y1.a$a;
            v9_1(this.f());
            v9_1.p(Boolean.FALSE).k(0).n(1).s(new com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine$b(this)).d(v3_1).J();
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.a("Image edit dialog shown", v0_1);
            return v3_1;
        } else {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.r("ImageComponent is null, cannot show edit dialog", v0_2);
            return 0;
        }
    }

    public void o(boolean p1)
    {
        super.o(p1);
        if (!p1) {
            this.P();
            return;
        } else {
            this.T();
            return;
        }
    }

    public final void v(com.yunke.api.studio.model.ImageComponent p10, int p11, j4.l p12)
    {
        timber.log.Timber$a v0_0 = p10.getAllImagePaths();
        if ((p11 >= null) && (p11 < v0_0.size())) {
            String v8 = this.D(((String) v0_0.get(p11)));
            timber.log.Timber$a v0_2 = v8.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "toLowerCase(...)");
            boolean v6 = kotlin.text.t.t(v0_2, ".gif", 0, 2, 0);
            com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine$a v2_3 = new StringBuilder();
            v2_3.append("Adding image layer[");
            v2_3.append(p11);
            v2_3.append("]: ");
            v2_3.append(v8);
            v2_3.append(", isGif=");
            v2_3.append(v6);
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.a(v2_3.toString(), v1_1);
            com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine$a v2_6 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine$a(p11, this, p10, v6, p12, v8);
            if (!v6) {
                this.i().addBitmapLayer(v8, v2_6);
                return;
            } else {
                this.i().addGifLayer(v8, v2_6);
                return;
            }
        } else {
            String v10_1 = v0_0.size();
            Object[] v11_2 = new StringBuilder();
            v11_2.append("Invalid image index: ");
            v11_2.append(p11);
            v11_2.append(", total: ");
            v11_2.append(v10_1);
            Object[] v11_3 = new Object[0];
            timber.log.Timber.a.r(v11_2.toString(), v11_3);
            return;
        }
    }

    public void w(com.yunke.api.studio.model.BaseComponent p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "component");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onLayerCreated");
        if ((p3 instanceof com.yunke.api.studio.model.ImageComponent)) {
            this.j = p4;
            this.g = 0;
            this.v(((com.yunke.api.studio.model.ImageComponent) p3), 0, p4);
            if ((((com.yunke.api.studio.model.ImageComponent) p3).isMultiImageMode()) && (((com.yunke.api.studio.model.ImageComponent) p3).isAutoSwitch())) {
                this.N(((com.yunke.api.studio.model.ImageComponent) p3));
            }
            return;
        } else {
            boolean v4_3 = new Object[0];
            timber.log.Timber.a.r("Component is not ImageComponent", v4_3);
            return;
        }
    }

    public final kotlin.Pair x(int p5, int p6, float p7, float p8)
    {
        if ((((float) p5) > p7) || (((float) p6) > p8)) {
            float v7_2;
            Float v4_2;
            Float v4_5 = (((float) p5) / ((float) p6));
            if (v4_5 <= (p7 / p8)) {
                float v7_1 = (p8 * 1061997773);
                v7_2 = (v4_5 * v7_1);
                v4_2 = v7_1;
            } else {
                v7_2 = (p7 * 1061997773);
                v4_2 = (v7_2 / v4_5);
            }
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("Scaled size: ");
            v0_2.append(v7_2);
            v0_2.append("x");
            v0_2.append(v4_2);
            v0_2.append(" (original: ");
            v0_2.append(p5);
            v0_2.append("x");
            v0_2.append(p6);
            v0_2.append(")");
            Float v6_2 = new Object[0];
            timber.log.Timber.a.a(v0_2.toString(), v6_2);
            return new kotlin.Pair(Float.valueOf(v7_2), Float.valueOf(v4_2));
        } else {
            return new kotlin.Pair(Float.valueOf(((float) p5)), Float.valueOf(((float) p6)));
        }
    }

    public final void y(com.yunke.api.studio.model.ImageComponent p8, com.LanSongSDK.box.LSOCamLayer p9, float p10, float p11)
    {
        if (!this.f) {
            if ((p8.getOriginalWidth() <= 0) || (p8.getOriginalHeight() <= 0)) {
                float v0_9 = p8.getAllImagePaths();
                if (!v0_9.isEmpty()) {
                    float v0_12 = this.G(((String) v0_9.get(kotlin.ranges.a.l(this.g, 0, (v0_9.size() - 1)))));
                    if ((((Number) v0_12.getFirst()).intValue() > 0) && (((Number) v0_12.getSecond()).intValue() > 0)) {
                        float v7_5 = this.x(((Number) v0_12.getFirst()).intValue(), ((Number) v0_12.getSecond()).intValue(), p10, p11);
                        p8.setWidth(((Number) v7_5.getFirst()).floatValue());
                        p8.setHeight(((Number) v7_5.getSecond()).floatValue());
                        p8.setX(((p10 - ((Number) v7_5.getFirst()).floatValue()) / 1073741824));
                        p8.setY(((p11 - ((Number) v7_5.getSecond()).floatValue()) / 1073741824));
                    }
                }
            } else {
                p8.restoreOriginalSizeAndPosition();
            }
        } else {
            float v0_26 = (p10 * 1061997773);
            float v7_10 = (1061997773 * p11);
            p8.setWidth(v0_26);
            p8.setHeight(v7_10);
            p8.setX(((p10 - v0_26) / 1073741824));
            p8.setY(((p11 - v7_10) / 1073741824));
            float v10_12 = p8.getWidth();
            float v11_9 = p8.getHeight();
            float v0_2 = new StringBuilder();
            v0_2.append("Cancel full screen for background image: 80% size=(");
            v0_2.append(v10_12);
            v0_2.append(" x ");
            v0_2.append(v11_9);
            v0_2.append(")");
            float v11_1 = new Object[0];
            timber.log.Timber.a.a(v0_2.toString(), v11_1);
        }
        p8.setFullScreen(0);
        p9.setScaledValue(p8.getWidth(), p8.getHeight());
        p9.setPosition((p8.getX() + (p8.getWidth() / ((float) 2))), (p8.getY() + (p8.getHeight() / ((float) 2))));
        Object[] v9_1 = p8.getWidth();
        float v10_7 = p8.getHeight();
        float v11_4 = p8.getX();
        String v8_1 = p8.getY();
        float v0_8 = new StringBuilder();
        v0_8.append("Cancel full screen: size=(");
        v0_8.append(v9_1);
        v0_8.append(" x ");
        v0_8.append(v10_7);
        v0_8.append("), position=(");
        v0_8.append(v11_4);
        v0_8.append(", ");
        v0_8.append(v8_1);
        v0_8.append(")");
        Object[] v9_4 = new Object[0];
        timber.log.Timber.a.a(v0_8.toString(), v9_4);
        return;
    }

    public com.yunke.api.studio.model.BaseComponent z()
    {
        if (this.e.length() != 0) {
            String v0_23 = this.G(this.e);
            com.yunke.api.studio.model.ImageComponent v2_18 = v0_23.getFirst();
            String v3_0 = v0_23.getSecond();
            java.util.Objects.toString(v2_18);
            java.util.Objects.toString(v3_0);
            if ((((Number) v0_23.getFirst()).intValue() > 0) && (((Number) v0_23.getSecond()).intValue() > 0)) {
                String v0_21;
                com.yunke.api.studio.model.ImageComponent v2_10 = ((Number) v0_23.getFirst()).intValue();
                String v0_19 = ((Number) v0_23.getSecond()).intValue();
                float v5_13 = ((float) this.g().U1());
                float v6_6 = ((float) this.g().S1());
                if (!this.f) {
                    v0_21 = this.x(v2_10, v0_19, v5_13, v6_6);
                } else {
                    v0_21 = kotlin.f.a(Float.valueOf(v5_13), Float.valueOf(v6_6));
                }
                String v9_0;
                String v10;
                com.yunke.api.studio.model.ImageComponent v2_13 = this.e.toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_13, "toLowerCase(...)");
                Object[] v1_2 = kotlin.text.t.t(v2_13, ".gif", 0, 2, 0);
                com.yunke.api.studio.model.ImageComponent v2_16 = this.g().a2().r(com.yunke.api.studio.model.ComponentType.IMAGE);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_16, "null cannot be cast to non-null type com.yunke.api.studio.model.ImageComponent");
                com.yunke.api.studio.model.ImageComponent v2_17 = ((com.yunke.api.studio.model.ImageComponent) v2_16);
                float v7_27 = (((java.util.List) this.g().a2().y().getValue()).size() + 1);
                if (!this.f) {
                    String v9_4 = new StringBuilder;
                    if (v1_2 == null) {
                        v9_0 = v9_4();
                        v10 = "图片图层";
                    } else {
                        v9_0 = v9_4();
                        v10 = "GIF图层";
                    }
                } else {
                    v9_0 = new StringBuilder();
                    v10 = "背景图层";
                }
                v9_0.append(v10);
                v9_0.append(v7_27);
                v2_17.setName(v9_0.toString());
                v2_17.setGif(v1_2);
                if (v2_17.getImagePathList().isEmpty()) {
                    v2_17.getImagePathList().add(this.e);
                }
                v2_17.setWidth(((Number) v0_21.getFirst()).floatValue());
                v2_17.setHeight(((Number) v0_21.getSecond()).floatValue());
                v2_17.setX(((v5_13 - ((Number) v0_21.getFirst()).floatValue()) / 1073741824));
                v2_17.setY(((v6_6 - ((Number) v0_21.getSecond()).floatValue()) / 1073741824));
                v2_17.setOriginalWidth(((Number) v0_21.getFirst()).floatValue());
                v2_17.setOriginalHeight(((Number) v0_21.getSecond()).floatValue());
                v2_17.setOriginalX(v2_17.getX());
                v2_17.setOriginalY(v2_17.getY());
                v2_17.setRotation(0);
                v2_17.setAlpha(1065353216);
                v2_17.setVisible(1);
                v2_17.setLocked(0);
                v2_17.setLoop(1);
                this.l(v2_17);
                String v0_8 = v2_17.getWidth();
                float v5_8 = v2_17.getHeight();
                float v6_2 = v2_17.getX();
                float v7_14 = v2_17.getY();
                StringBuilder v8_1 = new StringBuilder();
                v8_1.append("Image component created: size=(");
                v8_1.append(v0_8);
                v8_1.append("x");
                v8_1.append(v5_8);
                v8_1.append("), position=(");
                v8_1.append(v6_2);
                v8_1.append(", ");
                v8_1.append(v7_14);
                v8_1.append("), isGif=");
                v8_1.append(v1_2);
                Object[] v1_0 = new Object[0];
                timber.log.Timber.a.a(v8_1.toString(), v1_0);
                return v2_17;
            } else {
                com.yunke.api.studio.model.ImageComponent v2_3 = v0_23.getFirst();
                String v0_14 = v0_23.getSecond();
                float v5_10 = new StringBuilder();
                v5_10.append("Invalid image size: ");
                v5_10.append(v2_3);
                v5_10.append("x");
                v5_10.append(v0_14);
                com.yunke.api.studio.model.ImageComponent v2_4 = new Object[0];
                timber.log.Timber.a.r(v5_10.toString(), v2_4);
                return 0;
            }
        } else {
            android.util.Log.w("IMG_FIX", "Image path is empty");
            return 0;
        }
    }
}
