package com.yunke.helper.script.sendprivatemsg;
public final class SendPrivateMsgUtil$processMessage$2 extends com.yunke.net.a {
    final synthetic boolean a;
    final synthetic com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d b;
    final synthetic boolean c;

    SendPrivateMsgUtil$processMessage$2(boolean p1, com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d p2, boolean p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p14)
    {
        if (this.a) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.L(this.b.j());
        }
        if (this.c) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.L(this.b.i());
        }
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.C(v1, this.b.j(), this.b.i(), this.b.g(), this.b.h(), 0, 0, this.b.j(), this.b.i(), 48, 0);
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.d(v1);
        com.yunke.util.j.a("NewMessageReceiver-----", "接口失败2，已加入失败缓存");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p13, Throwable p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "t");
        if (this.a) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.L(this.b.j());
        }
        if (this.c) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.L(this.b.i());
        }
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v0_1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.C(v0_1, this.b.j(), this.b.i(), this.b.g(), this.b.h(), 0, 0, this.b.j(), this.b.i(), 48, 0);
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.d(v0_1);
        com.yunke.util.j.a("NewMessageReceiver-----", "接口失败3，已加入失败缓存");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p14)
    {
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v0_0 = "NewMessageReceiver-----";
        if ((p14 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p14.getCode(), "10000")) || (p14.getData() == null))) {
            if (this.a) {
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.L(this.b.j());
            }
            if (this.c) {
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.L(this.b.i());
            }
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.C(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, this.b.j(), this.b.i(), this.b.g(), this.b.h(), 0, 0, this.b.j(), this.b.i(), 48, 0);
            com.yunke.util.j.a("NewMessageReceiver-----", "接口失败，已加入失败缓存");
        } else {
            String v1_17 = com.yunke.util.GsonUtils.a.d(p14);
            String v2_10 = new StringBuilder();
            v2_10.append("接口获取---");
            v2_10.append(v1_17);
            com.yunke.util.j.a("NewMessageReceiver-----", v2_10.toString());
            if ((this.a) && (((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getUser() != null)) {
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.e(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, this.b.j(), ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getUser());
            }
            if ((this.c) && (((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getFriend() != null)) {
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.e(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, this.b.i(), ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getFriend());
            }
            String v8_0;
            String v1_0 = this.b.j();
            String v2_1 = this.b.i();
            String v4_0 = "";
            if ((!this.a) || (((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getUser() == null)) {
                v8_0 = "";
            } else {
                java.util.concurrent.ConcurrentHashMap v3_6 = ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getUser();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6);
                java.util.concurrent.ConcurrentHashMap v3_7 = v3_6.getWxAlias();
                if (v3_7 != null) {
                    if (v3_7.length() != 0) {
                        String v1_3 = ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getUser();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                        v1_0 = v1_3.getWxAlias();
                        if (this.a) {
                            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.j().remove(this.b.j());
                        }
                    } else {
                    }
                }
                java.util.concurrent.ConcurrentHashMap v3_14 = ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getUser();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_14);
                java.util.concurrent.ConcurrentHashMap v3_15 = v3_14.getWxNickname();
                if (v3_15 == null) {
                } else {
                    if (v3_15.length() != 0) {
                        java.util.concurrent.ConcurrentHashMap v3_19 = ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getUser();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_19);
                        v8_0 = v3_19.getWxNickname();
                    } else {
                    }
                }
            }
            if ((this.c) && (((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getFriend() != null)) {
                java.util.concurrent.ConcurrentHashMap v3_27 = ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getFriend();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_27);
                java.util.concurrent.ConcurrentHashMap v3_28 = v3_27.getWxAlias();
                if (v3_28 != null) {
                    if (v3_28.length() != 0) {
                        String v2_4 = ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getFriend();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
                        v2_1 = v2_4.getWxAlias();
                        if (this.c) {
                            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.j().remove(this.b.i());
                        }
                    } else {
                    }
                }
                java.util.concurrent.ConcurrentHashMap v3_35 = ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getFriend();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_35);
                java.util.concurrent.ConcurrentHashMap v3_36 = v3_35.getWxNickname();
                if (v3_36 != null) {
                    if (v3_36.length() != 0) {
                        com.yunke.repository.model.WechatInfoReceiverItemModel v14_7 = ((com.yunke.repository.model.WechatInfoReceiverModel) p14.getData()).getFriend();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v14_7);
                        v4_0 = v14_7.getWxNickname();
                    } else {
                    }
                }
            }
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.B(v1_0, v2_1, this.b.g(), this.b.h(), v4_0, v8_0, this.b.j(), this.b.i());
        }
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.d(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
