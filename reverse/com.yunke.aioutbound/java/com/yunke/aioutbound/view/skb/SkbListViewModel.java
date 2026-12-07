package com.yunke.aioutbound.view.skb;
public final class SkbListViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public java.util.List h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public String m;
    public ab4 n;

    public SkbListViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = kotlin.collections.CollectionsKt.emptyList();
        this.j = 1;
        this.k = 1;
        this.l = 1;
        return;
    }

    public static kotlin.Pair c(String p8)
    {
        if (p8 != null) {
            java.text.SimpleDateFormat v1_1 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
            switch (p8.hashCode()) {
                case 1528827:
                    if (p8.equals("1-5年")) {
                        String v8_24 = java.util.Calendar.getInstance();
                        v8_24.add(1, -5);
                        String v0_12 = java.util.Calendar.getInstance();
                        v0_12.add(1, -1);
                        return new kotlin.Pair(v1_1.format(v8_24.getTime()), v1_1.format(v0_12.getTime()));
                    } else {
                    }
                case 50359965:
                    if (p8.equals("5-10年")) {
                        String v8_20 = java.util.Calendar.getInstance();
                        v8_20.add(1, -10);
                        String v0_9 = java.util.Calendar.getInstance();
                        v0_9.add(1, -5);
                        return new kotlin.Pair(v1_1.format(v8_20.getTime()), v1_1.format(v0_9.getTime()));
                    } else {
                    }
                case 70714517:
                    if (p8.equals("15年以上")) {
                        String v8_16 = java.util.Calendar.getInstance();
                        v8_16.add(1, -15);
                        return new kotlin.Pair(0, v1_1.format(v8_16.getTime()));
                    } else {
                    }
                case 618750644:
                    if (p8.equals("一年以内")) {
                        String v8_12 = java.util.Calendar.getInstance();
                        v8_12.add(1, -1);
                        return new kotlin.Pair(v1_1.format(v8_12.getTime()), v1_1.format(java.util.Calendar.getInstance().getTime()));
                    } else {
                    }
                case 1448570914:
                    if (p8.equals("10-15年")) {
                        String v8_8 = java.util.Calendar.getInstance();
                        v8_8.add(1, -15);
                        String v0_3 = java.util.Calendar.getInstance();
                        v0_3.add(1, -10);
                        return new kotlin.Pair(v1_1.format(v8_8.getTime()), v1_1.format(v0_3.getTime()));
                    } else {
                    }
                default:
            }
            return new kotlin.Pair(0, 0);
        } else {
            return new kotlin.Pair(0, 0);
        }
    }

    public static kotlin.Pair d(String p6)
    {
        if (p6 != null) {
            java.util.ArrayList v1_3 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
            switch (p6.hashCode()) {
                case 648095:
                    if (p6.equals("今天")) {
                        Object v6_23 = java.util.Calendar.getInstance();
                        return new kotlin.Pair(v1_3.format(v6_23.getTime()), v1_3.format(v6_23.getTime()));
                    } else {
                    }
                case 35405543:
                    if (p6.equals("近3天")) {
                        Object v6_20 = java.util.Calendar.getInstance();
                        v6_20.add(6, -3);
                        return new kotlin.Pair(v1_3.format(v6_20.getTime()), v1_3.format(java.util.Calendar.getInstance().getTime()));
                    } else {
                    }
                case 35405667:
                    if (p6.equals("近7天")) {
                        Object v6_17 = java.util.Calendar.getInstance();
                        v6_17.add(6, -7);
                        return new kotlin.Pair(v1_3.format(v6_17.getTime()), v1_3.format(java.util.Calendar.getInstance().getTime()));
                    } else {
                    }
                case 1096888571:
                    if (p6.equals("近30天")) {
                        Object v6_14 = java.util.Calendar.getInstance();
                        v6_14.add(6, -30);
                        return new kotlin.Pair(v1_3.format(v6_14.getTime()), v1_3.format(java.util.Calendar.getInstance().getTime()));
                    } else {
                    }
                default:
            }
            if (!kotlin.text.StringsKt.q(p6, "~")) {
                return new kotlin.Pair(0, 0);
            } else {
                Object v6_2 = ((Iterable) kotlin.text.StringsKt.S(p6, new String[] {"~"}), 0, 6));
                java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v6_2));
                Object v6_3 = v6_2.iterator();
                while (v6_3.hasNext()) {
                    v1_1.add(kotlin.text.StringsKt.trim(((String) v6_3.next())).toString());
                }
                if ((v1_1.size() != 2) || ((!new kotlin.text.Regex("\\d{4}-\\d{2}-\\d{2}").matches(((CharSequence) v1_1.get(0)))) || (!new kotlin.text.Regex("\\d{4}-\\d{2}-\\d{2}").matches(((CharSequence) v1_1.get(1)))))) {
                    return new kotlin.Pair(0, 0);
                } else {
                    return new kotlin.Pair(v1_1.get(0), v1_1.get(1));
                }
            }
        } else {
            return new kotlin.Pair(0, 0);
        }
    }

    public final void b()
    {
        jb4 v2_5;
        this.l = this.isRefresh();
        lb4 v1_4 = this.i;
        if (v1_4 != null) {
            v2_5 = this.k;
        } else {
            v2_5 = this.j;
        }
        jb4 v2_0;
        int v4_1 = v2_5;
        int v5_1 = this.n;
        if (v5_1 == 0) {
            v2_0 = this.m;
        } else {
            v2_0 = v5_1.a;
            if (v2_0 == null) {
            }
        }
        int v6_0 = v2_0;
        jb4 v2_1 = 0;
        if (v1_4 != null) {
            if (v5_1 != 0) {
                v2_1 = v5_1.e;
            }
            lb4 v1_1 = com.yunke.aioutbound.view.skb.SkbListViewModel.d(v2_1);
            lb4 v1_3 = new mb4;
            v1_3(v4_1, v5_1, ((String) v1_1.component1()), ((String) v1_1.component2()), 0);
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, v1_3, new jb4(v4_1, this, 1), 0, 0, 0, 0, 0, 124, 0);
            return;
        } else {
            lb4 v1_5;
            if (v5_1 == 0) {
                v1_5 = 0;
            } else {
                v1_5 = v5_1.f;
            }
            lb4 v1_6 = com.yunke.aioutbound.view.skb.SkbListViewModel.c(v1_5);
            int v9_2 = ((String) v1_6.component1());
            String v10_1 = ((String) v1_6.component2());
            if (v5_1 != 0) {
                v2_1 = v5_1.e;
            }
            lb4 v1_8 = com.yunke.aioutbound.view.skb.SkbListViewModel.d(v2_1);
            lb4 v1_10 = new lb4;
            v1_10(v4_1, v5_1, v6_0, ((String) v1_8.component1()), ((String) v1_8.component2()), v9_2, v10_1, 0);
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, v1_10, new jb4(v4_1, this, 0), 0, 0, 0, 0, 0, 124, 0);
            return;
        }
    }

    public final boolean isRefresh()
    {
        int v1_1;
        if (this.i != 0) {
            v1_1 = this.k;
        } else {
            v1_1 = this.j;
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
        if (this.i != 0) {
            this.k = 1;
        } else {
            this.j = 1;
        }
        this.b();
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        if (this.i != 0) {
            this.k = (this.k + 1);
        } else {
            this.j = (this.j + 1);
        }
        this.b();
        return;
    }

    public final Object requestComplete(boolean p5, String p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.aioutbound.view.skb.a v0_2;
        if (!(p7 instanceof com.yunke.aioutbound.view.skb.a)) {
            v0_2 = new com.yunke.aioutbound.view.skb.a(this, p7);
        } else {
            v0_2 = ((com.yunke.aioutbound.view.skb.a) p7);
            Object v1_2 = ((com.yunke.aioutbound.view.skb.a) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.skb.a) p7).label = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (!this.l) {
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
