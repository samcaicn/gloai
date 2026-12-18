package com.faceunity.fulivedemo.ui.control;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.example.faceunitytest.R;
import com.faceunity.OnFUControlListener;
import com.faceunity.entity.Filter;
import com.faceunity.fulivedemo.BeautyConfig;
import com.faceunity.fulivedemo.entity.BeautyParameterModel;
import com.faceunity.fulivedemo.entity.FilterEnum;
import com.faceunity.fulivedemo.entity.MzTxBean;
import com.faceunity.fulivedemo.entity.MzTxMode;
import com.faceunity.fulivedemo.event.OpenVipEvent;
import com.faceunity.fulivedemo.event.SelAvtEvent;
import com.faceunity.fulivedemo.ui.CheckGroup;
import com.faceunity.fulivedemo.ui.TouchStateTextView;
import com.faceunity.fulivedemo.ui.adapter.MzTxAdapter;
import com.faceunity.fulivedemo.ui.beautybox.BaseBeautyBox;
import com.faceunity.fulivedemo.ui.beautybox.BeautyBoxGroup;
import com.faceunity.fulivedemo.ui.seekbar.DiscreteSeekBar;
import com.faceunity.fulivedemo.utils.OnMultiClickListener;
import com.google.android.material.tabs.TabLayout;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.i_.a.a.a.g.d;
import glide.t_.a.f;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import glide.w_.a.m.a;
import glide.w_.a.m.b;
import glide.w_.a.m.c;
import glide.w_.a.m.e;
import glide.w_.a.m.i;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class BeautyControlView extends FrameLayout implements TouchStateTextView.OnTouchStateListener {
    private static final String TAG = "BeautyControlView";
    private BeautyConfig beautyConfig;
    private String curDownLoadUrl;
    private FrameLayout flMyTop;
    private boolean isShown;
    private ImageView ivJyJiaLian;
    private ImageView ivVipMark;
    private LinearLayout llDj;
    private LinearLayout llMyBottom;
    private LinearLayout llTx;
    private DiscreteSeekBar mBeautySeekBar;
    private CheckGroup mBottomCheckGroup;
    private Context mContext;
    private TextView mCourse;
    private int mFilterPositionSelect;
    private FilterRecyclerAdapter mFilterRecyclerAdapter;
    private RecyclerView mFilterRecyclerView;
    private List<Filter> mFilters;
    private LinearLayout mFlFaceShapeItems;
    private LinearLayout mFlFaceSkinItems;
    private LinearLayout mLLRecoverFaceShape;
    private LinearLayout mLLRecoverFaceSkin;
    private OnFUControlListener mOnFUControlListener;
    private BeautyBoxGroup mShapeBeautyBoxGroup;
    private BeautyBoxGroup mSkinBeautyBoxGroup;
    private TouchStateTextView mTvCompare;
    private OnIsOpenMy onIsOpenMy;
    public onUseCourseListener onUseCourseListener;
    private RecyclerView rvJeiMao;
    private RecyclerView rvKouHong;
    private RecyclerView rvMeiMao;
    private RecyclerView rvSaiHong;
    private RecyclerView rvTx;
    private RecyclerView rvYanXian;
    private RecyclerView rvYanYing;
    private int selMzPosition;
    private Switch switchBeauty;
    private Switch switchBeautyTx;
    private TabLayout tabLayoutDj;
    private TabLayout tabLayoutTx;
    private String[] titlesDj;
    private String[] titlesTx;
    private TextView tvMyOrTx;
    private TextView tvSeekBarNum;
    private MzTxAdapter txAdapter;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class FilterRecyclerAdapter extends RecyclerView.Adapter<HomeRecyclerHolder> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public class HomeRecyclerHolder extends RecyclerView.ViewHolder {
            public ImageView filterImg;
            public TextView filterName;
            public View viewFrame;

            public HomeRecyclerHolder(View view) {
                super(view);
                this.filterImg = (ImageView) view.findViewById(R.id.control_recycler_img);
                this.filterName = (TextView) view.findViewById(R.id.control_recycler_text);
                this.viewFrame = view.findViewById(R.id.view_frame);
            }
        }

        public FilterRecyclerAdapter() {
        }

        public int getItemCount() {
            return BeautyControlView.this.mFilters.size();
        }

        public void setFilter(Filter filter) {
            BeautyControlView beautyControlView = BeautyControlView.this;
            beautyControlView.mFilterPositionSelect = beautyControlView.mFilters.indexOf(filter);
        }

        public void setFilterLevels(float f2) {
            if (BeautyControlView.this.mFilterPositionSelect >= 0) {
                BeautyControlView.this.setFilterLevel(((Filter) BeautyControlView.this.mFilters.get(BeautyControlView.this.mFilterPositionSelect)).getName(), f2);
            }
        }

        public void setFilterProgress() {
            if (BeautyControlView.this.mFilterPositionSelect <= 0) {
                BeautyControlView.this.mBeautySeekBar.setVisibility(4);
                BeautyControlView.this.tvSeekBarNum.setVisibility(4);
            } else {
                BeautyControlView beautyControlView = BeautyControlView.this;
                beautyControlView.seekToSeekBar(beautyControlView.getFilterLevel(((Filter) beautyControlView.mFilters.get(BeautyControlView.this.mFilterPositionSelect)).getName()));
            }
        }

        public void onBindViewHolder(HomeRecyclerHolder homeRecyclerHolder, final int i) {
            final List list = BeautyControlView.this.mFilters;
            homeRecyclerHolder.filterImg.setImageResource(((Filter) list.get(i)).getIconId());
            homeRecyclerHolder.filterName.setText(((Filter) list.get(i)).getNameId());
            if (BeautyControlView.this.mFilterPositionSelect == i) {
                homeRecyclerHolder.viewFrame.setVisibility(0);
                homeRecyclerHolder.filterName.setSelected(true);
            } else {
                homeRecyclerHolder.viewFrame.setVisibility(8);
                homeRecyclerHolder.filterImg.setBackgroundResource(0);
                homeRecyclerHolder.filterName.setSelected(false);
            }
            ((RecyclerView.ViewHolder) homeRecyclerHolder).itemView.setOnClickListener(new OnMultiClickListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.FilterRecyclerAdapter.1
                @Override // com.faceunity.fulivedemo.utils.OnMultiClickListener
                public void onMultiClick(View view) {
                    BeautyControlView.this.mFilterPositionSelect = i;
                    BeautyControlView.this.beautyConfig.setSelFilterPosition(BeautyControlView.this.mFilterPositionSelect);
                    FilterRecyclerAdapter.this.setFilterProgress();
                    FilterRecyclerAdapter.this.notifyDataSetChanged();
                    if (BeautyControlView.this.mOnFUControlListener != null) {
                        BeautyParameterModel.sFilter = (Filter) list.get(BeautyControlView.this.mFilterPositionSelect);
                        BeautyControlView.this.mOnFUControlListener.onFilterNameSelected(BeautyParameterModel.sFilter.getName());
                    }
                }
            });
        }

        public HomeRecyclerHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new HomeRecyclerHolder(LayoutInflater.from(BeautyControlView.this.mContext).inflate(R.layout.layout_beauty_control_recycler, viewGroup, false));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface OnIsOpenMy {
        void isOpenMy(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface onUseCourseListener {
        void onClick();
    }

    public BeautyControlView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkFaceShapeChanged() {
        if (BeautyParameterModel.checkIfFaceShapeChanged()) {
            setRecoverFaceShapeEnable(true);
        } else {
            setRecoverFaceShapeEnable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkFaceSkinChanged() {
        if (BeautyParameterModel.checkIfFaceSkinChanged()) {
            setRecoverFaceSkinEnable(true);
        } else {
            setRecoverFaceSkinEnable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickViewBottomRadio(String str) {
        this.mFlFaceShapeItems.setVisibility(8);
        this.mFlFaceSkinItems.setVisibility(8);
        this.mFilterRecyclerView.setVisibility(8);
        this.mBeautySeekBar.setVisibility(8);
        if (TextUtils.equals(str, "美肤")) {
            this.mFlFaceSkinItems.setVisibility(0);
            this.mFlFaceSkinItems.requestLayout();
        } else if (TextUtils.equals(str, "美型")) {
            this.mFlFaceShapeItems.setVisibility(0);
            this.mFlFaceShapeItems.requestLayout();
        } else if (TextUtils.equals(str, "滤镜")) {
            this.mFilterRecyclerView.setVisibility(0);
            this.mFilterRecyclerAdapter.setFilterProgress();
        }
    }

    private void downLoad(final String str, final String str2, String str3, final int i) {
        this.curDownLoadUrl = str3;
        File file = new File(str);
        c.e(str);
        m.j().s(file);
        m.j().r(str3, new l() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.15
            public void onComplete() {
                if (BeautyControlView.this.rvTx == null) {
                    return;
                }
                e.A(str, str2);
                glide.w_.a.b.c.i().j().m().post(new Runnable() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.15.2
                    @Override // java.lang.Runnable
                    public void run() {
                        BeautyControlView.this.curDownLoadUrl = BuildConfig.FLAVOR;
                        if (!new File(str2).exists()) {
                            BeautyControlView.this.txAdapter.setDownloadPosition(-1);
                            return;
                        }
                        a.b("aaat", "下载成功:savePath" + str2);
                        MzTxBean mzTxBean = (MzTxBean) BeautyControlView.this.txAdapter.getItem(i);
                        mzTxBean.setResourcesAss(str2);
                        BeautyControlView.this.txAdapter.setRingProgress(100);
                        BeautyControlView.this.txAdapter.setDownloadPosition2(-1);
                        BeautyControlView.this.txAdapter.setSelMzTxName(mzTxBean.getName());
                        BeautyControlView.this.beautyConfig.setSelTxName(mzTxBean.getName());
                        glide.w_.b.a.c().m(mzTxBean);
                        q.a.a.c.c().l(new SelAvtEvent(mzTxBean.getName()));
                    }
                });
            }

            public void onError(Throwable th) {
                super.onError(th);
                BeautyControlView.this.curDownLoadUrl = BuildConfig.FLAVOR;
                if (BeautyControlView.this.rvTx == null) {
                    return;
                }
                glide.w_.a.b.c.i().j().m().post(new Runnable() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.15.3
                    @Override // java.lang.Runnable
                    public void run() {
                        BeautyControlView.this.txAdapter.setDownloadPosition(-1);
                        b.f("下载失败！");
                    }
                });
                glide.b("onFail:" + th);
            }

            public void onNext(glide.w_.a.f.h_.e eVar) {
                super.onNext(eVar);
                if (BeautyControlView.this.rvTx == null || eVar.c() <= 0) {
                    return;
                }
                final int b = (int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d);
                glide.w_.a.b.c.i().j().m().post(new Runnable() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.15.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                        int i2 = i;
                        if (i2 != -1 && i2 != BeautyControlView.this.txAdapter.getDownloadPosition()) {
                            BeautyControlView.this.txAdapter.setDownloadPosition(i);
                            a.a("index:" + i);
                        }
                        BeautyControlView.this.txAdapter.setRingProgress(b);
                    }
                });
            }
        });
    }

    public static void initShotAnim(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.2f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.2f, 1.0f);
        ofFloat.setRepeatCount(-1);
        ofFloat2.setRepeatCount(-1);
        animatorSet.play(ofFloat).with(ofFloat2);
        animatorSet.setDuration(1000L).start();
    }

    /* JADX WARN: Type inference failed for: r1v53, types: [androidx.recyclerview.widget.RecyclerView$Adapter, com.chad.library.adapter.base.BaseQuickAdapter, com.faceunity.fulivedemo.ui.adapter.MzTxAdapter] */
    /* JADX WARN: Type inference failed for: r1v54, types: [androidx.recyclerview.widget.RecyclerView$Adapter, com.chad.library.adapter.base.BaseQuickAdapter, com.faceunity.fulivedemo.ui.adapter.MzTxAdapter] */
    /* JADX WARN: Type inference failed for: r1v55, types: [androidx.recyclerview.widget.RecyclerView$Adapter, com.chad.library.adapter.base.BaseQuickAdapter, com.faceunity.fulivedemo.ui.adapter.MzTxAdapter] */
    /* JADX WARN: Type inference failed for: r1v56, types: [androidx.recyclerview.widget.RecyclerView$Adapter, com.chad.library.adapter.base.BaseQuickAdapter, com.faceunity.fulivedemo.ui.adapter.MzTxAdapter] */
    /* JADX WARN: Type inference failed for: r1v57, types: [androidx.recyclerview.widget.RecyclerView$Adapter, com.chad.library.adapter.base.BaseQuickAdapter, com.faceunity.fulivedemo.ui.adapter.MzTxAdapter] */
    /* JADX WARN: Type inference failed for: r4v32, types: [androidx.recyclerview.widget.RecyclerView$Adapter, com.chad.library.adapter.base.BaseQuickAdapter, com.faceunity.fulivedemo.ui.adapter.MzTxAdapter] */
    private void initView() {
        a.b("aaat", "BeautyControlView_initView");
        String h = i.h(BeautyParameterModel.BEAUTY_CONFIG_KEY);
        if (!TextUtils.isEmpty(h) && h.contains("selFaceShapeViewId")) {
            h = BuildConfig.FLAVOR;
        }
        if (!TextUtils.isEmpty(h)) {
            this.beautyConfig = (BeautyConfig) glide.w_.a.m.f.b(h, BeautyConfig.class);
        }
        if (this.beautyConfig == null) {
            this.beautyConfig = new BeautyConfig();
        }
        glide.w_.b.a.c().n(this.beautyConfig, false);
        MzTxMode mzTxMode = new MzTxMode();
        this.flMyTop = (FrameLayout) findViewById(R.id.fl_my_top);
        this.llMyBottom = (LinearLayout) findViewById(R.id.ll_my_bottom);
        this.llDj = (LinearLayout) findViewById(R.id.ll_dj);
        this.rvMeiMao = findViewById(R.id.rv_mei_mao);
        this.rvJeiMao = findViewById(R.id.rv_jie_mao);
        this.rvYanYing = findViewById(R.id.rv_yan_ying);
        this.rvYanXian = findViewById(R.id.rv_yan_xian);
        this.rvSaiHong = findViewById(R.id.rv_sai_hong);
        this.rvKouHong = findViewById(R.id.rv_kou_hong);
        this.llTx = (LinearLayout) findViewById(R.id.ll_tx);
        this.tabLayoutTx = findViewById(R.id.tab_layout_tx);
        this.rvTx = findViewById(R.id.rv_tx);
        this.ivJyJiaLian = (ImageView) findViewById(R.id.iv_jy_jia_lian);
        this.tvMyOrTx = (TextView) findViewById(R.id.tv_my_or_tx);
        this.rvMeiMao.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvJeiMao.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvYanYing.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvYanXian.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvSaiHong.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvKouHong.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvTx.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        final var mzTxAdapter = new MzTxAdapter(mzTxMode.getMeiMaoList());
        mzTxAdapter.setSelMzTxName(this.beautyConfig.getSelMeiMaoName());
        mzTxAdapter.setOnItemClickListener(new d() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.1
            @Override // glide.i_.a.a.a.g.d
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                MzTxBean mzTxBean = (MzTxBean) mzTxAdapter.getItem(i);
                if (TextUtils.equals("无", mzTxBean.getName())) {
                    mzTxAdapter.setSelMzTxName(BuildConfig.FLAVOR);
                    BeautyControlView.this.beautyConfig.setSelMeiMaoName(BuildConfig.FLAVOR);
                    glide.w_.b.a.c().s((MzTxBean) null);
                    return;
                }
                if (TextUtils.equals(mzTxAdapter.getSelMzTxName(), mzTxBean.getName())) {
                    mzTxAdapter.setSelMzTxName(BuildConfig.FLAVOR);
                    BeautyControlView.this.beautyConfig.setSelMeiMaoName(BuildConfig.FLAVOR);
                    glide.w_.b.a.c().s((MzTxBean) null);
                } else if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑眉毛", mzTxBean.getName())) {
                    q.a.a.c.c().l(new OpenVipEvent());
                    return;
                } else {
                    mzTxAdapter.setSelMzTxName(mzTxBean.getName());
                    BeautyControlView.this.beautyConfig.setSelMeiMaoName(mzTxBean.getName());
                    glide.w_.b.a.c().s(mzTxBean);
                }
                if (!TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelMeiMaoName())) {
                    BeautyControlView.this.mBeautySeekBar.setVisibility(0);
                    int mzStrength = (int) (BeautyControlView.this.beautyConfig.getMzStrength(BeautyControlView.this.beautyConfig.getSelMeiMaoName()) * 100.0f);
                    BeautyControlView.this.tvSeekBarNum.setText(String.valueOf(mzStrength));
                    BeautyControlView.this.tvSeekBarNum.setVisibility(0);
                    BeautyControlView.this.mBeautySeekBar.setProgress(mzStrength);
                    return;
                }
                BeautyControlView.this.mBeautySeekBar.setVisibility(4);
                BeautyControlView.this.tvSeekBarNum.setVisibility(4);
            }
        });
        this.rvMeiMao.setAdapter((RecyclerView.Adapter) mzTxAdapter);
        final var mzTxAdapter2 = new MzTxAdapter(mzTxMode.getJieMaoList());
        mzTxAdapter2.setSelMzTxName(this.beautyConfig.getSelJieMaoName());
        mzTxAdapter2.setOnItemClickListener(new d() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.2
            @Override // glide.i_.a.a.a.g.d
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                MzTxBean mzTxBean = (MzTxBean) mzTxAdapter2.getItem(i);
                if (!TextUtils.equals(mzTxAdapter2.getSelMzTxName(), mzTxBean.getName()) && !TextUtils.equals("无", mzTxBean.getName())) {
                    if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑睫毛", mzTxBean.getName())) {
                        q.a.a.c.c().l(new OpenVipEvent());
                        return;
                    } else {
                        mzTxAdapter2.setSelMzTxName(mzTxBean.getName());
                        BeautyControlView.this.beautyConfig.setSelJieMaoName(mzTxBean.getName());
                        glide.w_.b.a.c().o(mzTxBean);
                    }
                } else {
                    mzTxAdapter2.setSelMzTxName(BuildConfig.FLAVOR);
                    BeautyControlView.this.beautyConfig.setSelJieMaoName(BuildConfig.FLAVOR);
                    glide.w_.b.a.c().o((MzTxBean) null);
                }
                if (!TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelJieMaoName())) {
                    BeautyControlView.this.mBeautySeekBar.setVisibility(0);
                    int mzStrength = (int) (BeautyControlView.this.beautyConfig.getMzStrength(BeautyControlView.this.beautyConfig.getSelJieMaoName()) * 100.0f);
                    BeautyControlView.this.mBeautySeekBar.setProgress(mzStrength);
                    BeautyControlView.this.tvSeekBarNum.setText(String.valueOf(mzStrength));
                    BeautyControlView.this.tvSeekBarNum.setVisibility(0);
                    return;
                }
                BeautyControlView.this.mBeautySeekBar.setVisibility(4);
                BeautyControlView.this.tvSeekBarNum.setVisibility(4);
            }
        });
        this.rvJeiMao.setAdapter((RecyclerView.Adapter) mzTxAdapter2);
        final var mzTxAdapter3 = new MzTxAdapter(mzTxMode.getYanYingList());
        mzTxAdapter3.setSelMzTxName(this.beautyConfig.getSelYanYingName());
        mzTxAdapter3.setOnItemClickListener(new d() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.3
            @Override // glide.i_.a.a.a.g.d
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                MzTxBean mzTxBean = (MzTxBean) mzTxAdapter3.getItem(i);
                if (!TextUtils.equals(mzTxAdapter3.getSelMzTxName(), mzTxBean.getName()) && !TextUtils.equals("无", mzTxBean.getName())) {
                    if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑眼影", mzTxBean.getName())) {
                        q.a.a.c.c().l(new OpenVipEvent());
                        return;
                    } else {
                        mzTxAdapter3.setSelMzTxName(mzTxBean.getName());
                        BeautyControlView.this.beautyConfig.setSelYanYingName(mzTxBean.getName());
                        glide.w_.b.a.c().A(mzTxBean);
                    }
                } else {
                    mzTxAdapter3.setSelMzTxName(BuildConfig.FLAVOR);
                    BeautyControlView.this.beautyConfig.setSelYanYingName(BuildConfig.FLAVOR);
                    glide.w_.b.a.c().A((MzTxBean) null);
                }
                if (!TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelYanYingName())) {
                    BeautyControlView.this.mBeautySeekBar.setVisibility(0);
                    int mzStrength = (int) (BeautyControlView.this.beautyConfig.getMzStrength(BeautyControlView.this.beautyConfig.getSelYanYingName()) * 100.0f);
                    BeautyControlView.this.mBeautySeekBar.setProgress(mzStrength);
                    BeautyControlView.this.tvSeekBarNum.setText(String.valueOf(mzStrength));
                    BeautyControlView.this.tvSeekBarNum.setVisibility(0);
                    return;
                }
                BeautyControlView.this.mBeautySeekBar.setVisibility(4);
                BeautyControlView.this.tvSeekBarNum.setVisibility(4);
            }
        });
        this.rvYanYing.setAdapter((RecyclerView.Adapter) mzTxAdapter3);
        final var mzTxAdapter4 = new MzTxAdapter(mzTxMode.getYanXianList());
        mzTxAdapter4.setSelMzTxName(this.beautyConfig.getSelYanXianName());
        mzTxAdapter4.setOnItemClickListener(new d() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.4
            @Override // glide.i_.a.a.a.g.d
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                MzTxBean mzTxBean = (MzTxBean) mzTxAdapter4.getItem(i);
                if (!TextUtils.equals(mzTxAdapter4.getSelMzTxName(), mzTxBean.getName()) && !TextUtils.equals("无", mzTxBean.getName())) {
                    if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑眼线", mzTxBean.getName())) {
                        q.a.a.c.c().l(new OpenVipEvent());
                        return;
                    } else {
                        mzTxAdapter4.setSelMzTxName(mzTxBean.getName());
                        BeautyControlView.this.beautyConfig.setSelYanXianName(mzTxBean.getName());
                        glide.w_.b.a.c().y(mzTxBean);
                    }
                } else {
                    mzTxAdapter4.setSelMzTxName(BuildConfig.FLAVOR);
                    BeautyControlView.this.beautyConfig.setSelYanXianName(BuildConfig.FLAVOR);
                    glide.w_.b.a.c().y((MzTxBean) null);
                }
                if (!TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelYanXianName())) {
                    BeautyControlView.this.mBeautySeekBar.setVisibility(0);
                    int mzStrength = (int) (BeautyControlView.this.beautyConfig.getMzStrength(BeautyControlView.this.beautyConfig.getSelYanXianName()) * 100.0f);
                    BeautyControlView.this.mBeautySeekBar.setProgress(mzStrength);
                    BeautyControlView.this.tvSeekBarNum.setText(String.valueOf(mzStrength));
                    BeautyControlView.this.tvSeekBarNum.setVisibility(0);
                    return;
                }
                BeautyControlView.this.mBeautySeekBar.setVisibility(4);
                BeautyControlView.this.tvSeekBarNum.setVisibility(4);
            }
        });
        this.rvYanXian.setAdapter((RecyclerView.Adapter) mzTxAdapter4);
        final var mzTxAdapter5 = new MzTxAdapter(mzTxMode.getSaiHongList());
        mzTxAdapter5.setSelMzTxName(this.beautyConfig.getSelSaiHongName());
        mzTxAdapter5.setOnItemClickListener(new d() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.5
            @Override // glide.i_.a.a.a.g.d
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                MzTxBean mzTxBean = (MzTxBean) mzTxAdapter5.getItem(i);
                if (!TextUtils.equals(mzTxAdapter5.getSelMzTxName(), mzTxBean.getName()) && !TextUtils.equals("无", mzTxBean.getName())) {
                    if (!glide.w_.a.b.b.s() && !TextUtils.equals("烟熏腮红", mzTxBean.getName())) {
                        q.a.a.c.c().l(new OpenVipEvent());
                        return;
                    } else {
                        mzTxAdapter5.setSelMzTxName(mzTxBean.getName());
                        BeautyControlView.this.beautyConfig.setSelSaiHongName(mzTxBean.getName());
                        glide.w_.b.a.c().w(mzTxBean);
                    }
                } else {
                    mzTxAdapter5.setSelMzTxName(BuildConfig.FLAVOR);
                    BeautyControlView.this.beautyConfig.setSelSaiHongName(BuildConfig.FLAVOR);
                    glide.w_.b.a.c().w((MzTxBean) null);
                }
                if (!TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelSaiHongName())) {
                    BeautyControlView.this.mBeautySeekBar.setVisibility(0);
                    int mzStrength = (int) (BeautyControlView.this.beautyConfig.getMzStrength(BeautyControlView.this.beautyConfig.getSelSaiHongName()) * 100.0f);
                    BeautyControlView.this.mBeautySeekBar.setProgress(mzStrength);
                    BeautyControlView.this.tvSeekBarNum.setText(String.valueOf(mzStrength));
                    BeautyControlView.this.tvSeekBarNum.setVisibility(0);
                    return;
                }
                BeautyControlView.this.mBeautySeekBar.setVisibility(4);
                BeautyControlView.this.tvSeekBarNum.setVisibility(4);
            }
        });
        this.rvSaiHong.setAdapter((RecyclerView.Adapter) mzTxAdapter5);
        final var mzTxAdapter6 = new MzTxAdapter(mzTxMode.getKouHongList());
        mzTxAdapter6.setSelMzTxName(this.beautyConfig.getSelKouHongName());
        mzTxAdapter6.setOnItemClickListener(new d() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.6
            @Override // glide.i_.a.a.a.g.d
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                MzTxBean mzTxBean = (MzTxBean) mzTxAdapter6.getItem(i);
                if (!TextUtils.equals(mzTxAdapter5.getSelMzTxName(), mzTxBean.getName()) && !TextUtils.equals("无", mzTxBean.getName())) {
                    if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑口红", mzTxBean.getName())) {
                        q.a.a.c.c().l(new OpenVipEvent());
                        return;
                    } else {
                        mzTxAdapter6.setSelMzTxName(mzTxBean.getName());
                        BeautyControlView.this.beautyConfig.setSelKouHongName(mzTxBean.getName());
                        glide.w_.b.a.c().q(mzTxBean);
                    }
                } else {
                    mzTxAdapter6.setSelMzTxName(BuildConfig.FLAVOR);
                    BeautyControlView.this.beautyConfig.setSelKouHongName(BuildConfig.FLAVOR);
                    glide.w_.b.a.c().q((MzTxBean) null);
                }
                if (!TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelKouHongName())) {
                    BeautyControlView.this.mBeautySeekBar.setVisibility(0);
                    int mzStrength = (int) (BeautyControlView.this.beautyConfig.getMzStrength(BeautyControlView.this.beautyConfig.getSelKouHongName()) * 100.0f);
                    BeautyControlView.this.mBeautySeekBar.setProgress(mzStrength);
                    BeautyControlView.this.tvSeekBarNum.setText(String.valueOf(mzStrength));
                    BeautyControlView.this.tvSeekBarNum.setVisibility(0);
                    return;
                }
                BeautyControlView.this.mBeautySeekBar.setVisibility(4);
                BeautyControlView.this.tvSeekBarNum.setVisibility(4);
            }
        });
        this.rvKouHong.setAdapter((RecyclerView.Adapter) mzTxAdapter6);
        MzTxAdapter mzTxAdapter7 = new MzTxAdapter(mzTxMode.getTxList());
        this.txAdapter = mzTxAdapter7;
        mzTxAdapter7.setTx(true);
        if (!TextUtils.isEmpty(this.beautyConfig.getSelTxName())) {
            MzTxBean mzTxBean = mzTxMode.getMzTxBean(mzTxMode.getTxList(), this.beautyConfig.getSelTxName());
            if (!TextUtils.isEmpty(mzTxBean.getLicAss())) {
                StringBuilder sb = new StringBuilder();
                sb.append(CommonApp.e().getExternalFilesDir("ms").getAbsolutePath());
                String str = File.separator;
                sb.append(str);
                sb.append("avt");
                String sb2 = sb.toString();
                String[] split = mzTxBean.getDownUrl().split("/");
                if (e.r(sb2 + str + split[split.length - 1])) {
                    this.txAdapter.setSelMzTxName(this.beautyConfig.getSelTxName());
                } else {
                    this.beautyConfig.setSelTxName(BuildConfig.FLAVOR);
                }
            }
        }
        this.txAdapter.setOnItemClickListener(new d() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.7
            @Override // glide.i_.a.a.a.g.d
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                BeautyControlView.this.selAvt(i, (MzTxBean) BeautyControlView.this.txAdapter.getItem(i));
            }
        });
        this.rvTx.setAdapter(this.txAdapter);
        final TabLayout findViewById = findViewById(R.id.tab_layout);
        final String[] strArr = {"美肤", "美型", "滤镜", "美妆", "脸部特效"};
        for (int i = 0; i < 5; i++) {
            findViewById.addTab(findViewById.newTab());
            TabLayout.Tab tabAt = findViewById.getTabAt(i);
            if (tabAt != null) {
                tabAt.setText(strArr[i]);
            }
        }
        findViewById.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.8
            public void onTabReselected(TabLayout.Tab tab) {
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x02cb, code lost:
            
                if (r1.equals("睫毛") == false) goto L76;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab r18) {
                /*
                    Method dump skipped, instructions count: 1596
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.faceunity.fulivedemo.ui.control.BeautyControlView.AnonymousClass8.onTabSelected(com.google.android.material.tabs.TabLayout$Tab):void");
            }

            public void onTabUnselected(TabLayout.Tab tab) {
                if (tab.getCustomView() == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(BeautyControlView.this.getContext(), R.style.TabSelUn3);
            }
        });
        this.tabLayoutDj = findViewById(R.id.tab_layout_dj);
        this.titlesDj = new String[]{"眉毛", "睫毛", "眼影", "眼线", "腮红", "口红"};
        for (int i2 = 0; i2 < this.titlesDj.length; i2++) {
            TabLayout tabLayout = this.tabLayoutDj;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt2 = this.tabLayoutDj.getTabAt(i2);
            if (tabAt2 != null) {
                tabAt2.setCustomView(R.layout.tab_mz_view);
            }
        }
        setTabThem();
        this.tabLayoutDj.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.9
            public void onTabReselected(TabLayout.Tab tab) {
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00bf, code lost:
            
                if (r5.equals("眼线") == false) goto L4;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab r5) {
                /*
                    Method dump skipped, instructions count: 824
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.faceunity.fulivedemo.ui.control.BeautyControlView.AnonymousClass9.onTabSelected(com.google.android.material.tabs.TabLayout$Tab):void");
            }

            public void onTabUnselected(TabLayout.Tab tab) {
            }
        });
        this.titlesTx = new String[]{"热门经典", "假脸有风险"};
        for (int i3 = 0; i3 < this.titlesTx.length; i3++) {
            TabLayout tabLayout2 = this.tabLayoutTx;
            tabLayout2.addTab(tabLayout2.newTab());
            TabLayout.Tab tabAt3 = this.tabLayoutTx.getTabAt(i3);
            if (tabAt3 != null) {
                tabAt3.setCustomView(R.layout.tab_mz_view);
            }
        }
        setTabThem2();
        this.tabLayoutTx.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.10
            public void onTabReselected(TabLayout.Tab tab) {
            }

            public void onTabSelected(TabLayout.Tab tab) {
                BeautyControlView.this.setTabThem2();
                String str2 = BeautyControlView.this.titlesTx[tab.getPosition()];
                BeautyControlView.this.rvTx.setVisibility(8);
                BeautyControlView.this.ivJyJiaLian.setVisibility(8);
                str2.hashCode();
                if (str2.equals("假脸有风险")) {
                    BeautyControlView.this.llMyBottom.setVisibility(8);
                    BeautyControlView.this.ivJyJiaLian.setVisibility(0);
                } else if (str2.equals("热门经典")) {
                    BeautyControlView.this.rvTx.setVisibility(0);
                    BeautyControlView.this.llMyBottom.setVisibility(0);
                }
            }

            public void onTabUnselected(TabLayout.Tab tab) {
            }
        });
        for (Map.Entry<String, Float> entry : this.beautyConfig.getFaceSkinParams().entrySet()) {
            BeautyParameterModel.setValue(this.beautyConfig.getViewId(entry.getKey()), entry.getValue().floatValue());
        }
        for (Map.Entry<String, Float> entry2 : this.beautyConfig.getFaceShapeParams().entrySet()) {
            BeautyParameterModel.setValue(this.beautyConfig.getViewId(entry2.getKey()), entry2.getValue().floatValue());
        }
        this.mFilterPositionSelect = this.beautyConfig.getSelFilterPosition();
        if (this.mFilters.size() - 1 < this.mFilterPositionSelect) {
            this.mFilterPositionSelect = 0;
        }
        BeautyParameterModel.sFilter = this.mFilters.get(this.mFilterPositionSelect);
        TouchStateTextView touchStateTextView = (TouchStateTextView) findViewById(R.id.tv_compare);
        this.mTvCompare = touchStateTextView;
        touchStateTextView.setOnTouchStateListener(this);
        this.tvSeekBarNum = (TextView) findViewById(R.id.tv_seek_bar_num);
        this.ivVipMark = (ImageView) findViewById(R.id.iv_vip_mark);
        refreshVip();
        OnIsOpenMy onIsOpenMy = this.onIsOpenMy;
        if (onIsOpenMy != null) {
            onIsOpenMy.isOpenMy(this.beautyConfig.isOpenBeauty());
        }
        Switch r1 = (Switch) findViewById(R.id.switch_beauty);
        this.switchBeauty = r1;
        r1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.11
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (BeautyControlView.this.onIsOpenMy != null) {
                    BeautyControlView.this.onIsOpenMy.isOpenMy(z);
                }
                BeautyControlView.this.beautyConfig.setOpenBeauty(z);
            }
        });
        this.switchBeauty.setChecked(this.beautyConfig.isOpenBeauty());
        Switch r12 = (Switch) findViewById(R.id.switch_beauty_tx);
        this.switchBeautyTx = r12;
        r12.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.12
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                BeautyControlView.this.beautyConfig.setOpenTx(z);
                glide.w_.b.a.c().v(z);
            }
        });
        this.switchBeautyTx.setChecked(this.beautyConfig.isOpenTx());
        initViewBottomRadio();
        initViewSkinBeauty();
        initViewFaceShape();
        initViewFilterRecycler();
        initViewTop();
        Log.d("ddd", "sFilter.getName():" + BeautyParameterModel.sFilter.getName());
        post(new Runnable() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.13
            @Override // java.lang.Runnable
            public void run() {
                String selBeautyViewName = BeautyControlView.this.beautyConfig.getSelBeautyViewName();
                if (!glide.w_.a.b.b.x() && !glide.w_.a.b.b.f && TextUtils.equals(selBeautyViewName, "美型")) {
                    BeautyControlView.this.beautyConfig.setSelBeautyViewName("美肤");
                    selBeautyViewName = "美肤";
                }
                selBeautyViewName.hashCode();
                char c2 = 65535;
                switch (selBeautyViewName.hashCode()) {
                    case 918264:
                        if (selBeautyViewName.equals("滤镜")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 1034685:
                        if (selBeautyViewName.equals("美型")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case 1035192:
                        if (selBeautyViewName.equals("美妆")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 1045206:
                        if (selBeautyViewName.equals("美肤")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 1022069919:
                        if (selBeautyViewName.equals("脸部特效")) {
                            c2 = 4;
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        findViewById.getTabAt(2).select();
                        return;
                    case 1:
                        findViewById.getTabAt(1).select();
                        return;
                    case 2:
                        findViewById.getTabAt(3).select();
                        return;
                    case 3:
                        findViewById.getTabAt(2).select();
                        findViewById.getTabAt(0).select();
                        return;
                    case 4:
                        findViewById.getTabAt(4).select();
                        return;
                    default:
                        return;
                }
            }
        });
        TextView textView = (TextView) findViewById(R.id.tv_course);
        this.mCourse = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                onUseCourseListener onusecourselistener = BeautyControlView.this.onUseCourseListener;
                if (onusecourselistener != null) {
                    onusecourselistener.onClick();
                }
            }
        });
        initShotAnim(this.mCourse);
    }

    private void initViewBottomRadio() {
    }

    private void initViewFaceShape() {
        this.mFlFaceShapeItems = (LinearLayout) findViewById(R.id.fl_face_shape_items);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_recover_face_shape);
        this.mLLRecoverFaceShape = linearLayout;
        linearLayout.setOnClickListener(new OnMultiClickListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.18
            @Override // com.faceunity.fulivedemo.utils.OnMultiClickListener
            public void onMultiClick(View view) {
                TipPop tipPop = new TipPop(view.getContext());
                tipPop.l0(BeautyControlView.this.mContext.getString(R.string.dialog_reset_avatar_model));
                tipPop.p0(new glide.w_.a.i.b.a() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.18.1
                    public void affirm() {
                        BeautyParameterModel.recoverFaceShapeToDefValue();
                        BeautyControlView.this.beautyConfig.putFaceShapeParamAll(new HashMap());
                        BeautyControlView.this.updateViewFaceShape();
                        BeautyControlView beautyControlView = BeautyControlView.this;
                        beautyControlView.seekToSeekBar(beautyControlView.mShapeBeautyBoxGroup.getCheckedBeautyBoxId());
                        BeautyControlView.this.setRecoverFaceShapeEnable(false);
                    }

                    public void cancel() {
                    }
                });
                tipPop.a0();
            }
        });
        BeautyBoxGroup beautyBoxGroup = (BeautyBoxGroup) findViewById(R.id.beauty_group_face_shape);
        this.mShapeBeautyBoxGroup = beautyBoxGroup;
        beautyBoxGroup.setOnCheckedChangeListener(new BeautyBoxGroup.OnCheckedChangeListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.19
            @Override // com.faceunity.fulivedemo.ui.beautybox.BeautyBoxGroup.OnCheckedChangeListener
            public void onCheckedChanged(BeautyBoxGroup beautyBoxGroup2, int i) {
                BeautyControlView.this.mBeautySeekBar.setVisibility(8);
                BeautyControlView.this.seekToSeekBar(i);
                BeautyControlView.this.onChangeFaceBeautyLevel(i);
                BeautyControlView.this.beautyConfig.setSelFaceShapeViewId(BeautyControlView.this.beautyConfig.getViewName(i));
            }
        });
        checkFaceShapeChanged();
    }

    private void initViewFilterRecycler() {
        RecyclerView findViewById = findViewById(R.id.filter_recycle_view);
        this.mFilterRecyclerView = findViewById;
        findViewById.setLayoutManager(new LinearLayoutManager(this.mContext, 0, false));
        RecyclerView recyclerView = this.mFilterRecyclerView;
        FilterRecyclerAdapter filterRecyclerAdapter = new FilterRecyclerAdapter();
        this.mFilterRecyclerAdapter = filterRecyclerAdapter;
        recyclerView.setAdapter(filterRecyclerAdapter);
        this.mFilterRecyclerView.getItemAnimator().setSupportsChangeAnimations(false);
    }

    private void initViewSkinBeauty() {
        this.mFlFaceSkinItems = (LinearLayout) findViewById(R.id.fl_face_skin_items);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_recover_face_skin);
        this.mLLRecoverFaceSkin = linearLayout;
        linearLayout.setOnClickListener(new OnMultiClickListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.16
            @Override // com.faceunity.fulivedemo.utils.OnMultiClickListener
            public void onMultiClick(View view) {
                TipPop tipPop = new TipPop(view.getContext());
                tipPop.l0(BeautyControlView.this.mContext.getString(R.string.dialog_reset_avatar_model));
                tipPop.p0(new glide.w_.a.i.b.a() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.16.1
                    public void affirm() {
                        BeautyParameterModel.recoverFaceSkinToDefValue();
                        BeautyControlView.this.beautyConfig.putFaceSkinParamAll(new HashMap());
                        BeautyControlView.this.updateViewSkinBeauty();
                        BeautyControlView.this.seekToSeekBar(BeautyControlView.this.mSkinBeautyBoxGroup.getCheckedBeautyBoxId());
                        BeautyControlView.this.setRecoverFaceSkinEnable(false);
                    }

                    public void cancel() {
                    }
                });
                tipPop.a0();
            }
        });
        BeautyBoxGroup beautyBoxGroup = (BeautyBoxGroup) findViewById(R.id.beauty_group_skin_beauty);
        this.mSkinBeautyBoxGroup = beautyBoxGroup;
        beautyBoxGroup.setOnCheckedChangeListener(new BeautyBoxGroup.OnCheckedChangeListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.17
            @Override // com.faceunity.fulivedemo.ui.beautybox.BeautyBoxGroup.OnCheckedChangeListener
            public void onCheckedChanged(BeautyBoxGroup beautyBoxGroup2, int i) {
                BeautyControlView.this.mBeautySeekBar.setVisibility(4);
                BeautyControlView.this.seekToSeekBar(i);
                BeautyControlView.this.onChangeFaceBeautyLevel(i);
                BeautyControlView.this.beautyConfig.setSelFaceSkinViewId(BeautyControlView.this.beautyConfig.getViewName(i));
            }
        });
        checkFaceSkinChanged();
    }

    private void initViewTop() {
        DiscreteSeekBar discreteSeekBar = (DiscreteSeekBar) findViewById(R.id.beauty_seek_bar);
        this.mBeautySeekBar = discreteSeekBar;
        discreteSeekBar.setOnProgressChangeListener(new DiscreteSeekBar.OnSimpleProgressChangeListener() { // from class: com.faceunity.fulivedemo.ui.control.BeautyControlView.20
            @Override // com.faceunity.fulivedemo.ui.seekbar.DiscreteSeekBar.OnSimpleProgressChangeListener, com.faceunity.fulivedemo.ui.seekbar.DiscreteSeekBar.OnProgressChangeListener
            public void onProgressChanged(DiscreteSeekBar discreteSeekBar2, int i, boolean z) {
                if (z) {
                    float max = (i * 1.0f) / discreteSeekBar2.getMax();
                    BeautyControlView.this.tvSeekBarNum.setText(String.valueOf(i));
                    BeautyControlView.this.tvSeekBarNum.setVisibility(0);
                    String selBeautyViewName = BeautyControlView.this.beautyConfig.getSelBeautyViewName();
                    if (TextUtils.equals("美肤", selBeautyViewName)) {
                        int checkedBeautyBoxId = BeautyControlView.this.mSkinBeautyBoxGroup.getCheckedBeautyBoxId();
                        BeautyParameterModel.setValue(checkedBeautyBoxId, max);
                        BeautyControlView.this.beautyConfig.putFaceSkinParam(BeautyControlView.this.beautyConfig.getViewName(checkedBeautyBoxId), max);
                        BeautyControlView.this.onChangeFaceBeautyLevel(checkedBeautyBoxId);
                        BeautyControlView.this.checkFaceSkinChanged();
                        return;
                    }
                    if (TextUtils.equals("美型", selBeautyViewName)) {
                        int checkedBeautyBoxId2 = BeautyControlView.this.mShapeBeautyBoxGroup.getCheckedBeautyBoxId();
                        BeautyParameterModel.setValue(checkedBeautyBoxId2, max);
                        BeautyControlView.this.beautyConfig.putFaceShapeParam(BeautyControlView.this.beautyConfig.getViewName(checkedBeautyBoxId2), max);
                        BeautyControlView beautyControlView = BeautyControlView.this;
                        beautyControlView.onChangeFaceBeautyLevel(beautyControlView.mShapeBeautyBoxGroup.getCheckedBeautyBoxId());
                        BeautyControlView.this.checkFaceShapeChanged();
                        return;
                    }
                    if (TextUtils.equals("滤镜", selBeautyViewName)) {
                        BeautyControlView.this.mFilterRecyclerAdapter.setFilterLevels(max);
                        return;
                    }
                    if (TextUtils.equals("美妆", selBeautyViewName)) {
                        String selMzTabName = BeautyControlView.this.beautyConfig.getSelMzTabName();
                        selMzTabName.hashCode();
                        char c2 = 65535;
                        switch (selMzTabName.hashCode()) {
                            case 698143:
                                if (selMzTabName.equals("口红")) {
                                    c2 = 0;
                                    break;
                                }
                                break;
                            case 970677:
                                if (selMzTabName.equals("眼影")) {
                                    c2 = 1;
                                    break;
                                }
                                break;
                            case 972274:
                                if (selMzTabName.equals("眉毛")) {
                                    c2 = 2;
                                    break;
                                }
                                break;
                            case 975312:
                                if (selMzTabName.equals("睫毛")) {
                                    c2 = 3;
                                    break;
                                }
                                break;
                            case 978691:
                                if (selMzTabName.equals("眼线")) {
                                    c2 = 4;
                                    break;
                                }
                                break;
                            case 1059572:
                                if (selMzTabName.equals("腮红")) {
                                    c2 = 5;
                                    break;
                                }
                                break;
                        }
                        switch (c2) {
                            case 0:
                                BeautyControlView.this.rvKouHong.setVisibility(0);
                                if (TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelKouHongName())) {
                                    return;
                                }
                                BeautyControlView.this.beautyConfig.getMzStrengthMap().put(BeautyControlView.this.beautyConfig.getSelKouHongName(), Float.valueOf(max));
                                glide.w_.b.a.c().r();
                                return;
                            case 1:
                                BeautyControlView.this.rvYanYing.setVisibility(0);
                                if (TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelYanYingName())) {
                                    return;
                                }
                                BeautyControlView.this.beautyConfig.getMzStrengthMap().put(BeautyControlView.this.beautyConfig.getSelYanYingName(), Float.valueOf(max));
                                glide.w_.b.a.c().B();
                                return;
                            case 2:
                                BeautyControlView.this.rvMeiMao.setVisibility(0);
                                if (TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelMeiMaoName())) {
                                    return;
                                }
                                BeautyControlView.this.beautyConfig.getMzStrengthMap().put(BeautyControlView.this.beautyConfig.getSelMeiMaoName(), Float.valueOf(max));
                                glide.w_.b.a.c().t();
                                return;
                            case 3:
                                BeautyControlView.this.rvJeiMao.setVisibility(0);
                                if (TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelJieMaoName())) {
                                    return;
                                }
                                BeautyControlView.this.beautyConfig.getMzStrengthMap().put(BeautyControlView.this.beautyConfig.getSelJieMaoName(), Float.valueOf(max));
                                glide.w_.b.a.c().p();
                                return;
                            case 4:
                                BeautyControlView.this.rvYanXian.setVisibility(0);
                                if (TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelYanXianName())) {
                                    return;
                                }
                                BeautyControlView.this.beautyConfig.getMzStrengthMap().put(BeautyControlView.this.beautyConfig.getSelYanXianName(), Float.valueOf(max));
                                glide.w_.b.a.c().z();
                                return;
                            case 5:
                                BeautyControlView.this.rvSaiHong.setVisibility(0);
                                if (TextUtils.isEmpty(BeautyControlView.this.beautyConfig.getSelSaiHongName())) {
                                    return;
                                }
                                BeautyControlView.this.beautyConfig.getMzStrengthMap().put(BeautyControlView.this.beautyConfig.getSelSaiHongName(), Float.valueOf(max));
                                glide.w_.b.a.c().x();
                                return;
                            default:
                                return;
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onChangeFaceBeautyLevel(int i) {
        if (i == -1) {
            return;
        }
        View findViewById = findViewById(i);
        if (findViewById instanceof BaseBeautyBox) {
            ((BaseBeautyBox) findViewById).setOpen(BeautyParameterModel.isOpen(i));
        }
        OnFUControlListener onFUControlListener = this.mOnFUControlListener;
        if (onFUControlListener == null) {
            return;
        }
        if (i == R.id.beauty_box_blur_level) {
            onFUControlListener.onBlurLevelSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_color_level) {
            onFUControlListener.onColorLevelSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_red_level) {
            onFUControlListener.onRedLevelSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_sharpen) {
            onFUControlListener.onSharpenLevelSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_pouch) {
            onFUControlListener.setRemovePouchStrength(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_nasolabial) {
            onFUControlListener.setRemoveNasolabialFoldsStrength(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_eye_bright) {
            onFUControlListener.onEyeBrightSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_tooth_whiten) {
            onFUControlListener.onToothWhitenSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_eye_enlarge) {
            onFUControlListener.onEyeEnlargeSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_cheek_thinning) {
            onFUControlListener.onCheekThinningSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_cheek_narrow) {
            onFUControlListener.onCheekNarrowSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_cheek_v) {
            onFUControlListener.onCheekVSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_cheek_small) {
            onFUControlListener.onCheekSmallSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_intensity_chin) {
            onFUControlListener.onIntensityChinSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_intensity_forehead) {
            onFUControlListener.onIntensityForeheadSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_intensity_nose) {
            onFUControlListener.onIntensityNoseSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_intensity_mouth) {
            onFUControlListener.onIntensityMouthSelected(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_canthus) {
            onFUControlListener.setCanthusIntensity(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_eye_space) {
            onFUControlListener.setEyeSpaceIntensity(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_eye_rotate) {
            onFUControlListener.setEyeRotateIntensity(BeautyParameterModel.getValue(i));
            return;
        }
        if (i == R.id.beauty_box_long_nose) {
            onFUControlListener.setLongNoseIntensity(BeautyParameterModel.getValue(i));
        } else if (i == R.id.beauty_box_philtrum) {
            onFUControlListener.setPhiltrumIntensity(BeautyParameterModel.getValue(i));
        } else if (i == R.id.beauty_box_smile) {
            onFUControlListener.setSmileIntensity(BeautyParameterModel.getValue(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekToSeekBar(float f2) {
        seekToSeekBar(f2, 0, 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selAvt(int i, MzTxBean mzTxBean) {
        if (!TextUtils.equals(this.txAdapter.getSelMzTxName(), mzTxBean.getName()) && !TextUtils.equals("无", mzTxBean.getName())) {
            boolean z = false;
            if (glide.w_.a.b.b.s() || TextUtils.equals("花环", mzTxBean.getName()) || (glide.w_.a.b.b.o() && "眼镜1_鳌拜_大发辫".contains(mzTxBean.getName()))) {
                z = true;
            }
            if (!z) {
                q.a.a.c.c().l(new OpenVipEvent());
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(getContext().getExternalFilesDir("ms").getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append("avt");
            String sb2 = sb.toString();
            String[] split = mzTxBean.getDownUrl().split("/");
            String str2 = split[split.length - 1];
            String str3 = sb2 + str + str2 + ".temp";
            String str4 = sb2 + str + str2;
            if (!e.q(getContext().getFilesDir().getAbsolutePath() + str + ".effectsdk/assetpackage/arscene/" + mzTxBean.getLicAss().replace("assets:/meishe/avt/", BuildConfig.FLAVOR).replace(".lic", BuildConfig.FLAVOR))) {
                e.e(str4);
            }
            if (e.s(str4)) {
                mzTxBean.setResourcesAss(str4);
                this.txAdapter.setSelMzTxName(mzTxBean.getName());
                this.beautyConfig.setSelTxName(mzTxBean.getName());
                glide.w_.b.a.c().m(mzTxBean);
                q.a.a.c.c().l(new SelAvtEvent(mzTxBean.getName()));
                return;
            }
            if (!TextUtils.isEmpty(this.curDownLoadUrl)) {
                b.f("当前正在下载资源，请稍后在点");
                return;
            }
            m.j().f();
            e.e(str3);
            downLoad(str3, str4, mzTxBean.getDownUrl(), i);
            return;
        }
        this.txAdapter.setSelMzTxName(BuildConfig.FLAVOR);
        this.beautyConfig.setSelTxName(BuildConfig.FLAVOR);
        glide.w_.b.a.c().m((MzTxBean) null);
        q.a.a.c.c().l(new SelAvtEvent("无"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecoverFaceShapeEnable(boolean z) {
        if (z) {
            this.mLLRecoverFaceShape.setAlpha(1.0f);
        } else {
            this.mLLRecoverFaceShape.setAlpha(0.6f);
        }
        this.mLLRecoverFaceShape.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecoverFaceSkinEnable(boolean z) {
        if (z) {
            this.mLLRecoverFaceSkin.setAlpha(1.0f);
        } else {
            this.mLLRecoverFaceSkin.setAlpha(0.6f);
        }
        this.mLLRecoverFaceSkin.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTabThem() {
        for (int i = 0; i < this.titlesDj.length; i++) {
            TabLayout.Tab tabAt = this.tabLayoutDj.getTabAt(i);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i == this.tabLayoutDj.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_mz_tab_sel);
                    textView.setTextColor(c.p(R.color.white));
                } else {
                    textView.setBackgroundColor(0);
                    textView.setTextColor(c.p(R.color.white_60));
                }
                textView.setText(this.titlesDj[i]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTabThem2() {
        for (int i = 0; i < this.titlesTx.length; i++) {
            TabLayout.Tab tabAt = this.tabLayoutTx.getTabAt(i);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i == this.tabLayoutTx.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_mz_tab_sel);
                    textView.setTextColor(c.p(R.color.white));
                } else {
                    textView.setBackgroundColor(0);
                    textView.setTextColor(c.p(R.color.white_60));
                }
                textView.setText(this.titlesTx[i]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateViewFaceShape() {
        onChangeFaceBeautyLevel(R.id.beauty_box_eye_enlarge);
        onChangeFaceBeautyLevel(R.id.beauty_box_cheek_thinning);
        onChangeFaceBeautyLevel(R.id.beauty_box_cheek_v);
        onChangeFaceBeautyLevel(R.id.beauty_box_cheek_narrow);
        onChangeFaceBeautyLevel(R.id.beauty_box_cheek_small);
        onChangeFaceBeautyLevel(R.id.beauty_box_intensity_chin);
        onChangeFaceBeautyLevel(R.id.beauty_box_intensity_forehead);
        onChangeFaceBeautyLevel(R.id.beauty_box_intensity_nose);
        onChangeFaceBeautyLevel(R.id.beauty_box_intensity_mouth);
        onChangeFaceBeautyLevel(R.id.beauty_box_canthus);
        onChangeFaceBeautyLevel(R.id.beauty_box_eye_space);
        onChangeFaceBeautyLevel(R.id.beauty_box_eye_rotate);
        onChangeFaceBeautyLevel(R.id.beauty_box_long_nose);
        onChangeFaceBeautyLevel(R.id.beauty_box_philtrum);
        onChangeFaceBeautyLevel(R.id.beauty_box_smile);
    }

    private void updateViewFilterRecycler() {
        this.mFilterRecyclerAdapter.setFilter(BeautyParameterModel.sFilter);
        this.mOnFUControlListener.onFilterNameSelected(BeautyParameterModel.sFilter.getName());
        this.mOnFUControlListener.onFilterLevelSelected(getFilterLevel(BeautyParameterModel.sFilter.getName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateViewSkinBeauty() {
        onChangeFaceBeautyLevel(R.id.beauty_box_blur_level);
        onChangeFaceBeautyLevel(R.id.beauty_box_color_level);
        onChangeFaceBeautyLevel(R.id.beauty_box_red_level);
        onChangeFaceBeautyLevel(R.id.beauty_box_sharpen);
        onChangeFaceBeautyLevel(R.id.beauty_box_pouch);
        onChangeFaceBeautyLevel(R.id.beauty_box_nasolabial);
        onChangeFaceBeautyLevel(R.id.beauty_box_eye_bright);
        onChangeFaceBeautyLevel(R.id.beauty_box_tooth_whiten);
    }

    public float getFilterLevel(String str) {
        String str2 = BeautyParameterModel.STR_FILTER_LEVEL + str;
        Float f2 = this.beautyConfig.getFilterLevel().get(str2);
        if (f2 == null) {
            f2 = Float.valueOf(0.4f);
            this.beautyConfig.getFilterLevel().put(str2, f2);
        }
        setFilterLevel(str, f2.floatValue());
        return f2.floatValue();
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.isShown;
    }

    public void onResume() {
        updateViewSkinBeauty();
        updateViewFaceShape();
        updateViewFilterRecycler();
    }

    @Override // com.faceunity.fulivedemo.ui.TouchStateTextView.OnTouchStateListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.mOnFUControlListener == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0 || action == 2) {
            view.setAlpha(0.7f);
            this.mOnFUControlListener.setBeautificationOn(false);
        } else if (action == 1) {
            view.setAlpha(1.0f);
            this.mOnFUControlListener.setBeautificationOn(true);
        }
        return true;
    }

    public void refreshVip() {
        ImageView imageView = this.ivVipMark;
        if (imageView == null) {
            return;
        }
        int i = R.drawable.icon_vip_mark_zb;
        imageView.setImageResource(i);
        if (glide.w_.a.b.b.x()) {
            this.ivVipMark.setVisibility(0);
            return;
        }
        this.ivVipMark.setVisibility(0);
        if (glide.w_.a.b.b.f) {
            this.ivVipMark.setImageResource(R.drawable.icon_mx_ty);
        } else {
            this.ivVipMark.setImageResource(i);
        }
    }

    public void setAvtName(String str) {
        int i = 0;
        for (MzTxBean mzTxBean : this.txAdapter.getData()) {
            if (TextUtils.equals(mzTxBean.getName(), str)) {
                selAvt(i, mzTxBean);
                return;
            }
            i++;
        }
    }

    public void setFilterLevel(String str, float f2) {
        this.beautyConfig.putFilterData(BeautyParameterModel.STR_FILTER_LEVEL + str, f2);
        OnFUControlListener onFUControlListener = this.mOnFUControlListener;
        if (onFUControlListener != null) {
            onFUControlListener.onFilterLevelSelected(f2);
        }
    }

    public void setOnFUControlListener(@NonNull OnFUControlListener onFUControlListener) {
        this.mOnFUControlListener = onFUControlListener;
    }

    public void setOnIsOpenMy(OnIsOpenMy onIsOpenMy) {
        this.onIsOpenMy = onIsOpenMy;
        BeautyConfig beautyConfig = this.beautyConfig;
        if (beautyConfig != null) {
            onIsOpenMy.isOpenMy(beautyConfig.isOpenBeauty());
        }
    }

    public void setOnUseCourseListener(onUseCourseListener onusecourselistener) {
        this.onUseCourseListener = onusecourselistener;
    }

    public BeautyControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void seekToSeekBar(float f2, int i, int i2) {
        glide.b("value:" + f2);
        this.mBeautySeekBar.setVisibility(0);
        this.tvSeekBarNum.setVisibility(0);
        this.mBeautySeekBar.setMin(i);
        this.mBeautySeekBar.setMax(i2);
        int i3 = (int) (f2 * i2);
        this.mBeautySeekBar.setProgress(i3);
        this.tvSeekBarNum.setText(i3 + BuildConfig.FLAVOR);
    }

    public BeautyControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.selMzPosition = -1;
        this.mContext = context;
        this.mFilters = FilterEnum.getFiltersByFilterType();
        LayoutInflater.from(context).inflate(R.layout.layout_beauty_control, this);
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekToSeekBar(int i) {
        if (i == -1) {
            return;
        }
        seekToSeekBar(BeautyParameterModel.getValue(i), 0, 100);
    }
}
