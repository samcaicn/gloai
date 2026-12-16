package com.bytedance.android.livesdkapi.model;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: InnerContextEntity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 C2\u00020\u0001:\u0003CDEB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB\u001f\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0013\u0010:\u001a\u00020\r2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0006\u0010<\u001a\u00020=J\b\u0010>\u001a\u0004\u0018\u00010\u0003J\u0012\u0010?\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010@\u001a\u000205H\u0016J\u0006\u0010A\u001a\u00020\rJ\b\u0010B\u001a\u00020%H\u0016R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R:\u0010#\u001a\"\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0018\u00010$j\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0018\u0001`&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006F"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/InnerContextEntity;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "fragment", "Landroidx/fragment/app/DialogFragment;", "rootView", "Landroid/widget/FrameLayout;", "(Landroid/support/v4/app/DialogFragment;Landroid/widget/FrameLayout;)V", "context", "Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager$AutoFloatEnable;", "isWrapper", "", "(Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager$AutoFloatEnable;Landroid/widget/FrameLayout;Z)V", "activityRef", "Ljava/lang/ref/WeakReference;", "getActivityRef", "()Ljava/lang/ref/WeakReference;", "setActivityRef", "(Ljava/lang/ref/WeakReference;)V", "autoFloatContext", "getAutoFloatContext", "()Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager$AutoFloatEnable;", "setAutoFloatContext", "(Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager$AutoFloatEnable;)V", "dataSource", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$FloatWindowDataSource;", "getDataSource", "()Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$FloatWindowDataSource;", "setDataSource", "(Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$FloatWindowDataSource;)V", "fragmentRef", "getFragmentRef", "setFragmentRef", "mobParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getMobParams", "()Ljava/util/HashMap;", "setMobParams", "(Ljava/util/HashMap;)V", "requestPage", "getRequestPage", "()Ljava/lang/String;", "setRequestPage", "(Ljava/lang/String;)V", "getRootView", "()Landroid/widget/FrameLayout;", "setRootView", "(Landroid/widget/FrameLayout;)V", "type", "", "getType", "()I", "setType", "(I)V", "equals", "other", "finish", "", "getActivity", "getActivityRoot", "hashCode", "isEmpty", "toString", "Companion", "FloatWindowDataSource", "InnerFloatExtra", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class InnerContextEntity {
    public static final int TYPE_ACTIVITY = 1;
    public static final int TYPE_AUTO = 3;
    public static final int TYPE_FRAGMENT = 2;
    private WeakReference<Activity> activityRef;
    private IVideoFloatManager.AutoFloatEnable autoFloatContext;
    private FloatWindowDataSource dataSource;
    private WeakReference<DialogFragment> fragmentRef;
    private HashMap<String, String> mobParams;
    private String requestPage;
    private FrameLayout rootView;
    private int type;

    /* compiled from: InnerContextEntity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\tH&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$FloatWindowDataSource;", "", "getRoomData", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "runAfterDataReady", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "action", "Lkotlin/Function1;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface FloatWindowDataSource {
        Room getRoomData();

        void runAfterDataReady(LifecycleOwner lifecycleOwner, Function1<? super Room, ab> action);
    }

    public final WeakReference<Activity> getActivityRef() {
        return this.activityRef;
    }

    public final void setActivityRef(WeakReference<Activity> weakReference) {
        this.activityRef = weakReference;
    }

    public final WeakReference<DialogFragment> getFragmentRef() {
        return this.fragmentRef;
    }

    public final void setFragmentRef(WeakReference<DialogFragment> weakReference) {
        this.fragmentRef = weakReference;
    }

    public final IVideoFloatManager.AutoFloatEnable getAutoFloatContext() {
        return this.autoFloatContext;
    }

    public final void setAutoFloatContext(IVideoFloatManager.AutoFloatEnable autoFloatEnable) {
        this.autoFloatContext = (IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.wrapperContextForParams(autoFloatEnable, IVideoFloatManager.AutoFloatEnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final void setRequestPage(String str) {
        l.d(str, "<set-?>");
        this.requestPage = str;
    }

    public final FrameLayout getRootView() {
        return this.rootView;
    }

    public final void setRootView(FrameLayout frameLayout) {
        this.rootView = frameLayout;
    }

    public final FloatWindowDataSource getDataSource() {
        return this.dataSource;
    }

    public final void setDataSource(FloatWindowDataSource floatWindowDataSource) {
        this.dataSource = (FloatWindowDataSource) ZeusTransformUtils.wrapperContextForParams(floatWindowDataSource, FloatWindowDataSource.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final HashMap<String, String> getMobParams() {
        return this.mobParams;
    }

    public final void setMobParams(HashMap<String, String> hashMap) {
        this.mobParams = hashMap;
    }

    public InnerContextEntity(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(activity2, "activity");
        this.type = 1;
        this.requestPage = "";
        this.activityRef = new WeakReference<>(activity2);
        this.rootView = getActivityRoot(activity2);
        this.type = 1;
    }

    public InnerContextEntity(DialogFragment dialogFragment, FrameLayout frameLayout) {
        Window window;
        l.d(dialogFragment, "fragment");
        this.type = 1;
        this.requestPage = "";
        this.fragmentRef = new WeakReference<>(dialogFragment);
        Dialog dialog = dialogFragment.getDialog();
        View decorView = (dialog == null || (window = dialog.getWindow()) == null) ? null : window.getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(decorView, FrameLayout.class) ? decorView : null, FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.rootView = frameLayout2 != null ? frameLayout2 : frameLayout;
        this.type = 2;
    }

    public InnerContextEntity(IVideoFloatManager.AutoFloatEnable autoFloatEnable, FrameLayout frameLayout, boolean z) {
        IVideoFloatManager.AutoFloatEnable autoFloatEnable2 = (IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.wrapperContextForParams(autoFloatEnable, IVideoFloatManager.AutoFloatEnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(autoFloatEnable2, "context");
        l.d(frameLayout, "rootView");
        this.type = 1;
        this.requestPage = "";
        this.autoFloatContext = autoFloatEnable2;
        this.rootView = frameLayout;
        this.type = 3;
    }

    public final void finish() {
        Activity activity;
        DialogFragment dialogFragment;
        IVideoFloatManager.AutoFloatEnable autoFloatEnable;
        int i = this.type;
        if (i == 1) {
            WeakReference<Activity> weakReference = this.activityRef;
            if (weakReference == null || (activity = (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            activity.finish();
            return;
        }
        if (i != 2) {
            if (i == 3 && (autoFloatEnable = this.autoFloatContext) != null) {
                autoFloatEnable.finish();
                return;
            }
            return;
        }
        WeakReference<DialogFragment> weakReference2 = this.fragmentRef;
        if (weakReference2 == null || (dialogFragment = (DialogFragment) ZeusTransformUtils.preCheckCast(weakReference2.get(), DialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        dialogFragment.dismissAllowingStateLoss();
    }

    public final Activity getActivity() {
        DialogFragment dialogFragment;
        int i = this.type;
        FragmentActivity fragmentActivity = null;
        if (i == 1) {
            WeakReference<Activity> weakReference = this.activityRef;
            if (weakReference != null) {
                return (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return null;
        }
        if (i != 2) {
            return null;
        }
        WeakReference<DialogFragment> weakReference2 = this.fragmentRef;
        if (weakReference2 != null && (dialogFragment = (DialogFragment) ZeusTransformUtils.preCheckCast(weakReference2.get(), DialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dialogFragment.getActivity(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return (Activity) ZeusTransformUtils.preCheckCast(fragmentActivity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final boolean isEmpty() {
        int i = this.type;
        if (i == 1) {
            WeakReference<Activity> weakReference = this.activityRef;
            if ((weakReference != null ? (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null) != null) {
                return false;
            }
        } else if (i == 2) {
            WeakReference<DialogFragment> weakReference2 = this.fragmentRef;
            if ((weakReference2 != null ? (DialogFragment) ZeusTransformUtils.preCheckCast(weakReference2.get(), DialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null) != null) {
                return false;
            }
        } else if (i == 3 && this.autoFloatContext != null) {
            return false;
        }
        return true;
    }

    private final FrameLayout getActivityRoot(Activity activity) {
        View decorView;
        Window window = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        FrameLayout frameLayout = (window == null || (decorView = window.getDecorView()) == null) ? null : (FrameLayout) ZeusTransformUtils.preCheckCast(decorView.findViewById(R.id.content), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(frameLayout, FrameLayout.class)) {
            return frameLayout;
        }
        return null;
    }

    public boolean equals(Object other) {
        InnerContextEntity innerContextEntity = (InnerContextEntity) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(other, InnerContextEntity.class) ? null : other, InnerContextEntity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (innerContextEntity == null) {
            return false;
        }
        int i = innerContextEntity.type;
        int i2 = this.type;
        if (i != i2) {
            return false;
        }
        if (i2 == 1) {
            WeakReference<Activity> weakReference = ((InnerContextEntity) ZeusTransformUtils.preCheckCast(other, InnerContextEntity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).activityRef;
            Activity activity = weakReference != null ? (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            WeakReference<Activity> weakReference2 = this.activityRef;
            return l.a(activity, weakReference2 != null ? (Activity) ZeusTransformUtils.preCheckCast(weakReference2.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
        }
        if (i2 != 2) {
            if (i2 == 3) {
                return l.a(((InnerContextEntity) ZeusTransformUtils.preCheckCast(other, InnerContextEntity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).autoFloatContext, this.autoFloatContext);
            }
            return super.equals(other);
        }
        WeakReference<DialogFragment> weakReference3 = ((InnerContextEntity) ZeusTransformUtils.preCheckCast(other, InnerContextEntity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fragmentRef;
        DialogFragment dialogFragment = weakReference3 != null ? (DialogFragment) ZeusTransformUtils.preCheckCast(weakReference3.get(), DialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        WeakReference<DialogFragment> weakReference4 = this.fragmentRef;
        return l.a(dialogFragment, weakReference4 != null ? (DialogFragment) ZeusTransformUtils.preCheckCast(weakReference4.get(), DialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
    }

    public int hashCode() {
        Activity activity;
        DialogFragment dialogFragment;
        int i = this.type;
        if (i == 1) {
            WeakReference<Activity> weakReference = this.activityRef;
            return (weakReference == null || (activity = (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? super.hashCode() : activity.hashCode();
        }
        if (i == 2) {
            WeakReference<DialogFragment> weakReference2 = this.fragmentRef;
            return (weakReference2 == null || (dialogFragment = (DialogFragment) ZeusTransformUtils.preCheckCast(weakReference2.get(), DialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? super.hashCode() : dialogFragment.hashCode();
        }
        if (i == 3) {
            IVideoFloatManager.AutoFloatEnable autoFloatEnable = this.autoFloatContext;
            return autoFloatEnable != null ? autoFloatEnable.hashCode() : super.hashCode();
        }
        return super.hashCode();
    }

    /* compiled from: InnerContextEntity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR:\u0010\n\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u0001`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$InnerFloatExtra;", "", "()V", "enterRoomId", "", "getEnterRoomId", "()Ljava/lang/Long;", "setEnterRoomId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "mobParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getMobParams", "()Ljava/util/HashMap;", "setMobParams", "(Ljava/util/HashMap;)V", "requestPage", "getRequestPage", "()Ljava/lang/String;", "setRequestPage", "(Ljava/lang/String;)V", "clear", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class InnerFloatExtra {
        private Long enterRoomId;
        private HashMap<String, String> mobParams;
        private String requestPage = "";

        public final String getRequestPage() {
            return this.requestPage;
        }

        public final void setRequestPage(String str) {
            l.d(str, "<set-?>");
            this.requestPage = str;
        }

        public final Long getEnterRoomId() {
            return this.enterRoomId;
        }

        public final void setEnterRoomId(Long l) {
            this.enterRoomId = l;
        }

        public final HashMap<String, String> getMobParams() {
            return this.mobParams;
        }

        public final void setMobParams(HashMap<String, String> hashMap) {
            this.mobParams = hashMap;
        }

        public final void clear() {
            this.enterRoomId = (Long) ZeusTransformUtils.preCheckCast((Object) null, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.mobParams = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public String toString() {
        Activity activity;
        String activity2;
        DialogFragment dialogFragment;
        String dialogFragment2;
        String obj;
        int i = this.type;
        if (i == 1) {
            WeakReference<Activity> weakReference = this.activityRef;
            return (weakReference == null || (activity = (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (activity2 = activity.toString()) == null) ? super.toString() : activity2;
        }
        if (i == 2) {
            WeakReference<DialogFragment> weakReference2 = this.fragmentRef;
            return (weakReference2 == null || (dialogFragment = (DialogFragment) ZeusTransformUtils.preCheckCast(weakReference2.get(), DialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (dialogFragment2 = dialogFragment.toString()) == null) ? super.toString() : dialogFragment2;
        }
        if (i == 3) {
            IVideoFloatManager.AutoFloatEnable autoFloatEnable = this.autoFloatContext;
            return (autoFloatEnable == null || (obj = autoFloatEnable.toString()) == null) ? super.toString() : obj;
        }
        return super.toString();
    }
}
