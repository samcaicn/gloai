package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FloatSoundEffectAdapter;
import com.luxin.yichuang.adapter.PendantBatchClassifyTabAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.FloatPendantChangeDialogLayersBean;
import com.luxin.yichuang.bean.LiveUseVipBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.view.FloatMarqueeView;
import com.luxin.yichuang.view.controller.ControllerDjwTzView;
import com.luxin.yichuang.view.controller.ControllerGjTzView;
import com.luxin.yichuang.view.controller.ControllerRxTsView;
import com.luxin.yichuang.view.controller.ControllerSelCjzCjView;
import com.luxin.yichuang.view.controller.ControllerYunJinView;
import com.luxin.yichuang.view.controller.FloatVoiceView;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NiceImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatControlDialogView extends FrameLayout {
    public a0 A;
    public b0 B;
    public z C;
    public List<BgBean.ProductBean> D;
    public List<PendantClassifyEntity> E;
    public int F;
    public List<PendantCustomEntity> G;
    public c0 H;
    public String I;
    public FloatSoundEffectAdapter J;
    public PendantBatchClassifyTabAdapter K;
    public Timer L;
    public RelativeLayout M;
    public Context a;
    public x b;
    public f0 c;

    @BindView(R.id.controllerDjwTzView)
    public ControllerDjwTzView controllerDjwTzView;

    @BindView(R.id.controllerGjTzView)
    public ControllerGjTzView controllerGjTzView;

    @BindView(R.id.controllerRxTsView)
    public ControllerRxTsView controllerRxTsView;

    @BindView(R.id.controllerSelCjzCjView)
    public ControllerSelCjzCjView controllerSelCjzCjView;

    @BindView(R.id.controllerYunJinView)
    public ControllerYunJinView controllerYunJinView;
    public d0 d;
    public g0 e;

    @BindView(R.id.et_bg_search)
    public EditText etBgSearch;

    @BindView(R.id.et_foreground_search)
    public EditText etForegroundSearch;

    @BindView(R.id.et_pendant_search)
    public EditText etPendantSearch;

    @BindView(R.id.et_theme_search)
    public EditText etThemeSearch;

    /* renamed from: f, reason: collision with root package name */
    public y f170f;

    @BindView(R.id.floatMarqueeView)
    public FloatMarqueeView floatMarqueeView;

    @BindView(R.id.floatVoiceView)
    public FloatVoiceView floatVoiceView;
    public e0 g;
    public int h;
    public x i;

    @BindView(R.id.iv_bg_sound_add)
    public ImageView ivBgSoundAdd;

    @BindView(R.id.iv_bg_sound_sub)
    public ImageView ivBgSoundSub;

    @BindView(R.id.iv_bg_sound_switch)
    public ImageView ivBgSoundSwitch;

    @BindView(R.id.iv_foreground_sound_add)
    public ImageView ivForegroundSoundAdd;

    @BindView(R.id.iv_foreground_sound_sub)
    public ImageView ivForegroundSoundSub;

    @BindView(R.id.iv_foreground_sound_switch)
    public ImageView ivForegroundSoundSwitch;
    public f0 j;
    public List<TemplateEntity> k;
    public List<BgBean> l;

    @BindView(R.id.ll_bg_search_et_container)
    public LinearLayout llBgSearchEtContainer;

    @BindView(R.id.ll_btn_bg_sound_switch)
    public LinearLayout llBtnBgSoundSwitch;

    @BindView(R.id.ll_btn_foreground_sound_switch)
    public LinearLayout llBtnForegroundSoundSwitch;

    @BindView(R.id.ll_btn_sound_effect_stop)
    public LinearLayout llBtnSoundEffectStop;

    @BindView(R.id.ll_change_foreground_dialog)
    public LinearLayout llChangeForegroundDialog;

    @BindView(R.id.ll_foreground_search_dialog)
    public LinearLayout llForegroundSearchDialog;

    @BindView(R.id.ll_pendant_classify_dialog)
    public LinearLayout llPendantClassifyDialog;

    @BindView(R.id.ll_pendant_search_et_container)
    public LinearLayout llPendantSearchEtContainer;

    @BindView(R.id.ll_prompt_dialog)
    public LinearLayout llPromptDialog;

    @BindView(R.id.ll_search_dialog)
    public LinearLayout llSearchDialog;

    @BindView(R.id.ll_search_tab_bg)
    public LinearLayout llSearchTabBg;

    @BindView(R.id.ll_search_tab_pendant)
    public LinearLayout llSearchTabPendant;

    @BindView(R.id.ll_search_tab_theme)
    public LinearLayout llSearchTabTheme;

    @BindView(R.id.ll_sound_effect_dialog)
    public LinearLayout llSoundEffectDialog;

    @BindView(R.id.ll_theme_search_et_container)
    public LinearLayout llThemeSearchEtContainer;

    @BindView(R.id.ll_track_dialog)
    public LinearLayout llTrackDialog;

    @BindView(R.id.ll_zj_use)
    public LinearLayout llZjUse;
    public List<PendantCustomEntity> m;
    public List<TemplateEntity> n;
    public List<BgBean> o;
    public List<PendantCustomEntity> p;
    public List<TemplateEntity> q;
    public List<BgBean> r;

    @BindView(R.id.rl_bg_change_dialog)
    public RelativeLayout rlBgChangeDialog;

    @BindView(R.id.rl_bg_change_tips_dialog)
    public RelativeLayout rlBgChangeTipsDialog;

    @BindView(R.id.rl_dialog_container)
    public RelativeLayout rlDialogContainer;

    @BindView(R.id.rl_foreground_sound_change_dialog)
    public RelativeLayout rlForegroundSoundChangeDialog;

    @BindView(R.id.rv_bg_recently_used)
    public RecyclerView rvBgRecentlyUsed;

    @BindView(R.id.rv_bg_recently_used_track)
    public RecyclerView rvBgRecentlyUsedTrack;

    @BindView(R.id.rv_bg_search)
    public RecyclerView rvBgSearch;

    @BindView(R.id.rv_change_foreground)
    public RecyclerView rvChangeForeground;

    @BindView(R.id.rv_classify_pendant)
    public RecyclerView rvClassifyPendant;

    @BindView(R.id.rv_classify_title)
    public RecyclerView rvClassifyTitle;

    @BindView(R.id.rv_foreground_recently_used)
    public RecyclerView rvForegroundRecentlyUsed;

    @BindView(R.id.rv_foreground_search)
    public RecyclerView rvForegroundSearch;

    @BindView(R.id.rv_pendant_recently_used)
    public RecyclerView rvPendantRecentlyUsed;

    @BindView(R.id.rv_pendant_search)
    public RecyclerView rvPendantSearch;

    @BindView(R.id.mRecycler_sound_effect)
    public RecyclerView rvSoundEffect;

    @BindView(R.id.rv_theme_recently_used)
    public RecyclerView rvThemeRecentlyUsed;

    @BindView(R.id.rv_theme_recently_used_track)
    public RecyclerView rvThemeRecentlyUsedTrack;

    @BindView(R.id.rv_theme_search)
    public RecyclerView rvThemeSearch;
    public List<PendantCustomEntity> s;
    public List<BgBean.ProductBean> t;

    @BindView(R.id.tv_bg_sound_percent)
    public TextView tvBgSoundPercent;

    @BindView(R.id.tv_btn_bg_sound_change_close)
    public TextView tvBtnBgSoundChangeClose;

    @BindView(R.id.tv_btn_bg_sound_change_tips_close)
    public TextView tvBtnBgSoundChangeTipsClose;

    @BindView(R.id.tv_btn_change_foreground_close)
    public TextView tvBtnChangeForegroundClose;

    @BindView(R.id.tv_btn_classify_close)
    public TextView tvBtnClassifyClose;

    @BindView(R.id.tv_btn_foreground_close)
    public TextView tvBtnForegroundClose;

    @BindView(R.id.tv_btn_foreground_sound_change_close)
    public TextView tvBtnForegroundSoundChangeClose;

    @BindView(R.id.tv_btn_prompt_close)
    public TextView tvBtnPromptClose;

    @BindView(R.id.tv_btn_prompt_text_size_bigger)
    public TextView tvBtnPromptTextSizeBigger;

    @BindView(R.id.tv_btn_prompt_text_size_nomal)
    public TextView tvBtnPromptTextSizeNomal;

    @BindView(R.id.tv_btn_search_close)
    public TextView tvBtnSearchClose;

    @BindView(R.id.tv_btn_sound_effect_close)
    public TextView tvBtnSoundEffectClose;

    @BindView(R.id.tv_btn_track_close)
    public TextView tvBtnTrackClose;

    @BindView(R.id.tv_foreground_sound_percent)
    public TextView tvForegroundSoundPercent;

    @BindView(R.id.tv_prompt_content)
    public TextView tvPromptContent;

    @BindView(R.id.tv_search_bg)
    public TextView tvSearchBg;

    @BindView(R.id.tv_search_pendant)
    public TextView tvSearchPendant;

    @BindView(R.id.tv_search_theme)
    public TextView tvSearchTheme;

    @BindView(R.id.tv_toast)
    public TextView tvToast;

    @BindView(R.id.tv_ty)
    public TextView tvTy;
    public int u;
    public int v;

    @BindView(R.id.v_dialog_bg)
    public View vDialogBg;

    @BindView(R.id.v_line)
    public View vLine;
    public List<PendantCustomEntity> w;
    public List<SoundEffectEntity> x;
    public List<BgBean.ProductBean> y;
    public List<BgBean.ProductBean> z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<LiveUseVipBean>> {
        public final /* synthetic */ int d;

        public a(int i) {
            this.d = i;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            FloatControlDialogView.this.D("请求会员信息失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveUseVipBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            boolean z = baseObjectResponse.getData().getVip() == 1;
            boolean z2 = baseObjectResponse.getData().getVipType2() == 1;
            boolean z3 = baseObjectResponse.getData().getVipType2() == 3;
            boolean z4 = baseObjectResponse.getData().getVipType2() == 5;
            boolean z5 = baseObjectResponse.getData().getVipType2() == 6;
            boolean z6 = baseObjectResponse.getData().getIsTimeOut() == 0;
            boolean z7 = baseObjectResponse.getData().getTiYanOut() == 0;
            glide.w_.a.b.b.a = z;
            glide.w_.a.b.b.b = z2;
            glide.w_.a.b.b.c = z4;
            glide.w_.a.b.b.d = z5;
            glide.w_.a.b.b.e = z3;
            glide.w_.a.b.b.f416f = z6;
            glide.w_.a.b.b.g = z7;
            glide.w_.a.b.b.h = baseObjectResponse.getData().getDaoruTimeOutTy();
            glide.w_.a.b.b.i = baseObjectResponse.getData().getDaoruTimeOutPt();
            int i = this.d;
            if (i != 3) {
                if (i == 12) {
                    if (z || z4 || z2 || z3 || z5) {
                        FloatControlDialogView.this.n(i);
                    } else {
                        q.a.a.c.c().l(new glide.r_.a.d.j("滚动字幕需要直播端账号开通SVIP才可以操作！"));
                    }
                }
            } else if (z || z4 || z6) {
                FloatControlDialogView.this.n(i);
            } else {
                q.a.a.c.c().l(new glide.r_.a.d.j("音乐音效功能限时体验已到期！需在直播端账号开通SVIP才可以使用！"));
            }
            glide.w_.a.m.a.b("aaat", "遥控端请求，是否超级会员：" + z + "，是否特供会员：" + z4 + "，是否特惠会员：" + z2 + "，是否特邀会员：" + z3 + "，是否在体验期：" + z6);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 extends BaseQuickAdapter<BgBean.ProductBean, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ BgBean.ProductBean a;

            public a(BgBean.ProductBean productBean) {
                this.a = productBean;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                glide.r_.a.p.e0.a(view.getContext(), 90);
                this.a.setTemporarySelected(true);
                FloatControlDialogView.this.A('m' + glide.w_.a.m.f.a(this.a));
                q.a.a.c.c().l(this.a);
            }
        }

        public a0(List<BgBean.ProductBean> list) {
            super(R.layout.item_float_foreground_search, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, BgBean.ProductBean productBean) {
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(productBean.getForegroundThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((ImageView) baseViewHolder.getView(R.id.iv_img));
            baseViewHolder.setText(R.id.tv_bottom_name, productBean.getName());
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(productBean));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {
        public b() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            glide.r_.a.p.e0.a(FloatControlDialogView.this.a, 90);
            PendantClassifyEntity pendantClassifyEntity = (PendantClassifyEntity) FloatControlDialogView.this.E.get(i);
            if (pendantClassifyEntity.isSel()) {
                return;
            }
            ((PendantClassifyEntity) FloatControlDialogView.this.E.get(FloatControlDialogView.this.F)).setSel(false);
            pendantClassifyEntity.setSel(true);
            FloatControlDialogView.this.F = i;
            FloatControlDialogView floatControlDialogView = FloatControlDialogView.this;
            floatControlDialogView.x(floatControlDialogView.F);
            FloatControlDialogView.this.K.notifyDataSetChanged();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b0 extends BaseQuickAdapter<BgBean.ProductBean, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ BgBean.ProductBean a;

            public a(BgBean.ProductBean productBean) {
                this.a = productBean;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                glide.r_.a.p.e0.a(view.getContext(), 90);
                this.a.setTemporarySelected(true);
                FloatControlDialogView.this.A('m' + glide.w_.a.m.f.a(this.a));
                q.a.a.c.c().l(this.a);
            }
        }

        public b0(List<BgBean.ProductBean> list) {
            super(R.layout.item_float_foreground_search, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, BgBean.ProductBean productBean) {
            baseViewHolder.getView(R.id.tv_theme_name).setVisibility(0);
            baseViewHolder.getView(R.id.tv_bg_name).setVisibility(0);
            baseViewHolder.setText(R.id.tv_theme_name, "场景组:" + productBean.getThemeName());
            baseViewHolder.setText(R.id.tv_bg_name, "背景:" + productBean.getBgName());
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(productBean.getForegroundThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((ImageView) baseViewHolder.getView(R.id.iv_img));
            baseViewHolder.setText(R.id.tv_bottom_name, productBean.getName());
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(productBean));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<Long>> {
        public c(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c0 extends BaseQuickAdapter<PendantCustomEntity, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ PendantCustomEntity a;

            public a(PendantCustomEntity pendantCustomEntity) {
                this.a = pendantCustomEntity;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (this.a.isSel()) {
                    return;
                }
                glide.r_.a.p.e0.a(FloatControlDialogView.this.a, 90);
                this.a.setTier(FloatControlDialogView.this.I);
                glide.r_.a.p.n.W().A0(this.a);
                FloatControlDialogView.this.tvBtnClassifyClose.performClick();
            }
        }

        public c0(List<PendantCustomEntity> list) {
            super(R.layout.item_float_classify_pendant, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, PendantCustomEntity pendantCustomEntity) {
            baseViewHolder.setText(R.id.tv_bottom_name, pendantCustomEntity.getPendantName());
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(pendantCustomEntity.getThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((NiceImageView) baseViewHolder.getView(R.id.iv_img));
            if (pendantCustomEntity.isSel()) {
                baseViewHolder.getView(2131362730).setVisibility(0);
            } else {
                baseViewHolder.getView(2131362730).setVisibility(8);
            }
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(pendantCustomEntity));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<PendantCustomEntity>> {
        public d(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d0 extends BaseQuickAdapter<PendantCustomEntity, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ PendantCustomEntity a;

            public a(PendantCustomEntity pendantCustomEntity) {
                this.a = pendantCustomEntity;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                glide.r_.a.p.e0.a(FloatControlDialogView.this.a, 90);
                if (FloatControlDialogView.this.v == 3) {
                    FloatControlDialogView.this.D("挂件最多使用3个");
                    return;
                }
                FloatControlDialogView.this.A(5 + glide.w_.a.m.f.a(this.a));
            }
        }

        public d0(List<PendantCustomEntity> list) {
            super(R.layout.item_float_search, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, PendantCustomEntity pendantCustomEntity) {
            baseViewHolder.getView(R.id.tv_top_name).setVisibility(8);
            baseViewHolder.setText(R.id.tv_bottom_name, pendantCustomEntity.getPendantName());
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(pendantCustomEntity.getThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((NiceImageView) baseViewHolder.getView(R.id.iv_img));
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(pendantCustomEntity));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<List<PendantCustomEntity>> {
        public e(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e0 extends BaseQuickAdapter<PendantCustomEntity, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ PendantCustomEntity a;

            public a(PendantCustomEntity pendantCustomEntity) {
                this.a = pendantCustomEntity;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                glide.r_.a.p.e0.a(FloatControlDialogView.this.a, 90);
                if (!this.a.isSel() && FloatControlDialogView.this.w.size() >= 3) {
                    FloatControlDialogView.this.D("挂件最多使用3个");
                    return;
                }
                FloatControlDialogView.this.A(5 + glide.w_.a.m.f.a(this.a));
            }
        }

        public e0(List<PendantCustomEntity> list) {
            super(R.layout.item_float_search, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, PendantCustomEntity pendantCustomEntity) {
            baseViewHolder.getView(R.id.tv_top_name).setVisibility(8);
            baseViewHolder.setText(R.id.tv_bottom_name, pendantCustomEntity.getPendantName());
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(pendantCustomEntity.getThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((NiceImageView) baseViewHolder.getView(R.id.iv_img));
            if (pendantCustomEntity.isSel()) {
                baseViewHolder.getView(2131362730).setVisibility(0);
            } else {
                baseViewHolder.getView(2131362730).setVisibility(8);
            }
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(pendantCustomEntity));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<TemplateEntity>> {
        public f(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f0 extends BaseQuickAdapter<TemplateEntity, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ TemplateEntity a;

            public a(TemplateEntity templateEntity) {
                this.a = templateEntity;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                glide.r_.a.p.e0.a(FloatControlDialogView.this.a, 90);
                TemplateEntity templateEntity = new TemplateEntity();
                templateEntity.setId(this.a.getId());
                templateEntity.setTemplateName(this.a.getTemplateName());
                FloatControlDialogView.this.A('h' + glide.w_.a.m.f.a(templateEntity));
            }
        }

        public f0(List<TemplateEntity> list) {
            super(R.layout.item_float_search, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
            baseViewHolder.getView(R.id.tv_top_name).setVisibility(8);
            baseViewHolder.setText(R.id.tv_bottom_name, templateEntity.getTemplateName());
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(templateEntity.getTemplateThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((NiceImageView) baseViewHolder.getView(R.id.iv_img));
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(templateEntity));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<BgBean>> {
        public g(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g0 extends BaseQuickAdapter<TemplateEntity, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ TemplateEntity a;

            public a(TemplateEntity templateEntity) {
                this.a = templateEntity;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                glide.r_.a.p.e0.a(FloatControlDialogView.this.a, 90);
                TemplateEntity templateEntity = new TemplateEntity();
                templateEntity.setId(this.a.getId());
                templateEntity.setTemplateName(this.a.getTemplateName());
                FloatControlDialogView.this.A('h' + glide.w_.a.m.f.a(templateEntity));
            }
        }

        public g0(List<TemplateEntity> list) {
            super(R.layout.item_float_search, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
            baseViewHolder.getView(R.id.tv_top_name).setVisibility(8);
            baseViewHolder.setText(R.id.tv_bottom_name, templateEntity.getTemplateName());
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(templateEntity.getTemplateThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((NiceImageView) baseViewHolder.getView(R.id.iv_img));
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(templateEntity));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TypeToken<List<BgBean>> {
        public h(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TypeToken<List<TemplateEntity>> {
        public i(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TypeToken<List<BgBean>> {
        public j(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements FloatMarqueeView.d {
        public k() {
        }

        @Override // com.luxin.yichuang.view.FloatMarqueeView.d
        public void a() {
            FloatControlDialogView.this.p();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends TypeToken<List<SoundEffectEntity>> {
        public l(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends TypeToken<List<BgBean.ProductBean>> {
        public m(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends TypeToken<List<PendantClassifyEntity>> {
        public n(FloatControlDialogView floatControlDialogView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends TimerTask {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TextView textView = FloatControlDialogView.this.tvToast;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            }
        }

        public o() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            TextView textView = FloatControlDialogView.this.tvToast;
            if (textView != null) {
                textView.post(new a());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements FloatVoiceView.e {
        public p() {
        }

        @Override // com.luxin.yichuang.view.controller.FloatVoiceView.e
        public void onClose() {
            FloatControlDialogView.this.p();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements ControllerYunJinView.c {
        public q() {
        }

        @Override // com.luxin.yichuang.view.controller.ControllerYunJinView.c
        public void a(String str) {
            FloatControlDialogView.this.D(str);
        }

        @Override // com.luxin.yichuang.view.controller.ControllerYunJinView.c
        public void onClose() {
            FloatControlDialogView.this.p();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements ControllerRxTsView.c {
        public r() {
        }

        @Override // com.luxin.yichuang.view.controller.ControllerRxTsView.c
        public void onClose() {
            FloatControlDialogView.this.p();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s implements TextWatcher {
        public s() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            FloatControlDialogView.this.F();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements TextWatcher {
        public t() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            FloatControlDialogView.this.k();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u implements TextWatcher {
        public u() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            FloatControlDialogView.this.y();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v implements TextWatcher {
        public v() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            FloatControlDialogView.this.o();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w implements glide.i_.a.a.a.g.b {
        public w() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131365057) {
                return;
            }
            FloatControlDialogView.this.tvBtnSoundEffectClose.performClick();
            FloatControlDialogView.this.A("w" + ((SoundEffectEntity) FloatControlDialogView.this.x.get(i)).getId());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x extends BaseQuickAdapter<BgBean, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ BgBean a;

            public a(BgBean bgBean) {
                this.a = bgBean;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                glide.r_.a.p.e0.a(FloatControlDialogView.this.a, 90);
                FloatControlDialogView.this.A('i' + glide.w_.a.m.f.a(this.a));
            }
        }

        public x(List<BgBean> list) {
            super(R.layout.item_float_search, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
            baseViewHolder.getView(R.id.tv_top_name).setVisibility(0);
            baseViewHolder.setText(R.id.tv_top_name, bgBean.getThemeName());
            baseViewHolder.setText(R.id.tv_bottom_name, bgBean.getBgName());
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(bgBean.getBgThumbnailUrl()).A0((NiceImageView) baseViewHolder.getView(R.id.iv_img));
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(bgBean));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y extends BaseQuickAdapter<BgBean, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ BgBean a;

            public a(BgBean bgBean) {
                this.a = bgBean;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                glide.r_.a.p.e0.a(FloatControlDialogView.this.a, 90);
                FloatControlDialogView.this.A('i' + glide.w_.a.m.f.a(this.a));
            }
        }

        public y(List<BgBean> list) {
            super(R.layout.item_float_search, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
            baseViewHolder.getView(R.id.tv_top_name).setVisibility(0);
            baseViewHolder.setText(R.id.tv_top_name, bgBean.getThemeName());
            baseViewHolder.setText(R.id.tv_bottom_name, bgBean.getBgName());
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(bgBean.getBgThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((NiceImageView) baseViewHolder.getView(R.id.iv_img));
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(bgBean));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z extends BaseQuickAdapter<BgBean.ProductBean, BaseViewHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ BgBean.ProductBean a;

            public a(BgBean.ProductBean productBean) {
                this.a = productBean;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                glide.r_.a.p.e0.a(view.getContext(), 90);
                FloatControlDialogView.this.A('m' + glide.w_.a.m.f.a(this.a));
                q.a.a.c.c().l(this.a);
            }
        }

        public z(List<BgBean.ProductBean> list) {
            super(R.layout.item_float_foreground_search, list);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(BaseViewHolder baseViewHolder, BgBean.ProductBean productBean) {
            glide.g_.a.b.u(FloatControlDialogView.this.a).t(productBean.getForegroundThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((ImageView) baseViewHolder.getView(R.id.iv_img));
            baseViewHolder.setText(R.id.tv_bottom_name, productBean.getName());
            baseViewHolder.getView(R.id.ll_item_container).setOnClickListener(new a(productBean));
        }
    }

    public FloatControlDialogView(@NonNull Context context) {
        super(context);
        this.h = 0;
        this.u = 1;
        this.v = 0;
        this.w = new ArrayList();
        this.F = 0;
        this.a = context;
        u();
    }

    public void A(String str) {
        ControllerService s2 = MyApp.q().s();
        if (s2 != null) {
            s2.F(str);
        }
    }

    public void B(List<FloatPendantChangeDialogLayersBean> list, PendantCustomEntity pendantCustomEntity, int i2) {
        if (pendantCustomEntity != null) {
            E(8);
            this.controllerGjTzView.j(list, pendantCustomEntity, i2);
        } else {
            E(16);
            this.controllerDjwTzView.l(list, null, i2);
        }
    }

    public void C(List<BgBean.ProductBean> list) {
        this.D.clear();
        this.D.addAll(list);
        this.C.notifyDataSetChanged();
        E(7);
    }

    public void D(String str) {
        Timer timer = this.L;
        if (timer != null) {
            timer.cancel();
            this.L = null;
        }
        this.tvToast.setText(str);
        this.tvToast.setVisibility(0);
        Timer timer2 = new Timer();
        this.L = timer2;
        timer2.schedule(new o(), 2800L);
    }

    public void E(int i2) {
        RelativeLayout relativeLayout = this.M;
        if (relativeLayout != null) {
            setDialogHeight(relativeLayout.getHeight());
        }
        if (i2 != 3 && i2 != 12) {
            n(i2);
            return;
        }
        int i3 = 0;
        try {
            i3 = Integer.parseInt(glide.w_.a.b.b.e());
        } catch (Exception unused) {
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).B2(i3), new a(i2));
    }

    public void F() {
        this.n.clear();
        if (TextUtils.isEmpty(this.etThemeSearch.getText())) {
            this.n.addAll(this.q);
        } else {
            String obj = this.etThemeSearch.getText().toString();
            for (TemplateEntity templateEntity : this.q) {
                if (templateEntity.getTemplateName().contains(obj)) {
                    this.n.add(templateEntity);
                }
            }
        }
        this.e.notifyDataSetChanged();
    }

    public void G(PendantCustomEntity pendantCustomEntity) {
        this.controllerGjTzView.k(pendantCustomEntity);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void LiveCmdEvent(glide.r_.a.d.w wVar) {
        this.floatVoiceView.setLiveCmdEvent(wVar);
        this.controllerYunJinView.setLiveCmdEvent(wVar);
        this.controllerRxTsView.setLiveCmdEvent(wVar);
        String c2 = wVar.c();
        if (wVar.d() != 0) {
            int d2 = wVar.d();
            if (d2 != 1) {
                if (d2 != 2) {
                    if (d2 != 4) {
                        if (d2 != 5) {
                            if (d2 != 6) {
                                if (d2 == 7) {
                                    List<SoundEffectEntity> list = (List) glide.w_.a.m.f.c().fromJson(c2, new l(this).getType());
                                    this.x.clear();
                                    for (SoundEffectEntity soundEffectEntity : list) {
                                        if (soundEffectEntity.getSoundEffectType() == 0) {
                                            this.x.add(soundEffectEntity);
                                        }
                                    }
                                    this.J.notifyDataSetChanged();
                                } else if (d2 != 9) {
                                    if (d2 == 12 && !TextUtils.isEmpty(c2)) {
                                        List list2 = (List) glide.w_.a.m.f.c().fromJson(c2, new n(this).getType());
                                        if (list2 == null) {
                                            list2 = new ArrayList();
                                        }
                                        PendantClassifyEntity pendantClassifyEntity = new PendantClassifyEntity();
                                        pendantClassifyEntity.setPendantClassifyName("全部挂件");
                                        list2.add(0, pendantClassifyEntity);
                                        this.E.clear();
                                        this.E.addAll(list2);
                                        this.E.get(this.F).setSel(true);
                                        this.K.notifyDataSetChanged();
                                        x(this.F);
                                    }
                                } else if (!TextUtils.isEmpty(c2)) {
                                    List list3 = (List) glide.w_.a.m.f.c().fromJson(c2, new m(this).getType());
                                    this.z.clear();
                                    this.z.addAll(list3);
                                    this.A.notifyDataSetChanged();
                                }
                            } else if (!TextUtils.isEmpty(c2)) {
                                List list4 = (List) glide.w_.a.m.f.c().fromJson(c2, new j(this).getType());
                                this.l.clear();
                                this.l.addAll(list4);
                                this.b.notifyDataSetChanged();
                                this.i.notifyDataSetChanged();
                            }
                        } else if (!TextUtils.isEmpty(c2)) {
                            List list5 = (List) glide.w_.a.m.f.c().fromJson(c2, new i(this).getType());
                            this.k.clear();
                            this.k.addAll(list5);
                            this.c.notifyDataSetChanged();
                            this.j.notifyDataSetChanged();
                        }
                    } else if (!TextUtils.isEmpty(c2)) {
                        List<TemplateEntity> list6 = (List) glide.w_.a.m.f.c().fromJson(c2, new f(this).getType());
                        this.q.clear();
                        this.q.addAll(list6);
                        F();
                        this.r.clear();
                        Iterator it = list6.iterator();
                        while (it.hasNext()) {
                            this.r.addAll((List) glide.w_.a.m.f.c().fromJson(((TemplateEntity) it.next()).getBgBeanJson(), new g(this).getType()));
                        }
                        k();
                        this.t.clear();
                        for (TemplateEntity templateEntity : list6) {
                            for (BgBean bgBean : (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new h(this).getType())) {
                                List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
                                if (productBeanList != null && productBeanList.size() > 0) {
                                    this.t.addAll(productBeanList);
                                    for (BgBean.ProductBean productBean : productBeanList) {
                                        productBean.setBgName(bgBean.getBgName());
                                        productBean.setThemeName(templateEntity.getTemplateName());
                                    }
                                }
                            }
                        }
                        o();
                        this.C.notifyDataSetChanged();
                    }
                } else if (!TextUtils.isEmpty(c2)) {
                    this.m.clear();
                    this.m.addAll((Collection) glide.w_.a.m.f.c().fromJson(c2, new e(this).getType()));
                    this.d.notifyDataSetChanged();
                }
            } else if (!TextUtils.isEmpty(c2)) {
                this.s.clear();
                this.s.addAll((Collection) glide.w_.a.m.f.c().fromJson(c2, new d(this).getType()));
                if (this.s.size() > 0) {
                    this.s.remove(0);
                }
                this.v = 0;
                this.w.clear();
                for (PendantCustomEntity pendantCustomEntity : this.s) {
                    if (pendantCustomEntity.isSel()) {
                        this.w.add(pendantCustomEntity);
                    }
                }
                y();
                x(this.F);
            }
        }
        int a2 = wVar.a();
        if (a2 == 222) {
            this.ivForegroundSoundSwitch.setImageResource(R.drawable.ic_float_dialog_bg_sound_open);
            if (wVar.b() != null) {
                this.tvForegroundSoundPercent.setText("(" + wVar.b() + "%)");
                return;
            }
            return;
        }
        if (a2 == 226) {
            this.tvBgSoundPercent.setText("(" + wVar.b() + "%)");
            return;
        }
        if (a2 == 302) {
            this.ivBgSoundSwitch.setImageResource(R.drawable.ic_float_dialog_bg_sound_open);
            return;
        }
        if (a2 == 303) {
            this.ivBgSoundSwitch.setImageResource(R.drawable.ic_float_dialog_bg_sound_close);
        } else if (a2 != 323) {
            if (a2 != 324) {
                return;
            }
            this.ivForegroundSoundSwitch.setImageResource(R.drawable.ic_float_dialog_bg_sound_close);
        } else {
            this.ivForegroundSoundSwitch.setImageResource(R.drawable.ic_float_dialog_bg_sound_open);
        }
    }

    public int getDialogType() {
        return this.h;
    }

    public void k() {
        this.o.clear();
        if (TextUtils.isEmpty(this.etBgSearch.getText())) {
            this.o.addAll(this.r);
        } else {
            String obj = this.etBgSearch.getText().toString();
            for (BgBean bgBean : this.r) {
                if (!TextUtils.isEmpty(bgBean.getBgName()) && bgBean.getBgName().contains(obj)) {
                    this.o.add(bgBean);
                }
            }
        }
        this.f170f.notifyDataSetChanged();
    }

    public void l(int i2) {
        this.tvSearchTheme.setTextColor(getResources().getColor(R.color.ccffffff));
        this.tvSearchTheme.setBackgroundResource(0);
        this.tvSearchTheme.setTypeface(Typeface.defaultFromStyle(0));
        this.tvSearchBg.setTextColor(getResources().getColor(R.color.ccffffff));
        this.tvSearchBg.setBackgroundResource(0);
        this.tvSearchBg.setTypeface(Typeface.defaultFromStyle(0));
        this.tvSearchPendant.setTextColor(getResources().getColor(R.color.ccffffff));
        this.tvSearchPendant.setBackgroundResource(0);
        this.tvSearchPendant.setTypeface(Typeface.defaultFromStyle(0));
        this.rvThemeSearch.setVisibility(8);
        this.rvThemeRecentlyUsed.setVisibility(8);
        this.rvBgSearch.setVisibility(8);
        this.rvBgRecentlyUsed.setVisibility(8);
        this.rvPendantSearch.setVisibility(8);
        this.rvPendantRecentlyUsed.setVisibility(8);
        this.llThemeSearchEtContainer.setVisibility(8);
        this.llBgSearchEtContainer.setVisibility(8);
        this.llPendantSearchEtContainer.setVisibility(8);
        if (i2 == 0) {
            this.tvSearchTheme.setTextColor(getResources().getColor(2131099969));
            this.tvSearchTheme.setBackgroundResource(R.drawable.shape_1ff_c13);
            this.tvSearchTheme.setTypeface(Typeface.defaultFromStyle(1));
            this.rvThemeSearch.setVisibility(0);
            this.rvThemeRecentlyUsed.setVisibility(0);
            this.llThemeSearchEtContainer.setVisibility(0);
            this.etThemeSearch.requestFocus();
            return;
        }
        if (i2 == 1) {
            this.tvSearchBg.setTextColor(getResources().getColor(2131099969));
            this.tvSearchBg.setBackgroundResource(R.drawable.shape_1ff_c13);
            this.tvSearchBg.setTypeface(Typeface.defaultFromStyle(1));
            this.rvBgRecentlyUsed.setVisibility(0);
            this.rvBgSearch.setVisibility(0);
            this.llBgSearchEtContainer.setVisibility(0);
            this.etBgSearch.requestFocus();
            return;
        }
        if (i2 != 2) {
            return;
        }
        this.tvSearchPendant.setTextColor(getResources().getColor(2131099969));
        this.tvSearchPendant.setBackgroundResource(R.drawable.shape_1ff_c13);
        this.tvSearchPendant.setTypeface(Typeface.defaultFromStyle(1));
        this.rvPendantRecentlyUsed.setVisibility(0);
        this.rvPendantSearch.setVisibility(0);
        this.llPendantSearchEtContainer.setVisibility(0);
        this.etPendantSearch.requestFocus();
    }

    public void m() {
        setVisibility(8);
        glide.r_.a.p.n.W().S0(false);
        this.vDialogBg.setVisibility(8);
    }

    public final void n(int i2) {
        glide.r_.a.p.n.W().S0(true);
        this.vDialogBg.setVisibility(0);
        setVisibility(0);
        this.h = i2;
        this.llTrackDialog.setVisibility(8);
        this.rlBgChangeDialog.setVisibility(8);
        this.llSearchDialog.setVisibility(8);
        this.llSoundEffectDialog.setVisibility(8);
        this.rlBgChangeTipsDialog.setVisibility(8);
        this.llForegroundSearchDialog.setVisibility(8);
        this.llChangeForegroundDialog.setVisibility(8);
        this.controllerGjTzView.setVisibility(8);
        this.controllerDjwTzView.setVisibility(8);
        this.controllerSelCjzCjView.setVisibility(8);
        this.rlForegroundSoundChangeDialog.setVisibility(8);
        this.llPendantClassifyDialog.setVisibility(8);
        this.llPromptDialog.setVisibility(8);
        this.floatMarqueeView.setVisibility(8);
        this.floatVoiceView.setVisibility(8);
        this.controllerYunJinView.setVisibility(8);
        this.controllerRxTsView.setVisibility(8);
        switch (i2) {
            case 0:
                this.llSearchDialog.setVisibility(0);
                return;
            case 1:
                this.llTrackDialog.setVisibility(0);
                return;
            case 2:
                this.rlBgChangeDialog.setVisibility(0);
                return;
            case 3:
                this.llSoundEffectDialog.setVisibility(0);
                return;
            case 4:
                this.rlBgChangeTipsDialog.setVisibility(0);
                return;
            case 5:
            default:
                return;
            case 6:
                this.llForegroundSearchDialog.setVisibility(0);
                return;
            case 7:
                this.llChangeForegroundDialog.setVisibility(0);
                return;
            case 8:
                this.controllerGjTzView.setVisibility(0);
                return;
            case 9:
                this.rlForegroundSoundChangeDialog.setVisibility(0);
                return;
            case 10:
                this.llPendantClassifyDialog.setVisibility(0);
                return;
            case 11:
                this.llPromptDialog.setVisibility(0);
                return;
            case 12:
                this.floatMarqueeView.setVisibility(0);
                return;
            case 13:
                this.floatVoiceView.setVisibility(0);
                this.floatVoiceView.setIsIos(glide.r_.a.p.n.W().n0());
                return;
            case 14:
                this.controllerYunJinView.setVisibility(0);
                return;
            case 15:
                this.controllerRxTsView.setVisibility(0);
                return;
            case 16:
                this.controllerDjwTzView.setVisibility(0);
                return;
            case 17:
                this.controllerSelCjzCjView.setVisibility(0);
                return;
        }
    }

    public void o() {
        this.y.clear();
        if (TextUtils.isEmpty(this.etForegroundSearch.getText())) {
            this.y.addAll(this.t);
        } else {
            String obj = this.etForegroundSearch.getText().toString();
            for (BgBean.ProductBean productBean : this.t) {
                if (productBean.getName().contains(obj)) {
                    this.y.add(productBean);
                }
            }
        }
        this.B.notifyDataSetChanged();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    @OnClick({R.id.tv_btn_prompt_close, R.id.tv_btn_prompt_text_size_bigger, R.id.tv_btn_prompt_text_size_nomal, R.id.ll_btn_bg_sound_switch, R.id.tv_btn_classify_close, R.id.ll_btn_sound_effect_stop, R.id.ll_btn_foreground_sound_switch, R.id.iv_foreground_sound_add, R.id.iv_foreground_sound_sub, R.id.tv_btn_foreground_sound_change_close, R.id.tv_btn_change_foreground_close, R.id.tv_btn_foreground_close, R.id.v_dialog_bg, R.id.iv_bg_sound_switch, R.id.iv_bg_sound_add, R.id.iv_bg_sound_sub, R.id.tv_btn_bg_sound_change_tips_close, R.id.tv_btn_bg_sound_change_close, R.id.tv_btn_track_close, R.id.ll_search_tab_theme, R.id.ll_search_tab_bg, R.id.ll_search_tab_pendant, R.id.tv_btn_search_close, R.id.tv_btn_sound_effect_close})
    public void onClick(View view) {
        if (view.getId() != 2131365743) {
            glide.r_.a.p.e0.a(this.a, 90);
        }
        switch (view.getId()) {
            case R.id.iv_bg_sound_add /* 2131362376 */:
                z(220);
                return;
            case R.id.iv_bg_sound_sub /* 2131362377 */:
                z(221);
                return;
            case R.id.iv_bg_sound_switch /* 2131362378 */:
            case R.id.ll_btn_bg_sound_switch /* 2131362995 */:
                z(110);
                return;
            case R.id.iv_foreground_sound_add /* 2131362493 */:
                z(223);
                return;
            case R.id.iv_foreground_sound_sub /* 2131362494 */:
                z(224);
                return;
            case R.id.ll_btn_foreground_sound_switch /* 2131363001 */:
                z(225);
                return;
            case R.id.ll_btn_sound_effect_stop /* 2131363052 */:
                z(232);
                return;
            case R.id.ll_search_tab_bg /* 2131363408 */:
                this.u = 1;
                l(1);
                return;
            case R.id.ll_search_tab_pendant /* 2131363409 */:
                this.u = 2;
                l(2);
                return;
            case R.id.ll_search_tab_theme /* 2131363410 */:
                this.u = 0;
                l(0);
                return;
            case R.id.tv_btn_bg_sound_change_close /* 2131364420 */:
            case R.id.tv_btn_bg_sound_change_tips_close /* 2131364421 */:
            case R.id.tv_btn_change_foreground_close /* 2131364430 */:
            case R.id.tv_btn_classify_close /* 2131364436 */:
            case R.id.tv_btn_foreground_sound_change_close /* 2131364457 */:
            case R.id.tv_btn_prompt_close /* 2131364509 */:
            case R.id.tv_btn_sound_effect_close /* 2131364540 */:
            case R.id.tv_btn_track_close /* 2131364546 */:
                break;
            case R.id.tv_btn_foreground_close /* 2131364453 */:
            case R.id.tv_btn_search_close /* 2131364533 */:
                this.etPendantSearch.setText("");
                this.etBgSearch.setText("");
                this.etThemeSearch.setText("");
                this.etForegroundSearch.setText("");
                q();
                break;
            case R.id.tv_btn_prompt_text_size_bigger /* 2131364510 */:
                setPromptTextSize(1);
                return;
            case R.id.tv_btn_prompt_text_size_nomal /* 2131364511 */:
                setPromptTextSize(0);
                return;
            default:
                return;
        }
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q.a.a.c.c().r(this);
    }

    public void p() {
        setVisibility(8);
        glide.r_.a.p.n.W().S0(false);
        this.vDialogBg.setVisibility(8);
    }

    public void q() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.a.getSystemService("input_method");
        inputMethodManager.hideSoftInputFromWindow(this.etThemeSearch.getWindowToken(), 0);
        inputMethodManager.hideSoftInputFromWindow(this.etBgSearch.getWindowToken(), 0);
        inputMethodManager.hideSoftInputFromWindow(this.etPendantSearch.getWindowToken(), 0);
    }

    public final void r() {
        this.etThemeSearch.addTextChangedListener(new s());
        this.etBgSearch.addTextChangedListener(new t());
        this.etPendantSearch.addTextChangedListener(new u());
        this.etForegroundSearch.addTextChangedListener(new v());
    }

    public void s() {
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.k = new ArrayList();
        this.c = new f0(this.k);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.a);
        linearLayoutManager.setOrientation(0);
        this.rvThemeRecentlyUsed.setLayoutManager(linearLayoutManager);
        this.rvThemeRecentlyUsed.setAdapter(this.c);
        this.l = new ArrayList();
        this.b = new x(this.l);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.a);
        linearLayoutManager2.setOrientation(0);
        this.rvBgRecentlyUsed.setLayoutManager(linearLayoutManager2);
        this.rvBgRecentlyUsed.setAdapter(this.b);
        this.m = new ArrayList();
        this.d = new d0(this.m);
        LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(this.a);
        linearLayoutManager3.setOrientation(0);
        this.rvPendantRecentlyUsed.setLayoutManager(linearLayoutManager3);
        this.rvPendantRecentlyUsed.setAdapter(this.d);
        this.n = new ArrayList();
        this.e = new g0(this.n);
        View inflate = View.inflate(this.a, R.layout.float_dialog_empty_view, null);
        ((TextView) inflate.findViewById(2131364696)).setText("暂无场景组...");
        this.e.setEmptyView(inflate);
        this.rvThemeSearch.setLayoutManager(new GridLayoutManager(this.a, 3));
        this.rvThemeSearch.setAdapter(this.e);
        this.o = new ArrayList();
        this.f170f = new y(this.o);
        View inflate2 = View.inflate(this.a, R.layout.float_dialog_empty_view, null);
        ((TextView) inflate2.findViewById(2131364696)).setText("暂无场景...");
        this.f170f.setEmptyView(inflate2);
        this.rvBgSearch.setLayoutManager(new GridLayoutManager(this.a, 3));
        this.rvBgSearch.setAdapter(this.f170f);
        this.p = new ArrayList();
        this.g = new e0(this.p);
        View inflate3 = View.inflate(this.a, R.layout.float_dialog_empty_view, null);
        ((TextView) inflate3.findViewById(2131364696)).setText("暂无挂件...");
        this.g.setEmptyView(inflate3);
        this.rvPendantSearch.setLayoutManager(new GridLayoutManager(this.a, 3));
        this.rvPendantSearch.setAdapter(this.g);
        this.j = new f0(this.k);
        LinearLayoutManager linearLayoutManager4 = new LinearLayoutManager(this.a);
        linearLayoutManager4.setOrientation(0);
        this.rvThemeRecentlyUsedTrack.setLayoutManager(linearLayoutManager4);
        this.rvThemeRecentlyUsedTrack.setAdapter(this.j);
        this.i = new x(this.l);
        LinearLayoutManager linearLayoutManager5 = new LinearLayoutManager(this.a);
        linearLayoutManager5.setOrientation(0);
        this.rvBgRecentlyUsedTrack.setLayoutManager(linearLayoutManager5);
        this.rvBgRecentlyUsedTrack.setAdapter(this.i);
        this.z = new ArrayList();
        LinearLayoutManager linearLayoutManager6 = new LinearLayoutManager(this.a, 0, false);
        this.A = new a0(this.z);
        this.rvForegroundRecentlyUsed.setLayoutManager(linearLayoutManager6);
        this.rvForegroundRecentlyUsed.setAdapter(this.A);
        this.y = new ArrayList();
        this.B = new b0(this.y);
        View inflate4 = View.inflate(this.a, R.layout.float_dialog_empty_view, null);
        ((TextView) inflate4.findViewById(2131364696)).setText("暂未使用...");
        this.B.setEmptyView(inflate4);
        this.rvForegroundSearch.setLayoutManager(new GridLayoutManager(this.a, 3));
        this.rvForegroundSearch.setAdapter(this.B);
        this.D = new ArrayList();
        this.rvChangeForeground.setLayoutManager(new GridLayoutManager(this.a, 3));
        z zVar = new z(this.D);
        this.C = zVar;
        this.rvChangeForeground.setAdapter(zVar);
        this.E = new ArrayList();
        this.rvClassifyTitle.setLayoutManager(new LinearLayoutManager(this.a));
        PendantBatchClassifyTabAdapter pendantBatchClassifyTabAdapter = new PendantBatchClassifyTabAdapter(this.E);
        this.K = pendantBatchClassifyTabAdapter;
        this.rvClassifyTitle.setAdapter(pendantBatchClassifyTabAdapter);
        this.K.addChildClickViewIds(new int[]{R.id.rl_root_view});
        this.K.setOnItemChildClickListener(new b());
        this.G = new ArrayList();
        this.rvClassifyPendant.setLayoutManager(new GridLayoutManager(this.a, 2));
        c0 c0Var = new c0(this.G);
        this.H = c0Var;
        this.rvClassifyPendant.setAdapter(c0Var);
    }

    public void setDialogHeight(int i2) {
        if (i2 <= 0) {
            return;
        }
        this.rlDialogContainer.getLayoutParams().height = i2;
        this.rlDialogContainer.requestLayout();
    }

    public void setDialogLayersPendantChangeData(List<FloatPendantChangeDialogLayersBean> list, PendantCustomEntity pendantCustomEntity) {
        if (pendantCustomEntity != null) {
            this.controllerGjTzView.setDialogLayersPendantChangeData(list, pendantCustomEntity);
        } else {
            this.controllerDjwTzView.setDialogLayersPendantChangeData(list, null);
        }
    }

    public void setDjwKtMode(int i2) {
        this.controllerDjwTzView.setDjwKtMode(i2);
    }

    public void setDjwMode(int i2) {
        this.controllerDjwTzView.setDjwMode(i2);
    }

    public void setPromptContent(BgBean bgBean) {
        this.tvPromptContent.setText(bgBean.getPromptContent());
        setPromptTextSize(bgBean.getPromptTextSizeType());
    }

    public void setPromptTextSize(int i2) {
        if (i2 == 0) {
            this.tvPromptContent.setTextSize(13.0f);
            this.tvPromptContent.setTypeface(Typeface.defaultFromStyle(0));
            this.tvBtnPromptTextSizeNomal.setTextColor(Color.parseColor("#ff7e51ff"));
            this.tvBtnPromptTextSizeBigger.setTextColor(Color.parseColor("#6F6C7D"));
            this.tvBtnPromptTextSizeNomal.setBackgroundResource(R.drawable.shape_prompt_sel);
            this.tvBtnPromptTextSizeBigger.setBackgroundResource(R.drawable.shape_prompt_nomal);
            return;
        }
        this.tvPromptContent.setTextSize(16.0f);
        this.tvPromptContent.setTypeface(Typeface.defaultFromStyle(1));
        this.tvBtnPromptTextSizeNomal.setTextColor(Color.parseColor("#6F6C7D"));
        this.tvBtnPromptTextSizeBigger.setTextColor(Color.parseColor("#ff7e51ff"));
        this.tvBtnPromptTextSizeNomal.setBackgroundResource(R.drawable.shape_prompt_nomal);
        this.tvBtnPromptTextSizeBigger.setBackgroundResource(R.drawable.shape_prompt_sel);
    }

    public void setRl_float_controller_container(RelativeLayout relativeLayout) {
        this.M = relativeLayout;
    }

    public void setShowGjLayer(boolean z2) {
        this.controllerGjTzView.setShowGjLayer(z2);
    }

    public void setTemplateEntity(TemplateEntity templateEntity, boolean z2, int i2) {
        this.controllerSelCjzCjView.setTemplateEntity(templateEntity, z2, i2);
    }

    public void setTzShowRxTopOrBottom(int i2) {
        this.controllerGjTzView.setTzShowRxTopOrBottom(i2);
    }

    public final void t() {
        this.rvSoundEffect.setLayoutManager(new GridLayoutManager(this.a, 3));
        this.x = new ArrayList();
        FloatSoundEffectAdapter floatSoundEffectAdapter = new FloatSoundEffectAdapter(this.x);
        this.J = floatSoundEffectAdapter;
        floatSoundEffectAdapter.addChildClickViewIds(new int[]{2131365057});
        this.J.setOnItemChildClickListener(new w());
        this.rvSoundEffect.setAdapter(this.J);
    }

    public final void u() {
        ButterKnife.bind(LayoutInflater.from(getContext()).inflate(R.layout.float_control_dialog_view, (ViewGroup) this, true));
        E(this.h);
        s();
        t();
        r();
        l(this.u);
        this.floatMarqueeView.setOnClosePmdCallback(new k());
        this.floatVoiceView.setOnCloseCallback(new p());
        this.controllerYunJinView.setOnCloseCallback(new q());
        this.controllerRxTsView.setOnCloseCallback(new r());
    }

    public void v(boolean z2) {
        this.tvTy.setVisibility(0);
        if (z2) {
            this.tvTy.setVisibility(8);
        }
    }

    public void w() {
        this.controllerGjTzView.e();
    }

    public void x(int i2) {
        this.G.clear();
        if (i2 == 0) {
            this.G.addAll(this.s);
        } else {
            List list = (List) glide.w_.a.m.f.c().fromJson(this.E.get(i2).getPendantClassifyListIdsJson(), new c(this).getType());
            if (list != null && list.size() > 0) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= this.s.size()) {
                            break;
                        }
                        if (((Long) list.get(i3)).equals(this.s.get(i4).getId())) {
                            this.G.add(this.s.get(i4));
                            break;
                        }
                        i4++;
                    }
                }
            }
        }
        this.H.notifyDataSetChanged();
    }

    public void y() {
        this.p.clear();
        if (TextUtils.isEmpty(this.etPendantSearch.getText())) {
            this.p.addAll(this.s);
        } else {
            String obj = this.etPendantSearch.getText().toString();
            for (PendantCustomEntity pendantCustomEntity : this.s) {
                if (pendantCustomEntity.getPendantName().contains(obj)) {
                    this.p.add(pendantCustomEntity);
                }
            }
        }
        this.g.notifyDataSetChanged();
    }

    public void z(int i2) {
        ControllerService s2 = MyApp.q().s();
        if (s2 != null) {
            s2.E(i2);
        }
    }
}
