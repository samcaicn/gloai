package com.bytedance.android.livesdk.kickout.c;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: BannedViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends RecyclerView.ViewHolder implements com.bytedance.android.livesdk.h.b, com.bytedance.android.livesdk.kickout.b {
    private VHeadView a;
    private TextView b;
    private View c;
    private TextView d;
    private HSImageView e;
    private Context f;
    private List<User> g;
    private String h;
    private com.bytedance.android.livesdk.kickout.a i;
    private com.bytedance.android.livesdk.h.a j;
    private User k;
    private long l;
    private String m;

    @Override // com.bytedance.android.livesdk.kickout.b
    public void a() {
    }

    @Override // com.bytedance.android.livesdk.kickout.b
    public void a(com.bytedance.android.livesdk.kickout.b.a aVar, Exception exc) {
    }

    @Override // com.bytedance.android.livesdk.kickout.b
    public void b() {
    }

    @Override // com.bytedance.android.livesdk.h.b
    public void b(boolean z, Exception exc) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, View view, String str, long j, String str2) {
        super(view);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.g = new ArrayList();
        a(view);
        this.f = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.h = str;
        this.l = j;
        this.m = str2;
        com.bytedance.android.livesdk.kickout.a aVar = new com.bytedance.android.livesdk.kickout.a();
        this.i = aVar;
        aVar.a(this);
        com.bytedance.android.livesdk.h.a aVar2 = new com.bytedance.android.livesdk.h.a();
        this.j = aVar2;
        aVar2.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        return TextUtils.equals(this.m, TTLiveSDKContext.getHostService().g().b());
    }

    private void a(View view) {
        this.a = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.header_image, "id", "header_image")), VHeadView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.cancel_btn, "id", "cancel_btn")), TextView.class, "com.byted.broadcast.lite");
        this.c = view.findViewById(ZeusTransformUtils.mapRes(R.id.cancel_progress, "id", "cancel_progress"));
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
        this.e = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_class_medal, "id", "user_class_medal")), HSImageView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (!NetworkUtils.isNetworkAvailable(this.f)) {
            com.bytedance.android.live.uikit.c.a.a(this.f, ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
        } else {
            a((User) ZeusTransformUtils.preCheckCast(this.g.get(i), User.class, "com.byted.broadcast.lite"), this.h);
        }
    }

    public void a(List<User> list, final int i) {
        List<User> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return;
        }
        this.g = list2;
        final User user = (User) ZeusTransformUtils.preCheckCast(list2.get(i), User.class, "com.byted.broadcast.lite");
        if (user == null) {
            return;
        }
        if (user.getAvatarThumb() != null) {
            l.b(this.a, user.getAvatarThumb());
        } else {
            this.a.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
        this.a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.kickout.c.-$$Lambda$b$aqkw-S7j0dUoNh8hdH1dGifho9A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.a(user, view);
            }
        });
        this.d.setText(a(user));
        ImageModel e = user.getUserHonor() != null ? user.getUserHonor().e() : null;
        if (e != null && !CollectionUtils.isEmpty(e.getUrls())) {
            l.a((ImageView) this.e, e, new z.a() { // from class: com.bytedance.android.livesdk.kickout.c.b.1
                public void a(ImageModel imageModel) {
                }

                public void a(ImageModel imageModel, Exception exc) {
                }

                public void a(ImageModel imageModel, int i2, int i3, boolean z) {
                    ViewGroup.LayoutParams layoutParams = b.this.e.getLayoutParams();
                    int a = an.a(32.0f);
                    layoutParams.width = a;
                    layoutParams.height = (i3 * a) / i2;
                    b.this.e.setLayoutParams(layoutParams);
                }
            });
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.kickout.c.b.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.a(i);
                User user2 = (User) ZeusTransformUtils.preCheckCast(b.this.g.get(i), User.class, "com.byted.broadcast.lite");
                if (user2 == null) {
                    return;
                }
                Map d = b.this.d();
                d.put("to_user_id", user2.getIdStr());
                d.put("user_type", b.this.c() ? "anchor" : "user");
                d.put("button_type", "cancel");
                d.put("request_page", "room");
                h.a().a(b.this.h.equals("activity_banned_talk") ? "livesdk_anchor_mute_cancel_click" : "livesdk_anchor_blocklist_cancel_click", d, new Object[0]);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(User user, View view) {
        com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(user));
    }

    private void a(final User user, final String str) {
        int i;
        String str2;
        if (user == null) {
            return;
        }
        this.k = user;
        String string = this.f.getString(ZeusTransformUtils.mapRes(R.string.ttlive_cancel_ban_dialog_title_header, "string", "ttlive_cancel_ban_dialog_title_header"));
        String a = TextUtils.isEmpty(a(user)) ? "" : a(user);
        Context context = this.f;
        if (str.equals("activity_banned_talk")) {
            i = R.string.ttlive_cancel_bantalk_dialog_title_tail;
            str2 = "ttlive_cancel_bantalk_dialog_title_tail";
        } else {
            i = R.string.ttlive_cancel_kickout_dialog_title_tail;
            str2 = "ttlive_cancel_kickout_dialog_title_tail";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + " " + a + " " + context.getString(ZeusTransformUtils.mapRes(i, "string", str2)));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(this.f, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_core_cancel_color, "color", "ttlive_core_cancel_color"))), string.length() + 1, string.length() + 1 + a.length(), 33);
        final Map<String, String> d = d();
        d.put("user_id", user.getIdStr());
        new j.a(this.f).b(spannableStringBuilder).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.kickout.c.-$$Lambda$b$RWaMgUUVkUG3FMY9QTSIyD-pkSw
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                b.this.a(d, dialogInterface, i2);
            }
        }).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_button_ok, "string", "ttlive_button_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.kickout.c.-$$Lambda$b$U0juOWDlvSUjVzCPaONO2ugmFYw
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                b.this.a(d, str, user, dialogInterface, i2);
            }
        }).b();
        h.a().a(this.h.equals("activity_banned_talk") ? "livesdk_anchor_mute_cancel_toast_show" : "livesdk_anchor_blacklist_cancel_toast_show", d, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Map map, DialogInterface dialogInterface, int i) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        String str = this.h.equals("activity_banned_talk") ? "livesdk_anchor_mute_cancel_toast_click" : "livesdk_anchor_blacklist_cancel_toast_click";
        map2.put("action_type", "no");
        h.a().a(str, map2, new Object[0]);
        dialogInterface2.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Map map, String str, User user, DialogInterface dialogInterface, int i) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        String str2 = this.h.equals("activity_banned_talk") ? "livesdk_anchor_mute_cancel_toast_click" : "livesdk_anchor_blacklist_cancel_toast_click";
        map2.put("action_type", "yes");
        h.a().a(str2, map2, new Object[0]);
        this.c.setVisibility(0);
        this.b.setVisibility(8);
        if (str.equals("activity_kick_out")) {
            this.i.a(false, this.l, user.getId(), user.getUnionId());
        } else {
            this.j.a(false, this.l, user.getId());
        }
        dialogInterface2.dismiss();
    }

    @Override // com.bytedance.android.livesdk.kickout.b
    public void b(boolean z) {
        if (z) {
            return;
        }
        this.b.setVisibility(0);
        this.c.setVisibility(8);
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.kickout.a.b(false, this.k.getId()));
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_manage_cancel_success, "string", "ttlive_live_profile_manage_cancel_success"));
    }

    @Override // com.bytedance.android.livesdk.kickout.b
    public void a(boolean z, Exception exc) {
        if (z) {
            return;
        }
        this.b.setVisibility(0);
        this.c.setVisibility(8);
        o.a(this.f, exc);
    }

    @Override // com.bytedance.android.livesdk.h.b
    public void a(boolean z) {
        if (z) {
            return;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.kickout.a.a(false, this.k.getId()));
        this.b.setVisibility(0);
        this.c.setVisibility(8);
    }

    private String a(User user) {
        if (user == null) {
            return null;
        }
        return user.getNickName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> d() {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", String.valueOf(this.m));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.l));
        return hashMap;
    }
}
