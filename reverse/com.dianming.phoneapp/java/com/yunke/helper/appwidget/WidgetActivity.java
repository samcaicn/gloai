package com.yunke.helper.appwidget;
public final class WidgetActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final com.yunke.helper.appwidget.WidgetActivity$Companion a;
    public static final int b;
    private static boolean c;

    static WidgetActivity()
    {
        com.yunke.helper.appwidget.WidgetActivity.a = new com.yunke.helper.appwidget.WidgetActivity$Companion(0);
        return;
    }

    public WidgetActivity()
    {
        return;
    }

    public static final synthetic boolean J()
    {
        return com.yunke.helper.appwidget.WidgetActivity.c;
    }

    public static final synthetic void K(boolean p0)
    {
        com.yunke.helper.appwidget.WidgetActivity.c = p0;
        return;
    }

    protected void onCreate(android.os.Bundle p6)
    {
        super.onCreate(p6);
        android.content.Intent v6_48 = this.getIntent().getStringExtra("data");
        android.content.Intent v0_55 = new StringBuilder();
        v0_55.append("data---");
        v0_55.append(v6_48);
        com.yunke.util.j.a("widget-----", v0_55.toString());
        if (!android.text.TextUtils.isEmpty(v6_48)) {
            android.content.Intent v0_47;
            com.yunke.helper.appwidget.WidgetActivity.c = 0;
            android.content.Intent v6_36 = com.yunke.util.GsonUtils.a.a(v6_48, com.yunke.common.module.AppWidgetSubItem);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_36, "null cannot be cast to non-null type com.yunke.common.module.AppWidgetSubItem");
            android.content.Intent v6_39 = ((com.yunke.common.module.AppWidgetSubItem) v6_36);
            android.content.Intent v0_46 = kotlin.text.StringsKt.toIntOrNull(v6_39.getRoutePath());
            if (v0_46 == null) {
                v0_47 = -1;
            } else {
                v0_47 = v0_46.intValue();
            }
            android.content.Intent v0_48 = com.yunke.helper.utils.FunctionConfigHelper.a.c(v0_47);
            if (v0_48 == null) {
                android.content.Intent v6_46 = v6_39.getRoutePath();
                android.content.Intent v0_49 = v6_46.hashCode();
                if (v0_49 == 49) {
                    if (v6_46.equals("1")) {
                        android.content.Intent v6_50 = new android.content.Intent();
                        v6_50.setFlags(67108864);
                        v6_50.setClass(this, com.yunke.helper.ui.GroupAddFriendSettingActivity);
                        this.startActivity(v6_50);
                    }
                } else {
                    if (v0_49 == 1629) {
                        if (v6_46.equals("30")) {
                            android.content.Intent v6_53 = new android.content.Intent();
                            v6_53.setFlags(67108864);
                            v6_53.setClass(this, com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity);
                            this.startActivity(v6_53);
                        }
                    } else {
                        if (v0_49 == 48751) {
                            if (v6_46.equals("142")) {
                                android.content.Intent v6_56 = new android.content.Intent();
                                v6_56.setFlags(67108864);
                                v6_56.setClass(this, com.yunke.helper.ui.LikeCommentsActivity);
                                this.startActivity(v6_56);
                            }
                        } else {
                            if (v0_49 == 48813) {
                                if (v6_46.equals("162")) {
                                    android.content.Intent v6_59 = new android.content.Intent();
                                    v6_59.setFlags(67108864);
                                    v6_59.setClass(this, com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity);
                                    this.startActivity(v6_59);
                                }
                            } else {
                                if (v0_49 == 48878) {
                                    if (v6_46.equals("185")) {
                                        android.content.Intent v6_1 = new android.content.Intent();
                                        v6_1.setFlags(67108864);
                                        v6_1.setClass(this, com.yunke.helper.ui.tiktok.TokerRecordActivity);
                                        this.startActivity(v6_1);
                                    }
                                } else {
                                    switch (v0_49) {
                                        case 52:
                                            if (v6_46.equals("4")) {
                                                android.content.Intent v6_10 = new android.content.Intent();
                                                v6_10.setFlags(67108864);
                                                v6_10.setClass(this, com.yunke.helper.ui.MassSendFriendSettingActivity);
                                                this.startActivity(v6_10);
                                            }
                                            break;
                                        case 53:
                                            if (v6_46.equals("5")) {
                                                android.content.Intent v6_7 = new android.content.Intent();
                                                v6_7.setFlags(67108864);
                                                v6_7.setClass(this, com.yunke.helper.ui.MassSendGroupSettingActivity);
                                                this.startActivity(v6_7);
                                            }
                                            break;
                                        case 54:
                                            if (v6_46.equals("6")) {
                                                android.content.Intent v6_4 = new android.content.Intent();
                                                v6_4.setFlags(67108864);
                                                v6_4.setClass(this, com.yunke.helper.ui.SeniorMassSendFriendSettingActivity);
                                                this.startActivity(v6_4);
                                            }
                                            break;
                                        default:
                                            switch (v0_49) {
                                                case 48817:
                                                    if (v6_46.equals("166")) {
                                                        android.content.Intent v6_22 = new android.content.Intent();
                                                        v6_22.setFlags(67108864);
                                                        v6_22.setClass(this, com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity);
                                                        this.startActivity(v6_22);
                                                    }
                                                    break;
                                                case 48818:
                                                    if (v6_46.equals("167")) {
                                                        android.content.Intent v6_19 = new android.content.Intent();
                                                        v6_19.setFlags(67108864);
                                                        v6_19.setClass(this, com.yunke.helper.ui.tiktok.TokerRecordActivity);
                                                        this.startActivity(v6_19);
                                                    }
                                                    break;
                                                case 48819:
                                                    if (v6_46.equals("168")) {
                                                        android.content.Intent v6_16 = new android.content.Intent();
                                                        v6_16.setFlags(67108864);
                                                        v6_16.setClass(this, com.yunke.helper.ui.tiktok.TokerRecordCityActivity);
                                                        this.startActivity(v6_16);
                                                    }
                                                    break;
                                                case 48820:
                                                    if (v6_46.equals("169")) {
                                                        android.content.Intent v6_13 = new android.content.Intent();
                                                        v6_13.setFlags(67108864);
                                                        v6_13.setClass(this, com.yunke.helper.ui.xhs.XiaoHongShuRecordActivity);
                                                        this.startActivity(v6_13);
                                                    }
                                                    break;
                                                default:
                                                    switch (v0_49) {
                                                        case 48847:
                                                            if (v6_46.equals("175")) {
                                                                android.content.Intent v6_35 = new android.content.Intent();
                                                                v6_35.setFlags(67108864);
                                                                v6_35.setClass(this, com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity);
                                                                this.startActivity(v6_35);
                                                            }
                                                            break;
                                                        case 48848:
                                                            if (v6_46.equals("176")) {
                                                                android.content.Intent v6_32 = new android.content.Intent();
                                                                v6_32.setFlags(67108864);
                                                                v6_32.setClass(this, com.yunke.helper.ui.tiktok.TokerHistoryActivity);
                                                                this.startActivity(v6_32);
                                                            }
                                                            break;
                                                        case 48849:
                                                            if (v6_46.equals("177")) {
                                                                android.content.Intent v6_29 = new android.content.Intent();
                                                                v6_29.putExtra("type", 1);
                                                                v6_29.setFlags(67108864);
                                                                v6_29.setClass(this, com.yunke.helper.ui.materialHome.HomeTaskListActivity);
                                                                this.startActivity(v6_29);
                                                            }
                                                            break;
                                                        case 48850:
                                                            if (v6_46.equals("178")) {
                                                                android.content.Intent v6_25 = new android.content.Intent();
                                                                v6_25.setFlags(67108864);
                                                                v6_25.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity);
                                                                this.startActivity(v6_25);
                                                            }
                                                            break;
                                                        case 48851:
                                                            if (v6_46.equals("179")) {
                                                                com.yunke.helper.appwidget.WidgetActivity.c = 1;
                                                                android.content.Intent v0_19 = new android.content.Intent();
                                                                v0_19.setFlags(67108864);
                                                                v0_19.putExtra("widgetModel", v6_46);
                                                                v0_19.setClass(this, com.yunke.helper.ui.newMain.NewMainActivity);
                                                                this.startActivity(v0_19);
                                                            }
                                                            break;
                                                        default:
                                                            switch (v0_49) {
                                                                case 48873:
                                                                    if (v6_46.equals("180")) {
                                                                        android.content.Intent v6_43 = new android.content.Intent();
                                                                        v6_43.setFlags(67108864);
                                                                        v6_43.setClass(this, com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity);
                                                                        this.startActivity(v6_43);
                                                                    }
                                                                    break;
                                                                case 48874:
                                                                    if (v6_46.equals("181")) {
                                                                        android.content.Intent v6_40 = new android.content.Intent();
                                                                        v6_40.setFlags(67108864);
                                                                        v6_40.setClass(this, com.yunke.helper.ui.home.HomeFunctionActivity);
                                                                        this.startActivity(v6_40);
                                                                    }
                                                                    break;
                                                                case 48875:
                                                                    if (v6_46.equals("182")) {
                                                                        com.yunke.helper.appwidget.WidgetActivity.c = 1;
                                                                        android.content.Intent v0_38 = new android.content.Intent();
                                                                        v0_38.setFlags(67108864);
                                                                        v0_38.putExtra("widgetModel", v6_46);
                                                                        v0_38.setClass(this, com.yunke.helper.ui.newMain.NewMainActivity);
                                                                        this.startActivity(v0_38);
                                                                    }
                                                                    break;
                                                                case 48876:
                                                                    if (v6_46.equals("183")) {
                                                                        com.yunke.helper.appwidget.WidgetActivity.c = 1;
                                                                        android.content.Intent v0_33 = new android.content.Intent();
                                                                        v0_33.setFlags(67108864);
                                                                        v0_33.putExtra("widgetModel", v6_46);
                                                                        v0_33.setClass(this, com.yunke.helper.ui.newMain.NewMainActivity);
                                                                        this.startActivity(v0_33);
                                                                    }
                                                                    break;
                                                                default:
                                                            }
                                                    }
                                            }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                android.content.Intent v6_45 = new android.content.Intent();
                v6_45.putExtra("functionItem", v0_48);
                v6_45.setClass(this, com.yunke.helper.ui.function.FunctionActivity);
                this.startActivity(v6_45);
                this.finish();
                return;
            }
        }
        this.finish();
        return;
    }
}
