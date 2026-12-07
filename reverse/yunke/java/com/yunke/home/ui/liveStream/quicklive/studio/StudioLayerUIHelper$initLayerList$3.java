package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLayerUIHelper$initLayerList$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper this$0;

    public StudioLayerUIHelper$initLayerList$3(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p5)
    {
        String v1_1 = p5.size();
        Object[] v2_3 = new StringBuilder();
        v2_3.append("组件列表变化（添加/删除），共");
        v2_3.append(v1_1);
        v2_3.append("个组件");
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.a(v2_3.toString(), v2_1);
        if (p5.size() != com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.q(this.this$0).getItemCount()) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.x(this.this$0, 1);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.F(this.this$0);
        }
        return;
    }
}
