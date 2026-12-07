package com.yunke.home.ui.script;
public final class ScriptComposeGoodsAdapter$a extends androidx.recyclerview.widget.DiffUtil$ItemCallback {
    public static final com.yunke.home.ui.script.ScriptComposeGoodsAdapter$a a;

    static ScriptComposeGoodsAdapter$a()
    {
        com.yunke.home.ui.script.ScriptComposeGoodsAdapter$a.a = new com.yunke.home.ui.script.ScriptComposeGoodsAdapter$a();
        return;
    }

    private ScriptComposeGoodsAdapter$a()
    {
        return;
    }

    public boolean a(com.yunke.home.model.response.GoodsBean p1, com.yunke.home.model.response.GoodsBean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "a");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "b");
        return kotlin.jvm.internal.Intrinsics.areEqual(p1, p2);
    }

    public bridge synthetic boolean areContentsTheSame(Object p1, Object p2)
    {
        return this.a(((com.yunke.home.model.response.GoodsBean) p1), ((com.yunke.home.model.response.GoodsBean) p2));
    }

    public bridge synthetic boolean areItemsTheSame(Object p1, Object p2)
    {
        return this.b(((com.yunke.home.model.response.GoodsBean) p1), ((com.yunke.home.model.response.GoodsBean) p2));
    }

    public boolean b(com.yunke.home.model.response.GoodsBean p3, com.yunke.home.model.response.GoodsBean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "a");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "b");
        if (p3.getId() != p4.getId()) {
            return 0;
        } else {
            return 1;
        }
    }
}
