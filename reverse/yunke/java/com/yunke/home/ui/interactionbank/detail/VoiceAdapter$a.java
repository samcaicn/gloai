package com.yunke.home.ui.interactionbank.detail;
public final class VoiceAdapter$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.interactionbank.detail.VoiceAdapter a;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder b;

    public VoiceAdapter$a(com.yunke.home.ui.interactionbank.detail.VoiceAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p1, int p2, boolean p3)
    {
        if (p3) {
            j4.p v1_1 = com.yunke.home.ui.interactionbank.detail.VoiceAdapter.w(this.a);
            if (v1_1 != null) {
                v1_1.invoke(Integer.valueOf(this.b.getBindingAdapterPosition()), Integer.valueOf(p2));
            }
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        com.yunke.home.ui.interactionbank.detail.VoiceAdapter.x(this.a).j();
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }
}
