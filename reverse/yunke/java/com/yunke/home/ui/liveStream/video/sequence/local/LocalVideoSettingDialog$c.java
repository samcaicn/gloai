package com.yunke.home.ui.liveStream.video.sequence.local;
public final class LocalVideoSettingDialog$c implements com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog$a {
    public final synthetic java.util.List a;
    public final synthetic com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog b;
    public final synthetic com.yunke.home.model.vo.LocalVideoKeywordVO c;
    public final synthetic com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog d;
    public final synthetic int e;

    public LocalVideoSettingDialog$c(java.util.List p1, com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog p2, com.yunke.home.model.vo.LocalVideoKeywordVO p3, com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog.V(this.d).a(p2);
        return;
    }

    public void b(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "chooseList");
        String v0_2 = this.a;
        java.util.ArrayList v1_2 = p4.iterator();
        while (v1_2.hasNext()) {
            if (v0_2.contains(((com.yunke.home.model.vo.ChooseLabelVO) v1_2.next()).getName())) {
                int v3_3 = this.b.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v3_3, "关键词重复，请重新输入");
                return;
            }
        }
        String v0_1 = this.c.getKeywords();
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.p.t(p4, 10));
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            v1_1.add(((com.yunke.home.model.vo.ChooseLabelVO) v4_1.next()).getName());
        }
        v0_1.addAll(v1_1);
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v4_3 = com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog.T(this.d);
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        v4_3.rvKeyword.c(this.e);
        return;
    }
}
