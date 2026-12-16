package com.bytedance.android.live.uikit.viewpager;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;

/* compiled from: AbsPagerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends PagerAdapter {
    protected final LinkedList<View> a;
    protected final LayoutInflater b;
    protected final Context c;

    public abstract View a(int i, View view, ViewGroup viewGroup);

    public void a(View view) {
    }

    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public a(Context context, LayoutInflater layoutInflater) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = new LinkedList<>();
        this.b = layoutInflater;
        this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View a = a(i, !this.a.isEmpty() ? (View) ZeusTransformUtils.preCheckCast(this.a.removeFirst(), View.class, "com.byted.broadcast.lite") : null, viewGroup);
        viewGroup.addView(a);
        return a;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj == null) {
            return;
        }
        View view = (View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite");
        viewGroup.removeView(view);
        this.a.add(view);
        a(view);
    }
}
