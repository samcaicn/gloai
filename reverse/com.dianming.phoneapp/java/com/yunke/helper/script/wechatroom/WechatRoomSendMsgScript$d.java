package com.yunke.helper.script.wechatroom;
final class WechatRoomSendMsgScript$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript e;
    int f;

    WechatRoomSendMsgScript$d(com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript.e(this.e, 0, 0, this);
    }
}
