package com.yunke.helper.compose.components.pullrefresh;
public final class PullRefreshState$nestedScrollConnection$1 implements androidx.compose.ui.input.nestedscroll.NestedScrollConnection {
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState a;

    PullRefreshState$nestedScrollConnection$1(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p1)
    {
        this.a = p1;
        return;
    }

    public long onPostScroll-DzOQY0M(long p1, long p3, int p5)
    {
        if ((!androidx.compose.ui.input.nestedscroll.NestedScrollSource.equals-impl0(p5, androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.getDrag-WNlRxjI())) || (androidx.compose.ui.geometry.Offset.getY-impl(p3) <= 0)) {
            return androidx.compose.ui.geometry.Offset.Companion.getZero-F1C5BW0();
        } else {
            return androidx.compose.ui.geometry.OffsetKt.Offset(0, com.yunke.helper.compose.components.pullrefresh.PullRefreshState.d(this.a, androidx.compose.ui.geometry.Offset.getY-impl(p3)));
        }
    }

    public Object onPreFling-QWom1Mo(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1$a v0_2;
        if (!(p7 instanceof com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1$a)) {
            v0_2 = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1$a) p7);
            Object v1_2 = ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1$a) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1$a) p7).d = (v1_2 - -2147483648);
            }
        }
        androidx.compose.ui.unit.Velocity v5_2;
        Number v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Number v7_2 = this.a;
            androidx.compose.ui.unit.Velocity v5_1 = androidx.compose.ui.unit.Velocity.getY-impl(p5);
            v0_2.a = 0;
            v0_2.d = 1;
            v7_1 = com.yunke.helper.compose.components.pullrefresh.PullRefreshState.e(v7_2, v5_1, v0_2);
            if (v7_1 != v1_1) {
                v5_2 = 0;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v5_2 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return androidx.compose.ui.unit.Velocity.box-impl(androidx.compose.ui.unit.VelocityKt.Velocity(v5_2, ((Number) v7_1).floatValue()));
    }

    public long onPreScroll-OzD1aCk(long p2, int p4)
    {
        if ((!androidx.compose.ui.input.nestedscroll.NestedScrollSource.equals-impl0(p4, androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.getDrag-WNlRxjI())) || (androidx.compose.ui.geometry.Offset.getY-impl(p2) >= 0)) {
            return androidx.compose.ui.geometry.Offset.Companion.getZero-F1C5BW0();
        } else {
            return androidx.compose.ui.geometry.OffsetKt.Offset(0, com.yunke.helper.compose.components.pullrefresh.PullRefreshState.d(this.a, androidx.compose.ui.geometry.Offset.getY-impl(p2)));
        }
    }
}
