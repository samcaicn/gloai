package com.yunke.yunxiaozhi.widget;
public class CustomerSelectDialog extends android.app.Dialog {
    private static final float DISMISS_DRAG_DP = 17088;
    private static final int PAGE_SIZE = 50;
    private static final long SEARCH_DELAY_MS = 500;
    private static final String TAG = "选客户";
    private com.yunke.yunxiaozhi.ui.CustomerAdapter adapter;
    private android.widget.TextView btnEmptyAction;
    private int currentTab;
    private final java.util.List customers;
    private android.view.View emptyView;
    private android.widget.EditText etSearch;
    private boolean hasMore;
    private android.widget.ImageView ivClear;
    private String keyword;
    private boolean lastLoadFailed;
    private android.view.View layoutHeader;
    private android.view.View layoutRoot;
    private final com.yunke.yunxiaozhi.widget.CustomerSelectDialog$OnCustomerPickedListener listener;
    private android.view.View llCustomerTab;
    private boolean loading;
    private final android.os.Handler mainHandler;
    private int maxDialogHeightPx;
    private int pageIndex;
    private android.view.View pbLoading;
    private androidx.recyclerview.widget.RecyclerView recyclerView;
    private com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private int requestSeq;
    private Runnable searchRunnable;
    private android.widget.TextView tvEmptyText;
    private android.widget.TextView tvTabMine;
    private android.widget.TextView tvTabTeam;
    private android.view.View viewTabMineLine;
    private android.view.View viewTabTeamLine;

    public static synthetic void $r8$lambda$Szs5FgsSBc0aF2V8FK9PXLy6zRw(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0, int p1)
    {
        p0.pick(p1);
        return;
    }

    public CustomerSelectDialog(android.content.Context p3, com.yunke.yunxiaozhi.widget.CustomerSelectDialog$OnCustomerPickedListener p4)
    {
        super(p3, com.yunke.yunxiaozhi.R$style.BottomDialog);
        super.customers = new java.util.ArrayList();
        super.currentTab = 0;
        super.pageIndex = 1;
        super.keyword = "";
        super.hasMore = 1;
        super.loading = 0;
        super.lastLoadFailed = 0;
        super.requestSeq = 0;
        super.maxDialogHeightPx = 0;
        super.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        super.listener = p4;
        return;
    }

    static synthetic void access$000(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0)
    {
        p0.hideKeyboard();
        return;
    }

    static synthetic android.widget.ImageView access$100(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0)
    {
        return p0.ivClear;
    }

    static synthetic Runnable access$200(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0)
    {
        return p0.searchRunnable;
    }

    static synthetic Runnable access$202(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0, Runnable p1)
    {
        p0.searchRunnable = p1;
        return p1;
    }

    static synthetic android.os.Handler access$300(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0)
    {
        return p0.mainHandler;
    }

    static synthetic String access$402(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0, String p1)
    {
        p0.keyword = p1;
        return p1;
    }

    static synthetic int access$502(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0, int p1)
    {
        p0.pageIndex = p1;
        return p1;
    }

    static synthetic void access$600(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0, boolean p1)
    {
        p0.loadCustomers(p1);
        return;
    }

    static synthetic void access$700(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0, int p1, int p2, String p3)
    {
        p0.handleFailure(p1, p2, p3);
        return;
    }

    static synthetic void access$800(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p0, boolean p1, int p2, int p3, org.json.JSONObject p4)
    {
        p0.handleResponse(p1, p2, p3, p4);
        return;
    }

    private void applySafeAreaAndImeBehavior()
    {
        if (this.layoutRoot != null) {
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(this.layoutRoot, new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda0(this, Math.round((this.getContext().getResources().getDisplayMetrics().density * 1094713344))));
            return;
        } else {
            return;
        }
    }

    private void finishRefreshState()
    {
        this.refreshLayout.finishRefresh();
        if (!this.hasMore) {
            this.refreshLayout.finishLoadMoreWithNoMoreData();
        } else {
            this.refreshLayout.finishLoadMore();
        }
        return;
    }

    private int getStatusBarHeight()
    {
        int v0_1;
        int v0_3 = this.getContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (v0_3 <= 0) {
            v0_1 = 0;
        } else {
            v0_1 = this.getContext().getResources().getDimensionPixelSize(v0_3);
        }
        return v0_1;
    }

