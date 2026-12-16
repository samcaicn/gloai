package com.bytedance.android.live.liveinteract.multianchor.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.plantform.base.IMultiAnchorService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MultiAnchorLinkInfoTopSubView extends FrameLayout {
    private VHeadView a;
    private VHeadView b;
    private TextView c;
    private ImageView d;
    private VHeadView e;
    private TextView f;
    private TextView g;
    private IMultiAnchorService h;
    private Room i;
    private com.bytedance.ies.sdk.widgets.a j;
    private boolean k;
    private boolean l;

    public MultiAnchorLinkInfoTopSubView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.h = IMultiAnchorService.f.a();
        this.i = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        d();
    }

    private void d() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_multi_anchor_link_info_top_sub, "layout", "ttlive_view_multi_anchor_link_info_top_sub"), this, true, "com.byted.broadcast.lite");
        this.a = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_close, "id", "iv_close")), VHeadView.class, "com.byted.broadcast.lite");
        this.b = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), VHeadView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_status, "id", "tv_status")), TextView.class, "com.byted.broadcast.lite");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_living, "id", "iv_living")), ImageView.class, "com.byted.broadcast.lite");
        this.e = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_gender, "id", "iv_gender")), VHeadView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nickname, "id", "tv_nickname")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_to_be_invited, "id", "tv_to_be_invited")), TextView.class, "com.byted.broadcast.lite");
    }

    public void setStartPk(boolean z) {
        this.k = z;
        if (z) {
            this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_window_continute_invite, "string", "ttlive_anchor_link_window_continute_invite"));
        } else {
            this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_window_to_be_invited, "string", "ttlive_anchor_link_window_to_be_invited"));
        }
    }

    public void a() {
        this.l = true;
        this.a.setVisibility(8);
        if (this.k) {
            l.a((ImageView) this.b, ZeusTransformUtils.mapRes(R.drawable.ttlive_multi_anchor_start_pk_empty_icon, "drawable", "ttlive_multi_anchor_start_pk_empty_icon"), this.b.getWidth(), this.b.getHeight());
        } else {
            l.a((ImageView) this.b, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_anchor_link_placeholder, "drawable", "ttlive_ic_multi_anchor_link_placeholder"), this.b.getWidth(), this.b.getHeight());
        }
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(0);
    }

    public void a(final com.bytedance.android.live.liveinteract.multianchor.g.e eVar, boolean z, com.bytedance.ies.sdk.widgets.a aVar) {
        this.j = aVar;
        this.l = false;
        if (!z) {
            if (eVar.d == 1) {
                if (a(eVar)) {
                    this.a.setVisibility(0);
                } else {
                    this.a.setVisibility(8);
                }
                this.c.setVisibility(0);
            } else {
                this.a.setVisibility(8);
                this.c.setVisibility(8);
            }
            if (eVar.j == 4) {
                this.c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_window_applying, "string", "ttlive_anchor_link_window_applying"));
            } else {
                this.c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_window_inviting, "string", "ttlive_anchor_link_window_inviting"));
            }
        }
        this.d.setVisibility(0);
        l.b(this.b, eVar.a().getAvatarThumb(), this.b.getWidth(), this.b.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_anchor_link_placeholder, "drawable", "ttlive_ic_multi_anchor_link_placeholder"));
        if (eVar.a().getGender() == 1) {
            this.e.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
            this.e.setVisibility(0);
        } else if (eVar.a().getGender() == 2) {
            this.e.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
        this.f.setText(eVar.a().getNickName());
        this.f.setVisibility(0);
        this.g.setVisibility(8);
        this.a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.ui.-$$Lambda$MultiAnchorLinkInfoTopSubView$ZCuO6O9yUP0i145Pz_uNZtZ4FU0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiAnchorLinkInfoTopSubView.this.a(eVar, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.liveinteract.multianchor.g.e eVar, View view) {
        User a = eVar.a();
        if (this.h == null || this.i == null) {
            return;
        }
        if (eVar.j == 4) {
            new com.bytedance.android.live.liveinteract.multianchor.c.d(2, this.j, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (User) null).show();
        } else {
            new com.bytedance.android.live.liveinteract.multianchor.c.d(1, this.j, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a).show();
        }
    }

    public boolean a(com.bytedance.android.live.liveinteract.multianchor.g.e eVar) {
        Room room = this.i;
        if (TextUtils.equals(room != null ? room.getOwnerUserId() : null, eVar.a().getId())) {
            return true;
        }
        Iterator it = this.h.f().j().iterator();
        while (it.hasNext()) {
            if (((User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite")).getId() == eVar.a().getId()) {
                return true;
            }
        }
        return false;
    }

    public boolean b() {
        return this.l;
    }

    public boolean c() {
        return this.k;
    }
}
