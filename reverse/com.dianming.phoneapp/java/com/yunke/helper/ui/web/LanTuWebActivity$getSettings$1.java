package com.yunke.helper.ui.web;
public final class LanTuWebActivity$getSettings$1 extends com.just.agentweb.AbsAgentWebSettings {

    LanTuWebActivity$getSettings$1()
    {
        return;
    }

    protected void bindAgentWebSupport(com.just.agentweb.AgentWeb p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "agentWeb");
        return;
    }

    public android.webkit.WebSettings getWebSettings()
    {
        android.webkit.WebSettings v0 = super.getWebSettings();
        v0.setLoadWithOverviewMode(1);
        v0.setUseWideViewPort(1);
        v0.setJavaScriptEnabled(1);
        v0.setAllowFileAccess(1);
        v0.setLoadsImagesAutomatically(1);
        v0.setCacheMode(-1);
        v0.setDomStorageEnabled(1);
        v0.setDatabaseEnabled(1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "webSettings");
        return v0;
    }
}
