package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: PkMuteCheckDialogFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends com.bytedance.android.livesdk.LiveDialogFragment {

    /* renamed from: a, reason: collision with root package name */
    public String f4658a;

    /* renamed from: b, reason: collision with root package name */
    private View f4659b;

    /* renamed from: c, reason: collision with root package name */
    private View f4660c;
    private View d;
    private View e;
    private AppCompatRadioButton f;
    private TextView g;
    private View.OnClickListener h;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$d$Ef1q2zbEKeKFs1aaX9Q4VOwsOqA
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                d.this.a(dialogInterface);
            }
        });
        onCreateDialog.setCanceledOnTouchOutside(true);
        return onCreateDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        b();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a();
    }

    private void a() {
        View view = getView();
        this.f4659b = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_cancel, "id", "ttlive_cancel"));
        this.d = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_end, "id", "ttlive_end"));
        this.f4660c = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_close_icon, "id", "ttlive_close_icon"));
        this.e = view.findViewById(ZeusTransformUtils.mapRes(R.id.rb_layout, "id", "rb_layout"));
        this.f = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rb, "id", "rb")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, "com.byted.broadcast.lite");
        this.f4659b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$d$jKypB5Q3DPz_ZyuvXqtf1b5anqY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.this.c(view2);
            }
        });
        View.OnClickListener onClickListener = this.h;
        if (onClickListener != null) {
            this.d.setOnClickListener(onClickListener);
        }
        this.f4660c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$d$Q6_fD3PVJkxqoAe2umurFYEQdCc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.this.b(view2);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$d$XcTc_tZ38R8uu-mY9IDt6GXNwdc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.this.a(view2);
            }
        });
        this.f4660c.setVisibility(8);
        this.g.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_link_mute_confirm_dialog_top_tip, "string", "ttlive_interact_link_mute_confirm_dialog_top_tip"), a(this.f4658a)));
        HashMap hashMap = new HashMap();
        hashMap.put("action_type", "show");
        hashMap.put("connection_type", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkConnectionType());
        hashMap.put("anchor_cnt", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkAnchorCount());
        hashMap.put("is_mention_again", "0");
        com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
        if (com.bytedance.android.live.linkpk.c.h().N == 0) {
            iVar.a(com.bytedance.android.live.linkpk.c.h().g);
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_connection_mute_window", hashMap, new Object[]{iVar, com.bytedance.android.live.linkpk.c.h().l(), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        dismiss();
        HashMap hashMap = new HashMap();
        hashMap.put("action_type", "click");
        hashMap.put("click_content", "cancel");
        hashMap.put("connection_type", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkConnectionType());
        hashMap.put("anchor_cnt", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkAnchorCount());
        hashMap.put("is_mention_again", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bF.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "0" : "1");
        com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
        if (com.bytedance.android.live.linkpk.c.h().N == 0) {
            iVar.a(com.bytedance.android.live.linkpk.c.h().g);
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_connection_mute_window", hashMap, new Object[]{iVar, com.bytedance.android.live.linkpk.c.h().l(), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f.setChecked(!r2.isChecked());
        com.bytedance.android.livesdk.ao.b.bF.setValue(Boolean.valueOf(!this.f.isChecked()));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_pk_mute_check, "layout", "ttlive_dialog_interact_pk_mute_check"), viewGroup, false, "com.byted.broadcast.lite");
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    public void a(View.OnClickListener onClickListener) {
        this.h = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    private void b() {
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog = getDialog();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (dialog == null || context == null || (currentFocus = getDialog().getCurrentFocus()) == null || (inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(context.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite")) == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    private String a(String str) {
        if (str == null || str.isEmpty()) {
            return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_link_mute_confirm_dialog_top_tip_default_guest, "string", "ttlive_interact_link_mute_confirm_dialog_top_tip_default_guest"));
        }
        if (str.length() <= 7) {
            return str;
        }
        return str.substring(0, 7) + "...";
    }
}
