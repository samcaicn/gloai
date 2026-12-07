package com.yunke.helper.assistreply;
final class AssistOverlayCoordinator$a$a implements kotlinx.coroutines.flow.FlowCollector {
    public static final com.yunke.helper.assistreply.AssistOverlayCoordinator$a$a a;

    static AssistOverlayCoordinator$a$a()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator$a$a.a = new com.yunke.helper.assistreply.AssistOverlayCoordinator$a$a();
        return;
    }

    AssistOverlayCoordinator$a$a()
    {
        return;
    }

    public final Object a(com.yunke.helper.assistreply.model.AssistUiState p2, kotlin.coroutines.Continuation p3)
    {
        if (!com.yunke.helper.assistreply.AssistReplyManager.a.Y().contains(p2.k())) {
            String v2_2 = ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest) com.yunke.helper.assistreply.AssistOverlayCoordinator.i().getValue());
            if ((v2_2 != null) && ((v2_2.b()) && (v2_2.d() == com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.b))) {
                com.yunke.helper.assistreply.AssistOverlayCoordinator.e(com.yunke.helper.assistreply.AssistOverlayCoordinator.a);
            }
            if (((Boolean) com.yunke.helper.assistreply.AssistOverlayCoordinator.h().getValue()).booleanValue()) {
                com.yunke.helper.assistreply.AssistOverlayCoordinator.h().setValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                com.yunke.util.j.d("AssistReply [OVERLAY] 让位完成：辅助回复激活，素材面板收起（列表状态保留）");
            }
            if (((Boolean) com.yunke.helper.assistreply.AssistOverlayCoordinator.g().getValue()).booleanValue()) {
                com.yunke.helper.assistreply.AssistOverlayCoordinator.g().setValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                com.yunke.helper.ui.newMain.material.match.MatchResultController.a.b();
                com.yunke.util.j.d("AssistReply [OVERLAY] 让位完成：辅助回复激活，命中浮层收起（命中集清态）");
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.assistreply.model.AssistUiState) p1), p2);
    }
}
