package com.yunke.aioutbound.view.setting;
public final class SettingWhatsAppActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public int callType;
    private com.yunke.module_api.bean.HangupTaskConfigBean configBean;
    private final kotlin.Lazy mAdapter$delegate;

    public SettingWhatsAppActivity()
    {
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.mAdapter$delegate = kotlin.LazyKt.lazy(new ef2(this, 18));
        return;
    }

    public static final synthetic com.yunke.module_api.bean.HangupTaskConfigBean access$getConfigBean$p(com.yunke.aioutbound.view.setting.SettingWhatsAppActivity p0)
    {
        return p0.configBean;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.setting.SettingWhatsAppActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic void access$updateItemData(com.yunke.aioutbound.view.setting.SettingWhatsAppActivity p0, int p1, u34 p2, String p3)
    {
        p0.updateItemData(p1, p2, p3);
        return;
    }

    private final com.yunke.aioutbound.view.setting.adapter.SettingAdapter getMAdapter()
    {
        return ((com.yunke.aioutbound.view.setting.adapter.SettingAdapter) this.mAdapter$delegate.getValue());
    }

    public static synthetic com.yunke.aioutbound.view.setting.adapter.SettingAdapter l(com.yunke.aioutbound.view.setting.SettingWhatsAppActivity p0)
    {
        return com.yunke.aioutbound.view.setting.SettingWhatsAppActivity.mAdapter_delegate$lambda$0(p0);
    }

    private static final com.yunke.aioutbound.view.setting.adapter.SettingAdapter mAdapter_delegate$lambda$0(com.yunke.aioutbound.view.setting.SettingWhatsAppActivity p1)
    {
        return new com.yunke.aioutbound.view.setting.adapter.SettingAdapter(p1);
    }

    private final void refreshList()
    {
        int v6_0;
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        u34 v2_2 = this.getString(com.yunke.lib_common.R$string.whatsapp_enabled);
        v2_2.getClass();
        String v3_4 = this.configBean;
        if (v3_4 == null) {
            v6_0 = 0;
        } else {
            v6_0 = Boolean.valueOf(v3_4.getEnabled());
        }
        int v13_0;
        v0_1.add(new u34(v2_2, "", "", 0, v6_0));
        String v9_0 = this.getString(com.yunke.lib_common.R$string.whatsapp_use_business);
        v9_0.getClass();
        int v1_3 = this.configBean;
        if (v1_3 == 0) {
            v13_0 = 0;
        } else {
            v13_0 = Boolean.valueOf(v1_3.getUseBusinessVersion());
        }
        int v1_7;
        v0_1.add(new u34(v9_0, "", "", 0, v13_0));
        int v1_6 = this.configBean;
        if (v1_6 == 0) {
            v1_7 = 0;
        } else {
            v1_7 = v1_6.getGreeting();
            if (v1_7 == 0) {
            } else {
                if (v1_7.length() == 0) {
                    v1_7 = this.getString(com.yunke.lib_common.R$string.not_set);
                    v1_7.getClass();
                }
            }
        }
        String v9_1 = this.getString(com.yunke.lib_common.R$string.whatsapp_greeting);
        v9_1.getClass();
        if (v1_7 == 0) {
            v1_7 = "";
        }
        v0_1.add(new u34(v9_1, "", com.yunke.aioutbound.view.setting.SettingWhatsAppActivity.truncate$default(this, v1_7, 0, 2, 0), 1, 0));
        int v1_9 = this.configBean;
        if (v1_9 != 0) {
            int v1_10 = v1_9.getAreaCode();
            if (v1_10 != 0) {
                if (v1_10.length() == 0) {
                    v1_10 = "86";
                }
                String v5_1 = v1_10;
                String v3_5 = this.getString(com.yunke.lib_common.R$string.whatsapp_country_code);
                v3_5.getClass();
                v0_1.add(new u34(v3_5, "", v5_1, 1, 0));
            }
        }
        this.getMAdapter().setList(v0_1);
        return;
    }

    private final String truncate(String p1, int p2)
    {
        if (p1.length() <= p2) {
            return p1;
        } else {
            return a65.a(kotlin.text.StringsKt.take(p1, p2), "…");
        }
    }

    public static synthetic String truncate$default(com.yunke.aioutbound.view.setting.SettingWhatsAppActivity p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 16;
        }
        return p0.truncate(p1, p2);
    }

    private final void updateItemData(int p4, u34 p5, String p6)
    {
        if (p6.length() == 0) {
            p6 = this.getString(com.yunke.lib_common.R$string.not_set);
            p6.getClass();
        }
        p5.p(com.yunke.aioutbound.view.setting.SettingWhatsAppActivity.truncate$default(this, p6, 0, 2, 0));
        this.getMAdapter().setData(p4, p5);
        return;
    }

    public void initData()
    {
        com.yunke.module_api.bean.HangupTaskConfigBean v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            com.yunke.aioutbound.view.setting.adapter.SettingAdapter v1_4 = this.getString(com.yunke.lib_common.R$string.whatsapp_setting_title);
            v1_4.getClass();
            v0_0.setTitleText(v1_4);
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v2 = this.getToolBarView();
        if (v2 != null) {
            String v3 = this.getString(com.yunke.lib_common.R$string.save);
            v3.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2, v3, 0, 0, 6, 0);
        }
        com.yunke.module_api.bean.HangupTaskConfigBean v0_3 = ((com.yunke.aioutbound.databinding.ActivitySettingWhatsappBinding) this.viewBinding());
        if (v0_3 != null) {
            com.yunke.module_api.bean.HangupTaskConfigBean v0_4 = v0_3.recyclerView;
            if (v0_4 != null) {
                v0_4.setAdapter(this.getMAdapter());
            }
        }
        this.configBean = tm2.o(this.callType, com.yunke.module_api.bean.HangupTaskEnum.WHATSAPP.getType());
        this.refreshList();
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
        this.onItemClick(p1, p2, ((u34) p3));
        return;
    }

    public void onItemClick(android.view.View p3, int p4, u34 p5)
    {
        p3.getClass();
        p5.getClass();
        com.yunke.module_base.view.dialog.EditDialog v3_6 = p3.getId();
        if (v3_6 != jo3.mSwitch) {
            if ((v3_6 == jo3.rootView) || (v3_6 == jo3.tvTitle)) {
                com.yunke.module_base.view.dialog.EditDialog v3_2 = p5.h();
                String v1 = 0;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2, this.getString(com.yunke.lib_common.R$string.whatsapp_greeting))) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v3_2, this.getString(com.yunke.lib_common.R$string.whatsapp_country_code))) {
                        com.yunke.module_base.view.dialog.EditDialog v3_7 = new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow();
                        o54 v0_8 = this.getString(com.yunke.lib_common.R$string.whatsapp_country_code);
                        v0_8.getClass();
                        com.yunke.module_base.view.dialog.EditDialog v3_9 = v3_7.setTitle(v0_8).setHide(this.getString(com.yunke.lib_common.R$string.whatsapp_country_code_hint));
                        o54 v0_12 = this.configBean;
                        if (v0_12 != null) {
                            v1 = v0_12.getAreaCode();
                        }
                        v3_9.setContent(v1).setOnClickListener(new o54(this, p4, p5));
                    }
                } else {
                    com.yunke.module_base.view.dialog.EditDialog v3_13 = new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow();
                    o54 v0_17 = this.getString(com.yunke.lib_common.R$string.whatsapp_greeting);
                    v0_17.getClass();
                    com.yunke.module_base.view.dialog.EditDialog v3_15 = v3_13.setTitle(v0_17).setHide(this.getString(com.yunke.lib_common.R$string.whatsapp_greeting_hint));
                    o54 v0_21 = this.configBean;
                    if (v0_21 != null) {
                        v1 = v0_21.getGreeting();
                    }
                    v3_15.setContent(v1).setOnClickListener(new n54(this, p4, p5));
                    return;
                }
            }
        } else {
            com.yunke.module_base.view.dialog.EditDialog v3_17 = p5.h();
            o54 v0_0 = 0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_17, this.getString(com.yunke.lib_common.R$string.whatsapp_enabled))) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v3_17, this.getString(com.yunke.lib_common.R$string.whatsapp_use_business))) {
                    com.yunke.module_base.view.dialog.EditDialog v3_19 = this.configBean;
                    if (v3_19 != null) {
                        int v4_9 = p5.g();
                        if (v4_9 != 0) {
                            v0_0 = v4_9.booleanValue();
                        }
                        v3_19.setUseBusinessVersion((v0_0 ^ 1));
                    }
                    this.refreshList();
                    return;
                }
            } else {
                com.yunke.module_base.view.dialog.EditDialog v3_1 = this.configBean;
                if (v3_1 != null) {
                    int v4_2 = p5.g();
                    if (v4_2 != 0) {
                        v0_0 = v4_2.booleanValue();
                    }
                    v3_1.setEnabled((v0_0 ^ 1));
                }
                this.refreshList();
                return;
            }
        }
        return;
    }

    public void setListener()
    {
        com.yunke.module_base.view.activity.view.AppToolBarView v0 = this.getToolBarView();
        if (v0 != null) {
            v0.setMenuListener(new p54(this));
        }
        return;
    }
}
