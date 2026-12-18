package com.bytedance.android.live.textmessage.a_;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.textmessage.viewholder.AudioTextMessageViewHolder;
import com.bytedance.android.live.textmessage.viewholder.RoomIntroViewHolder;
import com.bytedance.android.live.textmessage.viewholder.c;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.live.textmessage.viewholder.f;
import com.bytedance.android.live.textmessage.viewholder.g;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* compiled from: MessageListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends RecyclerView.Adapter<c> {
    private LayoutInflater a;
    private List<com.bytedance.android.livesdk.chatroom.textmessage.b> b;
    private TextConfig c;
    private Room d;
    private boolean e;
    private WeakReference<RecyclerView> h;
    private boolean f = true;
    private boolean g = false;
    private View.OnClickListener i = new View.OnClickListener() { // from class: com.bytedance.android.live.textmessage.a_.b.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ZeusTransformUtils.instanceOf(view.getTag(), com.bytedance.android.livesdk.chatroom.textmessage.a_.class)) {
                ((com.bytedance.android.livesdk.chatroom.textmessage.a) ZeusTransformUtils.preCheckCast(view.getTag(), com.bytedance.android.livesdk.chatroom.textmessage.a_.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), b.this.d);
            }
        }
    };

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        b((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, "com.byted.broadcast.lite"));
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.h = new WeakReference<>(recyclerView);
    }

    public void a(TextConfig textConfig) {
        this.c = textConfig;
    }

    public TextConfig a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Room e() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Room d() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Room c() {
        return this.d;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup, int i) {
        View a;
        switch (i) {
            case 0:
            case 2:
            case 4:
            case 5:
                if (i == 4) {
                    a = a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_filter_gift_message, "layout", "ttlive_item_filter_gift_message"), viewGroup);
                } else if (i == 5) {
                    a = a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_filter_chat_message, "layout", "ttlive_item_filter_chat_message"), viewGroup);
                } else {
                    a = a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_message_v2, "layout", "ttlive_item_chat_room_message_v2"), viewGroup);
                }
                if (a.getLayoutParams() == null) {
                    a.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
                }
                return new f(a, new com.bytedance.android.live.textmessage.f.a() { // from class: com.bytedance.android.live.textmessage.a_.-$$Lambda$b$yTjcsqV1poVm0V3dLw3aift7jVo
                    @Override // com.bytedance.android.live.textmessage.f.a
                    public final Room get() {
                        Room e;
                        e = b.this.e();
                        return e;
                    }
                });
            case 1:
                return new com.bytedance.android.live.textmessage.viewholder.a(a(ZeusTransformUtils.mapRes(R.layout.ttlive_room_rich_chat_message_v2, "layout", "ttlive_room_rich_chat_message_v2"), viewGroup), this.i);
            case 3:
                return new g(a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_message_v3, "layout", "ttlive_item_chat_room_message_v3"), viewGroup), new com.bytedance.android.live.textmessage.f.a() { // from class: com.bytedance.android.live.textmessage.a_.-$$Lambda$b$5QrcWBjGl7g3x28sNduY-_mTWKU
                    @Override // com.bytedance.android.live.textmessage.f.a
                    public final Room get() {
                        Room d;
                        d = b.this.d();
                        return d;
                    }
                });
            case 6:
                View a2 = a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_audio_message, "layout", "ttlive_item_chat_room_audio_message"), viewGroup);
                if (a2.getLayoutParams() == null) {
                    a2.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
                }
                return new AudioTextMessageViewHolder(a2, new com.bytedance.android.live.textmessage.f.a() { // from class: com.bytedance.android.live.textmessage.a_.-$$Lambda$b$iHtWrvgNvMHEyCroMxG33D50_KQ
                    @Override // com.bytedance.android.live.textmessage.f.a
                    public final Room get() {
                        Room c;
                        c = b.this.c();
                        return c;
                    }
                });
            case 7:
                return new RoomIntroViewHolder(a(ZeusTransformUtils.mapRes(R.layout.ttlive_room_message_room_intro, "layout", "ttlive_room_message_room_intro"), viewGroup), this.e);
            default:
                throw new IllegalArgumentException("unknown message view type");
        }
    }

    private View a(int i, ViewGroup viewGroup) {
        View a = com.ss.android.ugc.a.a.a.a.a(i, viewGroup);
        return a == null ? ZeusTransformUtils.inflate(this.a, i, viewGroup, false, "com.byted.broadcast.lite") : a;
    }

    public int getItemCount() {
        List<com.bytedance.android.livesdk.chatroom.textmessage.b> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int getItemViewType(int i) {
        com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
        if (!this.g || bVar.getType() != 0 || bVar.x() == null || bVar.y() == null || bVar.B()) {
            return ((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).getType();
        }
        return 3;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.android.livesdk.message.model.i] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.bytedance.android.livesdk.message.model.i] */
    public void a(c cVar, int i) {
        com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
        cVar.a(this.h);
        cVar.a(bVar, i, this.c);
        if (this.f) {
            this.f = false;
            HashMap hashMap = new HashMap();
            hashMap.put("event_name", "ON_FIRST_MSG_SHOW");
            hashMap.put("msg_id", Long.valueOf(bVar.t().getMessageId()));
            hashMap.put("method", bVar.t().getMessageType().getWsMethod());
            j.b().b("ttlive_msg", hashMap);
        }
    }

    public void a(c cVar) {
        cVar.a();
    }

    public void b(c cVar) {
        cVar.b();
    }

    public void a(List<com.bytedance.android.livesdk.chatroom.textmessage.b> list) {
        this.b = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public List<com.bytedance.android.livesdk.chatroom.textmessage.b> b() {
        return this.b;
    }

    public void a(Room room) {
        this.d = room;
    }

    public void a(LayoutInflater layoutInflater) {
        this.a = layoutInflater;
    }

    public void a(boolean z) {
        this.e = z;
    }
}
