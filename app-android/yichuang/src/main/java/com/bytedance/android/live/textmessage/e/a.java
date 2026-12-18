package com.bytedance.android.live.textmessage.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.SparseArray;
import androidx.core.text.TextDirectionHeuristicsCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.model.aj;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.chatroom.utils.i;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.utils.g;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.facebook.fbui.textlayoutbuilder.TextLayoutBuilder;
import com.ss.android.ugc.live.async_pre_layout_view.provider.AbsLayoutProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: TextMessageLayoutProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends com.ss.android.ugc.live.async_pre_layout_view.provider.AbsLayoutProvider {
    private static float e;
    private static Paint f;
    private static Paint g;
    private static Paint h;
    int a;
    int b;
    int c;
    int d;
    private b i;
    private com.bytedance.android.live.textmessage.f.a j;
    private int k;
    private a.a l;
    private aj m;
    private SparseArray<ImageSpan> n;
    private SparseArray<aj.a> o;
    private int p;
    private Layout q;
    private int r;

    static /* synthetic */ void a(a aVar, SparseArray sparseArray, List list) {
        aVar.a((SparseArray<ImageSpan>) sparseArray, (List<ImageModel>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, com.bytedance.android.live.textmessage.f.a aVar, int i, int i2) {
        super(bVar);
        com.bytedance.android.live.textmessage.f.a aVar2 = (com.bytedance.android.live.textmessage.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.textmessage.f.a_.class, "com.byted.broadcast.lite");
        this.a = 1;
        this.b = 2;
        this.c = 4;
        this.d = 7;
        this.n = new SparseArray<>();
        this.o = new SparseArray<>();
        a(1001);
        this.i = bVar;
        this.j = aVar2;
        this.k = i;
        this.r = i2;
        h();
    }

    private void h() {
        if (f == null) {
            Paint paint = new Paint();
            f = paint;
            paint.setColor(-1);
            glide.setStyle(Paint.Style.FILL_AND_STROKE);
            glide.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        }
        if (g == null) {
            Paint paint2 = new Paint();
            g = paint2;
            paint2.setStyle(Paint.Style.FILL_AND_STROKE);
            g.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        }
        if (h == null) {
            Paint paint3 = new Paint();
            h = paint3;
            paint3.setStyle(Paint.Style.FILL_AND_STROKE);
            h.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        }
        if (an.getResources() != null) {
            e = an.getResources().getDisplayMetrics().density / 3.0f;
        }
    }

    public void a(Canvas canvas) {
        TextLayoutBuilder a = new TextLayoutBuilder().a(k()).a(Layout.Alignment.ALIGN_NORMAL).a(an.b(3.0f)).b(j()).a(TextDirectionHeuristicsCompat.LTR).a(c());
        Layout a2 = a.a(b(), 2).a();
        if (a2 != null) {
            a2.draw(canvas);
            a(a2);
        }
        Layout a3 = a.a(i(), 2).a();
        if (a3 != null) {
            this.q = a3;
        }
    }

    public Layout a() {
        return this.q;
    }

    private int i() {
        return ((an.b() - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_message_list_right_margin_interacting, "dimen", "ttlive_message_list_right_margin_interacting"))) - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_message_container_margin_right, "dimen", "ttlive_message_container_margin_right"))) - (an.a(8.0f) * 2);
    }

    public int b() {
        int a = an.a(8.0f);
        int i = this.k;
        if (i <= 0) {
            i = (an.b() - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_message_list_right_margin, "dimen", "ttlive_message_list_right_margin"))) - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_message_container_margin_right, "dimen", "ttlive_message_container_margin_right"));
        }
        return i - (a * 2);
    }

    public int c() {
        return this.r;
    }

    private int j() {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.d();
        }
        return 1;
    }

    private SpannableStringBuilder k() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < this.n.size(); i++) {
            ImageSpan imageSpan = (ImageSpan) ZeusTransformUtils.preCheckCast(this.n.get(this.n.keyAt(i)), ImageSpan.class, "com.byted.broadcast.lite");
            if (imageSpan != null) {
                spannableStringBuilder.append((CharSequence) IHostAction.IBeautyValueChangeService.GENDER_MALE);
                spannableStringBuilder.setSpan(imageSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
            }
        }
        Spannable a = this.m.a();
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            aj.a aVar = (aj.a) ZeusTransformUtils.preCheckCast(this.o.get(this.o.keyAt(i2)), aj.a.class, "com.byted.broadcast.lite");
            if (aVar != null && aVar.a >= 0) {
                a.setSpan(aVar.a(), aVar.a, aVar.a + 1, 33);
            }
        }
        spannableStringBuilder.append((CharSequence) a);
        return spannableStringBuilder;
    }

    public void a(a.a aVar) {
        this.l = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
        this.m = this.i.g();
        a(true);
        a(this.m.b());
        a(this.i);
    }

    private void a(List<aj.a> list) {
        if (((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).isEmpty()) {
            c(true);
            return;
        }
        final SparseArray sparseArray = new SparseArray();
        final int size = this.m.b().size();
        for (int i = 0; i < size; i++) {
            final aj.a aVar = (aj.a) ZeusTransformUtils.preCheckCast(this.m.b().get(i), aj.a.class, "com.byted.broadcast.lite");
            final int i2 = i;
            ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(aVar.b, new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.live.textmessage.e.a.1
                @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                public void onNewResultImpl(Bitmap bitmap) {
                    if (bitmap == null) {
                        sparseArray.put(i2, null);
                        a.this.a((SparseArray<aj.a>) sparseArray, size);
                        return;
                    }
                    com.bytedance.android.livesdk.chatroom.textmessage.e.a(a.this.m.a(), bitmap.copy(Bitmap.Config.ARGB_8888, true), aVar.a, aVar.a + 1);
                    int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(an.getResources(), bitmap);
                    bitmapDrawable.setBounds(0, 0, dip2Px, dip2Px);
                    aVar.a(new com.bytedance.android.livesdk.widget.b(bitmapDrawable));
                    sparseArray.put(i2, aVar);
                    a.this.a((SparseArray<aj.a>) sparseArray, size);
                }

                @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                    sparseArray.put(i2, null);
                    a.this.a((SparseArray<aj.a>) sparseArray, size);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SparseArray<aj.a> sparseArray, int i) {
        if (sparseArray.size() < i) {
            return;
        }
        this.o = sparseArray;
        c(true);
    }

    private void a(SparseArray<ImageSpan> sparseArray, List<ImageModel> list) {
        if (sparseArray.size() < ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).size()) {
            return;
        }
        this.n = sparseArray;
        b(true);
    }

    private void a(b bVar) {
        if (bVar == null) {
            return;
        }
        if (bVar.c() == null || af.a(bVar.c().getBadgeImageList())) {
            b(true);
            return;
        }
        List<ImageModel> badgeImageList = bVar.c().getBadgeImageList();
        com.bytedance.android.live.textmessage.f.a aVar = this.j;
        if (aVar != null && aVar.get() != null && this.j.get().isMediaRoom()) {
            badgeImageList = new ArrayList<>();
        }
        b(badgeImageList);
        if (CollectionUtils.isEmpty(badgeImageList)) {
            return;
        }
        SparseArray<ImageSpan> sparseArray = new SparseArray<>();
        for (int i = 0; i < badgeImageList.size(); i++) {
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(badgeImageList.get(i), ImageModel.class, "com.byted.broadcast.lite");
            if (imageModel == null) {
                sparseArray.put(i, null);
                a(sparseArray, badgeImageList);
            } else if (imageModel.isAnimated()) {
                try {
                    Drawable a = i.a().a(imageModel.getUri());
                    if (a == null) {
                        a = l.a(imageModel, true);
                        i.a().a(imageModel.getUri(), a);
                    }
                    Drawable drawable = a;
                    if (drawable != null && imageModel.getWidth() > 0 && imageModel.getHeight() > 0) {
                        a(imageModel, drawable, i, sparseArray, badgeImageList);
                    } else {
                        sparseArray.put(i, null);
                        a(sparseArray, badgeImageList);
                    }
                } catch (Exception e2) {
                    sparseArray.put(i, null);
                    HashMap hashMap = new HashMap();
                    hashMap.put("event_name", "message gif badge load error");
                    hashMap.put("error_msg", e2.getMessage());
                    j.b().b("ttlive_msg", hashMap);
                }
                a(sparseArray, badgeImageList);
            } else {
                ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(imageModel, new IHostFrescoHelper.GetBitmapCallBack(this, sparseArray, i, badgeImageList, imageModel) { // from class: com.bytedance.android.live.textmessage.e.a.2
                    final /* synthetic */ SparseArray a;
                    final /* synthetic */ int b;
                    final /* synthetic */ List c;
                    final /* synthetic */ ImageModel d;
                    final /* synthetic */ a e;

                    {
                        List list = (List) ZeusTransformUtils.wrapperContextForParams(badgeImageList, List.class, "com.byted.broadcast.lite");
                        this.e = this;
                        this.c = list;
                        this.d = imageModel;
                    }

                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void onNewResultImpl(Bitmap bitmap) {
                        if (bitmap == null) {
                            this.a.put(this.b, null);
                            a.a(this.e, this.a, this.c);
                            return;
                        }
                        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                        float width = bitmap.getWidth() * a.e;
                        float height = bitmap.getHeight() * a.e;
                        try {
                            if (this.d.getImageType() == 5 && ImageModel.a.a(this.d.getImageContent())) {
                                this.e.c(this.d.getImageContent().a(), Color.parseColor(this.d.getImageContent().b()), bitmap, copy);
                            } else if (this.d.getImageType() == 7 && ImageModel.a.a(this.d.getImageContent())) {
                                this.e.a(this.d.getImageContent().a(), Color.parseColor(this.d.getImageContent().b()), bitmap, copy);
                            } else if (this.d.getImageType() == 8 && ImageModel.a.a(this.d.getImageContent())) {
                                this.e.b(this.d.getImageContent().a(), Color.parseColor(this.d.getImageContent().b()), bitmap, copy);
                            }
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(an.getResources(), copy);
                            bitmapDrawable.setBounds(0, 0, (int) width, (int) height);
                            this.a.put(this.b, new com.bytedance.android.livesdk.widget.b(bitmapDrawable));
                            a.a(this.e, this.a, this.c);
                        } catch (Exception e3) {
                            this.a.put(this.b, null);
                            a.a(this.e, this.a, this.c);
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("event_name", "add text to badge error!");
                            hashMap2.put("error_msg", e3.getMessage());
                            j.b().b("ttlive_msg", hashMap2);
                        }
                    }

                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                        this.a.put(this.b, null);
                        a.a(this.e, this.a, this.c);
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("event_name", "message badges load error");
                        hashMap2.put("error_msg", (bitmapDataSource == null || bitmapDataSource.error == null) ? "" : bitmapDataSource.error.getMessage());
                        j.b().b("ttlive_msg", hashMap2);
                    }
                });
            }
        }
    }

    private List<ImageModel> b(List<ImageModel> list) {
        List<ImageModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (CollectionUtils.isEmpty(list2)) {
            return list2;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ImageModel> it = list2.iterator();
        while (it.hasNext()) {
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(it.next(), ImageModel.class, "com.byted.broadcast.lite");
            if (!g.a(imageModel.getImageType())) {
                arrayList.add(imageModel);
            }
        }
        list2.removeAll(arrayList);
        return list2;
    }

    private void a(ImageModel imageModel, Drawable drawable, int i, SparseArray<ImageSpan> sparseArray, List<ImageModel> list) {
        List<ImageModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        float width = (imageModel.getWidth() * 1.0f) / imageModel.getHeight();
        int a = (int) (an.a(imageModel.height) * e);
        drawable.setBounds(0, 0, (int) (a * width), a);
        sparseArray.put(i, new com.bytedance.android.livesdk.widget.b(drawable));
        a(sparseArray, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i, Bitmap bitmap, Bitmap bitmap2) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        glide.setTextSize(0.53f * height);
        glide.setColor(i);
        float measureText = glide.measureText(str);
        float f2 = width - height;
        if (measureText > f2) {
            measureText = f2;
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint.FontMetrics fontMetrics = glide.getFontMetrics();
        canvas.drawText(str, height + ((f2 - measureText) / 2.0f), ((height - (fontMetrics.descent - fontMetrics.ascent)) / 2.0f) + Math.abs(fontMetrics.ascent), f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, int i, Bitmap bitmap, Bitmap bitmap2) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        h.setTextSize(an.a(8.0f));
        h.setColor(i);
        float measureText = h.measureText(str);
        if (measureText > width) {
            measureText = width;
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint.FontMetrics fontMetrics = h.getFontMetrics();
        canvas.drawText(str, (width - measureText) / 2.0f, ((height - (fontMetrics.descent - fontMetrics.ascent)) / 2.0f) + Math.abs(fontMetrics.ascent), h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, int i, Bitmap bitmap, Bitmap bitmap2) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        g.setTextSize(0.47f * height);
        g.setColor(i);
        float measureText = g.measureText(str);
        float f2 = width - height;
        if (measureText > f2) {
            measureText = f2;
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint.FontMetrics fontMetrics = g.getFontMetrics();
        canvas.drawText(str, height + ((f2 - measureText) * 0.4f), ((height - (fontMetrics.descent - fontMetrics.ascent)) * 0.65f) + Math.abs(fontMetrics.ascent), g);
    }

    private void a(boolean z) {
        if (z) {
            this.p |= this.a;
        } else {
            this.p &= ~this.a;
        }
        l();
    }

    private void b(boolean z) {
        if (z) {
            this.p |= this.c;
        } else {
            this.p &= ~this.c;
        }
        l();
    }

    private void c(boolean z) {
        if (z) {
            this.p |= this.b;
        } else {
            this.p &= ~this.b;
        }
        l();
    }

    private void l() {
        a.a aVar;
        if (this.p != this.d || (aVar = this.l) == null) {
            return;
        }
        aVar.a();
    }
}
