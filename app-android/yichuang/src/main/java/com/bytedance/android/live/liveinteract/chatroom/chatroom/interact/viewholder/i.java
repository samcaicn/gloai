package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PKRivalsSearchFootViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private TextView f5189a;

    public i(View view) {
        super(view);
        this.f5189a = (TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite");
    }

    public void a(int i) {
        if (i == 0) {
            this.f5189a.setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_rivals_search_result_load_more, "string", "ttlive_pk_rivals_search_result_load_more"));
        } else if (i == 1) {
            this.f5189a.setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_rivals_search_result_nomore, "string", "ttlive_pk_rivals_search_result_nomore"));
        }
    }
}
