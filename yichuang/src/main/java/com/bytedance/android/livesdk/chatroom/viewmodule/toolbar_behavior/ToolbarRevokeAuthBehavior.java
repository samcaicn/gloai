package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.modaldialog.Action;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: ToolbarRevokeAuthBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\rH\u0002J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarRevokeAuthBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "commonLog", "", "eventName", "", "params", "", "getAuthInterceptActionList", "", "Lcom/bytedance/android/uicomponent/modaldialog/Action;", "onClick", v.a, "Landroid/view/View;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ae, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarRevokeAuthBehavior implements n.b {
    private Context a;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        n.b.CC.$default$a(this, view, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        n.b.CC.$default$b(this, view, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public ToolbarRevokeAuthBehavior(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(ToolbarRevokeAuthBehavior toolbarRevokeAuthBehavior, String str, Map map) {
        toolbarRevokeAuthBehavior.a(str, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getA() {
        return this.a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        f user;
        h a2;
        a(this, "livesdk_authorization_relieve__pop_button", null, 2, null);
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.a), ZeusTransformUtils.mapRes(R.layout.ttlive_revoke_auth_dialog, "layout", "ttlive_revoke_auth_dialog"), (ViewGroup) null, false, "com.byted.broadcast.lite");
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        String string = this.a.getString(ZeusTransformUtils.mapRes(R.string.ttlive_revoke_auth_dialog_content, "string", "ttlive_revoke_auth_dialog_content"), (iUserService == null || (user = iUserService.user()) == null || (a2 = user.a()) == null) ? null : a2.getNickName());
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"));
        }
        new b.a(this.a).a(inflate).a(a(this.a)).b(false).c(false).a(false).k();
        a(this, "livesdk_authorization_relieve__pop_show", null, 2, null);
    }

    private final List<com.bytedance.android.uicomponent.modaldialog.Action> a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.uicomponent.modaldialog.Action aVar = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar.a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_revoke_auth_dialog_cancel, "string", "ttlive_revoke_auth_dialog_cancel")));
        aVar.a((a.a) ZeusTransformUtils.preCheckCast(new a(), a.a.class, "com.byted.broadcast.lite"));
        com.bytedance.android.uicomponent.modaldialog.Action aVar2 = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar2.a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_revoke_auth_dialog_confirm, "string", "ttlive_revoke_auth_dialog_confirm")));
        aVar2.a((a.a) ZeusTransformUtils.preCheckCast(new b(), a.a.class, "com.byted.broadcast.lite"));
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(aVar);
        arrayList.add(aVar2);
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ToolbarRevokeAuthBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarRevokeAuthBehavior$getAuthInterceptActionList$1", "Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "onAction", "", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ae$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements a.a {
        a() {
        }

        public void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
            l.d(bVar, "dialog");
            ToolbarRevokeAuthBehavior.a(ToolbarRevokeAuthBehavior.this, "livesdk_authorization_relieve__pop_click", ak.a(t.a("button_name", "cancel")));
            bVar.dismiss();
        }
    }

    /* compiled from: ToolbarRevokeAuthBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarRevokeAuthBehavior$getAuthInterceptActionList$2", "Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "onAction", "", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ae$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements a.a {
        b() {
        }

        public void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
            f user;
            l.d(bVar, "dialog");
            ToolbarRevokeAuthBehavior.a(ToolbarRevokeAuthBehavior.this, "livesdk_authorization_relieve__pop_click", ak.a(t.a("button_name", "confirm")));
            IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            if (iUserService != null && (user = iUserService.user()) != null) {
                user.f();
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_revoke_auth_dialog_revoke_success, "string", "ttlive_revoke_auth_dialog_revoke_success"));
            bVar.dismiss();
            al.b().b(ToolbarButton.REVOKE_AUTH.extended());
        }
    }

    static /* synthetic */ void a(ToolbarRevokeAuthBehavior toolbarRevokeAuthBehavior, String str, Map map, int i, Object obj) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            map2 = ak.a();
        }
        toolbarRevokeAuthBehavior.a(str, map2);
    }

    private final void a(String str, Map<String, String> map) {
        com.bytedance.android.livesdk.log.h.a().a(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), new Object[]{new s(), Room.class, LoginParams.class});
    }
}
