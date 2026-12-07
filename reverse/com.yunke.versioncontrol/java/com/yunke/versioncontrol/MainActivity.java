package com.yunke.versioncontrol;
public class MainActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.View$OnClickListener, com.yunke.versioncontrol.menu.DropMenu$OnMenuItemClickListener {
    private static final String TAG = "MainActivity_VER";
    public android.widget.TextView bar_title;
    private android.view.View img_menu;
    private boolean isLoading;
    private com.yunke.versioncontrol.widget.adapter.YunkeBaseAdapter mAllAppAdapter;
    private final java.util.List mAllAppList;
    private com.yunke.versioncontrol.widget.YunkeListView mAllAppListView;
    private com.yunke.versioncontrol.MainActivity$AllAppStringCallback mAllAppStringCallback;
    private com.yunke.versioncontrol.net.protocol.AppProtocol mAppProtocol;
    private com.yunke.versioncontrol.widget.adapter.YunkeBaseAdapter mCenterAppAdapter;
    private final java.util.List mCenterAppAllList;
    private final java.util.List mCenterAppList;
    private com.yunke.versioncontrol.widget.YunkeListView mCenterAppListView;
    private com.yunke.versioncontrol.MainActivity$CenterAppStringCallback mCenterAppStringCallback;
    private com.yunke.versioncontrol.net.protocol.CenterAppProtocol mCenterProtocol;
    private int mCurrentState;
    private com.yunke.versioncontrol.menu.DropMenu mDropMenu;
    private android.view.View mEmptyView;
    private android.view.View mErrorView;
    private android.view.View mNotBoundEntView;
    private android.view.View mSuccessView;
    private androidx.swiperefreshlayout.widget.SwipeRefreshLayout mSwipeRefreshLayout;
    private android.view.View recommendLayout;
    private android.widget.TextView tvAppCheck;
    private android.widget.TextView tvCoreAppTip;
    private android.widget.TextView tvRecommendAll;

    public MainActivity()
    {
        this.mCurrentState = 0;
        this.mAllAppList = java.util.Collections.synchronizedList(new java.util.ArrayList());
        this.mCenterAppList = java.util.Collections.synchronizedList(new java.util.ArrayList());
        this.mCenterAppAllList = java.util.Collections.synchronizedList(new java.util.ArrayList());
        this.isLoading = 0;
        return;
    }

    public static synthetic void access$000(com.yunke.versioncontrol.MainActivity p0)
    {
        p0.startRefresh();
        return;
    }

    public static synthetic com.yunke.versioncontrol.widget.YunkeListView access$1000(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.mCenterAppListView;
    }

    public static synthetic android.widget.TextView access$1100(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.tvRecommendAll;
    }

    public static synthetic android.view.View access$1200(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.recommendLayout;
    }

    public static synthetic int access$1302(com.yunke.versioncontrol.MainActivity p0, int p1)
    {
        p0.mCurrentState = p1;
        return p1;
    }

    public static synthetic boolean access$1402(com.yunke.versioncontrol.MainActivity p0, boolean p1)
    {
        p0.isLoading = p1;
        return p1;
    }

    public static synthetic com.yunke.versioncontrol.net.protocol.AppProtocol access$1500(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.mAppProtocol;
    }

    public static synthetic void access$1600(com.yunke.versioncontrol.MainActivity p0, String p1)
    {
        p0.showRightPage(p1);
        return;
    }

    public static synthetic com.yunke.versioncontrol.widget.adapter.YunkeBaseAdapter access$1700(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.mAllAppAdapter;
    }

    public static synthetic com.yunke.versioncontrol.widget.YunkeListView access$1800(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.mAllAppListView;
    }

    public static synthetic void access$1900(com.yunke.versioncontrol.MainActivity p0)
    {
        p0.stopRefresh();
        return;
    }

    public static synthetic java.util.List access$300(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.mAllAppList;
    }

    public static synthetic android.widget.TextView access$400(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.tvAppCheck;
    }

    public static synthetic android.widget.TextView access$500(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.tvCoreAppTip;
    }

    public static synthetic com.yunke.versioncontrol.net.protocol.CenterAppProtocol access$600(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.mCenterProtocol;
    }

    public static synthetic java.util.List access$700(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.mCenterAppList;
    }

    public static synthetic java.util.List access$800(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.mCenterAppAllList;
    }

    public static synthetic com.yunke.versioncontrol.widget.adapter.YunkeBaseAdapter access$900(com.yunke.versioncontrol.MainActivity p0)
    {
        return p0.mCenterAppAdapter;
    }

