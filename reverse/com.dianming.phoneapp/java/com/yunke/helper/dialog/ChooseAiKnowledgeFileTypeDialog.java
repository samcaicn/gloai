package com.yunke.helper.dialog;
public final class ChooseAiKnowledgeFileTypeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int y = 8;
    private com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog$OnClickListener w;
    private final int x;

    static ChooseAiKnowledgeFileTypeDialog()
    {
        return;
    }

    public ChooseAiKnowledgeFileTypeDialog(android.content.Context p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.x = p3;
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog.Z(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog.Y(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog.a0(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p1.x != 2) {
            com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog$OnClickListener v2_3 = p1.w;
            if (v2_3 != null) {
                v2_3.a("1");
            }
            p1.t();
            return;
        } else {
            com.yunke.common.util.a.b(p1.getContext(), "本地知识库和云端支持库暂不支持同时使用");
            return;
        }
    }

    private static final void Z(com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p1.x != 1) {
            com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog$OnClickListener v2_3 = p1.w;
            if (v2_3 != null) {
                v2_3.a("2");
            }
            p1.t();
            return;
        } else {
            com.yunke.common.util.a.b(p1.getContext(), "本地知识库和云端支持库暂不支持同时使用");
            return;
        }
    }

    private static final void a0(com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362205)).setOnClickListener(new com.yunke.helper.dialog.f0(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362207)).setOnClickListener(new com.yunke.helper.dialog.g0(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.dialog.h0(this));
        return;
    }

    public final com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog b0(com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559093;
    }
}
