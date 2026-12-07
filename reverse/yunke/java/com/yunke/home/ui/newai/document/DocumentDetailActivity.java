package com.yunke.home.ui.newai.document;
public final class DocumentDetailActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.newai.document.DocumentDetailActivity$Companion Companion;

    static DocumentDetailActivity()
    {
        com.yunke.home.ui.newai.document.DocumentDetailActivity.Companion = new com.yunke.home.ui.newai.document.DocumentDetailActivity$Companion(0);
        return;
    }

    public DocumentDetailActivity()
    {
        return;
    }

    public Integer layout()
    {
        return Integer.valueOf(com.yunke.base.R$layout.app_base_activity);
    }

    public bridge synthetic Object layout()
    {
        return this.layout();
    }

    public void setupViews(android.os.Bundle p10)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        com.yunke.home.model.response.Document v10_2 = ((com.yunke.home.model.response.Document) this.getIntent().getParcelableExtra("key_document"));
        if (v10_2 != null) {
            androidx.fragment.app.FragmentTransaction v1_1 = this.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "beginTransaction(...)");
            android.os.Bundle v9_1 = this.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v3_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v1_1);
            com.yunke.home.ui.newai.document.DocumentDetailFragment v4_1 = new com.yunke.home.ui.newai.document.DocumentDetailFragment();
            android.os.Bundle v9_2 = new android.os.Bundle;
            v9_2();
            v9_2.putParcelable("key_document", v10_2);
            v4_1.setArguments(v9_2);
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v3_1, v4_1, 0, 0, 6, 0);
            v1_1.commit();
            return;
        } else {
            this.finish();
            return;
        }
    }
}
