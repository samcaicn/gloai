package com.yunke.home.ui.liveStream.checker;
public final class TimerLiveCheckerActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.liveStream.checker.TimerLiveCheckerActivity$Companion Companion;

    static TimerLiveCheckerActivity()
    {
        com.yunke.home.ui.liveStream.checker.TimerLiveCheckerActivity.Companion = new com.yunke.home.ui.liveStream.checker.TimerLiveCheckerActivity$Companion(0);
        return;
    }

    public TimerLiveCheckerActivity()
    {
        return;
    }

    public Integer layout()
    {
        return Integer.valueOf(com.yunke.base.R$layout.app_base_activity);
    }

    public bridge synthetic Object layout()
    {
        return this.layout();
    }

    public void onResume()
    {
        com.yunke.home.YKHomeUIService.Companion.getInstance().h(1);
        super.onResume();
        return;
    }

    public void onStop()
    {
        com.yunke.home.YKHomeUIService.Companion.getInstance().h(0);
        super.onStop();
        return;
    }

    public void setupViews(android.os.Bundle p3)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment v3_1 = this.getIntent().getExtras();
        if (v3_1 != null) {
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment v3_3 = ((com.yunke.api.live.model.LiveInfo) v3_1.getParcelable("live_info"));
            if (v3_3 != null) {
                com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.Companion.build(v3_3).show(this.getSupportFragmentManager(), "LiveCheckerFragment");
            }
        }
        return;
    }
}
