package com.yunke.home.ui.ttsbank.choose;
final class ChooseCloudTTSSequenceAdapter$onBindViewHolder$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter$VH $holder;
    final synthetic com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter this$0;

    public ChooseCloudTTSSequenceAdapter$onBindViewHolder$3(com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter$VH p1, com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter p2)
    {
        this.$holder = p1;
        this.this$0 = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        int v2_2 = this.$holder.getBindingAdapterPosition();
        if ((v2_2 >= 0) && (v2_2 < this.this$0.getItemCount())) {
            this.this$0.removeAt(v2_2);
        }
        return;
    }
}
