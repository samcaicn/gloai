package com.yunke.shenlanvoice.http;
 class ObservableUtils$1 implements io.reactivex.rxjava3.core.Observer {

    ObservableUtils$1()
    {
        return;
    }

    public void onComplete()
    {
        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"onComplete === "}));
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

    public bridge synthetic void onNext(Object p1)
    {
        this.onNext(((java.util.List) p1));
        return;
    }

    public void onNext(java.util.List p3)
    {
        android.util.Log.e("batchProcess", new StringBuilder().append("客户已处理完成...完成").append(p3.size()).toString());
        return;
    }

    public void onSubscribe(io.reactivex.rxjava3.disposables.Disposable p3)
    {
        android.util.Log.e("batchProcess", new StringBuilder().append("onSubscribe === ").append(p3).toString());
        return;
    }
}
