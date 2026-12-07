package com.yunke.shenlanvoice.weight;
public class VoiceDelPop extends com.lxj.xpopup.core.CenterPopupView {
    private android.widget.TextView mTvQueding;
    private android.widget.TextView mTvQuxiao;
    private com.yunke.shenlanvoice.weight.VoiceDelPop$popListener popListener;

    public VoiceDelPop(android.content.Context p1)
    {
        super(p1);
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131427423;
    }

    public synthetic void lambda$onCreate$0$VoiceDelPop(android.view.View p1)
    {
        this.dismiss();
        return;
    }

    public synthetic void lambda$onCreate$1$VoiceDelPop(android.view.View p1)
    {
        p1 = this.popListener;
        if (p1 != null) {
            p1.onQueding();
        }
        this.dismiss();
        return;
    }

    protected void onCreate()
    {
        super.onCreate();
        this.mTvQuxiao = ((android.widget.TextView) this.findViewById(2131231150));
        this.mTvQueding = ((android.widget.TextView) this.findViewById(2131231149));
        this.mTvQuxiao.setOnClickListener(new com.yunke.shenlanvoice.weight.VoiceDelPop$$ExternalSyntheticLambda0(this));
        this.mTvQueding.setOnClickListener(new com.yunke.shenlanvoice.weight.VoiceDelPop$$ExternalSyntheticLambda1(this));
        return;
    }

    public void setPopListener(com.yunke.shenlanvoice.weight.VoiceDelPop$popListener p1)
    {
        this.popListener = p1;
        return;
    }

    public void showPopup()
    {
        com.lxj.xpopup.XPopup$Builder v1_0 = new String[1];
        v1_0[0] = new StringBuilder().append("打印下弹框").append(this.getClass().getSimpleName()).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v1_0);
        new com.lxj.xpopup.XPopup$Builder(this.getContext()).moveUpToKeyboard(Boolean.valueOf(0)).dismissOnTouchOutside(Boolean.valueOf(1)).asCustom(this).show();
        return;
    }
}
