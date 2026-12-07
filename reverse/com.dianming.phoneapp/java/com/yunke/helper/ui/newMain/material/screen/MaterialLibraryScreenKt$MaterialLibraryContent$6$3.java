package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$6$3 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.internal.Ref$BooleanRef a;
    final synthetic kotlin.Pair b;
    final synthetic androidx.compose.foundation.lazy.LazyListState c;
    final synthetic androidx.compose.runtime.snapshots.SnapshotStateMap d;
    final synthetic kotlin.Pair e;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef f;

    MaterialLibraryScreenKt$MaterialLibraryContent$6$3(kotlin.jvm.internal.Ref$BooleanRef p1, kotlin.Pair p2, androidx.compose.foundation.lazy.LazyListState p3, androidx.compose.runtime.snapshots.SnapshotStateMap p4, kotlin.Pair p5, kotlin.jvm.internal.Ref$BooleanRef p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public final Object a(kotlin.Pair p9, kotlin.coroutines.Continuation p10)
    {
        kotlin.Pair v0_3;
        if (!(p10 instanceof com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3$emit$1)) {
            v0_3 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3$emit$1(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3$emit$1) p10);
            androidx.compose.foundation.lazy.LazyListState v1_2 = ((com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3$emit$1) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3$emit$1) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3 v9_5;
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3 v9_8;
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3$emit$1 v4 = v0_3;
        androidx.compose.runtime.snapshots.SnapshotStateMap v10_1 = v4.b;
        kotlin.Pair v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.compose.foundation.lazy.LazyListState v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            androidx.compose.runtime.snapshots.SnapshotStateMap v10_3 = ((androidx.paging.LoadState) p9.component1());
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3 v9_3 = ((Number) p9.component2()).intValue();
            if (!(v10_3 instanceof androidx.paging.LoadState$Loading)) {
                if (v9_3 <= ((Number) this.b.getFirst()).intValue()) {
                    if ((!this.a.element) || (v9_3 <= null)) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        androidx.compose.foundation.lazy.LazyListState v1_3 = this.c;
                        v4.a = this;
                        v4.d = 2;
                        if (androidx.compose.foundation.lazy.LazyListState.scrollToItem$default(v1_3, 0, 0, v4, 2, 0) != v0_1) {
                            v9_5 = this;
                            v9_5.d.remove(v9_5.e);
                            v9_5.f.element = 1;
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                } else {
                    com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3 v9_6 = this.c;
                    androidx.compose.runtime.snapshots.SnapshotStateMap v10_14 = ((Number) this.b.getFirst()).intValue();
                    androidx.compose.foundation.lazy.LazyListState v1_7 = ((Number) this.b.getSecond()).intValue();
                    v4.a = this;
                    v4.d = 1;
                    if (v9_6.scrollToItem(v10_14, v1_7, v4) != v0_1) {
                        v9_8 = this;
                        v9_8.d.remove(v9_8.e);
                        v9_8.f.element = 1;
                        return kotlin.Unit.INSTANCE;
                    }
                }
                return v0_1;
            } else {
                this.a.element = 1;
            }
        } else {
            if (v1_1 == 1) {
                v9_8 = ((com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3) v4.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v9_5 = ((com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3) v4.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((kotlin.Pair) p1), p2);
    }
}
