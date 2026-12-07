package com.yunke.home.ui.liveStream.paster.chooseremote.sequence;
final class ChoosePasterLayerSequenceSettingDialogFragment$onCreate$5$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment this$0;

    public ChoosePasterLayerSequenceSettingDialogFragment$onCreate$5$1(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$onCreate$5$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$onCreate$5$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            java.util.Collections.shuffle(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment.T(this.this$0));
            com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment.S(this.this$0).notifyDataSetChanged();
            return kotlin.l.a;
        }
    }
}
