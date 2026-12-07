package com.yunke.aioutbound.view.clue;
public final class JingWebFragment extends com.yunke.module_base.view.fragment.ViewModelFragment {
    public boolean a;
    public jz1 b;

    public JingWebFragment()
    {
        this.a = 1;
        return;
    }

    public final void initData()
    {
        com.yunke.module_base.view.activity.web.WebSettingManage v0_1 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v0_1 != null) {
            com.yunke.module_base.view.activity.web.WebSettingManage v0_2 = v0_1.webView;
            if (v0_2 != null) {
                v0_2.setWebViewClient(new android.webkit.WebViewClient());
            }
        }
        int v4_3;
        android.webkit.WebViewClient v1_0 = this.getMContext();
        int v4_2 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v4_2 == 0) {
            v4_3 = 0;
        } else {
            v4_3 = v4_2.webView;
        }
        v4_3.getClass();
        com.yunke.module_base.view.activity.web.WebSettingManage.INSTANCE.init(v1_0, v4_3, new tg1(10));
        return;
    }

    public final boolean isVisibleToUser()
    {
        return this.a;
    }

    public final void k(int p4)
    {
        android.widget.ImageView v0_5 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.ImageView v0_7 = v0_5.webView;
            if (v0_7 != null) {
                v0_7.setVisibility(8);
            }
        }
        android.widget.ImageView v0_1 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.ImageView v0_2 = v0_1.emptyLayout;
            if (v0_2 != null) {
                v0_2.setVisibility(0);
            }
        }
        android.widget.ImageView v0_4 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.ImageView v0_6 = v0_4.ivWebBack;
            if (v0_6 != null) {
                v0_6.setVisibility(8);
            }
        }
        android.widget.ImageView v3_2 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v3_2 != null) {
            android.widget.ImageView v3_3 = v3_2.ivBtnquanyi;
            if (v3_3 != null) {
                v3_3.setImageResource(p4);
            }
        }
        return;
    }

    public final void loadData()
    {
        com.yunke.aioutbound.view.clue.JingWebViewModel v0_1 = ((com.yunke.aioutbound.view.clue.JingWebViewModel) this.viewModel());
        if (v0_1 != null) {
            int v7_2 = this.getMContext();
            v7_2.getClass();
            v0_1.setContext(v7_2);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new lz1(v0_1, "home", 0), 2, 0);
        }
        return;
    }

    public final void onAttach(android.content.Context p2)
    {
        p2.getClass();
        super.onAttach(p2);
        if ((p2 instanceof jz1)) {
            this.b = ((jz1) p2);
        }
        return;
    }

    public final void onDestroy()
    {
        android.webkit.WebView v0_1 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v0_1 != null) {
            android.webkit.WebView v0_2 = v0_1.webView;
            if (v0_2 != null) {
                v0_2.destroy();
            }
        }
        super.onDestroy();
        return;
    }

    public final void onPause()
    {
        super.onPause();
        android.webkit.WebView v0_2 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v0_2 != null) {
            android.webkit.WebView v0_3 = v0_2.webView;
            if (v0_3 != null) {
                v0_3.onPause();
            }
        }
        return;
    }

    public final void onResume()
    {
        super.onResume();
        android.webkit.WebView v0_2 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v0_2 != null) {
            android.webkit.WebView v0_3 = v0_2.webView;
            if (v0_3 != null) {
                v0_3.onResume();
            }
        }
        return;
    }

    public final void setListener()
    {
        android.widget.ImageView v0_1 = ((com.yunke.aioutbound.databinding.FragmentJingWebBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.ImageView v0_2 = v0_1.ivWebBack;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new t01(this, 9));
            }
        }
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.clue.JingWebViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(12, new bv0(this, 19)));
            }
        }
        return;
    }

    public final void setVisibleToUser(boolean p1)
    {
        this.a = p1;
        return;
    }
}
