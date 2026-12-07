package com.yunke.versioncontrol.activity;
public class AutoUpdateActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.View$OnClickListener {
    private static int STATE_ALL_APP_CHECK = 0;
    private static final String TAG = "AutoUpdateActivity";
    private android.widget.TextView barTitle;
    private android.widget.ImageView imgUpdating;
    private com.yunke.versioncontrol.widget.adapter.YunkeBaseAdapter mAllAppAdapter;
    private final java.util.List mAllAppList;
    private com.yunke.versioncontrol.widget.YunkeListView mAllAppListView;
    private com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback mAllAppStringCallback;
    private com.yunke.versioncontrol.net.protocol.AppProtocol mAppProtocol;
    private androidx.swiperefreshlayout.widget.SwipeRefreshLayout mSwipeRefreshLayout;
    private final Runnable mUpdatingTextRunnable;
    private android.view.View rlUpdating;
    private android.widget.TextView tvAutoUpdate;
    private android.widget.TextView tvAutoUpdateTip;
    private android.widget.TextView tvUpdating;

    public AutoUpdateActivity()
    {
        this.mAllAppList = java.util.Collections.synchronizedList(new java.util.ArrayList());
        this.mUpdatingTextRunnable = new com.yunke.versioncontrol.activity.AutoUpdateActivity$1(this);
        return;
    }

    public static synthetic android.widget.TextView access$000(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        return p0.tvUpdating;
    }

    public static synthetic void access$100(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        p0.refreshData();
        return;
    }

    public static synthetic Runnable access$1000(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        return p0.mUpdatingTextRunnable;
    }

    public static synthetic void access$1100(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        p0.stopRefresh();
        return;
    }

    public static synthetic void access$1200(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        p0.appCheckClickAction();
        return;
    }

    public static synthetic com.yunke.versioncontrol.net.protocol.AppProtocol access$300(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        return p0.mAppProtocol;
    }

    public static synthetic java.util.List access$400(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        return p0.mAllAppList;
    }

    public static synthetic com.yunke.versioncontrol.widget.adapter.YunkeBaseAdapter access$500(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        return p0.mAllAppAdapter;
    }

    public static synthetic android.widget.TextView access$600(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        return p0.tvAutoUpdate;
    }

    public static synthetic android.widget.TextView access$700(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        return p0.tvAutoUpdateTip;
    }

    public static synthetic android.view.View access$800(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        return p0.rlUpdating;
    }

    public static synthetic android.widget.ImageView access$900(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        return p0.imgUpdating;
    }

