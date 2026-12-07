package com.yunke.home.view.flow;
public class TagView extends android.widget.FrameLayout implements android.widget.Checkable {
    public static final int[] b;
    public boolean a;

    static TagView()
    {
        com.yunke.home.view.flow.TagView.b = new int[] {16842912});
        return;
    }

    public TagView(android.content.Context p1)
    {
        super(p1);
        return;
    }

    public android.view.View getTagView()
    {
        return this.getChildAt(0);
    }

    public boolean isChecked()
    {
        return this.a;
    }

    public int[] onCreateDrawableState(int p1)
    {
        int[] v1_2 = super.onCreateDrawableState((p1 + 1));
        if (this.isChecked()) {
            android.view.View.mergeDrawableStates(v1_2, com.yunke.home.view.flow.TagView.b);
        }
        return v1_2;
    }

    public void setChecked(boolean p2)
    {
        if (this.a != p2) {
            this.a = p2;
            this.refreshDrawableState();
        }
        return;
    }

    public void toggle()
    {
        this.setChecked((this.a ^ 1));
        return;
    }
}
