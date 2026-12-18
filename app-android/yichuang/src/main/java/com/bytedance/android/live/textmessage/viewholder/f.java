package com.bytedance.android.live.textmessage.viewholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.textmessage.f.a_;
import com.bytedance.android.live.textmessage.model.e;
import com.bytedance.android.live.textmessage.model.l;
import com.bytedance.android.live.textmessage.model.m;
import com.bytedance.android.live.textmessage.ui.NoMoreSpaceTextView;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TextMessageViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends c {
    private static float e;
    private static Paint h;
    private static Paint i;
    private static Paint j;
    TextView a;
    View c;
    a d;
    private final View.OnClickListener f;
    private final View.OnLongClickListener g;
    private Spannable k;
    private Spannable l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(View view, a aVar) {
        super(view);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text")), TextView.class, "com.byted.broadcast.lite");
        this.c = view.findViewById(ZeusTransformUtils.mapRes(R.id.layout, "id", "layout"));
        this.d = aVar2;
        if (e <= 0.0f) {
            e = ZeusTransformUtils.getResources(view, "com.byted.broadcast.lite").getDisplayMetrics().density / 3.0f;
        }
        this.a.setMovementMethod(com.bytedance.android.live.textmessage.ui.a.a());
        this.f = new View.OnClickListener() { // from class: com.bytedance.android.live.textmessage.l.-$$Lambda$f$UavmaF__yasOMXF4XczBgItOzEc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                glide.b(view2);
            }
        };
        this.g = new View.OnLongClickListener() { // from class: com.bytedance.android.live.textmessage.l.-$$Lambda$f$j6CJdS82Sizwnvd-g07wjp81-p0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                boolean a;
                a = glide.a(view2);
                return a;
            }
        };
        if (h == null) {
            Paint paint = new Paint();
            h = paint;
            paint.setColor(-1);
            h.setStyle(Paint.Style.FILL_AND_STROKE);
            h.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        }
        if (i == null) {
            Paint paint2 = new Paint();
            i = paint2;
            paint2.setStyle(Paint.Style.FILL_AND_STROKE);
            i.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        }
        if (j == null) {
            Paint paint3 = new Paint();
            j = paint3;
            paint3.setStyle(Paint.Style.FILL_AND_STROKE);
            j.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        }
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

    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void a(final b<?> bVar, int i2, TextConfig textConfig) {
        this.a.setMovementMethod(com.bytedance.android.live.textmessage.ui.a.a());
        this.a.setOnClickListener(this.f);
        this.a.setOnLongClickListener(this.g);
        this.a.setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_abs_text_msg, "id", "ttlive_tag_abs_text_msg"), bVar);
        this.a.setAlpha(1.0f);
        this.k = bVar.f();
        this.l = null;
        if (AppConstants.IS_I18N && com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && Build.VERSION.SDK_INT >= 17) {
            this.a.setTextDirection(2);
        }
        if (this.k == null) {
            return;
        }
        if (textConfig != null) {
            textConfig.a(this.a);
        }
        this.a.setText(this.k);
        if (ZeusTransformUtils.instanceOf(this.a, NoMoreSpaceTextView.class)) {
            ((NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(this.a, NoMoreSpaceTextView.class, "com.byted.broadcast.lite")).setAlwaysInvalidate(false);
        }
        if (ZeusTransformUtils.instanceOf(bVar, e.class) && ((e) ZeusTransformUtils.preCheckCast(bVar, e.class, "com.byted.broadcast.lite")).i()) {
            ((e) ZeusTransformUtils.preCheckCast(bVar, e.class, "com.byted.broadcast.lite")).a(this.a, this.d.get(), new b.InterfaceC0062b() { // from class: com.bytedance.android.live.textmessage.l.-$$Lambda$f$BO9Rw9dK0unw2psEs5Y8eiIVHRs
                @Override // com.bytedance.android.livesdk.chatroom.textmessage.b.InterfaceC0062b
                public final void updateContent(Spannable spannable) {
                    glide.this.a(spannable);
                }
            });
        }
        if (ZeusTransformUtils.instanceOf(bVar, m.class)) {
            ((m) ZeusTransformUtils.preCheckCast(bVar, m.class, "com.byted.broadcast.lite")).a(new b.a() { // from class: com.bytedance.android.live.textmessage.l.-$$Lambda$f$R1Jz9owlJUYF3yHIOoH4LwgU1ns
                @Override // com.bytedance.android.livesdk.chatroom.textmessage.b.a
                public final void updateBitmap(Bitmap bitmap) {
                    glide.this.b(bVar, bitmap);
                }
            });
        } else if (ZeusTransformUtils.instanceOf(bVar, l.class)) {
            ((l) ZeusTransformUtils.preCheckCast(bVar, l.class, "com.byted.broadcast.lite")).a(new b.a() { // from class: com.bytedance.android.live.textmessage.l.-$$Lambda$f$3lOGfgSdakBy6FSXwp6t_pQyF14
                @Override // com.bytedance.android.livesdk.chatroom.textmessage.b.a
                public final void updateBitmap(Bitmap bitmap) {
                    glide.this.a(bVar, bitmap);
                }
            });
        }
        if (bVar.s() != MessageSceneType.ANCHOR_MESSAGE_FILTER || bVar.x_() == null) {
            return;
        }
        final ImageModel x_ = bVar.x_();
        bVar.a(x_, new b.a() { // from class: com.bytedance.android.live.textmessage.l.-$$Lambda$f$T9ZOjyFb7Jn0H4KQrsLc-I5Ig9g
            @Override // com.bytedance.android.livesdk.chatroom.textmessage.b.a
            public final void updateBitmap(Bitmap bitmap) {
                glide.this.a(x_, bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Spannable spannable) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        if (spannable2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a.getText());
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) spannable2);
        this.a.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(this.k);
        spannableStringBuilder2.append((CharSequence) " ");
        this.k = spannableStringBuilder2.append((CharSequence) spannable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ImageModel imageModel, Bitmap bitmap) {
        a(bitmap, imageModel.getIconStub());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(Bitmap bitmap, b bVar) {
        if (bitmap == null) {
            return;
        }
        int lastIndexOf = this.k.toString().lastIndexOf(" . ");
        int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f);
        if (bVar.s() == MessageSceneType.ANCHOR_MESSAGE_FILTER) {
            dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 30.0f);
        }
        if (lastIndexOf != -1) {
            com.bytedance.android.livesdk.chatroom.textmessage.e.a(this.k, bitmap, lastIndexOf + 1, lastIndexOf + 2, dip2Px, dip2Px);
        }
        Spannable spannable = this.l;
        if (spannable != null) {
            int lastIndexOf2 = spannable.toString().lastIndexOf(" . ");
            if (lastIndexOf2 != -1) {
                com.bytedance.android.livesdk.chatroom.textmessage.e.a(this.l, bitmap, lastIndexOf2 + 1, lastIndexOf2 + 2, dip2Px, dip2Px);
            }
            this.a.setText(this.l);
            return;
        }
        this.a.setText(this.k);
    }

    private void a(Bitmap bitmap, String str) {
        if (bitmap == null || TextUtils.isEmpty(str)) {
            return;
        }
        int lastIndexOf = this.k.toString().lastIndexOf(str);
        int width = (int) (bitmap.getWidth() * e);
        int height = (int) (bitmap.getHeight() * e);
        if (lastIndexOf != -1) {
            com.bytedance.android.livesdk.chatroom.textmessage.e.a(this.k, bitmap, lastIndexOf + 1, lastIndexOf + 2, width, height);
        }
        Spannable spannable = this.l;
        if (spannable != null) {
            int lastIndexOf2 = spannable.toString().lastIndexOf(str);
            if (lastIndexOf2 != -1) {
                com.bytedance.android.livesdk.chatroom.textmessage.e.a(this.l, bitmap, lastIndexOf2 + 1, lastIndexOf2 + 2, width, height);
            }
            this.a.setText(this.l);
            return;
        }
        this.a.setText(this.k);
    }
}
