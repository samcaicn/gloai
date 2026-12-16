package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: AccountAuthorizationFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0002&'B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J&\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/view/View$OnClickListener;", "()V", "callback", "Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationFragment$DialogCallback;", "getCallback", "()Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationFragment$DialogCallback;", "setCallback", "(Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationFragment$DialogCallback;)V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "dialogRealMarginTop", "", "getDialogRealMarginTop", "()I", "setDialogRealMarginTop", "(I)V", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onClick", v.a, "Landroid/view/View;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "Companion", "DialogCallback", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AccountAuthorizationFragment extends DialogFragment implements View.OnClickListener {
    public static final a c = new a(null);
    public b a;
    public String b;
    private int d = ay.b(13);
    private HashMap e;

    /* compiled from: AccountAuthorizationFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationFragment$DialogCallback;", "", "onDialogClickAuthorize", "", "onDialogDismiss", "isClick", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a();

        void a(boolean z);
    }

    public void a() {
        HashMap hashMap = this.e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* compiled from: AccountAuthorizationFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationFragment$Companion;", "", "()V", "DIALOG_HEIGHT", "", "DIALOG_MARGIN_LEFT", "DIALOG_MARGIN_TOP", "newInstance", "Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationFragment;", "callback", "Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationFragment$DialogCallback;", "content", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final AccountAuthorizationFragment a(b bVar, String str) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(bVar2, "callback");
            kotlin.jvm.internal.l.d(str, "content");
            AccountAuthorizationFragment accountAuthorizationFragment = new AccountAuthorizationFragment();
            accountAuthorizationFragment.a(bVar2);
            accountAuthorizationFragment.a(str);
            return accountAuthorizationFragment;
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

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCancelable(true);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_common_transparent_top_dialog, "style", "ttlive_common_transparent_top_dialog"));
        this.d += com.bytedance.android.live.core.utils.aq.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_account_authorize_notify, "layout", "ttlive_dialog_account_authorize_notify"), container, false, "com.byted.broadcast.lite");
    }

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
                attributes.y = this.d;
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

    public void onCancel(DialogInterface dialog) {
        super.onCancel((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite"));
        b bVar = this.a;
        if (bVar == null) {
            kotlin.jvm.internal.l.c("callback");
        }
        bVar.a(false);
    }
}
