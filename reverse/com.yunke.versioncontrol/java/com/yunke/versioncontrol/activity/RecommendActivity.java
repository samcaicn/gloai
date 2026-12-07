package com.yunke.versioncontrol.activity;
public class RecommendActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.View$OnClickListener {
    private static final String TAG = "RecommendActivity";
    private com.yunke.versioncontrol.widget.adapter.YunkeBaseAdapter mCenterAppAdapter;
    private final java.util.List mCenterAppList;
    private com.yunke.versioncontrol.widget.YunkeListView mCenterAppListView;
    private com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback mCenterAppStringCallback;
    private com.yunke.versioncontrol.net.protocol.CenterAppProtocol mCenterProtocol;
    private androidx.swiperefreshlayout.widget.SwipeRefreshLayout mSwipeRefreshLayout;

    public RecommendActivity()
    {
        this.mCenterAppList = java.util.Collections.synchronizedList(new java.util.ArrayList());
        return;
    }

    public static synthetic void access$000(com.yunke.versioncontrol.activity.RecommendActivity p0)
    {
        p0.refreshData();
        return;
    }

    public static synthetic com.yunke.versioncontrol.net.protocol.CenterAppProtocol access$200(com.yunke.versioncontrol.activity.RecommendActivity p0)
    {
        return p0.mCenterProtocol;
    }

    public static synthetic java.util.List access$300(com.yunke.versioncontrol.activity.RecommendActivity p0)
    {
        return p0.mCenterAppList;
    }

    public static synthetic com.yunke.versioncontrol.widget.adapter.YunkeBaseAdapter access$400(com.yunke.versioncontrol.activity.RecommendActivity p0)
    {
        return p0.mCenterAppAdapter;
    }

    public static synthetic void access$500(com.yunke.versioncontrol.activity.RecommendActivity p0)
    {
        p0.stopRefresh();
        return;
    }

    private void initData()
    {
        this.mCenterAppStringCallback = new com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback(this, 0);
        com.yunke.versioncontrol.widget.adapter.RecommendAppAdapter v0_3 = new com.yunke.versioncontrol.widget.adapter.RecommendAppAdapter(this.mCenterAppList, this);
        this.mCenterAppAdapter = v0_3;
        this.mCenterAppListView.setAdapter(v0_3);
        return;
    }

    private void initSwipeRefresh()
    {
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_0 = this.mSwipeRefreshLayout;
        if (v0_0 != null) {
            v0_0.setColorSchemeResources(new int[] {2131034146}));
            this.mSwipeRefreshLayout.setOnRefreshListener(new com.yunke.versioncontrol.activity.RecommendActivity$1(this));
        }
        return;
    }

    private void initViews()
    {
        ((android.widget.TextView) this.findViewById(2131230809)).setText(this.getString(2131755306));
        this.findViewById(2131230989).setOnClickListener(this);
        this.mCenterAppListView = ((com.yunke.versioncontrol.widget.YunkeListView) this.findViewById(2131231031));
        this.mSwipeRefreshLayout = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) this.findViewById(2131231228));
        this.initSwipeRefresh();
        return;
    }

    private void loadCenterAppData()
    {
        com.yunke.versioncontrol.net.protocol.CenterAppProtocol v0_1 = new com.yunke.versioncontrol.net.protocol.CenterAppProtocol();
        this.mCenterProtocol = v0_1;
        v0_1.getData(0, this.mCenterAppStringCallback, 0);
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

    public void loadData()
    {
        if (!com.yunke.versioncontrol.utils.PhoneUtil.checkNetwork(this)) {
            this.stopRefresh();
            return;
        } else {
            this.loadCenterAppData();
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
        this.setContentView(2131427360);
        this.initViews();
        this.initData();
        this.refreshData();
        return;
    }

    public void onDestroy()
    {
        this.mCenterAppStringCallback = 0;
        this.mCenterAppAdapter = 0;
        super.onDestroy();
        return;
    }
}
