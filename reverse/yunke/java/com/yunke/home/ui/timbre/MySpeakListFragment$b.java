package com.yunke.home.ui.timbre;
public final class MySpeakListFragment$b implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.ui.timbre.MySpeakListFragment a;
    public final synthetic com.yunke.api.home.model.SpeakInfo b;

    public MySpeakListFragment$b(com.yunke.home.ui.timbre.MySpeakListFragment p1, com.yunke.api.home.model.SpeakInfo p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        if (!kotlin.text.StringsKt__StringsKt.W(p2)) {
            com.yunke.home.ui.timbre.MySpeakListFragment.B(this.a).g(this.b.getSpeakId(), p2);
            return;
        } else {
            return;
        }
    }
}
