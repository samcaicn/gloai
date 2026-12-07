package com.yunke.aioutbound.view.main.task;
public final class TaskListFragment extends com.yunke.module_base.view.fragment.BaseListFragment implements com.yunke.lib_common.listener.OnItemClickListener {
    public final java.util.ArrayList a;
    public int b;
    public Integer c;
    public String d;
    public String e;
    public String f;
    public gj4 g;
    public oi4 h;
    public boolean i;
    public com.yunke.aioutbound.view.main.task.StatisticsAdapter j;
    public androidx.recyclerview.widget.LinearLayoutManager k;
    public boolean l;
    public rj4 m;

    public TaskListFragment()
    {
        this.a = new java.util.ArrayList();
        this.e = "";
        this.f = "";
        this.l = 1;
        return;
    }

    public static final void n(com.yunke.aioutbound.view.main.task.TaskListFragment p8)
    {
        com.yunke.aioutbound.view.main.task.TaskListViewModel v0_0 = p8.getTAG();
        v0_0.getClass();
        int v3_1 = p8.b;
        Integer v4_1 = p8.d;
        String v1_0 = qq0.m("startTime=", p8.e, "  endTime=", p8.f, "   statusValue=");
        v1_0.append(v3_1);
        v1_0.append("  mExecutorId=");
        v1_0.append(v4_1);
        com.yunke.lib_common.util.LogUtil.i(v0_0, v1_0.toString());
        com.yunke.aioutbound.view.main.task.TaskListViewModel v0_2 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) p8.viewModel());
        if (v0_2 != null) {
            String v1_2 = p8.e;
            String v2_1 = p8.f;
            int v3_0 = p8.b;
            Integer v4_0 = p8.c;
            String v8_1 = p8.d;
            v1_2.getClass();
            v2_1.getClass();
            v0_2.setPageNum(1);
            v0_2.h = v1_2;
            v0_2.i = v2_1;
            v0_2.j = v3_0;
            v0_2.k = v4_0;
            if (v8_1 == null) {
                v8_1 = "";
            }
            v0_2.l = v8_1;
            v0_2.c();
        }
        return;
    }

    public final com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.task.AITaskListItemAdapter(this);
    }

    public final androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public final com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public final void initData()
    {
        mq3 v1_27;
        super.initData();
        mq3 v1_24 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v1_24 == null) {
            v1_27 = 0;
        } else {
            v1_27 = v1_24.tvTitle;
        }
        int v2_0 = this.getString(com.yunke.lib_common.R$string.ai_task);
        v2_0.getClass();
        com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v1_27, v2_0, "AI", fn0.a(this.getMContext(), com.yunke.lib_common.R$color.app_theme_color), fn0.a(this.getMContext(), com.yunke.lib_common.R$color.app_title_color));
        this.j = new com.yunke.aioutbound.view.main.task.StatisticsAdapter(new nj4(this));
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_25 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v0_25 != null) {
            com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_26 = v0_25.statisticsView;
            if (v0_26 != null) {
                com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_27 = v0_26.mRecyclerView;
                if (v0_27 != null) {
                    v0_27.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getMContext(), 3));
                }
            }
        }
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_29 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v0_29 != null) {
            com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_30 = v0_29.statisticsView;
            if (v0_30 != null) {
                com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_31 = v0_30.mRecyclerView;
                if (v0_31 != null) {
                    v0_31.setAdapter(this.j);
                }
            }
        }
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_33 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v0_33 != null) {
            com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_34 = v0_33.statisticsView;
            if (v0_34 != null) {
                com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_35 = v0_34.tvDayStatistics;
                if (v0_35 != null) {
                    v0_35.setText(this.getString(com.yunke.lib_common.R$string.today_task_statistics));
                }
            }
        }
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_37 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getMContext(), 1084227584);
        int v2_15 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v2_15 != 0) {
            int v2_16 = v2_15.recyclerView;
            if (v2_16 != 0) {
                ee.x(v0_37, 0, v0_37, 0, v2_16);
            }
        }
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_39 = this.getString(com.yunke.lib_common.R$string.all);
        v0_39.getClass();
        int v2_18 = this.a;
        v2_18.add(v0_39);
        v2_18.add(com.yunke.module_api.bean.TaskEnum.NOT_STARTED.getValue(this.getMContext()));
        v2_18.add(com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getValue(this.getMContext()));
        v2_18.add(com.yunke.module_api.bean.TaskEnum.PAUSE.getValue(this.getMContext()));
        v2_18.add(com.yunke.module_api.bean.TaskEnum.EXPIRED.getValue(this.getMContext()));
        v2_18.add(com.yunke.module_api.bean.TaskEnum.COMPLETE.getValue(this.getMContext()));
        v2_18.add(com.yunke.module_api.bean.TaskEnum.TERMINATED.getValue(this.getMContext()));
        this.d = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_11 = new androidx.recyclerview.widget.LinearLayoutManager(this.getMContext());
        this.k = v0_11;
        mq3 v1_0 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getMContext(), 1084227584);
        int v2_4 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v2_4 != 0) {
            int v2_5 = v2_4.recyclerView;
            if (v2_5 != 0) {
                ee.x(0, 0, v1_0, 0, v2_5);
            }
        }
        mq3 v1_2 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v1_2 != null) {
            mq3 v1_3 = v1_2.recyclerView;
            if (v1_3 != null) {
                v1_3.setLayoutManager(v0_11);
            }
        }
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_13 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v0_13 != null) {
            com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_14 = v0_13.recyclerView;
            if (v0_14 != null) {
                v0_14.addOnScrollListener(new mj4(this));
            }
        }
        this.h = new oi4(this.getMContext());
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_18 = new java.util.ArrayList();
        v0_18.add(this.getMContext().getString(com.yunke.lib_common.R$string.all));
        v0_18.add(this.getMContext().getString(com.yunke.lib_common.R$string.today));
        v0_18.add(this.getMContext().getString(com.yunke.lib_common.R$string.three_days));
        v0_18.add(this.getMContext().getString(com.yunke.lib_common.R$string.last_seven_days));
        mq3 v1_15 = this.h;
        if (v1_15 != null) {
            int v2_11 = new java.util.ArrayList();
            java.util.ArrayList v4_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_18));
            int v5_2 = v0_18.size();
            int v6_0 = 0;
            int v7 = 0;
            while (v7 < v5_2) {
                String v8_0 = v0_18.get(v7);
                v7++;
                int v9 = (v6_0 + 1);
                if (v6_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                String v8_1 = ((String) v8_0);
                v4_6.add(Boolean.valueOf(v2_11.add(new jz0(v8_1, 0, kotlin.jvm.internal.Intrinsics.areEqual(v8_1, "")))));
                v6_0 = v9;
            }
            com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_19 = v1_15.b;
            if (v0_19 != null) {
                v0_19.setList(v2_11);
            }
        }
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_20 = this.h;
        if (v0_20 != null) {
            v0_20.setOnDismissListener(new jj4());
        }
        com.yunke.aioutbound.view.window.adapter.TaskDateAdapter v0_21 = this.h;
        if (v0_21 != null) {
            v0_21.g = new mq3(this, 7);
        }
        this.refreshNetwork();
        return;
    }

    public final void loadData()
    {
        return;
    }

    public final void o(String p4, java.util.ArrayList p5)
    {
        String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        android.content.Context v3_1 = this.getMContext();
        android.os.Bundle v1_2 = new android.os.Bundle();
        v1_2.putString("title", p4);
        if (p5 != null) {
            v1_2.putIntegerArrayList("callStatusList", p5);
        }
        v1_2.putString("callDateStart", v0_2);
        v1_2.putString("callDateEnd", v0_2);
        ee.z(v3_1, "/App/IntentionActivity", v1_2, v3_1);
        return;
    }

    public final void onItemClick(android.view.View p10, int p11, Object p12)
    {
        p10.getClass();
        ((com.yunke.module_api.bean.TaskBean) p12).getClass();
        int v0_4 = p10.getId();
        android.widget.TextView v2_0 = 0;
        if (v0_4 != jo3.ibMore) {
            if (v0_4 != jo3.tvStart) {
                boolean v9_1 = this.getMContext();
                android.os.Bundle v10_2 = new android.os.Bundle();
                v10_2.putString("taskId", ((com.yunke.module_api.bean.TaskBean) p12).getId());
                v10_2.putString("title", ((com.yunke.module_api.bean.TaskBean) p12).getTaskName());
                ee.z(v9_1, "/App/AITaskDetailActivity", v10_2, v9_1);
                return;
            } else {
                android.os.Bundle v10_4 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
                if (v10_4 != null) {
                    int v0_3 = new l2(this, p11, ((com.yunke.module_api.bean.TaskBean) p12));
                    boolean v9_5 = ((com.yunke.module_api.bean.TaskBean) p12).getCustomerSource();
                    if ((!v9_5) || (v9_5.intValue() != 4)) {
                        boolean v9_7 = ((com.yunke.module_api.bean.TaskBean) p12).getCustomerSource();
                        if (((!v9_7) || (v9_7.intValue() != 5)) && (!tm2.y0(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()))) {
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v10_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new vj4(v10_4, v0_3, 0), 2, 0);
                            return;
                        }
                    }
                    v0_3.invoke();
                }
            }
        } else {
            if (this.m == null) {
                kotlinx.coroutines.CoroutineScope v3_9;
                lj4 v1_25 = this.getMContext();
                v1_25.getClass();
                android.view.View v11_14 = new rj4(v1_25, 0, 0);
                kotlinx.coroutines.CoroutineScope v3_8 = com.yunke.aioutbound.databinding.WindowPpTaskListBinding.inflate(android.view.LayoutInflater.from(v1_25));
                v11_14.a = v3_8;
                if (v3_8 == null) {
                    v3_9 = 0;
                } else {
                    v3_9 = v3_8.getRoot();
                }
                qj4 v5_6;
                v11_14.setContentView(v3_9);
                v11_14.setWidth(-2);
                v11_14.setHeight(-2);
                v11_14.setOutsideTouchable(1);
                kotlinx.coroutines.CoroutineDispatcher v4_3 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
                qj4 v5_5 = v11_14.a;
                if (v5_5 == null) {
                    v5_6 = 0;
                } else {
                    v5_6 = v5_5.tvEndTask;
                }
                qj4 v5_8;
                v4_3.setOnClickListener(v5_6, new qj4(v11_14, v1_25, 0));
                qj4 v5_7 = v11_14.a;
                if (v5_7 == null) {
                    v5_8 = 0;
                } else {
                    v5_8 = v5_7.tvTaskConfig;
                }
                v4_3.setOnClickListener(v5_8, new qj4(v11_14, v1_25, 1));
                qj4 v5_0 = v11_14.a;
                if (v5_0 != null) {
                    v2_0 = v5_0.tvEditTask;
                }
                v4_3.setOnClickListener(v2_0, new qj4(v11_14, v1_25, 2));
                this.m = v11_14;
                v11_14.b = new pj4(this, ((com.yunke.module_api.bean.TaskBean) p12));
                v11_14.setOnDismissListener(new lj4(this, 1));
            }
            android.view.View v11_1 = this.m;
            if (v11_1 != null) {
                s12.u("name=", ((com.yunke.module_api.bean.TaskBean) p12).getTaskName(), "   taskBean=", ((com.yunke.module_api.bean.TaskBean) p12).getTaskStatus(), "任务状态");
                android.widget.TextView v2_2 = com.yunke.module_api.bean.TaskEnum.NOT_STARTED;
                if ((((com.yunke.module_api.bean.TaskBean) p12).getTaskStatus() != v2_2.getKey()) && ((((com.yunke.module_api.bean.TaskBean) p12).getTaskStatus() != com.yunke.module_api.bean.TaskEnum.PAUSE.getKey()) && (((com.yunke.module_api.bean.TaskBean) p12).isPaused() != com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType()))) {
                    lj4 v1_8 = v11_1.a;
                    if (v1_8 != null) {
                        lj4 v1_9 = v1_8.tvEditTask;
                        if (v1_9 != null) {
                            v1_9.setVisibility(8);
                        }
                    }
                    lj4 v1_10 = v11_1.a;
                    if (v1_10 != null) {
                        lj4 v1_11 = v1_10.editView;
                        if (v1_11 != null) {
                            v1_11.setVisibility(8);
                        }
                    }
                } else {
                    lj4 v1_12 = v11_1.a;
                    if (v1_12 != null) {
                        lj4 v1_13 = v1_12.tvEditTask;
                        if (v1_13 != null) {
                            v1_13.setVisibility(0);
                        }
                    }
                    lj4 v1_14 = v11_1.a;
                    if (v1_14 != null) {
                        lj4 v1_15 = v1_14.editView;
                        if (v1_15 != null) {
                            v1_15.setVisibility(0);
                        }
                    }
                }
                if ((((com.yunke.module_api.bean.TaskBean) p12).getTaskStatus() != v2_2.getKey()) && ((((com.yunke.module_api.bean.TaskBean) p12).getTaskStatus() != com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey()) && (((com.yunke.module_api.bean.TaskBean) p12).getTaskStatus() != com.yunke.module_api.bean.TaskEnum.PAUSE.getKey()))) {
                    android.widget.TextView v12_3 = v11_1.a;
                    if (v12_3 != null) {
                        android.widget.TextView v12_4 = v12_3.tvEndTask;
                        if (v12_4 != null) {
                            v12_4.setVisibility(8);
                        }
                    }
                    android.view.View v11_4 = v11_1.a;
                    if (v11_4 != null) {
                        android.view.View v11_5 = v11_4.endView;
                        if (v11_5 != null) {
                            v11_5.setVisibility(8);
                        }
                    }
                } else {
                    android.widget.TextView v12_5 = v11_1.a;
                    if (v12_5 != null) {
                        android.widget.TextView v12_6 = v12_5.tvEndTask;
                        if (v12_6 != null) {
                            v12_6.setVisibility(0);
                        }
                    }
                    android.view.View v11_6 = v11_1.a;
                    if (v11_6 != null) {
                        android.view.View v11_7 = v11_6.endView;
                        if (v11_7 != null) {
                            v11_7.setVisibility(0);
                        }
                    }
                }
            }
            android.view.View v11_8 = this.m;
            if (v11_8 != null) {
                lj4 v1_22 = (com.yunke.lib_common.util.DisplayUtil.dip2px(this.getMContext(), 1084227584) + p10.getWidth());
                boolean v9_4 = (- com.yunke.lib_common.util.DisplayUtil.dip2px(this.getMContext(), 1097859072));
                android.widget.TextView v12_11 = v11_8.getContentView().getWidth();
                if (v12_11 == null) {
                    v11_8.getContentView().measure(android.view.View$MeasureSpec.makeMeasureSpec(0, 0), android.view.View$MeasureSpec.makeMeasureSpec(0, 0));
                    v12_11 = v11_8.getContentView().getMeasuredWidth();
                }
                v11_8.showAsDropDown(p10, (v1_22 - v12_11), v9_4);
                return;
            }
        }
        return;
    }

    public final void onPause()
    {
        super.onPause();
        String v1_1 = this.getTAG();
        v1_1.getClass();
        com.yunke.lib_common.util.LogUtil.i(v1_1, "onPause");
        return;
    }

    public final void onResume()
    {
        super.onResume();
        int v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.i(v0_0, "onResume");
        if (this.i) {
            this.i = 0;
            this.p();
            com.scwang.smart.refresh.layout.SmartRefreshLayout v2_2 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
            if (v2_2 != null) {
                com.scwang.smart.refresh.layout.SmartRefreshLayout v2_3 = v2_2.refreshLayout;
                if (v2_3 != null) {
                    v2_3.autoRefresh();
                }
            }
        }
        return;
    }

    public final void onStop()
    {
        super.onStop();
        String v1_1 = this.getTAG();
        v1_1.getClass();
        com.yunke.lib_common.util.LogUtil.i(v1_1, "onStop");
        return;
    }

    public final void p()
    {
        this.b = 0;
        this.e = "";
        this.f = "";
        this.d = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvAll;
            if (v0_3 != null) {
                v0_3.setText(this.getString(com.yunke.lib_common.R$string.all));
            }
        }
        return;
    }

    public final void q()
    {
        String v0_4;
        String v0_0 = this.k;
        if (v0_0 == null) {
            v0_4 = -1;
        } else {
            v0_4 = v0_0.findFirstVisibleItemPosition();
        }
        if (v0_4 != -1) {
            String v0_2 = ((com.yunke.module_api.bean.TaskBean) this.getMAdapter().getItem(v0_4));
            if (v0_2 != null) {
                android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
                if (v2_2 != null) {
                    android.widget.TextView v2_3 = v2_2.tvTime;
                    if (v2_3 != null) {
                        v2_3.setText(v0_2.getCreateDate());
                    }
                }
            }
        }
        return;
    }

    public final void refreshNetwork()
    {
        com.yunke.aioutbound.view.main.task.TaskListViewModel v1_1 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
        if (v1_1 != null) {
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_1, new wj4(2, 0), new sj4(v1_1, 2), 0, 1, 0, 0, 0, 116, 0);
        }
        com.yunke.aioutbound.view.main.task.TaskListViewModel v0_2 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.loadData(this.getMContext());
        }
        return;
    }

    public final void setListener()
    {
        kj4 v1_0;
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        kj4 v1_11 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_11 == null) {
            v1_0 = 0;
        } else {
            kj4 v1_21 = v1_11.clNullLayout;
            if (v1_21 == null) {
            } else {
                v1_0 = v1_21.btAdd;
            }
        }
        kj4 v1_3;
        v0.setOnTouchListener(v1_0, new kj4(this, 0));
        kj4 v1_2 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v1_2 == null) {
            v1_3 = 0;
        } else {
            v1_3 = v1_2.ibAddTask;
        }
        kj4 v1_8;
        v0.setOnTouchListener(v1_3, new kj4(this, 1));
        kj4 v1_5 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_8 = 0;
        } else {
            kj4 v1_6 = v1_5.statisticsView;
            if (v1_6 == null) {
            } else {
                v1_8 = v1_6.tvStatisticsReport;
            }
        }
        kj4 v1_12;
        v0.setOnClickListener(v1_8, new kj4(this, 2));
        kj4 v1_10 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v1_10 == null) {
            v1_12 = 0;
        } else {
            v1_12 = v1_10.tvAll;
        }
        kj4 v1_15;
        v0.setOnClickListener(v1_12, new kj4(this, 3));
        kj4 v1_14 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v1_14 == null) {
            v1_15 = 0;
        } else {
            v1_15 = v1_14.tvTitle;
        }
        v0.setOnTouchListener(v1_15, new yo1(28));
        kj4 v1_17 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) this.viewBinding());
        if (v1_17 != null) {
            kj4 v1_18 = v1_17.statisticsView;
            if (v1_18 != null) {
                v2 = v1_18.tvUpdateTime;
            }
        }
        v0.setOnClickListener(v2, new kj4(this, 4));
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
        if (v0_7 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_15 = v0_7.b;
            if (v0_15 != null) {
                v0_15.observe(this, new k04(15, new ij4(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
        if (v0_2 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_3 = v0_2.d;
            if (v0_3 != null) {
                v0_3.observe(this, new k04(15, new ij4(this, 1)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_8 = v0_6.a;
            if (v0_8 != null) {
                v0_8.observe(this, new k04(15, new ij4(this, 2)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
        if (v0_10 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_11 = v0_10.g;
            if (v0_11 != null) {
                v0_11.observe(this, new k04(15, new ij4(this, 3)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_13 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
        if (v0_13 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_14 = v0_13.e;
            if (v0_14 != null) {
                v0_14.observe(this, new k04(15, new ij4(this, 4)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_17 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
        if (v0_17 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_18 = v0_17.f;
            if (v0_18 != null) {
                v0_18.observe(this, new k04(15, new ij4(this, 5)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_19 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_19.with("event_refresh_task_list").observe(this, new k04(15, new ij4(this, 6)));
        v0_19.with("event_call_end").observe(this, new k04(15, new ij4(this, 7)));
        ij4 v2_20 = ((com.yunke.aioutbound.view.main.task.TaskListViewModel) this.viewModel());
        if (v2_20 != null) {
            ij4 v2_21 = v2_20.c;
            if (v2_21 != null) {
                v2_21.observe(this, new k04(15, new ij4(this, 8)));
            }
        }
        v0_19.with("event_check_account").observe(this, new k04(15, new ij4(this, 9)));
        return;
    }

    public final void setUserVisibleHint(boolean p3)
    {
        super.setUserVisibleHint(p3);
        String v2_1 = this.getTAG();
        v2_1.getClass();
        StringBuilder v0_1 = new StringBuilder("isVisibleToUser=");
        v0_1.append(p3);
        com.yunke.lib_common.util.LogUtil.i(v2_1, v0_1.toString());
        return;
    }
}
