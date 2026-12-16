package com.bytedance.android.livesdk.gift.platform.business;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: IGiftPlugin.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\tH&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H&J\u0016\u0010\u000f\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H&J&\u0010\u0010\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/IGiftDialogInterceptor;", "", "needSendGiftAsync", "", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "onComboFinish", "onGiftPanelHide", "onGiftPanelShow", "", "onGiftSelected", "onGiftSendSucceed", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "onGroupSelected", "onSendGift", "onSendGiftAsync", "callback", "Lcom/bytedance/android/live/core/utils/functional/Consumer;", "onToUserChanged", "toUser", "Lcom/bytedance/android/live/base/model/user/User;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IGiftDialogInterceptor {
    void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, com.bytedance.android.live.core.utils.a.a<Boolean> aVar);

    boolean a();

    boolean a(User user);

    boolean a(com.bytedance.android.livesdk.gift.model.j jVar);

    boolean a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar);

    boolean b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar);

    boolean c(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar);

    boolean d(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar);

    boolean e(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar);

    void h();
}
