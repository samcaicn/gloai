package com.yunke.aioutbound.view.main.call;
public final class CallDetailActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private gj4 mFilterPpWindow;
    public String phone;
    private java.util.List popupList;
    public String taskId;
    private float wkDownRawX;
    private float wkDownRawY;
    private float wkDownX;
    private float wkDownY;

    public CallDetailActivity()
    {
        this.phone = "";
        this.taskId = "";
        this.popupList = new java.util.ArrayList();
        return;
    }

    public static final synthetic void access$getTypeData(com.yunke.aioutbound.view.main.call.CallDetailActivity p0, String p1)
    {
        p0.getTypeData(p1);
        return;
    }

    private final void getTypeData(String p3)
    {
        String v0_4 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
        if (v0_4 != null) {
            String v0_7 = v0_4.tvExecutor;
            if (v0_7 != null) {
                v0_7.setText(p3);
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, this.getString(com.yunke.lib_common.R$string.hang_up_voluntarily))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, this.getString(com.yunke.lib_common.R$string.customer_hung_up))) {
                com.yunke.aioutbound.view.main.call.CallDetailViewModel v3_3 = ((com.yunke.aioutbound.view.main.call.CallDetailViewModel) this.viewModel());
                if (v3_3 != null) {
                    v3_3.b(0, this.phone, this.taskId);
                }
            } else {
                com.yunke.aioutbound.view.main.call.CallDetailViewModel v3_5 = ((com.yunke.aioutbound.view.main.call.CallDetailViewModel) this.viewModel());
                if (v3_5 != null) {
                    v3_5.b(hq1.b.a(), this.phone, this.taskId);
                    return;
                }
            }
        } else {
            com.yunke.aioutbound.view.main.call.CallDetailViewModel v3_7 = ((com.yunke.aioutbound.view.main.call.CallDetailViewModel) this.viewModel());
            if (v3_7 != null) {
                v3_7.b(hq1.a.a(), this.phone, this.taskId);
                return;
            }
        }
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.call.CallDetailActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.call.CallDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.call.CallDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.call.CallDetailActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.call.CallDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.call.CallDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic void r(com.yunke.aioutbound.view.main.call.CallDetailActivity p0)
    {
        com.yunke.aioutbound.view.main.call.CallDetailActivity.showPopupWindow$lambda$0(p0);
        return;
    }

    public static synthetic boolean s(com.yunke.aioutbound.view.main.call.CallDetailActivity p0, int p1, android.view.View p2, android.view.MotionEvent p3)
    {
        return com.yunke.aioutbound.view.main.call.CallDetailActivity.setListener$lambda$2(p0, p1, p2, p3);
    }

    private final void setData(java.util.List p5)
    {
        if ((p5 == null) || ((((java.util.Collection) p5).isEmpty() ^ 1) != 1)) {
            androidx.recyclerview.widget.RecyclerView v5_2 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
            if (v5_2 != null) {
                androidx.recyclerview.widget.RecyclerView v5_3 = v5_2.recyclerView;
                if (v5_3 != null) {
                    v5_3.setVisibility(8);
                }
            }
            com.yunke.module_base.view.adapter.BaseAdapter v4_2 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
            if (v4_2 != null) {
                com.yunke.module_base.view.adapter.BaseAdapter v4_3 = v4_2.tvNull;
                if (v4_3 != null) {
                    v4_3.setVisibility(0);
                }
            }
            return;
        } else {
            android.widget.TextView v2_1 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
            if (v2_1 != null) {
                android.widget.TextView v2_2 = v2_1.tvNull;
                if (v2_2 != null) {
                    v2_2.setVisibility(8);
                }
            }
            androidx.recyclerview.widget.RecyclerView v1_2 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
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

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.call.CallDetailActivity p0)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.main.call.CallDetailActivity p1)
    {
        int v0_2;
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) p1.viewBinding());
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.tvExecutor;
        }
        v0_2.getClass();
        p1.showPopupWindow(v0_2);
        return kotlin.Unit.INSTANCE;
    }

    private static final boolean setListener$lambda$2(com.yunke.aioutbound.view.main.call.CallDetailActivity p4, int p5, android.view.View p6, android.view.MotionEvent p7)
    {
        float v0_0 = p7.getActionMasked();
        if (v0_0 == 0) {
            p4.wkDownRawX = p7.getRawX();
            p4.wkDownRawY = p7.getRawY();
            p4.wkDownX = p6.getX();
            p4.wkDownY = p6.getY();
            return 1;
        } else {
            if (v0_0 != 1) {
                if (v0_0 == 2) {
                    float v5_4;
                    float v5_3 = p6.getParent();
                    if (!(v5_3 instanceof android.view.ViewGroup)) {
                        v5_4 = 0;
                    } else {
                        v5_4 = ((android.view.ViewGroup) v5_3);
                    }
                    float v0_2;
                    if (v5_4 == 0) {
                        v0_2 = 0;
                    } else {
                        v0_2 = v5_4.getWidth();
                    }
                    float v5_5;
                    float v0_5 = ((float) kotlin.ranges.RangesKt.coerceAtLeast((v0_2 - p6.getWidth()), 0));
                    if (v5_4 == 0) {
                        v5_5 = 0;
                    } else {
                        v5_5 = v5_4.getHeight();
                    }
                    float v5_8 = ((float) kotlin.ranges.RangesKt.coerceAtLeast((v5_5 - p6.getHeight()), 0));
                    p6.setX(kotlin.ranges.RangesKt.coerceIn(((p7.getRawX() + p4.wkDownX) - p4.wkDownRawX), 0, v0_5));
                    p6.setY(kotlin.ranges.RangesKt.coerceIn(((p7.getRawY() + p4.wkDownY) - p4.wkDownRawY), 0, v5_8));
                    return 1;
                } else {
                    if (v0_0 != 3) {
                        return 0;
                    }
                }
            }
            if ((p7.getActionMasked() == 1) && ((Math.abs((p7.getRawX() - p4.wkDownRawX)) < ((float) p5)) && (Math.abs((p7.getRawY() - p4.wkDownRawY)) < ((float) p5)))) {
                p6.performClick();
                float v5_13 = p4.getContext();
                float v4_3 = p4.phone;
                v5_13.getClass();
                a75.n(v5_13, v4_3);
            }
            return 1;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.call.CallDetailActivity p0, java.util.List p1)
    {
        p0.setData(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.call.CallDetailActivity p0, Boolean p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.ivWorker;
            if (v0_4 != null) {
                int v1_1;
                if (!p1.booleanValue()) {
                    v1_1 = 8;
                } else {
                    v1_1 = 0;
                }
                v0_4.setVisibility(v1_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showPopupWindow(android.view.View p6)
    {
        cs2 v0_0 = this.mFilterPpWindow;
        if ((v0_0 == null) || (v0_0.isShowing() != 1)) {
            CharSequence v2_2;
            int v1_7 = this.getContext();
            CharSequence v2_1 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
            String v3 = 0;
            if (v2_1 == null) {
                v2_2 = 0;
            } else {
                v2_2 = v2_1.tvExecutor;
            }
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v1_7, v2_2, ep3.ic_task_list_up);
            cs2 v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
            if (v0_2 != null) {
                cs2 v0_3 = v0_2.tvExecutor;
                if (v0_3 != null) {
                    v0_3.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                }
            }
            cs2 v0_5 = this.mFilterPpWindow;
            if (v0_5 == null) {
                cs2 v0_7 = new gj4(this.getContext());
                this.mFilterPpWindow = v0_7;
                int v1_3 = this.popupList;
                CharSequence v2_5 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
                if (v2_5 != null) {
                    CharSequence v2_6 = v2_5.tvExecutor;
                    if (v2_6 != null) {
                        CharSequence v2_7 = v2_6.getText();
                        if (v2_7 != null) {
                            v3 = v2_7.toString();
                        }
                    }
                }
                v0_7.b(v1_3, v3);
                cs2 v0_8 = this.mFilterPpWindow;
                if (v0_8 != null) {
                    v0_8.showAsDropDown(p6);
                }
                gj4 v6_1 = this.mFilterPpWindow;
                if (v6_1 != null) {
                    v6_1.setOnDismissListener(new lj4(this, 2));
                }
                gj4 v6_2 = this.mFilterPpWindow;
                if (v6_2 != null) {
                    v6_2.d = new cs2(this, 5);
                }
            } else {
                v0_5.showAsDropDown(p6);
                return;
            }
        } else {
            gj4 v5_1 = this.mFilterPpWindow;
            if (v5_1 != null) {
                v5_1.a(0);
                return;
            }
        }
        return;
    }

    private static final void showPopupWindow$lambda$0(com.yunke.aioutbound.view.main.call.CallDetailActivity p3)
    {
        com.yunke.lib_common.text.TextViewUtil v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) p3.viewBinding());
        if (v0_2 != null) {
            com.yunke.lib_common.text.TextViewUtil v0_3 = v0_2.tvExecutor;
            if (v0_3 != null) {
                v0_3.setTextColor(fn0.a(p3.getContext(), com.yunke.lib_common.R$color.color_748194));
            }
        }
        int v3_3;
        int v1_1 = p3.getContext();
        int v3_2 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) p3.viewBinding());
        if (v3_2 == 0) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.tvExecutor;
        }
        com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v1_1, v3_3, ep3.ic_task_list_down);
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.main.call.CallDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.call.CallDetailActivity.setListener$lambda$0(p0);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        this.getMAdapter().setOnItemClickListener(this);
        com.yunke.aioutbound.view.main.call.CallDetailViewModel v0_7 = this.popupList;
        kotlinx.coroutines.CoroutineScope v1_7 = this.getString(com.yunke.lib_common.R$string.all);
        v1_7.getClass();
        v0_7.add(v1_7);
        com.yunke.aioutbound.view.main.call.CallDetailViewModel v0_0 = this.popupList;
        kotlinx.coroutines.CoroutineScope v1_1 = this.getString(com.yunke.lib_common.R$string.hang_up_voluntarily);
        v1_1.getClass();
        v0_0.add(v1_1);
        com.yunke.aioutbound.view.main.call.CallDetailViewModel v0_1 = this.popupList;
        kotlinx.coroutines.CoroutineScope v1_3 = this.getString(com.yunke.lib_common.R$string.customer_hung_up);
        v1_3.getClass();
        v0_1.add(v1_3);
        com.yunke.aioutbound.view.main.call.CallDetailViewModel v0_4 = ((com.yunke.aioutbound.view.main.call.CallDetailViewModel) this.viewModel());
        if (v0_4 != null) {
            v0_4.b(0, this.phone, this.taskId);
        }
        com.yunke.aioutbound.view.main.call.CallDetailViewModel v0_6 = ((com.yunke.aioutbound.view.main.call.CallDetailViewModel) this.viewModel());
        if (v0_6 != null) {
            String v7_1 = this.phone;
            v7_1.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_6), kotlinx.coroutines.Dispatchers.getIO(), 0, new l30(v0_6, v7_1, 0), 2, 0);
        }
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onItemClick(android.view.View p8, int p9, com.yunke.module_db.bean.CallRecordDbBean p10)
    {
        p8.getClass();
        p10.getClass();
        if (p8.getId() != jo3.ibCall) {
            androidx.lifecycle.MutableLiveData v7_1 = p10.getCustomerName();
            if (v7_1.length() == 0) {
                v7_1 = p10.getPhone();
            }
            String v8_3 = new android.os.Bundle();
            v8_3.putLong("id", p10.getId());
            v8_3.putString("title", tm2.L(v7_1));
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/CallRecordActivity").with(v8_3).navigation(this);
            return;
        } else {
            long v2_1 = kotlin.text.StringsKt.P(p10.getPhone(), " ", "");
            if (v2_1.length() != 0) {
                String v8_7 = p10.getCustomerName();
                if (v8_7.length() == 0) {
                    v8_7 = p10.getPhone();
                }
                String v8_9 = ((com.yunke.aioutbound.view.main.call.CallDetailViewModel) this.viewModel());
                if (v8_9 != null) {
                    if (!kotlin.text.StringsKt.isBlank(v2_1)) {
                        q40.x(this, v2_1, v8_7, 0, new qh(v8_9, 2), 24);
                    } else {
                        v8_9.getToastLd().postValue("号码为空，无法拨号");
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
        android.widget.ImageView v1_9;
        super.setListener();
        int v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        android.widget.ImageView v1_8 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
        b50 v2_0 = 0;
        if (v1_8 == null) {
            v1_9 = 0;
        } else {
            v1_9 = v1_8.ibBack;
        }
        v0_0.setOnTouchListener(v1_9, new i30(this, 0));
        android.widget.ImageView v1_1 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
        if (v1_1 != null) {
            v2_0 = v1_1.tvExecutor;
        }
        v0_0.setOnClickListener(v2_0, new i30(this, 1));
        int v0_3 = android.view.ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
        android.widget.ImageView v1_6 = ((com.yunke.aioutbound.databinding.ActivityCallDetailBinding) this.viewBinding());
        if (v1_6 != null) {
            android.widget.ImageView v1_7 = v1_6.ivWorker;
            if (v1_7 != null) {
                v1_7.setOnTouchListener(new b50(this, v0_3, 2));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.main.call.CallDetailViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new z(6, new j30(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.call.CallDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(6, new j30(this, 1)));
            }
        }
        return;
    }
}
