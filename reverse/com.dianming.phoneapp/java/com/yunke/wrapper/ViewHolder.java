package com.yunke.wrapper;
public class ViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private android.util.SparseArray a;
    private android.view.View b;
    private android.content.Context c;

    public ViewHolder(android.content.Context p1, android.view.View p2)
    {
        super(p2);
        super.c = p1;
        super.b = p2;
        super.a = new android.util.SparseArray();
        return;
    }

    public static com.yunke.wrapper.ViewHolder a(android.content.Context p1, android.view.View p2)
    {
        return new com.yunke.wrapper.ViewHolder(p1, p2);
    }

    public static com.yunke.wrapper.ViewHolder b(android.content.Context p2, android.view.ViewGroup p3, int p4)
    {
        return new com.yunke.wrapper.ViewHolder(p2, android.view.LayoutInflater.from(p2).inflate(p4, p3, 0));
    }

    public android.view.View c()
    {
        return this.b;
    }

    public com.yunke.wrapper.ViewHolder d(int p2)
    {
        android.text.util.Linkify.addLinks(((android.widget.TextView) this.getView(p2)), 15);
        return this;
    }

    public com.yunke.wrapper.ViewHolder e(int p1, float p2)
    {
        this.getView(p1).setAlpha(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder f(int p1, int p2)
    {
        this.getView(p1).setBackgroundColor(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder g(int p1, int p2)
    {
        this.getView(p1).setBackgroundResource(p2);
        return this;
    }

    public android.view.View getView(int p3)
    {
        android.view.View v0_2 = ((android.view.View) this.a.get(p3));
        if (v0_2 == null) {
            v0_2 = this.b.findViewById(p3);
            this.a.put(p3, v0_2);
        }
        return v0_2;
    }

    public com.yunke.wrapper.ViewHolder h(int p1, boolean p2)
    {
        ((android.widget.Checkable) this.getView(p1)).setChecked(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder i(int p1, android.graphics.Bitmap p2)
    {
        ((android.widget.ImageView) this.getView(p1)).setImageBitmap(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder j(int p1, android.graphics.drawable.Drawable p2)
    {
        ((android.widget.ImageView) this.getView(p1)).setImageDrawable(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder k(int p1, int p2)
    {
        ((android.widget.ImageView) this.getView(p1)).setImageResource(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder l(int p1, int p2)
    {
        ((android.widget.ProgressBar) this.getView(p1)).setMax(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder m(int p1, android.view.View$OnClickListener p2)
    {
        this.getView(p1).setOnClickListener(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder n(int p1, android.view.View$OnLongClickListener p2)
    {
        this.getView(p1).setOnLongClickListener(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder o(int p1, android.view.View$OnTouchListener p2)
    {
        this.getView(p1).setOnTouchListener(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder p(int p1, int p2)
    {
        ((android.widget.ProgressBar) this.getView(p1)).setProgress(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder q(int p1, int p2, int p3)
    {
        android.widget.ProgressBar v1_2 = ((android.widget.ProgressBar) this.getView(p1));
        v1_2.setMax(p3);
        v1_2.setProgress(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder r(int p1, float p2)
    {
        ((android.widget.RatingBar) this.getView(p1)).setRating(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder s(int p1, float p2, int p3)
    {
        android.widget.RatingBar v1_2 = ((android.widget.RatingBar) this.getView(p1));
        v1_2.setMax(p3);
        v1_2.setRating(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder t(int p1, int p2, Object p3)
    {
        this.getView(p1).setTag(p2, p3);
        return this;
    }

    public com.yunke.wrapper.ViewHolder u(int p1, Object p2)
    {
        this.getView(p1).setTag(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder v(int p1, String p2)
    {
        ((android.widget.TextView) this.getView(p1)).setText(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder w(int p1, int p2)
    {
        ((android.widget.TextView) this.getView(p1)).setTextColor(p2);
        return this;
    }

    public com.yunke.wrapper.ViewHolder x(int p2, int p3)
    {
        ((android.widget.TextView) this.getView(p2)).setTextColor(this.c.getResources().getColor(p3));
        return this;
    }

    public varargs com.yunke.wrapper.ViewHolder y(android.graphics.Typeface p5, int[] p6)
    {
        int v0 = p6.length;
        int v1 = 0;
        while (v1 < v0) {
            android.widget.TextView v2_2 = ((android.widget.TextView) this.getView(p6[v1]));
            v2_2.setTypeface(p5);
            v2_2.setPaintFlags((v2_2.getPaintFlags() | 128));
            v1++;
        }
        return this;
    }

    public com.yunke.wrapper.ViewHolder z(int p1, boolean p2)
    {
        int v2_1;
        android.view.View v1_1 = this.getView(p1);
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        v1_1.setVisibility(v2_1);
        return this;
    }
}
