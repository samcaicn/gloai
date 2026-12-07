package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryMatchActivity$initView$2 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity a;

    ScriptLibraryMatchActivity$initView$2(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.hjq.bar.TitleBar p4)
    {
        this.a.startActivity(new android.content.Intent(this.a, com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity));
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        this.a.finish();
        return;
    }
}
