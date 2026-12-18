package com.bytedance.android.livesdk.broadcast.watchuser.a_;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ag;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AudienceListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends com.bytedance.android.livesdk.broadcast.watchuser.a_.a<a> {
    private final LayoutInflater a;
    private List<com.bytedance.android.livesdk.rank.model.a> b;
    private RecyclerView c;

    @Override // com.bytedance.android.livesdk.broadcast.watchuser.a_.a
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
    }

    @Override // com.bytedance.android.livesdk.broadcast.watchuser.a_.a
    public void a(boolean z) {
    }

    public long getItemId(int i) {
        return i;
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) ZeusTransformUtils.preCheckCast(viewHolder, a.class, "com.byted.broadcast.lite"), i);
    }

    public b(Context context, RecyclerView recyclerView) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = new ArrayList();
        this.a = LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.c = recyclerView;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(ZeusTransformUtils.inflate(this.a, ZeusTransformUtils.mapRes(R.layout.open_broadcast_audience_list_item, "layout", "open_broadcast_audience_list_item"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    public void a(a aVar, int i) {
        aVar.a((com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.rank.model.a.class, "com.byted.broadcast.lite"));
    }

    public int getItemCount() {
        return this.b.size();
    }

    @Override // com.bytedance.android.livesdk.broadcast.watchuser.a_.a
    public void a(List<com.bytedance.android.livesdk.rank.model.a> list) {
        List<com.bytedance.android.livesdk.rank.model.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || !b(list2) || list2.equals(this.b)) {
            return;
        }
        this.b.clear();
        if (!CollectionUtils.isEmpty(list2)) {
            for (int i = 0; i < list2.size(); i++) {
                this.b.add(list2.get(i));
            }
        }
        notifyDataSetChanged();
    }

    private boolean b(List<com.bytedance.android.livesdk.rank.model.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.size() != this.b.size()) {
            return true;
        }
        RecyclerView.LayoutManager layoutManager = this.c.getLayoutManager();
        if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            return true;
        }
        int findLastVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition() + 1;
        for (int i = 0; i < findLastVisibleItemPosition && i < list2.size() && i < this.b.size(); i++) {
            com.bytedance.android.livesdk.rank.model.a aVar = (com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.rank.model.a.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.rank.model.a aVar2 = (com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.rank.model.a.class, "com.byted.broadcast.lite");
            User user = aVar.b;
            User user2 = aVar2.b;
            if (user == null || user2 == null || !ag.b(aVar.c).equals(ag.b(aVar2.c)) || !TextUtils.equals(user.getId(), user2.getId())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.broadcast.watchuser.a_.a
    public void a() {
        this.b.clear();
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a extends RecyclerView.ViewHolder {
        ImageView a;

        a(View view) {
            super(view);
            this.a = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")), ImageView.class, "com.byted.broadcast.lite");
        }

        public void a(com.bytedance.android.livesdk.rank.model.a aVar) {
            if (aVar == null || aVar.a() == null) {
                return;
            }
            User a = aVar.a();
            if (aVar.g || a.getAvatarThumb() == null || CollectionUtils.isEmpty(a.getAvatarThumb().getUrls())) {
                l.a(this.a, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
            } else if (this.a.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_image_request, "id", "ttlive_tag_image_request")) == null || a.getAvatarThumb() == null || !this.a.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_image_request, "id", "ttlive_tag_image_request")).equals(a.getAvatarThumb().mUri)) {
                this.a.setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_image_request, "id", "ttlive_tag_image_request"), a.getAvatarThumb().mUri);
                l.b(this.a, a.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
            }
        }
    }
}
