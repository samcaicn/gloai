package com.luxin.yichuang.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import glide.r_.a.d.j;
import glide.r_.a.p.x;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TransitionsAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public String a;
    public long b;
    public String c;
    public long d;
    public boolean e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TransitionsAdapter.this.e) {
                q.a.a.c.c().l(new j("该动画限时体验已到期！请先在直播端开通SVIP！"));
            } else {
                glide.r_.a.g.e.n("动画体验");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ long b;

        public b(TransitionsAdapter transitionsAdapter, ImageView imageView, long j) {
            this.a = imageView;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.d(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ long b;

        public c(TransitionsAdapter transitionsAdapter, ImageView imageView, long j) {
            this.a = imageView;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.e(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ long b;

        public d(TransitionsAdapter transitionsAdapter, ImageView imageView, long j) {
            this.a = imageView;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.g(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ long b;

        public e(TransitionsAdapter transitionsAdapter, ImageView imageView, long j) {
            this.a = imageView;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.c(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ long b;

        public f(TransitionsAdapter transitionsAdapter, ImageView imageView, long j) {
            this.a = imageView;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.b(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ long b;

        public g(TransitionsAdapter transitionsAdapter, ImageView imageView, long j) {
            this.a = imageView;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.f(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ long b;

        public h(TransitionsAdapter transitionsAdapter, ImageView imageView, long j) {
            this.a = imageView;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.a(this.a, this.b);
        }
    }

    public TransitionsAdapter(List<String> list, Context context) {
        super(R.layout.item_transitions, list);
        this.a = "no_animation";
        this.b = 1000L;
        this.c = "no_animation";
        this.d = 1000L;
        this.e = false;
    }

    public TransitionsAdapter(List<String> list, Context context, int i) {
        super(i, list);
        this.a = "no_animation";
        this.b = 1000L;
        this.c = "no_animation";
        this.d = 1000L;
        this.e = false;
        this.e = true;
    }

    public TransitionsAdapter(List<String> list, Context context, boolean z) {
        super(R.layout.item_transitions, list);
        this.a = "no_animation";
        this.b = 1000L;
        this.c = "no_animation";
        this.d = 1000L;
        this.e = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        char c2;
        char c3;
        TransitionsAdapter transitionsAdapter;
        int i;
        baseViewHolder.setIsRecyclable(false);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        imageView.clearAnimation();
        baseViewHolder.getView(R.id.iv_img).setVisibility(0);
        baseViewHolder.getView(R.id.fl_no_animation).setVisibility(8);
        baseViewHolder.getView(R.id.fl_sel).setVisibility(8);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        imageView2.setVisibility(8);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_ty);
        View view = baseViewHolder.getView(R.id.view_no_permission);
        textView.setVisibility(8);
        view.setVisibility(8);
        view.setOnClickListener(new a());
        imageView.setImageResource(R.drawable.ic_transitions_defaut);
        if (!this.e) {
            TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_anim_show);
            if (str.equals("use_all_transitions")) {
                String str2 = this.c;
                str2.hashCode();
                switch (str2.hashCode()) {
                    case -1428533772:
                        if (str2.equals("move_and_scale")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1367982385:
                        if (str2.equals("big_to_smaller")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1118360059:
                        if (str2.equals("top_to_bottom")) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1085344219:
                        if (str2.equals("bottom_to_top")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -949311866:
                        if (str2.equals("no_animation")) {
                            c2 = 4;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -87315416:
                        if (str2.equals("right_to_left")) {
                            c2 = 5;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 92909918:
                        if (str2.equals("alpha")) {
                            c2 = 6;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 664462176:
                        if (str2.equals("small_to_bigger")) {
                            c2 = 7;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1553519760:
                        if (str2.equals("left_to_right")) {
                            c2 = '\b';
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        textView2.setText("移动缩放");
                        break;
                    case 1:
                        textView2.setText("逐渐缩小");
                        break;
                    case 2:
                        textView2.setText("从上进入");
                        break;
                    case 3:
                        textView2.setText("从下进入");
                        break;
                    case 4:
                        textView2.setText("无效果");
                        break;
                    case 5:
                        textView2.setText("从右进入");
                        break;
                    case 6:
                        textView2.setText("淡入");
                        break;
                    case 7:
                        textView2.setText("逐渐放大");
                        break;
                    case '\b':
                        textView2.setText("从左进入");
                        break;
                }
            }
        } else {
            TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_p_skip_location);
            textView3.setVisibility(8);
            if (str.equals("skip_location_1") || str.equals("skip_location_2")) {
                textView3.setText(glide.r_.a.b.b.a(str));
                textView3.setVisibility(0);
                imageView.setImageResource(R.color.bg_3F3764);
                baseViewHolder.setText(2131364696, "移动缩放");
            }
        }
        String str3 = str.equals("use_all_transitions") ? "no_animation" : str;
        imageView2.setImageResource(2131232048);
        str3.hashCode();
        switch (str3.hashCode()) {
            case -1428533772:
                if (str3.equals("move_and_scale")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -1367982385:
                if (str3.equals("big_to_smaller")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -1118360059:
                if (str3.equals("top_to_bottom")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case -1085344219:
                if (str3.equals("bottom_to_top")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case -949311866:
                if (str3.equals("no_animation")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case -87315416:
                if (str3.equals("right_to_left")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case 92909918:
                if (str3.equals("alpha")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 617134474:
                if (str3.equals("use_locus_anim")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case 664462176:
                if (str3.equals("small_to_bigger")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case 1553519760:
                if (str3.equals("left_to_right")) {
                    c3 = '\t';
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        switch (c3) {
            case 0:
                transitionsAdapter = this;
                baseViewHolder.setText(2131364696, "移动缩放");
                transitionsAdapter.c(textView, view, "移动缩放");
                imageView2.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                i = 0;
                imageView2.setVisibility(0);
                break;
            case 1:
                transitionsAdapter = this;
                baseViewHolder.setText(2131364696, "逐渐缩小");
                imageView.post(new f(transitionsAdapter, imageView, 1000L));
                i = 0;
                break;
            case 2:
                transitionsAdapter = this;
                baseViewHolder.setText(2131364696, "从上进入");
                imageView.post(new d(transitionsAdapter, imageView, 1000L));
                transitionsAdapter.c(textView, view, "");
                imageView2.setVisibility(0);
                i = 0;
                break;
            case 3:
                transitionsAdapter = this;
                baseViewHolder.setText(2131364696, "从下进入");
                imageView.post(new e(transitionsAdapter, imageView, 1000L));
                transitionsAdapter.c(textView, view, "");
                imageView2.setVisibility(0);
                i = 0;
                break;
            case 4:
                transitionsAdapter = this;
                baseViewHolder.getView(R.id.fl_no_animation).setVisibility(0);
                baseViewHolder.getView(R.id.iv_img).setVisibility(8);
                baseViewHolder.setText(2131364696, "无设置");
                i = 0;
                break;
            case 5:
                transitionsAdapter = this;
                baseViewHolder.setText(2131364696, "从右进入");
                imageView.post(new c(transitionsAdapter, imageView, 1000L));
                transitionsAdapter.c(textView, view, "");
                i = 0;
                imageView2.setVisibility(0);
                break;
            case 6:
                transitionsAdapter = this;
                baseViewHolder.setText(2131364696, "淡入");
                imageView.post(new h(transitionsAdapter, imageView, 1000L));
                i = 0;
                break;
            case 7:
                transitionsAdapter = this;
                imageView.setImageResource(R.drawable.icon_locus_anim);
                baseViewHolder.setText(2131364696, "轨迹动画");
                transitionsAdapter.c(textView, view, "");
                i = 0;
                imageView2.setVisibility(0);
                break;
            case '\b':
                transitionsAdapter = this;
                baseViewHolder.setText(2131364696, "逐渐放大");
                imageView.post(new g(transitionsAdapter, imageView, 1000L));
                i = 0;
                break;
            case '\t':
                baseViewHolder.setText(2131364696, "从左进入");
                transitionsAdapter = this;
                imageView.post(new b(transitionsAdapter, imageView, 1000L));
                transitionsAdapter.c(textView, view, "");
                i = 0;
                imageView2.setVisibility(0);
                break;
            default:
                transitionsAdapter = this;
                i = 0;
                break;
        }
        if (transitionsAdapter.a.equals(str)) {
            baseViewHolder.getView(R.id.fl_sel).setVisibility(i);
        }
    }

    public final void c(TextView textView, View view, String str) {
        if (!glide.w_.a.b.b.a && !glide.w_.a.b.b.c && !glide.w_.a.b.b.b) {
            textView.setVisibility(0);
            if (glide.w_.a.b.b.f416f) {
                textView.setText("限时体验中");
            } else {
                textView.setText("体验已到期");
                view.setVisibility(0);
            }
        }
        if (TextUtils.equals(str, "移动缩放") && glide.w_.a.b.b.d) {
            textView.setVisibility(8);
            view.setVisibility(8);
        }
    }

    public void d(boolean z) {
    }
}
