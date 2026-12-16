package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.presenter.f;
import com.bytedance.android.livesdk.chatroom.ui.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: LiveProfileSettingDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class z extends LiveDialogFragment implements View.OnClickListener, f.a {
    public static final String a = "z";
    private boolean b;
    private com.bytedance.android.livesdk.chatroom.presenter.f c;
    private User d;
    private com.bytedance.ies.sdk.widgets.a e;
    private List<com.bytedance.android.live.base.model.b> f;
    private FansClubData g;
    private com.bytedance.android.live.base.model.b h;
    private View i;
    private TextView j;
    private RecyclerView k;
    private j l;
    private j.a m = new j.a() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$z$Fm3KGLijZI0yUO-RbAA2LpZ-iCM
        @Override // com.bytedance.android.livesdk.chatroom.ui.j.a
        public final void onSelected(com.bytedance.android.live.base.model.b bVar) {
            z.this.a(bVar);
        }
    };
    private boolean n;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.base.model.b bVar) {
        this.h = bVar;
    }

    public static final z a(User user, boolean z, com.bytedance.ies.sdk.widgets.a aVar, List<com.bytedance.android.live.base.model.b> list, FansClubData fansClubData) {
        List<com.bytedance.android.live.base.model.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        z zVar = new z();
        zVar.d = user;
        zVar.n = z;
        zVar.f = list2;
        zVar.g = fansClubData;
        zVar.e = aVar;
        return zVar;
    }

    public void a(List<com.bytedance.android.live.base.model.b> list, FansClubData fansClubData) {
        this.f = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.g = fansClubData;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle bundle) {
        int i;
        String str;
        super.onCreate(bundle);
        if (this.n) {
            i = R.style.ttlive_CommonBottomDialogFast;
            str = "ttlive_CommonBottomDialogFast";
        } else {
            i = R.style.ttlive_CommonRightDialog;
            str = "ttlive_CommonRightDialog";
        }
        setStyle(1, ZeusTransformUtils.mapRes(i, "style", str));
        this.b = true;
        com.bytedance.android.livesdk.chatroom.presenter.f fVar = new com.bytedance.android.livesdk.chatroom.presenter.f();
        this.c = fVar;
        fVar.attachView(this);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_live_profile_setting, "layout", "ttlive_fragment_live_profile_setting"), viewGroup, false, "com.byted.broadcast.lite");
        this.i = inflate;
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.save_fans_club_setting, "id", "save_fans_club_setting")), TextView.class, "com.byted.broadcast.lite");
        this.j = textView;
        textView.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_club_icon_view, "id", "fans_club_icon_view")), RecyclerView.class, "com.byted.broadcast.lite");
        this.k = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3));
        j jVar = new j(this.f, this.g, this.m);
        this.l = jVar;
        this.k.setAdapter(jVar);
        if (this.n) {
            return;
        }
        this.i.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$z$YJAAzIpiOVbkNM9F3EiNQbwpbTI
            @Override // java.lang.Runnable
            public final void run() {
                z.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (this.b) {
            int a2 = com.bytedance.android.live.core.utils.an.a();
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            layoutParams.width = a2;
            this.i.setLayoutParams(layoutParams);
            this.i.requestLayout();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        com.bytedance.android.livesdk.utils.ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(bundle);
        Window window = dialog.getWindow();
        if (window != null) {
            if (!this.n) {
                window.setGravity(8388613);
                window.setLayout(-2, -1);
                window.setBackgroundDrawable(new ColorDrawable(0));
            } else {
                window.setGravity(80);
                window.setLayout(-1, -2);
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.b = false;
        this.c.detachView();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.f.a
    public void a() {
        if (this.b) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_save_success, "string", "ttlive_save_success"));
            dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (aVar != null) {
            aVar.a("cmd_show_user_profile", new UserProfileEvent(this.d));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.f.a
    public void a(Throwable th) {
        if (this.b) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                au.a(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            } else {
                com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.bytedance.android.live.base.model.b bVar;
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.save_fans_club_setting, "id", "save_fans_club_setting")) {
            FansClubData fansClubData = this.g;
            if (fansClubData == null && (bVar = this.h) != null) {
                this.c.a(bVar.b().getId());
                return;
            }
            if (fansClubData != null && this.h == null) {
                this.c.a("");
                return;
            }
            if (fansClubData != null && this.h != null && !TextUtils.isEmpty(fansClubData.clubName) && !this.g.clubName.equals(this.h.d().a())) {
                this.c.a(this.h.b().getId());
            } else {
                a();
            }
        }
    }
}
