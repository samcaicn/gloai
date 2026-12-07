package com.yunke.home.ui.script;
public final class ScriptComposeFragment$setupScriptList$3 extends androidx.recyclerview.widget.RecyclerView$OnScrollListener {
    public final synthetic com.yunke.home.ui.script.ScriptComposeFragment a;

    public ScriptComposeFragment$setupScriptList$3(com.yunke.home.ui.script.ScriptComposeFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onScrolled(androidx.recyclerview.widget.RecyclerView p1, int p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "recyclerView");
        if (p3 > 0) {
            int v1_4;
            int v1_3 = p1.getLayoutManager();
            if (!(v1_3 instanceof androidx.recyclerview.widget.LinearLayoutManager)) {
                v1_4 = 0;
            } else {
                v1_4 = ((androidx.recyclerview.widget.LinearLayoutManager) v1_3);
            }
            if ((v1_4 != 0) && (v1_4.findLastVisibleItemPosition() >= (v1_4.getItemCount() - 3))) {
                com.yunke.home.ui.script.ScriptComposeFragment.J(this.a).x();
            }
        }
        return;
    }
}
