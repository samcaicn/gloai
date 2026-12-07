package com.yunke.aioutbound.view.knowledge;
public final class KnowledgeActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public static final i32 Companion = None;
    private static final int REQUEST_INPUT_TEXT = 4097;
    private final u7 fileChooserLauncher;
    private com.yunke.aioutbound.view.window.UploadDialog mUploadDialog;
    public String title;

    static KnowledgeActivity()
    {
        com.yunke.aioutbound.view.knowledge.KnowledgeActivity.Companion = new i32();
        return;
    }

    public KnowledgeActivity()
    {
        this.title = "";
        u7 v0_1 = this.registerForActivityResult(new t7(2), new de(this, 12));
        v0_1.getClass();
        this.fileChooserLauncher = v0_1;
        return;
    }

    private final void checkPermissions()
    {
        this.openDocument();
        return;
    }

    private static final void fileChooserLauncher$lambda$0(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p4, androidx.activity.result.ActivityResult p5)
    {
        if (p5.a == -1) {
            String v5_5 = p5.b;
            if (v5_5 != null) {
                java.util.ArrayList v0_2 = new java.util.ArrayList();
                String v1_4 = v5_5.getClipData();
                if ((v1_4 == null) || (v1_4.getItemCount() <= 0)) {
                    String v5_1 = v5_5.getData();
                    if (v5_1 != null) {
                        v0_2.add(v5_1);
                    }
                } else {
                    String v5_2 = v1_4.getItemCount();
                    int v2_1 = 0;
                    while (v2_1 < v5_2) {
                        android.net.Uri v3_2 = v1_4.getItemAt(v2_1).getUri();
                        if (v3_2 != null) {
                            v0_2.add(v3_2);
                        }
                        v2_1++;
                    }
                }
                if (!v0_2.isEmpty()) {
                    String v5_4 = p4.getTAG();
                    v5_4.getClass();
                    String v1_1 = v0_2.size();
                    int v2_3 = new StringBuilder("Selected ");
                    v2_3.append(v1_1);
                    v2_3.append(" file(s)");
                    com.yunke.lib_common.util.LogUtil.w(v5_4, v2_3.toString());
                    com.yunke.aioutbound.view.knowledge.KnowledgeViewModel v4_2 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) p4.viewModel());
                    if (v4_2 != null) {
                        v4_2.f(v0_2);
                    }
                }
            }
        }
        return;
    }

    private static final kotlin.Unit initData$lambda$0$0(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p7)
    {
        kotlin.Unit v7_2 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) p7.viewModel());
        if (v7_2 != null) {
            if (v7_2.h < v7_2.g.size()) {
                v7_2.j = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new p32(v7_2, 0), 2, 0);
            } else {
                v7_2.d(0);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$0$1(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p3)
    {
        kotlin.Unit v3_3 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) p3.viewModel());
        if (v3_3 != null) {
            int v0_1 = v3_3.j;
            if (v0_1 != 0) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_1, 0, 1, 0);
            }
            v3_3.j = 0;
            v3_3.d(0);
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0, com.yunke.module_api.bean.KnowledgeBean p1)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private final void openDocument()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
        v0_1.addCategory("android.intent.category.OPENABLE");
        v0_1.setType("*/*");
        v0_1.putExtra("android.intent.extra.ALLOW_MULTIPLE", 1);
        String v5 = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
        String v7 = "text/markdown";
        String v9 = "application/vnd.openxmlformats-officedocument.presentationml.presentation";
        String v11 = "image/jpeg";
        String v13 = "image/gif";
        v0_1.putExtra("android.intent.extra.MIME_TYPES", new String[] {"application/pdf", "text/html"}));
        this.fileChooserLauncher.a(v0_1);
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.knowledge.KnowledgeActivity.fileChooserLauncher$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity.initData$lambda$0$1(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0, kotlin.Pair p1)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0)
    {
        p0.checkPermissions();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0)
    {
        p0.checkPermissions();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p2, java.util.List p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) p2.viewModel());
        int v1_0 = 1;
        if ((v0_5 == null) || (v0_5.isRefresh() != 1)) {
            if ((p3 != null) && ((((java.util.Collection) p3).isEmpty() ^ v1_0) == 1)) {
                p2.getMAdapter().addData(p3);
            }
        } else {
            if ((p3 == null) || ((((java.util.Collection) p3).isEmpty() ^ v1_0) != v1_0)) {
                p2.setNullLayout();
            } else {
                androidx.constraintlayout.widget.ConstraintLayout v0_10 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) p2.viewBinding());
                if (v0_10 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_11 = v0_10.recyclerView;
                    if (v0_11 != null) {
                        v0_11.setVisibility(0);
                    }
                }
                androidx.constraintlayout.widget.ConstraintLayout v0_13 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) p2.viewBinding());
                if (v0_13 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_14 = v0_13.clNullLayout;
                    if (v0_14 != null) {
                        androidx.constraintlayout.widget.ConstraintLayout v0_15 = v0_14.clNullRoot;
                        if (v0_15 != null) {
                            v0_15.setVisibility(8);
                        }
                    }
                }
                p2.getMAdapter().setList(p3);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p1, com.yunke.module_api.bean.KnowledgeBean p2)
    {
        com.yunke.module_base.view.adapter.BaseAdapter v0 = p1.getMAdapter();
        p2.getClass();
        v0.removeData(p2);
        if (p1.getMAdapter().getList().isEmpty()) {
            p1.setNullLayout();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0, Boolean p1)
    {
        if (!p1.booleanValue()) {
            com.yunke.aioutbound.view.window.UploadDialog v0_3 = p0.mUploadDialog;
            if (v0_3 != null) {
                v0_3.dismiss();
            }
        } else {
            boolean v1_2 = p0.mUploadDialog;
            if ((v1_2) && (!v1_2.isShowing())) {
                com.yunke.aioutbound.view.window.UploadDialog v0_1 = p0.mUploadDialog;
                if (v0_1 != null) {
                    v0_1.show();
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p6, kotlin.Triple p7)
    {
        android.widget.TextView v0_3 = ((Number) p7.component1()).intValue();
        String v1_0 = ((Number) p7.component2()).intValue();
        boolean v7_2 = ((String) p7.component3());
        android.widget.TextView v6_1 = p6.mUploadDialog;
        if (v6_1 != null) {
            android.widget.TextView v2_1 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v6_1.getMViewBinding());
            int v3 = 8;
            if (v2_1 != null) {
                android.widget.TextView v2_2 = v2_1.groupError;
                if (v2_2 != null) {
                    v2_2.setVisibility(8);
                }
            }
            android.widget.TextView v2_4 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v6_1.getMViewBinding());
            if (v2_4 != null) {
                android.widget.TextView v2_5 = v2_4.groupProgress;
                if (v2_5 != null) {
                    v2_5.setVisibility(0);
                }
            }
            if (v1_0 <= null) {
                v1_0 = 1;
            }
            android.widget.TextView v0_2 = kotlin.ranges.RangesKt.coerceIn(v0_3, 0, v1_0);
            android.widget.TextView v2_7 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v6_1.getMViewBinding());
            if (v2_7 != null) {
                android.widget.TextView v2_8 = v2_7.progressBar;
                if (v2_8 != null) {
                    v2_8.setMax(v1_0);
                }
            }
            android.widget.TextView v2_10 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v6_1.getMViewBinding());
            if (v2_10 != null) {
                android.widget.TextView v2_11 = v2_10.progressBar;
                if (v2_11 != null) {
                    v2_11.setProgress(v0_2);
                }
            }
            android.widget.TextView v2_13 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v6_1.getMViewBinding());
            if (v2_13 != null) {
                android.widget.TextView v2_14 = v2_13.tvProgressCount;
                if (v2_14 != null) {
                    StringBuilder v5_1 = new StringBuilder();
                    v5_1.append(v0_2);
                    v5_1.append("/");
                    v5_1.append(v1_0);
                    v2_14.setText(v5_1.toString());
                }
            }
            android.widget.TextView v0_7 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v6_1.getMViewBinding());
            if (v0_7 != null) {
                android.widget.TextView v0_8 = v0_7.tvCurrentFile;
                if (v0_8 != null) {
                    String v1_3;
                    if (!v7_2) {
                        v1_3 = "";
                    } else {
                        v1_3 = v7_2;
                    }
                    v0_8.setText(v1_3);
                }
            }
            android.widget.TextView v6_3 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v6_1.getMViewBinding());
            if (v6_3 != null) {
                android.widget.TextView v6_4 = v6_3.tvCurrentFile;
                if (v6_4 != null) {
                    if ((v7_2) && (!kotlin.text.StringsKt.isBlank(v7_2))) {
                        v3 = 0;
                    }
                    v6_4.setVisibility(v3);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p3, kotlin.Pair p4)
    {
        String v0_1 = ((String) p4.component1());
        String v4_3 = ((String) p4.component2());
        android.content.Context v3_3 = p3.mUploadDialog;
        if (v3_3 != null) {
            android.widget.TextView v1_0 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v3_3.getMViewBinding());
            if (v1_0 != null) {
                android.widget.TextView v1_1 = v1_0.groupProgress;
                if (v1_1 != null) {
                    v1_1.setVisibility(8);
                }
            }
            android.widget.TextView v1_3 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v3_3.getMViewBinding());
            if (v1_3 != null) {
                android.widget.TextView v1_4 = v1_3.groupError;
                if (v1_4 != null) {
                    v1_4.setVisibility(0);
                }
            }
            android.widget.TextView v1_6 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v3_3.getMViewBinding());
            if (v1_6 != null) {
                android.widget.TextView v1_7 = v1_6.tvErrorFile;
                if (v1_7 != null) {
                    if (v0_1 == null) {
                        v0_1 = "";
                    }
                    v1_7.setText(v0_1);
                }
            }
            String v0_3 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) v3_3.getMViewBinding());
            if (v0_3 != null) {
                String v0_4 = v0_3.tvErrorMsg;
                if (v0_4 != null) {
                    if (v4_3 == null) {
                        v4_3 = v3_3.getContext().getString(com.yunke.lib_common.R$string.upload_failed_default_msg);
                        v4_3.getClass();
                    }
                    v0_4.setText(v4_3);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setNullLayout()
    {
        android.widget.Button v0_5 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        int v1 = 8;
        if (v0_5 != null) {
            android.widget.Button v0_19 = v0_5.recyclerView;
            if (v0_19 != null) {
                v0_19.setVisibility(8);
            }
        }
        android.widget.Button v0_1 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.Button v0_2 = v0_1.clNullLayout;
            if (v0_2 != null) {
                android.widget.Button v0_3 = v0_2.clNullRoot;
                if (v0_3 != null) {
                    v0_3.setVisibility(0);
                }
            }
        }
        android.widget.Button v0_6 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_6 != null) {
            android.widget.Button v0_7 = v0_6.clNullLayout;
            if (v0_7 != null) {
                android.widget.Button v0_8 = v0_7.btAdd;
                if (v0_8 != null) {
                    v0_8.setVisibility(0);
                }
            }
        }
        android.widget.Button v0_10 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_10 != null) {
            android.widget.Button v0_11 = v0_10.clNullLayout;
            if (v0_11 != null) {
                android.widget.Button v0_12 = v0_11.tvNullTips;
                if (v0_12 != null) {
                    v0_12.setVisibility(0);
                }
            }
        }
        android.widget.Button v0_14 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_14 != null) {
            android.widget.Button v0_15 = v0_14.clNullLayout;
            if (v0_15 != null) {
                android.widget.Button v0_16 = v0_15.tvNullTips;
                if (v0_16 != null) {
                    v0_16.setText("暂无关联文档～");
                }
            }
        }
        android.widget.Button v0_18 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_18 != null) {
            android.widget.Button v0_20 = v0_18.clNullLayout;
            if (v0_20 != null) {
                android.widget.Button v0_21 = v0_20.btAdd;
                if (v0_21 != null) {
                    v0_21.setText("去上传");
                }
            }
        }
        android.widget.Button v0_23 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_23 != null) {
            android.widget.Button v0_24 = v0_23.clNullLayout;
            if (v0_24 != null) {
                android.widget.Button v0_25 = v0_24.clNullRoot;
                if (v0_25 != null) {
                    v0_25.setBackground(this.getDrawable(co3.shape_solid_white_r10));
                }
            }
        }
        android.widget.Button v0_27 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_27 != null) {
            android.widget.Button v0_28 = v0_27.clNullLayout;
            if (v0_28 != null) {
                android.widget.Button v0_29 = v0_28.btAdd;
                if (v0_29 != null) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.title, this.getString(com.yunke.lib_common.R$string.company_knowledge_base))) {
                        v1 = 0;
                    }
                    v0_29.setVisibility(v1);
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0, kotlin.Triple p1)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity.initData$lambda$0$0(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.knowledge.KnowledgeActivity p0)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity.setListener$lambda$1(p0);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.knowledge.KnowledgeAdapter(this, this.title);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.window.UploadDialog v0_3 = this.getToolBarView();
        int v1_0 = 8;
        if (v0_3 != null) {
            v0_3.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.window.UploadDialog v0_9 = this.getToolBarView();
        if (v0_9 != null) {
            v0_9.setTitleText(this.title);
        }
        com.yunke.aioutbound.view.window.UploadDialog v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.window.UploadDialog v0_2 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.aioutbound.view.window.UploadDialog v0_4 = v0_2.btUpload;
            if (v0_4 != null) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.title, this.getString(com.yunke.lib_common.R$string.company_knowledge_base))) {
                    com.yunke.module_base.view.activity.view.AppToolBarView v4_2 = this.getToolBarView();
                    if (v4_2 != null) {
                        String v5 = this.getString(com.yunke.lib_common.R$string.manual_input);
                        v5.getClass();
                        com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v4_2, v5, 0, 0, 6, 0);
                    }
                    int v1_3 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
                    if (v1_3 != 0) {
                        int v1_4 = v1_3.tvTips;
                        if (v1_4 != 0) {
                            v1_4.setVisibility(0);
                        }
                    }
                    v1_0 = 0;
                } else {
                    android.widget.TextView v3_3 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
                    if (v3_3 != null) {
                        android.widget.TextView v3_4 = v3_3.tvTips;
                        if (v3_4 != null) {
                            v3_4.setVisibility(8);
                        }
                    }
                }
                v0_4.setVisibility(v1_0);
            }
        }
        com.yunke.aioutbound.view.window.UploadDialog v0_6 = com.yunke.lib_common.util.DisplayUtil.dip2px(this, 1084227584);
        int v1_5 = this.getRecyclerView();
        if (v1_5 != 0) {
            ee.x(v0_6, 0, v0_6, 0, v1_5);
        }
        com.yunke.aioutbound.view.window.UploadDialog v0_8 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) this.viewModel());
        if (v0_8 != null) {
            int v1_6 = this.title;
            v1_6.getClass();
            v0_8.k = v1_6;
            v0_8.loadData(this);
        }
        com.yunke.aioutbound.view.window.UploadDialog v0_11 = new com.yunke.aioutbound.view.window.UploadDialog(this.getContext());
        v0_11.a = new g32(this, 0);
        v0_11.b = new g32(this, 1);
        this.mUploadDialog = v0_11;
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if ((p2 == 4097) && (p3 == -1)) {
            java.util.List v2_5;
            if (p4 == null) {
                v2_5 = 0;
            } else {
                v2_5 = p4.getStringExtra("knowledge_txt_path");
            }
            if ((v2_5 != null) && (v2_5.length() != 0)) {
                StringBuilder v3_3 = new java.io.File(v2_5);
                if (v3_3.exists()) {
                    com.yunke.aioutbound.view.knowledge.KnowledgeViewModel v1_2 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) this.viewModel());
                    if (v1_2 != null) {
                        v1_2.f(kotlin.collections.CollectionsKt.listOf(android.net.Uri.fromFile(v3_3)));
                    }
                } else {
                    com.yunke.aioutbound.view.knowledge.KnowledgeViewModel v1_3 = this.getTAG();
                    v1_3.getClass();
                    StringBuilder v3_5 = new StringBuilder("本地文本文件不存在: ");
                    v3_5.append(v2_5);
                    com.yunke.lib_common.util.LogUtil.e(v1_3, v3_5.toString());
                    return;
                }
            }
        }
        return;
    }

    public void onBackPressed()
    {
        int v0_0 = this.mUploadDialog;
        if ((v0_0 == 0) || (v0_0.isShowing() != 1)) {
            this.mUploadDialog = 0;
            this.finish();
            this.exitFromRight();
            return;
        } else {
            return;
        }
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onItemClick(android.view.View p11, int p12, com.yunke.module_api.bean.KnowledgeBean p13)
    {
        p11.getClass();
        p13.getClass();
        com.yunke.aioutbound.view.knowledge.KnowledgeViewModel v0_1 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_1, new m32(p13, 0), new u(13, v0_1, p13), new q81(17), 1, 0, 0, 1, 48, 0);
        }
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.KnowledgeBean) p3));
        return;
    }

    public void setListener()
    {
        b0 v1_9;
        super.setListener();
        com.yunke.module_base.view.activity.view.AppToolBarView v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        b0 v1_8 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        int v2_0 = 0;
        if (v1_8 == null) {
            v1_9 = 0;
        } else {
            v1_9 = v1_8.btUpload;
        }
        v0_0.setOnTouchListener(v1_9, new g32(this, 2));
        b0 v1_1 = ((com.yunke.aioutbound.databinding.ActivityKnowledgeBinding) this.viewBinding());
        if (v1_1 != null) {
            b0 v1_2 = v1_1.clNullLayout;
            if (v1_2 != null) {
                v2_0 = v1_2.btAdd;
            }
        }
        v0_0.setOnTouchListener(v2_0, new g32(this, 3));
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setMenuListener(new b0(this, 12));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_6.a;
            if (v0_14 != null) {
                v0_14.observe(this, new z(29, new h32(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(29, new h32(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new z(29, new h32(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new z(29, new h32(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.e;
            if (v0_13 != null) {
                v0_13.observe(this, new z(29, new h32(this, 4)));
            }
        }
        return;
    }
}
