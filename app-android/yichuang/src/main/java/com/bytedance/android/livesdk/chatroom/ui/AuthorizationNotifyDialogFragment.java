package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: VCDAuthorizationNotifyWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0002 !B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J&\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AuthorizationNotifyDialogFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "Landroid/view/View$OnClickListener;", "()V", "callback", "Lcom/bytedance/android/livesdk/chatroom/ui/AuthorizationNotifyDialogFragment$DialogCallback;", "getCallback", "()Lcom/bytedance/android/livesdk/chatroom/ui/AuthorizationNotifyDialogFragment$DialogCallback;", "setCallback", "(Lcom/bytedance/android/livesdk/chatroom/ui/AuthorizationNotifyDialogFragment$DialogCallback;)V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onClick", v.a, "Landroid/view/View;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "Companion", "DialogCallback", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AuthorizationNotifyDialogFragment extends LiveDialogFragment implements View.OnClickListener {
    public static final a c = new a(null);
    public b a;
    public String b;
    private HashMap d;

    /* compiled from: VCDAuthorizationNotifyWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AuthorizationNotifyDialogFragment$DialogCallback;", "", "onDialogClickAuthorize", "", "onDialogDismiss", "isClick", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a();

        void a(boolean z);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: VCDAuthorizationNotifyWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AuthorizationNotifyDialogFragment$Companion;", "", "()V", "DIALOG_HEIGHT", "", "DIALOG_MARGIN_LEFT", "DIALOG_MARGIN_TOP", "newInstance", "Lcom/bytedance/android/livesdk/chatroom/ui/AuthorizationNotifyDialogFragment;", "callback", "Lcom/bytedance/android/livesdk/chatroom/ui/AuthorizationNotifyDialogFragment$DialogCallback;", "content", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final AuthorizationNotifyDialogFragment a(b bVar, String str) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(bVar2, "callback");
            kotlin.jvm.internal.l.d(str, "content");
            AuthorizationNotifyDialogFragment authorizationNotifyDialogFragment = new AuthorizationNotifyDialogFragment();
            authorizationNotifyDialogFragment.a(bVar2);
            authorizationNotifyDialogFragment.a(str);
            return authorizationNotifyDialogFragment;
        }
    }

    public final void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(bVar2, "<set-?>");
        this.a = bVar2;
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.b = str;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCancelable(true);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_common_transparent_top_dialog, "style", "ttlive_common_transparent_top_dialog"));
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_vcd_authorize_notify, "layout", "ttlive_dialog_vcd_authorize_notify"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        com.bytedance.android.livesdk.utils.ak.a(getDialog(), 1);
        super.onActivityCreated(savedInstanceState);
        Dialog dialog2 = getDialog();
        kotlin.jvm.internal.l.b(dialog2, "dialog");
        Window window = dialog2.getWindow();
        if (window != null) {
            window.addFlags(1024);
            window.setSoftInputMode(3);
            window.setGravity(48);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.y = ay.b(12);
                attributes.width = com.bytedance.android.live.core.utils.an.b() - (ay.b(8) * 2);
                attributes.height = ay.b(60);
            } else {
                attributes = null;
            }
            window.setAttributes(attributes);
        }
        View view = getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = ay.b(60);
            layoutParams.width = com.bytedance.android.live.core.utils.an.b() - (ay.b(8) * 2);
            view.setLayoutParams(layoutParams);
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_close, "id", "iv_close"));
            if (findViewById != null) {
                findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_authorize, "id", "btn_authorize"));
            if (findViewById2 != null) {
                findViewById2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite");
            if (textView != null) {
                String str = this.b;
                if (str == null) {
                    kotlin.jvm.internal.l.c("content");
                }
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Integer valueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int mapRes = ZeusTransformUtils.mapRes(R.id.iv_close, "id", "iv_close");
        if (valueOf != null && valueOf.intValue() == mapRes) {
            dismiss();
            b bVar = this.a;
            if (bVar == null) {
                kotlin.jvm.internal.l.c("callback");
            }
            bVar.a(true);
            return;
        }
        int mapRes2 = ZeusTransformUtils.mapRes(R.id.btn_authorize, "id", "btn_authorize");
        if (valueOf != null && valueOf.intValue() == mapRes2) {
            dismiss();
            b bVar2 = this.a;
            if (bVar2 == null) {
                kotlin.jvm.internal.l.c("callback");
            }
            bVar2.a();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCancel(DialogInterface dialog) {
        super.onCancel((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite"));
        b bVar = this.a;
        if (bVar == null) {
            kotlin.jvm.internal.l.c("callback");
        }
        bVar.a(false);
    }
}
