package com.bytedance.android.livesdk.rank.watchuser.a;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.m;
import com.bytedance.android.live.core.utils.ag;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.FitTextView;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.n.l;
import com.bytedance.android.livesdk.f;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.rank.k;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: AudienceListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends com.bytedance.android.livesdk.rank.watchuser.a.a<a> {
    private final LayoutInflater a;
    private com.bytedance.ies.sdk.widgets.a b;
    private boolean c;
    private View.OnClickListener d;
    private List<com.bytedance.android.livesdk.rank.model.a> e;
    private boolean f;
    private RecyclerView g;

    public long getItemId(int i) {
        return i;
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) ZeusTransformUtils.preCheckCast(viewHolder, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    public b(Context context, com.bytedance.ies.sdk.widgets.a aVar, RecyclerView recyclerView) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.rank.watchuser.a.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Room room;
                Room room2;
                if (view.getTag() == null || !ZeusTransformUtils.instanceOf(view.getTag(), com.bytedance.android.livesdk.rank.model.a.class)) {
                    return;
                }
                if (b.this.f) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("event_belong", "live_take");
                    hashMap.put("event_type", "click");
                    hashMap.put("event_page", "live_take_detail");
                    hashMap.put("path", "top_online_pic");
                    h.a().a("pm_live_take_anchor_c_audience", hashMap, new v());
                }
                if (b.this.b == null || (room2 = (Room) ZeusTransformUtils.preCheckCast(b.this.b.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || !room2.isKoiRoom()) {
                    if (b.this.b != null && (room = (Room) ZeusTransformUtils.preCheckCast(b.this.b.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && room.isStar()) {
                        Logger.d("AudienceListAdapter", "skip user profile event in star room.");
                        return;
                    }
                    com.bytedance.android.livesdk.rank.model.a aVar2 = (com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(view.getTag(), com.bytedance.android.livesdk.rank.model.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (aVar2.g) {
                        au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_not_support_user_info, "string", "ttlive_not_support_user_info")));
                        return;
                    }
                    UserProfileEvent userProfileEvent = new UserProfileEvent(aVar2.b.getId());
                    userProfileEvent.mSource = "top_single_room_rank";
                    userProfileEvent.setClickUserPosition("top_single_room_rank");
                    userProfileEvent.order = aVar2.d;
                    com.bytedance.android.livesdk.ak.a.a().a(userProfileEvent);
                }
            }
        };
        this.e = new ArrayList();
        this.a = LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b = aVar;
        this.g = recyclerView;
    }

    @Override // com.bytedance.android.livesdk.rank.watchuser.a.a
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.b = aVar;
    }

    @Override // com.bytedance.android.livesdk.rank.watchuser.a.a
    public com.bytedance.android.livesdk.rank.model.a a(int i) {
        if (i < 0 || i >= this.e.size()) {
            return null;
        }
        return (com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(this.e.get(i), com.bytedance.android.livesdk.rank.model.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdk.rank.watchuser.a.a
    public void b(boolean z) {
        this.c = z;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2;
        String str;
        LayoutInflater layoutInflater = this.a;
        if (this.c) {
            i2 = R.layout.ttlive_view_audience_list_item_new_style;
            str = "ttlive_view_audience_list_item_new_style";
        } else {
            i2 = R.layout.ttlive_view_audience_list_item;
            str = "ttlive_view_audience_list_item";
        }
        return new a(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(i2, "layout", str), viewGroup, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c);
    }

    public void a(a aVar, int i) {
        com.bytedance.android.livesdk.rank.model.a aVar2 = (com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(this.e.get(i), com.bytedance.android.livesdk.rank.model.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aVar.a(this.c);
        aVar.a(aVar2, this.d, this.b);
    }

    public int getItemCount() {
        return this.e.size();
    }

    @Override // com.bytedance.android.livesdk.rank.watchuser.a.a
    public void a(List<com.bytedance.android.livesdk.rank.model.a> list) {
        List<com.bytedance.android.livesdk.rank.model.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || !b(list2) || list2.equals(this.e)) {
            return;
        }
        this.e.clear();
        if (!CollectionUtils.isEmpty(list2)) {
            for (int i = 0; i < list2.size(); i++) {
                this.e.add(list2.get(i));
            }
        }
        notifyDataSetChanged();
    }

    private boolean b(List<com.bytedance.android.livesdk.rank.model.a> list) {
        int i;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2.size() != this.e.size()) {
            return true;
        }
        RecyclerView.LayoutManager layoutManager = this.g.getLayoutManager();
        if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            return true;
        }
        int findLastVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).findLastVisibleItemPosition() + 1;
        while (i < findLastVisibleItemPosition && i < list2.size() && i < this.e.size()) {
            com.bytedance.android.livesdk.rank.model.a aVar = (com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.rank.model.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.android.livesdk.rank.model.a aVar2 = (com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(this.e.get(i), com.bytedance.android.livesdk.rank.model.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            User user = aVar.b;
            User user2 = aVar2.b;
            if (user != null && user2 != null) {
                i = ((k.a(user) ? ag.b(aVar.c) : "***").equals(k.a(user2) ? ag.b(aVar2.c) : "***") && TextUtils.equals(user.getId(), user2.getId())) ? i + 1 : 0;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.rank.watchuser.a.a
    public void a(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            com.bytedance.android.livesdk.rank.model.a aVar = (com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(this.e.get(size), com.bytedance.android.livesdk.rank.model.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            User user = aVar != null ? aVar.b : null;
            if (user != null && TextUtils.equals(user.getId(), str)) {
                this.e.remove(size);
                notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.rank.watchuser.a.a
    public void a() {
        this.e.clear();
        notifyDataSetChanged();
    }

    @Override // com.bytedance.android.livesdk.rank.watchuser.a.a
    public void a(boolean z) {
        this.f = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends RecyclerView.ViewHolder {
        View a;
        ImageView b;
        ImageView c;
        ImageView d;
        ImageView e;
        FitTextView f;
        boolean g;

        a(View view, boolean z) {
            super(view);
            this.a = view;
            this.b = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.c = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_border, "id", "avatar_border")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.d = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.honer_icon, "id", "honer_icon")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.crown, "id", "crown")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.f = (FitTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.contribution, "id", "contribution")), FitTextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.g = z;
        }

        public void a(boolean z) {
            this.g = z;
        }

        public void a(com.bytedance.android.livesdk.rank.model.a aVar, View.OnClickListener onClickListener, com.bytedance.ies.sdk.widgets.a aVar2) {
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar == null || aVar.a() == null) {
                return;
            }
            User a = aVar.a();
            if (aVar.g || a.getAvatarThumb() == null || CollectionUtils.isEmpty(a.getAvatarThumb().getUrls())) {
                l.a(this.b, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
            } else if (this.b.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_image_request, "id", "ttlive_tag_image_request")) == null || a.getAvatarThumb() == null || !this.b.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_image_request, "id", "ttlive_tag_image_request")).equals(a.getAvatarThumb().mUri)) {
                this.b.setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_image_request, "id", "ttlive_tag_image_request"), a.getAvatarThumb().mUri);
                l.b(this.b, a.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
            }
            if (!aVar.g && a.getBorder() != null && a.getBorder().a() != null && !CollectionUtils.isEmpty(a.getBorder().a().getUrls())) {
                this.c.setVisibility(0);
                l.a(this.c, a.getBorder().a());
            } else {
                this.c.setVisibility(8);
            }
            if (aVar.b() != 0) {
                String b = k.a(a) ? ag.b(aVar.c) : "***";
                FitTextView fitTextView = this.f;
                fitTextView.setWidth((int) a(fitTextView, b, an.a(20.0f), an.a(32.0f), an.b(9.0f)));
                this.f.setText(b, TextView.BufferType.NORMAL);
                int mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audience_ticket_normal, "drawable", "ttlive_bg_audience_ticket_normal");
                int i = aVar.d;
                if (i == 1) {
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audience_ticket_1, "drawable", "ttlive_bg_audience_ticket_1");
                } else if (i == 2) {
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audience_ticket_2, "drawable", "ttlive_bg_audience_ticket_2");
                } else if (i == 3) {
                    mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audience_ticket_3, "drawable", "ttlive_bg_audience_ticket_3");
                }
                this.f.setBackgroundResource(mapRes);
                this.f.setVisibility(0);
                this.d.setVisibility(4);
                if (!TextUtils.isEmpty(a.getNickName())) {
                    f.a(this.a, String.format("%s%s%s", a.getNickName(), b, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_sound_wave, "string", "ttlive_a11y_sound_wave"))));
                }
            } else {
                this.f.setVisibility(8);
                a(a);
                if (!TextUtils.isEmpty(a.getNickName())) {
                    f.a(this.a, String.format("%s", a.getNickName()));
                }
            }
            this.a.setTag(aVar);
            this.a.setOnClickListener(onClickListener2);
            UIUtils.setViewVisibility(this.d, 8);
        }

        private void a(User user) {
            m userHonor = user.getUserHonor();
            if (userHonor != null && userHonor.f() > 0) {
                this.d.setVisibility(0);
                l.a(this.d, userHonor.e());
            } else {
                this.d.setVisibility(4);
            }
        }

        private float a(TextView textView, String str, float f, float f2, float f3) {
            if (textView == null) {
                return 0.0f;
            }
            TextPaint paint = textView.getPaint();
            paint.setTextSize(f3);
            float measureText = paint.measureText(str) + textView.getPaddingLeft() + textView.getPaddingRight();
            if (measureText <= f2) {
                f2 = measureText;
            }
            return f2 < f ? f : f2;
        }
    }
}
