package com.yunke.home.ui.voicebank.add.remote.detail;
public final class AudioRemoteDetailAdapter$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter a;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder b;

    public AudioRemoteDetailAdapter$a(com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p1, int p2, boolean p3)
    {
        if (p3) {
            com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter.v(this.a).invoke(Integer.valueOf(this.b.getBindingAdapterPosition()), Integer.valueOf(p2));
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter.w(this.a).j();
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }
}
