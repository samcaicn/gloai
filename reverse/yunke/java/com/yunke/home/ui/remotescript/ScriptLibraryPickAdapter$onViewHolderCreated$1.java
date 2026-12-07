package com.yunke.home.ui.remotescript;
final class ScriptLibraryPickAdapter$onViewHolderCreated$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder $viewHolder;
    final synthetic com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter this$0;

    public ScriptLibraryPickAdapter$onViewHolderCreated$1(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter p2)
    {
        this.$viewHolder = p1;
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
        com.yunke.home.model.response.ScriptLibrary v2_3 = this.$viewHolder.getBindingAdapterPosition();
        if (v2_3 != -1) {
            com.yunke.home.model.response.ScriptLibrary v2_1 = ((com.yunke.home.model.response.ScriptLibrary) this.this$0.getItem(v2_3));
            if (v2_1 != null) {
                com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter.v(this.this$0).invoke(v2_1);
            }
        }
        return;
    }
}
