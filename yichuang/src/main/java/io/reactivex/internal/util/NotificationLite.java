package io.reactivex.internal.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.io.Serializable;
import org.a.c;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum NotificationLite {
    COMPLETE;

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t) {
        return t;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static NotificationLite valueOf(String str) {
        return (NotificationLite) ZeusTransformUtils.preCheckCast(Enum.valueOf(NotificationLite.class, str), NotificationLite.class, "com.byted.broadcast.lite");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* renamed from: e, reason: collision with root package name */
        final Throwable f1646e;

        ErrorNotification(Throwable th) {
            this.f1646e = th;
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f1646e + "]";
        }

        public int hashCode() {
            return this.f1646e.hashCode();
        }

        public boolean equals(Object obj) {
            if (!ZeusTransformUtils.instanceOf(obj, ErrorNotification.class)) {
                return false;
            }
            return ObjectHelper.equals(this.f1646e, ((ErrorNotification) ZeusTransformUtils.preCheckCast(obj, ErrorNotification.class, "com.byted.broadcast.lite")).f1646e);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final d upstream;

        SubscriptionNotification(d dVar) {
            this.upstream = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final Disposable upstream;

        DisposableNotification(Disposable disposable) {
            this.upstream = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object error(Throwable th) {
        return new ErrorNotification(th);
    }

    public static Object subscription(d dVar) {
        return new SubscriptionNotification((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public static Object disposable(Disposable disposable) {
        return new DisposableNotification((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isError(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, ErrorNotification.class);
    }

    public static boolean isSubscription(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, SubscriptionNotification.class);
    }

    public static boolean isDisposable(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, DisposableNotification.class);
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) ZeusTransformUtils.preCheckCast(obj, ErrorNotification.class, "com.byted.broadcast.lite")).f1646e;
    }

    public static d getSubscription(Object obj) {
        return ((SubscriptionNotification) ZeusTransformUtils.preCheckCast(obj, SubscriptionNotification.class, "com.byted.broadcast.lite")).upstream;
    }

    public static Disposable getDisposable(Object obj) {
        return ((DisposableNotification) ZeusTransformUtils.preCheckCast(obj, DisposableNotification.class, "com.byted.broadcast.lite")).upstream;
    }

    public static <T> boolean accept(Object obj, c<? super T> cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        if (obj == COMPLETE) {
            cVar2.onComplete();
            return true;
        }
        if (ZeusTransformUtils.instanceOf(obj, ErrorNotification.class)) {
            cVar2.onError(((ErrorNotification) ZeusTransformUtils.preCheckCast(obj, ErrorNotification.class, "com.byted.broadcast.lite")).f1646e);
            return true;
        }
        cVar2.onNext(obj);
        return false;
    }

    public static <T> boolean accept(Object obj, Observer<? super T> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (obj == COMPLETE) {
            observer2.onComplete();
            return true;
        }
        if (ZeusTransformUtils.instanceOf(obj, ErrorNotification.class)) {
            observer2.onError(((ErrorNotification) ZeusTransformUtils.preCheckCast(obj, ErrorNotification.class, "com.byted.broadcast.lite")).f1646e);
            return true;
        }
        observer2.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, c<? super T> cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        if (obj == COMPLETE) {
            cVar2.onComplete();
            return true;
        }
        if (ZeusTransformUtils.instanceOf(obj, ErrorNotification.class)) {
            cVar2.onError(((ErrorNotification) ZeusTransformUtils.preCheckCast(obj, ErrorNotification.class, "com.byted.broadcast.lite")).f1646e);
            return true;
        }
        if (ZeusTransformUtils.instanceOf(obj, SubscriptionNotification.class)) {
            cVar2.onSubscribe(((SubscriptionNotification) ZeusTransformUtils.preCheckCast(obj, SubscriptionNotification.class, "com.byted.broadcast.lite")).upstream);
            return false;
        }
        cVar2.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, Observer<? super T> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (obj == COMPLETE) {
            observer2.onComplete();
            return true;
        }
        if (ZeusTransformUtils.instanceOf(obj, ErrorNotification.class)) {
            observer2.onError(((ErrorNotification) ZeusTransformUtils.preCheckCast(obj, ErrorNotification.class, "com.byted.broadcast.lite")).f1646e);
            return true;
        }
        if (ZeusTransformUtils.instanceOf(obj, DisposableNotification.class)) {
            observer2.onSubscribe(((DisposableNotification) ZeusTransformUtils.preCheckCast(obj, DisposableNotification.class, "com.byted.broadcast.lite")).upstream);
            return false;
        }
        observer2.onNext(obj);
        return false;
    }
}
