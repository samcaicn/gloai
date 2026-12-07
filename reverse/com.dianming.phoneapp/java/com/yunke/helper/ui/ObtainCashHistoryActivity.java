package com.yunke.helper.ui;
public class ObtainCashHistoryActivity extends com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity {

    public ObtainCashHistoryActivity()
    {
        return;
    }

    public static void f0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.ObtainCashHistoryActivity));
        return;
    }

    protected bridge synthetic com.yunke.view.YunkeCard S(android.view.ViewGroup p1, int p2, android.app.Activity p3)
    {
        return this.e0(p1, p2, p3);
    }

    protected String a0()
    {
        return "提现记录";
    }

    protected void b0(int p2, int p3, com.yunke.net.a p4)
    {
        com.yunke.common.net.d.with().n(new com.yunke.common.net.request.PageBody().pageIndex(p2)).enqueue(p4);
        return;
    }

    protected com.yunke.helper.card.ObtainCashCard e0(android.view.ViewGroup p1, int p2, android.app.Activity p3)
    {
        return new com.yunke.helper.card.ObtainCashCard(p1, p3);
    }

    public void onTitleLeftClick(android.view.View p1)
    {
        return;
    }

    public void onTitleRightClick(android.view.View p1)
    {
        return;
    }
}
