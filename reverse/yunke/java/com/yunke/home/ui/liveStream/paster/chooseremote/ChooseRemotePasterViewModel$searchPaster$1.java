package com.yunke.home.ui.liveStream.paster.chooseremote;
final class ChooseRemotePasterViewModel$searchPaster$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $keyword;
    int label;
    final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel this$0;

    public ChooseRemotePasterViewModel$searchPaster$1(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$keyword = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$searchPaster$1(this.this$0, this.$keyword, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel$searchPaster$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p21)
    {
        com.android.lib.base.data.Resource v2_0;
        com.android.lib.base.utils.common.SingleLiveData v0_2 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource v2_2 = this.label;
        try {
            if (v2_2 == null) {
                kotlin.e.b(p21);
                com.android.lib.base.data.Resource v2_11 = com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel.b(this.this$0);
                com.yunke.home.model.db.table.PasterLayerGroupEntity v4_0 = this.$keyword;
                this.label = 1;
                v2_0 = v2_11.p(v4_0, this);
                if (v2_0 != v0_2) {
                    com.android.lib.base.utils.common.SingleLiveData v0_3 = this.this$0;
                    com.android.lib.base.data.Resource v2_1 = ((java.util.List) v2_0);
                    if (!v2_1.isEmpty()) {
                        java.util.ArrayList v3_2 = new java.util.ArrayList(kotlin.collections.p.t(v2_1, 10));
                        com.android.lib.base.data.Resource v2_3 = v2_1.iterator();
                        while (v2_3.hasNext()) {
                            com.yunke.home.model.db.table.PasterLayerGroupEntity v4_5 = ((com.yunke.home.model.db.table.PasterLayerGroupEntity) v2_3.next());
                            v3_2.add(new com.yunke.home.model.vo.TreeGroupVO(String.valueOf(v4_5.getId()), v4_5.getGroupName(), 1, 0, 1, 0, 0, 0, 0, 128, 0));
                        }
                        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel.e(v0_3).setValue(com.android.lib.base.data.Resource.Companion.success(v3_2));
                    } else {
                        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel.e(v0_3).setValue(com.android.lib.base.data.Resource.Companion.noData());
                        return kotlin.l.a;
                    }
                } else {
                    return v0_2;
                }
            } else {
                if (v2_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(p21);
                    v2_0 = p21;
                }
            }
        } catch (com.android.lib.base.utils.common.SingleLiveData v0_7) {
            java.util.ArrayList v3_5 = new Object[0];
            timber.log.Timber.a.f(v0_7, "搜索贴片失败", v3_5);
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_7));
        }
        return kotlin.l.a;
    }
}
