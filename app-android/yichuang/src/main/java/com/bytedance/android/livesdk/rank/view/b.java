package com.bytedance.android.livesdk.rank.view;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.n.l;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.rank.model.i;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TopRankListAnchorView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends RelativeLayout {
    protected View a;
    protected View b;
    private ImageView c;
    private TextView d;
    private ImageView e;
    private HSImageView f;
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private RoomAuthStatus k;

    public b(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a();
    }

    public b(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        a();
    }

    private void a() {
        inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.layout.ttlive_view_top_rank_bottom_bar, "layout", "ttlive_view_top_rank_bottom_bar"), this);
        this.c = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.top_rank_image, "id", "top_rank_image")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.top_rank_num, "id", "top_rank_num")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.top_user_avatar, "id", "top_user_avatar")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.top_user_avatar_border, "id", "top_user_avatar_border")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.top_user_name, "id", "top_user_name")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.top_action_btn, "id", "top_action_btn")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.top_rank_broadcast_hint, "id", "top_rank_broadcast_hint")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.anchor_bottom_desc, "id", "anchor_bottom_desc")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = findViewById(ZeusTransformUtils.mapRes(R.id.rank_container, "id", "rank_container"));
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.login_tips, "id", "login_tips"));
        b();
    }

    public void setRoomAuthStatus(RoomAuthStatus roomAuthStatus) {
        this.k = roomAuthStatus;
    }

    private void b() {
        setPadding(0, 0, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 16.0f), 0);
        int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 40.0f);
        UIUtils.setLayoutParams(this.e, dip2Px, dip2Px);
        UIUtils.setLayoutParams(this.i, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 68.0f), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 28.0f));
        this.d.setTypeface(Typeface.DEFAULT_BOLD);
    }

    public void a(i iVar, View.OnClickListener onClickListener, boolean z, int i) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iVar == null) {
            return;
        }
        a(iVar, i);
        a(iVar.b());
        b(iVar, i);
        a(z, onClickListener2, i);
        setVisibility(0);
    }

    public void a(boolean z) {
        int i;
        String str;
        TextView textView = this.i;
        if (textView != null) {
            if (z) {
                i = R.drawable.ttlive_bg_send_gift_to_broadcaster;
                str = "ttlive_bg_send_gift_to_broadcaster";
            } else {
                i = R.drawable.ttlive_bg_disable_send_gift_to_broadcaster;
                str = "ttlive_bg_disable_send_gift_to_broadcaster";
            }
            textView.setBackgroundResource(ZeusTransformUtils.mapRes(i, "drawable", str));
        }
    }

    private void a(i iVar, int i) {
        Object valueOf;
        if (iVar == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        this.c.setVisibility(8);
        this.d.setVisibility(0);
        if (iVar.a() < 1) {
            this.d.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_not_in_list, "string", "ttlive_live_not_in_list")));
            this.d.setTextSize(1, 10.0f);
        } else {
            int i2 = (i == 1 && com.bytedance.android.livesdk.rank.constant.a.a()) ? 100 : 99;
            TextView textView = this.d;
            if (iVar.a() > i2) {
                valueOf = i2 + "+";
            } else {
                valueOf = Integer.valueOf(iVar.a());
            }
            textView.setText(String.valueOf(valueOf));
            this.d.setTextSize(1, 15.0f);
        }
        int i3 = iVar.c;
        if (i3 == 1) {
            this.d.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.ttlive_daily_rank_top_1, "color", "ttlive_daily_rank_top_1")));
            return;
        }
        if (i3 == 2) {
            this.d.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.ttlive_daily_rank_top_2, "color", "ttlive_daily_rank_top_2")));
        } else if (i3 == 3) {
            this.d.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.ttlive_daily_rank_top_3, "color", "ttlive_daily_rank_top_3")));
        } else {
            this.d.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.ttlive_daily_rank_top_default, "color", "ttlive_daily_rank_top_default")));
        }
    }

    private void a(User user) {
        if (user != null) {
            l.b(this.e, user.getAvatarThumbByRoomAuth(this.k), this.e.getWidth(), this.e.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_withdraw_default_avatar, "drawable", "ttlive_ic_withdraw_default_avatar"));
            this.g.setText(user.getNickNameByRoomAuth(this.k));
        }
    }

    private void b(i iVar, int i) {
        if (!TextUtils.isEmpty(iVar.c())) {
            this.h.setText(iVar.c());
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        if (!TextUtils.isEmpty(iVar.k)) {
            this.j.setText(iVar.k);
            this.j.setVisibility(0);
        } else if (!TextUtils.isEmpty(iVar.j)) {
            this.j.setText(iVar.j);
            this.j.setVisibility(0);
        } else {
            this.j.setVisibility(8);
        }
        if (i == 1 && com.bytedance.android.livesdk.rank.constant.a.a()) {
            this.j.setVisibility(8);
        }
    }

    private void a(boolean z, View.OnClickListener onClickListener, int i) {
        int i2;
        String str;
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i == 3) {
            if (al.a().a(ToolbarButton.COMMERCE)) {
                this.i.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_purchase, "string", "ttlive_purchase")));
                h.a().a("livesdk_sale_rank_product_entrance_show", new s(), Room.class);
            } else {
                this.i.setVisibility(8);
            }
        } else if (i == 0) {
            TextView textView = this.i;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (z) {
                i2 = R.string.ttlive_linker_rank_support_anchor;
                str = "ttlive_linker_rank_support_anchor";
            } else {
                i2 = R.string.ttlive_support_linker;
                str = "ttlive_support_linker";
            }
            textView.setText(context.getString(ZeusTransformUtils.mapRes(i2, "string", str)));
            this.i.setTextSize(1, 13.0f);
            if (this.i.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
                layoutParams.width = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 80.0f);
                layoutParams.height = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 28.0f);
                this.i.setLayoutParams(layoutParams);
            }
        } else {
            this.i.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_send_gift, "string", "ttlive_send_gift")));
        }
        if (z && i != 0) {
            this.i.setVisibility(8);
        } else {
            this.i.setOnClickListener(onClickListener2);
        }
    }
}
