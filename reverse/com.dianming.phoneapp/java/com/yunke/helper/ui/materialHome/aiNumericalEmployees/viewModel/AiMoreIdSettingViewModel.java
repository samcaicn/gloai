package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiMoreIdSettingViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int c = 8;
    private final androidx.lifecycle.MutableLiveData b;

    static AiMoreIdSettingViewModel()
    {
        return;
    }

    public AiMoreIdSettingViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    private final varargs java.util.List e(String[] p12)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1 = p12.length;
        int v3 = 0;
        while (v3 < v1) {
            java.util.List v4_1 = p12[v3];
            int v6_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "mContext");
            java.util.List v4_0 = com.yunke.repository.db.AppDB.Companion.get(v6_1).getAppInstanceDao().getAccountsByCategory(v4_1);
            if (v4_0 != null) {
                int v5_2 = v4_0.size();
                int v6_0 = 0;
                while (v6_0 < v5_2) {
                    if (((com.yunke.repository.db.table.AppInstanceModel) v4_0.get(v6_0)).getErrorType() <= 0) {
                        int v9_0 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_0, "mContext");
                        com.yunke.repository.db.AppDB.Companion.get(v9_0).getAppInstanceDao().updateSelectById(((com.yunke.repository.db.table.AppInstanceModel) v4_0.get(v6_0)).getId(), 1);
                    }
                    v6_0++;
                }
            }
            v3++;
        }
        return v0_1;
    }

    public final varargs java.util.List a(String[] p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "categories");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        int v1 = p11.length;
        int v3 = 0;
        while (v3 < v1) {
            String v8_0;
            boolean v4_22 = p11[v3];
            int v5_3 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAppInstanceDao().getAccountsByCategory(v4_22);
            int v6_3 = new com.yunke.repository.db.table.AppInstanceModel();
            v6_3.setCategoryName(v4_22);
            v6_3.setIndex(-1);
            if ((v5_3 != 0) && (!v5_3.isEmpty())) {
                int v7_2 = v5_3.iterator();
                v8_0 = 0;
                while (v7_2.hasNext()) {
                    if (((com.yunke.repository.db.table.AppInstanceModel) v7_2.next()).getSelect()) {
                        v8_0++;
                        if (v8_0 < null) {
                            kotlin.collections.CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            } else {
                v8_0 = 0;
            }
            v6_3.setErrorType(v8_0);
            v0_2.add(v6_3);
            if (v5_3 == 0) {
                int v5_5 = new com.yunke.repository.db.table.AppInstanceModel();
                v5_5.setCategoryName(v4_22);
                v5_5.setIndex(1);
                int v6_0 = 4;
                if (!kotlin.jvm.internal.Intrinsics.areEqual("微信", v5_5.getCategoryName())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("抖音", v5_5.getCategoryName())) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual("小红书", v5_5.getCategoryName())) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual("快手", v5_5.getCategoryName())) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual("企业微信", v5_5.getCategoryName())) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual("TikTok", v5_5.getCategoryName())) {
                                        if (com.yunke.helper.util.g.G("com.zhiliaoapp.musically")) {
                                            v6_0 = 3;
                                        }
                                        v5_5.setErrorType(v6_0);
                                    }
                                } else {
                                    if (com.yunke.helper.util.g.G("com.tencent.wework")) {
                                        v6_0 = 3;
                                    }
                                    v5_5.setErrorType(v6_0);
                                }
                            } else {
                                if (com.yunke.helper.util.g.G("com.smile.gifmaker")) {
                                    v6_0 = 3;
                                }
                                v5_5.setErrorType(v6_0);
                            }
                        } else {
                            if (com.yunke.helper.util.g.G("com.xingin.xhs")) {
                                v6_0 = 3;
                            }
                            v5_5.setErrorType(v6_0);
                        }
                    } else {
                        if (com.yunke.helper.util.g.G("com.ss.android.ugc.aweme")) {
                            v6_0 = 3;
                        }
                        v5_5.setErrorType(v6_0);
                    }
                } else {
                    if (com.yunke.helper.util.g.G("com.tencent.mm")) {
                        v6_0 = 3;
                    }
                    v5_5.setErrorType(v6_0);
                }
                v0_2.add(v5_5);
            } else {
                if (v5_3.isEmpty()) {
                    v5_3 = 0;
                }
                if (v5_3 == 0) {
                } else {
                    v0_2.addAll(v5_3);
                }
            }
            v3++;
        }
        return v0_2;
    }

    public final void b()
    {
        String v3 = "小红书";
        this.b.setValue(this.a(new String[] {"微信", "企业微信"})));
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.b;
    }

    public final void d()
    {
        String v2 = "小红书";
        this.e(new String[] {"微信", "企业微信"}));
        return;
    }
}