    public static synthetic void d(com.yunke.versioncontrol.MainActivity p0)
    {
        p0.lambda$initMenu$0();
        return;
    }

    public static synthetic void e(com.yunke.versioncontrol.MainActivity p0)
    {
        p0.lambda$initMenu$1();
        return;
    }

    public static synthetic void f(com.yunke.versioncontrol.MainActivity p0)
    {
        p0.lambda$requestDomainByIMEI$4();
        return;
    }

    public static synthetic void g(com.yunke.versioncontrol.MainActivity p0, Void p1)
    {
        p0.lambda$onMenuItemClick$3(p1);
        return;
    }

    public static synthetic void h(com.yunke.versioncontrol.MainActivity p0)
    {
        p0.lambda$onMenuItemClick$2();
        return;
    }

    private void initCenterAppUI()
    {
        android.widget.TextView v0_0 = this.mSuccessView;
        if (v0_0 != null) {
            this.recommendLayout = v0_0.findViewById(2131231142);
            android.widget.TextView v0_1 = ((android.widget.TextView) this.mSuccessView.findViewById(2131231326));
            this.tvRecommendAll = v0_1;
            v0_1.setOnClickListener(this);
        }
        return;
    }

    private void initData()
    {
        this.mAllAppStringCallback = new com.yunke.versioncontrol.MainActivity$AllAppStringCallback(this, 0);
        this.mCenterAppStringCallback = new com.yunke.versioncontrol.MainActivity$CenterAppStringCallback(this, 0);
        com.yunke.versioncontrol.widget.YunkeListView v0_15 = this.mSuccessView;
        if (v0_15 != null) {
            this.mAllAppListView = ((com.yunke.versioncontrol.widget.YunkeListView) v0_15.findViewById(2131231030));
            this.mCenterAppListView = ((com.yunke.versioncontrol.widget.YunkeListView) this.mSuccessView.findViewById(2131231031));
            this.mAllAppAdapter = new com.yunke.versioncontrol.widget.adapter.AppAdapter(this.mAllAppList, this);
            this.mCenterAppAdapter = new com.yunke.versioncontrol.widget.adapter.RecommendAppAdapter(this.mCenterAppList, this);
            this.mAllAppListView.setAdapter(this.mAllAppAdapter);
            this.mCenterAppListView.setAdapter(this.mCenterAppAdapter);
        }
        return;
    }

