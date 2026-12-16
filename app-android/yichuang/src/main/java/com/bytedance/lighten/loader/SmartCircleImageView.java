package com.bytedance.lighten.loader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.d.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SmartCircleImageView extends SmartImageView {
    private Paint a;
    private Bitmap b;
    private Drawable c;
    private Canvas d;
    private volatile boolean e;
    private int f;
    private boolean g;

    public SmartCircleImageView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = new Paint();
        this.e = true;
    }

    @Override // com.bytedance.lighten.loader.SmartImageView
    public void a() {
        super.a();
        com.facebook.drawee.e.e eVar = new com.facebook.drawee.e.e();
        eVar.a(true);
        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(eVar);
        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(q.b.g);
        d();
    }

    @Override // com.bytedance.lighten.loader.SmartImageView
    public void a(com.bytedance.lighten.a.r rVar) {
        this.g = rVar.C();
        b(rVar);
        super.a(rVar);
    }

    private void b(com.bytedance.lighten.a.r rVar) {
        if (this.g) {
            com.bytedance.lighten.a.c.i y = rVar.y();
            if (y == null) {
                rVar.a(new com.bytedance.lighten.a.c.c() { // from class: com.bytedance.lighten.loader.SmartCircleImageView.1
                    @Override // com.bytedance.lighten.a.c.i
                    public void a(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.a.c.i
                    public void a(Uri uri, View view, com.bytedance.lighten.a.m mVar, Animatable animatable) {
                        SmartCircleImageView.this.e = true;
                    }
                });
            } else {
                rVar.a(new com.bytedance.lighten.a.c.i(this, y) { // from class: com.bytedance.lighten.loader.SmartCircleImageView.2
                    final /* synthetic */ com.bytedance.lighten.a.c.i a;
                    final /* synthetic */ SmartCircleImageView b;

                    {
                        com.bytedance.lighten.a.c.i iVar = (com.bytedance.lighten.a.c.i) ZeusTransformUtils.wrapperContextForParams(y, com.bytedance.lighten.a.c.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.b = this;
                        this.a = iVar;
                    }

                    @Override // com.bytedance.lighten.a.c.i
                    public void a(Uri uri, View view) {
                        this.a.a(uri, view);
                    }

                    @Override // com.bytedance.lighten.a.c.i
                    public void a(Uri uri, com.bytedance.lighten.a.m mVar) {
                        this.a.a(uri, mVar);
                    }

                    @Override // com.bytedance.lighten.a.c.i
                    public void a(Uri uri, Throwable th) {
                        this.a.a(uri, th);
                    }

                    @Override // com.bytedance.lighten.a.c.i
                    public void a(Uri uri, View view, com.bytedance.lighten.a.m mVar, Animatable animatable) {
                        Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.b.e = true;
                        this.a.a(uri, view, mVar, animatable2);
                    }

                    @Override // com.bytedance.lighten.a.c.i
                    public void a(Uri uri, View view, Throwable th) {
                        this.a.a(uri, view, th);
                    }

                    @Override // com.bytedance.lighten.a.c.i
                    public void a(Uri uri) {
                        this.a.a(uri);
                    }
                });
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        d();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.g) {
            if (this.e) {
                d();
                this.e = false;
            }
            Drawable drawable = this.c;
            if (drawable != null && (canvas2 = this.d) != null) {
                drawable.draw(canvas2);
            }
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.f, this.a);
            return;
        }
        super.onDraw(canvas);
    }

    @Override // com.facebook.drawee.view.c
    public void setController(com.facebook.drawee.g.a aVar) {
        com.facebook.drawee.g.a aVar2 = (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.g) {
            this.e = true;
            setImageDrawable(null);
        }
        super.setController(aVar2);
    }

    private void d() {
        if (this.g) {
            Drawable drawable = getDrawable();
            this.c = drawable;
            if (drawable != null && getWidth() > 0 && getHeight() > 0) {
                Bitmap.Config config = this.c.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                int intrinsicWidth = this.c.getIntrinsicWidth();
                int intrinsicHeight = this.c.getIntrinsicHeight();
                if (intrinsicWidth <= 0) {
                    intrinsicWidth = getWidth();
                }
                if (intrinsicHeight <= 0) {
                    intrinsicHeight = getHeight();
                }
                Bitmap bitmap = this.b;
                if (bitmap != null) {
                    if (intrinsicWidth != bitmap.getWidth() || intrinsicHeight != this.b.getHeight()) {
                        if (!this.b.isRecycled()) {
                            this.b.recycle();
                        }
                    } else {
                        Canvas canvas = this.d;
                        if (canvas != null) {
                            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                            return;
                        }
                        return;
                    }
                }
                this.f = intrinsicWidth / 2;
                this.b = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config);
                Canvas canvas2 = new Canvas(this.b);
                this.d = canvas2;
                this.c.setBounds(0, 0, canvas2.getWidth(), this.d.getHeight());
                BitmapShader bitmapShader = new BitmapShader(this.b, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
                this.a.setAntiAlias(true);
                this.a.setShader(bitmapShader);
            }
        }
    }
}
