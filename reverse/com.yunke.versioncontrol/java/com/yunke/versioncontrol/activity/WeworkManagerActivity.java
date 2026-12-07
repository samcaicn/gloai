package com.yunke.versioncontrol.activity;
public class WeworkManagerActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.View$OnClickListener {
    private static final int CODE_Backup_BTN_CountDown_1 = 21;
    private static final int CODE_ENABLE_BTN_backup_1 = 20;
    private static final int CODE_ENABLE_upload_1 = 23;
    private static final int CODE_Upload_BTN_CountDown_1 = 24;
    private static final int CODE_check_api_over = 7;
    private static final int CODE_check_gzt_over = 6;
    private static final int CODE_check_net_over = 2;
    private static final int CODE_check_qyfw_over = 4;
    private static final int CODE_check_wework_over = 3;
    private static final int CODE_check_wework_service_over = 5;
    private static final int CODE_his_queryStatus_1 = 11;
    private static final int CODE_queryStatus_1 = 1;
    private static final String TAG = "WeworkManagerActivity";
    private android.widget.TextView backup_btn_1;
    private android.widget.TextView check_env_btn;
    private java.util.List dataItems;
    private android.widget.TextView gzt_tv;
    private android.widget.ListView his_list_view;
    private android.widget.TextView interval_tv;
    private android.view.View layout_id_empty;
    private com.yunke.versioncontrol.adapter.HisListAdapter listViewAdpater;
    private android.os.Handler mHandler;
    private android.widget.TextView net_status_tv;
    private android.widget.TextView next_exec_time_tv;
    private android.widget.TextView query_his_status_btn_1;
    private android.widget.TextView query_msg_btn_1;
    private android.widget.TextView qyfw_tv;
    android.widget.TableLayout tableLayout;
    private android.widget.TextView up_api_tv;
    private android.widget.TextView wework_env_tv;
    private android.widget.TextView wework_service_tv;

    public WeworkManagerActivity()
    {
        this.mHandler = new com.yunke.versioncontrol.activity.WeworkManagerActivity$1(this);
        return;
    }

    public static synthetic android.widget.TextView access$000(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.next_exec_time_tv;
    }

    public static synthetic android.widget.TextView access$100(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.interval_tv;
    }

    public static synthetic android.widget.TextView access$1000(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.wework_service_tv;
    }

    public static synthetic android.widget.TextView access$1100(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.gzt_tv;
    }

    public static synthetic android.widget.TextView access$1200(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.up_api_tv;
    }

    public static synthetic android.os.Handler access$1300(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.mHandler;
    }

    public static synthetic android.widget.TextView access$1400(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.backup_btn_1;
    }

    public static synthetic void access$1500(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        p0.queryUploadStatus();
        return;
    }

    public static synthetic void access$1600(com.yunke.versioncontrol.activity.WeworkManagerActivity p0, android.content.Context p1)
    {
        p0.checkEnv(p1);
        return;
    }

    public static synthetic String access$1700()
    {
        return com.yunke.versioncontrol.activity.WeworkManagerActivity.TAG;
    }

    public static synthetic String access$1800(String p0)
    {
        return com.yunke.versioncontrol.activity.WeworkManagerActivity.getParentUrl(p0);
    }

    public static synthetic void access$1900(com.yunke.versioncontrol.activity.WeworkManagerActivity p0, int p1, int p2, android.os.Bundle p3)
    {
        p0.sendMsg(p1, p2, p3);
        return;
    }

    public static synthetic java.util.List access$200(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.dataItems;
    }

    public static synthetic android.view.View access$300(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.layout_id_empty;
    }

    public static synthetic android.widget.ListView access$400(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.his_list_view;
    }

    public static synthetic com.yunke.versioncontrol.adapter.HisListAdapter access$500(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.listViewAdpater;
    }

    public static synthetic android.widget.TextView access$600(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.net_status_tv;
    }

    public static synthetic void access$700(com.yunke.versioncontrol.activity.WeworkManagerActivity p0, String p1, android.widget.TextView p2)
    {
        p0.setColor(p1, p2);
        return;
    }

    public static synthetic android.widget.TextView access$800(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.wework_env_tv;
    }

    public static synthetic android.widget.TextView access$900(com.yunke.versioncontrol.activity.WeworkManagerActivity p0)
    {
        return p0.qyfw_tv;
    }

