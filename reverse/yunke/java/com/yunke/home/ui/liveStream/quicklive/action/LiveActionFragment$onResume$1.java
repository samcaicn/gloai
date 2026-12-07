package com.yunke.home.ui.liveStream.quicklive.action;
final class LiveActionFragment$onResume$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment this$0;

    public LiveActionFragment$onResume$1(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$onResume$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$onResume$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                androidx.camera.view.PreviewView v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        androidx.camera.core.CameraState$Type v4_9;
        androidx.camera.core.CameraState$Type v4_3 = com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment.i0(this.this$0);
        if (v4_3 == null) {
            v4_9 = 0;
        } else {
            androidx.camera.core.CameraState$Type v4_4 = v4_3.f();
            if (v4_4 == null) {
            } else {
                androidx.camera.core.CameraState$Type v4_5 = v4_4.getCameraInfo();
                if (v4_5 == null) {
                } else {
                    androidx.camera.core.CameraState$Type v4_6 = v4_5.getCameraState();
                    if (v4_6 == null) {
                    } else {
                        androidx.camera.core.CameraState$Type v4_8 = ((androidx.camera.core.CameraState) v4_6.getValue());
                        if (v4_8 == null) {
                        } else {
                            v4_9 = v4_8.getType();
                        }
                    }
                }
            }
        }
        if (v4_9 != androidx.camera.core.CameraState$Type.OPEN) {
            androidx.camera.core.CameraState$Type v4_11 = com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment.i0(this.this$0);
            if (v4_11 != null) {
                androidx.camera.view.PreviewView v3_5 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.this$0.getVb()).viewFinder;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "viewFinder");
                v4_11.k(v3_5);
            }
        }
        return kotlin.l.a;
    }
}
