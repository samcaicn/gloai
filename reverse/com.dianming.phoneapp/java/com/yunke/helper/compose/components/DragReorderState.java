package com.yunke.helper.compose.components;
public final class DragReorderState {
    public static final int i;
    private final androidx.compose.foundation.lazy.LazyListState a;
    private final androidx.compose.runtime.MutableState b;
    private final androidx.compose.runtime.MutableState c;
    private kotlin.jvm.functions.Function0 d;
    private kotlin.jvm.functions.Function2 e;
    private kotlin.jvm.functions.Function1 f;
    private float g;
    private kotlinx.coroutines.CoroutineScope h;

    static DragReorderState()
    {
        return;
    }

    public DragReorderState(androidx.compose.foundation.lazy.LazyListState p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "listState");
        this.a = p3;
        this.b = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(-1), 0, 2, 0);
        this.c = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Float.valueOf(0), 0, 2, 0);
        this.d = com.yunke.helper.compose.components.DragReorderState$a.a;
        this.e = com.yunke.helper.compose.components.DragReorderState$c.a;
        this.f = com.yunke.helper.compose.components.DragReorderState$b.a;
        this.g = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
        return;
    }

    public final int a()
    {
        return ((Number) this.b.getValue()).intValue();
    }

    public final float b()
    {
        return ((Number) this.c.getValue()).floatValue();
    }

    public final kotlin.jvm.functions.Function0 c()
    {
        return this.d;
    }

    public final androidx.compose.foundation.lazy.LazyListState d()
    {
        return this.a;
    }

    public final kotlin.jvm.functions.Function1 e()
    {
        return this.f;
    }

    public final kotlin.jvm.functions.Function2 f()
    {
        return this.e;
    }

    public final float g()
    {
        return this.g;
    }

    public final kotlinx.coroutines.CoroutineScope h()
    {
        return this.h;
    }

    public final void i(int p2)
    {
        this.b.setValue(Integer.valueOf(p2));
        return;
    }

    public final void j(float p2)
    {
        this.c.setValue(Float.valueOf(p2));
        return;
    }

    public final void k(kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    public final void l(kotlin.jvm.functions.Function1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final void m(kotlin.jvm.functions.Function2 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final void n(float p1)
    {
        this.g = p1;
        return;
    }

    public final void o(kotlinx.coroutines.CoroutineScope p1)
    {
        this.h = p1;
        return;
    }
}
