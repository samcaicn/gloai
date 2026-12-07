package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class AddComponentDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final boolean w;
    public final j4.l x;
    public com.yunke.home.databinding.DialogAddComponentBinding y;
    public final java.util.List z;

    public AddComponentDialog(android.content.Context p5, boolean p6, j4.l p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "onComponentSelected");
        super(p5);
        super.w = p6;
        super.x = p7;
        java.util.List v5_3 = kotlin.collections.o.o(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a[] {new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a(com.yunke.api.studio.model.ComponentType.CAMERA, com.yunke.home.R$drawable.icon_live_component_camera, "相机"), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a(com.yunke.api.studio.model.ComponentType.VIDEO, com.yunke.home.R$drawable.icon_live_component_video, "视频"), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a(com.yunke.api.studio.model.ComponentType.IMAGE, com.yunke.home.R$drawable.icon_live_component_image, "图片/GIF")}));
        super.z = v5_3;
        if (p6 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a v4_1 = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a;
            v4_1(com.yunke.api.studio.model.ComponentType.DIGITAL_PERSON, com.yunke.home.R$drawable.icon_live_component_digital, "数字人");
            v5_3.add(v4_1);
        }
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog.Q(p0, p1);
        return;
    }

    public static final synthetic j4.l O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog p0)
    {
        return p0.x;
    }

    private final void P()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.y;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$ComponentAdapter v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.a(this));
        androidx.recyclerview.widget.RecyclerView v0_1 = this.y;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        androidx.recyclerview.widget.RecyclerView v0_2 = v1_0.rvComponents;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(v0_2.getContext(), 4));
        int v2_2 = v0_2.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getContext(...)");
        v0_2.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(4, com.android.lib.base.utils.j.b(v2_2, 16), 0));
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$ComponentAdapter v1_6 = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$ComponentAdapter(this);
        v1_6.a(this.z);
        v0_2.setAdapter(v1_6);
        return;
    }

    public static final void Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogAddComponentBinding v0_1 = com.yunke.home.databinding.DialogAddComponentBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.y = v0_1;
        this.P();
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_add_component;
    }
}
