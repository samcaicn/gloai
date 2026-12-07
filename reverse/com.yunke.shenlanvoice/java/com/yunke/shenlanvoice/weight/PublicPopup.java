package com.yunke.shenlanvoice.weight;
public class PublicPopup extends com.lxj.xpopup.core.CenterPopupView {
    private String cancelText;
    private String content;
    private com.yunke.shenlanvoice.weight.PublicPopup$PublicViewHolder holder;
    private boolean isHiddenContent;
    private boolean isQueDing;
    private boolean isVisiable;
    private com.yunke.shenlanvoice.weight.PublicPopup$DialogClickListner listner;
    private android.widget.LinearLayout llNowe;
    private android.widget.TextView llWcancel;
    private android.widget.LinearLayout llWeichat;
    private String submitText;
    android.os.CountDownTimer timer;
    private String title;
    private android.widget.TextView tvFuWechat;
    private android.widget.TextView tvMainWechat;

    public PublicPopup(android.content.Context p1)
    {
        super(p1);
        return;
    }

    static synthetic String access$000(com.yunke.shenlanvoice.weight.PublicPopup p0)
    {
        return p0.content;
    }

    static synthetic com.yunke.shenlanvoice.weight.PublicPopup$PublicViewHolder access$100(com.yunke.shenlanvoice.weight.PublicPopup p0)
    {
        return p0.holder;
    }

    protected int getImplLayoutId()
    {
        return 2131427413;
    }

    public synthetic void lambda$onCreate$0$PublicPopup(android.view.View p1)
    {
        p1 = this.listner;
        if (p1 != null) {
            p1.dialogItemCancleClick();
        }
        this.dismiss();
        return;
    }

    public synthetic void lambda$onCreate$1$PublicPopup(android.view.View p1)
    {
        p1 = this.listner;
        if (p1 != null) {
            p1.dialogItemSuccessClick();
        }
        this.dismiss();
        return;
    }

    public synthetic void lambda$onCreate$2$PublicPopup(android.view.View p1)
    {
        p1 = this.listner;
        if (p1 != null) {
            p1.dialogItemCancleClick();
        }
        this.dismiss();
        return;
    }

    public synthetic void lambda$onCreate$3$PublicPopup(android.view.View p2)
    {
        p2 = this.listner;
        if (p2 != null) {
            p2.dialogItemUpdateWeCahtClick(1);
        }
        this.dismiss();
        return;
    }

    public synthetic void lambda$onCreate$4$PublicPopup(android.view.View p2)
    {
        p2 = this.listner;
        if (p2 != null) {
            p2.dialogItemUpdateWeCahtClick(2);
        }
        this.dismiss();
        return;
    }

