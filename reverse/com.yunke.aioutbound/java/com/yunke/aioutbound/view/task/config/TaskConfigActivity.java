package com.yunke.aioutbound.view.task.config;
public final class TaskConfigActivity extends com.yunke.module_base.view.activity.BaseListActivity {
    public String id;

    public TaskConfigActivity()
    {
        this.id = "";
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.config.TaskConfigActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.config.TaskConfigActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.config.TaskConfigActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.getMAdapter();
        p1.getClass();
        v0_1.setList(p1);
        return kotlin.Unit.INSTANCE;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.task.config.TaskConfigAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityTaskConfigBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.task.config.TaskConfigViewModel v0_3 = this.getToolBarView();
        if (v0_3 != null) {
            android.content.Context v1_5 = this.getString(com.yunke.lib_common.R$string.config_details);
            v1_5.getClass();
            v0_3.setTitleText(v1_5);
        }
        com.yunke.aioutbound.view.task.config.TaskConfigViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.task.config.TaskConfigViewModel v0_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        android.content.Context v1_2 = this.getRecyclerView();
        if (v1_2 != null) {
            ee.x(v0_2, 0, v0_2, 0, v1_2);
        }
        com.yunke.aioutbound.view.task.config.TaskConfigViewModel v0_5 = ((com.yunke.aioutbound.view.task.config.TaskConfigViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.b(this.getContext(), this.id);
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

    public void setListener()
    {
        super.setListener();
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.config.TaskConfigViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(20, new eb3(this, 25)));
            }
        }
        return;
    }
}
