package com.bytedance.android.livesdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.KeyCharacterMap;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: MessageTextUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/livesdk/utils/MessageTextUtils;", "", "()V", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.MessageTextUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MessageTextUtils {
    public static final a a = new a(null);

    /* compiled from: MessageTextUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0010\u0010\t\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u000f\u001a\u00020\nJ\u0010\u0010\u0010\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u001f\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/utils/MessageTextUtils$Companion;", "", "()V", "addListenerForNavigationBarV20", "", "activity", "Landroid/app/Activity;", "onNavigationStateListener", "Lcom/bytedance/android/livesdk/utils/MessageTextUtils$Companion$OnNavigationStateListener;", "checkNavigationBarEarlierThan19", "", "getNavigationHeight", "", "Landroid/content/Context;", "isNavigationBarExistForFirstTime", "isZ6", "removeListenerForNavigationBar", "switchPortraitHeight", "view", "Landroid/view/View;", "newHeight", "(Landroid/view/View;Ljava/lang/Integer;)V", "OnNavigationStateListener", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.MessageTextUtils$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(View view, Integer num) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…EN_HEIGHT_OPTIMIZE_ENABLE");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num2 == null || num2.intValue() != 1 || view == null || num == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = num.intValue();
            }
            view.setLayoutParams(layoutParams);
        }

        public final boolean a(Activity activity) {
            int childCount;
            Window window;
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View decorView = (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : window.getDecorView();
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(decorView, ViewGroup.class) ? decorView : null, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (viewGroup != null && activity2 != null && ZeusTransformUtils.getResources(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) != null && (childCount = viewGroup.getChildCount()) >= 0) {
                int i = 0;
                while (true) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != null) {
                        try {
                            String resourceEntryName = ZeusTransformUtils.getResources(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getResourceEntryName(childAt.getId());
                            kotlin.jvm.internal.l.b(resourceEntryName, "activity.resources.getResourceEntryName(child.id)");
                            if (childAt.getId() != -1 && kotlin.jvm.internal.l.a("navigationBarBackground", resourceEntryName)) {
                                return true;
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (i == childCount) {
                        break;
                    }
                    i++;
                }
            }
            return false;
        }

        public final int a(Context context) {
            Resources resources;
            int identifier;
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (context2 != null && (identifier = ZeusTransformUtils.getIdentifier((resources = ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), "navigation_bar_height", "dimen", "android", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) > 0) {
                return resources.getDimensionPixelSize(identifier);
            }
            return 0;
        }

        public final boolean b(Activity activity) {
            WindowManager windowManager;
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (Build.VERSION.SDK_INT >= 20) {
                return false;
            }
            r4 = null;
            Display display = null;
            if (Build.VERSION.SDK_INT >= 17) {
                if (activity2 != null && (windowManager = activity2.getWindowManager()) != null) {
                    display = windowManager.getDefaultDisplay();
                }
                Point point = new Point();
                Point point2 = new Point();
                if (display != null) {
                    display.getSize(point);
                }
                if (display != null) {
                    display.getRealSize(point2);
                }
                if (point2.y == point.y) {
                    return false;
                }
            } else {
                ViewConfiguration viewConfiguration = ViewConfiguration.get((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                Boolean valueOf = viewConfiguration != null ? Boolean.valueOf(viewConfiguration.hasPermanentMenuKey()) : null;
                boolean deviceHasKey = KeyCharacterMap.deviceHasKey(4);
                if (kotlin.jvm.internal.l.a(valueOf, true) || deviceHasKey) {
                    return false;
                }
            }
            return true;
        }

        public final boolean a() {
            return kotlin.e.n.a("vivo", Build.MANUFACTURER, true) && kotlin.e.n.a("v1963a", Build.MODEL, true);
        }
    }
}
