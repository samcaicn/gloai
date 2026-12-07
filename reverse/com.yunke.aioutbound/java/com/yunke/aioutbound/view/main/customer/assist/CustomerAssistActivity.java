package com.yunke.aioutbound.view.main.customer.assist;
public final class CustomerAssistActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final qs0 Companion = None;
    public static final String EXTRA_ID = "assistId";
    public static final String EXTRA_TAG_IDS = "assistTagIds";
    public static final String EXTRA_TAG_NAMES = "assistTagNames";
    public static final String EXTRA_TEXT = "assistText";
    public static final String MODE_ADDRESS = "address";
    public static final String MODE_CONTRACT = "contract";
    public static final String MODE_FOLLOW = "follow";
    public static final String MODE_PROGRESS = "progress";
    public static final String MODE_QYWECHAT = "qywechat";
    public static final String MODE_RECORD = "record";
    public static final String MODE_RELATED = "related";
    public static final String MODE_RELATION = "relation";
    public static final String MODE_TAG = "tag";
    public static final String MODE_WECHAT = "wechat";
    private final com.yunke.aioutbound.view.main.customer.assist.AssistAdapter adapter;
    public String customerId;
    public String mode;
    public String phone;
    private java.io.File recordFile;
    private android.media.MediaRecorder recorder;

    static CustomerAssistActivity()
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity.Companion = new qs0();
        return;
    }

    public CustomerAssistActivity()
    {
        this.adapter = new com.yunke.aioutbound.view.main.customer.assist.AssistAdapter(new os0(this, 0));
        return;
    }

    public static final synthetic void access$finishAddress(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p0)
    {
        p0.finishAddress();
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding access$viewBinding(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel access$viewModel(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) p0.viewModel());
    }

    private static final kotlin.Unit adapter$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p0, og p1)
    {
        p1.getClass();
        p0.onItemClick(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final void finishAddress()
    {
        String v0_2;
        String v0_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
        String v1_0 = 0;
        if (v0_4 == null) {
            v0_2 = 0;
        } else {
            String v0_5 = v0_4.etAddress;
            if (v0_5 == null) {
            } else {
                String v0_6 = v0_5.getText();
                if (v0_6 == null) {
                } else {
                    String v0_1 = v0_6.toString();
                    if (v0_1 == null) {
                    } else {
                        v0_2 = kotlin.text.StringsKt.trim(v0_1).toString();
                    }
                }
            }
        }
        if (v0_2 == null) {
            v0_2 = "";
        }
        String v3_5;
        String v3_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
        if (v3_1 == null) {
            v3_5 = 0;
        } else {
            String v3_2 = v3_1.etLon;
            if (v3_2 == null) {
            } else {
                String v3_3 = v3_2.getText();
                if (v3_3 == null) {
                } else {
                    String v3_4 = v3_3.toString();
                    if (v3_4 == null) {
                    } else {
                        v3_5 = kotlin.text.StringsKt.trim(v3_4).toString();
                    }
                }
            }
        }
        if (v3_5 == null) {
            v3_5 = "";
        }
        String v4_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
        if (v4_1 != null) {
            String v4_2 = v4_1.etLat;
            if (v4_2 != null) {
                String v4_3 = v4_2.getText();
                if (v4_3 != null) {
                    String v4_4 = v4_3.toString();
                    if (v4_4 != null) {
                        v1_0 = kotlin.text.StringsKt.trim(v4_4).toString();
                    }
                }
            }
        }
        if (v1_0 == null) {
            v1_0 = "";
        }
        if ((!kotlin.text.StringsKt.isBlank(v3_5)) || (!kotlin.text.StringsKt.isBlank(v1_0))) {
            v0_2 = qq0.i(v0_2, "###", v3_5, ",", v1_0);
        }
        this.finishWith(v0_2, "");
        return;
    }

    private final void finishWith(String p3, String p4)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.putExtra("assistText", p3);
        v0_1.putExtra("assistId", p4);
        this.setResult(-1, v0_1);
        this.finish();
        return;
    }

    private final void forwardToOwnPage()
    {
        android.os.Bundle v1_0 = this.mode;
        if (v1_0 == null) {
            v1_0 = "";
        }
        com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity.Companion.getClass();
        int v0_4 = qs0.a(v1_0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "/App/CustomerAssistActivity")) {
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build(v0_4).with(this.getIntent().getExtras()).navigation(this);
            this.finish();
            this.overridePendingTransition(0, 0);
            return;
        } else {
            return;
        }
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p0, og p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity.adapter$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity.togglePhoneRecord$lambda$3(p0);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p0, og p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity.onItemClick$lambda$0(p0, p1);
    }

    private final void onItemClick(og p13)
    {
        boolean v0_0 = this.mode;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "progress")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "record")) {
                if ((kotlin.jvm.internal.Intrinsics.areEqual(this.mode, "related")) && (!kotlin.text.StringsKt.isBlank(p13.a))) {
                    a75.n(this, p13.a);
                }
                this.finishWith(p13.b, p13.a);
                return;
            } else {
                String v13_2 = p13.a;
                switch (v13_2.hashCode()) {
                    case 3046160:
                        if (v13_2.equals("card")) {
                            kotlinx.coroutines.CoroutineScope v12_10 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) this.viewModel());
                            if (v12_10 != null) {
                                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v12_10), kotlinx.coroutines.Dispatchers.getIO(), 0, new ys0(v12_10, 0), 2, 0);
                            }
                        }
                    case 3540994:
                        if (v13_2.equals("stop")) {
                            kotlinx.coroutines.CoroutineScope v12_7 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) this.viewModel());
                            if (v12_7 != null) {
                                String v13_8 = v12_7.d;
                                if ((v13_8 != null) && (!kotlin.text.StringsKt.isBlank(v13_8))) {
                                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v12_7), kotlinx.coroutines.Dispatchers.getIO(), 0, new ft0(v12_7, v13_8, 0), 2, 0);
                                    return;
                                } else {
                                    v12_7.getToastLd().postValue("当前没有工牌录音");
                                    return;
                                }
                            }
                        }
                    case 106642798:
                        if (v13_2.equals("phone")) {
                            this.togglePhoneRecord();
                            return;
                        }
                    case 109757538:
                        if (v13_2.equals("start")) {
                            kotlinx.coroutines.CoroutineScope v12_4 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) this.viewModel());
                            if (v12_4 != null) {
                                String v13_4 = v12_4.c;
                                if ((v13_4 != null) && (!kotlin.text.StringsKt.isBlank(v13_4))) {
                                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v12_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new et0(v12_4, v13_4, 0), 2, 0);
                                    return;
                                } else {
                                    v12_4.getToastLd().postValue("请先查询工牌");
                                    return;
                                }
                            }
                        }
                    default:
                }
            }
        } else {
            kotlinx.coroutines.CoroutineScope v2_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) this.viewModel());
            if (v2_2 != null) {
                boolean v0_2 = this.customerId;
                if (!v0_2) {
                    v0_2 = "";
                }
                boolean v0_6;
                kotlinx.coroutines.CoroutineDispatcher v3_1 = v0_2;
                boolean v0_5 = kotlin.text.StringsKt.toIntOrNull(p13.a);
                if (!v0_5) {
                    v0_6 = 0;
                } else {
                    v0_6 = v0_5.intValue();
                }
                int v4_1 = v0_6;
                et0 v5_3 = new l2(10, this, p13);
                if ((!kotlin.text.StringsKt.isBlank(v3_1)) && (v4_1 > 0)) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v2_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new at0(v2_2, v3_1, v4_1, v5_3, 0), 2, 0);
                    return;
                }
            }
        }
        return;
    }

    private static final kotlin.Unit onItemClick$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p1, og p2)
    {
        p1.finishWith(p2.b, p2.a);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p5, java.util.List p6)
    {
        int v1_0;
        String v0_0 = p5.adapter;
        if (p6 != 0) {
            v1_0 = p6;
        } else {
            v1_0 = kotlin.collections.CollectionsKt.emptyList();
        }
        int v6_4;
        v0_0.setList(v1_0);
        int v1_1 = 0;
        if (((((java.util.Collection) p6) != null) && (!((java.util.Collection) p6).isEmpty())) || (kotlin.jvm.internal.Intrinsics.areEqual(p5.mode, "address"))) {
            v6_4 = 0;
        } else {
            v6_4 = 1;
        }
        androidx.recyclerview.widget.RecyclerView v2_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) p5.viewBinding());
        if (v2_1 != null) {
            androidx.recyclerview.widget.RecyclerView v2_2 = v2_1.tvEmpty;
            if (v2_2 != null) {
                int v4;
                if (v6_4 == 0) {
                    v4 = 8;
                } else {
                    v4 = 0;
                }
                v2_2.setVisibility(v4);
            }
        }
        androidx.recyclerview.widget.RecyclerView v2_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) p5.viewBinding());
        if (v2_4 != null) {
            androidx.recyclerview.widget.RecyclerView v2_5 = v2_4.recyclerView;
            if (v2_5 != null) {
                if ((v6_4 != 0) || (kotlin.jvm.internal.Intrinsics.areEqual(p5.mode, "address"))) {
                    v1_1 = 8;
                }
                v2_5.setVisibility(v1_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void togglePhoneRecord()
    {
        int v0_0 = this.recorder;
        if (v0_0 != 0) {
            try {
                v0_0.stop();
                v0_0.release();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (int v0_13) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_13));
            }
            this.recorder = 0;
            java.io.File v5_0 = this.recordFile;
            if (v5_0 != null) {
                Throwable v3_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) this.viewModel());
                if (v3_1 != null) {
                    int v0_3 = this.customerId;
                    if (v0_3 == 0) {
                        v0_3 = "";
                    }
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v3_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new ht0(v3_1, v0_3, v5_0, new ps0(this, 0), 0), 2, 0);
                }
            }
        } else {
            if (af2.m(this, "android.permission.RECORD_AUDIO") == 0) {
                int v0_7 = new java.io.File(this.getCacheDir(), s12.e(System.currentTimeMillis(), "follow_", ".m4a"));
                ht0 v2_5 = new android.media.MediaRecorder();
                try {
                    v2_5.setAudioSource(1);
                    v2_5.setOutputFormat(2);
                    v2_5.setAudioEncoder(3);
                    v2_5.setOutputFile(v0_7.getAbsolutePath());
                    v2_5.prepare();
                    v2_5.start();
                    this.recorder = v2_5;
                    this.recordFile = v0_7;
                    int v0_10 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (int v0_11) {
                    v0_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
                }
                if (kotlin.Result.exceptionOrNull-impl(v0_10) != null) {
                    v2_5.release();
                    this.recorder = 0;
                }
                kotlin.Result.box-impl(v0_10);
            } else {
                this.requestPermissions(new String[] {"android.permission.RECORD_AUDIO"}), 4401);
                return;
            }
        }
        return;
    }

    private static final kotlin.Unit togglePhoneRecord$lambda$3(com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity p0)
    {
        p0.finish();
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        String v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setAddResource(0);
        }
        String v0_53 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
        if (v0_53 != null) {
            String v0_58 = v0_53.recyclerView;
            if (v0_58 != null) {
                v0_58.setAdapter(this.adapter);
            }
        }
        String v0_6 = this.mode;
        if (v0_6 != null) {
            String v3_4 = "";
            switch (v0_6.hashCode()) {
                case -1147692044:
                    if (v0_6.equals("address")) {
                        String v0_24 = this.getToolBarView();
                        if (v0_24 != null) {
                            v0_24.setTitleText("地址");
                        }
                        int v6_1 = this.getToolBarView();
                        if (v6_1 != 0) {
                            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v6_1, "确定", 0, 0, 6, 0);
                        }
                        String v0_26 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_26 != null) {
                            String v0_28 = v0_26.etSearch;
                            if (v0_28 != null) {
                                v0_28.setVisibility(8);
                            }
                        }
                        String v0_30 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_30 != null) {
                            String v0_31 = v0_30.recyclerView;
                            if (v0_31 != null) {
                                v0_31.setVisibility(8);
                            }
                        }
                        String v0_33 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_33 != null) {
                            String v0_34 = v0_33.etAddress;
                            if (v0_34 != null) {
                                v0_34.setVisibility(0);
                            }
                        }
                        String v0_36 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_36 != null) {
                            String v0_37 = v0_36.etLon;
                            if (v0_37 != null) {
                                v0_37.setVisibility(0);
                            }
                        }
                        String v0_39 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_39 != null) {
                            String v0_40 = v0_39.etLat;
                            if (v0_40 != null) {
                                v0_40.setVisibility(0);
                            }
                        }
                        String v0_42 = this.phone;
                        if (v0_42 != null) {
                            v3_4 = v0_42;
                        }
                        String v0_44 = kotlin.text.StringsKt.i0(v3_4, "###");
                        android.widget.EditText v12_13 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v12_13 != null) {
                            android.widget.EditText v12_14 = v12_13.etAddress;
                            if (v12_14 != null) {
                                v12_14.setText(v0_44);
                            }
                        }
                    }
                    break;
                case -1001078227:
                    if (v0_6.equals("progress")) {
                        String v0_18 = this.getToolBarView();
                        if (v0_18 != null) {
                            v0_18.setTitleText("销售进度");
                        }
                        String v0_20 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_20 != null) {
                            String v0_21 = v0_20.etSearch;
                            if (v0_21 != null) {
                                v0_21.setVisibility(8);
                            }
                        }
                        android.widget.EditText v12_11 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) this.viewModel());
                        if (v12_11 != null) {
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v12_11), kotlinx.coroutines.Dispatchers.getIO(), 0, new ws0(v12_11, 0), 2, 0);
                            return;
                        }
                    }
                case -934908847:
                    if (v0_6.equals("record")) {
                        String v0_9 = this.getToolBarView();
                        if (v0_9 != null) {
                            v0_9.setTitleText("现场录音");
                        }
                        String v0_11 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_11 != null) {
                            String v0_12 = v0_11.etSearch;
                            if (v0_12 != null) {
                                v0_12.setVisibility(8);
                            }
                        }
                        android.widget.EditText v12_8 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) this.viewModel());
                        if (v12_8 != null) {
                            v12_8.a.postValue(kotlin.collections.CollectionsKt.listOf(new og[] {new og("card", "查询工牌"), new og("start", "开始工牌录音"), new og("stop", "结束工牌录音"), new og("phone", "手机录音")})));
                            return;
                        }
                    }
                case -566947566:
                    if (v0_6.equals("contract")) {
                        String v0_5 = this.getToolBarView();
                        if (v0_5 != null) {
                            v0_5.setTitleText("合同号");
                        }
                        android.widget.EditText v12_5 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v12_5 != null) {
                            android.widget.EditText v12_6 = v12_5.etSearch;
                            if (v12_6 != null) {
                                v12_6.setHint("搜索合同号");
                                return;
                            }
                        }
                    }
                case -554436100:
                    if (v0_6.equals("relation")) {
                        String v0_54 = this.getToolBarView();
                        if (v0_54 != null) {
                            v0_54.setTitleText("添加关联联系人");
                        }
                        int v6_4 = this.getToolBarView();
                        if (v6_4 != 0) {
                            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v6_4, "保存", 0, 0, 6, 0);
                        }
                        String v0_56 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_56 != null) {
                            String v0_57 = v0_56.etSearch;
                            if (v0_57 != null) {
                                v0_57.setHint("联系人姓名");
                            }
                        }
                        String v0_60 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_60 != null) {
                            String v0_61 = v0_60.etAddress;
                            if (v0_61 != null) {
                                v0_61.setVisibility(0);
                            }
                        }
                        String v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_2 != null) {
                            String v0_3 = v0_2.etAddress;
                            if (v0_3 != null) {
                                v0_3.setHint("手机号（选填）");
                            }
                        }
                        android.widget.EditText v12_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v12_2 != null) {
                            android.widget.EditText v12_3 = v12_2.recyclerView;
                            if (v12_3 != null) {
                                v12_3.setVisibility(8);
                                return;
                            }
                        }
                    }
                case 1090493483:
                    if (v0_6.equals("related")) {
                        String v0_41 = this.getToolBarView();
                        if (v0_41 != null) {
                            v0_41.setTitleText("关联联系人");
                        }
                        String v0_46 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
                        if (v0_46 != null) {
                            String v0_47 = v0_46.etSearch;
                            if (v0_47 != null) {
                                v0_47.setVisibility(8);
                            }
                        }
                        String v0_49 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) this.viewModel());
                        if (v0_49 != null) {
                            android.widget.EditText v12_15 = this.customerId;
                            if (v12_15 != null) {
                                v3_4 = v12_15;
                            }
                            if (!kotlin.text.StringsKt.isBlank(v3_4)) {
                                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_49), kotlinx.coroutines.Dispatchers.getIO(), 0, new xs0(v0_49, v3_4, 0), 2, 0);
                                return;
                            } else {
                                v0_49.a.postValue(kotlin.collections.CollectionsKt.emptyList());
                                return;
                            }
                        }
                    }
                default:
            }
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
        this.forwardToOwnPage();
        return;
    }

    public void setListener()
    {
        android.widget.EditText v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 6));
        }
        android.widget.EditText v0_3 = ((com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding) this.viewBinding());
        if (v0_3 != null) {
            android.widget.EditText v0_1 = v0_3.etSearch;
            if (v0_1 != null) {
                v0_1.addTextChangedListener(new a9(this, 4));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerAssistViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(5, new os0(this, 1)));
            }
        }
        return;
    }
}
