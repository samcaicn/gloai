package com.yunke.home.ui.script;
public final class ScriptComposeMoreDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final j4.a w;

    public ScriptComposeMoreDialog(android.content.Context p2, j4.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onDelete");
        super(p2);
        super.w = p3;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.script.ScriptComposeMoreDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.script.ScriptComposeMoreDialog.O(p0, p1);
        return;
    }

    public static final void O(com.yunke.home.ui.script.ScriptComposeMoreDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        p0.w.invoke();
        return;
    }

    public void D()
    {
        super.D();
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_delete)).setOnClickListener(new com.yunke.home.ui.script.o(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_script_compose_more;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
