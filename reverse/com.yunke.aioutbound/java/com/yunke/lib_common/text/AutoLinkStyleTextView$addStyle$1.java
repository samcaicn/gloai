package com.yunke.lib_common.text;
public final class AutoLinkStyleTextView$addStyle$1 extends android.text.style.ClickableSpan {
    final synthetic int $i;
    final synthetic com.yunke.lib_common.text.AutoLinkStyleTextView this$0;

    public AutoLinkStyleTextView$addStyle$1(com.yunke.lib_common.text.AutoLinkStyleTextView p1, int p2)
    {
        this.this$0 = p1;
        this.$i = p2;
        return;
    }

    public void onClick(android.view.View p1)
    {
        p1.getClass();
        com.yunke.lib_common.text.AutoLinkStyleTextView$OnClickCallBackListener v1_2 = com.yunke.lib_common.text.AutoLinkStyleTextView.access$getClickCallBackListener$p(this.this$0);
        if (v1_2 != null) {
            v1_2.onClick(this.$i);
        }
        return;
    }

    public void updateDrawState(android.text.TextPaint p1)
    {
        p1.getClass();
        super.updateDrawState(p1);
        p1.setColor(com.yunke.lib_common.text.AutoLinkStyleTextView.access$getTextValueColor$p(this.this$0));
        p1.setUnderlineText(0);
        return;
    }
}
