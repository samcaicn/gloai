package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterPreviewDetailsFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment$Companion Companion;
    public com.yunke.home.model.db.table.PasterMaterialEntity a;
    public com.yunke.home.ui.pasterbank.add.local.n b;
    public androidx.activity.result.ActivityResultLauncher c;

    static AddPasterPreviewDetailsFragment()
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment.Companion = new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment$Companion(0);
        return;
    }

    public AddPasterPreviewDetailsFragment()
    {
        return;
    }

    public static synthetic void A(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment.D(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment.E(p0, p1);
        return;
    }

    private final void C()
    {
        this.requireActivity().finish();
        return;
    }

    public static final void D(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.C();
        return;
    }

    public static final void E(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_1 = p3.c;
        if (v4_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
            v4_1 = 0;
        }
        android.content.Context v1 = p3.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
        v4_1.launch(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity.Companion.build(v1, p3.a));
        return;
    }

    public static final void F(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment p4, androidx.activity.result.ActivityResult p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v1_3 = new StringBuilder();
        v1_3.append("mLauncher result=");
        v1_3.append(p5);
        v1_3.append(" ");
        kotlin.l v2_1 = new Object[0];
        timber.log.Timber.a.a(v1_3.toString(), v2_1);
        if (p5.getResultCode() == -1) {
            androidx.fragment.app.FragmentActivity v5_1 = p5.getData();
            if (v5_1 != null) {
                androidx.fragment.app.FragmentActivity v5_3;
                if (android.os.Build$VERSION.SDK_INT < 33) {
                    v5_3 = ((com.yunke.home.model.db.table.PasterMaterialEntity) v5_1.getParcelableExtra("pasterMaterial"));
                } else {
                    v5_3 = ((com.yunke.home.model.db.table.PasterMaterialEntity) com.yunke.home.ui.bgmusic.local.e.a(v5_1, "pasterMaterial", com.yunke.home.model.db.table.PasterMaterialEntity));
                }
                p4.a = v5_3;
                androidx.fragment.app.FragmentActivity v5_5 = p4.requireActivity();
                android.content.Intent v0_6 = new android.content.Intent();
                v0_6.putExtra("pasterMaterial", p4.a);
                v5_5.setResult(-1, v0_6);
                p4.requireActivity().finish();
            }
        }
        return;
    }

    private final void G()
    {
        int v1_1;
        com.bumptech.glide.RequestBuilder v0_2 = com.bumptech.glide.Glide.with(this.requireContext());
        int v1_0 = this.a;
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.getEndShowFilePath();
        }
        v0_2.load(v1_1).into(((com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding) this.getVb()).ivShowImg);
        return;
    }

    private final void H()
    {
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding) this.getVb()).ivClose.setOnClickListener(new v2.s(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding) this.getVb()).tvPreview.setOnClickListener(new v2.t(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsFragment.F(p0, p1);
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        androidx.activity.result.ActivityResultLauncher v2_5;
        super.onCreate(p2);
        androidx.activity.result.ActivityResultLauncher v2_4 = this.getArguments();
        if (v2_4 == null) {
            v2_5 = 0;
        } else {
            v2_5 = ((com.yunke.home.model.db.table.PasterMaterialEntity) v2_4.getParcelable("DATA"));
        }
        this.a = v2_5;
        androidx.activity.result.ActivityResultLauncher v2_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new v2.u(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "registerForActivityResult(...)");
        this.c = v2_3;
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cameraPreviewUtil");
            v0_1 = 0;
        }
        v0_1.d();
        return;
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        return;
    }

    public void onPause()
    {
        super.onPause();
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cameraPreviewUtil");
            v0_1 = 0;
        }
        v0_1.d();
        return;
    }

    public void onResume()
    {
        super.onResume();
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cameraPreviewUtil");
            v0_1 = 0;
        }
        v0_1.f();
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.H();
        android.content.Context v4_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
        androidx.camera.view.PreviewView v0_3 = ((com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding) this.getVb()).ivBgReal;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "ivBgReal");
        com.yunke.home.model.db.table.PasterMaterialEntity v3_1 = new com.yunke.home.ui.pasterbank.add.local.n(v4_1, v0_3, this);
        this.b = v3_1;
        v3_1.f();
        this.initView();
        if (this.a != null) {
            this.G();
        }
        return;
    }
}
