package com.bytedance.android.livesdk.coin;

import android.os.Bundle;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RequestLoginWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0007\u001a\u00020\b2\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\fJ\u001f\u0010\r\u001a\u00020\b2\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\fJ\b\u0010\u000e\u001a\u00020\bH\u0016J\u0006\u0010\u000f\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/coin/RequestLoginWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "enterconfig", "Lcom/bytedance/android/live/room/IEnterConfigManager$IEnterConfig;", "(Lcom/bytedance/android/live/room/IEnterConfigManager$IEnterConfig;)V", "getEnterconfig", "()Lcom/bytedance/android/live/room/IEnterConfigManager$IEnterConfig;", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "openGift", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RequestLoginWidget extends LiveRecyclableWidget {
    private final IEnterConfigManager.a a;

    public void a(Object[] objArr) {
    }

    public void a_() {
    }

    /* compiled from: RequestLoginWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<h> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
        }

        public final void a(h hVar) {
            RequestLoginWidget.this.b();
        }
    }

    /* compiled from: RequestLoginWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            RequestLoginWidget.this.b();
        }
    }

    public RequestLoginWidget(IEnterConfigManager.a aVar) {
        IEnterConfigManager.a aVar2 = (IEnterConfigManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IEnterConfigManager.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "enterconfig");
        this.a = aVar2;
    }

    public void b(Object[] objArr) {
        f user = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (!user.d()) {
            user.a(this.context, LoginParams.a().setFromType(-1).setSource("coin_task").build()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        } else {
            b();
        }
    }

    public final void b() {
        if (e.a(IGiftCoreService.class) == null || !(!l.a(this.a.getE(), ""))) {
            return;
        }
        ((IGiftCoreService) ZeusTransformUtils.preCheckCast(e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog(1, Long.parseLong(this.a.getE()), false, "", (Bundle) null);
    }
}
