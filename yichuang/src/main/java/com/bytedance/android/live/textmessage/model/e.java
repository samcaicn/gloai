package com.bytedance.android.live.textmessage.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.textmessage.util.TextMessageConfig;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.am;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.u;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: CommentImageTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends b<u> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return true;
    }

    public e(u uVar) {
        super(uVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return z.b(((u) ZeusTransformUtils.preCheckCast(this.b, u.class, "com.byted.broadcast.lite")).a(), "", " ", a(b.c.NORMAL), b(b.c.NORMAL), false);
    }

    public void a(TextView textView, Room room, b.InterfaceC0062b interfaceC0062b) {
        b.InterfaceC0062b interfaceC0062b2 = (b.InterfaceC0062b) ZeusTransformUtils.wrapperContextForParams(interfaceC0062b, b.InterfaceC0062b.class, "com.byted.broadcast.lite");
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(((u) ZeusTransformUtils.preCheckCast(this.b, u.class, "com.byted.broadcast.lite")).b(), new IHostFrescoHelper.GetBitmapCallBack(this, new WeakReference(textView), ZeusTransformUtils.getResources(textView, "com.byted.broadcast.lite").getDisplayMetrics().density / 3.0f, room, interfaceC0062b2) { // from class: com.bytedance.android.live.textmessage.h.e.1
            final /* synthetic */ WeakReference a;
            final /* synthetic */ float b;
            final /* synthetic */ Room c;
            final /* synthetic */ b.InterfaceC0062b d;
            final /* synthetic */ e e;

            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
            public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
            }

            {
                b.InterfaceC0062b interfaceC0062b3 = (b.InterfaceC0062b) ZeusTransformUtils.wrapperContextForParams(interfaceC0062b2, b.InterfaceC0062b.class, "com.byted.broadcast.lite");
                this.e = this;
                this.d = interfaceC0062b3;
            }

            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
            public void onNewResultImpl(Bitmap bitmap) {
                if (this.a.get() == null || bitmap == null) {
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                float width = bitmap.getWidth() * this.b;
                float height = bitmap.getHeight() * this.b;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources((TextView) ZeusTransformUtils.preCheckCast(this.a.get(), TextView.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), copy);
                bitmapDrawable.setBounds(0, 0, (int) width, (int) height);
                com.bytedance.android.livesdk.widget.b bVar = new com.bytedance.android.livesdk.widget.b(bitmapDrawable);
                spannableStringBuilder.append((CharSequence) IHostAction.IBeautyValueChangeService.GENDER_MALE);
                int length = spannableStringBuilder.length() > 0 ? spannableStringBuilder.length() - 1 : spannableStringBuilder.length();
                spannableStringBuilder.setSpan(bVar, length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.bytedance.android.live.textmessage.h.e.1.1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view) {
                        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                            if (((u) ZeusTransformUtils.preCheckCast(AnonymousClass1.this.e.b, u.class, "com.byted.broadcast.lite")).c() != 1 || TextUtils.isEmpty(((u) ZeusTransformUtils.preCheckCast(AnonymousClass1.this.e.b, u.class, "com.byted.broadcast.lite")).d())) {
                                return;
                            }
                            UrlBuilder urlBuilder = new UrlBuilder(((u) ZeusTransformUtils.preCheckCast(AnonymousClass1.this.e.b, u.class, "com.byted.broadcast.lite")).d());
                            if (AnonymousClass1.this.c != null && AnonymousClass1.this.c.getOwner() != null) {
                                urlBuilder.addParam("anchor_id", AnonymousClass1.this.c.getOwner().getId());
                                urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, AnonymousClass1.this.c.getId());
                            }
                            urlBuilder.addParam("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
                            am amVar = new am(urlBuilder.build(), "", 17, 0, 0, 8);
                            amVar.a(true);
                            a.a().a(amVar);
                            return;
                        }
                        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((TextView) ZeusTransformUtils.preCheckCast(AnonymousClass1.this.a.get(), TextView.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_message, "string", "ttlive_core_login_dialog_message"))).setFromType(0).setSource("comment").build()).subscribe(new g());
                    }
                }, length, spannableStringBuilder.length(), 33);
                b.InterfaceC0062b interfaceC0062b3 = this.d;
                if (interfaceC0062b3 != null) {
                    interfaceC0062b3.updateContent(spannableStringBuilder);
                }
            }
        });
    }

    public boolean i() {
        return (((u) ZeusTransformUtils.preCheckCast(this.b, u.class, "com.byted.broadcast.lite")).b() == null || CollectionUtils.isEmpty(((u) ZeusTransformUtils.preCheckCast(this.b, u.class, "com.byted.broadcast.lite")).b().getUrls()) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((u) ZeusTransformUtils.preCheckCast(this.b, u.class, "com.byted.broadcast.lite")).b().getUrls().get(0), CharSequence.class, "com.byted.broadcast.lite"))) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return ((u) ZeusTransformUtils.preCheckCast(this.b, u.class, "com.byted.broadcast.lite")).a();
    }

    private int a(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.CHAT, z()).getA();
        }
        return z.a(TextMessageConfig.a.a(this.e));
    }

    private int b(b.c cVar) {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.CHAT, z()).getB();
        }
        return z.a(TextMessageConfig.a.b(this.e));
    }
}
