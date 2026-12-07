package com.yunke.home.ui.timbre;
public final class SpeakListFragment$b implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.ui.timbre.SpeakListFragment a;
    public final synthetic com.yunke.api.home.model.SpeakInfo b;

    public SpeakListFragment$b(com.yunke.home.ui.timbre.SpeakListFragment p1, com.yunke.api.home.model.SpeakInfo p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        if (!kotlin.text.StringsKt__StringsKt.W(p2)) {
            com.yunke.home.ui.timbre.SpeakListFragment.J(this.a).g(this.b.getSpeakId(), p2);
            return;
        } else {
            return;
        }
    }
}
