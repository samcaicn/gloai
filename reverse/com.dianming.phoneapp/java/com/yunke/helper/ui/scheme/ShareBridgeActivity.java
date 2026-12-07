package com.yunke.helper.ui.scheme;
public final class ShareBridgeActivity extends androidx.appcompat.app.AppCompatActivity {
    public static final int g = 8;
    private final String a;
    private int b;
    private boolean c;
    private String d;
    private com.tencent.mm.opensdk.openapi.IWXAPI e;
    private Thread f;

    static ShareBridgeActivity()
    {
        return;
    }

    public ShareBridgeActivity()
    {
        this.a = "ShareBridgeActivity";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.scheme.ShareBridgeActivity p0, kotlin.jvm.internal.Ref$ObjectRef p1, String p2, String p3, kotlin.jvm.internal.Ref$ObjectRef p4)
    {
        com.yunke.helper.ui.scheme.ShareBridgeActivity.N(p0, p1, p2, p3, p4);
        return;
    }

    private final kotlin.Pair L(String p12)
    {
        kotlin.Pair v0_1 = new StringBuilder();
        v0_1.append("+86");
        v0_1.append(p12);
        kotlin.Pair v0_5 = v0_1.toString();
        String v1_9 = new StringBuilder();
        v1_9.append("号码搜索过程小米通讯录开始 ");
        v1_9.append(p12);
        com.yunke.util.j.c("wxz", v1_9.toString());
        String v3_0 = this.getContentResolver();
        android.database.Cursor v4_0 = android.provider.ContactsContract$Data.CONTENT_URI;
        String v6_2 = new StringBuilder();
        v6_2.append("replace(data1,\' \',\'\')=\'");
        v6_2.append(p12);
        v6_2.append("\' or replace(data1,\' \',\'\')=\'");
        v6_2.append(v0_5);
        v6_2.append("\'");
        kotlin.Pair v0_3 = v3_0.query(v4_0, new String[] {"raw_contact_id"}), v6_2.toString(), 0, 0);
        if (v0_3 == null) {
            com.yunke.util.j.c("wxz", "号码搜索过程 cursor==null");
        } else {
            int v10 = 1;
            if (v0_3.moveToNext() != 1) {
            } else {
                String v1_5 = v0_3.getInt(v0_3.getColumnIndex("raw_contact_id"));
                v0_3.close();
                boolean v5_2 = v4_0;
                android.database.Cursor v4_1 = this.getContentResolver();
                String v7_4 = new StringBuilder();
                v7_4.append("raw_contact_id=");
                v7_4.append(v1_5);
                android.database.Cursor v4_2 = v4_1.query(v5_2, new String[] {"mimetype", "data1"}), v7_4.toString(), 0, 0);
                if (v4_2 != null) {
                    v10 = 0;
                }
                boolean v5_4 = new StringBuilder();
                v5_4.append("号码搜索过程 contactId=");
                v5_4.append(v1_5);
                v5_4.append("  noteCursor null=");
                v5_4.append(v10);
                com.yunke.util.j.c("wxz", v5_4.toString());
                if (v4_2 != null) {
                    String v1_0 = "";
                    while (v4_2.moveToNext()) {
                        String v2_4 = v4_2.getString(v4_2.getColumnIndex("data1"));
                        if (android.text.TextUtils.equals("vnd.android.cursor.item/name", v4_2.getString(v4_2.getColumnIndex("mimetype")))) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "data1");
                            v1_0 = v2_4;
                        }
                    }
                    v4_2.close();
                    return new kotlin.Pair(v1_0, p12);
                }
            }
        }
        return 0;
    }

    private final void M()
    {
        com.yunke.helper.ui.scheme.ShareBridgeActivity v0_14 = this.getIntent().getIntExtra("type", 0);
        this.b = v0_14;
        if (v0_14 != null) {
            this.c = this.getIntent().getBooleanExtra("auto", 0);
            kotlin.jvm.internal.Ref$ObjectRef v2_15 = com.yunke.helper.a0.n().p().s0(1);
            if (v2_15 == null) {
                v2_15 = com.yunke.common.utils.b0.h("key_appid", "");
            }
            this.d = v2_15;
            if (!android.text.TextUtils.isEmpty(v2_15)) {
                com.yunke.helper.ui.scheme.a v1_22 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, this.d, 1);
                this.e = v1_22;
                String v4_3 = this.b;
                String v5_3 = this.d;
                Thread v6_10 = new StringBuilder();
                v6_10.append("----------type=");
                v6_10.append(v4_3);
                v6_10.append("  wechatAppId=");
                v6_10.append(v5_3);
                v6_10.append(" mWechatApi=");
                v6_10.append(v1_22);
                com.yunke.util.LogUtils.a.c(v6_10.toString());
                if ((!android.text.TextUtils.isEmpty(this.d)) && (this.e != null)) {
                    this.a0();
                    return;
                } else {
                    android.widget.Toast.makeText(this, "分享异常 error:-40099", 1).show();
                    return;
                }
            } else {
                com.yunke.helper.util.f.a("微信appid为空");
                return;
            }
        } else {
            com.yunke.helper.ui.scheme.ShareBridgeActivity v0_16 = this.getIntent().getData();
            if (v0_16 != null) {
                String v3_4 = com.yunke.util.LogUtils.a;
                String v4_6 = v0_16.getHost();
                String v5_4 = v0_16.getPath();
                Thread v6_11 = v0_16.getQuery();
                int v8_2 = v0_16.getQueryParameter("taskType");
                int v10_2 = v0_16.getQueryParameter("phoneNumber");
                String v12_1 = v0_16.getQueryParameter("jdAccountType");
                String v14_3 = v0_16.getQueryParameter("jdPin");
                String v15_2 = new StringBuilder();
                v15_2.append("=======哦哦哦哦哦host = ");
                v15_2.append(v4_6);
                v15_2.append("  path=");
                v15_2.append(v5_4);
                v15_2.append("  query =");
                v15_2.append(v6_11);
                v15_2.append(" taskType=");
                v15_2.append(v8_2);
                v15_2.append(" phoneNumber=");
                v15_2.append(v10_2);
                v15_2.append("jdAccountType=");
                v15_2.append(v12_1);
                v15_2.append(" jdPin=");
                v15_2.append(v14_3);
                v3_4.c(v15_2.toString());
                String v14_1 = this.U();
                String v15_0 = v0_16.getHost();
                com.yunke.util.LogUtils v16 = v3_4;
                String v3_0 = v0_16.getPath();
                kotlin.jvm.internal.Ref$ObjectRef v2_1 = v0_16.getQuery();
                String v18 = v14_1;
                String v14_2 = v0_16.getQueryParameter("taskType");
                int v9_0 = v0_16.getQueryParameter("phoneNumber");
                String v7_0 = v0_16.getQueryParameter("jdAccountType");
                int v11_0 = v0_16.getQueryParameter("jdPin");
                StringBuilder v13_1 = new StringBuilder();
                v13_1.append("=======哦哦哦哦哦host = ");
                v13_1.append(v15_0);
                v13_1.append("  path=");
                v13_1.append(v3_0);
                v13_1.append("  query =");
                v13_1.append(v2_1);
                v13_1.append(" taskType=");
                v13_1.append(v14_2);
                v13_1.append(" phoneNumber=");
                v13_1.append(v9_0);
                v13_1.append("jdAccountType=");
                v13_1.append(v7_0);
                v13_1.append(" jdPin=");
                v13_1.append(v11_0);
                v13_1.append(" tiktokVersionName=");
                v13_1.append(v18);
                com.yunke.util.j.c("wxz", v13_1.toString());
                String v5_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                v5_2.element = "";
                String v3_1 = v0_16.getQueryParameter("taskType");
                String v4_2 = v0_16.getQueryParameter("jdPin");
                if (v0_16.getQueryParameter("jdAccountType") != null) {
                    kotlin.jvm.internal.Ref$ObjectRef v2_7 = v0_16.getQueryParameter("jdAccountType");
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_7);
                    v5_2.element = v2_7;
                }
                Thread v6_2 = v0_16.getQuery();
                if ((v6_2 != null) && (v3_1 != null)) {
                    com.yunke.helper.ui.scheme.ShareBridgeActivity v0_4 = v6_2.substring((kotlin.text.StringsKt.indexOf$default(v6_2, "&phoneNumber=", 0, 0, 6, 0) + 13), v6_2.length());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "this as java.lang.String…ing(startIndex, endIndex)");
                    if ((v0_4 != null) && ((v4_2 != null) && (v5_2.element != null))) {
                        kotlin.jvm.internal.Ref$ObjectRef v2_14 = new kotlin.jvm.internal.Ref$ObjectRef();
                        v2_14.element = "";
                        com.yunke.helper.ui.scheme.a v1_6 = v3_1.hashCode();
                        if (v1_6 == 49) {
                            if (v3_1.equals("1")) {
                                com.yunke.helper.ui.scheme.ShareBridgeActivity v0_5 = com.yunke.helper.utils.a.a(v0_4, "B594YN2OXWFZ3GVP");
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "decrypt(phoneNumber, AESUtil.PASSWWORD)");
                                v2_14.element = v0_5;
                                com.yunke.helper.ui.scheme.a v1_14 = new StringBuilder();
                                v1_14.append("=======哦哦哦哦哦 phone=");
                                v1_14.append(v0_5);
                                v16.c(v1_14.toString());
                            }
                        } else {
                            if (v1_6 == 50) {
                                if (v3_1.equals("2")) {
                                }
                            } else {
                                if ((v1_6 == 1824) && (v3_1.equals("99"))) {
                                    v2_14.element = v0_4;
                                }
                            }
                        }
                        if ((android.text.TextUtils.isEmpty(((CharSequence) v2_14.element))) || (android.text.TextUtils.isEmpty(v4_2))) {
                            com.yunke.helper.ui.scheme.ShareBridgeActivity v0_11 = this;
                        } else {
                            v0_11 = this;
                            new Thread(new com.yunke.helper.ui.scheme.a(this, v2_14, v3_1, v4_2, v5_2)).start();
                        }
                        v0_11.finish();
                        return;
                    }
                }
            }
            return;
        }
    }

    private static final void N(com.yunke.helper.ui.scheme.ShareBridgeActivity p1, kotlin.jvm.internal.Ref$ObjectRef p2, String p3, String p4, kotlin.jvm.internal.Ref$ObjectRef p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$jdAccountType");
        p1.b0(((String) p2.element), p3, p4, ((String) p5.element));
        return;
    }

    private final boolean O()
    {
        String v4_1;
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = v0_0.R0("首页").d0("com.ss.android.ugc.aweme.lite").m("TextView").P(50);
        int v0_5 = v0_0.R0("我").d0("com.ss.android.ugc.aweme.lite").m("TextView").v("我，按钮").P(50);
        String v3_0 = 0;
        if (v1_1 == null) {
            v4_1 = 0;
        } else {
            v4_1 = v1_1.r();
        }
        if (v0_5 != 0) {
            v3_0 = v0_5.r();
        }
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("--------- obj ooo   home =");
        v5_1.append(v4_1);
        v5_1.append(" mine=");
        v5_1.append(v3_0);
        v5_1.append(" ");
        com.yunke.util.LogUtils.a.c(v5_1.toString());
        if ((v1_1 == null) || (v0_5 == 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic boolean Q(com.yunke.helper.ui.scheme.ShareBridgeActivity p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.P(p1, p2);
    }

    private final kotlin.Triple R(String p31)
    {
        String v9_0;
        Integer v1_0 = com.yunke.rpa.api.By.a;
        int v2_3 = v1_0.R0(p31).m("TextView").P(1000);
        com.yunke.util.LogUtils v6 = com.yunke.util.LogUtils.a;
        if (v2_3 == 0) {
            v9_0 = 0;
        } else {
            v9_0 = 1;
        }
        String v11_0;
        if (v2_3 == 0) {
            v11_0 = 0;
        } else {
            v11_0 = v2_3.Q0();
        }
        String v11_2;
        String v12_0 = "";
        if (v11_0 == null) {
            v11_2 = "";
        } else {
            v11_2 = v2_3.Q0();
        }
        String v13_19;
        String v13_17 = new StringBuilder();
        v13_17.append("--------- obj  tv_name= ");
        v13_17.append(v9_0);
        v13_17.append("  text=");
        v13_17.append(v11_2);
        v13_17.append(" ");
        v6.c(v13_17.toString());
        if (v2_3 == 0) {
            v13_19 = 0;
        } else {
            v13_19 = 1;
        }
        String v14_6;
        if (v2_3 == 0) {
            v14_6 = 0;
        } else {
            v14_6 = v2_3.Q0();
        }
        String v14_7;
        if (v14_6 == null) {
            v14_7 = "";
        } else {
            v14_7 = v2_3.Q0();
        }
        int v7_25;
        String v15_20 = new StringBuilder();
        v15_20.append("---------  followFriends --------- obj  tv_name= ");
        v15_20.append(v13_19);
        v15_20.append("  text=");
        v15_20.append(v14_7);
        v15_20.append(" ");
        com.yunke.util.j.c("wxz", v15_20.toString());
        if (v2_3 == 0) {
            v7_25 = 0;
        } else {
            v7_25 = v2_3.u0();
        }
        int v7_26;
        if (v7_25 == 0) {
            v7_26 = 0;
        } else {
            v7_26 = 1;
        }
        int v2_2;
        String v13_21 = new StringBuilder();
        v13_21.append("--------- obj 关注状态—-----关注 nameNode=");
        v13_21.append(v7_26);
        v13_21.append(" ");
        com.yunke.util.j.c("wxz", v13_21.toString());
        if (v2_3 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_3.u0();
        }
        if (v2_2 == 0) {
            return 0;
        } else {
            String v13_22;
            int v7_31 = v2_2.N(v1_0.V0("抖音昵称: ").m("TextView"));
            if (v7_31 == 0) {
                v13_22 = 0;
            } else {
                v13_22 = v7_31.Q0();
            }
            int v16_0;
            String v14_10 = new StringBuilder();
            v14_10.append("--------- obj 关注状态—-----客户名称: ");
            v14_10.append(v13_22);
            v14_10.append(" ");
            v6.c(v14_10.toString());
            if (v7_31 == 0) {
                v16_0 = "";
            } else {
                int v7_0 = v7_31.Q0();
                String v13_2 = new StringBuilder();
                v13_2.append("--------- obj 关注状态—-----抖音昵称 11:");
                v13_2.append(v7_0);
                v13_2.append(" ");
                v6.c(v13_2.toString());
                if (android.text.TextUtils.isEmpty(v7_0)) {
                } else {
                    int v16_1 = v7_0;
                    String v13_5 = v16_1;
                    int v7_3 = v13_5.substring((kotlin.text.StringsKt.lastIndexOf$default(v16_1, ":", 0, 0, 6, 0) + 1), v13_5.length());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "this as java.lang.String…ing(startIndex, endIndex)");
                    v16_0 = v7_3;
                }
            }
            int v10_0;
            int v7_4 = kotlin.text.StringsKt.replace$default(v16_0, " ", "", 0, 4, 0);
            String v13_8 = new StringBuilder();
            v13_8.append("--------- obj 关注状态—-----抖音昵称:");
            v13_8.append(v7_4);
            v13_8.append(" ");
            v6.c(v13_8.toString());
            Thread.sleep(2000);
            String v15_2 = v2_2.N(v1_0.R0("关注"));
            if (v15_2 != null) {
                v10_0 = 0;
            } else {
                v10_0 = 1;
            }
            int v10_2;
            String v13_12 = new StringBuilder();
            v13_12.append("--------- obj 关注状态—-----关注 ");
            v13_12.append(v10_0);
            v13_12.append(" ");
            v6.c(v13_12.toString());
            if (v15_2 != null) {
                v10_2 = 0;
            } else {
                v10_2 = 1;
            }
            int v4_10;
            com.yunke.rpa.uni.UiObject v22_0;
            String v13_14 = new StringBuilder();
            v13_14.append("--------- obj 关注状态—-----关注 ");
            v13_14.append(v10_2);
            v13_14.append(" ");
            com.yunke.util.j.c("wxz", v13_14.toString());
            int v20_2 = 6;
            if (v15_2 == null) {
                boolean v5_0;
                v22_0 = 500;
                int v4_2 = v2_2.N(v1_0.R0("已关注"));
                if (v4_2 != 0) {
                    v5_0 = 0;
                } else {
                    v5_0 = 1;
                }
                boolean v5_2;
                String v15_4 = new StringBuilder();
                v15_4.append("--------- obj 关注状态—-----已关注 ");
                v15_4.append(v5_0);
                v6.c(v15_4.toString());
                if (v4_2 != 0) {
                    v5_2 = 0;
                } else {
                    v5_2 = 1;
                }
                String v15_6 = new StringBuilder();
                v15_6.append("--------- obj 关注状态—-----已关注 ");
                v15_6.append(v5_2);
                com.yunke.util.j.c("wxz", v15_6.toString());
                if (v4_2 == 0) {
                    boolean v5_4;
                    int v4_4 = v2_2.N(v1_0.R0("互相关注"));
                    if (v4_4 != 0) {
                        v5_4 = 0;
                    } else {
                        v5_4 = 1;
                    }
                    boolean v5_6;
                    StringBuilder v8_3 = new StringBuilder();
                    v8_3.append("--------- obj 关注状态—-----互相关注 ");
                    v8_3.append(v5_4);
                    v6.c(v8_3.toString());
                    if (v4_4 != 0) {
                        v5_6 = 0;
                    } else {
                        v5_6 = 1;
                    }
                    StringBuilder v8_5 = new StringBuilder();
                    v8_5.append("--------- obj 关注状态—-----互相关注 ");
                    v8_5.append(v5_6);
                    com.yunke.util.j.c("wxz", v8_5.toString());
                    if (v4_4 == 0) {
                        boolean v5_8;
                        int v4_6 = v2_2.N(v1_0.R0("已请求"));
                        if (v4_6 != 0) {
                            v5_8 = 0;
                        } else {
                            v5_8 = 1;
                        }
                        boolean v5_10;
                        StringBuilder v8_7 = new StringBuilder();
                        v8_7.append("--------- obj 关注状态—-----已请求 ");
                        v8_7.append(v5_8);
                        v6.c(v8_7.toString());
                        if (v4_6 != 0) {
                            v5_10 = 0;
                        } else {
                            v5_10 = 1;
                        }
                        StringBuilder v8_9 = new StringBuilder();
                        v8_9.append("--------- obj 关注状态—-----已请求 ");
                        v8_9.append(v5_10);
                        com.yunke.util.j.c("wxz", v8_9.toString());
                        if (v4_6 == 0) {
                            boolean v5_12;
                            int v4_9 = v2_2.N(v1_0.R0("回关"));
                            if (v4_9 != 0) {
                                v5_12 = 0;
                            } else {
                                v5_12 = 1;
                            }
                            boolean v5_14;
                            StringBuilder v8_11 = new StringBuilder();
                            v8_11.append("--------- obj 关注状态—-----回关 ");
                            v8_11.append(v5_12);
                            v6.c(v8_11.toString());
                            if (v4_9 != 0) {
                                v5_14 = 0;
                            } else {
                                v5_14 = 1;
                            }
                            StringBuilder v8_13 = new StringBuilder();
                            v8_13.append("--------- obj 关注状态—-----回关 ");
                            v8_13.append(v5_14);
                            com.yunke.util.j.c("wxz", v8_13.toString());
                            if (v4_9 == 0) {
                                v4_10 = 0;
                            } else {
                                if (v4_9.s()) {
                                    v4_10 = 6;
                                } else {
                                    int v4_11 = v4_9.u0();
                                    if (v4_11 == 0) {
                                    } else {
                                        v4_11.s();
                                    }
                                }
                            }
                        } else {
                            v4_10 = 4;
                        }
                    } else {
                        v4_10 = 3;
                    }
                } else {
                    v4_10 = 2;
                }
            } else {
                if (v15_2.s()) {
                    v22_0 = 500;
                } else {
                    String v15_10 = v15_2.u0();
                    if (v15_10 != null) {
                        v15_10.s();
                    }
                    Thread.sleep(500);
                    v22_0 = 500;
                    String v15_15 = v1_0.q("Button").n0("确认").u(1).P(1000);
                    if (v15_15 != null) {
                        v15_15.s();
                        Thread.sleep(1000);
                    }
                    v4_10 = 1;
                }
            }
            int v7_7;
            boolean v5_18 = v7_4;
            com.yunke.rpa.uni.UiObject v0_2 = v1_0.q("TextView").n0(p31).P(1000);
            if (v0_2 == null) {
                v7_7 = 0;
            } else {
                int v7_6 = v0_2.u0();
                if (v7_6 == 0) {
                } else {
                    v7_7 = Boolean.valueOf(v7_6.s());
                }
            }
            StringBuilder v8_14;
            if (v0_2 == null) {
                v8_14 = 0;
            } else {
                v8_14 = v0_2.u0();
            }
            StringBuilder v8_15;
            if (v8_14 != null) {
                v8_15 = 0;
            } else {
                v8_15 = 1;
            }
            com.yunke.rpa.uni.UiObject v0_6;
            String v15_17 = new StringBuilder();
            com.yunke.rpa.uni.UiObject v31_1 = v0_2;
            v15_17.append("--------- obj item= ");
            v15_17.append(v8_15);
            v15_17.append("  itemClick=");
            v15_17.append(v7_7);
            v6.c(v15_17.toString());
            if (v31_1 == null) {
                v0_6 = 0;
            } else {
                v0_6 = v31_1.u0();
            }
            com.yunke.rpa.uni.UiObject v0_7;
            if (v0_6 != null) {
                v0_7 = 0;
            } else {
                v0_7 = 1;
            }
            com.yunke.rpa.uni.UiObject v0_14;
            StringBuilder v8_17 = new StringBuilder();
            v8_17.append("--------- obj 关注状态—-----followFriends 进入下级界面 ");
            v8_17.append(v0_7);
            v8_17.append(" itemClickState=");
            v8_17.append(v7_7);
            com.yunke.util.j.c("wxz", v8_17.toString());
            com.yunke.rpa.uni.UiObject v0_12 = v1_0.R0("获赞").P(50);
            if (v0_12 == null) {
                v0_14 = 0;
            } else {
                com.yunke.rpa.uni.UiObject v0_13 = v0_12.u0();
                if (v0_13 == null) {
                } else {
                    v0_14 = Boolean.valueOf(v0_13.s());
                }
            }
            int v10_5;
            int v7_11 = new StringBuilder();
            v7_11.append("--------- obj 关注状态—-----followFriends 进入下级界面 获取关注人的赞 ");
            v7_11.append(v0_14);
            v6.c(v7_11.toString());
            int v7_14 = new StringBuilder();
            v7_14.append("--------- obj 关注状态—-----followFriends 进入下级界面 获取关注人的赞 ");
            v7_14.append(v0_14);
            com.yunke.util.j.c("wxz", v7_14.toString());
            com.yunke.rpa.uni.UiObject v0_18 = v1_0.R0("确认").P(50);
            if (v0_18 == null) {
                v10_5 = 0;
            } else {
                v10_5 = Boolean.valueOf(v0_18.s());
            }
            int v7_16;
            if (v10_5 != 0) {
                v7_16 = 0;
            } else {
                v7_16 = 1;
            }
            com.yunke.rpa.uni.UiObject v0_21 = new StringBuilder();
            v0_21.append("--------- obj 关注状态—-----followFriends 进入下级界面 获取关注人的confirm= ");
            v0_21.append(v7_16);
            com.yunke.util.j.c("wxz", v0_21.toString());
            Thread.sleep(v22_0);
            com.yunke.rpa.uni.UiObject v0_26 = v1_0.V0("抖音号：").m("TextView").P(2000);
            if ((v0_26 != null) && (!android.text.TextUtils.isEmpty(v0_26.Q0()))) {
                v12_0 = ((String) kotlin.text.StringsKt.split$default(v0_26.Q0(), new String[] {"抖音号："}), 0, 0, 6, 0).get(1));
            }
            com.yunke.rpa.uni.UiObject v0_31 = new StringBuilder();
            v0_31.append("--------- obj 关注状态—-----followFriends 进入下级界面 获取关注人的tiktokNumber= ");
            v0_31.append(v12_0);
            com.yunke.util.j.c("wxz", v0_31.toString());
            if (v4_10 == 1) {
                if (v1_0.R0("已关注").m("TextView").P(v22_0) == null) {
                    v4_10 = v20_2;
                }
            } else {
                if (v4_10 == 4) {
                    if (v2_2.N(v1_0.R0("已请求")) == null) {
                        v20_2 = 7;
                    }
                } else {
                    if ((v4_10 == 5) && (v2_2.N(v1_0.R0("互相关注")) == null)) {
                        v20_2 = 8;
                    }
                }
            }
            com.yunke.rpa.uni.UiObject v0_43 = new StringBuilder();
            v0_43.append("--------- obj ooo item  抖音号 =");
            v0_43.append(v12_0);
            v0_43.append(" 抖音昵称 =  followState=");
            v0_43.append(v4_10);
            v6.c(v0_43.toString());
            com.yunke.rpa.uni.UiObject v0_46 = new StringBuilder();
            v0_46.append("--------- obj ooo item  抖音号 =");
            v0_46.append(v12_0);
            v0_46.append(" 抖音昵称 = followState=");
            v0_46.append(v4_10);
            com.yunke.util.j.c("wxz", v0_46.toString());
            return new kotlin.Triple(v12_0, v5_18, Integer.valueOf(v4_10));
        }
    }

    private final kotlin.Pair X(String p17)
    {
        String v9_6;
        Boolean v1_0 = com.yunke.rpa.api.By.a;
        Boolean v2_11 = v1_0.R0(p17).m("TextView").P(1000);
        com.yunke.util.LogUtils v6 = com.yunke.util.LogUtils.a;
        int v7 = 1;
        boolean v8 = 0;
        if (v2_11 == null) {
            v9_6 = 0;
        } else {
            v9_6 = 1;
        }
        StringBuilder v11_2;
        String v10_0 = 0;
        if (v2_11 == null) {
            v11_2 = 0;
        } else {
            v11_2 = v2_11.Q0();
        }
        StringBuilder v11_3;
        String v12_0 = "";
        if (v11_2 == null) {
            v11_3 = "";
        } else {
            v11_3 = v2_11.Q0();
        }
        String v13_4;
        String v13_2 = new StringBuilder();
        v13_2.append("---------tiktok 私信= ");
        v13_2.append(v9_6);
        v13_2.append("  text=");
        v13_2.append(v11_3);
        v13_2.append(" ");
        v6.c(v13_2.toString());
        if (v2_11 == null) {
            v13_4 = 0;
        } else {
            v13_4 = 1;
        }
        String v14_1;
        if (v2_11 == null) {
            v14_1 = 0;
        } else {
            v14_1 = v2_11.Q0();
        }
        if (v14_1 != null) {
            v12_0 = v2_11.Q0();
        }
        String v9_10;
        String v14_3 = new StringBuilder();
        v14_3.append("---------tiktok 私信=");
        v14_3.append(v13_4);
        v14_3.append("  text=");
        v14_3.append(v12_0);
        v14_3.append(" ");
        com.yunke.util.j.c("wxz", v14_3.toString());
        if (v2_11 == null) {
            v9_10 = 0;
        } else {
            v9_10 = v2_11.u0();
        }
        String v9_11;
        if (v9_10 == null) {
            v9_11 = 0;
        } else {
            v9_11 = 1;
        }
        Boolean v2_9;
        String v13_6 = new StringBuilder();
        v13_6.append("---------tiktok 私信= nameNode=");
        v13_6.append(v9_11);
        v13_6.append(" ");
        com.yunke.util.j.c("wxz", v13_6.toString());
        if (v2_11 == null) {
            v2_9 = 0;
        } else {
            v2_9 = v2_11.u0();
        }
        if (v2_9 == null) {
            return new kotlin.Pair(Boolean.FALSE, Boolean.FALSE);
        } else {
            Boolean v2_0;
            kotlin.Pair v0_24 = v1_0.q("TextView").n0(p17).P(1000);
            if (v0_24 == null) {
                v2_0 = 0;
            } else {
                Boolean v2_12 = v0_24.u0();
                if (v2_12 == null) {
                } else {
                    v2_0 = Boolean.valueOf(v2_12.s());
                }
            }
            String v9_0;
            if (v0_24 == null) {
                v9_0 = 0;
            } else {
                v9_0 = v0_24.u0();
            }
            String v9_1;
            if (v9_0 != null) {
                v9_1 = 0;
            } else {
                v9_1 = 1;
            }
            StringBuilder v11_1 = new StringBuilder();
            v11_1.append("---------tiktok 私信=obj item= ");
            v11_1.append(v9_1);
            v11_1.append("  itemClick=");
            v11_1.append(v2_0);
            v6.c(v11_1.toString());
            if (v0_24 != null) {
                v10_0 = v0_24.u0();
            }
            kotlin.Pair v0_1;
            if (v10_0 != null) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            String v9_5 = new StringBuilder();
            v9_5.append("---------tiktok 私信= obj 关注状态—-----followFriends 进入下级界面 ");
            v9_5.append(v0_1);
            v9_5.append(" itemClickState=");
            v9_5.append(v2_0);
            com.yunke.util.j.c("wxz", v9_5.toString());
            Thread.sleep(1000);
            v6.c("---------tiktok 私信=obj ooo item 私信 ");
            kotlin.Pair v0_8 = v1_0.q("ImageView").v("更多").P(1000);
            if (v0_8 != null) {
                v7 = 0;
            }
            Boolean v2_3 = new StringBuilder();
            v2_3.append("---------tiktok 私信= obj ooo item 私信 moreNode=");
            v2_3.append(v7);
            v6.c(v2_3.toString());
            if ((v0_8 == null) || (!v0_8.s())) {
                return new kotlin.Pair(Boolean.TRUE, Boolean.FALSE);
            } else {
                kotlin.Pair v0_14 = v1_0.q("TextView").n0("发私信").P(1000);
                if (v0_14 != null) {
                    kotlin.Pair v0_15 = v0_14.u0();
                    if (v0_15 != null) {
                        v8 = v0_15.s();
                    }
                }
                kotlin.Pair v0_17 = new StringBuilder();
                v0_17.append("---------tiktok 私信= obj ooo item 私信 moreNode 点击发私信=");
                v0_17.append(v8);
                v6.c(v0_17.toString());
                return new kotlin.Pair(Boolean.TRUE, Boolean.valueOf(v8));
            }
        }
    }

    private final void a0()
    {
        String v5_5 = this.getIntent().getIntExtra("targetScene", 0);
        boolean v0_20 = this.b;
        if (v0_20 == 1) {
            int v8_0 = v5_5;
            boolean v4_1 = this.getIntent().getStringExtra("text");
            if (!android.text.TextUtils.isEmpty(v4_1)) {
                if (com.yunke.helper.task.m4.Y1(this, v4_1, v8_0, this.c, "", 1, 0, 1, 0)) {
                    this.finish();
                }
            } else {
                android.widget.Toast.makeText(this, "分享异常 内容为空", 1).show();
                this.finish();
                return;
            }
        } else {
            int v6_0 = 0;
            if (v0_20 == 2) {
                int v8_6 = v5_5;
                boolean v0_18 = this.getIntent().getStringArrayListExtra("images");
                String v3_7 = this.getIntent().getStringExtra("description");
                if ((!v0_18) || (v0_18.size() <= 0)) {
                    android.widget.Toast.makeText(this, "分享异常 视频异常", 1).show();
                    return;
                } else {
                    boolean v0_22 = ((java.util.ArrayList) kotlin.collections.CollectionsKt.reversed(v0_18));
                    if (!this.K(v0_22)) {
                        android.widget.Toast.makeText(this, "分享异常 图片异常", 1).show();
                        return;
                    } else {
                        if (v0_22) {
                            boolean v4_5 = v0_22.iterator();
                            while (v4_5.hasNext()) {
                                com.yunke.helper.ui.scheme.ShareBridgeActivity.Q(this, ((String) v4_5.next()), 0, 2, 0);
                            }
                        }
                        if (v8_6 != 0) {
                            if ((v0_22) && (com.yunke.helper.task.m4.c2(this, v3_7, v0_22.size(), this.c, "", 1, 0, 0, 1, 0))) {
                                this.finish();
                                return;
                            }
                        } else {
                            if (v0_22) {
                                v6_0 = this.W(v0_22);
                            }
                            if (com.yunke.helper.task.m4.b2(this, v3_7, v6_0, this.c, 1)) {
                                this.finish();
                                return;
                            }
                        }
                    }
                }
            } else {
                if (v0_20 == 3) {
                    int v8_2 = v5_5;
                    boolean v0_5 = this.getIntent().getStringExtra("video");
                    String v3_0 = this.getIntent().getStringExtra("description");
                    if (android.text.TextUtils.isEmpty(v0_5)) {
                        android.widget.Toast.makeText(this, "分享异常 视频异常", 1).show();
                        return;
                    } else {
                        if (!new java.io.File(v0_5).exists()) {
                            android.widget.Toast.makeText(this, "分享异常 视频异常", 1).show();
                            return;
                        } else {
                            com.yunke.helper.ui.scheme.ShareBridgeActivity.Q(this, v0_5, 0, 2, 0);
                            if (v8_2 != 0) {
                                if (com.yunke.helper.task.m4.f2(this, v3_0, v0_5, "", this.c, "", 1, 0, 0, 1, 0)) {
                                    this.finish();
                                    return;
                                }
                            } else {
                                if (com.yunke.helper.task.m4.h2(this, v3_0, v0_5, this.c, 1)) {
                                    this.finish();
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    if (v0_20 == 4) {
                        boolean v0_12 = this.getIntent().getStringExtra("linkUrl");
                        boolean v4_2 = this.getIntent().getStringExtra("linkThumb");
                        int v6_2 = this.getIntent().getStringExtra("linkTitle");
                        int v7_1 = this.getIntent().getStringExtra("linkDesc");
                        if (!android.text.TextUtils.isEmpty(v4_2)) {
                            this.P(v4_2, 1);
                        }
                        if (com.yunke.helper.task.m4.X1(this, v4_2, v0_12, v6_2, v7_1, v5_5, this.c, "", 1, 0, 0)) {
                            this.finish();
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    private final void b0(String p24, String p25, String p26, String p27)
    {
        com.yunke.repository.db.table.TaskTiktokAddFriendsModel v6_4 = new StringBuilder();
        v6_4.append("---------抖音执行 抖音任务开始");
        v6_4.append(p24);
        v6_4.append(" jdPin=");
        v6_4.append(p26);
        v6_4.append(" jdAccountType=");
        v6_4.append(p27);
        com.yunke.util.j.c("wxz", v6_4.toString());
        com.yunke.repository.db.table.TaskTiktokAddFriendsModel v6_2 = new com.yunke.repository.db.table.TaskTiktokAddFriendsModel();
        v6_2.setCustomerPhone(p24);
        v6_2.setJdAccountType(p27);
        int v1_5 = this.L(p24);
        com.yunke.util.LogUtils v8_2 = com.yunke.util.GsonUtils.a.d(v1_5);
        String v9_7 = new StringBuilder();
        v9_7.append("---------抖音执行 通讯录检索到的数据");
        v9_7.append(v8_2);
        com.yunke.util.j.c("wxz", v9_7.toString());
        if (v1_5 == 0) {
            com.yunke.helper.task.TaskId.get().mCurrentId = -1;
            com.yunke.helper.utils.r.a("通讯录未检索到联系人");
            com.yunke.util.j.c("wxz", "---------抖音执行 通讯录未检索到联系人");
            return;
        } else {
            if ((android.text.TextUtils.isEmpty(((CharSequence) v1_5.getFirst()))) || (android.text.TextUtils.isEmpty(((CharSequence) v1_5.getSecond())))) {
                com.yunke.helper.task.TaskId.get().mCurrentId = -1;
                com.yunke.helper.utils.r.a("未检索到联系人名称或pinCode");
                com.yunke.util.j.c("wxz", "---------抖音执行 未检索到联系人名称或pinCode");
                return;
            } else {
                v6_2.setJdPinCode(p26);
                v6_2.setCustomerRemark(((String) v1_5.getFirst()));
                StringBuilder v10_23 = v1_5.getFirst();
                com.yunke.util.LogUtils v11_6 = v1_5.getSecond();
                int v12_11 = new StringBuilder();
                v12_11.append("---------obj ooo phoneName ");
                v12_11.append(v10_23);
                v12_11.append("  phone=");
                v12_11.append(v11_6);
                v12_11.append(" jdIdentifyingCode=");
                v12_11.append(p26);
                com.yunke.util.LogUtils.a.c(v12_11.toString());
                String v9_24 = v1_5.getFirst();
                int v12_13 = v1_5.getSecond();
                String v14_12 = new StringBuilder();
                v14_12.append("---------obj ooo phoneName ");
                v14_12.append(v9_24);
                v14_12.append("  phone=");
                v14_12.append(v12_13);
                v14_12.append(" jdIdentifyingCode=");
                v14_12.append(p26);
                v14_12.append("jdAccountType=");
                v14_12.append(p27);
                com.yunke.util.j.c("wxz", v14_12.toString());
                String v3_3 = new Thread(new com.yunke.helper.ui.scheme.ShareBridgeActivity$popupMonitoringRunnable(this));
                this.f = v3_3;
                v3_3.start();
                try {
                    this.startActivity(this.getPackageManager().getLaunchIntentForPackage("com.ss.android.ugc.aweme.lite"));
                    Thread.sleep(1000);
                    com.yunke.helper.task.TaskId.get().mCurrentId = 99999;
                } catch (Exception) {
                    com.yunke.helper.utils.r.a("未安装抖音极速版");
                    return;
                }
                if (!this.O()) {
                    String v9_2 = 0;
                    while (v9_2 < 15) {
                        Thread.sleep(1000);
                        com.yunke.util.LogUtils v11_1 = com.yunke.util.LogUtils.a;
                        int v12_1 = new StringBuilder();
                        v12_1.append("---------obj ooo 首页No backCount=");
                        v12_1.append(v9_2);
                        v11_1.c(v12_1.toString());
                        com.yunke.helper.accessibility.n.L0();
                        v9_2++;
                        if (this.O()) {
                            int v12_5 = new StringBuilder();
                            v12_5.append("---------obj ooo 首页No while=");
                            v12_5.append(v9_2);
                            v12_5.append(" Yes");
                            v11_1.c(v12_5.toString());
                            break;
                        }
                    }
                }
                String v9_5 = com.yunke.rpa.api.By.a;
                String v5_2 = v9_5.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme.lite").m("TextView").P(500);
                Thread.sleep(3000);
                if (v5_2 == null) {
                    com.yunke.util.LogUtils.a.c("--------- obj  没有找到我 关闭界面");
                    com.yunke.util.j.c("wxz", "--------- obj  没有找到我 关闭界面");
                    com.yunke.helper.utils.r.a("执行失败，请重新执行");
                    String v3_11 = com.yunke.util.GsonUtils.a;
                    com.yunke.rpa.uni.UiObject v4_86 = v3_11.d(v6_2);
                    String v5_74 = new StringBuilder();
                    v5_74.append("--------- obj---tiktok 保存数据 唤起服务=");
                    v5_74.append(v4_86);
                    com.yunke.util.LogUtils.a.c(v5_74.toString());
                    int v1_21 = v3_11.d(v6_2);
                    String v3_13 = new StringBuilder();
                    v3_13.append("---tiktok 保存数据 唤起服务=");
                    v3_13.append(v1_21);
                    com.yunke.util.j.c("wxz", v3_13.toString());
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p25, "1")) {
                        int v2_4 = new android.content.Intent(this, com.yunke.helper.service.PushTiktokContactService);
                        v2_4.putExtra("tiktok", v6_2);
                        com.yunke.helper.UiApp.mContext.startService(v2_4);
                    }
                    com.yunke.helper.task.TaskId.get().mCurrentId = -1;
                    int v1_27 = this.f;
                    if (v1_27 != 0) {
                        v1_27.interrupt();
                    }
                } else {
                    if (v5_2.u0() != null) {
                        String v14_1 = v5_2.u0();
                        if (v14_1 != null) {
                            v14_1.s();
                        }
                    }
                    String v14_3;
                    String v14_2 = v5_2.u0();
                    Boolean v15 = 0;
                    if (v14_2 == null) {
                        v14_3 = 0;
                    } else {
                        v14_3 = Boolean.valueOf(v14_2.s());
                    }
                    String v5_4;
                    com.yunke.util.LogUtils v8_0 = com.yunke.util.LogUtils.a;
                    int v12_9 = 1;
                    if (v5_2.u0() != null) {
                        v5_4 = 0;
                    } else {
                        v5_4 = 1;
                    }
                    com.yunke.rpa.uni.UiObject v4_10;
                    long v13_3 = new StringBuilder();
                    v13_3.append("--------- obj  xxx mine parent click ");
                    v13_3.append(v5_4);
                    v13_3.append(" ");
                    v8_0.c(v13_3.toString());
                    com.yunke.rpa.uni.UiObject v4_4 = new StringBuilder();
                    v4_4.append("--------- obj  xxx mine parent click=");
                    v4_4.append(v14_3);
                    com.yunke.util.j.c("wxz", v4_4.toString());
                    com.yunke.rpa.uni.UiObject v4_8 = v9_5.R0("获赞").P(50);
                    if (v4_8 == null) {
                        v4_10 = 0;
                    } else {
                        com.yunke.rpa.uni.UiObject v4_9 = v4_8.u0();
                        if (v4_9 == null) {
                        } else {
                            v4_10 = Boolean.valueOf(v4_9.s());
                        }
                    }
                    com.yunke.rpa.uni.UiObject v4_16;
                    String v5_7 = new StringBuilder();
                    v5_7.append("--------- obj  xxx mine parent click= 获赞=");
                    v5_7.append(v4_10);
                    com.yunke.util.j.c("wxz", v5_7.toString());
                    com.yunke.rpa.uni.UiObject v4_15 = v9_5.U0(".*(?:共获得)((d*)|(d*.?d[w])).*(?:个赞)").P(100);
                    if (v4_15 == null) {
                        v4_16 = 0;
                    } else {
                        v4_16 = v4_15.Q0();
                    }
                    if ((v4_16 == null) || (!kotlin.text.StringsKt.contains$default(v4_16, "\"", 0, 2, 0))) {
                        String v5_10 = v4_16;
                    } else {
                        com.yunke.rpa.uni.UiObject v4_18;
                        int v16 = v4_16;
                        com.yunke.rpa.uni.UiObject v4_17 = kotlin.text.StringsKt.split$default(v16, new String[] {"\""}), 0, 0, 6, 0);
                        v5_10 = v16;
                        if (v4_17.size() <= 1) {
                            v4_18 = " ";
                        } else {
                            v4_18 = ((String) v4_17.get(1));
                        }
                        v6_2.setTikTokName(v4_18);
                    }
                    com.yunke.rpa.uni.UiObject v4_23;
                    com.yunke.rpa.uni.UiObject v4_22 = v9_5.R0("确认").P(50);
                    if (v4_22 == null) {
                        v4_23 = 0;
                    } else {
                        v4_23 = Boolean.valueOf(v4_22.s());
                    }
                    long v13_11 = new StringBuilder();
                    v13_11.append("--------- obj  xxx mine parent click= 获赞 -----抖音昵称=");
                    v13_11.append(v5_10);
                    v13_11.append(" 确认 ");
                    v13_11.append(v4_23);
                    com.yunke.util.j.c("wxz", v13_11.toString());
                    com.yunke.rpa.uni.UiObject v4_27 = new StringBuilder();
                    v4_27.append("------抖音昵称=");
                    v4_27.append(v5_10);
                    v8_0.c(v4_27.toString());
                    String v5_13 = v9_5.V0("抖音号：").m("TextView").P(1000);
                    if ((v5_13 == null) || (android.text.TextUtils.isEmpty(v5_13.Q0()))) {
                        v8_0.c("--------- obj  xxx mine userTiktokId ==null ");
                    } else {
                        String v14_9 = v5_13.Q0();
                        StringBuilder v10_4 = new StringBuilder();
                        v10_4.append("--------- obj  xxx mine userTiktokId ");
                        v10_4.append(v14_9);
                        v10_4.append(" ");
                        v8_0.c(v10_4.toString());
                        v6_2.setTikTokId(((String) kotlin.text.StringsKt.split$default(v5_13.Q0(), new String[] {"抖音号："}), 0, 0, 6, 0).get(1)));
                    }
                    com.yunke.rpa.uni.UiObject v4_34;
                    if (v5_13 == null) {
                        v4_34 = 0;
                    } else {
                        v4_34 = v5_13.Q0();
                    }
                    String v5_17;
                    String v5_15 = new StringBuilder();
                    v5_15.append("--------- obj  xxx mine userTiktokId ");
                    v5_15.append(v4_34);
                    v5_15.append(" ");
                    com.yunke.util.j.c("wxz", v5_15.toString());
                    com.yunke.rpa.uni.UiObject v4_38 = v9_5.q("TextView").n0("添加朋友").P(1000);
                    if (v4_38 == null) {
                        v5_17 = 0;
                    } else {
                        v5_17 = 1;
                    }
                    String v5_19;
                    StringBuilder v10_7 = new StringBuilder();
                    v10_7.append("--------- obj  xxx");
                    v10_7.append(v5_17);
                    v10_7.append(" ");
                    v8_0.c(v10_7.toString());
                    if (v4_38 != null) {
                        v5_19 = 0;
                    } else {
                        v5_19 = 1;
                    }
                    String v5_21;
                    StringBuilder v10_9 = new StringBuilder();
                    v10_9.append("--------- obj  xxx mine 添加朋友 ");
                    v10_9.append(v5_19);
                    v10_9.append(" ");
                    com.yunke.util.j.c("wxz", v10_9.toString());
                    if (v4_38 == null) {
                        v5_21 = 0;
                    } else {
                        v5_21 = v4_38.u0();
                    }
                    String v5_23;
                    if (v5_21 == null) {
                        v5_23 = 0;
                    } else {
                        String v5_22 = v4_38.u0();
                        if (v5_22 == null) {
                        } else {
                            v5_23 = v5_22.r();
                        }
                    }
                    if (v4_38 != null) {
                        com.yunke.rpa.uni.UiObject v4_40 = v4_38.u0();
                        if (v4_40 != null) {
                            v15 = Boolean.valueOf(v4_40.s());
                        }
                    }
                    StringBuilder v10_11;
                    com.yunke.rpa.uni.UiObject v4_43 = new StringBuilder();
                    v4_43.append("--------- obj xxx parent ");
                    v4_43.append(v5_23);
                    v4_43.append(" click=");
                    v4_43.append(v15);
                    v8_0.c(v4_43.toString());
                    Thread.sleep(1500);
                    com.yunke.rpa.uni.UiObject v4_48 = v9_5.q("TextView").n0("查看通讯录朋友").P(1000);
                    if (v4_48 == null) {
                        v10_11 = 0;
                    } else {
                        v10_11 = 1;
                    }
                    StringBuilder v10_13;
                    long v13_20 = new StringBuilder();
                    v13_20.append("---------查看通讯录 obj  ooo");
                    v13_20.append(v10_11);
                    v13_20.append(" ");
                    v8_0.c(v13_20.toString());
                    if (v4_48 == null) {
                        v10_13 = 0;
                    } else {
                        v10_13 = 1;
                    }
                    long v13_22 = new StringBuilder();
                    v13_22.append("---------查看通讯录 obj  ooo");
                    v13_22.append(v10_13);
                    v13_22.append(" ");
                    com.yunke.util.j.c("wxz", v13_22.toString());
                    if (v4_48 == null) {
                        v8_0.c("---------查看通讯录 obj  ooo 空了 ");
                        com.yunke.util.j.c("wxz", "---------查看通讯录 obj  ooo 空了 ");
                        v4_48 = v9_5.q("TextView").n0("查看通讯录朋友").P(50);
                        if (v4_48 == null) {
                            v8_0.c("---------查看通讯录 obj  ooo 又空了 ");
                            v4_48 = v9_5.q("Button").v("通讯录").P(50);
                            com.yunke.util.j.c("wxz", "---------查看通讯录 obj  ooo 又又空了 ");
                            if (v4_48 == null) {
                                return;
                            }
                        }
                    }
                    String v5_28 = v4_48.r();
                    StringBuilder v10_16 = new StringBuilder();
                    v10_16.append("---------查看通讯录 obj ooo parent ");
                    v10_16.append(v5_28);
                    v10_16.append(" ");
                    v8_0.c(v10_16.toString());
                    String v5_31 = v4_48.r();
                    StringBuilder v10_18 = new StringBuilder();
                    v10_18.append("---------查看通讯录 obj ooo parent ");
                    v10_18.append(v5_31);
                    v10_18.append(" ");
                    com.yunke.util.j.c("wxz", v10_18.toString());
                    if (!v4_48.s()) {
                        com.yunke.rpa.uni.UiObject v4_56 = v4_48.u0();
                        if (v4_56 != null) {
                            v4_56.s();
                        }
                    }
                    if (v9_5.q("TextView").n0("列表为空").P(1000) == null) {
                        com.yunke.rpa.uni.UiObject v4_61 = new StringBuilder();
                        v4_61.append("--------- obj  ooo");
                        v4_61.append(1);
                        v4_61.append(" ");
                        com.yunke.util.j.c("wxz", v4_61.toString());
                        com.yunke.rpa.uni.UiObject v4_64 = new StringBuilder();
                        v4_64.append("--------- obj  ooo");
                        v4_64.append(1);
                        v4_64.append(" ");
                        v8_0.c(v4_64.toString());
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p25, "1")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p25, "2")) {
                            } else {
                                com.yunke.rpa.uni.UiObject v4_72 = this.X(((String) v1_5.getFirst()));
                                String v5_38 = com.yunke.util.GsonUtils.a.d(v4_72);
                                com.yunke.util.LogUtils v8_5 = new StringBuilder();
                                v8_5.append("---------tiktok 私信 obj  ooo tiktokInfo=");
                                v8_5.append(v5_38);
                                v8_5.append(" ");
                                com.yunke.util.j.c("wxz", v8_5.toString());
                                if (((Boolean) v4_72.getFirst()).booleanValue()) {
                                } else {
                                    String v5_40;
                                    com.yunke.rpa.uni.UiObject v4_78 = v9_5.q("androidx.recyclerview.widget.RecyclerView").P(3000);
                                    if (v4_78 == null) {
                                        v5_40 = 0;
                                    } else {
                                        v5_40 = 1;
                                    }
                                    com.yunke.util.LogUtils v8_8 = new StringBuilder();
                                    v8_8.append("---------tiktok 私信obj  ooo tiktokInfo rv=");
                                    v8_8.append(v5_40);
                                    v8_8.append(" ");
                                    com.yunke.util.j.c("wxz", v8_8.toString());
                                    if (v4_78 == null) {
                                    } else {
                                        v4_78.C0();
                                        while (v12_9 != 0) {
                                            String v5_44 = this.X(((String) v1_5.getFirst()));
                                            com.yunke.util.LogUtils v8_10 = new StringBuilder();
                                            v8_10.append("---------tiktok 私信 obj  ooo tiktokInfo111 rv=");
                                            v8_10.append(v5_44);
                                            v8_10.append(" ");
                                            com.yunke.util.j.c("wxz", v8_10.toString());
                                            if (!((Boolean) v5_44.getFirst()).booleanValue()) {
                                                if (com.yunke.rpa.api.By.a.q("TextView").n0("仅展示已授权用户，你可以在隐私设置中更改授权。").P(1000) == null) {
                                                    v4_78.C0();
                                                    com.yunke.util.j.c("wxz", "---------tiktok 私信 obj   还没到底  没找到");
                                                    com.yunke.util.LogUtils.a.c("---------tiktok 私信 obj   还没到底  没找到");
                                                } else {
                                                    com.yunke.util.LogUtils.a.c("---------tiktok 私信 obj   到底了 ");
                                                    com.yunke.util.j.c("wxz", "---------tiktok 私信obj   到底了 ");
                                                    com.yunke.helper.utils.r.a("未找到联系人");
                                                }
                                            }
                                            v12_9 = 0;
                                        }
                                    }
                                }
                            }
                        } else {
                            com.yunke.rpa.uni.UiObject v4_81 = this.R(((String) v1_5.getFirst()));
                            String v5_58 = com.yunke.util.GsonUtils.a.d(v4_81);
                            com.yunke.util.LogUtils v8_16 = new StringBuilder();
                            v8_16.append("--------- obj  ooo tiktokInfo=");
                            v8_16.append(v5_58);
                            v8_16.append(" ");
                            com.yunke.util.j.c("wxz", v8_16.toString());
                            if (v4_81 == null) {
                                String v5_60;
                                v9_5.P0(2000);
                                com.yunke.rpa.uni.UiObject v4_85 = v9_5.q("androidx.recyclerview.widget.RecyclerView").P(3000);
                                if (v4_85 == null) {
                                    v5_60 = 0;
                                } else {
                                    v5_60 = 1;
                                }
                                com.yunke.util.LogUtils v8_19 = new StringBuilder();
                                v8_19.append("--------- obj  ooo tiktokInfo rv=");
                                v8_19.append(v5_60);
                                v8_19.append(" ");
                                com.yunke.util.j.c("wxz", v8_19.toString());
                                if (v4_85 == null) {
                                } else {
                                    v4_85.C0();
                                    String v5_62 = 1;
                                    while (v5_62 != null) {
                                        String v9_17;
                                        com.yunke.util.LogUtils v8_22 = this.R(((String) v1_5.getFirst()));
                                        if (v8_22 == null) {
                                            v9_17 = 0;
                                        } else {
                                            v9_17 = 1;
                                        }
                                        StringBuilder v10_22 = new StringBuilder();
                                        v10_22.append("--------- obj  ooo tiktokInfo111 rv=");
                                        v10_22.append(v9_17);
                                        v10_22.append(" ");
                                        com.yunke.util.j.c("wxz", v10_22.toString());
                                        if (v8_22 == null) {
                                            if (com.yunke.rpa.api.By.a.q("TextView").n0("仅展示已授权用户，你可以在隐私设置中更改授权。").P(1000) == null) {
                                                v4_85.C0();
                                                com.yunke.util.j.c("wxz", "--------- obj   还没到底  没找到");
                                                com.yunke.util.LogUtils.a.c("--------- obj   还没到底  没找到");
                                            } else {
                                                com.yunke.util.LogUtils.a.c("--------- obj   到底了 ");
                                                com.yunke.util.j.c("wxz", "--------- obj   到底了 ");
                                                com.yunke.helper.utils.r.a("未找到好友");
                                            }
                                        } else {
                                            v6_2.setCustomerTikTokId(((String) v8_22.getFirst()));
                                            v6_2.setCustomerTikTokName(((String) v8_22.getSecond()));
                                            v6_2.setStatus(((Number) v8_22.getThird()).intValue());
                                        }
                                        v5_62 = 0;
                                    }
                                }
                            } else {
                                v6_2.setCustomerTikTokId(((String) v4_81.getFirst()));
                                v6_2.setCustomerTikTokName(((String) v4_81.getSecond()));
                                v6_2.setStatus(((Number) v4_81.getThird()).intValue());
                            }
                        }
                    } else {
                        com.yunke.util.j.c("wxz", "--------- obj 列表数据为空");
                        v8_0.c("--------- obj 列表数据为空");
                    }
                }
                return;
            }
        }
    }

    public final boolean K(java.util.ArrayList p4)
    {
        int v0 = 1;
        if (p4 != null) {
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                if (!new java.io.File(((String) v4_1.next())).exists()) {
                    v0 = 0;
                }
            }
        }
        return v0;
    }

    public final boolean P(String p12, int p13)
    {
        byte[] v2_1;
        java.io.FileInputStream v0_1 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), com.yunke.common.b.b());
        byte[] v2_8 = this.getExternalCacheDir();
        int v3_0 = 0;
        if (v2_8 == null) {
            v2_1 = 0;
        } else {
            v2_1 = v2_8.getPath();
        }
        int v4_1 = java.io.File.separator;
        int v5_1 = new StringBuilder();
        v5_1.append(v2_1);
        v5_1.append(v4_1);
        v5_1.append("material");
        java.io.FileOutputStream v1_1 = new java.io.File(v5_1.toString(), "thumbnails");
        if (p13 != 0) {
            if (!v1_1.exists()) {
                v1_1.mkdirs();
            }
        } else {
            if (!v0_1.exists()) {
                v0_1.mkdirs();
            }
        }
        int v12_3;
        int v5_3;
        if (p13 != 0) {
            v5_3 = p12;
            int v12_2 = v1_1.getPath();
            if (p12 != 0) {
                v3_0 = p12.substring(kotlin.text.StringsKt.lastIndexOf$default(p12, "/", 0, 0, 6, 0));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "this as java.lang.String).substring(startIndex)");
            }
            int v13_3 = new StringBuilder();
            v13_3.append(v12_2);
            v13_3.append(v4_1);
            v13_3.append(v3_0);
            v12_3 = v13_3.toString();
        } else {
            int v13_4 = v0_1.getPath();
            java.io.FileInputStream v0_2 = System.currentTimeMillis();
            if (p12 == 0) {
                v5_3 = p12;
            } else {
                v5_3 = p12;
                v3_0 = p12.substring(kotlin.text.StringsKt.lastIndexOf$default(p12, ".", 0, 0, 6, 0));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "this as java.lang.String).substring(startIndex)");
            }
            int v12_6 = new StringBuilder();
            v12_6.append(v13_4);
            v12_6.append(v4_1);
            v12_6.append(v0_2);
            v12_6.append(v3_0);
            v12_3 = v12_6.toString();
        }
        try {
            java.io.FileInputStream v0_4 = new java.io.File(v5_3);
        } catch (Exception) {
            return 0;
        }
        if (v0_4.exists()) {
            if (v0_4.isFile()) {
                if (v0_4.canRead()) {
                    java.io.FileInputStream v0_7 = new java.io.FileInputStream(v5_3);
                    java.io.FileOutputStream v1_7 = new java.io.FileOutputStream(v12_3);
                    byte[] v2_0 = new byte[1024];
                    while(true) {
                        int v3_1 = v0_7.read(v2_0);
                        if (-1 == v3_1) {
                            break;
                        }
                        v1_7.write(v2_0, 0, v3_1);
                    }
                    v0_7.close();
                    v1_7.flush();
                    v1_7.close();
                    com.yunke.common.utils.m.D(this, v12_3);
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final com.tencent.mm.opensdk.openapi.IWXAPI S()
    {
        return this.e;
    }

    public final String T()
    {
        return this.a;
    }

    public final String U()
    {
        try {
            String v0_3 = this.getPackageManager().getPackageInfo("com.ss.android.ugc.aweme.lite", 0).versionName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "packageManager.getPackag…eme.lite\", 0).versionName");
            return v0_3;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return "";
        }
    }

    public final String V()
    {
        return this.d;
    }

    public final java.util.LinkedList W(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "images");
        java.util.LinkedList v0_2 = new java.util.LinkedList();
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            v0_2.add(new java.io.File(((String) v4_1.next())));
        }
        return v0_2;
    }

    public final void Y(com.tencent.mm.opensdk.openapi.IWXAPI p1)
    {
        this.e = p1;
        return;
    }

    public final void Z(String p1)
    {
        this.d = p1;
        return;
    }

    protected void onCreate(android.os.Bundle p4)
    {
        super.onCreate(p4);
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            if (!com.yunke.common.utils.YunkePhoneUtils.a.c(this)) {
                android.widget.Toast v4_1 = com.blankj.utilcode.util.h.l();
                int v0_0 = com.blankj.utilcode.util.h.l();
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("请先打开");
                v1_1.append(v4_1);
                v1_1.append("辅助服务,并打开");
                v1_1.append(v0_0);
                v1_1.append("首页手动执行");
                android.widget.Toast.makeText(this, v1_1.toString(), 0).show();
                com.yunke.helper.accessibility.n.I0(this);
            }
            return;
        } else {
            this.M();
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        this.f = 0;
        return;
    }
}