    private void initMenu()
    {
        com.yunke.versioncontrol.menu.DropMenu v1_4 = new com.yunke.versioncontrol.menu.DropMenu(this, this.img_menu);
        this.mDropMenu = v1_4;
        v1_4.setMenuItemTextColor(this.getColor(2131034169));
        this.mDropMenu.addMenuItem("share", this.getString(2131755155), 2131165345, 0, 0, 0);
        this.mDropMenu.addMenuItem("feedback", this.getString(2131755300), 2131165341, 0, 0, 0);
        this.mDropMenu.addMenuItem("clean", this.getString(2131755154), 2131165338, 0, 0);
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.a(this, 2));
        if (com.yunke.versioncontrol.utils.PhoneUtil.isRoot()) {
            this.mDropMenu.addMenuItem("system_update", this.getString(2131755156), 2131165356, 0, 0, 0);
        }
        this.mDropMenu.setOnMenuItemClickListener(this);
        return;
    }

    private void initSwipeRefresh()
    {
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_0 = this.mSwipeRefreshLayout;
        if (v0_0 != null) {
            v0_0.setColorSchemeResources(new int[] {2131034146}));
            this.mSwipeRefreshLayout.setOnRefreshListener(new com.yunke.versioncontrol.MainActivity$1(this));
        }
        return;
    }

    private void initSystemAppUI()
    {
        android.widget.TextView v0_0 = this.mSuccessView;
        if (v0_0 != null) {
            this.tvAppCheck = ((android.widget.TextView) v0_0.findViewById(2131231290));
            this.tvCoreAppTip = ((android.widget.TextView) this.mSuccessView.findViewById(2131231294));
        }
        return;
    }

    private void initViews()
    {
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_11 = ((android.widget.TextView) this.findViewById(2131230809));
        this.bar_title = v0_11;
        v0_11.setText(2131755329);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_15 = this.findViewById(2131230990);
        this.img_menu = v0_15;
        v0_15.setOnClickListener(this);
        this.mErrorView = this.findViewById(2131231021);
        this.mEmptyView = this.findViewById(2131231020);
        this.mNotBoundEntView = this.findViewById(2131231022);
        this.mSuccessView = this.findViewById(2131231019);
        this.mSwipeRefreshLayout = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) this.findViewById(2131231228));
        this.initSwipeRefresh();
        return;
    }

    private synthetic void lambda$initMenu$0()
    {
        this.mDropMenu.addMenuItem(2, "wework", this.getString(2131755158), 2131165357, 0, 0, 0);
        return;
    }

    private synthetic void lambda$initMenu$1()
    {
        if ((com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(this, "com.android.wework")) && ((!this.isDestroyed()) && (!this.isFinishing()))) {
            this.runOnUiThread(new com.yunke.versioncontrol.a(this, 0));
        }
        return;
    }

    private synthetic void lambda$onMenuItemClick$2()
    {
        com.yunke.versioncontrol.periodic.ClearSDMission.forceDeleteFolder();
        this.getApplicationContext().getContentResolver().delete(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO, 0, 0);
        this.getApplicationContext().getContentResolver().delete(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP, 0, 0);
        this.getApplicationContext().getContentResolver().delete(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_UNREINSTALL, 0, 0);
        return;
    }

    private synthetic void lambda$onMenuItemClick$3(Void p3)
    {
        android.widget.Toast.makeText(this.getApplicationContext(), this.getString(2131755074), 0).show();
        return;
    }

    private synthetic void lambda$requestDomainByIMEI$4()
    {
        this.showRightPage(this.getString(2131755106));
        this.stopRefresh();
        return;
    }

    private void loadCenterAppData()
    {
        com.yunke.versioncontrol.net.protocol.CenterAppProtocol v0_1 = new com.yunke.versioncontrol.net.protocol.CenterAppProtocol();
        this.mCenterProtocol = v0_1;
        this.requestDomainByIMEI(this.mCenterAppStringCallback, v0_1);
        return;
    }

    private void loadSystemAppData()
    {
        com.yunke.versioncontrol.net.protocol.AppProtocol v0_1 = new com.yunke.versioncontrol.net.protocol.AppProtocol();
        this.mAppProtocol = v0_1;
        this.requestDomainByIMEI(this.mAllAppStringCallback, v0_1);
        return;
    }

    private void requestDomainByIMEI(H1.e p4, com.yunke.versioncontrol.net.protocol.BaseProtocol p5)
    {
        com.elvishew.xlog.XLog$Log.d("MainActivity_VER", " requestDomainByIMEI ");
        String v0_1 = com.yunke.versioncontrol.utils.PhoneUtil.getIMEI();
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            com.yunke.versioncontrol.manager.YunkeThreadManager.getSingleDataThreadPool().execute(new com.yunke.versioncontrol.MainActivity$3(this, v0_1, p4, p5));
            return;
        } else {
            this.mCurrentState = 5;
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.a(this, 3));
            this.isLoading = 0;
            return;
        }
    }

    private void showRightPage(String p6)
    {
        String v0_0 = this.mEmptyView;
        if (v0_0 != null) {
            int v3_6;
            if (this.mCurrentState != 2) {
                v3_6 = 8;
            } else {
                v3_6 = 0;
            }
            v0_0.setVisibility(v3_6);
        }
        String v0_1 = this.mNotBoundEntView;
        if (v0_1 != null) {
            if (this.mCurrentState != 5) {
                v0_1.setVisibility(8);
            } else {
                v0_1.setVisibility(0);
                String v0_4 = ((android.widget.TextView) this.mNotBoundEntView.findViewById(2131231265));
                if (v0_4 != null) {
                    v0_4.setText(p6);
                }
            }
        }
        android.widget.TextView v6_1 = this.mSuccessView;
        if (v6_1 != null) {
            String v0_6;
            if (this.mCurrentState != 4) {
                v0_6 = 8;
            } else {
                v0_6 = 0;
            }
            v6_1.setVisibility(v0_6);
        }
        android.widget.TextView v6_2 = this.mErrorView;
        if (v6_2 != null) {
            String v0_7 = this.mCurrentState;
            if (v0_7 != 6) {
                if (v0_7 != 3) {
                    v6_2.setVisibility(8);
                } else {
                    v6_2.setVisibility(0);
                    return;
                }
            } else {
                v6_2.setVisibility(0);
                android.widget.TextView v6_5 = ((android.widget.TextView) this.mErrorView.findViewById(2131231304));
                if (v6_5 != null) {
                    v6_5.setText(this.getString(2131755098));
                    return;
                }
            }
        }
        return;
    }

    private void startRefresh()
    {
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0 = this.mSwipeRefreshLayout;
        if (v0 != null) {
            v0.setRefreshing(1);
        }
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
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.MainActivity$2(this));
        return;
    }

    public void loadData()
    {
        if (!this.isLoading) {
            this.isLoading = 1;
            if (!com.yunke.versioncontrol.utils.PhoneUtil.checkNetwork(this)) {
                this.mCurrentState = 3;
                this.showRightPage(0);
                this.stopRefresh();
                this.isLoading = 0;
                return;
            } else {
                this.loadCenterAppData();
                this.loadSystemAppData();
                return;
            }
        } else {
            return;
        }
    }

    public void onClick(android.view.View p3)
    {
        android.content.Intent v3_1 = p3.getId();
        if (v3_1 == 2131230990) {
            this.mDropMenu.show();
            return;
        } else {
            if (v3_1 == 2131231326) {
                android.content.Intent v3_2 = new android.content.Intent(com.yunke.versioncontrol.utils.UIUtils.getContext(), com.yunke.versioncontrol.activity.RecommendActivity);
                v3_2.setFlags(268435456);
                com.yunke.versioncontrol.utils.UIUtils.getContext().startActivity(v3_2);
                return;
            } else {
                return;
            }
        }
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(2131427359);
        this.initViews();
        this.initData();
        this.initMenu();
        this.initCenterAppUI();
        this.initSystemAppUI();
        this.startRefresh();
        this.loadData();
        return;
    }

    public boolean onCreateOptionsMenu(android.view.Menu p3)
    {
        this.getMenuInflater().inflate(2131492864, p3);
        return super.onCreateOptionsMenu(p3);
    }

    public void onDestroy()
    {
        this.mAllAppStringCallback = 0;
        this.mCenterAppStringCallback = 0;
        this.mAllAppAdapter = 0;
        this.mCenterAppAdapter = 0;
        super.onDestroy();
        return;
    }

    public void onMenuItemClick(com.yunke.versioncontrol.menu.MenuItem p4, android.view.View p5)
    {
        org.jdeferred.Promise v4_3 = p4.getItemKey();
        v4_3.getClass();
        Class v1_0 = -1;
        switch (v4_3.hashCode()) {
            case -2061057831:
                if (v4_3.equals("system_update")) {
                    v1_0 = 0;
                } else {
                }
                break;
            case -791167265:
                if (v4_3.equals("wework")) {
                    v1_0 = 1;
                } else {
                }
                break;
            case -191501435:
                if (v4_3.equals("feedback")) {
                    v1_0 = 2;
                } else {
                }
                break;
            case 94746185:
                if (v4_3.equals("clean")) {
                    v1_0 = 3;
                } else {
                }
                break;
            case 109400031:
                if (v4_3.equals("share")) {
                    v1_0 = 4;
                } else {
                }
                break;
            default:
        }
        switch (v1_0) {
            case 0:
                org.jdeferred.Promise v4_14 = new android.content.Intent(com.yunke.versioncontrol.utils.UIUtils.getContext(), com.yunke.versioncontrol.activity.SystemCheckUpdateActivity);
                v4_14.setFlags(268435456);
                com.yunke.versioncontrol.utils.UIUtils.getContext().startActivity(v4_14);
                return;
            case 1:
                org.jdeferred.Promise v4_12 = new android.content.Intent(com.yunke.versioncontrol.utils.UIUtils.getContext(), com.yunke.versioncontrol.activity.WeworkManagerActivity);
                v4_12.setFlags(268435456);
                com.yunke.versioncontrol.utils.UIUtils.getContext().startActivity(v4_12);
                return;
            case 2:
                org.jdeferred.Promise v4_10 = new android.content.Intent(com.yunke.versioncontrol.utils.UIUtils.getContext(), com.yunke.versioncontrol.activity.QuestionFeedActivity);
                v4_10.setFlags(268435456);
                com.yunke.versioncontrol.utils.UIUtils.getContext().startActivity(v4_10);
                return;
            case 3:
                com.yunke.versioncontrol.utils.VUiKit.defer().when(new com.yunke.versioncontrol.a(this, 1)).done(new com.yunke.versioncontrol.b(this));
                return;
            case 4:
                com.yunke.versioncontrol.utils.FileUtils.shareLogFile(this);
                return;
            default:
                return;
        }
    }
}
