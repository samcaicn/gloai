package com.bytedance.android.livesdk.broadcast.floatwindow.game;

import android.app.Activity;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowLifeCycleManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* compiled from: IPublicScreenFloatWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0003H'¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/FloatWindowLifeCycleManager$FloatWindowAttachStateListener;", "destroy", "", "show", "IFloatWindowAdapter", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IPublicScreenFloatWindow extends FloatWindowLifeCycleManager.a {

    /* compiled from: IPublicScreenFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0007H&J-\u0010\n\u001a\u00020\u00072#\b\u0001\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\fH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0011\u001a\u00020\u0012H&J-\u0010\u0013\u001a\u00020\u00072#\b\u0001\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\fH&¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;", "", "canAttach", "", "activity", "Landroid/app/Activity;", "clickLottery", "", "clickMore", "closeBroadcast", "closeGamePromote", "onResult", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "success", "getCurrentActivity", "getDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "startGamePromote", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(Function1<? super Boolean, ab> function1);

        boolean a(Activity activity);

        com.bytedance.ies.sdk.widgets.a b();

        void b(Function1<? super Boolean, ab> function1);

        Activity c();

        void e();

        void f();

        void g();
    }

    void b();

    void c();
}
