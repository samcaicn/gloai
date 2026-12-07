package com.yunke.rpa.data;
final class RoomInfoRepository$getLiveRoomId$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.UploadUserDataRequest $request;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$getLiveRoomId$2(com.yunke.rpa.data.h p1, com.yunke.rpa.model.UploadUserDataRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$request = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2 v0_1 = new com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2(this.this$0, this.$request, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p16)
    {
        Object v0_4;
        String v1_1;
        Object v0_8;
        Object v9 = kotlin.coroutines.intrinsics.a.e();
        Object v0_2 = this.label;
        try {
            if (v0_2 == null) {
                kotlin.e.b(p16);
                kotlinx.coroutines.flow.d v14_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                try {
                    com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2$result$2 v5_1 = new com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2$result$2(this.this$0, this.$request, 0);
                    this.L$0 = v14_1;
                    this.label = 1;
                    v0_4 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallRetryNullable$default(3, 1000, 0, com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2$result$1.INSTANCE, v5_1, this, 4, 0);
                } catch (Object v0_5) {
                    v1_1 = v14_1;
                    Object v0_14 = v0_5.getMessage();
                    Object[] v3_2 = new StringBuilder();
                    v3_2.append("请求失败: ");
                    v3_2.append(v0_14);
                    Object[] v3_4 = new Object[0];
                    timber.log.Timber.a.r(v3_2.toString(), v3_4);
                    this.L$0 = 0;
                    this.label = 4;
                    if (v1_1.emit(0, this) == v9) {
                        return v9;
                    }
                }
                if (v0_4 != v9) {
                    v1_1 = v14_1;
                    Object v0_7 = ((String) v0_4);
                    if (v0_7 == null) {
                        v0_8 = 0;
                        if (v0_8 == null) {
                            this.L$0 = v1_1;
                            this.label = 3;
                            if (v1_1.emit(0, this) == v9) {
                                return v9;
                            }
                        }
                    } else {
                        Object v0_9 = v0_7.toString();
                        this.L$0 = v1_1;
                        this.label = 2;
                        if (v1_1.emit(v0_9, this) != v9) {
                            v0_8 = kotlin.l.a;
                        } else {
                            return v9;
                        }
                    }
                }
            } else {
                if (v0_2 == 1) {
                    v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p16);
                    v0_4 = p16;
                } else {
                    if (v0_2 == 2) {
                        v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                        kotlin.e.b(p16);
                    } else {
                        if (v0_2 == 3) {
                            v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                            kotlin.e.b(p16);
                        } else {
                            if (v0_2 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.e.b(p16);
                            }
                        }
                    }
                }
            }
        } catch (Object v0_5) {
        }
        return kotlin.l.a;
    }
}
