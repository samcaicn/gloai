package com.bytedance.android.live.textmessage.a_;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.textmessage.viewholder.AudioTextMessageViewHolder;
import com.bytedance.android.live.textmessage.viewholder.RoomIntroViewHolder;
import com.bytedance.android.live.textmessage.viewholder.c;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.live.textmessage.viewholder.f;
import com.bytedance.android.live.textmessage.viewholder.g;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* compiled from: BCMessageListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends RecyclerView.Adapter<c> {
    private LayoutInflater a;
    private List<com.bytedance.android.livesdk.chatroom.textmessage.b> b;
    private Room c;
    private boolean e;
    private WeakReference<RecyclerView> f;
    private final TextConfig g;
    private boolean d = true;
    private View.OnClickListener h = new View.OnClickListener() { // from class: com.bytedance.android.live.textmessage.a_.a.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ZeusTransformUtils.instanceOf(view.getTag(), com.bytedance.android.livesdk.chatroom.textmessage.a_.class)) {
                ((com.bytedance.android.livesdk.chatroom.textmessage.a) ZeusTransformUtils.preCheckCast(view.getTag(), com.bytedance.android.livesdk.chatroom.textmessage.a_.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a.this.c);
            }
        }
    };

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, "com.byted.broadcast.lite"));
    }

    public a() {
        this.e = false;
        this.e = false;
        if (MessageStyleFormatter.e()) {
            this.g = new TextConfig(MessageStyleFormatter.b(true), an.a(24.0f));
        } else {
            this.g = new TextConfig(an.a(14.0f), an.a(24.0f));
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f = new WeakReference<>(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Room d() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Room c() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Room b() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Room a() {
        return this.c;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            if (this.e) {
                return new g(a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_message_v3, "layout", "ttlive_item_chat_room_message_v3"), viewGroup), new com.bytedance.android.live.textmessage.f.a() { // from class: com.bytedance.android.live.textmessage.a_.-$$Lambda$a$mW_pd66JNgilv8tNKihspKJFrig
                    @Override // com.bytedance.android.live.textmessage.f.a
                    public final Room get() {
                        Room d;
                        d = a.this.d();
                        return d;
                    }
                });
            }
            return new f(a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_message_v2, "layout", "ttlive_item_chat_room_message_v2"), viewGroup), new com.bytedance.android.live.textmessage.f.a() { // from class: com.bytedance.android.live.textmessage.a_.-$$Lambda$a$iXGuVgGX3rRbim9-W1gpxIHTyJk
                @Override // com.bytedance.android.live.textmessage.f.a
                public final Room get() {
                    Room c;
                    c = a.this.c();
                    return c;
                }
            });
        }
        if (i == 1) {
            return new com.bytedance.android.live.textmessage.viewholder.a(a(ZeusTransformUtils.mapRes(R.layout.ttlive_room_rich_chat_message_v2, "layout", "ttlive_room_rich_chat_message_v2"), viewGroup), this.h);
        }
        if (i == 2) {
            return new f(a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_message_v2, "layout", "ttlive_item_chat_room_message_v2"), viewGroup), new com.bytedance.android.live.textmessage.f.a() { // from class: com.bytedance.android.live.textmessage.a_.-$$Lambda$a$J0otVY6-lF7-CeozJtoQqbI8Gzw
                @Override // com.bytedance.android.live.textmessage.f.a
                public final Room get() {
                    Room b;
                    b = a.this.b();
                    return b;
                }
            });
        }
        if (i != 6) {
            if (i == 7) {
                return new RoomIntroViewHolder(a(ZeusTransformUtils.mapRes(R.layout.ttlive_room_message_room_intro, "layout", "ttlive_room_message_room_intro"), viewGroup), true);
            }
            throw new IllegalArgumentException("unknown message view type");
        }
        View a = a(ZeusTransformUtils.mapRes(R.layout.ttlive_item_chat_room_audio_message, "layout", "ttlive_item_chat_room_audio_message"), viewGroup);
        if (a.getLayoutParams() == null) {
            a.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        }
        return new AudioTextMessageViewHolder(a, new com.bytedance.android.live.textmessage.f.a() { // from class: com.bytedance.android.live.textmessage.a_.-$$Lambda$a$A9qlCO3hLW433kmdIlh2WLxpxt8
            @Override // com.bytedance.android.live.textmessage.f.a
            public final Room get() {
                Room a2;
                a2 = a.this.a();
                return a2;
            }
        });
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
        return ((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).getType();
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.android.livesdk.message.model.i] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.bytedance.android.livesdk.message.model.i] */
    public void a(c cVar, int i) {
        com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
        cVar.a(this.f);
        cVar.a(bVar, i, this.g);
        if (this.d) {
            this.d = false;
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

    public void a(List<com.bytedance.android.livesdk.chatroom.textmessage.b> list) {
        this.b = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public void a(Room room) {
        this.c = room;
    }

    public void a(LayoutInflater layoutInflater) {
        this.a = layoutInflater;
    }
}
