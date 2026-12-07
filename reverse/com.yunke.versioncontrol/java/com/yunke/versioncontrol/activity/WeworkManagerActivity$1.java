package com.yunke.versioncontrol.activity;
 class WeworkManagerActivity$1 extends android.os.Handler {
    final synthetic com.yunke.versioncontrol.activity.WeworkManagerActivity this$0;

    public WeworkManagerActivity$1(com.yunke.versioncontrol.activity.WeworkManagerActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void handleMessage(android.os.Message p10)
    {
        java.util.List v0_0 = p10.getData();
        if (v0_0 != null) {
            int v10_37 = p10.what;
            if (v10_37 == 11) {
                if (com.yunke.versioncontrol.activity.WeworkManagerActivity.access$200(this.this$0) != null) {
                    com.yunke.versioncontrol.activity.WeworkManagerActivity.access$200(this.this$0).clear();
                }
                v0_0.setClassLoader(U0.a.getClassLoader());
                int v10_19 = ((byte[][]) v0_0.getSerializable("hisInfoList_Main"));
                java.util.List v0_18 = ((byte[][]) v0_0.getSerializable("hisInfoList_Slave"));
                android.widget.TextView v1_8 = new java.util.ArrayList();
                int v3_1 = 0;
                if ((v10_19 != 0) && (v10_19.length > 0)) {
                    boolean v4_5 = 0;
                    while (v4_5 < v10_19.length) {
                        String v5_14 = v10_19[v4_5];
                        if ((v5_14 != null) && (v5_14.length != 0)) {
                            String v5_16 = android.os.Parcel.obtain();
                            int v6_8 = v10_19[v4_5];
                            v5_16.unmarshall(v6_8, 0, v6_8.length);
                            v5_16.setDataPosition(0);
                            int v6_11 = ((U0.a) U0.a.CREATOR.createFromParcel(v5_16));
                            v5_16.recycle();
                            if ((v6_11 != 0) && (!android.text.TextUtils.isEmpty(v6_11.b))) {
                                v1_8.add(v6_11);
                            }
                        }
                        v4_5++;
                    }
                }
                if ((v0_18 != null) && (v0_18.length > 0)) {
                    int v10_8 = 0;
                    while (v10_8 < v0_18.length) {
                        boolean v4_0 = v0_18[v10_8];
                        if ((v4_0) && (v4_0.length != 0)) {
                            boolean v4_2 = android.os.Parcel.obtain();
                            String v5_10 = v0_18[v10_8];
                            v4_2.unmarshall(v5_10, 0, v5_10.length);
                            v4_2.setDataPosition(0);
                            String v5_13 = ((U0.a) U0.a.CREATOR.createFromParcel(v4_2));
                            v4_2.recycle();
                            if ((v5_13 != null) && (!android.text.TextUtils.isEmpty(v5_13.b))) {
                                v1_8.add(v5_13);
                            }
                        }
                        v10_8++;
                    }
                }
                if (v1_8.size() != 0) {
                    com.yunke.versioncontrol.activity.WeworkManagerActivity.access$300(this.this$0).setVisibility(8);
                    com.yunke.versioncontrol.activity.WeworkManagerActivity.access$400(this.this$0).setVisibility(0);
                    int v10_54 = v1_8.size();
                    while (v3_1 < v10_54) {
                        java.util.List v0_30 = v1_8.get(v3_1);
                        v3_1++;
                        java.util.List v0_31 = ((U0.a) v0_30);
                        boolean v4_9 = new com.yunke.versioncontrol.model.TableDataItem();
                        v4_9.userId = v0_31.b;
                        v4_9.companyCode = v0_31.d;
                        v4_9.start = com.yunke.versioncontrol.utils.TimeUtil.getDateString(v0_31.e);
                        v4_9.end = com.yunke.versioncontrol.utils.TimeUtil.getDateString(v0_31.f);
                        String v5_27 = v0_31.h;
                        v4_9.msgTotal = String.valueOf(v5_27);
                        if (v5_27 <= null) {
                            if (v5_27 != null) {
                                if (v5_27 == -1) {
                                    v4_9.msgTotal = this.this$0.getString(2131755107);
                                    v4_9.progress = "--%";
                                }
                            } else {
                                v4_9.msgTotal = this.this$0.getString(2131755203);
                                v4_9.progress = "--";
                            }
                        } else {
                            String v5_4 = (((float) Math.round(((((float) v0_31.i) / ((float) v5_27)) * 1176256512))) / 1120403456);
                            int v6_6 = new StringBuilder();
                            v6_6.append(v5_4);
                            v6_6.append("%");
                            v4_9.progress = v6_6.toString();
                        }
                        v4_9.failCount = String.valueOf(v0_31.j);
                        long v7_0 = v0_31.g;
                        if (v7_0 != 0) {
                            v4_9.hisNowTime = com.yunke.versioncontrol.utils.TimeUtil.getDateString(v7_0);
                        }
                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$200(this.this$0).add(v4_9);
                    }
                    com.yunke.versioncontrol.activity.WeworkManagerActivity.access$500(this.this$0).notifyDataSetChanged();
                    return;
                } else {
                    com.yunke.versioncontrol.activity.WeworkManagerActivity.access$300(this.this$0).setVisibility(0);
                    com.yunke.versioncontrol.activity.WeworkManagerActivity.access$400(this.this$0).setVisibility(8);
                    return;
                }
            } else {
                if (v10_37 == 20) {
                    int v10_16 = (Integer.parseInt(com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1400(this.this$0).getTag().toString()) + -1);
                    if (v10_16 != 0) {
                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1400(this.this$0).setText(this.this$0.getString(2131755058, new Object[] {Integer.valueOf(v10_16)})));
                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1400(this.this$0).setTag(Integer.valueOf(v10_16));
                        int v10_20 = android.os.Message.obtain();
                        v10_20.what = 20;
                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1300(this.this$0).sendMessageDelayed(v10_20, 1000);
                        return;
                    } else {
                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1400(this.this$0).setText(this.this$0.getString(2131755057));
                        int v10_23 = android.os.Message.obtain();
                        v10_23.what = 21;
                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1300(this.this$0).sendMessage(v10_23);
                        return;
                    }
                } else {
                    if (v10_37 != 21) {
                        if (v10_37 == 23) {
                            int v10_24 = android.os.Message.obtain();
                            v10_24.what = 23;
                            com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1300(this.this$0).sendMessageDelayed(v10_24, 1000);
                            return;
                        } else {
                            if (v10_37 != 24) {
                                switch (v10_37) {
                                    case 1:
                                        int v10_42 = new com.yunke.versioncontrol.model.WeworkStatusModel();
                                        v10_42.interval = v0_0.getInt("interval");
                                        v10_42.uin = v0_0.getString("uin");
                                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$000(this.this$0).setText(com.yunke.versioncontrol.utils.TimeUtil.getDateString(v0_0.getLong("nextExeTime")));
                                        java.util.List v0_28 = com.yunke.versioncontrol.activity.WeworkManagerActivity.access$100(this.this$0);
                                        android.widget.TextView v1_21 = new StringBuilder();
                                        v1_21.append(String.valueOf(v10_42.interval));
                                        v1_21.append(this.this$0.getString(2131755160));
                                        v0_28.setText(v1_21.toString());
                                        return;
                                    case 2:
                                        java.util.List v0_25 = this.this$0;
                                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$700(v0_25, v0_0.getString("networkAvailable"), com.yunke.versioncontrol.activity.WeworkManagerActivity.access$600(v0_25));
                                        return;
                                    case 3:
                                        java.util.List v0_24 = this.this$0;
                                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$700(v0_24, v0_0.getString("wework_env"), com.yunke.versioncontrol.activity.WeworkManagerActivity.access$800(v0_24));
                                        return;
                                    case 4:
                                        java.util.List v0_23 = this.this$0;
                                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$700(v0_23, v0_0.getString("qyfwEnv"), com.yunke.versioncontrol.activity.WeworkManagerActivity.access$900(v0_23));
                                        return;
                                    case 5:
                                        java.util.List v0_22 = this.this$0;
                                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$700(v0_22, v0_0.getString("weworkServiceEnv"), com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1000(v0_22));
                                        return;
                                    case 6:
                                        java.util.List v0_21 = this.this$0;
                                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$700(v0_21, v0_0.getString("gztEnv"), com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1100(v0_21));
                                        return;
                                    case 7:
                                        java.util.List v0_20 = this.this$0;
                                        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$700(v0_20, v0_0.getString("api"), com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1200(v0_20));
                                        return;
                                }
                                return;
                            }
                        }
                    }
                    com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1500(this.this$0);
                    com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1400(this.this$0).setEnabled(1);
                    return;
                }
            }
        }
        return;
    }
}
