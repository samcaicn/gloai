package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.VipFunctionAdapter;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.VipFunctionBean;
import com.luxin.yichuang.recy.Align;
import com.luxin.yichuang.recy.StackLayoutManager;
import com.luxin.yichuang.ui.act.VipActivity;
import com.luxin.yichuang.view.VideoView4;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.p.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipPop extends BasePopupWindow {

    @BindView(R.id.iv_left_more)
    public ImageView ivLeftMore;

    @BindView(R.id.iv_user_head)
    public ImageView ivUserHead;

    @BindView(R.id.iv_vip_type)
    public ImageView ivVipType;
    public int k;
    public float l;
    public FrameLayout m;

    @BindView(R.id.rv_vip_info)
    public RecyclerView rvVipInfo;

    @BindView(R.id.tv_left_more)
    public TextView tvLeftMore;

    @BindView(R.id.tv_user_name)
    public TextView tvUserName;

    @BindView(R.id.tv_vip_tip)
    public TextView tvVipTip;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<List<VipFunctionBean>>> {
        public final /* synthetic */ String d;

        public a(String str) {
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("会员相关信息请求出错");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<VipFunctionBean>> baseObjectResponse) {
            glide.r_.a.g.e.a(baseObjectResponse.getData());
            VipPop.this.k0(this.d);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {
        public final /* synthetic */ VipFunctionAdapter a;

        public b(VipFunctionAdapter vipFunctionAdapter) {
            this.a = vipFunctionAdapter;
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131363267) {
                return;
            }
            if (VipPop.this.l == 1.0f) {
                VipPop.this.l = 0.0f;
            } else if (VipPop.this.l == 0.0f) {
                VipPop.this.l = 1.0f;
            }
            if (((VipFunctionBean) this.a.getItem(i)).getType() == 2) {
                FrameLayout frameLayout = (FrameLayout) this.a.getViewByPosition(i, R.id.fl_videoPlayView);
                ImageView imageView = (ImageView) this.a.getViewByPosition(i, R.id.iv_play_status);
                TextView textView = (TextView) this.a.getViewByPosition(i, R.id.tv_play_status);
                if (frameLayout != null) {
                    VideoView4 videoView4 = (VideoView4) frameLayout.getChildAt(0);
                    if (videoView4 != null) {
                        videoView4.setVoiceNum(VipPop.this.l);
                    }
                    if (imageView == null || textView == null) {
                        return;
                    }
                    if (VipPop.this.l == 0.0f) {
                        imageView.setImageResource(R.drawable.icon_zb_yy_voice_close);
                        textView.setText("开启声音");
                    } else if (VipPop.this.l == 1.0f) {
                        imageView.setImageResource(R.drawable.icon_zb_yy_voice_open);
                        textView.setText("关闭声音");
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements StackLayoutManager.e {
        public final /* synthetic */ VipFunctionAdapter a;

        public c(VipFunctionAdapter vipFunctionAdapter) {
            this.a = vipFunctionAdapter;
        }

        @Override // com.luxin.yichuang.recy.StackLayoutManager.e
        public void a(int i) {
            VipPop.this.k = i;
            VipPop.this.l0(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VipPop.this.a0();
            g.a(VipPop.this.tvLeftMore);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ VipFunctionAdapter a;

        public e(VipFunctionAdapter vipFunctionAdapter) {
            this.a = vipFunctionAdapter;
        }

        @Override // java.lang.Runnable
        public void run() {
            VipPop vipPop = VipPop.this;
            if (vipPop.tvLeftMore != null) {
                vipPop.k = this.a.getData().size() - 1;
                VipPop.this.l0(this.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "会员权益对比_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            WebViewActivity.d0(VipPop.this.i(), "会员权益对比", value123, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public VipPop(Context context, String str) {
        super(context);
        this.l = 1.0f;
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        UserBean j = glide.w_.a.b.b.j();
        if (j.getVipStatus() == 1) {
            if (j.getVipType2() == 4) {
                this.ivVipType.setImageResource(R.drawable.icon_jp_hur);
            } else if (j.getVipId() != 138 && j.getVipId() != 141) {
                if (j.getVipId() != 139 && j.getVipId() != 142) {
                    this.ivVipType.setImageResource(R.drawable.icon_vip_yd);
                    if (j.getVipId() == 1000) {
                        this.ivVipType.setImageResource(R.drawable.icon_ti_yan_vip);
                    }
                } else {
                    this.ivVipType.setImageResource(R.drawable.icon_vip_nd);
                }
            } else {
                this.ivVipType.setImageResource(R.drawable.icon_vip_yj);
            }
        } else {
            if (j.getVipType2() == 1) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_th);
            }
            if (j.getVipType2() == 3) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_ty);
            }
            if (j.getVipType2() == 5) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_tg);
            }
            if (j.getVipType2() == 6) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_pt);
            }
        }
        glide.g_.a.e i = glide.g_.a.b.t(i()).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i.G0(j.getHeadImage());
        i.A0(this.ivUserHead);
        if (!TextUtils.isEmpty(j.getName())) {
            this.tvUserName.setText(j.getName());
        } else {
            this.tvUserName.setText("尾号：" + j0(j.getPhone()));
        }
        if (glide.r_.a.g.e.a.size() == 0) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).H0(), new a(str));
        } else {
            k0(str);
        }
    }

    public void a0() {
        super.a0();
        glide.w_.a.m.a.b("aaat", "showPopupWindow");
    }

    public View b() {
        View e2 = e(R.layout.pop_vip);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public String j0(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }

    public final void k0(String str) {
        VipFunctionBean vipFunctionBean;
        ArrayList arrayList = new ArrayList(glide.r_.a.g.e.a);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                vipFunctionBean = null;
                break;
            } else {
                vipFunctionBean = (VipFunctionBean) it.next();
                if (TextUtils.equals(vipFunctionBean.getName(), str)) {
                    break;
                }
            }
        }
        if (vipFunctionBean != null) {
            this.tvVipTip.setText(vipFunctionBean.getDesction());
            arrayList.remove(vipFunctionBean);
            arrayList.add(vipFunctionBean);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        arrayList2.addAll(arrayList);
        arrayList2.addAll(arrayList);
        glide.r_.a.l.a aVar = new glide.r_.a.l.a();
        aVar.d = 0.8f;
        aVar.e = 0.4f;
        aVar.b = 2;
        aVar.c = arrayList2.size() - 1;
        aVar.a = glide.w_.a.m.c.i(27.0f);
        aVar.g = Align.RIGHT;
        VipFunctionAdapter vipFunctionAdapter = new VipFunctionAdapter(arrayList2);
        vipFunctionAdapter.addChildClickViewIds(new int[]{R.id.ll_open_close_voice});
        vipFunctionAdapter.setOnItemChildClickListener(new b(vipFunctionAdapter));
        StackLayoutManager stackLayoutManager = new StackLayoutManager(aVar);
        stackLayoutManager.setOnSelPositionCallback(new c(vipFunctionAdapter));
        this.rvVipInfo.setLayoutManager(stackLayoutManager);
        this.rvVipInfo.setAdapter(vipFunctionAdapter);
        BaseActivity baseActivity = (BaseActivity) i();
        baseActivity.m().post(new d());
        baseActivity.m().postDelayed(new e(vipFunctionAdapter), 200L);
    }

    public final void l0(VipFunctionAdapter vipFunctionAdapter) {
        glide.w_.a.m.a.b("aaat", "SCROLL_STATE_IDLE_停止滚动:" + this.k);
        FrameLayout frameLayout = this.m;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.m = null;
        }
        int size = vipFunctionAdapter.getData().size();
        int i = this.k;
        if (size < i) {
            return;
        }
        VipFunctionBean vipFunctionBean = (VipFunctionBean) vipFunctionAdapter.getItem(i);
        this.tvVipTip.setText(vipFunctionBean.getDesction());
        glide.w_.a.m.a.b("aaat", "SCROLL_STATE_IDLE_停止滚动:" + vipFunctionBean.getName());
        if (vipFunctionBean.getType() == 2) {
            FrameLayout frameLayout2 = (FrameLayout) vipFunctionAdapter.getViewByPosition(this.k, R.id.fl_videoPlayView);
            this.m = frameLayout2;
            ImageView imageView = (ImageView) vipFunctionAdapter.getViewByPosition(this.k, R.id.iv_play_status);
            TextView textView = (TextView) vipFunctionAdapter.getViewByPosition(this.k, R.id.tv_play_status);
            if (frameLayout2 != null) {
                VideoView4 videoView4 = new VideoView4(i());
                videoView4.setVoiceNum(this.l);
                videoView4.setVideoPath(vipFunctionBean.getUrl());
                frameLayout2.addView(videoView4);
                if (imageView == null || textView == null) {
                    return;
                }
                float f2 = this.l;
                if (f2 == 0.0f) {
                    imageView.setImageResource(R.drawable.icon_zb_yy_voice_close);
                    textView.setText("开启声音");
                } else if (f2 == 1.0f) {
                    imageView.setImageResource(R.drawable.icon_zb_yy_voice_open);
                    textView.setText("关闭声音");
                }
            }
        }
    }

    @OnClick({R.id.tv_look_vip_qy, R.id.tv_look_vip_type, 2131362404})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
                f();
                return;
            case R.id.tv_look_vip_qy /* 2131365016 */:
                PtVipBean ptVipBean = new PtVipBean();
                ptVipBean.setKey123("quanyiduibi_yc");
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new f());
                return;
            case R.id.tv_look_vip_type /* 2131365017 */:
                VipActivity.W0(i());
                return;
            default:
                return;
        }
    }
}
