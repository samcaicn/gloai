package com.yunke.home.ui.liveStream.interaction;
final class BindRoomViewModel$parseKsRoomInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $link;
    int label;
    final synthetic com.yunke.home.ui.liveStream.interaction.BindRoomViewModel this$0;

    public BindRoomViewModel$parseKsRoomInfo$1(com.yunke.home.ui.liveStream.interaction.BindRoomViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$link = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.interaction.BindRoomViewModel$parseKsRoomInfo$1(this.this$0, this.$link, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.interaction.BindRoomViewModel$parseKsRoomInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_11 = com.yunke.home.ui.liveStream.interaction.BindRoomViewModel.a(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_0 = this.$link;
                this.label = 1;
                p5 = v5_11.g0(v1_0, this);
                if (p5 != v0_0) {
                    if (((String) p5) != null) {
                        if (((String) p5).length() != 0) {
                            com.android.lib.base.data.Resource$Companion v1_4 = com.yunke.home.ui.liveStream.interaction.BindRoomViewModel.a(this.this$0);
                            this.label = 2;
                            p5 = v1_4.h0(((String) p5), this);
                            if (p5 != v0_0) {
                                if (((String) p5) != null) {
                                    if (((String) p5).length() != 0) {
                                        androidx.lifecycle.MutableLiveData v0_7 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
                                        com.android.lib.base.data.Resource$Companion v1_8 = com.yunke.api.live.model.LivePlatform.KS.getNameStr();
                                        String v2_2 = new StringBuilder();
                                        v2_2.append("home_live_platform_link_");
                                        v2_2.append(v1_8);
                                        v0_7.putString(v2_2.toString(), this.$link);
                                        com.yunke.home.ui.liveStream.interaction.BindRoomViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((String) p5)));
                                    } else {
                                    }
                                }
                                com.yunke.home.ui.liveStream.interaction.BindRoomViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new Exception()));
                                this = kotlin.l.a;
                                return this;
                            } else {
                                return v0_0;
                            }
                        } else {
                        }
                    }
                    com.yunke.home.ui.liveStream.interaction.BindRoomViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new Exception()));
                    return kotlin.l.a;
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p5);
                } else {
                    if (v1_1 != 2) {
                        kotlin.l v4_2 = new IllegalStateException;
                        v4_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v4_2;
                    } else {
                        kotlin.e.b(p5);
                    }
                }
            }
        } catch (com.android.lib.base.data.Resource v5_10) {
            com.yunke.home.ui.liveStream.interaction.BindRoomViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_10));
        }
        return kotlin.l.a;
    }
}
