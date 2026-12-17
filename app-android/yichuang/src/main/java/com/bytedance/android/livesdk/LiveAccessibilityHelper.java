package com.bytedance.android.livesdk;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: LiveAccessibilityHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0007J.\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\\LiveAccessibilityHelper\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007J\u001c\u0010\r\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u001a\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J(\u0010\u0016\u001a\u00020\u00042\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/LiveAccessibilityHelper;", "", "()V", "addContentDescription", "", "view", "Landroid/view/View;", "description", "", "isButton", "", "addContentDescriptionWithSelectedStatus", "isSelected", "compatToolbarButton", "button", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "getRedPacketCountDownTipStr", "countDown", "", "context", "Landroid/content/Context;", "isA11yEnable", "logIsA11yEnable", "logMap", "", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.LiveAccessibilityHelper, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveAccessibilityHelper {
    public static final LiveAccessibilityHelper a = new LiveAccessibilityHelper();

    private LiveAccessibilityHelper() {
    }

    /* compiled from: LiveAccessibilityHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/LiveAccessibilityHelper$addContentDescription$1", "Landroidx/core/view/AccessibilityDelegateCompat;", "onInitializeAccessibilityNodeInfo", "", "host", "Landroid/view/View;", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.LiveAccessibilityHelper$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends AccessibilityDelegateCompat {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
            super.onInitializeAccessibilityNodeInfo(host, info);
            if (info == null) {
                return;
            }
            info.setContentDescription((CharSequence) ZeusTransformUtils.preCheckCast(this.a, CharSequence.class, "com.byted.broadcast.lite"));
            info.setClassName((CharSequence) ZeusTransformUtils.preCheckCast(Button.class.getName(), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    @JvmStatic
    public static final void a(View view, String str) {
        if (view == null || str == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, (AccessibilityDelegateCompat) ZeusTransformUtils.preCheckCast(new a(str), AccessibilityDelegateCompat.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveAccessibilityHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/LiveAccessibilityHelper$addContentDescription$2", "Landroidx/core/view/AccessibilityDelegateCompat;", "onInitializeAccessibilityNodeInfo", "", "host", "Landroid/view/View;", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.LiveAccessibilityHelper$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AccessibilityDelegateCompat {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;

        b(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
            super.onInitializeAccessibilityNodeInfo(host, info);
            if (info == null) {
                return;
            }
            info.setContentDescription((CharSequence) ZeusTransformUtils.preCheckCast(this.a, CharSequence.class, "com.byted.broadcast.lite"));
            if (this.b) {
                info.setClassName((CharSequence) ZeusTransformUtils.preCheckCast(Button.class.getName(), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @JvmStatic
    public static final void a(View view, String str, boolean z) {
        if (view == null || str == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, (AccessibilityDelegateCompat) ZeusTransformUtils.preCheckCast(new b(str, z), AccessibilityDelegateCompat.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void a(View view, ToolbarButton toolbarButton) {
        if (view == null || toolbarButton == null) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "view.context");
        Resources resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite");
        int i = g.a[toolbarButton.ordinal()];
        if (i == 1) {
            a(view, resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_toolbar_more, "string", "ttlive_a11y_toolbar_more")));
        } else {
            if (i != 2) {
                return;
            }
            a(view, resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_toolbar_gift, "string", "ttlive_a11y_toolbar_gift")));
        }
    }

    @JvmStatic
    public static final void a(Map<String, String> map, Context context) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || map2 == null) {
            return;
        }
        map2.put("is_from_read", a.a(context2) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
    }

    private final boolean a(Context context) {
        Object systemService = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("accessibility");
        if (!ZeusTransformUtils.instanceOf(systemService, AccessibilityManager.class)) {
            systemService = null;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) ZeusTransformUtils.preCheckCast(systemService, AccessibilityManager.class, "com.byted.broadcast.lite");
        if (accessibilityManager != null) {
            return accessibilityManager.isTouchExplorationEnabled();
        }
        return false;
    }

    /* compiled from: LiveAccessibilityHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/LiveAccessibilityHelper$addContentDescriptionWithSelectedStatus$1", "Landroidx/core/view/AccessibilityDelegateCompat;", "onInitializeAccessibilityNodeInfo", "", "host", "Landroid/view/View;", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.LiveAccessibilityHelper$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends AccessibilityDelegateCompat {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;

        c(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }

        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
            super.onInitializeAccessibilityNodeInfo(host, info);
            if (info == null) {
                return;
            }
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.a, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence == null || charSequence.length() == 0)) {
                info.setContentDescription((CharSequence) ZeusTransformUtils.preCheckCast(this.a, CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (this.b) {
                info.setClassName((CharSequence) ZeusTransformUtils.preCheckCast(Button.class.getName(), CharSequence.class, "com.byted.broadcast.lite"));
            }
            info.setSelected(this.c);
        }
    }

    @JvmStatic
    public static final void a(View view, String str, boolean z, boolean z2) {
        if (view == null || str == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, (AccessibilityDelegateCompat) ZeusTransformUtils.preCheckCast(new c(str, z2, z), AccessibilityDelegateCompat.class, "com.byted.broadcast.lite"));
    }
}
