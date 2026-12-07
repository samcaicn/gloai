package com.yunke.helper.compose.components.pullrefresh;
public final class PullRefreshState {
    public static final int k;
    private final float a;
    private final float b;
    private final androidx.compose.runtime.MutableState c;
    private final androidx.compose.runtime.MutableState d;
    private kotlin.jvm.functions.Function0 e;
    private androidx.compose.runtime.State f;
    private kotlinx.coroutines.CoroutineScope g;
    private boolean h;
    private final androidx.compose.runtime.MutableState i;
    private final androidx.compose.ui.input.nestedscroll.NestedScrollConnection j;

    static PullRefreshState()
    {
        return;
    }

    public PullRefreshState(float p3, float p4)
    {
        this.a = p3;
        this.b = p4;
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1 v3_5 = Float.valueOf(0);
        this.c = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(v3_5, 0, 2, 0);
        this.d = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
        this.e = com.yunke.helper.compose.components.pullrefresh.PullRefreshState$b.a;
        this.i = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(v3_5, 0, 2, 0);
        this.j = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1(this);
        return;
    }

    private final void A(boolean p2)
    {
        this.d.setValue(Boolean.valueOf(p2));
        return;
    }

    public static final synthetic Object a(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0, float p1, kotlin.coroutines.Continuation p2)
    {
        return p0.k(p1, p2);
    }

    public static final synthetic float b(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0, float p1)
    {
        return p0.l(p1);
    }

    public static final synthetic float c(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0)
    {
        return p0.b;
    }

    public static final synthetic float d(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0, float p1)
    {
        return p0.t(p1);
    }

    public static final synthetic Object e(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0, float p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u(p1, p2);
    }

    public static final synthetic Object f(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v(p1);
    }

    public static final synthetic void g(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0, boolean p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void h(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0, float p1)
    {
        p0.y(p1);
        return;
    }

    public static final synthetic void i(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0, float p1)
    {
        p0.z(p1);
        return;
    }

    public static final synthetic void j(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p0, boolean p1)
    {
        p0.A(p1);
        return;
    }

    private final Object k(float p9, kotlin.coroutines.Continuation p10)
    {
        kotlin.Unit v9_1 = androidx.compose.animation.core.SuspendAnimationKt.animate$default(this.p(), p9, 0, 0, new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$a(this), p10, 12, 0);
        if (v9_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v9_1;
        }
    }

    private final float l(float p3)
    {
        return kotlin.ranges.RangesKt.coerceIn(((p3 * 1056964608) / this.a), 0, 1065353216);
    }

    private final float p()
    {
        return ((Number) this.i.getValue()).floatValue();
    }

    private final float t(float p3)
    {
        if (!this.s()) {
            float v3_3 = kotlin.ranges.RangesKt.coerceAtLeast((this.p() + p3), 0);
            float v0_2 = (v3_3 - this.p());
            this.y(v3_3);
            this.z(this.l(this.p()));
            return v0_2;
        } else {
            return 0;
        }
    }

    private final Object u(float p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState v0_2;
        if (!(p13 instanceof com.yunke.helper.compose.components.pullrefresh.PullRefreshState$c)) {
            v0_2 = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$c(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$c) p13);
            Object v1_2 = ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$c) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$c) p13).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState v0_3;
        int v13_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        float v2_0 = v0_2.e;
        Float v3_0 = 0;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            if (!this.s()) {
                if (this.p() < this.a) {
                    v0_2.a = this;
                    v0_2.b = p12;
                    v0_2.e = 1;
                    if (this.k(0, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    this.e.invoke();
                    this.A(1);
                    this.h = 1;
                    kotlinx.coroutines.CoroutineScope v5 = this.g;
                    if (v5 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(v5, 0, 0, new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$d(this, 0), 3, 0);
                    }
                }
                v0_3 = this;
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxFloat(0);
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p12 = v0_2.b;
                v0_3 = ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            }
        }
        if (v0_3.p() > 0) {
            v3_0 = p12;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxFloat(v3_0);
    }

    private final Object v(kotlin.coroutines.Continuation p3)
    {
        kotlin.Unit v3_1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e(this, 0), p3);
        if (v3_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_1;
        }
    }

    private final void y(float p2)
    {
        this.i.setValue(Float.valueOf(p2));
        return;
    }

    private final void z(float p2)
    {
        this.c.setValue(Float.valueOf(p2));
        return;
    }

    public final Object B(boolean p2, kotlin.coroutines.Continuation p3)
    {
        if (this.s() != p2) {
            this.A(p2);
            if (!this.h) {
                kotlin.Unit v2_1;
                if (p2 == null) {
                    v2_1 = 0;
                } else {
                    v2_1 = this.b;
                }
                kotlin.Unit v2_2 = this.k(v2_1, p3);
                if (v2_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v2_2;
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void C(androidx.compose.runtime.State p1)
    {
        this.f = p1;
        return;
    }

    public final kotlinx.coroutines.CoroutineScope m()
    {
        return this.g;
    }

    public final androidx.compose.ui.input.nestedscroll.NestedScrollConnection n()
    {
        return this.j;
    }

    public final kotlin.jvm.functions.Function0 o()
    {
        return this.e;
    }

    public final float q()
    {
        return ((Number) this.c.getValue()).floatValue();
    }

    public final androidx.compose.runtime.State r()
    {
        return this.f;
    }

    public final boolean s()
    {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    public final void w(kotlinx.coroutines.CoroutineScope p1)
    {
        this.g = p1;
        return;
    }

    public final void x(kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }
}
