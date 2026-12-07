package com.yunke.shenlanvoice.http;
 class ObservableUtils$2 implements io.reactivex.rxjava3.core.Observer {
    final synthetic java.util.List val$inputList;

    ObservableUtils$2(java.util.List p1)
    {
        this.val$inputList = p1;
        return;
    }

    public void onComplete()
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("onComplete === ").append(this.val$inputList.size()).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    public void onError(Throwable p4)
    {
        p4.printStackTrace();
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("onError === ").append(p4).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    public void onNext(Object p3)
    {
        android.util.Log.e("processListWithDelay", new StringBuilder().append("onNext === ").append(p3).toString());
        return;
    }

    public void onSubscribe(io.reactivex.rxjava3.disposables.Disposable p3)
    {
        android.util.Log.e("processListWithDelay", new StringBuilder().append("onSubscribe === ").append(p3).toString());
        return;
    }
}
