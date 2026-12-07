package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic kotlin.jvm.functions.Function0 d;

    HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1$1(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final Object a(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent p1, kotlin.coroutines.Continuation p2)
    {
        if (!(p1 instanceof com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$SaveSuccess.a)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$RequestLocalPick.a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$RequestCloudPick.a)) {
                        this.d.invoke();
                    }
                } else {
                    this.c.invoke();
                }
            } else {
                this.b.invoke();
            }
        } else {
            this.a.invoke(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast) p1).d());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent) p1), p2);
    }
}
