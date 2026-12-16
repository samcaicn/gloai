package com.android.ttcjpaysdk.base.framework;

import android.app.Activity;
import android.content.Context;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishAllBindCardPageEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishAllH5Event;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishAllSingleFragmentActivityEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: CJPayActivityManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0012\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0012\u0010\u0010\u001a\u00020\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rJ\u0010\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0012\u0010\u0014\u001a\u00020\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rJ\u0010\u0010\u0015\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0016\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0017\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/CJPayActivityManager;", "", "()V", "activityStack", "Ljava/util/Stack;", "Landroid/app/Activity;", "addActivity", "", "activity", "allowCaptureScreen", "containActivityClass", "", "cls", "Ljava/lang/Class;", "currentActivity", "disallowCaptureScreen", "finishActivityClass", "finishAll", "context", "Landroid/content/Context;", "finishAllActivityClass", "finishAllExceptH5", "finishAllWithOutH5page", "finishBindCard", "removeActivity", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayActivityManager {
    public static final CJPayActivityManager INSTANCE = new CJPayActivityManager();
    private static Stack<Activity> activityStack = new Stack<>();

    private CJPayActivityManager() {
    }

    public final boolean containActivityClass(Class<?> cls) {
        l.d(cls, "cls");
        Stack<Activity> stack = activityStack;
        if (stack == null) {
            return false;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(stack, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            if (l.a(((Activity) ZeusTransformUtils.preCheckCast(it.next(), Activity.class, "com.byted.broadcast.lite")).getClass(), cls)) {
                return true;
            }
        }
        return false;
    }

    public final void addActivity(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        Stack<Activity> stack = activityStack;
        if (stack != null) {
            stack.add(activity2);
        }
    }

    public final Activity currentActivity() {
        Stack<Activity> stack = activityStack;
        if (stack == null) {
            return null;
        }
        if (!(!stack.empty())) {
            stack = null;
        }
        if (stack != null) {
            return (Activity) ZeusTransformUtils.preCheckCast(stack.peek(), Activity.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public final void removeActivity(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        Stack<Activity> stack = activityStack;
        if (stack != null) {
            stack.remove(activity2);
        }
    }

    public final void finishActivityClass(Class<?> cls) {
        l.d(cls, "cls");
        Stack<Activity> stack = activityStack;
        if (stack != null) {
            if (stack == null || stack.size() != 0) {
                Stack<Activity> stack2 = activityStack;
                if (stack2 == null) {
                    l.a();
                }
                for (int size = stack2.size(); size >= 0; size--) {
                    Stack<Activity> stack3 = activityStack;
                    if (stack3 == null) {
                        l.a();
                    }
                    if (l.a(((Activity) ZeusTransformUtils.preCheckCast(stack3.get(size), Activity.class, "com.byted.broadcast.lite")).getClass(), cls)) {
                        Stack<Activity> stack4 = activityStack;
                        if (stack4 == null) {
                            l.a();
                        }
                        Activity activity = stack4.get(size);
                        l.b(activity, "activityStack!!.get(index)");
                        if (!((Activity) ZeusTransformUtils.preCheckCast(activity, Activity.class, "com.byted.broadcast.lite")).isFinishing()) {
                            Stack<Activity> stack5 = activityStack;
                            if (stack5 == null) {
                                l.a();
                            }
                            ((Activity) ZeusTransformUtils.preCheckCast(stack5.get(size), Activity.class, "com.byted.broadcast.lite")).finish();
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void finishAllActivityClass(Class<?> cls) {
        l.d(cls, "cls");
        Stack<Activity> stack = activityStack;
        if (stack != null) {
            if (stack == null || stack.size() != 0) {
                Stack<Activity> stack2 = activityStack;
                if (stack2 == null) {
                    l.a();
                }
                Iterator<Activity> it = stack2.iterator();
                l.b(it, "activityStack!!.iterator()");
                while (it.hasNext()) {
                    Activity activity = (Activity) ZeusTransformUtils.preCheckCast(it.next(), Activity.class, "com.byted.broadcast.lite");
                    if (l.a(activity.getClass(), cls)) {
                        l.b(activity, "tempActivity");
                        if (!activity.isFinishing()) {
                            activity.finish();
                        }
                    }
                }
            }
        }
    }

    public final void finishAll(Context context) {
        if (((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayFinishAllH5Event(), BaseEvent.class, "com.byted.broadcast.lite"));
        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayFinishAllSingleFragmentActivityEvent(), BaseEvent.class, "com.byted.broadcast.lite"));
        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayFinishAllBindCardPageEvent(), BaseEvent.class, "com.byted.broadcast.lite"));
    }

    public final void finishAllExceptH5(Context context) {
        if (((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayFinishAllSingleFragmentActivityEvent(), BaseEvent.class, "com.byted.broadcast.lite"));
        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayFinishAllBindCardPageEvent(), BaseEvent.class, "com.byted.broadcast.lite"));
    }

    public final void finishAllWithOutH5page(Context context) {
        if (((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayFinishAllSingleFragmentActivityEvent(), BaseEvent.class, "com.byted.broadcast.lite"));
        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayFinishAllBindCardPageEvent(), BaseEvent.class, "com.byted.broadcast.lite"));
    }

    public final void finishBindCard(Context context) {
        if (((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayFinishAllBindCardPageEvent(), BaseEvent.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void disallowCaptureScreen(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        if (!l.a("local_test", CJPayHostInfo.channel)) {
            ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").addFlags(8192);
        }
    }

    @JvmStatic
    public static final void allowCaptureScreen(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        if (!l.a("local_test", CJPayHostInfo.channel)) {
            ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").clearFlags(8192);
        }
    }
}