    private void checkApi(android.content.Context p4)
    {
        String v4_0 = com.yunke.versioncontrol.utils.PhoneUtil.getIMEI();
        if (!android.text.TextUtils.isEmpty(v4_0)) {
            com.yunke.versioncontrol.net.OkHttpHelper.getByOkhttpUtils(org.bouncycastle.asn1.cmc.a.d("https://ykphone.yunkecn.com/yunkeCellPhone/initial/getRequestDomain", B2.a.n("?imei=", v4_0, "&platform=3&package=com.yunke.versioncontrol")), new com.yunke.versioncontrol.activity.WeworkManagerActivity$5(this, "qqweb/qywx/checkFiles", "yunkeCellPhone/qywx/checkFiles"));
            return;
        } else {
            return;
        }
    }

    private void checkEnv(android.content.Context p11)
    {
        int v1_0;
        android.os.Bundle v0_1 = new android.os.Bundle();
        if (!com.yunke.versioncontrol.utils.PhoneUtil.isNetworkAvailable(p11)) {
            v1_0 = this.getString(2131755325);
        } else {
            v1_0 = this.getString(2131755327);
        }
        v0_1.putString("networkAvailable", v1_0);
        this.sendMsg(2, 1000, v0_1);
        boolean v3_9 = com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(p11, "com.tencent.wework");
        int v1_12 = com.yunke.versioncontrol.utils.PhoneUtil.checkStoragePermission(p11, "com.tencent.wework");
        String v4_2 = this.getString(2131755327);
        if (v3_9) {
            if (v1_12 == 0) {
                v4_2 = this.getString(2131755351);
            }
        } else {
            v4_2 = this.getString(2131755346);
        }
        v0_1.putString("wework_env", v4_2);
        this.sendMsg(3, 2000, v0_1);
        int v1_18 = this.getString(2131755327);
        if ((!com.yunke.versioncontrol.utils.PhoneUtil.isVivo()) && (!com.yunke.versioncontrol.utils.PhoneUtil.isOppo())) {
            if (com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(p11, "com.yunke.enterprisep.miui") < 890) {
                v1_18 = this.getString(2131755342);
            }
        } else {
            if (com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(p11, "com.yunke.enterprisep.service") < 2025) {
                v1_18 = this.getString(2131755341);
            }
        }
        v0_1.putString("qyfwEnv", v1_18);
        this.sendMsg(4, 3000, v0_1);
        int v1_23 = this.getString(2131755327);
        boolean v3_17 = com.yunke.versioncontrol.utils.ConfigHelper.weworkUploadSwitch(p11);
        boolean vtmp17 = com.yunke.versioncontrol.utils.PhoneUtil.isIgnoringBatteryOptimizations(p11, "com.android.wework");
        if (v3_17) {
            if (!vtmp17) {
                v1_23 = this.getString(2131755056);
            }
        } else {
            v1_23 = this.getString(2131755347);
        }
        boolean v3_0;
        v0_1.putString("weworkServiceEnv", v1_23);
        this.sendMsg(5, 4000, v0_1);
        if ((!android.os.Build.MANUFACTURER.equalsIgnoreCase("xiaomi")) || (com.yunke.versioncontrol.utils.PhoneUtil.isRoot())) {
            v3_0 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep.service");
        } else {
            v3_0 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep.miui");
        }
        boolean v3_4;
        int v1_4;
        if (v3_0 < 2100) {
            v1_4 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttr(com.yunke.versioncontrol.utils.UIUtils.getContext(), "TOKEN");
            v3_4 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttr(com.yunke.versioncontrol.utils.UIUtils.getContext(), "ID");
        } else {
            v1_4 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttrByQYFW(com.yunke.versioncontrol.utils.UIUtils.getContext(), "token");
            v3_4 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttrByQYFW(com.yunke.versioncontrol.utils.UIUtils.getContext(), "userId");
        }
        int v2_0 = this.getString(2131755327);
        if ((android.text.TextUtils.isEmpty(v3_4)) || (android.text.TextUtils.isEmpty(v1_4))) {
            v2_0 = this.getString(2131755352);
        }
        v0_1.putString("gztEnv", v2_0);
        this.sendMsg(6, 5000, v0_1);
        this.checkApi(p11);
        return;
    }

    private void cleanTextView()
    {
        return;
    }

