package com.yunke.helper.assistreply.viewModel;
public final class AssistPanelViewModel extends androidx.lifecycle.ViewModel {
    public static final int d = 8;
    private final com.yunke.helper.assistreply.AssistReplyManager a;
    private final kotlinx.coroutines.flow.StateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;

    static AssistPanelViewModel()
    {
        return;
    }

    public AssistPanelViewModel(com.yunke.helper.assistreply.AssistReplyManager p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "manager");
        this.a = p2;
        this.b = p2.a0();
        this.c = p2.Z().f();
        return;
    }

    public final kotlinx.coroutines.flow.StateFlow a()
    {
        return this.c;
    }

    public final kotlinx.coroutines.flow.StateFlow b()
    {
        return this.b;
    }

    public final void c(com.yunke.helper.assistreply.model.AssistPanelIntent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "intent");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.yunke.helper.assistreply.model.AssistPanelIntent$EndClicked.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.yunke.helper.assistreply.model.AssistPanelIntent$CollapseClicked.b)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.yunke.helper.assistreply.model.AssistPanelIntent$ExpandClicked.b)) {
                    if (!(p5 instanceof com.yunke.helper.assistreply.model.AssistPanelIntent$CopyClicked)) {
                        if (!(p5 instanceof com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked)) {
                            if (!(p5 instanceof com.yunke.helper.assistreply.model.AssistPanelIntent$FillClicked)) {
                                if ((p5 instanceof com.yunke.helper.assistreply.model.AssistPanelIntent$SendClicked)) {
                                    this.a.V(((com.yunke.helper.assistreply.model.AssistPanelIntent$SendClicked) p5).d(), 1);
                                }
                                return;
                            } else {
                                this.a.V(((com.yunke.helper.assistreply.model.AssistPanelIntent$FillClicked) p5).d(), 0);
                                return;
                            }
                        } else {
                            this.a.y0(((com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked) p5).d());
                            return;
                        }
                    } else {
                        this.a.P(((com.yunke.helper.assistreply.model.AssistPanelIntent$CopyClicked) p5).e(), ((com.yunke.helper.assistreply.model.AssistPanelIntent$CopyClicked) p5).f());
                        return;
                    }
                } else {
                    this.a.E0(com.yunke.helper.assistreply.model.PanelForm.a);
                    return;
                }
            } else {
                this.a.O();
                return;
            }
        } else {
            com.yunke.helper.assistreply.AssistReplyManager.T(this.a, "panel ✕", 0, 2, 0);
            return;
        }
    }
}
