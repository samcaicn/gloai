package com.bytedance.android.live.textmessage.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.textmessage.f.a_;
import com.bytedance.android.live.textmessage.model.x;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.live.textmessage.widget.TextMessagePreLayoutView;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: TextMessageViewHolderV3.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends c {
    private static float d;
    private TextMessagePreLayoutView a;
    private a c;
    private final View.OnClickListener e;
    private final View.OnLongClickListener f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(View view, a aVar) {
        super(view);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        TextMessagePreLayoutView textMessagePreLayoutView = (TextMessagePreLayoutView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.pre_layout_text_view, "id", "pre_layout_text_view")), TextMessagePreLayoutView.class, "com.byted.broadcast.lite");
        this.a = textMessagePreLayoutView;
        textMessagePreLayoutView.setEnableInterceptForClickSpan(false);
        this.c = aVar2;
        if (d <= 0.0f) {
            d = ZeusTransformUtils.getResources(view, "com.byted.broadcast.lite").getDisplayMetrics().density / 3.0f;
        }
        this.e = new View.OnClickListener() { // from class: com.bytedance.android.live.textmessage.l.-$$Lambda$g$8kAT6nNJ80AZ5RnjCjKWC7xGhz8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                g.b(view2);
            }
        };
        this.f = new View.OnLongClickListener() { // from class: com.bytedance.android.live.textmessage.l.-$$Lambda$g$VQC7i6N_NCCm5wCIAOu2vRrw7u8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                boolean a;
                a = g.a(view2);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(View view) {
        Object tag = view.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
        if (ZeusTransformUtils.instanceOf(tag, b.class)) {
            ((b) ZeusTransformUtils.preCheckCast(tag, b.class, "com.byted.broadcast.lite")).d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(View view) {
        Object tag = view.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
        if (ZeusTransformUtils.instanceOf(tag, b.class)) {
            return ((b) ZeusTransformUtils.preCheckCast(tag, b.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r5v11, types: [com.bytedance.android.livesdk.message.model.i] */
    /* JADX WARN: Type inference failed for: r5v13, types: [com.bytedance.android.livesdk.message.model.i] */
    /* JADX WARN: Type inference failed for: r5v17, types: [com.bytedance.android.livesdk.message.model.i] */
    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void a(b<?> bVar, int i, TextConfig textConfig) {
        this.a.setOnClickListener(this.e);
        this.a.setOnLongClickListener(this.f);
        this.a.setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"), bVar);
        this.a.setAlpha(1.0f);
        if (AppConstants.IS_I18N && com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && Build.VERSION.SDK_INT >= 17) {
            this.a.setTextDirection(2);
        }
        if (bVar.x() == null || bVar.y() == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("event_name", "on_pre_layout_bind_error");
            if (bVar.t() != null) {
                hashMap.put("msg_id", Long.valueOf(bVar.t().getMessageId()));
                hashMap.put("msg_type", bVar.t().getMessageType() != null ? bVar.t().getMessageType().name() : "");
            }
            hashMap.put("error_msg", "preLayout = " + bVar.x() + ", minLayout = " + bVar.y());
            j.b().a("ttlive_msgtype", hashMap);
            return;
        }
        this.a.a(bVar.x(), bVar.y());
        a(bVar);
        if (MessageStyleFormatter.e()) {
            Rect c = MessageStyleFormatter.c();
            this.a.setPadding(an.a(c.left), an.a(c.top), an.a(c.right), an.a(c.bottom));
        }
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [com.bytedance.android.livesdk.message.model.i] */
    private void a(b<?> bVar) {
        this.a.setBackgroundResource(c());
        if (b(bVar)) {
            ImageModel imageModel = null;
            if (ZeusTransformUtils.instanceOf(bVar, x.class)) {
                imageModel = ((eg) ZeusTransformUtils.preCheckCast(bVar.t(), eg.class, "com.byted.broadcast.lite")).b();
            } else if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.live.textmessage.model.j.class)) {
                imageModel = ((ex) ZeusTransformUtils.preCheckCast(bVar.t(), ex.class, "com.byted.broadcast.lite")).b();
            }
            if (imageModel != null) {
                final long messageId = bVar.t().getMessageId();
                ((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).loadNinePatchDrawable(imageModel, this.a, com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), new Runnable() { // from class: com.bytedance.android.live.textmessage.l.g.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Object tag = g.this.a.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"));
                        if (!ZeusTransformUtils.instanceOf(tag, b.class) || ((b) ZeusTransformUtils.preCheckCast(tag, b.class, "com.byted.broadcast.lite")).t() == null) {
                            return;
                        }
                        if (messageId != ((b) ZeusTransformUtils.preCheckCast(tag, b.class, "com.byted.broadcast.lite")).t().getMessageId()) {
                            g.this.a.setBackgroundResource(g.this.c());
                        }
                    }
                });
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(bVar.m())) {
            return;
        }
        this.a.setBackgroundResource(c());
        try {
            ((GradientDrawable) ZeusTransformUtils.preCheckCast(this.a.getBackground(), GradientDrawable.class, "com.byted.broadcast.lite")).setColor(Color.parseColor(bVar.m()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c() {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a();
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_message_item_v2, "drawable", "ttlive_bg_message_item_v2");
    }

    private boolean b(b<?> bVar) {
        if (!ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.live.textmessage.model.j.class) || ((ex) ZeusTransformUtils.preCheckCast(bVar.t(), ex.class, "com.byted.broadcast.lite")).b() == null || Lists.isEmpty(((ex) ZeusTransformUtils.preCheckCast(bVar.t(), ex.class, "com.byted.broadcast.lite")).b().getUrls())) {
            return (!ZeusTransformUtils.instanceOf(bVar, x.class) || ((eg) ZeusTransformUtils.preCheckCast(bVar.t(), eg.class, "com.byted.broadcast.lite")).b() == null || Lists.isEmpty(((eg) ZeusTransformUtils.preCheckCast(bVar.t(), eg.class, "com.byted.broadcast.lite")).b().getUrls())) ? false : true;
        }
        return true;
    }
}
