package com.bytedance.android.live.core.widget.b_;

import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SimpleViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.bytedance.android.live.core.g.a {

    /* renamed from: a, reason: collision with root package name */
    private SparseArray<View> f3765a;

    /* renamed from: b, reason: collision with root package name */
    private Map<String, Object> f3766b;

    @Override // com.bytedance.android.live.core.g.a
    public void a(Object obj, int i) {
    }

    public a(View view) {
        super(view);
        this.f3766b = new HashMap();
        this.f3765a = new SparseArray<>();
        this.itemView.setTag(this);
    }

    public <V extends View> V a(int i) {
        V v = (V) ZeusTransformUtils.preCheckCast(this.f3765a.get(i), View.class, "com.byted.broadcast.lite");
        if (v != null) {
            return v;
        }
        V v2 = (V) this.itemView.findViewById(i);
        this.f3765a.put(i, v2);
        return v2;
    }

    public a a(int i, String str) {
        ((TextView) ZeusTransformUtils.preCheckCast(a(i), TextView.class, "com.byted.broadcast.lite")).setText(str);
        return this;
    }

    public a a(int i, CharSequence charSequence) {
        ((TextView) ZeusTransformUtils.preCheckCast(a(i), TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
        return this;
    }

    public void b(Object obj) {
        this.f3766b.put("__________", obj);
    }
}
