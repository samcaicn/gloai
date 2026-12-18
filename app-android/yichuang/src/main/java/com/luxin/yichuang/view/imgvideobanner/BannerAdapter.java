package com.luxin.yichuang.view.imgvideobanner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView;
import com.luxin.yichuang.zb.ZbSettingConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BannerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public ArrayList<glide.r_.a.q.u.a> b;
    public MyImgVideoBannerView.f c;
    public MyImgVideoBannerView.d d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public ZbSettingConfig f227f;
    public VideoHolder g;
    public boolean h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BannerAdapter.this.d != null) {
                BannerAdapter.this.d.a(this.a);
            }
        }
    }

    public BannerAdapter(Context context, ArrayList<glide.r_.a.q.u.a> arrayList, MyImgVideoBannerView.f fVar) {
        this.a = context;
        this.b = arrayList;
        this.c = fVar;
    }

    public void b(MyImgVideoBannerView.d dVar) {
        this.d = dVar;
    }

    public void c(List<glide.r_.a.q.u.a> list) {
        VideoHolder videoHolder = this.g;
        if (videoHolder != null) {
            videoHolder.f();
        }
        this.b.clear();
        this.b.addAll(list);
        notifyDataSetChanged();
    }

    public void d(boolean z) {
        this.e = z;
    }

    public void e(boolean z) {
        this.h = z;
    }

    public void f(ZbSettingConfig zbSettingConfig) {
        this.f227f = zbSettingConfig;
    }

    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    public int getItemViewType(int i) {
        if (this.b.size() > 0) {
            return this.b.get(i % this.b.size()).f397f;
        }
        return super.getItemViewType(i);
    }

    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        VideoHolder b;
        if (this.b.size() == 0 || viewHolder == null) {
            return;
        }
        int size = i % this.b.size();
        int i2 = this.b.get(size).f397f;
        BaseViewHolder baseViewHolder = (BaseViewHolder) viewHolder;
        if (i2 != 1) {
            if (i2 != 2 || (b = baseViewHolder.b()) == null) {
                return;
            }
            b.e(this.b.get(size), this.f227f);
            return;
        }
        PicViewHolder a2 = baseViewHolder.a();
        if (a2 != null) {
            a2.e(this.e);
            a2.f(this.h);
            a2.d(this.b.get(size));
            ((RecyclerView.ViewHolder) a2).itemView.setOnClickListener(new a(size));
        }
    }

    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 2) {
            return new VideoHolder(LayoutInflater.from(this.a).inflate(R.layout.layout_my_banner_video, viewGroup, false), 2, this.c, this.a);
        }
        return new PicViewHolder(LayoutInflater.from(this.a).inflate(R.layout.layout_my_banner_img, viewGroup, false), 1);
    }

    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder == null || !(viewHolder instanceof VideoHolder)) {
            return;
        }
        this.g = (VideoHolder) viewHolder;
    }

    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
    }
}