    private declared_synchronized void appCheckClickAction()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool v0_3 = this.mAllAppList.iterator();
        while (v0_3.hasNext()) {
            if (((com.yunke.versioncontrol.model.DownloadInfo) v0_3.next()).currentState != 2) {
                com.yunke.versioncontrol.activity.AutoUpdateActivity.STATE_ALL_APP_CHECK = 3;
            } else {
                com.yunke.versioncontrol.activity.AutoUpdateActivity.STATE_ALL_APP_CHECK = 2;
                break;
            }
        }
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.activity.a(this, 0));
        return;
    }

    public static synthetic void d(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        p0.lambda$processAppCheckAction$2();
        return;
    }

    public static synthetic void e(com.yunke.versioncontrol.activity.AutoUpdateActivity p0)
    {
        p0.lambda$appCheckClickAction$0();
        return;
    }

    public static synthetic void f(java.util.ArrayList p0, java.util.ArrayList p1)
    {
        com.yunke.versioncontrol.activity.AutoUpdateActivity.lambda$processAppCheckAction$1(p0, p1);
        return;
    }

    private void initData()
    {
        this.mAllAppStringCallback = new com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback(this, 0);
        this.mAllAppListView = ((com.yunke.versioncontrol.widget.YunkeListView) this.findViewById(2131231032));
        com.yunke.versioncontrol.widget.adapter.AppAdapter v0_1 = new com.yunke.versioncontrol.widget.adapter.AppAdapter(this.mAllAppList, this);
        this.mAllAppAdapter = v0_1;
        this.mAllAppListView.setAdapter(v0_1);
        return;
    }

    private void initSwipeRefresh()
    {
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_0 = this.mSwipeRefreshLayout;
        if (v0_0 != null) {
            v0_0.setColorSchemeResources(new int[] {2131034146}));
            this.mSwipeRefreshLayout.setOnRefreshListener(new com.yunke.versioncontrol.activity.AutoUpdateActivity$2(this));
        }
        return;
    }

    private void initViews()
    {
        android.view.View v0_14 = ((android.widget.TextView) this.findViewById(2131230809));
        this.barTitle = v0_14;
        v0_14.setText(2131755053);
        this.imgUpdating = ((android.widget.ImageView) this.findViewById(2131230991));
        this.tvUpdating = ((android.widget.TextView) this.findViewById(2131231341));
        this.rlUpdating = this.findViewById(2131231153);
        this.tvAutoUpdate = ((android.widget.TextView) this.findViewById(2131231339));
        this.tvAutoUpdateTip = ((android.widget.TextView) this.findViewById(2131231340));
        this.mSwipeRefreshLayout = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) this.findViewById(2131231228));
        this.findViewById(2131230989).setOnClickListener(this);
        this.initSwipeRefresh();
        return;
    }

    private synthetic void lambda$appCheckClickAction$0()
    {
        this.processAppCheckAction(com.yunke.versioncontrol.database.DBUtil.query(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO));
        return;
    }

    private static synthetic void lambda$processAppCheckAction$1(java.util.List p2, java.util.List p3)
    {
        java.util.Iterator v2_1 = p2.iterator();
        while (v2_1.hasNext()) {
            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().checkMD5Apk(((com.yunke.versioncontrol.model.DownloadInfo) v2_1.next()));
        }
        java.util.Iterator v2_2 = p3.iterator();
        while (v2_2.hasNext()) {
            com.yunke.versioncontrol.model.DownloadInfo v3_2 = ((com.yunke.versioncontrol.model.DownloadInfo) v2_2.next());
            com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance();
            if (((Runnable) com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap.get(v3_2.pkg)) == null) {
                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().download(v3_2);
            }
        }
        return;
    }

    private synthetic void lambda$processAppCheckAction$2()
    {
        java.util.Iterator v0_1 = this.mAllAppList.iterator();
        while (v0_1.hasNext()) {
            com.yunke.versioncontrol.model.DownloadInfo v1_2 = ((com.yunke.versioncontrol.model.DownloadInfo) v0_1.next());
            if (v1_2.currentState != 3) {
                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().pause(v1_2);
            }
        }
        return;
    }

    private void loadSystemAppData()
    {
        com.yunke.versioncontrol.net.protocol.AppProtocol v0_1 = new com.yunke.versioncontrol.net.protocol.AppProtocol();
        this.mAppProtocol = v0_1;
        v0_1.getData(0, this.mAllAppStringCallback, 0);
        return;
    }

    private void processAppCheckAction(java.util.Map p9)
    {
        String v0_0 = com.yunke.versioncontrol.activity.AutoUpdateActivity.STATE_ALL_APP_CHECK;
        if (v0_0 != null) {
            if (v0_0 == 2) {
                this.runOnUiThread(new com.yunke.versioncontrol.activity.a(this, 1));
                com.yunke.versioncontrol.activity.AutoUpdateActivity.STATE_ALL_APP_CHECK = 3;
                return;
            } else {
                if (v0_0 != 3) {
                    com.yunke.versioncontrol.activity.h v9_6 = new StringBuilder("STATE_ALL_APP_CHECK : ");
                    v9_6.append(com.yunke.versioncontrol.activity.AutoUpdateActivity.STATE_ALL_APP_CHECK);
                    com.elvishew.xlog.XLog$Log.d("AutoUpdateActivity", v9_6.toString());
                    return;
                }
            }
        }
        String v0_2 = new java.util.ArrayList();
        java.util.ArrayList v3_1 = new java.util.ArrayList();
        java.util.Iterator v4_1 = this.mAllAppList.iterator();
        while (v4_1.hasNext()) {
            com.yunke.versioncontrol.model.DownloadInfo v5_2 = ((com.yunke.versioncontrol.model.DownloadInfo) v4_1.next());
            if (p9 != null) {
                int v6_2 = ((com.yunke.versioncontrol.model.DownloadInfo) p9.get(v5_2.pkg));
                if (v6_2 != 0) {
                    v5_2.compareSyncData(v6_2);
                }
            }
            int v6_3 = v5_2.currentState;
            if ((v6_3 == 101) || ((v6_3 == 106) || (v6_3 == 0))) {
                int v6_4 = v5_2.path;
                if ((v6_4 != 0) && ((v5_2.name != null) && ((!android.text.TextUtils.isEmpty(v6_4)) && (!android.text.TextUtils.isEmpty(v5_2.name))))) {
                    com.yunke.versioncontrol.utils.FileUtils.deleteFile(v5_2.path.concat(java.io.File.separator).concat(v5_2.name));
                }
            }
            int v6_11 = v5_2.currentState;
            if ((v6_11 != 2) && (v6_11 != 102)) {
                if (v6_11 != 5) {
                    int v6_12 = com.yunke.versioncontrol.manager.VersionManager.compareVersionToInstalledAk(v5_2);
                    if ((v6_12 != 3) && ((v6_12 != 1) || (v5_2.update == 10))) {
                        v3_1.add(v5_2);
                    }
                } else {
                    v0_2.add(v5_2);
                }
            }
        }
        this.runOnUiThread(new com.yunke.versioncontrol.activity.h(v0_2, v3_1));
        com.yunke.versioncontrol.activity.AutoUpdateActivity.STATE_ALL_APP_CHECK = 2;
        return;
    }

    private void refreshData()
    {
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0 = this.mSwipeRefreshLayout;
        if (v0 != null) {
            v0.setRefreshing(1);
        }
        this.loadData();
        return;
    }

    private void stopRefresh()
    {
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0 = this.mSwipeRefreshLayout;
        if (v0 != null) {
            v0.setRefreshing(0);
        }
        return;
    }

    public void isAllNew()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.activity.AutoUpdateActivity$3(this));
        return;
    }

    public void loadData()
    {
        if (!com.yunke.versioncontrol.utils.PhoneUtil.checkNetwork(this)) {
            this.stopRefresh();
            return;
        } else {
            this.loadSystemAppData();
            return;
        }
    }

    public void onClick(android.view.View p2)
    {
        if (p2.getId() == 2131230989) {
            this.finish();
            return;
        } else {
            return;
        }
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(2131427356);
        this.initViews();
        this.initData();
        this.refreshData();
        return;
    }

    public void onDestroy()
    {
        int v0_0 = this.tvUpdating;
        if (v0_0 != 0) {
            v0_0.removeCallbacks(this.mUpdatingTextRunnable);
        }
        this.mAllAppStringCallback = 0;
        this.mAllAppAdapter = 0;
        super.onDestroy();
        return;
    }
}
