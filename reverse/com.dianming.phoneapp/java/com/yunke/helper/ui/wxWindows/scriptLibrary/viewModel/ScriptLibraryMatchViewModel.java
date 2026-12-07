package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryMatchViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int i = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final com.yunke.helper.utils.MutableLiveDataStatus e;
    private final androidx.lifecycle.MutableLiveData f;
    private int g;
    private int h;

    static ScriptLibraryMatchViewModel()
    {
        return;
    }

    public ScriptLibraryMatchViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.f = new androidx.lifecycle.MutableLiveData(Integer.valueOf(0));
        this.g = 1;
        this.h = 10;
        return;
    }

    public static synthetic void h(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.g(p1);
        return;
    }

    public final void a(com.yunke.common.net.entity.ScriptLibraryEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        if (!android.text.TextUtils.isEmpty(p2.getId())) {
            this.e.setValue(p2);
            com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel$deleteScript$1 v0_1 = new com.yunke.common.net.entity.StringIdEntity();
            v0_1.setId(p2.getId());
            com.yunke.common.net.d.witchNewWxz().j2(v0_1).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel$deleteScript$1(this));
            return;
        } else {
            return;
        }
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus b()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.c;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.b;
    }

    public void extras(android.os.Bundle p4)
    {
        super.extras(p4);
        if (p4 != null) {
            androidx.lifecycle.MutableLiveData v0_1 = p4.getString("data", "");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "string");
            this.j(v0_1);
            this.f.setValue(Integer.valueOf(p4.getInt("platform", 0)));
        }
        return;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.f;
    }

    public final void g(boolean p3)
    {
        if (p3 == null) {
            this.g = (this.g + 1);
        } else {
            this.g = 1;
        }
        com.yunke.common.net.d.witchNewWxz().h2(new com.yunke.common.net.request.ScriptLibraryBody().setPageNum(this.g).setPageSize(this.h).ids(((java.util.List) this.c.getValue()))).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel$getScriptList$1(this));
        return;
    }

    public final int getPageNum()
    {
        return this.g;
    }

    public final int getPageSize()
    {
        return this.h;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus i()
    {
        return this.a;
    }

    public final void j(String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "stringExtra");
        if (p13.length() != 0) {
            java.util.List v3_3;
            int v13_2 = ((java.util.List) new com.google.gson.Gson().fromJson(p13, new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel$initWindowData$type$1().getType()));
            androidx.lifecycle.MutableLiveData v0_1 = this.c;
            java.util.List v2 = 0;
            if (v13_2 == 0) {
                v3_3 = 0;
            } else {
                java.util.List v3_1 = new java.util.ArrayList();
                java.util.List v4_0 = v13_2.iterator();
                while (v4_0.hasNext()) {
                    java.util.List v5_4;
                    String[] v6_1 = ((com.yunke.repository.db.table.MsgKeywordModel) v4_0.next()).getScriptLibraryId();
                    if (v6_1 == null) {
                        v5_4 = 0;
                    } else {
                        v5_4 = kotlin.text.StringsKt.split$default(v6_1, new String[] {","}), 0, 0, 6, 0);
                    }
                    if (v5_4 == null) {
                        v5_4 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    kotlin.collections.CollectionsKt.addAll(v3_1, v5_4);
                }
                java.util.List v3_2 = kotlin.collections.CollectionsKt.distinct(v3_1);
                if (v3_2 == null) {
                } else {
                    v3_3 = kotlin.collections.CollectionsKt.sorted(v3_2);
                }
            }
            v0_1.setValue(v3_3);
            androidx.lifecycle.MutableLiveData v0_3 = this.b;
            if (v13_2 != 0) {
                java.util.List v3_5 = new java.util.ArrayList();
                int v13_3 = v13_2.iterator();
                while (v13_3.hasNext()) {
                    java.util.List v4_4;
                    java.util.List v5_1 = ((com.yunke.repository.db.table.MsgKeywordModel) v13_3.next()).getKeyword();
                    if (v5_1 == null) {
                        v4_4 = 0;
                    } else {
                        v4_4 = kotlin.text.StringsKt.split$default(v5_1, new String[] {","}), 0, 0, 6, 0);
                    }
                    if (v4_4 == null) {
                        v4_4 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    kotlin.collections.CollectionsKt.addAll(v3_5, v4_4);
                }
                int v13_4 = kotlin.collections.CollectionsKt.distinct(v3_5);
                if (v13_4 != 0) {
                    v2 = kotlin.collections.CollectionsKt.sorted(v13_4);
                }
            }
            v0_3.setValue(v2);
            int v13_7 = ((java.util.Collection) this.b.getValue());
            if ((v13_7 != 0) && (!v13_7.isEmpty())) {
                this.g(1);
            }
            return;
        } else {
            return;
        }
    }

    public final void setPageNum(int p1)
    {
        this.g = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.h = p1;
        return;
    }
}
