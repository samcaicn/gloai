package com.yunke.aioutbound.view.knowledge;
public final class CompanyKnowledgeActivity extends com.yunke.module_base.view.activity.BaseListActivity {

    public CompanyKnowledgeActivity()
    {
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.knowledge.CompanyKnowledgeActivity p0, com.yunke.module_api.bean.UserKnowledgeBean p1)
    {
        return com.yunke.aioutbound.view.knowledge.CompanyKnowledgeActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.knowledge.CompanyKnowledgeActivity p2, com.yunke.module_api.bean.UserKnowledgeBean p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = ((com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel) p2.viewModel());
        if ((v0_5 == null) || (v0_5.isRefresh() != 1)) {
            if (p3 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_1 = p3.getDocuments();
                if ((v0_1 != null) && ((((java.util.Collection) v0_1).isEmpty() ^ 1) == 1)) {
                    com.yunke.module_base.view.adapter.BaseAdapter v2_1 = p2.getMAdapter();
                    java.util.List v3_1 = p3.getDocuments();
                    v3_1.getClass();
                    v2_1.addData(v3_1);
                }
            }
        } else {
            if (p3 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_6 = p3.getDocuments();
                if ((v0_6 != null) && ((((java.util.Collection) v0_6).isEmpty() ^ 1) == 1)) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_11 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) p2.viewBinding());
                    if (v0_11 != null) {
                        androidx.constraintlayout.widget.ConstraintLayout v0_12 = v0_11.recyclerView;
                        if (v0_12 != null) {
                            v0_12.setVisibility(0);
                        }
                    }
                    androidx.constraintlayout.widget.ConstraintLayout v0_14 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) p2.viewBinding());
                    if (v0_14 != null) {
                        androidx.constraintlayout.widget.ConstraintLayout v0_15 = v0_14.clNullLayout;
                        if (v0_15 != null) {
                            androidx.constraintlayout.widget.ConstraintLayout v0_16 = v0_15.clNullRoot;
                            if (v0_16 != null) {
                                v0_16.setVisibility(8);
                            }
                        }
                    }
                    com.yunke.module_base.view.adapter.BaseAdapter v2_2 = p2.getMAdapter();
                    java.util.List v3_2 = p3.getDocuments();
                    v3_2.getClass();
                    v2_2.setList(v3_2);
                    return kotlin.Unit.INSTANCE;
                }
            }
            p2.setNullLayout();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setNullLayout()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) this.viewBinding());
        if (v0_5 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_19 = v0_5.recyclerView;
            if (v0_19 != null) {
                v0_19.setVisibility(8);
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) this.viewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.clNullLayout;
            if (v0_2 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.clNullRoot;
                if (v0_3 != null) {
                    v0_3.setVisibility(0);
                }
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) this.viewBinding());
        if (v0_6 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = v0_6.clNullLayout;
            if (v0_7 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_8 = v0_7.btAdd;
                if (v0_8 != null) {
                    v0_8.setVisibility(8);
                }
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_10 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) this.viewBinding());
        if (v0_10 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_11 = v0_10.clNullLayout;
            if (v0_11 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_12 = v0_11.tvNullTips;
                if (v0_12 != null) {
                    v0_12.setVisibility(0);
                }
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_14 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) this.viewBinding());
        if (v0_14 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_15 = v0_14.clNullLayout;
            if (v0_15 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_16 = v0_15.tvNullTips;
                if (v0_16 != null) {
                    v0_16.setText("暂无企业知识库文档～");
                }
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_18 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) this.viewBinding());
        if (v0_18 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_20 = v0_18.clNullLayout;
            if (v0_20 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_21 = v0_20.clNullRoot;
                if (v0_21 != null) {
                    v0_21.setBackground(this.getDrawable(co3.shape_solid_white_r10));
                }
            }
        }
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.knowledge.CompanyKnowledgeAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel v0_5 = this.getToolBarView();
        if (v0_5 != null) {
            androidx.recyclerview.widget.RecyclerView v1_0 = this.getString(com.yunke.lib_common.R$string.company_knowledge_base);
            v1_0.getClass();
            v0_5.setTitleText(v1_0);
        }
        com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this, 1084227584);
        androidx.recyclerview.widget.RecyclerView v1_1 = this.getRecyclerView();
        if (v1_1 != null) {
            ee.x(v0_1, 0, v0_1, 0, v1_1);
        }
        com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel v0_4 = ((com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel) this.viewModel());
        if (v0_4 != null) {
            v0_4.loadData(this);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onBackPressed()
    {
        this.finish();
        this.exitFromRight();
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.knowledge.CompanyKnowledgeViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(3, new j0(this, 24)));
            }
        }
        return;
    }
}
