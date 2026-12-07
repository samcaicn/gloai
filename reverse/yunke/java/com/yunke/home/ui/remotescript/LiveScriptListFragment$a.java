package com.yunke.home.ui.remotescript;
public final class LiveScriptListFragment$a implements c1.b {
    public final synthetic com.yunke.home.ui.remotescript.LiveScriptListFragment a;

    public LiveScriptListFragment$a(com.yunke.home.ui.remotescript.LiveScriptListFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        android.content.Intent v3_1 = new android.content.Intent();
        v3_1.putExtra("script_id", com.yunke.home.ui.remotescript.LiveScriptListFragment.J(this.a));
        this.a.requireActivity().setResult(-1, v3_1);
        this.a.requireActivity().finish();
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p1)
    {
        return;
    }

    public void onTitleClick(com.hjq.bar.TitleBar p1)
    {
        return;
    }
}
