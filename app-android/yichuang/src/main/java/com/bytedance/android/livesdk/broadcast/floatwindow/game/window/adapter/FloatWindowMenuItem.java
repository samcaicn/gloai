package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveGameControlMenuListAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/FloatWindowMenuItem;", "", "menuType", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "checkedStatus", "", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;Z)V", "getCheckedStatus", "()Z", "setCheckedStatus", "(Z)V", "getMenuType", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FloatWindowMenuItem {
    private final MenuItemType a;
    private boolean b;

    public FloatWindowMenuItem(MenuItemType menuItemType, boolean z) {
        l.d(menuItemType, "menuType");
        this.a = menuItemType;
        this.b = z;
    }

    /* renamed from: a, reason: from getter */
    public final MenuItemType getA() {
        return this.a;
    }

    public final void a(boolean z) {
        this.b = z;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getB() {
        return this.b;
    }
}
