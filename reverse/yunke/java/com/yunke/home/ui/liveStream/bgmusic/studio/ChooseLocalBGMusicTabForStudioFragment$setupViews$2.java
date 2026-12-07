package com.yunke.home.ui.liveStream.bgmusic.studio;
final class ChooseLocalBGMusicTabForStudioFragment$setupViews$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment this$0;

    public ChooseLocalBGMusicTabForStudioFragment$setupViews$2(com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment p1)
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

    public final void invoke(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        int v4_2 = new java.util.ArrayList();
        if (!com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.z(this.this$0).c().isEmpty()) {
            androidx.fragment.app.FragmentActivity v0_5 = com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.z(this.this$0).c().iterator();
            while (v0_5.hasNext()) {
                v4_2.add(((com.yunke.home.model.vo.ChooseAudioLibraryVO) v0_5.next()).getVideo());
            }
        }
        androidx.fragment.app.FragmentActivity v0_7 = this.this$0.requireActivity();
        com.yunke.home.model.response.AudioLibrary v1_2 = new android.content.Intent();
        v1_2.putParcelableArrayListExtra("data", v4_2);
        v0_7.setResult(-1, v1_2);
        this.this$0.requireActivity().finish();
        return;
    }
}
