package com.yunke.module_base.view.fragment;
public abstract class ViewModelFragment extends nn {
    private boolean isLoadData;
    private boolean isVisibleToUser;
    private com.yunke.module_base.view.dialog.MessageDialog mMessageDialog;
    private com.yunke.module_base.vm.BaseViewModel mViewModel;

    public ViewModelFragment()
    {
        this.isLoadData = 1;
        return;
    }

    public static synthetic kotlin.Unit g(com.yunke.module_base.view.fragment.ViewModelFragment p0, String p1)
    {
        return com.yunke.module_base.view.fragment.ViewModelFragment.setLiveDataListener$lambda$2(p0, p1);
    }

    private final Class getTClass()
    {
        int v2_6 = this.getClass().getGenericSuperclass();
        v2_6.getClass();
        int v2_7 = ((reflect.ParameterizedType) v2_6);
        if (v2_7.getActualTypeArguments().length <= 1) {
            return 0;
        } else {
            int v2_4 = v2_7.getActualTypeArguments()[1];
            v2_4.getClass();
            return ((Class) v2_4);
        }
    }

    public static synthetic kotlin.Unit h(com.yunke.module_base.view.fragment.ViewModelFragment p0, com.yunke.module_base.view.activity.bean.TipMsgBean p1)
    {
        return com.yunke.module_base.view.fragment.ViewModelFragment.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit i(com.yunke.module_base.view.fragment.ViewModelFragment p0, String p1)
    {
        return com.yunke.module_base.view.fragment.ViewModelFragment.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit j(com.yunke.module_base.view.fragment.ViewModelFragment p0, String p1)
    {
        return com.yunke.module_base.view.fragment.ViewModelFragment.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void onLoadData()
    {
        if (this.isVisibleToUser()) {
            this.onLoadData2();
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.module_base.view.fragment.ViewModelFragment p0, String p1)
    {
        p0.showLoading(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.module_base.view.fragment.ViewModelFragment p0, String p1)
    {
        p0.dismissLoading();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.module_base.view.fragment.ViewModelFragment p1, String p2)
    {
        if (p2 != null) {
            com.yunke.module_base.util.ToastUtils.INSTANCE.show(p1.getMContext(), p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.module_base.view.fragment.ViewModelFragment p3, com.yunke.module_base.view.activity.bean.TipMsgBean p4)
    {
        if (p4 != null) {
            com.yunke.module_base.view.dialog.MessageDialog v0_0 = p3.mMessageDialog;
            if ((v0_0 != null) && (!v0_0.isShowing())) {
                com.yunke.module_base.view.dialog.MessageDialog v0_5 = p3.mMessageDialog;
                if (v0_5 != null) {
                    com.yunke.module_base.view.dialog.MessageDialog v0_6 = v0_5.onShow();
                    if (v0_6 != null) {
                        com.yunke.module_base.view.dialog.MessageDialog v0_1 = v0_6.setContent(p4.getContent());
                        if (v0_1 != null) {
                            com.yunke.module_base.view.dialog.MessageDialog v0_2 = v0_1.setCancel(p4.getCancel());
                            if (v0_2 != null) {
                                String v1_2 = p4.getTitle();
                                if (v1_2 == null) {
                                    v1_2 = p3.getMContext().getString(com.yunke.lib_common.R$string.tip_title);
                                    v1_2.getClass();
                                }
                                com.yunke.module_base.view.dialog.MessageDialog v0_3 = v0_2.setTitle(v1_2);
                                if (v0_3 != null) {
                                    String v4_1 = p4.getConfirm();
                                    if (v4_1 == null) {
                                        v4_1 = p3.getMContext().getString(com.yunke.lib_common.R$string.confirm);
                                        v4_1.getClass();
                                    }
                                    v0_3.setConfirm(v4_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public boolean isLoadData()
    {
        return this.isLoadData;
    }

    public boolean isVisibleToUser()
    {
        return this.isVisibleToUser;
    }

    public abstract void loadData();

    public void onActivityCreated(android.os.Bundle p2)
    {
        super.onActivityCreated(p2);
        this.mMessageDialog = new com.yunke.module_base.view.dialog.MessageDialog(this.getMContext());
        this.setLiveDataListener();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        com.yunke.module_base.vm.BaseViewModel v2_1 = this.getTClass();
        if (v2_1 != null) {
            this.mViewModel = ((com.yunke.module_base.vm.BaseViewModel) new androidx.lifecycle.ViewModelProvider(this).get(v2_1));
        }
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        com.yunke.module_base.view.dialog.MessageDialog v0_0 = this.mMessageDialog;
        if ((v0_0 != null) && (v0_0.isShowing() == 1)) {
            com.yunke.module_base.view.dialog.MessageDialog v0_3 = this.mMessageDialog;
            if (v0_3 != null) {
                v0_3.dismiss();
            }
        }
        this.mMessageDialog = 0;
        return;
    }

    public void onLoadData2()
    {
        if (this.isLoadData()) {
            int v0_2 = this.viewModel();
            if (v0_2 != 0) {
                kotlinx.coroutines.CoroutineScope v1 = androidx.lifecycle.ViewModelKt.getViewModelScope(v0_2);
                if (v1 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(v1, 0, 0, new com.yunke.module_base.view.fragment.ViewModelFragment$onLoadData2$1(this, 0), 3, 0);
                }
            }
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.onLoadData();
        return;
    }

    public void refreshNetwork()
    {
        this.loadData();
        return;
    }

    public void setLiveDataListener()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.viewModel();
        if (v0_0 != null) {
            androidx.lifecycle.MutableLiveData v0_6 = v0_0.getShowLoading();
            if (v0_6 != null) {
                v0_6.observe(this, new com.yunke.module_base.view.fragment.ViewModelFragment$sam$androidx_lifecycle_Observer$0(new by4(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = this.viewModel();
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.getDismissLoading();
            if (v0_2 != null) {
                v0_2.observe(this, new com.yunke.module_base.view.fragment.ViewModelFragment$sam$androidx_lifecycle_Observer$0(new by4(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_3 = this.viewModel();
        if (v0_3 != null) {
            androidx.lifecycle.MutableLiveData v0_4 = v0_3.getToastLd();
            if (v0_4 != null) {
                v0_4.observe(this, new com.yunke.module_base.view.fragment.ViewModelFragment$sam$androidx_lifecycle_Observer$0(new by4(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = this.viewModel();
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.getTipMsgLd();
            if (v0_7 != null) {
                v0_7.observe(this, new com.yunke.module_base.view.fragment.ViewModelFragment$sam$androidx_lifecycle_Observer$0(new by4(this, 3)));
            }
        }
        return;
    }

    public void setLoadData(boolean p1)
    {
        this.isLoadData = p1;
        return;
    }

    public void setUserVisibleHint(boolean p1)
    {
        super.setUserVisibleHint(p1);
        this.setVisibleToUser(p1);
        if (this.viewBinding() != null) {
            this.onLoadData();
        }
        return;
    }

    public void setVisibleToUser(boolean p1)
    {
        this.isVisibleToUser = p1;
        return;
    }

    public com.yunke.module_base.vm.BaseViewModel viewModel()
    {
        return this.mViewModel;
    }
}
