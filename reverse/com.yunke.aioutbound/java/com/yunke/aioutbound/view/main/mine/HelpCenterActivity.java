package com.yunke.aioutbound.view.main.mine;
public final class HelpCenterActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private boolean isSync;

    public HelpCenterActivity()
    {
        this.isSync = 1;
        return;
    }

    private static final void initData$lambda$0(com.yunke.aioutbound.view.main.mine.HelpCenterActivity p0, android.view.View p1)
    {
        p0.saveQrCodeToGallery();
        return;
    }

    public static synthetic void o(com.yunke.aioutbound.view.main.mine.HelpCenterActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.HelpCenterActivity.initData$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.mine.HelpCenterActivity p0, java.util.ArrayList p1)
    {
        return com.yunke.aioutbound.view.main.mine.HelpCenterActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void saveQrCodeToGallery()
    {
        Throwable v1_3 = ((com.yunke.aioutbound.databinding.ActivityHelpCenterBinding) this.viewBinding());
        if (v1_3 != null) {
            Throwable v1_4 = v1_3.ivQrCode;
            if (v1_4 != null) {
                Throwable v1_0;
                Throwable v1_8 = v1_4.getDrawable();
                if (!(v1_8 instanceof android.graphics.drawable.BitmapDrawable)) {
                    v1_0 = 0;
                } else {
                    v1_0 = ((android.graphics.drawable.BitmapDrawable) v1_8);
                }
                if (v1_0 != null) {
                    Throwable v1_1 = v1_0.getBitmap();
                    String v4_0 = System.currentTimeMillis();
                    String v2_1 = new StringBuilder("wechat_customer_qr_");
                    v2_1.append(v4_0);
                    v2_1.append(".png");
                    com.yunke.module_base.util.ToastUtils v0_2 = v2_1.toString();
                    String v2_3 = new android.content.ContentValues();
                    v2_3.put("_display_name", v0_2);
                    v2_3.put("mime_type", "image/png");
                    com.yunke.module_base.util.ToastUtils v0_4 = android.os.Build$VERSION.SDK_INT;
                    if (v0_4 >= 29) {
                        v2_3.put("relative_path", android.os.Environment.DIRECTORY_PICTURES);
                        v2_3.put("is_pending", Integer.valueOf(1));
                    }
                    android.content.ContentResolver v6_3 = this.getContentResolver();
                    android.net.Uri v7_2 = v6_3.insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v2_3);
                    if (v7_2 == null) {
                        com.yunke.module_base.util.ToastUtils.INSTANCE.show(this.getContext(), this.getString(com.yunke.lib_common.R$string.save_qr_fail));
                    } else {
                        java.io.OutputStream v8 = v6_3.openOutputStream(v7_2);
                        if (v8 != null) {
                            try {
                                v1_1.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v8);
                            } catch (com.yunke.module_base.util.ToastUtils v0_6) {
                                try {
                                    throw v0_6;
                                } catch (Throwable v1_6) {
                                    kotlin.io.CloseableKt.closeFinally(v8, v0_6);
                                    throw v1_6;
                                }
                            }
                            kotlin.io.CloseableKt.closeFinally(v8, 0);
                        }
                        if (v0_4 >= 29) {
                            v2_3.clear();
                            v2_3.put("is_pending", Integer.valueOf(0));
                            v6_3.update(v7_2, v2_3, 0, 0);
                        }
                        com.yunke.module_base.util.ToastUtils.INSTANCE.show(this.getContext(), this.getString(com.yunke.lib_common.R$string.save_qr_success));
                        return;
                    }
                } else {
                }
            } else {
            }
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.mine.HelpCenterActivity p0, java.util.ArrayList p1)
    {
        kotlin.Unit v0_1 = p0.getMAdapter();
        p1.getClass();
        v0_1.setList(p1);
        return kotlin.Unit.INSTANCE;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.mine.HelpCenterAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityHelpCenterBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        android.widget.TextView v0_3 = this.getToolBarView();
        if (v0_3 != null) {
            t01 v1_4 = this.getString(com.yunke.lib_common.R$string.help_center);
            v1_4.getClass();
            v0_3.setTitleText(v1_4);
        }
        android.widget.TextView v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.view.main.mine.HelpCenterViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.loadData(this);
        }
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.databinding.ActivityHelpCenterBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.btnSaveQr;
            if (v0_6 != null) {
                v0_6.setOnClickListener(new t01(this, 6));
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((u34) p3));
        return;
    }

    public void onItemClick(android.view.View p7, int p8, u34 p9)
    {
        p7.getClass();
        p9.getClass();
        int v7_5 = p9.h();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_5, this.getString(com.yunke.lib_common.R$string.how_to_add_ai_call_scripts))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_5, this.getString(com.yunke.lib_common.R$string.how_to_create_ai_tasks))) {
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v7_5, this.getString(com.yunke.lib_common.R$string.sync_prompt))) && (this.isSync)) {
                    int v7_4 = ((com.yunke.aioutbound.view.main.mine.HelpCenterViewModel) this.viewModel());
                    if (v7_4 != 0) {
                        android.content.Context v8_5 = this.getContext();
                        v8_5.getClass();
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new lq1(v7_4, v8_5, 0), 2, 0);
                    }
                    this.isSync = 0;
                }
                return;
            } else {
                android.content.Context v6_1 = this.getContext();
                int v7_8 = new android.os.Bundle();
                v7_8.putString("type", p9.h());
                ee.z(v6_1, "/App/GuideActivity", v7_8, v6_1);
                return;
            }
        } else {
            android.content.Context v6_2 = this.getContext();
            int v7_10 = new android.os.Bundle();
            v7_10.putString("type", p9.h());
            ee.z(v6_2, "/App/GuideActivity", v7_10, v6_2);
            return;
        }
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.mine.HelpCenterViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(9, new bv0(this, 8)));
            }
        }
        return;
    }
}
