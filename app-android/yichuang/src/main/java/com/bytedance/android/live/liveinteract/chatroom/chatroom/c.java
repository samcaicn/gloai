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
import android.widget.Button;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PkCancelDialogFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends com.bytedance.android.livesdk.h {

    /* renamed from: a, reason: collision with root package name */
    private Button f4597a;

    /* renamed from: b, reason: collision with root package name */
    private View f4598b;

    /* renamed from: c, reason: collision with root package name */
    private Button f4599c;
    private View.OnClickListener d;
    private View.OnClickListener e;
    private c.f f;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$c$JyPltrUhBccundtfgu8SAdn0j7k
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                c.this.a(dialogInterface);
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

    public void a(c.f fVar) {
        this.f = fVar;
    }

    private void a() {
        View view = getView();
        this.f4597a = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_cancel, "id", "ttlive_cancel")), Button.class, "com.byted.broadcast.lite");
        this.f4599c = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_end, "id", "ttlive_end")), Button.class, "com.byted.broadcast.lite");
        this.f4598b = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_close_icon, "id", "ttlive_close_icon"));
        if (this.f == c.f.PK) {
            view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tips, "id", "tv_tips")).setVisibility(0);
        } else {
            view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tips, "id", "tv_tips")).setVisibility(8);
        }
        if (c()) {
            this.f4597a.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_restart_match, "string", "ttlive_live_interact_pk_restart_match"));
            this.f4599c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_finish_pk, "string", "ttlive_pk_finish_pk"));
            if (this.e != null) {
                this.f4599c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                        if (currentRoom != null) {
                            new com.bytedance.android.live.liveinteract.pk.b.c(true, currentRoom, com.bytedance.android.live.linkpk.c.h()).a("window", "end");
                        }
                        com.bytedance.android.live.linkpk.c.h().ag = false;
                        if (c.this.e != null) {
                            c.this.e.onClick(view2);
                        }
                    }
                });
            }
            this.f4597a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                    if (currentRoom != null) {
                        new com.bytedance.android.live.liveinteract.pk.b.c(true, currentRoom, com.bytedance.android.live.linkpk.c.h()).a("window", "reinvite");
                    }
                    if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, -1, "", 1)) {
                        com.bytedance.android.live.linkpk.c.h().ag = true;
                    }
                    if (c.this.e != null) {
                        c.this.e.onClick(view2);
                    }
                }
            });
        } else {
            this.f4597a.setText(ZeusTransformUtils.mapRes(R.string.ttlive_new_pk_cancel_dialog_cancel, "string", "ttlive_new_pk_cancel_dialog_cancel"));
            this.f4599c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_new_pk_cancel_dialog_end, "string", "ttlive_new_pk_cancel_dialog_end"));
            View.OnClickListener onClickListener = this.d;
            if (onClickListener != null) {
                this.f4597a.setOnClickListener(onClickListener);
            }
            View.OnClickListener onClickListener2 = this.e;
            if (onClickListener2 != null) {
                this.f4599c.setOnClickListener(onClickListener2);
            }
        }
        this.f4598b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$c$zNOqU2UCbTGtbPc7K1efmcqROKo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                c.this.a(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        dismiss();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_pk_cancel, "layout", "ttlive_dialog_interact_pk_cancel"), viewGroup, false, "com.byted.broadcast.lite");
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
        this.e = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    public void b(View.OnClickListener onClickListener) {
        this.d = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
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

    private boolean c() {
        return com.bytedance.android.live.linkpk.c.h().N == 1;
    }
}
