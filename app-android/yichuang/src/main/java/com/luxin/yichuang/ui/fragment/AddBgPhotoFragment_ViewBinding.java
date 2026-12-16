package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgPhotoFragment_ViewBinding implements Unbinder {
    public AddBgPhotoFragment a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f150f;
    public View g;
    public View h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ AddBgPhotoFragment a;

        public a(AddBgPhotoFragment_ViewBinding addBgPhotoFragment_ViewBinding, AddBgPhotoFragment addBgPhotoFragment) {
            this.a = addBgPhotoFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ AddBgPhotoFragment a;

        public b(AddBgPhotoFragment_ViewBinding addBgPhotoFragment_ViewBinding, AddBgPhotoFragment addBgPhotoFragment) {
            this.a = addBgPhotoFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ AddBgPhotoFragment a;

        public c(AddBgPhotoFragment_ViewBinding addBgPhotoFragment_ViewBinding, AddBgPhotoFragment addBgPhotoFragment) {
            this.a = addBgPhotoFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ AddBgPhotoFragment a;

        public d(AddBgPhotoFragment_ViewBinding addBgPhotoFragment_ViewBinding, AddBgPhotoFragment addBgPhotoFragment) {
            this.a = addBgPhotoFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ AddBgPhotoFragment a;

        public e(AddBgPhotoFragment_ViewBinding addBgPhotoFragment_ViewBinding, AddBgPhotoFragment addBgPhotoFragment) {
            this.a = addBgPhotoFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ AddBgPhotoFragment a;

        public f(AddBgPhotoFragment_ViewBinding addBgPhotoFragment_ViewBinding, AddBgPhotoFragment addBgPhotoFragment) {
            this.a = addBgPhotoFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ AddBgPhotoFragment a;

        public g(AddBgPhotoFragment_ViewBinding addBgPhotoFragment_ViewBinding, AddBgPhotoFragment addBgPhotoFragment) {
            this.a = addBgPhotoFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public AddBgPhotoFragment_ViewBinding(AddBgPhotoFragment addBgPhotoFragment, View view) {
        this.a = addBgPhotoFragment;
        addBgPhotoFragment.tvLocalPhoto = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_local_photo, "field 'tvLocalPhoto'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_local_photo, "field 'llLocalPhoto' and method 'onClick'");
        addBgPhotoFragment.llLocalPhoto = (LinearLayout) Utils.castView(findRequiredView, R.id.ll_local_photo, "field 'llLocalPhoto'", LinearLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, addBgPhotoFragment));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_net_photo, "field 'tvNetPhoto' and method 'onClick'");
        addBgPhotoFragment.tvNetPhoto = (TextView) Utils.castView(findRequiredView2, R.id.tv_net_photo, "field 'tvNetPhoto'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, addBgPhotoFragment));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_net_material_help, "field 'tvNetMaterialHelp' and method 'onClick'");
        addBgPhotoFragment.tvNetMaterialHelp = (TextView) Utils.castView(findRequiredView3, R.id.tv_net_material_help, "field 'tvNetMaterialHelp'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, addBgPhotoFragment));
        addBgPhotoFragment.flLocalPhoto = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_local_photo, "field 'flLocalPhoto'", FrameLayout.class);
        addBgPhotoFragment.rvLocalPhoto = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_local_photo, "field 'rvLocalPhoto'", RecyclerView.class);
        addBgPhotoFragment.rvAlbumItems = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_album_items, "field 'rvAlbumItems'", RecyclerView.class);
        addBgPhotoFragment.rlRootLayoutAlbumItems = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_root_layout_album_items, "field 'rlRootLayoutAlbumItems'", RelativeLayout.class);
        addBgPhotoFragment.flNetPhoto = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_net_photo, "field 'flNetPhoto'", FrameLayout.class);
        addBgPhotoFragment.rvNetPhoto = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_net_photo, "field 'rvNetPhoto'", RecyclerView.class);
        addBgPhotoFragment.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        addBgPhotoFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
        addBgPhotoFragment.ivFold = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_fold, "field 'ivFold'", ImageView.class);
        addBgPhotoFragment.ivZkSq = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_zk_sq, "field 'ivZkSq'", ImageView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_photo_all_img, "field 'tvPhotoAllImg' and method 'onClick'");
        addBgPhotoFragment.tvPhotoAllImg = (TextView) Utils.castView(findRequiredView4, R.id.tv_photo_all_img, "field 'tvPhotoAllImg'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, addBgPhotoFragment));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_photo_all_video, "field 'tvPhotoAllVideo' and method 'onClick'");
        addBgPhotoFragment.tvPhotoAllVideo = (TextView) Utils.castView(findRequiredView5, R.id.tv_photo_all_video, "field 'tvPhotoAllVideo'", TextView.class);
        this.f150f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, addBgPhotoFragment));
        addBgPhotoFragment.rvLocalPhotoImg = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_local_photo_img, "field 'rvLocalPhotoImg'", RecyclerView.class);
        addBgPhotoFragment.rvLocalPhotoVideo = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_local_photo_video, "field 'rvLocalPhotoVideo'", RecyclerView.class);
        addBgPhotoFragment.llLoadingLocal = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_loading_local, "field 'llLoadingLocal'", LinearLayout.class);
        View findRequiredView6 = Utils.findRequiredView(view, R.id.ll_local_photo_wj, "field 'llLocalPhotoWj' and method 'onClick'");
        addBgPhotoFragment.llLocalPhotoWj = (LinearLayout) Utils.castView(findRequiredView6, R.id.ll_local_photo_wj, "field 'llLocalPhotoWj'", LinearLayout.class);
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, addBgPhotoFragment));
        addBgPhotoFragment.llXcSel = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_xc_sel, "field 'llXcSel'", LinearLayout.class);
        addBgPhotoFragment.viewXcLine = Utils.findRequiredView(view, R.id.view_xc_line, "field 'viewXcLine'");
        View findRequiredView7 = Utils.findRequiredView(view, R.id.ll_local_photo_xc, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, addBgPhotoFragment));
    }

    @CallSuper
    public void unbind() {
        AddBgPhotoFragment addBgPhotoFragment = this.a;
        if (addBgPhotoFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addBgPhotoFragment.tvLocalPhoto = null;
        addBgPhotoFragment.llLocalPhoto = null;
        addBgPhotoFragment.tvNetPhoto = null;
        addBgPhotoFragment.tvNetMaterialHelp = null;
        addBgPhotoFragment.flLocalPhoto = null;
        addBgPhotoFragment.rvLocalPhoto = null;
        addBgPhotoFragment.rvAlbumItems = null;
        addBgPhotoFragment.rlRootLayoutAlbumItems = null;
        addBgPhotoFragment.flNetPhoto = null;
        addBgPhotoFragment.rvNetPhoto = null;
        addBgPhotoFragment.ivLoading = null;
        addBgPhotoFragment.smartRefreshLayout = null;
        addBgPhotoFragment.ivFold = null;
        addBgPhotoFragment.ivZkSq = null;
        addBgPhotoFragment.tvPhotoAllImg = null;
        addBgPhotoFragment.tvPhotoAllVideo = null;
        addBgPhotoFragment.rvLocalPhotoImg = null;
        addBgPhotoFragment.rvLocalPhotoVideo = null;
        addBgPhotoFragment.llLoadingLocal = null;
        addBgPhotoFragment.llLocalPhotoWj = null;
        addBgPhotoFragment.llXcSel = null;
        addBgPhotoFragment.viewXcLine = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f150f.setOnClickListener(null);
        this.f150f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
    }
}
