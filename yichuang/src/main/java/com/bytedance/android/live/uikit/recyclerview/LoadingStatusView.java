package com.bytedance.android.live.uikit.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.common.utility.Logger;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LoadingStatusView extends FrameLayout {
    List<View> a;
    private final String b;
    private int c;

    public LoadingStatusView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public LoadingStatusView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public LoadingStatusView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.b = LoadingStatusView.class.getSimpleName();
        this.a = new ArrayList(3);
        this.c = -1;
        setBuilder(null);
    }

    public void setBuilder(a aVar) {
        if (aVar == null) {
            aVar = a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        this.a.clear();
        this.a.add(aVar.b);
        this.a.add(aVar.c);
        this.a.add(aVar.d);
        removeAllViews();
        for (int i = 0; i < this.a.size(); i++) {
            View view = (View) ZeusTransformUtils.preCheckCast(this.a.get(i), View.class, "com.byted.broadcast.lite");
            if (view != null) {
                view.setVisibility(4);
                if (view.getParent() != null) {
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(view.getParent(), ViewGroup.class, "com.byted.broadcast.lite")).removeView(view);
                }
                addView(view);
            }
        }
    }

    public void a() {
        int i = this.c;
        if (i == -1) {
            return;
        }
        ((View) ZeusTransformUtils.preCheckCast(this.a.get(i), View.class, "com.byted.broadcast.lite")).setVisibility(4);
        this.c = -1;
    }

    public boolean b() {
        return this.c == -1;
    }

    public void c() {
        setStatus(0);
    }

    public void d() {
        setStatus(1);
    }

    public void e() {
        setStatus(2);
    }

    private void setStatus(int i) {
        int i2 = this.c;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            ((View) ZeusTransformUtils.preCheckCast(this.a.get(i2), View.class, "com.byted.broadcast.lite")).setVisibility(4);
        }
        if (((View) ZeusTransformUtils.preCheckCast(this.a.get(i), View.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        ((View) ZeusTransformUtils.preCheckCast(this.a.get(i), View.class, "com.byted.broadcast.lite")).setVisibility(0);
        this.c = i;
        Logger.d(this.b, "setStatus    " + i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        Context a;
        View b;
        View c;
        View d;

        public a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (context2 == null) {
                throw new IllegalArgumentException("LoadingStatusView.Builder:Context can not be null");
            }
            this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public a a(View view) {
            this.b = view;
            return this;
        }

        public a a(int i) {
            return a(d(i));
        }

        public a b(int i) {
            CircularProgressView a = a();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.height = i;
            layoutParams.width = i;
            layoutParams.gravity = 17;
            a.setLayoutParams(layoutParams);
            return a((View) a);
        }

        public a b(View view) {
            this.c = view;
            return this;
        }

        public a c(int i) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.a), ZeusTransformUtils.mapRes(R.layout.liveuikit_view_default_empty_list, "layout", "liveuikit_view_default_empty_list"), (ViewGroup) null, "com.byted.broadcast.lite"), TextView.class, "com.byted.broadcast.lite");
            textView.setText(i);
            return b(textView);
        }

        public a c(View view) {
            this.d = view;
            return this;
        }

        public a a(int i, View.OnClickListener onClickListener) {
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
            View d = d(i);
            d.setOnClickListener(onClickListener2);
            return c(d);
        }

        private View d(int i) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.a), ZeusTransformUtils.mapRes(R.layout.liveuikit_load_status_item_view, "layout", "liveuikit_load_status_item_view"), (ViewGroup) null, "com.byted.broadcast.lite"), TextView.class, "com.byted.broadcast.lite");
            textView.setText(i);
            return textView;
        }

        private CircularProgressView a() {
            return (CircularProgressView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.a), ZeusTransformUtils.mapRes(R.layout.liveuikit_uikit_load_status_item_progressbar, "layout", "liveuikit_uikit_load_status_item_progressbar"), (ViewGroup) null, "com.byted.broadcast.lite"), CircularProgressView.class, "com.byted.broadcast.lite");
        }

        public static a a(Context context) {
            return new a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).c(ZeusTransformUtils.mapRes(R.string.load_status_empty, "string", "load_status_empty")).a(ZeusTransformUtils.mapRes(R.string.load_status_loading, "string", "load_status_loading")).a(ZeusTransformUtils.mapRes(R.string.load_status_error, "string", "load_status_error"), null);
        }
    }
}