    private void handleFailure(int p3, int p4, String p5)
    {
        if (this.isShowing()) {
            com.yunke.yunxiaozhi.common.XzLog.e("选客户", new StringBuilder("客户列表请求失败: ").append(p5).toString(), 0);
            if ((p3 == this.requestSeq) && (p4 == this.currentTab)) {
                this.loading = 0;
                this.lastLoadFailed = 1;
                this.pbLoading.setVisibility(8);
                com.yunke.yunxiaozhi.common.XzLog.toast(this.getContext(), this.getContext().getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
                this.rollback();
            }
            return;
        } else {
            return;
        }
    }

    private void handleResponse(boolean p6, int p7, int p8, org.json.JSONObject p9)
    {
        if (this.isShowing()) {
            if ((p7 == this.requestSeq) && (p8 == this.currentTab)) {
                String v7_5 = 0;
                this.loading = 0;
                this.pbLoading.setVisibility(8);
                java.util.ArrayList v0_3 = p9.optString("code");
                com.yunke.yunxiaozhi.common.XzLog.i("选客户", new StringBuilder("客户列表响应 code=").append(v0_3).append(" tab=").append(p8).append(" rawDataLen=").append(p9.length()).toString());
                if ("10000".equals(v0_3)) {
                    int v9_2 = p9.optJSONArray("data");
                    java.util.ArrayList v0_8 = new java.util.ArrayList();
                    if (v9_2 != 0) {
                        int v3_0 = 0;
                        while (v3_0 < v9_2.length()) {
                            com.yunke.yunxiaozhi.model.Customer v4_0 = v9_2.optJSONObject(v3_0);
                            if (v4_0 != null) {
                                v0_8.add(com.yunke.yunxiaozhi.model.Customer.fromJson(v4_0));
                            }
                            v3_0++;
                        }
                    }
                    if (p6 != 0) {
                        this.customers.clear();
                    }
                    this.customers.addAll(v0_8);
                    if (v0_8.size() >= 50) {
                        v7_5 = 1;
                    }
                    this.hasMore = v7_5;
                    if (v7_5 != null) {
                        int v6_11;
                        if (p6 == 0) {
                            v6_11 = (this.pageIndex + 1);
                        } else {
                            v6_11 = 2;
                        }
                        this.pageIndex = v6_11;
                    }
                    this.adapter.notifyDataSetChanged();
                    this.updateEmptyState();
                    com.yunke.yunxiaozhi.common.XzLog.i("选客户", new StringBuilder("客户列表加载成功 tab=").append(p8).append(" 本页=").append(v0_8.size()).append(" nextPage=").append(this.pageIndex).append(" 关键词=").append(this.keyword).toString());
                    this.finishRefreshState();
                    return;
                } else {
                    this.lastLoadFailed = 1;
                    com.yunke.yunxiaozhi.common.XzLog.toast(this.getContext(), this.getContext().getString(com.yunke.yunxiaozhi.R$string.customer_reload_h5));
                    this.rollback();
                    return;
                }
            } else {
                com.yunke.yunxiaozhi.common.XzLog.i("选客户", new StringBuilder("丢弃过期响应 seq=").append(p7).append(" 当前seq=").append(this.requestSeq).append(" tab=").append(p8).toString());
                return;
            }
        } else {
            return;
        }
    }

    private void hideKeyboard()
    {
        android.view.inputmethod.InputMethodManager v0_0 = this.etSearch;
        if (v0_0 != null) {
            v0_0.clearFocus();
            android.view.inputmethod.InputMethodManager v0_3 = ((android.view.inputmethod.InputMethodManager) this.getContext().getSystemService("input_method"));
            if (v0_3 != null) {
                v0_3.hideSoftInputFromWindow(this.etSearch.getWindowToken(), 0);
            }
            return;
        } else {
            return;
        }
    }

    private void initData()
    {
        int v0_3;
        if (!com.yunke.yunxiaozhi.data.AuthStore.isAdmin(this.getContext())) {
            v0_3 = 8;
        } else {
            v0_3 = 0;
        }
        this.llCustomerTab.setVisibility(v0_3);
        this.updateTabUi();
        this.loadCustomers(1);
        return;
    }

    private void initViews()
    {
        this.layoutRoot = this.findViewById(com.yunke.yunxiaozhi.R$id.layout_dialog_root);
        this.layoutHeader = this.findViewById(com.yunke.yunxiaozhi.R$id.layout_dialog_header);
        this.findViewById(com.yunke.yunxiaozhi.R$id.iv_close).setOnClickListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda3(this));
        this.setupHeaderDragToDismiss();
        this.llCustomerTab = this.findViewById(com.yunke.yunxiaozhi.R$id.ll_customer_tab);
        this.tvTabMine = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_tab_mine));
        this.tvTabTeam = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_tab_team));
        this.viewTabMineLine = this.findViewById(com.yunke.yunxiaozhi.R$id.view_tab_mine_line);
        this.viewTabTeamLine = this.findViewById(com.yunke.yunxiaozhi.R$id.view_tab_team_line);
        this.etSearch = ((android.widget.EditText) this.findViewById(com.yunke.yunxiaozhi.R$id.et_search_customer));
        this.ivClear = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_clear));
        this.refreshLayout = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) this.findViewById(com.yunke.yunxiaozhi.R$id.refresh_layout));
        this.recyclerView = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.yunxiaozhi.R$id.recycler_view));
        this.pbLoading = this.findViewById(com.yunke.yunxiaozhi.R$id.pb_customer_loading);
        this.emptyView = this.findViewById(com.yunke.yunxiaozhi.R$id.empty_view);
        this.tvEmptyText = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_empty_text));
        this.btnEmptyAction = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.btn_empty_action));
        this.findViewById(com.yunke.yunxiaozhi.R$id.ll_tab_mine).setOnClickListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda4(this));
        this.findViewById(com.yunke.yunxiaozhi.R$id.ll_tab_team).setOnClickListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda5(this));
        this.adapter = new com.yunke.yunxiaozhi.ui.CustomerAdapter(this.customers, new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda6(this));
        this.recyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        this.recyclerView.setAdapter(this.adapter);
        this.recyclerView.addOnScrollListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$1(this));
        android.widget.ImageView v0_4 = new com.scwang.smart.refresh.header.MaterialHeader(this.getContext());
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda1 v1_6 = new int[1];
        v1_6[0] = -14844929;
        v0_4.setColorSchemeColors(v1_6);
        this.refreshLayout.setRefreshHeader(v0_4);
        this.refreshLayout.setOnRefreshListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda7(this));
        this.refreshLayout.setOnLoadMoreListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda8(this));
        this.emptyView.setOnClickListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda9(this));
        this.btnEmptyAction.setOnClickListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda10(this));
        this.etSearch.addTextChangedListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$2(this));
        this.etSearch.setOnEditorActionListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda11(this));
        this.ivClear.setOnClickListener(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda1(this));
        return;
    }

    private void initWindow()
    {
        int v0_0 = this.getWindow();
        if (v0_0 != 0) {
            v0_0.setSoftInputMode(18);
            v0_0.setGravity(80);
            int v1_2 = this.getContext().getResources().getDisplayMetrics().heightPixels;
            this.maxDialogHeightPx = Math.min(((int) (((float) v1_2) * 1063004406)), Math.max(0, ((v1_2 - this.getStatusBarHeight()) - Math.round((this.getContext().getResources().getDisplayMetrics().density * 1103101952)))));
            int v1_8 = v0_0.getAttributes();
            v1_8.width = -1;
            v1_8.height = this.maxDialogHeightPx;
            v1_8.y = 0;
            v0_0.setAttributes(v1_8);
            v0_0.setWindowAnimations(com.yunke.yunxiaozhi.R$style.BottomDialogAnim);
        }
        this.setCanceledOnTouchOutside(1);
        this.setCancelable(1);
        this.applySafeAreaAndImeBehavior();
        return;
    }

    private void loadCustomers(boolean p12)
    {
        if ((p12 != null) || ((!this.loading) && (this.hasMore))) {
            if (p12 != null) {
                this.pageIndex = 1;
                this.hasMore = 1;
            }
            if (com.yunke.yunxiaozhi.common.NetworkUtils.isAvailable(this.getContext())) {
                this.loading = 1;
                this.lastLoadFailed = 0;
                int v2_1 = (this.requestSeq + 1);
                this.requestSeq = v2_1;
                int v3 = this.currentTab;
                if ((p12 != null) && (this.customers.isEmpty())) {
                    this.pbLoading.setVisibility(0);
                    this.emptyView.setVisibility(8);
                }
                com.yunke.yunxiaozhi.common.XzLog.i("选客户", new StringBuilder("请求客户列表 seq=").append(v2_1).append(" tab=").append(v3).append(" pageIndex=").append(this.pageIndex).append(" keyword=").append(this.keyword).toString());
                java.util.HashMap v7_1 = new java.util.HashMap();
                Exception v1_16 = com.yunke.yunxiaozhi.data.AuthStore.getUserId(this.getContext());
                if (v1_16 == null) {
                    v1_16 = "";
                }
                v7_1.put("userId", v1_16);
                v7_1.put("pageIndex", String.valueOf(this.pageIndex));
                v7_1.put("pageSize", String.valueOf(50));
                if (!android.text.TextUtils.isEmpty(this.keyword)) {
                    v7_1.put("keyword", this.keyword);
                }
                try {
                    Exception v1_25 = new org.json.JSONObject();
                    v1_25.put("field", "lastConnectTime_na");
                    v1_25.put("order", "desc");
                    v7_1.put("sort", v1_25);
                } catch (Exception v1_26) {
                    com.yunke.yunxiaozhi.common.XzLog.e("选客户", "排序参数构造失败", v1_26);
                }
                android.content.Context v0_8;
                if (v3 != 1) {
                    v0_8 = "/yunkeCellPhone/customer/getContactsList";
                } else {
                    v0_8 = "/yunkeCellPhone/customer/manageCustomerList";
                }
                com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this.getContext()), v0_8, v7_1, com.yunke.yunxiaozhi.data.AuthStore.getUserId(this.getContext()), com.yunke.yunxiaozhi.data.AuthStore.getToken(this.getContext()), new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$3(this, p12, v2_1, v3));
                return;
            } else {
                this.lastLoadFailed = 1;
                com.yunke.yunxiaozhi.common.XzLog.toast(this.getContext(), this.getContext().getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
                this.rollback();
                return;
            }
        } else {
            this.finishRefreshState();
            return;
        }
    }

    private void pick(int p3)
    {
        if ((p3 >= null) && (p3 < this.customers.size())) {
            this.hideKeyboard();
            com.yunke.yunxiaozhi.widget.CustomerSelectDialog$OnCustomerPickedListener v0_2 = this.listener;
            if (v0_2 != null) {
                v0_2.onCustomerPicked(((com.yunke.yunxiaozhi.model.Customer) this.customers.get(p3)));
            }
            this.dismiss();
        }
        return;
    }

    private void rollback()
    {
        this.pbLoading.setVisibility(8);
        this.updateEmptyState();
        this.finishRefreshState();
        return;
    }

    private void setupHeaderDragToDismiss()
    {
        if ((this.layoutHeader != null) && (this.layoutRoot != null)) {
            float[] v3 = new float[1];
            boolean[] v4 = new boolean[1];
            android.view.View v0_5 = this.layoutHeader;
            com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda2 v7 = new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$$ExternalSyntheticLambda2;
            v7(this, v3, v4, android.view.ViewConfiguration.get(this.getContext()).getScaledTouchSlop(), this.getContext().getResources().getDisplayMetrics().density);
            v0_5.setOnTouchListener(v7);
        }
        return;
    }

    private void switchTab(int p2)
    {
        if (this.currentTab != p2) {
            this.currentTab = p2;
            this.updateTabUi();
            this.customers.clear();
            this.adapter.notifyDataSetChanged();
            this.pageIndex = 1;
            this.hasMore = 1;
            this.loadCustomers(1);
            return;
        } else {
            return;
        }
    }

    private void updateEmptyState()
    {
        int v4_2;
        android.widget.TextView v0_3 = this.customers.isEmpty();
        if (v0_3 == null) {
            v4_2 = 8;
        } else {
            v4_2 = 0;
        }
        int v4_0;
        this.emptyView.setVisibility(v4_2);
        if (v0_3 == null) {
            v4_0 = 0;
        } else {
            v4_0 = 8;
        }
        this.recyclerView.setVisibility(v4_0);
        if (v0_3 != null) {
            if (android.text.TextUtils.isEmpty(this.keyword)) {
                if (!this.lastLoadFailed) {
                    int v1_2;
                    if (this.currentTab != 1) {
                        v1_2 = com.yunke.yunxiaozhi.R$string.customer_empty_mine;
                    } else {
                        v1_2 = com.yunke.yunxiaozhi.R$string.customer_empty_team;
                    }
                    this.tvEmptyText.setText(v1_2);
                    this.btnEmptyAction.setVisibility(8);
                } else {
                    this.tvEmptyText.setText(com.yunke.yunxiaozhi.R$string.login_net_bad);
                    this.btnEmptyAction.setText(com.yunke.yunxiaozhi.R$string.customer_reload);
                    this.btnEmptyAction.setVisibility(0);
                }
            } else {
                android.widget.TextView v0_10 = this.tvEmptyText;
                android.content.Context v2_1 = this.getContext();
                int v1_6 = new Object[1];
                v1_6[0] = this.keyword;
                v0_10.setText(v2_1.getString(com.yunke.yunxiaozhi.R$string.customer_search_empty, v1_6));
                this.btnEmptyAction.setText(com.yunke.yunxiaozhi.R$string.customer_clear_search);
                this.btnEmptyAction.setVisibility(0);
            }
            return;
        } else {
            return;
        }
    }

    private void updateTabUi()
    {
        int v0_1;
        int v1 = 0;
        if (this.currentTab != 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        int v5;
        int v3_0 = -15066598;
        if (v0_1 == 0) {
            v5 = -6710887;
        } else {
            v5 = -15066598;
        }
        this.tvTabMine.setTextColor(v5);
        this.tvTabMine.getPaint().setFakeBoldText(v0_1);
        if (v0_1 != 0) {
            v3_0 = -6710887;
        }
        int v4_0;
        this.tvTabTeam.setTextColor(v3_0);
        this.tvTabTeam.getPaint().setFakeBoldText((v0_1 ^ 1));
        if (v0_1 == 0) {
            v4_0 = 8;
        } else {
            v4_0 = 0;
        }
        this.viewTabMineLine.setVisibility(v4_0);
        if (v0_1 != 0) {
            v1 = 8;
        }
        this.viewTabTeamLine.setVisibility(v1);
        return;
    }

    synthetic androidx.core.view.WindowInsetsCompat lambda$applySafeAreaAndImeBehavior$0$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(int p9, android.view.View p10, androidx.core.view.WindowInsetsCompat p11)
    {
        androidx.recyclerview.widget.RecyclerView v10_1 = p11.getInsets(androidx.core.view.WindowInsetsCompat$Type.navigationBars());
        int v0_6 = p11.getInsets(androidx.core.view.WindowInsetsCompat$Type.ime());
        int v1_0 = p11.isVisible(androidx.core.view.WindowInsetsCompat$Type.ime());
        int v2_0 = this.getWindow();
        int v3 = 0;
        if ((v2_0 != 0) && (this.maxDialogHeightPx > 0)) {
            int v0_0;
            android.view.WindowManager$LayoutParams v4_4 = this.getContext().getResources().getDisplayMetrics().heightPixels;
            int v5_0 = this.getStatusBarHeight();
            int vtmp15 = Math.round((this.getContext().getResources().getDisplayMetrics().density * 1103101952));
            if (v1_0 == 0) {
                v0_0 = 0;
            } else {
                v0_0 = v0_6.bottom;
            }
            int v0_2 = Math.min(this.maxDialogHeightPx, Math.max(0, (((v4_4 - v5_0) - vtmp15) - v0_0)));
            android.view.WindowManager$LayoutParams v4_9 = v2_0.getAttributes();
            if ((v0_2 > 0) && (v4_9.height != v0_2)) {
                v4_9.height = v0_2;
                v4_9.gravity = 80;
                v4_9.y = 0;
                v2_0.setAttributes(v4_9);
            }
        }
        if (this.recyclerView != null) {
            if (v1_0 == 0) {
                v3 = v10_1.bottom;
            }
            int v9_1 = (p9 + v3);
            if (this.recyclerView.getPaddingBottom() != v9_1) {
                androidx.recyclerview.widget.RecyclerView v10_4 = this.recyclerView;
                v10_4.setPadding(v10_4.getPaddingLeft(), this.recyclerView.getPaddingTop(), this.recyclerView.getPaddingRight(), v9_1);
            }
        }
        return p11;
    }

    synthetic void lambda$initViews$1$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(android.view.View p1)
    {
        this.dismiss();
        return;
    }

    synthetic void lambda$initViews$2$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(android.view.View p1)
    {
        this.hideKeyboard();
        this.switchTab(0);
        return;
    }

    synthetic void lambda$initViews$3$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(android.view.View p1)
    {
        this.hideKeyboard();
        this.switchTab(1);
        return;
    }

    synthetic void lambda$initViews$4$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        this.loadCustomers(1);
        return;
    }

    synthetic void lambda$initViews$5$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        this.loadCustomers(0);
        return;
    }

    synthetic void lambda$initViews$6$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(android.view.View p1)
    {
        this.hideKeyboard();
        return;
    }

    synthetic void lambda$initViews$7$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(android.view.View p3)
    {
        if (android.text.TextUtils.isEmpty(this.etSearch.getText())) {
            this.loadCustomers(1);
        } else {
            this.etSearch.setText("");
            this.keyword = "";
            Runnable v3_1 = this.searchRunnable;
            if (v3_1 != null) {
                this.mainHandler.removeCallbacks(v3_1);
            }
            this.loadCustomers(1);
        }
        return;
    }

    synthetic boolean lambda$initViews$8$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        if (p2 != 3) {
            return 0;
        } else {
            int v1_6 = this.searchRunnable;
            if (v1_6 != 0) {
                this.mainHandler.removeCallbacks(v1_6);
            }
            this.keyword = this.etSearch.getText().toString().trim();
            this.pageIndex = 1;
            this.hideKeyboard();
            this.loadCustomers(1);
            return 1;
        }
    }

    synthetic void lambda$initViews$9$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(android.view.View p2)
    {
        int v2_0 = this.searchRunnable;
        if (v2_0 != 0) {
            this.mainHandler.removeCallbacks(v2_0);
        }
        this.etSearch.setText("");
        this.keyword = "";
        this.pageIndex = 1;
        this.loadCustomers(1);
        return;
    }

    synthetic boolean lambda$setupHeaderDragToDismiss$10$com-yunke-yunxiaozhi-widget-CustomerSelectDialog(float[] p5, boolean[] p6, int p7, float p8, android.view.View p9, android.view.MotionEvent p10)
    {
        p9 = p10.getActionMasked();
        if (p9 == 0) {
            p5[0] = p10.getRawY();
            p6[0] = 0;
            return 1;
        } else {
            if (p9 != 1) {
                if (p9 == 2) {
                    float v8_2 = (p10.getRawY() - p5[0]);
                    if ((p6[0] == 0) && (v8_2 > ((float) p7))) {
                        p6[0] = 1;
                        this.hideKeyboard();
                    }
                    if (p6[0] != 0) {
                        this.layoutRoot.setTranslationY(Math.max(0, v8_2));
                    }
                    return 1;
                } else {
                    if (p9 != 3) {
                        return 0;
                    }
                }
            }
            if (p6[0] == 0) {
                return 0;
            } else {
                if ((p10.getRawY() - p5[0]) < (p8 * 1119879168)) {
                    this.layoutRoot.animate().translationY(0).setDuration(180).start();
                } else {
                    this.dismiss();
                }
                p6[0] = 0;
                return 1;
            }
        }
    }

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.dialog_customer_select);
        this.initViews();
        this.initWindow();
        this.initData();
        return;
    }

    protected void onStart()
    {
        super.onStart();
        this.initWindow();
        return;
    }

    protected void onStop()
    {
        super.onStop();
        android.view.View v0_0 = this.searchRunnable;
        if (v0_0 != null) {
            this.mainHandler.removeCallbacks(v0_0);
        }
        android.view.View v0_1 = this.layoutRoot;
        if (v0_1 != null) {
            v0_1.setTranslationY(0);
        }
        this.finishRefreshState();
        return;
    }
}
