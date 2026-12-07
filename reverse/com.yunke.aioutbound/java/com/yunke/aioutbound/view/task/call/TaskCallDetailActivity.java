package com.yunke.aioutbound.view.task.call;
public final class TaskCallDetailActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public String taskId;

    public TaskCallDetailActivity()
    {
        this.taskId = "";
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.call.TaskCallDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.call.TaskCallDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void setData(java.util.List p5)
    {
        if ((p5 == null) || ((((java.util.Collection) p5).isEmpty() ^ 1) != 1)) {
            androidx.recyclerview.widget.RecyclerView v5_2 = ((com.yunke.aioutbound.databinding.ActivityTaskCallDetailBinding) this.viewBinding());
            if (v5_2 != null) {
                androidx.recyclerview.widget.RecyclerView v5_3 = v5_2.recyclerView;
                if (v5_3 != null) {
                    v5_3.setVisibility(8);
                }
            }
            com.yunke.module_base.view.adapter.BaseAdapter v4_2 = ((com.yunke.aioutbound.databinding.ActivityTaskCallDetailBinding) this.viewBinding());
            if (v4_2 != null) {
                com.yunke.module_base.view.adapter.BaseAdapter v4_3 = v4_2.tvNull;
                if (v4_3 != null) {
                    v4_3.setVisibility(0);
                }
            }
            return;
        } else {
            android.widget.TextView v2_1 = ((com.yunke.aioutbound.databinding.ActivityTaskCallDetailBinding) this.viewBinding());
            if (v2_1 != null) {
                android.widget.TextView v2_2 = v2_1.tvNull;
                if (v2_2 != null) {
                    v2_2.setVisibility(8);
                }
            }
            androidx.recyclerview.widget.RecyclerView v1_2 = ((com.yunke.aioutbound.databinding.ActivityTaskCallDetailBinding) this.viewBinding());
            if (v1_2 != null) {
                androidx.recyclerview.widget.RecyclerView v1_3 = v1_2.recyclerView;
                if (v1_3 != null) {
                    v1_3.setVisibility(0);
                }
            }
            this.getMAdapter().setList(p5);
            return;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.call.TaskCallDetailActivity p0, java.util.List p1)
    {
        p0.setData(p1);
        return kotlin.Unit.INSTANCE;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskCallDetailBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.task.call.TaskCallDetailViewModel v0_4 = this.getToolBarView();
        if (v0_4 != null) {
            kotlinx.coroutines.CoroutineScope v1_3 = this.getString(com.yunke.lib_common.R$string.call_detail);
            v1_3.getClass();
            v0_4.setTitleText(v1_3);
        }
        com.yunke.aioutbound.view.task.call.TaskCallDetailViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        this.getMAdapter().setOnItemClickListener(this);
        com.yunke.aioutbound.view.task.call.TaskCallDetailViewModel v0_3 = ((com.yunke.aioutbound.view.task.call.TaskCallDetailViewModel) this.viewModel());
        if (v0_3 != null) {
            String v7_1 = this.taskId;
            v7_1.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new fi4(v0_3, v7_1, 0), 2, 0);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onItemClick(android.view.View p26, int p27, com.yunke.module_db.bean.CallRecordDbBean p28)
    {
        p26.getClass();
        p28.getClass();
        if (p26.getId() != jo3.ibCall) {
            String v1_3;
            if (p28.getCustomerName().length() <= 0) {
                v1_3 = p28.getPhone();
            } else {
                v1_3 = p28.getCustomerName();
            }
            int v2_4 = new android.os.Bundle();
            v2_4.putLong("id", p28.getId());
            v2_4.putString("title", tm2.L(v1_3));
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/CallRecordActivity").with(v2_4).navigation(this);
            return;
        } else {
            if (kotlin.text.StringsKt.P(p28.getPhone(), " ", "").length() != 0) {
                String v1_13 = ((com.yunke.aioutbound.view.task.call.TaskCallDetailViewModel) this.viewModel());
                if (v1_13 != null) {
                    qh v4_0 = this.taskId;
                    v4_0.getClass();
                    String v7 = kotlin.text.StringsKt.P(p28.getPhone(), " ", "");
                    if (!kotlin.text.StringsKt.isBlank(v7)) {
                        String v8;
                        v7.getClass();
                        int v2_9 = y60.e(p28.getCustomerName());
                        if (v2_9.length() != 0) {
                            v8 = v2_9;
                        } else {
                            v8 = 0;
                        }
                        String v9;
                        int v2_11 = y60.e(p28.getCompany());
                        if (v2_11.length() != 0) {
                            v9 = v2_11;
                        } else {
                            v9 = "";
                        }
                        com.yunke.module_api.bean.TaskDetailBean v3_4 = new com.yunke.module_api.bean.TaskDetailBean;
                        v3_4(v7, v8, v9, "", 0, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, 24560, 0);
                        int v2_12 = p28.getTaskId();
                        if (v2_12.length() != 0) {
                            v4_0 = v2_12;
                        }
                        v3_4.setTaskId(v4_0);
                        v3_4.setCustomerId(p28.getCustomerId());
                        int v2_2 = y60.e(p28.getCustomerName());
                        if (v2_2.length() == 0) {
                            v2_2 = 0;
                        }
                        q40.x(this, v7, v2_2, v3_4, new qh(v1_13, 21), 16);
                    } else {
                        v1_13.getToastLd().postValue("号码为空，无法拨号");
                        return;
                    }
                }
            }
            return;
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_db.bean.CallRecordDbBean) p3));
        return;
    }

    public void setListener()
    {
        super.setListener();
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.call.TaskCallDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(19, new eb3(this, 24)));
            }
        }
        return;
    }
}
