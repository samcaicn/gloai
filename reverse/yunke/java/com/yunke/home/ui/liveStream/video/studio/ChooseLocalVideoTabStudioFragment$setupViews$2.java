package com.yunke.home.ui.liveStream.video.studio;
final class ChooseLocalVideoTabStudioFragment$setupViews$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment this$0;

    public ChooseLocalVideoTabStudioFragment$setupViews$2(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "it");
        int v5_2 = new java.util.ArrayList();
        if (!com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment.z(this.this$0).e().isEmpty()) {
            androidx.fragment.app.FragmentActivity v0_5 = com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment.z(this.this$0).e().iterator();
            while (v0_5.hasNext()) {
                v5_2.add(((com.yunke.home.model.vo.ChooseVideoLibraryVO) v0_5.next()).getVideo());
            }
        }
        String v2_2;
        androidx.fragment.app.FragmentActivity v0_7 = this.this$0.requireActivity();
        com.yunke.home.model.response.VideoLibrary v1_2 = new android.content.Intent();
        String v2_1 = this.this$0.getArguments();
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getString("component_id");
        }
        v1_2.putExtra("component_id", v2_2);
        v1_2.putParcelableArrayListExtra("data", v5_2);
        v0_7.setResult(-1, v1_2);
        this.this$0.requireActivity().finish();
        return;
    }
}
