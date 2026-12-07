package com.yunke.shenlanvoice.http;
public class ObservableUtils {

    public ObservableUtils()
    {
        return;
    }

    public static void batchProcess(java.util.List p3, int p4, io.reactivex.rxjava3.functions.Consumer p5, Runnable p6)
    {
        io.reactivex.rxjava3.core.Observable.fromIterable(p3).buffer(p4).concatMap(new com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda15(p5, new java.util.concurrent.atomic.AtomicInteger(0), p3.size(), p6)).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda3.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda16.INSTANCE).subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).observeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).subscribe(new com.yunke.shenlanvoice.http.ObservableUtils$1());
        return;
    }

    public static void createIoThread(io.reactivex.rxjava3.core.ObservableOnSubscribe p1)
    {
        io.reactivex.rxjava3.core.Observable.create(p1).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda6.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda19.INSTANCE).subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).observeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).subscribe();
        return;
    }

    public static void createIoThread(io.reactivex.rxjava3.core.ObservableOnSubscribe p1, io.reactivex.rxjava3.core.Observer p2)
    {
        io.reactivex.rxjava3.core.Observable.create(p1).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda5.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda18.INSTANCE).subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).observeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).subscribe(p2);
        return;
    }

    public static void createIoThread(io.reactivex.rxjava3.core.ObservableOnSubscribe p1, io.reactivex.rxjava3.functions.Consumer p2)
    {
        io.reactivex.rxjava3.core.Observable.create(p1).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda4.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda17.INSTANCE).subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).observeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).subscribe(p2);
        return;
    }

    public static void createMainMainThread(io.reactivex.rxjava3.core.ObservableOnSubscribe p1, io.reactivex.rxjava3.functions.Consumer p2)
    {
        io.reactivex.rxjava3.core.Observable.create(p1).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda7.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda20.INSTANCE).subscribeOn(io.reactivex.rxjava3.android.schedulers.AndroidSchedulers.mainThread()).observeOn(io.reactivex.rxjava3.android.schedulers.AndroidSchedulers.mainThread()).subscribe(p2);
        return;
    }

    public static void createMainThread(io.reactivex.rxjava3.core.ObservableOnSubscribe p1, io.reactivex.rxjava3.functions.Consumer p2)
    {
        io.reactivex.rxjava3.core.Observable.create(p1).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda8.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda21.INSTANCE).subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).observeOn(io.reactivex.rxjava3.android.schedulers.AndroidSchedulers.mainThread()).subscribe(p2);
        return;
    }

    static synthetic void lambda$batchProcess$6(java.util.concurrent.atomic.AtomicInteger p0, java.util.List p1, int p2, Runnable p3)
    {
        if ((p0.addAndGet(p1.size()) >= p2) && (p3 != null)) {
            p3.run();
        }
        return;
    }

    static synthetic io.reactivex.rxjava3.core.ObservableSource lambda$batchProcess$7(io.reactivex.rxjava3.functions.Consumer p3, java.util.concurrent.atomic.AtomicInteger p4, int p5, Runnable p6, java.util.List p7)
    {
        return io.reactivex.rxjava3.core.Observable.just(p7).doOnNext(p3).delay(60, java.util.concurrent.TimeUnit.SECONDS).doOnComplete(new com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda11(p4, p7, p5, p6));
    }

    static synthetic void lambda$batchProcess$8(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$batchProcess$9()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    static synthetic void lambda$createIoThread$18(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$createIoThread$19()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    static synthetic void lambda$createIoThread$20(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$createIoThread$21()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    static synthetic void lambda$createIoThread$22(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$createIoThread$23()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    static synthetic void lambda$createMainMainThread$16(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$createMainMainThread$17()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    static synthetic void lambda$createMainThread$14(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$createMainThread$15()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    static synthetic void lambda$observableMainTimer$2(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$observableMainTimer$3()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    static synthetic void lambda$observableMainTimer$4(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$observableMainTimer$5()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    static synthetic void lambda$observableTimer$0(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$observableTimer$1()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    static synthetic io.reactivex.rxjava3.core.ObservableSource lambda$processListWithDelay$10(io.reactivex.rxjava3.functions.Consumer p1, int p2, Object p3)
    {
        return io.reactivex.rxjava3.core.Observable.just(p3).doOnNext(p1).delay(((long) p2), java.util.concurrent.TimeUnit.SECONDS);
    }

    static synthetic void lambda$processListWithDelay$11(java.util.concurrent.atomic.AtomicInteger p0, int p1, io.reactivex.rxjava3.functions.Action p2)
    {
        if (p0.incrementAndGet() >= p1) {
            p2.run();
        }
        return;
    }

    static synthetic void lambda$processListWithDelay$12(Throwable p3)
    {
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印错误").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        return;
    }

    static synthetic void lambda$processListWithDelay$13()
    {
        android.util.Log.e("xyh", "解除了订阅");
        return;
    }

    public static io.reactivex.rxjava3.disposables.Disposable observableMainTimer(int p2, io.reactivex.rxjava3.core.ObservableTransformer p3, io.reactivex.rxjava3.functions.Consumer p4)
    {
        return io.reactivex.rxjava3.core.Observable.timer(((long) p2), java.util.concurrent.TimeUnit.MILLISECONDS).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda10.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda23.INSTANCE).subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).observeOn(io.reactivex.rxjava3.android.schedulers.AndroidSchedulers.mainThread()).compose(p3).subscribe(p4);
    }

    public static io.reactivex.rxjava3.disposables.Disposable observableMainTimer(int p2, io.reactivex.rxjava3.functions.Consumer p3)
    {
        return io.reactivex.rxjava3.core.Observable.timer(((long) p2), java.util.concurrent.TimeUnit.MILLISECONDS).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda9.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda22.INSTANCE).subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).observeOn(io.reactivex.rxjava3.android.schedulers.AndroidSchedulers.mainThread()).subscribe(p3);
    }

    public static void observableTimer(int p2, io.reactivex.rxjava3.functions.Consumer p3)
    {
        io.reactivex.rxjava3.core.Observable.timer(((long) p2), java.util.concurrent.TimeUnit.MILLISECONDS).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda12.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda1.INSTANCE).subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).observeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).subscribe(p3);
        return;
    }

    public static void processListWithDelay(java.util.List p4, io.reactivex.rxjava3.functions.Consumer p5, int p6, io.reactivex.rxjava3.functions.Action p7)
    {
        io.reactivex.rxjava3.core.Observable.fromIterable(p4).concatMap(new com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda14(p5, p6)).doOnComplete(new com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda0(new java.util.concurrent.atomic.AtomicInteger(0), p4.size(), p7)).doOnError(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda13.INSTANCE).doOnDispose(com.yunke.shenlanvoice.http.ObservableUtils$$ExternalSyntheticLambda2.INSTANCE).subscribeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).observeOn(io.reactivex.rxjava3.schedulers.Schedulers.io()).subscribe(new com.yunke.shenlanvoice.http.ObservableUtils$2(p4));
        return;
    }

    public static void processListWithDelay(java.util.List p1, io.reactivex.rxjava3.functions.Consumer p2, io.reactivex.rxjava3.functions.Action p3)
    {
        com.yunke.shenlanvoice.http.ObservableUtils.processListWithDelay(p1, p2, 5, p3);
        return;
    }
}
