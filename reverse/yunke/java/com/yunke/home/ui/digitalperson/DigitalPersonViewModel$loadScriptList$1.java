package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$loadScriptList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Integer $selectId;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$loadScriptList$1(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p1, Integer p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$selectId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$loadScriptList$1(this.this$0, this.$selectId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$loadScriptList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        java.util.List v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p9);
                com.yunke.home.ui.digitalperson.DigitalPersonViewModel v9_14 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                com.android.lib.base.data.Resource v1_1 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.b(this.this$0);
                this.label = 1;
                p9 = v9_14.e(0, v1_1, 50, this);
                if (p9 != v0_0) {
                    java.util.List v0_1 = ((com.yunke.home.model.response.HBScriptListData) p9).getList();
                    com.android.lib.base.data.Resource v1_3 = this.$selectId;
                    if ((v1_3 != null) && (v0_1 != null)) {
                        java.util.Iterator v4_1 = v0_1.iterator();
                        while (v4_1.hasNext()) {
                            com.yunke.home.model.response.HBScriptInfo v5_3 = ((com.yunke.home.model.response.HBScriptInfo) v4_1.next());
                            int v6 = v5_3.getId();
                            if (v1_3 != null) {
                                if (v6 == v1_3.intValue()) {
                                    v5_3.setSelected(1);
                                }
                            } else {
                            }
                        }
                    }
                    Boolean v2_1;
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel.f(this.this$0).setValue(d4.a.a(((com.yunke.home.model.response.HBScriptListData) p9).getHas_more()));
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel v9_6 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.j(this.this$0);
                    if (v0_1 != null) {
                        v2_1 = v0_1;
                    } else {
                        v2_1 = kotlin.collections.o.j();
                    }
                    v9_6.setValue(com.android.lib.base.data.Resource.Companion.success(v2_1));
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel v9_7 = this.this$0;
                    if (v0_1 == null) {
                        v0_1 = kotlin.collections.o.j();
                    }
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel.a(v9_7, v0_1);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v8_1 = new IllegalStateException;
                    v8_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_1;
                } else {
                    kotlin.e.b(p9);
                }
            }
        } catch (com.yunke.home.ui.digitalperson.DigitalPersonViewModel v9_9) {
            Boolean v2_2 = new Object[0];
            timber.log.Timber.a.t(v9_9, "Error loading script list", v2_2);
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel.j(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v9_9));
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel.f(this.this$0).setValue(d4.a.a(0));
        } catch (com.yunke.home.ui.digitalperson.DigitalPersonViewModel v9_13) {
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel.o(this.this$0, 0);
            throw v9_13;
        }
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.o(this.this$0, 0);
        return kotlin.l.a;
    }
}
