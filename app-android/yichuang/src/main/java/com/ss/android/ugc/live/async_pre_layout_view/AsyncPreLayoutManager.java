package com.ss.android.ugc.live.async_pre_layout_view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.collection.SparseArrayCompat;
import com.ss.android.ugc.live.async_pre_layout_view.listener.PreLayoutListener;
import com.ss.android.ugc.live.async_pre_layout_view.provider.AbsLayoutProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.l;

/* compiled from: AsyncPreLayoutManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0018\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001cH\u0002J\u001a\u0010\u001d\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001cJ\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u001c\u0010 \u001a\u00020\u0019\"\u0004\b\u0000\u0010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001cH\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0016\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\"J\u0018\u0010)\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010*\u001a\u00020+J\u0016\u0010,\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005J\u0016\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0014J\u0006\u00101\u001a\u00020\u0019J \u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0002J\u000e\u00108\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/ss/android/ugc/live/async_pre_layout_view/AsyncPreLayoutManager;", "Landroid/os/Handler$Callback;", "()V", "EXPECT_VIEW_COUNT", "Landroidx/collection/SparseArrayCompat;", "", "INFLATING_MAP", "MSG_WHAT_ASYNC_PRE_LAYOUT", "PRELOADED_VIEW_ARRAY", "Ljava/util/Queue;", "Landroid/view/View;", "asyncLayoutInflater", "Landroidx/asynclayoutinflater/view/AsyncLayoutInflater;", "dummyCanvas", "Landroid/graphics/Canvas;", "mainHandler", "Landroid/os/Handler;", "preLayoutListenerMap", "Landroid/util/SparseArray;", "", "Lcom/ss/android/ugc/live/async_pre_layout_view/listener/PreLayoutListener;", "workHandler", "workThread", "Landroid/os/HandlerThread;", "_preLayout", "", "T", "layoutProvider", "Lcom/ss/android/ugc/live/async_pre_layout_view/provider/AbsLayoutProvider;", "asyncLayout", "asyncLayoutInflate", "resId", "dispatchPreLayout", "handleMessage", "", "msg", "Landroid/os/Message;", "initialize", "activity", "Landroid/app/Activity;", "enableAsyncLayout", "pickView", "parent", "Landroid/view/ViewGroup;", "preInflateLayout", "count", "registerPreLayoutListener", "preLayoutType", "listener", "release", "sendMessage", "msgWhat", "msgObj", "", "delayMills", "", "unregisterPreLayoutListener", "async_pre_layout_view_release"}, k = 1, mv = {1, 1, 13})
/* renamed from: com.ss.android.ugc.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class AsyncPreLayoutManager implements Handler.Callback {
    private static HandlerThread b;
    private static Handler c;

    /* renamed from: g, reason: collision with root package name */
    private static AsyncLayoutInflater f184g;
    public static final AsyncPreLayoutManager a = new AsyncPreLayoutManager();

    /* renamed from: d, reason: collision with root package name */
    private static Handler f181d = new Handler(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    private static SparseArray<List<PreLayoutListener>> f182e = new SparseArray<>();

    /* renamed from: f, reason: collision with root package name */
    private static Canvas f183f = new Canvas();
    private static final SparseArrayCompat<Integer> h = new SparseArrayCompat<>();
    private static final SparseArrayCompat<Queue<View>> i = new SparseArrayCompat<>();
    private static final SparseArrayCompat<Integer> j = new SparseArrayCompat<>();

    private AsyncPreLayoutManager() {
    }

    public static final /* synthetic */ SparseArrayCompat a(AsyncPreLayoutManager asyncPreLayoutManager) {
        return h;
    }

    public static final /* synthetic */ SparseArrayCompat b(AsyncPreLayoutManager asyncPreLayoutManager) {
        return i;
    }

    public static final /* synthetic */ Canvas c(AsyncPreLayoutManager asyncPreLayoutManager) {
        return f183f;
    }

    public static final /* synthetic */ SparseArray d(AsyncPreLayoutManager asyncPreLayoutManager) {
        return f182e;
    }

    public final void a(Activity activity, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        if (z) {
            HandlerThread handlerThread = b;
            if (handlerThread != null) {
                handlerThread.quit();
                handlerThread.interrupt();
            }
            HandlerThread handlerThread2 = new HandlerThread("async-layout-thread", 10);
            b = handlerThread2;
            if (handlerThread2 == null) {
                l.a();
            }
            handlerThread2.start();
            HandlerThread handlerThread3 = b;
            if (handlerThread3 == null) {
                l.a();
            }
            c = new Handler(handlerThread3.getLooper(), (Handler.Callback) ZeusTransformUtils.preCheckCast(this, Handler.Callback.class, "com.byted.broadcast.lite"));
        }
        f184g = new AsyncLayoutInflater(ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"));
    }

    public final void a(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        j.put(i2, Integer.valueOf(i3));
        SparseArrayCompat<Integer> sparseArrayCompat = h;
        if (sparseArrayCompat.get(i2) == null) {
            sparseArrayCompat.put(i2, 0);
        }
        SparseArrayCompat<Queue<View>> sparseArrayCompat2 = i;
        if (sparseArrayCompat2.get(i2) == null) {
            sparseArrayCompat2.put(i2, new LinkedList());
        }
        Object obj = sparseArrayCompat.get(i2, 0);
        l.b(obj, "INFLATING_MAP.get(resId, 0)");
        int intValue = i3 - ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue();
        Object obj2 = sparseArrayCompat2.get(i2);
        if (obj2 == null) {
            l.a();
        }
        if (intValue - ((Queue) ZeusTransformUtils.preCheckCast(obj2, Queue.class, "com.byted.broadcast.lite")).size() <= 0) {
            return;
        }
        int i4 = 1;
        if (1 > i3) {
            return;
        }
        while (true) {
            a(i2);
            if (i4 == i3) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final View a(int i2, ViewGroup parent) {
        l.d(parent, "parent");
        View view = (View) ZeusTransformUtils.preCheckCast(null, View.class, "com.byted.broadcast.lite");
        Queue queue = (Queue) ZeusTransformUtils.preCheckCast(i.get(i2), Queue.class, "com.byted.broadcast.lite");
        if (queue != null) {
            view = (View) ZeusTransformUtils.preCheckCast(queue.poll(), View.class, "com.byted.broadcast.lite");
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(h.get(i2, 0), Number.class, "com.byted.broadcast.lite")).intValue() + queue.size();
            Object obj = j.get(i2, 0);
            l.b(obj, "EXPECT_VIEW_COUNT.get(resId, 0)");
            if (l.a(intValue, ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue()) < 0) {
                a.a(i2);
            }
        }
        return view;
    }

    /* compiled from: AsyncPreLayoutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/ss/android/ugc/live/async_pre_layout_view/AsyncPreLayoutManager$asyncLayoutInflate$1", "Landroidx/asynclayoutinflater/view/AsyncLayoutInflater$OnInflateFinishedListener;", "onInflateFinished", "", "view", "Landroid/view/View;", "id", "", "parent", "Landroid/view/ViewGroup;", "async_pre_layout_view_release"}, k = 1, mv = {1, 1, 13})
    /* renamed from: com.ss.android.ugc.a.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements AsyncLayoutInflater.OnInflateFinishedListener {
        final /* synthetic */ int a;

        b(int i) {
            this.a = i;
        }

        public void onInflateFinished(View view, int id, ViewGroup parent) {
            l.d(view, "view");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(AsyncPreLayoutManager.a(AsyncPreLayoutManager.a).get(this.a), Integer.class, "com.byted.broadcast.lite");
            if (num != null) {
                num.intValue();
            }
            Queue queue = (Queue) ZeusTransformUtils.preCheckCast(AsyncPreLayoutManager.b(AsyncPreLayoutManager.a).get(this.a), Queue.class, "com.byted.broadcast.lite");
            if (queue != null) {
                queue.offer(view);
            }
        }
    }

    private final void a(int i2) {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(h.get(i2), Integer.class, "com.byted.broadcast.lite");
        if (num != null) {
            num.intValue();
        }
        AsyncLayoutInflater asyncLayoutInflater = f184g;
        if (asyncLayoutInflater != null) {
            asyncLayoutInflater.inflate(i2, (ViewGroup) null, (AsyncLayoutInflater.OnInflateFinishedListener) ZeusTransformUtils.preCheckCast(new b(i2), AsyncLayoutInflater.OnInflateFinishedListener.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(int i2, PreLayoutListener preLayoutListener) {
        PreLayoutListener listener = (PreLayoutListener) ZeusTransformUtils.wrapperContextForParams(preLayoutListener, PreLayoutListener.class, "com.byted.broadcast.lite");
        l.d(listener, "listener");
        List<PreLayoutListener> list = (List) ZeusTransformUtils.preCheckCast(f182e.get(i2), List.class, "com.byted.broadcast.lite");
        if (list == null) {
            list = (List) ZeusTransformUtils.preCheckCast(new CopyOnWriteArrayList(), List.class, "com.byted.broadcast.lite");
            f182e.put(i2, list);
        }
        list.add(listener);
    }

    public final void a(PreLayoutListener preLayoutListener) {
        PreLayoutListener listener = (PreLayoutListener) ZeusTransformUtils.wrapperContextForParams(preLayoutListener, PreLayoutListener.class, "com.byted.broadcast.lite");
        l.d(listener, "listener");
        int size = f182e.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) ZeusTransformUtils.preCheckCast(f182e.valueAt(i2), List.class, "com.byted.broadcast.lite");
            if (list != null && (!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                list.remove(listener);
            }
        }
    }

    public final <T> void a(AbsLayoutProvider<T> layoutProvider) {
        l.d(layoutProvider, "layoutProvider");
        a(1001, layoutProvider, 0L);
    }

    private final void a(int i2, Object obj, long j2) {
        Message obtain = Message.obtain();
        obtain.what = i2;
        obtain.obj = obj;
        HandlerThread handlerThread = b;
        if (handlerThread != null) {
            if (handlerThread == null) {
                l.a();
            }
            if (handlerThread.isAlive()) {
                HandlerThread handlerThread2 = b;
                if (handlerThread2 == null) {
                    l.a();
                }
                if (handlerThread2.isInterrupted()) {
                    return;
                }
                if (c == null) {
                    HandlerThread handlerThread3 = b;
                    if (handlerThread3 == null) {
                        l.a();
                    }
                    c = new Handler(handlerThread3.getLooper(), (Handler.Callback) ZeusTransformUtils.preCheckCast(a, Handler.Callback.class, "com.byted.broadcast.lite"));
                }
                Handler handler = c;
                if (handler == null) {
                    l.a();
                }
                handler.sendMessageDelayed(obtain, j2);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        l.d(msg, "msg");
        if (msg.what != 1001) {
            return false;
        }
        Object obj = msg.obj;
        if (obj == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.ss.android.ugc.live.async_pre_layout_view.provider.AbsLayoutProvider<*>");
        }
        b((AbsLayoutProvider) ZeusTransformUtils.preCheckCast(obj, AbsLayoutProvider.class, "com.byted.broadcast.lite"));
        return true;
    }

    /* compiled from: AsyncPreLayoutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/ss/android/ugc/live/async_pre_layout_view/AsyncPreLayoutManager$_preLayout$1", "Lcom/ss/android/ugc/live/async_pre_layout_view/provider/AbsLayoutProvider$ParseListener;", "parseFinish", "", "async_pre_layout_view_release"}, k = 1, mv = {1, 1, 13})
    /* renamed from: com.ss.android.ugc.a.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a implements AbsLayoutProvider.a {
        final /* synthetic */ AbsLayoutProvider a;

        a(AbsLayoutProvider absLayoutProvider) {
            this.a = absLayoutProvider;
        }

        @Override // com.ss.android.ugc.live.async_pre_layout_view.provider.AbsLayoutProvider.a
        public void a() {
            this.a.a(AsyncPreLayoutManager.c(AsyncPreLayoutManager.a));
            AsyncPreLayoutManager.a.c(this.a);
        }
    }

    private final <T> void b(AbsLayoutProvider<T> absLayoutProvider) {
        absLayoutProvider.a((AbsLayoutProvider.a) ZeusTransformUtils.preCheckCast(new a(absLayoutProvider), AbsLayoutProvider.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncPreLayoutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "run"}, k = 3, mv = {1, 1, 13})
    /* renamed from: com.ss.android.ugc.a.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ AbsLayoutProvider a;

        c(AbsLayoutProvider absLayoutProvider) {
            this.a = absLayoutProvider;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List list = (List) ZeusTransformUtils.preCheckCast(AsyncPreLayoutManager.d(AsyncPreLayoutManager.a).get(this.a.getC()), List.class, "com.byted.broadcast.lite");
            if (list != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((PreLayoutListener) ZeusTransformUtils.preCheckCast(it.next(), PreLayoutListener.class, "com.byted.broadcast.lite")).a(this.a);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void c(AbsLayoutProvider<T> absLayoutProvider) {
        f181d.post((Runnable) ZeusTransformUtils.preCheckCast(new c(absLayoutProvider), Runnable.class, "com.byted.broadcast.lite"));
    }

    public final void a() {
        HandlerThread handlerThread = b;
        if (handlerThread != null) {
            handlerThread.quit();
            handlerThread.interrupt();
            b = (HandlerThread) ZeusTransformUtils.preCheckCast(null, HandlerThread.class, "com.byted.broadcast.lite");
        }
        h.clear();
        i.clear();
        j.clear();
        f184g = (AsyncLayoutInflater) ZeusTransformUtils.preCheckCast(null, AsyncLayoutInflater.class, "com.byted.broadcast.lite");
    }
}
