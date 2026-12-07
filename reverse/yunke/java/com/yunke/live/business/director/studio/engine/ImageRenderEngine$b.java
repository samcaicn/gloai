package com.yunke.live.business.director.studio.engine;
public final class ImageRenderEngine$b implements java.lang.Runnable {
    public final synthetic com.yunke.live.business.director.studio.engine.ImageRenderEngine a;
    public final synthetic java.util.List b;
    public final synthetic long c;

    public ImageRenderEngine$b(com.yunke.live.business.director.studio.engine.ImageRenderEngine p1, java.util.List p2, long p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void run()
    {
        android.os.Handler v0_12 = ((com.yunke.live.business.director.studio.engine.ImageRenderEngine.q(this.a) + 1) % this.b.size());
        com.yunke.live.business.director.studio.engine.ImageRenderEngine.t(this.a, v0_12);
        long v1_1 = timber.log.Timber.a.v("ImageComponentEngine");
        Object[] v2_2 = this.b.get(v0_12);
        String v3_2 = com.yunke.live.business.director.studio.engine.ImageRenderEngine.r(this.a).getId();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("切换到图片[");
        v4_1.append(v0_12);
        v4_1.append("]: ");
        v4_1.append(v2_2);
        v4_1.append(", 组件: ");
        v4_1.append(v3_2);
        Object[] v2_4 = new Object[0];
        v1_1.a(v4_1.toString(), v2_4);
        android.os.Handler v0_6 = this.a;
        com.yunke.live.business.director.studio.engine.ImageRenderEngine.u(v0_6, com.yunke.live.business.director.studio.engine.ImageRenderEngine.q(v0_6));
        if (com.yunke.live.business.director.studio.engine.ImageRenderEngine.r(this.a).isAutoSwitch()) {
            com.yunke.live.business.director.studio.engine.ImageRenderEngine.s(this.a).postDelayed(this, this.c);
        }
        return;
    }
}
