package com.yunke.aioutbound.view.main.model.script;
public final class LocalScriptActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private boolean bindingDynamicSwitch;
    public int callType;
    private long cloneVoiceTipAt;
    private boolean isUpdateLocalVoice;
    private java.util.List popupList;

    public LocalScriptActivity()
    {
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.popupList = new java.util.ArrayList();
        return;
    }

    public static final synthetic void access$deleteRecordFile(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, o p1)
    {
        p0.deleteRecordFile(p1);
        return;
    }

    public static final synthetic void access$updateDynamicOpeningRow(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, boolean p1)
    {
        p0.updateDynamicOpeningRow(p1);
        return;
    }

    private final void addRecord(o p3)
    {
        int v0_0 = p3.e();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.opening_vernacular_technique))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.default_reply_script))) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.listen_friendly_script))) {
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.ai_call_script))) || (kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.ai_call_script_text)))) {
                        if (v2.a()) {
                            androidx.lifecycle.MutableLiveData v3_11 = this.getContext();
                            int v0_3 = new android.os.Bundle();
                            v0_3.putInt("callType", this.callType);
                            ee.z(v3_11, "/App/ScriptGroupActivity", v0_3, v3_11);
                            return;
                        } else {
                            androidx.lifecycle.MutableLiveData v3_13 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
                            if (v3_13 != null) {
                                androidx.lifecycle.MutableLiveData v3_14 = v3_13.getToastLd();
                                if (v3_14 != null) {
                                    v3_14.postValue(this.getString(com.yunke.lib_common.R$string.upgrade_product_package));
                                }
                            }
                        }
                    }
                } else {
                    if (v2.a()) {
                        this.jumpRecordList(p3.e());
                        return;
                    } else {
                        androidx.lifecycle.MutableLiveData v3_17 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
                        if (v3_17 != null) {
                            androidx.lifecycle.MutableLiveData v3_18 = v3_17.getToastLd();
                            if (v3_18 != null) {
                                v3_18.postValue(this.getString(com.yunke.lib_common.R$string.upgrade_product_package));
                                return;
                            }
                        }
                    }
                }
            } else {
                if (v2.a()) {
                    this.jumpRecordList(p3.e());
                    return;
                } else {
                    androidx.lifecycle.MutableLiveData v3_21 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
                    if (v3_21 != null) {
                        androidx.lifecycle.MutableLiveData v3_22 = v3_21.getToastLd();
                        if (v3_22 != null) {
                            v3_22.postValue(this.getString(com.yunke.lib_common.R$string.upgrade_product_package));
                            return;
                        }
                    }
                }
            }
        } else {
            if (v2.a) {
                this.jumpRecordList(p3.e());
                return;
            } else {
                androidx.lifecycle.MutableLiveData v3_2 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
                if (v3_2 != null) {
                    androidx.lifecycle.MutableLiveData v3_3 = v3_2.getToastLd();
                    if (v3_3 != null) {
                        v3_3.postValue(this.getString(com.yunke.lib_common.R$string.open_ai_outbound_product));
                        return;
                    }
                }
            }
        }
        return;
    }

    private final void bindDynamicOpening()
    {
        if ((!tm2.R()) || ((!tm2.R()) || (!tm2.i(this.callType).getDynamicOpeningEnabled()))) {
            com.yunke.aioutbound.databinding.ActivityScriptLocalBinding v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        this.bindingDynamicSwitch = 1;
        android.widget.Switch v2_1 = ((com.yunke.aioutbound.databinding.ActivityScriptLocalBinding) this.viewBinding());
        if (v2_1 != null) {
            android.widget.Switch v2_2 = v2_1.switchDynamicOpening;
            if (v2_2 != null) {
                v2_2.setChecked(v0_2);
            }
        }
        this.bindingDynamicSwitch = 0;
        this.updateDynamicOpeningRow(v0_2);
        return;
    }

    private final void deleteRecordFile(o p1)
    {
        return;
    }

    private final void jumpRecordList(String p4)
    {
        android.content.Context v0 = this.getContext();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("type", p4);
        v1_1.putInt("callType", this.callType);
        ee.z(v0, "/App/RecordListActivity", v1_1, v0);
        return;
    }

    private final void jumpScripList(o p6)
    {
        if (v2.a()) {
            int v0_2 = this.getContext();
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putString("name", p6.e());
            v1_1.putLong("id", p6.d());
            v1_1.putInt("callType", this.callType);
            ee.z(v0_2, "/App/ScriptListActivity", v1_1, v0_2);
            return;
        } else {
            androidx.lifecycle.MutableLiveData v6_3 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
            if (v6_3 != null) {
                androidx.lifecycle.MutableLiveData v6_4 = v6_3.getToastLd();
                if (v6_4 != null) {
                    v6_4.postValue(this.getString(com.yunke.lib_common.R$string.upgrade_product_package));
                }
            }
            return;
        }
    }

    private final void notifyItemChanged(o p6)
    {
        com.yunke.module_base.view.adapter.BaseAdapter v0_2 = this.getMAdapter().getList();
        if (v0_2 != null) {
            int v1 = v0_2.size();
            int v2 = 0;
            while (v2 < v1) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.e(), ((o) v0_2.get(v2)).e())) {
                    v2++;
                }
                if (v2 >= 0) {
                    this.getMAdapter().setData(v2, p6);
                }
                this.getMAdapter().notifyItemChanged(v2);
            }
            v2 = -1;
        }
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, o p1)
    {
        return com.yunke.aioutbound.view.main.model.script.LocalScriptActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic boolean p(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, android.view.View p1, android.view.MotionEvent p2)
    {
        return com.yunke.aioutbound.view.main.model.script.LocalScriptActivity.setListener$lambda$0(p0, p1, p2);
    }

    public static synthetic void q(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.model.script.LocalScriptActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallConfigBean r(boolean p0, com.yunke.module_api.bean.CallConfigBean p1)
    {
        return com.yunke.aioutbound.view.main.model.script.LocalScriptActivity.setListener$lambda$1$0(p0, p1);
    }

    public static synthetic void s(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.main.model.script.LocalScriptActivity.setListener$lambda$1(p0, p1, p2);
        return;
    }

    private static final boolean setListener$lambda$0(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, android.view.View p1, android.view.MotionEvent p2)
    {
        if (!tm2.R()) {
            if (p2.getAction() == 1) {
                p0.tipRequireCloneVoice();
            }
            return 1;
        } else {
            return 0;
        }
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        if (!p2.bindingDynamicSwitch) {
            if (tm2.R()) {
                tm2.D0(p2.callType, new r9(3, p4));
                p2.updateDynamicOpeningRow(p4);
                return;
            } else {
                p2.bindingDynamicSwitch = 1;
                p3.setChecked(0);
                p2.bindingDynamicSwitch = 0;
                p2.updateDynamicOpeningRow(0).tipRequireCloneVoice();
                return;
            }
        } else {
            return;
        }
    }

    private static final com.yunke.module_api.bean.CallConfigBean setListener$lambda$1$0(boolean p43, com.yunke.module_api.bean.CallConfigBean p44)
    {
        p44.getClass();
        return com.yunke.module_api.bean.CallConfigBean.copy$default(p44, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p43, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2049, 31, 0);
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, android.view.View p1)
    {
        p0.showDynamicOpeningDialog();
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p3, java.util.List p4)
    {
        androidx.recyclerview.widget.RecyclerView v0 = p3.getRecyclerView();
        if (v0 != null) {
            if ((p4 == null) || ((((java.util.Collection) p4).isEmpty() ^ 1) != 1)) {
                int v3_1 = 8;
            } else {
                p3.getMAdapter().setList(p4);
                v3_1 = 0;
            }
            v0.setVisibility(v3_1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, o p1)
    {
        p1.getClass();
        p0.notifyItemChanged(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p6, java.util.Map p7)
    {
        p7.getClass();
        if (!p7.isEmpty()) {
            java.util.ArrayList v0_2 = new java.util.ArrayList(p7.size());
            java.util.Iterator v7_1 = p7.entrySet().iterator();
            while (v7_1.hasNext()) {
                kotlin.Unit v1_2 = ((java.util.Map$Entry) v7_1.next());
                com.yunke.module_base.view.adapter.BaseAdapter v2_1 = ((o) v1_2.getValue());
                if (v2_1 != null) {
                    int v3_2;
                    int v3_1 = ((o) v1_2.getValue());
                    Integer v4_0 = 0;
                    if (v3_1 == 0) {
                        v3_2 = 0;
                    } else {
                        v3_2 = Integer.valueOf(v3_1.h());
                    }
                    o v5_1 = ((o) v1_2.getValue());
                    if (v5_1 != null) {
                        v4_0 = Integer.valueOf(v5_1.b());
                    }
                    v2_1.u((kotlin.jvm.internal.Intrinsics.areEqual(v3_2, v4_0) ^ 1));
                }
                p6.getMAdapter().setData(((Number) v1_2.getKey()).intValue(), v1_2.getValue());
                v0_2.add(kotlin.Unit.INSTANCE);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p1, com.yunke.module_api.bean.TimbreBean p2)
    {
        p2.getClass();
        if (p2.getCallType() == p1.callType) {
            p1.isUpdateLocalVoice = 1;
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showDynamicOpeningDialog()
    {
        com.yunke.aioutbound.view.main.script.OpeningGreetingEditDialog v0_1 = new com.yunke.aioutbound.view.main.script.OpeningGreetingEditDialog(this.getContext());
        v0_1.setWindow();
        String v1_11 = this.getString(com.yunke.lib_common.R$string.dynamic_opening_greeting);
        v1_11.getClass();
        int v2_1 = ((com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding) v0_1.getMViewBinding());
        if (v2_1 != 0) {
            int v2_2 = v2_1.tvTitle;
            if (v2_2 != 0) {
                v2_2.setText(v1_11);
            }
        }
        String v1_3 = tm2.i(this.callType).getDynamicOpeningText();
        int v2_4 = ((com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding) v0_1.getMViewBinding());
        if (v2_4 != 0) {
            int v2_5 = v2_4.etCustom;
            if (v2_5 != 0) {
                if (v1_3 == null) {
                    v1_3 = "";
                }
                v2_5.setText(v1_3);
            }
        }
        v0_1.c = 1;
        String v1_6 = ((com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding) v0_1.getMViewBinding());
        if (v1_6 != null) {
            v1_6.tvDefaultLabel.setVisibility(8);
            v1_6.defaultEtLayout.setVisibility(8);
        }
        v0_1.a = new xs3(this, 23);
        return;
    }

    private final void showPopupWindow(android.view.View p4, o p5)
    {
        this.popupList.clear();
        int v2_2 = this.popupList;
        if (p5.i() != com.yunke.module_base.bean.SwitchEnum.OPEN.getStatus()) {
            ys3 v0_1 = this.getString(com.yunke.lib_common.R$string.open_default_script);
            v0_1.getClass();
            v2_2.add(v0_1);
        } else {
            ys3 v0_3 = this.getString(com.yunke.lib_common.R$string.disable_default_script);
            v0_3.getClass();
            v2_2.add(v0_3);
        }
        ys3 v0_4 = this.popupList;
        com.yunke.aioutbound.view.window.adapter.RecordPopupAdapter v1_1 = this.getString(com.yunke.lib_common.R$string.delete_default_script);
        v1_1.getClass();
        v0_4.add(v1_1);
        ys3 v0_6 = new ys3(this.getContext());
        v0_6.a(p4, com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1097859072), -30);
        ne2 v4_1 = this.popupList;
        v4_1.getClass();
        com.yunke.aioutbound.view.window.adapter.RecordPopupAdapter v1_5 = v0_6.b;
        if (v1_5 != null) {
            v1_5.setList(v4_1);
        }
        ne2 v4_3 = new ne2(v0_6, this, p5);
        if (v1_5 != null) {
            v1_5.setOnItemAnimListener(v4_3);
        }
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        return com.yunke.aioutbound.view.main.model.script.LocalScriptActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private final void tipRequireCloneVoice()
    {
        androidx.lifecycle.MutableLiveData v0_0 = android.os.SystemClock.uptimeMillis();
        if ((v0_0 - this.cloneVoiceTipAt) >= 500) {
            this.cloneVoiceTipAt = v0_0;
            androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
            if (v0_1 != null) {
                androidx.lifecycle.MutableLiveData v0_2 = v0_1.getToastLd();
                if (v0_2 != null) {
                    v0_2.postValue(this.getString(com.yunke.lib_common.R$string.dynamic_opening_require_clone_voice));
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, java.util.Map p1)
    {
        return com.yunke.aioutbound.view.main.model.script.LocalScriptActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    private final void updateDynamicOpeningRow(boolean p3)
    {
        int v0;
        if (p3 == 0) {
            v0 = 8;
        } else {
            v0 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_4 = ((com.yunke.aioutbound.databinding.ActivityScriptLocalBinding) this.viewBinding());
        if (v1_4 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v1_5 = v1_4.dividerDynamicOpening;
            if (v1_5 != null) {
                v1_5.setVisibility(v0);
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = ((com.yunke.aioutbound.databinding.ActivityScriptLocalBinding) this.viewBinding());
        if (v1_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v1_2 = v1_1.layoutSetDynamicOpening;
            if (v1_2 != null) {
                v1_2.setVisibility(v0);
            }
        }
        if (p3 != 0) {
            int v3_4 = kotlin.text.StringsKt.isBlank(tm2.i(this.callType).getDynamicOpeningText());
            android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.ActivityScriptLocalBinding) this.viewBinding());
            if (v2_2 != null) {
                android.widget.TextView v2_3 = v2_2.tvDynamicOpeningStatus;
                if (v2_3 != null) {
                    int v3_5;
                    if (v3_4 != 0) {
                        v3_5 = com.yunke.lib_common.R$string.setting_value_edit;
                    } else {
                        v3_5 = com.yunke.lib_common.R$string.dynamic_opening_greeting_enabled;
                    }
                    v2_3.setText(v3_5);
                }
            }
        }
        return;
    }

    private final void updateLocalVoice()
    {
        if (this.isUpdateLocalVoice) {
            this.isUpdateLocalVoice = 0;
            int v6_3 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
            if (v6_3 != 0) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new pe2(2, 0), 2, 0);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.main.model.script.LocalScriptActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.model.script.LocalScriptActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.record.AIRecordAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityScriptLocalBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel v0_6 = this.getToolBarView();
        if (v0_6 != null) {
            int v1_0 = this.getString(com.yunke.lib_common.R$string.script_type_local);
            v1_0.getClass();
            v0_6.setTitleText(v1_0);
        }
        com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        int v1_2 = this.getRecyclerView();
        if (v1_2 != 0) {
            ee.x(v0_1, 0, v0_1, 0, v1_2);
        }
        com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel v0_3 = this.getRecyclerView();
        if (v0_3 != null) {
            v0_3.setItemAnimator(0);
        }
        this.bindDynamicOpening();
        com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel v0_5 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.loadData(this.getContext());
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

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((o) p3));
        return;
    }

    public void onItemClick(android.view.View p2, int p3, o p4)
    {
        p2.getClass();
        p4.getClass();
        p3 = p2.getId();
        if (p3 != jo3.ibMore) {
            if ((p3 != jo3.ibNext) && (p3 != jo3.recordLayout)) {
                if (p3 == jo3.scriptLayout) {
                    this.jumpScripList(p4);
                }
                return;
            } else {
                this.addRecord(p4);
                return;
            }
        } else {
            this.showPopupWindow(p2, p4);
            return;
        }
    }

    public void onResume()
    {
        super.onResume();
        this.bindDynamicOpening();
        com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel v0_1 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
        if (v0_1 != null) {
            v0_1.loadData(this.getContext());
        }
        this.updateLocalVoice();
        return;
    }

    public void onStop()
    {
        super.onStop();
        oz4.j();
        return;
    }

    public void setListener()
    {
        super.setListener();
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = ((com.yunke.aioutbound.databinding.ActivityScriptLocalBinding) this.viewBinding());
        if (v0_7 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_8 = v0_7.switchDynamicOpening;
            if (v0_8 != null) {
                v0_8.setOnTouchListener(new c1(this, 2));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityScriptLocalBinding) this.viewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.switchDynamicOpening;
            if (v0_2 != null) {
                v0_2.setOnCheckedChangeListener(new xj(this, 4));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = ((com.yunke.aioutbound.databinding.ActivityScriptLocalBinding) this.viewBinding());
        if (v0_5 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_6 = v0_5.layoutSetDynamicOpening;
            if (v0_6 != null) {
                v0_6.setOnClickListener(new t01(this, 11));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
        if (v0_7 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_7.a;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(1, new me2(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(1, new me2(this, 1)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.main.model.script.LocalScriptViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = v0_5.c;
            if (v0_6 != null) {
                v0_6.observe(this, new l32(1, new me2(this, 2)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_local_voice").observe(this, new l32(1, new me2(this, 3)));
        return;
    }
}
