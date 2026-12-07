package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class CameraComponentEngine extends com.yunke.home.ui.liveStream.quicklive.studio.view.a {
    public com.lansosdk.box.LSOOutSideCamera e;
    public final android.os.Handler f;
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog g;

    public CameraComponentEngine(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2, com.lansosdk.box.LSOLayerRender p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layerRender");
        super(p2, p3);
        super.f = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic void p(com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine p0, com.yunke.api.studio.model.BaseComponent p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine.x(p0, p1);
        return;
    }

    public static final synthetic com.lansosdk.box.LSOOutSideCamera q(com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine p0)
    {
        return p0.e;
    }

    public static final synthetic void r(com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine p0)
    {
        p0.C();
        return;
    }

    public static final synthetic void s(com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine p0, boolean p1)
    {
        p0.D(p1);
        return;
    }

    public static final synthetic void t(com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p1)
    {
        p0.g = p1;
        return;
    }

    public static final void x(com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine p4, com.yunke.api.studio.model.BaseComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$comp");
        try {
            p4.y();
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
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.f(v4_3, v2_4.toString(), v0_2);
            return;
        }
    }

    public final int A()
    {
        return this.g().S1();
    }

    public final int B()
    {
        return this.g().U1();
    }

    public final void C()
    {
        com.yunke.api.studio.model.CameraComponent v0 = this.z();
        if (v0 != null) {
            this.g().a2().R(v0);
            return;
        } else {
            return;
        }
    }

    public final void D(boolean p7)
    {
        Object[] v0_0 = this.z();
        if (v0_0 != null) {
            if (p7 == null) {
                com.LanSongSDK.box.LSOCamLayer v2_0 = (((float) this.g().U1()) * 1061997773);
                float v4_3 = (((float) this.g().S1()) * 1061997773);
                v0_0.setWidth(v2_0);
                v0_0.setHeight(v4_3);
                v0_0.setX(((((float) this.g().U1()) - v2_0) / ((float) 2)));
                v0_0.setY(((((float) this.g().S1()) - v4_3) / ((float) 2)));
            } else {
                v0_0.setWidth(((float) this.g().U1()));
                v0_0.setHeight(((float) this.g().S1()));
                v0_0.setX(0);
                v0_0.setY(0);
            }
            com.LanSongSDK.box.LSOCamLayer v2_9 = this.h();
            if (v2_9 != null) {
                v2_9.setScaledValue(v0_0.getWidth(), v0_0.getHeight());
            }
            com.LanSongSDK.box.LSOCamLayer v2_11 = this.h();
            if (v2_11 != null) {
                v2_11.setPosition((v0_0.getX() + (v0_0.getWidth() / ((float) 2))), (v0_0.getY() + (v0_0.getHeight() / ((float) 2))));
            }
            this.i().requestRender();
            this.g().a2().R(v0_0);
            Object[] v0_2 = new StringBuilder();
            v0_2.append("Full screen toggled: ");
            v0_2.append(p7);
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.a(v0_2.toString(), v0_4);
            return;
        } else {
            return;
        }
    }

    public void E()
    {
        this.F();
        return;
    }

    public final void F()
    {
        try {
            com.android.lib.base.utils.l v0_3 = new com.lansosdk.box.LSOOutSideCamera(this.g().requireActivity(), 1080, 1920);
            v0_3.initCamera();
            this.e = v0_3;
            return;
        } catch (com.android.lib.base.utils.l v0_1) {
            this.e = 0;
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.t(v0_1, "相机初始化失败，请检查相机权限", v2_1);
            com.android.lib.base.utils.l.a.d(this.f(), "相机打开失败，请检查相机权限");
            return;
        }
    }

    public final void G()
    {
        timber.log.Timber$a v0_0 = this.z();
        if (v0_0 != null) {
            String v1_4 = this.d();
            if (v1_4 != null) {
                Object[] v2_2 = ((((v0_0.getRotation() - 1119092736) % int v3_0) + 1135869952) % 1135869952);
                v0_0.setRotation(v2_2);
                try {
                    v1_4.setRotation(v2_2);
                    this.i().requestRender();
                    this.g().a2().R(v0_0);
                    timber.log.Timber$a v0_2 = new StringBuilder();
                    v0_2.append("Rotated left 90°, new rotation=");
                    v0_2.append(v2_2);
                    String v1_2 = new Object[0];
                    timber.log.Timber.a.a(v0_2.toString(), v1_2);
                    return;
                } catch (Exception v4_4) {
                    Object[] v2_3 = new Object[0];
                    timber.log.Timber.a.t(v4_4, "Failed to rotate layer left 90°", v2_3);
                    return;
                }
            }
        }
        return;
    }

    public final void H(boolean p8)
    {
        String v1_0 = this.d();
        if (v1_0 != null) {
            Object[] v0_6;
            Object[] v0_5 = this.c();
            if (!(v0_5 instanceof com.yunke.api.studio.model.CameraComponent)) {
                v0_6 = 0;
            } else {
                v0_6 = ((com.yunke.api.studio.model.CameraComponent) v0_5);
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

    public void j()
    {
        int v0_0 = this.e;
        if (v0_0 != 0) {
            v0_0.release();
        }
        this.e = 0;
        return;
    }

    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog n()
    {
        com.yunke.api.studio.model.CameraComponent v2 = this.z();
        if (v2 != null) {
            this.g = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog(this.f(), v2, this, new com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine$showEditDialog$1(this), new com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine$showEditDialog$2(this));
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog v6_1 = new y1.a$a;
            v6_1(this.f());
            v6_1.p(Boolean.FALSE).k(1).n(1).s(new com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine$b(this)).d(this.g).J();
            Object[] v0_9 = new Object[0];
            timber.log.Timber.a.a("Camera edit dialog shown", v0_9);
            return this.g;
        } else {
            return 0;
        }
    }

    public void u(com.yunke.api.studio.model.BaseComponent p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "component");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onLayerCreated");
        this.i().addSurfaceLayer(1080, 1920, new com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine$a(this, p3, p4));
        return;
    }

    public com.yunke.api.studio.model.BaseComponent v()
    {
        com.yunke.api.studio.model.BaseComponent v0_2 = this.g().a2().r(com.yunke.api.studio.model.ComponentType.CAMERA);
        v0_2.setWidth(((float) this.g().U1()));
        v0_2.setHeight(((float) this.g().S1()));
        this.l(v0_2);
        return v0_2;
    }

    public final void w()
    {
        com.yunke.api.studio.model.BaseComponent v0 = this.c();
        if (v0 != null) {
            this.f.post(new com.yunke.home.ui.liveStream.quicklive.studio.view.b(this, v0));
            return;
        } else {
            return;
        }
    }

    public void y()
    {
        Object[] v0_0 = this.g;
        if (v0_0 != null) {
            v0_0.p();
        }
        this.g = 0;
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a("Camera edit dialog dismissed", v0_3);
        return;
    }

    public final com.yunke.api.studio.model.CameraComponent z()
    {
        int v1_1 = this.c();
        if (!(v1_1 instanceof com.yunke.api.studio.model.CameraComponent)) {
            return 0;
        } else {
            return ((com.yunke.api.studio.model.CameraComponent) v1_1);
        }
    }
}
