package com.yunke.helper.ui.poster;
public final class PosterSearchMyDesignActivity$searchPoster$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.poster.PosterSearchMyDesignActivity a;

    PosterSearchMyDesignActivity$searchPoster$1(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        super.onError(p4);
        com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter v1 = 0;
        if (com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.N(this.a) != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_2 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_2 = 0;
            }
            v4_2.getLoadMoreModule().setEnableLoadMore(1);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_5 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v4_5 != null) {
                v1 = v4_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.getLoadMoreModule().loadMoreFail();
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_9 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v4_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_9 = 0;
            }
            v4_9.setNewInstance(0);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_11 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v4_11 != null) {
                v1 = v4_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "获取海报失败"));
            return;
        }
    }

    public void netFail(retrofit2.Call p3, String p4)
    {
        super.netFail(p3, p4);
        com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter v0 = 0;
        if (com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.N(this.a) != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_2 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_2 = 0;
            }
            v3_2.getLoadMoreModule().setEnableLoadMore(1);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_5 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v3_5 != null) {
                v0 = v3_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0.getLoadMoreModule().loadMoreFail();
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_8 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v3_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_8 = 0;
            }
            v3_8.setNewInstance(0);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_11 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v3_11 != null) {
                v0 = v3_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "网络错误"));
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "body");
        com.yunke.helper.ui.poster.PosterSearchMyDesignActivity v2 = 0;
        com.chad.library.adapter.base.module.BaseLoadMoreModule v5 = 0;
        if (p8.getData() == null) {
            if (com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.N(this.a) != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_9 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                if (v8_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_9 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_9.getLoadMoreModule(), 0, 1, 0);
                return;
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_23 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                if (v8_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_23 = 0;
                }
                v8_23.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_25 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                if (v8_25 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_25 = 0;
                }
                v8_25.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "未搜到海报"));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_27 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                if (v8_27 != null) {
                    v5 = v8_27;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v5.getLoadMoreModule().setEnableLoadMore(0);
                return;
            }
        } else {
            if ((((com.yunke.common.net.entity.PosterDataEntity) p8.getData()).getPageList() == null) || (((com.yunke.common.net.entity.PosterDataEntity) p8.getData()).getPageList().size() <= 0)) {
                if (com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.N(this.a) != 1) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_32 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                    if (v8_32 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_32 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_32.getLoadMoreModule(), 0, 1, 0);
                    return;
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_35 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                    if (v8_35 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_35 = 0;
                    }
                    v8_35.setNewInstance(0);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_37 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                    if (v8_37 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_37 = 0;
                    }
                    v8_37.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "未搜到海报"));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_39 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                    if (v8_39 != null) {
                        v5 = v8_39;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v5.getLoadMoreModule().setEnableLoadMore(0);
                    return;
                }
            } else {
                if (com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.N(this.a) != 1) {
                    int v0_4 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                    if (v0_4 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_4 = 0;
                    }
                    int v1_2 = ((com.yunke.common.net.entity.PosterDataEntity) p8.getData()).getPageList();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "body.data.pageList");
                    v0_4.addData(v1_2);
                } else {
                    int v0_6 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                    if (v0_6 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_6 = 0;
                    }
                    v0_6.setNewInstance(((com.yunke.common.net.entity.PosterDataEntity) p8.getData()).getPageList());
                }
                if (com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.N(this.a) <= 1) {
                    int v0_10 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                    if (v0_10 != 0) {
                        v5 = v0_10;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    int v0_11 = v5.getLoadMoreModule();
                    if (((com.yunke.common.net.entity.PosterDataEntity) p8.getData()).getPageList().size() >= com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.O(this.a)) {
                        v2 = 1;
                    }
                    v0_11.setEnableLoadMore(v2);
                } else {
                    int v0_13 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                    if (v0_13 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_13 = 0;
                    }
                    v0_13.getLoadMoreModule().setEnableLoadMore(1);
                    if (((com.yunke.common.net.entity.PosterDataEntity) p8.getData()).getPageList().size() >= com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.O(this.a)) {
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v8_15 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                        if (v8_15 != null) {
                            v5 = v8_15;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        v5.getLoadMoreModule().loadMoreComplete();
                    } else {
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v8_18 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
                        if (v8_18 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v8_18 = 0;
                        }
                        com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_18.getLoadMoreModule(), 0, 1, 0);
                    }
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_20 = this.a;
                com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.R(v8_20, (com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.N(v8_20) + 1));
                return;
            }
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
