package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class VHeadView extends AppCompatImageView {
    private int a;
    private int b;
    private Bitmap c;
    private Boolean d;
    private int e;
    private Bitmap f;
    private boolean g;
    private Paint h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VHeadView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            r0 = 0
            r2.a = r0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            r2.d = r1
            r2.g = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r2.h = r0
            r2.a(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.VHeadView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).obtainStyledAttributes((AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), R.styleable.VHeadView);
        this.b = obtainStyledAttributes.getResourceId(ZeusTransformUtils.mapRes(R.styleable.VHeadView_v_src, "styleable", "VHeadView_v_src"), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_v_hotsoon, "drawable", "ttlive_icon_v_hotsoon"));
        this.d = Boolean.valueOf(obtainStyledAttributes.getBoolean(ZeusTransformUtils.mapRes(R.styleable.VHeadView_v_able, "styleable", "VHeadView_v_able"), false));
        this.e = obtainStyledAttributes.getResourceId(ZeusTransformUtils.mapRes(R.styleable.VHeadView_author_src, "styleable", "VHeadView_author_src"), ZeusTransformUtils.mapRes(R.drawable.ttlive_api_img_writer_regular, "drawable", "ttlive_api_img_writer_regular"));
        obtainStyledAttributes.recycle();
    }

    public void setVResId(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        this.c = null;
        invalidate();
    }

    public void setVAble(boolean z) {
        if (this.d.booleanValue() == z) {
            return;
        }
        this.d = Boolean.valueOf(z);
        invalidate();
    }

    public void setAuthor(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        invalidate();
    }

    public void onDraw(Canvas canvas) {
        Bitmap decodeResource;
        Bitmap decodeResource2;
        super.onDraw(canvas);
        if (this.d.booleanValue() || this.g) {
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(width, height);
            if (this.d.booleanValue()) {
                if (this.c == null && (decodeResource2 = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.b)) != null) {
                    this.c = decodeResource2;
                }
                Bitmap bitmap = this.c;
                if (bitmap != null) {
                    int width2 = (min - bitmap.getWidth()) - this.a;
                    int height2 = min - this.c.getHeight();
                    if (width > height) {
                        width2 += (width - height) / 2;
                    } else {
                        height2 += (height - width) / 2;
                    }
                    canvas.drawBitmap(this.c, width2, height2, this.h);
                }
            }
            if (this.g) {
                if (this.f == null && (decodeResource = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.e)) != null) {
                    this.f = decodeResource;
                }
                Bitmap bitmap2 = this.f;
                if (bitmap2 != null) {
                    canvas.drawBitmap(bitmap2, (min - bitmap2.getWidth()) / 2, min - this.f.getHeight(), this.h);
                }
            }
        }
    }
}
