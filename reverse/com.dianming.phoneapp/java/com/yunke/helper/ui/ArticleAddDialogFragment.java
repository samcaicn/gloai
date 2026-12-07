package com.yunke.helper.ui;
public class ArticleAddDialogFragment extends androidx.fragment.app.DialogFragment {
    private com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding a;
    private com.yunke.common.net.entity.ArticleParseEntity b;
    private com.zhy.view.flowlayout.b c;
    private java.util.List d;

    public ArticleAddDialogFragment()
    {
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.ArticleAddDialogFragment p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.ArticleAddDialogFragment p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    static bridge synthetic com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding o(com.yunke.helper.ui.ArticleAddDialogFragment p0)
    {
        return p0.a;
    }

    static bridge synthetic java.util.List p(com.yunke.helper.ui.ArticleAddDialogFragment p0)
    {
        return p0.d;
    }

    static bridge synthetic com.yunke.common.net.entity.ArticleParseEntity q(com.yunke.helper.ui.ArticleAddDialogFragment p0)
    {
        return p0.b;
    }

    static bridge synthetic void r(com.yunke.helper.ui.ArticleAddDialogFragment p0, java.util.List p1)
    {
        p0.d = p1;
        return;
    }

    static bridge synthetic void s(com.yunke.helper.ui.ArticleAddDialogFragment p0, java.util.List p1)
    {
        p0.u(p1);
        return;
    }

    public static com.yunke.helper.ui.ArticleAddDialogFragment t(com.yunke.common.net.entity.ArticleParseEntity p3)
    {
        com.yunke.helper.ui.ArticleAddDialogFragment v0_1 = new com.yunke.helper.ui.ArticleAddDialogFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("data", com.yunke.util.GsonUtils.a.d(p3));
        v0_1.setArguments(v1_1);
        return v0_1;
    }

    private void u(java.util.List p2)
    {
        com.yunke.helper.ui.ArticleAddDialogFragment$5 v0_1 = new com.yunke.helper.ui.ArticleAddDialogFragment$5(this, p2);
        this.c = v0_1;
        this.a.glLable2.setAdapter(v0_1);
        return;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        return;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        v5_1.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.View.inflate(this.requireContext(), 2131559176, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_1 = v5_1.getWindow();
        int v1_3 = v0_1.getAttributes();
        v1_3.width = -1;
        v1_3.height = -2;
        v0_1.setAttributes(v1_3);
        v0_1.setGravity(17);
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v1_0 = this.getArguments();
        if (v1_0 != null) {
            this.b = ((com.yunke.common.net.entity.ArticleParseEntity) new com.google.gson.Gson().fromJson(v1_0.getString("data"), com.yunke.common.net.entity.ArticleParseEntity));
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_4 = com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding.inflate(this.getLayoutInflater());
        this.a = v1_4;
        return v1_4.getRoot();
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        super.onViewCreated(p2, p3);
        this.d = new java.util.ArrayList();
        this.a.clPush.setVisibility(0);
        this.a.clLabel.setVisibility(8);
        com.bumptech.glide.l v2_3 = this.a.lltvTitle;
        com.yunke.helper.widget.RoundCornerImageView v3_3 = new StringBuilder();
        v3_3.append(com.blankj.utilcode.util.h.l());
        v3_3.append("文章标题");
        v2_3.setText(v3_3.toString());
        if ((this.b.getCover() != null) && (!android.text.TextUtils.isEmpty(this.b.getCover()))) {
            com.bumptech.glide.b.I(this.requireActivity()).O(this.b.getCover()).p1(this.a.ivImage);
        }
        this.a.lltvTitle.setText(this.b.getTitle());
        this.a.clClose.setOnClickListener(new com.yunke.helper.ui.s(this));
        this.a.clLabelClose.setOnClickListener(new com.yunke.helper.ui.t(this));
        this.a.tvPush.setOnClickListener(new com.yunke.helper.ui.ArticleAddDialogFragment$1(this));
        com.yunke.common.net.d.witchNewWxz().V1().enqueue(new com.yunke.helper.ui.ArticleAddDialogFragment$2(this));
        this.a.tvAdd.setOnClickListener(new com.yunke.helper.ui.ArticleAddDialogFragment$3(this));
        this.a.glLable2.setOnTagClickListener(new com.yunke.helper.ui.ArticleAddDialogFragment$4(this));
        return;
    }
}
