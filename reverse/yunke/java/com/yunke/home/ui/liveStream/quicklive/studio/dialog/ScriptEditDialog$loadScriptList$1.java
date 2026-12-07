package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class ScriptEditDialog$loadScriptList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.data.StudioRepository $repository;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog this$0;

    public ScriptEditDialog$loadScriptList$1(com.yunke.home.data.StudioRepository p1, com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p2, kotlin.coroutines.c p3)
    {
        this.$repository = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$loadScriptList$1(this.$repository, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$loadScriptList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        android.widget.TextView v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        int v3 = 1;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p6);
                boolean v6_6 = this.$repository;
                String v1_0 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.Z(this.this$0);
                this.label = 1;
                p6 = v6_6.m(v1_0, this);
                if (p6 != v0_0) {
                    android.widget.TextView v0_1;
                    if (((java.util.List) p6) != null) {
                        v0_1 = ((java.util.List) p6);
                    } else {
                        v0_1 = kotlin.collections.o.j();
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.f0(this.this$0, v0_1);
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.b0(this.this$0).b(v0_1);
                    if (v0_1.isEmpty()) {
                        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.d0(this.this$0, -1);
                        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.e0(this.this$0, -1);
                        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.b0(this.this$0).B(-1, -1);
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.a0(this.this$0).E(v0_1.size());
                    android.widget.TextView v0_4 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.S(this.this$0);
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_4 = 0;
                    }
                    android.widget.TextView v0_6 = v0_4.tvBtn;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "tvBtn");
                    if (((java.util.List) p6) != null) {
                        if (!((java.util.List) p6).isEmpty()) {
                            v3 = 0;
                        } else {
                        }
                    }
                    x.c.s(v0_6, v3);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (Exception) {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.a0(this.this$0).E(0);
            kotlin.l v5_3 = this.this$0.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v5_3, "加载剧本列表失败");
        }
        return kotlin.l.a;
    }
}
