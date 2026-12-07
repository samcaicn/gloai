package com.yunke.aioutbound.view.clue;
public final class ClueListViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public String l;
    public ih0 m;

    public ClueListViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.i = 1;
        this.j = 1;
        this.k = 1;
        return;
    }

    public static kotlin.Pair c(String p14)
    {
        if (p14 != null) {
            java.text.SimpleDateFormat v1_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
            switch (p14.hashCode()) {
                case 1528827:
                    if (p14.equals("1-5年")) {
                        String v14_4 = java.util.Calendar.getInstance();
                        v14_4.add(1, -5);
                        v14_4.set(11, 0);
                        v14_4.set(12, 0);
                        v14_4.set(13, 0);
                        String v0_4 = java.util.Calendar.getInstance();
                        v0_4.add(1, -1);
                        v0_4.set(11, 23);
                        v0_4.set(12, 59);
                        v0_4.set(13, 59);
                        return new kotlin.Pair(v1_1.format(v14_4.getTime()), v1_1.format(v0_4.getTime()));
                    } else {
                    }
                case 50359965:
                    if (p14.equals("5-10年")) {
                        String v14_24 = java.util.Calendar.getInstance();
                        v14_24.add(1, -10);
                        v14_24.set(11, 0);
                        v14_24.set(12, 0);
                        v14_24.set(13, 0);
                        String v0_1 = java.util.Calendar.getInstance();
                        v0_1.add(1, -5);
                        v0_1.set(11, 23);
                        v0_1.set(12, 59);
                        v0_1.set(13, 59);
                        return new kotlin.Pair(v1_1.format(v14_24.getTime()), v1_1.format(v0_1.getTime()));
                    } else {
                    }
                case 70714517:
                    if (p14.equals("15年以上")) {
                        String v14_20 = java.util.Calendar.getInstance();
                        v14_20.add(1, -15);
                        v14_20.set(11, 23);
                        v14_20.set(12, 59);
                        v14_20.set(13, 59);
                        return new kotlin.Pair(0, v1_1.format(v14_20.getTime()));
                    } else {
                    }
                case 618750644:
                    if (p14.equals("一年以内")) {
                        String v14_16 = java.util.Calendar.getInstance();
                        v14_16.add(1, -1);
                        v14_16.set(11, 0);
                        v14_16.set(12, 0);
                        v14_16.set(13, 0);
                        String v0_10 = java.util.Calendar.getInstance();
                        v0_10.set(11, 23);
                        v0_10.set(12, 59);
                        v0_10.set(13, 59);
                        return new kotlin.Pair(v1_1.format(v14_16.getTime()), v1_1.format(v0_10.getTime()));
                    } else {
                    }
                case 1448570914:
                    if (p14.equals("10-15年")) {
                        String v14_12 = java.util.Calendar.getInstance();
                        v14_12.add(1, -15);
                        v14_12.set(11, 0);
                        v14_12.set(12, 0);
                        v14_12.set(13, 0);
                        String v0_7 = java.util.Calendar.getInstance();
                        v0_7.add(1, -10);
                        v0_7.set(11, 23);
                        v0_7.set(12, 59);
                        v0_7.set(13, 59);
                        return new kotlin.Pair(v1_1.format(v14_12.getTime()), v1_1.format(v0_7.getTime()));
                    } else {
                    }
                default:
            }
            return new kotlin.Pair(0, 0);
        } else {
            return new kotlin.Pair(0, 0);
        }
    }

    public static kotlin.Pair d(String p11)
    {
        if (p11 != null) {
            java.text.SimpleDateFormat v1_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
            kotlin.Pair v2_8 = p11.hashCode();
            if (v2_8 == -333879131) {
                if (p11.equals("近3天解锁")) {
                    String v11_6 = java.util.Calendar.getInstance();
                    v11_6.add(6, -3);
                    v11_6.set(11, 0);
                    v11_6.set(12, 0);
                    v11_6.set(13, 0);
                    String v0_2 = java.util.Calendar.getInstance();
                    v0_2.set(11, 23);
                    v0_2.set(12, 59);
                    v0_2.set(13, 59);
                    return new kotlin.Pair(v1_1.format(v11_6.getTime()), v1_1.format(v0_2.getTime()));
                }
            } else {
                if (v2_8 == -333759967) {
                    if (p11.equals("近7天解锁")) {
                        String v11_10 = java.util.Calendar.getInstance();
                        v11_10.add(6, -7);
                        v11_10.set(11, 0);
                        v11_10.set(12, 0);
                        v11_10.set(13, 0);
                        String v0_6 = java.util.Calendar.getInstance();
                        v0_6.set(11, 23);
                        v0_6.set(12, 59);
                        v0_6.set(13, 59);
                        return new kotlin.Pair(v1_1.format(v11_10.getTime()), v1_1.format(v0_6.getTime()));
                    }
                } else {
                    if ((v2_8 == 623951709) && (p11.equals("今天解锁"))) {
                        String v11_14 = java.util.Calendar.getInstance();
                        v11_14.set(11, 0);
                        v11_14.set(12, 0);
                        v11_14.set(13, 0);
                        String v0_9 = java.util.Calendar.getInstance();
                        v0_9.set(11, 23);
                        v0_9.set(12, 59);
                        v0_9.set(13, 59);
                        return new kotlin.Pair(v1_1.format(v11_14.getTime()), v1_1.format(v0_9.getTime()));
                    }
                }
            }
            return new kotlin.Pair(0, 0);
        } else {
            return new kotlin.Pair(0, 0);
        }
    }

    public final void b()
    {
        wh0 v2_5;
        this.k = this.isRefresh();
        zh0 v1_4 = this.h;
        if (v1_4 != null) {
            v2_5 = this.j;
        } else {
            v2_5 = this.i;
        }
        int v4_2 = v2_5;
        int v5_2 = this.m;
        int v6_2 = this.l;
        wh0 v2_0 = 0;
        if (v1_4 != null) {
            if (v5_2 != 0) {
                v2_0 = v5_2.f;
            }
            zh0 v1_1 = com.yunke.aioutbound.view.clue.ClueListViewModel.d(v2_0);
            zh0 v1_3 = new zh0;
            v1_3(v4_2, v5_2, v6_2, 0, 0, ((String) v1_1.component1()), ((String) v1_1.component2()), 0);
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, v1_3, new wh0(v4_2, this, 1), 0, 0, 0, 0, 0, 124, 0);
            return;
        } else {
            if (v5_2 != 0) {
                v2_0 = v5_2.d;
            }
            zh0 v1_5 = com.yunke.aioutbound.view.clue.ClueListViewModel.c(v2_0);
            zh0 v1_7 = new yh0;
            v1_7(v4_2, v5_2, v6_2, 0, 0, ((String) v1_5.component1()), ((String) v1_5.component2()), 0);
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, v1_7, new wh0(v4_2, this, 0), 0, 0, 0, 0, 0, 124, 0);
            return;
        }
    }

    public final boolean isRefresh()
    {
        int v1_1;
        if (this.h != 0) {
            v1_1 = this.j;
        } else {
            v1_1 = this.i;
        }
        if (v1_1 != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void loadData(android.content.Context p2)
    {
        p2.getClass();
        super.loadData(p2);
        if (this.h != 0) {
            this.j = 1;
        } else {
            this.i = 1;
        }
        this.b();
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        if (this.h != 0) {
            this.j = (this.j + 1);
        } else {
            this.i = (this.i + 1);
        }
        this.b();
        return;
    }

    public final Object requestComplete(boolean p5, String p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.aioutbound.view.clue.a v0_2;
        if (!(p7 instanceof com.yunke.aioutbound.view.clue.a)) {
            v0_2 = new com.yunke.aioutbound.view.clue.a(this, p7);
        } else {
            v0_2 = ((com.yunke.aioutbound.view.clue.a) p7);
            Object v1_2 = ((com.yunke.aioutbound.view.clue.a) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.clue.a) p7).label = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (!this.k) {
                this.getLoadMoreLiveData().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
            } else {
                this.getRefreshLiveData().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
            }
            v0_2.L$0 = p6;
            v0_2.Z$0 = p5;
            v0_2.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(100, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                p5 = v0_2.Z$0;
                p6 = ((String) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        if ((p5 != null) && (this.getDismissLoading() != null)) {
            this.getDismissLoading().postValue(p6);
        }
        return kotlin.Unit.INSTANCE;
    }
}
