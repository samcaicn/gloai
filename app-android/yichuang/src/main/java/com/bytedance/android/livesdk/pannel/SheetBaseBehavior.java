package com.bytedance.android.livesdk.pannel;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livesdk.pannel.SheetPullUpProcessor;
import com.bytedance.android.livesdk.pannel.g;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: SheetBaseBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000 .*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0003./0B\u0007\b\u0016¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006B\u001b\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0014\u0010\"\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0012J\u0010\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020+H\u0016R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\u0012\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior;", "V", "Landroid/view/View;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "()V", "view", "(Landroid/view/View;)V", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isHideAble", "", "()Z", "setHideAble", "(Z)V", "mCallback", "Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior$SheetCallback;", "getMCallback", "()Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior$SheetCallback;", "setMCallback", "(Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior$SheetCallback;)V", "pullUpProcessor", "Lcom/bytedance/android/livesdk/pannel/SheetPullUpProcessor;", "skipCollapsed", "getSkipCollapsed", "setSkipCollapsed", "slideProcessor", "Lcom/bytedance/android/livesdk/pannel/SheetSlideProcessor;", "findFirstId", "", "parent", "Landroid/view/ViewGroup;", "findScrollingChild", "getCurrentView", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "setBottomSheetCallback", "", "callback", "setPeekHeight", "peekHeight", "", "setState", "state", "Companion", "SheetCallback", "State", "panel_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class SheetBaseBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public static final a c = new a(null);
    public g a;
    public SheetPullUpProcessor b;
    private boolean d;
    private b e;
    private boolean f;

    /* compiled from: SheetBaseBehavior.kt */
    @Retention(RetentionPolicy.SOURCE)
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior$State;", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface State {
    }

    /* compiled from: SheetBaseBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior$SheetCallback;", "", "onSlide", "", "var1", "Landroid/view/View;", "var2", "", "onStateChanged", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(View view, float f);

        void a(View view, int i);
    }

    public void a(int i) {
    }

    public void b(int i) {
    }

    /* compiled from: SheetBaseBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f\"\n\b\u0001\u0010\u0010*\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u0002H\u0010¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior$Companion;", "", "()V", "HIDE_FRICTION", "", "HIDE_THRESHOLD", "PEEK_HEIGHT_AUTO", "", "STATE_COLLAPSED", "STATE_DRAGGING", "STATE_EXPANDED", "STATE_HALF_EXPANDED", "STATE_HIDDEN", "STATE_SETTLING", "from", "Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior;", "V", "Landroid/view/View;", "view", "(Landroid/view/View;)Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior;", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final <V extends View> SheetBaseBehavior<?> a(V v) {
            if (v == null) {
                l.a();
            }
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            if (!ZeusTransformUtils.instanceOf(layoutParams, CoordinatorLayout.LayoutParams.class)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("The view is not a child of CoordinatorLayout"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, CoordinatorLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBehavior();
            if (!ZeusTransformUtils.instanceOf(behavior, SheetBaseBehavior.class)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("The view is not associated with BottomSheetBehavior"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return (SheetBaseBehavior) ZeusTransformUtils.preCheckCast(behavior, SheetBaseBehavior.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public final void b(boolean z) {
        this.d = z;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* renamed from: m, reason: from getter */
    public final b getE() {
        return this.e;
    }

    public final void c(boolean z) {
        this.f = z;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    /* compiled from: SheetBaseBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/pannel/SheetBaseBehavior$slideProcessor$1", "Lcom/bytedance/android/livesdk/pannel/SheetSlideProcessor;", "disableDragDown", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements g {
        @Override // com.bytedance.android.livesdk.pannel.g
        public boolean a() {
            return false;
        }

        @Override // com.bytedance.android.livesdk.pannel.g
        public /* synthetic */ boolean a(int i) {
            return g.CC.$default$a(this, i);
        }

        d() {
        }
    }

    /* compiled from: SheetBaseBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/pannel/SheetBaseBehavior$pullUpProcessor$1", "Lcom/bytedance/android/livesdk/pannel/SheetPullUpProcessor;", "enablePullUp", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements SheetPullUpProcessor {
        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean a() {
            return false;
        }

        c() {
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean a(MotionEvent motionEvent) {
            l.d(motionEvent, Api.KEY_V1);
            return SheetPullUpProcessor.a.a(this, motionEvent);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean b() {
            return SheetPullUpProcessor.a.b(this);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean c() {
            return SheetPullUpProcessor.a.a(this);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean d() {
            return SheetPullUpProcessor.a.c(this);
        }

        @Override // com.bytedance.android.livesdk.pannel.SheetPullUpProcessor
        public boolean e() {
            return SheetPullUpProcessor.a.d(this);
        }
    }

    public SheetBaseBehavior() {
        this.a = (g) ZeusTransformUtils.preCheckCast(new d(), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (SheetPullUpProcessor) ZeusTransformUtils.preCheckCast(new c(), SheetPullUpProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public SheetBaseBehavior(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = (g) ZeusTransformUtils.preCheckCast(new d(), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (SheetPullUpProcessor) ZeusTransformUtils.preCheckCast(new c(), SheetPullUpProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(b bVar) {
        this.e = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final View a(View view) {
        View a2;
        if (view == null) {
            return null;
        }
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (ZeusTransformUtils.instanceOf(view, ViewPager.class)) {
            View a3 = a((ViewPager) ZeusTransformUtils.preCheckCast(view, ViewPager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (a3 == null || (a2 = a(a3)) == null || a2.getVisibility() != 0) {
                return null;
            }
            return a2;
        }
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            int childCount = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View a4 = a(((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildAt(i));
                if (a4 != null) {
                    return a4;
                }
            }
        }
        return null;
    }

    private final View a(ViewPager viewPager) {
        int currentItem = viewPager.getCurrentItem();
        int childCount = viewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewPager.getChildAt(i);
            l.b(childAt, "child");
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.support.v4.view.ViewPager.LayoutParams");
            }
            ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewPager.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                Field declaredField = layoutParams2.getClass().getDeclaredField("position");
                l.b(declaredField, "positionF");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(layoutParams2);
                if (!layoutParams2.isDecor && ZeusTransformUtils.instanceOf(obj, Integer.class) && currentItem == ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()) {
                    return childAt;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    public final String a(ViewGroup viewGroup) {
        l.d(viewGroup, "parent");
        Resources resources = ZeusTransformUtils.getResources(viewGroup, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (viewGroup.getId() != -1 && resources != null) {
            String resourceEntryName = resources.getResourceEntryName(viewGroup.getId());
            if (!l.a("ttlive_design_bottom_sheet", resourceEntryName)) {
                l.b(resourceEntryName, "idStr");
                return resourceEntryName;
            }
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (ZeusTransformUtils.instanceOf(childAt, ViewGroup.class)) {
                return a((ViewGroup) ZeusTransformUtils.preCheckCast(childAt, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            l.b(childAt, "child");
            if (childAt.getId() != -1) {
                if (resources == null) {
                    l.a();
                }
                String resourceEntryName2 = resources.getResourceEntryName(childAt.getId());
                l.b(resourceEntryName2, "resources!!.getResourceEntryName(child.id)");
                return resourceEntryName2;
            }
        }
        return "";
    }
}
