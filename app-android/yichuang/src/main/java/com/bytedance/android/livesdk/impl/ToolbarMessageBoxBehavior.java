package com.bytedance.android.livesdk.impl;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.IHostDouyinIm;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarMessageBoxBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0016J\u0018\u0010%\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020(H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/impl/ToolbarMessageBoxBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "context", "Landroid/content/Context;", "messageBoxImpl", "Lcom/bytedance/android/livesdk/impl/MessageBoxImpl;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/impl/MessageBoxImpl;)V", "budget", "Landroid/widget/TextView;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "getDisposable", "()Lio/reactivex/disposables/Disposable;", "setDisposable", "(Lio/reactivex/disposables/Disposable;)V", IHostAction.BUNDLE_URL, "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "handleJumpMessageBox", "", "onClick", v.a, "Landroid/view/View;", "onCommand", IHostShare.ShareType.COMMAND, "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "onLoad", "view", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "onUnload", "showUnreadCount", "currentUnreadCount", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.impl.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarMessageBoxBehavior implements n.b {
    private TextView a;
    private String b;
    private Disposable c;
    private Context d;
    private final MessageBoxImpl e;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    /* compiled from: ToolbarMessageBoxBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.impl.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<h> {
        final /* synthetic */ ToolbarMessageBoxBehavior a;
        final /* synthetic */ f b;

        a(ToolbarMessageBoxBehavior toolbarMessageBoxBehavior, f fVar) {
            f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
            this.a = toolbarMessageBoxBehavior;
            this.b = fVar2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
        }

        public final void a(h hVar) {
            if (this.b.d()) {
                this.a.a();
            }
        }
    }

    public ToolbarMessageBoxBehavior(Context context, MessageBoxImpl messageBoxImpl) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(messageBoxImpl, "messageBoxImpl");
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.e = messageBoxImpl;
        SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_TOOLBAR_NOTIFICATION_URL;
        l.b(settingKey, "LiveConfigSettingKeys.LI…_TOOLBAR_NOTIFICATION_URL");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…AR_NOTIFICATION_URL.value");
        this.b = (String) ZeusTransformUtils.preCheckCast(value, String.class, "com.byted.broadcast.lite");
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getD() {
        return this.d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        f user = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (user.d()) {
            a();
        } else {
            this.c = user.a(this.d, LoginParams.a().setSource("charge_record").build()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(this, user), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        IHostDouyinIm hostDouyinIm = TTLiveSDK.hostService().hostDouyinIm();
        if (hostDouyinIm != null) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.SHOW_DOUYIN_IM_ENTRANCE;
            l.b(settingKey, "LiveConfigSettingKeys.SHOW_DOUYIN_IM_ENTRANCE");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.SH…_DOUYIN_IM_ENTRANCE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("enter_from", "room_message");
                hostDouyinIm.openDouyinImHomePage(this.d, map);
                return;
            }
        }
        ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle(this.d, this.b);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setBackground(ZeusTransformUtils.getResources(this.d, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_badge_text, "drawable", "ttlive_bg_badge_text")));
        textView.setTextSize(ay.b(4));
        textView.setMinEms(2);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        textView.setTextColor(ZeusTransformUtils.getResources(this.d, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_uikit_const_tPrimary, "color", "ttlive_uikit_const_tPrimary")));
        this.a = textView;
        a(this.e.getA());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, ay.b(16));
        layoutParams.addRule(6, ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        layoutParams.addRule(7, ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        layoutParams.topMargin = ay.b(-6);
        layoutParams.rightMargin = ay.b(-6);
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = (TextView) ZeusTransformUtils.preCheckCast((Object) null, TextView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        l.d(aVar, IHostShare.ShareType.COMMAND);
        n.b.CC.$default$a(this, aVar);
        if (ZeusTransformUtils.instanceOf(aVar, j.class)) {
            a(this.e.getA());
        }
    }

    private final void a(long j) {
        String valueOf;
        if (j == 0) {
            TextView textView = this.a;
            if (textView != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            ay.c((View) ZeusTransformUtils.preCheckCast(textView2, View.class, "com.byted.broadcast.lite"));
        }
        if (j > 99) {
            TextView textView3 = this.a;
            if (textView3 != null) {
                textView3.setWidth(ay.b(26));
            }
            valueOf = "99+";
        } else {
            TextView textView4 = this.a;
            if (textView4 != null) {
                textView4.setWidth(ay.b(16));
            }
            valueOf = String.valueOf(j);
        }
        TextView textView5 = this.a;
        if (textView5 != null) {
            textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(valueOf, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }
}
