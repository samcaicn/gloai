package com.yunke.home.ui.liveStream.shopcar.hbxgoods;
final class HBXGoodsChooseViewModel$load$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel this$0;

    public HBXGoodsChooseViewModel$load$1(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel$load$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel$load$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p8);
                androidx.lifecycle.MutableLiveData v8_1 = com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.c(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_1 = com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.b(this.this$0);
                this.label = 1;
                p8 = v8_1.g(v1_1, 20, this);
                if (p8 != v0_0) {
                    com.android.lib.base.data.Resource v0_1 = ((com.yunke.home.model.response.HBOpenGoodsListData) p8).items();
                    if (com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.b(this.this$0) != 1) {
                        com.android.lib.base.data.Resource$Companion v1_5 = this.this$0;
                        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.f(v1_5, (com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.a(v1_5) + v0_1.size()));
                    } else {
                        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.f(this.this$0, v0_1.size());
                    }
                    androidx.lifecycle.MutableLiveData v8_7;
                    androidx.lifecycle.MutableLiveData v8_4 = ((com.yunke.home.model.response.HBOpenGoodsListData) p8).getCount();
                    if (v8_4 == null) {
                        if (v0_1.size() < 20) {
                            v8_7 = 0;
                        } else {
                            v8_7 = 1;
                        }
                    } else {
                        if (com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.a(this.this$0) >= v8_4.intValue()) {
                        }
                    }
                    com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.d(this.this$0).setValue(d4.a.a(v8_7));
                    if (v8_7 != null) {
                        androidx.lifecycle.MutableLiveData v8_8 = this.this$0;
                        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.h(v8_8, (com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.b(v8_8) + 1));
                    }
                    com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_1));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v7_1 = new IllegalStateException;
                    v7_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_1;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v8_11) {
            Boolean v2_2 = new Object[0];
            timber.log.Timber.a.t(v8_11, "listOpenGoods failed", v2_2);
            com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v8_11));
        } catch (androidx.lifecycle.MutableLiveData v8_14) {
            com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.g(this.this$0, 0);
            throw v8_14;
        }
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.g(this.this$0, 0);
        return kotlin.l.a;
    }
}
