package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: LiveGameControlMenuListAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/OnMenuBtnListener;", "", "onMenuClick", "", "menuType", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "menuStatusChecked", "onMenuSizeChanged", "", "onSpecificMenuRemoveOrAdd", "isAdd", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface OnMenuBtnListener {
    void a();

    void a(MenuItemType menuItemType, boolean z);

    boolean b(MenuItemType menuItemType, boolean z);
}