    protected void onCreate()
    {
        this.holder = new com.yunke.shenlanvoice.weight.PublicPopup$PublicViewHolder(this);
        if (android.text.TextUtils.isEmpty(this.title)) {
            this.holder.mTvTitle.setVisibility(8);
        } else {
            this.holder.mTvTitle.setVisibility(0);
            this.holder.mTvTitle.setText(android.text.Html.fromHtml(this.title));
            if (this.title.equals("外呼失败")) {
                this.timer.start();
            }
        }
        String v3_5;
        if (!this.isHiddenContent) {
            v3_5 = 0;
        } else {
            v3_5 = 8;
        }
        this.holder.mTvContent.setVisibility(v3_5);
        if (android.text.TextUtils.isEmpty(this.content)) {
            this.holder.mTvContent.setVisibility(8);
        } else {
            this.holder.mTvContent.setVisibility(0);
        }
        String v3_8;
        this.holder.mTvContent.setText(this.content);
        if (!this.isVisiable) {
            v3_8 = 0;
        } else {
            v3_8 = 8;
        }
        String v3_10;
        this.holder.mLlCancel.setVisibility(v3_8);
        if (!this.isQueDing) {
            v3_10 = 0;
        } else {
            v3_10 = 8;
        }
        this.holder.mLlConfirm.setVisibility(v3_10);
        if (!android.text.TextUtils.isEmpty(this.cancelText)) {
            this.holder.mTvCancel.setText(this.cancelText);
        }
        if (!android.text.TextUtils.isEmpty(this.submitText)) {
            this.holder.mTvConfirm.setText(this.submitText);
        }
        this.holder.mLlCancel.setOnClickListener(new com.yunke.shenlanvoice.weight.PublicPopup$$ExternalSyntheticLambda0(this));
        this.holder.mLlConfirm.setOnClickListener(new com.yunke.shenlanvoice.weight.PublicPopup$$ExternalSyntheticLambda1(this));
        this.setTime();
        this.llNowe = ((android.widget.LinearLayout) this.findViewById(2131230948));
        this.llWeichat = ((android.widget.LinearLayout) this.findViewById(2131230952));
        this.llWcancel = ((android.widget.TextView) this.findViewById(2131230951));
        this.tvMainWechat = ((android.widget.TextView) this.findViewById(2131231144));
        this.tvFuWechat = ((android.widget.TextView) this.findViewById(2131231140));
        if ((!android.text.TextUtils.isEmpty(this.title)) && (this.title.contains("为确保同步的顺利进行"))) {
            this.llWeichat.setVisibility(0);
            this.llNowe.setVisibility(8);
            this.llWcancel.setOnClickListener(new com.yunke.shenlanvoice.weight.PublicPopup$$ExternalSyntheticLambda2(this));
            this.tvMainWechat.setOnClickListener(new com.yunke.shenlanvoice.weight.PublicPopup$$ExternalSyntheticLambda3(this));
            this.tvFuWechat.setOnClickListener(new com.yunke.shenlanvoice.weight.PublicPopup$$ExternalSyntheticLambda4(this));
        }
        return;
    }

    protected void onDismiss()
    {
        super.onDismiss();
        com.yunke.shenlanvoice.weight.PublicPopup$DialogClickListner v0 = this.listner;
        if (v0 != null) {
            v0.dialogItemCancleClick();
        }
        return;
    }

    public com.yunke.shenlanvoice.weight.PublicPopup setCancelGone(boolean p1)
    {
        this.isVisiable = p1;
        return this;
    }

    public com.yunke.shenlanvoice.weight.PublicPopup setCancelText(String p1)
    {
        this.cancelText = p1;
        return this;
    }

    public com.yunke.shenlanvoice.weight.PublicPopup setComGone(boolean p1)
    {
        this.isQueDing = p1;
        return this;
    }

    public com.yunke.shenlanvoice.weight.PublicPopup setContent(String p1)
    {
        this.content = p1;
        return this;
    }

    public com.yunke.shenlanvoice.weight.PublicPopup setHiddenContent(boolean p1)
    {
        this.isHiddenContent = p1;
        return this;
    }

    public com.yunke.shenlanvoice.weight.PublicPopup setListner(com.yunke.shenlanvoice.weight.PublicPopup$DialogClickListner p1)
    {
        this.listner = p1;
        return this;
    }

    public com.yunke.shenlanvoice.weight.PublicPopup setSubmitText(String p1)
    {
        this.submitText = p1;
        return this;
    }

    void setTime()
    {
        com.yunke.shenlanvoice.weight.PublicPopup$1 v6 = new com.yunke.shenlanvoice.weight.PublicPopup$1;
        v6(this, 5000, 1000);
        this.timer = v6;
        return;
    }

    public com.yunke.shenlanvoice.weight.PublicPopup setTitle(String p1)
    {
        this.title = p1;
        return this;
    }

    public void showPublicPop()
    {
        com.lxj.xpopup.enums.PopupAnimation v1_0 = new String[1];
        v1_0[0] = new StringBuilder().append("打印下弹框").append(this.getClass().getSimpleName()).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v1_0);
        new com.lxj.xpopup.XPopup$Builder(this.getContext()).dismissOnTouchOutside(Boolean.valueOf(1)).autoOpenSoftInput(Boolean.valueOf(0)).popupAnimation(com.lxj.xpopup.enums.PopupAnimation.ScaleAlphaFromCenter).asCustom(this).show();
        return;
    }
}
