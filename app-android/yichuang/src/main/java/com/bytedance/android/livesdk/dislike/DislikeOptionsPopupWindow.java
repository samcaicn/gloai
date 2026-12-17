package com.bytedance.android.livesdk.dislike;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DislikeOptionsPopupWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J*\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/DislikeOptionsPopupWindow;", "Landroid/widget/PopupWindow;", "Lcom/bytedance/android/livesdk/dislike/IOptionsDialog;", "contentView", "Landroid/view/View;", "width", "", "height", "focusable", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enterForm", "", "(Landroid/view/View;IIZLcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;)V", "getEnterForm", "()Ljava/lang/String;", "mActionsManager", "Lcom/bytedance/android/livesdk/dislike/ActionsManager;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getContext", "Landroid/content/Context;", "logPopupWindowShow", "", "showAtLocation", "parent", "gravity", "x", "y", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DislikeOptionsPopupWindow extends PopupWindow implements IOptionsDialog {
    private ActionsManager a;
    private final Room b;
    private final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DislikeOptionsPopupWindow(View view, int i, int i2, boolean z, Room room, String str) {
        super(view, i, i2, z);
        l.d(view, "contentView");
        l.d(str, "enterForm");
        this.b = room;
        this.c = str;
        this.a = new ActionsManager((IOptionsDialog) ZeusTransformUtils.preCheckCast(this, IOptionsDialog.class, "com.byted.broadcast.lite"), room, str);
    }

    @Override // com.bytedance.android.livesdk.dislike.IOptionsDialog
    public Context getContext() {
        View contentView = super.getContentView();
        l.b(contentView, "super.getContentView()");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(contentView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "super.getContentView().context");
        return context;
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View parent, int gravity, int x, int y) {
        a();
        super.showAtLocation(parent, gravity, x, y);
    }

    private final void a() {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "long_press");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_click_trans_layer", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }
}
