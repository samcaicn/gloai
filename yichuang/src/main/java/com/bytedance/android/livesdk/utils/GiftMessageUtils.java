package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Spannable;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GiftMessageUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\t\u001a\u00020\nJ.\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/utils/GiftMessageUtils;", "", "()V", "GIFT_ICON_STUB", "", "loadGiftIcon", "", "textMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "textView", "Landroid/widget/TextView;", "bitmap", "Landroid/graphics/Bitmap;", "spannable", "Landroid/text/Spannable;", "livemessage-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.GiftMessageUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class GiftMessageUtils {
    public static final GiftMessageUtils a = new GiftMessageUtils();

    private GiftMessageUtils() {
    }

    public final void a(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar, TextView textView) {
        kotlin.jvm.internal.l.d(bVar, "textMessage");
        kotlin.jvm.internal.l.d(textView, "textView");
        Spannable f = bVar.f();
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(f, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        bVar.a((b.a) ZeusTransformUtils.preCheckCast(new a(bVar, textView, f), b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: GiftMessageUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "bitmap", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "updateBitmap"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.GiftMessageUtils$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements b.a {
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.textmessage.b a;
        final /* synthetic */ TextView b;
        final /* synthetic */ Spannable c;

        a(com.bytedance.android.livesdk.chatroom.textmessage.b bVar, TextView textView, Spannable spannable) {
            Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = bVar;
            this.b = textView;
            this.c = spannable2;
        }

        public final void updateBitmap(Bitmap bitmap) {
            GiftMessageUtils.a.a(this.a, this.b, bitmap, this.c);
        }
    }

    public final void a(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar, TextView textView, Bitmap bitmap, Spannable spannable) {
        float dip2Px;
        String obj;
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(bVar, "textMessage");
        kotlin.jvm.internal.l.d(textView, "textView");
        if (bitmap != null) {
            int b = (spannable2 == null || (obj = spannable2.toString()) == null) ? -1 : kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), " . ", 0, false, 6, (Object) null);
            if (b == -1) {
                return;
            }
            if (bVar.s() == MessageSceneType.ANCHOR_MESSAGE_FILTER) {
                dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 30);
            } else {
                dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 16);
            }
            int i = (int) dip2Px;
            com.bytedance.android.livesdk.chatroom.l.e.a(spannable2, bitmap, b + 1, b + 2, i, i);
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannable2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
