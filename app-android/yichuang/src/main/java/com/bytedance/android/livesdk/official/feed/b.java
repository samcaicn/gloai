package com.bytedance.android.livesdk.official.feed;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.r;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.c.p;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdk.utils.u;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: LiveRoomItemViewBinder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends me.a.a.c<Room, a> {
    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((a) ZeusTransformUtils.preCheckCast(viewHolder, a.class, "com.byted.broadcast.lite"), (Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_activity_feed_live, "layout", "ttlive_item_activity_feed_live"), viewGroup, false, "com.byted.broadcast.lite"), viewGroup);
    }

    public void a(a aVar, Room room) {
        aVar.a(room);
        a(room);
    }

    private void a(Room room) {
        if (room == null) {
            return;
        }
        String id = room.getOwner() == null ? "" : room.getOwner().getId();
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", "official_room");
        hashMap.put("enter_method", "live_cell");
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        hashMap.put("anchor_id", id);
        hashMap.put("request_id", room.getRequestId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        hashMap.put("action_type", "click");
        hashMap.put("live_type", ar.a.a(room.getStreamType()));
        hashMap.putAll(ar.a.a(room));
        h.a().a("livesdk_live_show", hashMap, new Object[]{p.class});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomItemViewBinder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
        private int b;
        private Room c;
        private ViewGroup d;
        private HSImageView e;
        private TextView f;
        private TextView g;
        private TextView h;

        public a(View view, ViewGroup viewGroup) {
            super(view);
            this.b = -1;
            this.d = viewGroup;
            this.e = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_cover, "id", "live_cover")), HSImageView.class, "com.byted.broadcast.lite");
            this.f = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.locate, "id", "locate")), TextView.class, "com.byted.broadcast.lite");
            this.g = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
            this.h = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audience_count, "id", "audience_count")), TextView.class, "com.byted.broadcast.lite");
        }

        public void a(Room room) {
            this.c = room;
            if (room == null) {
                return;
            }
            User owner = room.getOwner();
            this.itemView.setOnClickListener(this);
            b(room.getCover());
            String city = owner == null ? null : owner.getCity();
            if (StringUtils.isEmpty(city)) {
                this.f.setVisibility(8);
            } else {
                this.f.setText(city);
                this.f.setVisibility(0);
            }
            if (!TextUtils.isEmpty(room.getTitle())) {
                this.g.setText(r.a("#%s", new Object[]{room.getTitle()}));
            } else if (owner != null) {
                this.g.setText(owner.getNickName());
            } else {
                this.g.setText((CharSequence) null);
            }
            this.h.setVisibility(0);
            this.h.setText(u.c(room));
        }

        private void a(ImageModel imageModel) {
            int i;
            int i2 = 0;
            if (imageModel != null) {
                i2 = imageModel.width;
                i = imageModel.height;
            } else {
                i = 0;
            }
            if (this.b <= 0) {
                this.b = ((int) (this.d.getMeasuredWidth() - (UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.5f) * 4.0f))) / 2;
            }
            int i3 = (i2 <= 0 || i <= 0) ? this.b : (this.b * i) / i2;
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            if (layoutParams.width == this.b && layoutParams.height == i3) {
                return;
            }
            layoutParams.width = this.b;
            layoutParams.height = i3;
            this.e.setLayoutParams(layoutParams);
        }

        private void b(ImageModel imageModel) {
            a(imageModel);
            if (imageModel == null || Lists.isEmpty(imageModel.getUrls())) {
                this.e.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_cover_err, "drawable", "ttlive_feed_cover_err"));
            } else {
                x.a(imageModel).b(true).a(false).a(300).a(this.e);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.official.feed.a.c(this.c, 1, a()));
        }

        private long[] a() {
            List a = b.this.getAdapter().a();
            if (Lists.isEmpty(a)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : a) {
                if (ZeusTransformUtils.instanceOf(obj, Room.class)) {
                    arrayList.add(Long.valueOf(((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite")).getId()));
                }
            }
            if (Lists.isEmpty(arrayList)) {
                return null;
            }
            long[] jArr = new long[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                jArr[i] = ((Long) ZeusTransformUtils.preCheckCast(arrayList.get(i), Long.class, "com.byted.broadcast.lite")).longValue();
            }
            return jArr;
        }
    }
}
