package com.bytedance.android.livesdk.widget.gesture;

import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: BrightnessView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0012H\u0016J\u000f\u0010 \u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\fH\u0016J\b\u0010#\u001a\u00020\u0016H\u0016J\b\u0010$\u001a\u00020\u0016H\u0016J\u000f\u0010%\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0002\u0010!J\b\u0010&\u001a\u00020\bH\u0002J\b\u0010'\u001a\u00020\u0016H\u0016J\b\u0010(\u001a\u00020\u0014H\u0016J\b\u0010)\u001a\u00020\u0014H\u0016J\b\u0010*\u001a\u00020\u0018H\u0002J\b\u0010+\u001a\u00020\u0018H\u0016J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u0016H\u0016J\b\u0010.\u001a\u00020\u0018H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/widget/gesture/BrightnessView;", "Lcom/bytedance/android/livesdk/widget/gesture/IndicatorView;", "Lcom/bytedance/android/livesdk/widget/gesture/IBrightnessView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "ICON_ARRAY", "", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mWindow", "Landroid/view/Window;", "afterUserAction", "", "newValue", "", "applyGestureValue", "", "beforeUserAction", "bindDataCenter", "dataCenter", "bindRoom", "room", "bindWindow", "window", "getGestureCacheValue", "()Ljava/lang/Float;", "getIconArray", "getMaxValue", "getMinValue", "getSystemCacheValue", "getSystemMaxBrightnessRaw", "getSystemValue", "isBrightnessAdjusted", "isNewRoom", "onFirstAdjustment", "recoverSystemValue", "setValue", "value", "updateSystemCacheValue", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BrightnessView extends IndicatorView implements IBrightnessView {
    public static final a a = new a(null);
    private final int[] c;
    private Window d;
    private Room e;
    private com.bytedance.ies.sdk.widgets.a f;

    public BrightnessView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, 0, 12, null);
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    /* renamed from: getMaxValue */
    public float getE() {
        return 1.0f;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getMinValue() {
        return 0.0f;
    }

    public /* synthetic */ BrightnessView(Context context, AttributeSet attributeSet, int i, int i2, int i3, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i3 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BrightnessView(android.content.Context r9, android.util.AttributeSet r10, int r11, int r12) {
        /*
            r8 = this;
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r12, r0)
            r2 = r9
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Class<android.util.AttributeSet> r9 = android.util.AttributeSet.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r9, r0)
            r3 = r9
            android.util.AttributeSet r3 = (android.util.AttributeSet) r3
            java.lang.String r9 = "ctx"
            kotlin.jvm.internal.l.d(r2, r9)
            r5 = 0
            r6 = 8
            r7 = 0
            r1 = r8
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r9 = 3
            int[] r9 = new int[r9]
            int r10 = com.byted.broadcast.lite.R.drawable.ttlive_ic_light_small
            java.lang.String r11 = "drawable"
            java.lang.String r12 = "ttlive_ic_light_small"
            int r10 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r10, r11, r12)
            r12 = 0
            r9[r12] = r10
            int r10 = com.byted.broadcast.lite.R.drawable.ttlive_ic_light_medium
            java.lang.String r12 = "ttlive_ic_light_medium"
            int r10 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r10, r11, r12)
            r12 = 1
            r9[r12] = r10
            int r10 = com.byted.broadcast.lite.R.drawable.ttlive_ic_light_large
            java.lang.String r12 = "ttlive_ic_light_large"
            int r10 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r10, r11, r12)
            r11 = 2
            r9[r11] = r10
            r8.c = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.gesture.BrightnessView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* compiled from: BrightnessView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/widget/gesture/BrightnessView$Companion;", "", "()V", "BRIGHTNESS_MAX_VALUE", "", "BRIGHTNESS_MIN_VALUE", "OFFICAL_MAX_RAW", "", "TAG", "", "XIAOMI_MAX_RAW", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getSystemValue() {
        WindowManager.LayoutParams attributes;
        Window window = this.d;
        float minValue = (window == null || (attributes = window.getAttributes()) == null) ? getMinValue() : attributes.screenBrightness;
        if (minValue == -1.0f) {
            try {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(context, "context");
                int i = Settings.System.getInt(context.getContentResolver(), "screen_brightness");
                int systemMaxBrightnessRaw = getSystemMaxBrightnessRaw();
                if (Math.abs(i) >= systemMaxBrightnessRaw) {
                    systemMaxBrightnessRaw = BytePatchException.ErrorCode.modifySameFile;
                }
                minValue = i / systemMaxBrightnessRaw;
                Logger.d("BrightnessView", "getSystemValue, not yet overridden, rawValue=" + i + ", value=" + minValue);
            } catch (Throwable th) {
                Logger.d("BrightnessView", "getSystemValue, failed due to: " + th.getMessage());
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getSystemValue, window is null=");
        sb.append(this.d == null);
        sb.append(", value=");
        sb.append(minValue);
        Logger.d("BrightnessView", sb.toString());
        return minValue;
    }

    private final int getSystemMaxBrightnessRaw() {
        try {
            Resources system = Resources.getSystem();
            int identifier = ZeusTransformUtils.getIdentifier(system, "config_screenBrightnessSettingMaximum", "integer", "android", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (identifier != 0) {
                return system.getInteger(identifier);
            }
            return 255;
        } catch (Exception e) {
            Logger.d("BrightnessView", "getSystemMaxBrightnessRaw, failed due to: " + e.getMessage());
            return 255;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public void a() {
        super.a();
        j();
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public boolean a(float f) {
        if (!super.a(f)) {
            return false;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        if (aVar == null) {
            return true;
        }
        aVar.c("data_gesture_brightness_value", (Object) Float.valueOf(f));
        return true;
    }

    private final void j() {
        com.bytedance.ies.sdk.widgets.a aVar;
        if (!b() || (aVar = this.f) == null) {
            return;
        }
        Room room = this.e;
        aVar.c("data_gesture_brightness_room_id", (Object) (room != null ? Long.valueOf(room.getId()) : null));
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public void setValue(float value) {
        Logger.d("BrightnessView", "setValue, newValue=" + value);
        try {
            Window window = this.d;
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.screenBrightness = value;
                window.setAttributes(attributes);
            }
        } catch (Throwable th) {
            Logger.d("BrightnessView", "setValue, fail due to " + th.getMessage());
        }
        b(value);
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    /* renamed from: getIconArray, reason: from getter */
    public int[] getC() {
        return this.c;
    }

    public void a(Window window) {
        l.d(window, "window");
        this.d = window;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IEnvironmentHolder
    public void a(Room room) {
        l.d(room, "room");
        this.e = room;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IEnvironmentHolder
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "dataCenter");
        this.f = aVar;
    }

    private final Float getGestureCacheValue() {
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        if (aVar != null) {
            return (Float) ZeusTransformUtils.preCheckCast(aVar.b("data_gesture_brightness_value", (String) Float.valueOf(-1.0f)), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    private final Float getSystemCacheValue() {
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        if (aVar != null) {
            return (Float) ZeusTransformUtils.preCheckCast(aVar.b("data_system_brightness_value", (String) Float.valueOf(-1.0f)), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public boolean b() {
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        Long l = aVar != null ? (Long) ZeusTransformUtils.preCheckCast(aVar.b("data_gesture_brightness_room_id", (String) (-1L)), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        if (l != null && l.longValue() == -1) {
            return true;
        }
        Room room = this.e;
        return l.a(room != null ? Long.valueOf(room.getId()) : null, l) ^ true;
    }
}
