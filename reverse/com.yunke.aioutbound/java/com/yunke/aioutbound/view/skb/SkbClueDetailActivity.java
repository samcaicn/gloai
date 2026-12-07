package com.yunke.aioutbound.view.skb;
public final class SkbClueDetailActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private com.yunke.module_api.bean.SkbClueBean clueBean;

    public SkbClueDetailActivity()
    {
        return;
    }

    private final int daysBetween(java.util.Calendar p8, java.util.Calendar p9)
    {
        int v7_0 = java.util.Calendar.getInstance();
        v7_0.setTimeInMillis(p8.getTimeInMillis());
        v7_0.set(11, 0);
        v7_0.set(12, 0);
        v7_0.set(13, 0);
        v7_0.set(14, 0);
        java.util.Calendar v4 = java.util.Calendar.getInstance();
        v4.setTimeInMillis(p9.getTimeInMillis());
        v4.set(11, 0);
        v4.set(12, 0);
        v4.set(13, 0);
        v4.set(14, 0);
        return ((int) ((v4.getTimeInMillis() - v7_0.getTimeInMillis()) / 86400000));
    }

    private final String formatLastCallTime(String p3)
    {
        java.util.Calendar v0 = this.parseCallTime(p3);
        if (v0 != null) {
            java.util.Date v3_4 = java.util.Calendar.getInstance();
            v3_4.getClass();
            String v2_5 = this.daysBetween(v0, v3_4);
            if (v2_5 > 3) {
                if (v2_5 > 7) {
                    String v2_1 = new java.text.SimpleDateFormat;
                    v2_1("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
                    String v2_2 = v2_1.format(v0.getTime());
                    v2_2.getClass();
                    return v2_2;
                } else {
                    return "近7天有外呼";
                }
            } else {
                return "近3天有外呼";
            }
        } else {
            return p3;
        }
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.skb.SkbClueDetailActivity p0)
    {
        return com.yunke.aioutbound.view.skb.SkbClueDetailActivity.setListener$lambda$0(p0);
    }

    private final java.util.Calendar parseCallTime(String p4)
    {
        int v3_0 = new java.text.SimpleDateFormat;
        v3_0("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
        int v3_1 = v3_0.parse(p4);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.skb.SkbClueDetailActivity p8)
    {
        String v0_0 = p8.clueBean;
        if (v0_0 != null) {
            if (kotlin.text.StringsKt.isBlank(v0_0.getCellPhone())) {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p8.getContext(), "无有效手机号", 0, 4, 0);
            } else {
                android.content.Context v8_1 = p8.getContext();
                android.os.Bundle v1_1 = new android.os.Bundle();
                v1_1.putStringArrayList("jingCluePhoneList", kotlin.collections.CollectionsKt.arrayListOf(new String[] {v0_0.getCellPhone()})));
                v1_1.putStringArrayList("skbClueIdList", kotlin.collections.CollectionsKt.arrayListOf(new String[] {v0_0.getId()})));
                ee.z(v8_1, "/App/CreateTaskActivity", v1_1, v8_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        String v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setTitleText("联系人详情");
        }
        String v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        String v0_1 = this.clueBean;
        if (v0_1 != null) {
            android.widget.TextView v1_1 = ((com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding) this.viewBinding());
            String v2 = "—";
            if (v1_1 != null) {
                android.widget.TextView v1_2 = v1_1.tvName;
                if (v1_2 != null) {
                    boolean v3_0 = v0_1.getName();
                    if (v3_0.length() == 0) {
                        v3_0 = "—";
                    }
                    v1_2.setText(v3_0);
                }
            }
            android.widget.TextView v1_4 = ((com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding) this.viewBinding());
            if (v1_4 != null) {
                android.widget.TextView v1_6 = v1_4.tvPhone;
                if (v1_6 != null) {
                    boolean v3_2 = tm2.L(v0_1.getCellPhone());
                    if (v3_2.length() == 0) {
                        v3_2 = "—";
                    }
                    v1_6.setText(v3_2);
                }
            }
            android.widget.TextView v1_8 = ((com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding) this.viewBinding());
            if (v1_8 != null) {
                android.widget.TextView v1_9 = v1_8.tvPosition;
                if (v1_9 != null) {
                    boolean v3_3 = v0_1.getPosition();
                    if (v3_3.length() == 0) {
                        v3_3 = "—";
                    }
                    v1_9.setText(v3_3);
                }
            }
            android.widget.TextView v1_11 = ((com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding) this.viewBinding());
            if (v1_11 != null) {
                android.widget.TextView v1_12 = v1_11.tvCompany;
                if (v1_12 != null) {
                    boolean v3_4 = v0_1.getCompanyName();
                    if (v3_4.length() == 0) {
                        v3_4 = "—";
                    }
                    v1_12.setText(v3_4);
                }
            }
            android.widget.TextView v1_14 = ((com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding) this.viewBinding());
            if (v1_14 != null) {
                android.widget.TextView v1_15 = v1_14.tvCreateTime;
                if (v1_15 != null) {
                    boolean v3_5 = v0_1.getCreateTime();
                    if (v3_5.length() == 0) {
                        v3_5 = "—";
                    }
                    v1_15.setText(v3_5);
                }
            }
            android.widget.TextView v1_18 = ((com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding) this.viewBinding());
            if (v1_18 != null) {
                android.widget.TextView v1_19 = v1_18.tvRecentCall;
                if (v1_19 != null) {
                    boolean v3_6 = v0_1.getCreateAiCallTaskTime();
                    if ((v3_6) && (!kotlin.text.StringsKt.isBlank(v3_6))) {
                        v2 = this.formatLastCallTime(v0_1.getCreateAiCallTaskTime());
                    }
                    v1_19.setText(v2);
                }
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p3)
    {
        int v0_2;
        int v0_1 = this.getIntent().getSerializableExtra("skbClueBean");
        if (!(v0_1 instanceof com.yunke.module_api.bean.SkbClueBean)) {
            v0_2 = 0;
        } else {
            v0_2 = ((com.yunke.module_api.bean.SkbClueBean) v0_1);
        }
        this.clueBean = v0_2;
        super.onCreate(p3);
        return;
    }

    public void setListener()
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvCreateTask;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v1_2, new ef2(this, 22));
        return;
    }
}
