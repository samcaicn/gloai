package com.bytedance.android.live.textmessage.model;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.message.model.ey;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: XgGoodsOrderTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class aa extends b<ey> {
    private boolean a;
    private h h;

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    public aa(ey eyVar) {
        super(eyVar);
        this.a = false;
        this.h = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        Context context;
        if (this.b == 0 || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        if (this.h != null && ((ey) ZeusTransformUtils.preCheckCast(this.b, ey.class, "com.byted.broadcast.lite")).a() != null && TextUtils.equals(this.h.getId(), ((ey) ZeusTransformUtils.preCheckCast(this.b, ey.class, "com.byted.broadcast.lite")).a().getId()) && ((ey) ZeusTransformUtils.preCheckCast(this.b, ey.class, "com.byted.broadcast.lite")).b() != null) {
            com.bytedance.android.livesdk.ak.a.a().a(new a(((ey) ZeusTransformUtils.preCheckCast(this.b, ey.class, "com.byted.broadcast.lite")).b().d));
        }
        User a2 = ((ey) ZeusTransformUtils.preCheckCast(this.b, ey.class, "com.byted.broadcast.lite")).a();
        ey.a b = ((ey) ZeusTransformUtils.preCheckCast(this.b, ey.class, "com.byted.broadcast.lite")).b();
        String nickName = a2 != null ? a2.getNickName() : null;
        String valueOf = b != null ? String.valueOf(b.a) : null;
        if (TextUtils.isEmpty(nickName) || TextUtils.isEmpty(valueOf)) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nickName + context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_order_notice_suffix, "string", "ttlive_order_notice_suffix"), valueOf));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(k())), 0, nickName.length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(l())), nickName.length(), nickName.length() + 6, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(k())), nickName.length() + 6, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public int k() {
        if (this.h == null || ((ey) ZeusTransformUtils.preCheckCast(this.b, ey.class, "com.byted.broadcast.lite")).a() == null) {
            return 0;
        }
        if (this.a) {
            return ZeusTransformUtils.mapRes(R.color.ttlive_room_message_color_level_2, "color", "ttlive_room_message_color_level_2");
        }
        return ZeusTransformUtils.mapRes(R.color.ttlive_room_message_color_level_2, "color", "ttlive_room_message_color_level_2");
    }

    public int l() {
        if (this.a) {
            return ZeusTransformUtils.mapRes(R.color.ttlive_room_message_color_level_1, "color", "ttlive_room_message_color_level_1");
        }
        return ZeusTransformUtils.mapRes(R.color.ttlive_room_message_color_level_1, "color", "ttlive_room_message_color_level_1");
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((ey) ZeusTransformUtils.preCheckCast(this.b, ey.class, "com.byted.broadcast.lite")).a();
    }

    /* compiled from: XgGoodsOrderTextMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        public String a;

        a(String str) {
            this.a = str;
        }
    }
}
