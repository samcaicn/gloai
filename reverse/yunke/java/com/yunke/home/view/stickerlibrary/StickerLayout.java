package com.yunke.home.view.stickerlibrary;
public class StickerLayout extends android.view.View implements android.view.View$OnTouchListener {
    public android.content.Context a;
    public android.graphics.Paint b;
    public com.yunke.home.view.stickerlibrary.Sticker c;

    public StickerLayout(android.content.Context p1)
    {
        super(p1);
        super.b(p1);
        return;
    }

    public StickerLayout(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.b(p1);
        return;
    }

    public StickerLayout(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.b(p1);
        return;
    }

    public void a(com.yunke.home.view.stickerlibrary.Sticker p3)
    {
        if (com.yunke.home.view.stickerlibrary.c.d().g().size() >= 9) {
            android.widget.Toast.makeText(this.a, "贴纸最大数量不能超过9个", 0).show();
            return;
        } else {
            com.yunke.home.view.stickerlibrary.c.d().a(p3);
            com.yunke.home.view.stickerlibrary.c.d().j(p3);
            this.invalidate();
            return;
        }
    }

    public final void b(android.content.Context p1)
    {
        this.a = p1;
        this.setOnTouchListener(this);
        return;
    }

    public void c(com.yunke.home.view.stickerlibrary.Sticker p2)
    {
        if (p2.isFocus()) {
            com.yunke.home.view.stickerlibrary.c.d().i(p2);
            this.invalidate();
        }
        return;
    }

    public android.graphics.Paint getPaint()
    {
        if (this.b == null) {
            android.graphics.Paint v0_2 = new android.graphics.Paint(1);
            this.b = v0_2;
            v0_2.setColor(-16777216);
            this.b.setStrokeWidth(1073741824);
        }
        return this.b;
    }

    public void onDraw(android.graphics.Canvas p6)
    {
        super.onDraw(p6);
        java.util.List v0_1 = com.yunke.home.view.stickerlibrary.c.d().g();
        com.yunke.home.view.stickerlibrary.Sticker v1 = 0;
        int v2 = 0;
        while (v2 < v0_1.size()) {
            com.yunke.home.view.stickerlibrary.Sticker v3_1 = ((com.yunke.home.view.stickerlibrary.Sticker) v0_1.get(v2));
            if (!v3_1.isFocus()) {
                v3_1.onDraw(p6, this.getPaint());
            } else {
                v1 = v3_1;
            }
            v2++;
        }
        if (v1 != null) {
            v1.onDraw(p6, this.getPaint());
        }
        return;
    }

    public boolean onTouch(android.view.View p4, android.view.MotionEvent p5)
    {
        com.yunke.home.view.stickerlibrary.c v4_3 = (p5.getAction() & 255);
        if ((v4_3 == null) || (v4_3 == 5)) {
            com.yunke.home.view.stickerlibrary.c v4_1 = com.yunke.home.view.stickerlibrary.c.d().c(p5.getX(), p5.getY());
            this.c = v4_1;
            if (v4_1 != null) {
                this.c(v4_1);
                this.c = 0;
            }
            com.yunke.home.view.stickerlibrary.c v4_5 = com.yunke.home.view.stickerlibrary.c.d().f(p5.getX(), p5.getY());
            this.c = v4_5;
            if ((v4_5 == null) && (p5.getPointerCount() == 2)) {
                this.c = com.yunke.home.view.stickerlibrary.c.d().f(p5.getX(1), p5.getY(1));
            }
            if (this.c != null) {
                com.yunke.home.view.stickerlibrary.c.d().j(this.c);
            }
        }
        com.yunke.home.view.stickerlibrary.c v4_11 = this.c;
        if (v4_11 == null) {
            com.yunke.home.view.stickerlibrary.c.d().b();
        } else {
            v4_11.onTouch(p5);
        }
        this.invalidate();
        return 1;
    }

    public void setPaint(android.graphics.Paint p1)
    {
        this.b = p1;
        return;
    }
}
