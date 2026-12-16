package com.bytedance.android.livesdk.kickout.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BannedListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends com.bytedance.android.live.uikit.recyclerview.a {
    private Context b;
    private List<User> c;
    private String d;
    private long e;
    private String f;
    private boolean g;

    public a(Context context, String str, long j, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.c = new ArrayList();
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.d = str;
        this.e = j;
        this.f = str2;
    }

    public void a(String str) {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            User user = (User) ZeusTransformUtils.preCheckCast(this.c.get(size), User.class, "com.byted.broadcast.lite");
            if (user != null && TextUtils.equals(user.getId(), str)) {
                this.c.remove(size);
                notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // com.bytedance.android.live.uikit.recyclerview.b
    public void a(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 4099) {
            C0168a c0168a = (C0168a) ZeusTransformUtils.preCheckCast(viewHolder, C0168a.class, "com.byted.broadcast.lite");
            if (c0168a != null) {
                c0168a.a(this.d);
                return;
            }
            return;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            bVar.a(this.c, i);
        }
    }

    @Override // com.bytedance.android.live.uikit.recyclerview.b
    public RecyclerView.ViewHolder a(ViewGroup viewGroup, int i) {
        if (i == 4099) {
            return new C0168a(ZeusTransformUtils.inflate(LayoutInflater.from(this.b), ZeusTransformUtils.mapRes(R.layout.ttlive_item_banned_footer, "layout", "ttlive_item_banned_footer"), viewGroup, false, "com.byted.broadcast.lite"));
        }
        Context context = this.b;
        return new b(context, ZeusTransformUtils.inflate(LayoutInflater.from(context), ZeusTransformUtils.mapRes(R.layout.ttlive_item_banned_list, "layout", "ttlive_item_banned_list"), viewGroup, false, "com.byted.broadcast.lite"), this.d, this.e, this.f);
    }

    @Override // com.bytedance.android.live.uikit.recyclerview.b
    public int e() {
        if (this.g) {
            return this.c.size() + 1;
        }
        return this.c.size();
    }

    @Override // com.bytedance.android.live.uikit.recyclerview.b
    public int a(int i) {
        if (this.g && i == this.c.size()) {
            return 4099;
        }
        return super.a(i);
    }

    public void b(boolean z) {
        this.g = z;
    }

    /* compiled from: BannedListAdapter.java */
    /* renamed from: com.bytedance.android.livesdk.kickout.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static class C0168a extends RecyclerView.ViewHolder {
        private TextView a;

        public C0168a(View view) {
            super(view);
            this.a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_ban_hint, "id", "tv_ban_hint")), TextView.class, "com.byted.broadcast.lite");
        }

        public void a(String str) {
            int i;
            String str2;
            TextView textView = this.a;
            if (str.equals("activity_kick_out")) {
                i = R.string.ttlive_hint_kick_out;
                str2 = "ttlive_hint_kick_out";
            } else {
                i = R.string.ttlive_hint_banned_talk;
                str2 = "ttlive_hint_banned_talk";
            }
            textView.setText(ZeusTransformUtils.mapRes(i, "string", str2));
        }
    }
}
