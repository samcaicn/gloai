package com.yunke.home.ui.liveStream.quicklive;
public final class ChooseMaterialDurationDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final kotlin.c A;
    public com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$b w;
    public com.yunke.home.ui.liveStream.quicklive.s0 x;
    public final java.util.List y;
    public com.yunke.home.databinding.DialogChooseMaterialDurationBinding z;

    public ChooseMaterialDurationDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = new java.util.ArrayList();
        super.A = kotlin.d.a(new com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$adapter$2(super));
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog.R(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$a O(com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog p0)
    {
        return p0.getAdapter();
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$b P(com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog p0)
    {
        return p0.w;
    }

    public static final synthetic void Q(com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog p0, com.yunke.home.ui.liveStream.quicklive.s0 p1)
    {
        p0.x = p1;
        return;
    }

    public static final void R(com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    private final com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$a getAdapter()
    {
        return ((com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$a) this.A.getValue());
    }

    public void D()
    {
        super.D();
        android.widget.ImageView v0_1 = com.yunke.home.databinding.DialogChooseMaterialDurationBinding.bind(this.findViewById(com.yunke.home.R$id.bottomSheet));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.z = v0_1;
        com.yunke.home.ui.liveStream.quicklive.l v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rvMaterialList.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        android.widget.ImageView v0_3 = this.z;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.rvMaterialList.setAdapter(this.getAdapter());
        if (!this.y.isEmpty()) {
            this.getAdapter().b(this.y);
            this.getAdapter().y(this.x);
        }
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.l(this));
        return;
    }

    public final void S(java.util.List p6, String p7, Integer p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "videoLayers");
        this.y.clear();
        Object v6_3 = p6.iterator();
        while (v6_3.hasNext()) {
            boolean v0_10 = ((com.yunke.home.ui.liveStream.quicklive.x0) v6_3.next());
            this.y.add(new com.yunke.home.ui.liveStream.quicklive.s0$b(v0_10.a(), v0_10.c(), v0_10.b()));
        }
        if (p8 != null) {
            Object v6_1 = p8.intValue();
            if ((v6_1 > null) && (p7 != null)) {
                this.y.add(new com.yunke.home.ui.liveStream.quicklive.s0$a(p7, v6_1));
            }
        }
        Object v6_2 = 0;
        if (p9 != null) {
            java.util.List v7_2 = this.y.iterator();
            while (v7_2.hasNext()) {
                Object v8_3 = v7_2.next();
                boolean v0_5 = ((com.yunke.home.ui.liveStream.quicklive.s0) v8_3);
                if ((((v0_5 instanceof com.yunke.home.ui.liveStream.quicklive.s0$b)) && (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.liveStream.quicklive.s0$b) v0_5).a(), p9))) || (((v0_5 instanceof com.yunke.home.ui.liveStream.quicklive.s0$a)) && (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.liveStream.quicklive.s0$a) v0_5).a(), p9)))) {
                    v6_2 = v8_3;
                    break;
                }
            }
            v6_2 = ((com.yunke.home.ui.liveStream.quicklive.s0) v6_2);
        }
        this.x = v6_2;
        this.getAdapter().b(this.y);
        this.getAdapter().y(this.x);
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog T(com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$b p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_material_duration;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
