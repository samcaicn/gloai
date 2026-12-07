package com.yunke.module_base.vm;
public class BaseViewModel extends androidx.lifecycle.ViewModel {
    private final String TAG;
    private android.content.Context context;
    private androidx.lifecycle.MutableLiveData dismissLoading;
    private androidx.lifecycle.MutableLiveData httpLiveData;
    private androidx.lifecycle.MutableLiveData loadMoreLiveData;
    private int pageNum;
    private androidx.lifecycle.MutableLiveData refreshLiveData;
    private androidx.lifecycle.MutableLiveData showLoading;
    private androidx.lifecycle.MutableLiveData tipMsgLd;
    private androidx.lifecycle.MutableLiveData toastLd;

    public BaseViewModel()
    {
        this.TAG = this.getClass().getSimpleName();
        this.pageNum = 1;
        this.showLoading = new androidx.lifecycle.MutableLiveData();
        this.dismissLoading = new androidx.lifecycle.MutableLiveData();
        this.httpLiveData = new androidx.lifecycle.MutableLiveData();
        this.refreshLiveData = new androidx.lifecycle.MutableLiveData();
        this.loadMoreLiveData = new androidx.lifecycle.MutableLiveData();
        this.tipMsgLd = new androidx.lifecycle.MutableLiveData();
        this.toastLd = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic kotlin.Unit a(com.yunke.lib_http.bean.ApiException p0)
    {
        return com.yunke.module_base.vm.BaseViewModel.httpRequest$lambda$0(p0);
    }

    public static synthetic void httpRequest$default(com.yunke.module_base.vm.BaseViewModel p9, kotlin.jvm.functions.Function2 p10, kotlin.jvm.functions.Function1 p11, kotlin.jvm.functions.Function1 p12, boolean p13, String p14, boolean p15, boolean p16, int p17, Object p18)
    {
        if (p18 != null) {
            dw2.l("Super calls with default arguments not supported in this target, function: httpRequest");
            return;
        } else {
            if ((p17 & 4) != 0) {
                p12 = new t(28);
            }
            boolean v5;
            if ((p17 & 8) == 0) {
                v5 = p13;
            } else {
                v5 = 0;
            }
            if ((p17 & 16) != 0) {
                p14 = "Loading...";
            }
            boolean v7;
            if ((p17 & 32) == 0) {
                v7 = p15;
            } else {
                v7 = 0;
            }
            boolean v8;
            if ((p17 & 64) == 0) {
                v8 = p16;
            } else {
                v8 = 1;
            }
            p9.httpRequest(p10, p11, p12, v5, p14, v7, v8);
            return;
        }
    }

    public static synthetic void httpRequest$default(com.yunke.module_base.vm.BaseViewModel p0, kotlin.jvm.functions.Function2 p1, boolean p2, String p3, int p4, Object p5)
    {
        if (p5 != 0) {
            dw2.l("Super calls with default arguments not supported in this target, function: httpRequest");
            return;
        } else {
            if ((p4 & 2) != 0) {
                p2 = 0;
            }
            if ((p4 & 4) != 0) {
                p3 = "请求网络中...";
            }
            p0.httpRequest(p1, p2, p3);
            return;
        }
    }

    private static final kotlin.Unit httpRequest$lambda$0(com.yunke.lib_http.bean.ApiException p0)
    {
        p0.getClass();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object requestComplete$suspendImpl(com.yunke.module_base.vm.BaseViewModel p4, boolean p5, String p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.module_base.vm.BaseViewModel$requestComplete$1 v0_2;
        if (!(p7 instanceof com.yunke.module_base.vm.BaseViewModel$requestComplete$1)) {
            v0_2 = new com.yunke.module_base.vm.BaseViewModel$requestComplete$1(p4, p7);
        } else {
            v0_2 = ((com.yunke.module_base.vm.BaseViewModel$requestComplete$1) p7);
            Object v1_2 = ((com.yunke.module_base.vm.BaseViewModel$requestComplete$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.module_base.vm.BaseViewModel$requestComplete$1) p7).label = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (!p4.isRefresh()) {
                p4.getLoadMoreLiveData().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
            } else {
                p4.getRefreshLiveData().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
            }
            v0_2.L$0 = p4;
            v0_2.L$1 = p6;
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
                p6 = ((String) v0_2.L$1);
                p4 = ((com.yunke.module_base.vm.BaseViewModel) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        if ((p5 != null) && (p4.getDismissLoading() != null)) {
            p4.getDismissLoading().postValue(p6);
        }
        return kotlin.Unit.INSTANCE;
    }

    public android.content.Context getContext()
    {
        return this.context;
    }

    public androidx.lifecycle.MutableLiveData getDismissLoading()
    {
        return this.dismissLoading;
    }

    public androidx.lifecycle.MutableLiveData getHttpLiveData()
    {
        return this.httpLiveData;
    }

    public androidx.lifecycle.MutableLiveData getLoadMoreLiveData()
    {
        return this.loadMoreLiveData;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public androidx.lifecycle.MutableLiveData getRefreshLiveData()
    {
        return this.refreshLiveData;
    }

    public androidx.lifecycle.MutableLiveData getShowLoading()
    {
        return this.showLoading;
    }

    public String getTAG()
    {
        return this.TAG;
    }

    public androidx.lifecycle.MutableLiveData getTipMsgLd()
    {
        return this.tipMsgLd;
    }

    public androidx.lifecycle.MutableLiveData getToastLd()
    {
        return this.toastLd;
    }

    public void httpRequest(kotlin.jvm.functions.Function2 p13, kotlin.jvm.functions.Function1 p14, kotlin.jvm.functions.Function1 p15, boolean p16, String p17, boolean p18, boolean p19)
    {
        p13.getClass();
        p14.getClass();
        p15.getClass();
        p17.getClass();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.module_base.vm.BaseViewModel$httpRequest$2(p16, this, p17, p13, p14, p15, p18, p19, 0), 2, 0);
        return;
    }

    public void httpRequest(kotlin.jvm.functions.Function2 p9, boolean p10, String p11)
    {
        p9.getClass();
        p11.getClass();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.module_base.vm.BaseViewModel$httpRequest$3(p10, this, p11, p9, 0), 2, 0);
        return;
    }

    public boolean isRefresh()
    {
        if (this.getPageNum() != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public void loadData(android.content.Context p1)
    {
        p1.getClass();
        this.setContext(p1);
        this.setPageNum(1);
        return;
    }

    public void loadMoreData()
    {
        this.setPageNum((this.getPageNum() + 1));
        return;
    }

    public void onCleared()
    {
        kotlinx.coroutines.CoroutineScopeKt.cancel$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 1, 0);
        super.onCleared();
        return;
    }

    public Object requestComplete(boolean p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.module_base.vm.BaseViewModel.requestComplete$suspendImpl(this, p1, p2, p3);
    }

    public void setContext(android.content.Context p1)
    {
        this.context = p1;
        return;
    }

    public void setDismissLoading(androidx.lifecycle.MutableLiveData p1)
    {
        p1.getClass();
        this.dismissLoading = p1;
        return;
    }

    public void setHttpLiveData(androidx.lifecycle.MutableLiveData p1)
    {
        p1.getClass();
        this.httpLiveData = p1;
        return;
    }

    public void setLoadMoreLiveData(androidx.lifecycle.MutableLiveData p1)
    {
        p1.getClass();
        this.loadMoreLiveData = p1;
        return;
    }

    public void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public void setRefreshLiveData(androidx.lifecycle.MutableLiveData p1)
    {
        p1.getClass();
        this.refreshLiveData = p1;
        return;
    }

    public void setShowLoading(androidx.lifecycle.MutableLiveData p1)
    {
        p1.getClass();
        this.showLoading = p1;
        return;
    }

    public void setTipMsgLd(androidx.lifecycle.MutableLiveData p1)
    {
        p1.getClass();
        this.tipMsgLd = p1;
        return;
    }

    public void setToastLd(androidx.lifecycle.MutableLiveData p1)
    {
        p1.getClass();
        this.toastLd = p1;
        return;
    }
}
