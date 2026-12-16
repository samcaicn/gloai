package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: BannedTipsDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010&\u001a\u00020'H\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001c\u0010 \u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001c\u0010#\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\b\"\u0004\b%\u0010\n¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/BannedTipsDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mContentText", "Landroid/widget/TextView;", "getMContentText", "()Landroid/widget/TextView;", "setMContentText", "(Landroid/widget/TextView;)V", "mLeftButton", "Landroid/widget/Button;", "getMLeftButton", "()Landroid/widget/Button;", "setMLeftButton", "(Landroid/widget/Button;)V", "mRightButton", "getMRightButton", "setMRightButton", "mRoomCenterPadding", "getMRoomCenterPadding", "setMRoomCenterPadding", "mTipsContainer", "Landroid/view/View;", "getMTipsContainer", "()Landroid/view/View;", "setMTipsContainer", "(Landroid/view/View;)V", "mTipsIcon", "getMTipsIcon", "setMTipsIcon", "mTipsText", "getMTipsText", "setMTipsText", "mTitleText", "getMTitleText", "setMTitleText", "initView", "", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BannedTipsDialog extends Dialog {
    private View a;
    private TextView b;
    private TextView c;
    private TextView d;
    private View e;
    private Button f;
    private Button g;
    private TextView h;

    public BannedTipsDialog(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.style.ttlive_live_dialog, "style", "ttlive_live_dialog"));
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_ban_tips_layout, "layout", "ttlive_dialog_ban_tips_layout"));
        setCanceledOnTouchOutside(false);
        i();
    }

    /* renamed from: a, reason: from getter */
    public final View getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final TextView getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final TextView getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final TextView getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final View getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final Button getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final Button getG() {
        return this.g;
    }

    /* renamed from: h, reason: from getter */
    public final TextView getH() {
        return this.h;
    }

    private final void i() {
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.room_center_title, "id", "room_center_title")), TextView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.room_center_content, "id", "room_center_content")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tips_enter, "id", "tips_enter")), TextView.class, "com.byted.broadcast.lite");
        this.f = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.room_right_button, "id", "room_right_button")), Button.class, "com.byted.broadcast.lite");
        this.a = findViewById(ZeusTransformUtils.mapRes(R.id.tips_enter_container, "id", "tips_enter_container"));
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.tips_enter_icon, "id", "tips_enter_icon"));
        this.g = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.room_left_button, "id", "room_left_button")), Button.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.room_center_padding, "id", "room_center_padding")), TextView.class, "com.byted.broadcast.lite");
    }
}
