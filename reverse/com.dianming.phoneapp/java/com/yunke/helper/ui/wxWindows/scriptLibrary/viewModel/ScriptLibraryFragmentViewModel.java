package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryFragmentViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int f = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private final com.yunke.helper.utils.MutableLiveDataStatus b;
    private int c;
    private int d;
    private int e;

    static ScriptLibraryFragmentViewModel()
    {
        return;
    }

    public ScriptLibraryFragmentViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.c = 1;
        this.d = 10;
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel p0, java.util.List p1)
    {
        p0.g(p1);
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.d(p1);
        return;
    }

    private final void g(java.util.List p11)
    {
        if (!p11.isEmpty()) {
            String v0_2 = com.yunke.login.l0.C().userId;
            String v2_1 = com.yunke.helper.UiApp.mContext;
            if ((v0_2 != null) && (v2_1 != null)) {
                String v3_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p11, 10));
                kotlinx.coroutines.CoroutineScope v4_2 = p11.iterator();
                while (v4_2.hasNext()) {
                    v3_1.add(((com.yunke.common.net.entity.ScriptLibraryEntity) v4_2.next()).getId());
                }
                kotlinx.coroutines.CoroutineScope v4_3 = this.e;
                kotlinx.coroutines.CoroutineDispatcher v5_1 = this.c;
                int v6_0 = p11.size();
                com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel$persistNetworkEntitiesToLocal$1 v7_1 = new StringBuilder();
                v7_1.append("---FragmentViewModel--persistNetworkEntitiesToLocal--START--groupId=");
                v7_1.append(v4_3);
                v7_1.append("--pageNum=");
                v7_1.append(v5_1);
                v7_1.append("--size=");
                v7_1.append(v6_0);
                v7_1.append("--ids=");
                v7_1.append(v3_1);
                com.yunke.util.j.c("ScriptLibrary", v7_1.toString());
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel$persistNetworkEntitiesToLocal$1(v2_1, p11, v0_2, 0), 2, 0);
                return;
            } else {
                String v11_2 = new StringBuilder();
                v11_2.append("---FragmentViewModel--persistNetworkEntitiesToLocal--userId或appContext为空，跳过--userId=");
                v11_2.append(v0_2);
                com.yunke.util.j.c("ScriptLibrary", v11_2.toString());
                return;
            }
        } else {
            com.yunke.util.j.c("ScriptLibrary", "---FragmentViewModel--persistNetworkEntitiesToLocal--entities为空，跳过");
            return;
        }
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.e;
    }

    public final void d(boolean p4)
    {
        if (p4 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        retrofit2.Call v4_1;
        retrofit2.Call v4_6 = this.e;
        if (v4_6 != null) {
            v4_1 = String.valueOf(v4_6);
        } else {
            v4_1 = "";
        }
        com.yunke.common.net.d.witchNewWxz().h2(new com.yunke.common.net.request.ScriptLibraryBody().setPageNum(this.c).setPageSize(this.d).setGroupId(v4_1)).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel$getScriptList$1(this));
        return;
    }

    public void extras(android.os.Bundle p5)
    {
        String v0_1;
        super.extras(p5);
        if (p5 == null) {
            v0_1 = 0;
        } else {
            v0_1 = p5.getInt("id");
        }
        com.yunke.util.LogUtils v5_1;
        this.e = v0_1;
        String v0_5 = this.b;
        if (p5 == null) {
            v5_1 = 0;
        } else {
            v5_1 = p5.getString("groupName", "");
        }
        v0_5.setValue(String.valueOf(v5_1));
        String v0_0 = this.e;
        Object v1_2 = this.b.getValue();
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("---id---");
        v2_2.append(v0_0);
        v2_2.append("---groupName--");
        v2_2.append(v1_2);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus f()
    {
        return this.a;
    }

    public final int getPageNum()
    {
        return this.c;
    }

    public final int getPageSize()
    {
        return this.d;
    }

    public final void h(int p1)
    {
        this.e = p1;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.c = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.d = p1;
        return;
    }
}
