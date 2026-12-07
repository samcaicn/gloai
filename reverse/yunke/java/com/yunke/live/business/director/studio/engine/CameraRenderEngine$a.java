package com.yunke.live.business.director.studio.engine;
public final class CameraRenderEngine$a implements com.LanSongSDK.box.OnAddLayerResultListener {
    public final synthetic com.yunke.live.business.director.studio.engine.CameraRenderEngine a;
    public final synthetic j4.l b;

    public CameraRenderEngine$a(com.yunke.live.business.director.studio.engine.CameraRenderEngine p1, j4.l p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onError(String p3)
    {
        Object[] v0_1 = new StringBuilder();
        v0_1.append("onError: ");
        v0_1.append(p3);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.d(v0_1.toString(), v0_3);
        return;
    }

    public void onSuccess(com.LanSongSDK.box.LSOCamLayer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "lsoCamLayer");
        com.yunke.live.business.director.studio.engine.CameraRenderEngine v0_4 = timber.log.Timber.a.v("CameraRenderEngine");
        com.yunke.api.studio.model.CameraComponent v1_0 = com.yunke.live.business.director.studio.engine.CameraRenderEngine.p(this.a).getId();
        Object[] v2_1 = new StringBuilder();
        v2_1.append("相机图层创建成功: ");
        v2_1.append(v1_0);
        Object[] v2_3 = new Object[0];
        v0_4.a(v2_1.toString(), v2_3);
        this.a.o(p5);
        com.yunke.live.business.director.studio.engine.CameraRenderEngine v0_3 = this.a;
        v0_3.f(p5, com.yunke.live.business.director.studio.engine.CameraRenderEngine.p(v0_3));
        this.b.invoke(p5);
        return;
    }
}
