package com.luxin.yichuang.adapter;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.ControlCustomizeBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.p.e0;
import glide.r_.a.p.t;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CustomizeFunAdapter extends BaseRecyclerAdapter<ControlCustomizeBean> implements View.OnClickListener, View.OnLongClickListener {
    public boolean a;
    public boolean b;
    public boolean c;
    public String[] d;
    public t e;

    /* renamed from: f, reason: collision with root package name */
    public int f20f;
    public b g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnTouchListener {
        public final /* synthetic */ ControlCustomizeBean a;

        public a(ControlCustomizeBean controlCustomizeBean) {
            this.a = controlCustomizeBean;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            glide.w_.a.m.a.c("onTouch:" + motionEvent.getAction());
            int action = motionEvent.getAction();
            boolean z = true;
            if (action != 0) {
                if (action == 1 || action == 3) {
                    if (CustomizeFunAdapter.this.e != null) {
                        CustomizeFunAdapter.this.e.d();
                        CustomizeFunAdapter.this.e = null;
                    }
                } else if (CustomizeFunAdapter.this.e != null) {
                    return CustomizeFunAdapter.this.e.c(motionEvent);
                }
                return false;
            }
            e0.a(MyApp.q(), 90);
            CustomizeFunAdapter customizeFunAdapter = CustomizeFunAdapter.this;
            customizeFunAdapter.f20f = customizeFunAdapter.getItemPosition(this.a);
            if (CustomizeFunAdapter.this.f20f < 0) {
                return false;
            }
            String[] strArr = CustomizeFunAdapter.this.d;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                if (strArr[i].equals(((ControlCustomizeBean) CustomizeFunAdapter.this.getData().get(CustomizeFunAdapter.this.f20f)).getName())) {
                    break;
                }
                i++;
            }
            if (CustomizeFunAdapter.this.e != null) {
                CustomizeFunAdapter.this.e.d();
                CustomizeFunAdapter.this.e = null;
            }
            if (!CustomizeFunAdapter.this.c && z) {
                CustomizeFunAdapter.this.e = new t();
                t tVar = CustomizeFunAdapter.this.e;
                CustomizeFunAdapter customizeFunAdapter2 = CustomizeFunAdapter.this;
                tVar.e(view, customizeFunAdapter2, customizeFunAdapter2);
                CustomizeFunAdapter.this.e.start();
                CustomizeFunAdapter.this.e.c(motionEvent);
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(int i);
    }

    public CustomizeFunAdapter(@Nullable List<ControlCustomizeBean> list) {
        super(R.layout.item_customize_fun, list);
        this.a = true;
        this.d = new String[]{"人像放大", "人像缩小", "人像上移", "人像下移", "人像左移", "人像右移", "前景图上移", "前景图下移", "人像左上移", "人像右上移", "人像左下移", "人像右下移", "滚动飘屏上移", "滚动飘屏下移"};
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, ControlCustomizeBean controlCustomizeBean) {
        baseViewHolder.setIsRecyclable(false);
        baseViewHolder.getView(R.id.iv_customize).setBackgroundResource(controlCustomizeBean.getRes());
        baseViewHolder.getView(R.id.iv_customize_close).setVisibility((this.c || !this.b) ? 8 : 0);
        baseViewHolder.getView(R.id.iv_customize_add).setVisibility(controlCustomizeBean.getName() == null ? 0 : 8);
        if (controlCustomizeBean.getName() == null) {
            if (this.b) {
                baseViewHolder.getView(R.id.iv_customize_add).setBackgroundResource(R.drawable.icon_customize_item_add);
            } else {
                baseViewHolder.getView(R.id.iv_customize_add).setBackgroundResource(R.drawable.icon_customize_item_null);
            }
        }
        if (!this.b && getItemPosition(controlCustomizeBean) > 15) {
            RecyclerView.LayoutParams layoutParams = ((RecyclerView.ViewHolder) baseViewHolder).itemView.getLayoutParams();
            if (this.a) {
                ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                ((RecyclerView.ViewHolder) baseViewHolder).itemView.setVisibility(0);
            } else {
                ((RecyclerView.ViewHolder) baseViewHolder).itemView.setVisibility(8);
                ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            }
            ((RecyclerView.ViewHolder) baseViewHolder).itemView.setLayoutParams(layoutParams);
        }
        baseViewHolder.getView(R.id.iv_customize).setOnClickListener(this);
        baseViewHolder.getView(R.id.iv_customize).setOnTouchListener(new a(controlCustomizeBean));
    }

    public boolean h() {
        return this.b;
    }

    public boolean i() {
        return this.c;
    }

    public void j(boolean z) {
        this.b = z;
        notifyDataSetChanged();
    }

    public void k(boolean z) {
        this.c = z;
    }

    public void l(b bVar) {
        this.g = bVar;
    }

    public void m(boolean z) {
        this.a = z;
        notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar = this.g;
        if (bVar != null) {
            bVar.a(this.f20f);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        bVar.a(this.f20f);
        return false;
    }
}
