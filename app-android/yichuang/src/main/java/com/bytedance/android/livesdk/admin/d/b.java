package com.bytedance.android.livesdk.admin.d;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.admin.b.c;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.roommanage.d;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AdminListViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends com.bytedance.android.livesdk.common.a implements com.bytedance.android.livesdk.admin.e.a {
    private VHeadView b;
    private TextView c;
    private View d;
    private TextView e;
    private HSImageView f;
    private Context g;
    private com.bytedance.android.livesdk.admin.b.b h;
    private com.bytedance.android.livesdk.admin.c.a i;
    private String j;
    private long k;

    @Override // com.bytedance.android.livesdk.admin.e.a
    public void a(c cVar, Exception exc) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, View view, String str, long j) {
        super(view, 0);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a(view);
        this.g = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.j = str;
        this.k = j;
        this.i = new com.bytedance.android.livesdk.admin.c.a(this);
    }

    private void a(View view) {
        this.b = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.header_image, "id", "header_image")), VHeadView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.cancel_btn, "id", "cancel_btn")), TextView.class, "com.byted.broadcast.lite");
        this.d = view.findViewById(ZeusTransformUtils.mapRes(R.id.cancel_progress, "id", "cancel_progress"));
        this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
        this.f = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_class_medal, "id", "user_class_medal")), HSImageView.class, "com.byted.broadcast.lite");
        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.admin.d.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                b.this.b();
                d.a(b.this.a(), b.this.h.a.getId(), "cancel");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        return TextUtils.equals(this.j, TTLiveSDKContext.getHostService().g().b());
    }

    @Override // com.bytedance.android.livesdk.common.a
    public <T> void a(T t) {
        if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.livesdk.admin.b.b.class)) {
            com.bytedance.android.livesdk.admin.b.b bVar = (com.bytedance.android.livesdk.admin.b.b) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.admin.b.b.class, "com.byted.broadcast.lite");
            this.h = bVar;
            final User user = bVar.a;
            if (user == null) {
                return;
            }
            if (user.getAvatarThumb() != null) {
                l.b(this.b, user.getAvatarThumb());
            } else {
                this.b.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            }
            this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.admin.d.-$$Lambda$b$2pPUaX-DI5_JWSGDpA86-Eq-ytk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.a(user, view);
                }
            });
            this.e.setText(user.getNickName());
            ImageModel e = user.getUserHonor() != null ? user.getUserHonor().e() : null;
            if (e != null && !CollectionUtils.isEmpty(e.getUrls())) {
                l.a((ImageView) this.f, e, new z.a() { // from class: com.bytedance.android.livesdk.admin.d.b.2
                    public void a(ImageModel imageModel) {
                    }

                    public void a(ImageModel imageModel, Exception exc) {
                    }

                    public void a(ImageModel imageModel, int i, int i2, boolean z) {
                        ViewGroup.LayoutParams layoutParams = b.this.f.getLayoutParams();
                        int a = an.a(32.0f);
                        layoutParams.width = a;
                        layoutParams.height = (i2 * a) / i;
                        b.this.f.setLayoutParams(layoutParams);
                    }
                });
                this.f.setVisibility(0);
            } else {
                this.f.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(User user, View view) {
        com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(user));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        com.bytedance.android.livesdk.admin.b.b bVar = this.h;
        if (bVar == null || bVar.a == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(this.g)) {
            com.bytedance.android.live.uikit.c.a.a(this.g, ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
        } else {
            a(this.h.a);
        }
    }

    private void a(final User user) {
        if (user == null) {
            return;
        }
        String string = this.g.getString(ZeusTransformUtils.mapRes(R.string.ttlive_cancel_admin_dialog_title_header, "string", "ttlive_cancel_admin_dialog_title_header"));
        String nickName = TextUtils.isEmpty(user.getNickName()) ? "" : user.getNickName();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + nickName + this.g.getString(ZeusTransformUtils.mapRes(R.string.ttlive_cancel_admin_dialog_title_tail, "string", "ttlive_cancel_admin_dialog_title_tail")));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(this.g, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_core_cancel_color, "color", "ttlive_core_cancel_color"))), string.length(), string.length() + nickName.length(), 33);
        new j.a(this.g).b(spannableStringBuilder).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.admin.d.b.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                Map c = b.this.c();
                c.put("action_type", "no");
                h.a().a("livesdk_anchor_admin_cancel_toast_click", c, new Object[0]);
                dialogInterface2.dismiss();
            }
        }).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_button_ok, "string", "ttlive_button_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.admin.d.b.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                b.this.d.setVisibility(0);
                b.this.c.setVisibility(8);
                b.this.i.a(false, user.getId(), user.getUnionId(), b.this.j, b.this.k);
                Map c = b.this.c();
                c.put("action_type", "yes");
                h.a().a("livesdk_anchor_admin_cancel_toast_click", c, new Object[0]);
                dialogInterface2.dismiss();
            }
        }).b();
        h.a().a("livesdk_anchor_admin_cancel_toast_show", c(), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.admin.e.a
    public void a(boolean z, User user) {
        if (z) {
            return;
        }
        this.c.setVisibility(0);
        this.d.setVisibility(8);
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.admin.a.a(z, user.getId()));
    }

    @Override // com.bytedance.android.livesdk.admin.e.a
    public void a(boolean z, Exception exc) {
        if (z) {
            return;
        }
        this.c.setVisibility(0);
        this.d.setVisibility(8);
        o.a(this.g, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> c() {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", String.valueOf(this.j));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.k));
        hashMap.put("to_user_id", this.h.a.getId());
        return hashMap;
    }
}
