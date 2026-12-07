package com.yunke.home.ui.remotescript;
public final class LiveScriptListFragment$onViewPrepared$1 extends androidx.activity.OnBackPressedCallback {
    public final synthetic com.yunke.home.ui.remotescript.LiveScriptListFragment a;

    public LiveScriptListFragment$onViewPrepared$1(com.yunke.home.ui.remotescript.LiveScriptListFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public void handleOnBackPressed()
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.putExtra("script_id", com.yunke.home.ui.remotescript.LiveScriptListFragment.J(this.a));
        this.a.requireActivity().setResult(-1, v0_1);
        this.a.requireActivity().finish();
        return;
    }
}
