package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.HomeVideoAdapter;
import com.luxin.yichuang.bean.HomeVideoBean;
import com.luxin.yichuang.ui.act.MainActivity;
import glide.g_.a.e;
import java.util.List;
import java.util.Random;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeVideoAdapter extends RecyclerView.Adapter<b> {
    public List<HomeVideoBean> a;
    public a b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();

        void onItemClick(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends RecyclerView.ViewHolder {
        public ImageView a;
        public TextView b;
        public TextView c;
        public TextView d;
        public TextView e;

        /* renamed from: f, reason: collision with root package name */
        public ImageView f22f;
        public ImageView g;

        public b(@NonNull View view) {
            super(view);
            this.a = (ImageView) view.findViewById(R.id.iv_home_video_cover);
            this.b = (TextView) view.findViewById(R.id.tv_look_cunt);
            this.c = (TextView) view.findViewById(R.id.tv_video_title);
            this.d = (TextView) view.findViewById(R.id.tv_video_type);
            this.e = (TextView) view.findViewById(R.id.tv_index);
            this.f22f = (ImageView) view.findViewById(R.id.iv_gif);
            this.g = (ImageView) view.findViewById(R.id.iv_logo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public /* synthetic */ void c(int i, View view) {
            if (HomeVideoAdapter.this.b != null) {
                HomeVideoAdapter.this.b.onItemClick(i);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public /* synthetic */ void e(View view) {
            if (HomeVideoAdapter.this.b != null) {
                HomeVideoAdapter.this.b.a();
            }
        }

        public void a(HomeVideoBean homeVideoBean, final int i) {
            int type = homeVideoBean.getType();
            if (type == 1) {
                this.d.setText("易创老师");
            } else if (type == 2) {
                this.d.setText("易创团队");
            } else if (type != 3) {
                this.d.setText("");
                if (!TextUtils.isEmpty(MainActivity.Y)) {
                    this.d.setText(MainActivity.Y);
                }
            } else {
                this.d.setText("易创官方");
            }
            if (TextUtils.isEmpty(MainActivity.X)) {
                this.g.setImageResource(R.drawable.icon_app_log);
            } else {
                e i2 = glide.g_.a.b.u(((RecyclerView.ViewHolder) this).itemView.getContext()).i().Z(R.drawable.icon_app_log).i(R.drawable.icon_app_log);
                i2.G0(MainActivity.X);
                i2.A0(this.g);
            }
            this.c.setText(homeVideoBean.getTitle());
            int nextInt = new Random().nextInt(500) + 1000;
            this.b.setText(nextInt + "人观看");
            String cover1 = homeVideoBean.getCover1();
            if (TextUtils.isEmpty(cover1)) {
                cover1 = homeVideoBean.getCover();
            }
            glide.g_.a.b.u(((RecyclerView.ViewHolder) this).itemView.getContext()).t(cover1).i(2131232369).Z(2131232369).A0(this.a);
            glide.g_.a.b.u(((RecyclerView.ViewHolder) this).itemView.getContext()).k().E0(Integer.valueOf(R.drawable.icon_look_zb_cunt)).A0(this.f22f);
            this.a.setOnClickListener(new View.OnClickListener() { // from class: glide.r_.a.a.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeVideoAdapter.b.this.c(i, view);
                }
            });
            this.e.setOnClickListener(new View.OnClickListener() { // from class: glide.r_.a.a.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeVideoAdapter.b.this.e(view);
                }
            });
        }
    }

    public HomeVideoAdapter(List<HomeVideoBean> list) {
        this.a = list;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i) {
        int realPosition = getRealPosition(i);
        bVar.a(this.a.get(realPosition), realPosition);
    }

    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_home_video, viewGroup, false));
    }

    public void d(a aVar) {
        this.b = aVar;
    }

    public void e(List<HomeVideoBean> list) {
        this.a = list;
        notifyDataSetChanged();
    }

    public List<HomeVideoBean> getData() {
        return this.a;
    }

    public int getItemCount() {
        List<HomeVideoBean> list = this.a;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.a.size();
    }

    public final int getRealPosition(int i) {
        List<HomeVideoBean> list = this.a;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return i % this.a.size();
    }
}
