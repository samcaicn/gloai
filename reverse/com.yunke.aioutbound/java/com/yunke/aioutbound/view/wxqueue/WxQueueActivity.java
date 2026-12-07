package com.yunke.aioutbound.view.wxqueue;
public final class WxQueueActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity {
    private final String TAG;
    private final s35 adapter;
    private String taskId;
    private final com.yunke.aioutbound.view.wxqueue.WxQueueViewModel viewModel;

    public WxQueueActivity()
    {
        this.TAG = "WxQueueActivity";
        this.viewModel = new com.yunke.aioutbound.view.wxqueue.WxQueueViewModel();
        this.adapter = new s35();
        return;
    }

    public static synthetic kotlin.Unit h(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.wxqueue.WxQueueActivity.initData$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit i(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.wxqueue.WxQueueActivity.initData$lambda$1(p0, p1);
    }

    private static final kotlin.Unit initData$lambda$0(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p1, java.util.List p2)
    {
        kotlin.Unit v1_1 = p1.adapter;
        p2.getClass();
        v1_1.getClass();
        java.util.ArrayList v0 = v1_1.a;
        v0.clear();
        v0.addAll(((java.util.Collection) p2));
        v1_1.notifyDataSetChanged();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$1(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, String p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.databinding.ActivityWxQueueBinding) p0.viewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.tvProgress;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$2(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p1, String p2)
    {
        kotlin.Unit v1_4;
        kotlin.Unit v1_3 = ((com.yunke.aioutbound.databinding.ActivityWxQueueBinding) p1.viewBinding());
        if (v1_3 == null) {
            v1_4 = 0;
        } else {
            v1_4 = v1_3.tvStatus;
        }
        if ((p2 != 0) && (p2.length() != 0)) {
            if (v1_4 != null) {
                v1_4.setText(p2);
            }
            if (v1_4 != null) {
                v1_4.setVisibility(0);
            }
        } else {
            if (v1_4 != null) {
                v1_4.setVisibility(8);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$3(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p3, Boolean p4)
    {
        int v0_2;
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityWxQueueBinding) p3.viewBinding());
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.btnExecute;
        }
        if (!p4.booleanValue()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.viewModel.l.getValue(), Boolean.TRUE)) {
                if (v0_2 != 0) {
                    v0_2.setText(p3.getString(com.yunke.lib_common.R$string.batch_execute));
                }
                if (v0_2 != 0) {
                    v0_2.setEnabled(1);
                }
                if (v0_2 != 0) {
                    v0_2.setOnClickListener(new r35(p3, 3));
                }
            } else {
                if (v0_2 != 0) {
                    v0_2.setText(p3.getString(com.yunke.lib_common.R$string.wx_queue_completed));
                }
                if (v0_2 != 0) {
                    v0_2.setEnabled(0);
                }
                if (v0_2 != 0) {
                    v0_2.setOnClickListener(0);
                }
            }
        } else {
            if (v0_2 != 0) {
                v0_2.setText(p3.getString(com.yunke.lib_common.R$string.wx_queue_stop));
            }
            if (v0_2 != 0) {
                v0_2.setOnClickListener(new r35(p3, 2));
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final void initData$lambda$3$0(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p2, android.view.View p3)
    {
        String v2_1 = p2.viewModel;
        v2_1.m = 1;
        kotlinx.coroutines.Job v0 = v2_1.n;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        com.yunke.lib_common.util.LogUtil.w(v2_1.a, "用户请求停止批量执行");
        return;
    }

    private static final void initData$lambda$3$1(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p1, android.view.View p2)
    {
        p2 = p1.viewModel;
        int v0_0 = p1.taskId;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskId");
            v0_0 = 0;
        }
        p2.e(p1, v0_0);
        return;
    }

    public static synthetic void j(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.wxqueue.WxQueueActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic void k(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.wxqueue.WxQueueActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void l(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.wxqueue.WxQueueActivity.initData$lambda$3$0(p0, p1);
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.wxqueue.WxQueueActivity.initData$lambda$3$1(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.wxqueue.WxQueueActivity.initData$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.wxqueue.WxQueueActivity.initData$lambda$0(p0, p1);
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p0, android.view.View p1)
    {
        p0.finish();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p1, android.view.View p2)
    {
        p2 = p1.viewModel;
        int v0_0 = p1.taskId;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskId");
            v0_0 = 0;
        }
        p2.e(p1, v0_0);
        return;
    }

    public String getTAG()
    {
        return this.TAG;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.wxqueue.WxQueueViewModel v0_11 = this.getIntent().getStringExtra("taskId");
        if (v0_11 == null) {
            v0_11 = "";
        }
        this.taskId = v0_11;
        if (v0_11.length() != 0) {
            com.yunke.aioutbound.view.wxqueue.WxQueueViewModel v0_2 = ((com.yunke.aioutbound.databinding.ActivityWxQueueBinding) this.viewBinding());
            if (v0_2 != null) {
                com.yunke.aioutbound.view.wxqueue.WxQueueViewModel v0_3 = v0_2.rvQueue;
                if (v0_3 != null) {
                    v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
                }
            }
            com.yunke.aioutbound.view.wxqueue.WxQueueViewModel v0_5 = ((com.yunke.aioutbound.databinding.ActivityWxQueueBinding) this.viewBinding());
            if (v0_5 != null) {
                com.yunke.aioutbound.view.wxqueue.WxQueueViewModel v0_6 = v0_5.rvQueue;
                if (v0_6 != null) {
                    v0_6.setAdapter(this.adapter);
                }
            }
            this.viewModel.d.observe(this, new k04(20, new q35(this, 0)));
            this.viewModel.f.observe(this, new k04(20, new q35(this, 1)));
            this.viewModel.h.observe(this, new k04(20, new q35(this, 2)));
            this.viewModel.j.observe(this, new k04(20, new q35(this, 3)));
            com.yunke.aioutbound.view.wxqueue.WxQueueViewModel v0_16 = this.viewModel;
            s35 v9_1 = this.taskId;
            if (v9_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskId");
                v9_1 = 0;
            }
            v0_16.getClass();
            v9_1.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(v0_16.b, 0, 0, new w35(v9_1, v0_16, 0), 3, 0);
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.e(this.getTAG(), "taskId 为空，关闭页面");
            this.finish();
            return;
        }
    }

    public void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityWxQueueBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.ibBack;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new r35(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityWxQueueBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.btnExecute;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new r35(this, 1));
            }
        }
        return;
    }
}
