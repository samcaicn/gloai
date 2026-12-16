package com.android.ttcjpaysdk.integrated.counter.utils;

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayScreenOrientationUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000bJ\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0005J\u0006\u0010\u0017\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayScreenOrientationUtil;", "", "()V", "activityRef", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "onRequestedOrientationListener", "Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayScreenOrientationUtil$OnRequestedOrientationListener;", "orEventListener", "Landroid/view/OrientationEventListener;", "orientation", "", "screenOrientationType", "convert2Orientation", "", "rotation", "getOrientation", "initListener", "setOnRequestedOrientationListener", "listener", "setScreenOrientationType", "start", "activity", "stop", "synOrientation", "Companion", "OnRequestedOrientationListener", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayScreenOrientationUtil {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final CJPayScreenOrientationUtil instance = new CJPayScreenOrientationUtil();
    private WeakReference<Activity> activityRef;
    private OnRequestedOrientationListener onRequestedOrientationListener;
    private OrientationEventListener orEventListener;
    private int orientation = 1;
    private int screenOrientationType;

    /* compiled from: CJPayScreenOrientationUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayScreenOrientationUtil$OnRequestedOrientationListener;", "", "onRequestedOrientationSet", "", "orientation", "", "onScreenOrientationRotation", "rotation", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnRequestedOrientationListener {
        void onRequestedOrientationSet(int orientation);

        void onScreenOrientationRotation(int rotation);
    }

    @JvmStatic
    public static final CJPayScreenOrientationUtil getInstance() {
        return INSTANCE.getInstance();
    }

    /* compiled from: CJPayScreenOrientationUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayScreenOrientationUtil$Companion;", "", "()V", "instance", "Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayScreenOrientationUtil;", "getInstance", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final CJPayScreenOrientationUtil getInstance() {
            return CJPayScreenOrientationUtil.instance;
        }
    }

    public final void setScreenOrientationType(int screenOrientationType) {
        this.screenOrientationType = screenOrientationType;
    }

    public final void start(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        this.activityRef = new WeakReference<>(activity2);
        if (this.orEventListener == null) {
            initListener();
        }
        OrientationEventListener orientationEventListener = this.orEventListener;
        if (orientationEventListener != null) {
            orientationEventListener.enable();
        }
    }

    public final void stop() {
        OrientationEventListener orientationEventListener = this.orEventListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.activityRef = (WeakReference) ZeusTransformUtils.preCheckCast((Object) null, WeakReference.class, "com.byted.broadcast.lite");
        this.orientation = 1;
        this.screenOrientationType = 0;
        this.onRequestedOrientationListener = (OnRequestedOrientationListener) ZeusTransformUtils.preCheckCast((Object) null, OnRequestedOrientationListener.class, "com.byted.broadcast.lite");
    }

    private final void initListener() {
        WeakReference<Activity> weakReference = this.activityRef;
        if ((weakReference != null ? (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, "com.byted.broadcast.lite") : null) == null) {
            return;
        }
        WeakReference<Activity> weakReference2 = this.activityRef;
        if (weakReference2 == null) {
            l.a();
        }
        final Context context = (Context) ZeusTransformUtils.preCheckCast(weakReference2.get(), Context.class, "com.byted.broadcast.lite");
        this.orEventListener = (OrientationEventListener) ZeusTransformUtils.preCheckCast(new OrientationEventListener(this, context) { // from class: com.android.ttcjpaysdk.integrated.counter.utils.CJPayScreenOrientationUtil$initListener$1
            final /* synthetic */ CJPayScreenOrientationUtil this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    android.content.Context r4 = (android.content.Context) r4
                    r2.this$0 = r3
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.utils.CJPayScreenOrientationUtil$initListener$1.<init>(com.android.ttcjpaysdk.integrated.counter.utils.CJPayScreenOrientationUtil, android.content.Context):void");
            }

            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int rotation) {
                this.this$0.convert2Orientation(rotation);
            }
        }, OrientationEventListener.class, "com.byted.broadcast.lite");
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final void convert2Orientation(int rotation) {
        Activity activity;
        Activity activity2;
        Activity activity3;
        Activity activity4;
        Activity activity5;
        Activity activity6;
        OnRequestedOrientationListener onRequestedOrientationListener = this.onRequestedOrientationListener;
        if (onRequestedOrientationListener != null) {
            onRequestedOrientationListener.onScreenOrientationRotation(rotation);
        }
        if (this.screenOrientationType != 2) {
            return;
        }
        if ((rotation >= 0 && 45 >= rotation) || rotation > 315) {
            if (this.orientation != 1) {
                this.orientation = 1;
                WeakReference<Activity> weakReference = this.activityRef;
                if (weakReference == null || (activity6 = (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                l.b(activity6, "it");
                activity6.setRequestedOrientation(this.orientation);
                OnRequestedOrientationListener onRequestedOrientationListener2 = this.onRequestedOrientationListener;
                if (onRequestedOrientationListener2 != null) {
                    onRequestedOrientationListener2.onRequestedOrientationSet(this.orientation);
                    return;
                }
                return;
            }
            return;
        }
        if (46 <= rotation && 135 >= rotation) {
            if (this.orientation != 8) {
                this.orientation = 8;
                WeakReference<Activity> weakReference2 = this.activityRef;
                if (weakReference2 == null || (activity5 = (Activity) ZeusTransformUtils.preCheckCast(weakReference2.get(), Activity.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                l.b(activity5, "it");
                activity5.setRequestedOrientation(this.orientation);
                OnRequestedOrientationListener onRequestedOrientationListener3 = this.onRequestedOrientationListener;
                if (onRequestedOrientationListener3 != null) {
                    onRequestedOrientationListener3.onRequestedOrientationSet(this.orientation);
                    return;
                }
                return;
            }
            return;
        }
        if (136 <= rotation && 225 >= rotation) {
            if (this.orientation != 9) {
                this.orientation = 9;
                WeakReference<Activity> weakReference3 = this.activityRef;
                if (weakReference3 == null || (activity4 = (Activity) ZeusTransformUtils.preCheckCast(weakReference3.get(), Activity.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                l.b(activity4, "it");
                activity4.setRequestedOrientation(this.orientation);
                OnRequestedOrientationListener onRequestedOrientationListener4 = this.onRequestedOrientationListener;
                if (onRequestedOrientationListener4 != null) {
                    onRequestedOrientationListener4.onRequestedOrientationSet(this.orientation);
                    return;
                }
                return;
            }
            return;
        }
        if (226 <= rotation && 315 >= rotation) {
            if (this.orientation != 0) {
                this.orientation = 0;
                WeakReference<Activity> weakReference4 = this.activityRef;
                if (weakReference4 == null || (activity3 = (Activity) ZeusTransformUtils.preCheckCast(weakReference4.get(), Activity.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                l.b(activity3, "it");
                activity3.setRequestedOrientation(this.orientation);
                OnRequestedOrientationListener onRequestedOrientationListener5 = this.onRequestedOrientationListener;
                if (onRequestedOrientationListener5 != null) {
                    onRequestedOrientationListener5.onRequestedOrientationSet(this.orientation);
                    return;
                }
                return;
            }
            return;
        }
        if (rotation == -1) {
            WeakReference<Activity> weakReference5 = this.activityRef;
            if (weakReference5 == null || (activity2 = (Activity) ZeusTransformUtils.preCheckCast(weakReference5.get(), Activity.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            if (CJPayBasicUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite")) >= CJPayBasicUtils.getScreenHeight(activity2)) {
                if (this.orientation == 1) {
                    this.orientation = 0;
                    l.b(activity2, "it");
                    activity2.setRequestedOrientation(this.orientation);
                    OnRequestedOrientationListener onRequestedOrientationListener6 = this.onRequestedOrientationListener;
                    if (onRequestedOrientationListener6 != null) {
                        onRequestedOrientationListener6.onRequestedOrientationSet(this.orientation);
                        return;
                    }
                    return;
                }
                return;
            }
            this.orientation = 1;
            l.b(activity2, "it");
            activity2.setRequestedOrientation(this.orientation);
            OnRequestedOrientationListener onRequestedOrientationListener7 = this.onRequestedOrientationListener;
            if (onRequestedOrientationListener7 != null) {
                onRequestedOrientationListener7.onRequestedOrientationSet(this.orientation);
                return;
            }
            return;
        }
        if (this.orientation != 1) {
            this.orientation = 1;
            WeakReference<Activity> weakReference6 = this.activityRef;
            if (weakReference6 == null || (activity = (Activity) ZeusTransformUtils.preCheckCast(weakReference6.get(), Activity.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            l.b(activity, "it");
            activity.setRequestedOrientation(this.orientation);
            OnRequestedOrientationListener onRequestedOrientationListener8 = this.onRequestedOrientationListener;
            if (onRequestedOrientationListener8 != null) {
                onRequestedOrientationListener8.onRequestedOrientationSet(this.orientation);
            }
        }
    }

    public final void setOnRequestedOrientationListener(OnRequestedOrientationListener listener) {
        this.onRequestedOrientationListener = (OnRequestedOrientationListener) ZeusTransformUtils.wrapperContextForParams(listener, OnRequestedOrientationListener.class, "com.byted.broadcast.lite");
    }

    public final void synOrientation(int orientation) {
        this.orientation = orientation;
    }
}
