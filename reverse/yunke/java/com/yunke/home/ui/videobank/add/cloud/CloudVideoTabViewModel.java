package com.yunke.home.ui.videobank.add.cloud;
public final class CloudVideoTabViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final com.android.lib.base.utils.common.SingleLiveData e;

    public CloudVideoTabViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic Object a(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel p0, com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.model.response.VideoLibrary p2, kotlin.coroutines.c p3)
    {
        return p0.h(p1, p2, p3);
    }

    public static final synthetic Object b(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel p0, String p1, java.util.List p2, kotlin.coroutines.c p3)
    {
        return p0.j(p1, p2, p3);
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData c(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel p0)
    {
        return p0.b;
    }

    public static synthetic void m(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.l(p1);
        return;
    }

    public final void g(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$addKeyWord$1(p9, this, 0), 3, 0);
        return;
    }

    public final Object h(com.yunke.home.model.vo.TreeGroupVO p5, com.yunke.home.model.response.VideoLibrary p6, kotlin.coroutines.c p7)
    {
        Object[] v0_2;
        if (!(p7 instanceof com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$addMaterialPlatformItem$1)) {
            v0_2 = new com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$addMaterialPlatformItem$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$addMaterialPlatformItem$1) p7);
            Object v1_2 = ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$addMaterialPlatformItem$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$addMaterialPlatformItem$1) p7).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.home.view.MaterialState v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            v0_2.L$0 = p5;
            v0_2.L$1 = p6;
            v0_2.label = 1;
            v7_1 = this.o(p6, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                p6 = ((com.yunke.home.model.response.VideoLibrary) v0_2.L$1);
                p5 = ((com.yunke.home.model.vo.TreeGroupVO) v0_2.L$0);
                kotlin.e.b(v7_1);
            }
        }
        com.yunke.home.view.MaterialState v7_2 = ((com.yunke.home.view.MaterialState) v7_1);
        if (v7_2 != com.yunke.home.view.MaterialState.INIT) {
            String v6_2 = p6.getId();
            Object[] v0_4 = new StringBuilder();
            v0_4.append(v6_2);
            v0_4.append(", state:");
            v0_4.append(v7_2);
            Object[] v0_6 = new Object[0];
            timber.log.Timber.a.a(v0_4.toString(), v0_6);
            p5.addOrUpdateState(v7_2);
        }
        return kotlin.l.a;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.e;
    }

    public final Object j(String p5, java.util.List p6, kotlin.coroutines.c p7)
    {
        long v0_2;
        if (!(p7 instanceof com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getAllVideosRecursive$1)) {
            v0_2 = new com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getAllVideosRecursive$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getAllVideosRecursive$1) p7);
            Object v1_2 = ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getAllVideosRecursive$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getAllVideosRecursive$1) p7).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.home.model.response.VideoLibrary v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        long v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v7_1);
                kotlin.l v4_1 = this.n();
                v0_2.L$0 = p5;
                v0_2.L$1 = p6;
                v0_2.label = 1;
                v7_1 = v4_1.c0(p5, 1, 10000, v0_2);
                if (v7_1 != v1_1) {
                    kotlin.l v4_5 = ((com.yunke.home.model.response.PageData) v7_1).getList();
                    if (v4_5 != null) {
                        kotlin.l v4_6 = v4_5.iterator();
                        while (v4_6.hasNext()) {
                            com.yunke.home.model.response.VideoLibrary v7_10 = ((com.yunke.home.model.response.VideoLibrary) v4_6.next());
                            v7_10.setDuration((v7_10.getDuration() * ((long) 1000)));
                            p6.add(v7_10);
                        }
                    }
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.l v4_2 = new IllegalStateException;
                    v4_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_2;
                } else {
                    p6 = ((java.util.List) v0_2.L$1);
                    p5 = ((String) v0_2.L$0);
                    kotlin.e.b(v7_1);
                }
            }
        } catch (kotlin.l v4_7) {
            com.yunke.home.model.response.VideoLibrary v7_6 = new StringBuilder();
            v7_6.append("Error getting videos for group: ");
            v7_6.append(p5);
            com.yunke.home.model.response.VideoLibrary v7_8 = new Object[0];
            timber.log.Timber.a.t(v4_7, v7_6.toString(), v7_8);
        }
        return kotlin.l.a;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.d;
    }

    public final void l(java.util.List p9)
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getChooseLabelList$1(this, p9, 0), 3, 0);
        return;
    }

    public final com.yunke.home.data.HomeRepository n()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final Object o(com.yunke.home.model.response.VideoLibrary p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getState$2(p3, 0), p4);
    }

    public final androidx.lifecycle.LiveData p()
    {
        return this.b;
    }

    public final void q(String p8, int p9, String p10)
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getVideoListByGroupId$1(this, p8, p10, 0), 3, 0);
        return;
    }

    public final void r(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "keyword");
        this.q(0, 1, p3);
        return;
    }
}
