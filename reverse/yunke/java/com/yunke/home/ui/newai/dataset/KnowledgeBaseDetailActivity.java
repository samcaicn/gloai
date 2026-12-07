package com.yunke.home.ui.newai.dataset;
public final class KnowledgeBaseDetailActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailActivity$Companion Companion;

    static KnowledgeBaseDetailActivity()
    {
        com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailActivity.Companion = new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailActivity$Companion(0);
        return;
    }

    public KnowledgeBaseDetailActivity()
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
        com.yunke.home.model.response.Dataset v10_2 = ((com.yunke.home.model.response.Dataset) this.getIntent().getParcelableExtra("key_dataset"));
        if (v10_2 != null) {
            androidx.fragment.app.FragmentTransaction v1_1 = this.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "beginTransaction(...)");
            android.os.Bundle v9_1 = this.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v3_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v1_1);
            com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment v4_1 = new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment();
            android.os.Bundle v9_2 = new android.os.Bundle;
            v9_2();
            v9_2.putParcelable("key_dataset", v10_2);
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
