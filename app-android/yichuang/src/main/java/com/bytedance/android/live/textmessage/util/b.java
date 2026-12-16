package com.bytedance.android.live.textmessage.util;

import com.bytedance.android.live.textmessage.a.a;
import com.bytedance.android.live.textmessage.ui.TextMessageRVFoldAnimator;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import java.util.ArrayList;

/* compiled from: MsgRVClearUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public static void a(LiveMessageRecyclerView liveMessageRecyclerView, com.bytedance.android.live.textmessage.a.b bVar, TextMessageRVFoldAnimator textMessageRVFoldAnimator) {
        if (liveMessageRecyclerView == null || bVar == null) {
            return;
        }
        bVar.a(new ArrayList());
        bVar.notifyDataSetChanged();
        liveMessageRecyclerView.setItemAnimator(null);
        if (textMessageRVFoldAnimator != null) {
            textMessageRVFoldAnimator.d();
        }
    }

    public static void a(LiveMessageRecyclerView liveMessageRecyclerView, a aVar, TextMessageRVFoldAnimator textMessageRVFoldAnimator) {
        if (liveMessageRecyclerView == null || aVar == null) {
            return;
        }
        aVar.a(new ArrayList());
        aVar.notifyDataSetChanged();
        liveMessageRecyclerView.setItemAnimator(null);
        if (textMessageRVFoldAnimator != null) {
            textMessageRVFoldAnimator.d();
        }
    }
}