    private static declared_synchronized String getParentUrl(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (p3.lastIndexOf("yunkeCellPhone") >= 0) {
                return p3.substring(0, p3.lastIndexOf("yunkeCellPhone"));
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private void queryUploadStatus()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.activity.WeworkManagerActivity$4(this));
        return;
    }

    private void sendMsg(int p2, int p3, android.os.Bundle p4)
    {
        android.os.Message v0 = android.os.Message.obtain();
        v0.setData(p4);
        v0.what = p2;
        this.mHandler.sendMessageDelayed(v0, ((long) p3));
        return;
    }

    private void setColor(String p3, android.widget.TextView p4)
    {
        int v0_2 = this.getString(2131755327);
        if ((!android.text.TextUtils.isEmpty(p3)) && (p3.contains(v0_2))) {
            p4.setBackgroundResource(2131034164);
        } else {
            p4.setBackgroundResource(2131034165);
        }
        p4.setText(p3);
        return;
    }

    public void onClick(android.view.View p6)
    {
        String v0_1 = android.net.Uri.parse("content://com.android.wework.database.global.GlobalContentProvider/");
        StringBuilder v1_1 = new android.os.Bundle();
        v1_1.putBoolean("slave", 0);
        switch (p6.getId()) {
            case 2131230808:
                try {
                    this.getContentResolver().call(v0_1, "forceBackup", 0, v1_1);
                    this.backup_btn_1.setEnabled(0);
                    this.backup_btn_1.setTag(Integer.valueOf(11));
                    String v6_6 = android.os.Message.obtain();
                    v6_6.what = 20;
                    this.mHandler.sendMessage(v6_6);
                    return;
                } catch (String v6_7) {
                    StringBuilder v1_3 = new StringBuilder("backup_btn_1:");
                    v1_3.append(v6_7);
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.activity.WeworkManagerActivity.TAG, v1_3.toString());
                }
            case 2131230853:
                com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.activity.WeworkManagerActivity$2(this));
                return;
            case 2131231137:
                com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.activity.WeworkManagerActivity$3(this, v0_1, v1_1));
                return;
            case 2131231138:
                this.queryUploadStatus();
                return;
            default:
        }
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        this.setTheme(2131821073);
        this.setContentView(2131427363);
        this.tableLayout = ((android.widget.TableLayout) this.findViewById(2131231231));
        this.net_status_tv = ((android.widget.TextView) this.findViewById(2131231081));
        this.wework_env_tv = ((android.widget.TextView) this.findViewById(2131231366));
        this.qyfw_tv = ((android.widget.TextView) this.findViewById(2131231139));
        this.wework_service_tv = ((android.widget.TextView) this.findViewById(2131231367));
        this.gzt_tv = ((android.widget.TextView) this.findViewById(2131230973));
        this.up_api_tv = ((android.widget.TextView) this.findViewById(2131231348));
        android.view.View v3_23 = ((android.widget.TextView) this.findViewById(2131230853));
        this.check_env_btn = v3_23;
        v3_23.setOnClickListener(this);
        this.interval_tv = ((android.widget.TextView) this.findViewById(2131230995));
        this.next_exec_time_tv = ((android.widget.TextView) this.findViewById(2131231085));
        this.query_msg_btn_1 = ((android.widget.TextView) this.findViewById(2131231138));
        this.backup_btn_1 = ((android.widget.TextView) this.findViewById(2131230808));
        this.query_msg_btn_1.setOnClickListener(this);
        this.backup_btn_1.setOnClickListener(this);
        android.view.View v3_42 = ((android.widget.TextView) this.findViewById(2131231137));
        this.query_his_status_btn_1 = v3_42;
        v3_42.setOnClickListener(this);
        this.dataItems = new java.util.ArrayList();
        this.his_list_view = ((android.widget.ListView) this.findViewById(2131230976));
        android.view.View v3_50 = new com.yunke.versioncontrol.adapter.HisListAdapter(this.getApplicationContext(), this.dataItems);
        this.listViewAdpater = v3_50;
        this.his_list_view.setAdapter(v3_50);
        this.layout_id_empty = this.findViewById(2131231020);
        return;
    }

    public void onResume()
    {
        super.onResume();
        f.a v0 = this.getSupportActionBar();
        if (v0 != null) {
            v0.n(this.getString(2131755350));
        }
        return;
    }
}
